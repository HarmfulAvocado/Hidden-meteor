/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package lithium.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.pipeline.variant.LineRenderPipelineVariant;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Function;

@Mixin(RenderType.class)
public abstract class RenderTypeMixin {
    @Inject(method = "prepare", at = @At("RETURN"), cancellable = true)
    private void onPrepare(CallbackInfoReturnable<PreparedRenderType> cir) {
        PreparedRenderType prepared = cir.getReturnValue();
        if (!"lines".equals(prepared.name())) return;

        Function<OitStage, RenderPipeline> provider = prepared.pipelineProvider();
        if (provider.apply(OitStage.ACCUMULATE) != null) return;

        cir.setReturnValue(new PreparedRenderType(
            prepared.name(),
            stage -> stage == null
                ? provider.apply(null)
                : RenderPipelines.lines(new RenderPipelines.LinesParameters(LineRenderPipelineVariant.TRANSLUCENT_NO_DEPTH_WRITE, stage)),
            prepared.dynamicTransforms(),
            prepared.textures()
        ));
    }
}
