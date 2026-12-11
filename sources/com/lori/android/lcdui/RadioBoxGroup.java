package com.lori.android.lcdui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.lori.app.PipActivity;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;

/* JADX INFO: loaded from: classes2.dex */
public class RadioBoxGroup extends GroupItem {
    private RadioGroup RadioBoxList;
    private int fitPolicy;
    private MIDlet midlet;
    private TextView titleView;
    private LinearLayout view;

    @Override // javax.microedition.lcdui.Item
    public void dispose() {
    }

    @Override // javax.microedition.lcdui.Choice
    public Font getFont(int i) {
        return null;
    }

    @Override // javax.microedition.lcdui.Choice
    public Image getImage(int i) {
        return null;
    }

    @Override // javax.microedition.lcdui.Choice
    public void setFont(int i, Font font) {
    }

    public RadioBoxGroup(String str) {
        super(str);
        this.RadioBoxList = new RadioGroup(MIDlet.DEFAULT_ACTIVITY);
        TextView textView = new TextView(MIDlet.DEFAULT_ACTIVITY);
        this.titleView = textView;
        textView.setText(str);
        MIDlet.DEFAULT_TOOLKIT.setDefualTypeface(this.titleView);
        LinearLayout linearLayout = (LinearLayout) MIDlet.DEFAULT_TOOLKIT.inflate(MIDlet.DEFAULT_TOOLKIT.getResourceId("layout.linearlayout"));
        this.view = linearLayout;
        linearLayout.addView(this.titleView);
        this.view.addView(this.RadioBoxList);
    }

    public RadioBoxGroup(String str, int i) {
        this(str);
    }

    public RadioBoxGroup(String str, String[] strArr, Image[] imageArr) {
        this(str);
        for (int i = 0; i < strArr.length; i++) {
            if (imageArr == null) {
                append(strArr[i], null);
            } else {
                append(strArr[i], imageArr[i]);
            }
        }
    }

    private RadioButton getRadioBox(int i) {
        return (RadioButton) this.RadioBoxList.getChildAt(i);
    }

    @Override // javax.microedition.lcdui.Choice
    public int append(String str, Image image) {
        insert(this.RadioBoxList.getChildCount(), str, image);
        return this.RadioBoxList.getChildCount() - 1;
    }

    @Override // javax.microedition.lcdui.Choice
    public void delete(int i) {
        this.RadioBoxList.removeViewAt(i);
    }

    @Override // javax.microedition.lcdui.Choice
    public void deleteAll() {
        this.RadioBoxList.removeAllViews();
    }

    @Override // javax.microedition.lcdui.Choice
    public int getFitPolicy() {
        return this.fitPolicy;
    }

    @Override // javax.microedition.lcdui.Choice
    public int getSelectedFlags(boolean[] zArr) {
        zArr[this.RadioBoxList.getCheckedRadioButtonId()] = true;
        return this.RadioBoxList.getCheckedRadioButtonId();
    }

    @Override // javax.microedition.lcdui.Choice
    public int getSelectedIndex() {
        return this.RadioBoxList.getCheckedRadioButtonId();
    }

    @Override // javax.microedition.lcdui.Choice
    public String getString(int i) {
        return getRadioBox(i).getText().toString();
    }

    @Override // javax.microedition.lcdui.Item
    public View getView() {
        return this.view;
    }

    @Override // javax.microedition.lcdui.Item
    public void init(MIDlet mIDlet, ViewGroup viewGroup) {
        this.midlet = mIDlet;
        mIDlet.getActivity();
        Toolkit toolkit = mIDlet.getToolkit();
    }

    @Override // javax.microedition.lcdui.Choice
    public void insert(int i, String str, Image image) {
        if (i < 0 || i > this.RadioBoxList.getChildCount()) {
            throw new IndexOutOfBoundsException();
        }
        str.getClass();
        RadioButton radioButton = new RadioButton(MIDlet.DEFAULT_ACTIVITY);
        radioButton.setId(this.RadioBoxList.getChildCount());
        radioButton.setText(str);
        this.RadioBoxList.addView(radioButton, i, new LinearLayout.LayoutParams(-1, -1));
        MIDlet.DEFAULT_TOOLKIT.setDefualTypeface(radioButton);
        if (this.RadioBoxList.getChildCount() == 1) {
            setSelectedIndex(0, true);
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public boolean isSelected(int i) {
        return getRadioBox(i).isSelected();
    }

    @Override // javax.microedition.lcdui.Choice
    public void set(int i, String str, Image image) {
        getRadioBox(i).setText(str);
    }

    @Override // javax.microedition.lcdui.Choice
    public void setFitPolicy(int i) {
        this.fitPolicy = i;
    }

    @Override // javax.microedition.lcdui.Choice
    public void setSelectedFlags(boolean[] zArr) {
        int i = 0;
        for (int i2 = 0; i2 < zArr.length; i2++) {
            if (zArr[i2]) {
                i = i2;
                break;
            }
        }
        this.RadioBoxList.check(i);
    }

    @Override // javax.microedition.lcdui.Choice
    public void setSelectedIndex(int i, boolean z) {
        if (z) {
            final RadioGroup radioGroup = this.RadioBoxList;
            final int id = getRadioBox(i).getId();
            PipActivity.DEFAULT_ACTIVITY.getHandler().post(new Runnable() { // from class: com.lori.android.lcdui.RadioBoxGroup.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        radioGroup.check(id);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public int size() {
        return this.RadioBoxList.getChildCount();
    }
}
