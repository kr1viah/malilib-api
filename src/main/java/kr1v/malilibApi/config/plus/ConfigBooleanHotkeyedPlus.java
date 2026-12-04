package kr1v.malilibApi.config.plus;

import fi.dy.masa.malilib.config.options.ConfigBoolean;
import fi.dy.masa.malilib.config.options.ConfigBooleanHotkeyed;
import fi.dy.masa.malilib.hotkeys.IHotkeyCallback;
import fi.dy.masa.malilib.hotkeys.KeyAction;
import fi.dy.masa.malilib.hotkeys.KeybindSettings;
import fi.dy.masa.malilib.interfaces.IValueChangeCallback;
import kr1v.malilibApi.InternalMalilibApi;
import kr1v.malilibApi.util.KeybindUtils;

public class ConfigBooleanHotkeyedPlus extends ConfigBooleanHotkeyed implements Plus<ConfigBoolean, ConfigBooleanHotkeyedPlus, Boolean> {
	public ConfigBooleanHotkeyedPlus(String name) {
		this(name, InternalMalilibApi.getDefaultEnabled(), "", "");
	}

	public ConfigBooleanHotkeyedPlus(String name, boolean defaultValue) {
		this(name, defaultValue, "", "");
	}

	public ConfigBooleanHotkeyedPlus(String name, boolean defaultValue, String defaultHotkey) {
		this(name, defaultValue, KeybindUtils.normalise(defaultHotkey), "");
	}

	public ConfigBooleanHotkeyedPlus(String name, boolean defaultValue, String defaultHotkey, String comment) {
		super(name, defaultValue, KeybindUtils.normalise(defaultHotkey), comment);
	}

	public ConfigBooleanHotkeyedPlus(String name, boolean defaultValue, String defaultHotkey, String comment, String prettyName, String translatedName) {
		super(name, defaultValue, KeybindUtils.normalise(defaultHotkey), comment, prettyName/*? if >=1.21 {*/, translatedName/*? }*/);
	}

	public ConfigBooleanHotkeyedPlus setSettings(KeybindSettings settings) {
		this.getKeybind().setSettings(settings);
		return this;
	}

	public ConfigBooleanHotkeyedPlus setPressCallback(IHotkeyCallback callback) {
		this.getKeybind().setCallback(callback);
		return this;
	}
	public ConfigBooleanHotkeyedPlus setContext(KeybindSettings.Context context) {
		KeybindSettings originalSettings = this.getKeybind().getSettings();
		return this.setSettings(
				KeybindSettings.create(
						context,
						originalSettings.getActivateOn(),
						originalSettings.getAllowExtraKeys(),
						originalSettings.isOrderSensitive(),
						originalSettings.isExclusive(),
						originalSettings.shouldCancel(),
						originalSettings.getAllowEmpty()
				)
		);
	}

	public ConfigBooleanHotkeyedPlus setActivateOn(KeyAction activateOn) {
		KeybindSettings originalSettings = this.getKeybind().getSettings();
		return this.setSettings(
				KeybindSettings.create(
						originalSettings.getContext(),
						activateOn,
						originalSettings.getAllowExtraKeys(),
						originalSettings.isOrderSensitive(),
						originalSettings.isExclusive(),
						originalSettings.shouldCancel(),
						originalSettings.getAllowEmpty()
				)
		);
	}

	public ConfigBooleanHotkeyedPlus setAllowExtraKeys(boolean allowExtraKeys) {
		KeybindSettings originalSettings = this.getKeybind().getSettings();
		return this.setSettings(
				KeybindSettings.create(
						originalSettings.getContext(),
						originalSettings.getActivateOn(),
						allowExtraKeys,
						originalSettings.isOrderSensitive(),
						originalSettings.isExclusive(),
						originalSettings.shouldCancel(),
						originalSettings.getAllowEmpty()
				)
		);
	}

	public ConfigBooleanHotkeyedPlus setOrderSensitive(boolean orderSensitive) {
		KeybindSettings originalSettings = this.getKeybind().getSettings();
		return this.setSettings(
				KeybindSettings.create(
						originalSettings.getContext(),
						originalSettings.getActivateOn(),
						originalSettings.getAllowExtraKeys(),
						orderSensitive,
						originalSettings.isExclusive(),
						originalSettings.shouldCancel(),
						originalSettings.getAllowEmpty()
				)
		);
	}

	public ConfigBooleanHotkeyedPlus setExclusive(boolean exclusive) {
		KeybindSettings originalSettings = this.getKeybind().getSettings();
		return this.setSettings(
				KeybindSettings.create(
						originalSettings.getContext(),
						originalSettings.getActivateOn(),
						originalSettings.getAllowExtraKeys(),
						originalSettings.isOrderSensitive(),
						exclusive,
						originalSettings.shouldCancel(),
						originalSettings.getAllowEmpty()
				)
		);
	}

	public ConfigBooleanHotkeyedPlus setShouldCancel(boolean shouldCancel) {
		KeybindSettings originalSettings = this.getKeybind().getSettings();
		return this.setSettings(
				KeybindSettings.create(
						originalSettings.getContext(),
						originalSettings.getActivateOn(),
						originalSettings.getAllowExtraKeys(),
						originalSettings.isOrderSensitive(),
						originalSettings.isExclusive(),
						shouldCancel,
						originalSettings.getAllowEmpty()
				)
		);
	}

	public ConfigBooleanHotkeyedPlus setAllowEmpty(boolean allowEmpty) {
		KeybindSettings originalSettings = this.getKeybind().getSettings();
		return this.setSettings(
				KeybindSettings.create(
						originalSettings.getContext(),
						originalSettings.getActivateOn(),
						originalSettings.getAllowExtraKeys(),
						originalSettings.isOrderSensitive(),
						originalSettings.isExclusive(),
						originalSettings.shouldCancel(),
						allowEmpty
				)
		);
	}

	@SuppressWarnings({"rawtypes", "unchecked"})
	public ConfigBooleanHotkeyedPlus setChangeCallbackCBH(IValueChangeCallback<ConfigBooleanHotkeyedPlus> callback) {
		this.setValueChangeCallback((IValueChangeCallback)callback);
		return this;
	}

	@Override
	public Boolean get() {
		return this.getBooleanValue();
	}

	@Override
	public Boolean getDefault() {
		return this.getDefaultBooleanValue();
	}

	@Override
	public void set(Boolean value) {
		this.setBooleanValue(value);
	}
}
