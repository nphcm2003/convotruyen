package com.hz.core;

import com.hz.actor.Model;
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
public class GuessGame {
    public static final byte GUESSGAME_MENU = 100;
    private static final int GUESSGAME_SHOW_TIME = 5000;
    public int[][] drawXY = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 2, 2);
    public String gameinfo;
    public String gamename;
    public UIHandler guessGameUI;
    public int iconcolorindex;
    public int iconcolorindexsel;
    public int iconindex;
    public int iconindexsel;
    public boolean isGameOver;
    public boolean isInAsk;
    public boolean isshowwindow;
    public int nexttime;
    public int nowindex;
    private long timeoperate;
    private long timeshow;
    public Vector vGuessGame;
    public Vector vGuessGameChoice;
    public Vector vGuessGameSelect;
    public Vector vGuessGameView;
    public int winnum;

    public static void doGetSimpleGameInfo(short s) {
        Message receiveMsg;
        String str;
        String str2;
        Player player = GameWorld.myPlayer;
        if (player == null || player.bag == null) {
            return;
        }
        Message message = new Message(UIDefine.EVENT_NEWARENA_RANK_FRAME);
        message.putShort(s);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            String string = receiveMsg.getString();
            short s2 = receiveMsg.getShort();
            short s3 = receiveMsg.getShort();
            receiveMsg.getByte();
            int i = receiveMsg.getInt();
            if (receiveMsg.getBoolean()) {
                int i2 = receiveMsg.getInt();
                if (i2 > 0) {
                    str = GameText.STR_MONEY1 + i2 + " ";
                } else {
                    str = "";
                }
                int i3 = receiveMsg.getInt();
                if (i3 > 0) {
                    str = str + GameText.STR_MONEY2 + i3 + " ";
                }
                int i4 = receiveMsg.getInt();
                if (i4 > 0) {
                    str = str + GameText.STR_MONEY3 + i4 + " ";
                }
                byte b = receiveMsg.getByte();
                int i5 = 0;
                while (i5 < b) {
                    byte b2 = b;
                    str = str + receiveMsg.getString() + "X" + ((int) receiveMsg.getShort()) + " ";
                    i5++;
                    b = b2;
                }
            } else {
                str = "";
            }
            if (receiveMsg.getBoolean()) {
                str2 = "" + receiveMsg.getString() + "X" + ((int) receiveMsg.getShort()) + "\n";
            } else {
                str2 = "";
            }
            int i6 = receiveMsg.getInt();
            if (i6 > 0) {
                str2 = str2 + GameText.STR_MONEY1 + i6 + "\n";
            }
            int i7 = receiveMsg.getInt();
            if (i7 > 0) {
                str2 = str2 + GameText.STR_MONEY2 + i7 + "\n";
            }
            int i8 = receiveMsg.getInt();
            if (i8 > 0) {
                str2 = str2 + GameText.STR_MONEY3 + i8 + "\n";
            }
            byte b3 = receiveMsg.getByte();
            String string2 = receiveMsg.getString();
            String strManageString = Utilities.manageString(GameText2.STR_GUESSGAME_ENTRY_NEED_INFO, new String[]{string, ((int) s2) + "~" + ((int) s3), i + "", str, str2});
            if (Tool.isNullText(string2)) {
                string2 = strManageString;
            }
            if (UIHandler.waitForTwiceSureUI(GameText.getText(15), string2, 3) == 10 && Model.checkEnoughMoney(i6, i7, i8)) {
                if (b3 == 0) {
                    UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(183);
                    if (uIHandlerCreateUIFromXML == null || uIHandlerCreateUIFromXML.getFrameContainer() == null) {
                        UIHandler.alertMessage(GameText2.STR_NO_SUPPER);
                        return;
                    } else {
                        doGuessGameBegin(s, string);
                        return;
                    }
                }
                if (b3 == 1) {
                    UIHandler uIHandlerCreateUIFromXML2 = UIHandler.createUIFromXML(185);
                    if (uIHandlerCreateUIFromXML2 == null || uIHandlerCreateUIFromXML2.getFrameContainer() == null) {
                        UIHandler.alertMessage(GameText2.STR_NO_SUPPER);
                        return;
                    } else {
                        WaterPipeGame.doWaterPipeGameBegin(s, string);
                        return;
                    }
                }
                if (b3 == 2) {
                    UIHandler uIHandlerCreateUIFromXML3 = UIHandler.createUIFromXML(301);
                    if (uIHandlerCreateUIFromXML3 == null || uIHandlerCreateUIFromXML3.getFrameContainer() == null) {
                        UIHandler.alertMessage(GameText2.STR_NO_SUPPER);
                        return;
                    } else {
                        LinkupGame.doLinkupGameBegin(s, string);
                        return;
                    }
                }
                if (b3 == 3) {
                    UIHandler uIHandlerCreateUIFromXML4 = UIHandler.createUIFromXML(302);
                    if (uIHandlerCreateUIFromXML4 == null || uIHandlerCreateUIFromXML4.getFrameContainer() == null) {
                        UIHandler.alertMessage(GameText2.STR_NO_SUPPER);
                        return;
                    } else {
                        FilpGame.doFilpGameBegin(s, string);
                        return;
                    }
                }
                UIHandler.alertMessage(GameText2.STR_NO_SUPPER);
            }
        }
    }

    public static void doGuessGameBegin(short s, String str) {
        PlayerBag playerBag;
        Message receiveMsg;
        Player player = GameWorld.myPlayer;
        if (player == null || (playerBag = player.bag) == null || !SafeLock.doSafeLockVerify()) {
            return;
        }
        Message message = new Message(UIDefine.EVENT_NEWARENA_RANK_WINDOW);
        message.putShort(GameWorld.shopID);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            GuessGame guessGame = new GuessGame();
            guessGame.vGuessGameView = new Vector();
            guessGame.vGuessGameChoice = new Vector();
            byte b = receiveMsg.getByte();
            for (int i = 0; i < b; i++) {
                GuessGame guessGame2 = new GuessGame();
                guessGame2.vGuessGame = new Vector();
                byte b2 = receiveMsg.getByte();
                for (int i2 = 0; i2 < b2; i2++) {
                    GuessGame guessGame3 = new GuessGame();
                    String string = receiveMsg.getString();
                    int iIndexOf = string.indexOf(44);
                    String strSubstring = string.substring(0, iIndexOf);
                    if (!Tool.isNullText(strSubstring)) {
                        guessGame3.iconindex = Integer.parseInt(strSubstring);
                    }
                    String strSubstring2 = string.substring(iIndexOf + 1, string.length());
                    if (!Tool.isNullText(strSubstring2)) {
                        guessGame3.iconcolorindex = Integer.parseInt(strSubstring2);
                    }
                    guessGame3.iconindexsel = -1;
                    guessGame3.iconcolorindexsel = -1;
                    guessGame2.vGuessGame.addElement(guessGame3);
                }
                guessGame.vGuessGameView.addElement(guessGame2);
            }
            byte b3 = receiveMsg.getByte();
            for (int i3 = 0; i3 < b3; i3++) {
                GuessGame guessGame4 = new GuessGame();
                String string2 = receiveMsg.getString();
                int iIndexOf2 = string2.indexOf(44);
                String strSubstring3 = string2.substring(0, iIndexOf2);
                if (!Tool.isNullText(strSubstring3)) {
                    guessGame4.iconindex = Integer.parseInt(strSubstring3);
                }
                String strSubstring4 = string2.substring(iIndexOf2 + 1, string2.length());
                if (!Tool.isNullText(strSubstring4)) {
                    guessGame4.iconcolorindex = Integer.parseInt(strSubstring4);
                }
                guessGame.vGuessGameChoice.addElement(guessGame4);
            }
            if (receiveMsg.getBoolean()) {
                playerBag.removeBagItemByPos(receiveMsg.getShort(), receiveMsg.getShort());
            }
            int i4 = receiveMsg.getInt();
            int i5 = receiveMsg.getInt();
            int i6 = receiveMsg.getInt();
            player.money1 = i4;
            player.money2 = i5;
            player.money3 = i6;
            byte b4 = receiveMsg.getByte();
            receiveMsg.getByte();
            int i7 = receiveMsg.getInt();
            String string3 = receiveMsg.getString();
            guessGame.winnum = b4;
            guessGame.nexttime = i7 * 1000;
            guessGame.gameinfo = string3;
            guessGame.gamename = str;
            guessGame.isshowwindow = true;
            guessGame.timeshow = System.currentTimeMillis() + 5000;
            guessGame.timeoperate = System.currentTimeMillis() + 5000 + ((long) guessGame.nexttime);
            guessGame.isGameOver = false;
            guessGame.guessGameUI = guessGame.createGuessGameUI();
            GameCanvas.guessGame = guessGame;
            GameWorld.changeStage(72);
            UIHandler.updateDatatoGuessGame(guessGame.guessGameUI, true);
        }
    }

    public UIHandler createGuessGameUI() {
        UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(183);
        if (uIHandlerCreateUIFromXML == null) {
            return null;
        }
        UIObject.getUIObj(uIHandlerCreateUIFromXML).setGuessGame(this);
        uIHandlerCreateUIFromXML.setDefaultListener();
        uIHandlerCreateUIFromXML.show();
        return uIHandlerCreateUIFromXML;
    }

    public static void doGuessGameExit(boolean z) {
        GameCanvas.guessGame = null;
        GameWorld.changeStage(13);
    }

    public void doGuessGameFinish(boolean z, boolean z2) {
        Message receiveMsg;
        String str;
        Vector vector;
        String strManageString = Utilities.manageString(GameText2.STR_GUESSGAME_EXIT_ASK, this.gamename);
        if (z || !z2 || this.isGameOver || UIHandler.waitForTwiceSureUI(GameText.getText(15), strManageString, 3) == 10) {
            if (z) {
                this.isGameOver = true;
            }
            Player player = GameWorld.myPlayer;
            if (player == null || player.bag == null || !SafeLock.doSafeLockVerify()) {
                return;
            }
            Message message = new Message(UIDefine.EVENT_NEWARENA_RANK_WINDOW_LIB);
            message.putShort(GameWorld.shopID);
            Vector vector2 = this.vGuessGameView;
            if (vector2 != null) {
                byte size = (byte) vector2.size();
                message.putByte(size);
                for (int i = 0; i < size; i++) {
                    GuessGame guessGame = (GuessGame) this.vGuessGameView.elementAt(i);
                    if (guessGame == null || (vector = guessGame.vGuessGame) == null || vector.size() <= 0) {
                        str = "";
                    } else {
                        str = "";
                        for (int i2 = 0; i2 < guessGame.vGuessGame.size(); i2++) {
                            GuessGame guessGame2 = (GuessGame) guessGame.vGuessGame.elementAt(i2);
                            if (guessGame2 != null) {
                                str = str + ((guessGame2.iconindexsel + ",") + guessGame2.iconcolorindexsel) + ";";
                            }
                        }
                    }
                    message.putString(str);
                }
            } else {
                message.putByte((byte) 0);
            }
            if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
                if (receiveMsg.getByte() < 0) {
                    UIHandler.alertMessage(GameText.getText(15), receiveMsg.getString(), 3, (byte) 107, true);
                    return;
                }
                String str2 = receiveMsg.getBoolean() ? "" + MsgHandler.processAddItemMsg(receiveMsg, 2) + "\n" : "";
                int i3 = receiveMsg.getInt();
                int i4 = receiveMsg.getInt();
                int i5 = receiveMsg.getInt();
                int i6 = i3 - player.money1;
                int i7 = i4 - player.money2;
                int i8 = i5 - player.money3;
                if (i6 > 0) {
                    str2 = str2 + GameText.STR_MONEY1 + i6 + " ";
                }
                if (i7 > 0) {
                    str2 = str2 + GameText.STR_MONEY2 + i7 + " ";
                }
                if (i8 > 0) {
                    str2 = str2 + GameText.STR_MONEY3 + i8 + " ";
                }
                player.money1 = i3;
                player.money2 = i4;
                player.money3 = i5;
                UIHandler.alertMessage(GameText.getText(15), Utilities.manageString(GameText2.STR_COST_REWARD_GET, str2), 3, (byte) 107, true);
            }
        }
    }

    public boolean handleMouse() {
        GWidget gWidgetSearchPressGWidget;
        if (this.guessGameUI == null) {
            return false;
        }
        int xFromPointer = GameCanvas.getXFromPointer(GameCanvas.pointReleasedFlag);
        int yFromPointer = GameCanvas.getYFromPointer(GameCanvas.pointReleasedFlag);
        if (xFromPointer == -1 || yFromPointer == -1) {
            return false;
        }
        GameView.setPointer(xFromPointer, yFromPointer, 1);
        GContainer frameContainer = this.guessGameUI.getFrameContainer();
        if (frameContainer == null || (gWidgetSearchPressGWidget = frameContainer.searchPressGWidget(xFromPointer, yFromPointer)) == null) {
            return false;
        }
        this.guessGameUI.setActionGWidget(gWidgetSearchPressGWidget);
        UIHandler.setWindowFoucsGWidget(gWidgetSearchPressGWidget);
        this.guessGameUI.notifyLayerAction(0);
        return true;
    }

    public boolean handleKey(int i) {
        UIHandler uIHandler = this.guessGameUI;
        if (uIHandler == null) {
            return false;
        }
        uIHandler.handleKey(i);
        return true;
    }

    public void logic(int i) {
        handleMouse();
        handleKey(i);
        if (this.isGameOver || this.isInAsk || !getOperateTimeOut()) {
            return;
        }
        if (isLastNext()) {
            this.timeshow = 0L;
            this.timeoperate = 0L;
            this.isGameOver = true;
        }
        doShowResult(false);
    }

    public void paint(Graphics graphics) {
        UIHandler uIHandler = this.guessGameUI;
        if (uIHandler != null) {
            uIHandler.draw(graphics);
        }
        int[] iArr = this.drawXY[0];
        int i = iArr[0];
        int i2 = iArr[1];
        Vector vector = this.vGuessGameView;
        String strManageString = Utilities.manageString(GameText2.STR_GUESSGAME_NEXT_INFO, new String[]{(this.nowindex + 1) + "/" + (vector != null ? vector.size() : 0)});
        StringBuilder sb = new StringBuilder();
        sb.append(this.winnum);
        sb.append("");
        String strManageString2 = Utilities.manageString(GameText2.STR_GUESSGAME_NEXT_INFO2, new String[]{sb.toString()});
        GameView.drawText(graphics, 16777215, strManageString, i, i2, 20);
        GameView.drawText(graphics, 16777215, strManageString2, i, i2 + 20, 20);
        if (this.isGameOver) {
            return;
        }
        int[] iArr2 = this.drawXY[1];
        int i3 = iArr2[0];
        int i4 = iArr2[1];
        long j = this.timeshow;
        if (getShowTimeOut() && !this.isInAsk) {
            j = this.timeoperate;
            setShowWindowVisible(false, false);
        }
        Utilities.drawPlanTimeStype(graphics, j, i3, i4, 20, false, GameView.IMG_SET_NUMBER_BATTLE_TIME2);
    }

    public boolean getShowTimeOut() {
        return this.timeshow - System.currentTimeMillis() <= 0;
    }

    public boolean getOperateTimeOut() {
        return this.timeoperate - System.currentTimeMillis() <= 0;
    }

    public void doShowResult(boolean z) {
        this.isInAsk = true;
        setShowWindowVisible(true, false);
        for (long j = 2000; j > 0; j--) {
        }
        UIHandler.alertMessage(GameText.getText(15), Utilities.manageString(GameText2.STR_GUESSGAME_LEVEL_INFO, doGetRightNum()), 3, (byte) 108, true);
    }

    public static void doShowResultInfo() {
        if (GameCanvas.guessGame != null) {
            if (GameCanvas.guessGame.isLastNext()) {
                GameCanvas.guessGame.doGuessGameFinish(true, !GameCanvas.guessGame.isGameOver);
            } else {
                GameCanvas.guessGame.setShowWindowVisible(true, true);
            }
            GameCanvas.guessGame.isInAsk = false;
        }
    }

    public void setShowWindowVisible(boolean z, boolean z2) {
        UIObject uIObject;
        this.isshowwindow = z;
        if (true == z && z2) {
            this.nowindex++;
            this.timeoperate = System.currentTimeMillis() + 5000 + ((long) this.nexttime);
            this.timeshow = System.currentTimeMillis() + 5000;
        }
        UIHandler uIHandler = this.guessGameUI;
        if (uIHandler == null || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        uIObject.setGuessGame(this);
        UIHandler.updateDatatoGuessGame(this.guessGameUI, false);
    }

    public GuessGame getGuessFromViewByIndex(int i) {
        Vector vector = this.vGuessGameView;
        if (vector == null || vector.size() < 1 || Tool.isArrayIndexOutOfBounds(i, this.vGuessGameView)) {
            return null;
        }
        return (GuessGame) this.vGuessGameView.elementAt(i);
    }

    public GuessGame getGuessFromVByIndex(int i) {
        Vector vector = this.vGuessGame;
        if (vector == null || vector.size() < 1 || Tool.isArrayIndexOutOfBounds(i, this.vGuessGame)) {
            return null;
        }
        return (GuessGame) this.vGuessGame.elementAt(i);
    }

    public GuessGame getGuessFromChoiceByIndex(int i) {
        Vector vector = this.vGuessGameChoice;
        if (vector == null || vector.size() < 1 || Tool.isArrayIndexOutOfBounds(i, this.vGuessGameChoice)) {
            return null;
        }
        return (GuessGame) this.vGuessGameChoice.elementAt(i);
    }

    public boolean isSelectNull() {
        return this.iconindexsel == -1 && this.iconcolorindexsel == -1;
    }

    public boolean isLastNext() {
        Vector vector = this.vGuessGameView;
        return vector == null || vector.size() < 1 || this.nowindex >= this.vGuessGameView.size() - 1;
    }

    public String doGetRightNum() {
        int size;
        Vector vector;
        GuessGame guessFromViewByIndex = getGuessFromViewByIndex(this.nowindex);
        int i = 0;
        if (guessFromViewByIndex == null || (vector = guessFromViewByIndex.vGuessGame) == null || vector.size() <= 0) {
            size = 0;
        } else {
            size = guessFromViewByIndex.vGuessGame.size();
            int i2 = 0;
            while (i < guessFromViewByIndex.vGuessGame.size()) {
                GuessGame guessGame = (GuessGame) guessFromViewByIndex.vGuessGame.elementAt(i);
                if (guessGame != null && guessGame.iconcolorindex == guessGame.iconcolorindexsel && guessGame.iconindex == guessGame.iconindexsel) {
                    i2++;
                }
                i++;
            }
            i = i2;
        }
        return i + "/" + size;
    }
}
