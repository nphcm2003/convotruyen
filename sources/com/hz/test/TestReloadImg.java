package com.hz.test;

import com.hz.actor.Model;
import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.core.Item;
import com.hz.core.PlayerBag;
import com.hz.gui.GGameIcon;
import com.hz.gui.GLabel;
import com.hz.gui.GLinePanel;
import com.hz.gui.GWidget;
import com.hz.gui.GWindow;
import com.hz.main.GameView;
import com.hz.sprite.GameSprite;
import com.hz.ui.UIHandler;
import com.hz.ui.UIListener;
import java.util.Hashtable;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class TestReloadImg implements UIListener {
    public static final int EVENT_RELOADING_FEMALE_SPRITE_ATTACK = 90110;
    public static final int EVENT_RELOADING_FEMALE_SPRITE_STAND = 90109;
    public static final int EVENT_RELOADING_LIB = 90104;
    public static final int EVENT_RELOADING_LIB_DOWN = 90108;
    public static final int EVENT_RELOADING_LIB_ICON = 90107;
    public static final int EVENT_RELOADING_LIB_NAME = 90105;
    public static final int EVENT_RELOADING_LIB_UP = 90106;
    public static final int EVENT_RELOADING_LIST_WINDOW = 90103;
    public static final int EVENT_RELOADING_MALE_SPRITE_ATTACK = 90102;
    public static final int EVENT_RELOADING_MALE_SPRITE_STAND = 90101;
    public static final int RELOADING_BACKSIDE = 5;
    public static final int RELOADING_DOWN_BODY = 7;
    public static final int RELOADING_FACE = 1;
    public static final int RELOADING_FEET = 3;
    public static final int RELOADING_HAIR = 0;
    public static final int RELOADING_HAND = 2;
    public static final int RELOADING_HEAD = 10;
    public static final int RELOADING_HORSE = 11;
    public static final int RELOADING_LEFT_HAND = 8;
    public static final int RELOADING_RIGHT_HAND = 9;
    public static final int RELOADING_SHOULDER = 4;
    public static final String[] RELOADING_TEXT = {"头发", "脸", "手", "脚", "肩部", "背部", "上身", "下身", "左手武器", "右手武器", "头盔", "坐骑"};
    public static final int RELOADING_UP_BODY = 6;
    private static short backIcon;
    private static short clothesIcon;
    private static short faceIcon;
    private static short feetIcon;
    private static short hairIcon;
    private static short handIcon;
    private static short helmetIcon;
    private static short houseIcon;
    private static Hashtable imgTable;
    private static short leftWeaponIcon;
    private static short rightWeaponIcon;
    private static short shoulderIcon;
    private static short trousersIcon;

    private static void clearData() {
        hairIcon = (short) 0;
        faceIcon = (short) 0;
        handIcon = (short) 0;
        feetIcon = (short) 0;
        shoulderIcon = (short) 0;
        backIcon = (short) 0;
        clothesIcon = (short) 0;
        trousersIcon = (short) 0;
        leftWeaponIcon = (short) 0;
        rightWeaponIcon = (short) 0;
        helmetIcon = (short) 0;
        houseIcon = (short) 0;
    }

    public static void initImgByPath(int i, int i2, int i3, int i4, int i5) {
        String str;
        int i6;
        Vector vector = new Vector();
        vector.addElement(new Integer(0));
        for (int i7 = i + 1; i7 < i + i2; i7++) {
            if ((i4 != 1 || ((i6 = i7 % 8) <= 4 && i6 >= 1)) && (i4 != 2 || i7 % 8 == 1)) {
                if (Utilities.getResourceAsStream(Utilities.PATH_ANI + i7 + Utilities.NAME_SUFFIX_FRAGMENT) != null) {
                    vector.addElement(new Integer(i7));
                }
                if (Utilities.getResourceAsStream(Utilities.PATH_ANI + i7 + Utilities.NAME_SUFFIX_PL) != null) {
                    vector.addElement(new Integer(i7));
                }
            }
        }
        switch (i3) {
            case 0:
                str = "头发";
                break;
            case 1:
                str = "脸";
                break;
            case 2:
                str = "手";
                break;
            case 3:
                str = "脚";
                break;
            case 4:
                str = "肩部";
                break;
            case 5:
                str = "背部";
                break;
            case 6:
                str = "上身";
                break;
            case 7:
                str = "下身";
                break;
            case 8:
                str = "左手";
                break;
            case 9:
                str = "右手";
                break;
            case 10:
                str = "头盔";
                break;
            case 11:
                str = "坐骑";
                break;
            default:
                str = "";
                break;
        }
        System.out.print("type：".concat(str));
        for (int i8 = 0; i8 < vector.size(); i8++) {
            int iIntValue = ((Integer) vector.elementAt(i8)).intValue();
            System.out.print("imgId：" + iIntValue);
        }
        System.out.println();
        if (imgTable.containsKey(new Integer(i3))) {
            Vector vector2 = (Vector) imgTable.get(new Integer(i3));
            for (int i9 = 0; i9 < vector2.size(); i9++) {
                System.out.print(vector2.elementAt(i9));
                vector.addElement(vector2.elementAt(i9));
            }
        }
        imgTable.put(new Integer(i3), vector);
    }

    public static void createReloadingUI() {
        clearData();
        hairIcon = (short) 1;
        faceIcon = (short) 1001;
        handIcon = GameView.IMG_SET_NUMBER_BATTLE_ADD;
        feetIcon = (short) 3001;
        if (imgTable == null) {
            imgTable = new Hashtable();
            initImgByPath(0, 1000, 0, 1, 113);
            initImgByPath(1000, 1000, 1, 2, -1);
            initImgByPath(2000, 1000, 2, 1, -1);
            initImgByPath(3000, 1000, 3, 1, -1);
            initImgByPath(Model.START_SHOULDER, 1000, 4, 1, 4241);
            initImgByPath(5000, 1000, 5, 3, 5121);
            initImgByPath(6000, 1000, 6, 1, -1);
            initImgByPath(Model.START_TROUSERS, 1000, 7, 1, -1);
            initImgByPath(Model.START_WEAPON, 2000, 8, 3, -1);
            initImgByPath(Model.START_WEAPON, 2000, 9, 3, -1);
            initImgByPath(10000, 1000, 10, 3, 10121);
            initImgByPath(Model.START_TRANSPORT, 1000, 11, 3, -1);
            initImgByPath(30000, 2000, 8, 3, -1);
            initImgByPath(30000, 2000, 9, 3, -1);
        }
        UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(901);
        uIHandlerCreateUIFromXML.setListener(new TestReloadImg());
        uIHandlerCreateUIFromXML.show();
        updateDataToReloadingUI(uIHandlerCreateUIFromXML, true);
        UIHandler.addUI(uIHandlerCreateUIFromXML);
    }

    public static void updateDataToReloadingUI(UIHandler uIHandler, boolean z) {
        if (uIHandler == null) {
            return;
        }
        try {
            GWindow gWindowByEventType = uIHandler.getGWindowByEventType(EVENT_RELOADING_LIST_WINDOW);
            if (gWindowByEventType == null) {
                return;
            }
            if (gWindowByEventType.focusWidget == null) {
                gWindowByEventType.setFirstFocus();
            }
            int childNum = gWindowByEventType.getChildNum();
            if (childNum != RELOADING_TEXT.length) {
                Tool.error("[ERROR] TestReloadImg.updateDataToReloadingUI() length no right???");
                return;
            }
            if (z) {
                for (int i = 0; i < childNum; i++) {
                    GLinePanel gLinePanel = (GLinePanel) gWindowByEventType.getJavaChild(i);
                    if (gLinePanel != null) {
                        gLinePanel.setObj(new Integer(i));
                        GLabel gLabel = (GLabel) gLinePanel.getJavaChildByEvent(EVENT_RELOADING_LIB_NAME);
                        if (gLabel != null) {
                            gLabel.setText(RELOADING_TEXT[i]);
                        }
                    }
                }
            }
            ((GGameIcon) uIHandler.getGWidgetByEventType(EVENT_RELOADING_MALE_SPRITE_STAND)).setSprite(updatePlayerSprite((byte) 0, false));
            ((GGameIcon) uIHandler.getGWidgetByEventType(EVENT_RELOADING_MALE_SPRITE_ATTACK)).setSprite(updatePlayerSprite((byte) 0, true));
            ((GGameIcon) uIHandler.getGWidgetByEventType(EVENT_RELOADING_FEMALE_SPRITE_STAND)).setSprite(updatePlayerSprite((byte) 1, false));
            ((GGameIcon) uIHandler.getGWidgetByEventType(EVENT_RELOADING_FEMALE_SPRITE_ATTACK)).setSprite(updatePlayerSprite((byte) 1, true));
            for (int i2 = 0; i2 < childNum; i2++) {
                GLinePanel gLinePanel2 = (GLinePanel) gWindowByEventType.getJavaChild(i2);
                if (gLinePanel2 != null) {
                    int iIntValue = ((Integer) gLinePanel2.getObj()).intValue();
                    GLabel gLabel2 = (GLabel) gLinePanel2.getJavaChildByEvent(EVENT_RELOADING_LIB_ICON);
                    if (gLabel2 != null) {
                        int value = getValue(iIntValue);
                        gLabel2.setText(value > 0 ? value + Utilities.NAME_SUFFIX_PNG : "无");
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void processChoiceLayer(UIHandler uIHandler, int i) {
        Vector vector;
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(2);
        if (gWindowByEventType == null || (vector = (Vector) gWindowByEventType.getObj()) == null || vector.size() == 0) {
            return;
        }
        int i2 = gWindowByEventType.focusIndex;
        if (Tool.isArrayIndexOutOfBounds(i2, vector)) {
            return;
        }
        int iIntValue = ((Integer) vector.elementAt(i2)).intValue();
        UIHandler parent = uIHandler.getParent();
        if (parent == null) {
            return;
        }
        int iIntValue2 = ((Integer) parent.getGWindowByEventType(EVENT_RELOADING_LIST_WINDOW).focusWidget.getObj()).intValue();
        Tool.debug("processChoiceLayer  imgID=" + iIntValue + " style=" + iIntValue2);
        if (i == 0) {
            uIHandler.close();
            setValue(iIntValue2, (short) iIntValue);
            updateDataToReloadingUI(parent, false);
        }
    }

    public void processReloadLayer(UIHandler uIHandler, int i) {
        GWidget gWidget;
        GWidget actionGWidget;
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(EVENT_RELOADING_LIST_WINDOW);
        if (gWindowByEventType == null || (gWidget = gWindowByEventType.focusWidget) == null || gWidget.getObj() == null) {
            return;
        }
        int iIntValue = ((Integer) gWidget.getObj()).intValue();
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (eventType != 90107) {
            if (eventType == 90106 || eventType == 90108) {
                setValue(iIntValue, (short) getNextPng(getValue(iIntValue), iIntValue, eventType));
                updateDataToReloadingUI(uIHandler, false);
                return;
            }
            return;
        }
        Vector vector = (Vector) imgTable.get(new Integer(iIntValue));
        Vector vector2 = new Vector();
        for (int i2 = 0; i2 < vector.size(); i2++) {
            int iIntValue2 = ((Integer) vector.elementAt(i2)).intValue();
            if (iIntValue2 == 0) {
                vector2.addElement("无");
            } else {
                vector2.addElement(iIntValue2 + Utilities.NAME_SUFFIX_PNG);
            }
        }
        UIHandler.createChoiceMenu(Tool.getStringArrayByVector(vector2), vector, -1, this, (short) -1, uIHandler);
    }

    @Override // com.hz.ui.UIListener
    public void processLayerAction(UIHandler uIHandler, int i) {
        if (uIHandler.getType() == 901) {
            processReloadLayer(uIHandler, i);
        } else {
            processChoiceLayer(uIHandler, i);
        }
    }

    @Override // com.hz.ui.UIListener
    public void processLayerClose(UIHandler uIHandler) {
        if (uIHandler.getType() == 901) {
            Player player = getPlayer((byte) 0);
            Player player2 = getPlayer((byte) 1);
            long icon3 = player.getIcon3();
            long icon4 = player2.getIcon3() & (-1073741825);
            if (UIHandler.waitForTwiceSureUI("信息", ("男: (" + player.getIcon1() + "，" + player.getIcon2() + "，" + (icon3 & (-1073741825)) + ")") + "\n女: (" + player2.getIcon1() + "，" + player2.getIcon2() + "，" + icon4 + ")") == 20) {
                return;
            }
        }
        uIHandler.close();
    }

    private int getNextPng(int i, int i2, int i3) {
        Vector vector = (Vector) imgTable.get(new Integer(i2));
        int iIndexOf = vector.indexOf(new Integer(i));
        if (iIndexOf == -1) {
            Tool.debug("测试换装：找不到图片ID???");
        }
        if (i3 == 90106) {
            iIndexOf = iIndexOf == 0 ? vector.size() - 1 : iIndexOf - 1;
        } else if (i3 == 90108) {
            iIndexOf = iIndexOf == vector.size() + (-1) ? 0 : iIndexOf + 1;
        }
        return ((Integer) vector.elementAt(iIndexOf)).intValue();
    }

    public static Player getPlayer(byte b) {
        Player player = new Player();
        player.bag = new PlayerBag(player);
        if (b >= 0) {
            player.setSex(b);
            player.setIcon1(((long) b) & 1);
        }
        TestSpriteIcon.getIcon1(player, hairIcon, faceIcon, handIcon, feetIcon);
        Item item = new Item();
        item.icon = helmetIcon;
        player.bag.setItem(item, (short) 7);
        Item item2 = new Item();
        item2.icon = shoulderIcon;
        player.bag.setItem(item2, (short) 13);
        Item item3 = new Item();
        item3.icon = backIcon;
        player.bag.setItem(item3, (short) 4);
        Item item4 = new Item();
        item4.icon = clothesIcon;
        player.bag.setItem(item4, (short) 5);
        Item item5 = new Item();
        item5.icon = trousersIcon;
        player.bag.setItem(item5, (short) 12);
        Item item6 = new Item();
        item6.icon = leftWeaponIcon;
        player.bag.setItem(item6, (short) 8);
        Item item7 = new Item();
        item7.icon = rightWeaponIcon;
        player.bag.setItem(item7, (short) 10);
        Item item8 = new Item();
        item8.icon = houseIcon;
        player.bag.setItem(item8, (short) 15);
        player.updateIcon(true);
        player.setIcon3(player.getIcon3() | 1073741824);
        return player;
    }

    public static GameSprite updatePlayerSprite(byte b, boolean z) {
        GameSprite gameSpriteCreateSprite = getPlayer(b).createSprite(z);
        if (z) {
            gameSpriteCreateSprite.setCurAnimation(7);
        }
        return gameSpriteCreateSprite;
    }

    public static void setValue(int i, short s) {
        getAndSetValue(i, true, s);
    }

    public static int getValue(int i) {
        return getAndSetValue(i, false, (short) -1);
    }

    private static int getAndSetValue(int i, boolean z, short s) {
        switch (i) {
            case 0:
                if (z) {
                    hairIcon = s;
                }
                return hairIcon;
            case 1:
                if (z) {
                    faceIcon = s;
                }
                return faceIcon;
            case 2:
                if (z) {
                    handIcon = s;
                }
                return handIcon;
            case 3:
                if (z) {
                    feetIcon = s;
                }
                return feetIcon;
            case 4:
                if (z) {
                    shoulderIcon = s;
                }
                return shoulderIcon;
            case 5:
                if (z) {
                    backIcon = s;
                }
                return backIcon;
            case 6:
                if (z) {
                    clothesIcon = s;
                }
                return clothesIcon;
            case 7:
                if (z) {
                    trousersIcon = s;
                }
                return trousersIcon;
            case 8:
                if (z) {
                    leftWeaponIcon = s;
                }
                return leftWeaponIcon;
            case 9:
                if (z) {
                    rightWeaponIcon = s;
                }
                return rightWeaponIcon;
            case 10:
                if (z) {
                    helmetIcon = s;
                }
                return helmetIcon;
            case 11:
                if (z) {
                    houseIcon = s;
                }
                return houseIcon;
            default:
                return 0;
        }
    }
}
