package com.mortimercalculator;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.ConfigSection;

@ConfigGroup("MortimerCalculator")
public interface MortimerCalculatorConfig extends Config
{
	enum PriorityComparedToHeart {
		NO_VALUE,
		EQUAL_VALUE,
		HIGHER_PRIORITY
	}

	@ConfigSection(name = "Settings", description = "General use settings", position = -100)
	String settingsSection = "Settings";
	@ConfigItem(
		position = 0,
		section = settingsSection,
		keyName = "eliteCas",
		name = "Elite CAs",
		description = "Enable if Elite or higher Combat Achievement rewards have been claimed"
	)
	default boolean eliteCas()
	{
		return true;
	}
	@ConfigItem(
			position = 1,
			section = settingsSection,
			keyName = "hideWhenAway",
			name = "Hide when away",
			description = "Hide side panel when task window is closed"
	)
	default boolean hideWhenAway()
	{
		return true;
	}
	@ConfigItem(
			position = 2,
			section = settingsSection,
			keyName = "wildernessPresets",
			name = "Wilderness presets",
			description = "Enable if doing tasks in the Wilderness when possible for the boosted superior rate and cannon compatibility.<br>" +
					"Overrides KPH, travel time, and wilderness advanced settings for Jellies, Nechryael, Abyssal Demons, and Dust Devils, as well as the \"Time to heart\" setting.<br>" +
					"To use custom values for these, leave this  setting disabled and tweak the affected settings as desired."
	)
	default boolean wildernessPresets()
	{
		return false;
	}

	@ConfigSection(name = "Settings (Advanced)", description = "Change values used for calculations", position = -10, closedByDefault = true)
	String advancedSettingsSection = "Settings (Advanced)";
	@ConfigItem(
			position = 0,
			section = advancedSettingsSection,
			keyName = "prepTime",
			name = "Ticks until geared",
			description = "Total ticks between finishing the previous task and being geared for the new one, does NOT include travel time to task location"
	)
	default int prepTime()
	{
		return 30;
	}
	@ConfigItem(
			position = 1,
			section = advancedSettingsSection,
			keyName = "timeToHeart",
			name = "Time to heart",
			description = "Estimated ticks to obtain an Imbued Heart"
	)
	default int timeToHeart()
	{
		return 393051;
	}
	@ConfigItem(
			position = 2,
			section = advancedSettingsSection,
			keyName = "showTimeWasted",
			name = "Show time wasted per task",
			description = "Show time wasted per task, the metric used for choosing which is the best (lower is better)"
	)
	default boolean showTimeWasted()
	{
		return false;
	}
	@ConfigItem(
			position = 3,
			section = advancedSettingsSection,
			keyName = "skipSuggestions",
			name = "Skips",
			description = "Suggest skipping when the best option is exceptionally slow"
	)
	default boolean skipSuggestions() { return true; }
	@ConfigItem(
			position = 4,
			section = advancedSettingsSection,
			keyName = "pointsPerHour",
			name = "Points per hour",
			description = "Estimated points you can obtain per hour through Turael skipping (used for determining when skipping is worth it)"
	)
	default int pointsPerHour()
	{
		return 300;
	}
	@ConfigItem(
			position = 5,
			section = advancedSettingsSection,
			keyName = "blockSuggestions",
			name = "Blocks",
			description = "Suggest blocking when no good option is available, but one of the worst tasks is"
	)
	default boolean blockSuggestions() { return true; }

