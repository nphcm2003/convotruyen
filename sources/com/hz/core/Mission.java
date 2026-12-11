package com.hz.core;

import com.hz.actor.Model;
import com.hz.actor.NPC;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.main.GameText;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.WorldMessage;
import com.hz.map.GameMap;
import com.hz.net.Message;
import com.hz.string.PowerString;
import com.hz.ui.UIAction;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.util.Vector;
import kotlin.UShort;

/* JADX INFO: loaded from: classes2.dex */
public class Mission {
    public static final byte AUTO_MOVE_ERROR26 = -26;
    public static final byte AUTO_MOVE_ERROR27 = -27;
    public static final short MISSION_HAVE_SPECAIL_EXECTUE = 1024;
    public static final short MISSION_HAVE_SPECAIL_REWARD = 512;
    public static final int MISSION_HAVE_SPECAIL_REWARD2 = 32768;
    public static final byte MISSION_IS_CITY_OR_COUNTRY = 32;
    public static final short MISSION_IS_COUNTRY_TASK = 2048;
    public static final byte MISSION_IS_ESCORT = 64;
    public static final short MISSION_IS_ESTEAM = 128;
    public static final short MISSION_IS_GUIDE_BAG = 16384;
    public static final short MISSION_IS_GUIDE_MISSION = 8192;
    public static final short MISSION_IS_ONE_KEY = 4096;
    public static final int MISSION_IS_ONE_KEY_SHOW = 1048576;
    public static final int MISSION_IS_RANDOM = 2097152;
    public static final byte MISSION_SET_DAILY = 2;
    public static final byte MISSION_SET_SUBMIT = 1;
    public static final byte MISSION_SET_UNDELETABLE = 16;
    public static final byte MISSION_SET_UNLIMITED = 8;
    public static final byte MISSION_SET_WEEKLY = 4;
    public static final short MISSION_SHOW_GUIDE = 256;
    public static final byte MISSION_STATUS_ACCEPT = 2;
    public static final byte MISSION_STATUS_NOT_ACCEPT = 8;
    public static final byte MISSION_STATUS_NOT_SUBMIT = 4;
    public static final byte MISSION_STATUS_SUBMIT = 1;
    public static int doingMissionID;
    public static byte newRadarGx;
    public static byte newRadarGy;
    public static short newRadarMapID;
    public short acceptBattleID;
    public byte acceptJumpMapGx;
    public byte acceptJumpMapGy;
    public short acceptJumpMapID;
    public short cityArmy;
    public short cityProsperity;
    public short countryArmy;
    public short countryIron;
    public short countryLand;
    public short countryPeople;
    public short countryProsperity;
    public short countryStone;
    public short countryWood;
    public String desc;
    public String dialogNotStartNotReady;
    public String dialogStartFinish;
    public String dialogStartNotFinish;
    public int exp;
    public short honor;
    private short id;
    public byte level;
    public short mapId;
    public int money2;
    public int money3;
    public String name;
    public byte npcId;
    public short promoteProsperity;
    public byte radarGx;
    public byte radarGy;
    public short radarMapID;
    public int setting;
    public String simpleDesc;
    public short submitBattleID;
    public byte submitJumpMapGx;
    public byte submitJumpMapGy;
    public short submitJumpMapID;
    public short submitNextMissionID;
    public Item[] rewardItems = null;
    public Item[] selectItems = null;
    public Condition[] acceptCondition = null;
    public Condition[] submitCondition = null;
    public int[] escortCost = null;

    public boolean isRandomMission() {
        return (this.setting & 2097152) > 0;
    }

    public boolean couldNotDel() {
        return (this.setting & 16) > 0;
    }

    public boolean isDirectSubmit() {
        return (this.setting & 1) > 0;
    }

    public boolean isUnLimitSubmit() {
        return (this.setting & 8) > 0;
    }

    public boolean isEscort() {
        return (this.setting & 64) > 0;
    }

    public boolean isEscortTeam() {
        return (this.setting & 128) > 0;
    }

    public boolean isCityOrCountry() {
        return (this.setting & 32) > 0;
    }

    public boolean isCountryAssignTask() {
        return (this.setting & 2048) != 0;
    }

    public boolean isShowGuide() {
        return (this.setting & 256) != 0;
    }

    public boolean isOneKeyMission() {
        return (this.setting & 4096) != 0;
    }

    public boolean isOneKeyShow() {
        return (this.setting & 1048576) != 0;
    }

    public void setOneKeySHow() {
        this.setting |= 1048576;
    }

    public boolean isGuideMission() {
        return (isEscort() || (this.setting & 8192) == 0) ? false : true;
    }

