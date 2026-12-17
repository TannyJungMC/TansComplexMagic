package tannyjung.tanscomplexmagic_handcode;

import net.minecraft.server.level.ServerPlayer;
import tannyjung.tanscomplexmagic_core.game.EntityManager;
import tannyjung.tanscomplexmagic_core.game.NBTManager;
import tannyjung.tanscomplexmagic_core.outside.NetworkManager;
import tannyjung.tanscomplexmagic_handcode.systems.*;

import java.util.ArrayList;
import java.util.List;

public class HandcodeNetwork {

    public static List<NetworkManager.Storage.Network> register () {

        List<NetworkManager.Storage.Network> list = new ArrayList<>();

        list.add(new NetworkManager.Storage.Network("key", "main_push", () -> {

            Utils.MainKey.whenPush((ServerPlayer) NetworkManager.Storage.player_server);

        }));

        list.add(new NetworkManager.Storage.Network("key", "main_release", () -> {

            Utils.MainKey.whenRelease((ServerPlayer) NetworkManager.Storage.player_server);

        }));

        list.add(new NetworkManager.Storage.Network("gui", "get_user", () -> {

            String tag = Utils.Tag.getUser();

            if (NBTManager.Mob.getLogic(NetworkManager.Storage.player_server, "main", "is_user") == true) {

                NBTManager.Mob.setLogic(NetworkManager.Storage.player_server, "main", "is_user", false, true);
                EntityManager.removeTag(NetworkManager.Storage.player_server, tag);

            } else {

                NBTManager.Mob.setLogic(NetworkManager.Storage.player_server, "main", "is_user", true, true);
                EntityManager.addTag(NetworkManager.Storage.player_server, tag);

            }

        }));

        list.add(new NetworkManager.Storage.Network("gui", "buy_capacitor", () -> {

            int mana = NetworkManager.Storage.extra_server.getInt("mana");
            String nbt_category = NetworkManager.Storage.extra_server.getString("nbt_category");
            String nbt_name = NetworkManager.Storage.extra_server.getString("nbt_name");
            Utils.buyCapacitor((ServerPlayer) NetworkManager.Storage.player_server, nbt_category, nbt_name, mana);

        }));

        // Book GUI
        {

            list.add(new NetworkManager.Storage.Network("gui", "book_close", () -> {

                Book.close((ServerPlayer) NetworkManager.Storage.player_server);

            }));

            list.add(new NetworkManager.Storage.Network("gui", "book_page_previous", () -> {

                Book.pageTurnPrevious((ServerPlayer) NetworkManager.Storage.player_server);

            }));

            list.add(new NetworkManager.Storage.Network("gui", "book_page_next", () -> {

                Book.pageTurnNext((ServerPlayer) NetworkManager.Storage.player_server);

            }));

            list.add(new NetworkManager.Storage.Network("gui", "book_compass_custom_set", () -> {

                Book.CustomCompass.setCustom((ServerPlayer) NetworkManager.Storage.player_server);

            }));

            list.add(new NetworkManager.Storage.Network("gui", "book_text_display", () -> {

                Book.TextDisplay.setType((ServerPlayer) NetworkManager.Storage.player_server);

            }));

            list.add(new NetworkManager.Storage.Network("gui", "book_page_flag_custom", () -> {

                int number = NetworkManager.Storage.extra_server.getInt("number");
                Book.CustomPageFlag.go((ServerPlayer) NetworkManager.Storage.player_server, number);

            }));

            list.add(new NetworkManager.Storage.Network("gui", "book_page_flag_custom_set", () -> {

                int number = NetworkManager.Storage.extra_server.getInt("number");
                Book.CustomPageFlag.set((ServerPlayer) NetworkManager.Storage.player_server, number, Book.getCurrentPageName(NetworkManager.Storage.player_server));

            }));

            list.add(new NetworkManager.Storage.Network("gui", "book_page_flag", () -> {

                Book.openByName((ServerPlayer) NetworkManager.Storage.player_server, NetworkManager.Storage.extra_server.getString("name"));

            }));

        }

        // Basic Spells
        {

            list.add(new NetworkManager.Storage.Network("gui", "spell_b_restart", () -> {

                SpellB.cancel((ServerPlayer) NetworkManager.Storage.player_server);

            }));

            list.add(new NetworkManager.Storage.Network("key", "spell_b3", () -> {

                SpellB3SeekingChain.key((ServerPlayer) NetworkManager.Storage.player_server);

            }));

            list.add(new NetworkManager.Storage.Network("key", "spell_b4_mode", () -> {

                SpellB4TerraFlattening.keyMode((ServerPlayer) NetworkManager.Storage.player_server);

            }));

            list.add(new NetworkManager.Storage.Network("key", "spell_b4_set", () -> {

                SpellB4TerraFlattening.keySet((ServerPlayer) NetworkManager.Storage.player_server);

            }));

        }
        
        // Advanced Spells
        {

            list.add(new NetworkManager.Storage.Network("key", "spell_a1_activate", () -> {

                SpellA1FalseDivination.keyActivate((ServerPlayer) NetworkManager.Storage.player_server);

            }));

            list.add(new NetworkManager.Storage.Network("key", "spell_a1_pause", () -> {

                SpellA1FalseDivination.keyPause((ServerPlayer) NetworkManager.Storage.player_server);

            }));

            list.add(new NetworkManager.Storage.Network("key", "spell_a1_radius", () -> {

                String type = NetworkManager.Storage.extra_server.getString("type");
                SpellA1FalseDivination.keyRadius((ServerPlayer) NetworkManager.Storage.player_server, type);

            }));

            list.add(new NetworkManager.Storage.Network("gui", "spell_a1_activate_cards", () -> {

                boolean is_activate = NetworkManager.Storage.extra_server.getBoolean("is_activate");

                for (int number = 1; number <= 13; number++) {

                    NBTManager.Mob.setLogic(NetworkManager.Storage.player_server, "spell_a1", "is_card_activate" + number, is_activate, true);

                }

                SpellA1FalseDivination.Card.refresh((ServerPlayer) NetworkManager.Storage.player_server);

            }));

            list.add(new NetworkManager.Storage.Network("gui", "spell_a1_activate_effects", () -> {

                boolean is_activate = NetworkManager.Storage.extra_server.getBoolean("is_activate");

                for (int number = 1; number <= 13; number++) {

                    NBTManager.Mob.setLogic(NetworkManager.Storage.player_server, "spell_a1", "is_card_activate_effect" + number, is_activate, true);

                }

            }));

        }
        
        return list;

    }

}
