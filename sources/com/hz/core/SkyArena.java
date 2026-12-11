package com.hz.core;

import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.gui.GContainer;
import com.hz.gui.GWidget;
import com.hz.main.GameCanvas;
import com.hz.main.GameText;
import com.hz.main.GameView;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.WorldMessage;
import com.hz.net.Message;
import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class SkyArena {
    public static final byte SKYARENA_STAGE_BATTLE_FAIL = 1;
    public static final byte SKYARENA_STAGE_BATTLE_WIN = 2;
    public static final byte SKYARENA_STAGE_BATTLE_WIN_ALL = 4;
    public static final byte SKYARENA_WATCH_TYPE_DEFIER = 2;
    public static final byte SKYARENA_WATCH_TYPE_PLAN = 1;
    private static final int SYSN_TIME = 5000;
    public static boolean isfirst;
    public short challengeNumber;
    public long icon1;
    public long icon2;
    public long icon3;
    public int iconpet1;
    public boolean isPass;
    public boolean isupdatesprite;
    public byte job;
    public int killNumber;
    public Player leadPlayer;
    public byte level;
    public String name;
    private long nextSysnTime;
    private int status;
    public short tier;
    public short topNumber;
    public short topType;
    public UIHandler skyarenaUI = null;
    int battleStatusCount = 0;

    public long getNextSysnTime() {
        return this.nextSysnTime;
    }

    public void setNextSysnTime(long j) {
        this.nextSysnTime = j;
    }

    private boolean isStatus(int i) {
        return Tool.isBit(i, this.status);
    }

    public void setStatus(boolean z, int i) {
        this.status = Tool.setBit(z, i, this.status);
    }

    public UIHandler createSkyArenaUI() {
        UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(117);
        if (uIHandlerCreateUIFromXML == null) {
            return null;
        }
        UIObject.getUIObj(uIHandlerCreateUIFromXML).setSkyarena(this);
        uIHandlerCreateUIFromXML.setDefaultListener();
        uIHandlerCreateUIFromXML.show();
        return uIHandlerCreateUIFromXML;
    }

    public static void doEnterSkyArena(Message message, boolean z) {
        if (GameWorld.myPlayer == null) {
            return;
        }
        SkyArena skyArena = new SkyArena();
        if (z) {
            if (!doSkyArenaEntry(skyArena)) {
                return;
            }
        } else if (message == null) {
            return;
        } else {
            skyArena.doGetSkyArenaDatafrombyte(message);
        }
        skyArena.skyarenaUI = skyArena.createSkyArenaUI();
        GameCanvas.skyarena = skyArena;
        GameWorld.changeStage(58);
        UIHandler.updateDataToSkyArenaUI(skyArena.skyarenaUI, true);
        if (z) {
            isfirst = true;
        }
        GameCanvas.skyarena.isupdatesprite = true;
    }

    public static boolean doSkyArenaEntry(SkyArena skyArena) {
        Message receiveMsg;
        if (skyArena == null || !MsgHandler.waitForRequest(new Message(UIDefine.EVENT_PLAYER_RAIDERS_LIB_LEVEL2)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        if (receiveMsg.getByte() < 0) {
            UIHandler.alertMessage(receiveMsg.getString());
            return false;
        }
        skyArena.doGetSkyArenaDatafrombyte(receiveMsg);
        return true;
    }

    public void doGetSkyArenaDatafrombyte(Message message) {
        Player player;
        if (message == null || (player = GameWorld.myPlayer) == null) {
            return;
        }
        this.challengeNumber = message.getShort();
        this.leadPlayer = new Player();
        String string = message.getString();
        long j = message.getLong();
        long j2 = message.getLong();
        long j3 = message.getLong();
        byte b = message.getByte();
        byte b2 = message.getByte();
        int i = message.getInt();
        int i2 = message.getInt();
        this.leadPlayer.setName(string);
        this.leadPlayer.setIcon1(j);
        this.leadPlayer.setIcon2(j2);
        this.leadPlayer.setIcon3(j3);
        this.leadPlayer.setJob(b);
        this.leadPlayer.setLevel(b2);
        this.leadPlayer.skyarenaPoint = i;
        player.skyarenaPoint = i2;
        this.icon1 = message.getLong();
        this.icon2 = message.getLong();
        this.icon3 = message.getLong();
        this.name = message.getString();
        this.job = message.getByte();
        this.level = message.getByte();
        this.tier = message.getShort();
        this.killNumber = message.getInt();
        this.topType = message.getShort();
        this.topNumber = message.getShort();
        this.isPass = message.getBoolean();
        this.leadPlayer.setIconpet1(message.getShort());
    }

    public boolean handleMouse() {
        GWidget gWidgetSearchPressGWidget;
        if (this.skyarenaUI == null) {
            return false;
        }
        int xFromPointer = GameCanvas.getXFromPointer(GameCanvas.pointReleasedFlag);
        int yFromPointer = GameCanvas.getYFromPointer(GameCanvas.pointReleasedFlag);
        if (xFromPointer == -1 || yFromPointer == -1) {
            return false;
        }
        GameView.setPointer(xFromPointer, yFromPointer, 1);
        GContainer frameContainer = this.skyarenaUI.getFrameContainer();
        if (frameContainer == null || (gWidgetSearchPressGWidget = frameContainer.searchPressGWidget(xFromPointer, yFromPointer)) == null) {
            return false;
        }
        this.skyarenaUI.setActionGWidget(gWidgetSearchPressGWidget);
        UIHandler.setWindowFoucsGWidget(gWidgetSearchPressGWidget);
        this.skyarenaUI.notifyLayerAction(0);
        return true;
    }

    public boolean handleKey(int i) {
        UIHandler uIHandler = this.skyarenaUI;
        if (uIHandler == null) {
            return false;
        }
        uIHandler.handleKey(i);
        return true;
    }

    public void logic(int i) {
        Player player = GameWorld.myPlayer;
        if (isStatus(1)) {
            UIHandler.alertMessage(getBattleFailStr());
            setStatus(false, 1);
        }
        if (isfirst) {
            UIHandler.alertMessage(getSkyArenaFirstEnterStr());
            isfirst = false;
        }
        handleMouse();
        handleKey(i);
        if ((MsgHandler.httpConn == null || !MsgHandler.httpConn.isBusy()) && System.currentTimeMillis() >= this.nextSysnTime) {
            MsgHandler.sendRequest(MsgHandler.createSkyArenaRefresh());
            this.nextSysnTime = System.currentTimeMillis() + 5000;
        }
    }

    public void paint(Graphics graphics) {
        UIHandler uIHandler = this.skyarenaUI;
        if (uIHandler != null) {
            uIHandler.draw(graphics);
        }
    }

    public static void doSkyArenaRefresh(Message message) {
        SkyArena skyArena;
        if (message == null || (skyArena = GameCanvas.skyarena) == null) {
            return;
        }
        byte b = message.getByte();
        if (b == 1) {
            doclearSkyArena(false);
            return;
        }
        if (b == 2) {
            doclearSkyArena(false);
            return;
        }
        if (b == 3) {
            int i = skyArena.battleStatusCount + 1;
            skyArena.battleStatusCount = i;
            if (i > 3) {
                skyArena.battleStatusCount = 0;
                MsgHandler.waitForRequest(MsgHandler.createWorldDataReflashMsg());
                return;
            }
            return;
        }
        if (b == 0) {
            short s = skyArena.tier;
            boolean z = skyArena.isupdatesprite;
            skyArena.doGetSkyArenaDatafrombyte(message);
            if (skyArena.isStatus(2)) {
                UIHandler.alertMessage(skyArena.getBattleWinStr());
                skyArena.setStatus(false, 2);
            }
            boolean z2 = s != GameCanvas.skyarena.tier || z;
            if (z) {
                skyArena.isupdatesprite = false;
            }
            UIHandler uIHandler = skyArena.skyarenaUI;
            if (uIHandler == null) {
                UIHandler uIHandlerCreateSkyArenaUI = skyArena.createSkyArenaUI();
                skyArena.skyarenaUI = uIHandlerCreateSkyArenaUI;
                UIHandler.updateDataToSkyArenaUI(uIHandlerCreateSkyArenaUI, true);
            } else {
                UIObject uIObject = uIHandler.getUIObject();
                if (uIObject != null) {
                    uIObject.setSkyarena(skyArena);
                    UIHandler.updateDataToSkyArenaUI(skyArena.skyarenaUI, z2);
                }
            }
        }
    }

    public static void doSkyArenaExit() {
        Message receiveMsg;
        if (UIHandler.waitForTwiceSureUI(GameText.STR_SKYARENA_EXIT_TITLE, GameText.STR_SKYARENA_EXIT_ASK, 3) == 10 && MsgHandler.waitForRequest(new Message(UIDefine.EVENT_PLAYER_RAIDERS_NAME)) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
            } else {
                doclearSkyArena(false);
            }
        }
    }

    public static void doSkyArenaPK() {
        Message receiveMsg;
        if (MsgHandler.waitForRequest(new Message(UIDefine.EVENT_PLAYER_RAIDERS_LIB_DETAIL)) && (receiveMsg = MsgHandler.getReceiveMsg()) != null && receiveMsg.getByte() < 0) {
            UIHandler.alertMessage(receiveMsg.getString());
        }
    }

    public static void doSkyArenaWatchInfo(byte b) {
        Message receiveMsg;
        UIObject uIObject;
        if (GameCanvas.skyarena == null) {
            return;
        }
        Message message = new Message(UIDefine.EVENT_PLAYER_RAIDERS_LIB_PANEL);
        message.putByte(b);
        message.putShort(GameCanvas.skyarena.tier);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            String string = receiveMsg.getString();
            int i = receiveMsg.getInt();
            UIHandler.alertMessage(string);
            GameCanvas.skyarena.killNumber = i;
            if (GameCanvas.skyarena.skyarenaUI == null || (uIObject = GameCanvas.skyarena.skyarenaUI.getUIObject()) == null) {
                return;
            }
            uIObject.setSkyarena(GameCanvas.skyarena);
            UIHandler.updateDataToSkyArenaUI(GameCanvas.skyarena.skyarenaUI, true);
        }
    }

    public static void doclearSkyArena(boolean z) {
        GameCanvas.skyarena = null;
        if (z && GameCanvas.gStage == 31) {
            WorldMessage.addPromptMsg(GameText.STR_SKYARENA_END);
        } else {
            GameWorld.changeStage(13);
        }
    }

    public String getSkyArenaFirstEnterStr() {
        if (GameCanvas.skyarena == null) {
            return "";
        }
        return Utilities.manageString(GameText.STR_SKYARENA_FIRST_ENTER_INFO, ((int) GameCanvas.skyarena.tier) + "");
    }

    public String getBattleFailStr() {
        return GameText.STR_SKYARENA_BATTLE_FAIL_INFO;
    }

    public String getBattleWinStr() {
        if (GameCanvas.skyarena == null) {
            return "";
        }
        if (GameCanvas.skyarena.isPass) {
            return GameText.STR_SKYARENA_BATTLE_WIN_ALL_INFO;
        }
        return Utilities.manageString(GameText.STR_SKYARENA_BATTLE_WIN_INFO, new String[]{((int) GameCanvas.skyarena.tier) + "", GameCanvas.skyarena.name});
    }
}
