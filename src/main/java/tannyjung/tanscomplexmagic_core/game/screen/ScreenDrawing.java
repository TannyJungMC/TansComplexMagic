package tannyjung.tanscomplexmagic_core.game.screen;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.*;
import net.minecraft.client.gui.screens.ConfirmLinkScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import tannyjung.tanscomplexmagic_core.Core;
import tannyjung.tanscomplexmagic_core.outside.FileManager;
import tannyjung.tanscomplexmagic_core.outside.NetworkManager;
import tannyjung.tanscomplexmagic_core.outside.OutsideUtils;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.net.URI;
import java.util.*;

public class ScreenDrawing {

    public static final double NORMAL_FONT_SCALE = 0.67;

    public static GuiGraphics graphic = null;
    public static LocalPlayer player_local = null;

    public static void clear (boolean include_widget) {

        ComponentOverlay.Text.Storage.clear();
        ComponentOverlay.Image.Storage.clear();

        if (include_widget == true) {

            ComponentWidget.clear();

        }

    }

    public static class Position {

        private static int posX = 0;
        private static int posZ = 0;
        private static final Map<Integer, Integer> markX = new HashMap<>();
        private static final Map<Integer, Integer> markZ = new HashMap<>();

        public static void set (Anchor.Type type, int posX, int posZ) {

            Anchor.set(type);
            setX(posX);
            setZ(posZ);

        }

        public static void setX (int posX) {

            Position.posX = posX;

        }

        public static void setZ (int posZ) {

            Position.posZ = posZ;

        }

        public static void add (int sizeX, int sizeZ) {

            addX(sizeX);
            addZ(sizeZ);

        }

        public static void addX (int size) {

            posX = posX + size;

        }

        public static void addZ (int size) {

            posZ = posZ + size;

        }

        public static void setMark (int identity) {

            setMarkX(identity);
            setMarkZ(identity);

        }

        public static void setMarkX (int identity) {

            markX.put(identity, posX);

        }

        public static void setMarkZ (int identity) {

            markZ.put(identity, posZ);

        }

        public static void returnMark (int identity) {

            returnMarkX(identity);
            returnMarkZ(identity);

        }

        public static void returnMarkX (int identity) {

            posX = markX.get(identity);

        }

        public static void returnMarkZ (int identity) {

            posZ = markZ.get(identity);

        }

    }

    public static class Anchor {

        private static Type type = Type.CENTER;
        private static int at_screenX = 0;
        private static int at_screenZ = 0;
        private static int at_graphicX = 0;
        private static int at_graphicZ = 0;

        public enum Type {

            CENTER,
            TOP_LEFT,
            CENTER_LEFT

        }

        private static void set (Type type) {

            Anchor.type = type;

            if (GUIScreen.gui_screen != null) {

                at_screenX = GUIScreen.gui_screen.width;
                at_screenZ = GUIScreen.gui_screen.height;

            }

            if (ScreenDrawing.graphic == null) {

                at_graphicX = 0;
                at_graphicZ = 0;

            } else {

                at_graphicX = graphic.guiWidth();
                at_graphicZ = graphic.guiHeight();

            }

            if (type == Type.CENTER) {

                at_screenX = at_screenX / 2;
                at_screenZ = at_screenZ / 2;
                at_graphicX = at_graphicX / 2;
                at_graphicZ = at_graphicZ / 2;

            } else if (type == Type.TOP_LEFT) {

                at_screenX = 0;
                at_screenZ = 0;
                at_graphicX = 0;
                at_graphicZ = 0;

            } else if (type == Type.CENTER_LEFT) {

                at_screenX = 0;
                at_screenZ = at_screenZ / 2;
                at_graphicX = 0;
                at_graphicZ = at_graphicZ / 2;

            }

        }

    }

    public static class ComponentOverlay {

        public static class Text {

            private static void draw (double scale, boolean shadow, String text) {

                if (ScreenDrawing.graphic == null) {

                    return;

                }

                int posX = Anchor.at_graphicX + Position.posX;
                int posZ = Anchor.at_graphicZ + Position.posZ;
                posX = (int) Math.round(posX / scale);
                posZ = (int) Math.round(posZ / scale);

            /*
            (1.20.1) (1.21.1)
            graphic.pose().pushPose();
            graphic.pose().scale((float) scale, (float) scale, 1.0f);
            graphic.drawString(Minecraft.getInstance().font, text, posX, posZ, 0, shadow);
            graphic.pose().popPose();
            (1.21.8)
            graphic.pose().pushMatrix();
            graphic.pose().scale((float) scale, (float) scale);
            graphic.drawString(Minecraft.getInstance().font, text, posX, posZ, 0, shadow);
            graphic.pose().popMatrix();
            */
                graphic.pose().pushPose();
                graphic.pose().scale((float) scale, (float) scale, 1.0f);
                graphic.drawString(Minecraft.getInstance().font, text, posX, posZ, 0, shadow);
                graphic.pose().popPose();

            }

