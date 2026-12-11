package com.hz.core;

import com.hz.actor.Model;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.gui.GContainer;
import com.hz.gui.GIcon;
import com.hz.gui.GLabel;
import com.hz.gui.GLinePanel;
import com.hz.gui.GWidget;
import com.hz.gui.GWindow;
import com.hz.main.GameCanvas;
import com.hz.main.GameText;
import com.hz.main.GameText2;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.SafeLock;
import com.hz.net.Message;
import com.hz.string.PowerString;
import com.hz.ui.UIAction;
import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class MoveWarehouse {
    public static final byte EVENT_MOBILE_WAREHOUSE_1 = 1;
    public static final byte EVENT_MOBILE_WAREHOUSE_2 = 2;
    public static final byte EVENT_MOBILE_WAREHOUSE_3 = 3;
    public static final byte EVENT_MOBILE_WAREHOUSE_4 = 4;
    public static final byte EVENT_MOBILE_WAREHOUSE_5 = 5;
    public static final byte EVENT_MOBILE_WAREHOUSE_6 = 6;
    public static final byte EVENT_MOBILE_WAREHOUSE_7 = 7;
    public static final byte EVENT_MOBILE_WAREHOUSE_8 = 8;
    public static final byte EVENT_MOBILE_WAREHOUSE_9 = 9;
    public static byte currMoveWarehouse = -1;
    public static final String[] shoptype = {"Kho di động1", "Kho di động2", "Kho di động3", "Kho di động4", "Kho di động5", "Kho di động6", "Kho di động7", "Kho di động8", "Kho di động9"};

    public static void doChangeMoveWarehouseTypeMenu(UIHandler uIHandler, GWidget gWidget) {
        GContainer frameContainer;
        Player player = (Player) uIHandler.getFrameContainer().getObj();
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        if (player == null) {
            Tool.debug("生成移动仓库列表 myPlayer == null");
            return;
        }
        int moveWarehouseLevel = player.getMoveWarehouseLevel();
        if (player != GameWorld.myPlayer && (moveWarehouseLevel = moveWarehouseLevel - 1) < 0) {
            UIHandler.alertMessage(GameText2.STR_NO_OPEN_MOVEWARHOUSE);
            return;
        }
        int i = 0;
        while (i <= moveWarehouseLevel && i != 9) {
            String str = shoptype[i];
            i++;
            Tool.addChoiceMenu(vector, str, vector2, i);
        }
        UIHandler uIHandlerCreateChoiceMenu2 = UIHandler.createChoiceMenu2(Tool.getStringArrayByVector(vector), vector2, Utilities.getMenuWidth(shoptype) - 8, UIAction.getUIActionInstance(), (short) 63, uIHandler, (GameCanvas.SCREEN_HALF_HEIGHT / 3) * 2);
        if (uIHandlerCreateChoiceMenu2 == null || (frameContainer = uIHandlerCreateChoiceMenu2.getFrameContainer()) == null || gWidget == null) {
            return;
        }
        frameContainer.setPos(gWidget.getXX(), (gWidget.getYY() + gWidget.getH()) - 3);
    }

    public static void processMoveWarehouseLayer(UIHandler uIHandler, byte b) {
        Player player;
        if (uIHandler == null || (player = (Player) uIHandler.getFrameContainer().getObj()) == null) {
            return;
        }
        if (b > Model.getPlayerMoveWarehouseMax(player)) {
            doOpenMoveWarehouseUnlock(b, uIHandler, player);
            return;
        }
        currMoveWarehouse = b;
        GameWorld.doGetItemSuit(player.getBagAllEquip());
        updateDataToMyPlayerBag(uIHandler, player);
    }

    public static void updateDataToMyPlayerBag(UIHandler uIHandler, Player player) {
        GWindow gWindow;
        GLinePanel gLinePanel = (GLinePanel) uIHandler.getGWidgetByEventType(UIDefine.EVENT_MOBILE_WAREHOUSE);
        if (gLinePanel != null) {
            GLabel gLabel = (GLabel) gLinePanel.getJavaChildByEvent(UIDefine.EVENT_MOBILE_WAREHOUSE_CON);
            if (gLabel != null) {
                gLabel.setShow(true);
                if (currMoveWarehouse == -1) {
                    gLabel.setText(GameText2.STR_MOBILE_WAREHOUSE);
                } else {
                    gLabel.setText(GameText2.STR_MOBILE_WAREHOUSE + ((int) currMoveWarehouse));
                }
            }
            if (!gLinePanel.isShow()) {
                return;
            }
        }
        if (currMoveWarehouse > 0 && (gWindow = (GWindow) uIHandler.getGWidgetByEventType(32)) != null) {
            gWindow.focusIndex = -1;
            gWindow.setFocus(gWindow);
            GWindow gWindow2 = (GWindow) uIHandler.getGWidgetByEventType(34);
            if (gWindow2 == null) {
                return;
            }
            int i = ((currMoveWarehouse - 1) * 30) + 1000;
            for (int i2 = 0; i2 < gWindow2.getChildNum(); i2++) {
                UIHandler.updateItemToGIcon(player.bag.getItem(i + i2), (GIcon) gWindow2.getJavaChild(i2), uIHandler.isStatusFlag(8192));
            }
            UIHandler.updateItemNameToBagUI(uIHandler, gWindow2.focusWidget);
            UIHandler.updateDataToPlayerMoney(uIHandler, player);
        }
    }

    public static boolean doStorageRefresh(UIHandler uIHandler) {
        Message receiveMsg;
        if (uIHandler == null) {
            return false;
        }
        Player player = (Player) uIHandler.getFrameContainer().getObj();
        if (GameWorld.myPlayer != player) {
            UIHandler.alertMessage(GameText2.STR_OTHER_PALYER_ARRANGEMENT_MOBILE_WAREHOUSE_STORAGE);
            return false;
        }
        if (player == null || player.bag == null) {
            return false;
        }
        Message message = new Message(12026);
        message.putByte((byte) 4);
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        byte b = receiveMsg.getByte();
        if (b != 0) {
            UIHandler.alertMessage(receiveMsg.getString());
            Tool.error("移动仓库整理\t\trs!= 0：" + ((int) b));
            return false;
        }
        short s = receiveMsg.getShort();
        Tool.debug("MoveWarehouse.doStorageRefresh() rs = " + ((int) b) + " , size ======" + ((int) s) + "\n");
        player.bag.clearMoveWarehouseStorageItem();
        Vector vector = new Vector();
        for (int i = 0; i < s; i++) {
            vector.addElement(Item.fromBytes(receiveMsg));
        }
        player.bag.initBagItem(vector);
        GameWorld.doGetItemSuit(player.getBagAllEquip());
        updateDataToMyPlayerBag(uIHandler, player);
        return true;
    }

    public static void doOpenMoveWarehouseUnlock(byte b, UIHandler uIHandler, Player player) {
        Message receiveMsg;
        if (player == null) {
            return;
        }
        if (player != GameWorld.myPlayer) {
            UIHandler.alertMessage(GameText2.STR_OTHER_PALYER_OPENED_MOBILE_WAREHOUSE_STORAGE);
            return;
        }
        Message message = new Message(11166);
        message.putByte(b);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            Vector vector = new Vector();
            Vector vector2 = new Vector();
            int i = receiveMsg.getInt();
            String strManageString = Utilities.manageString(GameText2.STR_MOBILE_WAREHOUSE_LEVELUP_INFO, new String[]{i + "", ((int) b) + ""});
            vector.addElement(Utilities.manageString(GameText2.STR_CONSUMPTION_OF_GOLD, i + ""));
            vector2.addElement(new int[]{b, i, 11});
            Tool.addChoiceMenu(vector, GameText.getText(4), vector2, -1);
            UIHandler.createAreaMessageWin(strManageString, Tool.getStringArrayByVector(vector), vector2, UIAction.getUIActionInstance(), (byte) 80, uIHandler);
        }
    }

    public static void MoveWarehouseLevelUpSelect(UIHandler uIHandler, int[] iArr) {
        Message receiveMsg;
        Player player = (Player) uIHandler.getParent().getFrameContainer().getObj();
        if (player == null || uIHandler == null || !SafeLock.doSafeLockVerify()) {
            return;
        }
        if (UIHandler.waitForTwiceSureUI(GameText.getText(15), Utilities.manageString(GameText.STR_VIP_PAY_ASK, PowerString.makeColorString(Model.getMoneyText(iArr[2]) + iArr[1], 16711680)), 3) == 20) {
            return;
        }
        switch (iArr[2]) {
            case 11:
                if (!Model.checkEnoughMoney(iArr[1], 0, 0)) {
                    return;
                }
                break;
            case 12:
                if (!Model.checkEnoughMoney(0, iArr[1], 0)) {
                    return;
                }
                break;
            case 13:
                if (!Model.checkEnoughMoney(0, 0, iArr[1])) {
                    return;
                }
                break;
        }
        byte b = (byte) iArr[0];
        Message message = new Message(11167);
        message.putByte(b);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            UIHandler.alertMessage(GameText2.STR_MOBILE_WAREHOUSE_OPENED_SUCCESSFULLY);
            currMoveWarehouse = b;
            player.setMoveWarehouseLevel(b);
            player.setMoneyByType(11, receiveMsg.getInt());
            UIHandler parent = uIHandler.getParent();
            uIHandler.close();
            if (parent != null) {
                if (player.bag != null) {
                    updateDataToMyPlayerBag(parent, player);
                }
            } else {
                UIHandler uIByType = UIHandler.getUIByType(2);
                if (uIByType != null) {
                    UIHandler.updateDataToPlayerEquipUI(uIByType, player, false);
                }
            }
        }
    }
}
