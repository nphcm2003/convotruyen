package com.hz.main;

import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.core.Item;
import com.hz.core.NewEscortPoint;
import com.hz.core.ObjectData;
import com.hz.gui.GContainer;
import com.hz.gui.GLabel;
import com.hz.gui.GWidget;
import com.hz.gui.GWindow;
import com.hz.image.ImageSet;
import com.hz.net.Message;
import com.hz.ui.UIHandler;
import com.hz.ui.UIListener;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class WorldMap implements UIListener {
    protected static final int ARC_WIDTH = 8;
    protected static final int ARC_WIDTH_HALF = 4;
    public static final int DRAG_MIN_DISTANCE = 30;
    protected static final byte STATE_FINISH = 2;
    protected static final byte STATE_HAVE_EVENT = 1;
    protected static final byte STATE_NONE = 0;
    private static WorldMap worldMap;
    ObjectData curSelectMap;
    int dragDistance;
    int offsetX;
    int offsetXMax;
    int offsetY;
    int offsetYMax;
    UIHandler panelUI;
    int pressX;
    int pressY;
    int targetOffsetX;
    int targetOffsetY;
    Vector mapList = new Vector();
    protected int mapWidth = 320;
    protected int mapHeight = NewEscortPoint.STANDARD_HEIGHT;
    protected int mapWidthHalf = 320 / 2;
    protected int mapHeightHalf = NewEscortPoint.STANDARD_HEIGHT / 2;
    Image img = Utilities.readPNGFile("/common/wm.png");
    byte haveEventSign = 2;

    private void processMapPanel(UIHandler uIHandler, int i) {
    }

    public static void doEnterWorldMap() {
        Message receiveMsg;
        if (MsgHandler.waitForRequest(MsgHandler.createWorldMapMsg()) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            WorldMap worldMap2 = new WorldMap();
            worldMap = worldMap2;
            worldMap2.fromBytes(receiveMsg);
            GameWorld.changeStage(60);
        }
    }

    protected WorldMap() {
        UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(110);
        this.panelUI = uIHandlerCreateUIFromXML;
        if (uIHandlerCreateUIFromXML != null) {
            uIHandlerCreateUIFromXML.setListener(this);
            this.panelUI.show();
            WorldMessage.initWorldShowLocation(this.panelUI, false);
        }
        updateCamera(this.mapWidthHalf, this.mapHeightHalf, true);
        this.offsetXMax = GameCanvas.SCREEN_WIDTH - this.mapWidth;
        this.offsetYMax = GameCanvas.SCREEN_HEIGHT - this.mapHeight;
    }

    void fromBytes(Message message) {
        this.mapList.removeAllElements();
        byte b = message.getByte();
        for (int i = 0; i < b; i++) {
            this.mapList.addElement(ObjectData.createWorldMapPosObject(Tool.byte2short(message.getByte()), message.getShort(), message.getShort(), message.getString(), message.getByte()));
        }
    }

    Vector fromListBytes(Message message) {
        Vector vector = new Vector();
        byte b = message.getByte();
        for (int i = 0; i < b; i++) {
            vector.addElement(ObjectData.createWorldMapObject(message.getShort(), message.getString(), message.getString(), message.getByte(), message.getByte()));
        }
        return vector;
    }

    void doGetMapList() {
        Message receiveMsg;
        ObjectData objectData = this.curSelectMap;
        if (objectData == null) {
            return;
        }
        int i = objectData.int0;
        String str = this.curSelectMap.str0;
        if (MsgHandler.waitForRequest(MsgHandler.createWorldMapListMsg(i)) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            createMapListUI(str, fromListBytes(receiveMsg));
        }
    }

    void doJumpMap(ObjectData objectData) {
        Message receiveMsg;
        if (SafeLock.doSafeLockVerify() && objectData != null && MsgHandler.waitForRequest(MsgHandler.createWorldMapEnterMsg(objectData.int0)) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() == 1) {
                short s = receiveMsg.getShort();
                int i = receiveMsg.getInt();
                Player player = GameWorld.myPlayer;
                if (player == null || player.bag == null) {
                    return;
                }
                Item item = player.bag.getItem(s);
                if (item == null || item.id != i) {
                    MsgHandler.worldReflashType = MsgHandler.WORLD_REFLASH_ALL;
                }
                player.bag.removeBagItemByPos(s, 1);
            }
            MsgHandler.processDataBlockFlagMsg(receiveMsg);
        }
    }

    void handleKey(int i) {
        if (i == -7) {
            exit();
            return;
        }
        int i2 = this.mapWidthHalf;
        int i3 = this.mapHeightHalf;
        ObjectData objectData = this.curSelectMap;
        if (objectData != null) {
            i2 = objectData.int1;
            i3 = this.curSelectMap.int2;
        }
        if (i != -6) {
            if (i == 50) {
                checkMapSelect(i2, i3 - 50, this.curSelectMap);
                return;
            }
            if (i != 56) {
                switch (i) {
                    case 52:
                        checkMapSelect(i2 - 50, i3, this.curSelectMap);
                        break;
                    case 54:
                        checkMapSelect(i2 + 50, i3, this.curSelectMap);
                        break;
                }
                return;
            }
            checkMapSelect(i2, i3 + 50, this.curSelectMap);
            return;
        }
        checkMapSelect(i2, i3, null);
    }

    void exit() {
        GameWorld.changeStage(20);
    }

    void handlerMousePressed() {
        int xFromPointer = GameCanvas.getXFromPointer(GameCanvas.pointPressedFlag);
        int yFromPointer = GameCanvas.getYFromPointer(GameCanvas.pointPressedFlag);
        if (xFromPointer == -1 || yFromPointer == -1) {
            return;
        }
        this.pressX = xFromPointer;
        this.pressY = yFromPointer;
        this.dragDistance = 0;
        GameCanvas.pointPressedFlag = Integer.MIN_VALUE;
    }

    void handlerMouseDragged() {
        int xFromPointer = GameCanvas.getXFromPointer(GameCanvas.pointDraggedFlag);
        int yFromPointer = GameCanvas.getYFromPointer(GameCanvas.pointDraggedFlag);
        if (xFromPointer == -1 || yFromPointer == -1) {
            return;
        }
        int i = xFromPointer - this.pressX;
        int i2 = yFromPointer - this.pressY;
        this.dragDistance += Math.abs(i) + Math.abs(i2);
        int i3 = this.offsetXMax;
        if (i3 < 0) {
            int iSumValue = Tool.sumValue(this.offsetX, i, i3, 0);
            this.offsetX = iSumValue;
            this.targetOffsetX = iSumValue;
        }
        int i4 = this.offsetYMax;
        if (i4 < 0) {
            int iSumValue2 = Tool.sumValue(this.offsetY, i2, i4, 0);
            this.offsetY = iSumValue2;
            this.targetOffsetY = iSumValue2;
        }
        this.pressX = xFromPointer;
        this.pressY = yFromPointer;
        GameCanvas.pointDraggedFlag = Integer.MIN_VALUE;
    }

    void handlerMouseReleased() {
        int xFromPointer = GameCanvas.getXFromPointer(GameCanvas.pointReleasedFlag);
        int yFromPointer = GameCanvas.getYFromPointer(GameCanvas.pointReleasedFlag);
        if (xFromPointer == -1 || yFromPointer == -1 || this.dragDistance >= 30 || handlerPanelMouseReleased(xFromPointer, yFromPointer)) {
            return;
        }
        checkMapSelect(xFromPointer - this.offsetX, yFromPointer - this.offsetY, null, true);
    }

    void checkMapSelect(int i, int i2, ObjectData objectData) {
        checkMapSelect(i, i2, objectData, false);
    }

    void checkMapSelect(int i, int i2, ObjectData objectData, boolean z) {
        if (Tool.rectIn(0, 0, this.mapWidth, this.mapHeight, i, i2)) {
            ObjectData objectData2 = null;
            int i3 = 9999;
            for (int i4 = 0; i4 < this.mapList.size(); i4++) {
                ObjectData objectData3 = (ObjectData) this.mapList.elementAt(i4);
                if (objectData3 != null && (objectData == null || objectData3 != objectData)) {
                    int iAbs = Math.abs(objectData3.int1 - i) + Math.abs(objectData3.int2 - i2);
                    if ((!z || iAbs < 80) && iAbs < i3) {
                        objectData2 = objectData3;
                        i3 = iAbs;
                    }
                }
            }
            if (objectData2 == null) {
                return;
            }
            if (z) {
                this.curSelectMap = objectData2;
            }
            if (this.curSelectMap == objectData2) {
                doGetMapList();
            } else {
                this.curSelectMap = objectData2;
            }
            ObjectData objectData4 = this.curSelectMap;
            if (objectData4 != null) {
                updateCamera(objectData4.int1, this.curSelectMap.int2, z);
            }
        }
    }

    private final boolean handlerPanelMouseReleased(int i, int i2) {
        GContainer frameContainer;
        GWidget gWidgetSearchPressGWidget;
        UIHandler uIHandler = this.panelUI;
        if (uIHandler == null || (frameContainer = uIHandler.getFrameContainer()) == null || (gWidgetSearchPressGWidget = frameContainer.searchPressGWidget(i, i2)) == null) {
            return false;
        }
        this.panelUI.setActionGWidget(gWidgetSearchPressGWidget);
        if (gWidgetSearchPressGWidget.getEventType() == 998) {
            handleKey(-7);
            return true;
        }
        this.panelUI.notifyLayerAction(0);
        return true;
    }

    void updateCamera(int i, int i2, boolean z) {
        this.targetOffsetX = Tool.getOffsetValue(i, this.mapWidth, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HALF_WIDTH);
        int offsetValue = Tool.getOffsetValue(i2, this.mapHeight, GameCanvas.SCREEN_HEIGHT, GameCanvas.SCREEN_HALF_HEIGHT);
        this.targetOffsetY = offsetValue;
        if (z) {
            this.offsetX = this.targetOffsetX;
            this.offsetY = offsetValue;
        }
    }

    void logicMap(int i) {
        handleKey(i);
        handlerMousePressed();
        handlerMouseDragged();
        handlerMouseReleased();
        MsgHandler.doSoftSync();
        int i2 = this.targetOffsetX;
        int i3 = this.offsetX;
        if (i2 == i3 && this.targetOffsetY == this.offsetY) {
            return;
        }
        this.offsetX = Tool.entropy(i3, i2, false);
        this.offsetY = Tool.entropy(this.offsetY, this.targetOffsetY, false);
    }

    void paintMap(Graphics graphics) {
        GameView.clearScreen(graphics);
        Utilities.drawGameImage(graphics, this.img, this.offsetX, this.offsetY, 20);
        drawMapObject(graphics);
        UIHandler uIHandler = this.panelUI;
        if (uIHandler != null) {
            uIHandler.draw(graphics);
        }
    }

    void drawMapObject(Graphics graphics) {
        for (int i = 0; i < this.mapList.size(); i++) {
            ObjectData objectData = (ObjectData) this.mapList.elementAt(i);
            if (objectData != null) {
                int i2 = objectData.int1 + this.offsetX;
                int i3 = objectData.int2 + this.offsetY;
                String str = objectData.str0;
                int i4 = i3 - 4;
                graphics.setColor(16762368);
                graphics.fillArc(i2 - 4, i4, 8, 8, 0, 360);
                if (objectData == this.curSelectMap && GameCanvas.isMotion == 1) {
                    graphics.setColor(65488);
                    graphics.fillArc(i2 - 5, i3 - 5, 10, 10, 0, 360);
                }
                int mapStatus = objectData.getMapStatus();
                if (mapStatus == 1) {
                    drawSign(graphics, i2, i3 - 6);
                } else if (mapStatus == 2) {
                    graphics.setColor(10551283);
                    graphics.drawString("(Xong)", i2, i4, 33);
                }
            }
        }
    }

    void drawSign(Graphics graphics, int i, int i2) {
        ImageSet imageSet = GameView.signSetBig;
        if (imageSet == null) {
            return;
        }
        imageSet.draw(graphics, this.haveEventSign, i, i2 - GameCanvas.isMotion, false, 0, 33);
    }

    public static void clean() {
        worldMap = null;
    }

    public static void logic(int i) {
        WorldMap worldMap2 = worldMap;
        if (worldMap2 != null) {
            worldMap2.logicMap(i);
        }
    }

    public static void paint(Graphics graphics) {
        WorldMap worldMap2 = worldMap;
        if (worldMap2 != null) {
            worldMap2.paintMap(graphics);
        }
    }

    void doViewMapData(UIHandler uIHandler, ObjectData objectData) {
        if (objectData == null) {
            return;
        }
        Vector vector = new Vector();
        vector.addElement(GameText.getText(4));
        vector.addElement(GameText.getText(GameText.TI_ENTER));
        String str = objectData.str1;
        if (objectData.byte0 == 1) {
            str = str + "\n/cFFFF00(Cần đá dịch chuyển)/p";
        }
        UIHandler.createAreaMessageWin(str, Tool.getStringArrayByVector(vector), objectData, this, (byte) -1, uIHandler);
    }

    void createMapListUI(String str, Vector vector) {
        UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(109);
        uIHandlerCreateUIFromXML.setListener(this);
        updateMapListUI(uIHandlerCreateUIFromXML, str, vector);
        uIHandlerCreateUIFromXML.show();
        UIHandler.addUI(uIHandlerCreateUIFromXML);
    }

    void updateMapListUI(UIHandler uIHandler, String str, Vector vector) {
        GContainer gContainer;
        if (uIHandler == null) {
            return;
        }
        try {
            GLabel gLabel = (GLabel) uIHandler.getGWidgetByEventType(UIHandler.EVENT_WORLD_MAP_TITLE);
            if (gLabel != null) {
                gLabel.setText(str);
            }
            GWindow gWindow = (GWindow) uIHandler.getGWidgetByEventType(UIHandler.EVENT_WORLD_MAP_WINDOW);
            if (gWindow == null || (gContainer = (GContainer) uIHandler.getGWidgetByEventType(UIHandler.EVENT_WORLD_MAP_LIB)) == null) {
                return;
            }
            for (int i = 0; i < vector.size(); i++) {
                ObjectData objectData = (ObjectData) vector.elementAt(i);
                if (objectData != null) {
                    String str2 = objectData.str0;
                    GContainer gContainer2 = (GContainer) gContainer.getClone();
                    GLabel gLabel2 = (GLabel) gContainer2.getJavaChildByEvent(UIHandler.EVENT_WORLD_MAP_NAME);
                    if (gLabel2 != null) {
                        gLabel2.setText(str2);
                        if (objectData.getMapStatus() == 1) {
                            gLabel2.setIconValue(this.haveEventSign, 1024);
                        }
                    }
                    gContainer2.setObj(objectData);
                    gWindow.add(gContainer2);
                }
            }
            if (gWindow.focusWidget == null) {
                gWindow.setFirstFocus();
            }
        } catch (Exception unused) {
        }
    }

    private void processMapList(UIHandler uIHandler, int i) {
        GWindow gWindow;
        GWidget gWidget;
        ObjectData objectData;
        GWidget actionGWidget;
        if (i != 0 || (gWindow = (GWindow) uIHandler.getGWidgetByEventType(UIHandler.EVENT_WORLD_MAP_WINDOW)) == null || (gWidget = gWindow.focusWidget) == null || (objectData = (ObjectData) gWidget.getObj()) == null || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (eventType == 10903 || eventType == 10904) {
            doViewMapData(uIHandler, objectData);
        }
    }

    private void processInfoList(UIHandler uIHandler, int i) {
        GWindow gWindow;
        GLabel gLabel;
        String text;
        ObjectData objectData;
        if (i != 0 || (gWindow = (GWindow) uIHandler.getGWidgetByEventType(2)) == null || (gLabel = (GLabel) gWindow.focusWidget) == null || (text = gLabel.getText()) == null || (objectData = (ObjectData) gWindow.getObj()) == null) {
            return;
        }
        uIHandler.close();
        if (text.equals(GameText.getText(GameText.TI_ENTER))) {
            doJumpMap(objectData);
        }
    }

    @Override // com.hz.ui.UIListener
    public void processLayerAction(UIHandler uIHandler, int i) {
        if (uIHandler == null) {
            return;
        }
        int type = uIHandler.getType();
        if (type == 15) {
            processInfoList(uIHandler, i);
        } else if (type == 109) {
            processMapList(uIHandler, i);
        } else {
            if (type != 110) {
                return;
            }
            processMapPanel(uIHandler, i);
        }
    }

    @Override // com.hz.ui.UIListener
    public void processLayerClose(UIHandler uIHandler) {
        uIHandler.close();
    }
}
