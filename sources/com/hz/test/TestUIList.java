package com.hz.test;

import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.gui.GContainer;
import com.hz.gui.GLabel;
import com.hz.gui.GLinePanel;
import com.hz.gui.GScrollBar;
import com.hz.gui.GWindow;
import com.hz.image.ImageSet;
import com.hz.main.GameCanvas;
import com.hz.main.GameView;
import com.hz.test.ui.TestArmCompareView;
import com.hz.test.ui.TestArmInfoView;
import com.hz.test.ui.TestArmView;
import com.hz.test.ui.TestCreatePerson;
import com.hz.test.ui.TestGIcon;
import com.hz.test.ui.TestGLabel;
import com.hz.test.ui.TestGameIcon;
import com.hz.test.ui.TestGamebar;
import com.hz.test.ui.TestGrid2Layout;
import com.hz.test.ui.TestImageNumber;
import com.hz.test.ui.TestList;
import com.hz.test.ui.TestList2;
import com.hz.test.ui.TestMenu;
import com.hz.test.ui.TestPersonInfo;
import com.hz.test.ui.TestRankList;
import com.hz.test.ui.TestShop;
import com.hz.test.ui.TestTextArea;
import com.hz.ui.UIHandler;
import com.hz.ui.UIListener;

/* JADX INFO: loaded from: classes2.dex */
public class TestUIList implements UIListener {
    public static final String[] TEST_CASE = {"TestList2", "TestRankList", "TestArmCompareView", "TestArmInfoView", "TestArmView", "TestCreatePerson", "TestPersonInfo", "TestMenu", "TestGrid2Layout", "TestTextArea", "testGLabel2", "TestList1", "TestShop1", "testGIcon", "TestPowerString", "TestImageNumber", "testGLabel1", "TestGameBar", "TestGameIcon"};
    public static ImageSet barSet;
    public static ImageSet cornerSet;
    public static int titleHeight;

    public void doLogic(String str) throws Throwable {
        if ("testGIcon".equals(str)) {
            TestGIcon.TestGIcon1();
            return;
        }
        if ("TestImageNumber".equals(str)) {
            TestImageNumber.TestGImageNumber();
            return;
        }
        if ("testGLabel1".equals(str)) {
            TestGLabel.TestGLabel1();
            return;
        }
        if ("testGLabel2".equals(str)) {
            TestGLabel.testGLabel2();
            return;
        }
        if ("TestShop1".equals(str)) {
            TestShop.TestShop1();
            return;
        }
        if ("TestGrid2Layout".equals(str)) {
            TestGrid2Layout.TestShop1();
            return;
        }
        if ("TestList1".equals(str)) {
            TestList.TestList1();
            return;
        }
        if ("TestList2".equals(str)) {
            TestList2.TestList();
            return;
        }
        if ("TestPowerString".equals(str)) {
            TestPowerString.testCase1();
            return;
        }
        if ("TestTextArea".equals(str)) {
            TestTextArea.TestTextArea2();
            return;
        }
        if ("TestMenu".equals(str)) {
            TestMenu.testCase1_2();
            return;
        }
        if ("TestPersonInfo".equals(str)) {
            TestPersonInfo.TestPersonInfo1();
            return;
        }
        if ("TestGameIcon".equals(str)) {
            TestGameIcon.testCase1();
            return;
        }
        if ("TestGameBar".equals(str)) {
            TestGamebar.testCase1();
            return;
        }
        if ("TestCreatePerson".equals(str)) {
            TestCreatePerson.TestCreatePerson1();
            return;
        }
        if ("TestArmView".equals(str)) {
            TestArmView.TestArmView1();
            return;
        }
        if ("TestArmInfoView".equals(str)) {
            TestArmInfoView.TestArmInfoView1();
        } else if ("TestArmCompareView".equals(str)) {
            TestArmCompareView.TestArmCompareView1();
        } else if ("TestRankList".equals(str)) {
            TestRankList.TestList();
        }
    }