            public static void drawBasic (double scale, String text) {

                Storage.add(scale, false, text);
                Position.addZ((int) Math.round(8 * scale));

            }

            public static void drawParagraph (int length_per_line, String text) {

                Map<Integer, StringBuilder> paragraph = new HashMap<>();
                int line = 0;
                int width = 0;
                int width_all = 0;

                for (String word : text.split(" ")) {

                    word = word + " ";
                    width = (int) (Minecraft.getInstance().font.width(word) * NORMAL_FONT_SCALE);

                    if (width_all + width < length_per_line) {

                        width_all = width_all + width;

                    } else {

                        line = line + 1;
                        width_all = width;

                    }

                    paragraph.computeIfAbsent(line, create -> new StringBuilder()).append(word);

                }

                for (Map.Entry<Integer, StringBuilder> entry : paragraph.entrySet()) {

                    Storage.add(NORMAL_FONT_SCALE, false, entry.getValue().toString());
                    Position.addZ(8);

                }

            }

            public static void drawParagraphBulletedList (int length_per_line, String text) {

                int posX = Position.posX;
                int posZ = Position.posZ;
                drawBasic(NORMAL_FONT_SCALE, "-");
                Position.set(Anchor.type, posX + 8, posZ);
                drawParagraph(length_per_line - 8, text);
                Position.setX(posX);

            }

            private static void drawCentered (boolean is_side, boolean is_side_left, boolean have_shadow, double scale, String text) {

                int posX = Position.posX;
                int posZ = Position.posZ - (int) Math.round(((Minecraft.getInstance().font.lineHeight - 1) * scale) / 2.0);
                int sizeX = (int) Math.round(Minecraft.getInstance().font.width(text) * scale);

                if (is_side == true) {

                    if (is_side_left == false) {

                        posX = posX - sizeX;

                    }

                } else {

                    posX = posX - (int) Math.round(sizeX / 2.0);

                }

                Position.set(Anchor.type, posX, posZ);
                Storage.add(scale, have_shadow, text);
                Position.addZ((int) Math.round(8 * scale));

            }

            public static void drawCenteredBasic (double scale, String text) {

                drawCentered(false, false, false, scale, text);

            }

            public static void drawCenteredBasicWithShadow (double scale, String text) {

                drawCentered(false, false, true, scale, text);

            }

            public static void drawCenteredSideLeft (double scale, String text) {

                drawCentered(true, false, false, scale, text);

            }

            public static void drawCenteredSideRight (double scale, String text) {

                drawCentered(true, true, false, scale, text);

            }

            public static class Storage {

                private static final List<Object[]> list = new ArrayList<>();

                private static void clear () {

                    list.clear();

                }

                public static void render () {

                    for (Object[] objects : new ArrayList<>(list)) {

                        Position.set(Anchor.type, (int) objects[0], (int) objects[1]);
                        draw((double) objects[2], (boolean) objects[3], (String) objects[4]);

                    }

                }

                private static void add (double scale, boolean shadow, String text) {

                    if (GUIScreen.gui_screen == null) {

                        draw(scale, shadow, text);

                    } else {

                        int posX = Position.posX;
                        int posZ = Position.posZ;
                        Storage.list.add(new Object[]{posX, posZ, scale, shadow, text});

                    }

                }

            }

        }
        
        public static class Image {

            private static void draw (int overall_sizeX, int overall_sizeZ, int slideX, int slideZ, int split_sizeX, int split_sizeZ, String path) {

                if (ScreenDrawing.graphic == null) {

                    return;

                }

                int posX = Anchor.at_graphicX + Position.posX;
                int posZ = Anchor.at_graphicZ + Position.posZ;
                ResourceLocation location = ResourceLocation.parse(path);

                if (Minecraft.getInstance().getTextureManager().getTexture(location) == null) {

                    FileManager.writeTXT(Core.path_folder_config + "/status.txt", "Error texture -> " + path, false);
                    return;

                }

                graphic.blit(location, posX, posZ, slideX, slideZ, split_sizeX, split_sizeZ, overall_sizeX, overall_sizeZ);

            }

            public static void drawBasic (int sizeX, int sizeZ, String path) {

                Storage.add(sizeX, sizeZ, 0, 0, sizeX, sizeZ, path);

            }

