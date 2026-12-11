package com.hz.battle;

import com.hz.actor.Monster;
import com.hz.actor.MyPet;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.core.Buffer;
import com.hz.core.Define;
import com.hz.core.Item;
import com.hz.core.MonsterGroup;
import com.hz.core.PlayerBag;
import com.hz.core.Skill;
import com.hz.main.Control;
import com.hz.main.GameText;
import com.hz.main.WorldMessage;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.util.Hashtable;
import java.util.Random;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class Battle {
    public static final int BATTLE_AGI_HITRATE = 2;
    public static final int BATTLE_AP_AGI = 12;
    public static final int BATTLE_AP_MAGIC = 13;
    public static final int BATTLE_AP_STR = 11;
    public static final int BATTLE_BACK = 23;
    public static final int BATTLE_BLOCK = 21;
    public static final int BATTLE_CRI_RATE = 14;
    public static final int BATTLE_DAMAGE = 30;
    public static final int BATTLE_DMG_AGI = 6;
    public static final int BATTLE_DMG_MAGIC = 7;
    public static final int BATTLE_DMG_MAX = 105;
    public static final int BATTLE_DMG_MIN = 95;
    public static final int BATTLE_DMG_STR = 5;
    public static final int BATTLE_HITRATE = 31;
    public static final int BATTLE_INSIGHT = 22;
    public static final int BATTLE_MAGIC_BACK = 24;
    public static final int BATTLE_MAGIC_HITRATE = 3;
    public static final int BATTLE_RAND_ATC = 20;
    public static final int BATTLE_RD_AGI = 9;
    public static final int BATTLE_RD_MAGIC = 10;
    public static final int BATTLE_RD_MAX = 75;
    public static final int BATTLE_RD_STR = 8;
    public static final byte BATTLE_STATUS_FINISH = 4;
    public static final byte BATTLE_STATUS_NOTREADY = 2;
    public static final byte BATTLE_STATUS_NOTSTART = 1;
    public static final byte BATTLE_STATUS_READY = 3;
    public static final int BATTLE_STR_HITRATE = 1;
    public static final int BLOCK_HIT_REDUCE = 10;
    public static final int DMG_BACK_VALUE = 2;
    public static final int DMG_DATA_SIZE = 5;
    public static final int DMG_EFFECT = 1;
    public static final int DMG_HP_GET_VALUE = 3;
    public static final int DMG_MP_GET_VALUE = 4;
    public static final int DMG_VALUE = 0;
    public static final byte EFFECT_BLOCK = 1;
    public static final short EFFECT_BYTE_VALUE = 2048;
    public static final byte EFFECT_CRITICAL = 4;
    public static final short EFFECT_DEF_FIELD = 128;
    public static final byte EFFECT_DIE = 8;
    public static final short EFFECT_DIE_DELAY = 512;
    public static final short EFFECT_HAS_ANIME = 1024;
    public static final byte EFFECT_HIT = 2;
    public static final short EFFECT_INT_VALUE = 8192;
    public static final short EFFECT_KEEPOUT = 16384;
    public static final byte EFFECT_MP_CHANGE = 64;
    public static final byte EFFECT_REBORN = 16;
    public static final short EFFECT_SHORT_VALUE = 4096;
    public static final byte EFFECT_STUN = 32;
    public static final short EFFECT_TOUCH = 256;
    public static final byte ESCAPE_FAILED = 0;
    private static final byte ESCAPE_RATE_HIGH = 95;
    private static final byte ESCAPE_RATE_LOW = 40;
    private static final byte ESCAPE_RATE_MID = 75;
    public static final byte ESCAPE_SUCCESS = 1;
    private static final int FIRST_ROUND_PLAN_TIME = 60000;
    public static final int LEFT_MAX_POS = 20;
    public static final int LEFT_SIDE = 1;
    public static final int LOCAL = 0;
    public static final int LOCAL_BATTLE_MY_POS = 25;
    public static final int MAX_BLOCK_TOUCH = 70;
    public static final int MAX_INSIGHT_TOUCH = 100;
    public static final int MAX_POS = 34;
    public static final int MAX_RATE_HPMP_GET = 1000;
    public static final int MAX_RATE_TOUCH = 700;
    public static final int MAX_RATE_WIL = 700;
    public static final int MAX_ROUND = 30;
    public static final int MAX_ROW_NUM = 10;
    private static final int MAX_SHOW_HIT = 5;
    private static final int MAX_SHOW_HIT_2 = 10;
    private static final int NORMAL_ROUND_PLAN_TIME = 40000;
    public static final int NUM_COLUMN_1 = 10;
    public static final int NUM_COLUMN_2 = 10;
    public static final int NUM_COLUMN_3 = 7;
    public static final int NUM_COLUMN_4 = 7;
    public static final int PK = 4;
    public static final byte PLAN_ATTACK = 1;
    public static final byte PLAN_ESCAPE = 4;
    public static final byte PLAN_NONE = 0;
    public static final byte PLAN_USE_ITEM = 3;
    public static final byte PLAN_USE_SKILL = 2;
    public static final byte POSITION_COLUMN_1 = 1;
    public static final byte POSITION_COLUMN_2 = 2;
    public static final byte POSITION_COLUMN_3 = 3;
    public static final byte POSITION_COLUMN_4 = 4;
    public static final int REMOTE = 2;
    public static final byte RESULT_ARENA_OUT = 10;
    public static final byte RESULT_BOTH_LOSE = 4;
    public static final byte RESULT_LEFT_WIN = 1;
    public static final byte RESULT_NONE = 0;
    public static final byte RESULT_RIGHT_WIN = 2;
    public static final byte RESULT_ROUND_OVER = 3;
    public static final byte RESULT_WAR_TIME_OUT = 8;
    private static final int RIGHT_MAX_POS = 14;
    public static final int RIGHT_SIDE = 2;
    byte atkType;
    public int battleSeq;
    int block;
    Hashtable guardHash;
    boolean isLeftHand;
    boolean isLeftHavePlayer;
    private boolean isRemoteWaiting;
    boolean isRightHavePlayer;
    private MonsterGroup monsterGroup;
    public int nextBattleGroupID;
    public Player[] playerList;
    byte[][] playerPlanData;
    Random random;
    byte result;
    public Vector resultControlList;
    public byte round;
    public long roundEndTime;
    int rowLeft;
    int rowRight;
    long seed;
    int totalHitTime;
    private int type;
    public int waitStatus;

    public static int getPositionSide(int i) {
        return i < 20 ? 1 : 2;
    }

    public static boolean isEffectStatus(int i, int i2) {
        return (i & i2) != 0;
    }

    public boolean isValidPos(int i) {
        return i >= 0 && i < 34;
    }

    public static boolean isLeftSide(int i) {
        return getPositionSide(i) == 1;
    }

    public int getRowLeft() {
        return this.rowLeft;
    }

    public int getRowRight() {
        return this.rowRight;
    }

    public int getLeftPosNum() {
        return getRowLeft() * 2;
    }

    public int getRightPosNum() {
        return getRowRight() * 2;
    }

    public void setRemoteWaiting(boolean z) {
        this.isRemoteWaiting = z;
    }

    public boolean isRemoteWaiting() {
        return this.isRemoteWaiting;
    }

    public int getPlanTime() {
        return Utilities.getPlanTime(this.roundEndTime);
    }

    public void updateRoundEndTime() {
        if (this.round == 0) {
            this.roundEndTime = System.currentTimeMillis() + 60000;
        } else {
            this.roundEndTime = System.currentTimeMillis() + 40000;
        }
    }

    public boolean isBattleFinish() {
        return this.result != 0;
    }

    public void setBattleResult(byte b) {
        this.result = b;
    }

    public void updateBattleResult() {
        byte activePlayerNum = getActivePlayerNum(0, getLeftPosNum(), this.isLeftHavePlayer);
        byte activePlayerNum2 = getActivePlayerNum(20, 34, this.isRightHavePlayer);
        if (activePlayerNum <= 0 && activePlayerNum2 <= 0) {
            this.result = (byte) 4;
            return;
        }
        if (activePlayerNum <= 0) {
            this.result = (byte) 2;
        } else if (activePlayerNum2 <= 0) {
            this.result = (byte) 1;
        } else if (this.round >= 30) {
            this.result = (byte) 3;
        }
    }

    public void setMonsterGroup(MonsterGroup monsterGroup) {
        this.monsterGroup = monsterGroup;
    }

    public MonsterGroup getMonsterGroup() {
        return this.monsterGroup;
    }

    public Battle() {
        this.isLeftHavePlayer = false;
        this.isRightHavePlayer = false;
        this.isRemoteWaiting = false;
        this.round = (byte) 0;
        this.roundEndTime = 0L;
        this.type = 0;
        this.result = (byte) 0;
        this.random = new Random();
        this.seed = 0L;
        this.playerList = new Player[34];
        this.guardHash = new Hashtable();
        this.playerPlanData = new byte[34][];
        this.resultControlList = new Vector();
        this.totalHitTime = 1;
        this.isLeftHand = true;
    }

    private Battle(long j, Player[] playerArr, int i, MonsterGroup monsterGroup) {
        this.isLeftHavePlayer = false;
        this.isRightHavePlayer = false;
        this.isRemoteWaiting = false;
        this.round = (byte) 0;
        this.roundEndTime = 0L;
        this.type = 0;
        this.result = (byte) 0;
        this.random = new Random();
        this.seed = 0L;
        this.playerList = new Player[34];
        this.guardHash = new Hashtable();
        this.playerPlanData = new byte[34][];
        this.resultControlList = new Vector();
        this.totalHitTime = 1;
        this.isLeftHand = true;
        setType(i);
        this.seed = j;
        this.random.setSeed(j);
        this.playerList = playerArr;
        setMonsterGroup(monsterGroup);
        initBattleRowNum();
        this.isLeftHavePlayer = isHavePlayer(0, 20);
        this.isRightHavePlayer = isHavePlayer(20, 34);
        this.round = (byte) 0;
        updateRoundEndTime();
        initKeepoutatktime(playerArr);
    }

    private void initKeepoutatktime(Player[] playerArr) {
        if (playerArr == null || playerArr.length <= 0) {
            return;
        }
        for (Player player : playerArr) {
            if (player != null) {
                player.keepout_atk_time = player.get(250);
            }
        }
    }

    public static Battle createLocalBattle(long j, Player[] playerArr, MonsterGroup monsterGroup) {
        return new Battle(j, playerArr, 0, monsterGroup);
    }

    public static Battle createRemoteBattle(long j, Player[] playerArr, MonsterGroup monsterGroup) {
        return new Battle(j, playerArr, 2, monsterGroup);
    }

    public static Battle createPKBattle(long j, Player[] playerArr) {
        return new Battle(j, playerArr, 4, null);
    }

    public static int getPositionColumn(int i) {
        if (isLeftSide(i)) {
            return (i & 1) == 0 ? 1 : 2;
        }
        return (i & 1) == 0 ? 3 : 4;
    }

    private final void initBattleRowNum() {
        this.rowLeft = 5;
        this.rowRight = 5;
        for (int i = 0; i < 34; i++) {
            if (getPlayerByPos(i) != null) {
                if (isLeftSide(i)) {
                    int i2 = (i / 2) + 1;
                    if (i2 > this.rowLeft) {
                        this.rowLeft = i2;
                    }
                } else {
                    int i3 = ((i - 20) / 2) + 1;
                    if (i3 > this.rowRight) {
                        this.rowRight = i3;
                    }
                }
            }
        }
        if (this.rowLeft >= 10) {
            this.rowLeft = 10;
        }
        if (this.rowRight >= 10) {
            this.rowRight = 10;
        }
    }

    public Player getPlayerByPos(int i) {
        if (this.playerList != null && isValidPos(i)) {
            return this.playerList[i];
        }
        return null;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    private final void cleanGuardData() {
        this.guardHash.clear();
    }

    private final void setSkillGuardData(Skill skill, byte b, byte[] bArr) {
        short s;
        short s2;
        if (skill != null && bArr != null && bArr.length > 0 && (s = skill.power1) >= 113 && s <= 117 && (s2 = skill.powerValue1) > 0) {
            for (byte b2 : bArr) {
                addGuardData(b2, s, b, s2);
            }
        }
    }

    private final void addGuardData(byte b, int i, byte b2, int i2) {
        if (b < 0 || b >= 34) {
            return;
        }
        this.guardHash.put(new Integer(Tool.setKeyXY(b, i)), new Integer(Tool.setKeyXY(b2, i2)));
    }

    private final byte getGuardPos(byte b, byte b2) {
        Integer num;
        if (this.guardHash.size() <= 0 || b < 0 || b >= 34 || b2 == 6) {
            return (byte) -1;
        }
        Integer num2 = (Integer) this.guardHash.get(new Integer(Tool.setKeyXY(b, 117)));
        int iIntValue = num2 != null ? num2.intValue() : 0;
        if (b2 == 0 || b2 == 1) {
            num = (Integer) this.guardHash.get(new Integer(Tool.setKeyXY(b, 113)));
        } else if (b2 == 2 || b2 == 3) {
            num = (Integer) this.guardHash.get(new Integer(Tool.setKeyXY(b, 114)));
        } else if (b2 == 4) {
            num = (Integer) this.guardHash.get(new Integer(Tool.setKeyXY(b, 115)));
        } else {
            num = b2 != 5 ? null : (Integer) this.guardHash.get(new Integer(Tool.setKeyXY(b, 116)));
        }
        if (num2 == null && num == null) {
            return (byte) -1;
        }
        int iIntValue2 = num != null ? num.intValue() : 0;
        int xKey = Tool.getXKey(iIntValue);
        int yKey = Tool.getYKey(iIntValue);
        int xKey2 = Tool.getXKey(iIntValue2);
        int yKey2 = Tool.getYKey(iIntValue2);
        if (yKey <= yKey2) {
            xKey = xKey2;
            yKey = yKey2;
        }
        if (yKey > 0 && randInt(100) < yKey) {
            return (byte) xKey;
        }
        return (byte) -1;
    }

    public void setPlan(int i, byte[] bArr) {
        byte[][] bArr2 = this.playerPlanData;
        if (bArr2 != null && bArr != null && i >= 0 && i < bArr2.length) {
            bArr2[i] = bArr;
        }
    }

    public byte[] getPlanData(int i) {
        byte[][] bArr = this.playerPlanData;
        if (bArr != null && i >= 0 && i < bArr.length) {
            return bArr[i];
        }
        return null;
    }

    public void clearPlan(int i) {
        byte[][] bArr = this.playerPlanData;
        if (bArr != null && i >= 0 && i < bArr.length) {
            bArr[i] = null;
        }
    }

    public final void cleanAniControlList() {
        this.resultControlList.removeAllElements();
    }

    public final void addAniControl(Control control) {
        if (control == null) {
            return;
        }
        this.resultControlList.addElement(control);
    }

    private static final Vector mergeControlList(Vector vector, boolean z) {
        boolean zIsEffectStatus;
        if (vector == null) {
            return null;
        }
        for (int i = 0; i < vector.size(); i++) {
            Control control = (Control) vector.elementAt(i);
            if (control != null) {
                int i2 = control.counter;
                int i3 = control.int1;
                for (int size = vector.size() - 1; size > i; size--) {
                    Control control2 = (Control) vector.elementAt(size);
                    if (control2 != null) {
                        int i4 = control.int0;
                        int i5 = control2.counter;
                        int i6 = control2.int0;
                        if (i3 == control2.int1 && ((!z || !isEffectStatus(i5, 16)) && isEffectStatus(i2, 64) == isEffectStatus(i5, 64) && ((i4 >= 0 || i6 < 0) && ((i4 < 0 || i6 >= 0) && (zIsEffectStatus = isEffectStatus(i2, 2)) == isEffectStatus(i5, 2) && (zIsEffectStatus || isEffectStatus(i2, 1) == isEffectStatus(i5, 1)))))) {
                            control.counter |= i5;
                            control.int0 += i6;
                            vector.removeElement(control2);
                        }
                    }
                }
            }
        }
        return vector;
    }

    public void logicRound() {
        cleanGuardData();
        cleanAniControlList();
        doRoundBuffer();
        Vector vectorSortModelListBySpeed = sortModelListBySpeed();
        for (int i = 0; i < vectorSortModelListBySpeed.size(); i++) {
            Player player = (Player) vectorSortModelListBySpeed.elementAt(i);
            if (player != null) {
                doRoundHpMp(player);
            }
        }
        for (int i2 = 0; i2 < vectorSortModelListBySpeed.size(); i2++) {
            Player player2 = (Player) vectorSortModelListBySpeed.elementAt(i2);
            if (player2 != null) {
                doAutoSkill(player2);
            }
        }
        Vector vectorSortModelListBySpeed2 = sortModelListBySpeed();
        for (int i3 = 0; i3 < vectorSortModelListBySpeed2.size(); i3++) {
            Player player3 = (Player) vectorSortModelListBySpeed2.elementAt(i3);
            if (player3 != null) {
                byte[] planData = getPlanData(player3.position);
                if (!(planData != null ? doPlayerPlan(player3, planData) : false) && player3.getType() != 3) {
                    if (player3.getType() == 4) {
                        doPetAI(player3);
                    } else if (player3 instanceof Monster) {
                        doMonsterAI((Monster) player3);
                    }
                }
            }
        }
        doEndRoundCheckBuffer();
        this.round = (byte) (this.round + 1);
        updateRoundEndTime();
        this.waitStatus = 0;
        updateBattleResult();
    }

    private final void doRoundHpMp(Player player) {
        int i = player.get(60);
        int i2 = player.get(61);
        Vector vector = new Vector();
        if (i > 0 && !player.isBattleStatus(Define.getBufferBitValue(2)) && !player.isBattleStatus(Define.getBufferBitValue(3))) {
            Define.processBattleHpMpPower(player, 2, i, 0, vector);
        }
        if (i2 > 0 && (!player.isBattleStatus(Define.getBufferBitValue(1)))) {
            Define.processBattleHpMpPower(player, 3, i2, 0, vector);
        }
        for (int i3 = 0; i3 < vector.size(); i3++) {
            addAniControl((Control) vector.elementAt(i3));
        }
    }

    private final void doRoundBuffer() {
        Vector vectorMergeControlList;
        int i = 0;
        while (true) {
            Player[] playerArr = this.playerList;
            if (i >= playerArr.length) {
                return;
            }
            Player player = playerArr[i];
            if (player != null) {
                if (player.isDeadNoWithDelay()) {
                    if (player.isHaveCanNotReliveBuffer()) {
                        player.runBufferList(true);
                    }
                } else if (!player.isBattleStatus(1L) && (vectorMergeControlList = mergeControlList(player.runBufferList(true), true)) != null) {
                    for (int i2 = 0; i2 < vectorMergeControlList.size(); i2++) {
                        addAniControl((Control) vectorMergeControlList.elementAt(i2));
                    }
                }
            }
            i++;
        }
    }

    public void checkDie1Hp(Player player, Vector vector) {
        if (player != null && player.isDead()) {
            Vector vector2 = new Vector();
            if (!player.isTabStatus(134217728) && player.isBattleStatus(Define.getBufferBitValue(27)) && !player.isHaveCanNotReliveBuffer()) {
                player.setTabStatus(true, 134217728);
                if (vector != null) {
                    Define.processBattleReborn(player, 1, 0, 1215, vector);
                } else {
                    Define.processBattleReborn(player, 1, 0, 1215, vector2);
                }
            }
            if (vector == null) {
                for (int i = 0; i < vector2.size(); i++) {
                    addAniControl((Control) vector2.elementAt(i));
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0061  */
    /* JADX WARN: Code duplicated, block: B:23:0x0067  */
    /* JADX WARN: Code duplicated, block: B:27:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f A[SYNTHETIC] */
    private final void doEndRoundCheckBuffer() {
        Vector vector = new Vector();
        int i = 0;
        while (true) {
            Player[] playerArr = this.playerList;
            if (i >= playerArr.length) {
                break;
            }
            Player player = playerArr[i];
            if (player != null) {
                boolean zIsHaveCanNotReliveBuffer = player.isHaveCanNotReliveBuffer();
                if (player.isDead()) {
                    if (player.isTabStatus(268435456) || !player.isBattleStatus(Define.getBufferBitValue(28))) {
                        if (player.isDeadDelay()) {
                            player.setTabStatus(true, 536870912);
                            vector.addElement(Control.createBattleTargetEffect(player.position, 0, 512, 0));
                            player.clearBufferList(false);
                            if (zIsHaveCanNotReliveBuffer) {
                                player.runBufferList(false);
                            }
                        } else if (!player.isDead()) {
                            player.clearBufferList(false);
                            if (zIsHaveCanNotReliveBuffer) {
                                player.runBufferList(false);
                            }
                        } else {
                            player.clearBufferList(false);
                            if (zIsHaveCanNotReliveBuffer) {
                                player.runBufferList(false);
                            }
                        }
                    } else if (!zIsHaveCanNotReliveBuffer) {
                        player.setTabStatus(true, 268435456);
                        Define.processBattleReborn(player, player.get(29), 0, 1215, vector);
                    } else if (!player.isDead()) {
                        player.clearBufferList(false);
                        if (zIsHaveCanNotReliveBuffer) {
                            player.runBufferList(false);
                        }
                    } else {
                        player.clearBufferList(false);
                        if (zIsHaveCanNotReliveBuffer) {
                            player.runBufferList(false);
                        }
                    }
                } else if (!player.isDead() || player.isBattleStatus(1L)) {
                    player.clearBufferList(false);
                    if (zIsHaveCanNotReliveBuffer) {
                        player.runBufferList(false);
                    }
                } else {
                    player.runBufferList(false);
                    doCheckWilBufferRemove(player);
                }
            }
            i++;
        }
        for (int i2 = 0; i2 < vector.size(); i2++) {
            addAniControl((Control) vector.elementAt(i2));
        }
    }

    public void doCheckWilBufferRemove(Player player) {
        Vector vector;
        int iRandRange;
        Buffer buffer;
        if (player == null || (vector = player.battleBufferList) == null || vector.size() <= 0) {
            return;
        }
        Vector vector2 = new Vector();
        for (int i = 0; i < vector.size(); i++) {
            Buffer buffer2 = (Buffer) vector.elementAt(i);
            if (buffer2 != null && buffer2.getStatus() != 0 && Define.getBufferType(buffer2.getStatus()) == 26) {
                vector2.addElement(buffer2);
            }
        }
        if (vector2.size() > 0 && isWilSuccess(player, null, null) && (iRandRange = randRange(0, vector2.size() - 1)) >= 0 && iRandRange < vector2.size() && (buffer = (Buffer) vector2.elementAt(iRandRange)) != null) {
            buffer.destroy(player);
            vector.removeElement(buffer);
            vector2.removeElement(buffer);
            for (int i2 = 0; i2 < vector2.size(); i2++) {
                Buffer buffer3 = (Buffer) vector2.elementAt(i2);
                if (buffer3 != null && buffer3.getStatus() == buffer.getStatus()) {
                    return;
                }
            }
            player.clearBattleStatus(Define.getBufferBitValue(buffer.getStatus()));
        }
    }

    private final void doAutoSkill(Player player) {
        Skill skillByID;
        if (player == null) {
            return;
        }
        if (player instanceof Monster) {
            Skill skillByAI = ((Monster) player).getSkillByAI(this, true);
            if (skillByAI == null) {
                return;
            }
            doUseSkill(player, skillByAI, searchAICursor(player, skillByAI.area));
            return;
        }
        int autoSkillIDByRound = getAutoSkillIDByRound(player);
        if (autoSkillIDByRound >= 0 && (skillByID = player.getSkillByID(autoSkillIDByRound)) != null) {
            doUseSkill(player, autoSkillIDByRound, searchAICursor(player, skillByID.area));
        }
    }

    private int getAutoSkillIDByRound(Player player) {
        if (player == null) {
            return -1;
        }
        if (player.autoSkillID == null) {
            return -2;
        }
        int autoSkillCount = player.getAutoSkillCount();
        if (autoSkillCount <= 0) {
            return -3;
        }
        int i = this.round % autoSkillCount;
        if (i < 0 || i >= player.autoSkillID.length) {
            return -1;
        }
        return player.autoSkillID[i];
    }

    private final boolean doPlayerPlan(Player player, byte[] bArr) {
        if (player == null || bArr == null) {
            return false;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        try {
            byte b = dataInputStream.readByte();
            if (b != 0) {
                if (b == 1) {
                    doAttak(player, dataInputStream.readByte());
                } else if (b == 2) {
                    doUseSkill(player, dataInputStream.readShort(), dataInputStream.readByte());
                } else if (b == 3) {
                    doUseItem(player, dataInputStream.readByte(), dataInputStream.readByte());
                } else if (b == 4) {
                    doEscape(player, false);
                }
                return true;
            }
        } catch (Exception unused) {
        } finally {
            Tool.safeCloseInputStream(dataInputStream);
            Tool.safeCloseInputStream(byteArrayInputStream);
        }
        return false;
    }

    private final boolean isPetSucessGrard(Player player, Player player2, int i, int i2) {
        if (player != null && player2 != null) {
            int skillPowerValue = player.getSkillPowerValue(1, 166);
            int skillPowerValue2 = player2.getSkillPowerValue(1, 161);
            int skillPowerValue3 = player.getSkillPowerValue(1, i);
            if (skillPowerValue3 > skillPowerValue) {
                skillPowerValue = skillPowerValue3;
            }
            if (skillPowerValue > 0 && randInt(100) < skillPowerValue) {
                return true;
            }
            int skillPowerValue4 = player2.getSkillPowerValue(1, i2);
            if (skillPowerValue4 > skillPowerValue2) {
                skillPowerValue2 = skillPowerValue4;
            }
            if (skillPowerValue2 > 0 && randInt(100) < skillPowerValue2) {
                return true;
            }
        }
        return false;
    }

    private final Player getGrardPet(Player player, byte b, boolean z) {
        Player playerPet;
        boolean zIsPetSucessGrard;
        if (player == null || player.getType() != 3 || b == 6 || !isValidBattlePlayer(player)) {
            return null;
        }
        if ((player != null && player.keepout_atk_time > 0 && z) || (playerPet = getPlayerPet(player.position)) == null || !isValidBattlePlayer(playerPet) || playerPet.isBattleStatus(Define.getBufferBitValue(8)) || playerPet.isBattleStatus(Define.getBufferBitValue(9)) || playerPet.isBattleStatus(Define.getBufferBitValue(31))) {
            return null;
        }
        if (b == 0 || b == 1) {
            zIsPetSucessGrard = isPetSucessGrard(player, playerPet, 162, GameText.TI_ENTER);
        } else if (b == 2 || b == 3) {
            zIsPetSucessGrard = isPetSucessGrard(player, playerPet, 163, GameText.TI_AUTO_FIGHT);
        } else if (b == 4) {
            zIsPetSucessGrard = isPetSucessGrard(player, playerPet, 164, 159);
        } else {
            zIsPetSucessGrard = b != 5 ? false : isPetSucessGrard(player, playerPet, 165, 160);
        }
        if (zIsPetSucessGrard) {
            return playerPet;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0078 A[PHI: r15
  0x0078: PHI (r15v13 com.hz.actor.Player) = (r15v6 com.hz.actor.Player), (r15v10 com.hz.actor.Player) binds: [B:32:0x0076, B:41:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    private final void doAttak(Player player, int i) {
        if (player == null || player.isDeadNoWithDelay() || player.isBattleStatus(1L) || player.isBattleStatus(Define.getBufferBitValue(8))) {
            return;
        }
        if (player.isBattleStatus(Define.getBufferBitValue(9))) {
            i = MonsterAI.selectRandActivePlayer(this, player);
        }
        if (isValidPos(i)) {
            Player playerByPos = getPlayerByPos(i);
            if (player.isBattleStatus(Define.getBufferBitValue(31))) {
                playerByPos = player.getbuffer((byte) 31).getTarget();
            }
            if (playerByPos == null) {
                return;
            }
            if ((playerByPos.isDeadNoWithDelay() || playerByPos.isBattleStatus(1L)) && (playerByPos = getPlayerByPos((i = MonsterAI.selectRandTarget(this, player, true)))) == null) {
                return;
            }
            int i2 = i;
            byte attackType = player.getAttackType(null);
            this.atkType = attackType;
            Player grardPet = getGrardPet(playerByPos, attackType, true);
            if (grardPet != null) {
                playerByPos = grardPet;
            } else {
                byte guardPos = getGuardPos(playerByPos.position, this.atkType);
                if (playerByPos != null && playerByPos.keepout_atk_time > 0) {
                    guardPos = -1;
                }
                if (guardPos >= 0) {
                    grardPet = getPlayerByPos(guardPos);
                    if (isValidBattlePlayer(grardPet)) {
                        playerByPos = grardPet;
                    }
                }
            }
            Control controlCreateBattleUseSkillControl = Control.createBattleUseSkillControl(player.position, i2, (byte) -1, player.getAttakAnimePos(), 0, player.getAttackRangeAnime(), 0, null);
            addAniControl(controlCreateBattleUseSkillControl);
            Vector vector = new Vector();
            if (playerByPos.isBattleStatus(1L) || playerByPos.isDeadNoWithDelay()) {
                return;
            }
            if (playerByPos != null) {
                playerByPos.setTabStatus(false, 1073741824);
            }
            calDamage(player, playerByPos, null, vector, 1);
            if (playerByPos != null && playerByPos.isTabStatus(1073741824)) {
                playerByPos.doKeepAtkTime(this);
                playerByPos.setTabStatus(false, 1073741824);
            }
            Control[] controlArr = new Control[vector.size()];
            for (int i3 = 0; i3 < vector.size(); i3++) {
                controlArr[i3] = (Control) vector.elementAt(i3);
            }
            controlCreateBattleUseSkillControl.setSubControlList(controlArr);
        }
    }

    private final void doUseSkill(Player player, int i, int i2) {
        Skill skillByID;
        if (player == null || (skillByID = player.getSkillByID(i)) == null) {
            return;
        }
        doUseSkill(player, skillByID, i2);
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01c4 A[PHI: r1
  0x01c4: PHI (r1v35 com.hz.actor.Player) = (r1v26 com.hz.actor.Player), (r1v30 com.hz.actor.Player) binds: [B:118:0x01c2, B:128:0x01e1] A[DONT_GENERATE, DONT_INLINE]] */
    private final void doUseSkill(Player player, Skill skill, int i) {
        Player player2;
        Player playerByPos;
        int iSelectRandActivePlayer = i;
        if (!isValidPos(iSelectRandActivePlayer) || player == null || player.isDeadNoWithDelay() || player.isBattleStatus(1L) || skill.type == 1) {
            return;
        }
        if (Skill.isCanUse(player, skill, null) && !player.isBattleStatus(Define.getBufferBitValue(8))) {
            if (player.isBattleStatus(Define.getBufferBitValue(31))) {
                Player target = player.getbuffer((byte) 31).getTarget();
                if (skill.type == 2 || isSameSide(player.position, target.position)) {
                    return;
                }
                doAttak(player, target.position);
                return;
            }
            if (player.isBattleStatus(Define.getBufferBitValue(9))) {
                if (skill.type == 2) {
                    return;
                } else {
                    iSelectRandActivePlayer = MonsterAI.selectRandActivePlayer(this, player);
                }
            } else {
                if (player.isBattleStatus(Define.getBufferBitValue(7))) {
                    if (skill.type == 2 || isSameSide(player.position, iSelectRandActivePlayer)) {
                        return;
                    }
                    doAttak(player, iSelectRandActivePlayer);
                    return;
                }
                if (Define.isPhysicalAtkType(skill.skillAtkType)) {
                    if (player.isBattleStatus(Define.getBufferBitValue(6))) {
                        if (skill.type == 2 || isSameSide(player.position, iSelectRandActivePlayer)) {
                            return;
                        }
                        doAttak(player, iSelectRandActivePlayer);
                        return;
                    }
                } else if (player.isBattleStatus(Define.getBufferBitValue(5))) {
                    if (skill.type == 2 || isSameSide(player.position, iSelectRandActivePlayer)) {
                        return;
                    }
                    doAttak(player, iSelectRandActivePlayer);
                    return;
                }
            }
            int i2 = iSelectRandActivePlayer;
            byte[] selectArea = getSelectArea(player.position, i2, skill.area);
            if (selectArea == null) {
                return;
            }
            this.atkType = player.getAttackType(skill);
            Control controlCreateBattleUseSkillControl = Control.createBattleUseSkillControl(player.position, i2, skill.area, skill.position, skill.anime1, skill.anime2, skill.anime3, (player.getType() == 3 || player.getType() == 4) ? skill.name : null);
            addAniControl(controlCreateBattleUseSkillControl);
            Vector vector = new Vector();
            if (skill.useMP > 0) {
                Define.processBattleHpMpPower(player, 3, -skill.useMP, 0, vector, true);
            }
            if (skill.useHP > 0) {
                Define.processBattleHpMpPower(player, 2, -skill.useHP, 0, vector, true);
            }
            setSkillGuardData(skill, player.position, selectArea);
            if (skill.type == 3) {
                if (skill.power1 == 88) {
                    player.removeBufferByStatus((byte) skill.powerValue1);
                }
                if (skill.power2 == 88) {
                    player.removeBufferByStatus((byte) skill.powerValue2);
                }
                if (skill.power3 == 88) {
                    player.removeBufferByStatus((byte) skill.powerValue3);
                }
            }
            Vector vector2 = new Vector();
            boolean z = false;
            for (byte b : selectArea) {
                if (isValidPos(b) && (playerByPos = getPlayerByPos(b)) != null && !playerByPos.isBattleStatus(1L) && (!playerByPos.isDead() || (!playerByPos.isDeadDelay() && skill.isRebornSkill()))) {
                    vector2.addElement(playerByPos);
                }
            }
            boolean zIsExpendHp = isExpendHp(skill, this.atkType);
            int size = vector2.size();
            boolean z2 = false;
            int i3 = 0;
            while (i3 < size) {
                Player player3 = (Player) vector2.elementAt(i3);
                Player grardPet = getGrardPet(player3, this.atkType, zIsExpendHp);
                if (grardPet != null) {
                    player2 = grardPet;
                } else {
                    byte guardPos = getGuardPos(player3.position, this.atkType);
                    if (player3 != null && player3.keepout_atk_time > 0 && zIsExpendHp) {
                        guardPos = -1;
                    }
                    if (guardPos >= 0) {
                        grardPet = getPlayerByPos(guardPos);
                        if (isValidBattlePlayer(grardPet)) {
                            player2 = grardPet;
                        }
                    }
                    player2 = player3;
                }
                if (player2 != null) {
                    player2.setTabStatus(z, 1073741824);
                }
                Player player4 = player2;
                boolean z3 = zIsExpendHp;
                boolean z4 = z2;
                Vector vector3 = vector2;
                boolean z5 = z;
                if (calDamage(player, player2, skill, vector, size)) {
                    processSkillPower(player4, player, skill, vector);
                    if (player4 != null && player4.isTabStatus(1073741824)) {
                        player4.doKeepAtkTime(this);
                        player4.setTabStatus(z5, 1073741824);
                    }
                    z2 = true;
                } else {
                    z2 = z4;
                }
                i3++;
                zIsExpendHp = z3;
                z = z5;
                vector2 = vector3;
            }
            int i4 = z;
            if (z2) {
                int powerValue = skill.getPowerValue(GameText.TI_TEMP_TALK);
                if (powerValue < 0) {
                    powerValue = i4;
                }
                int powerValue2 = skill.getPowerValue(GameText.TI_INTO_ACTIVITY_MAP);
                if (powerValue2 > 0) {
                    powerValue += (powerValue2 * player.get(29)) / 100;
                }
                if (powerValue > 0) {
                    Define.processBattleHpMpPower(player, 2, powerValue, i4, vector);
                }
                int powerValue3 = skill.getPowerValue(GameText.TI_QUIT);
                if (powerValue3 < 0) {
                    powerValue3 = i4;
                }
                int powerValue4 = skill.getPowerValue(GameText.TI_PET_HAND);
                if (powerValue4 > 0) {
                    powerValue3 += (powerValue4 * player.get(30)) / 100;
                }
                if (powerValue3 > 0) {
                    Define.processBattleHpMpPower(player, 3, powerValue3, i4, vector);
                }
            }
            Control[] controlArr = new Control[vector.size()];
            for (int i5 = i4; i5 < vector.size(); i5++) {
                controlArr[i5] = (Control) vector.elementAt(i5);
            }
            controlCreateBattleUseSkillControl.setSubControlList(controlArr);
        }
    }

    private boolean isExpendHp(Skill skill, byte b) {
        if (skill == null) {
            return true;
        }
        return !(b == 5 || b == 6) || skill.getPowerValue(49) < 0 || skill.getPowerValue(50) < 0;
    }

    private final void processSkillPower(Player player, Player player2, Skill skill, Vector vector) {
        if (player == null || skill == null) {
            return;
        }
        if (skill.power1 > 0) {
            Define.processBattlePower(this, player, player2, skill, skill.power1, skill.powerValue1, skill.statusBit1, skill.round, skill.anime3, vector);
        }
        if (skill.power2 > 0) {
            Define.processBattlePower(this, player, player2, skill, skill.power2, skill.powerValue2, skill.statusBit2, skill.round, skill.anime3, vector);
        }
        if (skill.power3 > 0) {
            Define.processBattlePower(this, player, player2, skill, skill.power3, skill.powerValue3, skill.statusBit3, skill.round, skill.anime3, vector);
        }
    }

    private final void doUseItem(Player player, int i, int i2) {
        PlayerBag playerBag;
        short s;
        Item bagItemBySlotPos;
        Player playerByPos;
        if (player == null || player.isDeadNoWithDelay() || player.isBattleStatus(1L) || (playerBag = player.bag) == null || (bagItemBySlotPos = playerBag.getBagItemBySlotPos((s = (short) i))) == null) {
            return;
        }
        if (Item.isValidEquipRequire(player, bagItemBySlotPos, null) && bagItemBySlotPos.isCanUse(2) && !player.isBattleStatus(Define.getBufferBitValue(8))) {
            int iSelectRandActivePlayer = player.isBattleStatus(Define.getBufferBitValue(9)) ? MonsterAI.selectRandActivePlayer(this, player) : i2;
            byte[] selectArea = getSelectArea(player.position, iSelectRandActivePlayer, bagItemBySlotPos.area);
            if (selectArea == null) {
                return;
            }
            Control controlCreateBattleUseSkillControl = Control.createBattleUseSkillControl(player.position, iSelectRandActivePlayer, bagItemBySlotPos.area, (byte) 0, 2, 1215, 0, player.getType() == 3 ? bagItemBySlotPos.name : null);
            addAniControl(controlCreateBattleUseSkillControl);
            Vector vector = new Vector();
            for (byte b : selectArea) {
                if (b >= 0 && b < 34 && (playerByPos = getPlayerByPos(b)) != null && !playerByPos.isBattleStatus(1L) && (!playerByPos.isDead() || (!playerByPos.isDeadDelay() && bagItemBySlotPos.isRebornItem()))) {
                    if (playerByPos != null) {
                        playerByPos.setTabStatus(false, 1073741824);
                    }
                    processItemPower(playerByPos, bagItemBySlotPos, vector);
                }
            }
            Control[] controlArr = new Control[vector.size()];
            for (int i3 = 0; i3 < vector.size(); i3++) {
                controlArr[i3] = (Control) vector.elementAt(i3);
            }
            controlCreateBattleUseSkillControl.setSubControlList(controlArr);
            playerBag.removeBagItemByPos(s, 1);
        }
    }

    private final void processItemPower(Player player, Item item, Vector vector) {
        if (player == null || item == null) {
            return;
        }
        if (item.power1 > 0) {
            Define.processBattlePower(this, player, null, null, item.power1, item.powerValue1, 0, item.round, 0, vector);
        }
        if (item.power2 > 0) {
            Define.processBattlePower(this, player, null, null, item.power2, item.powerValue2, 0, item.round, 0, vector);
        }
    }

    private final void doEscape(Player player, boolean z) {
        if (player == null || player.isDead() || player.isBattleStatus(Define.getBufferBitValue(8))) {
            return;
        }
        player.setBattleStatus(1L);
        addAniControl(Control.createBattleEscape(player.position, (byte) 1));
    }

    private final byte isEscapeSuccess(Player player) {
        int i;
        int i2;
        int i3;
        if (player == null) {
            return (byte) 0;
        }
        int i4 = 20;
        if (isLeftSide(player.position)) {
            i = 34;
        } else {
            i = 20;
            i4 = 0;
        }
        int i5 = -1;
        while (i4 < i) {
            Player playerByPos = getPlayerByPos(i4);
            if (playerByPos != null && (i3 = playerByPos.get(106)) > i5) {
                i5 = i3;
            }
            i4++;
        }
        int i6 = player.get(106) - i5;
        if (i6 <= -7) {
            i2 = 40;
        } else {
            i2 = i6 >= 7 ? 95 : 75;
        }
        return randInt(100) < i2 ? (byte) 1 : (byte) 0;
    }

    private final void doPetAI(Player player) {
        if (isValidBattlePlayer(player)) {
            doAttak(player, MonsterAI.selectValueTarget(this, player, 2, true));
        }
    }

    private final void doMonsterAI(Monster monster) {
        if (isValidBattlePlayer(monster)) {
            Skill skillByAI = monster.getSkillByAI(this, false);
            if (monster.getAITargetPos() == 100) {
                doEscape(monster, true);
                return;
            }
            byte attackTarget = monster.getAttackTarget(this);
            if (isValidPos(attackTarget)) {
                if (skillByAI == null) {
                    doAttak(monster, attackTarget);
                } else {
                    doUseSkill(monster, skillByAI, attackTarget);
                }
            }
        }
    }

    private final Vector sortModelListBySpeed() {
        Vector vector = new Vector();
        if (this.playerList == null) {
            return vector;
        }
        int i = 0;
        while (true) {
            Player[] playerArr = this.playerList;
            if (i >= playerArr.length) {
                return vector;
            }
            Player player = playerArr[i];
            if (player != null) {
                int i2 = 0;
                while (i2 < vector.size()) {
                    if (player.get(31) > ((Player) vector.elementAt(i2)).get(31)) {
                        vector.insertElementAt(player, i2);
                        break;
                    }
                    i2++;
                }
                if (i2 == vector.size()) {
                    vector.addElement(player);
                }
            }
            i++;
        }
    }

    public boolean calInsight(Player player, Player player2, Skill skill, Vector vector) {
        int iCalc;
        byte b = this.atkType;
        if (b != 4 && b != 5) {
            return false;
        }
        int i = (skill == null || skill.useMP <= 0) ? 0 : skill.useMP;
        if (player2.get(3) < i || (iCalc = calc(22, player2, player, skill)) <= 0) {
            return false;
        }
        boolean z = randInt(100) < iCalc;
        if (z) {
            player2.addValue(3, -i);
            delDamageEffect(new int[5], player, player2, skill, vector, vector);
        }
        return z;
    }

    public boolean calDamage(Player player, Player player2, Skill skill, Vector vector, int i) {
        Vector vector2;
        Vector vector3;
        byte b;
        if (player == null || player2 == null) {
            return false;
        }
        if (skill != null && Define.getSkillAreaPlayerNum(skill.area) != 1 && (b = this.atkType) != 4 && b != 5 && player2.isBattleStatus(Define.getBufferBitValue(14))) {
            WorldMessage.addSystemChat(Utilities.manageString(GameText.STR_BATTLE_ATKTYPE_MAGIC_INVALID, player2.getName()));
            return false;
        }
        if (this.atkType == 6) {
            int[] iArr = new int[5];
            iArr[1] = iArr[1] | 2;
            delDamageEffect(iArr, player, player2, skill, vector, vector);
            return true;
        }
        if (player2.isBattleStatus(Define.getBufferBitValue(21))) {
            WorldMessage.addSystemChat(Utilities.manageString(GameText.STR_BATTLE_BUFFER_INVINCIBLE, player2.getName()));
            return false;
        }
        if (player2.isBattleStatus(Define.getBufferBitValue(15)) && !Define.isPhysicalAtkType(this.atkType)) {
            WorldMessage.addSystemChat(Utilities.manageString(GameText.STR_BATTLE_BUFFER_RESIST_MAGIC, player2.getName()));
            return false;
        }
        if (player2.isBattleStatus(Define.getBufferBitValue(16)) && Define.isPhysicalAtkType(this.atkType)) {
            WorldMessage.addSystemChat(Utilities.manageString(GameText.STR_BATTLE_BUFFER_RESIST_PHYSIC, player2.getName()));
            return false;
        }
        if (calInsight(player, player2, skill, vector)) {
            return false;
        }
        this.isLeftHand = true;
        this.block = 0;
        int i2 = player.get(35);
        this.totalHitTime = i2;
        if (skill != null) {
            this.totalHitTime = i2 + skill.atk_time;
        }
        this.totalHitTime = Tool.sumValue(this.totalHitTime, 0, 1, 99);
        if (Define.isPhysicalAtkType(this.atkType)) {
            this.block = calc(21, player2, player, skill);
        }
        int i3 = player.get(77);
        int i4 = player.get(78);
        boolean z = i3 > 0 && i4 > 0;
        if (i3 <= 0 && i4 > 0) {
            this.isLeftHand = false;
        }
        Vector vector4 = new Vector();
        Vector vector5 = new Vector();
        boolean z2 = false;
        int i5 = 0;
        while (true) {
            if (i5 >= this.totalHitTime) {
                vector2 = vector5;
                vector3 = vector4;
                break;
            }
            int[] iArrCalcDirectDamage = calcDirectDamage(player, player2, skill, i);
            if (z) {
                this.isLeftHand = !this.isLeftHand;
            }
            boolean z3 = (iArrCalcDirectDamage == null || !isEffectStatus(iArrCalcDirectDamage[1], 2)) ? z2 : true;
            if (z3) {
                this.block -= 10;
            }
            int i6 = i5;
            vector2 = vector5;
            vector3 = vector4;
            boolean z4 = z;
            delDamageEffect(iArrCalcDirectDamage, player, player2, skill, vector4, vector2);
            if (player2.isDead()) {
                checkDie1Hp(player2, null);
                z2 = z3;
                break;
            }
            i5 = i6 + 1;
            z2 = z3;
            vector5 = vector2;
            vector4 = vector3;
            z = z4;
        }
        Vector vectorMergeControlList = vector3.size() >= ((skill == null || Define.getSkillAreaPlayerNum(skill.area) <= 2) ? 10 : 5) ? mergeControlList(vector3, false) : vector3;
        Vector vectorMergeControlList2 = mergeControlList(vector2, false);
        for (int i7 = 0; i7 < vectorMergeControlList.size(); i7++) {
            vector.addElement(vectorMergeControlList.elementAt(i7));
        }
        for (int i8 = 0; i8 < vectorMergeControlList2.size(); i8++) {
            vector.addElement(vectorMergeControlList2.elementAt(i8));
        }
        return z2;
    }

    public void delDamageEffect(int[] iArr, Player player, Player player2, Skill skill, Vector vector, Vector vector2) {
        if (iArr == null) {
            return;
        }
        int i = 2;
        boolean zIsEffectStatus = isEffectStatus(iArr[1], 2);
        int i2 = -iArr[0];
        if (zIsEffectStatus) {
            player2.addValue(2, i2);
            player.addValue(63, -i2);
        }
        if (player2.isDeadNoWithDelay()) {
            iArr[1] = iArr[1] | 8;
        }
        vector.addElement(Control.createBattleTargetEffect(player2.position, i2, iArr[1], 0));
        if (zIsEffectStatus) {
            int i3 = iArr[3];
            if (i3 > 0) {
                player.addValue(2, i3);
                vector2.addElement(Control.createBattleTargetEffect(player.position, i3, 2, 0));
            }
            int i4 = iArr[4];
            if (i4 > 0) {
                player.addValue(3, i4);
                vector2.addElement(Control.createBattleTargetEffect(player.position, i4, 66, 0));
            }
            int i5 = -iArr[2];
            if (i5 != 0) {
                player.addValue(2, i5);
                player2.addValue(63, -i5);
                if (player.isDeadNoWithDelay()) {
                    checkDie1Hp(player, null);
                    i = 10;
                }
                vector2.addElement(Control.createBattleTargetEffect(player.position, i5, i, 0));
            }
        }
    }

    public int[] calcDirectDamage(Player player, Player player2, Skill skill, int i) {
        int i2;
        int[] iArr = new int[5];
        if (player == null || player2 == null) {
            return iArr;
        }
        boolean z = randInt(100) < calc(31, player, player2, skill);
        int iCalc = calc(30, player, player2, skill);
        int i3 = player2.isBattleStatus(Define.getBufferBitValue(10)) ? 20 : 0;
        if (player2.isBattleStatus(Define.getBufferBitValue(3))) {
            i3 += 10;
        }
        if (i3 > 0) {
            iCalc += (i3 * iCalc) / 100;
        }
        if (randInt(100) < calc(14, player, player2, skill)) {
            iCalc = (iCalc * 15) / 10;
            iArr[1] = iArr[1] | 4;
        }
        if (z && this.block > 0) {
            if (randInt(100) < this.block) {
                z = false;
            }
            iArr[1] = iArr[1] | 1;
        }
        if (z) {
            if (iCalc > 0 && player2.keepout_atk_time > 0) {
                if (!player2.isTabStatus(1073741824)) {
                    iArr[1] = iArr[1] | 16384;
                }
                player2.setTabStatus(true, 1073741824);
                if (player2.getType() != 2 || skill == null || skill.power1 != 50 || skill.power2 != 50 || skill.power3 != 50) {
                    iCalc = 0;
                }
            }
            iArr[2] = calBackValue(player, player2, skill, iCalc);
            int iCalTouchDmg = calTouchDmg(player2, player, skill, iCalc);
            if (iCalc != iCalTouchDmg) {
                iArr[1] = iArr[1] | 256;
            }
            int iCalDefFieldDmg = calDefFieldDmg(player2, iCalTouchDmg);
            if (iCalTouchDmg != iCalDefFieldDmg) {
                iArr[1] = iArr[1] | 128;
            }
            i2 = iCalDefFieldDmg;
        } else {
            i2 = iCalc;
        }
        iArr[0] = i2;
        if (z) {
            iArr[1] = iArr[1] | 2;
            int i4 = i2;
            iArr[3] = calHPMPGetValue(player, skill, i4, true, i);
            iArr[4] = calHPMPGetValue(player, skill, i4, false, i);
        }
        return iArr;
    }

    public boolean isWilSuccess(Player player, Player player2, Skill skill) {
        int powerValue = player.get(48);
        if (skill != null) {
            powerValue -= skill.getPowerValue(155);
        }
        if (player2 != null && player != player2) {
            powerValue -= player2.get(204);
        }
        if (powerValue <= 0) {
            return false;
        }
        if (powerValue > 700) {
            powerValue = 700;
        }
        return randInt(1000) < powerValue;
    }

    public int calTouchDmgOld(Player player, Skill skill, int i) {
        if (player == null) {
            return i;
        }
        int powerValue = player.get(49);
        if (skill != null) {
            powerValue -= skill.getPowerValue(GameText.TI_DELETE_ARMY);
        }
        if (powerValue <= 0) {
            return i;
        }
        int i2 = i - powerValue;
        if (i2 < 0) {
            return 0;
        }
        return i2;
    }

    public int calTouchDmg(Player player, Player player2, Skill skill, int i) {
        if (player == null) {
            return i;
        }
        int iCalTouch = calTouch(player);
        if (skill != null) {
            iCalTouch -= skill.getPowerValue(GameText.TI_DELETE_ARMY);
        }
        if (player2 != null && player != player2) {
            iCalTouch -= player2.get(205);
        }
        if (iCalTouch > 700) {
            iCalTouch = 700;
        }
        if (iCalTouch <= 0) {
            return i;
        }
        int i2 = i - ((iCalTouch * i) / 1000);
        if (i2 < 0) {
            return 0;
        }
        return i2;
    }

    public static int calTouch(Player player) {
        if (player == null) {
            return 0;
        }
        int i = player.get(49);
        if (player.isBattleStatus(Define.getBufferBitValue(3))) {
            i /= 2;
        }
        if (player.isBattleStatus(Define.getBufferBitValue(10))) {
            i /= 2;
        }
        if (i <= 0) {
            return 0;
        }
        return i;
    }

    public int calHPMPGetValue(Player player, Skill skill, int i, boolean z, int i2) {
        int i3;
        int powerValue;
        if (player == null || player.isDead()) {
            return 0;
        }
        if (i2 <= 0) {
            i2 = 1;
        }
        if (z) {
            if (player.isBattleStatus(Define.getBufferBitValue(2))) {
                return 0;
            }
            i3 = player.get(57);
            if (skill != null) {
                powerValue = skill.getPowerValue(GameText.TI_PET_AUTO);
                i3 += powerValue;
            }
        } else {
            if (player.isBattleStatus(Define.getBufferBitValue(1))) {
                return 0;
            }
            i3 = player.get(58);
            if (skill != null) {
                powerValue = skill.getPowerValue(150);
                i3 += powerValue;
            }
        }
        int i4 = i3 / i2;
        if (i4 <= 0) {
            return 0;
        }
        if (i4 > 1000) {
            i4 = 1000;
        }
        return (i * i4) / 1000;
    }

    public int calBackValue(Player player, Player player2, Skill skill, int i) {
        int iCalc;
        if (player2.isBattleStatus(Define.getBufferBitValue(8)) || player.isBattleStatus(Define.getBufferBitValue(21))) {
            return 0;
        }
        byte b = this.atkType;
        if (b == 4) {
            if (player.isBattleStatus(Define.getBufferBitValue(15))) {
                return 0;
            }
            iCalc = calc(24, player2, player, skill);
        } else if (!Define.isPhysicalAtkType(b)) {
            iCalc = 0;
        } else {
            if (player.isBattleStatus(Define.getBufferBitValue(16))) {
                return 0;
            }
            iCalc = calc(23, player2, player, skill);
        }
        if (iCalc > 0 && randInt(100) < iCalc) {
            return (i * iCalc) / 100;
        }
        return 0;
    }

    public int calDefFieldDmg(Player player, int i) {
        int i2;
        int i3;
        if (player == null || i == 0 || (i2 = player.get(54)) <= 0 || (i3 = player.get(3)) <= 0) {
            return i;
        }
        if (i3 <= i2) {
            i2 = i3;
        }
        int iMin = Math.min(i, i2);
        int i4 = -iMin;
        player.addValue(3, i4);
        player.addValue(54, i4);
        return i - iMin;
    }

    public int calc(int i, Player player, Player player2, Skill skill) {
        int equipWeaponType;
        int iCalc;
        int powerValue;
        Skill skill2 = skill == null ? Skill.DUMMY_SKILL : skill;
        if (i == 1) {
            int powerValue2 = (player.get(43) + skill2.getPowerValue(82)) - player2.get(42);
            int i2 = player.get(46);
            int powerValue3 = (i2 <= 70 ? i2 : 70) + skill2.getPowerValue(85);
            return powerValue2 < powerValue3 ? powerValue3 : powerValue2;
        }
        if (i == 2) {
            int powerValue4 = (player.get(43) + skill2.getPowerValue(82)) - player2.get(42);
            int i3 = player.get(46);
            int powerValue5 = (i3 <= 70 ? i3 : 70) + skill2.getPowerValue(85);
            return powerValue4 < powerValue5 ? powerValue5 : powerValue4;
        }
        if (i == 3) {
            int powerValue6 = player.get(44) + skill2.getPowerValue(82);
            int levelIncludeLevel2 = getLevelIncludeLevel2(player2);
            return (powerValue6 * 10) / (levelIncludeLevel2 <= 0 ? 1 : levelIncludeLevel2);
        }
        if (i == 30) {
            return calcWithType(30, player.getAttackType(skill2), player, player2, skill2);
        }
        if (i == 31) {
            return calcWithType(31, player.getAttackType(skill2), player, player2, skill2);
        }
        switch (i) {
            case 5:
                int iCalc2 = calc(8, player2, player, skill2);
                int iCalc3 = calc(11, player, player2, skill2);
                int iRandRange = randRange(95, 105);
                int i4 = 100 - iCalc2;
                int i5 = i4 * iCalc3 * iRandRange;
                int i6 = ((iCalc3 <= 0 || iRandRange <= 0 || i4 <= 0 || i5 >= 0) ? i5 : Integer.MAX_VALUE) / 10000;
                if (i6 <= 0) {
                    return 1;
                }
                return i6;
            case 6:
                int iCalc4 = calc(9, player2, player, skill2);
                int iCalc5 = calc(12, player, player2, skill2);
                int iRandRange2 = randRange(95, 105);
                int i7 = 100 - iCalc4;
                int i8 = i7 * iCalc5 * iRandRange2;
                int i9 = ((i7 <= 0 || iCalc5 <= 0 || iRandRange2 <= 0 || i8 >= 0) ? i8 : Integer.MAX_VALUE) / 10000;
                if (i9 <= 0) {
                    return 1;
                }
                return i9;
            case 7:
                int iCalc6 = calc(10, player2, player, skill2);
                int iCalc7 = calc(13, player, player2, skill2);
                int iRandRange3 = randRange(95, 105);
                int i10 = 100 - iCalc6;
                int i11 = i10 * iCalc7 * iRandRange3;
                int i12 = ((i10 <= 0 || iCalc7 <= 0 || iRandRange3 <= 0 || i11 >= 0) ? i11 : Integer.MAX_VALUE) / 10000;
                if (i12 <= 0) {
                    return 1;
                }
                return i12;
            case 8:
                int powerValue7 = (((player.get(39) - player2.get(52)) - skill2.getPowerValue(87)) * 80) / 100;
                int levelIncludeLevel3 = getLevelIncludeLevel2(player2) + 12;
                int i13 = powerValue7 / (levelIncludeLevel3 <= 0 ? 1 : levelIncludeLevel3);
                if (i13 > 75) {
                    return 75;
                }
                if (i13 < 0) {
                    return 0;
                }
                return i13;
            case 9:
                int powerValue8 = (((player.get(40) - player2.get(52)) - skill2.getPowerValue(87)) * 80) / 100;
                int levelIncludeLevel4 = getLevelIncludeLevel2(player2) + 12;
                int i14 = powerValue8 / (levelIncludeLevel4 <= 0 ? 1 : levelIncludeLevel4);
                if (i14 > 75) {
                    return 75;
                }
                if (i14 < 0) {
                    return 0;
                }
                return i14;
            case 10:
                int powerValue9 = (((player.get(41) - player2.get(59)) - skill2.getPowerValue(86)) * 80) / 100;
                int levelIncludeLevel5 = getLevelIncludeLevel2(player2) + 12;
                int i15 = powerValue9 / (levelIncludeLevel5 <= 0 ? 1 : levelIncludeLevel5);
                if (i15 > 75) {
                    return 75;
                }
                if (i15 < 0) {
                    return 0;
                }
                return i15;
            case 11:
                iCalc = (player.get(36) / this.totalHitTime) + calc(20, player, player2, skill2);
                powerValue = skill2.getPowerValue(81) / this.totalHitTime;
                break;
            case 12:
                iCalc = (player.get(37) / this.totalHitTime) + calc(20, player, player2, skill2);
                powerValue = skill2.getPowerValue(81) / this.totalHitTime;
                break;
            case 13:
                return (player.get(38) / this.totalHitTime) + ((player.bag == null || (equipWeaponType = player.getEquipWeaponType()) == 19 || equipWeaponType == 34 || equipWeaponType == 37 || equipWeaponType == 38 || equipWeaponType == 39) ? calc(20, player, player2, skill2) : 0) + (skill2.getPowerValue(81) / this.totalHitTime);
            case 14:
                int powerValue10 = player.get(45) + skill2.getPowerValue(84);
                int levelIncludeLevel6 = getLevelIncludeLevel2(player2);
                return (powerValue10 * 15) / (levelIncludeLevel6 <= 0 ? 1 : levelIncludeLevel6);
            default:
                switch (i) {
                    case 20:
                        return randRange(player.get(33), player.get(34));
                    case 21:
                        int powerValue11 = (player.get(51) - skill2.getPowerValue(153)) - player2.get(202);
                        int levelIncludeLevel7 = getLevelIncludeLevel2(player2);
                        int i16 = (powerValue11 * 7) / (levelIncludeLevel7 <= 0 ? 1 : levelIncludeLevel7);
                        if (i16 < 0) {
                            i16 = 0;
                        }
                        if (i16 > 70) {
                            return 70;
                        }
                        return i16;
                    case 22:
                        int powerValue12 = (player.get(53) - skill2.getPowerValue(154)) - player2.get(203);
                        int levelIncludeLevel8 = getLevelIncludeLevel2(player2);
                        int i17 = (powerValue12 * 7) / (levelIncludeLevel8 <= 0 ? 1 : levelIncludeLevel8);
                        if (i17 < 0) {
                            i17 = 0;
                        }
                        if (i17 > 100) {
                            return 100;
                        }
                        return i17;
                    case 23:
                        int powerValue13 = (player.get(55) - skill2.getPowerValue(151)) - player2.get(200);
                        int levelIncludeLevel9 = getLevelIncludeLevel2(player2);
                        int i18 = (powerValue13 * 7) / (levelIncludeLevel9 <= 0 ? 1 : levelIncludeLevel9);
                        if (i18 < 0) {
                            i18 = 0;
                        }
                        return i18 > player.get(64) ? player.get(64) : i18;
                    case 24:
                        int powerValue14 = (player.get(56) - skill2.getPowerValue(152)) - player2.get(201);
                        int levelIncludeLevel10 = getLevelIncludeLevel2(player2);
                        int i19 = (powerValue14 * 7) / (levelIncludeLevel10 <= 0 ? 1 : levelIncludeLevel10);
                        if (i19 < 0) {
                            i19 = 0;
                        }
                        return i19 > player.get(64) ? player.get(64) : i19;
                    default:
                        return 0;
                }
        }
        return iCalc + powerValue;
    }

    public int calcWithType(int i, byte b, Player player, Player player2, Skill skill) {
        if (i != 30) {
            if (i != 31) {
                return 0;
            }
            switch (b) {
                case 0:
                case 1:
                    return calc(1, player, player2, skill);
                case 2:
                case 3:
                    return calc(2, player, player2, skill);
                case 4:
                case 5:
                    return calc(3, player, player2, skill);
                case 6:
                    return 100;
                default:
                    return 0;
            }
        }
        if (b == 0 || b == 1) {
            return calc(5, player, player2, skill);
        }
        if (b == 2 || b == 3) {
            return calc(6, player, player2, skill);
        }
        if (b != 4) {
            return 0;
        }
        return calc(7, player, player2, skill);
    }

    public int randInt(int i) {
        Random random = this.random;
        if (random == null) {
            return 0;
        }
        return Math.abs(random.nextInt()) % i;
    }

    public int randRange(int i, int i2) {
        return i == i2 ? i : i + randInt((i2 - i) + 1);
    }

    public static boolean isSameSide(int i, int i2) {
        return getPositionSide(i) == getPositionSide(i2);
    }

    public boolean isValidPos(int i, int i2) {
        int i3;
        int i4 = this.rowLeft * 2;
        if (isLeftSide(i)) {
            i3 = 0;
        } else {
            i3 = 20;
            i4 = 34;
        }
        return i2 >= i3 && i2 < i4;
    }

    public boolean isValidBattlePlayer(Player player) {
        return (player == null || player.isDeadNoWithDelay() || player.isBattleStatus(1L)) ? false : true;
    }

    public boolean isHavePlayer(int i, int i2) {
        while (i < i2) {
            Player playerByPos = getPlayerByPos(i);
            if (playerByPos != null && playerByPos.getType() == 3) {
                return true;
            }
            i++;
        }
        return false;
    }

    public byte getActivePlayerNum(int i, int i2, boolean z) {
        byte b = 0;
        while (i < i2) {
            Player playerByPos = getPlayerByPos(i);
            if (playerByPos != null && ((!z || playerByPos.getType() == 3) && isValidBattlePlayer(playerByPos))) {
                b = (byte) (b + 1);
            }
            i++;
        }
        return b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:41:0x0082  */
    /* JADX WARN: Code duplicated, block: B:45:0x0090  */
    /* JADX WARN: Code duplicated, block: B:46:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x0099  */
    /* JADX WARN: Code duplicated, block: B:53:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x009e A[SYNTHETIC] */
    public byte[] getSelectArea(int i, int i2, byte b) {
        byte[] allTypeTarget;
        int i3;
        int searchTypeByArea = Define.getSearchTypeByArea(b);
        int i4 = 0;
        if (searchTypeByArea != 1) {
            if (searchTypeByArea != 2) {
                if (searchTypeByArea == 3) {
                    if (i != i2) {
                        return null;
                    }
                    return new byte[]{(byte) i2};
                }
                if (searchTypeByArea == 4) {
                    return new byte[]{(byte) i2};
                }
            } else if (!isSameSide(i, i2)) {
                return null;
            }
        } else if (isSameSide(i, i2)) {
            return null;
        }
        Vector vector = new Vector();
        switch (b) {
            case 0:
            case 10:
            case 20:
                vector = getColumnTypeTarget(i2, 1, false);
                allTypeTarget = null;
                if (vector != null && vector.size() > 0) {
                    allTypeTarget = getTarget(vector);
                    if (b == 38) {
                        if (allTypeTarget != null && allTypeTarget.length > 0) {
                            i3 = 0;
                            while (i4 < allTypeTarget.length) {
                                if (allTypeTarget[i4] == i) {
                                    i3 = 1;
                                }
                                i4++;
                            }
                            i4 = i3;
                        }
                        if (i4 == 0) {
                            return null;
                        }
                    }
                }
                return allTypeTarget;
            case 1:
            case 11:
            case 21:
            case 38:
                vector = getRowTypeTarget(i2, 1);
                allTypeTarget = null;
                if (vector != null) {
                    allTypeTarget = getTarget(vector);
                    if (b == 38) {
                        if (allTypeTarget != null) {
                            i3 = 0;
                            while (i4 < allTypeTarget.length) {
                                if (allTypeTarget[i4] == i) {
                                    i3 = 1;
                                }
                                i4++;
                            }
                            i4 = i3;
                        }
                        if (i4 == 0) {
                            return null;
                        }
                    }
                }
                return allTypeTarget;
            case 2:
            case 12:
            case 22:
                vector = getColumnTypeTarget(i2, 2, false);
                allTypeTarget = null;
                if (vector != null) {
                    allTypeTarget = getTarget(vector);
                    if (b == 38) {
                        if (allTypeTarget != null) {
                            i3 = 0;
                            while (i4 < allTypeTarget.length) {
                                if (allTypeTarget[i4] == i) {
                                    i3 = 1;
                                }
                                i4++;
                            }
                            i4 = i3;
                        }
                        if (i4 == 0) {
                            return null;
                        }
                    }
                }
                return allTypeTarget;
            case 3:
            case 13:
            case 23:
                vector = getColumnTypeTarget(i2, 3, false);
                allTypeTarget = null;
                if (vector != null) {
                    allTypeTarget = getTarget(vector);
                    if (b == 38) {
                        if (allTypeTarget != null) {
                            i3 = 0;
                            while (i4 < allTypeTarget.length) {
                                if (allTypeTarget[i4] == i) {
                                    i3 = 1;
                                }
                                i4++;
                            }
                            i4 = i3;
                        }
                        if (i4 == 0) {
                            return null;
                        }
                    }
                }
                return allTypeTarget;
            case 4:
            case 14:
            case 24:
                vector = getColumnTypeTarget(i2, 4, false);
                allTypeTarget = null;
                if (vector != null) {
                    allTypeTarget = getTarget(vector);
                    if (b == 38) {
                        if (allTypeTarget != null) {
                            i3 = 0;
                            while (i4 < allTypeTarget.length) {
                                if (allTypeTarget[i4] == i) {
                                    i3 = 1;
                                }
                                i4++;
                            }
                            i4 = i3;
                        }
                        if (i4 == 0) {
                            return null;
                        }
                    }
                }
                return allTypeTarget;
            case 5:
            case 15:
            case 25:
                vector = getColumnTypeTarget(i2, 5, false);
                allTypeTarget = null;
                if (vector != null) {
                    allTypeTarget = getTarget(vector);
                    if (b == 38) {
                        if (allTypeTarget != null) {
                            i3 = 0;
                            while (i4 < allTypeTarget.length) {
                                if (allTypeTarget[i4] == i) {
                                    i3 = 1;
                                }
                                i4++;
                            }
                            i4 = i3;
                        }
                        if (i4 == 0) {
                            return null;
                        }
                    }
                }
                return allTypeTarget;
            case 6:
            case 16:
            case 26:
                vector = getColumnTypeTarget(i2, 3, true);
                allTypeTarget = null;
                if (vector != null) {
                    allTypeTarget = getTarget(vector);
                    if (b == 38) {
                        if (allTypeTarget != null) {
                            i3 = 0;
                            while (i4 < allTypeTarget.length) {
                                if (allTypeTarget[i4] == i) {
                                    i3 = 1;
                                }
                                i4++;
                            }
                            i4 = i3;
                        }
                        if (i4 == 0) {
                            return null;
                        }
                    }
                }
                return allTypeTarget;
            case 7:
            case 17:
            case 27:
                vector = getRowTypeTarget(i2, 2);
                allTypeTarget = null;
                if (vector != null) {
                    allTypeTarget = getTarget(vector);
                    if (b == 38) {
                        if (allTypeTarget != null) {
                            i3 = 0;
                            while (i4 < allTypeTarget.length) {
                                if (allTypeTarget[i4] == i) {
                                    i3 = 1;
                                }
                                i4++;
                            }
                            i4 = i3;
                        }
                        if (i4 == 0) {
                            return null;
                        }
                    }
                }
                return allTypeTarget;
            case 8:
            case 18:
            case 28:
                vector = getRowTypeTarget(i2, 3);
                allTypeTarget = null;
                if (vector != null) {
                    allTypeTarget = getTarget(vector);
                    if (b == 38) {
                        if (allTypeTarget != null) {
                            i3 = 0;
                            while (i4 < allTypeTarget.length) {
                                if (allTypeTarget[i4] == i) {
                                    i3 = 1;
                                }
                                i4++;
                            }
                            i4 = i3;
                        }
                        if (i4 == 0) {
                            return null;
                        }
                    }
                }
                return allTypeTarget;
            case 9:
            case 19:
            case 29:
            case 36:
            case 37:
                int positionSide = getPositionSide(i2);
                if (b == 9 || b == 37) {
                    positionSide = -1;
                }
                allTypeTarget = getAllTypeTarget(positionSide, i, b);
                if (vector != null) {
                    allTypeTarget = getTarget(vector);
                    if (b == 38) {
                        if (allTypeTarget != null) {
                            i3 = 0;
                            while (i4 < allTypeTarget.length) {
                                if (allTypeTarget[i4] == i) {
                                    i3 = 1;
                                }
                                i4++;
                            }
                            i4 = i3;
                        }
                        if (i4 == 0) {
                            return null;
                        }
                    }
                }
                return allTypeTarget;
            case 30:
            case 35:
            default:
                allTypeTarget = null;
                if (vector != null) {
                    allTypeTarget = getTarget(vector);
                    if (b == 38) {
                        if (allTypeTarget != null) {
                            i3 = 0;
                            while (i4 < allTypeTarget.length) {
                                if (allTypeTarget[i4] == i) {
                                    i3 = 1;
                                }
                                i4++;
                            }
                            i4 = i3;
                        }
                        if (i4 == 0) {
                            return null;
                        }
                    }
                }
                return allTypeTarget;
            case 31:
            case 32:
            case 33:
            case 34:
                return new byte[]{(byte) i2};
        }
    }

    public Vector getColumnTypeTarget(int i, int i2, boolean z) {
        int i3;
        Vector vector = new Vector();
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 % 2 == 0) {
                if (z && i4 == 0) {
                    getLeftRightTypeTarget(vector, i);
                } else {
                    i3 = i - ((i4 / 2) * 2);
                }
            } else {
                i3 = (((i4 / 2) + 1) * 2) + i;
            }
            if (isValidPos(i, i3)) {
                vector.addElement(new Integer(i3));
            }
        }
        return vector;
    }

    public Vector getRowTypeTarget(int i, int i2) {
        int i3;
        Vector vector = new Vector();
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 % 2 == 0) {
                i3 = i - ((i4 / 2) * 2);
            } else {
                i3 = (((i4 / 2) + 1) * 2) + i;
            }
            if (isValidPos(i, i3)) {
                getLeftRightTypeTarget(vector, i3);
            }
        }
        return vector;
    }

    public static void getLeftRightTypeTarget(Vector vector, int i) {
        vector.addElement(new Integer(i));
        vector.addElement(new Integer(i % 2 == 0 ? i + 1 : i - 1));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x001d  */
    /* JADX WARN: Code duplicated, block: B:22:0x002d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0032  */
    /* JADX WARN: Code duplicated, block: B:28:0x003d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x003e  */
    public byte[] getAllTypeTarget(int i, int i2, int i3) {
        int rightPosNum;
        int i4;
        int i5;
        byte[] bArr;
        int i6;
        boolean z = true;
        if (i != 1) {
            if (i == 2) {
                i4 = 20;
                rightPosNum = getRightPosNum() + 20;
            } else {
                rightPosNum = 34;
            }
            i5 = rightPosNum - i4;
            if (i5 <= 0) {
                return null;
            }
            bArr = new byte[i5];
            if (i2 >= 0 && (i3 == 36 || i3 == 37)) {
                z = false;
            }
            i6 = 0;
            while (i4 < rightPosNum) {
                if (!z || i4 != i2) {
                    bArr[i6] = (byte) i4;
                    i6++;
                }
                i4++;
            }
            if (i6 > i5) {
                return null;
            }
            byte[] bArr2 = new byte[i6];
            System.arraycopy(bArr, 0, bArr2, 0, i6);
            return bArr2;
        }
        rightPosNum = getLeftPosNum();
        i4 = 0;
        i5 = rightPosNum - i4;
        if (i5 <= 0) {
            return null;
        }
        bArr = new byte[i5];
        if (i2 >= 0) {
            z = false;
        }
        i6 = 0;
        while (i4 < rightPosNum) {
            if (!z) {
                bArr[i6] = (byte) i4;
                i6++;
            } else {
                bArr[i6] = (byte) i4;
                i6++;
            }
            i4++;
        }
        if (i6 > i5) {
            return null;
        }
        byte[] bArr3 = new byte[i6];
        System.arraycopy(bArr, 0, bArr3, 0, i6);
        return bArr3;
    }

    public static byte[] getTarget(Vector vector) {
        if (vector == null || vector.size() <= 0) {
            return null;
        }
        byte[] bArr = new byte[vector.size()];
        for (int i = 0; i < vector.size(); i++) {
            Integer num = (Integer) vector.elementAt(i);
            if (num != null) {
                bArr[i] = num.byteValue();
            }
        }
        return bArr;
    }

    public int countNotNullPlayerPos(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return 0;
        }
        int i = 0;
        for (byte b : bArr) {
            if (isValidBattlePlayer(getPlayerByPos(b))) {
                i++;
            }
        }
        return i;
    }

    public Player getPlayerPet(int i) {
        Player playerByPos = getPlayerByPos(i);
        if (playerByPos == null || playerByPos.getType() != 3) {
            return null;
        }
        int i2 = i - 1;
        if (isLeftSide(i)) {
            i2 = i + 1;
        }
        Player playerByPos2 = getPlayerByPos(i2);
        if (playerByPos2 != null && playerByPos2.getType() == 4) {
            return playerByPos2;
        }
        return null;
    }

    public static int getPetOwnerPos(Player player) {
        if (player == null) {
            return -1;
        }
        if (player instanceof MyPet) {
            MyPet myPet = (MyPet) player;
            if (myPet.owner != null) {
                return myPet.owner.position;
            }
        }
        return player.position;
    }

    public int searchAICursor(Player player, byte b) {
        return searchAICursor(player, b, false);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0037  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0030, code lost:
    
        if (isLeftSide(r11.position) != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003d, code lost:
    
        if (isLeftSide(r11.position) != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0040, code lost:
    
        r5 = 20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int searchAICursor(com.hz.actor.Player r11, byte r12, boolean r13) {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hz.battle.Battle.searchAICursor(com.hz.actor.Player, byte, boolean):int");
    }

    public void setWaitStatus(int i) {
        this.waitStatus = (1 << i) | this.waitStatus;
    }

    public void clearWaitStatus(int i) {
        this.waitStatus = (~(1 << i)) & this.waitStatus;
    }

    public boolean isWaitStatus(int i) {
        return ((1 << i) & this.waitStatus) != 0;
    }

    public int getLevelIncludeLevel2(Player player) {
        return player.get(106) + player.get(118);
    }
}
