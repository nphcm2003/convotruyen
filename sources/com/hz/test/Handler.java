package com.hz.test;

import com.hz.common.Utilities;
import com.hz.ui.UIHandler;

/* JADX INFO: loaded from: classes2.dex */
public class Handler {
    public static void gotoJumpMapForm() {
        new TestForm(100);
    }

    public static void gotoSkillShopForm() {
        new TestForm(104);
    }

    public static void gotoSendMailForm() {
        new TestForm(107);
    }

    public static void gotoSendGMMailForm() {
        new TestForm(108);
    }

    public static void gotoAttributeForm() {
        new TestForm(115);
    }

    public static void gotoShopForm() {
        new TestForm(105);
    }

    public static void gotoSystemMailForm() {
        new TestForm(112);
    }

    public static void gotoBattleAniForm() {
        new TestForm(106);
    }

    public static void gotoBackSpriteForm() {
        new TestForm(109);
    }

    public static void gotoHouseForm() {
        new TestForm(110);
    }

    public static void gotoPetForm() {
        new TestForm(111);
    }

    public static void gotoXmlUIForm() {
        new TestForm(101);
    }

    public static void gotoCheatCodeForm() {
        new TestForm(102);
    }

    public static void gotoTestWorldMessageForm() {
        new TestForm(113);
    }

    public static void gotoTestNoticePowerMsgForm() {
        new TestForm(114);
    }

    public static void gotoTestFormulaList(String str) {
        UIHandler.closeAllUI();
        UIHandler uIHandlerCreateUI = UIHandler.createUI(TestUIList.getUI(str, TestFormulaList.TEST_CASE));
        uIHandlerCreateUI.setType(900);
        uIHandlerCreateUI.setListener(new TestFormulaList());
    }

    public static void gotoTestDataList(String str) {
        UIHandler.closeAllUI();
        UIHandler uIHandlerCreateUI = UIHandler.createUI(TestUIList.getUI(str, TestDataList.TEST_CASE));
        uIHandlerCreateUI.setType(900);
        uIHandlerCreateUI.setListener(new TestDataList());
    }

    public static void gotoTestUIList(String str) {
        UIHandler.closeAllUI();
        UIHandler uIHandlerCreateUI = UIHandler.createUI(TestUIList.getUI(str, TestUIList.TEST_CASE));
        uIHandlerCreateUI.setType(900);
        uIHandlerCreateUI.setListener(new TestUIList());
    }

    public static void gotoTestWorldMenu() {
        String[] strArr = TestWorldMenu.testMenuList;
        UIHandler.createChoiceMenu2(strArr, null, Utilities.getMenuWidth(strArr) + 10, new TestWorldMenu(), (short) 0, null);
    }

    public static void gotoEnterTestMenu() {
        UIHandler.createChoiceMenu(TestWorldMenu.enterTestMenu, null, -1, new TestWorldMenu(), (short) 0, null);
    }
}