            public static void drawSplit (int overall_sizeX, int overall_sizeZ, boolean is_horizontal, int piece_count, int choose, String path) {

                int split_sizeX = 0;
                int split_sizeZ = 0;
                int slideX = 0;
                int slideZ = 0;

                if (is_horizontal == true) {

                    split_sizeX = overall_sizeX / piece_count;
                    split_sizeZ = overall_sizeZ;
                    slideX = split_sizeX * choose;
                    slideZ = overall_sizeZ;

                } else {

                    split_sizeX = overall_sizeX;
                    split_sizeZ = overall_sizeZ / piece_count;
                    slideX = overall_sizeX;
                    slideZ = split_sizeZ * choose;

                }

                Storage.add(overall_sizeX, overall_sizeZ, slideX, slideZ, split_sizeX, split_sizeZ, path);

            }

            public static void drawOnline (int sizeX, int sizeZ, String url, String path_loading, String path_fail) {

                String id = Storage.online_id.get(url);

                if (id == null) {

                    id = "tannyjung:online_image_" + (Storage.online_id.size() + 1) + ".png";
                    Storage.online_id.put(url, id);
                    Storage.online_status.put(id, "loading");
                    String id_final = id;

                    Core.thread.submit(() -> {

                        {

                            if (OutsideUtils.isURLAvailable(url) == true) {

                                try {

                                    BufferedImage buffer = ImageIO.read(URI.create(url).toURL());
                                    NativeImage native_image = new NativeImage(buffer.getWidth(), buffer.getHeight(), false);

                                    // Color Convert
                                    {

                                        int argb = 0;
                                        int a = 0;
                                        int r = 0;
                                        int g = 0;
                                        int b = 0;
                                        int abgr = 0;

                                        for (int scanY = 0; scanY < buffer.getHeight(); scanY++) {

                                            for (int scanX = 0; scanX < buffer.getWidth(); scanX++) {

                                                argb = buffer.getRGB(scanX, scanY);
                                                a = (argb >>> 24) & 0xFF;
                                                r = (argb >>> 16) & 0xFF;
                                                g = (argb >>> 8) & 0xFF;
                                                b = (argb) & 0xFF;
                                                abgr = (a << 24) | (b << 16) | (g << 8) | r;

                                            /*
                                            (1.20.1) (1.21.1)
                                            native_image.setPixelRGBA(scanX, scanY, abgr);
                                            (1.21.8)
                                            native_image.setPixelABGR(scanX, scanY, abgr);
                                            */
                                                native_image.setPixelRGBA(scanX, scanY, abgr);

                                            }

                                        }

                                    }

                                    /*
                                    (1.20.1) (1.21.1)
                                    Minecraft.getInstance().getTextureManager().register(ResourceLocation.parse(id_final), new DynamicTexture(native_image));
                                    (1.21.8)
                                    Minecraft.getInstance().getTextureManager().register(location, new DynamicTexture(() -> "test", native_image));
                                    */
                                    Minecraft.getInstance().getTextureManager().register(ResourceLocation.parse(id_final), new DynamicTexture(native_image));

                                    Storage.online_status.put(id_final, "available");

                                } catch (Exception exception) {

                                    OutsideUtils.exception(new Exception(), exception, "");
                                    Storage.online_status.put(id_final, "fail");

                                }

                            } else {

                                Storage.online_status.put(id_final, "fail");

                            }

                        }

                    });

                }

                String status = Storage.online_status.get(id);

                if (status.equals("loading") == true) {

                    id = path_loading;

                } else if (status.equals("fail") == true) {

                    id = path_fail;

                }

                if (id.isEmpty() == true) {

                    return;

                }

                Storage.add(sizeX, sizeZ, 0, 0, sizeX, sizeZ, id);

            }

            public static class Storage {

                private static final List<Object[]> image = new ArrayList<>();
                private static final Map<String, String> online_id = new HashMap<>();
                private static final Map<String, String> online_status = new HashMap<>();

                private static void clear () {

                    image.clear();

                }

                public static void render () {

                    for (Object[] objects : new ArrayList<>(image)) {

                        Position.set(Anchor.type, (int) objects[0], (int) objects[1]);
                        draw((int) objects[2], (int) objects[3], (int) objects[4], (int) objects[5], (int) objects[6], (int) objects[7], (String) objects[8]);

                    }

                }

                private static void add (int overall_sizeX, int overall_sizeZ, int slideX, int slideZ, int split_sizeX, int split_sizeZ, String path) {

                    if (GUIScreen.gui_screen == null) {

                        draw(overall_sizeX, overall_sizeZ, slideX, slideZ, split_sizeX, split_sizeZ, path);

                    } else {

                        int posX = Position.posX;
                        int posZ = Position.posZ;
                        image.add(new Object[]{posX, posZ, overall_sizeX, overall_sizeZ, slideX, slideZ, split_sizeX, split_sizeZ, path});

                    }

                }

            }
            
        }

    }

    public static class ComponentWidget {

