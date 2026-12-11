package com.hz.core;

import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.main.GameText;
import com.hz.main.GameText2;
import com.hz.main.GameView;
import com.hz.main.MsgHandler;
import com.hz.main.WorldPanel;
import com.hz.net.Message;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.lang.reflect.Array;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class OnLineReWard {
    public static final byte ONLINE_REWARD_STATU_0 = 0;
    public static final byte ONLINE_REWARD_STATU_1 = 1;
    public static final byte ONLINE_REWARD_STATU_2 = 2;
    public static final byte ONLINE_REWARD_STATU_3 = 3;
    private static OnLineReWard instance = null;
    public static boolean isShowIcon = false;
    private Vector OnLineReWardItemList;
    UIHandler OnLineReWardUI;
    private OnLineReWardItem currentReWardItem;
    private long currentTime;
    public int[][] drawXY = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 1, 2);

    private OnLineReWard() {
    }

    public static synchronized OnLineReWard getInstance() {
        if (instance == null) {
            instance = new OnLineReWard();
        }
        return instance;
    }

    public Vector getOnLineReWardItemList() {
        return this.OnLineReWardItemList;
    }

    public void setOnLineReWardItemList(Vector vector) {
        this.OnLineReWardItemList = vector;
    }

    public long getCurrentTime() {
        return this.currentTime;
    }

    public void setCurrentTime(long j) {
        this.currentTime = j;
    }

    public OnLineReWardItem getCurrentReWardItem() {
        return this.currentReWardItem;
    }

    public void setCurrentReWardItem(OnLineReWardItem onLineReWardItem) {
        this.currentReWardItem = onLineReWardItem;
    }

    public void initUI() {
        if (getInstance() == null) {
            return;
        }
        UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(162);
        UIObject.getUIObj(uIHandlerCreateUIFromXML).object = getInstance();
        uIHandlerCreateUIFromXML.setDefaultListener();
        uIHandlerCreateUIFromXML.show();
        UIHandler.updateDatatoOnLineRewardUI(uIHandlerCreateUIFromXML);
        this.OnLineReWardUI = uIHandlerCreateUIFromXML;
        UIHandler.addUI(uIHandlerCreateUIFromXML);
    }

    public void doUpdateTime(Graphics graphics) {
        if (getCurrentReWardItem() == null || getCurrentTime() == 0) {
            return;
        }
        if (getCurrentTime() - System.currentTimeMillis() < 0) {
            UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
        }
        if (cheakReceiveAllRewards()) {
            if (UIHandler.getUIByType(162) == null || UIHandler.getTopUI().getType() != 162) {
                return;
            }
            int[] iArr = this.drawXY[0];
            GameView.drawBorderString(graphics, 0, 16777215, GameText2.STR_ONLINE_REWARD_ALL_UNLOCK, iArr[0], iArr[1], 20);
            return;
        }
        if (getCurrentTime() - System.currentTimeMillis() > 0) {
            if (UIHandler.getUIByType(162) == null || UIHandler.getTopUI().getType() != 162) {
                return;
            }
            String time = getTime(getCurrentTime());
            int[] iArr2 = this.drawXY[0];
            GameView.drawBorderString(graphics, 0, 16777215, time, iArr2[0], iArr2[1], 20);
            return;
        }
        updateCurrentItem();
        UIHandler.updateDatatoOnLineRewardUI(this.OnLineReWardUI);
    }

    public String getTime(long j) {
        String string;
        long jCurrentTimeMillis = j - System.currentTimeMillis();
        if (jCurrentTimeMillis <= 0) {
            return "";
        }
        int i = (int) (jCurrentTimeMillis / Utilities.MILLIS_IN_HOUR);
        if (i <= 0) {
            string = "";
        } else {
            StringBuilder sb = new StringBuilder("");
            sb.append(Utilities.manageString(GameText.STR_HOUR, i + ""));
            string = sb.toString();
        }
        long j2 = jCurrentTimeMillis - (((long) i) * Utilities.MILLIS_IN_HOUR);
        int i2 = (int) (j2 / 60000);
        if (i2 > 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(Utilities.manageString(GameText.STR_MINUTE, i2 + ""));
            string = sb2.toString();
        }
        int i3 = (int) ((j2 - ((long) (i2 * 60000))) / 1000);
        if (i3 <= 0) {
            return string;
        }
        return string + Utilities.manageString(GameText2.STR_SECOND, i3 + "");
    }

    public static void doPushOnLineReWardInfo(Message message) {
        int i;
        UIObject uIObject;
        if (message == null) {
            return;
        }
        boolean z = message.getBoolean();
        isShowIcon = z;
        if (!z) {
            UIHandler.getUIByType(162).close();
            UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
            return;
        }
        boolean z2 = message.getBoolean();
        if (z2) {
            try {
                byte b = message.getByte();
                Vector vector = new Vector();
                for (int i2 = 0; i2 < b; i2++) {
                    Item item = new Item();
                    item.quantity = (short) message.getInt();
                    Item.fromBytesAtts2(item, message);
                    item.durability = item.durMax;
                    long j = message.getLong();
                    byte b2 = message.getByte();
                    long j2 = b2 == 1 ? message.getLong() : 0L;
                    OnLineReWardItem onLineReWardItem = new OnLineReWardItem(item, j, b2, message.getShort());
                    vector.addElement(onLineReWardItem);
                    if (b2 == 1) {
                        getInstance().setCurrentReWardItem(onLineReWardItem);
                        getInstance().setCurrentTime(j2 + System.currentTimeMillis());
                    }
                }
                getInstance().setOnLineReWardItemList(vector);
            } catch (Exception unused) {
            }
            i = 162;
        } else {
            i = 162;
        }
        UIHandler uIByType = UIHandler.getUIByType(i);
        if (uIByType != null && z2 && (uIObject = uIByType.getUIObject()) != null) {
            uIObject.object = getInstance();
            UIHandler.updateDatatoOnLineRewardUI(uIByType);
        }
        UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
    }

    public void doAllGetReward(UIHandler uIHandler) {
        Message receiveMsg;
        if (MsgHandler.waitForRequest(new Message(11168)) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            byte b = receiveMsg.getByte();
            String str = GameText2.STR_ONLINE_REWARD_GET_ITEM_INFO;
            for (int i = 0; i < b; i++) {
                str = str + MsgHandler.processAddItemMsg(receiveMsg, 2);
            }
            UIHandler.updateWorldIconPoint(WorldPanel.gameworldPanelUI);
            UIHandler.updateDatatoOnLineRewardUI(uIHandler);
            UIHandler.alertMessage(str);
        }
    }

    public boolean doShowPrompt() {
        return isShowIcon && getCurrentTime() - System.currentTimeMillis() <= 0;
    }

    public OnLineReWardItem getReWardItemToId(short s) {
        OnLineReWardItem onLineReWardItem = null;
        if (s < 1) {
            return null;
        }
        for (int i = 0; i < getOnLineReWardItemList().size(); i++) {
            OnLineReWardItem onLineReWardItem2 = (OnLineReWardItem) getOnLineReWardItemList().elementAt(i);
            if (onLineReWardItem2 != null && s == onLineReWardItem2.getId()) {
                onLineReWardItem = onLineReWardItem2;
            }
        }
        return onLineReWardItem;
    }

    private void updateCurrentItem() {
        if (getCurrentReWardItem() == null) {
            return;
        }
        short id = getCurrentReWardItem().getId();
        getCurrentReWardItem().setStatu((byte) 2);
        short s = (short) (id + 1);
        OnLineReWardItem reWardItemToId = getReWardItemToId(s);
        if (reWardItemToId == null) {
            return;
        }
        reWardItemToId.setStatu((byte) 1);
        setCurrentReWardItem(reWardItemToId);
        long time = reWardItemToId.getTime();
        if (s > 1) {
            OnLineReWardItem reWardItemToId2 = getReWardItemToId((short) (s - 1));
            if (reWardItemToId2 == null) {
                Tool.debug("OnLineReWard.updateCurrentItem()lastObjData==null");
            }
            time -= reWardItemToId2.getTime();
        }
        setCurrentTime(time + System.currentTimeMillis());
    }

    private boolean cheakReceiveAllRewards() {
        for (int i = 0; i < getOnLineReWardItemList().size(); i++) {
            if (((OnLineReWardItem) getOnLineReWardItemList().elementAt(i)).getStatu() == 1) {
                return false;
            }
        }
        return true;
    }
}
