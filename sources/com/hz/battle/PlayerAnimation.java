package com.hz.battle;

import com.hz.actor.Player;
import com.hz.sprite.GameSprite;

/* JADX INFO: loaded from: classes2.dex */
public class PlayerAnimation {
    BattleAniEngine battle;
    int fromAniID;
    int initAnimationID;
    boolean isDie;
    boolean isInit = true;
    boolean isMagicField = false;
    int loopTime;
    int offsetX;
    Player player;
    int toAniID;

    public PlayerAnimation(BattleAniEngine battleAniEngine, Player player, int i, int i2, int i3, int i4, boolean z) {
        this.battle = battleAniEngine;
        this.player = player;
        this.fromAniID = i;
        this.toAniID = i2;
        this.loopTime = i3;
        this.offsetX = i4;
        this.isDie = z;
    }

    public boolean action() {
        GameSprite gameSprite;
        int i;
        Player player = this.player;
        if (player == null || (gameSprite = player.battleSprite) == null) {
            return true;
        }
        if (this.isInit) {
            if (!gameSprite.setCurAnimation(this.fromAniID) && this.loopTime > 0) {
                this.loopTime = 1;
            }
            gameSprite.setCurAnimationLoopTime(this.loopTime);
            if (this.loopTime <= 0) {
                return true;
            }
            this.initAnimationID = gameSprite.getCurAniID();
            gameSprite.setSpritePosition(gameSprite.spriteX + this.offsetX, gameSprite.spriteY);
            if (this.fromAniID == 12) {
                GameSprite gameSpriteCloneSprite = GameSprite.cloneSprite(this.isMagicField ? this.battle.effMagicFieldSprite : this.battle.effHitSprite);
                if (gameSpriteCloneSprite != null) {
                    AnimationControl.addBattleSprite(gameSpriteCloneSprite, 1, this.player);
                    gameSpriteCloneSprite.setSpritePosition(gameSprite.spriteX, (gameSprite.spriteY - (gameSprite.getHeight() / 2)) + (gameSpriteCloneSprite.getHeight() / 2) + 5);
                }
            }
            this.isInit = false;
        }
        int curAniID = gameSprite.getCurAniID();
        if (curAniID < 0 || (i = this.initAnimationID) < 0 || curAniID != i) {
            gameSprite.setSpritePosition(gameSprite.spriteX - this.offsetX, gameSprite.spriteY);
            return true;
        }
        if (gameSprite.getCurAnimationLoopTime() > 0) {
            return false;
        }
        int i2 = this.toAniID;
        if (i2 != -99) {
            gameSprite.setCurAnimation(i2, -1);
        }
        gameSprite.setSpritePosition(gameSprite.spriteX - this.offsetX, gameSprite.spriteY);
        return true;
    }
}
