package com.hz.battle;

import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.main.GameCanvas;
import com.hz.sprite.GameSprite;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class AnimeTrace extends AnimationControl {
    private static final byte ANIME_ALL_COUNT = 4;
    private static final byte ANIME_ALL_ONE_ADD = 3;
    GameSprite baseSprite;
    GameSprite checkSprite;
    Player[] targetList;
    Vector tracePlayerList;
    Vector traceSpriteList;

    public AnimeTrace(BattleAniEngine battleAniEngine, byte b, Player player, Player[] playerArr, GameSprite gameSprite) {
        super(battleAniEngine, b);
        this.traceSpriteList = new Vector();
        this.actorPlayer = player;
        this.targetList = playerArr;
        this.baseSprite = gameSprite;
        init();
    }

    private final void init() {
        GameSprite gameSpriteCloneSprite;
        int i;
        short s;
        if (this.type == 1) {
            return;
        }
        this.tracePlayerList = new Vector();
        if (this.targetList == null || this.actorPlayer == null || this.actorPlayer.battleSprite == null) {
            return;
        }
        boolean zIsLeftSide = Battle.isLeftSide(this.actorPlayer.position);
        int i2 = 0;
        while (true) {
            Player[] playerArr = this.targetList;
            if (i2 >= playerArr.length) {
                return;
            }
            Player player = playerArr[i2];
            if (player != null && player.battleSprite != null && (gameSpriteCloneSprite = GameSprite.cloneSprite(this.baseSprite)) != null) {
                gameSpriteCloneSprite.setCurAnimationLoopTime(1);
                gameSpriteCloneSprite.setMotionTurnOff(true);
                if (this.checkSprite == null) {
                    this.checkSprite = gameSpriteCloneSprite;
                }
                gameSpriteCloneSprite.setRotate(zIsLeftSide);
                if (this.type == 2) {
                    i = this.actorPlayer.battleSprite.spriteX;
                    s = this.actorPlayer.battleSprite.spriteY;
                } else {
                    i = zIsLeftSide ? 0 : GameCanvas.SCREEN_WIDTH;
                    s = player.battleSprite.spriteY;
                }
                gameSpriteCloneSprite.setSpritePosition(i, s);
                this.traceSpriteList.addElement(gameSpriteCloneSprite);
                this.tracePlayerList.addElement(player);
            }
            i2++;
        }
    }

    private final void actionAnimeTarget() {
        int size = this.traceSpriteList.size() - 1;
        while (size >= 0) {
            GameSprite gameSprite = (GameSprite) this.traceSpriteList.elementAt(size);
            if (gameSprite != null) {
                Player player = size < this.tracePlayerList.size() ? (Player) this.tracePlayerList.elementAt(size) : null;
                if (player != null && player.battleSprite != null) {
                    short s = player.battleSprite.spriteX;
                    short s2 = player.battleSprite.spriteY;
                    gameSprite.spriteX = (short) Tool.entropy(gameSprite.spriteX, s, true);
                    gameSprite.spriteY = (short) Tool.entropy(gameSprite.spriteY, s2, true);
                }
            }
            size--;
        }
    }

    private final void actionAnimeAll() {
        if (this.actorPlayer != null && this.counter < 5) {
            for (int i = 0; i < 3; i++) {
                GameSprite gameSpriteCloneSprite = GameSprite.cloneSprite(this.baseSprite);
                if (gameSpriteCloneSprite != null) {
                    gameSpriteCloneSprite.setCurAnimationLoopTime(1);
                    gameSpriteCloneSprite.setMotionTurnOff(true);
                    if (Battle.isLeftSide(this.actorPlayer.position)) {
                        gameSpriteCloneSprite.setRotate(true);
                    }
                    gameSpriteCloneSprite.setSpritePosition(Tool.rand(30, this.battleBelong.battleWidth - 60), Tool.rand(this.battleBelong.getPosition(0, 1), this.battleBelong.battleHeight - 40));
                    this.traceSpriteList.addElement(gameSpriteCloneSprite);
                    if (this.counter == 4 && this.checkSprite == null) {
                        this.checkSprite = gameSpriteCloneSprite;
                    }
                }
            }
        }
    }

    @Override // com.hz.battle.AnimationControl
    public void action() {
        this.counter++;
        if (this.counter >= 20) {
            done();
            return;
        }
        byte b = this.type;
        if (b == 1) {
            actionAnimeAll();
        } else if (b == 2 || b == 3) {
            actionAnimeTarget();
        }
        for (int size = this.traceSpriteList.size() - 1; size >= 0; size--) {
            GameSprite gameSprite = (GameSprite) this.traceSpriteList.elementAt(size);
            if (gameSprite != null) {
                gameSprite.action();
                if (!gameSprite.isMotionAlive()) {
                    this.traceSpriteList.removeElement(gameSprite);
                    Vector vector = this.tracePlayerList;
                    if (vector != null && size < vector.size()) {
                        this.tracePlayerList.removeElementAt(size);
                    }
                }
            }
        }
        if (this.traceSpriteList.size() <= 0) {
            done();
        }
    }

    public boolean isEffectCheck() {
        GameSprite gameSprite = this.checkSprite;
        if (gameSprite == null || !DoAttack.isAnimationIDCheck(gameSprite)) {
            return false;
        }
        this.checkSprite = null;
        return true;
    }

    @Override // com.hz.battle.AnimationControl
    public void draw(Graphics graphics) {
        for (int size = this.traceSpriteList.size() - 1; size >= 0; size--) {
            GameSprite gameSprite = (GameSprite) this.traceSpriteList.elementAt(size);
            if (gameSprite != null) {
                gameSprite.draw(graphics, 0, 0);
            }
        }
    }
}
