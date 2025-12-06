package com.cheerjabber.regionunlocker;

import com.google.inject.Provides;
import javax.inject.Inject;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import net.runelite.api.ChatMessageType;
import net.runelite.api.Client;
import net.runelite.api.Skill;
import net.runelite.api.VarPlayer;
import net.runelite.api.events.ChatMessage;
import net.runelite.api.events.GameTick;

import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.events.ConfigChanged;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;
import net.runelite.client.util.Text;

@Slf4j
@PluginDescriptor(
        name = "Region Unlocker Point Tracker",
        description = "Tracks custom HCIM region unlock points.",
        tags = {"ironman", "hardcore", "region", "tracker", "points"}
)
public class RegionUnlockerPointTrackerPlugin extends Plugin
{
    private static final String CONFIG_GROUP = "regionunlockerpointtracker";

    @Inject
    private Client client;

    @Inject
    private RegionUnlockerPointTrackerConfig config;

    @Inject
    private OverlayManager overlayManager;

    @Inject
    private RegionUnlockerPointTrackerOverlay overlay;

    @Inject
    private ConfigManager configManager;

    @Getter
    private int collectionLogSlots;

    @Getter
    private int easyDiaries;

    @Getter
    private int mediumDiaries;

    @Getter
    private int hardDiaries;

    @Getter
    private int eliteDiaries;

    @Getter
    private int bossFirstKills;

    @Getter
    private int raidFirstCompletions;

    @Getter
    private int totalLevelPoints;

    @Getter
    private int questPointsPoints;

    @Getter
    private int collectionLogPoints;

    @Getter
    private int diaryPoints;

    @Getter
    private int bossPoints;

    @Getter
    private int raidPoints;

    @Getter
    private int totalPoints;

    @Provides
    RegionUnlockerPointTrackerConfig provideConfig(ConfigManager configManager)
    {
        return configManager.getConfig(RegionUnlockerPointTrackerConfig.class);
    }

    @Override
    protected void startUp()
    {
        collectionLogSlots = config.collectionLogSlots();
        easyDiaries = config.easyDiaries();
        mediumDiaries = config.mediumDiaries();
        hardDiaries = config.hardDiaries();
        eliteDiaries = config.eliteDiaries();
        bossFirstKills = config.bossFirstKills();
        raidFirstCompletions = config.raidFirstCompletions();

        overlayManager.add(overlay);
        recalculatePoints();
        log.info("Region Unlocker Point Tracker started");
    }

    @Override
    protected void shutDown()
    {
        overlayManager.remove(overlay);
        log.info("Region Unlocker Point Tracker stopped");
    }

    @Subscribe
    public void onGameTick(GameTick event)
    {
        if (client.getLocalPlayer() == null)
        {
            return;
        }

        recalculatePoints();
    }

    @Subscribe
    public void onChatMessage(ChatMessage event)
    {
        if (event.getType() != ChatMessageType.GAMEMESSAGE)
        {
            return;
        }

        String msg = Text.removeTags(event.getMessage());
        String lower = msg.toLowerCase();

        if (msg.contains("New item added to your collection log"))
        {
            collectionLogSlots++;
            saveConfigInt("collectionLogSlots", collectionLogSlots);
            recalculatePoints();
        }

        if (lower.contains("area achievement diary"))
        {
            if (lower.contains("easy"))
            {
                easyDiaries++;
                saveConfigInt("easyDiaries", easyDiaries);
            }
            else if (lower.contains("medium"))
            {
                mediumDiaries++;
                saveConfigInt("mediumDiaries", mediumDiaries);
            }
            else if (lower.contains("hard"))
            {
                hardDiaries++;
                saveConfigInt("hardDiaries", hardDiaries);
            }
            else if (lower.contains("elite"))
            {
                eliteDiaries++;
                saveConfigInt("eliteDiaries", eliteDiaries);
            }

            recalculatePoints();
        }

        if (lower.contains("your kill count for") && lower.contains(" is: 1"))
        {
            bossFirstKills++;
            saveConfigInt("bossFirstKills", bossFirstKills);
            recalculatePoints();
        }

        if (lower.contains("your completed") && lower.contains("count is: 1"))
        {
            if (lower.contains("chambers of xeric")
                    || lower.contains("theatre of blood")
                    || lower.contains("tombs of amascut"))
            {
                raidFirstCompletions++;
                saveConfigInt("raidFirstCompletions", raidFirstCompletions);
                recalculatePoints();
            }
        }
    }

    @Subscribe
    public void onConfigChanged(ConfigChanged event)
    {
        if (!event.getGroup().equals(CONFIG_GROUP))
        {
            return;
        }

        collectionLogSlots = config.collectionLogSlots();
        easyDiaries = config.easyDiaries();
        mediumDiaries = config.mediumDiaries();
        hardDiaries = config.hardDiaries();
        eliteDiaries = config.eliteDiaries();
        bossFirstKills = config.bossFirstKills();
        raidFirstCompletions = config.raidFirstCompletions();

        recalculatePoints();
    }

    private void saveConfigInt(String key, int value)
    {
        configManager.setConfiguration(CONFIG_GROUP, key, value);
    }

    private void recalculatePoints()
    {
        int totalLevel = getTotalLevel();
        int questPoints = getQuestPoints();

        totalLevelPoints = 5 * (totalLevel / 50);
        questPointsPoints = 5 * (questPoints / 10);
        collectionLogPoints = collectionLogSlots;

        diaryPoints = easyDiaries * 1
                + mediumDiaries * 2
                + hardDiaries * 4
                + eliteDiaries * 8;

        bossPoints = bossFirstKills;
        raidPoints = raidFirstCompletions * 5;

        totalPoints = totalLevelPoints
                + questPointsPoints
                + collectionLogPoints
                + diaryPoints
                + bossPoints
                + raidPoints;
    }

    private int getTotalLevel()
    {
        int total = 0;

        for (Skill skill : Skill.values())
        {
            if (skill == Skill.OVERALL)
            {
                continue;
            }
            total += client.getRealSkillLevel(skill);
        }

        return total;
    }

    private int getQuestPoints()
    {
        return client.getVarpValue(VarPlayer.QUEST_POINTS);
    }
}
