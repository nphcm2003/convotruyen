package javax.microedition.lcdui;

import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import com.lori.android.lcdui.Toolkit;
import java.util.ArrayList;
import javax.microedition.midlet.MIDlet;

/* JADX INFO: loaded from: classes2.dex */
public class Form extends Screen implements Runnable {
    private final int WC;
    private TableLayout buttonArea;
    private java.util.List items;
    private LinearLayout linearView;
    private MIDlet midlet;
    private String title;
    private TextView titleView;
    private ScrollView view;

    public Form(String str) {
        this.WC = -1;
        this.items = new ArrayList();
        this.title = str;
        TextView textView = new TextView(MIDlet.DEFAULT_ACTIVITY);
        this.titleView = textView;
        textView.setGravity(1);
        MIDlet.DEFAULT_TOOLKIT.setDefualTypeface(this.titleView);
        this.titleView.setPadding(0, 0, 0, 5);
    }

    public Form(String str, Item[] itemArr) {
        this(str);
        for (Item item : itemArr) {
            append(item);
        }
    }

    private void addButtonArea() {
        Toolkit toolkit = this.midlet.getToolkit();
        this.buttonArea = (TableLayout) toolkit.inflate(toolkit.getResourceId("layout.commandarea"));
        this.buttonArea.setPadding(0, Font.getDefaultFont().getHeight(), 0, 0);
        this.buttonArea.setStretchAllColumns(true);
        this.linearView.addView(this.buttonArea);
        int size = this.commands.size();
        int i = size / 3;
        if (size % 3 > 0) {
            i++;
        }
        TableRow[] tableRowArr = new TableRow[i];
        TableRow tableRow = null;
        for (int i2 = 0; i2 < size; i2++) {
            Command command = (Command) this.commands.elementAt(i2);
            Button button = new Button(this.midlet.getActivity());
            button.setText(command.getLabel());
            MIDlet.DEFAULT_TOOLKIT.setDefualTypeface(button);
            button.setOnClickListener(new _cls1(this, command));
            if (i2 % 3 == 0) {
                TableRow tableRow2 = new TableRow(this.midlet.getActivity());
                tableRowArr[0] = tableRow2;
                this.buttonArea.addView(tableRow2, new TableLayout.LayoutParams(-1, -1));
                tableRow = tableRow2;
            }
            if (!"鍙戦".equals(this.title)) {
                tableRow.addView(button);
            } else if (!"杩".equals(command.getLabel())) {
                tableRow.addView(button);
            } else {
                tableRow.addView(new TextView(this.midlet.getActivity()));
                tableRow.addView(new TextView(this.midlet.getActivity()));
                tableRow.addView(button);
            }
        }
    }

    public int append(final Image image) {
        MIDlet mIDlet = this.midlet;
        if (mIDlet == null || this.linearView == null) {
            return 0;
        }
        mIDlet.getHandler().post(new Runnable() { // from class: javax.microedition.lcdui.Form.1
            @Override // java.lang.Runnable
            public void run() {
                ImageView imageView = new ImageView(MIDlet.DEFAULT_ACTIVITY);
                imageView.setBackgroundDrawable(new BitmapDrawable(image.getBitmap()));
                imageView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                Form.this.linearView.addView(imageView);
            }
        });
        return 0;
    }

    public int append(final String str) {
        MIDlet mIDlet = this.midlet;
        if (mIDlet == null || this.linearView == null) {
            return 0;
        }
        mIDlet.getHandler().post(new Runnable() { // from class: javax.microedition.lcdui.Form.2
            @Override // java.lang.Runnable
            public void run() {
                TextView textView = new TextView(MIDlet.DEFAULT_ACTIVITY);
                textView.setText(str);
                Form.this.linearView.addView(textView);
            }
        });
        return 0;
    }

    public int append(final Item item) {
        MIDlet mIDlet;
        if (item != null && (mIDlet = this.midlet) != null) {
            item.init(mIDlet, this.view);
            MIDlet mIDlet2 = this.midlet;
            if (mIDlet2 != null && this.linearView != null) {
                mIDlet2.getHandler().post(new Runnable() { // from class: javax.microedition.lcdui.Form.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Form.this.linearView.addView(item.getView());
                    }
                });
            }
        }
        this.items.add(item);
        return this.items.size() - 1;
    }

    public int size() {
        return this.items.size();
    }

    @Override // javax.microedition.lcdui.Displayable
    public void disposeDisplayable() {
        for (int i = 0; i < this.items.size(); i++) {
            ((Item) this.items.get(i)).dispose();
        }
        this.midlet = null;
        this.view = null;
    }

    public Item get(int i) {
        return (Item) this.items.get(i);
    }

    public String getTitle() {
        return this.title;
    }

    @Override // javax.microedition.lcdui.Displayable
    public View getView() {
        return this.view;
    }

    @Override // javax.microedition.lcdui.Displayable
    public void initDisplayable(MIDlet mIDlet) {
        if (this.view != null) {
            System.out.println("Form.initDisplayable() view != null,only requestFocus()");
            this.view.requestFocus();
            return;
        }
        System.out.println("Form.initDisplayable() New Form View!!!!!!!!!!!!!!!!!!!");
        Toolkit toolkit = mIDlet.getToolkit();
        this.view = (ScrollView) toolkit.inflate(toolkit.getResourceId("layout.scrollview"));
        this.linearView = (LinearLayout) toolkit.inflate(toolkit.getResourceId("layout.linearlayout"));
        this.view.setFocusable(true);
        this.view.setFocusableInTouchMode(true);
        this.view.requestFocus();
        this.midlet = mIDlet;
        this.titleView.setText(this.title);
        this.view.addView(this.linearView);
        this.linearView.addView(this.titleView);
        for (int i = 0; i < this.items.size(); i++) {
            Item item = (Item) this.items.get(i);
            item.init(mIDlet, this.linearView);
            this.linearView.addView(item.getView());
        }
        addButtonArea();
    }

    public void insert(int i, Item item) {
        int size = this.items.size();
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException("item number is outside range of Form");
        }
        if (item == null || this.midlet == null) {
            return;
        }
        this.linearView.removeAllViews();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.items.subList(0, i));
        arrayList.add(item);
        item.init(this.midlet, this.linearView);
        arrayList.addAll(this.items.subList(i, size));
        this.items = arrayList;
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            this.linearView.addView(((Item) this.items.get(i2)).getView());
        }
        addButtonArea();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.titleView.setText(this.title);
    }

    @Override // javax.microedition.lcdui.Displayable
    public void setTitle(String str) {
        MIDlet mIDlet;
        this.title = str;
        if (this.titleView == null || (mIDlet = this.midlet) == null) {
            return;
        }
        mIDlet.getHandler().post(this);
    }

    public void deleteAll() {
        MIDlet mIDlet = this.midlet;
        if (mIDlet == null || this.linearView == null) {
            return;
        }
        mIDlet.getHandler().post(new Runnable() { // from class: javax.microedition.lcdui.Form.4
            @Override // java.lang.Runnable
            public void run() {
                Form.this.linearView.removeAllViews();
            }
        });
    }

    private class _cls1 implements View.OnClickListener {
        final Form this$0;
        final Command val$command;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if ("鍙戦".equals(Form.this.title) && "鍙".equals(this.val$command.getLabel())) {
                TextField textField = (TextField) Form.this.items.get(0);
                if (textField.getString() == null || textField.getString().length() == 0) {
                    return;
                }
            }
            Form.this.commandListener.commandAction(this.val$command, Form.this);
        }

        _cls1(Form form, Command command) {
            this.this$0 = form;
            this.val$command = command;
        }
    }
}
