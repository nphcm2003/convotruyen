package com.hz.core;

import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.gui.GContainer;
import com.hz.gui.GGameIcon;
import com.hz.gui.GLabel;
import com.hz.gui.GWidget;
import com.hz.main.GameCanvas;
import com.hz.main.GameText;
import com.hz.main.GameText2;
import com.hz.main.GameView;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.SafeLock;
import com.hz.net.Message;
import com.hz.sprite.GameSprite;
import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.List;
import java.util.Random;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class LinkupGame {
    public static int linkupMode = -1;
    static boolean model = true;
    public GameSprite BoomSprite;
    public Point firstPoint;
    public String gamename;
    public boolean isInAsk;
    public UIHandler linkupGameUI;
    public Point secondPoint;
    public Long time;
    public Chess[][] arr = null;
    public List<Point> pointList = null;
    public int[][] drawXY = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 2, 2);
    public boolean isStartCountdown = false;
    public boolean isGameOver = true;
    public long time_start = -1;
    public long time_end = -1;
    public long time_used = -1;
    public double quickTime = -1.0d;

    public static void doLinkupGameBegin(short s, String str) {
        PlayerBag playerBag;
        Message receiveMsg;
        Player player = GameWorld.myPlayer;
        if (player == null || (playerBag = player.bag) == null || !SafeLock.doSafeLockVerify()) {
            return;
        }
        Message message = new Message(UIDefine.EVENT_NEWARENA_RANK_WINDOW_LIB_RANK);
        message.putShort(GameWorld.shopID);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            LinkupGame linkupGame = new LinkupGame();
            int iRand = Tool.rand(3);
            if (s == 23612) {
                linkupMode = 1;
            } else if (s == 23613) {
                linkupMode = 2;
            }
            boolean z = receiveMsg.getBoolean();
            model = z;
            if (z) {
                Param.refreshCountConstant = 10;
                Param.ImageIcon = Param.chessImage[iRand];
            } else {
                Param.refreshCountConstant = 3;
                Param.ImageIcon = Param.diffchessImage[iRand];
            }
            linkupGame.time = Long.valueOf(receiveMsg.getInt());
            linkupGame.quickTime = Double.parseDouble(receiveMsg.getString());
            if (receiveMsg.getBoolean()) {
                playerBag.removeBagItemByPos(receiveMsg.getShort(), receiveMsg.getShort());
            }
            int i = receiveMsg.getInt();
            int i2 = receiveMsg.getInt();
            int i3 = receiveMsg.getInt();
            player.money1 = i;
            player.money2 = i2;
            player.money3 = i3;
            linkupGame.linkupGameUI = linkupGame.createLinkupGameUI();
            GameCanvas.linkupGame = linkupGame;
            GameWorld.changeStage(74);
            UIHandler.updateDatatoLinkupGameUI(linkupGame.linkupGameUI, true);
        }
    }

    public void doLinkupGameFinish(boolean z) {
        Message receiveMsg;
        String str;
        Player player = GameWorld.myPlayer;
        if (player == null || player.bag == null) {
            return;
        }
        if (!z || UIHandler.waitForTwiceSureUI(GameText.getText(15), Utilities.manageString(GameText2.STR_GUESSGAME_EXIT_ASK, "Xem"), 3) == 10) {
            GameCanvas.linkupGame = null;
            if (SafeLock.doSafeLockVerify()) {
                Message message = new Message(UIDefine.EVENT_NEWARENA_RANK_MYRANK);
                message.putShort(GameWorld.shopID);
                boolean z2 = linkupMode == 1 ? true : z;
                boolean z3 = Param.ChessCount <= 0;
                message.putBoolean(z2);
                message.putBoolean(z3);
                message.putString(this.quickTime + "");
                if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
                    if (receiveMsg.getByte() < 0) {
                        UIHandler.alertMessage(GameText.getText(15), receiveMsg.getString(), 3, (byte) 109, true);
                        return;
                    }
                    if (receiveMsg.getBoolean()) {
                        str = "" + MsgHandler.processAddItemMsg(receiveMsg, 2) + "\n";
                    } else {
                        str = "";
                    }
                    int i = receiveMsg.getInt();
                    int i2 = receiveMsg.getInt();
                    int i3 = receiveMsg.getInt();
                    int i4 = i - player.money1;
                    int i5 = i2 - player.money2;
                    int i6 = i3 - player.money3;
                    if (i4 > 0) {
                        str = str + GameText.STR_MONEY1 + i4 + " ";
                    }
                    if (i5 > 0) {
                        str = str + GameText.STR_MONEY2 + i5 + " ";
                    }
                    if (i6 > 0) {
                        str = str + GameText.STR_MONEY3 + i6 + " ";
                    }
                    player.money1 = i;
                    player.money2 = i2;
                    player.money3 = i3;
                    Tool.debug("LinkupGame.doLinkupGameFinish().strinfo=" + str);
                    if (!str.equals("")) {
                        UIHandler.alertMessage(GameText.getText(15), Utilities.manageString(GameText2.STR_COST_REWARD_GET, str), 3, (byte) 109, true);
                    }
                    if (z) {
                        doLinkupGameExit(false);
                    }
                }
            }
        }
    }

    public UIHandler createLinkupGameUI() {
        if (model) {
            initArr();
        } else {
            initArrDiff();
        }
        initData();
        UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(301);
        if (uIHandlerCreateUIFromXML == null) {
            return null;
        }
        UIObject.getUIObj(uIHandlerCreateUIFromXML).setLinkupGame(this);
        uIHandlerCreateUIFromXML.setDefaultListener();
        uIHandlerCreateUIFromXML.show();
        return uIHandlerCreateUIFromXML;
    }

    public void logic(int i) {
        handleMouse();
        handleKey(i);
        if (this.isGameOver || this.time.longValue() - System.currentTimeMillis() > 0) {
            return;
        }
        gameOver(true);
    }

    public void paint(Graphics graphics) {
        UIHandler uIHandler = this.linkupGameUI;
        if (uIHandler != null) {
            uIHandler.draw(graphics);
        }
        if (this.isStartCountdown && !this.isGameOver) {
            countdownStart(graphics);
        }
        List<Point> list = this.pointList;
        if (list != null) {
            drawLinkedLine(list, graphics);
        }
    }

    public boolean handleMouse() {
        GWidget gWidgetSearchPressGWidget;
        if (this.linkupGameUI == null) {
            return false;
        }
        int xFromPointer = GameCanvas.getXFromPointer(GameCanvas.pointReleasedFlag);
        int yFromPointer = GameCanvas.getYFromPointer(GameCanvas.pointReleasedFlag);
        if (xFromPointer == -1 || yFromPointer == -1) {
            return false;
        }
        GameView.setPointer(xFromPointer, yFromPointer, 1);
        GContainer frameContainer = this.linkupGameUI.getFrameContainer();
        if (frameContainer == null || (gWidgetSearchPressGWidget = frameContainer.searchPressGWidget(xFromPointer, yFromPointer)) == null) {
            return false;
        }
        this.linkupGameUI.setActionGWidget(gWidgetSearchPressGWidget);
        UIHandler.setWindowFoucsGWidget(gWidgetSearchPressGWidget);
        this.linkupGameUI.notifyLayerAction(0);
        return true;
    }

    public boolean handleKey(int i) {
        UIHandler uIHandler = this.linkupGameUI;
        if (uIHandler == null) {
            return false;
        }
        uIHandler.handleKey(i);
        return true;
    }

    public void initArr() {
        this.arr = (Chess[][]) Array.newInstance((Class<?>) Chess.class, Param.rows + 2, Param.cols + 2);
        Random random = new Random();
        for (int i = 1; i <= 14; i++) {
            int i2 = 0;
            while (i2 < 4) {
                int iNextInt = random.nextInt(8) + 1;
                int iNextInt2 = random.nextInt(7) + 1;
                Chess[] chessArr = this.arr[iNextInt];
                if (chessArr[iNextInt2] == null) {
                    chessArr[iNextInt2] = new Chess(i);
                    i2++;
                }
            }
        }
        int i3 = 0;
        while (true) {
            Chess[] chessArr2 = this.arr[0];
            if (i3 >= chessArr2.length) {
                break;
            }
            chessArr2[i3] = new Chess(0);
            Chess[][] chessArr3 = this.arr;
            chessArr3[chessArr3.length - 1][i3] = new Chess(0);
            i3++;
        }
        int i4 = 0;
        while (true) {
            Chess[][] chessArr4 = this.arr;
            if (i4 >= chessArr4.length) {
                return;
            }
            chessArr4[i4][0] = new Chess(0);
            Chess[][] chessArr5 = this.arr;
            chessArr5[i4][chessArr5[0].length - 1] = new Chess(0);
            i4++;
        }
    }

    public void initArrDiff() {
        this.arr = (Chess[][]) Array.newInstance((Class<?>) Chess.class, Param.rows + 2, Param.cols + 2);
        int[] iArrRandomArray = randomArray(1, 18, 10);
        int[] iArrArrContrast = arrContrast(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18}, iArrRandomArray);
        Random random = new Random();
        for (int i = 1; i <= 10; i++) {
            int i2 = 0;
            while (i2 < 4) {
                int iNextInt = random.nextInt(8) + 1;
                int iNextInt2 = random.nextInt(7) + 1;
                Chess[] chessArr = this.arr[iNextInt];
                if (chessArr[iNextInt2] == null) {
                    chessArr[iNextInt2] = new Chess(iArrRandomArray[i - 1]);
                    i2++;
                }
            }
        }
        for (int i3 = 1; i3 <= 8; i3++) {
            int i4 = 0;
            while (i4 < 2) {
                int iNextInt3 = random.nextInt(8) + 1;
                int iNextInt4 = random.nextInt(7) + 1;
                Chess[] chessArr2 = this.arr[iNextInt3];
                if (chessArr2[iNextInt4] == null) {
                    chessArr2[iNextInt4] = new Chess(iArrArrContrast[i3 - 1]);
                    i4++;
                }
            }
        }
        int i5 = 0;
        while (true) {
            Chess[] chessArr3 = this.arr[0];
            if (i5 >= chessArr3.length) {
                break;
            }
            chessArr3[i5] = new Chess(0);
            Chess[][] chessArr4 = this.arr;
            chessArr4[chessArr4.length - 1][i5] = new Chess(0);
            i5++;
        }
        int i6 = 0;
        while (true) {
            Chess[][] chessArr5 = this.arr;
            if (i6 >= chessArr5.length) {
                return;
            }
            chessArr5[i6][0] = new Chess(0);
            Chess[][] chessArr6 = this.arr;
            chessArr6[i6][chessArr6[0].length - 1] = new Chess(0);
            i6++;
        }
    }

    private void initData() {
        this.isGameOver = true;
        Param.ChessCount = Param.rows * Param.cols;
        this.time_start = -1L;
        this.time_end = -1L;
        this.time_used = -1L;
        Param.refreshcount = 0;
    }

    public void gameOver(boolean z) {
        this.isGameOver = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.time_end = jCurrentTimeMillis;
        long j = jCurrentTimeMillis - this.time_start;
        this.time_used = j;
        doShowResult(j, z);
    }

    public void doShowResult(long j, boolean z) {
        if (z) {
            UIHandler.alertMessage(GameText.getText(15), GameText2.STR_GAMEOVER, (byte) 110, true);
            return;
        }
        double d = j / 1000.0d;
        DecimalFormat decimalFormat = new DecimalFormat("#.00");
        UIHandler.alertMessage(GameText.getText(15), GameText2.STR_TIME_SPENT_THIS_TIME + decimalFormat.format(d), 3, (byte) 110, true);
        updataTime(d);
    }

    public static void doShowResultInfo() {
        if (GameCanvas.linkupGame != null) {
            int i = linkupMode;
            if (i == 1) {
                GameCanvas.linkupGame.doLinkupGameFinish(false);
            } else {
                if (i == 2) {
                    GameCanvas.linkupGame.doLinkupGameFinish(false);
                    GameCanvas.linkupGame = null;
                    doLinkupGameBegin(GameWorld.shopID, GameText2.STR_STR_LINKUPGAME_NAME2);
                    return;
                }
                UIHandler.alertMessage("LinkupGame.doShowResultInfo LinkupGame.linkupMode=-1");
            }
        }
    }

    public void updataTime(double d) {
        double d2 = this.quickTime;
        if (d <= d2 || d2 <= 0.0d) {
            this.quickTime = d;
            ((GLabel) this.linkupGameUI.getGWidgetByEventType(UIDefine.EVENT_LINKUP_INFO)).setText(new DecimalFormat("#.00").format(this.quickTime));
        }
    }

    public static void doLinkupGameExit(boolean z) {
        GameCanvas.linkupGame = null;
        GameWorld.changeStage(13);
    }

    public static int[] randomArray(int i, int i2, int i3) {
        int i4 = (i2 - i) + 1;
        if (i2 < i || i3 > i4) {
            return null;
        }
        int[] iArr = new int[i4];
        for (int i5 = i; i5 < i + i4; i5++) {
            iArr[i5 - i] = i5;
        }
        int[] iArr2 = new int[i3];
        Random random = new Random();
        int i6 = 0;
        while (i6 < i3) {
            int i7 = i4 - 1;
            int iAbs = Math.abs(random.nextInt() % i4);
            iArr2[i6] = iArr[iAbs];
            iArr[iAbs] = iArr[i7];
            i6++;
            i4 = i7;
        }
        return iArr2;
    }

    private static int[] arrContrast(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[iArr.length - iArr2.length];
        int i = 0;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            int i3 = 0;
            while (true) {
                if (i3 < iArr2.length) {
                    if (iArr[i2] == iArr2[i3]) {
                        break;
                    }
                    i3++;
                } else {
                    iArr3[i] = iArr[i2];
                    i++;
                    break;
                }
            }
        }
        return iArr3;
    }

    private void countdownStart(Graphics graphics) {
        int[] iArr = this.drawXY[0];
        Utilities.drawPlanTimeStype(graphics, this.time.longValue(), iArr[0], iArr[1], 20, false, GameView.IMG_SET_NUMBER_BATTLE_TIME2);
    }

    public void refreshGame(UIHandler uIHandler) {
        Core.refreshArr(this.arr);
    }

    private void drawLinkedLine(List<Point> list, Graphics graphics) {
        graphics.setColor(16761358);
        if (list.size() == 2) {
            Point point = list.get(0);
            Point point2 = list.get(1);
            Utilities.drawBoldLine(((point.y - 1) * Param.chessWidth) + Param.marginWidth + (Param.chessWidth / 2), ((point.x - 1) * Param.chessHeight) + Param.ResolutionMigration + (Param.chessHeight / 2), ((point2.y - 1) * Param.chessWidth) + Param.marginWidth + (Param.chessWidth / 2), (Param.chessHeight / 2) + ((point2.x - 1) * Param.chessHeight) + Param.ResolutionMigration, 16761358, graphics);
        }
        if (list.size() == 3) {
            Point point3 = list.get(0);
            Point point4 = list.get(1);
            Point point5 = list.get(2);
            int i = ((point3.y - 1) * Param.chessWidth) + Param.marginWidth + (Param.chessWidth / 2);
            int i2 = ((point3.x - 1) * Param.chessHeight) + Param.ResolutionMigration + (Param.chessHeight / 2);
            int i3 = ((point4.y - 1) * Param.chessWidth) + Param.marginWidth + (Param.chessWidth / 2);
            int i4 = ((point4.x - 1) * Param.chessHeight) + Param.ResolutionMigration + (Param.chessHeight / 2);
            int i5 = ((point5.y - 1) * Param.chessWidth) + Param.marginWidth + (Param.chessWidth / 2);
            int i6 = ((point5.x - 1) * Param.chessHeight) + Param.ResolutionMigration + (Param.chessHeight / 2);
            Utilities.drawBoldLine(i, i2, i3, i4, 16761358, graphics);
            Utilities.drawBoldLine(i3, i4, i5, i6, 16761358, graphics);
        }
        if (list.size() == 4) {
            Point point6 = list.get(0);
            Point point7 = list.get(1);
            Point point8 = list.get(2);
            Point point9 = list.get(3);
            int i7 = ((point6.y - 1) * Param.chessWidth) + Param.marginWidth + (Param.chessWidth / 2);
            int i8 = ((point6.x - 1) * Param.chessHeight) + Param.ResolutionMigration + (Param.chessHeight / 2);
            int i9 = ((point7.y - 1) * Param.chessWidth) + Param.marginWidth + (Param.chessWidth / 2);
            int i10 = ((point7.x - 1) * Param.chessHeight) + Param.ResolutionMigration + (Param.chessHeight / 2);
            int i11 = ((point8.y - 1) * Param.chessWidth) + Param.marginWidth + (Param.chessWidth / 2);
            int i12 = ((point8.x - 1) * Param.chessHeight) + Param.ResolutionMigration + (Param.chessHeight / 2);
            int i13 = ((point9.y - 1) * Param.chessWidth) + Param.marginWidth + (Param.chessWidth / 2);
            int i14 = ((point9.x - 1) * Param.chessHeight) + Param.ResolutionMigration + (Param.chessHeight / 2);
            Utilities.drawBoldLine(i7, i8, i9, i10, 16761358, graphics);
            Utilities.drawBoldLine(i9, i10, i11, i12, 16761358, graphics);
            Utilities.drawBoldLine(i11, i12, i13, i14, 16761358, graphics);
        }
        new Thread(new Runnable() { // from class: com.hz.core.LinkupGame.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Thread.sleep(200L);
                    LinkupGame.this.pointList = null;
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    public int[] analysisDate(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        int iIndexOf = str.indexOf("=");
        return new int[]{Integer.parseInt(str.substring(0, iIndexOf)), Integer.parseInt(str.substring(iIndexOf + 1, str.length()))};
    }

    public void playSprite(GGameIcon gGameIcon) {
        setSpriteData();
        gGameIcon.setSprite(this.BoomSprite);
        gGameIcon.setImage(null);
        gGameIcon.setFocus(false);
        gGameIcon.setUnOperate();
    }

    public void setSpriteData() {
        GameSprite gameSpriteCreateSprite = GameSprite.createSprite(1366);
        this.BoomSprite = gameSpriteCreateSprite;
        if (gameSpriteCreateSprite == null) {
            return;
        }
        gameSpriteCreateSprite.setMotionAlive(true);
        this.BoomSprite.setMotionTurnOff(true);
        this.BoomSprite.setCurAnimationLoopTime(1);
    }
}
