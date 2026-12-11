package com.hz.core;

import com.hz.common.Tool;
import com.hz.main.GameText2;
import com.hz.main.MsgHandler;
import com.hz.net.Message;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class ChargeActivity {
    public static final byte STATUS_CANNOT_GET = 0;
    public static final byte STATUS_CAN_GET = 1;
    public static final byte STATUS_HAS_GET = 2;
    public static boolean isChargeActivityOpen = false;
    public int chargeTotal;
    public int demand;
    public String desc;
    public Item item;
    public int maxChargeTotal;
    public byte status;
    public Vector vChangeActivityLists;

    public static void doGetChargeActivityLists() {
        Message receiveMsg;
        if (MsgHandler.waitForRequest(new Message(UIHandler.EVENT_ALL_GOOD_BUY)) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            byte b = receiveMsg.getByte();
            Tool.debug("ChargeActivity.doGetChargeActivityLists() rs = " + ((int) b));
            if (b < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            ChargeActivity chargeActivity = new ChargeActivity();
            chargeActivity.chargeTotal = receiveMsg.getInt();
            chargeActivity.maxChargeTotal = receiveMsg.getInt();
            chargeActivity.vChangeActivityLists = new Vector();
            byte b2 = receiveMsg.getByte();
            Tool.debug("ChargeActivity.doGetChargeActivityLists() chargeActivity.chargeTotal = " + chargeActivity.chargeTotal + " , chargeActivity.maxChargeTotal = " + chargeActivity.maxChargeTotal + " , size = " + ((int) b2));
            for (int i = 0; i < b2; i++) {
                ChargeActivity chargeActivity2 = new ChargeActivity();
                chargeActivity2.demand = receiveMsg.getInt();
                Item item = new Item();
                chargeActivity2.item = item;
                try {
                    Item.fromBytesAtts2(item, receiveMsg);
                    chargeActivity2.item.quantity = (short) receiveMsg.getInt();
                    Item item2 = chargeActivity2.item;
                    item2.durability = item2.durMax;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                chargeActivity2.status = receiveMsg.getByte();
                chargeActivity.vChangeActivityLists.addElement(chargeActivity2);
                Tool.debug("ChargeActivity.doGetChargeActivityLists()  , chargeActivitydata.demand = " + chargeActivity2.demand + " , chargeActivitydata.item.name = " + chargeActivity2.item.name + " , chargeActivitydata.item.quantity = " + ((int) chargeActivity2.item.quantity) + " , chargeActivitydata.status = " + ((int) chargeActivity2.status));
            }
            chargeActivity.desc = receiveMsg.getString();
            UIHandler.createChargeActivityUI(chargeActivity);
        }
    }

    public void doGetChargeActivityItem(UIHandler uIHandler, int i, byte b) {
        Message receiveMsg;
        if (uIHandler == null) {
            Tool.debug("ChargeActivity.doGetChargeActivityItem()null == chargeActivity || null == uiHandler");
            return;
        }
        Message message = new Message(UIHandler.EVENT_ALL_GOOD_PUBLISH_ORDER);
        message.putInt(i);
        message.putByte(b);
        Tool.debug("ChargeActivity.doGetChargeActivityItem() itemid = " + i + " ,index= " + ((int) b));
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            byte b2 = receiveMsg.getByte();
            Tool.debug("ChargeActivity.doGetChargeActivityItem() rs = " + ((int) b2));
            if (b2 < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            UIHandler.alertMessage(MsgHandler.processAddItemMsg(receiveMsg, 2));
            ChargeActivity chargeActivity = getChargeActivity(b);
            if (chargeActivity != null) {
                chargeActivity.status = (byte) 2;
                this.vChangeActivityLists.setElementAt(chargeActivity, b);
            }
            UIObject uIObject = uIHandler.getUIObject();
            if (uIObject != null) {
                uIObject.object = this;
                UIHandler.updateDatatoChargeActivityUI(uIHandler);
            }
        }
    }

    public ChargeActivity getChargeActivity(int i) {
        Vector vector = this.vChangeActivityLists;
        if (vector == null || vector.size() < 1 || Tool.isArrayIndexOutOfBounds(i, this.vChangeActivityLists)) {
            return null;
        }
        return (ChargeActivity) this.vChangeActivityLists.elementAt(i);
    }

    public String getStatusText() {
        byte b = this.status;
        if (b == 0) {
            return GameText2.STR_CANNOT_GET;
        }
        if (b != 1) {
            return b != 2 ? "" : "Đã nhận";
        }
        return "Nhận";
    }
}
