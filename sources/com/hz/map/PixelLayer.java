package com.hz.map;

import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.main.GameView;
import java.io.DataInputStream;
import java.io.IOException;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class PixelLayer extends MapLayer {
    public short[] imagesIndex;
    public byte[] transforms;
    public short[] xs;
    public short[] ys;

    public PixelLayer(GameMap gameMap) {
        super(3, gameMap);
        this.xs = null;
        this.ys = null;
        this.imagesIndex = null;
        this.transforms = null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0016  */
    @Override // com.hz.map.MapLayer
    public void draw(Graphics graphics, int i, int i2, int i3, int i4, boolean z) {
        Image image;
        int i5 = 0;
        int i6 = z ? GameView.topImgHeight : 0;
        int i7 = i6 + i4;
        while (true) {
            short[] sArr = this.imagesIndex;
            if (i5 >= sArr.length) {
                return;
            }
            short s = sArr[i5];
            if (s >= 0 && (image = this.map.mapImages[s].getImage()) != null) {
                int i8 = this.xs[i5] + i;
                int i9 = this.ys[i5] + i2;
                int width = image.getWidth();
                int height = image.getHeight();
                if (i8 + width > 0) {
                    if (i8 < i3 && i9 + height > i6 && i9 < i7) {
                        Utilities.drawGameRegion(graphics, image, 0, 0, width, height, this.transforms[i5], i8, i9, 20);
                    }
                }
            }
            i5++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0027  */
    public void drawColObject(Graphics graphics, int i, int i2, int i3, int i4, int i5) {
        Image image;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int clipX = graphics.getClipX();
        int clipY = graphics.getClipY();
        int clipWidth = graphics.getClipWidth();
        int clipHeight = graphics.getClipHeight();
        int i16 = i3 - i2;
        int i17 = i2 + i16;
        int i18 = 0;
        while (true) {
            short[] sArr = this.imagesIndex;
            if (i18 >= sArr.length) {
                return;
            }
            short s = sArr[i18];
            if (s >= 0 && (image = this.map.mapImages[s].getImage()) != null) {
                int i19 = this.xs[i18] - i4;
                int i20 = this.ys[i18] - i5;
                int width = image.getWidth();
                int height = image.getHeight();
                int i21 = i + i19;
                int i22 = i2 + i20;
                int i23 = i22 + height;
                if (i21 + width > i && i21 < i + 24 && i23 > i2 && i22 < i2 + i3) {
                    if (i22 < i2) {
                        graphics.clipRect(clipX, i2, clipWidth, i16);
                        i10 = i22;
                        i6 = i21;
                        i7 = i18;
                        i8 = i16;
                        int i24 = clipHeight;
                        i9 = clipWidth;
                        Utilities.drawGameRegion(graphics, image, 0, 0, width, height, this.transforms[i18], i6, i10, 20);
                        graphics.setClip(clipX, clipY, i9, i24);
                        i11 = i24;
                        i13 = i23;
                        i12 = i17;
                    } else {
                        i6 = i21;
                        i7 = i18;
                        i8 = i16;
                        i9 = clipWidth;
                        int i25 = clipHeight;
                        int i26 = i17;
                        if (i22 < i26) {
                            i10 = i22;
                            i11 = i25;
                            Utilities.drawGameRegion(graphics, image, 0, 0, width, height, this.transforms[i7], i6, i10, 20);
                            i13 = i23;
                            i12 = i26;
                        } else {
                            i10 = i22;
                            i11 = i25;
                            i12 = i26;
                            i13 = i23;
                        }
                    }
                    if (i13 <= i12 || i2 <= 0) {
                        i14 = i12;
                        i15 = i11;
                    } else {
                        int i27 = i10 - i3;
                        graphics.clipRect(clipX, i27, i9, i2 - i27);
                        i14 = i12;
                        Utilities.drawGameRegion(graphics, image, 0, 0, width, height, this.transforms[i7], i6, i27, 20);
                        i15 = i11;
                        graphics.setClip(clipX, clipY, i9, i15);
                    }
                } else {
                    i7 = i18;
                    i14 = i17;
                    i8 = i16;
                    i15 = clipHeight;
                    i9 = clipWidth;
                }
            } else {
                i7 = i18;
                i14 = i17;
                i8 = i16;
                i15 = clipHeight;
                i9 = clipWidth;
            }
            i18 = i7 + 1;
            clipHeight = i15;
            clipWidth = i9;
            i17 = i14;
            i16 = i8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0027  */
    public void drawRowObject(Graphics graphics, int i, int i2, int i3, int i4, int i5) {
        Image image;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int clipX = graphics.getClipX();
        int clipY = graphics.getClipY();
        int clipWidth = graphics.getClipWidth();
        int clipHeight = graphics.getClipHeight();
        int i16 = i3 - i;
        int i17 = i + i16;
        int i18 = 0;
        while (true) {
            short[] sArr = this.imagesIndex;
            if (i18 >= sArr.length) {
                return;
            }
            short s = sArr[i18];
            if (s >= 0 && (image = this.map.mapImages[s].getImage()) != null) {
                int i19 = this.xs[i18] - i4;
                int i20 = this.ys[i18] - i5;
                int width = image.getWidth();
                int height = image.getHeight();
                int i21 = i + i19;
                int i22 = i2 + i20;
                int i23 = i21 + width;
                if (i22 + height > i2 && i22 < i2 + 24 && i23 > i && i21 < i + i3) {
                    if (i21 < i) {
                        graphics.clipRect(i, clipY, i16, clipHeight);
                        i6 = i22;
                        i9 = i21;
                        i7 = i18;
                        i8 = i16;
                        int i24 = clipHeight;
                        int i25 = clipWidth;
                        Utilities.drawGameRegion(graphics, image, 0, 0, width, height, this.transforms[i18], i9, i6, 20);
                        graphics.setClip(clipX, clipY, i25, i24);
                        i13 = i23;
                        i11 = i24;
                        i12 = i17;
                        i10 = i25;
                    } else {
                        i6 = i22;
                        i7 = i18;
                        i8 = i16;
                        int i26 = clipWidth;
                        int i27 = clipHeight;
                        int i28 = i17;
                        if (i21 < i28) {
                            i9 = i21;
                            i10 = i26;
                            i11 = i27;
                            Utilities.drawGameRegion(graphics, image, 0, 0, width, height, this.transforms[i7], i21, i6, 20);
                            i13 = i23;
                            i12 = i28;
                        } else {
                            i9 = i21;
                            i10 = i26;
                            i11 = i27;
                            i12 = i28;
                            i13 = i23;
                        }
                    }
                    if (i13 <= i12 || i <= 0) {
                        i14 = i12;
                        i15 = i10;
                    } else {
                        int i29 = i9 - i3;
                        graphics.clipRect(i29, clipY, i - i29, i11);
                        i14 = i12;
                        Utilities.drawGameRegion(graphics, image, 0, 0, width, height, this.transforms[i7], i29, i6, 20);
                        i15 = i10;
                        graphics.setClip(clipX, clipY, i15, i11);
                    }
                } else {
                    i7 = i18;
                    i14 = i17;
                    i8 = i16;
                    i11 = clipHeight;
                    i15 = clipWidth;
                }
            } else {
                i7 = i18;
                i14 = i17;
                i8 = i16;
                i11 = clipHeight;
                i15 = clipWidth;
            }
            i18 = i7 + 1;
            clipWidth = i15;
            clipHeight = i11;
            i17 = i14;
            i16 = i8;
        }
    }

    @Override // com.hz.map.MapLayer
    public void fromBytes(DataInputStream dataInputStream) throws IOException {
        int i = dataInputStream.readShort();
        this.xs = new short[i];
        this.ys = new short[i];
        this.imagesIndex = new short[i];
        this.transforms = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.xs[i2] = dataInputStream.readShort();
            this.ys[i2] = dataInputStream.readShort();
            this.imagesIndex[i2] = Tool.byte2short(dataInputStream.readByte());
            this.transforms[i2] = dataInputStream.readByte();
        }
    }

    @Override // com.hz.map.MapLayer
    public void drawSmallMap(Graphics graphics) {
        Image image;
        short[] sArr = this.imagesIndex;
        if (sArr == null || sArr.length <= 0) {
            return;
        }
        int i = 0;
        while (true) {
            short[] sArr2 = this.imagesIndex;
            if (i >= sArr2.length) {
                return;
            }
            short s = sArr2[i];
            if (s >= 0 && (image = this.map.mapImages[s].getImage()) != null) {
                Utilities.drawThumbnail(graphics, image, 0, 0, image.getWidth(), image.getHeight(), this.transforms[i], 12, (this.xs[i] / 24) * 2, (this.ys[i] / 24) * 2, 20);
            }
            i++;
        }
    }
}
