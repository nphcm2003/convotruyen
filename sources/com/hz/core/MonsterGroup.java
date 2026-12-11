package com.hz.core;

import com.hz.actor.Mercenary;
import com.hz.actor.Model;
import com.hz.actor.Monster;
import com.hz.actor.MyPet;
import com.hz.actor.Player;
import com.hz.battle.Battle;
import com.hz.main.GameWorld;
import com.hz.net.Message;
import java.util.Hashtable;
import kotlin.UShort;

/* JADX INFO: loaded from: classes2.dex */
public class MonsterGroup {
    public static final byte FLAG_HAVE_NPC = 2;
    public static final byte FLAG_MONSTER_20 = 1;
    public static final int MONSTERGROUP_MONSTERS = 20;
    public static final int MONSTERGROUP_NPCS = 4;
    public int groupId;
    public int nextBattleGroupID;
    public byte type;
    public byte flag = 0;
    public short[] monsters = new short[20];
    public short[] npcs = new short[4];

    boolean isFlag(byte b) {
        return (b & this.flag) != 0;
    }

    public static MonsterGroup fromBytes(Message message) {
        MonsterGroup monsterGroup = new MonsterGroup();
        try {
            monsterGroup.groupId = message.getShort() & UShort.MAX_VALUE;
            monsterGroup.type = message.getByte();
            monsterGroup.nextBattleGroupID = message.getShort() & UShort.MAX_VALUE;
            monsterGroup.flag = message.getByte();
            int i = monsterGroup.isFlag((byte) 1) ? 20 : 10;
            for (int i2 = 0; i2 < i; i2++) {
                monsterGroup.monsters[i2] = message.getShort();
            }
            if (monsterGroup.isFlag((byte) 2)) {
                for (int i3 = 0; i3 < 4; i3++) {
                    monsterGroup.npcs[i3] = message.getShort();
                }
            }
        } catch (Exception unused) {
        }
        return monsterGroup;
    }

    public Hashtable getMonsterListInGroup() {
        Monster monster;
        Monster monster2;
        Hashtable hashtable = new Hashtable();
        int i = 0;
        if (this.monsters != null) {
            int i2 = 0;
            while (true) {
                short[] sArr = this.monsters;
                if (i2 >= sArr.length) {
                    break;
                }
                short s = sArr[i2];
                if (s > 0 && (monster2 = GameWorld.getMonster(s)) != null) {
                    hashtable.put(new Integer(monster2.getId()), monster2);
                }
                i2++;
            }
        }
        if (this.npcs != null) {
            while (true) {
                short[] sArr2 = this.npcs;
                if (i >= sArr2.length) {
                    break;
                }
                short s2 = sArr2[i];
                if (s2 > 0 && (monster = GameWorld.getMonster(s2)) != null) {
                    hashtable.put(new Integer(monster.getId()), monster);
                }
                i++;
            }
        }
        return hashtable;
    }

    public void setGroupMonsterDataToBattle(Player[] playerArr) {
        Monster monster;
        if (playerArr == null || this.monsters == null) {
            return;
        }
        int i = 0;
        while (true) {
            short[] sArr = this.monsters;
            if (i >= sArr.length) {
                return;
            }
            short s = sArr[i];
            if (s > 0 && i < playerArr.length && (monster = GameWorld.getMonster(s)) != null) {
                Monster clone = monster.getClone();
                clone.resumeHPMP();
                playerArr[i] = clone;
                clone.position = (byte) i;
            }
            i++;
        }
    }

    private Player[] getGroupNPCList() {
        Monster monster;
        short[] sArr = this.npcs;
        if (sArr == null) {
            return null;
        }
        Player[] playerArr = new Player[sArr.length];
        int i = 0;
        while (true) {
            short[] sArr2 = this.npcs;
            if (i >= sArr2.length) {
                return playerArr;
            }
            short s = sArr2[i];
            if (s > 0 && (monster = GameWorld.getMonster(s)) != null) {
                Monster clone = monster.getClone();
                clone.resumeHPMP();
                playerArr[i] = clone;
            }
            i++;
        }
    }

    public static Player[] getLocalBattlePlayerList(Player player, MonsterGroup monsterGroup) {
        int i;
        if (player == null || monsterGroup == null) {
            return null;
        }
        Player[] playerArr = new Player[34];
        monsterGroup.setGroupMonsterDataToBattle(playerArr);
        player.position = (byte) 25;
        playerArr[player.position] = player;
        MyPet myPet = (MyPet) player.getPet();
        if (myPet != null && myPet.isAlive()) {
            myPet.position = (byte) 24;
            playerArr[myPet.position] = myPet;
        }
        Model[] merList = player.getMerList();
        int i2 = 0;
        int i3 = 23;
        int i4 = 27;
        if (merList != null) {
            int i5 = 0;
            for (Model model : merList) {
                Mercenary mercenary = (Mercenary) model;
                if (mercenary != null) {
                    if ((i5 & 1) == 0) {
                        i = i3 - 2;
                    } else {
                        i = i3;
                        i3 = i4;
                        i4 += 2;
                    }
                    i5++;
                    if (i3 >= 0 && i3 < 34 && !Battle.isLeftSide(i3)) {
                        Mercenary mercenary2 = (Mercenary) mercenary.getClone();
                        mercenary2.worldMer = mercenary;
                        mercenary2.position = (byte) i3;
                        playerArr[mercenary2.position] = mercenary2;
                        Mercenary mercenary3 = (Mercenary) mercenary.getPet();
                        if (mercenary3 != null) {
                            Mercenary mercenary4 = (Mercenary) mercenary3.getClone();
                            mercenary4.worldMer = mercenary3;
                            mercenary4.position = (byte) (i3 - 1);
                            playerArr[mercenary4.position] = mercenary4;
                        }
                    }
                    i3 = i;
                }
            }
        }
        Player[] groupNPCList = monsterGroup.getGroupNPCList();
        if (groupNPCList != null) {
            while (i2 < groupNPCList.length) {
                Monster monster = (Monster) groupNPCList[i2];
                if (monster != null) {
                    int i6 = i2 >= 2 ? i4 : i3;
                    if ((i2 & 1) != 0) {
                        i6--;
                    }
                    if (i6 >= 0 && i6 < 34 && !Battle.isLeftSide(i6)) {
                        monster.position = (byte) i6;
                        playerArr[monster.position] = monster;
                    }
                }
                i2++;
            }
        }
        return playerArr;
    }

    public String getInfo() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.groupId != 0) {
            stringBuffer.append("怪物战斗组:" + this.groupId + "\n");
        }
        stringBuffer.append("战斗类型:" + Define.getMonsterGroupTypeString(this.type) + "\n");
        if (this.nextBattleGroupID != 0) {
            stringBuffer.append("下一场怪物战斗:" + this.nextBattleGroupID + "\n");
        }
        int i = 0;
        if (this.monsters.length > 0) {
            int i2 = 0;
            while (true) {
                short[] sArr = this.monsters;
                if (i2 >= sArr.length) {
                    break;
                }
                if (sArr[i2] != 0) {
                    stringBuffer.append("怪物" + (i2 + 1) + ":" + ((int) this.monsters[i2]) + "\n");
                }
                i2++;
            }
        }
        if (this.npcs.length > 0) {
            while (true) {
                short[] sArr2 = this.npcs;
                if (i >= sArr2.length) {
                    break;
                }
                if (sArr2[i] != 0) {
                    stringBuffer.append("NPC" + (i + 1) + ":" + ((int) this.npcs[i]) + "\n");
                }
                i++;
            }
        }
        return stringBuffer.toString();
    }
}
