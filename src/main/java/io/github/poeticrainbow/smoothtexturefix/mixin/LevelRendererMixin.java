package io.github.poeticrainbow.smoothtexturefix.mixin;

import com.mojang.renderpearl.api.textures.FilterMode;
import io.github.poeticrainbow.smoothtexturefix.SmoothTextureFix;
import net.minecraft.client.renderer.LevelRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(LevelRenderer.class)
public class LevelRendererMixin {
    /**
     * Overrides the texture filtering for the level renderer. Might break due to synthetic method reference
     * @author PoeticRainbow
     */
    @ModifyArgs(method = "lambda$addMainPass$0", at = @At(value = "INVOKE", target = "Lcom/mojang/renderpearl/api/device/GpuDevice;createSampler(Lcom/mojang/renderpearl/api/textures/AddressMode;Lcom/mojang/renderpearl/api/textures/AddressMode;Lcom/mojang/renderpearl/api/textures/FilterMode;Lcom/mojang/renderpearl/api/textures/FilterMode;ILjava/util/OptionalDouble;)Lcom/mojang/renderpearl/api/textures/GpuSampler;"))
    private static void smoothtexturefix$override_texture_filtering(Args args) {
        if (SmoothTextureFix.config.overrideTextureFilter()) {
            for (int i = 0; i < args.size(); i++) {
                var arg = args.get(i);
                if (arg instanceof FilterMode) args.set(i, FilterMode.NEAREST);
            }
        }
    }
}
