package kr1v.malilibApi.mixin.malilib;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import fi.dy.masa.malilib.hotkeys.KeybindMulti;
import kr1v.malilibApi.util.KeybindUtils;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(KeybindMulti.class)
public class KeybindMultiMixin {
	@WrapMethod(method = "setValueFromString")
	private void normalise(String str, Operation<Void> original) {
		original.call(KeybindUtils.normalise(str));
	}
}
