package com.mortimercalculator;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import net.runelite.api.gameval.VarbitID;
import net.runelite.api.Client;
import net.runelite.client.ui.ColorScheme;
import net.runelite.client.ui.FontManager;
import net.runelite.client.ui.PluginPanel;

import javax.inject.Inject;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.text.NumberFormat;
import java.util.ArrayList;

@Getter(AccessLevel.PACKAGE)
public class MortimerCalculatorPanel extends PluginPanel
{
    @Setter
    private MortimerCalculatorOverlay overlay;
    private final Client client;
    private final MortimerCalculatorPlugin plugin;
    private final MortimerCalculatorConfig config;

    private final Taskbox[] taskboxes = new Taskbox[3];
    private final JPanel suggestion_box;
    private JLabel output_box = null;

    @Inject
    private MortimerCalculatorPanel(Client client, MortimerCalculatorPlugin plugin, MortimerCalculatorConfig config)
    {
        this.client = client;
        this.plugin = plugin;
        this.config = config;

        setBackground(ColorScheme.DARK_GRAY_COLOR);

        for(int box_number = 0; box_number < 3; box_number++)
        {
            Taskbox box = new Taskbox(box_number);
            taskboxes[box_number] = box;
            add(box.task_box);
        }
        suggestion_box = CreateSuggestionBox();
        add(suggestion_box);
    }

    /**
     * Creates a box of text for use at the bottom of the side panel.
     * This box will be updated with suggestions, such as what task to pick and bracelet to use.
     * @return the suggestion JPanel
     */
    private JPanel CreateSuggestionBox()
    {
        JPanel suggestion_box = new JPanel()
        {
            @Override protected void paintComponent(Graphics graphics)
            {
                Graphics2D g = (Graphics2D) graphics.create();
                g.setPaint(ColorScheme.DARKER_GRAY_COLOR);
                g.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g.dispose();
            }
        };
        suggestion_box.setLayout(new BoxLayout(suggestion_box, BoxLayout.Y_AXIS));
        suggestion_box.setBorder(new EmptyBorder(10, 10, 10, 10));

        JLabel output = new JLabel("Input two or more tasks");
        output.setFont(FontManager.getRunescapeBoldFont());
        output.setForeground(Color.yellow);
        suggestion_box.add(output);
        this.output_box = output;

        return suggestion_box;
    }

    /**
     * Calculates the number of ticks wasted on the way to an imbued heart by picking a given task.
     * This is calculated by comparing the time to obtain the heart if the task was repeated forever,
     * comparing it to the average heart length, and scaling to the task duration.
     * @param task_stats data for the task's monster
     * @param drop_modifier the percentage increase, ie +300% would be 300, not 3
     * @param number_assigned number assigned including length modifier but not bracelet
     * @param slaughter slaughter bracelet if true, expeditious if false; if false and ticks wasted is negative, recalculates with slaughter
     * @return the expected ticks wasted by picking the task, negative if spamming the task would be faster than Mortimer
     */
    private int calcTicksWasted(TaskStats task_stats, int drop_modifier, float number_assigned, boolean slaughter)
    {
        if(task_stats.zero_time != MortimerCalculatorConfig.PriorityComparedToHeart.NO_VALUE && !slaughter) return calcTicksWasted(task_stats, drop_modifier, number_assigned, true);
        float number_killed_with_bracelet = applyBracelet(number_assigned, slaughter);
        int task_completion_time = timePerTask(task_stats, number_killed_with_bracelet);
        if(task_stats.superiors_per_heart == 0) return task_completion_time;
        float tasks_per_heart = tasksPerHeart(task_stats.superiors_per_heart, number_killed_with_bracelet, drop_modifier, task_stats.kills_per_superior);
        int time_per_heart;
        if(config.wildernessPresets())
        {
            time_per_heart = MortimerConstants.TIME_TO_HEART_WILDERNESS;
        }
        else
        {
            time_per_heart = config.timeToHeart();
        }
        float task_time_per_heart = task_completion_time * tasks_per_heart;
        if((task_time_per_heart < time_per_heart) && (!slaughter))
        {
            return calcTicksWasted(task_stats, drop_modifier, number_assigned, true);
        }
        if(task_stats.zero_time == MortimerCalculatorConfig.PriorityComparedToHeart.EQUAL_VALUE) return (int)(task_completion_time * -(time_per_heart/task_time_per_heart));
        if(task_stats.zero_time == MortimerCalculatorConfig.PriorityComparedToHeart.HIGHER_PRIORITY) return (int)(task_completion_time * -(time_per_heart/task_time_per_heart)) - 999999;
        return (int)(task_completion_time * (1 - (time_per_heart/task_time_per_heart)));
    }

