package com.hz.gui;

import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.image.ImageSet;
import com.hz.string.PowerString;
import com.hz.ui.UIHandler;
import java.util.Vector;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class GTextArea extends GLinePanel implements IGCycle {
    int alertCount;
    String alertMsg;
    private int anchor;
    int counter;
    public int curPage;
    private int displayHeight;
    boolean isAutoScroll;
    private boolean isPartRowShow;
    public int lineColor;
    public int lineHeight;
    public int lineSpace;
    PowerString[] messages;
    private int numChoicesHeight;
    private int numTotalOffsetHeight;
    private int offsetY;
    int pageGWidgetHeight;
    private Vector piePageHeight;
    String text;
    public int textColor;
    public int totalPage;

    @Override // com.hz.gui.IGCycle
    public boolean needExecuteCycle() {
        return false;
    }

    @Override // com.hz.gui.IGCycle
    public void setNeedExecuteCycle(boolean z) {
    }

    @Override // com.hz.gui.IGCycle
    public void setSpeed(int i) {
    }

    public void setAutoScroll(boolean z) {
        this.isAutoScroll = z;
    }

    public GTextArea(int[] iArr) {
        super(iArr);
        this.lineColor = -1;
        this.isPartRowShow = false;
        this.counter = 0;
        setType(52);
        int height = this.font.getHeight();
        this.lineHeight = height;
        if (height > getMinH()) {
            setMinHeight(this.lineHeight);
        }
        this.isAutoScroll = false;
        setCatchKey(true);
    }

    private void adjustWidthHeight() {
        if (getW() < getMinW()) {
            setW(getMinW());
        } else if (getW() > getMaxW()) {
            setW(getMaxW());
        }
        if (getH() < getMinH()) {
            setH(getMinH());
        } else if (getH() > getMaxH()) {
            setH(getMaxH());
        }
    }

    private void initArea(int i) {
        this.curPage = 0;
        this.totalPage = 1;
        this.needScrollBar = false;
        this.offsetY = 0;
        this.numChoicesHeight = 0;
        this.numTotalOffsetHeight = 0;
        this.isPartRowShow = false;
        adjustWidthHeight();
        int i2 = this.vmData[10];
        if (i2 >= i) {
            i = i2;
        }
        String text = getText();
        this.messages = PowerString.splitPowerString(text, this.font, (this.vmData[4] - this.vmData[8]) - i);
        if (!Tool.isNullText(text)) {
            int iCountTotalLineHeight = countTotalLineHeight(getRealLineHeight());
            this.numChoicesHeight = iCountTotalLineHeight;
            int i3 = iCountTotalLineHeight + this.vmData[9] + this.vmData[11];
            if (i3 < getH()) {
                setH(i3);
            }
            if (getH() < getMinH()) {
                setH(getMinH());
            }
        }
        int i4 = ((this.vmData[5] - this.pageGWidgetHeight) - this.vmData[9]) - this.vmData[11];
        this.displayHeight = i4;
        if (this.numChoicesHeight > i4) {
            this.needScrollBar = true;
            int firstPageFullHeight = getFirstPageFullHeight(getRealLineHeight(), this.displayHeight) + this.pageGWidgetHeight + this.vmData[9] + this.vmData[11];
            if (firstPageFullHeight < getMinH()) {
                firstPageFullHeight = getMinH();
            } else if (firstPageFullHeight > getMaxH()) {
                firstPageFullHeight = getMaxH();
            }
            setH(firstPageFullHeight);
            int i5 = ((this.vmData[5] - this.pageGWidgetHeight) - this.vmData[9]) - this.vmData[11];
            this.displayHeight = i5;
            this.numTotalOffsetHeight = this.numChoicesHeight - i5;
            initPage(getRealLineHeight());
        }
        if (this.isAutoScroll && this.needScrollBar) {
            this.isPartRowShow = true;
            this.offsetY = 5;
        }
    }

    public void updatePageGWidgetY() {
        GWidget javaChildByEvent = getJavaChildByEvent(UIHandler.EVENT_TEXT_AREA_PAGE);
        if (javaChildByEvent == null) {
            return;
        }
        javaChildByEvent.vmData[3] = (getH() - this.vmData[11]) - javaChildByEvent.getH();
    }

    private void setLines() {
        this.pageGWidgetHeight = 0;
        initArea(0);
        if (this.gsb != null) {
            if (this.needScrollBar) {
                initArea(this.gsb.getBarWidth() - this.gsb.vmData[17]);
            }
            this.gsb.reset();
            this.gsb.maxScrollDis = this.numTotalOffsetHeight;
            this.gsb.showDis = this.displayHeight;
            return;
        }
        GWidget javaChildByEvent = getJavaChildByEvent(UIHandler.EVENT_TEXT_AREA_PAGE);
        if (javaChildByEvent != null) {
            javaChildByEvent.setShow(false);
            if (this.needScrollBar) {
                javaChildByEvent.setShow(true);
                this.pageGWidgetHeight = javaChildByEvent.getH();
                initArea(0);
            }
            updatePageText();
        }
    }

    private void updatePageText() {
        GWidget javaChildByEvent = getJavaChildByEvent(UIHandler.EVENT_TEXT_AREA_PAGE);
        if (javaChildByEvent != null && (javaChildByEvent instanceof GLabel)) {
            ((GLabel) javaChildByEvent).setText((this.curPage + 1) + "/" + this.totalPage);
        }
    }

    public String getText() {
        if (!Tool.isNullText(this.alertMsg)) {
            return this.alertMsg;
        }
        return this.text;
    }

    public int getTextColor() {
        return this.textColor;
    }

    public int getAnchor() {
        return this.anchor;
    }

    public boolean getIsAutoScroll() {
        return this.isAutoScroll;
    }

    public int getLineColor() {
        return this.lineColor;
    }

    public int getLineSpace() {
        return this.lineSpace;
    }

    private int getRealLineHeight() {
        return this.lineHeight + this.lineSpace;
    }

    @Override // com.hz.gui.GContainer
    public void moveDown() {
        updateOffsetY(getRealLineHeight(), true);
        if (this.gsb != null) {
            this.gsb.scrollPos = -this.offsetY;
        }
    }

    @Override // com.hz.gui.GContainer
    public void moveUp() {
        updateOffsetY(getRealLineHeight(), false);
        if (this.gsb != null) {
            this.gsb.scrollPos = -this.offsetY;
        }
    }

    @Override // com.hz.gui.GContainer
    public void moveDownPage() {
        int i = this.curPage + 1;
        this.curPage = i;
        if (i >= this.totalPage) {
            this.curPage = 0;
        }
        this.offsetY = -getPageOffsetHeight();
        if (this.gsb != null) {
            this.gsb.scrollPos = -this.offsetY;
        }
        updatePageText();
    }

    @Override // com.hz.gui.GContainer
    public void moveUpPage() {
        int i = this.curPage - 1;
        this.curPage = i;
        if (i < 0) {
            this.curPage = this.totalPage - 1;
        }
        this.offsetY = -getPageOffsetHeight();
        if (this.gsb != null) {
            this.gsb.scrollPos = -this.offsetY;
        }
        updatePageText();
    }

    @Override // com.hz.gui.GContainer
    public void pointerDrag(int i, int i2) {
        if (this.needScrollBar && this.gsb != null) {
            this.isPartRowShow = true;
            if (this.gsb.scrollPos - i2 <= this.gsb.maxScrollDis) {
                int i3 = this.gsb.scrollPos;
                this.gsb.scrollPos -= i2;
                if (this.gsb.scrollPos < 0) {
                    this.gsb.scrollPos = 0;
                    i2 = i3;
                }
            } else {
                i2 = this.gsb.scrollPos - this.gsb.maxScrollDis;
                this.gsb.scrollPos = this.gsb.maxScrollDis;
            }
            this.offsetY += i2;
        }
    }

    @Override // com.hz.gui.GContainer
    public void keyPressUp() {
        moveDown();
    }

    @Override // com.hz.gui.GContainer
    public void keyPressDown() {
        moveUp();
    }

    @Override // com.hz.gui.GContainer
    public void keyPressLeft() {
        moveUpPage();
    }

    @Override // com.hz.gui.GContainer
    public void keyPressRight() {
        moveDownPage();
    }

    @Override // com.hz.gui.GLinePanel
    public void paintData(Graphics graphics) {
        GTextArea gTextArea = this;
        if (gTextArea.messages == null) {
            return;
        }
        int i = (gTextArea.vmData[4] - gTextArea.vmData[8]) - gTextArea.vmData[10];
        int i2 = gTextArea.vmData[18] + gTextArea.vmData[7] + gTextArea.vmData[9];
        int realLineHeight = getRealLineHeight();
        int i3 = gTextArea.vmData[17] + gTextArea.vmData[6] + gTextArea.vmData[8];
        graphics.setFont(gTextArea.font);
        int clipX = graphics.getClipX();
        int clipY = graphics.getClipY();
        int clipWidth = graphics.getClipWidth();
        int clipHeight = graphics.getClipHeight();
        int i4 = gTextArea.displayHeight;
        int i5 = i2 + i4;
        graphics.clipRect(i3, i2, i, i4);
        int iDrawRowText = gTextArea.offsetY + i2;
        int i6 = 0;
        while (iDrawRowText < i5 && i6 < gTextArea.messages.length) {
            int i7 = i5;
            int i8 = i;
            int i9 = i;
            iDrawRowText += drawRowText(graphics, i6, i3, iDrawRowText, i8, realLineHeight, i2, i7);
            i6++;
            clipHeight = clipHeight;
            clipWidth = clipWidth;
            clipY = clipY;
            i5 = i7;
            i = i9;
            i2 = i2;
            gTextArea = this;
        }
        graphics.setFont(Utilities.FONT);
        graphics.setClip(clipX, clipY, clipWidth, clipHeight);
    }

    private final int drawRowText(Graphics graphics, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int i8;
        PowerString powerString = this.messages[i];
        if (powerString == null) {
            return 0;
        }
        powerString.setIconOffset(0);
        if (powerString.getHeight() > i5) {
            i5 = powerString.getHeight();
        }
        int i9 = i3 + i5;
        if (i9 <= i6) {
            return i5;
        }
        if (!this.isPartRowShow && (i3 < i6 || i9 > i7)) {
            return i5;
        }
        int i10 = this.anchor;
        if ((i10 & 1) != 0) {
            i8 = (i4 / 2) + i2;
        } else {
            i8 = (i10 & 8) != 0 ? i2 + i4 : i2;
        }
        if ((i10 & 2) != 0) {
            i3 += (i5 - powerString.getHeight()) / 2;
            i10 = (i10 & (-3)) | 16;
        } else if ((i10 & 32) != 0) {
            i3 += i5 - ((i5 - powerString.getHeight()) / 2);
        }
        graphics.setColor(this.textColor);
        powerString.draw(graphics, i8, i3, i10);
        int i11 = this.lineColor;
        if (i11 != -1) {
            graphics.setColor(i11);
            graphics.drawLine(i2, i9, i4 + i2, i9);
        }
        return i5;
    }

    public void setBack(int[] iArr, ImageSet imageSet, int i) {
        super.setData(iArr, imageSet, i);
    }

    @Override // com.hz.gui.GContainer, com.hz.gui.GWidget
    public void setBounds(int i, int i2, int i3, int i4) {
        int h = getH();
        super.setBounds(i, i2, i3, i4);
        if (h != getH()) {
            setLines();
        }
    }

    public void setData(String str, int i, int i2, boolean z) {
        this.isAutoScroll = z;
        this.textColor = i;
        setAnchor(i2);
        setText(str);
    }

    public void setAnchor(int i) {
        this.anchor = i;
    }

    public void setData(String str, int i) {
        setData(str, i, 6, false);
    }

    @Override // com.hz.gui.GWidget
    public void setFont(Font font) {
        super.setFont(font);
        setLines();
    }

    public void setLineSpace(int i) {
        this.lineSpace = i;
    }

    public void setLineHeight(int i) {
        this.lineHeight = i;
    }

    public void setText(String str) {
        this.text = str;
        this.alertMsg = null;
        this.alertCount = 0;
        setLines();
    }

    public void setAlertText(String str) {
        this.alertMsg = str;
        this.alertCount = 20;
        setLines();
    }

    public void setAlertCount(int i) {
        this.alertCount = i;
    }

    public void setLineColor(int i) {
        this.lineColor = i;
    }

    @Override // com.hz.gui.GLinePanel, com.hz.gui.GContainer, com.hz.gui.GWidget
    public GWidget getClone() {
        GTextArea gTextArea = new GTextArea(getVMDataCopy());
        super.setCloneData(gTextArea);
        super.setGContainerData(gTextArea);
        super.setGLinePanelData(gTextArea);
        setGTextAreaData(gTextArea);
        return gTextArea;
    }

    protected void setGTextAreaData(GTextArea gTextArea) {
        gTextArea.textColor = this.textColor;
        gTextArea.lineColor = this.lineColor;
        gTextArea.curPage = this.curPage;
        gTextArea.lineHeight = this.lineHeight;
        gTextArea.lineSpace = this.lineSpace;
        gTextArea.text = this.text;
        gTextArea.totalPage = this.totalPage;
        gTextArea.isAutoScroll = this.isAutoScroll;
        gTextArea.displayHeight = this.displayHeight;
        gTextArea.numChoicesHeight = this.numChoicesHeight;
        gTextArea.numTotalOffsetHeight = this.numTotalOffsetHeight;
        gTextArea.offsetY = this.offsetY;
        gTextArea.anchor = this.anchor;
    }

    @Override // com.hz.gui.IGCycle
    public void cycle() {
        int i = this.alertCount;
        if (i > 0) {
            int i2 = i - 1;
            this.alertCount = i2;
            if (i2 <= 0) {
                this.alertMsg = null;
                setLines();
                return;
            }
        }
        if (this.needScrollBar && this.isAutoScroll) {
            int i3 = this.counter + 1;
            this.counter = i3;
            if (i3 == 100) {
                this.counter = 0;
            }
            if (this.counter % 2 == 0) {
                this.offsetY--;
            }
            if (this.offsetY < (-this.numChoicesHeight)) {
                this.offsetY = this.displayHeight;
            }
        }
    }

    private int getPageOffsetHeight() {
        if (this.piePageHeight == null) {
            return 0;
        }
        int iIntValue = 0;
        for (int i = 0; i < this.curPage && i < this.piePageHeight.size(); i++) {
            iIntValue += ((Integer) this.piePageHeight.elementAt(i)).intValue();
        }
        return iIntValue;
    }

    private int getTextHeightByIndex(int i, int i2) {
        PowerString powerString;
        PowerString[] powerStringArr = this.messages;
        if (powerStringArr == null || i < 0 || i >= powerStringArr.length || (powerString = powerStringArr[i]) == null) {
            return 0;
        }
        int height = powerString.getHeight();
        return height < i2 ? i2 : height;
    }

    private int countTotalLineHeight(int i) {
        if (this.messages == null) {
            return 0;
        }
        int textHeightByIndex = 0;
        for (int i2 = 0; i2 < this.messages.length; i2++) {
            textHeightByIndex += getTextHeightByIndex(i2, i);
        }
        return textHeightByIndex;
    }

    private int getFirstPageFullHeight(int i, int i2) {
        if (this.messages == null) {
            return i2;
        }
        int i3 = 0;
        int i4 = 0;
        while (i3 < this.messages.length) {
            int textHeightByIndex = getTextHeightByIndex(i3, i) + i4;
            if (textHeightByIndex > i2) {
                return i4;
            }
            i3++;
            i4 = textHeightByIndex;
        }
        return i2;
    }

    private void initPage(int i) {
        this.totalPage = 1;
        this.piePageHeight = new Vector();
        if (this.messages == null) {
            return;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.messages.length; i3++) {
            int textHeightByIndex = getTextHeightByIndex(i3, i);
            int i4 = i2 + textHeightByIndex;
            if (i4 > this.displayHeight) {
                this.totalPage++;
                this.piePageHeight.addElement(new Integer(i2));
                i2 = textHeightByIndex;
            } else {
                i2 = i4;
            }
        }
    }

    private final void updateOffsetY(int i, boolean z) {
        if (this.messages == null) {
            return;
        }
        int textHeightByIndex = -this.offsetY;
        int i2 = 0;
        for (int i3 = 0; i3 < this.messages.length; i3++) {
            int textHeightByIndex2 = getTextHeightByIndex(i3, i);
            i2 += textHeightByIndex2;
            int i4 = i2 - textHeightByIndex;
            if (i4 > 0) {
                if (z) {
                    textHeightByIndex = i4 == textHeightByIndex2 ? textHeightByIndex - getTextHeightByIndex(i3 - 1, i) : textHeightByIndex - (textHeightByIndex2 - i4);
                    if (textHeightByIndex >= 0) {
                        break;
                    }
                    textHeightByIndex = 0;
                    break;
                }
                textHeightByIndex += i4;
                int i5 = this.numTotalOffsetHeight;
                if (textHeightByIndex <= i5) {
                    break;
                }
                textHeightByIndex = i5;
                break;
            }
        }
        this.offsetY = -textHeightByIndex;
    }
}
