package com.hz.core;

import com.hz.actor.Model;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.gui.GContainer;
import com.hz.gui.GWidget;
import com.hz.image.ImageSet;
import com.hz.main.GameCanvas;
import com.hz.main.GameText;
import com.hz.main.GameView;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.Weather;
import com.hz.main.WorldMessage;
import com.hz.net.Message;
import com.hz.sprite.GameSprite;
import com.hz.ui.UIAction;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.lang.reflect.Array;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class TeamBoss {
    private static final byte IMG_BOSS_LEVEL1 = 0;
    private static final byte IMG_BOSS_LEVEL2 = 1;
    private static final byte IMG_BOSS_LEVEL3 = 2;
    private static final byte IMG_BOSS_LEVEL4 = 3;
    private static final byte IMG_BOSS_NONE = 4;
    private static final byte IMG_BOSS_NUM = 5;
    public static final int STATUS_FIGHT_EXIT = 4;
    public static final int STATUS_FIGHT_FAIL = 8;
    public static final int STATUS_FIGHT_START = 2;
    private static final int STATUS_FIRST_ENTER = 1;
    private static final int SYSN_TIME = 5000;
    private long endTime;
    private byte myPos;
    private long nextSysnTime;
    private int scoreSum;
    private int status;
    private Boss[] bossList = null;
    public UIHandler teamBossUI = null;
    public ImageSet imageSet = null;
    public ImageSet numSet = null;
    private Model spriteModel = null;
    public int[][] bossXY = null;
    public int[][] drawXY = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 3, 2);

    public static byte getImgByBoss(Boss boss) {
        if (boss == null || boss.num <= 0) {
            return (byte) 4;
        }
        byte b = boss.level;
        if (b <= 30) {
            return (byte) 3;
        }
        if (b <= 40) {
            return (byte) 2;
        }
        return b <= 50 ? (byte) 1 : (byte) 0;
    }

    private boolean isStatus(int i) {
        return Tool.isBit(i, this.status);
    }

    public void setStatus(boolean z, int i) {
        this.status = Tool.setBit(z, i, this.status);
    }

    public Boss getBossByIndex(int i) {
        Boss[] bossArr = this.bossList;
        if (bossArr != null && i >= 0 && i < bossArr.length) {
            return bossArr[i];
        }
        return null;
    }

    public Boss getBossByID(int i) {
        if (this.bossList == null) {
            return null;
        }
        int i2 = 0;
        while (true) {
            Boss[] bossArr = this.bossList;
            if (i2 >= bossArr.length) {
                return null;
            }
            Boss boss = bossArr[i2];
            if (boss != null && boss.id == i) {
                return boss;
            }
            i2++;
        }
    }

    public Boss getBossByPos(int i) {
        if (this.bossList == null) {
            return null;
        }
        int i2 = 0;
        while (true) {
            Boss[] bossArr = this.bossList;
            if (i2 >= bossArr.length) {
                return null;
            }
            Boss boss = bossArr[i2];
            if (boss != null && boss.uiPos == i) {
                return boss;
            }
            i2++;
        }
    }

    public int getAllBossNum() {
        int i = 0;
        if (this.bossList == null) {
            return 0;
        }
        int i2 = 0;
        while (true) {
            Boss[] bossArr = this.bossList;
            if (i >= bossArr.length) {
                return i2;
            }
            Boss boss = bossArr[i];
            if (boss != null) {
                i2 += boss.num;
            }
            i++;
        }
    }

    public boolean isTimeOut() {
        return System.currentTimeMillis() > this.endTime;
    }

    public void init() {
        Weather.update((byte) Tool.rand(1, 5));
        initUI();
        initSprite();
    }

    private void initUI() {
        try {
            UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(200);
            this.teamBossUI = uIHandlerCreateUIFromXML;
            UIObject.getUIObj(uIHandlerCreateUIFromXML).setTeamBoss(this);
            this.teamBossUI.setDefaultListener();
            this.teamBossUI.show();
            this.imageSet = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 15);
            this.numSet = GameView.getImageSet(2001);
            UIHandler.updateWorldPlayerInfoUI();
            WorldMessage.initWorldShowLocation(this.teamBossUI, false);
            UIHandler.updateTeamBossUI(this.teamBossUI, true);
        } catch (Exception unused) {
        }
    }

    private void initSprite() {
        try {
            Player player = GameWorld.myPlayer;
            if (player == null) {
                return;
            }
            Model model = GameWorld.getModel(player.getLeaderID());
            GameSprite playerSprite = model != null ? model.getPlayerSprite() : null;
            if (playerSprite == null) {
                playerSprite = player.getPlayerSprite();
            }
            Model model2 = new Model((byte) 3);
            this.spriteModel = model2;
            model2.setDir((byte) 1);
            this.spriteModel.setPlayerSprite(GameSprite.cloneSprite(playerSprite));
            this.spriteModel.setAnimationByDir(false);
        } catch (Exception unused) {
        }
    }

    public boolean fromBytes(Message message) {
        try {
            this.endTime = ((long) message.getInt()) + System.currentTimeMillis();
            this.scoreSum = message.getInt();
            this.myPos = (byte) -1;
            message.getByte();
            int i = message.getByte();
            this.bossList = new Boss[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.bossList[i2] = Boss.fromBytesByTeamBoss(message);
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean handleMouse() {
        GWidget gWidgetSearchPressGWidget;
        if (this.teamBossUI == null) {
            return false;
        }
        int xFromPointer = GameCanvas.getXFromPointer(GameCanvas.pointReleasedFlag);
        int yFromPointer = GameCanvas.getYFromPointer(GameCanvas.pointReleasedFlag);
        if (xFromPointer == -1 || yFromPointer == -1) {
            return false;
        }
        GameView.setPointer(xFromPointer, yFromPointer, 1);
        GContainer frameContainer = this.teamBossUI.getFrameContainer();
        if (frameContainer == null || (gWidgetSearchPressGWidget = frameContainer.searchPressGWidget(xFromPointer, yFromPointer)) == null) {
            return false;
        }
        this.teamBossUI.setActionGWidget(gWidgetSearchPressGWidget);
        UIHandler.setWindowFoucsGWidget(gWidgetSearchPressGWidget);
        this.teamBossUI.notifyLayerAction(0);
        return true;
    }

    public boolean handleKey(int i) {
        UIHandler uIHandler = this.teamBossUI;
        if (uIHandler == null) {
            return false;
        }
        uIHandler.handleKey(i);
        return true;
    }

    public void logic(int i) {
        Model model = this.spriteModel;
        if (model != null) {
            model.logic();
        }
        logicOther();
        handleMouse();
        handleKey(i);
        if ((MsgHandler.httpConn == null || !MsgHandler.httpConn.isBusy()) && System.currentTimeMillis() >= this.nextSysnTime) {
            MsgHandler.sendRequest(MsgHandler.createTeamBossRefresh());
            this.nextSysnTime = System.currentTimeMillis() + 5000;
        }
    }

    public void logicOther() {
        if (!isStatus(1)) {
            UIHandler.alertMessage(GameText.STR_TEAMBOSS_ENTER, getFirstInfo());
            setStatus(true, 1);
        }
        if (isStatus(2) && isStatus(4)) {
            doAskContinue();
            setStatus(false, 2);
            setStatus(false, 4);
        }
    }

    public void paint(Graphics graphics) {
        byte b;
        int[][] iArr;
        UIHandler uIHandler = this.teamBossUI;
        if (uIHandler != null) {
            uIHandler.draw(graphics);
        }
        Model model = this.spriteModel;
        if (model != null && model.getPlayerSprite() != null && (b = this.myPos) >= 0 && (iArr = this.bossXY) != null && b < iArr.length) {
            int[] iArr2 = iArr[b];
            this.spriteModel.getPlayerSprite().draw(graphics, iArr2[0] + (iArr2[2] / 2), iArr2[1] + iArr2[3]);
        }
        int[] iArr3 = this.drawXY[0];
        int i = iArr3[0];
        int i2 = iArr3[1];
        if (isTimeOut()) {
            GameView.drawBorderString(graphics, 0, 16777215, GameText.STR_OVER, i, i2, 20);
        } else {
            Utilities.drawPlanTimeStype(graphics, this.endTime, i, i2 + 2, 20, true, GameView.IMG_SET_NUMBER_BATTLE_TIME2);
        }
        int[] iArr4 = this.drawXY[1];
        int i3 = iArr4[0];
        int i4 = iArr4[1];
        GameView.drawImageNumber(graphics, this.numSet, 0, getAllBossNum() + "", i3, i4 + 2, 0, 20);
        int[] iArr5 = this.drawXY[2];
        int i5 = iArr5[0];
        int i6 = iArr5[1];
        GameView.drawImageNumber(graphics, this.numSet, 0, this.scoreSum + "", i5, i6 + 2, 0, 20);
    }

    public String getIntegralInfo() {
        Player player = GameWorld.myPlayer;
        int i = player != null ? player.get(68) : 0;
        return Utilities.manageString(GameText.STR_TEAMBOSS_GET_INTEGRAL_INFO, new String[]{this.scoreSum + "", getAllBossNum() + "", (i + this.scoreSum) + ""});
    }

    public String getFirstInfo() {
        return GameText.STR_GET_FIRST_INFO;
    }

    public static void doOverNotice(Message message) {
        String strManageString;
        if (message == null) {
            return;
        }
        boolean z = message.getBoolean();
        int i = message.getInt();
        Player player = GameWorld.myPlayer;
        if (player != null) {
            player.integral += i;
        }
        if (!z) {
            strManageString = Utilities.manageString(GameText.STR_TEAMBOSS_OVER_NOTICE1, i + "");
        } else {
            strManageString = Utilities.manageString(GameText.STR_TEAMBOSS_OVER_NOTICE2, i + "");
        }
        GameCanvas.setWorldShowMsg(GameText.getText(15), strManageString);
    }

    public void doAskContinue() {
        if (isStatus(8)) {
            UIHandler.alertMessage(GameText.STR_TEAMBOSS_FAIL);
            return;
        }
        Boss bossByPos = getBossByPos(this.myPos);
        if (bossByPos == null) {
            return;
        }
        if (bossByPos.num > 0) {
            bossByPos.num = (short) (bossByPos.num - 1);
        }
        if (bossByPos.isOver()) {
            UIHandler.alertMessage(GameText.STR_TEAMBOSS_SELECT_OTHER);
            return;
        }
        String strManageString = Utilities.manageString(GameText.STR_TEAMBOSS_CONTINUE_ASK_INFO, new String[]{((int) bossByPos.level) + "", ((int) bossByPos.num) + ""});
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        Tool.addChoiceMenu(vector, GameText.STR_FIGHTON, vector2, UIHandler.EVENT_ALL_TEAMBOSS_CONTINUE_FIGHT);
        Tool.addChoiceMenu(vector, GameText.getText(GameText.TI_QUIT), vector2, UIHandler.EVENT_ALL_TEAMBOSS_QUIT_FIGHT);
        UIHandler uIHandlerCreateAreaMessageWin = UIHandler.createAreaMessageWin(strManageString, Tool.getStringArrayByVector(vector), vector2, UIAction.getUIActionInstance(), (byte) 31, this.teamBossUI);
        if (uIHandlerCreateAreaMessageWin != null) {
            uIHandlerCreateAreaMessageWin.setStatusFlag(false, 16);
        }
    }

    public static void doQuitFight() {
        MsgHandler.waitForRequest(MsgHandler.createTeamBossNotFight());
    }

    public static void doFight_1(UIHandler uIHandler, Boss boss) {
        if (boss == null) {
            return;
        }
        if (boss.isOver()) {
            UIHandler.alertMessage(GameText.STR_TEAMBOSS_SELECT_OTHER);
            return;
        }
        String strManageString = Utilities.manageString(GameText.STR_DO_FIGHT_INFO, new String[]{((int) boss.level) + "", ((int) boss.num) + ""});
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        Tool.addChoiceMenu(vector, GameText.STR_ENTER_FIGHT, vector2, UIHandler.EVENT_ALL_TEAMBOSS_ENTER_FIGHT);
        Tool.addChoiceMenu(vector, GameText.getText(GameText.TI_QUIT), vector2, -1);
        UIHandler.createAreaMessageWin(strManageString, Tool.getStringArrayByVector(vector), vector2, UIAction.getUIActionInstance(), (byte) 30, uIHandler);
    }

    public static void doFight_2(TeamBoss teamBoss, Boss boss) {
        Message receiveMsg;
        if (teamBoss.isStatus(8)) {
            UIHandler.alertMessage(GameText.STR_TEAMBOSS_FAIL);
            return;
        }
        if (teamBoss == null || boss == null || !MsgHandler.waitForRequest(MsgHandler.createTeamBossFight(boss.id)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return;
        }
        MsgHandler.processRemoteBattleNotify(receiveMsg);
        teamBoss.myPos = boss.uiPos;
        teamBoss.setStatus(true, 2);
    }

    public static void doRefresh(Message message) {
        TeamBoss teamBoss;
        if (message == null) {
            return;
        }
        byte b = message.getByte();
        if (b == 1) {
            clearTeamBoss(false);
            return;
        }
        if (b == 2) {
            clearTeamBoss(false);
            return;
        }
        if (b != 0 || (teamBoss = GameCanvas.teamBoss) == null) {
            return;
        }
        teamBoss.endTime = ((long) message.getInt()) + System.currentTimeMillis();
        teamBoss.scoreSum = message.getInt();
        Boss bossByID = teamBoss.getBossByID(message.getByte());
        teamBoss.myPos = bossByID != null ? bossByID.uiPos : (byte) -1;
        byte b2 = message.getByte();
        for (int i = 0; i < b2; i++) {
            byte b3 = message.getByte();
            short s = message.getShort();
            Boss bossByID2 = teamBoss.getBossByID(b3);
            if (bossByID2 != null) {
                bossByID2.num = s;
            }
        }
        UIHandler.updateTeamBossUI(teamBoss.teamBossUI, false);
    }

    public static void doTeamBossQuit() {
        if (UIHandler.waitForTwiceSureUI("Rời phó bản", GameText.STR_TEAMBOSS_QUIT_ASK, 3) != 20 && MsgHandler.waitForRequest(MsgHandler.createTeamBossQuit())) {
            clearTeamBoss(false);
        }
    }

    public static void clearTeamBoss(boolean z) {
        GameCanvas.teamBoss = null;
        Weather.update((byte) 0);
        if (z && GameCanvas.gStage == 31) {
            WorldMessage.addPromptMsg(GameText.STR_TEAMBOSS_QUIT_END);
        } else {
            GameWorld.changeStage(13);
        }
    }

    public static void doEnterTeamBoss() {
        MsgHandler.waitForRequest(MsgHandler.createTeamBossStart());
    }

    public static void processTeamBoss(Message message) {
        if (message == null) {
            return;
        }
        if (message.getByte() < 0) {
            UIHandler.errorMessage(message.getString());
            return;
        }
        TeamBoss teamBoss = new TeamBoss();
        if (!teamBoss.fromBytes(message)) {
            UIHandler.alertMessage(GameText.STR_TEAMBOSS_ENTER_FAIL);
            return;
        }
        teamBoss.init();
        GameCanvas.teamBoss = teamBoss;
        GameWorld.changeStage(52);
    }
}
