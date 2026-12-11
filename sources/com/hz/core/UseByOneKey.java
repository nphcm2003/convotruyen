package com.hz.core;

import com.hz.main.GameForm;
import com.hz.main.GameText2;
import com.hz.net.Message;
import com.hz.ui.UIHandler;

/* JADX INFO: loaded from: classes2.dex */
public class UseByOneKey {
    public static int creatInputNumUI() {
        Message messageWaitForGameForm;
        if (GameForm.currentForm != null || (messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createUseByOneKayForm())) == null) {
            return 0;
        }
        try {
            int i = Integer.parseInt(messageWaitForGameForm.getString());
            if (i <= 99 && i > 0) {
                return i;
            }
            UIHandler.alertMessage(GameText2.STR_USE_BY_ONE_KEY_NUM_LIMIT);
        } catch (Exception unused) {
            UIHandler.alertMessage(GameText2.STR_USE_BY_ONE_KEY_NUM_LIMIT);
        }
        return 0;
    }
}
