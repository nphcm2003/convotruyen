package com.hz.sprite;

import com.hz.common.Tool;
import com.hz.common.Utilities;
import java.io.DataInputStream;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class Frame {
    byte[] fragmentFileIndexs = null;
    byte[] fragmentIndexs = null;
    byte[] centerXs = null;
    byte[] centerYs = null;
    byte[] transformTypes = null;

    public void fromBytes(DataInputStream dataInputStream, byte[] bArr, GameSprite gameSprite) {
        try {
            int iByte2short = Tool.byte2short(dataInputStream.readByte());
            if (iByte2short <= 0) {
                return;
            }
            this.fragmentFileIndexs = new byte[iByte2short];
            this.fragmentIndexs = new byte[iByte2short];
            this.centerXs = new byte[iByte2short];
            this.centerYs = new byte[iByte2short];
            this.transformTypes = new byte[iByte2short];
            for (int i = 0; i < iByte2short; i++) {
                byte fragmentFileIndex = GameSprite.getFragmentFileIndex(bArr, dataInputStream.readByte());
                byte fragmentIndexById = gameSprite.getFragmentIndexById(fragmentFileIndex, dataInputStream.readByte());
                this.fragmentFileIndexs[i] = fragmentFileIndex;
                this.fragmentIndexs[i] = fragmentIndexById;
                this.centerXs[i] = dataInputStream.readByte();
                this.centerYs[i] = dataInputStream.readByte();
                this.transformTypes[i] = Utilities.getTranslate(dataInputStream.readByte());
            }
        } catch (Exception unused) {
        }
    }

    public int getFrameWidth(GameSprite gameSprite) {
        FragmentFile[] fragmentFileArr;
        int i = 0;
        if (this.fragmentFileIndexs == null || (fragmentFileArr = gameSprite.fragmentFiles) == null) {
            return 0;
        }
        int iMin = 0;
        int iMax = 0;
        while (true) {
            byte[] bArr = this.fragmentFileIndexs;
            if (i < bArr.length) {
                FragmentFile fragmentFile = fragmentFileArr[bArr[i]];
                if (fragmentFile != null) {
                    int widthByIndex = fragmentFile.getWidthByIndex(this.fragmentIndexs[i], this.transformTypes[i]) / 2;
                    iMin = Math.min(this.centerXs[i] - widthByIndex, iMin);
                    iMax = Math.max(this.centerXs[i] + widthByIndex, iMax);
                }
                i++;
            } else {
                return Math.abs(iMin - iMax);
            }
        }
    }

    public int getFrameHeight(GameSprite gameSprite) {
        FragmentFile[] fragmentFileArr;
        int i = 0;
        if (this.fragmentFileIndexs == null || (fragmentFileArr = gameSprite.fragmentFiles) == null) {
            return 0;
        }
        int iMin = 0;
        int iMax = 0;
        while (true) {
            byte[] bArr = this.fragmentFileIndexs;
            if (i >= bArr.length) {
                break;
            }
            FragmentFile fragmentFile = fragmentFileArr[bArr[i]];
            if (fragmentFile != null) {
                int heightByIndex = fragmentFile.getHeightByIndex(this.fragmentIndexs[i], this.transformTypes[i]) / 2;
                iMin = Math.min(iMin, this.centerYs[i] - heightByIndex);
                iMax = Math.max(iMax, this.centerYs[i] + heightByIndex);
            }
            i++;
        }
        int iAbs = Math.abs(iMin - iMax);
        if (iAbs > 120) {
            return 120;
        }
        return iAbs;
    }

    public void draw(Graphics graphics, int i, int i2, boolean z, GameSprite gameSprite) {
        int i3;
        FragmentFile[] fragmentFileArr = gameSprite.fragmentFiles;
        if (fragmentFileArr == null || this.fragmentFileIndexs == null) {
            return;
        }
        int i4 = 0;
        while (true) {
            byte[] bArr = this.fragmentFileIndexs;
            if (i4 >= bArr.length) {
                return;
            }
            FragmentFile fragmentFile = fragmentFileArr[bArr[i4]];
            if (fragmentFile != null) {
                byte b = this.fragmentIndexs[i4];
                byte b2 = this.transformTypes[i4];
                if (z) {
                    i3 = i - this.centerXs[i4];
                } else {
                    i3 = this.centerXs[i4] + i;
                }
                fragmentFile.draw(graphics, b, i3, i2 + this.centerYs[i4], z, b2, 3);
            }
            i4++;
        }
    }

    public void updateCloakCoord(int i, int i2, boolean z, GameSprite gameSprite) {
        int i3;
        int i4;
        FragmentFile[] fragmentFileArr = gameSprite.fragmentFiles;
        if (fragmentFileArr == null || this.fragmentFileIndexs == null) {
            return;
        }
        GameSprite gameSprite2 = gameSprite.cloakSprite;
        GameSprite gameSprite3 = gameSprite.innerSprite;
        int i5 = 0;
        while (true) {
            byte[] bArr = this.fragmentFileIndexs;
            if (i5 >= bArr.length) {
                i3 = -9999;
                i4 = -9999;
                break;
            }
            FragmentFile fragmentFile = fragmentFileArr[bArr[i5]];
            if (fragmentFile != null && fragmentFile.getNameID() / 1000 == 6) {
                if (z) {
                    i3 = i - this.centerXs[i5];
                } else {
                    i3 = i + this.centerXs[i5];
                }
                i4 = i2 + this.centerYs[i5];
                break;
            }
            i5++;
        }
        if (gameSprite2 != null) {
            gameSprite2.setSpritePosition(i3, i4);
        }
        if (gameSprite3 != null) {
            gameSprite3.setSpritePosition(i3, i4);
        }
    }
}
