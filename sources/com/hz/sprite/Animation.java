package com.hz.sprite;

import com.hz.common.Tool;
import java.io.DataInputStream;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class Animation {
    public static final byte MOVING = 16;
    public static final byte NOT_MOVING = 4;
    public short curFrameDurationCounter;
    byte[] frameDuration;
    public short frameIndex;
    GameSprite sprite = null;
    int animationID = -1;
    int CheckID = -1;
    byte[] frameIds = null;
    byte[] xSpeed = null;
    byte[] ySpeed = null;
    int x = 0;
    int y = 0;
    public byte loopTime = -1;

    public void setLoopTime(int i) {
        this.loopTime = (byte) i;
        init();
    }

    public byte getLoopTime() {
        return this.loopTime;
    }

    public void init() {
        this.frameIndex = (short) 0;
        this.curFrameDurationCounter = (short) 0;
        this.x = 0;
        this.y = 0;
    }

    public void fromBytes(DataInputStream dataInputStream, GameSprite gameSprite) {
        try {
            this.sprite = gameSprite;
            int iByte2short = Tool.byte2short(dataInputStream.readByte());
            byte b = dataInputStream.readByte();
            this.animationID = dataInputStream.readByte();
            this.CheckID = dataInputStream.readByte();
            this.frameIds = new byte[iByte2short];
            this.frameDuration = new byte[iByte2short];
            this.xSpeed = new byte[iByte2short];
            this.ySpeed = new byte[iByte2short];
            for (int i = 0; i < iByte2short; i++) {
                this.frameIds[i] = dataInputStream.readByte();
                this.frameDuration[i] = dataInputStream.readByte();
                if (b == 16) {
                    this.xSpeed[i] = dataInputStream.readByte();
                    this.ySpeed[i] = dataInputStream.readByte();
                }
            }
        } catch (Exception unused) {
        }
    }

    public int getAnimationID() {
        return this.animationID;
    }

    public int getCheckID() {
        return this.CheckID;
    }

    public int getWidth() {
        GameSprite gameSprite = this.sprite;
        if (gameSprite == null || this.frameIds == null || gameSprite.frames == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.frameIds.length; i2++) {
            int frameWidth = this.sprite.frames[this.frameIds[i2]].getFrameWidth(this.sprite);
            if (frameWidth > i) {
                i = frameWidth;
            }
        }
        return i;
    }

    public int getHeight() {
        GameSprite gameSprite = this.sprite;
        if (gameSprite == null || gameSprite.frames == null || this.frameIds == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.frameIds.length; i2++) {
            int frameHeight = this.sprite.frames[this.frameIds[i2]].getFrameHeight(this.sprite);
            if (frameHeight > i) {
                i = frameHeight;
            }
        }
        return i;
    }

    public int getCurFrame() {
        return this.frameIndex;
    }

    public void action() {
        short s;
        byte b;
        byte[] bArr = this.frameIds;
        if (bArr == null || (s = this.frameIndex) < 0 || s >= bArr.length || (b = this.loopTime) == 0) {
            return;
        }
        this.x += this.xSpeed[s];
        this.y += this.ySpeed[s];
        short s2 = (short) (this.curFrameDurationCounter + 1);
        this.curFrameDurationCounter = s2;
        if (s2 >= this.frameDuration[s]) {
            this.curFrameDurationCounter = (short) 0;
            this.frameIndex = (short) (s + 1);
        }
        if (this.frameIndex >= bArr.length) {
            if (b == -1) {
                this.frameIndex = (short) 0;
                return;
            }
            if (b > 0) {
                byte b2 = (byte) (b - 1);
                this.loopTime = b2;
                this.frameIndex = (short) 0;
                if (b2 <= 0) {
                    this.frameIndex = (short) (bArr.length - 1);
                    GameSprite gameSprite = this.sprite;
                    if (gameSprite == null || !gameSprite.isMotionTurnOff()) {
                        return;
                    }
                    this.sprite.setMotionAlive(false);
                    if (this.sprite.aniCallback != null) {
                        this.sprite.aniCallback.callBack();
                        return;
                    }
                    return;
                }
                return;
            }
            this.frameIndex = (short) (bArr.length - 1);
        }
    }

    public void draw(Graphics graphics, int i, int i2, boolean z, boolean z2) {
        Frame[] frameArr;
        byte[] bArr;
        short s;
        Frame frame;
        int i3;
        GameSprite gameSprite = this.sprite;
        if (gameSprite == null || (frameArr = gameSprite.frames) == null || (bArr = this.frameIds) == null || (s = this.frameIndex) < 0 || s >= bArr.length || (frame = frameArr[Tool.byte2short(bArr[s])]) == null) {
            return;
        }
        if (z) {
            i3 = i - this.x;
        } else {
            i3 = i + this.x;
        }
        int i4 = i3;
        int i5 = i2 + this.y;
        if (z2) {
            frame.updateCloakCoord(i4, i5, z, this.sprite);
        } else {
            frame.draw(graphics, i4, i5, z, this.sprite);
        }
    }

    public static Animation cloneAnimation(Animation animation, GameSprite gameSprite) {
        if (animation == null || gameSprite == null) {
            return null;
        }
        Animation animation2 = new Animation();
        animation2.sprite = gameSprite;
        animation2.animationID = animation.animationID;
        animation2.CheckID = animation.CheckID;
        animation2.frameIds = animation.frameIds;
        animation2.frameDuration = animation.frameDuration;
        animation2.xSpeed = animation.xSpeed;
        animation2.ySpeed = animation.ySpeed;
        return animation2;
    }
}
