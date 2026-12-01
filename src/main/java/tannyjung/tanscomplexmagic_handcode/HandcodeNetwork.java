package tannyjung.tanscomplexmagic_handcode;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import tannyjung.tanscomplexmagic_core.Core;
import tannyjung.tanscomplexmagic_core.game.*;
import tannyjung.tanscomplexmagic_handcode.systems.*;

public class HandcodeNetwork {

    public static void run (ServerPlayer player_server, String category, String name, CompoundTag extra) {

        if (category.equals("key") == true) {

            {

                if (name.startsWith("main_") == true) {

                    {

                        if (name.equals("main_push") == true) {

                            {

                                NBTManager.Mob.setLogic(player_server, "main", "is_main_key_active", true, false);

                                if (Utils.isUser(player_server) == false) {

                                    return;

                                }

                                Entity entity_book = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"flying_user_book"}));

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

                                Core.DelayedWork.createBasic(5, () -> {

                                    if (NBTManager.Mob.getNumber(player_server, "main", "main_key_spam") == 1 && Utils.isMainKeyActive(player_server) == true) {

                                        // Book Stay Follow
                                        {

                                            if (entity_book == null) {

                                                return;

                                            }

                                            Vec3 vec3 = Book.Fly.getStayPosition(entity_book);

                                            if (vec3.x == 0 && vec3.y == 0 && vec3.z == 0) {

                                                vec3 = EntityManager.DirectionalPos.getRayForward(player_server, Book.Fly.MAX_DISTANCE_SET_STAY, true).vec3();

                                            } else {

                                                if (entity_book.getX() == vec3.x && entity_book.getZ() == vec3.z) {

                                                    vec3 = null;

                                                } else {

                                                    vec3 = entity_book.position();

                                                }

                                            }

                                            if (vec3 == null) {

                                                Book.Fly.setFollow(player_server, entity_book);

                                            } else {

                                                Book.Fly.setStay(player_server, entity_book, vec3);

                                            }

                                        }

                                        NBTManager.Mob.setNumber(player_server, "main", "main_key_spam", 0, false);

                                    }

                                });

                                Core.DelayedWork.createBasic(10, () -> {

                                    if (NBTManager.Mob.getNumber(player_server, "main", "main_key_spam") == 2 && Utils.isMainKeyActive(player_server) == false) {

                                        Book.Fly.pickup(player_server);
                                        NBTManager.Mob.setNumber(player_server, "main", "main_key_spam", 0, false);

                                    }

                                });

                                Core.DelayedWork.createBasic(10, () -> {

                                    NBTManager.Mob.setNumber(player_server, "main", "main_key_spam", 0, false);

                                });

                            }

                        } else if (name.equals("main_release") == true) {

                            NBTManager.Mob.setLogic(player_server, "main", "is_main_key_active", false, false);

                        }

                    }

                } else {

                    {

                        if (name.startsWith("spell_b") == true) {

                            {

                                if (name.equals("spell_b3") == true) {

                                    SpellB.SeekingChain.key(player_server);

                                }

                            }

                        } else if (name.startsWith("spell_a1_") == true) {

                            {

                                if (name.equals("spell_a1_activate") == true) {

                                    {

                                        if (NBTManager.Mob.getLogic(player_server, "spell_a1", "is_active") == false) {

                                            NBTManager.Mob.setLogic(player_server, "spell_a1", "is_active", true, true);
                                            SpellA1.activate(player_server);
                                            GameUtils.playSound(player_server.serverLevel(), player_server.position(), 1.5, 20, "minecraft:block.note_block.chime");

                                            Core.DelayedWork.createBasic(3, () -> {

                                                GameUtils.playSound(player_server.serverLevel(), player_server.position(), 2, 20, "minecraft:block.note_block.chime");

                                            });

                                        } else {

                                            NBTManager.Mob.setLogic(player_server, "spell_a1", "is_active", false, true);
                                            SpellA1.deactivate(player_server);

                                            for (Entity entity : EntityManager.Population.getEverywhereStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_a1"}))) {

                                                entity.discard();

                                            }

                                            GameUtils.playSound(player_server.serverLevel(), player_server.position(), 1, 20, "minecraft:block.note_block.chime");

                                            Core.DelayedWork.createBasic(3, () -> {

                                                GameUtils.playSound(player_server.serverLevel(), player_server.position(), 0.5, 20, "minecraft:block.note_block.chime");

                                            });

                                        }

                                    }

                                } else if (name.equals("spell_a1_pause_all") == true) {

                                    {

                                        boolean value = NBTManager.Mob.getLogic(player_server, "spell_a1", "is_pause_all") == false;
                                        NBTManager.Mob.setLogic(player_server, "spell_a1", "is_pause_all", value, true);
                                        double pitch = 0;

                                        if (value == true) {

                                            pitch = 1.25;

                                        } else {

                                            pitch = 1.75;

                                        }

                                        GameUtils.playSound(player_server.serverLevel(), player_server.position(), pitch, 20, "minecraft:block.note_block.bell");

                                    }

                                } else if (name.startsWith("spell_a1_radius_") == true) {

                                    {

                                        if (name.equals("spell_a1_radius_stop") == true) {

                                            NBTManager.Mob.setNumber(player_server, "spell_a1", "radius_key_control", 0, false);
                                            NBTManager.Mob.setNumber(player_server, "spell_a1", "radius_key_control_tick", 0, false);

                                        } else if (name.equals("spell_a1_radius_increase") == true) {

                                            NBTManager.Mob.setNumber(player_server, "spell_a1", "radius_key_control", 2, false);

                                        } else if (name.equals("spell_a1_radius_decrease") == true) {

                                            NBTManager.Mob.setNumber(player_server, "spell_a1", "radius_key_control", 1, false);

                                        }

                                    }

                                }

                            }

                        }

                    }

                }

            }

        } else if (category.equals("gui") == true) {

            {

                if (name.equals("get_user") == true) {

                    {

                        String tag = Utils.Tag.getUser();

                        if (NBTManager.Mob.getLogic(player_server, "main", "is_user") == true) {

                            NBTManager.Mob.setLogic(player_server, "main", "is_user", false, true);
                            EntityManager.removeTag(player_server, tag);

                        } else {

                            NBTManager.Mob.setLogic(player_server, "main", "is_user", true, true);
                            EntityManager.addTag(player_server, tag);

                        }

                    }

                } else if (name.startsWith("book_") == true) {

                    {

                        if (name.equals("book_close") == true) {

                            Book.close(player_server);

                        } else if (name.equals("book_page_previous") == true) {

                            Book.pageTurnPrevious(player_server);

                        } else if (name.equals("book_page_next") == true) {

                            Book.pageTurnNext(player_server);

                        } else if (name.equals("book_compass_custom_set") == true) {

                            Book.CustomCompass.setCustom(player_server);

                        } else if (name.equals("book_text_display") == true) {

                            Book.TextDisplay.setType(player_server);

                        } else if (name.startsWith("book_page_flag") == true) {

                            {

                                if (name.startsWith("book_page_flag_custom") == true) {

                                    {

                                        if (name.startsWith("book_page_flag_custom_set") == true) {

                                            Book.CustomPageFlag.set(player_server, Integer.parseInt(name.substring("book_page_flag_custom_set".length())), Book.getCurrentPageName(player_server));

                                        } else {

                                            Book.CustomPageFlag.go(player_server, Integer.parseInt(name.substring("book_page_flag_custom".length())));

                                        }

                                    }

                                } else {

                                    Book.openByName(player_server, extra.getString("page_name"));

                                }

                            }

                        }

                    }

                } else if (name.startsWith("spell_b") == true) {

                    {

                        if (name.equals("spell_b_restart") == true) {

                            SpellB.cancel(player_server);

                        } else if (name.equals("spell_b1_buy") == true) {

                            {

                                int mana = extra.getInt("mana");

                                if (Mana.spend(player_server, mana) == true) {

                                    NBTManager.Mob.addNumber(player_server, "spell_b1", "ammo_max", mana * 10, true);

                                }

                            }

                        } else if (name.equals("spell_b2_buy") == true) {

                            {

                                int mana = extra.getInt("mana");

                                if (Mana.spend(player_server, mana) == true) {

                                    NBTManager.Mob.addNumber(player_server, "spell_b2", "capacitor_max", mana * 180, true);

                                }

                            }

                        } else if (name.equals("spell_b3_buy") == true) {

                            {

                                int mana = extra.getInt("mana");

                                if (Mana.spend(player_server, mana) == true) {

                                    NBTManager.Mob.addNumber(player_server, "spell_b3", "capacitor_max", mana * 40, true);

                                }

                            }

                        }

                    }

                } else if (name.startsWith("spell_a1_") == true) {

                    {

                        if (name.startsWith("spell_a1_activate_") == true) {

                            {

                                String type = name.substring("spell_a1_activate_".length());

                                if (type.equals("cards") == true) {

                                    type = "";

                                } else {

                                    type = "_effect";

                                }

                                for (int number = 1; number <= 13; number++) {

                                    NBTManager.Mob.setLogic(player_server, "spell_a1", "is_card_activate" + type + number, true, true);

                                }

                                if (type.isEmpty() == true) {

                                    SpellA1.Card.refresh(player_server);

                                }

                            }

                        } else if (name.startsWith("spell_a1_deactivate_") == true) {

                            {

                                String type = name.substring("spell_a1_deactivate_".length());

                                if (type.equals("cards") == true) {

                                    type = "";

                                } else {

                                    type = "_effect";

                                }

                                for (int number = 1; number <= 13; number++) {

                                    NBTManager.Mob.setLogic(player_server, "spell_a1", "is_card_activate" + type + number, false, true);

                                }

                            }

                        } else if (name.equals("spell_a1_buy") == true) {

                            {

                                int number = extra.getInt("number");
                                String positive_negative = extra.getString("positive_negative");
                                int capacitor_per_mana = extra.getInt("capacitor_per_mana");
                                int mana = extra.getInt("mana");

                                if (Mana.spend(player_server, mana) == true) {

                                    NBTManager.Mob.addNumber(player_server, "spell_a1", "capacitor_max_" + positive_negative + number, capacitor_per_mana * mana, true);

                                }

                            }

                        }

                    }

                }

            }

        }

    }

}