        private static void clear () {

            ComponentWidget.Shape.map.clear();
            ComponentWidget.ButtonNormal.map.clear();
            ComponentWidget.ButtonImage.map.clear();
            ComponentWidget.TextBox.map.clear();
            ComponentWidget.Slider.map.clear();
            ComponentWidget.Radio.set.clear();

        }

        public static class ButtonNormal {

            private static final Map<String, Button> map = new HashMap<>();

            private static void draw (int sizeX, int sizeZ, boolean is_active, boolean is_lock, Runnable runnable) {

                int posX = Position.posX;
                int posZ = Position.posZ;
                String key = posX + "/" + posZ;
                Button button = map.get(key);

                if (button == null) {

                    button = Button.builder(Component.empty(), create -> {

                        runnable.run();

                    }).build();

                    button.setPosition(Anchor.at_screenX + posX, Anchor.at_screenZ + posZ);
                    button.setSize(sizeX, sizeZ);

                    if (GUIScreen.gui_screen != null) {

                        GUIScreen.Widget.add(button);
                        map.put(key, button);

                    }

                }

                button.active = is_active == true && is_lock == false;
                Position.addZ(sizeZ);

            }

            public static void drawBasic (int sizeX, int sizeZ, Runnable runnable) {

                drawBasicLockable(sizeX, sizeZ, true, false, runnable);

            }

            public static void drawBasicLockable (int sizeX, int sizeZ, boolean is_active, boolean is_lock, Runnable runnable) {

                draw(sizeX, sizeZ, is_active, is_lock, runnable);

            }

            public static void drawText (int length, String text, Runnable runnable) {

                drawTextLockable(length, true, false, "", text, runnable);

            }

            public static void drawTextLockable (int length, boolean is_active, boolean is_lock, String text_lock, String text_unlock, Runnable runnable) {

                drawBasicLockable(length, 11, is_active, is_lock, runnable);

                // Ingredient
                {

                    String text = "";

                    if (is_active == true && is_lock == false) {

                        text = "§f" + text_unlock;

                    } else {

                        text = "§c" + text_lock;

                    }

                    int posX = Position.posX;
                    int posZ = Position.posZ;
                    Position.add(length / 2, -5);
                    ComponentOverlay.Text.drawCenteredBasicWithShadow(NORMAL_FONT_SCALE, text);
                    Position.set(Anchor.type, posX, posZ);

                }

            }

            public static void drawTextURL (int length, String text, String url) {

                drawText(length, text, () -> {

                    Screen screen_original = Minecraft.getInstance().screen;

                    Minecraft.getInstance().setScreen(new ConfirmLinkScreen(test -> {

                        if (test == true) {

                            Util.getPlatform().openUri(url);

                        }

                        Minecraft.getInstance().setScreen(screen_original);

                    }, url, true));

                });

            }

        }

        public static class ButtonImage {

            private static final Map<String, ImageButton> map = new HashMap<>();

            public static void draw (int sizeX, int sizeZ, boolean is_horizontal, boolean is_active, boolean is_lock, String path, Runnable runnable) {
                
                if (is_horizontal == true) {

                    sizeX = sizeX / 2;

                } else {

                    sizeZ = sizeZ / 2;

                }

                int posX = Position.posX;
                int posZ = Position.posZ;
                String key = posX + "/" + posZ;
                ImageButton button = map.get(key);

                if (button == null) {

                    ResourceLocation location = ResourceLocation.parse(path);

                    button = new ImageButton(Anchor.at_screenX + posX, Anchor.at_screenZ + posZ, sizeX, sizeZ, new WidgetSprites(location, location), create -> {

                        runnable.run();

                    }) {

                        @Override
                        public void renderWidget (GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {

                            int offsetX = 0;
                            int offsetZ = 0;
                            int multiply_width = 1;
                            int multiply_height = 1;

                            if (isHoveredOrFocused() == true) {

                                if (is_horizontal == true) {

                                    offsetX = width;

                                } else {

                                    offsetZ = height;

                                }

                            }

                            if (is_horizontal == true) {

                                multiply_width = 2;

                            } else {

                                multiply_height = 2;

                            }

                            guiGraphics.blit(sprites.get(true, isHoveredOrFocused()), getX(), getY(), offsetX, offsetZ, width, height, width * multiply_width, height * multiply_height);

                        }

                    };

                    button.active = is_active == true && is_lock == false;

                    if (GUIScreen.gui_screen != null) {

                        GUIScreen.Widget.add(button);
                        map.put(key, button);

                    }

                }

                Position.addZ(sizeZ);

            }

        }

        public static class TextBox {

            private static final Map<String, EditBox> map = new HashMap<>();

