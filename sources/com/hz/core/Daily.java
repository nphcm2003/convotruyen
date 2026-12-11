package com.hz.core;

import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.main.GameText;
import com.hz.main.GameText2;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.net.Message;
import com.hz.string.PowerString;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Vector;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class Daily {
    public static final byte DAILY_TYPE_ACTIVITY = 1;
    public static final byte DAILY_TYPE_CHALLENGE = 3;
    public static final byte DAILY_TYPE_EVERYDAY = 4;
    public static final byte DAILY_TYPE_NOT_OPEN = 5;
    public static final byte DAILY_TYPE_SPORTS = 2;
    public static boolean isOpen = false;
    private Image background;
    private int exp;
    private String info;
    private int money1;
    private int money2;
    private int money3;
    private byte sd_allFrequency;
    private int sd_exp;
    private byte sd_frequency;
    private int sd_money1;
    private int sd_money2;
    private int sd_money3;
    private String sd_name;
    private byte type = -1;
    private String name = "";
    private String icon = "fuben_pic_1";
    private String progress = "";
    private boolean isCompleteTask = false;
    private short proposalLevel = 1;
    private byte frequency = 0;
    private byte frequencyMax = 0;
    private int openLevel = 0;
    private int prosper = 0;
    private int mapId = -1;
    private int px = -1;
    private int py = -1;
    private int npcID = -1;
    private byte proposal = -1;
    private Vector itemlist = new Vector();
    private byte joinOrTrack = 0;
    private short group = -1;
    private short sd_group = -1;
    private Vector sd_consumeList = new Vector();
    private Vector sd_itemlist = new Vector();

    public static void doOpenDaily() {
        UIHandler.createDailyUI();
    }

    public static Daily fromBytes(Message message) {
        Daily daily = new Daily();
        fromBaseBytes(message, daily);
        return daily;
    }

    public static Daily fromBaseBytes(Message message, Daily daily) {
        try {
            daily.type = message.getByte();
            daily.name = message.getString();
            String string = message.getString();
            daily.icon = string;
            daily.background = getImageByName(string);
            daily.progress = message.getString();
            daily.isCompleteTask = message.getBoolean();
            daily.proposalLevel = message.getShort();
            daily.frequency = message.getByte();
            daily.frequencyMax = message.getByte();
            daily.openLevel = message.getInt();
            daily.prosper = message.getInt();
            daily.info = message.getString();
            daily.mapId = message.getInt();
            daily.px = message.getInt();
            daily.py = message.getInt();
            daily.npcID = message.getInt();
            daily.proposal = message.getByte();
            daily.joinOrTrack = message.getByte();
            daily.group = message.getShort();
            daily.exp = message.getInt();
            daily.money1 = message.getInt();
            daily.money2 = message.getInt();
            daily.money3 = message.getInt();
            byte b = message.getByte();
            if (b > 0) {
                for (int i = 0; i < b; i++) {
                    Item item = new Item();
                    Item.fromBytesAtts2(item, message);
                    item.quantity = message.getByte();
                    item.durability = item.durMax;
                    daily.itemlist.addElement(item);
                }
            }
            byte b2 = daily.joinOrTrack;
            if (b2 == 2 || b2 == 3) {
                daily.sd_group = message.getShort();
                daily.sd_name = message.getString();
                daily.sd_frequency = message.getByte();
                daily.sd_allFrequency = message.getByte();
                daily.sd_exp = message.getInt();
                daily.sd_money1 = message.getInt();
                daily.sd_money2 = message.getInt();
                daily.sd_money3 = message.getInt();
                byte b3 = message.getByte();
                for (int i2 = 0; i2 < b3; i2++) {
                    Item item2 = new Item();
                    Item.fromBytesAtts2(item2, message);
                    item2.quantity = message.getByte();
                    item2.durability = item2.durMax;
                    daily.sd_itemlist.addElement(item2);
                }
                if (daily.joinOrTrack == 3) {
                    byte b4 = message.getByte();
                    for (int i3 = 0; i3 < b4; i3++) {
                        Item item3 = new Item();
                        item3.name = message.getString();
                        item3.quantity = message.getShort();
                        daily.sd_consumeList.addElement(item3);
                    }
                }
            }
            Tool.debug(daily.toString());
        } catch (Exception e) {
            Tool.error("Daily(Message) is ERROR!!!!!!!!");
            e.printStackTrace();
        }
        return daily;
    }

    public static Vector getDailyList(byte b) {
        Message receiveMsg;
        Tool.debug("Daily.getDailyList() type=" + ((int) b));
        Vector vector = new Vector();
        Message message = new Message(14562);
        message.putByte(b);
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        byte b2 = receiveMsg.getByte();
        Tool.debug("Daily.getDailyList() result = " + ((int) b2));
        if (b2 < 0) {
            UIHandler.errorMessage(receiveMsg.getString());
            return null;
        }
        short s = receiveMsg.getShort();
        Tool.debug("Daily.getDailyList() num=" + ((int) s));
        for (int i = 0; i < s; i++) {
            Daily dailyFromBytes = fromBytes(receiveMsg);
            if (dailyFromBytes != null) {
                vector.addElement(dailyFromBytes);
            }
        }
        sortDailylist(vector);
        return vector;
    }

    public static void sortDailylist(Vector vector) {
        Tool.debug("Talent.sortDailylist() list.size=" + vector.size());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (int i = 0; i < vector.size(); i++) {
            Daily daily = (Daily) vector.elementAt(i);
            if (daily.getJoinOrTrack() == 1) {
                arrayList.add(daily);
            } else if (daily.getProposal() == 1) {
                arrayList2.add(daily);
            } else if (daily.isCompleteTask()) {
                arrayList4.add(daily);
            } else {
                arrayList3.add(daily);
            }
        }
        Collections.sort(arrayList, new Comparator<Daily>() { // from class: com.hz.core.Daily.1
            @Override // java.util.Comparator
            public int compare(Daily daily2, Daily daily3) {
                return daily2.getProposalLevel() - daily3.getProposalLevel();
            }
        });
        Collections.sort(arrayList2, new Comparator<Daily>() { // from class: com.hz.core.Daily.2
            @Override // java.util.Comparator
            public int compare(Daily daily2, Daily daily3) {
                return daily2.getProposalLevel() - daily3.getProposalLevel();
            }
        });
        Collections.sort(arrayList4, new Comparator<Daily>() { // from class: com.hz.core.Daily.3
            @Override // java.util.Comparator
            public int compare(Daily daily2, Daily daily3) {
                return daily2.getProposalLevel() - daily3.getProposalLevel();
            }
        });
        Collections.sort(arrayList3, new Comparator<Daily>() { // from class: com.hz.core.Daily.4
            @Override // java.util.Comparator
            public int compare(Daily daily2, Daily daily3) {
                return daily2.getProposalLevel() - daily3.getProposalLevel();
            }
        });
        vector.removeAllElements();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            vector.addElement(arrayList.get(i2));
        }
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            vector.addElement(arrayList2.get(i3));
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            vector.addElement(arrayList3.get(i4));
        }
        for (int i5 = 0; i5 < arrayList4.size(); i5++) {
            vector.addElement(arrayList4.get(i5));
        }
    }

    public String getItemInfo() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.exp > 0) {
            stringBuffer.append("EXP：" + this.exp);
            stringBuffer.append("\n");
        }
        if (this.money1 > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(PowerString.makeColorString(GameText.STR_MONEY1 + this.money1, 16776960));
            sb.append(" ");
            stringBuffer.append(sb.toString());
            stringBuffer.append("\n");
        }
        if (this.money2 > 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(PowerString.makeColorString(GameText.STR_MONEY2 + this.money2, Utilities.COLOR_MONEY2));
            sb2.append(" ");
            stringBuffer.append(sb2.toString());
            stringBuffer.append("\n");
        }
        if (this.money3 > 0) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(PowerString.makeColorString(GameText.STR_MONEY3 + this.money3, Utilities.COLOR_MONEY3));
            sb3.append(" ");
            stringBuffer.append(sb3.toString());
            stringBuffer.append("\n");
        }
        for (int i = 0; i < this.itemlist.size(); i++) {
            Vector vector = this.itemlist;
            if (vector != null && vector.size() > 0) {
                Item item = (Item) this.itemlist.elementAt(i);
                stringBuffer.append(item.getNameInfo(true) + GameText.getText(64) + ((int) item.quantity));
                stringBuffer.append("\n");
            }
        }
        return stringBuffer.toString();
    }

    public String getMoppingItemInfo() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.sd_money1 > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(PowerString.makeColorString("KNB：" + this.sd_money1, 16776960));
            sb.append(" ");
            stringBuffer.append(sb.toString());
            stringBuffer.append("\n");
        }
        if (this.sd_money2 > 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(PowerString.makeColorString("Lá：" + this.sd_money2, Utilities.COLOR_MONEY2));
            sb2.append(" ");
            stringBuffer.append(sb2.toString());
            stringBuffer.append("\n");
        }
        if (this.sd_money3 > 0) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(PowerString.makeColorString("Bạc：" + this.sd_money3, Utilities.COLOR_MONEY3));
            sb3.append(" ");
            stringBuffer.append(sb3.toString());
            stringBuffer.append("\n");
        }
        for (int i = 0; i < this.sd_itemlist.size(); i++) {
            Vector vector = this.sd_itemlist;
            if (vector != null && vector.size() > 0) {
                Item item = (Item) this.sd_itemlist.elementAt(i);
                stringBuffer.append(item.getNameInfo(true) + GameText.getText(64) + ((int) item.quantity));
                stringBuffer.append("\n");
            }
        }
        return stringBuffer.toString();
    }

    public void doJoinOrTrack(UIHandler uIHandler, Player player) {
        byte b = this.joinOrTrack;
        if (b == 2 || b == 3) {
            UIObject uIObject = new UIObject(null);
            uIObject.setPlayer(player);
            uIObject.setDaily(this);
            Vector vector = new Vector();
            Vector vector2 = new Vector();
            vector.addElement(new Object[]{GameText2.STR_DAILY_MOPPING_START});
            vector2.addElement(new Integer(11031));
            vector.addElement(new Object[]{GameText.getText(4)});
            vector2.addElement(new Integer(-1));
            UIHandler.createMissionUI(this.sd_name, getMoppingDesc(), vector, vector2, null, (byte) 16, uIObject, uIHandler);
            return;
        }
        UIHandler.closeAllUI();
        Tool.debug("Daily.doJoinOrTrack() getJoinOrTrack=" + ((int) getJoinOrTrack()) + ",    getGroup=" + ((int) getGroup()));
        if (player.isShopMode()) {
            UIHandler.alertMessage(GameText2.STR_DAILY_SHOP_ERROR);
        } else if (player.isMember()) {
            UIHandler.alertMessage(GameText2.STR_DAILY_TEMP_ERROR);
        } else {
            doSpriteGuideAutoMove(player, Short.valueOf(getGroup()));
        }
    }

    public void doSpriteGuideAutoMove(Player player, Short sh) {
        Message receiveMsg;
        if (player == null || !MsgHandler.waitForRequest(MsgHandler.createAutoMoveMsg(sh)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return;
        }
        byte b = receiveMsg.getByte();
        if (b < 0) {
            String string = receiveMsg.getString();
            if (b == -26 || b == -27) {
                return;
            }
            UIHandler.alertMessage(string);
            return;
        }
        player.fromBytesByAutoMove(receiveMsg);
    }

    public static Image getImageByName(String str) {
        if (Tool.isNullText(str)) {
            return null;
        }
        Image imageLoadColorImage = Utilities.loadColorImage(AniResourceSave.doGetAniResourceFromBytes(str + Utilities.NAME_SUFFIX_PNG), null);
        if (imageLoadColorImage == null) {
            imageLoadColorImage = Utilities.readPNGFile(Utilities.PATH_COMMON + str + Utilities.NAME_SUFFIX_PNG);
        }
        if (imageLoadColorImage == null) {
            Tool.debug("Daily.getImageByName()im == null");
        }
        return imageLoadColorImage;
    }

    public byte getType() {
        return this.type;
    }

    public String getName() {
        return this.name;
    }

    public String getIcon() {
        return this.icon;
    }

    public short getProposalLevel() {
        return this.proposalLevel;
    }

    public boolean isCompleteTask() {
        return this.isCompleteTask;
    }

    public int getOpenLevel() {
        return this.openLevel;
    }

    public int getProsper() {
        return this.prosper;
    }

    public int getMapId() {
        return this.mapId;
    }

    public int getPx() {
        return this.px;
    }

    public int getPy() {
        return this.py;
    }

    public byte getProposal() {
        return this.proposal;
    }

    public int getNpcID() {
        return this.npcID;
    }

    public Vector getItemlist() {
        return this.itemlist;
    }

    public String getProgress() {
        return this.progress;
    }

    public byte getJoinOrTrack() {
        return this.joinOrTrack;
    }

    public short getGroup() {
        return this.group;
    }

    public byte getFrequency() {
        return this.frequency;
    }

    public byte getFrequencyMax() {
        return this.frequencyMax;
    }

    public String getInfo() {
        return this.info;
    }

    public int getMoney1() {
        return this.money1;
    }

    public int getMoney2() {
        return this.money2;
    }

    public int getMoney3() {
        return this.money3;
    }

    public Image getBackground() {
        return this.background;
    }

    public static void doMenuButton(UIHandler uIHandler, Daily daily, int i) {
        String strManageString;
        if (i == -1) {
            uIHandler.close();
            return;
        }
        if (i == 11031) {
            if (daily.getJoinOrTrack() != 3) {
                strManageString = GameText2.STR_DAILY_MOPPING_TWICESURE_DESC;
            } else {
                String str = "";
                for (int i2 = 0; i2 < daily.sd_consumeList.size(); i2++) {
                    Item item = (Item) daily.sd_consumeList.elementAt(i2);
                    str = str + item.name + "x" + ((int) item.quantity);
                    if (i2 < daily.sd_consumeList.size() - 1) {
                        str = str + "，";
                    }
                }
                strManageString = Utilities.manageString(GameText2.STR_DAILY_MOPPING_TWICESURE_USEDITEM, str);
            }
            uIHandler.close();
            UIHandler uIHandlerCreateTwiceSureUI = UIHandler.createTwiceSureUI(GameText.getText(15), strManageString);
            uIHandlerCreateTwiceSureUI.setSubType((short) 8);
            uIHandlerCreateTwiceSureUI.setObj(uIHandler.getUIObject());
            uIHandlerCreateTwiceSureUI.setParent(uIHandler);
        }
    }

    private String getMoppingDesc() {
        StringBuffer stringBuffer = new StringBuffer();
        Vector vector = new Vector();
        vector.addElement(new Object[]{GameText2.STR_DAILY_MOPPING_REWARD_STR, null});
        vector.addElement(new Object[]{"Số lần：" + ((int) this.sd_frequency) + "/" + ((int) this.sd_allFrequency), new Integer(this.sd_frequency <= 0 ? 16711680 : 65280)});
        stringBuffer.append(Utilities.composeString(vector, 330, 2));
        if (this.sd_exp > 0) {
            stringBuffer.append("EXP：" + this.sd_exp);
            stringBuffer.append("\n");
        }
        stringBuffer.append(getMoppingItemInfo());
        return stringBuffer.toString();
    }

    public void sendMoppingStartMsg(UIHandler uIHandler) {
        Message receiveMsg;
        if (this.sd_frequency <= 0) {
            UIHandler.alertMessage(GameText2.STR_DAILY_MOPPING_FREQUENCY_USED);
            return;
        }
        Message message = new Message(14563);
        message.putShort(this.group);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            byte b = receiveMsg.getByte();
            Tool.debug("Daily.sendMoppingStartMsg() result = " + ((int) b));
            if (b < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            byte b2 = receiveMsg.getByte();
            PlayerBag playerBag = GameWorld.myPlayer.bag;
            byte b3 = receiveMsg.getByte();
            for (int i = 0; i < b3; i++) {
                int iRemoveBagItemByPos = playerBag.removeBagItemByPos(receiveMsg.getShort(), receiveMsg.getByte());
                if (iRemoveBagItemByPos != 1) {
                    Tool.debug("Daily.sendMoppingStartMsg()消耗物品发生错误：rs=" + iRemoveBagItemByPos);
                }
            }
            UIHandler.updateWorldPlayerInfoUI();
            short s = this.sd_group;
            if (s > 0) {
                GameWorld.toBattle(s, true);
            } else {
                UIHandler.updateDataToDailyUI(uIHandler.getParent().getParent(), b2);
            }
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("类型(type):");
        stringBuffer.append((int) this.type).append("\n名称(name):");
        stringBuffer.append(this.name).append("\n图标(icon):");
        stringBuffer.append(this.icon).append("\n进度(progress):");
        stringBuffer.append(this.progress).append("\n推荐等级(proposalLevel):");
        stringBuffer.append((int) this.proposalLevel).append("\n每日次数(frequency):");
        stringBuffer.append((int) this.frequency).append("\n每日次数MAX(frequencyMax):");
        stringBuffer.append((int) this.frequencyMax).append("\n描述(info):");
        stringBuffer.append(this.info).append("\n解锁等级(openLevel):");
        stringBuffer.append(this.openLevel).append("\n奖励个人城市繁荣度(prosper):");
        stringBuffer.append(this.prosper).append("\n地图ID(mapId):");
        stringBuffer.append(this.mapId).append("\nx坐标(px):");
        stringBuffer.append(this.px).append("\ny坐标(py):");
        stringBuffer.append(this.py).append("\nnpcID(npcID):");
        stringBuffer.append(this.npcID).append("\n是否推荐任务(proposal):");
        stringBuffer.append((int) this.proposal).append("\n奖励的物品列表长度(itemlist):");
        stringBuffer.append(this.itemlist.size()).append("\n参与or追踪(joinOrTrack):");
        stringBuffer.append((int) this.joinOrTrack).append("\n任务组ID(group):");
        stringBuffer.append((int) this.group).append("\n奖励黄金(money1):");
        stringBuffer.append(this.money1).append("\n奖励金叶(money2):");
        stringBuffer.append(this.money2).append("\n奖励铜币(money3):");
        stringBuffer.append(this.money3).append("\n");
        byte b = this.joinOrTrack;
        if (b == 2 || b == 3) {
            stringBuffer.append("扫荡名称(sd_name):").append(this.sd_name).append("\n扫荡剩余次数(sd_frequency):");
            stringBuffer.append((int) this.sd_frequency).append("\n扫荡总次数(sd_frequency):");
            stringBuffer.append((int) this.sd_allFrequency).append("\n");
            if (this.joinOrTrack == 3) {
                stringBuffer.append("扫荡消耗道具的数量(sd_consume):").append(this.sd_consumeList.size()).append("\n");
            }
            stringBuffer.append("扫荡奖励经验(sd_exp):").append(this.sd_exp).append("\n奖励扫荡黄金(sd_money1):");
            stringBuffer.append(this.sd_money1).append("\n奖励扫荡金叶(sd_money2):");
            stringBuffer.append(this.sd_money2).append("\n奖励扫荡铜币(sd_money3):");
            stringBuffer.append(this.sd_money3).append("\n奖励扫荡物品列表长度(sd_itemlist):");
            stringBuffer.append(this.sd_itemlist.size()).append("\n");
        }
        return stringBuffer.toString();
    }
}
