package org.cyclops.energeticsheep.mixin;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.ItemModels;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.resources.Identifier;
import org.cyclops.energeticsheep.Reference;
import org.cyclops.energeticsheep.client.render.item.AnimatedEnergeticWoolChargeItemModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemModels.class)
public class MixinItemModels {

    @Inject(method = "bootstrap", at = @At("RETURN"), remap = false)
    private static void registerEnergeticWoolChargeItemModel(WritableRegistry<MapCodec<? extends ItemModel.Unbaked>> registry, CallbackInfo ci) {
        Registry.register(
                registry,
                Identifier.fromNamespaceAndPath(Reference.MOD_ID, "energetic_wool_charge_item"),
                AnimatedEnergeticWoolChargeItemModel.Unbaked.CODEC);
    }

}
