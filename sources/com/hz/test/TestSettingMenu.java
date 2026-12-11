package com.hz.test;

import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.gui.GLabel;
import com.hz.gui.GWidget;
import com.hz.gui.GWindow;
import com.hz.main.GameText;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.ui.UIHandler;
import com.hz.ui.UIListener;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class TestSettingMenu implements UIListener {
    int[] choiceIdx;
    int oldSetting;
    private static final int[][] settingValueList = {new int[]{0, 1}, new int[]{0, 4, 2}};
    private static final String[][] settingTextList = {new String[]{"对方邀请你入队 [手动]", "对方邀请你入队 [自动拒绝]"}, new String[]{"对方申请入队[手动]", "对方申请入队[自动拒绝]", "对方申请入队[自动接受]"}};

    private String getText(int i) {
        return settingTextList[i][this.choiceIdx[i]];
    }

    public static void initUI() {
        TestSettingMenu testSettingMenu = new TestSettingMenu();
        testSettingMenu.choiceIdx = new int[settingValueList.length];
        testSettingMenu.oldSetting = GameWorld.myPlayer.getSetting();
        Vector vector = new Vector();
        int i = 0;
        while (true) {
            int[][] iArr = settingValueList;
            if (i < iArr.length) {
                int[] iArr2 = iArr[i];
                for (int i2 = 0; i2 < iArr2.length; i2++) {
                    if (GameWorld.myPlayer.isSettingBit(iArr2[i2])) {
                        testSettingMenu.choiceIdx[i] = i2;
                        break;
                    }
                }
                vector.addElement(testSettingMenu.getText(i));
                i++;
            } else {
                vector.addElement(GameText.getText(23));
                String[] strArr = new String[vector.size()];
                vector.copyInto(strArr);
                UIHandler.createChoiceMenu2(strArr, null, Utilities.getMenuWidth(strArr) + 10, testSettingMenu, (short) 0, null);
                return;
            }
        }
    }

    @Override // com.hz.ui.UIListener
    public void processLayerAction(UIHandler uIHandler, int i) {
        GWindow gWindowByEventType;
        GWidget gWidget;
        if (uIHandler == null || (gWindowByEventType = uIHandler.getGWindowByEventType(2)) == null || (gWidget = gWindowByEventType.focusWidget) == null || !(gWidget instanceof GLabel) || i != 0) {
            return;
        }
        GLabel gLabel = (GLabel) gWidget;
        if (gLabel.getObj() == null) {
            return;
        }
        if (GameText.getText(23).equals((String) gLabel.getObj())) {
            Tool.debug("=====Update Setting ====");
            infoSetting(GameWorld.myPlayer.getSetting());
            uIHandler.close();
            MsgHandler.waitForRequest(MsgHandler.createChangeSettingMessgae(GameWorld.myPlayer.getSetting()));
            return;
        }
        if (gWindowByEventType.focusIndex != gWindowByEventType.oldFocusIndex) {
            return;
        }
        int[] iArr = this.choiceIdx;
        int i2 = gWindowByEventType.focusIndex;
        iArr[i2] = iArr[i2] + 1;
        int i3 = 0;
        if (this.choiceIdx[gWindowByEventType.focusIndex] >= settingValueList[gWindowByEventType.focusIndex].length) {
            this.choiceIdx[gWindowByEventType.focusIndex] = 0;
        }
        gLabel.setText(getText(gWindowByEventType.focusIndex));
        while (true) {
            int[][] iArr2 = settingValueList;
            if (i3 < iArr2[gWindowByEventType.focusIndex].length) {
                GameWorld.myPlayer.clearSettingBit(iArr2[gWindowByEventType.focusIndex][i3]);
                i3++;
            } else {
                GameWorld.myPlayer.setSettingBit(iArr2[gWindowByEventType.focusIndex][this.choiceIdx[gWindowByEventType.focusIndex]]);
                return;
            }
        }
    }

    @Override // com.hz.ui.UIListener
    public void processLayerClose(UIHandler uIHandler) {
        if (uIHandler == null) {
            return;
        }
        uIHandler.close();
        GameWorld.myPlayer.setSetting(this.oldSetting);
        Tool.debug("Setting UI Close!!!!!!!!!!!!");
        Tool.debug("=====player Setting ====");
        infoSetting(GameWorld.myPlayer.getSetting());
    }

    public static final void infoSetting(int i) {
        for (int i2 = 0; i2 < settingValueList.length; i2++) {
            int i3 = 0;
            while (true) {
                int[] iArr = settingValueList[i2];
                if (i3 < iArr.length) {
                    if ((iArr[i3] & i) != 0) {
                        Tool.debug("  -> " + settingTextList[i2][i3]);
                    }
                    i3++;
                }
            }
        }
    }
}
