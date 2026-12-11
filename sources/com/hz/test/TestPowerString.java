package com.hz.test;

import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.main.GameCanvas;
import com.hz.string.PowerString;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class TestPowerString {
    static PowerString pString = null;
    static String testStr = "/i0100及的房/cff0000行业/i0101/i0102里/plht/cffff00他/i0200回/i0201家/p";

    public static void testCase1() {
        String[] strArr = {"/c123456{}lkdsj东风科技ff/p", "/c123456lkdsj东风科技ff/pjdsfjlk", "/c123456lkdsj东风科技ffjdsfjlk", "空间的/c123456lkdsj东风科技ffjdsfjlk", "/c123456lkdsj东风/c445566看见/b23对方科/p技888888ffjdsfjlk/p健康的", "/c123456lkdsj东风/p/c333333看花眼/p考虑", "/c123456lkdsj东风/p/c333333看花眼/p考虑尽快答复\nkdf\n\nldfhhk", "/b23及的房/cff0000行业里/plht/cffff00他回家/p", "/f01及的房/cff0000行业里/plht/cffff00他回家/p"};
        for (int i = 0; i < 9; i++) {
            Tool.debug("===================&&&&&&&&&&&&&&&&&&&&&&&&&&&&&==========================");
            String str = strArr[i];
            Tool.debug(str);
            Tool.debug("===>");
            PowerString.createPowerString(str, Utilities.FONT);
        }
    }

    public static void testDraw(Graphics graphics) {
        if (pString == null) {
            pString = PowerString.createPowerString(testStr, Utilities.FONT);
        }
        graphics.setColor(0);
        graphics.fillRect(0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
        graphics.setColor(255);
        pString.draw(graphics, 0, 0, 0);
    }
}
