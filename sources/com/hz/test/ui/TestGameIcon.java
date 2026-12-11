package com.hz.test.ui;

import com.hz.common.Utilities;
import com.hz.gui.GGameIcon;
import com.hz.gui.GLinePanel;
import com.hz.image.ImageSet;
import com.hz.main.GameWorld;
import com.hz.sprite.GameSprite;
import com.hz.ui.UIHandler;

/* JADX INFO: loaded from: classes2.dex */
public class TestGameIcon {
    public static void testCase1() throws Throwable {
        int frameWidth;
        int frameHeight;
        GLinePanel gLinePanel = new GLinePanel(new int[21]);
        gLinePanel.setBounds(10, 10, 200, 200);
        gLinePanel.setData(new int[]{2724528}, null, -1);
        ImageSet imageSetCreateImageSet = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 102);
        GGameIcon gGameIcon = new GGameIcon(new int[21]);
        GameSprite gameSpriteCloneSprite = GameSprite.cloneSprite(GameWorld.myPlayer.getPlayerSprite());
        if (imageSetCreateImageSet != null) {
            frameWidth = imageSetCreateImageSet.getFrameWidth(0);
            frameHeight = imageSetCreateImageSet.getFrameHeight(0);
        } else {
            frameWidth = 40;
            frameHeight = 60;
        }
        gGameIcon.setBounds(20, 20, frameWidth, frameHeight);
        gGameIcon.setData(gameSpriteCloneSprite, true);
        gGameIcon.setBackground(imageSetCreateImageSet, 0, 3);
        gGameIcon.setOffsetXY(0, -10);
        gLinePanel.add(gGameIcon);
        gLinePanel.layout();
        gLinePanel.setAbs();
        UIHandler.createUI(gLinePanel);
    }
}
