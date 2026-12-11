package com.hz.core;

import com.hz.actor.Model;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.main.GameText;
import com.hz.main.GameText2;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.net.Message;
import com.hz.string.PowerString;
import com.hz.ui.UIAction;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class Milestone {
    public static final byte MILESTONE_MISSION_STATE_FINISH = 2;
    public static final byte MILESTONE_MISSION_STATE_NOTOPEN = 0;
    public static final byte MILESTONE_MISSION_STATE_OPEN = 1;
    public static final byte MILESTONE_PATH_FIND_MISSION = 2;
    public static final byte MILESTONE_PATH_FIND_NPC = 1;
    public String chapterCon;
    public byte chapterId;
    public boolean chapterOpen;
    public String clientdataerror;
    public byte defaultchapterId;
    public byte findpathtype;
    public boolean hasgetreward;
    public boolean hasrewardItem;
    public boolean haveReward;
    public boolean isCanGetdate;
    public byte level;
    public short mapId;
    public boolean milestones;
    public String misDescri;
    public boolean misMinLevel;
    public byte misState;
    public String missionName;
    public int missionRewardExp;
    public short missonRewardMoney2;
    public short missonRewardMoney3;
    public byte npcId;
    public short partId;
    public String partName;
    public int rTime;
    public short rewardMoney;
    public short rewardMoney2;
    public short rewardMoney3;
    public int rewardTime;
    public String serverdataerror;
    public Vector vChapterMilestone;
    public Vector vMissionItem;
    public Vector vPart;
    public Vector vRewardItem;

    public boolean isCanGet() {
        return this.chapterOpen && this.rTime > 0;
    }

    public static Milestone doMilestoneEnter() {
        Message receiveMsg;
        if (GameWorld.myPlayer == null || !MsgHandler.waitForRequest(new Message(14556)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        if (!receiveMsg.getBoolean()) {
            UIHandler.alertMessage(GameText.STR_FUNCTION_NOT_OPEN);
            return null;
        }
        Milestone milestone = new Milestone();
        byte b = receiveMsg.getByte();
        milestone.vChapterMilestone = new Vector();
        for (int i = 0; i < b; i++) {
            Milestone milestone2 = new Milestone();
            milestone2.chapterId = receiveMsg.getByte();
            milestone2.chapterCon = receiveMsg.getString();
            milestone.vChapterMilestone.addElement(milestone2);
        }
        byte b2 = receiveMsg.getByte();
        milestone.defaultchapterId = b2;
        Milestone milestoneDoGetChapterById = milestone.doGetChapterById(b2);
        if (milestoneDoGetChapterById != null) {
            getChapterInfo(receiveMsg, milestoneDoGetChapterById);
        }
        return milestone;
    }

    public static void getChapterInfo(Message message, Milestone milestone) {
        if (message == null || milestone == null) {
            return;
        }
        byte b = message.getByte();
        if (b == 0) {
            UIHandler.alertMessage(message.getString());
            return;
        }
        milestone.vPart = new Vector();
        for (int i = 0; i < b; i++) {
            Milestone milestone2 = new Milestone();
            milestone2.partId = message.getShort();
            milestone2.partName = message.getString();
            milestone2.misState = message.getByte();
            milestone2.chapterId = milestone.chapterId;
            milestone.vPart.addElement(milestone2);
        }
        milestone.level = message.getByte();
        milestone.chapterOpen = message.getBoolean();
        int i2 = message.getInt();
        milestone.rTime = i2;
        if (i2 > 0) {
            boolean z = message.getBoolean();
            milestone.hasgetreward = z;
            if (z) {
                getPartDetailInfo(message, milestone);
                return;
            }
            if (!message.getBoolean()) {
                UIHandler.alertMessage(message.getString());
                return;
            }
            boolean z2 = message.getBoolean();
            milestone.haveReward = z2;
            if (z2) {
                byte b2 = message.getByte();
                milestone.vRewardItem = new Vector();
                for (int i3 = 0; i3 < b2; i3++) {
                    if (message.getBoolean()) {
                        Item item = new Item();
                        item.id = message.getShort();
                        item.quantity = message.getByte();
                        item.name = message.getString();
                        item.bagIcon = message.getByte();
                        item.grade = message.getByte();
                        milestone.vRewardItem.addElement(item);
                    }
                }
            }
            milestone.rewardMoney = message.getShort();
            milestone.rewardMoney2 = message.getShort();
            milestone.rewardMoney3 = message.getShort();
            return;
        }
        getPartDetailInfo(message, milestone);
    }

    public static void getPartDetailInfo(Message message, Milestone milestone) {
        if (message == null || milestone == null) {
            return;
        }
        if (!message.getBoolean()) {
            UIHandler.alertMessage(message.getString());
            return;
        }
        boolean z = message.getBoolean();
        milestone.misMinLevel = z;
        if (z) {
            milestone.misState = message.getByte();
            milestone.findpathtype = message.getByte();
            milestone.mapId = message.getShort();
            milestone.npcId = message.getByte();
            milestone.misDescri = message.getString();
            milestone.missionName = message.getString();
            milestone.missonRewardMoney2 = message.getShort();
            milestone.missonRewardMoney3 = message.getShort();
            milestone.missionRewardExp = message.getInt();
            boolean z2 = message.getBoolean();
            milestone.hasrewardItem = z2;
            if (z2) {
                byte b = message.getByte();
                milestone.vMissionItem = new Vector();
                for (int i = 0; i < b; i++) {
                    Item item = new Item();
                    item.id = message.getShort();
                    item.quantity = message.getByte();
                    item.name = message.getString();
                    item.bagIcon = message.getByte();
                    item.grade = message.getByte();
                    milestone.vMissionItem.addElement(item);
                }
            }
        }
    }

    public static void doSeeChapter(byte b, UIHandler uIHandler) {
        UIObject uIObject;
        Milestone milestone;
        Message receiveMsg;
        if (uIHandler == null || GameWorld.myPlayer == null || (uIObject = uIHandler.getUIObject()) == null || (milestone = uIObject.getMilestone()) == null || milestone.defaultchapterId == b) {
            return;
        }
        Message message = new Message(14557);
        message.putByte(b);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            milestone.defaultchapterId = b;
            Milestone milestoneDoGetChapterById = milestone.doGetChapterById(b);
            if (milestoneDoGetChapterById != null) {
                getChapterInfo(receiveMsg, milestoneDoGetChapterById);
                uIObject.setMilestone(milestone);
                UIHandler.updteDataToMilestone(uIHandler);
            }
        }
    }

    public static void doGetPartDetailInfo(byte b, short s) {
        Message receiveMsg;
        if (GameWorld.myPlayer == null) {
            return;
        }
        Message message = new Message(14558);
        message.putByte(b);
        message.putShort(s);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            getPartDetailInfo(receiveMsg, new Milestone());
        }
    }

    public static void doSeePartDetailsMenu(Milestone milestone, UIHandler uIHandler) {
        Message receiveMsg;
        if (GameWorld.myPlayer == null || uIHandler == null || milestone == null || !milestone.isCanGetdate) {
            return;
        }
        Message message = new Message(14558);
        message.putByte(milestone.chapterId);
        message.putShort(milestone.partId);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            Milestone milestone2 = new Milestone();
            getPartDetailInfo(receiveMsg, milestone2);
            Vector vector = new Vector();
            Vector vector2 = new Vector();
            Tool.addChoiceMenu(vector, GameText.getText(4), vector2, -1);
            if (1 == milestone2.misState) {
                vector.addElement(GameText.getText(65));
                vector2.addElement(milestone2);
            }
            if (milestone2.misMinLevel) {
                UIHandler.createAreaMessageWin(milestone2.getPartDetailsInfo(), Tool.getStringArrayByVector(vector), vector2, UIAction.getUIActionInstance(), (byte) 69, uIHandler);
            }
        }
    }

    public static void doSeePartDetailsMenuSelect(Milestone milestone, UIHandler uIHandler) {
        Player player;
        if (milestone == null || uIHandler == null || (player = GameWorld.myPlayer) == null) {
            return;
        }
        uIHandler.close();
        byte b = milestone.findpathtype;
        if (1 == b) {
            SpriteGuide.doSpriteGuideAutoMove(milestone.mapId, milestone.npcId, player);
        } else if (2 == b) {
            Mission.doMissionAutoPathMsg(milestone.mapId);
        }
    }

    public String getPartDetailsInfo() {
        int i;
        String str;
        byte b = this.misState;
        if (b == 0) {
            i = 11576954;
            str = "[Chưa mở]";
        } else if (b != 2) {
            i = 16776960;
            str = "";
        } else {
            str = "[Xong]";
            i = 65280;
        }
        String strMakeColorString = PowerString.makeColorString(this.missionName + str, i);
        String str2 = this.missonRewardMoney2 > 0 ? "" + Model.getMoneyText(12) + ((int) this.missonRewardMoney2) + "\n" : "";
        if (this.missonRewardMoney3 > 0) {
            str2 = str2 + Model.getMoneyText(13) + ((int) this.missonRewardMoney3) + "\n";
        }
        if (this.missionRewardExp > 0) {
            str2 = str2 + GameText2.STR_MILESTONE_EXP + this.missionRewardExp + "\n";
        }
        if (this.hasrewardItem) {
            for (int i2 = 0; i2 < this.vMissionItem.size(); i2++) {
                Item item = (Item) this.vMissionItem.elementAt(i2);
                if (item != null) {
                    str2 = str2 + item.getNameInfo() + "\n";
                }
            }
        }
        return Utilities.manageString(GameText2.STR_MILESTONE_PART_INFO, new String[]{"" + this.misDescri, strMakeColorString, str2});
    }

    public String getRewardInfo() {
        String str = "";
        if (this.rTime > 0 && !this.chapterOpen) {
            str = "" + Utilities.manageString(GameText2.STR_MILESTONE_PART_INFO_TIME, Utilities.getTimeStrByMin(this.rTime, false));
        }
        if (this.rewardMoney > 0) {
            str = str + Model.getMoneyText(11) + ((int) this.rewardMoney) + "\n";
        }
        if (this.rewardMoney2 > 0) {
            str = str + Model.getMoneyText(12) + ((int) this.rewardMoney2) + "\n";
        }
        if (this.rewardMoney3 > 0) {
            str = str + Model.getMoneyText(13) + ((int) this.rewardMoney3) + "\n";
        }
        if (this.haveReward) {
            for (int i = 0; i < this.vRewardItem.size(); i++) {
                Item item = (Item) this.vRewardItem.elementAt(i);
                if (item != null) {
                    str = str + item.getNameInfo() + "\n";
                }
            }
        }
        return str;
    }

    public static void doSeeRewardMenu(Milestone milestone, UIHandler uIHandler) {
        if (GameWorld.myPlayer == null || uIHandler == null || milestone == null || milestone.rTime <= 0) {
            return;
        }
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        Tool.addChoiceMenu(vector, GameText.getText(4), vector2, -1);
        vector.addElement(GameText.getText(67));
        vector2.addElement(milestone);
        UIHandler.createAreaMessageWin(milestone.getRewardInfo(), Tool.getStringArrayByVector(vector), vector2, UIAction.getUIActionInstance(), (byte) 70, uIHandler);
    }

    public static void doGetReWard(Milestone milestone, UIHandler uIHandler) {
        Player player;
        Message receiveMsg;
        if (milestone == null || uIHandler == null || (player = GameWorld.myPlayer) == null) {
            return;
        }
        Message message = new Message(14559);
        message.putByte(milestone.chapterId);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            if (receiveMsg.getByte() == 0) {
                return;
            }
            if (receiveMsg.getByte() > 0) {
                MsgHandler.processAddItemMsg(receiveMsg, 2);
            }
            player.money1 = receiveMsg.getInt();
            player.money2 = receiveMsg.getInt();
            player.money3 = receiveMsg.getInt();
            UIObject uIObject = uIHandler.getUIObject();
            if (uIObject != null) {
                uIObject.setMilestone(doMilestoneEnter());
                UIHandler.updteDataToMilestone(uIHandler);
            }
            UIHandler.alertMessage(GameText2.STR_VITALITY_GET_REWARD_SUCCESS);
        }
    }

    public Milestone doGetChapterFromV(int i) {
        Vector vector = this.vChapterMilestone;
        if (vector == null || vector.isEmpty() || Tool.isArrayIndexOutOfBounds(i, this.vChapterMilestone)) {
            return null;
        }
        return (Milestone) this.vChapterMilestone.elementAt(i);
    }

    public Milestone doGetChapterById(int i) {
        Vector vector = this.vChapterMilestone;
        if (vector != null && !vector.isEmpty()) {
            for (int i2 = 0; i2 < this.vChapterMilestone.size(); i2++) {
                Milestone milestone = (Milestone) this.vChapterMilestone.elementAt(i2);
                if (milestone != null && milestone.chapterId == i) {
                    return milestone;
                }
            }
        }
        return null;
    }

    public static void doMilestOn(Message message) {
        message.getByte();
        message.getByte();
        message.getString();
    }

    public static void doMilestAb(Message message) {
        message.getByte();
        message.getByte();
        message.getString();
    }
}
