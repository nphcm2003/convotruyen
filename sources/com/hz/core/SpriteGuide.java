package com.hz.core;

import com.hz.actor.ListPlayer;
import com.hz.actor.MyPet;
import com.hz.actor.NPC;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.gui.GContainer;
import com.hz.gui.GIcon;
import com.hz.gui.GLabel;
import com.hz.gui.GWidget;
import com.hz.gui.GWindow;
import com.hz.main.GameText;
import com.hz.main.GameText2;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.WorldPanel;
import com.hz.net.Message;
import com.hz.ui.UIAction;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.util.Vector;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class SpriteGuide {
    public static final byte GUIDE_ADDATTRIBUTE = 4;
    public static final byte GUIDE_AUTO_ACTIVE = 3;
    public static final byte GUIDE_BAG_EQUIP = 2;
    public static final int GUIDE_CHAT_UP = 1003;
    public static final byte GUIDE_COUNTRY_LIST = 10;
    public static final byte GUIDE_LEARN_SKILL = 8;
    public static final byte GUIDE_MAIL = 9;
    public static final byte GUIDE_MILESTONE = 13;
    public static final byte GUIDE_PET_DIE = 5;
    public static final byte GUIDE_PET_EVOLVE = 11;
    public static final int GUIDE_QQ_DIAMOND = 1004;
    public static final byte GUIDE_REPAIR_EQUIP = 1;
    public static final int GUIDE_SEE_OTHER = 1000;
    public static final int GUIDE_SERVICE_EMAIL = 1002;
    public static final int GUIDE_STRATEGY = 1001;
    public static final byte GUIDE_TASK_ACCEPT = 7;
    public static final byte GUIDE_TASK_PROCEED = 6;
    public static final byte GUIDE_VITALITY = 12;
    public static byte HELPER_PHIZ = 0;
    public static final byte HELPER_PHIZ_ANGRY = 2;
    public static final byte HELPER_PHIZ_HAPPY = 4;
    public static final byte HELPER_PHIZ_NONE = 3;
    public static final byte HELPER_PHIZ_SAD = 1;
    public static final byte HELPER_PHIZ_WELFARE = 5;
    public static final short IMG_SET_SPRITEGUIDE = 209;
    public static final byte SPRITE_GUIDE_SHOW_LEVEL = 3;
    public static final byte SPRITE_GUIDE_TYPE2 = 2;
    public static final byte SPRITE_GUIDE_TYPE3 = 3;
    public static Image srpiteGuide;
    public int acceptmapid;
    public short acceptmissionID;
    public int acceptnpcid;
    public byte chapterId;
    public int equipslotpos;
    public byte facetype;
    public byte guidetype;
    public boolean hasStrategy;
    public boolean hasguidetype;
    public short missionID;
    public short partId;
    public PetEvolve petEvolve;
    public int repairitemslotpos;
    public int serviceEmailNum;
    public int serviceEmailSumNum;
    public int skillmapid;
    public int skillnpcid;
    public Vector strategyList;
    public int strategysize;
    public byte type;

    public static void doSpriteGuide(byte b, UIHandler uIHandler, SpriteGuide spriteGuide) {
        Message receiveMsg;
        String str;
        if (GameWorld.myPlayer == null) {
            return;
        }
        if (!isSpriteGuideReach()) {
            if (uIHandler != null) {
                uIHandler.close();
            }
            UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
            return;
        }
        SpriteGuide spriteGuide2 = spriteGuide == null ? new SpriteGuide() : spriteGuide;
        if (uIHandler != null) {
            uIHandler.getUIObject();
        }
        byte b2 = spriteGuide != null ? spriteGuide.guidetype : (byte) 0;
        Message message = new Message(11077);
        message.putByte(b);
        message.putByte(b2);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                if (uIHandler != null) {
                    uIHandler.close();
                    return;
                }
                return;
            }
            if (b != 2) {
                if (b == 3) {
                    spriteGuide2.strategysize = receiveMsg.getInt();
                    spriteGuide2.strategyList = new Vector();
                    if (spriteGuide2.strategysize > 0) {
                        for (int i = 0; i < spriteGuide2.strategysize; i++) {
                            spriteGuide2.strategyList.addElement(InfoData.fromBytes(receiveMsg));
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            byte b3 = receiveMsg.getByte();
            spriteGuide2.guidetype = b3;
            if (b3 == 1) {
                spriteGuide2.repairitemslotpos = receiveMsg.getInt();
            } else if (b3 == 2) {
                spriteGuide2.equipslotpos = receiveMsg.getInt();
            } else if (b3 == 3 || b3 == 5) {
                receiveMsg.getInt();
            } else if (b3 == 6) {
                spriteGuide2.missionID = receiveMsg.getShort();
            } else if (b3 == 7) {
                spriteGuide2.acceptmissionID = receiveMsg.getShort();
                spriteGuide2.acceptmapid = receiveMsg.getInt();
                spriteGuide2.acceptnpcid = receiveMsg.getInt();
            } else if (b3 == 8) {
                spriteGuide2.skillmapid = receiveMsg.getInt();
                spriteGuide2.skillnpcid = receiveMsg.getInt();
            } else if (b3 == 11) {
                spriteGuide2.petEvolve = PetEvolve.doGetPetEvolveData(receiveMsg, false);
            } else if (b3 == 13) {
                spriteGuide2.chapterId = receiveMsg.getByte();
                spriteGuide2.partId = receiveMsg.getShort();
            }
            String string = receiveMsg.getString();
            String string2 = receiveMsg.getString();
            spriteGuide2.hasguidetype = receiveMsg.getBoolean();
            spriteGuide2.hasStrategy = receiveMsg.getBoolean();
            spriteGuide2.serviceEmailNum = receiveMsg.getInt();
            spriteGuide2.serviceEmailSumNum = receiveMsg.getInt();
            byte b4 = receiveMsg.getByte();
            spriteGuide2.facetype = b4;
            doSetHelperPhiz(b4);
            Vector vector = new Vector();
            Vector vector2 = new Vector();
            if (spriteGuide2.hasguidetype) {
                vector.addElement(new Object[]{string2});
                vector2.addElement(new Integer(spriteGuide2.guidetype));
                vector.addElement(new Object[]{GameText.STR_SPRITE_GUIDE_OTHER});
                vector2.addElement(new Integer(1000));
            }
            if (GameWorld.isQQVip) {
                vector.addElement(new Object[]{GameText.STR_QQ_DIAMOND_PRIVILEGE});
                vector2.addElement(new Integer(1004));
            }
            vector.addElement(new Object[]{"Liên hệ CS", new Integer(spriteGuide2.serviceEmailNum)});
            vector2.addElement(new Integer(1002));
            if (Tool.isBit(256, GameWorld.loginSetting)) {
                if (!GameWorld.isShowSrpiteGuideGlint()) {
                    str = GameText2.STR_CHAT_UP;
                } else {
                    str = "Đạp Tiên(Tin mới)";
                }
                vector.addElement(new Object[]{str});
                vector2.addElement(new Integer(1003));
            }
            UIObject uIObject = new UIObject(null);
            uIObject.setSpriteguide(spriteGuide2);
            if (srpiteGuide == null) {
                srpiteGuide = Utilities.readPNGFile("/common/209.png");
            }
            if (uIHandler == null) {
                UIHandler.createMissionUI(GameText.STR_SPRITE_GUIDE, string, vector, vector2, null, (byte) 15, uIObject);
            } else {
                UIHandler.updateDataToMissionUI(uIHandler, GameText.STR_SPRITE_GUIDE, string, vector, vector2);
                uIHandler.show();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static boolean doMenuButton(UIHandler uIHandler, SpriteGuide spriteGuide, int i) {
        Player player;
        PlayerBag playerBag;
        GLabel gLabel;
        GWindow gWindow;
        GWidget javaChild;
        GWindow gWindow2;
        GWindow gWindow3;
        GWidget gWidgetByEventType;
        GWidget gWidgetByEventType2;
        GWindow gWindowByEventType;
        GWidget javaChildByEvent;
        GWindow gWindowByEventType2;
        GWidget gWidget;
        Object obj;
        Object[] objArrDoViewGameHelp;
        Vector vector;
        if (uIHandler == null || spriteGuide == null || (player = GameWorld.myPlayer) == null || (playerBag = player.bag) == null) {
            return false;
        }
        if (i != 13) {
            UIHandler uIByType = null;
            switch (i) {
                case 1:
                    Item item = playerBag.getItem(spriteGuide.repairitemslotpos);
                    if (item != null && UIHandler.waitForTwiceSureUI(GameText.getText(15), GameText.STR_REPAIR_EQUIP_ASK, 3) == 10) {
                        if (GameWorld.doWorldUseItemAction(player, item, true)) {
                            UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
                        }
                        uIHandler.close();
                    } else {
                        UIHandler.alertMessage(GameText.STR_REPAIR_EQUIP_INFO);
                        uIHandler.close();
                    }
                    break;
                case 2:
                    UIHandler.createWorldEquipUI(GameWorld.myPlayer, 0);
                    UIHandler uIByType2 = UIHandler.getUIByType(2);
                    if (spriteGuide.equipslotpos >= 60 && (gWindow2 = (GWindow) uIByType2.getGWidgetByEventType(32)) != null) {
                        gWindow2.setFocus(1);
                        UIHandler.updateDataToMyPlayerBag(uIByType2, player);
                        spriteGuide.equipslotpos -= 30;
                    }
                    if (uIByType2 != null && (gWindow = (GWindow) uIByType2.getGWidgetByEventType(34)) != null && (javaChild = gWindow.getJavaChild(spriteGuide.equipslotpos - 30)) != null) {
                        Object obj2 = javaChild.getObj();
                        if (obj2 == null || !(obj2 instanceof Item)) {
                            return false;
                        }
                        if (javaChild != null) {
                            doPaintSpriteGuide(0, 0, "Nhấn vào đâyChọn vật phẩm trang bị ", uIByType2, javaChild, false);
                        }
                        gWindow.setFocus(javaChild);
                        UIHandler.updateItemNameToBagUI(uIHandler, javaChild);
                    }
                    uIHandler.close();
                    break;
                case 3:
                    UIHandler.createWorldPlayerInfoUI(GameWorld.myPlayer, 31);
                    UIHandler uIByType3 = UIHandler.getUIByType(3);
                    GWindow gWindow4 = (GWindow) uIByType3.getGWidgetByEventType(38);
                    if (gWindow4 != null) {
                        int i2 = 0;
                        for (int i3 = 0; i3 < gWindow4.children.size(); i3++) {
                            GWidget gWidget2 = (GWidget) gWindow4.children.elementAt(i3);
                            if (gWidget2 == null || !gWidget2.isEnableFocus() || !gWidget2.isShow()) {
                                i2++;
                            } else if (((Skill) gWidget2.getObj()).type == 2 && i3 >= i2) {
                                gWindow4.setFocus(i3 - i2);
                                int absX = gWidget2.getAbsX() + (gWidget2.getW() / 2);
                                int absY = gWidget2.getAbsY();
                                GIcon gIcon = (GIcon) ((GContainer) gWidget2).getJavaChildByEvent(UIHandler.EVENT_ALL_SKILL_AUTO_SET);
                                if (gIcon != null) {
                                    absX = gIcon.getAbsX() + (gIcon.getW() / 2);
                                    absY = gIcon.getAbsY();
                                }
                                doPaintSpriteGuide(absX, absY, "Nhấn vào đâyThiết lập kĩ năng auto", uIByType3, null, true);
                            }
                        }
                    }
                    uIHandler.close();
                    break;
                case 4:
                    UIHandler.createWorldPlayerInfoUI(GameWorld.myPlayer, -1);
                    UIHandler uIByType4 = UIHandler.getUIByType(3);
                    if (uIByType4 != null && (gWindow3 = (GWindow) uIByType4.getGWidgetByEventType(4)) != null) {
                        GWidget javaChild2 = gWindow3.getJavaChild(0);
                        GWidget javaChildByEvent2 = gWindow3;
                        if (javaChild2 != null) {
                            javaChildByEvent2 = gWindow3;
                            if (javaChild2 instanceof GContainer) {
                                javaChildByEvent2 = ((GContainer) javaChild2).getJavaChildByEvent(18);
                            }
                        }
                        GWidget gWidget3 = javaChildByEvent2;
                        if (gWidget3 != null) {
                            doPaintSpriteGuide(0, 0, GameText.STR_TOUCH_ADD_SP, uIByType4, gWidget3, false);
                        }
                    }
                    uIHandler.close();
                    break;
                case 5:
                    try {
                        MyPet playerPet = GameWorld.getPlayerPet();
                        if (playerPet != null) {
                            UIHandler.createPetInfoUI(playerPet, null);
                            UIHandler uIByType5 = UIHandler.getUIByType(52, 0);
                            if (uIByType5 != null) {
                                GWindow gWindow5 = (GWindow) uIByType5.getGWidgetByEventType(59);
                                if (gWindow5 != null && (gLabel = (GLabel) gWindow5.getJavaChildByEvent(UIHandler.EVENT_ALL_MER_PET_ITEM)) != null) {
                                    gWindow5.setFocus(gLabel);
                                }
                                UIHandler.createWorldItemListUI(player, (byte) 5, playerPet.petItem, playerPet, uIByType5);
                            }
                        }
                        break;
                    } catch (Exception unused) {
                    }
                    uIHandler.close();
                    break;
                case 6:
                    Mission missionById = player.getMissionById(spriteGuide.missionID);
                    if (missionById != null) {
                        NPC.doMissionInfoView(GameWorld.myPlayer, missionById, null, (byte) 9, uIHandler);
                    }
                    uIHandler.close();
                    break;
                case 7:
                    int i4 = spriteGuide.acceptmapid;
                    if (i4 >= 0) {
                        if (i4 == 0) {
                            Country.doViewCountryStatus(player.getCountryId());
                            UIHandler uIByType6 = UIHandler.getUIByType(79, 0);
                            if (uIByType6 != null && (gWidgetByEventType = uIByType6.getGWidgetByEventType(UIHandler.EVENT_ALL_CITY_INTO)) != null) {
                                doPaintSpriteGuide(0, 0, "Nhấn vào đâyCó thể trực tiếp vào thành ", uIByType6, gWidgetByEventType, false);
                            }
                        } else {
                            doSpriteGuideAutoMove(i4, spriteGuide.acceptnpcid, player);
                        }
                    }
                    uIHandler.close();
                    break;
                case 8:
                    int i5 = spriteGuide.skillmapid;
                    if (i5 >= 0) {
                        if (i5 == 0) {
                            Country.doViewCountryStatus(player.getCountryId());
                            UIHandler uIByType7 = UIHandler.getUIByType(79, 0);
                            if (uIByType7 != null && (gWidgetByEventType2 = uIByType7.getGWidgetByEventType(UIHandler.EVENT_ALL_CITY_INTO)) != null) {
                                doPaintSpriteGuide(0, 0, "Nhấn vào đâyCó thể trực tiếp vào thành ", uIByType7, gWidgetByEventType2, false);
                            }
                        } else {
                            doSpriteGuideAutoMove(i5, spriteGuide.skillnpcid, player);
                        }
                    }
                    uIHandler.close();
                    break;
                case 9:
                    UIAction.doMenuButton(11204);
                    uIHandler.close();
                    break;
                case 10:
                    Country.doViewCountryStatus(GameWorld.myPlayer.getCountryId());
                    UIHandler uIByType8 = UIHandler.getUIByType(79, 0);
                    if (uIByType8 != null && (gWindowByEventType = uIByType8.getGWindowByEventType(UIHandler.EVENT_COUNTRY_STATUS_TAB_WINDOW)) != null && (javaChildByEvent = gWindowByEventType.getJavaChildByEvent(UIHandler.EVENT_COUNTRY_TAB_LIST)) != null) {
                        gWindowByEventType.setFocus(javaChildByEvent);
                        UIAction.doCountryStatusEvent(UIHandler.EVENT_COUNTRY_TAB_LIST, uIByType8, null);
                    }
                    uIHandler.close();
                    break;
                case 11:
                    UIHandler.createPetEvolveUI(spriteGuide.petEvolve);
                    uIHandler.close();
                    break;
                default:
                    switch (i) {
                        case 1000:
                            doSpriteGuide((byte) 2, uIHandler, spriteGuide);
                            break;
                        case 1001:
                            doSpriteGuide((byte) 3, uIHandler, spriteGuide);
                            if (spriteGuide.strategysize > 0) {
                                UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_INFODATA_LIST);
                                uIByType = UIHandler.getUIByType(305);
                            }
                            if (spriteGuide.strategysize > 0 && uIByType != null) {
                                UIHandler.updateDataToActivityListUI(uIByType, spriteGuide.strategyList);
                                if (spriteGuide.strategysize == 1 && (gWindowByEventType2 = uIByType.getGWindowByEventType(UIHandler.EVENT_ACTIVITY_LIST_WINDOW)) != null && (gWidget = gWindowByEventType2.focusWidget) != null && (obj = gWidget.getObj()) != null && (obj instanceof InfoData) && (objArrDoViewGameHelp = ((InfoData) obj).doViewGameHelp()) != null && (vector = (Vector) objArrDoViewGameHelp[0]) != null) {
                                    UIHandler.updateDataToActivityListUI(uIByType, vector);
                                }
                                uIByType.show();
                            }
                            uIHandler.close();
                            break;
                        case 1002:
                            if (spriteGuide.serviceEmailSumNum > 0) {
                                UIHandler.createMailListUI((byte) 0, 16, GameText.STR_SERVICE_EMAIL, uIHandler);
                                uIHandler.close();
                            } else {
                                Mail.doMailSendGM();
                            }
                            break;
                        case 1003:
                            ChatUp.doSeeChatUpLists();
                            uIHandler.close();
                            break;
                        case 1004:
                            ListPlayer.getVipInfo();
                            uIHandler.close();
                            break;
                    }
                    break;
            }
        } else {
            UIHandler.createPlayerMissionListUI((byte) 0, 19);
            uIHandler.close();
            UIHandler uIByType9 = UIHandler.getUIByType(37, 0);
            if (uIByType9 != null) {
                Milestone.doSeeChapter(spriteGuide.chapterId, uIByType9);
            }
        }
        return true;
    }

    public static void doSpriteGuideAutoMove(int i, int i2, Player player) {
        Message receiveMsg;
        if (player == null || !MsgHandler.waitForRequest(MsgHandler.createAutoMoveMsg(i, i2)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return;
        }
        byte b = receiveMsg.getByte();
        if (b < 0) {
            String string = receiveMsg.getString();
            if (b == -26 || b == -27) {
                return;
            }
            UIHandler.alertMessage(string);
            return;
        }
        player.fromBytesByAutoMove(receiveMsg);
    }

    public static void doPaintSpriteGuide(int i, int i2, String str, UIHandler uIHandler, GWidget gWidget, boolean z) {
        if (uIHandler == null) {
            return;
        }
        if (!z) {
            if (gWidget == null) {
                return;
            }
            i = gWidget.getAbsX() + (gWidget.getW() / 2);
            i2 = gWidget.getAbsY();
        }
        MessageFrame messageFrame = new MessageFrame(1);
        messageFrame.doUpdateGuide(str, i, i2, 4);
        uIHandler.getFrameContainer().addTopDraw(messageFrame);
        uIHandler.setStatusFlag(true, 16384);
    }

    public static void clearSriteGuide(UIHandler uIHandler) {
        if (uIHandler == null || !uIHandler.isStatusFlag(16384)) {
            return;
        }
        MessageFrame.clearUIMsgFrame(uIHandler.getFrameContainer());
        uIHandler.setStatusFlag(false, 16384);
    }

    public static boolean isSpriteGuideReach() {
        Player player = GameWorld.myPlayer;
        return player != null && player.getLevel() >= 3;
    }

    public static void doMission() {
        UIHandler.closeAllUI();
        SpriteGuide spriteGuide = new SpriteGuide();
        spriteGuide.guidetype = (byte) 7;
        doSpriteGuide((byte) 2, null, spriteGuide);
    }

    public static void doSetHelperPhiz(byte b) {
        if (b == 1) {
            HELPER_PHIZ = (byte) 23;
            return;
        }
        if (b == 2) {
            HELPER_PHIZ = (byte) 12;
            return;
        }
        if (b == 3) {
            HELPER_PHIZ = (byte) 14;
            return;
        }
        if (b == 4) {
            HELPER_PHIZ = (byte) 15;
        } else if (b == 5) {
            HELPER_PHIZ = (byte) 10;
        } else {
            HELPER_PHIZ = (byte) -1;
        }
    }
}
