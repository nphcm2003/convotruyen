package com.hz.test;

import com.hz.common.Tool;
import com.hz.gui.GWindow;
import com.hz.ui.UIHandler;
import com.hz.ui.UIListener;

/* JADX INFO: loaded from: classes2.dex */
public class TestFormulaList implements UIListener {
    public static final String[] TEST_CASE = {"TestBattleFormula"};

    public void doLogic(String str) {
        if ("TestBattleFormula".equals(str)) {
            System.out.println("TestBattleFormula() !!!!!!!!!!!!!!!!!!!!!!!!!!!");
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
        Tool.debug("TestFormulaList.processLayerAction() out of size,index = " + i2);
    }

    @Override // com.hz.ui.UIListener
    public void processLayerClose(UIHandler uIHandler) {
        if (uIHandler == null) {
            return;
        }
        uIHandler.close();
    }
}
