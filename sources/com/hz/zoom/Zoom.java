package com.hz.zoom;

import com.hz.common.Tool;
import com.hz.core.NewEscortPoint;
import com.hz.main.GameCanvas;
import com.hz.main.ZoomHandler;
import com.lori.app.PipActivity;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class Zoom {
    private static final short HEIGHT = 480;
    private static final short WIDTH = 320;
    protected Image buffer;
    protected Graphics bufferGraphics;
    protected int zoomWidth = PipActivity.disWidth;
    protected int zoomHeight = PipActivity.disHeight;
    protected int gameWidth = PipActivity.displayWidth;
    protected int gameHeight = PipActivity.displayHeight;

    public void paint(Graphics graphics) {
    }

    public void init() {
        this.zoomWidth = ZoomHandler.SOURCE_WIDTH;
        int i = ZoomHandler.SOURCE_HEIGHT;
        this.zoomHeight = i;
        int i2 = this.zoomWidth;
        if (i2 > i) {
            this.gameHeight = 320;
            int i3 = (i2 * 320) / i;
            this.gameWidth = i3;
            if (i3 < 480) {
                this.gameWidth = NewEscortPoint.STANDARD_HEIGHT;
            }
        } else {
            this.gameWidth = 320;
            int i4 = (i * 320) / i2;
            this.gameHeight = i4;
            if (i4 < 480) {
                this.gameHeight = NewEscortPoint.STANDARD_HEIGHT;
            }
        }
        GameCanvas.SCREEN_WIDTH = this.gameWidth;
        GameCanvas.SCREEN_HEIGHT = this.gameHeight;
        Tool.debug("(" + this.gameWidth + "," + this.gameHeight + "), (" + this.zoomWidth + "," + this.zoomHeight + ")");
    }

    public Graphics getGraphics() {
        return this.bufferGraphics;
    }

    public int getZoomPointX(int i) {
        int i2 = this.zoomWidth;
        return i2 <= 0 ? i : (i * this.gameWidth) / i2;
    }

    public int getZoomPointY(int i) {
        int i2 = this.zoomHeight;
        return i2 <= 0 ? i : (i * this.gameHeight) / i2;
    }
}
