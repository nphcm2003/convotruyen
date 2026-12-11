package com.hz.core;

import com.hz.actor.ListPlayer;
import com.hz.actor.Model;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.gui.GWidget;
import com.hz.gui.GWindow;
import com.hz.main.GameForm;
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
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class ShopItem extends Item {
    public static boolean isEnterAutoSell = false;
    public int arenaPoint;
    public int combinItemID;
    public byte combintype;
    public byte discount;
    public int dismoney1;
    public int dismoney2;
    public int dismoney3;
    public int enchantNeed;
    public byte enchantType;
    public Vector extraList;
    public long goodId;
    public short goodPurchaseCount;
    public int honor;
    public byte hotTypeOrNewItem;
    public int integral;
    public int money1;
    public int money2;
    public int money3;
    public int skyarenaPoint;
    public long uid;
    public short maxBuy = -1;
    public short allCount = -1;
    public boolean isNeedItem = false;
    public Hashtable needs = new Hashtable();
    boolean isSystemShopItem = false;

    public void setMoney(byte b, int i) {
        switch (b) {
            case 11:
                this.money1 = i;
                break;
            case 12:
                this.money2 = i;
                break;
            case 13:
                this.money3 = i;
                break;
        }
    }

    public boolean isCombin_AtoA() {
        return this.combinItemID == this.id;
    }

    @Override // com.hz.core.Item
    public int getPrice() {
        Hashtable hashtable;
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
        int i4 = this.integral;
        if (i4 > 0) {
            return i4;
        }
        int i5 = this.arenaPoint;
        if (i5 > 0) {
            return i5;
        }
        int i6 = this.skyarenaPoint;
        if (i6 > 0) {
            return i6;
        }
        if (!this.isNeedItem || this.needs.size() <= 0 || (hashtable = this.needs) == null || hashtable.size() <= 0) {
            return 0;
        }
        Enumeration enumerationKeys = this.needs.keys();
        if (!enumerationKeys.hasMoreElements()) {
            return 0;
        }
        ItemData itemData = (ItemData) this.needs.get((Integer) enumerationKeys.nextElement());
        Item item = itemData.item;
        return itemData.num;
    }

    public int getDiscountPrice() {
        int i = this.dismoney1;
        if (i > 0) {
            return i;
        }
        int i2 = this.dismoney2;
        if (i2 > 0) {
            return i2;
        }
        int i3 = this.dismoney3;
        if (i3 > 0) {
            return i3;
        }
        return 0;
    }

    @Override // com.hz.core.Item
    public int getMoneyIconIndex() {
        if (this.money1 > 0) {
            return 0;
        }
        if (this.money2 > 0) {
            return 1;
        }
        if (this.money3 > 0) {
            return 2;
        }
        if (this.integral > 0) {
            return 3;
        }
        if (this.arenaPoint > 0) {
            return 4;
        }
        if (this.skyarenaPoint > 0) {
            return 5;
        }
        return (!this.isNeedItem || this.needs.size() <= 0) ? 2 : 7;
    }

    public int getMoneyType() {
        if (this.money1 > 0) {
            return 11;
        }
        if (this.money2 > 0) {
            return 12;
        }
        if (this.money3 > 0) {
            return 13;
        }
        return this.integral > 0 ? 68 : 2;
    }

    public String getMoneyStringByQuantity(int i) {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.money1 > 0) {
            stringBuffer.append(PowerString.makeColorString(GameText.STR_MONEY1 + (this.money1 * i), 16776960));
        }
        if (this.money2 > 0) {
            stringBuffer.append(PowerString.makeColorString(GameText.STR_MONEY2 + (this.money2 * i), Utilities.COLOR_MONEY2));
        }
        if (this.money3 > 0) {
            stringBuffer.append(PowerString.makeColorString(GameText.STR_MONEY3 + (this.money3 * i), Utilities.COLOR_MONEY3));
        }
        return stringBuffer.toString();
    }

    public String getMoneyString() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.money1 > 0) {
            stringBuffer.append(PowerString.makeColorString(GameText.STR_MONEY1 + this.money1, 16776960));
        }
        if (this.money2 > 0) {
            stringBuffer.append(PowerString.makeColorString(GameText.STR_MONEY2 + this.money2, Utilities.COLOR_MONEY2));
        }
        if (this.money3 > 0) {
            stringBuffer.append(PowerString.makeColorString(GameText.STR_MONEY3 + this.money3, Utilities.COLOR_MONEY3));
        }
        return stringBuffer.toString();
    }

    public static ShopItem fromBytesCountryStoreItem(Message message) {
        try {
            ShopItem shopItem = new ShopItem();
            shopItem.uid = message.getLong();
            shopItem.honor = message.getInt();
            Item.fromBytesAtts1(shopItem, message);
            Item.fromBytesAtts2(shopItem, message);
            shopItem.slotPos = (short) -1;
            return shopItem;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.hz.core.Item
    protected String getTimeStr() {
        if (this.isSystemShopItem) {
            return Utilities.getTimeStrByMin(this.ownTime, true);
        }
        return super.getTimeStr();
    }

    @Override // com.hz.core.Item
    protected String getPowerDesc(int i, short s) {
        return Define.getPowerDesc(i, s);
    }

    public static ShopItem fromBytesShopItem(Message message, short s) {
        ShopItem shopItem = new ShopItem();
        shopItem.isSystemShopItem = true;
        try {
            Item.fromBytesAtts2(shopItem, message);
            shopItem.dismoney1 = message.getInt();
            shopItem.dismoney2 = message.getInt();
            shopItem.dismoney3 = message.getInt();
            shopItem.discount = message.getByte();
            shopItem.money1 = message.getInt();
            shopItem.money2 = message.getInt();
            shopItem.money3 = message.getInt();
            shopItem.status = message.getShort();
            shopItem.maxBuy = message.getShort();
            shopItem.allCount = message.getShort();
            shopItem.hotTypeOrNewItem = message.getByte();
            if (Define.isExchangeShop(s)) {
                boolean z = message.getBoolean();
                shopItem.isNeedItem = z;
                if (z) {
                    byte b = message.getByte();
                    for (int i = 0; i < b; i++) {
                        Item item = new Item();
                        Item.fromBytesAtts2(item, message);
                        short s2 = message.getShort();
                        ItemData itemData = new ItemData();
                        itemData.item = item;
                        itemData.num = s2;
                        shopItem.needs.put(new Integer(item.id), itemData);
                    }
                }
            }
            shopItem.durability = shopItem.durMax;
        } catch (Exception e) {
            e.printStackTrace();
            Tool.debug("ShopItem.fromBytesShopItem() ERROR!!!");
        }
        return shopItem;
    }

    public static ShopItem fromBytesPlayerShopItem(Message message) {
        ShopItem shopItem = new ShopItem();
        try {
            Item.fromBytesAtts1(shopItem, message);
            Item.fromBytesAtts2(shopItem, message);
            shopItem.quantity = message.getByte();
            shopItem.money1 = message.getInt();
            shopItem.money3 = message.getInt();
        } catch (Exception unused) {
        }
        return shopItem;
    }

    public static ShopItem fromBytesGoodsItem(Message message) {
        ShopItem shopItem = new ShopItem();
        try {
            Item.fromBytesAtts1(shopItem, message);
            Item.fromBytesAtts2(shopItem, message);
            shopItem.goodId = message.getLong();
            shopItem.quantity = message.getByte();
            shopItem.money1 = message.getInt();
            shopItem.money3 = message.getInt();
            shopItem.expireTime = message.getLong();
        } catch (Exception unused) {
        }
        return shopItem;
    }

    public static ShopItem fromBytesGoodsPurchaseItem(Message message, boolean z) {
        ShopItem shopItem = new ShopItem();
        try {
            Item.fromBytesAtts2(shopItem, message);
            shopItem.goodId = message.getLong();
            shopItem.quantity = message.getShort();
            if (z) {
                shopItem.goodPurchaseCount = message.getShort();
                shopItem.quantity = (short) (shopItem.quantity + shopItem.goodPurchaseCount);
            }
            shopItem.money1 = message.getInt();
            shopItem.money3 = message.getInt();
            shopItem.expireTime = message.getShort();
        } catch (Exception unused) {
        }
        return shopItem;
    }

    @Override // com.hz.core.Item
    public String getDesc(Player player, int i) {
        return getDesc(player, i, false);
    }

    @Override // com.hz.core.Item
    public String getDesc(Player player, int i, boolean z) {
        String string;
        if (this.money1 > 0) {
            StringBuilder sb = new StringBuilder("");
            sb.append(PowerString.makeColorString(" " + Model.getMoneyText(11) + this.money1, 16776960));
            string = sb.toString();
        } else {
            string = "";
        }
        if (this.money2 > 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(PowerString.makeColorString(" " + Model.getMoneyText(12) + this.money2, Utilities.COLOR_MONEY2));
            string = sb2.toString();
        }
        if (this.money3 > 0) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string);
            sb3.append(PowerString.makeColorString(" " + Model.getMoneyText(13) + this.money3, Utilities.COLOR_MONEY3));
            string = sb3.toString();
        }
        if (!Tool.isNullText(string)) {
            string = Utilities.manageString(GameText.STR_SHOP_ITEM_PRICE, string + "\n");
        }
        if (this.maxBuy >= 0) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(string);
            sb4.append(Utilities.manageString(GameText.STR_ITEM_MAXBUY_INFO, PowerString.makeColorString(((int) this.maxBuy) + "", this.maxBuy == 0 ? 16711680 : 65280)));
            sb4.append("  ");
            string = sb4.toString();
        }
        if (this.allCount >= 0) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(string);
            sb5.append(Utilities.manageString(GameText.STR_ITEM_ALLCOUNT_INFO, PowerString.makeColorString(((int) this.allCount) + "", this.allCount != 0 ? 65280 : 16711680)));
            sb5.append("\n");
            string = sb5.toString();
        }
        Hashtable hashtable = this.needs;
        if (hashtable != null && hashtable.size() > 0) {
            Enumeration enumerationKeys = this.needs.keys();
            while (enumerationKeys.hasMoreElements()) {
                ItemData itemData = (ItemData) this.needs.get((Integer) enumerationKeys.nextElement());
                Item item = itemData.item;
                String str = ((int) itemData.num) + "";
                if (!Tool.isNullText(item.name) && !Tool.isNullText(str)) {
                    String strMakeColorString = PowerString.makeColorString(" " + item.name + "x" + str, Define.getGradeColor(item.grade));
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(string);
                    sb6.append(Utilities.manageString(GameText.STR_SHOP_ITEM_PRICE, strMakeColorString + "\n"));
                    string = sb6.toString();
                }
            }
        }
        return string + super.getDesc(player, i, z);
    }

    public String getItemDesc(Player player, int i) {
        return super.getDesc(player, i, false);
    }

    public String getCombinDesc(Player player, boolean z) {
        return getCombinDesc(player, z, false);
    }

    public String getCombinDesc(Player player, boolean z, boolean z2) {
        return getCombinDesc(player, z, false, 1);
    }

    public String getCombinDesc(Player player, boolean z, boolean z2, int i) {
        String str;
        String string;
        if (player == null || player.bag == null) {
            return "";
        }
        String moneyStringByQuantity = getMoneyStringByQuantity(i);
        String str2 = Tool.isNullText(moneyStringByQuantity) ? "Vật liệu yêu cầu: \n" : "Vật liệu yêu cầu: \n" + moneyStringByQuantity + "\n";
        Vector vector = this.extraList;
        if (vector != null && !vector.isEmpty()) {
            for (int i2 = 0; i2 < this.extraList.size(); i2++) {
                Item item = (Item) this.extraList.elementAt(i2);
                if (item != null) {
                    int itemNumByID = player.bag.getItemNumByID(item.id);
                    StringBuilder sb = new StringBuilder();
                    sb.append(str2);
                    sb.append(PowerString.makeColorString(item.name + " x " + (item.quantity * i), Define.getGradeColor(item.grade)));
                    String string2 = sb.toString();
                    if (item.quantity > itemNumByID) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(string2);
                        StringBuilder sb3 = new StringBuilder(" ");
                        sb3.append(Utilities.manageString("(Hiện có %U)", itemNumByID + ""));
                        sb2.append(PowerString.makeColorString(sb3.toString(), 16711680));
                        string = sb2.toString();
                    } else {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(string2);
                        sb4.append(" ");
                        sb4.append(Utilities.manageString("(Hiện có %U)", itemNumByID + ""));
                        string = sb4.toString();
                    }
                    str2 = string + "\n";
                }
            }
        }
        if (!z) {
            return str2;
        }
        if (!z2) {
            str = GameText.STR_SHOP_ITEM_COMBIN_ALL;
        } else {
            str = GameText2.STR_EQ_UPGRADE_ITEM_COMBIN_ALL;
        }
        String str3 = (str2 + "\n" + str) + "\n" + getNameInfo();
        if (!z2) {
            return str3;
        }
        return str3 + "\nLần đầu tiến bậc sẽ nhận thuộc tính tiến bậc, sau đó có 50% tỷ lệ nhận thuộc tính tiến bậc mới";
    }

    public static void reduceMoney(Player player, int i, int i2, int i3) {
        if (player == null) {
            return;
        }
        player.addValue(11, i);
        player.addValue(12, i2);
        player.addValue(13, i3);
    }

    public static final boolean doItemShopBuyMsg(Player player, ShopItem shopItem, int i, UIHandler uIHandler) {
        PlayerBag playerBag;
        Message receiveMsg;
        byte b;
        String str;
        Item item;
        if (!SafeLock.doSafeLockVerify() || player == null || shopItem == null || !(shopItem instanceof ShopItem)) {
            return false;
        }
        short s = GameWorld.shopID;
        int i2 = shopItem.money1 * i;
        int i3 = shopItem.money2 * i;
        int i4 = shopItem.money3 * i;
        if ((i > 1 && i2 > 0) || i2 >= 40 || i3 >= 100) {
            StringBuffer stringBuffer = new StringBuffer();
            if (i2 > 0) {
                stringBuffer.append(GameText.STR_MONEY1 + i2);
            }
            if (i3 > 0) {
                stringBuffer.append(" Lá" + i3);
            }
            if (i4 > 0) {
                stringBuffer.append(" Bạc" + i4);
            }
            if (UIHandler.waitForTwiceSureUI(GameText.getText(15), Utilities.manageString(GameText.STR_SHOP_ITEM_USE_MONEY_BUY_ASK, new String[]{shopItem.name + " " + i, stringBuffer.toString()}), 3) == 20) {
                return false;
            }
        }
        if (!Model.checkEnoughMoney(i2, i3, i4) || (playerBag = player.bag) == null || !MsgHandler.waitForRequest(MsgHandler.createItemShopBuy(s, shopItem, i)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        byte b2 = receiveMsg.getByte();
        if (b2 < 0) {
            String string = receiveMsg.getString();
            if (b2 == -14) {
                if (!GameWorld.isQQVip) {
                    str = "VIP";
                } else {
                    str = GameText.STR_QQ_DIAMOND;
                }
                String strManageString = Utilities.manageString(GameText.STR_VIP_SHOP_NOT_VIP, new String[]{str, str, str});
                if (player.bag == null || (item = player.bag.getItem(17)) == null) {
                    return false;
                }
                long jCurrentTimeMillis = item.expireTime - System.currentTimeMillis();
                if (player.getVipLevel() > 0 && jCurrentTimeMillis <= 0) {
                    strManageString = Utilities.manageString(GameText.STR_VIP_SHOP_RENEWAL, new String[]{str, str, str});
                }
                if (jCurrentTimeMillis > 0 || UIHandler.waitForTwiceSureUI(GameText.getText(15), strManageString, 3) == 20) {
                    return false;
                }
                UIHandler.closeAllUI();
                ListPlayer.doOpenVIP(item, null);
            } else if (b2 == -19) {
                ListPlayer.doSuperQQNotice();
            } else {
                UIHandler.errorMessage(string);
            }
            return false;
        }
        if (b2 == 1) {
            if (uIHandler != null) {
                if (uIHandler.getUIObject() != null) {
                    uIHandler.getUIObject().tempObjList = getShopItemList(GameWorld.shopID);
                }
                uIHandler.notifyLayerAction(108);
            }
            UIHandler.alertMessage(GameText.STR_COUNTRY_PRICE_ADUST);
            return false;
        }
        if (b2 == 2) {
            if (Define.isHairItem(shopItem.id)) {
                player.updateHair(shopItem);
                player.refreshWorldSprite();
            } else if (Define.isFaceItem(shopItem.id)) {
                player.updateFace(shopItem);
                player.refreshWorldSprite();
            }
            StringBuffer stringBuffer2 = new StringBuffer();
            Model.setPlayerMoney(receiveMsg.getInt(), receiveMsg.getInt(), receiveMsg.getInt(), stringBuffer2);
            shopItem.maxBuy = receiveMsg.getShort();
            shopItem.allCount = receiveMsg.getShort();
            UIHandler.alertMessage(GameText.STR_SHOPITEM_BUY_SUCCESS + shopItem.getNameInfo() + "\n" + stringBuffer2.toString());
            return true;
        }
        if (b2 != 0) {
            return false;
        }
        int i5 = receiveMsg.getInt();
        receiveMsg.getShort();
        byte b3 = receiveMsg.getByte();
        int i6 = receiveMsg.getInt();
        int i7 = receiveMsg.getInt();
        int i8 = receiveMsg.getInt();
        shopItem.maxBuy = receiveMsg.getShort();
        shopItem.allCount = receiveMsg.getShort();
        if (i5 == shopItem.id && b3 == i) {
            if (Define.isExchangeShop(s) && (b = receiveMsg.getByte()) > 0) {
                for (int i9 = 0; i9 < b; i9++) {
                    short s2 = receiveMsg.getShort();
                    int i10 = receiveMsg.getInt();
                    String str2 = playerBag.getBagItemBySlotPos(s2).name;
                    playerBag.removeBagItemByPos(s2, i10);
                }
            }
            Item itemClone = shopItem.m427clone();
            itemClone.status = shopItem.status;
            itemClone.setExpireTime(itemClone.ownTime);
            playerBag.addItem(itemClone, (short) i);
            StringBuffer stringBuffer3 = new StringBuffer();
            Model.setPlayerMoney(i6, i7, i8, stringBuffer3);
            UIHandler.alertMessage(GameText.STR_SHOPITEM_BUY_SUCCESS + shopItem.getNameInfo() + GameText.getText(64) + i + "\n" + stringBuffer3.toString());
            return true;
        }
        return false;
    }

    public static final boolean doItemshopSellMsg(Player player, Item item, int i) {
        PlayerBag playerBag;
        if (!SafeLock.doSafeLockVerify() || item == null || (playerBag = player.bag) == null || UIHandler.waitForTwiceSureUI(GameText.getText(15), Utilities.manageString(GameText.STR_SHOP_ITEM_SELL_ASK, item.getNameInfo()), 3) == 20 || !MsgHandler.waitForRequest(MsgHandler.createItemShopSell(GameWorld.shopID, item.id, item.slotPos, (byte) i))) {
            return false;
        }
        playerBag.removeBagItemByPos(item.slotPos, i);
        UIHandler.alertMessage(GameText.STR_SHOPITEM_SELL_SUCCESS + item.getNameInfo() + GameText.getText(64) + i);
        return true;
    }

    public static final Vector getShopItemList(short s) {
        Message receiveMsg;
        int i;
        if (!MsgHandler.waitForRequest(MsgHandler.createItemShopListMsg(s)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null || (i = receiveMsg.getByte() & 255) <= 0) {
            return null;
        }
        Vector vector = new Vector();
        for (int i2 = 0; i2 < i; i2++) {
            vector.addElement(fromBytesShopItem(receiveMsg, s));
        }
        return vector;
    }

    public static final void openItemShop(short s) {
        Vector shopItemList = getShopItemList(s);
        if (shopItemList == null) {
            return;
        }
        GameWorld.shopID = s;
        GameWorld.doGetItemSuit(shopItemList);
        UIHandler.createShopItemUI(shopItemList, null, 0);
        isEnterAutoSell = true;
    }

    public static boolean doPlayerShopStartMsg(String str, Player player, boolean z) {
        PlayerBag playerBag;
        Message messageCreatePlayerShopStartMsg;
        Item item;
        Vector vector = GameWorld.shopList;
        if (vector == null || vector.size() <= 0 || player == null || (playerBag = player.bag) == null) {
            return false;
        }
        if (z) {
            messageCreatePlayerShopStartMsg = MsgHandler.createPlayerEnchantShopStartMsg(str, vector);
        } else {
            messageCreatePlayerShopStartMsg = MsgHandler.createPlayerShopStartMsg(str, vector);
        }
        if (messageCreatePlayerShopStartMsg == null || !MsgHandler.waitForRequest(messageCreatePlayerShopStartMsg)) {
            return false;
        }
        player.setShopMode(true);
        player.shopName = str;
        for (int i = 0; i < vector.size(); i++) {
            Item item2 = (Item) vector.elementAt(i);
            if (item2 != null && (item = playerBag.getItem(item2.slotPos)) != null) {
                item.setShopLocked(true);
            }
        }
        if (z) {
            player.setShoptype((byte) 1);
            UIHandler.alertMessage(GameText2.STR_ENCHANT_START_SUCCESS);
        } else {
            player.setShoptype((byte) 0);
            UIHandler.alertMessage(GameText.getText(83), GameText.STR_SHOP_ITEM_SHOP_INFO);
        }
        UIHandler.updateWorldIconPoint();
        return true;
    }

    public static boolean doPlayerShopListMsg(Model model) {
        Message messageCreatePlayerEnchantShopItemListMsg;
        Message receiveMsg;
        if (model == null) {
            return false;
        }
        if (model.getShoptype() == 0) {
            messageCreatePlayerEnchantShopItemListMsg = MsgHandler.createPlayerShopItemListMsg(model.getId());
        } else {
            messageCreatePlayerEnchantShopItemListMsg = 1 == model.getShoptype() ? MsgHandler.createPlayerEnchantShopItemListMsg(model.getId()) : null;
        }
        if (messageCreatePlayerEnchantShopItemListMsg == null || !MsgHandler.waitForRequest(messageCreatePlayerEnchantShopItemListMsg) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return false;
        }
        receiveMsg.getString();
        byte b = receiveMsg.getByte();
        if (b <= 0) {
            return false;
        }
        Vector vector = new Vector();
        for (int i = 0; i < b; i++) {
            ShopItem shopItemFromBytesPlayerShopItem = fromBytesPlayerShopItem(receiveMsg);
            shopItemFromBytesPlayerShopItem.setShopLocked(false);
            vector.addElement(shopItemFromBytesPlayerShopItem);
        }
        if (vector.size() <= 0) {
            UIHandler.alertMessage(GameText.STR_SHOP_ITEM_SHOP_NULL);
            return false;
        }
        GameWorld.doGetItemSuit(vector);
        if (model.getShoptype() == 0) {
            UIHandler.createShopItemUI(vector, model, 1);
        } else {
            if (1 != model.getShoptype()) {
                return false;
            }
            UIHandler.createShopItemUI(vector, model, 3);
        }
        return true;
    }

    public static boolean doPlayerShopBuyMsg(Model model, Item item, int i) {
        Player player;
        PlayerBag playerBag;
        if (model == null || item == null || (player = GameWorld.myPlayer) == null || (playerBag = player.bag) == null) {
            return false;
        }
        Item itemM427clone = item.m427clone();
        item.setVarItemDataTo(itemM427clone);
        itemM427clone.setShopLocked(false);
        itemM427clone.quantity = (short) i;
        if (!MsgHandler.waitForRequest(MsgHandler.createPlayerShopBuyMsg(model.getId(), itemM427clone))) {
            return false;
        }
        playerBag.addItem(itemM427clone);
        return true;
    }

    public static Object[] getGoodsFindDataByUI(UIHandler uIHandler, boolean z) {
        GWidget gWidget;
        if (uIHandler == null) {
            return null;
        }
        Object b = new Byte((byte) 0);
        if (z) {
            GWidget gWidgetByEventType = uIHandler.getGWidgetByEventType(UIHandler.EVENT_GOOD_SEARCH_TYPE);
            if (gWidgetByEventType != null) {
                b = gWidgetByEventType.getObj();
            }
        } else if (uIHandler.getActionGWidget().getEventType() != 6803) {
            GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_GOODS_BUY_LIST_WINDOW);
            if (gWindowByEventType == null || (gWidget = gWindowByEventType.focusWidget) == null || gWidget.getObj() == null) {
                return null;
            }
            b = gWidget.getObj();
        }
        if (z) {
            GWidget gWidgetByEventType2 = uIHandler.getGWidgetByEventType(UIHandler.EVENT_GOODS_NEW_BUY_TYPE);
            if (gWidgetByEventType2 == null || gWidgetByEventType2.getObj() == null) {
                return null;
            }
            b = gWidgetByEventType2.getObj();
        }
        GWidget gWidgetByEventType3 = uIHandler.getGWidgetByEventType(UIHandler.EVENT_GOODS_BUY_GRADE);
        if (gWidgetByEventType3 != null && gWidgetByEventType3.getObj() != null) {
            Object obj = gWidgetByEventType3.getObj();
            GWidget gWidgetByEventType4 = uIHandler.getGWidgetByEventType(UIHandler.EVENT_GOODS_BUY_LEVEL);
            if (gWidgetByEventType4 != null && gWidgetByEventType4.getObj() != null) {
                Object obj2 = gWidgetByEventType4.getObj();
                GWidget gWidgetByEventType5 = uIHandler.getGWidgetByEventType(UIHandler.EVENT_GOODS_BUY_FIND_NAME);
                if (gWidgetByEventType5 == null) {
                    return null;
                }
                return new Object[]{b, obj, obj2, new Byte((byte) 1), new Byte((byte) 1), gWidgetByEventType5.getObj()};
            }
        }
        return null;
    }

    public static Object[] doGoodsSellFindMsg(Object[] objArr, int i, int i2) {
        Message receiveMsg;
        if (objArr == null || objArr.length != 6 || !MsgHandler.waitForRequest(MsgHandler.createGoodsSellFind(Define.getGoodsType(((Byte) objArr[0]).byteValue()), ((Byte) objArr[1]).byteValue(), ((Byte) objArr[2]).byteValue(), ((Byte) objArr[3]).byteValue(), ((Byte) objArr[4]).byteValue(), (String) objArr[5], (short) i, i2)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        int i3 = receiveMsg.getInt();
        Vector vector = new Vector();
        short s = receiveMsg.getShort();
        for (int i4 = 0; i4 < s; i4++) {
            vector.addElement(fromBytesGoodsItem(receiveMsg));
        }
        GameWorld.doGetItemSuit(vector);
        return new Object[]{vector, new Integer(i3)};
    }

    public static Vector doGoodsSellListMsg() {
        Message receiveMsg;
        if (!MsgHandler.waitForRequest(MsgHandler.createGoodsSellList()) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        Vector vector = new Vector();
        byte b = receiveMsg.getByte();
        for (int i = 0; i < b; i++) {
            vector.addElement(fromBytesGoodsItem(receiveMsg));
        }
        GameWorld.doGetItemSuit(vector);
        return vector;
    }

    public static boolean doGoodsSellSubmitMsg(Player player, Item item, byte b, int i, int i2) {
        PlayerBag playerBag;
        if (player == null || (playerBag = player.bag) == null || item == null || !MsgHandler.waitForRequest(MsgHandler.createGoodsSellSubmit(item, b, i, i2))) {
            return false;
        }
        playerBag.removeBagItemByPos(item.slotPos, b);
        UIHandler.alertMessage(GameText.STR_GOODS_SELL_SUCCESS);
        return true;
    }

    public static boolean doGoodsSellRetrieveMsg(ShopItem shopItem) {
        if (!SafeLock.doSafeLockVerify() || shopItem == null) {
            return false;
        }
        long j = shopItem.goodId;
        if (j <= 0 || !MsgHandler.waitForRequest(MsgHandler.createGoodsSellRetrieve(j))) {
            return false;
        }
        if (GameWorld.shopList != null) {
            GameWorld.shopList.removeElement(shopItem);
        }
        UIHandler.alertMessage(GameText.STR_GOODS_CANCEL_SELL_SUCCESS);
        return true;
    }

    public static boolean doGoodsSellBuyMsg(ShopItem shopItem) {
        if (!SafeLock.doSafeLockVerify() || shopItem == null) {
            return false;
        }
        long j = shopItem.goodId;
        if (j <= 0) {
            return false;
        }
        int i = shopItem.money1;
        int i2 = shopItem.money2;
        int i3 = shopItem.money3;
        if (!Model.checkEnoughMoney(i, i2, i3)) {
            return false;
        }
        StringBuffer stringBuffer = new StringBuffer();
        return !(checkTwiceMoney(i, i2, i3, stringBuffer) && UIHandler.waitForTwiceSureUI(GameText.STR_SHOP_ITEM_GOODS_SELL_BUY, stringBuffer.toString(), 3) == 20) && MsgHandler.waitForRequest(MsgHandler.createGoodsSellBuy(j));
    }

    public static boolean checkTwiceMoney(int i, int i2, int i3, StringBuffer stringBuffer) {
        String string = "";
        if (i > 0) {
            StringBuilder sb = new StringBuilder("");
            sb.append(PowerString.makeColorString(GameText.STR_MONEY1 + i, 16776960));
            sb.append("\n");
            string = sb.toString();
        }
        if (i2 > 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(PowerString.makeColorString(GameText.STR_MONEY2 + i2, Utilities.COLOR_MONEY2));
            sb2.append("\n");
            string = sb2.toString();
        }
        if (i3 > 0) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string);
            sb3.append(PowerString.makeColorString(GameText.STR_MONEY3 + i3, Utilities.COLOR_MONEY3));
            sb3.append("\n");
            string = sb3.toString();
        }
        if (Tool.isNullText(string)) {
            return false;
        }
        stringBuffer.append(Utilities.manageString(GameText.STR_SHOP_ITEM_GOODS_SELL_BUY_ASK, string));
        return true;
    }

    public static Object[] doGoodsPurchaseListMsg(int i, Item item, int i2, int i3) {
        Message receiveMsg;
        if (!MsgHandler.waitForRequest(MsgHandler.createGoodsPurchaseList((byte) i, item != null ? item.id : 0, (byte) 1, (byte) 1, (short) i2, i3)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        Vector vector = new Vector();
        int i4 = receiveMsg.getInt();
        short s = receiveMsg.getShort();
        for (int i5 = 0; i5 < s; i5++) {
            vector.addElement(fromBytesGoodsPurchaseItem(receiveMsg, false));
        }
        GameWorld.doGetItemSuit(vector);
        return new Object[]{vector, new Integer(i4)};
    }

    public static void getGoodsProvideInfo(UIHandler uIHandler, Item item) {
        if (SafeLock.doSafeLockVerify()) {
            int i = item.quantity;
            if (i > 1) {
                Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createGoodsProvideForm(i, 19, 2));
                if (messageWaitForGameForm == null) {
                    return;
                } else {
                    i = messageWaitForGameForm.getInt();
                }
            }
            getGoodsProvideInfo(uIHandler, item, i, new int[3]);
        }
    }

    public static void getGoodsProvideInfo(UIHandler uIHandler, Item item, int i, int[] iArr) {
        if (item == null || iArr == null) {
            return;
        }
        if (uIHandler.getType() == 68 || uIHandler.getType() == 207 || uIHandler.getType() == 96) {
            int iDoGoodsAutoProvideMsg = doGoodsAutoProvideMsg(item, i, iArr);
            if (iDoGoodsAutoProvideMsg <= 0) {
                if (uIHandler.getType() == 68 || uIHandler.getType() == 207) {
                    UIHandler.updateDataToPlayerEquipUI(uIHandler, GameWorld.myPlayer, false);
                    return;
                } else {
                    if (uIHandler.getType() == 96) {
                        UIHandler.updateDataToMyPlayerBag(uIHandler, GameWorld.myPlayer);
                        return;
                    }
                    return;
                }
            }
            String strManageString = Utilities.manageString(GameText.STR_SHOP_ITEM_GOODS_PROVIDE_INFO, new String[]{item.name + GameText.getText(64) + iArr[2] + "\n", iArr[0] + Model.getMoneyText(11) + "," + iArr[1] + Model.getMoneyText(13) + "\n"});
            if (iDoGoodsAutoProvideMsg == 1) {
                strManageString = strManageString + GameText.STR_SHOP_ITEM_GOOD_PROVIDE_INFO2;
            } else if (iDoGoodsAutoProvideMsg == 2) {
                strManageString = strManageString + GameText.STR_SHOP_ITEM_GOOD_PROVIDE_INFO3;
            }
            UIHandler.createAreaMessageWin(strManageString, new String[]{GameText.getText(23), GameText.getText(125), GameText.getText(4)}, new Object[]{item, iArr}, UIAction.getUIActionInstance(), (byte) 0, uIHandler);
        }
    }

    public static boolean doGoodsProvideMsg(UIHandler uIHandler, ShopItem shopItem, int i) {
        if (!SafeLock.doSafeLockVerify() || shopItem == null) {
            return false;
        }
        if (i <= 0 && shopItem.quantity > 1) {
            Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createGoodsProvideForm(i, 26, 4));
            if (messageWaitForGameForm == null) {
                return false;
            }
            i = messageWaitForGameForm.getInt();
        }
        if (i <= 0) {
            i = 1;
        }
        if (!MsgHandler.waitForRequest(MsgHandler.createGoodsProvideMsg(shopItem.goodId, i))) {
            return false;
        }
        if (shopItem.quantity <= i) {
            shopItem.setStatusBit(true, 512);
        } else {
            shopItem.quantity = (short) (shopItem.quantity - i);
        }
        if (uIHandler != null) {
            uIHandler.notifyLayerAction(113);
        }
        return true;
    }

    public static int doGoodsAutoProvideMsg(Item item, int i, int[] iArr) {
        Message receiveMsg;
        PlayerBag playerBag;
        String str;
        String str2;
        if (item == null || !MsgHandler.waitForRequest(MsgHandler.createGoodsAutoProvide(item, i, iArr)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return -1;
        }
        byte b = receiveMsg.getByte();
        short s = receiveMsg.getShort();
        int i2 = receiveMsg.getInt();
        int i3 = receiveMsg.getInt();
        if (b == 0) {
            Player player = GameWorld.myPlayer;
            if (player == null || (playerBag = player.bag) == null) {
                return -1;
            }
            playerBag.removeBagItemByPos(item.slotPos, s);
            player.addValue(11, i2);
            player.addValue(13, i3);
            StringBuilder sb = new StringBuilder();
            if (i2 > 0) {
                str = Model.getMoneyText(11) + i2 + " ";
            } else {
                str = "";
            }
            sb.append(str);
            if (i3 > 0) {
                str2 = Model.getMoneyText(13) + i3 + " ";
            } else {
                str2 = "";
            }
            sb.append(str2);
            UIHandler.alertMessage(Utilities.manageString(GameText.STR_SHOP_ITEM_AUTO_PROVIDE_INFO, new String[]{((int) s) + "", sb.toString()}));
        } else if (b == 1 || b == 2) {
            iArr[0] = i2;
            iArr[1] = i3;
            iArr[2] = s;
        }
        return b;
    }

    public static Vector doGoodsPurchaseMyListMsg() {
        Message receiveMsg;
        if (!MsgHandler.waitForRequest(MsgHandler.createGoodsPurchaseMyList()) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        Vector vector = new Vector();
        byte b = receiveMsg.getByte();
        for (int i = 0; i < b; i++) {
            vector.addElement(fromBytesGoodsPurchaseItem(receiveMsg, true));
        }
        GameWorld.doGetItemSuit(vector);
        return vector;
    }

    public static Object[] doGoodsPurchaseTypeListMsg(int i) {
        Message receiveMsg;
        short s;
        if (!MsgHandler.waitForRequest(MsgHandler.createGoodsPurchaseTypeList(i)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        Vector vector = new Vector();
        try {
            s = receiveMsg.getShort();
            for (int i2 = 0; i2 < s; i2++) {
                try {
                    ShopItem shopItem = new ShopItem();
                    Item.fromBytesAtts2(shopItem, receiveMsg);
                    vector.addElement(shopItem);
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
            s = 0;
        }
        return new Object[]{vector, new Integer(s)};
    }

    public static boolean doGoodsPurchaseSubmitMsg(Item item, int i, int i2, int i3) {
        Player player;
        if (item == null) {
            return false;
        }
        if ((i <= 0 && i2 <= 0) || i3 <= 0 || (player = GameWorld.myPlayer) == null || !MsgHandler.waitForRequest(MsgHandler.createGoodsPurchaseSubmit(item.id, (short) i3, i, i2))) {
            return false;
        }
        player.addValue(11, -(i * i3));
        player.addValue(13, -(i2 * i3));
        return true;
    }

    public static boolean doGoodsPurchaseCancelMsg(ShopItem shopItem) {
        if (!SafeLock.doSafeLockVerify() || shopItem == null || !MsgHandler.waitForRequest(MsgHandler.createGoodsPurchaseCancel(shopItem.goodId))) {
            return false;
        }
        GameWorld.shopList.removeElement(shopItem);
        return true;
    }

    public static boolean doGoodsPurchaseGetMsg(ShopItem shopItem) {
        if (!SafeLock.doSafeLockVerify() || shopItem == null || !MsgHandler.waitForRequest(MsgHandler.createGoodsPurchaseGet(shopItem.goodId))) {
            return false;
        }
        if (shopItem.goodPurchaseCount >= shopItem.quantity) {
            GameWorld.shopList.removeElement(shopItem);
            return true;
        }
        shopItem.goodPurchaseCount = (short) 0;
        shopItem.quantity = (short) (shopItem.quantity - shopItem.goodPurchaseCount);
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static boolean doGoodMenuButton(UIHandler uIHandler, Item item, int i) {
        UIObject uIObject = uIHandler.getUIObject();
        if (i == 902 || i == 903) {
            UIAction.doMenuButton(uIHandler, i, null);
        } else if (i != 11092) {
            if (i != 11093) {
                if (i == 11105) {
                    GameWorld.doGoodPetDetail(item, uIHandler);
                } else {
                    switch (i) {
                        case UIHandler.EVENT_ALL_GOOD_BUY /* 11120 */:
                            if (doGoodsSellBuyMsg((ShopItem) item)) {
                                item.setStatusBit(true, 512);
                                uIHandler.notifyLayerAction(113);
                                UIHandler.alertMessage(GameText.STR_CONGRATULATIONS, GameText.STR_SHOP_ITEM_GOOD_BUY_SUCCESS);
                            }
                            break;
                        case UIHandler.EVENT_ALL_GOOD_PUBLISH_ORDER /* 11121 */:
                            if (item != null) {
                                GameForm.createGoodsPurchaseForm().setUI(uIHandler);
                            }
                            break;
                        case UIHandler.EVENT_ALL_GOOD_GET_ORDER /* 11122 */:
                            if (doGoodsPurchaseGetMsg((ShopItem) item)) {
                                UIHandler.updateDataToGoodsPurchase(uIHandler, true);
                            }
                            break;
                        case UIHandler.EVENT_ALL_GOOD_CANCEL_ORDER /* 11123 */:
                            if (doGoodsPurchaseCancelMsg((ShopItem) item)) {
                                UIHandler.updateDataToGoodsPurchase(uIHandler, true);
                            }
                            break;
                        case UIHandler.EVENT_ALL_GOOD_SUPPLY_ORDER /* 11124 */:
                            doGoodsProvideMsg(uIHandler, (ShopItem) item, 0);
                            break;
                    }
                }
            } else if (doGoodsSellRetrieveMsg((ShopItem) item)) {
                uIObject.removePageObj(item);
                uIHandler.notifyLayerAction(108);
            }
        } else if (item != null) {
            GameForm.createGoodsHandSellForm(item.quantity).setUI(uIHandler).setItem(item);
        }
        return true;
    }

    public static boolean doGoodPublishOrder(Object obj, UIHandler uIHandler) {
        Message inputMsg = GameForm.getInputMsg(20);
        if (inputMsg == null) {
            return false;
        }
        int i = inputMsg.getInt();
        int i2 = inputMsg.getInt();
        int i3 = inputMsg.getInt();
        if ((i <= 0 && i2 <= 0) || i3 <= 0 || obj == null || !(obj instanceof Item)) {
            return false;
        }
        boolean zDoGoodsPurchaseSubmitMsg = doGoodsPurchaseSubmitMsg((Item) obj, i, i2, i3);
        if (zDoGoodsPurchaseSubmitMsg) {
            UIHandler.updateDataToPlayerMoney(uIHandler, GameWorld.myPlayer, true);
            UIHandler.alertMessage(GameText.STR_SHOP_ITEM_GOOD_PUBLISH_ORDER);
        }
        return zDoGoodsPurchaseSubmitMsg;
    }

    public String getMoneyinfo() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.money1 > 0) {
            stringBuffer.append(GameText.STR_MONEY1 + this.money1);
        }
        if (this.money2 > 0) {
            stringBuffer.append(GameText.STR_MONEY2 + this.money2);
        }
        if (this.money3 > 0) {
            stringBuffer.append(GameText.STR_MONEY3 + this.money3);
        }
        return stringBuffer.toString();
    }

    public String getDisMoneyinfo() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.dismoney1 > 0) {
            stringBuffer.append(GameText.STR_MONEY1 + this.dismoney1);
        }
        if (this.dismoney2 > 0) {
            stringBuffer.append(GameText.STR_MONEY2 + this.dismoney2);
        }
        if (this.dismoney3 > 0) {
            stringBuffer.append(GameText.STR_MONEY3 + this.dismoney3);
        }
        return stringBuffer.toString();
    }

    public boolean isCheakDiscount() {
        byte b = this.discount;
        return b > 0 && b < 10;
    }

    public boolean isCheakmMaxBuy() {
        short s = this.maxBuy;
        return s != -1 && s > 0;
    }
}
