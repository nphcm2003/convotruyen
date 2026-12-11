package com.hz.core;

import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.gui.GContainer;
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
import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class FilpGame {
    public static int filpMode = -1;
    public UIHandler filpGameUI;
    public PicPanel firstPoint;
    public String gamename;
    public boolean isInAsk;
    private String[] picture;
    public PicPanel secondPoint;
    public long time;
    public int ROWS = 4;
    public int COLUMNS = 5;
    public PicPanel[] panel_Pic = null;
    public double quickTime = -1.0d;
    public long time_start = -1;
    public long time_end = -1;
    public long time_used = -1;
    public long memoryTime = 0;
    public boolean memoryStart = false;
    public boolean gameStart = false;
    public int[][] drawXY = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 2, 2);

    public static void doFilpGameBegin(short s, String str) {
        PlayerBag playerBag;
        Message receiveMsg;
        Player player = GameWorld.myPlayer;
        if (player == null || (playerBag = player.bag) == null || !SafeLock.doSafeLockVerify()) {
            return;
        }
        Message message = new Message(UIDefine.EVENT_NEWARENA_RANK_REWARD);
        message.putShort(GameWorld.shopID);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            FilpGame filpGame = new FilpGame();
            filpGame.gamename = GameText2.STR_FILPGAME;
            if (s == 23614) {
                filpMode = 1;
            } else if (s == 23615) {
                filpMode = 2;
            }
            filpGame.time = receiveMsg.getInt();
            filpGame.memoryTime = receiveMsg.getInt();
            filpGame.quickTime = Double.parseDouble(receiveMsg.getString());
            if (receiveMsg.getBoolean()) {
                playerBag.removeBagItemByPos(receiveMsg.getShort(), receiveMsg.getShort());
            }
            int i = receiveMsg.getInt();
            int i2 = receiveMsg.getInt();
            int i3 = receiveMsg.getInt();
            player.money1 = i;
            player.money2 = i2;
            player.money3 = i3;
            filpGame.filpGameUI = filpGame.createFilpGameUI();
            GameCanvas.filpGame = filpGame;
            GameWorld.changeStage(75);
            UIHandler.updateDatatoFilpGameUI(filpGame.filpGameUI, true);
        }
    }

    public void doFilpGameFinish(boolean z) {
        Message receiveMsg;
        String str;
        Player player = GameWorld.myPlayer;
        if (player == null || player.bag == null) {
            return;
        }
        if (!z || UIHandler.waitForTwiceSureUI(GameText.getText(15), Utilities.manageString(GameText2.STR_GUESSGAME_EXIT_ASK, GameText2.STR_FILPGAME), 3) == 10) {
            GameCanvas.linkupGame = null;
            if (SafeLock.doSafeLockVerify()) {
                Message message = new Message(UIDefine.EVENT_NEWARENA_RANK_STATUS);
                message.putShort(GameWorld.shopID);
                message.putBoolean(getResult());
                message.putString(this.quickTime + "");
                if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
                    if (receiveMsg.getByte() < 0) {
                        UIHandler.alertMessage(GameText.getText(15), receiveMsg.getString(), 3, (byte) 111, true);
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
                    if (!str.equals("")) {
                        UIHandler.alertMessage(GameText.getText(15), Utilities.manageString(GameText2.STR_COST_REWARD_GET, str), 3, (byte) 111, true);
                    }
                    if (z) {
                        doFilpGameExit(false);
                    }
                }
            }
        }
    }

    public UIHandler createFilpGameUI() {
        initArr();
        UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(302);
        if (uIHandlerCreateUIFromXML == null) {
            return null;
        }
        UIObject.getUIObj(uIHandlerCreateUIFromXML).setFilpGame(this);
        uIHandlerCreateUIFromXML.setDefaultListener();
        uIHandlerCreateUIFromXML.show();
        return uIHandlerCreateUIFromXML;
    }

    public void logic(int i) {
        handleMouse();
        handleKey(i);
        if (this.memoryStart && this.memoryTime - System.currentTimeMillis() <= 0) {
            PicPanel[] picPanelArr = this.panel_Pic;
            if (picPanelArr == null || picPanelArr.length <= 0) {
                return;
            }
            int i2 = 0;
            while (true) {
                PicPanel[] picPanelArr2 = this.panel_Pic;
                if (i2 >= picPanelArr2.length) {
                    break;
                }
                picPanelArr2[i2].setShowFilp(false);
                this.panel_Pic[i2].icon.setOperate();
                i2++;
            }
            this.memoryStart = false;
        }
        if (!this.gameStart || this.time - System.currentTimeMillis() > 0) {
            return;
        }
        gameOver(true);
    }

    public void paint(Graphics graphics) {
        UIHandler uIHandler = this.filpGameUI;
        if (uIHandler != null) {
            uIHandler.draw(graphics);
        }
        if (this.memoryStart) {
            countdownStart(graphics, this.memoryTime);
        }
        if (this.gameStart) {
            Tool.debug("LinkupGame.doLinkupGameBegin() 111111111111111" + this.time);
            countdownStart(graphics, this.time);
        }
    }

    public boolean handleMouse() {
        GWidget gWidgetSearchPressGWidget;
        if (this.filpGameUI == null) {
            return false;
        }
        int xFromPointer = GameCanvas.getXFromPointer(GameCanvas.pointReleasedFlag);
        int yFromPointer = GameCanvas.getYFromPointer(GameCanvas.pointReleasedFlag);
        if (xFromPointer == -1 || yFromPointer == -1) {
            return false;
        }
        GameView.setPointer(xFromPointer, yFromPointer, 1);
        GContainer frameContainer = this.filpGameUI.getFrameContainer();
        if (frameContainer == null || (gWidgetSearchPressGWidget = frameContainer.searchPressGWidget(xFromPointer, yFromPointer)) == null) {
            return false;
        }
        this.filpGameUI.setActionGWidget(gWidgetSearchPressGWidget);
        UIHandler.setWindowFoucsGWidget(gWidgetSearchPressGWidget);
        this.filpGameUI.notifyLayerAction(0);
        return true;
    }

    public boolean handleKey(int i) {
        UIHandler uIHandler = this.filpGameUI;
        if (uIHandler == null) {
            return false;
        }
        uIHandler.handleKey(i);
        return true;
    }

    private void initArr() {
        this.time_start = -1L;
        this.time_end = -1L;
        this.time_used = -1L;
        this.panel_Pic = new PicPanel[this.ROWS * this.COLUMNS];
        initPictureIndex();
        int iRand = Tool.rand(1, 2);
        Image pNGFile = Utilities.readPNGFile("/common/filp0.png");
        for (int i = 0; i < this.ROWS * this.COLUMNS; i++) {
            this.panel_Pic[i] = new PicPanel(this, this.picture[i], Utilities.readPNGFile("/common/Filp/" + iRand + "/" + this.picture[i] + Utilities.NAME_SUFFIX_PNG), pNGFile);
        }
    }

    private void initPictureIndex() {
        int i = this.ROWS;
        int i2 = this.COLUMNS;
        String[] strArr = new String[i * i2];
        this.picture = strArr;
        int[] indexs = getIndexs(strArr.length, (i * i2) / 2);
        for (int i3 = 0; i3 < indexs.length; i3++) {
            this.picture[i3] = "filp" + (indexs[i3] + 1);
            System.out.println("picture[" + i3 + "]=" + this.picture[i3]);
        }
    }

    private int[] getIndexs(int i, int i2) {
        int i3 = i / 2;
        if (i2 < i3) {
            return getIndexsByMap(i, i2);
        }
        int[] iArr = new int[i];
        Random random = new Random(System.currentTimeMillis());
        LinkedList linkedList = new LinkedList();
        while (linkedList.size() != i3) {
            int iNextInt = random.nextInt(i2);
            if (!linkedList.contains(Integer.valueOf(iNextInt))) {
                linkedList.add(Integer.valueOf(iNextInt));
            } else if (i2 < i3) {
                linkedList.add(Integer.valueOf(iNextInt));
            }
        }
        int i4 = 0;
        while (i4 < i) {
            iArr[i4] = ((Integer) linkedList.get(i4 >= i3 ? i4 % i3 : i4)).intValue();
            i4++;
        }
        LinkedList linkedList2 = new LinkedList();
        while (linkedList2.size() != i) {
            int iNextInt2 = random.nextInt(i);
            if (!linkedList2.contains(Integer.valueOf(iNextInt2))) {
                linkedList2.add(Integer.valueOf(iNextInt2));
            }
        }
        int[] iArr2 = new int[i];
        for (int i5 = 0; i5 < i; i5++) {
            iArr2[i5] = iArr[((Integer) linkedList2.get(i5)).intValue()];
        }
        return iArr2;
    }

    private int[] getIndexsByMap(int i, int i2) {
        int i3 = i / 2;
        int[] iArr = new int[i];
        Random random = new Random(System.currentTimeMillis());
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i4 = 0; i4 < i2; i4++) {
            map.put(Integer.valueOf(i4), 1);
        }
        for (int i5 = i2; i5 != i3; i5++) {
            int iNextInt = random.nextInt(i2);
            if (!map.containsKey(Integer.valueOf(iNextInt))) {
                map.put(Integer.valueOf(iNextInt), 1);
            } else {
                map.put(Integer.valueOf(iNextInt), Integer.valueOf(map.get(Integer.valueOf(iNextInt)).intValue() + 1));
            }
        }
        List<Integer> listMapKeyToList = mapKeyToList(map);
        int i6 = 0;
        while (i6 < i) {
            iArr[i6] = listMapKeyToList.get(i6 >= i3 ? i6 % i3 : i6).intValue();
            i6++;
        }
        LinkedList linkedList = new LinkedList();
        while (linkedList.size() != i) {
            int iNextInt2 = random.nextInt(i);
            if (!linkedList.contains(Integer.valueOf(iNextInt2))) {
                linkedList.add(Integer.valueOf(iNextInt2));
            }
        }
        int[] iArr2 = new int[i];
        for (int i7 = 0; i7 < i; i7++) {
            iArr2[i7] = iArr[((Integer) linkedList.get(i7)).intValue()];
        }
        return iArr2;
    }

    private List<Integer> mapKeyToList(HashMap<Integer, Integer> map) {
        ArrayList arrayList = new ArrayList();
        Integer.valueOf(0);
        for (Integer num : map.keySet()) {
            if (map.get(num).intValue() == 1) {
                arrayList.add(num);
            } else {
                for (int i = 0; i < map.get(num).intValue(); i++) {
                    arrayList.add(num);
                }
            }
        }
        return arrayList;
    }

    private boolean CheakIsSame(PicPanel picPanel, PicPanel picPanel2) {
        return (picPanel == null || picPanel2 == null || !picPanel.getName().equals(picPanel2.getName()) || (picPanel.x == picPanel2.x && picPanel.y == picPanel2.y)) ? false : true;
    }

    public void CheakPicPanel() {
        PicPanel picPanel;
        PicPanel picPanel2 = this.firstPoint;
        if (picPanel2 == null || (picPanel = this.secondPoint) == null) {
            return;
        }
        if (CheakIsSame(picPanel2, picPanel)) {
            new Thread(new Runnable() { // from class: com.hz.core.FilpGame.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Thread.sleep(500L);
                        FilpGame.this.firstPoint.playBoomSprite();
                        FilpGame.this.secondPoint.playBoomSprite();
                        FilpGame.this.firstPoint.setFinished(true);
                        FilpGame.this.secondPoint.setFinished(true);
                        FilpGame.this.firstPoint = null;
                        FilpGame.this.secondPoint = null;
                        if (FilpGame.this.getResult()) {
                            FilpGame.this.gameOver(false);
                        }
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }).start();
        } else {
            new Thread(new Runnable() { // from class: com.hz.core.FilpGame.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Thread.sleep(500L);
                        FilpGame.this.firstPoint.setShowFilp(false);
                        FilpGame.this.secondPoint.setShowFilp(false);
                        FilpGame.this.firstPoint = null;
                        FilpGame.this.secondPoint = null;
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }).start();
        }
    }

    private void countdownStart(Graphics graphics, long j) {
        int[] iArr = this.drawXY[0];
        Utilities.drawPlanTimeStype(graphics, j, iArr[0], iArr[1], 20, false, GameView.IMG_SET_NUMBER_BATTLE_TIME2);
    }

    public static void doFilpGameExit(boolean z) {
        GameCanvas.filpGame = null;
        GameWorld.changeStage(13);
    }

    public static void doShowResultInfo() {
        if (GameCanvas.filpGame != null) {
            int i = filpMode;
            if (i == 1) {
                GameCanvas.filpGame.doFilpGameFinish(false);
            } else {
                if (i == 2) {
                    GameCanvas.filpGame.doFilpGameFinish(false);
                    GameCanvas.filpGame = null;
                    doFilpGameBegin(GameWorld.shopID, GameText2.STR_FILPGAME_NAME);
                    return;
                }
                UIHandler.alertMessage("FilpGame.doShowResultInfo FilpGame.filpMode=-1");
            }
        }
    }

    public void doShowResult(long j, boolean z) {
        if (z) {
            UIHandler.alertMessage(GameText.getText(15), GameText2.STR_GAMEOVER, (byte) 112, true);
            return;
        }
        double d = j / 1000.0d;
        DecimalFormat decimalFormat = new DecimalFormat("#.00");
        UIHandler.alertMessage(GameText.getText(15), GameText2.STR_TIME_SPENT_THIS_TIME + decimalFormat.format(d), (byte) 112, true);
        updataTime(d);
    }

    public void updataTime(double d) {
        double d2 = this.quickTime;
        if (d <= d2 || d2 <= 0.0d) {
            this.quickTime = d;
            ((GLabel) this.filpGameUI.getGWidgetByEventType(UIDefine.EVENT_FILP_INFO)).setText(new DecimalFormat("#.00").format(this.quickTime));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gameOver(boolean z) {
        this.gameStart = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.time_end = jCurrentTimeMillis;
        long j = jCurrentTimeMillis - this.time_start;
        this.time_used = j;
        doShowResult(j, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean getResult() {
        if (this.panel_Pic == null) {
            return true;
        }
        int i = 0;
        while (true) {
            PicPanel[] picPanelArr = this.panel_Pic;
            if (i >= picPanelArr.length) {
                return true;
            }
            if (!picPanelArr[i].getFinished()) {
                return false;
            }
            i++;
        }
    }
}
