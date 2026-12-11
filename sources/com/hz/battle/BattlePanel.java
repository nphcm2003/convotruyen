package com.hz.battle;

import com.hz.actor.Monster;
import com.hz.actor.MyPet;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.core.Buffer;
import com.hz.core.Define;
import com.hz.core.Item;
import com.hz.core.MessageFrame;
import com.hz.core.PlayerBag;
import com.hz.core.Skill;
import com.hz.gui.GContainer;
import com.hz.gui.GIcon;
import com.hz.gui.GLabel;
import com.hz.gui.GLinePanel;
import com.hz.gui.GWidget;
import com.hz.gui.GWindow;
import com.hz.image.ImageSet;
import com.hz.main.Control;
import com.hz.main.GameCanvas;
import com.hz.main.GameForm;
import com.hz.main.GameText;
import com.hz.main.GameView;
import com.hz.main.GameWorld;
import com.hz.main.WorldMessage;
import com.hz.main.WorldPanel;
import com.hz.sprite.GameSprite;
import com.hz.string.PowerString;
import com.hz.ui.UIHandler;
import com.hz.ui.UIListener;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class BattlePanel implements UIListener {
    public static final int CURSOR_OFFSET_Y = 50;
    public static final byte ICON_ATTACK = 0;
    public static final byte ICON_AUTO = 3;
    public static final byte ICON_ESCAPE = 5;
    public static final byte ICON_ITEM = 2;
    public static final byte ICON_SAY = 6;
    public static final byte ICON_SKILL = 1;
    public static final byte ICON_STATUS = 4;
    public static final byte ORDER_ATTACK = 1;
    public static final byte ORDER_AUTO = 4;
    public static final byte ORDER_ESCAPE = 6;
    public static final byte ORDER_INFO = 5;
    public static final byte ORDER_ITEM = 3;
    public static final byte ORDER_NONE = -1;
    public static final byte ORDER_SKILL = 2;
    Battle battle;
    BattleAniEngine battleAni;
    byte cursor;
    GameSprite hlightSprite;
    UIHandler orderPanelUI;
    Player orderPet;
    Player orderPlayer;
    UIHandler orderPopUI;
    Item petSelectItem;
    Skill petSelectSkill;
    Item selectItem;
    Skill selectSkill;
    TargetSelectPanel targetSelectPanel;
    Vector planVector = new Vector();
    byte orderIndex = -1;
    byte petOrderIndex = -1;
    boolean isOrderInit = false;
    boolean isEnable = true;
    GameSprite cusorSprite = GameSprite.createBattleEffSprite(GameSprite.SPRITE_CURSOR);

    private void handlerMouseDragged() {
    }

    private void handlerMousePressed() {
    }

    protected void gotoPopMenu() {
    }

    public void processPopMenu(UIHandler uIHandler, int i) {
    }

    private final void addBattleMenu(Vector vector, GWindow gWindow, GContainer gContainer, int i, byte b, int i2, int i3) {
        if (vector != null) {
            vector.addElement(new Integer(i));
        }
        GContainer gContainer2 = (GContainer) gContainer.getClone();
        GIcon gIcon = (GIcon) gContainer2.getJavaChildByEvent(22);
        if (gIcon != null) {
            gIcon.setIconIndex(i);
        }
        GIcon gIcon2 = (GIcon) gContainer2.getJavaChildByEvent(23);
        if (gIcon2 != null) {
            gIcon2.setIconIndex(b);
        }
        GLabel gLabel = (GLabel) gContainer2.getJavaChildByEvent(24);
        if (gLabel != null) {
            if (i2 == 148 || i2 == 149 || i2 == 158) {
                gLabel.setW(gContainer2.getMinW());
                gLabel.setPos(0, gLabel.getY());
                gLabel.anchor = 3;
            }
            gLabel.setText(GameText.getText(i2));
        }
        gContainer2.setEventType(i3);
        gWindow.add(gContainer2);
    }

    public void gotoBattleMenu() {
        GContainer gContainer;
        if (this.orderPopUI == null) {
            return;
        }
        cleanTargetSelect();
        GWindow gWindow = (GWindow) this.orderPopUI.getGWidgetByEventType(20);
        if (gWindow == null || (gContainer = (GContainer) this.orderPopUI.getGWidgetByEventType(21)) == null) {
            return;
        }
        gWindow.clear();
        gWindow.setMinHeight(0);
        Vector vector = new Vector();
        addBattleMenu(vector, gWindow, gContainer, 0, (byte) 0, 89, 2);
        addBattleMenu(vector, gWindow, gContainer, 1, (byte) 1, 90, 3);
        if (!isPetRound()) {
            addBattleMenu(vector, gWindow, gContainer, 2, (byte) 2, 91, 4);
        }
        addBattleMenu(vector, gWindow, gContainer, 3, (byte) 4, 93, 10);
        if (!isPetRound()) {
            addBattleMenu(vector, gWindow, gContainer, 5, (byte) 5, 94, 7);
        }
        addBattleMenu(vector, gWindow, gContainer, 4, (byte) -1, 34, 8);
        addBattleMenu(vector, gWindow, gContainer, 6, (byte) 6, 151, 9);
        if (this.battleAni.isTag(16)) {
            if (isPetAuto()) {
                addBattleMenu(vector, gWindow, gContainer, -1, (byte) -1, GameText.TI_PET_HAND, UIHandler.EVENT_ALL_INFO_PET_ORDER_HAND);
            } else {
                addBattleMenu(vector, gWindow, gContainer, -1, (byte) -1, GameText.TI_PET_AUTO, UIHandler.EVENT_ALL_INFO_PET_ORDER_AUTO);
            }
        }
        if (!isPetRound()) {
            addBattleMenu(vector, gWindow, gContainer, -1, (byte) -1, GameText.TI_AUTO_FIGHT, 6);
        }
        int[] iArr = new int[vector.size()];
        for (int i = 0; i < vector.size(); i++) {
            iArr[i] = ((Integer) vector.elementAt(i)).intValue();
        }
        gWindow.setHotKeyTable(iArr);
        gWindow.setCatchHotKey(true);
        gWindow.setFirstFocus();
        this.orderPopUI.show();
        UIHandler.closeAllUI();
        UIHandler.addUI(this.orderPopUI);
        setAttackMenuGuide2();
    }

    private void addPlan(byte b, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        this.battle.setPlan(b, bArr);
        this.planVector.addElement(bArr);
    }

    public void cleanPlanVector() {
        this.planVector.removeAllElements();
    }

    public boolean isRomoteReady() {
        BattleAniEngine battleAniEngine;
        if (this.planVector == null || (battleAniEngine = this.battleAni) == null || this.battle == null || this.orderPlayer == null) {
            return false;
        }
        return this.planVector.size() >= (battleAniEngine.isTag(16) ? 2 : 1);
    }

    public byte[] getPlanData(int i) {
        if (Tool.isArrayIndexOutOfBounds(i, this.planVector)) {
            return null;
        }
        return (byte[]) this.planVector.elementAt(i);
    }

    void setOrderIndex(byte b) {
        if (isPetRound()) {
            this.petOrderIndex = b;
        } else {
            this.orderIndex = b;
        }
    }

    protected byte getOrderIndex() {
        if (isPetRound()) {
            return this.petOrderIndex;
        }
        return this.orderIndex;
    }

    void setOrderInit(boolean z) {
        this.isOrderInit = z;
    }

    boolean isOrderInit() {
        return this.isOrderInit;
    }

    void setPetRound(boolean z) {
        this.battleAni.setTag(32, z);
        UIHandler uIHandler = this.orderPanelUI;
        if (uIHandler == null) {
            return;
        }
        boolean z2 = !z;
        GWidget gWidgetByEventType = uIHandler.getGWidgetByEventType(4);
        if (gWidgetByEventType != null) {
            gWidgetByEventType.setShow(z2);
        }
        GWidget gWidgetByEventType2 = this.orderPanelUI.getGWidgetByEventType(6);
        if (gWidgetByEventType2 != null) {
            gWidgetByEventType2.setShow(z2);
        }
        GWidget gWidgetByEventType3 = this.orderPanelUI.getGWidgetByEventType(7);
        if (gWidgetByEventType3 != null) {
            gWidgetByEventType3.setShow(z2);
        }
    }

    boolean isPetRound() {
        return this.battleAni.isTag(32);
    }

    boolean isReady() {
        Player player;
        if (this.battle.getType() == 0) {
            BattleAniEngine battleAniEngine = this.battleAni;
            if (battleAniEngine == null || this.battle == null || this.orderPlayer == null) {
                return true;
            }
            boolean zIsTag = battleAniEngine.isTag(16);
            if (this.battle.getPlanData(this.orderPlayer.position) == null) {
                return false;
            }
            return (zIsTag && ((player = this.orderPet) == null || this.battle.getPlanData(player.position) == null)) ? false : true;
        }
        return isRomoteReady();
    }

    boolean isPetAuto() {
        Player player = this.orderPlayer;
        if (player == null) {
            return false;
        }
        return player.isSettingBit(1024);
    }

    private void setFoucsGWidgetToOrder(int i) {
        GWidget gWidgetByEventType;
        GWindow parentWindow;
        if (this.orderPanelUI == null) {
            return;
        }
        int i2 = 2;
        if (i != 1) {
            if (i == 2) {
                i2 = 3;
            } else if (i != 3) {
                setOrderIndex((byte) 1);
            } else {
                i2 = 4;
            }
        }
        if (i2 < 0 || (gWidgetByEventType = this.orderPanelUI.getGWidgetByEventType(i2)) == null || (parentWindow = gWidgetByEventType.getParentWindow()) == null) {
            return;
        }
        parentWindow.setFocus(gWidgetByEventType);
    }

    private void initAttackOrder() {
        setFoucsGWidgetToOrder(1);
        Player orderPlayer = getOrderPlayer();
        if (orderPlayer == null) {
            return;
        }
        setCursor((byte) (orderPlayer.position >= 20 ? 0 : 20));
        changeOrder((byte) 1);
    }

    private final void updatePlayerHpMpInfo() {
        Player player = this.orderPlayer;
        if (player == null) {
            return;
        }
        player.hpDisplay = player.hp;
        Player player2 = this.orderPlayer;
        player2.mpDisplay = player2.mp;
        Player player3 = this.orderPet;
        if (player3 != null) {
            player3.hpDisplay = player3.hp;
            Player player4 = this.orderPet;
            player4.mpDisplay = player4.mp;
        }
        this.battleAni.updateBattlePlayerInfo((byte) 1);
    }

    private final void setAttackTargetGuide() {
        BattleAniEngine battleAniEngine;
        int posData;
        int posData2;
        if (this.targetSelectPanel == null || (battleAniEngine = this.battleAni) == null || !battleAniEngine.isTag(1024)) {
            return;
        }
        this.battleAni.setTag(1024, false);
        for (int i = 0; i < 34; i++) {
            Player playerByPos = this.battle.getPlayerByPos(i);
            if (playerByPos != null && playerByPos.battleSprite != null && playerByPos.getType() == 2) {
                short position = this.battleAni.getPosition(i, 0);
                short position2 = this.battleAni.getPosition(i, 1);
                if (Battle.isLeftSide(i)) {
                    posData = this.battleAni.getPosData(2) + 30;
                    posData2 = this.battleAni.getPosData(0);
                } else {
                    posData = this.battleAni.getPosData(3) + 30;
                    posData2 = this.battleAni.getPosData(1);
                }
                int i2 = position2 - posData2;
                GameWorld.guideFrame = new MessageFrame(1);
                GameWorld.guideFrame.doUpdateGuide("Nhấn vào đâyTấn công mục tiêu", position, i2, 4);
                GameWorld.setGuideRect(position - (posData / 2), i2, posData, posData2);
                GameWorld.setGuide(6);
                return;
            }
        }
    }

    private final void setAttackMenuGuide1() {
        GWidget gWidgetByEventType;
        BattleAniEngine battleAniEngine = this.battleAni;
        if (battleAniEngine == null || this.orderPanelUI == null || !battleAniEngine.isTag(512) || (gWidgetByEventType = this.orderPanelUI.getGWidgetByEventType(2)) == null) {
            return;
        }
        GameWorld.guideFrame = new MessageFrame(1);
        GameWorld.guideFrame.doUpdateGuide("Nhấn vào đâyChọn tấn công", gWidgetByEventType.getXX() + (gWidgetByEventType.getW() / 2), gWidgetByEventType.getYY() + 5, 4);
        GameWorld.setGuideRect(gWidgetByEventType.getXX(), gWidgetByEventType.getYY(), gWidgetByEventType.getW(), gWidgetByEventType.getH());
        GameWorld.setGuide(5);
    }

    private final void setAttackMenuGuide2() {
        GWindow gWindow;
        GWidget javaChildByEvent;
        BattleAniEngine battleAniEngine = this.battleAni;
        if (battleAniEngine == null || this.orderPopUI == null || !battleAniEngine.isTag(512) || (gWindow = (GWindow) this.orderPopUI.getGWidgetByEventType(20)) == null || (javaChildByEvent = gWindow.getJavaChildByEvent(2)) == null) {
            return;
        }
        GameWorld.guideFrame = new MessageFrame(1);
        GameWorld.guideFrame.doUpdateGuide("Nhấn vào đâyChọn tấn công", javaChildByEvent.getXX() + (javaChildByEvent.getW() / 2), javaChildByEvent.getYY() + 5, 4);
        GameWorld.setGuideRect(javaChildByEvent.getXX(), javaChildByEvent.getYY(), javaChildByEvent.getW(), javaChildByEvent.getH());
        GameWorld.setGuide(5);
    }

    public void initRoundStartOrder() {
        if (isOrderInit()) {
            return;
        }
        setOrderInit(true);
        checkSkipAnimeGWidgetShow(false);
        if (this.battleAni.isTag(4096)) {
            doAutoFight();
            return;
        }
        setAttackMenuGuide1();
        updatePlayerHpMpInfo();
        BattleAniEngine battleAniEngine = this.battleAni;
        if (battleAniEngine != null && battleAniEngine.isTag(2048)) {
            checkBackGWidgetShow(false);
            return;
        }
        if (!this.battle.isValidBattlePlayer(this.orderPlayer) && this.battle.isValidBattlePlayer(this.orderPet)) {
            Player player = this.orderPlayer;
            if (player != null && this.battle.getPlanData(player.position) == null) {
                addPlan(this.orderPlayer.position, getBattlePlanData((byte) 0));
            }
            setPetRound(true);
        }
        if (this.orderPopUI != null) {
            gotoBattleMenu();
            return;
        }
        if (getOrderIndex() == -1) {
            initAttackOrder();
            return;
        }
        byte orderIndex = getOrderIndex();
        if (orderIndex == 3) {
            initAttackOrder();
            return;
        }
        setFoucsGWidgetToOrder(orderIndex);
        this.targetSelectPanel = getTargetSelectPanel();
        if (isCursorEnable()) {
            return;
        }
        initAttackOrder();
    }

    protected void setOrderPet(Player player) {
        this.orderPet = player;
    }

    protected Player getOrderPlayer() {
        if (isPetRound()) {
            return this.orderPet;
        }
        return this.orderPlayer;
    }

    protected Player getMyPlayer() {
        return this.orderPlayer;
    }

    protected void setSelectSkill(Skill skill) {
        if (isPetRound()) {
            this.petSelectSkill = skill;
        } else {
            this.selectSkill = skill;
        }
    }

    protected Skill getSelectSkill() {
        if (isPetRound()) {
            return this.petSelectSkill;
        }
        return this.selectSkill;
    }

    protected void setSelectItem(Item item) {
        if (isPetRound()) {
            this.petSelectItem = item;
        } else {
            this.selectItem = item;
        }
    }

    protected Item getSelectItem() {
        if (isPetRound()) {
            return this.petSelectItem;
        }
        return this.selectItem;
    }

    public void setCursor(byte b) {
        this.cursor = b;
    }

    public byte getCursor() {
        return this.cursor;
    }

    public boolean isCursorEnable() {
        return this.isEnable;
    }

    public void setCursorEnable(boolean z) {
        this.isEnable = z;
        GameSprite gameSprite = this.cusorSprite;
        if (gameSprite == null) {
            return;
        }
        if (z) {
            gameSprite.setCurAnimation(0, -1);
        } else {
            gameSprite.setCurAnimation(3, -1);
        }
    }

    public BattlePanel(BattleAniEngine battleAniEngine) {
        this.battleAni = battleAniEngine;
        this.battle = battleAniEngine.getBattle();
        setCursorEnable(true);
        this.hlightSprite = GameSprite.createBattleEffSprite(GameSprite.SPRITE_HLIGHT);
        UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(100);
        this.orderPanelUI = uIHandlerCreateUIFromXML;
        if (uIHandlerCreateUIFromXML != null) {
            uIHandlerCreateUIFromXML.setListener(this);
            this.orderPanelUI.show();
        }
        WorldMessage.initWorldShowLocation(this.orderPanelUI, false);
        initOrderPopUI();
        if (GameWorld.TAG_IS_AUTO_FIGHT_FLAG) {
            this.battleAni.setTag(4096, true);
            updateAutoFightText(true);
            UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
        }
        this.orderPlayer = GameWorld.myPlayer;
    }

    private final void checkBackGWidgetShow(boolean z) {
        GWidget gWidgetByEventType;
        UIHandler uIHandler = this.orderPanelUI;
        if (uIHandler == null || (gWidgetByEventType = uIHandler.getGWidgetByEventType(12)) == null) {
            return;
        }
        gWidgetByEventType.setShow(z);
    }

    private final void checkSkipAnimeGWidgetShow(boolean z) {
        UIHandler uIHandler = this.orderPanelUI;
        if (uIHandler == null) {
            return;
        }
        GWidget gWidgetByEventType = uIHandler.getGWidgetByEventType(UIHandler.EVENT_ALL_INFO_SKIP_ANIME);
        if (gWidgetByEventType != null) {
            gWidgetByEventType.setShow(z);
        }
        GWidget gWidgetByEventType2 = this.orderPanelUI.getGWidgetByEventType(UIHandler.EVENT_ALL_VIEW_WORLD_DEL_AUTO_FIRE);
        if (gWidgetByEventType2 != null) {
            if (this.battleAni.isTag(2048)) {
                gWidgetByEventType2.setShow(false);
            } else {
                gWidgetByEventType2.setShow(GameWorld.TAG_IS_AUTO_FIGHT_FLAG);
            }
        }
    }

    private final void updateAutoFightText(boolean z) {
        GWidget gWidgetByEventType;
        GWidget gWidgetByEventType2;
        UIHandler uIHandler = this.orderPanelUI;
        if (uIHandler == null || (gWidgetByEventType = uIHandler.getGWidgetByEventType(UIHandler.EVENT_ALL_INFO_SKIP_ANIME)) == null || !(gWidgetByEventType instanceof GLabel) || (gWidgetByEventType2 = this.orderPanelUI.getGWidgetByEventType(UIHandler.EVENT_ALL_VIEW_WORLD_DEL_AUTO_FIRE)) == null) {
            return;
        }
        if (this.battleAni.isTag(2048)) {
            gWidgetByEventType2.setShow(false);
        } else {
            gWidgetByEventType2.setShow(GameWorld.TAG_IS_AUTO_FIGHT_FLAG);
        }
    }

    protected void setSeeBattleGwidgetShow(boolean z) {
        GWidget gWidgetByEventType;
        UIHandler uIHandler = this.orderPanelUI;
        if (uIHandler == null) {
            return;
        }
        GWidget gWidgetByEventType2 = uIHandler.getGWidgetByEventType(UIHandler.EVENT_ALL_QUIT_BATTLE_SEE);
        if (gWidgetByEventType2 != null) {
            gWidgetByEventType2.setShow(z);
        }
        if (!this.battleAni.isTag(128) || (gWidgetByEventType = this.orderPanelUI.getGWidgetByEventType(10)) == null) {
            return;
        }
        gWidgetByEventType.setShow(z);
    }

    protected void checkPetGWidgetShow() {
        BattleAniEngine battleAniEngine = this.battleAni;
        if (battleAniEngine == null || this.orderPlayer == null || this.orderPanelUI == null) {
            return;
        }
        boolean zIsTag = battleAniEngine.isTag(16);
        boolean zIsPetAuto = isPetAuto();
        GWidget gWidgetByEventType = this.orderPanelUI.getGWidgetByEventType(UIHandler.EVENT_ALL_INFO_PET_ORDER_AUTO);
        if (gWidgetByEventType != null) {
            if (zIsTag) {
                gWidgetByEventType.setShow(!zIsPetAuto);
            } else {
                gWidgetByEventType.setShow(false);
            }
        }
        GWidget gWidgetByEventType2 = this.orderPanelUI.getGWidgetByEventType(UIHandler.EVENT_ALL_INFO_PET_ORDER_HAND);
        if (gWidgetByEventType2 != null) {
            if (zIsTag) {
                gWidgetByEventType2.setShow(zIsPetAuto);
            } else {
                gWidgetByEventType2.setShow(false);
            }
        }
    }

    private final void initOrderPopUI() {
        GContainer frameContainer;
        UIHandler uIHandler = this.orderPanelUI;
        if (uIHandler == null || (frameContainer = uIHandler.getFrameContainer()) == null || frameContainer.getEventType() != 13) {
            return;
        }
        this.battleAni.setTag(128, true);
        UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(101);
        this.orderPopUI = uIHandlerCreateUIFromXML;
        if (uIHandlerCreateUIFromXML == null) {
            return;
        }
        uIHandlerCreateUIFromXML.setListener(this);
        this.orderPopUI.setInnerUIHandler(this.orderPanelUI);
    }

    public void paint(Graphics graphics) {
        UIHandler uIHandler = this.orderPanelUI;
        if (uIHandler != null) {
            uIHandler.draw(graphics);
        }
        drawCursor(graphics);
    }

    public void drawHLights(Graphics graphics) {
        byte[] targetPos;
        TargetSelectPanel targetSelectPanel = this.targetSelectPanel;
        if (targetSelectPanel == null || (targetPos = targetSelectPanel.getTargetPos()) == null || this.hlightSprite == null) {
            return;
        }
        for (byte b : targetPos) {
            this.hlightSprite.draw(graphics, this.battleAni.getPosition(b, 0), this.battleAni.getPosition(b, 1) - 3);
        }
    }

    public void drawCursor(Graphics graphics) {
        int i;
        int i2;
        int i3;
        if (this.targetSelectPanel == null) {
            return;
        }
        byte cursor = getCursor();
        short position = this.battleAni.getPosition(cursor, 0);
        short position2 = this.battleAni.getPosition(cursor, 1);
        this.cusorSprite.draw(graphics, position, position2 - 50);
        if (getOrderIndex() == 5) {
            drawInfoMsg(graphics, cursor);
            return;
        }
        drawCurMsg(graphics, cursor, position, position2, true, false);
        if (this.battleAni.isTag(128)) {
            i2 = GameCanvas.SCREEN_HALF_WIDTH;
            i3 = GameCanvas.SCREEN_HEIGHT;
            i = 33;
        } else {
            GWidget gWidgetByEventType = this.orderPanelUI.getGWidgetByEventType(1);
            int h = gWidgetByEventType != null ? gWidgetByEventType.getH() : 60;
            i = 40;
            i2 = GameCanvas.SCREEN_WIDTH;
            i3 = GameCanvas.SCREEN_HEIGHT - h;
        }
        byte orderIndex = getOrderIndex();
        if (orderIndex == 1) {
            GameView.drawSimpleBorderString(graphics, 2824454, 16556291, GameText.STR_BATTLE_PANEL_ORDER_ATTACK, i2, i3, i);
            return;
        }
        if (orderIndex == 2) {
            Skill selectSkill = getSelectSkill();
            GameView.drawSimpleBorderString(graphics, 2824454, 16556291, Utilities.manageString(GameText.STR_BATTLE_PANEL_ORDER_SKILL, selectSkill != null ? selectSkill.name : ""), i2, i3, i);
        } else {
            if (orderIndex != 3) {
                return;
            }
            Item selectItem = getSelectItem();
            GameView.drawSimpleBorderString(graphics, 2824454, 16556291, Utilities.manageString(GameText.STR_BATTLE_PANEL_ORDER_ITEM, selectItem != null ? selectItem.name : ""), i2, i3, i);
        }
    }

    private final void drawInfoMsg(Graphics graphics, int i) {
        int i2 = 0;
        while (i2 < this.battle.playerList.length) {
            drawCurMsg(graphics, i2, this.battleAni.getPosition(i2, 0), this.battleAni.getPosition(i2, 1), i2 == i, true);
            i2++;
        }
    }

    private final void drawCurMsg(Graphics graphics, int i, int i2, int i3, boolean z, boolean z2) {
        Player playerByPos = this.battle.getPlayerByPos(i);
        if (playerByPos == null || playerByPos.isBattleStatus(1L)) {
            return;
        }
        int frameWidth = i2 - 15;
        int i4 = i3 - 3;
        if (playerByPos.hp > 0) {
            drawBattleBar(graphics, frameWidth, i4, 16765737, playerByPos.hp, playerByPos.get(29));
            if (z2) {
                ImageSet imageSet = this.battleAni.buffSet;
                if (imageSet == null) {
                    return;
                }
                int i5 = 0;
                int frameHeight = (i4 - imageSet.getFrameHeight(0)) - 1;
                int i6 = 0;
                for (int i7 = 1; i7 <= 32; i7++) {
                    if (i7 != 25 && i7 != 26 && playerByPos.isBattleStatus(Define.getBufferBitValue(i7))) {
                        if (Define.getBufferType(i7) == 25) {
                            i5++;
                        } else {
                            i6++;
                        }
                    }
                }
                if (i5 > 0) {
                    imageSet.drawFrame(graphics, 20, i2 - 8, frameHeight, 0, 33);
                    frameWidth += imageSet.getFrameWidth(20);
                }
                if (i6 > 0) {
                    imageSet.drawFrame(graphics, 21, frameWidth + 7, frameHeight, 0, 33);
                }
            }
        }
        if (z) {
            GameView.drawBorderString(graphics, 30320, 13757398, playerByPos.getName(), i2, i3 + 2, 17);
        }
    }

    public static void drawBattleBar(Graphics graphics, int i, int i2, int i3, int i4, int i5) {
        graphics.setColor(15917285);
        graphics.fillRect(i, i2, 30, 7);
        graphics.setColor(4063534);
        graphics.fillRect(i + 1, i2 + 1, 28, 5);
        int i6 = i + 2;
        int i7 = i2 + 2;
        long j = (((long) 26) * ((long) i4)) / ((long) i5);
        if (i4 > 0 && j == 0) {
            j = 1;
        }
        graphics.setColor(9519695);
        graphics.fillRect(i6, i7, 26, 3);
        graphics.setColor(i3);
        graphics.fillRect(i6, i7, (int) j, 3);
    }

    private void handlerMouseReleased() {
        TargetSelectPanel targetSelectPanel;
        int xFromPointer = GameCanvas.getXFromPointer(GameCanvas.pointReleasedFlag);
        int yFromPointer = GameCanvas.getYFromPointer(GameCanvas.pointReleasedFlag);
        if (xFromPointer == -1 || yFromPointer == -1 || handleOrderPanelMouse(xFromPointer, yFromPointer) || (targetSelectPanel = this.targetSelectPanel) == null) {
            return;
        }
        targetSelectPanel.handlerMouse(xFromPointer, yFromPointer);
    }

    private final boolean handleOrderPanelMouse(int i, int i2) {
        GContainer frameContainer;
        GWidget gWidgetSearchPressGWidget;
        UIHandler uIHandler = this.orderPanelUI;
        if (uIHandler == null || (frameContainer = uIHandler.getFrameContainer()) == null || (gWidgetSearchPressGWidget = frameContainer.searchPressGWidget(i, i2)) == null) {
            return false;
        }
        this.orderPanelUI.setActionGWidget(gWidgetSearchPressGWidget);
        this.orderPanelUI.notifyLayerAction(0);
        return true;
    }

    public void handlerMouse() {
        handlerMousePressed();
        handlerMouseDragged();
        handlerMouseReleased();
    }

    public void logicAnimePlaying(int i) {
        handlerMouse();
        if (i != -7) {
            if (i != -6) {
                if (i == 35) {
                    doBattleChat();
                    return;
                } else if (i != 42) {
                    if (i != 53) {
                        return;
                    }
                    doMenuAction(null, UIHandler.EVENT_ALL_VIEW_WORLD_DEL_AUTO_FIRE);
                    return;
                }
            }
            doBattleChatRoom();
            return;
        }
        doMenuAction(null, UIHandler.EVENT_ALL_INFO_SKIP_ANIME);
    }

    public void logicBattleSee(int i) {
        initRoundStartOrder();
        TargetSelectPanel targetSelectPanel = this.targetSelectPanel;
        if (targetSelectPanel != null && i != 0) {
            targetSelectPanel.handleKey(i);
        } else if (i == 53) {
            gotoPopMenu();
        } else {
            logicRemoteWaiting(i);
            logicTargetSelect();
        }
    }

    public void logicRemoteWaiting(int i) {
        handlerMouse();
        if (i != -6) {
            if (i == 35) {
                doBattleChat();
                return;
            } else if (i != 42) {
                return;
            }
        }
        doBattleChatRoom();
    }

    private final boolean isRemoteWaitting() {
        if (this.battle.isValidBattlePlayer(this.orderPlayer)) {
            return false;
        }
        return this.orderPet == null || isPetAuto() || !this.battle.isValidBattlePlayer(this.orderPet);
    }

    public int selectAutoFightTarget(Player player) {
        Battle battle = this.battle;
        int i = 0;
        if (battle == null) {
            return 0;
        }
        int leftPosNum = battle.getLeftPosNum();
        if (Battle.isLeftSide(player.position)) {
            i = 20;
            leftPosNum = 34;
        }
        for (int i2 = i; i2 < leftPosNum; i2++) {
            if (this.battle.isValidBattlePlayer(this.battle.getPlayerByPos(i2))) {
                return i2;
            }
        }
        return i;
    }

    private final void doAutoFight() {
        Player player;
        if (this.battleAni.isTag(1) && !this.battle.isRemoteWaiting()) {
            if (this.battle.getType() != 0 || this.battle.isValidBattlePlayer(this.orderPlayer)) {
                if (this.battle.getPlanData(this.orderPlayer.position) == null) {
                    if (!this.battle.isValidBattlePlayer(this.orderPlayer)) {
                        addPlan(this.orderPlayer.position, getBattlePlanData((byte) 0));
                    } else if (!isUseSkillInitiative(this.orderPlayer)) {
                        setCursor((byte) selectAutoFightTarget(this.orderPlayer));
                        addPlan(this.orderPlayer.position, getBattlePlanData((byte) 1));
                    }
                }
                if (this.battleAni.isTag(16) && (player = this.orderPet) != null && this.battle.getPlanData(player.position) == null && !isUseSkillInitiative(this.orderPet)) {
                    addPlan(this.orderPet.position, getBattlePlanData((byte) 0));
                }
                updatePlayerHpMpInfo();
                doPlanData();
            }
        }
    }

    private final boolean isUseSkillInitiative(Player player) {
        Skill skillByID;
        if (player == null || (skillByID = player.getSkillByID(player.autoSkillID_Initiative)) == null || !Skill.isCanUse(player, skillByID, null)) {
            return false;
        }
        byte cursor = getCursor();
        setCursor((byte) this.battle.searchAICursor(player, skillByID.area, true));
        addPlan(player.position, getBattlePlanData((byte) 2, (short) skillByID.id));
        setCursor(cursor);
        return true;
    }

    public void logic(int i) {
        Player player;
        if (this.battle.getType() == 0) {
            if (this.battle.getPlanTime() <= 0) {
                if (this.battle.getPlanData(this.orderPlayer.position) == null) {
                    addPlan(this.orderPlayer.position, getBattlePlanData((byte) 0));
                }
                if (this.battleAni.isTag(16) && (player = this.orderPet) != null && this.battle.getPlanData(player.position) == null) {
                    addPlan(this.orderPet.position, getBattlePlanData((byte) 0));
                }
                updatePlayerHpMpInfo();
                doPlanData();
                return;
            }
        } else if (isRemoteWaitting()) {
            updatePlayerHpMpInfo();
            this.battle.setRemoteWaiting(true);
            return;
        }
        initRoundStartOrder();
        handlerMouse();
        handleKey(i);
        logicTargetSelect();
    }

    private final void logicTargetSelect() {
        GameSprite gameSprite = this.cusorSprite;
        if (gameSprite != null) {
            gameSprite.action();
        }
        GameSprite gameSprite2 = this.hlightSprite;
        if (gameSprite2 != null) {
            gameSprite2.action();
        }
        TargetSelectPanel targetSelectPanel = this.targetSelectPanel;
        if (targetSelectPanel != null) {
            targetSelectPanel.logic();
            if (this.targetSelectPanel.isFinshSelect()) {
                byte[] targetPos = this.targetSelectPanel.getTargetPos();
                if (getOrderIndex() == 5) {
                    doViewPlayerInfo(targetPos);
                    this.targetSelectPanel.setFinshSelect(false);
                } else {
                    doOrderAction(getOrderIndex(), targetPos);
                }
            }
        }
    }

    private final void handleKey(int i) {
        TargetSelectPanel targetSelectPanel = this.targetSelectPanel;
        if (targetSelectPanel != null) {
            targetSelectPanel.handleKey(i);
        } else if (i == -6) {
            gotoBattleMenu();
        } else {
            if (i != 35) {
                return;
            }
            doBattleChat();
        }
    }

    public void changeOrder(byte b) {
        setOrderIndex(b);
        cleanTargetSelect();
        byte orderIndex = getOrderIndex();
        if (orderIndex == 1) {
            this.targetSelectPanel = getTargetSelectPanel();
            setAttackTargetGuide();
        } else if (orderIndex == 2) {
            initSkillListPanel();
        } else if (orderIndex == 3) {
            initItemListPanel();
        } else {
            if (orderIndex != 5) {
                return;
            }
            this.targetSelectPanel = getTargetSelectPanel();
        }
    }

    public void doViewPlayerInfo(byte[] bArr) {
        Player playerByPos;
        if (bArr == null || bArr.length <= 0 || (playerByPos = this.battle.getPlayerByPos(bArr[0])) == null) {
            return;
        }
        UIHandler.alertMessage(GameText.STR_PLAYER_INFO, getPlayerDesc(playerByPos), 6, (byte) 0, false);
    }

    public byte[] getBattlePlanData(byte b) {
        return getBattlePlanData(b, (short) -1);
    }

    public byte[] getBattlePlanData(byte b, short s) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(b);
            if (b == 1) {
                dataOutputStream.writeByte(getCursor());
            } else if (b == 2) {
                dataOutputStream.writeByte(getCursor());
                if (s > 0) {
                    dataOutputStream.writeShort(s);
                } else {
                    dataOutputStream.writeShort(getSelectSkill().id);
                }
            } else if (b == 3) {
                dataOutputStream.writeByte(getCursor());
                dataOutputStream.writeByte(getSelectItem().slotPos);
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Exception unused) {
            return null;
        } finally {
            Tool.safeCloseOutputStream(byteArrayOutputStream);
            Tool.safeCloseOutputStream(dataOutputStream);
        }
    }

    public Vector getSequenceList() {
        try {
            Vector vector = new Vector();
            if (this.battle.resultControlList == null) {
                return vector;
            }
            Vector vector2 = null;
            byte b = 0;
            for (int i = 0; i < this.battle.resultControlList.size(); i++) {
                Control control = (Control) this.battle.resultControlList.elementAt(i);
                if (control != null) {
                    byte b2 = control.byte0;
                    int i2 = control.counter;
                    switch (control.type) {
                        case 31:
                        case 32:
                            if (!Battle.isSameSide(b, b2)) {
                                vector2 = new Vector();
                                vector.addElement(vector2);
                            }
                            break;
                        case 33:
                            if (Battle.isEffectStatus(i2, 16) || Battle.isEffectStatus(i2, 512)) {
                                vector2 = new Vector();
                                vector.addElement(vector2);
                            }
                            break;
                    }
                    if (vector2 == null) {
                        Vector vector3 = new Vector();
                        vector.addElement(vector3);
                        vector2 = vector3;
                    }
                    vector2.addElement(control);
                    b = b2;
                }
            }
            cleanTargetSelect();
            UIHandler.closeAllUI();
            setOrderInit(false);
            setPetRound(false);
            if (this.battle.getType() != 0) {
                cleanPlanVector();
            }
            checkSkipAnimeGWidgetShow(true);
            return vector;
        } catch (Exception unused) {
            return null;
        }
    }

    public void doBattleRoundLogic() {
        this.battle.logicRound();
        this.battleAni.makeBattleAni();
    }

    public void doOrderAction(byte b, byte[] bArr) {
        byte[] battlePlanData;
        Player orderPlayer = getOrderPlayer();
        if (orderPlayer == null) {
            return;
        }
        if (b == 1) {
            battlePlanData = getBattlePlanData((byte) 1);
        } else if (b == 2) {
            battlePlanData = getBattlePlanData((byte) 2);
        } else if (b == 3) {
            battlePlanData = getBattlePlanData((byte) 3);
            if (battlePlanData != null) {
                removeBagUseItem(b);
            }
        } else {
            battlePlanData = b != 6 ? null : getBattlePlanData((byte) 4);
        }
        addPlan(orderPlayer.position, battlePlanData);
        if (!isPetRound() && this.orderPet != null) {
            if (b == 6 || isPetAuto() || !this.battle.isValidBattlePlayer(this.orderPet)) {
                if (!isUseSkillInitiative(this.orderPet)) {
                    addPlan(this.orderPet.position, getBattlePlanData((byte) 0));
                }
            } else {
                setPetRound(true);
            }
        }
        doPlanData();
    }

    private final void removeBagUseItem(byte b) {
        Player myPlayer;
        PlayerBag playerBag;
        Item selectItem;
        if (b != 3 || (myPlayer = getMyPlayer()) == null || this.battle.getType() == 0 || (playerBag = myPlayer.bag) == null || (selectItem = getSelectItem()) == null) {
            return;
        }
        playerBag.removeBagItemByPos(selectItem.slotPos, 1);
    }

    private final void doPlanData() {
        cleanTargetSelect();
        if (isReady()) {
            setPetRound(false);
            if (this.battle.getType() == 0) {
                doBattleRoundLogic();
            } else {
                this.battle.setRemoteWaiting(true);
            }
            Player player = this.orderPlayer;
            if (player != null) {
                this.battle.clearPlan(player.position);
            }
            Player player2 = this.orderPet;
            if (player2 != null) {
                this.battle.clearPlan(player2.position);
            }
        }
        UIHandler.closeAllUI();
        setOrderInit(false);
    }

    private void initItemListPanel() {
        Player myPlayer = getMyPlayer();
        if (myPlayer == null || myPlayer.bag == null) {
            return;
        }
        Vector canUseItemList = myPlayer.bag.getCanUseItemList(2);
        if (canUseItemList == null || canUseItemList.size() == 0) {
            UIHandler.alertMessage(GameText.STR_BATTLE_ITEM_USE_NULL, GameText.STR_BATTLE_ITEM_USE_NULL_INFO, false);
            return;
        }
        String[] itemNameInfo = GameWorld.getItemNameInfo(canUseItemList, false);
        int[] iArr = new int[canUseItemList.size()];
        for (int i = 0; i < canUseItemList.size(); i++) {
            if (i == 0) {
                iArr[i] = 0;
            } else if (i == 1) {
                iArr[i] = 1;
            } else if (i == 2) {
                iArr[i] = 2;
            } else if (i == 3) {
                iArr[i] = 3;
            } else if (i == 4) {
                iArr[i] = 5;
            } else {
                iArr[i] = -1;
            }
        }
        Item item = (Item) canUseItemList.elementAt(0);
        UIHandler uIHandlerCreateAreaMessageWin = UIHandler.createAreaMessageWin(item != null ? item.getDesc(null) : null, itemNameInfo, canUseItemList, iArr, this, (byte) -1, null);
        if (uIHandlerCreateAreaMessageWin != null) {
            uIHandlerCreateAreaMessageWin.setShowLastLayer(false);
            uIHandlerCreateAreaMessageWin.setInnerUIHandler(this.orderPanelUI);
        }
        checkBackGWidgetShow(true);
    }

    private void initSkillListPanel() {
        Player orderPlayer = getOrderPlayer();
        if (orderPlayer == null) {
            return;
        }
        Vector skillListByType = Player.getSkillListByType(orderPlayer.skillList, (byte) 3);
        if (skillListByType == null || skillListByType.size() == 0) {
            UIHandler.alertMessage(GameText.getText(15), GameText.getText(41), false);
            return;
        }
        String[] strArr = new String[skillListByType.size()];
        int[] iArr = new int[skillListByType.size()];
        String desc = null;
        for (int i = 0; i < skillListByType.size(); i++) {
            Skill skill = (Skill) skillListByType.elementAt(i);
            if (skill != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(skill.name);
                sb.append("(");
                sb.append(Utilities.manageString(GameText.getText(177), ((int) skill.level) + ""));
                sb.append(")");
                strArr[i] = sb.toString();
                StringBuffer stringBuffer = new StringBuffer();
                if (!Skill.isCanUse(orderPlayer, skill, stringBuffer)) {
                    strArr[i] = strArr[i] + "(" + stringBuffer.toString() + ")";
                }
                if (i == 0) {
                    iArr[i] = 0;
                } else if (i == 1) {
                    iArr[i] = 1;
                } else if (i == 2) {
                    iArr[i] = 2;
                } else if (i == 3) {
                    iArr[i] = 3;
                } else if (i == 4) {
                    iArr[i] = 5;
                } else {
                    iArr[i] = -1;
                }
                if (desc == null) {
                    desc = skill.getDesc(false);
                }
            }
        }
        UIHandler uIHandlerCreateAreaMessageWin = UIHandler.createAreaMessageWin(desc, strArr, skillListByType, iArr, this, (byte) -1, null);
        if (uIHandlerCreateAreaMessageWin != null) {
            uIHandlerCreateAreaMessageWin.setShowLastLayer(false);
            uIHandlerCreateAreaMessageWin.setInnerUIHandler(this.orderPanelUI);
        }
        checkBackGWidgetShow(true);
    }

    private TargetSelectPanel getTargetSelectPanel() {
        TargetSelectPanel targetSelectPanel;
        byte orderIndex = getOrderIndex();
        if (orderIndex != 1) {
            targetSelectPanel = null;
            if (orderIndex == 2) {
                Skill selectSkill = getSelectSkill();
                if (selectSkill == null) {
                    return null;
                }
                targetSelectPanel = new TargetSelectPanel(this, selectSkill.area);
                targetSelectPanel.setSelectSkill(selectSkill);
            } else if (orderIndex == 3) {
                Item selectItem = getSelectItem();
                if (selectItem == null) {
                    return null;
                }
                targetSelectPanel = new TargetSelectPanel(this, selectItem.area);
                targetSelectPanel.setSelectItem(selectItem);
            } else if (orderIndex == 5) {
                targetSelectPanel = new TargetSelectPanel(this, (byte) 0);
            }
        } else {
            targetSelectPanel = new TargetSelectPanel(this, (byte) 0);
        }
        if (targetSelectPanel != null) {
            targetSelectPanel.init();
            checkBackGWidgetShow(true);
            UIHandler.closeAllUI();
        }
        return targetSelectPanel;
    }

    public void cleanTargetSelect() {
        setCursorEnable(true);
        this.targetSelectPanel = null;
        checkBackGWidgetShow(false);
    }

    public void processOrderPopPanel(UIHandler uIHandler, int i) {
        GWindow gWindowByEventType;
        GWidget gWidget;
        GLabel gLabel;
        if (i != 0 || (gWindowByEventType = uIHandler.getGWindowByEventType(20)) == null || (gWidget = gWindowByEventType.focusWidget) == null) {
            return;
        }
        int eventType = gWidget.getEventType();
        doMenuAction(uIHandler, eventType);
        if ((eventType == 934 || eventType == 940) && (gWidget instanceof GLinePanel) && (gLabel = (GLabel) ((GLinePanel) gWidget).getJavaChildByEvent(24)) != null) {
            gLabel.setText(GameText.getText(isPetAuto() ? GameText.TI_PET_HAND : GameText.TI_PET_AUTO));
        }
    }

    private void processOrderPanel(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (i == 0 && (actionGWidget = uIHandler.getActionGWidget()) != null) {
            GWindow parentWindow = actionGWidget.getParentWindow();
            if (parentWindow != null) {
                parentWindow.setFocus(actionGWidget);
            }
            int eventType = actionGWidget.getEventType();
            if (eventType != 9) {
                UIHandler.closeAllUI();
            }
            doMenuAction(uIHandler, eventType);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final boolean doMenuAction(UIHandler uIHandler, int i) {
        TargetSelectPanel targetSelectPanel;
        if (!this.battleAni.isTag(2048)) {
            if (this.battle.isRemoteWaiting() && i != 9 && i != 8 && i != 933) {
                return false;
            }
            if (!this.battleAni.isTag(1) && i != 9 && i != 8 && i != 932 && i != 11319) {
                return false;
            }
        } else if (i != 9 && i != 8 && i != 959 && i != 10 && i != 932) {
            cleanTargetSelect();
            return false;
        }
        if (i == 2) {
            if (this.battleAni.isTag(512)) {
                this.battleAni.setTag(512, false);
                this.battleAni.setTag(1024, true);
                changeOrder((byte) 1);
                return true;
            }
            if (getOrderIndex() == 1 && isCursorEnable() && (targetSelectPanel = this.targetSelectPanel) != null) {
                targetSelectPanel.setFinshSelect(true);
                return true;
            }
            changeOrder((byte) 1);
        } else if (i == 3) {
            changeOrder((byte) 2);
        } else if (i == 4) {
            if (isPetRound()) {
                UIHandler.alertMessage(GameText.getText(15), GameText.STR_BATTLE_ITEM_PET_CANNOT_USE, false);
                return false;
            }
            changeOrder((byte) 3);
        } else if (i == 12) {
            gotoBattleMenu();
        } else if (i == 932) {
            this.battleAni.closePlayerAnimation();
            checkSkipAnimeGWidgetShow(false);
        } else if (i == 934 || i == 940) {
            doChangePetAutoHand();
        } else if (i == 959) {
            this.battleAni.doBattleSeeExit();
        } else if (i != 11319) {
            switch (i) {
                case 6:
                    if (!this.battleAni.isTag(4096)) {
                        GameWorld.TAG_IS_AUTO_FIGHT_FLAG = true;
                        this.battleAni.setTag(4096, true);
                        updateAutoFightText(true);
                        doAutoFight();
                    }
                    break;
                case 7:
                    if (isPetRound()) {
                        UIHandler.alertMessage(GameText.getText(15), GameText.STR_BATTLE_PET_ESCAPE, false);
                        return false;
                    }
                    doOrderAction((byte) 6, null);
                    setOrderIndex((byte) -1);
                    break;
                    break;
                case 8:
                    doBattleChatRoom();
                    break;
                case 9:
                    doBattleChat();
                    break;
                case 10:
                    changeOrder((byte) 5);
                    break;
            }
        } else if (this.battleAni.isTag(4096)) {
            this.battleAni.setTag(4096, false);
            GameWorld.TAG_IS_AUTO_FIGHT_FLAG = false;
            updateAutoFightText(false);
            UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
        }
        return true;
    }

    protected void doChangePetAutoHand() {
        if (this.orderPlayer == null) {
            return;
        }
        boolean zIsPetAuto = isPetAuto();
        this.orderPlayer.clearSettingBit(1024);
        if (!zIsPetAuto) {
            this.orderPlayer.setSettingBit(1024);
        }
        checkPetGWidgetShow();
        if (isPetRound() && isPetAuto() && this.orderPet != null && !this.battle.isRemoteWaiting() && this.battleAni.isTag(1)) {
            if (!isUseSkillInitiative(this.orderPet)) {
                addPlan(this.orderPet.position, getBattlePlanData((byte) 0));
            }
            doPlanData();
        }
    }

    public void doBattleChatRoom() {
        Player myPlayer = getMyPlayer();
        if (myPlayer == null) {
            return;
        }
        UIHandler.createChatMsgUI(myPlayer.isPlayerTeam() ? 4 : -1);
    }

    public void doBattleChat() {
        Player myPlayer = getMyPlayer();
        if (myPlayer == null) {
            return;
        }
        if (myPlayer.isPlayerTeam()) {
            GameForm.createChatForm(4, false);
        } else {
            GameForm.createChatForm(-1, false);
        }
    }

    private void processInfoList(UIHandler uIHandler, int i) {
        Vector vector;
        Object objElementAt;
        String desc;
        GWindow gWindow = (GWindow) uIHandler.getGWidgetByEventType(2);
        if (gWindow == null || (vector = (Vector) gWindow.getObj()) == null || (objElementAt = vector.elementAt(gWindow.focusIndex)) == null) {
            return;
        }
        if (i == 4 || i == 5) {
            if (objElementAt instanceof Skill) {
                gWindow.oldFocusIndex = gWindow.focusIndex;
                desc = ((Skill) objElementAt).getDesc(false);
            } else if (!(objElementAt instanceof Item)) {
                desc = "";
            } else {
                gWindow.oldFocusIndex = gWindow.focusIndex;
                desc = ((Item) objElementAt).getDesc(null);
            }
            UIHandler.updateAreaMessageTextAreaInfo(uIHandler, desc);
            return;
        }
        if (i != 0) {
            return;
        }
        if (objElementAt instanceof Skill) {
            Skill skill = (Skill) objElementAt;
            if (gWindow.focusIndex == gWindow.oldFocusIndex) {
                StringBuffer stringBuffer = new StringBuffer();
                if (!Skill.isCanUse(getOrderPlayer(), skill, stringBuffer)) {
                    UIHandler.alertMessage(GameText.getText(14), stringBuffer.toString(), true);
                    return;
                }
                setSelectSkill(skill);
                this.targetSelectPanel = getTargetSelectPanel();
                uIHandler.close();
                return;
            }
            uIHandler.notifyLayerAction(4);
            return;
        }
        if (objElementAt instanceof Item) {
            Item item = (Item) objElementAt;
            if (gWindow.focusIndex == gWindow.oldFocusIndex) {
                setSelectItem(item);
                this.targetSelectPanel = getTargetSelectPanel();
                uIHandler.close();
                return;
            }
            uIHandler.notifyLayerAction(4);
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
            return;
        }
        if (type == 16) {
            processPopMenu(uIHandler, i);
        } else if (type == 100) {
            processOrderPanel(uIHandler, i);
        } else {
            if (type != 101) {
                return;
            }
            processOrderPopPanel(uIHandler, i);
        }
    }

    @Override // com.hz.ui.UIListener
    public void processLayerClose(UIHandler uIHandler) {
        uIHandler.close();
    }

    public String getPlayerDesc(Player player) {
        StringBuffer stringBuffer = new StringBuffer();
        StringBuilder sb = new StringBuilder();
        sb.append(player.getName());
        sb.append("(");
        sb.append(Utilities.manageString(GameText.getText(177), ((int) player.getLevel()) + ""));
        sb.append(")\n");
        stringBuffer.append(sb.toString());
        stringBuffer.append(GameText.STR_PLAYER_HP + player.get(2) + "/" + player.get(29) + "  ");
        stringBuffer.append(GameText.STR_PLAYER_MP + player.get(3) + "/" + player.get(30) + "\n");
        StringBuilder sb2 = new StringBuilder("Hộ thuẫn miễn thương:");
        sb2.append(player.keepout_atk_time);
        sb2.append("\n");
        stringBuffer.append(sb2.toString());
        stringBuffer.append(getPlayerBufferMsg(player));
        if (player.formationSkill != null) {
            stringBuffer.append(player.formationSkill.getFormationInfo());
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    private final String getPlayerBufferMsg(Player player) {
        boolean z;
        if (player == null) {
            return "";
        }
        String str = "";
        String str2 = str;
        for (int i = 1; i <= 32; i++) {
            if (i != 25 && i != 26 && player.isBattleStatus(Define.getBufferBitValue(i))) {
                int bufferImageIndex = BattleAniEngine.getBufferImageIndex(i);
                if (player instanceof Monster) {
                    Monster monster = (Monster) player;
                    if (monster.bornStatus == 0 || !monster.isBornStatus(Define.getBufferBitValue(i))) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = false;
                }
                if (player instanceof MyPet) {
                    MyPet myPet = (MyPet) player;
                    if (myPet.bornStatus != 0 && myPet.isBornStatus(Define.getBufferBitValue(i))) {
                        z = true;
                    }
                }
                if (z) {
                    str2 = str2 + getBufferdescInfo(bufferImageIndex, i) + "\n";
                } else {
                    str = str + getBufferdescInfo(bufferImageIndex, i) + "\n";
                }
            }
        }
        if (!str.trim().equals("")) {
            str = "Trạng thái \n" + str;
        }
        if (!str2.trim().equals("")) {
            str2 = "Trạng thái bẩm sinh \n" + str2;
        }
        return str + str2;
    }

    public static String getBufferdescInfo(int i, int i2) {
        String str = "" + PowerString.makeIconString(10, i);
        if (Define.getBufferType(i2) == 25) {
            return str + PowerString.makeColorString("(" + Define.getBufferString(i2) + ")", 65280);
        }
        return str + PowerString.makeColorString("(" + Define.getBufferString(i2) + ")", 16711680);
    }

    private final String getPlayerBufferDebugMsg(Player player) {
        StringBuffer stringBuffer = new StringBuffer();
        if (player != null && player.battleBufferList != null) {
            if (player.battleBufferList.size() > 0) {
                stringBuffer.append("====[Buffer列表]====\n");
            }
            for (int i = 0; i < player.battleBufferList.size(); i++) {
                Buffer buffer = (Buffer) player.battleBufferList.elementAt(i);
                if (buffer != null) {
                    String string = buffer.toString();
                    if (Define.getBufferType(buffer.getStatus()) == 25) {
                        stringBuffer.append(PowerString.makeColorString(string, 65280) + "\n");
                    } else {
                        stringBuffer.append(PowerString.makeColorString(string, 16711680) + "\n");
                    }
                }
            }
            for (int i2 = 1; i2 <= 32; i2++) {
                if (player.isBattleStatus(Define.getBufferBitValue(i2)) && !isBuffer(player, i2)) {
                    stringBuffer.append("错误状态： " + Define.getBufferString(i2) + "\n");
                }
            }
        }
        if (player instanceof Monster) {
            Monster monster = (Monster) player;
            if (monster.bornStatus != 0) {
                stringBuffer.append("====[怪物bornStatus]====\n");
                for (int i3 = 1; i3 <= 32; i3++) {
                    if (monster.isBornStatus(Define.getBufferBitValue(i3))) {
                        if (Define.getBufferType(i3) == 26) {
                            stringBuffer.append("天生免疫:" + Define.getBufferString(i3) + "\n");
                        } else {
                            stringBuffer.append("天生获得:" + Define.getBufferString(i3) + "\n");
                        }
                    }
                }
            }
        }
        return stringBuffer.toString();
    }

    private static final boolean isBuffer(Player player, int i) {
        if (player == null) {
            return false;
        }
        for (int i2 = 0; i2 < player.battleBufferList.size(); i2++) {
            Buffer buffer = (Buffer) player.battleBufferList.elementAt(i2);
            if (buffer != null && buffer.getStatus() == i) {
                return true;
            }
        }
        return false;
    }
}
