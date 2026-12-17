package tannyjung.tanscomplexmagic_core.game;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import tannyjung.tanscomplexmagic_core.Core;
import tannyjung.tanscomplexmagic_handcode.HandcodeKey;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class KeyMaker {

    private static final Map<String, KeyMapping> keys = new HashMap<>();
    public static LocalPlayer player_local = null;

    public record Key (String category, String name, String name_sub, int glfw, Runnable runnable_push, Runnable runnable_release) {}

    public static void register () {

        for (Key scan : HandcodeKey.register()) {

            InputConstants.Type type = null;

            if (scan.glfw <= 8) {

                type = InputConstants.Type.MOUSE;

            } else {

                type = InputConstants.Type.KEYSYM;

            }

            String category = scan.category;

            if (category.isEmpty() == false) {

                category = " - " + category;

            }

            String name_sub = scan.name_sub;

            if (name_sub.isEmpty() == false) {

                name_sub = " - " + name_sub;

            }

            KeyMapping key = new KeyMapping(scan.name + name_sub, type, scan.glfw, Core.mod_name + category) {

                private boolean pause = false;

                @Override
                public void setDown(boolean is_down) {

                    super.setDown(is_down);
                    player_local = Minecraft.getInstance().player;

                    if (is_down == true) {

                        if (pause == false) {

                            pause = true;

                            if (scan.runnable_push != null) {

                                scan.runnable_push.run();

                            }

                        }

                    } else {

                        if (pause == true) {

                            pause = false;

                            if (scan.runnable_release != null) {

                                scan.runnable_release.run();

                            }

                        }

                    }

                }

            };

            keys.put(scan.category + "/" + scan.name + "/" + scan.name_sub, key);

        }

    }

    public static void tick () {

        for (KeyMapping scan : getAllKeys()) {

            scan.consumeClick();

        }

    }

    public static Collection<KeyMapping> getAllKeys () {

        return keys.values();

    }

    public static String getKeyDisplayName (String category, String name, String name_sub) {

        KeyMapping key = keys.get(category + "/" + name + "/" + name_sub);

        if (key == null) {

            return "";

        }

        return key.getKey().getDisplayName().getString();

    }

}