            private static void draw (int length, boolean is_active, boolean is_lock, String nbt_category, String nbt_name, String text_lock) {

                int posX = Position.posX;
                int posZ = Position.posZ;
                String key = posX + "/" + posZ;
                EditBox box = map.get(key);

                if (box == null) {

                    EditBox box_new = new EditBox(Minecraft.getInstance().font, Anchor.at_screenX + posX, Anchor.at_screenZ + posZ, length, 14, Component.empty());
                    box_new.setMaxLength(10000);
                    box_new.setTextShadow(false);

                    box_new.setResponder(value -> {

                        if (box_new.isFocused() == false) {

                            return;

                        }

                        CompoundTag extra = new CompoundTag();
                        extra.putString("nbt_category", nbt_category);
                        extra.putString("nbt_name", nbt_name);
                        extra.putString("nbt_value", value);
                        NetworkManager.runServer("gui", "text_box", extra);

                    });

                    box = box_new;

                    if (GUIScreen.gui_screen != null) {

                        GUIScreen.Widget.add(box);
                        map.put(key, box);

                    }

                }

                if (is_active == false || is_lock == true) {

                    box.active = false;
                    box.setEditable(false);

                } else {

                    if (box.isFocused() == false) {

                        box.setValue(GUIManager.NBT.getText(player_local, nbt_category, nbt_name));

                    }

                }

                // Ingredient
                {

                    if (is_lock == true) {

                        Position.add(9 + (box.getWidth() / 2), 15);
                        ComponentOverlay.Text.drawCenteredBasic(NORMAL_FONT_SCALE, text_lock);

                    }

                }

                Position.set(Anchor.type, posX, posZ + 14);

            }

            public static void drawBasic (int length, String nbt_category, String nbt_name) {

                drawBasicLockable(length, true, false, nbt_category, nbt_name, "");

            }

            public static void drawBasicLockable (int length, boolean is_active, boolean is_lock, String nbt_category, String nbt_name, String text_lock) {

                draw(length, is_active, is_lock, nbt_category, nbt_name, text_lock);

            }

            public static void drawText (int length, String nbt_category, String nbt_name, String text) {

                drawTextLockable(length, true, false, nbt_category, nbt_name, text, "");

            }

            public static void drawTextLockable (int length, boolean is_active, boolean is_lock, String nbt_category, String nbt_name, String text, String text_lock) {

                // Ingredient
                {

                    ComponentOverlay.Text.drawBasic(NORMAL_FONT_SCALE, text);

                }

                Position.addZ(4);
                drawBasicLockable(length, is_active, is_lock, nbt_category, nbt_name, text_lock);

            }

        }

        public static class Slider {

            private static final Map<String, AbstractSliderButton> map = new HashMap<>();

            private static void draw (int length, boolean is_active, boolean is_lock, double value_min, double value_max, double value_move, String nbt_category, String nbt_name) {

                int posX = Position.posX;
                int posZ = Position.posZ;
                String key = posX + "/" + posZ;

                AbstractSliderButton slider = map.get(key);

                if (slider != null) {

                    map.remove(key);
                    GUIScreen.Widget.removeSpecific(slider);

                }

                double range = Math.abs(value_max - value_min);
                double value_default = 0;

                // Get Default Value
                {

                        double value = GUIManager.NBT.getNumber(player_local, nbt_category, nbt_name);
                        value_default = (value - value_min) / range;

                        if (value_default < 0.0 || value_default > 1.0) {

                            double set = 0;

                            if (range == 0 || value_default < 0.0) {

                                value_default = 0;
                                set = value_min;

                            } else {

                                value_default = 1.0;
                                set = value_max;

                            }

                            CompoundTag extra = new CompoundTag();
                            extra.putString("nbt_category", nbt_category);
                            extra.putString("nbt_name", nbt_name);
                            extra.putDouble("nbt_value", set);
                            NetworkManager.runServer("gui", "slider", extra);

                        }

                    }

                slider = new AbstractSliderButton(Anchor.at_screenX + posX, Anchor.at_screenZ + posZ, length, 6, Component.empty(), value_default) {

                    private double value_current = value_min - 1;

                    @Override
                    protected void updateMessage() {
                    }

                    @Override
                    protected void applyValue() {

                        double value = this.value * range;

                        if (value_min >= value_move || value > Math.abs(value_min - value_move)) {

                            value = value + value_min;

                        }

                        value = Math.round(value / value_move) * value_move;

                        if (value < value_min) {

                            value = value_min;

                        }

                        this.value = (value - value_min) / range;

                        if (value_current != value) {

                            value_current = value;
                            GUIManager.NBT.setNumber(player_local, nbt_category, nbt_name, value);
                            GUIScreen.setRefreshQueue();

                        }

                    }

                    @Override
                    public void onRelease(double p_93609_, double p_93610_) {

                        super.onRelease(p_93609_, p_93610_);
                        CompoundTag extra = new CompoundTag();
                        extra.putString("nbt_category", nbt_category);
                        extra.putString("nbt_name", nbt_name);
                        extra.putDouble("nbt_value", value_current);
                        NetworkManager.runServer("gui", "slider", extra);

                    }

                };

                if (range == 0) {

                    slider.active = false;

                } else {

                    slider.active = is_active == true && is_lock == false;

                }

                if (GUIScreen.gui_screen != null) {

                    GUIScreen.Widget.add(slider);
                    map.put(key, slider);

                }

                Position.addZ(6);

            }

