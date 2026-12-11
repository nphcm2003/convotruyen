package com.hz.test.ui;

import com.hz.common.Utilities;
import com.hz.gui.GGameIcon;
import com.hz.gui.GLabel;
import com.hz.gui.GLinePanel;
import com.hz.gui.GPixelLabel;
import com.hz.gui.GTextArea;
import com.hz.gui.GWindow;
import com.hz.image.ImageSet;
import com.hz.main.GameCanvas;
import com.hz.main.GameWorld;
import com.hz.sprite.GameSprite;
import com.hz.ui.UIHandler;

/* JADX INFO: loaded from: classes2.dex */
public class TestCreatePerson {
    static int WINDOW_HEIGHT = 320;
    static int WINDOW_WIDTH = 240;
    static ImageSet attrSet1 = null;
    static int labelUnSelectXY = 13;
    static ImageSet personSet;
    static int[][][] labelSelectXY = {new int[][]{new int[]{56, 0, 55, 21}, new int[]{138, 0, 55, 21}}, new int[][]{new int[]{56, 0, 55, 21}, new int[]{138, 0, 55, 21}}, new int[][]{new int[]{56, 0, 55, 21}, new int[]{138, 0, 55, 21}}, new int[][]{new int[]{34, 0, 55, 21}, new int[]{92, 0, 55, 21}, new int[]{150, 0, 55, 21}}, new int[][]{new int[]{40, 0, 160, 21}}};
    static String[] labelUnSelectName = {"性别:", "种族:", "职业:"};
    static String[][] labelSelectName = {new String[]{"男", "女"}, new String[]{"东方", "西方"}, new String[]{"战士", "巫师"}, new String[]{"造型1", "造型2", "造型3"}, new String[]{"创建角色"}};
    static int[] labelUnSelectColor = {12251643, 1856624};
    static int[] labelSelectColor = {16777215, 2508192};
    static int[] labelSelectColor2 = {16442308, 19200};
    static int[][] labelPanel = {new int[]{0, 6}, new int[]{0, 29}, new int[]{0, 52}, new int[]{0, 75}, new int[]{0, 98}};
    static String textAreaWord = "非打死了科技发达送，都发生非过热阿嘎，范德萨分刚的健康的房间卡克莱德曼，发生过，范德萨分健康。";

