package tannyjung.tanscomplexmagic_core;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import tannyjung.tanscomplexmagic_core.game.screen.GUIContainer;
import tannyjung.tanscomplexmagic_handcode.HandcodeGUI;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class RegisterGUI {

    public static final DeferredRegister<MenuType<?>> register = DeferredRegister.create(Registries.MENU, Core.mod_id);
    public static final DeferredHolder<MenuType<?>, MenuType<GUIContainer>> gui = register.register("gui", () -> IMenuTypeExtension.create(GUIContainer::new));

    private static final Map<String, Map<String, Runnable>> guis = new HashMap<>();
    private static final Map<String, Map<String, Integer>> index_name_number = new HashMap<>();
    private static final Map<String, Map<Integer, String>> index_name_text = new HashMap<>();

    public record GUI (String category, String name, Runnable runnable) {}

    public static void register () {

        int number = 0;

        for (GUI scan : HandcodeGUI.register()) {

            number = index_name_number.getOrDefault(scan.category, new HashMap<>()).size() + 1;
            index_name_number.computeIfAbsent(scan.category, create -> new HashMap<>()).put(scan.name, number);
            index_name_text.computeIfAbsent(scan.category, create -> new HashMap<>()).put(number, scan.name);

            guis.computeIfAbsent(scan.category, create -> new HashMap<>()).put(scan.name, scan.runnable);

        }

    }

    public static void draw (String category, String name) {

        Map<String, Runnable> map = guis.get(category);

        if (map == null) {

            return;

        }

        Runnable runnable = map.get(name);

        if (runnable == null) {

            return;

        }

        runnable.run();

    }

    public static void syncWidgetValues () {

        for (Map.Entry<String, Map<String, Runnable>> entry1 : guis.entrySet()) {

            for (Map.Entry<String, Runnable> entry2 : entry1.getValue().entrySet()) {

                entry2.getValue().run();

            }

        }

    }

    public static int getNumberFromName (String category, String name) {

        Map<String, Integer> map = index_name_number.get(category);

        if (map == null) {

            return 0;

        }

        return map.get(name);

    }

    public static String getNameFromNumber (String category, int number) {

        Map<Integer, String> map = index_name_text.get(category);

        if (map == null) {

            return "";

        }

        return Objects.requireNonNullElse(map.get(number), "");

    }

}
