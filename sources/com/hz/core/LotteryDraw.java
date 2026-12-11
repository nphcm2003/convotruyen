package com.hz.core;

import com.hz.actor.ListPlayer;
import com.hz.actor.Model;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.gui.GWindow;
import com.hz.main.GameText;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.SafeLock;
import com.hz.net.Message;
import com.hz.string.PowerString;
import com.hz.ui.UIAction;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class LotteryDraw {
    public static final byte ACTOR_LOTTERY_DRAW_DF = 1;
    public static final byte ACTOR_LOTTERY_DRAW_MONEY2 = 2;
    public static final byte ACTOR_LOTTERY_DRAW_MONEY3 = 3;
    public static final byte LOTTERY_DRAW_CLOSE = -3;
    public byte allCount;
    public int costMoney2;
    public int costMoney3;
    public byte freeCount;
    public Item historyItem;
    public int historyMoney2;
    public int historyMoney3;
    public int historyluckyNum;
    public Item item;
    Vector lotteryDrawList = new Vector();
    Vector lotteryDrawListHistory = new Vector();
    public byte myCount;
    public int myResult;
    public byte openStatus;
    public byte premiumsNum;
    public int rewardMoney2;
    public int rewardMoney3;
    public String strluckyNumber;

    public static Object[] doActorLotteryDrawList(UIHandler uIHandler, LotteryDraw lotteryDraw, int i, int i2) {
        GWindow gWindowByEventType;
        if (uIHandler == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_LOTTERY_DRAW_LIST_TAB_WINDOW)) == null || gWindowByEventType.focusWidget == null) {
            return null;
        }
        int eventType = gWindowByEventType.focusWidget.getEventType();
        if (eventType == 20902) {
            return doActorLotteryDrawListNow(lotteryDraw, i, i2);
        }
        if (eventType != 20903) {
            return null;
        }
        return doActorLotteryDrawWinningList(lotteryDraw, i, i2);
    }

    public static Object[] doActorLotteryDrawListNow(LotteryDraw lotteryDraw, int i, int i2) {
        Message receiveMsg;
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return null;
        }
        Message message = new Message(11064);
        message.putByte((byte) i);
        message.putShort((short) i2);
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        short s = receiveMsg.getShort();
        if (s < 0) {
            UIHandler.alertMessage(receiveMsg.getString());
            return null;
        }
        if (receiveMsg.getInt() <= 0) {
            return null;
        }
        lotteryDraw.myResult = receiveMsg.getInt();
        lotteryDraw.myCount = receiveMsg.getByte();
        lotteryDraw.costMoney2 = receiveMsg.getInt();
        lotteryDraw.costMoney3 = receiveMsg.getInt();
        lotteryDraw.freeCount = receiveMsg.getByte();
        lotteryDraw.allCount = receiveMsg.getByte();
        lotteryDraw.rewardMoney2 = receiveMsg.getInt();
        lotteryDraw.rewardMoney3 = receiveMsg.getInt();
        int i3 = receiveMsg.getInt();
        int i4 = receiveMsg.getInt();
        int i5 = receiveMsg.getInt();
        lotteryDraw.openStatus = receiveMsg.getByte();
        player.money1 = i3;
        player.money2 = i4;
        player.money3 = i5;
        if (receiveMsg.getBoolean()) {
            try {
                Item item = new Item();
                lotteryDraw.item = item;
                Item.fromBytesAtts2(item, receiveMsg);
            } catch (Exception unused) {
            }
        }
        if (receiveMsg.getBoolean()) {
            lotteryDraw.historyMoney2 = receiveMsg.getInt();
            lotteryDraw.historyMoney3 = receiveMsg.getInt();
            Item item2 = new Item();
            lotteryDraw.historyItem = item2;
            item2.name = receiveMsg.getString();
            lotteryDraw.historyItem.bagIcon = receiveMsg.getByte();
            lotteryDraw.historyItem.grade = receiveMsg.getByte();
            lotteryDraw.historyluckyNum = receiveMsg.getInt();
        }
        int i6 = receiveMsg.getInt();
        lotteryDraw.lotteryDrawList = new Vector();
        for (int i7 = 0; i7 < i6; i7++) {
            ListPlayer listPlayerFromByteToLotteryDraw = fromByteToLotteryDraw(receiveMsg);
            if (listPlayerFromByteToLotteryDraw != null) {
                lotteryDraw.lotteryDrawList.addElement(listPlayerFromByteToLotteryDraw);
            }
        }
        lotteryDraw.premiumsNum = receiveMsg.getByte();
        lotteryDraw.strluckyNumber = receiveMsg.getString();
        return new Object[]{lotteryDraw.lotteryDrawList, new Integer(s)};
    }

    public static ListPlayer fromByteToLotteryDraw(Message message) {
        if (message == null) {
            return null;
        }
        ListPlayer listPlayer = new ListPlayer();
        listPlayer.setId(message.getInt());
        listPlayer.setName(message.getString());
        listPlayer.flag = message.getByte();
        listPlayer.setVipLevel(message.getByte());
        listPlayer.luckNum = message.getInt();
        return listPlayer;
    }

    public ListPlayer getLotteryDrawPlayer(int i) {
        Vector vector = this.lotteryDrawList;
        if (vector == null || vector.isEmpty() || Tool.isArrayIndexOutOfBounds(i, this.lotteryDrawList)) {
            return null;
        }
        return (ListPlayer) this.lotteryDrawList.elementAt(i);
    }

    public String doSeeHistoryReward(LotteryDraw lotteryDraw, int i) {
        ListPlayer lotteryDrawPlayer;
        if (lotteryDraw == null || (lotteryDrawPlayer = lotteryDraw.getLotteryDrawPlayer(i)) == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(Utilities.manageString(GameText.STR_LOTTERY_DRAW_REWARD_HISINFO, lotteryDrawPlayer.luckNum + ""));
        if (this.historyItem != null) {
            stringBuffer.append(this.historyItem.getRewardDesc() + "\n");
        }
        if (this.historyMoney2 > 0) {
            stringBuffer.append(this.historyMoney2 + "Lá ");
        }
        if (this.historyMoney3 > 0) {
            stringBuffer.append(this.historyMoney3 + "Bạc ");
        }
        return stringBuffer.toString();
    }

    public void doLotteryDrawView(UIHandler uIHandler, boolean z) {
        String string;
        String strManageString;
        Player player = GameWorld.myPlayer;
        if (uIHandler == null || player == null) {
            return;
        }
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        if (this.premiumsNum > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(Utilities.manageString(GameText.STR_LOTTERY_DRAW_PREMIUMSNUM, ((int) this.premiumsNum) + ""));
            sb.append("\n");
            string = sb.toString();
        } else {
            string = "";
        }
        byte b = this.myCount;
        byte b2 = this.freeCount;
        if (b >= b2 && b < this.allCount) {
            StringBuffer stringBuffer = new StringBuffer();
            int i = this.costMoney2;
            String str = (i <= 0 || this.costMoney3 <= 0) ? "" : " hoặc ";
            if (i > 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(PowerString.makeColorString(this.costMoney2 + GameText.STR_MONEY2, Utilities.COLOR_MONEY2));
                sb2.append(str);
                stringBuffer.append(sb2.toString());
                Tool.addChoiceMenu(vector, GameText.STR_LOTTERY_DRAW_MONEY2_TITLE, vector2, 2);
            }
            if (this.costMoney3 > 0) {
                stringBuffer.append(PowerString.makeColorString(this.costMoney3 + GameText.STR_MONEY3, Utilities.COLOR_MONEY3));
                Tool.addChoiceMenu(vector, GameText.STR_LOTTERY_DRAW_MONEY3_TITLE, vector2, 3);
            }
            strManageString = Utilities.manageString(GameText.STR_LOTTERY_DRAW_MONEY_INFO, new String[]{this.myResult + "", this.strluckyNumber + "\n", string, Utilities.manageString(GameText.STR_LOTTERY_DRAW_MONEY_NEED, stringBuffer.toString()), player.money1 + "", player.money2 + "", player.money3 + ""});
        } else if (b < b2) {
            Tool.addChoiceMenu(vector, GameText.STR_LOTTERY_DRAW_FREE_TITLE, vector2, 1);
            String strManageString2 = Utilities.manageString(GameText.STR_LOTTERY_DRAW_MONEY_INFO, new String[]{this.myResult + "", this.strluckyNumber + "\n", string, GameText.STR_LOTTERY_DRAW_FREE_NEED, player.money1 + "", player.money2 + "", player.money3 + ""});
            if (this.myCount < 1) {
                strManageString = Utilities.manageString(GameText.STR_LOTTERY_DRAW_FREE_FIR_INFO, new String[]{this.strluckyNumber + "\n", string, player.money1 + "", player.money2 + "", player.money3 + ""});
            } else {
                strManageString = strManageString2;
            }
        } else {
            strManageString = b >= this.allCount ? GameText.STR_LOTTERY_DRAW_COUNT_OVER : "";
        }
        Tool.addChoiceMenu(vector, GameText.getText(4), vector2, -1);
        if (z) {
            UIHandler.updateAreaMessageWindowInfo(uIHandler, strManageString, Tool.getStringArrayByVector(vector), vector2);
        } else {
            UIHandler.createAreaMessageWin(strManageString, Tool.getStringArrayByVector(vector), vector2, UIAction.getUIActionInstance(), (byte) 36, uIHandler);
        }
    }

    public static void doLotteryDraw(UIHandler uIHandler, int i) {
        UIObject uIObject;
        LotteryDraw lotteryDraw;
        Message receiveMsg;
        String strManageString;
        String string;
        String str;
        if (SafeLock.doSafeLockVerify()) {
            UIHandler parent = uIHandler.getParent();
            if (uIHandler == null || i == 0 || parent == null || (uIObject = parent.getUIObject()) == null || (lotteryDraw = uIObject.getLotteryDraw()) == null) {
                return;
            }
            if (i == 2) {
                if (UIHandler.waitForTwiceSureUI(GameText.getText(15), Utilities.manageString(GameText.STR_VIP_PAY_ASK, PowerString.makeColorString(Model.getMoneyText(12) + lotteryDraw.costMoney2, 16711680)), 3) == 20 || !Model.checkEnoughMoney(0, lotteryDraw.costMoney2, 0)) {
                    return;
                }
            } else if (i == 3) {
                if (UIHandler.waitForTwiceSureUI(GameText.getText(15), Utilities.manageString(GameText.STR_VIP_PAY_ASK, PowerString.makeColorString(Model.getMoneyText(13) + lotteryDraw.costMoney3, 16711680)), 3) == 20 || !Model.checkEnoughMoney(0, 0, lotteryDraw.costMoney3)) {
                    return;
                }
            }
            Message message = new Message(11063);
            message.putByte((byte) i);
            if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
                if (receiveMsg.getShort() < 0) {
                    UIHandler.alertMessage(receiveMsg.getString());
                    return;
                }
                if (receiveMsg.getInt() <= 0) {
                    return;
                }
                int i2 = receiveMsg.getInt();
                int i3 = receiveMsg.getInt();
                byte b = receiveMsg.getByte();
                byte b2 = receiveMsg.getByte();
                if (!receiveMsg.getBoolean()) {
                    strManageString = "";
                } else {
                    strManageString = Utilities.manageString(GameText.STR_LOTTERY_DRAW_REWARD_PIC, MsgHandler.processAddItemMsg(receiveMsg, 2));
                }
                if (b2 <= 0) {
                    string = "";
                } else {
                    StringBuilder sb = new StringBuilder("\n");
                    sb.append(Utilities.manageString(GameText.STR_LOTTERY_DRAW_PREMIUMSNUM, ((int) b2) + ""));
                    string = sb.toString();
                }
                if (i2 == 0) {
                    str = "Không";
                } else {
                    str = i2 + "";
                }
                int i4 = i2 <= i3 ? 65280 : 16711680;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(Utilities.manageString(GameText.STR_LOTTERY_DRAW_RESULT_INFO, new String[]{str, PowerString.makeColorString(i3 + "", i4), ((int) b) + ""}));
                sb2.append(string);
                sb2.append(strManageString);
                UIHandler.alertMessage(sb2.toString());
                uIObject.getPageData();
                UIHandler.updateDataToLotteryDrawNowUI(parent);
                uIObject.getLotteryDraw().doLotteryDrawView(uIHandler, true);
            }
        }
    }

    public static void doSeeLotteryDrawNowPlayerInfo(UIHandler uIHandler, LotteryDraw lotteryDraw, int i) {
        ListPlayer lotteryDrawPlayer;
        if (lotteryDraw == null || (lotteryDrawPlayer = lotteryDraw.getLotteryDrawPlayer(i)) == null) {
            return;
        }
        ListPlayer.doShowPlayerMenu(uIHandler, lotteryDrawPlayer, 17);
    }

    public static Object[] doActorLotteryDrawWinningList(LotteryDraw lotteryDraw, int i, int i2) {
        Message receiveMsg;
        Message message = new Message(11065);
        message.putByte((byte) i);
        message.putShort((short) i2);
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        short s = receiveMsg.getShort();
        if (s < 0) {
            UIHandler.alertMessage(receiveMsg.getString());
            return null;
        }
        int i3 = receiveMsg.getInt();
        if (i3 <= 0) {
            return null;
        }
        lotteryDraw.lotteryDrawListHistory = new Vector();
        for (int i4 = 0; i4 < i3; i4++) {
            ListPlayer listPlayerFromByteToLotteryDrawHistory = fromByteToLotteryDrawHistory(receiveMsg);
            if (listPlayerFromByteToLotteryDrawHistory != null) {
                lotteryDraw.lotteryDrawListHistory.addElement(listPlayerFromByteToLotteryDrawHistory);
            }
        }
        return new Object[]{lotteryDraw.lotteryDrawListHistory, new Integer(s)};
    }

    public static ListPlayer fromByteToLotteryDrawHistory(Message message) {
        if (message == null) {
            return null;
        }
        ListPlayer listPlayer = new ListPlayer();
        listPlayer.winnerList = message.getString();
        listPlayer.rewardDate = message.getString();
        listPlayer.setName(message.getString());
        listPlayer.rewardMoney2 = message.getInt();
        listPlayer.rewardMoney3 = message.getInt();
        listPlayer.rewarditem = new Item();
        listPlayer.rewarditem.name = message.getString();
        listPlayer.rewarditem.bagIcon = message.getByte();
        listPlayer.rewarditem.grade = message.getByte();
        return listPlayer;
    }

    public ListPlayer getLotteryDrawHistoryPlayer(int i) {
        Vector vector = this.lotteryDrawListHistory;
        if (vector == null || vector.isEmpty() || Tool.isArrayIndexOutOfBounds(i, this.lotteryDrawListHistory)) {
            return null;
        }
        return (ListPlayer) this.lotteryDrawListHistory.elementAt(i);
    }

    public static void doSeeLotteryDrawHistoryPlayerInfo(UIHandler uIHandler, LotteryDraw lotteryDraw, int i) {
        ListPlayer lotteryDrawHistoryPlayer;
        if (uIHandler == null || lotteryDraw == null || uIHandler.getUIObject() == null || (lotteryDrawHistoryPlayer = lotteryDraw.getLotteryDrawHistoryPlayer(i)) == null) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (lotteryDrawHistoryPlayer.rewarditem != null) {
            stringBuffer.append(lotteryDrawHistoryPlayer.rewarditem.getRewardDesc() + "\n");
        }
        if (lotteryDrawHistoryPlayer.rewardMoney2 > 0) {
            stringBuffer.append(GameText.STR_MONEY2 + lotteryDrawHistoryPlayer.rewardMoney2 + " ");
        }
        if (lotteryDrawHistoryPlayer.rewardMoney3 > 0) {
            stringBuffer.append(GameText.STR_MONEY3 + lotteryDrawHistoryPlayer.rewardMoney3 + " ");
        }
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        Tool.addChoiceMenu(vector, GameText.getText(4), vector2, -1);
        UIHandler.createAreaMessageWin(Utilities.manageString(GameText.STR_LOTTERY_DRAW_REWARD_INFO, new String[]{lotteryDrawHistoryPlayer.rewardDate, stringBuffer.toString(), lotteryDrawHistoryPlayer.winnerList}), Tool.getStringArrayByVector(vector), vector2, UIAction.getUIActionInstance(), (byte) 37, uIHandler);
    }
}
