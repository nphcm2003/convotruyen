package com.hz.gui;

import androidx.core.view.ViewCompat;
import com.hz.string.PixelFont;
import com.hz.string.PixelString;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class GPixelLabel extends GLabel {
    int[] focusPixelColorTable;
    int[] pixelColorTable;
    PixelFont pixelFont;
    PixelString pixelString;

    public GPixelLabel(int[] iArr, int i) {
        this(iArr);
        setFont(i);
    }

    public GPixelLabel(int[] iArr) {
        super(iArr);
        setType(5);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d A[PHI: r0 r1
  0x002d: PHI (r0v2 int) = (r0v1 int), (r0v5 int) binds: [B:11:0x001f, B:13:0x0027] A[DONT_GENERATE, DONT_INLINE]
  0x002d: PHI (r1v1 int) = (r1v0 int), (r1v8 int) binds: [B:11:0x001f, B:13:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.hz.gui.GLabel
    protected void paintLabel(Graphics graphics, int i, int i2, int i3) {
        int i4;
        int[] iArr;
        int i5;
        if (this.pixelString == null) {
            int baseFontHeight = (getBaseFontHeight() / 4) - 2;
            super.paintLabel(graphics, i, baseFontHeight > 0 ? baseFontHeight + i2 : i2, i3);
            return;
        }
        int i6 = this.labelColor;
        int i7 = this.borderColor;
        int[] iArr2 = this.pixelColorTable;
        if (isFocus()) {
            i6 = this.selectLabelColor;
            i7 = this.selectBorderColor;
            int[] iArr3 = this.focusPixelColorTable;
            if (iArr3 != null) {
                i4 = i6;
                i5 = i7;
                iArr = iArr3;
            } else {
                i4 = i6;
                iArr = iArr2;
                i5 = i7;
            }
        } else {
            i4 = i6;
            iArr = iArr2;
            i5 = i7;
        }
        if (i5 != -1) {
            if (isSetting(128)) {
                this.pixelString.drawSimpleBorderString(graphics, i5, i4, i, i2, i3, iArr);
                return;
            } else {
                this.pixelString.drawBorderString(graphics, i5, i4, i, i2, i3, iArr);
                return;
            }
        }
        this.pixelString.draw(graphics, i, i2, i3, i4, iArr);
    }

    @Override // com.hz.gui.GLabel
    public int getBaseFontHeight() {
        PixelString pixelString = this.pixelString;
        if (pixelString == null) {
            return super.getBaseFontHeight();
        }
        return pixelString.getHeight();
    }

    @Override // com.hz.gui.GLabel
    protected int getStringWidth() {
        PixelString pixelString = this.pixelString;
        if (pixelString == null) {
            return super.getStringWidth();
        }
        return pixelString.getWidth();
    }

    @Override // com.hz.gui.GLabel
    protected void resetSize() {
        if (this.pixelFont != null) {
            this.pixelString = new PixelString(this.label, this.pixelFont);
        }
        super.resetSize();
    }

    public void setFont(int i) {
        PixelFont font = PixelFont.getFont(i);
        this.pixelFont = font;
        if (font == null) {
            super.setFont(Font.getFont(-99, 0, i));
        }
    }

    public void setPixelColorTable(int[] iArr) {
        this.pixelColorTable = iArr;
        if (iArr == null) {
            return;
        }
        int i = 0;
        while (true) {
            int[] iArr2 = this.pixelColorTable;
            if (i >= iArr2.length) {
                return;
            }
            iArr2[i] = iArr2[i] | ViewCompat.MEASURED_STATE_MASK;
            i++;
        }
    }

    public void setFocusPixelColorTable(int[] iArr) {
        this.focusPixelColorTable = iArr;
        if (iArr == null) {
            return;
        }
        int i = 0;
        while (true) {
            int[] iArr2 = this.focusPixelColorTable;
            if (i >= iArr2.length) {
                return;
            }
            iArr2[i] = iArr2[i] | ViewCompat.MEASURED_STATE_MASK;
            i++;
        }
    }

    @Override // com.hz.gui.GLabel, com.hz.gui.GWidget
    public GWidget getClone() {
        GPixelLabel gPixelLabel = new GPixelLabel(getVMDataCopy());
        super.setCloneData(gPixelLabel);
        super.getLabelData(gPixelLabel);
        getPixelLabelData(gPixelLabel);
        return gPixelLabel;
    }

    protected void getPixelLabelData(GPixelLabel gPixelLabel) {
        gPixelLabel.pixelFont = this.pixelFont;
        gPixelLabel.pixelColorTable = this.pixelColorTable;
        gPixelLabel.focusPixelColorTable = this.focusPixelColorTable;
        gPixelLabel.pixelString = this.pixelString;
    }
}
