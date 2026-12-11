package com.hz.core;

import com.facebook.appevents.AppEventsConstants;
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
import java.io.DataInputStream;
import java.util.Vector;
import kotlin.UShort;

/* JADX INFO: loaded from: classes2.dex */
public class Item {
    public static final int BAG_ICON_VIP = 39;
    public static final int CAN_USE_ALL = 3;
    public static final int CAN_USE_BATTLE = 2;
    public static final int CAN_USE_WORLD = 1;
    public static final byte COMPARE_ALL = 0;
    public static final byte COMPARE_COMBIN = 2;
    public static final byte COMPARE_IDENTIFY = 1;
    public static final byte COMPARE_IDENTIFY_G = 3;
    public static final int EQP_ATK_MAX = 6;
    public static final int EQP_ATK_MIN = 5;
    public static final int EQP_ATK_TYPE = 8;
    public static final int EQP_DEF_AGI = 2;
    public static final int EQP_DEF_MAGIC = 3;
    public static final int EQP_DEF_STR = 1;
    public static final int EQP_HITRATE = 4;
    public static final int EQP_HIT_TIME = 7;
    public static final int EQP_ITEM_SET_ID = 10;
    public static final int EQP_ITEM_TYPE = 9;
    public static final byte ITEM_CLASS_ARMOR = 2;
    public static final byte ITEM_CLASS_GEM = 6;
    public static final byte ITEM_CLASS_ORTHER = 7;
    public static final byte ITEM_CLASS_PET = 3;
    public static final byte ITEM_CLASS_QUEST = 5;
    public static final byte ITEM_CLASS_USE_ITEM = 4;
    public static final byte ITEM_CLASS_WEAPON = 1;
    public static final int ITEM_ID_QUICK_FILL_HP = -10000;
    public static final int ITEM_ID_SPRITE_GUIDE = -10001;
    public static final int ITEM_ID_WORLD_SHOP = -10002;
    public static final short STATUS_ATTACK_BROKEN = 32;
    public static final short STATUS_BINDED = 2;
    public static final short STATUS_CAN_IDENTIFY = 16;
    public static final short STATUS_DEL = 512;
    public static final short STATUS_ENCHANT = 8192;
    public static final short STATUS_GET_INFO = 1024;
    public static final short STATUS_INTEGRAL = 4096;
    public static final short STATUS_MAIL_SELECT = 2048;
    public static final short STATUS_ONEKEY = 128;
    public static final short STATUS_SELLING = 256;
    public static final short STATUS_SHOP_LOCKED = 4;
    public static final short STATUS_TIME_ITEM = 1;
    public static final short STATUS_TIME_OUT = 8;
    public static final short STATUS_VIP_TIME_OUT = 64;
    public static final int VIP_ITEM_SIGN_END = 41019;
    public static final int VIP_ITEM_SIGN_START = 41000;
    public static final int VIP_TIEM_ITEM_SIGN_START = 41008;
    public static final int WEAPON_FLASH_GEM_NUM = 7;
    public static boolean isUpgradeItemOpen;
    public byte area;
    public byte ascensionStar;
    public short atkMax;
    public short atkMin;
    public byte atkType;
    public byte atk_time;
    public int attachCount;
    public byte attachDone;
    public short attachPower;
    public short attachValue;
    public int autoBinding;
    public short bagIcon;
    public short bindPower1;
    public short bindPower2;
    public short bindPowerValue1;
    public short bindPowerValue1add;
    public short bindPowerValue2;
    public short bindPowerValue2add;
    public short def_agi;
    public short def_mag;
    public short def_str;
    public short durMax;
    public short durability;
    public short enchantPower1;
    public short enchantPower2;
    public short enchantPowerValue1;
    public short enchantPowerValue2;
    public long fashIcon1;
    public long fashIcon2;
    public long fashIcon3;
    public byte grade;
    public byte hitrate;
    public short icon;
    public int id;
    public boolean isUpgradeItem;
    public byte itemSet;
    public short itemSetPower;
    public short itemSetPowerValue;
    public int ownTime;
    public short power1;
    public short power2;
    public short power3;
    public short power4;
    public short power5;
    public short power6;
    public short power7;
    public short powerValue1;
    public short powerValue1add;
    public short powerValue2;
    public short powerValue2add;
    public short powerValue3;
    public short powerValue3add;
    public short powerValue4;
    public short powerValue4add;
    public short powerValue5;
    public short powerValue5add;
    public short powerValue6;
    public short powerValue6add;
    public short powerValue7;
    public short powerValue7add;
    public int price;
    public short quantity;
    public short reqAgi;
    public short reqCon;
    public short reqIlt;
    public byte reqLv;
    public short reqStr;
    public short reqWis;
    public byte round;
    public int stackNum;
    public byte star;
    public byte type;
    public byte upgradeAscensionStar;
    public byte upgradeStar;
    public byte vipLevelReq;
    public short slotPos = -1;
    public short status = 0;
    public long expireTime = -1;
    public String name = "";
    private String info = "";
    public String skillDesc = "";

    private static boolean isNotOKPower(int i) {
        return i == 121 || i == 131;
    }

    public static boolean isReplaceInlayGem(short s) {
        return s == 1 || s == 3 || s == 5 || s == 7 || s == 9;
    }

    public int getMoneyIconIndex() {
        return 2;
    }

    public boolean isAscension(short s) {
        if (s == 121 || s == 131 || s == 176 || s == 177) {
            return false;
        }
        switch (s) {
            case 80:
            case 81:
            case 82:
                return false;
            default:
                switch (s) {
                    case 84:
                    case 85:
                    case 86:
                    case 87:
                    case 88:
                    case 89:
                    case 90:
                    case 91:
                    case 92:
                    case 93:
                    case 94:
                    case 95:
                    case 96:
                    case 97:
                        return false;
                    default:
                        switch (s) {
                            case 99:
                            case 100:
                            case 101:
                            case 102:
                            case 103:
                            case 104:
                            case 105:
                            case 106:
                            case 107:
                            case 108:
                            case 109:
                            case 110:
                            case 111:
                            case 112:
                            case 113:
                            case 114:
                            case 115:
                            case 116:
                            case 117:
                            case 118:
                            case 119:
                                return false;
                            default:
                                switch (s) {
                                    case GameText.TI_TEMP_TALK /* 145 */:
                                    case GameText.TI_INTO_ACTIVITY_MAP /* 146 */:
                                    case GameText.TI_QUIT /* 147 */:
                                    case GameText.TI_PET_HAND /* 148 */:
                                    case GameText.TI_PET_AUTO /* 149 */:
                                    case 150:
                                    case 151:
                                    case 152:
                                    case 153:
                                    case 154:
                                    case 155:
                                    case GameText.TI_DELETE_ARMY /* 156 */:
                                    case GameText.TI_ENTER /* 157 */:
                                    case GameText.TI_AUTO_FIGHT /* 158 */:
                                    case 159:
                                    case 160:
                                    case 161:
                                    case 162:
                                    case 163:
                                    case 164:
                                    case 165:
                                    case 166:
                                        return false;
                                    default:
                                        switch (s) {
                                            case 179:
                                            case 180:
                                            case 181:
                                            case 182:
                                            case 183:
                                            case 184:
                                            case 185:
                                            case GameText.TI_SEE_MISSION /* 186 */:
                                                return false;
                                            default:
                                                return true;
                                        }
                                }
                        }
                }
        }
    }

    public int getItemSetID() {
        return this.itemSet & 255;
    }

    public int getItemHitRate() {
        return this.hitrate & 255;
    }