    public static GContainer getUI(String str, String[] strArr) {
        cornerSet = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 100);
        barSet = ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 103);
        GLinePanel gLinePanel = new GLinePanel(new int[21]);
        gLinePanel.setBounds(0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
        gLinePanel.setMinSize(gLinePanel.getW(), gLinePanel.getH());
        gLinePanel.setMaxSize(gLinePanel.getW(), gLinePanel.getH());
        gLinePanel.setVLayout(0, 512);
        GLabel gLabel = new GLabel(new int[21]);
        gLabel.setData(str, 16442308, -1, 3);
        gLabel.setBack(new int[]{5935, 6052417, 7581094}, cornerSet, 6, -1);
        gLabel.setMinSize(GameCanvas.SCREEN_WIDTH, Utilities.FONT.getHeight() + 6);
        titleHeight = gLabel.getMinH();
        gLinePanel.add(gLabel);
        gLinePanel.add(getListWindow(strArr));
        gLinePanel.layout();
        gLinePanel.setAbs();
        return gLinePanel;
    }

    private static final GWindow getListWindow(String[] strArr) {
        int[] iArr = new int[40];
        iArr[19] = 9998;
        GWindow gWindow = new GWindow(iArr);
        gWindow.setVLayout(0, 0);
        gWindow.setData(new int[]{15267575, 743564, 3910094, 743564}, cornerSet, 4);
        gWindow.setBounds(0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT - titleHeight);
        int i = GameView.BAR_WIDTH;
        gWindow.addScrollBar(GScrollBar.getScrollBar(0, 2, 0, 1));
        gWindow.setBorder(6, 3, 3, 3);
        int w = (gWindow.getW() - 6) - i;
        System.out.println("getPanelWidth =" + w + ",window.getW()=" + gWindow.getW());
        gWindow.setMinSize(gWindow.getW(), gWindow.getH());
        gWindow.setMaxSize(gWindow.getW(), gWindow.getH());
        int[] iArr2 = {w};
        for (int i2 = 0; i2 < strArr.length; i2++) {
            GLinePanel linePanel = getLinePanel(new String[]{strArr[i2]}, iArr2, false, w);
            linePanel.setGWidgetSetting(128, true);
            linePanel.setGWidgetSetting(32, true);
            gWindow.add(linePanel);
        }
        gWindow.setFirstFocus();
        return gWindow;
    }

    private static final GLinePanel getLinePanel(String[] strArr, int[] iArr, boolean z, int i) {
        GLinePanel gLinePanel = new GLinePanel(new int[21]);
        gLinePanel.setData(null, null, 0);
        gLinePanel.setHLayout(0, 1024);
        gLinePanel.setUnderLineColor(9342606);
        gLinePanel.setMinWidth(i);
        gLinePanel.setMaxWidth(i);
        gLinePanel.setBorder(0, 0, 5, 0);
        gLinePanel.setFocusColorTable(new int[]{11128305});
        for (int i2 = 0; i2 < strArr.length; i2++) {
            GLabel gLabel = new GLabel(new int[21]);
            gLabel.setData(strArr[i2], 2180464, 2180464, 6);
            gLabel.setMinSize(iArr[i2], Utilities.FONT.getHeight() + 4);
            gLinePanel.add(gLabel);
        }
        return gLinePanel;
    }

    @Override // com.hz.ui.UIListener
    public void processLayerAction(UIHandler uIHandler, int i) throws Throwable {
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_DEBUG_LIST_WINDOW);
        if (gWindowByEventType == null) {
            return;
        }
        int i2 = gWindowByEventType.focusIndex;
        if (i2 >= 0) {
            String[] strArr = TEST_CASE;
            if (i2 < strArr.length) {
                doLogic(strArr[i2]);
                return;
            }
        }
        Tool.debug("TestUIList.processLayerAction() out of size,index = " + i2);
    }

    @Override // com.hz.ui.UIListener
    public void processLayerClose(UIHandler uIHandler) {
        if (uIHandler == null) {
            return;
        }
        uIHandler.close();
    }
}
