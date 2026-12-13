package kr1v.malilibApiTest.config;

import com.google.common.collect.ImmutableList;
import fi.dy.masa.malilib.config.options.*;
import kr1v.malilibApi.annotation.Config;
import kr1v.malilibApi.annotation.Label;
import kr1v.malilibApi.config._new.ConfigButton;
//import kr1v.malilibApi.config._new.ConfigDropdown;
import kr1v.malilibApi.config._new.ConfigList;
import kr1v.malilibApi.config._new.ConfigObject;
import kr1v.malilibApi.config._new.ConfigPair;
import kr1v.malilibApi.config._new.boring.*;
import kr1v.malilibApi.config._new.boring.ConfigFloat;
import kr1v.malilibApi.config.custom.ArrayBackedCycleConfig;
import kr1v.malilibApi.config.plus.ConfigBooleanHotkeyedPlus;
import kr1v.malilibApi.config.plus.ConfigBooleanPlus;
import kr1v.malilibApi.config.plus.ConfigStringPlus;

import static kr1v.malilibApiTest.Init.MOD_ID;

@SuppressWarnings("unused")
@Config(MOD_ID)
public class MalilibConfigTest {
	@Label("MaLiLib API")
	public static final ConfigButton TEST_BUTTON = new ConfigButton("button", "button", () -> System.out.println("Hi!"));
//	public static final ConfigDropdown<String> TEST_DROPDOWN = new ConfigDropdown<>("dropdown", ImmutableList.of("Wawa", "Wawa 2", "Wawa 3", "Wawa 4", "5", "6", "seven", "eight", "9 (nine)"), "Wawa", "", "dropdown", "dropdown");
	public static final ConfigList<ConfigStringPlus> STRING_LIST = new ConfigList<>("custom_string_list", () -> new ConfigStringPlus(""));
	public static final ConfigList<ConfigPair<ConfigStringPlus, ConfigStringPlus>> STRING_LIST_PAIR = new ConfigList<>("custom_pair_string_list", () -> new ConfigPair<>("", new ConfigStringPlus(""), new ConfigStringPlus("")));
	public static class ObjectThing { public final ConfigString STRING = new ConfigStringPlus("String"); }
	public static final ConfigObject<ObjectThing> TEST_OBJECT = new ConfigObject<>("object", new ObjectThing(), MOD_ID, "");
	public static final ConfigBooleanPlus TEST_BOOLEAN_PLUS = new ConfigBooleanPlus("boolean_plus").setChangeCallback(b -> System.out.println(b.getBooleanValue()));
	public static final ConfigBooleanHotkeyedPlus TEST_BOOLEAN_HOTKEYED_PLUS = new ConfigBooleanHotkeyedPlus("boolean_hotkeyed_plus").setChangeCallbackCBH(b -> System.out.println("Is now " + b.getBooleanValue() + " and " + b.getKeybind().getStringValue()));
	public static final ConfigByte TEST_BYTE = new ConfigByte("byte");
	public static final ConfigChar TEST_CHAR = new ConfigChar("char");
	public static final ConfigFloat TEST_FLOAT = new ConfigFloat("float");
	public static final ConfigShort TEST_SHORT = new ConfigShort("short");

	@Label
	@Label("MaLiLib")
	public static final ConfigBoolean TEST_BOOLEAN = new ConfigBoolean("boolean", true, "");
	public static final ConfigBooleanHotkeyed TEST_BOOLEAN_HOTKEYED = new ConfigBooleanHotkeyed("boolean_hotkeyed", true, "", "");
	public static final ConfigColor TEST_COLOR = new ConfigColor("color", "", "");
	//? if >=1.20.1
	public static final ConfigColorList TEST_COLOR_LIST = new ConfigColorList("color_list", ImmutableList.of(), "");
	public static final ConfigDouble TEST_DOUBLE = new ConfigDouble("double", 0, "");
	public static final ConfigHotkey TEST_HOTKEY = new ConfigHotkey("hotkey", "", "");
	public static final ConfigInteger TEST_INTEGER = new ConfigInteger("integer", 0, "");
	public static final ConfigOptionList TEST_OPTION_LIST = new ArrayBackedCycleConfig<>("option_list", "", "", "", str -> str, "", new String[]{"", "awaw", "wawaw"});
	public static final ConfigString TEST_STRING = new ConfigString("string", "", "");
	public static final ConfigStringList TEST_STRING_LIST = new ConfigStringList("string_list", ImmutableList.of(), "");
}