    /**
     * average kills per task given the minimum and maximum within a TaskStats object and length modifier if present
     * @param assign_min minimum possible assigned
     * @param assign_max maximum possible assigned
     * @param length_modifier negative if length is reduced, positive if increased, 0 if other modifier is present instead
     * @return average kills per task
     */
    private float killsPerTask(int assign_min, int assign_max, int length_modifier)
    {
        float task_length = (float)(assign_min + assign_max)/2;
        task_length += length_modifier;
        return task_length;
    }

    /**
     * Modifies the expected kills per task depending on which bracelet is worn
     * @param number_assigned pre-bracelet kills expected
     * @param slaughter slaughter bracelet if true, expeditious if false
     * @return bracelet-modified expected kills per task
     */
    private float applyBracelet(float number_assigned, boolean slaughter)
    {
        return number_assigned * (float)((slaughter) ? (4.0/3.0) : (.8));
    }

    /**
     * Calculates the expected time between accepting a task and accepting the next task, including
     * banking, travel, and completing the task.
     * @param task_stats data for the task's monster
     * @param number_killed_with_bracelet average monsters killed during the task
     * @return ticks taken to complete the task truncated
     */
    private int timePerTask(TaskStats task_stats, float number_killed_with_bracelet)
    {
        int time = config.prepTime() + task_stats.travel_time;
        time += (int)(number_killed_with_bracelet/task_stats.kills_per_hour * MortimerConstants.TICKS_PER_HOUR);
        return time;
    }

    /**
     * Calculates the expected number of times the task would need to be picked to hit the rate for one imbued heart.
     * @param base_superiors_per_heart task-specific droprate before modifier
     * @param number_killed_with_bracelet average monsters killed during the task
     * @param drop_modifier the percentage increase, ie +300% would be 300, not 3
     * @param kills_per_superior expected kills per superior accounting for combat achievements and wilderness spawn rates
     * @return expected tasks per heart
     */
    private float tasksPerHeart(int base_superiors_per_heart, float number_killed_with_bracelet, int drop_modifier, int kills_per_superior)
    {
        float superiors_per_task = number_killed_with_bracelet/kills_per_superior;
        float modified_superiors_per_heart = (float)((base_superiors_per_heart * 100.0) / (100.0 + drop_modifier));
        return modified_superiors_per_heart/superiors_per_task;
    }

    /**
     * update a specific taskbox in the side panel
     * @param id taskbox id, 0 1 or 2
     * @param name task name
     * @param task_min minimum task size before modifier
     * @param task_max maximum task size before modifier
     * @param modifier modifier name
     * @param magnitude positive or negative variant of the modifier
     */
    public void update_task(int id, String name, int task_min, int task_max, String modifier, int magnitude)
    {
        taskboxes[id].update_task(name, task_min, task_max, modifier, magnitude);
    }

