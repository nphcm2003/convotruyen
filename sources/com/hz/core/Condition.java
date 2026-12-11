package com.hz.core;

import com.hz.actor.Model;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.main.GameText;
import com.hz.main.GameText2;
import com.hz.main.GameWorld;
import com.hz.string.PowerString;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class Condition {
    public static final byte CONDITION_AFTER_DATE = 13;
    public static final byte CONDITION_AFTER_TIME = 14;
    public static final byte CONDITION_CITY_ARMY = 30;
    public static final byte CONDITION_CITY_BRANCH = 28;
    public static final byte CONDITION_CITY_DEGREE = 29;
    public static final byte CONDITION_CITY_ID = 25;
    public static final byte CONDITION_CITY_ISMASTER = 31;
    public static final byte CONDITION_CITY_LEVEL = 27;
    public static final byte CONDITION_CITY_SCALE = 26;
    public static final byte CONDITION_COUNTRY_RANK = 33;
    public static final byte CONDITION_COUNTRY_RANK_2 = 34;
    public static final byte CONDITION_EQUIP_ITEM = 8;
    public static final byte CONDITION_HAVE_BUFF = 17;
    public static final byte CONDITION_HAVE_ITEM = 7;
    public static final byte CONDITION_HONOR = 6;
    public static final byte CONDITION_IN_GUILD = 16;
    public static final byte CONDITION_IN_MAP = 12;
    public static final byte CONDITION_JOB = 32;
    public static final byte CONDITION_KILL_MONSTER = 2;
    public static final byte CONDITION_LEVEL = 1;
    public static final byte CONDITION_MISSION_DOING = 10;
    public static final byte CONDITION_MISSION_DONE = 9;
    public static final byte CONDITION_MONEY = 3;
    public static final byte CONDITION_MONEY2 = 4;
    public static final byte CONDITION_MONEY3 = 5;
    public static final byte CONDITION_NONE = 0;
    public static final byte CONDITION_PLAYER_AGI = 23;
    public static final byte CONDITION_PLAYER_CON = 20;
    public static final byte CONDITION_PLAYER_HP = 18;
    public static final byte CONDITION_PLAYER_ITL = 22;
    public static final byte CONDITION_PLAYER_MP = 19;
    public static final byte CONDITION_PLAYER_STR = 21;
    public static final byte CONDITION_POWER_VALUE = 35;
    public static final byte CONDITION_SCHOOL = 11;
    public static final byte CONDITION_SEX = 15;
    public static final byte CONDITION_VIP = 24;
    public byte[] data;
    public byte not;
    private byte type;

    public Condition(byte b) {
        this.type = b;
    }

    public static Condition fromBytes(DataInputStream dataInputStream) throws Exception {
        Condition condition = new Condition(dataInputStream.readByte());
        condition.not = dataInputStream.readByte();
        byte[] bArr = new byte[dataInputStream.readByte() & 255];
        dataInputStream.readFully(bArr);
        condition.data = bArr;
        return condition;
    }

    public boolean isConditionOfSatisfy(Player player) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.data);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        try {
            return checkCondition(player, dataInputStream);
        } catch (Exception unused) {
            return false;
        } finally {
            Tool.safeCloseInputStream(byteArrayInputStream);
            Tool.safeCloseInputStream(dataInputStream);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:110:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:43:0x0091  */
    private boolean checkCondition(Player player, DataInputStream dataInputStream) throws Exception {
        boolean zIsEquipItemByIdInEquip;
        if (player == null) {
            return false;
        }
        switch (this.type) {
            case 0:
            case 16:
            case 25:
            case 28:
            default:
                zIsEquipItemByIdInEquip = true;
                break;
            case 1:
                if (player.getLevel() < dataInputStream.readByte()) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 2:
                dataInputStream.readShort();
                dataInputStream.readUTF();
                if (dataInputStream.readByte() < dataInputStream.readByte()) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 3:
                if (player.get(11) < dataInputStream.readInt()) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 4:
                int i = dataInputStream.readInt();
                boolean z = player.get(12) >= i;
                if (z) {
                    zIsEquipItemByIdInEquip = z;
                } else if (player.get(11) < i) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 5:
                if (player.get(13) < dataInputStream.readInt()) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 6:
                if (player.get(16) < dataInputStream.readShort()) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 7:
                int i2 = dataInputStream.readInt();
                dataInputStream.readUTF();
                if (player.getItemNumByIdInBag(i2) < dataInputStream.readByte()) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 8:
                int i3 = dataInputStream.readInt();
                dataInputStream.readUTF();
                zIsEquipItemByIdInEquip = player.isEquipItemByIdInEquip(i3);
                break;
            case 9:
                short s = dataInputStream.readShort();
                dataInputStream.readUTF();
                zIsEquipItemByIdInEquip = Mission.isMissionFinish(player, s);
                break;
            case 10:
                short s2 = dataInputStream.readShort();
                dataInputStream.readUTF();
                if (player.getMissionById(s2) == null) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 11:
                if (player.getRace() != dataInputStream.readByte()) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 12:
                short s3 = dataInputStream.readShort();
                dataInputStream.readUTF();
                if (GameWorld.getCurMapID() != s3) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 13:
                dataInputStream.readByte();
                dataInputStream.readByte();
                zIsEquipItemByIdInEquip = true;
                break;
            case 14:
                dataInputStream.readByte();
                dataInputStream.readByte();
                zIsEquipItemByIdInEquip = true;
                break;
            case 15:
                if (player.get(103) != 0) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 17:
                dataInputStream.readByte();
                zIsEquipItemByIdInEquip = true;
                break;
            case 18:
                if (player.get(2) < dataInputStream.readInt()) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 19:
                if (player.get(3) < dataInputStream.readInt()) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 20:
                if (player.get(7) < dataInputStream.readShort()) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 21:
                if (player.get(6) < dataInputStream.readShort()) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 22:
                if (player.get(9) < dataInputStream.readShort()) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 23:
                if (player.get(8) < dataInputStream.readShort()) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 24:
                byte b = dataInputStream.readByte();
                if ((!GameWorld.isVip(player) && player.getSuperQqLevel() <= 0) || (player.getVipLevel() < b && player.getSuperQqLevel() < b)) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 26:
                if (GameWorld.cityScale < dataInputStream.readByte()) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 27:
                if (GameWorld.cityLevel < dataInputStream.readByte()) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 29:
                if (GameWorld.cityDegree < dataInputStream.readInt()) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 30:
                if (GameWorld.cityArmy < dataInputStream.readInt()) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 31:
                if (GameWorld.getPlayerID() != GameWorld.cityMasterId) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 32:
                if (player.getJob() != dataInputStream.readByte()) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 33:
                byte b2 = dataInputStream.readByte();
                if (b2 == 8) {
                    zIsEquipItemByIdInEquip = player.isStatusBit(8192);
                } else if (player.get(111) != b2) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 34:
                if (player.get(111) < dataInputStream.readByte()) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
            case 35:
                if (player.get(122) < dataInputStream.readInt()) {
                    zIsEquipItemByIdInEquip = false;
                } else {
                    zIsEquipItemByIdInEquip = true;
                }
                break;
        }
        if (this.not == 0) {
            return zIsEquipItemByIdInEquip;
        }
        return !zIsEquipItemByIdInEquip;
    }

    public String getConditionDesc() {
        byte[] bArr = this.data;
        String string = null;
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.data);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        try {
            StringBuffer stringBuffer = new StringBuffer();
            byte b = this.type;
            if (b == 2) {
                dataInputStream.readShort();
                String utf = dataInputStream.readUTF();
                byte b2 = dataInputStream.readByte();
                byte b3 = dataInputStream.readByte();
                stringBuffer.append(GameText.STR_CONDITION_KILL_MONSTER);
                stringBuffer.append(PowerString.makeColorString(utf, 16776960));
                StringBuilder sb = new StringBuilder();
                if (b3 > b2) {
                    b3 = b2;
                }
                sb.append((int) b3);
                sb.append("/");
                sb.append((int) b2);
                stringBuffer.append(PowerString.makeColorString(sb.toString(), 16711680));
            } else if (b == 7) {
                int i = dataInputStream.readInt();
                String utf2 = dataInputStream.readUTF();
                byte b4 = dataInputStream.readByte();
                int itemNumByIdInBag = GameWorld.myPlayer.getItemNumByIdInBag(i);
                stringBuffer.append(GameText.STR_CONDITION_GET);
                stringBuffer.append(PowerString.makeColorString(utf2, 16776960));
                StringBuilder sb2 = new StringBuilder();
                if (itemNumByIdInBag > b4) {
                    itemNumByIdInBag = b4;
                }
                sb2.append(itemNumByIdInBag);
                sb2.append("/");
                sb2.append((int) b4);
                stringBuffer.append(PowerString.makeColorString(sb2.toString(), 16711680));
            } else if (b == 9) {
                stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_MISSION_DONE, PowerString.makeColorString(dataInputStream.readUTF(), Mission.isMissionFinish(GameWorld.myPlayer, dataInputStream.readShort()) ? 65280 : 16711680)));
            } else if (b == 6) {
                stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_HONOR, PowerString.makeColorString("" + ((int) dataInputStream.readShort()), 16711680)));
            } else if (b == 3) {
                int i2 = dataInputStream.readInt();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(Model.getMoneyText(11));
                sb3.append(PowerString.makeColorString("" + i2, 16711680));
                stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_NEED, sb3.toString()));
            } else if (b == 4) {
                int i3 = dataInputStream.readInt();
                StringBuilder sb4 = new StringBuilder();
                sb4.append(Model.getMoneyText(12));
                sb4.append(PowerString.makeColorString("" + i3, 16711680));
                stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_NEED, sb4.toString()));
            } else if (b == 5) {
                int i4 = dataInputStream.readInt();
                StringBuilder sb5 = new StringBuilder();
                sb5.append(Model.getMoneyText(13));
                sb5.append(PowerString.makeColorString("" + i4, 16711680));
                stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_NEED, sb5.toString()));
            } else if (b == 29) {
                stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_NEED_CITY_DEGREE, PowerString.makeColorString("" + dataInputStream.readInt(), 16711680)));
            } else if (b == 30) {
                stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_NEED_CITY_ARMY, PowerString.makeColorString("" + dataInputStream.readInt(), 16711680)));
            } else {
                getAcceptConditionDesc(stringBuffer, dataInputStream);
            }
            string = stringBuffer.toString();
        } catch (Exception unused) {
        } finally {
            Tool.safeCloseInputStream(dataInputStream);
            Tool.safeCloseInputStream(byteArrayInputStream);
        }
        return string;
    }

    public void getAcceptConditionDesc(StringBuffer stringBuffer, DataInputStream dataInputStream) throws Exception {
        String str;
        byte b = this.type;
        if (b == 1) {
            stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_LEVEL, PowerString.makeColorString("" + ((int) dataInputStream.readByte()), 16711680)));
            return;
        }
        if (b == 8) {
            dataInputStream.readInt();
            stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_EQUIP_ITEM, PowerString.makeColorString(dataInputStream.readUTF(), 16711680)));
            return;
        }
        if (b == 10) {
            dataInputStream.readShort();
            stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_MISSION_DOING, PowerString.makeColorString(dataInputStream.readUTF(), 16711680)));
            return;
        }
        if (b == 11) {
            stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_SCHOOL, PowerString.makeColorString(Define.getRaceString(dataInputStream.readByte()), 16711680)));
            return;
        }
        if (b == 32) {
            stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_JOB, PowerString.makeColorString(Define.getJobString(dataInputStream.readByte()), 16711680)));
            return;
        }
        if (b == 33) {
            stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_COUNTRY_RANK, PowerString.makeColorString(Define.getRankString(dataInputStream.readByte()), 16711680)));
            return;
        }
        if (b == 34) {
            stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_COUNTRY_RANK2, PowerString.makeColorString(Define.getRankString(dataInputStream.readByte()), 16711680)));
            return;
        }
        if (b == 12) {
            dataInputStream.readShort();
            stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_IN_MAP, PowerString.makeColorString(dataInputStream.readUTF(), 16711680)));
            return;
        }
        if (b == 13) {
            byte b2 = dataInputStream.readByte();
            String str2 = ((int) b2) + "";
            stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_AFTER_DATE, PowerString.makeColorString(Utilities.manageString(GameText.STR_CONDITION_MONTH_DAY, new String[]{str2, ((int) dataInputStream.readByte()) + ""}), 16711680)));
            return;
        }
        if (b == 14) {
            byte b3 = dataInputStream.readByte();
            String str3 = ((int) b3) + "";
            stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_AFTER_DATE, PowerString.makeColorString(Utilities.manageString(GameText.STR_CONDITION_HOUR_MINUTE, new String[]{str3, ((int) dataInputStream.readByte()) + ""}), 16711680)));
            return;
        }
        if (b == 15) {
            stringBuffer.append(GameText.STR_CONDITION_SEX);
            return;
        }
        if (b == 16) {
            stringBuffer.append(GameText.STR_CONDITION_IN_GUILD);
            return;
        }
        if (b == 17) {
            stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_HAVE_BUFF, ((int) dataInputStream.readByte()) + ""));
            return;
        }
        if (b == 18) {
            stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_PLAYER_HP, PowerString.makeColorString("" + dataInputStream.readInt(), 16711680)));
            return;
        }
        if (b == 19) {
            stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_PLAYER_MP, PowerString.makeColorString("" + dataInputStream.readInt(), 16711680)));
            return;
        }
        if (b == 20) {
            stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_PLAYER_CON, PowerString.makeColorString("" + ((int) dataInputStream.readShort()), 16711680)));
            return;
        }
        if (b == 21) {
            stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_PLAYER_STR, PowerString.makeColorString("" + ((int) dataInputStream.readShort()), 16711680)));
            return;
        }
        if (b == 22) {
            stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_PLAYER_ITL, PowerString.makeColorString("" + ((int) dataInputStream.readShort()), 16711680)));
            return;
        }
        if (b == 23) {
            stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_PLAYER_AGI, PowerString.makeColorString("" + ((int) dataInputStream.readShort()), 16711680)));
            return;
        }
        if (b == 24) {
            byte b4 = dataInputStream.readByte();
            if (!GameWorld.isQQVip) {
                str = "VIP";
            } else {
                str = GameText.STR_QQ_DIAMOND;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(PowerString.makeColorString("" + ((int) b4), 16711680));
            stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_LEVEL, sb.toString()));
            return;
        }
        if (b == 26) {
            stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_CITY_SCALE, PowerString.makeColorString("" + ((int) dataInputStream.readByte()), 16711680)));
            return;
        }
        if (b == 27) {
            stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_CITY_LEVEL, PowerString.makeColorString("" + ((int) dataInputStream.readByte()), 16711680)));
            return;
        }
        if (b == 28) {
            stringBuffer.append(Utilities.manageString(GameText.STR_CONDITION_CITY_BRANCH, PowerString.makeColorString("" + ((int) dataInputStream.readByte()), 16711680)));
            return;
        }
        if (b == 31) {
            stringBuffer.append(GameText.STR_CONDITION_CITY_ISMASTER);
        } else if (b == 35) {
            stringBuffer.append(Utilities.manageString(GameText2.STR_CONDITION_POWER_VALUE, PowerString.makeColorString("" + dataInputStream.readInt(), 16711680)));
        }
    }

    public void cleanKillMonster() {
        setKilledMonsterNum(0, 0, true, null);
    }

    public void updateKilledMonsterNum(int i, int i2, StringBuffer stringBuffer) {
        setKilledMonsterNum(i, i2, false, stringBuffer);
    }

    public void setKilledMonsterNum(int i, int i2, boolean z, StringBuffer stringBuffer) {
        byte b;
        if (this.type != 2) {
            return;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.data);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            short s = dataInputStream.readShort();
            String utf = dataInputStream.readUTF();
            byte b2 = dataInputStream.readByte();
            byte b3 = dataInputStream.readByte();
            if (z) {
                b = 0;
            } else {
                if (s != i) {
                    return;
                }
                int i3 = b3 + i2;
                if (i3 > 127) {
                    i3 = 127;
                }
                b = (byte) i3;
                if (stringBuffer != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(PowerString.makeColorString(GameText.STR_CONDITION_MISSION, 16776960));
                    sb.append(utf);
                    sb.append(" ");
                    sb.append(PowerString.makeColorString(((int) b) + "", b >= b2 ? 65280 : 16711680));
                    sb.append("/");
                    sb.append((int) b2);
                    sb.append("\n");
                    stringBuffer.append(sb.toString());
                }
            }
            dataOutputStream.writeShort(s);
            dataOutputStream.writeUTF(utf);
            dataOutputStream.writeByte(b2);
            dataOutputStream.writeByte(b);
            this.data = byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
        } finally {
            Tool.safeCloseInputStream(dataInputStream);
            Tool.safeCloseInputStream(byteArrayInputStream);
            Tool.safeCloseOutputStream(dataOutputStream);
            Tool.safeCloseOutputStream(byteArrayOutputStream);
        }
    }

    public void updateHaveItemNum(int i, StringBuffer stringBuffer) {
        Player player;
        if (this.type == 7 && (player = GameWorld.myPlayer) != null) {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(this.data));
            try {
                int i2 = dataInputStream.readInt();
                dataInputStream.readUTF();
                byte b = dataInputStream.readByte();
                int itemNumByIdInBag = player.getItemNumByIdInBag(i);
                if (i2 != i) {
                    return;
                }
                StringBuilder sb = new StringBuilder("  (");
                sb.append(PowerString.makeColorString(itemNumByIdInBag + "", itemNumByIdInBag >= b ? 65280 : 16711680));
                sb.append("/");
                sb.append((int) b);
                sb.append(")");
                stringBuffer.append(sb.toString());
            } catch (Exception unused) {
            }
        }
    }

    public byte getType() {
        return this.type;
    }
}
