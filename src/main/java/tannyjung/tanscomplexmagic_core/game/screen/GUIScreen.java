package tannyjung.tanscomplexmagic_core.game.screen;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import org.lwjgl.glfw.GLFW;
import tannyjung.tanscomplexmagic_core.RegisterGUI;
import tannyjung.tanscomplexmagic_core.outside.network.NetworkManager;

public class GUIScreen extends AbstractContainerScreen<GUIContainer> {

    public static GUIScreen gui_screen = null;
    private static boolean on_refresh_queue = false;
    public static String current_category = "";
    public static String current_name = "";
    public static String current_nbt_type = "";

    public GUIScreen(GUIContainer container, Inventory inventory, Component text) {

        super(container, inventory, text);
        gui_screen = this;
        ScreenDrawing.player_local = (LocalPlayer) container.player;

    }

    public static void close () {

        NetworkManager.runServerCore("gui", "close", new CompoundTag());
        Widget.removeAll();

        gui_screen = null;

    }

    public static void sync (LocalPlayer player_local) {

        ScreenDrawing.player_local = player_local;
        RegisterGUI.syncWidgetValues();
        ScreenDrawing.clear(true);

    }

    @Override
    public boolean keyPressed (int key, int scan, int modifier) {

        if (key == GLFW.GLFW_KEY_E) {

            {

                for (Renderable renderable : this.renderables) {

                    if (renderable instanceof EditBox box) {

                        if (box.isFocused() == true) {

                            return false;

                        }

                    }

                }

            }

        } else if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {

            {

                for (Renderable renderable : this.renderables) {

                    if (renderable instanceof EditBox box) {

                        box.setFocused(false);

                    }

                }

                return true;

            }

        }

        return super.keyPressed(key, scan, modifier);

    }

    @Override
    public boolean mouseDragged (double mouseX, double mouseY, int button, double dragX, double dragY) {

        if (this.isDragging() == true && button == 0) {

            return this.getFocused().mouseDragged(mouseX, mouseY, button, dragX, dragY);

        }

        return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);

    }

    @Override
    public void render (GuiGraphics graphic, int mouseX, int mouseY, float tick) {

        super.render(graphic, mouseX, mouseY, tick);
        ScreenDrawing.graphic = graphic;

        if (on_refresh_queue == true) {

            on_refresh_queue = false;
            refresh();

        }

    }

    @Override
    protected void renderBg (GuiGraphics graphic, float partialTicks, int mouseX, int mouseY) {

        ScreenDrawing.ComponentOverlay.Image.Storage.render();

    }

    @Override
    protected void renderLabels (GuiGraphics graphic, int mouseX, int mouseY) {

        ScreenDrawing.ComponentOverlay.Text.Storage.render();

    }

    @Override
    public void init () {

        super.init();

        current_category = "";
        current_name = "";
        current_nbt_type = "";
        refresh();

    }

    public static void setRefreshQueue () {

        on_refresh_queue = true;

    }

    private static void refresh () {

        String category = GUIManager.getCurrentCategory(ScreenDrawing.player_local);
        String name = GUIManager.getCurrentName(ScreenDrawing.player_local);

        if (current_category.equals(category) == false || current_name.equals(name) == false) {

            current_category = category;
            current_name = name;
            current_nbt_type = GUIManager.getCurrentNBTType(ScreenDrawing.player_local);

            ScreenDrawing.clear(true);
            Widget.removeAll();

        } else {

            ScreenDrawing.clear(false);

        }

        RegisterGUI.draw(category, name);

    }

    public static class Widget {

        public static void add (AbstractWidget widget) {

            gui_screen.addRenderableWidget(widget);

        }

        public static void removeAll () {

            gui_screen.clearWidgets();

        }

        public static void removeSpecific (AbstractWidget widget) {

            gui_screen.removeWidget(widget);

        }

    }

}