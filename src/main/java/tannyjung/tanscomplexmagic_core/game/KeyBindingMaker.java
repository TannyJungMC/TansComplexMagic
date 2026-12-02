package tannyjung.tanscomplexmagic_core.game;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import tannyjung.tanscomplexmagic_core.Core;

import java.util.HashMap;
import java.util.Map;

public class KeyBindingMaker {

    public static LocalPlayer player_local = null;

    public static String getKeyDisplayName (String category, String name, String name_sub) {

        KeyMapping key = Storage.keys.get(category + "/" + name + "/" + name_sub);

        if (key == null) {

            return "";

        }

        return key.getKey().getDisplayName().getString();

    }

    public static void addPush (String category, String name, String name_sub, int glfw, Runnable runnable) {

        Storage.add(category, name, name_sub, glfw, runnable, null);

    }

    public static void addPushRelease (String category, String name, String name_sub, int glfw, Runnable runnable_push, Runnable runnable_release) {

        Storage.add(category, name, name_sub, glfw, runnable_push, runnable_release);

    }

    public static class Storage {

        public static final Map<String, KeyMapping> keys = new HashMap<>();

        public static void tick () {

            for (Map.Entry<String, KeyMapping> entry : keys.entrySet()) {

                entry.getValue().consumeClick();

            }

        }

        private static void add (String category, String name, String name_sub, int glfw, Runnable runnable_push, Runnable runnable_release) {

            String map_key = category + "/" + name + "/" + name_sub;
            InputConstants.Type type = null;

            if (glfw <= 8) {

                type = InputConstants.Type.MOUSE;

            } else {

                type = InputConstants.Type.KEYSYM;

            }

            if (category.isEmpty() == false) {

                category = " - " + category;

            }

            if (name_sub.isEmpty() == false) {

                name_sub = " - " + name_sub;

            }

            KeyMapping key = new KeyMapping(name + name_sub, type, glfw, Core.mod_name + category) {

                private boolean pause = false;

                @Override
                public void setDown (boolean is_down) {

                    super.setDown(is_down);
                    player_local = Minecraft.getInstance().player;

                    if (is_down == true) {

                        if (pause == false) {

                            pause = true;

                            if (runnable_push != null) {

                                runnable_push.run();

                            }

                        }

                    } else {

                        if (pause == true) {

                            pause = false;

                            if (runnable_release != null) {

                                runnable_release.run();

                            }

                        }

                    }

                }

            };

            keys.put(map_key, key);

        }

    }

}
