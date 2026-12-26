package org.polyfrost.droppeditemtweaks.config;

import org.polyfrost.droppeditemtweaks.DroppedItemTweaks;
import org.polyfrost.oneconfig.api.config.v1.Config;
import org.polyfrost.oneconfig.api.config.v1.annotations.Slider;
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch;

public class DroppedItemTweaksConfig extends Config {
    public DroppedItemTweaksConfig() {
        super(DroppedItemTweaks.ID + ".json", DroppedItemTweaks.NAME, Category.QOL);

        loadFrom("patcher.toml");
    }


    @Switch(
        title = "droppeditemtweaks.config.static-items",
        description = "droppeditemtweaks.config.static-items.description"
    )
    public boolean staticItems;

    @Switch(
        title = "droppeditemtweaks.config.prevent-item-spinning",
        description = "droppeditemtweaks.config.prevent-item-spinning.description"
    )
    public boolean preventItemSpinning;

    @Slider(
        title = "droppeditemtweaks.config.dropped-stack-item-count",
        description = "droppeditemtweaks.config.dropped-stack-item-count.description",
        max = 64
    )
    public int droppedStackItemCount = 0;

    /*
    @SerialEntry public float itemScale = 1F;
    @SerialEntry public float uhcOverlay = 0F;
    @SerialEntry public List<Item> uchItemList = new ArrayList<>(List.of(Items.APPLE, Items.GOLDEN_APPLE, Items.ENCHANTED_GOLDEN_APPLE, Items.GOLD_INGOT, Items.GOLD_NUGGET, Items.GOLD_BLOCK, Items.PLAYER_HEAD));
    */
}
