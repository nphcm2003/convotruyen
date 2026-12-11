package com.hz.core;

import com.hz.common.Utilities;
import com.hz.main.GameText;
import com.hz.main.GameText2;
import com.hz.main.MsgHandler;
import com.hz.main.WorldPanel;
import com.hz.net.Message;
import com.hz.ui.UIHandler;

/* JADX INFO: loaded from: classes2.dex */
public class OnLineReWardItem {
    private short id;
    private Item item;
    private byte statu;
    private long time;

    public OnLineReWardItem(Item item, long j, byte b, short s) {
        setItem(item);
        setTime(j);
        setStatu(b);
        setId(s);
    }

    public Item getItem() {
        return this.item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public long getTime() {
        return this.time;
    }

    public void setTime(long j) {
        this.time = j;
    }

    public byte getStatu() {
        return this.statu;
    }

    public void setStatu(byte b) {
        this.statu = b;
    }

    public short getId() {
        return this.id;
    }

    public void setId(short s) {
        this.id = s;
    }

    public void doGetReward(UIHandler uIHandler) {
        Message receiveMsg;
        Message message = new Message(UIHandler.EVENT_ALL_ITEM_CHANGE_PRICE);
        message.putShort(this.id);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            UIHandler.alertMessage(GameText2.STR_ONLINE_REWARD_GET_ITEM_INFO + MsgHandler.processAddItemMsg(receiveMsg, 2));
            setStatu((byte) 3);
            UIHandler.updateDatatoOnLineRewardUI(uIHandler);
            UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
        }
    }

    public String getTime(long j) {
        String string;
        int i;
        if (j <= 0) {
            return "";
        }
        int i2 = (int) (j / Utilities.MILLIS_IN_HOUR);
        if (i2 <= 0) {
            string = "";
        } else {
            StringBuilder sb = new StringBuilder("");
            sb.append(Utilities.manageString(GameText.STR_HOUR, i2 + ""));
            string = sb.toString();
        }
        long j2 = j - (((long) i2) * Utilities.MILLIS_IN_HOUR);
        int i3 = (int) (j2 / 60000);
        if (i3 > 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(Utilities.manageString(GameText.STR_MINUTE, i3 + ""));
            string = sb2.toString();
        }
        if ((i2 <= 0 || i3 <= 0) && (i = (int) ((j2 - ((long) (i3 * 60000))) / 1000)) > 0) {
            return string + Utilities.manageString(GameText2.STR_SECOND, i + "");
        }
        return string;
    }
}