    public boolean isGuideBag() {
        return (isEscort() || (this.setting & 16384) == 0) ? false : true;
    }

    public boolean isHaveSpecailReward() {
        return (this.setting & 512) != 0;
    }

    public boolean isHaveSpecailReward2() {
        return (this.setting & 32768) != 0;
    }

    public boolean isHaveSpecailExecute() {
        return (this.setting & 1024) != 0;
    }

    public boolean isVisibleAndSubmit(NPC npc, int i) {
        if (npc == null) {
            return false;
        }
        if (isCityOrCountry()) {
            if (this.npcId != npc.missionGroupID) {
                return false;
            }
        } else {
            if (Define.isAllocateCityMap(i) || Define.isAllocateCountryMap(i)) {
                return false;
            }
            if (Define.isAllocateMirrorMap(i)) {
                i = GameWorld.orgMapID;
            }
            if (Define.isCommonMap(i) && this.mapId != i) {
                return false;
            }
            if (Define.isCommonMap(i) && this.npcId != npc.getId()) {
                return false;
            }
        }
        return true;
    }

    public static void setNewRadar(Mission mission) {
        short s;
        if (mission == null || (s = mission.radarMapID) <= 0) {
            return;
        }
        newRadarMapID = s;
        newRadarGx = mission.radarGx;
        newRadarGy = mission.radarGy;
    }

    public static void clearNewRadar(Mission mission) {
        if (mission != null && mission.radarMapID == newRadarMapID && mission.radarGx == newRadarGx && mission.radarGy == newRadarGy) {
            newRadarMapID = (short) 0;
            newRadarGx = (byte) 0;
            newRadarGy = (byte) 0;
        }
    }

    public Mission(short s) {
        this.id = s;
    }

    public String getNameInfo() {
        return this.name + getPlayerMissionName(GameWorld.myPlayer);
    }

    public String getPlayerMissionName(Player player) {
        return isComplete(player) ? PowerString.makeColorString("[Xong]", 65280) : "";
    }

