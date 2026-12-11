package com.hz.main;

import com.hz.actor.Model;
import com.hz.actor.MyPet;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.core.Item;
import com.hz.core.Mission;
import com.hz.net.Message;
import com.hz.string.PowerString;
import com.hz.ui.UIAction;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class ChatMsg {
    public static final int COLOR_SEX_FEMALE = 16670559;
    public static final int COLOR_SEX_MALE = 57595;
    public static final int COLOR_VIP9 = 16724838;
    public static final byte FLAG_BIND_PHONE = 32;
    public static final short FLAG_COUNTRY = 128;
    public static final short FLAG_IS_GM = 1024;
    public static final byte FLAG_IS_PHOTO = 1;
    public static final short FLAG_IS_TEACHER = 2048;
    public static final byte FLAG_ITEM = 4;
    public static final byte FLAG_MISSION = 8;
    public static final byte FLAG_PRIVATE_TARGET = 2;
    public static final int FLAG_RECORD = 65536;
    public static final int FLAG_RED_PACEKT = 32768;
    public static final byte FLAG_SEX_FAMALE = 16;
    public static final short FLAG_TITEL = 8192;
    public static final short FLAG_VIP = 256;
    public static final short FLAG_VIP_CQ = 4096;
    public static final short FLAG_VIP_TIME_OUT = 512;
    public static final byte FLAG_WAR_END = 64;
    public static final int MAX_CHAT = 40;
    public static final int MAX_OTHER_CHAT = 10;
    public static final int MAX_WORLD_CHAT = 20;
    public static final int MSG_COLOR_COUNTRY = 16768550;
    public static final int MSG_COLOR_CS = 65535;
    public static final int MSG_COLOR_MAP = 16185078;
    public static final int MSG_COLOR_PRIVATE = 16751103;
    public static final int MSG_COLOR_SERVER = 8388736;
    public static final int MSG_COLOR_SPEAKER = 16776960;
    public static final int MSG_COLOR_SYSTEM = 16711680;
    public static final int MSG_COLOR_TEAM = 65280;
    public static final int MSG_COLOR_UNION = 16385680;
    public static final int MSG_COLOR_WORLD = 16750848;
    public static int intValue1;
    public byte channel;
    public int countryID;
    public int flag;
    public short[] itemIDList;
    private Vector itemList;
    public long luckMoneyID;
    byte maxVIP = -1;
    public short[] missionIDList;
    private Vector missionList;
    String name;
    PowerString[] parseTextMsg;
    int parseTextTotalHeight;
    String remark;
    int senderID;
    public String serverName;
    String text;
    byte vip2LevelOverdue;
    byte vipLevel;
    byte vipLevel2;
    byte vipLevel3;
    public static Vector allChatMsg = new Vector();
    public static Vector countryChatMsg = new Vector();
    public static Vector privateChatMsg = new Vector();
    public static Vector worldChatMsg = new Vector();
    public static Vector unionChatMsg = new Vector();
    public static int MAX_TEMP_TALK_NUM = 4;
    public static Vector tempTalkMsgList = new Vector();

    private static final int getChannelColor(int i) {
        switch (i) {
            case 1:
                return MSG_COLOR_WORLD;
            case 2:
                return MSG_COLOR_MAP;
            case 3:
                return MSG_COLOR_COUNTRY;
            case 4:
                return 65280;
            case 5:
                return MSG_COLOR_PRIVATE;
            case 6:
                return 16711680;
            case 7:
                return MSG_COLOR_UNION;
            case 8:
                return 8388736;
            default:
                return 0;
        }
    }

    public static final int getSexColor(int i) {
        return i == 1 ? COLOR_SEX_FEMALE : COLOR_SEX_MALE;
    }

    public boolean isHaveItem() {
        short[] sArr = this.itemIDList;
        return sArr != null && sArr.length > 0;
    }

    public boolean isHaveMission() {
        short[] sArr = this.missionIDList;
        return sArr != null && sArr.length > 0;
    }

    public boolean isCountry() {
        return this.countryID > 0;
    }

    public boolean isLuckMoney() {
        return this.luckMoneyID > 0;
    }

    public static void setTabStatus(boolean z, int i) {
        if (z) {
            intValue1 |= 1 << i;
        } else {
            intValue1 &= ~(1 << i);
        }
    }

    public static boolean isTabStatus(int i) {
        return ((1 << i) & intValue1) != 0;
    }

    public static void getChatStr(Vector vector, Vector vector2) {
        Tool.addChoiceMenu(vector, "Chung", vector2, 10);
        Tool.addChoiceMenu(vector, GameText2.STR_SERVER, vector2, 8);
        Tool.addChoiceMenu(vector, GameText.STR_WORLD, vector2, 1);
        if (isTabStatus(2)) {
            Tool.addChoiceMenu(vector, GameText.STR_AREA, vector2, 2);
        }
        if (isTabStatus(3)) {
            Tool.addChoiceMenu(vector, GameText.STR_COUNTRY, vector2, 3);
        }
        if (isTabStatus(4)) {
            Tool.addChoiceMenu(vector, "Đội", vector2, 4);
        }
        if (isTabStatus(5)) {
            Tool.addChoiceMenu(vector, "PM", vector2, 5);
        }
        if (isTabStatus(7)) {
            Tool.addChoiceMenu(vector, GameText2.STR_UNION, vector2, 7);
        }
        Tool.addChoiceMenu(vector, GameText.STR_SYSTEM, vector2, 6);
    }

    public static Vector getChatMsgVector(int i) {
        if (i == 3) {
            return countryChatMsg;
        }
        if (i == 5) {
            return privateChatMsg;
        }
        if (i == 1) {
            return worldChatMsg;
        }
        if (i == 7) {
            return unionChatMsg;
        }
        return allChatMsg;
    }

    public static void addChatSystemMsg(String str) {
        addChatSystemMsg(str, false);
    }

    public static void addChatSystemMsg(String str, boolean z) {
        if (z) {
            WorldMessage.addPromptMsg(str);
            addChatMsg(new ChatMsg(6, -1, "", str, (byte) 0), false);
        } else {
            addChatMsg(new ChatMsg(6, -1, "", str, (byte) 0));
        }
    }

    public static void addChatMsg(ChatMsg chatMsg) {
        addChatMsg(chatMsg, true);
    }

    public static void addChatMsg(ChatMsg chatMsg, boolean z) {
        if (chatMsg == null) {
            return;
        }
        if (z) {
            WorldMessage.addMsg(chatMsg);
        }
        addChatMsgVector(allChatMsg, 40, chatMsg);
        setTabStatus(true, chatMsg.channel);
        UIHandler uIByType = UIHandler.getUIByType(64);
        if (uIByType != null) {
            UIHandler.updateDataToChatMsgUI(uIByType, chatMsg, -1);
        }
        byte b = chatMsg.channel;
        if (b == 3) {
            addChatMsgVector(countryChatMsg, 10, chatMsg);
        } else if (b == 5) {
            addChatMsgVector(privateChatMsg, 10, chatMsg);
        } else if (b == 1) {
            addChatMsgVector(worldChatMsg, 20, chatMsg);
        } else if (b == 7) {
            addChatMsgVector(unionChatMsg, 10, chatMsg);
        }
        RedPacket.getInstance().AddRedPacket(chatMsg);
    }

    private static void addChatMsgVector(Vector vector, int i, ChatMsg chatMsg) {
        if (vector == null) {
            vector = new Vector();
        }
        while (vector.size() >= i) {
            vector.removeElementAt(i - 1);
        }
        vector.insertElementAt(chatMsg, 0);
    }

    public static void addTempTalkModel(Model model) {
        if (model == null) {
            return;
        }
        if (tempTalkMsgList == null) {
            tempTalkMsgList = new Vector();
        }
        for (int i = 0; i < tempTalkMsgList.size(); i++) {
            Model model2 = (Model) tempTalkMsgList.elementAt(i);
            if (model2 != null && model2.getId() == model.getId()) {
                tempTalkMsgList.removeElementAt(i);
                tempTalkMsgList.insertElementAt(model2, 0);
                return;
            }
        }
        while (true) {
            int size = tempTalkMsgList.size();
            int i2 = MAX_TEMP_TALK_NUM;
            if (size >= i2) {
                tempTalkMsgList.removeElementAt(i2 - 1);
            } else {
                tempTalkMsgList.insertElementAt(model, 0);
                return;
            }
        }
    }

    public static Vector chatPrivateList(Model model) {
        if (model == null) {
            return null;
        }
        Vector vector = new Vector();
        int i = 0;
        int i2 = 0;
        boolean z = false;
        while (true) {
            Vector vector2 = tempTalkMsgList;
            if (vector2 == null || i2 >= vector2.size()) {
                break;
            }
            Model model2 = (Model) tempTalkMsgList.elementAt(i2);
            if (model2 != null && model2.getId() == model.getId()) {
                tempTalkMsgList.removeElementAt(i2);
                tempTalkMsgList.insertElementAt(model, i2);
                z = true;
            }
            i2++;
        }
        if (!z) {
            vector.addElement(model);
        }
        while (true) {
            Vector vector3 = tempTalkMsgList;
            if (vector3 == null || i >= vector3.size()) {
                break;
            }
            Model model3 = (Model) tempTalkMsgList.elementAt(i);
            if (model3 != null) {
                vector.addElement(model3);
            }
            i++;
        }
        return vector;
    }

    public static int chatPrivateSelect(Model model, Vector vector) {
        if (model == null || vector == null) {
            return 0;
        }
        for (int i = 0; i < vector.size(); i++) {
            Model model2 = (Model) vector.elementAt(i);
            if (model2 != null && model2.getId() == model.getId()) {
                return i;
            }
        }
        return 0;
    }

    public static Model chatPrivateModel(Model model, String str) {
        String name = model.getName();
        if (!Tool.isNullText(model.getRemark())) {
            name = model.getRemark() + "(" + model.getName() + ")";
        }
        if (model != null && name.equals(str)) {
            return model;
        }
        int i = 0;
        while (true) {
            Vector vector = tempTalkMsgList;
            if (vector == null || i >= vector.size()) {
                return null;
            }
            Model model2 = (Model) tempTalkMsgList.elementAt(i);
            if (model2 != null) {
                String name2 = model2.getName();
                if (!Tool.isNullText(model2.getRemark())) {
                    name2 = model2.getRemark() + "(" + model2.getName() + ")";
                }
                if (name2.endsWith(str)) {
                    return model2;
                }
            }
            i++;
        }
    }

    public ChatMsg(String str) {
        this.text = str;
    }

    public ChatMsg(int i, int i2, String str, String str2, byte b) {
        this.channel = (byte) i;
        this.senderID = i2;
        if (str != null && str.trim().length() > 0) {
            this.name = str;
        }
        this.text = str2;
        this.vipLevel = b;
    }

    public ChatMsg(int i, int i2, String str, String str2, byte b, String str3) {
        this.channel = (byte) i;
        this.senderID = i2;
        if (str != null && str.trim().length() > 0) {
            this.name = str;
        }
        this.text = str2;
        this.vipLevel = b;
    }

    public String getText() {
        return this.text;
    }

    public int getSenderId() {
        return this.senderID;
    }

    public String getName() {
        return this.name;
    }

    public byte getVipLevel() {
        return this.vipLevel;
    }

    public void setVipLevel(byte b) {
        this.vipLevel = b;
    }

    public byte getVipLevel2() {
        return this.vipLevel2;
    }

    public void setVipLevel2(byte b) {
        this.vipLevel2 = b;
    }

    public byte getVipLevel3() {
        return this.vipLevel3;
    }

    public void setVipLevel3(byte b) {
        this.vipLevel3 = b;
    }

    public byte getVip2LevelOverdue() {
        return this.vip2LevelOverdue;
    }

    public void setVip2LevelOverdue(byte b) {
        this.vip2LevelOverdue = b;
    }

    public byte getMaxVIP() {
        return this.maxVIP;
    }

    public void setMaxVIP(byte b) {
        this.maxVIP = b;
    }

    public String getRemark() {
        return this.remark;
    }

    public void setRemark(String str) {
        this.remark = str;
    }

    public String getFullText() {
        String strMakeColorString = PowerString.makeColorString(getChannalTagText(this.channel), getChannelColor(this.channel));
        if (this.channel == 8) {
            strMakeColorString = strMakeColorString + "【" + this.serverName + "】";
        }
        if (Tool.isBit(2048, this.flag)) {
            strMakeColorString = strMakeColorString + PowerString.makeIconString(26, 1);
        } else if (Tool.isBit(1024, this.flag)) {
            strMakeColorString = strMakeColorString + PowerString.makeIconString(26, 0);
        } else if (!GameWorld.isQQVip) {
            if (this.vipLevel == 1 && this.maxVIP < 2) {
                strMakeColorString = strMakeColorString + PowerString.makeIconString(31, this.vipLevel - 1);
            } else if (this.vipLevel2 > 1 && this.vip2LevelOverdue > 1) {
                strMakeColorString = strMakeColorString + PowerString.makeIconString(31, this.vipLevel2 - 1);
            }
        } else if (this.vipLevel2 >= 1 && this.vip2LevelOverdue >= 1 && this.maxVIP >= 2) {
            strMakeColorString = strMakeColorString + PowerString.makeIconString(31, this.vipLevel2 - 1);
        } else {
            byte b = this.vipLevel;
            if (b > 0 && b < 50 && this.maxVIP <= 1) {
                strMakeColorString = strMakeColorString + PowerString.makeIconString(27, this.vipLevel - 10);
            } else if (b > 50) {
                strMakeColorString = strMakeColorString + PowerString.makeIconString(29, this.vipLevel - 51);
            }
        }
        if (Tool.isBit(1, this.flag)) {
            strMakeColorString = strMakeColorString + PowerString.makeIconString(8, 6);
        }
        boolean zIsBit = Tool.isBit(16, this.flag);
        String str = this.name;
        if (!Tool.isNullText(this.remark)) {
            str = this.remark;
        }
        if (Tool.isBit(2, this.flag)) {
            str = PowerString.makeColorString(str, 16776960) + " nói";
        }
        if (!Tool.isNullText(str)) {
            StringBuilder sb = new StringBuilder();
            sb.append(strMakeColorString);
            sb.append(PowerString.makeColorString(str + ": ", getSexColor(zIsBit ? 1 : 0)));
            strMakeColorString = sb.toString();
        }
        String str2 = this.text;
        if (this.vipLevel3 > 8 && this.vip2LevelOverdue > 0) {
            return strMakeColorString + PowerString.makeColorString(str2, COLOR_VIP9);
        }
        return strMakeColorString + str2;
    }

    public String getChatMsgUIText() {
        return getFullText();
    }

    public int getTextTotalHeight() {
        return this.parseTextTotalHeight;
    }

    public PowerString[] parse(int i, int i2) {
        if (this.parseTextMsg == null) {
            PowerString[] powerStringArrSplitPowerString = PowerString.splitPowerString(getFullText(), Utilities.FONT, i);
            this.parseTextMsg = powerStringArrSplitPowerString;
            int i3 = 0;
            this.parseTextTotalHeight = 0;
            if (powerStringArrSplitPowerString != null) {
                while (true) {
                    PowerString[] powerStringArr = this.parseTextMsg;
                    if (i3 >= powerStringArr.length) {
                        break;
                    }
                    PowerString powerString = powerStringArr[i3];
                    if (powerString != null) {
                        int height = powerString.getHeight();
                        if (i3 > 0 && this.parseTextTotalHeight + height > i2) {
                            this.parseTextMsg[i3] = null;
                        } else {
                            this.parseTextTotalHeight += height;
                        }
                    }
                    i3++;
                }
            }
        }
        return this.parseTextMsg;
    }

    public void clean() {
        this.parseTextMsg = null;
    }

    public static String getChannalTagText(int i) {
        if (i != 11) {
            switch (i) {
                case 2:
                    return "【Khu】";
                case 3:
                    return "【Quốc】";
                case 4:
                    return "【Đội】";
                case 5:
                    return "【Riêng】";
                case 6:
                    return "【System】";
                case 7:
                    return "【Minh】";
                case 8:
                    return "【LSV】";
                default:
                    return "【Thế】";
            }
        }
        return "";
    }

    public void doViewChatItem(Model model) {
        String str;
        String str2;
        Message receiveMsg;
        if (this.itemList == null) {
            if (!MsgHandler.waitForRequest(MsgHandler.createChatSeeItem(model.getId(), this.itemIDList)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
                return;
            }
            receiveMsg.reset();
            byte b = receiveMsg.getByte();
            this.itemList = new Vector();
            for (int i = 0; i < b; i++) {
                this.itemList.addElement(Item.fromBytes(receiveMsg));
            }
            MsgHandler.processGetSuitInfoMsg(receiveMsg);
        }
        Vector vector = new Vector();
        for (int i2 = 0; i2 < this.itemList.size(); i2++) {
            Item item = (Item) this.itemList.elementAt(i2);
            if (item != null) {
                vector.addElement(item.name);
            }
        }
        vector.addElement(GameText.getText(4));
        String[] stringArrayByVector = Tool.getStringArrayByVector(vector);
        if (this.itemList.size() <= 0) {
            str = "";
        } else {
            Item item2 = (Item) this.itemList.elementAt(0);
            String str3 = item2.getNameInfo() + "\n" + item2.getDesc(null);
            if (item2.isPetType()) {
                str = (str3 + "\n") + PowerString.makeColorString(GameText.STR_SEE_PET_TIP, 16776960);
            } else {
                str2 = str3;
            }
            UIObject.getUIObj(UIHandler.createAreaMessageWin(str2, stringArrayByVector, this.itemList, UIAction.getUIActionInstance(), (byte) 13, null)).intValue1 = this.senderID;
        }
        str2 = str;
        UIObject.getUIObj(UIHandler.createAreaMessageWin(str2, stringArrayByVector, this.itemList, UIAction.getUIActionInstance(), (byte) 13, null)).intValue1 = this.senderID;
    }

    public void doViewChatMission(Model model) {
        String details;
        Message receiveMsg;
        if (this.missionList == null) {
            if (!MsgHandler.waitForRequest(MsgHandler.createChatSeeMission(model.getId(), this.missionIDList)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
                return;
            }
            receiveMsg.reset();
            byte b = receiveMsg.getByte();
            this.missionList = new Vector();
            for (int i = 0; i < b; i++) {
                byte[] bytes = receiveMsg.getBytes();
                if (bytes != null && bytes.length > 0) {
                    this.missionList.addElement(Mission.fromBytes(bytes));
                }
            }
        }
        Vector vector = new Vector();
        for (int i2 = 0; i2 < this.missionList.size(); i2++) {
            Mission mission = (Mission) this.missionList.elementAt(i2);
            if (mission != null) {
                vector.addElement(mission.name);
            }
        }
        vector.addElement(GameText.getText(4));
        String[] stringArrayByVector = Tool.getStringArrayByVector(vector);
        if (this.missionList.size() <= 0) {
            details = "";
        } else {
            details = ((Mission) this.missionList.elementAt(0)).getDetails(false);
        }
        UIHandler.createAreaMessageWin(details, stringArrayByVector, this.missionList, UIAction.getUIActionInstance(), (byte) 14, null);
    }

    public static void doPetSee(Item item, int i) {
        if (item != null && item.isPetType()) {
            MyPet myPet = new MyPet(null);
            myPet.petItem = item;
            if (MyPet.doPetInfoMsg(myPet, 5, new Object[]{new Integer(i), new Short(item.slotPos)})) {
                UIHandler.createPetInfoUI(myPet, null, (byte) 2);
            }
        }
    }

    public void doGetLuckMoney() {
        Message receiveMsg;
        String str;
        Message message = new Message(13558);
        message.putByte((byte) 2);
        message.putLong(this.luckMoneyID);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            byte b = receiveMsg.getByte();
            int i = receiveMsg.getInt();
            int i2 = receiveMsg.getInt();
            if (b == 1) {
                GameWorld.myPlayer.money1 = i2;
                str = GameText.STR_MONEY1;
            } else if (b == 2) {
                GameWorld.myPlayer.money2 = i2;
                str = GameText.STR_MONEY2;
            } else if (b != 3) {
                str = "";
            } else {
                GameWorld.myPlayer.money3 = i2;
                str = GameText.STR_MONEY3;
            }
            UIHandler.alertMessage(GameText2.STR_CONGRATULATE + i + str);
        }
    }
}
