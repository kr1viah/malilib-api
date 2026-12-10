package kr1v.malilibApi.mixin;

import fi.dy.masa.malilib.MaLiLibReference;
//~ if >=26.4 'SharedConstants' -> 'util.DevUtil'
import net.minecraft.util.DevUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//~ if >=26.4 'SharedConstants.class' -> 'DevUtil.class'
@Mixin(DevUtil.class)
public class SharedConstantsMixin {
	//? if >=1.21.11 {
	@Shadow
	public static boolean IS_RUNNING_IN_IDE;

	@Inject(method = "<clinit>", at = @At("TAIL"), order = 10000)
	private static void preventRunningInIde(CallbackInfo ci) {
		if (IS_RUNNING_IN_IDE == MaLiLibReference.RUNNING_IN_IDE || MaLiLibReference.EXPERIMENTAL_MODE) { // might have some overlap but wtv
			IS_RUNNING_IN_IDE = false;
		}
	}
	//? }
}
