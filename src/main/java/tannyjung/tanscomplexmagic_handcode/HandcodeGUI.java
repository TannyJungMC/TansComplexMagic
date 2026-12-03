package tannyjung.tanscomplexmagic_handcode;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.phys.Vec3;
import tannyjung.tanscomplexmagic_core.RegisterGUI;
import tannyjung.tanscomplexmagic_core.game.NBTManager;
import tannyjung.tanscomplexmagic_core.game.screen.ScreenDrawing;
import tannyjung.tanscomplexmagic_core.game.GameUtils;
import tannyjung.tanscomplexmagic_core.outside.network.NetworkManager;
import tannyjung.tanscomplexmagic_core.outside.OutsideUtils;
import tannyjung.tanscomplexmagic_core.outside.TimeUtils;
import tannyjung.tanscomplexmagic_handcode.systems.Book;
import tannyjung.tanscomplexmagic_handcode.systems.Mana;
import tannyjung.tanscomplexmagic_handcode.systems.SpellA1;
import tannyjung.tanscomplexmagic_handcode.systems.Utils;

import java.util.ArrayList;
import java.util.List;

public class HandcodeGUI {

    public static List<RegisterGUI.GUI> register () {

        List<RegisterGUI.GUI> list = new ArrayList<>();

        list.add(new RegisterGUI.GUI("book", "Home", () -> {

            generateBackground();

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * -12 + 0);
            ScreenDrawing.ComponentOverlay.Text.drawBasic(1, "Welcome to Tan's Complex Magic!");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.Text.drawParagraph(160, "   If you have a question, issue, or want to see progress of my mods. You can join my small Discord Community link in my website.");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.Text.drawParagraph(160, "   In short, Tan's Complex Magic is a support magic mod. Add a magic spell book with collection of my support spells. Designed with something like classes and idle game style. The magic requires your time as mana, the more time you spend in the game is the more powerful spells you can use.");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.Text.drawParagraph(160, "   Started developing on around October 2019, because I like some magic spells from Electroblob's Wizardry mod, especially support and summon magic. One day, I tried making my own magic systems using command blocks, then became SKYWIZA command block systems. Migrated to its own mod \"Lantern of the Woodlands\" on around September 2021, and now it is Tan's Complex Magic.");

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 2 + 0, 8 * -12 + 0);
            ScreenDrawing.ComponentOverlay.Text.drawBasic(1, "From Creator");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.Text.drawParagraph(160, "   My name is TannyJung, an artist from Thailand. Thank you for playing my mods! I am very happy to see people enjoy my hobby. You can support me by donate on Patreon, or simply by playing and sharing screenshots or videos with them. Your support can keep me motivated to continue developing mods. You can also follow me on socials. Some info about me, my social links, and info of my other projects can be found in my small website.");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.Text.drawParagraph(160, "   Hope you understand and respect in my style. I maybe not a good modder who open for requests and suggestions. I made mods for my feelings first, like artworks. Developed them using IntelliJ and MCreator. I might be a bit heretic, my ways maybe weird and different from the standard. If that makes you dislike me, I am sorry." );
            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 2 + 0, 8 * 10 + 0);

            ScreenDrawing.ComponentWidget.ButtonNormal.drawTextURL(160, "TannyJung's Website", "https://sites.google.com/view/tannyjung");

        }));

        list.add(new RegisterGUI.GUI("book", "Introduction", () -> {

            generateBackground();

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -12 + 0, 8 * 0 + 0);
            ScreenDrawing.ComponentOverlay.Text.drawCenteredBasic(1.5, "Introduction");

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 2 + 0, 8 * -12 + 0);
            ScreenDrawing.ComponentOverlay.Text.drawParagraph(160, "   A special book by me");
            ScreenDrawing.ComponentOverlay.Text.drawParagraph(160, "   It is a long story, so here is a summary. When I was adopted by a kind old elf who ran a magic shop in the city, so I got a job there. I started to learn the magic, even I am not a person who can control mana by natural. There are a lot of magic spell books there, these are my favorites.");

        }));

        list.add(new RegisterGUI.GUI("book", "Getting Started 1", () -> {

            generateBackground();

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -12 + 0, 8 * 0 + 0);
            ScreenDrawing.ComponentOverlay.Text.drawCenteredBasic(1.5, "Getting Started");

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 2 + 0, 8 * -12 + 0);
            ScreenDrawing.ComponentOverlay.Text.drawBasic(1, "User Role");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.Text.drawParagraph(160, "   By using my magic, you will need to get the user role first. Please read these important information before sign up for the role.");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.Text.drawParagraph(160, "   User role is a small magic designed to use with the book. It creates magic connection between you and the book, let you see magic statuses and control the spells using your hands from far distance. User role stores book status and your current progress at your body, so you will not lose them when you get a new book.");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.Text.drawParagraph(160, "   There are also the Laws of Magic you need to know and follow. The laws include magic users, all spell books for sale, and my book as well. They established by the Guardians of the Capital, the main guild of adventurer in our kingdom. To prevent the misuse of magic.");

        }));

        list.add(new RegisterGUI.GUI("book", "Getting Started 2", () -> {

            generateBackground();

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * -12 + 0);
            ScreenDrawing.ComponentOverlay.Text.drawParagraph(160, "   Here is the Laws of Magic by summary. There are 2 important laws related to the use of my book.");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.Text.drawParagraphBulletedList(160, "Do not use magic to harm people.");
            ScreenDrawing.ComponentOverlay.Text.drawParagraphBulletedList(160, "Do not use magic to destroy the structures");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.Text.drawParagraph(160, "   When cancel ...");

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * 10 + 0);

            ScreenDrawing.ComponentWidget.ButtonNormal.drawText(160, "Sign Up", () -> {

                NetworkManager.runServer("gui", "get_user", new CompoundTag());

            });

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 2 + 0, 8 * -12 + 0);
            ScreenDrawing.ComponentOverlay.Text.drawBasic(1, "Basic Book Functions");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.Text.drawParagraph(160, "   Before go deeper, you may need to know basic of how to use the book first. Here is basic functions of the book.");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.Text.drawParagraphBulletedList(160, "Open and close item book by hold it on right hand, hold the main key, then right click.");
            ScreenDrawing.ComponentOverlay.Text.drawParagraphBulletedList(160, "Open item book page by hold opened book on right hand and right click");
            ScreenDrawing.ComponentOverlay.Text.drawParagraphBulletedList(160, "Make the book fly by hold closed book on right hand, hold the main key, and right click on a block. This step needs user role, sign up in the book to receive it.");
            ScreenDrawing.ComponentOverlay.Text.drawParagraphBulletedList(160, "Pick up flying book by spam the main key 2 times within half second");
            ScreenDrawing.ComponentOverlay.Text.drawParagraphBulletedList(160, "Open flying book page by stand at front of it and click the main key");
            ScreenDrawing.ComponentOverlay.Text.drawParagraphBulletedList(160, "Set flying book mode between follow and stay by hold the main key for half second");

        }));

        list.add(new RegisterGUI.GUI("book", "Text Display", () -> {

            generateBackground();

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * -12 + 0);
            ScreenDrawing.ComponentOverlay.Text.drawBasic(1, "Text Display");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.Text.drawParagraph(160, "   A book additional feature. Show some text inside the box at bottom-left of the book. There are 4 types for display. You can swap between types by click at the icon at left side of display box. Here is list of all available types.");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.Text.drawParagraphBulletedList(160, "None (Gray) : Shows nothing. Just a blank space for your eyes to rest.");
            ScreenDrawing.ComponentOverlay.Text.drawParagraphBulletedList(160, "Mana Summary (Yellow) : Shows your current mana, charge, and remaining time until full.");
            ScreenDrawing.ComponentOverlay.Text.drawParagraphBulletedList(160, "Information (Green) : Shows some info that might be useful");
            ScreenDrawing.ComponentOverlay.Text.drawParagraphBulletedList(160, "Trigger (Red) : Shows some info and make a sound when it detects something. Sound will be produced only when the book is on your left or right hand, or while it is flying.");

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 2 + 0, 8 * -12 + 0);
            ScreenDrawing.ComponentWidget.Radio.drawTopic("Information Mode", "book", "text_display_information_mode", new String[]{"Current Game Time", "Distance to World Spawn", "Distance to Custom Compass Position", "Distance to Selected Ally"});
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentWidget.Radio.drawTopic("Trigger Mode", "book", "text_display_trigger_mode", new String[]{"Mana Full", "Light Level 0", "Insomnia Danger Zone", "Nearby Enemy Non-Player (20 Blocks)", "Nearby Enemy Non-Player (50 Blocks)", "Nearby Enemy Non-Player (100 Blocks)"});
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentWidget.Radio.drawTopic("Trigger Sound", "book", "text_display_trigger_sound", new String[]{"Bit", "Chime", "Hat", "Didgeridoo"});

        }));

        list.add(new RegisterGUI.GUI("book", "Ally List", () -> {

            generateBackground();

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * -12 + 0);
            ScreenDrawing.ComponentWidget.Board.drawEntity("Ally List", Utils.Tag.getAlly(ScreenDrawing.player_local), "Manage list of your ally. Some spell systems can interact with this list. Some can skip negative actions on them, and some can do actions directly to them.");

        }));

        // Basic Spells
        {

            list.add(new RegisterGUI.GUI("book", "Basic Spell - Wiki 1", () -> {

                generateBackground();

                ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -12 + 0, 8 * 0 + 0);
                ScreenDrawing.ComponentOverlay.Text.drawCenteredBasic(1.5, "Basic Spells");

                ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 2 + 0, 8 * -12 + 0);
                ScreenDrawing.ComponentOverlay.Text.drawParagraph(160, "   Basic spells is a list of small spells. Designed to be less complicated, easy to use, and can be used along with advanced spells.");
                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentOverlay.Text.drawParagraph(160, "   They are spells I like from the past. There are a lot of magic spell books there, these are my favorites.");
                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentOverlay.Text.drawParagraph(160, "   Unlike advanced spells, basic spells to the book to cast.");

            }));

            list.add(new RegisterGUI.GUI("book", "Basic Spell - Wiki 2", () -> {

                generateBackground();
                generateBasicSpellWiki(false, "Territory Guardian", 1, new String[]{"The 1st spell in the list. A spell of area guard. Make flying book shoots small fireballs at enemies.", "The book will target nearest enemy in the radius, within its line of sight. Then shoots homing fireballs with medium damage, one at a time. The delay between shots increases by the farther away enemy.", "There are 2 target modes. Attacker and enemy non-player. Attacker mode makes the book attack any non-ally creature that targets you, this including other players but only if they hurt you. While enemy non-player mode makes the book attack any non-ally creature in the type of enemy. Such as zombies, slimes, and pillagers."});
                generateBasicSpellWiki(true, "Shooting Star", 2, new String[]{"The 2nd spell in the list. A spell of temporary light. Create a movable light orb, which follow the book.", "The book turns mana to light. The brightness, radius, and duration of the light is based from the mana you spend. Smallest orb is like mana saving mode, can be useful in emergencies with longest light duration. While biggest orb uses a lot of mana, shortest duration, but can provide illumination over a large area.", "The light will work like a general light source. Can block monsters from spawning in the area, as well as prevent some spawner blocks to work."});

            }));

            list.add(new RegisterGUI.GUI("book", "Basic Spell - Wiki 3", () -> {

                generateBackground();
                generateBasicSpellWiki(false, "Seeking Chain", 1, new String[]{"The 3rd spell in the list. A spell of item collecting and creature pulling."});

            }));

            list.add(new RegisterGUI.GUI("book", "Basic Spell - Target Mark", () -> {

                generateBackground();
                ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * -12 + 0);
                ScreenDrawing.ComponentWidget.Board.drawEntity("Target Mark", Utils.Tag.getSystemUser(ScreenDrawing.player_local, "spell_b_target_mark"), "Special list of creatures for basic spells. Some spells support this list as the target selection, and do some actions to creatures in the list.");

            }));

            list.add(new RegisterGUI.GUI("book", "Basic Spell - Settings 1", () -> {

                generateBackground();
                int mana = Mana.get(ScreenDrawing.player_local)[0];

                ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * -12 + 0);
                ScreenDrawing.ComponentOverlay.Text.drawBasic(1, "Select Spell");
                ScreenDrawing.Position.addZ(8);

                ScreenDrawing.ComponentWidget.Radio.drawBasicTrigger("main", "spell_b", new String[]{"None", "Territory Guardian", "Shooting Star", "Seeking Chain", "Wall of Vines", "Pigeon Post"}, () -> {

                    NetworkManager.runServer("gui", "spell_b_restart", new CompoundTag());

                });

                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentOverlay.Text.drawBasic(1, "General Settings");
                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentWidget.Switch.drawText("spell_b", "is_overlay_enable", "Show Overlay");

                ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 2 + 0, 8 * -12 + 0);
                ScreenDrawing.ComponentOverlay.Text.drawBasic(1, "Territory Guardian Settings");
                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.Position.setMark(1);
                ScreenDrawing.ComponentWidget.Radio.drawTopic("Target", "spell_b1", "target", new String[]{"Attacker", "Non-Ally Player", "Mark"});
                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentWidget.Slider.drawText(160, 10, 100, 10, "spell_b1", "radius", "Radius");
                ScreenDrawing.Position.addZ(4);
                ScreenDrawing.ComponentWidget.Slider.drawText(160, 0, NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_b1", "ammo_max"), 1, "spell_b1", "ammo", "Ammunition");
                ScreenDrawing.Position.addZ(2);
                ScreenDrawing.Position.setMark(1);

                ScreenDrawing.ComponentWidget.ButtonNormal.drawTextLockable(79, true, mana < 1, "+10 / 1 Mana", "+10 / 1 Mana", () -> {

                    CompoundTag tag = new CompoundTag();
                    tag.putInt("mana", 1);
                    NetworkManager.runServer("gui", "spell_b1_buy", tag);

                });

                ScreenDrawing.Position.returnMark(1);
                ScreenDrawing.Position.addX(81);

                ScreenDrawing.ComponentWidget.ButtonNormal.drawTextLockable(79, true, mana < 10, "+100 / 10 Mana", "+100 / 10 Mana", () -> {

                    CompoundTag tag = new CompoundTag();
                    tag.putInt("mana", 10);
                    NetworkManager.runServer("gui", "spell_b1_buy", tag);

                });

                ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 2 + 0, 8 * 1 + 6);
                ScreenDrawing.ComponentOverlay.Text.drawBasic(1, "Shooting Star Settings");
                ScreenDrawing.Position.addZ(8);

                double capacitor = NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_b2", "capacitor");
                double level = NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_b2", "level");
                double remaining_time = 0;

                if (capacitor >= level) {

                    remaining_time = capacitor / level;

                }

                ScreenDrawing.ComponentOverlay.Text.drawBasic(ScreenDrawing.NORMAL_FONT_SCALE, "Remaining Time : " + TimeUtils.convertSecondToReadable((long) remaining_time));

                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentWidget.Slider.drawText(160, 1, 10, 1, "spell_b2", "level", "Level");
                ScreenDrawing.Position.addZ(4);
                ScreenDrawing.ComponentWidget.Slider.drawText(160, 0, NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_b2", "capacitor_max"), 1, "spell_b2", "capacitor", "Capacitor");
                ScreenDrawing.Position.addZ(2);
                ScreenDrawing.Position.setMark(1);

                ScreenDrawing.ComponentWidget.ButtonNormal.drawTextLockable(79, true, mana < 1, "+180 / 1 Mana", "+180 / 1 Mana", () -> {

                    CompoundTag tag = new CompoundTag();
                    tag.putInt("mana", 1);
                    NetworkManager.runServer("gui", "spell_b2_buy", tag);

                });

                ScreenDrawing.Position.returnMark(1);
                ScreenDrawing.Position.addX(81);

                ScreenDrawing.ComponentWidget.ButtonNormal.drawTextLockable(79, true, mana < 10, "+1800 / 10 Mana", "+1800 / 10 Mana", () -> {

                    CompoundTag tag = new CompoundTag();
                    tag.putInt("mana", 10);
                    NetworkManager.runServer("gui", "spell_b2_buy", tag);

                });

            }));

            list.add(new RegisterGUI.GUI("book", "Basic Spell - Settings 2", () -> {

                generateBackground();
                int mana = Mana.get(ScreenDrawing.player_local)[0];

                ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * -12 + 0);
                ScreenDrawing.ComponentOverlay.Text.drawBasic(1, "Seeking Chain Settings");
                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentOverlay.Text.drawBasic(ScreenDrawing.NORMAL_FONT_SCALE, "Remaining Time : " + TimeUtils.convertSecondToReadable((long) NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_b3", "capacitor")));
                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentWidget.Switch.drawText("spell_b3", "is_active", "Activate");
                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentWidget.Radio.drawTopic("Target", "spell_b3", "target", new String[]{"User", "Items and EXP Orbs", "Selected Ally", "Mark"});

                ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * 3 + 0);
                ScreenDrawing.ComponentWidget.Slider.drawText(160, 10, 100, 5, "spell_b3", "radius", "Radius");
                ScreenDrawing.Position.addZ(4);
                ScreenDrawing.ComponentWidget.Slider.drawText(160, 5, (int) (NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_b3", "radius") * 0.75), 1, "spell_b3", "radius_ignore", "Radius Ignore");
                ScreenDrawing.Position.addZ(4);
                ScreenDrawing.ComponentWidget.Slider.drawText(160, 0, NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_b3", "capacitor_max"), 1, "spell_b3", "capacitor", "Capacitor");
                ScreenDrawing.Position.addZ(2);
                ScreenDrawing.Position.setMark(1);

                ScreenDrawing.ComponentWidget.ButtonNormal.drawTextLockable(79, true, mana < 1, "+60 / 1 Mana", "+60 / 1 Mana", () -> {

                    CompoundTag tag = new CompoundTag();
                    tag.putInt("mana", 1);
                    NetworkManager.runServer("gui", "spell_b3_buy", tag);

                });

                ScreenDrawing.Position.returnMark(1);
                ScreenDrawing.Position.addX(81);

                ScreenDrawing.ComponentWidget.ButtonNormal.drawTextLockable(79, true, mana < 10, "+600 / 10 Mana", "+600 / 10 Mana", () -> {

                    CompoundTag tag = new CompoundTag();
                    tag.putInt("mana", 10);
                    NetworkManager.runServer("gui", "spell_b3_buy", tag);

                });


            }));

        }

        // Advanced Spell : False Divination
        {

            list.add(new RegisterGUI.GUI("book", "False Divination - Card Wiki 1", () -> generateAdvancedSpellFalseDivinationCardWiki(1, "Courage and Fear", new String[]{"   The 1st sign of zodiac. Aries is the ram full of courage. The legend is quite complicated, some is the golden ram sent by gods to save two children. After all, the ram becomes a symbol of courage and sacrifice.","   There is low information to tell what is the true power of this sign. Astral magicians said it can give some of courage to people to do something they are scared to do. Some of them discovered it can reduce their fear of height, or even make them not afraid to do illegal acts.", "After my tests, I can bring one of its power into the card. The power to see in the dark, as I am scared of darkness."}, new String[]{"   The card has ability to give people part of his courage to gains fear of darkness. On the other hand, flipping the card will breaks their wall of mind. Give them the test of Aries to facing the fear of darkness.", "   At the end, I would say that this card should be used in a good way. Not to hurt, oppress, or bully others. Hurting people with magic is also Illegal to the laws of magic."})));
            list.add(new RegisterGUI.GUI("book", "False Divination - Card Wiki 2", () -> generateAdvancedSpellFalseDivinationCardWiki(2, "Hardiness and Worthlessness", new String[]{"   The 2nd sign of zodiac. Taurus is the big strong bull. The legend is that Zeus turned himself into the strong white bull to win the heart of the princess Europa, then carrying her across the sea.", "   Even the history is about love and relationship, but the power of Taurus sign is one of strongest power in the zodiacs. The sign gives power of body protection that can protect the user from almost all physical damages, as though this is the bless of Zeus for the princess Europa.", "   Note that the sign does not giving people body strength, only body protection. Some magicians called it \"Iron Skin\"."}, new String[]{"   The card has ability to share part of Taurus protection to people and other creatures. Can absorbs almost all of incoming damages. While flipping the card not giving them vulnerability, but instead they will receive the feeling of drunken, as if heartbroken.", "   However, this sign seems to use a lot of mana than others, just like how powerful it is."})));
            list.add(new RegisterGUI.GUI("book", "False Divination - Card Wiki 3", () -> generateAdvancedSpellFalseDivinationCardWiki(3, "Hopeful and Hopeless", new String[]{"   The 3rd sign of zodiac. Gemini is the twins. Some history tell that they is Pollux and Castor. One has the bloodline of god, so he is an immortal. But other one is a mortal, since he is human. After Castor died, Pollux begged his father to give Castor immortality.", "   Gemini sign can make people feel of motivation, increasing their strength by no reason. Some astral magicians said that this sign is one of dangerous signs if use it incorrectly. Even it has the power to give people motivation, but can also give the feeling of discouraged and hopeless to some people."}, new String[]{"   The card has ability to give people feeling of bond, motivation, and energy. If flipping, it will make them feel tired and sometime hopeless."})));
            list.add(new RegisterGUI.GUI("book", "False Divination - Card Wiki 4", () -> generateAdvancedSpellFalseDivinationCardWiki(4, "Luck and Unluck", new String[]{"   The 4th sign of zodiac. Cancer is the crab. Some history tells that he crushed under the foot of Heracles. Moved by his loyalty, Hera brings him placed in the sky and becomes the Cancer constellation.", "   Many astral magicians said that Cancer is one of weakest signs in the zodiac, with the power of animal attraction. However after my some experiments, I discovered that it might be one of the most powerful sign. While making the card, I found out the true power of it \"Luck\". Sometimes I am very lucky, sometimes nearly die in accidents. Animals come toward you, because luck changes their destination."}, new String[]{"   The card has ability to control luck. Head up card gives good luck, head down card gives bad luck. While bad luck is opposite of good luck, it does not attract animals, but something from the darkness.", "   I would not recommend to use this power of luck, unless it is necessary. Be careful, the result of luck is unstable. Luck may change to unluck, or just no affect to targets."})));
            list.add(new RegisterGUI.GUI("book", "False Divination - Card Wiki 5", () -> generateAdvancedSpellFalseDivinationCardWiki(5, "", new String[]{"",""}, new String[]{""})));
            list.add(new RegisterGUI.GUI("book", "False Divination - Card Wiki 6", () -> generateAdvancedSpellFalseDivinationCardWiki(6, "", new String[]{"",""}, new String[]{""})));
            list.add(new RegisterGUI.GUI("book", "False Divination - Card Wiki 7", () -> generateAdvancedSpellFalseDivinationCardWiki(7, "Fairness and Unfairness", new String[]{"   The 7th sign of zodiac. The scales of justice. The only sign in the zodiac that represented as an object.", "   Libra does not have much information. No one know the true power of it. Some astral magicians discovered that it can detect liars perfectly, some discovered it can change some reality. So they mark this sign as can be dangerous.", "   I bring one of its popular powers into the card. Astral magicians named it \"Fair Fight\". It cleanses buffs and debuffs from all fighters in the arena, to prevent cheating."}, new String[]{"   However, big note for the use of Fair Fight. It seems that Libra somehow control over it. While it is in active, other zodiac cards will not work properly. This seems to be another mysterious power of Libra.", "   Another power I bring into flipped card \"Effect Sharing\". The card will share part of buffs and debuffs from the user to targets. But seems to only work with effects in the type of status, instant effects can not be shared."})));
            list.add(new RegisterGUI.GUI("book", "False Divination - Card Wiki 8", () -> generateAdvancedSpellFalseDivinationCardWiki(8, "", new String[]{"",""}, new String[]{""})));
            list.add(new RegisterGUI.GUI("book", "False Divination - Card Wiki 9", () -> generateAdvancedSpellFalseDivinationCardWiki(9, "", new String[]{"",""}, new String[]{""})));
            list.add(new RegisterGUI.GUI("book", "False Divination - Card Wiki 10", () -> generateAdvancedSpellFalseDivinationCardWiki(10, "", new String[]{"",""}, new String[]{""})));
            list.add(new RegisterGUI.GUI("book", "False Divination - Card Wiki 11", () -> generateAdvancedSpellFalseDivinationCardWiki(11, "", new String[]{"",""}, new String[]{""})));
            list.add(new RegisterGUI.GUI("book", "False Divination - Card Wiki 12", () -> generateAdvancedSpellFalseDivinationCardWiki(12, "", new String[]{"",""}, new String[]{""})));
            list.add(new RegisterGUI.GUI("book", "False Divination - Card Wiki 13", () -> generateAdvancedSpellFalseDivinationCardWiki(13, "", new String[]{"",""}, new String[]{""})));

            list.add(new RegisterGUI.GUI("book", "False Divination - Wiki", () -> {

                generateBackground();

                ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * -12 + 0);
                ScreenDrawing.ComponentOverlay.Text.drawBasic(1, "Advantage of Nightfall");
                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentOverlay.Text.drawParagraph(160, "   The stars can see clearer in the night. The zodiac is the constellations, they also affected by night time as well. When the sun goes down, the zodiac cards will spend less energy from their capacitors. Unlike day time, they use more energy as some of their powers was blocked by the sunlight.");

                ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 2 + 0, 8 * -12 + 0);
                ScreenDrawing.ComponentOverlay.Text.drawBasic(1, "Empowered Card");
                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentOverlay.Text.drawParagraph(160, "   Every time, the Earth rotates around itself. This changes some of the effects of zodiac signs. Every hour, one of zodiac cards will be empowered. Makes it generates free energy into its capacitor of positive or negative effect.");
                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentOverlay.Text.drawParagraph(160, "   From my tests. Empowered card have about 5 levels. Higher level is the more of capacitor recharge from the generation. Empower levels mostly randomly between 1 to 3, but sometimes rarely, it can get higher to 4 and 5.");

                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentOverlay.Text.drawBasic(ScreenDrawing.NORMAL_FONT_SCALE, "Current Empower");
                ScreenDrawing.Position.addZ(4);
                ScreenDrawing.ComponentOverlay.Text.drawBasic(ScreenDrawing.NORMAL_FONT_SCALE, "- Sign : " + SpellA1.getNameFromNumber((int) NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_a1", "empowered_card")));
                ScreenDrawing.Position.addZ(4);
                ScreenDrawing.ComponentOverlay.Text.drawBasic(ScreenDrawing.NORMAL_FONT_SCALE, "- Level : " + (int) NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_a1", "empowered_card_level"));
                ScreenDrawing.Position.addZ(4);
                String positive_negative = "";

                if (NBTManager.Mob.getLogic(ScreenDrawing.player_local, "spell_a1", "is_empowered_card_negative") == true) {

                    positive_negative = "Negative";

                } else {

                    positive_negative = "Positive";

                }

                ScreenDrawing.ComponentOverlay.Text.drawBasic(ScreenDrawing.NORMAL_FONT_SCALE, "- Effect Type : " + positive_negative);
                ScreenDrawing.Position.addZ(4);
                ScreenDrawing.ComponentOverlay.Text.drawBasic(ScreenDrawing.NORMAL_FONT_SCALE, "- Remaining Time : " + TimeUtils.convertSecondToReadable(TimeUtils.getRemain(NBTManager.Mob.getText(ScreenDrawing.player_local, "spell_a1", "timestamp_next_empower"))));

            }));

            list.add(new RegisterGUI.GUI("book", "False Divination - Target Mark", () -> {

                generateBackground();

                ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * -12 + 0);
                ScreenDrawing.ComponentWidget.Board.drawEntity("Target Mark", Utils.Tag.getSystemUser(ScreenDrawing.player_local, "spell_a1_target_mark"), "You can mark specific targets you want to give effects using this list. After adding them, you can enable target mode \"Mark\" in the card settings page.");

            }));

            list.add(new RegisterGUI.GUI("book", "False Divination - Settings 1", () -> {

                generateBackground();

                ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * -12 + 0);
                ScreenDrawing.ComponentOverlay.Text.drawBasic(1, "General Settings");
                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentWidget.Switch.drawText("spell_a1", "is_pause_all", "Pause All Cards");
                ScreenDrawing.Position.addZ(2);
                ScreenDrawing.ComponentWidget.Switch.drawText("spell_a1", "is_overlay_enable", "Show Overlay While Active");
                ScreenDrawing.Position.addZ(2);
                ScreenDrawing.ComponentWidget.Switch.drawText("spell_a1", "is_reverse_rotation", "Reverse Rotation");
                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentWidget.Slider.drawText(160, 1, 100, 1, "spell_a1", "radius", "Radius");
                ScreenDrawing.Position.addZ(4);
                ScreenDrawing.ComponentWidget.Slider.drawText(160, 0, 100, 1, "spell_a1", "radius_touch_ground", "Radius Touch Ground");

                ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * 6 + 5);

                ScreenDrawing.ComponentWidget.ButtonNormal.drawText(160, "Activate Effects", () -> {

                    NetworkManager.runServer("gui", "spell_a1_activate_effects", new CompoundTag());

                });

                ScreenDrawing.Position.addZ(2);

                ScreenDrawing.ComponentWidget.ButtonNormal.drawText(160, "Deactivate Effects", () -> {

                    NetworkManager.runServer("gui", "spell_a1_deactivate_effect", new CompoundTag());

                });

                ScreenDrawing.Position.addZ(2);
                ScreenDrawing.Position.setMarkZ(1);

                ScreenDrawing.ComponentWidget.ButtonNormal.drawText(79, "Activate Cards", () -> {

                    NetworkManager.runServer("gui", "spell_a1_activate_cards", new CompoundTag());

                });

                ScreenDrawing.Position.returnMarkZ(1);
                ScreenDrawing.Position.addX(81);

                ScreenDrawing.ComponentWidget.ButtonNormal.drawText(79, "Deactivate Cards", () -> {

                    NetworkManager.runServer("gui", "spell_a1_deactivate_cards", new CompoundTag());

                });

                generateAdvancedSpellFalseDivinationCardSettings(true, "Aries", 1, 60 * 3, 60 * 5);

            }));

            list.add(new RegisterGUI.GUI("book", "False Divination - Settings 2", () -> {

                generateBackground();
                generateAdvancedSpellFalseDivinationCardSettings(false, "Taurus", 2, 60 * 1, 60 * 5);
                generateAdvancedSpellFalseDivinationCardSettings(true, "Gemini", 3, 60 * 2, 60 * 5);

            }));

            list.add(new RegisterGUI.GUI("book", "False Divination - Settings 3", () -> {

                generateBackground();
                generateAdvancedSpellFalseDivinationCardSettings(false, "Cancer", 4, 60 * 3, 60 * 3);
                generateAdvancedSpellFalseDivinationCardSettings(true, "Leo", 5, 60 * 1, 60 * 4);

            }));

            list.add(new RegisterGUI.GUI("book", "False Divination - Settings 4", () -> {

                generateBackground();
                generateAdvancedSpellFalseDivinationCardSettings(false, "Virgo", 6, 60 * 1, 60 * 2);
                generateAdvancedSpellFalseDivinationCardSettings(true, "Libra", 7, 60 * 1, 60 * 1);

            }));

            list.add(new RegisterGUI.GUI("book", "False Divination - Settings 5", () -> {

                generateBackground();
                generateAdvancedSpellFalseDivinationCardSettings(false, "Scorpio", 8, 60 * 3, 60 * 2);
                generateAdvancedSpellFalseDivinationCardSettings(true, "Sagittarius", 9, 60 * 2, 60 * 4);

            }));

            list.add(new RegisterGUI.GUI("book", "False Divination - Settings 6", () -> {

                generateBackground();
                generateAdvancedSpellFalseDivinationCardSettings(false, "Capricorn", 10, 60 * 1, 60 * 3);
                generateAdvancedSpellFalseDivinationCardSettings(true, "Aquarius", 11, 60 * 2, 60 * 3);

            }));

            list.add(new RegisterGUI.GUI("book", "False Divination - Settings 7", () -> {

                generateBackground();
                generateAdvancedSpellFalseDivinationCardSettings(false, "Pisces", 12, 60 * 2, 60 * 3);
                generateAdvancedSpellFalseDivinationCardSettings(true, "Ophiuchus", 13, 60 * 1, 60 * 1);

            }));

        }

        return list;

    }
    
    private static void generateBackground () {

        ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -25 + 0, 8 * -15 + 0);
        ScreenDrawing.ComponentOverlay.Image.drawBasic(400, 240, "tanscomplexmagic:textures/screens/book/background.png");
        ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 1 + 0, 8 * 13 + 6);
        ScreenDrawing.ComponentOverlay.Image.drawSplit(168, 7, true, 24, (int) ((ScreenDrawing.player_local.clientLevel.dayTime() % 24000) / 1000), "tanscomplexmagic:textures/screens/book/clock.png");
        ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 25 + 0, 8 * 15 + 0);

        ScreenDrawing.ComponentWidget.ButtonImage.draw(16, 8, true, true, false, "tanscomplexmagic:textures/screens/book/close.png", () -> {

            NetworkManager.runServer("gui", "book_close", new CompoundTag());

        });

        // Page Number
        {

            int id = Book.getCurrentPageNumber(ScreenDrawing.player_local);
            StringBuilder page_left = new StringBuilder().append((id * 2) - 1);
            StringBuilder page_right = new StringBuilder().append(id * 2);

            while (page_left.length() < 3) {

                page_left.insert(0, "0");

            }

            while (page_right.length() < 3) {

                page_right.insert(0, "0");

            }

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -21 + 1, 8 * 12 + 0);
            ScreenDrawing.ComponentOverlay.Text.drawBasic(0.5, page_left.toString());
            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 19 + 6, 8 * 12 + 0);
            ScreenDrawing.ComponentOverlay.Text.drawBasic(0.5, page_right.toString());

        }

        // Page Turn
        {

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -23 - 4, 8 * 11 + 4);

            ScreenDrawing.ComponentWidget.ButtonImage.draw(32, 16, true, true, false, "tanscomplexmagic:textures/screens/book/page_previous.png", () -> {

                NetworkManager.runServer("gui", "book_page_previous", new CompoundTag());

            });

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 22 - 4, 8 * 11 + 4);

            ScreenDrawing.ComponentWidget.ButtonImage.draw(32, 16, true, true, false, "tanscomplexmagic:textures/screens/book/page_next.png", () -> {

                NetworkManager.runServer("gui", "book_page_next", new CompoundTag());

            });

        }

        // Compass
        {

            Vec3 destination_pos = null;
            int degree = 0;

            destination_pos = ScreenDrawing.player_local.clientLevel.getSharedSpawnPos().getCenter();
            degree = (int) OutsideUtils.Calculation.getDegreeDestinationX(ScreenDrawing.player_local.getYRot(), ScreenDrawing.player_local.getX(), ScreenDrawing.player_local.getZ(), destination_pos.x, destination_pos.z);
            degree = (int) Math.round(degree / 45.0);

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 2 - 0, 8 * 13 + 6);
            ScreenDrawing.ComponentOverlay.Image.drawSplit(56, 7, true, 8, degree, "tanscomplexmagic:textures/screens/book/compass.png");

            destination_pos = Book.CustomCompass.getCustom(ScreenDrawing.player_local);
            degree = (int) OutsideUtils.Calculation.getDegreeDestinationX(ScreenDrawing.player_local.getYRot(), ScreenDrawing.player_local.getX(), ScreenDrawing.player_local.getZ(), destination_pos.x, destination_pos.z);
            degree = (int) Math.round(degree / 45.0);

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 3 - 0, 8 * 13 + 6);
            ScreenDrawing.ComponentOverlay.Image.drawSplit(56, 7, true, 8, degree, "tanscomplexmagic:textures/screens/book/compass_custom.png");
            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 4 + 0, 8 * 13 + 8);

            ScreenDrawing.ComponentWidget.ButtonImage.draw(6, 3, true, true, false, "tanscomplexmagic:textures/screens/book/compass_custom_set.png", () -> {

                NetworkManager.runServer("gui", "book_compass_custom_set", new CompoundTag());

            });

        }

        // Text Display
        {

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * 13 + 8);

            int[] mana = Mana.get(ScreenDrawing.player_local);
            String type = NBTManager.Mob.getText(ScreenDrawing.player_local, "book", "text_display_type");
            int text_type = 0;
            String text = "";

            if (type.isEmpty() == false) {

                if (type.equals("mana") == true) {

                    text_type = 1;

                    {

                        String time = "";

                        if (mana[0] == Mana.CAPACITY_MAX) {

                            time = "Full";

                        } else {

                            time = "Will be full in " + TimeUtils.convertSecondToReadable(TimeUtils.getRemain(NBTManager.Mob.getText(ScreenDrawing.player_local, "main", "timestamp_mana")));

                        }

                        text = "§eMana " + mana[0] + "/" + Mana.CAPACITY_MAX + " Charge " + mana[1] + "/60 - " + time;

                    }

                } else {

                    if (type.equals("information") == true) {

                        text_type = 2;

                        {

                            String text_display_information_mode = NBTManager.Mob.getText(ScreenDrawing.player_local, "book", "text_display_information_mode");

                            if (text_display_information_mode.equals("Current Game Time") == true) {

                                {

                                    long current = ScreenDrawing.player_local.level().getDayTime();
                                    long hour = (((current % 24000) / 1000) + 6) % 24;
                                    long minute = (long) Math.floor(((current % 1000) / 1000.0) * 60.0);
                                    String time = String.valueOf(minute);

                                    if (time.length() == 1) {

                                        time = "0" + time;

                                    }

                                    time = hour + ":" + time;

                                    if (time.length() == 4) {

                                        time = "0" + time;

                                    }

                                    text = "Current game time is " + time + " of day " + ScreenDrawing.player_local.level().getGameTime() / 24000;

                                }

                            } else if (text_display_information_mode.equals("Distance to World Spawn") == true) {

                                text = "You are " + (int) ScreenDrawing.player_local.position().distanceTo(GameUtils.Space.getWorldSpawnPos(ScreenDrawing.player_local.level()).getCenter()) + " block(s) away from world spawn";

                            } else if (text_display_information_mode.equals("Distance to Custom Compass Position") == true) {

                                {

                                    int compassX = (int) NBTManager.Mob.getNumber(ScreenDrawing.player_local, "book", "custom_compassX");
                                    int compassZ = (int) NBTManager.Mob.getNumber(ScreenDrawing.player_local, "book", "custom_compassZ");
                                    text = "You are " + (int) ScreenDrawing.player_local.position().distanceTo(new Vec3(compassX, ScreenDrawing.player_local.getY(), compassZ)) + " block(s) away from custom compass position";

                                }

                            }

                            if (text.isEmpty() == false) {

                                text = "§a" + text;

                            }

                        }

                    } else if (type.equals("trigger") == true) {

                        text_type = 3;

                        {

                            String trigger_mode = NBTManager.Mob.getText(ScreenDrawing.player_local, "book", "text_display_trigger_mode");

                            if (trigger_mode.equals("Mana Full") == true) {

                                {

                                    if (mana[0] == Mana.CAPACITY_MAX) {

                                        text = "Mana is full";

                                    } else {

                                        text = "Mana will be full in " + TimeUtils.convertSecondToReadable(TimeUtils.getRemain(NBTManager.Mob.getText(ScreenDrawing.player_local, "main", "timestamp_mana")));

                                    }

                                }

                            }

                            if (text.isEmpty() == false) {

                                text = "§c" + text;

                            }

                        }

                    }

                    if (text.isEmpty() == true) {

                        text = NBTManager.Mob.getText(ScreenDrawing.player_local, "book", "text_display_text");

                    }

                }

            }

            ScreenDrawing.ComponentOverlay.Text.drawBasic(0.48, text);
            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -23 - 4, 8 * 13 + 6);
            ScreenDrawing.ComponentOverlay.Image.drawSplit(28, 7, true, 4, text_type, "tanscomplexmagic:textures/screens/book/text_display_type.png");
            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -23 - 4, 8 * 13 + 6);

            ScreenDrawing.ComponentWidget.ButtonImage.draw(14, 7, true, true, false, "tanscomplexmagic:textures/screens/book/text_display_type_set.png", () -> {

                NetworkManager.runServer("gui", "book_text_display", new CompoundTag());

            });

        }

        // Page Flags
        {

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -27 + 0, 8 * -12 + 0);

            ScreenDrawing.ComponentWidget.ButtonImage.draw(24, 16, false, true, false, "tanscomplexmagic:textures/screens/book/page_flag_home.png", () -> {

                CompoundTag tag = new CompoundTag();
                tag.putString("name", "Home");
                NetworkManager.runServer("gui", "book_page_flag", tag);

            });
            ScreenDrawing.Position.addZ(4);

            ScreenDrawing.ComponentWidget.ButtonImage.draw(24, 16, false, true, false, "tanscomplexmagic:textures/screens/book/page_flag_ally_list.png", () -> {

                CompoundTag tag = new CompoundTag();
                tag.putString("name", "Ally List");
                NetworkManager.runServer("gui", "book_page_flag", tag);

            });

            ScreenDrawing.Position.addZ(4);

            ScreenDrawing.ComponentWidget.ButtonImage.draw(24, 16, false, true, false, "tanscomplexmagic:textures/screens/book/page_flag_basic_spells.png", () -> {

                CompoundTag tag = new CompoundTag();
                tag.putString("name", "Basic Spell - Settings 1");
                NetworkManager.runServer("gui", "book_page_flag", tag);

            });

            ScreenDrawing.Position.addZ(4);

            ScreenDrawing.ComponentWidget.ButtonImage.draw(24, 16, false, true, false, "tanscomplexmagic:textures/screens/book/page_flag_spell_control.png", () -> {

                CompoundTag tag = new CompoundTag();
                tag.putString("name", "False Divination - Settings 1");
                NetworkManager.runServer("gui", "book_page_flag", tag);

            });

            // Custom
            {

                ScreenDrawing.Position.addZ(16);

                for (int number = 1; number <= 5; number++) {

                    ScreenDrawing.Position.setMark(1);
                    int number_final = number;

                    ScreenDrawing.ComponentWidget.ButtonImage.draw(24, 16, false, true, false, "tanscomplexmagic:textures/screens/book/page_flag_custom.png", () -> {

                        NetworkManager.runServer("gui", "book_page_flag_custom" + number_final, new CompoundTag());

                    });

                    ScreenDrawing.Position.setMarkX(1);
                    ScreenDrawing.Position.add(19, 2);
                    ScreenDrawing.ComponentWidget.ButtonImage.draw(8, 4, true, true, false, "tanscomplexmagic:textures/screens/book/page_flag_custom_set.png", () -> {

                        NetworkManager.runServer("gui", "book_page_flag_custom_set" + number_final, new CompoundTag());

                    });

                    ScreenDrawing.Position.returnMarkX(1);
                    ScreenDrawing.Position.addZ(2);

                }

            }

        }

        // Mana Bar
        {

            int[] mana = Mana.get(ScreenDrawing.player_local);
            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 24 + 3, 8 * 5 + 6);
            ScreenDrawing.ComponentOverlay.Image.drawSplit(61, 60, true, 61, mana[1], "tanscomplexmagic:textures/screens/book/mana_bar_charge.png");
            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 24 + 3, 8 * -14 + 4);
            ScreenDrawing.ComponentOverlay.Image.drawSplit(151, 150, true, 151, mana[0], "tanscomplexmagic:textures/screens/book/mana_bar.png");

        }

    }

    private static void generateBasicSpellWiki (boolean is_page_right, String name, int number, String[] descriptions) {

        int posX = 0;

        if (is_page_right == true) {

            posX = 8 * 2 + 0;

        } else {

            posX = 8 * -22 + 0;

        }

        ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, posX, 8 * -12 + 0);
        ScreenDrawing.Position.setMark(1);
        ScreenDrawing.ComponentOverlay.Image.drawBasic(16, 16, "tanscomplexmagic:textures/screens/spell_b/" + number + "_icon.png");
        ScreenDrawing.Position.returnMark(1);
        ScreenDrawing.Position.add(24, 8);
        ScreenDrawing.ComponentOverlay.Text.drawCenteredSideRight(1, name);
        ScreenDrawing.Position.returnMark(1);
        ScreenDrawing.Position.addZ(28);

        for (String scan : descriptions) {

            ScreenDrawing.ComponentOverlay.Text.drawParagraph(160, "   " + scan);
            ScreenDrawing.Position.addZ(8);

        }

    }
    
    private static void generateAdvancedSpellFalseDivinationCardWiki (int number, String caption, String[] description_left, String[] description_right) {

        generateBackground();

        ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * -12 + 0);
        ScreenDrawing.ComponentOverlay.Image.drawBasic(20, 36, "tanscomplexmagic:textures/screens/book/background_black.png");
        ScreenDrawing.Position.add(2, 2);
        ScreenDrawing.ComponentOverlay.Image.drawBasic(32, 32, "tanscomplexmagic:textures/block/spell_a1_card" + number + ".png");
        ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -18 + 0, 8 * -10 - 3);
        ScreenDrawing.ComponentOverlay.Text.drawCenteredSideRight(1, SpellA1.getNameFromNumber(number));
        ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -18 + 0, 8 * -9 - 1);
        ScreenDrawing.ComponentOverlay.Text.drawCenteredSideRight(ScreenDrawing.NORMAL_FONT_SCALE, caption);

        ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * -6 + 0);

        for (String scan : description_left) {

            ScreenDrawing.ComponentOverlay.Text.drawParagraph(160, scan);
            ScreenDrawing.Position.addZ(8);

        }

        ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 2 + 0, 8 * -12 + 0);

        for (String scan : description_right) {

            ScreenDrawing.ComponentOverlay.Text.drawParagraph(160, scan);
            ScreenDrawing.Position.addZ(8);

        }

        ScreenDrawing.Position.addZ(8);
        ScreenDrawing.ComponentOverlay.Image.drawBasic(160, 80, "tanscomplexmagic:textures/screens/spell_a/1_drawing_card" + number + ".png");

    }

    private static void generateAdvancedSpellFalseDivinationCardSettings (boolean is_page_right, String name, int number, int capacitor_per_mana_positive, int capacitor_per_mana_negative) {

        int posX = 0;

        if (is_page_right == true) {

            posX = 8 * 2 + 0;

        } else {

            posX = 8 * -22 + 0;

        }

        ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, posX, 8 * -12 + 0);
        ScreenDrawing.ComponentOverlay.Text.drawBasic(1, name + " Settings");
        ScreenDrawing.Position.addZ(8);
        ScreenDrawing.ComponentOverlay.Text.drawBasic( ScreenDrawing.NORMAL_FONT_SCALE, "Number of Target Detected : " + (int) NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_a1", "number_of_target_detected" + number));
        ScreenDrawing.Position.addZ(4);
        ScreenDrawing.ComponentOverlay.Text.drawBasic(ScreenDrawing.NORMAL_FONT_SCALE, "Remaining Duration : " + TimeUtils.convertSecondToReadable((long) NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_a1", "remaining_duration" + number)));
        ScreenDrawing.Position.addZ(8);
        ScreenDrawing.Position.setMarkZ(1);
        ScreenDrawing.ComponentWidget.Switch.drawText("spell_a1", "is_card_activate" + number, "Activate Card");
        ScreenDrawing.Position.addZ(2);
        ScreenDrawing.ComponentWidget.Switch.drawText("spell_a1", "is_card_activate_effect" + number, "Activate Effect");
        ScreenDrawing.Position.returnMarkZ(1);
        ScreenDrawing.Position.setMarkX(1);
        ScreenDrawing.Position.addX(80);
        ScreenDrawing.ComponentWidget.Switch.drawText("spell_a1", "is_card_negative" + number, "Flip Card");
        ScreenDrawing.Position.addZ(2);
        ScreenDrawing.ComponentWidget.Switch.drawText("spell_a1", "is_card_high_power_mode" + number, "High Power Mode");
        ScreenDrawing.Position.returnMarkX(1);

        // Targets
        {

            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.Text.drawBasic(ScreenDrawing.NORMAL_FONT_SCALE, "Targets");
            ScreenDrawing.Position.addZ(4);

            boolean is_libra_effect_sharing = number == 7 && NBTManager.Mob.getLogic(ScreenDrawing.player_local, "spell_a1", "is_card_negative7") == true;
            ScreenDrawing.ComponentWidget.Switch.drawTextLockable(true, is_libra_effect_sharing, "spell_a1", "is_card_target_user" + number, "User");
            ScreenDrawing.Position.addZ(2);
            ScreenDrawing.ComponentWidget.Switch.drawText("spell_a1", "is_card_target_ally_player" + number, "Ally Player");
            ScreenDrawing.Position.addZ(2);
            ScreenDrawing.ComponentWidget.Switch.drawText("spell_a1", "is_card_target_ally_non_player" + number, "Ally Non-Player");
            ScreenDrawing.Position.addZ(2);
            ScreenDrawing.ComponentWidget.Switch.drawText("spell_a1", "is_card_target_non_ally_player" + number, "Non-Ally Player");
            ScreenDrawing.Position.addZ(2);
            ScreenDrawing.ComponentWidget.Switch.drawText("spell_a1", "is_card_target_non_ally_non_player" + number, "Non-Ally Non-Player");
            ScreenDrawing.Position.addZ(2);
            ScreenDrawing.ComponentWidget.Switch.drawText("spell_a1", "is_card_target_mark" + number, "Mark");

        }

        // Capacitor
        {

            String empowered_positive = "";
            String empowered_negative = "";

            if (number == NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_a1", "empowered_card")) {

                int level = (int) NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_a1", "empowered_card_level");
                String text = "§7(+" + level + " Empower)";

                if (NBTManager.Mob.getLogic(ScreenDrawing.player_local, "spell_a1", "is_empowered_card_negative") == true) {

                    empowered_negative = text;

                } else {

                    empowered_positive = text;

                }

            }

            ScreenDrawing.Position.setZ(26);
            ScreenDrawing.ComponentWidget.Slider.drawTextWithSuffix(160, 0, NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_a1", "capacitor_max_positive" + number), 1, "spell_a1", "capacitor_positive" + number, "Capacitor Positive", empowered_positive);
            ScreenDrawing.Position.addZ(2);
            ScreenDrawing.Position.setMark(1);
            int mana = Mana.get(ScreenDrawing.player_local)[0];

            ScreenDrawing.ComponentWidget.ButtonNormal.drawTextLockable(79, true, mana < 1, "+" + capacitor_per_mana_positive + " / 1 Mana", "+" + capacitor_per_mana_positive + " / 1 Mana", () -> {

                CompoundTag tag = new CompoundTag();
                tag.putInt("number", number);
                tag.putString("positive_negative", "positive");
                tag.putInt("capacitor_per_mana", capacitor_per_mana_positive);
                tag.putInt("mana", 1);
                NetworkManager.runServer("gui", "spell_a1_buy", tag);

            });

            ScreenDrawing.Position.returnMark(1);
            ScreenDrawing.Position.addX(81);

            ScreenDrawing.ComponentWidget.ButtonNormal.drawTextLockable(79, true, mana < 10, "+" + capacitor_per_mana_positive * 10 + " / 10 Mana", "+" + capacitor_per_mana_positive * 10 + " / 10 Mana", () -> {

                CompoundTag tag = new CompoundTag();
                tag.putInt("number", number);
                tag.putString("positive_negative", "positive");
                tag.putInt("capacitor_per_mana", capacitor_per_mana_positive);
                tag.putInt("mana", 10);
                NetworkManager.runServer("gui", "spell_a1_buy", tag);

            });

            ScreenDrawing.Position.returnMarkX(1);
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentWidget.Slider.drawTextWithSuffix(160, 0, NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell_a1", "capacitor_max_negative" + number), 1, "spell_a1", "capacitor_negative" + number, "Capacitor Negative", empowered_negative);
            ScreenDrawing.Position.addZ(2);
            ScreenDrawing.Position.setMark(1);

            ScreenDrawing.ComponentWidget.ButtonNormal.drawTextLockable(79, true, mana < 1, "+" + capacitor_per_mana_negative + " / 1 Mana", "+" + capacitor_per_mana_negative + " / 1 Mana", () -> {

                CompoundTag tag = new CompoundTag();
                tag.putInt("number", number);
                tag.putString("positive_negative", "negative");
                tag.putInt("capacitor_per_mana", capacitor_per_mana_positive);
                tag.putInt("mana", 1);
                NetworkManager.runServer("gui", "spell_a1_buy", tag);

            });

            ScreenDrawing.Position.returnMark(1);
            ScreenDrawing.Position.addX(81);

            ScreenDrawing.ComponentWidget.ButtonNormal.drawTextLockable(79, true, mana < 10, "+" + capacitor_per_mana_negative * 10 + " / 10 Mana", "+" + capacitor_per_mana_negative * 10 + " / 10 Mana", () -> {

                CompoundTag tag = new CompoundTag();
                tag.putInt("number", number);
                tag.putString("positive_negative", "negative");
                tag.putInt("capacitor_per_mana", capacitor_per_mana_positive);
                tag.putInt("mana", 10);
                NetworkManager.runServer("gui", "spell_a1_buy", tag);

            });

        }

    }

}
