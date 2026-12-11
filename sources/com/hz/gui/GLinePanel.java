package com.hz.gui;

import com.hz.common.Utilities;
import com.hz.image.ImageSet;
import com.hz.main.GameCanvas;
import com.hz.main.GameView;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class GLinePanel extends GContainer implements IGPaint {
    int bottomFrameIndex;
    ImageSet cornerRes;
    int frameIndex;
    boolean isDrawViewImage;
    boolean isLeftRightBgColorDisable;
    int iscanbatchuse;
    int underLineColor;

    public void paintData(Graphics graphics) {
    }

    public GLinePanel(int[] iArr) {
        super(iArr);
        this.underLineColor = -1;
        this.iscanbatchuse = 0;
        setType(51);
    }

    @Override // com.hz.gui.IGPaint
    public void paint() {
        Graphics graphics = GameCanvas.g;
        if (parentNeedScroll()) {
            int[] intersect = getIntersect();
            graphics.setClip(intersect[0], intersect[1], intersect[2], intersect[3]);
        } else {
            graphics.setClip(this.vmData[6], this.vmData[7], this.vmData[4], this.vmData[5]);
        }
        if (isFocus()) {
            int length = this.vmData[17] + this.vmData[6];
            int i = this.vmData[18] + this.vmData[7];
            int length2 = this.vmData[4];
            int i2 = this.vmData[5];
            int[] focusColorTable = getFocusColorTable();
            if (this.isLeftRightBgColorDisable && focusColorTable != null) {
                length -= focusColorTable.length;
                length2 += focusColorTable.length * 2;
            }
            GameView.drawFrameBox(graphics, length, i, length2, i2, focusColorTable, getFocusShadeColorTable(), getFocusFragmentTable(), this.cornerRes, this.frameIndex, this.bottomFrameIndex);
        } else if (this.colorTable != null) {
            int length3 = this.vmData[17] + this.vmData[6];
            int i3 = this.vmData[18] + this.vmData[7];
            int length4 = this.vmData[4];
            int i4 = this.vmData[5];
            if (this.isLeftRightBgColorDisable) {
                length3 -= this.colorTable.length;
                length4 += this.colorTable.length * 2;
            }
            GameView.drawFrameBox(graphics, length3, i3, length4, i4, this.colorTable, getShadeColorTable(), getFragmentTable(), this.cornerRes, this.frameIndex, this.bottomFrameIndex);
        }
        if (this.isDrawViewImage) {
            Utilities.drawGameImage(graphics, GameView.topViewImg, this.vmData[6], this.vmData[7], 0);
            Utilities.drawGameImage(graphics, GameView.bottomViewImg, this.vmData[6], this.vmData[7] + this.vmData[5], 36);
        }
        int i5 = this.underLineColor;
        if (i5 != -1) {
            graphics.setColor(i5);
            int i6 = this.vmData[17] + this.vmData[6];
            int h = ((this.vmData[18] + this.vmData[7]) + getH()) - 1;
            graphics.drawLine(i6, h, (getW() + i6) - 2, h);
        }
        paintData(graphics);
        graphics.setClip(0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
    }

    public void setData(int[] iArr, ImageSet imageSet, int i, int i2) {
        this.colorTable = iArr;
        if (imageSet != null) {
            this.cornerRes = imageSet;
            this.frameIndex = i;
            this.bottomFrameIndex = i2;
        }
    }

    public void setData(int[] iArr, ImageSet imageSet, int i) {
        setData(iArr, imageSet, i, i);
    }

    public void setUnderLineColor(int i) {
        this.underLineColor = i;
    }

    public void setLeftRightBgColorDisable(boolean z) {
        this.isLeftRightBgColorDisable = z;
    }

    public void setIsDrawViewImage(boolean z) {
        this.isDrawViewImage = z;
    }

    public void setIsCanBatchUse(int i) {
        this.iscanbatchuse = i;
    }

    @Override // com.hz.gui.GWidget
    public int[] getColorTable() {
        return this.colorTable;
    }

    public ImageSet getCornerRes() {
        return this.cornerRes;
    }

    public int getFrameIndex() {
        return this.frameIndex;
    }

    public int getBottomFrameIndex() {
        return this.bottomFrameIndex;
    }

    public int getUnderLineColor() {
        return this.underLineColor;
    }

    public int getIsCanBatchUse() {
        return this.iscanbatchuse;
    }

    @Override // com.hz.gui.GContainer, com.hz.gui.GWidget
    public GWidget getClone() {
        GLinePanel gLinePanel = new GLinePanel(getVMDataCopy());
        super.setCloneData(gLinePanel);
        super.setGContainerData(gLinePanel);
        setGLinePanelData(gLinePanel);
        return gLinePanel;
    }

    protected void setGLinePanelData(GLinePanel gLinePanel) {
        gLinePanel.cornerRes = this.cornerRes;
        gLinePanel.frameIndex = this.frameIndex;
        gLinePanel.bottomFrameIndex = this.bottomFrameIndex;
        gLinePanel.underLineColor = this.underLineColor;
        gLinePanel.isLeftRightBgColorDisable = this.isLeftRightBgColorDisable;
    }
}
