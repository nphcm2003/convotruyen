package javax.microedition.lcdui;

import android.graphics.Paint;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes2.dex */
public class Font {
    public static final int FACE_MONOSPACE = 32;
    public static final int FACE_PROPORTIONAL = 64;
    public static final int FACE_SYSTEM = 0;
    public static final int FONT_INPUT_TEXT = 1;
    public static final int FONT_STATIC_TEXT = 0;
    public static final int SIZE_LARGE = 2;
    private static final int SIZE_LARGE_FONT = 20;
    public static final int SIZE_MEDIUM = 0;
    private static final int SIZE_MEDIUM_FONT = 16;
    public static final int SIZE_SMALL = 8;
    private static final int SIZE_SMALL_FONT = 12;
    public static final int STYLE_BOLD = 1;
    public static final int STYLE_ITALIC = 2;
    public static final int STYLE_PLAIN = 0;
    public static final int STYLE_UNDERLINED = 4;
    private int baseLine;
    private int fontHeight;
    Paint.FontMetricsInt fontMetricsInt;
    private int size;
    private Paint typefacePaint;

    private static int getPaintTextSize(int i) {
        if (i == 0) {
            return 16;
        }
        if (i == 2) {
            return 20;
        }
        if (i != 8) {
            return i;
        }
        return 12;
    }

    public int getFace() {
        return 0;
    }

    protected Font(int i) {
        this.size = i;
    }

    protected Font(Paint paint, int i) {
        setTypefacePaint(paint, i);
        this.size = i;
    }

    protected Font(Typeface typeface, int i) {
        this(createPaint(typeface), i);
    }

    private static Paint createPaint(Typeface typeface) {
        Paint paint = new Paint();
        paint.setTypeface(typeface);
        return paint;
    }

    public static Font getDefaultFont() {
        return new Font(Typeface.DEFAULT, 0);
    }

    public static Font getFont(int i) {
        return new Font(Typeface.DEFAULT, 0);
    }

    public static Font getFont(int i, int i2, int i3) {
        return getFont(new Font(i3), i, i2, i3);
    }

    protected static Font getFont(Font font, int i, int i2, int i3) {
        Typeface typeface;
        Typeface typeface2 = Typeface.MONOSPACE;
        if (i == -99 || i == 0) {
            typeface = Typeface.DEFAULT;
        } else if (i == 32) {
            typeface = Typeface.MONOSPACE;
        } else if (i == 64) {
            typeface = Typeface.SANS_SERIF;
        } else {
            throw new IllegalArgumentException("unknown face " + i);
        }
        int i4 = (i2 & 1) != 0 ? 1 : 0;
        if ((i2 & 2) != 0) {
            i4 |= 2;
        }
        int i5 = (i2 & 4) != 0 ? 8 : 0;
        Typeface typefaceCreate = Typeface.create(typeface, i4);
        Paint paint = new Paint(i5);
        paint.setTypeface(typefaceCreate);
        if (i == -99) {
            font.setTypefacePaint(paint, i3, false);
        } else {
            font.setTypefacePaint(paint, i3);
        }
        return font;
    }

    public int charWidth(char c) {
        return (int) this.typefacePaint.measureText("" + c);
    }

    public int charWidth(char[] cArr, int i, int i2) {
        return (int) this.typefacePaint.measureText(cArr, i, i2);
    }

    public int getBaselinePosition() {
        return this.baseLine;
    }

    public int getHeight() {
        return this.fontHeight;
    }

    public int getSize() {
        return this.size;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public int getStyle() {
        Typeface typeface = this.typefacePaint.getTypeface();
        boolean zIsBold = typeface.isBold();
        ?? r1 = zIsBold;
        if (typeface.isItalic()) {
            r1 = (zIsBold ? 1 : 0) | 2;
        }
        return this.typefacePaint.isUnderlineText() ? r1 | 4 : r1;
    }

    public Paint getTypefacePaint() {
        return this.typefacePaint;
    }

    public boolean isBold() {
        return this.typefacePaint.getTypeface().isBold();
    }

    public boolean isItalic() {
        return this.typefacePaint.getTypeface().isItalic();
    }

    public boolean isPlain() {
        return getStyle() == 0;
    }

    public boolean isUnderlined() {
        return this.typefacePaint.isUnderlineText();
    }

    public void setTypefacePaint(Paint paint, int i) {
        this.typefacePaint = paint;
        paint.setAntiAlias(true);
        this.typefacePaint.setTextSize(getPaintTextSize(i));
        this.fontMetricsInt = paint.getFontMetricsInt();
        int textSize = (int) this.typefacePaint.getTextSize();
        this.fontHeight = textSize;
        this.fontMetricsInt.leading = textSize / 2;
        this.fontHeight += this.fontMetricsInt.leading;
        int i2 = -this.fontMetricsInt.ascent;
        int i3 = this.fontMetricsInt.leading / 2;
        this.baseLine = i2;
    }

    public void setTypefacePaint(Paint paint, int i, boolean z) {
        this.typefacePaint = paint;
        paint.setAntiAlias(true);
        this.typefacePaint.setTextSize(getPaintTextSize(i));
        this.fontMetricsInt = paint.getFontMetricsInt();
        int textSize = (int) this.typefacePaint.getTextSize();
        this.fontHeight = textSize;
        this.fontMetricsInt.leading = textSize / 2;
        int i2 = this.fontHeight + this.fontMetricsInt.leading;
        if (!z) {
            i2 = this.fontHeight + 3;
        }
        this.fontHeight = i2;
        int i3 = -this.fontMetricsInt.ascent;
        int i4 = this.fontMetricsInt.leading / 2;
        this.baseLine = i3;
    }

    public int stringWidth(String str) {
        return (int) this.typefacePaint.measureText(str);
    }

    public int substringWidth(String str, int i, int i2) {
        return (int) this.typefacePaint.measureText(str, i, i2 - i);
    }
}
