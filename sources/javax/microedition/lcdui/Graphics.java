package javax.microedition.lcdui;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.core.view.ViewCompat;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class Graphics {
    public static final int BASELINE = 64;
    public static final int BOTTOM = 32;
    public static final int DOTTED = 1;
    public static final int HCENTER = 1;
    public static final int LEFT = 4;
    public static final int RIGHT = 8;
    public static final int SOLID = 0;
    public static final int TOP = 16;
    public static final int VCENTER = 2;
    private Bitmap bitmap;
    public android.graphics.Canvas canvas;
    Rect dstRect;
    private Font font;
    private Paint paint;
    PaintFlagsDrawFilter pfd;
    Rect srcRect;
    private int strokeStyle;
    Rect tmpRect;
    private int tx;
    private int ty;
    Matrix zoomMatrix;
    private static final Integer TRANS_MIRROR_ROT180 = 1;
    private static final Integer TRANS_MIRROR = 2;
    private static final Integer TRANS_ROT180 = 3;
    private static final Integer TRANS_MIRROR_ROT270 = 4;
    private static final Integer TRANS_ROT90 = 5;
    private static final Integer TRANS_ROT270 = 6;
    private static final Integer TRANS_MIRROR_ROT90 = 7;

    public void copyArea(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
    }

    public int getDisplayColor(int i) {
        return i;
    }

    public Graphics(Bitmap bitmap) {
        this(new android.graphics.Canvas(bitmap), bitmap);
    }

    public Graphics(android.graphics.Canvas canvas, Bitmap bitmap) {
        this.srcRect = new Rect();
        this.dstRect = new Rect();
        this.tmpRect = new Rect();
        setFont(Font.getDefaultFont());
        this.canvas = canvas;
        this.bitmap = bitmap;
        canvas.save();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x003c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0040  */
    /* JADX WARN: Code duplicated, block: B:33:0x0042  */
    /* JADX WARN: Code duplicated, block: B:35:0x0046  */
    /* JADX WARN: Code duplicated, block: B:38:0x004a  */
    /* JADX WARN: Code duplicated, block: B:39:0x004d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0050  */
    /* JADX WARN: Code duplicated, block: B:43:0x0056  */
    /* JADX WARN: Code duplicated, block: B:45:0x005c  */
    public static Point getAnchor(Bitmap bitmap, int i) {
        int i2;
        int i3;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (i == 0) {
            i = 20;
        }
        int i4 = 0;
        boolean z = ((i & 127) == i && (i & 64) == 0) ? false : true;
        if ((i & 16) != 0) {
            if ((i & 34) != 0) {
            }
            i3 = 0;
            if ((i & 4) != 0) {
                if ((i & 9) != 0) {
                    z = true;
                }
            } else if ((i & 8) != 0) {
                if ((i & 1) != 0) {
                    z = true;
                } else {
                    i4 = 0 - (width - 1);
                }
            } else if ((i & 1) != 0) {
                i4 = 0 - ((width - 1) >>> 1);
            } else {
                z = true;
            }
            if (z) {
                throw new IllegalArgumentException("Bad Anchor");
            }
            return new Point(i4, i3);
        }
        if ((i & 32) != 0) {
            if ((i & 2) == 0) {
                i2 = height - 1;
                i3 = 0 - i2;
            }
        } else if ((i & 2) != 0) {
            i2 = (height - 1) >>> 1;
            i3 = 0 - i2;
        }
        if ((i & 4) != 0) {
            if ((i & 9) != 0) {
                z = true;
            }
        } else if ((i & 8) != 0) {
            if ((i & 1) != 0) {
                z = true;
            } else {
                i4 = 0 - (width - 1);
            }
        } else if ((i & 1) != 0) {
            i4 = 0 - ((width - 1) >>> 1);
        } else {
            z = true;
        }
        if (z) {
            throw new IllegalArgumentException("Bad Anchor");
        }
        return new Point(i4, i3);
        z = true;
        i3 = 0;
        if ((i & 4) != 0) {
            if ((i & 9) != 0) {
                z = true;
            }
        } else if ((i & 8) != 0) {
            if ((i & 1) != 0) {
                z = true;
            } else {
                i4 = 0 - (width - 1);
            }
        } else if ((i & 1) != 0) {
            i4 = 0 - ((width - 1) >>> 1);
        } else {
            z = true;
        }
        if (z) {
            throw new IllegalArgumentException("Bad Anchor");
        }
        return new Point(i4, i3);
    }

    public static Bitmap getTransBitMap(Bitmap bitmap, int i) {
        if (i == 0) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        switch (i) {
            case 1:
                matrix.postScale(-1.0f, 1.0f);
                matrix.postRotate(180.0f);
                break;
            case 2:
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.postRotate(180.0f);
                break;
            case 4:
                matrix.postScale(-1.0f, 1.0f);
                matrix.postRotate(270.0f);
                break;
            case 5:
                matrix.postRotate(90.0f);
                break;
            case 6:
                matrix.postRotate(270.0f);
                break;
            case 7:
                matrix.postScale(-1.0f, 1.0f);
                matrix.postRotate(90.0f);
                break;
            default:
                throw new IllegalArgumentException("Bad transform");
        }
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public void clipRect(int i, int i2, int i3, int i4) {
        this.canvas.clipRect(i, i2, i3 + i, i4 + i2);
    }

    public void destroy() {
        this.canvas = null;
        this.bitmap = null;
        this.paint = null;
    }

    public void drawArc(int i, int i2, int i3, int i4, int i5, int i6) {
        this.canvas.drawArc(new RectF(i, i2, i + i3, i2 + i4), i5, i6, false, this.paint);
    }

    public void drawChar(char c, int i, int i2, int i3) {
        drawString(new String(new char[]{c}), i, i2, i3);
    }

    public void drawChars(char[] cArr, int i, int i2, int i3, int i4, int i5) {
        drawString(new String(cArr, i, i2), i3, i4, i5);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0023  */
    /* JADX WARN: Code duplicated, block: B:17:0x0027  */
    public void drawImage(Image image, int i, int i2, int i3) {
        int width;
        int height;
        if (i3 == 0) {
            i3 = 20;
        }
        if ((i3 & 8) != 0) {
            width = image.getWidth();
        } else {
            if ((i3 & 1) != 0) {
                width = image.getWidth() / 2;
            }
            if ((i3 & 32) != 0) {
                height = image.getHeight();
            } else {
                if ((i3 & 2) != 0) {
                    height = image.getHeight() / 2;
                }
                this.canvas.drawBitmap(image.getBitmap(), i, i2, this.paint);
            }
            i2 -= height;
            this.canvas.drawBitmap(image.getBitmap(), i, i2, this.paint);
        }
        i -= width;
        if ((i3 & 32) != 0) {
            height = image.getHeight();
        } else {
            if ((i3 & 2) != 0) {
                height = image.getHeight() / 2;
            }
            this.canvas.drawBitmap(image.getBitmap(), i, i2, this.paint);
        }
        i2 -= height;
        this.canvas.drawBitmap(image.getBitmap(), i, i2, this.paint);
    }

    public void drawZoomImage(Image image, int i, int i2, boolean z) {
        Bitmap bitmap;
        if (this.pfd == null) {
            this.pfd = new PaintFlagsDrawFilter(0, 3);
            this.paint.setFilterBitmap(true);
        }
        if (image == null || (bitmap = image.getBitmap()) == null) {
            return;
        }
        if (this.zoomMatrix == null) {
            this.zoomMatrix = new Matrix();
            float width = i / bitmap.getWidth();
            float height = i2 / bitmap.getHeight();
            if (z) {
                if (width > height) {
                    width = height;
                }
                if (height > width) {
                    height = width;
                }
            }
            this.zoomMatrix.postScale(width, height);
        }
        this.canvas.setDrawFilter(this.pfd);
        this.canvas.drawBitmap(bitmap, this.zoomMatrix, this.paint);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0023  */
    /* JADX WARN: Code duplicated, block: B:17:0x0027  */
    public void drawAndroidBitmap(Bitmap bitmap, int i, int i2, int i3) {
        int width;
        int height;
        if (i3 == 0) {
            i3 = 20;
        }
        if ((i3 & 8) != 0) {
            width = bitmap.getWidth();
        } else {
            if ((i3 & 1) != 0) {
                width = bitmap.getWidth() / 2;
            }
            if ((i3 & 32) != 0) {
                height = bitmap.getHeight();
            } else {
                if ((i3 & 2) != 0) {
                    height = bitmap.getHeight() / 2;
                }
                this.canvas.drawBitmap(bitmap, i, i2, this.paint);
            }
            i2 -= height;
            this.canvas.drawBitmap(bitmap, i, i2, this.paint);
        }
        i -= width;
        if ((i3 & 32) != 0) {
            height = bitmap.getHeight();
        } else {
            if ((i3 & 2) != 0) {
                height = bitmap.getHeight() / 2;
            }
            this.canvas.drawBitmap(bitmap, i, i2, this.paint);
        }
        i2 -= height;
        this.canvas.drawBitmap(bitmap, i, i2, this.paint);
    }

    public void drawLine(int i, int i2, int i3, int i4) {
        if (i > i3) {
            i++;
        } else {
            i3++;
        }
        if (i2 > i4) {
            i2++;
        } else {
            i4++;
        }
        this.canvas.drawLine(i, i2, i3, i4, this.paint);
    }

    public void drawLine2(int i, int i2, int i3, int i4) {
        this.canvas.drawLine(i, i2, i3, i4, this.paint);
    }

    public void drawRGB(int[] iArr, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        this.canvas.drawBitmap(iArr, i, i2 == 0 ? i5 : i2, i3, i4, i5, i6, z, this.paint);
    }

    public void drawRect(int i, int i2, int i3, int i4) {
        Paint paint = new Paint(this.paint);
        paint.setStyle(Paint.Style.STROKE);
        this.canvas.drawRect(i, i2, i + i3 + 1, i2 + i4 + 1, paint);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:12:0x001e A[PHI: r0 r6 r7
  0x001e: PHI (r0v7 android.graphics.Bitmap) = 
  (r0v2 android.graphics.Bitmap)
  (r0v4 android.graphics.Bitmap)
  (r0v4 android.graphics.Bitmap)
  (r0v4 android.graphics.Bitmap)
  (r0v4 android.graphics.Bitmap)
 binds: [B:11:0x001c, B:20:0x0047, B:29:0x0085, B:28:0x007d, B:27:0x006e] A[DONT_GENERATE, DONT_INLINE]
  0x001e: PHI (r6v14 int) = (r6v0 int), (r6v0 int), (r6v0 int), (r6v2 int), (r6v3 int) binds: [B:11:0x001c, B:20:0x0047, B:29:0x0085, B:28:0x007d, B:27:0x006e] A[DONT_GENERATE, DONT_INLINE]
  0x001e: PHI (r7v10 int) = (r7v0 int), (r7v0 int), (r7v1 int), (r7v0 int), (r7v2 int) binds: [B:11:0x001c, B:20:0x0047, B:29:0x0085, B:28:0x007d, B:27:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c3  */
    public void drawRegion(Image image, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int height;
        int i9;
        int i10;
        if (i + i3 > image.getWidth() || i2 + i4 > image.getHeight() || i3 < 0 || i4 < 0 || i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Area out of Image");
        }
        Bitmap bitmap = image.getBitmap();
        if (i5 != 0) {
            if (image.transBuffer == null) {
                image.transBuffer = new HashMap();
            }
            Integer transformInteger = getTransformInteger(i5);
            Object obj = image.transBuffer.get(transformInteger);
            if (obj == null) {
                bitmap = getTransBitMap(bitmap, i5);
                image.transBuffer.put(transformInteger, bitmap);
            } else {
                bitmap = (Bitmap) obj;
            }
            switch (i5) {
                case 1:
                    i2 = (image.getHeight() - i2) - i4;
                    i4 = i3;
                    i3 = i4;
                    break;
                case 2:
                    i = (image.getWidth() - i) - i3;
                    i4 = i3;
                    i3 = i4;
                    break;
                case 3:
                    i = (image.getWidth() - i) - i3;
                    i2 = (image.getHeight() - i2) - i4;
                    i4 = i3;
                    i3 = i4;
                    break;
                case 4:
                    i2 = i;
                    i = i2;
                    break;
                case 5:
                    height = (image.getHeight() - i2) - i4;
                    i2 = i;
                    i = height;
                    break;
                case 6:
                    i = (image.getWidth() - i) - i3;
                    i2 = i;
                    i = i2;
                    break;
                case 7:
                    height = (image.getHeight() - i2) - i4;
                    i = (image.getWidth() - i) - i3;
                    i2 = i;
                    i = height;
                    break;
                default:
                    i4 = i3;
                    i3 = i4;
                    break;
            }
        } else {
            i4 = i3;
            i3 = i4;
        }
        if (i8 == 0) {
            i8 = 20;
        }
        boolean z = ((i8 & 127) == i8 && (i8 & 64) == 0) ? false : true;
        if ((i8 & 16) != 0) {
            if ((i8 & 34) != 0) {
                z = true;
            }
        } else if ((i8 & 32) != 0) {
            if ((i8 & 2) != 0) {
                z = true;
            } else {
                i9 = i3 - 1;
                i7 -= i9;
            }
        } else if ((i8 & 2) != 0) {
            i9 = i3 >>> 1;
            i7 -= i9;
        } else {
            z = true;
        }
        if ((i8 & 4) != 0) {
            if ((i8 & 9) != 0) {
                z = true;
            }
        } else if ((i8 & 8) != 0) {
            if ((i8 & 1) != 0) {
                z = true;
            } else {
                i10 = i4 - 1;
                i6 -= i10;
            }
        } else if ((i8 & 1) != 0) {
            i10 = i4 >>> 1;
            i6 -= i10;
        } else {
            z = true;
        }
        if (z) {
            throw new IllegalArgumentException("Bad Anchor");
        }
        if (i == 0 && i2 == 0 && i4 == image.getWidth() && i3 == image.getHeight()) {
            this.canvas.drawBitmap(bitmap, i6, i7, this.paint);
            return;
        }
        this.srcRect.set(i, i2, i + i4, i2 + i3);
        this.dstRect.set(i6, i7, i4 + i6, i3 + i7);
        this.canvas.drawBitmap(bitmap, this.srcRect, this.dstRect, this.paint);
    }

    private static Integer getTransformInteger(int i) {
        switch (i) {
            case 1:
                return TRANS_MIRROR_ROT180;
            case 2:
                return TRANS_MIRROR;
            case 3:
                return TRANS_ROT180;
            case 4:
                return TRANS_MIRROR_ROT270;
            case 5:
                return TRANS_ROT90;
            case 6:
                return TRANS_ROT270;
            case 7:
                return TRANS_MIRROR_ROT90;
            default:
                return null;
        }
    }

    public void drawRegion2(Image image, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i + i3 > image.getWidth() || i2 + i4 > image.getHeight() || i3 < 0 || i4 < 0 || i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Area out of Image");
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(image.getBitmap(), i, i2, i3, i4);
        if (i5 != 0) {
            int i9 = ((i << 24) & ViewCompat.MEASURED_STATE_MASK) | ((i2 << 16) & 16711680) | ((i3 << 8) & 65280) | (i5 & 7);
            if (image.transBuffer == null) {
                image.transBuffer = new HashMap();
            }
            Integer num = new Integer(i9);
            Object obj = image.transBuffer.get(num);
            if (obj == null) {
                bitmapCreateBitmap = getTransBitMap(bitmapCreateBitmap, i5);
                image.transBuffer.put(num, bitmapCreateBitmap);
            } else {
                bitmapCreateBitmap = (Bitmap) obj;
            }
        }
        drawAndroidBitmap(bitmapCreateBitmap, i6, i7, i8);
    }

    public void drawRegionOld(Image image, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i + i3 > image.getWidth() || i2 + i4 > image.getHeight() || i3 < 0 || i4 < 0 || i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Area out of Image");
        }
        Bitmap transBitMap = getTransBitMap(Bitmap.createBitmap(image.getBitmap(), i, i2, i3, i4), i5);
        Point anchor = getAnchor(transBitMap, i8);
        int i9 = i6 + anchor.x;
        int i10 = i7 + anchor.y;
        this.canvas.drawBitmap(transBitMap, (Rect) null, new RectF(i9, i10, transBitMap.getWidth() + i9, transBitMap.getHeight() + i10), this.paint);
    }

    public void drawRoundRect(int i, int i2, int i3, int i4, int i5, int i6) {
        RectF rectF = new RectF(i, i2, i + i3, i2 + i4);
        float strokeWidth = this.paint.getStrokeWidth();
        this.paint.setStrokeWidth(1.0653532E9f);
        this.canvas.drawRoundRect(rectF, i5, i6, this.paint);
        this.paint.setStrokeWidth(strokeWidth);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    public void drawString(String str, int i, int i2, int i3) {
        float f;
        float fMeasureText;
        int i4;
        if (i3 == 0) {
            i3 = 20;
        }
        int i5 = i3 & 13;
        if (i5 == 1) {
            f = i;
            fMeasureText = this.paint.measureText(str) / 2.0f;
        } else {
            if (i5 == 8) {
                f = i;
                fMeasureText = this.paint.measureText(str);
            }
            if (this.font == null) {
                this.font = Font.getDefaultFont();
            }
            i4 = i3 & 114;
            if (i4 != 16) {
                i2 += this.font.getBaselinePosition();
            } else if (i4 == 32) {
                i2 -= this.font.getHeight() - this.font.getBaselinePosition();
            }
            this.canvas.drawText(str, i, i2, this.paint);
        }
        i = (int) (f - fMeasureText);
        if (this.font == null) {
            this.font = Font.getDefaultFont();
        }
        i4 = i3 & 114;
        if (i4 != 16) {
            i2 += this.font.getBaselinePosition();
        } else if (i4 == 32) {
            i2 -= this.font.getHeight() - this.font.getBaselinePosition();
        }
        this.canvas.drawText(str, i, i2, this.paint);
    }

    public void drawSubstring(String str, int i, int i2, int i3, int i4, int i5) {
        drawString(str.substring(i, i2), i3, i4, i5);
    }

    public void fillArc(int i, int i2, int i3, int i4, int i5, int i6) {
        this.canvas.drawArc(new RectF(i, i2, i + i3, i2 + i4), i5, i6, false, this.paint);
    }

    public void fillRect(int i, int i2, int i3, int i4) {
        this.canvas.drawRect(i, i2, i + i3, i2 + i4, this.paint);
    }

    public void fillRoundRect(int i, int i2, int i3, int i4, int i5, int i6) {
        this.canvas.drawRoundRect(new RectF(i, i2, i + i3, i2 + i4), i5, i6, this.paint);
    }

    public void fillTriangle(int i, int i2, int i3, int i4, int i5, int i6) {
        Path path = new Path();
        float f = i;
        float f2 = i2;
        path.moveTo(f, f2);
        path.lineTo(i3, i4);
        path.lineTo(i5, i6);
        path.lineTo(f, f2);
        this.canvas.drawPath(path, this.paint);
    }

    Bitmap getBitmap() {
        return this.bitmap;
    }

    public int getBlueComponent() {
        return this.paint.getColor() & 255;
    }

    public android.graphics.Canvas getCanvas() {
        return this.canvas;
    }

    public int getClipHeight() {
        return this.canvas.getClipBounds().height();
    }

    public int getClipWidth() {
        return this.canvas.getClipBounds().width();
    }

    public int getClipX() {
        return this.canvas.getClipBounds().left;
    }

    public int getClipY() {
        return this.canvas.getClipBounds().top;
    }

    public int getColor() {
        return this.paint.getColor();
    }

    public Font getFont() {
        return this.font;
    }

    public int getGrayScale() {
        return ((getRedComponent() + getGreenComponent()) + getBlueComponent()) / 3;
    }

    public int getGreenComponent() {
        return (this.paint.getColor() >>> 8) & 255;
    }

    public int getRedComponent() {
        return (this.paint.getColor() >>> 16) & 255;
    }

    public int getStrokeStyle() {
        return this.strokeStyle;
    }

    public int getTranslateX() {
        return this.tx;
    }

    public int getTranslateY() {
        return this.ty;
    }

    public void setClip(int i, int i2, int i3, int i4) {
        try {
            this.canvas.restore();
        } catch (Exception unused) {
        }
        this.canvas.save();
        this.canvas.clipRect(i, i2, i3 + i, i4 + i2);
    }

    public void setColor(int i) {
        if ((i >> 24) == 0) {
            i |= ViewCompat.MEASURED_STATE_MASK;
        }
        this.paint.setColor(i);
    }

    public void setColor(int i, int i2, int i3) {
        this.paint.setARGB(255, i, i2, i3);
    }

    public void setFont(Font font) {
        Paint typefacePaint = font.getTypefacePaint();
        Paint paint = this.paint;
        if (paint != null) {
            paint.setTypeface(typefacePaint.getTypeface());
            this.paint.setTextSize(typefacePaint.getTextSize());
            this.paint.setUnderlineText(typefacePaint.isUnderlineText());
        } else {
            this.paint = new Paint(typefacePaint);
        }
        this.font = font;
    }

    public void setGrayScale(int i) {
        setColor(i | (i << 16) | (i << 7));
    }

    public void setStrokeStyle(int i) {
        this.strokeStyle = i;
    }

    public void translate(int i, int i2) {
        this.tx += i;
        this.ty += i2;
        this.canvas.translate(i, i2);
    }
}