            public static void drawBasic (int length, double value_min, double value_max, double value_move, String nbt_category, String nbt_name) {

                drawBasicLockable(length, true, false, value_min, value_max, value_move, nbt_category, nbt_name);

            }

            public static void drawBasicLockable (int length, boolean is_active, boolean is_lock, double value_min, double value_max, double value_move, String nbt_category, String nbt_name) {

                draw(length, is_active, is_lock, value_min, value_max, value_move, nbt_category, nbt_name);

            }

            public static void drawText (int length, double value_min, double value_max, double value_move, String nbt_category, String nbt_name, String text) {

                drawTextWithSuffix(length, value_min, value_max, value_move, nbt_category, nbt_name, text, "");

            }

            public static void drawTextWithSuffix (int length, double value_min, double value_max, double value_move, String nbt_category, String nbt_name, String text, String suffix) {

                // Ingredient
                {

                    double value_default = GUIManager.NBT.getNumber(player_local, nbt_category, nbt_name);
                    StringBuilder builder = new StringBuilder();
                    builder.append(text).append(" ");

                    // Number Show
                    {

                        builder.append("(");

                        if (value_default % 1 == 0) {

                            builder.append((int) value_default);

                        } else {

                            builder.append(value_default);

                        }

                        if (value_min == 0 || value_min == 1) {

                            builder.append("/");

                            if (value_default % 1 == 0) {

                                builder.append((int) value_max);

                            } else {

                                builder.append(value_max);

                            }

                        }

                        builder.append(")");

                    }

                    builder.append(" ").append(suffix);
                    ComponentOverlay.Text.drawBasic(NORMAL_FONT_SCALE, builder.toString());

                }

                Position.addZ(4);
                drawBasicLockable(length, true, false, value_min, value_max, value_move, nbt_category, nbt_name);

            }

        }

        public static class Shape {

            private static final Map<String, Button> map = new HashMap<>();

            private static void drawLockedButton (int sizeX, int sizeZ) {

                int posX = Position.posX;
                int posZ = Position.posZ;
                String key = posX + "/" + posZ;
                Button button = map.get(key);

                if (button == null) {

                    button = Button.builder(Component.empty(), create -> {}).build();
                    button.setPosition(Anchor.at_screenX + posX, Anchor.at_screenZ + posZ);
                    button.setSize(sizeX, sizeZ);
                    button.active = false;

                    if (GUIScreen.gui_screen != null) {

                        GUIScreen.Widget.add(button);
                        map.put(key, button);

                    }

                }

            }

        }

        public static class Switch {

            private static void draw (boolean is_active, boolean is_lock, String nbt_category, String nbt_name) {

                boolean value = GUIManager.NBT.getLogic(player_local, nbt_category, nbt_name);

                Runnable runnable = () -> {

                    CompoundTag tag = new CompoundTag();
                    tag.putString("nbt_category", nbt_category);
                    tag.putString("nbt_name", nbt_name);
                    NetworkManager.runServer("gui", "switch", tag);

                };

                ButtonNormal.drawBasicLockable(6, 6, is_active && value == false, is_lock, runnable);
                Position.addZ(-6);
                Position.addX(6);
                ButtonNormal.drawBasicLockable(6, 6, is_active && value == true, is_lock, runnable);
                Position.addX(-6);

            }

            public static void drawBasic (String nbt_category, String nbt_name) {

                drawBasicLockable(true, false, nbt_category, nbt_name);

            }

            public static void drawBasicLockable (boolean is_active, boolean is_lock, String nbt_category, String nbt_name) {

                drawTextLockable(is_active, is_lock, nbt_category, nbt_name, "");

            }

            public static void drawText (String nbt_category, String nbt_name, String text) {

                drawTextLockable(true, false, nbt_category, nbt_name, text);

            }

            public static void drawTextLockable (boolean is_active, boolean is_lock, String nbt_category, String nbt_name, String text) {

                draw(is_active, is_lock, nbt_category, nbt_name);

                // Ingredient
                {

                    if (text.isEmpty() == false) {

                        int posX = Position.posX;
                        int posZ = Position.posZ;
                        Position.add(16, -2);
                        ComponentOverlay.Text.drawCenteredSideRight(NORMAL_FONT_SCALE, text);
                        Position.set(Anchor.type, posX, posZ);

                    }

                }

            }

        }

