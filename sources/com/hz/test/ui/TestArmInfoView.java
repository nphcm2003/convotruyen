package com.hz.test.ui;

import com.hz.common.Utilities;
import com.hz.gui.GGameIcon;
import com.hz.gui.GIcon;
import com.hz.gui.GPixelLabel;
import com.hz.gui.GTextArea;
import com.hz.gui.GWindow;
import com.hz.image.ImageSet;
import com.hz.main.GameCanvas;
import com.hz.main.GameWorld;
import com.hz.sprite.GameSprite;
import com.hz.string.PowerString;
import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;

/* JADX INFO: loaded from: classes2.dex */
public class TestArmInfoView {
    static int WINDOW_HEIGHT = 320;
    static int WINDOW_WIDTH = 240;
    static ImageSet attrSet1 = null;
    static ImageSet attrSet2 = null;
    static int fontHeight = 12;
    static ImageSet personSet;
    static String armInfo = PowerString.makeItemIconString(2, 2, 0) + "破坏长剑(已绑定)\n传说中的神剑，无坚不摧!";
    static String armDetail = "种类：长剑(单手)\n攻击力:20 - 40     命中: 240\n宝石镶嵌:7/20     力量: +50\n效果1：敏捷+5\n效果2：出手速度+20";
    static String[] buttomName = {"装备", "宝石镶嵌", "丢弃", "装备比较", "移动"};
    static int currentPage = 1;
    static int totalPage = 3;

    public static void TestArmInfoView1() {
        attrSet1 = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 100);
        attrSet2 = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 101);
        personSet = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 102);
        GWindow gWindow = new GWindow(new int[40]);
        int i = (GameCanvas.SCREEN_WIDTH - WINDOW_WIDTH) / 2;
        int i2 = GameCanvas.SCREEN_HEIGHT;
        int i3 = WINDOW_HEIGHT;
        gWindow.setBounds(i, (i2 - i3) / 2, WINDOW_WIDTH, i3);
        GWindow topWindow = getTopWindow();
        GWindow buttomGroup = getButtomGroup(buttomName);
        buttomGroup.setPos(9, 247);
        gWindow.add(buttomGroup);
        gWindow.add(topWindow);
        gWindow.layout();
        gWindow.setAbs();
        UIHandler.createUI(gWindow);
    }

    public static GWindow getTopWindow() {
        GWindow gWindow = new GWindow(new int[40]);
        gWindow.setBounds(3, 0, 232, 238);
        GPixelLabel topLabel = getTopLabel();
        int frameWidth = personSet.getFrameWidth(0);
        int frameHeight = personSet.getFrameHeight(0);
        GGameIcon gGameIcon = new GGameIcon(new int[40]);
        gGameIcon.setBackground(personSet, 0, 3);
        gGameIcon.setData(GameSprite.cloneSprite(GameWorld.myPlayer.getPlayerSprite()), true);
        gGameIcon.setOffsetXY(0, -5);
        gGameIcon.setBounds(155, 4, frameWidth, frameHeight);
        GWindow gWindow2 = new GWindow(new int[40]);
        gWindow2.setData(new int[]{366503, 12839408}, null, 0);
        gWindow2.setBounds(0, 22, 232, 221);
        gWindow2.add(getLeftRightLabel());
        GTextArea textArea1 = getTextArea1();
        GTextArea textArea2 = getTextArea2();
        gWindow2.add(textArea1);
        gWindow2.add(textArea2);
        gWindow2.add(gGameIcon);
        gWindow.add(topLabel);
        gWindow.add(gWindow2);
        return gWindow;
    }

    public static GPixelLabel getTopLabel() {
        GPixelLabel gPixelLabel = new GPixelLabel(new int[40], 12);
        gPixelLabel.setBack(new int[]{15179, 6052417, 7581094}, attrSet1, 6, -1);
        gPixelLabel.setLineColorTable(new int[]{158577, 418463, 0, 0}, true);
        gPixelLabel.setBounds(0, 0, 232, 22);
        return gPixelLabel;
    }

    public static GWindow getLeftRightLabel() {
        GWindow gWindow = new GWindow(new int[40]);
        gWindow.setBounds(59, 200, 112, 19);
        gWindow.setHLayout(10, 1024);
        gWindow.setFirstFocus();
        GIcon gIcon = new GIcon(new int[40]);
        gIcon.setIconData(attrSet2, 2, 1, 3);
        gWindow.add(gIcon);
        GPixelLabel gPixelLabel = new GPixelLabel(new int[40], fontHeight);
        gPixelLabel.setData(currentPage + "/" + totalPage, 16777215, 0, 3);
        gWindow.add(gPixelLabel);
        GIcon gIcon2 = new GIcon(new int[40]);
        gIcon2.setIconData(attrSet2, 2, 0, 3);
        gWindow.add(gIcon2);
        return gWindow;
    }

    public static GTextArea getTextArea1() {
        GTextArea gTextArea = new GTextArea(new int[40]);
        gTextArea.setBounds(3, 3, 150, 79);
        gTextArea.setBorder(5, 5, 8, 8);
        gTextArea.setData(armInfo, 2180464, 20, true);
        gTextArea.setBack(new int[]{15267575, 743564, 3910094, 743564}, attrSet1, 4);
        return gTextArea;
    }

    public static GTextArea getTextArea2() {
        GTextArea gTextArea = new GTextArea(new int[40]);
        gTextArea.setBounds(3, 83, 226, 116);
        gTextArea.setBorder(5, 5, 8, 8);
        gTextArea.setLineColor(11842740);
        gTextArea.setData(armDetail, 2180464);
        gTextArea.setBack(new int[]{15267575, 743564, 3910094, 743564}, attrSet1, 4);
        return gTextArea;
    }

    public static GWindow getButtomGroup(String[] strArr) {
        int length = strArr.length / 3;
        if (strArr.length % 3 != 0) {
            length++;
        }
        GWindow gWindow = new GWindow(new int[40]);
        gWindow.setBounds(0, 0, UIDefine.TYPE_QQGAME, (length * 28) - 3);
        for (int i = 0; i < length; i++) {
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = (i * 3) + i2;
                if (i3 >= strArr.length) {
                    break;
                }
                GPixelLabel gPixelLabel = new GPixelLabel(new int[40], fontHeight);
                gPixelLabel.setData(strArr[i3], 16511170, 16777215, 3);
                gPixelLabel.setBack(new int[]{298160, UIHandler.EVENT_SETTING_MASTER_ACCEPT}, null, 0);
                gPixelLabel.setFocusColorTable(new int[]{8763666, UIHandler.EVENT_SETTING_MASTER_ACCEPT});
                gPixelLabel.setLineColorTable(new int[]{11203793, 48844, 303288, 13561768, 10544446, 9293086}, false);
                gPixelLabel.setBounds(i2 * 81, i * 28, 60, 25);
                gWindow.add(gPixelLabel);
            }
        }
        return gWindow;
    }
}
