package com.hz.core;

import com.hz.actor.Model;
import com.hz.actor.MyPet;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.gui.GContainer;
import com.hz.gui.GPixelLabel;
import com.hz.main.GameText;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.WorldMessage;
import com.hz.net.Message;
import com.hz.string.PowerString;
import com.hz.ui.UIAction;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.lang.reflect.Array;
import java.util.Vector;
import kotlinx.serialization.json.internal.JsonReaderKt;

/* JADX INFO: loaded from: classes2.dex */
public class Achieve {
    public static final int ACHIEVE_ALL_REWARD = -1;
    public static final int ACHIEVE_CANCEL_TITLE = -1;
    public static final int ACHIEVE_GET_REWARD = 1;
    public static final int ACHIEVE_NO_GET_REWARD = 0;
    public static final int ACHIEVE_TAB_TYPE_1 = 1;
    public static final int ACHIEVE_TAB_TYPE_2 = 2;
    public static final int ACHIEVE_TAB_TYPE_3 = 3;
    public static final int ACHIEVE_TYPE_1 = 1;
    public static final int ACHIEVE_TYPE_2 = 2;
    public static final int ACHIEVE_TYPE_3 = 3;
    public static final int ACHIEVE_TYPE_4 = 4;
    public static final byte PLAYER_TYPE_NORMAL = 1;
    public static final byte PLAYER_TYPE_SHOP = 2;
    public static final byte SEARCH_ALL = 1;
    public static final byte SEARCH_COMPOSE = 2;
    private int bigType;
    private String desc;
    private int exp;
    private int id;
    public boolean isCanGet;
    private boolean isGetReward;
    public boolean isHasItem;
    public boolean isHasPaypet;
    private Item item;
    private int money1;
    private int money2;
    private int money3;
    private String name;
    private int nowCount;
    private int nowPoint;
    private int nowRank;
    private String nowTitle;
    public MyPet payPet;
    private int point;
    public short power1;
    private String simpleDesc;
    public String strGet;
    private String title;
    private Object[][] titleObj;
    public static final int[] ACHIEVE_TYPE = {1, 2, 3, 4};
    public static final String[] ACHIEVE_TYPE_TEXT = {GameText.STR_PERSONAL_GROWTH, GameText.STR_MISSION_ACHIEVE, GameText.STR_HONOUR, "Chung"};
    private int[][] typeObj = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 4, 3);
    public byte playType = 1;
    public byte checkType = 1;
    public boolean isOtherAchieveFirstRequest = true;
    Vector seechieveList = new Vector();
    Vector payVectorList = new Vector();

    public static int getTabTypeByTabEvent(int i) {
        switch (i) {
            case UIHandler.EVENT_ACHIEVE_TAB_1 /* 9207 */:
                return 1;
            case UIHandler.EVENT_ACHIEVE_TAB_2 /* 9208 */:
                return 2;
            case UIHandler.EVENT_ACHIEVE_TAB_3 /* 9209 */:
                return 3;
            default:
                return -1;
        }
    }

    public static int getAchieveType(int i) {
        if (i < 0) {
            return -1;
        }
        int[] iArr = ACHIEVE_TYPE;
        if (i >= iArr.length) {
            return -1;
        }
        return iArr[i];
    }

    public static String getAchieveTypeText(int i) {
        if (i >= 0) {
            String[] strArr = ACHIEVE_TYPE_TEXT;
            if (i >= strArr.length) {
                return JsonReaderKt.NULL;
            }
            return strArr[i];
        }
        return JsonReaderKt.NULL;
    }

    public int getTypeObjData(int i, int i2) {
        if (i >= 0) {
            int[][] iArr = this.typeObj;
            if (i < iArr.length && i2 >= 0) {
                int[] iArr2 = iArr[i];
                if (i2 < iArr2.length) {
                    return iArr2[i2];
                }
            }
        }
        return -1;
    }

    public int getNewAchieveNum(int i) {
        return getTypeObjData(i, 0);
    }

    public String getTypeInfo(int i) {
        StringBuffer stringBuffer = new StringBuffer(GameText.STR_REACH);
        stringBuffer.append(getTypeObjData(i, 1) + "/" + getTypeObjData(i, 2));
        return stringBuffer.toString();
    }

    public String getAchieveDesc() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.name.contains("%")) {
            String[] strArrSplit = Tool.split(this.name, "%");
            StringBuilder sb = new StringBuilder();
            sb.append(Utilities.manageString(GameText.STR_ACHIEVE_NAME, strArrSplit[0] + strArrSplit[1]));
            sb.append("\n");
            stringBuffer.append(sb.toString());
        } else {
            stringBuffer.append(Utilities.manageString(GameText.STR_ACHIEVE_NAME, this.name) + "\n");
        }
        stringBuffer.append(Utilities.manageString("Miêu tả: %U", this.desc) + "\n");
        if (!Tool.isNullText(this.title)) {
            stringBuffer.append(Utilities.manageString(GameText.STR_GET_ACHIEVE, PowerString.makeColorString(this.title, 65280)) + "\n");
        }
        if (this.exp > 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Utilities.manageString(GameText.STR_EXP, this.exp + ""));
            sb2.append("\n");
            stringBuffer.append(sb2.toString());
        }
        if (this.money1 > 0) {
            stringBuffer.append("KNB:" + this.money1 + "\n");
        }
        if (this.money2 > 0) {
            stringBuffer.append(Model.getMoneyText(12) + ":" + this.money2 + "\n");
        }
        if (this.money3 > 0) {
            stringBuffer.append(Model.getMoneyText(13) + ":" + this.money3 + "\n");
        }
        Item item = this.item;
        if (item != null) {
            stringBuffer.append(item.getRewardDesc());
        }
        return stringBuffer.toString();
    }

    public static Achieve doAchieveManageMsg() {
        return doAchieveManageMsg(null);
    }

    public static Achieve doAchieveManageMsg(Achieve achieve) {
        Message receiveMsg;
        if (!MsgHandler.waitForRequest(MsgHandler.createAchieveGetInfo()) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        if (achieve == null) {
            achieve = new Achieve();
        }
        achieve.nowTitle = receiveMsg.getString();
        achieve.nowPoint = receiveMsg.getInt();
        achieve.nowRank = receiveMsg.getShort();
        achieve.nowCount = receiveMsg.getShort();
        for (int i = 0; i < achieve.typeObj.length; i++) {
            int i2 = 0;
            while (true) {
                int[] iArr = achieve.typeObj[i];
                if (i2 < iArr.length) {
                    iArr[i2] = receiveMsg.getShort();
                    i2++;
                }
            }
        }
        achieve.titleObj = null;
        return achieve;
    }

    public static Object[] doAchieveListMsg(Achieve achieve, int i, int i2, int i3) {
        Message receiveMsg;
        if (achieve == null || !MsgHandler.waitForRequest(MsgHandler.createAchieveList(achieve.getBigType(), i, i3, i2)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        int i4 = receiveMsg.getInt();
        short s = receiveMsg.getShort();
        Vector vector = new Vector();
        for (int i5 = 0; i5 < s; i5++) {
            Achieve achieve2 = new Achieve();
            achieve2.id = receiveMsg.getShort();
            achieve2.name = receiveMsg.getString();
            if (receiveMsg.getBoolean()) {
                achieve2.simpleDesc = receiveMsg.getString();
            }
            achieve2.point = receiveMsg.getInt();
            achieve2.title = receiveMsg.getString();
            achieve2.desc = receiveMsg.getString();
            achieve2.exp = receiveMsg.getInt();
            achieve2.money1 = receiveMsg.getInt();
            achieve2.money2 = receiveMsg.getInt();
            achieve2.money3 = receiveMsg.getInt();
            byte b = receiveMsg.getByte();
            if (b != -1) {
                Item item = new Item();
                achieve2.item = item;
                item.name = receiveMsg.getString();
                achieve2.item.bagIcon = receiveMsg.getShort();
                achieve2.item.grade = receiveMsg.getByte();
                achieve2.item.quantity = b;
            }
            vector.addElement(achieve2);
        }
        return new Object[]{vector, new Integer(i4)};
    }

    public static boolean doAchieveGainRewardMsg(Achieve achieve, int i) {
        if (achieve == null) {
            return false;
        }
        if (achieve.isGetReward) {
            UIHandler.alertMessage(GameText.STR_ACHIEVE_GET_REWARD);
            return false;
        }
        boolean zDoAchieveGainRewardMsg = doAchieveGainRewardMsg(achieve.getId(), i);
        if (zDoAchieveGainRewardMsg) {
            achieve.isGetReward = true;
        }
        return zDoAchieveGainRewardMsg;
    }

    public static boolean doAchieveGainRewardMsg(int i, int i2) {
        return MsgHandler.waitForRequest(MsgHandler.createAchieveGainReward(i, i2)) && MsgHandler.getReceiveMsg() != null;
    }

    public void doAchieveChangeTitle(UIHandler uIHandler) {
        if (this.titleObj == null) {
            this.titleObj = doAchieveTitleListMsg(uIHandler);
        }
        doOpenTitleListUI(uIHandler, this.titleObj);
    }

    public static void doOpenTitleListUI(UIHandler uIHandler, Object[][] objArr) {
        GContainer frameContainer;
        if (objArr == null || objArr.length <= 0) {
            UIHandler.alertMessage(GameText.STR_ACHIEVE_NO_TITLE);
            return;
        }
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        vector.addElement(GameText.getText(4));
        vector2.addElement(null);
        vector.addElement(GameText.STR_ACHIEVE_DEL_TITLE);
        vector2.addElement(new Object[]{new Integer(-1)});
        for (int i = 0; i < objArr.length; i++) {
            vector2.addElement(objArr[i]);
            vector.addElement(objArr[i][1]);
        }
        int menuWidth = Utilities.getMenuWidth(Tool.getStringArrayByVector(vector));
        int i2 = menuWidth > 157 ? 157 : menuWidth;
        GPixelLabel gPixelLabel = (GPixelLabel) uIHandler.getGWidgetByEventType(UIHandler.EVENT_ACHIEVE_TITLE);
        UIHandler uIHandlerCreateChoiceMenu2 = UIHandler.createChoiceMenu2(Tool.getStringArrayByVector(vector), vector2, i2, UIAction.getUIActionInstance(), (short) 21, uIHandler);
        if (uIHandlerCreateChoiceMenu2 == null || (frameContainer = uIHandlerCreateChoiceMenu2.getFrameContainer()) == null || gPixelLabel == null) {
            return;
        }
        frameContainer.setPos(gPixelLabel.getXX(), (gPixelLabel.getYY() + gPixelLabel.getH()) - 1);
    }

    public static Object[][] doAchieveTitleListMsg(UIHandler uIHandler) {
        Message receiveMsg;
        if (!MsgHandler.waitForRequest(MsgHandler.createAchieveTitleList()) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        byte b = receiveMsg.getByte();
        Object[][] objArr = (Object[][]) Array.newInstance((Class<?>) Object.class, b, 3);
        for (int i = 0; i < b; i++) {
            objArr[i][0] = new Integer(receiveMsg.getShort());
            objArr[i][1] = receiveMsg.getString();
            byte b2 = receiveMsg.getByte();
            Vector vector = new Vector();
            for (int i2 = 0; i2 < b2; i2++) {
                vector.add(new TitleInfo(Short.valueOf(Tool.byte2short(receiveMsg.getByte())), Short.valueOf(receiveMsg.getShort())));
            }
            objArr[i][2] = vector;
        }
        return objArr;
    }

    public static boolean doAchieveUseTitleMsg(Object[] objArr) {
        Player player;
        String str;
        Message receiveMsg;
        if (objArr == null || (player = GameWorld.myPlayer) == null) {
            return false;
        }
        int iIntValue = ((Integer) objArr[0]).intValue();
        if (iIntValue == -1) {
            str = GameText.STR_ACHIEVE_DEL_TITLE_ASK;
        } else {
            String str2 = (String) objArr[1];
            Vector vector = (Vector) objArr[2];
            String str3 = "";
            for (int i = 0; i < vector.size(); i++) {
                if (((TitleInfo) vector.elementAt(i)).getPower().shortValue() > 0) {
                    str3 = str3 + PowerString.makeColorString(Define.getPowerDesc(((TitleInfo) vector.elementAt(i)).getPower().shortValue(), ((TitleInfo) vector.elementAt(i)).getPowervalue().shortValue()), 65280) + "\n";
                }
            }
            str = str3 + Utilities.manageString(GameText.STR_ACHIEVE_USE_TITLE_ASK, PowerString.makeColorString(str2, 16776960));
        }
        if (UIHandler.waitForTwiceSureUI(GameText.STR_ACHIEVE_USE_TITLE_TITLE, str, 3) == 20 || !MsgHandler.waitForRequest(MsgHandler.createAchieveUseTitle(iIntValue)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        String string = receiveMsg.getString();
        byte b = receiveMsg.getByte();
        Vector<TitleInfo> vector2 = new Vector<>();
        for (int i2 = 0; i2 < b; i2++) {
            vector2.add(new TitleInfo(Short.valueOf(receiveMsg.getShort()), Short.valueOf(receiveMsg.getShort())));
        }
        player.titleInfos = vector2;
        player.setTitle(string);
        UIHandler.updateWorldPlayerInfoUI();
        return true;
    }

    public static void doEventAchieveList(int i, Achieve achieve, UIHandler uIHandler) {
        if (uIHandler == null || uIHandler.getObj() == null) {
            return;
        }
        UIObject uIObject = (UIObject) uIHandler.getObj();
        if (i == 9202) {
            if (uIObject.intValue1 == 1 && doAchieveGainRewardMsg(-1, uIObject.intValue3)) {
                uIObject.intValue2 = 1;
                uIObject.setMultpleNoLoad(3);
                uIObject.doResetPageData();
                return;
            }
            return;
        }
        if (i == 9203) {
            if (achieve != null) {
                UIHandler.alertMessage(GameText.STR_ACHIEVE_LIST_TITLE, achieve.getAchieveDesc(), 6, true);
            }
        } else {
            if (i == 9206) {
                if (uIObject.intValue1 == 1 && achieve != null && doAchieveGainRewardMsg(achieve, uIObject.intValue3)) {
                    uIObject.intValue2 = 1;
                    uIObject.setMultpleNoLoad(3);
                    uIObject.doRequestPageUpdate();
                    return;
                }
                return;
            }
            UIAction.doMenuButton(uIHandler, i, null);
        }
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getName() {
        if (isGetReward()) {
            return this.name + "(Đã đạt)";
        }
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getSimpleDesc() {
        if (Tool.isNullText(this.simpleDesc)) {
            return this.desc;
        }
        return this.simpleDesc;
    }

    public void setSimpleDesc(String str) {
        this.simpleDesc = str;
    }

    public int getPoint() {
        return this.point;
    }

    public void setPoint(int i) {
        this.point = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getDesc() {
        return this.desc;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public int getExp() {
        return this.exp;
    }

    public void setExp(int i) {
        this.exp = i;
    }

    public int getMoney1() {
        return this.money1;
    }

    public void setMoney1(int i) {
        this.money1 = i;
    }

    public int getMoney2() {
        return this.money2;
    }

    public void setMoney2(int i) {
        this.money2 = i;
    }

    public int getMoney3() {
        return this.money3;
    }

    public void setMoney3(int i) {
        this.money3 = i;
    }

    public Item getItem() {
        return this.item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public String getNowTitle() {
        if (Tool.isNullText(this.nowTitle)) {
            return "<Chọn danh hiệu>";
        }
        return this.nowTitle;
    }

    public void setNowTitle(String str) {
        this.nowTitle = str;
    }

    public int getNowPoint() {
        return this.nowPoint;
    }

    public void setNowPoint(int i) {
        this.nowPoint = i;
    }

    public String getNowRankStr() {
        if (this.nowRank == -1) {
            return GameText.STR_ACHIEVE_NO_RANK;
        }
        return this.nowRank + "";
    }

    public void setNowRank(int i) {
        this.nowRank = i;
    }

    public int getNowCount() {
        return this.nowCount;
    }

    public void setNowCount(int i) {
        this.nowCount = i;
    }

    public int getBigType() {
        return this.bigType;
    }

    public void setBigType(int i) {
        this.bigType = i;
    }

    public boolean isGetReward() {
        return this.isGetReward;
    }

    public byte getPlayType() {
        return this.playType;
    }

    public void setPlayType(byte b) {
        this.playType = b;
    }

    public byte getCheckType() {
        return this.checkType;
    }

    public void setCheckType(byte b) {
        this.checkType = b;
    }

    public static Object[] doSeeAchieveListMsg(Achieve achieve, int i, int i2) {
        Message receiveMsg;
        if (achieve == null || !MsgHandler.waitForRequest(createSeeAchieveList(achieve.id, achieve.playType, achieve.checkType, i, i2)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        int i3 = receiveMsg.getInt();
        if (i3 < 0) {
            WorldMessage.addPromptMsg(receiveMsg.getString());
            return null;
        }
        short s = receiveMsg.getShort();
        achieve.seechieveList = new Vector();
        for (int i4 = 0; i4 < s; i4++) {
            Achieve achieveFromBytesToSeeAchieveList = fromBytesToSeeAchieveList(receiveMsg);
            if (achieveFromBytesToSeeAchieveList != null) {
                achieve.seechieveList.addElement(achieveFromBytesToSeeAchieveList);
            }
        }
        return new Object[]{achieve.seechieveList, new Integer(i3)};
    }

    public static Message createSeeAchieveList(int i, int i2, int i3, int i4, int i5) {
        Message message = new Message(11050);
        message.putInt(i);
        message.putByte((byte) i2);
        message.putByte((byte) i3);
        message.putInt(i5);
        message.putShort((short) i4);
        return message;
    }

    public static Achieve fromBytesToSeeAchieveList(Message message) {
        if (message == null) {
            return null;
        }
        Achieve achieve = new Achieve();
        achieve.name = message.getString();
        achieve.point = message.getInt();
        achieve.simpleDesc = message.getString();
        return achieve;
    }

    public Achieve getSeeAchieveInfoData(int i) {
        Vector vector = this.seechieveList;
        if (vector == null || vector.isEmpty() || Tool.isArrayIndexOutOfBounds(i, this.seechieveList)) {
            return null;
        }
        return (Achieve) this.seechieveList.elementAt(i);
    }

    public static Object[] doPayAchieveList(Achieve achieve, int i, int i2) {
        Message receiveMsg;
        if (achieve == null) {
            return null;
        }
        Message message = new Message(UIHandler.EVENT_ALL_MAIL_PICK);
        message.putInt(i2);
        message.putShort((short) i);
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        int i3 = receiveMsg.getInt();
        if (i3 < 0) {
            UIHandler.alertMessage(receiveMsg.getString());
            return null;
        }
        short s = receiveMsg.getShort();
        achieve.payVectorList = new Vector();
        for (int i4 = 0; i4 < s; i4++) {
            Achieve achieveFromBytesToPayAchieveList = fromBytesToPayAchieveList(receiveMsg);
            if (achieveFromBytesToPayAchieveList != null) {
                achieve.payVectorList.addElement(achieveFromBytesToPayAchieveList);
            }
        }
        return new Object[]{achieve.payVectorList, new Integer(i3)};
    }

    public static Achieve fromBytesToPayAchieveList(Message message) {
        if (message == null) {
            return null;
        }
        Achieve achieve = new Achieve();
        boolean z = message.getBoolean();
        achieve.isHasItem = z;
        if (z) {
            achieve.power1 = message.getShort();
            try {
                Item item = new Item();
                achieve.item = item;
                Item.fromBytesAtts2(item, message);
                achieve.item.quantity = message.getShort();
                Item item2 = achieve.item;
                item2.durability = item2.durMax;
            } catch (Exception unused) {
            }
            if (achieve.power1 == 109) {
                boolean z2 = message.getBoolean();
                achieve.isHasPaypet = z2;
                if (z2) {
                    achieve.payPet = MyPet.fromBytesInfo(message, GameWorld.myPlayer);
                }
            }
        }
        achieve.strGet = message.getString();
        achieve.id = message.getShort();
        achieve.bigType = message.getByte();
        achieve.name = message.getString();
        achieve.point = message.getInt();
        achieve.title = message.getString();
        achieve.desc = message.getString();
        achieve.exp = message.getInt();
        achieve.money1 = message.getInt();
        achieve.money2 = message.getInt();
        achieve.money3 = message.getInt();
        achieve.isCanGet = message.getBoolean();
        return achieve;
    }

    public Achieve doGetPayAchieve(int i) {
        Vector vector = this.payVectorList;
        if (vector == null || vector.isEmpty() || Tool.isArrayIndexOutOfBounds(i, this.payVectorList)) {
            return null;
        }
        return (Achieve) this.payVectorList.elementAt(i);
    }

    public void doSeePayAchieveItem(UIHandler uIHandler, boolean z) {
        String desc;
        Item item;
        MyPet myPet;
        if (uIHandler == null) {
            return;
        }
        if (this.isHasPaypet && (myPet = this.payPet) != null) {
            desc = myPet.getDescribe();
        } else if (this.isHasItem && (item = this.item) != null) {
            desc = item.getDesc(null);
        } else {
            desc = "";
        }
        if (z) {
            UIHandler.alertMessage(desc);
            return;
        }
        String achieveDesc = getAchieveDesc();
        Vector vector = new Vector();
        if (this.isCanGet) {
            vector.addElement(GameText.getText(67));
        } else {
            vector.addElement(GameText.STR_PAY_DESCRIBE_IN_RECHARGE);
        }
        vector.addElement(GameText.getText(4));
        UIHandler.createAreaMessageWin(achieveDesc, Tool.getStringArrayByVector(vector), this, UIAction.getUIActionInstance(), (byte) 51, uIHandler);
    }

    public static void doSeePayAchieveItemSelect(UIHandler uIHandler, Achieve achieve) {
        UIObject uIObject;
        if (uIHandler == null || achieve == null || !doAchieveGainRewardMsg(achieve.id, achieve.bigType) || (uIObject = uIHandler.getUIObject()) == null) {
            return;
        }
        uIObject.getPageData();
    }
}
