package com.hz.test.ui;

import com.hz.common.Utilities;
import com.hz.gui.GContainer;
import com.hz.gui.GIcon;
import com.hz.image.ImageSet;
import com.hz.main.GameView;
import com.hz.main.GameWorld;
import com.hz.ui.UIHandler;

/* JADX INFO: loaded from: classes2.dex */
public class TestGIconLayout {
    public static int LAYOUTTYPE;

    public static void testGLabel1() throws Throwable {
        ImageSet imageSetCreateImageSet = ImageSet.createImageSet(Utilities.PATH_COMMON, GameWorld.GAME_ID);
        ImageSet imageSetCreateImageSet2 = ImageSet.createImageSet(Utilities.PATH_COMMON, GameView.IMG_SET_NUMBER);
        GIcon[] gIconArr = new GIcon[60];
        int i = 0;
        while (i < 60) {
            int[] iArr = new int[80];
            iArr[4] = 20;
            iArr[5] = 20;
            GIcon gIcon = new GIcon(iArr);
            gIcon.setBack(new int[]{0, 1193046, 2319683, 8947848}, null, 0);
            gIcon.setIconData(imageSetCreateImageSet, 1, 0, 3);
            gIcon.setNumberData(imageSetCreateImageSet2, 0, 0, 0, 0);
            int i2 = i + 1;
            gIcon.setNumber(i2);
            gIconArr[i] = gIcon;
            i = i2;
        }
        int[] iArr2 = new int[40];
        iArr2[2] = 20;
        iArr2[3] = 20;
        iArr2[4] = 200;
        iArr2[5] = 160;
        GContainer gContainer = new GContainer(iArr2);
        gContainer.setLayoutMode(4, 0, 2, 0, 4, 10);
        for (int i3 = 0; i3 < 60; i3++) {
            gContainer.add(gIconArr[i3]);
        }
        gContainer.layout();
        gContainer.setAbs();
        UIHandler.createUI(gContainer);
    }
}
