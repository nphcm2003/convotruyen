package com.hz.core;

import com.hz.actor.ListPlayer;
import com.hz.actor.Model;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.gui.GLinePanel;
import com.hz.gui.GWidget;
import com.hz.gui.GWindow;
import com.hz.image.ImageSet;
import com.hz.main.GameCanvas;
import com.hz.main.GameText;
import com.hz.main.GameView;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.WorldPanel;
import com.hz.net.Message;
import com.hz.sprite.GameSprite;
import com.hz.string.PowerString;
import com.hz.ui.UIAction;
import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;
import java.lang.reflect.Array;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class Escort {
    public static final byte ESCORT_STATE_FAVOURER_BATTLE = 1;
    public static final byte ESCORT_STATE_FAVOURER_NORMAL = 0;
    public static final byte ESCORT_STATE_FAVOURER_OFFLINE = 2;
    public static final byte ESCORT_STATE_FIGHT_HUN = 3;
    public static final byte ESCORT_STATE_FIGHT_MON = 2;
    public static final byte ESCORT_STATE_FINISH_CANCEL = 7;
    public static final byte ESCORT_STATE_FINISH_FAVOURER = 5;
    public static final byte ESCORT_STATE_FINISH_HUN = 6;
    public static final byte ESCORT_STATE_FINISH_OVER = 8;
    public static final byte ESCORT_STATE_FINISH_SYSTEM = 4;
    public static final byte ESCORT_STATE_READY = 0;
    public static final byte ESCORT_STATE_START = 1;
    public static final byte ESCORT_TURN_FAVOURER = 1;
    public static final byte ESCORT_TURN_HUN = 2;
    public static final int IMAGE_BACKGROUND = 10;
    public static final int IMAGE_BAD_BUF = 5;
    public static final int IMAGE_BATTLE = 1;
    public static final int IMAGE_DEFAULT = 0;
    public static final int IMAGE_END = 8;
    public static final int IMAGE_EVENT = 6;
    public static final int IMAGE_GOOD_BUF = 3;
    public static final int IMAGE_ITEM = 2;
    public static final int IMAGE_MONSTER = 4;
    public static final int IMAGE_NO_PASS = 9;
    public static final short IMAGE_SET_ID = 535;
    public static final int IMAGE_START = 7;
    public static final byte NEWESCORT = 1;
    public static final byte OLDESCORT = 0;
    public static final int POST_UPDATE_TIME = 5000;
    public static final int STATUS_MOVE = 1;
    public static final int STATUS_ROB_MOVE = 2;
    public static final int STATUS_UPDATE_POS = 8;
    public static final int STATUS_VIEW = 4;
    public static byte escortType = -1;
    public String battleMsg;
    public int[] currEscortTimeTXT;
    public ListPlayer escortModel;
    private String[] eventButton;
    private String eventContent;
    private int[] eventID;
    private byte[][] eventList;
    public byte favourerStatus;
    public int id;
    public ImageSet imgSet;
    public int money1;
    public int money2;
    public int money3;
    public int moveCount;
    public int moveDirX;
    public int moveDirY;
    private boolean[][] moveList;
    public int moveMaxCount;
    public long moveStartTime;
    public int moveTime;
    public long nextMoveTime;
    public long nextOverTime;
    public long nextUpdateTime;
    public ListPlayer robEscortModel;
    public int round;
    public String simpleDesc;
    public int status;
    public String teamDesc;
    public int timeX;
    public int timeY;
    public byte type = 1;

    public void setStatus(boolean z, int i) {
        this.status = Tool.setBit(z, i, this.status);
    }

    public boolean isStatus(int i) {
        return Tool.isBit(i, this.status);
    }

    public void setRobMove(int i) {
        if (i == 2) {
            setStatus(true, 2);
            setStatus(false, 1);
        } else {
            setStatus(false, 2);
        }
    }

    public boolean isRobMove() {
        return isStatus(2);
    }

    public void setTimeXY(int i, int i2) {
        this.timeX = i;
        this.timeY = i2;
    }

    public static String getModelListDesc(Vector vector) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < vector.size(); i++) {
            Model model = (Model) vector.elementAt(i);
            if (model != null) {
                stringBuffer.append(model.getName());
                if (i == 0) {
                    stringBuffer.append("(Đội trưởng )");
                } else if (model.getType() == 3) {
                    stringBuffer.append("(Đội viên)");
                } else if (model.getType() == 5) {
                    stringBuffer.append("(" + GameText.getText(88) + ")");
                }
                stringBuffer.append("    ");
                stringBuffer.append(Utilities.manageString(GameText.getText(177), ((int) model.getLevel()) + ""));
                stringBuffer.append(Define.getJobString(model.getJob()));
                stringBuffer.append("\n");
            }
        }
        return stringBuffer.toString();
    }

    protected Escort() {
    }

    public void clearAutoMove() {
        this.moveMaxCount = 0;
        this.moveCount = 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a5  */
    public static Escort fromBytes(Message message, GameSprite gameSprite) {
        long j;
        long j2;
        long j3;
        byte b;
        byte b2;
        byte b3;
        GameSprite gameSpriteCreateSpriteByIcon;
        byte b4;
        byte b5;
        boolean z;
        try {
            byte b6 = message.getByte();
            byte b7 = message.getByte();
            int i = message.getInt();
            int i2 = message.getInt();
            boolean[][] moveList = getMoveList(b6, b7, message.getInt());
            int i3 = 0;
            boolean[][] zArr = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, 4, 4);
            for (int i4 = 0; i4 < zArr.length; i4++) {
                int i5 = 0;
                while (true) {
                    boolean[] zArr2 = zArr[i4];
                    if (i5 < zArr2.length) {
                        if (i4 < 0 || i4 > moveList.length - 1 || i5 < 0) {
                            z = false;
                        } else {
                            boolean[] zArr3 = moveList[i4];
                            if (i5 <= zArr3.length - 1) {
                                z = zArr3[i5];
                            } else {
                                z = false;
                            }
                        }
                        zArr2[i5] = z;
                        i5++;
                    }
                }
            }
            short s = message.getShort();
            byte b8 = message.getByte();
            byte b9 = message.getByte();
            byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, b6, b7);
            for (int i6 = 0; i6 < b6; i6++) {
                for (int i7 = 0; i7 < b7; i7++) {
                    bArr[i6][i7] = message.getByte();
                }
            }
            byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 4, 4);
            int i8 = 0;
            while (i8 < bArr2.length) {
                int i9 = i3;
                while (true) {
                    byte[] bArr3 = bArr2[i8];
                    if (i9 < bArr3.length) {
                        if (i8 < 0 || i8 > bArr.length - 1 || i9 < 0) {
                            b5 = -1;
                        } else {
                            byte[] bArr4 = bArr[i8];
                            if (i9 <= bArr4.length - 1) {
                                b5 = bArr4[i9];
                            } else {
                                b5 = -1;
                            }
                        }
                        bArr3[i9] = b5;
                        i9++;
                    }
                }
                i8++;
                i3 = 0;
            }
            byte b10 = message.getByte();
            if (b10 == 2) {
                long j4 = message.getLong();
                long j5 = message.getLong();
                long j6 = message.getLong();
                b = message.getByte();
                j3 = j6;
                j = j4;
                b3 = message.getByte();
                b2 = message.getByte();
                j2 = j5;
            } else {
                GameWorld.myPlayer.clearFightPower();
                byte b11 = message.getByte();
                for (int i10 = 0; i10 < b11; i10++) {
                    GameWorld.myPlayer.addFightPower(message.getShort(), message.getShort());
                }
                GameWorld.myPlayer.checkHPMP();
                j = 0;
                j2 = 0;
                j3 = 0;
                b = 0;
                b2 = 0;
                b3 = 0;
            }
            Escort escort = new Escort();
            escort.type = b10;
            escort.round = s;
            if (b10 == 2) {
                escort.setRobMove(b);
                ListPlayer listPlayer = new ListPlayer();
                escort.robEscortModel = listPlayer;
                listPlayer.setDir((byte) 1);
                escort.robEscortModel.setPlayerSprite(GameSprite.cloneSprite(gameSprite));
                escort.robEscortModel.setAnimationByDir(false);
                escort.robEscortModel.setGridXY(b2, b3);
                gameSpriteCreateSpriteByIcon = GameSprite.createSpriteByIcon(j, j2, j3, false);
                b4 = b2;
            } else {
                gameSpriteCreateSpriteByIcon = gameSprite;
                b2 = b8;
                b4 = b9;
            }
            ListPlayer listPlayer2 = new ListPlayer();
            escort.escortModel = listPlayer2;
            listPlayer2.setDir((byte) 0);
            escort.escortModel.setGridXY(b9, b8);
            escort.escortModel.setPlayerSprite(GameSprite.cloneSprite(gameSpriteCreateSpriteByIcon));
            escort.escortModel.setAnimationByDir(false);
            escort.moveList = zArr;
            zArr[b2][b4] = true;
            escort.eventList = bArr2;
            bArr2[0][0] = 7;
            bArr2[b6 - 1][b7 - 1] = 8;
            escort.imgSet = ImageSet.createImageSet(Utilities.PATH_COMMON, IMAGE_SET_ID);
            escort.nextMoveTime = System.currentTimeMillis() + ((long) i);
            escort.nextOverTime = System.currentTimeMillis() + ((long) i2);
            escort.nextUpdateTime = System.currentTimeMillis() + 5000;
            return escort;
        } catch (Exception unused) {
            return null;
        }
    }

    public boolean isMove(int i) {
        return isMove(getRowByIndex(i), getColByIndex(i));
    }

    private boolean isMove(int i, int i2) {
        if (i >= 0) {
            boolean[][] zArr = this.moveList;
            if (i < zArr.length && i2 >= 0) {
                boolean[] zArr2 = zArr[i];
                if (i2 < zArr2.length) {
                    return zArr2[i2];
                }
            }
        }
        return false;
    }

    private void setMove(int i, int i2) {
        if (i >= 0) {
            boolean[][] zArr = this.moveList;
            if (i < zArr.length && i2 >= 0) {
                boolean[] zArr2 = zArr[i];
                if (i2 >= zArr2.length) {
                    return;
                }
                zArr2[i2] = true;
            }
        }
    }

    public void setAbsByGWidget(int i, int i2, int i3, int i4, ListPlayer listPlayer) {
        if (listPlayer != null) {
            listPlayer.setPos(i + (i3 / 2), i2 + i4);
        }
    }

    public boolean isMoveTime() {
        return Utilities.getPlanTime(this.nextMoveTime) <= 0;
    }

    public boolean isOverTimeMove() {
        return Utilities.getPlanTime(this.nextOverTime) <= 0;
    }

    public void refreshTime(int i, int i2) {
        this.nextMoveTime = System.currentTimeMillis() + ((long) i);
        this.nextOverTime = System.currentTimeMillis() + ((long) i2);
    }

    public byte[][] getEventList() {
        return this.eventList;
    }

    public byte getEventImage(int i) {
        int rowByIndex = getRowByIndex(i);
        int colByIndex = getColByIndex(i);
        if (this.eventList[rowByIndex][colByIndex] < 0) {
            return (byte) 9;
        }
        byte event = getEvent(rowByIndex, colByIndex);
        if (isMove(rowByIndex, colByIndex) || event == 8) {
            return event;
        }
        return (byte) 0;
    }

    private byte getEvent(int i, int i2) {
        return this.eventList[i][i2];
    }

    public boolean isNearGird(int i) {
        return Math.abs(getNowRow() - getRowByIndex(i)) + Math.abs(getNowCol() - getColByIndex(i)) == 1;
    }

    public boolean isNowGird(int i) {
        return getNowRow() == getRowByIndex(i) && getNowCol() == getColByIndex(i);
    }

    public int getAllRow() {
        return this.moveList.length;
    }

    public int getAllCol() {
        return this.moveList[0].length;
    }

    private int getRowByIndex(int i) {
        return i / getAllRow();
    }

    private int getColByIndex(int i) {
        return i % getAllCol();
    }

    public int getIndexNow(ListPlayer listPlayer) {
        if (listPlayer != null) {
            return (listPlayer.getGridY() * getAllCol()) + listPlayer.getGridX();
        }
        return -1;
    }

    public int getNowRow() {
        ListPlayer listPlayer;
        ListPlayer listPlayer2;
        byte b = this.type;
        if (b == 1 && (listPlayer2 = this.escortModel) != null) {
            return listPlayer2.getGridY();
        }
        if (b != 2 || (listPlayer = this.robEscortModel) == null) {
            return 0;
        }
        return listPlayer.getGridY();
    }

    public int getNowCol() {
        ListPlayer listPlayer;
        ListPlayer listPlayer2;
        byte b = this.type;
        if (b == 1 && (listPlayer2 = this.escortModel) != null) {
            return listPlayer2.getGridX();
        }
        if (b != 2 || (listPlayer = this.robEscortModel) == null) {
            return 0;
        }
        return listPlayer.getGridX();
    }

    public void setNowGird(int i, int i2, boolean z, GWindow gWindow) {
        ListPlayer escortRobModel;
        int iAbs;
        int i3 = 1;
        if (z) {
            escortRobModel = getEscortModel();
        } else {
            escortRobModel = getEscortRobModel();
        }
        ListPlayer listPlayer = escortRobModel;
        if (listPlayer == null) {
            return;
        }
        byte gridX = listPlayer.getGridX();
        byte gridY = listPlayer.getGridY();
        listPlayer.setGridXY(i2, i);
        int indexNow = getIndexNow(listPlayer);
        if (indexNow < 0 || indexNow >= gWindow.getChildNum()) {
            return;
        }
        GWidget javaChild = gWindow.getJavaChild(indexNow);
        int absX = javaChild.getAbsX();
        int absY = javaChild.getAbsY();
        int w = javaChild.getW();
        int h = javaChild.getH();
        if (!z) {
            setAbsByGWidget(absX, absY, w, h, listPlayer);
            return;
        }
        if (listPlayer.getGridX() == gridX && listPlayer.getGridY() == gridY) {
            return;
        }
        int i4 = (w / 2) + absX;
        int i5 = absY + h;
        int i6 = -1;
        if (i4 == listPlayer.getPx() && i5 < listPlayer.getPy()) {
            iAbs = Math.abs(listPlayer.getPy() - i5);
        } else {
            if (i4 == listPlayer.getPx() && i5 > listPlayer.getPy()) {
                iAbs = Math.abs(i5 - listPlayer.getPy());
                i6 = 1;
            } else {
                if (i4 < listPlayer.getPx() && i5 == listPlayer.getPy()) {
                    iAbs = Math.abs(listPlayer.getPx() - i4);
                    i3 = -1;
                } else if (i4 <= listPlayer.getPx() || i5 != listPlayer.getPy()) {
                    iAbs = 0;
                    i6 = 0;
                    i3 = 0;
                } else {
                    iAbs = Math.abs(i4 - listPlayer.getPx());
                }
                i6 = 0;
            }
            if ((i3 == 0 || i6 != 0) && iAbs < w + h) {
                this.moveCount = 0;
                this.moveMaxCount = iAbs;
                this.moveTime = (int) ((this.nextMoveTime - System.currentTimeMillis()) / ((long) iAbs));
                this.moveStartTime = System.currentTimeMillis();
                this.moveDirX = i3;
                this.moveDirY = i6;
                return;
            }
            setAbsByGWidget(absX, absY, w, h, listPlayer);
        }
        i3 = 0;
        if (i3 == 0) {
            this.moveCount = 0;
            this.moveMaxCount = iAbs;
            this.moveTime = (int) ((this.nextMoveTime - System.currentTimeMillis()) / ((long) iAbs));
            this.moveStartTime = System.currentTimeMillis();
            this.moveDirX = i3;
            this.moveDirY = i6;
            return;
        }
        this.moveCount = 0;
        this.moveMaxCount = iAbs;
        this.moveTime = (int) ((this.nextMoveTime - System.currentTimeMillis()) / ((long) iAbs));
        this.moveStartTime = System.currentTimeMillis();
        this.moveDirX = i3;
        this.moveDirY = i6;
        return;
        setAbsByGWidget(absX, absY, w, h, listPlayer);
    }

    public void updateGirdPos() {
        ListPlayer escortModel = getEscortModel();
        if (escortModel == null) {
            return;
        }
        escortModel.setAnimationByDir(false);
        clearAutoMove();
        int indexNow = getIndexNow(escortModel);
        GWindow gWindowByEventType = GameWorld.gameMap.getEscortUI().getGWindowByEventType(UIHandler.EVENT_ESCORT_LIST_WINDOW);
        if (indexNow < 0 || indexNow >= gWindowByEventType.getChildNum()) {
            return;
        }
        GWidget javaChild = gWindowByEventType.getJavaChild(indexNow);
        setAbsByGWidget(javaChild.getAbsX(), javaChild.getAbsY(), javaChild.getW(), javaChild.getH(), escortModel);
    }

    public ImageSet getImageSet() {
        return this.imgSet;
    }

    public String getHunInfo() {
        byte b = this.favourerStatus;
        if (b == 0) {
            return GameText.STR_ESCORT_STATE_FAVOURER_NORMAL;
        }
        if (b == 1) {
            return GameText.STR_ESCORT_STATE_FAVOURER_BATTLE;
        }
        if (b == 2) {
            return GameText.STR_ESCORT_STATE_FAVOURER_OFFLINE;
        }
        return "";
    }

    public void paint(Graphics graphics) {
        ListPlayer listPlayer = this.escortModel;
        if (listPlayer != null && listPlayer.getPlayerSprite() != null) {
            this.escortModel.getPlayerSprite().draw(graphics, this.escortModel.getPx(), this.escortModel.getPy());
        }
        ListPlayer listPlayer2 = this.robEscortModel;
        if (listPlayer2 != null && listPlayer2.getPlayerSprite() != null) {
            this.robEscortModel.getPlayerSprite().draw(graphics, this.robEscortModel.getPx(), this.robEscortModel.getPy());
        }
        int i = this.timeX;
        int i2 = this.timeY;
        graphics.setColor(0);
        if (this.type == 2) {
            if (isRobMove()) {
                return;
            }
            GameView.drawSimpleBorderString(graphics, 0, 16777215, getHunInfo(), GameCanvas.SCREEN_HALF_WIDTH, GameCanvas.SCREEN_HALF_HEIGHT, 17);
        } else if (!isMoveTime()) {
            setEscortTimeTXT(new int[]{705, 50, 0, 20, 0, 0});
            Utilities.drawPlanTimeStype(graphics, this.nextMoveTime, i, i2, 20, false, GameView.IMG_SET_NUMBER_BATTLE_TIME2);
        } else if (!isOverTimeMove()) {
            setEscortTimeTXT(new int[]{705, 51, 0, 20, 0, 0});
            Utilities.drawPlanTimeStype(graphics, this.nextOverTime, i, i2, 20, false, GameView.IMG_SET_NUMBER_BATTLE_TIME2);
        } else {
            setEscortTimeTXT(new int[]{705, 52, 0, 20, 0, 0});
        }
    }

    public void setEscortTimeTXT(int[] iArr) {
        if (iArr == this.currEscortTimeTXT) {
            return;
        }
        ((GLinePanel) GameWorld.gameMap.getEscortUI().getGWidgetByEventType(UIDefine.EVENT_ESCORT_TIME_TXT)).setFragmentTable(iArr);
        this.currEscortTimeTXT = iArr;
    }

    public void logic() {
        if (!Tool.isNullText(this.battleMsg)) {
            UIHandler.alertMessage(GameText.getText(32), this.battleMsg);
            this.battleMsg = null;
        }
        ListPlayer listPlayer = this.escortModel;
        if (listPlayer != null) {
            listPlayer.logic();
            int i = this.moveCount;
            if (i < this.moveMaxCount && this.moveStartTime + ((long) (i * this.moveTime)) < System.currentTimeMillis()) {
                this.moveCount++;
                byte dirByMovePixels = WorldPanel.getDirByMovePixels(this.moveDirX, this.moveDirY, false);
                if (this.escortModel.getDir() != dirByMovePixels) {
                    this.escortModel.setDir(dirByMovePixels);
                }
                this.escortModel.setAnimationByDir(true);
                this.escortModel.move(this.moveDirX, this.moveDirY);
                if (this.moveCount == this.moveMaxCount) {
                    this.escortModel.setAnimationByDir(false);
                    updateGirdPos();
                }
            }
            if (isMoveTime() && !isOverTimeMove()) {
                if (!isStatus(8)) {
                    setStatus(true, 8);
                    updateGirdPos();
                }
            } else {
                setStatus(false, 8);
            }
        }
        ListPlayer listPlayer2 = this.robEscortModel;
        if (listPlayer2 != null) {
            listPlayer2.logic();
        }
        if ((MsgHandler.httpConn == null || !MsgHandler.httpConn.isBusy()) && System.currentTimeMillis() >= this.nextUpdateTime) {
            MsgHandler.sendRequest(MsgHandler.createEscortRefreshMsg(this.round));
            this.nextUpdateTime = System.currentTimeMillis() + 5000;
        }
    }

    private static boolean[][] getMoveList(int i, int i2, int i3) {
        boolean[][] zArr = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, i, i2);
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            int i6 = 0;
            while (i6 < i2) {
                int i7 = i4 + 1;
                zArr[i5][i6] = ((1 << i4) & i3) != 0;
                i6++;
                i4 = i7;
            }
        }
        return zArr;
    }

    public void setId(int i) {
        this.id = i;
    }

    public int getId() {
        return this.id;
    }

    public void setSimpleDesc(String str) {
        this.simpleDesc = str;
    }

    public String getSimpleDesc() {
        return this.simpleDesc;
    }

    public String getTeamDesc() {
        return this.teamDesc;
    }

    public void setTeamDesc(String str) {
        this.teamDesc = str;
    }

    public void setMoney1(int i) {
        this.money1 = i;
    }

    public int getMoney1() {
        return this.money1;
    }

    public void setMoney2(int i) {
        this.money2 = i;
    }

    public int getMoney2() {
        return this.money2;
    }

    public void setMoney3(int i) {
        this.money3 = i;
    }

    public int getMoney3() {
        return this.money3;
    }

    public void setBattleMsg(String str) {
        this.battleMsg = str;
    }

    public String getBattleMsg() {
        return this.battleMsg;
    }

    public ListPlayer getEscortModel() {
        return this.escortModel;
    }

    public ListPlayer getEscortRobModel() {
        return this.robEscortModel;
    }

    public static boolean isCanMove(Escort escort, int i) {
        if (GameWorld.myPlayer.isMember()) {
            UIHandler.alertMessage(GameText.STR_ESCORT_MOVE_IS_MEMBER);
            return false;
        }
        if (escort.getEscortRobModel() != null) {
            if (!escort.isRobMove()) {
                UIHandler.alertMessage(GameText.STR_ESCORT_ROB_MOVE);
                return false;
            }
        } else {
            if (!escort.isMoveTime()) {
                UIHandler.alertMessage(GameText.STR_ESCORT_MOVE_COOL);
                return false;
            }
            if (escort.isOverTimeMove()) {
                UIHandler.alertMessage(GameText.STR_ESCORT_MOVE_TIME_OUT);
                return false;
            }
        }
        if (escort.isStatus(1)) {
            UIHandler.alertMessage(GameText.STR_ESCORT_STATUS_MOVE);
            return false;
        }
        if (escort.isNowGird(i)) {
            UIHandler.alertMessage(GameText.STR_ESCORT_NOW_GRIRD);
            return false;
        }
        if (escort.isNearGird(i)) {
            return true;
        }
        UIHandler.alertMessage(GameText.STR_ESCORT_NEAR_GRIRD);
        return false;
    }

    public static boolean doEscortMove(Escort escort, int i) {
        Message receiveMsg;
        if (escort == null || !isCanMove(escort, i)) {
            return false;
        }
        int rowByIndex = escort.getRowByIndex(i);
        int colByIndex = escort.getColByIndex(i);
        escort.setStatus(true, 1);
        if (!MsgHandler.waitForRequest(MsgHandler.createEscortMoveMsg(rowByIndex, colByIndex)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        int i2 = receiveMsg.getByte();
        if (i2 <= 0) {
            clearRefreshTime(escort);
        } else {
            escort.eventContent = receiveMsg.getString();
            escort.eventID = new int[i2];
            escort.eventButton = new String[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                escort.eventID[i3] = receiveMsg.getShort();
                escort.eventButton[i3] = receiveMsg.getString();
            }
            escort.refreshTime(receiveMsg.getInt(), receiveMsg.getInt());
            Vector vector = new Vector();
            int i4 = 0;
            while (true) {
                int[] iArr = escort.eventID;
                if (i4 >= iArr.length) {
                    break;
                }
                vector.addElement(new Integer(iArr[i4]));
                i4++;
            }
            UIHandler uIHandlerCreateAreaMessageWin = UIHandler.createAreaMessageWin(escort.eventContent, escort.eventButton, vector, UIAction.getUIActionInstance(), (byte) 10, null);
            if (uIHandlerCreateAreaMessageWin != null) {
                uIHandlerCreateAreaMessageWin.setStatusFlag(false, 16);
            }
        }
        return true;
    }

    public static boolean doEscortEventMsg(Escort escort, int i) {
        Message receiveMsg;
        if (!MsgHandler.waitForRequest(MsgHandler.createEscortEventMsg(i)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        short s = receiveMsg.getShort();
        if (s > 0) {
            GameWorld.toBattle(s);
            return true;
        }
        clearRefreshTime(escort);
        return true;
    }

    public static void clearRefreshTime(Escort escort) {
        if (escort == null) {
            return;
        }
        escort.nextUpdateTime = 0L;
    }

    public static void processEscortRefreshMsg(Message message, Escort escort) {
        byte b = message.getByte();
        if (b == -1) {
            UIHandler.errorMessage(message.getString());
            GameCanvas.clearEscort();
            MsgHandler.worldReflashType = MsgHandler.WORLD_REFLASH_ALL;
            return;
        }
        if (b == 2) {
            GameWorld.toBattle(message.getShort());
            return;
        }
        byte b2 = message.getByte();
        if (b2 > 0) {
            UIHandler.closeAllUI();
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < b2; i++) {
            MsgHandler.processEscortEventReword(message);
        }
        if (!Tool.isNullText(stringBuffer.toString())) {
            UIHandler.alertMessage(GameText.getText(32), stringBuffer.toString());
        }
        UIHandler.updateWorldPlayerInfoUI();
        if (b == 1) {
            UIHandler.closeAllUI();
            processEscostEndMsg(message, escort);
        } else if (b == 0) {
            byte b3 = message.getByte();
            escortType = b3;
            if (b3 == 1) {
                NewEscort.processEscrotRefreshPosMsg(message, (NewEscort) escort);
            } else if (b3 == 0) {
                processEscrotRefreshPosMsg(message, escort);
            }
        }
    }

    public static void processEscrotRefreshPosMsg(Message message, Escort escort) {
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        byte b6 = message.getByte();
        byte b7 = message.getByte();
        int i = message.getInt();
        int i2 = message.getInt();
        short s = message.getShort();
        if (message.getBoolean()) {
            b4 = message.getByte();
            b = message.getByte();
            b2 = message.getByte();
            escort.favourerStatus = message.getByte();
            b3 = b;
            b5 = b2;
        } else {
            b = b6;
            b2 = b7;
            b3 = 0;
            b4 = 0;
            b5 = 0;
        }
        if (escort == null) {
            return;
        }
        if (b != escort.getNowRow() || b2 != escort.getNowCol()) {
            UIHandler.closeAllUI();
            escort.setStatus(false, 1);
        }
        escort.setMove(b6, b7);
        escort.round = s;
        escort.refreshTime(i, i2);
        GWindow gWindowByEventType = GameWorld.gameMap.getEscortUI().getGWindowByEventType(UIHandler.EVENT_ESCORT_LIST_WINDOW);
        escort.setNowGird(b6, b7, true, gWindowByEventType);
        if (escort.getEscortRobModel() != null) {
            escort.setNowGird(b3, b5, false, gWindowByEventType);
            escort.setRobMove(b4);
        }
        UIHandler.updateDataToEscortUI(false);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0034  */
    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Code duplicated, block: B:17:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x006b  */
    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0071  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0083  */
    /* JADX WARN: Instruction removed from duplicated block: B:17:0x0043, please report this as an issue */
    public static void processEscostEndMsg(Message message, Escort escort) {
        byte b;
        String string;
        byte b2;
        String str;
        String strConcat;
        if (message == null) {
            return;
        }
        boolean z = message.getBoolean();
        if (z) {
            MsgHandler.processMissionReward(GameWorld.myPlayer, -1, message);
            b = 0;
        } else {
            b = message.getByte();
            if (escort.type == 1) {
                string = message.getString();
            }
            b2 = message.getByte();
            GameCanvas.clearEscort();
            MsgHandler.processDataBlockFlagMsg(message);
            UIHandler.updateWorldIconPoint();
            if (escort.type == 2) {
                str = GameText.STR_ESCORT_ROB_SUCCESS;
            } else {
                str = GameText.STR_ESCORT_MISSION_SUCCESS;
            }
            strConcat = str.concat(GameText.STR_ESCORT_MISSION_SUCCESS_INFO);
            if (escort.type == 1) {
                StringBuilder sb = new StringBuilder();
                sb.append(strConcat);
                sb.append(Utilities.manageString(GameText.STR_ESCORT_TURN_FAVOURER, ((int) b2) + ""));
                strConcat = sb.toString();
            }
            if (escort.type == 2) {
                if (b == 4) {
                    string = "Nhiệm vụ thất bại!Người thực hiện đã chết trong nhiệm vụ!";
                } else if (b == 7) {
                    string = "Nhiệm vụ thất bại!Người thực hiện hủy nhiệm vụ!";
                } else {
                    string = GameText.STR_ESCORT_MISSION_FAIL;
                }
            } else if (Tool.isNullText(string)) {
                string = GameText.STR_ESCORT_MISSION_FAIL;
            }
            if (!z) {
                strConcat = string;
            }
            GameCanvas.setWorldShowMsg(GameText.STR_ESCORT_MISSION_END, strConcat);
        }
        string = "";
        b2 = message.getByte();
        GameCanvas.clearEscort();
        MsgHandler.processDataBlockFlagMsg(message);
        UIHandler.updateWorldIconPoint();
        if (escort.type == 2) {
            str = GameText.STR_ESCORT_ROB_SUCCESS;
        } else {
            str = GameText.STR_ESCORT_MISSION_SUCCESS;
        }
        strConcat = str.concat(GameText.STR_ESCORT_MISSION_SUCCESS_INFO);
        if (escort.type == 1) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strConcat);
            sb2.append(Utilities.manageString(GameText.STR_ESCORT_TURN_FAVOURER, ((int) b2) + ""));
            strConcat = sb2.toString();
        }
        if (escort.type == 2) {
            if (b == 4) {
                string = "Nhiệm vụ thất bại!Người thực hiện đã chết trong nhiệm vụ!";
            } else if (b == 7) {
                string = "Nhiệm vụ thất bại!Người thực hiện hủy nhiệm vụ!";
            } else {
                string = GameText.STR_ESCORT_MISSION_FAIL;
            }
        } else if (Tool.isNullText(string)) {
            string = GameText.STR_ESCORT_MISSION_FAIL;
        }
        if (!z) {
            strConcat = string;
        }
        GameCanvas.setWorldShowMsg(GameText.STR_ESCORT_MISSION_END, strConcat);
    }

    public static boolean doEscortPostQuitMsg() {
        Message receiveMsg;
        if (UIHandler.waitForTwiceSureUI(GameText.STR_ESCORT_MISSION_QUIT, GameText.STR_ESCORT_MISSION_QUIT_ASK, 3) == 20 || !MsgHandler.waitForRequest(MsgHandler.createEscortPostQuit()) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        GameCanvas.clearEscort();
        MsgHandler.processDataBlockFlagMsg(receiveMsg);
        UIHandler.updateWorldIconPoint();
        GameCanvas.setWorldShowMsg(GameText.STR_ESCORT_MISSION_QUIT, GameText.STR_ESCORT_MISSION_QUIT_SUCCESS);
        return true;
    }

    public static Object[] doEscortRobListMsg(int i, int i2) {
        Message receiveMsg;
        if (!MsgHandler.waitForRequest(MsgHandler.createEscortRobList(i, i2)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        short s = receiveMsg.getShort();
        byte b = receiveMsg.getByte();
        Vector vector = new Vector();
        for (int i3 = 0; i3 < b; i3++) {
            Escort escort = new Escort();
            escort.setId(receiveMsg.getInt());
            escort.setMoney1(receiveMsg.getInt());
            escort.setMoney2(receiveMsg.getInt());
            escort.setMoney3(receiveMsg.getInt());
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
                    escort.setSimpleDesc(Utilities.manageString(GameText.STR_ESCORT_SIMPLE_DESC, new String[]{((int) b2) + "", model.getName()}));
                }
            }
            escort.setTeamDesc(getModelListDesc(vector2));
            vector.addElement(escort);
        }
        return new Object[]{vector, new Integer(s)};
    }

    public static boolean doEscortRobMsg(Escort escort) {
        return (escort == null || UIHandler.waitForTwiceSureUI(GameText.STR_ESCORT_ATTACK_MISSION, Utilities.manageString(GameText.STR_ESCORT_ATTACK_MISSION_INFO, escort.getMoneyDesc()), 6) == 20 || !MsgHandler.waitForRequest(MsgHandler.createEscortRob(escort.getId()))) ? false : true;
    }

    public String getMoneyDesc() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.money1 > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(PowerString.makeColorString(GameText.STR_MONEY1 + this.money1, 16776960));
            sb.append(" ");
            stringBuffer.append(sb.toString());
        }
        if (this.money2 > 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(PowerString.makeColorString(GameText.STR_MONEY2 + this.money2, Utilities.COLOR_MONEY2));
            sb2.append(" ");
            stringBuffer.append(sb2.toString());
        }
        if (this.money3 > 0) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(PowerString.makeColorString(GameText.STR_MONEY3 + this.money3, Utilities.COLOR_MONEY3));
            sb3.append(" ");
            stringBuffer.append(sb3.toString());
        }
        stringBuffer.append("\n");
        return stringBuffer.toString();
    }

    public static boolean doEscortListPlayer(Escort escort) {
        Message receiveMsg;
        if (escort == null) {
            return false;
        }
        if (escort.type == 1) {
            UIHandler.alertMessage(GameText.STR_ESCORT_TURN_FAVOURER_INFO);
            return true;
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createEscortListPlayer()) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        int i = receiveMsg.getByte();
        Player[] playerArr = new Player[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Player playerFromBytesToEscortTeam = ListPlayer.fromBytesToEscortTeam(receiveMsg);
            playerArr[i3] = playerFromBytesToEscortTeam;
            if (playerFromBytesToEscortTeam.getType() == 3) {
                i2++;
            }
        }
        if (i2 > 1) {
            int id = playerArr[0].getId();
            for (int i4 = 0; i4 < i; i4++) {
                playerArr[i4].setLeaderID(id);
            }
        }
        if (i <= 0) {
            UIHandler.alertMessage(GameText.STR_ESCORT_PLAYER_LIST_NULL);
            return false;
        }
        UIHandler.createEscortTeamUI(playerArr, (byte) 0);
        return true;
    }

    public static void doEventEscort(int i, Escort escort, int i2) {
        if (i == 9002) {
            doEscortMove(escort, i2);
            return;
        }
        if (i == 9003) {
            doEscortPostQuitMsg();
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
        doEscortListPlayer(escort);
    }

    public static void doEventEscortRobList(int i, Escort escort) {
        if (i == 8902) {
            if (escort != null) {
                UIHandler.alertMessage(GameText.STR_ESCORT_MISSION_TEAM, escort.getTeamDesc(), 6, true);
            }
        } else if (i == 8904 && doEscortRobMsg(escort)) {
            UIHandler.closeAllUI();
        }
    }
}
