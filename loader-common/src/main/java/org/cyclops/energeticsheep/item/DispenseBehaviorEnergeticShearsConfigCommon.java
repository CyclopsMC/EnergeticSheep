package org.cyclops.energeticsheep.item;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Registry;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import org.cyclops.cyclopscore.config.ConfigurableTypeCommon;
import org.cyclops.cyclopscore.config.configurabletypeaction.ConfigurableTypeActionRegistry;
import org.cyclops.cyclopscore.config.extendedconfig.ExtendedConfigRegistry;
import org.cyclops.cyclopscore.init.IModBase;
import org.cyclops.energeticsheep.Reference;

import java.util.List;

/**
 * Config for the dispense behavior type of the {@link ItemEnergeticShearsCommon}.
 * @author rubensworks
 */
public class DispenseBehaviorEnergeticShearsConfigCommon<M extends IModBase> extends ExtendedConfigRegistry<DispenseBehaviorEnergeticShearsConfigCommon<M>, MapCodec<? extends DispenseBehavior>, M> {

    public static final ConfigurableTypeCommon TYPE = new ConfigurableTypeCommon(true, DispenseBehaviorEnergeticShearsConfigCommon.class, new ConfigurableTypeActionRegistry<>(), "dispense_behavior_type");
    public static final ResourceKey<List<DispenseBehavior>> BEHAVIOR = ResourceKey.create(Registries.DISPENSE_BEHAVIOR, Identifier.fromNamespaceAndPath(Reference.MOD_ID, "energetic_shears"));

    public DispenseBehaviorEnergeticShearsConfigCommon(M mod, MapCodec<? extends DispenseBehavior> codec) {
        super(mod, "energetic_shears", eConfig -> codec);
    }

    @Override
    public String getTranslationKey() {
        return "dispense_behavior_type." + getMod().getModId() + "." + getNamedId();
    }

    @Override
    public ConfigurableTypeCommon getConfigurableType() {
        return TYPE;
    }

    @Override
    public Registry<MapCodec<? extends DispenseBehavior>> getRegistry() {
        return BuiltInRegistries.DISPENSE_BEHAVIOR_TYPE;
    }
}
