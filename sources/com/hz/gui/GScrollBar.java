package com.hz.gui;

import com.hz.common.Tool;
import com.hz.main.GameCanvas;
import com.hz.main.GameView;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class GScrollBar extends GWidget implements IGCycle, IGPaint {
    public static final int GSB_ALIGN_CENTER = 1;
    public static final int GSB_ALIGN_NONE = 0;
    public static final int GSB_ALIGN_RIGHT = 2;
    public static final byte GSB_STYLE_NORMAL = 1;
    public static final byte GSB_STYLE_TOUCH = 2;
    int align;
    int maxScrollDis;
    boolean needCycle;
    int scrollPos;
    int showDis;
    byte style;
    int tick;

    @Override // com.hz.gui.IGCycle
    public void setSpeed(int i) {
    }

    public GScrollBar(int[] iArr) {
        super(iArr);
        setType(6);
        this.style = (byte) 2;
    }

    @Override // com.hz.gui.IGCycle
    public void cycle() {
        this.tick++;
    }

    public int getTotalDis() {
        return getMaxScrollDis() + this.showDis;
    }

    public int getMaxScrollDis() {
        return this.maxScrollDis;
    }

    public int getScrollPos() {
        return this.scrollPos;
    }

    public int getTick() {
        return this.tick;
    }

    public int getBarWidth() {
        return getMinW();
    }

    public int getStyle() {
        return this.style;
    }

    public int getAlign() {
        return this.align;
    }

    @Override // com.hz.gui.IGCycle
    public boolean needExecuteCycle() {
        return this.needCycle;
    }

    public void reset() {
        this.scrollPos = 0;
        this.tick = 0;
        this.maxScrollDis = 0;
        this.showDis = 0;
    }

    public void setAlign(int i) {
        this.align = i;
    }

    public void setMaxScrollDis(int i) {
        this.maxScrollDis = i;
    }

    @Override // com.hz.gui.IGCycle
    public void setNeedExecuteCycle(boolean z) {
        this.needCycle = z;
    }

    public void setScrollPos(int i) {
        this.scrollPos = i;
    }

    public void setStyle(byte b) {
        this.style = b;
    }

    @Override // com.hz.gui.GWidget
    public GWidget getClone() {
        GScrollBar gScrollBar = new GScrollBar(getVMDataCopy());
        super.setCloneData(gScrollBar);
        gScrollBar.align = this.align;
        gScrollBar.maxScrollDis = this.maxScrollDis;
        gScrollBar.showDis = this.showDis;
        gScrollBar.needCycle = this.needCycle;
        gScrollBar.scrollPos = this.scrollPos;
        gScrollBar.tick = this.tick;
        return gScrollBar;
    }

    public boolean isRectInTop(int i, int i2) {
        return Tool.rectIn(this.vmData[6], this.vmData[7], this.vmData[4], this.vmData[5] / 2, i, i2);
    }

    public static GScrollBar getScrollBar(byte b, int i, int i2, int i3, int i4) {
        int i5;
        GScrollBar gScrollBar = new GScrollBar(new int[21]);
        gScrollBar.setGWidgetSetting(32, true);
        gScrollBar.setGWidgetSetting(64, true);
        gScrollBar.setStyle(b);
        if (b != 1) {
            i5 = b != 2 ? 0 : GameView.BAR_WIDTH;
        } else {
            i5 = 4;
        }
        gScrollBar.setMinWidth(i5 + i);
        gScrollBar.setOffsetXY(i3, i4);
        gScrollBar.setAlign(i2);
        return gScrollBar;
    }

    public static GScrollBar getScrollBar(int i, int i2, int i3, int i4) {
        return getScrollBar((byte) 2, i, i2, i3, i4);
    }

    @Override // com.hz.gui.IGPaint
    public void paint() {
        Graphics graphics = GameCanvas.g;
        graphics.setClip(0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
        int i = this.vmData[6] + this.vmData[17];
        int i2 = this.vmData[7] + this.vmData[18];
        int i3 = this.vmData[4];
        int i4 = this.vmData[5] - (this.vmData[18] * 2);
        byte b = this.style;
        if (b == 2) {
            GameView.drawScrollBar(graphics, i, i2, i3, i4, this.scrollPos, this.maxScrollDis, this.showDis);
        } else if (b == 1) {
            GameView.drawScrollBar2(graphics, i, i2, i3, i4, this.scrollPos, this.maxScrollDis, this.showDis);
        }
        graphics.setClip(0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
    }
}
