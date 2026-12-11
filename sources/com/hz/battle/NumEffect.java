package com.hz.battle;

import com.hz.actor.Player;
import com.hz.common.Utilities;
import com.hz.image.ImageSet;
import com.hz.main.GameCanvas;
import com.hz.main.GameView;
import com.hz.sprite.GameSprite;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class NumEffect {
    private static final int anchor = 1;
    private static final int numSpace = 0;
    int drawX;
    int drawY;
    byte endCount;
    int hSpeed;
    Image image;
    Player numPlayer;
    ImageSet numSet;
    String numString;
    int setIndex;
    int startIndex;
    int vSpeed;
    int xMove;
    int yMove;

    public void setOffset(int i, int i2) {
        this.xMove = i;
        this.yMove = i2;
    }

    public void setDrawPosition(int i, int i2) {
        this.drawX = i;
        this.drawY = i2;
    }

    public void setDrawPosition(Player player) {
        GameSprite gameSprite;
        if (player == null || (gameSprite = player.battleSprite) == null) {
            return;
        }
        short s = gameSprite.spriteX;
        int i = gameSprite.spriteY - 24;
        int i2 = this.setIndex;
        if (i2 == 2001 || i2 == 2002) {
            i = gameSprite.spriteY - 60;
        }
        setDrawPosition(s, i);
    }

    public void setImage(Image image) {
        this.image = image;
    }

    public NumEffect(Player player, int i, int i2, String str, int i3, int i4) {
        this.image = null;
        this.endCount = (byte) 0;
        this.numPlayer = player;
        this.setIndex = i;
        if (i >= 0) {
            this.numSet = GameView.getImageSet(i);
            this.startIndex = i2;
        }
        this.numString = str;
        this.hSpeed = i3;
        this.vSpeed = i4;
    }

    public NumEffect(Image image, int i, int i2) {
        this.endCount = (byte) 0;
        this.image = image;
        this.hSpeed = i;
        this.vSpeed = i2;
    }

    public boolean action() {
        Player player = this.numPlayer;
        if (player != null) {
            setDrawPosition(player);
            this.numPlayer = null;
        }
        int i = this.xMove;
        int i2 = this.hSpeed;
        this.xMove = i + i2;
        ImageSet imageSet = this.numSet;
        if (imageSet != null && this.numString != null && i2 != 0) {
            int frameWidth = (imageSet.getFrameWidth(this.startIndex) * this.numString.length()) >> 1;
            int i3 = this.hSpeed;
            if (i3 > 0) {
                if (this.drawX + this.xMove + frameWidth >= GameCanvas.SCREEN_WIDTH) {
                    this.hSpeed = -(this.hSpeed * 2);
                }
            } else if ((this.drawX + this.xMove) - frameWidth <= 0) {
                this.hSpeed = -(i3 * 2);
            }
        }
        int i4 = this.yMove;
        int i5 = this.vSpeed;
        int i6 = i4 + i5;
        this.yMove = i6;
        byte b = this.endCount;
        if (b > 0) {
            this.vSpeed = i5 + 1;
            byte b2 = (byte) (b - 1);
            this.endCount = b2;
            if (b2 == 0) {
                return true;
            }
        } else {
            if (i6 >= (this.hSpeed == 0 ? 0 : 12)) {
                this.vSpeed = (-i5) / 2;
                this.endCount = (byte) 4;
            } else {
                this.vSpeed = i5 + 1;
            }
        }
        return false;
    }

    public void draw(Graphics graphics, int i, int i2) {
        int frameHeight = Utilities.FONT_HEIGHT;
        ImageSet imageSet = this.numSet;
        if (imageSet != null) {
            frameHeight = imageSet.getFrameHeight(this.startIndex);
        }
        int i3 = i + this.drawX + this.xMove;
        int i4 = i2 + this.drawY + this.yMove;
        if (this.numString == null) {
            Utilities.drawGameImage(graphics, this.image, i3, i4, 33);
            return;
        }
        ImageSet imageSet2 = this.numSet;
        if (imageSet2 == null) {
            int iStringWidth = Utilities.FONT.stringWidth(this.numString);
            int i5 = i3 - (iStringWidth >> 1);
            int i6 = i4 - Utilities.FONT_HEIGHT;
            graphics.setColor(3758425);
            graphics.fillRect(i5 - 1, i6, iStringWidth + 2, Utilities.FONT_HEIGHT);
            graphics.setColor(16776960);
            graphics.drawString(this.numString, i5, i6, 0);
            return;
        }
        if (this.image != null) {
            Utilities.drawGameImage(graphics, this.image, (i3 - ((imageSet2.getFrameWidth(this.startIndex) * this.numString.length()) >> 1)) + 3, i4 - (frameHeight / 2), 3);
        }
        GameView.drawImageNumber(graphics, this.numSet, this.startIndex, this.numString, i3, i4, 0, 33);
    }
}
