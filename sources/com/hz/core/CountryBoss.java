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
import com.hz.main.SafeLock;
import com.hz.main.Weather;
import com.hz.main.WorldMessage;
import com.hz.main.WorldPanel;
import com.hz.net.Message;
import com.hz.sprite.GameSprite;
import com.hz.string.PowerString;
import com.hz.ui.UIAction;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.lang.reflect.Array;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class CountryBoss {
    private static final byte IMAGESET_ARMY = 6;
    private static final byte IMAGESET_ATTACK_PALACE = 0;
    private static final byte IMAGESET_ATTACK_VALUE = 9;
    private static final byte IMAGESET_DEFEND_PALACE = 11;
    private static final byte IMAGESET_DEFEND_VALUE = 10;
    public static final byte IMAGESET_DESTROY = 4;
    private static final byte IMAGESET_ENEMY = 3;
    private static final byte IMAGESET_HP_NO = 8;
    private static final byte IMAGESET_HP_OK = 7;
    private static final byte IMAGESET_NOPASS = 5;
    private static final byte IMAGESET_TOWER = 2;
    private static final byte IMAGESET_WALL = 1;
    public static final int STATUS_FIGHT_EXIT = 4;
    public static final int STATUS_FIGHT_FAIL = 8;
    public static final int STATUS_FIGHT_SCORE = 16;
    public static final int STATUS_FIGHT_START = 2;
    private static final int STATUS_FIRST_ENTER = 1;
    private static final int SYSN_TIME = 5000;
    public int countryIron;
    public int countryRock;
    public int countryWood;
    public int countryallIron;
    public int countryallRock;
    public int countryallWood;
    public int countryallmoney1;
    public int countryallmoney3;
    public int countrymoney1;
    public int countrymoney3;
    private int devote;
    private long endTime;
    private byte myPos;
    private long nextSysnTime;
    private int nowdevote;
    private int status;
    private Boss[] bossList = null;
    public UIHandler countryBossUI = null;
    public ImageSet imageSet = null;
    public ImageSet numSet = null;
    private Model spriteModel = null;
    public int[][] bossXY = null;
    public int[][] drawXY = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 1, 2);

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
            if (boss != null) {
                return boss;
            }
            i2++;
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
            UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(120);
            this.countryBossUI = uIHandlerCreateUIFromXML;
            UIObject.getUIObj(uIHandlerCreateUIFromXML).setCountryBoss(this);
            this.countryBossUI.setDefaultListener();
            this.countryBossUI.show();
            this.imageSet = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 12);
            this.numSet = GameView.getImageSet(2001);
            UIHandler.updateWorldPlayerInfoUI();
            WorldMessage.initWorldShowLocation(this.countryBossUI, false);
            UIHandler.updateCountryBossUI(this.countryBossUI, true);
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

    public static void processCountryBoss(boolean z, Message message) {
        Message receiveMsg;
        CountryBoss countryBoss = new CountryBoss();
        if (z) {
            if (!MsgHandler.waitForRequest(new Message(14541)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null || !countryBoss.doEntryCountryBoss(receiveMsg)) {
                return;
            }
        } else if (message == null || !countryBoss.doEntryCountryBoss(message)) {
            return;
        }
        countryBoss.init();
        GameCanvas.countryBoss = countryBoss;
        GameWorld.changeStage(61);
    }

    public boolean doEntryCountryBoss(Message message) {
        byte b = message.getByte();
        if (b > 0) {
            return false;
        }
        if (b < 0) {
            UIHandler.alertMessage(message.getString());
            return false;
        }
        if (!message.getBoolean()) {
            return false;
        }
        this.endTime = ((long) message.getInt()) + System.currentTimeMillis();
        this.devote = message.getInt();
        this.countrymoney1 = message.getInt();
        this.countrymoney3 = message.getInt();
        this.countryIron = message.getInt();
        this.countryWood = message.getInt();
        this.countryRock = message.getInt();
        this.countryallmoney1 = message.getInt();
        this.countryallmoney3 = message.getInt();
        this.countryallIron = message.getInt();
        this.countryallWood = message.getInt();
        this.countryallRock = message.getInt();
        this.myPos = message.getByte();
        int i = message.getByte();
        if (i <= 0) {
            return true;
        }
        this.bossList = new Boss[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.bossList[i2] = Boss.fromBytesByCountryBoss(message);
            Boss boss = this.bossList[i2];
        }
        return true;
    }

    public void paint(Graphics graphics) {
        int[][] iArr;
        UIHandler uIHandler = this.countryBossUI;
        if (uIHandler != null) {
            uIHandler.draw(graphics);
        }
        Model model = this.spriteModel;
        if (model != null && model.getPlayerSprite() != null) {
            byte b = this.myPos;
            byte b2 = (byte) (b - 1);
            if (b >= 1 && (iArr = this.bossXY) != null && b <= iArr.length) {
                int[] iArr2 = iArr[b2];
                this.spriteModel.getPlayerSprite().draw(graphics, iArr2[0] + (iArr2[2] / 2), iArr2[1] + iArr2[3]);
            }
        }
        int[] iArr3 = this.drawXY[0];
        int i = iArr3[0];
        int i2 = iArr3[1];
        if (isTimeOut()) {
            GameView.drawBorderString(graphics, 0, 16777215, GameText.STR_OVER, i, i2, 20);
        } else {
            Utilities.drawPlanTimeStype(graphics, this.endTime, i, i2, 20, true, GameView.IMG_SET_NUMBER_BATTLE_TIME2);
        }
    }

    public boolean handleMouse() {
        GWidget gWidgetSearchPressGWidget;
        if (this.countryBossUI == null) {
            return false;
        }
        int xFromPointer = GameCanvas.getXFromPointer(GameCanvas.pointReleasedFlag);
        int yFromPointer = GameCanvas.getYFromPointer(GameCanvas.pointReleasedFlag);
        if (xFromPointer == -1 || yFromPointer == -1) {
            return false;
        }
        GameView.setPointer(xFromPointer, yFromPointer, 1);
        GContainer frameContainer = this.countryBossUI.getFrameContainer();
        if (frameContainer == null || (gWidgetSearchPressGWidget = frameContainer.searchPressGWidget(xFromPointer, yFromPointer)) == null) {
            return false;
        }
        this.countryBossUI.setActionGWidget(gWidgetSearchPressGWidget);
        UIHandler.setWindowFoucsGWidget(gWidgetSearchPressGWidget);
        this.countryBossUI.notifyLayerAction(0);
        return true;
    }

    public boolean handleKey(int i) {
        UIHandler uIHandler = this.countryBossUI;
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
            MsgHandler.sendRequest(MsgHandler.createCountryBossRefresh());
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

    public static void doRefresh(Message message) {
        UIObject uIObject;
        if (message == null || GameCanvas.countryBoss == null) {
            return;
        }
        if (GameCanvas.countryBoss.doEntryCountryBoss(message)) {
            if (GameCanvas.countryBoss.countryBossUI == null || (uIObject = GameCanvas.countryBoss.countryBossUI.getUIObject()) == null) {
                return;
            }
            uIObject.setCountryBoss(GameCanvas.countryBoss);
            UIHandler.updateCountryBossUI(GameCanvas.countryBoss.countryBossUI, false);
            return;
        }
        clearCountryBoss(false);
    }

    public static void doQuitFight() {
        MsgHandler.waitForRequest(MsgHandler.createCountryBossNotFight());
    }

    public static void doFightAsk(UIHandler uIHandler, Boss boss) {
        if (boss == null) {
            return;
        }
        if (boss.isOver()) {
            UIHandler.alertMessage(GameText.STR_COUNTRYBOSS_SELECT_OTHER);
            return;
        }
        String strManageString = Utilities.manageString(GameText.STR_COUNTRYBOSS_ASK_INFO, new String[]{boss.getSourceInfo(), ((int) boss.num) + ""});
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        Tool.addChoiceMenu(vector, GameText.STR_COUNTRYBOSS_FIGHT, vector2, UIHandler.EVENT_ALL_TEAMBOSS_ENTER_FIGHT);
        Tool.addChoiceMenu(vector, GameText.getText(GameText.TI_QUIT), vector2, -1);
        UIHandler.createAreaMessageWin(strManageString, Tool.getStringArrayByVector(vector), vector2, UIAction.getUIActionInstance(), (byte) 53, uIHandler);
    }

    public static void doFight(CountryBoss countryBoss, Boss boss) {
        Message receiveMsg;
        if (countryBoss.isStatus(8)) {
            UIHandler.alertMessage(GameText.STR_COUNTRYBOSS_FAIL);
            return;
        }
        if (countryBoss == null || boss == null || !MsgHandler.waitForRequest(MsgHandler.createCountryBossFight(boss.id)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return;
        }
        MsgHandler.processRemoteBattleNotify(receiveMsg);
        countryBoss.setStatus(true, 2);
    }

    public static void doCountryBossQuit() {
        if (UIHandler.waitForTwiceSureUI(GameText.STR_COUNTRYBOSS_QUIT, GameText.STR_COUNTRYBOSS_QUIT_ASK, 3) != 20 && MsgHandler.waitForRequest(MsgHandler.createCountryBossQuit())) {
            clearCountryBoss(false);
        }
    }

    public static void doCountryBossEnd(Message message) {
        Player player;
        if (message == null || (player = GameWorld.myPlayer) == null) {
            return;
        }
        boolean z = message.getBoolean();
        player.countrypowerValue = message.getByte();
        if (z) {
            clearCountryBoss(true);
            UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
        }
    }

    public static void doCountryBossGetScore(Message message) {
        UIObject uIObject;
        if (message == null) {
            return;
        }
        int i = message.getInt();
        if (GameCanvas.countryBoss != null) {
            GameCanvas.countryBoss.nowdevote = i;
            GameCanvas.countryBoss.setStatus(true, 16);
            if (!GameCanvas.countryBoss.doEntryCountryBoss(message) || GameCanvas.countryBoss.countryBossUI == null || (uIObject = GameCanvas.countryBoss.countryBossUI.getUIObject()) == null) {
                return;
            }
            uIObject.setCountryBoss(GameCanvas.countryBoss);
            UIHandler.updateCountryBossUI(GameCanvas.countryBoss.countryBossUI, false);
        }
    }

    public static void clearCountryBoss(boolean z) {
        GameCanvas.countryBoss = null;
        Weather.update((byte) 0);
        if (z && GameCanvas.gStage == 31) {
            WorldMessage.addPromptMsg(GameText.STR_COUNTRYBOSS_QUIT_END);
        } else {
            GameWorld.changeStage(13);
        }
    }

    public String getFirstInfo() {
        return GameText.STR_COUNTRYBOSS_FIRST_INFO;
    }

    public void doAskContinue() {
        Boss bossByIndex;
        String strManageString;
        String strManageString2;
        if (isStatus(8)) {
            UIHandler.alertMessage(GameText.STR_COUNTRYBOSS_FAIL);
            return;
        }
        CountryBoss countryBoss = GameCanvas.countryBoss;
        if (countryBoss == null || (bossByIndex = countryBoss.getBossByIndex(countryBoss.myPos - 1)) == null) {
            return;
        }
        if (isStatus(16)) {
            if (countryBoss.nowdevote > 0) {
                strManageString = Utilities.manageString(GameText.STR_COUNTRYBOSS_GET_SCORE, PowerString.makeColorString(countryBoss.nowdevote + "", 65280));
            } else {
                strManageString = "";
            }
            setStatus(false, 16);
            countryBoss.nowdevote = 0;
        } else {
            strManageString = "";
        }
        if (!bossByIndex.isOver()) {
            strManageString2 = Utilities.manageString(GameText.STR_COUNTRYBOSS_BOSS_ASK, new String[]{strManageString, ((int) bossByIndex.num) + ""});
        } else {
            String sourceInfo = countryBoss.getSourceInfo();
            if (!Tool.isNullText(sourceInfo)) {
                sourceInfo = Utilities.manageString(GameText.STR_COUNTRYBOSS_GET_RESOURCE, sourceInfo);
            }
            strManageString2 = Utilities.manageString(GameText.STR_COUNTRYBOSS_BOSS_OVER_ASK, strManageString + sourceInfo);
        }
        String str = strManageString2;
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        if (!bossByIndex.isOver()) {
            Tool.addChoiceMenu(vector, GameText.STR_COUNTRYBOSS_FIGHT_CONTINUE, vector2, UIHandler.EVENT_ALL_TEAMBOSS_CONTINUE_FIGHT);
        }
        Tool.addChoiceMenu(vector, GameText.getText(GameText.TI_QUIT), vector2, UIHandler.EVENT_ALL_TEAMBOSS_QUIT_FIGHT);
        UIHandler uIHandlerCreateAreaMessageWin = UIHandler.createAreaMessageWin(str, Tool.getStringArrayByVector(vector), vector2, UIAction.getUIActionInstance(), (byte) 54, countryBoss.countryBossUI);
        if (uIHandlerCreateAreaMessageWin != null) {
            uIHandlerCreateAreaMessageWin.setStatusFlag(false, 16);
        }
    }

    public String getSourceInfo() {
        String str;
        if (this.countryIron <= 0) {
            str = "";
        } else {
            str = GameText.STR_COUNTRY_IRON + this.countryIron;
        }
        if (this.countryRock > 0) {
            str = str + " \nĐá" + this.countryRock;
        }
        if (this.countryWood > 0) {
            str = str + " \nGỗ" + this.countryWood;
        }
        if (this.countrymoney1 > 0) {
            str = str + " \nKNB" + this.countrymoney1;
        }
        if (this.countrymoney3 <= 0) {
            return str;
        }
        return str + " \nBạc" + this.countrymoney3;
    }

    public String getBattleResource() {
        return Utilities.manageString(GameText.STR_COUNTRYBOSS_RESOURCE_INFO, new String[]{(this.countryallIron - this.countryIron) + "", this.countryallIron + "", (this.countryallRock - this.countryRock) + "", this.countryallRock + "", (this.countryallWood - this.countryWood) + "", this.countryallWood + "", (this.countryallmoney1 - this.countrymoney1) + "", this.countryallmoney1 + "", (this.countryallmoney3 - this.countrymoney3) + "", this.countryallmoney3 + ""});
    }

    public String getBattleLog() {
        String sourceInfo = getSourceInfo();
        if (!Tool.isNullText(sourceInfo)) {
            sourceInfo = Utilities.manageString(GameText.STR_COUNTRYBOSS_GET_RESOURCE, sourceInfo);
        }
        return Utilities.manageString(GameText.STR_COUNTRYBOSS_BATTLE_LOG, new String[]{getAllBossNum() + "", this.devote + "", sourceInfo});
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

    public static void doCountryBossActivity() {
        Message receiveMsg;
        Message receiveMsg2;
        if (MsgHandler.waitForRequest(new Message(14550)) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            if (UIHandler.waitForTwiceSureUI(GameText.getText(15), receiveMsg.getString(), 3) == 10 && SafeLock.doSafeLockVerify() && MsgHandler.waitForRequest(new Message(14549)) && (receiveMsg2 = MsgHandler.getReceiveMsg()) != null) {
                if (receiveMsg2.getByte() < 0) {
                    UIHandler.alertMessage(receiveMsg2.getString());
                } else {
                    UIHandler.alertMessage(GameText.STR_COUNTRY_BOSS_ACTIVITY_INFO);
                }
            }
        }
    }
}
