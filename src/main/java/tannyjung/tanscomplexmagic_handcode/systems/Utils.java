package tannyjung.tanscomplexmagic_handcode.systems;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import tannyjung.tanscomplexmagic_core.Core;
import tannyjung.tanscomplexmagic_core.game.EntityManager;
import tannyjung.tanscomplexmagic_core.game.NBTManager;

import java.util.ArrayList;
import java.util.List;

public class Utils {

    public static boolean isUser (Player player) {

        return NBTManager.Mob.getLogic(player, "main", "is_user") == true;

    }

    public static void buyCapacitor (ServerPlayer player_server, String nbt_category, String nbt_name, int mana) {

        int capacitor_per_mana = 0;

        if (nbt_category.startsWith("spell_b") == true) {

            {

                if (nbt_category.equals("spell_b1") == true && nbt_name.equals("ammo") == true) {

                    capacitor_per_mana = SpellB1TerritoryGuardian.CAPACITOR_PER_MANA;

                } else if (nbt_category.equals("spell_b2") == true && nbt_name.equals("capacitor") == true) {

                    capacitor_per_mana = SpellB2ShootingStar.CAPACITOR_PER_MANA;

                } else if (nbt_category.equals("spell_b3") == true && nbt_name.equals("capacitor") == true) {

                    capacitor_per_mana = SpellB3SeekingChain.CAPACITOR_PER_MANA;

                }

            }

        } else if (nbt_category.startsWith("spell_a") == true) {

            {

                if (nbt_category.equals("spell_a1") == true) {

                    String substring = nbt_name.substring("capacitor_".length());

                    if (substring.startsWith("positive") == true) {

                        int number = Integer.parseInt(substring.substring("positive".length()));

                        if (number == 1) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_1_POSITIVE;

                        } else if (number == 2) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_2_POSITIVE;

                        } else if (number == 3) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_3_POSITIVE;

                        } else if (number == 4) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_4_POSITIVE;

                        } else if (number == 5) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_5_POSITIVE;

                        } else if (number == 6) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_6_POSITIVE;

                        } else if (number == 7) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_7_POSITIVE;

                        } else if (number == 8) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_8_POSITIVE;

                        } else if (number == 9) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_9_POSITIVE;

                        } else if (number == 10) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_10_POSITIVE;

                        } else if (number == 11) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_11_POSITIVE;

                        } else if (number == 12) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_12_POSITIVE;

                        } else if (number == 13) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_13_POSITIVE;

                        }

                    } else if (substring.startsWith("negative") == true) {

                        int number = Integer.parseInt(substring.substring("negative".length()));

                        if (number == 1) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_1_NEGATIVE;

                        } else if (number == 2) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_2_NEGATIVE;

                        } else if (number == 3) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_3_NEGATIVE;

                        } else if (number == 4) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_4_NEGATIVE;

                        } else if (number == 5) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_5_NEGATIVE;

                        } else if (number == 6) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_6_NEGATIVE;

                        } else if (number == 7) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_7_NEGATIVE;

                        } else if (number == 8) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_8_NEGATIVE;

                        } else if (number == 9) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_9_NEGATIVE;

                        } else if (number == 10) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_10_NEGATIVE;

                        } else if (number == 11) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_11_NEGATIVE;

                        } else if (number == 12) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_12_NEGATIVE;

                        } else if (number == 13) {

                            capacitor_per_mana = SpellA1FalseDivination.CAPACITY_PER_MANA_13_NEGATIVE;

                        }

                    }

                }

            }

        }

        if (Mana.spend(player_server, mana) == true) {

            NBTManager.Mob.addNumber(player_server, nbt_category, nbt_name + "_max", mana * capacitor_per_mana, true);

        }

    }

    public static class MainKey {

        public static boolean isActive (ServerPlayer player_server) {

            return NBTManager.Mob.getLogic(player_server, "main", "is_main_key_active") == true;

        }

        public static void whenPush (ServerPlayer player_server) {

            NBTManager.Mob.setLogic(player_server, "main", "is_main_key_active", true, false);

            if (Utils.isUser(player_server) == false) {

                return;

            }

            Entity entity_book = Book.Fly.get(player_server);

            if (entity_book != null) {

                // Open Flying Book
                {

                    if (Book.Fly.isUserLookAt(player_server, entity_book) == true && Book.Fly.isModelOpen(entity_book) == true) {

                        Book.openByPage(player_server, Book.getCurrentPageNumber(player_server));
                        return;

                    }

                }

            }

            NBTManager.Mob.addNumber(player_server, "main", "main_key_spam", 1, false);

            Core.DelayWork.createBasicServerPre(5, () -> {

                if (NBTManager.Mob.getNumber(player_server, "main", "main_key_spam") == 1 && isActive(player_server) == true) {

                    // Book Stay Follow
                    {

                        if (entity_book == null) {

                            return;

                        }

                        if (Book.Fly.isModeFollow(entity_book) == true) {

                            Book.Fly.setModeStay(player_server, entity_book, EntityManager.DirectionalPos.getRayForward(player_server, Book.Fly.MAX_DISTANCE_SET_STAY, true).vec3());

                        } else {

                            if (Book.Fly.isCurrentlyStay(entity_book) == true) {

                                Book.Fly.setModeFollow(player_server, entity_book);

                            } else {

                                Book.Fly.setModeStay(player_server, entity_book, entity_book.position());

                            }

                        }

                    }

                    NBTManager.Mob.setNumber(player_server, "main", "main_key_spam", 0, false);

                }

            });

            Core.DelayWork.createBasicServerPre(10, () -> {

                if (NBTManager.Mob.getNumber(player_server, "main", "main_key_spam") == 2 && isActive(player_server) == false) {

                    Book.Fly.pickup(player_server);
                    NBTManager.Mob.setNumber(player_server, "main", "main_key_spam", 0, false);

                }

            });

            Core.DelayWork.createBasicServerPre(10, () -> {

                NBTManager.Mob.setNumber(player_server, "main", "main_key_spam", 0, false);

            });

        }

        public static void whenRelease (ServerPlayer player_server) {

            NBTManager.Mob.setLogic(player_server, "main", "is_main_key_active", false, false);

        }

    }

    public static class Tag {

        private static int getPlayerID (Player player) {

            return player.getUUID().hashCode();

        }

        public static String getUser () {

            return Core.mod_id_big + "_user";

        }

        public static String getAlly (Player player) {

            return Core.mod_id_big + "_ally_" + getPlayerID(player);

        }

        public static String getEnemy (Player player) {

            return "!" + getAlly(player);

        }

        public static String getSystemGeneral (String tag) {

            return Core.mod_id_big + "_" + tag;

        }

        public static String getSystemUser (Player player, String tag) {

            return getSystemGeneral(tag) + "_" + getPlayerID(player);

        }

        public static String[] convertSystemUser (Player player, String[] tags) {

            List<String> list = new ArrayList<>();
            list.add(Core.mod_id_big + "_system_" + getPlayerID(player));

            for (String scan : tags) {

                list.add(getSystemGeneral(scan));
                list.add(getSystemUser(player, scan));

            }

            return list.toArray(new String[]{});

        }

    }

}
