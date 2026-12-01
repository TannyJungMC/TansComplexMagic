package tannyjung.tanscomplexmagic_handcode;

import net.minecraft.nbt.CompoundTag;
import org.lwjgl.glfw.GLFW;
import tannyjung.tanscomplexmagic_core.game.*;
import tannyjung.tanscomplexmagic_core.outside.NetworkManager;
import tannyjung.tanscomplexmagic_handcode.systems.Utils;

public class HandcodeKeyBinding {

    public static void add () {

        KeyBindingMaker.addPushRelease("", "Main Key", GLFW.GLFW_KEY_LEFT_ALT, () -> {

            NetworkManager.runServer("key", "main_push", new CompoundTag());

        }, () -> {

            NetworkManager.runServer("key", "main_release", new CompoundTag());

        });

        // Basic Spells
        {

            KeyBindingMaker.addPush("Basic Spells", "Seeking Chain : Activate", GLFW.GLFW_KEY_1, () -> {

                if (Utils.isUser(KeyBindingMaker.player_local) == true && NBTManager.Mob.getText(KeyBindingMaker.player_local, "main", "spell_b").equals("Seeking Chain") == true)
                    NetworkManager.runServer("key", "spell_b3", new CompoundTag());

            });

        }

        // Advanced Spell : False Divination
        {

            KeyBindingMaker.addPush("Advanced Spells", "False Divination : Activate", GLFW.GLFW_KEY_3, () -> {

                if (Utils.isUser(KeyBindingMaker.player_local) == true)
                    NetworkManager.runServer("key", "spell_a1_activate", new CompoundTag());

            });

            KeyBindingMaker.addPush("Advanced Spells", "Spell False Divination : Pause All Cards", GLFW.GLFW_KEY_4, () -> {

                if (Utils.isUser(KeyBindingMaker.player_local) == true && NBTManager.Mob.getLogic(KeyBindingMaker.player_local, "spell_a1", "is_active") == true)
                    NetworkManager.runServer("key", "spell_a1_pause_all", new CompoundTag());

            });

            KeyBindingMaker.addPushRelease("Advanced Spells", "Spell False Divination : Radius Decrease", GLFW.GLFW_KEY_5, () -> {

                if (Utils.isUser(KeyBindingMaker.player_local) == true && NBTManager.Mob.getLogic(KeyBindingMaker.player_local, "spell_a1", "is_active") == true)
                    NetworkManager.runServer("key", "spell_a1_radius_decrease", new CompoundTag());

            }, () -> {

                if (Utils.isUser(KeyBindingMaker.player_local) == true && NBTManager.Mob.getLogic(KeyBindingMaker.player_local, "spell_a1", "is_active") == true)
                    NetworkManager.runServer("key", "spell_a1_radius_stop", new CompoundTag());

            });

            KeyBindingMaker.addPushRelease("Advanced Spells", "Spell False Divination : Radius Increase", GLFW.GLFW_KEY_6, () -> {

                if (Utils.isUser(KeyBindingMaker.player_local) == true && NBTManager.Mob.getLogic(KeyBindingMaker.player_local, "spell_a1", "is_active") == true)
                    NetworkManager.runServer("key", "spell_a1_radius_increase", new CompoundTag());

            }, () -> {

                if (Utils.isUser(KeyBindingMaker.player_local) == true && NBTManager.Mob.getLogic(KeyBindingMaker.player_local, "spell_a1", "is_active") == true)
                    NetworkManager.runServer("key", "spell_a1_radius_stop", new CompoundTag());

            });

        }

    }

}
