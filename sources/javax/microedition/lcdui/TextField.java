package javax.microedition.lcdui;

import android.app.Activity;
import android.content.Context;
import android.text.InputFilter;
import android.text.method.ArrowKeyMovementMethod;
import android.text.method.PasswordTransformationMethod;
import android.text.method.SingleLineTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lori.android.lcdui.Focusable;
import com.lori.android.lcdui.Toolkit;
import javax.microedition.midlet.MIDlet;

/* JADX INFO: loaded from: classes2.dex */
public class TextField extends Item implements Runnable, Focusable {
    public static final int ANY = 0;
    public static final int DECIMAL = 5;
    public static final int EMAILADDR = 1;
    public static final int INITIAL_CAPS_SENTENCE = 2097152;
    public static final int INITIAL_CAPS_WORD = 1048576;
    public static final int NON_PREDICTIVE = 524288;
    public static final int NUMERIC = 2;
    public static final int PASSWORD = 65536;
    public static final int PHONENUMBER = 3;
    public static final int SENSITIVE = 262144;
    public static final int UNEDITABLE = 131072;
    public static final int URL = 4;
    private static StringBuffer tempText = new StringBuffer();
    private int constraints;
    private String label;
    private TextView labelView;
    private int maxSize;
    private MIDlet midlet;
    private String text;
    private EditText textView;
    private View view;

    public TextField(String str, String str2, int i, int i2) {
        this.label = str;
        this.text = str2;
        this.maxSize = i;
        this.constraints = i2;
    }

    public static EditText createTextView(int i, Context context) {
        TransformationMethod singleLineTransformationMethod;
        ArrowKeyMovementMethod arrowKeyMovementMethod = new ArrowKeyMovementMethod();
        if (i == 65536) {
            singleLineTransformationMethod = new PasswordTransformationMethod();
        } else {
            singleLineTransformationMethod = new SingleLineTransformationMethod();
        }
        EditText editText = new EditText(context);
        editText.setMovementMethod(arrowKeyMovementMethod);
        editText.setTransformationMethod(singleLineTransformationMethod);
        return editText;
    }

    @Override // javax.microedition.lcdui.Item
    public void dispose() {
        this.text = this.textView.getText().toString();
        this.view = null;
        this.textView = null;
        this.labelView = null;
    }

    public int getCaretPosition() {
        return this.textView.getSelectionStart();
    }

    public int getConstraints() {
        return this.constraints;
    }

    @Override // javax.microedition.lcdui.Item
    public String getLabel() {
        return this.label;
    }

    public int getMaxSize() {
        return this.maxSize;
    }

    public String getString() {
        EditText editText = this.textView;
        if (editText != null) {
            return editText.getText().toString();
        }
        return this.text;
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
        MIDlet.DEFAULT_TOOLKIT.setDefualTypeface(this.labelView);
        EditText editTextCreateTextView = createTextView(this.constraints, activity);
        editTextCreateTextView.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.maxSize)});
        int i = this.constraints;
        if (i == 1) {
            editTextCreateTextView.setInputType(1);
        } else if (i == 2) {
            editTextCreateTextView.setInputType(2);
        } else if (i == 3) {
            editTextCreateTextView.setInputType(3);
        } else if (i == 4) {
            editTextCreateTextView.setInputType(4);
        } else if (i == 5) {
            editTextCreateTextView.setInputType(5);
        } else if (i == 131072) {
            editTextCreateTextView.setInputType(131072);
        } else if (i == 262144) {
            editTextCreateTextView.setInputType(262144);
        } else if (i == 524288) {
            editTextCreateTextView.setInputType(524288);
        } else if (i == 1048576) {
            editTextCreateTextView.setInputType(1048576);
        } else if (i == 2097152) {
            editTextCreateTextView.setInputType(2097152);
        }
        this.textView = editTextCreateTextView;
        MIDlet.DEFAULT_TOOLKIT.setDefualTypeface(this.textView);
        this.textView.setFocusable(true);
        this.labelView.setText(this.label);
        this.textView.setText(this.text);
        linearLayout.addView(this.labelView);
        linearLayout.addView(this.textView);
        this.view = linearLayout;
        this.labelView = this.labelView;
        this.textView = this.textView;
        linearLayout.setPadding(0, 0, 0, 10);
    }

    @Override // com.lori.android.lcdui.Focusable
    public void requestFocus() {
        this.textView.requestFocus();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.labelView.setText(this.label);
    }

    public void setConstraints(int i) {
        this.constraints = i;
    }

    @Override // javax.microedition.lcdui.Item
    public void setLabel(String str) {
        this.label = str;
        if (this.labelView != null) {
            this.midlet.getHandler().post(this);
        }
    }

    public void setMaxSize(int i) {
        this.maxSize = i;
    }

    public void setString(String str) {
        this.text = str;
        EditText editText = this.textView;
        if (editText != null) {
            editText.setText(str);
        }
        Log.d("", "TextField.setString(" + str + ")");
    }

    public void setThreadString(String str) {
        this.text = str;
        MIDlet mIDlet = this.midlet;
        if (mIDlet == null || this.textView == null) {
            return;
        }
        mIDlet.getHandler().post(new Runnable() { // from class: javax.microedition.lcdui.TextField.1
            @Override // java.lang.Runnable
            public void run() {
                TextField.this.textView.setText(TextField.this.text);
            }
        });
    }

    public void insert(String str, int i) {
        insert(str.toCharArray(), 0, str.length(), i);
    }

    public void insert(char[] cArr, int i, int i2, int i3) {
        if (this.textView == null) {
            return;
        }
        if (cArr == null) {
            throw new NullPointerException("data is null!");
        }
        StringBuffer stringBuffer = tempText;
        stringBuffer.delete(0, stringBuffer.length());
        tempText.append(this.textView.getText().toString());
        if (i < 0 || i > cArr.length || i + i2 > cArr.length || i3 < 0 || i3 > tempText.length()) {
            throw new IllegalArgumentException("Illegal arguments!");
        }
        if ("".equals(tempText.toString())) {
            setString(String.valueOf(cArr, i, i2));
        } else {
            tempText.insert(i3, cArr, i, i2);
            setString(tempText.toString());
        }
    }
}
