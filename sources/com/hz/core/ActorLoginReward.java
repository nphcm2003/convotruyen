package com.hz.core;

import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.main.GameText;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.net.Message;
import com.hz.ui.UIAction;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class ActorLoginReward {
    public Vector actorLoginRewardList;
    public boolean isAcquire;
    public boolean isGet;
    public Vector itemList;
    public int reqDay;
    public int reqLevel;
    public int rewItemSize;
    public int rewardmoney2;
    public int rewardmoney3;
    public int sumDay;

    public static ActorLoginReward doActorLoginRewardList() {
        Message receiveMsg;
        if (!MsgHandler.waitForRequest(new Message(11071)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        ActorLoginReward actorLoginReward = new ActorLoginReward();
        if (receiveMsg.getShort() < 0) {
            UIHandler.alertMessage(receiveMsg.getString());
            return null;
        }
        if (receiveMsg.getInt() > 0) {
            actorLoginReward.sumDay = receiveMsg.getInt();
            byte b = receiveMsg.getByte();
            actorLoginReward.actorLoginRewardList = new Vector();
            for (int i = 0; i < b; i++) {
                ActorLoginReward actorLoginRewardFromBytes = fromBytes(receiveMsg);
                if (actorLoginRewardFromBytes != null) {
                    actorLoginReward.actorLoginRewardList.addElement(actorLoginRewardFromBytes);
                }
            }
        }
        return actorLoginReward;
    }

    public static ActorLoginReward fromBytes(Message message) {
        Item itemFromBytesLogicRewardItem;
        if (message == null) {
            return null;
        }
        ActorLoginReward actorLoginReward = new ActorLoginReward();
        byte b = message.getByte();
        int i = message.getInt();
        boolean z = message.getBoolean();
        boolean z2 = message.getBoolean();
        actorLoginReward.reqLevel = b;
        actorLoginReward.reqDay = i;
        actorLoginReward.isGet = z;
        actorLoginReward.isAcquire = z2;
        byte b2 = message.getByte();
        actorLoginReward.itemList = new Vector();
        actorLoginReward.rewItemSize = b2;
        if (b2 > 0) {
            for (int i2 = 0; i2 < b2; i2++) {
                if (message.getBoolean() && (itemFromBytesLogicRewardItem = fromBytesLogicRewardItem(message)) != null) {
                    actorLoginReward.itemList.addElement(itemFromBytesLogicRewardItem);
                }
            }
        } else {
            int i3 = message.getInt();
            int i4 = message.getInt();
            actorLoginReward.rewardmoney2 = i3;
            actorLoginReward.rewardmoney3 = i4;
        }
        return actorLoginReward;
    }

    public static Item fromBytesLogicRewardItem(Message message) {
        if (message == null) {
            return null;
        }
        Item item = new Item();
        try {
            Item.fromBytesAtts2(item, message);
            item.durability = item.durMax;
        } catch (Exception unused) {
        }
        item.quantity = message.getShort();
        return item;
    }

    public String getInfo() {
        String str = "";
        for (int i = 0; i < this.itemList.size(); i++) {
            str = str + ((Item) this.itemList.elementAt(i)).getRewardDesc();
        }
        if (this.itemList.size() <= 0) {
            if (this.rewardmoney2 > 0) {
                str = str + this.rewardmoney2 + GameText.STR_MONEY2;
            }
            if (this.rewardmoney3 > 0) {
                str = str + this.rewardmoney3 + GameText.STR_MONEY3;
            }
        }
        String strManageString = Utilities.manageString(GameText.STR_ACTOR_LOGIN_REWARD_INFO, new String[]{this.reqLevel + "", this.reqDay + "", str});
        if (!this.isAcquire) {
            return strManageString;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(strManageString);
        sb.append("\n");
        sb.append(Utilities.manageString(GameText.getText(211), this.reqDay + ""));
        sb.append(GameText.STR_ACTOR_LOGIN_REWARD_HAS_GET);
        return sb.toString();
    }

    public static void doActorLoginRewardGet(UIHandler uIHandler, ActorLoginReward actorLoginReward) {
        Player player;
        Message receiveMsg;
        if (uIHandler == null || actorLoginReward == null || (player = GameWorld.myPlayer) == null) {
            return;
        }
        Message message = new Message(11073);
        message.putInt(actorLoginReward.reqDay);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            StringBuffer stringBuffer = new StringBuffer();
            if (receiveMsg.getShort() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            if (receiveMsg.getInt() > 0) {
                if (receiveMsg.getByte() > 0) {
                    stringBuffer.append(MsgHandler.processAddItemMsg(receiveMsg, 2));
                } else {
                    int i = receiveMsg.getInt();
                    int i2 = receiveMsg.getInt();
                    player.addValue(12, i);
                    player.addValue(13, i2);
                    if (i > 0) {
                        stringBuffer.append(i + "Lá\n");
                    }
                    if (i2 > 0) {
                        stringBuffer.append(i2 + "Bạc\n");
                    }
                }
            }
            UIObject uIObject = uIHandler.getUIObject();
            if (uIObject == null) {
                return;
            }
            uIObject.setActorloginreward(doActorLoginRewardList());
            UIHandler.updteDataToActorLoginReward(uIHandler);
            UIHandler.alertMessage(stringBuffer.toString());
        }
    }

    public static void doActorLoginRewardMenu(ActorLoginReward actorLoginReward, UIHandler uIHandler) {
        if (uIHandler == null || actorLoginReward == null) {
            return;
        }
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        Tool.addChoiceMenu(vector, GameText.getText(4), vector2, -1);
        if (actorLoginReward.isGet) {
            Tool.addChoiceMenu(vector, GameText.getText(67), vector2, UIHandler.EVENT_ALL_MENU_ACTOR_LOGIN_GET_REWARD);
        }
        UIHandler.createAreaMessageWin(actorLoginReward.getInfo(), Tool.getStringArrayByVector(vector), vector2, UIAction.getUIActionInstance(), (byte) 47, uIHandler);
    }
}
