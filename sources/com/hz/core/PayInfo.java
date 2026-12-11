package com.hz.core;

import androidx.exifinterface.media.ExifInterface;
import com.hz.common.Tool;
import com.hz.main.GameForm;
import com.hz.main.GameText;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.ServerInfo;
import com.hz.net.Message;
import com.hz.string.PowerString;
import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;
import com.lori.app.PipActivity;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class PayInfo {
    public static final byte CHARGE_DEFINE_TYPE_TENCENT_NEWPLAT = 23;
    public static final byte CHARGE_DEFINE_TYPE_TENCENT_QB = 6;
    public static final byte CHARGE_DEFINE_TYPE_TENCENT_QB_SELF = 7;
    public static final byte CHARGE_DEFINE_TYPE_TENCENT_QK = 8;
    public static final byte CHARGE_DEFINE_TYPE_TENCENT_SMS = 10;
    public static final byte CHARGE_DEFINE_TYPE_TENCENT_SZ = 9;
    public static final byte CHARGE_TYPE_91 = 5;
    public static final byte CHARGE_TYPE_BANK = 3;
    public static final byte CHARGE_TYPE_CARD = 1;
    public static final byte CHARGE_TYPE_CGAME_YN = 119;
    public static final byte CHARGE_TYPE_CGAME_YN_ORDER = 118;
    public static final byte CHARGE_TYPE_CGAME_YN_ORDER_NEW = 123;
    public static final byte CHARGE_TYPE_GFAN = 6;
    public static final byte CHARGE_TYPE_GOOGLEPLAY = 56;
    public static final byte CHARGE_TYPE_QIHOO = 19;
    public static final byte CHARGE_TYPE_TENCENT = 4;
    public static final byte CHARGE_TYPE_UC_ANDRIOD = 8;
    public static final byte CHARGE_TYPE_UC_JAVA = 7;
    public static final byte CHARGE_TYPE_YUENAN_GOOGLE = 80;
    public static final byte CHARGE_TYPE_ZHIFUBAO = 2;
    public static boolean isMo9AutoPayOpen = false;
    public static String nopenType;
    String aliInfo;
    String aliURL;
    Vector billList;
    String defineId;
    String gameMoney1;
    int id;
    String info;
    public boolean isNew;
    public int isValid;
    Vector itemlist;
    int money;
    int money1;
    int money2;
    Hashtable needht;
    Hashtable nowht;
    String openType;
    public int processId;
    String remark;
    String title;
    String type;
    byte opeType = 1;
    String linkId = "";

    public int getBackgroundToMonry(int i) {
        if (i <= 100) {
            return 0;
        }
        if (101 <= i && i <= 400) {
            return 1;
        }
        if (401 > i || i > 700) {
            return (701 > i || i > 2000) ? 4 : 3;
        }
        return 2;
    }

    public int getIndexToPay(int i) {
        if (i <= 1499) {
            return 0;
        }
        if (i >= 1500 && i <= 2499) {
            return 1;
        }
        if (i < 2500 || i > 14999) {
            return i >= 15000 ? 3 : -1;
        }
        return 2;
    }

    private PayInfo() {
    }

    public static PayInfo getNewOnlyInstance(PayInfo payInfo, boolean z, boolean z2) {
        Message receiveMsg;
        if (payInfo == null && !z) {
            return null;
        }
        Message message = new Message(UIDefine.EVENT_MILESTONE_FRAME);
        if (payInfo == null && z) {
            message.putInt(z2 ? 2 : 1);
            message.putInt(2);
            message.putString("clientType");
            message.putString(ExifInterface.GPS_MEASUREMENT_2D);
            message.putString("version");
            message.putString("360080");
        } else {
            message.putInt(payInfo.processId);
            Hashtable hashtable = payInfo.needht;
            message.putInt((hashtable != null ? hashtable.size() : 0) + 3);
            Hashtable hashtable2 = payInfo.needht;
            if (hashtable2 != null && hashtable2.size() > 0) {
                Enumeration enumerationKeys = payInfo.needht.keys();
                while (enumerationKeys.hasMoreElements()) {
                    String str = (String) enumerationKeys.nextElement();
                    String str2 = (String) payInfo.needht.get(str);
                    message.putString(str);
                    message.putString(str2);
                }
            }
            message.putString("channelType");
            message.putString(((int) payInfo.opeType) + "");
            message.putString("clientType");
            message.putString(ExifInterface.GPS_MEASUREMENT_2D);
            message.putString("money");
            message.putString(payInfo.money + "");
        }
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        if (payInfo == null) {
            payInfo = new PayInfo();
        }
        payInfo.isNew = z2;
        int i = receiveMsg.getInt();
        int i2 = receiveMsg.getInt();
        Tool.debug("PayInfo.getNewOnlyInstance() rs= " + i + " ,allsize= " + i2);
        payInfo.billList = new Vector();
        for (int i3 = 0; i3 < i2; i3++) {
            PayInfo payInfo2 = new PayInfo();
            int i4 = receiveMsg.getInt();
            for (int i5 = 0; i5 < i4; i5++) {
                String string = receiveMsg.getString();
                String string2 = receiveMsg.getString();
                if (Tool.isNullText(string) || Tool.isNullText(string2)) {
                    System.out.println("continue;");
                } else if (string.equals("openType")) {
                    payInfo2.opeType = (byte) Tool.parseInt(string2);
                } else if (string.equals("defineId")) {
                    payInfo2.id = Tool.parseInt(string2);
                } else if (string.equals("title")) {
                    payInfo2.title = string2;
                } else if (string.equals("info")) {
                    payInfo2.info = string2;
                } else if (string.equals("money")) {
                    payInfo2.money = Tool.parseInt(string2);
                } else if (string.equals("gameMoney1")) {
                    payInfo2.money1 = Tool.parseInt(string2);
                } else if (string.equals("gameMoney2")) {
                    payInfo2.money2 = Tool.parseInt(string2);
                } else if (string.equals("remark")) {
                    payInfo2.remark = string2;
                } else if (string.equals("processId")) {
                    payInfo2.processId = Tool.parseInt(string2);
                } else if (string.equals("isValid")) {
                    payInfo2.isValid = Tool.parseInt(string2);
                }
            }
            payInfo.billList.addElement(payInfo2);
        }
        payInfo.processId = receiveMsg.getInt();
        int i6 = receiveMsg.getInt();
        Hashtable hashtable3 = new Hashtable();
        for (int i7 = 0; i7 < i6; i7++) {
            String string3 = receiveMsg.getString();
            String string4 = receiveMsg.getString();
            if (!Tool.isNullText(string3) && !Tool.isNullText(string4)) {
                hashtable3.put(string3, string4);
            }
        }
        for (int i8 = 0; i8 < payInfo.billList.size(); i8++) {
            PayInfo payInfo3 = (PayInfo) payInfo.billList.elementAt(i8);
            if (payInfo3 != null) {
                payInfo3.needht = new Hashtable();
                if (hashtable3.size() > 0) {
                    Enumeration enumerationKeys2 = hashtable3.keys();
                    while (enumerationKeys2.hasMoreElements()) {
                        String str3 = (String) enumerationKeys2.nextElement();
                        String str4 = (String) hashtable3.get(str3);
                        if (!Tool.isNullText(str3) && !Tool.isNullText(str4)) {
                            payInfo3.needht.put(str3, str4);
                        }
                    }
                }
            }
        }
        return payInfo;
    }

    public static PayInfo getOnlyInstance() {
        Message receiveMsg;
        if (!MsgHandler.waitForRequest(MsgHandler.createPayInfoList()) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        PayInfo payInfo = new PayInfo();
        payInfo.billList = new Vector();
        receiveMsg.getInt();
        int i = receiveMsg.getInt();
        for (int i2 = 0; i2 < i; i2++) {
            payInfo.billList.addElement(fromBytes(receiveMsg));
        }
        return payInfo;
    }

    public String getPayListInfo() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.billList != null) {
            for (int i = 0; i < this.billList.size(); i++) {
                PayInfo payInfo = (PayInfo) this.billList.elementAt(i);
                if (payInfo != null) {
                    stringBuffer.append(payInfo.title);
                    stringBuffer.append("：");
                    stringBuffer.append(PowerString.makeColorString(payInfo.info, 16776960));
                    stringBuffer.append("\n");
                }
            }
        }
        return stringBuffer.toString();
    }

    public boolean doMenuAction() {
        Tool.debug("PayInfo.doMenuAction() opeType = " + ((int) this.opeType));
        byte b = this.opeType;
        if (b == 1) {
            return doCGAMEBillingAction(this.processId);
        }
        if (b == 2) {
            return doZhiFuBaoAction();
        }
        if (b == 3) {
            UIHandler.alertMessage(GameText.STR_TODO);
        } else if (b == 56) {
            doGoogleplay(this.remark);
        } else if (b == 80) {
            doPayBill();
        } else if (b == 123) {
            doCGAMEAction2("", this.type);
        } else if (b == 118) {
            doCGAMEAction("", this.type);
        } else if (b == 119) {
            return doCGAMEBillingAction2(this.processId, this.type);
        }
        return true;
    }

    public Message doPayPutMsg() {
        Message message = new Message(17002);
        message.putInt(GameWorld.CP_ID);
        message.putInt(this.opeType);
        message.putInt(2);
        message.putString("defineId");
        message.putString(this.id + "");
        message.putString("money");
        message.putString(this.money + "");
        return message;
    }

    public boolean doPayBill() {
        Message receiveMsg;
        Message messageDoPayPutMsg = doPayPutMsg();
        if (messageDoPayPutMsg == null || !MsgHandler.waitForRequest(messageDoPayPutMsg) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        if (receiveMsg.getInt() < 0) {
            UIHandler.alertMessage(receiveMsg.getString());
            return false;
        }
        String string = receiveMsg.getString();
        receiveMsg.getInt();
        int i = receiveMsg.getInt();
        JSONObject jSONObject = new JSONObject();
        for (int i2 = 0; i2 < i; i2++) {
            try {
                jSONObject.put(receiveMsg.getString(), receiveMsg.getString());
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        Tool.debug("google充值");
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("roleID", GameWorld.myPlayer.getId());
            jSONObject2.put("roleName", GameWorld.myPlayer.getName());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        PipActivity.DEFAULT_ACTIVITY.cmnManager.Payment(PipActivity.context, this.remark, string, ((int) ServerInfo.lastLoginLineId) + "", jSONObject2.toString());
        return true;
    }

    public boolean doBillAction() {
        Message receiveMsg;
        Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createBillForm(this.title, this.remark));
        if (messageWaitForGameForm == null) {
            return false;
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createPayInfoBill(this.id, messageWaitForGameForm.getString(), messageWaitForGameForm.getString())) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        UIHandler.alertMessage(receiveMsg.getString());
        return true;
    }

    public static PayInfo fromCGAMEBillingBytes(Message message, String str) {
        PayInfo payInfo = new PayInfo();
        Hashtable hashtable = new Hashtable();
        int i = message.getInt();
        for (int i2 = 0; i2 < i; i2++) {
            hashtable.put(message.getString(), message.getString());
        }
        payInfo.defineId = (String) hashtable.get("defineId");
        payInfo.processId = Integer.parseInt((String) hashtable.get("processId"));
        payInfo.type = str;
        payInfo.isValid = Integer.parseInt((String) hashtable.get("isValid"));
        payInfo.title = (String) hashtable.get("title");
        payInfo.remark = (String) hashtable.get("remark");
        payInfo.gameMoney1 = (String) hashtable.get("gameMoney1");
        payInfo.money = Integer.parseInt((String) hashtable.get("money"));
        String str2 = (String) hashtable.get("openType");
        payInfo.openType = str2;
        if (Integer.parseInt(str2) == 56) {
            payInfo.opeType = (byte) 56;
        } else {
            payInfo.opeType = (byte) 118;
        }
        payInfo.info = (String) hashtable.get("info");
        return payInfo;
    }

    public static PayInfo fromBytes(Message message) {
        PayInfo payInfo = new PayInfo();
        Hashtable hashtable = new Hashtable();
        int i = message.getInt();
        for (int i2 = 0; i2 < i; i2++) {
            hashtable.put(message.getString(), message.getString());
        }
        payInfo.title = (String) hashtable.get("title");
        payInfo.type = (String) hashtable.get("type");
        payInfo.processId = Integer.parseInt((String) hashtable.get("processId"));
        payInfo.openType = (String) hashtable.get("openType");
        payInfo.info = (String) hashtable.get("info");
        payInfo.id = Integer.parseInt((String) hashtable.get("defineId"));
        payInfo.money = Integer.parseInt((String) hashtable.get("money"));
        payInfo.remark = (String) hashtable.get("remark");
        if (Integer.parseInt(payInfo.openType) == 56) {
            payInfo.opeType = (byte) 119;
        } else {
            payInfo.opeType = Byte.parseByte(payInfo.openType);
        }
        nopenType = payInfo.openType;
        return payInfo;
    }

    public boolean doCGAMEAction(String str, String str2) {
        Message receiveMsg;
        Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createBillForm(str, this.title, this.remark));
        if (messageWaitForGameForm == null || !MsgHandler.waitForRequest(MsgHandler.createCGAMEInGame(messageWaitForGameForm.getString(), messageWaitForGameForm.getString(), this.defineId, str2, nopenType)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        int i = receiveMsg.getInt();
        String string = receiveMsg.getString();
        if (i == 0) {
            return true;
        }
        UIHandler.alertMessage(string);
        return true;
    }

    public boolean doCGAMEAction2(String str, String str2) {
        Message receiveMsg;
        boolean zWaitForRequest = MsgHandler.waitForRequest(MsgHandler.createCGAMEInGame("", "", this.defineId, str2, this.openType));
        if (!zWaitForRequest || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        int i = receiveMsg.getInt();
        System.out.println(" result = " + i);
        String string = receiveMsg.getString();
        if (i != 0) {
            UIHandler.alertMessage(string);
            return false;
        }
        System.out.println("*******" + receiveMsg.getInt());
        int i2 = receiveMsg.getInt();
        Hashtable hashtable = new Hashtable();
        for (int i3 = 0; i3 < i2; i3++) {
            hashtable.put(receiveMsg.getString(), receiveMsg.getString());
        }
        String str3 = (String) hashtable.get("url");
        System.out.println("***********payURL=" + str3);
        Tool.platformRequest(str3);
        return true;
    }

    public boolean doCGAMEBillingAction(int i) {
        Message receiveMsg;
        if (!MsgHandler.waitForRequest(MsgHandler.createCGAMEBilling(i)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        PayInfo payInfo = new PayInfo();
        payInfo.billList = new Vector();
        receiveMsg.getInt();
        int i2 = receiveMsg.getInt();
        String[] strArr = new String[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            payInfo.billList.addElement(fromBytes(receiveMsg));
            strArr[i3] = payInfo.type;
        }
        System.out.println(strArr);
        UIHandler.createGooglePayInfoListUI(payInfo);
        return true;
    }

    public boolean doCGAMEBillingAction2(int i, String str) {
        Message receiveMsg;
        if (!MsgHandler.waitForRequest(MsgHandler.createCGAMEBilling(i)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        PayInfo payInfo = new PayInfo();
        payInfo.billList = new Vector();
        receiveMsg.getInt();
        int i2 = receiveMsg.getInt();
        for (int i3 = 0; i3 < i2; i3++) {
            payInfo.id = i3;
            payInfo.billList.addElement(fromCGAMEBillingBytes(receiveMsg, str));
        }
        UIHandler.createGooglePayInfoListUI(payInfo);
        return true;
    }

    public void doGoogleplay(String str) {
        Tool.debug("调用了谷歌支付方法" + str);
    }

    public boolean doZhiFuBaoAction() {
        Message receiveMsg;
        UIHandler.alertMessage(this.aliInfo);
        if (!MsgHandler.waitForRequest(MsgHandler.createPayInfoZhiFuBao(this.id)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        Tool.platformRequest(receiveMsg.getString());
        return true;
    }

    public Vector getBillList() {
        return this.billList;
    }

    public String getTitle() {
        return this.title;
    }

    public String getInfo() {
        return this.info;
    }

    public int getMoney() {
        return this.money;
    }

    public int getMoney1() {
        return this.money1;
    }

    public int getMoney2() {
        return this.money2;
    }

    public Vector getItemlist() {
        return this.itemlist;
    }

    public Vector sortmoneylist(Vector vector) {
        if (vector.size() <= 0) {
            return null;
        }
        new Vector();
        Vector vector2 = new Vector();
        while (true) {
            if (vector.size() > 1) {
                PayInfo payInfo = (PayInfo) vector.elementAt(0);
                for (int i = 1; i < vector.size(); i++) {
                    PayInfo payInfo2 = (PayInfo) vector.elementAt(i);
                    if (payInfo.getMoney() > payInfo2.getMoney()) {
                        payInfo = payInfo2;
                    }
                }
                vector2.addElement(payInfo);
                vector.removeElement(payInfo);
            } else {
                vector2.addElement((PayInfo) vector.elementAt(0));
                return vector2;
            }
        }
    }

    public boolean isHasItem() {
        Vector vector = this.itemlist;
        return vector != null && vector.size() > 0;
    }

    public int[][] getPayTypeBackground(int i) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int i2 = i % 4;
        if (i2 == -1) {
            iArr = new int[]{771, 18, 12, 0, 0, -1, 771, 17, 0, 0, 0, 0, 771, 20, 231, 0, 0, 0};
            iArr2 = new int[]{771, 35, 12, 0, 0, -1, 771, 34, 0, 0, 0, 0, 771, 37, 231, 0, 0, 0};
        } else {
            if (i2 == 0) {
                iArr3 = new int[]{715, 15, 12, 0, 0, -1, 715, 14, 0, 0, 0, 0, 715, 17, 209, 0, 0, 0};
                iArr2 = new int[]{715, 15, 12, 0, 0, -1, 715, 14, 0, 0, 0, 0, 715, 17, 209, 0, 0, 0, 715, 27, 12, 0, 0, -1, 715, 26, 0, 0, 0, 0, 715, 29, 209, 0, 0, 0};
            } else if (i2 == 1) {
                iArr = new int[]{715, 11, 12, 0, 0, -1, 715, 10, 0, 0, 0, 0, 715, 13, 209, 0, 0, 0};
                iArr2 = new int[]{715, 11, 12, 0, 0, -1, 715, 10, 0, 0, 0, 0, 715, 13, 209, 0, 0, 0, 715, 27, 12, 0, 0, -1, 715, 26, 0, 0, 0, 0, 715, 29, 209, 0, 0, 0};
            } else if (i2 == 2) {
                iArr = new int[]{715, 19, 12, 0, 0, -1, 715, 18, 0, 0, 0, 0, 715, 21, 209, 0, 0, 0};
                iArr2 = new int[]{715, 19, 12, 0, 0, -1, 715, 18, 0, 0, 0, 0, 715, 21, 209, 0, 0, 0, 715, 27, 12, 0, 0, -1, 715, 26, 0, 0, 0, 0, 715, 29, 209, 0, 0, 0};
            } else if (i2 != 3) {
                iArr3 = null;
                iArr2 = null;
            } else {
                iArr3 = new int[]{715, 23, 12, 0, 0, -1, 715, 22, 0, 0, 0, 0, 715, 25, 209, 0, 0, 0};
                iArr2 = new int[]{715, 23, 12, 0, 0, -1, 715, 22, 0, 0, 0, 0, 715, 25, 209, 0, 0, 0, 715, 27, 12, 0, 0, -1, 715, 26, 0, 0, 0, 0, 715, 29, 209, 0, 0, 0};
            }
            return new int[][]{iArr3, iArr2};
        }
        iArr3 = iArr;
        return new int[][]{iArr3, iArr2};
    }
}
