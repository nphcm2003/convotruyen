package com.hz.actor;

import com.hz.battle.Battle;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.core.Buffer;
import com.hz.core.Define;
import com.hz.core.Item;
import com.hz.core.MessageFrame;
import com.hz.core.Mission;
import com.hz.core.PlayerBag;
import com.hz.core.PlayerTurnMonster;
import com.hz.core.Skill;
import com.hz.core.Talent;
import com.hz.core.TitleInfo;
import com.hz.main.Control;
import com.hz.main.GameCanvas;
import com.hz.main.GameText;
import com.hz.main.GameText2;
import com.hz.main.GameWorld;
import com.hz.main.WorldPanel;
import com.hz.net.Message;
import com.hz.sprite.GameSprite;
import com.hz.string.PowerString;
import com.hz.ui.UIHandler;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class Player extends Model {
    public static final int BSTATUS_ESCAPE = 1;
    public static final int MAX_AUTO_SKILL_COUNT = 4;
    public static final int MAX_LEARN_SKILL_SIZE = 20;
    public static final int MAX_MISSION_SIZE = 10;
    public int Pklosecount;
    public int Pkwincount;
    public short agi;
    public int arenaPoint;
    public byte arenaStutas;
    public int argo;
    public int atkMax;
    public int atkMin;
    public int atk_agi;
    public int atk_magic;
    public int atk_str;
    public byte atk_time;
    public Vector autoMoveControlList;
    public short[] autoSkillID;
    public int autoSkillID_Initiative;
    public long bStatus;
    public int back;
    public PlayerBag bag;
    public Vector battleBufferList;
    public Vector battleEffectSpriteList;
    public Vector battlePlanControlList;
    public GameSprite battleSprite;
    public int block;
    public int brkArmor;
    public int cityId;
    public int combatPoint;
    public short con;
    public int countryHonor;
    public byte countrypowerValue;
    public short cp;
    public short critical;
    public int def_agi;
    public int def_field;
    public int def_magic;
    public int def_str;
    public MessageFrame dialogAIFrame;
    public GameSprite dieSprite;
    public int dodge;
    public int exp;
    public int exp2;
    public long expExpireTime;
    public int expMax;
    public int expMax2;
    public int exp_up;
    private Vector fightPowerList;
    public int forceHit;
    public Vector formationList;
    public Skill formationSkill;
    public int heal_recovery;
    public String helpCountry;
    public int hitMagic;
    public int hitrate;
    public int hp;
    public int hpDisplay;
    public int hpMax;
    public int ignore_back;
    public int ignore_block;
    public int ignore_insight;
    public int ignore_magic_back;
    public int ignore_touch;
    public int ignore_wil;
    public short ilt;
    public int insight;
    public int integral;
    public short[] itemSetData;
    public int keepout_atk_time;
    public int killCount;
    public int life_absorption;
    public String lovePlayer;
    public int magic_back;
    public int magic_penetration;
    public int mana_absorption;
    public int mana_recovery;
    public byte masterFlag;
    public Mission[] missionList;
    public byte[] missionStatus;
    public int money1;
    public int money2;
    public int money3;
    public int mp;
    public int mpDisplay;
    public int mpMax;
    public int newReflection;
    public byte numBag;
    public byte numStroe;
    public int partnerId;
    public String partnerName;
    public PlayerTurnMonster playerTurnMonster;
    public byte position;
    public short power;
    public long powerExpireTime;
    public short powerValue;
    public int readAddValue;
    public int recovery;
    public Vector skillList;
    public int skyarenaPoint;
    public int sp;
    public int speed;
    public short str;
    public Vector talentList;
    public Vector<TitleInfo> titleInfos;
    public int totalOnline;
    public int tough;
    public int wil;
    public short wis;

    public static int getItemSetID(int i) {
        return (i >> 4) & 4095;
    }

    public static int getItemSetNum(int i) {
        return i & 15;
    }

    private static final long setIconValue(long j, long j2, long j3, long j4, long j5, long j6) {
        int i = (int) j3;
        long j7 = (j2 >> i) & j4;
        if (j7 <= 0) {
            return j;
        }
        long j8 = ((j7 & j4) << i) | ((~(j4 << i)) & j);
        if (j5 < 0) {
            return j8;
        }
        int i2 = (int) j5;
        return (j8 & (~(j6 << i2))) | ((((j2 >> i2) & j6) & j6) << i2);
    }

    public static short setItemSetDataKey(int i, int i2) {
        return (short) (((i & 4095) << 4) | (i2 & 15));
    }

    public boolean isAutoMove() {
        return !this.autoMoveControlList.isEmpty();
    }

    public boolean fromBytesByAutoMove(Message message) {
        if (message == null) {
            return false;
        }
        try {
            setPosition(getGx(), getGy());
            WorldPanel.clearMyMove();
            this.controlList.removeAllElements();
            this.autoMoveControlList.removeAllElements();
            byte b = message.getByte();
            for (int i = 0; i < b; i++) {
                byte b2 = message.getByte();
                byte b3 = message.getByte();
                short s = message.getShort();
                byte b4 = message.getByte();
                byte b5 = message.getByte();
                this.autoMoveControlList.addElement(Control.createMoveTo(this.id, b2, b3));
                this.autoMoveControlList.addElement(Control.createJumpMap(s, b4, b5));
            }
            Control controlCreateMoveTo = Control.createMoveTo(this.id, message.getByte(), message.getByte());
            controlCreateMoveTo.setAutoMoveEndStep();
            this.autoMoveControlList.addElement(controlCreateMoveTo);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.hz.actor.Model
    public void logic() {
        if (this.autoMoveControlList.size() > 0) {
            if (this.playerSprite != null) {
                this.playerSprite.action();
            }
            if (UIHandler.hasUI()) {
                return;
            }
            excuteControlList(this.autoMoveControlList);
            return;
        }
        super.logic();
    }

    @Override // com.hz.actor.Model
    public void clearAutoMoveList() {
        Vector vector = this.autoMoveControlList;
        if (vector == null) {
            return;
        }
        vector.removeAllElements();
        super.clearAutoMoveList();
    }

    public boolean addMission(Mission mission) {
        if (mission == null) {
            return false;
        }
        if (mission.isEscort()) {
            return true;
        }
        if (this.missionList == null) {
            this.missionList = new Mission[10];
        }
        if (getMissionById(mission.getId()) != null) {
            return false;
        }
        int i = 0;
        while (true) {
            Mission[] missionArr = this.missionList;
            if (i >= missionArr.length) {
                return false;
            }
            if (missionArr[i] == null) {
                missionArr[i] = mission;
                Mission.setNewRadar(mission);
                return true;
            }
            i++;
        }
    }

    public boolean deleteMission(Mission mission) {
        if (mission == null) {
            return false;
        }
        return deleteMission(mission.getId());
    }

    public boolean deleteMission(short s) {
        if (this.missionList == null) {
            return false;
        }
        int i = 0;
        while (true) {
            Mission[] missionArr = this.missionList;
            if (i >= missionArr.length) {
                return false;
            }
            Mission mission = missionArr[i];
            if (mission != null && mission.getId() == s) {
                mission.cleanKillMission();
                Mission.clearNewRadar(mission);
                this.missionList[i] = null;
                return true;
            }
            i++;
        }
    }

    public void submitMission(Mission mission) {
        if (mission == null) {
            return;
        }
        deleteMission(mission);
    }

    public void updateAllKillMission(int[] iArr, int[] iArr2, StringBuffer stringBuffer) {
        if (iArr == null || iArr2 == null || iArr.length != iArr2.length) {
            return;
        }
        for (int i = 0; i < iArr.length; i++) {
            int i2 = iArr[i];
            int i3 = 0;
            while (true) {
                Mission[] missionArr = this.missionList;
                if (i3 < missionArr.length) {
                    Mission mission = missionArr[i3];
                    if (mission != null) {
                        mission.updateKillMission(i2, iArr2[i], stringBuffer);
                    }
                    i3++;
                }
            }
        }
    }

    public void getMissionHaveItemDesc(int i, StringBuffer stringBuffer) {
        if (stringBuffer == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            Mission[] missionArr = this.missionList;
            if (i2 >= missionArr.length) {
                return;
            }
            Mission mission = missionArr[i2];
            if (mission != null) {
                mission.updateHaveItemDesc(i, stringBuffer);
            }
            i2++;
        }
    }

    public Mission getMissionById(short s) {
        if (this.missionList == null) {
            return null;
        }
        int i = 0;
        while (true) {
            Mission[] missionArr = this.missionList;
            if (i >= missionArr.length) {
                return null;
            }
            Mission mission = missionArr[i];
            if (mission != null && mission.getId() == s) {
                return mission;
            }
            i++;
        }
    }

    public boolean setBattleStatus(long j) {
        this.bStatus = j | this.bStatus;
        return true;
    }

    public void clearBattleStatus(long j) {
        this.bStatus = (~j) & this.bStatus;
    }

    public boolean isBattleStatus(long j) {
        return (j & this.bStatus) != 0;
    }

    public void checkBattleMsg(String str) {
        if (str == null || str.trim().length() <= 0) {
            return;
        }
        MessageFrame messageFrame = new MessageFrame(str, GameCanvas.SCREEN_WIDTH / 3, 1, 1, false);
        this.dialogAIFrame = messageFrame;
        messageFrame.setDrawCount(20);
    }

    public boolean isDead() {
        return this.hp <= 0;
    }

    public boolean isDeadDelay() {
        return isBattleStatus(Define.getBufferBitValue(29)) && !isTabStatus(536870912);
    }

    public boolean isDeadNoWithDelay() {
        return isDead() && !isDeadDelay();
    }

    public void copyBattleData(Player player) {
        if (player == null) {
            return;
        }
        this.hp = player.hp;
        this.mp = player.mp;
        this.position = player.position;
        this.bStatus = player.bStatus;
        this.battleBufferList = player.battleBufferList;
        this.argo = player.argo;
        this.hpMax = player.hpMax;
        this.mpMax = player.mpMax;
        this.speed = player.speed;
        this.atk_str = player.atk_str;
        this.atk_agi = player.atk_agi;
        this.atk_magic = player.atk_magic;
        this.atk_time = player.atk_time;
        this.def_str = player.def_str;
        this.def_agi = player.def_agi;
        this.def_magic = player.def_magic;
        this.dodge = player.dodge;
        this.hitrate = player.hitrate;
        this.hitMagic = player.hitMagic;
        this.critical = player.critical;
        this.forceHit = player.forceHit;
        this.wil = player.wil;
        this.tough = player.tough;
        this.block = player.block;
        this.brkArmor = player.brkArmor;
        this.insight = player.insight;
        this.def_field = player.def_field;
        this.back = player.back;
        this.magic_back = player.magic_back;
        this.life_absorption = player.life_absorption;
        this.mana_absorption = player.mana_absorption;
        this.magic_penetration = player.magic_penetration;
        this.heal_recovery = player.heal_recovery;
        this.mana_recovery = player.mana_recovery;
        this.recovery = player.recovery;
        this.fightPowerList = player.fightPowerList;
        this.keepout_atk_time = player.keepout_atk_time;
    }

    public void resetBattleBuffer() {
        this.bStatus = 0L;
        this.battleBufferList = null;
        this.argo = 0;
        this.hpMax = 0;
        this.mpMax = 0;
        this.speed = 0;
        this.atk_str = 0;
        this.atk_agi = 0;
        this.atk_magic = 0;
        this.atk_time = (byte) 0;
        this.def_str = 0;
        this.def_agi = 0;
        this.def_magic = 0;
        this.dodge = 0;
        this.hitrate = 0;
        this.hitMagic = 0;
        this.critical = (short) 0;
        this.forceHit = 0;
        this.wil = 0;
        this.tough = 0;
        this.block = 0;
        this.brkArmor = 0;
        this.insight = 0;
        this.def_field = 0;
        this.back = 0;
        this.magic_back = 0;
        this.life_absorption = 0;
        this.mana_absorption = 0;
        this.magic_penetration = 0;
        this.heal_recovery = 0;
        this.mana_recovery = 0;
        this.recovery = 0;
        this.keepout_atk_time = 0;
        setTabStatus(false, 134217728);
        setTabStatus(false, 268435456);
        setTabStatus(false, 536870912);
    }

    public void clearBufferList(boolean z) {
        Vector vector = this.battleBufferList;
        if (vector == null) {
            return;
        }
        for (int size = vector.size() - 1; size >= 0; size--) {
            Buffer buffer = (Buffer) this.battleBufferList.elementAt(size);
            if (buffer != null && (z || !buffer.isCannotReliveStatus())) {
                buffer.destroy(this);
                this.battleBufferList.removeElement(buffer);
                clearBattleStatus(Define.getBufferBitValue(buffer.getStatus()));
            }
        }
        if (this.battleBufferList.size() <= 0) {
            this.battleBufferList = null;
        }
    }

    public void doKeepAtkTime(Battle battle) {
        addValue(250, -1);
        Vector vector = this.battleBufferList;
        if (vector != null) {
            for (int size = vector.size() - 1; size >= 0; size--) {
                Buffer buffer = (Buffer) this.battleBufferList.elementAt(size);
                if (buffer != null && buffer.useKeeAtkTime()) {
                    return;
                }
            }
        }
    }

    public void addBuffer(Buffer buffer) {
        if (buffer == null) {
            return;
        }
        if (this.battleBufferList == null) {
            this.battleBufferList = new Vector();
        }
        if (buffer.isClearStatusBitBuffer()) {
            this.battleBufferList.insertElementAt(buffer, 0);
            return;
        }
        boolean battleStatus = setBattleStatus(Define.getBufferBitValue(buffer.getStatus()));
        if (!battleStatus) {
            buffer.clearStatus();
        } else {
            checkBufferSize(buffer);
        }
        this.battleBufferList.addElement(buffer);
        if (battleStatus) {
            setBattleStatus(Define.getBufferBitValue(buffer.getStatus()));
        }
    }

    public Buffer getbuffer(byte b) {
        if (this.battleBufferList.size() <= 0) {
            return null;
        }
        for (int size = this.battleBufferList.size() - 1; size >= 0; size--) {
            Buffer buffer = (Buffer) this.battleBufferList.elementAt(size);
            if (buffer != null && buffer.getStatus() != 0 && buffer.getStatus() == b) {
                return buffer;
            }
        }
        return null;
    }

    private final void checkBufferSize(Buffer buffer) {
        byte status;
        if (buffer.getStatus() == 0) {
            return;
        }
        int size = this.battleBufferList.size() - 1;
        int i = 0;
        while (true) {
            if (size < 0) {
                status = 0;
                break;
            }
            Buffer buffer2 = (Buffer) this.battleBufferList.elementAt(size);
            if (buffer2 != null && buffer2.getStatus() != 0) {
                if (buffer.isDieStatus() && buffer2.isDieStatus()) {
                    clearBattleStatus(Define.getBufferBitValue(buffer2.getStatus()));
                    buffer2.destroy(this);
                    this.battleBufferList.removeElement(buffer2);
                } else if (Define.getBufferType(buffer2.getStatus()) == Define.getBufferType(buffer.getStatus()) && (i = i + 1) >= 3) {
                    status = buffer2.getStatus();
                    buffer2.destroy(this);
                    this.battleBufferList.removeElement(buffer2);
                    break;
                }
            }
            size--;
        }
        if (status == 0) {
            return;
        }
        for (int i2 = 0; i2 < this.battleBufferList.size(); i2++) {
            Buffer buffer3 = (Buffer) this.battleBufferList.elementAt(i2);
            if (buffer3 != null && buffer3.getStatus() == status) {
                return;
            }
        }
        clearBattleStatus(Define.getBufferBitValue(status));
    }

    public void removeBufferByStatus(byte b) {
        Vector vector = this.battleBufferList;
        if (vector == null) {
            return;
        }
        for (int size = vector.size() - 1; size >= 0; size--) {
            Buffer buffer = (Buffer) this.battleBufferList.elementAt(size);
            if (buffer != null && buffer.isSameStatusType(b)) {
                buffer.destroy(this);
                this.battleBufferList.removeElement(buffer);
                clearBattleStatus(Define.getBufferBitValue(buffer.getStatus()));
            }
        }
    }

    public Vector runBufferList(boolean z) {
        if (this.battleBufferList == null) {
            return null;
        }
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        for (int i = 0; i < this.battleBufferList.size(); i++) {
            Buffer buffer = (Buffer) this.battleBufferList.elementAt(i);
            if (buffer != null) {
                if (z) {
                    buffer.run(this, vector);
                    if (this.battleBufferList == null) {
                        return vector;
                    }
                    if (buffer.isClearStatusBitBuffer()) {
                        for (int i2 = i + 1; i2 < this.battleBufferList.size(); i2++) {
                            Buffer buffer2 = (Buffer) this.battleBufferList.elementAt(i2);
                            if (buffer2 != null && buffer2.isSameStatusType((byte) buffer.getAddValue())) {
                                buffer2.finish();
                                vector2.addElement(buffer2);
                            }
                        }
                    }
                } else if (buffer.getLastTime() <= 0) {
                    vector2.addElement(buffer);
                }
            }
        }
        int size = vector2.size();
        if (size <= 0) {
            return vector;
        }
        for (int i3 = 0; i3 < size; i3++) {
            Buffer buffer3 = (Buffer) vector2.elementAt(i3);
            buffer3.destroy(this);
            this.battleBufferList.removeElement(buffer3);
            clearBattleStatus(Define.getBufferBitValue(buffer3.getStatus()));
        }
        for (int i4 = 0; i4 < this.battleBufferList.size(); i4++) {
            Buffer buffer4 = (Buffer) this.battleBufferList.elementAt(i4);
            if (buffer4 != null) {
                setBattleStatus(Define.getBufferBitValue(buffer4.getStatus()));
            }
        }
        return vector;
    }

    public byte getAttakAnimePos() {
        int equipWeaponType = getEquipWeaponType();
        return (equipWeaponType == 21 || equipWeaponType == 22 || equipWeaponType == 23 || equipWeaponType == 19 || equipWeaponType == 34 || equipWeaponType == 35 || equipWeaponType == 36 || equipWeaponType == 39) ? (byte) 0 : (byte) 1;
    }

    public int getAttackRangeAnime() {
        int equipWeaponType = getEquipWeaponType();
        return (equipWeaponType == 21 || equipWeaponType == 22) ? 1301 : 0;
    }

    public int setAutoSkillActive(int i) {
        if (this.autoSkillID == null) {
            return -2;
        }
        int i2 = 0;
        while (true) {
            short[] sArr = this.autoSkillID;
            if (i2 >= sArr.length) {
                return -1;
            }
            if (sArr[i2] == 0) {
                sArr[i2] = (short) i;
                return i2;
            }
            i2++;
        }
    }

    public int setAutoSkillInvalid(int i) {
        if (this.autoSkillID == null) {
            return -2;
        }
        int i2 = -1;
        int i3 = 0;
        boolean z = false;
        while (true) {
            short[] sArr = this.autoSkillID;
            if (i3 >= sArr.length) {
                return i2;
            }
            if (sArr[i3] == i) {
                sArr[i3] = 0;
                i2 = i3;
                z = true;
            }
            if (z) {
                if (i3 < sArr.length - 1) {
                    sArr[i3] = sArr[i3 + 1];
                } else {
                    sArr[i3] = 0;
                }
            }
            i3++;
        }
    }

    public int isAutoSkill(int i) {
        int i2 = 0;
        while (true) {
            short[] sArr = this.autoSkillID;
            if (i2 >= sArr.length) {
                return -1;
            }
            if (sArr[i2] == i) {
                return i2;
            }
            i2++;
        }
    }

    public int getAutoSkillCount() {
        int i = 0;
        int i2 = 0;
        while (true) {
            short[] sArr = this.autoSkillID;
            if (i >= sArr.length) {
                return i2;
            }
            if (sArr[i] > 0) {
                i2++;
            }
            i++;
        }
    }

    public boolean isPower() {
        short s = this.power;
        return s != 255 && s > 0;
    }

    public boolean isHasCountrypower() {
        return this.countrypowerValue > 0;
    }

    public void clearFightPower() {
        this.fightPowerList.removeAllElements();
    }

    public void addFightPower(int i, int i2) {
        this.fightPowerList.addElement(new short[]{(short) i, (short) i2});
    }

    public int getPowerValueByBuffer(int i) {
        int iShortValue = this.power == i ? this.powerValue : 0;
        for (TitleInfo titleInfo : this.titleInfos) {
            if (titleInfo.getPower().shortValue() == i) {
                iShortValue += titleInfo.getPowervalue().shortValue();
            }
        }
        for (int i2 = 0; i2 < this.fightPowerList.size(); i2++) {
            short[] sArr = (short[]) this.fightPowerList.elementAt(i2);
            if (sArr[0] == i) {
                iShortValue += sArr[1];
            }
        }
        return iShortValue + getCountryBuffer(i);
    }

    public Player() {
        super((byte) 3);
        this.autoMoveControlList = new Vector();
        this.skillList = new Vector();
        this.talentList = new Vector();
        this.formationList = new Vector();
        this.formationSkill = null;
        this.autoSkillID_Initiative = -1;
        this.titleInfos = new Vector<>();
        this.fightPowerList = new Vector();
    }

    public String getPKWin() {
        if (this.Pkwincount + this.Pklosecount <= 0) {
            return "0%";
        }
        StringBuilder sb = new StringBuilder();
        int i = this.Pkwincount;
        sb.append((i * 100) / (i + this.Pklosecount));
        sb.append("%");
        return sb.toString();
    }

    public String getMasterFlag() {
        byte b = this.masterFlag;
        if (b == 1) {
            return GameText.STR_LIST_DESC_RELATION_MASTER;
        }
        if (b == 2) {
            return GameText.STR_LIST_DESC_RELATION_PRENTICE;
        }
        return "Không";
    }

    public boolean isMaster() {
        return this.masterFlag == 1;
    }

    public static void fromBytes(Message message, Player player) {
        player.setId(message.getInt());
        player.setName(message.getString());
        player.setIp(message.getString());
        player.setInfo(message.getString());
        player.setTitle(message.getString());
        player.setSex(message.getByte());
        player.setRace(message.getByte());
        player.setJob(message.getByte());
        player.setLevel(message.getByte());
        player.setLevel2(message.getByte());
        player.exp2 = message.getInt();
        player.expMax2 = message.getInt();
        long j = message.getLong();
        long j2 = message.getLong();
        long j3 = message.getLong();
        player.setIcon1(j);
        player.setIcon2(j2);
        player.setIcon3(j3);
        player.setSetting(message.getInt());
        player.setStatus(message.getInt());
        player.setMode(message.getByte());
        int i = message.getInt();
        player.setCountryId(i);
        if (i >= 0) {
            player.setCountryName(message.getString());
            player.setCountryRank(message.getByte());
        }
        player.exp = message.getInt();
        player.expMax = message.getInt();
        player.hp = message.getInt();
        player.mp = message.getInt();
        player.cp = message.getShort();
        player.sp = message.getInt();
        player.str = message.getShort();
        player.con = message.getShort();
        player.agi = message.getShort();
        player.ilt = message.getShort();
        player.wis = message.getShort();
        player.money1 = message.getInt();
        player.money2 = message.getInt();
        player.money3 = message.getInt();
        player.numBag = message.getByte();
        player.numStroe = message.getByte();
        player.countryHonor = message.getInt();
        player.cityId = message.getInt();
        player.killCount = message.getInt();
        player.Pkwincount = message.getInt();
        player.Pklosecount = message.getInt();
        player.masterFlag = message.getByte();
        int i2 = message.getInt();
        player.partnerId = i2;
        if (i2 >= 0) {
            player.partnerName = message.getString();
        }
        player.helpCountry = message.getString();
        player.lovePlayer = message.getString();
        player.integral = message.getInt();
        player.arenaPoint = message.getInt();
        player.skyarenaPoint = message.getInt();
        player.combatPoint = message.getInt();
        player.ignore_back = message.getInt();
        player.ignore_magic_back = message.getInt();
        player.ignore_block = message.getInt();
        player.ignore_insight = message.getInt();
        player.ignore_wil = message.getInt();
        player.ignore_touch = message.getInt();
        player.vipLevel = message.getByte();
        player.vipLevel2 = message.getByte();
        player.vipLevel3 = message.getByte();
        if (GameWorld.isQQVip) {
            player.setIsVIPActive(message.getByte());
        }
        player.vip2LevelOverdue = message.getByte();
        player.setMaxVIP(message.getByte());
        player.superQqLevel = message.getByte();
        int i3 = message.getByte();
        player.autoSkillID = new short[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            player.autoSkillID[i4] = message.getShort();
        }
        player.autoSkillID_Initiative = message.getShort();
        player.fromItemSetData(message);
        player.power = Tool.byte2short(message.getByte());
        player.powerValue = message.getShort();
        byte b = message.getByte();
        Vector<TitleInfo> vector = new Vector<>();
        for (int i5 = 0; i5 < b; i5++) {
            vector.add(new TitleInfo(Short.valueOf(Tool.byte2short(message.getByte())), Short.valueOf(message.getShort())));
        }
        player.titleInfos = vector;
        player.countrypowerValue = message.getByte();
        player.setEnchantValue(message.getInt());
        player.MoveWarehouseLevel = message.getByte();
    }

    public void fromItemSetData(Message message) {
        int i = message.getByte();
        this.itemSetData = new short[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.itemSetData[i2] = message.getShort();
        }
    }

    public void setMoneyByType(int i, int i2) {
        setMoneyByType(i, i2, null);
    }

    public void setMoneyByType(int i, int i2, StringBuffer stringBuffer) {
        switch (i) {
            case 11:
                if (this.money1 != i2 && stringBuffer != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(PowerString.makeColorString(GameText.STR_MONEY1 + (i2 - this.money1), 16776960));
                    sb.append("\n");
                    stringBuffer.append(sb.toString());
                }
                this.money1 = i2;
                break;
            case 12:
                if (this.money2 != i2 && stringBuffer != null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(PowerString.makeColorString(GameText.STR_MONEY2 + (i2 - this.money2), Utilities.COLOR_MONEY2));
                    sb2.append("\n");
                    stringBuffer.append(sb2.toString());
                }
                this.money2 = i2;
                break;
            case 13:
                if (this.money3 != i2 && stringBuffer != null) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(PowerString.makeColorString(GameText.STR_MONEY3 + (i2 - this.money3), Utilities.COLOR_MONEY3));
                    sb3.append("\n");
                    stringBuffer.append(sb3.toString());
                }
                this.money3 = i2;
                break;
        }
    }

    public void addValue(int i, String str) {
        if (i == 66) {
            this.helpCountry = str;
        } else if (i == 67) {
            this.lovePlayer = str;
        } else {
            if (i != 69) {
                return;
            }
            this.partnerName = str;
        }
    }

    @Override // com.hz.actor.Model
    public void addValue(int i, int i2) {
        this.readAddValue = i2;
        if (i == 15) {
            this.numStroe = (byte) Tool.sumValue(this.numStroe, i2, 0, 60);
            return;
        }
        if (i == 16) {
            this.countryHonor = Tool.sumValue(this.countryHonor, i2, 0, Integer.MAX_VALUE);
            return;
        }
        if (i == 22) {
            this.partnerId = i2;
            return;
        }
        if (i == 31) {
            int i3 = this.speed;
            int iSumValue = Tool.sumValue(i3, i2, 0, 1000000);
            this.speed = iSumValue;
            this.readAddValue = iSumValue - i3;
            return;
        }
        if (i == 63) {
            this.argo = Tool.sumValue(this.argo, i2, -100000, 100000);
            return;
        }
        if (i == 65) {
            this.masterFlag = (byte) i2;
            return;
        }
        if (i == 119) {
            this.exp2 = Tool.sumValue(this.exp2, i2, 0, this.expMax2);
            return;
        }
        if (i == 122) {
            this.combatPoint = i2;
            return;
        }
        if (i == 250) {
            int i4 = this.keepout_atk_time;
            int iSumValue2 = Tool.sumValue(i4, i2, 0, 100);
            this.keepout_atk_time = iSumValue2;
            this.readAddValue = iSumValue2 - i4;
            return;
        }
        if (i == 48) {
            int i5 = this.wil;
            int iSumValue3 = Tool.sumValue(i5, i2, 0, 1000000);
            this.wil = iSumValue3;
            this.readAddValue = iSumValue3 - i5;
            return;
        }
        if (i == 49) {
            int i6 = this.tough;
            int iSumValue4 = Tool.sumValue(i6, i2, 0, 1000000);
            this.tough = iSumValue4;
            this.readAddValue = iSumValue4 - i6;
            return;
        }
        if (i == 91) {
            this.hpDisplay = Tool.sumValue(this.hpDisplay, i2, 0, get(29));
            return;
        }
        if (i != 92) {
            switch (i) {
                case 0:
                    this.exp = Tool.sumValue(this.exp, i2, 0, this.expMax);
                    break;
                case 1:
                    this.expMax = Tool.sumValue(this.expMax, i2, 0, Integer.MAX_VALUE);
                    break;
                case 2:
                    this.hp = Tool.sumValue(this.hp, i2, 0, get(29));
                    break;
                case 3:
                    this.mp = Tool.sumValue(this.mp, i2, 0, get(30));
                    break;
                case 4:
                    this.cp = (short) Tool.sumValue(this.cp, i2, 0, 32767);
                    break;
                case 5:
                    this.sp = Tool.sumValue(this.sp, i2, 0, Integer.MAX_VALUE);
                    break;
                case 6:
                    this.str = (short) Tool.sumValue(this.str, i2, 0, 32767);
                    int i7 = get(29);
                    if (this.hp > i7) {
                        this.hp = i7;
                    }
                    break;
                case 7:
                    this.con = (short) Tool.sumValue(this.con, i2, 0, 32767);
                    int i8 = get(29);
                    if (this.hp > i8) {
                        this.hp = i8;
                    }
                    break;
                case 8:
                    this.agi = (short) Tool.sumValue(this.agi, i2, 0, 32767);
                    break;
                case 9:
                    this.ilt = (short) Tool.sumValue(this.ilt, i2, 0, 32767);
                    int i9 = get(30);
                    if (this.mp > i9) {
                        this.mp = i9;
                    }
                    break;
                case 10:
                    this.wis = (short) Tool.sumValue(this.wis, i2, 0, 32767);
                    int i10 = get(30);
                    if (this.mp > i10) {
                        this.mp = i10;
                    }
                    break;
                case 11:
                    this.money1 = Tool.sumValue(this.money1, i2, 0, Integer.MAX_VALUE);
                    break;
                case 12:
                    this.money2 = Tool.sumValue(this.money2, i2, 0, Integer.MAX_VALUE);
                    break;
                case 13:
                    int i11 = this.money3;
                    if (i11 > 0 && i2 > 0 && i11 + i2 < 0) {
                        this.money3 = Integer.MAX_VALUE;
                    } else {
                        int i12 = i11 + i2;
                        this.money3 = i12;
                        if (i12 < 0) {
                            this.money3 = 0;
                        }
                    }
                    break;
                default:
                    switch (i) {
                        case 18:
                            this.killCount = Tool.sumValue(this.killCount, i2, 0, Integer.MAX_VALUE);
                            break;
                        case 19:
                            this.Pkwincount = Tool.sumValue(this.Pkwincount, i2, 0, Integer.MAX_VALUE);
                            break;
                        case 20:
                            this.Pklosecount = Tool.sumValue(this.Pklosecount, i2, 0, Integer.MAX_VALUE);
                            break;
                        default:
                            switch (i) {
                                case 35:
                                    byte b = this.atk_time;
                                    byte bSumValue = (byte) Tool.sumValue(b, i2, 0, 99);
                                    this.atk_time = bSumValue;
                                    this.readAddValue = bSumValue - b;
                                    break;
                                case 36:
                                    int i13 = this.atk_str;
                                    int iSumValue5 = Tool.sumValue(i13, i2, 0, 1000000);
                                    this.atk_str = iSumValue5;
                                    this.readAddValue = iSumValue5 - i13;
                                    break;
                                case 37:
                                    int i14 = this.atk_agi;
                                    int iSumValue6 = Tool.sumValue(i14, i2, 0, 1000000);
                                    this.atk_agi = iSumValue6;
                                    this.readAddValue = iSumValue6 - i14;
                                    break;
                                case 38:
                                    int i15 = this.atk_magic;
                                    int iSumValue7 = Tool.sumValue(i15, i2, 0, 1000000);
                                    this.atk_magic = iSumValue7;
                                    this.readAddValue = iSumValue7 - i15;
                                    break;
                                case 39:
                                    int i16 = this.def_str;
                                    int iSumValue8 = Tool.sumValue(i16, i2, 0, 1000000);
                                    this.def_str = iSumValue8;
                                    this.readAddValue = iSumValue8 - i16;
                                    break;
                                case 40:
                                    int i17 = this.def_agi;
                                    int iSumValue9 = Tool.sumValue(i17, i2, 0, 1000000);
                                    this.def_agi = iSumValue9;
                                    this.readAddValue = iSumValue9 - i17;
                                    break;
                                case 41:
                                    int i18 = this.def_magic;
                                    int iSumValue10 = Tool.sumValue(i18, i2, 0, 1000000);
                                    this.def_magic = iSumValue10;
                                    this.readAddValue = iSumValue10 - i18;
                                    break;
                                case 42:
                                    int i19 = this.dodge;
                                    int iSumValue11 = Tool.sumValue(i19, i2, 0, 1000000);
                                    this.dodge = iSumValue11;
                                    this.readAddValue = iSumValue11 - i19;
                                    break;
                                case 43:
                                    int i20 = this.hitrate;
                                    int iSumValue12 = Tool.sumValue(i20, i2, 0, 1000000);
                                    this.hitrate = iSumValue12;
                                    this.readAddValue = iSumValue12 - i20;
                                    break;
                                case 44:
                                    int i21 = this.hitMagic;
                                    int iSumValue13 = Tool.sumValue(i21, i2, 0, 1000000);
                                    this.hitMagic = iSumValue13;
                                    this.readAddValue = iSumValue13 - i21;
                                    break;
                                case 45:
                                    short s = this.critical;
                                    short sSumValue = (short) Tool.sumValue(s, i2, 0, 1000000);
                                    this.critical = sSumValue;
                                    this.readAddValue = sSumValue - s;
                                    break;
                                case 46:
                                    int i22 = this.forceHit;
                                    int iSumValue14 = Tool.sumValue(i22, i2, 0, 1000000);
                                    this.forceHit = iSumValue14;
                                    this.readAddValue = iSumValue14 - i22;
                                    break;
                                default:
                                    switch (i) {
                                        case 51:
                                            int i23 = this.block;
                                            int iSumValue15 = Tool.sumValue(i23, i2, 0, 1000000);
                                            this.block = iSumValue15;
                                            this.readAddValue = iSumValue15 - i23;
                                            break;
                                        case 52:
                                            int i24 = this.brkArmor;
                                            int iSumValue16 = Tool.sumValue(i24, i2, 0, 1000000);
                                            this.brkArmor = iSumValue16;
                                            this.readAddValue = iSumValue16 - i24;
                                            break;
                                        case 53:
                                            int i25 = this.insight;
                                            int iSumValue17 = Tool.sumValue(i25, i2, 0, 1000000);
                                            this.insight = iSumValue17;
                                            this.readAddValue = iSumValue17 - i25;
                                            break;
                                        case 54:
                                            int i26 = this.def_field;
                                            int iSumValue18 = Tool.sumValue(i26, i2, -999999, 1000000);
                                            this.def_field = iSumValue18;
                                            this.readAddValue = iSumValue18 - i26;
                                            break;
                                        case 55:
                                            int i27 = this.back;
                                            int iSumValue19 = Tool.sumValue(i27, i2, 0, 1000000);
                                            this.back = iSumValue19;
                                            this.readAddValue = iSumValue19 - i27;
                                            break;
                                        case 56:
                                            int i28 = this.magic_back;
                                            int iSumValue20 = Tool.sumValue(i28, i2, 0, 1000000);
                                            this.magic_back = iSumValue20;
                                            this.readAddValue = iSumValue20 - i28;
                                            break;
                                        case 57:
                                            int i29 = this.life_absorption;
                                            int iSumValue21 = Tool.sumValue(i29, i2, 0, 1000000);
                                            this.life_absorption = iSumValue21;
                                            this.readAddValue = iSumValue21 - i29;
                                            break;
                                        case 58:
                                            int i30 = this.mana_absorption;
                                            int iSumValue22 = Tool.sumValue(i30, i2, 0, 1000000);
                                            this.mana_absorption = iSumValue22;
                                            this.readAddValue = iSumValue22 - i30;
                                            break;
                                        case 59:
                                            int i31 = this.magic_penetration;
                                            int iSumValue23 = Tool.sumValue(i31, i2, 0, 1000000);
                                            this.magic_penetration = iSumValue23;
                                            this.readAddValue = iSumValue23 - i31;
                                            break;
                                        case 60:
                                            int i32 = this.heal_recovery;
                                            int iSumValue24 = Tool.sumValue(i32, i2, -999999, 1000000);
                                            this.heal_recovery = iSumValue24;
                                            this.readAddValue = iSumValue24 - i32;
                                            break;
                                        case 61:
                                            int i33 = this.mana_recovery;
                                            int iSumValue25 = Tool.sumValue(i33, i2, -999999, 1000000);
                                            this.mana_recovery = iSumValue25;
                                            this.readAddValue = iSumValue25 - i33;
                                            break;
                                        default:
                                            switch (i) {
                                                case Model.SET_EXP /* 5001 */:
                                                    this.exp = i2;
                                                    break;
                                                case Model.SET_EXPMAX /* 5002 */:
                                                    this.expMax = i2;
                                                    break;
                                                case Model.SET_EXP2 /* 5003 */:
                                                    this.exp2 = i2;
                                                    break;
                                                case Model.SET_EXPMAX2 /* 5004 */:
                                                    this.expMax2 = i2;
                                                    break;
                                                default:
                                                    super.addValue(i, i2);
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
            return;
        }
        this.mpDisplay = Tool.sumValue(this.mpDisplay, i2, 0, get(30));
    }

    public int getOld(int i) {
        if (i == 29) {
            return getPowerValue(((get(7) * 65) / 10) + (get(6) * 3) + 100 + ((get(106) - 1) * 40), this.hpMax, 11, 12, (byte) 1, 1, 9999999);
        }
        if (i == 30) {
            return getPowerValue(((get(9) * 75) / 10) + ((get(10) * 35) / 10) + 50 + ((get(106) - 1) * 10), this.mpMax, 13, 14, (byte) 1, 1, 9999999);
        }
        return super.get(i);
    }

    @Override // com.hz.actor.Model
    public int get(int i) {
        int skillPowerValue;
        int iAddWeaponSkillDamageOrDur;
        int iAddWeaponSkillDamageOrDur2;
        int iAddWeaponSkillDamageOrDur3;
        int iAddWeaponSkillDamageOrDur4;
        int i2;
        int i3;
        if (i == 68) {
            return this.integral;
        }
        if (i == 122) {
            return this.combatPoint;
        }
        if (i == 250) {
            return getPowerValue(0, this.keepout_atk_time, 178, 0, (byte) 1, 0, 100);
        }
        if (i == 91) {
            return this.hpDisplay;
        }
        if (i == 92) {
            return this.mpDisplay;
        }
        if (i == 119) {
            return this.exp2;
        }
        if (i != 120) {
            switch (i) {
                case 0:
                    return this.exp;
                case 1:
                    return this.expMax;
                case 2:
                    return this.hp;
                case 3:
                    return this.mp;
                case 4:
                    return this.cp;
                case 5:
                    return this.sp;
                case 6:
                    return getBaseValue(this.str, 1, 2, (byte) 1, 0, 32767);
                case 7:
                    return getBaseValue(this.con, 3, 4, (byte) 1, 0, 32767);
                case 8:
                    return getBaseValue(this.agi, 5, 6, (byte) 1, 0, 32767);
                case 9:
                    return getBaseValue(this.ilt, 7, 8, (byte) 1, 0, 32767);
                case 10:
                    return getBaseValue(this.wis, 9, 10, (byte) 1, 0, 32767);
                case 11:
                    return this.money1;
                case 12:
                    return this.money2;
                case 13:
                    return this.money3;
                default:
                    switch (i) {
                        case 15:
                            return this.numStroe;
                        case 16:
                            return this.countryHonor;
                        case 17:
                            return this.cityId;
                        case 18:
                            return this.killCount;
                        case 19:
                            return this.Pkwincount;
                        case 20:
                            return this.Pklosecount;
                        case 21:
                            return this.totalOnline;
                        case 22:
                            return this.partnerId;
                        default:
                            int i4 = 0;
                            switch (i) {
                                case 29:
                                    return getPowerValue(((get(7) * 65) / 10) + (get(6) * 3) + 100 + (((get(106) + get(118)) - 1) * 40), this.hpMax, 11, 12, (byte) 1, 1, 9999999);
                                case 30:
                                    return getPowerValue(((get(9) * 75) / 10) + ((get(10) * 35) / 10) + 50 + (((get(106) + get(118)) - 1) * 10), this.mpMax, 13, 14, (byte) 1, 1, 9999999);
                                case 31:
                                    return getPowerValue((get(8) * 3) + ((get(10) * 15) / 10), this.speed, 53, 23, (byte) 1, 0, 1000000);
                                case 32:
                                    PlayerBag playerBag = this.bag;
                                    if (playerBag == null) {
                                        return 0;
                                    }
                                    return playerBag.get(8);
                                case 33:
                                    int i5 = get(73);
                                    int i6 = get(75);
                                    return i6 > i5 ? i6 : i5;
                                case 34:
                                    int i7 = get(74);
                                    int i8 = get(76);
                                    return i8 > i7 ? i8 : i7;
                                case 35:
                                    int equipWeaponType = getEquipWeaponType();
                                    if (equipWeaponType == -401) {
                                        skillPowerValue = getSkillPowerValue(1, 127) + 1 + getBagEquipPowerValue(127, true);
                                    } else {
                                        skillPowerValue = get(78) + get(77);
                                    }
                                    return Tool.sumValue(addWeaponSkillAtkTime(skillPowerValue, equipWeaponType), this.atk_time, 1, 99);
                                case 36:
                                    return getPowerValue((get(8) * 3) + (get(6) * 5), this.atk_str, 58, 28, (byte) 1, 0, 1000000, true);
                                case 37:
                                    return getPowerValue((get(6) * 5) + (get(8) * 5), this.atk_agi, 59, 29, (byte) 1, 0, 1000000, true);
                                case 38:
                                    return getPowerValue((((get(9) * 3) + (get(10) * 2)) * (get(44) + 900)) / 1000, this.atk_magic, 60, 30, (byte) 1, 0, 1000000);
                                case 39:
                                    int i9 = get(7) * 8;
                                    PlayerBag playerBag2 = this.bag;
                                    if (playerBag2 != null) {
                                        i9 += playerBag2.get(1);
                                    }
                                    return getPowerValue(i9, this.def_str, 61, 31, (byte) 1, 0, 65535);
                                case 40:
                                    int i10 = get(7) * 8;
                                    PlayerBag playerBag3 = this.bag;
                                    if (playerBag3 != null) {
                                        i10 += playerBag3.get(2);
                                    }
                                    return getPowerValue(i10, this.def_agi, 62, 32, (byte) 1, 0, 65535);
                                case 41:
                                    int i11 = ((get(10) * 2) + get(9)) * 2;
                                    PlayerBag playerBag4 = this.bag;
                                    if (playerBag4 != null) {
                                        i11 += playerBag4.get(3);
                                    }
                                    return getPowerValue(i11, this.def_magic, 63, 33, (byte) 1, 0, 65535);
                                case 42:
                                    return getPowerValue(((get(8) + get(10)) * 10) / 25, this.dodge, 55, 25, (byte) 1, 0, 32767);
                                case 43:
                                    PlayerBag playerBag5 = this.bag;
                                    if (playerBag5 != null) {
                                        int i12 = playerBag5.get(4, (short) 8);
                                        i4 = i12 >= 0 ? i12 : 0;
                                        int i13 = this.bag.get(4, (short) 10);
                                        if (i13 > 0 && (i4 <= 0 || i13 < i4)) {
                                            i4 = i13;
                                        }
                                        i4 += get(8) / 5;
                                    }
                                    return getPowerValue(i4, this.hitrate, 54, 24, (byte) 1, 0, 32767);
                                case 44:
                                    return getPowerValue(100, this.hitMagic, 56, 26, (byte) 1, 20, 32767);
                                case 45:
                                    return getPowerValue(0, this.critical, 57, 27, (byte) 1, 0, 32767);
                                case 46:
                                    return getPowerValue(30, this.forceHit, 76, 46, (byte) 1, 0, 70);
                                case 47:
                                    return this.exp_up;
                                case 48:
                                    return getPowerValue(((get(10) * 3) + get(9)) / 10, this.wil, 64, 34, (byte) 1, 0, 1000000);
                                case 49:
                                    return getPowerValue(((get(7) * 2) + get(6)) / 10, this.tough, 65, 35, (byte) 1, 0, 1000000);
                                default:
                                    switch (i) {
                                        case 51:
                                            return getPowerValue(get(8) / 5, this.block, 67, 37, (byte) 1, 0, 32767);
                                        case 52:
                                            return getPowerValue(get(8) + (get(6) * 3), this.brkArmor, 69, 39, (byte) 1, 0, 32767);
                                        case 53:
                                            return getPowerValue(((get(10) * 2) + get(9)) / 10, this.insight, 68, 38, (byte) 1, 0, 32767);
                                        case 54:
                                            return getPowerValue((get(9) * 2) + (get(10) * 3), this.def_field, 70, 40, (byte) 1, 0, 32767);
                                        case 55:
                                            return getPowerValue(0, this.back, 71, 41, (byte) 1, 0, 32767);
                                        case 56:
                                            return getPowerValue(0, this.magic_back, 72, 42, (byte) 1, 0, 32767);
                                        case 57:
                                            return getPowerValue(0, this.life_absorption, 73, 43, (byte) 1, 0, 1000);
                                        case 58:
                                            return getPowerValue(0, this.mana_absorption, 74, 44, (byte) 1, 0, 1000);
                                        case 59:
                                            return getPowerValue(get(10) + (get(9) * 2), this.magic_penetration, 75, 45, (byte) 1, 0, 32767);
                                        case 60:
                                            return getPowerValue(0, this.heal_recovery, 77, 47, (byte) 1, 0, 32767);
                                        case 61:
                                            return getPowerValue(0, this.mana_recovery, 78, 48, (byte) 1, 0, 32767);
                                        case 62:
                                            return this.recovery;
                                        case 63:
                                            return this.argo;
                                        case 64:
                                            return 70;
                                        default:
                                            switch (i) {
                                                case 71:
                                                    PlayerBag playerBag6 = this.bag;
                                                    if (playerBag6 == null) {
                                                        return -1;
                                                    }
                                                    return playerBag6.get(9, (short) 8);
                                                case 72:
                                                    PlayerBag playerBag7 = this.bag;
                                                    if (playerBag7 == null) {
                                                        return -1;
                                                    }
                                                    return playerBag7.get(9, (short) 10);
                                                case 73:
                                                    PlayerBag playerBag8 = this.bag;
                                                    if (playerBag8 != null) {
                                                        int i14 = playerBag8.get(5, (short) 8);
                                                        if (i14 < 0) {
                                                            i14 = 0;
                                                        }
                                                        iAddWeaponSkillDamageOrDur = addWeaponSkillDamageOrDur(i14, 8);
                                                    } else {
                                                        iAddWeaponSkillDamageOrDur = 0;
                                                    }
                                                    return Tool.sumValue(iAddWeaponSkillDamageOrDur, 0, 0, Model.MAX_ATK);
                                                case 74:
                                                    PlayerBag playerBag9 = this.bag;
                                                    if (playerBag9 != null) {
                                                        int i15 = playerBag9.get(6, (short) 8);
                                                        if (i15 < 0) {
                                                            i15 = 0;
                                                        }
                                                        iAddWeaponSkillDamageOrDur2 = addWeaponSkillDamageOrDur(i15, 8);
                                                    } else {
                                                        iAddWeaponSkillDamageOrDur2 = 0;
                                                    }
                                                    return Tool.sumValue(iAddWeaponSkillDamageOrDur2, 0, 0, Model.MAX_ATK);
                                                case 75:
                                                    PlayerBag playerBag10 = this.bag;
                                                    if (playerBag10 != null) {
                                                        int i16 = playerBag10.get(5, (short) 10);
                                                        if (i16 < 0) {
                                                            i16 = 0;
                                                        }
                                                        iAddWeaponSkillDamageOrDur3 = addWeaponSkillDamageOrDur(i16, 10);
                                                    } else {
                                                        iAddWeaponSkillDamageOrDur3 = 0;
                                                    }
                                                    return Tool.sumValue(iAddWeaponSkillDamageOrDur3, 0, 0, Model.MAX_ATK);
                                                case 76:
                                                    PlayerBag playerBag11 = this.bag;
                                                    if (playerBag11 != null) {
                                                        int i17 = playerBag11.get(6, (short) 10);
                                                        if (i17 < 0) {
                                                            i17 = 0;
                                                        }
                                                        iAddWeaponSkillDamageOrDur4 = addWeaponSkillDamageOrDur(i17, 10);
                                                    } else {
                                                        iAddWeaponSkillDamageOrDur4 = 0;
                                                    }
                                                    return Tool.sumValue(iAddWeaponSkillDamageOrDur4, 0, 0, Model.MAX_ATK);
                                                case 77:
                                                    PlayerBag playerBag12 = this.bag;
                                                    if (playerBag12 != null) {
                                                        i2 = playerBag12.get(7, (short) 8);
                                                        if (i2 < 0) {
                                                            return 0;
                                                        }
                                                    } else {
                                                        i2 = 0;
                                                    }
                                                    return Tool.sumValue(i2 + 1, 0, 1, 99);
                                                case 78:
                                                    PlayerBag playerBag13 = this.bag;
                                                    if (playerBag13 != null) {
                                                        i3 = playerBag13.get(7, (short) 10);
                                                        if (i3 < 0) {
                                                            return 0;
                                                        }
                                                    } else {
                                                        i3 = 0;
                                                    }
                                                    return Tool.sumValue(i3 + 1, 0, 1, 99);
                                                default:
                                                    switch (i) {
                                                        case 200:
                                                            return getPowerValue(0, 0, 168, 0, (byte) 1, 0, 32767);
                                                        case 201:
                                                            return getPowerValue(0, 0, 169, 0, (byte) 1, 0, 32767);
                                                        case 202:
                                                            return getPowerValue(0, 0, 170, 0, (byte) 1, 0, 32767);
                                                        case 203:
                                                            return getPowerValue(0, 0, 171, 0, (byte) 1, 0, 32767);
                                                        case 204:
                                                            return getPowerValue(0, 0, GameText.TI_ACCEPT, 0, (byte) 1, 0, 32767);
                                                        case 205:
                                                            return getPowerValue(0, 0, 173, 0, (byte) 1, 0, 32767);
                                                        default:
                                                            return super.get(i);
                                                    }
                                            }
                                    }
                            }
                    }
            }
        }
        return this.expMax2;
    }

    public int getSkillPowerValue(int i, int i2) {
        Vector vector;
        if (i2 <= 0 || (vector = this.skillList) == null || vector.size() == 0) {
            return 0;
        }
        int powerValue = 0;
        for (int i3 = 0; i3 < this.skillList.size(); i3++) {
            Skill skill = (Skill) this.skillList.elementAt(i3);
            if (skill != null && skill.type == i) {
                powerValue += skill.getPowerValue(i2);
            }
        }
        return powerValue;
    }

    public int addWeaponSkillDamageOrDur(int i, int i2) {
        int skillPowerValue;
        int bagEquipPowerValue;
        int i3 = 0;
        if (i == 0) {
            return 0;
        }
        PlayerBag playerBag = this.bag;
        Item item = playerBag != null ? playerBag.getItem(i2) : null;
        if (item == null) {
            return i;
        }
        byte b = item.type;
        switch (b) {
            case 13:
            case 14:
                skillPowerValue = getSkillPowerValue(1, 133) + getBagEquipPowerValue(133) + getSkillPowerValue(1, GameText.TI_LEAVE_COUNTRY);
                bagEquipPowerValue = getBagEquipPowerValue(GameText.TI_LEAVE_COUNTRY);
                i3 = skillPowerValue + bagEquipPowerValue;
                break;
            case 15:
            case 16:
                skillPowerValue = getSkillPowerValue(1, 134) + getBagEquipPowerValue(134) + getSkillPowerValue(1, GameText.TI_LEAVE_COUNTRY);
                bagEquipPowerValue = getBagEquipPowerValue(GameText.TI_LEAVE_COUNTRY);
                i3 = skillPowerValue + bagEquipPowerValue;
                break;
            case 17:
            case 18:
                skillPowerValue = getSkillPowerValue(1, 135) + getBagEquipPowerValue(135) + getSkillPowerValue(1, GameText.TI_LEAVE_COUNTRY);
                bagEquipPowerValue = getBagEquipPowerValue(GameText.TI_LEAVE_COUNTRY);
                i3 = skillPowerValue + bagEquipPowerValue;
                break;
            case 19:
                skillPowerValue = getSkillPowerValue(1, GameText.TI_SEE_PLAYER_SHOP) + getBagEquipPowerValue(GameText.TI_SEE_PLAYER_SHOP) + getSkillPowerValue(1, GameText.TI_DEL_MASTER);
                bagEquipPowerValue = getBagEquipPowerValue(GameText.TI_DEL_MASTER);
                i3 = skillPowerValue + bagEquipPowerValue;
                break;
            case 20:
                skillPowerValue = getSkillPowerValue(1, 136) + getBagEquipPowerValue(136) + getSkillPowerValue(1, GameText.TI_LEAVE_COUNTRY);
                bagEquipPowerValue = getBagEquipPowerValue(GameText.TI_LEAVE_COUNTRY);
                i3 = skillPowerValue + bagEquipPowerValue;
                break;
            case 21:
            case 22:
            case 23:
                skillPowerValue = getSkillPowerValue(1, 139) + getBagEquipPowerValue(139) + getSkillPowerValue(1, GameText.TI_LEAVE_COUNTRY);
                bagEquipPowerValue = getBagEquipPowerValue(GameText.TI_LEAVE_COUNTRY);
                i3 = skillPowerValue + bagEquipPowerValue;
                break;
            case 24:
                skillPowerValue = getSkillPowerValue(1, 140) + getBagEquipPowerValue(140) + getSkillPowerValue(1, GameText.TI_DEL_MASTER);
                bagEquipPowerValue = getBagEquipPowerValue(GameText.TI_DEL_MASTER);
                i3 = skillPowerValue + bagEquipPowerValue;
                break;
            default:
                switch (b) {
                    case 34:
                        skillPowerValue = getSkillPowerValue(1, 175) + getBagEquipPowerValue(175) + getSkillPowerValue(1, GameText.TI_DEL_MASTER);
                        bagEquipPowerValue = getBagEquipPowerValue(GameText.TI_DEL_MASTER);
                        break;
                    case 35:
                    case 36:
                        skillPowerValue = getSkillPowerValue(1, GameText.TI_VIP_ACTIVATE) + getBagEquipPowerValue(GameText.TI_VIP_ACTIVATE) + getSkillPowerValue(1, GameText.TI_LEAVE_COUNTRY);
                        bagEquipPowerValue = getBagEquipPowerValue(GameText.TI_LEAVE_COUNTRY);
                        break;
                    case 37:
                    case 38:
                        skillPowerValue = getSkillPowerValue(1, GameText.TI_SYSTEM_CHAT_SET) + getBagEquipPowerValue(GameText.TI_SYSTEM_CHAT_SET) + getSkillPowerValue(1, GameText.TI_DEL_MASTER);
                        bagEquipPowerValue = getBagEquipPowerValue(GameText.TI_DEL_MASTER);
                        break;
                    case 39:
                        skillPowerValue = getSkillPowerValue(1, GameText.TI_RELATION_FLY) + getBagEquipPowerValue(GameText.TI_RELATION_FLY) + getSkillPowerValue(1, GameText.TI_DEL_MASTER);
                        bagEquipPowerValue = getBagEquipPowerValue(GameText.TI_DEL_MASTER);
                        break;
                }
                i3 = skillPowerValue + bagEquipPowerValue;
                break;
        }
        int skillPowerValue2 = i3 + getSkillPowerValue(1, 141) + getBagEquipPowerValue(141);
        return skillPowerValue2 == 0 ? i : i + ((skillPowerValue2 * i) / 100);
    }

    public int addWeaponSkillAtkTime(int i, int i2) {
        int skillPowerValue;
        int bagEquipPowerValue;
        int i3;
        switch (i2) {
            case 13:
            case 14:
                skillPowerValue = getSkillPowerValue(1, 122);
                bagEquipPowerValue = getBagEquipPowerValue(122, true);
                i3 = bagEquipPowerValue + skillPowerValue;
                break;
            case 15:
            case 16:
                skillPowerValue = getSkillPowerValue(1, 123);
                bagEquipPowerValue = getBagEquipPowerValue(123, true);
                i3 = bagEquipPowerValue + skillPowerValue;
                break;
            case 17:
            case 18:
                skillPowerValue = getSkillPowerValue(1, 124);
                bagEquipPowerValue = getBagEquipPowerValue(124, true);
                i3 = bagEquipPowerValue + skillPowerValue;
                break;
            case 19:
                skillPowerValue = getSkillPowerValue(1, 126);
                bagEquipPowerValue = getBagEquipPowerValue(126, true);
                i3 = bagEquipPowerValue + skillPowerValue;
                break;
            case 20:
                skillPowerValue = getSkillPowerValue(1, 125);
                bagEquipPowerValue = getBagEquipPowerValue(125, true);
                i3 = bagEquipPowerValue + skillPowerValue;
                break;
            case 21:
            case 22:
            case 23:
                skillPowerValue = getSkillPowerValue(1, 128);
                bagEquipPowerValue = getBagEquipPowerValue(128, true);
                i3 = bagEquipPowerValue + skillPowerValue;
                break;
            case 24:
                skillPowerValue = getSkillPowerValue(1, 129);
                bagEquipPowerValue = getBagEquipPowerValue(129, true);
                i3 = bagEquipPowerValue + skillPowerValue;
                break;
            default:
                switch (i2) {
                    case 34:
                        skillPowerValue = getSkillPowerValue(1, 174);
                        bagEquipPowerValue = getBagEquipPowerValue(174, true);
                        i3 = bagEquipPowerValue + skillPowerValue;
                        break;
                    case 35:
                    case 36:
                        skillPowerValue = getSkillPowerValue(1, 190);
                        bagEquipPowerValue = getBagEquipPowerValue(190, true);
                        i3 = bagEquipPowerValue + skillPowerValue;
                        break;
                    case 37:
                    case 38:
                        skillPowerValue = getSkillPowerValue(1, GameText.TI_CHAT_SAME_CHANNEL);
                        bagEquipPowerValue = getBagEquipPowerValue(GameText.TI_CHAT_SAME_CHANNEL, true);
                        i3 = bagEquipPowerValue + skillPowerValue;
                        break;
                    case 39:
                        skillPowerValue = getSkillPowerValue(1, GameText.TI_DELETE_FRIEND);
                        bagEquipPowerValue = getBagEquipPowerValue(GameText.TI_DELETE_FRIEND, true);
                        i3 = bagEquipPowerValue + skillPowerValue;
                        break;
                    default:
                        i3 = 0;
                        break;
                }
                break;
        }
        return i + i3 + getSkillPowerValue(1, 130) + getBagEquipPowerValue(130, true);
    }

    public int getEquipWeaponType() {
        if (this.bag == null) {
            return Define.BACK_ERROR_NULL_HAND;
        }
        byte[] bArr = {8, 10};
        for (int i = 0; i < 2; i++) {
            Item item = this.bag.getItem(bArr[i]);
            if (item != null && item.durability > 0 && item.type != 24) {
                return item.type;
            }
        }
        return Define.BACK_ERROR_NULL_HAND;
    }

    public byte getAttackType(Skill skill) {
        int i;
        if (skill != null && skill != Skill.DUMMY_SKILL) {
            i = skill.get(1);
        } else {
            i = get(32);
        }
        return (byte) i;
    }

    public int getBagEquipPowerValue(int i) {
        return getBagEquipPowerValue(i, false);
    }

    public int getBagEquipPowerValue(int i, boolean z) {
        PlayerBag playerBag = this.bag;
        int i2 = 0;
        if (playerBag == null) {
            return 0;
        }
        int equipPowerValue = playerBag.getEquipPowerValue(i);
        if (this.itemSetData != null) {
            while (true) {
                short[] sArr = this.itemSetData;
                if (i2 >= sArr.length) {
                    break;
                }
                short s = sArr[i2];
                int i3 = i2 + 2;
                short s2 = sArr[i2 + 1];
                i2 += 3;
                short s3 = sArr[i3];
                if (s2 == i) {
                    if (this.bag.getEquipItemSetNum(getItemSetID(s)) >= getItemSetNum(s)) {
                        equipPowerValue += s3;
                    }
                }
            }
        }
        return z ? equipPowerValue + getPowerValueByBuffer(i) : equipPowerValue;
    }

    private int getBaseValue(int i, int i2, int i3, byte b, int i4, int i5) {
        int skillPowerValue = i + getSkillPowerValue(b, i2);
        int skillPowerValue2 = getSkillPowerValue(b, i3) + getBagEquipPowerValue(i3);
        int powerValueByBuffer = skillPowerValue + getPowerValueByBuffer(i2);
        int powerValueByBuffer2 = skillPowerValue2 + getPowerValueByBuffer(i3);
        Skill skill = this.formationSkill;
        if (skill != null) {
            powerValueByBuffer += skill.getPowerValue(i2);
            powerValueByBuffer2 += this.formationSkill.getPowerValue(i3);
        }
        PlayerTurnMonster playerTurnMonster = this.playerTurnMonster;
        if (playerTurnMonster != null) {
            powerValueByBuffer += playerTurnMonster.getPowerValue(i2);
            powerValueByBuffer2 += this.playerTurnMonster.getPowerValue(i3);
        }
        return Tool.sumValue(powerValueByBuffer + ((powerValueByBuffer2 * powerValueByBuffer) / 100) + getBagEquipPowerValue(i2), 0, i4, i5);
    }

    public int getPowerValue(int i, int i2, int i3, int i4, byte b, int i5, int i6) {
        return getPowerValue(i, i2, i3, i4, b, i5, i6, false);
    }

    private int getPowerValue(int i, int i2, int i3, int i4, byte b, int i5, int i6, boolean z) {
        int skillPowerValue = i + getSkillPowerValue(b, i3);
        int skillPowerValue2 = getSkillPowerValue(b, i4);
        int powerValueByBuffer = skillPowerValue + getPowerValueByBuffer(i3);
        int powerValueByBuffer2 = skillPowerValue2 + getPowerValueByBuffer(i4);
        if (this.bag != null) {
            powerValueByBuffer += getBagEquipPowerValue(i3);
            powerValueByBuffer2 += getBagEquipPowerValue(i4);
        }
        Skill skill = this.formationSkill;
        if (skill != null) {
            powerValueByBuffer += skill.getPowerValue(i3);
            powerValueByBuffer2 += this.formationSkill.getPowerValue(i4);
        }
        PlayerTurnMonster playerTurnMonster = this.playerTurnMonster;
        if (playerTurnMonster != null) {
            powerValueByBuffer += playerTurnMonster.getPowerValue(i3);
            powerValueByBuffer2 += this.playerTurnMonster.getPowerValue(i4);
        }
        if (z && getEquipWeaponType() == -401) {
            if (this.bag != null) {
                powerValueByBuffer2 += getBagEquipPowerValue(138);
            }
            powerValueByBuffer2 += getSkillPowerValue(1, 138);
        }
        return Tool.sumValue(powerValueByBuffer + ((powerValueByBuffer2 * powerValueByBuffer) / 100), i2, i5, i6);
    }

    public int getFreeSkillIndex(int i) {
        if (this.skillList == null || i <= 0) {
            return -1;
        }
        getSkillByID(i);
        return 1;
    }

    public int learnSkill(Skill skill) {
        if (skill == null || this.skillList == null) {
            return -1;
        }
        if (getFreeSkillIndex(skill.id) < 0) {
            return -3;
        }
        if (this.skillList.size() == 0) {
            this.skillList.addElement(skill);
            return 1;
        }
        for (int i = 0; i < this.skillList.size(); i++) {
            Skill skill2 = (Skill) this.skillList.elementAt(i);
            if (skill2 != null && skill2.id == skill.id) {
                this.skillList.removeElementAt(i);
                this.skillList.insertElementAt(skill, i);
                return 1;
            }
        }
        this.skillList.addElement(skill);
        return 1;
    }

    public void fromSkillData(Message message) {
        if (message == null) {
            return;
        }
        byte b = message.getByte();
        for (int i = 0; i < b; i++) {
            byte b2 = message.getByte();
            if (b2 == 1) {
                Skill skillFromBytes = Skill.fromBytes(message);
                skillFromBytes.addLevel = message.getByte();
                learnSkill(skillFromBytes);
            } else if (b2 == 2) {
                Skill skillFromBytes2 = Skill.fromBytes(message);
                skillFromBytes2.addLevel = message.getByte();
                learnSkill(skillFromBytes2);
            } else if (b2 == 3) {
                removeSkill(getSkillByID(message.getInt()));
            }
        }
        int i2 = message.getByte();
        this.autoSkillID = new short[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            this.autoSkillID[i3] = message.getShort();
        }
        this.autoSkillID_Initiative = message.getShort();
    }

    public void fromAutoEquipSkillData(Message message) {
        if (message == null) {
            return;
        }
        int i = message.getByte();
        this.autoSkillID = new short[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.autoSkillID[i2] = message.getShort();
        }
        this.autoSkillID_Initiative = message.getShort();
    }

    public void removeSkill(Skill skill) {
        Vector vector;
        if (skill == null || (vector = this.skillList) == null || vector.size() <= 0) {
            return;
        }
        for (int i = 0; i < this.skillList.size(); i++) {
            Skill skill2 = (Skill) this.skillList.elementAt(i);
            if (skill2 != null && skill2.id == skill.id && skill2.level == skill.level) {
                if (isAutoSkill(skill2.id) >= 0) {
                    setAutoSkillInvalid(skill2.id);
                }
                this.skillList.removeElementAt(i);
                return;
            }
        }
    }

    public void removeSkillSure(Skill skill) {
        Vector vector;
        if (skill == null || (vector = this.skillList) == null || vector.size() <= 0) {
            return;
        }
        for (int i = 0; i < this.skillList.size(); i++) {
            Skill skill2 = (Skill) this.skillList.elementAt(i);
            if (skill2 != null && skill2.id == skill.id) {
                if (isAutoSkill(skill2.id) >= 0) {
                    setAutoSkillInvalid(skill2.id);
                }
                this.skillList.removeElementAt(i);
                return;
            }
        }
    }

    public Skill getSkillByID(int i) {
        if (this.skillList == null) {
            return null;
        }
        for (int i2 = 0; i2 < this.skillList.size(); i2++) {
            Skill skill = (Skill) this.skillList.elementAt(i2);
            if (skill != null && skill.id == i) {
                return skill;
            }
        }
        return null;
    }

    public int getSkillIndexByID(int i) {
        if (this.skillList == null) {
            return -1;
        }
        for (int i2 = 0; i2 < this.skillList.size(); i2++) {
            Skill skill = (Skill) this.skillList.elementAt(i2);
            if (skill != null && skill.id == i) {
                return i2;
            }
        }
        return -1;
    }

    public int getSkillLevelByID(int i) {
        Skill skillByID = getSkillByID(i);
        if (skillByID == null) {
            return 0;
        }
        return skillByID.level - skillByID.addLevel;
    }

    public static Vector getSkillListByType(Vector vector, byte b) {
        if (vector == null || vector.size() <= 0) {
            return null;
        }
        Vector vector2 = new Vector();
        for (int i = 0; i < vector.size(); i++) {
            Skill skill = (Skill) vector.elementAt(i);
            if (skill != null && skill.type == b) {
                vector2.addElement(skill);
            }
        }
        return vector2;
    }

    public void resumeHPMP() {
        this.hp = get(29);
        this.mp = get(30);
    }

    public void checkHPMP() {
        int i = get(29);
        if (this.hp > i) {
            this.hp = i;
        }
        int i2 = get(30);
        if (this.mp > i2) {
            this.mp = i2;
        }
    }

    public void updateAndRefreshIcon() {
        clearMemberHideStatus();
        updateIcon(false);
        refreshWorldSprite();
    }

    private final void updateIconByFashion() {
        PlayerBag playerBag = this.bag;
        if (playerBag == null) {
            return;
        }
        Item item = playerBag.getItem(3);
        if (item == null) {
            this.icon3 &= -1073741825;
            return;
        }
        if (item.isTimeItem() && item.isExpired()) {
            return;
        }
        long j = item.fashIcon1;
        long j2 = item.fashIcon2;
        long j3 = item.fashIcon3;
        if (j != 0) {
            int i = (int) ((j >> 32) & 7);
            if (((int) ((j >> 7) & 15)) > 0 || i > 0) {
                this.icon1 &= -1921;
                this.icon1 &= -6145;
                this.icon1 &= -30064771073L;
            }
            int i2 = (int) ((j >> 35) & 1);
            if (((int) ((j >> 13) & 15)) > 0 || i2 > 0) {
                this.icon1 &= -122881;
                this.icon1 &= -34359738369L;
            }
            int i3 = (int) ((j >> 36) & 15);
            if (((int) ((j >> 17) & 3)) > 0 || i3 > 0) {
                this.icon1 &= -393217;
                this.icon1 &= -1572865;
                this.icon1 &= -1030792151041L;
            }
            int i4 = (int) ((j >> 40) & 15);
            if (((int) ((j >> 21) & 3)) > 0 || i4 > 0) {
                this.icon1 &= -6291457;
                this.icon1 &= -25165825;
                this.icon1 &= -16492674416641L;
            }
            int i5 = (int) ((j >> 44) & 3);
            if (((int) ((j >> 25) & 31)) > 0 || i5 > 0) {
                this.icon1 &= -1040187393;
                this.icon1 &= -3221225473L;
                this.icon1 &= -52776558133249L;
            }
            this.icon1 = setIconValue(this.icon1, j, 7L, 15L, 11L, 3L);
            this.icon1 = setIconValue(this.icon1, j, 32L, 7L, 11L, 3L);
            this.icon1 = setIconValue(this.icon1, j, 13L, 15L, -1L, -1L);
            this.icon1 = setIconValue(this.icon1, j, 35L, 1L, -1L, -1L);
            this.icon1 = setIconValue(this.icon1, j, 17L, 3L, 19L, 3L);
            this.icon1 = setIconValue(this.icon1, j, 36L, 15L, 19L, 3L);
            this.icon1 = setIconValue(this.icon1, j, 21L, 3L, 23L, 3L);
            this.icon1 = setIconValue(this.icon1, j, 40L, 15L, 23L, 3L);
            this.icon1 = setIconValue(this.icon1, j, 25L, 31L, 30L, 3L);
            this.icon1 = setIconValue(this.icon1, j, 44L, 3L, 30L, 3L);
        }
        Tool.debug("Player.updateIconByFashion() icon1111111111111 = " + this.icon1);
        if (j2 != 0) {
            int i6 = (int) ((j2 >> 31) & 1);
            int i7 = (int) ((j2 >> 36) & 3);
            if (((int) (j2 & 15)) > 0 || i6 > 0 || i7 > 0) {
                this.icon2 &= -16;
                this.icon2 &= -49;
                this.icon2 &= -2147483649L;
                this.icon2 &= -206158430209L;
            }
            this.icon2 = setIconValue(this.icon2, j2, 0L, 15L, 4L, 3L);
            this.icon2 = setIconValue(this.icon2, j2, 31L, 1L, 4L, 3L);
            this.icon2 = setIconValue(this.icon2, j2, 36L, 3L, 4L, 3L);
            int i8 = (int) ((j2 >> 16) & 255);
            int i9 = (int) ((j2 >> 32) & 3);
            int i10 = (int) ((j2 >> 34) & 3);
            if (((int) ((j2 >> 6) & 255)) > 0 || i8 > 0 || i9 > 0 || i10 > 0) {
                this.icon2 &= -16321;
                this.icon2 &= -49153;
                this.icon2 &= -12884901889L;
                this.icon2 &= -16711681;
                this.icon2 &= -50331649;
                this.icon2 &= -51539607553L;
            }
            this.icon2 = setIconValue(this.icon2, j2, 6L, 255L, 14L, 3L);
            this.icon2 = setIconValue(this.icon2, j2, 16L, 255L, 24L, 3L);
            this.icon2 = setIconValue(this.icon2, j2, 28L, 7L, -1L, -1L);
            this.icon2 = setIconValue(this.icon2, j2, 32L, 3L, 14L, 3L);
            this.icon2 = setIconValue(this.icon2, j2, 34L, 3L, 24L, 3L);
        }
        Tool.debug("Player.updateIconByFashion() icon22222222222 = " + this.icon2);
        if (j3 != 0) {
            int i11 = (int) ((j3 >> 28) & 1);
            int i12 = (int) ((j3 >> 32) & 3);
            if (((int) (j3 & 15)) > 0 || i11 > 0 || i12 > 0) {
                this.icon3 &= -16;
                this.icon3 &= -49;
                this.icon3 &= -268435457;
                this.icon3 &= -12884901889L;
            }
            int i13 = (int) ((j3 >> 34) & 1);
            if (((int) ((j3 >> 6) & 63)) > 0 || i13 > 0) {
                this.icon3 &= -4033;
                this.icon3 &= -12289;
                this.icon3 &= -17179869185L;
            }
            int i14 = (int) ((j3 >> 35) & 1);
            if (((int) ((j3 >> 14) & 63)) > 0 || i14 > 0) {
                this.icon3 &= -1032193;
                this.icon3 &= -3145729;
                this.icon3 &= -34359738369L;
            }
            int i15 = (int) ((j3 >> 29) & 1);
            int i16 = (int) ((j3 >> 31) & 1);
            int i17 = (int) ((j3 >> 36) & 1);
            if (((int) ((j3 >> 22) & 15)) > 0 || i15 > 0 || i16 > 0 || i17 > 0) {
                this.icon3 &= -62914561;
                this.icon3 &= -201326593;
                this.icon3 &= -536870913;
                this.icon3 &= -2147483649L;
                this.icon3 &= -68719476737L;
            }
            this.icon3 = setIconValue(this.icon3, j3, 0L, 15L, 4L, 3L);
            this.icon3 = setIconValue(this.icon3, j3, 28L, 1L, 4L, 3L);
            this.icon3 = setIconValue(this.icon3, j3, 32L, 3L, 4L, 3L);
            this.icon3 = setIconValue(this.icon3, j3, 6L, 63L, 12L, 3L);
            this.icon3 = setIconValue(this.icon3, j3, 34L, 1L, 12L, 3L);
            this.icon3 = setIconValue(this.icon3, j3, 14L, 63L, 20L, 3L);
            this.icon3 = setIconValue(this.icon3, j3, 35L, 1L, 20L, 3L);
            this.icon3 = setIconValue(this.icon3, j3, 22L, 15L, 26L, 3L);
            this.icon3 = setIconValue(this.icon3, j3, 29L, 1L, 26L, 3L);
            this.icon3 = setIconValue(this.icon3, j3, 31L, 1L, 26L, 3L);
            this.icon3 = setIconValue(this.icon3, j3, 36L, 1L, 26L, 3L);
        }
        this.icon3 = (-1073741825) & this.icon3;
        if (j == 0 && j2 == 0 && j3 == 0) {
            return;
        }
        this.icon3 |= 1073741824;
        Tool.debug("Player.updateIconByFashion() 穿了时装");
    }

    public void updateHair(Item item) {
        short s;
        if (item != null && (s = item.icon) > 0) {
            this.icon1 &= -1921;
            this.icon1 &= -6145;
            this.icon1 &= -30064771073L;
            long j = s;
            if (j > 0) {
                long j2 = j - 1;
                long j3 = (j2 / 8) + 1;
                this.icon1 |= (15 & j3) << 7;
                this.icon1 = (((j2 % 8) & 3) << 11) | this.icon1;
                this.icon1 = (((j3 >> Tool.getBitNum(15)) & 7) << 32) | this.icon1;
            }
        }
    }

    public void updateFace(Item item) {
        short s;
        if (item != null && (s = item.icon) > 0) {
            this.icon1 &= -122881;
            this.icon1 &= -34359738369L;
            long j = s - 1000;
            if (j > 0) {
                long j2 = ((j - 1) / 8) + 1;
                this.icon1 |= (15 & j2) << 13;
                this.icon1 = (((j2 >> Tool.getBitNum(15)) & 1) << 35) | this.icon1;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x01a4  */
    public void updateIcon(boolean z) {
        long weaponFlashType;
        int i;
        int i2;
        if (this.bag == null) {
            return;
        }
        if (!z) {
            this.icon1 &= -393217;
            this.icon1 &= -1572865;
            this.icon1 &= -1030792151041L;
            this.icon1 &= -6291457;
            this.icon1 &= -25165825;
            this.icon1 &= -16492674416641L;
            this.icon1 = setHandAndFeet(this.icon1);
        }
        this.icon1 &= -1040187393;
        this.icon1 &= -3221225473L;
        this.icon1 &= -52776558133249L;
        Item item = this.bag.getItem(7);
        if (item != null && item.icon > 0) {
            long j = item.icon - 10000;
            if (j > 0) {
                long j2 = j - 1;
                long j3 = (j2 / 4) + 1;
                this.icon1 |= (j3 & 31) << 25;
                this.icon1 |= ((j2 % 4) & 3) << 30;
                this.icon1 = (((j3 >> Tool.getBitNum(31)) & 3) << 44) | this.icon1;
            }
        }
        this.icon2 &= -16;
        this.icon2 &= -49;
        this.icon2 &= -2147483649L;
        this.icon2 &= -206158430209L;
        Item item2 = this.bag.getItem(13);
        if (item2 != null && item2.icon > 0) {
            long j4 = item2.icon - 4000;
            if (j4 > 0) {
                long j5 = j4 - 1;
                long j6 = (j5 / 8) + 1;
                this.icon2 |= j6 & 15;
                this.icon2 |= ((j5 % 8) & 3) << 4;
                this.icon2 = (((j6 >> Tool.getBitNum(15)) & 1) << 31) | this.icon2;
                this.icon2 = (((j6 >> ((int) (((long) Tool.getBitNum(15)) + 1))) & 3) << 36) | this.icon2;
            }
        }
        this.icon2 &= -1879048193;
        this.icon2 &= -16321;
        this.icon2 &= -49153;
        this.icon2 &= -12884901889L;
        Item item3 = this.bag.getItem(8);
        if (item3 == null || item3.icon <= 0) {
            weaponFlashType = 0;
        } else {
            if (item3.icon > 30000) {
                i2 = item3.icon - 30000;
            } else {
                i2 = item3.icon - 8000;
            }
            long j7 = i2;
            if (j7 > 0) {
                long j8 = j7 - 1;
                long j9 = j8 / 4;
                long j10 = j9 + 1;
                long j11 = j8 % 4;
                if (item3.icon > 30000) {
                    j10 = j9 + 501;
                }
                this.icon2 |= (j10 & 255) << 6;
                this.icon2 |= (j11 & 3) << 14;
                this.icon2 = (((j10 >> Tool.getBitNum(255)) & 3) << 32) | this.icon2;
                weaponFlashType = item3.getWeaponFlashType();
            } else {
                weaponFlashType = 0;
            }
        }
        this.icon2 &= -16711681;
        this.icon2 &= -50331649;
        this.icon2 &= -51539607553L;
        Item item4 = this.bag.getItem(10);
        if (item4 != null && item4.icon > 0) {
            if (item4.icon > 30000) {
                i = item4.icon - 30000;
            } else {
                i = item4.icon - 8000;
            }
            long j12 = i;
            if (j12 > 0) {
                long j13 = j12 - 1;
                long j14 = j13 / 4;
                long j15 = j14 + 1;
                long j16 = j13 % 4;
                if (item4.icon > 30000) {
                    j15 = j14 + 501;
                }
                this.icon2 |= (j15 & 255) << 16;
                this.icon2 |= (j16 & 3) << 24;
                this.icon2 = (((j15 >> Tool.getBitNum(255)) & 3) << 34) | this.icon2;
                int weaponFlashType2 = item4.getWeaponFlashType();
                if (weaponFlashType2 > 0) {
                    long j17 = weaponFlashType2;
                    if (j17 > weaponFlashType) {
                        weaponFlashType = j17;
                    }
                }
            }
        }
        if (weaponFlashType > 0) {
            this.icon2 = ((weaponFlashType & 7) << 28) | this.icon2;
        }
        this.icon3 &= -16;
        this.icon3 &= -49;
        this.icon3 &= -268435457;
        this.icon3 &= -12884901889L;
        Item item5 = this.bag.getItem(4);
        if (item5 != null && item5.icon > 0) {
            long j18 = item5.icon - 5000;
            if (j18 > 0) {
                long j19 = j18 - 1;
                long j20 = (j19 / 4) + 1;
                this.icon3 |= j20 & 15;
                this.icon3 = (((j19 % 4) & 3) << 4) | this.icon3;
                this.icon3 = (((j20 >> Tool.getBitNum(15)) & 1) << 28) | this.icon3;
                this.icon3 = (((j20 >> ((int) (((long) Tool.getBitNum(15)) + 1))) & 3) << 32) | this.icon3;
            }
        }
        this.icon3 &= -4033;
        this.icon3 &= -12289;
        this.icon3 &= -17179869185L;
        Item item6 = this.bag.getItem(5);
        if (item6 != null && item6.icon > 0) {
            long j21 = item6.icon - 6000;
            if (j21 > 0) {
                long j22 = j21 - 1;
                long j23 = (j22 / 8) + 1;
                this.icon3 = ((j23 & 63) << 6) | this.icon3;
                this.icon3 |= ((j22 % 8) & 3) << 12;
                this.icon3 = (((j23 >> Tool.getBitNum(63)) & 1) << 34) | this.icon3;
            }
        }
        this.icon3 &= -1032193;
        this.icon3 &= -3145729;
        this.icon3 &= -34359738369L;
        Item item7 = this.bag.getItem(12);
        if (item7 != null && item7.icon > 0) {
            long j24 = item7.icon - 7000;
            if (j24 > 0) {
                long j25 = j24 - 1;
                long j26 = (j25 / 8) + 1;
                this.icon3 = ((63 & j26) << 14) | this.icon3;
                this.icon3 = (((j25 % 8) & 3) << 20) | this.icon3;
                this.icon3 = (((j26 >> Tool.getBitNum(63)) & 1) << 35) | this.icon3;
            }
        }
        this.icon3 &= -62914561;
        this.icon3 &= -201326593;
        this.icon3 &= -536870913;
        this.icon3 &= -2147483649L;
        this.icon3 &= -68719476737L;
        Item item8 = this.bag.getItem(15);
        if (item8 != null && item8.icon > 0 && (!item8.isTimeItem() || !item8.isExpired())) {
            long j27 = item8.icon - 14000;
            if (j27 > 0) {
                long j28 = j27 - 1;
                long j29 = (j28 / 4) + 1;
                this.icon3 |= (j29 & 15) << 22;
                this.icon3 = (((j28 % 4) & 3) << 26) | this.icon3;
                this.icon3 = (((j29 >> Tool.getBitNum(15)) & 1) << 29) | this.icon3;
                this.icon3 = (((j29 >> ((int) (((long) Tool.getBitNum(15)) + 1))) & 1) << 31) | this.icon3;
                this.icon3 = (((j29 >> ((int) (((long) Tool.getBitNum(15)) + 2))) & 1) << 36) | this.icon3;
            }
        }
        updateIconByFashion();
    }

    public static String getAttDesc(int i, int i2) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(i);
        int i3 = i2 - i;
        if (i3 > 0) {
            stringBuffer.append("(+" + i3 + ")");
        } else if (i3 < 0) {
            stringBuffer.append("(" + i3 + ")");
        }
        return stringBuffer.toString();
    }

    public void setBag(PlayerBag playerBag) {
        this.bag = playerBag;
    }

    public int getItemNumByIdInBag(int i) {
        PlayerBag playerBag = this.bag;
        if (playerBag == null) {
            return 0;
        }
        return playerBag.getItemNumByID(i);
    }

    public boolean isEquipItemByIdInEquip(int i) {
        PlayerBag playerBag = this.bag;
        if (playerBag == null) {
            return false;
        }
        return playerBag.isEquipItemByIdInEquip(i);
    }

    public static GameSprite getCompareSprite(Player player, Item item) {
        if (player == null || item == null) {
            return null;
        }
        if (item.isPetType()) {
            MyPet myPet = new MyPet(player);
            myPet.icon1 = item.icon;
            return myPet.createSprite(false);
        }
        Player player2 = new Player();
        player2.icon1 = player.icon1;
        player2.icon2 = player.icon2;
        player2.icon3 = player.icon3;
        PlayerBag playerBag = player.bag;
        if (playerBag != null) {
            player2.setBag(playerBag.getClone(player2));
            if (Define.isFaceItem(item.id)) {
                player2.updateFace(item);
            } else if (Define.isHairItem(item.id)) {
                player2.updateHair(item);
            } else {
                Item itemClone = item.m427clone();
                item.setVarItemDataTo(itemClone);
                player2.bag.setItem(itemClone, (short) 30);
                player2.bag.equipItem(itemClone.slotPos);
            }
        }
        player2.updateIcon(false);
        return player2.createSprite(false);
    }

    public Vector getBagAllEquip() {
        PlayerBag playerBag = this.bag;
        if (playerBag == null) {
            return null;
        }
        return playerBag.getAllEquip();
    }

    public Player clonePlayer() {
        Player player = new Player();
        player.level = this.level;
        player.hp = this.hp;
        player.mp = this.mp;
        player.hpMax = this.hpMax;
        player.mpMax = this.mpMax;
        player.cp = this.cp;
        player.str = this.str;
        player.con = this.con;
        player.agi = this.agi;
        player.ilt = this.ilt;
        player.wis = this.wis;
        player.itemSetData = this.itemSetData;
        player.titleInfos = this.titleInfos;
        player.power = this.power;
        player.powerValue = this.powerValue;
        player.powerExpireTime = this.powerExpireTime;
        player.fightPowerList = this.fightPowerList;
        player.skillList = this.skillList;
        player.bag = this.bag;
        player.level2 = this.level2;
        player.countrypowerValue = this.countrypowerValue;
        player.keepout_atk_time = this.keepout_atk_time;
        player.formationList = this.formationList;
        player.formationSkill = this.formationSkill;
        player.iconpet1 = this.iconpet1;
        return player;
    }

    public boolean isHaveCanNotReliveBuffer() {
        Vector vector = this.battleBufferList;
        if (vector == null) {
            return false;
        }
        for (int size = vector.size() - 1; size >= 0; size--) {
            Buffer buffer = (Buffer) this.battleBufferList.elementAt(size);
            if (buffer != null && buffer.isCannotReliveStatus()) {
                return true;
            }
        }
        return false;
    }

    public int getCountryBuffer(int i) {
        if (i == 2 || i == 4 || i == 6 || i == 8 || i == 10) {
            return this.countrypowerValue;
        }
        return 0;
    }

    public int learnTalent(Talent talent) {
        if (talent == null || this.talentList == null) {
            return -1;
        }
        if (getFreeTalentIndex(talent.rankid) < 0) {
            return -3;
        }
        if (this.talentList.size() == 0) {
            this.talentList.addElement(talent);
            return 1;
        }
        for (int i = 0; i < this.talentList.size(); i++) {
            Talent talent2 = (Talent) this.talentList.elementAt(i);
            if (talent2 != null && talent2.rankid == talent.rankid) {
                this.talentList.removeElementAt(i);
                this.talentList.insertElementAt(talent, i);
                return 1;
            }
        }
        this.talentList.addElement(talent);
        return 1;
    }

    public int getFreeTalentIndex(int i) {
        if (this.talentList == null || i <= 0) {
            return -1;
        }
        getTalentByID(i);
        return 1;
    }

    public Talent getTalentByID(int i) {
        if (this.talentList == null) {
            return null;
        }
        for (int i2 = 0; i2 < this.talentList.size(); i2++) {
            Talent talent = (Talent) this.talentList.elementAt(i2);
            if (talent != null && talent.rankid == i) {
                return talent;
            }
        }
        return null;
    }

    public static Vector getTalentListByType(Vector vector, byte b) {
        if (vector == null || vector.size() <= 0) {
            return null;
        }
        Vector vector2 = new Vector();
        for (int i = 0; i < vector.size(); i++) {
            Talent talent = (Talent) vector.elementAt(i);
            if (talent != null && talent.type == b) {
                vector2.addElement(talent);
            }
        }
        return vector2;
    }

    public static void getPlayTabStr(Vector vector, Vector vector2) {
        Tool.addChoiceMenu(vector, GameText2.STR_PLAYER_BASIC, vector2, 29);
        Tool.addChoiceMenu(vector, GameText2.STR_PLAYER_ATTRIBUTE, vector2, 30);
        Tool.addChoiceMenu(vector, GameText2.STR_PLAYER_SKILL, vector2, 31);
        Tool.addChoiceMenu(vector, GameText2.STR_PLAYER_SOCIOLOGY, vector2, 32);
        Tool.addChoiceMenu(vector, GameText2.STR_PLAYER_PHOTO, vector2, 34);
        Tool.addChoiceMenu(vector, GameText2.STR_PLAYER_TALENT, vector2, 93);
    }

    public static void getPlayTabStr2(Vector vector, Vector vector2) {
        Tool.addChoiceMenu(vector, GameText2.STR_PLAYER_BASIC, vector2, 29);
        Tool.addChoiceMenu(vector, GameText2.STR_PLAYER_ATTRIBUTE, vector2, 30);
        Tool.addChoiceMenu(vector, GameText2.STR_PLAYER_SKILL, vector2, 31);
        Tool.addChoiceMenu(vector, GameText2.STR_PLAYER_SOCIOLOGY, vector2, 32);
        Tool.addChoiceMenu(vector, GameText2.STR_PLAYER_TALENT, vector2, 93);
    }
}
