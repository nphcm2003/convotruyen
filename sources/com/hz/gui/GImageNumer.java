package com.hz.gui;

import com.hz.common.Tool;
import com.hz.image.ImageSet;
import com.hz.main.GameCanvas;
import com.hz.main.GameView;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class GImageNumer extends GWidget implements IGPaint {
    int anchor;
    int iNumber;
    boolean isShowSign;
    String numberString;
    ImageSet numerResName;
    int plusStartIndex;
    int space;
    int subStartIndex;

    public GImageNumer(int[] iArr) {
        super(iArr);
        setType(3);
    }

    @Override // com.hz.gui.IGPaint
    public void paint() {
        int[] intersect;
        int i;
        Graphics graphics = GameCanvas.g;
        if (parentNeedScroll()) {
            intersect = getIntersect();
            graphics.setClip(intersect[0], intersect[1], intersect[2], intersect[3]);
        } else {
            intersect = new int[]{0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT};
        }
        if (this.numerResName != null && this.numberString != null) {
            if (this.iNumber >= 0) {
                i = this.plusStartIndex;
            } else {
                i = this.subStartIndex;
            }
            int i2 = this.vmData[17] + this.vmData[6] + this.vmData[8];
            int numHeight = this.vmData[18] + this.vmData[7] + this.vmData[9];
            int i3 = (this.vmData[4] - this.vmData[8]) - this.vmData[10];
            int i4 = (this.vmData[5] - this.vmData[9]) - this.vmData[11];
            int i5 = this.anchor;
            if ((i5 & 1) != 0) {
                i2 += i3 / 2;
            } else if ((i5 & 8) != 0) {
                i2 += i3;
            }
            if ((i5 & 2) != 0) {
                numHeight += (i4 - getNumHeight(i)) / 2;
                i5 = (i5 & (-3)) | 16;
            } else if ((i5 & 32) != 0) {
                numHeight += i4 - ((i4 - getNumHeight(i)) / 2);
            }
            int[] iArrRectGetIntersection = Tool.rectGetIntersection(intersect[0], intersect[1], intersect[2], intersect[3], this.vmData[17] + this.vmData[6] + this.vmData[8], this.vmData[18] + this.vmData[7] + this.vmData[9], i3, i4);
            graphics.setClip(iArrRectGetIntersection[0], iArrRectGetIntersection[1], iArrRectGetIntersection[2], iArrRectGetIntersection[3]);
            GameView.drawImageNumber(graphics, this.numerResName, i, this.numberString, i2, numHeight, this.space, i5);
        }
        graphics.setClip(0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
    }

    public void setData(ImageSet imageSet, boolean z, int i, int i2, int i3, int i4) {
        if (imageSet != null) {
            this.numerResName = imageSet;
            this.plusStartIndex = i;
            this.subStartIndex = i2;
            this.space = i3;
            this.anchor = i4;
            this.isShowSign = z;
        }
    }

    public void setData(ImageSet imageSet, int i, int i2) {
        setData(imageSet, true, 0, 0, i, i2);
    }

    public void setNumerString(String str) {
        this.numberString = str;
    }

    public void setNumer(String str) {
        this.numberString = str;
        if (str != null) {
            int i = Tool.parseInt(str, 0);
            this.iNumber = i;
            if (i >= 0) {
                if (this.isShowSign) {
                    this.numberString = "+" + this.iNumber;
                    return;
                } else {
                    this.numberString = "" + this.iNumber;
                    return;
                }
            }
            if (this.isShowSign) {
                this.numberString = "-" + (-this.iNumber);
            } else {
                this.numberString = "" + (-this.iNumber);
            }
        }
    }

    private int getNumHeight(int i) {
        ImageSet imageSet = this.numerResName;
        if (imageSet == null) {
            return 0;
        }
        return imageSet.getFrameHeight(i);
    }

    public int getNumWidth() {
        int i;
        ImageSet imageSet = this.numerResName;
        if (imageSet == null || this.numberString == null) {
            return 0;
        }
        if (this.iNumber >= 0) {
            i = this.plusStartIndex;
        } else {
            i = this.subStartIndex;
        }
        return ((imageSet.getFrameWidth(i) + this.space) * this.numberString.length()) - this.space;
    }

    @Override // com.hz.gui.GWidget
    public GWidget getClone() {
        GImageNumer gImageNumer = new GImageNumer(getVMDataCopy());
        super.setCloneData(gImageNumer);
        gImageNumer.anchor = this.anchor;
        gImageNumer.iNumber = this.iNumber;
        gImageNumer.numberString = this.numberString;
        gImageNumer.isShowSign = this.isShowSign;
        gImageNumer.numerResName = this.numerResName;
        gImageNumer.space = this.space;
        gImageNumer.plusStartIndex = this.plusStartIndex;
        gImageNumer.subStartIndex = this.subStartIndex;
        return gImageNumer;
    }
}
