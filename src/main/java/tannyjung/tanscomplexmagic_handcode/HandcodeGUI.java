package tannyjung.tanscomplexmagic_handcode;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.phys.Vec3;
import tannyjung.tanscomplexmagic_core.game.NBTManager;
import tannyjung.tanscomplexmagic_core.game.screen.GUIManager;
import tannyjung.tanscomplexmagic_core.game.screen.ScreenDrawing;
import tannyjung.tanscomplexmagic_core.outside.NetworkManager;
import tannyjung.tanscomplexmagic_core.outside.OutsideUtils;
import tannyjung.tanscomplexmagic_core.outside.TimeUtils;
import tannyjung.tanscomplexmagic_handcode.systems.Book;
import tannyjung.tanscomplexmagic_handcode.systems.Mana;
import tannyjung.tanscomplexmagic_handcode.systems.Spell1;
import tannyjung.tanscomplexmagic_handcode.systems.Utils;

public class HandcodeGUI {

    public static void add () {

        GUIManager.register(HandcodeGUIIndex.book_home, () -> {

            generateBackground();

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * -12 + 0);
            ScreenDrawing.ComponentOverlay.drawTextBasic(1, "Welcome to Tan's Complex Magic!");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.drawTextParagraph(160, "   If you have a question, issue, or want to see progress of my mods. You can join my small Discord Community link in my website.");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.drawTextParagraph(160, "   In short, Tan's Complex Magic is a support magic mod. Add a magic spell book with collection of my support spells. Designed with something like classes and idle game style. The magic requires your time as mana, the more time you spend in the game is the more powerful spells you can use.");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.drawTextParagraph(160, "   Started developing on around October 2019, because I like some magic spells from Electroblob's Wizardry mod, especially support and summon magic. One day, I tried making my own magic systems using command blocks, then became SKYWIZA command block systems. Migrated to its own mod \"Lantern of the Woodlands\" on around September 2021, and now it is Tan's Complex Magic.");

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 2 + 0, 8 * -12 + 0);
            ScreenDrawing.ComponentOverlay.drawTextBasic(1, "From Creator");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.drawTextParagraph(160, "   My name is TannyJung, an artist from Thailand. Thank you for playing my mods! I am very happy to see people enjoy my hobby. You can support me by donate on Patreon, or simply by playing and sharing screenshots or videos with them. Your support can keep me motivated to continue developing mods. You can also follow me on socials. Some info about me, my social links, and info of my other projects can be found in my small website.");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.drawTextParagraph(160, "   Hope you understand and respect in my style. I maybe not a good modder who open for requests and suggestions. I made mods for my feelings first, like artworks. Developed them using IntelliJ and MCreator. I might be a bit heretic, my ways maybe weird and different from the standard. If that makes you dislike me, I am sorry." );
            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 2 + 0, 8 * 10 + 0);

