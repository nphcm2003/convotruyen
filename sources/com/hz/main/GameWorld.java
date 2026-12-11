package com.hz.main;

import com.hz.actor.ListPlayer;
import com.hz.actor.Mercenary;
import com.hz.actor.Model;
import com.hz.actor.Monster;
import com.hz.actor.MyPet;
import com.hz.actor.NPC;
import com.hz.actor.Player;
import com.hz.battle.Battle;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.core.AniResourceSave;
import com.hz.core.Arena;
import com.hz.core.Authentication;
import com.hz.core.ChargeActivity;
import com.hz.core.ChatUp;
import com.hz.core.CostReward;
import com.hz.core.Country;
import com.hz.core.CountryWar;
import com.hz.core.Daily;
import com.hz.core.Define;
import com.hz.core.DiscountShop;
import com.hz.core.Enchant;
import com.hz.core.FeedbackApp;
import com.hz.core.Furnace;
import com.hz.core.GuessGame;
import com.hz.core.Item;
import com.hz.core.LoginLotteryDraw;
import com.hz.core.MarryWish;
import com.hz.core.MessageFrame;
import com.hz.core.Mission;
import com.hz.core.MonsterGroup;
import com.hz.core.MoveWarehouse;
import com.hz.core.Notice;
import com.hz.core.ObjectData;
import com.hz.core.OnLineReWard;
import com.hz.core.PayInfo;
import com.hz.core.PlayerBag;
import com.hz.core.ShopItem;
import com.hz.core.Skill;
import com.hz.core.SpriteGuide;
import com.hz.core.Talent;
import com.hz.core.TeamBoss;
import com.hz.gui.GContainer;
import com.hz.gui.GWidget;
import com.hz.gui.GWindow;
import com.hz.map.GameMap;
import com.hz.net.Message;
import com.hz.sprite.GameSprite;
import com.hz.string.PowerString;
import com.hz.ui.PlayerInfoUIAction;
import com.hz.ui.UIAction;
import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import com.lori.app.PipActivity;
import com.lori.common.CMNManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class GameWorld {
    private static final int CHECK_USER_NAME_NO = 2;
    private static final int CHECK_USER_NAME_NONE = 0;
    private static final int CHECK_USER_NAME_YES = 1;
    public static final byte COMBIN_NEW_ITEM = 0;
    public static final byte COMBIN_REPLACE = 1;
    public static final byte COMBIN_REPLACE_ALL = 0;
    public static final byte COMBIN_REPLACE_ASK = 2;
    public static final byte COMBIN_REPLACE_POWER = 1;
    public static final byte COMBIN_REPLACE_SKILL = 2;
    public static short CP_ID = 111;
    public static final byte CREATE_ERR_NEED_IMAGE_CHECK = -13;
    public static final byte ERROR_USER_NAME = -4;
    public static final byte FINEMARRY_APPLY = 2;
    public static final short GAME_ID = 1000;
    public static final byte GAME_WORLD_SHOP_SHOW_LEVEL = 5;
    public static final int GUIDE_ADD_POINT_END = 25;
    public static final int GUIDE_ADD_POINT_MESSAGE_SHOW = 24;
    public static final int GUIDE_ADD_POINT_SURE = 23;
    public static final int GUIDE_ADD_POINT_SURE_SHOW = 22;
    public static final int GUIDE_ADD_POINT_TIPS = 21;
    public static final int GUIDE_ADD_POINT_UI_OPEN = 20;
    public static final int GUIDE_BAG_DO_EQUIP = 9;
    public static final int GUIDE_BAG_END = 11;
    public static final int GUIDE_BAG_EQUIP_SELECT = 8;
    public static final int GUIDE_BAG_MESSAGE_SHOW = 10;
    public static final int GUIDE_BAG_UI_OPEN = 7;
    public static final int GUIDE_BATTLE_ATTACK_MENU = 5;
    public static final int GUIDE_BATTLE_ATTACK_TARGET = 6;
    public static final int GUIDE_MISSION_ACTION = 2;
    public static final int GUIDE_MISSION_DETAIL = 4;
    public static final int GUIDE_MISSION_UI_OPEN = 3;
    public static final int GUIDE_NONE = 0;
    public static final int GUIDE_START_NPC = 1;
    public static final String HOLE_ACCOUNT_NAME = "gd";
    public static final int IS_ACCOST = 256;
    public static final int IS_GUIDE_ADD_POINT_TIPS = 32768;
    public static final int IS_GUIDE_BAG_DO_EQUIP = 8192;
    public static final int IS_GUIDE_BAG_EQUIP_SELECT = 4096;
    public static final int IS_GUIDE_BATTLE_DOING = 16384;
    public static final int IS_GUIDE_CITY = 131072;
    public static final int IS_GUIDE_MAP = 65536;
    public static final int IS_GUIDE_MISSION_LIST_DOING = 2048;
    public static final byte IS_HAVA_AD_GAME = 16;
    public static final byte IS_HAVA_AD_LOGIN = 8;
    public static final int IS_INVITE_CODE = 128;
    public static final byte IS_LOCK_OPEN = 4;
    public static final byte IS_LOCK_SET = 2;
    public static final byte IS_NO_ADD_POINT = 32;
    public static final byte IS_OPEN_TRADE = 64;
    public static final byte IS_ZONE = 1;
    public static final byte ITEM_STAR_TYPE1 = 1;
    public static final byte ITEM_STAR_TYPE2 = 2;
    public static final byte ITEM_STAR_TYPE3 = 3;
    public static final byte LAST_LOGIN = 2;
    public static final byte LAST_LOGIN_MENU = 3;
    public static final byte LEGENDMARRY_APPLY = 5;
    public static final byte LOGIN = 0;
    public static final byte OPEN_SKILLSHOP_ALERT_LEVEL = 8;
    public static int[] PARTNER_ADD_MONEY = null;
    public static final byte PARTNER_APPLY = 1;
    public static final int PLAYER_EVENT_MAX = 20;
    public static final byte RANK_KING_EQUIP = 1;
    public static final byte RANK_KNIGHT_ABOVE = 2;
    public static final byte RAREMARRY_APPLY = 3;
    public static String REF_TOKEN = "";
    public static final byte REGISTER = 1;
    public static final byte RESOLVE_MENU_LEVEL = 20;
    public static final byte SMARRY_APPLY = 4;
    public static final int STORAGE_OPE_GET = 0;
    public static final int STORAGE_OPE_PUT = 1;
    public static final long SYNC_BATTLE_INTERVAL = 5000;
    public static boolean TAG_IS_AUTO_FIGHT_FLAG = false;
    public static final int TOURIST_MODIFY_LEVEL = 1;
    public static final int VERSION = 360080;
    public static int battleSend = 0;
    public static String buildVersion = "";
    public static int cityArmy = 0;
    public static int cityDegree = 0;
    public static byte cityLevel = 0;
    public static int cityMasterId = -1;
    public static byte cityScale = 0;
    public static GameMap gameMap = null;
    private static byte guideErrorCount = 0;
    public static MessageFrame guideFrame = null;
    public static int guideNPCID = -1;
    private static int[] guideRect = null;
    public static int guideType = 0;
    public static String handset = "";
    public static int head = 0;
    public static boolean isAgree = false;
    public static final boolean isNEW320x480 = true;
    public static boolean isQQVip = false;
    public static boolean isSave = true;
    public static boolean isShowActivityList = true;
    public static boolean isShowRelation = true;
    public static boolean isShowRequestList = true;
    public static int lastPlayerID = 0;
    public static Vector loginNoticeList = null;
    public static int loginSetting = 0;
    public static Player myPlayer = null;
    public static long nextBattleTime = 0;
    private static NPC[] npcList = null;
    public static int npcid = 0;
    public static short orgMapID = 0;
    public static String password = "";
    public static String phoneNumber = "";
    public static String quitUrl = "";
    public static int sessionID = 0;
    public static short shopID = -1;
    public static Vector shopList = null;
    public static String strImgAutoCheck = "abc";
    public static String strImgCheck = "abc";
    public static String strImgCreate = "abc";
    public static int tail = 0;
    public static String tempChangeNameInfo = "";
    public static Vector tempEnChantList = null;
    public static String tempIDCard = "";
    public static int tempInvite = 0;
    public static Vector tempList = null;
    public static String tempPassword = "";
    public static String tempPhoneNumber = "";
    public static String tempRealName = "";
    public static String tempRegisterInfo = "";
    public static String tempUsername = "";
    public static String token = "";
    public static String uid = "";
    public static long ukey = 0;
    public static final boolean useGuide = true;
    public static String username = "";
    public static Hashtable otherModels = new Hashtable();
    public static Vector globalControlList = new Vector();
    private static Hashtable suitList = new Hashtable();
    public static Hashtable monsterGroupList = new Hashtable();
    public static Hashtable monsterList = new Hashtable();
    public static int toursex = -1;
    public static int tourstyle = -1;
    public static int tourjob = -1;
    public static Vector playerEventList = new Vector();
    private static byte myMoveSpeed = 6;
    public static boolean OPEN_SKILLSHOP_ALERT_FIRST = true;

    public static void clearUIData() {
    }

    public static void doCmccBindAccount() {
    }

    public static int getItemStarFontColor(int i, int i2) {
        if (i > i2) {
            return 16711680;
        }
        if (i < i2) {
            return 65280;
        }
        return Utilities.COLOR_GOLD_YELLOW;
    }

    public static boolean isConsumerAccumulated() {
        return true;
    }

    public static String getPartnerAddMoney() {
        int[] iArr = PARTNER_ADD_MONEY;
        if (iArr == null) {
            return "";
        }
        int i = iArr[0];
        return Model.getMoneyText(i) + iArr[1];
    }

    private static final boolean guideError() {
        byte b = (byte) (guideErrorCount + 1);
        guideErrorCount = b;
        if (b < 5) {
            return false;
        }
        cleanGuide();
        return true;
    }

    public static void setGuide(int i) {
        setGuide(i, true);
    }

    public static boolean isHaveGuide() {
        return guideType != 0;
    }

    public static void setGuide(int i, boolean z) {
        guideErrorCount = (byte) 0;
        if (GameStore.isGuideSetting(2)) {
            cleanGuide();
            return;
        }
        if (i == 2) {
            setMissionActionGuide(i);
        } else if (i == 3) {
            setMissionUIOpenGuide(i, 7, UIHandler.EVENT_ALL_MENU_WORLD_MISSION, GameText.STR_MISSION_LIST);
        } else if (i == 4) {
            setMissionDetailGuide(i);
        } else if (i == 7) {
            setMissionUIOpenGuide(i, 3, UIHandler.EVENT_ALL_MENU_WORLD_EQUIP, GameText.getText(168));
        } else if (i == 8) {
            setBagEquipSelectGuide(i);
        } else if (i == 9) {
            setBagDoEquipGuide(i);
        } else if (i != 11 && i != 25) {
            switch (i) {
                case 20:
                    setMissionUIOpenGuide(i, 1, UIHandler.EVENT_ALL_INFO_PLAYER_INFO_HEAD, GameText.STR_PLAYER_INFO_HEAD);
                    break;
                case 21:
                    setAddPointTipsGuide(i);
                    break;
                case 22:
                    setAddPointSureShowGuide(i);
                    break;
                case 23:
                    setAddPointSureGuide(i);
                    break;
                default:
                    guideType = i;
                    break;
            }
        } else {
            setGuideRect(0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
            guideType = i;
        }
        if (guideType == 0 || !z) {
            return;
        }
        GameCanvas.cleanKey();
        GameCanvas.cleanPointerKey();
    }

    private static final void setMissionDetailGuide(int i) {
        GWindow gWindowByEventType;
        GWidget javaChildByEvent;
        UIHandler uIByType = UIHandler.getUIByType(37);
        if (uIByType == null || (gWindowByEventType = uIByType.getGWindowByEventType(1)) == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= gWindowByEventType.getChildNum()) {
                javaChildByEvent = null;
                break;
            }
            javaChildByEvent = gWindowByEventType.getJavaChild(i2);
            if (javaChildByEvent != null && (javaChildByEvent instanceof GContainer)) {
                break;
            } else {
                i2++;
            }
        }
        if (javaChildByEvent != null) {
            javaChildByEvent = ((GContainer) javaChildByEvent).getJavaChildByEvent(9);
        }
        if (javaChildByEvent == null) {
            return;
        }
        MessageFrame messageFrame = new MessageFrame(1);
        guideFrame = messageFrame;
        messageFrame.doUpdateGuide("Nhấn vào đâyXem chi tiết", javaChildByEvent.getXX() + (javaChildByEvent.getW() / 2), (javaChildByEvent.getYY() + javaChildByEvent.getH()) - 10, 3);
        setGuideRect(javaChildByEvent.getXX(), javaChildByEvent.getYY(), javaChildByEvent.getW(), javaChildByEvent.getH());
        guideType = i;
    }

    private static final void setMissionUIOpenGuide(int i, int i2, int i3, String str) {
        GWidget gWidgetByEventType;
        UIHandler uIHandler = WorldPanel.gameworldPanelUI;
        if (uIHandler == null || (gWidgetByEventType = uIHandler.getGWidgetByEventType(i3)) == null) {
            return;
        }
        String strManageString = Utilities.manageString(GameText.STR_TOUCH_OPEN, str);
        MessageFrame messageFrame = new MessageFrame(1);
        guideFrame = messageFrame;
        if (i2 == 1) {
            messageFrame.doUpdateGuide(strManageString, gWidgetByEventType.getXX() + (gWidgetByEventType.getW() / 2), (gWidgetByEventType.getYY() + gWidgetByEventType.getH()) - 5, 3);
        } else {
            messageFrame.doUpdateGuide(strManageString, gWidgetByEventType.getXX() + (gWidgetByEventType.getW() / 2), gWidgetByEventType.getYY() + 5, 4);
        }
        setGuideRect(gWidgetByEventType.getXX(), gWidgetByEventType.getYY(), gWidgetByEventType.getW(), gWidgetByEventType.getH());
        guideType = i;
    }

    private static final void setMissionActionGuide(int i) {
        UIObject uIObject;
        Mission mission;
        GWindow gWindow;
        GWidget javaChild;
        UIHandler uIByType = UIHandler.getUIByType(46);
        if (uIByType == null || (uIObject = uIByType.getUIObject()) == null || (mission = uIObject.getMission()) == null || !mission.isGuideMission() || (gWindow = (GWindow) uIByType.getGWidgetByEventType(6)) == null || (javaChild = gWindow.getJavaChild(0)) == null) {
            return;
        }
        MessageFrame messageFrame = new MessageFrame(1);
        guideFrame = messageFrame;
        messageFrame.doUpdateGuide("Nhấn vào đâyChọn", javaChild.getXX() + (javaChild.getW() / 2), javaChild.getYY() + 5, 4);
        setGuideRect(javaChild.getXX(), javaChild.getYY(), javaChild.getW(), javaChild.getH());
        guideType = i;
    }

    private static final void setBagEquipSelectGuide(int i) {
        GWindow gWindow;
        Object obj;
        UIHandler uIByType = UIHandler.getUIByType(2);
        if (uIByType == null || (gWindow = (GWindow) uIByType.getGWidgetByEventType(34)) == null) {
            return;
        }
        for (int i2 = 0; i2 < gWindow.getChildNum(); i2++) {
            GWidget javaChild = gWindow.getJavaChild(i2);
            if (javaChild != null && (obj = javaChild.getObj()) != null && (obj instanceof Item) && ((Item) obj).isCanEquip()) {
                MessageFrame messageFrame = new MessageFrame(1);
                guideFrame = messageFrame;
                messageFrame.doUpdateGuide("Nhấn vào đâyChọn vật phẩm trang bị ", javaChild.getXX() + (javaChild.getW() / 2), javaChild.getYY() + 5, 4);
                setGuideRect(javaChild.getXX(), javaChild.getYY(), javaChild.getW(), javaChild.getH());
                guideType = i;
                gWindow.setFocus(javaChild);
                UIHandler.updateItemNameToBagUI(uIByType, javaChild);
                return;
            }
        }
    }

    private static final void setBagDoEquipGuide(int i) {
        GWindow gWindow;
        UIHandler uIByType = UIHandler.getUIByType(4);
        if (uIByType == null || (gWindow = (GWindow) uIByType.getGWidgetByEventType(4)) == null) {
            return;
        }
        for (int i2 = 0; i2 < gWindow.getChildNum(); i2++) {
            GWidget javaChild = gWindow.getJavaChild(i2);
            if (javaChild != null && javaChild.getEventType() == 11096) {
                String str = GameText.STR_BATTLE_ATTACK_HERE + GameText.getText(0);
                MessageFrame messageFrame = new MessageFrame(1);
                guideFrame = messageFrame;
                messageFrame.doUpdateGuide(str, javaChild.getXX() + (javaChild.getW() / 2), javaChild.getYY() + 5, 4);
                setGuideRect(javaChild.getXX(), javaChild.getYY(), javaChild.getW(), javaChild.getH());
                guideType = i;
            }
        }
    }

    private static final void setAddPointTipsGuide(int i) {
        GWindow gWindow;
        UIHandler uIByType = UIHandler.getUIByType(3);
        if (uIByType == null || (gWindow = (GWindow) uIByType.getGWidgetByEventType(4)) == null) {
            return;
        }
        GWidget javaChild = gWindow.getJavaChild(0);
        GWidget javaChildByEvent = (javaChild == null || !(javaChild instanceof GContainer)) ? gWindow : ((GContainer) javaChild).getJavaChildByEvent(18);
        MessageFrame messageFrame = new MessageFrame(1);
        guideFrame = messageFrame;
        messageFrame.doUpdateGuide(GameText.STR_TOUCH_ADD_SP, javaChildByEvent.getXX() + (javaChildByEvent.getW() / 2), javaChildByEvent.getYY(), 4);
        setGuideRect(gWindow.getXX(), gWindow.getYY(), gWindow.getW(), gWindow.getH());
        guideType = i;
    }

    private static final void setAddPointSureShowGuide(int i) {
        UIHandler uIByType = UIHandler.getUIByType(3);
        if (uIByType == null || ((GWindow) uIByType.getGWidgetByEventType(4)) == null) {
            return;
        }
        GWidget gWidgetByEventType = uIByType.getGWidgetByEventType(44);
        MessageFrame messageFrame = new MessageFrame(1);
        guideFrame = messageFrame;
        messageFrame.doUpdateGuide(GameText.STR_TOUCH_ADD_SP_SURE, gWidgetByEventType.getXX() + (gWidgetByEventType.getW() / 2), gWidgetByEventType.getYY(), 4);
        setGuideRect(0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
        guideType = i;
    }

    private static final void setAddPointSureGuide(int i) {
        GWidget gWidgetByEventType;
        UIHandler topUI = UIHandler.getTopUI();
        if (topUI == null || !topUI.isStatusFlag(256) || (gWidgetByEventType = topUI.getGWidgetByEventType(2)) == null) {
            return;
        }
        MessageFrame messageFrame = new MessageFrame(1);
        guideFrame = messageFrame;
        messageFrame.doUpdateGuide(GameText.STR_TOUCH_ADD_SP_SURE, gWidgetByEventType.getXX() + (gWidgetByEventType.getW() / 2), gWidgetByEventType.getYY() + gWidgetByEventType.getH(), 3);
        setGuideRect(gWidgetByEventType.getXX(), gWidgetByEventType.getYY(), gWidgetByEventType.getW(), gWidgetByEventType.getH());
        guideType = i;
    }

    public static void cleanGuide() {
        guideType = 0;
        guideFrame = null;
        guideRect = null;
        guideErrorCount = (byte) 0;
    }

    public static void setGuideRect(int i, int i2, int i3, int i4) {
        guideRect = new int[]{i, i2, i3, i4};
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0086  */
    public static void doGuide() {
        boolean z;
        UIHandler topUI;
        GWidget gWidgetSearchPressGWidget;
        GWindow parentWindow;
        if (guideType == 0) {
            return;
        }
        int[] iArr = guideRect;
        if (iArr == null || iArr.length < 4) {
            z = false;
        } else {
            int xFromPointer = GameCanvas.getXFromPointer(GameCanvas.pointReleasedFlag);
            int yFromPointer = GameCanvas.getYFromPointer(GameCanvas.pointReleasedFlag);
            if (xFromPointer == -1 || yFromPointer == -1) {
                z = false;
            } else {
                if (guideType == 22 && (topUI = UIHandler.getTopUI()) != null && topUI.getFrameContainer() != null && topUI.getType() == 3 && (gWidgetSearchPressGWidget = topUI.getFrameContainer().searchPressGWidget(xFromPointer, yFromPointer)) != null && (parentWindow = gWidgetSearchPressGWidget.getParentWindow()) != null && parentWindow.getEventType() == 2) {
                    GameCanvas.cleanPointerKey();
                    if (WorldMessage.isPromptEmtry()) {
                        WorldMessage.addPromptMsg(GameText.STR_GUIDE_ADD_POINT_SURE);
                    }
                    guideError();
                    return;
                }
                int[] iArr2 = guideRect;
                if (!Tool.rectIn(iArr2[0], iArr2[1], iArr2[2], iArr2[3], xFromPointer, yFromPointer)) {
                    GameCanvas.cleanPointerKey();
                    if (WorldMessage.isPromptEmtry()) {
                        WorldMessage.addPromptMsg(GameText.STR_GUIDE_SURE);
                    }
                    guideError();
                    return;
                }
                z = true;
            }
        }
        int i = guideType;
        switch (i) {
            case 1:
                if (GameCanvas.gStage != 20) {
                    return;
                }
                UIHandler.alertMessage(GameText.getText(107), "Thử chạm /c00ff00npc/p bên cạnh, /i03020 trên đầu hiển thị có nhiệm vụ cần bạn tới hoàn thành.\n/cffff00(Chạm tiếp tục)/p", 3, (byte) 0, false);
                UIHandler.alertMessage(GameText.getText(107), "Chào mừng đến Phong Vân Truyền Kỳ\n/cffff00(Chạm tiếp tục)/p", 3, (byte) 0, true);
                guideToNPC();
                cleanGuide();
                return;
            case 2:
            case 4:
            case 5:
            case 6:
            case 8:
            case 9:
            case 11:
                break;
            case 3:
                if (z || checkGuideKeyPress(55, 0)) {
                    UIHandler.closeAllUI();
                    cleanGuide();
                    setLoginSetting(true, 2048);
                    return;
                }
                return;
            case 7:
                if (z || checkGuideKeyPress(51, 0)) {
                    UIHandler.closeAllUI();
                    cleanGuide();
                    setLoginSetting(true, 4096);
                    return;
                }
                return;
            case 10:
                UIHandler.alertMessage("Chúc mừng trang bị thành công \n/cffff00(Chạm tiếp tục)/p");
                setGuide(11);
                return;
            default:
                switch (i) {
                    case 20:
                        if (z || checkGuideKeyPress(49, 0)) {
                            UIHandler.closeAllUI();
                            cleanGuide();
                            setLoginSetting(true, 32768);
                        }
                        break;
                    case 21:
                        if (z) {
                            cleanGuide();
                        }
                        break;
                    case 22:
                        if (!UIHandler.hasUI()) {
                            cleanGuide();
                        }
                        break;
                    case 23:
                    case 25:
                        break;
                    case 24:
                        UIHandler.alertMessage("Chúc mừng /c00ff00cộng điểm/p thành công\n/cffff00(Chạm tiếp tục)/p");
                        setGuide(25);
                        break;
                    default:
                        cleanGuide();
                        break;
                }
                return;
        }
        if (z || checkGuideKeyPress(53, -6)) {
            int i2 = guideType;
            cleanGuide();
            if (i2 == 8) {
                setLoginSetting(true, 8192);
                return;
            }
            if (i2 == 9) {
                setGuide(10, false);
                return;
            }
            if (i2 == 11 || i2 == 25) {
                if (i2 == 25) {
                    guideNPCID = 8;
                    GameStore.setGuideSetting(true, 2);
                    GameStore.saveSystem();
                }
                UIHandler.closeAllUI();
                GameCanvas.cleanKey();
                GameCanvas.cleanPointerKey();
                int i3 = guideNPCID;
                if (i3 > 0) {
                    NPC npcByID = getNpcByID(i3);
                    if (npcByID != null) {
                        NPC.doNpc(npcByID);
                    }
                    guideNPCID = -1;
                }
            }
        }
    }

    private static final boolean checkGuideKeyPress(int i, int i2) {
        int i3 = GameCanvas.gkey;
        if (i3 == 0) {
            return false;
        }
        if (i == 9999 && (i3 == 50 || i3 == 56 || i3 == 52 || i3 == 54)) {
            return true;
        }
        if (i != 0 && i == i3) {
            return true;
        }
        if (i2 != 0 && i2 == i3) {
            return true;
        }
        GameCanvas.cleanKey();
        if (WorldMessage.isPromptEmtry()) {
            WorldMessage.addPromptMsg(GameText.STR_GUIDE_SURE);
        }
        guideError();
        return false;
    }

    public static boolean isLoginSetting(int i) {
        return (i & loginSetting) != 0;
    }

    public static void setLoginSetting(boolean z, int i) {
        loginSetting = Tool.setBit(z, i, loginSetting);
    }

    public static int getPlayerID() {
        Player player = myPlayer;
        if (player != null) {
            return player.getId();
        }
        return -1;
    }

    public static int getPlayerLevel() {
        Player player = myPlayer;
        if (player != null) {
            return player.getLevel();
        }
        return -1;
    }

    public static boolean isShowResolveMenu() {
        return getPlayerLevel() >= 20;
    }

    public static MyPet getPlayerPet() {
        MyPet myPet;
        Player player = myPlayer;
        if (player == null || (myPet = (MyPet) player.getPet()) == null) {
            return null;
        }
        if (myPet.petItem == null && myPlayer.bag != null) {
            myPet.petItem = myPlayer.bag.getItem(1);
        }
        return myPet;
    }

    public static void createMyPlayer(int i) {
        Player player = new Player();
        myPlayer = player;
        player.setId(i);
    }

    public static void createLoginNoticeListUI() {
        String[] strArr;
        Vector vector = loginNoticeList;
        if (vector == null || vector.size() <= 0 || (strArr = (String[]) loginNoticeList.elementAt(0)) == null || strArr.length < 3) {
            return;
        }
        UIHandler.alertMessage(strArr[0], strArr[1]);
    }

    public static void clearLoginNoticeList() {
        loginNoticeList = null;
    }

    public static boolean isHasUserName() {
        return !Tool.isNullText(username);
    }

    public static boolean removeShopListItem(Vector vector, int i, int i2) {
        if (vector == null) {
            return false;
        }
        for (int i3 = 0; i3 < vector.size(); i3++) {
            ShopItem shopItem = (ShopItem) vector.elementAt(i3);
            if (shopItem != null && shopItem.slotPos == i) {
                if (shopItem.quantity < i2) {
                    return false;
                }
                shopItem.quantity = (short) (shopItem.quantity - i2);
                if (shopItem.quantity > 0) {
                    return true;
                }
                vector.removeElement(shopItem);
                return true;
            }
        }
        return false;
    }

    public static UIHandler getEscortUI() {
        GameMap gameMap2 = gameMap;
        if (gameMap2 != null) {
            return gameMap2.getEscortUI();
        }
        return null;
    }

    public static int getCurMapID() {
        GameMap gameMap2 = gameMap;
        if (gameMap2 != null) {
            return gameMap2.getMapID();
        }
        return -1;
    }

    public static short[] getSuit(int i) {
        return (short[]) suitList.get(new Integer(i));
    }

    public static void addSuit(int i, short[] sArr) {
        if (sArr == null) {
            return;
        }
        suitList.put(new Integer(i), sArr);
    }

    public static MonsterGroup getMonsterGroup(int i) {
        if (i <= 0) {
            return null;
        }
        return (MonsterGroup) monsterGroupList.get(new Integer(i));
    }

    public static void addMonsterGroup(MonsterGroup monsterGroup) {
        if (monsterGroup == null) {
            return;
        }
        monsterGroupList.put(new Integer(monsterGroup.groupId), monsterGroup);
    }

    public static Monster getMonster(int i) {
        return (Monster) monsterList.get(new Integer(i));
    }

    public static void addMonster(Monster monster) {
        if (monster == null) {
            return;
        }
        monsterList.put(new Integer(monster.getId()), monster);
    }

    public static int executeGlobalControlList() {
        Vector vector = globalControlList;
        if (vector != null && vector.size() > 0) {
            Control control = (Control) globalControlList.elementAt(0);
            control.execute();
            if (control.isStatus(2)) {
                globalControlList.removeElement(control);
                return control.controlStage;
            }
        }
        return 0;
    }

    public static void addGlobelControl(Control control) {
        if (control == null) {
            return;
        }
        globalControlList.addElement(control);
    }

    public static boolean isHaveGlobelControl(int i) {
        if (globalControlList == null) {
            return false;
        }
        for (int i2 = 0; i2 < globalControlList.size(); i2++) {
            Control control = (Control) globalControlList.elementAt(i2);
            if (control != null && control.type == i) {
                return true;
            }
        }
        return false;
    }

    public static void changeStage(int i) {
        Control.removeControlByType(globalControlList, 81);
        addGlobelControl(Control.createChangeStage(i));
    }

    public static void clearAllData() {
        Model.myHeadSprite = null;
        myPlayer = null;
        gameMap = null;
        clearUIData();
        playerEventList = new Vector();
        shopList = null;
        suitList.clear();
        ChatMsg.allChatMsg = new Vector();
        ChatMsg.tempTalkMsgList = new Vector();
        MsgHandler.allClear();
        GameCanvas.clearEscort();
        GameCanvas.countryWar = null;
        GameCanvas.teamBoss = null;
        GameCanvas.arena = null;
        GameCanvas.countryBoss = null;
        GameCanvas.skyarena = null;
        GameCanvas.loginLotteryDraw = null;
        GameCanvas.newArena = null;
        GameCanvas.vNewAreanbattle = null;
        GameCanvas.waterPipeGame = null;
        GameCanvas.guessGame = null;
        ResourceHandler.allClear();
        GameCanvas.cleanBattleData();
        allClear();
        WorldPanel.gameworldPanelUI = null;
        System.gc();
    }

    public static void allClear() {
        NPC.clearHideNPCs();
        npcList = null;
        otherModels.clear();
        WorldPanel.myMoveVector.removeAllElements();
        if (monsterGroupList == null) {
            monsterGroupList = new Hashtable();
        }
        if (monsterList == null) {
            monsterList = new Hashtable();
        }
        monsterGroupList.clear();
        monsterList.clear();
    }

    public static void addModel(Model model) {
        if (otherModels == null || model == null) {
            return;
        }
        if (myPlayer == null || model.getId() != myPlayer.getId()) {
            otherModels.put(new Integer(model.getId()), model);
        }
    }

    public static Model getModel(int i) {
        Player player = myPlayer;
        if (player != null && i == player.getId()) {
            return myPlayer;
        }
        Hashtable hashtable = otherModels;
        if (hashtable == null) {
            return null;
        }
        return (Model) hashtable.get(new Integer(i));
    }

    public static void removeModel(int i) {
        Hashtable hashtable = otherModels;
        if (hashtable == null) {
            return;
        }
        hashtable.remove(new Integer(i));
    }

    public static void logicOtherModels() {
        Hashtable hashtable = otherModels;
        if (hashtable == null) {
            return;
        }
        Enumeration enumerationElements = hashtable.elements();
        while (enumerationElements.hasMoreElements()) {
            Model model = (Model) enumerationElements.nextElement();
            if (model != null) {
                model.logicPlayer();
            }
        }
    }

    public static void checkNPCRelaMissions(boolean z) {
        checkNPCRelaMissions(false, z);
    }

    public static void checkNPCRelaMissions(boolean z, boolean z2) {
        NPC.clearHideNPCs();
        NPC[] npcArr = npcList;
        if (npcArr == null) {
            return;
        }
        int length = npcArr.length;
        for (int i = 0; i < length; i++) {
            NPC npc = npcList[i];
            if (npc != null) {
                if (z) {
                    npc.resetVisibleData();
                }
                npc.checkRelaMissionVisible();
                npc.checkSetHidePlayer();
            }
        }
        if (z) {
            hideMonsterNearMyPlayer();
            GameMap gameMap2 = gameMap;
            if (gameMap2 != null) {
                gameMap2.arrowGuideList = null;
            }
        }
        FragmentData.doMapSpriteRequest(z2, false);
    }

    public static boolean logicNPCs() {
        if (npcList == null || myPlayer == null || UIHandler.hasUI() || GameCanvas.isEscortStatus()) {
            return false;
        }
        boolean zIsMember = myPlayer.isMember();
        boolean zIsShopMode = myPlayer.isShopMode();
        int length = npcList.length;
        for (int i = 0; i < length; i++) {
            NPC npc = npcList[i];
            if (npc != null) {
                npc.logic();
                if (npc.isVisible() && npc.isEnable()) {
                    if (npc.npcType == 1) {
                        short s = npc.battleID[0];
                        int iAbs = Math.abs(myPlayer.getPx() - npc.getPx()) + Math.abs(myPlayer.getPy() - npc.getPy());
                        if (s > 0 && !zIsMember && !zIsShopMode && iAbs <= 24 && toBattle(s, true)) {
                            if (npc.isGuide()) {
                                npc.clearGuide();
                                if (!GameStore.isGuideSetting(2)) {
                                    setLoginSetting(true, 16384);
                                }
                            }
                            npc.hide(true);
                            return true;
                        }
                    } else if (npc.welcomeFrame != null) {
                        if (Math.abs(myPlayer.getPx() - npc.getPx()) + Math.abs(myPlayer.getPy() - npc.getPy()) <= 48) {
                            if (npc.isTabStatus(8)) {
                                npc.setTabStatus(false, 8);
                                npc.welcomeFrame.setDrawCount(40);
                            }
                        } else {
                            npc.welcomeFrame.setDrawCount(-1);
                            npc.setTabStatus(true, 8);
                        }
                    }
                }
            }
        }
        return false;
    }

    public static void hideMonsterNearMyPlayer() {
        Player player;
        if (npcList == null || (player = myPlayer) == null) {
            return;
        }
        int gx = player.getGx();
        int gy = myPlayer.getGy();
        int i = 0;
        while (true) {
            NPC[] npcArr = npcList;
            if (i >= npcArr.length) {
                return;
            }
            NPC npc = npcArr[i];
            if (npc != null && npc.npcType == 1 && Math.abs(gx - npc.sourceGx) + Math.abs(gy - npc.sourceGy) <= 2) {
                npc.hide(false);
            }
            i++;
        }
    }

    public static final void doJumpRebornMap() {
        doJumpMap(-1, 0, 0);
    }

    public static final void doJumpMap(int i, int i2, int i3) {
        doJumpMap(i, i2, i3, false);
    }

    public static final void doJumpMap(int i, int i2, int i3, boolean z) {
        Player player = myPlayer;
        if (player == null) {
            return;
        }
        if (player.isShopMode()) {
            UIHandler.alertMessage(GameText.STR_IN_SHOP_NO_JUMP);
            return;
        }
        if (getCurMapID() == i) {
            if (myPlayer.isMember()) {
                return;
            }
            myPlayer.setPosition(i2, i3);
        } else {
            if (!GameStore.isGuideSetting(2)) {
                GameStore.setGuideSetting(true, 2);
                GameStore.saveSystem();
            }
            MsgHandler.jumpMapMsg = MsgHandler.createJumpMapMessage(i, (byte) i2, (byte) i3, 64);
            changeStage(12);
        }
    }

    public static void setNPCList(NPC[] npcArr) {
        NPC.clearHideNPCs();
        cleanGuide();
        if (npcArr == null) {
            npcList = new NPC[0];
        } else {
            npcList = npcArr;
            NPC.initNPCListData(npcArr);
        }
    }

    public static NPC[] getNPCList() {
        return npcList;
    }

    public static NPC getNpcByID(int i, boolean z) {
        NPC[] npcArr = npcList;
        if (npcArr == null) {
            return null;
        }
        int length = npcArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            NPC npc = npcList[i2];
            if (npc != null && ((!z || npc.isVisible()) && npc.getId() == i)) {
                return npc;
            }
        }
        return null;
    }

    public static NPC getNpcByID(int i) {
        return getNpcByID(i, false);
    }

    public static NPC getNPC(int i, int i2) {
        NPC[] npcArr = npcList;
        if (npcArr == null) {
            return null;
        }
        int length = npcArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            NPC npc = npcList[i3];
            if (npc != null && npc.isVisible()) {
                if (npc.npcType == 8) {
                    if (npc.isInJumpMapArea(i, i2)) {
                        return npc;
                    }
                } else if (i == npc.getGx() && i2 == npc.getGy()) {
                    return npc;
                }
            }
        }
        return null;
    }

    public static NPC getPointCheckNPC(int i, int i2) {
        int width;
        int height;
        Image image;
        NPC[] npcArr = npcList;
        if (npcArr == null) {
            return null;
        }
        int length = npcArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            NPC npc = npcList[i3];
            if (npc != null && npc.isVisible() && npc.npcType != 1 && npc.npcType != 4) {
                GameSprite playerSprite = npc.getPlayerSprite();
                if (playerSprite != null) {
                    width = playerSprite.getWidth();
                    height = playerSprite.getHeight();
                } else if (!npc.isTabStatus(65536) || (image = GameView.defaultNpcImg) == null) {
                    width = 24;
                    height = 24;
                } else {
                    int width2 = image.getWidth();
                    height = image.getHeight();
                    width = width2;
                }
                if (width > 48) {
                    width = 48;
                }
                if (height > 100) {
                    height = 100;
                }
                int px = (npc.getPx() + 12) - (width / 2);
                int py = (npc.getPy() + 24) - height;
                if (npc.npcType == 8) {
                    if (npc.isInJumpMapArea(i / 24, i2 / 24)) {
                        return npc;
                    }
                } else if (Tool.rectIn(px, py, width, height, i, i2)) {
                    if (playerSprite != null || npc.isTabStatus(65536)) {
                        GameView.setPointerNPC(px, py, width, height);
                    }
                    return npc;
                }
            }
        }
        return null;
    }

    public static void guideToNPC() {
        NPC npc;
        GameMap gameMap2;
        Player player;
        NPC[] npcArr = npcList;
        if (npcArr == null) {
            return;
        }
        int length = npcArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                npc = null;
                break;
            }
            npc = npcList[i];
            if (npc != null && npc.isGuide() && npc.npcType != 1) {
                break;
            } else {
                i++;
            }
        }
        if (npc == null || (gameMap2 = gameMap) == null || (player = myPlayer) == null) {
            return;
        }
        gameMap2.makeArrowGuide(player, player.getGx(), myPlayer.getGy(), npc.getGx(), npc.getGy(), 4);
    }

    public static Skill getSkillById(Vector vector, int i, int i2) {
        if (vector == null) {
            return null;
        }
        for (int i3 = 0; i3 < vector.size(); i3++) {
            Skill skill = (Skill) vector.elementAt(i3);
            if (skill != null && skill.id == i && skill.level == i2) {
                return skill;
            }
        }
        return null;
    }

    public static Hashtable createMonsterAIHash(Vector vector) {
        Hashtable hashtable = new Hashtable();
        if (vector == null) {
            return hashtable;
        }
        for (int i = 0; i < vector.size(); i++) {
            String[] strArr = (String[]) vector.elementAt(i);
            if (strArr != null && strArr.length > 0) {
                Integer num = new Integer(Tool.parseInt(strArr[1]));
                Vector vector2 = (Vector) hashtable.get(num);
                if (vector2 == null) {
                    vector2 = new Vector();
                    hashtable.put(num, vector2);
                }
                vector2.addElement(strArr);
            }
        }
        return hashtable;
    }

    public static Battle getBattleByGroupID(int i) {
        MonsterGroup monsterGroup = getMonsterGroup(i);
        if (monsterGroup != null) {
            Player[] localBattlePlayerList = MonsterGroup.getLocalBattlePlayerList(myPlayer, monsterGroup);
            int iNextSeed = Tool.nextSeed(battleSend);
            battleSend = iNextSeed;
            return Battle.createLocalBattle(iNextSeed, localBattlePlayerList, monsterGroup);
        }
        if (i >= 20000 && i <= 26000) {
            return null;
        }
        ChatMsg.addChatSystemMsg(Utilities.manageString(GameText.STR_BATTLE_GROUP_NULL, i + ""));
        return null;
    }

    public static void toBattle(int i) {
        toBattle(i, false);
    }

    public static boolean toBattle(int i, boolean z) {
        Battle battleByGroupID;
        boolean z2 = false;
        if (z && System.currentTimeMillis() < nextBattleTime) {
            return false;
        }
        if (myPlayer.isLeader() && myPlayer.isHasPlayerMember()) {
            z2 = true;
        }
        if (Define.isNetBattleID(i)) {
            z2 = true;
        }
        if (GameCanvas.isEscortStatus()) {
            z2 = true;
        }
        if (z2) {
            battleByGroupID = null;
        } else {
            battleByGroupID = getBattleByGroupID(i);
            if (battleByGroupID == null) {
                z2 = true;
            }
        }
        MsgHandler.syncMoveTo();
        if (z2) {
            MsgHandler.waitForRequest(MsgHandler.createEnterRemoteBattle(i));
        } else {
            MsgHandler.addSyncMessage(MsgHandler.createEnterLocalBattle());
            MsgHandler.nextSyncTime = 0L;
            MsgHandler.doSoftSync();
            GameCanvas.battle = battleByGroupID;
            changeStage(30);
        }
        nextBattleTime = System.currentTimeMillis() + 5000;
        return true;
    }

    public static void doBattleSeeInter(int i) {
        MsgHandler.waitForRequest(MsgHandler.createFightSeeInterMsg(i));
    }

    private static void findPath(int i, int i2, int i3, int i4, byte b, Vector vector) {
        while (b > 0) {
            b = (byte) (b - 1);
            int i5 = i3 - 1;
            int i6 = i3 + 1;
            int i7 = i4 - 1;
            int i8 = i4 + 1;
            if (i5 >= 0 && gameMap.searchStep[i4][i5] == b) {
                vector.insertElementAt(new Byte((byte) 0), 0);
                i3 = i5;
            } else if (i6 < gameMap.mapColumns && gameMap.searchStep[i4][i6] == b) {
                vector.insertElementAt(new Byte((byte) 1), 0);
                i3 = i6;
            } else if (i7 >= 0 && gameMap.searchStep[i7][i3] == b) {
                vector.insertElementAt(new Byte((byte) 2), 0);
                i4 = i7;
            } else if (i8 < gameMap.mapRows && gameMap.searchStep[i8][i3] == b) {
                vector.insertElementAt(new Byte((byte) 3), 0);
                i4 = i8;
            }
        }
    }

    private static boolean canSearchCross(int i, int i2, int i3, int i4, boolean z) {
        return gameMap.isCanPass(i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:35:0x0113  */
    /* JADX WARN: Code duplicated, block: B:37:0x0119  */
    /* JADX WARN: Code duplicated, block: B:45:0x0161  */
    /* JADX WARN: Code duplicated, block: B:59:0x0163 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x004c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public static Vector searchPath(int i, int i2, int i3, int i4, boolean z) {
        Vector vector = new Vector();
        GameMap gameMap2 = gameMap;
        if (gameMap2 != null && i >= 0 && i2 >= 0 && i < gameMap2.mapColumns && i2 < gameMap.mapRows) {
            gameMap.clearSearchTable();
            tail = 0;
            head = 0;
            gameMap.searchStep[i2][i] = 0;
            gameMap.nextSearchPosX[head] = (byte) i;
            byte[] bArr = gameMap.nextSearchPosY;
            int i5 = head;
            head = i5 + 1;
            bArr[i5] = (byte) i2;
            while (head > tail) {
                byte b = gameMap.nextSearchPosX[tail];
                byte[] bArr2 = gameMap.nextSearchPosY;
                int i6 = tail;
                tail = i6 + 1;
                byte b2 = bArr2[i6];
                byte b3 = (byte) (gameMap.searchStep[b2][b] + 1);
                int i7 = b - 1;
                int i8 = b + 1;
                int i9 = b2 - 1;
                int i10 = b2 + 1;
                if (i7 >= 0 && canSearchCross(i7, b2, i3, i4, z) && gameMap.searchStep[b2][i7] == -1) {
                    gameMap.nextSearchPosX[head] = (byte) i7;
                    byte[] bArr3 = gameMap.nextSearchPosY;
                    int i11 = head;
                    head = i11 + 1;
                    bArr3[i11] = b2;
                    gameMap.searchStep[b2][i7] = b3;
                    if (i7 == i3 && b2 == i4) {
                        findPath(i, i2, i3, i4, gameMap.searchStep[i4][i3], vector);
                        break;
                    }
                    if (i10 >= gameMap.mapRows) {
                        if (i8 >= gameMap.mapColumns) {
                            if (i9 < 0) {
                            }
                        } else if (i9 < 0) {
                        }
                    } else if (i8 >= gameMap.mapColumns) {
                        if (i9 < 0) {
                        }
                    } else if (i9 < 0) {
                    }
                } else if (i10 >= gameMap.mapRows && canSearchCross(b, i10, i3, i4, z) && gameMap.searchStep[i10][b] == -1) {
                    gameMap.nextSearchPosX[head] = b;
                    byte[] bArr4 = gameMap.nextSearchPosY;
                    int i12 = head;
                    head = i12 + 1;
                    bArr4[i12] = (byte) i10;
                    gameMap.searchStep[i10][b] = b3;
                    if (b == i3 && i10 == i4) {
                        findPath(i, i2, i3, i4, gameMap.searchStep[i4][i3], vector);
                        break;
                    }
                    if (i8 >= gameMap.mapColumns) {
                        if (i9 < 0) {
                        }
                    } else if (i9 < 0) {
                    }
                } else if (i8 >= gameMap.mapColumns && canSearchCross(i8, b2, i3, i4, z) && gameMap.searchStep[b2][i8] == -1) {
                    gameMap.nextSearchPosX[head] = (byte) i8;
                    byte[] bArr5 = gameMap.nextSearchPosY;
                    int i13 = head;
                    head = i13 + 1;
                    bArr5[i13] = b2;
                    gameMap.searchStep[b2][i8] = b3;
                    if (i8 == i3 && b2 == i4) {
                        findPath(i, i2, i3, i4, gameMap.searchStep[i4][i3], vector);
                        break;
                    }
                    if (i9 < 0) {
                    }
                } else if (i9 < 0 && canSearchCross(b, i9, i3, i4, z) && gameMap.searchStep[i9][b] == -1) {
                    gameMap.nextSearchPosX[head] = b;
                    byte[] bArr6 = gameMap.nextSearchPosY;
                    int i14 = head;
                    head = i14 + 1;
                    bArr6[i14] = (byte) i9;
                    gameMap.searchStep[i9][b] = b3;
                    if (b == i3 && i9 == i4) {
                        findPath(i, i2, i3, i4, gameMap.searchStep[i4][i3], vector);
                        break;
                    }
                }
            }
        }
        return vector;
    }

    public static String[] getItemNameInfo(Vector vector, boolean z) {
        int size = vector.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            Item item = (Item) vector.elementAt(i);
            if (item == null) {
                if (i == 1) {
                    strArr[i] = GameText.STR_REPLACE_INLAY_GEM;
                } else {
                    strArr[i] = GameText.getText(4);
                }
            } else if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(item.name);
                sb.append("(");
                sb.append(Utilities.manageString(GameText.getText(177), ((int) item.reqLv) + ""));
                sb.append(")");
                strArr[i] = sb.toString();
            } else {
                strArr[i] = item.name + GameText.getText(64) + ((int) item.quantity);
            }
        }
        return strArr;
    }

    public static Vector getCanEquipListByPos(byte b) {
        PlayerBag playerBag;
        Vector typeByEquipPos;
        Player player = myPlayer;
        if (player == null || (playerBag = player.bag) == null || (typeByEquipPos = PlayerBag.getTypeByEquipPos(b)) == null || typeByEquipPos.size() <= 0) {
            return null;
        }
        Vector vector = new Vector();
        if (PlayerBag.isValidWeaponPos(b)) {
            for (int i = 0; i < typeByEquipPos.size(); i++) {
                Byte b2 = (Byte) typeByEquipPos.elementAt(i);
                if (b2 != null && playerBag.isSameWeaponType(b2.byteValue()) >= 0) {
                    vector.addElement(b2);
                }
            }
            typeByEquipPos = vector;
        }
        Vector vector2 = new Vector();
        for (int i2 = 30; i2 <= playerBag.bagEnd; i2++) {
            Item item = playerBag.store[i2];
            if (item != null && !item.isNotOperate()) {
                for (int i3 = 0; i3 < typeByEquipPos.size(); i3++) {
                    if (item.type == ((Byte) typeByEquipPos.elementAt(i3)).byteValue() && Item.isValidEquipRequire(player, item, null)) {
                        vector2.addElement(item);
                    }
                }
            }
        }
        return vector2;
    }

    public static final void dismissTeam(int i) {
        Hashtable hashtable = otherModels;
        if (hashtable == null || myPlayer == null) {
            return;
        }
        Enumeration enumerationElements = hashtable.elements();
        while (enumerationElements.hasMoreElements()) {
            Model model = (Model) enumerationElements.nextElement();
            if (model != null && model.getLeaderID() == i) {
                model.clearMember();
                if (model.isTwoPeopleHouse() && model.getPlayerSprite() != null && GameSprite.isTwoPeopleSprite(model.getPlayerSprite().getnameID())) {
                    model.refreshWorldSprite();
                }
            }
        }
        if (i == myPlayer.getLeaderID()) {
            myPlayer.clearMember();
            if (myPlayer.isTwoPeopleHouse()) {
                myPlayer.refreshWorldSprite();
            }
            UIHandler.updateWorldIconPoint();
        }
    }

    public static boolean doEquipAction(Player player, Item item) {
        return doEquipAction(player, item, -1, null, null);
    }

    public static boolean doEquipAction(Player player, Item item, int i) {
        return doEquipAction(player, item, i, null, null);
    }

    public static boolean doEquipAction(Player player, Item item, int i, MyPet myPet, UIHandler uIHandler) {
        byte b;
        Message receiveMsg;
        MyPet myPetFromBytesMyPlayer;
        boolean z;
        int iEquipItem;
        Object obj;
        String str;
        if (player == null || player.bag == null || item == null) {
            return false;
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (!Item.isValidEquipRequire(player, item, stringBuffer)) {
            UIHandler.alertMessage(stringBuffer.toString());
            return false;
        }
        if (item.isPetType()) {
            b = 2;
        } else if (item.getItemSetID() != 0 || item.isNeedWaitForSkill()) {
            b = 9;
        } else {
            b = (item.isTimeItem() || item.isVipItem()) ? (byte) 20 : (byte) 0;
        }
        byte b2 = (byte) i;
        Message messageCreatePlayerBagMessage = MsgHandler.createPlayerBagMessage(b, (byte) 1, item, b2);
        if (b == 0) {
            MsgHandler.addSyncMessage(messageCreatePlayerBagMessage);
            z = false;
        } else {
            if (!MsgHandler.waitForRequest(messageCreatePlayerBagMessage) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
                return false;
            }
            byte b3 = receiveMsg.getByte();
            if (b3 != 2) {
                if (b3 == 9) {
                    player.fromItemSetData(receiveMsg);
                    player.fromSkillData(receiveMsg);
                }
                z = false;
            } else {
                MyPet myPet2 = (MyPet) player.getPet();
                Item item2 = player.bag.getItem(1);
                if (myPet2 != null && item2 != null) {
                    item2.reqLv = myPet2.getLevel();
                }
                if (myPet != null) {
                    MyPet.fromBytesDetail(receiveMsg, myPet);
                    myPetFromBytesMyPlayer = myPet;
                } else {
                    myPetFromBytesMyPlayer = MyPet.fromBytesMyPlayer(receiveMsg, player);
                }
                if (myPetFromBytesMyPlayer != null) {
                    myPetFromBytesMyPlayer.refreshWorldSprite();
                }
                player.setPet(myPetFromBytesMyPlayer);
                z = true;
            }
            b = b3;
        }
        if (i != -1) {
            iEquipItem = player.bag.equipItem(item.slotPos, new byte[]{b2});
        } else {
            iEquipItem = player.bag.equipItem(item.slotPos);
        }
        if (iEquipItem < 0) {
            if (item.type != 24) {
                str = GameText.STR_CANNOT_EQUIP_THIS;
            } else {
                str = "Không thể trang bị vật phẩm này!\n(Hãy trang bị 1 vũ khí đơn thủ, rồi trang bị tay phụ)";
            }
            UIHandler.alertMessage(GameText.getText(15), str, true);
            return false;
        }
        if (b != 2) {
            player.updateAndRefreshIcon();
        }
        if (uIHandler != null && z && (obj = uIHandler.getObj()) != null && (obj instanceof MyPet) && myPet.petItem != null) {
            myPet.petItem.slotPos = (short) 1;
            uIHandler.setObj(myPet);
        }
        player.checkHPMP();
        UIHandler.updateWorldPlayerInfoUI();
        UIHandler.updateWorldIconPoint();
        updateMyMoveSpeed();
        return true;
    }

    public static final boolean doDelEquipAction(Player player, Item item) {
        short sWaitForTwiceSureUI;
        if (!SafeLock.doSafeLockVerify() || item == null) {
            return false;
        }
        if (item.isNotOperate()) {
            UIHandler.alertMessage(GameText.STR_IN_SHOP_NO_DEL);
            return false;
        }
        short s = item.slotPos;
        if (PlayerBag.isValidEquipPos(s)) {
            if (item.isPetType()) {
                UIHandler.alertMessage(GameText.STR_DEL_PET, GameText.STR_PET_DEL_EQUIP);
            } else {
                UIHandler.alertMessage(GameText.STR_DEL_EQUIP, GameText.STR_EQUIP_DEL_EQUIP);
            }
            return false;
        }
        if (item.isPetType()) {
            sWaitForTwiceSureUI = UIHandler.waitForTwiceSureUI(GameText.getText(15), Utilities.manageString(GameText.STR_DEL_PET_ASK, item.getNameInfo()), 3);
        } else {
            sWaitForTwiceSureUI = UIHandler.waitForTwiceSureUI(GameText.getText(15), Utilities.manageString(GameText.STR_DEL_EQUIP_ASK, item.getNameInfo()), 3);
        }
        if (sWaitForTwiceSureUI == 20 || !MsgHandler.waitForRequest(MsgHandler.createPlayerBagMessage((byte) 20, (byte) 4, item, (short) -1))) {
            return false;
        }
        player.bag.removeItem(s);
        player.checkHPMP();
        return true;
    }

    public static final boolean doVIPSellEquipAction(Player player, Item item) {
        return doVIPSellEquipAction(player, item, item.quantity);
    }

    public static final boolean doVIPSellEquipAction(Player player, Item item, short s) {
        PlayerBag playerBag;
        if (!SafeLock.doSafeLockVerify() || (playerBag = player.bag) == null || item == null) {
            return false;
        }
        if (item.isNotOperate()) {
            UIHandler.alertMessage(GameText.STR_IN_SHOP_NO_DEL);
            return false;
        }
        if (PlayerBag.isValidEquipPos(item.slotPos)) {
            UIHandler.alertMessage(GameText.STR_VIP_SELL_EQUIP, GameText.STR_VIP_SELL_EQUIP_INFO);
            return false;
        }
        if (UIHandler.waitForTwiceSureUI(GameText.getText(15), Utilities.manageString(GameText.STR_VIP_SELL_EQUIP_ASK, item.getNameInfo()), 3) == 20 || !MsgHandler.waitForRequest(MsgHandler.createItemShopSell((short) 3, item.id, item.slotPos, (byte) s))) {
            return false;
        }
        playerBag.removeBagItemByPos(item.slotPos, s);
        StringBuilder sb = new StringBuilder(GameText.STR_SHOPITEM_SELL_SUCCESS);
        sb.append(item.getNameInfo());
        sb.append(GameText.getText(64));
        sb.append((int) s);
        sb.append(Utilities.manageString(GameText.STR_GET_MONEY3, (item.price * s) + ""));
        UIHandler.alertMessage(sb.toString());
        player.checkHPMP();
        return true;
    }

    public static boolean doUnEquipAction(Player player, Item item) {
        return doUnEquipAction(player, item, null, null);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x006e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0071  */
    public static boolean doUnEquipAction(Player player, Item item, MyPet myPet, UIHandler uIHandler) {
        byte b;
        Message receiveMsg;
        char c;
        Object obj;
        short s = 0;
        if (player == null || player.bag == null || item == null || item.isNotOperate()) {
            return false;
        }
        if (item.isPetType()) {
            b = 3;
        } else {
            b = item.isNeedWaitForSkill() ? (byte) 17 : (byte) 0;
        }
        Message messageCreatePlayerBagMessage = MsgHandler.createPlayerBagMessage(b, (byte) 2, item, (short) -1);
        if (b == 0) {
            MsgHandler.addSyncMessage(messageCreatePlayerBagMessage);
        } else {
            if (!MsgHandler.waitForRequest(messageCreatePlayerBagMessage) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
                return false;
            }
            byte b2 = receiveMsg.getByte();
            if (b2 != 3) {
                if (b2 == 17) {
                    player.fromSkillData(receiveMsg);
                }
                b = b2;
            } else {
                short s2 = receiveMsg.getShort();
                player.setPet(null);
                if (myPet != null) {
                    item.reqLv = myPet.getLevel();
                }
                s = s2;
                b = b2;
                c = 1;
            }
            if (player.bag.unequipItem(item) < 0) {
                return false;
            }
            if (b != 3) {
                player.updateAndRefreshIcon();
            }
            if (uIHandler != null && c != 0 && (obj = uIHandler.getObj()) != null && (obj instanceof MyPet)) {
                myPet.petItem.slotPos = s;
                uIHandler.setObj(myPet);
            }
            player.checkHPMP();
            UIHandler.updateWorldPlayerInfoUI();
            UIHandler.updateWorldIconPoint();
            updateMyMoveSpeed();
            return true;
        }
        c = s;
        if (player.bag.unequipItem(item) < 0) {
            return false;
        }
        if (b != 3) {
            player.updateAndRefreshIcon();
        }
        if (uIHandler != null) {
            myPet.petItem.slotPos = s;
            uIHandler.setObj(myPet);
        }
        player.checkHPMP();
        UIHandler.updateWorldPlayerInfoUI();
        UIHandler.updateWorldIconPoint();
        updateMyMoveSpeed();
        return true;
    }

    public static boolean doWorldIdentifyItemSelect(UIHandler uIHandler, Player player, Item item) {
        if (!SafeLock.doSafeLockVerify() || player == null || player.bag == null || item == null || !item.isIdentifyItem()) {
            return false;
        }
        if (item.isEquited()) {
            UIHandler.alertMessage(GameText.STR_UNEQUIP_INDENTIFY);
            return false;
        }
        if (item.isNotOperate()) {
            UIHandler.alertMessage(GameText.STR_IN_SHOP_NO_USE);
            return false;
        }
        UIHandler uIHandlerCreateAreaMessageWin = UIHandler.createAreaMessageWin(null, null, null, UIAction.getUIActionInstance(), UIDefine.SUB_TYPE_IDENTIFY_SELECT, uIHandler);
        UIObject uIObj = UIObject.getUIObj(uIHandlerCreateAreaMessageWin);
        uIObj.setItem(item);
        uIObj.setPlayer(player);
        Vector vector = new Vector();
        vector.addElement(GameText.getText(4));
        vector.addElement(GameText2.STR_EQ_IDENTIFY_COMMON);
        if (item.isUpgradeItem) {
            vector.addElement(GameText2.STR_EQ_IDENTIFY_UPGRADE);
        }
        UIHandler.updateAreaMessageWindowInfo(uIHandlerCreateAreaMessageWin, item.getDesc(player), Tool.getStringArrayByVector(vector), item);
        return true;
    }

    public static boolean doWorldIdentifyItemAction(UIHandler uIHandler, Player player, Item item, UIHandler uIHandler2, boolean z) {
        PlayerBag playerBag;
        Message messageCreatePlayerBagMessage;
        Message receiveMsg;
        byte b;
        String strManageString;
        Item itemClone;
        String str;
        String strManageString2;
        if (!SafeLock.doSafeLockVerify() || player == null || (playerBag = player.bag) == null || item == null || !item.isIdentifyItem()) {
            return false;
        }
        if (item.isEquited()) {
            UIHandler.alertMessage(GameText.STR_UNEQUIP_INDENTIFY);
            return false;
        }
        if (item.isNotOperate()) {
            UIHandler.alertMessage(GameText.STR_IN_SHOP_NO_USE);
            return false;
        }
        short s = item.slotPos;
        boolean zIsStatusFlag = uIHandler != null ? uIHandler.isStatusFlag(524288) : false;
        if (z) {
            messageCreatePlayerBagMessage = new Message(12040);
        } else {
            messageCreatePlayerBagMessage = MsgHandler.createPlayerBagMessage((byte) 5, (byte) 5, item, (short) -1, zIsStatusFlag);
        }
        if (messageCreatePlayerBagMessage == null || !MsgHandler.waitForRequest(messageCreatePlayerBagMessage) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        if (z && receiveMsg.getByte() < 0) {
            UIHandler.alertMessage(receiveMsg.getString());
            return false;
        }
        String str2 = "";
        if (receiveMsg.getByte() != 5) {
            b = 0;
            itemClone = null;
            str = "";
        } else {
            b = receiveMsg.getByte();
            byte b2 = receiveMsg.getByte();
            if (b2 != 0) {
                short s2 = receiveMsg.getShort();
                receiveMsg.getInt();
                playerBag.removeBagItemByPos(s2, b2);
            }
            int identifyScrollNum = playerBag.getIdentifyScrollNum();
            int highIdentifyScrollNum = playerBag.getHighIdentifyScrollNum();
            int upgradeIdentifyScrollNum = playerBag.getUpgradeIdentifyScrollNum();
            if (zIsStatusFlag) {
                strManageString = Utilities.manageString(GameText2.STR_EQ_INDENTIFY_UPGRADE_RESIDUE, upgradeIdentifyScrollNum + "");
            } else {
                strManageString = Utilities.manageString(GameText2.STR_EQUIP_INDENTIFY_LOW_RESIDUE, new String[]{identifyScrollNum + "", highIdentifyScrollNum + ""});
            }
            String str3 = strManageString;
            if (b == 1) {
                Item itemFromBytes = Item.fromBytes(receiveMsg);
                strManageString2 = Utilities.manageString(GameText.STR_INDENTIFY_RESULT_NEW_ASK, itemFromBytes.getNameInfo(false) + "\n" + itemFromBytes.getDesc(player));
                if (zIsStatusFlag) {
                    if (receiveMsg.getBoolean()) {
                        Item.oldFromIdentifyUpgradePowerBytes(itemFromBytes, receiveMsg);
                    }
                    if (receiveMsg.getBoolean()) {
                        Item.fromIdentifyUpgradePowerBytes(item, receiveMsg);
                    }
                } else if (receiveMsg.getBoolean()) {
                    Item.fromIdentify1PowerBytes(itemFromBytes, receiveMsg);
                    Item.fromIdentify1PowerBytes(item, receiveMsg);
                }
                itemClone = itemFromBytes;
            } else {
                byte b3 = 3;
                if (b == 2) {
                    receiveMsg.getShort();
                    receiveMsg.getInt();
                    itemClone = item.m427clone();
                    if (zIsStatusFlag) {
                        item.setVarItemDataTo(itemClone);
                        if (receiveMsg.getBoolean()) {
                            Item.oldFromIdentifyUpgradePowerBytes(itemClone, receiveMsg);
                        }
                        if (receiveMsg.getBoolean()) {
                            Item.newFromIdentify2PowerBytes2(item, receiveMsg);
                        }
                    } else {
                        Item.fromIdentify2PowerBytes1(itemClone, receiveMsg, receiveMsg.getBoolean());
                        item.setVarItemDataTo(itemClone);
                        if (receiveMsg.getBoolean()) {
                            Item.fromIdentify2PowerBytes2(item, receiveMsg);
                            itemClone.powerValue3 = item.powerValue3;
                            itemClone.powerValue3add = item.powerValue3add;
                        }
                        b3 = 1;
                    }
                    strManageString2 = PowerString.makeColorString(GameText.STR_INDENTIFY_RESULT_RESULT, 65280) + "\n" + Item.getEquipCompareDesc(itemClone, item, b3);
                    itemClone.setItemPowerDataTo(item);
                } else {
                    receiveMsg.getShort();
                    receiveMsg.getInt();
                    Item itemClone2 = item.m427clone();
                    if (zIsStatusFlag) {
                        item.setVarItemDataTo(itemClone2);
                        if (receiveMsg.getBoolean()) {
                            Item.oldFromIdentifyUpgradePowerBytes(item, receiveMsg);
                        }
                        Item.newFromIdentifyUpgradePowerBytes(itemClone2, receiveMsg);
                    } else {
                        boolean z2 = receiveMsg.getBoolean();
                        Item.fromIdentify3PowerBytes1(itemClone2, receiveMsg, z2);
                        item.setVarItemDataTo(itemClone2);
                        if (z2) {
                            Item.fromIdentify3PowerBytes2(item, receiveMsg);
                            itemClone2.powerValue3 = item.powerValue3;
                            itemClone2.powerValue3add = item.powerValue3add;
                        }
                        b3 = 1;
                    }
                    String strManageString3 = Utilities.manageString(GameText.STR_INDENTIFY_RESULT_NEW_ASK, Item.getEquipCompareDesc(itemClone2, item, b3));
                    b = b;
                    itemClone = itemClone2;
                    str = str3;
                    str2 = strManageString3;
                }
            }
            str2 = strManageString2;
            str = str3;
        }
        UIHandler.updateWorldPlayerInfoUI();
        if (uIHandler != null) {
            uIHandler.notifyLayerAction(50);
        }
        UIHandler.updateIdentifyMessageUI(uIHandler, item, player, uIHandler2, itemClone, b, str + str2);
        return true;
    }

    public static boolean doWorldUseItemAction(Player player, Item item, boolean z) {
        return doWorldUseItemAction(player, item, z, null, null);
    }

    public static boolean doWorldUseItemAction(Player player, Item item, boolean z, Item item2, MyPet myPet) {
        return doWorldUseItemAction(player, item, z, item2, myPet, 1, false);
    }

    /* JADX WARN: Code duplicated, block: B:219:0x0436  */
    /* JADX WARN: Code duplicated, block: B:221:0x043c  */
    /* JADX WARN: Code duplicated, block: B:223:0x0448  */
    /* JADX WARN: Code duplicated, block: B:225:0x044e  */
    /* JADX WARN: Code duplicated, block: B:227:0x0458  */
    /* JADX WARN: Code duplicated, block: B:229:0x0461  */
    /* JADX WARN: Code duplicated, block: B:231:0x0467 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:232:0x0469  */
    /* JADX WARN: Code duplicated, block: B:233:0x0485  */
    /* JADX WARN: Code duplicated, block: B:235:0x0497  */
    /* JADX WARN: Code duplicated, block: B:237:0x049f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:238:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:239:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:241:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:243:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:244:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:248:0x0509  */
    /* JADX WARN: Instruction removed from duplicated block: B:232:0x0469, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:238:0x04a1, please report this as an issue */
    public static boolean doWorldUseItemAction(Player player, Item item, boolean z, Item item2, MyPet myPet, int i, boolean z2) {
        PlayerBag playerBag;
        byte b;
        short s;
        MyPet myPet2;
        byte b2;
        Message messageCreatePlayerBagMessage;
        Message receiveMsg;
        boolean z3;
        int iRepairEquip;
        String string;
        String strManageString;
        String strManageString2;
        String string2;
        Item item3 = item2;
        boolean z4 = false;
        if (player == null) {
            return false;
        }
        if ((!SafeLock.isAbleToAddHPMP(item) && !SafeLock.doSafeLockVerify()) || (playerBag = player.bag) == null || item == null) {
            return false;
        }
        if (item.isNotOperate()) {
            UIHandler.alertMessage(GameText.STR_IN_SHOP_NO_USE);
            return false;
        }
        short s2 = item.slotPos;
        Item bagItemBySlotPos = playerBag.getBagItemBySlotPos(s2);
        if (bagItemBySlotPos == null) {
            return false;
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (!Item.isValidEquipRequire(player, bagItemBySlotPos, stringBuffer)) {
            UIHandler.alertMessage(GameText.getText(14), stringBuffer.toString(), false);
            return false;
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        if (!bagItemBySlotPos.isCanUse(1)) {
            UIHandler.alertMessage(GameText.getText(14), GameText.STR_CANNOT_USE_IN_WORD, false);
            return false;
        }
        if (item.isChangeNameItem()) {
            return doModifyActorName(false, s2);
        }
        byte b3 = 15;
        if (Define.isChangeJobItem(item.id)) {
            if (UIHandler.waitForTwiceSureUI(GameText.getText(15), Utilities.manageString(GameText.STR_PLAYER_CHANGE_JOB_ASK, PowerString.makeColorString(item.name, 16711680)), 3) != 10) {
                return false;
            }
            if (!doChangeJobCheck()) {
                UIHandler.alertMessage(GameText.STR_PLAYER_CHANGE_JOB_ERROR);
                return false;
            }
        }
        if (Define.isChangeJobItem(item.id)) {
            b3 = 18;
        } else if (item.isPetEgg()) {
            b3 = 1;
        } else if (item.isChestItem()) {
            b3 = 4;
        } else {
            if (item.isCountryBook()) {
                b = 8;
            } else if (item.isOpenStoreItem()) {
                b3 = 10;
            } else if (item.isPetAddSkill()) {
                b3 = 19;
            } else if (item.isPetAgeItem()) {
                b3 = 14;
            } else if (item.isPetResetItem()) {
                b3 = 13;
            } else if (item.isPetExpItem()) {
                b = 12;
            } else if (item.isPlayerExpItem()) {
                b = 11;
            } else if (!item.isRepairItem()) {
                if (item.isTitleItem()) {
                    b = 16;
                } else if (item.isChangeSexItem()) {
                    b = 21;
                } else if (item.isCpPointAddItem()) {
                    b = 22;
                } else if (item.isSpPointAddItem()) {
                    b = 23;
                } else if (item.isProsperityDegreePointAddItem()) {
                    b = 24;
                } else if (item.isSkillPlayerItem()) {
                    b = 25;
                } else if (item.isSkillPetItem()) {
                    b = 26;
                } else {
                    b3 = (GameCanvas.gStage == 53 || GameCanvas.gStage == 51 || GameCanvas.gStage == 62 || GameCanvas.isEscortStatus() || item.isTimeItem() || item.isVipItem() || GameCanvas.isSkyArenaStatus()) ? (byte) 20 : (byte) 0;
                }
            }
            b3 = b;
        }
        short s3 = item3 != null ? item3.slotPos : (short) -1;
        if (item.isPetCanUseItem() && s3 == -1) {
            item3 = player.bag.getItem(1);
            myPet2 = (MyPet) player.getPet();
            if (item3 == null || myPet2 == null) {
                UIHandler.alertMessage(GameText.STR_PET_NOT_SET_FIGHT);
                return false;
            }
            s = item3.slotPos;
        } else {
            s = s3;
            myPet2 = myPet;
        }
        short s4 = s;
        if (myPet2 != null) {
            if (myPet2.getLevel() > 1 && item.isPetResetItem()) {
                if (UIHandler.waitForTwiceSureUI(GameText.STR_ITEM_SHOW, Utilities.manageString(GameText.STR_PET_ITEM_RESET_ASK, ((int) myPet2.getLevel()) + ""), 3) == 20) {
                    return false;
                }
            }
            z4 = false;
        }
        if (item.isChangeSexItem() && UIHandler.waitForTwiceSureUI(GameText.STR_ITEM_SHOW, GameText2.STR_CHANGE_SEX_INFO, 3) == 20) {
            return z4;
        }
        if ((item.isChangeSexItem() || item.isCpPointAddItem() || item.isSpPointAddItem() || item.isProsperityDegreePointAddItem() || item.isSkillPlayerItem() || item.isSkillPetItem()) && UIHandler.waitForTwiceSureUI(GameText.STR_ITEM_SHOW, Utilities.manageString(GameText2.STR_USE_ITEM_ASK, PowerString.makeColorString(item.name, 16777215)), 3) == 20) {
            return false;
        }
        if (z2) {
            messageCreatePlayerBagMessage = MsgHandler.createPlayerBagMessage(b3, (byte) 8, item, s4, false, i);
            b2 = b3;
        } else {
            b2 = b3;
            messageCreatePlayerBagMessage = MsgHandler.createPlayerBagMessage(b2, (byte) 3, item, s4);
        }
        if (b2 == 0) {
            MsgHandler.addSyncMessage(messageCreatePlayerBagMessage);
            z3 = true;
            if (playerBag.removeBagItemByPos(s2, i) != 1) {
                return false;
            }
        } else {
            if (!MsgHandler.waitForRequest(messageCreatePlayerBagMessage) || (receiveMsg = MsgHandler.getReceiveMsg()) == null || playerBag.removeBagItemByPos(s2, i) != 1) {
                return false;
            }
            byte b4 = receiveMsg.getByte();
            if (b4 == 1 || b4 == 4) {
                byte b5 = receiveMsg.getByte();
                if (b5 != 0) {
                    short s5 = receiveMsg.getShort();
                    receiveMsg.getInt();
                    playerBag.removeBagItemByPos(s5, b5);
                }
                MsgHandler.processAddItemMsg(receiveMsg, 2);
                stringBuffer2.append(receiveMsg.getMsgInfo());
                z3 = true;
                if (b4 == 1) {
                    doQuickEquipPet(player);
                }
            } else {
                if (b4 == 18) {
                    MsgHandler.processDataPlayerDetail(receiveMsg, player);
                    player.skillList = MsgHandler.processDataPlayerSkillMsg(receiveMsg, true);
                    setModelSetting(player, 16384, true);
                    UIHandler.alertMessage(Utilities.manageString(GameText.STR_PLAYER_CHANGE_SUCCEE, Define.getJobString(player.getJob())));
                } else if (b4 == 19) {
                    doPetAddSkill(player, myPet2, receiveMsg, playerBag, bagItemBySlotPos, item, item3);
                } else {
                    switch (b4) {
                        case 10:
                            player.numStroe = receiveMsg.getByte();
                            break;
                        case 11:
                            MsgHandler.processUpLevelMsg(receiveMsg, player, stringBuffer2);
                            break;
                        case 12:
                            MsgHandler.parsePetReward(receiveMsg, myPet2, stringBuffer2);
                            Item.fromBytes(item3, receiveMsg);
                            break;
                        case 13:
                            MyPet myPet3 = myPet2;
                            String strDogetResetItemInfo = dogetResetItemInfo(myPet3.grow);
                            String strDogetResetItemInfo2 = dogetResetItemInfo(myPet3.compre);
                            Item.fromBytes(item3, receiveMsg);
                            MyPet.fromBytesDetail(receiveMsg, myPet3);
                            String strDogetResetItemInfo3 = dogetResetItemInfo(myPet3.grow);
                            String strDogetResetItemInfo4 = dogetResetItemInfo(myPet3.compre);
                            int itemNumByID = playerBag.getItemNumByID(40004);
                            StringBuilder sb = new StringBuilder();
                            sb.append(Utilities.manageString(GameText.STR_PET_RESET_NUM, itemNumByID + r1));
                            sb.append("\n");
                            String string3 = sb.toString();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(string3);
                            sb2.append(Utilities.manageString(GameText.STR_PET_RESET_ITEM_GROW, strDogetResetItemInfo + " --> " + strDogetResetItemInfo3));
                            sb2.append("\n");
                            String string4 = sb2.toString();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(string4);
                            sb3.append(Utilities.manageString(GameText.STR_PET_RESET_ITME_COMPRE, strDogetResetItemInfo2 + " --> " + strDogetResetItemInfo4));
                            sb3.append("\n");
                            String string5 = sb3.toString();
                            if (item.id == 40004) {
                                doPetUseResetItemMenu(player, myPet3, item3, string5);
                            }
                            break;
                        case 14:
                            MyPet myPet4 = myPet2;
                            if (myPet4 != null) {
                                myPet4.ageTime = receiveMsg.getLong() + System.currentTimeMillis();
                                UIHandler.alertMessage(GameText.STR_PET_RESET_AGE_INFO);
                            }
                            break;
                        case 15:
                            iRepairEquip = PlayerBag.repairEquip(myPlayer, (short) -1, false);
                            string = r1;
                            z3 = true;
                            break;
                        case 16:
                            string = receiveMsg.getString();
                            z3 = true;
                            iRepairEquip = 0;
                            break;
                        default:
                            switch (b4) {
                                case 21:
                                    long j = receiveMsg.getLong();
                                    long j2 = receiveMsg.getLong();
                                    long j3 = receiveMsg.getLong();
                                    byte b6 = receiveMsg.getByte();
                                    String string6 = receiveMsg.getString();
                                    player.setIcon1(j);
                                    player.setIcon2(j2);
                                    player.setIcon3(j3);
                                    player.setSex(b6);
                                    player.refreshPlayerAllSprite();
                                    UIHandler.alertMessage(string6);
                                    break;
                                case 22:
                                    short s6 = receiveMsg.getShort();
                                    String string7 = receiveMsg.getString();
                                    player.cp = s6;
                                    UIHandler.alertMessage(string7);
                                    break;
                                case 23:
                                    int i2 = receiveMsg.getInt();
                                    String string8 = receiveMsg.getString();
                                    player.sp = i2;
                                    UIHandler.alertMessage(string8);
                                    break;
                                case 24:
                                    receiveMsg.getInt();
                                    UIHandler.alertMessage(receiveMsg.getString());
                                    break;
                                case 25:
                                    UIHandler.alertMessage(receiveMsg.getString());
                                    break;
                                case 26:
                                    UIHandler.alertMessage(receiveMsg.getString());
                                    break;
                            }
                            break;
                    }
                    bagItemBySlotPos.usePower(player);
                    if (z == z3) {
                        if (item.isPetEgg()) {
                            UIHandler.alertMessage(GameText.STR_PET_EGG, stringBuffer2.toString());
                        } else if (item.isChestItem()) {
                            string2 = stringBuffer2.toString();
                            if (Tool.isNullText(string2)) {
                                string2 = GameText.STR_BOX_NULL;
                            }
                            UIHandler.alertMessage(GameText.STR_OPEN_BOX_GET, string2);
                        } else if (item.isRepairItem()) {
                            if (iRepairEquip > 0) {
                                strManageString2 = Utilities.manageString(GameText.STR_ITEM_USE_SAVE, iRepairEquip + Model.getMoneyText(13));
                            } else {
                                strManageString2 = "。";
                            }
                            UIHandler.alertMessage(GameText.STR_REPAIR_EQUIP, Utilities.manageString(GameText.STR_REPAIR_EQUIP_SUCCESS, strManageString2));
                            UIHandler.updateWorldIconPoint();
                        } else if (item.isCountryBook()) {
                            if (i > 0) {
                                strManageString = Utilities.manageString(GameText2.STR_USE_ITEM_COUNTRY_BOOK_BY_ONE_KEY, new String[]{i + r1, (i * 100) + r1});
                            } else {
                                strManageString = GameText.STR_USE_ITEM_COUNTRY_BOOK;
                            }
                            UIHandler.alertMessage(GameText.STR_USE_SUCCESS, strManageString);
                        } else if (item.isTitleItem()) {
                            UIHandler.alertMessage(GameText.STR_USE_SUCCESS, Utilities.manageString(GameText.STR_USE_ITEM_TITLE_INFO, string));
                        } else if (!z2 && item.isCanUseByOneKeyItem()) {
                            z3 = true;
                            UIHandler.alertMessage(GameText.STR_USE_SUCCESS, bagItemBySlotPos.getPowerDesc() + "X" + i, true);
                        } else {
                            z3 = true;
                            UIHandler.alertMessage(GameText.STR_USE_SUCCESS, bagItemBySlotPos.getPowerDesc(), true);
                        }
                        z3 = true;
                    }
                    UIHandler.updateWorldPlayerInfoUI();
                    return z3;
                }
                z3 = true;
            }
        }
        string = "";
        iRepairEquip = 0;
        bagItemBySlotPos.usePower(player);
        if (z == z3) {
            if (item.isPetEgg()) {
                UIHandler.alertMessage(GameText.STR_PET_EGG, stringBuffer2.toString());
            } else if (item.isChestItem()) {
                string2 = stringBuffer2.toString();
                if (Tool.isNullText(string2)) {
                    string2 = GameText.STR_BOX_NULL;
                }
                UIHandler.alertMessage(GameText.STR_OPEN_BOX_GET, string2);
            } else if (item.isRepairItem()) {
                if (iRepairEquip > 0) {
                    strManageString2 = Utilities.manageString(GameText.STR_ITEM_USE_SAVE, iRepairEquip + Model.getMoneyText(13));
                } else {
                    strManageString2 = "。";
                }
                UIHandler.alertMessage(GameText.STR_REPAIR_EQUIP, Utilities.manageString(GameText.STR_REPAIR_EQUIP_SUCCESS, strManageString2));
                UIHandler.updateWorldIconPoint();
            } else if (item.isCountryBook()) {
                if (i > 0) {
                    strManageString = Utilities.manageString(GameText2.STR_USE_ITEM_COUNTRY_BOOK_BY_ONE_KEY, new String[]{i + r1, (i * 100) + r1});
                } else {
                    strManageString = GameText.STR_USE_ITEM_COUNTRY_BOOK;
                }
                UIHandler.alertMessage(GameText.STR_USE_SUCCESS, strManageString);
            } else if (item.isTitleItem()) {
                UIHandler.alertMessage(GameText.STR_USE_SUCCESS, Utilities.manageString(GameText.STR_USE_ITEM_TITLE_INFO, string));
            } else if (z2) {
                z3 = true;
                UIHandler.alertMessage(GameText.STR_USE_SUCCESS, bagItemBySlotPos.getPowerDesc(), true);
            } else {
                z3 = true;
                UIHandler.alertMessage(GameText.STR_USE_SUCCESS, bagItemBySlotPos.getPowerDesc(), true);
            }
            z3 = true;
        }
        UIHandler.updateWorldPlayerInfoUI();
        return z3;
    }

    public static String dogetResetItemInfo(int i) {
        int i2 = i / 2;
        if (i2 < 10) {
            return "☆";
        }
        if (i2 >= 10 && i2 < 15) {
            return "★";
        }
        if (i2 >= 15 && i2 < 20) {
            return "★☆";
        }
        if (i2 >= 20 && i2 < 25) {
            return "★★";
        }
        if (i2 >= 25 && i2 < 30) {
            return "★★☆";
        }
        if (i2 >= 30 && i2 < 35) {
            return "★★★";
        }
        if (i2 >= 35 && i2 < 40) {
            return "★★★☆ ";
        }
        if (i2 >= 40 && i2 < 45) {
            return "★★★★ ";
        }
        if (i2 >= 45 && i2 < 50) {
            return "★★★★☆";
        }
        if (i2 < 50) {
            return "";
        }
        return "★★★★★";
    }

    public static void doPetUseResetItemMenu(Player player, MyPet myPet, Item item, String str) {
        PlayerBag playerBag;
        if (player == null || myPet == null || item == null || (playerBag = player.bag) == null) {
            return;
        }
        playerBag.getPetItemAddSkillList();
        int itemNumByID = playerBag.getItemNumByID(40004);
        Vector vector = new Vector();
        vector.addElement(GameText.getText(4));
        if (itemNumByID > 0) {
            vector.addElement(GameText.STR_PET_RESET_ITEM_USE);
        }
        UIHandler.closeUIByType(35, 3);
        UIHandler uIByType = UIHandler.getUIByType(15, 48);
        if (uIByType != null) {
            UIHandler.updateAreaMessageWindowInfo(uIByType, str, Tool.getStringArrayByVector(vector), new Object[]{myPet, item});
        } else {
            UIHandler.createAreaMessageWin(str, Tool.getStringArrayByVector(vector), new Object[]{myPet, item}, UIAction.getUIActionInstance(), (byte) 48, null);
        }
    }

    public static void doPetUseResetItemMenuSelect(MyPet myPet, Item item, String str) {
        PlayerBag playerBag;
        UIHandler uIByType;
        if (myPet == null || item == null || (playerBag = myPlayer.bag) == null) {
            return;
        }
        int itemNumByID = playerBag.getItemNumByID(40004);
        if (!str.equals(GameText.STR_PET_RESET_ITEM_USE) || itemNumByID <= 0) {
            return;
        }
        if (!doWorldUseItemAction(myPlayer, (Item) playerBag.getPetItemReset1().elementAt(0), true, item, myPet) || (uIByType = UIHandler.getUIByType(52)) == null) {
            return;
        }
        PlayerInfoUIAction.updatePlayerBaseUI(uIByType, myPet, true, true, false);
    }

    public static void doPetAddSkill(Player player, MyPet myPet, Message message, PlayerBag playerBag, Item item, Item item2, Item item3) {
        if (player == null || message == null || myPet == null || playerBag == null || item == null || item2 == null) {
            return;
        }
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        StringBuffer stringBuffer = new StringBuffer();
        StringBuilder sb = new StringBuilder();
        sb.append(Utilities.manageString(GameText.STR_PET_ADD_SKILL_NUM, playerBag.getItemNumByID(item.id) + ""));
        sb.append("\n");
        stringBuffer.append(sb.toString());
        byte b = message.getByte();
        boolean z = true;
        for (int i = 0; i < b; i++) {
            short s = message.getShort();
            if (s != -1) {
                z = false;
            }
            if (myPet.getSkillByID(s) != null) {
                vector.addElement(myPet.getSkillByID(s));
            }
        }
        byte b2 = message.getByte();
        for (int i2 = 0; i2 < b2; i2++) {
            vector2.addElement(Skill.fromBytes(message));
        }
        if (z) {
            StringBuffer stringBuffer2 = new StringBuffer();
            for (int i3 = 0; i3 < vector2.size(); i3++) {
                Skill skill = (Skill) vector2.elementAt(i3);
                if (skill != null) {
                    stringBuffer2.append(skill.getName() + "\n");
                    myPet.skillList.addElement(skill);
                }
            }
            doPetAddSkillMenu2(stringBuffer2.toString(), myPet, item3);
            return;
        }
        stringBuffer.append(getPetAddSkillInfo(vector, vector2, z));
        doPetAddSkillMenu(item2, stringBuffer.toString(), player, myPet, vector, vector2, item3);
    }

    public static String getPetAddSkillInfo(Vector vector, Vector vector2, boolean z) {
        String string;
        String string2;
        Skill[] skillArr = new Skill[vector2.size()];
        Skill[] skillArr2 = new Skill[vector2.size()];
        int[] iArr = new int[vector2.size()];
        StringBuffer stringBuffer = new StringBuffer();
        int i = 0;
        if (z) {
            while (i < vector2.size()) {
                Skill skill = (Skill) vector2.elementAt(i);
                if (skill != null) {
                    stringBuffer.append(" -  -->" + skill.name + "\n");
                }
                i++;
            }
            return stringBuffer.toString();
        }
        for (int i2 = 0; i2 < vector2.size(); i2++) {
            skillArr[i2] = (Skill) vector.elementAt(i2);
            skillArr2[i2] = (Skill) vector2.elementAt(i2);
            iArr[i2] = 16776960;
        }
        for (int i3 = 0; i3 < vector2.size(); i3++) {
            for (int i4 = 0; i4 < vector2.size(); i4++) {
                if (skillArr[i3].id == skillArr2[i4].id) {
                    if (skillArr[i3].level > skillArr2[i4].level) {
                        iArr[i3] = 16711680;
                    } else if (skillArr[i3].level < skillArr2[i4].level) {
                        iArr[i3] = 65280;
                    }
                    Skill skill2 = skillArr2[i3];
                    skillArr2[i3] = skillArr2[i4];
                    skillArr2[i4] = skill2;
                }
            }
        }
        while (i < vector2.size()) {
            if (skillArr[i] != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(skillArr[i].name);
                sb.append("(");
                sb.append(Utilities.manageString(GameText.getText(177), ((int) skillArr[i].level) + ""));
                sb.append(")");
                string = sb.toString();
            } else {
                string = " - ";
            }
            if (skillArr2[i] != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(skillArr2[i].name);
                sb2.append("(");
                sb2.append(Utilities.manageString(GameText.getText(177), ((int) skillArr2[i].level) + ""));
                sb2.append(")");
                string2 = sb2.toString();
            } else {
                string2 = "-";
            }
            stringBuffer.append(string + " --> " + PowerString.makeColorString(string2, iArr[i]) + "\n");
            i++;
        }
        return stringBuffer.toString();
    }

    public static void doPetAddSkillMenu(Item item, String str, Player player, Player player2, Vector vector, Vector vector2, Item item2) {
        PlayerBag playerBag;
        if (player == null || player2 == null || item2 == null || (playerBag = player.bag) == null) {
            return;
        }
        playerBag.getPetItemAddSkillList();
        int itemNumByID = playerBag.getItemNumByID(Define.ITEM_ID_PET_ADD_SKILL);
        Vector vector3 = new Vector();
        vector3.addElement(GameText.getText(4));
        if (itemNumByID > 0) {
            vector3.addElement(GameText.STR_PET_ADD_SKILL_USE);
        }
        vector3.addElement(GameText.STR_PET_ADD_SKILL_ASK);
        UIHandler.closeUIByType(35, 1);
        UIHandler.closeUIByType(35, 4);
        UIHandler uIByType = UIHandler.getUIByType(15, 45);
        String str2 = str + "\n/cff0000Đồng ý thay đổi kĩ năng không?/p\n(Tiếp tục dùng Đá Tiềm Năng trân thú thay đổi kĩ năng cũ.)";
        if (uIByType != null) {
            UIHandler.updateAreaMessageWindowInfo(uIByType, str2, Tool.getStringArrayByVector(vector3), new Object[]{item, player2, vector, vector2, item2});
        } else {
            UIHandler.createAreaMessageWin(str2, Tool.getStringArrayByVector(vector3), new Object[]{item, player2, vector, vector2, item2}, UIAction.getUIActionInstance(), (byte) 45, null);
        }
    }

    public static void doSelectPetAddSkillMenu(Item item, String str, UIHandler uIHandler, MyPet myPet, Vector vector, Vector vector2, Item item2) {
        PlayerBag playerBag;
        Player player = myPlayer;
        if (myPet == null || player == null || (playerBag = player.bag) == null) {
            return;
        }
        int itemNumByID = playerBag.getItemNumByID(Define.ITEM_ID_PET_ADD_SKILL);
        Message message = new Message(12022);
        if (str.endsWith(GameText.STR_PET_ADD_SKILL_ASK)) {
            message.putByte((byte) myPet.getId());
            message.putBoolean(true);
            if (MsgHandler.waitForRequest(message)) {
                if (itemNumByID <= 0) {
                    uIHandler.close();
                }
                StringBuffer stringBuffer = new StringBuffer();
                for (int i = 0; i < vector.size(); i++) {
                    Skill skill = (Skill) vector.elementAt(i);
                    if (skill != null) {
                        myPet.removeSkillSure(skill);
                    }
                }
                for (int i2 = 0; i2 < vector2.size(); i2++) {
                    Skill skill2 = (Skill) vector2.elementAt(i2);
                    if (skill2 != null) {
                        stringBuffer.append(skill2.getName() + "\n");
                        myPet.skillList.addElement(skill2);
                    }
                }
                uIHandler.close();
                doPetAddSkillMenu2(stringBuffer.toString(), myPet, item2);
                return;
            }
            return;
        }
        if (!str.equals(GameText.STR_PET_ADD_SKILL_USE)) {
            uIHandler.close();
        } else if (itemNumByID > 0) {
            doWorldUseItemAction(myPlayer, (Item) playerBag.getPetItemAddSkillList().elementAt(0), true, item2, myPet);
        }
    }

    public static void doPetAddSkillMenu2(String str, MyPet myPet, Item item) {
        int myBagPetItemAddSkillNum = PlayerBag.getMyBagPetItemAddSkillNum();
        Vector vector = new Vector();
        vector.addElement(GameText.getText(4));
        if (myBagPetItemAddSkillNum >= 0) {
            if (myBagPetItemAddSkillNum > 0) {
                vector.addElement(GameText.STR_PET_ADD_SKILL_USE);
            }
            UIHandler.createAreaMessageWin((Utilities.manageString(GameText.STR_PET_ADD_SKILL_NUM, myBagPetItemAddSkillNum + "") + str) + GameText.STR_PET_ADD_SKILL_INFO, Tool.getStringArrayByVector(vector), new Object[]{myPet, item}, UIAction.getUIActionInstance(), (byte) 46, null);
        }
    }

    public static void doSelectPetAddSkillMenu2(String str, MyPet myPet, Item item) {
        Player player;
        PlayerBag playerBag;
        if (myPet == null || (player = myPlayer) == null || (playerBag = player.bag) == null) {
            return;
        }
        int itemNumByID = playerBag.getItemNumByID(Define.ITEM_ID_PET_ADD_SKILL);
        if (!str.equals(GameText.STR_PET_ADD_SKILL_USE) || itemNumByID <= 0) {
            return;
        }
        doWorldUseItemAction(myPlayer, (Item) playerBag.getPetItemAddSkillList().elementAt(0), true, item, myPet);
    }

    public static void doWorldAttachItemMenu(Player player, Item item, UIHandler uIHandler) {
        PlayerBag playerBag;
        if (SafeLock.doSafeLockVerify() && (playerBag = player.bag) != null) {
            UIHandler uIHandlerCreateAreaMessageWin = UIHandler.createAreaMessageWin(null, null, playerBag.getAttachGemItemList(item), UIAction.getUIActionInstance(), (byte) 1, uIHandler);
            if (uIHandlerCreateAreaMessageWin != null) {
                uIHandlerCreateAreaMessageWin.setObj(item);
            }
            UIHandler.updateAttachMessageUI(uIHandlerCreateAreaMessageWin, player, null, true);
        }
    }

    public static boolean doWorldAttachItemAction(Player player, Item item, Item item2, StringBuffer stringBuffer) {
        PlayerBag playerBag;
        Message receiveMsg;
        boolean z;
        if (player == null || (playerBag = player.bag) == null || item == null || item2 == null || !item.isCanAttach()) {
            return false;
        }
        if (item.isNotOperate()) {
            UIHandler.alertMessage(GameText.STR_IN_SHOP_NO_USE);
            return false;
        }
        short s = item.slotPos;
        if (!MsgHandler.waitForRequest(MsgHandler.createPlayerBagMessage((byte) 6, (byte) 6, item, item2.slotPos)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        if (receiveMsg.getByte() != 6) {
            z = false;
        } else {
            z = receiveMsg.getBoolean();
            item.setAttackBroken(!z);
            item.attachDone = receiveMsg.getByte();
            item.attachPower = Tool.byte2short(receiveMsg.getByte());
            item.attachValue = receiveMsg.getShort();
            byte b = receiveMsg.getByte();
            if (b != 0) {
                short s2 = receiveMsg.getShort();
                receiveMsg.getInt();
                playerBag.removeBagItemByPos(s2, b);
            }
        }
        if (z) {
            int gradeColor = Define.getGradeColor(2);
            if (item.attachDone > 6) {
                gradeColor = Define.getGradeColor(3);
            } else if (item.attachDone > 3) {
                gradeColor = Define.getGradeColor(4);
            }
            if (stringBuffer != null) {
                StringBuilder sb = new StringBuilder(GameText.STR_ATTACH_ITEM_TITLE1);
                sb.append(PowerString.makeColorString(Utilities.manageString(GameText.STR_ATTACH_ITEM_TITLE2, ((int) item.attachDone) + ""), gradeColor));
                sb.append(GameText.STR_ATTACH_ITEM_TITLE3);
                stringBuffer.append(sb.toString());
            }
        } else if (stringBuffer != null) {
            stringBuffer.append(PowerString.makeColorString(GameText.STR_ATTACH_ITEM_FAIL_INFO, 16711680));
        }
        long icon1 = player.getIcon1();
        long icon2 = player.getIcon2();
        long icon3 = player.getIcon3();
        player.updateIcon(false);
        if (player.getIcon1() != icon1 || player.getIcon2() != icon2 || player.getIcon3() != icon3) {
            player.refreshWorldSprite();
        }
        player.checkHPMP();
        UIHandler.updateWorldPlayerInfoUI();
        return true;
    }

    public static void doWorldAttachChangeGemMenu(Item item, UIHandler uIHandler) {
        Player player;
        PlayerBag playerBag;
        if (item == null || !SafeLock.doSafeLockVerify() || (player = myPlayer) == null || (playerBag = player.bag) == null) {
            return;
        }
        Vector canChangeAttachGemItemList = playerBag.getCanChangeAttachGemItemList(item);
        if (canChangeAttachGemItemList == null || canChangeAttachGemItemList.size() <= 0) {
            UIHandler.alertMessage(GameText.STR_NO_REPLACE_INLAY_GEM);
            return;
        }
        canChangeAttachGemItemList.insertElementAt(null, 0);
        String[] itemNameInfo = getItemNameInfo(canChangeAttachGemItemList, false);
        String str = ((item.getRewardDesc() + "\n") + Utilities.manageString(GameText.STR_ATTACH_GEM_COUNT, ((int) item.attachDone) + "")) + PowerString.makeColorString(Utilities.manageString(GameText.STR_ATTACH_GEM_VALUE, Define.getPowerDesc(item.attachPower, item.attachValue)), 65280);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(Utilities.manageString(GameText.STR_REPLACE_INLAY_GEN_NEED, (item.attachDone * 2) + ""));
        UIHandler uIHandlerCreateAreaMessageWin = UIHandler.createAreaMessageWin(sb.toString(), itemNameInfo, canChangeAttachGemItemList, UIAction.getUIActionInstance(), (byte) 50, uIHandler);
        if (uIHandlerCreateAreaMessageWin != null) {
            uIHandlerCreateAreaMessageWin.setObj(item);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void doWorldAttachChangeGemSelect(Item item, Item item2, UIHandler uIHandler) {
        Player player;
        PlayerBag playerBag;
        Message receiveMsg;
        Message receiveMsg2;
        if (item == null || uIHandler == null || (player = myPlayer) == null || (playerBag = player.bag) == null) {
            return;
        }
        Message message = new Message(UIHandler.EVENT_PAY_ACHIEVE_LIB_ITEM);
        message.putShort(item2.slotPos);
        message.putInt(item2.id);
        message.putShort(item.slotPos);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            int i = receiveMsg.getByte();
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(item2.getRewardDesc() + "\n");
            stringBuffer.append(Define.getPowerDesc(item2.attachPower, item2.attachValue) + " -> " + PowerString.makeColorString(Define.getPowerDesc(item.power1, (short) (item2.attachDone * item.powerValue1)), 65280) + "\n");
            StringBuilder sb = new StringBuilder();
            sb.append(GameText.getText(213));
            sb.append(": ");
            stringBuffer.append(sb.toString());
            short[] sArr = new short[i];
            byte[] bArr = new byte[i];
            String str = "";
            String str2 = "";
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i3 < i) {
                short s = receiveMsg.getShort();
                byte b = receiveMsg.getByte();
                Message message2 = receiveMsg;
                Item item3 = playerBag.getItem(s);
                sArr[i3] = s;
                bArr[i3] = b;
                if (item3 != null) {
                    if (i3 == 0) {
                        i2 = item3.id;
                        i4 += b;
                        str = item3.name;
                    } else if (i2 == item3.id) {
                        i4 += b;
                    } else {
                        i5 += b;
                        str2 = item3.name;
                    }
                }
                i3++;
                receiveMsg = message2;
            }
            if (!Tool.isNullText(str) && i4 > 0) {
                stringBuffer.append(str + "x" + i4 + "\n");
            }
            if (!Tool.isNullText(str2) && i5 > 0) {
                stringBuffer.append(str2 + "x" + i5 + "\n");
            }
            stringBuffer.append(GameText.STR_REPLACE_INLAY_GEM_ASK);
            if (UIHandler.waitForTwiceSureUI(GameText.getText(15), stringBuffer.toString(), 6) == 10) {
                Message message3 = new Message(UIHandler.EVENT_PAY_ACHIEVE_LIB_EXP);
                message3.putShort(item2.slotPos);
                message3.putInt(item2.id);
                message3.putByte(i);
                for (int i6 = 0; i6 < i; i6++) {
                    message3.putShort(sArr[i6]);
                    message3.putByte(bArr[i6]);
                }
                message3.putBoolean(true);
                if (MsgHandler.waitForRequest(message3) && (receiveMsg2 = MsgHandler.getReceiveMsg()) != null) {
                    if (receiveMsg2.getByte() < 0) {
                        UIHandler.alertMessage(receiveMsg2.getString());
                        return;
                    }
                    for (int i7 = 0; i7 < i; i7++) {
                        playerBag.removeBagItemByPos(sArr[i7], bArr[i7]);
                    }
                    Item.fromBytes(item2, receiveMsg2);
                    player.bag.setItem(item2);
                    player.updateIcon(false);
                    player.refreshWorldSprite();
                    player.checkHPMP();
                    UIHandler.updateWorldPlayerInfoUI();
                    UIHandler.updateDataToEquipPopUI(UIHandler.getUIByType(4), myPlayer, item2, false);
                    UIHandler.updateDataToPlayerEquipUI(UIHandler.getUIByType(2), myPlayer, false);
                    UIHandler.alertMessage(Utilities.manageString(GameText.STR_REPLACE_INLAY_GEM_SUCCEE, item2.getNameInfo() + "\n" + PowerString.makeColorString(item2.getAttackPowerDesc(true), 65280)));
                    uIHandler.close();
                }
            }
        }
    }

    public static boolean doWorldItemBind(Player player, Item item) {
        PlayerBag playerBag;
        if (!SafeLock.doSafeLockVerify() || player == null || (playerBag = player.bag) == null || item == null) {
            return false;
        }
        if (item.isNotOperate()) {
            UIHandler.alertMessage(GameText.STR_IN_SHOP_NO_USE);
            return false;
        }
        String strManageString = Utilities.manageString(GameText.STR_ITEM_BIND_ASK, item.getNameInfo());
        Item itemClone = item.m427clone();
        item.setItemDataTo(itemClone);
        item.setItemPowerDataTo(itemClone);
        if (item.ascensionStar > 0 && item.star > 0) {
            strManageString = item.isBinded() ? doItemStarMenu(null, item, (byte) 3, false, true) : doItemStarMenu(null, item, (byte) 3, false, false);
        }
        if (UIHandler.waitForTwiceSureUI(GameText.getText(15), strManageString, 3) == 20) {
            if (itemClone != null) {
                itemClone.setItemDataTo(item);
                itemClone.setItemPowerDataTo(item);
                if (item != null) {
                    playerBag.setItem(item, item.slotPos);
                }
            }
            return false;
        }
        short s = item.slotPos;
        if (!MsgHandler.waitForRequest(MsgHandler.createPlayerBagMessage((byte) 7, (byte) 7, item, (short) -1))) {
            return false;
        }
        item.setBinded();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(Utilities.manageString(GameText.STR_ITEM_BIND_SUCCESS, item.getNameInfo()));
        if (item.bindPower1 > 0) {
            stringBuffer.append(PowerString.makeColorString(Define.getPowerDesc(item.bindPower1, item.bindPowerValue1), 65280) + "\n");
        }
        if (item.bindPower2 > 0) {
            stringBuffer.append(PowerString.makeColorString(Define.getPowerDesc(item.bindPower2, item.bindPowerValue2), 65280) + "\n");
        }
        if (item.power4 > 0) {
            stringBuffer.append(PowerString.makeColorString(Define.getPowerDesc(item.power4, item.powerValue4), 65280) + "\n");
        }
        if (item.power5 > 0) {
            stringBuffer.append(PowerString.makeColorString(Define.getPowerDesc(item.power5, item.powerValue5), 65280) + "\n");
        }
        if (item.power6 > 0) {
            stringBuffer.append(PowerString.makeColorString(Define.getPowerDesc(item.power6, item.powerValue6), 65280) + "\n");
        }
        if (item.power7 > 0) {
            stringBuffer.append(PowerString.makeColorString(Define.getPowerDesc(item.power7, item.powerValue7), 65280) + "\n");
        }
        UIHandler.alertMessage(GameText.getText(15), stringBuffer.toString(), 6, (byte) -1, true);
        return true;
    }

    public static boolean doStorageListAction(Player player) {
        Message receiveMsg;
        if (player == null || player.bag == null) {
            return false;
        }
        player.bag.clearStorageItem();
        if (!MsgHandler.waitForRequest(MsgHandler.createStorageListMsg()) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        byte b = receiveMsg.getByte();
        Vector vector = new Vector();
        for (int i = 0; i < b; i++) {
            vector.addElement(Item.fromBytes(receiveMsg));
        }
        player.bag.initBagItem(vector);
        return true;
    }

    public static boolean doVIPStorageListAction(Player player) {
        String str;
        Message receiveMsg;
        if (player == null || player.bag == null) {
            return false;
        }
        if (!isQQVip) {
            str = "VIP";
        } else {
            str = GameText.STR_QQ_DIAMOND;
        }
        player.bag.clearVipStorageItem();
        if (!MsgHandler.waitForRequest(MsgHandler.createVIPStorageListMsg()) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        byte b = receiveMsg.getByte();
        if (b == 0 && !isVip(player)) {
            String strManageString = Utilities.manageString(GameText.STR_VIP_STOREAGE_CNNONT_OPEN, new String[]{str, str, str});
            if (player.getVipLevel() > 0 && isVipOverDue(player)) {
                strManageString = Utilities.manageString(GameText.STR_VIP_SHOP_RENEWAL, new String[]{str, str, str});
            }
            if (UIHandler.waitForTwiceSureUI(GameText.getText(15), strManageString, 3) == 20) {
                return false;
            }
            UIHandler.closeAllUI();
            Item item = player.bag.getItem(17);
            if (item == null) {
                return false;
            }
            ListPlayer.doOpenVIP(item, null);
            return false;
        }
        Vector vector = new Vector();
        for (int i = 0; i < b; i++) {
            vector.addElement(Item.fromBytes(receiveMsg));
        }
        player.bag.initBagItem(vector);
        return true;
    }

    public static boolean doHightVIPStorageListAction(Player player) {
        Message receiveMsg;
        if (player == null || player.bag == null) {
            return false;
        }
        player.bag.clearHightVipStorageItem();
        if (!MsgHandler.waitForRequest(MsgHandler.createHightVIPStorageListMsg()) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        byte b = receiveMsg.getByte();
        Vector vector = new Vector();
        for (int i = 0; i < b; i++) {
            vector.addElement(Item.fromBytes(receiveMsg));
        }
        player.bag.initBagItem(vector);
        return true;
    }

    public static boolean doStorageOpeAction(Player player, Item item, int i) {
        if (player == null || player.bag == null || item == null) {
            return false;
        }
        if (item.isNotOperate()) {
            UIHandler.alertMessage(GameText.STR_IN_SHOP_NO_USE);
            return false;
        }
        if ((i != 0 && i != 1) || !MsgHandler.waitForRequest(MsgHandler.createStorageOperateMsg(i, item.slotPos)) || MsgHandler.getReceiveMsg() == null) {
            return false;
        }
        if (i == 0) {
            player.bag.getItemByStorage(item);
        } else if (i == 1) {
            player.bag.putItemByStorage(item);
        }
        return true;
    }

    public static boolean doVIPStorageOpeAction(Player player, Item item, int i) {
        if (player == null || player.bag == null || item == null) {
            return false;
        }
        if (item.isNotOperate()) {
            UIHandler.alertMessage(GameText.STR_IN_SHOP_NO_USE);
            return false;
        }
        if ((i != 0 && i != 1) || !MsgHandler.waitForRequest(MsgHandler.createVIPStorageOperateMsg(i, item.slotPos)) || MsgHandler.getReceiveMsg() == null) {
            return false;
        }
        if (i == 0) {
            player.bag.getItemByVIPStorage(item);
        } else if (i == 1) {
            player.bag.putItemByVIPStorage(item);
        }
        return true;
    }

    public static boolean doHightVIPStorageOpeAction(Player player, Item item, int i) {
        if (player == null || player.bag == null || item == null) {
            return false;
        }
        if (i == 1 && isVip(player) && (player.getVipLevel2() < 5 || isVipOverDue(player))) {
            short sWaitForTwiceSureUI = UIHandler.waitForTwiceSureUI(GameText.getText(15), GameText2.STR_HIGHT_VIP_STORAGE_NOTENOUGH, 3);
            if (sWaitForTwiceSureUI != 20 && sWaitForTwiceSureUI == 10) {
                UIHandler.closeAllUI();
                ListPlayer.doOpenVIPLevelUp(item, null);
            }
            return false;
        }
        if (item.isNotOperate()) {
            UIHandler.alertMessage(GameText.STR_IN_SHOP_NO_USE);
            return false;
        }
        if ((i != 0 && i != 1) || !MsgHandler.waitForRequest(MsgHandler.createHightVIPStorageOperateMsg(i, item.slotPos)) || MsgHandler.getReceiveMsg() == null) {
            return false;
        }
        if (i == 0) {
            player.bag.getItemByHightVIPStorage(item);
        } else if (i == 1) {
            player.bag.putItemByHightVIPStorage(item);
        }
        return true;
    }

    public static boolean doBag_MoveWarehouseStorageOpeAction(Player player, Item item, int i) {
        if (player == null || player.bag == null || item == null) {
            return false;
        }
        if (item.isNotOperate()) {
            UIHandler.alertMessage(GameText.STR_IN_SHOP_NO_USE);
            return false;
        }
        if ((i != 0 && i != 1) || !MsgHandler.waitForRequest(MsgHandler.createBag_MoveWarehouseStorageOperateMsg(i, item.slotPos)) || MsgHandler.getReceiveMsg() == null) {
            return false;
        }
        if (i == 0) {
            player.bag.getItemByMoveWarehouseStorage(item);
        } else if (i == 1) {
            player.bag.putMoveWarehouseItemStorageToBag(item);
        }
        return true;
    }

    public static boolean doPersonal_MoveWarehouseStorageOpeAction(Player player, Item item, int i) {
        if (player == null || player.bag == null || item == null) {
            return false;
        }
        if (item.isNotOperate()) {
            UIHandler.alertMessage(GameText.STR_IN_SHOP_NO_USE);
            return false;
        }
        if ((i != 0 && i != 1) || !MsgHandler.waitForRequest(MsgHandler.createPersonal_MoveWarehouseStorageOperateMsg(i, item.slotPos)) || MsgHandler.getReceiveMsg() == null) {
            return false;
        }
        if (i == 0) {
            player.bag.getMoveWarehouseItemByPersonalStorage(item);
        } else if (i == 1) {
            player.bag.putMoveWarehouseItemStorageToPersonal(item);
        }
        return true;
    }

    public static boolean doVIP_MoveWarehouseStorageOpeAction(Player player, Item item, int i) {
        if (player == null || player.bag == null || item == null) {
            return false;
        }
        if (item.isNotOperate()) {
            UIHandler.alertMessage(GameText.STR_IN_SHOP_NO_USE);
            return false;
        }
        if ((i != 0 && i != 1) || !MsgHandler.waitForRequest(MsgHandler.createVIP_MoveWarehouseStorageOperateMsg(i, item.slotPos)) || MsgHandler.getReceiveMsg() == null) {
            return false;
        }
        if (i == 0) {
            player.bag.getMoveWarehouseItemByVIPStorage(item);
        } else if (i == 1) {
            player.bag.putMoveWarehouseItemStorageToVIP(item);
        }
        return true;
    }

    public static boolean doHightVIP_MoveWarehouseStorageOpeAction(Player player, Item item, int i) {
        if (player == null || player.bag == null || item == null) {
            return false;
        }
        if (i == 1) {
            Tool.debug("LGQisVip" + isVip(player));
            if (isVip(player) && (player.getVipLevel2() < 5 || isVipOverDue(player))) {
                short sWaitForTwiceSureUI = UIHandler.waitForTwiceSureUI(GameText.getText(15), GameText2.STR_HIGHT_VIP_STORAGE_NOTENOUGH, 3);
                if (sWaitForTwiceSureUI != 20 && sWaitForTwiceSureUI == 10) {
                    UIHandler.closeAllUI();
                    ListPlayer.doOpenVIPLevelUp(item, null);
                }
                return false;
            }
        }
        if (item.isNotOperate()) {
            UIHandler.alertMessage(GameText.STR_IN_SHOP_NO_USE);
            return false;
        }
        if ((i != 0 && i != 1) || !MsgHandler.waitForRequest(MsgHandler.createHightVIP_MoveWarehouseStorageOperateMsg(i, item.slotPos)) || MsgHandler.getReceiveMsg() == null) {
            return false;
        }
        if (i == 0) {
            player.bag.getMoveWarehouseItemByHightVIPStorage(item);
        } else if (i == 1) {
            player.bag.putMoveWarehouseItemStorageToHightVIP(item);
        }
        return true;
    }

    private static void hpRecover(Player player) {
        if (player == null) {
            return;
        }
        if (player.get(106) < 10) {
            player.hp = player.get(29);
        } else {
            player.hp = 1;
        }
        if (GameCanvas.battleAni == null || GameCanvas.battleAni.isEndCounter() || player.battleSprite == null) {
            return;
        }
        player.battleSprite.setSpriteVisible((player.isBattleStatus(1L) || player.isDead()) ? false : true);
    }

    public static void handeBattleEndHp(boolean z) {
        int bagEquipPowerValue;
        Player player = myPlayer;
        if (player == null) {
            return;
        }
        if (!z && (bagEquipPowerValue = player.getBagEquipPowerValue(98)) > 0) {
            Define.addValuePlayer(player, 2, bagEquipPowerValue, true, 29);
            Define.addValuePlayer(player, 3, bagEquipPowerValue, true, 30);
        }
        if (player.isDead()) {
            hpRecover(player);
        }
        Player player2 = (Player) player.getPet();
        if (player2 != null && player2.isDead()) {
            hpRecover(player2);
        }
        Model[] merList = player.getMerList();
        if (merList != null) {
            for (Model model : merList) {
                Mercenary mercenary = (Mercenary) model;
                if (mercenary != null) {
                    if (mercenary.isDead()) {
                        hpRecover(mercenary);
                    }
                    Mercenary mercenary2 = (Mercenary) mercenary.getPet();
                    if (mercenary2 != null && mercenary2.isDead()) {
                        hpRecover(mercenary2);
                    }
                }
            }
        }
    }

    public static void handleMyPlayerDurability(boolean z, boolean z2) {
        Player player = myPlayer;
        if (player == null) {
            return;
        }
        handeBattleEndHp(z2);
        PlayerBag playerBag = player.bag;
        if (playerBag == null) {
            return;
        }
        playerBag.checkEquipTimeItem();
        playerBag.handlePlayerDurability(z);
        player.checkHPMP();
    }

    private static boolean doSpecialShop(short s, NPC npc) {
        if (s == 12000) {
            MarryWish.createWishListUI();
            return true;
        }
        if (s == 12003) {
            UIHandler.createStorageUI((byte) 6, myPlayer);
            return true;
        }
        if (s != 13000) {
            switch (s) {
                case 10001:
                    doRepairEquip();
                    return true;
                case 10002:
                    Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createCountryNameForm(GameText.STR_CREATE_COUNTRY, ""));
                    if (messageWaitForGameForm == null) {
                        return false;
                    }
                    Country.doCreateCountry(messageWaitForGameForm.getString());
                    return true;
                case 10003:
                    UIHandler.createCountryMemberMission(new Country(-1), (byte) 2);
                    return true;
                case 10004:
                    MsgHandler.waitForRequest(MsgHandler.createSetRebornMapMsg(getCurMapID()));
                    return true;
                case 10005:
                    UIHandler.createEscortRobListUI();
                    return true;
                case 10006:
                    Mission.doOffLineList(npc);
                    return true;
                case 10007:
                    if (!SafeLock.doSafeLockVerify()) {
                        return true;
                    }
                    GameForm.createSpecialCodeForm(GameText.STR_GET_CODE);
                    return true;
                case 10008:
                    UIHandler.createStorageUI((byte) 0, myPlayer);
                    return true;
                case 10009:
                    UIHandler.createStorageUI((byte) 1, myPlayer);
                    return true;
                case 10010:
                    UIHandler.createStorageUI((byte) 2, myPlayer);
                    return true;
                case 10011:
                    CountryWar.doEnterWar(true);
                    return true;
                case 10012:
                    Country.doGetWarDeclareInfo();
                    return true;
                case 10013:
                    CountryWar.doEnterWar(false);
                    return true;
                case 10014:
                    UIHandler.createCountryArmyUI();
                    return true;
                case 10015:
                    UIHandler.createWarUnionUI();
                    return true;
                case 10016:
                    Country.doWinActionInfo();
                    return true;
                case 10017:
                    doPartnerApply();
                    return true;
                case 10018:
                    doPartnerDel();
                    return true;
                case 10019:
                    TeamBoss.doEnterTeamBoss();
                    return true;
                default:
                    switch (s) {
                        case UIHandler.EVENT_SETTING_SET_MAP_SIMPLE /* 10031 */:
                            ListPlayer.doActorSellList();
                            return true;
                        case UIHandler.EVENT_SETTING_SET_PLAYER_SIMPLE /* 10032 */:
                            UIHandler.createActorBuyListUI();
                            return true;
                        case UIHandler.EVENT_SETTING_SET_JOIN /* 10033 */:
                            Arena.doEnterArena((byte) 1, true);
                            return true;
                        case UIHandler.EVENT_SETTING_SET_INVITE /* 10034 */:
                            Arena.doEnterArena((byte) 2, true);
                            return true;
                        case UIHandler.EVENT_SETTING_SET_CHAT /* 10035 */:
                            ListPlayer.doOpenQuestion(false, false);
                            return true;
                        case UIHandler.EVENT_SETTING_MASTER_ACCEPT /* 10036 */:
                            ListPlayer.doOpenQuestion(true, false);
                            return true;
                        case UIHandler.EVENT_SETTING_MAP_IMG_DEFAULT /* 10037 */:
                            UIHandler.createStorageUI((byte) 4, myPlayer);
                            return true;
                        case UIHandler.EVENT_SETTING_SPRITE_DEFAULT /* 10038 */:
                            ListPlayer.doOpenQuestion(false, true);
                            return true;
                        case UIHandler.EVENT_SETTING_PLAYER_DEFAULT /* 10039 */:
                            Country.doCountryGetVipItem();
                            return true;
                        default:
                            if (s > 10039 && s < 10040) {
                                UIHandler.alertMessage(GameText.STR_SHOP_BACKUP_START);
                                return true;
                            }
                            if (s < 11201 || s > 11500) {
                                return false;
                            }
                            setLoginSetting(true, 131072);
                            UIAction.doMenuButton(null, s, null);
                            setLoginSetting(false, 131072);
                            return true;
                    }
            }
        }
        setLoginSetting(true, 131072);
        UIAction.doMenuButton(null, s, null);
        setLoginSetting(false, 131072);
        return true;
    }

    public static void doBrowseShop(short s, NPC npc) {
        if (doSpecialShop(s, npc)) {
            return;
        }
        if (Define.isSoldierShop(s)) {
            shopID = s;
            UIHandler.createMercenaryListUI(myPlayer, (byte) 0);
            return;
        }
        if (Define.isComposeShop(s)) {
            shopID = s;
            UIHandler.createShopUI((byte) 0);
            return;
        }
        if (Define.isIntegralShop(s)) {
            shopID = s;
            UIHandler.createShopUI((byte) 1);
            return;
        }
        if (Define.isArenaShop(s)) {
            shopID = s;
            UIHandler.createShopUI((byte) 2);
            return;
        }
        if (Define.isSkyArenaShop(s)) {
            shopID = s;
            UIHandler.createShopUI((byte) 3);
            return;
        }
        if (Define.isPetShop(s)) {
            shopID = s;
            UIHandler.createShopUI((byte) 4);
            return;
        }
        if (Define.isFurnaceShop(s)) {
            shopID = s;
            Furnace.doOpenFurnaceShop(s);
            return;
        }
        if (Define.isEnchantShop(s) || Define.isEnchantCountryShop(s)) {
            shopID = s;
            UIHandler.createShopUI((byte) 5);
            return;
        }
        if (Define.isAdvancedShop(s)) {
            shopID = s;
            UIHandler.createShopUI((byte) 6);
            return;
        }
        if (Define.isGuessGameShop(s)) {
            shopID = s;
            GuessGame.doGetSimpleGameInfo(s);
        } else if (Define.isDiscountShop(s)) {
            DiscountShop.openDiscountShop(s);
        } else if (Define.isTalentShop(s)) {
            Talent.getInstance().doOpenTalentShop(s);
        } else {
            ShopItem.openItemShop(s);
        }
    }

    public static final void openShopSkill(short s) {
        byte typeBySkillShopID = Define.getTypeBySkillShopID(s);
        if (typeBySkillShopID == 1 && myPlayer.getPet() == null) {
            UIHandler.alertMessage(GameText.STR_SKILL_TYPE_PET_NULL);
            return;
        }
        Object[] shopSkillList = getShopSkillList(s);
        if (shopSkillList == null) {
            return;
        }
        Vector vector = (Vector) shopSkillList[0];
        Hashtable hashtable = (Hashtable) shopSkillList[1];
        shopID = s;
        UIHandler.createSkillShopUI(s, vector, hashtable);
        if (typeBySkillShopID == 0 && doOpenSkillAlert()) {
            UIHandler.alertMessage(GameText2.STR_OPEN_SKILLSHOP_ALERT_INFO);
            OPEN_SKILLSHOP_ALERT_FIRST = false;
        }
    }

    public static Object[] getShopSkillList(int i) {
        Message receiveMsg;
        if (!MsgHandler.waitForRequest(MsgHandler.createBrowseSkillShop((short) i)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        if (receiveMsg.getShort() != i) {
            UIHandler.alertMessage(GameText.STR_SKILL_SHOP_ID_ERROR);
            return null;
        }
        byte b = receiveMsg.getByte();
        if (b < 0) {
            UIHandler.errorMessage(receiveMsg.getString());
            return null;
        }
        if (b == 0) {
            UIHandler.alertMessage(GameText.STR_SKILL_SHOP_SKILL_NULL);
            return null;
        }
        GameCanvas.gAction = receiveMsg.getByte();
        Vector vector = new Vector();
        Hashtable hashtable = new Hashtable();
        for (int i2 = 0; i2 < b; i2++) {
            Skill skillFromShopBytes = Skill.fromShopBytes(receiveMsg);
            vector.addElement(skillFromShopBytes);
            hashtable.put(new Integer(skillFromShopBytes.id), new Integer(receiveMsg.getByte()));
        }
        return new Object[]{vector, hashtable};
    }

    public static Vector getTypeModel(int i) {
        Vector vector = new Vector();
        Enumeration enumerationElements = otherModels.elements();
        while (enumerationElements.hasMoreElements()) {
            Model model = (Model) enumerationElements.nextElement();
            if (model != null) {
                if (i == 7) {
                    if (myPlayer.isPlayerTeam() && myPlayer.getLeaderID() == model.getLeaderID()) {
                        vector.addElement(model);
                    }
                } else {
                    switch (i) {
                        case 1:
                            if (model.isShopMode() && (!model.isShopMode() || model.getShoptype() == 0)) {
                                vector.addElement(model);
                            }
                            break;
                        case 2:
                            if (model.isShopMode() && (!model.isShopMode() || 1 == model.getShoptype())) {
                                vector.addElement(model);
                            }
                            break;
                        case 3:
                            if (model.isPlayerTeam()) {
                                vector.addElement(model);
                            }
                            break;
                        case 4:
                            if (model.isBattleMode()) {
                                vector.addElement(model);
                            }
                            break;
                        case 5:
                            if (model.isHasPhoto()) {
                                vector.addElement(model);
                            }
                            break;
                        case 6:
                            if (!model.isPlayerTeam() && !model.isShopMode() && !model.isBattleMode()) {
                                vector.addElement(model);
                            }
                            break;
                        default:
                            vector.addElement(model);
                            break;
                    }
                }
            }
        }
        if (i == 7) {
            return vector;
        }
        Vector vector2 = new Vector();
        for (int size = vector.size() - 1; size >= 0; size--) {
            int size2 = vector.size() - 1;
            if (size2 >= 0) {
                int iRand = Tool.rand(0, size2);
                if (!Tool.isArrayIndexOutOfBounds(iRand, vector)) {
                    vector2.addElement(vector.elementAt(iRand));
                    vector.removeElementAt(iRand);
                }
            } else {
                return robotModelList(sortVipModelList2(vector2));
            }
        }
        return robotModelList(sortVipModelList2(vector2));
    }

    private static final Vector sortVipModelList(Vector vector) {
        Vector vector2 = new Vector(vector.size());
        for (int i = 0; i < vector.size(); i++) {
            Model model = (Model) vector.elementAt(i);
            int i2 = 0;
            while (i2 < vector2.size()) {
                if (model.getVipLevel() > ((Model) vector2.elementAt(i2)).getVipLevel()) {
                    vector2.insertElementAt(model, i2);
                    break;
                }
                i2++;
            }
            if (i2 == vector2.size()) {
                vector2.addElement(model);
            }
        }
        for (int i3 = 0; i3 < vector2.size(); i3++) {
            Model model2 = (Model) vector2.elementAt(i3);
            Tool.debug("VIP1=" + ((int) model2.getVipLevel()) + ",     VIP2=" + ((int) model2.getVipLevel2()) + ",    VIP3=" + ((int) model2.getVipLevel3()));
        }
        return vector2;
    }

    private static final Vector sortVipModelList2(Vector vector) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        for (int i = 0; i < vector.size(); i++) {
            Model model = (Model) vector.elementAt(i);
            Tool.debug("LGQ_列表，名字=" + model.getName() + ",    ID=" + model.getId() + ",   getVipLevel=" + ((int) model.getVipLevel()) + ",   getVipLevel2=" + ((int) model.getVipLevel2()) + ",   getVipLevel3=" + ((int) model.getVipLevel3()) + ",   getSuperQqLevel=" + ((int) model.getSuperQqLevel()) + ",   getVip2LevelOverdue=" + ((int) model.getVip2LevelOverdue()) + ",   getIsVIPActive=" + ((int) model.getIsVIPActive()) + "，  MaxVIP=" + ((int) model.getMaxVIP()));
            if (model.isStatusBit(65536)) {
                arrayList.add(model);
            } else if (model.isStatusBit(262144)) {
                arrayList2.add(model);
            } else if (isQQVip) {
                if (model.getVipLevel2() >= 1 && model.getVip2LevelOverdue() >= 1 && model.getMaxVIP() >= 2) {
                    arrayList3.add(model);
                } else if (model.getVipLevel() > 0 && model.getVipLevel() < 50 && model.getMaxVIP() <= 1) {
                    arrayList5.add(model);
                } else if (model.getVipLevel() > 50) {
                    arrayList4.add(model);
                } else {
                    arrayList6.add(model);
                }
            } else if ((model.getVipLevel() == 1 && model.getMaxVIP() < 2) || (model.getVipLevel2() > 1 && model.getVip2LevelOverdue() > 1)) {
                arrayList3.add(model);
            } else {
                arrayList6.add(model);
            }
        }
        Collections.sort(arrayList, new Comparator<Model>() { // from class: com.hz.main.GameWorld.1
            @Override // java.util.Comparator
            public int compare(Model model2, Model model3) {
                return model3.getLevel() - model2.getLevel();
            }
        });
        Collections.sort(arrayList2, new Comparator<Model>() { // from class: com.hz.main.GameWorld.2
            @Override // java.util.Comparator
            public int compare(Model model2, Model model3) {
                return model3.getLevel() - model2.getLevel();
            }
        });
        Collections.sort(arrayList3, new Comparator<Model>() { // from class: com.hz.main.GameWorld.3
            @Override // java.util.Comparator
            public int compare(Model model2, Model model3) {
                byte vipLevel3;
                byte vipLevel4;
                if (model3.getVipLevel3() == model2.getVipLevel3()) {
                    vipLevel3 = model3.getLevel();
                    vipLevel4 = model2.getLevel();
                } else {
                    vipLevel3 = model3.getVipLevel3();
                    vipLevel4 = model2.getVipLevel3();
                }
                return vipLevel3 - vipLevel4;
            }
        });
        Collections.sort(arrayList4, new Comparator<Model>() { // from class: com.hz.main.GameWorld.4
            @Override // java.util.Comparator
            public int compare(Model model2, Model model3) {
                byte vipLevel;
                byte vipLevel2;
                if (model3.getVipLevel() == model2.getVipLevel()) {
                    vipLevel = model3.getLevel();
                    vipLevel2 = model2.getLevel();
                } else {
                    vipLevel = model3.getVipLevel();
                    vipLevel2 = model2.getVipLevel();
                }
                return vipLevel - vipLevel2;
            }
        });
        Collections.sort(arrayList5, new Comparator<Model>() { // from class: com.hz.main.GameWorld.5
            @Override // java.util.Comparator
            public int compare(Model model2, Model model3) {
                byte vipLevel;
                byte vipLevel2;
                if (model3.getVipLevel() == model2.getVipLevel()) {
                    vipLevel = model3.getLevel();
                    vipLevel2 = model2.getLevel();
                } else {
                    vipLevel = model3.getVipLevel();
                    vipLevel2 = model2.getVipLevel();
                }
                return vipLevel - vipLevel2;
            }
        });
        Collections.sort(arrayList6, new Comparator<Model>() { // from class: com.hz.main.GameWorld.6
            @Override // java.util.Comparator
            public int compare(Model model2, Model model3) {
                return model3.getLevel() - model2.getLevel();
            }
        });
        vector.removeAllElements();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            vector.addElement(arrayList.get(i2));
        }
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            vector.addElement(arrayList2.get(i3));
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            vector.addElement(arrayList3.get(i4));
        }
        for (int i5 = 0; i5 < arrayList4.size(); i5++) {
            vector.addElement(arrayList4.get(i5));
        }
        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
            vector.addElement(arrayList5.get(i6));
        }
        for (int i7 = 0; i7 < arrayList6.size(); i7++) {
            vector.addElement(arrayList6.get(i7));
        }
        return vector;
    }

    private static final Vector robotModelList(Vector vector) {
        if (vector == null || vector.size() <= 0) {
            return vector;
        }
        Vector vector2 = new Vector();
        Vector vector3 = new Vector();
        Vector vector4 = new Vector();
        for (int i = 0; i < vector.size(); i++) {
            Model model = (Model) vector.elementAt(i);
            if (model != null) {
                if (!model.isRobot()) {
                    vector3.addElement(model);
                } else {
                    vector4.addElement(model);
                }
            }
        }
        for (int i2 = 0; i2 < vector3.size(); i2++) {
            Model model2 = (Model) vector3.elementAt(i2);
            if (model2 != null) {
                vector2.addElement(model2);
            }
        }
        for (int i3 = 0; i3 < vector4.size(); i3++) {
            Model model3 = (Model) vector4.elementAt(i3);
            if (model3 != null) {
                vector2.addElement(model3);
            }
        }
        return vector2;
    }

    public static void doGetItemSuit(Vector vector) {
        int itemSetID;
        if (vector == null || vector.size() <= 0) {
            return;
        }
        Hashtable hashtable = new Hashtable();
        int i = 0;
        for (int i2 = 0; i2 < vector.size(); i2++) {
            Item item = (Item) vector.elementAt(i2);
            if (item != null && (itemSetID = item.getItemSetID()) > 0 && getSuit(itemSetID) == null) {
                Integer num = new Integer(itemSetID);
                hashtable.put(num, num);
            }
        }
        if (hashtable.size() <= 0) {
            return;
        }
        byte[] bArr = new byte[hashtable.size()];
        Enumeration enumerationElements = hashtable.elements();
        while (enumerationElements.hasMoreElements()) {
            bArr[i] = ((Integer) enumerationElements.nextElement()).byteValue();
            i++;
        }
        MsgHandler.addSyncMessage(MsgHandler.createGetSuitInfoMsg(bArr));
        MsgHandler.nextSyncTime = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0020  */
    /* JADX WARN: Code duplicated, block: B:19:0x002a  */
    public static void doLogOutMsg(byte b, boolean z) {
        if (z) {
            Message messageCreatePlayerLoginOutMsg = MsgHandler.createPlayerLoginOutMsg(b);
            if (b == 1) {
                MsgHandler.waitForRequest(messageCreatePlayerLoginOutMsg);
                return;
            } else if (b == 3) {
                MsgHandler.waitForRequest(messageCreatePlayerLoginOutMsg);
            }
        }
        if (b == 1) {
            UIAction.doPlayerListUIMsg();
        } else if (b == 3) {
            UIHandler.closeAllUI();
            MsgHandler.closeSocketConnection();
            changeStage(5);
        } else if (b == 4) {
            UIAction.doPlayerListUIMsg();
        } else if (b == 5) {
            UIHandler.closeAllUI();
            MsgHandler.closeSocketConnection();
            changeStage(5);
        }
        Notice.isOneceOpen = false;
    }

    public static boolean doSpecialCode(String str) {
        Message receiveMsg;
        if (!MsgHandler.waitForRequest(MsgHandler.createSpecialCodeMsg(str)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        if (receiveMsg.getBoolean()) {
            UIHandler.alertMessage(GameText.STR_SPECIALCODE_SUCCESS);
        }
        return true;
    }

    public static void doRepairEquip() {
        Message receiveMsg;
        if (myPlayer == null) {
            return;
        }
        if (UIHandler.waitForTwiceSureUI(GameText.STR_REPAIR_EQUIP, Utilities.manageString(GameText.STR_REPAIR_EQUIP_SURE, PowerString.makeColorString(PlayerBag.repairEquip(myPlayer, (short) -1, true) + Model.getMoneyText(13), 16711680))) == 20) {
            return;
        }
        Message message = new Message(12019);
        message.putShort((short) -1);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            myPlayer.setMoneyByType(13, receiveMsg.getInt());
            PlayerBag.repairEquip(myPlayer, (short) -1, false);
            UIHandler.updateWorldIconPoint();
            UIHandler.alertMessage(GameText.STR_REPAIR_EQUIP_SURE_SUCCESS);
        }
    }

    public static boolean doRefurseBag(UIHandler uIHandler) {
        Player player = myPlayer;
        if (player == null) {
            return false;
        }
        if (player.isShopMode()) {
            UIHandler.alertMessage(GameText.STR_SHOP_REFRESH_BAG);
            return true;
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createBagRefreshMsg())) {
            return true;
        }
        UIHandler.updateDataToMyPlayerBag(uIHandler, myPlayer);
        return true;
    }

    public static boolean doStallUpItem(Item item, UIHandler uIHandler) {
        Player player;
        int i;
        if (!SafeLock.doSafeLockVerify() || item == null || uIHandler == null || (player = myPlayer) == null) {
            return false;
        }
        if (GameCanvas.isEscortStatus()) {
            UIHandler.alertMessage(GameText.STR_ESCORT_NO_SHOP);
            return false;
        }
        if (item.isBinded()) {
            UIHandler.alertMessage(GameText.STR_BINDING_NO_SHOP);
            return false;
        }
        Vector vector = shopList;
        if (vector != null && vector.size() >= 27) {
            UIHandler.alertMessage(GameText.STR_STALL_UPITEM_FULL);
            return false;
        }
        boolean zIsStatusFlag = uIHandler.isStatusFlag(262144);
        Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createPlayerShopSellForm(item.price > 0 ? item.price : 1, item.quantity, zIsStatusFlag, item.powerValue1));
        if (messageWaitForGameForm == null) {
            return false;
        }
        int i2 = messageWaitForGameForm.getInt();
        int i3 = messageWaitForGameForm.getInt();
        int i4 = messageWaitForGameForm.getInt();
        if (i4 > item.quantity) {
            i4 = item.quantity;
        }
        if (zIsStatusFlag) {
            int i5 = i4 > 1 ? i4 : 1;
            if (shopList != null) {
                i = 0;
                for (int i6 = 0; i6 < shopList.size(); i6++) {
                    Item item2 = (Item) shopList.elementAt(i6);
                    if (item2 != null) {
                        i = (1 < item2.quantity ? item2.quantity : (short) 1) * item2.powerValue1;
                    }
                }
            } else {
                i = 0;
            }
            if (player.getEnchantValue() < (i5 * item.powerValue1) + i) {
                UIHandler.alertMessage(GameText2.STR_ENCHANT_SELL_UP_FAIL);
                return false;
            }
        }
        if (shopList == null) {
            shopList = new Vector();
        }
        ShopItem shopItem = new ShopItem();
        item.setItemDataTo(shopItem);
        item.setVarItemDataTo(shopItem);
        shopItem.quantity = (short) i4;
        if (i2 == 11) {
            shopItem.money1 = i3;
        } else if (i2 == 13) {
            shopItem.money3 = i3;
        }
        shopList.addElement(shopItem);
        item.setSelling(true);
        return true;
    }

    public static boolean doStallDownItem(Item item) {
        Item item2;
        if (item == null) {
            return false;
        }
        Vector vector = shopList;
        if (vector != null) {
            vector.removeElement(item);
        }
        Player player = myPlayer;
        if (player == null || player.bag == null || (item2 = myPlayer.bag.getItem(item.slotPos)) == null) {
            return true;
        }
        item2.setSelling(false);
        return true;
    }

    public static boolean doStallChangePrice(Item item) {
        if (item == null || !(item instanceof ShopItem)) {
            return false;
        }
        ShopItem shopItem = (ShopItem) item;
        Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createPlayerShopPriceForm(shopItem.getMoneyIconIndex(), shopItem.getPrice()));
        if (messageWaitForGameForm == null) {
            return false;
        }
        int i = messageWaitForGameForm.getInt();
        int i2 = messageWaitForGameForm.getInt();
        shopItem.money1 = 0;
        shopItem.money2 = 0;
        shopItem.money3 = 0;
        switch (i) {
            case 11:
                shopItem.money1 = i2;
                return true;
            case 12:
                shopItem.money2 = i2;
                return true;
            case 13:
                shopItem.money3 = i2;
                return true;
            default:
                return true;
        }
    }

    public static boolean doStallStart(UIHandler uIHandler) {
        if (!SafeLock.doSafeLockVerify() || myPlayer.isShopMode()) {
            return false;
        }
        if (GameCanvas.isEscortStatus()) {
            UIHandler.alertMessage(GameText.STR_ESCORT_NO_SHOP);
            return false;
        }
        Vector vector = shopList;
        if (vector == null || vector.isEmpty()) {
            UIHandler.alertMessage(GameText.getText(83), GameText.STR_START_SHOP_NO_ITEM);
            return false;
        }
        Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createPlayerShopNameForm(Utilities.manageString(GameText.STR_STALL_PLACE, myPlayer.getName())));
        if (messageWaitForGameForm == null) {
            return false;
        }
        boolean zDoPlayerShopStartMsg = ShopItem.doPlayerShopStartMsg(messageWaitForGameForm.getString(), myPlayer, uIHandler.isStatusFlag(262144));
        if (zDoPlayerShopStartMsg && uIHandler != null) {
            uIHandler.notifyLayerAction(50);
        }
        return zDoPlayerShopStartMsg;
    }

    public static boolean doStallEnd(UIHandler uIHandler) {
        Message messageCreatePlayerEnchantShopEndMsg;
        Player player = myPlayer;
        if (player == null) {
            return false;
        }
        if (player.getShoptype() == 0) {
            messageCreatePlayerEnchantShopEndMsg = MsgHandler.createPlayerShopEndMsg();
        } else {
            messageCreatePlayerEnchantShopEndMsg = 1 == player.getShoptype() ? MsgHandler.createPlayerEnchantShopEndMsg() : null;
        }
        if (messageCreatePlayerEnchantShopEndMsg == null || !MsgHandler.waitForRequest(messageCreatePlayerEnchantShopEndMsg)) {
            return false;
        }
        if (uIHandler != null) {
            uIHandler.notifyLayerAction(50);
        }
        return true;
    }

    public static boolean doStallRecord() {
        Message messageCreatePlayerEnchantShopRecordMsg;
        Message receiveMsg;
        int i;
        Player player = myPlayer;
        if (player == null) {
            return false;
        }
        if (!player.isShopMode()) {
            UIHandler.alertMessage(GameText.STR_STALL_NOT_IN);
            return false;
        }
        if (myPlayer.getShoptype() == 0) {
            messageCreatePlayerEnchantShopRecordMsg = MsgHandler.createPlayerShopRecordMsg();
        } else {
            messageCreatePlayerEnchantShopRecordMsg = 1 == myPlayer.getShoptype() ? MsgHandler.createPlayerEnchantShopRecordMsg() : null;
        }
        if (messageCreatePlayerEnchantShopRecordMsg == null || !MsgHandler.waitForRequest(messageCreatePlayerEnchantShopRecordMsg) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        String strShowPlayerShopRecordMsg = MsgHandler.showPlayerShopRecordMsg(receiveMsg);
        if (1 == myPlayer.getShoptype() && (i = receiveMsg.getInt()) > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(strShowPlayerShopRecordMsg);
            sb.append(Utilities.manageString(GameText2.STR_ENCHANT_SHOP_USE_ENCNANT, i + ""));
            strShowPlayerShopRecordMsg = sb.toString();
        }
        if (Tool.isNullText(strShowPlayerShopRecordMsg)) {
            strShowPlayerShopRecordMsg = GameText.STR_STALL_SELL_NULL;
        }
        UIHandler.alertMessage(GameText.getText(98), strShowPlayerShopRecordMsg, 20, true);
        return true;
    }

    public static boolean doStallBuy(Item item, UIHandler uIHandler) {
        int i;
        if (!SafeLock.doSafeLockVerify() || item == null || uIHandler == null) {
            return false;
        }
        if (item.quantity > 1) {
            Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createPlayerShopBuyForm(item.name, item.quantity));
            if (messageWaitForGameForm == null) {
                return false;
            }
            i = messageWaitForGameForm.getInt();
        } else {
            i = 1;
        }
        if (item instanceof ShopItem) {
            ShopItem shopItem = (ShopItem) item;
            int i2 = shopItem.money1 * i;
            int i3 = shopItem.money2 * i;
            int i4 = shopItem.money3 * i;
            if (!Model.checkEnoughMoney(i2, i3, i4)) {
                return false;
            }
            if (i2 >= 40) {
                StringBuffer stringBuffer = new StringBuffer();
                if (i2 > 0) {
                    stringBuffer.append(GameText.STR_MONEY1 + i2);
                }
                if (i3 > 0) {
                    stringBuffer.append(" Lá" + i3);
                }
                if (i4 > 0) {
                    stringBuffer.append(" Bạc" + i4);
                }
                if (UIHandler.waitForTwiceSureUI(GameText.getText(15), Utilities.manageString(GameText.STR_SHOP_ITEM_USE_MONEY_BUY_ASK, new String[]{item.name + " " + i, stringBuffer.toString()}), 3) == 20) {
                    return false;
                }
            }
        }
        UIObject uIObject = (UIObject) uIHandler.getObj();
        if (uIObject == null) {
            return false;
        }
        Vector pageObjList = uIObject.getPageObjList();
        if (!ShopItem.doPlayerShopBuyMsg(uIObject.getModel(), item, i)) {
            return false;
        }
        item.quantity = (short) (item.quantity - i);
        if (item.quantity <= 0) {
            pageObjList.removeElement(item);
        }
        UIHandler.alertMessage(Utilities.manageString(GameText.STR_STALL_BUY, item.getNameInfo() + GameText.getText(64) + i));
        uIHandler.notifyLayerAction(108);
        return true;
    }

    public static boolean doStallPetDetail(Item item, UIHandler uIHandler) {
        UIObject uIObject;
        Model model;
        if (item == null || uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (model = uIObject.getModel()) == null) {
            return false;
        }
        MyPet myPet = new MyPet(null);
        myPet.petItem = item;
        if (!MyPet.doPetInfoMsg(myPet, 1, new Object[]{new Integer(model.getId()), new Short(item.slotPos)})) {
            return false;
        }
        UIHandler.createPetInfoUI(myPet, uIHandler);
        return true;
    }

    public static boolean doGoodPetDetail(Item item, UIHandler uIHandler) {
        if (item == null || !(item instanceof ShopItem)) {
            return false;
        }
        MyPet myPet = new MyPet(null);
        myPet.petItem = item;
        if (!MyPet.doPetInfoMsg(myPet, 2, new Object[]{new Long(((ShopItem) item).goodId)})) {
            return false;
        }
        UIHandler.createPetInfoUI(myPet, uIHandler);
        return true;
    }

    public static void doVesionCheck() {
        if (!MsgHandler.isOpenLoginConn() && !MsgHandler.openLoginServer()) {
            UIHandler.alertMessage(GameText.STR_CONNECT_FAIL_TRY);
        } else {
            MsgHandler.waitForRequest(MsgHandler.createCheckEditionMsg((byte) 1));
        }
    }

    public static void doTourist(int i, int i2, int i3) {
        Message receiveMsg;
        Message receiveMsg2;
        if (!MsgHandler.openLoginServer()) {
            UIHandler.alertMessage(GameText.STR_CONNECT_FAIL_TRY);
            return;
        }
        if (MsgHandler.waitForRequest(MsgHandler.createCheckEditionMsg((byte) 0)) && MsgHandler.waitForRequest(MsgHandler.createAutoCreatePlayer()) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            byte b = receiveMsg.getByte();
            if (b < 0) {
                String string = receiveMsg.getString();
                if (b == -13) {
                    doImgCheckLogin(receiveMsg.getBytes(), (byte) 3);
                    return;
                } else {
                    UIHandler.alertMessage(string);
                    return;
                }
            }
            username = receiveMsg.getString();
            String string2 = receiveMsg.getString();
            password = string2;
            tempUsername = username;
            tempPassword = string2;
            ukey = receiveMsg.getLong();
            sessionID = receiveMsg.getInt();
            MsgHandler.PHOTO_IP = receiveMsg.getString();
            ServerInfo serverInfoFromTouristBytes = ServerInfo.fromTouristBytes(receiveMsg);
            GameStore.saveSystem();
            if (UIAction.doPlayerListMsg(null, (ServerInfo) serverInfoFromTouristBytes.lineList.elementAt(0), false) && MsgHandler.waitForRequest(MsgHandler.createAutoCreateActor(i, i2, i3)) && (receiveMsg2 = MsgHandler.getReceiveMsg()) != null) {
                int i4 = receiveMsg2.getInt();
                ListPlayer listPlayer = new ListPlayer();
                listPlayer.setId(i4);
                UIAction.doPlayerListEnterGame(listPlayer);
            }
        }
    }

    public static void doLoginServer(byte b) {
        if (!CMNManager.isLogin()) {
            PipActivity.DEFAULT_ACTIVITY.cmnManager.Login(PipActivity.context);
            return;
        }
        if (!MsgHandler.openLoginServer()) {
            UIHandler.alertMessage(GameText.STR_CONNECT_FAIL_TRY);
            return;
        }
        MsgHandler.loadingText = GameText.STR_CONNECT_SERVICE_LOAD;
        if (MsgHandler.waitForRequest(MsgHandler.createCheckEditionMsg((byte) 0))) {
            String str = tempUsername;
            String str2 = tempPassword;
            String str3 = tempPhoneNumber;
            String str4 = tempRealName;
            String str5 = tempIDCard;
            int i = tempInvite;
            if (b == 1) {
                if (MsgHandler.waitForRequest(MsgHandler.createUserRegisterMsg(str, str2, str3, str4, str5, i))) {
                    username = str;
                    password = str2;
                    phoneNumber = str3;
                    GameStore.saveSystem();
                    changeStage(5);
                    return;
                }
                return;
            }
            if (b == 3) {
                username = str;
                password = str2;
                GameCanvas.instance.doStage(5, 3, 0);
                GameCanvas.instance.doStage(5, 1, 0);
                return;
            }
            MsgHandler.loadingText = GameText.STR_LAND_LOAD;
            if (MsgHandler.waitForRequest(MsgHandler.createUserLoginMsg(tempUsername, tempPassword))) {
                username = str;
                password = str2;
                phoneNumber = str3;
                GameStore.saveSystem();
                AniResourceSave.strAniFilePath = com.lori.common.Tool.doCheckHasFold(false);
                MsgHandler.loadingText = GameText.STR_AREA_LOAD;
                if (MsgHandler.waitForRequest(MsgHandler.createAreaLineListMsg())) {
                    if (b == 2 && UIAction.doPlayerListMsg(null, ServerInfo.getLastServerInfo(), true)) {
                        return;
                    }
                    changeStage(8);
                }
            }
        }
    }

    public static void setModelSetting(Model model, int i, boolean z) {
        if (model == null) {
            return;
        }
        model.setTabStatus(z, i);
        if (i == 8192 || i == 16384 || i == 32768) {
            UIHandler.updateWorldIconPoint();
        }
    }

    public static void checkOneKeyMissionFinish(boolean z) {
        Mission[] missionArr;
        Player player = myPlayer;
        if (player == null || player.isMember()) {
            return;
        }
        if ((z && myPlayer.isAutoMove()) || GameCanvas.isEscortStatus() || (missionArr = myPlayer.missionList) == null) {
            return;
        }
        for (Mission mission : missionArr) {
            if (mission != null && mission.isOneKeyMission() && !mission.isOneKeyShow() && mission.isComplete(myPlayer)) {
                mission.setOneKeySHow();
                UIHandler.closeAllUI();
                if (!z) {
                    myPlayer.clearAutoMoveList();
                }
                NPC.doMissionInfoView(myPlayer, mission, null, (byte) 13);
                return;
            }
        }
    }

    public static int[] getMoneyArrayValue(int[] iArr) {
        return getMoneyArrayValue(iArr, Integer.MAX_VALUE);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int[] getMoneyArrayValue(int[] iArr, int i) {
        if (iArr == null || iArr.length < 2) {
            return null;
        }
        int[] iArr2 = new int[3];
        switch (iArr[0]) {
            case 11:
                iArr2[0] = Tool.sumValue(iArr2[0], iArr[1], 0, i);
                return iArr2;
            case 12:
                iArr2[1] = Tool.sumValue(iArr2[1], iArr[1], 0, i);
                return iArr2;
            case 13:
                iArr2[2] = Tool.sumValue(iArr2[2], iArr[1], 0, i);
                return iArr2;
            default:
                return iArr2;
        }
    }

    public static boolean isNewPlayerEvent() {
        Vector vector = playerEventList;
        return (vector == null || vector.isEmpty()) ? false : true;
    }

    public static boolean isShowPlayerEvent() {
        if (doModifyTourist(false, true)) {
            return true;
        }
        if (!isNewPlayerEvent()) {
            return false;
        }
        for (int i = 0; i < playerEventList.size(); i++) {
            ObjectData objectData = (ObjectData) playerEventList.elementAt(i);
            if (objectData != null && objectData.byte0 != 100) {
                return true;
            }
        }
        return false;
    }

    public static void addPlayerEvent(ObjectData objectData) {
        if (objectData == null) {
            return;
        }
        if (playerEventList == null) {
            playerEventList = new Vector();
        }
        while (playerEventList.size() >= 20) {
            playerEventList.removeElementAt(19);
        }
        playerEventList.insertElementAt(objectData, 0);
        UIHandler.updateWorldIconPoint();
    }

    public static void refreshPlayerEvent() {
        removePlayerEvent(-1);
        if (doModifyTourist(false, true)) {
            addPlayerEvent(ObjectData.fromPlayerEventBytes(-1, 0, (byte) 101, System.currentTimeMillis() + Utilities.MILLIS_IN_DAY, GameText.STR_TOURIST_MODIFY_REC, GameText.STR_TYPE_MODIFY_ACCCOUNT, "", ""));
        }
        for (int size = playerEventList.size() - 1; size >= 0; size--) {
            ObjectData objectData = (ObjectData) playerEventList.elementAt(size);
            if (objectData == null) {
                playerEventList.removeElementAt(size);
            } else if (System.currentTimeMillis() > objectData.long0) {
                playerEventList.removeElement(objectData);
            } else {
                byte b = objectData.byte0;
                if ((b == 1 || b == 2 || b == 3) && getModel(objectData.int1) == null) {
                    playerEventList.removeElement(objectData);
                }
            }
        }
    }

    public static void removePlayerEvent(int i) {
        int i2 = 0;
        while (true) {
            Vector vector = playerEventList;
            if (vector == null || i2 >= vector.size()) {
                return;
            }
            ObjectData objectData = (ObjectData) playerEventList.elementAt(i2);
            if (objectData != null && objectData.int0 == i) {
                playerEventList.removeElement(objectData);
                return;
            }
            i2++;
        }
    }

    public static void doRelationFlyAction(Model model) {
        Player player;
        Message receiveMsg;
        if (model == null || (player = myPlayer) == null || player.bag == null) {
            return;
        }
        if (player.partnerId == model.getId()) {
            doPartnerFly();
            return;
        }
        if (SafeLock.doSafeLockVerify() && MsgHandler.waitForRequest(MsgHandler.createRelationFly(model.getId()), 90, 180) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            short s = receiveMsg.getShort();
            if (s < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            player.bag.removeBagItemByPos(s, 1);
            UIHandler.closeAllUI();
            byte b = receiveMsg.getByte();
            if (b == 1) {
                player.setPosition(receiveMsg.getByte(), receiveMsg.getByte());
            } else if (b == 2) {
                MsgHandler.processDataBlockFlagMsg(receiveMsg);
            }
            GameCanvas.setWorldShowMsg(GameText.getText(15), GameText.STR_SEND_SUCCESS);
        }
    }

    public static void doQuitGame() {
        PipActivity.DEFAULT_ACTIVITY.cmnManager.Logout(PipActivity.context);
    }

    public static boolean isTouristActorName(String str) {
        if (Tool.isNullText(str)) {
            return false;
        }
        return str.startsWith(GameText.STR_TOURIST);
    }

    public static boolean isTouristPlayerName(String str) {
        try {
            if (Tool.isNullText(str)) {
                return false;
            }
            String lowerCase = str.toLowerCase();
            return lowerCase.startsWith(HOLE_ACCOUNT_NAME) && Tool.isNumberString(lowerCase.substring(2));
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean checkTourist() {
        if (!doModifyTourist(false, false)) {
            return false;
        }
        if (UIHandler.waitForTwiceSureUI(GameText.STR_TOURIST_REGISTER, GameText.STR_TOURIST_REGISTER_ASK, 3) == 20) {
            return true;
        }
        doModifyTourist(true, false);
        return true;
    }

    public static boolean doModifyTourist(boolean z, boolean z2) {
        String name;
        Player player = myPlayer;
        if (player == null) {
            name = "";
        } else {
            name = player.getName();
            if (z2 && player.getLevel() < 1) {
                return false;
            }
        }
        if (isTouristActorName(name)) {
            if (z) {
                UIHandler.closeAllUI();
                String strManageString = Utilities.manageString(GameText.STR_TOURIST_CHAGENAME_INFO, player.getName());
                Vector vector = new Vector();
                Vector vector2 = new Vector();
                Tool.addChoiceMenu(vector, GameText.STR_TYPE_MODIFY_NAME, vector2, UIHandler.EVENT_ALL_MENU_MODIFY_ACTOR);
                Tool.addChoiceMenu(vector, GameText.getText(4), vector2, -1);
                UIHandler.createAreaMessageWin(strManageString, Tool.getStringArrayByVector(vector), vector2, UIAction.getUIActionInstance(), (byte) 15, null);
            }
            return true;
        }
        String str = username;
        if (!isTouristPlayerName(str)) {
            return false;
        }
        if (UIHandler.getUIByType(15, 16) == null && z) {
            if (GameCanvas.gStage == 20) {
                UIHandler.closeAllUI();
            }
            String strManageString2 = Utilities.manageString(GameText.STR_TOURIST_CHAGENAME_ACCOUNT, str);
            Vector vector3 = new Vector();
            Vector vector4 = new Vector();
            Tool.addChoiceMenu(vector3, GameText.STR_TYPE_MODIFY_ACCCOUNT, vector4, UIHandler.EVENT_ALL_MENU_MODIFY_PLAYER);
            Tool.addChoiceMenu(vector3, GameText.getText(4), vector4, -1);
            UIHandler.createAreaMessageWin(strManageString2, Tool.getStringArrayByVector(vector3), vector4, UIAction.getUIActionInstance(), (byte) 16, null);
        }
        return true;
    }

    public static boolean doModifyActorName() {
        return doModifyActorName(true, -1);
    }

    public static boolean doModifyActorName(boolean z, int i) {
        Message messageWaitForGameForm;
        Message messageCreateModifyActorNameByItem;
        Message receiveMsg;
        Player player = myPlayer;
        if (player == null) {
            UIHandler.alertMessage(GameText.STR_PLAYER_NULL_TITLE);
            return false;
        }
        String name = player.getName();
        if ((z && !isTouristActorName(name)) || (messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createModifyActorName(""))) == null) {
            return false;
        }
        String string = messageWaitForGameForm.getString();
        if (Tool.isNullText(string)) {
            return false;
        }
        if (z) {
            messageCreateModifyActorNameByItem = MsgHandler.createModifyActorName(string);
        } else {
            messageCreateModifyActorNameByItem = MsgHandler.createModifyActorNameByItem(string, i);
        }
        if (!MsgHandler.waitForRequest(messageCreateModifyActorNameByItem) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        byte b = receiveMsg.getByte();
        if (b < 0) {
            UIHandler uIHandlerErrorMessage = UIHandler.errorMessage(receiveMsg.getString());
            if (z) {
                uIHandlerErrorMessage.setSubType((short) 101);
            }
            return false;
        }
        player.setName(string);
        if (z) {
            StringBuffer stringBuffer = new StringBuffer();
            if (b == 1) {
                MsgHandler.processUpLevelMsg(receiveMsg, player, stringBuffer);
            }
            String str = "Sửa thông tin nhân vật thành công!\n" + stringBuffer.toString();
            doModifyTourist(true, false);
            UIHandler.alertMessage(str);
        } else {
            if (player.bag != null) {
                player.bag.removeBagItemByPos((short) i, 1);
            }
            UIHandler.alertMessage(GameText.STR_MODIFY_NAME_SUCESS);
        }
        return true;
    }

    public static void doModifyPlayerName() {
        Message messageWaitForGameForm;
        Message receiveMsg;
        String str = username;
        String str2 = password;
        if (!isTouristPlayerName(str) || (messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createModifyPlayerName("", ""))) == null) {
            return;
        }
        String string = messageWaitForGameForm.getString();
        String string2 = messageWaitForGameForm.getString();
        if (Tool.isNullText(string) || Tool.isNullText(string2) || !MsgHandler.waitForRequest(MsgHandler.createModifyPlayerName(str, str2, string, string2)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return;
        }
        byte b = receiveMsg.getByte();
        if (b < 0) {
            UIHandler.errorMessage(receiveMsg.getString()).setSubType((short) 102);
            if (b == -4) {
                tempChangeNameInfo = receiveMsg.getString();
                return;
            }
            return;
        }
        username = string;
        password = string2;
        tempUsername = string;
        tempPassword = string2;
        GameStore.saveSystem();
        UIHandler.alertMessage(GameText.STR_CHAGENAME_ACCOUNT_SUCCESS);
    }

    public static boolean doBindTelephone(boolean z) {
        String str;
        Message receiveMsg;
        if (z) {
            Message message = new Message(10011);
            message.putByte((byte) 4);
            if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
                return false;
            }
            if (receiveMsg.getByte() == 2) {
                UIHandler.alertMessage(receiveMsg.getString());
                return true;
            }
        }
        String str2 = username;
        String str3 = password;
        Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createBindPhone(phoneNumber, z));
        if (messageWaitForGameForm == null) {
            return false;
        }
        String string = messageWaitForGameForm.getString();
        if (!MsgHandler.waitForRequest(MsgHandler.createBindPhone(str2, str3, string, z))) {
            return false;
        }
        phoneNumber = string;
        tempPhoneNumber = string;
        GameStore.saveSystem();
        if (z) {
            str = GameText.STR_GAMEWORLD_BIND_PHONE;
        } else {
            str = GameText.STR_GAMEWORLD_BIND_EMAIL;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(z ? GameText.STR_PLAYER_MANAGE_SUCCESS : GameText.STR_PLAYER_BIND_EMAIL);
        sb.append("\n");
        sb.append(PowerString.makeColorString(str + phoneNumber + GameText.STR_ATTACH_ITEM_TITLE3, 65280));
        sb.append("\n");
        UIHandler.alertMessage(Utilities.manageString(GameText.STR_GAMEWORLD_BIND_PHONE_INFO, sb.toString()));
        return true;
    }

    public static void doBindIDCard() {
        Message messageWaitForGameForm;
        if (SafeLock.doSafeLockVerify() && (messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createBindIDCard())) != null) {
            String string = messageWaitForGameForm.getString();
            String string2 = messageWaitForGameForm.getString();
            if (UIHandler.waitForTwiceSureUI(GameText.getText(15), Utilities.manageString(GameText2.STR_BAND_IDCARD_ASK, new String[]{string, string2}), 6) != 10) {
                return;
            }
            Message message = new Message(10014);
            message.putString(string);
            message.putString(string2);
            if (MsgHandler.waitForRequest(message) && MsgHandler.getReceiveMsg() != null) {
                UIHandler.alertMessage(Utilities.manageString(GameText2.STR_BAND_IDCARD_SCUUESS, string2));
            }
        }
    }

    public static void doPlayerManage() {
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        Tool.addChoiceMenu(vector, GameText.STR_TYPE_CHANGE_PASSWORD, vector2, UIHandler.EVENT_ALL_MENU_CHANGE_PASSWORD);
        Tool.addChoiceMenu(vector, GameText2.STR_ACCOUNT_REGISTER, vector2, UIHandler.EVENT_ALL_MENU_REGISTER);
        Tool.addChoiceMenu(vector, GameText.getText(4), vector2, -1);
        UIHandler.createChoiceMenu(Tool.getStringArrayByVector(vector), vector2, -1, UIAction.getUIActionInstance(), (short) 25, null);
    }

    public static boolean doResetPassword() {
        Message receiveMsg;
        String string;
        if (!MsgHandler.isOpenLoginConn() && !MsgHandler.openLoginServer()) {
            UIHandler.alertMessage(GameText.STR_CONNECT_FAIL_TRY);
            return false;
        }
        Message message = new Message(10011);
        message.putByte((byte) 1);
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        byte b = receiveMsg.getByte();
        if (b != 2) {
            string = "";
        } else {
            string = receiveMsg.getString();
        }
        Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createResetPassword(b, string));
        if (messageWaitForGameForm == null || !MsgHandler.waitForRequest(MsgHandler.createResetPassword(messageWaitForGameForm.getString(), messageWaitForGameForm.getString()))) {
            return false;
        }
        byte b2 = MsgHandler.getReceiveMsg().getByte();
        if (b2 == 1) {
            UIHandler.alertMessage(GameText.STR_PLAYER_MANAGE_SUCCESS);
        } else if (b2 == 2) {
            UIHandler.alertMessage(GameText.STR_PLAYER_EMAIL_SUCCESS);
        }
        return true;
    }

    public static boolean doFindPassword() {
        Message receiveMsg;
        String string;
        if (!MsgHandler.isOpenLoginConn() && !MsgHandler.openLoginServer()) {
            UIHandler.alertMessage(GameText.STR_CONNECT_FAIL_TRY);
            return false;
        }
        Message message = new Message(10011);
        message.putByte((byte) 2);
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        byte b = receiveMsg.getByte();
        if (b != 2) {
            string = "";
        } else {
            string = receiveMsg.getString();
        }
        Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createFindPassword(b, string));
        if (messageWaitForGameForm == null || !MsgHandler.waitForRequest(MsgHandler.createFindPassword(messageWaitForGameForm.getString()))) {
            return false;
        }
        byte b2 = MsgHandler.getReceiveMsg().getByte();
        if (b2 == 1) {
            UIHandler.alertMessage(GameText.STR_PLAYER_MANAGE_SUCCESS);
        } else if (b2 == 2) {
            UIHandler.alertMessage(GameText.STR_PLAYER_EMAIL_SUCCESS);
        }
        return true;
    }

    public static boolean doChangePassword() {
        Message receiveMsg;
        Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createChangePassword());
        if (messageWaitForGameForm == null) {
            return false;
        }
        String string = messageWaitForGameForm.getString();
        String string2 = messageWaitForGameForm.getString();
        String string3 = messageWaitForGameForm.getString();
        if (!MsgHandler.isOpenLoginConn() && !MsgHandler.openLoginServer()) {
            UIHandler.alertMessage(GameText.STR_CONNECT_FAIL_TRY);
            return false;
        }
        if (!MsgHandler.waitForRequest(MsgHandler.changePassword(string, string2, "", string3)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        byte b = receiveMsg.getByte();
        if (b < 0) {
            UIHandler.errorMessage(receiveMsg.getString());
            if (b == -4) {
                tempChangeNameInfo = receiveMsg.getString();
            }
            return false;
        }
        UIHandler.alertMessage(GameText2.STR_CHANGE_PASS_SUCCESS);
        boolean z = receiveMsg.getBoolean();
        Player player = myPlayer;
        if (player == null) {
            return false;
        }
        if (z) {
            player.setStatusBit(1048576);
        } else {
            player.clearStatusBit(1048576);
        }
        String str = username;
        if (str != null && str.equals(string)) {
            password = string3;
            tempPassword = string3;
            GameStore.saveSystem();
        }
        UIHandler.alertMessage(GameText.STR_CHANGE_PWD_SUCCESS);
        return true;
    }

    public static boolean doCancelBind() {
        Message receiveMsg;
        String string;
        if (!MsgHandler.isOpenLoginConn() && !MsgHandler.openLoginServer()) {
            UIHandler.alertMessage(GameText.STR_CONNECT_FAIL_TRY);
            return false;
        }
        Message message = new Message(10011);
        message.putByte((byte) 3);
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        byte b = receiveMsg.getByte();
        if (b != 2) {
            string = "";
        } else {
            string = receiveMsg.getString();
        }
        Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createCancelBind(b, string));
        if (messageWaitForGameForm == null || !MsgHandler.waitForRequest(MsgHandler.createCancelBind(messageWaitForGameForm.getString(), messageWaitForGameForm.getString()))) {
            return false;
        }
        byte b2 = MsgHandler.getReceiveMsg().getByte();
        if (b2 == 1) {
            UIHandler.alertMessage(GameText.STR_PLAYER_MANAGE_SUCCESS);
        } else if (b2 == 2) {
            UIHandler.alertMessage(GameText.STR_PLAYER_BIND_EMAIL);
        }
        return true;
    }

    public static boolean doLockUser(boolean z) {
        Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createLockUser());
        if (messageWaitForGameForm == null) {
            return false;
        }
        String string = messageWaitForGameForm.getString();
        String string2 = messageWaitForGameForm.getString();
        if (!MsgHandler.isOpenLoginConn() && !MsgHandler.openLoginServer()) {
            UIHandler.alertMessage(GameText.STR_CONNECT_FAIL_TRY);
            return false;
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createLockPlayer(z, string, string2))) {
            return false;
        }
        UIHandler.alertMessage(GameText.STR_PLAYER_MANAGE_SUCCESS);
        return true;
    }

    public static void doQuickAddHP(Player player) {
        if (player == null) {
            return;
        }
        try {
            int i = player.get(2);
            int i2 = player.get(29);
            if (i >= i2) {
                WorldMessage.addSystemChat(GameText.STR_QUICK_ADDHP_FULL);
                return;
            }
            Vector quickHPItemVector = PlayerBag.getQuickHPItemVector(myPlayer);
            if (quickHPItemVector != null && quickHPItemVector.size() > 0) {
                StringBuffer stringBuffer = new StringBuffer();
                boolean z = false;
                for (int i3 = 0; i3 < quickHPItemVector.size(); i3++) {
                    Item item = (Item) quickHPItemVector.elementAt(i3);
                    if (item != null) {
                        short s = item.quantity;
                        int i4 = 0;
                        for (int i5 = 0; i5 < s; i5++) {
                            if (doWorldUseItemAction(myPlayer, item, false)) {
                                i4++;
                                if (player.get(2) < i2) {
                                }
                            }
                            z = true;
                        }
                        stringBuffer.append(Utilities.manageString(GameText.STR_QUICK_ADDHP_USE, item.getNameInfo() + GameText.getText(64) + i4 + "\n"));
                        if (z) {
                            break;
                        }
                    }
                }
                WorldMessage.addPointMsg(stringBuffer.toString(), 0);
                return;
            }
            WorldMessage.addSystemChat(GameText.STR_QUICK_ADDHP_NO_ITEM);
        } catch (Exception unused) {
        }
    }

    public static boolean doQuickEquipPet(Player player) {
        PlayerBag playerBag;
        if (player == null || (playerBag = player.bag) == null || playerBag.getItem(1) != null) {
            return false;
        }
        Item item = null;
        int i = 0;
        for (int i2 = 30; i2 <= playerBag.bagEnd; i2++) {
            Item item2 = playerBag.getItem(i2);
            if (item2 != null && item2.type == 32) {
                i++;
                item = item2;
            }
        }
        if (i != 1) {
            return false;
        }
        doEquipAction(player, item);
        return true;
    }

    public static byte getSpeed(Model model) {
        if (model == myPlayer) {
            return myMoveSpeed;
        }
        return (byte) 6;
    }

    public static void updateMyMoveSpeed() {
        Player player = myPlayer;
        if (player == null || player.bag == null) {
            return;
        }
        myMoveSpeed = (byte) 6;
        Item item = myPlayer.bag.getItem(15);
        if (item == null) {
            return;
        }
        int power1AndPower2 = item.getPower1AndPower2(111);
        if (power1AndPower2 >= 24) {
            power1AndPower2 = 24;
        }
        if (power1AndPower2 > 0) {
            myMoveSpeed = (byte) power1AndPower2;
        }
    }

    public static void doErrorJumpShop(Message message, int i) {
        if (message == null) {
            return;
        }
        String string = message.getString();
        if (i == -100) {
            short s = message.getShort();
            if (UIHandler.waitForTwiceSureUI(GameText.STR_SYSTEM, Utilities.manageString(GameText.STR_ERROR_JUMP_SHOP_ASK, string + "\n"), 3) == 10) {
                UIHandler.closeAllUI();
                doBrowseShop(s, null);
                return;
            }
            return;
        }
        if (i == -48) {
            if (UIHandler.waitForTwiceSureUI(GameText.getText(15), string, 3) == 10) {
                doChestUseHighKey();
            }
        } else if (i == -47) {
            if (UIHandler.waitForTwiceSureUI(GameText.getText(15), string, 3) == 10) {
                doChestUseHighKey();
            }
        } else {
            if (i == -49) {
                if (UIHandler.waitForTwiceSureUI(GameText.getText(15), string, 3) == 10) {
                    doIdentifyUseHighKey(message.getShort());
                    return;
                }
                return;
            }
            UIHandler.alertMessage(GameText.getText(14), string, true);
        }
    }

    public static boolean isMyPlayerRank(byte b) {
        Player player = myPlayer;
        if (player == null) {
            return false;
        }
        byte countryRank = player.getCountryRank();
        if (b == 1) {
            return countryRank == 1;
        }
        if (b != 2) {
            return false;
        }
        return countryRank == 1 || countryRank == 2 || countryRank == 3 || countryRank == 4;
    }

    public static String doViewMyPlayerBuffInfo() {
        Player player = myPlayer;
        if (player == null) {
            return "";
        }
        if (!player.isPower() && !myPlayer.isHasCountrypower()) {
            return "";
        }
        String str = myPlayer.isHasCountrypower() ? GameText.STR_COUNTRYBOSS_POWER_INFO : "";
        if (!myPlayer.isPower()) {
            return str;
        }
        short s = myPlayer.power;
        short s2 = myPlayer.powerValue;
        String str2 = str + Define.getPowerDesc(s, s2);
        if (Tool.isNullText(str2)) {
            return "";
        }
        return PowerString.makeColorString(str2, s2 > 0 ? 65280 : 16711680);
    }

    public static void doAddFriend(UIHandler uIHandler) {
        Message messageCreateRelationAddById;
        if (SafeLock.doSafeLockVerify()) {
            try {
                Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createAddFriend());
                if (messageWaitForGameForm == null) {
                    return;
                }
                byte b = messageWaitForGameForm.getByte();
                String string = messageWaitForGameForm.getString();
                if (b == 1) {
                    messageCreateRelationAddById = MsgHandler.createRelationAddById((byte) 0, Define.getIdByAreaID(string, getPlayerID()));
                } else {
                    messageCreateRelationAddById = b != 2 ? null : MsgHandler.createRelationAddByName((byte) 0, string);
                }
                if (MsgHandler.waitForRequest(messageCreateRelationAddById)) {
                    UIHandler.alertMessage(GameText.STR_ADD_FRIEND_SUCCESS);
                    if (uIHandler != null) {
                        uIHandler.notifyLayerAction(141);
                    }
                }
            } catch (Exception unused) {
                UIHandler.alertMessage(GameText.STR_INPUT_ERROR);
            }
        }
    }

    public static boolean doItemIntegralOnUI(UIHandler uIHandler, Item item, boolean z) {
        if (!SafeLock.doSafeLockVerify() || item == null) {
            return false;
        }
        if (tempList == null) {
            tempList = new Vector();
        }
        if (z) {
            if (tempList.size() >= 27) {
                UIHandler.alertMessage(GameText.STR_RESOLVE_NUM_OVER);
                return false;
            }
            tempList.addElement(item);
        } else {
            tempList.removeElement(item);
        }
        item.setIntegral(z);
        if (uIHandler == null) {
            return true;
        }
        uIHandler.notifyLayerAction(150);
        return true;
    }

    public static boolean doItemIntegral_1(UIHandler uIHandler) {
        if (!SafeLock.doSafeLockVerify()) {
            return false;
        }
        Vector vector = tempList;
        if (vector == null || vector.isEmpty()) {
            UIHandler.alertMessage(GameText.STR_INTEGRAL_NO_ITEM);
            return false;
        }
        String str = "";
        int i = 0;
        for (int i2 = 0; i2 < vector.size(); i2++) {
            Item item = (Item) vector.elementAt(i2);
            if (item != null) {
                str = str + item.getNameInfo() + "\n";
                i += item.price;
            }
        }
        if (Tool.isNullText(str)) {
            UIHandler.alertMessage(GameText.STR_INTEGRAL_NO_ITEM);
            return false;
        }
        String strManageString = Utilities.manageString(GameText.STR_RESOLVE_OINFO, new String[]{GameText.STR_MONEY3 + (i / 2) + "\n", "\n" + str});
        Vector vector2 = new Vector();
        Vector vector3 = new Vector();
        Tool.addChoiceMenu(vector2, GameText.STR_RESOLVE_ALL, vector3, UIHandler.EVENT_ALL_ITEM_INTEGRAL_EQUIP);
        Tool.addChoiceMenu(vector2, GameText.getText(4), vector3, -1);
        UIHandler.createAreaMessageWin(strManageString, Tool.getStringArrayByVector(vector2), vector3, UIAction.getUIActionInstance(), (byte) 25, uIHandler);
        return true;
    }

    public static boolean doItemIntegral_2(UIHandler uIHandler) {
        PlayerBag playerBag;
        Message receiveMsg;
        Player player = myPlayer;
        if (player == null || (playerBag = player.bag) == null) {
            return false;
        }
        Vector vector = tempList;
        if (vector == null || vector.isEmpty()) {
            UIHandler.alertMessage(GameText.STR_INTEGRAL_NO_ITEM);
            return false;
        }
        byte size = (byte) vector.size();
        Message message = new Message(UIHandler.EVENT_PAY_ACHIEVE_LIB);
        message.putByte(size);
        for (int i = 0; i < size; i++) {
            Item item = (Item) vector.elementAt(i);
            if (item == null) {
                UIHandler.alertMessage(GameText.STR_RESOLVE_ITEM_ERROR);
                return false;
            }
            byte itemClass = item.getItemClass();
            if (itemClass != 1 && itemClass != 2) {
                UIHandler.alertMessage(GameText.STR_RESOLVE_ITEM_NOT_EQUIP);
                return false;
            }
            message.putInt(item.id);
            message.putShort(item.slotPos);
        }
        message.putByte(MoveWarehouse.currMoveWarehouse);
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Item item2 = (Item) vector.elementAt(i3);
            if (item2 != null) {
                playerBag.removeItem(item2.slotPos);
                i2 += item2.price;
            }
        }
        tempList = null;
        if (i2 > 0) {
            myPlayer.addValue(13, -(i2 / 2));
        }
        MsgHandler.processAddItemMsg(receiveMsg);
        UIHandler.alertMessage(GameText.getText(15), Utilities.manageString(GameText.STR_RESOLVE_SUCCESS, receiveMsg.getMsgInfo()), 6, true);
        if (uIHandler != null) {
            uIHandler.notifyLayerAction(150);
        }
        return true;
    }

    public static Vector doEnterCombinShop() {
        Message receiveMsg;
        if (!MsgHandler.waitForRequest(MsgHandler.createCombinShop(shopID)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        byte b = receiveMsg.getByte();
        if (b == 0) {
            UIHandler.alertMessage(GameText.STR_COMBIN_SHOP_DATA_ERROR);
            return null;
        }
        Vector vector = new Vector();
        for (int i = 0; i < b; i++) {
            try {
                ShopItem shopItem = new ShopItem();
                shopItem.status = receiveMsg.getShort();
                Item.fromBytesAtts2(shopItem, receiveMsg);
                shopItem.durability = shopItem.durMax;
                shopItem.setMoney(receiveMsg.getByte(), receiveMsg.getInt());
                shopItem.extraList = new Vector();
                byte b2 = receiveMsg.getByte();
                for (int i2 = 0; i2 < b2; i2++) {
                    Item item = new Item();
                    item.name = receiveMsg.getString();
                    item.grade = receiveMsg.getByte();
                    item.quantity = (short) receiveMsg.getInt();
                    item.id = receiveMsg.getInt();
                    shopItem.extraList.addElement(item);
                }
                shopItem.combinItemID = receiveMsg.getInt();
                if (Define.isEnchantShop(shopID) || Define.isEnchantCountryShop(shopID)) {
                    shopItem.enchantType = receiveMsg.getByte();
                    shopItem.enchantNeed = receiveMsg.getInt();
                }
                shopItem.combintype = receiveMsg.getByte();
                if (Define.isAdvancedShop(shopID)) {
                    shopItem.isUpgradeItem = receiveMsg.getBoolean();
                    shopItem.power4 = receiveMsg.getShort();
                    shopItem.powerValue4 = receiveMsg.getShort();
                    shopItem.power5 = receiveMsg.getShort();
                    shopItem.powerValue5 = receiveMsg.getShort();
                    shopItem.power6 = receiveMsg.getShort();
                    shopItem.powerValue6 = receiveMsg.getShort();
                    shopItem.power7 = receiveMsg.getShort();
                    shopItem.powerValue7 = receiveMsg.getShort();
                }
                vector.addElement(shopItem);
            } catch (Exception unused) {
            }
        }
        return vector;
    }

    public static boolean doItemCombin_1(UIHandler uIHandler, ShopItem shopItem) {
        String str;
        String combinDesc;
        String str2;
        if (!SafeLock.doSafeLockVerify() || shopItem == null) {
            return false;
        }
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        boolean z = uIHandler.getSubType() == 6;
        if (!z) {
            str = GameText.STR_COMBIN_SURE;
        } else {
            str = GameText2.STR_EQ_UPGRADE_ITEM_COMBIN_SURE;
        }
        Tool.addChoiceMenu(vector, str, vector2, UIHandler.EVENT_ALL_ITEM_COMBIN_DO);
        if (myPlayer.getVipLevel2() > 7 && myPlayer.getVip2LevelOverdue() > 0 && shopItem.isStatusBit(128) && isVip(myPlayer)) {
            Tool.addChoiceMenu(vector, GameText2.STR_COMBIN_BY_ONE_KEY, vector2, UIDefine.EVENT_ALL_ITEM_COMBIN_DO_USE_BY_ONE_KEY);
        }
        Tool.addChoiceMenu(vector, GameText.getText(4), vector2, -1);
        UIHandler uIHandlerCreateAreaMessageWin = UIHandler.createAreaMessageWin(null, Tool.getStringArrayByVector(vector), vector2, UIAction.getUIActionInstance(), (byte) 26, uIHandler);
        if (shopItem.isCombin_AtoA()) {
            combinDesc = shopItem.getCombinDesc(myPlayer, true, z);
        } else {
            String combinDesc2 = shopItem.getCombinDesc(myPlayer, false, z);
            if (121 == shopItem.enchantType) {
                StringBuilder sb = new StringBuilder();
                sb.append(combinDesc2);
                sb.append(Utilities.manageString(GameText2.STR_ENCHANT_SHOP_INFO, shopItem.enchantNeed + ""));
                combinDesc2 = sb.toString();
            }
            combinDesc = (combinDesc2 + Utilities.manageString(GameText.STR_COMBIN_GET, "\n" + shopItem.getNameInfo() + "\n")) + shopItem.getItemDesc(myPlayer, uIHandlerCreateAreaMessageWin.getFrameContainer().getW() - 14);
        }
        if (121 == shopItem.enchantType) {
            str2 = combinDesc;
        } else if (z) {
            str2 = combinDesc + GameText2.STR_EQ_INDENTIFY_UPGRADE_INFO;
        } else {
            str2 = combinDesc + GameText.STR_COMBINDESC_INFO;
        }
        UIHandler.deleteUI(uIHandlerCreateAreaMessageWin);
        UIHandler.createAreaMessageWin(str2, Tool.getStringArrayByVector(vector), vector2, UIAction.getUIActionInstance(), (byte) 26, uIHandler);
        return true;
    }

    public static void doItemCombinByOneKey_2(UIHandler uIHandler, ShopItem shopItem, int i) {
        if (uIHandler == null || shopItem == null) {
            return;
        }
        doItemCombinByOneKey_2_2(uIHandler, shopItem, null, i);
    }

    public static void doItemCombinByOneKey_2_2(UIHandler uIHandler, ShopItem shopItem, Item item, int i) {
        UIObject uIObject;
        if (uIHandler == null || shopItem == null || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        uIObject.setShopItem(shopItem);
        uIObject.setItem(item);
        doItemCombinByOneKey_3(uIHandler, null, i);
    }

    public static boolean doItemCombinByOneKey_3(UIHandler uIHandler, UIHandler uIHandler2, int i) {
        PlayerBag playerBag;
        UIObject uIObject;
        ShopItem shopItem;
        short s;
        int i2;
        Message receiveMsg;
        Player player = myPlayer;
        if (player == null || (playerBag = player.bag) == null || uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (shopItem = uIObject.getShopItem()) == null) {
            return false;
        }
        if (UIHandler.waitForTwiceSureUI(GameText.STR_COMBIN_EQUIP, Utilities.manageString(GameText.STR_COMBIN_EQUIP_ASK, new String[]{shopItem.getNameInfo() + "X" + i, shopItem.getCombinDesc(myPlayer, false, false, i)}), 6) == 20) {
            return false;
        }
        int[] moneyArrayValue = getMoneyArrayValue(new int[]{shopItem.getMoneyType(), shopItem.getPrice() * i});
        if (!Model.checkEnoughMoney(moneyArrayValue[0], moneyArrayValue[1], moneyArrayValue[2])) {
            return false;
        }
        Item item = uIObject.getItem();
        if (item != null) {
            s = item.slotPos;
            i2 = item.id;
        } else {
            s = -1;
            i2 = -1;
        }
        Message message = new Message(11529);
        message.putShort(shopID);
        message.putInt(shopItem.id);
        message.putShort(s);
        message.putInt(i2);
        message.putInt(i);
        int price = shopItem.getPrice();
        message.putByte((byte) shopItem.getMoneyType());
        message.putInt(price);
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        if (receiveMsg.getByte() < 0) {
            UIHandler.errorMessage(receiveMsg.getString());
            return false;
        }
        Model.setPlayerMoney(receiveMsg.getInt(), receiveMsg.getInt(), receiveMsg.getInt(), null);
        byte b = receiveMsg.getByte();
        for (int i3 = 0; i3 < b; i3++) {
            receiveMsg.getInt();
            playerBag.removeBagItemByPos(receiveMsg.getShort(), receiveMsg.getByte());
        }
        receiveMsg.getByte();
        byte b2 = receiveMsg.getByte();
        Item itemFromBytes = Item.fromBytes(receiveMsg);
        for (int i4 = 0; i4 < b2; i4++) {
            playerBag.setItem(itemFromBytes);
        }
        UIHandler.alertMessage(GameText.getText(15), Utilities.manageString(GameText.STR_COMBIN_NEW_ITEM, itemFromBytes.getNameInfo() + "X" + ((int) b2) + "\n" + itemFromBytes.getDesc(myPlayer)), 6, true);
        if (uIHandler != null) {
            uIHandler.notifyLayerAction(151);
        }
        return true;
    }

    public static void doItemCombin_2(UIHandler uIHandler, ShopItem shopItem) {
        String str;
        if (uIHandler == null || shopItem == null) {
            return;
        }
        boolean z = uIHandler.getSubType() == 6;
        int i = shopItem.combinItemID;
        if (z) {
            i = shopItem.id;
        }
        Vector bagItemByID = PlayerBag.getBagItemByID(myPlayer, i);
        if (bagItemByID == null || bagItemByID.isEmpty()) {
            if (z) {
                UIHandler.alertMessage(GameText2.STR_EQ_UPGRADE_ITEM_COMBIN_ERROR);
                return;
            } else {
                doItemCombin_2_2(uIHandler, shopItem, null);
                return;
            }
        }
        if (bagItemByID.size() == 1) {
            doItemCombin_2_2(uIHandler, shopItem, (Item) bagItemByID.elementAt(0));
            return;
        }
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        for (int i2 = 0; i2 < bagItemByID.size(); i2++) {
            Item item = (Item) bagItemByID.elementAt(i2);
            if (item != null) {
                if (!item.isUpgradeItem) {
                    str = "";
                } else {
                    str = "(Tiến bậc)";
                }
                vector.addElement(str + item.name + "(" + getStarInfo(item.star, item.ascensionStar) + getUpgradeStarInfo(item.upgradeStar, item.upgradeAscensionStar) + ")");
                vector2.addElement(item);
            }
        }
        Tool.addChoiceMenu(vector, GameText.getText(4), vector2, -1);
        UIHandler uIHandlerCreateAreaMessageWin = UIHandler.createAreaMessageWin(null, Tool.getStringArrayByVector(vector), vector2, UIAction.getUIActionInstance(), (byte) 27, uIHandler);
        UIObject.getUIObj(uIHandlerCreateAreaMessageWin).setShopItem(shopItem);
        UIHandler.updateAreaMessageTextAreaInfo(uIHandlerCreateAreaMessageWin, getItemCombinSelectItemInfo((Item) vector2.elementAt(0), z));
    }

    public static String getItemCombinSelectItemInfo(Item item, boolean z) {
        String str;
        if (item == null) {
            return "";
        }
        if (!z) {
            str = GameText.STR_COMBIN_SELECT_ITEM_INFO;
        } else {
            str = GameText2.STR_EQ_UPGRADE_GET_ITEM_INFO;
        }
        StringBuffer stringBuffer = new StringBuffer();
        Vector vector = new Vector();
        item.itemUpgradeDesc(vector);
        stringBuffer.append(Utilities.composeString(vector, -1, 2));
        return Utilities.manageString(str, item.getNameInfo() + "\n" + item.getAllPowerDesc() + item.getEnchantInfo() + "\n" + ((Object) stringBuffer) + "\n");
    }

    public static void doItemCombin_2_2(UIHandler uIHandler, ShopItem shopItem, Item item) {
        UIObject uIObject;
        if (uIHandler == null || shopItem == null || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        uIObject.setShopItem(shopItem);
        uIObject.setItem(item);
        doItemCombin_3(uIHandler, null);
    }

    public static boolean doItemCombin_3(UIHandler uIHandler, UIHandler uIHandler2) {
        PlayerBag playerBag;
        UIObject uIObject;
        ShopItem shopItem;
        String str;
        String str2;
        short s;
        int i;
        Message receiveMsg;
        Message receiveMsg2;
        Player player = myPlayer;
        int i2 = 0;
        if (player == null || (playerBag = player.bag) == null || uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || (shopItem = uIObject.getShopItem()) == null) {
            return false;
        }
        boolean z = uIHandler.getSubType() == 6;
        if (!z) {
            str = GameText.STR_COMBIN_EQUIP;
            str2 = GameText.STR_COMBIN_EQUIP_ASK;
        } else {
            str = GameText2.STR_EQ_UPGRADE_EQUIP;
            str2 = GameText2.STR_COMBIN_EQUIP_ASK;
        }
        if (UIHandler.waitForTwiceSureUI(str, Utilities.manageString(str2, new String[]{shopItem.getNameInfo(), shopItem.getCombinDesc(myPlayer, false)}), 6) == 20) {
            return false;
        }
        int[] moneyArrayValue = getMoneyArrayValue(new int[]{shopItem.getMoneyType(), shopItem.getPrice()});
        if (!Model.checkEnoughMoney(moneyArrayValue[0], moneyArrayValue[1], moneyArrayValue[2])) {
            return false;
        }
        Item item = uIObject.getItem();
        if (item != null) {
            s = item.slotPos;
            i = item.id;
        } else {
            s = -1;
            i = -1;
        }
        if (z) {
            Message message = new Message(11527);
            message.putShort(shopID);
            message.putInt(shopItem.id);
            message.putShort(s);
            message.putInt(i);
            message.putByte(shopItem.combintype);
            if (!MsgHandler.waitForRequest(message) || (receiveMsg2 = MsgHandler.getReceiveMsg()) == null) {
                return false;
            }
            byte b = receiveMsg2.getByte();
            if (b < 0) {
                UIHandler.alertMessage(receiveMsg2.getString());
                return false;
            }
            Model.setPlayerMoney(receiveMsg2.getInt(), receiveMsg2.getInt(), receiveMsg2.getInt(), null);
            byte b2 = receiveMsg2.getByte();
            while (i2 < b2) {
                receiveMsg2.getInt();
                playerBag.removeBagItemByPos(receiveMsg2.getShort(), receiveMsg2.getByte());
                i2++;
            }
            if (b == 1) {
                UIHandler.alertMessage(receiveMsg2.getString());
            } else {
                try {
                    Item.fromBytes(item, receiveMsg2);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                Vector vector = new Vector();
                item.itemUpgradeDesc(vector);
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(Utilities.composeString(vector, -1, 2));
                UIHandler.alertMessage("Tiến bậc nhận: \n" + item.getRewardDesc() + "\n" + ((Object) stringBuffer));
            }
            if (uIHandler != null) {
                uIHandler.notifyLayerAction(151);
            }
            return true;
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createCombinItem(shopID, shopItem, s, i)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        byte b3 = receiveMsg.getByte();
        if (b3 < 0) {
            UIHandler.errorMessage(receiveMsg.getString());
            return false;
        }
        if (b3 == 1) {
            uIObject.setPageObjList(doEnterCombinShop());
            uIHandler.notifyLayerAction(151);
            UIHandler.alertMessage(GameText.STR_COUNTRY_PRICE_ADUST);
            return false;
        }
        Model.setPlayerMoney(receiveMsg.getInt(), receiveMsg.getInt(), receiveMsg.getInt(), null);
        byte b4 = receiveMsg.getByte();
        while (i2 < b4) {
            receiveMsg.getInt();
            playerBag.removeBagItemByPos(receiveMsg.getShort(), receiveMsg.getByte());
            i2++;
        }
        byte b5 = receiveMsg.getByte();
        Item itemFromBytes = Item.fromBytes(receiveMsg);
        if (b5 == 0) {
            playerBag.setItem(itemFromBytes);
            UIHandler.alertMessage(GameText.getText(15), Utilities.manageString(GameText.STR_COMBIN_NEW_ITEM, itemFromBytes.getNameInfo() + "\n" + itemFromBytes.getDesc(myPlayer)), 6, true);
        } else if (b5 == 1) {
            playerBag.setItem(itemFromBytes);
            uIObject.setItem(itemFromBytes);
            doItemCombin_4(uIHandler, itemFromBytes, uIObject.getItem(), uIHandler2, (byte) 1);
        } else if (b5 == 2) {
            boolean z2 = receiveMsg.getBoolean();
            itemFromBytes.setCombinAttribute(receiveMsg, z2);
            Item item2 = uIObject.getItem();
            if (item2 != null && z2) {
                item2.setCombinAttribute2(receiveMsg, z2);
            }
            itemFromBytes.skillDesc = receiveMsg.getString();
            doItemCombin_4(uIHandler, itemFromBytes, item2, uIHandler2, (byte) 2);
        }
        if (uIHandler != null) {
            uIHandler.notifyLayerAction(151);
        }
        return true;
    }

    public static void doItemCombin_4(UIHandler uIHandler, Item item, Item item2, UIHandler uIHandler2, byte b) {
        if (item == null) {
            return;
        }
        if (uIHandler2 == null) {
            uIHandler2 = UIHandler.createAreaMessageWin(null, null, null, UIAction.getUIActionInstance(), (byte) 28, uIHandler);
        }
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        StringBuilder sb = new StringBuilder("");
        sb.append(Utilities.manageString(GameText.STR_COMBIN_FOURTH_GET, item.getNameInfo() + "\n"));
        String string = sb.toString();
        Tool.addChoiceMenu(vector, GameText.STR_COMBIN_CONTINUE, vector2, UIHandler.EVENT_ALL_ITEM_COMBIN_CONTINUE);
        if (b == 1) {
            string = (string + item.getAllPowerDesc()) + GameText.STR_COMBIN_REPLACE_INFO;
        } else if (b == 2) {
            string = (string + Item.getEquipCompareDesc(item, item2, (byte) 2) + "\n") + GameText.STR_COMBIN_REPLACE_ASK;
            Tool.addChoiceMenu(vector, GameText.STR_COMBIN_REPLACE_ALL, vector2, UIHandler.EVENT_ALL_ITEM_COMBIN_REPLACE);
            if (item.isHasPower()) {
                Tool.addChoiceMenu(vector, GameText.STR_COMBIN_REPLACE_POWER, vector2, UIHandler.EVENT_ALL_ITEM_COMBIN_REPLACE_POWER);
            }
            if (!Tool.isNullText(item.skillDesc)) {
                Tool.addChoiceMenu(vector, GameText.STR_COMBIN_REPLACE_SKILL, vector2, UIHandler.EVENT_ALL_ITEM_COMBIN_REPLACE_SKILL);
            }
        }
        Tool.addChoiceMenu(vector, GameText.getText(4), vector2, -1);
        UIHandler.updateAreaMessageWindowInfo(uIHandler2, string, Tool.getStringArrayByVector(vector), vector2);
    }

    public static void doItemCombin_5(UIHandler uIHandler, UIHandler uIHandler2, byte b) {
        UIObject uIObject;
        Message receiveMsg;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null || !MsgHandler.waitForRequest(MsgHandler.createCombinConfirm(b)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return;
        }
        Item itemFromBytes = Item.fromBytes(receiveMsg);
        Player player = myPlayer;
        if (player != null && player.bag != null) {
            myPlayer.bag.setItem(itemFromBytes);
        }
        uIObject.setItem(itemFromBytes);
        doItemCombin_4(uIHandler, itemFromBytes, uIObject.getItem(), uIHandler2, (byte) 1);
    }

    public static Vector doGetIntegralShopList() {
        Message receiveMsg;
        if (!MsgHandler.waitForRequest(MsgHandler.createIntegralShop(shopID)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        Vector vector = new Vector();
        try {
            byte b = receiveMsg.getByte();
            for (int i = 0; i < b; i++) {
                ShopItem shopItem = new ShopItem();
                ShopItem.fromBytesAtts2(shopItem, receiveMsg);
                shopItem.durability = shopItem.durMax;
                if (Define.isIntegralShop(shopID)) {
                    shopItem.integral = receiveMsg.getInt();
                } else if (Define.isArenaShop(shopID)) {
                    shopItem.arenaPoint = receiveMsg.getInt();
                } else if (Define.isSkyArenaShop(shopID)) {
                    shopItem.skyarenaPoint = receiveMsg.getInt();
                }
                shopItem.status = receiveMsg.getShort();
                shopItem.maxBuy = receiveMsg.getShort();
                shopItem.allCount = receiveMsg.getShort();
                vector.addElement(shopItem);
            }
        } catch (Exception unused) {
        }
        return vector;
    }

    public static boolean doIntegralBuy(UIHandler uIHandler, ShopItem shopItem) {
        Player player;
        PlayerBag playerBag;
        int i;
        String strMakeColorString;
        Message receiveMsg;
        if (!SafeLock.doSafeLockVerify() || shopItem == null || (player = myPlayer) == null || (playerBag = player.bag) == null) {
            return false;
        }
        if (shopItem.isStackable()) {
            Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createIntegralBuyForm());
            if (messageWaitForGameForm == null) {
                return false;
            }
            i = messageWaitForGameForm.getInt();
        } else {
            i = 1;
        }
        if (i <= 0) {
            UIHandler.alertMessage(GameText.STR_INTEGRAL_BUY_NUM_NULL);
            return false;
        }
        boolean zIsIntegralShop = Define.isIntegralShop(shopID);
        boolean zIsArenaShop = Define.isArenaShop(shopID);
        boolean zIsSkyArenaShop = Define.isSkyArenaShop(shopID);
        if (zIsIntegralShop) {
            strMakeColorString = PowerString.makeColorString(Utilities.manageString(GameText.STR_INTEGRAL_INFO, (shopItem.integral * i) + ""), 65280);
        } else if (zIsArenaShop) {
            strMakeColorString = PowerString.makeColorString(Utilities.manageString(GameText.STR_INTEGRAL_ARENA_INFO, (shopItem.arenaPoint * i) + ""), 65280);
        } else if (!zIsSkyArenaShop) {
            strMakeColorString = "";
        } else {
            strMakeColorString = PowerString.makeColorString(Utilities.manageString(GameText.STR_INTEGRAL_SKYARENA_INFO, (shopItem.skyarenaPoint * i) + ""), 65280);
        }
        if (UIHandler.waitForTwiceSureUI(GameText.STR_CMD_TYPE_INTEGRAL_BUY, Utilities.manageString(GameText.STR_INTEGRAL_BUY_ASK, new String[]{strMakeColorString, shopItem.getNameInfo(), i + ""}), 3) == 20 || !MsgHandler.waitForRequest(MsgHandler.createIntegralBuy(shopID, shopItem.id, i)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        byte b = receiveMsg.getByte();
        if (b < 0) {
            UIHandler.errorMessage(receiveMsg.getString());
            return false;
        }
        if (b == 2) {
            int i2 = receiveMsg.getInt();
            if (zIsIntegralShop) {
                player.integral = i2;
            } else if (zIsArenaShop) {
                player.arenaPoint = i2;
            } else if (zIsSkyArenaShop) {
                player.skyarenaPoint = i2;
            }
            shopItem.maxBuy = receiveMsg.getShort();
            shopItem.allCount = receiveMsg.getShort();
            return true;
        }
        if (b != 0) {
            return false;
        }
        receiveMsg.getInt();
        receiveMsg.getShort();
        byte b2 = receiveMsg.getByte();
        int i3 = receiveMsg.getInt();
        if (zIsIntegralShop) {
            player.integral = i3;
        } else if (zIsArenaShop) {
            player.arenaPoint = i3;
        } else if (zIsSkyArenaShop) {
            player.skyarenaPoint = i3;
        }
        Item itemClone = shopItem.m427clone();
        itemClone.status = shopItem.status;
        itemClone.setExpireTime(itemClone.ownTime);
        shopItem.maxBuy = receiveMsg.getShort();
        shopItem.allCount = receiveMsg.getShort();
        playerBag.addItem(itemClone, b2);
        int i4 = shopItem.id;
        if (uIHandler != null) {
            uIHandler.notifyLayerAction(151);
        }
        UIHandler.alertMessage(GameText.STR_INTEGRAL_BUY_SUCCESS);
        return true;
    }

    public static void doPartnerFly() {
        Message receiveMsg;
        if (MsgHandler.waitForRequest(MsgHandler.createPartnerFly()) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            MsgHandler.processDataBlockFlagMsg(receiveMsg);
            GameCanvas.setWorldShowMsg(GameText.getText(15), GameText.STR_PARTNERFLY_SUCCESS);
        }
    }

    public static void doPartnerApply() {
        UIHandler.closeAllUI();
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        Tool.addChoiceMenu(vector, GameText.STR_PARTNER_APPLY, vector2, 1);
        Tool.addChoiceMenu(vector, GameText2.STR_FINEMARRY_APPLY, vector2, 2);
        Tool.addChoiceMenu(vector, GameText2.STR_RAREMARRY_APPLY, vector2, 3);
        Tool.addChoiceMenu(vector, GameText2.STR_SMARRY_APPLY, vector2, 4);
        Tool.addChoiceMenu(vector, GameText2.STR_LEGENDMARRY_APPLY, vector2, 5);
        Tool.addChoiceMenu(vector, GameText.getText(4), vector2, -1);
        UIHandler.createAreaMessageWin(GameText.STR_PARTNER_APPLY_INFO, Tool.getStringArrayByVector(vector), vector2, UIAction.getUIActionInstance(), (byte) 29, null);
    }

    public static void doPartnerAdd(byte b) {
        Player player;
        Message receiveMsg;
        Model model;
        if (SafeLock.doSafeLockVerify() && (player = myPlayer) != null) {
            if (!player.isPlayerTeam()) {
                UIHandler.alertMessage(GameText.STR_PARTNER_APPLY_NEED_TEAM);
                return;
            }
            if (myPlayer.getMembers() == null || myPlayer.getMembers().isEmpty()) {
                return;
            }
            Message message = new Message(13557);
            message.putByte(b);
            if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
                int i = receiveMsg.getByte();
                int i2 = receiveMsg.getInt();
                byte b2 = receiveMsg.getByte();
                int i3 = receiveMsg.getInt();
                byte b3 = receiveMsg.getByte();
                PARTNER_ADD_MONEY = new int[]{i, i2};
                int i4 = 0;
                while (true) {
                    if (i4 >= myPlayer.getMembers().size()) {
                        model = null;
                        break;
                    }
                    model = (Model) myPlayer.getMembers().elementAt(i4);
                    if (model != null && model.getType() == 3) {
                        break;
                    } else {
                        i4++;
                    }
                }
                if (model == null) {
                    return;
                }
                if (UIHandler.waitForTwiceSureUI(GameText.STR_PARTNER, Utilities.manageString(GameText.STR_PARTNER_ASK, new String[]{model.getName(), getPartnerAddMoney(), ((int) b3) + "", i3 + Model.getMoneyText(b2)}), 6) == 20) {
                    return;
                }
                Message messageCreatePartnerAdd = MsgHandler.createPartnerAdd();
                messageCreatePartnerAdd.putByte(b);
                if (MsgHandler.waitForRequest(messageCreatePartnerAdd)) {
                    UIHandler.alertMessage(GameText.STR_PARTNER_APPLY_SUCCESS_WAIT);
                }
            }
        }
    }

    public static void doPartnerDel() {
        Player player;
        if (SafeLock.doSafeLockVerify() && (player = myPlayer) != null) {
            if (player.partnerId < 0) {
                UIHandler.alertMessage(GameText.STR_UNPARTNER);
                return;
            }
            UIHandler.closeAllUI();
            if (UIHandler.waitForTwiceSureUI(GameText.STR_PARTNER_DEL, Utilities.manageString(GameText.STR_PARTNER_DEL_ASK, myPlayer.partnerName), 6) != 20 && MsgHandler.waitForRequest(MsgHandler.createPartnerDel())) {
                UIHandler.alertMessage(GameText.STR_PARTNER_DEL_SUCCESS);
            }
        }
    }

    public static boolean isVip(Player player) {
        if (player != null && player.getVipLevel() >= 1) {
            return (player == myPlayer && isVipOverDue(player)) ? false : true;
        }
        return false;
    }

    public static boolean isVipOverDue(Player player) {
        Item item;
        return player == null || player.bag == null || (item = player.bag.getItem(17)) == null || item.expireTime - System.currentTimeMillis() <= 0;
    }

    public static boolean doChangeJobCheck() {
        if (!SafeLock.doSafeLockVerify()) {
            return false;
        }
        GameForm gameFormCreateInputForm = GameForm.createInputForm(60, GameText.getText(15), GameText.STR_PLAYER_CHANGE_JOB_TITLE, "", 6, 0);
        gameFormCreateInputForm.append(GameText.STR_PLAYER_CHANGE_JOB_WARN);
        Message messageWaitForGameForm = GameForm.waitForGameForm(gameFormCreateInputForm);
        return messageWaitForGameForm != null && messageWaitForGameForm.getString().trim().toLowerCase().equals("ok");
    }

    public static String doItemStarSelectMenu(UIHandler uIHandler, Item item, byte b, boolean z, boolean z2) {
        Player player;
        PlayerBag playerBag;
        String strDoGetNextStarInfo = "";
        if (item == null || (player = myPlayer) == null || (playerBag = player.bag) == null) {
            return "";
        }
        if (b == 2 && !SafeLock.doSafeLockVerify()) {
            return "";
        }
        if (b == 2) {
            UIHandler.updateWorldPlayerInfoUI();
            if (uIHandler == null) {
                return "";
            }
            UIHandler parent = uIHandler.getParent();
            if (parent != null) {
                parent.notifyLayerAction(50);
            }
            UIHandler.updateDataToPlayerEquipUI(UIHandler.getUIByType(2), myPlayer, false);
            doItemStarMenu(uIHandler, item, (byte) 1, true, false);
        } else {
            int itemNumByID2 = playerBag.getItemNumByID2(Define.ITEM_ID_STAR_SCROLL);
            if (z2) {
                strDoGetNextStarInfo = item.getRewardDesc() + "\n" + item.getDesc(player);
            } else {
                strDoGetNextStarInfo = doGetNextStarInfo(item, null, itemNumByID2, b, false);
            }
            if (b == 1) {
                Vector vector = new Vector();
                vector.addElement(GameText.getText(4));
                vector.addElement(GameText.STR_ITEM_STAR);
                if (z2 && item.isUpgradeItem) {
                    vector.addElement(GameText2.STR_ITEM_UPGRADE_STAR);
                }
                if (z2) {
                    UIHandler.createAreaMessageWin(strDoGetNextStarInfo, Tool.getStringArrayByVector(vector), new Object[]{item, player}, UIAction.getUIActionInstance(), (byte) 49, uIHandler);
                } else {
                    UIHandler.createAreaMessageWin(strDoGetNextStarInfo, Tool.getStringArrayByVector(vector), new Object[]{item, player}, UIAction.getUIActionInstance(), UIDefine.SUB_TYPE_ITEM_STAR2, uIHandler);
                }
            }
        }
        return strDoGetNextStarInfo;
    }

    public static String doItemStarMenu(UIHandler uIHandler, Item item, byte b, boolean z, boolean z2) {
        Player player;
        PlayerBag playerBag;
        Message receiveMsg;
        String strDoGetNextStarInfo;
        String str;
        if (item == null || (player = myPlayer) == null || (playerBag = player.bag) == null) {
            return "";
        }
        if (b == 2 && !SafeLock.doSafeLockVerify()) {
            return "";
        }
        Message message = new Message(UIHandler.EVENT_PAY_ACHIEVE_LIB_SPRITE);
        message.putShort(item.slotPos);
        message.putInt(item.id);
        message.putByte(b);
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return "";
        }
        byte b2 = receiveMsg.getByte();
        if (b2 < 0) {
            if (b2 == -10) {
                String string = receiveMsg.getString();
                short s = receiveMsg.getShort();
                if (UIHandler.waitForTwiceSureUI(GameText.getText(15), Utilities.manageString(GameText.STR_ITEM_ENTER_SHOP_ASK, string), 3) == 10) {
                    UIHandler.closeAllUI();
                    doBrowseShop(s, null);
                }
            } else if (b2 == -7) {
                UIHandler.closeUIByType(15, 49);
                UIHandler.alertMessage(receiveMsg.getString());
            } else {
                UIHandler.alertMessage(receiveMsg.getString());
            }
            return "";
        }
        if (b == 2) {
            short s2 = receiveMsg.getShort();
            byte b3 = receiveMsg.getByte();
            receiveMsg.getInt();
            if (b3 > 0) {
                playerBag.removeBagItemByPos(s2, b3);
            }
            if (receiveMsg.getBoolean()) {
                Item.fromBytes(item, receiveMsg);
                if (item != null) {
                    player.bag.setItem(item, item.slotPos);
                }
                str = GameText.STR_ITEM_STAR_SUCCEE;
            } else {
                str = GameText.STR_ITEM_STAR_FAIL;
            }
            WorldMessage.delPromptMsg();
            WorldMessage.addPromptMsg(str);
            UIHandler.updateWorldPlayerInfoUI();
            if (uIHandler == null) {
                return "";
            }
            UIHandler parent = uIHandler.getParent();
            if (parent != null) {
                parent.notifyLayerAction(50);
            }
            UIHandler.updateDataToPlayerEquipUI(UIHandler.getUIByType(2), myPlayer, false);
            doItemStarMenu(uIHandler, item, (byte) 1, true, false);
            return "";
        }
        if (!receiveMsg.getBoolean()) {
            return "";
        }
        int itemNumByID2 = playerBag.getItemNumByID2(Define.ITEM_ID_STAR_SCROLL);
        if (z2) {
            strDoGetNextStarInfo = item.getRewardDesc() + "\n" + item.getDesc(player);
        } else {
            strDoGetNextStarInfo = doGetNextStarInfo(item, receiveMsg, itemNumByID2, b, false);
        }
        String str2 = strDoGetNextStarInfo;
        if (b == 1) {
            Vector vector = new Vector();
            vector.addElement(GameText.getText(4));
            vector.addElement(GameText.STR_ITEM_STAR);
            if (z2 && item.isUpgradeItem) {
                vector.addElement(GameText2.STR_ITEM_UPGRADE_STAR);
            }
            if (z2) {
                UIHandler.createAreaMessageWin(str2, Tool.getStringArrayByVector(vector), new Object[]{item, player}, UIAction.getUIActionInstance(), (byte) 49, uIHandler);
            } else {
                UIHandler.createAreaMessageWin(str2, Tool.getStringArrayByVector(vector), new Object[]{item, player}, UIAction.getUIActionInstance(), UIDefine.SUB_TYPE_ITEM_STAR2, uIHandler);
            }
        }
        return str2;
    }

    public static String doItemUpgradeStarMenu(UIHandler uIHandler, Item item, byte b, boolean z) {
        Player player;
        PlayerBag playerBag;
        Message receiveMsg;
        String str;
        String strDoGetNextUpgradeStarInfo = "";
        if (item == null || (player = myPlayer) == null || (playerBag = player.bag) == null) {
            return "";
        }
        if (b == 2 && !SafeLock.doSafeLockVerify()) {
            return "";
        }
        Message message = new Message(11528);
        message.putShort(item.slotPos);
        message.putInt(item.id);
        message.putByte(b);
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return "";
        }
        byte b2 = receiveMsg.getByte();
        if (b2 < 0) {
            if (b2 == -10) {
                String string = receiveMsg.getString();
                short s = receiveMsg.getShort();
                if (UIHandler.waitForTwiceSureUI(GameText.getText(15), Utilities.manageString(GameText.STR_ITEM_ENTER_SHOP_ASK, string), 3) == 10) {
                    UIHandler.closeAllUI();
                    doBrowseShop(s, null);
                }
            } else if (b2 == -7) {
                UIHandler.closeUIByType(15, 74);
                UIHandler.alertMessage(receiveMsg.getString());
            } else {
                UIHandler.alertMessage(receiveMsg.getString());
            }
            return "";
        }
        if (b == 2) {
            short s2 = receiveMsg.getShort();
            byte b3 = receiveMsg.getByte();
            receiveMsg.getInt();
            if (b3 > 0) {
                playerBag.removeBagItemByPos(s2, b3);
            }
            if (receiveMsg.getBoolean()) {
                try {
                    Item.fromItemAscensionUpgradeStarInfo(item, receiveMsg);
                } catch (Exception unused) {
                }
                if (item != null) {
                    player.bag.setItem(item, item.slotPos);
                }
                str = GameText2.STR_ITEM_UPGRADE_STAR_SUCCEE;
            } else {
                str = GameText2.STR_ITEM_UPGRADE_STAR_FAIL;
            }
            uIHandler.close();
            WorldMessage.delPromptMsg();
            WorldMessage.addPromptMsg(str);
            UIHandler.updateWorldPlayerInfoUI();
            if (uIHandler == null) {
                return "";
            }
            UIHandler parent = uIHandler.getParent();
            if (parent != null) {
                parent.notifyLayerAction(50);
            }
            UIHandler.updateDataToPlayerEquipUI(UIHandler.getUIByType(2), myPlayer, false);
            doItemUpgradeStarMenu(uIHandler, item, (byte) 1, true);
        } else if (receiveMsg.getBoolean()) {
            strDoGetNextUpgradeStarInfo = doGetNextUpgradeStarInfo(item, receiveMsg, playerBag.getItemNumByID2(Define.ITEM_ID_UPGRADE_INTENSIFY_SCROLL) + playerBag.getItemNumByID2(Define.ITEM_ID_UPGRAND_INTENSIFY_SCROLL_BIND), b);
            if (b == 1) {
                Vector vector = new Vector();
                vector.addElement(GameText.getText(4));
                if (item.isUpgradeItem) {
                    vector.addElement(GameText2.STR_ITEM_UPGRADE_STAR);
                }
                UIHandler.createAreaMessageWin(strDoGetNextUpgradeStarInfo, Tool.getStringArrayByVector(vector), new Object[]{item, player}, UIAction.getUIActionInstance(), UIDefine.SUB_TYPE_ITEM_UPGRADESTAR, uIHandler);
            }
        }
        return strDoGetNextUpgradeStarInfo;
    }

    public static void doItemStarMenuSelect(UIHandler uIHandler, Item item, String str, Player player) {
        if (uIHandler == null || item == null || player == null) {
            return;
        }
        if (str.equals(GameText.STR_ITEM_STAR)) {
            doItemStarMenu(uIHandler, item, (byte) 1, true, false);
            uIHandler.close();
        } else if (str.equals(GameText2.STR_ITEM_UPGRADE_STAR)) {
            doItemUpgradeStarMenu(uIHandler, item, (byte) 1, true);
            uIHandler.close();
        }
    }

    public static void doItemStar(UIHandler uIHandler, Item item, String str, Player player) {
        if (uIHandler == null || item == null || player == null || !str.equals(GameText.STR_ITEM_STAR)) {
            return;
        }
        doItemStarMenu(uIHandler, item, (byte) 2, true, false);
        uIHandler.close();
    }

    public static void doItemUpgradeStarMenuSelect(UIHandler uIHandler, Item item, String str, Player player) {
        if (uIHandler == null || item == null || player == null || !str.equals(GameText2.STR_ITEM_UPGRADE_STAR)) {
            return;
        }
        doItemUpgradeStarMenu(uIHandler, item, (byte) 2, true);
    }

    public static String doGetNextStarInfo(Item item, Message message, int i, byte b, boolean z) {
        PlayerBag playerBag;
        short s;
        Player player = myPlayer;
        if (player == null || (playerBag = player.bag) == null) {
            return "";
        }
        item.getItemClass();
        StringBuffer stringBuffer = new StringBuffer();
        if (b == 3) {
            stringBuffer.append(GameText.STR_ITEM_STAR_BIND);
        }
        stringBuffer.append(item.getRewardDesc() + "\n");
        byte b2 = message.getByte();
        byte b3 = message.getByte();
        short s2 = message.getShort();
        short s3 = message.getShort();
        short s4 = message.getShort();
        short s5 = message.getShort();
        short s6 = message.getShort();
        short s7 = message.getShort();
        short s8 = message.getShort();
        short s9 = message.getShort();
        if (b == 1) {
            s = s8;
            stringBuffer.append(Utilities.manageString(GameText.STR_ITEM_STAR_NUM, new String[]{getStarInfo(item.star, item.ascensionStar), getStarInfo(b2, item.ascensionStar)}));
        } else {
            s = s8;
            if (b == 3) {
                stringBuffer.append(GameText.STR_ITEM_STAR_CHANGE);
                stringBuffer.append(GameText.getText(212) + ": " + getStarInfo(b2, item.ascensionStar) + "\n");
            }
        }
        if (s2 != 0) {
            stringBuffer.append(Utilities.manageString(GameText.STR_ITEM_STAR_DEF_STR, new String[]{((int) item.def_str) + "", PowerString.makeColorString(((int) s2) + "", getItemStarFontColor(item.def_str, s2))}));
        }
        if (s3 != 0) {
            stringBuffer.append(Utilities.manageString(GameText.STR_ITEM_STAR_DEF_AGI, new String[]{((int) item.def_agi) + "", PowerString.makeColorString(((int) s3) + "", getItemStarFontColor(item.def_agi, s3))}));
        }
        if (s4 != 0) {
            stringBuffer.append(Utilities.manageString(GameText.STR_ITEM_STAR_DEF_MAG, new String[]{((int) item.def_mag) + "", PowerString.makeColorString(((int) s4) + "", getItemStarFontColor(item.def_mag, s4))}));
        }
        if (s5 != 0 && item.power1 != 0 && item.isAscension(item.power1)) {
            short s10 = Item.getpowerValueAdd(item.powerValue1, item.ascensionStar, item.star, item.isBinded(), item.isAscension(item.power1));
            stringBuffer.append(Utilities.manageString(GameText.STR_ITEM_STAR_POWERVALUE1, new String[]{Define.getPowerDesc(item.power1, s10), PowerString.makeColorString(Define.getPowerDesc(item.power1, s5), getItemStarFontColor(s10, s5))}));
        }
        if (s6 != 0 && item.power2 != 0 && item.isAscension(item.power2)) {
            short s11 = Item.getpowerValueAdd(item.powerValue2, item.ascensionStar, item.star, item.isBinded(), item.isAscension(item.power2));
            stringBuffer.append(Utilities.manageString(GameText.STR_ITEM_STAR_POWERVALUE2, new String[]{Define.getPowerDesc(item.power2, s11), PowerString.makeColorString(Define.getPowerDesc(item.power2, s6), getItemStarFontColor(s11, s6))}));
        }
        if (s7 != 0 && item.power3 != 0 && item.isAscension(item.power3)) {
            short s12 = Item.getpowerValueAdd(item.powerValue3, item.ascensionStar, item.star, item.isBinded(), item.isAscension(item.power3));
            stringBuffer.append(Utilities.manageString(GameText.STR_ITEM_STAR_POWERVALUE3, new String[]{Define.getPowerDesc(item.power3, s12), PowerString.makeColorString(Define.getPowerDesc(item.power3, s7), getItemStarFontColor(s12, s7))}));
        }
        if (s != 0 && item.bindPower1 != 0 && item.isAscension(item.bindPower1)) {
            short s13 = Item.getpowerValueAdd(item.bindPowerValue1, item.ascensionStar, item.star, item.isBinded(), item.isAscension(item.bindPower1));
            short s14 = s;
            stringBuffer.append(Utilities.manageString(GameText.STR_ITEM_STAR_BINDPOWER1, new String[]{Define.getPowerDesc(item.bindPower1, s13), PowerString.makeColorString(Define.getPowerDesc(item.bindPower1, s14), getItemStarFontColor(s13, s14))}));
        }
        if (s9 != 0 && item.bindPower2 != 0 && item.isAscension(item.bindPower2)) {
            short s15 = Item.getpowerValueAdd(item.bindPowerValue2, item.ascensionStar, item.star, item.isBinded(), item.isAscension(item.bindPower2));
            stringBuffer.append(Utilities.manageString(GameText.STR_ITEM_STAR_BINDPOWER2, new String[]{Define.getPowerDesc(item.bindPower2, s15), PowerString.makeColorString(Define.getPowerDesc(item.bindPower2, s9), getItemStarFontColor(s15, s9))}));
        }
        if (b == 3) {
            item.star = b2;
            item.def_str = s2;
            item.def_agi = s3;
            item.def_mag = s4;
        }
        if (message.getBoolean()) {
            short s16 = message.getShort();
            short s17 = message.getShort();
            if (s17 != 0) {
                stringBuffer.append(Utilities.manageString(GameText.STR_ITEM_STAR_ATK, new String[]{((int) item.atkMin) + "~" + ((int) item.atkMax), PowerString.makeColorString(((int) s16) + "~" + ((int) s17), getItemStarFontColor(item.atkMax, s17))}));
            }
            if (b == 3) {
                item.atkMin = s16;
                item.atkMax = s17;
                if (item != null) {
                    playerBag.setItem(item, item.slotPos);
                }
                UIHandler.updateDataToPlayerEquipUI(UIHandler.getUIByType(2), myPlayer, false);
            }
        }
        short s18 = message.getShort();
        short s19 = message.getShort();
        short s20 = message.getShort();
        short s21 = message.getShort();
        item.upgradeAscensionStar = message.getByte();
        item.upgradeStar = message.getByte();
        if (z) {
            byte b4 = (byte) (item.upgradeStar + 1);
            if (b == 1) {
                stringBuffer.append(Utilities.manageString(GameText2.STR_ITEM_UPGRADESTAR_NUM, new String[]{PowerString.makeColorString(getStarInfo(item.upgradeStar, item.upgradeAscensionStar), 4177151), PowerString.makeColorString(getStarInfo(b4, item.upgradeAscensionStar), 4177151)}));
            } else if (b == 3) {
                stringBuffer.append(GameText.STR_ITEM_STAR_CHANGE);
                stringBuffer.append(GameText.getText(212) + ": " + getStarInfo(item.upgradeStar, item.upgradeAscensionStar) + "\n");
            }
            if (s18 != 0 && item.power4 != 0 && item.isAscension(item.power4)) {
                short s22 = Item.getpowerValueAdd(item.powerValue4, item.upgradeAscensionStar, item.upgradeStar, item.isBinded(), item.isAscension(item.power4));
                stringBuffer.append(Utilities.manageString(GameText2.STR_ITEM_STAR_POWERVALUE4, new String[]{PowerString.makeColorString(Define.getPowerDesc(item.power4, s22), 4177151), PowerString.makeColorString(Define.getPowerDesc(item.power4, s18), getItemStarFontColor(s22, s18))}));
            }
            if (s19 != 0 && item.power5 != 0 && item.isAscension(item.power5)) {
                short s23 = Item.getpowerValueAdd(item.powerValue5, item.upgradeAscensionStar, item.upgradeStar, item.isBinded(), item.isAscension(item.power5));
                stringBuffer.append(Utilities.manageString(GameText2.STR_ITEM_STAR_POWERVALUE5, new String[]{PowerString.makeColorString(Define.getPowerDesc(item.power5, s23), 4177151), PowerString.makeColorString(Define.getPowerDesc(item.power5, s19), getItemStarFontColor(s23, s19))}));
            }
            if (s20 != 0 && item.power6 != 0 && item.isAscension(item.power6)) {
                short s24 = Item.getpowerValueAdd(item.powerValue6, item.upgradeAscensionStar, item.upgradeStar, item.isBinded(), item.isAscension(item.power6));
                stringBuffer.append(Utilities.manageString(GameText2.STR_ITEM_STAR_POWERVALUE6, new String[]{Define.getPowerDesc(item.power6, s24), PowerString.makeColorString(Define.getPowerDesc(item.power6, s20), getItemStarFontColor(s24, s20))}));
            }
            if (s21 != 0 && item.power7 != 0 && item.isAscension(item.power7)) {
                short s25 = Item.getpowerValueAdd(item.powerValue7, item.upgradeAscensionStar, item.upgradeStar, item.isBinded(), item.isAscension(item.power7));
                stringBuffer.append(Utilities.manageString(GameText2.STR_ITEM_STAR_POWERVALUE7, new String[]{Define.getPowerDesc(item.power7, s25), PowerString.makeColorString(Define.getPowerDesc(item.power7, s21), getItemStarFontColor(s25, s21))}));
            }
        }
        if (b == 1) {
            stringBuffer.append(Utilities.manageString("\nVé Thăng Sao còn dư:  /cFFFF00%U/p  \n", i + ""));
            stringBuffer.append(Utilities.manageString(GameText.STR_ITEM_STAR_USE_INFO, ((int) b3) + ""));
        }
        return stringBuffer.toString();
    }

    public static String doGetNextUpgradeStarInfo(Item item, Message message, int i, byte b) {
        Player player;
        PlayerBag playerBag;
        if (item == null || message == null || (player = myPlayer) == null || (playerBag = player.bag) == null) {
            return "";
        }
        item.getItemClass();
        StringBuffer stringBuffer = new StringBuffer();
        if (b == 3) {
            stringBuffer.append(GameText.STR_ITEM_STAR_BIND);
        }
        stringBuffer.append(item.getRewardDesc() + "\n");
        message.getByte();
        byte b2 = message.getByte();
        message.getShort();
        message.getShort();
        message.getShort();
        message.getShort();
        message.getShort();
        message.getShort();
        message.getShort();
        message.getShort();
        if (message.getBoolean()) {
            short s = message.getShort();
            short s2 = message.getShort();
            if (s2 != 0) {
                stringBuffer.append(Utilities.manageString(GameText.STR_ITEM_STAR_ATK, new String[]{((int) item.atkMin) + "~" + ((int) item.atkMax), PowerString.makeColorString(((int) s) + "~" + ((int) s2), getItemStarFontColor(item.atkMax, s2))}));
            }
            if (b == 3) {
                item.atkMin = s;
                item.atkMax = s2;
                if (item != null) {
                    playerBag.setItem(item, item.slotPos);
                }
                UIHandler.updateDataToPlayerEquipUI(UIHandler.getUIByType(2), myPlayer, false);
            }
        }
        short s3 = message.getShort();
        short s4 = message.getShort();
        short s5 = message.getShort();
        short s6 = message.getShort();
        item.upgradeAscensionStar = message.getByte();
        item.upgradeStar = message.getByte();
        Tool.debug("iiitem.powerValue4=" + ((int) item.powerValue4) + ",item.powerValue5=" + ((int) item.powerValue5) + ",item.powerValue6=" + ((int) item.powerValue6) + ",item.powerValue7=" + ((int) item.powerValue7));
        if (b == 3) {
            item.powerValue4 = s3;
            item.powerValue5 = s4;
            item.powerValue6 = s5;
            item.powerValue7 = s6;
        }
        byte b3 = (byte) (item.upgradeStar + 1);
        if (b == 1) {
            stringBuffer.append(Utilities.manageString(GameText2.STR_ITEM_UPGRADESTAR_NUM, new String[]{PowerString.makeColorString(getStarInfo(item.upgradeStar, item.upgradeAscensionStar) + "", 4177151), PowerString.makeColorString(getStarInfo(b3, item.upgradeAscensionStar) + "", 4177151)}));
        } else if (b == 3) {
            stringBuffer.append(GameText.STR_ITEM_STAR_CHANGE);
            stringBuffer.append(GameText.getText(212) + ": " + getStarInfo(item.upgradeStar, item.upgradeAscensionStar) + "\n");
        }
        if (s3 != 0 && item.power4 != 0 && item.isAscension(item.power4)) {
            short s7 = Item.getpowerValueAdd(item.powerValue4, item.upgradeAscensionStar, item.upgradeStar, item.isBinded(), item.isAscension(item.power4));
            stringBuffer.append(Utilities.manageString(GameText2.STR_ITEM_STAR_POWERVALUE4, new String[]{Define.getPowerDesc(item.power4, s7), PowerString.makeColorString(Define.getPowerDesc(item.power4, s3), getItemStarFontColor(s7, s3))}));
        }
        if (s4 != 0 && item.power5 != 0 && item.isAscension(item.power5)) {
            short s8 = Item.getpowerValueAdd(item.powerValue5, item.upgradeAscensionStar, item.upgradeStar, item.isBinded(), item.isAscension(item.power5));
            stringBuffer.append(Utilities.manageString(GameText2.STR_ITEM_STAR_POWERVALUE5, new String[]{Define.getPowerDesc(item.power5, s8), PowerString.makeColorString(Define.getPowerDesc(item.power5, s4), getItemStarFontColor(s8, s4))}));
        }
        if (s5 != 0 && item.power6 != 0 && item.isAscension(item.power6)) {
            short s9 = Item.getpowerValueAdd(item.powerValue6, item.upgradeAscensionStar, item.upgradeStar, item.isBinded(), item.isAscension(item.power6));
            stringBuffer.append(Utilities.manageString(GameText2.STR_ITEM_STAR_POWERVALUE6, new String[]{Define.getPowerDesc(item.power6, s9), PowerString.makeColorString(Define.getPowerDesc(item.power6, s5), getItemStarFontColor(s9, s5))}));
        }
        if (s6 != 0 && item.power7 != 0 && item.isAscension(item.power7)) {
            short s10 = Item.getpowerValueAdd(item.powerValue7, item.upgradeAscensionStar, item.upgradeStar, item.isBinded(), item.isAscension(item.power7));
            stringBuffer.append(Utilities.manageString(GameText2.STR_ITEM_STAR_POWERVALUE7, new String[]{Define.getPowerDesc(item.power7, s10), PowerString.makeColorString(Define.getPowerDesc(item.power7, s6), getItemStarFontColor(s10, s6))}));
        }
        if (b == 1) {
            stringBuffer.append(Utilities.manageString("\nCuộn T.Bậc Tăng Sao còn: /cFFFF00%U/p  \n", i + ""));
            stringBuffer.append(Utilities.manageString(GameText.STR_ITEM_STAR_USE_INFO, ((int) b2) + ""));
        }
        return stringBuffer.toString();
    }

    public static String getStarInfo(byte b, byte b2) {
        if (b2 <= 0) {
            return "Không";
        }
        if (b < 0) {
            return "";
        }
        if (b == 0) {
            return "☆";
        }
        if (b == 1) {
            return "★";
        }
        if (b == 2) {
            return "★★";
        }
        if (b == 3) {
            return "★★★";
        }
        if (b == 4) {
            return "★★★★";
        }
        if (b == 5) {
            return "★★★★★";
        }
        return "★×" + ((int) b);
    }

    public static String getUpgradeStarInfo(byte b, byte b2) {
        String str;
        if (b2 <= 0 || b < 0) {
            return "";
        }
        if (b == 0) {
            str = "☆";
        } else if (b == 1) {
            str = "★";
        } else if (b == 2) {
            str = "★★";
        } else if (b == 3) {
            str = "★★★";
        } else if (b == 4) {
            str = "★★★★";
        } else if (b == 5) {
            str = "★★★★★";
        } else {
            str = "★x" + ((int) b);
        }
        return PowerString.makeColorString(str, 4177151);
    }

    public static void doLoginRewardAsk(String str) {
        UIHandler uIHandlerCreateTwiceSureUI = UIHandler.createTwiceSureUI(GameText.getText(15), str, GameText.getText(23), GameText.getText(4), 6);
        uIHandlerCreateTwiceSureUI.setSubType((short) 7);
        uIHandlerCreateTwiceSureUI.setStatusFlag(false, 512);
    }

    public static boolean isShowSrpiteGuide() {
        Player player = myPlayer;
        return (player == null || player.isSettingBit(32768) || !SpriteGuide.isSpriteGuideReach()) ? false : true;
    }

    public static boolean isShowSrpiteGuideGlint() {
        return isShowSrpiteGuide() && ChatUp.isShowGlint;
    }

    public static boolean isShowOnLineReward() {
        return OnLineReWard.isShowIcon;
    }

    public static boolean isShowOnLineRewardPro() {
        return OnLineReWard.getInstance() != null && OnLineReWard.getInstance().doShowPrompt();
    }

    public static boolean isShowLoginLotteryDraw() {
        return LoginLotteryDraw.showInWorld();
    }

    public static boolean isShowisChargeActivity() {
        return ChargeActivity.isChargeActivityOpen;
    }

    public static boolean isShowWorldShop() {
        Player player = myPlayer;
        return player != null && player.getLevel() >= 5;
    }

    public static boolean isShowFeedbackApp() {
        return FeedbackApp.FeedbackApp_isOpen;
    }

    public static boolean isShowShowPopupEvent() {
        return FeedbackApp.ShowPopupEvent_isOpen;
    }

    public static boolean isShowFormation() {
        Player player = myPlayer;
        return player != null && Skill.isformationopen && player.isPlayerTeam() && player.formationSkill != null;
    }

    public static int doGetLevelImageSetIndex(boolean z, byte b) {
        if (!z) {
            Player player = myPlayer;
            if (player == null) {
                return 1;
            }
            b = player.getLevel2();
        }
        if (b <= 0) {
            return 0;
        }
        return (b <= 0 || b > 96) ? 2 : 1;
    }

    public static void doAutoEquipUpdatedata(Message message) {
        Player player;
        if (message == null || (player = myPlayer) == null) {
            return;
        }
        PlayerBag playerBag = player.bag;
        if (playerBag == null) {
            playerBag = new PlayerBag(player);
            player.setBag(playerBag);
        } else {
            playerBag.clearEquipAndBagItem();
        }
        new Vector();
        playerBag.initBagItem(MsgHandler.processDataPlayerItemMsg(message));
        player.skillList = MsgHandler.processDataPlayerSkillMsg(message, true);
        player.fromItemSetData(message);
        player.fromAutoEquipSkillData(message);
        player.setIcon1(message.getLong());
        player.setIcon2(message.getLong());
        player.setIcon3(message.getLong());
        player.refreshWorldSprite();
        UIHandler.updateWorldPlayerInfoUI();
    }

    public static boolean isHasVipItem() {
        PlayerBag playerBag;
        Player player = myPlayer;
        return (player == null || (playerBag = player.bag) == null || playerBag.getItem(17) == null) ? false : true;
    }

    public static void doImgCheckLogin(byte[] bArr, byte b) {
        GameForm gameFormCreateImgCheckLoginForm = GameForm.createImgCheckLoginForm(bArr, b);
        Message messageWaitForGameForm = GameForm.waitForGameForm(gameFormCreateImgCheckLoginForm);
        if (messageWaitForGameForm == null) {
            if (gameFormCreateImgCheckLoginForm.isStatus(2)) {
                if (b == 1) {
                    doLoginServer((byte) 2);
                    return;
                } else if (b == 2) {
                    changeStage(5);
                    return;
                } else {
                    if (b != 3) {
                        return;
                    }
                    UIHandler.createTouristUI();
                    return;
                }
            }
            if (gameFormCreateImgCheckLoginForm.isStatus(4)) {
                if (b == 1) {
                    changeStage(11);
                    return;
                } else if (b == 2) {
                    doLoginServer((byte) 1);
                    return;
                } else {
                    if (b != 3) {
                        return;
                    }
                    doTourist(toursex, tourstyle, tourjob);
                    return;
                }
            }
            return;
        }
        String string = messageWaitForGameForm.getString();
        if (b == 1) {
            strImgCheck = string;
            changeStage(11);
        } else if (b == 2) {
            strImgCreate = string;
            doLoginServer((byte) 1);
        } else {
            if (b != 3) {
                return;
            }
            strImgAutoCheck = string;
            doTourist(toursex, tourstyle, tourjob);
        }
    }

    public static void doGetWardItem() {
        Message receiveMsg;
        if (MsgHandler.waitForRequest(new Message(12029)) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            UIHandler.alertMessage(MsgHandler.processAddItemMsg(receiveMsg, 2));
        }
    }

    public static void doWorldTouristFiveLevel() {
        Player player;
        if (GameCanvas.gStage == 20 && (player = myPlayer) != null && player.isTourist() && player.getLevel() == 5) {
            doModifyTourist(true, false);
        } else {
            UIHandler.createWorldPlayerInfoUI(myPlayer, -1);
        }
    }

    public static void doGetRandomNpcAward() {
        Message receiveMsg;
        Message message = new Message(12030);
        message.putInt(npcid);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            UIHandler.alertMessage(MsgHandler.processAddItemMsg(receiveMsg, 2));
        }
    }

    public static void doRegisterFormControl(UIHandler uIHandler) {
        Message receiveMsg;
        String string;
        String string2;
        if (uIHandler != null) {
            Tool.debug("GameWorld doRegisterFormControl=" + uIHandler.getType());
        }
        if (!MsgHandler.openLoginServer()) {
            UIHandler.alertMessage(GameText.STR_CONNECT_FAIL_TRY);
            return;
        }
        Message message = new Message(5015);
        message.putInt(CP_ID);
        message.putInt(VERSION);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            boolean z = receiveMsg.getBoolean();
            String string3 = "";
            if (!z) {
                string = "";
                string2 = string;
            } else {
                string = receiveMsg.getString();
                string2 = receiveMsg.getString();
            }
            boolean z2 = receiveMsg.getBoolean();
            if (z2) {
                string3 = receiveMsg.getString();
            }
            if (z) {
                if (z2) {
                    GameForm.createRegisterInviteForm2(string, string2, string3).setUI(uIHandler);
                    return;
                } else {
                    GameForm.createRegisterForm2(string, string2).setUI(uIHandler);
                    return;
                }
            }
            if (z2) {
                GameForm.createRegisterInviteForm(string3).setUI(uIHandler);
            } else {
                GameForm.createRegisterForm().setUI(uIHandler);
            }
        }
    }

    public static void doTradePlatSSOLink() {
        Message receiveMsg;
        if (MsgHandler.waitForRequest(new Message(UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM16)) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            byte b = receiveMsg.getByte();
            String string = receiveMsg.getString();
            if (b < 0) {
                UIHandler.alertMessage(string);
            } else {
                Tool.platformRequest(string);
            }
        }
    }

    public static void doCommunityLink() {
        Tool.platformRequest("http://bbs.good321.net/mobile/user.html");
    }

    public static void doTradePlatSSOReq() {
        MsgHandler.waitForRequest(new Message(UIDefine.EVENT_LOGIN_LOTTERYDRAW_ITEM16));
    }

    public static boolean doOpenSkillAlert() {
        Player player = myPlayer;
        return player != null && player.getLevel() <= 8 && OPEN_SKILLSHOP_ALERT_FIRST;
    }

    public static void doTaskGetPet(short s) {
        PlayerBag playerBag;
        Item item;
        Player player = myPlayer;
        if (player == null || (playerBag = player.bag) == null || (item = playerBag.getItem(s)) == null || item.power1 != 109) {
            return;
        }
        doWorldUseItemAction(player, item, false, null, null);
        UIHandler.closeAllUI();
        UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_SYSTEM_REFLASH);
    }

    public static void doGetInvite() {
        Message receiveMsg;
        if (MsgHandler.waitForRequest(new Message(16018)) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            UIHandler.alertMessage(receiveMsg.getString());
        }
    }

    public static void updatePlayerMoney(Message message) {
        int i = message.getInt();
        int i2 = message.getInt();
        int i3 = message.getInt();
        Player player = myPlayer;
        if (player == null) {
            return;
        }
        player.money1 = i;
        player.money2 = i2;
        player.money3 = i3;
    }

    public static void doAutoMove(Message message) {
        Player player = myPlayer;
        if (player == null) {
            return;
        }
        MsgHandler.processDataBlockFlagMsg(message);
        if (message.getByte() < 0) {
            UIHandler.alertMessage(message.getString());
        } else {
            player.fromBytesByAutoMove(message);
            UIHandler.closeAllUI();
        }
    }

    public static void doGetIsOpen(Message message) {
        UIHandler uIByType;
        short s = message.getShort();
        boolean z = message.getBoolean();
        Player player = myPlayer;
        if (player == null) {
            return;
        }
        if (s == 1) {
            OnLineReWard.isShowIcon = z;
            if (!OnLineReWard.isShowIcon && (uIByType = UIHandler.getUIByType(162)) != null) {
                uIByType.close();
            }
            UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
            return;
        }
        if (s == 2) {
            LoginLotteryDraw.isOpen = z;
            if (!LoginLotteryDraw.isOpen) {
                UIHandler uIByType2 = UIHandler.getUIByType(160);
                if (uIByType2 != null) {
                    uIByType2.close();
                }
                GameCanvas.loginLotteryDraw = null;
                changeStage(20);
            }
            UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
            return;
        }
        if (s != 12) {
            switch (s) {
                case 4:
                    ChargeActivity.isChargeActivityOpen = z;
                    UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
                    break;
                case 5:
                    Enchant.isOpen = z;
                    break;
                case 6:
                    Skill.isformationopen = z;
                    if (!z) {
                        player.formationList = null;
                        player.formationSkill = null;
                    }
                    UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
                    break;
                case 7:
                    UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
                    break;
                case 8:
                    PayInfo.isMo9AutoPayOpen = z;
                    break;
                case 9:
                    Authentication.isAuthenticationShow = z;
                    break;
                case 10:
                    Item.isUpgradeItemOpen = z;
                    break;
                default:
                    switch (s) {
                        case 21:
                            Notice.isOpen = z;
                            UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
                            break;
                        case 22:
                            Daily.isOpen = z;
                            UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
                            break;
                        case 23:
                            FeedbackApp.FeedbackApp_isOpen = z;
                            UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
                            break;
                        case 24:
                            FeedbackApp.ShowPopupEvent_isOpen = z;
                            UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
                            break;
                        case 25:
                            isShowRequestList = z;
                        case 26:
                            isShowActivityList = z;
                        case 27:
                            isShowRelation = z;
                            break;
                    }
                    break;
            }
            return;
        }
        CostReward.isCostRewardOPen = z;
    }

    public static void doChestUseHighKey() {
        PlayerBag playerBag;
        Message receiveMsg;
        Player player = myPlayer;
        if (player == null || (playerBag = player.bag) == null) {
            return;
        }
        UIHandler uIByType = UIHandler.getUIByType(4);
        if (uIByType != null) {
            uIByType.close();
        }
        if (MsgHandler.waitForRequest(new Message(12039)) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            short s = receiveMsg.getShort();
            byte b = receiveMsg.getByte();
            receiveMsg.getInt();
            short s2 = receiveMsg.getShort();
            playerBag.removeBagItemByPos(s, b);
            playerBag.removeBagItemByPos(s2, 1);
            UIHandler.alertMessage(MsgHandler.processAddItemMsg(receiveMsg, 2));
            UIHandler uIByType2 = UIHandler.getUIByType(2);
            if (uIByType2 != null) {
                uIByType2.notifyLayerAction(150);
            }
            UIHandler uIByType3 = UIHandler.getUIByType(35);
            if (uIByType3 != null) {
                UIHandler.updateDataToWorldItemListUI(uIByType3, player);
            }
        }
    }

    public static void doIdentifyUseHighKey(short s) {
        PlayerBag playerBag;
        Item item;
        Player player = myPlayer;
        if (player == null || (playerBag = player.bag) == null || (item = playerBag.getItem(s)) == null) {
            return;
        }
        UIHandler uIByType = UIHandler.getUIByType(2);
        UIHandler uIByType2 = UIHandler.getUIByType(15, 17);
        UIHandler uIByType3 = UIHandler.getUIByType(4);
        if (uIByType3 != null) {
            uIByType3.close();
        }
        doWorldIdentifyItemAction(uIByType, player, item, uIByType2, true);
    }

    public static void doPushFirstInstance() {
        if (!MsgHandler.isOpenLoginConn() && !MsgHandler.openLoginServer()) {
            UIHandler.alertMessage(GameText.STR_CONNECT_FAIL_TRY);
            return;
        }
        Message message = new Message(5017);
        String phoneStatus = com.lori.common.Tool.getPhoneStatus();
        message.putInt(CP_ID);
        message.putInt(2);
        message.putString(phoneStatus);
        message.putString("手机唯一码");
        MsgHandler.sendRequest(message);
        GameStore.isFirstInstance = true;
        GameStore.saveSystem();
    }

    public static void doMobileTrafficCard(Item item) {
        Player player;
        PlayerBag playerBag;
        Message messageWaitForGameForm;
        Message receiveMsg;
        if (item == null || (player = myPlayer) == null || (playerBag = player.bag) == null || (messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createInputForm(73, GameText.STR_INPUT, GameText2.STR_MOBILE_TRAFFIC_CARD_PHOTO_TITLE, "", 50, 0))) == null) {
            return;
        }
        String string = messageWaitForGameForm.getString();
        if (Tool.isNullText(string)) {
            return;
        }
        Message message = new Message(12044);
        message.putInt(item.id);
        message.putShort(item.slotPos);
        message.putString(string);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            byte b = receiveMsg.getByte();
            UIHandler.alertMessage(receiveMsg.getString());
            if (b >= 0) {
                playerBag.removeBagItemByPos(item.slotPos, 1);
            }
        }
    }

    public static boolean isGameAccelerateMode() {
        Player player = myPlayer;
        return player != null && player.isSettingBit(134217728);
    }

    public static String GetChannelHelp() {
        Message receiveMsg;
        if (!MsgHandler.isOpenLoginConn() && !MsgHandler.openLoginServer()) {
            UIHandler.alertMessage(GameText.STR_CONNECT_FAIL_TRY);
            return null;
        }
        Message message = new Message(10024);
        message.putShort(CP_ID);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            return receiveMsg.getString();
        }
        return null;
    }

    public static Boolean MenuAccountCancellationt() {
        Message receiveMsg;
        if (!MsgHandler.isOpenLoginConn() && !MsgHandler.openLoginServer()) {
            UIHandler.alertMessage(GameText.STR_CONNECT_FAIL_TRY);
            return null;
        }
        Message message = new Message(10026);
        message.putShort((short) 30001);
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        if (receiveMsg.getByte() < 0) {
            UIHandler.alertMessage(receiveMsg.getString());
            return false;
        }
        return true;
    }
}
