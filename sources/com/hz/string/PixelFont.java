package com.hz.string;

import com.hz.common.Tool;
import com.hz.common.Utilities;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes2.dex */
public class PixelFont {
    public static final int END_OFFSET_EN = 126;
    public static final int FONT_SIZE_12 = 12;
    public static final int FONT_SIZE_14 = 14;
    public static final int FONT_SIZE_16 = 16;
    public static final int FONT_SIZE_20 = 20;
    public static final int START_OFFSET_EN = 32;
    private static Hashtable fontHash;
    private int bytePerRow_char;
    private int bytePerRow_en;
    private int fontHeight;
    private int fontWidth;
    private Hashtable reference;

    public static boolean isEnChar(char c) {
        return c >= ' ' && c <= '~';
    }

    private PixelFont(int i, int i2) {
        this.fontWidth = 12;
        this.fontHeight = 12;
        this.reference = null;
        this.reference = new Hashtable();
        this.fontWidth = i;
        this.fontHeight = i2;
        this.bytePerRow_char = (i / 8) + (i % 8 == 0 ? 0 : 1);
        int i3 = i / 2;
        this.bytePerRow_en = (i3 / 8) + (i3 % 8 != 0 ? 1 : 0);
    }

    private static final PixelFont getPixelFont(String str, int i, int i2) {
        byte[] bArr;
        InputStream resourceAsStream = Utilities.getResourceAsStream(Utilities.PATH_COMMON + str);
        if (resourceAsStream == null) {
            return null;
        }
        DataInputStream dataInputStream = new DataInputStream(resourceAsStream);
        PixelFont pixelFont = new PixelFont(i, i2);
        int iCharLength = pixelFont.charLength();
        int iEnLength = pixelFont.enLength();
        try {
            short s = dataInputStream.readShort();
            for (int i3 = 0; i3 < s; i3++) {
                char c = dataInputStream.readChar();
                Integer num = new Integer(c);
                if (isEnChar(c)) {
                    bArr = new byte[iEnLength];
                } else {
                    bArr = new byte[iCharLength];
                }
                dataInputStream.readFully(bArr);
                pixelFont.reference.put(num, bArr);
            }
            return pixelFont;
        } catch (Exception unused) {
            return null;
        } finally {
            Tool.safeCloseInputStream(resourceAsStream);
            Tool.safeCloseInputStream(dataInputStream);
        }
    }

    public byte[] getChar(char c) {
        Hashtable hashtable = this.reference;
        if (hashtable == null) {
            return null;
        }
        return (byte[]) hashtable.get(new Integer(c));
    }

    public int getHeight() {
        return this.fontHeight;
    }

    public int getFontWidth() {
        return this.fontWidth;
    }

    public int getBytePerRow() {
        return this.bytePerRow_char;
    }

    public int getBytePerRowEn() {
        return this.bytePerRow_en;
    }

    public int charLength() {
        return this.bytePerRow_char * this.fontHeight;
    }

    public int enLength() {
        return this.bytePerRow_en * this.fontHeight;
    }

    public static PixelFont getFont() {
        return getFont(12);
    }

    public static PixelFont getFont(int i) {
        if (fontHash == null) {
            fontHash = new Hashtable();
        }
        Integer num = new Integer(i);
        PixelFont pixelFont = (PixelFont) fontHash.get(num);
        if (pixelFont != null) {
            return pixelFont;
        }
        PixelFont pixelFont2 = getPixelFont(i + Utilities.NAME_SUFFIX_FONT, i, i);
        fontHash.put(num, pixelFont2);
        return pixelFont2;
    }

    public static void clear() {
        Hashtable hashtable = fontHash;
        if (hashtable != null) {
            hashtable.clear();
            fontHash = null;
            PixelString.RGBArray = null;
        }
    }
}