        public static class Radio {

            private static final Set<String> set = new HashSet<>();

            private static void draw (boolean is_active, boolean is_lock, String nbt_category, String nbt_name, String[] nbt_values, Runnable runnable) {

                int posX = Position.posX;
                int posZ = Position.posZ;
                String key = posX + "/" + posZ;

                if (set.contains(key) == false) {

                    set.add(key);

                    // Start Auto Sync
                    {

                        String current = GUIManager.NBT.getText(player_local, nbt_category, nbt_name);
                        boolean have_current = false;

                        for (String scan : nbt_values) {

                            if (scan.equals(current) == true) {

                                have_current = true;
                                break;

                            }

                        }

                        if (have_current == false) {

                            CompoundTag extra = new CompoundTag();
                            extra.putString("nbt_category", nbt_category);
                            extra.putString("nbt_name", nbt_name);
                            extra.putString("nbt_value", nbt_values[0]);
                            NetworkManager.runServer("gui", "radio", extra);

                        }

                    }

                }

                boolean is_first = true;
                boolean is_select = false;
                int scanX = 0;
                int scanZ = 0;

                for (String scan : nbt_values) {

                    if (is_first == true) {

                        is_first = false;

                    } else {

                        Position.addZ(2);

                    }

                    is_select = GUIManager.NBT.getText(player_local, nbt_category, nbt_name).equals(scan) == true;
                    String scan_final = scan;

                    ButtonNormal.drawBasicLockable(6, 6, is_active, is_lock == true || is_select == true, () -> {

                        CompoundTag extra = new CompoundTag();
                        extra.putString("nbt_category", nbt_category);
                        extra.putString("nbt_name", nbt_name);
                        extra.putString("nbt_value", scan_final);
                        NetworkManager.runServer("gui", "radio", extra);

                        if (runnable != null) {

                            runnable.run();

                        }

                    });

                    // Ingredient
                    {

                        if (is_select == true) {

                            scan = "§8" + scan;

                        } else {

                            scan = "§7" + scan;

                        }

                        scanX = Position.posX;
                        scanZ = Position.posZ;
                        Position.add(10, -2);
                        ComponentOverlay.Text.drawCenteredSideRight(NORMAL_FONT_SCALE, scan);

                    }

                    Position.set(Anchor.type, scanX, scanZ);

                }

            }

            public static void drawBasic (String nbt_category, String nbt_name, String[] nbt_values) {

                drawBasicLockable(true, false, nbt_category, nbt_name, nbt_values);

            }

            public static void drawBasicLockable (boolean is_active, boolean is_lock, String nbt_category, String nbt_name, String[] nbt_values) {

                draw(is_active, is_lock, nbt_category, nbt_name, nbt_values, null);

            }

            public static void drawBasicTrigger (String nbt_category, String nbt_name, String[] nbt_values, Runnable runnable) {

                drawBasicTriggerLockable(true, false, nbt_category, nbt_name, nbt_values, runnable);

            }

            public static void drawBasicTriggerLockable (boolean is_active, boolean is_lock, String nbt_category, String nbt_name, String[] nbt_values, Runnable runnable) {

                draw(is_active, is_lock, nbt_category, nbt_name, nbt_values, runnable);

            }

            public static void drawTopic (String topic, String nbt_category, String nbt_name, String[] nbt_values) {

                drawTopicLockable(true, false, topic, nbt_category, nbt_name, nbt_values);

            }

            public static void drawTopicLockable (boolean is_active, boolean is_lock, String topic, String nbt_category, String nbt_name, String[] nbt_values) {

                drawTopicTriggerLockable(is_active, is_lock, topic, nbt_category, nbt_name, nbt_values, null);

            }

            public static void drawTopicTrigger (String topic, String nbt_category, String nbt_name, String[] nbt_values, Runnable runnable) {

                drawTopicTriggerLockable(true, false, topic, nbt_category, nbt_name, nbt_values, runnable);

            }

            public static void drawTopicTriggerLockable (boolean is_active, boolean is_lock, String topic, String nbt_category, String nbt_name, String[] nbt_values, Runnable runnable) {

                // Ingredient
                {

                    ComponentOverlay.Text.drawBasic(NORMAL_FONT_SCALE, topic);

                }

                Position.addZ(4);
                drawBasicTriggerLockable(is_active, is_lock, nbt_category, nbt_name, nbt_values, runnable);

            }

        }

        public static class Board {