	@ConfigSection(name = "Aberrant Spectres (Advanced)", description = "Change values used for Aberrant Spectres", position = 1, closedByDefault = true)
	String aberrantSpectresSection = "Aberrant Spectres (Advanced)";
	@ConfigItem(
			position = 0,
			section = aberrantSpectresSection,
			keyName = "aberrantSpectresZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart aberrantSpectresZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = aberrantSpectresSection,
			keyName = "aberrantSpectresTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int aberrantSpectresTravelTime() {return 34;}
	@ConfigItem(
			position = 2,
			section = aberrantSpectresSection,
			keyName = "aberrantSpectresKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int aberrantSpectresKPH() {return 500;}

	@ConfigSection(name = "Abyssal Demons (Advanced)", description = "Change values used for Abyssal Demons", position = 1, closedByDefault = true)
	String abyssalDemonsSection = "Abyssal Demons (Advanced)";
	@ConfigItem(
			position = 0,
			section = abyssalDemonsSection,
			keyName = "abyssalDemonsZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart abyssalDemonsZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = abyssalDemonsSection,
			keyName = "abyssalDemonsTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int abyssalDemonsTravelTime() {return 47;}
	@ConfigItem(
			position = 2,
			section = abyssalDemonsSection,
			keyName = "abyssalDemonsKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int abyssalDemonsKPH() {return 650;}
	@ConfigItem(
			position = 3,
			section = abyssalDemonsSection,
			keyName = "abyssalDemonsWilderness",
			name = MortimerConstants.WILDY_NAME,
			description = MortimerConstants.WILDY_DESCRIPTION
	)
	default boolean abyssalDemonsWilderness() {return false;}

	@ConfigSection(name = "Aquanites (Advanced)", description = "Change values used for Aquanites", position = 1, closedByDefault = true)
	String aquanitesSection = "Aquanites (Advanced)";
	@ConfigItem(
			position = 0,
			section = aquanitesSection,
			keyName = "aquanitesZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart aquanitesZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = aquanitesSection,
			keyName = "aquanitesTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int aquanitesTravelTime() {return 50;}
	@ConfigItem(
			position = 2,
			section = aquanitesSection,
			keyName = "aquanitesKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int aquanitesKPH() {return 200;}

	@ConfigSection(name = "Araxytes (Advanced)", description = "Change values used for Araxytes", position = 1, closedByDefault = true)
	String araxytesSection = "Araxytes (Advanced)";
	@ConfigItem(
			position = 0,
			section = araxytesSection,
			keyName = "araxytesZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart araxytesZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = araxytesSection,
			keyName = "araxytesTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int araxytesTravelTime() {return 20;}
	@ConfigItem(
			position = 2,
			section = araxytesSection,
			keyName = "araxytesKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int araxytesKPH() {return 769;}

	@ConfigSection(name = "Banshees (Advanced)", description = "Change values used for Banshees", position = 1, closedByDefault = true)
	String bansheesSection = "Banshees (Advanced)";
	@ConfigItem(
			position = 0,
			section = bansheesSection,
			keyName = "bansheesZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart bansheesZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = bansheesSection,
			keyName = "bansheesTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int bansheesTravelTime() {return 27;}
	@ConfigItem(
			position = 2,
			section = bansheesSection,
			keyName = "bansheesKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int bansheesKPH() {return 1333;}

	@ConfigSection(name = "Basilisks (Advanced)", description = "Change values used for Basilisks", position = 1, closedByDefault = true)
	String basilisksSection = "Basilisks (Advanced)";
	@ConfigItem(
			position = 0,
			section = basilisksSection,
			keyName = "basilisksZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart basilisksZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = basilisksSection,
			keyName = "basilisksTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int basilisksTravelTime() {return 38;}
	@ConfigItem(
			position = 2,
			section = basilisksSection,
			keyName = "basilisksKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int basilisksKPH() {return 450;}

	@ConfigSection(name = "Bloodveld (Advanced)", description = "Change values used for Bloodveld", position = 1, closedByDefault = true)
	String bloodveldSection = "Bloodveld (Advanced)";
	@ConfigItem(
			position = 0,
			section = bloodveldSection,
			keyName = "bloodveldZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart bloodveldZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = bloodveldSection,
			keyName = "bloodveldTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int bloodveldTravelTime() {return 45;}
	@ConfigItem(
			position = 2,
			section = bloodveldSection,
			keyName = "bloodveldKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int bloodveldKPH() {return 600;}

	@ConfigSection(name = "Cave Crawlers (Advanced)", description = "Change values used for Cave Crawlers", position = 1, closedByDefault = true)
	String caveCrawlersSection = "Cave Crawlers (Advanced)";
	@ConfigItem(
			position = 0,
			section = caveCrawlersSection,
			keyName = "caveCrawlersZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart caveCrawlersZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = caveCrawlersSection,
			keyName = "caveCrawlersTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int caveCrawlersTravelTime() {return 5;}
	@ConfigItem(
			position = 2,
			section = caveCrawlersSection,
			keyName = "caveCrawlersKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int caveCrawlersKPH() {return 1384;}

	@ConfigSection(name = "Cave Horrors (Advanced)", description = "Change values used for Cave Horrors", position = 1, closedByDefault = true)
	String caveHorrorsSection = "Cave Horrors (Advanced)";
	@ConfigItem(
			position = 0,
			section = caveHorrorsSection,
			keyName = "caveHorrorsZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart caveHorrorsZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = caveHorrorsSection,
			keyName = "caveHorrorsTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int caveHorrorsTravelTime() {return 75;}
	@ConfigItem(
			position = 2,
			section = caveHorrorsSection,
			keyName = "caveHorrorsKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int caveHorrorsKPH() {return 610;}

	@ConfigSection(name = "Cockatrice (Advanced)", description = "Change values used for Cockatrice", position = 1, closedByDefault = true)
	String cockatriceSection = "Cockatrice (Advanced)";
	@ConfigItem(
			position = 0,
			section = cockatriceSection,
			keyName = "cockatriceZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart cockatriceZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = cockatriceSection,
			keyName = "cockatriceTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int cockatriceTravelTime() {return 39;}
	@ConfigItem(
			position = 2,
			section = cockatriceSection,
			keyName = "cockatriceKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int cockatriceKPH() {return 818;}

	@ConfigSection(name = "Crawling Hands (Advanced)", description = "Change values used for Crawling Hands", position = 1, closedByDefault = true)
	String crawlingHandsSection = "Crawling Hands (Advanced)";
	@ConfigItem(
			position = 0,
			section = crawlingHandsSection,
			keyName = "crawlingHandsZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart crawlingHandsZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = crawlingHandsSection,
			keyName = "crawlingHandsTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int crawlingHandsTravelTime() {return 7;}
	@ConfigItem(
			position = 2,
			section = crawlingHandsSection,
			keyName = "crawlingHandsKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int crawlingHandsKPH() {return 1565;}

	@ConfigSection(name = "Custodian Stalkers (Advanced)", description = "Change values used for Custodian Stalkers", position = 1, closedByDefault = true)
	String custodianStalkersSection = "Custodian Stalkers (Advanced)";
	@ConfigItem(
			position = 0,
			section = custodianStalkersSection,
			keyName = "custodianStalkersZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart custodianStalkersZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = custodianStalkersSection,
			keyName = "custodianStalkersTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int custodianStalkersTravelTime() {return 86;}
	@ConfigItem(
			position = 2,
			section = custodianStalkersSection,
			keyName = "custodianStalkersKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int custodianStalkersKPH() {return 440;}

	@ConfigSection(name = "Dark Beasts (Advanced)", description = "Change values used for Dark Beasts", position = 1, closedByDefault = true)
	String darkBeastsSection = "Dark Beasts (Advanced)";
	@ConfigItem(
			position = 0,
			section = darkBeastsSection,
			keyName = "darkBeastsZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart darkBeastsZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = darkBeastsSection,
			keyName = "darkBeastsTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int darkBeastsTravelTime() {return 17;}
	@ConfigItem(
			position = 2,
			section = darkBeastsSection,
			keyName = "darkBeastsKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int darkBeastsKPH() {return 205;}

	@ConfigSection(name = "Drakes (Advanced)", description = "Change values used for Drakes", position = 1, closedByDefault = true)
	String drakesSection = "Drakes (Advanced)";
	@ConfigItem(
			position = 0,
			section = drakesSection,
			keyName = "drakesZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart drakesZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = drakesSection,
			keyName = "drakesTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int drakesTravelTime() {return 55;}
	@ConfigItem(
			position = 2,
			section = drakesSection,
			keyName = "drakesKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int drakesKPH() {return 155;}

	@ConfigSection(name = "Dust Devils (Advanced)", description = "Change values used for Dust Devils", position = 1, closedByDefault = true)
	String dustDevilsSection = "Dust Devils (Advanced)";
	@ConfigItem(
			position = 0,
			section = dustDevilsSection,
			keyName = "dustDevilsZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart dustDevilsZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = dustDevilsSection,
			keyName = "dustDevilsTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int dustDevilsTravelTime() {return 49;}
	@ConfigItem(
			position = 2,
			section = dustDevilsSection,
			keyName = "dustDevilsKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int dustDevilsKPH() {return 780;}
	@ConfigItem(
			position = 3,
			section = dustDevilsSection,
			keyName = "dustDevilsWilderness",
			name = MortimerConstants.WILDY_NAME,
			description = MortimerConstants.WILDY_DESCRIPTION
	)
	default boolean dustDevilsWilderness() {return false;}

	@ConfigSection(name = "Gargoyles (Advanced)", description = "Change values used for Gargoyles", position = 1, closedByDefault = true)
	String gargoylesSection = "Gargoyles (Advanced)";
	@ConfigItem(
			position = 0,
			section = gargoylesSection,
			keyName = "gargoylesZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart gargoylesZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = gargoylesSection,
			keyName = "gargoylesTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int gargoylesTravelTime() {return 17;}
	@ConfigItem(
			position = 2,
			section = gargoylesSection,
			keyName = "gargoylesKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int gargoylesKPH() {return 380;}

	@ConfigSection(name = "Gryphons (Advanced)", description = "Change values used for Gryphons", position = 1, closedByDefault = true)
	String gryphonsSection = "Gryphons (Advanced)";
	@ConfigItem(
			position = 0,
			section = gryphonsSection,
			keyName = "gryphonsZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart gryphonsZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = gryphonsSection,
			keyName = "gryphonsTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int gryphonsTravelTime() {return 56;}
	@ConfigItem(
			position = 2,
			section = gryphonsSection,
			keyName = "gryphonsKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int gryphonsKPH() {return 600;}

	@ConfigSection(name = "Hydras (Advanced)", description = "Change values used for Hydras", position = 1, closedByDefault = true)
	String hydrasSection = "Hydras (Advanced)";
	@ConfigItem(
			position = 0,
			section = hydrasSection,
			keyName = "hydrasZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart hydrasZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = hydrasSection,
			keyName = "hydrasTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int hydrasTravelTime() {return 45;}
	@ConfigItem(
			position = 2,
			section = hydrasSection,
			keyName = "hydrasKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int hydrasKPH() {return 149;}

	@ConfigSection(name = "Infernal Mages (Advanced)", description = "Change values used for Infernal Mages", position = 1, closedByDefault = true)
	String infernalMagesSection = "Infernal Mages (Advanced)";
	@ConfigItem(
			position = 0,
			section = infernalMagesSection,
			keyName = "infernalMagesZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart infernalMagesZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = infernalMagesSection,
			keyName = "infernalMagesTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int infernalMagesTravelTime() {return 47;}
	@ConfigItem(
			position = 2,
			section = infernalMagesSection,
			keyName = "infernalMagesKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int infernalMagesKPH() {return 642;}

	@ConfigSection(name = "Jellies (Advanced)", description = "Change values used for Jellies", position = 1, closedByDefault = true)
	String jelliesSection = "Jellies (Advanced)";
	@ConfigItem(
			position = 0,
			section = jelliesSection,
			keyName = "jelliesZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart jelliesZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = jelliesSection,
			keyName = "jelliesTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int jelliesTravelTime() {return 44;}
	@ConfigItem(
			position = 2,
			section = jelliesSection,
			keyName = "jelliesKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int jelliesKPH() {return 840;}
	@ConfigItem(
			position = 3,
			section = jelliesSection,
			keyName = "jelliesWilderness",
			name = MortimerConstants.WILDY_NAME,
			description = MortimerConstants.WILDY_DESCRIPTION
	)
	default boolean jelliesWilderness() {return false;}

	@ConfigSection(name = "Kurask (Advanced)", description = "Change values used for Kurask", position = 1, closedByDefault = true)
	String kuraskSection = "Kurask (Advanced)";
	@ConfigItem(
			position = 0,
			section = kuraskSection,
			keyName = "kuraskZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart kuraskZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = kuraskSection,
			keyName = "kuraskTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int kuraskTravelTime() {return 70;}
	@ConfigItem(
			position = 2,
			section = kuraskSection,
			keyName = "kuraskKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int kuraskKPH() {return 290;}

	@ConfigSection(name = "Nechryael (Advanced)", description = "Change values used for Nechryael", position = 1, closedByDefault = true)
	String nechryaelSection = "Nechryael (Advanced)";
	@ConfigItem(
			position = 0,
			section = nechryaelSection,
			keyName = "nechryaelZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart nechryaelZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = nechryaelSection,
			keyName = "nechryaelTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int nechryaelTravelTime() {return 42;}
	@ConfigItem(
			position = 2,
			section = nechryaelSection,
			keyName = "nechryaelKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int nechryaelKPH() {return 520;}
	@ConfigItem(
			position = 3,
			section = nechryaelSection,
			keyName = "nechryaelWilderness",
			name = MortimerConstants.WILDY_NAME,
			description = MortimerConstants.WILDY_DESCRIPTION
	)
	default boolean nechryaelWilderness() {return false;}

	@ConfigSection(name = "Pyrefiends (Advanced)", description = "Change values used for Pyrefiends", position = 1, closedByDefault = true)
	String pyrefiendsSection = "Pyrefiends (Advanced)";
	@ConfigItem(
			position = 0,
			section = pyrefiendsSection,
			keyName = "pyrefiendsZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart pyrefiendsZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = pyrefiendsSection,
			keyName = "pyrefiendsTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int pyrefiendsTravelTime() {return 21;}
	@ConfigItem(
			position = 2,
			section = pyrefiendsSection,
			keyName = "pyrefiendsKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int pyrefiendsKPH() {return 857;}

	@ConfigSection(name = "Rockslugs (Advanced)", description = "Change values used for Rockslugs", position = 1, closedByDefault = true)
	String rockslugsSection = "Rockslugs (Advanced)";
	@ConfigItem(
			position = 0,
			section = rockslugsSection,
			keyName = "rockslugsZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart rockslugsZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = rockslugsSection,
			keyName = "rockslugsTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int rockslugsTravelTime() {return 32;}
	@ConfigItem(
			position = 2,
			section = rockslugsSection,
			keyName = "rockslugsKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int rockslugsKPH() {return 1125;}

	@ConfigSection(name = "Smoke Devils (Advanced)", description = "Change values used for Smoke Devils", position = 1, closedByDefault = true)
	String smokeDevilsSection = "Smoke Devils (Advanced)";
	@ConfigItem(
			position = 0,
			section = smokeDevilsSection,
			keyName = "smokeDevilsZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart smokeDevilsZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = smokeDevilsSection,
			keyName = "smokeDevilsTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int smokeDevilsTravelTime() {return 50;}
	@ConfigItem(
			position = 2,
			section = smokeDevilsSection,
			keyName = "smokeDevilsKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int smokeDevilsKPH() {return 800;}

	@ConfigSection(name = "Turoth (Advanced)", description = "Change values used for Turoth", position = 1, closedByDefault = true)
	String turothSection = "Turoth (Advanced)";
	@ConfigItem(
			position = 0,
			section = turothSection,
			keyName = "turothZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart turothZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = turothSection,
			keyName = "turothTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int turothTravelTime() {return 50;}
	@ConfigItem(
			position = 2,
			section = turothSection,
			keyName = "turothKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int turothKPH() {return 383;}

	@ConfigSection(name = "Venators (Advanced)", description = "Change values used for Venators", position = 2, closedByDefault = true)
	String venatorsSection = "Venators (Advanced)";
	@ConfigItem(
			position = 0,
			section = venatorsSection,
			keyName = "venatorsZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart venatorsZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = venatorsSection,
			keyName = "venatorsTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int venatorsTravelTime() {return 60;}
	@ConfigItem(
			position = 2,
			section = venatorsSection,
			keyName = "venatorsKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int venatorsKPH() {return 107;}

	@ConfigSection(name = "Warped Creatures (Advanced)", description = "Change values used for Warped Creatures", position = 1, closedByDefault = true)
	String warpedCreaturesSection = "Warped Creatures (Advanced)";
	@ConfigItem(
			position = 0,
			section = warpedCreaturesSection,
			keyName = "warpedCreaturesZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart warpedCreaturesZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = warpedCreaturesSection,
			keyName = "warpedCreaturesTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int warpedCreaturesTravelTime() {return 70;}
	@ConfigItem(
			position = 2,
			section = warpedCreaturesSection,
			keyName = "warpedCreaturesKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int warpedCreaturesKPH() {return 457;}

	@ConfigSection(name = "Wyrmlings (Advanced)", description = "Change values used for Wyrm tasks (done at Wyrmlings)", position = 1, closedByDefault = true)
	String wyrmsSection = "Wyrmlings (Advanced)";
	@ConfigItem(
			position = 0,
			section = wyrmsSection,
			keyName = "wyrmsZeroTime",
			name = MortimerConstants.PRIORITY_NAME,
			description = MortimerConstants.PRIORITY_DESCRIPTION
	)
	default PriorityComparedToHeart wyrmsZeroTime() {return PriorityComparedToHeart.NO_VALUE;}
	@ConfigItem(
			position = 1,
			section = wyrmsSection,
			keyName = "wyrmsTravelTime",
			name = MortimerConstants.TRAVEL_NAME,
			description = MortimerConstants.TRAVEL_DESCRIPTION
	)
	default int wyrmsTravelTime() {return 20;}
	@ConfigItem(
			position = 2,
			section = wyrmsSection,
			keyName = "wyrmsKPH",
			name = MortimerConstants.KPH_NAME,
			description = MortimerConstants.KPH_DESCRIPTION
	)
	default int wyrmsKPH() {return 920;}
}
