package com.cheerjabber.regionunlocker;

import java.awt.Dimension;
import java.awt.Graphics2D;
import javax.inject.Inject;

import net.runelite.client.ui.overlay.OverlayPanel;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.ui.overlay.components.LineComponent;
import net.runelite.client.ui.overlay.components.TitleComponent;

public class RegionUnlockerPointTrackerOverlay extends OverlayPanel
{
    private final RegionUnlockerPointTrackerPlugin plugin;
    private final RegionUnlockerPointTrackerConfig config;

    @Inject
    private RegionUnlockerPointTrackerOverlay(RegionUnlockerPointTrackerPlugin plugin, RegionUnlockerPointTrackerConfig config)
    {
        this.plugin = plugin;
        this.config = config;
        setPosition(OverlayPosition.TOP_LEFT);
    }

    @Override
    public Dimension render(Graphics2D graphics)
    {
        panelComponent.getChildren().clear();

        panelComponent.getChildren().add(
                TitleComponent.builder()
                        .text("Series Points")
                        .build()
        );

        panelComponent.getChildren().add(
                LineComponent.builder()
                        .left("Total points")
                        .right(String.valueOf(plugin.getTotalPoints()))
                        .build()
        );

        panelComponent.getChildren().add(
                LineComponent.builder()
                        .left("── Breakdown ──")
                        .build()
        );

        panelComponent.getChildren().add(
                LineComponent.builder()
                        .left("Total levels")
                        .right(plugin.getTotalLevelPoints() + " pts")
                        .build()
        );

        panelComponent.getChildren().add(
                LineComponent.builder()
                        .left("Quest points")
                        .right(plugin.getQuestPointsPoints() + " pts")
                        .build()
        );

        panelComponent.getChildren().add(
                LineComponent.builder()
                        .left("Collection log")
                        .right(plugin.getCollectionLogPoints() + " pts")
                        .build()
        );

        panelComponent.getChildren().add(
                LineComponent.builder()
                        .left("Diaries")
                        .right(plugin.getDiaryPoints() + " pts")
                        .build()
        );

        panelComponent.getChildren().add(
                LineComponent.builder()
                        .left("Boss first kills")
                        .right(plugin.getBossPoints() + " pts")
                        .build()
        );

        panelComponent.getChildren().add(
                LineComponent.builder()
                        .left("Raid first clears")
                        .right(plugin.getRaidPoints() + " pts")
                        .build()
        );

        panelComponent.getChildren().add(
                LineComponent.builder()
                        .left("── Regions ──")
                        .build()
        );

        int total = plugin.getTotalPoints();

        panelComponent.getChildren().add(regionLine("Misthalin",  config.costMisthalin(),  total));
        panelComponent.getChildren().add(regionLine("Asgarnia",   config.costAsgarnia(),   total));
        panelComponent.getChildren().add(regionLine("Karamja",    config.costKaramja(),    total));
        panelComponent.getChildren().add(regionLine("Kandarin",   config.costKandarin(),   total));
        panelComponent.getChildren().add(regionLine("Wilderness", config.costWilderness(), total));
        panelComponent.getChildren().add(regionLine("Desert",     config.costDesert(),     total));
        panelComponent.getChildren().add(regionLine("Morytania",  config.costMorytania(),  total));
        panelComponent.getChildren().add(regionLine("Fremennik",  config.costFremennik(),  total));
        panelComponent.getChildren().add(regionLine("Tirannwn",   config.costTirannwn(),   total));
        panelComponent.getChildren().add(regionLine("Kourend",    config.costKourend(),    total));

        return super.render(graphics);
    }

    private LineComponent regionLine(String name, int cost, int totalPoints)
    {
        String status;

        if (cost <= 0)
        {
            status = "FREE";
        }
        else if (totalPoints >= cost)
        {
            status = "READY ✔";
        }
        else
        {
            status = String.format("%d / %d", totalPoints, cost);
        }

        return LineComponent.builder()
                .left(String.format("%s (%d)", name, cost))
                .right(status)
                .build();
    }
}
