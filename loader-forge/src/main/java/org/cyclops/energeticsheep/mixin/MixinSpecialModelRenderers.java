package org.cyclops.energeticsheep.mixin;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderers;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.resources.Identifier;
import org.cyclops.energeticsheep.Reference;
import org.cyclops.energeticsheep.client.render.blockentity.ItemEnergeticWoolChargeSpecialRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SpecialModelRenderers.class)
public class MixinSpecialModelRenderers {

    @Inject(method = "bootstrap", at = @At("RETURN"), remap = false)
    private static void registerEnergeticWoolChargeRenderer(WritableRegistry<MapCodec<? extends SpecialModelRenderer.Unbaked<?>>> registry, CallbackInfo ci) {
        Registry.register(
                registry,
                Identifier.fromNamespaceAndPath(Reference.MOD_ID, "energetic_wool_charge"),
                ItemEnergeticWoolChargeSpecialRenderer.Unbaked.CODEC
        );
    }

}
