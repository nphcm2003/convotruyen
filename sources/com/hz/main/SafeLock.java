package com.hz.main;

import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.core.Item;
import com.hz.net.Message;
import com.hz.ui.UIAction;
import com.hz.ui.UIHandler;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class SafeLock {
    public static final int EVENT_SAFELOCK_CHOICE_ALTER = 2;
    public static final int EVENT_SAFELOCK_CHOICE_REMOVE = 3;
    public static final int EVENT_SAFELOCK_CHOICE_RESET = 4;
    public static final int EVENT_SAFELOCK_CHOICE_SET = 1;
    public int focusindex;
    public byte resettype;
    public byte selectindex;
    public String stranswer;
    public String strquestion;
    public Vector vSafeLock;

    public static boolean isSafeLockSet() {
        return GameWorld.isLoginSetting(2);
    }

    public static void doCreateQQSafeLockQuestionMenu(SafeLock safeLock, UIHandler uIHandler) {
        if (safeLock == null) {
            return;
        }
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        Vector vector3 = safeLock.vSafeLock;
        if (vector3 == null || vector3.size() < 2) {
            return;
        }
        for (int i = 0; i < safeLock.vSafeLock.size(); i++) {
            SafeLock safeLock2 = (SafeLock) safeLock.vSafeLock.elementAt(i);
            if (safeLock2 != null) {
                vector2.addElement(new Integer(i));
                vector.addElement(safeLock2.strquestion);
            }
        }
        Tool.addChoiceMenu(vector, GameText.getText(4), vector2, -1);
        UIHandler.createChoiceMenu(Tool.getStringArrayByVector(vector), vector2, -1, UIAction.getUIActionInstance(), (short) 61, uIHandler);
    }

    public static void createSafeLockChooiceMenu() {
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        Vector vector3 = new Vector();
        Tool.addChoiceMenu(vector, GameText.getText(4), vector2, -1);
        if (isSafeLockSet()) {
            Tool.addChoiceMenu(vector, GameText.getText(162), vector2, 2, vector3, -1);
            Tool.addChoiceMenu(vector, GameText.getText(163), vector2, 3, vector3, -1);
            Tool.addChoiceMenu(vector, GameText.getText(164), vector2, 4, vector3, -1);
        } else {
            Tool.addChoiceMenu(vector, GameText.getText(161), vector2, 1, vector3, -1);
        }
        UIHandler.createChoiceMenu(Tool.getStringArrayByVector(vector), vector2, -1, UIAction.getUIActionInstance(), (short) 37, null);
    }

    public static void handlerLockMenuAction(int i) {
        if (i == 1) {
            doSafeLockSetting();
            return;
        }
        if (i == 2) {
            doSafeLockModify();
        } else if (i == 3) {
            doSafeLockRemove();
        } else {
            if (i != 4) {
                return;
            }
            doSafeLockReset();
        }
    }

    public static void doSafeLockSetting() {
        Message receiveMsg;
        Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createSafeLockSetForm());
        if (messageWaitForGameForm == null) {
            return;
        }
        String string = messageWaitForGameForm.getString();
        Message message = new Message(UIHandler.EVENT_ALL_PHOTO_STEP_NUM);
        message.putString(string);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            if (receiveMsg.getByte() < 0) {
                UIHandler.alertMessage(receiveMsg.getString());
                return;
            }
            GameWorld.setLoginSetting(true, 2);
            GameWorld.setLoginSetting(true, 4);
            UIHandler.alertMessage(Utilities.manageString(GameText.STR_REMEMBER_SAFE_LOCK_PWD, string));
        }
    }

    public static void doSafeLockModify() {
        Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createSafeLockModifForm());
        if (messageWaitForGameForm == null) {
            return;
        }
        String string = messageWaitForGameForm.getString();
        String string2 = messageWaitForGameForm.getString();
        Message message = new Message(UIHandler.EVENT_ALL_PHOTO_LOVE_NUM);
        message.putString(string);
        message.putString(string2);
        if (MsgHandler.waitForRequest(message)) {
            GameWorld.setLoginSetting(true, 4);
            UIHandler.alertMessage(Utilities.manageString(GameText.STR_REMEMBER_SAFE_LOCK_PWD, string2));
        }
    }

    public static void doSafeLockRemove() {
        Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createSafeLockRemoveForm());
        if (messageWaitForGameForm == null) {
            return;
        }
        String string = messageWaitForGameForm.getString();
        Message message = new Message(UIHandler.EVENT_ALL_PHOTO_MORE_SAY_NUM);
        message.putString(string);
        if (MsgHandler.waitForRequest(message)) {
            GameWorld.setLoginSetting(false, 4);
            GameWorld.setLoginSetting(false, 2);
            UIHandler.alertMessage(GameText.STR_SAFE_LOCK_REMOVE_SUCCESS);
        }
    }

    public static void doSafeLockReset() {
        Message receiveMsg;
        if (MsgHandler.waitForRequest(new Message(11047)) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            UIHandler.alertMessage(receiveMsg.getString());
        }
    }

    public static boolean doSafeLockVerify() {
        if (!isSafeLockSet() || !GameWorld.isLoginSetting(4)) {
            return true;
        }
        if (GameForm.currentForm != null) {
            GameForm.currentForm.backToGame();
        }
        Message messageWaitForGameForm = GameForm.waitForGameForm(GameForm.createSafeLockVerifyForm());
        if (messageWaitForGameForm == null) {
            return false;
        }
        String string = messageWaitForGameForm.getString();
        Message message = new Message(10009);
        message.putString(string);
        if (!MsgHandler.waitForRequest(message)) {
            return false;
        }
        GameWorld.setLoginSetting(false, 4);
        return true;
    }

    public static boolean isAbleToAddHPMP(Item item) {
        if (item == null) {
            return false;
        }
        return item.getPower1AndPower2(50) > 0 || item.getPower1AndPower2(49) > 0 || item.getPower1AndPower2(52) > 0 || item.getPower1AndPower2(51) > 0;
    }
}
