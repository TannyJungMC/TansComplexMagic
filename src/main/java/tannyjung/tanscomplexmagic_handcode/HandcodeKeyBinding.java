package tannyjung.tanscomplexmagic_handcode;

import net.minecraft.nbt.CompoundTag;
import org.lwjgl.glfw.GLFW;
import tannyjung.tanscomplexmagic_core.game.*;
import tannyjung.tanscomplexmagic_core.outside.NetworkManager;

public class HandcodeKeyBinding {

    public static void add () {

        // Main
        {

            KeyBindingMaker.Create.keyPushRelease("Main Key", GLFW.GLFW_KEY_LEFT_ALT, () -> {

                NetworkManager.runServer("key", "main_push", new CompoundTag());

            }, () -> {

                NetworkManager.runServer("key", "main_release", new CompoundTag());

            });

        }

        // Advanced Spell : False Divination
        {

            KeyBindingMaker.Create.keyPush("False Divination : Activate", GLFW.GLFW_KEY_1, () -> {

                NetworkManager.runServer("key", "spell_a1-activate", new CompoundTag());

            });

            KeyBindingMaker.Create.keyPush("False Divination : Pause All Cards", GLFW.GLFW_KEY_2, () -> {

                NetworkManager.runServer("key", "spell_a1-pause_all", new CompoundTag());

            });

            KeyBindingMaker.Create.keyPushRelease("False Divination : Radius Decrease", GLFW.GLFW_KEY_3, () -> {

                NetworkManager.runServer("key", "spell_a1-radius_decrease", new CompoundTag());

            }, () -> {

                NetworkManager.runServer("key", "spell_a1-radius_stop", new CompoundTag());

            });

            KeyBindingMaker.Create.keyPushRelease("False Divination : Radius Increase", GLFW.GLFW_KEY_4, () -> {

                NetworkManager.runServer("key", "spell_a1-radius_increase", new CompoundTag());

            }, () -> {

                NetworkManager.runServer("key", "spell_a1-radius_stop", new CompoundTag());

            });

        }

    }

}
