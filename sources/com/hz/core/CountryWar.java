package com.hz.core;

import androidx.core.view.PointerIconCompat;
import com.facebook.appevents.AppEventsConstants;
import com.hz.actor.ListPlayer;
import com.hz.actor.Model;
import com.hz.actor.MyPet;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.gui.GContainer;
import com.hz.gui.GWidget;
import com.hz.gui.GWindow;
import com.hz.image.ImageSet;
import com.hz.main.GameCanvas;
import com.hz.main.GameText;
import com.hz.main.GameView;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.SafeLock;
import com.hz.main.WorldMessage;
import com.hz.net.Message;
import com.hz.sprite.GameSprite;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.lang.reflect.Array;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class CountryWar {
    private static final byte ARMY_HALF_MAX = 3;
    public static final int ARMY_LIST_ALL = -2;
    public static final int ARMY_LIST_READY = -1;
    public static final byte BUILD_NUM_MAX = 12;
    private static final byte IMAGESET_ARMY = 6;
    private static final byte IMAGESET_ATTACK_MAKE = 13;
    private static final byte IMAGESET_ATTACK_PALACE = 0;
    private static final byte IMAGESET_ATTACK_VALUE = 9;
    private static final byte IMAGESET_DEFEND_MAKE = 12;
    private static final byte IMAGESET_DEFEND_PALACE = 11;
    private static final byte IMAGESET_DEFEND_VALUE = 10;
    private static final byte IMAGESET_DESTROY = 4;
    private static final byte IMAGESET_ENEMY = 3;
    private static final byte IMAGESET_HP_NO = 8;
    private static final byte IMAGESET_HP_OK = 7;
    private static final byte IMAGESET_NOPASS = 5;
    private static final byte IMAGESET_TOWER = 2;
    private static final byte IMAGESET_WALL = 1;
    private static final int LOCK_TIME = 10000;
    private static final byte ROUND_FIGHT = 2;
    private static final byte ROUND_READY = 1;
    private static final byte SLOTPOS_ATTACK_DOWN_TOWER = 5;
    private static final byte SLOTPOS_ATTACK_DOWN_WALL = 2;
    private static final byte SLOTPOS_ATTACK_MIDDLE_TOWER = 4;
    private static final byte SLOTPOS_ATTACK_PALACE = 0;
    private static final byte SLOTPOS_ATTACK_UP_TOWER = 3;
    private static final byte SLOTPOS_ATTACK_UP_WALL = 1;
    private static final byte SLOTPOS_DEFEND_DOWN_TOWER = 11;
    private static final byte SLOTPOS_DEFEND_DOWN_WALL = 8;
    private static final byte SLOTPOS_DEFEND_MIDDLE_TOWER = 10;
    private static final byte SLOTPOS_DEFEND_PALACE = 6;
    private static final byte SLOTPOS_DEFEND_UP_TOWER = 9;
    private static final byte SLOTPOS_DEFEND_UP_WALL = 7;
    private static final int SYSN_TIME = 5000;
    private static final int WAR_STATE_IS_ATTACK = 2;
    private static final int WAR_STATE_IS_FIGHT_ROUND = 16;
    private static final int WAR_STATE_IS_FIRST_ENTER = 8;
    public static final int WAR_STATE_IS_INIT_SUCCESS = 1;
    private static final int WAR_STATE_IS_LOCK_TIME = 4;
    private static final int WAR_STATE_IS_READY_ROUND = 32;
    private static final int WAR_UI_IS_LOAD_REPORT_LIST = 4096;
    private static final int WAR_UI_IS_LOAD_VIEW_LIST = 2048;
    public byte armyLevel;
    public Vector armyList;
    public Model armySprite;
    public int bookNum;
    public WarBuild[] buildList;
    public Vector command1List;
    public Vector command2List;
    public UIHandler countryWarUI;
    public ImageSet imageSet;
    private boolean isNotViewWar;
    private boolean isTest;
    private long nextSysnTime;
    public Vector reportList;
    private byte round;
    private long roundEndTime;
    private byte roundMax;
    private byte roundState;
    private short soldierAttack;
    private short soldierDefend;
    public Vector sortList;
    public int strength;
    public int strengthMax;
    public Vector viewArmyList;
    private int warState;
    public ImageSet numSet = null;
    public ImageSet numSet2 = null;
    public byte mySlotPos = -1;
    public int[][] drawXY = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 3, 2);
    public int[][] buildXY = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 12, 4);
    int battleStatusCount = 0;

    public static boolean isAttackBuildPos(int i) {
        return i >= 0 && i <= 5;
    }

    public boolean isEnemyBuildPos(int i) {
        boolean zIsWarState = isWarState(2);
        boolean zIsAttackBuildPos = isAttackBuildPos(i);
        if (!zIsWarState || zIsAttackBuildPos) {
            return !zIsWarState && zIsAttackBuildPos;
        }
        return true;
    }

    public static String getBuildName(int i, boolean z) {
        String str;
        switch (i) {
            case 0:
            case 6:
                str = GameText.STR_COUNTRY_PALACE;
                break;
            case 1:
            case 7:
                str = GameText.STR_COUNTRY_UP_WALL;
                break;
            case 2:
            case 8:
                str = GameText.STR_COUNTRY_DOWN_WALL;
                break;
            case 3:
            case 9:
                str = GameText.STR_COUNTRY_UP_TOWER;
                break;
            case 4:
            case 10:
                str = GameText.STR_COUNTRY_MIDDLE_TOWER;
                break;
            case 5:
            case 11:
                str = GameText.STR_COUNTRY_DOWN_TOWER;
                break;
            default:
                str = GameText.STR_COUNTRY_BUILD;
                break;
        }
        if (z) {
            return str.concat(isAttackBuildPos(i) ? GameText.STR_COUNTRY_ATTACK : GameText.STR_COUNTRY_DEFEND);
        }
        return str;
    }

    private void setWarState(int i, boolean z) {
        this.warState = Tool.setBit(z, i, this.warState);
    }

    public boolean isWarState(int i) {
        return Tool.isBit(i, this.warState);
    }

    public void init() {
        setWarState(4, true);
        this.numSet = GameView.getImageSet(PointerIconCompat.TYPE_GRAB);
        this.numSet2 = GameView.getImageSet(PointerIconCompat.TYPE_GRABBING);
        initUI();
        initArmySprite();
    }

    public boolean fromMsg(Message message) {
        try {
            this.isTest = message.getBoolean();
            this.isNotViewWar = message.getBoolean();
            this.roundMax = message.getByte();
            setWarState(2, message.getBoolean());
            int i = message.getByte();
            this.buildList = new WarBuild[i];
            for (byte b = 0; b < i; b = (byte) (b + 1)) {
                byte b2 = message.getByte();
                short s = (short) (message.getByte() & 65535);
                short s2 = (short) (65535 & message.getByte());
                byte b3 = message.getByte();
                WarBuild warBuild = new WarBuild(b2, s, s2);
                warBuild.buildLevel = b3;
                this.buildList[b] = warBuild;
            }
            refreshWar(message);
            byte b4 = message.getByte();
            for (int i2 = 0; i2 < b4; i2++) {
                byte b5 = message.getByte();
                short s3 = (short) (message.getByte() & 65535);
                short s4 = s3 > 0 ? message.getShort() : (short) 0;
                short s5 = (short) (message.getByte() & 65535);
                short s6 = s5 > 0 ? message.getShort() : (short) 0;
                WarBuild buildByPos = getBuildByPos(b5);
                if (buildByPos != null) {
                    buildByPos.power1 = s3;
                    buildByPos.powerValue1 = s4;
                    buildByPos.power2 = s5;
                    buildByPos.powerValue2 = s6;
                }
            }
            setWarState(1, true);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private final boolean initUI() {
        try {
            UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(130);
            this.countryWarUI = uIHandlerCreateUIFromXML;
            UIObject.getUIObj(uIHandlerCreateUIFromXML).setCountryWar(this);
            this.countryWarUI.setDefaultListener();
            this.countryWarUI.show();
            this.imageSet = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 12);
            UIHandler.updateWorldPlayerInfoUI();
            WorldMessage.initWorldShowLocation(this.countryWarUI, false);
            return UIHandler.updateCountryWarUI(this.countryWarUI, true);
        } catch (Exception unused) {
            return false;
        }
    }

    private void initArmySprite() {
        try {
            Player player = GameWorld.myPlayer;
            if (player == null) {
                return;
            }
            GameSprite playerSprite = player.getPlayerSprite();
            Model model = GameWorld.getModel(player.getLeaderID());
            if (model != null && model.getPlayerSprite() != null) {
                playerSprite = model.getPlayerSprite();
            }
            Model model2 = new Model((byte) 3);
            this.armySprite = model2;
            model2.setDir((byte) 0);
            if (!isWarState(2)) {
                this.armySprite.setDir((byte) 1);
            }
            this.armySprite.setPlayerSprite(GameSprite.cloneSprite(playerSprite));
            this.armySprite.setAnimationByDir(false);
        } catch (Exception unused) {
        }
    }

    public void refreshWar(Message message) {
        this.round = message.getByte();
        byte b = message.getByte();
        this.roundState = b;
        if (b == 1) {
            setWarState(32, true);
        } else if (b == 2) {
            setWarState(16, true);
        }
        this.roundEndTime = System.currentTimeMillis() + ((long) message.getInt());
        this.soldierAttack = message.getShort();
        this.soldierDefend = message.getShort();
        this.mySlotPos = message.getByte();
        clearBuildArmyNum();
        byte b2 = message.getByte();
        for (int i = 0; i < b2; i++) {
            byte b3 = message.getByte();
            byte b4 = message.getByte();
            byte b5 = message.getByte();
            WarBuild buildByPos = getBuildByPos(b3);
            if (buildByPos != null) {
                buildByPos.setArmyNum(b4, b5);
            }
        }
        if (this.roundState == 2) {
            setWarState(4, true);
        }
    }

    public boolean isLockTime() {
        return this.roundState == 1 && this.roundEndTime - System.currentTimeMillis() < 10000;
    }

    public void logic(int i) {
        Model model = this.armySprite;
        if (model != null) {
            model.logic();
        }
        if (isLockTime() && isWarState(4)) {
            WorldMessage.addNoticeMsg(GameText.STR_COUNTRY_WAR_NOTICE);
            setWarState(4, false);
        }
        if (!isWarState(8)) {
            UIHandler.alertMessage(GameText.getText(15), getFirstEnterInfo(), 6, true);
            setWarState(8, true);
        }
        if (this.roundState == 2 && isWarState(32)) {
            UIHandler.alertMessage(getRoundReadyToFightInfo());
            setWarState(32, false);
        }
        if (this.roundState == 1 && isWarState(16)) {
            UIHandler.alertMessage(Utilities.manageString(GameText.STR_COUNTRY_WAR_ROUND_REPORT, (this.round - 1) + ""), getRoundFightToReadyInfo(), 6, true);
            setWarState(16, false);
        }
        handleMouse();
        handleKey(i);
        if ((MsgHandler.httpConn == null || !MsgHandler.httpConn.isBusy()) && System.currentTimeMillis() >= this.nextSysnTime) {
            MsgHandler.sendRequest(MsgHandler.createCountryWarUpdate());
            this.nextSysnTime = System.currentTimeMillis() + 5000;
        }
    }

    public boolean handleMouse() {
        GWidget gWidgetSearchPressGWidget;
        if (this.countryWarUI == null) {
            return false;
        }
        int xFromPointer = GameCanvas.getXFromPointer(GameCanvas.pointReleasedFlag);
        int yFromPointer = GameCanvas.getYFromPointer(GameCanvas.pointReleasedFlag);
        if (xFromPointer == -1 || yFromPointer == -1) {
            return false;
        }
        GameView.setPointer(xFromPointer, yFromPointer, 1);
        GContainer frameContainer = this.countryWarUI.getFrameContainer();
        if (frameContainer == null || (gWidgetSearchPressGWidget = frameContainer.searchPressGWidget(xFromPointer, yFromPointer)) == null) {
            return false;
        }
        this.countryWarUI.setActionGWidget(gWidgetSearchPressGWidget);
        UIHandler.setWindowFoucsGWidget(gWidgetSearchPressGWidget);
        this.countryWarUI.notifyLayerAction(0);
        return true;
    }

    public boolean handleKey(int i) {
        UIHandler uIHandler = this.countryWarUI;
        if (uIHandler == null) {
            return false;
        }
        uIHandler.handleKey(i);
        return true;
    }

    public void paint(Graphics graphics) {
        UIHandler uIHandler = this.countryWarUI;
        if (uIHandler != null) {
            uIHandler.draw(graphics);
        }
        Model model = this.armySprite;
        if (model != null && model.getPlayerSprite() != null) {
            byte myPalace = this.mySlotPos;
            if (myPalace < 0 || myPalace >= 12) {
                myPalace = getMyPalace();
            }
            int[] iArr = this.buildXY[myPalace];
            this.armySprite.getPlayerSprite().draw(graphics, iArr[0] + (iArr[2] / 2), iArr[1] + iArr[3]);
        }
        int[] iArr2 = this.drawXY[0];
        int i = iArr2[0];
        int i2 = iArr2[1];
        GameView.drawBorderString(graphics, Utilities.COLOR_BROWN, Utilities.COLOR_GOLD_YELLOW, Utilities.manageString(GameText.STR_COUNTRY_WAR_ROUND_NUM, ((int) this.round) + "/" + ((int) this.roundMax)), i, i2, 20);
        int i3 = i2 + Utilities.FONT_HEIGHT + 1;
        String roundStateStr = getRoundStateStr();
        GameView.drawBorderString(graphics, Utilities.COLOR_BROWN, Utilities.COLOR_GOLD_YELLOW, roundStateStr, i, i3, 20);
        int iStringWidth = i + Utilities.FONT.stringWidth(roundStateStr) + 5;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.roundEndTime;
        if (jCurrentTimeMillis > j) {
            GameView.drawBorderString(graphics, Utilities.COLOR_BROWN, Utilities.COLOR_GOLD_YELLOW, GameText.STR_COUNTRY_WAR_REACH_TIME_WAIT, iStringWidth, i3, 20);
        } else {
            Utilities.drawPlanTimeStype(graphics, j, iStringWidth, i3 + 2, 20, false, GameView.IMG_SET_NUMBER_BATTLE_TIME2);
        }
        int[] iArr3 = this.drawXY[1];
        int i4 = iArr3[0];
        int i5 = iArr3[1];
        GameView.drawImageNumber(graphics, this.numSet, 0, ((int) this.soldierAttack) + "", i4, i5, 0, 20);
        int[] iArr4 = this.drawXY[2];
        int i6 = iArr4[0];
        int i7 = iArr4[1];
        GameView.drawImageNumber(graphics, this.numSet2, 0, ((int) this.soldierDefend) + "", i6, i7, 0, 20);
        paintBuildInfo(graphics);
        if (this.isNotViewWar) {
            return;
        }
        GameView.drawBorderString(graphics, 0, 16776960, GameText.STR_COUNTRY_WAR_VIEW_WAR, GameCanvas.SCREEN_HALF_WIDTH, GameCanvas.SCREEN_HALF_HEIGHT, 17);
    }

    private String getRoundStateStr() {
        String str;
        byte b = this.roundState;
        if (b == 1) {
            str = GameText.STR_COUNTRY_WAR_ROUND_READY;
        } else if (b != 2) {
            str = GameText.STR_COUNTRY_WAR_ROUND_NULL;
        } else {
            str = "Chiến đấu";
        }
        return str.concat(":");
    }

    private void paintBuildInfo(Graphics graphics) {
        byte b;
        if (this.buildList == null || this.imageSet == null) {
            return;
        }
        int i = 0;
        while (true) {
            WarBuild[] warBuildArr = this.buildList;
            if (i >= warBuildArr.length) {
                return;
            }
            WarBuild warBuild = warBuildArr[i];
            if (warBuild != null && (b = warBuild.buildPos) >= 0 && b < this.buildXY.length) {
                if (warBuild.armyNum > 0) {
                    int[] iArr = this.buildXY[b];
                    int i2 = iArr[0] + 5;
                    int i3 = (iArr[1] + ((iArr[3] / 3) * 2)) - 10;
                    int frameWidth = this.imageSet.getFrameWidth(6);
                    int frameHeight = this.imageSet.getFrameHeight(6);
                    int i4 = i3;
                    int i5 = 0;
                    int i6 = i2;
                    while (i5 < warBuild.armyNum) {
                        int i7 = i5;
                        this.imageSet.drawFrame(graphics, 6, i6, i4, 0, 20);
                        i6 += frameWidth - 2;
                        if (i7 == 3) {
                            i4 += frameHeight - 2;
                            i6 = i2;
                        }
                        i5 = i7 + 1;
                    }
                }
                if (warBuild.buildHP > 0) {
                    int[] iArr2 = this.buildXY[b];
                    int i8 = iArr2[0] + iArr2[2];
                    int i9 = iArr2[1];
                    int i10 = i9 + 20;
                    int frameWidth2 = this.imageSet.getFrameWidth(7);
                    int frameHeight2 = this.imageSet.getFrameHeight(7);
                    graphics.setColor(16777215);
                    graphics.drawRect(i8 - 41, i9 + 19, (warBuild.buildHPMax * frameWidth2) + 1, frameHeight2 + 1);
                    int i11 = i8 - 40;
                    for (int i12 = 0; i12 < warBuild.buildHP; i12++) {
                        this.imageSet.drawFrame(graphics, 7, i11, i10, 0, 20);
                        i11 += frameWidth2;
                    }
                }
                if (isAttackBuildPos(b)) {
                    int[] iArr3 = this.buildXY[b];
                    this.imageSet.drawFrame(graphics, 13, iArr3[0], iArr3[1] - 2, 0, 20);
                } else {
                    int[] iArr4 = this.buildXY[b];
                    this.imageSet.drawFrame(graphics, 12, iArr4[0], iArr4[1] - 2, 0, 20);
                }
                if (!isCanPass(b)) {
                    int[] iArr5 = this.buildXY[b];
                    this.imageSet.drawFrame(graphics, 5, (iArr5[0] + (iArr5[2] / 2)) - 5, (iArr5[1] + (iArr5[3] / 2)) - 3, 0, 20);
                }
            }
            i++;
        }
    }

    public static void doEnterWar(boolean z) {
        MsgHandler.waitForRequest(MsgHandler.createCountryWarEnter(z));
    }

    public static void doRefresh(Message message) {
        if (message == null) {
            return;
        }
        byte b = message.getByte();
        if (b < 0) {
            UIHandler.errorMessage(message.getString());
            return;
        }
        CountryWar countryWar = GameCanvas.countryWar;
        if (countryWar == null) {
            return;
        }
        if (b == 1) {
            int i = countryWar.battleStatusCount + 1;
            countryWar.battleStatusCount = i;
            if (i > 3) {
                countryWar.battleStatusCount = 0;
                MsgHandler.waitForRequest(MsgHandler.createWorldDataReflashMsg());
                return;
            }
            return;
        }
        countryWar.battleStatusCount = 0;
        if (b == 2) {
            clearCountryWar(false);
        } else {
            countryWar.refreshWar(message);
        }
    }

    public static void doRoundNotice(Message message) {
        CountryWar countryWar;
        byte b = message.getByte();
        if (b == 1) {
            clearCountryWar(true);
            return;
        }
        if (b == 2) {
            clearCountryWar(true);
            return;
        }
        if (b != 0 || (countryWar = GameCanvas.countryWar) == null) {
            return;
        }
        byte b2 = message.getByte();
        for (int i = 0; i < b2; i++) {
            byte b3 = message.getByte();
            short s = (byte) (message.getByte() & 65535);
            WarBuild buildByPos = countryWar.getBuildByPos(b3);
            if (buildByPos != null) {
                buildByPos.buildHP = s;
            }
        }
        int i2 = message.getInt();
        int i3 = message.getInt();
        Player player = GameWorld.myPlayer;
        if (player != null) {
            player.hp = i2;
            player.mp = i3;
        }
        int i4 = message.getInt();
        if (i4 >= 0) {
            int i5 = message.getInt();
            MyPet myPet = (MyPet) player.getPet();
            if (myPet != null) {
                myPet.hp = i4;
                myPet.mp = i5;
            }
        }
        UIHandler.updateWorldPlayerInfoUI();
        UIHandler.updateCountryWarUI(countryWar.countryWarUI, false);
    }

    public static Object[] doWarArmyList(CountryWar countryWar, int i, int i2, int i3) {
        Message receiveMsg;
        if (!MsgHandler.waitForRequest(MsgHandler.createCountryWarArmyList(i, i2, i3)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        short s = receiveMsg.getShort();
        byte b = receiveMsg.getByte();
        countryWar.armyList = new Vector();
        for (int i4 = 0; i4 < b; i4++) {
            countryWar.armyList.addElement(WarArmy.fromBytes(receiveMsg));
        }
        return new Object[]{countryWar.armyList, new Integer(s)};
    }

    public static void doAddArmy(UIHandler uIHandler, CountryWar countryWar, int i) {
        String opeBuildInfo;
        if (MsgHandler.waitForRequest(MsgHandler.createCountryWarOperArmy(i, GameWorld.getPlayerID()))) {
            if (uIHandler != null) {
                uIHandler.notifyLayerAction(121);
            }
            if (countryWar != null) {
                countryWar.mySlotPos = (byte) i;
            }
            if (countryWar == null) {
                opeBuildInfo = GameText.STR_COUNTRY_WAR_GARRISON;
            } else {
                opeBuildInfo = countryWar.getOpeBuildInfo(i);
            }
            UIHandler.alertMessage(Utilities.manageString(GameText.STR_COUNTRY_WAR_ADD_ARMY_INFO, opeBuildInfo + getBuildName(i, false)));
        }
    }

    public static void doQuitCountryWar(CountryWar countryWar) {
        if (countryWar == null) {
            return;
        }
        if (UIHandler.waitForTwiceSureUI(GameText.STR_COUNTRY_WAR_QUIT, countryWar.isNotViewWar() ? GameText.STR_COUNTRY_WAR_QUIT_ASK : GameText.STR_COUNTRY_WAR_TEST_QUIT_ASK, 3) != 20 && MsgHandler.waitForRequest(MsgHandler.createCountryWarOperArmy(-2, GameWorld.getPlayerID()))) {
            clearCountryWar(false);
        }
    }

    public static void doRemoveArmy(UIHandler uIHandler, WarArmy warArmy) {
        if (SafeLock.doSafeLockVerify() && warArmy != null) {
            if (!isOpeArmy(GameWorld.myPlayer)) {
                UIHandler.alertMessage(GameText.STR_WAR_OPE_ARMY);
                return;
            }
            if (UIHandler.waitForTwiceSureUI(GameText.STR_COUNTRY_WAR_REMOVE_ARMY, Utilities.manageString(GameText.STR_COUNTRY_WAR_REMOVE_ARMY_ASK, warArmy.getLeaderName()), 3) != 20 && MsgHandler.waitForRequest(MsgHandler.createCountryWarOperArmy(-1, warArmy.getArmyID()))) {
                warArmy.setStatus(1, true);
                warArmy.buildPos = (byte) -1;
                if (uIHandler != null) {
                    uIHandler.notifyLayerAction(122);
                }
                UIHandler.alertMessage(GameText.STR_COUNTRY_REMOVE_ARMY_SUCCESS);
            }
        }
    }

    public static void doDeleteArmy(UIHandler uIHandler, WarArmy warArmy) {
        if (SafeLock.doSafeLockVerify() && warArmy != null) {
            if (!isOpeArmy(GameWorld.myPlayer)) {
                UIHandler.alertMessage(GameText.STR_WAR_OPE_ARMY);
                return;
            }
            if (UIHandler.waitForTwiceSureUI("Kích khỏi quân đội", Utilities.manageString(GameText.STR_COUNTRY_WAR_DEL_ARMY_ASK, warArmy.getLeaderName()), 3) != 20 && MsgHandler.waitForRequest(MsgHandler.createCountryWarOperArmy(-3, warArmy.getArmyID()))) {
                warArmy.setStatus(1, true);
                if (uIHandler != null) {
                    uIHandler.notifyLayerAction(122);
                }
                UIHandler.alertMessage(GameText.STR_COUNTRY_WAR_DEL_ARMY_SUCCESS);
            }
        }
    }

    public static void doInsertArmy(UIHandler uIHandler, int i, WarArmy warArmy) {
        if (SafeLock.doSafeLockVerify() && warArmy != null) {
            if (!isOpeArmy(GameWorld.myPlayer)) {
                UIHandler.alertMessage(GameText.STR_WAR_OPE_ARMY);
                return;
            }
            if (MsgHandler.waitForRequest(MsgHandler.createCountryWarOperArmy(i, warArmy.getArmyID()))) {
                warArmy.setStatus(1, true);
                warArmy.buildPos = (byte) i;
                if (uIHandler != null) {
                    uIHandler.notifyLayerAction(122);
                }
                UIHandler.alertMessage(GameText.STR_COUNTRY_INSERT_ARMY_SUCCESS);
            }
        }
    }

    public static boolean doCommandList(CountryWar countryWar) {
        Message receiveMsg;
        if (countryWar == null || !MsgHandler.waitForRequest(MsgHandler.createCountryWarCommandList()) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        countryWar.armyLevel = receiveMsg.getByte();
        countryWar.bookNum = receiveMsg.getInt();
        countryWar.strength = receiveMsg.getInt();
        countryWar.strengthMax = receiveMsg.getInt();
        short s = (short) (receiveMsg.getByte() & 65535);
        countryWar.command1List = new Vector();
        for (int i = 0; i < s; i++) {
            countryWar.command1List.addElement(WarCommand.formBytes(receiveMsg));
        }
        short s2 = (short) (receiveMsg.getByte() & 65535);
        countryWar.command2List = new Vector();
        for (int i2 = 0; i2 < s2; i2++) {
            countryWar.command2List.addElement(WarCommand.formBytes(receiveMsg));
        }
        return true;
    }

    public static boolean doUseCommand(WarCommand warCommand) {
        Message receiveMsg;
        if (!SafeLock.doSafeLockVerify() || warCommand == null || !MsgHandler.waitForRequest(MsgHandler.createCountryWarUseCommand(warCommand.did)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        if (receiveMsg.getByte() < 0) {
            UIHandler.errorMessage(receiveMsg.getString());
            return false;
        }
        UIHandler.alertMessage(Utilities.manageString(GameText.STR_COUNTRY_USE_COMMAND_SUCCESS, warCommand.getNameInfo()));
        return true;
    }

    public static void doGetViewArmyList(CountryWar countryWar) {
        Message receiveMsg;
        if (countryWar == null || countryWar.isWarState(2048)) {
            return;
        }
        countryWar.setWarState(2048, true);
        countryWar.viewArmyList = new Vector();
        if (MsgHandler.waitForRequest(MsgHandler.createWarBattleList()) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            byte b = receiveMsg.getByte();
            for (int i = 0; i < b; i++) {
                byte b2 = receiveMsg.getByte();
                if (b2 > 0) {
                    byte b3 = receiveMsg.getByte();
                    int i2 = receiveMsg.getInt();
                    String string = receiveMsg.getString();
                    WarArmy warArmy = new WarArmy();
                    warArmy.armyPlayerNum = b2;
                    warArmy.buildPos = b3;
                    warArmy.leader = new Model(i2, string);
                    countryWar.viewArmyList.addElement(warArmy);
                }
            }
        }
    }

    public static void doGetReportList(CountryWar countryWar) {
        Message receiveMsg;
        if (countryWar == null || countryWar.isWarState(4096)) {
            return;
        }
        countryWar.setWarState(4096, true);
        if (MsgHandler.waitForRequest(MsgHandler.createWarTextInfo(-1)) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            countryWar.reportList = new Vector();
            byte b = receiveMsg.getByte();
            for (int i = 0; i < b; i++) {
                byte b2 = receiveMsg.getByte();
                byte b3 = receiveMsg.getByte();
                countryWar.reportList.addElement(Utilities.manageString(GameText.STR_COUNTRY_REPORT_LIST_ROUND, ((int) b2) + ""));
                for (int i2 = 0; i2 < b3; i2++) {
                    countryWar.reportList.addElement(receiveMsg.getString());
                }
            }
        }
    }

    public byte getMyPalace() {
        return isWarState(2) ? (byte) 0 : (byte) 6;
    }

    public boolean isReadyRound() {
        return this.roundState == 1;
    }

    public void clearWarStatusParam() {
        this.viewArmyList = null;
        setWarState(2048, false);
        this.reportList = null;
        setWarState(4096, false);
    }

    public void clearBuildArmyNum() {
        if (this.buildList == null) {
            return;
        }
        int i = 0;
        while (true) {
            WarBuild[] warBuildArr = this.buildList;
            if (i >= warBuildArr.length) {
                return;
            }
            WarBuild warBuild = warBuildArr[i];
            if (warBuild != null) {
                warBuild.clearArmyNum();
            }
            i++;
        }
    }

    public boolean isNotViewWar() {
        return this.isNotViewWar;
    }

    public boolean isCanPass(int i) {
        if (getBuildByPos(i) == null) {
            return false;
        }
        if (i == 0) {
            return isCanPass(new int[]{1, 2});
        }
        if (i == 1) {
            return isCanPass(new int[]{3, 4});
        }
        if (i == 2) {
            return isCanPass(new int[]{5, 4});
        }
        if (i == 6) {
            return isCanPass(new int[]{7, 8});
        }
        if (i == 7) {
            return isCanPass(new int[]{9, 10});
        }
        if (i != 8) {
            return true;
        }
        return isCanPass(new int[]{11, 10});
    }

    public boolean isCanPass(int[] iArr) {
        for (int i : iArr) {
            WarBuild buildByPos = getBuildByPos(i);
            if (buildByPos != null && buildByPos.isDestroy()) {
                return true;
            }
        }
        return false;
    }

    public int getBuildIcon(int i) {
        WarBuild buildByPos = getBuildByPos(i);
        if (buildByPos == null || buildByPos.isDestroy()) {
            return 4;
        }
        if (i == 0) {
            return 0;
        }
        if (i == 6) {
            return 11;
        }
        switch (i) {
            case 1:
            case 2:
            case 7:
            case 8:
                return 1;
            case 3:
            case 4:
            case 5:
                return 3;
            case 6:
            default:
                return 4;
            case 9:
            case 10:
            case 11:
                return 2;
        }
    }

    public WarBuild getBuildByPos(int i) {
        int i2 = 0;
        while (true) {
            WarBuild[] warBuildArr = this.buildList;
            if (i2 >= warBuildArr.length) {
                return null;
            }
            WarBuild warBuild = warBuildArr[i2];
            if (warBuild != null && warBuild.buildPos == i) {
                return warBuild;
            }
            i2++;
        }
    }

    public WarArmy getArmyByList(int i) {
        Vector vector = this.armyList;
        if (vector == null || vector.isEmpty() || i < 0 || i >= this.armyList.size()) {
            return null;
        }
        return (WarArmy) this.armyList.elementAt(i);
    }

    public ListPlayer getSortListPlayer(int i) {
        Vector vector = this.sortList;
        if (vector == null || vector.isEmpty() || i < 0 || i >= this.sortList.size()) {
            return null;
        }
        return (ListPlayer) this.sortList.elementAt(i);
    }

    public String getRoundReadyToFightInfo() {
        return GameText.STR_COUNTRY_ROUND_READY_TO_FIGHT;
    }

    public String getRoundFightToReadyInfo() {
        StringBuffer stringBuffer = new StringBuffer(GameText.STR_COUNTRY_ROUND_TO_FIGHT_INFO);
        stringBuffer.append("Điểm binh lực   " + ((int) this.soldierAttack) + "   :   " + ((int) this.soldierDefend) + "\n");
        stringBuffer.append("Hoàng Cung   " + getBuildHP(0) + "   :   " + getBuildHP(6) + "\n");
        stringBuffer.append(" Tường Thành Trên   " + getBuildHP(1) + "   :   " + getBuildHP(7) + "\n");
        stringBuffer.append("Tường Thành Dưới   " + getBuildHP(2) + "   :   " + getBuildHP(8) + "\n");
        stringBuffer.append(" Tiễn Tháp Trên    " + getBuildHP(3) + "   :   " + getBuildHP(9) + "\n");
        stringBuffer.append(" Tiễn Tháp Giữa    " + getBuildHP(4) + "   :   " + getBuildHP(10) + "\n");
        stringBuffer.append(" Tiễn Tháp Dưới   " + getBuildHP(5) + "   :   " + getBuildHP(11) + "\n");
        return stringBuffer.toString();
    }

    public String getFirstEnterInfo() {
        String str;
        if (isWarState(2)) {
            str = GameText.STR_COUNTRY_FIRST_ENTER_INFO;
        } else {
            str = "Điều kiện thắng ( Đạt 1 trong các điều kiện）: \n1. Trong 10 hiệp công hạm được hoàng cung đối phương \n2.Trong 10 hiệp khiến điểm binh lực của đối phương giảm là 0\n3. Trong 10 hiệp Hoàng Cung của ta không bị hạ \n\n";
        }
        return str + GameText.STR_COUNTRY_FIRST_ENTER_INFO3;
    }

    public String getOpeBuildInfo(int i) {
        return isEnemyBuildPos(i) ? GameText.STR_COUNTRY_WAR_ASSAULT : GameText.STR_COUNTRY_WAR_GARRISON;
    }

    public String getBuildHP(int i) {
        WarBuild buildByPos = getBuildByPos(i);
        if (buildByPos != null) {
            return buildByPos.getHPInfo();
        }
        return AppEventsConstants.EVENT_PARAM_VALUE_NO;
    }

    public static void doUIOpeTouchBuild(UIHandler uIHandler, CountryWar countryWar, int i) {
        if (countryWar == null) {
            return;
        }
        if (!countryWar.isCanPass(i)) {
            UIHandler.alertMessage(Utilities.manageString(GameText.STR_COUNTRY_WAR_OPEN_TOUCH_BUILD, countryWar.getOpeBuildInfo(i) + getBuildName(i, false)));
            return;
        }
        if (countryWar.isReadyRound()) {
            UIHandler.createWarBuildInfo(uIHandler, countryWar, i);
        } else {
            UIHandler.createCountryWarStatusUI(countryWar);
        }
    }

    public static void clearCountryWar(boolean z) {
        GameCanvas.countryWar = null;
        if (z && GameCanvas.gStage == 31) {
            WorldMessage.addPromptMsg(GameText.STR_COUNTRY_WAR_END);
        } else {
            GameWorld.changeStage(13);
        }
    }

    public static int getWindowBuildPos(GWindow gWindow) {
        if (gWindow == null || gWindow.focusWidget == null) {
            return -1;
        }
        return gWindow.focusWidget.getEventType() - 1;
    }

    public static boolean isOpeArmy(Player player) {
        byte countryRank;
        return player != null && (countryRank = player.getCountryRank()) >= 1 && countryRank <= 4;
    }

    public static boolean isOpeCommand(Player player) {
        if (player == null) {
            return false;
        }
        byte countryRank = player.getCountryRank();
        return countryRank == 1 || countryRank == 3;
    }
}
