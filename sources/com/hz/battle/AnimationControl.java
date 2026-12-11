package com.hz.battle;

import com.hz.actor.Monster;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.core.Define;
import com.hz.main.Control;
import com.hz.main.GameCanvas;
import com.hz.main.GameView;
import com.hz.main.GameWorld;
import com.hz.sprite.GameSprite;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import kotlin.UShort;

/* JADX INFO: loaded from: classes2.dex */
public class AnimationControl {
    public static final byte BAR_HEIGHT = 7;
    public static final byte BAR_HEIGHT_HALF = 3;
    public static final byte BAR_WIDTH = 30;
    public static final byte BAR_WIDTH_HALF = 15;
    public static final byte BATTLE_CONTROL_DO_ATTACK = 8;
    public static final byte BATTLE_CONTROL_ESCAPE = 2;
    public static final byte BATTLE_CONTROL_HPMP_UPDATE = 10;
    public static final byte BATTLE_CONTROL_MOVE = 7;
    public static final byte BATTLE_CONTROL_NONE = 0;
    public static final byte BATTLE_CONTROL_NUM_EFFECT = 3;
    public static final byte BATTLE_CONTROL_PLAYER_ANIMATION = 5;
    public static final byte BATTLE_CONTROL_PLAYER_SHAKE = 4;
    public static final byte BATTLE_CONTROL_SKILL = 1;
    public static final byte BATTLE_CONTROL_VISIBLE = 6;
    public static final int HURT_SHAKE_TIME = 6;
    public static final int MAX_SKILL_MOVE_COUNT = 15;
    Player actorPlayer;
    public Control aniControl;
    int baseX;
    int baseY;
    public BattleAniEngine battleBelong;
    int counter;
    public byte[] datas;
    private Vector effectControlList;
    public Object obj;
    private Vector selfControlList;
    public AnimationControl[] subControls;
    byte type;
    public int subControlIndex = 0;
    int delayTime = -1;
    protected boolean isDone = false;

    public AnimationControl(BattleAniEngine battleAniEngine, byte b) {
        this.battleBelong = battleAniEngine;
        this.type = b;
    }

    public void setDelay(int i) {
        this.delayTime = i;
    }

    public void excetePlayerVisible() {
        Player player = this.actorPlayer;
        if (player != null && player.battleSprite != null) {
            this.actorPlayer.battleSprite.setSpriteVisible(true);
        }
        done();
    }

