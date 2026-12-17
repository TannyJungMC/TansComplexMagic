package tannyjung.tanscomplexmagic_handcode;

import tannyjung.tanscomplexmagic_core.game.NBTManager;
import tannyjung.tanscomplexmagic_core.game.screen.ScreenDrawing;
import tannyjung.tanscomplexmagic_core.outside.TimeUtils;

public class HandcodeOverlay {
    
    public static void drawMenu () {



    }

    public static void drawInGame () {

        ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.TOP_LEFT, 10, 10);
        boolean have_basic_spell = false;

        // Basic Spells
        {

            String spell_b = NBTManager.Mob.getText(ScreenDrawing.player_local, "main", "spell_b");

            if (spell_b.isEmpty() == false && NBTManager.Mob.getLogic(ScreenDrawing.player_local, "spell_b", "is_overlay_enable") == true) {

                have_basic_spell = true;

                if (spell_b.equals("Territory Guardian") == true) {

                    ScreenDrawing.ComponentOverlay.Text.drawBasic(0.4, "§fAmmunition (" + (int) NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_b1", "ammo") + ")");

                } else if (spell_b.equals("Shooting Star") == true) {

                    {

                        double capacitor = NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_b2", "capacitor");
                        double level = NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_b2", "level");
                        double remaining_time = 0;

                        if (capacitor >= level) {

                            remaining_time = capacitor / level;

                        }

                        ScreenDrawing.ComponentOverlay.Text.drawBasic(0.4, "§fRemaining Time (" + TimeUtils.convertSecondToReadable((long) remaining_time) + ")");

                    }

                } else if (spell_b.equals("Seeking Chain") == true) {

                    {

                        ScreenDrawing.ComponentOverlay.Text.drawBasic(0.4, "§fActive (" + NBTManager.Mob.getLogic(ScreenDrawing.player_local, "spell_b3", "is_active") + ")");
                        ScreenDrawing.Position.addZ(2);
                        ScreenDrawing.ComponentOverlay.Text.drawBasic(0.4, "§fRemaining Time (" + TimeUtils.convertSecondToReadable((long) NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_b3", "capacitor")) + ")");

                    }

                } else if (spell_b.equals("Terra Flattening") == true) {

                    {

                        ScreenDrawing.ComponentOverlay.Text.drawBasic(0.4, "§fMode (" + NBTManager.Mob.getText(ScreenDrawing.player_local, "spell_b4", "mode") + ")");

                    }

                }

            }

        }

        // Advanced Spells
        {

            String advanced_spell = NBTManager.Mob.getText(ScreenDrawing.player_local, "main", "advanced_spell");

            advanced_spell = "test";









            if (advanced_spell.isEmpty() == false) {

                // False Divination
                {

                    if (NBTManager.Mob.getLogic(ScreenDrawing.player_local, "spell_a1", "is_active") == true && NBTManager.Mob.getLogic(ScreenDrawing.player_local, "spell_a1", "is_overlay_enable") == true) {

                        if (have_basic_spell == true) {

                            ScreenDrawing.Position.addZ(8);
                            ScreenDrawing.ComponentOverlay.Text.drawBasic(0.4, "§f------------------------------");
                            ScreenDrawing.Position.addZ(8);

                        }

                        ScreenDrawing.ComponentOverlay.Text.drawBasic(0.4, "§fPause All Cards (" + NBTManager.Mob.getLogic(ScreenDrawing.player_local, "spell_a1", "is_pause") + ")");
                        ScreenDrawing.Position.addZ(2);
                        ScreenDrawing.ComponentOverlay.Text.drawBasic(0.4, "§fRadius (" + (int) NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_a1", "radius") + ")");
                        ScreenDrawing.Position.addZ(8);

                        // Cards
                        {

                            int empowered_card = (int) NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_a1", "empowered_card");
                            boolean is_empowered_card_negative = NBTManager.Mob.getLogic(ScreenDrawing.player_local, "spell_a1", "is_empowered_card_negative");
                            StringBuilder status = new StringBuilder();
                            boolean is_high_power = false;
                            String positive_negative = "";
                            String card_status = "";

                            for (int number = 1; number <= 13; number++) {

                                if (NBTManager.Mob.getLogic(ScreenDrawing.player_local, "spell_a1", "is_card_activate" + number) == false) {

                                    continue;

                                }

                                ScreenDrawing.ComponentOverlay.Image.drawBasic(12, 12, "tanscomplexmagic:textures/block/spell_a1_card" + number + ".png");

                                // Status
                                {

                                    status.setLength(0);
                                    is_high_power = NBTManager.Mob.getLogic(ScreenDrawing.player_local, "spell_a1", "is_card_high_power_mode" + number) == true;

                                    if (NBTManager.Mob.getLogic(ScreenDrawing.player_local, "spell_a1", "is_card_negative" + number) == true) {

                                        if (is_high_power == true) {

                                            positive_negative = "§c[--] ";

                                        } else {

                                            positive_negative = "§c[-] ";

                                        }

                                    } else {

                                        if (is_high_power == true) {

                                            positive_negative = "§a[++] ";

                                        } else {

                                            positive_negative = "§a[+] ";

                                        }

                                    }

                                    status.append(positive_negative);
                                    status.append(" ");

                                    if (NBTManager.Mob.getLogic(ScreenDrawing.player_local, "spell_a1", "is_card_activate_effect" + number) == true) {

                                        card_status = NBTManager.Mob.getText(ScreenDrawing.player_local, "spell_a1", "card_status" + number);

                                        if (card_status.equals("Distributing") == true) {

                                            status.append("§b[O] ");

                                        } else if (card_status.equals("Flipping") == true) {

                                            status.append("§6[>] ");

                                        } else {

                                            status.append("§7[=] ");

                                        }

                                    }

                                    if (number == empowered_card) {

                                        status.append("§d");
                                        String symbol = "";

                                        if (is_empowered_card_negative == NBTManager.Mob.getLogic(ScreenDrawing.player_local, "spell_a1", "is_card_negative" + number)) {

                                            symbol = "<";

                                        } else {

                                            symbol = ">";

                                        }

                                        status.repeat(symbol, (int) NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_a1", "empowered_card_level"));
                                        status.append(" ").append(TimeUtils.convertSecondToReadable(TimeUtils.getRemain(NBTManager.Mob.getText(ScreenDrawing.player_local, "spell_a1", "timestamp_next_empower"))));

                                    }

                                    ScreenDrawing.Position.setMark(1);
                                    ScreenDrawing.Position.add(10, 2);
                                    ScreenDrawing.ComponentOverlay.Text.drawBasic(0.4, status.toString());

                                }

                                ScreenDrawing.Position.addZ(2);
                                String target_duration = "";

                                if (NBTManager.Mob.getText(ScreenDrawing.player_local, "spell_a1", "card_status" + number).equals("Distributing") == false || NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_a1", "number_of_target_detected" + number) == 0) {

                                    target_duration = "0";

                                } else {

                                    target_duration = (int) NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_a1", "number_of_target_detected" + number) + " - " + TimeUtils.convertSecondToReadable((long) NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_a1", "remaining_duration" + number));

                                }

                                ScreenDrawing.ComponentOverlay.Text.drawBasic(0.4, "§f" + target_duration);
                                ScreenDrawing.Position.returnMark(1);
                                ScreenDrawing.Position.addZ(15);

                            }

                        }

                    }

                }

            }

        }

    }

}
