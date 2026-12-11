package com.hz.test.ui;

import com.hz.common.Utilities;
import com.hz.gui.GGameBar;
import com.hz.gui.GGameIcon;
import com.hz.gui.GIcon;
import com.hz.gui.GLabel;
import com.hz.gui.GLinePanel;
import com.hz.gui.GPixelLabel;
import com.hz.gui.GWindow;
import com.hz.image.ImageSet;
import com.hz.main.GameCanvas;
import com.hz.main.GameText;
import com.hz.main.GameWorld;
import com.hz.sprite.GameSprite;
import com.hz.test.TestWorldMenu;
import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes2.dex */
public class TestPersonInfo {
    static int WINDOW_HEIGHT = 320;
    static int WINDOW_WIDTH = 240;
    static ImageSet attrSet1;
    static ImageSet attrSet2;
    static ImageSet hpWordSet;
    static ImageSet imageSet;
    static String[] name = {"力量", "体质", "敏捷", "感知", "智力"};
    static String[] labelName = {"种族", "职业", "国家", "官阶"};
    public static String[] labelValue = {"东方", "侠客", "大汉帝国", "国王"};
    static int[][] LABELXY = {new int[]{78, 73}, new int[]{154, 73}, new int[]{4, 94}, new int[]{154, 94}};
    static int[][] LABEL2WH = {new int[]{33, 17}, new int[]{33, 17}, new int[]{107, 17}, new int[]{33, 17}};
    static String midLabelName = "可分配属性点";
    static String midLabelValue = "85";
    static int[] midLabelXY = {3, 166};
    static int[] midLabelWH = {GameText.TI_INTO_ACTIVITY_MAP, 17};
    static int[] attrCount = {0, 1, 11, 29, 12};
    static int[] countUP = {20, 21, 22, 22, 11};
    static int fontHeight = 12;
    static int[][] barPos = {new int[]{110, 14, 114, 11}, new int[]{110, 36, 114, 11}, new int[]{110, 58, 114, 11}};
    static int[][] barFgColor = {new int[]{16034403, 15729154, 12262673}, new int[]{6673399, 156144, 607647}, new int[]{14218339, 15771650, 11303949}};
    static int[][] barBgColor = {new int[]{4380636, 13900, UIDefine.EVENT_ONLINE_REWARD_RECEIVE}, new int[]{4380636, 13900, UIDefine.EVENT_ONLINE_REWARD_RECEIVE}, new int[]{4380636, 13900, UIDefine.EVENT_ONLINE_REWARD_RECEIVE}};
    static int[] InfoValue = {178, 160, 78};
    static int[] InfoValueTotal = {190, 190, 90};
    static int[][] HPValuePos = {new int[]{132, 3, 66, 12}, new int[]{132, 25, 66, 12}, new int[]{132, 47, 66, 12}};
    static String topLabelText = "莫林 等级34 (ID:32425)";
    static int[][] topIconxy = {new int[]{81, 13}, new int[]{81, 35}, new int[]{81, 57}};