    private void executePlayerEscape() {
        Control control;
        Player player;
        if (this.battleBelong == null || (control = this.aniControl) == null) {
            done();
            return;
        }
        int i = this.counter;
        if (i == 0) {
            this.counter = i + 1;
            try {
                byte b = control.byte0;
                byte b2 = this.aniControl.byte1;
                Player playerByPos = this.battleBelong.getPlayerByPos(b);
                this.actorPlayer = playerByPos;
                if (playerByPos == null) {
                    done();
                    return;
                }
                Vector vector = new Vector();
                if (b2 == 0) {
                    this.battleBelong.addAnimationControl(createBattlePlayerAnimation(this.battleBelong, b, 8, 4, 20, 0, false));
                    done();
                    return;
                }
                vector.addElement(createBattlePlayerVisible(this.battleBelong, b));
                vector.addElement(createBattlePlayerAnimation(this.battleBelong, b, 8, -99, 1, 0, false));
                this.battleBelong.getPosition(b, 0);
                vector.addElement(createBattlePlayerMove(this.battleBelong, b, Battle.isLeftSide(b) ? -50 : GameCanvas.SCREEN_WIDTH + 50, this.battleBelong.getPosition(b, 1)));
                vector.addElement(createBattlePlayerAnimation(this.battleBelong, b, 4, -99, -1, 0, false));
                setSubControlList(vector);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (executeSubControls()) {
            Player player2 = this.actorPlayer;
            if (player2 != null && player2.battleSprite != null) {
                resetPosition(this.actorPlayer);
                this.actorPlayer.battleSprite.setSpriteVisible(false);
            }
            done();
            Battle battle = this.battleBelong.getBattle();
            if (battle == null || battle.getType() != 0 || (player = this.actorPlayer) == null || player != GameWorld.myPlayer) {
                return;
            }
            this.battleBelong.closePlayerAnimation();
        }
    }

    private void executeSkill() {
        Control control;
        Player[] playerArr;
        byte[] selectArea;
        if (this.battleBelong == null || (control = this.aniControl) == null || control.datas == null) {
            done();
            return;
        }
        int i = this.counter;
        if (i == 0) {
            this.counter = i + 1;
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(this.aniControl.datas));
            try {
                byte b = this.aniControl.byte0;
                byte b2 = dataInputStream.readByte();
                byte b3 = dataInputStream.readByte();
                byte b4 = Tool.isBit(1, b3) ? dataInputStream.readByte() : (byte) -1;
                if (b4 < 0 || (selectArea = this.battleBelong.getBattle().getSelectArea(b, b2, b4)) == null) {
                    playerArr = null;
                } else {
                    playerArr = new Player[selectArea.length];
                    for (int i2 = 0; i2 < selectArea.length; i2++) {
                        playerArr[i2] = this.battleBelong.getPlayerByPos(selectArea[i2]);
                    }
                }
                byte b5 = dataInputStream.readByte();
                byte b6 = dataInputStream.readByte();
                int i3 = dataInputStream.readShort() & UShort.MAX_VALUE;
                int i4 = Tool.isBit(4, b3) ? 65535 & dataInputStream.readShort() : 0;
                String utf = Tool.isBit(2, b3) ? dataInputStream.readUTF() : null;
                Player playerByPos = this.battleBelong.getPlayerByPos(b);
                this.actorPlayer = playerByPos;
                if (playerByPos != null && playerByPos.battleSprite != null) {
                    if (b5 == 2) {
                        this.actorPlayer.battleSprite.setSpritePosition(GameCanvas.SCREEN_HALF_WIDTH, GameCanvas.SCREEN_HALF_HEIGHT);
                    }
                    if (this.actorPlayer.getType() == 3 || this.actorPlayer.getType() == 6 || this.actorPlayer.getType() == 4 || this.actorPlayer.getType() == 7) {
                        this.actorPlayer.checkBattleMsg(utf);
                    } else {
                        Player player = this.actorPlayer;
                        if (player instanceof Monster) {
                            ((Monster) player).checkBattleMsg();
                        }
                    }
                    if (this.selfControlList != null) {
                        for (int i5 = 0; i5 < this.selfControlList.size(); i5++) {
                            this.battleBelong.addAnimationControl((AnimationControl) this.selfControlList.elementAt(i5));
                        }
                    }
                    this.actorPlayer.battleSprite.setFront(true);
                    Player playerByPos2 = this.battleBelong.getPlayerByPos(b2);
                    if (playerArr == null || playerArr.length <= 0) {
                        playerArr = new Player[]{playerByPos2};
                    }
                    Player[] playerArr2 = playerArr;
                    Vector vector = new Vector();
                    if (b5 == 1) {
                        vector.addElement(createBattlePlayerAnimation(this.battleBelong, b, 5, 6, 1, 0, false));
                        int position = this.battleBelong.getPosition(b2, 0);
                        short position2 = this.battleBelong.getPosition(b2, 1);
                        short position3 = this.battleBelong.getPosition(this.actorPlayer.position, 0);
                        if (position3 > position) {
                            position += 50;
                        } else if (position3 < position) {
                            position -= 50;
                        }
                        vector.addElement(createBattlePlayerMove(this.battleBelong, b, position, position2));
                    } else if (Define.getAnimeStartType(b6) == 0) {
                        vector.addElement(createBattlePlayerAnimation(this.battleBelong, b, 5, -99, 1, 0, false));
                    }
                    vector.addElement(createBattleDoAttack(this.battleBelong, this.actorPlayer, playerArr2, b5, b6, i3, i4, this.effectControlList));
                    if (b5 == 1) {
                        vector.addElement(createBattlePlayerAnimation(this.battleBelong, b, 8, -99, 1, 0, false));
                        vector.addElement(createBattlePlayerMove(this.battleBelong, b, this.battleBelong.getPosition(b, 0), this.battleBelong.getPosition(b, 1)));
                    }
                    vector.addElement(createBattlePlayerAnimation(this.battleBelong, b, 4, -99, -1, 0, false));
                    setSubControlList(vector);
                    return;
                }
                done();
            } catch (Exception unused) {
            } finally {
                Tool.safeCloseInputStream(dataInputStream);
            }
        } else if (executeSubControls()) {
            resetPosition(this.actorPlayer);
            done();
        }
    }

    private void executePlayerMove() {
        Player player = this.actorPlayer;
        if (player == null || player.battleSprite == null) {
            done();
            return;
        }
        int i = this.baseX;
        int i2 = this.baseY;
        this.actorPlayer.battleSprite.spriteX = (short) Tool.entropy(this.actorPlayer.battleSprite.spriteX, i, true);
        this.actorPlayer.battleSprite.spriteY = (short) Tool.entropy(this.actorPlayer.battleSprite.spriteY, i2, true);
        int i3 = this.counter + 1;
        this.counter = i3;
        if (i3 > 15) {
            this.actorPlayer.battleSprite.setSpritePosition(i, i2);
        }
        if (this.actorPlayer.battleSprite.spriteX == i && this.actorPlayer.battleSprite.spriteY == i2) {
            done();
        }
    }

    private void executePlayerShake() {
        int i;
        int iRand;
        Player player = this.actorPlayer;
        if (player == null || player.battleSprite == null) {
            done();
            return;
        }
        int i2 = this.counter - 1;
        this.counter = i2;
        if (i2 > 0) {
            i = (i2 & 1) == 0 ? -2 : 2;
            iRand = Tool.rand(-1, 1);
        } else {
            i = 0;
            iRand = 0;
        }
        this.actorPlayer.battleSprite.setSpritePosition(this.baseX + i, this.baseY + iRand);
        if (this.counter <= 0) {
            this.actorPlayer.battleSprite.setSpritePosition(this.baseX, this.baseY);
            done();
        }
    }

    private void executePlayerAnimation() {
        Object obj = this.obj;
        if (obj == null) {
            done();
            return;
        }
        if (!(obj instanceof PlayerAnimation)) {
            done();
            return;
        }
        PlayerAnimation playerAnimation = (PlayerAnimation) obj;
        if (playerAnimation.action()) {
            playerDie(playerAnimation);
            done();
        }
    }

    public void playerDie(PlayerAnimation playerAnimation) {
        if (playerAnimation == null) {
            return;
        }
        Player player = playerAnimation.player;
        GameSprite gameSprite = player.battleSprite;
        if (player == null || gameSprite == null || !gameSprite.isSpriteVisible() || !playerAnimation.isDie) {
            return;
        }
        gameSprite.setSpriteVisible(false);
        GameSprite gameSprite2 = player.dieSprite;
        if (gameSprite2 == null) {
            return;
        }
        gameSprite2.setCurAnimation(1, 1);
        gameSprite2.setMotionTurnOff(true);
        gameSprite2.setSpritePosition(gameSprite.spriteX, gameSprite.spriteY);
        player.battleEffectSpriteList.addElement(gameSprite2);
    }

    private void executeHPMPUpdate() {
        Player player;
        Object obj = this.obj;
        if (obj == null || (player = this.actorPlayer) == null) {
            done();
            return;
        }
        int[] iArr = (int[]) obj;
        if (iArr != null && iArr.length >= 2) {
            player.addValue(iArr[0], iArr[1]);
        }
        if (this.actorPlayer == GameWorld.myPlayer || this.actorPlayer == GameWorld.myPlayer.getPet()) {
            this.battleBelong.updateBattlePlayerInfo((byte) 2);
        }
        done();
    }

    private void executeNumEffect() {
        Object obj = this.obj;
        if (obj == null) {
            done();
        } else if (!(obj instanceof NumEffect)) {
            done();
        } else if (((NumEffect) obj).action()) {
            done();
        }
    }

    private void executeDoAttack() {
        Object obj = this.obj;
        if (obj == null) {
            done();
        } else if (!(obj instanceof DoAttack)) {
            done();
        } else if (((DoAttack) obj).action()) {
            done();
        }
    }

    public void action() {
        int i = this.delayTime;
        if (i > 0) {
            this.delayTime = i - 1;
        }
        switch (this.type) {
            case 1:
                executeSkill();
                break;
            case 2:
                executePlayerEscape();
                break;
            case 3:
                executeNumEffect();
                break;
            case 4:
                executePlayerShake();
                break;
            case 5:
                executePlayerAnimation();
                break;
            case 6:
                excetePlayerVisible();
                break;
            case 7:
                executePlayerMove();
                break;
            case 8:
                executeDoAttack();
                break;
            case 10:
                executeHPMPUpdate();
                break;
        }
    }

    public void draw(Graphics graphics) {
        if (this.type != 3) {
            return;
        }
        drawNumEffect(graphics, 0, 0);
    }

    public void drawNumEffect(Graphics graphics, int i, int i2) {
        Object obj = this.obj;
        if (obj != null && (obj instanceof NumEffect) && this.delayTime <= 0) {
            ((NumEffect) obj).draw(graphics, i, i2);
        }
    }

    public boolean isDone() {
        return this.isDone;
    }

    public void done() {
        this.isDone = true;
    }

    public void resetPosition(Player player) {
        if (this.battleBelong == null || player == null || player.battleSprite == null) {
            return;
        }
        player.battleSprite.setSpritePosition(this.battleBelong.getPosition(player.position, 0), this.battleBelong.getPosition(player.position, 1));
        player.battleSprite.setFront(false);
    }

    public boolean executeSubControls() {
        int i;
        AnimationControl[] animationControlArr = this.subControls;
        if (animationControlArr == null || (i = this.subControlIndex) < 0 || i >= animationControlArr.length) {
            return true;
        }
        AnimationControl animationControl = animationControlArr[i];
        if (animationControl == null) {
            this.subControlIndex = i + 1;
            return false;
        }
        animationControl.action();
        if (!this.subControls[this.subControlIndex].isDone()) {
            return false;
        }
        int i2 = this.subControlIndex + 1;
        this.subControlIndex = i2;
        AnimationControl[] animationControlArr2 = this.subControls;
        if (i2 >= animationControlArr2.length) {
            return false;
        }
        animationControlArr2[i2].action();
        return false;
    }

    public void setSubControlList(Vector vector) {
        if (vector == null) {
            return;
        }
        this.subControls = new AnimationControl[vector.size()];
        for (int i = 0; i < vector.size(); i++) {
            this.subControls[i] = (AnimationControl) vector.elementAt(i);
        }
    }

    public void doEffectControl(AnimationControl[] animationControlArr) {
        if (this.battleBelong == null || animationControlArr == null) {
            return;
        }
        for (AnimationControl animationControl : animationControlArr) {
            if (animationControl != null) {
                this.battleBelong.addAnimationControl(animationControl);
            }
        }
    }

    public static AnimationControl createBattlePlayerMove(BattleAniEngine battleAniEngine, int i, int i2, int i3) {
        Player playerByPos;
        if (battleAniEngine == null || (playerByPos = battleAniEngine.getPlayerByPos(i)) == null) {
            return null;
        }
        AnimationControl animationControl = new AnimationControl(battleAniEngine, (byte) 7);
        animationControl.actorPlayer = playerByPos;
        animationControl.baseX = i2;
        animationControl.baseY = i3;
        return animationControl;
    }

    public static AnimationControl createBattlePlayerShake(BattleAniEngine battleAniEngine, int i, int i2) {
        Player playerByPos;
        if (battleAniEngine == null || (playerByPos = battleAniEngine.getPlayerByPos(i)) == null || playerByPos.battleSprite == null) {
            return null;
        }
        AnimationControl animationControl = new AnimationControl(battleAniEngine, (byte) 4);
        animationControl.actorPlayer = playerByPos;
        animationControl.counter = i2;
        animationControl.baseX = playerByPos.battleSprite.spriteX;
        animationControl.baseY = playerByPos.battleSprite.spriteY;
        return animationControl;
    }

    public static AnimationControl createBattlePlayerVisible(BattleAniEngine battleAniEngine, int i) {
        Player playerByPos;
        if (battleAniEngine == null || (playerByPos = battleAniEngine.getPlayerByPos(i)) == null) {
            return null;
        }
        AnimationControl animationControl = new AnimationControl(battleAniEngine, (byte) 6);
        animationControl.actorPlayer = playerByPos;
        return animationControl;
    }

    public static AnimationControl createBattleSkill(BattleAniEngine battleAniEngine, Control control) {
        if (battleAniEngine == null || control == null) {
            return null;
        }
        AnimationControl animationControl = new AnimationControl(battleAniEngine, (byte) 1);
        animationControl.aniControl = control;
        animationControl.getAniEffectList(battleAniEngine, control.subControls);
        return animationControl;
    }

    public static AnimationControl createBattlePlayerEscape(BattleAniEngine battleAniEngine, Control control) {
        if (battleAniEngine == null || control == null) {
            return null;
        }
        AnimationControl animationControl = new AnimationControl(battleAniEngine, (byte) 2);
        animationControl.aniControl = control;
        return animationControl;
    }

    private static final AnimationControl createHPMPUpdate(BattleAniEngine battleAniEngine, int i, int i2, int i3) {
        AnimationControl animationControl = new AnimationControl(battleAniEngine, (byte) 10);
        animationControl.actorPlayer = battleAniEngine.getPlayerByPos(i);
        animationControl.obj = new int[]{i2, i3};
        return animationControl;
    }

    private static final AnimationControl createNumEffect(BattleAniEngine battleAniEngine, String str, Player player, int i, int i2, int i3, int i4, Image image) {
        AnimationControl animationControl = new AnimationControl(battleAniEngine, (byte) 3);
        NumEffect numEffect = new NumEffect(player, i, i2, str, i3, i4);
        numEffect.setImage(image);
        animationControl.obj = numEffect;
        return animationControl;
    }

    public static AnimationControl createNumEffect(BattleAniEngine battleAniEngine, int i, int i2, boolean z, boolean z2) {
        Player playerByPos;
        int i3;
        int i4;
        int i5;
        Image image = null;
        if (battleAniEngine == null || (playerByPos = battleAniEngine.getPlayerByPos(i2)) == null || playerByPos.battleSprite == null) {
            return null;
        }
        int i6 = Battle.isLeftSide(i2) ? -1 : 1;
        if (i >= 0) {
            i5 = 2001;
            i3 = 0;
            i4 = -3;
        } else {
            i3 = i6;
            i4 = -4;
            i5 = 2000;
        }
        if (z2) {
            i5 = 2002;
        }
        if (i < 0) {
            i = -i;
        }
        if (z) {
            image = battleAniEngine.criticalImage;
            i5 = 2003;
        }
        return createNumEffect(battleAniEngine, "" + i, playerByPos, i5, 0, i3, i4, image);
    }

    private void addVSpeed(int i) {
        Object obj = this.obj;
        if (obj != null && (obj instanceof NumEffect)) {
            ((NumEffect) obj).vSpeed += i;
        }
    }

    public static AnimationControl createBattlePlayerAnimation(BattleAniEngine battleAniEngine, int i, int i2, int i3, int i4, int i5, boolean z) {
        return createBattlePlayerAnimation(battleAniEngine, i, i2, i3, i4, i5, z, false);
    }

    public static AnimationControl createBattlePlayerAnimation(BattleAniEngine battleAniEngine, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        Player playerByPos;
        if (battleAniEngine == null || (playerByPos = battleAniEngine.getPlayerByPos(i)) == null) {
            return null;
        }
        AnimationControl animationControl = new AnimationControl(battleAniEngine, (byte) 5);
        PlayerAnimation playerAnimation = new PlayerAnimation(battleAniEngine, playerByPos, i2, i3, i4, i5, z);
        playerAnimation.isMagicField = z2;
        animationControl.obj = playerAnimation;
        return animationControl;
    }

    public static AnimationControl createBattleDoAttack(BattleAniEngine battleAniEngine, Player player, Player[] playerArr, byte b, int i, int i2, int i3, Vector vector) {
        if (battleAniEngine == null) {
            return null;
        }
        AnimationControl animationControl = new AnimationControl(battleAniEngine, (byte) 8);
        animationControl.obj = new DoAttack(battleAniEngine, player, playerArr, b, i, i2, i3, vector);
        return animationControl;
    }

    public static void addBattleSprite(GameSprite gameSprite, int i, Player player) {
        if (player == null || player.battleSprite == null || gameSprite == null) {
            return;
        }
        if (player.battleEffectSpriteList == null) {
            player.battleEffectSpriteList = new Vector();
        }
        gameSprite.setMotionAlive(true);
        gameSprite.setMotionTurnOff(true);
        gameSprite.setCurAnimationLoopTime(i);
        gameSprite.setSpritePosition(player.battleSprite.spriteX, player.battleSprite.spriteY);
        if (!Battle.isLeftSide(player.position)) {
            gameSprite.setRotate(true);
        }
        player.battleEffectSpriteList.addElement(gameSprite);
    }

    protected static GameSprite getEffectCloneSprite(BattleAniEngine battleAniEngine, int i) {
        Vector vector;
        if (battleAniEngine == null) {
            return null;
        }
        if (i == 1303) {
            return GameSprite.cloneSprite(battleAniEngine.effHitSprite);
        }
        if (i == 1225) {
            return GameSprite.cloneSprite(battleAniEngine.effMagicFieldSprite);
        }
        for (int i2 = 0; i2 < 34; i2++) {
            Player playerByPos = battleAniEngine.getPlayerByPos(i2);
            if (playerByPos != null && (vector = playerByPos.battleEffectSpriteList) != null) {
                int size = vector.size();
                for (int i3 = 0; i3 < size; i3++) {
                    GameSprite gameSprite = (GameSprite) vector.elementAt(i3);
                    if (gameSprite != null && gameSprite.getnameID() == i) {
                        return GameSprite.cloneSprite(gameSprite);
                    }
                }
            }
        }
        return null;
    }

    public static void getAniEffectByControl(BattleAniEngine battleAniEngine, Control control, byte[] bArr, Vector vector) {
        Image image;
        if (control == null || battleAniEngine == null || vector == null) {
            return;
        }
        try {
            byte b = control.byte0;
            int i = control.counter;
            int i2 = control.int0;
            int i3 = control.int1;
            boolean zIsEffectStatus = Battle.isEffectStatus(i, 4);
            boolean zIsEffectStatus2 = Battle.isEffectStatus(i, 8);
            boolean zIsEffectStatus3 = Battle.isEffectStatus(i, 2);
            boolean zIsEffectStatus4 = Battle.isEffectStatus(i, 16);
            boolean zIsEffectStatus5 = Battle.isEffectStatus(i, 32);
            boolean zIsEffectStatus6 = Battle.isEffectStatus(i, 64);
            boolean zIsEffectStatus7 = Battle.isEffectStatus(i, 1);
            boolean zIsEffectStatus8 = Battle.isEffectStatus(i, 128);
            boolean zIsEffectStatus9 = Battle.isEffectStatus(i, 256);
            boolean zIsEffectStatus10 = Battle.isEffectStatus(i, 512);
            boolean zIsEffectStatus11 = Battle.isEffectStatus(i, 16384);
            if (i3 > 0) {
                GameSprite effectCloneSprite = getEffectCloneSprite(battleAniEngine, i3);
                if (effectCloneSprite == null) {
                    effectCloneSprite = GameSprite.createBattleEffSprite(i3);
                }
                addBattleSprite(effectCloneSprite, 1, battleAniEngine.getPlayerByPos(b));
            }
            if (zIsEffectStatus5) {
                vector.addElement(createBattlePlayerShake(battleAniEngine, b, 6));
            }
            if (zIsEffectStatus4) {
                vector.addElement(createBattlePlayerVisible(battleAniEngine, b));
            }
            if (!zIsEffectStatus3) {
                if (zIsEffectStatus10) {
                    vector.addElement(createBattlePlayerAnimation(battleAniEngine, b, 12, 4, 1, 0, true, false));
                    return;
                }
                if (zIsEffectStatus7) {
                    image = GameView.blockImg;
                } else {
                    vector.addElement(createBattlePlayerAnimation(battleAniEngine, b, 8, 4, 10, Battle.isLeftSide(b) ? -3 : 3, false));
                    image = GameView.missImg;
                }
                AnimationControl animationControlCreateNumEffect = createNumEffect(battleAniEngine, null, battleAniEngine.getPlayerByPos(b), -1, 0, 0, -1, image);
                updateAffectCount(animationControlCreateNumEffect, bArr, b);
                vector.addElement(animationControlCreateNumEffect);
                return;
            }
            if (zIsEffectStatus11) {
                AnimationControl animationControlCreateNumEffect2 = createNumEffect(battleAniEngine, null, battleAniEngine.getPlayerByPos(b), -1, 0, 0, -1, GameView.offsetImg);
                updateAffectCount(animationControlCreateNumEffect2, bArr, b);
                vector.addElement(animationControlCreateNumEffect2);
                return;
            }
            if (i2 != 0) {
                if (!zIsEffectStatus6 || i2 >= 0) {
                    AnimationControl animationControlCreateNumEffect3 = createNumEffect(battleAniEngine, i2, b, zIsEffectStatus, zIsEffectStatus6);
                    updateAffectCount(animationControlCreateNumEffect3, bArr, b);
                    vector.insertElementAt(animationControlCreateNumEffect3, 0);
                }
                vector.addElement(createHPMPUpdate(battleAniEngine, b, zIsEffectStatus6 ? 92 : 91, i2));
            } else if (zIsEffectStatus9) {
                AnimationControl animationControlCreateNumEffect4 = createNumEffect(battleAniEngine, i2, b, zIsEffectStatus, zIsEffectStatus6);
                if (animationControlCreateNumEffect4 != null) {
                    NumEffect numEffect = (NumEffect) animationControlCreateNumEffect4.obj;
                    numEffect.setIndex = 2000;
                    numEffect.numSet = GameView.getImageSet(numEffect.setIndex);
                }
                updateAffectCount(animationControlCreateNumEffect4, bArr, b);
                vector.insertElementAt(animationControlCreateNumEffect4, 0);
            }
            if (zIsEffectStatus6) {
                return;
            }
            if (i2 < 0 || zIsEffectStatus8 || zIsEffectStatus9) {
                vector.addElement(createBattlePlayerAnimation(battleAniEngine, b, 12, 4, 1, 0, zIsEffectStatus2, zIsEffectStatus8));
            }
        } catch (Exception unused) {
        }
    }

    private static final void updateAffectCount(AnimationControl animationControl, byte[] bArr, int i) {
        if (animationControl != null && bArr != null && i >= 0 && i < bArr.length) {
            byte b = bArr[i];
            animationControl.setDelay(b * 2);
            animationControl.addVSpeed(-b);
            bArr[i] = (byte) (bArr[i] + 1);
        }
    }

    private final void getAniEffectList(BattleAniEngine battleAniEngine, Control[] controlArr) {
        if (battleAniEngine == null || controlArr == null || controlArr.length <= 0) {
            return;
        }
        byte[] bArr = new byte[34];
        if (this.effectControlList == null) {
            this.effectControlList = new Vector();
        }
        if (this.selfControlList == null) {
            this.selfControlList = new Vector();
        }
        for (Control control : controlArr) {
            if (control != null) {
                if (control.type == 34) {
                    getAniEffectByControl(battleAniEngine, control, null, this.selfControlList);
                } else {
                    getAniEffectByControl(battleAniEngine, control, bArr, this.effectControlList);
                }
            }
        }
    }
}
