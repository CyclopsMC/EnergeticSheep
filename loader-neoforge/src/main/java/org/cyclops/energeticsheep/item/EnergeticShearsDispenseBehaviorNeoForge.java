package org.cyclops.energeticsheep.item;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.dispenser.ShearDispenseBehavior;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.energy.EnergyHandlerUtil;
import org.cyclops.energeticsheep.entity.EntityEnergeticSheepNeoForge;

import java.util.List;

/**
 * Custom dispense behavior for energetic shears that transfers energy from energetic sheep
 * to the shears instead of dropping wool.
 *
 * @author rubensworks
 */
public class EnergeticShearsDispenseBehaviorNeoForge implements DispenseBehavior {

    public static final EnergeticShearsDispenseBehaviorNeoForge INSTANCE = new EnergeticShearsDispenseBehaviorNeoForge();
    public static final MapCodec<EnergeticShearsDispenseBehaviorNeoForge> CODEC = MapCodec.unit(INSTANCE);

    private EnergeticShearsDispenseBehaviorNeoForge() {
    }

    @Override
    public DispenseResult execute(BlockSource source, ItemStack stack) {
        BlockPos blockPos = source.pos().relative(source.state().getValue(DispenserBlock.FACING));
        List<Entity> entities = source.level().getEntitiesOfClass(Entity.class, new AABB(blockPos), EntitySelector.NO_SPECTATORS);
        for (Entity entity : entities) {
            if (entity instanceof EntityEnergeticSheepNeoForge sheep) {
                EnergyHandler entityEnergy = sheep.getEnergyStorage();
                EnergyHandler itemEnergy = stack.getCapability(Capabilities.Energy.ITEM, ItemAccess.forStack(stack));
                if (entityEnergy != null && itemEnergy != null) {
                    int moved = EnergyHandlerUtil.move(entityEnergy, itemEnergy, ItemEnergeticShearsConfigCommon.usageTransferAmount, null);
                    if (moved > 0) {
                        entity.playSound(SoundEvents.SHEEP_SHEAR, 1.0F, 1.0F);
                        return DispenseResult.success(stack);
                    }
                }
                // Energetic sheep with no transferable energy - don't fall through to vanilla shearing
                return DispenseResult.stoppingFailure();
            }
        }
        // No energetic sheep found - use vanilla shearing behavior for other entities
        return ShearDispenseBehavior.INSTANCE.execute(source, stack);
    }

    @Override
    public MapCodec<EnergeticShearsDispenseBehaviorNeoForge> codec() {
        return CODEC;
    }
}