            private static void draw (int sizeX, int sizeZ, String name) {

                int posX = Position.posX;
                int posZ = Position.posZ;

                List<String> list = GUIManager.NBT.getList(player_local, "gui", "board_" + name);
                int line_limit = (int) Math.floor(sizeZ / 10.5);

                if (list.isEmpty() == true) {

                    Position.add(sizeX / 2, sizeZ / 2);
                    ComponentOverlay.Text.drawCenteredBasic(NORMAL_FONT_SCALE, "§fEmpty List");

                } else {

                    Position.add(8, 5);

                    // List
                    {

                        int sub_start = (int) GUIManager.NBT.getNumber(player_local, "gui", "board_" + name + "_page");
                        int sub_end = (sub_start + line_limit);
                        int select = (int) GUIManager.NBT.getNumber(player_local, "gui", "board_" + name + "_select");
                        int number = -1;

                        for (String scan : list) {

                            number = number + 1;

                            if (number < sub_start) {

                                continue;

                            }

                            if (number > sub_end) {

                                break;

                            }

                            if (number == select) {

                                scan = scan + "          §e<-";

                            }

                            Position.addZ(4);
                            ComponentOverlay.Text.drawBasic(NORMAL_FONT_SCALE, "§8" + (number + 1) + " " + scan);

                        }

                    }

                }

                // Ingredient
                {

                    Position.set(Anchor.type, posX, posZ);
                    Shape.drawLockedButton(sizeX, sizeZ);
                    Position.addZ(sizeZ + 2);

                    int slide_size = (list.size() - line_limit) - 1;

                    if (slide_size < 0) {

                        slide_size = 0;

                    }

                    Slider.drawBasic(sizeX, 0, slide_size, 1, "gui", "board_" + name + "_page");
                    Position.addZ(2);
                    Slider.drawBasic(sizeX, 0, list.size() - 1, 1, "gui", "board_" + name + "_select");

                }

            }

            public static void drawBasic (int sizeX, int sizeZ, String name) {

                Board.draw(sizeX, sizeZ, name);

            }

            public static void drawEntity (String title, String tag, String description) {

                int posX = ScreenDrawing.Position.posX;
                int posZ = ScreenDrawing.Position.posZ;
                ScreenDrawing.Position.addX(192);
                drawBasic(160, 150, "entity_" + tag);

                // Ingredient
                {

                    CompoundTag extra = new CompoundTag();
                    extra.putString("nbt_name", tag);

                    int temporary_number = 0;

                    ScreenDrawing.Position.addZ(6);
                    temporary_number = ScreenDrawing.Position.posZ;
                    ScreenDrawing.ComponentWidget.ButtonNormal.drawText(40, "Refresh", () -> NetworkManager.runServer("gui", "board_entity_refresh", extra));
                    ScreenDrawing.Position.addX(120);
                    ScreenDrawing.Position.setZ(temporary_number);
                    ScreenDrawing.ComponentWidget.ButtonNormal.drawText(40, "Clear", () -> NetworkManager.runServer("gui", "board_entity_clear", extra));

                    ScreenDrawing.Position.set(ScreenDrawing.Anchor.type, posX, posZ);

                    ScreenDrawing.ComponentOverlay.Text.drawBasic(1, title);
                    ScreenDrawing.Position.addZ(8);
                    ScreenDrawing.ComponentOverlay.Text.drawParagraph(160, "   " + description);

                    ScreenDrawing.Position.setZ(posZ + 69);
                    ScreenDrawing.ComponentWidget.TextBox.drawText(160, "gui", "board_entity_" + tag + "_id", "Entity ID");
                    ScreenDrawing.Position.addZ(4);
                    ScreenDrawing.ComponentWidget.TextBox.drawText(160, "gui", "board_entity_" + tag + "_name", "Entity Name");
                    ScreenDrawing.Position.addZ(8);
                    ScreenDrawing.ComponentWidget.Slider.drawText(160, 5, 100, 10, "gui", "board_entity_" + tag + "_radius", "Area Radius");

                    ScreenDrawing.Position.addZ(8);
                    posZ = ScreenDrawing.Position.posZ;
                    ScreenDrawing.ComponentWidget.Radio.drawTopic("Removal Mode", "gui", "board_entity_" + tag + "_remove_mode", new String[]{"Area", "Overall", "Selection"});
                    ScreenDrawing.Position.setZ(posZ);
                    ScreenDrawing.Position.add(80, 22);
                    posZ = ScreenDrawing.Position.posZ;
                    ScreenDrawing.ComponentWidget.ButtonNormal.drawText(39, "Remove", () -> NetworkManager.runServer("gui", "board_entity_remove", extra));
                    ScreenDrawing.Position.setZ(posZ);
                    ScreenDrawing.Position.addX(41);
                    ScreenDrawing.ComponentWidget.ButtonNormal.drawText(39, "Add", () -> NetworkManager.runServer("gui", "board_entity_add", extra));

                }

            }
            
        }

    }

}
