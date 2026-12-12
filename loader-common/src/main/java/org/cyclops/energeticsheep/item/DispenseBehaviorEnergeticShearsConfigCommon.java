package org.cyclops.energeticsheep.item;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import org.cyclops.cyclopscore.config.extendedconfig.DispenseBehaviorTypeConfigCommon;
import org.cyclops.cyclopscore.init.IModBase;
import org.cyclops.energeticsheep.Reference;

import java.util.List;

/**
 * Config for the dispense behavior type of the {@link ItemEnergeticShearsCommon}.
 * @author rubensworks
 */
public class DispenseBehaviorEnergeticShearsConfigCommon<M extends IModBase> extends DispenseBehaviorTypeConfigCommon<M> {

    public static final ResourceKey<List<DispenseBehavior>> BEHAVIOR = ResourceKey.create(Registries.DISPENSE_BEHAVIOR, Identifier.fromNamespaceAndPath(Reference.MOD_ID, "energetic_shears"));

    public DispenseBehaviorEnergeticShearsConfigCommon(M mod, MapCodec<? extends DispenseBehavior> codec) {
        super(mod, "energetic_shears", eConfig -> codec);
    }
}
