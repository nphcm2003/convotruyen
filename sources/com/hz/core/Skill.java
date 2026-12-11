package com.hz.core;

import com.hz.actor.Model;
import com.hz.actor.MyPet;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.main.GameText;
import com.hz.main.GameText2;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.SafeLock;
import com.hz.net.Message;
import com.hz.string.PowerString;
import com.hz.ui.UIAction;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.util.Vector;
import kotlin.UShort;

/* JADX INFO: loaded from: classes2.dex */
public class Skill {
    public static final byte SKILL_ATK_TYPE = 1;
    public byte addLevel;
    public byte anime1;
    public short anime2;
    public short anime3;
    public byte area;
    public int atk_time;
    public byte formationtyep;
    public byte iconIndex;
    public int id;
    public String info;
    public boolean isDefault;
    public boolean isLearnByBook;
    public byte level;
    public int money1;
    public int money2;
    public int money3;
    public String name;
    public byte position;
    public short power1;
    public short power2;
    public short power3;
    public short powerValue1;
    public short powerValue2;
    public short powerValue3;
    public int reqJob;
    public short reqLevel;
    public int round;
    public byte skillAtkType;
    public byte skillId;
    public byte skillWeapon;
    public int sp;
    public byte statusBit1;
    public byte statusBit2;
    public byte statusBit3;
    public byte teamcount;
    public byte type;
    public int useHP;
    public int useMP;
    public static int[] DELETE_SKILL_MONEY = {12, 0};
    public static boolean isformationopen = false;
    public static final Skill DUMMY_SKILL = new Skill();

    public static String getDelSkillMoneyStr() {
        int i = DELETE_SKILL_MONEY[1];
        if (i <= 0) {
            return "";
        }
        return PowerString.makeColorString(Utilities.manageString(GameText.STR_CONDITION_NEED, Model.getMoneyText(DELETE_SKILL_MONEY[0]) + i), 16711680);
    }

    public String getRealLevelInfo() {
        if (this.addLevel > 0) {
            return Utilities.manageString(GameText.getText(177), (this.level - this.addLevel) + "+" + ((int) this.addLevel));
        }
        return Utilities.manageString(GameText.getText(177), ((int) this.level) + "");
    }

    public boolean isAddSkill() {
        byte b = this.addLevel;
        return b > 0 && this.level - b <= 0;
    }

    public static Skill fromBytes(Message message) {
        Skill skill = new Skill();
        fromBaseBytes(message, skill);
        return skill;
    }

    public static Skill fromShopBytes(Message message) {
        Skill skill = new Skill();
        fromBaseBytes(message, skill);
        fromShopBytes(message, skill);
        return skill;
    }

    public static Skill fromShopBytes(Message message, Skill skill) {
        try {
            skill.sp = message.getShort() & UShort.MAX_VALUE;
            skill.money1 = message.getShort() & UShort.MAX_VALUE;
            skill.money2 = message.getShort() & UShort.MAX_VALUE;
            skill.money3 = message.getInt();
            skill.reqJob = message.getByte();
            skill.reqLevel = message.getByte();
        } catch (Exception unused) {
        }
        return skill;
    }

    public static Skill fromBaseBytes(Message message, Skill skill) {
        try {
            skill.id = message.getShort() & UShort.MAX_VALUE;
            skill.level = message.getByte();
            skill.name = message.getString();
            skill.type = message.getByte();
            skill.info = message.getString();
            skill.skillWeapon = message.getByte();
            skill.power1 = Tool.byte2short(message.getByte());
            skill.powerValue1 = message.getShort();
            skill.power2 = Tool.byte2short(message.getByte());
            skill.powerValue2 = message.getShort();
            skill.power3 = Tool.byte2short(message.getByte());
            skill.powerValue3 = message.getShort();
            if (skill.type != 1) {
                skill.skillAtkType = message.getByte();
                skill.area = message.getByte();
                skill.round = message.getByte();
                skill.atk_time = message.getByte();
                skill.useMP = message.getShort() & UShort.MAX_VALUE;
                skill.useHP = message.getShort() & UShort.MAX_VALUE;
                skill.anime1 = message.getByte();
                skill.anime2 = message.getShort();
                skill.anime3 = message.getShort();
                skill.position = message.getByte();
                skill.statusBit1 = message.getByte();
                skill.statusBit2 = message.getByte();
                skill.statusBit3 = message.getByte();
            }
            skill.isLearnByBook = message.getBoolean();
        } catch (Exception unused) {
        }
        return skill;
    }

    public Skill getClone() {
        Skill skill = new Skill();
        skill.id = this.id;
        skill.level = this.level;
        skill.name = this.name;
        skill.type = this.type;
        skill.info = this.info;
        skill.sp = this.sp;
        skill.money1 = this.money1;
        skill.money2 = this.money2;
        skill.money3 = this.money3;
        skill.reqJob = this.reqJob;
        skill.reqLevel = this.reqLevel;
        skill.anime1 = this.anime1;
        skill.anime2 = this.anime2;
        skill.anime3 = this.anime3;
        skill.skillWeapon = this.skillWeapon;
        skill.skillAtkType = this.skillAtkType;
        skill.atk_time = this.atk_time;
        skill.area = this.area;
        skill.position = this.position;
        skill.useMP = this.useMP;
        skill.useHP = this.useHP;
        skill.round = this.round;
        skill.power1 = this.power1;
        skill.powerValue1 = this.powerValue1;
        skill.statusBit1 = this.statusBit1;
        skill.power2 = this.power2;
        skill.powerValue2 = this.powerValue2;
        skill.statusBit2 = this.statusBit2;
        skill.power3 = this.power3;
        skill.powerValue3 = this.powerValue3;
        skill.statusBit3 = this.statusBit3;
        skill.isLearnByBook = this.isLearnByBook;
        return skill;
    }

