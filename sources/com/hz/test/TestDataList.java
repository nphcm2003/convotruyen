package com.hz.test;

import com.hz.common.Tool;
import com.hz.gui.GWindow;
import com.hz.test.core.TestElxDataList;
import com.hz.ui.UIHandler;
import com.hz.ui.UIListener;

/* JADX INFO: loaded from: classes2.dex */
public class TestDataList implements UIListener {
    public static final String[] TEST_CASE = {"TestPlayerList", "TestItemList", "TestSkillList", "TestMonsterList", "TestMonsterAIList", "TestMonsterGroupList"};

    public void doLogic(String str) {
        if ("TestItemList".equals(str)) {
            TestElxDataList testElxDataList = new TestElxDataList((byte) 1);
            UIHandler.createUI(testElxDataList).setListener(testElxDataList);
            return;
        }
        if ("TestSkillList".equals(str)) {
            TestElxDataList testElxDataList2 = new TestElxDataList((byte) 2);
            UIHandler.createUI(testElxDataList2).setListener(testElxDataList2);
            return;
        }
        if ("TestMonsterList".equals(str)) {
            TestElxDataList testElxDataList3 = new TestElxDataList((byte) 3);
            UIHandler.createUI(testElxDataList3).setListener(testElxDataList3);
            return;
        }
        if ("TestMonsterAIList".equals(str)) {
            TestElxDataList testElxDataList4 = new TestElxDataList((byte) 4);
            UIHandler.createUI(testElxDataList4).setListener(testElxDataList4);
        } else if ("TestMonsterGroupList".equals(str)) {
            TestElxDataList testElxDataList5 = new TestElxDataList((byte) 5);
            UIHandler.createUI(testElxDataList5).setListener(testElxDataList5);
        } else if ("TestPlayerList".equals(str)) {
            TestElxDataList testElxDataList6 = new TestElxDataList((byte) 6);
            UIHandler.createUI(testElxDataList6).setListener(testElxDataList6);
        }
    }

    @Override // com.hz.ui.UIListener
    public void processLayerAction(UIHandler uIHandler, int i) {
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
        Tool.debug("TestDataList.processLayerAction() out of size,index = " + i2);
    }

    @Override // com.hz.ui.UIListener
    public void processLayerClose(UIHandler uIHandler) {
        if (uIHandler == null) {
            return;
        }
        uIHandler.close();
    }
}
