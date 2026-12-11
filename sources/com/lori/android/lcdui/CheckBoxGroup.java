package com.lori.android.lcdui;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;
import vn.cmn.bokinhvan.R;

/* JADX INFO: loaded from: classes2.dex */
public class CheckBoxGroup extends GroupItem {
    private ArrayAdapter checkBoxAdpt;
    private int fitPolicy;
    private int highlightedItemIndex;
    private ListView listView;
    private MIDlet midlet;
    private int numOfItems;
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

    public CheckBoxGroup(String str) {
        super(str);
        this.numOfItems = 0;
        this.highlightedItemIndex = -1;
        Activity activity = MIDlet.DEFAULT_ACTIVITY;
        this.listView = new ListView(activity);
        Activity activity2 = MIDlet.DEFAULT_ACTIVITY;
        ArrayAdapter arrayAdapter = new ArrayAdapter(activity, R.attr.actionButtonStyle) { // from class: com.lori.android.lcdui.CheckBoxGroup.1
            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i, View view, ViewGroup viewGroup) {
                return (View) getItem(i);
            }
        };
        this.checkBoxAdpt = arrayAdapter;
        this.listView.setAdapter((ListAdapter) arrayAdapter);
        this.titleView = new TextView(MIDlet.DEFAULT_ACTIVITY);
        MIDlet.DEFAULT_TOOLKIT.setDefualTypeface(this.titleView);
        this.view = (LinearLayout) MIDlet.DEFAULT_TOOLKIT.inflate(MIDlet.DEFAULT_TOOLKIT.getResourceId("layout.linearlayout"));
        this.titleView.setText(str);
        this.view.addView(this.titleView);
        this.view.addView(this.listView);
    }

    public CheckBoxGroup(String str, String[] strArr, Image[] imageArr) {
        this(str);
        for (int i = 0; i < strArr.length; i++) {
            if (imageArr == null) {
                append(strArr[i], null);
            } else {
                append(strArr[i], imageArr[i]);
            }
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public int append(String str, Image image) {
        insert(this.numOfItems, str, image);
        return this.numOfItems - 1;
    }

    @Override // javax.microedition.lcdui.Choice
    public void delete(int i) {
        ArrayAdapter arrayAdapter = this.checkBoxAdpt;
        arrayAdapter.remove(arrayAdapter.getItem(i));
        this.numOfItems--;
        this.checkBoxAdpt.notifyDataSetChanged();
    }

    @Override // javax.microedition.lcdui.Choice
    public void deleteAll() {
        this.numOfItems = 0;
        this.highlightedItemIndex = -1;
        this.checkBoxAdpt.clear();
        this.checkBoxAdpt.notifyDataSetChanged();
    }

    @Override // javax.microedition.lcdui.Choice
    public int getFitPolicy() {
        return this.fitPolicy;
    }

    @Override // javax.microedition.lcdui.Choice
    public int getSelectedFlags(boolean[] zArr) {
        zArr.getClass();
        if (zArr.length < this.numOfItems) {
            throw new IllegalArgumentException();
        }
        int i = 0;
        int i2 = 0;
        while (i < zArr.length) {
            boolean zIsSelected = i < this.numOfItems ? ((CheckBox) this.checkBoxAdpt.getItem(i)).isSelected() : false;
            zArr[i] = zIsSelected;
            if (zIsSelected) {
                i2++;
            }
            i++;
        }
        return i2;
    }

    @Override // javax.microedition.lcdui.Choice
    public int getSelectedIndex() {
        for (int i = 0; i < this.numOfItems; i++) {
            if (((CheckBox) this.checkBoxAdpt.getItem(i)).isSelected()) {
                return i;
            }
        }
        return -1;
    }

    @Override // javax.microedition.lcdui.Choice
    public String getString(int i) {
        return ((CheckBox) this.checkBoxAdpt.getItem(i)).getText().toString();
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
        if (i < 0 || i > this.numOfItems) {
            throw new IndexOutOfBoundsException();
        }
        str.getClass();
        CheckBox checkBox = new CheckBox(MIDlet.DEFAULT_ACTIVITY);
        checkBox.setText(str);
        this.checkBoxAdpt.insert(checkBox, i);
        this.numOfItems = this.numOfItems;
        this.checkBoxAdpt.notifyDataSetChanged();
    }

    @Override // javax.microedition.lcdui.Choice
    public boolean isSelected(int i) {
        return ((CheckBox) this.checkBoxAdpt.getItem(i)).isSelected();
    }

    @Override // javax.microedition.lcdui.Choice
    public void set(int i, String str, Image image) {
        ((CheckBox) this.checkBoxAdpt.getItem(i)).setText(str);
    }

    @Override // javax.microedition.lcdui.Choice
    public void setFitPolicy(int i) {
        this.fitPolicy = i;
    }

    @Override // javax.microedition.lcdui.Choice
    public void setSelectedFlags(boolean[] zArr) {
        zArr.getClass();
        int length = zArr.length;
        int i = this.numOfItems;
        if (length < i) {
            throw null;
        }
        if (i == 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= this.numOfItems) {
                i2 = -1;
                break;
            } else {
                if (zArr[i2]) {
                    setSelectedIndex(i2, true);
                    break;
                }
                i2++;
            }
        }
        if (i2 == -1) {
            setSelectedIndex(0, true);
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public void setSelectedIndex(int i, boolean z) {
        ((CheckBox) this.checkBoxAdpt.getItem(i)).setSelected(z);
    }

    @Override // javax.microedition.lcdui.Choice
    public int size() {
        return this.checkBoxAdpt.getCount();
    }
}