    public int get(int i) {
        if (i != 1) {
            return 0;
        }
        return this.skillAtkType;
    }

    public int getMoney() {
        int i = this.money1;
        if (i > 0) {
            return i;
        }
        int i2 = this.money2;
        if (i2 > 0) {
            return i2;
        }
        int i3 = this.money3;
        if (i3 > 0) {
            return i3;
        }
        return 0;
    }

    public int getMoneyType() {
        if (this.money1 > 0) {
            return 11;
        }
        return this.money2 > 0 ? 12 : 13;
    }

    public int getMoneyIcon() {
        if (this.money1 > 0) {
            return 0;
        }
        return this.money2 > 0 ? 1 : 2;
    }

    public int getPowerValue(int i) {
        int i2 = this.power1 == i ? this.powerValue1 : 0;
        if (this.power2 == i) {
            i2 += this.powerValue2;
        }
        return this.power3 == i ? i2 + this.powerValue3 : i2;
    }

    public boolean isRebornSkill() {
        short s;
        short s2;
        short s3 = this.power1;
        return s3 == 80 || s3 == 97 || (s = this.power2) == 80 || s == 97 || (s2 = this.power3) == 80 || s2 == 97;
    }

    public boolean isEnoughHP(Player player) {
        if (this.useHP <= 0) {
            return true;
        }
        return player != null && player.get(2) >= this.useHP + 1;
    }

    public String getName() {
        StringBuilder sb = new StringBuilder();
        sb.append(PowerString.makeColorString(this.name, 16776960));
        sb.append(" (");
        sb.append(Utilities.manageString(GameText.getText(177), ((int) this.level) + ""));
        sb.append(")");
        return sb.toString();
    }

    public String getDesc(boolean z) {
        return getDesc(z, -1);
    }

