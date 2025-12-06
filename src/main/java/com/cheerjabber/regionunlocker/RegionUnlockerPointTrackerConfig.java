package com.cheerjabber.regionunlocker;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup("regionunlockerpointtracker")
public interface RegionUnlockerPointTrackerConfig extends Config
{
    @ConfigItem(
            keyName = "collectionLogSlots",
            name = "Collection log slots",
            description = "Number of collection log slots obtained (stored for persistence)"
    )
    default int collectionLogSlots()
    {
        return 0;
    }

    @ConfigItem(
            keyName = "easyDiaries",
            name = "Easy diaries completed",
            description = "Number of easy achievement diaries completed"
    )
    default int easyDiaries()
    {
        return 0;
    }

    @ConfigItem(
            keyName = "mediumDiaries",
            name = "Medium diaries completed",
            description = "Number of medium achievement diaries completed"
    )
    default int mediumDiaries()
    {
        return 0;
    }

    @ConfigItem(
            keyName = "hardDiaries",
            name = "Hard diaries completed",
            description = "Number of hard achievement diaries completed"
    )
    default int hardDiaries()
    {
        return 0;
    }

    @ConfigItem(
            keyName = "eliteDiaries",
            name = "Elite diaries completed",
            description = "Number of elite achievement diaries completed"
    )
    default int eliteDiaries()
    {
        return 0;
    }

    @ConfigItem(
            keyName = "bossFirstKills",
            name = "First boss kills",
            description = "Number of unique bosses killed at least once"
    )
    default int bossFirstKills()
    {
        return 0;
    }

    @ConfigItem(
            keyName = "raidFirstCompletions",
            name = "First raid completions",
            description = "Number of first-time raid completions"
    )
    default int raidFirstCompletions()
    {
        return 0;
    }

    // Region costs – editable in config

    @ConfigItem(
            keyName = "costMisthalin",
            name = "Misthalin cost",
            description = "Points required to unlock Misthalin (0 = free)"
    )
    default int costMisthalin()
    {
        return 0;
    }

    @ConfigItem(
            keyName = "costAsgarnia",
            name = "Asgarnia cost",
            description = "Points required to unlock Asgarnia"
    )
    default int costAsgarnia()
    {
        return 30;
    }

    @ConfigItem(
            keyName = "costKaramja",
            name = "Karamja cost",
            description = "Points required to unlock Karamja"
    )
    default int costKaramja()
    {
        return 50;
    }

    @ConfigItem(
            keyName = "costKandarin",
            name = "Kandarin cost",
            description = "Points required to unlock Kandarin"
    )
    default int costKandarin()
    {
        return 70;
    }

    @ConfigItem(
            keyName = "costWilderness",
            name = "Wilderness cost",
            description = "Points required to unlock Wilderness"
    )
    default int costWilderness()
    {
        return 70;
    }

    @ConfigItem(
            keyName = "costDesert",
            name = "Desert cost",
            description = "Points required to unlock Desert"
    )
    default int costDesert()
    {
        return 70;
    }

    @ConfigItem(
            keyName = "costMorytania",
            name = "Morytania cost",
            description = "Points required to unlock Morytania"
    )
    default int costMorytania()
    {
        return 90;
    }

    @ConfigItem(
            keyName = "costFremennik",
            name = "Fremennik cost",
            description = "Points required to unlock Fremennik"
    )
    default int costFremennik()
    {
        return 110;
    }

    @ConfigItem(
            keyName = "costTirannwn",
            name = "Tirannwn cost",
            description = "Points required to unlock Tirannwn"
    )
    default int costTirannwn()
    {
        return 150;
    }

    @ConfigItem(
            keyName = "costKourend",
            name = "Kourend cost",
            description = "Points required to unlock Kourend"
    )
    default int costKourend()
    {
        return 130;
    }
}
