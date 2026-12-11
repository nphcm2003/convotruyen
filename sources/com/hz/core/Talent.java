package com.hz.core;

import com.hz.actor.Model;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.gui.GTextArea;
import com.hz.main.GameText;
import com.hz.main.GameText2;
import com.hz.main.MsgHandler;
import com.hz.main.SafeLock;
import com.hz.net.Message;
import com.hz.string.PowerString;
import com.hz.ui.UIAction;
import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class Talent {
    private static Talent instance;
    public int count1;
    public int count2;
    public byte grade1;
    public byte grade2;
    public String icon;
    public String info;
    public String itemName1;
    public String itemName2;
    public short level;
    public int material1;
    public int material2;
    public int maxTalentLevel;
    public int money1;
    public int money2;
    public int money3;
    public String name;
    public Talent nextlevel;
    public int power1;
    public int power2;
    public int power3;
    public short powerValue1;
    public short powerValue2;
    public short powerValue3;
    public short rankid;
    public byte ranklevel;
    public short shopID;
    public short skillLevel;
    public int skillid;
    private int[] talentID = {5900, 5980};
    public byte type;

    public static Talent getInstance() {
        if (instance == null) {
            instance = new Talent();
        }
        return instance;
    }

    public boolean CheakIsTalentSkill(int i) {
        int[] iArr = this.talentID;
        return iArr[0] <= i && i <= iArr[1];
    }

    public void doOpenTalentShop(short s) {
        Talent[] talentData = getTalentData(s);
        if (talentData == null || talentData.length <= 0) {
            return;
        }
        UIHandler.createTalentUI(talentData);
    }

    public static Talent fromBytes(Message message) {
        Talent talent = new Talent();
        fromBaseBytes(message, talent);
        return talent;
    }

    public static Talent fromBaseBytes(Message message, Talent talent) {
        try {
            talent.rankid = message.getShort();
            talent.ranklevel = message.getByte();
            talent.type = message.getByte();
            talent.name = message.getString();
            talent.icon = message.getString();
            talent.level = message.getShort();
            talent.skillid = message.getInt();
            talent.skillLevel = message.getShort();
            talent.maxTalentLevel = message.getInt();
            int i = message.getInt();
            talent.material1 = i;
            if (i > 0) {
                talent.grade1 = message.getByte();
                talent.itemName1 = message.getString();
            }
            talent.count1 = message.getInt();
            int i2 = message.getInt();
            talent.material2 = i2;
            if (i2 > 0) {
                talent.grade2 = message.getByte();
                talent.itemName2 = message.getString();
            }
            talent.count2 = message.getInt();
            talent.money1 = message.getInt();
            talent.money2 = message.getInt();
            talent.money3 = message.getInt();
            talent.info = message.getString();
            talent.power1 = message.getInt();
            talent.powerValue1 = message.getShort();
            talent.power2 = message.getInt();
            talent.powerValue2 = message.getShort();
            talent.power3 = message.getInt();
            talent.powerValue3 = message.getShort();
        } catch (Exception e) {
            Tool.error("Talent(Message) is ERROR!!!!!!!!");
            e.printStackTrace();
        }
        return talent;
    }

    public Talent[] getTalentData(short s) {
        Message receiveMsg;
        Tool.debug("Talent.getTalentData() shopID=" + ((int) s));
        Message message = new Message(14018);
        message.putShort(s);
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        int i = receiveMsg.getShort();
        Talent[] talentArr = new Talent[i];
        Tool.debug("Talent.getTalentData()获取到商店天赋个数：" + i);
        for (int i2 = 0; i2 < i; i2++) {
            boolean z = receiveMsg.getBoolean();
            Talent talentFromBytes = fromBytes(receiveMsg);
            if (!z) {
                talentFromBytes.ranklevel = (byte) 0;
            }
            boolean z2 = receiveMsg.getBoolean();
            talentFromBytes.shopID = s;
            talentArr[i2] = talentFromBytes;
            if (z2) {
                Talent talentFromBytes2 = fromBytes(receiveMsg);
                talentFromBytes2.shopID = s;
                talentArr[i2].nextlevel = talentFromBytes2;
            }
        }
        return talentArr;
    }

    public void createLearnTalentUI(Player player, Talent talent, UIHandler uIHandler) {
        String desc;
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        if (talent.nextlevel != null && player.getLevel() >= talent.nextlevel.level) {
            Tool.addChoiceMenu(vector, GameText.STR_LEARN_BEGIN, vector2, UIDefine.EVENT_START_LEARN_TALENT);
        }
        Tool.addChoiceMenu(vector, GameText.getText(4), vector2, -1);
        Talent talent2 = talent.nextlevel;
        if (talent2 != null) {
            talent = talent2;
        }
        if (talent2 != null) {
            desc = talent.getDesc(player, true, MessageFrame.WIDTH_MAX);
        } else {
            desc = talent.getDesc(player, false, MessageFrame.WIDTH_MAX);
        }
        UIObject uIObj = UIObject.getUIObj(UIHandler.createAreaMessageWin(desc, Tool.getStringArrayByVector(vector), vector2, UIAction.getUIActionInstance(), (byte) 114, uIHandler));
        uIObj.setTalent(talent);
        uIObj.setPlayer(player);
    }

    public void refreshLearnTalentUI(UIHandler uIHandler, Talent talent) {
        String desc;
        Player player = uIHandler.getUIObject().getPlayer();
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        if (talent.nextlevel != null && player.getLevel() >= talent.nextlevel.level) {
            Tool.addChoiceMenu(vector, GameText.STR_LEARN_BEGIN, vector2, UIDefine.EVENT_START_LEARN_TALENT);
        }
        Tool.addChoiceMenu(vector, GameText.getText(4), vector2, -1);
        Talent talent2 = talent.nextlevel;
        Talent talent3 = talent2 != null ? talent2 : talent;
        if (talent2 != null) {
            desc = talent3.getDesc(player, true, MessageFrame.WIDTH_MAX);
        } else {
            desc = talent3.getDesc(player, false, MessageFrame.WIDTH_MAX);
        }
        UIHandler.updateAreaMessageWindowInfo(uIHandler, desc, Tool.getStringArrayByVector(vector), vector2);
        GTextArea gTextArea = (GTextArea) uIHandler.getGWidgetByEventType(1);
        if (gTextArea != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(PowerString.makeColorString(Utilities.manageString(GameText.STR_LEARN_SKILL_LV_SUCCESS, ((int) talent.ranklevel) + ""), 16777215));
            sb.append("\n");
            sb.append(desc);
            gTextArea.setAlertText(sb.toString());
            gTextArea.setAlertCount(40);
        }
    }

    public Talent learnTalent(UIHandler uIHandler, Player player, Talent talent) {
        PlayerBag playerBag;
        Message receiveMsg;
        if (!SafeLock.doSafeLockVerify()) {
            return null;
        }
        if (uIHandler == null || player == null || talent == null) {
            return null;
        }
        if (uIHandler.getUIObject() == null || (playerBag = player.bag) == null || !Model.checkEnoughMoney(talent.money1, talent.money2, talent.money3)) {
            return null;
        }
        Message message = new Message(14019);
        message.putShort(talent.shopID);
        message.putShort(talent.rankid);
        message.putByte(talent.ranklevel);
        Tool.debug("Talent.learnTalent()shopID=" + ((int) this.shopID) + ",  rankid=" + ((int) this.rankid) + ",  ranklevel=" + ((int) this.ranklevel));
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        byte b = receiveMsg.getByte();
        Tool.debug("Talent.learnTalent() result = " + ((int) b));
        if (b < 0) {
            UIHandler.errorMessage(receiveMsg.getString());
            return null;
        }
        if (b != 0) {
            return null;
        }
        int i = receiveMsg.getInt();
        int i2 = receiveMsg.getInt();
        int i3 = receiveMsg.getInt();
        byte b2 = receiveMsg.getByte();
        if (b2 > 0) {
            int i4 = 0;
            while (i4 < b2) {
                short s = receiveMsg.getShort();
                int i5 = receiveMsg.getInt();
                Tool.debug("Talent.learnTalent() 学习天赋消耗物品pos=" + ((int) s) + ",  num=" + i5);
                String str = playerBag.getBagItemBySlotPos(s).name;
                int iRemoveBagItemByPos = playerBag.removeBagItemByPos(s, i5);
                if (iRemoveBagItemByPos != 1) {
                    Tool.debug("Talent.learnTalent() 学习天赋消耗物品出错 result2=" + iRemoveBagItemByPos + ",  name=" + str + ",  pos=" + ((int) s) + ",  num=" + i5);
                } else {
                    Tool.debug("Talent.learnTalent() 学习天赋消耗物品成功name=" + str + ",  pos=" + ((int) s) + ",  num=" + i5);
                }
                i4++;
                playerBag = playerBag;
            }
        }
        boolean z = receiveMsg.getBoolean();
        Talent talentFromBytes = fromBytes(receiveMsg);
        talentFromBytes.shopID = talent.shopID;
        Tool.debug("Talent.learnTalent() newTalent,rankid= " + ((int) talentFromBytes.rankid) + ",ranklevel=" + ((int) talentFromBytes.ranklevel));
        if (z) {
            Talent talentFromBytes2 = fromBytes(receiveMsg);
            talentFromBytes2.shopID = talent.shopID;
            talentFromBytes.nextlevel = talentFromBytes2;
            Tool.debug("Talent.learnTalent() nextTalent,rankid= " + ((int) talentFromBytes2.rankid) + ",ranklevel=" + ((int) talentFromBytes2.ranklevel));
        }
        Model.setPlayerMoney(i, i2, i3, null);
        if (player.talentList == null) {
            Tool.error("Talent.learnTalent() talentList is null!!!!!!!!!!!!");
            return null;
        }
        player.learnTalent(talentFromBytes);
        player.checkHPMP();
        UIHandler.updateWorldPlayerInfoUI();
        UIAction.doMenuButton(UIHandler.EVENT_ALL_MENU_SYSTEM_REFLASH);
        return talentFromBytes;
    }

    public String getDesc(Player player, boolean z, int i) {
        short s;
        short s2;
        short s3;
        StringBuffer stringBuffer = new StringBuffer();
        Vector vector = new Vector();
        if (z) {
            stringBuffer.append("Vật liệu yêu cầu: \n");
            if (this.money1 > 0) {
                stringBuffer.append(PowerString.makeColorString(" " + Model.getMoneyText(11) + this.money1, 16776960));
                stringBuffer.append("\n");
            }
            if (this.money2 > 0) {
                stringBuffer.append(PowerString.makeColorString(" " + Model.getMoneyText(12) + this.money2, Utilities.COLOR_MONEY2));
                stringBuffer.append("\n");
            }
            if (this.money3 > 0) {
                stringBuffer.append(PowerString.makeColorString(" " + Model.getMoneyText(13) + this.money3, Utilities.COLOR_MONEY3));
                stringBuffer.append("\n");
            }
            if (this.material1 > 0) {
                int itemNumByID = player.bag.getItemNumByID(this.material1);
                stringBuffer.append(PowerString.makeColorString(this.itemName1 + " x " + this.count1, Define.getGradeColor(this.grade1)));
                if (this.count1 > itemNumByID) {
                    StringBuilder sb = new StringBuilder(" ");
                    sb.append(Utilities.manageString("(Hiện có %U)", itemNumByID + ""));
                    stringBuffer.append(PowerString.makeColorString(sb.toString(), 16711680));
                } else {
                    StringBuilder sb2 = new StringBuilder(" ");
                    sb2.append(Utilities.manageString("(Hiện có %U)", itemNumByID + ""));
                    stringBuffer.append(PowerString.makeColorString(sb2.toString(), 65280));
                }
                stringBuffer.append("\n");
            }
            if (this.material2 > 0) {
                int itemNumByID2 = player.bag.getItemNumByID(this.material2);
                stringBuffer.append(PowerString.makeColorString(this.itemName2 + " x " + this.count2, Define.getGradeColor(this.grade2)));
                if (this.count2 > itemNumByID2) {
                    StringBuilder sb3 = new StringBuilder(" ");
                    sb3.append(Utilities.manageString("(Hiện có %U)", itemNumByID2 + ""));
                    stringBuffer.append(PowerString.makeColorString(sb3.toString(), 16711680));
                } else {
                    StringBuilder sb4 = new StringBuilder(" ");
                    sb4.append(Utilities.manageString("(Hiện có %U)", itemNumByID2 + ""));
                    stringBuffer.append(PowerString.makeColorString(sb4.toString(), 65280));
                }
                stringBuffer.append("\n");
            }
            stringBuffer.append("------------------------------\n");
        }
        if (this.name != null) {
            stringBuffer.append(getName());
            stringBuffer.append("    " + getTalentTypeString(this.type));
            stringBuffer.append("\n");
        }
        if (this.maxTalentLevel > 0) {
            stringBuffer.append(GameText2.STR_TALENT_MAXTALENTLEVEL + this.maxTalentLevel);
            stringBuffer.append("\n");
        }
        int i2 = this.power1;
        if (i2 != 0 && (s3 = this.powerValue1) != 0) {
            vector.addElement(new Object[]{Define.getPowerDesc(i2, s3, this), new Integer(65280)});
        }
        int i3 = this.power2;
        if (i3 != 0 && (s2 = this.powerValue2) != 0) {
            vector.addElement(new Object[]{Define.getPowerDesc(i3, s2, this), new Integer(65280)});
        }
        int i4 = this.power3;
        if (i4 != 0 && (s = this.powerValue3) != 0) {
            vector.addElement(new Object[]{Define.getPowerDesc(i4, s, this), new Integer(65280)});
        }
        stringBuffer.append(Utilities.composeString(vector, i, 2));
        new Vector();
        return stringBuffer.toString();
    }

    public String getName() {
        StringBuilder sb = new StringBuilder();
        sb.append(PowerString.makeColorString(this.name, 16776960));
        sb.append(" (");
        sb.append(Utilities.manageString(GameText.getText(177), ((int) this.ranklevel) + ""));
        sb.append(")");
        return sb.toString();
    }

    public String getTalentTypeString(byte b) {
        if (b == 0) {
            return GameText2.STR_PLAYER_TALENT_ATTACK;
        }
        if (b == 1) {
            return GameText2.STR_PLAYER_TALENT_DEFENSE;
        }
        if (b != 2) {
            return "";
        }
        return GameText2.STR_PLAYER_TALENT_COMMON;
    }

    public Talent[] refreshShopData(Talent[] talentArr, Talent talent) {
        if (talentArr.length > 0 && talent != null) {
            int i = 0;
            while (true) {
                if (i >= talentArr.length) {
                    i = -1;
                    break;
                }
                if (talentArr[i].rankid == talent.rankid) {
                    break;
                }
                i++;
            }
            if (i != -1) {
                talentArr[i] = talent;
                return talentArr;
            }
        }
        return null;
    }

    public static void sortTalentlist(Vector vector) {
        Tool.debug("Talent.sortTalentlist() list.size=" + vector.size());
        int size = vector.size();
        Talent[] talentArr = new Talent[size];
        for (int i = 0; i < size; i++) {
            Talent talent = (Talent) vector.elementAt(i);
            talentArr[i] = talent;
            Tool.debug("Talent.sortTalentlist() list.elementAt(" + i + ")=" + ((int) talent.rankid) + ",   temp.ranklevel=" + ((int) talent.ranklevel));
        }
        int i2 = 0;
        while (true) {
            int i3 = size - 1;
            if (i2 >= i3) {
                break;
            }
            int i4 = 0;
            boolean z = false;
            while (i4 < i3 - i2) {
                Talent talent2 = talentArr[i4];
                short s = talent2.rankid;
                int i5 = i4 + 1;
                Talent talent3 = talentArr[i5];
                if (s > talent3.rankid) {
                    talentArr[i4] = talent3;
                    talentArr[i5] = talent2;
                    z = true;
                }
                i4 = i5;
            }
            if (!z) {
                break;
            } else {
                i2++;
            }
        }
        for (int i6 = 0; i6 < size; i6++) {
            vector.setElementAt(talentArr[i6], i6);
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("编号(rankid):" + ((int) this.rankid) + "\n");
        stringBuffer.append("阶段(ranklevel):" + ((int) this.ranklevel) + "\n");
        stringBuffer.append("类型(type):" + ((int) this.type) + "\n");
        stringBuffer.append("名字(name):" + this.name + "\n");
        stringBuffer.append("图标名(icon):" + this.icon + "\n");
        stringBuffer.append("解锁等级(level):" + ((int) this.level) + "\n");
        stringBuffer.append("关联技能ID(skillid):" + this.skillid + "\n");
        stringBuffer.append("等级(skillLevel):" + ((int) this.skillLevel) + "\n");
        stringBuffer.append("最大阶段(maxTalentLevel):" + this.maxTalentLevel + "\n");
        stringBuffer.append("升级消耗的道具1的ID(material1):" + this.material1 + "\n");
        stringBuffer.append("升级消耗的道具1的数量(count1):" + this.count1 + "\n");
        stringBuffer.append("升级消耗的道具2的ID(material2):" + this.material2 + "\n");
        stringBuffer.append("升级消耗的道具2的数量(count2):" + this.count2 + "\n");
        stringBuffer.append("升级消耗的黄金(money1):" + this.money1 + "\n");
        stringBuffer.append("升级消耗的金叶(money2):" + this.money2 + "\n");
        stringBuffer.append("升级消耗的铜币(money3):" + this.money3 + "\n");
        stringBuffer.append("描述(info):" + this.info + "\n");
        stringBuffer.append("效果1(power1):" + this.power1 + "\n");
        stringBuffer.append("效果值1(powerValue1):" + ((int) this.powerValue1) + "\n");
        stringBuffer.append("效果2(power2):" + this.power2 + "\n");
        stringBuffer.append("效果值2(powerValue2):" + ((int) this.powerValue2) + "\n");
        stringBuffer.append("效果3(power3):" + this.power3 + "\n");
        stringBuffer.append("效果值3(powerValue3):" + ((int) this.powerValue3) + "\n");
        return stringBuffer.toString();
    }
}