    public String getDesc(boolean z, int i) {
        String string;
        String string2;
        String string3;
        StringBuffer stringBuffer = new StringBuffer();
        Vector vector = new Vector();
        if (z) {
            if (this.money1 > 0) {
                StringBuilder sb = new StringBuilder("");
                sb.append(PowerString.makeColorString(" " + Model.getMoneyText(11) + this.money1, 16776960));
                string2 = sb.toString();
            } else {
                string2 = "";
            }
            if (this.money2 > 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string2);
                sb2.append(PowerString.makeColorString(" " + Model.getMoneyText(12) + this.money2, Utilities.COLOR_MONEY2));
                string2 = sb2.toString();
            }
            if (this.money3 > 0) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(string2);
                sb3.append(PowerString.makeColorString(" " + Model.getMoneyText(13) + this.money3, Utilities.COLOR_MONEY3));
                string2 = sb3.toString();
            }
            if (!Tool.isNullText(string2)) {
                stringBuffer.append(Utilities.manageString(GameText.STR_SKILL_GETD_DESC_COST, string2 + "\n"));
            }
            if (this.sp > 0) {
                stringBuffer.append(Utilities.manageString(GameText.STR_SKILL_GETD_DESC_NEED_SP, this.sp + ""));
            }
            if (this.reqLevel == 0) {
                string3 = "";
            } else if (GameWorld.myPlayer.getLevel() < ((byte) this.reqLevel)) {
                StringBuilder sb4 = new StringBuilder("");
                sb4.append(PowerString.makeColorString(Utilities.manageString(GameText.STR_SKILL_GETD_DESC_LEVEL, ((int) this.reqLevel) + ""), 16711680));
                string3 = sb4.toString();
            } else {
                StringBuilder sb5 = new StringBuilder("");
                sb5.append(Utilities.manageString(GameText.STR_SKILL_GETD_DESC_LEVEL, ((int) this.reqLevel) + ""));
                string3 = sb5.toString();
            }
            if (!Tool.isNullText(string3)) {
                stringBuffer.append(Utilities.manageString(GameText.STR_SKILL_GETD_DESC_NEED, string3 + "") + "\n");
            }
        }
        if (this.name != null) {
            stringBuffer.append(getName());
            stringBuffer.append("    " + Define.getSkillTypeString(this.type));
            stringBuffer.append("\n");
        }
        if (this.type != 1) {
            stringBuffer.append(Define.getSkillAreaString(this.area));
            stringBuffer.append("    " + Define.getAtkTypeString(this.skillAtkType) + "\n");
        }
        short s = this.power1;
        if (s != 0) {
            short s2 = this.powerValue1;
            if (s2 != 0) {
                String powerDesc = Define.getPowerDesc(s, s2, this);
                if (this.statusBit1 != 0) {
                    powerDesc = powerDesc + "," + Define.getBufferString(this.statusBit1);
                }
                vector.addElement(new Object[]{powerDesc, new Integer(65280)});
            } else {
                byte b = this.statusBit1;
                if (b != 0) {
                    vector.addElement(new Object[]{Define.getBufferString(b), new Integer(65280)});
                }
            }
        }
        short s3 = this.power2;
        if (s3 != 0) {
            short s4 = this.powerValue2;
            if (s4 != 0) {
                String powerDesc2 = Define.getPowerDesc(s3, s4, this);
                if (this.statusBit2 != 0) {
                    powerDesc2 = powerDesc2 + "," + Define.getBufferString(this.statusBit2);
                }
                vector.addElement(new Object[]{powerDesc2, new Integer(65280)});
            } else {
                byte b2 = this.statusBit2;
                if (b2 != 0) {
                    vector.addElement(new Object[]{Define.getBufferString(b2), new Integer(65280)});
                }
            }
        }
        short s5 = this.power3;
        if (s5 != 0) {
            short s6 = this.powerValue3;
            if (s6 != 0) {
                String powerDesc3 = Define.getPowerDesc(s5, s6, this);
                if (this.statusBit3 != 0) {
                    powerDesc3 = powerDesc3 + "," + Define.getBufferString(this.statusBit3);
                }
                vector.addElement(new Object[]{powerDesc3, new Integer(65280)});
            } else {
                byte b3 = this.statusBit3;
                if (b3 != 0) {
                    vector.addElement(new Object[]{Define.getBufferString(b3), new Integer(65280)});
                }
            }
        }
        if (this.round > 0) {
            vector.addElement(new Object[]{Utilities.manageString(GameText.STR_ITEM_GET_LAST_ROUND, this.round + ""), null});
        }
        int i2 = this.atk_time;
        if (i2 != 0) {
            vector.addElement(new Object[]{Utilities.manageString(GameText.STR_ITEM_COM_ATK_TIME, (i2 > 0 ? "+" : "") + this.atk_time), null});
        }
        if (this.useMP != 0) {
            StringBuilder sb6 = new StringBuilder(" ");
            sb6.append(Utilities.manageString(GameText.STR_SKILL_GETD_DESC_USE_MP, this.useMP + ""));
            string = sb6.toString();
        } else {
            string = "";
        }
        if (this.useHP != 0) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(string);
            sb7.append(" ");
            sb7.append(Utilities.manageString(GameText.STR_SKILL_GETD_DESC_USE_HP, this.useHP + ""));
            string = sb7.toString();
        }
        if (!Tool.isNullText(string)) {
            vector.addElement(new Object[]{Utilities.manageString(GameText.STR_SKILL_GETD_DESC_EXPEND, string), null});
        }
        byte b4 = this.skillWeapon;
        if (b4 > 0) {
            String strManageString = Utilities.manageString(GameText.STR_SKILL_GETD_DESC_WEAPON, Define.getSkillWeaponString(b4));
            if (!isValidSkillWeapon(GameWorld.myPlayer.get(71), GameWorld.myPlayer.get(72), this)) {
                vector.addElement(new Object[]{strManageString, new Integer(16711680)});
            } else {
                vector.addElement(new Object[]{strManageString, null});
            }
        }
        stringBuffer.append(Utilities.composeString(vector, i, 2));
        new Vector();
        if (this.info != null) {
            stringBuffer.append(this.info + "\n");
        }
        return stringBuffer.toString();
    }

    public static boolean isCanUse(Player player, Skill skill, StringBuffer stringBuffer) {
        if (player == null || skill == null) {
            return false;
        }
        if (player.get(3) < skill.useMP) {
            if (stringBuffer != null) {
                stringBuffer.append(GameText.STR_SKILL_LACK_MP);
            }
            return false;
        }
        if (!skill.isEnoughHP(player)) {
            if (stringBuffer != null) {
                stringBuffer.append(GameText.STR_SKILL_LACK_HP);
            }
            return false;
        }
        if (player.getType() != 3) {
            return true;
        }
        int i = player.get(71);
        int i2 = player.get(72);
        if (skill.type == 3 && ((i == -400 && i2 == -400) || ((i == -400 && i2 == -1) || (i == -1 && i2 == -400)))) {
            if (stringBuffer != null) {
                stringBuffer.append(GameText.STR_SKILL_WEAPON_DESTROY);
            }
            return false;
        }
        if (isValidSkillWeapon(i, i2, skill)) {
            return true;
        }
        if (stringBuffer != null) {
            stringBuffer.append(GameText.STR_SKILL_WEAPON_DISCREPANCIES);
        }
        return false;
    }

    public static boolean isValidSkillWeapon(int i, int i2, Skill skill) {
        switch (skill.skillWeapon) {
            case 1:
                if (!Define.isNullHand(i, i2) && !Define.isValidSword(i, i2) && !Define.isValidBlade(i, i2) && !Define.isValidHeavy(i, i2) && !Define.isValidLance(i, i2)) {
                    return false;
                }
            case 0:
                return true;
            case 2:
                return Define.isValidOneSword(i, i2) || Define.isValidOneBlade(i, i2);
            case 3:
                return Define.isValidTwoSword(i, i2) || Define.isValidTwoBlade(i, i2) || Define.isValidTwoHeavy(i, i2) || Define.isValidLance(i, i2);
            case 4:
                return Define.isValidCrossrow(i, i2) || Define.isValidBow(i, i2);
            case 5:
                return Define.isOneHandWeapon(i, i2) || Define.isNullHand(i, i2);
            case 6:
                return Define.isOneHandWeapon(i, i2) && Define.isValidOneSword(i, i2);
            case 7:
                return i == 13 && i2 == 13;
            case 8:
                return Define.isValidTwoSword(i, i2);
            case 9:
                return Define.isValidBlade(i, i2);
            case 10:
                return i == 15 && i2 == 15;
            case 11:
                return Define.isValidTwoBlade(i, i2);
            case 12:
                return Define.isValidTwoHeavy(i, i2);
            case 13:
                return Define.isValidLance(i, i2);
            case 14:
                return Define.isValidCrossrow(i, i2);
            case 15:
                return i == 21 && i2 == 21;
            case 16:
                return Define.isValidTwoCrossrow(i, i2);
            case 17:
                return Define.isValidBow(i, i2);
            case 18:
                return Define.isNullHand(i, i2);
            case 19:
                return Define.isValidStaff(i, i2);
            case 20:
                return Define.isValidSword(i, i2);
            case 21:
                return Define.isOneHandWeapon(i, i2) && Define.isValidOneBlade(i, i2);
            case 22:
                return Define.isValidBall(i, i2);
            case 23:
                return Define.isValidGun(i, i2);
            case 24:
                return i == 35 && i2 == 35;
            case 25:
                return Define.isValidTwoGun(i, i2);
            case 26:
                return Define.isValidHammer(i, i2);
            case 27:
                return i == 37 && i2 == 37;
            case 28:
                return Define.isValidTwoHammer(i, i2);
            case 29:
                return Define.isValidFan(i, i2);
            default:
                return false;
        }
    }

    public static boolean doUseLearnSkillItem(UIHandler uIHandler, Item item, boolean z, MyPet myPet, Item item2) {
        PlayerBag playerBag;
        short s;
        Message receiveMsg;
        String str;
        Message receiveMsg2;
        byte b;
        String name;
        Player player = GameWorld.myPlayer;
        if (player != null && (playerBag = player.bag) != null && SafeLock.doSafeLockVerify() && uIHandler != null && item != null) {
            Message message = new Message(UIHandler.EVENT_WARTOP_LIST_WINDOW);
            message.putShort(item.slotPos);
            if (!z) {
                s = -1;
            } else {
                if (myPet == null || item2 == null) {
                    UIHandler.alertMessage(GameText.STR_PET_ENTER_DETAIL_USE);
                    return false;
                }
                s = item2.slotPos;
            }
            message.putShort(s);
            if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
                return false;
            }
            StringBuffer stringBuffer = new StringBuffer();
            receiveMsg.getInt();
            receiveMsg.getByte();
            int i = receiveMsg.getInt();
            short s2 = receiveMsg.getShort();
            byte b2 = receiveMsg.getByte();
            Skill skillFromBytes = receiveMsg.getByte() > 0 ? fromBytes(receiveMsg) : null;
            String text = GameText.getText(214);
            if (z) {
                text = GameText.getText(77);
            }
            String string = "";
            if (b2 == 1) {
                if (skillFromBytes == null) {
                    name = "";
                } else {
                    name = skillFromBytes.getName();
                }
                stringBuffer.append(Utilities.manageString(GameText.STR_USE_LEARN_SKILL_ITEM_NEW, new String[]{text, name, i + ""}));
            } else {
                if (skillFromBytes == null) {
                    str = "";
                } else {
                    str = skillFromBytes.name;
                }
                stringBuffer.append(Utilities.manageString(GameText.STR_USE_LEARN_SKILL_ITEM_ADD, new String[]{text, str, ((int) b2) + "", i + ""}));
            }
            if (skillFromBytes != null) {
                stringBuffer.append(skillFromBytes.getDesc(false));
            }
            if (UIHandler.waitForTwiceSureUI(GameText.getText(15), stringBuffer.toString(), 6) == 10) {
                short subType = uIHandler.getSubType();
                if (subType != 0 && subType != 1) {
                    uIHandler.close();
                }
                Message message2 = new Message(UIHandler.EVENT_WARTOP_LIB);
                message2.putInt(s2);
                message2.putByte(b2);
                message2.putBoolean(true);
                message2.putShort(item.slotPos);
                message2.putShort(s);
                if (!MsgHandler.waitForRequest(message2) || (receiveMsg2 = MsgHandler.getReceiveMsg()) == null) {
                    return false;
                }
                int i2 = receiveMsg2.getInt();
                Skill skillFromBytes2 = fromBytes(receiveMsg2);
                if (receiveMsg2.getBoolean()) {
                    b = receiveMsg2.getByte();
                    skillFromBytes2.addLevel = b;
                } else {
                    b = 0;
                }
                if (skillFromBytes2 == null) {
                    return false;
                }
                if (z) {
                    myPet.learnSkill(skillFromBytes2);
                    myPet.sp = i2;
                    myPet.checkHPMP();
                } else {
                    player.learnSkill(skillFromBytes2);
                    player.sp = i2;
                    player.checkHPMP();
                }
                UIHandler.updateWorldPlayerInfoUI();
                byte b3 = receiveMsg2.getByte();
                short s3 = receiveMsg2.getShort();
                if (b3 > 0) {
                    playerBag.removeBagItemByPos(s3, b3);
                }
                UIHandler parent = uIHandler.getParent();
                if (parent != null) {
                    parent.notifyLayerAction(50);
                }
                UIHandler.updateDataToPlayerEquipUI(UIHandler.getUIByType(2), GameWorld.myPlayer, false);
                if (b > 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(PowerString.makeColorString(skillFromBytes2.name + "(" + (skillFromBytes2.level - b) + "+" + ((int) b) + ")", 65280));
                    sb.append("\n");
                    string = sb.toString();
                }
                UIHandler.alertMessage(string + skillFromBytes2.getDesc(false));
                return true;
            }
        }
        return false;
    }

    public static Skill doLearnSkill(UIHandler uIHandler, Player player, Skill skill) {
        UIObject uIObject;
        Message receiveMsg;
        Skill skillFromBytes;
        if (!SafeLock.doSafeLockVerify() || uIHandler == null || player == null || skill == null || (uIObject = uIHandler.getUIObject()) == null || !Model.checkEnoughMoney(skill.money1, skill.money2, skill.money3) || !MsgHandler.waitForRequest(MsgHandler.createLearnSkill(GameWorld.shopID, skill)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        byte b = receiveMsg.getByte();
        if (b < 0) {
            UIHandler.errorMessage(receiveMsg.getString());
            return null;
        }
        int i = 0;
        if (b == 1) {
            Object[] shopSkillList = GameWorld.getShopSkillList(GameWorld.shopID);
            uIObject.setPageObjList((Vector) shopSkillList[0]);
            uIObject.object = shopSkillList[1];
            uIHandler.notifyLayerAction(109);
            UIHandler.alertMessage(GameText.STR_COUNTRY_PRICE_ADUST);
            return null;
        }
        if (b != 0) {
            return null;
        }
        int i2 = receiveMsg.getInt();
        int i3 = receiveMsg.getInt();
        int i4 = receiveMsg.getInt();
        int i5 = receiveMsg.getInt();
        int i6 = receiveMsg.getInt();
        Skill skillFromShopBytes = receiveMsg.getByte() > 0 ? fromShopBytes(receiveMsg) : null;
        player.sp = i3;
        Model.setPlayerMoney(i4, i5, i6, null);
        Vector pageObjList = uIObject.getPageObjList();
        if (pageObjList == null) {
            return null;
        }
        while (true) {
            if (i >= pageObjList.size()) {
                skillFromBytes = null;
                i = -1;
                break;
            }
            skillFromBytes = (Skill) pageObjList.elementAt(i);
            if (skillFromBytes != null && skillFromBytes.id == i2) {
                break;
            }
            i++;
        }
        if (receiveMsg.getBoolean()) {
            skillFromBytes = fromBytes(receiveMsg);
            skillFromBytes.addLevel = receiveMsg.getByte();
        }
        if (i == -1 || skillFromBytes == null) {
            return null;
        }
        player.learnSkill(skillFromBytes);
        player.checkHPMP();
        UIHandler.updateWorldPlayerInfoUI();
        if (skillFromShopBytes != null) {
            if (skillFromShopBytes.id != skillFromBytes.id) {
                return null;
            }
            pageObjList.removeElementAt(i);
            pageObjList.insertElementAt(skillFromShopBytes, i);
        }
        return skillFromShopBytes != null ? skillFromShopBytes : skill;
    }

    public static boolean doDropSkill(Player player, Skill skill) {
        Message receiveMsg;
        if (!SafeLock.doSafeLockVerify() || player == null || skill == null) {
            return false;
        }
        String delSkillMoneyStr = getDelSkillMoneyStr();
        if (UIHandler.waitForTwiceSureUI(GameText.getText(13), Utilities.manageString(GameText.STR_SKILL_DROP_ASK, new String[]{skill.name, "\n" + delSkillMoneyStr + "\n" + skill.getDesc(false, MessageFrame.WIDTH_MAX)}), 6) == 20) {
            return false;
        }
        int[] moneyArrayValue = GameWorld.getMoneyArrayValue(DELETE_SKILL_MONEY);
        if (!Model.checkEnoughMoney(moneyArrayValue[0], moneyArrayValue[1], moneyArrayValue[2])) {
            return false;
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createDropSkill(skill.id, player.getType() == 4 ? (byte) 1 : (byte) 0)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        int i = receiveMsg.getInt();
        int i2 = receiveMsg.getInt();
        int i3 = receiveMsg.getInt();
        int i4 = receiveMsg.getInt();
        int i5 = receiveMsg.getInt();
        Skill skillByID = player.getSkillByID(i);
        if (skillByID == null) {
            return false;
        }
        if (receiveMsg.getBoolean()) {
            Skill skillFromBytes = fromBytes(receiveMsg);
            skillFromBytes.addLevel = receiveMsg.getByte();
            player.learnSkill(skillFromBytes);
        } else {
            player.removeSkill(skillByID);
        }
        player.sp = i2;
        player.checkHPMP();
        Model.setPlayerMoney(i3, i4, i5, null);
        UIHandler.updateWorldPlayerInfoUI();
        return true;
    }

    public static boolean doDropSkillOneLevel(Player player, Skill skill) {
        Message receiveMsg;
        if (!SafeLock.doSafeLockVerify() || player == null || skill == null) {
            return false;
        }
        String delSkillMoneyStr = getDelSkillMoneyStr();
        if (UIHandler.waitForTwiceSureUI(GameText.getText(13), Utilities.manageString(GameText.STR_PLAYER_DROP_SKILL_ONE_ASK, new String[]{skill.name, "\n" + delSkillMoneyStr + "\n" + skill.getDesc(false, MessageFrame.WIDTH_MAX)}), 6) == 20) {
            return false;
        }
        int[] moneyArrayValue = GameWorld.getMoneyArrayValue(DELETE_SKILL_MONEY);
        if (!Model.checkEnoughMoney(moneyArrayValue[0], moneyArrayValue[1], moneyArrayValue[2])) {
            return false;
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createDropSkillOneLevel(skill.id, player.getType() == 4 ? (byte) 1 : (byte) 0)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        int i = receiveMsg.getInt();
        int i2 = receiveMsg.getInt();
        int i3 = receiveMsg.getInt();
        int i4 = receiveMsg.getInt();
        int i5 = receiveMsg.getInt();
        Skill skillByID = player.getSkillByID(i);
        if (skillByID == null) {
            return false;
        }
        if (receiveMsg.getBoolean()) {
            Skill skillFromBytes = fromBytes(receiveMsg);
            skillFromBytes.addLevel = receiveMsg.getByte();
            player.learnSkill(skillFromBytes);
        } else {
            player.removeSkill(skillByID);
        }
        player.sp = i2;
        player.checkHPMP();
        Model.setPlayerMoney(i3, i4, i5, null);
        UIHandler.updateWorldPlayerInfoUI();
        return true;
    }

    public static boolean doSetAutoSkill(Player player, Skill skill) {
        if (player == null || skill == null) {
            return false;
        }
        boolean z = player.isAutoSkill(skill.id) < 0;
        if (!MsgHandler.waitForRequest(MsgHandler.createAutoSkillMsg(player, skill.id, z))) {
            return false;
        }
        if (z) {
            player.setAutoSkillActive(skill.id);
        } else {
            player.setAutoSkillInvalid(skill.id);
        }
        return true;
    }

    public static boolean doMenuButton(UIHandler uIHandler, Player player, Skill skill, int i) {
        boolean zDoPlayerSetSkillInitiative = false;
        if (uIHandler != null && player != null && skill != null) {
            if (i != -1) {
                if (i == 11019) {
                    if (skill.type == 4) {
                        UIHandler.alertMessage(skill.getFormationInfo());
                    } else {
                        UIHandler.alertMessage(GameText.STR_SKILL_INFO, skill.getDesc(false, MessageFrame.WIDTH_MAX), 6, true);
                    }
                } else if (i == 11020) {
                    if (skill.type == 4) {
                        zDoPlayerSetSkillInitiative = doForGetFormation(player, skill);
                    } else {
                        doDropSkillMenu(player, skill, uIHandler, false);
                    }
                } else {
                    if (i == 11021) {
                        Skill skillDoLearnSkill = doLearnSkill(uIHandler, player, skill);
                        zDoPlayerSetSkillInitiative = skillDoLearnSkill != null;
                        uIHandler.getUIObject().setSkill(skillDoLearnSkill);
                        if (uIHandler.getParent() != null && zDoPlayerSetSkillInitiative) {
                            uIHandler.getParent().notifyLayerAction(109);
                        }
                        return zDoPlayerSetSkillInitiative;
                    }
                    if (i == 11022) {
                        zDoPlayerSetSkillInitiative = doSetAutoSkill(player, skill);
                    } else if (i == 11039) {
                        if (skill.type == 4) {
                            zDoPlayerSetSkillInitiative = doSetDefaultFormation(player, skill);
                        } else if (player.autoSkillID_Initiative == skill.id) {
                            zDoPlayerSetSkillInitiative = doPlayerCancelSkillInitiative(player, skill);
                        } else {
                            zDoPlayerSetSkillInitiative = doPlayerSetSkillInitiative(player, skill);
                        }
                    }
                }
            }
            if (zDoPlayerSetSkillInitiative) {
                uIHandler.notifyLayerAction(109);
            }
        }
        return zDoPlayerSetSkillInitiative;
    }

    public static void doDropSkillMenu(Player player, Skill skill, UIHandler uIHandler, boolean z) {
        if (z && skill == null) {
            if (uIHandler != null) {
                uIHandler.close();
                return;
            }
            return;
        }
        if (player == null || uIHandler == null || skill == null) {
            return;
        }
        boolean z2 = (uIHandler.getType() != 52 || GameWorld.myPlayer.getPet() == player) && (uIHandler.getType() != 3 || GameWorld.myPlayer == player) && uIHandler.getType() != 127;
        Vector vector = new Vector();
        vector.addElement(GameText.getText(4));
        if (z2 && skill.type != 4) {
            if (skill.level > 1) {
                vector.addElement(GameText.STR_ONE_DROP);
            }
            vector.addElement(GameText.STR_ALL_DROP);
        }
        if (z) {
            UIHandler.updateAreaMessageWindowInfo(uIHandler, skill.getDesc(false, MessageFrame.WIDTH_MAX), Tool.getStringArrayByVector(vector), new Object[]{player, skill});
        } else {
            UIHandler.createAreaMessageWin(skill.getDesc(false, MessageFrame.WIDTH_MAX), Tool.getStringArrayByVector(vector), new Object[]{player, skill}, UIAction.getUIActionInstance(), (byte) 44, uIHandler);
        }
    }

    public static void doPlayerSkillDropSelect(Player player, Skill skill, UIHandler uIHandler, String str) {
        UIHandler parent;
        boolean zDoMenuButton;
        if (player == null || skill == null || uIHandler == null || (parent = uIHandler.getParent()) == null) {
            return;
        }
        if (str.equals(GameText.STR_ALL_DROP)) {
            zDoMenuButton = doDropSkill(player, skill);
        } else if (str.equals(GameText.STR_ONE_DROP)) {
            zDoMenuButton = doDropSkillOneLevel(player, skill);
        } else if (str.equals(GameText.getText(11)) || str.equals(GameText.getText(12))) {
            if (skill.type == 4) {
                zDoMenuButton = doSetDefaultFormation(player, skill);
            } else {
                zDoMenuButton = doMenuButton(uIHandler, player, skill, UIHandler.EVENT_ALL_SKILL_AUTO_SET);
            }
        } else if (str.equals(GameText.STR_SKILL_INITIATIVE_SET) || str.equals(GameText.STR_SKILL_INITIATIVE_CANCEL)) {
            zDoMenuButton = doMenuButton(uIHandler, player, skill, UIHandler.EVENT_ALL_SKILL_AUTO_INITIATIVE);
        } else {
            zDoMenuButton = str.equals(GameText2.STR_FORGET_FORMATION) ? doForGetFormation(player, skill) : false;
        }
        if (zDoMenuButton) {
            parent.notifyLayerAction(109);
        }
        doDropSkillMenu(player, player.getSkillByID(skill.id), uIHandler, true);
    }

    public static boolean doPlayerSetSkillInitiative(Player player, Skill skill) {
        if (player == null || skill == null) {
            return false;
        }
        Message message = new Message(UIHandler.EVENT_WARTOP_LIB_NAME);
        message.putByte((player == null || player.getType() != 4) ? (byte) 0 : (byte) 1);
        message.putInt(skill.id);
        if (!MsgHandler.waitForRequest(message) || MsgHandler.getReceiveMsg() == null) {
            return false;
        }
        player.autoSkillID_Initiative = skill.id;
        UIHandler.alertMessage(Utilities.manageString(GameText.STR_SKILL_INITIATIVE_SUCCESS, skill.name));
        return true;
    }

    public static boolean doPlayerCancelSkillInitiative(Player player, Skill skill) {
        if (player == null || skill == null) {
            return false;
        }
        Message message = new Message(UIHandler.EVENT_WARTOP_LIB_INFO);
        message.putByte((player == null || player.getType() != 4) ? (byte) 0 : (byte) 1);
        if (!MsgHandler.waitForRequest(message) || MsgHandler.getReceiveMsg() == null) {
            return false;
        }
        player.autoSkillID_Initiative = -1;
        UIHandler.alertMessage(GameText.STR_SKILL_INITIATIVE_FAIL);
        return true;
    }

    public static void updatePlayerSkill(Message message) {
        Player player;
        if (message == null || (player = GameWorld.myPlayer) == null) {
            return;
        }
        player.skillList = MsgHandler.processDataPlayerSkillMsg(message, true);
        int i = message.getByte();
        player.autoSkillID = new short[i];
        for (int i2 = 0; i2 < i; i2++) {
            player.autoSkillID[i2] = message.getShort();
        }
        player.autoSkillID_Initiative = message.getShort();
    }

    public static Vector doGetFormation(Message message) {
        byte b = message.getByte();
        Vector vector = b > 0 ? new Vector() : null;
        for (int i = 0; i < b; i++) {
            Skill skillFromByteFormationSkill = fromByteFormationSkill(message);
            if (skillFromByteFormationSkill != null) {
                vector.addElement(skillFromByteFormationSkill);
            }
        }
        return vector;
    }

    public static Skill fromByteFormationSkill(Message message) {
        Skill skill = new Skill();
        skill.formationtyep = message.getByte();
        skill.id = message.getInt();
        skill.skillId = message.getByte();
        skill.level = message.getByte();
        skill.name = message.getString();
        skill.iconIndex = message.getByte();
        skill.power1 = message.getShort();
        skill.powerValue1 = message.getShort();
        skill.power2 = message.getShort();
        skill.powerValue2 = message.getShort();
        skill.power3 = message.getShort();
        skill.powerValue3 = message.getShort();
        skill.teamcount = message.getByte();
        skill.isDefault = message.getBoolean();
        skill.type = (byte) 4;
        return skill;
    }

    public static void doUseFormationBookItem(Item item, UIHandler uIHandler) {
        Player player;
        PlayerBag playerBag;
        Message receiveMsg;
        if (item == null || uIHandler == null || (player = GameWorld.myPlayer) == null || (playerBag = player.bag) == null || !SafeLock.doSafeLockVerify()) {
            return;
        }
        Message message = new Message(14012);
        message.putShort(item.slotPos);
        message.putInt(item.id);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            byte b = receiveMsg.getByte();
            if (b < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            boolean z = true;
            playerBag.removeBagItemByPos(item.slotPos, 1);
            Skill skillFromByteFormationSkill = fromByteFormationSkill(receiveMsg);
            if (player.formationList == null) {
                player.formationList = new Vector();
            }
            int i = 0;
            while (true) {
                if (i >= player.formationList.size()) {
                    z = false;
                    break;
                }
                Skill skill = (Skill) player.formationList.elementAt(i);
                if (skill != null && b == skill.formationtyep) {
                    player.formationList.setElementAt(skillFromByteFormationSkill, i);
                    break;
                }
                i++;
            }
            if (!z) {
                player.formationList.addElement(skillFromByteFormationSkill);
            }
            UIHandler.updateDataToMyPlayerBag(uIHandler, player);
            UIHandler.alertMessage(GameText2.STR_LEARN_FORMATION_SUCCESS);
        }
    }

    public static boolean doSetDefaultFormation(Player player, Skill skill) {
        Message receiveMsg;
        if (player == null || skill == null) {
            return false;
        }
        byte b = skill.skillId;
        if (skill.isDefault) {
            b = 0;
        }
        Message message = new Message(14015);
        message.putByte(b);
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        if (receiveMsg.getByte() < 0) {
            UIHandler.alertMessage(receiveMsg.getString());
            return false;
        }
        player.formationList = doGetFormation(receiveMsg);
        return true;
    }

    public static boolean doForGetFormation(Player player, Skill skill) {
        Message receiveMsg;
        if (player == null || skill == null || !SafeLock.doSafeLockVerify() || UIHandler.waitForTwiceSureUI(GameText.getText(15), Utilities.manageString(GameText2.STR_FORGET_FORMATION_ASK, skill.name), 3) != 10) {
            return false;
        }
        byte b = skill.skillId;
        Message message = new Message(14013);
        message.putByte(b);
        if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        if (receiveMsg.getByte() < 0) {
            UIHandler.alertMessage(receiveMsg.getString());
            return false;
        }
        player.formationList = doGetFormation(receiveMsg);
        UIHandler.alertMessage(GameText2.STR_FORGET_FORMATION_SUCCESS);
        return true;
    }

    public static void doUpdateFormation(Message message) {
        Player player;
        if (message == null || (player = GameWorld.myPlayer) == null) {
            return;
        }
        MyPet myPet = (MyPet) player.getPet();
        if (message.getBoolean()) {
            player.formationSkill = fromByteFormationSkill(message);
            if (myPet != null) {
                myPet.formationSkill = player.formationSkill;
            }
        } else {
            player.formationSkill = null;
            if (myPet != null) {
                myPet.formationSkill = null;
            }
        }
        UIHandler.updateWorldIconPoint();
    }

    public String getFormationInfo() {
        short s;
        short s2;
        short s3;
        String str = this.name + "\n";
        short s4 = this.power1;
        if (s4 != 0 && (s3 = this.powerValue1) != 0) {
            str = str + PowerString.makeColorString(Define.getPowerDesc(s4, s3, this), 65280) + "  ";
        }
        short s5 = this.power2;
        if (s5 != 0 && (s2 = this.powerValue2) != 0) {
            str = str + PowerString.makeColorString(Define.getPowerDesc(s5, s2, this), 65280) + "  ";
        }
        short s6 = this.power3;
        if (s6 != 0 && (s = this.powerValue3) != 0) {
            str = str + PowerString.makeColorString(Define.getPowerDesc(s6, s, this), 65280);
        }
        if (this.teamcount <= 0) {
            return str;
        }
        return str + Utilities.manageString(GameText2.STR_FORGET_TEAM_NEED, ((int) this.teamcount) + "");
    }

    public static void doWorldSeeFormation() {
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        Tool.addChoiceMenu(vector, GameText.getText(4), vector2, -1);
        if (player.isLeader()) {
            Tool.addChoiceMenu(vector, "Cài đặt", vector2, UIHandler.EVENT_ALL_MENU_SKILL_TAB);
        }
        UIHandler.createAreaMessageWin(player.formationSkill.getFormationInfo(), Tool.getStringArrayByVector(vector), vector2, UIAction.getUIActionInstance(), (byte) 62, null);
    }

    public static boolean doUsePetSealItemLearnSkill(UIHandler uIHandler, Item item, boolean z, MyPet myPet, Item item2) {
        PlayerBag playerBag;
        short s;
        Message receiveMsg;
        String str;
        Message receiveMsg2;
        byte b;
        String name;
        Player player = GameWorld.myPlayer;
        if (player != null && (playerBag = player.bag) != null && SafeLock.doSafeLockVerify() && uIHandler != null && item != null) {
            Message message = new Message(14016);
            message.putShort(item.slotPos);
            if (!z) {
                s = -1;
            } else {
                if (myPet == null || item2 == null) {
                    UIHandler.alertMessage(GameText.STR_PET_ENTER_DETAIL_USE);
                    return false;
                }
                s = item2.slotPos;
            }
            message.putShort(s);
            if (!MsgHandler.waitForRequest(message) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
                return false;
            }
            StringBuffer stringBuffer = new StringBuffer();
            receiveMsg.getInt();
            receiveMsg.getByte();
            int i = receiveMsg.getInt();
            short s2 = receiveMsg.getShort();
            byte b2 = receiveMsg.getByte();
            Skill skillFromBytes = receiveMsg.getByte() > 0 ? fromBytes(receiveMsg) : null;
            String text = GameText.getText(214);
            if (z) {
                text = GameText.getText(77);
            }
            String string = "";
            if (b2 == 1) {
                if (skillFromBytes == null) {
                    name = "";
                } else {
                    name = skillFromBytes.getName();
                }
                stringBuffer.append(Utilities.manageString(GameText.STR_USE_LEARN_SKILL_ITEM_NEW, new String[]{text, name, i + ""}));
            } else {
                if (skillFromBytes == null) {
                    str = "";
                } else {
                    str = skillFromBytes.name;
                }
                stringBuffer.append(Utilities.manageString(GameText.STR_USE_LEARN_SKILL_ITEM_ADD, new String[]{text, str, ((int) b2) + "", i + ""}));
            }
            if (skillFromBytes != null) {
                stringBuffer.append(skillFromBytes.getDesc(false));
            }
            if (UIHandler.waitForTwiceSureUI(GameText.getText(15), stringBuffer.toString(), 6) == 10) {
                short subType = uIHandler.getSubType();
                if (subType != 0 && subType != 1) {
                    uIHandler.close();
                }
                Message message2 = new Message(14017);
                message2.putInt(s2);
                message2.putByte(b2);
                message2.putBoolean(true);
                message2.putShort(item.slotPos);
                message2.putShort(s);
                if (!MsgHandler.waitForRequest(message2) || (receiveMsg2 = MsgHandler.getReceiveMsg()) == null) {
                    return false;
                }
                int i2 = receiveMsg2.getInt();
                Skill skillFromBytes2 = fromBytes(receiveMsg2);
                if (receiveMsg2.getBoolean()) {
                    b = receiveMsg2.getByte();
                    skillFromBytes2.addLevel = b;
                } else {
                    b = 0;
                }
                if (skillFromBytes2 == null) {
                    return false;
                }
                if (z) {
                    myPet.learnSkill(skillFromBytes2);
                    myPet.sp = i2;
                    myPet.checkHPMP();
                } else {
                    player.learnSkill(skillFromBytes2);
                    player.sp = i2;
                    player.checkHPMP();
                }
                UIHandler.updateWorldPlayerInfoUI();
                byte b3 = receiveMsg2.getByte();
                short s3 = receiveMsg2.getShort();
                if (b3 > 0) {
                    playerBag.removeBagItemByPos(s3, b3);
                }
                UIHandler parent = uIHandler.getParent();
                if (parent != null) {
                    parent.notifyLayerAction(50);
                }
                UIHandler.updateDataToPlayerEquipUI(UIHandler.getUIByType(2), GameWorld.myPlayer, false);
                if (b > 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(PowerString.makeColorString(skillFromBytes2.name + "(" + (skillFromBytes2.level - b) + "+" + ((int) b) + ")", 65280));
                    sb.append("\n");
                    string = sb.toString();
                }
                UIHandler.alertMessage(string + skillFromBytes2.getDesc(false));
                return true;
            }
        }
        return false;
    }
}
