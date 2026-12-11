package javax.microedition.lcdui;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import javax.microedition.midlet.MIDlet;

/* JADX INFO: loaded from: classes2.dex */
public class TextBox extends Screen implements Runnable {
    private int constraints;
    private int maxSize;
    private MIDlet midlet;
    private String text;
    private TextView textView;
    private String title;

    public TextBox(String str, String str2, int i, int i2) {
        this.title = str;
        this.text = str2;
        this.maxSize = i;
        this.constraints = i2;
    }

    @Override // javax.microedition.lcdui.Displayable
    public void disposeDisplayable() {
        this.textView = null;
        this.midlet = null;
    }

    public int getConstraints() {
        return this.constraints;
    }

    public int getMaxSize() {
        return this.maxSize;
    }

    public String getString() {
        TextView textView = this.textView;
        if (textView != null) {
            return textView.getText().toString();
        }
        return this.text;
    }

    @Override // javax.microedition.lcdui.Displayable
    public View getView() {
        return this.textView;
    }

    @Override // javax.microedition.lcdui.Displayable
    public void initDisplayable(MIDlet mIDlet) {
        this.midlet = mIDlet;
        EditText editTextCreateTextView = TextField.createTextView(this.constraints, mIDlet.getActivity());
        editTextCreateTextView.setText(this.text);
        this.textView = editTextCreateTextView;
        MIDlet.DEFAULT_TOOLKIT.setDefualTypeface(editTextCreateTextView);
    }

    @Override // java.lang.Runnable
    public void run() {
        TextView textView = this.textView;
        if (textView != null) {
            textView.setText(this.text);
        }
    }

    public void setConstraints(int i) {
        this.constraints = i;
    }

    public void setMaxSize(int i) {
        this.maxSize = i;
    }

    public void setString(String str) {
        this.text = str;
        if (this.textView != null) {
            this.midlet.getHandler().post(this);
        }
    }
}
