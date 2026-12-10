package kr1v.malilibApi.screen;

import fi.dy.masa.malilib.config.IConfigBase;
import fi.dy.masa.malilib.gui.GuiBase;
import fi.dy.masa.malilib.gui.GuiConfigsBase;
import fi.dy.masa.malilib.gui.widgets.WidgetListConfigOptions;
//? <26.4
//import fi.dy.masa.malilib.render.RenderUtils;
import fi.dy.masa.malilib.util.GuiUtils;
import kr1v.malilibApi.mixin.accessor.WidgetListConfigOptionsBaseAccessor;
import kr1v.malilibApi.util.ConfigUtils;
import net.minecraft.client.gui.screens.Screen;

import java.util.List;

public class ConfigObjectScreen extends GuiConfigsBase {
	protected int dialogWidth;
	protected int dialogHeight;
	protected int dialogLeft;
	protected int dialogTop;

	private final int configWidth;
	private final int configHeight;
	private final int configDistanceFromSides;
	private final int configDistanceFromTops;

	private final List<IConfigBase> configs;

	private final Screen customParent;

	public ConfigObjectScreen(List<IConfigBase> configs, Screen parent, String titleKey, int distanceFromTops, int distanceFromSides, int width, int height) {
		super(0, 0, "", parent, "", titleKey);

		this.setParent(parent);
		this.customParent = parent;

		configDistanceFromTops = distanceFromTops;
		configDistanceFromSides = distanceFromSides;
		configWidth = width;
		configHeight = height;

		this.configs = configs;
	}

	protected void centerOnScreen() {
		if (this.customParent != null) {
			this.dialogLeft = GuiUtils.getScaledWindowWidth() / 2 - this.dialogWidth / 2;
			this.dialogTop = GuiUtils.getScaledWindowHeight() / 2 - this.dialogHeight / 2;
		}
	}

	protected void setWidthAndHeight() {
		if (configDistanceFromSides != -1) {
			this.dialogWidth = GuiUtils.getScaledWindowWidth() - configDistanceFromSides;
		} else {
			if (configWidth == -1) {
				WidgetListConfigOptions listWidget = getListWidget();
				assert listWidget != null;
				this.dialogWidth = ((WidgetListConfigOptionsBaseAccessor) listWidget).getMaxLabelWidth();
				this.dialogWidth += 204 + 85;
				if (this.dialogWidth < 400) this.dialogWidth = 400;
			} else {
				this.dialogWidth = configWidth;
			}
		}
		if (configDistanceFromTops != -1) {
			this.dialogHeight = GuiUtils.getScaledWindowHeight() - configDistanceFromTops;
		} else {
			this.dialogHeight = configHeight;
		}
	}

	@Override
	public void initGui() {
		if (customParent != null && customParent instanceof GuiBase) {
			GuiBase guiBase = (GuiBase) customParent;
			guiBase.initGui();
		}
		super.initGui();
		this.setWidthAndHeight();
		this.centerOnScreen();
		this.setListPosition(this.dialogLeft + 5, this.dialogTop + 20);
		this.reCreateListWidget();
		super.initGui();

	}

	@Override
	protected int getBrowserWidth() {
		return this.dialogWidth - 14;
	}

	@Override
	protected int getBrowserHeight() {
		return this.dialogHeight - 30;
	}

	@Override
	protected WidgetListConfigOptions createListWidget(int listX, int listY) {
		return new WidgetListConfigOptions(listX, listY,
				this.getBrowserWidth(), this.getBrowserHeight(), 204/*?if <26.4 {*//*, 0.f*//*? }*/, false, this);
	}

	//? if >=1.21 {
	@Override
	protected void buildConfigSwitcher() {
	}
	//? }

	@Override
	public List<ConfigOptionWrapper> getConfigs() {
		return ConfigUtils.getConfigOptions(configs);
	}

