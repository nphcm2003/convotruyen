package com.hz.string;

import androidx.core.view.ViewCompat;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class PixelString {
    public static int[] RGBArray;
    public static final int[] latticeColorTable = {-5195, -5195, -5195, -1589628, -1589628, -1589628, -2716111, -2716111, -2716111, -2716111, -2716111, -2716111};
    private byte[][] datas;
    private PixelFont font;
    private int width;

    public PixelString(String str, PixelFont pixelFont) {
        this.font = pixelFont;
        if (str != null) {
            this.datas = new byte[str.length()][];
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                this.datas[i] = pixelFont.getChar(cCharAt);
                int fontWidth = pixelFont.getFontWidth();
                if (PixelFont.isEnChar(cCharAt)) {
                    fontWidth /= 2;
                }
                this.width += fontWidth;
            }
        }
    }

    public static PixelString[] splite(String str, int i, PixelFont pixelFont) {
        if (str == null) {
            return null;
        }
        Vector vector = new Vector();
        StringBuffer stringBuffer = new StringBuffer();
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            int fontWidth = pixelFont.getFontWidth();
            if (PixelFont.isEnChar(cCharAt)) {
                fontWidth /= 2;
            }
            i2 += fontWidth;
            if (i2 > i) {
                vector.addElement(new PixelString(stringBuffer.toString(), pixelFont));
                stringBuffer.delete(0, stringBuffer.length());
                i2 = fontWidth;
            } else {
                stringBuffer.append(cCharAt);
            }
        }
        if (stringBuffer.length() > 0) {
            vector.addElement(new PixelString(stringBuffer.toString(), pixelFont));
        }
        int size = vector.size();
        PixelString[] pixelStringArr = new PixelString[size];
        for (int i4 = 0; i4 < size; i4++) {
            pixelStringArr[i4] = (PixelString) vector.elementAt(i4);
        }
        return pixelStringArr;
    }

    public void drawBorderString(Graphics graphics, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (this.datas == null) {
            return;
        }
        int i6 = i3 + 1;
        int i7 = i4 + 1;
        draw(graphics, i3, i7, i5, i);
        draw(graphics, i3 + 2, i7, i5, i);
        draw(graphics, i6, i4 + 2, i5, i);
        draw(graphics, i6, i4, i5, i);
        draw(graphics, i6, i7, i5, i2, iArr);
    }

    public void drawSimpleBorderString(Graphics graphics, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (this.datas == null) {
            return;
        }
        draw(graphics, i3 + 2, i4 + 2, i5, i);
        draw(graphics, i3 + 1, i4 + 1, i5, i2, iArr);
    }

    public void draw(Graphics graphics, int i, int i2, int i3, int i4) {
        draw(graphics, i, i2, i3, i4, null);
    }

    private final int drawLattle(Graphics graphics, byte[] bArr, int i, int i2, int i3, int[] iArr, boolean z) {
        int bytePerRow;
        int i4 = 0;
        if (bArr == null) {
            return 0;
        }
        int fontWidth = this.font.getFontWidth();
        int height = this.font.getHeight();
        if (z) {
            fontWidth >>= 1;
            bytePerRow = this.font.getBytePerRowEn();
        } else {
            bytePerRow = this.font.getBytePerRow();
        }
        int i5 = (i3 & 8) != 0 ? i - fontWidth : (i3 & 1) != 0 ? i - (fontWidth >> 1) : i;
        int i6 = (i3 & 32) != 0 ? i2 - height : (i3 & 2) != 0 ? i2 - (height >> 1) : i2;
        int i7 = 0;
        int i8 = 0;
        loop0: while (i7 < height) {
            if (iArr != null && i7 < iArr.length) {
                graphics.setColor(iArr[i7]);
            }
            int i9 = i6 + i7;
            int i10 = i7 * bytePerRow;
            for (int i11 = i4; i11 < fontWidth; i11++) {
                int i12 = i10 + (i11 >> 3);
                if (i12 >= bArr.length) {
                    break loop0;
                }
                if ((bArr[i12] & (1 << (7 - (i11 & 7)))) != 0) {
                    i8++;
                } else if (i8 > 0) {
                    int i13 = (i5 + i11) - 1;
                    graphics.drawLine(i13 - (i8 - 1), i9, i13, i9);
                    i8 = 0;
                }
            }
            if (i8 > 0) {
                int i14 = (i5 + fontWidth) - 1;
                graphics.drawLine(i14 - (i8 - 1), i9, i14, i9);
                i8 = 0;
            }
            i7++;
            i4 = 0;
        }
        return fontWidth;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x002a  */
    /* JADX WARN: Code duplicated, block: B:19:0x002e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0033  */
    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    /* JADX WARN: Code duplicated, block: B:25:0x0048  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0077 A[SYNTHETIC] */
    public void draw(Graphics graphics, int i, int i2, int i3, int i4, int[] iArr) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int length;
        int[] iArr2;
        int i10;
        int iDrawRGBLattle;
        byte[][] bArr;
        byte[] bArr2;
        boolean z;
        if (this.datas == null) {
            return;
        }
        int height = this.font.getHeight();
        if ((i3 & 8) != 0) {
            i6 = this.width;
        } else {
            if ((i3 & 1) != 0) {
                i6 = this.width >> 1;
            } else {
                i5 = i;
            }
            if ((i3 & 32) != 0) {
                i8 = i2 - height;
            } else {
                if ((i3 & 2) != 0) {
                    i8 = i2 - (height >> 1);
                } else {
                    i7 = i2;
                }
                i9 = i4 | ViewCompat.MEASURED_STATE_MASK;
                length = this.width * height * this.datas.length;
                iArr2 = RGBArray;
                if (iArr2 != null || iArr2.length < length) {
                    RGBArray = new int[length];
                }
                i10 = 0;
                iDrawRGBLattle = 0;
                while (true) {
                    bArr = this.datas;
                    if (i10 < bArr.length) {
                        bArr2 = bArr[i10];
                        if (bArr2 != null) {
                            if (bArr2.length < this.font.charLength()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            iDrawRGBLattle += drawRGBLattle(graphics, this.datas[i10], iDrawRGBLattle, i7, iArr, z, i9);
                        }
                        i10++;
                    } else {
                        int[] iArr3 = RGBArray;
                        int i11 = this.width;
                        graphics.drawRGB(iArr3, 0, i11, i5, i7, i11, height, true);
                        return;
                    }
                }
            }
            i7 = i8;
            i9 = i4 | ViewCompat.MEASURED_STATE_MASK;
            length = this.width * height * this.datas.length;
            iArr2 = RGBArray;
            if (iArr2 != null) {
                RGBArray = new int[length];
            } else {
                RGBArray = new int[length];
            }
            i10 = 0;
            iDrawRGBLattle = 0;
            while (true) {
                bArr = this.datas;
                if (i10 < bArr.length) {
                    bArr2 = bArr[i10];
                    if (bArr2 != null) {
                        if (bArr2.length < this.font.charLength()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        iDrawRGBLattle += drawRGBLattle(graphics, this.datas[i10], iDrawRGBLattle, i7, iArr, z, i9);
                    }
                    i10++;
                } else {
                    int[] iArr4 = RGBArray;
                    int i12 = this.width;
                    graphics.drawRGB(iArr4, 0, i12, i5, i7, i12, height, true);
                    return;
                }
            }
        }
        i5 = i - i6;
        if ((i3 & 32) != 0) {
            i8 = i2 - height;
        } else {
            if ((i3 & 2) != 0) {
                i8 = i2 - (height >> 1);
            } else {
                i7 = i2;
            }
            i9 = i4 | ViewCompat.MEASURED_STATE_MASK;
            length = this.width * height * this.datas.length;
            iArr2 = RGBArray;
            if (iArr2 != null) {
                RGBArray = new int[length];
            } else {
                RGBArray = new int[length];
            }
            i10 = 0;
            iDrawRGBLattle = 0;
            while (true) {
                bArr = this.datas;
                if (i10 < bArr.length) {
                    bArr2 = bArr[i10];
                    if (bArr2 != null) {
                        if (bArr2.length < this.font.charLength()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        iDrawRGBLattle += drawRGBLattle(graphics, this.datas[i10], iDrawRGBLattle, i7, iArr, z, i9);
                    }
                    i10++;
                } else {
                    int[] iArr5 = RGBArray;
                    int i13 = this.width;
                    graphics.drawRGB(iArr5, 0, i13, i5, i7, i13, height, true);
                    return;
                }
            }
        }
        i7 = i8;
        i9 = i4 | ViewCompat.MEASURED_STATE_MASK;
        length = this.width * height * this.datas.length;
        iArr2 = RGBArray;
        if (iArr2 != null) {
            RGBArray = new int[length];
        } else {
            RGBArray = new int[length];
        }
        i10 = 0;
        iDrawRGBLattle = 0;
        while (true) {
            bArr = this.datas;
            if (i10 < bArr.length) {
                bArr2 = bArr[i10];
                if (bArr2 != null) {
                    if (bArr2.length < this.font.charLength()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    iDrawRGBLattle += drawRGBLattle(graphics, this.datas[i10], iDrawRGBLattle, i7, iArr, z, i9);
                }
                i10++;
            } else {
                int[] iArr6 = RGBArray;
                int i14 = this.width;
                graphics.drawRGB(iArr6, 0, i14, i5, i7, i14, height, true);
                return;
            }
        }
    }

    private final int drawRGBLattle(Graphics graphics, byte[] bArr, int i, int i2, int[] iArr, boolean z, int i3) {
        int bytePerRow;
        int fontWidth = this.font.getFontWidth();
        int height = this.font.getHeight();
        if (z) {
            fontWidth >>= 1;
            bytePerRow = this.font.getBytePerRowEn();
        } else {
            bytePerRow = this.font.getBytePerRow();
        }
        loop0: for (int i4 = 0; i4 < height; i4++) {
            if (iArr != null && i4 < iArr.length) {
                i3 = iArr[i4];
            }
            int i5 = i4 * bytePerRow;
            int i6 = (this.width * i4) + i;
            int i7 = 0;
            while (i7 < fontWidth) {
                int i8 = (i7 >> 3) + i5;
                if (i8 >= bArr.length) {
                    break loop0;
                }
                if ((bArr[i8] & (1 << (7 - (i7 & 7)))) != 0) {
                    RGBArray[i6] = i3;
                } else {
                    RGBArray[i6] = 0;
                }
                i7++;
                i6++;
            }
        }
        return fontWidth;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.font.getHeight();
    }

    public PixelFont getFont() {
        return this.font;
    }
}
