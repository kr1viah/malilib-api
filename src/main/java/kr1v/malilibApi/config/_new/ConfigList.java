package kr1v.malilibApi.config._new;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import fi.dy.masa.malilib.config.IConfigBase;
import fi.dy.masa.malilib.config.IConfigResettable;
import fi.dy.masa.malilib.config.options.ConfigBooleanHotkeyed;
import fi.dy.masa.malilib.config.options.ConfigHotkey;
import fi.dy.masa.malilib.hotkeys.IHotkey;
import fi.dy.masa.malilib.hotkeys.IKeybind;
import fi.dy.masa.malilib.interfaces.IStringValue;
import kr1v.malilibApi.InternalMalilibApi;
import kr1v.malilibApi.interfaces.IHotkeyContainer;
import kr1v.malilibApi.interfaces.IKeybindContainer;
import kr1v.malilibApi.interfaces.IVariableHotkeyContainer;
import kr1v.malilibApi.widget.ConfigListButton;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class ConfigList<T extends IConfigBase & IConfigResettable> extends CustomConfigBase<ConfigList<T>, List<T>> implements IVariableHotkeyContainer, Iterable<T> {
	private final Supplier<T> supplier;
	private final String buttonDisplayName;
	private final List<T> list;
	private final List<T> defaultValue;

	static {
		InternalMalilibApi.registerButtonBasedConfigType(ConfigList.class, (widgetConfigOption, list, x, y, configWidth, configHeight) -> new ConfigListButton(x, y, configWidth, configHeight, list));
	}

	private final List<Runnable> runnables = new ArrayList<>();

	public ConfigList(String name, Supplier<T> supplier) {
		this(name, Arrays.asList(), supplier, "");
	}

	public ConfigList(String name, Supplier<T> supplier, String buttonDisplayName) {
		this(name, Arrays.asList(), supplier, buttonDisplayName);
	}

	public ConfigList(String name, List<T> defaultValue, Supplier<T> supplier, String buttonDisplayName) {
		this(name, defaultValue, supplier, "", buttonDisplayName, name, name);
	}

	public ConfigList(String name, Supplier<T> supplier, String comment, String buttonDisplayName) {
		this(name, Arrays.asList(), supplier, comment, buttonDisplayName);
	}

	public ConfigList(String name, List<T> defaultValue, Supplier<T> supplier, String comment, String buttonDisplayName) {
		this(name, defaultValue, supplier, comment, buttonDisplayName, name, name);
	}

	public ConfigList(String name, List<T> defaultValue, Supplier<T> supplier, String comment, String buttonDisplayName, String translatedName, String prettyName) {
		super(name, comment, translatedName, prettyName);
		this.supplier = supplier;
		this.buttonDisplayName = buttonDisplayName;
		if (!supplier.get().getName().isEmpty()) {
			throw new IllegalStateException("Please make the supplier supply with empty names!");
		}
		this.list = new ArrayList<>(defaultValue);
		this.defaultValue = defaultValue;
	}

	@Override
	public void setValueFromJsonElement(JsonElement element) {
		list.clear();
		if (element.isJsonArray()) {
			JsonArray array = element.getAsJsonArray();
			for (JsonElement element1 : array) {
				T newInstance = supplier.get();
				newInstance.setValueFromJsonElement(element1);
				list.add(newInstance);
			}
		}
		this.run();
	}

	private void run() {
		for (Runnable r : runnables) {
			r.run();
		}
	}

	@Override
	public JsonElement getAsJsonElement() {
		JsonArray array = new JsonArray();
		for (T t : list) {
			array.add(t.getAsJsonElement());
		}
		return array;
	}

	public List<T> getList() {
		return list;
	}

	public void addNewAfter(int index) {
		T newInstance = supplier.get();
		list.add(index, newInstance);
		this.run();
	}

	public void remove(int index) {
		this.list.remove(index);
		this.run();
	}

	@Override
	public boolean isModified() {
		if (defaultValue.size() != list.size()) {
			return true;
		}
		for (IConfigResettable config : list) {
			if (config.isModified()) return true;
		}
		return !defaultValue.equals(list);
	}

	// maybe I should add from the supplier and set the values to those from the default list. idk.
	@Override
	public void resetToDefault() {
		this.list.clear();
		this.list.addAll(defaultValue);
		for (IConfigResettable config : list) {
			config.resetToDefault();
		}
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder("[");

		boolean isFirst = true;
		for (T item : list) {
			if (!isFirst) {
				builder.append(", ");
			}
			if (item instanceof ConfigHotkey) {
				ConfigHotkey configHotkey = (ConfigHotkey) item;
				String stringValue = configHotkey.getStringValue();
				builder.append(stringValue.isEmpty() ? "NONE" : configHotkey.getStringValue().replace(",", " + "));
			} else if (item instanceof ConfigBooleanHotkeyed) {
				ConfigBooleanHotkeyed configBooleanHotkeyed = (ConfigBooleanHotkeyed) item;
				String stringValue = configBooleanHotkeyed.getKeybind().getStringValue();
				builder.append("(")
						.append(configBooleanHotkeyed.getStringValue())
						.append(", ")
						.append(stringValue.isEmpty() ? "NONE" : stringValue.replace(",", " + "))
						.append(")");
			} else if (item instanceof IStringValue) {
				IStringValue representable = (IStringValue) item;
				builder.append(representable.getStringValue());
			} else if (item instanceof ConfigList<?>) {
				ConfigList<?> configList = (ConfigList<?>) item;
				builder.append(configList);
			} else {
				if (item.toString().equals(toIdentityString(item))) {
					builder.append(item.getAsJsonElement().toString());
				} else {
					builder.append(item);
				}
			}
			isFirst = false;
		}

		builder.append("]");

		return builder.toString();
	}

	private static String toIdentityString(Object o) {
		return o.getClass().getName() + "@" + Integer.toHexString(System.identityHashCode(o));
	}

	public String getButtonDisplayName() {
		return buttonDisplayName;
	}

	@Override
	public List<IHotkey> getHotkeys() {
		List<IHotkey> hotkeys = new ArrayList<>();
		for (IConfigBase config : list) {
			if (config instanceof IHotkey) {
				IHotkey hotkey = (IHotkey) config;
				hotkeys.add(hotkey);
			} else if (config instanceof IHotkeyContainer) {
				IHotkeyContainer container = (IHotkeyContainer) config;
				hotkeys.addAll(container.getHotkeys());
			}
		}
		return hotkeys;
	}

	@Override
	public List<IKeybind> getKeybinds() {
		List<IKeybind> keybinds = new ArrayList<>(IVariableHotkeyContainer.super.getKeybinds());
		for (IConfigBase config : list) {
			if (config instanceof IKeybindContainer) {
				IKeybindContainer container = (IKeybindContainer) config;
				keybinds.addAll(container.getKeybinds());
			}
		}

		return keybinds.stream().distinct().collect(Collectors.toList());
	}

	@Override
	public void registerListener(Runnable toRun) {
		this.runnables.add(toRun);
	}

	@Override
	public List<T> get() {
		return this.list;
	}

	@Override
	public List<T> getDefault() {
		return this.defaultValue;
	}

	@Override
	public void set(List<T> value) {
		this.list.clear();
		this.list.addAll(value);
	}

	@Override
	public @NotNull Iterator<T> iterator() {
		return list.iterator();
	}
}
