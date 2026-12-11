package com.hz.main;

import androidx.core.view.InputDeviceCompat;
import androidx.core.view.PointerIconCompat;
import com.hz.actor.NPC;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.image.ImageSet;
import com.hz.map.GameMap;
import com.hz.sprite.GameSprite;
import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;
import java.util.Hashtable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class GameView {
    public static final int BACK_ICON_NUM = 6;
    public static int BAR_WIDTH = 6;
    public static final int BAR_WIDTH_2 = 4;
    public static final int CAN_ACCEPT = 2;
    public static final int CAN_SUBMIT = 0;
    public static final int IDX_ARENA = 4;
    public static final int IDX_ATTACH = 4;
    public static final int IDX_BAN = 1;
    public static final int IDX_BAR1 = 1;
    public static final int IDX_BAR2 = 2;
    public static final int IDX_BAR_UP = 0;
    public static final int IDX_BATTLEGROUND = 6;
    public static final int IDX_BOTTUN = 0;
    public static final int IDX_CBOTTON_GOBACK = 10;
    public static final int IDX_CBOTTON_SELECT_NO = 8;
    public static final int IDX_CBOTTON_SELECT_YES = 7;
    public static final int IDX_CITY = 10;
    public static final int IDX_CORNER_BIG = 4;
    public static final int IDX_CORNER_CIRCLE = 5;
    public static final int IDX_CORNER_FOLLOW = 6;
    public static final int IDX_CORNER_SMALL = 3;
    public static final int IDX_CORNER_SMALL2 = 9;
    public static final int IDX_COUNTRY = 5;
    public static final int IDX_CREATE_BG = 0;
    public static final int IDX_ENTER_BATTLEGROUND = 0;
    public static final int IDX_EXP = 2;
    public static final byte IDX_FORMATION_PIC = 6;
    public static final int IDX_FORTRESS_BLUE = 6;
    public static final int IDX_FORTRESS_GREEN = 7;
    public static final int IDX_FORTRESS_NEUTRAL = 4;
    public static final int IDX_FORTRESS_RED = 5;
    public static final byte IDX_GM_ICON = 0;
    public static final int IDX_HP = 0;
    public static final int IDX_INTEGRAL = 3;
    public static final int IDX_KILL_MONSTER = 7;
    public static final int IDX_LEFT_ARROW = 0;
    public static final int IDX_LEVEL = 0;
    public static final int IDX_LEVEL1 = 1;
    public static final int IDX_LEVEL2 = 2;
    public static final int IDX_LINE_ICON1 = 3;
    public static final int IDX_LINE_ICON2 = 4;
    public static final int IDX_LUCK = 11;
    public static final int IDX_MONEY1 = 0;
    public static final int IDX_MONEY2 = 1;
    public static final int IDX_MONEY3 = 2;
    public static final int IDX_MONSTER = 8;
    public static final int IDX_MP = 1;
    public static final int IDX_NEEDS = 7;
    public static final int IDX_PERSON_BACK = 0;
    public static final int IDX_PET = 2;
    public static final byte IDX_PHOTO_ICON = 6;
    public static final int IDX_POTENTIAL = 9;
    public static final int IDX_PROTECT = 2;
    public static final byte IDX_RANK1_ICON = 0;
    public static final byte IDX_RANK2_ICON = 1;
    public static final byte IDX_RANK3_ICON = 2;
    public static final int IDX_RIGHT_ARROW = 1;
    public static final int IDX_RIGHT_ARROW_SMALL = 3;
    public static final int IDX_RIGHT_ARROW_THREE = 2;
    public static final int IDX_SKYARENA = 5;
    public static final int IDX_STATUS_FIGHT = 3;
    public static final int IDX_STRONGHOLD_BLUE = 12;
    public static final int IDX_STRONGHOLD_GREEN = 13;
    public static final int IDX_STRONGHOLD_NEUTRAL = 15;
    public static final int IDX_STRONGHOLD_RED = 11;
    public static final int IDX_TAB_SELECT = 1;
    public static final int IDX_TAB_UN_SELECT = 2;
    public static final int IDX_TASK = 3;
    public static final byte IDX_TEACHER_ICON = 1;
    public static final int IDX_TOWER_BLUE = 9;
    public static final int IDX_TOWER_GREEN = 10;
    public static final int IDX_TOWER_NEUTRAL = 14;
    public static final int IDX_TOWER_RED = 8;
    public static final int IDX_UP_FINISH = 0;
    public static final int IDX_UP_LV = 1;
    public static final int IDX_VIP = 6;
    public static final int IMAGE_GEN = 0;
    public static final int IMAGE_SET_STAR_HALF_WIDTH = 16;
    public static final int IMAGE_STAR = 1;
    public static final short IMG_ARMYBUILD_ICON = 712;
    public static final short IMG_CHARGE_ACTIVITY_ICON = 754;
    public static final short IMG_DAILY_TASKS_VIEW_ICON = 767;
    public static final short IMG_DISCOUNT_NUMBER = 1023;
    public static final short IMG_ID_CREATE_PLAYER = 300;
    public static final short IMG_MONEY_NUMNER = 1019;
    public static final short IMG_NEWCREATPLAYER = 518;
    public static final short IMG_NEWCREATPLAYER1 = 519;
    public static final short IMG_NEWCREATPLAYER2 = 520;
    public static final short IMG_NEWCREATPLAYER3 = 521;
    public static final short IMG_NEWCREATPLAYER4 = 522;
    public static final short IMG_NEWCREATPLAYER5 = 523;
    public static final short IMG_NEWCREATPLAYER6 = 524;
    public static final short IMG_NEWCREATPLAYER7 = 525;
    public static final short IMG_PAYBACKGROUND_ICON = 717;
    public static final short IMG_PAY_TYPE_ICON = 715;
    public static final short IMG_RMB_NUMNER = 1022;
    public static final short IMG_SET_ARENA = 16;
    public static final short IMG_SET_ATTR_1 = 100;
    public static final short IMG_SET_ATTR_2 = 101;
    public static final short IMG_SET_BAR = 103;
    public static final short IMG_SET_BATTLEGROUND = 314;
    public static final short IMG_SET_COMBAT_NUMBER = 238;
    public static final short IMG_SET_CREATE_BG = 105;
    public static final short IMG_SET_FACE = 99;
    public static final short IMG_SET_FORMATION = 312;
    public static final short IMG_SET_FORMATION2 = 313;
    public static final short IMG_SET_FUNCTION_ICON = 8;
    public static final short IMG_SET_GM = 26;
    public static final short IMG_SET_HOT_KEY_NUMBER = 1003;
    public static final short IMG_SET_HP_WORD = 104;
    public static final short IMG_SET_ICON = 1;
    public static final short IMG_SET_MAP = 4;
    public static final short IMG_SET_MONEY = 2;
    public static final short IMG_SET_NEW_NUMBER = 516;
    public static final short IMG_SET_NEW_NUMBER2 = 711;
    public static final short IMG_SET_NUMBER = 1002;
    public static final short IMG_SET_NUMBER_BATTLE_ADD = 2001;
    public static final short IMG_SET_NUMBER_BATTLE_CRITICAL = 2003;
    public static final short IMG_SET_NUMBER_BATTLE_DMG = 2000;
    public static final short IMG_SET_NUMBER_BATTLE_MP = 2002;
    public static final short IMG_SET_NUMBER_BATTLE_TIME = 1015;
    public static final short IMG_SET_NUMBER_BATTLE_TIME2 = 1016;
    public static final short IMG_SET_NUMBER_COUNTRYWAR_ATTACK = 1020;
    public static final short IMG_SET_NUMBER_COUNTRYWAR_DEFENSE = 1021;
    public static final short IMG_SET_PERSON_BACK = 102;
    public static final short IMG_SET_QQ_DIAMOND = 27;
    public static final short IMG_SET_QQ_SUPER = 29;
    public static final short IMG_SET_RANK = 721;
    public static final short IMG_SET_SIGN = 3;
    public static final short IMG_SET_SIGN_LARGE = 11;
    public static final short IMG_SET_STAR = 28;
    public static final short IMG_SET_TEAM_BOSS = 15;
    public static final short IMG_SET_VIP = 25;
    public static final short IMG_SET_VIP_LEVEL = 31;
    public static final short IMG_SET_WAR_ICON = 12;
    public static final short IMG_TALENT_LEVEL_NUMBER = 1025;
    public static final short IMG_UI_BACKGROUND = 210;
    public static final short IMG_UI_CRAFTSMAN = 528;
    public static final short IMG_UI_GAMEUPGRADE = 111;
    public static final short IMG_UI_LEVEL = 216;
    public static final short IMG_UI_LOGIN_LOTTERY = 310;
    public static final short IMG_VIP_NUMBER = 1024;
    public static final short IMG_WATERPIPEGAME1 = 316;
    public static final short IMG_WATERPIPEGAME2 = 317;
    public static final int MAP_CAN_ACCEPT = 1;
    public static final int MAP_CAN_SUBMIT = 0;
    public static final int MAP_DIR = 2;
    public static final int MAP_JUMP = 4;
    public static final int MAP_MONSTER = 3;
    public static final int MAP_NOT_CAN_SUB = 5;
    public static final int MAP_NPC = 7;
    public static final int MAP_RADAR = 6;
    public static final int NOT_CAN_ACCEPT = 3;
    public static final int NOT_CAN_SUBMIT = 1;
    private static final int POINTER_NPC_COUNTER = 5;
    public static ImageSet achieveNewNumSet = null;
    public static ImageSet achieveNewNumSet2 = null;
    static Image ageTip = null;
    private static Hashtable alphaImageMap = null;
    public static ImageSet armybuildIcon = null;
    public static Image[] backIcons = null;
    public static ImageSet barSet = null;
    public static ImageSet battleGround = null;
    public static Image blockImg = null;
    public static int bottomImgHeight = 0;
    public static Image bottomViewImg = null;
    public static ImageSet chargeActivityImageSet = null;
    public static ImageSet craftsman = null;
    public static ImageSet dailytasksImageSet = null;
    public static Image defaultNpcImg = null;
    public static ImageSet discountIconImageSet = null;
    public static ImageSet faceImage = null;
    public static Image fightImg = null;
    private static Hashtable fillImageMap = null;
    public static boolean forcePaintWorld = true;
    public static ImageSet formation = null;
    public static ImageSet formation2 = null;
    public static ImageSet gameUpGradeSet = null;
    public static ImageSet gmSet = null;
    public static ImageSet hotKeyNumSet = null;
    public static ImageSet iconSet = null;
    private static Hashtable imageSetMap = null;
    public static final boolean isHScreen = false;
    public static int leftImgWidth;
    public static ImageSet levelSet;
    public static ImageSet loginLottery;
    public static GameSprite lvUPSprite;
    static Image mainMenuBack;
    static Image mainTip;
    static Image mainTipEnter;
    static Image mainTipMenuBack;
    public static ImageSet mapSet;
    public static Image missImg;
    public static ImageSet moneySet;
    static GameSprite myPlayerPosSprite;
    public static ImageSet newCreatPlayer;
    public static ImageSet newCreatPlayer1;
    public static ImageSet newCreatPlayer2;
    public static ImageSet newCreatPlayer3;
    public static ImageSet newCreatPlayer4;
    public static ImageSet newCreatPlayer5;
    public static ImageSet newCreatPlayer6;
    public static ImageSet newCreatPlayer7;
    public static Image offsetImg;
    public static ImageSet payBackgroundImageSet;
    public static ImageSet payMoneyImageSet;
    public static ImageSet payRMBMoneyImageSet;
    public static ImageSet payTypeIconImageSet;
    public static int pointerNpcCounter;
    public static int pointerNpcHeight;
    public static int pointerNpcStartX;
    public static int pointerNpcStartY;
    public static int pointerNpcWidth;
    public static GameSprite pointerSprite;
    public static ImageSet qqsuper;
    public static ImageSet rankSet;
    public static int rightImgWidth;
    public static ImageSet signSet;
    public static ImageSet signSetBig;
    public static ImageSet smallNumSet;
    public static Image stallImg;
    public static ImageSet starSet;
    static GameSprite superQQSprite;
    public static ImageSet talentlevelImageSet;
    public static int topImgHeight;
    public static Image topViewImg;
    public static ImageSet uiBackgroundSet;
    public static int uiMaxHeight;
    public static int uiMaxWidth;
    public static ImageSet vipLevelSet;
    public static ImageSet vipNumIconImageSet;
    public static ImageSet vipSet;
    public static ImageSet waterPipeGame1;
    public static ImageSet waterPipeGame2;
    static GameSprite[] vipSprite = new GameSprite[6];
    private static final int[] barColorTable2 = {512, 512};
    private static final int[] barColorTable = {1445133, 4143666};
    public static boolean isLoading = false;

    public static void drawVipSprite(Graphics graphics, int i, int i2, int i3) {
        for (int i4 = 0; i4 < 6; i4++) {
            GameSprite gameSprite = vipSprite[i4];
            if (gameSprite != null && i3 == i4) {
                gameSprite.draw(graphics, i, i2);
            }
        }
    }

    public static void drawSuperQQSprite(Graphics graphics, int i, int i2) {
        GameSprite gameSprite = superQQSprite;
        if (gameSprite == null) {
            return;
        }
        gameSprite.draw(graphics, i, i2);
    }

    public static void setLevelUPEffect() {
        GameSprite gameSpriteCreateSprite = GameSprite.createSprite(GameSprite.SPRITE_LEVUP_UP);
        lvUPSprite = gameSpriteCreateSprite;
        if (gameSpriteCreateSprite == null) {
            return;
        }
        gameSpriteCreateSprite.setMotionAlive(true);
        lvUPSprite.setMotionTurnOff(true);
        lvUPSprite.setCurAnimationLoopTime(1);
    }

    public static void setPointer(int i, int i2, int i3) {
        if (pointerSprite == null) {
            return;
        }
        clearNPCPointer();
        pointerSprite.setSpritePosition(i - GameMap.offsetLeftX, i2 - GameMap.offsetTopY);
        pointerSprite.setMotionAlive(true);
        pointerSprite.setMotionTurnOff(true);
        pointerSprite.setCurAnimation(i3, 1);
    }

    public static void clearNPCPointer() {
        pointerNpcCounter = 0;
    }

    public static void setPointerNPC(int i, int i2, int i3, int i4) {
        clearPointer();
        pointerNpcStartX = i;
        pointerNpcStartY = i2;
        pointerNpcWidth = i3;
        pointerNpcHeight = i4;
        pointerNpcCounter = 5;
    }

    public static void clearPointer() {
        clearNPCPointer();
        GameSprite gameSprite = pointerSprite;
        if (gameSprite == null) {
            return;
        }
        gameSprite.setMotionAlive(false);
    }

    public static void drawPointer(Graphics graphics) {
        int i = GameMap.offsetLeftX;
        int i2 = GameMap.offsetTopY;
        GameSprite gameSprite = pointerSprite;
        if (gameSprite == null) {
            return;
        }
        gameSprite.action();
        pointerSprite.draw(graphics, i, i2);
    }

    public static void drawPointerNPC(Graphics graphics) {
        int i = pointerNpcCounter;
        if (i > 0) {
            pointerNpcCounter = i - 1;
            int i2 = GameMap.offsetLeftX;
            int i3 = GameMap.offsetTopY;
            if ((GameCanvas.gCounter & 1) == 0) {
                graphics.setColor(16711680);
                graphics.drawRect(pointerNpcStartX + i2, pointerNpcStartY + i3, pointerNpcWidth, pointerNpcHeight);
            }
        }
    }

    public static void clearPlayerCardImageSet() {
        if (imageSetMap != null) {
            for (int i = 30; i <= 35; i++) {
                imageSetMap.remove(new Integer(i));
            }
        }
    }

    public static void clearImageSetMap() {
        Hashtable hashtable = imageSetMap;
        if (hashtable != null) {
            hashtable.clear();
        }
    }

    public static ImageSet getImageSet(int i) throws Throwable {
        if (i < 0) {
            return null;
        }
        if (i == 25) {
            return vipSet;
        }
        if (i == 26) {
            return gmSet;
        }
        if (i == 28) {
            return starSet;
        }
        if (i == 29) {
            return qqsuper;
        }
        if (i == 316) {
            return waterPipeGame1;
        }
        if (i == 317) {
            return waterPipeGame2;
        }
        if (i == 711) {
            return achieveNewNumSet2;
        }
        if (i != 712) {
            switch (i) {
                case 2:
                    return moneySet;
                case 8:
                    return iconSet;
                case 31:
                    return vipLevelSet;
                case 103:
                    return barSet;
                case 111:
                    return gameUpGradeSet;
                case 210:
                    return uiBackgroundSet;
                case 216:
                    return levelSet;
                case UIDefine.TYPE_VIP_UPGRADE /* 310 */:
                    return loginLottery;
                case UIHandler.EVENT_LOGIN_UI /* 516 */:
                    return achieveNewNumSet;
                case 528:
                    return craftsman;
                case 715:
                    return payTypeIconImageSet;
                case 717:
                    return payBackgroundImageSet;
                case 721:
                    return rankSet;
                case 754:
                    return chargeActivityImageSet;
                case 767:
                    return dailytasksImageSet;
                case 1002:
                    return smallNumSet;
                case PointerIconCompat.TYPE_ZOOM_OUT /* 1019 */:
                    return payMoneyImageSet;
                default:
                    switch (i) {
                        case UIDefine.TYPE_NOTICE /* 312 */:
                            return formation;
                        case UIDefine.TYPE_TALENT /* 313 */:
                            return formation2;
                        case UIDefine.TYPE_DAILY /* 314 */:
                            return battleGround;
                        default:
                            switch (i) {
                                case 518:
                                    return newCreatPlayer;
                                case 519:
                                    return newCreatPlayer1;
                                case 520:
                                    return newCreatPlayer2;
                                case 521:
                                    return newCreatPlayer3;
                                case 522:
                                    return newCreatPlayer4;
                                case 523:
                                    return newCreatPlayer5;
                                case 524:
                                    return newCreatPlayer6;
                                case 525:
                                    return newCreatPlayer7;
                                default:
                                    switch (i) {
                                        case 1022:
                                            return payRMBMoneyImageSet;
                                        case 1023:
                                            return discountIconImageSet;
                                        case 1024:
                                            return vipNumIconImageSet;
                                        case InputDeviceCompat.SOURCE_GAMEPAD /* 1025 */:
                                            return talentlevelImageSet;
                                        default:
                                            if (imageSetMap == null) {
                                                imageSetMap = new Hashtable();
                                            }
                                            Integer num = new Integer(i);
                                            Object obj = imageSetMap.get(num);
                                            if (obj != null) {
                                                return (ImageSet) obj;
                                            }
                                            ImageSet imageSetCreateImageSet = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) i);
                                            if (imageSetCreateImageSet == null) {
                                                return imageSetCreateImageSet;
                                            }
                                            imageSetMap.put(num, imageSetCreateImageSet);
                                            return imageSetCreateImageSet;
                                    }
                            }
                    }
            }
        }
        return armybuildIcon;
    }

    public static void initImage() {
        try {
            iconSet = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 8);
            if (GameWorld.isQQVip) {
                vipSet = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 27);
            } else {
                vipSet = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 25);
            }
            vipLevelSet = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 31);
            qqsuper = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 29);
            gmSet = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 26);
            rankSet = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_SET_RANK);
            faceImage = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 99);
            barSet = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 103);
            moneySet = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 2);
            signSet = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 3);
            signSetBig = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 11);
            mapSet = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 4);
            smallNumSet = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_SET_NUMBER);
            achieveNewNumSet = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_SET_NEW_NUMBER);
            achieveNewNumSet2 = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_SET_NEW_NUMBER2);
            uiBackgroundSet = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_UI_BACKGROUND);
            starSet = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 28);
            levelSet = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_UI_LEVEL);
            craftsman = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_UI_CRAFTSMAN);
            gameUpGradeSet = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 111);
            loginLottery = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_UI_LOGIN_LOTTERY);
            formation = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_SET_FORMATION);
            formation2 = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_SET_FORMATION2);
            battleGround = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_SET_BATTLEGROUND);
            waterPipeGame1 = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_WATERPIPEGAME1);
            waterPipeGame2 = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_WATERPIPEGAME2);
            newCreatPlayer = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_NEWCREATPLAYER);
            newCreatPlayer1 = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_NEWCREATPLAYER1);
            newCreatPlayer2 = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_NEWCREATPLAYER2);
            newCreatPlayer3 = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_NEWCREATPLAYER3);
            newCreatPlayer4 = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_NEWCREATPLAYER4);
            newCreatPlayer5 = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_NEWCREATPLAYER5);
            newCreatPlayer6 = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_NEWCREATPLAYER6);
            newCreatPlayer7 = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_NEWCREATPLAYER7);
            armybuildIcon = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_ARMYBUILD_ICON);
            payBackgroundImageSet = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_PAYBACKGROUND_ICON);
            payMoneyImageSet = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_MONEY_NUMNER);
            payRMBMoneyImageSet = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_RMB_NUMNER);
            payTypeIconImageSet = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_PAY_TYPE_ICON);
            vipNumIconImageSet = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 1024);
            discountIconImageSet = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_DISCOUNT_NUMBER);
            chargeActivityImageSet = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_CHARGE_ACTIVITY_ICON);
            talentlevelImageSet = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_TALENT_LEVEL_NUMBER);
            dailytasksImageSet = ImageSet.createImageSet(Utilities.PATH_COMMON, IMG_DAILY_TASKS_VIEW_ICON);
            ImageSet imageSet = barSet;
            if (imageSet != null) {
                BAR_WIDTH = imageSet.getFrameWidth(1);
            }
            backIcons = new Image[6];
            int i = 0;
            while (true) {
                Image[] imageArr = backIcons;
                if (i >= imageArr.length) {
                    break;
                }
                imageArr[i] = Utilities.readPNGFile("/common/ic" + i + Utilities.NAME_SUFFIX_PNG);
                i++;
            }
            fightImg = Utilities.readPNGFile("/common/f.png");
            stallImg = Utilities.readPNGFile("/common/9.png");
            defaultNpcImg = Utilities.readPNGFile("/common/p.png");
            blockImg = Utilities.readPNGFile("/common/block.png");
            missImg = Utilities.readPNGFile("/common/miss.png");
            offsetImg = Utilities.readPNGFile("/common/offset.png");
            topViewImg = Utilities.readPNGFile("/common/v0.png");
            bottomViewImg = Utilities.readPNGFile("/common/v1.png");
            Image image = topViewImg;
            if (image != null) {
                topImgHeight = image.getHeight();
            }
            Image image2 = bottomViewImg;
            if (image2 != null) {
                bottomImgHeight = image2.getHeight();
            }
            GameSprite gameSpriteCreateSprite = GameSprite.createSprite(GameSprite.SPRITE_POINTER_EFFECT);
            pointerSprite = gameSpriteCreateSprite;
            if (gameSpriteCreateSprite != null) {
                gameSpriteCreateSprite.setMotionAlive(false);
            }
            myPlayerPosSprite = GameSprite.createSprite(GameSprite.SPRITE_MYPLAYER_POS);
            int[] iArr = {GameSprite.SPRITE_VIP_VIP1_4, GameSprite.SPRITE_VIP_VIP5, GameSprite.SPRITE_VIP_VIP6, GameSprite.SPRITE_VIP_VIP7, GameSprite.SPRITE_VIP_VIP8, GameSprite.SPRITE_VIP_VIP9};
            for (int i2 = 0; i2 < 6; i2++) {
                vipSprite[i2] = GameSprite.createSprite(iArr[i2]);
            }
            if (GameWorld.isQQVip) {
                superQQSprite = GameSprite.createSprite(GameSprite.SPRITE_SUPER_QQ);
            }
        } catch (Exception unused) {
        }
    }

    public static Image getBackIcon(int i) {
        Image[] imageArr = backIcons;
        if (imageArr != null && i >= 0 && i < imageArr.length) {
            return imageArr[i];
        }
        return null;
    }

    public static void drawArcRect(Graphics graphics, int i, int i2, int i3, int i4) {
        if (i4 <= 3) {
            graphics.drawRect(i, i2, i3, i4);
        } else {
            graphics.drawRect(i + 1, i2 + 1, i3 - 2, i4 - 2);
            graphics.drawRect(i, i2 + 2, i3, i4 - 4);
        }
    }

    public static void fillArcRect(Graphics graphics, int i, int i2, int i3, int i4) {
        if (i4 <= 4 || i4 <= 4) {
            graphics.fillRect(i, i2, i3, i4);
            return;
        }
        graphics.fillRect(i + 2, i2, i3 - 4, i4);
        graphics.fillRect(i + 1, i2 + 1, i3 - 2, i4 - 2);
        graphics.fillRect(i, i2 + 2, i3, i4 - 4);
    }

    public static void fillArcRect2(Graphics graphics, int i, int i2, int i3, int i4) {
        if (i4 <= 2 || i4 <= 2) {
            graphics.fillRect(i, i2, i3, i4);
        } else {
            graphics.fillRect(i, i2 + 1, i3, i4 - 2);
            graphics.fillRect(i + 1, i2, i3 - 2, i4);
        }
    }

    public static void drawFrameBox(Graphics graphics, int i, int i2, int i3, int i4, int[] iArr, int[] iArr2, int[] iArr3, ImageSet imageSet, int i5, int i6) {
        int length;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z;
        int i11;
        int i12;
        int i13;
        if (iArr != null && (length = iArr.length) > 0) {
            int i14 = i;
            int i15 = i2;
            int i16 = i3;
            int i17 = i4;
            int i18 = 1;
            while (true) {
                if (i18 >= length) {
                    i7 = i14;
                    i8 = i15;
                    i9 = i16;
                    i10 = i17;
                    z = false;
                    break;
                }
                int i19 = iArr[i18];
                if (i19 < 0) {
                    i7 = i14 + 2;
                    i8 = i15 + 2;
                    i9 = i16 - 4;
                    i10 = i17 - 4;
                    z = true;
                    break;
                }
                graphics.setColor(i19);
                graphics.fillRect(i14, i15, i16, i17);
                i14++;
                i15++;
                i16 -= 2;
                i17 -= 2;
                i18++;
            }
            int i20 = iArr[0];
            if (i20 != -1) {
                fillAlphaRect(graphics, i20, i7, i8, i9, i10);
                drawShadeBox(graphics, i7, i8, i9, i10, iArr2);
            }
            int iDrawFragmentBox = drawFragmentBox(graphics, i7, i8, i9, i10, i, i2, iArr3, 0, true);
            if (imageSet != null) {
                drawBoxCorner(graphics, i7, i8, i9, i10, imageSet, i5, i6);
            }
            if (z && iArr.length >= 5) {
                int i21 = -iArr[1];
                int i22 = iArr[2];
                int i23 = iArr[3];
                int i24 = iArr[4];
                if (iArr.length >= 8) {
                    i11 = iArr[5];
                    i12 = iArr[6];
                    i13 = iArr[7];
                } else {
                    i11 = i22;
                    i12 = i23;
                    i13 = i24;
                }
                drawImageBox(graphics, i, i2, i3, i4, i21, i22, i23, i24, i11, i12, i13);
            }
            drawFragmentBox(graphics, i7, i8, i9, i10, i, i2, iArr3, iDrawFragmentBox, false);
        }
    }

    private static final int drawFragmentBox(Graphics graphics, int i, int i2, int i3, int i4, int i5, int i6, int[] iArr, int i7, boolean z) throws Throwable {
        if (iArr == null) {
            return 0;
        }
        try {
            int length = iArr.length;
            int i8 = i7;
            while (i8 < length) {
                int i9 = iArr[i8];
                int i10 = iArr[i8 + 1];
                int i11 = iArr[i8 + 2];
                int i12 = iArr[i8 + 3];
                int i13 = i8 + 5;
                int i14 = iArr[i8 + 4];
                i8 += 6;
                int i15 = iArr[i13];
                if (z) {
                    if (i15 >= 0) {
                        return 0;
                    }
                    drawBackGround(graphics, i, i2, i3, i4, i9, i10);
                    return i8;
                }
                if (i15 < 0) {
                    drawBackGround(graphics, i, i2, i3, i4, i9, i10);
                } else {
                    ImageSet imageSet = getImageSet(i9);
                    if (imageSet != null) {
                        imageSet.drawFrame(graphics, i10, i5 + i11, i6 + i12, i14, i15);
                    }
                }
            }
            return length;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static void drawImageBox(Graphics graphics, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) throws Throwable {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        ImageSet imageSet = getImageSet(i5);
        if (imageSet == null) {
            return;
        }
        int i21 = i + i3;
        int i22 = i2 + i4;
        int i23 = i2 + (i4 >> 1);
        int clipX = graphics.getClipX();
        int clipY = graphics.getClipY();
        int clipWidth = graphics.getClipWidth();
        int clipHeight = graphics.getClipHeight();
        int frameWidth = imageSet.getFrameWidth(i8);
        if (frameWidth > 0) {
            graphics.clipRect(i + 8, i2, i3 - 16, i4);
            int i24 = i;
            while (i24 < i21) {
                int i25 = i24;
                imageSet.drawFrame(graphics, i8, i25, i2, 0, 20);
                imageSet.drawFrame(graphics, i11, i25, i22, 2, 36);
                i24 = i25 + frameWidth;
                clipY = clipY;
                clipX = clipX;
                i23 = i23;
                clipHeight = clipHeight;
                clipWidth = clipWidth;
                i21 = i21;
            }
            i12 = i21;
            i13 = i23;
            i14 = clipY;
            i15 = clipX;
            i16 = clipHeight;
            i17 = clipWidth;
            graphics.setClip(i15, i14, i17, i16);
        } else {
            i12 = i21;
            i13 = i23;
            i14 = clipY;
            i15 = clipX;
            i16 = clipHeight;
            i17 = clipWidth;
        }
        int i26 = i7;
        int frameHeight = imageSet.getFrameHeight(i26);
        if (frameHeight > 0) {
            graphics.clipRect(i, i2 + 8, i3, i4 - 16);
            int i27 = i26;
            int i28 = i2;
            while (i28 < i22) {
                int i29 = i13;
                if (i26 != i27 || i28 < i29) {
                    i18 = i26;
                    i19 = i27;
                    i20 = i28;
                } else {
                    i18 = i10;
                    i19 = -1;
                    i20 = i29;
                }
                int i30 = i18;
                int i31 = i20;
                imageSet.drawFrame(graphics, i30, i, i31, 0, 20);
                imageSet.drawFrame(graphics, i30, i12, i31, 1, 24);
                i28 = i20 + frameHeight;
                i16 = i16;
                i17 = i17;
                i26 = i18;
                i27 = i19;
                i13 = i29;
            }
            graphics.setClip(i15, i14, i17, i16);
        }
        drawBoxCorner(graphics, i, i2, i3, i4, imageSet, i6, i9);
    }

    public static void drawBackGround(Graphics graphics, int i, int i2, int i3, int i4, int i5, int i6) {
        ImageSet imageSet;
        if (i3 <= 0 || i4 <= 0 || (imageSet = getImageSet(i5)) == null) {
            return;
        }
        if (fillImageMap == null) {
            fillImageMap = new Hashtable();
        }
        Integer num = new Integer(Tool.setKeyXY(i5, i6));
        Image imageCreateImage = (Image) fillImageMap.get(num);
        if (imageCreateImage == null || i3 > imageCreateImage.getWidth() || i4 > imageCreateImage.getHeight()) {
            System.gc();
            imageCreateImage = Image.createImage(i3, i4);
            fillImageMap.put(num, imageCreateImage);
            drawBackGround(imageCreateImage.getGraphics(), 0, 0, i3, i4, imageSet, i6);
        }
        graphics.drawImage(imageCreateImage, i, i2, 0);
    }

    private static final void drawBackGround(Graphics graphics, int i, int i2, int i3, int i4, ImageSet imageSet, int i5) {
        if (imageSet == null) {
            return;
        }
        int i6 = i + i3;
        int i7 = i2 + i4;
        int frameWidth = imageSet.getFrameWidth(i5);
        int frameHeight = imageSet.getFrameHeight(i5);
        if (frameWidth <= 0 || frameHeight <= 0) {
            return;
        }
        int clipX = graphics.getClipX();
        int clipY = graphics.getClipY();
        int clipWidth = graphics.getClipWidth();
        int clipHeight = graphics.getClipHeight();
        graphics.clipRect(i, i2, i3, i4);
        while (true) {
            int i8 = i;
            do {
                if (i2 < i7) {
                    imageSet.drawTopLeftFrame(graphics, i5, i8, i2);
                    i8 += frameWidth;
                } else {
                    graphics.setClip(clipX, clipY, clipWidth, clipHeight);
                    return;
                }
            } while (i8 < i6);
            i2 += frameHeight;
        }
    }

    public static final void drawBoxCorner(Graphics graphics, int i, int i2, int i3, int i4, ImageSet imageSet, int i5, int i6) {
        int i7 = i3 + i;
        int i8 = i4 + i2;
        if (i5 >= 0) {
            imageSet.drawFrame(graphics, i5, i, i2, 0, 20);
            imageSet.drawFrame(graphics, i5, i7, i2, 1, 24);
        }
        if (i6 >= 0) {
            imageSet.drawFrame(graphics, i6, i, i8, 2, 36);
            imageSet.drawFrame(graphics, i6, i7, i8, 4, 40);
        }
    }

    public static void drawBoxLines(Graphics graphics, int[] iArr, int i, int i2, int i3, int i4, boolean z, boolean z2) {
        if (iArr == null) {
            return;
        }
        if (z) {
            i2 = (i2 + i4) - 1;
        }
        int length = iArr.length / 2;
        if (z) {
            i2 -= length - 1;
        }
        int i5 = z2 ? length : 0;
        int i6 = length + i5;
        while (i5 < i6) {
            graphics.setColor(iArr[i5]);
            graphics.drawLine(i, i2, i + i3, i2);
            i2++;
            i5++;
        }
    }

    public static void fillAlphaRect(Graphics graphics, int i, int i2, int i3, int i4, int i5) {
        graphics.setColor(i);
        graphics.fillRect(i2, i3, i4, i5);
    }

    public static void clearAlphaImageMap() {
        Hashtable hashtable = alphaImageMap;
        if (hashtable != null) {
            hashtable.clear();
            alphaImageMap = null;
        }
    }

    public static void clearFillImageMap() {
        Hashtable hashtable = fillImageMap;
        if (hashtable != null) {
            hashtable.clear();
            fillImageMap = null;
        }
    }

    public static void clearAllImage() {
        clearAlphaImageMap();
        clearFillImageMap();
        System.gc();
    }

    public static int drawImageNumber(Graphics graphics, ImageSet imageSet, int i, String str, int i2, int i3, int i4, int i5) {
        if (imageSet == null) {
            return 0;
        }
        int frameWidth = imageSet.getFrameWidth(i);
        int frameHeight = imageSet.getFrameHeight(i);
        int length = str.length();
        int i6 = frameWidth * length;
        if ((i5 & 8) != 0) {
            i2 -= i6;
        } else if ((i5 & 1) != 0) {
            i6 >>= 1;
            i2 -= i6;
        }
        if ((i5 & 32) != 0) {
            i3 -= frameHeight;
        } else if ((i5 & 2) != 0) {
            i3 -= frameHeight >> 1;
        }
        int i7 = i2;
        for (int i8 = 0; i8 < length; i8++) {
            int iCharAt = str.charAt(i8);
            if (iCharAt >= 48 && iCharAt <= 57) {
                iCharAt -= 48;
            } else if (iCharAt == 47) {
                iCharAt = 10;
            } else if (iCharAt == 43) {
                iCharAt = 11;
            } else if (iCharAt == 45) {
                iCharAt = 12;
            }
            imageSet.drawTopLeftFrame(graphics, iCharAt + i, i7, i3);
            i7 += frameWidth + i4;
        }
        return i7 - i2;
    }

    public static void drawScrollBar2(Graphics graphics, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int i8;
        if (i6 > 0 && (i8 = i6 + i7) > 0) {
            int i9 = (i7 * i4) / i8;
            int i10 = (i5 * i4) / i8;
            if (i5 == i6) {
                i10 = i4 - i9;
            }
            drawFrameBox(graphics, i, i2, i3, i4, barColorTable2, null, null, null, 0, 0);
            graphics.setColor(10980950);
            graphics.fillRect(i, i2 + i10, i3 - 1, i9);
        }
    }

    public static void drawScrollBar(Graphics graphics, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int i8;
        ImageSet imageSet = barSet;
        if (imageSet == null) {
            return;
        }
        int frameWidth = imageSet.getFrameWidth(0);
        int frameHeight = barSet.getFrameHeight(0);
        int frameHeight2 = barSet.getFrameHeight(1);
        int frameHeight3 = barSet.getFrameHeight(2);
        int i9 = i4 - (frameHeight * 2);
        int i10 = i2 + frameHeight;
        if (i6 > 0 && (i8 = i6 + i7) > 0) {
            int i11 = (i7 * i9) / i8;
            int i12 = (i5 * i9) / i8;
            if (i5 == i6) {
                i12 = i9 - i11;
            }
            int i13 = i12;
            int[] iArr = barColorTable;
            iArr[0] = 5329761;
            iArr[1] = 12490818;
            drawFrameBox(graphics, i + 5, i10, frameWidth - 10, i9, iArr, null, null, null, 0, 0);
            int i14 = i11 / frameHeight3;
            if (i11 % frameHeight3 != 0) {
                i14++;
            }
            int i15 = i14;
            int i16 = i10 + i13;
            graphics.setClip(i, i16 + 3, frameWidth, i11 - 6);
            int i17 = i16;
            for (int i18 = 0; i18 < i15; i18++) {
                barSet.drawFrame(graphics, 2, i, i17, 0, 0);
                i17 += frameHeight3;
            }
            graphics.setClip(0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
            barSet.drawFrame(graphics, 1, i, i16, 0, 0);
            barSet.drawFrame(graphics, 1, i, (i16 + i11) - frameHeight2, 2, 0);
            barSet.drawFrame(graphics, 0, i, i10 - frameHeight, 0, 0);
            barSet.drawFrame(graphics, 0, i, i10 + i9, 2, 0);
        }
    }

    public static void drawBorderString(Graphics graphics, int i, String str, int i2, int i3, int i4) {
        drawBorderString(graphics, 0, i, str, i2, i3, i4);
    }

    public static void drawBorderString(Graphics graphics, int i, int i2, String str, int i3, int i4, int i5) {
        graphics.setColor(i);
        graphics.drawString(str, i3 - 1, i4, i5);
        graphics.drawString(str, i3 + 1, i4, i5);
        graphics.drawString(str, i3, i4 + 1, i5);
        graphics.drawString(str, i3, i4 - 1, i5);
        graphics.setColor(i2);
        graphics.drawString(str, i3, i4, i5);
    }

    public static void drawText(Graphics graphics, int i, String str, int i2, int i3, int i4) {
        graphics.setColor(i);
        int height = graphics.getFont().getHeight();
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < str.length()) {
            if (str.charAt(i5) == '\n') {
                graphics.drawString(str.substring(i6, i5), i2, (i7 * height) + i3, i4);
                i5++;
                i7++;
                i6 = i5;
            }
            i5++;
        }
        graphics.drawString(str.substring(i6, str.length()), i2, i3 + (i7 * height), i4);
    }

    public static void drawSimpleBorderString(Graphics graphics, int i, int i2, String str, int i3, int i4, int i5) {
        graphics.setColor(i);
        graphics.drawString(str, i3 + 1, i4 + 1, i5);
        graphics.setColor(i2);
        graphics.drawString(str, i3, i4, i5);
    }

    public static int changeColor(int i, int i2, int i3, int i4) {
        if (i3 == 0) {
            return i;
        }
        if (i3 == i4) {
            return i2;
        }
        int i5 = (i >> 16) & 255;
        int i6 = (i >> 8) & 255;
        int i7 = i & 255;
        int i8 = (i2 >> 16) & 255;
        int i9 = (i2 >> 8) & 255;
        return (((((i8 - i5) * i3) / i4) + i5) << 16) | (((((i9 - i6) * i3) / i4) + i6) << 8) | (((((i2 & 255) - i7) * i3) / i4) + i7);
    }

    public static void drawShadeBox(Graphics graphics, int i, int i2, int i3, int i4, int[] iArr) {
        if (iArr == null || iArr.length < 6) {
            return;
        }
        int i5 = 0;
        int i6 = iArr[0];
        int i7 = iArr[1];
        int i8 = iArr[2];
        int i9 = iArr[3];
        int i10 = iArr[4];
        int i11 = iArr[5];
        if (i6 == 0) {
            i5 = i2 + i7;
        } else if (i6 == 1) {
            i5 = ((i2 + i4) - i7) - i8;
        } else if (i6 == 2) {
            i5 = i2 + i7;
            i8 /= 2;
        }
        drawShadeBox(graphics, i, i5, i3, i8, i9, i10, i11);
        if (i6 == 2) {
            drawShadeBox(graphics, i, i5 + i8, i3, i8, i10, i9, i11);
        }
    }

    public static void drawShadeBox(Graphics graphics, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        if (i4 == 0 || i7 == 0) {
            return;
        }
        int i8 = i4 / i7;
        if (i8 < 1) {
            graphics.setColor(i5);
            graphics.fillRect(i, i2, i3, i4);
            return;
        }
        int i9 = i4 % i7;
        int i10 = 0;
        while (i10 < i7) {
            graphics.setColor(changeColor(i5, i6, i10, i7));
            int i11 = i10 < i9 ? i8 + 1 : i8;
            graphics.fillRect(i, i2, i3, i11);
            i2 += i11;
            i10++;
        }
    }

    public static void fillTriangle(Graphics graphics, int i, int i2, int i3, int i4, int i5, int i6, byte b) {
        int i7 = i6 - (i5 >> 1);
        int i8 = i3 - i4;
        if (b == 3) {
            i8 = i3 + i4;
        }
        graphics.setColor(i);
        for (int i9 = 0; i9 < i5; i9++) {
            graphics.drawLine(i2, i3, i9 + i7, i8);
        }
    }

    public static void clearScreen(Graphics graphics, int i) {
        graphics.setColor(i);
        graphics.fillRect(0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
    }

    public static void clearScreen(Graphics graphics) {
        clearScreen(graphics, 0);
    }

    public static void drawLoading(Graphics graphics) {
        clearScreen(graphics);
        drawBorderString(graphics, 0, 16777215, GameText.STR_LOAD, GameCanvas.SCREEN_HALF_WIDTH, GameCanvas.SCREEN_HALF_HEIGHT - 10, 17);
    }

    public static void drawBar(Graphics graphics, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        graphics.setColor(8417125);
        fillArcRect2(graphics, i - 1, i2, i3 + 2, i4);
        int i9 = i8 == 0 ? i3 : (i3 * i7) / i8;
        if (i9 <= 0 && i7 > 0) {
            i9 = 1;
        }
        int i10 = i4 - 2;
        graphics.setColor(1251603);
        int i11 = i2 + 1;
        graphics.fillRect(i, i11, i3, i10);
        graphics.setColor(i5);
        graphics.fillRect(i, i11, i9, i10);
        graphics.setColor(i6);
        graphics.fillRect(i, i2 + 4, i9, i4 - 5);
    }

    public static void drawNPCSign(Graphics graphics, NPC npc, int i, int i2) {
        int sign;
        ImageSet imageSet = signSetBig;
        if (imageSet == null || (sign = npc.getSign()) == 0) {
            return;
        }
        imageSet.draw(graphics, sign - 1, i, (i2 - 8) - GameCanvas.isMotion, false, 0, 33);
    }

    public static void drawMyPlayerEffect(Graphics graphics, Player player) {
        GameSprite playerSprite;
        if (player == null || (playerSprite = player.getPlayerSprite()) == null) {
            return;
        }
        int height = playerSprite.getHeight();
        int px = player.getPx() + GameMap.offsetLeftX + 12;
        int py = player.getPy() + GameMap.offsetTopY + 24;
        GameSprite gameSprite = myPlayerPosSprite;
        if (gameSprite != null) {
            gameSprite.action();
            myPlayerPosSprite.draw(graphics, px, py - height);
        }
        GameSprite gameSprite2 = lvUPSprite;
        if (gameSprite2 != null) {
            gameSprite2.action();
            lvUPSprite.draw(graphics, px, py);
            if (lvUPSprite.isMotionAlive()) {
                return;
            }
            lvUPSprite = null;
        }
    }
}
