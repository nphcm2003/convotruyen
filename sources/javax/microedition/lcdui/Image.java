package javax.microedition.lcdui;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.lori.app.PipActivity;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class Image {
    private Bitmap bitmap;
    private int bitmapH;
    private int bitmapW;
    public HashMap transBuffer = null;

    public Image(Bitmap bitmap) {
        this.bitmap = bitmap;
        this.bitmapW = bitmap.getWidth();
        this.bitmapH = this.bitmap.getHeight();
    }

    public static Image createImage(int i, int i2) {
        return new Image(Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888));
    }

    public static Image createImage(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            throw new IOException("stream is null!");
        }
        return new Image(BitmapFactory.decodeStream(inputStream));
    }

    public static Image createImage(String str) throws IOException {
        InputStream resourceAsStream = PipActivity.DEFAULT_ACTIVITY.getClass().getClassLoader().getResourceAsStream("assets" + str);
        if (resourceAsStream == null) {
            throw new IOException("Not found " + str);
        }
        return createImage(resourceAsStream);
    }

    public static Image createImage(Image image, int i, int i2, int i3, int i4, int i5) {
        return new Image(Graphics.getTransBitMap(Bitmap.createBitmap(image.bitmap, i, i2, i3, i4), i5));
    }

    public static Image createImage(byte[] bArr, int i, int i2) {
        return new Image(BitmapFactory.decodeByteArray(bArr, i, i2));
    }

    public static final Image createRGBImage(int[] iArr, int i, int i2, boolean z) {
        Bitmap.Config config;
        if (z) {
            config = Bitmap.Config.ARGB_4444;
        } else {
            config = Bitmap.Config.RGB_565;
        }
        return new Image(Bitmap.createBitmap(iArr, i, i2, config));
    }

    public Bitmap getBitmap() {
        return this.bitmap;
    }

    public Graphics getGraphics() {
        return new Graphics(this.bitmap);
    }

    public int getHeight() {
        return this.bitmapH;
    }

    public void getRGB(int[] iArr, int i, int i2, int i3, int i4, int i5, int i6) {
        this.bitmap.getPixels(iArr, i, i2, i3, i4, i5, i6);
    }

    public int getWidth() {
        return this.bitmapW;
    }
}
