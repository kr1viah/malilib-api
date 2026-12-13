package kr1v.malilibApi.widget;

import fi.dy.masa.malilib.gui.GuiBase;
import fi.dy.masa.malilib.gui.button.ButtonGeneric;
import fi.dy.masa.malilib.util.StringUtils;
import kr1v.malilibApi.config._new.ConfigList;
import kr1v.malilibApi.screen.ConfigListScreen;
import net.minecraft.client.Minecraft;

public class ConfigListButton extends ButtonGeneric {
	private final ConfigList<?> list;

	public ConfigListButton(int x, int y, int width, int height, ConfigList<?> list) {
		super(x, y, width, height, list.toString());
		this.list = list;
		setDisplay();
	}


	@Override
	protected boolean onMouseClickedImpl(/*? if >=1.21.10 {*/net.minecraft.client.input.MouseButtonEvent click, boolean doubleClick/*? } else {*//*int mouseX, int mouseY, int mouseButton*//*? }*/) {
		super.onMouseClickedImpl(/*? if >=1.21.10 {*/click, doubleClick/*? } else {*//*mouseX, mouseY, mouseButton*//*? }*/);
		//? if <26.2 {
		/*GuiBase.openGui(new ConfigListScreen(list, null, Minecraft.getInstance().screen));
		*///? } else {
		GuiBase.openGui(new ConfigListScreen(list, null, Minecraft.getInstance().gui.screen()));
		//? }
		return true;
	}

	//? if <1.16 {
	/*@Override
	public void render(int mouseX, int mouseY, boolean selected) {
		setDisplay();
		super.render(mouseX, mouseY, selected);
	}
	*///? } else if <1.20.1 {
	/*@Override
	public void render(int mouseX, int mouseY, boolean selected, com.mojang.blaze3d.vertex.PoseStack stack) {
		setDisplay();
		super.render(mouseX, mouseY, selected, stack);
	}
	*///? } else if <= 1.21.5 {
	/*@Override
	public void render(int mouseX, int mouseY, boolean selected, net.minecraft.client.gui.GuiGraphicsExtractor gui) {
		setDisplay();
		super.render(mouseX, mouseY, selected, gui);
	}
	*///? } else if <=1.21.10 {
	/*@Override
	public void render(net.minecraft.client.gui.GuiGraphicsExtractor gui, int mouseX, int mouseY, boolean selected) {
		setDisplay();
		super.render(gui, mouseX, mouseY, selected);
	}
	*///? } else {
	@Override
	public void render(fi.dy.masa.malilib.render.GuiContext ctx/*? if <26.4 {*//*, int mouseX, int mouseY*//*? }*/, boolean selected) {
		setDisplay();
		super.render(ctx/*? if <26.4 {*//*, mouseX, mouseY*//*? }*/, selected);
	}
	//? }

	private void setDisplay() {
		if (!this.list.getButtonDisplayName().isEmpty()) {
			this.setDisplayString(this.list.getButtonDisplayName());
			return;
		}
		String str = list.toString();
		int len = 0;
		if (str.length() > 10000) {
			str = str.substring(0, 10000);
		}
		StringBuilder builder = new StringBuilder();
		for (String c : str.codePoints()
				.mapToObj(cp -> new String(Character.toChars(cp)))
				.toArray(String[]::new)) {
			len += StringUtils.getStringWidth(c);
			if (len > this.width - 10 - StringUtils.getStringWidth(" ...")) {
				builder.append(" ...");
				break;
			} else {
				builder.append(c);
			}
		}
		this.setDisplayString(builder.toString());
	}
}