    public static Mission fromBytes(byte[] bArr) {
        Mission missionFromBytes = null;
        if (bArr == null) {
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        try {
            missionFromBytes = fromBytes(dataInputStream);
        } catch (Exception unused) {
        } finally {
            Tool.safeCloseInputStream(byteArrayInputStream);
            Tool.safeCloseInputStream(dataInputStream);
        }
        return missionFromBytes;
    }

    public static Mission fromBytes(DataInputStream dataInputStream) throws Exception {
        Mission mission = new Mission(dataInputStream.readShort());
        mission.name = dataInputStream.readUTF();
        mission.level = dataInputStream.readByte();
        mission.simpleDesc = dataInputStream.readUTF();
        mission.desc = dataInputStream.readUTF();
        mission.setting = dataInputStream.readShort() & UShort.MAX_VALUE;
        mission.mapId = dataInputStream.readShort();
        mission.npcId = dataInputStream.readByte();
        short s = dataInputStream.readShort();
        mission.radarMapID = s;
        if (s > 0) {
            mission.radarGx = dataInputStream.readByte();
            mission.radarGy = dataInputStream.readByte();
        }
        mission.dialogNotStartNotReady = dataInputStream.readUTF();
        mission.dialogStartNotFinish = dataInputStream.readUTF();
        mission.dialogStartFinish = dataInputStream.readUTF();
        mission.exp = dataInputStream.readInt();
        mission.money2 = dataInputStream.readShort();
        mission.money3 = dataInputStream.readShort();
        if (mission.isHaveSpecailReward()) {
            mission.honor = dataInputStream.readShort();
            mission.countryLand = dataInputStream.readShort();
            mission.countryProsperity = dataInputStream.readShort();
            mission.countryPeople = dataInputStream.readShort();
            mission.countryWood = dataInputStream.readShort();
            mission.countryStone = dataInputStream.readShort();
            mission.countryIron = dataInputStream.readShort();
            mission.cityArmy = dataInputStream.readShort();
            mission.cityProsperity = dataInputStream.readShort();
            mission.promoteProsperity = dataInputStream.readShort();
        }
        if (mission.isHaveSpecailReward2()) {
            mission.countryArmy = dataInputStream.readShort();
        }
        if (mission.isHaveSpecailExecute()) {
            short s2 = dataInputStream.readShort();
            mission.acceptJumpMapID = s2;
            if (s2 > 0) {
                mission.acceptJumpMapGx = dataInputStream.readByte();
                mission.acceptJumpMapGy = dataInputStream.readByte();
            }
            short s3 = dataInputStream.readShort();
            mission.submitJumpMapID = s3;
            if (s3 > 0) {
                mission.submitJumpMapGx = dataInputStream.readByte();
                mission.submitJumpMapGy = dataInputStream.readByte();
            }
            mission.acceptBattleID = dataInputStream.readShort();
            mission.submitBattleID = dataInputStream.readShort();
            mission.submitNextMissionID = dataInputStream.readShort();
        }
        if (mission.isEscort()) {
            mission.escortCost = new int[]{dataInputStream.readInt(), 0, 0};
            mission.escortCost[1] = dataInputStream.readInt();
            mission.escortCost[2] = dataInputStream.readInt();
            dataInputStream.readByte();
            dataInputStream.readByte();
        }
        int i = dataInputStream.readByte();
        if (i > 0) {
            mission.rewardItems = new Item[i];
            for (int i2 = 0; i2 < i; i2++) {
                mission.rewardItems[i2] = Item.fromMissionBytes(dataInputStream);
            }
        }
        int i3 = dataInputStream.readByte();
        if (i3 > 0) {
            mission.selectItems = new Item[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                mission.selectItems[i4] = Item.fromMissionBytes(dataInputStream);
            }
        }
        int i5 = dataInputStream.readByte();
        if (i5 > 0) {
            mission.acceptCondition = new Condition[i5];
            for (int i6 = 0; i6 < i5; i6++) {
                mission.acceptCondition[i6] = Condition.fromBytes(dataInputStream);
            }
        }
        int i7 = dataInputStream.readByte();
        if (i7 > 0) {
            mission.submitCondition = new Condition[i7];
            for (int i8 = 0; i8 < i7; i8++) {
                mission.submitCondition[i8] = Condition.fromBytes(dataInputStream);
            }
        }
        mission.init();
        return mission;
    }

    public void init() {
        this.simpleDesc = convertDesc(this.simpleDesc);
        this.desc = convertDesc(this.desc);
        this.dialogNotStartNotReady = convertDesc(this.dialogNotStartNotReady);
        this.dialogStartNotFinish = convertDesc(this.dialogStartNotFinish);
        this.dialogStartFinish = convertDesc(this.dialogStartFinish);
    }

    public static String convertDesc(String str) {
        Player player;
        if (Tool.isNullText(str) || (player = GameWorld.myPlayer) == null) {
            return str;
        }
        return Utilities.manageString(Utilities.manageString(Utilities.manageString(Utilities.manageString(Utilities.manageString(Utilities.manageString(str, "{1}", player.getName(), true), "{2}", player.getSex() == 0 ? GameText.STR_SEUL : GameText.STR_HEROINE, true), "{3}", player.getSex() == 0 ? GameText.STR_CHILDE : GameText.STR_GIRL, true), "{4}", player.getSex() == 0 ? GameText.STR_BORTHER : GameText.STR_SISTER, true), "{5}", player.getSex() == 0 ? GameText.STR_KID : GameText.STR_SLAVE_GIRL, true), "{6}", player.getSex() == 0 ? GameText.STR_PRINCE : GameText.STR_PRINCESS, true);
    }

    public byte getMissionStatus(Player player) {
        return getMissionStatus(player, null);
    }

    public byte getMissionStatus(Player player, Vector vector) {
        boolean z = false;
        if (player.getMissionById(this.id) != null) {
            return isComplete(player) ? (byte) 0 : (byte) 1;
        }
        if (vector == null || vector.size() <= 0) {
            z = true;
            break;
        }
        for (int i = 0; i < vector.size(); i++) {
            Integer num = (Integer) vector.elementAt(i);
            if (num != null && num.intValue() == player.getId()) {
                z = true;
                break;
            }
        }
        return (isCanAccept(player) && z) ? (byte) 2 : (byte) 3;
    }

    public boolean isShowNotAcceptMission(Player player) {
        Condition[] conditionArr;
        if (player != null && (conditionArr = this.acceptCondition) != null && conditionArr.length > 1) {
            Condition condition = conditionArr[0];
            if (condition.getType() != 0 && condition.isConditionOfSatisfy(player)) {
                return true;
            }
        }
        return false;
    }

    public String getMissionRewardString(boolean z, int i) {
        String string;
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        String strMakeColorString = "";
        if (this.exp > 0) {
            StringBuilder sb = new StringBuilder("");
            sb.append(Utilities.manageString(GameText.STR_MISSION_REWARD_EXP, this.exp + "  "));
            string = sb.toString();
        } else {
            string = "";
        }
        if (i > 0) {
            string = string + GameText.STR_MONEY1 + i + "  ";
        }
        if (this.money2 > 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(GameText.STR_MONEY2);
            if (isEscort()) {
                str = "(Chưa biết)";
            } else {
                str = this.money2 + "";
            }
            sb2.append(str);
            sb2.append("  ");
            string = sb2.toString();
        }
        if (this.money3 > 0) {
            string = string + GameText.STR_MONEY3 + this.money3 + "  ";
        }
        if (this.honor > 0) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string);
            sb3.append(Utilities.manageString(GameText.STR_MISSION_REWARD_HONOR, ((int) this.honor) + "  "));
            string = sb3.toString();
        }
        if (this.cityProsperity > 0) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(string);
            sb4.append(Utilities.manageString(GameText.STR_MISSION_REWARD_CITY_PROS, ((int) this.cityProsperity) + "  "));
            string = sb4.toString();
        }
        if (this.cityArmy > 0) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(string);
            sb5.append(Utilities.manageString(GameText.STR_MISSION_REWARD_CITY_ARMY, ((int) this.cityArmy) + "  "));
            string = sb5.toString();
        }
        if (this.countryArmy > 0) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(string);
            sb6.append(Utilities.manageString(GameText.STR_MISSION_REWARD_COUNTRY_ARMY, ((int) this.countryArmy) + "  "));
            string = sb6.toString();
        }
        if (this.countryLand > 0) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(string);
            sb7.append(Utilities.manageString(GameText.STR_MISSION_REWARD_COUNTRY_LAND, ((int) this.countryLand) + "  "));
            string = sb7.toString();
        }
        if (this.countryProsperity > 0) {
            if (this.promoteProsperity > 0) {
                strMakeColorString = PowerString.makeColorString("+" + ((int) this.promoteProsperity), 65280);
            }
            StringBuilder sb8 = new StringBuilder();
            sb8.append(string);
            sb8.append(Utilities.manageString(GameText.STR_MISSION_REWARD_COUNTRY_PROS, ((int) this.countryProsperity) + strMakeColorString + "  "));
            string = sb8.toString();
        }
        if (this.countryPeople > 0) {
            StringBuilder sb9 = new StringBuilder();
            sb9.append(string);
            sb9.append(Utilities.manageString(GameText.STR_MISSION_REWARD_COUNTRY_PEOP, ((int) this.countryPeople) + "  "));
            string = sb9.toString();
        }
        if (this.countryWood > 0) {
            StringBuilder sb10 = new StringBuilder();
            sb10.append(string);
            sb10.append(Utilities.manageString(GameText.STR_MISSION_REWARD_COUNTRY_WOOD, ((int) this.countryWood) + "  "));
            string = sb10.toString();
        }
        if (this.countryStone > 0) {
            StringBuilder sb11 = new StringBuilder();
            sb11.append(string);
            sb11.append(Utilities.manageString(GameText.STR_MISSION_REWARD_COUNTRY_STONE, ((int) this.countryStone) + "  "));
            string = sb11.toString();
        }
        if (this.countryIron > 0) {
            StringBuilder sb12 = new StringBuilder();
            sb12.append(string);
            sb12.append(Utilities.manageString(GameText.STR_MISSION_REWARD_COUNTRY_IRON, ((int) this.countryIron) + "  "));
            string = sb12.toString();
        }
        if (!Tool.isNullText(string)) {
            string = string + "\n";
        }
        String str2 = string + Item.getRewardItemListDesc(this.rewardItems);
        if (!Tool.isNullText(str2)) {
            stringBuffer.append(PowerString.makeColorString("Phần thưởng：", 16776960) + str2);
        }
        if (z && this.selectItems != null) {
            stringBuffer.append(PowerString.makeColorString("Vật phẩm có thể chọn：", 16776960));
            stringBuffer.append("\n");
            stringBuffer.append(Item.getRewardItemListDesc(this.selectItems));
        }
        return stringBuffer.toString();
    }

    public String getEscortDesc() {
        int[] iArr;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.desc);
        stringBuffer.append("\n\n");
        if (isEscort() && (iArr = this.escortCost) != null && iArr.length >= 3) {
            stringBuffer.append(PowerString.makeColorString("Tiền cọc nhiệm vụ：", 16776960));
            stringBuffer.append("\n");
            if (this.escortCost[0] > 0) {
                stringBuffer.append(this.escortCost[0] + Model.getMoneyText(11));
            }
            if (this.escortCost[1] > 0) {
                stringBuffer.append(this.escortCost[1] + Model.getMoneyText(12));
            }
            if (this.escortCost[2] > 0) {
                stringBuffer.append(this.escortCost[2] + Model.getMoneyText(13));
            }
            stringBuffer.append("\n");
        }
        stringBuffer.append(getMissionRewardString(true, 0));
        return stringBuffer.toString();
    }

    public String getSubmitDetails() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.dialogStartFinish + "\n");
        String conditionDesc = getConditionDesc(this.submitCondition);
        if (!Tool.isNullText(conditionDesc)) {
            stringBuffer.append(PowerString.makeColorString("Xong：", 16776960) + conditionDesc);
            stringBuffer.append("\n");
        }
        stringBuffer.append(getMissionRewardString(false, 0));
        return stringBuffer.toString();
    }

    public String getDetails(boolean z) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.desc);
        stringBuffer.append("\n");
        if (z && !Tool.isNullText(this.simpleDesc)) {
            stringBuffer.append("(" + PowerString.makeColorString(this.simpleDesc, 16776960) + ")");
            stringBuffer.append("\n");
        }
        stringBuffer.append("\n");
        String conditionDesc = getConditionDesc(this.submitCondition);
        if (!Tool.isNullText(conditionDesc)) {
            stringBuffer.append(PowerString.makeColorString(GameText.STR_NPC_MISSION_DEST, 16776960) + conditionDesc);
            stringBuffer.append("\n");
        }
        stringBuffer.append(getMissionRewardString(true, 0));
        return stringBuffer.toString();
    }

    public String getDoingDesc(boolean z) {
        StringBuffer stringBuffer = new StringBuffer();
        String conditionDesc = getConditionDesc(this.submitCondition);
        if (!Tool.isNullText(conditionDesc)) {
            stringBuffer.append(PowerString.makeColorString(GameText.STR_NPC_MISSION_DEST, 16776960) + conditionDesc);
            stringBuffer.append("\n");
        }
        if (z) {
            stringBuffer.append(this.simpleDesc + "\n");
        } else {
            stringBuffer.append(this.dialogStartNotFinish + "\n");
        }
        return stringBuffer.toString();
    }

    public String getConditionDesc(Condition[] conditionArr) {
        if (conditionArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < conditionArr.length; i++) {
            Condition condition = conditionArr[i];
            if (condition != null) {
                String conditionDesc = condition.getConditionDesc();
                if (!Tool.isNullText(conditionDesc)) {
                    if (i > 0) {
                        stringBuffer.append("\n");
                    }
                    stringBuffer.append(conditionDesc);
                }
            }
        }
        return stringBuffer.toString();
    }

    public boolean isHasSelectItem() {
        Item[] itemArr = this.selectItems;
        if (itemArr != null && itemArr.length > 0) {
            int i = 0;
            while (true) {
                Item[] itemArr2 = this.selectItems;
                if (i >= itemArr2.length) {
                    break;
                }
                if (itemArr2[i] != null) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public boolean isCanAccept(Player player) {
        if (player == null || this.level > player.getLevel()) {
            return false;
        }
        if (this.acceptCondition == null) {
            return true;
        }
        int i = 0;
        while (true) {
            Condition[] conditionArr = this.acceptCondition;
            if (i >= conditionArr.length) {
                return true;
            }
            if (!conditionArr[i].isConditionOfSatisfy(player)) {
                return false;
            }
            i++;
        }
    }

    public boolean isComplete(Player player) {
        if (this.submitCondition == null) {
            return true;
        }
        int i = 0;
        while (true) {
            Condition[] conditionArr = this.submitCondition;
            if (i >= conditionArr.length) {
                return true;
            }
            if (!conditionArr[i].isConditionOfSatisfy(player)) {
                return false;
            }
            i++;
        }
    }

    public void updateKillMission(int i, int i2, StringBuffer stringBuffer) {
        if (this.submitCondition == null) {
            return;
        }
        int i3 = 0;
        while (true) {
            Condition[] conditionArr = this.submitCondition;
            if (i3 >= conditionArr.length) {
                return;
            }
            Condition condition = conditionArr[i3];
            if (condition != null) {
                condition.updateKilledMonsterNum(i, i2, stringBuffer);
            }
            i3++;
        }
    }

    public void updateHaveItemDesc(int i, StringBuffer stringBuffer) {
        if (this.submitCondition == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            Condition[] conditionArr = this.submitCondition;
            if (i2 >= conditionArr.length) {
                return;
            }
            Condition condition = conditionArr[i2];
            if (condition != null) {
                condition.updateHaveItemNum(i, stringBuffer);
            }
            i2++;
        }
    }

    public void cleanKillMission() {
        Condition[] conditionArr = this.submitCondition;
        if (conditionArr == null || conditionArr.length <= 0) {
            return;
        }
        int i = 0;
        while (true) {
            Condition[] conditionArr2 = this.submitCondition;
            if (i >= conditionArr2.length) {
                return;
            }
            Condition condition = conditionArr2[i];
            if (condition != null) {
                condition.cleanKillMonster();
            }
            i++;
        }
    }

    public boolean isBagFullByRewardItem(Player player, Item item) {
        PlayerBag playerBag;
        if (player == null || (playerBag = player.bag) == null) {
            return true;
        }
        return playerBag.isBagFull(this.rewardItems, item);
    }

    public static final boolean doAcceptMissionMsg(Player player, NPC npc, Mission mission) {
        Message receiveMsg;
        int[] iArr;
        if (player == null || npc == null || mission == null) {
            return false;
        }
        if ((mission.isEscort() && (iArr = mission.escortCost) != null && iArr.length == 3 && !Model.checkEnoughMoney(iArr[0], iArr[1], iArr[2])) || !MsgHandler.waitForRequest(MsgHandler.createTastAcceptMsg((short) npc.getId(), mission.getId())) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        if (!receiveMsg.getBoolean()) {
            player.addMission(mission);
            if (!Tool.isNullText(mission.simpleDesc)) {
                WorldMessage.addPromptMsg(Utilities.manageString(GameText.STR_MISSION_BULLETIN, mission.simpleDesc));
            }
            GameWorld.checkNPCRelaMissions(true);
            mission.doAcceptEndCheck(npc);
            return true;
        }
        if (receiveMsg.getByte() != 0) {
            UIHandler.errorMessage(receiveMsg.getString());
            return false;
        }
        MsgHandler.processMissionReward(player, mission.id, receiveMsg);
        GameWorld.checkNPCRelaMissions(true);
        mission.doSubmitEndCheck(npc);
        return true;
    }

    public static boolean doSubmitMissionMsg(Player player, NPC npc, Mission mission, Item item) {
        if (player == null || npc == null || mission == null) {
            return false;
        }
        doingMissionID = mission.id;
        if (mission.exp > 0 && player.isTourist() && doTouristSubmitMission()) {
            return false;
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createTaskDeliverMsg((short) npc.getId(), mission.id, item != null ? item.id : -1))) {
            return false;
        }
        player.submitMission(mission);
        GameWorld.checkNPCRelaMissions(true);
        mission.doSubmitEndCheck(npc);
        return true;
    }

    public static final boolean doDeleteMissionMsg(Player player, Mission mission) {
        if (mission == null || player.getMissionById(mission.id) == null || !MsgHandler.waitForRequest(MsgHandler.createTaskAbandonMsg(mission.getId()))) {
            return false;
        }
        player.deleteMission(mission);
        GameWorld.checkNPCRelaMissions(true, true);
        return true;
    }

    public short getId() {
        return this.id;
    }

    public static boolean checkPlayerMissionStatus(Player player, int i, byte b) {
        if (i <= 0 || player == null) {
            return true;
        }
        if ((b & 1) != 0 && isMissionFinish(player, i)) {
            return true;
        }
        Mission missionById = player.getMissionById((short) i);
        if (missionById == null) {
            return ((b & 8) == 0 || isMissionFinish(player, i)) ? false : true;
        }
        if (missionById.isComplete(player)) {
            return (b & 4) != 0;
        }
        return (b & 2) != 0;
    }

    public static boolean isMissionFinish(Player player, int i) {
        if (player == null) {
            return false;
        }
        byte[] bArr = player.missionStatus;
        if (i >= 0 && bArr != null) {
            int i2 = i / 8;
            int i3 = i % 8;
            if (i2 >= 0 && i2 < bArr.length && (bArr[i2] & (1 << i3)) != 0) {
                return true;
            }
        }
        return false;
    }

    public static void finishMission(Player player, short s) {
        setMissionStatus(player, s, true);
    }

    public static void setMissionStatus(Player player, short s, boolean z) {
        if (player == null) {
            return;
        }
        byte[] bArr = player.missionStatus;
        if (s < 0 || bArr == null) {
            return;
        }
        int i = s / 8;
        int i2 = s % 8;
        if (i < 0 || i >= bArr.length) {
            return;
        }
        if (z) {
            bArr[i] = (byte) ((1 << i2) | bArr[i]);
        } else {
            bArr[i] = (byte) ((~(1 << i2)) & bArr[i]);
        }
    }

    public static boolean isHaveSubmitMission(Player player, NPC npc) {
        Mission[] missionArr = player.missionList;
        if (missionArr != null && missionArr.length >= 0) {
            int curMapID = GameWorld.getCurMapID();
            for (Mission mission : missionArr) {
                if (mission != null && mission.isVisibleAndSubmit(npc, curMapID) && mission.isComplete(player)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean doMissionAutoPathMsg(int i) {
        Message receiveMsg;
        Player player;
        if (!MsgHandler.waitForRequest(MsgHandler.createAutoMoveMsg(i)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null || (player = GameWorld.myPlayer) == null) {
            return false;
        }
        byte b = receiveMsg.getByte();
        if (b < 0) {
            String string = receiveMsg.getString();
            if (b != -26 && b != -27) {
                UIHandler.alertMessage(string);
            }
            return false;
        }
        player.fromBytesByAutoMove(receiveMsg);
        UIHandler.closeAllUI();
        return true;
    }

    private final void doShowGuide(Model model) {
        GameMap gameMap;
        if (model == null) {
            return;
        }
        int curMapID = GameWorld.getCurMapID();
        if (Define.isAllocateMirrorMap(curMapID)) {
            curMapID = GameWorld.orgMapID;
        }
        if (curMapID == this.radarMapID && (gameMap = GameWorld.gameMap) != null) {
            gameMap.makeArrowGuide(model, model.getGx(), model.getGy(), this.radarGx, this.radarGy, 6);
        }
    }

    public void doAcceptEndCheck(NPC npc) {
        if (isShowGuide()) {
            doShowGuide(GameWorld.myPlayer);
        }
        short s = this.acceptBattleID;
        if (s > 0) {
            GameWorld.toBattle(s);
            return;
        }
        short s2 = this.acceptJumpMapID;
        if (s2 > 0) {
            GameWorld.doJumpMap(s2, this.acceptJumpMapGx, this.acceptJumpMapGy);
            return;
        }
        if (isGuideMission()) {
            GameWorld.setGuide(3);
            if (GameWorld.isHaveGuide()) {
                return;
            }
        }
        if (isOneKeyMission()) {
            NPC.doMissionInfoView(GameWorld.myPlayer, this, npc, (byte) 12);
        }
    }

    public void doSubmitEndCheck(NPC npc) {
        if (isGuideBag()) {
            GameWorld.setGuide(7);
            if (npc != null) {
                GameWorld.guideNPCID = npc.getId();
            } else {
                GameWorld.guideNPCID = -1;
            }
            if (GameWorld.isHaveGuide()) {
                return;
            }
        }
        short s = this.submitBattleID;
        if (s > 0) {
            GameWorld.toBattle(s);
            return;
        }
        short s2 = this.submitJumpMapID;
        if (s2 > 0) {
            GameWorld.doJumpMap(s2, this.submitJumpMapGx, this.submitJumpMapGy);
            return;
        }
        short s3 = this.submitNextMissionID;
        if (s3 > 0) {
            Mission missonById = npc.getMissonById(s3);
            if (missonById != null) {
                UIHandler.closeAllUI();
                NPC.handleChoiceMissionAction(missonById, npc);
                return;
            }
            return;
        }
        GameWorld.checkOneKeyMissionFinish(true);
    }

    public static boolean doMenuButton(UIHandler uIHandler, NPC npc, Item item, int i, Mission mission) {
        Player player;
        short s;
        UIObject uIObject = uIHandler.getUIObject();
        if (uIObject != null) {
            player = uIObject.getPlayer();
            if (mission == null) {
                mission = uIObject.getMission();
            }
        } else {
            player = null;
        }
        if (i == -1) {
            return true;
        }
        if (i == 11095) {
            NPC.doMissionInfoView(player, mission, npc, (byte) 6, uIHandler.getParent());
            return true;
        }
        if (i == 11094) {
            return doOffLineActivate(mission);
        }
        boolean zDoSubmitMissionMsg = false;
        int i2 = 0;
        if (i == 11027) {
            if (item != null) {
                item.doViewItem();
            }
            return false;
        }
        if (i == 1000) {
            mission.doAcceptEndCheck(npc);
            return true;
        }
        if (i == 11023) {
            zDoSubmitMissionMsg = mission.isRandomMission() ? RandomMission.doRandomMissionAccept(mission, false) : doAcceptMissionMsg(player, npc, mission);
        } else {
            if (i == 11024) {
                UIHandler parent = uIHandler.getParent();
                if (parent != null && parent.getType() == 46 && parent.getSubType() == 15 && mission.isCityOrCountry()) {
                    City cityDoViewCityInfo = City.doViewCityInfo(GameWorld.getPlayerID());
                    if (cityDoViewCityInfo != null) {
                        City.doEnterCity(cityDoViewCityInfo.getMasterId());
                    }
                    return true;
                }
                return doMissionAutoPathMsg(mission.id);
            }
            if (i == 11025) {
                if (mission.isRandomMission()) {
                    zDoSubmitMissionMsg = RandomMission.doRandomMissionGiveUp(mission);
                } else {
                    if (UIHandler.waitForTwiceSureUI(GameText.getText(29), Utilities.manageString(GameText.STR_MISSION_DEL_ASK, mission.name), 6) == 20) {
                        return false;
                    }
                    zDoSubmitMissionMsg = doDeleteMissionMsg(player, mission);
                }
            } else if (i == 11030) {
                zDoSubmitMissionMsg = RandomMission.doRandomMissionAccept(mission, true);
            } else if (i == 11026) {
                if (mission.isRandomMission()) {
                    zDoSubmitMissionMsg = RandomMission.doRandomMissionSumbit();
                } else {
                    if (mission.isHasSelectItem() && item == null) {
                        while (true) {
                            Item[] itemArr = mission.selectItems;
                            if (i2 >= itemArr.length) {
                                break;
                            }
                            Item item2 = itemArr[i2];
                            if (item2 != null) {
                                item = item2;
                                break;
                            }
                            i2++;
                        }
                    }
                    zDoSubmitMissionMsg = doSubmitMissionMsg(player, npc, mission, item);
                    if (zDoSubmitMissionMsg && ((s = mission.id) == 2510 || s == 2211)) {
                        SpriteGuide.doMission();
                    }
                }
            }
        }
        if (zDoSubmitMissionMsg) {
            UIHandler parent2 = uIHandler.getParent();
            if (parent2 != null) {
                parent2.notifyLayerAction(110);
            }
            if (i == 11030) {
                UIAction.doPlayerMissionListEvent(parent2, 9, null);
            }
        }
        return zDoSubmitMissionMsg;
    }

    public String getOffsetLineDesc() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.desc);
        stringBuffer.append("\n\n");
        stringBuffer.append(Utilities.manageString(GameText.STR_MISSION_OFFSET_LINE_DESC, PowerString.makeColorString(Utilities.getTimeStrByMin(this.honor, false), 65280)));
        return stringBuffer.toString();
    }

    public static void doOffLineList(NPC npc) {
        Message receiveMsg;
        String name;
        String str;
        if (MsgHandler.waitForRequest(MsgHandler.createTaskOffLineListMsg()) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            byte b = receiveMsg.getByte();
            if (b <= 0) {
                UIHandler.alertMessage(GameText.STR_MISSION_OFFSET_LINE_NULL);
                return;
            }
            Vector vector = new Vector();
            for (int i = 0; i < b; i++) {
                Mission mission = new Mission(receiveMsg.getShort());
                mission.name = receiveMsg.getString();
                mission.desc = receiveMsg.getString();
                mission.honor = receiveMsg.getShort();
                vector.addElement(mission);
            }
            Vector vector2 = new Vector();
            for (int i2 = 0; i2 < vector.size(); i2++) {
                vector2.addElement(new Object[]{((Mission) vector.elementAt(i2)).name});
            }
            if (npc == null) {
                name = "";
                str = "";
            } else {
                name = npc.getName();
                str = npc.talkDetail;
            }
            UIObject uIObject = new UIObject(null);
            uIObject.setNpc(npc);
            UIHandler.createMissionUI(name, str, vector2, vector, null, (byte) 2, uIObject);
        }
    }

    public static boolean doOffLineActivate(Mission mission) {
        if (mission == null || UIHandler.waitForTwiceSureUI(GameText.STR_MISSION_OFFSET_LINE, GameText.STR_MISSION_OFFSET_LINE_ASK, 3) == 20 || !MsgHandler.waitForRequest(MsgHandler.createTaskOffLineActivateMsg(mission.id))) {
            return false;
        }
        if (MsgHandler.httpConn == null) {
            return true;
        }
        UIAction.doPlayerListUIMsg();
        return true;
    }

    public static boolean doTouristSubmitMission() {
        Message receiveMsg;
        if (MsgHandler.waitForRequest(new Message(UIHandler.EVENT_ALL_ITEM_BIND)) && (receiveMsg = MsgHandler.getReceiveMsg()) != null && receiveMsg.getBoolean()) {
            if (UIHandler.waitForTwiceSureUI(GameText.getText(15), receiveMsg.getString(), 3) == 10) {
                GameWorld.doModifyTourist(true, false);
                return true;
            }
        }
        return false;
    }
}
