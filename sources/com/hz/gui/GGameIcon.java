package com.hz.gui;

import com.hz.common.Utilities;
import com.hz.image.ImageSet;
import com.hz.main.GameCanvas;
import com.hz.main.GameView;
import com.hz.sprite.GameSprite;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class GGameIcon extends GWidget implements IGPaint {
    ImageSet backgroundRes;
    int bgAnchor;
    public int bgFrameIndex;
    boolean isAction;
    public boolean isClear;
    boolean isRotate;
    GameSprite sprite;
    Image viewImage;

    public void setImage(Image image) {
        this.viewImage = image;
    }

    public GGameIcon(int[] iArr) {
        super(iArr);
        this.isRotate = false;
        this.isClear = true;
        this.isAction = true;
        setType(2);
    }

    @Override // com.hz.gui.IGPaint
    public void paint() {
        Graphics graphics = GameCanvas.g;
        boolean z = false;
        if (parentNeedScroll()) {
            int[] intersect = getIntersect();
            graphics.setClip(intersect[0], intersect[1], intersect[2], intersect[3]);
        } else {
            graphics.setClip(this.vmData[6], this.vmData[7], this.vmData[4], this.vmData[5]);
        }
        if (isFocus()) {
            int i = this.vmData[6];
            int i2 = this.vmData[7];
            int i3 = this.vmData[4];
            int i4 = this.vmData[5];
            int[] focusColorTable = getFocusColorTable();
            if (GWidget.DEFAULT_INT_ARRAY == focusColorTable) {
                drawSprite(graphics);
                z = true;
            }
            GameView.drawFrameBox(graphics, i, i2, i3, i4, focusColorTable, getFocusShadeColorTable(), getFocusFragmentTable(), null, -1, -1);
        } else if (this.colorTable != null) {
            GameView.drawFrameBox(graphics, this.vmData[6], this.vmData[7], this.vmData[4], this.vmData[5], this.colorTable, getShadeColorTable(), getFragmentTable(), null, -1, -1);
        }
        Utilities.drawGameImage(graphics, this.viewImage, this.vmData[6] + (this.vmData[4] / 2), this.vmData[7] + (this.vmData[5] / 2), 3);
        if (z) {
            return;
        }
        drawSprite(graphics);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    private void drawSprite(Graphics graphics) {
        int w;
        int i;
        int h;
        if (this.backgroundRes != null) {
            int i2 = this.vmData[6];
            int i3 = this.vmData[7];
            int i4 = this.bgAnchor;
            if ((i4 & 1) != 0) {
                w = getW() >> 1;
            } else {
                if ((i4 & 8) != 0) {
                    w = getW();
                }
                int i5 = i2;
                i = this.bgAnchor;
                if ((i & 2) != 0) {
                    h = getH() >> 1;
                } else {
                    if ((i & 32) != 0) {
                        h = getH();
                    }
                    this.backgroundRes.drawFrame(graphics, this.bgFrameIndex, i5, i3, 0, this.bgAnchor);
                }
                i3 += h;
                this.backgroundRes.drawFrame(graphics, this.bgFrameIndex, i5, i3, 0, this.bgAnchor);
            }
            i2 += w;
            int i6 = i2;
            i = this.bgAnchor;
            if ((i & 2) != 0) {
                h = getH() >> 1;
            } else {
                if ((i & 32) != 0) {
                    h = getH();
                }
                this.backgroundRes.drawFrame(graphics, this.bgFrameIndex, i6, i3, 0, this.bgAnchor);
            }
            i3 += h;
            this.backgroundRes.drawFrame(graphics, this.bgFrameIndex, i6, i3, 0, this.bgAnchor);
        }
        if (this.isClear) {
            graphics.setClip(0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
        }
        GameSprite gameSprite = this.sprite;
        if (gameSprite == null) {
            return;
        }
        if (this.isAction) {
            gameSprite.action();
        }
        int i7 = this.vmData[17] + this.vmData[6] + (this.vmData[4] / 2);
        int i8 = this.vmData[18] + this.vmData[7] + this.vmData[5];
        if (this.sprite.isHighTransport()) {
            i8 += 20;
        }
        this.sprite.draw(graphics, i7, i8);
    }

    public void setSpriteVisible(boolean z) {
        GameSprite gameSprite = this.sprite;
        if (gameSprite == null) {
            return;
        }
        gameSprite.setSpriteVisible(z);
    }

    public void setRotate(boolean z) {
        this.isRotate = z;
        GameSprite gameSprite = this.sprite;
        if (gameSprite != null) {
            gameSprite.setRotate(z);
        }
    }

    public void setSprite(GameSprite gameSprite) {
        this.sprite = gameSprite;
        setRotate(this.isRotate);
    }

    public void setAction(boolean z) {
        this.isAction = z;
    }

    public void setData(GameSprite gameSprite, boolean z) {
        setSprite(gameSprite);
        setAction(z);
    }

    public void setBackground(ImageSet imageSet, int i, int i2) {
        this.backgroundRes = imageSet;
        this.bgFrameIndex = i;
        this.bgAnchor = i2;
    }

    @Override // com.hz.gui.GWidget
    public GWidget getClone() {
        GGameIcon gGameIcon = new GGameIcon(getVMDataCopy());
        super.setCloneData(gGameIcon);
        gGameIcon.sprite = GameSprite.cloneSprite(this.sprite);
        gGameIcon.isRotate = this.isRotate;
        gGameIcon.isAction = this.isAction;
        gGameIcon.bgFrameIndex = this.bgFrameIndex;
        gGameIcon.backgroundRes = this.backgroundRes;
        gGameIcon.bgAnchor = this.bgAnchor;
        return gGameIcon;
    }

    public ImageSet getbackgroundRes() {
        return this.backgroundRes;
    }

    public int getbgFrameIndex() {
        return this.bgFrameIndex;
    }

    public int getbgAnchor() {
        return this.bgAnchor;
    }

    public GameSprite getsprite() {
        return this.sprite;
    }
}
