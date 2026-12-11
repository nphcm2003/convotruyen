package com.hz.core;

import com.hz.actor.Player;
import com.hz.gui.GWidget;
import com.hz.gui.GWindow;
import com.hz.main.GameCanvas;
import com.hz.main.GameWorld;
import com.hz.net.Message;
import com.hz.ui.UIAction;
import com.hz.ui.UIHandler;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class GuideManager {
    public static final byte GUIDE_TYPE_COUNTRY = 3;
    public static final byte GUIDE_TYPE_CP = 1;
    public static final byte GUIDE_TYPE_EQUIP = 9;
    public static final byte GUIDE_TYPE_IDENTIFY = 15;
    public static final byte GUIDE_TYPE_ITEM_USE = 8;
    public static final byte GUIDE_TYPE_LEARN_SKILL = 6;
    public static final byte GUIDE_TYPE_LEVEL15_ASS = 10;
    public static final byte GUIDE_TYPE_LOTTERY_DRAW = 7;
    public static final byte GUIDE_TYPE_MAIL = 2;
    public static final byte GUIDE_TYPE_MAP = 4;
    public static final byte GUIDE_TYPE_MOSAIC = 12;
    public static final byte GUIDE_TYPE_NEW_LEARN_SKILL = 13;
    public static final byte GUIDE_TYPE_PET_EVOLVE = 5;
    public static final byte GUIDE_TYPE_PET_LEARN_SKILL = 14;
    public static final byte GUIDE_TYPE_SHOP = 11;
    public static final byte GUIDE_TYPE_SYNTHIS = 16;
    public static boolean isMountGuide = false;
    public static boolean isPetGuide = false;
    public static GuideManager nowGuideManager;
    public static Vector vGuideManagerLists;
    public short guidePower1;
    public short guideSlotPos;
    public byte guideType;
    public PetEvolve petEvolve;

    public static Vector getvGuideManager() {
        return vGuideManagerLists;
    }

    public static void setvGuideManager(Vector vector) {
        vGuideManagerLists = vector;
    }

    public static void doAddGuideManager(GuideManager guideManager) {
        if (vGuideManagerLists == null) {
            vGuideManagerLists = new Vector();
        }
        vGuideManagerLists.addElement(guideManager);
    }

    public static void doClearGuideManager() {
        Vector vector = vGuideManagerLists;
        if (vector != null) {
            vector.removeAllElements();
            vGuideManagerLists = null;
        }
    }

    public static void doGuidePush(Message message) {
        byte b = message.getByte();
        if (b == 5) {
            PetEvolve.doGetPetEvolveData(message, true);
            return;
        }
        if (b != 8) {
            return;
        }
        short s = message.getShort();
        short s2 = message.getShort();
        UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_SYSTEM_REFLASH);
        if (179 == s2) {
            if (GameWorld.guideType != 8 && GameCanvas.gStage == 20) {
                doPetGuideBagEquipSelectGuide(s, s2);
            } else {
                GuideManager guideManager = new GuideManager();
                guideManager.guideType = (byte) 8;
                guideManager.guideSlotPos = s;
                guideManager.guidePower1 = s2;
                doAddGuideManager(guideManager);
            }
        }
        if (180 == s2) {
            if (GameWorld.guideType != 8 && GameCanvas.gStage == 20) {
                doPetGuideBagEquipSelectGuide(s, s2);
                return;
            }
            GuideManager guideManager2 = new GuideManager();
            guideManager2.guideType = (byte) 8;
            guideManager2.guideSlotPos = s;
            guideManager2.guidePower1 = s2;
            doAddGuideManager(guideManager2);
        }
    }

    public static void doCheckGuide() {
        PetEvolve petEvolve;
        GuideManager guideManager = nowGuideManager;
        if (guideManager != null) {
            byte b = guideManager.guideType;
            if (b != 5) {
                if (b == 8) {
                    UIHandler uIByType = UIHandler.getUIByType(2);
                    UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(4);
                    if (uIByType != null || uIHandlerCreateUIFromXML != null) {
                        return;
                    } else {
                        nowGuideManager = null;
                    }
                }
            } else if (UIHandler.getUIByType(165) != null) {
                return;
            } else {
                nowGuideManager = null;
            }
        }
        Vector vector = vGuideManagerLists;
        if (vector == null || vector.size() < 1) {
            return;
        }
        for (int i = 0; i < vGuideManagerLists.size(); i++) {
            GuideManager guideManager2 = (GuideManager) vGuideManagerLists.elementAt(i);
            if (guideManager2 != null) {
                byte b2 = guideManager2.guideType;
                if (b2 == 5) {
                    nowGuideManager = (GuideManager) vGuideManagerLists.elementAt(i);
                    vGuideManagerLists.removeElementAt(i);
                    GuideManager guideManager3 = nowGuideManager;
                    if (guideManager3 != null && guideManager3.petEvolve != null) {
                        UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_SYSTEM_REFLASH);
                        UIHandler.closeAllUI();
                        GuideManager guideManager4 = nowGuideManager;
                        if (guideManager4 != null && (petEvolve = guideManager4.petEvolve) != null) {
                            UIHandler.createPetEvolveUI(petEvolve);
                        }
                    }
                } else if (b2 == 8) {
                    nowGuideManager = (GuideManager) vGuideManagerLists.elementAt(i);
                    vGuideManagerLists.removeElementAt(i);
                    GuideManager guideManager5 = nowGuideManager;
                    if (guideManager5 != null && guideManager5.petEvolve != null) {
                        doPetGuideBagEquipSelectGuide(guideManager5.guideSlotPos, guideManager5.guidePower1);
                    }
                }
            }
        }
    }

    public static final void doPetGuideBagEquipSelectGuide(short s, short s2) {
        GWidget javaChild;
        GWindow gWindow;
        UIHandler.closeAllUI();
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        UIHandler.createWorldEquipUI(GameWorld.myPlayer, 0);
        UIHandler uIByType = UIHandler.getUIByType(2);
        if (uIByType == null) {
            return;
        }
        if (179 == s2) {
            uIByType.setStatusFlag(true, 65536);
            uIByType.setStatusFlag(false, 131072);
        }
        if (180 == s2) {
            uIByType.setStatusFlag(false, 65536);
            uIByType.setStatusFlag(true, 131072);
        }
        if (s >= 60 && (gWindow = (GWindow) uIByType.getGWidgetByEventType(32)) != null) {
            gWindow.setFocus(1);
            UIHandler.updateDataToMyPlayerBag(uIByType, player);
            s = (short) (s - 30);
        }
        GWindow gWindow2 = (GWindow) uIByType.getGWidgetByEventType(34);
        if (gWindow2 == null || gWindow2 == null || (javaChild = gWindow2.getJavaChild(s - 30)) == null) {
            return;
        }
        Object obj = javaChild.getObj();
        boolean z = obj instanceof Item;
        MessageFrame messageFrame = new MessageFrame(1);
        messageFrame.doUpdateGuide("Nhấn vào đâyChọn vật phẩm trang bị ", javaChild.getXX() + (javaChild.getW() / 2), javaChild.getYY() + 5, 4);
        GameWorld.setGuideRect(javaChild.getXX(), javaChild.getYY(), javaChild.getW(), javaChild.getH());
        uIByType.getFrameContainer().addTopDraw(messageFrame);
        gWindow2.setFocus(javaChild);
        UIHandler.updateItemNameToBagUI(uIByType, javaChild);
    }

    public static void clearGuide(UIHandler uIHandler) {
        if (uIHandler != null) {
            boolean zIsStatusFlag = uIHandler.isStatusFlag(65536);
            boolean zIsStatusFlag2 = uIHandler.isStatusFlag(131072);
            if (uIHandler.isStatusFlag(65536) || isPetGuide || uIHandler.isStatusFlag(131072) || isMountGuide) {
                MessageFrame.clearUIMsgFrame(uIHandler.getFrameContainer());
                if (uIHandler.isStatusFlag(65536)) {
                    uIHandler.setStatusFlag(false, 65536);
                }
                if (uIHandler.isStatusFlag(131072)) {
                    uIHandler.setStatusFlag(false, 131072);
                }
                if (isPetGuide) {
                    isPetGuide = false;
                }
                if (isMountGuide) {
                    isMountGuide = false;
                }
            }
            isPetGuide = zIsStatusFlag;
            isMountGuide = zIsStatusFlag2;
        }
    }
}
