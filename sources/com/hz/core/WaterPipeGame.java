package com.hz.core;

import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.gui.GContainer;
import com.hz.gui.GWidget;
import com.hz.main.GameCanvas;
import com.hz.main.GameText;
import com.hz.main.GameText2;
import com.hz.main.GameView;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.SafeLock;
import com.hz.net.Message;
import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.lang.reflect.Array;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class WaterPipeGame {
    public static final byte WATERPIPE_GAME_TYPE_5 = 5;
    public static final byte WATERPIPE_GAME_TYPE_7 = 7;
    public byte awardnum;
    public int col;
    public byte down;
    public int[][] drawXY = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 2, 2);
    public String gameinfo;
    public String gamename;
    public byte imgid;
    public boolean isGameOver;
    public boolean iscanpass;
    public byte left;
    public byte nowpassnum;
    public byte right;
    public int row;
    public int rownum;
    public byte succnum;
    public long time;
    public byte up;
    public Vector vWaterPipeGame;
    public WaterPipeGame[][] waterArray;
    public UIHandler waterPipeGameUI;

    public static void doWaterPipeGameBegin(short s, String str) {
        PlayerBag playerBag;
        Message receiveMsg;
        Player player = GameWorld.myPlayer;
        if (player == null || (playerBag = player.bag) == null || !SafeLock.doSafeLockVerify()) {
            return;
        }
        Message message = new Message(UIDefine.EVENT_NEWARENA_RANK_WINDOW_LIB_MSG);
        message.putShort(GameWorld.shopID);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            WaterPipeGame waterPipeGame = new WaterPipeGame();
            Vector vector = new Vector();
            waterPipeGame.vWaterPipeGame = vector;
            doGetImgInfoByByte(receiveMsg, vector);
            if (receiveMsg.getBoolean()) {
                playerBag.removeBagItemByPos(receiveMsg.getShort(), receiveMsg.getShort());
            }
            byte b = receiveMsg.getByte();
            int i = receiveMsg.getInt();
            int i2 = receiveMsg.getInt();
            int i3 = receiveMsg.getInt();
            byte b2 = receiveMsg.getByte();
            byte b3 = receiveMsg.getByte();
            long j = ((long) (receiveMsg.getInt() * 1000)) + System.currentTimeMillis();
            String string = receiveMsg.getString();
            player.money1 = i;
            player.money2 = i2;
            player.money3 = i3;
            waterPipeGame.rownum = b;
            waterPipeGame.succnum = b2;
            waterPipeGame.awardnum = b3;
            waterPipeGame.time = j;
            waterPipeGame.gameinfo = string;
            waterPipeGame.gamename = str;
            waterPipeGame.isGameOver = false;
            waterPipeGame.nowpassnum = (byte) 0;
            waterPipeGame.waterArray = (WaterPipeGame[][]) Array.newInstance((Class<?>) WaterPipeGame.class, b, b);
            waterPipeGame.waterPipeGameUI = waterPipeGame.createWaterPipeGameUI();
            GameCanvas.waterPipeGame = waterPipeGame;
            GameWorld.changeStage(73);
            UIHandler.updateDatatoWaterPipeGameUI(waterPipeGame.waterPipeGameUI, true);
        }
    }

    public static void doGetImgInfoByByte(Message message, Vector vector) {
        if (message == null || vector == null) {
            return;
        }
        byte b = message.getByte();
        for (int i = 0; i < b; i++) {
            WaterPipeGame waterPipeGame = new WaterPipeGame();
            waterPipeGame.imgid = message.getByte();
            waterPipeGame.up = message.getByte();
            waterPipeGame.down = message.getByte();
            waterPipeGame.left = message.getByte();
            waterPipeGame.right = message.getByte();
            waterPipeGame.iscanpass = false;
            vector.addElement(waterPipeGame);
        }
    }

    public UIHandler createWaterPipeGameUI() {
        UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(185);
        if (uIHandlerCreateUIFromXML == null) {
            return null;
        }
        UIObject.getUIObj(uIHandlerCreateUIFromXML).setWaterPipeGame(this);
        uIHandlerCreateUIFromXML.setDefaultListener();
        uIHandlerCreateUIFromXML.show();
        return uIHandlerCreateUIFromXML;
    }

    public boolean handleMouse() {
        GWidget gWidgetSearchPressGWidget;
        if (this.waterPipeGameUI == null) {
            return false;
        }
        int xFromPointer = GameCanvas.getXFromPointer(GameCanvas.pointReleasedFlag);
        int yFromPointer = GameCanvas.getYFromPointer(GameCanvas.pointReleasedFlag);
        if (xFromPointer == -1 || yFromPointer == -1) {
            return false;
        }
        GameView.setPointer(xFromPointer, yFromPointer, 1);
        GContainer frameContainer = this.waterPipeGameUI.getFrameContainer();
        if (frameContainer == null || (gWidgetSearchPressGWidget = frameContainer.searchPressGWidget(xFromPointer, yFromPointer)) == null) {
            return false;
        }
        this.waterPipeGameUI.setActionGWidget(gWidgetSearchPressGWidget);
        UIHandler.setWindowFoucsGWidget(gWidgetSearchPressGWidget);
        this.waterPipeGameUI.notifyLayerAction(0);
        return true;
    }

    public boolean handleKey(int i) {
        UIHandler uIHandler = this.waterPipeGameUI;
        if (uIHandler == null) {
            return false;
        }
        uIHandler.handleKey(i);
        return true;
    }

    public void logic(int i) {
        Vector vector;
        handleMouse();
        handleKey(i);
        if (this.isGameOver) {
            return;
        }
        if (this.time - System.currentTimeMillis() <= 0 || ((vector = this.vWaterPipeGame) != null && vector.size() <= 0)) {
            this.isGameOver = true;
            doWaterPipeGameExit(false);
        }
    }

    public void paint(Graphics graphics) {
        UIHandler uIHandler = this.waterPipeGameUI;
        if (uIHandler != null) {
            uIHandler.draw(graphics);
        }
        int[] iArr = this.drawXY[0];
        GameView.drawBorderString(graphics, 0, Utilities.COLOR_GOLD_YELLOW2, Utilities.manageString(GameText2.STR_COST_REWARD_WIN_INFO, ((int) this.nowpassnum) + "/" + ((int) this.succnum)), iArr[0], iArr[1], 20);
        int[] iArr2 = this.drawXY[1];
        Utilities.drawPlanTimeStype(graphics, this.time, iArr2[0], iArr2[1], 20, false, GameView.IMG_SET_NUMBER_BATTLE_TIME2);
    }

    public WaterPipeGame getVWaterPipeGameByIndex(int i) {
        Vector vector = this.vWaterPipeGame;
        if ((vector != null || vector.size() >= 1) && !Tool.isArrayIndexOutOfBounds(i, this.vWaterPipeGame)) {
            return (WaterPipeGame) this.vWaterPipeGame.elementAt(i);
        }
        return null;
    }

    public WaterPipeGame getVWaterPipeGameByArrayIndex(int i) {
        WaterPipeGame[][] waterPipeGameArr = this.waterArray;
        if (waterPipeGameArr == null) {
            return null;
        }
        int i2 = this.rownum;
        if (i >= i2 * i2) {
            return null;
        }
        int i3 = i / i2;
        int i4 = (i - (i3 * i2)) % i2;
        if (i3 < 0) {
            i3 = 0;
        }
        if (i4 < 0) {
            i4 = 0;
        }
        return waterPipeGameArr[i3][i4];
    }

    public void setVWaterPipeGameByArrayIndex(int i, WaterPipeGame waterPipeGame) {
        WaterPipeGame[][] waterPipeGameArr = this.waterArray;
        if (waterPipeGameArr == null) {
            return;
        }
        int i2 = this.rownum;
        if (i >= i2 * i2) {
            return;
        }
        int i3 = i / i2;
        int i4 = (i - (i3 * i2)) % i2;
        if (i3 < 0) {
            i3 = 0;
        }
        if (i4 < 0) {
            i4 = 0;
        }
        waterPipeGame.row = i3;
        waterPipeGame.col = i4;
        waterPipeGameArr[i3][i4] = waterPipeGame;
        WaterPipeGame waterPipeGame2 = waterPipeGameArr[0][i2 / 2];
        if (waterPipeGame2 == null || waterPipeGame2.up != 1) {
            return;
        }
        waterPipeGame2.iscanpass = true;
        doWaterPipeGameCheck(waterPipeGame2);
    }

    public void doWaterPipeGameCheck(WaterPipeGame waterPipeGame) {
        WaterPipeGame waterPipeGame2;
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        vector.addElement(waterPipeGame);
        while (vector.size() > 0 && (waterPipeGame2 = (WaterPipeGame) vector.elementAt(0)) != null) {
            if (!vector2.contains(waterPipeGame2)) {
                vector2.addElement(waterPipeGame2);
            }
            doCheckDir(vector, waterPipeGame2, vector2);
            vector.removeElement(waterPipeGame2);
            if (vector.size() == 0) {
                break;
            }
        }
        this.nowpassnum = (byte) vector2.size();
    }

    public void doCheckDir(Vector vector, WaterPipeGame waterPipeGame, Vector vector2) {
        WaterPipeGame waterPipeGame2;
        WaterPipeGame waterPipeGame3;
        WaterPipeGame waterPipeGame4;
        WaterPipeGame waterPipeGame5;
        WaterPipeGame[][] waterPipeGameArr = this.waterArray;
        if (waterPipeGameArr == null) {
            return;
        }
        if (waterPipeGame.left > 0) {
            int i = waterPipeGame.col;
            if (i - 1 >= 0 && (waterPipeGame5 = waterPipeGameArr[waterPipeGame.row][i - 1]) != null && waterPipeGame5.right > 0 && !vector2.contains(waterPipeGame5)) {
                waterPipeGame5.iscanpass = true;
                vector.addElement(waterPipeGame5);
            }
        }
        if (waterPipeGame.right > 0) {
            int i2 = waterPipeGame.col;
            if (i2 + 1 < this.rownum && (waterPipeGame4 = this.waterArray[waterPipeGame.row][i2 + 1]) != null && waterPipeGame4.left > 0 && !vector2.contains(waterPipeGame4)) {
                waterPipeGame4.iscanpass = true;
                vector.addElement(waterPipeGame4);
            }
        }
        if (waterPipeGame.up > 0) {
            int i3 = waterPipeGame.row;
            if (i3 - 1 >= 0 && (waterPipeGame3 = this.waterArray[i3 - 1][waterPipeGame.col]) != null && waterPipeGame3.down > 0 && !vector2.contains(waterPipeGame3)) {
                waterPipeGame3.iscanpass = true;
                vector.addElement(waterPipeGame3);
            }
        }
        if (waterPipeGame.down > 0) {
            int i4 = waterPipeGame.row;
            if (i4 + 1 >= this.rownum || (waterPipeGame2 = this.waterArray[i4 + 1][waterPipeGame.col]) == null || waterPipeGame2.up <= 0 || vector2.contains(waterPipeGame2)) {
                return;
            }
            waterPipeGame2.iscanpass = true;
            vector.addElement(waterPipeGame2);
        }
    }

    public void doWaterPipeGameExit(boolean z) {
        Message receiveMsg;
        Player player = GameWorld.myPlayer;
        if (player == null || player.bag == null) {
            return;
        }
        if ((!z || UIHandler.waitForTwiceSureUI(GameText.getText(15), Utilities.manageString(GameText2.STR_GUESSGAME_EXIT_ASK, this.gamename), 3) == 10) && SafeLock.doSafeLockVerify()) {
            Message message = new Message(UIDefine.EVENT_NEWARENA_RANK_WINDOW_LIB_MSG2);
            message.putShort(GameWorld.shopID);
            int i = this.rownum;
            byte b = (byte) (i * i);
            message.putByte(b);
            for (int i2 = 0; i2 < b; i2++) {
                WaterPipeGame vWaterPipeGameByArrayIndex = getVWaterPipeGameByArrayIndex(i2);
                message.putByte(vWaterPipeGameByArrayIndex != null ? vWaterPipeGameByArrayIndex.imgid : (byte) -1);
            }
            message.putByte(this.nowpassnum);
            if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
                if (receiveMsg.getByte() < 0) {
                    UIHandler.alertMessage(GameText.getText(15), receiveMsg.getString(), 3, (byte) 107, true);
                    return;
                }
                String str = receiveMsg.getBoolean() ? "" + MsgHandler.processAddItemMsg(receiveMsg, 2) + "\n" : "";
                int i3 = receiveMsg.getInt();
                int i4 = receiveMsg.getInt();
                int i5 = receiveMsg.getInt();
                int i6 = i3 - player.money1;
                int i7 = i4 - player.money2;
                int i8 = i5 - player.money3;
                if (i6 > 0) {
                    str = str + GameText.STR_MONEY1 + i6 + " ";
                }
                if (i7 > 0) {
                    str = str + GameText.STR_MONEY2 + i7 + " ";
                }
                if (i8 > 0) {
                    str = str + GameText.STR_MONEY3 + i8 + " ";
                }
                player.money1 = i3;
                player.money2 = i4;
                player.money3 = i5;
                UIHandler.alertMessage(GameText.getText(15), Utilities.manageString(GameText2.STR_COST_REWARD_GET, str), 3, (byte) 107, true);
            }
        }
    }
}
