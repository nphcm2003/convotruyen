package com.hz.gui;

import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.image.ImageSet;
import com.hz.main.GameCanvas;
import com.hz.main.GameView;
import com.hz.main.GameWorld;
import com.hz.string.PowerString;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class GLabel extends GWidget implements IGPaint, IGCycle {
    private static final int DEFULT_SPEED = 3;
    private static final int DEFULT_SPEED_DIS = 1;
    private static final byte FOUCS_SCROLL = 16;
    private static final int GM_ICON_WIDTH = 40;
    private static final int GM_ICON_WIDTH_HALF = 20;
    public static final short IS_FLICKER = 256;
    public static final int IS_GM_ICON = 32768;
    public static final short IS_HAS_UNDER_LINE = 512;
    public static final short IS_HOT_KEY = 2048;
    private static final byte IS_LEFT_RIGHT_BGCOLORDISABLE = 32;
    public static final short IS_MISSION_ICON = 1024;
    public static final short IS_MONEY_ICON = 4096;
    public static final short IS_PHOTO_ICON = 8192;
    public static final int IS_RANK_ICON = 65536;
    private static final byte IS_RIGHTS_CROLL = 1;
    protected static final short IS_SIMPLE_BORDER = 128;
    private static final byte IS_UNDER = 64;
    public static final short IS_VIP_ICON = 16384;
    private static final int MISSION_ICON_WIDTH = 16;
    private static final int MISSION_ICON_WIDTH_HALF = 8;
    private static final int MONEY_ICON_VIP_WIDTH = 24;
    private static final int MONEY_ICON_VIP_WIDTH_HALF = 12;
    private static final int MONEY_ICON_WIDTH = 24;
    private static final int MONEY_ICON_WIDTH_HALF = 12;
    private static final byte NEED_EXECUTE_CYCLE = 2;
    private static final byte NEED_SCROLL = 4;
    public static final byte QQSUPER = 50;
    private static final int RANK_WIDTH = 34;
    private static final int RANK_WIDTH_HALF = 17;
    private static final byte SINGLE_DIR_SCROLL = 8;
    public int anchor;
    int bgAnchor;
    int bgFrameIndex;
    int bgFrameSelectIndex;
    ImageSet bgRes;
    int borderColor;
    int bottomCornFrameIndex;
    int cornFrameIndex;
    ImageSet cornerRes;
    byte iconValue;
    byte iconValue2;
    byte iconValue3;
    byte iconValue4;
    int[] isFocusLabelOffset;
    private int labSetting;
    String label;
    public int labelColor;
    PowerString powerLabel;
    int scrollOffset;
    int selectBorderColor;
    public int selectLabelColor;
    int speed;
    int speedCount;
    int speedDis;
    int strWidth;
    int[] underLineColorTable;

    public void setSetting(int i, boolean z) {
        if (z) {
            this.labSetting = i | this.labSetting;
        } else {
            this.labSetting = (~i) & this.labSetting;
        }
    }

    protected boolean isSetting(int i) {
        return (i & this.labSetting) != 0;
    }

    public void setIconValue(byte b, int i) {
        if (i == 16384) {
            b = b > 0 ? (byte) (b - 1) : (byte) -1;
        }
        if (i != 16384 || GameWorld.isHasVipItem() || ((!GameWorld.isQQVip || b > 50) && b >= 1)) {
            this.iconValue = b;
            setSetting(i, true);
        }
    }

    public void setIconValue2(byte b, int i) {
        this.iconValue2 = b;
        setSetting(i, true);
    }

    public void setIconValue3(byte b, int i) {
        this.iconValue3 = b;
        setSetting(i, true);
    }

    public void setIconValue4(byte b, int i) {
        this.iconValue4 = b;
        setSetting(i, true);
    }

    public int[] getIsFocusLabelOffset() {
        return this.isFocusLabelOffset;
    }

    public void setIsFocusLabelOffset(int[] iArr) {
        this.isFocusLabelOffset = iArr;
    }

    public GLabel(int[] iArr) {
        super(iArr);
        this.iconValue = (byte) -1;
        this.iconValue2 = (byte) -1;
        this.iconValue3 = (byte) -1;
        this.iconValue4 = (byte) -1;
        this.speed = 3;
        this.speedDis = 1;
        setSetting(8, false);
        this.borderColor = -1;
        this.selectBorderColor = -1;
        setType(4);
        setFont();
    }

    public void setFont() {
        super.setFont(Font.getFont(-99, 0, 14));
    }

    private void computeScroll() {
        int i = this.speedCount;
        if (i < this.speedDis) {
            this.speedCount = i + 1;
            return;
        }
        this.speedCount = 0;
        if (isSetting(1)) {
            int i2 = this.scrollOffset;
            if (i2 > 2) {
                setSetting(1, false);
                return;
            } else {
                this.scrollOffset = i2 + this.speed;
                return;
            }
        }
        if (!isSetting(8)) {
            if (this.scrollOffset < (((this.vmData[4] - this.strWidth) - this.vmData[8]) - this.vmData[10]) - 2) {
                setSetting(1, true);
                return;
            }
        }
        int i3 = this.scrollOffset - this.speed;
        this.scrollOffset = i3;
        if (i3 + this.strWidth >= 0 || !isSetting(8)) {
            return;
        }
        this.scrollOffset = (this.vmData[4] - this.vmData[8]) - this.vmData[10];
    }

    protected void resetSize() {
        int baseFontHeight = getBaseFontHeight();
        this.strWidth = getStringWidth();
        if (baseFontHeight > getMinH()) {
            setMinHeight(baseFontHeight);
        }
        if (this.strWidth > getMinW()) {
            setMinWidth(this.strWidth);
        }
        if (getMinW() > getMaxW()) {
            setMinWidth(getMaxW());
        }
        if (getMinH() > getMaxH()) {
            setMinHeight(getMaxH());
        }
    }

    protected int getBaseFontHeight() {
        PowerString powerString = this.powerLabel;
        if (powerString != null) {
            return powerString.getHeight();
        }
        return this.font.getHeight();
    }

    protected int getStringWidth() {
        PowerString powerString = this.powerLabel;
        if (powerString != null) {
            return powerString.getWidth();
        }
        if (this.label == null) {
            return 0;
        }
        return this.font.stringWidth(this.label);
    }

    private void setScroll() {
        if ((this.vmData[4] - this.vmData[8]) - this.vmData[10] < this.strWidth) {
            setSetting(4, true);
        } else {
            setSetting(4, false);
        }
        this.scrollOffset = 0;
        setSetting(1, false);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0173  */
    /* JADX WARN: Code duplicated, block: B:42:0x017a  */
    /* JADX WARN: Code duplicated, block: B:44:0x017d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0189  */
    /* JADX WARN: Code duplicated, block: B:48:0x018c  */
    public void paint() {
        int[] intersect;
        int i;
        int i2;
        char c;
        int baseFontHeight;
        int i3;
        int i4;
        int i5;
        int i6;
        byte b;
        int[] iArr;
        int w;
        int i7;
        int h;
        int i8;
        Graphics graphics = GameCanvas.g;
        if (parentNeedScroll()) {
            intersect = getIntersect();
            graphics.setClip(intersect[0], intersect[1], intersect[2], intersect[3]);
        } else {
            intersect = new int[]{0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT};
            graphics.setClip(this.vmData[6], this.vmData[7], this.vmData[4], this.vmData[5]);
        }
        int[] iArr2 = intersect;
        if (isFocus()) {
            int length = this.vmData[6];
            int i9 = this.vmData[7];
            int length2 = this.vmData[4];
            int i10 = this.vmData[5];
            int[] focusColorTable = getFocusColorTable();
            if (isSetting(32) && focusColorTable != null) {
                length -= focusColorTable.length;
                length2 += focusColorTable.length * 2;
            }
            int i11 = length;
            int i12 = length2;
            i = 32;
            i2 = 1;
            c = 4;
            GameView.drawFrameBox(graphics, i11, i9, i12, i10, focusColorTable, getFocusShadeColorTable(), getFocusFragmentTable(), this.cornerRes, this.cornFrameIndex, this.bottomCornFrameIndex);
            int length3 = this.colorTable != null ? this.colorTable.length - 1 : 0;
            if (!isSetting(32)) {
                i9 += length3;
                i10 -= length3 * 2;
            }
            GameView.drawBoxLines(graphics, this.underLineColorTable, i11 + length3, i9, (i12 - (length3 * 2)) - 1, i10, isSetting(64), true);
        } else {
            i = 32;
            i2 = 1;
            c = 4;
            if (this.colorTable != null) {
                int length4 = this.vmData[6];
                int i13 = this.vmData[7];
                int length5 = this.vmData[4];
                int i14 = this.vmData[5];
                if (isSetting(32)) {
                    length4 -= this.colorTable.length;
                    length5 += this.colorTable.length * 2;
                }
                int i15 = length4;
                int i16 = length5;
                GameView.drawFrameBox(graphics, i15, i13, i16, i14, this.colorTable, getShadeColorTable(), getFragmentTable(), this.cornerRes, this.cornFrameIndex, this.bottomCornFrameIndex);
                int length6 = this.colorTable.length - 1;
                if (!isSetting(32)) {
                    i13 += length6;
                    i14 -= length6 * 2;
                }
                GameView.drawBoxLines(graphics, this.underLineColorTable, i15 + length6, i13, (i16 - (length6 * 2)) - 1, i14, isSetting(64), false);
            }
        }
        if (this.bgRes != null) {
            int i17 = this.vmData[6];
            int i18 = this.vmData[7];
            int i19 = this.bgAnchor;
            if ((i19 & 1) != 0) {
                w = getW() >> i2;
            } else {
                if ((i19 & 8) != 0) {
                    w = getW();
                }
                int i20 = i17;
                i7 = this.bgAnchor;
                if ((i7 & 2) != 0) {
                    h = getH() >> i2;
                } else {
                    if ((i7 & i) != 0) {
                        h = getH();
                    }
                    int i21 = i18;
                    if (isFocus()) {
                        i8 = this.bgFrameSelectIndex;
                    } else {
                        i8 = this.bgFrameIndex;
                    }
                    this.bgRes.drawFrame(graphics, i8, i20, i21, 0, this.bgAnchor);
                }
                i18 += h;
                int i22 = i18;
                if (isFocus()) {
                    i8 = this.bgFrameSelectIndex;
                } else {
                    i8 = this.bgFrameIndex;
                }
                this.bgRes.drawFrame(graphics, i8, i20, i22, 0, this.bgAnchor);
            }
            i17 += w;
            int i23 = i17;
            i7 = this.bgAnchor;
            if ((i7 & 2) != 0) {
                h = getH() >> i2;
            } else {
                if ((i7 & i) != 0) {
                    h = getH();
                }
                int i24 = i18;
                if (isFocus()) {
                    i8 = this.bgFrameSelectIndex;
                } else {
                    i8 = this.bgFrameIndex;
                }
                this.bgRes.drawFrame(graphics, i8, i23, i24, 0, this.bgAnchor);
            }
            i18 += h;
            int i25 = i18;
            if (isFocus()) {
                i8 = this.bgFrameSelectIndex;
            } else {
                i8 = this.bgFrameIndex;
            }
            this.bgRes.drawFrame(graphics, i8, i23, i25, 0, this.bgAnchor);
        }
        if (this.label != null) {
            int i26 = this.vmData[17] + this.vmData[6] + this.vmData[8];
            int i27 = this.vmData[18] + this.vmData[7] + this.vmData[9];
            int i28 = (this.vmData[c] - this.vmData[8]) - this.vmData[10];
            int i29 = (this.vmData[5] - this.vmData[9]) - this.vmData[11];
            int i30 = this.scrollOffset + i26;
            if (this.iconValue >= 0) {
                if (isSetting(1024)) {
                    i30 += 16;
                } else if (isSetting(4096) || isSetting(16384)) {
                    i30 += 24;
                }
            }
            if (this.iconValue3 >= 0 && isSetting(32768)) {
                i30 += 40;
            }
            if (this.iconValue2 >= 0 && isSetting(8192)) {
                i30 += 16;
            }
            if (this.iconValue4 >= 0 && isSetting(65536)) {
                i30 += 34;
            }
            int i31 = this.anchor;
            if ((i31 & 1) != 0) {
                i30 += i28 / 2;
            } else if ((i31 & 8) != 0) {
                i30 += i28;
            }
            if ((i31 & 2) != 0) {
                baseFontHeight = ((i29 - getBaseFontHeight()) / 2) + i27;
                i31 = (i31 & (-3)) | 16;
            } else {
                baseFontHeight = (i31 & 32) != 0 ? (i29 - ((i29 - getBaseFontHeight()) / 2)) + i27 : i27;
            }
            int[] iArrRectGetIntersection = Tool.rectGetIntersection(iArr2[0], iArr2[i2], iArr2[2], iArr2[3], i26, i27, i28, i29);
            graphics.setClip(iArrRectGetIntersection[0], iArrRectGetIntersection[i2], iArrRectGetIntersection[2], iArrRectGetIntersection[3]);
            if (isFocus() && (iArr = this.isFocusLabelOffset) != null) {
                i30 += iArr[0];
                baseFontHeight += iArr[i2];
            }
            paintLabel(graphics, i30, baseFontHeight, i31);
            if (isSetting(512) == i2) {
                int i32 = (i27 + i29) - i2;
                int i33 = i26 + 1;
                graphics.setColor(isFocus() ? this.selectLabelColor : this.labelColor);
                graphics.drawLine(i33, i32, (i28 + i33) - 2, i32);
            }
            if (this.iconValue4 < 0 || !isSetting(65536) || GameView.rankSet == null) {
                i3 = 1024;
                i4 = 8192;
                i5 = 32768;
                i6 = 0;
            } else {
                i4 = 8192;
                i5 = 32768;
                i3 = 1024;
                GameView.rankSet.drawFrame(graphics, this.iconValue4, i26 + 17, i27 + (i29 / 2), 0, 3);
                i6 = 34;
            }
            if (this.iconValue >= 0) {
                if (isSetting(i3)) {
                    if (GameView.signSet != null) {
                        GameView.signSet.drawFrame(graphics, this.iconValue, i26 + i6 + 8, i27 + (i29 / 2), 0, 3);
                        i6 += 16;
                    }
                } else if (isSetting(4096)) {
                    if (GameView.moneySet != null) {
                        GameView.moneySet.drawFrame(graphics, this.iconValue, i26 + i6 + 12, i27 + (i29 / 2), 0, 3);
                        i6 += 24;
                    }
                } else if (isSetting(16384)) {
                    if (GameWorld.isQQVip) {
                        if (GameView.vipLevelSet != null && (b = this.iconValue) > 0 && b < 10) {
                            GameView.vipLevelSet.drawFrame(graphics, this.iconValue, i26 + 12 + i6, ((i29 / 2) + i27) - 2, 0, 3);
                        } else if (this.iconValue >= 50) {
                            if (GameView.qqsuper != null) {
                                GameView.qqsuper.drawFrame(graphics, this.iconValue - 50, i26 + 12 + i6, ((i29 / 2) + i27) - 2, 0, 3);
                            }
                        } else if (GameView.vipSet != null) {
                            GameView.vipSet.drawFrame(graphics, this.iconValue - 9, i26 + 12 + i6, ((i29 / 2) + i27) - 2, 0, 3);
                        }
                        i6 += 24;
                    } else if (GameView.vipLevelSet != null) {
                        GameView.vipLevelSet.drawFrame(graphics, this.iconValue, i26 + 12 + i6, i27 + (i29 / 2), 0, 3);
                        i6 += 24;
                    }
                }
            }
            if (this.iconValue3 >= 0 && isSetting(i5) && GameView.gmSet != null) {
                GameView.gmSet.drawFrame(graphics, this.iconValue3, i26 + i6 + 20, i27 + (i29 / 2), 0, 3);
                i6 += 40;
            }
            if (this.iconValue2 >= 0 && isSetting(i4) && GameView.iconSet != null) {
                GameView.iconSet.drawFrame(graphics, this.iconValue2, i26 + i6 + 8, i27 + (i29 / 2), 0, 3);
            }
        }
        graphics.setClip(0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
        graphics.setFont(Utilities.FONT);
    }

    protected void paintLabel(Graphics graphics, int i, int i2, int i3) {
        int i4 = isFocus() ? this.selectLabelColor : this.labelColor;
        if (this.powerLabel != null) {
            graphics.setColor(i4);
            this.powerLabel.draw(graphics, i, i2, i3);
            return;
        }
        int i5 = isFocus() ? this.selectBorderColor : this.borderColor;
        graphics.setFont(this.font);
        if (i5 != -1) {
            if (isSetting(128)) {
                GameView.drawSimpleBorderString(graphics, i5, i4, this.label, i, i2, i3);
                return;
            } else {
                GameView.drawBorderString(graphics, i5, i4, this.label, i, i2, i3);
                return;
            }
        }
        graphics.setColor(i4);
        graphics.drawString(this.label, i, i2, i3);
    }

    @Override // com.hz.gui.IGCycle
    public void cycle() {
        GContainer parent;
        if (needExecuteCycle()) {
            if (isSetting(16) && !isFocus() && ((parent = getParent()) == null || !parent.isFocus())) {
                resetOffSet();
            } else {
                computeScroll();
            }
        }
    }

    public int getScrollOffset() {
        return this.scrollOffset;
    }

    public String getText() {
        return this.label;
    }

    public int getLabelColor() {
        return this.labelColor;
    }

    public void setLabelColor(int i) {
        this.labelColor = i;
    }

    public int getSelectLabelColor() {
        return this.selectLabelColor;
    }

    public int getAnchor() {
        return this.anchor;
    }

    public int[] getBackColorTable() {
        return this.colorTable;
    }

    public ImageSet getCornerRes() {
        return this.cornerRes;
    }

    public int getCornFrameIndex() {
        return this.cornFrameIndex;
    }

    public int getBottomCornFrameIndex() {
        return this.bottomCornFrameIndex;
    }

    public ImageSet getBGRes() {
        return this.bgRes;
    }

    public int getbgFrameIndex() {
        return this.bgFrameIndex;
    }

    public int getbgFrameSelectIndex() {
        return this.bgFrameSelectIndex;
    }

    public int getbgAnchor() {
        return this.bgAnchor;
    }

    public int getBorderColor() {
        return this.borderColor;
    }

    public int getSelectBorderColor() {
        return this.selectBorderColor;
    }

    public boolean getIsLeftRightBgColorDisable() {
        return isSetting(32);
    }

    public int[] getLineColorTable() {
        return this.underLineColorTable;
    }

    public boolean getLineColorIsUnder() {
        return isSetting(64);
    }

    public boolean isSingleDirScroll() {
        return isSetting(8);
    }

    @Override // com.hz.gui.IGCycle
    public boolean needExecuteCycle() {
        return isSetting(2) && isSetting(4);
    }

    public void resetOffSet() {
        this.scrollOffset = 0;
    }

    public void setBack(int[] iArr, ImageSet imageSet, int i, int i2) {
        this.colorTable = iArr;
        if (imageSet != null) {
            this.cornerRes = imageSet;
            this.cornFrameIndex = i;
            this.bottomCornFrameIndex = i2;
        }
    }

    public void setBack(int[] iArr, ImageSet imageSet, int i) {
        setBack(iArr, imageSet, i, i);
    }

    public void setBackground(ImageSet imageSet, int i, int i2, int i3) {
        this.bgRes = imageSet;
        this.bgFrameSelectIndex = i2;
        this.bgFrameIndex = i;
        this.bgAnchor = i3;
    }

    @Override // com.hz.gui.GWidget
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        setScroll();
    }

    public void setData(String str, int i, int i2, int i3) {
        this.label = str;
        this.labelColor = i;
        this.selectLabelColor = i;
        if (i2 != -1) {
            this.selectLabelColor = i2;
        }
        this.anchor = i3;
        resetSize();
    }

    public void setLeftRightBgColorDisable(boolean z) {
        setSetting(32, z);
    }

    public void setLineColorTable(int[] iArr, boolean z) {
        this.underLineColorTable = iArr;
        setSetting(64, z);
    }

    public void setBorderColor(int i) {
        this.borderColor = i;
        if (this.selectBorderColor == -1) {
            this.selectBorderColor = i;
        }
    }

    public void setSelectBorderColor(int i) {
        this.selectBorderColor = i;
    }

    @Override // com.hz.gui.GWidget
    public void setFont(Font font) {
        super.setFont(font);
        resetSize();
    }

    @Override // com.hz.gui.IGCycle
    public void setNeedExecuteCycle(boolean z) {
        setSetting(2, z);
        if (z) {
            return;
        }
        resetOffSet();
    }

    public void setFoucsScroll(boolean z) {
        setSetting(16, z);
    }

    @Override // com.hz.gui.GWidget
    public void setFocus(boolean z) {
        super.setFocus(z);
        if (z) {
            return;
        }
        resetOffSet();
    }

    public void setOffsetScale(int i) {
        this.scrollOffset = (((this.vmData[4] - this.vmData[8]) - this.vmData[10]) * i) / 100;
    }

    public void setScrollOffset(int i) {
        this.scrollOffset = i;
    }

    public void setSingleDirScroll(boolean z) {
        setSetting(8, z);
    }

    @Override // com.hz.gui.IGCycle
    public void setSpeed(int i) {
        this.speed = i;
    }

    public void setSpeedDis(int i) {
        this.speedDis = i;
    }

    public void setText(String str) {
        this.label = str;
        resetSize();
        setScroll();
    }

    public void setPowerText(String str) {
        this.powerLabel = PowerString.createPowerString(str, this.font);
        resetSize();
        setScroll();
    }

    @Override // com.hz.gui.GWidget
    public GWidget getClone() {
        GLabel gLabel = new GLabel(getVMDataCopy());
        super.setCloneData(gLabel);
        getLabelData(gLabel);
        return gLabel;
    }

    protected void getLabelData(GLabel gLabel) {
        gLabel.anchor = this.anchor;
        gLabel.selectLabelColor = this.selectLabelColor;
        gLabel.labelColor = this.labelColor;
        gLabel.borderColor = this.borderColor;
        gLabel.selectBorderColor = this.selectBorderColor;
        gLabel.cornerRes = this.cornerRes;
        gLabel.cornFrameIndex = this.cornFrameIndex;
        gLabel.bottomCornFrameIndex = this.bottomCornFrameIndex;
        gLabel.bgRes = this.bgRes;
        gLabel.bgFrameIndex = this.bgFrameIndex;
        gLabel.bgFrameSelectIndex = this.bgFrameSelectIndex;
        gLabel.bgAnchor = this.bgAnchor;
        gLabel.label = this.label;
        gLabel.strWidth = this.strWidth;
        gLabel.scrollOffset = this.scrollOffset;
        gLabel.speed = this.speed;
        gLabel.speedDis = this.speedDis;
        gLabel.speedCount = this.speedCount;
        gLabel.underLineColorTable = this.underLineColorTable;
        gLabel.labSetting = this.labSetting;
    }
}