            ScreenDrawing.ComponentWidget.ButtonNormal.drawText(160, "TannyJung's Website", () -> {

                GUIManager.openScreenURLConfirmation("https://sites.google.com/view/tannyjung");

            });

        });

        GUIManager.register(HandcodeGUIIndex.book_introduction, () -> {

            generateBackground();

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -12 + 0, 8 * 0 + 0);
            ScreenDrawing.ComponentOverlay.drawTextCenteredBasic(1.5, "Introduction");

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 2 + 0, 8 * -12 + 0);
            ScreenDrawing.ComponentOverlay.drawTextParagraph(160, "   A special book by me");
            ScreenDrawing.ComponentOverlay.drawTextParagraph(160, "   It is a long story, so here is a summary. When I was adopted by a kind old elf who ran a magic shop in the city, so I got a job there. I started to learn the magic, even I am not a person who can control mana by natural. There are a lot of magic spell books there, these are my favorites.");

        });

        GUIManager.register(HandcodeGUIIndex.book_getting_started1, () -> {

            generateBackground();

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -12 + 0, 8 * 0 + 0);
            ScreenDrawing.ComponentOverlay.drawTextCenteredBasic(1.5, "Getting Started");

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 2 + 0, 8 * -12 + 0);
            ScreenDrawing.ComponentOverlay.drawTextBasic(1, "User Role");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.drawTextParagraph(160, "   By using my magic, you will need to get the user role first. Please read these important information before sign up for the role.");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.drawTextParagraph(160, "   User role is a small magic designed to use with the book. It creates magic connection between you and the book, let you see magic statuses and control the spells using your hands from far distance. User role stores book status and your current progress at your body, so you will not lose them when you get a new book.");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.drawTextParagraph(160, "   There are also the Laws of Magic you need to know and follow. The laws include magic users, all spell books for sale, and my book as well. They established by the Guardians of the Capital, the main guild of adventurer in our kingdom. To prevent the misuse of magic.");

        });

        GUIManager.register(HandcodeGUIIndex.book_getting_started2, () -> {

            generateBackground();

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * -12 + 0);
            ScreenDrawing.ComponentOverlay.drawTextParagraph(160, "   Here is the Laws of Magic by summary. There are 2 important laws related to the use of my book.");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.drawTextParagraphBulletedList(160, "Do not use magic to harm people.");
            ScreenDrawing.ComponentOverlay.drawTextParagraphBulletedList(160, "Do not use magic to destroy the structures");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.drawTextParagraph(160, "   When cancel ...");

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * 10 + 0);

            ScreenDrawing.ComponentWidget.ButtonNormal.drawText(160, "Sign Up", () -> {

                NetworkManager.runServer("gui", "get_user", new CompoundTag());

            });

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 2 + 0, 8 * -12 + 0);
            ScreenDrawing.ComponentOverlay.drawTextBasic(1, "Basic Book Functions");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.drawTextParagraph(160, "   Before go deeper, you may need to know basic of how to use the book first. Here is basic functions of the book.");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.drawTextParagraphBulletedList(160, "Open and close item book by hold it on right hand, hold the main key, then right click.");
            ScreenDrawing.ComponentOverlay.drawTextParagraphBulletedList(160, "Open item book page by hold opened book on right hand and right click");
            ScreenDrawing.ComponentOverlay.drawTextParagraphBulletedList(160, "Make the book fly by hold closed book on right hand, hold the main key, and right click on a block. This step needs user role, sign up in the book to receive it.");
            ScreenDrawing.ComponentOverlay.drawTextParagraphBulletedList(160, "Pick up flying book by spam the main key 2 times within half second");
            ScreenDrawing.ComponentOverlay.drawTextParagraphBulletedList(160, "Open flying book page by stand at front of it and click the main key");
            ScreenDrawing.ComponentOverlay.drawTextParagraphBulletedList(160, "Set flying book mode between follow and stay by hold the main key for half second");

        });

        GUIManager.register(HandcodeGUIIndex.book_text_display, () -> {

            generateBackground();

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * -12 + 0);
            ScreenDrawing.ComponentOverlay.drawTextBasic(1, "Text Display");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.drawTextParagraph(160, "   A book additional feature. Show some text inside the box at bottom-left of the book. There are 4 types for display. You can swap between types by click at the icon at left side of display box. Here is list of all available types.");
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.drawTextParagraphBulletedList(160, "None (Gray) : Shows nothing. Just a blank space for your eyes to rest.");
            ScreenDrawing.ComponentOverlay.drawTextParagraphBulletedList(160, "Mana Summary (Yellow) : Shows your current mana, charge, and remaining time until full.");
            ScreenDrawing.ComponentOverlay.drawTextParagraphBulletedList(160, "Information (Green) : Shows some info that might be useful");
            ScreenDrawing.ComponentOverlay.drawTextParagraphBulletedList(160, "Trigger (Red) : Shows some info and make a sound when it detects something. Sound will be produced only when the book is on your left or right hand, or while it is flying.");

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 2 + 0, 8 * -12 + 0);
            ScreenDrawing.ComponentWidget.Radio.drawBasic("Information Mode", "book", "text_display_information_mode", new String[]{"Current Game Time", "Distance to World Spawn", "Distance to Custom Compass Position", "Distance to Selected Ally"});
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentWidget.Radio.drawBasic("Trigger Mode", "book", "text_display_trigger_mode", new String[]{"Mana Full", "Light Level 0", "Insomnia Danger Zone", "Nearby Enemy Non-Player (20 Blocks)", "Nearby Enemy Non-Player (50 Blocks)", "Nearby Enemy Non-Player (100 Blocks)"});
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentWidget.Radio.drawBasic("Trigger Sound", "book", "text_display_trigger_sound", new String[]{"Bit", "Chime", "Hat", "Didgeridoo"});

        });

        GUIManager.register(HandcodeGUIIndex.book_ally_list, () -> {

            generateBackground();

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * -12 + 0);
            ScreenDrawing.ComponentWidget.Board.drawEntity("Ally List", Utils.Tag.getAlly(ScreenDrawing.player_local), "   Manage list of your ally. Some spell systems can interact with this list. Some can skip negative actions on them, and some can do actions directly to them.");

        });

        // Basic Spells
        {

            GUIManager.register(HandcodeGUIIndex.book_basic_spell_wiki1, () -> {

                generateBackground();

                ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -12 + 0, 8 * 0 + 0);
                ScreenDrawing.ComponentOverlay.drawTextCenteredBasic(1.5, "Basic Spells");

                ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 2 + 0, 8 * -12 + 0);
                ScreenDrawing.ComponentOverlay.drawTextParagraph(160, "   Basic spells is a list of small spells. Designed to be less complicated, easy to use, and can be used along with advanced spells.");
                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentOverlay.drawTextParagraph(160, "   They are spells I like from the past. There are a lot of magic spell books there, these are my favorites.");
                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentOverlay.drawTextParagraph(160, "   Unlike advanced spells, basic spells to the book to cast.");

            });

            GUIManager.register(HandcodeGUIIndex.book_basic_spell_wiki2, () -> {

                generateBackground();
                generateBasicSpellWiki(false, "Territory Guardian", "tanscomplexmagic:textures/screens/old/basicspell11.png", new String[]{"   One of my oldest spell", "   A spell of area protection. Make flying book shoots small fireballs at enemies. The book will target nearest enemy in the radius, within its line of sight. Then shoots homing fireballs with medium damage, one at a time. The delay between shots increases by the farther away enemy."});

            });

            GUIManager.register(HandcodeGUIIndex.book_basic_spell_settings1, () -> {

                generateBackground();
                int mana = Mana.get(ScreenDrawing.player_local)[0];

                ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * -12 + 0);
                ScreenDrawing.ComponentOverlay.drawTextBasic(1, "General Settings");
                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentWidget.Switch.drawText("basic_spell", "is_overlay_enable", "Show Overlay");
                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentWidget.Radio.drawTrigger("Select Spell", "main", "basic_spell", new String[]{"None", "Territory Guardian", "Shooting Star", "Wall of Vines", "Spatial Tentacle", "Pigeon Post"}, () -> {

                    NetworkManager.runServer("gui", "basic_spell_restart", new CompoundTag());

                });

                ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 2 + 0, 8 * -12 + 0);
                ScreenDrawing.ComponentOverlay.drawTextBasic(1, "Territory Guardian Settings");
                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentWidget.Radio.drawBasic("Target", "basic_spell1", "target", new String[]{"Attacker", "Enemy Non-Player"});
                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentWidget.Slider.drawText(160, 10, 100, 10, "basic_spell1", "radius", "Radius");
                ScreenDrawing.Position.addZ(4);
                ScreenDrawing.ComponentWidget.Slider.drawText(160, 0, NBTManager.Mob.getNumber(ScreenDrawing.player_local, "basic_spell1", "ammo_max"), 1, "basic_spell1", "ammo", "Ammunition");
                ScreenDrawing.Position.addZ(2);
                ScreenDrawing.Position.setMark();

                ScreenDrawing.ComponentWidget.ButtonNormal.drawTextLockable(80, true, mana < 1, "+10 / 1 Mana", "+10 / 1 Mana", () -> {

                    CompoundTag tag = new CompoundTag();
                    tag.putInt("mana", 1);
                    NetworkManager.runServer("gui", "basic_spell1_buy", tag);

                });

                ScreenDrawing.Position.returnMark();
                ScreenDrawing.Position.addX(80);

                ScreenDrawing.ComponentWidget.ButtonNormal.drawTextLockable(80, true, mana < 10, "+100 / 10 Mana", "+100 / 10 Mana", () -> {

                    CompoundTag tag = new CompoundTag();
                    tag.putInt("mana", 10);
                    NetworkManager.runServer("gui", "basic_spell1_buy", tag);

                });

                ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 2 + 0, 8 * 1 + 6);
                ScreenDrawing.ComponentOverlay.drawTextBasic(1, "Shooting Star Settings");
                ScreenDrawing.Position.addZ(8);

                double capacitor = NBTManager.Mob.getNumber(ScreenDrawing.player_local, "basic_spell2", "capacitor");
                double level = NBTManager.Mob.getNumber(ScreenDrawing.player_local, "basic_spell2", "level");
                double remaining_time = 0;

                if (capacitor >= level) {

                    remaining_time = capacitor / level;

                }

                ScreenDrawing.ComponentOverlay.drawTextBasic(ScreenDrawing.NORMAL_FONT_SCALE, "Remaining Time : " + TimeUtils.convertSecondToReadable((long) remaining_time));

                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentWidget.Slider.drawText(160, 1, 10, 1, "basic_spell2", "level", "Level");
                ScreenDrawing.Position.addZ(4);
                ScreenDrawing.ComponentWidget.Slider.drawText(160, 0, NBTManager.Mob.getNumber(ScreenDrawing.player_local, "basic_spell2", "capacitor_max"), 1, "basic_spell2", "capacitor", "Capacitor");
                ScreenDrawing.Position.addZ(2);
                ScreenDrawing.Position.setMark();

                ScreenDrawing.ComponentWidget.ButtonNormal.drawTextLockable(80, true, mana < 1, "+180 / 1 Mana", "+180 / 1 Mana", () -> {

                    CompoundTag tag = new CompoundTag();
                    tag.putInt("mana", 1);
                    NetworkManager.runServer("gui", "basic_spell2_buy", tag);

                });

                ScreenDrawing.Position.returnMark();
                ScreenDrawing.Position.addX(80);

                ScreenDrawing.ComponentWidget.ButtonNormal.drawTextLockable(80, true, mana < 10, "+1800 / 10 Mana", "+1800 / 10 Mana", () -> {

                    CompoundTag tag = new CompoundTag();
                    tag.putInt("mana", 10);
                    NetworkManager.runServer("gui", "basic_spell2_buy", tag);

                });

            });

        }

        // Spell 1
        {

            GUIManager.register(HandcodeGUIIndex.book_spell1_wiki_card1, () -> generateSpell1CardWiki(1, "Courage and Fear", "drawing_spell1_eyes", new String[]{"   The 1st sign of zodiac. Aries is the ram full of courage. The legend is quite complicated, some is the golden ram sent by gods to save two children. After all, the ram becomes a symbol of courage and sacrifice.","   There is low information to tell what is the true power of this sign. Astral magicians said it can give some of courage to people to do something they are scared to do. Some of them discovered it can reduce their fear of height, or even make them not afraid to do illegal acts.", "After my tests, I can bring one of its power into the card. The power to see in the dark, as I am scared of darkness."}, new String[]{"   The card has ability to give people part of his courage to gains fear of darkness. On the other hand, flipping the card will breaks their wall of mind. Give them the test of Aries to facing the fear of darkness.", "   At the end, I would say that this card should be used in a good way. Not to hurt, oppress, or bully others. Hurting people with magic is also Illegal to the laws of magic."}));
            GUIManager.register(HandcodeGUIIndex.book_spell1_wiki_card2, () -> generateSpell1CardWiki(2, "Hardiness and Worthlessness", "", new String[]{"   The 2nd sign of zodiac. Taurus is the big strong bull. The legend is that Zeus turned himself into the strong white bull to win the heart of the princess Europa, then carrying her across the sea.", "   Even the history is about love and relationship, but the power of Taurus sign is one of strongest power in the zodiacs. The sign gives power of body protection that can protect the user from almost all physical damages, as though this is the bless of Zeus for the princess Europa.", "   Note that the sign does not giving people body strength, only body protection. Some magicians called it \"Iron Skin\"."}, new String[]{"   The card has ability to share part of Taurus protection to people and other creatures. Can absorbs almost all of incoming damages. While flipping the card not giving them vulnerability, but instead they will receive the feeling of drunken, as if heartbroken.", "   However, this sign seems to use a lot of mana than others, just like how powerful it is."}));
            GUIManager.register(HandcodeGUIIndex.book_spell1_wiki_card3, () -> generateSpell1CardWiki(3, "Hopeful and Hopeless", "", new String[]{"   The 3rd sign of zodiac. Gemini is the twins. Some history tell that they is Pollux and Castor. One has the bloodline of god, so he is an immortal. But other one is a mortal, since he is human. After Castor died, Pollux begged his father to give Castor immortality.", "   Gemini sign can make people feel of motivation, increasing their strength by no reason. Some astral magicians said that this sign is one of dangerous signs if use it incorrectly. Even it has the power to give people motivation, but can also give the feeling of discouraged and hopeless to some people."}, new String[]{"   The card has ability to give people feeling of bond, motivation, and energy. If flipping, it will make them feel tired and sometime hopeless."}));
            GUIManager.register(HandcodeGUIIndex.book_spell1_wiki_card4, () -> generateSpell1CardWiki(4, "Luck and Unluck", "drawing_spell1_creature_attraction", new String[]{"   The 4th sign of zodiac. Cancer is the crab. Some history tells that he crushed under the foot of Heracles. Moved by his loyalty, Hera brings him placed in the sky and becomes the Cancer constellation.", "   Many astral magicians said that Cancer is one of weakest signs in the zodiac, with the power of animal attraction. However after my some experiments, I discovered that it might be one of the most powerful sign. While making the card, I found out the true power of it \"Luck\". Sometimes I am very lucky, sometimes nearly die in accidents. Animals come toward you, because luck changes their destination."}, new String[]{"   The card has ability to control luck. Head up card gives good luck, head down card gives bad luck. While bad luck is opposite of good luck, it does not attract animals, but something from the darkness.", "   I would not recommend to use this power of luck, unless it is necessary. Be careful, the result of luck is unstable. Luck may change to unluck, or just no affect to targets."}));
            GUIManager.register(HandcodeGUIIndex.book_spell1_wiki_card5, () -> generateSpell1CardWiki(5, "", "", new String[]{"",""}, new String[]{""}));
            GUIManager.register(HandcodeGUIIndex.book_spell1_wiki_card6, () -> generateSpell1CardWiki(6, "", "", new String[]{"",""}, new String[]{""}));
            GUIManager.register(HandcodeGUIIndex.book_spell1_wiki_card7, () -> generateSpell1CardWiki(7, "Fairness and Unfairness", "drawing_spell1_scales_of_justice", new String[]{"   The 7th sign of zodiac. The scales of justice. The only sign in the zodiac that represented as an object.", "   Libra does not have much information. No one know the true power of it. Some astral magicians discovered that it can detect liars perfectly, some discovered it can change some reality. So they mark this sign as can be dangerous.", "   I bring one of its popular powers into the card. Astral magicians named it \"Fair Fight\". It cleanses buffs and debuffs from all fighters in the arena, to prevent cheating."}, new String[]{"   However, big note for the use of Fair Fight. It seems that Libra somehow control over it. While it is in active, other zodiac cards will not work properly. This seems to be another mysterious power of Libra.", "   Another power I bring into flipped card \"Effect Sharing\". The card will share part of buffs and debuffs from the user to targets. But seems to only work with effects in the type of status, instant effects can not be shared."}));
            GUIManager.register(HandcodeGUIIndex.book_spell1_wiki_card8, () -> generateSpell1CardWiki(8, "", "", new String[]{"",""}, new String[]{""}));
            GUIManager.register(HandcodeGUIIndex.book_spell1_wiki_card9, () -> generateSpell1CardWiki(9, "", "", new String[]{"",""}, new String[]{""}));
            GUIManager.register(HandcodeGUIIndex.book_spell1_wiki_card10, () -> generateSpell1CardWiki(10, "", "", new String[]{"",""}, new String[]{""}));
            GUIManager.register(HandcodeGUIIndex.book_spell1_wiki_card11, () -> generateSpell1CardWiki(11, "", "", new String[]{"",""}, new String[]{""}));
            GUIManager.register(HandcodeGUIIndex.book_spell1_wiki_card12, () -> generateSpell1CardWiki(12, "", "", new String[]{"",""}, new String[]{""}));
            GUIManager.register(HandcodeGUIIndex.book_spell1_wiki_card13, () -> generateSpell1CardWiki(13, "", "", new String[]{"",""}, new String[]{""}));

            GUIManager.register(HandcodeGUIIndex.book_spell1_wiki, () -> {

                generateBackground();

                ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * -12 + 0);
                ScreenDrawing.ComponentOverlay.drawTextBasic(1, "Advantage of Nightfall");
                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentOverlay.drawTextParagraph(160, "   The stars can see clearer in the night. The zodiac is the constellations, they also affected by night time as well. When the sun goes down, the zodiac cards will spend less energy from their capacitors. Unlike day time, they use more energy as some of their powers was blocked by the sunlight.");

                ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 2 + 0, 8 * -12 + 0);
                ScreenDrawing.ComponentOverlay.drawTextBasic(1, "Empowered Card");
                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentOverlay.drawTextParagraph(160, "   Every time, the Earth rotates around itself. This changes some of the effects of zodiac signs. Every hour, one of zodiac cards will be empowered. Makes it generates free energy into its capacitor of positive or negative effect.");
                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentOverlay.drawTextParagraph(160, "   From my tests. Empowered card have about 5 levels. Higher level is the more of capacitor recharge from the generation. Empower levels mostly randomly between 1 to 3, but sometimes rarely, it can get higher to 4 and 5.");

                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentOverlay.drawTextBasic(ScreenDrawing.NORMAL_FONT_SCALE, "Current Empower");
                ScreenDrawing.Position.addZ(4);
                ScreenDrawing.ComponentOverlay.drawTextBasic(ScreenDrawing.NORMAL_FONT_SCALE, "- Sign : " + Spell1.getNameFromNumber((int) NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell1", "empowered_card")));
                ScreenDrawing.Position.addZ(4);
                ScreenDrawing.ComponentOverlay.drawTextBasic(ScreenDrawing.NORMAL_FONT_SCALE, "- Level : " + (int) NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell1", "empowered_card_level"));
                ScreenDrawing.Position.addZ(4);
                String positive_negative = "";

                if (NBTManager.Mob.getLogic(ScreenDrawing.player_local, "spell1", "is_empowered_card_negative") == true) {

                    positive_negative = "Negative";

                } else {

                    positive_negative = "Positive";

                }

                ScreenDrawing.ComponentOverlay.drawTextBasic(ScreenDrawing.NORMAL_FONT_SCALE, "- Effect Type : " + positive_negative);
                ScreenDrawing.Position.addZ(4);
                ScreenDrawing.ComponentOverlay.drawTextBasic(ScreenDrawing.NORMAL_FONT_SCALE, "- Remaining Time : " + TimeUtils.convertSecondToReadable(TimeUtils.getRemain(NBTManager.Mob.getText(ScreenDrawing.player_local, "spell1", "timestamp_next_bonus"))));

            });

            GUIManager.register(HandcodeGUIIndex.book_spell1_target_mark, () -> {

                generateBackground();

                ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * -12 + 0);
                ScreenDrawing.ComponentWidget.Board.drawEntity("Target Mark", Utils.Tag.getSystemUser(ScreenDrawing.player_local, "spell1_mark"), "   You can mark specific targets you want to give effects using this list. Once adding them, you can enable target mode \"Mark\" in the card settings page.");

            });

            GUIManager.register(HandcodeGUIIndex.book_spell1_general_settings_and_card_settings1, () -> {

                generateBackground();

                ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * -12 + 0);
                ScreenDrawing.ComponentOverlay.drawTextBasic(1, "General Settings");
                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentWidget.Switch.drawText("spell1", "is_pause_all", "Pause All Cards");
                ScreenDrawing.Position.addZ(2);
                ScreenDrawing.ComponentWidget.Switch.drawText("spell1", "is_overlay_enable", "Show Overlay While Active");
                ScreenDrawing.Position.addZ(2);
                ScreenDrawing.ComponentWidget.Switch.drawText("spell1", "is_reverse_rotation", "Reverse Rotation");
                ScreenDrawing.Position.addZ(8);
                ScreenDrawing.ComponentWidget.Slider.drawText(160, 1, 100, 1, "spell1", "radius", "Radius");
                ScreenDrawing.Position.addZ(4);
                ScreenDrawing.ComponentWidget.Slider.drawText(160, 0, 100, 1, "spell1", "radius_touch_ground", "Radius Touch Ground");

                ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * 6 + 5);

                ScreenDrawing.ComponentWidget.ButtonNormal.drawText(160, "Activate Effects", () -> {

                    NetworkManager.runServer("gui", "spell1_activate_effects", new CompoundTag());

                });

                ScreenDrawing.Position.addZ(2);

                ScreenDrawing.ComponentWidget.ButtonNormal.drawText(160, "Deactivate Effects", () -> {

                    NetworkManager.runServer("gui", "spell1_deactivate_effect", new CompoundTag());

                });

                ScreenDrawing.Position.addZ(2);
                ScreenDrawing.Position.setMarkZ();

                ScreenDrawing.ComponentWidget.ButtonNormal.drawText(80, "Activate Cards", () -> {

                    NetworkManager.runServer("gui", "spell1_activate_cards", new CompoundTag());

                });

                ScreenDrawing.Position.returnMarkZ();
                ScreenDrawing.Position.addX(80);

                ScreenDrawing.ComponentWidget.ButtonNormal.drawText(80, "Deactivate Cards", () -> {

                    NetworkManager.runServer("gui", "spell1_deactivate_cards", new CompoundTag());

                });

                generateSpell1CardSettings(true, "Aries", 1, 60 * 3, 60 * 5);

            });

            GUIManager.register(HandcodeGUIIndex.book_spell1_card_settings2, () -> {

                generateBackground();
                generateSpell1CardSettings(false, "Taurus", 2, 60 * 1, 60 * 5);
                generateSpell1CardSettings(true, "Gemini", 3, 60 * 2, 60 * 5);

            });

            GUIManager.register(HandcodeGUIIndex.book_spell1_card_settings3, () -> {

                generateBackground();
                generateSpell1CardSettings(false, "Cancer", 4, 60 * 3, 60 * 3);
                generateSpell1CardSettings(true, "Leo", 5, 60 * 1, 60 * 4);

            });

            GUIManager.register(HandcodeGUIIndex.book_spell1_card_settings4, () -> {

                generateBackground();
                generateSpell1CardSettings(false, "Virgo", 6, 60 * 1, 60 * 2);
                generateSpell1CardSettings(true, "Libra", 7, 60 * 1, 60 * 1);

            });

            GUIManager.register(HandcodeGUIIndex.book_spell1_card_settings5, () -> {

                generateBackground();
                generateSpell1CardSettings(false, "Scorpio", 8, 60 * 3, 60 * 2);
                generateSpell1CardSettings(true, "Sagittarius", 9, 60 * 2, 60 * 4);

            });

            GUIManager.register(HandcodeGUIIndex.book_spell1_card_settings6, () -> {

                generateBackground();
                generateSpell1CardSettings(false, "Capricorn", 10, 60 * 1, 60 * 3);
                generateSpell1CardSettings(true, "Aquarius", 11, 60 * 2, 60 * 3);

            });

            GUIManager.register(HandcodeGUIIndex.book_spell1_card_settings7, () -> {

                generateBackground();
                generateSpell1CardSettings(false, "Pisces", 12, 60 * 2, 60 * 3);
                generateSpell1CardSettings(true, "Ophiuchus", 13, 60 * 1, 60 * 1);

            });

        }

    }
    
    private static void generateBackground () {

        ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -25 + 0, 8 * -15 + 0);
        ScreenDrawing.ComponentOverlay.drawImageBasic(400, 240, "tanscomplexmagic:textures/screens/book/background.png");
        ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 1 + 0, 8 * 13 + 6);
        ScreenDrawing.ComponentOverlay.drawImageSplit(168, 7, true, 24, (int) ((ScreenDrawing.player_local.clientLevel.dayTime() % 24000) / 1000), "tanscomplexmagic:textures/screens/book/clock.png");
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
            ScreenDrawing.ComponentOverlay.drawTextBasic(0.5, page_left.toString());
            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 19 + 6, 8 * 12 + 0);
            ScreenDrawing.ComponentOverlay.drawTextBasic(0.5, page_right.toString());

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
            ScreenDrawing.ComponentOverlay.drawImageSplit(56, 7, true, 8, degree, "tanscomplexmagic:textures/screens/book/compass.png");

            destination_pos = Book.CustomCompass.getCustom(ScreenDrawing.player_local);
            degree = (int) OutsideUtils.Calculation.getDegreeDestinationX(ScreenDrawing.player_local.getYRot(), ScreenDrawing.player_local.getX(), ScreenDrawing.player_local.getZ(), destination_pos.x, destination_pos.z);
            degree = (int) Math.round(degree / 45.0);

            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 3 - 0, 8 * 13 + 6);
            ScreenDrawing.ComponentOverlay.drawImageSplit(56, 7, true, 8, degree, "tanscomplexmagic:textures/screens/book/compass_custom.png");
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
            String trigger_mode = NBTManager.Mob.getText(ScreenDrawing.player_local, "book", "text_display_trigger_mode");
            int text_type = 0;
            String text = "";

            if (type.isEmpty() == false) {

                if (type.equals("mana") == true) {

                    text_type = 1;
                    String time = "";

                    if (mana[0] == Mana.CAPACITY_MAX) {

                        time = "Full";

                    } else {

                        time = "Will be full in " + TimeUtils.convertSecondToReadable(TimeUtils.getRemain(NBTManager.Mob.getText(ScreenDrawing.player_local, "main", "timestamp_mana")));

                    }

                    text = "§eMana " + mana[0] + "/" + Mana.CAPACITY_MAX + " Charge " + mana[1] + "/60 - " + time;

                } else {

                    if (type.equals("information") == true) {

                        text_type = 2;

                    } else if (type.equals("trigger") == true) {

                        text_type = 3;

                        if (trigger_mode.equals("Mana Full") == true) {

                            if (mana[0] == Mana.CAPACITY_MAX) {

                                text = "Mana is full";

                            } else {

                                text = "Mana will be full in " + TimeUtils.convertSecondToReadable(TimeUtils.getRemain(NBTManager.Mob.getText(ScreenDrawing.player_local, "main", "timestamp_mana")));

                            }

                            text = "§c" + text;

                        }

                    }

                    if (text.isEmpty() == true) {

                        text = NBTManager.Mob.getText(ScreenDrawing.player_local, "book", "text_display_text");

                    }

                }

            }

            ScreenDrawing.ComponentOverlay.drawTextBasic(0.48, text);
            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -23 - 4, 8 * 13 + 6);
            ScreenDrawing.ComponentOverlay.drawImageSplit(28, 7, true, 4, text_type, "tanscomplexmagic:textures/screens/book/text_display_type.png");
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
                tag.putString("page_name", HandcodeGUIIndex.book_home.name());
                NetworkManager.runServer("gui", "book_page_flag", tag);

            });
            ScreenDrawing.Position.addZ(4);

            ScreenDrawing.ComponentWidget.ButtonImage.draw(24, 16, false, true, false, "tanscomplexmagic:textures/screens/book/page_flag_ally_list.png", () -> {

                CompoundTag tag = new CompoundTag();
                tag.putString("page_name", HandcodeGUIIndex.book_ally_list.name());
                NetworkManager.runServer("gui", "book_page_flag", tag);

            });

            ScreenDrawing.Position.addZ(4);

            ScreenDrawing.ComponentWidget.ButtonImage.draw(24, 16, false, true, false, "tanscomplexmagic:textures/screens/book/page_flag_basic_spells.png", () -> {

                CompoundTag tag = new CompoundTag();
                tag.putString("page_name", HandcodeGUIIndex.book_basic_spell_settings1.name());
                NetworkManager.runServer("gui", "book_page_flag", tag);

            });

            ScreenDrawing.Position.addZ(4);

            ScreenDrawing.ComponentWidget.ButtonImage.draw(24, 16, false, true, false, "tanscomplexmagic:textures/screens/book/page_flag_spell_control.png", () -> {

                CompoundTag tag = new CompoundTag();
                tag.putString("page_name", HandcodeGUIIndex.book_spell1_general_settings_and_card_settings1.name());
                NetworkManager.runServer("gui", "book_page_flag", tag);

            });

            // Custom
            {

                ScreenDrawing.Position.addZ(16);

                for (int number = 1; number <= 5; number++) {

                    ScreenDrawing.Position.setMark();
                    int number_final = number;

                    ScreenDrawing.ComponentWidget.ButtonImage.draw(24, 16, false, true, false, "tanscomplexmagic:textures/screens/book/page_flag_custom.png", () -> {

                        NetworkManager.runServer("gui", "book_page_flag_custom" + number_final, new CompoundTag());

                    });

                    ScreenDrawing.Position.setMarkX();
                    ScreenDrawing.Position.add(19, 2);
                    ScreenDrawing.ComponentWidget.ButtonImage.draw(8, 4, true, true, false, "tanscomplexmagic:textures/screens/book/page_flag_custom_set.png", () -> {

                        NetworkManager.runServer("gui", "book_page_flag_custom_set" + number_final, new CompoundTag());

                    });

                    ScreenDrawing.Position.returnMarkX();
                    ScreenDrawing.Position.addZ(2);

                }

            }

        }

        // Mana Bar
        {

            int[] mana = Mana.get(ScreenDrawing.player_local);
            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 24 + 3, 8 * 5 + 6);
            ScreenDrawing.ComponentOverlay.drawImageSplit(61, 60, true, 61, mana[1], "tanscomplexmagic:textures/screens/book/mana_bar_charge.png");
            ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 24 + 3, 8 * -14 + 4);
            ScreenDrawing.ComponentOverlay.drawImageSplit(151, 150, true, 151, mana[0], "tanscomplexmagic:textures/screens/book/mana_bar.png");

        }

    }

    private static void generateBasicSpellWiki (boolean is_page_right, String name, String image, String[] descriptions) {

        int posX = 0;

        if (is_page_right == true) {

            posX = 8 * 2 + 0;

        } else {

            posX = 8 * -22 + 0;

        }

        ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, posX, 8 * -12 + 0);
        ScreenDrawing.Position.setMark();
        ScreenDrawing.ComponentOverlay.drawImageBasic(16, 16, image);
        ScreenDrawing.Position.returnMark();
        ScreenDrawing.Position.add(24, 8);
        ScreenDrawing.ComponentOverlay.drawTextCenteredSideRight(1, name);
        ScreenDrawing.Position.returnMark();
        ScreenDrawing.Position.addZ(28);

        for (String scan : descriptions) {

            ScreenDrawing.ComponentOverlay.drawTextParagraph(160, scan);
            ScreenDrawing.Position.addZ(8);

        }

    }
    
    private static void generateSpell1CardWiki (int number, String caption, String drawing, String[] description_left, String[] description_right) {

        generateBackground();

        ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * -12 + 0);
        ScreenDrawing.ComponentOverlay.drawImageBasic(20, 36, "tanscomplexmagic:textures/screens/book/background_black.png");
        ScreenDrawing.Position.add(2, 2);
        ScreenDrawing.ComponentOverlay.drawImageBasic(32, 32, "tanscomplexmagic:textures/block/zodiac_card" + number + ".png");
        ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -18 + 0, 8 * -10 - 3);
        ScreenDrawing.ComponentOverlay.drawTextCenteredSideRight(1, Spell1.getNameFromNumber(number));
        ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -18 + 0, 8 * -9 - 1);
        ScreenDrawing.ComponentOverlay.drawTextCenteredSideRight(ScreenDrawing.NORMAL_FONT_SCALE, caption);

        ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * -22 + 0, 8 * -6 + 0);

        for (String scan : description_left) {

            ScreenDrawing.ComponentOverlay.drawTextParagraph(160, scan);
            ScreenDrawing.Position.addZ(8);

        }

        ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, 8 * 2 + 0, 8 * -12 + 0);

        for (String scan : description_right) {

            ScreenDrawing.ComponentOverlay.drawTextParagraph(160, scan);
            ScreenDrawing.Position.addZ(8);

        }

        if (drawing.isEmpty() == false) {

            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.drawImageBasic(160, 80, "tanscomplexmagic:textures/screens/book/" + drawing + ".png");

        }

    }

    private static void generateSpell1CardSettings (boolean is_page_right, String name, int number, int capacitor_per_mana_positive, int capacitor_per_mana_negative) {

        int posX = 0;

        if (is_page_right == true) {

            posX = 8 * 2 + 0;

        } else {

            posX = 8 * -22 + 0;

        }

        ScreenDrawing.Position.set(ScreenDrawing.Anchor.Type.CENTER, posX, 8 * -12 + 0);
        ScreenDrawing.ComponentOverlay.drawTextBasic(1, "Card Settings : " + name);
        ScreenDrawing.Position.addZ(8);
        ScreenDrawing.ComponentOverlay.drawTextBasic( ScreenDrawing.NORMAL_FONT_SCALE, "Number of Target Detected : " + (int) NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell1", "number_of_target_detected" + number));
        ScreenDrawing.Position.addZ(4);
        ScreenDrawing.ComponentOverlay.drawTextBasic(ScreenDrawing.NORMAL_FONT_SCALE, "Remaining Duration : " + TimeUtils.convertSecondToReadable((long) NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell1", "remaining_duration" + number)));
        ScreenDrawing.Position.addZ(8);
        ScreenDrawing.Position.setMarkZ();
        ScreenDrawing.ComponentWidget.Switch.drawText("spell1", "is_card_activate" + number, "Activate Card");
        ScreenDrawing.Position.addZ(2);
        ScreenDrawing.ComponentWidget.Switch.drawText("spell1", "is_card_activate_effect" + number, "Activate Effect");
        ScreenDrawing.Position.returnMarkZ();
        ScreenDrawing.Position.setMarkX();
        ScreenDrawing.Position.addX(80);
        ScreenDrawing.ComponentWidget.Switch.drawText("spell1", "is_card_negative" + number, "Flip Card");
        ScreenDrawing.Position.addZ(2);
        ScreenDrawing.ComponentWidget.Switch.drawText("spell1", "is_card_high_power_mode" + number, "High Power Mode");
        ScreenDrawing.Position.returnMarkX();

        // Targets
        {

            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentOverlay.drawTextBasic(ScreenDrawing.NORMAL_FONT_SCALE, "Targets");
            ScreenDrawing.Position.addZ(4);

            boolean is_libra_effect_sharing = number == 7 && NBTManager.Mob.getLogic(ScreenDrawing.player_local, "spell1", "is_card_negative7") == true;
            ScreenDrawing.ComponentWidget.Switch.drawTextLockable(true, is_libra_effect_sharing, "spell1", "is_card_target_user" + number, "User");
            ScreenDrawing.Position.addZ(2);
            ScreenDrawing.ComponentWidget.Switch.drawText("spell1", "is_card_target_ally_player" + number, "Ally Player");
            ScreenDrawing.Position.addZ(2);
            ScreenDrawing.ComponentWidget.Switch.drawText("spell1", "is_card_target_ally_non_player" + number, "Ally Non-Player");
            ScreenDrawing.Position.addZ(2);
            ScreenDrawing.ComponentWidget.Switch.drawText("spell1", "is_card_target_non_ally_player" + number, "Non-Ally Player");
            ScreenDrawing.Position.addZ(2);
            ScreenDrawing.ComponentWidget.Switch.drawText("spell1", "is_card_target_non_ally_non_player" + number, "Non-Ally Non-Player");
            ScreenDrawing.Position.addZ(2);
            ScreenDrawing.ComponentWidget.Switch.drawText("spell1", "is_card_target_mark" + number, "Mark");

        }

        // Capacitor
        {

            String empowered_positive = "";
            String empowered_negative = "";

            if (number == NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell1", "empowered_card")) {

                int level = (int) NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell1", "empowered_card_level");
                String text = "§7(+" + level + " Empower)";

                if (NBTManager.Mob.getLogic(ScreenDrawing.player_local, "spell1", "is_empowered_card_negative") == true) {

                    empowered_negative = text;

                } else {

                    empowered_positive = text;

                }

            }

            ScreenDrawing.Position.setZ(26);
            ScreenDrawing.ComponentWidget.Slider.drawTextWithSuffix(160, 0, NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell1", "card_capacitor_max_positive" + number), 1, "spell1", "card_capacitor_positive" + number, "Capacitor Positive", empowered_positive);
            ScreenDrawing.Position.addZ(2);
            ScreenDrawing.Position.setMark();
            int mana = Mana.get(ScreenDrawing.player_local)[0];

            ScreenDrawing.ComponentWidget.ButtonNormal.drawTextLockable(80, true, mana < 1, "+" + capacitor_per_mana_positive + " / 1 Mana", "+" + capacitor_per_mana_positive + " / 1 Mana", () -> {

                CompoundTag tag = new CompoundTag();
                tag.putInt("number", number);
                tag.putString("positive_negative", "positive");
                tag.putInt("capacitor_per_mana", capacitor_per_mana_positive);
                tag.putInt("mana", 1);
                NetworkManager.runServer("gui", "spell1_buy", tag);

            });

            ScreenDrawing.Position.returnMark();
            ScreenDrawing.Position.addX(80);

            ScreenDrawing.ComponentWidget.ButtonNormal.drawTextLockable(80, true, mana < 10, "+" + capacitor_per_mana_positive * 10 + " / 10 Mana", "+" + capacitor_per_mana_positive * 10 + " / 10 Mana", () -> {

                CompoundTag tag = new CompoundTag();
                tag.putInt("number", number);
                tag.putString("positive_negative", "positive");
                tag.putInt("capacitor_per_mana", capacitor_per_mana_positive);
                tag.putInt("mana", 10);
                NetworkManager.runServer("gui", "spell1_buy", tag);

            });

            ScreenDrawing.Position.returnMarkX();
            ScreenDrawing.Position.addZ(8);
            ScreenDrawing.ComponentWidget.Slider.drawTextWithSuffix(160, 0, NBTManager.Mob.getNumber(ScreenDrawing.player_local, "spell1", "card_capacitor_max_negative" + number), 1, "spell1", "card_capacitor_negative" + number, "Capacitor Negative", empowered_negative);
            ScreenDrawing.Position.addZ(2);
            ScreenDrawing.Position.setMark();

            ScreenDrawing.ComponentWidget.ButtonNormal.drawTextLockable(80, true, mana < 1, "+" + capacitor_per_mana_negative + " / 1 Mana", "+" + capacitor_per_mana_negative + " / 1 Mana", () -> {

                CompoundTag tag = new CompoundTag();
                tag.putInt("number", number);
                tag.putString("positive_negative", "negative");
                tag.putInt("capacitor_per_mana", capacitor_per_mana_positive);
                tag.putInt("mana", 1);
                NetworkManager.runServer("gui", "spell1_buy", tag);

            });

            ScreenDrawing.Position.returnMark();
            ScreenDrawing.Position.addX(80);

            ScreenDrawing.ComponentWidget.ButtonNormal.drawTextLockable(80, true, mana < 10, "+" + capacitor_per_mana_negative * 10 + " / 10 Mana", "+" + capacitor_per_mana_negative * 10 + " / 10 Mana", () -> {

                CompoundTag tag = new CompoundTag();
                tag.putInt("number", number);
                tag.putString("positive_negative", "negative");
                tag.putInt("capacitor_per_mana", capacitor_per_mana_positive);
                tag.putInt("mana", 10);
                NetworkManager.runServer("gui", "spell1_buy", tag);

            });

        }

    }

}
