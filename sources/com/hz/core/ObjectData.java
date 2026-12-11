package com.hz.core;

import com.hz.actor.Model;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.main.GameText;
import com.hz.net.Message;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class ObjectData {
    public static final int STATUS_IS_SELECT = 1;
    public byte byte0;
    public int int0;
    public int int1;
    public int int2;
    private Vector list0;
    public long long0;
    private Object object0;
    private int status;
    public String str0;
    public String str1;
    public String str2;
    public String str3;

    public void setStatus(boolean z, int i) {
        this.status = Tool.setBit(z, i, this.status);
    }

    public boolean isStatus(int i) {
        return Tool.isBit(i, this.status);
    }

    public int getMapStatus() {
        return this.status;
    }

    public static ObjectData createWorldMapPosObject(int i, int i2, int i3, String str, int i4) {
        ObjectData objectData = new ObjectData();
        objectData.int0 = i;
        objectData.int1 = i2;
        objectData.int2 = i3;
        objectData.status = i4;
        objectData.str0 = str;
        return objectData;
    }

    public static ObjectData createWorldMapObject(int i, String str, String str2, int i2, byte b) {
        ObjectData objectData = new ObjectData();
        objectData.int0 = i;
        objectData.str0 = str;
        objectData.str1 = str2;
        objectData.status = i2;
        objectData.byte0 = b;
        return objectData;
    }

    public static ObjectData fromPlayerEventBytes(int i, int i2, byte b, long j, String str, String str2, String str3, String str4) {
        ObjectData objectData = new ObjectData();
        objectData.int0 = i;
        objectData.int1 = i2;
        objectData.byte0 = b;
        objectData.long0 = j;
        objectData.str0 = str;
        objectData.str1 = str2;
        objectData.str2 = str3;
        objectData.str3 = str4;
        return objectData;
    }

    public static ObjectData fromCountryValidListBytes(Message message) {
        ObjectData objectData = new ObjectData();
        objectData.byte0 = message.getByte();
        objectData.setCountryLeftNum(message.getShort());
        objectData.setCountryRightNum(message.getShort());
        objectData.setCountryMission(Mission.fromBytes(message.getBytes()));
        objectData.list0 = new Vector();
        byte b = message.getByte();
        String strSubstring = "";
        for (int i = 0; i < b; i++) {
            objectData.list0.addElement(new Integer(message.getInt()));
            strSubstring = strSubstring + message.getString() + ";";
            if (i == b - 1) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
            }
        }
        objectData.setCountryRemark(strSubstring);
        return objectData;
    }

    public static ObjectData fromCountryAllMissionBytes(Message message) {
        ObjectData objectData = new ObjectData();
        byte b = message.getByte();
        objectData.setCountryLeftNum(b);
        String strSubstring = "";
        for (int i = 0; i < b; i++) {
            strSubstring = strSubstring + message.getString() + ";";
            if (i == b - 1) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
            }
        }
        objectData.setCountryRemark(strSubstring);
        objectData.byte0 = message.getByte();
        objectData.setCountryRightNum(message.getShort());
        objectData.setCountryMission(Mission.fromBytes(message.getBytes()));
        return objectData;
    }

    public static ObjectData fromCountryNotValidListBytes(Message message) {
        ObjectData objectData = new ObjectData();
        objectData.setStatus(message.getBoolean(), 1);
        objectData.setCountryRightNum(message.getByte());
        objectData.byte0 = message.getByte();
        objectData.setCountryMission(Mission.fromBytes(message.getBytes()));
        return objectData;
    }

    public static ObjectData fromCountryAppointListBytes(Message message) {
        ObjectData objectData = new ObjectData();
        short s = message.getShort();
        objectData.setCountryLeftNum(s);
        objectData.byte0 = message.getByte();
        objectData.setCountryRightNum(message.getShort());
        objectData.setCountryMission(Mission.fromBytes(message.getBytes()));
        String strSubstring = "";
        for (int i = 0; i < s; i++) {
            strSubstring = strSubstring + message.getString() + ";";
            if (i == s - 1) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
            }
        }
        objectData.str0 = strSubstring;
        return objectData;
    }

    public void setCountryLeftNum(int i) {
        this.int0 = i;
    }

    public int getCountryLeftNum() {
        return this.int0;
    }

    public void setCountryRightNum(int i) {
        this.int1 = i;
    }

    public int getCountryRightNum() {
        return this.int1;
    }

    public void setCountryRemark(String str) {
        this.str0 = str;
    }

    public String getCountryRemark() {
        return this.str0;
    }

    public void setCountryMission(Mission mission) {
        this.object0 = mission;
    }

    public Mission getCountryMission() {
        Object obj = this.object0;
        if (obj == null || !(obj instanceof Mission)) {
            return null;
        }
        return (Mission) obj;
    }

    public void setCountryAssignInfo(Hashtable hashtable) {
        setCountryLeftNum(hashtable.size());
        Enumeration enumerationKeys = hashtable.keys();
        String str = "";
        while (enumerationKeys.hasMoreElements()) {
            Model model = (Model) hashtable.get((Integer) enumerationKeys.nextElement());
            if (model != null) {
                str = str + model.getName() + ";";
            }
        }
        setCountryRemark(str);
    }

    public String getUpperBoundDesc() {
        if (getCountryRightNum() <= 0) {
            return GameText.STR_NO_TOP_LIMIT;
        }
        return getCountryLeftNum() + "/" + getCountryRightNum();
    }

    public String getCountryMissionDesc() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(getCountryMission().getDetails(false) + "\n");
        stringBuffer.append(Utilities.manageString(GameText.STR_ASSIGNED_MEMBER, Tool.isNullText(getCountryRemark()) ? GameText.STR_ALL_PEOPLE : getCountryRemark()));
        return stringBuffer.toString();
    }

    public Vector getCountryAssignIds() {
        return this.list0;
    }
}
