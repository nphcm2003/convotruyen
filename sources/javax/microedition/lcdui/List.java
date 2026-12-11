package javax.microedition.lcdui;

import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import com.lori.android.lcdui.Toolkit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.microedition.midlet.MIDlet;

/* JADX INFO: loaded from: classes2.dex */
public class List extends Screen implements View.OnKeyListener {
    public static final int EXCLUSIVE = 0;
    public static final int IMPLICIT = 1;
    private static final String KEY_IMAGE = "image";
    private static final String KEY_TEXT = "text";
    public static final int MULTIPLE = 2;
    public static final int POPUP = 3;
    private ArrayList data = new ArrayList();
    private int listType;
    private MIDlet midlet;
    private Command selectCommand;
    private int selectedIndex;
    private String title;
    private ListView view;

    public List(String str, int i) {
        this.title = str;
        this.listType = i;
    }

    public int append(String str, Image image) {
        HashMap map = new HashMap(2);
        if (image != null) {
            map.put(KEY_IMAGE, image.getBitmap());
        }
        map.put("text", str);
        this.data.add(map);
        return this.data.size();
    }

    @Override // javax.microedition.lcdui.Displayable
    public void disposeDisplayable() {
        this.view = null;
        this.data = null;
    }

    public Command getSelectCommand() {
        return this.selectCommand;
    }

    public int getSelectedIndex() {
        ListView listView = this.view;
        if (listView != null) {
            return listView.getSelectedItemPosition();
        }
        return this.selectedIndex;
    }

    public String getString(int i) {
        return (String) ((Map) this.data.get(i)).get("text");
    }

    @Override // javax.microedition.lcdui.Displayable
    public View getView() {
        return this.view;
    }

    @Override // javax.microedition.lcdui.Displayable
    public void initDisplayable(MIDlet mIDlet) {
        this.midlet = mIDlet;
        Toolkit toolkit = mIDlet.getToolkit();
        ListView listView = (ListView) toolkit.inflate(toolkit.getResourceId("layout.midplist"));
        this.view = listView;
        listView.setOnKeyListener(this);
        this.view.setAdapter((ListAdapter) new SimpleAdapter(mIDlet.getActivity(), this.data, toolkit.getResourceId("layout.midplistitem"), new String[]{KEY_IMAGE, "text"}, new int[]{toolkit.getResourceId("id.midplistitem_image"), toolkit.getResourceId("id.midplistitem_text")}));
        this.view.setSelection(this.selectedIndex);
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 66 || this.commandListener == null || this.selectCommand == null) {
            return false;
        }
        this.commandListener.commandAction(this.selectCommand, this);
        return true;
    }

    public void setSelectCommand(Command command) {
        this.selectCommand = command;
    }

    public void setSelectedIndex(int i, boolean z) {
        this.selectedIndex = i;
        ListView listView = this.view;
        if (listView != null) {
            listView.setItemChecked(i, z);
        }
    }
}
