package com.hz.core;

import com.hz.actor.Player;
import com.hz.battle.Battle;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class Buffer {
    public static final int MAX_SIZE = 3;
    int addValue;
    short animeID;
    short attrID;
    Battle battle;
    byte lastTime;
    byte statusBit;
    Player target;

    public Buffer(Battle battle, short s, int i, byte b, byte b2, short s2, int i2, Player player) {
        this.battle = battle;
        this.attrID = s;
        this.addValue = i;
        this.statusBit = b;
        this.lastTime = b2;
        this.animeID = s2;
        this.target = player;
        if (isPermanentBuffer()) {
            return;
        }
        this.addValue = i2;
    }

    public int getLastTime() {
        return this.lastTime;
    }

    public void finish() {
        this.lastTime = (byte) 0;
    }

    public byte getStatus() {
        return this.statusBit;
    }

    public Player getTarget() {
        return this.target;
    }

    public boolean isDieStatus() {
        byte b = this.statusBit;
        return b == 27 || b == 28 || b == 29;
    }

    public boolean isCannotReliveStatus() {
        return this.statusBit == 30;
    }

    public void clearStatus() {
        this.statusBit = (byte) 0;
    }

    public boolean isClearStatusBitBuffer() {
        return this.attrID == 90;
    }

    public boolean useKeeAtkTime() {
        int i;
        if (this.attrID != 250 || (i = this.addValue) <= 0) {
            return false;
        }
        this.addValue = i - 1;
        return true;
    }

    public int getAddValue() {
        return this.addValue;
    }

    public boolean isSameStatusType(byte b) {
        if (b == 25 || b == 26) {
            byte b2 = this.statusBit;
            if (b2 != 0 && Define.getBufferType(b2) == b) {
                return true;
            }
        } else if (this.statusBit == b) {
            return true;
        }
        return false;
    }

    public void run(Player player, Vector vector) {
        byte b = this.lastTime;
        if (b <= 0) {
            return;
        }
        this.lastTime = (byte) (b - 1);
        doBuffer(player, vector);
    }

    private final void doBuffer(Player player, Vector vector) {
        if (player == null) {
            return;
        }
        short s = this.attrID;
        if (s == 2 || s == 3) {
            Define.processBattleHpMpPower(player, s, this.addValue, this.animeID, vector);
            this.battle.checkDie1Hp(player, vector);
        }
    }

    public void destroy(Player player) {
        if (player == null || isPermanentBuffer()) {
            return;
        }
        player.addValue(this.attrID, -this.addValue);
    }

    private boolean isPermanentBuffer() {
        short s = this.attrID;
        return s == 2 || s == 3 || s == 90;
    }
}
