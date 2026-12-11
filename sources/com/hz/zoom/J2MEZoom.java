package com.hz.zoom;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class J2MEZoom extends Zoom {
    int[] desBuf;
    int[] srcBuf;
    int[] tabX;
    int[] tabY;

    @Override // com.hz.zoom.Zoom
    public void init() {
        super.init();
        initZoom(this.zoomWidth, this.zoomHeight, this.gameWidth, this.gameHeight);
        this.buffer = Image.createImage(this.gameWidth, this.gameHeight);
        this.bufferGraphics = this.buffer.getGraphics();
    }

    private final void initZoom(int i, int i2, int i3, int i4) {
        this.tabX = new int[i];
        this.tabY = new int[i2];
        this.desBuf = new int[i * i2];
        this.srcBuf = new int[i3 * i4];
        int i5 = i4 > i2 ? i4 : i2;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 <= i5; i10++) {
            this.tabY[i6] = i7;
            i8 += i4;
            i9 += i2;
            if (i8 > i5) {
                i8 -= i5;
                i7++;
            }
            if (i9 > i5) {
                i9 -= i5;
                i6++;
            }
        }
        int i11 = i3 > i ? i3 : i;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 <= i11; i16++) {
            this.tabX[i12] = i13;
            i14 += i3;
            i15 += i;
            if (i14 > i11) {
                i14 -= i11;
                i13++;
            }
            if (i15 > i11) {
                i15 -= i11;
                i12++;
            }
        }
    }

    @Override // com.hz.zoom.Zoom
    public void paint(Graphics graphics) {
        Image image = this.buffer;
        if (image == null) {
            return;
        }
        int i = this.gameWidth;
        int i2 = this.gameHeight;
        int i3 = this.zoomWidth;
        int i4 = this.zoomHeight;
        image.getRGB(this.srcBuf, 0, i, 0, 0, i, i2);
        int i5 = -1;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < i4; i8++) {
            if (i5 == this.tabY[i8]) {
                int[] iArr = this.desBuf;
                System.arraycopy(iArr, i6 - i3, iArr, i6, i3);
            } else {
                int i9 = 0;
                for (int i10 = 0; i10 < i3; i10++) {
                    this.desBuf[i6 + i9] = this.srcBuf[this.tabX[i10] + i7];
                    i9++;
                }
                i7 += (this.tabY[i8] - i5) * i;
            }
            i5 = this.tabY[i8];
            i6 += i3;
        }
        graphics.drawRGB(this.desBuf, 0, i3, 0, 0, i3, i4, true);
    }
}
