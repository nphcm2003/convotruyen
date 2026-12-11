package com.hz.core;

import com.hz.actor.ListPlayer;
import com.hz.actor.Model;
import com.hz.actor.MyPet;
import com.hz.actor.NPC;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.gui.GWidget;
import com.hz.gui.GWindow;
import com.hz.main.GameForm;
import com.hz.main.GameText;
import com.hz.main.GameText2;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.SafeLock;
import com.hz.net.Message;
import com.hz.string.PowerString;
import com.hz.ui.UIAction;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.lang.reflect.Array;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class Country {
    public static final int BUILDING_ATTR_SIZE = 13;
    public static final int BUILDING_ID = 0;
    public static final int BUILDING_LEVEL = 1;
    public static final int BUILDING_REQ_IRON = 6;
    public static final int BUILDING_REQ_LAND = 7;
    public static final int BUILDING_REQ_MONEY1 = 2;
    public static final int BUILDING_REQ_MONEY3 = 3;
    public static final int BUILDING_REQ_PROSPERITY = 9;
    public static final int BUILDING_REQ_SCALE = 8;
    public static final int BUILDING_REQ_STONE = 5;
    public static final int BUILDING_REQ_WOOD = 4;
    public static final byte COUNTRY_MISSION_LEVEL_ALL = 0;
    public static final byte COUNTRY_MISSION_LEVEL_HIGH = 3;
    public static final byte COUNTRY_MISSION_LEVEL_LOW = 1;
    public static final byte COUNTRY_MISSION_LEVEL_MID = 2;
    public static final byte INFO_BUILDING = 1;
    public static final byte INFO_COMMAND = 2;
    public static final byte INFO_ENTER = 5;
    public static final byte INFO_MISSION = 3;
    public static final byte INFO_NORMAL = 0;
    public static final byte INFO_REFRESH = 4;
    public static final int IS_OPERATE_MISSION = 2048;
    public static final int LOAD_BUILDING = 1;
    public static final int LOAD_COUNTRY_LIST = 16;
    public static final int LOAD_DONATE_LIST = 4096;
    public static final int LOAD_FIRST_ASSIGN = 1024;
    public static final int LOAD_MAIN_MENU = 8192;
    public static final int LOAD_MEMBER_LIST = 2;
    public static final int LOAD_MISSION = 8;
    public static final int LOAD_POWER = 4;
    public static final int MAX_TAX_RATE = 100;
    public static final int SET_STORAGE_SYSTEM = 32;
    public static final byte SOLDIER_TYPE_APPLY = 2;
    public static final byte SOLDIER_TYPE_HPLT_APPLY = 3;
    public static final byte SOLDIER_TYPE_WAR_MENBER = 1;
    public static final byte STATUS_INACTIVE = 2;
    public static final byte STATUS_INVALID = 3;
    public static final byte STATUS_NORMAL = 1;
    public static final byte UNION_STATUS_APPLY = 4;
    public static final byte UNION_STATUS_NORMAL = 0;
    public static final byte UNION_STATUS_PROTECT = 1;
    public static final byte UNION_STATUS_TEST = 3;
    public static final byte UNION_STATUS_WAR = 2;
    public static final byte WAR_DECLARE_ASK_AGREE = 1;
    public static final byte WAR_DECLARE_ASK_REFUSE = 2;
    public static final int WAR_IS_APPLY_UNION = 4194304;
    public static final int WAR_IS_UNION_OWNER = 8388608;
    public static final int WAR_LOAD_BUILD_LIST = 1048576;
    public static final int WAR_LOAD_SOLDIER_LIST = 2097152;
    public static final byte WAR_TYEP_BUILD = 2;
    public static final byte WAR_TYEP_MONEY = 1;
    public static final byte WAR_TYEP_XXX = 0;
    public WarBuild[] buildList;
    public int campLevel;
    public byte coolKingChange;
    public int costmoney;
    public String countryFightTime;
    public int countryID1;
    public int countryID2;
    public String countryName1;
    public String countryName2;
    public long createTime;
    public String createwarinfo;
    public String fightCountry;
    public int fightID;
    public int fightMoney1;
    public int fightMoney3;
    public long fightTime;
    public byte fightType;
    public int helpMax;
    public int helpNum;
    public int id;
    private int intValue1;
    public boolean isAttack;
    public int militaryStrength;
    public Vector myUnionList;
    public Vector myWarList;
    public int numStore;
    public byte searchBuildingLevel;
    public Player sellPlayer;
    public Vector soldierList;
    public int soldierMax;
    public int soldierNum;
    public Vector storeItemList;
    public Vector topCountryList;
    public Vector topCountryPlayerList;
    public Vector topWarPlayerList;
    public Vector unionList;
    public short warCount;
    public String warInfo;
    public Vector warList;
    public byte warWinRate;
    public Vector warnInfoList;
    public static int[] ACTIVATE_MONEY = {11, 200};
    public static String SEARCH_COUNTRY_NAME = "";
    public byte searchBuildingID = 0;
    public byte searchMemberStatus = 0;
    public byte searchRankID = 0;
    public Object[][] commandCoolList = null;
    public Vector buildingList = new Vector();
    public short myBookNum = 0;
    public String name = null;
    public int kingId = -1;
    public String kingName = "";
    public byte createRace = 0;
    byte status = 2;
    public byte scale = 0;
    public int prosperity = 0;
    public int prosperityMax = 0;
    public int armyStrength = 0;
    public int populaceNum = 500;
    public int populaceMax = 0;
    public int maxPeopleNum = 0;
    public int allPeopleNum = 1;
    public int applyPeopleNum = 0;
    public int freeLand = 0;
    public short freeBuild = 0;
    public short bookNum = 0;
    public long lastKingLogin = System.currentTimeMillis();
    public boolean isOpenRecruit = false;
    public boolean onlineNotify = false;
    public int money1 = 0;
    public int money2 = 0;
    public int money3 = 0;
    public int wood = 0;
    public int stone = 0;
    public int iron = 0;
    public int taxRate = 0;
    public int entryTaxMoney1 = 0;
    public int entryTaxMoney3 = 0;
    public boolean idefinecation = false;
    public String idefinecationInfo = "";
    public String affiche = "";
    public Vector memberList = new Vector();
    public Vector countryList = new Vector();
    public Vector missionCommonList = new Vector();
    public Vector missionAppointList = new Vector();
    public Hashtable assignModelList = new Hashtable();
    public Vector taskMainType = new Vector();
    public Vector missionPublicList = new Vector();
    public Vector idPublicList = new Vector();
    public long leagueid = 0;
    public String unionName = "";
    public int unionNum = 0;
    public int usePoint = 0;
    public int issuePoint = 0;
    public boolean isMyMission = true;
    Vector donateText = new Vector();
    Vector donateObj = new Vector();
    Vector resourseText = new Vector();
    Vector resourseObj = new Vector();
    public byte soldierType = 1;
    public byte soldierRank = -1;

    public static int getLandScale(int i) {
        return (i * 50) + 300;
    }

    public static int getPopScale(int i) {
        return (i * 50) + 300;
    }

    public static int getProScale(int i) {
        int i2 = 90 - (i * 10);
        if (i2 <= 10) {
            return 10;
        }
        return i2;
    }

    public static boolean isBuildingCanDelete(int i, int i2) {
        return (i == 1 || i == 2 || i2 <= 0) ? false : true;
    }

    public void setLoadStatus(boolean z, int i) {
        this.intValue1 = Tool.setBit(z, i, this.intValue1);
    }

    public boolean isLoad(int i) {
        return Tool.isBit(i, this.intValue1);
    }

    public void clearLoadAssign() {
        setLoadStatus(false, 1024);
        this.assignModelList = null;
    }

    public byte[] getComandList() {
        return new byte[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
    }

    public byte getCommandType(int i) {
        byte[] comandList = getComandList();
        if (Tool.isArrayIndexOutOfBounds(i, comandList)) {
            return (byte) 0;
        }
        return comandList[i];
    }

    private static final String getBuildingTitle(int i, int i2) {
        String text = GameText.getText(140);
        if (i2 <= 0) {
            text = GameText.getText(142);
        }
        String buildingText = Define.getBuildingText(i);
        StringBuilder sb = new StringBuilder();
        sb.append(text);
        sb.append(Utilities.manageString(GameText.getText(177), (i2 + 1) + ""));
        sb.append(buildingText);
        return sb.toString();
    }

    public String getBuildingName(int i, int i2) {
        String buildingText = Define.getBuildingText(i);
        if (i2 <= 0) {
            return buildingText + PowerString.makeColorString(GameText.STR_COUNTRY_NOT_BUILD, 16711680);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(buildingText);
        sb.append("(");
        sb.append(Utilities.manageString(GameText.getText(177), i2 + ""));
        sb.append(")");
        return sb.toString();
    }

    public String getBuildingInfo(int i, boolean z) {
        StringBuffer stringBuffer = new StringBuffer();
        int[] buildingAttr = getBuildingAttr(i);
        if (buildingAttr != null) {
            int i2 = buildingAttr[0];
            int i3 = buildingAttr[1];
            int i4 = i3 + 1;
            if (z) {
                stringBuffer.append(Utilities.manageString(GameText.STR_COUNTRY_ASK, PowerString.makeColorString(getBuildingTitle(i2, i3), 65280)));
                stringBuffer.append("\n");
            } else {
                stringBuffer.append(getBuildingName(i2, i3) + "\n");
            }
            if (i3 <= 0) {
                stringBuffer.append(PowerString.makeColorString(GameText.STR_COUNTRY_BUILD_NEED, 16776960) + "\n");
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(PowerString.makeColorString(Utilities.manageString(GameText.STR_COUNTRY_BUILD_LEVEL_NEED, i4 + ""), 16776960));
                sb.append("\n");
                stringBuffer.append(sb.toString());
            }
            stringBuffer.append(getCompareBuildingReqText("Vàng quốc khố: ", buildingAttr[2], this.money1, false));
            stringBuffer.append(getCompareBuildingReqText("Đồng quốc khố: ", buildingAttr[3], this.money3, false));
            stringBuffer.append(getCompareBuildingReqText("Gỗ: ", buildingAttr[4], this.wood, false));
            stringBuffer.append(getCompareBuildingReqText("Đá: ", buildingAttr[5], this.stone, false));
            stringBuffer.append(getCompareBuildingReqText("Sắt: ", buildingAttr[6], this.iron, false));
            stringBuffer.append(getCompareBuildingReqText("Đất trống: ", buildingAttr[7], this.freeLand, false));
            int i5 = buildingAttr[8];
            if (i5 > 0) {
                stringBuffer.append(getCompareBuildingReqText("Cấp quốc gia: ", i5 + 1, this.scale + 1, true));
            }
            stringBuffer.append(getCompareBuildingReqText("Phồn vinh quốc gia: ", buildingAttr[9], this.prosperity, false));
        }
        return stringBuffer.toString();
    }

    private static final String getCompareBuildingReqText(String str, int i, int i2, boolean z) {
        if (i == 0) {
            return "";
        }
        String strManageString = Utilities.manageString("(Hiện có %U)", i2 + "");
        if (z) {
            strManageString = Utilities.manageString(GameText.STR_COUNTRY_NOW_LEVEL, i2 + "");
        }
        if (i2 < i) {
            strManageString = PowerString.makeColorString(strManageString, 16711680);
        }
        return str + i + " " + strManageString + "\n";
    }

    public int getBuildingListNum() {
        return this.buildingList.size();
    }

    public int getHaveBuildNum() {
        int i = 0;
        for (int i2 = 0; i2 < this.buildingList.size(); i2++) {
            if (getBuildingAttrByIndex(i2, 1) > 0) {
                i++;
            }
        }
        return i;
    }

    public int getBuildingAttrByIndex(int i, int i2) {
        int[] buildingAttr = getBuildingAttr(i);
        if (Tool.isArrayIndexOutOfBounds(i2, buildingAttr)) {
            return 0;
        }
        return buildingAttr[i2];
    }

    private final int[] getBuildingAttr(int i) {
        if (i < 0 || i >= this.buildingList.size()) {
            return null;
        }
        return (int[]) this.buildingList.elementAt(i);
    }

    private int getBuildAttr(int i, int i2) {
        if (this.buildingList == null) {
            return 0;
        }
        for (int i3 = 0; i3 < this.buildingList.size(); i3++) {
            int[] buildingAttr = getBuildingAttr(i3);
            if (buildingAttr != null && buildingAttr[0] == i) {
                return buildingAttr[i2];
            }
        }
        return 0;
    }

    public boolean isTemp() {
        return this.id < 0;
    }

    public byte getStatus() {
        return this.status;
    }

    public void saveIdPublicList() {
        this.idPublicList = getIdPublicList();
    }

    public Vector getIdPublicList() {
        Vector vector = new Vector();
        for (int i = 0; i < this.missionPublicList.size(); i++) {
            ObjectData objectData = (ObjectData) this.missionPublicList.elementAt(i);
            if (objectData != null && objectData.isStatus(1)) {
                vector.addElement(new Integer(objectData.getCountryMission().getId()));
            }
        }
        return vector;
    }

    public boolean isSameIdPublicList() {
        Vector idPublicList = getIdPublicList();
        if (idPublicList != null && this.idPublicList != null) {
            if (idPublicList.size() != this.idPublicList.size()) {
                return false;
            }
            for (int i = 0; i < this.idPublicList.size(); i++) {
                if (this.idPublicList.elementAt(i) != null) {
                    int iIntValue = ((Integer) this.idPublicList.elementAt(i)).intValue();
                    for (int i2 = 0; i2 < idPublicList.size(); i2++) {
                        if (idPublicList.elementAt(i2) != null) {
                            if (((Integer) idPublicList.elementAt(i2)).intValue() == iIntValue) {
                                break;
                            }
                            if (i2 == idPublicList.size() - 1) {
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    public Country(int i) {
        this.id = i;
    }

    public static void fromBytes(Country country, Message message) {
        byte b = message.getByte();
        if (b == 0) {
            country.myBookNum = message.getShort();
            country.id = message.getInt();
            country.name = message.getString();
            country.createTime = message.getLong();
            country.status = message.getByte();
            country.taxRate = message.getInt();
            country.entryTaxMoney1 = message.getInt();
            country.entryTaxMoney3 = message.getInt();
            country.kingName = message.getString();
            country.affiche = message.getString();
            country.unionName = message.getString();
            country.warCount = message.getShort();
            country.warWinRate = message.getByte();
            country.applyPeopleNum = message.getInt();
            fromBytesReflash(country, message);
            country.coolKingChange = message.getByte();
            int i = message.getInt();
            if (i >= 0) {
                GameWorld.myPlayer.countryHonor = i;
                return;
            }
            return;
        }
        if (b == 4) {
            fromBytesReflash(country, message);
            return;
        }
        if (b == 1) {
            fromBytesBuildingList(country, message);
            return;
        }
        if (b == 5) {
            country.entryTaxMoney1 = message.getInt();
            country.entryTaxMoney3 = message.getInt();
            return;
        }
        if (b == 3) {
            byte b2 = message.getByte();
            country.missionCommonList = new Vector();
            for (int i2 = 0; i2 < b2; i2++) {
                country.missionCommonList.addElement(ObjectData.fromCountryValidListBytes(message));
            }
            byte b3 = message.getByte();
            country.missionAppointList = new Vector();
            for (int i3 = 0; i3 < b3; i3++) {
                country.missionAppointList.addElement(ObjectData.fromCountryValidListBytes(message));
            }
            return;
        }
        if (b == 2) {
            country.commandCoolList = (Object[][]) Array.newInstance((Class<?>) Object.class, country.getComandList().length, 2);
            byte b4 = message.getByte();
            for (int i4 = 0; i4 < b4; i4++) {
                int i5 = message.getByte() - 1;
                boolean z = message.getBoolean();
                int i6 = message.getInt();
                if (i5 >= 0) {
                    Object[][] objArr = country.commandCoolList;
                    if (i5 < objArr.length) {
                        objArr[i5][0] = new Boolean(z);
                        country.commandCoolList[i5][1] = new Integer(i6);
                    }
                }
            }
            country.onlineNotify = message.getBoolean();
        }
    }

    public static void fromBytesReflash(Country country, Message message) {
        country.scale = message.getByte();
        country.prosperity = message.getInt();
        country.armyStrength = message.getInt();
        country.populaceNum = message.getInt();
        country.maxPeopleNum = message.getInt();
        country.allPeopleNum = message.getInt();
        country.freeLand = message.getInt();
        country.leagueid = message.getLong();
        country.bookNum = message.getShort();
        country.isOpenRecruit = message.getBoolean();
        country.money1 = message.getInt();
        country.money2 = message.getInt();
        country.money3 = message.getInt();
        country.wood = message.getInt();
        country.stone = message.getInt();
        country.iron = message.getInt();
        country.freeBuild = message.getByte();
        country.issuePoint = message.getByte();
        country.prosperityMax = message.getInt();
        country.populaceMax = message.getInt();
    }

    public static void fromBytesBuildingList(Country country, Message message) {
        byte b = message.getByte();
        country.buildingList.removeAllElements();
        for (int i = 0; i < b; i++) {
            int[] iArr = new int[13];
            iArr[0] = message.getByte();
            iArr[1] = message.getByte();
            country.buildingList.addElement(iArr);
            fromBytesBuildingAttr(country, iArr[0], iArr[1], message);
        }
    }

    public static void fromBytesBuildingAttr(Country country, int i, int i2, Message message) {
        if (country == null) {
            return;
        }
        for (int i3 = 0; i3 < country.buildingList.size(); i3++) {
            int[] iArr = (int[]) country.buildingList.elementAt(i3);
            if (iArr != null && iArr[0] == i) {
                iArr[2] = message.getInt();
                iArr[3] = message.getInt();
                iArr[4] = message.getInt();
                iArr[5] = message.getInt();
                iArr[6] = message.getInt();
                iArr[7] = message.getInt();
                iArr[8] = message.getByte();
                iArr[9] = message.getInt();
                iArr[1] = i2;
                return;
            }
        }
    }

    public static Vector fromBytesMemberList(Message message, boolean z) {
        Vector vector = new Vector();
        short s = message.getShort();
        for (int i = 0; i < s; i++) {
            ListPlayer listPlayer = new ListPlayer();
            if (!z) {
                listPlayer.setVipLevel2(message.getByte());
                listPlayer.setVipLevel3(message.getByte());
                listPlayer.setVip2LevelOverdue(message.getByte());
                listPlayer.setMaxVIP(message.getByte());
                listPlayer.setId(message.getInt());
                listPlayer.setName(message.getString());
                listPlayer.setLevel(message.getByte());
                listPlayer.setJob(message.getByte());
                listPlayer.setSex(message.getByte());
                listPlayer.setCountryRank(message.getByte());
                listPlayer.countryHonor = message.getInt();
                listPlayer.countryBookNum = message.getShort();
                if (message.getBoolean()) {
                    listPlayer.setStatusBit(1);
                } else {
                    listPlayer.times = message.getInt();
                }
                message.getByte();
                byte b = message.getByte();
                if (!GameWorld.isQQVip) {
                    listPlayer.setVipLevel(b);
                } else if (b > 50) {
                    listPlayer.setVipLevel((byte) (b + 1));
                } else {
                    listPlayer.setVipLevel((byte) (b + 10));
                }
                byte b2 = message.getByte();
                if (b2 == 1) {
                    listPlayer.setStatusBit(262144);
                } else if (b2 == 2) {
                    listPlayer.setStatusBit(65536);
                }
            } else {
                listPlayer.setVipLevel2(message.getByte());
                listPlayer.setVipLevel3(message.getByte());
                listPlayer.setVip2LevelOverdue(message.getByte());
                listPlayer.setMaxVIP(message.getByte());
                listPlayer.setId(message.getInt());
                listPlayer.setName(message.getString());
                listPlayer.setLevel(message.getByte());
                listPlayer.setJob(message.getByte());
                listPlayer.setSex(message.getByte());
                listPlayer.times = message.getInt();
                message.getByte();
                byte b3 = message.getByte();
                if (!GameWorld.isQQVip) {
                    listPlayer.setVipLevel(b3);
                } else if (b3 > 50) {
                    listPlayer.setVipLevel((byte) (b3 + 1));
                } else {
                    listPlayer.setVipLevel((byte) (b3 + 10));
                }
                byte b4 = message.getByte();
                if (b4 == 1) {
                    listPlayer.setStatusBit(262144);
                } else if (b4 == 2) {
                    listPlayer.setStatusBit(65536);
                }
            }
            vector.addElement(listPlayer);
        }
        return vector;
    }

    public void updateBuildingUpgadeCost(int i) {
        int[] buildingAttr = getBuildingAttr(i);
        if (buildingAttr == null) {
            return;
        }
        this.money1 -= buildingAttr[2];
        this.money3 -= buildingAttr[3];
        this.wood -= buildingAttr[4];
        this.stone -= buildingAttr[5];
        this.iron -= buildingAttr[6];
        this.freeLand -= buildingAttr[7];
        this.prosperity -= buildingAttr[9];
    }

    public boolean doCountryApply() {
        if (!SafeLock.doSafeLockVerify()) {
            return false;
        }
        if (this.id == GameWorld.myPlayer.getCountryId()) {
            UIHandler.alertMessage(GameText.STR_COUNTRY_IS_MEMBER);
            return false;
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createCountryApply(this.id))) {
            return false;
        }
        UIHandler.alertMessage(GameText.STR_INFO_COUNTRY_APPLY);
        return true;
    }

    public boolean doCountryTaxRateModify() {
        if (!SafeLock.doSafeLockVerify()) {
            return false;
        }
        if (!isKing(GameWorld.myPlayer)) {
            UIHandler.alertMessage(GameText.STR_COUNTRY_RIGHTLESSDO);
            return false;
        }
        Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createCountryTaxRate(this.taxRate));
        if (messageWaitForGameForm == null) {
            return false;
        }
        short s = (short) Tool.parseInt(messageWaitForGameForm.getString(), this.taxRate);
        if (!MsgHandler.waitForRequest(MsgHandler.createCountryTaxRate(this.id, s))) {
            return false;
        }
        this.taxRate = s;
        return true;
    }

    public boolean doCountryEnterRateModify() {
        if (!SafeLock.doSafeLockVerify()) {
            return false;
        }
        if (!isKing(GameWorld.myPlayer)) {
            UIHandler.alertMessage(GameText.STR_COUNTRY_RIGHTLESSDO);
            return false;
        }
        Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createCountryEnterRateModify(this.entryTaxMoney1, this.entryTaxMoney3));
        if (messageWaitForGameForm == null) {
            return false;
        }
        int i = Tool.parseInt(messageWaitForGameForm.getString(), this.entryTaxMoney1);
        int i2 = Tool.parseInt(messageWaitForGameForm.getString(), this.entryTaxMoney3);
        if (!MsgHandler.waitForRequest(MsgHandler.createCountryEnterRate(this.id, i, i2))) {
            return false;
        }
        this.entryTaxMoney1 = i;
        this.entryTaxMoney3 = i2;
        return true;
    }

    public boolean doCountryChangeName(byte b) {
        if (!SafeLock.doSafeLockVerify()) {
            return false;
        }
        if (!isKing(GameWorld.myPlayer)) {
            UIHandler.alertMessage(GameText.STR_COUNTRY_RIGHTLESSDO);
            return false;
        }
        Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createCountryNameForm(Define.getCountryBookText(b), this.name));
        if (messageWaitForGameForm == null) {
            return false;
        }
        String string = messageWaitForGameForm.getString();
        if (!MsgHandler.waitForRequest(MsgHandler.createCountryChangeName(string))) {
            return false;
        }
        this.name = string;
        return true;
    }

    public boolean doCountryRecruit(boolean z) {
        if (!SafeLock.doSafeLockVerify()) {
            return false;
        }
        if (!isKing(GameWorld.myPlayer)) {
            UIHandler.alertMessage(GameText.STR_COUNTRY_RIGHTLESSDO);
            return false;
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createCountryRecruitMsg(this.id, z))) {
            return false;
        }
        this.isOpenRecruit = z;
        return true;
    }

    public boolean doCountrySetOnlineNotify(boolean z) {
        if (!SafeLock.doSafeLockVerify() || !MsgHandler.waitForRequest(MsgHandler.createCountrySetOnlineNotify(this.id, z))) {
            return false;
        }
        this.onlineNotify = z;
        return true;
    }

    public static boolean doCountryActive(int i, Country country) {
        Message receiveMsg;
        if (!SafeLock.doSafeLockVerify()) {
            return false;
        }
        if (UIHandler.waitForTwiceSureUI(GameText.STR_COUNTRY_ACTIVE, Utilities.manageString(GameText.STR_COUNTRY_ACTIVE_INFO, ACTIVATE_MONEY[1] + Model.getMoneyText(ACTIVATE_MONEY[0])), 6) == 20) {
            return false;
        }
        int[] moneyArrayValue = GameWorld.getMoneyArrayValue(ACTIVATE_MONEY);
        if (!Model.checkEnoughMoney(moneyArrayValue[0], moneyArrayValue[1], moneyArrayValue[2]) || !MsgHandler.waitForRequest(MsgHandler.createCountryActiveMsg(i)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        if (country != null) {
            country.status = (byte) 1;
        }
        byte b = receiveMsg.getByte();
        int i2 = receiveMsg.getInt();
        Player player = GameWorld.myPlayer;
        if (player != null) {
            player.setMoneyByType(b, i2);
        }
        return true;
    }

    public static int doCreateCountry(String str) {
        Message receiveMsg;
        Player player;
        if (!SafeLock.doSafeLockVerify() || !MsgHandler.waitForRequest(MsgHandler.createCountryCreateMsg(str)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null || (player = GameWorld.myPlayer) == null) {
            return -1;
        }
        int i = receiveMsg.getInt();
        short s = receiveMsg.getShort();
        int i2 = receiveMsg.getInt();
        player.setCountryId(i);
        player.setCountryName(str);
        player.setCountryRank((byte) 1);
        player.setMoneyByType(s, i2);
        return i;
    }

    public boolean doCountryAfficheModify() {
        if (!SafeLock.doSafeLockVerify()) {
            return false;
        }
        if (!isChangeNotice(GameWorld.myPlayer)) {
            UIHandler.alertMessage(GameText.STR_COUNTRY_AFFICHE_RIGHTLESSDO);
            return false;
        }
        Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createInputForm(23, GameText.STR_COUNTRY_AFFICHE_MODIFY, GameText.STR_COUNTRY_AFFICHE_CON, this.affiche, 100, 0));
        if (messageWaitForGameForm == null) {
            return false;
        }
        String string = messageWaitForGameForm.getString();
        if (!MsgHandler.waitForRequest(MsgHandler.createCountryAfficheModifyMsg(string))) {
            return false;
        }
        this.affiche = string;
        return true;
    }

    public static Country doViewCountryStatus(int i) {
        Country country = new Country(i);
        if (!country.isTemp()) {
            getCountryInfo(country);
        }
        UIHandler.createCountryStatusUI(country, (byte) 0);
        return country;
    }

    public static Country doViewCountryInfo(int i) {
        Country country = new Country(i);
        if (!getCountryInfo(country)) {
            return null;
        }
        UIHandler.createCountryInfo(country, null, (byte) 0);
        return country;
    }

    public static Country doViewWarCountryInfo(int i) {
        Country country = new Country(i);
        if (!getCountryInfo(country)) {
            return null;
        }
        UIHandler.createCountryInfo(country, null, (byte) 1);
        return country;
    }

    public static boolean getCountryInfo(Country country) {
        return getCountryInfo(country, (byte) 0);
    }

    public static void getCountryBuildingInfo(Country country) {
        if (country.isLoad(1)) {
            return;
        }
        getCountryInfo(country, (byte) 1);
        country.setLoadStatus(true, 1);
    }

    public static void getCountryMainMenu(Country country, boolean z) {
        Message receiveMsg;
        if (MsgHandler.waitForRequest(MsgHandler.createCountryMainMenu()) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            byte b = receiveMsg.getByte();
            byte b2 = receiveMsg.getByte();
            country.usePoint = b;
            country.issuePoint = b2;
            byte b3 = receiveMsg.getByte();
            country.taskMainType = new Vector();
            for (int i = 0; i < b3; i++) {
                country.taskMainType.addElement(new int[]{receiveMsg.getByte(), receiveMsg.getByte()});
            }
        }
    }

    public static void getCountryMissionInfo(Country country) {
        Message receiveMsg;
        if (MsgHandler.waitForRequest(MsgHandler.createCountryGetAllMission()) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            byte b = receiveMsg.getByte();
            country.missionCommonList = new Vector();
            for (int i = 0; i < b; i++) {
                country.missionCommonList.addElement(ObjectData.fromCountryAllMissionBytes(receiveMsg));
            }
            byte b2 = receiveMsg.getByte();
            country.missionAppointList = new Vector();
            for (int i2 = 0; i2 < b2; i2++) {
                country.missionAppointList.addElement(ObjectData.fromCountryAllMissionBytes(receiveMsg));
            }
        }
    }

    public static boolean getCountryInfo(Country country, byte b) {
        Message receiveMsg;
        if (country == null || !MsgHandler.waitForRequest(MsgHandler.createBrowseCountryInfoMsg(country.id, b)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        fromBytes(country, receiveMsg);
        return true;
    }

    public static boolean getCountryValidMission(Country country) {
        Message receiveMsg;
        if (country == null || !MsgHandler.waitForRequest(MsgHandler.createCountryValidMission()) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        short s = receiveMsg.getShort();
        country.missionCommonList = new Vector();
        for (int i = 0; i < s; i++) {
            country.missionCommonList.addElement(ObjectData.fromCountryValidListBytes(receiveMsg));
        }
        short s2 = receiveMsg.getShort();
        country.missionAppointList = new Vector();
        for (int i2 = 0; i2 < s2; i2++) {
            country.missionAppointList.addElement(ObjectData.fromCountryValidListBytes(receiveMsg));
        }
        country.isMyMission = receiveMsg.getBoolean();
        return true;
    }

    public boolean doCountryBuildingUpgrade(int i) {
        Message receiveMsg;
        if (!SafeLock.doSafeLockVerify()) {
            return false;
        }
        if (!isCreateBuild(GameWorld.myPlayer)) {
            UIHandler.alertMessage(GameText.STR_COUNTRY_BUILD_RIGHTLESSDO);
            return false;
        }
        int buildingAttrByIndex = getBuildingAttrByIndex(i, 0);
        int buildingAttrByIndex2 = getBuildingAttrByIndex(i, 1);
        if (UIHandler.waitForTwiceSureUI(getBuildingTitle(buildingAttrByIndex, buildingAttrByIndex2), getBuildingInfo(i, true), 6) == 20 || !MsgHandler.waitForRequest(MsgHandler.createCountryBuildingUpgradeMsg(buildingAttrByIndex)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        updateBuildingUpgadeCost(i);
        this.freeBuild = receiveMsg.getShort();
        fromBytesBuildingAttr(this, buildingAttrByIndex, buildingAttrByIndex2 + 1, receiveMsg);
        this.issuePoint = receiveMsg.getByte();
        NPC npcByID = GameWorld.getNpcByID(buildingAttrByIndex);
        if (npcByID != null) {
            npcByID.setTabStatus(false, 4096);
        }
        return true;
    }

    public boolean doCountryBuildingRemove(int i) {
        Message receiveMsg;
        if (!SafeLock.doSafeLockVerify()) {
            return false;
        }
        if (!isRemoveBuild(GameWorld.myPlayer)) {
            UIHandler.alertMessage(GameText.STR_COUNTRY_DEL_BUILD_RLESSDO);
            return false;
        }
        int buildingAttrByIndex = getBuildingAttrByIndex(i, 0);
        int buildingAttrByIndex2 = getBuildingAttrByIndex(i, 1);
        if (!isBuildingCanDelete(buildingAttrByIndex, buildingAttrByIndex2)) {
            UIHandler.alertMessage(GameText.STR_COUNTRY_CANNOT_DEL_BUILD);
            return false;
        }
        if (UIHandler.waitForTwiceSureUI(GameText.STR_COUNTRY_DEL_BUILD, Utilities.manageString(GameText.STR_COUNTRY_DEL_BUILD_ASK, PowerString.makeColorString(getBuildingName(buildingAttrByIndex, buildingAttrByIndex2), 16711680)), 6) == 20 || !MsgHandler.waitForRequest(MsgHandler.createCountryBuildingRemoveMsg(buildingAttrByIndex)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        this.freeLand = receiveMsg.getInt();
        this.freeBuild = receiveMsg.getShort();
        fromBytesBuildingAttr(this, buildingAttrByIndex, 0, receiveMsg);
        NPC npcByID = GameWorld.getNpcByID(buildingAttrByIndex);
        if (npcByID != null) {
            npcByID.setTabStatus(false, 4096);
        }
        return true;
    }

    public boolean doCountryResourceChange(int i, int i2, int i3) {
        Message receiveMsg;
        if (!MsgHandler.waitForRequest(MsgHandler.createCountryChangeResource(i, i2, i3)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        if (!receiveMsg.getBoolean()) {
            return true;
        }
        fromBytesReflash(this, receiveMsg);
        return true;
    }

    public boolean doCountryBookUse(byte b) {
        String str;
        String strManageString;
        Message receiveMsg;
        if (!SafeLock.doSafeLockVerify()) {
            return false;
        }
        if (!isKing(GameWorld.myPlayer)) {
            UIHandler.alertMessage(GameText.STR_COUNTRY_RIGHTLESSDO);
            return false;
        }
        if (b == 2) {
            strManageString = Utilities.manageString(GameText.STR_COUNTRY_ADD_PROSPERITY_INFO, new String[]{(this.scale + 1) + "", this.prosperityMax + "", ((this.prosperityMax * getProScale(this.scale)) / 100) + ""});
            str = GameText.STR_COUNTRY_ADD_PROSPERITY;
        } else if (b == 4) {
            int buildAttr = getBuildAttr(3, 1);
            strManageString = Utilities.manageString(GameText.STR_COUNTRY_ADD_PEOPLE_INOF, new String[]{buildAttr + "", this.populaceMax + "", getPopScale(buildAttr - 1) + ""});
            str = GameText.STR_COUNTRY_ADD_PEOPLE;
        } else if (b == 5) {
            strManageString = Utilities.manageString(GameText.STR_COUNTRY_ADD_LAND_INFO, new String[]{(this.scale + 1) + "", getLandScale(this.scale) + ""});
            str = GameText.STR_COUNTRY_ADD_LAND;
        } else if (b == 6) {
            str = GameText.STR_COUNTRY_ADD_ARMY;
            strManageString = GameText.STR_COUNTRY_ADD_ARMY_ASK;
        } else if (b != 7) {
            str = GameText.STR_COUNTRY_BOOK_USE;
            strManageString = GameText.STR_COUNTRY_BOOK_USE_ASK;
        } else {
            str = GameText.STR_COUNTRY_ADD_ARMY_USELAND;
            strManageString = GameText.STR_COUNTRY_ARMY_USELAND_INFO;
        }
        if (UIHandler.waitForTwiceSureUI(str, strManageString, 3) == 20) {
            return false;
        }
        if ((b == 7 && !doSureCountryAddArmyUseLand()) || !MsgHandler.waitForRequest(MsgHandler.createCountryBookMsg(b)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        if (receiveMsg.getBoolean()) {
            fromBytesReflash(this, receiveMsg);
        } else {
            this.bookNum = (short) (this.bookNum - 1);
        }
        int i = b - 1;
        Object[] objArr = this.commandCoolList[i];
        if (objArr != null) {
            objArr[0] = new Boolean(true);
            Object[] objArr2 = this.commandCoolList[i];
            objArr2[1] = new Integer(((Integer) objArr2[1]).intValue() - 1);
        }
        UIHandler.alertMessage(GameText.STR_COUNTRY_USE_BOOK_SUCCESS);
        return true;
    }

    public static boolean doSureCountryAddArmyUseLand() {
        GameForm gameFormCreateInputForm = GameForm.createInputForm(62, GameText.getText(15), GameText.STR_PLAYER_CHANGE_JOB_TITLE, "", 6, 0);
        GameForm.appendString(gameFormCreateInputForm, GameText.STR_COUNTRY_ADDARMY_USELAND);
        Message messageWaitForGameForm = GameForm.waitForGameForm(gameFormCreateInputForm);
        return messageWaitForGameForm != null && messageWaitForGameForm.getString().trim().toLowerCase().equals("ok");
    }

    public static boolean doEnterCountry(Country country, UIHandler uIHandler) {
        Message receiveMsg;
        String str;
        String str2;
        if (country == null) {
            return false;
        }
        int iDoGetNeedPayMemberNum = doGetNeedPayMemberNum(country);
        if (iDoGetNeedPayMemberNum > 0 && (country.entryTaxMoney1 > 0 || country.entryTaxMoney3 > 0)) {
            if (!SafeLock.doSafeLockVerify()) {
                return false;
            }
            if (iDoGetNeedPayMemberNum == 1 && !GameWorld.myPlayer.isInTeam()) {
                str = GameText.STR_COUNTRY_ENTER_ONE_NEED_PAY;
            } else {
                str = GameText.STR_COUNTRY_ENTER_TEAM_NEED_PAY;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            String str3 = "";
            if (country.entryTaxMoney1 > 0) {
                str2 = GameText.STR_MONEY1 + (country.entryTaxMoney1 * iDoGetNeedPayMemberNum) + "\n";
            } else {
                str2 = "";
            }
            sb.append(PowerString.makeColorString(str2, 16776960));
            if (country.entryTaxMoney3 > 0) {
                str3 = GameText.STR_MONEY3 + (country.entryTaxMoney3 * iDoGetNeedPayMemberNum) + "\n";
            }
            sb.append(PowerString.makeColorString(str3, Utilities.COLOR_MONEY3));
            if (UIHandler.waitForTwiceSureUI(GameText.STR_COUNTRY_ENTER_PAY, Utilities.manageString(GameText.STR_COUNTRY_ENTER_ASK, sb.toString()), 3) == 20) {
                return false;
            }
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createJumpCountryMessage(country.id, 64, country.entryTaxMoney1, country.entryTaxMoney3), 90, 180) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        byte b = receiveMsg.getByte();
        if (b < 0) {
            UIHandler.errorMessage(receiveMsg.getString());
            return false;
        }
        if (b == 1) {
            country.entryTaxMoney1 = receiveMsg.getInt();
            country.entryTaxMoney3 = receiveMsg.getInt();
            UIHandler.alertMessage(Utilities.manageString(GameText.STR_COUNTRY_ENTER_TWICE_SURE, Model.getMoneyText(11) + country.entryTaxMoney1 + "," + Model.getMoneyText(13) + country.entryTaxMoney3));
            if (uIHandler != null) {
                uIHandler.notifyLayerAction(118);
            }
            return false;
        }
        Player player = GameWorld.myPlayer;
        player.money1 = receiveMsg.getInt();
        player.money3 = receiveMsg.getInt();
        MsgHandler.processDataBlockFlagMsg(receiveMsg);
        return true;
    }

    public static int doGetNeedPayMemberNum(Country country) {
        Player player;
        if (country == null || (player = GameWorld.myPlayer) == null) {
            return 0;
        }
        int i = !country.isMyCountry(player) ? 1 : 0;
        Vector members = player.getMembers();
        if (members != null && members.size() > 0) {
            for (int size = members.size() - 1; size >= 0; size--) {
                Model model = (Model) members.elementAt(size);
                if (model != null && model.getType() != 5 && !country.isMyCountry(model)) {
                    i++;
                }
            }
        }
        return i;
    }

    public static boolean doLeaveCountry(Country country) {
        Player player;
        if (!SafeLock.doSafeLockVerify() || (player = GameWorld.myPlayer) == null || UIHandler.waitForTwiceSureUI("Rời quốc gia", Utilities.manageString(GameText.STR_COUNTRY_LEAVE_ASK, country.name), 3) == 20 || !MsgHandler.waitForRequest(MsgHandler.createCountryLeaveMsg())) {
            return false;
        }
        player.clearCountry();
        UIHandler.closeAllUI();
        UIHandler.alertMessage(Utilities.manageString(GameText.STR_COUNTRY_LEAVE_SUCCESS, PowerString.makeColorString(country.name, 16776960)));
        return true;
    }

    public static Object[] doCountryMemberList(Country country, int i, int i2) {
        Message messageCreateCountryMemberAppleListMsg;
        Message receiveMsg;
        if (country == null) {
            return null;
        }
        byte b = country.searchMemberStatus;
        boolean z = b == 3;
        if (!z) {
            messageCreateCountryMemberAppleListMsg = MsgHandler.createCountryMemberListMsg(country.id, country.searchRankID, (short) i, i2, b);
        } else {
            messageCreateCountryMemberAppleListMsg = MsgHandler.createCountryMemberAppleListMsg((short) i, i2);
        }
        if (!MsgHandler.waitForRequest(messageCreateCountryMemberAppleListMsg) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        int i3 = receiveMsg.getInt();
        if (i3 < 0) {
            UIHandler.errorMessage(receiveMsg.getString());
            Vector vector = new Vector();
            country.memberList = vector;
            return new Object[]{vector, new Integer(0)};
        }
        Vector vectorFromBytesMemberList = fromBytesMemberList(receiveMsg, z);
        country.memberList = vectorFromBytesMemberList;
        if ((vectorFromBytesMemberList == null || vectorFromBytesMemberList.size() <= 0) && !z) {
            UIHandler.alertMessage(GameText.STR_COUNTRY_MEMBER_MISMATCH);
        }
        return new Object[]{country.memberList, new Integer(i3)};
    }

    public static boolean doCountryApplyDeal(UIHandler uIHandler, Country country, ListPlayer listPlayer, boolean z) {
        if (!SafeLock.doSafeLockVerify() || listPlayer == null || listPlayer.isTabStatus(64)) {
            return false;
        }
        if (!country.isDealApply(GameWorld.myPlayer)) {
            UIHandler.alertMessage(GameText.STR_COUNTRY_APPLY_DEAL_LESSDO);
            return false;
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createCountryApplyDealMsg(listPlayer.getId(), z)) || MsgHandler.getReceiveMsg() == null) {
            return false;
        }
        String text = GameText.getText(66);
        if (z) {
            text = GameText.STR_COUNTRY_APPLY_AGREE;
        }
        UIHandler.alertMessage(GameText.STR_COUNTRY_APPLY_DEAL, Utilities.manageString(GameText.STR_COUNTRY_APPLY_DEAL_INFO, new String[]{text, listPlayer.getName()}));
        listPlayer.setTabStatus(true, 64);
        uIHandler.notifyLayerAction(50);
        return true;
    }

    public static boolean doCountryApplyAllDeal(UIHandler uIHandler, Country country, boolean z) {
        if (!SafeLock.doSafeLockVerify()) {
            return false;
        }
        if (!country.isDealApply(GameWorld.myPlayer)) {
            UIHandler.alertMessage(GameText.STR_COUNTRY_APPLY_DEAL_LESSDO);
            return false;
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createCountryApplyDealMsg(-1, z))) {
            return false;
        }
        String text = GameText.getText(66);
        if (z) {
            text = GameText.STR_COUNTRY_APPLY_AGREE;
        }
        UIHandler.alertMessage(GameText.STR_COUNTRY_APPLY_DEAL_ALL, Utilities.manageString(GameText.STR_COUNTRY_APPLY_DEAL_ALL_INFO, text));
        uIHandler.getUIObject().getPageData();
        return true;
    }

    public static boolean doCountryDelMem(UIHandler uIHandler, Model model) {
        if (!SafeLock.doSafeLockVerify() || model == null || model.isTabStatus(64) || UIHandler.waitForTwiceSureUI(GameText.STR_COUNTRY_DEL_MENBER, Utilities.manageString(GameText.STR_COUNTRY_DEL_MENBER_ASK, model.getName()), 3) == 20 || !MsgHandler.waitForRequest(MsgHandler.createCountryDelMemMsg(model.getId())) || MsgHandler.getReceiveMsg() == null) {
            return false;
        }
        UIHandler.alertMessage(GameText.STR_COUNTRY_DEL_MENBER, Utilities.manageString(GameText.STR_COUNTRY_DEL_MENBER_SUCCESS, model.getName()));
        model.setTabStatus(true, 64);
        if (uIHandler != null) {
            uIHandler.notifyLayerAction(50);
            UIObject uIObject = uIHandler.getUIObject();
            if (uIObject != null) {
                uIObject.setTotalNum(uIObject.getTotalNum() - 1);
            }
        }
        return true;
    }

    public static Object[] doCountryList(Country country, int i, int i2) {
        Message receiveMsg;
        if (country == null || !MsgHandler.waitForRequest(MsgHandler.createCountryListMsg(country.searchBuildingID, (short) i, i2, SEARCH_COUNTRY_NAME)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        receiveMsg.reset();
        int i3 = receiveMsg.getInt();
        short s = receiveMsg.getShort();
        Vector vector = new Vector();
        for (int i4 = 0; i4 < s; i4++) {
            Country country2 = new Country(-1);
            country2.id = receiveMsg.getInt();
            country2.name = receiveMsg.getString();
            country2.entryTaxMoney1 = receiveMsg.getInt();
            country2.entryTaxMoney3 = receiveMsg.getInt();
            if (country.searchBuildingID <= 0) {
                country2.scale = receiveMsg.getByte();
            } else {
                country2.searchBuildingLevel = receiveMsg.getByte();
            }
            country2.idefinecation = receiveMsg.getBoolean();
            vector.addElement(country2);
        }
        country.idefinecationInfo = receiveMsg.getString();
        country.countryList = vector;
        return new Object[]{vector, new Integer(i3)};
    }

    public byte getStatusLevel(int i) {
        if (i <= 0) {
            return (byte) (this.scale + 1);
        }
        return this.searchBuildingLevel;
    }

    public boolean isValidStoragePos(int i) {
        int i2 = this.numStore;
        if (i2 == -1) {
            return true;
        }
        return i >= 0 && i <= i2 - 1;
    }

    public Item getStoreItem(int i) {
        if (Tool.isArrayIndexOutOfBounds(i, this.storeItemList)) {
            return null;
        }
        return (Item) this.storeItemList.elementAt(i);
    }

    public boolean removeStoreItem(Item item) {
        Vector vector = this.storeItemList;
        if (vector == null) {
            return false;
        }
        vector.removeElement(item);
        return true;
    }

    public boolean isSystemStore() {
        return isLoad(32);
    }

    public boolean doCountryStorageList(boolean z) {
        Message receiveMsg;
        if (!MsgHandler.waitForRequest(MsgHandler.createCountryStorageList(z)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        setLoadStatus(z, 32);
        this.numStore = receiveMsg.getByte();
        this.storeItemList = new Vector();
        short s = receiveMsg.getShort();
        for (int i = 0; i < s; i++) {
            this.storeItemList.addElement(ShopItem.fromBytesCountryStoreItem(receiveMsg));
        }
        return true;
    }

    public static boolean doCountryStoragePut(Country country, Player player, Item item) {
        Message messageWaitForGameForm;
        Message receiveMsg;
        if (!SafeLock.doSafeLockVerify() || country == null || player == null || player.bag == null || item == null || (messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createCountryStorePut(item.quantity))) == null) {
            return false;
        }
        int i = messageWaitForGameForm.getInt();
        int i2 = messageWaitForGameForm.getInt();
        if (i > item.quantity) {
            UIHandler.alertMessage(GameText.STR_COUNTRY_STORAGE_SUPER_LIMIT);
            return false;
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createCountryStoragePut(item.slotPos, i, item.id, i2)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        long j = receiveMsg.getLong();
        String string = receiveMsg.getString();
        player.bag.removeBagItemByPos(item.slotPos, i);
        ShopItem shopItem = new ShopItem();
        item.setItemDataTo(shopItem);
        shopItem.status = item.status;
        shopItem.quantity = (short) i;
        shopItem.uid = j;
        shopItem.honor = i2;
        if (!Tool.isNullText(string)) {
            shopItem.name = string;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(shopItem.name);
        sb.append(Utilities.manageString(GameText.STR_COUNTRY_CONTRIBUTION, i2 + ""));
        shopItem.name = sb.toString();
        country.storeItemList.addElement(shopItem);
        return true;
    }

    public static boolean doCountryStoreGet(Country country, Item item) {
        Player player;
        if (!SafeLock.doSafeLockVerify() || country == null || item == null || !(item instanceof ShopItem) || (player = GameWorld.myPlayer) == null) {
            return false;
        }
        ShopItem shopItem = (ShopItem) item;
        int i = shopItem.honor;
        int i2 = player.countryHonor;
        if (UIHandler.waitForTwiceSureUI(GameText.STR_COUNTRY_STORAGE_GET, Utilities.manageString(GameText.STR_COUNTRY_STORAGE_GET_ASK, new String[]{i + "", i2 + ""}), 3) == 20) {
            return false;
        }
        if (i2 < i) {
            UIHandler.alertMessage(Utilities.manageString(GameText.STR_COUNTRY_STORAGE_GET_FAIL, i + ""));
            return false;
        }
        boolean zIsSystemStore = country.isSystemStore();
        if (!MsgHandler.waitForRequest(MsgHandler.createCountryStorageGet(zIsSystemStore, shopItem.uid)) || MsgHandler.getReceiveMsg() == null) {
            return false;
        }
        if (zIsSystemStore) {
            return true;
        }
        country.removeStoreItem(item);
        return true;
    }

    public static boolean doCountryStoreDel(Country country, Item item) {
        if (!SafeLock.doSafeLockVerify() || country == null || item == null || !(item instanceof ShopItem) || !MsgHandler.waitForRequest(MsgHandler.createCountryStorageDel(((ShopItem) item).uid))) {
            return false;
        }
        country.removeStoreItem(item);
        return true;
    }

    public static void doCountryAdjustJob(UIHandler uIHandler, Model model) {
        if (SafeLock.doSafeLockVerify() && model != null) {
            Vector vector = new Vector();
            Vector vector2 = new Vector();
            int countryRank = GameWorld.myPlayer.getCountryRank();
            while (true) {
                countryRank++;
                if (countryRank > 4) {
                    break;
                } else {
                    Tool.addChoiceMenu(vector2, Define.getRankString((byte) countryRank), vector, countryRank);
                }
            }
            if (vector2.isEmpty()) {
                UIHandler.alertMessage(GameText.STR_COUNTRY_ADJUST_JOB_EMPTY);
                return;
            }
            if (model.getCountryRank() != 5 && model.getCountryRank() != 10 && model.getCountryRank() != 11 && model.getCountryRank() != 7) {
                Tool.addChoiceMenu(vector2, GameText.STR_COUNTRY_RECALL, vector, 100);
            }
            Tool.addChoiceMenu(vector2, GameText.getText(4), vector, -1);
            UIObject.getUIObj(UIHandler.createChoiceMenu(Tool.getStringArrayByVector(vector2), vector, -1, UIAction.getUIActionInstance(), (short) 23, uIHandler)).setModel(model);
        }
    }

    public static void doCountryAdjustJob(UIHandler uIHandler, Model model, int i) {
        Message receiveMsg;
        if (model == null) {
            return;
        }
        String strManageString = Utilities.manageString(GameText.STR_COUNTRY_ADJUST_JOB_ASK, new String[]{model.getName(), Define.getRankString((byte) i)});
        if (i == 100) {
            strManageString = Utilities.manageString(GameText.STR_COUNTRY_RECALL_ASK, model.getName());
            i = -1;
        }
        if (UIHandler.waitForTwiceSureUI(GameText.getText(GameText.TI_ADJUST_JOB), strManageString, 3) == 20 || !MsgHandler.waitForRequest(MsgHandler.createCountryAdjustJobMessage(model.getId(), i)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return;
        }
        model.setCountryRank(receiveMsg.getByte());
        if (uIHandler != null) {
            uIHandler.notifyLayerAction(50);
        }
    }

    public static void doCountryBecomeKing(UIHandler uIHandler, Model model) {
        Message receiveMsg;
        if (SafeLock.doSafeLockVerify() && model != null && UIHandler.waitForTwiceSureUI(GameText.STR_COUNTRY_BECOME_KILL, Utilities.manageString(GameText.STR_COUNTRY_BECOME_KILL_ASK, model.getName()), 6) != 20 && doSureCountryBecomeKing() && MsgHandler.waitForRequest(MsgHandler.createCountryBecomeKingMessage(model.getId())) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            model.setCountryRank((byte) 1);
            Player player = GameWorld.myPlayer;
            byte b = receiveMsg.getByte();
            if (player != null) {
                player.setCountryRank(b);
            }
            byte b2 = receiveMsg.getByte();
            if (uIHandler != null) {
                UIObject uIObject = uIHandler.getUIObject();
                if (uIObject != null) {
                    Country country = uIObject.getCountry();
                    if (country != null) {
                        country.coolKingChange = b2;
                        country.kingName = model.getName();
                    }
                    uIObject.setPageLoad(false);
                }
                uIHandler.notifyLayerAction(50);
            }
        }
    }

    public static boolean doSureCountryBecomeKing() {
        GameForm gameFormCreateInputForm = GameForm.createInputForm(61, GameText.getText(15), GameText.STR_PLAYER_CHANGE_JOB_TITLE, "", 6, 0);
        GameForm.appendString(gameFormCreateInputForm, GameText.STR_COUNTRY_BECOME_KING);
        Message messageWaitForGameForm = GameForm.waitForGameForm(gameFormCreateInputForm);
        return messageWaitForGameForm != null && messageWaitForGameForm.getString().trim().toLowerCase().equals("ok");
    }

    public void doCountryMissionList(int i) {
        Message receiveMsg;
        this.missionPublicList = new Vector();
        if (MsgHandler.waitForRequest(MsgHandler.createCountryGetMission(i)) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            byte b = receiveMsg.getByte();
            for (int i2 = 0; i2 < b; i2++) {
                this.missionPublicList.addElement(ObjectData.fromCountryNotValidListBytes(receiveMsg));
            }
            this.usePoint = receiveMsg.getByte();
            this.issuePoint = receiveMsg.getByte();
            saveIdPublicList();
        }
    }

    public void doCountryMissionAppointList() {
        Message receiveMsg;
        if (MsgHandler.waitForRequest(MsgHandler.createCountryAssingMission()) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            Vector vector = new Vector();
            byte b = receiveMsg.getByte();
            for (int i = 0; i < b; i++) {
                vector.addElement(ObjectData.fromCountryAppointListBytes(receiveMsg));
            }
            this.missionPublicList = vector;
        }
    }

    public static boolean doCountryPublishMission(int i, Country country) {
        if (!country.isPublishMission(GameWorld.myPlayer)) {
            UIHandler.alertMessage(GameText.STR_COUNTRY_MISSION_RIGHTLESSDO);
            return false;
        }
        Vector idPublicList = country.getIdPublicList();
        country.setLoadStatus(true, 2048);
        if (!MsgHandler.waitForRequest(MsgHandler.createCountryPublishMission(i, idPublicList))) {
            return false;
        }
        country.saveIdPublicList();
        UIHandler.alertMessage(GameText.STR_COUNTRY_DO_MISSION_SUCCESS);
        return true;
    }

    public static Object[] doCountryAssignMemList(int i, int i2, int i3, Country country) {
        boolean z;
        Message receiveMsg;
        if (country == null) {
            return null;
        }
        if (country.isLoad(1024)) {
            z = false;
        } else {
            country.setLoadStatus(true, 1024);
            z = true;
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createCountryAssignMem(i, i2, i3, z)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        int i4 = receiveMsg.getInt();
        if (i4 < 0) {
            UIHandler.errorMessage(receiveMsg.getString());
            return null;
        }
        short s = receiveMsg.getShort();
        Vector vector = new Vector();
        for (int i5 = 0; i5 < s; i5++) {
            vector.addElement(ListPlayer.fromBytesToCountryAssingMem(receiveMsg));
        }
        if (receiveMsg.getBoolean()) {
            byte b = receiveMsg.getByte();
            country.assignModelList = new Hashtable();
            for (int i6 = 0; i6 < b; i6++) {
                ListPlayer listPlayerFromBytesToCountryAssingMem = ListPlayer.fromBytesToCountryAssingMem(receiveMsg);
                if (listPlayerFromBytesToCountryAssingMem != null) {
                    country.assignModelList.put(new Integer(listPlayerFromBytesToCountryAssingMem.getId()), listPlayerFromBytesToCountryAssingMem);
                }
            }
        }
        return new Object[]{vector, new Integer(i4)};
    }

    public boolean isAssignMem(Model model) {
        Hashtable hashtable;
        if (model == null || (hashtable = this.assignModelList) == null) {
            return false;
        }
        Enumeration enumerationKeys = hashtable.keys();
        while (enumerationKeys.hasMoreElements()) {
            Model model2 = (Model) this.assignModelList.get((Integer) enumerationKeys.nextElement());
            if (model2 != null && model2.getId() == model.getId()) {
                return true;
            }
        }
        return false;
    }

    public static boolean doCountryAssignMission(int i, Country country) {
        if (country == null) {
            return false;
        }
        if (!country.isAssignMission(GameWorld.myPlayer)) {
            UIHandler.alertMessage(GameText.STR_COUNTRY_ASSIGN_RIGHTLESSDO);
            return false;
        }
        if (country.assignModelList == null) {
            return false;
        }
        Vector vector = new Vector();
        Enumeration enumerationKeys = country.assignModelList.keys();
        while (enumerationKeys.hasMoreElements()) {
            Model model = (Model) country.assignModelList.get((Integer) enumerationKeys.nextElement());
            if (model != null) {
                vector.addElement(new Integer(model.getId()));
            }
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createCountryAssignMission(i, vector))) {
            return false;
        }
        UIHandler.alertMessage(GameText.STR_COUNTRY_ASSIGN_SUCCESS);
        return true;
    }

    public boolean isMyCountry(Model model) {
        return model != null && this.id == model.getCountryId();
    }

    public boolean isChangeNotice(Player player) {
        if (player == null) {
            return false;
        }
        byte countryRank = player.getCountryRank();
        return countryRank == 1 || countryRank == 2 || countryRank == 3;
    }

    public boolean isDealApply(Player player) {
        if (player == null) {
            return false;
        }
        byte countryRank = player.getCountryRank();
        return countryRank == 1 || countryRank == 2 || countryRank == 3 || countryRank == 4;
    }

    public boolean isRemoveBuild(Player player) {
        return player != null && player.getCountryId() == this.id && player.getCountryRank() == 1;
    }

    public boolean isCreateBuild(Player player) {
        if (player == null || player.getCountryId() != this.id) {
            return false;
        }
        byte countryRank = player.getCountryRank();
        return countryRank == 1 || countryRank == 2;
    }

    public boolean isPublishMission(Player player) {
        if (player == null || player.getCountryId() != this.id) {
            return false;
        }
        byte countryRank = player.getCountryRank();
        return countryRank == 1 || countryRank == 2;
    }

    public boolean isAssignMission(Player player) {
        if (player == null || player.getCountryId() != this.id) {
            return false;
        }
        byte countryRank = player.getCountryRank();
        return countryRank == 1 || countryRank == 2 || countryRank == 3 || countryRank == 4;
    }

    public boolean isKing(Model model) {
        return model != null && model.getCountryId() == this.id && model.getCountryRank() == 1;
    }

    public static int handleCountryMissionAction(Mission mission, Vector vector, UIHandler uIHandler) {
        Player player = GameWorld.myPlayer;
        if (player == null || mission == null) {
            return -1;
        }
        if (player.getMissionById(mission.getId()) != null) {
            if (mission.isComplete(player)) {
                NPC.doMissionInfoView(player, mission, new NPC(), (byte) 10, uIHandler);
                return 0;
            }
            NPC.doMissionInfoView(player, mission, new NPC(), (byte) 8, uIHandler);
            return 1;
        }
        if (mission.isCanAccept(player)) {
            NPC.doMissionInfoView(player, mission, new NPC(), mission.isDirectSubmit() ? (byte) 5 : (byte) 7, uIHandler);
            return 2;
        }
        UIHandler.alertMessage(Tool.isNullText(mission.dialogNotStartNotReady) ? GameText.STR_COUNTRY_INSUFFICIENT_COND : mission.dialogNotStartNotReady);
        return 3;
    }

    public static boolean doCountryPeopleDonateAction(Country country, int[] iArr) {
        PlayerBag playerBag;
        Message receiveMsg;
        Player player = GameWorld.myPlayer;
        if (player == null || (playerBag = player.bag) == null) {
            return false;
        }
        if (iArr == null || iArr.length != 2) {
            return false;
        }
        int i = iArr[0];
        int i2 = iArr[1];
        if (i == 1) {
            int i3 = player.get(13) - i2;
            if (i3 < 0) {
                UIHandler.alertMessage(Utilities.manageString(GameText.STR_COUNTRY_DONATE_LACK, PowerString.makeColorString((-i3) + GameText.STR_MONEY3, 16711680)));
                return false;
            }
        } else if (i == 2) {
            int i4 = player.get(11) - i2;
            if (i4 < 0) {
                UIHandler.alertMessage(Utilities.manageString(GameText.STR_COUNTRY_DONATE_LACK, PowerString.makeColorString((-i4) + GameText.STR_MONEY1, 16711680)));
                return false;
            }
        } else if (i == 3) {
            int itemNumByID = playerBag.getItemNumByID(1000) - i2;
            if (itemNumByID < 0) {
                UIHandler.alertMessage(Utilities.manageString(GameText.STR_COUNTRY_DONATE_LACK, PowerString.makeColorString((-itemNumByID) + GameText.STR_COUNTRY_WOOD, 16711680)));
                return false;
            }
        } else if (i == 4) {
            int itemNumByID2 = playerBag.getItemNumByID(1001) - i2;
            if (itemNumByID2 < 0) {
                UIHandler.alertMessage(Utilities.manageString(GameText.STR_COUNTRY_DONATE_LACK, PowerString.makeColorString((-itemNumByID2) + GameText.STR_COUNTRY_STONE, 16711680)));
                return false;
            }
        } else if (i == 5) {
            int itemNumByID3 = playerBag.getItemNumByID(1002) - i2;
            if (itemNumByID3 < 0) {
                UIHandler.alertMessage(Utilities.manageString(GameText.STR_COUNTRY_DONATE_LACK, PowerString.makeColorString((-itemNumByID3) + GameText.STR_COUNTRY_IRON, 16711680)));
                return false;
            }
        } else {
            UIHandler.alertMessage(GameText.STR_COUNTRY_DONATE_ERROR);
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createCountryPeopleDonate(i, i2)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        byte b = receiveMsg.getByte();
        for (int i5 = 0; i5 < b; i5++) {
            short s = receiveMsg.getShort();
            byte b2 = receiveMsg.getByte();
            receiveMsg.getInt();
            Item item = player.bag.getItem(s);
            if (item != null) {
                int i6 = item.id;
            }
            player.bag.removeBagItemByPos(s, b2);
        }
        int i7 = receiveMsg.getInt();
        player.countryHonor = i7;
        player.setMoneyByType(11, receiveMsg.getInt());
        player.setMoneyByType(13, receiveMsg.getInt());
        if (country != null) {
            if (i == 1) {
                int i8 = country.money3;
                if (i8 > 0 && i2 > 0 && i8 + i2 < 0) {
                    country.money3 = Integer.MAX_VALUE;
                } else {
                    int i9 = i8 + i2;
                    country.money3 = i9;
                    if (i9 < 0) {
                        country.money3 = 0;
                    }
                }
            } else if (i == 2) {
                country.money1 += i2;
            } else if (i == 3) {
                country.wood += i2;
            } else if (i == 4) {
                country.stone += i2;
            } else if (i == 5) {
                country.iron += i2;
            }
        }
        UIHandler.alertMessage(Utilities.manageString(GameText.STR_COUNTRY_DONATE_SUCCESS, i7 + ""));
        return true;
    }

    public static boolean doCountryResourseAction(Country country, int[] iArr) {
        Message receiveMsg;
        if (iArr == null || iArr.length != 5 || !MsgHandler.waitForRequest(MsgHandler.createCountryBookMsg((byte) 3, iArr[0])) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        if (receiveMsg.getBoolean()) {
            fromBytesReflash(country, receiveMsg);
        }
        UIHandler.alertMessage(GameText.STR_COUNTRY_RESOUTSE_SUCCESS);
        return true;
    }

    public void getLoadDonateData() {
        if (isLoad(4096)) {
            return;
        }
        setLoadStatus(true, 4096);
        this.donateText.addElement(Define.DONATE_MONEY3);
        this.donateText.addElement(Define.DONATE_MONEY1);
        this.donateText.addElement(Define.DONATE_WOOD);
        this.donateText.addElement(Define.DONATE_STONE);
        this.donateText.addElement(Define.DONATE_IRON);
        this.donateObj.addElement(Define.DONATE_MONEY3_VALUE);
        this.donateObj.addElement(Define.DONATE_MONEY1_VALUE);
        this.donateObj.addElement(Define.DONATE_WOOD_VALUE);
        this.donateObj.addElement(Define.DONATE_STONE_VALUE);
        this.donateObj.addElement(Define.DONATE_IRON_VALUE);
    }

    public void getLoadResourseData() {
        Message receiveMsg;
        if (MsgHandler.waitForRequest(MsgHandler.createCountryExchargeData()) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            for (int i = 0; i < 3; i++) {
                byte b = receiveMsg.getByte();
                String[][] strArr = (String[][]) Array.newInstance((Class<?>) String.class, b, 2);
                int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, b, 5);
                for (int i2 = 0; i2 < b; i2++) {
                    for (int i3 = 0; i3 < 5; i3++) {
                        iArr[i2][i3] = receiveMsg.getShort();
                    }
                    String[] strArr2 = strArr[i2];
                    int[] iArr2 = iArr[i2];
                    strArr2[0] = Define.getResourseText(iArr2[1], iArr2[2]);
                    String[] strArr3 = strArr[i2];
                    int[] iArr3 = iArr[i2];
                    strArr3[1] = Define.getResourseText(iArr3[3], iArr3[4]);
                }
                this.resourseText.addElement(strArr);
                this.resourseObj.addElement(iArr);
            }
        }
    }

    public String[][] getCountryDonateText(int i) {
        int i2 = i - 10301;
        if (Tool.isArrayIndexOutOfBounds(i2, this.donateText)) {
            return null;
        }
        return (String[][]) this.donateText.elementAt(i2);
    }

    public int[][] getCountryDonateObj(int i) {
        int i2 = i - 10301;
        if (Tool.isArrayIndexOutOfBounds(i2, this.donateObj)) {
            return null;
        }
        return (int[][]) this.donateObj.elementAt(i2);
    }

    public String[][] getCountryResourseText(int i) {
        int i2 = i - 10303;
        if (Tool.isArrayIndexOutOfBounds(i2, this.resourseText)) {
            return null;
        }
        return (String[][]) this.resourseText.elementAt(i2);
    }

    public int[][] getCountryResourseObj(int i) {
        int i2 = i - 10303;
        if (Tool.isArrayIndexOutOfBounds(i2, this.resourseObj)) {
            return null;
        }
        return (int[][]) this.resourseObj.elementAt(i2);
    }

    public static final String getWarTypeText(int i) {
        if (i == 0) {
            return GameText.STR_COUNTRY_WAR_TYEP_XXX;
        }
        if (i == 1) {
            return GameText.STR_COUNTRY_WAR_TYEP_MONEY;
        }
        if (i == 2) {
            return GameText.STR_COUNTRY_WAR_TYEP_BUILD;
        }
        return GameText.getText(70);
    }

    public static final String getUnionStatusText(int i) {
        if (i == 0) {
            return GameText.STR_COUNTRY_UNION_STATUS_NORMAL;
        }
        if (i == 1) {
            return GameText.STR_COUNTRY_UNION_STATUS_PROTECT;
        }
        if (i == 2) {
            return "Quốc chiến";
        }
        if (i == 3) {
            return GameText.STR_COUNTRY_UNION_STATUS_TEST;
        }
        return GameText.getText(70);
    }

    public static Object[] doUIGetWarTopList(UIHandler uIHandler, Country country, int i, int i2) {
        GWindow gWindowByEventType;
        GWidget gWidget;
        if (uIHandler == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_WARTOP_TAB_WINDOW)) == null || (gWidget = gWindowByEventType.focusWidget) == null) {
            return null;
        }
        switch (gWidget.getEventType()) {
            case UIHandler.EVENT_WARTOP_TAB_PLAYER /* 14002 */:
                return doGetWarTopPlayer(country, i, i2);
            case UIHandler.EVENT_WARTOP_TAB_COUNTRYPLAYER /* 14003 */:
                return doGetWarTopCountryPlayer(country, i, i2);
            case UIHandler.EVENT_WARTOP_TAB_COUNTRY /* 14004 */:
                return doGetWarTopCountry(country, i, i2);
            default:
                return null;
        }
    }

    public static Object[] doGetWarTopPlayer(Country country, int i, int i2) {
        Message receiveMsg;
        if (country == null || !MsgHandler.waitForRequest(MsgHandler.createWarTopPlayer(i, i2)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        country.topWarPlayerList = new Vector();
        int i3 = receiveMsg.getInt();
        if (i3 < 0) {
            UIHandler.errorMessage(receiveMsg.getString());
            return null;
        }
        byte b = receiveMsg.getByte();
        for (int i4 = 0; i4 < b; i4++) {
            ListPlayer listPlayer = new ListPlayer();
            listPlayer.setId(receiveMsg.getInt());
            listPlayer.setName(receiveMsg.getString());
            listPlayer.setLevel(receiveMsg.getByte());
            listPlayer.setJob(receiveMsg.getByte());
            short s = receiveMsg.getShort();
            listPlayer.killInfo = ((int) receiveMsg.getShort()) + " / " + ((int) s);
            country.topWarPlayerList.addElement(listPlayer);
        }
        return new Object[]{country.topWarPlayerList, new Integer(i3)};
    }

    public static Object[] doGetWarTopCountryPlayer(Country country, int i, int i2) {
        Message receiveMsg;
        if (country == null || !MsgHandler.waitForRequest(MsgHandler.createWarTopCountryPlayer(i, i2)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        country.topCountryPlayerList = new Vector();
        int i3 = receiveMsg.getInt();
        if (i3 < 0) {
            UIHandler.errorMessage(receiveMsg.getString());
            return null;
        }
        byte b = receiveMsg.getByte();
        for (int i4 = 0; i4 < b; i4++) {
            ListPlayer listPlayer = new ListPlayer();
            listPlayer.setId(receiveMsg.getInt());
            listPlayer.setName(receiveMsg.getString());
            listPlayer.setLevel(receiveMsg.getByte());
            listPlayer.setJob(receiveMsg.getByte());
            int i5 = receiveMsg.getInt();
            listPlayer.killInfo = receiveMsg.getInt() + " / " + i5;
            country.topCountryPlayerList.addElement(listPlayer);
        }
        return new Object[]{country.topCountryPlayerList, new Integer(i3)};
    }

    public static Object[] doGetWarTopCountry(Country country, int i, int i2) {
        Message receiveMsg;
        if (country == null || !MsgHandler.waitForRequest(MsgHandler.createWarTopCountry(i, i2)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        country.topCountryList = new Vector();
        int i3 = receiveMsg.getInt();
        if (i3 < 0) {
            UIHandler.errorMessage(receiveMsg.getString());
            return null;
        }
        byte b = receiveMsg.getByte();
        for (int i4 = 0; i4 < b; i4++) {
            Country country2 = new Country(receiveMsg.getInt());
            country2.name = receiveMsg.getString();
            country2.scale = receiveMsg.getByte();
            country2.warInfo = ((int) receiveMsg.getShort()) + " / " + ((int) receiveMsg.getShort());
            country.topCountryList.addElement(country2);
        }
        return new Object[]{country.topCountryList, new Integer(i3)};
    }

    public String getUnionInfo2() {
        Vector vector = this.myUnionList;
        return "【" + (vector != null ? vector.size() : 0) + "】" + this.name;
    }

    public String getUnionInfo1() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.name);
        sb.append("(");
        sb.append(Utilities.manageString(GameText.getText(177), getScale() + ""));
        sb.append(")");
        return sb.toString();
    }

    public String getUnionInfo3() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.name);
        sb.append("(");
        sb.append(Utilities.manageString(GameText.getText(177), getScale() + ""));
        sb.append(getUnionStatus());
        sb.append(")");
        return sb.toString();
    }

    public boolean isApplyUnion() {
        return isLoad(4194304);
    }

    public boolean isUnionOwner() {
        return isLoad(8388608);
    }

    public String getUnionStatus() {
        if (isApplyUnion()) {
            return GameText.STR_COUNTRY_UNION_APPLY_NOW;
        }
        if (isUnionOwner()) {
            return GameText.STR_COUNTRY_UNION_OWNER;
        }
        return GameText.STR_COUNTRY_UNION;
    }

    public Country getUnionOwer() {
        Vector vector = this.myUnionList;
        if (vector != null && !vector.isEmpty()) {
            for (int i = 0; i < this.myUnionList.size(); i++) {
                Country country = (Country) this.myUnionList.elementAt(i);
                if (country != null && country.isUnionOwner()) {
                    return country;
                }
            }
        }
        return null;
    }

    public static void doUnionApplyHelp(Country country) {
        int i;
        if (country != null && (i = country.id) > 0 && MsgHandler.waitForRequest(MsgHandler.createWarUnionApplyHelp(i))) {
            UIHandler.alertMessage(GameText.STR_COUNTRY_UNION_APPLY_SUCCESS);
        }
    }

    public static void doUnionChange(Country country, Country country2, UIHandler uIHandler) {
        Country unionOwer;
        if (SafeLock.doSafeLockVerify() && country2 != null && MsgHandler.waitForRequest(MsgHandler.createWarUnionChange(country2.id))) {
            if (country != null && (unionOwer = country.getUnionOwer()) != null) {
                unionOwer.setLoadStatus(false, 8388608);
            }
            country2.setLoadStatus(true, 8388608);
            if (uIHandler != null) {
                uIHandler.notifyLayerAction(134);
            }
            UIHandler.alertMessage(GameText.STR_COUNTRY_UNION_CHANGE_SUCCESS);
        }
    }

    public static void doUnionDelMember(Country country, Country country2, UIHandler uIHandler) {
        Vector vector;
        if (SafeLock.doSafeLockVerify() && country2 != null && UIHandler.waitForTwiceSureUI(GameText.getText(57), Utilities.manageString(GameText.STR_COUNTRY_UNION_DEL_MEN_ASK, country2.name), 3) != 20 && MsgHandler.waitForRequest(MsgHandler.createWarUnionDelMember(country2.id))) {
            if (country != null && (vector = country.myUnionList) != null) {
                vector.removeElement(country2);
            }
            if (uIHandler != null) {
                uIHandler.notifyLayerAction(134);
            }
            UIHandler.alertMessage(GameText.STR_COUNTRY_DEL_MEN_SUCCESS);
        }
    }

    public static void doDealApplyUnion(Country country, Country country2, boolean z, UIHandler uIHandler) {
        Vector vector;
        if (SafeLock.doSafeLockVerify() && country2 != null && MsgHandler.waitForRequest(MsgHandler.createWarUnionDealApply(country2.id, z))) {
            if (z) {
                country2.setLoadStatus(false, 4194304);
            } else if (country != null && (vector = country.myUnionList) != null) {
                vector.removeElement(country2);
            }
            if (uIHandler != null) {
                uIHandler.notifyLayerAction(134);
            }
            String text = GameText.getText(66);
            if (z) {
                text = GameText.STR_COUNTRY_APPLY_AGREE;
            }
            UIHandler.alertMessage(Utilities.manageString(GameText.STR_COUNTRY_DEAL_UNION_APPLY, text));
        }
    }

    public static void doAddUnion(Country country, Country country2) {
        if (!SafeLock.doSafeLockVerify() || country == null || country2 == null) {
            return;
        }
        country2.getScale();
        if (UIHandler.waitForTwiceSureUI(GameText.getText(57), Utilities.manageString(GameText.STR_COUNTRY_ADD_UNION_ASK, new String[]{"KNB100", "Bạc500000"}), 3) != 20 && MsgHandler.waitForRequest(MsgHandler.createWarUnionApply((int) country.leagueid))) {
            UIHandler.alertMessage(GameText.STR_COUNTRY_ADD_UNION_WAIT);
        }
    }

    public static void doQuitUnion(Country country, UIHandler uIHandler) {
        if (SafeLock.doSafeLockVerify() && country != null && UIHandler.waitForTwiceSureUI(GameText.getText(57), GameText.STR_COUNTRY_QUIT_UNION_ASK, 3) != 20 && MsgHandler.waitForRequest(MsgHandler.createWarUnionQuit())) {
            country.leagueid = -1L;
            country.unionName = "";
            if (uIHandler != null) {
                uIHandler.notifyLayerAction(134);
            }
            UIHandler.alertMessage(GameText.STR_COUNTRY_QUIT_UNION_SUCCESS);
        }
    }

    public static void doCreateUnion(Country country, UIHandler uIHandler) {
        Message messageWaitForGameForm;
        Message receiveMsg;
        if (!SafeLock.doSafeLockVerify() || country == null || (messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createUnionCreate())) == null) {
            return;
        }
        String string = messageWaitForGameForm.getString();
        if (Tool.isNullText(string) || !MsgHandler.waitForRequest(MsgHandler.createWarUnionCreate(string)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return;
        }
        country.leagueid = receiveMsg.getInt();
        country.unionName = string;
        country.myUnionList = new Vector();
        Player player = GameWorld.myPlayer;
        if (player != null) {
            Country country2 = new Country(player.getCountryId());
            country2.name = player.getCountryName();
            country2.scale = country.scale;
            country2.setLoadStatus(true, 8388608);
            country.myUnionList.addElement(country2);
        }
        if (uIHandler != null) {
            uIHandler.notifyLayerAction(134);
        }
        UIHandler.alertMessage(GameText.STR_COUNTRY_CREATE_UNION_SUCCESS);
    }

    public static void doGetMyUnion(Country country) {
        Message receiveMsg;
        if (country == null || !MsgHandler.waitForRequest(MsgHandler.createWarUnionMy()) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return;
        }
        byte b = receiveMsg.getByte();
        country.scale = b;
        if (b == -1) {
            UIHandler.errorMessage(receiveMsg.getString());
            return;
        }
        if (receiveMsg.getBoolean()) {
            country.leagueid = receiveMsg.getInt();
            country.unionName = receiveMsg.getString();
            country.myUnionList = new Vector();
            byte b2 = receiveMsg.getByte();
            for (int i = 0; i < b2; i++) {
                Country country2 = new Country(receiveMsg.getInt());
                country2.name = receiveMsg.getString();
                country2.scale = receiveMsg.getByte();
                if (i == 0) {
                    country2.setLoadStatus(true, 8388608);
                }
                byte b3 = receiveMsg.getByte();
                country2.status = b3;
                if (b3 == 2 || b3 == 3) {
                    country2.fightCountry = receiveMsg.getString();
                    country2.fightID = receiveMsg.getInt();
                    country2.countryFightTime = receiveMsg.getString();
                    country2.isAttack = receiveMsg.getBoolean();
                    country2.fightMoney1 = receiveMsg.getInt();
                    country2.fightMoney3 = receiveMsg.getInt();
                    country2.fightType = receiveMsg.getByte();
                }
                country.myUnionList.addElement(country2);
            }
            byte b4 = receiveMsg.getByte();
            for (int i2 = 0; i2 < b4; i2++) {
                Country country3 = new Country(receiveMsg.getInt());
                country3.name = receiveMsg.getString();
                country3.scale = receiveMsg.getByte();
                country3.status = (byte) 4;
                country3.setLoadStatus(true, 4194304);
                country.myUnionList.addElement(country3);
            }
        }
    }

    public static Object[] doUIGetUnionList(UIHandler uIHandler, Country country, int i, int i2) {
        GWindow gWindowByEventType;
        if (uIHandler == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_ARMYUNION_TAB_WINDOW)) == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        switch (gWindowByEventType.focusWidget.getEventType()) {
            case UIHandler.EVENT_ARMYUNION_TAB_COUNTRYWAR /* 14103 */:
                return doGetWarList(country, 1, i, i2);
            case UIHandler.EVENT_ARMYUNION_TAB_OTHERWAR /* 14104 */:
                return doGetWarList(country, 2, i, i2);
            case UIHandler.EVENT_ARMYUNION_TAB_UNIONLIST /* 14105 */:
                return doGetUnionList(country, i, i2);
            default:
                return null;
        }
    }

    public static Object[] doGetUnionList(Country country, int i, int i2) {
        Message receiveMsg;
        if (country == null || !MsgHandler.waitForRequest(MsgHandler.createWarUnionList(i, i2)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        int i3 = receiveMsg.getInt();
        if (i3 < 0) {
            UIHandler.errorMessage(receiveMsg.getString());
            return null;
        }
        country.scale = receiveMsg.getByte();
        byte b = receiveMsg.getByte();
        country.unionList = new Vector();
        for (int i4 = 0; i4 < b; i4++) {
            Country country2 = new Country(-1);
            country2.leagueid = receiveMsg.getInt();
            country2.name = receiveMsg.getString();
            country2.myUnionList = new Vector();
            byte b2 = receiveMsg.getByte();
            for (int i5 = 0; i5 < b2; i5++) {
                Country country3 = new Country(receiveMsg.getInt());
                country3.name = receiveMsg.getString();
                country3.scale = receiveMsg.getByte();
                country2.myUnionList.addElement(country3);
            }
            country.unionList.addElement(country2);
        }
        return new Object[]{country.unionList, new Integer(i3)};
    }

    public static Object[] doGetWarList(Country country, int i, int i2, int i3) {
        Message receiveMsg;
        if (country == null || !MsgHandler.waitForRequest(MsgHandler.createWarUnionWarList(i, i2, i3)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        int i4 = receiveMsg.getInt();
        if (i4 < 0) {
            UIHandler.errorMessage(receiveMsg.getString());
            return null;
        }
        byte b = receiveMsg.getByte();
        Vector vector = new Vector();
        for (int i5 = 0; i5 < b; i5++) {
            Country country2 = new Country(-1);
            country2.countryFightTime = receiveMsg.getString();
            country2.countryID1 = receiveMsg.getInt();
            country2.countryName1 = receiveMsg.getString();
            country2.countryID2 = receiveMsg.getInt();
            country2.countryName2 = receiveMsg.getString();
            country2.fightID = receiveMsg.getInt();
            country2.fightMoney1 = receiveMsg.getInt();
            country2.fightMoney3 = receiveMsg.getInt();
            country2.fightType = receiveMsg.getByte();
            if (receiveMsg.getBoolean()) {
                country2.status = (byte) 3;
            } else {
                country2.status = (byte) 2;
            }
            vector.addElement(country2);
        }
        if (i == 1) {
            country.myWarList = vector;
        } else if (i == 2) {
            country.warList = vector;
        }
        return new Object[]{vector, new Integer(i4)};
    }

    public Model getSoldier(int i) {
        Vector vector = this.soldierList;
        if (vector == null || vector.isEmpty() || Tool.isArrayIndexOutOfBounds(i, this.soldierList)) {
            return null;
        }
        return (Model) this.soldierList.elementAt(i);
    }

    public WarBuild getWarBuild(int i) {
        WarBuild[] warBuildArr = this.buildList;
        if (warBuildArr != null && i >= 0 && i < warBuildArr.length) {
            return warBuildArr[i];
        }
        return null;
    }

    public String getUnionName() {
        return Tool.isNullText(this.unionName) ? "Không" : this.unionName;
    }

    public String getFightCountry() {
        return Tool.isNullText(this.fightCountry) ? "Không" : this.fightCountry;
    }

    public String getFightTime() {
        long jCurrentTimeMillis = this.fightTime - System.currentTimeMillis();
        if (jCurrentTimeMillis <= 0) {
            return this.fightCountry != null ? GameText.STR_COUNTRY_FIGHT_NOW : "Không";
        }
        int i = (int) (jCurrentTimeMillis / 60000);
        if (jCurrentTimeMillis % 60000 > 0) {
            i++;
        }
        return Utilities.manageString(GameText.STR_COUNTRY_RESIDUE, Utilities.getTimeStrByMin(i, true));
    }

    public static Country doGetCampInfo() {
        Message receiveMsg;
        if (!MsgHandler.waitForRequest(MsgHandler.createCampInfo()) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        Country country = new Country(receiveMsg.getInt());
        country.name = receiveMsg.getString();
        country.kingId = receiveMsg.getInt();
        country.kingName = receiveMsg.getString();
        country.campLevel = receiveMsg.getByte();
        long j = receiveMsg.getLong();
        country.leagueid = j;
        if (j > 0) {
            country.unionName = receiveMsg.getString();
            country.unionNum = receiveMsg.getByte();
        }
        country.armyStrength = receiveMsg.getInt();
        country.militaryStrength = receiveMsg.getInt();
        country.soldierNum = receiveMsg.getShort();
        country.soldierMax = receiveMsg.getShort();
        country.helpNum = receiveMsg.getShort();
        country.helpMax = receiveMsg.getShort();
        country.warCount = receiveMsg.getShort();
        country.warWinRate = receiveMsg.getByte();
        int i = receiveMsg.getInt();
        country.fightID = i;
        if (i != -1) {
            country.fightCountry = receiveMsg.getString();
            country.fightTime = receiveMsg.getLong() + System.currentTimeMillis();
            country.fightMoney1 = receiveMsg.getInt();
            country.fightMoney3 = receiveMsg.getInt();
        }
        country.money1 = receiveMsg.getInt();
        country.money2 = receiveMsg.getInt();
        country.money3 = receiveMsg.getInt();
        country.wood = receiveMsg.getInt();
        country.stone = receiveMsg.getInt();
        country.iron = receiveMsg.getInt();
        country.bookNum = receiveMsg.getShort();
        return country;
    }

    public static void doLoadSoldierList(Country country, UIHandler uIHandler) {
        if (country == null || country.isLoad(2097152)) {
            return;
        }
        country.setLoadStatus(true, 2097152);
        UIHandler.updateCountryArmyUI(uIHandler, country, true);
    }

    public static Object[] doGetSoldierList(Country country, int i, int i2) {
        Message receiveMsg;
        if (country == null || country == null || !MsgHandler.waitForRequest(MsgHandler.createSoldierList(country.soldierType, country.soldierRank, i, i2)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        short s = receiveMsg.getShort();
        byte b = receiveMsg.getByte();
        country.soldierList = new Vector();
        for (int i3 = 0; i3 < b; i3++) {
            ListPlayer listPlayer = new ListPlayer();
            receiveMsg.getByte();
            listPlayer.setId(receiveMsg.getInt());
            listPlayer.setName(receiveMsg.getString());
            listPlayer.setLevel(receiveMsg.getByte());
            listPlayer.setJob(receiveMsg.getByte());
            listPlayer.setSex(receiveMsg.getByte());
            listPlayer.setCountryRank(receiveMsg.getByte());
            listPlayer.setCountryName(receiveMsg.getString());
            if (receiveMsg.getBoolean()) {
                listPlayer.setStatusBit(1);
            } else {
                listPlayer.times = receiveMsg.getInt();
            }
            country.soldierList.addElement(listPlayer);
        }
        return new Object[]{country.soldierList, new Integer(s)};
    }

    public static void doSoldierDealApply(Country country, Model model, boolean z, UIHandler uIHandler) {
        if (SafeLock.doSafeLockVerify() && model != null && MsgHandler.waitForRequest(MsgHandler.createSoldierDealApply(model.getId(), z, country.soldierType))) {
            model.setTabStatus(true, 64);
            if (uIHandler != null) {
                uIHandler.notifyLayerAction(132);
            }
            String text = GameText.getText(66);
            if (z) {
                text = GameText.STR_COUNTRY_APPLY_AGREE;
            }
            UIHandler.alertMessage(Utilities.manageString(GameText.STR_COUNTRY_DEAL_UNION_APPLY, text + model.getName()));
        }
    }

    public static void doSoldierDealApply(Country country, boolean z, UIHandler uIHandler) {
        if (SafeLock.doSafeLockVerify() && MsgHandler.waitForRequest(MsgHandler.createSoldierDealApply(-1, z, country.soldierType))) {
            if (uIHandler != null) {
                uIHandler.notifyLayerAction(133);
            }
            String text = GameText.getText(66);
            if (z) {
                text = GameText.STR_COUNTRY_APPLY_AGREE;
            }
            UIHandler.alertMessage(Utilities.manageString(GameText.STR_COUNTRY_DEAL_ALL_APPLY, text));
        }
    }

    public static void doSoldierDelete(Model model, UIHandler uIHandler) {
        if (SafeLock.doSafeLockVerify() && model != null) {
            if (UIHandler.waitForTwiceSureUI("Kích khỏi quân đội", Utilities.manageString(GameText.STR_COUNTRY_SOLDIER_DEL_ASK, PowerString.makeColorString("【" + model.getName() + "】", 65280)), 3) != 20 && MsgHandler.waitForRequest(MsgHandler.createDeleteSoldier(model.getId()))) {
                model.setTabStatus(true, 64);
                if (uIHandler != null) {
                    uIHandler.notifyLayerAction(132);
                }
                UIHandler.alertMessage(GameText.STR_COUNTRY_SOLDIER_DEL_SUCCESS);
            }
        }
    }

    public static void doSoldierApply() {
        if (MsgHandler.waitForRequest(MsgHandler.createSoldierApply())) {
            UIHandler.alertMessage(GameText.STR_COUNTRY_SOLDIER_APPLY_WAIT);
        }
    }

    public static void doGetBuildList(Country country) {
        Message receiveMsg;
        if (country == null || country.isLoad(1048576)) {
            return;
        }
        country.setLoadStatus(true, 1048576);
        if (MsgHandler.waitForRequest(MsgHandler.createWarBuildList()) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            int i = receiveMsg.getByte();
            country.buildList = new WarBuild[i];
            for (int i2 = 0; i2 < i; i2++) {
                country.buildList[i2] = WarBuild.formBytesToList(receiveMsg, false);
                if (receiveMsg.getBoolean()) {
                    country.buildList[i2].nextWarBuild = WarBuild.formBytesToList(receiveMsg, true);
                }
            }
        }
    }

    public static void doBuildUpdateLevel(Country country, WarBuild warBuild, UIHandler uIHandler) {
        Message receiveMsg;
        if (country == null || warBuild == null || !MsgHandler.waitForRequest(MsgHandler.createWarBuildLevel(warBuild.buildPos)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return;
        }
        warBuild.exeDeductUpdateLevel(country);
        warBuild.doUpdateLevel();
        if (receiveMsg.getBoolean()) {
            warBuild.nextWarBuild = WarBuild.formBytesToList(receiveMsg, true);
        }
        if (uIHandler != null) {
            uIHandler.notifyLayerAction(131);
        }
        UIHandler.alertMessage(Utilities.manageString(GameText.STR_COUNTRY_BUILD_UPDATE, warBuild.buildName));
    }

    public static Object[] doWarDeclareList(Country country, int i, int i2) {
        Message receiveMsg;
        if (country == null || !MsgHandler.waitForRequest(MsgHandler.createWarDeclareList(country.searchBuildingID, (short) i, i2)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        int i3 = receiveMsg.getInt();
        if (i3 < 0) {
            UIHandler.errorMessage(receiveMsg.getString());
            return null;
        }
        byte b = receiveMsg.getByte();
        int i4 = receiveMsg.getInt();
        byte b2 = receiveMsg.getByte();
        Vector vector = new Vector();
        for (int i5 = 0; i5 < b; i5++) {
            Country country2 = new Country(-1);
            country2.id = receiveMsg.getInt();
            country2.name = receiveMsg.getString();
            if (country.searchBuildingID <= 0) {
                country2.scale = receiveMsg.getByte();
            } else {
                country2.searchBuildingLevel = receiveMsg.getByte();
            }
            country2.armyStrength = i4;
            country2.bookNum = b2;
            vector.addElement(country2);
        }
        country.countryList = vector;
        return new Object[]{vector, new Integer(i3)};
    }

    public static Object[] doCommandCreateWarDeclareList(Country country, int i, int i2) {
        Message receiveMsg;
        if (country == null || !MsgHandler.waitForRequest(MsgHandler.createCommandCreateWarDeclareList(country.searchBuildingID, (short) i, i2)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        int i3 = receiveMsg.getInt();
        if (i3 < 0) {
            UIHandler.errorMessage(receiveMsg.getString());
            return null;
        }
        int i4 = receiveMsg.getInt();
        byte b = receiveMsg.getByte();
        int i5 = receiveMsg.getInt();
        byte b2 = receiveMsg.getByte();
        Vector vector = new Vector();
        for (int i6 = 0; i6 < b2; i6++) {
            Country country2 = new Country(-1);
            country2.id = receiveMsg.getInt();
            country2.name = receiveMsg.getString();
            if (country.searchBuildingID <= 0) {
                country2.scale = receiveMsg.getByte();
            } else {
                country2.searchBuildingLevel = receiveMsg.getByte();
            }
            country2.armyStrength = i4;
            country2.bookNum = b;
            country2.costmoney = i5;
            vector.addElement(country2);
        }
        country.countryList = vector;
        country.createwarinfo = receiveMsg.getString();
        return new Object[]{vector, new Integer(i3)};
    }

    public static boolean doWarDeclare(Country country, boolean z) {
        String str;
        int i;
        int i2;
        if (country == null) {
            return false;
        }
        if (!z) {
            str = GameText.STR_COUNTRY_WAR_REAL;
        } else {
            str = GameText.STR_COUNTRY_WAR_TEST;
        }
        if (UIHandler.waitForTwiceSureUI(GameText.STR_COUNTRY_WAR_DECLARE, Utilities.manageString(GameText.STR_COUNTRY_WAR_DECLARE_INFO, new String[]{country.armyStrength + "", ((int) country.bookNum) + "", country.name, str}), 3) == 20) {
            return false;
        }
        if (z) {
            i = 0;
            i2 = 0;
        } else {
            Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createWarDeclare());
            if (messageWaitForGameForm == null) {
                return false;
            }
            i2 = messageWaitForGameForm.getInt();
            i = messageWaitForGameForm.getInt();
            if (i2 < 0 || i < 0) {
                UIHandler.alertMessage(GameText.STR_COUNTRY_WAR_LOW);
                return false;
            }
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createWarDeclare(country.id, i2, i, z))) {
            return false;
        }
        UIHandler.alertMessage(z ? GameText.STR_COUNTRY_WAR_TEST_SUCCESS : GameText.STR_COUNTRY_WAR_REAL_SUCCESS);
        return true;
    }

    public boolean doCommandCreateWarDeclare(Country country) {
        Message messageWaitForGameForm;
        Message receiveMsg;
        UIObject uIObject;
        Country country2;
        if (country == null) {
            return false;
        }
        if (UIHandler.waitForTwiceSureUI(GameText.STR_COUNTRY_WAR_DECLARE, Utilities.manageString(GameText2.STR_COUNTRY_CREATE_WAR_ASK, new String[]{country.armyStrength + "", country.costmoney + "", ((int) country.bookNum) + "", country.name}), 3) == 20 || (messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createWarDeclare())) == null) {
            return false;
        }
        int i = messageWaitForGameForm.getInt();
        int i2 = messageWaitForGameForm.getInt();
        if (i < 0 || i2 < 0) {
            UIHandler.alertMessage(GameText.STR_COUNTRY_WAR_LOW);
            return false;
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createCountryCreateWarCommand(country.id, i, i2, false)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        boolean z = receiveMsg.getBoolean();
        UIHandler uIByType = UIHandler.getUIByType(79, 0);
        if (uIByType == null || (uIObject = uIByType.getUIObject()) == null || (country2 = uIObject.getCountry()) == null) {
            return false;
        }
        if (z) {
            fromBytesReflash(country2, receiveMsg);
        }
        uIObject.setCountry(country2);
        Object[] objArr = country2.commandCoolList[9];
        if (objArr != null) {
            objArr[0] = new Boolean(true);
            Object[] objArr2 = country2.commandCoolList[9];
            objArr2[1] = new Integer(((Integer) objArr2[1]).intValue() - 1);
        }
        UIHandler.updateCountryInfoUI(uIByType, country2, true);
        UIHandler.alertMessage(GameText.STR_COUNTRY_WAR_REAL_SUCCESS);
        return true;
    }

    public static void doGetWarDeclareInfo() {
        Message receiveMsg;
        String string;
        if (SafeLock.doSafeLockVerify() && MsgHandler.waitForRequest(MsgHandler.createWarAnswerInfo()) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            int i = receiveMsg.getInt();
            String string2 = receiveMsg.getString();
            int i2 = receiveMsg.getByte() + 1;
            int i3 = receiveMsg.getInt();
            int i4 = receiveMsg.getInt();
            boolean z = receiveMsg.getBoolean();
            if (z) {
                StringBuilder sb = new StringBuilder("");
                sb.append(Utilities.manageString(GameText.STR_COUNTRY_WAR_TEST_DEC_INFO, new String[]{string2, i2 + ""}));
                string = sb.toString();
            } else {
                StringBuilder sb2 = new StringBuilder("");
                sb2.append(Utilities.manageString(GameText.STR_COUNTRY_WAR_DEC_INFO, new String[]{string2, i2 + "", GameText.STR_MONEY1 + i3, GameText.STR_MONEY3 + i4}));
                string = sb2.toString();
            }
            String str = string;
            Vector vector = new Vector();
            Vector vector2 = new Vector();
            Tool.addChoiceMenu(vector, GameText.getText(4), vector2, -1);
            Tool.addChoiceMenu(vector, GameText.getText(10), vector2, UIHandler.EVENT_ALL_ARMY_VIEW_DECLARE_COUNTRY);
            Tool.addChoiceMenu(vector, z ? GameText.STR_COUNTRY_WAR_AGREE_INVITE : GameText.STR_COUNTRY_WAR_AGREE_PAY, vector2, UIHandler.EVENT_ALL_ARMY_AGREE_DECLARE_MONEY);
            Tool.addChoiceMenu(vector, z ? GameText.STR_COUNTRY_WAR_REFUSE_INVITE : GameText.STR_COUNTRY_WAR_REFUSE_PAY, vector2, UIHandler.EVENT_ALL_ARMY_REFUSE_DECLARE_MONEY);
            UIObject.getUIObj(UIHandler.createAreaMessageWin(str, Tool.getStringArrayByVector(vector), vector2, UIAction.getUIActionInstance(), (byte) 20, null)).intValue1 = i;
        }
    }

    public static void doWarDeclareAsk(int i) {
        if (SafeLock.doSafeLockVerify() && MsgHandler.waitForRequest(MsgHandler.createWarDeclareAsk(i))) {
            if (i == 1) {
                UIHandler.alertMessage(GameText.STR_COUNTRY_AGREE_PAY_SUCCESS);
            } else if (i == 2) {
                UIHandler.alertMessage(GameText.STR_COUNTRY_REFUSE_PAY_SUCCESS);
            }
        }
    }

    public static void doWinActionInfo() {
        Message receiveMsg;
        if (SafeLock.doSafeLockVerify() && MsgHandler.waitForRequest(MsgHandler.createWinActionInfo()) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            Country country = new Country(receiveMsg.getInt());
            country.name = receiveMsg.getString();
            country.createTime = receiveMsg.getInt();
            byte b = receiveMsg.getByte();
            for (int i = 0; i < b; i++) {
                country.buildingList.addElement(new byte[]{receiveMsg.getByte(), receiveMsg.getByte()});
            }
            country.warnInfoList = new Vector();
            byte b2 = receiveMsg.getByte();
            for (int i2 = 0; i2 < b2; i2++) {
                country.warnInfoList.addElement(new Object[]{new Byte(receiveMsg.getByte()), receiveMsg.getString()});
            }
            Vector vector = new Vector();
            Vector vector2 = new Vector();
            Tool.addChoiceMenu(vector, GameText.getText(4), vector2, -1);
            Tool.addChoiceMenu(vector, GameText.STR_COUNTRY_WAR_PUNISH, vector2, UIHandler.EVENT_ALL_WAR_WIN_DO_DESTORY);
            UIObject.getUIObj(UIHandler.createAreaMessageWin(Utilities.manageString(GameText.STR_COUNTRY_WAR_PUNISH_INFO, new String[]{country.name, Utilities.getTimeStrByMin((int) country.createTime, true)}), Tool.getStringArrayByVector(vector), vector2, UIAction.getUIActionInstance(), (byte) 22, null)).setCountry(country);
        }
    }

    public static void doWinActionDo(Country country) {
        Message messageWaitForGameForm;
        if (country == null || (messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createWinActionDo(country))) == null) {
            return;
        }
        int i = messageWaitForGameForm.getInt();
        int i2 = messageWaitForGameForm.getInt();
        if (MsgHandler.waitForRequest(MsgHandler.createWinActionDo(country.id, !Tool.isArrayIndexOutOfBounds(i, country.buildingList) ? ((byte[]) country.buildingList.elementAt(i))[0] : (byte) 0, Tool.isArrayIndexOutOfBounds(i2, country.warnInfoList) ? (byte) 0 : ((Byte) ((Object[]) country.warnInfoList.elementAt(i2))[0]).byteValue()))) {
            UIHandler.alertMessage(GameText.STR_COUNTRY_WAR_PUNISH_SUCCESS);
        }
    }

    public String getWarFightInfo() {
        String str;
        byte b = this.status;
        if (b == 0) {
            return GameText.STR_COUNTRY_WAR_STATUS_NORMAL;
        }
        if (b == 1) {
            return GameText.STR_COUNTRY_WAR_STATUS_PROTECT;
        }
        String str2 = "";
        if (b != 2 && b != 3) {
            return b != 4 ? "" : GameText.STR_COUNTRY_WAR_STATUS_APPLY;
        }
        if (b == 2) {
            str2 = GameText.STR_COUNTRY_WAR_STATUS_WAR;
        } else if (b == 3) {
            str2 = GameText.STR_COUNTRY_WAR_STATUS_TEST;
        }
        if (this.isAttack) {
            str = str2 + Utilities.manageString(GameText.STR_COUNTRY_WAR_ATTACK, new String[]{this.name, this.fightCountry});
        } else {
            str = str2 + Utilities.manageString(GameText.STR_COUNTRY_WAR_ATTACK, new String[]{this.fightCountry, this.name});
        }
        String str3 = str + Utilities.manageString(GameText.STR_COUNTRY_WAR_TIME, this.countryFightTime);
        if (this.status != 2) {
            return str3;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str3);
        sb.append(Utilities.manageString(GameText.STR_COUNTRY_WAR_INFO_APPEND, new String[]{GameText.STR_MONEY1 + this.fightMoney1, GameText.STR_MONEY3 + this.fightMoney3, getWarTypeText(this.fightType)}));
        return sb.toString();
    }

    public boolean doCountryKingCommand(byte b) {
        Message receiveMsg;
        short s;
        if (!SafeLock.doSafeLockVerify()) {
            return false;
        }
        if (!isKing(GameWorld.myPlayer)) {
            UIHandler.alertMessage(GameText.STR_COUNTRY_RIGHTLESSDO);
            return false;
        }
        Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createkingCommandForm());
        if (messageWaitForGameForm == null) {
            return false;
        }
        int i = messageWaitForGameForm.getInt();
        if (i < 10 || i > 100) {
            UIHandler.alertMessage(GameText.STR_KING_COMMAND_COUNT_INFO_ER);
            return false;
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createCountryKingCommand((byte) i)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        if (receiveMsg.getBoolean()) {
            fromBytesReflash(this, receiveMsg);
            s = receiveMsg.getShort();
        } else {
            s = 0;
        }
        int i2 = b - 1;
        Object[] objArr = this.commandCoolList[i2];
        if (objArr != null) {
            objArr[0] = new Boolean(true);
            Object[] objArr2 = this.commandCoolList[i2];
            objArr2[1] = new Integer(((Integer) objArr2[1]).intValue() - 1);
        }
        UIHandler.alertMessage(Utilities.manageString(GameText.STR_KING_COMMAND_USE_SUCCESS, ((int) s) + ""));
        return true;
    }

    public boolean doCountryCreateWarCommand(byte b) {
        UIObject uIObject;
        Country country;
        if (!SafeLock.doSafeLockVerify()) {
            return false;
        }
        if (!isKing(GameWorld.myPlayer)) {
            UIHandler.alertMessage(GameText.STR_COUNTRY_RIGHTLESSDO);
            return false;
        }
        Country country2 = new Country(this.id);
        if (!country2.isTemp()) {
            getCountryInfo(country2);
        }
        UIHandler.createCountryStatusUI(country2, (byte) 3);
        UIHandler uIByType = UIHandler.getUIByType(79, 3);
        if (uIByType == null || (uIObject = uIByType.getUIObject()) == null || (country = uIObject.getCountry()) == null) {
            return true;
        }
        UIHandler.alertMessage(country.createwarinfo);
        return true;
    }

    public String getWarFightInfo2() {
        String str;
        byte b = this.status;
        if (b == 2) {
            str = GameText.STR_COUNTRY_WAR_STATUS_WAR;
        } else if (b != 3) {
            str = "";
        } else {
            str = GameText.STR_COUNTRY_WAR_STATUS_TEST;
        }
        String str2 = (str + Utilities.manageString(GameText.STR_COUNTRY_WAR_ATTACK, new String[]{this.countryName1, this.countryName2})) + Utilities.manageString(GameText.STR_COUNTRY_WAR_TIME, this.countryFightTime);
        if (this.status != 2) {
            return str2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(Utilities.manageString(GameText.STR_COUNTRY_WAR_INFO_APPEND2, new String[]{GameText.STR_MONEY1 + this.fightMoney1, GameText.STR_MONEY3 + this.fightMoney3, getWarTypeText(this.fightType)}));
        return sb.toString();
    }

    public String getMoney1() {
        return Tool.getMoneyText(this.money1, 1);
    }

    public String getMoney2() {
        return Tool.getMoneyText(this.money2, 1);
    }

    public String getMoney3() {
        return Tool.getMoneyText(this.money3, 1);
    }

    public String getWood() {
        return Tool.getMoneyText(this.wood, 1);
    }

    public String getStone() {
        return Tool.getMoneyText(this.stone, 1);
    }

    public String getIron() {
        return Tool.getMoneyText(this.iron, 1);
    }

    public String getFightMoney1() {
        return Tool.getMoneyText(this.fightMoney1, 1);
    }

    public String getFightMoney3() {
        return Tool.getMoneyText(this.fightMoney3, 1);
    }

    public int getScale() {
        return this.scale + 1;
    }

    public static void doCountryGetVipItem() {
        Message receiveMsg;
        Player player = GameWorld.myPlayer;
        if (player == null || !MsgHandler.waitForRequest(new Message(15074)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return;
        }
        if (receiveMsg.getByte() < 0) {
            UIHandler.alertMessage(receiveMsg.getString());
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int i = receiveMsg.getInt();
        int i2 = receiveMsg.getInt();
        int i3 = receiveMsg.getInt();
        if (i > 0) {
            player.money1 += i;
            stringBuffer.append(i + Model.getMoneyText(11));
        }
        if (i2 > 0) {
            player.money2 += i2;
            stringBuffer.append(i2 + Model.getMoneyText(12));
        }
        if (i3 > 0) {
            player.money3 += i3;
            stringBuffer.append(i3 + Model.getMoneyText(13));
        }
        stringBuffer.append(MsgHandler.processAddItemMsg(receiveMsg, -1));
        UIHandler.alertMessage(stringBuffer.toString());
    }

    public static void doSeeCountryStoragePet(Item item) {
        Message receiveMsg;
        if (item == null) {
            return;
        }
        Message message = new Message(15075);
        message.putLong(((ShopItem) item).uid);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            MyPet myPet = new MyPet(null);
            MyPet.fromBytesDetail(receiveMsg, myPet);
            myPet.refreshWorldSprite();
            UIHandler.createPetInfoUI(myPet, null, (byte) 6);
        }
    }
}
