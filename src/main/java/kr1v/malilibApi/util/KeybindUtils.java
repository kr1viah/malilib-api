package kr1v.malilibApi.util;

public class KeybindUtils {
	public static String normalise(String input) {
		// remove whitespace
		input = input.replaceAll("\\s+", "");

		//? if >=26.3 {
		// translate old names to new names on newer versions
		input = input
				.replace("ENTER", "RETURN")
				.replace("GRAVE_ACCENT", "GRAVE")
				.replace("LEFT_SUPER", "LEFT_GUI")
				.replace("RIGHT_SUPER", "RIGHT_GUI")
				.replace("KP_ADD", "KP_PLUS")
				.replace("KP_SUBTRACT", "KP_MINUS")
				.replace("KP_EQUAL", "KP_EQUALS")
				.replace("BUTTON_1", "MOUSE_LEFT")
				.replace("BUTTON_2", "MOUSE_RIGHT")
				.replace("BUTTON_3", "MOUSE_MIDDLE")
				.replace("BUTTON_4", "MOUSE_BACK")
				.replace("BUTTON_5", "MOUSE_FORWARD")
				.replace("BUTTON_6", "MOUSE_EXTRA_3")
				.replace("BUTTON_7", "MOUSE_EXTRA_4")
				.replace("BUTTON_8", "MOUSE_EXTRA_5")
		;
		//? } else {
		/*// translate new names to old names on older versions
		input = input
				.replace("RETURN", "ENTER")
				.replace("GRAVE", "GRAVE_ACCENT")
				.replace("LEFT_GUI", "LEFT_SUPER")
				.replace("RIGHT_GUI", "RIGHT_SUPER")
				.replace("KP_PLUS", "KP_ADD")
				.replace("KP_MINUS", "KP_SUBTRACT")
				.replace("KP_EQUALS", "KP_EQUAL")
				.replace("MOUSE_LEFT", "BUTTON_1")
				.replace("MOUSE_RIGHT", "BUTTON_2")
				.replace("MOUSE_MIDDLE", "BUTTON_3")
				.replace("MOUSE_BACK", "BUTTON_4")
				.replace("MOUSE_FORWARD", "BUTTON_5")
				.replace("MOUSE_EXTRA_3", "BUTTON_6")
				.replace("MOUSE_EXTRA_4", "BUTTON_7")
				.replace("MOUSE_EXTRA_5", "BUTTON_8")
		;
		*///? }

		return input;
	}
}
