package com.hz.battle;

import com.hz.actor.Player;
import com.hz.core.Define;
import com.hz.sprite.Animation;
import com.hz.sprite.GameSprite;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class DoAttack {
    public static final byte STEP_CHECK_ACTOR_ANIME = 1;
    public static final byte STEP_CHECK_SKILL_ANIME = 2;
    public static final byte STEP_END = 4;
    public static final byte STEP_INIT = 0;
    public static final byte STEP_TRACE_ANIME = 3;
    Player actorPlayer;
    byte animePos;
    int animeStartType;
    AnimeTrace animeTrace;
    BattleAniEngine battleBelong;
    Vector effectList;
    GameSprite effectSprite;
    GameSprite lastEffectSprite;
    GameSprite skillCheckSprite;
    byte step = 0;
    Player[] targetList;

    public DoAttack(BattleAniEngine battleAniEngine, Player player, Player[] playerArr, byte b, int i, int i2, int i3, Vector vector) {
        this.battleBelong = battleAniEngine;
        this.animeStartType = i;
        this.animePos = b;
        if (i2 > 0) {
            GameSprite effectCloneSprite = AnimationControl.getEffectCloneSprite(battleAniEngine, i2);
            this.effectSprite = effectCloneSprite;
            if (effectCloneSprite == null) {
                this.effectSprite = GameSprite.createBattleEffSprite(i2);
            }
        }
        if (i3 > 0) {
            GameSprite effectCloneSprite2 = AnimationControl.getEffectCloneSprite(this.battleBelong, i3);
            this.lastEffectSprite = effectCloneSprite2;
            if (effectCloneSprite2 == null) {
                this.lastEffectSprite = GameSprite.createBattleEffSprite(i3);
            }
        }
        this.effectList = vector;
        this.actorPlayer = player;
        this.targetList = playerArr;
    }

    private final void setSkillCheckSprite(GameSprite gameSprite) {
        if (this.skillCheckSprite != null) {
            return;
        }
        this.skillCheckSprite = gameSprite;
    }

    private final void doInit() {
        byte animeStartType = Define.getAnimeStartType(this.animeStartType);
        if (animeStartType == 0) {
            this.actorPlayer.battleSprite.setCurAnimation(7, 1);
        } else if (animeStartType == 1) {
            this.actorPlayer.battleSprite.setCurAnimation(13, 1);
        } else {
            if (animeStartType != 2) {
                return;
            }
            this.actorPlayer.battleSprite.setCurAnimation(9, 1);
        }
    }

    private final void addTargetSkillEffect() {
        if (this.targetList == null) {
            return;
        }
        int i = 0;
        while (true) {
            Player[] playerArr = this.targetList;
            if (i >= playerArr.length) {
                return;
            }
            Player player = playerArr[i];
            if (player != null) {
                GameSprite gameSpriteCloneSprite = GameSprite.cloneSprite(this.effectSprite);
                GameSprite gameSpriteCloneSprite2 = GameSprite.cloneSprite(this.lastEffectSprite);
                setSkillCheckSprite(gameSpriteCloneSprite);
                setSkillCheckSprite(gameSpriteCloneSprite2);
                AnimationControl.addBattleSprite(gameSpriteCloneSprite, 1, player);
                AnimationControl.addBattleSprite(gameSpriteCloneSprite2, 1, player);
            }
            i++;
        }
    }

    public boolean action() {
        Player player;
        if (this.battleBelong == null || (player = this.actorPlayer) == null || player.battleSprite == null) {
            return true;
        }
        if (this.animePos == 0 && this.actorPlayer.battleSprite.getCurAnimationLoopTime() == 0) {
            this.actorPlayer.battleSprite.setCurAnimation(4, -1);
        }
        byte b = this.step;
        if (b == 0) {
            doInit();
            this.step = (byte) 1;
            return false;
        }
        if (b == 1) {
            if (!isAnimationIDCheck(this.actorPlayer.battleSprite)) {
                return false;
            }
            byte animeTraceType = Define.getAnimeTraceType(this.animeStartType);
            if (animeTraceType != 0 && this.targetList != null && this.effectSprite != null) {
                AnimeTrace animeTrace = new AnimeTrace(this.battleBelong, animeTraceType, this.actorPlayer, this.targetList, this.effectSprite);
                this.animeTrace = animeTrace;
                this.battleBelong.addAnimationControl(animeTrace);
                this.step = (byte) 3;
                return false;
            }
            addTargetSkillEffect();
            if (this.skillCheckSprite == null || Define.getAnimeStartType(this.animeStartType) == 2) {
                setEffectListToBattle();
            }
            this.step = (byte) 2;
            return false;
        }
        if (b == 2) {
            if (!isAnimationIDCheck(this.skillCheckSprite)) {
                return false;
            }
            setEffectListToBattle();
            this.step = (byte) 4;
            return false;
        }
        if (b != 3) {
            return b == 4 && this.actorPlayer.battleSprite.getCurAnimationLoopTime() <= 0;
        }
        if (this.animeTrace == null) {
            setEffectListToBattle();
            this.step = (byte) 4;
        }
        if (this.animeTrace.isEffectCheck()) {
            setEffectListToBattle();
        }
        if (!this.animeTrace.isDone()) {
            return false;
        }
        setEffectListToBattle();
        this.step = (byte) 4;
        return false;
    }

    private final void setEffectListToBattle() {
        if (this.battleBelong == null || this.effectList == null) {
            return;
        }
        for (int i = 0; i < this.effectList.size(); i++) {
            this.battleBelong.addAnimationControl((AnimationControl) this.effectList.elementAt(i));
        }
        this.effectList = null;
    }

    protected static boolean isAnimationIDCheck(GameSprite gameSprite) {
        Animation curAnimation;
        if (gameSprite == null || (curAnimation = gameSprite.getCurAnimation()) == null) {
            return true;
        }
        int checkID = curAnimation.getCheckID();
        if (checkID >= 0) {
            if (curAnimation.getCurFrame() == checkID || curAnimation.getLoopTime() <= 0) {
                return true;
            }
        } else if (curAnimation.getLoopTime() <= 0) {
            return true;
        }
        return false;
    }
}
