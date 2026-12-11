package com.hz.test;

import com.hz.ui.UIHandler;
import com.hz.ui.UIListener;

/* JADX INFO: loaded from: classes2.dex */
public class TestRankDataAction implements UIListener {
    @Override // com.hz.ui.UIListener
    public void processLayerAction(UIHandler uIHandler, int i) {
    }

    @Override // com.hz.ui.UIListener
    public void processLayerClose(UIHandler uIHandler) {
        uIHandler.close();
    }
}
