package com.example.bedrockelytra.mixin;

import com.example.bedrockelytra.ElytraState;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(BipedEntityModel.class)
public class BipedEntityModelMixin {
	@Redirect(
		method = "setAngles(Lnet/minecraft/entity/LivingEntity;FFFFF)V",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getFallFlyingTicks()I"))
	private int bedrockelytra$noGlidePose(LivingEntity entity) {
		return ElytraState.enabled ? 0 : entity.getFallFlyingTicks();
	}
}
