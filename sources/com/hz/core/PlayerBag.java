package com.hz.core;

import com.hz.actor.Model;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.main.GameWorld;
import com.hz.sprite.GameSprite;
import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class PlayerBag {
    public static final byte ARMOR_AMULET_POS = 14;
    public static final byte ARMOR_BACK_POS = 4;
    public static final byte ARMOR_CLOTHES_POS = 5;
    public static final byte ARMOR_FASHION_POS = 3;
    public static final byte ARMOR_HAND_POS = 6;
    public static final byte ARMOR_HEAD_POS = 7;
    public static final byte ARMOR_NECKLACE_POS = 0;
    public static final byte ARMOR_RING_LEFT_POS = 2;
    public static final byte ARMOR_RING_RIGHT_POS = 16;
    public static final byte ARMOR_SHOES_POS = 9;
    public static final byte ARMOR_SHOULDER_POS = 13;
    public static final byte ARMOR_TRANSPORT_POS = 15;
    public static final byte ARMOR_TROUSERS_POS = 12;
    public static final byte ARMOR_WAIST_POS = 11;
    public static final int BAG_SIZE = 90;
    public static final byte BAG_START = 30;
    public static final int CLEAR_BAG_INTEGRAL = 3;
    public static final int CLEAR_BAG_MAIL_SELECT = 1;
    public static final int CLEAR_BAG_SELLING_STATUS = 0;
    public static final int CLEAR_BAG_SHOP_LOCKED = 2;
    public static final int DEAD_DUR_DOWN = 10;
    public static final byte DUR_CHANGE_TYPE_PERCENT = 2;
    public static final byte DUR_CHANGE_TYPE_POINT = 1;
    public static final int DUR_DOWN_POINT = 1;
    public static final int EACH_BAG_SIZE = 30;
    public static final byte EQUIP_POS_END = 30;
    public static final byte EQUIP_POS_START = 0;
    public static final int HIGHT_VIPSTORE_START = 276;
    public static final int HIGHT_VIP_5_STORE_END = 296;
    public static final int HIGHT_VIP_6_STORE_END = 316;
    public static final int HIGHT_VIP_7_STORE_END = 336;
    public static final int HIGHT_VIP_8_STORE_END = 356;
    public static final int HIGHT_VIP_9_STORE_END = 376;
    public static final int MAX_BAG_NUM = 2;
    public static final byte MAX_HIGHT_VIP_5_STORE_SIZE = 20;
    public static final byte MAX_HIGHT_VIP_6_STORE_SIZE = 40;
    public static final byte MAX_HIGHT_VIP_7_STORE_SIZE = 60;
    public static final byte MAX_HIGHT_VIP_8_STORE_SIZE = 80;
    public static final byte MAX_HIGHT_VIP_9_STORE_SIZE = 100;
    public static final int MAX_MOBILE_WAREHOUSE_SIZE = 270;
    public static final byte MAX_STORE_SIZE = 60;
    public static final byte MAX_VIP7STORE_SIZE = 102;
    public static final byte MAX_VIP8STORE_SIZE = 114;
    public static final byte MAX_VIP9STORE_SIZE = 126;
    public static final byte MAX_VIPSTORE_SIZE = 90;
    public static final int MOBILE_WAREHOUSE_1_STORE_END = 1030;
    public static final int MOBILE_WAREHOUSE_2_STORE_END = 1060;
    public static final int MOBILE_WAREHOUSE_3_STORE_END = 1090;
    public static final int MOBILE_WAREHOUSE_4_STORE_END = 1120;
    public static final int MOBILE_WAREHOUSE_5_STORE_END = 1150;
    public static final int MOBILE_WAREHOUSE_6_STORE_END = 1180;
    public static final int MOBILE_WAREHOUSE_7_STORE_END = 1210;
    public static final int MOBILE_WAREHOUSE_8_STORE_END = 1240;
    public static final int MOBILE_WAREHOUSE_9_STORE_END = 1270;
    public static final int MOBILE_WAREHOUSE_START = 1000;
    public static final byte PET_POS = 1;
    public static final int RESERVE_STORE_SIZE = 624;
    public static final byte SPIRIT_POS = 17;
    public static final int STORE_END = 150;
    public static final int STORE_START = 90;
    public static final int TYPE_BAG_POS = 2;
    public static final int TYPE_EQUIP_POS = 1;
    public static final int TYPE_HIGHT_VIPSTORAGE_POS = 5;
    public static final int TYPE_MOVEWAREHOUSE_STORAGE_ALLPOS = 7;
    public static final int TYPE_MOVEWAREHOUSE_STORAGE_POS = 6;
    public static final int TYPE_STORAGE_POS = 3;
    public static final int TYPE_VIPSTORAGE_POS = 4;
    public static final int VIP7STORE_END = 252;
    public static final int VIP8STORE_END = 264;
    public static final int VIP9STORE_END = 276;
    public static final int VIPSTORE_END = 240;
    public static final int VIPSTORE_START = 150;
    public static final byte WEAPON_LEFT_POS = 8;
    public static final byte WEAPON_RIGHT_POS = 10;
    Player player;
    int playerID;
    public int bagEnd = 89;
    public Item[] store = new Item[MOBILE_WAREHOUSE_9_STORE_END];

    public static boolean isOneHandWeaponType(int i) {
        return i == 13 || i == 15 || i == 21 || i == 35 || i == 37;
    }

    public static boolean isValidEquipPos(short s) {
        return s >= 0 && s < 30;
    }

    public static boolean isValidWeaponPos(short s) {
        return s == 8 || s == 10;
    }

    public boolean isTwoHandWeaponType(byte b) {
        return b == 14 || b == 16 || b == 18 || b == 19 || b == 20 || b == 22 || b == 34 || b == 23 || b == 36 || b == 38 || b == 39;
    }

    public boolean isValidMoveWareHousePos(short s) {
        return s >= 1000 && s <= 1269;
    }

    public int getVipStorageEnd() {
        byte maxVIP = this.player.getMaxVIP();
        if (maxVIP == 7) {
            return 251;
        }
        if (maxVIP == 8) {
            return 263;
        }
        return maxVIP == 9 ? 275 : 239;
    }

    public int getHightVipStorageEnd() {
        byte maxVIP = this.player.getMaxVIP();
        if (maxVIP == 5) {
            return 295;
        }
        if (maxVIP == 6) {
            return UIDefine.TYPE_PLAYER_INFO_TAB_TALENT_LIST;
        }
        if (maxVIP == 7) {
            return 335;
        }
        if (maxVIP == 8) {
            return 355;
        }
        return maxVIP == 9 ? 375 : -1;
    }

    public int getMoveWarehouseStorageEnd() {
        switch (Model.getPlayerMoveWarehouseMax(this.player)) {
            case 1:
                return 1029;
            case 2:
                return 1059;
            case 3:
                return 1089;
            case 4:
                return 1119;
            case 5:
                return 1149;
            case 6:
                return 1179;
            case 7:
                return GameSprite.SPRITE_CURSOR;
            case 8:
                return 1239;
            default:
                return 1269;
        }
    }

    public int getCurrMoveWarehouseStorageStart() {
        switch (MoveWarehouse.currMoveWarehouse) {
            case 2:
                return MOBILE_WAREHOUSE_1_STORE_END;
            case 3:
                return MOBILE_WAREHOUSE_2_STORE_END;
            case 4:
                return MOBILE_WAREHOUSE_3_STORE_END;
            case 5:
                return MOBILE_WAREHOUSE_4_STORE_END;
            case 6:
                return MOBILE_WAREHOUSE_5_STORE_END;
            case 7:
                return MOBILE_WAREHOUSE_6_STORE_END;
            case 8:
                return MOBILE_WAREHOUSE_7_STORE_END;
            case 9:
                return MOBILE_WAREHOUSE_8_STORE_END;
            default:
                return 1000;
        }
    }

    public int getCurrMoveWarehouseStorageEnd() {
        switch (MoveWarehouse.currMoveWarehouse) {
            case 2:
                return 1059;
            case 3:
                return 1089;
            case 4:
                return 1119;
            case 5:
                return 1149;
            case 6:
                return 1179;
            case 7:
                return GameSprite.SPRITE_CURSOR;
            case 8:
                return 1239;
            case 9:
                return 1269;
            default:
                return 1029;
        }
    }

    public boolean isValidVipStoragePos(int i) {
        return i >= 150 && i <= getVipStorageEnd();
    }

    public boolean isValidHightVipStoragePos(int i) {
        return i >= 276 && i <= getHightVipStorageEnd();
    }

    public boolean isValidMoveWareStoragePos(int i) {
        return i >= 1000 && i <= getMoveWarehouseStorageEnd();
    }

    public int getStorageNum() {
        return this.player.numStroe;
    }

    public int getStorageEnd() {
        return this.player.numStroe + UIHandler.SUB_TYPE_CREATE_CARD_MENU;
    }

    public boolean isValidStoragePos(int i) {
        return i >= 90 && i <= getStorageEnd();
    }

    public boolean isStorageFull() {
        int[] startEndPos = getStartEndPos(3);
        if (startEndPos != null) {
            for (int i = startEndPos[0]; i <= startEndPos[1]; i++) {
                if (getItem(i) == null) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean putItemByStorage(Item item) {
        if (item == null) {
            return false;
        }
        short s = item.slotPos;
        if (!isValidBagPos(s) || !isValidStoragePos((short) addStorageItem(item))) {
            return false;
        }
        this.store[s] = null;
        return true;
    }

    public boolean putItemByVIPStorage(Item item) {
        if (item == null) {
            return false;
        }
        short s = item.slotPos;
        if (!isValidBagPos(s) || !isValidVipStoragePos((short) addVIPStorageItem(item))) {
            return false;
        }
        this.store[s] = null;
        return true;
    }

    public boolean putItemByHightVIPStorage(Item item) {
        if (item == null) {
            return false;
        }
        short s = item.slotPos;
        if (!isValidBagPos(s) || !isValidHightVipStoragePos((short) addHightVIPStorageItem(item))) {
            return false;
        }
        this.store[s] = null;
        return true;
    }

    public boolean putMoveWarehouseItemStorageToBag(Item item) {
        if (item == null) {
            return false;
        }
        short s = item.slotPos;
        if (!isValidBagPos(s) || !isValidMoveWareStoragePos((short) addMoveWarehouseStorageBagItem(item))) {
            return false;
        }
        this.store[s] = null;
        return true;
    }

    public boolean putMoveWarehouseItemStorageToPersonal(Item item) {
        if (item == null) {
            return false;
        }
        short s = item.slotPos;
        if (!isValidMoveWareHousePos(s) || !isValidStoragePos((short) addStorageItem(item))) {
            return false;
        }
        this.store[s] = null;
        return true;
    }

    public boolean putMoveWarehouseItemStorageToVIP(Item item) {
        if (item == null) {
            return false;
        }
        short s = item.slotPos;
        if (!isValidMoveWareHousePos(s) || !isValidVipStoragePos((short) addVIPStorageItem(item))) {
            return false;
        }
        this.store[s] = null;
        return true;
    }

    public boolean putMoveWarehouseItemStorageToHightVIP(Item item) {
        if (item == null) {
            return false;
        }
        short s = item.slotPos;
        if (!isValidMoveWareHousePos(s) || !isValidHightVipStoragePos((short) addHightVIPStorageItem(item))) {
            return false;
        }
        this.store[s] = null;
        return true;
    }

    public boolean getItemByStorage(Item item) {
        if (item == null) {
            return false;
        }
        short s = item.slotPos;
        if (!isValidStoragePos(s) || !isValidBagPos((short) addItem(item))) {
            return false;
        }
        this.store[s] = null;
        return true;
    }

    public boolean getItemByVIPStorage(Item item) {
        if (item == null) {
            return false;
        }
        short s = item.slotPos;
        if (!isValidVipStoragePos(s) || !isValidBagPos((short) addItem(item))) {
            return false;
        }
        this.store[s] = null;
        return true;
    }

    public boolean getItemByHightVIPStorage(Item item) {
        if (item == null) {
            return false;
        }
        short s = item.slotPos;
        if (!isValidHightVipStoragePos(s) || !isValidBagPos((short) addItem(item))) {
            return false;
        }
        this.store[s] = null;
        return true;
    }

    public boolean getItemByMoveWarehouseStorage(Item item) {
        if (item == null) {
            return false;
        }
        short s = item.slotPos;
        if (!isValidMoveWareStoragePos(s) || !isValidBagPos((short) addItem(item))) {
            return false;
        }
        this.store[s] = null;
        return true;
    }

    public boolean getMoveWarehouseItemByPersonalStorage(Item item) {
        if (item == null) {
            return false;
        }
        short s = item.slotPos;
        if (!isValidStoragePos(s) || !isValidMoveWareHousePos((short) addMoveWarehouseStorageItem(item))) {
            return false;
        }
        this.store[s] = null;
        return true;
    }

    public boolean getMoveWarehouseItemByVIPStorage(Item item) {
        if (item == null) {
            return false;
        }
        short s = item.slotPos;
        if (!isValidVipStoragePos(s) || !isValidMoveWareHousePos((short) addMoveWarehouseStorageItem(item))) {
            return false;
        }
        this.store[s] = null;
        return true;
    }

    public boolean getMoveWarehouseItemByHightVIPStorage(Item item) {
        if (item == null) {
            return false;
        }
        short s = item.slotPos;
        if (!isValidHightVipStoragePos(s) || !isValidMoveWareHousePos((short) addMoveWarehouseStorageItem(item))) {
            return false;
        }
        this.store[s] = null;
        return true;
    }

    public void clearStorageItem() {
        clearItem(90, getStorageEnd());
    }

    public void clearVipStorageItem() {
        clearItem(150, getVipStorageEnd());
    }

    public void clearHightVipStorageItem() {
        clearItem(276, getHightVipStorageEnd());
    }

    public void clearMoveWarehouseStorageItem() {
        clearItem(1000, getMoveWarehouseStorageEnd());
    }

    public void clearEquipAndBagItem() {
        clearItem(0, this.bagEnd);
    }

    private void clearItem(int i, int i2) {
        while (i <= i2) {
            this.store[i] = null;
            i++;
        }
    }

    public void clearItem2(int i, int i2) {
        while (i <= i2) {
            this.store[i] = null;
            i++;
        }
    }

    public PlayerBag getClone(Player player) {
        PlayerBag playerBag = new PlayerBag(player);
        setPlayerBagData(playerBag);
        return playerBag;
    }

    private void setPlayerBagData(PlayerBag playerBag) {
        playerBag.bagEnd = this.bagEnd;
        if (this.store != null) {
            for (short s = 0; s < 30; s = (short) (s + 1)) {
                Item item = getItem(s);
                if (item != null) {
                    Item itemClone = item.m427clone();
                    item.setVarItemDataTo(itemClone);
                    playerBag.setItem(itemClone);
                }
            }
        }
    }

    public PlayerBag(Player player) {
        if (player == null) {
            return;
        }
        this.player = player;
    }

    public int initBagItem(Vector vector) {
        if (this.store == null) {
            Tool.error("PlayerBag.initBagItem() 背包为空. PID ---> " + this.playerID);
            return -1;
        }
        if (vector == null) {
            Tool.error("PlayerBag.initBagItem() 物品列表为空. PID ---> " + this.playerID);
            return -2;
        }
        for (int i = 0; i < vector.size(); i++) {
            setItem((Item) vector.elementAt(i));
        }
        return 1;
    }

    public int get(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
                return get(i, (short) 0, (short) 30);
            case 4:
            case 5:
            case 6:
            case 7:
                return get(i, new int[]{8, 10});
            case 8:
                return getItemAtkType();
            default:
                return 0;
        }
    }

    public int get(int i, short s) {
        Item item;
        if (isValidPos(s) && (item = this.store[s]) != null) {
            return item.get(i);
        }
        return -1;
    }

    public int get(int i, int[] iArr) {
        Item item;
        if (iArr == null || iArr.length <= 0) {
            return 0;
        }
        int i2 = 0;
        for (short s = 0; s < iArr.length; s = (short) (s + 1)) {
            int i3 = iArr[s];
            if (isValidPos(s) && (item = this.store[i3]) != null) {
                i2 += item.get(i);
            }
        }
        return i2;
    }

    public int get(int i, short s, short s2) {
        Item item;
        int i2 = 0;
        while (s < s2) {
            if (isValidPos(s) && (item = this.store[s]) != null) {
                i2 += item.get(i);
            }
            s = (short) (s + 1);
        }
        return i2;
    }

    public int getItemAtkType() {
        int i = get(8, (short) 8);
        if (i != -1) {
            return i;
        }
        int i2 = get(8, (short) 10);
        if (i2 != -1) {
            return i2;
        }
        return 0;
    }

    public int getEquipPowerValue(int i) {
        if (i <= 0) {
            return 0;
        }
        int powerValue = 0;
        for (short s = 0; s < 30; s = (short) (s + 1)) {
            Item item = this.store[s];
            if (item != null) {
                powerValue += item.getPowerValue(i);
            }
        }
        return powerValue;
    }

    public int getEquipItemSetNum(int i) {
        if (i <= 0) {
            return 0;
        }
        int i2 = 0;
        for (short s = 0; s < 30; s = (short) (s + 1)) {
            Item item = this.store[s];
            if (item != null && item.get(10) == i) {
                i2++;
            }
        }
        return i2;
    }

    private synchronized int addVIPStorageItem(Item item) {
        if (item == null) {
            return -1;
        }
        return addItem(4, item, item.quantity);
    }

    private synchronized int addHightVIPStorageItem(Item item) {
        if (item == null) {
            return -1;
        }
        return addItem(5, item, item.quantity);
    }

    private synchronized int addMoveWarehouseStorageItem(Item item) {
        if (item == null) {
            return -1;
        }
        return addItem(6, item, item.quantity);
    }

    public synchronized int addMoveWarehouseStorageItem(Item item, short s) {
        if (item == null) {
            return -1;
        }
        return addItem(6, item, s);
    }

    private synchronized int addMoveWarehouseStorageBagItem(Item item) {
        if (item == null) {
            return -1;
        }
        return addItem(7, item, item.quantity);
    }

    private synchronized int addStorageItem(Item item) {
        if (item == null) {
            return -1;
        }
        return addItem(3, item, item.quantity);
    }

    public synchronized int addItem(Item item) {
        if (item == null) {
            return -1;
        }
        return addItem(item, item.quantity);
    }

    public synchronized int addItem(Item item, short s) {
        return addItem(2, item, s);
    }

    private synchronized int addItem(int i, Item item, short s) {
        if (item == null) {
            return -1;
        }
        if (s <= 0) {
            return -2;
        }
        if (item.isStackable() && s > item.stackNum) {
            return -3;
        }
        short sNextFreePos = (short) nextFreePos(i, item, s, true);
        if (!isValidPos(sNextFreePos)) {
            return -4;
        }
        if (this.store[sNextFreePos] != null) {
            if (!item.isStackable()) {
                return -5;
            }
            if (this.store[sNextFreePos].quantity + s > this.store[sNextFreePos].stackNum) {
                return -6;
            }
            Item item2 = this.store[sNextFreePos];
            item2.quantity = (short) (item2.quantity + s);
            return sNextFreePos;
        }
        if (!item.isStackable()) {
            item.quantity = (short) 1;
        } else {
            item.quantity = s;
        }
        item.slotPos = sNextFreePos;
        this.store[sNextFreePos] = item;
        return sNextFreePos;
    }

    public int[] getStartEndPos(int i) {
        int currMoveWarehouseStorageEnd;
        int storageEnd;
        int i2;
        int currMoveWarehouseStorageStart = 0;
        switch (i) {
            case 1:
                currMoveWarehouseStorageEnd = 29;
                break;
            case 2:
                storageEnd = this.bagEnd;
                i2 = 30;
                int i3 = storageEnd;
                currMoveWarehouseStorageStart = i2;
                currMoveWarehouseStorageEnd = i3;
                break;
            case 3:
                storageEnd = getStorageEnd();
                i2 = 90;
                int i4 = storageEnd;
                currMoveWarehouseStorageStart = i2;
                currMoveWarehouseStorageEnd = i4;
                break;
            case 4:
                storageEnd = getVipStorageEnd();
                i2 = 150;
                int i5 = storageEnd;
                currMoveWarehouseStorageStart = i2;
                currMoveWarehouseStorageEnd = i5;
                break;
            case 5:
                storageEnd = getHightVipStorageEnd();
                i2 = 276;
                int i6 = storageEnd;
                currMoveWarehouseStorageStart = i2;
                currMoveWarehouseStorageEnd = i6;
                break;
            case 6:
                currMoveWarehouseStorageStart = getCurrMoveWarehouseStorageStart();
                currMoveWarehouseStorageEnd = getCurrMoveWarehouseStorageEnd();
                break;
            case 7:
                storageEnd = getMoveWarehouseStorageEnd();
                i2 = 1000;
                int i7 = storageEnd;
                currMoveWarehouseStorageStart = i2;
                currMoveWarehouseStorageEnd = i7;
                break;
            default:
                currMoveWarehouseStorageEnd = 0;
                break;
        }
        return new int[]{currMoveWarehouseStorageStart, currMoveWarehouseStorageEnd};
    }

    public int nextFreePos(int i, Item item, int i2, boolean z) {
        Item item2;
        short s = -1;
        if (item == null) {
            return -1;
        }
        int[] startEndPos = getStartEndPos(i);
        int i3 = startEndPos[1];
        if (item.isStackable()) {
            for (short s2 = (short) startEndPos[0]; s2 <= i3; s2 = (short) (s2 + 1)) {
                if (isValidPos(s2) && (item2 = this.store[s2]) != null && !item2.isShopLocked() && this.store[s2].id == item.id && this.store[s2].quantity + i2 <= this.store[s2].stackNum) {
                    s = s2;
                    break;
                }
            }
        }
        return (!isValidPos(s) && z) ? nextFreePos(i) : s;
    }

    public int nextFreePos(int i) {
        int[] startEndPos = getStartEndPos(i);
        return findFreePos(startEndPos[0], startEndPos[1]);
    }

    public int findFreePos(int i, int i2) {
        while (i <= i2) {
            if (isValidPos(i) && this.store[i] == null) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public short countFreePos() {
        short s = 0;
        for (short s2 = 30; s2 <= this.bagEnd; s2 = (short) (s2 + 1)) {
            if (this.store[s2] == null) {
                s = (short) (s + 1);
            }
        }
        return s;
    }

    public short countUsedSlot(short[] sArr) {
        if (sArr == null) {
            return (short) 0;
        }
        byte b = 0;
        for (short s = 0; s < sArr.length; s = (short) (s + 1)) {
            short s2 = sArr[s];
            if (isValidPos(s2) && this.store[s2] != null) {
                b = (byte) (b + 1);
            }
        }
        return b;
    }

    public short countUsedSlot(short s, short s2) {
        byte b = 0;
        while (s <= s2) {
            if (isValidPos(s) && this.store[s] != null) {
                b = (byte) (b + 1);
            }
            s = (short) (s + 1);
        }
        return b;
    }

    public synchronized int equipItem(short s, byte[] bArr) {
        if (this.store == null) {
            return -1;
        }
        Item item = getItem(s);
        if (item == null) {
            return -2;
        }
        if (bArr != null && bArr.length > 0) {
            for (byte b : bArr) {
                if (!isValidByEquipTypeAndPos(b, item.type)) {
                    return -4;
                }
            }
            boolean z = isHaveEquipOneHandHand() > 0 && isOneHandWeaponType(item.type);
            if (!z && isValidWeaponPos(bArr[0]) && (isSameWeaponType(item.type) < 0 || isTwoHandWeaponType(item.type))) {
                if (item.type == 24) {
                    return -5;
                }
                return equipWeapon(item.slotPos);
            }
            for (byte b2 : bArr) {
                short s2 = b2;
                if (!isValidEquipPos(s2)) {
                    return -5;
                }
                Item item2 = this.store[b2];
                if (item2 == null) {
                    return swapItem(s2, item.slotPos);
                }
                if (item.type == 24) {
                    if (item2.type == 24) {
                        return swapItem(s2, item.slotPos);
                    }
                } else if (z && isOneHandWeaponType(item2.type)) {
                    return swapItem(s2, item.slotPos);
                }
            }
            if (item.type == 24) {
                return -6;
            }
            if (z) {
                return -7;
            }
            return swapItem(bArr[0], item.slotPos);
        }
        return -3;
    }

    public synchronized int equipItem(short s) {
        Item item = getItem(s);
        if (item == null) {
            return -23;
        }
        return equipItem(s, getEquipPosByType(item.type));
    }

    private final synchronized int equipWeapon(short s) {
        short sCountUsedSlot = countUsedSlot(new short[]{8, 10});
        if (sCountUsedSlot == 2) {
            if (countFreePos() < sCountUsedSlot - 1) {
                return -11;
            }
            short sNextFreePos = (short) nextFreePos(2);
            isValidBagPos(sNextFreePos);
            if (swapItem((short) 8, s) != 1) {
                return -12;
            }
            if (swapItem((short) 10, sNextFreePos) != 1) {
                swapItem(s, (short) 8);
                return -13;
            }
        } else if (sCountUsedSlot == 1) {
            if (this.store[10] != null && swapItem((short) 8, (short) 10) != 1) {
                return -14;
            }
            if (swapItem((short) 8, s) != 1) {
                return -15;
            }
        } else if (sCountUsedSlot == 0 && swapItem((short) 8, s) != 1) {
            return -16;
        }
        return 1;
    }

    private int isHaveEquipOneHandHand() {
        Item item = this.store[8];
        if (item != null && item.type == 24) {
            return 8;
        }
        Item item2 = this.store[10];
        return (item2 == null || item2.type != 24) ? -1 : 10;
    }

    public byte isSameWeaponType(byte b) {
        Item[] itemArr = this.store;
        if (itemArr == null) {
            return (byte) -2;
        }
        if (b == 24) {
            Item item = itemArr[8];
            byte b2 = item != null ? item.type : (byte) -1;
            Item item2 = this.store[10];
            byte b3 = item2 != null ? item2.type : (byte) -1;
            if (isOneHandWeaponType(b2) && (b3 == -1 || b3 == 24)) {
                return (byte) 3;
            }
            if (isOneHandWeaponType(b3)) {
                return (b2 == -1 || b2 == 24) ? (byte) 3 : (byte) -5;
            }
            return (byte) -5;
        }
        Item item3 = itemArr[8];
        if (item3 != null && b != item3.type) {
            return (byte) -3;
        }
        Item item4 = this.store[10];
        if (item4 != null && b != item4.type) {
            return (byte) -4;
        }
        Item[] itemArr2 = this.store;
        return (itemArr2[8] == null && itemArr2[10] == null) ? (byte) 2 : (byte) 1;
    }

    public synchronized int unequipItem(Item item) {
        if (item == null) {
            return -1;
        }
        short s = item.slotPos;
        if (!isValidEquipPos(s)) {
            return -2;
        }
        short sNextFreePos = (short) nextFreePos(2);
        if (sNextFreePos < 0) {
            return -3;
        }
        int iIsHaveEquipOneHandHand = isHaveEquipOneHandHand();
        boolean z = isOneHandWeaponType(item.type) && iIsHaveEquipOneHandHand > 0;
        if (z && countFreePos() < 2) {
            return -4;
        }
        swapItem(s, sNextFreePos);
        if (z) {
            sNextFreePos = (short) nextFreePos(2);
            if (isValidBagPos(sNextFreePos)) {
                swapItem((byte) iIsHaveEquipOneHandHand, sNextFreePos);
            }
        }
        return sNextFreePos;
    }

    public Item getItem(int i) {
        if (this.store != null && isValidPos((short) i)) {
            return this.store[i];
        }
        return null;
    }

    public Item getBagItemBySlotPos(short s) {
        if (isValidBagPos(s)) {
            return getItem(s);
        }
        return null;
    }

    public int setItem(Item item) {
        if (item == null) {
            Tool.error("PlayerBag.setItem() item is null!!!,playerID = " + this.playerID);
            return -1;
        }
        return setItem(item, item.slotPos);
    }

    public int setItem(Item item, short s) {
        if (this.store == null) {
            Tool.error("PlayerBag.setItem(int,int) 背包为空. PID ---> " + this.playerID);
            return -1;
        }
        if (item == null) {
            Tool.error("PlayerBag.setItem(int,int) 物品为空. PID ---> " + this.playerID);
            return -2;
        }
        if (!isValidPos(s)) {
            Tool.error("PlayerBag.setItem(int, int) 错误的背包位置. PID ---> " + this.playerID + ",slotPos = " + ((int) s));
            return -3;
        }
        item.slotPos = s;
        this.store[s] = item;
        return 1;
    }

    public synchronized int removeItem(short s) {
        if (!isValidPos(s)) {
            return -1;
        }
        if (getItem(s) == null) {
            return -2;
        }
        this.store[s] = null;
        return 1;
    }

    public synchronized int removeBagItemByPos(short s, int i) {
        Item item = getItem(s);
        if (item == null) {
            return -3;
        }
        if (i > item.quantity) {
            return -4;
        }
        if (i < 0) {
            return -5;
        }
        item.quantity = (short) (item.quantity - i);
        if (item.quantity <= 0) {
            this.store[s] = null;
        }
        return 1;
    }

    public synchronized int removeBagItemByNum(int i, int i2) {
        if (getItemNumByID(i) < i2) {
            return -1;
        }
        for (int i3 = this.bagEnd; i3 >= 30; i3--) {
            Item item = getItem(i3);
            if (item != null && item.id == i) {
                if (item.quantity > i2) {
                    item.quantity = (short) (item.quantity - i2);
                    return 1;
                }
                if (item.quantity == i2) {
                    this.store[i3] = null;
                    return 1;
                }
                i2 -= item.quantity;
                this.store[i3] = null;
            }
        }
        return i2 > 0 ? -1 : 1;
    }

    public Vector getCanUsePetItemList() {
        if (this.store == null) {
            return null;
        }
        Vector vector = new Vector();
        for (int i = 30; i <= this.bagEnd; i++) {
            Item item = this.store[i];
            if (item != null && !item.isNotOperate() && item.isPetCanUseItem()) {
                vector.addElement(item);
            }
        }
        return vector;
    }

    public Vector getCanUsePetItemList2() {
        if (this.store == null) {
            return null;
        }
        Vector vector = new Vector();
        for (int i = 30; i <= this.bagEnd; i++) {
            Item item = this.store[i];
            if (item != null && !item.isNotOperate() && item.isPetCanUseItem2()) {
                vector.addElement(item);
            }
        }
        return vector;
    }

    public Vector getPetItemReset1() {
        if (this.store == null) {
            return null;
        }
        Vector vector = new Vector();
        for (int i = 30; i <= this.bagEnd; i++) {
            Item item = this.store[i];
            if (item != null && !item.isNotOperate() && item.isPetReset1()) {
                vector.addElement(item);
            }
        }
        return vector;
    }

    public Vector getPetItemReset2() {
        if (this.store == null) {
            return null;
        }
        Vector vector = new Vector();
        for (int i = 30; i <= this.bagEnd; i++) {
            Item item = this.store[i];
            if (item != null && !item.isNotOperate() && item.isPetReset2()) {
                vector.addElement(item);
            }
        }
        return vector;
    }

    public Vector getPetAgeItem() {
        if (this.store == null) {
            return null;
        }
        Vector vector = new Vector();
        for (int i = 30; i <= this.bagEnd; i++) {
            Item item = this.store[i];
            if (item != null && !item.isNotOperate() && item.isPetAgeItem()) {
                vector.addElement(item);
            }
        }
        return vector;
    }

    public Vector getPetItemAddSkillList() {
        if (this.store == null) {
            return null;
        }
        Vector vector = new Vector();
        for (int i = 30; i <= this.bagEnd; i++) {
            Item item = this.store[i];
            if (item != null && !item.isNotOperate() && item.isPetAddSkill()) {
                vector.addElement(item);
            }
        }
        return vector;
    }

    public static int getMyBagPetItemAddSkillNum() {
        PlayerBag playerBag;
        Player player = GameWorld.myPlayer;
        if (player == null || (playerBag = player.bag) == null) {
            return 0;
        }
        return playerBag.getItemNumByID(Define.ITEM_ID_PET_ADD_SKILL);
    }

    public Vector getCanUseItemList(int i) {
        if (this.store == null) {
            return null;
        }
        Vector vector = new Vector();
        for (int i2 = 30; i2 <= this.bagEnd; i2++) {
            Item item = this.store[i2];
            if (item != null && !item.isNotOperate() && !item.isPetCanUseItem() && item.vipLevelReq <= this.player.getVipLevel() && 179 != item.power1 && 180 != item.power1 && 181 != item.power1 && 182 != item.power1 && 185 != item.power1 && !item.isColorBox() && !item.isUpgradeIntensifyScroll() && ((!item.isVipItem() || this.player.getVipLevel() <= 0 || !GameWorld.isVipOverDue(this.player)) && item.isCanUse(i))) {
                vector.addElement(item);
            }
        }
        return vector;
    }

    public Vector getAttachGemItemList(Item item) {
        if (this.store == null || item == null) {
            return null;
        }
        Vector vector = new Vector();
        for (int i = 30; i <= this.bagEnd; i++) {
            Item item2 = this.store[i];
            if (item2 != null && !item2.isNotOperate() && item2.type == 30 && (item.isAttackBroken() || item.attachDone <= 0 || item.attachPower == item2.power1)) {
                vector.addElement(item2);
            }
        }
        for (int i2 = 1000; i2 <= getMoveWarehouseStorageEnd(); i2++) {
            Item item3 = this.store[i2];
            if (item3 != null && !item3.isNotOperate() && item3.type == 30 && (item.isAttackBroken() || item.attachDone <= 0 || item.attachPower == item3.power1)) {
                vector.addElement(item3);
            }
        }
        return vector;
    }

    public Vector getCanChangeAttachGemItemList(Item item) {
        if (this.store == null || item == null) {
            return null;
        }
        Vector vector = new Vector();
        for (int i = 30; i <= this.bagEnd; i++) {
            Item item2 = this.store[i];
            if (item2 != null && !item2.isNotOperate() && item2.type == 30 && Item.isReplaceInlayGem(item2.power1) && item2.powerValue1 != 1) {
                vector.addElement(item2);
            }
        }
        return vector;
    }

    public static Item getCompareEquip(PlayerBag playerBag, byte b) {
        byte[] equipPosByType;
        Item item;
        if (playerBag == null || (equipPosByType = getEquipPosByType(b)) == null) {
            return null;
        }
        for (short s = 0; s < equipPosByType.length; s = (short) (s + 1)) {
            byte b2 = equipPosByType[s];
            if (isValidEquipPos(b2) && (item = playerBag.getItem(b2)) != null && (b != 24 || item.type == b)) {
                return item;
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Vector getTypeByEquipPos(byte b) {
        Vector vector = new Vector();
        switch (b) {
            case 0:
                vector.addElement(new Byte((byte) 8));
                return vector;
            case 1:
                vector.addElement(new Byte((byte) 32));
                return vector;
            case 2:
            case 16:
                vector.addElement(new Byte((byte) 9));
                return vector;
            case 3:
                vector.addElement(new Byte((byte) 12));
                return vector;
            case 4:
                vector.addElement(new Byte((byte) 5));
                return vector;
            case 5:
                vector.addElement(new Byte((byte) 1));
                return vector;
            case 6:
                vector.addElement(new Byte((byte) 7));
                return vector;
            case 7:
                vector.addElement(new Byte((byte) 0));
                return vector;
            case 8:
            case 10:
                vector.addElement(new Byte((byte) 13));
                vector.addElement(new Byte((byte) 14));
                vector.addElement(new Byte((byte) 15));
                vector.addElement(new Byte((byte) 16));
                vector.addElement(new Byte((byte) 17));
                vector.addElement(new Byte((byte) 18));
                vector.addElement(new Byte((byte) 19));
                vector.addElement(new Byte((byte) 20));
                vector.addElement(new Byte((byte) 21));
                vector.addElement(new Byte((byte) 22));
                vector.addElement(new Byte((byte) 23));
                vector.addElement(new Byte((byte) 24));
                vector.addElement(new Byte((byte) 34));
                vector.addElement(new Byte((byte) 35));
                vector.addElement(new Byte((byte) 36));
                vector.addElement(new Byte((byte) 37));
                vector.addElement(new Byte((byte) 38));
                vector.addElement(new Byte((byte) 39));
                return vector;
            case 9:
                vector.addElement(new Byte((byte) 6));
                return vector;
            case 11:
                vector.addElement(new Byte((byte) 4));
                return vector;
            case 12:
                vector.addElement(new Byte((byte) 2));
                return vector;
            case 13:
                vector.addElement(new Byte((byte) 3));
                return vector;
            case 14:
                vector.addElement(new Byte((byte) 10));
                return vector;
            case 15:
                vector.addElement(new Byte((byte) 11));
                return vector;
            case 17:
                return vector;
            default:
                return null;
        }
    }

    public static byte[] getEquipPosByType(byte b) {
        if (b != 32) {
            switch (b) {
                case 0:
                    return new byte[]{7};
                case 1:
                    return new byte[]{5};
                case 2:
                    return new byte[]{12};
                case 3:
                    return new byte[]{13};
                case 4:
                    return new byte[]{11};
                case 5:
                    return new byte[]{4};
                case 6:
                    return new byte[]{9};
                case 7:
                    return new byte[]{6};
                case 8:
                    return new byte[]{0};
                case 9:
                    return new byte[]{2, 16};
                case 10:
                    return new byte[]{14};
                case 11:
                    return new byte[]{15};
                case 12:
                    return new byte[]{3};
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                    break;
                default:
                    switch (b) {
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                            break;
                        default:
                            return null;
                    }
                    break;
            }
            return new byte[]{8, 10};
        }
        return new byte[]{1};
    }

    public synchronized int swapItem(short s, short s2) {
        if (!isValidPos(s)) {
            return -501;
        }
        if (!isValidPos(s2)) {
            return -502;
        }
        Item[] itemArr = this.store;
        Item item = itemArr[s];
        Item item2 = itemArr[s2];
        if (item != null) {
            item.slotPos = s2;
            if (!isValidEquipPos(s2) && item.durability > item.durMax) {
                item.durability = item.durMax;
            }
        }
        this.store[s2] = item;
        if (item2 != null) {
            item2.slotPos = s;
            if (!isValidEquipPos(s) && item2.durability > item2.durMax) {
                item2.durability = item2.durMax;
            }
        }
        this.store[s] = item2;
        return 1;
    }

    public synchronized int refreshBag() {
        int i;
        int i2 = this.bagEnd;
        while (true) {
            if (i2 < 30) {
                break;
            }
            Item item = getItem(i2);
            if (item != null && item.isStackable()) {
                short sNextFreePos = (short) nextFreePos(2, item, item.quantity, false);
                if (isValidBagPos(sNextFreePos) && getItem(sNextFreePos) != null && sNextFreePos != item.slotPos && this.store[sNextFreePos].quantity + item.quantity <= this.store[sNextFreePos].stackNum) {
                    Item item2 = this.store[sNextFreePos];
                    item2.quantity = (short) (item2.quantity + item.quantity);
                    this.store[i2] = null;
                }
            }
            i2--;
        }
        Vector vector = new Vector();
        for (int i3 = 30; i3 <= this.bagEnd; i3++) {
            Item item3 = getItem(i3);
            if (item3 != null) {
                int i4 = 0;
                while (true) {
                    if (i4 >= vector.size()) {
                        vector.addElement(item3);
                        break;
                    }
                    Item item4 = (Item) vector.elementAt(i4);
                    if (item4 == null) {
                        return -1;
                    }
                    if (canInsertByOrder(new byte[]{item3.type, item3.grade, item3.reqLv}, new byte[]{item4.type, item4.grade, item4.reqLv})) {
                        vector.insertElementAt(item3, i4);
                        break;
                    }
                    i4++;
                }
            }
        }
        for (i = 30; i <= this.bagEnd; i++) {
            int i5 = i - 30;
            Item item5 = !Tool.isArrayIndexOutOfBounds(i5, vector) ? (Item) vector.elementAt(i5) : null;
            if (item5 != null) {
                item5.slotPos = (short) i;
            }
            this.store[i] = item5;
        }
        return 1;
    }

    private boolean canInsertByOrder(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return false;
        }
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            byte b2 = bArr2[i];
            if (b != b2) {
                if (b < b2) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isValidPos(int i) {
        return i >= 0 && i < this.store.length;
    }

    public boolean isValidBagPos(short s) {
        return s >= 30 && s <= this.bagEnd;
    }

    public boolean isValidByEquipTypeAndPos(byte b, byte b2) {
        byte[] equipPosByType = getEquipPosByType(b2);
        if (equipPosByType != null && equipPosByType.length > 0) {
            for (byte b3 : equipPosByType) {
                if (b3 == b) {
                    return true;
                }
            }
        }
        return false;
    }

    public void checkEquipTimeItem() {
        Player player = this.player;
        boolean z = player != null && player.getVipLevel() > 0 && GameWorld.isVipOverDue(this.player);
        for (byte b = 0; b < 30; b = (byte) (b + 1)) {
            Item item = getItem(b);
            if (item != null) {
                item.checkTimeItem();
                item.setStatusBit(false, 64);
                if (item.isVipItem() && z) {
                    item.setStatusBit(true, 64);
                }
            }
        }
    }

    public void changeDurability(int i, byte b) {
        for (byte b2 = 0; b2 < 30; b2 = (byte) (b2 + 1)) {
            Item item = getItem(b2);
            if (item != null && b2 != 17 && item.durability != 0) {
                int i2 = item.durability;
                if (i < 0) {
                    if (b == 1) {
                        i2 += i;
                    } else if (b == 2) {
                        i2 = (i2 * (i + 100)) / 100;
                    }
                    if (i2 < 0) {
                        i2 = 0;
                    }
                }
                item.durability = (short) i2;
            }
        }
    }

    public void handlePlayerDurability(boolean z) {
        if (z) {
            changeDurability(-10, (byte) 2);
        } else {
            changeDurability(-1, (byte) 1);
        }
    }

    public int getItemNumByID(int i) {
        int i2 = 0;
        for (int i3 = 30; i3 <= this.bagEnd; i3++) {
            Item item = getItem(i3);
            if (item != null && item.id == i) {
                i2 += item.quantity;
            }
        }
        return i2;
    }

    public int getItemNumByID2(int i) {
        int i2 = 0;
        for (int i3 = 30; i3 <= this.bagEnd; i3++) {
            Item item = getItem(i3);
            if (item != null && item.id == i) {
                i2 += item.quantity;
            }
        }
        for (int i4 = 1000; i4 <= getMoveWarehouseStorageEnd(); i4++) {
            Item item2 = getItem(i4);
            if (item2 != null && item2.id == i) {
                i2 += item2.quantity;
            }
        }
        return i2;
    }

    public boolean isEquipItemByIdInEquip(int i) {
        for (int i2 = 0; i2 < 30; i2++) {
            Item item = getItem(i2);
            if (item != null && item.id == i) {
                return true;
            }
        }
        return false;
    }

    public synchronized boolean isBagFull(Item item) {
        return isBagFull(new Item[]{item}, new Item[0]);
    }

    public synchronized boolean isBagFull(Item[] itemArr, Item item) {
        return isBagFull(itemArr, new Item[]{item});
    }

    public synchronized boolean isBagFull(Item[] itemArr, Item[] itemArr2) {
        short s;
        short sCountFreePos = countFreePos();
        if (itemArr == null || itemArr.length <= 0) {
            s = 0;
        } else {
            s = 0;
            for (Item item : itemArr) {
                if (item != null && (!item.isStackable() || !isValidBagPos((short) nextFreePos(2, item, item.quantity, false)))) {
                    s = (short) (s + 1);
                }
            }
        }
        if (itemArr2 != null && itemArr2.length > 0) {
            for (Item item2 : itemArr2) {
                if (item2 != null && (!item2.isStackable() || !isValidBagPos((short) nextFreePos(2, item2, item2.quantity, false)))) {
                    s = (short) (s + 1);
                    break;
                }
            }
        }
        return sCountFreePos < s;
    }

    public boolean isDestroyEquip(boolean z) {
        return isDestroyEquip(z, null);
    }

    public boolean isDestroyEquip(boolean z, StringBuffer stringBuffer) {
        Item item;
        boolean z2 = false;
        for (int i = 0; i < 30; i++) {
            if (i != 1 && i != 17 && (item = getItem(i)) != null) {
                if (item.isDestroy()) {
                    if (stringBuffer != null) {
                        stringBuffer.append("\n" + item.getNameInfo() + "(" + ((int) item.durability) + "/" + item.getDurMax(this.player) + ")");
                    }
                } else if (!z && item.isWillDestroy()) {
                    if (stringBuffer != null) {
                        stringBuffer.append("\n" + item.getNameInfo() + "(" + ((int) item.durability) + "/" + item.getDurMax(this.player) + ")");
                    }
                }
                z2 = true;
            }
        }
        return z2;
    }

    public int getIdentifyScrollNum() {
        int i = 0;
        for (int i2 = 30; i2 <= this.bagEnd; i2++) {
            Item item = getItem(i2);
            if (item != null && item.isIdentifyScrollItem()) {
                i += item.quantity;
            }
        }
        for (int i3 = 1000; i3 <= getMoveWarehouseStorageEnd(); i3++) {
            Item item2 = getItem(i3);
            if (item2 != null && item2.isIdentifyScrollItem()) {
                i += item2.quantity;
            }
        }
        return i;
    }

    public int getHighIdentifyScrollNum() {
        int i = 0;
        for (int i2 = 30; i2 <= this.bagEnd; i2++) {
            Item item = getItem(i2);
            if (item != null && item.isHighIdentifyScrollItem()) {
                i += item.quantity;
            }
        }
        for (int i3 = 1000; i3 <= getMoveWarehouseStorageEnd(); i3++) {
            Item item2 = getItem(i3);
            if (item2 != null && item2.isHighIdentifyScrollItem()) {
                i += item2.quantity;
            }
        }
        return i;
    }

    public int getUpgradeIdentifyScrollNum() {
        int i = 0;
        for (int i2 = 30; i2 <= this.bagEnd; i2++) {
            Item item = getItem(i2);
            if (item != null && item.isUpgradeIdentifyScrollItem()) {
                i += item.quantity;
            }
        }
        for (int i3 = 1000; i3 <= getMoveWarehouseStorageEnd(); i3++) {
            Item item2 = getItem(i3);
            if (item2 != null && item2.isUpgradeIdentifyScrollItem()) {
                i += item2.quantity;
            }
        }
        return i;
    }

    public static Vector getQuickHPItemVector(Player player) {
        PlayerBag playerBag;
        int power1AndPower2;
        if (player == null || (playerBag = player.bag) == null) {
            return null;
        }
        Vector vector = new Vector();
        for (int i = 30; i <= playerBag.bagEnd; i++) {
            Item item = playerBag.getItem(i);
            if (item != null && (power1AndPower2 = item.getPower1AndPower2(50)) > 0 && (item.isCanUse(1) || item.isCanUse(3))) {
                if (vector.isEmpty()) {
                    vector.insertElementAt(item, 0);
                } else {
                    for (int i2 = 0; i2 < vector.size(); i2++) {
                        if (power1AndPower2 <= ((Item) vector.elementAt(i2)).getPower1AndPower2(50)) {
                            vector.insertElementAt(item, i2);
                            break;
                        }
                        if (i2 == vector.size() - 1) {
                            vector.addElement(item);
                        }
                    }
                }
            }
        }
        return vector;
    }

    public static Vector getIdentifyItemVector(Player player) {
        PlayerBag playerBag;
        if (player == null || (playerBag = player.bag) == null) {
            return null;
        }
        Vector vector = new Vector();
        for (int i = 30; i <= playerBag.bagEnd; i++) {
            Item item = playerBag.getItem(i);
            if (item != null && item.isIdentifyItem() && !item.isNotOperate()) {
                vector.addElement(item);
            }
        }
        return vector;
    }

    public static Vector getPagItemVector(Player player) {
        PlayerBag playerBag;
        if (player == null || (playerBag = player.bag) == null) {
            return null;
        }
        Vector vector = new Vector();
        for (int i = 30; i <= playerBag.bagEnd; i++) {
            Item item = playerBag.getItem(i);
            if (item != null) {
                vector.addElement(item);
            }
        }
        return vector;
    }

    public static boolean clearBagAllItemStatus(Player player, int i) {
        PlayerBag playerBag;
        if (player == null || (playerBag = player.bag) == null) {
            return false;
        }
        for (int i2 = 30; i2 <= playerBag.bagEnd; i2++) {
            Item item = playerBag.getItem(i2);
            if (item != null) {
                if (i == 0) {
                    item.setSelling(false);
                } else if (i == 1) {
                    item.setMailSelect(false);
                } else if (i == 2) {
                    item.setShopLocked(false);
                } else if (i == 3) {
                    item.setIntegral(false);
                }
            }
        }
        for (int i3 = 1000; i3 <= 1269; i3++) {
            Item item2 = playerBag.getItem(i3);
            if (item2 != null) {
                if (i == 0) {
                    item2.setSelling(false);
                } else if (i == 1) {
                    item2.setMailSelect(false);
                } else if (i == 2) {
                    item2.setShopLocked(false);
                } else if (i == 3) {
                    item2.setIntegral(false);
                }
            }
        }
        return true;
    }

    public Vector getAllEquip() {
        Vector vector = new Vector();
        for (int i = 0; i <= this.bagEnd; i++) {
            Item item = getItem(i);
            if (item != null && item.isCanEquip()) {
                vector.addElement(item);
            }
        }
        return vector;
    }

    public static int repairEquip(Player player, short s, boolean z) {
        PlayerBag playerBag;
        short s2;
        if (player == null || (playerBag = player.bag) == null) {
            return -1;
        }
        if (isValidEquipPos(s)) {
            s2 = s;
        } else {
            s2 = 29;
            s = 0;
        }
        int i = 0;
        while (s <= s2) {
            Item item = playerBag.getItem(s);
            if (item != null && item.isCanRepair(player)) {
                if (z) {
                    int repairCost = item.getRepairCost(player);
                    if (repairCost < 0) {
                        repairCost = 0;
                    }
                    i += repairCost;
                } else {
                    item.durability = (short) item.getDurMax(player);
                }
            }
            s = (short) (s + 1);
        }
        return i;
    }

    public static Vector getBagItemByID(Player player, int i) {
        PlayerBag playerBag;
        if (player == null || (playerBag = player.bag) == null) {
            return null;
        }
        Vector vector = new Vector();
        for (int i2 = 30; i2 <= playerBag.bagEnd; i2++) {
            Item item = playerBag.getItem(i2);
            if (item != null && item.id == i) {
                vector.addElement(item);
            }
        }
        return vector;
    }
}