    public boolean isNeedWaitForSkill() {
        Player player;
        if (isHasSkill()) {
            return true;
        }
        byte[] equipPosByType = PlayerBag.getEquipPosByType(this.type);
        if (equipPosByType != null && equipPosByType.length > 0 && (player = GameWorld.myPlayer) != null && player.bag != null) {
            for (byte b : equipPosByType) {
                Item item = player.bag.getItem(b);
                if (item != null && item.isHasSkill()) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isHasSkill() {
        return !Tool.isNullText(this.skillDesc);
    }

    public byte getItemClass() {
        byte b = this.type;
        if (b == 32) {
            return (byte) 3;
        }
        if (b == 30) {
            return (byte) 6;
        }
        if (b == 25 || b == 29 || b == 33) {
            return (byte) 5;
        }
        if (b >= 13 && b <= 24) {
            return (byte) 1;
        }
        if (b < 34 || b > 39) {
            return ((b < 26 || b > 28) && b != 31) ? (byte) 2 : (byte) 4;
        }
        return (byte) 1;
    }

    public int getPrice() {
        return this.price;
    }

    public int getDurMax(Player player) {
        short s = this.durMax;
        if (player == null || !isEquited()) {
            return s;
        }
        short s2 = this.slotPos;
        if (s2 == 8 || s2 == 10) {
            return player.addWeaponSkillDamageOrDur(s, s2);
        }
        int skillPowerValue = player.getSkillPowerValue(1, 142) + player.getBagEquipPowerValue(142);
        return skillPowerValue > 0 ? s + ((skillPowerValue * s) / 100) : s;
    }

    public short getDurMax() {
        return (short) getDurMax(null);
    }

    public boolean isCanRepair(Player player) {
        int durMax;
        return isCanEquip() && this.type != 32 && (durMax = getDurMax(player)) > 0 && this.durability < durMax;
    }

    public int getRepairCost(Player player) {
        int durMax = getDurMax(player) - this.durability;
        if (durMax < 0) {
            durMax = 0;
        }
        return durMax * (this.grade + 1) * ((this.reqLv / 10) + 1);
    }

    public static Item fromMissionBytes(DataInputStream dataInputStream) throws Exception {
        Item item = new Item();
        item.id = dataInputStream.readShort() & UShort.MAX_VALUE;
        item.quantity = dataInputStream.readByte();
        item.name = dataInputStream.readUTF();
        item.bagIcon = Tool.byte2short(dataInputStream.readByte());
        item.grade = dataInputStream.readByte();
        return item;
    }

    public static Item fromMailBytes(Message message) {
        Item item = new Item();
        item.id = message.getShort() & UShort.MAX_VALUE;
        item.quantity = message.getByte();
        item.name = message.getString();
        item.bagIcon = Tool.byte2short(message.getByte());
        item.grade = message.getByte();
        item.type = message.getByte();
        item.slotPos = message.getShort();
        item.isUpgradeItem = message.getBoolean();
        return item;
    }

    public static Item fromBytes(Message message) {
        Item item = new Item();
        fromBytes(item, message);
        return item;
    }

    public static void fromBytes(Item item, Message message) {
        try {
            fromBytesAtts1(item, message);
            fromBytesAtts2(item, message);
        } catch (Exception e) {
            Tool.error("Item.fromBytes() is ERROR!!!!!!!!!!");
            e.printStackTrace();
        }
    }

    protected static void fromBytesAtts1(Item item, Message message) throws Exception {
        if (item == null) {
            return;
        }
        item.quantity = message.getShort();
        item.durability = message.getShort();
        item.attachDone = message.getByte();
        item.attachPower = Tool.byte2short(message.getByte());
        item.attachValue = message.getShort();
        item.slotPos = message.getShort();
        item.status = message.getShort();
        if (item.isTimeItem()) {
            if (item.slotPos == 17) {
                item.setExpireTime(message.getInt());
            } else {
                item.setExpireTime(message.getShort() & UShort.MAX_VALUE);
            }
        }
    }

    public void setExpireTime(int i) {
        this.expireTime = System.currentTimeMillis() + (((long) i) * 60000);
    }

    public static void fromBytesAtts2(Item item, Message message) throws Exception {
        if (item == null) {
            return;
        }
        item.type = message.getByte();
        byte itemClass = item.getItemClass();
        if (itemClass == 3) {
            item.id = 24;
            item.name = message.getString();
            item.bagIcon = Tool.byte2short(message.getByte());
            item.info = message.getString();
            item.grade = message.getByte();
            item.autoBinding = message.getByte();
            item.icon = message.getShort();
            item.reqLv = message.getByte();
            item.vipLevelReq = message.getByte();
            return;
        }
        item.id = message.getShort() & UShort.MAX_VALUE;
        item.name = message.getString();
        item.bagIcon = Tool.byte2short(message.getByte());
        item.info = message.getString();
        item.grade = message.getByte();
        item.autoBinding = message.getByte();
        item.stackNum = message.getByte();
        if (itemClass == 1) {
            item.icon = message.getShort();
            item.ownTime = message.getShort() & UShort.MAX_VALUE;
            item.durMax = Tool.byte2short(message.getByte());
            item.price = message.getInt();
            item.attachCount = message.getByte();
            item.itemSet = message.getByte();
            item.reqLv = message.getByte();
            item.reqStr = message.getShort();
            item.reqCon = message.getShort();
            item.reqAgi = message.getShort();
            item.reqIlt = message.getShort();
            item.reqWis = message.getShort();
            fromItemAscensionStarInfo(item, message);
            item.hitrate = message.getByte();
            item.vipLevelReq = message.getByte();
            item.enchantPower1 = message.getShort();
            item.enchantPowerValue1 = message.getShort();
            item.enchantPower2 = message.getShort();
            item.enchantPowerValue2 = message.getShort();
            boolean z = message.getBoolean();
            item.isUpgradeItem = z;
            if (z) {
                item.power4 = message.getShort();
                item.powerValue4 = message.getShort();
                item.power5 = message.getShort();
                item.powerValue5 = message.getShort();
                item.power6 = message.getShort();
                item.powerValue6 = message.getShort();
                item.power7 = message.getShort();
                item.powerValue7 = message.getShort();
            }
            item.upgradeAscensionStar = message.getByte();
            item.upgradeStar = message.getByte();
            return;
        }
        if (itemClass != 2) {
            if (itemClass == 4) {
                item.reqLv = message.getByte();
                item.ownTime = message.getShort() & UShort.MAX_VALUE;
                item.durMax = Tool.byte2short(message.getByte());
                item.price = message.getInt();
                item.round = message.getByte();
                item.area = message.getByte();
                item.power1 = Tool.byte2short(message.getByte());
                item.powerValue1 = message.getShort();
                item.power2 = Tool.byte2short(message.getByte());
                item.powerValue2 = message.getShort();
                item.vipLevelReq = message.getByte();
                if (181 == item.power1) {
                    item.power3 = Tool.byte2short(message.getByte());
                    item.powerValue3 = message.getShort();
                    return;
                }
                return;
            }
            if (itemClass != 5) {
                if (itemClass == 6) {
                    item.price = message.getInt();
                    item.power1 = Tool.byte2short(message.getByte());
                    item.powerValue1 = message.getShort();
                    return;
                } else if (itemClass != 7) {
                    return;
                }
            }
            item.price = message.getInt();
            return;
        }
        item.icon = message.getShort();
        item.ownTime = message.getShort() & UShort.MAX_VALUE;
        item.durMax = Tool.byte2short(message.getByte());
        item.price = message.getInt();
        item.attachCount = message.getByte();
        item.itemSet = message.getByte();
        item.reqLv = message.getByte();
        item.reqStr = message.getShort();
        item.reqCon = message.getShort();
        item.reqAgi = message.getShort();
        item.reqIlt = message.getShort();
        item.reqWis = message.getShort();
        fromItemAscensionStarInfo(item, message);
        if (item.type == 12) {
            item.fashIcon1 = message.getLong();
            item.fashIcon2 = message.getLong();
            item.fashIcon3 = message.getLong();
        }
        item.vipLevelReq = message.getByte();
        item.enchantPower1 = message.getShort();
        item.enchantPowerValue1 = message.getShort();
        item.enchantPower2 = message.getShort();
        item.enchantPowerValue2 = message.getShort();
        boolean z2 = message.getBoolean();
        item.isUpgradeItem = z2;
        if (z2) {
            item.power4 = message.getShort();
            item.powerValue4 = message.getShort();
            item.power5 = message.getShort();
            item.powerValue5 = message.getShort();
            item.power6 = message.getShort();
            item.powerValue6 = message.getShort();
            item.power7 = message.getShort();
            item.powerValue7 = message.getShort();
        }
        item.upgradeAscensionStar = message.getByte();
        item.upgradeStar = message.getByte();
    }

    public static void fromItemAscensionStarInfo(Item item, Message message) {
        byte itemClass = item.getItemClass();
        item.def_str = message.getShort();
        item.def_agi = message.getShort();
        item.def_mag = message.getShort();
        item.power1 = Tool.byte2short(message.getByte());
        item.powerValue1 = message.getShort();
        item.power2 = Tool.byte2short(message.getByte());
        item.powerValue2 = message.getShort();
        item.power3 = Tool.byte2short(message.getByte());
        item.powerValue3 = message.getShort();
        item.skillDesc = message.getString();
        item.bindPower1 = Tool.byte2short(message.getByte());
        item.bindPowerValue1 = message.getShort();
        item.bindPower2 = Tool.byte2short(message.getByte());
        item.bindPowerValue2 = message.getShort();
        if (itemClass == 1) {
            item.atkType = message.getByte();
            item.atk_time = message.getByte();
            item.atkMin = message.getShort();
            item.atkMax = message.getShort();
        }
        item.ascensionStar = message.getByte();
        item.star = message.getByte();
    }

    public static void fromItemAscensionUpgradeStarInfo(Item item, Message message) {
        item.power4 = message.getShort();
        item.powerValue4 = message.getShort();
        item.power5 = message.getShort();
        item.powerValue5 = message.getShort();
        item.power6 = message.getShort();
        item.powerValue6 = message.getShort();
        item.power7 = message.getShort();
        item.powerValue7 = message.getShort();
        item.upgradeAscensionStar = message.getByte();
        item.upgradeStar = message.getByte();
    }

    public static void fromIdentify1PowerBytes(Item item, Message message) {
        item.powerValue1 = message.getShort();
        item.powerValue1add = message.getShort();
        item.powerValue2 = message.getShort();
        item.powerValue2add = message.getShort();
        item.powerValue3 = message.getShort();
        item.powerValue3add = message.getShort();
        item.bindPowerValue1 = message.getShort();
        item.bindPowerValue1add = message.getShort();
        item.bindPowerValue2 = message.getShort();
        item.bindPowerValue2add = message.getShort();
    }

    public static void fromIdentifyUpgradePowerBytes(Item item, Message message) {
        item.power4 = message.getShort();
        item.powerValue4 = message.getShort();
        item.power5 = message.getShort();
        item.powerValue5 = message.getShort();
        item.power6 = message.getShort();
        item.powerValue6 = message.getShort();
        item.power7 = message.getShort();
        item.powerValue7 = message.getShort();
    }

    public static void newFromIdentifyUpgradePowerBytes(Item item, Message message) {
        item.power4 = message.getShort();
        item.powerValue4 = message.getShort();
        item.powerValue4add = message.getShort();
        item.power5 = message.getShort();
        item.powerValue5 = message.getShort();
        item.powerValue5add = message.getShort();
        item.power6 = message.getShort();
        item.powerValue6 = message.getShort();
        item.powerValue6add = message.getShort();
        item.power7 = message.getShort();
        item.powerValue7 = message.getShort();
        item.powerValue7add = message.getShort();
    }

    public static void oldFromIdentifyUpgradePowerBytes(Item item, Message message) {
        item.power4 = message.getShort();
        item.powerValue4 = message.getShort();
        item.power5 = message.getShort();
        item.powerValue5 = message.getShort();
        item.power6 = message.getShort();
        item.powerValue6 = message.getShort();
        item.power7 = message.getShort();
        item.powerValue7 = message.getShort();
        item.powerValue4add = message.getShort();
        item.powerValue5add = message.getShort();
        item.powerValue6add = message.getShort();
        item.powerValue7add = message.getShort();
        Tool.debug("----===item.powerValue4add=" + ((int) item.powerValue4add) + ",----===item.powerValue4=" + ((int) item.powerValue4));
    }

    public static void fromIdentify2PowerBytes1(Item item, Message message, boolean z) {
        item.power1 = Tool.byte2short(message.getByte());
        item.powerValue1 = message.getShort();
        if (z) {
            item.powerValue1add = message.getShort();
        }
        item.power2 = Tool.byte2short(message.getByte());
        item.powerValue2 = message.getShort();
        if (z) {
            item.powerValue2add = message.getShort();
        }
        item.bindPower1 = Tool.byte2short(message.getByte());
        item.bindPowerValue1 = message.getShort();
        if (z) {
            item.bindPowerValue1add = message.getShort();
        }
        item.bindPower2 = Tool.byte2short(message.getByte());
        item.bindPowerValue2 = message.getShort();
        if (z) {
            item.bindPowerValue2add = message.getShort();
        }
    }

    public static void fromIdentify2PowerBytes2(Item item, Message message) {
        item.powerValue1 = message.getShort();
        item.powerValue1add = message.getShort();
        item.powerValue2 = message.getShort();
        item.powerValue2add = message.getShort();
        item.powerValue3 = message.getShort();
        item.powerValue3add = message.getShort();
        item.bindPowerValue1 = message.getShort();
        item.bindPowerValue1add = message.getShort();
        item.bindPowerValue2 = message.getShort();
        item.bindPowerValue2add = message.getShort();
    }

    public static void newFromIdentify2PowerBytes2(Item item, Message message) {
        item.powerValue4 = message.getShort();
        item.powerValue4add = message.getShort();
        item.powerValue5 = message.getShort();
        item.powerValue5add = message.getShort();
        item.powerValue6 = message.getShort();
        item.powerValue6add = message.getShort();
        item.powerValue7 = message.getShort();
        item.powerValue7add = message.getShort();
    }

    public static void fromIdentify3PowerBytes1(Item item, Message message, boolean z) {
        item.power1 = Tool.byte2short(message.getByte());
        item.powerValue1 = message.getShort();
        if (z) {
            item.powerValue1add = message.getShort();
        }
        item.power2 = Tool.byte2short(message.getByte());
        item.powerValue2 = message.getShort();
        if (z) {
            item.powerValue2add = message.getShort();
        }
        item.bindPower1 = Tool.byte2short(message.getByte());
        item.bindPowerValue1 = message.getShort();
        if (z) {
            item.bindPowerValue1add = message.getShort();
        }
        item.bindPower2 = Tool.byte2short(message.getByte());
        item.bindPowerValue2 = message.getShort();
        if (z) {
            item.bindPowerValue2add = message.getShort();
        }
    }

    public static void fromIdentify3PowerBytes2(Item item, Message message) {
        item.powerValue1 = message.getShort();
        item.powerValue1add = message.getShort();
        item.powerValue2 = message.getShort();
        item.powerValue2add = message.getShort();
        item.powerValue3 = message.getShort();
        item.powerValue3add = message.getShort();
        item.bindPowerValue1 = message.getShort();
        item.bindPowerValue1add = message.getShort();
        item.bindPowerValue2 = message.getShort();
        item.bindPowerValue2add = message.getShort();
    }

    public void setItemDataTo(Item item) {
        item.durability = this.durMax;
        item.attachDone = this.attachDone;
        item.attachPower = this.attachPower;
        item.attachValue = this.attachValue;
        item.id = this.id;
        item.name = this.name;
        item.icon = this.icon;
        item.bagIcon = this.bagIcon;
        item.info = this.info;
        item.type = this.type;
        item.grade = this.grade;
        item.reqLv = this.reqLv;
        item.reqStr = this.reqStr;
        item.reqCon = this.reqCon;
        item.reqAgi = this.reqAgi;
        item.reqIlt = this.reqIlt;
        item.reqWis = this.reqWis;
        item.atkType = this.atkType;
        item.atk_time = this.atk_time;
        item.atkMin = this.atkMin;
        item.atkMax = this.atkMax;
        item.def_str = this.def_str;
        item.def_agi = this.def_agi;
        item.def_mag = this.def_mag;
        item.hitrate = this.hitrate;
        item.round = this.round;
        item.area = this.area;
        setItemPowerDataTo(item);
        item.skillDesc = this.skillDesc;
        item.ownTime = this.ownTime;
        item.durMax = this.durMax;
        item.price = this.price;
        item.autoBinding = this.autoBinding;
        item.stackNum = this.stackNum;
        item.attachCount = this.attachCount;
        item.itemSet = this.itemSet;
        item.itemSetPower = this.itemSetPower;
        item.itemSetPowerValue = this.itemSetPowerValue;
        item.fashIcon1 = this.fashIcon1;
        item.fashIcon2 = this.fashIcon2;
        item.fashIcon3 = this.fashIcon3;
        item.vipLevelReq = this.vipLevelReq;
        item.ascensionStar = this.ascensionStar;
        item.upgradeAscensionStar = this.upgradeAscensionStar;
        item.upgradeStar = this.upgradeStar;
        item.star = this.star;
        item.enchantPower1 = this.enchantPower1;
        item.enchantPowerValue1 = this.enchantPowerValue1;
        item.enchantPower2 = this.enchantPower2;
        item.enchantPowerValue2 = this.enchantPowerValue2;
    }

    public void setItemPowerDataTo(Item item) {
        item.power1 = this.power1;
        item.powerValue1 = this.powerValue1;
        item.powerValue1add = this.powerValue1add;
        item.power2 = this.power2;
        item.powerValue2 = this.powerValue2;
        item.powerValue2add = this.powerValue2add;
        item.power3 = this.power3;
        item.powerValue3 = this.powerValue3;
        item.powerValue3add = this.powerValue3add;
        item.bindPower1 = this.bindPower1;
        item.bindPowerValue1 = this.bindPowerValue1;
        item.bindPowerValue1add = this.bindPowerValue1add;
        item.bindPower2 = this.bindPower2;
        item.bindPowerValue2 = this.bindPowerValue2;
        item.bindPowerValue2add = this.bindPowerValue2add;
        item.isUpgradeItem = this.isUpgradeItem;
        item.power4 = this.power4;
        item.powerValue4 = this.powerValue4;
        item.powerValue4add = this.powerValue4add;
        item.power5 = this.power5;
        item.powerValue5 = this.powerValue5;
        item.powerValue5add = this.powerValue5add;
        item.power6 = this.power6;
        item.powerValue6 = this.powerValue6;
        item.powerValue6add = this.powerValue6add;
        item.power7 = this.power7;
        item.powerValue7 = this.powerValue7;
        item.powerValue7add = this.powerValue7add;
    }

    public void setCombinAttribute(Message message, boolean z) {
        this.power1 = Tool.byte2short(message.getByte());
        this.powerValue1 = message.getShort();
        if (z) {
            this.powerValue1add = message.getShort();
        }
        this.power2 = Tool.byte2short(message.getByte());
        this.powerValue2 = message.getShort();
        if (this.ascensionStar > 0) {
            this.powerValue2add = message.getShort();
        }
        this.power3 = Tool.byte2short(message.getByte());
        this.powerValue3 = message.getShort();
        if (z) {
            this.powerValue3add = message.getShort();
        }
        this.bindPower1 = Tool.byte2short(message.getByte());
        this.bindPowerValue1 = message.getShort();
        if (z) {
            this.bindPowerValue1add = message.getShort();
        }
        this.bindPower2 = Tool.byte2short(message.getByte());
        this.bindPowerValue2 = message.getShort();
        if (z) {
            this.bindPowerValue2add = message.getShort();
        }
    }

    public void setCombinAttribute2(Message message, boolean z) {
        this.powerValue1 = message.getShort();
        if (z) {
            this.powerValue1add = message.getShort();
        }
        this.powerValue2 = message.getShort();
        if (z) {
            this.powerValue2add = message.getShort();
        }
        this.powerValue3 = message.getShort();
        if (z) {
            this.powerValue3add = message.getShort();
        }
        this.bindPowerValue1 = message.getShort();
        if (z) {
            this.bindPowerValue1add = message.getShort();
        }
        this.bindPowerValue2 = message.getShort();
        if (z) {
            this.bindPowerValue2add = message.getShort();
        }
    }

    public boolean isHasPower() {
        boolean z = (this.power1 == 0 || this.powerValue1 == 0) ? false : true;
        if (this.power2 != 0 && this.powerValue2 != 0) {
            z = true;
        }
        if (this.power3 != 0 && this.powerValue3 != 0) {
            z = true;
        }
        if (this.bindPower1 != 0 && this.bindPowerValue1 != 0) {
            z = true;
        }
        if (this.bindPower2 == 0 || this.bindPowerValue2 == 0) {
            return z;
        }
        return true;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Item m427clone() {
        Item item = new Item();
        setItemDataTo(item);
        return item;
    }

    public void setVarItemDataTo(Item item) {
        if (item == null) {
            return;
        }
        item.quantity = this.quantity;
        item.durability = this.durability;
        item.attachDone = this.attachDone;
        item.attachPower = this.attachPower;
        item.attachValue = this.attachValue;
        item.slotPos = this.slotPos;
        item.status = this.status;
        item.expireTime = this.expireTime;
    }

    public int get(int i) {
        if (i == 9) {
            return this.durability > 0 ? this.type : Define.BACK_ERROR_DUR;
        }
        if (this.durability <= 0) {
            return 0;
        }
        if (isTimeItem() && isTimeItemTimeOut()) {
            return 0;
        }
        if (isVipItem() && isVipItemTimeOut()) {
            return 0;
        }
        switch (i) {
            case 1:
                return this.def_str;
            case 2:
                return this.def_agi;
            case 3:
                return this.def_mag;
            case 4:
                return getItemHitRate();
            case 5:
                return this.atkMin;
            case 6:
                return this.atkMax;
            case 7:
                if (this.type == 24) {
                    return -1;
                }
                return this.atk_time;
            case 8:
                if (this.type == 24) {
                    return -1;
                }
                return this.atkType;
            case 9:
            default:
                return 0;
            case 10:
                return getItemSetID();
        }
    }

    public String getPowerDesc() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.power1 > 0) {
            stringBuffer.append(Define.getPowerDesc(this.power1, this.powerValue1) + "\n");
        }
        if (this.power2 > 0) {
            stringBuffer.append(Define.getPowerDesc(this.power2, this.powerValue2) + "\n");
        }
        if (this.power3 > 0) {
            stringBuffer.append(Define.getPowerDesc(this.power3, this.powerValue3) + "\n");
        }
        return stringBuffer.toString();
    }

    public int getPowerValue(int i) {
        if (this.durability <= 0) {
            return 0;
        }
        if (isTimeItem() && isTimeItemTimeOut()) {
            return 0;
        }
        if (isVipItem() && isVipItemTimeOut()) {
            return 0;
        }
        int power1AndPower2 = getPower1AndPower2(i);
        if (isBinded()) {
            if (this.bindPower1 == i) {
                power1AndPower2 += getpowerValueAdd(this.bindPowerValue1, this.ascensionStar, this.star, isBinded(), isAscension(this.bindPower1));
            }
            if (this.bindPower2 == i) {
                power1AndPower2 += getpowerValueAdd(this.bindPowerValue2, this.ascensionStar, this.star, isBinded(), isAscension(this.bindPower2));
            }
        }
        if (this.attachPower == i) {
            power1AndPower2 += this.attachValue;
        }
        if (this.enchantPower1 == i) {
            power1AndPower2 += this.enchantPowerValue1;
        }
        if (this.enchantPower2 == i) {
            power1AndPower2 += this.enchantPowerValue2;
        }
        if (!isBinded() || !isUpgradeItemOpen) {
            return power1AndPower2;
        }
        if (this.power4 == i) {
            power1AndPower2 += getpowerValueAdd(this.powerValue4, this.upgradeAscensionStar, this.upgradeStar, isBinded(), isAscension(this.power4));
        }
        if (this.power5 == i) {
            power1AndPower2 += getpowerValueAdd(this.powerValue5, this.upgradeAscensionStar, this.upgradeStar, isBinded(), isAscension(this.power5));
        }
        if (this.power6 == i) {
            power1AndPower2 += getpowerValueAdd(this.powerValue6, this.upgradeAscensionStar, this.upgradeStar, isBinded(), isAscension(this.power6));
        }
        return this.power7 == i ? power1AndPower2 + getpowerValueAdd(this.powerValue7, this.upgradeAscensionStar, this.upgradeStar, isBinded(), isAscension(this.power7)) : power1AndPower2;
    }

    public int getPower1AndPower2(int i) {
        int i2 = this.power1 == i ? getpowerValueAdd(this.powerValue1, this.ascensionStar, this.star, isBinded(), isAscension(this.power1)) : 0;
        if (this.power2 == i) {
            i2 += getpowerValueAdd(this.powerValue2, this.ascensionStar, this.star, isBinded(), isAscension(this.power2));
        }
        return this.power3 == i ? i2 + getpowerValueAdd(this.powerValue3, this.ascensionStar, this.star, isBinded(), isAscension(this.power3)) : i2;
    }

    public static short getpowerValueAdd(short s, byte b, byte b2, boolean z, boolean z2) {
        if (!z || !z2 || b <= 0 || b2 <= 0) {
            return s;
        }
        int i = ((short) (((((s < 0 ? (short) (-s) : s) * b) * b2) + 50) / 100)) + s;
        if (i > 32767) {
            return Short.MAX_VALUE;
        }
        return (short) i;
    }

    public void usePower(Player player) {
        if (this.power2 == 106 && this.powerValue2 > 0) {
            short s = this.power1;
            if (s != 120 && s != 167) {
                player.power = s;
                player.powerValue = this.powerValue1;
            }
            UIHandler.updateWorldIconPoint();
            return;
        }
        Define.processWorldPower(player, this.power1, this.powerValue1);
        Define.processWorldPower(player, this.power2, this.powerValue2);
    }

    public int getWeaponFlashType() {
        byte b = this.attachDone;
        if (b >= 19) {
            return 4;
        }
        if (b >= 15) {
            return 3;
        }
        if (b >= 10) {
            return 2;
        }
        return b >= 7 ? 1 : 0;
    }

    public boolean isBinded() {
        return isAutoBinding() || (this.status & 2) > 0;
    }

    public boolean isAutoBinding() {
        return this.autoBinding != 0;
    }

    public void setBinded() {
        this.status = (short) (this.status | 2);
    }

    public boolean isShopLocked() {
        return (this.status & 4) > 0;
    }

    public void setShopLocked(boolean z) {
        setStatusBit(z, 4);
    }

    public boolean isSelling() {
        return (this.status & 256) > 0;
    }

    public void setSelling(boolean z) {
        setStatusBit(z, 256);
    }

    public boolean isMailSelect() {
        return (this.status & 2048) > 0;
    }

    public void setMailSelect(boolean z) {
        setStatusBit(z, 2048);
    }

    public boolean isIntegral() {
        return (this.status & 4096) > 0;
    }

    public void setIntegral(boolean z) {
        setStatusBit(z, 4096);
    }

    public boolean isEnchant() {
        return (this.status & 8192) > 0;
    }

    public void setEnchant(boolean z) {
        setStatusBit(z, 8192);
    }

    public void setStatusBit(boolean z, int i) {
        if (z) {
            this.status = (short) (this.status | i);
        } else {
            this.status = (short) (this.status & (~i));
        }
    }

    public boolean isStatusBit(int i) {
        return (i & this.status) != 0;
    }

    public boolean isNotOperate() {
        return isShopLocked() || isSelling();
    }

    public boolean isCanEquip() {
        byte b = this.type;
        if ((b < 0 || b > 24) && b != 32) {
            return b >= 34 && b <= 39;
        }
        return true;
    }

    public boolean isEquipClass() {
        return getItemClass() == 2 || getItemClass() == 1;
    }

    public boolean isEquited() {
        short s = this.slotPos;
        return s >= 0 && s < 30;
    }

    public boolean isCanAttach() {
        return this.attachCount > 0;
    }

    public boolean isStackable() {
        return (isTimeItem() || isShopLocked() || this.stackNum <= 1) ? false : true;
    }

    public boolean isPetType() {
        return this.type == 32;
    }

    public boolean isPetEquip() {
        return this.slotPos == 1;
    }

    public boolean isVipItem() {
        return this.vipLevelReq > 0;
    }

    public boolean isPetEgg() {
        return this.power1 == 109;
    }

    public boolean isOpenStoreItem() {
        return this.power1 == 99;
    }

    public boolean isCountryBook() {
        return this.id == 40002;
    }

    public boolean isChangeNameItem() {
        return this.id == 40016;
    }

    public boolean isRepairItem() {
        return this.id == 40008;
    }

    public boolean isPetCanUseItem() {
        return isPetAgeItem() || isPetResetItem() || isPetExpItem() || isPetAddSkill() || isPetSkillBook() || isSkillPetItem() || isPetSealSkillBook();
    }

    public boolean isCanUseByOneKeyItem() {
        return isPetExpItem() || isCountryBook() || isPlayerExpItem();
    }

    public boolean isPetCanUseItem2() {
        return isPetAgeItem() || isPetExpItem() || isPetSkillBook() || isSkillPetItem() || isPetSealSkillBook();
    }

    public boolean isSkillBook() {
        return this.type == 31;
    }

    public boolean isPetSkillBook() {
        return this.type == 31 && this.power1 == 177;
    }

    public boolean isPetSealSkillBook() {
        return this.power1 == 186;
    }

    public boolean isPetExpBook() {
        Tool.debug("id:" + this.id);
        int i = this.id;
        return i == 40047 || i == 40043 || i == 40006;
    }

    public boolean isPetAddSkill() {
        return this.id == 40020;
    }

    public boolean isPetReset1() {
        return this.id == 40004;
    }

    public boolean isPetReset2() {
        return this.id == 40015;
    }

    public boolean isPetAgeItem() {
        return this.id == 40005;
    }

    public boolean isPetResetItem() {
        int i = this.id;
        return i == 40004 || i == 40015;
    }

    public boolean isIdentifyScrollItem() {
        int i = this.id;
        return i == 40000 || i == 40001;
    }

    public boolean isHighIdentifyScrollItem() {
        int i = this.id;
        return i == 40022 || i == 40023;
    }

    public boolean isUpgradeIdentifyScrollItem() {
        int i = this.id;
        return i == 40024 || i == 40025;
    }

    public boolean isUpgradeIntensifyScroll() {
        int i = this.id;
        return i == 40026 || i == 40027;
    }

    public boolean isPetExpItem() {
        return this.power1 == 118;
    }

    public boolean isTitleItem() {
        return this.power1 == 112;
    }

    public boolean isPlayerExpItem() {
        return this.power1 == 119;
    }

    public boolean isChestItem() {
        short s = this.power1;
        return s == 100 || s == 101 || s == 102 || s == 183 || s == 109 || s == 184;
    }

    public boolean isColorBox() {
        return this.power1 == 184;
    }

    public boolean isIdentifyItem() {
        return (this.status & 16) > 0;
    }

    public boolean isDestroy() {
        return this.durability <= 0;
    }

    public boolean isWillDestroy() {
        return this.durability < 10;
    }

    public boolean isTimeItem() {
        return (this.status & 1) > 0;
    }

    public boolean isTimeItemTimeOut() {
        return (this.status & 8) > 0;
    }

    public boolean isVipItemTimeOut() {
        return (this.status & 64) > 0;
    }

    public void checkTimeItem() {
        if (isExpired()) {
            this.status = (short) (this.status | 8);
        } else {
            this.status = (short) (this.status & (-9));
        }
    }

    public boolean isExpired() {
        long j = this.expireTime;
        return j > 0 && j - System.currentTimeMillis() <= 0;
    }

    public boolean isChangeSexItem() {
        return this.id == 42000;
    }

    public boolean isCpPointAddItem() {
        return this.id == 42001;
    }

    public boolean isSkillPlayerItem() {
        int i = this.id;
        return i == 42004 || 42006 == i || 42017 == i;
    }

    public boolean isSkillPetItem() {
        int i = this.id;
        return i == 42005 || 42007 == i || 42018 == i;
    }

    public boolean isSpPointAddItem() {
        return this.id == 42002;
    }

    public boolean isProsperityDegreePointAddItem() {
        return this.id == 42003;
    }

    public boolean isCanUse(int i) {
        if (i == 1) {
            byte b = this.type;
            return b == 27 || b == 28 || b == 31;
        }
        if (i != 2) {
            return i == 3;
        }
        byte b2 = this.type;
        return b2 == 27 || b2 == 26;
    }

    public boolean isRebornItem() {
        short s;
        short s2 = this.power1;
        return s2 == 80 || s2 == 97 || (s = this.power2) == 80 || s == 97;
    }

    public String getInfo() {
        String str = this.info;
        return (str == null || str.equals("") || this.info.equals(AppEventsConstants.EVENT_PARAM_VALUE_NO)) ? "" : this.info;
    }

    public void setInfo(String str) {
        this.info = str;
    }

    public static boolean isValidEquipRequire(Player player, Item item, StringBuffer stringBuffer) {
        boolean z = item != null;
        if (player == null) {
            z = false;
        }
        int i = player.get(106);
        if (i < item.reqLv) {
            if (stringBuffer != null) {
                stringBuffer.append(Utilities.manageString(GameText.STR_ITEM_REQ_LEVEL, (item.reqLv - i) + ""));
            }
            z = false;
        }
        if (item.getItemClass() == 4) {
            return z;
        }
        int i2 = player.get(6);
        if (i2 < item.reqStr) {
            if (stringBuffer != null) {
                stringBuffer.append(Utilities.manageString(GameText.STR_ITEM_REQ_STR, (item.reqStr - i2) + ""));
            }
            z = false;
        }
        int i3 = player.get(7);
        if (i3 < item.reqCon) {
            if (stringBuffer != null) {
                stringBuffer.append(Utilities.manageString(GameText.STR_ITEM_REQ_CON, (item.reqCon - i3) + ""));
            }
            z = false;
        }
        int i4 = player.get(8);
        if (i4 < item.reqAgi) {
            if (stringBuffer != null) {
                stringBuffer.append(Utilities.manageString(GameText.STR_ITEM_REQ_AGI, (item.reqAgi - i4) + ""));
            }
            z = false;
        }
        int i5 = player.get(9);
        if (i5 < item.reqIlt) {
            if (stringBuffer != null) {
                stringBuffer.append(Utilities.manageString(GameText.STR_ITEM_REQ_ILT, (item.reqIlt - i5) + ""));
            }
            z = false;
        }
        int i6 = player.get(10);
        if (i6 >= item.reqWis) {
            return z;
        }
        if (stringBuffer == null) {
            return false;
        }
        stringBuffer.append(Utilities.manageString(GameText.STR_ITEM_REQ_WIS, (item.reqWis - i6) + ""));
        return false;
    }

    private static final String getIdentifyString(short s, short s2, short s3, short s4) {
        int i;
        if (s <= 0 && s3 <= 0) {
            return "";
        }
        String powerDesc = Define.getPowerDesc(s, s2);
        String strMakeColorString = GameText.STR_NOT_EFFECT;
        if (s <= 0 || Tool.isNullText(powerDesc)) {
            powerDesc = GameText.STR_NOT_EFFECT;
        }
        String powerDesc2 = Define.getPowerDesc(s3, s4);
        if (s3 > 0 && !Tool.isNullText(powerDesc2)) {
            strMakeColorString = powerDesc2;
        }
        if (!powerDesc.equals(strMakeColorString)) {
            int i2 = Utilities.COLOR_GRAY;
            if (s == 121) {
                i = 11576954;
            } else {
                i = s == s3 ? -1 : 65280;
            }
            if (s3 != 121) {
                i2 = (s3 != s || s4 >= s2) ? 65280 : 16711680;
            }
            if (i >= 0) {
                powerDesc = PowerString.makeColorString(powerDesc, i);
            }
            if (i2 >= 0) {
                strMakeColorString = PowerString.makeColorString(strMakeColorString, i2);
            }
        }
        return powerDesc + "->" + strMakeColorString;
    }

    private static final String getIdentifyString(short s, short s2, short s3, boolean z, short s4, short s5, short s6, boolean z2) {
        int i;
        if (s <= 0 && s4 <= 0) {
            return "";
        }
        String powerDesc = Define.getPowerDesc(s, s2, s3, z);
        String strMakeColorString = GameText.STR_NOT_EFFECT;
        if (s <= 0 || Tool.isNullText(powerDesc)) {
            powerDesc = GameText.STR_NOT_EFFECT;
        }
        String powerDesc2 = Define.getPowerDesc(s4, s5, s6, z2);
        if (s4 > 0 && !Tool.isNullText(powerDesc2)) {
            strMakeColorString = powerDesc2;
        }
        if (!powerDesc.equals(strMakeColorString)) {
            int i2 = Utilities.COLOR_GRAY;
            if (s == 121) {
                i = 11576954;
            } else {
                i = s == s4 ? -1 : 65280;
            }
            if (s4 != 121) {
                i2 = (s4 != s || s5 >= s2) ? 65280 : 16711680;
            }
            if (i >= 0) {
                powerDesc = PowerString.makeColorString(powerDesc, i);
            }
            if (i2 >= 0) {
                strMakeColorString = PowerString.makeColorString(strMakeColorString, i2);
            }
        }
        return powerDesc + "->" + strMakeColorString;
    }

    public String getAllPowerDesc() {
        StringBuffer stringBuffer = new StringBuffer();
        short s = getpowerValueAdd(this.powerValue1, this.ascensionStar, this.star, isBinded(), isAscension(this.power1));
        String powerDesc = getPowerDesc(this.power1, s);
        if (this.power1 != 0 && s != 0 && !Tool.isNullText(powerDesc)) {
            stringBuffer.append(PowerString.makeColorString(powerDesc, 65280));
            stringBuffer.append("\n");
        }
        short s2 = getpowerValueAdd(this.powerValue2, this.ascensionStar, this.star, isBinded(), isAscension(this.power2));
        String powerDesc2 = getPowerDesc(this.power2, s2);
        if (this.power2 != 0 && s2 != 0 && !Tool.isNullText(powerDesc2)) {
            stringBuffer.append(PowerString.makeColorString(powerDesc2, 65280));
            stringBuffer.append("\n");
        }
        short s3 = getpowerValueAdd(this.powerValue3, this.ascensionStar, this.star, isBinded(), isAscension(this.power3));
        String powerDesc3 = getPowerDesc(this.power3, s3);
        if (this.power3 != 0 && s3 != 0 && !Tool.isNullText(powerDesc3)) {
            stringBuffer.append(PowerString.makeColorString(powerDesc3, 65280));
            stringBuffer.append("\n");
        }
        short s4 = getpowerValueAdd(this.bindPowerValue1, this.ascensionStar, this.star, isBinded(), isAscension(this.bindPower1));
        String powerDesc4 = getPowerDesc(this.bindPower1, s4);
        if (this.bindPower1 != 0 && s4 != 0 && !Tool.isNullText(powerDesc4)) {
            stringBuffer.append(PowerString.makeColorString(powerDesc4, 65280));
            stringBuffer.append("\n");
        }
        short s5 = getpowerValueAdd(this.bindPowerValue2, this.ascensionStar, this.star, isBinded(), isAscension(this.bindPower2));
        String powerDesc5 = getPowerDesc(this.bindPower2, s5);
        if (this.bindPower2 != 0 && s5 != 0 && !Tool.isNullText(powerDesc5)) {
            stringBuffer.append(PowerString.makeColorString(powerDesc5, 65280));
            stringBuffer.append("\n");
        }
        if (!Tool.isNullText(this.skillDesc)) {
            stringBuffer.append(PowerString.makeColorString(this.skillDesc, 16776960));
            stringBuffer.append("\n");
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Failed to calculate best type for var: r0v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v11 ??, new type: short
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v14 ??, new type: short
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v14 ??, new type: short
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v77 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v77 ??, new type: short
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v78 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v78 ??, new type: short
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v80 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v80 ??, new type: short
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v81 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v81 ??, new type: short
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v83 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v83 ??, new type: short
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v14 ??, new type: char
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static java.lang.String getEquipCompareDesc(com.hz.core.Item r25, com.hz.core.Item r26, byte r27) {
        /*
            Method dump skipped, instruction units count: 2332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hz.core.Item.getEquipCompareDesc(com.hz.core.Item, com.hz.core.Item, byte):java.lang.String");
    }

    public String getSkillDesc() {
        return Tool.isNullText(this.skillDesc) ? GameText.STR_NOT_EFFECT : this.skillDesc;
    }

    public String getAttackInfo(boolean z) {
        String strManageString = Utilities.manageString(GameText.STR_ITEM_GET_ATTACK_INFO1, "\n" + getNameInfo() + "\n" + PowerString.makeColorString(getAttackPowerDesc(true), 65280));
        if (!z) {
            return strManageString;
        }
        if (isAttackBroken()) {
            strManageString = strManageString + "\n" + PowerString.makeColorString(GameText.STR_WORLD_ITEM_ATTACH_WARN, 16711680);
        }
        return strManageString + Utilities.manageString(GameText.STR_ITEM_GET_ATTACK_INFO2, getAttachRateDesc(z));
    }

    public String getAttachRateDesc(boolean z) {
        String strConcat;
        if (isAttackBroken()) {
            return "";
        }
        String str = z ? GameText.STR_ITEM_ATTACK_RATE : GameText.STR_ITEM_ATTACK_NEXT_RATE;
        if (this.attachDone < 3) {
            strConcat = str.concat("100%");
        } else {
            strConcat = str.concat("50%");
        }
        return "\n" + PowerString.makeColorString("(" + strConcat + ")", 16776960);
    }

    public String getAttackTwoSureInfo() {
        return Utilities.manageString(GameText.STR_ITEM_ATTACK_ASK, PowerString.makeColorString(getAttackPowerDesc(true), 65280) + "\n" + PowerString.makeColorString(GameText.STR_WORLD_ITEM_ATTACH_WARN, 16711680));
    }

    public boolean isAttackBroken() {
        return (this.status & 32) > 0;
    }

    public void setAttackBroken(boolean z) {
        short s = (short) (this.status & (-33));
        this.status = s;
        if (z) {
            this.status = (short) (s | 32);
        }
    }

    public String getAttackPowerDesc(boolean z) {
        short s;
        short s2 = this.attachPower;
        if (s2 == 0 || (s = this.attachValue) == 0) {
            return "";
        }
        String powerDesc = Define.getPowerDesc(s2, s);
        if (isAttackBroken()) {
            return powerDesc + "(Khảm nạm hủy hoại)";
        }
        if (z) {
            return powerDesc + Utilities.manageString(GameText.STR_ITEM_ATTACK, ((int) this.attachDone) + "/" + this.attachCount);
        }
        return powerDesc + Utilities.manageString(GameText.STR_ITEM_ATTACK, ((int) this.attachDone) + "");
    }

    public String getEnchantInfo() {
        String str;
        if (this.enchantPower1 != 0 && this.enchantPowerValue1 != 0) {
            str = "Thuộc tính phụ ma: " + Define.getPowerDesc(this.enchantPower1, this.enchantPowerValue1);
        } else {
            str = "";
        }
        if (this.enchantPower2 == 0 || this.enchantPowerValue2 == 0) {
            return str;
        }
        if (this.enchantPower1 == 0 || this.enchantPowerValue1 == 0) {
            str = str + "Thuộc tính phụ ma: ";
        }
        return str + " " + Define.getPowerDesc(this.enchantPower2, this.enchantPowerValue2);
    }

    public String getItemSetDesc(Player player) {
        short[] suit;
        int i;
        int i2;
        String string;
        if (player != null && player.getVipLevel() > 0 && player.getVipLevel2() == 0) {
            player.setVipLevel2((byte) 1);
        }
        StringBuffer stringBuffer = new StringBuffer();
        int itemSetID = getItemSetID();
        if (itemSetID <= 0 || (suit = GameWorld.getSuit(itemSetID)) == null || suit.length <= 0) {
            return "";
        }
        int i3 = 0;
        int equipItemSetNum = (!isEquited() || player == null || player.bag == null) ? 0 : player.bag.getEquipItemSetNum(itemSetID);
        stringBuffer.append(PowerString.makeColorString(GameText.STR_ITEM_SET_EFFECT, 16776960));
        while (i3 < suit.length) {
            short s = suit[i3];
            short s2 = suit[i3 + 1];
            short s3 = suit[i3 + 2];
            int i4 = i3 + 4;
            byte b = (byte) suit[i3 + 3];
            i3 += 5;
            byte b2 = (byte) suit[i4];
            if (player != GameWorld.myPlayer ? equipItemSetNum < s || GameWorld.isVipOverDue(player) || player.getVipLevel2() < b : equipItemSetNum < s || b2 <= 0) {
                i = Utilities.COLOR_GRAY;
                i2 = 11576954;
            } else {
                i = 16777215;
                i2 = 65280;
            }
            if (b <= 0) {
                string = "";
            } else {
                StringBuilder sb = new StringBuilder("(");
                sb.append(Utilities.manageString(GameText2.STR_VIP_ITEM_INFO, ((int) b) + ""));
                sb.append(")");
                string = sb.toString();
            }
            stringBuffer.append("\n");
            stringBuffer.append(PowerString.makeColorString(Utilities.manageString(GameText.STR_ITEM_SET_NUM, new String[]{((int) s) + "", Define.getPowerDesc(s2, s3)}), i2));
            stringBuffer.append(PowerString.makeColorString(string, i));
        }
        return stringBuffer.toString();
    }

    private String getVipDesc(Player player) {
        String str;
        String strManageString = Utilities.manageString(GameText.getText(177), ((int) this.vipLevelReq) + "");
        if (this.vipLevelReq == 1) {
            strManageString = GameText.STR_ITEM_DEDICATED;
        }
        boolean z = player != null && player.getVipLevel() < this.vipLevelReq;
        if (!z) {
            z = player != null && GameWorld.isVipOverDue(player);
        }
        if (!GameWorld.isQQVip) {
            str = "VIP";
        } else {
            str = GameText.STR_QQ_DIAMOND;
        }
        String str2 = str + strManageString;
        return z ? PowerString.makeColorString(str2, 16711680) : str2;
    }

    public String getDesc(Player player) {
        return getDesc(player, -1, false);
    }

    public String getDesc(Player player, int i) {
        return getDesc(player, i, false);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0344  */
    /* JADX WARN: Code duplicated, block: B:113:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:116:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:119:0x03db  */
    /* JADX WARN: Code duplicated, block: B:122:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:123:0x0419  */
    /* JADX WARN: Code duplicated, block: B:126:0x041e  */
    /* JADX WARN: Code duplicated, block: B:129:0x044c  */
    /* JADX WARN: Code duplicated, block: B:132:0x047b  */
    /* JADX WARN: Code duplicated, block: B:135:0x0492  */
    /* JADX WARN: Code duplicated, block: B:139:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:142:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:144:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:152:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:156:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:159:0x051d  */
    /* JADX WARN: Code duplicated, block: B:163:0x052c  */
    /* JADX WARN: Code duplicated, block: B:167:0x0539  */
    /* JADX WARN: Code duplicated, block: B:170:0x0558  */
    /* JADX WARN: Code duplicated, block: B:174:0x0567  */
    /* JADX WARN: Code duplicated, block: B:178:0x0575  */
    /* JADX WARN: Code duplicated, block: B:181:0x0594  */
    /* JADX WARN: Code duplicated, block: B:185:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:189:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:192:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:196:0x05df  */
    /* JADX WARN: Code duplicated, block: B:200:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:203:0x060c  */
    /* JADX WARN: Code duplicated, block: B:207:0x061d  */
    /* JADX WARN: Code duplicated, block: B:210:0x0631  */
    /* JADX WARN: Code duplicated, block: B:212:0x0635  */
    /* JADX WARN: Code duplicated, block: B:213:0x064b  */
    /* JADX WARN: Code duplicated, block: B:216:0x0650  */
    /* JADX WARN: Code duplicated, block: B:223:0x069e  */
    /* JADX WARN: Code duplicated, block: B:224:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:227:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:229:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:230:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:233:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:240:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:242:0x06f1  */
    /* JADX WARN: Code duplicated, block: B:260:0x074d  */
    /* JADX WARN: Code duplicated, block: B:261:0x0750  */
    /* JADX WARN: Code duplicated, block: B:265:0x0767  */
    /* JADX WARN: Code duplicated, block: B:97:0x032a  */
    /* JADX WARN: Code duplicated, block: B:98:0x032e  */
    /* JADX WARN: Instruction removed from duplicated block: B:122:0x03f5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:126:0x041e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:129:0x044c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:216:0x0650, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:98:0x032e, please report this as an issue */
    public String getDesc(Player player, int i, boolean z) {
        String str;
        int i2;
        char c;
        String string;
        String string2;
        String info;
        String str2;
        String str3;
        String strConcat;
        int i3;
        int durMax;
        String strManageString;
        byte b;
        byte b2;
        boolean z2;
        String strManageString2;
        boolean z3;
        String strManageString3;
        boolean z4;
        String strManageString4;
        boolean z5;
        String strManageString5;
        boolean z6;
        String strManageString6;
        boolean z7;
        String strManageString7;
        short s;
        short s2;
        String powerDesc;
        int i4;
        String str4;
        StringBuffer stringBuffer = new StringBuffer();
        Vector vector = new Vector();
        byte itemClass = getItemClass();
        if (z) {
            stringBuffer.append(getNameInfo(false));
            stringBuffer.append("\n");
        }
        if (this.ascensionStar > 0) {
            if (isBinded()) {
                stringBuffer.append(GameWorld.getStarInfo(this.star, this.ascensionStar) + " " + GameWorld.getUpgradeStarInfo(this.upgradeStar, this.upgradeAscensionStar) + "\n");
            } else if (this.star <= 0) {
                if (this.upgradeStar > 0) {
                    stringBuffer.append(PowerString.makeColorString(GameWorld.getStarInfo((byte) 0, this.ascensionStar) + " " + GameWorld.getUpgradeStarInfo(this.upgradeStar, this.upgradeAscensionStar) + GameText.STR_ITEM_STAR_BIND_ACTIVATE, Utilities.COLOR_GRAY));
                } else {
                    stringBuffer.append(PowerString.makeColorString(GameWorld.getStarInfo((byte) 0, this.ascensionStar) + " " + GameWorld.getUpgradeStarInfo(this.upgradeStar, this.upgradeAscensionStar) + GameText.STR_ITEM_STAR_BIND_ADD, Utilities.COLOR_GRAY));
                }
            } else {
                stringBuffer.append(PowerString.makeColorString(GameWorld.getStarInfo(this.star, this.ascensionStar) + " " + GameWorld.getUpgradeStarInfo(this.upgradeStar, this.upgradeAscensionStar) + GameText.STR_ITEM_STAR_BIND_ACTIVATE, Utilities.COLOR_GRAY));
            }
        }
        if (this.slotPos != 17) {
            if (isAutoBinding()) {
                str4 = GameText.STR_ITEM_AUTO_BIND;
            } else if (!isBinded()) {
                str4 = GameText.STR_ITEM_NO_BIND;
            } else {
                str4 = GameText.STR_ITEM_HAS_BIND;
            }
            stringBuffer.append(str4);
            if (isIdentifyItem()) {
                stringBuffer.append(" Có thể giám định");
            }
            stringBuffer.append("    " + Define.getItemTypeString(this.type));
            if (isCanEquip()) {
                stringBuffer.append("    " + PowerString.makeColorString(Define.getGradeString(this.grade, isPetType()), Define.getGradeColor(this.grade)));
            }
            stringBuffer.append("\n");
        }
        if (isPetType()) {
            stringBuffer.append(Utilities.manageString("Lv %U", ((int) this.reqLv) + ""));
            if (this.vipLevelReq != 0) {
                stringBuffer.append(getVipDesc(player));
            }
            return stringBuffer.toString();
        }
        if (itemClass == 1) {
            if (this.atkMin != 0 && this.atkMax != 0) {
                vector.addElement(new Object[]{Utilities.manageString(GameText.STR_ITEM_COM_ATK, ((int) this.atkMin) + "~" + ((int) this.atkMax)), null});
            }
            if (getItemHitRate() != 0) {
                vector.addElement(new Object[]{Utilities.manageString(GameText.STR_ITEM_HIT_RATE, getItemHitRate() + ""), null});
            }
            if (this.atk_time != 0) {
                vector.addElement(new Object[]{Utilities.manageString(GameText.STR_ITEM_ATK_TIME, (this.atk_time + 1) + ""), null});
            }
            if (this.type != 24) {
                vector.addElement(new Object[]{Define.getAtkTypeString(this.atkType), null});
            }
        }
        short s3 = this.power1;
        if (s3 != 0 && this.powerValue1 != 0) {
            vector.addElement(new Object[]{getPowerDesc(this.power1, getpowerValueAdd(this.powerValue1, this.ascensionStar, this.star, isBinded(), isAscension(this.power1))), new Integer(isNotOKPower(s3) ? 11576954 : 65280)});
        }
        short s4 = this.power2;
        if (s4 != 0 && this.powerValue2 != 0) {
            vector.addElement(new Object[]{getPowerDesc(this.power2, getpowerValueAdd(this.powerValue2, this.ascensionStar, this.star, isBinded(), isAscension(this.power2))), new Integer(isNotOKPower(s4) ? Utilities.COLOR_GRAY : 65280)});
        }
        short s5 = this.power3;
        if (s5 != 0 && this.powerValue3 != 0) {
            vector.addElement(new Object[]{getPowerDesc(this.power3, getpowerValueAdd(this.powerValue3, this.ascensionStar, this.star, isBinded(), isAscension(this.power3))), new Integer(isNotOKPower(s5) ? Utilities.COLOR_GRAY : 65280)});
        }
        if (this.slotPos != 17) {
            if (!isBinded()) {
                str = GameText.STR_ITEM_NEED_BIND;
                i2 = Utilities.COLOR_GRAY;
            } else {
                str = "(" + GameText.getText(132) + ")";
            }
            if (this.bindPower1 != 0 && (s2 = this.bindPowerValue1) != 0) {
                powerDesc = getPowerDesc(this.bindPower1, getpowerValueAdd(s2, this.ascensionStar, this.star, isBinded(), isAscension(this.bindPower1)));
                if (isNotOKPower(this.bindPower1)) {
                    i4 = Utilities.COLOR_GRAY;
                } else {
                    powerDesc = powerDesc + str;
                    i4 = i2;
                }
                if (!Tool.isNullText(powerDesc)) {
                    vector.addElement(new Object[]{powerDesc, new Integer(i4)});
                }
            }
            if (this.bindPower2 != 0 || (s = this.bindPowerValue2) == 0) {
                c = 1;
            } else {
                String powerDesc2 = getPowerDesc(this.bindPower2, getpowerValueAdd(s, this.ascensionStar, this.star, isBinded(), isAscension(this.bindPower2)));
                if (isNotOKPower(this.bindPower2)) {
                    i2 = Utilities.COLOR_GRAY;
                } else {
                    powerDesc2 = powerDesc2 + str;
                }
                if (Tool.isNullText(powerDesc2)) {
                    c = 1;
                } else {
                    c = 1;
                    vector.addElement(new Object[]{powerDesc2, new Integer(i2)});
                }
            }
            String attackPowerDesc = getAttackPowerDesc(false);
            Integer num = new Integer(65280);
            Object[] objArr = new Object[2];
            objArr[0] = attackPowerDesc;
            objArr[c] = num;
            vector.addElement(objArr);
            String enchantInfo = getEnchantInfo();
            Integer num2 = new Integer(65280);
            Object[] objArr2 = new Object[2];
            objArr2[0] = enchantInfo;
            objArr2[c] = num2;
            vector.addElement(objArr2);
            if (this.isUpgradeItem) {
                itemUpgradeDesc(vector);
            }
            if (!Tool.isNullText(this.skillDesc)) {
                vector.addElement(new Object[]{this.skillDesc, new Integer(16776960)});
            }
            if (this.def_str != 0) {
                StringBuilder sb = new StringBuilder("  ");
                sb.append(Utilities.manageString(GameText.STR_ITEM_GET_DEF_STR, ((int) this.def_str) + ""));
                string = sb.toString();
            } else {
                string = "";
            }
            if (this.def_agi != 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string);
                sb2.append("  ");
                sb2.append(Utilities.manageString(GameText.STR_ITEM_GET_DEF_AGI, ((int) this.def_agi) + ""));
                string = sb2.toString();
            }
            if (this.def_mag != 0) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(string);
                sb3.append("  ");
                sb3.append(Utilities.manageString(GameText.STR_ITEM_GET_DEF_MAG, ((int) this.def_mag) + ""));
                string = sb3.toString();
            }
            if (!Tool.isNullText(string)) {
                vector.addElement(new Object[]{Utilities.manageString(GameText.STR_ITEM_GET_DEF_ARMOR, string), null});
            }
            if (this.reqLv != 0) {
                if (player != null || player.get(106) >= this.reqLv) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                strManageString7 = Utilities.manageString(GameText.getText(177), ((int) this.reqLv) + "");
                StringBuilder sb4 = new StringBuilder("");
                if (z7) {
                    strManageString7 = PowerString.makeColorString(strManageString7, 16711680);
                }
                sb4.append(strManageString7);
                string2 = sb4.toString();
            } else {
                string2 = "";
            }
            if (this.vipLevelReq != 0 && this.slotPos != 17) {
                string2 = string2 + getVipDesc(player);
            }
            if (this.reqStr != 0) {
                if (player != null || player.get(6) >= this.reqStr) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                strManageString6 = Utilities.manageString(GameText.STR_ITEM_GET_REQ_STR, "  " + ((int) this.reqStr));
                StringBuilder sb5 = new StringBuilder();
                sb5.append(string2);
                if (z6) {
                    strManageString6 = PowerString.makeColorString(strManageString6, 16711680);
                }
                sb5.append(strManageString6);
                string2 = sb5.toString();
            }
            if (this.reqCon != 0) {
                if (player != null || player.get(7) >= this.reqCon) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                strManageString5 = Utilities.manageString(GameText.STR_ITEM_GET_REQ_CON, "  " + ((int) this.reqCon));
                StringBuilder sb6 = new StringBuilder();
                sb6.append(string2);
                if (z5) {
                    strManageString5 = PowerString.makeColorString(strManageString5, 16711680);
                }
                sb6.append(strManageString5);
                string2 = sb6.toString();
            }
            if (this.reqAgi != 0) {
                if (player != null || player.get(8) >= this.reqAgi) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                strManageString4 = Utilities.manageString(GameText.STR_ITEM_GET_REQ_AGI, "  " + ((int) this.reqAgi));
                StringBuilder sb7 = new StringBuilder();
                sb7.append(string2);
                if (z4) {
                    strManageString4 = PowerString.makeColorString(strManageString4, 16711680);
                }
                sb7.append(strManageString4);
                string2 = sb7.toString();
            }
            if (this.reqIlt != 0) {
                if (player != null || player.get(9) >= this.reqIlt) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                strManageString3 = Utilities.manageString(GameText.STR_ITEM_GET_REQ_ILT, "  " + ((int) this.reqIlt));
                StringBuilder sb8 = new StringBuilder();
                sb8.append(string2);
                if (z3) {
                    strManageString3 = PowerString.makeColorString(strManageString3, 16711680);
                }
                sb8.append(strManageString3);
                string2 = sb8.toString();
            }
            if (this.reqWis != 0) {
                if (player != null || player.get(10) >= this.reqWis) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                strManageString2 = Utilities.manageString(GameText.STR_ITEM_GET_REQ_WIS, "  " + ((int) this.reqWis));
                StringBuilder sb9 = new StringBuilder();
                sb9.append(string2);
                if (z2) {
                    strManageString2 = PowerString.makeColorString(strManageString2, 16711680);
                }
                sb9.append(strManageString2);
                string2 = sb9.toString();
            }
            if (!Tool.isNullText(string2)) {
                vector.addElement(new Object[]{Utilities.manageString(GameText.STR_CONDITION_NEED, string2), null});
            }
            if (itemClass == 4) {
                b = this.area;
                if (b >= 0) {
                    b2 = 1;
                    vector.addElement(new Object[]{Utilities.manageString(GameText.STR_ITEM_COM_AREA, Define.getSkillAreaString(b)), null});
                } else {
                    b2 = 1;
                }
                if (this.round > b2) {
                    Object[] objArr3 = new Object[2];
                    objArr3[0] = Utilities.manageString(GameText.STR_ITEM_GET_LAST_ROUND, ((int) this.round) + "");
                    objArr3[b2] = null;
                    vector.addElement(objArr3);
                }
            }
            if (this.slotPos != 17 && (durMax = getDurMax(player)) != 0) {
                strManageString = Utilities.manageString(GameText.STR_ITEM_COM_DURA, ((int) this.durability) + "/" + durMax);
                if (this.durability <= 0) {
                    vector.addElement(new Object[]{strManageString, new Integer(16711680)});
                } else {
                    vector.addElement(new Object[]{strManageString, null});
                }
            }
            if (isTimeItem()) {
                if (this.slotPos == 17) {
                    str3 = GameText.STR_ITEM_GET_AGING;
                } else {
                    str3 = GameText.STR_ITEM_GET_VIP_AGING;
                }
                if (isExpired()) {
                    if (this.slotPos != 17 && player.getVip2LevelOverdue() == 0 && player.getMaxVIP() < 2) {
                        strConcat = str3.concat(GameText.STR_ITEM_GET_INACTIVE);
                    } else {
                        strConcat = str3.concat(GameText.STR_ITEM_GET_PAST_DUE);
                    }
                } else {
                    if (!GameWorld.isQQVip && this.slotPos == 17 && player.getVip2LevelOverdue() <= 0) {
                        if (player.getMaxVIP() < 2) {
                            strConcat = str3.concat(GameText.STR_ITEM_GET_INACTIVE);
                        } else {
                            strConcat = str3.concat(GameText.STR_ITEM_GET_PAST_DUE);
                        }
                    } else {
                        strConcat = str3 + getTimeStr();
                        i3 = 65280;
                    }
                    vector.addElement(new Object[]{strConcat, new Integer(i3)});
                }
                i3 = 16711680;
                vector.addElement(new Object[]{strConcat, new Integer(i3)});
            }
            stringBuffer.append(Utilities.composeString(vector, i, 2));
            if (GameWorld.isQQVip && this.slotPos == 17) {
                if (!isExpired()) {
                    str2 = GameText2.STR_QQ_BLUE_DIAMOND_OPEN;
                } else {
                    str2 = GameText2.STR_QQ_BLUE_DIAMOND_CLOSE;
                }
                stringBuffer.append(str2);
                stringBuffer.append("\n");
            }
            new Vector();
            info = getInfo();
            if (!Tool.isNullText(info)) {
                stringBuffer.append(info);
                stringBuffer.append("\n");
            }
            stringBuffer.append(getItemSetDesc(player));
            return stringBuffer.toString();
        }
        str = "";
        i2 = 65280;
        if (this.bindPower1 != 0) {
            powerDesc = getPowerDesc(this.bindPower1, getpowerValueAdd(s2, this.ascensionStar, this.star, isBinded(), isAscension(this.bindPower1)));
            if (isNotOKPower(this.bindPower1)) {
                i4 = Utilities.COLOR_GRAY;
            } else {
                powerDesc = powerDesc + str;
                i4 = i2;
            }
            if (!Tool.isNullText(powerDesc)) {
                vector.addElement(new Object[]{powerDesc, new Integer(i4)});
            }
        }
        if (this.bindPower2 != 0) {
            c = 1;
        } else {
            c = 1;
        }
        String attackPowerDesc2 = getAttackPowerDesc(false);
        Integer num3 = new Integer(65280);
        Object[] objArr4 = new Object[2];
        objArr4[0] = attackPowerDesc2;
        objArr4[c] = num3;
        vector.addElement(objArr4);
        String enchantInfo2 = getEnchantInfo();
        Integer num4 = new Integer(65280);
        Object[] objArr5 = new Object[2];
        objArr5[0] = enchantInfo2;
        objArr5[c] = num4;
        vector.addElement(objArr5);
        if (this.isUpgradeItem) {
            itemUpgradeDesc(vector);
        }
        if (!Tool.isNullText(this.skillDesc)) {
            vector.addElement(new Object[]{this.skillDesc, new Integer(16776960)});
        }
        if (this.def_str != 0) {
            StringBuilder sb10 = new StringBuilder("  ");
            sb10.append(Utilities.manageString(GameText.STR_ITEM_GET_DEF_STR, ((int) this.def_str) + ""));
            string = sb10.toString();
        } else {
            string = "";
        }
        if (this.def_agi != 0) {
            StringBuilder sb11 = new StringBuilder();
            sb11.append(string);
            sb11.append("  ");
            sb11.append(Utilities.manageString(GameText.STR_ITEM_GET_DEF_AGI, ((int) this.def_agi) + ""));
            string = sb11.toString();
        }
        if (this.def_mag != 0) {
            StringBuilder sb12 = new StringBuilder();
            sb12.append(string);
            sb12.append("  ");
            sb12.append(Utilities.manageString(GameText.STR_ITEM_GET_DEF_MAG, ((int) this.def_mag) + ""));
            string = sb12.toString();
        }
        if (!Tool.isNullText(string)) {
            vector.addElement(new Object[]{Utilities.manageString(GameText.STR_ITEM_GET_DEF_ARMOR, string), null});
        }
        if (this.reqLv != 0) {
            if (player != null) {
                z7 = false;
            } else {
                z7 = false;
            }
            strManageString7 = Utilities.manageString(GameText.getText(177), ((int) this.reqLv) + "");
            StringBuilder sb13 = new StringBuilder("");
            if (z7) {
                strManageString7 = PowerString.makeColorString(strManageString7, 16711680);
            }
            sb13.append(strManageString7);
            string2 = sb13.toString();
        } else {
            string2 = "";
        }
        if (this.vipLevelReq != 0) {
            string2 = string2 + getVipDesc(player);
        }
        if (this.reqStr != 0) {
            if (player != null) {
                z6 = false;
            } else {
                z6 = false;
            }
            strManageString6 = Utilities.manageString(GameText.STR_ITEM_GET_REQ_STR, "  " + ((int) this.reqStr));
            StringBuilder sb14 = new StringBuilder();
            sb14.append(string2);
            if (z6) {
                strManageString6 = PowerString.makeColorString(strManageString6, 16711680);
            }
            sb14.append(strManageString6);
            string2 = sb14.toString();
        }
        if (this.reqCon != 0) {
            if (player != null) {
                z5 = false;
            } else {
                z5 = false;
            }
            strManageString5 = Utilities.manageString(GameText.STR_ITEM_GET_REQ_CON, "  " + ((int) this.reqCon));
            StringBuilder sb15 = new StringBuilder();
            sb15.append(string2);
            if (z5) {
                strManageString5 = PowerString.makeColorString(strManageString5, 16711680);
            }
            sb15.append(strManageString5);
            string2 = sb15.toString();
        }
        if (this.reqAgi != 0) {
            if (player != null) {
                z4 = false;
            } else {
                z4 = false;
            }
            strManageString4 = Utilities.manageString(GameText.STR_ITEM_GET_REQ_AGI, "  " + ((int) this.reqAgi));
            StringBuilder sb16 = new StringBuilder();
            sb16.append(string2);
            if (z4) {
                strManageString4 = PowerString.makeColorString(strManageString4, 16711680);
            }
            sb16.append(strManageString4);
            string2 = sb16.toString();
        }
        if (this.reqIlt != 0) {
            if (player != null) {
                z3 = false;
            } else {
                z3 = false;
            }
            strManageString3 = Utilities.manageString(GameText.STR_ITEM_GET_REQ_ILT, "  " + ((int) this.reqIlt));
            StringBuilder sb17 = new StringBuilder();
            sb17.append(string2);
            if (z3) {
                strManageString3 = PowerString.makeColorString(strManageString3, 16711680);
            }
            sb17.append(strManageString3);
            string2 = sb17.toString();
        }
        if (this.reqWis != 0) {
            if (player != null) {
                z2 = false;
            } else {
                z2 = false;
            }
            strManageString2 = Utilities.manageString(GameText.STR_ITEM_GET_REQ_WIS, "  " + ((int) this.reqWis));
            StringBuilder sb18 = new StringBuilder();
            sb18.append(string2);
            if (z2) {
                strManageString2 = PowerString.makeColorString(strManageString2, 16711680);
            }
            sb18.append(strManageString2);
            string2 = sb18.toString();
        }
        if (!Tool.isNullText(string2)) {
            vector.addElement(new Object[]{Utilities.manageString(GameText.STR_CONDITION_NEED, string2), null});
        }
        if (itemClass == 4) {
            b = this.area;
            if (b >= 0) {
                b2 = 1;
                vector.addElement(new Object[]{Utilities.manageString(GameText.STR_ITEM_COM_AREA, Define.getSkillAreaString(b)), null});
            } else {
                b2 = 1;
            }
            if (this.round > b2) {
                Object[] objArr6 = new Object[2];
                objArr6[0] = Utilities.manageString(GameText.STR_ITEM_GET_LAST_ROUND, ((int) this.round) + "");
                objArr6[b2] = null;
                vector.addElement(objArr6);
            }
        }
        if (this.slotPos != 17) {
            strManageString = Utilities.manageString(GameText.STR_ITEM_COM_DURA, ((int) this.durability) + "/" + durMax);
            if (this.durability <= 0) {
                vector.addElement(new Object[]{strManageString, new Integer(16711680)});
            } else {
                vector.addElement(new Object[]{strManageString, null});
            }
        }
        if (isTimeItem()) {
            if (this.slotPos == 17) {
                str3 = GameText.STR_ITEM_GET_AGING;
            } else {
                str3 = GameText.STR_ITEM_GET_VIP_AGING;
            }
            if (isExpired()) {
                if (this.slotPos != 17) {
                    strConcat = str3.concat(GameText.STR_ITEM_GET_PAST_DUE);
                } else {
                    strConcat = str3.concat(GameText.STR_ITEM_GET_PAST_DUE);
                }
            } else {
                if (!GameWorld.isQQVip) {
                }
                strConcat = str3 + getTimeStr();
                i3 = 65280;
                vector.addElement(new Object[]{strConcat, new Integer(i3)});
            }
            i3 = 16711680;
            vector.addElement(new Object[]{strConcat, new Integer(i3)});
        }
        stringBuffer.append(Utilities.composeString(vector, i, 2));
        if (GameWorld.isQQVip) {
            if (!isExpired()) {
                str2 = GameText2.STR_QQ_BLUE_DIAMOND_OPEN;
            } else {
                str2 = GameText2.STR_QQ_BLUE_DIAMOND_CLOSE;
            }
            stringBuffer.append(str2);
            stringBuffer.append("\n");
        }
        new Vector();
        info = getInfo();
        if (!Tool.isNullText(info)) {
            stringBuffer.append(info);
            stringBuffer.append("\n");
        }
        stringBuffer.append(getItemSetDesc(player));
        return stringBuffer.toString();
    }

    public void itemUpgradeDesc(Vector vector) {
        String str;
        if (vector == null) {
            vector = new Vector();
        }
        if (this.slotPos == 17) {
            str = "";
        } else if (!isBinded()) {
            str = GameText.STR_ITEM_NEED_BIND;
        } else {
            str = "(" + GameText.getText(132) + ")";
        }
        int i = 7039851;
        if (this.power4 != 0 && this.powerValue4 != 0) {
            int i2 = (!isBinded() || isNotOKPower(this.power4)) ? 7039851 : 4177151;
            String powerDesc = getPowerDesc(this.power4, getpowerValueAdd(this.powerValue4, this.upgradeAscensionStar, this.upgradeStar, isBinded(), isAscension(this.power4)));
            if (!isNotOKPower(this.power4)) {
                powerDesc = powerDesc + str;
            }
            vector.addElement(new Object[]{powerDesc, new Integer(i2)});
        }
        if (this.power5 != 0 && this.powerValue5 != 0) {
            int i3 = (!isBinded() || isNotOKPower(this.power5)) ? 7039851 : 4177151;
            String powerDesc2 = getPowerDesc(this.power5, getpowerValueAdd(this.powerValue5, this.upgradeAscensionStar, this.upgradeStar, isBinded(), isAscension(this.power5)));
            if (!isNotOKPower(this.power5)) {
                powerDesc2 = powerDesc2 + str;
            }
            vector.addElement(new Object[]{powerDesc2, new Integer(i3)});
        }
        if (this.power6 != 0 && this.powerValue6 != 0) {
            int i4 = (!isBinded() || isNotOKPower(this.power6)) ? 7039851 : 4177151;
            String powerDesc3 = getPowerDesc(this.power6, getpowerValueAdd(this.powerValue6, this.upgradeAscensionStar, this.upgradeStar, isBinded(), isAscension(this.power6)));
            if (!isNotOKPower(this.power6)) {
                powerDesc3 = powerDesc3 + str;
            }
            vector.addElement(new Object[]{powerDesc3, new Integer(i4)});
        }
        if (this.power7 == 0 || this.powerValue7 == 0) {
            return;
        }
        if (isBinded() && !isNotOKPower(this.power7)) {
            i = 4177151;
        }
        String powerDesc4 = getPowerDesc(this.power7, getpowerValueAdd(this.powerValue7, this.upgradeAscensionStar, this.upgradeStar, isBinded(), isAscension(this.power7)));
        if (!isNotOKPower(this.power7)) {
            powerDesc4 = powerDesc4 + str;
        }
        vector.addElement(new Object[]{powerDesc4, new Integer(i)});
    }

    protected String getTimeStr() {
        long jCurrentTimeMillis = this.expireTime - System.currentTimeMillis();
        if (jCurrentTimeMillis <= 0) {
            return "";
        }
        int i = (int) (jCurrentTimeMillis / 60000);
        if (jCurrentTimeMillis % 60000 > 0) {
            i++;
        }
        return Utilities.getTimeStrByMin(i, true);
    }

    protected String getPowerDesc(int i, short s) {
        if (i == 131) {
            return "";
        }
        return Define.getPowerDesc(i, s);
    }

    public String getIconString(int i) {
        return PowerString.makeItemIconString(this.bagIcon, this.grade, i);
    }

    public String getNameInfo(boolean z) {
        String strMakeColorString;
        String strMakeColorString2 = PowerString.makeColorString(this.name, Define.getGradeColor(this.grade));
        if (!this.isUpgradeItem) {
            strMakeColorString = "";
        } else {
            strMakeColorString = PowerString.makeColorString("(Tiến bậc)", 16776960);
        }
        if (!z) {
            return strMakeColorString2 + strMakeColorString;
        }
        return getIconString(0) + strMakeColorString2 + strMakeColorString;
    }

    public String getNameInfo() {
        return getNameInfo(true);
    }

    public String getItemInfo(int i) {
        return getNameInfo() + "\n" + getDesc(GameWorld.myPlayer, i - 14);
    }

    public static String getRewardItemListDesc(Item[] itemArr) {
        if (itemArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < itemArr.length; i++) {
            Item item = itemArr[i];
            if (item != null) {
                stringBuffer.append(item.getRewardDesc());
                if ((i & 1) == 0) {
                    stringBuffer.append("    ");
                } else {
                    stringBuffer.append("\n");
                }
            }
        }
        return stringBuffer.toString();
    }

    public String getRewardDesc() {
        short s = this.quantity;
        if (s <= 1) {
            s = 0;
        }
        return getIconString(s) + getNameInfo(false);
    }

    public boolean doViewItem() {
        Message receiveMsg;
        if (!isStatusBit(1024)) {
            if (!MsgHandler.waitForRequest(MsgHandler.createItemInfoMsg(this.id)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
                return false;
            }
            try {
                fromBytesAtts2(this, receiveMsg);
                this.durability = this.durMax;
                MsgHandler.processGetSuitInfoMsg(receiveMsg);
                setStatusBit(true, 1024);
            } catch (Exception unused) {
                return false;
            }
        }
        UIHandler.alertMessage(this.name, getDesc(GameWorld.myPlayer), 6, true);
        return true;
    }

    public boolean doMailViewItem(Mail mail) {
        Message receiveMsg;
        if (mail == null) {
            return false;
        }
        if (!isStatusBit(1024)) {
            if (!MsgHandler.waitForRequest(MsgHandler.createMailSeeItem(mail.id, (byte) this.slotPos)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
                return false;
            }
            try {
                fromBytes(this, receiveMsg);
                MsgHandler.processGetSuitInfoMsg(receiveMsg);
                setStatusBit(true, 1024);
            } catch (Exception unused) {
                return false;
            }
        }
        UIHandler.alertMessage(this.name, getDesc(GameWorld.myPlayer), 6, true);
        return true;
    }

    public static Item getOneKeyQuickHP() {
        Item item = new Item();
        item.name = GameText.STR_ITEM_ONE_KEY_RECOVERY;
        item.id = ITEM_ID_QUICK_FILL_HP;
        item.bagIcon = (short) 17;
        item.grade = (byte) 1;
        item.setInfo(GameText.STR_ITEM_ONE_KEY_RECOVERY_INFO);
        return item;
    }

    public static Item getOneKeySpriteGuide() {
        Item item = new Item();
        item.name = GameText.STR_SPRITE_GUIDE;
        item.id = ITEM_ID_SPRITE_GUIDE;
        item.bagIcon = (short) 36;
        item.grade = (byte) 4;
        item.setInfo(GameText.STR_SPRITE_GUIDE_INFO);
        return item;
    }

    public static Item getOneKeyWorldShop() {
        Item item = new Item();
        item.name = GameText.STR_WORLD_SHOP;
        item.id = ITEM_ID_WORLD_SHOP;
        item.bagIcon = (short) 28;
        item.grade = (byte) 4;
        item.setInfo(GameText.STR_ENTER_WORLD_SHOP);
        return item;
    }

    public boolean isVipTimeItem() {
        int i = this.id;
        return 41000 <= i && i <= 41008;
    }

    public boolean isVipSignItem() {
        int i = this.id;
        return 41000 <= i && i <= 41019;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004f  */
    public String getVipSignItemInfo(boolean z) {
        String str;
        int i;
        String str2;
        short s;
        short s2;
        int i2;
        short s3 = this.power1;
        int i3 = Utilities.COLOR_GRAY;
        String str3 = "";
        if (s3 == 0 || this.powerValue1 == 0) {
            str = "";
        } else {
            int i4 = isNotOKPower(s3) ? 11576954 : 65280;
            String powerDesc = getPowerDesc(this.power1, getpowerValueAdd(this.powerValue1, this.ascensionStar, this.star, isBinded(), isAscension(this.power1)));
            if (Tool.isNullText(powerDesc)) {
                str = "";
            } else {
                str = "" + PowerString.makeColorString(powerDesc, i4) + "\n";
            }
        }
        short s4 = this.power2;
        if (s4 != 0 && this.powerValue2 != 0) {
            int i5 = isNotOKPower(s4) ? 11576954 : 65280;
            String powerDesc2 = getPowerDesc(this.power2, getpowerValueAdd(this.powerValue2, this.ascensionStar, this.star, isBinded(), isAscension(this.power2)));
            if (!Tool.isNullText(powerDesc2)) {
                str = str + PowerString.makeColorString(powerDesc2, i5) + "\n";
            }
        }
        short s5 = this.power3;
        if (s5 != 0 && this.powerValue3 != 0) {
            int i6 = isNotOKPower(s5) ? 11576954 : 65280;
            String powerDesc3 = getPowerDesc(this.power3, getpowerValueAdd(this.powerValue3, this.ascensionStar, this.star, isBinded(), isAscension(this.power3)));
            if (!Tool.isNullText(powerDesc3)) {
                str = str + PowerString.makeColorString(powerDesc3, i6) + "\n";
            }
        }
        if (this.slotPos == 17) {
            i = 65280;
        } else if (!isBinded()) {
            str3 = GameText.STR_ITEM_NEED_BIND;
            i = 11576954;
        } else {
            str3 = "(" + GameText.getText(132) + ")";
            i = 65280;
        }
        if (this.bindPower1 != 0 && (s2 = this.bindPowerValue1) != 0) {
            String powerDesc4 = getPowerDesc(this.bindPower1, getpowerValueAdd(s2, this.ascensionStar, this.star, isBinded(), isAscension(this.bindPower1)));
            if (isNotOKPower(this.bindPower1)) {
                i2 = 11576954;
            } else {
                powerDesc4 = powerDesc4 + str3;
                i2 = i;
            }
            if (!Tool.isNullText(powerDesc4)) {
                str = str + PowerString.makeColorString(powerDesc4, i2) + "\n";
            }
        }
        if (this.bindPower2 != 0 && (s = this.bindPowerValue2) != 0) {
            String powerDesc5 = getPowerDesc(this.bindPower2, getpowerValueAdd(s, this.ascensionStar, this.star, isBinded(), isAscension(this.bindPower2)));
            if (!isNotOKPower(this.bindPower2)) {
                powerDesc5 = powerDesc5 + str3;
                i3 = i;
            }
            if (!Tool.isNullText(powerDesc5)) {
                str = str + PowerString.makeColorString(powerDesc5, i3) + "\n";
            }
        }
        if (isVipTimeItem()) {
            if (this.slotPos != 17) {
                str2 = GameText.STR_ITEM_GET_AGING;
            } else {
                str2 = GameText.STR_ITEM_GET_VIP_AGING;
            }
            str = str + PowerString.makeColorString(str2 + getTimeStr(), 65280) + "\n";
        }
        return str + this.info;
    }
}