    public static void TestPersonInfo1() {
        attrSet1 = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 100);
        attrSet2 = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 101);
        hpWordSet = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 104);
        imageSet = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 102);
        GLinePanel gLinePanel = new GLinePanel(new int[40]);
        int i = (GameCanvas.SCREEN_WIDTH - WINDOW_WIDTH) / 2;
        int i2 = GameCanvas.SCREEN_HEIGHT;
        int i3 = WINDOW_HEIGHT;
        gLinePanel.setBounds(i, (i2 - i3) / 2, WINDOW_WIDTH, i3);
        gLinePanel.setData(new int[]{2254459, 0, 13034923}, null, 0);
        GWindow personInfoPanel = getPersonInfoPanel();
        personInfoPanel.setPos(4, 50);
        GWindow attrUPPanel = getAttrUPPanel();
        attrUPPanel.setPos(2, 183);
        GLabel topLabel = getTopLabel();
        topLabel.setPos(0, 0);
        GPixelLabel gPixelLabel = new GPixelLabel(new int[40], fontHeight);
        gPixelLabel.setData("确定", 16777215, 0, 3);
        gPixelLabel.setBorderColor(18567);
        gPixelLabel.setBackground(attrSet1, 0, 0, 3);
        int frameWidth = attrSet1.getFrameWidth(0);
        int frameHeight = attrSet1.getFrameHeight(0);
        gPixelLabel.setBounds(0, WINDOW_HEIGHT - frameHeight, frameWidth, frameHeight);
        GPixelLabel gPixelLabel2 = new GPixelLabel(new int[40], fontHeight);
        gPixelLabel2.setData(TestWorldMenu.TEXT_BACK, 16777215, 0, 3);
        gPixelLabel2.setBorderColor(18567);
        gPixelLabel2.setBackground(attrSet1, 0, 0, 3);
        gPixelLabel2.setBounds(WINDOW_WIDTH - frameWidth, WINDOW_HEIGHT - frameHeight, frameWidth, frameHeight);
        gLinePanel.add(gPixelLabel);
        gLinePanel.add(gPixelLabel2);
        int[] iArr = midLabelXY;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int[] iArr2 = midLabelWH;
        GPixelLabel[] gLabelGroup = getGLabelGroup(i4, i5, iArr2[0], iArr2[1], midLabelName, midLabelValue, fontHeight);
        GWindow topLabelGroup = getTopLabelGroup();
        gLinePanel.add(topLabel);
        gLinePanel.add(topLabelGroup);
        gLinePanel.add(personInfoPanel);
        gLinePanel.add(gLabelGroup[0]);
        gLinePanel.add(gLabelGroup[1]);
        gLinePanel.add(attrUPPanel);
        gLinePanel.layout();
        gLinePanel.setAbs();
        UIHandler.createUI(gLinePanel);
    }

    public static GLabel getTopLabel() {
        GLabel gLabel = new GLabel(new int[40]);
        gLabel.setData(topLabelText, 16442308, 0, 3);
        gLabel.setBack(new int[]{15179, 6052417, 7581094}, attrSet1, 6, -1);
        gLabel.setLineColorTable(new int[]{158577, 418463, 0, 0}, false);
        gLabel.setBounds(0, 0, WINDOW_WIDTH, 24);
        return gLabel;
    }

    public static GWindow getTopLabelGroup() {
        GWindow gWindow = new GWindow(new int[40]);
        gWindow.setFirstFocus();
        String[] strArr = {"基本", "属性", "技能", "社会", "称号", "照片"};
        GPixelLabel[] gPixelLabelArr = new GPixelLabel[6];
        for (int i = 0; i < 6; i++) {
            GPixelLabel gPixelLabel = new GPixelLabel(new int[40], fontHeight);
            gPixelLabelArr[i] = gPixelLabel;
            gPixelLabel.setBackground(attrSet1, 2, 1, 33);
            gPixelLabelArr[i].setData(strArr[i], 16442308, 16777215, 3);
            gPixelLabelArr[i].setOffsetXY(0, 3);
            gPixelLabelArr[i].setBounds((i * 38) + 4, 27, 37, 25);
            gWindow.add(gPixelLabelArr[i]);
        }
        return gWindow;
    }

    public static GWindow getAttrUPPanel() {
        int i = 40;
        GWindow gWindow = new GWindow(new int[40]);
        gWindow.setData(new int[]{7388346, 743564, 3910094, 743564}, attrSet1, 4);
        gWindow.SetNeedLayout(true);
        gWindow.setBounds(0, 0, 236, 116);
        gWindow.setFirstFocus();
        GIcon[] gIconArr = new GIcon[5];
        GIcon[] gIconArr2 = new GIcon[5];
        int i2 = 0;
        while (i2 < name.length) {
            GLinePanel gLinePanel = new GLinePanel(new int[i]);
            if (i2 % 2 == 0) {
                gLinePanel.setData(new int[]{12707570, 12707570}, null, 0);
            }
            gLinePanel.setBounds(8, (i2 * 21) + 6, UIDefine.TYPE_LOGIN_WAIT, 21);
            gLinePanel.setFocusColorTable(new int[]{15064198, 11569988, 12707570});
            GPixelLabel gPixelLabel = new GPixelLabel(new int[i], fontHeight);
            gPixelLabel.setData(name[i2], 2180464, 0, 3);
            int length = name[i2].length();
            int i3 = fontHeight;
            gPixelLabel.setBounds(8, 5, length * i3, i3);
            String str = attrCount[i2] + "(" + countUP[i2] + ")";
            GPixelLabel gPixelLabel2 = new GPixelLabel(new int[i], fontHeight);
            gPixelLabel2.setData(str, 2180464, 0, 6);
            int length2 = str.length();
            int i4 = fontHeight;
            gPixelLabel2.setBounds(93, 5, length2 * i4, i4);
            GIcon gIcon = new GIcon(new int[21]);
            gIconArr[i2] = gIcon;
            gIcon.setIconData(attrSet2, 0, 0, 3);
            gIconArr[i2].setBounds(49, 0, 28, 21);
            GIcon gIcon2 = new GIcon(new int[21]);
            gIconArr2[i2] = gIcon2;
            gIcon2.setIconData(attrSet2, 1, 0, 3);
            gIconArr2[i2].setBounds(154, 0, 28, 21);
            gLinePanel.add(gPixelLabel);
            gLinePanel.add(gIconArr[i2]);
            gLinePanel.add(gPixelLabel2);
            gLinePanel.add(gIconArr2[i2]);
            gWindow.add(gLinePanel);
            i2++;
            i = 40;
        }
        return gWindow;
    }

    public static GWindow getPersonInfoPanel() {
        int frameHeight;
        int frameWidth = 40;
        GWindow gWindow = new GWindow(new int[40]);
        gWindow.setData(new int[]{2658992, UIHandler.EVENT_SETTING_MASTER_ACCEPT}, null, 0);
        gWindow.SetNeedLayout(true);
        gWindow.setBounds(0, 0, 232, 115);
        int length = topIconxy.length;
        GIcon[] gIconArr = new GIcon[length];
        for (int i = 0; i < length; i++) {
            GIcon gIcon = new GIcon(new int[40]);
            gIconArr[i] = gIcon;
            gIcon.setIconData(hpWordSet, i, 0, 3);
            GIcon gIcon2 = gIconArr[i];
            int[] iArr = topIconxy[i];
            gIcon2.setPos(iArr[0], iArr[1]);
            gWindow.add(gIconArr[i]);
        }
        GGameBar[] gGameBarArr = new GGameBar[3];
        for (int i2 = 0; i2 < 3; i2++) {
            GGameBar gGameBar = new GGameBar(new int[40]);
            gGameBarArr[i2] = gGameBar;
            int[] iArr2 = barBgColor[i2];
            gGameBar.setBgColor(iArr2[0], iArr2[1], iArr2[2]);
            GGameBar gGameBar2 = gGameBarArr[i2];
            int[] iArr3 = barFgColor[i2];
            gGameBar2.setFgColor(iArr3[0], iArr3[1], iArr3[2]);
            GGameBar gGameBar3 = gGameBarArr[i2];
            int[] iArr4 = barPos[i2];
            gGameBar3.setBounds(iArr4[0], iArr4[1], iArr4[2], iArr4[3]);
            gGameBarArr[i2].setValue(InfoValueTotal[i2], InfoValue[i2]);
            gWindow.add(gGameBarArr[i2]);
        }
        GPixelLabel[] gPixelLabelArr = new GPixelLabel[3];
        for (int i3 = 0; i3 < 3; i3++) {
            GPixelLabel gPixelLabel = new GPixelLabel(new int[40], fontHeight);
            gPixelLabelArr[i3] = gPixelLabel;
            gPixelLabel.setData("" + InfoValue[i3] + "/" + InfoValueTotal[i3], 16777215, 0, 3);
            GPixelLabel gPixelLabel2 = gPixelLabelArr[i3];
            int[] iArr5 = HPValuePos[i3];
            gPixelLabel2.setBounds(iArr5[0], iArr5[1], iArr5[2], iArr5[3]);
            gWindow.add(gPixelLabelArr[i3]);
        }
        GGameIcon gGameIcon = new GGameIcon(new int[21]);
        GameSprite gameSpriteCloneSprite = GameSprite.cloneSprite(GameWorld.myPlayer.getPlayerSprite());
        ImageSet imageSet2 = imageSet;
        if (imageSet2 != null) {
            frameWidth = imageSet2.getFrameWidth(0);
            frameHeight = imageSet.getFrameHeight(0);
        } else {
            frameHeight = 60;
        }
        gGameIcon.setBounds(4, 11, frameWidth, frameHeight);
        gGameIcon.setData(gameSpriteCloneSprite, true);
        gGameIcon.setBackground(imageSet, 0, 3);
        gGameIcon.setOffsetXY(0, -5);
        gWindow.add(gGameIcon);
        GPixelLabel[][] gPixelLabelArr2 = (GPixelLabel[][]) Array.newInstance((Class<?>) GPixelLabel.class, labelName.length, 2);
        for (int i4 = 0; i4 < gPixelLabelArr2.length; i4++) {
            int[] iArr6 = LABELXY[i4];
            int i5 = iArr6[0];
            int i6 = iArr6[1];
            int[] iArr7 = LABEL2WH[i4];
            gPixelLabelArr2[i4] = getGLabelGroup(i5, i6, iArr7[0], iArr7[1], labelName[i4], labelValue[i4], fontHeight);
            int i7 = 0;
            while (true) {
                GPixelLabel[] gPixelLabelArr3 = gPixelLabelArr2[i4];
                if (i7 < gPixelLabelArr3.length) {
                    gWindow.add(gPixelLabelArr3[i7]);
                    i7++;
                }
            }
        }
        return gWindow;
    }

    public static GPixelLabel[] getGLabelGroup(int i, int i2, int i3, int i4, String str, String str2, int i5) {
        GPixelLabel gPixelLabel = new GPixelLabel(new int[40], i5);
        gPixelLabel.setData(str, 16442308, 0, 3);
        gPixelLabelArr[0].setBorderColor(4399376);
        gPixelLabelArr[0].setBack(new int[]{8073988, 2298368}, attrSet1, 3);
        gPixelLabelArr[0].setLineColorTable(new int[]{15046219, 10243608, 10243608, 10243608, 10243608, 10243608}, false);
        gPixelLabelArr[0].setBounds(i, i2, (str.length() * i5) + 16, i4);
        GPixelLabel gPixelLabel2 = new GPixelLabel(new int[40], i5);
        GPixelLabel[] gPixelLabelArr = {gPixelLabel, gPixelLabel2};
        gPixelLabel2.setData(str2, 16442308, 0, 3);
        gPixelLabelArr[1].setBack(new int[]{3629948, 6986706, 3629948}, null, 0);
        gPixelLabelArr[1].setBounds(i + gPixelLabelArr[0].getW(), i2, i3, i4);
        return gPixelLabelArr;
    }
}
