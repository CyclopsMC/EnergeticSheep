package org.cyclops.energeticsheep.item;


import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ShearsItem;
import org.cyclops.cyclopscore.RegistryEntriesCommon;
import org.cyclops.cyclopscore.config.ConfigurablePropertyCommon;
import org.cyclops.cyclopscore.config.ModConfigLocation;
import org.cyclops.cyclopscore.config.extendedconfig.ItemConfigCommon;
import org.cyclops.cyclopscore.init.IModBase;

import java.util.function.BiFunction;

/**
 * Config for the {@link ItemEnergeticShearsCommon}.
 * @author rubensworks
 *
 */
public class ItemEnergeticShearsConfigCommon<M extends IModBase> extends ItemConfigCommon<M> {

    @ConfigurablePropertyCommon(category = "item", comment = "The amount of energy this item can hold.", requiresMcRestart = true, isCommandable = true, configLocation = ModConfigLocation.SYNCED)
    public static int capacity = 1000000;

    @ConfigurablePropertyCommon(category = "item", comment = "How much energy should be transferred on each usage.", isCommandable = true, configLocation = ModConfigLocation.SYNCED)
    public static int usageTransferAmount = 100000;

    @ConfigurablePropertyCommon(category = "item", comment = "How much the regular shear action should consume.", isCommandable = true, configLocation = ModConfigLocation.SYNCED)
    public static int shearConsumption = 100;

    public ItemEnergeticShearsConfigCommon(M mod, BiFunction<ItemConfigCommon<M>, Item.Properties, ? extends Item> elementConstructor) {
        super(
                mod,
                "energetic_shears",
                elementConstructor
        );
    }

    protected static Item.Properties getProperties(Item.Properties properties) {
        return properties
                .component(RegistryEntriesCommon.COMPONENT_ENERGY_STORAGE.value(), 0)
                .delayedComponent(DataComponents.TOOL, ShearsItem::createToolProperties)
                .durability(1)
                .dispensed(DispenseBehaviorEnergeticShearsConfigCommon.BEHAVIOR);
    }
}
