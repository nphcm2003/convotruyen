package javax.microedition.lcdui;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lori.android.lcdui.Toolkit;
import javax.microedition.midlet.MIDlet;

/* JADX INFO: loaded from: classes2.dex */
public class ImageItem extends Item {
    public static final int LAYOUT_CENTER = 3;
    public static final int LAYOUT_DEFAULT = 0;
    public static final int LAYOUT_LEFT = 1;
    public static final int LAYOUT_NEWLINE_AFTER = 512;
    public static final int LAYOUT_NEWLINE_BEFORE = 256;
    public static final int LAYOUT_RIGHT = 2;
    String altText;
    private int appearanceMode;
    Image img;
    private TextView labelView;
    private MIDlet midlet;
    private View view;

    int getHeight() {
        return 0;
    }

    int paint(Graphics graphics) {
        return 0;
    }

    int traverse(int i, int i2, int i3, boolean z) {
        return 0;
    }

    public ImageItem(String str, Image image, int i, String str2) {
        this(str, image, i, str2, 0);
    }

    public ImageItem(String str, Image image, int i, String str2, int i2) {
        super(str);
        setLayout(i);
        if (i2 != 0 && i2 != 2 && i2 != 1) {
            throw new IllegalArgumentException();
        }
        setImage(image);
        this.altText = str2;
        this.appearanceMode = i2;
    }

    public String getAltText() {
        return this.altText;
    }

    public int getAppearanceMode() {
        return this.appearanceMode;
    }

    public Image getImage() {
        return this.img;
    }

    @Override // javax.microedition.lcdui.Item
    public int getLayout() {
        return super.getLayout();
    }

    public void setAltText(String str) {
        this.altText = str;
    }

    public void setImage(Image image) {
        this.img = image;
    }

    @Override // javax.microedition.lcdui.Item
    public void setLayout(int i) {
        super.setLayout(i);
    }

    public String toString() {
        return "ImageItem";
    }

    @Override // javax.microedition.lcdui.Item
    public void dispose() {
        this.view = null;
    }

    @Override // javax.microedition.lcdui.Item
    public View getView() {
        return this.view;
    }

    @Override // javax.microedition.lcdui.Item
    public void init(MIDlet mIDlet, ViewGroup viewGroup) {
        this.midlet = mIDlet;
        Activity activity = mIDlet.getActivity();
        Toolkit toolkit = mIDlet.getToolkit();
        LinearLayout linearLayout = (LinearLayout) toolkit.inflate(toolkit.getResourceId("layout.midpform"));
        this.labelView = new TextView(activity);
        this.labelView.setText(getLabel());
        linearLayout.addView(this.labelView);
        ImageView imageView = new ImageView(activity);
        imageView.setImageBitmap(this.img.getBitmap());
        linearLayout.addView(imageView);
        this.view = linearLayout;
        linearLayout.setPadding(0, 0, 0, 10);
    }
}
