package com.hz.core;

import androidx.core.view.PointerIconCompat;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.gui.GGameIcon;
import com.hz.gui.GIcon;
import com.hz.gui.GImageNumer;
import com.hz.gui.GLabel;
import com.hz.gui.GLinePanel;
import com.hz.gui.GPixelLabel;
import com.hz.gui.GWidget;
import com.hz.gui.GWindow;
import com.hz.main.GameCanvas;
import com.hz.main.GameText;
import com.hz.main.GameView;
import com.hz.main.GameWorld;
import com.hz.string.PowerString;
import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;
import com.hz.ui.UIObject;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class DiscountShop {
    public static final void openDiscountShop(short s) {
        Vector shopItemList = ShopItem.getShopItemList(s);
        if (shopItemList == null) {
            return;
        }
        GameWorld.shopID = s;
        GameWorld.doGetItemSuit(shopItemList);
        createDiscountShopItemUI(shopItemList);
    }

    public static void createDiscountShopItemUI(Vector vector) {
        UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(UIDefine.TYPE_DISCOUNT_SHOPITEM);
        UIObject uIObject = new UIObject(uIHandlerCreateUIFromXML);
        uIHandlerCreateUIFromXML.setDefaultListener();
        uIHandlerCreateUIFromXML.show();
        uIObject.setPageClientData(true);
        uIObject.setPageRequestUpdate(true);
        uIObject.tempObjList = vector;
        GWindow gWindow = (GWindow) uIHandlerCreateUIFromXML.getGWidgetByEventType(UIDefine.EVENT_DISCOUNT_SHOPITEM_SHOW_ITEM_PANEL);
        if (gWindow == null) {
            return;
        }
        uIObject.setPageDisplayNum(gWindow.getChildNum());
        uIHandlerCreateUIFromXML.getFrameContainer().addTopDraw(new MessageFrame((GameCanvas.SCREEN_WIDTH / 3) * 2, 2, true));
        updateDataToDiscountShopItemUI(uIHandlerCreateUIFromXML, null, true);
        UIHandler.addUI(uIHandlerCreateUIFromXML);
    }

    public static void updateDataToDiscountShopItemUI(UIHandler uIHandler, Vector vector, boolean z) {
        if (uIHandler == null) {
            return;
        }
        try {
            UIObject uIObject = uIHandler.getUIObject();
            if (uIObject == null) {
                return;
            }
            if (z && uIHandler.getType() == 309) {
                uIObject.setPageObjList(uIObject.tempObjList);
                uIObject.getPageData();
                return;
            }
            GWindow gWindow = (GWindow) uIHandler.getGWidgetByEventType(UIDefine.EVENT_DISCOUNT_SHOPITEM_SHOW_ITEM_PANEL);
            if (gWindow == null) {
                return;
            }
            if (gWindow.focusWidget == null) {
                gWindow.setFirstFocus();
            }
            for (int i = 0; i < gWindow.getChildNum(); i++) {
                ShopItem shopItem = null;
                if (!Tool.isArrayIndexOutOfBounds(i, vector)) {
                    ShopItem shopItem2 = (ShopItem) vector.elementAt(i);
                    if (!shopItem2.isStatusBit(512)) {
                        shopItem = shopItem2;
                    }
                }
                GLinePanel gLinePanel = (GLinePanel) gWindow.getJavaChild(i);
                gLinePanel.setObj(shopItem);
                if (gLinePanel != null) {
                    gLinePanel.setFragmentTable(shopItem != null ? new int[]{716, shopItem.grade + 5, 0, 0, 0, 0} : new int[]{716, 5, 0, 0, 0, 0});
                    gLinePanel.setFocusFragmentTable(shopItem != null ? new int[]{716, shopItem.grade + 5, 0, 0, 0, 0} : new int[]{716, 5, 0, 0, 0, 0});
                }
                GIcon gIcon = (GIcon) gLinePanel.getJavaChildByEvent(UIDefine.EVENT_DISCOUNT_SHOPITEM_LIB_ITEM);
                if (gIcon != null) {
                    gIcon.setShow(false);
                    if (shopItem != null) {
                        gIcon.setIconIndex(shopItem.bagIcon, shopItem.grade);
                        gIcon.setNumber(shopItem.quantity > 1 ? shopItem.quantity : (short) 0);
                        gIcon.setMask((shopItem instanceof ShopItem) && (shopItem.allCount == 0 || shopItem.maxBuy == 0));
                        gIcon.setShow(true);
                    }
                }
                GLabel gLabel = (GLabel) gLinePanel.getJavaChildByEvent(UIDefine.EVENT_DISCOUNT_SHOPITEM_LIB_ITEMNAME);
                if (gLabel != null) {
                    gLabel.setShow(false);
                    if (shopItem != null) {
                        String str = shopItem.name;
                        if (shopItem.isUpgradeItem) {
                            str = str + PowerString.makeColorString("(Tiến bậc)", 16776960);
                        }
                        gLabel.setPowerText(str);
                        gLabel.setShow(true);
                    }
                }
                GIcon gIcon2 = (GIcon) gLinePanel.getJavaChildByEvent(UIDefine.EVENT_DISCOUNT_SHOPITEM_LIB_BACKGROUND);
                if (gIcon2 != null) {
                    gIcon2.setShow(false);
                    if (shopItem != null) {
                        gIcon2.setShow(shopItem.isCheakDiscount() || shopItem.isCheakmMaxBuy());
                    }
                }
                GIcon gIcon3 = (GIcon) gLinePanel.getJavaChildByEvent(UIDefine.EVENT_DISCOUNT_SHOPITEM_LIB_BACKGROUND_ICON);
                if (gIcon3 != null) {
                    gIcon3.setShow(false);
                    if (shopItem != null) {
                        gIcon3.setShow(shopItem.isCheakDiscount());
                    }
                }
                GIcon gIcon4 = (GIcon) gLinePanel.getJavaChildByEvent(UIDefine.EVENT_DISCOUNT_SHOPITEM_LIB_DISCOUNT_ICON);
                if (gIcon4 != null) {
                    gIcon4.setShow(false);
                    if (shopItem != null) {
                        gIcon4.setShow(shopItem.isCheakDiscount());
                    }
                }
                GImageNumer gImageNumer = (GImageNumer) gLinePanel.getJavaChildByEvent(UIDefine.EVENT_DISCOUNT_SHOPITEM_LIB_DISCOUNT_NUM);
                if (gImageNumer != null) {
                    gImageNumer.setShow(false);
                    if (shopItem != null && shopItem.isCheakDiscount()) {
                        gImageNumer.setNumerString(((int) shopItem.discount) + "");
                        gImageNumer.setData(GameView.getImageSet(1023), 0, 3);
                        gImageNumer.setShow(true);
                    }
                }
                GIcon gIcon5 = (GIcon) gLinePanel.getJavaChildByEvent(UIDefine.EVENT_DISCOUNT_SHOPITEM_LIB_LIMIT_ICON);
                if (gIcon5 != null) {
                    gIcon5.setShow(false);
                    if (shopItem != null && shopItem.isCheakmMaxBuy()) {
                        gIcon5.setShow(true);
                    }
                }
                GImageNumer gImageNumer2 = (GImageNumer) gLinePanel.getJavaChildByEvent(UIDefine.EVENT_DISCOUNT_SHOPITEM_LIB_LIMIT_NUM);
                if (gImageNumer2 != null) {
                    gImageNumer2.setShow(false);
                    if (shopItem != null && shopItem.isCheakmMaxBuy()) {
                        gImageNumer2.setNumerString(((int) shopItem.maxBuy) + "");
                        gImageNumer2.setData(GameView.getImageSet(1023), 0, 6);
                        gImageNumer2.setShow(true);
                    }
                }
                GIcon gIcon6 = (GIcon) gLinePanel.getJavaChildByEvent(UIDefine.EVENT_DISCOUNT_SHOPITEM_LIB_MONEY_ICON);
                if (gIcon6 != null) {
                    gIcon6.setShow(false);
                    if (shopItem != null) {
                        gIcon6.setIconIndex(shopItem.getPrice() > 0 ? shopItem.getMoneyIconIndex() : -1);
                        gIcon6.setShow(true);
                    }
                }
                GImageNumer gImageNumer3 = (GImageNumer) gLinePanel.getJavaChildByEvent(UIDefine.EVENT_DISCOUNT_SHOPITEM_LIB_OLDMONEY);
                if (gImageNumer3 != null) {
                    gImageNumer3.setShow(false);
                    if (shopItem != null && shopItem.isCheakDiscount()) {
                        gImageNumer3.setNumerString(shopItem.getDiscountPrice() + "");
                        gImageNumer3.setData(GameView.getImageSet(PointerIconCompat.TYPE_ZOOM_OUT), 0, 3);
                        gImageNumer3.setShow(true);
                    }
                }
                GLinePanel gLinePanel2 = (GLinePanel) gLinePanel.getJavaChildByEvent(UIDefine.EVENT_DISCOUNT_SHOPITEM_LIB_REDLINE);
                if (gLinePanel2 != null) {
                    gLinePanel2.setShow(false);
                    if (shopItem != null) {
                        gLinePanel2.setShow(shopItem.isCheakDiscount());
                    }
                }
                GImageNumer gImageNumer4 = (GImageNumer) gLinePanel.getJavaChildByEvent(UIDefine.EVENT_DISCOUNT_SHOPITEM_LIB_NEWMONEY);
                if (gImageNumer4 != null) {
                    gImageNumer4.setShow(false);
                    if (shopItem != null) {
                        gImageNumer4.setNumerString(shopItem.getPrice() + "");
                        gImageNumer4.setData(GameView.getImageSet(PointerIconCompat.TYPE_ZOOM_OUT), 0, 3);
                        gImageNumer4.setShow(true);
                    }
                }
            }
            updateDataToDiscountShopItemInfo(uIHandler, (ShopItem) gWindow.focusWidget.getObj());
            UIHandler.updateDataToPlayerMoney(uIHandler, GameWorld.myPlayer);
            UIHandler.updateDataToPlayerEquipUI(UIHandler.getUIByType(2), GameWorld.myPlayer, true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateDataToDiscountShopItemInfo(UIHandler uIHandler, ShopItem shopItem) {
        GWindow gWindowByEventType;
        GLinePanel gLinePanel;
        StringBuilder sb;
        int price;
        if (uIHandler == null) {
            return;
        }
        if (shopItem != null) {
            boolean z = shopItem instanceof ShopItem;
        }
        boolean z2 = shopItem != null && shopItem.isCanEquip();
        GGameIcon gGameIcon = (GGameIcon) uIHandler.getGWidgetByEventType(UIDefine.EVENT_DISCOUNT_SHOPITEM_PLAYER_GAMEICON);
        if (gGameIcon != null) {
            gGameIcon.setShow(z2);
            gGameIcon.setSprite(z2 ? Player.getCompareSprite(GameWorld.myPlayer, shopItem) : null);
        }
        GLinePanel gLinePanel2 = (GLinePanel) uIHandler.getGWidgetByEventType(UIDefine.EVENT_DISCOUNT_SHOPITEM_OPERATE_ITEM_DETAIL);
        if (gLinePanel2 != null) {
            gLinePanel2.setShow(true);
        }
        GPixelLabel gPixelLabel = (GPixelLabel) uIHandler.getGWidgetByEventType(UIDefine.EVENT_DISCOUNT_SHOPITEM_OPERATE_PRICE);
        if (gPixelLabel != null) {
            gPixelLabel.setShow(false);
            if (shopItem != null) {
                if (shopItem.quantity > 0) {
                    sb = new StringBuilder();
                    price = shopItem.getPrice() * shopItem.quantity;
                } else {
                    sb = new StringBuilder();
                    price = shopItem.getPrice();
                }
                sb.append(price);
                sb.append("");
                gPixelLabel.setText(sb.toString());
                gPixelLabel.setShow(true);
            }
        }
        GIcon gIcon = (GIcon) uIHandler.getGWidgetByEventType(UIDefine.EVENT_DISCOUNT_SHOPITEM_OPERATE_ITEMICON);
        if (gIcon != null) {
            gIcon.setShow(false);
            if (shopItem != null) {
                gIcon.setIconIndex(shopItem.bagIcon, shopItem.grade);
                gIcon.setShow(true);
            }
        }
        GLabel gLabel = (GLabel) uIHandler.getGWidgetByEventType(UIDefine.EVENT_DISCOUNT_SHOPITEM_OPERATE_ITEMNAME);
        if (gLabel != null) {
            gLabel.setShow(false);
            if (shopItem != null) {
                gLabel.setText(shopItem.name);
                gLabel.setShow(true);
            }
        }
        GIcon gIcon2 = (GIcon) uIHandler.getGWidgetByEventType(UIDefine.EVENT_DISCOUNT_SHOPITEM_OPERATE_ITEMMONEY);
        if (gIcon2 != null) {
            gIcon2.setShow(false);
            if (shopItem != null) {
                gIcon2.setIconIndex(shopItem.getMoneyIconIndex());
                gIcon2.setShow(true);
            }
        }
        GWindow gWindowByEventType2 = uIHandler.getGWindowByEventType(UIDefine.EVENT_DISCOUNT_SHOPITEM_OPERATE_MENU);
        GLabel gLabel2 = (GLabel) uIHandler.getGWidgetByEventType(UIDefine.EVENT_DISCOUNT_SHOPITEM_OPERATE_NINETY_NINE);
        GLabel gLabel3 = (GLabel) uIHandler.getGWidgetByEventType(UIDefine.EVENT_DISCOUNT_SHOPITEM_OPERATE_THIRTY);
        GLabel gLabel4 = (GLabel) uIHandler.getGWidgetByEventType(UIDefine.EVENT_DISCOUNT_SHOPITEM_OPERATE_ONE);
        if (gWindowByEventType2 != null) {
            gWindowByEventType2.clear();
            if (shopItem != null) {
                if (shopItem.stackNum > 1) {
                    gWindowByEventType2.add(gLabel2);
                    gLabel2.setText(GameText.getText(59));
                    gWindowByEventType2.add(gLabel3);
                    gLabel3.setText(GameText.getText(60));
                    gWindowByEventType2.add(gLabel4);
                    gLabel4.setText(GameText.getText(61));
                } else {
                    gWindowByEventType2.add(gLabel4);
                    gLabel4.setText(GameText.getText(62));
                }
            }
        }
        MessageFrame messageFrame = (MessageFrame) uIHandler.getFrameContainer().getJavaTopDraw(0);
        if (messageFrame == null || (gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_DISCOUNT_SHOPITEM_SHOW_ITEM_PANEL)) == null || (gLinePanel = (GLinePanel) gWindowByEventType.getJavaChild(gWindowByEventType.focusIndex)) == null || ((GIcon) gLinePanel.getJavaChildByEvent(UIDefine.EVENT_DISCOUNT_SHOPITEM_LIB_ITEM)) == null) {
            return;
        }
        String desc = shopItem != null ? shopItem.getDesc(GameWorld.myPlayer, messageFrame.getAttribute(8)) : null;
        GWidget actionGWidget = uIHandler.getActionGWidget();
        if (actionGWidget == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (eventType == 30915 || eventType == 30916) {
            UIHandler.alertMessage(desc);
        }
    }
}
