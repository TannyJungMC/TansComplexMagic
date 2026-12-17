package tannyjung.tanscomplexmagic_handcode;

import net.minecraft.nbt.CompoundTag;
import org.lwjgl.glfw.GLFW;
import tannyjung.tanscomplexmagic_core.game.KeyMaker;
import tannyjung.tanscomplexmagic_core.game.NBTManager;
import tannyjung.tanscomplexmagic_core.outside.NetworkManager;
import tannyjung.tanscomplexmagic_handcode.systems.Utils;

import java.util.ArrayList;
import java.util.List;

public class HandcodeKey {

    public static List<KeyMaker.Key> register () {

        List<KeyMaker.Key> list = new ArrayList<>();

        list.add(new KeyMaker.Key("", "Main Key", "", GLFW.GLFW_KEY_LEFT_ALT, () -> {

            NetworkManager.runServer("key", "main_push", new CompoundTag());

        }, () -> {

            NetworkManager.runServer("key", "main_release", new CompoundTag());

        }));

        // Basic Spells
        {

            list.add(new KeyMaker.Key("Basic Spells", "Seeking Chain", "Activate", GLFW.GLFW_KEY_X, () -> {

                if (Utils.isUser(KeyMaker.player_local) == true && NBTManager.Mob.getText(KeyMaker.player_local, "main", "spell_b").equals("Seeking Chain") == true) {

                    NetworkManager.runServer("key", "spell_b3", new CompoundTag());

                }

            }, null));

            list.add(new KeyMaker.Key("Basic Spells", "Terra Flattening", "Swap Mode", GLFW.GLFW_KEY_X, () -> {

                if (Utils.isUser(KeyMaker.player_local) == true && NBTManager.Mob.getText(KeyMaker.player_local, "main", "spell_b").equals("Terra Flattening") == true) {

                    NetworkManager.runServer("key", "spell_b4_mode", new CompoundTag());

                }

            }, null));

            list.add(new KeyMaker.Key("Basic Spells", "Terra Flattening", "Set and Activate", GLFW.GLFW_KEY_C, () -> {

                if (Utils.isUser(KeyMaker.player_local) == true && NBTManager.Mob.getText(KeyMaker.player_local, "main", "spell_b").equals("Terra Flattening") == true) {

                    NetworkManager.runServer("key", "spell_b4_set", new CompoundTag());

                }

            }, null));

        }

        // Advanced Spell : False Divination
        {

            list.add(new KeyMaker.Key("Advanced Spells", "False Divination", "Activate", GLFW.GLFW_KEY_1, () -> {

                if (Utils.isUser(KeyMaker.player_local) == true) {

                    NetworkManager.runServer("key", "spell_a1_activate", new CompoundTag());

                }

            }, null));

            list.add(new KeyMaker.Key("Advanced Spells", "False Divination", "Pause All Cards", GLFW.GLFW_KEY_2, () -> {

                if (Utils.isUser(KeyMaker.player_local) == true && NBTManager.Mob.getLogic(KeyMaker.player_local, "spell_a1", "is_active") == true) {

                    NetworkManager.runServer("key", "spell_a1_pause", new CompoundTag());

                }

            }, null));

            list.add(new KeyMaker.Key("Advanced Spells", "False Divination", "Radius Decrease", GLFW.GLFW_KEY_3, () -> {

                if (Utils.isUser(KeyMaker.player_local) == true && NBTManager.Mob.getLogic(KeyMaker.player_local, "spell_a1", "is_active") == true) {

                    CompoundTag tag = new CompoundTag();
                    tag.putString("type", "decrease");
                    NetworkManager.runServer("key", "spell_a1_radius",tag);

                }

            }, () -> {

                if (Utils.isUser(KeyMaker.player_local) == true && NBTManager.Mob.getLogic(KeyMaker.player_local, "spell_a1", "is_active") == true) {

                    CompoundTag tag = new CompoundTag();
                    tag.putString("type", "stop");
                    NetworkManager.runServer("key", "spell_a1_radius",tag);

                }

            }));

            list.add(new KeyMaker.Key("Advanced Spells", "False Divination", "Radius Increase", GLFW.GLFW_KEY_4, () -> {

                if (Utils.isUser(KeyMaker.player_local) == true && NBTManager.Mob.getLogic(KeyMaker.player_local, "spell_a1", "is_active") == true) {

                    CompoundTag tag = new CompoundTag();
                    tag.putString("type", "increase");
                    NetworkManager.runServer("key", "spell_a1_radius",tag);

                }

            }, () -> {

                if (Utils.isUser(KeyMaker.player_local) == true && NBTManager.Mob.getLogic(KeyMaker.player_local, "spell_a1", "is_active") == true) {

                    CompoundTag tag = new CompoundTag();
                    tag.putString("type", "stop");
                    NetworkManager.runServer("key", "spell_a1_radius",tag);

                }

            }));

        }

        return list;

    }

}
