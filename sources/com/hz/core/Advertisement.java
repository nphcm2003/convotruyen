package com.hz.core;

import com.hz.common.Utilities;
import com.hz.gui.GContainer;
import com.hz.gui.GWidget;
import com.hz.main.GameCanvas;
import com.hz.main.GameView;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.Worker;
import com.hz.main.WorldPanel;
import com.hz.net.Message;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import com.lori.common.AndAdvertisement;
import com.lori.common.Tool;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class Advertisement {
    public static final byte AD_GAME = 1;
    public static final byte AD_LOGIN = 0;
    public static final byte AD_TYPE_H = 1;
    public static final byte AD_TYPE_V = 0;
    public static int UIHeight = 0;
    public static int UIWidth = 0;
    public static byte adcurrentindex = 0;
    private static int count = 0;
    public static boolean ishasreqad = false;
    public static String strUI;
    static int temcount;
    public String adDesc;
    public Image adImage;
    public byte[] adImgData;
    public String adUrl;
    public int adcpid;
    public Advertisement adcurrentad;
    public int adscreen;
    public byte adtype;
    UIHandler advertisementUI;
    public Vector vadList;

    public static void setUIWH(int i, int i2) {
        UIWidth = i;
        UIHeight = i2;
        strUI = i + "x" + i2;
    }

    public static void doAdvertisementSendData(byte b) {
        Message message = new Message(10012);
        message.putString(strUI);
        message.putByte(b);
        message.putInt(GameWorld.CP_ID);
        MsgHandler.sendRequest(message);
    }

    public static boolean doAdvertisementGetData(Message message) {
        Advertisement advertisement;
        Advertisement advertisementfrombytes;
        if (message == null) {
            return false;
        }
        int i = message.getInt();
        byte b = message.getByte();
        if (message.getByte() < 0) {
            message.getString();
            if (b == 0) {
                Tool.delDataTable();
            }
            return false;
        }
        byte b2 = message.getByte();
        if (b == 0 && b2 <= 0) {
            Tool.delDataTable();
        }
        if (b == 0) {
            advertisement = new Advertisement();
            advertisement.vadList = new Vector();
        } else {
            advertisement = null;
        }
        for (int i2 = 0; i2 < b2; i2++) {
            if (message.getBoolean() && (advertisementfrombytes = getAdvertisementfrombytes(message)) != null) {
                advertisementfrombytes.adtype = b;
                advertisementfrombytes.adcpid = i;
                advertisementfrombytes.adscreen = 0;
                if (b == 0 && advertisement != null) {
                    advertisement.vadList.addElement(advertisementfrombytes);
                }
                if (1 == b) {
                    GameCanvas.advertisementgame = advertisementfrombytes;
                    if (GameCanvas.advertisementgame.adImgData != null && GameCanvas.advertisementgame.adImgData.length > 0) {
                        GameCanvas.isshowgamead = true;
                        UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
                        UIHandler.upateDataToGameAdvertisement(WorldPanel.gameworldPanelUI);
                    }
                }
            }
        }
        if (b == 0 && advertisement != null) {
            advertisement.doSave();
        }
        return true;
    }

    public void doSave() {
        Vector vector = this.vadList;
        if (vector == null || vector.size() <= 0) {
            return;
        }
        Vector vector2 = new Vector();
        for (int i = 0; i < this.vadList.size(); i++) {
            Advertisement advertisement = (Advertisement) this.vadList.elementAt(i);
            if (advertisement != null && advertisement.adImgData.length > 0) {
                AndAdvertisement andAdvertisement = new AndAdvertisement();
                andAdvertisement.adImgData = new byte[advertisement.adImgData.length];
                System.arraycopy(advertisement.adImgData, 0, andAdvertisement.adImgData, 0, andAdvertisement.adImgData.length);
                andAdvertisement.adDesc = advertisement.adDesc;
                andAdvertisement.adUrl = advertisement.adUrl;
                andAdvertisement.adtype = advertisement.adtype;
                andAdvertisement.adcpid = advertisement.adcpid;
                andAdvertisement.adscreen = advertisement.adscreen;
                vector2.addElement(andAdvertisement);
            }
        }
        Tool.doSaveDataToTable(vector2);
    }

    public boolean initUI2() {
        UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(122);
        if (uIHandlerCreateUIFromXML == null || uIHandlerCreateUIFromXML.getFrameContainer() == null) {
            return false;
        }
        UIObject.getUIObj(uIHandlerCreateUIFromXML);
        uIHandlerCreateUIFromXML.setDefaultListener();
        uIHandlerCreateUIFromXML.show();
        this.advertisementUI = uIHandlerCreateUIFromXML;
        initImg();
        UIHandler.updateDataToAdvertisement(uIHandlerCreateUIFromXML, this);
        GameWorld.changeStage(63);
        return true;
    }

    public void initUI() {
        UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(122);
        UIObject.getUIObj(uIHandlerCreateUIFromXML);
        uIHandlerCreateUIFromXML.setDefaultListener();
        uIHandlerCreateUIFromXML.show();
        this.advertisementUI = uIHandlerCreateUIFromXML;
        initImg();
        GameCanvas.advertisement = this;
        UIHandler.updateDataToAdvertisement(uIHandlerCreateUIFromXML, GameCanvas.advertisement);
        GameWorld.changeStage(63);
    }

    public static Advertisement getAdvertisementfrombytes(Message message) {
        if (message == null) {
            return null;
        }
        Advertisement advertisement = new Advertisement();
        advertisement.adImgData = message.getBytes();
        advertisement.adDesc = message.getString();
        advertisement.adUrl = message.getString();
        advertisement.adImage = Utilities.loadColorImage(advertisement.adImgData, null);
        return advertisement;
    }

    public Advertisement getAdfromIndex(int i) {
        Vector vector = this.vadList;
        if (vector == null || vector.size() <= 0) {
            return null;
        }
        new Advertisement();
        if (com.hz.common.Tool.isArrayIndexOutOfBounds(i, this.vadList)) {
            return null;
        }
        return (Advertisement) this.vadList.elementAt(i);
    }

    public void paint(Graphics graphics) {
        UIHandler uIHandler = this.advertisementUI;
        if (uIHandler != null) {
            uIHandler.draw(graphics);
        }
    }

    public boolean handlerMouse() {
        GWidget gWidgetSearchPressGWidget;
        if (this.advertisementUI == null) {
            return false;
        }
        int xFromPointer = GameCanvas.getXFromPointer(GameCanvas.pointReleasedFlag);
        int yFromPointer = GameCanvas.getYFromPointer(GameCanvas.pointReleasedFlag);
        if (xFromPointer == -1 || yFromPointer == -1) {
            return false;
        }
        GameView.setPointer(xFromPointer, yFromPointer, 1);
        GContainer frameContainer = this.advertisementUI.getFrameContainer();
        if (frameContainer == null || (gWidgetSearchPressGWidget = frameContainer.searchPressGWidget(xFromPointer, yFromPointer)) == null) {
            return false;
        }
        this.advertisementUI.setActionGWidget(gWidgetSearchPressGWidget);
        UIHandler.setWindowFoucsGWidget(gWidgetSearchPressGWidget);
        this.advertisementUI.notifyLayerAction(0);
        return true;
    }

    public boolean handleKey(int i) {
        UIHandler uIHandler = this.advertisementUI;
        if (uIHandler == null) {
            return false;
        }
        uIHandler.handleKey(i);
        return true;
    }

    public void logic(int i) {
        handlerMouse();
        handleKey(i);
        int i2 = count + 1;
        count = i2;
        if (i2 > 50) {
            count = 0;
            changeImg();
        }
    }

    private void initImg() {
        Vector vector = this.vadList;
        if (vector == null || vector.size() <= 0) {
            return;
        }
        adcurrentindex = (byte) 0;
        this.adcurrentad = getAdfromIndex(0);
    }

    public void changeImg() {
        Vector vector = this.vadList;
        if (vector != null && vector.size() > 1) {
            byte b = (byte) (adcurrentindex + 1);
            adcurrentindex = b;
            if (b >= this.vadList.size()) {
                adcurrentindex = (byte) 0;
            }
            this.adcurrentad = getAdfromIndex(adcurrentindex);
            if (GameCanvas.advertisement == null || GameCanvas.advertisement.advertisementUI == null) {
                return;
            }
            UIHandler.updateDataToAdvertisement(GameCanvas.advertisement.advertisementUI, GameCanvas.advertisement);
        }
    }

    public static void doClearGameAd() {
        if (GameCanvas.advertisementgame != null) {
            int i = temcount + 1;
            temcount = i;
            if (i > 200) {
                temcount = 0;
                GameCanvas.advertisementgame = null;
                GameCanvas.isshowgamead = false;
                UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
            }
        }
    }

    public static void doLoadAd() {
        if (ishasreqad) {
            return;
        }
        if (GameWorld.isLoginSetting(8)) {
            Worker.addWork(128, null);
        } else {
            Tool.delDataTable();
        }
        if (GameWorld.isLoginSetting(16)) {
            Worker.addWork(256, null);
        }
        ishasreqad = true;
    }
}