    /**
     * update the suggestion box JPanel with what the best task is, whether to skip it, and what bracelet to use
     */
    public void update()
    {
        ArrayList<Integer> ticks_wasted_per_task = new ArrayList<>();
        int valid_tasks = 0;
        for(Taskbox taskbox : taskboxes)
        {
            if(taskbox != null && taskbox.getName() != null)
            {
                if(taskbox.getName().equals("none"))
                {
                    taskbox.ticks_wasted.setText("");
                    ticks_wasted_per_task.add(99999999);
                }
                else
                {
                    valid_tasks += 1;
                    taskbox.ticks_wasted.setVisible(config.showTimeWasted());
                    TaskStats task_stats = new TaskStats(taskbox.getName());
                    float number_assigned = killsPerTask(taskbox.getAssignMin(), taskbox.getAssignMax(), taskbox.getLengthModifier());
                    int ticks_wasted = calcTicksWasted(task_stats, taskbox.getDropModifier(), number_assigned, false);
                    ticks_wasted_per_task.add(ticks_wasted);
                    taskbox.ticks_wasted.setText(Integer.toString(ticks_wasted));
                    taskbox.setSuggestion(task_stats.complete_using, task_stats.location);
                    taskbox.setPriority(task_stats.zero_time);
                }
            }
        }
        if(valid_tasks > 1) {
            int best_taskbox_rating = 99999999;
            int best_rating_index = -1;
            // choose the best option and generate output
            for(int rating = 0; rating < 3; rating++)
            {
                if (ticks_wasted_per_task.get(rating) < best_taskbox_rating)
                {
                    best_taskbox_rating = ticks_wasted_per_task.get(rating);
                    best_rating_index = rating;
                }
            }
            if(best_rating_index == -1) return;
            Taskbox best_taskbox = taskboxes[best_rating_index];
            // suggest a block only if a task worth blocking is present and no exceptional task is present
            if(config.blockSuggestions() && Integer.parseInt(best_taskbox.ticks_wasted.getText()) > 0)
            {
                int best_block_index = chooseBestBlock();
                if(best_block_index != -1)
                {
                    output_box.setText("Choose and block " + taskboxes[best_block_index].getName() + ".");
                    overlay.setHighlightedTaskIndex(taskboxes[best_block_index].location, Color.RED);
                    return;
                }
            }
            // check if task should be skipped
            if (config.skipSuggestions() && best_taskbox_rating > MortimerConstants.TICKS_PER_HOUR / (config.pointsPerHour() / MortimerConstants.SKIP_COST)) {
                if(client.getVarbitValue(VarbitID.SLAYER_POINTS) >= MortimerConstants.SKIP_COST)
                {
                    Taskbox worst_task = chooseWorstTask();
                    if (worst_task != null) {
                        output_box.setText("Choose and skip " + worst_task.getName() + ".");
                        overlay.setHighlightedTaskIndex(worst_task.location, Color.YELLOW);
                        return;
                    }
                }
            }
            String final_output = "<html>Choose ";
            final_output += best_taskbox.getName();
            final_output += ", and use ";
            final_output += best_taskbox_rating < 0 ? "a <b>slaughter</b> bracelet.<br><br><B>USE</B> your slayer cape after the task." : "an <b>expeditious</b> bracelet.<br><br><B>DO NOT</B> use your slayer cape after the task.";
            final_output += "<br><br>" + best_taskbox.getSuggestion();
            final_output += "</html>";
            output_box.setText(final_output);
            overlay.setHighlightedTaskIndex(best_rating_index, Color.GREEN);
        }
    }

    /**
     * if one of the two worst tasks without increased priority is available, identify it
     * @return index of what to block, or -1 if nothing should be blocked
     */
    private int chooseBestBlock()
    {
        int worst_tasks_identified = 0;
        for(String task_name : MortimerConstants.BLOCK_PRIORITY)
        {
            if(new TaskStats(task_name).zero_time == MortimerCalculatorConfig.PriorityComparedToHeart.NO_VALUE)
            {
                for(int taskbox_index = 0; taskbox_index < taskboxes.length; taskbox_index++)
                {
                    if(task_name.equals(taskboxes[taskbox_index].getName()))
                    {
                        return(taskbox_index);
                    }
                }
                worst_tasks_identified++;
                if (worst_tasks_identified == 2) return -1;
            }
        }
        return -1;
    }

    /**
     * Chooses first task that appears in the block priority list and doesn't have an increased selection priority.
     * Skipped task won't appear next time, so which task to skip matters.
     * @return task most worth skipping or blocking
     */
    private Taskbox chooseWorstTask()
    {
        for(String task_name : MortimerConstants.BLOCK_PRIORITY)
        {
            for(Taskbox taskbox : taskboxes)
            {
                if(taskbox.getName().equals(task_name) && taskbox.getPriority() == MortimerCalculatorConfig.PriorityComparedToHeart.NO_VALUE)
                {
                    return(taskbox);
                }
            }
        }
        return null;
    }

    /**
     * set of modifiable aspects of a single slayer task, the calculator's panel has three Taskboxes
     */
    public class Taskbox
    {
        int location;   //! use more places
        public JPanel task_box;
        public JLabel ticks_wasted;
        private final JComboBox<String> monster_box;
        private final JFormattedTextField assign_min;
        private final JFormattedTextField assign_max;
        private final JComboBox<String> modifier_box;
        private final JFormattedTextField magnitude;
        @Getter
        private String suggestion;
        @Getter @Setter
        private MortimerCalculatorConfig.PriorityComparedToHeart priority;

