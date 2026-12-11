package com.hz.core;

import com.hz.actor.ListPlayer;
import com.hz.actor.Model;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.image.ImageSet;
import com.hz.main.GameCanvas;
import com.hz.main.GameText;
import com.hz.main.GameView;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.WorldPanel;
import com.hz.net.Message;
import com.hz.sprite.GameSprite;
import com.hz.ui.KeyUIAction;
import com.hz.ui.UIAction;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.lang.reflect.Array;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class NewEscort extends Escort {
    public static final byte DRAW_INDEX_LIB_WH = 1;
    public static final byte DRAW_INDEX_TIME = 0;
    public static final byte DRAW_INDEX_UI_WH = 2;
    public static final int KEYMOVE = 40;
    public static int checkXX;
    public static int checkYY;
    public static int selectx;
    int dragDistance;
    byte hunPosID;
    Image img;
    public NewEscortPoint keypoint;
    byte myPosID;
    public UIHandler newEscortUI;
    int offsetX;
    int offsetXMax;
    int offsetY;
    int offsetYMax;
    public NewEscortPoint[] pointList;
    int pressX;
    int pressY;
    int targetOffsetX;
    int targetOffsetY;
    public int[][] drawXY = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 3, 2);
    protected int mapWidth = 320;
    protected int mapHeight = NewEscortPoint.STANDARD_HEIGHT;
    int selectPos = -1;
    protected int mapWidthHalf = 320 / 2;
    protected int mapHeightHalf = NewEscortPoint.STANDARD_HEIGHT / 2;

    public boolean isNowPos(NewEscortPoint newEscortPoint) {
        return true;
    }

    public static Escort fromBytes(Message message, GameSprite gameSprite) {
        int h;
        int w;
        byte b;
        byte b2;
        long j;
        long j2;
        long j3;
        GameSprite gameSpriteCreateSpriteByIcon;
        try {
            if (GameWorld.myPlayer == null) {
                return null;
            }
            UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(111);
            if (uIHandlerCreateUIFromXML != null) {
                w = uIHandlerCreateUIFromXML.getFrameContainer().getW();
                h = uIHandlerCreateUIFromXML.getFrameContainer().getH();
            } else {
                h = 0;
                w = 0;
            }
            int i = message.getByte();
            int i2 = message.getInt();
            int i3 = message.getInt();
            short s = message.getShort();
            byte b3 = message.getByte();
            NewEscortPoint[] newEscortPointArr = new NewEscortPoint[i];
            for (int i4 = 0; i4 < i; i4++) {
                newEscortPointArr[i4] = NewEscortPoint.fromNewEscortPoint(message, w, h);
            }
            byte b4 = message.getByte();
            if (b4 == 2) {
                long j4 = message.getLong();
                long j5 = message.getLong();
                long j6 = message.getLong();
                b2 = message.getByte();
                b = message.getByte();
                j2 = j4;
                j3 = j5;
                j = j6;
            } else {
                GameWorld.myPlayer.clearFightPower();
                byte b5 = message.getByte();
                for (int i5 = 0; i5 < b5; i5++) {
                    GameWorld.myPlayer.addFightPower(message.getShort(), message.getShort());
                }
                GameWorld.myPlayer.checkHPMP();
                b = -1;
                b2 = 0;
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            try {
                NewEscort newEscort = new NewEscort();
                newEscort.pointList = newEscortPointArr;
                newEscort.myPosID = b3;
                newEscort.hunPosID = b;
                newEscort.type = b4;
                newEscort.round = s;
                if (b4 == 2) {
                    newEscort.setRobMove(b2);
                    newEscort.robEscortModel = new ListPlayer();
                    newEscort.robEscortModel.setDir((byte) 1);
                    newEscort.robEscortModel.setPlayerSprite(GameSprite.cloneSprite(gameSprite));
                    newEscort.robEscortModel.setAnimationByDir(false);
                    newEscort.robEscortModel.setPos(newEscort.getHunPosXY(true), newEscort.getHunPosXY(false));
                    gameSpriteCreateSpriteByIcon = GameSprite.createSpriteByIcon(j2, j3, j, false);
                } else {
                    gameSpriteCreateSpriteByIcon = gameSprite;
                }
                newEscort.escortModel = new ListPlayer();
                newEscort.escortModel.setDir((byte) 0);
                newEscort.escortModel.setPlayerSprite(gameSpriteCreateSpriteByIcon);
                newEscort.escortModel.setAnimationByDir(false);
                newEscort.imgSet = ImageSet.createImageSet(Utilities.PATH_COMMON, Escort.IMAGE_SET_ID);
                newEscort.nextMoveTime = System.currentTimeMillis() + ((long) i2);
                newEscort.nextOverTime = System.currentTimeMillis() + ((long) i3);
                newEscort.nextUpdateTime = System.currentTimeMillis() + 5000;
                return newEscort;
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    public void setMyposXY() {
        int myPosXY = getMyPosXY(true);
        int myPosXY2 = getMyPosXY(false);
        if (this.escortModel != null) {
            this.escortModel.setPos(myPosXY, myPosXY2);
        }
    }

    public void setHunposXY() {
        int hunPosXY = getHunPosXY(true);
        int hunPosXY2 = getHunPosXY(false);
        if (this.robEscortModel != null) {
            this.robEscortModel.setPos(hunPosXY, hunPosXY2);
        }
    }

    public int getMyPosXY(boolean z) {
        NewEscortPoint newEscortPointByID = getNewEscortPointByID(this.myPosID);
        if (newEscortPointByID == null) {
            return -1;
        }
        int[] iArr = this.drawXY[2];
        return z ? newEscortPointByID.getAbsPx(iArr[0]) : newEscortPointByID.getAbsPy(iArr[1]) + (this.drawXY[1][1] / 2);
    }

    public int getHunPosXY(boolean z) {
        NewEscortPoint newEscortPointByID = getNewEscortPointByID(this.hunPosID);
        if (newEscortPointByID == null) {
            return -1;
        }
        int[] iArr = this.drawXY[2];
        return z ? newEscortPointByID.getAbsPx(iArr[0]) : newEscortPointByID.getAbsPy(iArr[1]) + (this.drawXY[1][1] / 2);
    }

    @Override // com.hz.core.Escort
    public void paint(Graphics graphics) {
        GameView.clearScreen(graphics);
        GameView.fillAlphaRect(graphics, Integer.MIN_VALUE, 0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
        if (GameWorld.getEscortUI() != null) {
            GameWorld.getEscortUI().draw(graphics);
            paintPointLine(graphics);
            paintPointIcon(graphics);
        }
        if (this.escortModel != null && this.escortModel.getPlayerSprite() != null) {
            this.escortModel.getPlayerSprite().draw(graphics, this.escortModel.getPx() + this.offsetX, this.escortModel.getPy() + this.offsetY);
        }
        if (this.robEscortModel != null && this.robEscortModel.getPlayerSprite() != null) {
            this.robEscortModel.getPlayerSprite().draw(graphics, this.robEscortModel.getPx() + this.offsetX, this.robEscortModel.getPy() + this.offsetY);
        }
        int i = this.timeX;
        int i2 = this.timeY;
        graphics.setColor(0);
        if (this.type == 2) {
            if (isRobMove()) {
                return;
            }
            GameView.drawSimpleBorderString(graphics, 0, 16777215, getHunInfo(), GameCanvas.SCREEN_HALF_WIDTH, GameCanvas.SCREEN_HALF_HEIGHT, 17);
            return;
        }
        graphics.setColor(16730112);
        if (!isMoveTime()) {
            setEscortTimeTXT(new int[]{705, 50, 0, 20, 0, 0});
            Utilities.drawPlanTimeStype(graphics, this.nextMoveTime, i, i2, 20, false, GameView.IMG_SET_NUMBER_BATTLE_TIME2);
        } else if (!isOverTimeMove()) {
            setEscortTimeTXT(new int[]{705, 51, 0, 20, 0, 0});
            Utilities.drawPlanTimeStype(graphics, this.nextOverTime, i, i2, 20, false, GameView.IMG_SET_NUMBER_BATTLE_TIME2);
        } else {
            setEscortTimeTXT(new int[]{705, 52, 0, 20, 0, 0});
        }
    }

    public void paintPointLine(Graphics graphics) {
        byte[] bArr;
        NewEscortPoint[] newEscortPointArr = this.pointList;
        if (newEscortPointArr == null || newEscortPointArr.length <= 0) {
            return;
        }
        int[] iArr = this.drawXY[2];
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = 0;
        while (true) {
            NewEscortPoint[] newEscortPointArr2 = this.pointList;
            if (i3 >= newEscortPointArr2.length) {
                return;
            }
            NewEscortPoint newEscortPoint = newEscortPointArr2[i3];
            if (newEscortPoint != null && (bArr = newEscortPoint.connectID) != null) {
                for (byte b : bArr) {
                    NewEscortPoint newEscortPointByID = getNewEscortPointByID(b);
                    if (newEscortPointByID != null) {
                        Utilities.drawBoldLine(newEscortPoint.getAbsPx(i) + this.offsetX, newEscortPoint.getAbsPy(i2) + this.offsetY, newEscortPointByID.getAbsPx(i) + this.offsetX, newEscortPointByID.getAbsPy(i2) + this.offsetY, 16777215, graphics);
                    }
                }
            }
            i3++;
        }
    }

    public NewEscortPoint getNewEscortPointByID(int i) {
        if (this.pointList == null) {
            return null;
        }
        int i2 = 0;
        while (true) {
            NewEscortPoint[] newEscortPointArr = this.pointList;
            if (i2 >= newEscortPointArr.length) {
                return null;
            }
            NewEscortPoint newEscortPoint = newEscortPointArr[i2];
            if (newEscortPoint != null && newEscortPoint.id == i) {
                return newEscortPoint;
            }
            i2++;
        }
    }

    public void paintPointIcon(Graphics graphics) {
        NewEscortPoint[] newEscortPointArr = this.pointList;
        if (newEscortPointArr == null || newEscortPointArr.length <= 0) {
            return;
        }
        int[] iArr = this.drawXY[2];
        int i = 0;
        int i2 = iArr[0];
        int i3 = iArr[1];
        while (true) {
            NewEscortPoint[] newEscortPointArr2 = this.pointList;
            if (i >= newEscortPointArr2.length) {
                return;
            }
            NewEscortPoint newEscortPoint = newEscortPointArr2[i];
            if (newEscortPoint != null) {
                int absPx = newEscortPoint.getAbsPx(i2) + this.offsetX;
                int absPy = newEscortPoint.getAbsPy(i3) + this.offsetY;
                if (i == 0) {
                    this.imgSet.drawFrame(graphics, 10, absPx, absPy, 0, 3);
                    this.imgSet.drawFrame(graphics, 7, absPx, absPy, 0, 3);
                } else if (i == this.pointList.length - 1) {
                    this.imgSet.drawFrame(graphics, 10, absPx, absPy, 0, 3);
                    this.imgSet.drawFrame(graphics, 8, absPx, absPy, 0, 3);
                } else {
                    this.imgSet.drawFrame(graphics, 10, absPx, absPy, 0, 3);
                    this.imgSet.drawFrame(graphics, newEscortPoint.getImageIcon(), absPx, absPy, 0, 3);
                }
            }
            i++;
        }
    }

    @Override // com.hz.core.Escort
    public void logic() {
        handlerMousePressed();
        handlerMouseDragged();
        handlerMouseReleased();
        int i = this.targetOffsetX;
        int i2 = this.offsetX;
        if (i != i2 || this.targetOffsetY != this.offsetY) {
            this.offsetX = Tool.entropy(i2, i, false);
            this.offsetY = Tool.entropy(this.offsetY, this.targetOffsetY, false);
        }
        if (!Tool.isNullText(this.battleMsg)) {
            UIHandler.alertMessage(GameText.getText(32), this.battleMsg);
            this.battleMsg = null;
        }
        if (this.escortModel != null) {
            this.escortModel.logic();
            if (this.moveCount < this.moveMaxCount && this.moveStartTime + ((long) (this.moveCount * this.moveTime)) < System.currentTimeMillis()) {
                this.moveCount++;
                byte dirByMovePixels = WorldPanel.getDirByMovePixels(this.moveDirX, this.moveDirY, false);
                if (this.escortModel.getDir() != dirByMovePixels) {
                    this.escortModel.setDir(dirByMovePixels);
                }
                this.escortModel.setAnimationByDir(true);
                int i3 = this.moveDirX;
                int i4 = this.moveDirY;
                if (this.escortModel.getPx() == getMyPosXY(true)) {
                    i3 = 0;
                }
                if (this.escortModel.getPy() == getMyPosXY(false)) {
                    i4 = 0;
                }
                this.escortModel.move(i3, i4);
                if (this.moveCount == this.moveMaxCount) {
                    this.escortModel.setAnimationByDir(false);
                    clearAutoMove();
                }
            }
            if (isMoveTime() && !isOverTimeMove()) {
                if (!isStatus(8)) {
                    setStatus(true, 8);
                }
            } else {
                setStatus(false, 8);
            }
        }
        if (this.robEscortModel != null) {
            this.robEscortModel.logic();
        }
        if ((MsgHandler.httpConn == null || !MsgHandler.httpConn.isBusy()) && System.currentTimeMillis() >= this.nextUpdateTime) {
            MsgHandler.sendRequest(MsgHandler.createEscortRefreshMsg(this.round));
            this.nextUpdateTime = System.currentTimeMillis() + 5000;
        }
    }

    public void handleKey(int i) {
        UIObject uIObject;
        NewEscortPoint newEscortPointByID;
        if (i == -7) {
            return;
        }
        int[] iArr = this.drawXY[2];
        int i2 = iArr[0];
        int i3 = iArr[1];
        checkXX = i2 / 2;
        checkYY = i3 / 2;
        UIHandler escortUI = GameWorld.getEscortUI();
        if (escortUI == null || (uIObject = escortUI.getUIObject()) == null) {
            return;
        }
        NewEscort newEscort = (NewEscort) uIObject.getEscort();
        if (newEscort.type == 1) {
            newEscortPointByID = newEscort.getNewEscortPointByID(newEscort.myPosID);
        } else {
            newEscortPointByID = newEscort.type == 2 ? newEscort.getNewEscortPointByID(newEscort.hunPosID) : null;
        }
        if (newEscortPointByID != null) {
            newEscortPointByID.getAbsPx(i2);
            newEscortPointByID.getAbsPy(i3);
        }
        if (i == -6) {
            KeyUIAction.gotoEscortMenu(newEscort);
            return;
        }
        if (i != 50 && i != 56) {
            switch (i) {
                case 53:
                    doNewEscortMove(newEscort, newEscort.keypoint);
                    break;
            }
            return;
        }
        newEscort.keypoint = doSelectPoint(newEscortPointByID, newEscort, i);
    }

    public static NewEscortPoint doSelectPoint(NewEscortPoint newEscortPoint, NewEscort newEscort, int i) {
        if (i != 50 && i != 52 && i != 54 && i != 56) {
            return null;
        }
        int i2 = selectx + 1;
        selectx = i2;
        if (i2 > newEscortPoint.connectID.length - 1 || selectx < 0) {
            selectx = 0;
        }
        NewEscortPoint newEscortPointByID = newEscort.getNewEscortPointByID(newEscortPoint.connectID[selectx]);
        if (newEscortPointByID == null) {
            return null;
        }
        newEscort.keypoint = newEscortPointByID;
        newEscort.setSelectPos(newEscortPointByID);
        return newEscortPointByID;
    }

    public void setSelectPos(NewEscortPoint newEscortPoint) {
        if (newEscortPoint == null) {
            return;
        }
        for (int i = 0; i < this.pointList.length; i++) {
            if (newEscortPoint.id == this.pointList[i].id) {
                this.selectPos = i;
            }
        }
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
        if (xFromPointer == -1 || yFromPointer == -1 || this.dragDistance >= 30) {
            return;
        }
        checkPointSelect(xFromPointer - this.offsetX, yFromPointer - this.offsetY);
    }

    private boolean checkPointSelect(int i, int i2) {
        int[][] iArr = this.drawXY;
        int[] iArr2 = iArr[2];
        int i3 = 0;
        int i4 = iArr2[0];
        int i5 = iArr2[1];
        int[] iArr3 = iArr[1];
        int i6 = iArr3[0];
        int i7 = iArr3[1];
        while (true) {
            NewEscortPoint[] newEscortPointArr = this.pointList;
            if (i3 >= newEscortPointArr.length) {
                break;
            }
            NewEscortPoint newEscortPoint = newEscortPointArr[i3];
            if (newEscortPoint != null && Tool.rectIn(newEscortPoint.getAbsPx(i4) - (i6 / 2), newEscortPoint.getAbsPy(i5) - (i7 / 2), i6, i7, i, i2)) {
                doEventNewEscort(UIHandler.EVENT_ESCORT_LIB, this, newEscortPoint);
                break;
            }
            i3++;
        }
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

    public static boolean isCanMove(NewEscort newEscort, NewEscortPoint newEscortPoint) {
        if (GameWorld.myPlayer.isMember()) {
            UIHandler.alertMessage(GameText.STR_ESCORT_MOVE_IS_MEMBER);
            return false;
        }
        if (newEscort.getEscortRobModel() != null) {
            if (!newEscort.isRobMove()) {
                UIHandler.alertMessage(GameText.STR_ESCORT_ROB_MOVE);
                return false;
            }
        } else if (!newEscort.isMoveTime()) {
            UIHandler.alertMessage(GameText.STR_ESCORT_MOVE_COOL);
            return false;
        }
        if (!newEscort.isStatus(1)) {
            return true;
        }
        UIHandler.alertMessage(GameText.STR_ESCORT_STATUS_MOVE);
        return false;
    }

    public static boolean doNewEscortMove(NewEscort newEscort, NewEscortPoint newEscortPoint) {
        Message receiveMsg;
        if (newEscort == null || newEscortPoint == null || !isCanMove(newEscort, newEscortPoint) || !MsgHandler.waitForRequest(MsgHandler.createEscortMoveMsg(newEscortPoint.id, -1)) || MsgHandler.getReceiveMsg() == null || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        int i = receiveMsg.getByte();
        if (i <= 0) {
            Escort.clearRefreshTime(newEscort);
        } else {
            String string = receiveMsg.getString();
            int[] iArr = new int[i];
            String[] strArr = new String[i];
            for (int i2 = 0; i2 < i; i2++) {
                iArr[i2] = receiveMsg.getShort();
                strArr[i2] = receiveMsg.getString();
            }
            newEscort.refreshTime(receiveMsg.getInt(), receiveMsg.getInt());
            Vector vector = new Vector();
            for (int i3 = 0; i3 < i; i3++) {
                vector.addElement(new Integer(iArr[i3]));
            }
            UIHandler uIHandlerCreateAreaMessageWin = UIHandler.createAreaMessageWin(string, strArr, vector, UIAction.getUIActionInstance(), (byte) 10, null);
            if (uIHandlerCreateAreaMessageWin != null) {
                uIHandlerCreateAreaMessageWin.setStatusFlag(false, 16);
            }
        }
        if (receiveMsg.getByte() == 1) {
            newEscort.myPosID = receiveMsg.getByte();
        }
        return true;
    }

    public static void processEscrotRefreshPosMsg(Message message, NewEscort newEscort) {
        byte b = message.getByte();
        int i = message.getInt();
        int i2 = message.getInt();
        short s = message.getShort();
        if (message.getBoolean()) {
            byte b2 = message.getByte();
            byte b3 = message.getByte();
            byte b4 = message.getByte();
            if (newEscort != null) {
                newEscort.favourerStatus = b4;
                newEscort.setRobMove(b2);
                newEscort.hunPosID = b3;
            }
        }
        if (newEscort == null) {
            return;
        }
        newEscort.myPosID = b;
        if (newEscort.escortModel != null) {
            newEscort.doMove();
        }
        NewEscortPoint newEscortPointByID = newEscort.getNewEscortPointByID(newEscort.myPosID);
        if (newEscortPointByID != null) {
            newEscortPointByID.isPass = true;
        }
        newEscort.round = s;
        newEscort.refreshTime(i, i2);
        ListPlayer listPlayer = newEscort.robEscortModel;
        if (listPlayer != null) {
            listPlayer.setPos(newEscort.getHunPosXY(true), newEscort.getHunPosXY(false));
        }
        UIHandler.updateDataToNewEscortUI(false);
    }

    public void doMove() {
        int iAbs;
        int i;
        this.moveCount = 0;
        int px = this.escortModel.getPx() - getMyPosXY(true);
        int py = this.escortModel.getPy() - getMyPosXY(false);
        if (Math.abs(px) >= Math.abs(py)) {
            iAbs = Math.abs(px);
        } else {
            iAbs = Math.abs(py);
        }
        int i2 = -1;
        if (px > 0) {
            i = -1;
        } else {
            i = (px != 0 && px < 0) ? 1 : 0;
        }
        if (py <= 0) {
            i2 = (py != 0 && py < 0) ? 1 : 0;
        }
        if ((i != 0 || i2 != 0) && iAbs > 0) {
            this.moveMaxCount = iAbs;
            this.moveTime = (int) ((this.nextMoveTime - System.currentTimeMillis()) / ((long) iAbs));
            this.moveStartTime = System.currentTimeMillis();
            this.moveDirX = i;
            this.moveDirY = i2;
            return;
        }
        this.escortModel.setPos(getMyPosXY(true), getMyPosXY(false));
    }

    public static Object[] doEscortRobListMsg(int i, int i2) {
        Message receiveMsg;
        if (!MsgHandler.waitForRequest(MsgHandler.createNewEscortRobList(i, i2)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        short s = receiveMsg.getShort();
        byte b = receiveMsg.getByte();
        Vector vector = new Vector();
        for (int i3 = 0; i3 < b; i3++) {
            NewEscort newEscort = new NewEscort();
            newEscort.setId(receiveMsg.getInt());
            newEscort.setMoney1(receiveMsg.getInt());
            newEscort.setMoney2(receiveMsg.getInt());
            newEscort.setMoney3(receiveMsg.getInt());
            byte b2 = receiveMsg.getByte();
            Vector vector2 = new Vector();
            for (int i4 = 0; i4 < b2; i4++) {
                Model model = new Model((byte) 3);
                model.setName(receiveMsg.getString());
                model.setLevel(receiveMsg.getByte());
                model.setJob(receiveMsg.getByte());
                model.setType(receiveMsg.getByte());
                vector2.addElement(model);
                if (i4 == 0) {
                    newEscort.setSimpleDesc(Utilities.manageString(GameText.STR_ESCORT_SIMPLE_DESC, new String[]{((int) b2) + "", model.getName()}));
                }
            }
            newEscort.setTeamDesc(Escort.getModelListDesc(vector2));
            vector.addElement(newEscort);
        }
        return new Object[]{vector, new Integer(s)};
    }

    public static void doEventEscortRobList(int i, Escort escort) {
        if (i == 11202) {
            if (escort != null) {
                UIHandler.alertMessage(GameText.STR_ESCORT_MISSION_TEAM, escort.getTeamDesc(), 6, true);
            }
        } else if (i == 11204 && Escort.doEscortRobMsg(escort)) {
            UIHandler.closeAllUI();
        }
    }

    public static void doEventNewEscort(int i, NewEscort newEscort, NewEscortPoint newEscortPoint) {
        if (i == 9002) {
            doNewEscortMove(newEscort, newEscortPoint);
            return;
        }
        if (i == 9003) {
            Escort.doEscortPostQuitMsg();
            return;
        }
        if (i != 9005) {
            if (i != 11208 && i != 11209) {
                switch (i) {
                }
                return;
            }
            UIAction.doMenuButton(i);
            return;
        }
        Escort.doEscortListPlayer(newEscort);
    }
}
