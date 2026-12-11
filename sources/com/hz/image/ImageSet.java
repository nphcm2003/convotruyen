package com.hz.image;

import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.sprite.FragmentFile;
import java.io.DataInputStream;
import java.io.InputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class ImageSet extends FragmentFile {
    public static final short CHAR_NUM0 = 48;
    public static final short CHAR_NUM9 = 57;

    public ImageSet(short s) {
        super(s);
    }

    public static ImageSet createImageSet(String str, short s) throws Throwable {
        DataInputStream dataInputStream;
        DataInputStream dataInputStream2 = null;
        try {
            InputStream resourceAsStream = Utilities.getResourceAsStream(str + ((int) s) + Utilities.NAME_SUFFIX_FRAGMENT);
            if (resourceAsStream != null) {
                dataInputStream = new DataInputStream(resourceAsStream);
                try {
                    ImageSet imageSet = new ImageSet(s);
                    imageSet.loadImage(str, s);
                    imageSet.fromBytes(dataInputStream, true);
                    Tool.safeCloseInputStream(dataInputStream);
                    return imageSet;
                } catch (Exception unused) {
                } catch (Throwable th) {
                    th = th;
                    dataInputStream2 = dataInputStream;
                    Tool.safeCloseInputStream(dataInputStream2);
                    throw th;
                }
            } else {
                Tool.safeCloseInputStream(null);
                return null;
            }
        } catch (Exception unused2) {
            dataInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
        Tool.safeCloseInputStream(dataInputStream);
        return null;
    }

    public Image getImage() {
        if (this.gameImage == null) {
            return null;
        }
        return this.gameImage.getImage();
    }

    public int getFrameWidth(int i) {
        if (this.widthCoords != null && i >= 0 && i < this.widthCoords.length) {
            return this.widthCoords[i];
        }
        return 0;
    }

    public int getFrameHeight(int i) {
        if (this.heightCoords != null && i >= 0 && i < this.heightCoords.length) {
            return this.heightCoords[i];
        }
        return 0;
    }

    public void drawFrame(Graphics graphics, int i, int i2, int i3, int i4, int i5) {
        super.draw(graphics, i, i2, i3, false, Utilities.getTranslate((byte) i4), i5);
    }

    public void drawTopLeftFrame(Graphics graphics, int i, int i2, int i3) {
        drawFrame(graphics, i, i2, i3, 0, 20);
    }

    public void drawHVFrame(Graphics graphics, int i, int i2, int i3) {
        drawFrame(graphics, i, i2, i3, 0, 3);
    }
}
