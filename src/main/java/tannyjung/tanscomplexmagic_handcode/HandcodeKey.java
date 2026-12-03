package tannyjung.tanscomplexmagic_handcode;

import net.minecraft.nbt.CompoundTag;
import org.lwjgl.glfw.GLFW;
import tannyjung.tanscomplexmagic_core.RegisterKey;
import tannyjung.tanscomplexmagic_core.game.NBTManager;
import tannyjung.tanscomplexmagic_core.outside.network.NetworkManager;
import tannyjung.tanscomplexmagic_handcode.systems.Utils;

import java.util.ArrayList;
import java.util.List;

public class HandcodeKey {

    public static List<RegisterKey.Key> register () {

        List<RegisterKey.Key> list = new ArrayList<>();

        list.add(new RegisterKey.Key("", "Main Key", "", GLFW.GLFW_KEY_LEFT_ALT, () -> {

            NetworkManager.runServer("key", "main_push", new CompoundTag());

        }, () -> {

            NetworkManager.runServer("key", "main_release", new CompoundTag());

        }));

        // Basic Spells
        {

            list.add(new RegisterKey.Key("Basic Spells", "Seeking Chain", "Activate", GLFW.GLFW_KEY_1, () -> {

                if (Utils.isUser(RegisterKey.player_local) == true && NBTManager.Mob.getText(RegisterKey.player_local, "main", "spell_b").equals("Seeking Chain") == true)
                    NetworkManager.runServer("key", "spell_b3", new CompoundTag());

            }, null));

        }

        // Advanced Spell : False Divination
        {

            list.add(new RegisterKey.Key("Advanced Spells", "False Divination", "Activate", GLFW.GLFW_KEY_2, () -> {

                if (Utils.isUser(RegisterKey.player_local) == true)
                    NetworkManager.runServer("key", "spell_a1_activate", new CompoundTag());

            }, null));

            list.add(new RegisterKey.Key("Advanced Spells", "False Divination", "Pause All Cards", GLFW.GLFW_KEY_3, () -> {

                if (Utils.isUser(RegisterKey.player_local) == true && NBTManager.Mob.getLogic(RegisterKey.player_local, "spell_a1", "is_active") == true)
                    NetworkManager.runServer("key", "spell_a1_pause_all", new CompoundTag());

            }, null));

            list.add(new RegisterKey.Key("Advanced Spells", "False Divination", "Radius Decrease", GLFW.GLFW_KEY_4, () -> {

                if (Utils.isUser(RegisterKey.player_local) == true && NBTManager.Mob.getLogic(RegisterKey.player_local, "spell_a1", "is_active") == true)
                    NetworkManager.runServer("key", "spell_a1_radius_decrease", new CompoundTag());

            }, () -> {

                if (Utils.isUser(RegisterKey.player_local) == true && NBTManager.Mob.getLogic(RegisterKey.player_local, "spell_a1", "is_active") == true)
                    NetworkManager.runServer("key", "spell_a1_radius_stop", new CompoundTag());

            }));

            list.add(new RegisterKey.Key("Advanced Spells", "False Divination", "Radius Increase", GLFW.GLFW_KEY_5, () -> {

                if (Utils.isUser(RegisterKey.player_local) == true && NBTManager.Mob.getLogic(RegisterKey.player_local, "spell_a1", "is_active") == true)
                    NetworkManager.runServer("key", "spell_a1_radius_increase", new CompoundTag());

            }, () -> {

                if (Utils.isUser(RegisterKey.player_local) == true && NBTManager.Mob.getLogic(RegisterKey.player_local, "spell_a1", "is_active") == true)
                    NetworkManager.runServer("key", "spell_a1_radius_stop", new CompoundTag());

            }));

        }

        return list;

    }

}
