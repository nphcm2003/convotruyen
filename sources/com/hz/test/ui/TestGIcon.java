package com.hz.test.ui;

import com.hz.common.Utilities;
import com.hz.gui.GContainer;
import com.hz.gui.GIcon;
import com.hz.image.ImageSet;
import com.hz.main.GameView;
import com.hz.main.GameWorld;
import com.hz.ui.UIHandler;

/* JADX INFO: loaded from: classes2.dex */
public class TestGIcon {
    public static void TestGIcon1() throws Throwable {
        setIconGroup(30, 10, 2, 8, 3, GameWorld.GAME_ID, new short[]{0, 1, 2, 3, 4, 0, 1, 2, 3, 4, 0, 1, 2, 3, 4, 0}, GameView.IMG_SET_NUMBER, new short[]{3, 11, 22, 3, 4, 1, 1, 2, 3, 4, 6, 1, 2, 3, 4, 10}, 0, 0, new int[]{0, 1193046, 2319683, 8947848});
    }

    public static void setIconGroup(int i, int i2, int i3, int i4, int i5, short s, short[] sArr, short s2, short[] sArr2, int i6, int i7, int[] iArr) throws Throwable {
        int i8 = 40;
        GContainer gContainer = new GContainer(new int[40]);
        ImageSet imageSetCreateImageSet = ImageSet.createImageSet(Utilities.PATH_COMMON, s);
        ImageSet imageSetCreateImageSet2 = ImageSet.createImageSet(Utilities.PATH_COMMON, s2);
        int i9 = 0;
        while (i9 < i3) {
            int i10 = 0;
            while (i10 < i4) {
                int[] iArr2 = new int[i8];
                iArr2[2] = i + ((i5 + imageSetCreateImageSet.getFrameWidth(0)) * i10);
                iArr2[3] = i2 + ((i5 + imageSetCreateImageSet.getFrameHeight(0)) * i9);
                iArr2[4] = imageSetCreateImageSet.getFrameWidth(0) + 2;
                iArr2[5] = imageSetCreateImageSet.getFrameHeight(0) + 2;
                GIcon gIcon = new GIcon(iArr2);
                gIcon.setBack(iArr, null, 0);
                int i11 = i10 + (i9 * i4);
                gIcon.setIconData(imageSetCreateImageSet, sArr[i11], 0, 3);
                gIcon.setNumberData(imageSetCreateImageSet2, 0, 0, 0, 0);
                gIcon.setNumber(sArr2[i11]);
                gIcon.setPos(iArr2[2], iArr2[3]);
                if (i9 == 1) {
                    gIcon.setMask(true, -1895825408);
                }
                gContainer.add(gIcon);
                i10++;
                i8 = 40;
            }
            i9++;
            i8 = 40;
        }
        UIHandler.createUI(gContainer);
    }
}