    public static void TestCreatePerson1() {
        attrSet1 = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 100);
        personSet = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 105);
        GLinePanel gLinePanel = new GLinePanel(new int[40]);
        int i = (GameCanvas.SCREEN_WIDTH - WINDOW_WIDTH) / 2;
        int i2 = GameCanvas.SCREEN_HEIGHT;
        int i3 = WINDOW_HEIGHT;
        gLinePanel.setBounds(i, (i2 - i3) / 2, WINDOW_WIDTH, i3);
        GLinePanel window1 = getWindow1();
        GLinePanel window2 = getWindow2();
        GLabel topLabel = getTopLabel();
        GTextArea window3 = getWindow3();
        gLinePanel.add(window1);
        gLinePanel.add(window2);
        gLinePanel.add(topLabel);
        gLinePanel.add(window3);
        gLinePanel.layout();
        gLinePanel.setAbs();
        UIHandler.createUI(gLinePanel);
    }

    public static GLabel getTopLabel() {
        GPixelLabel gPixelLabel = new GPixelLabel(new int[40], 12);
        gPixelLabel.setData("创建人物", 16777215, 0, 3);
        gPixelLabel.setBack(new int[]{15179, 6052417, 7581094}, attrSet1, 6, -1);
        gPixelLabel.setBorderColor(5935);
        gPixelLabel.setLineColorTable(new int[]{158577, 418463, 0, 0}, false);
        gPixelLabel.setBounds(0, 0, WINDOW_WIDTH, 24);
        return gPixelLabel;
    }

    public static GLinePanel getWindow1() {
        GLinePanel gLinePanel = new GLinePanel(new int[40]);
        gLinePanel.SetNeedLayout(true);
        gLinePanel.setData(new int[]{6666160, 6666160}, null, 0);
        gLinePanel.setBounds(0, 24, WINDOW_WIDTH, 106);
        int frameWidth = personSet.getFrameWidth(0);
        int frameHeight = personSet.getFrameHeight(0);
        int w = (gLinePanel.getW() - frameWidth) / 2;
        int h = (gLinePanel.getH() - frameHeight) / 2;
        GGameIcon gGameIcon = new GGameIcon(new int[40]);
        gGameIcon.setBackground(personSet, 0, 3);
        gGameIcon.setData(GameSprite.cloneSprite(GameWorld.myPlayer.getPlayerSprite()), true);
        gGameIcon.setOffsetXY(0, -20);
        gGameIcon.setBounds(w, h, frameWidth, frameHeight);
        gLinePanel.add(gGameIcon);
        return gLinePanel;
    }

    public static GLinePanel getWindow2() {
        GLinePanel gLinePanel = new GLinePanel(new int[40]);
        gLinePanel.setData(new int[]{2658992, 12047734, 0}, null, 0);
        gLinePanel.setBounds(0, 130, WINDOW_WIDTH, 122);
        gLinePanel.SetNeedLayout(true);
        int length = labelPanel.length;
        GWindow[] gWindowArr = new GWindow[length];
        for (int i = 0; i < length; i++) {
            GWindow gWindow = new GWindow(new int[40]);
            gWindowArr[i] = gWindow;
            int[] iArr = labelPanel[i];
            gWindow.setBounds(iArr[0], iArr[1], WINDOW_WIDTH, 21);
            gLinePanel.add(gWindowArr[i]);
        }
        for (int i2 = 0; i2 < labelUnSelectName.length; i2++) {
            GPixelLabel gPixelLabel = new GPixelLabel(new int[40], 12);
            gPixelLabel.setData(labelUnSelectName[i2], 12251643, 0, 3);
            gPixelLabel.setBorderColor(1856624);
            int i3 = labelUnSelectXY;
            int[] iArr2 = labelSelectXY[i2][0];
            gPixelLabel.setBounds(i3, 0, iArr2[2], iArr2[3]);
            gWindowArr[i2].add(gPixelLabel);
        }
        for (int i4 = 0; i4 < labelSelectName.length; i4++) {
            for (int i5 = 0; i5 < labelSelectName[i4].length; i5++) {
                GPixelLabel gPixelLabel2 = new GPixelLabel(new int[40], 12);
                gPixelLabel2.setBack(new int[]{27012, 1067624, 10604272, 1067624}, attrSet1, 9);
                gPixelLabel2.setLineColorTable(new int[]{10809855, 298403, 298403, 16774302, 13869056, 13869056}, false);
                gPixelLabel2.setFocusColorTable(new int[]{8294400, 1067624, 10604272, 1067624});
                gPixelLabel2.setData(labelSelectName[i4][i5], labelSelectColor[0], labelSelectColor2[0], 3);
                gPixelLabel2.setBorderColor(labelSelectColor[1]);
                int[] iArr3 = labelSelectXY[i4][i5];
                gPixelLabel2.setBounds(iArr3[0], iArr3[1], iArr3[2], iArr3[3]);
                gWindowArr[i4].setFirstFocus();
                gWindowArr[i4].add(gPixelLabel2);
            }
        }
        return gLinePanel;
    }

    public static GTextArea getWindow3() {
        GTextArea gTextArea = new GTextArea(new int[40]);
        gTextArea.SetNeedLayout(true);
        gTextArea.setBounds(0, 252, WINDOW_WIDTH, 68);
        gTextArea.setBack(new int[]{15267575, 743564, 3910094, 743564}, attrSet1, 4);
        gTextArea.setBorder(5, 5, 16, 16);
        gTextArea.setData(textAreaWord, 2180464);
        return gTextArea;
    }
}
