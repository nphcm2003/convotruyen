package com.hz.battle;

import androidx.exifinterface.media.ExifInterface;
import com.hz.actor.Monster;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.core.Define;
import com.hz.core.Skill;
import com.hz.main.GameText;
import com.hz.main.GameWorld;
import com.hz.net.Message;
import com.hz.string.PowerString;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class MonsterAI {
    public static final int TARGET_ESCAPE = 100;
    public short id;
    public byte[] conType = null;
    public int[] conValue = null;
    public String[] msg = null;
    public Skill[] skill1 = null;
    public Skill[] skill2 = null;
    public byte[] targetType = null;
    public byte targetPos = 0;

    public Skill getBattleSkill(Battle battle, Monster monster) {
        Skill conSkill;
        byte[] bArr = this.conType;
        if (bArr != null && bArr.length > 0) {
            int length = bArr.length;
            this.targetPos = (byte) -1;
            monster.message = null;
            for (int i = 0; i < length; i++) {
                if (isValidConAI(battle, monster, i) && ((conSkill = getConSkill(battle, i)) == null || conSkill.type != 2)) {
                    this.targetPos = selectAttackTarget(battle, monster, i);
                    monster.message = this.msg[i];
                    return conSkill;
                }
            }
        }
        return null;
    }

    public Skill getAutoSkill(Battle battle, Monster monster) {
        Skill conSkill;
        byte[] bArr = this.conType;
        if (bArr != null && bArr.length > 0) {
            int length = bArr.length;
            monster.message = null;
            for (int i = 0; i < length; i++) {
                if (isValidConAI(battle, monster, i) && (conSkill = getConSkill(battle, i)) != null && conSkill.type == 2 && conSkill.useMP <= monster.get(3) && conSkill.isEnoughHP(monster)) {
                    monster.message = this.msg[i];
                    return conSkill;
                }
            }
        }
        return null;
    }

    private boolean isValidConAI(Battle battle, Monster monster, int i) {
        int leftPosNum = battle.getLeftPosNum();
        int i2 = 20;
        switch (this.conType[i]) {
            case 0:
                return true;
            case 1:
                return (monster.get(2) * 100) / monster.get(29) < this.conValue[i];
            case 2:
                return (monster.get(2) * 100) / monster.get(29) > this.conValue[i];
            case 3:
                return battle.randInt(100) < this.conValue[i];
            case 4:
                return this.conValue[i] <= battle.round;
            case 5:
                if (Battle.isLeftSide(monster.position)) {
                    leftPosNum = 34;
                } else {
                    i2 = 0;
                }
                return this.conValue[i] <= battle.getActivePlayerNum(i2, leftPosNum, false);
            case 6:
                if (Battle.isLeftSide(monster.position)) {
                    i2 = 0;
                } else {
                    leftPosNum = 34;
                }
                return this.conValue[i] <= battle.getActivePlayerNum(i2, leftPosNum, false);
            default:
                return false;
        }
    }

    private final Skill getConSkill(Battle battle, int i) {
        Skill[] skillArr;
        Skill[] skillArr2 = this.skill1;
        if (skillArr2 == null || skillArr2.length <= 0 || (skillArr = this.skill2) == null || skillArr.length <= 0) {
            return null;
        }
        Skill skill = skillArr2[i];
        Skill skill2 = skillArr[i];
        if (skill == null || skill2 == null) {
            return skill != null ? skill : skill2;
        }
        return (battle.random.nextInt() & 1) == 0 ? skill : skill2;
    }

    private byte selectAttackTarget(Battle battle, Monster monster, int i) {
        if (battle == null || monster == null || Tool.isArrayIndexOutOfBounds(i, this.targetType)) {
            return (byte) -1;
        }
        byte b = this.targetType[i];
        switch (b) {
            case 1:
                return selectValueTarget(battle, monster, b, true);
            case 2:
                return selectValueTarget(battle, monster, b, true);
            case 3:
                return selectValueTarget(battle, monster, b, true);
            case 4:
                return selectValueTarget(battle, monster, b, true);
            case 5:
                return selectValueTarget(battle, monster, b, true);
            case 6:
                return selectValueTarget(battle, monster, b, true);
            case 7:
                return selectValueTarget(battle, monster, b, false);
            case 8:
                return selectValueTarget(battle, monster, b, false);
            case 9:
                return selectValueTarget(battle, monster, b, false);
            case 10:
                return selectValueTarget(battle, monster, b, false);
            case 11:
                return selectRandTarget(battle, monster, true);
            case 12:
                return selectRandTarget(battle, monster, false);
            case 13:
                return monster.position;
            case 14:
                return selectRandDeadFriend(battle, monster);
            case 15:
                return selectRandActivePlayer(battle, monster);
            case 16:
                return (byte) 100;
            default:
                return (byte) -1;
        }
    }

    public static byte selectRandActivePlayer(Battle battle, Player player) {
        byte[] bArr = new byte[34];
        int i = 0;
        for (int i2 = 0; i2 < 34; i2++) {
            Player playerByPos = battle.getPlayerByPos(i2);
            if (battle.isValidBattlePlayer(playerByPos) && playerByPos.position != player.position && !Tool.isArrayIndexOutOfBounds(i, bArr)) {
                bArr[i] = playerByPos.position;
                i++;
            }
        }
        if (i <= 0) {
            return (byte) 0;
        }
        if (i == 1) {
            return bArr[0];
        }
        int iRandRange = battle.randRange(0, i - 1);
        return Tool.isArrayIndexOutOfBounds(iRandRange, bArr) ? (byte) 0 : bArr[iRandRange];
    }

    public static byte selectRandDeadFriend(Battle battle, Player player) {
        int i;
        int leftPosNum = battle.getLeftPosNum();
        if (Battle.isLeftSide(player.position)) {
            i = 0;
        } else {
            i = 20;
            leftPosNum = 34;
        }
        byte[] bArr = new byte[34];
        int i2 = 0;
        for (int i3 = i; i3 < leftPosNum; i3++) {
            Player playerByPos = battle.getPlayerByPos(i3);
            if (playerByPos != null && !playerByPos.isBattleStatus(1L) && playerByPos.isDead() && !Tool.isArrayIndexOutOfBounds(i2, bArr)) {
                bArr[i2] = playerByPos.position;
                i2++;
            }
        }
        if (i2 <= 0) {
            return (byte) i;
        }
        if (i2 == 1) {
            return bArr[0];
        }
        int iRandRange = battle.randRange(0, i2 - 1);
        return Tool.isArrayIndexOutOfBounds(iRandRange, bArr) ? (byte) i : bArr[iRandRange];
    }

    public static byte selectValueTarget(Battle battle, Player player, int i, boolean z) {
        int i2;
        int leftPosNum = battle.getLeftPosNum();
        int i3 = 20;
        if (!z ? Battle.isLeftSide(player.position) : !Battle.isLeftSide(player.position)) {
            i3 = 0;
        } else {
            leftPosNum = 34;
        }
        byte b = -1;
        int i4 = -1;
        while (i3 < leftPosNum) {
            Player playerByPos = battle.getPlayerByPos(i3);
            if (battle.isValidBattlePlayer(playerByPos)) {
                switch (i) {
                    case 1:
                    case 2:
                        i2 = playerByPos.get(63);
                        break;
                    case 3:
                    case 4:
                    case 7:
                    case 8:
                        i2 = playerByPos.get(2);
                        break;
                    case 5:
                    case 6:
                    case 9:
                    case 10:
                        i2 = playerByPos.get(31);
                        break;
                    default:
                        i2 = 0;
                        break;
                }
                if (i4 == -1) {
                    b = (byte) i3;
                    i4 = i2;
                }
                if ((i == 1 || i == 3 || i == 5 || i == 7 || i == 9) && i2 < i4) {
                    b = (byte) i3;
                    i4 = i2;
                }
                if ((i == 2 || i == 4 || i == 6 || i == 8 || i == 10) && i2 > i4) {
                    b = (byte) i3;
                    i4 = i2;
                }
            }
            i3++;
        }
        return b;
    }

    public static byte selectRandTarget(Battle battle, Player player, boolean z) {
        int leftPosNum = battle.getLeftPosNum();
        int i = 20;
        if (!z ? Battle.isLeftSide(player.position) : !Battle.isLeftSide(player.position)) {
            i = 0;
        } else {
            leftPosNum = 34;
        }
        byte[] bArr = new byte[34];
        int i2 = 0;
        for (int i3 = i; i3 < leftPosNum; i3++) {
            Player playerByPos = battle.getPlayerByPos(i3);
            if (battle.isValidBattlePlayer(playerByPos) && !Tool.isArrayIndexOutOfBounds(i2, bArr)) {
                bArr[i2] = playerByPos.position;
                i2++;
            }
        }
        if (i2 <= 0) {
            return (byte) i;
        }
        if (i2 == 1) {
            return bArr[0];
        }
        int iRandRange = battle.randRange(0, i2 - 1);
        return Tool.isArrayIndexOutOfBounds(iRandRange, bArr) ? (byte) i : bArr[iRandRange];
    }

    public static MonsterAI fromBytes(Message message, Vector vector) {
        MonsterAI monsterAI = new MonsterAI();
        monsterAI.id = message.getShort();
        int i = message.getByte();
        monsterAI.conType = new byte[i];
        monsterAI.conValue = new int[i];
        monsterAI.msg = new String[i];
        monsterAI.skill1 = new Skill[i];
        monsterAI.skill2 = new Skill[i];
        monsterAI.targetType = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            monsterAI.conType[i2] = message.getByte();
            monsterAI.conValue[i2] = message.getInt();
            monsterAI.msg[i2] = message.getString();
            monsterAI.skill1[i2] = GameWorld.getSkillById(vector, message.getShort(), message.getByte());
            monsterAI.skill2[i2] = GameWorld.getSkillById(vector, message.getShort(), message.getByte());
            monsterAI.targetType[i2] = message.getByte();
        }
        return monsterAI;
    }

    public static MonsterAI createMonsterAI(short s, Vector vector, Vector vector2) {
        MonsterAI monsterAI = new MonsterAI();
        monsterAI.id = s;
        if (vector != null) {
            int size = vector.size();
            monsterAI.conType = new byte[size];
            monsterAI.conValue = new int[size];
            monsterAI.msg = new String[size];
            monsterAI.skill1 = new Skill[size];
            monsterAI.skill2 = new Skill[size];
            monsterAI.targetType = new byte[size];
            for (int i = 0; i < size; i++) {
                String[] strArr = (String[]) vector.elementAt(i);
                if (strArr != null) {
                    monsterAI.conType[i] = (byte) Tool.parseInt(strArr[2]);
                    monsterAI.conValue[i] = Tool.parseInt(strArr[3]);
                    monsterAI.msg[i] = strArr[4];
                    monsterAI.skill1[i] = GameWorld.getSkillById(vector2, Tool.parseInt(strArr[5]), Tool.parseInt(strArr[6]));
                    monsterAI.skill2[i] = GameWorld.getSkillById(vector2, Tool.parseInt(strArr[7]), Tool.parseInt(strArr[8]));
                    monsterAI.targetType[i] = (byte) Tool.parseInt(strArr[9]);
                }
            }
        }
        return monsterAI;
    }

    public String getInfo() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.id != 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(PowerString.makeColorString(Utilities.manageString(GameText.STR_MONSTERAI_ID, ((int) this.id) + ""), 255));
            sb.append("\n");
            stringBuffer.append(sb.toString());
        }
        for (int i = 0; i < this.conType.length; i++) {
            StringBuilder sb2 = new StringBuilder(GameText.STR_CONDITION);
            sb2.append(Utilities.manageString(Define.getMonsterAIConditionString(this.conType[i]) + "", this.conValue[i] + ""));
            sb2.append("\n");
            stringBuffer.append(sb2.toString());
            if (this.msg[i] != null) {
                stringBuffer.append(GameText.STR_DIALOGUE + this.msg[i] + "\n");
            }
            if (this.skill1[i] != null) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(Utilities.manageString(GameText.STR_MONSTERAI_SKILL_INFO, new String[]{"1", ((int) this.skill1[i].level) + "", this.skill1[i].id + ""}));
                sb3.append("\n");
                stringBuffer.append(sb3.toString());
            }
            if (this.skill2[i] != null) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(Utilities.manageString(GameText.STR_MONSTERAI_SKILL_INFO, new String[]{ExifInterface.GPS_MEASUREMENT_2D, ((int) this.skill2[i].level) + "", this.skill2[i].id + ""}));
                sb4.append("\n");
                stringBuffer.append(sb4.toString());
            }
            if (this.targetType[i] != 0) {
                stringBuffer.append(GameText.STR_NPC_MISSION_DEST + Define.getMonsterAIString(this.targetType[i]) + "\n");
            }
            stringBuffer.append("\n");
        }
        return stringBuffer.toString();
    }
}
