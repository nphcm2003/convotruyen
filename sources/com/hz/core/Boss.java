package com.hz.core;

import com.hz.actor.Model;
import com.hz.actor.Player;
import com.hz.main.GameText;
import com.hz.main.GameWorld;
import com.hz.net.Message;

/* JADX INFO: loaded from: classes2.dex */
public class Boss {
    public byte icon;
    public byte id;
    public int iron;
    public byte level;
    public Model model;
    public int money1;
    public int money3;
    public short num;
    public int rock;
    public byte uiPos;
    public int wood;

    public static Boss fromBytesByArena(Message message) {
        Boss boss = new Boss();
        boss.id = message.getByte();
        Model model = new Model((byte) 3);
        boss.model = model;
        model.setId(message.getInt());
        boss.num = message.getShort();
        boss.uiPos = (byte) -1;
        return boss;
    }

    public boolean isOwnModel(Arena arena) {
        Player player;
        if (arena == null || (player = GameWorld.myPlayer) == null) {
            return false;
        }
        if (player.isMember()) {
            return player.getLeaderID() == getModelID();
        }
        return getModelID() == GameWorld.getPlayerID();
    }

    public boolean isHasModel() {
        Model model = this.model;
        return model != null && model.getId() > 0;
    }

    public boolean isHasPlayerWait() {
        return isHasModel() && this.num > 0;
    }

    public int getModelID() {
        Model model = this.model;
        if (model != null) {
            return model.getId();
        }
        return -1;
    }

    public static Boss fromBytesByTeamBoss(Message message) {
        Boss boss = new Boss();
        boss.id = message.getByte();
        boss.level = message.getByte();
        boss.num = message.getShort();
        boss.uiPos = (byte) -1;
        return boss;
    }

    public boolean isOver() {
        return this.num <= 0;
    }

    public static Boss fromBytesByCountryBoss(Message message) {
        Boss boss = new Boss();
        boss.id = message.getByte();
        boss.level = message.getByte();
        boss.num = message.getShort();
        boss.icon = message.getByte();
        boss.money1 = message.getInt();
        boss.money3 = message.getInt();
        boss.iron = message.getInt();
        boss.wood = message.getInt();
        boss.rock = message.getInt();
        boss.uiPos = (byte) -1;
        return boss;
    }

    public String getSourceInfo() {
        String str;
        if (this.iron <= 0) {
            str = "";
        } else {
            str = GameText.STR_COUNTRY_IRON + this.iron;
        }
        if (this.rock > 0) {
            str = str + " \nĐá" + this.rock;
        }
        if (this.wood > 0) {
            str = str + " \nGỗ" + this.wood;
        }
        if (this.money1 > 0) {
            str = str + " \nKNB" + this.money1;
        }
        if (this.money3 <= 0) {
            return str;
        }
        return str + " \nBạc" + this.money3;
    }
}