	//? if <1.16 {
	/*@Override
	public void render(int mouseX, int mouseY, float partialTicks) {
		if (this.customParent != null) {
			this.customParent.render(mouseX, mouseY, partialTicks);
		}
		super.render(mouseX, mouseY, partialTicks);
	}
	*///? } else if <1.20.1 {
	/*@Override
	public void render(com.mojang.blaze3d.vertex.PoseStack stack, int mouseX, int mouseY, float partialTicks) {
		if (this.customParent != null) {
			this.customParent.render(stack, mouseX, mouseY, partialTicks);
		}
		super.render(stack, mouseX, mouseY, partialTicks);
	}
	*///? } else {
	@Override
	//~ if >1.21.11 'render' -> 'extractRenderState' as render
	public void extractRenderState(net.minecraft.client.gui.GuiGraphicsExtractor gui/*? if <26.4 {*//*, int mouseX, int mouseY, float partialTicks*//*? }*/) {
		if (this.customParent != null) {
			this.customParent.extractRenderState(gui/*? if <26.4 {*//*, mouseX, mouseY, partialTicks*//*? }*/);
		}

		super.extractRenderState(gui/*? if <26.4 {*//*, mouseX, mouseY, partialTicks*//*? }*/);
	}
	//~ !render
	//? }

	//? if <1.21 {
	/*@Override
	protected void drawScreenBackground(int mouseX, int mouseY) {
		RenderUtils.drawOutlinedBox(this.dialogLeft, this.dialogTop, this.dialogWidth, this.dialogHeight, 0xFF000000, COLOR_HORIZONTAL_BAR);
		super.drawScreenBackground(mouseX, mouseY);
	}
	*///? }

	//? if >=1.21 {
	@Override
	protected void drawScreenBackground(/*? if >=1.21.11 {*/fi.dy.masa.malilib.render.GuiContext/*? } else {*//*net.minecraft.client.gui.GuiGraphicsExtractor*//*? }*/ gui/*? if <26.4 {*//*, int mouseX, int mouseY*//*? }*/) {
		//? if <26.4 {
		/*RenderUtils.drawOutlinedBox(/^? if >=1.21.8 {^/gui, /^? }^/this.dialogLeft, this.dialogTop, this.dialogWidth, this.dialogHeight, 0xFF000000, COLOR_HORIZONTAL_BAR);
		*///? } else
		gui.drawOutlinedBox(this.dialogLeft, this.dialogTop, this.dialogWidth, this.dialogHeight, 0xFF000000, COLOR_HORIZONTAL_BAR);
	}
	//? }

	//? if <1.16 {
	/*@Override
	protected void drawTitle(int mouseX, int mouseY, float partialTicks) {
		this.drawStringWithShadow(this.title, this.dialogLeft + 10, this.dialogTop + 6, COLOR_WHITE);
		super.drawTitle(mouseX, mouseY, partialTicks);
	}

	*///? } else if <1.20.1 {
	/*@Override
	protected void drawTitle(com.mojang.blaze3d.vertex.PoseStack stack, int mouseX, int mouseY, float partialTicks) {
		this.drawStringWithShadow(stack, this.title, this.dialogLeft + 10, this.dialogTop + 6, COLOR_WHITE);
	}
	*///? } else {
	@Override
	protected void drawTitle(/*? if >=1.21.11 {*/fi.dy.masa.malilib.render.GuiContext/*? } else {*//*net.minecraft.client.gui.GuiGraphicsExtractor*//*? }*/ gui/*? if <26.4 {*//*, int mouseX, int mouseY, float partialTicks*//*? }*/) {
		//? if <26.4 {
		/*this.drawStringWithShadow(gui, this.title, this.dialogLeft + 10, this.dialogTop + 6, COLOR_WHITE);
		*///? } else
		gui.drawStringWithShadow(this.title, this.dialogLeft + 10, this.dialogTop + 6, COLOR_WHITE);
	}
	//? }

	@Override
	protected void closeGui(boolean showParent) {
		GuiBase.openGui(customParent);
	}
}