        public Taskbox(int location_index)
        {
            location = location_index;
            task_box = new JPanel()
            {
                @Override protected void paintComponent(Graphics graphics)
                {
                    Graphics2D g = (Graphics2D) graphics.create();
                    g.setPaint(ColorScheme.DARKER_GRAY_COLOR);
                    g.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                    g.dispose();
                }
            };
            task_box.setLayout(new BoxLayout(task_box, BoxLayout.Y_AXIS));
            task_box.setBorder(new EmptyBorder(10, 10, 10, 10));

            monster_box = new JComboBox<>(MortimerConstants.MONSTERS);
            monster_box.setFont(FontManager.getRunescapeBoldFont());
            monster_box.setForeground(Color.yellow);
            monster_box.addActionListener(event -> update());
            task_box.add(monster_box);

            JPanel assign_row = new JPanel();
            assign_row.setLayout(new BoxLayout(assign_row, BoxLayout.X_AXIS));
            assign_row.add(createRSLabel("Amount: "));
            assign_min = createIntInputBox();
            assign_row.add(assign_min);
            assign_row.add(createRSLabel(" to "));
            assign_max = createIntInputBox();
            assign_row.add(assign_max);
            task_box.add(assign_row);

            modifier_box = new JComboBox<>(MortimerConstants.MODIFIERS);
            modifier_box.setFont(FontManager.getRunescapeFont());
            modifier_box.setForeground(Color.yellow);
            modifier_box.addActionListener(event -> update());
            task_box.add(modifier_box);

            magnitude = createIntInputBox();
            task_box.add(magnitude);

            ticks_wasted = createRSLabel("");
            ticks_wasted.setVisible(config.showTimeWasted());
            task_box.add(ticks_wasted);
        }

        private JLabel createRSLabel(String text)
        {
            JLabel new_label = new JLabel(text);
            new_label.setFont(FontManager.getRunescapeSmallFont());
            new_label.setForeground(Color.yellow);
            return new_label;
        }

        private JFormattedTextField createIntInputBox()
        {
            JFormattedTextField text_box = new JFormattedTextField(NumberFormat.getIntegerInstance());
            text_box.setFont(FontManager.getRunescapeFont());
            text_box.setForeground(Color.yellow);
            text_box.setValue(0);
            text_box.setHorizontalAlignment(SwingConstants.LEFT);
            text_box.getDocument().addDocumentListener(new DocumentListener() {
                @Override
                public void insertUpdate(DocumentEvent e) {
                    update_immediately();
                }

                @Override
                public void removeUpdate(DocumentEvent e) {
                    update_immediately();
                }

                @Override
                public void changedUpdate(DocumentEvent e) {
                    update_immediately();
                }

                private void update_immediately()
                {
                    SwingUtilities.invokeLater(() -> {
                        try{
                            text_box.commitEdit();
                            update();
                        } catch (Exception ignored) {}
                    });
                }
            });
            text_box.addFocusListener(new FocusAdapter()
            {
                public void focusLost(FocusEvent e) {
                    SwingUtilities.invokeLater(() -> {
                        text_box.validate();
                        update();
                    });
                }
            });
            text_box.addActionListener(event -> update());
            return text_box;
        }

        public void setSuggestion(String complete_using, String location)
        {
            suggestion = "Use " + complete_using + " " + location + ".";
        }

        public String getName()
        {
            return(monster_box.getSelectedItem().toString());
        }

        public int getAssignMin()
        {
            Number num = (Number) assign_min.getValue();
            return num.intValue();
        }

        public int getAssignMax()
        {
            Number num = (Number) assign_max.getValue();
            return num.intValue();
        }

        public int getLengthModifier()
        {
            if(!modifier_box.getSelectedItem().toString().equals("Assigned")) return 0;
            Number num = (Number) magnitude.getValue();
            return num.intValue();
        }

        public int getDropModifier()
        {
            if(!modifier_box.getSelectedItem().toString().equals("Superior unique chance")) return 0;
            Number num = (Number) magnitude.getValue();
            return num.intValue();
        }

        public void update_task(String name, int task_min, int task_max, String modifier, int new_magnitude)
        {
            for(int name_index = 0; name_index < MortimerConstants.MONSTERS.length; name_index++)
            {
                if(MortimerConstants.MONSTERS[name_index].equals(name))
                    monster_box.setSelectedIndex(name_index);
            }
            assign_min.setValue(task_min);
            assign_max.setValue(task_max);
            for(int modifier_index = 0; modifier_index < MortimerConstants.MODIFIERS.length; modifier_index++)
            {
                if(modifier.contains(MortimerConstants.MODIFIERS[modifier_index]))
                    modifier_box.setSelectedIndex(modifier_index);
            }
            magnitude.setValue(new_magnitude);
        }
    }
}
