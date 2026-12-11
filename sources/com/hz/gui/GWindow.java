package com.hz.gui;

import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.ui.UIHandler;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class GWindow extends GLinePanel {
    public static final byte MOVE_FLAG_BOTTOM = 2;
    public static final byte MOVE_FLAG_NONE = 0;
    public static final byte MOVE_FLAG_TOP = 1;
    byte allSize;
    public int focusIndex;
    public GWidget focusWidget;
    public boolean fullScreen;
    int[] hotKeyTable;
    boolean isLRMove;
    boolean isXYMove;
    byte moveFlag;
    public int oldFocusIndex;

    public void setLRMove() {
        if (this.children == null) {
            return;
        }
        resetLROffset();
        this.isLRMove = true;
    }

    private void setAllSize(int i) {
        this.allSize = (byte) i;
    }

    private void resetLROffset() {
        this.firstInViewIndex = 0;
        this.lastInViewIndex = this.children.size() - 1;
    }

    public byte getMoveFlag() {
        return this.moveFlag;
    }

    public void setXYMove(boolean z) {
        this.isXYMove = z;
    }

    public GWindow(int[] iArr) {
        super(iArr);
        this.isLRMove = false;
        this.moveFlag = (byte) 0;
        this.isXYMove = false;
        setType(53);
        setCatchKey(true);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    private void doXYMove(boolean z, boolean z2) {
        this.moveFlag = (byte) 0;
        Vector vector = new Vector();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.children.size(); i3++) {
            GWidget gWidget = (GWidget) this.children.elementAt(i3);
            if (gWidget != null) {
                if (z) {
                    if (gWidget.getXX() == this.focusWidget.getXX()) {
                        vector.addElement(gWidget);
                        if (i3 == this.focusIndex) {
                            i = i2;
                        }
                        i2++;
                    }
                } else if (gWidget.getYY() == this.focusWidget.getYY()) {
                    vector.addElement(gWidget);
                    if (i3 == this.focusIndex) {
                        i = i2;
                    }
                    i2++;
                }
            }
        }
        if (vector.size() <= 0) {
            return;
        }
        if (z2) {
            keyNext(vector, i);
        } else {
            keyPrev(vector, i);
        }
        GWidget gWidget2 = this.focusWidget;
        if (gWidget2 != null) {
            if (gWidget2 == vector.elementAt(0)) {
                this.moveFlag = (byte) 1;
            } else if (this.focusWidget == vector.elementAt(vector.size() - 1)) {
                this.moveFlag = (byte) 2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    private void doGridMove(boolean z, boolean z2) {
        if (this.focusIndex < 0) {
            return;
        }
        this.moveFlag = (byte) 0;
        int layoutGColumn = getLayoutGColumn();
        int i = this.focusIndex;
        int i2 = i / layoutGColumn;
        int i3 = i % layoutGColumn;
        Vector vector = new Vector();
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < this.children.size(); i6++) {
            GWidget gWidget = (GWidget) this.children.elementAt(i6);
            if (gWidget != null) {
                if (z) {
                    if (i6 % layoutGColumn == i3) {
                        vector.addElement(gWidget);
                        if (i6 == this.focusIndex) {
                            i4 = i5;
                        }
                        i5++;
                    }
                } else if (i6 / layoutGColumn == i2) {
                    vector.addElement(gWidget);
                    if (i6 == this.focusIndex) {
                        i4 = i5;
                    }
                    i5++;
                }
            }
        }
        if (z2) {
            keyNext(vector, i4);
        } else {
            keyPrev(vector, i4);
        }
        GWidget gWidget2 = this.focusWidget;
        if (gWidget2 != null) {
            if (gWidget2 == vector.elementAt(0)) {
                this.moveFlag = (byte) 1;
            } else if (this.focusWidget == vector.elementAt(vector.size() - 1)) {
                this.moveFlag = (byte) 2;
            }
        }
    }

    public boolean isLRCanLeft() {
        return this.firstInViewIndex > 0;
    }

    public boolean isLRCanRight() {
        return this.lastInViewIndex < this.allSize - 1;
    }

    public void doLRLeft(boolean z) {
        if (!z && this.focusIndex > 0) {
            keyPrev();
            return;
        }
        if (isLRCanLeft()) {
            keyPrev(this.children, 0);
            this.firstInViewIndex -= this.children.size();
            if (this.firstInViewIndex < 0) {
                this.firstInViewIndex = 0;
            }
            this.lastInViewIndex = (this.firstInViewIndex + this.children.size()) - 1;
            int i = this.lastInViewIndex;
            byte b = this.allSize;
            if (i > b - 1) {
                this.lastInViewIndex = b - 1;
            }
        }
    }

    public void doLRRight(boolean z) {
        if (!z && this.focusIndex < this.children.size() - 1 && this.focusIndex < this.allSize - 1) {
            keyNext();
            return;
        }
        if (isLRCanRight()) {
            keyNext(this.children, this.children.size() - 1);
            this.lastInViewIndex += this.children.size();
            int i = this.lastInViewIndex;
            byte b = this.allSize;
            if (i > b - 1) {
                this.lastInViewIndex = b - 1;
            }
            this.firstInViewIndex = (this.lastInViewIndex - this.children.size()) + 1;
            if (this.firstInViewIndex < 0) {
                this.firstInViewIndex = 0;
            }
        }
    }

    public void setLRContent(String[] strArr) {
        setLRContent(strArr, null, -1);
    }

    public void setLRContent(String[] strArr, Vector vector, int i) {
        boolean z;
        if (strArr == null) {
            return;
        }
        setAllSize(strArr.length);
        if (this.children == null) {
            return;
        }
        if (i == -1) {
            z = false;
            break;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= vector.size()) {
                z = false;
                break;
            }
            Object objElementAt = vector.elementAt(i2);
            if (objElementAt != null && ((Integer) objElementAt).intValue() == i) {
                resetLROffset();
                z = true;
                break;
            }
            i2++;
        }
        boolean z2 = false;
        while (true) {
            for (int i3 = 0; i3 < this.children.size(); i3++) {
                GLabel gLabel = (GLabel) getJavaChild(i3);
                int i4 = this.firstInViewIndex + i3;
                String str = (i4 < 0 || i4 > strArr.length - 1) ? null : strArr[i4];
                gLabel.setText(str);
                if (!Tool.isArrayIndexOutOfBounds(i4, vector)) {
                    Object objElementAt2 = vector.elementAt(i4);
                    gLabel.setObj(objElementAt2);
                    if (objElementAt2 != null && ((Integer) objElementAt2).intValue() == i) {
                        setFocus(gLabel);
                        z2 = true;
                    }
                }
                gLabel.setShow(str != null);
            }
            if (!z || z2 || !isLRCanRight()) {
                return;
            } else {
                doLRRight(true);
            }
        }
    }

    public void setLRShowArrow(UIHandler uIHandler) {
        GLabel gLabel = (GLabel) uIHandler.getGWidgetByEventType(UIHandler.EVENT_TAB_WINDOW_LEFT);
        if (gLabel != null) {
            gLabel.setShow(isLRCanLeft());
        }
        GLabel gLabel2 = (GLabel) uIHandler.getGWidgetByEventType(UIHandler.EVENT_TAB_WINDOW_RIGHT);
        if (gLabel2 != null) {
            gLabel2.setShow(isLRCanRight());
        }
    }

    public void setHotKeyTable(int[] iArr) {
        this.hotKeyTable = iArr;
    }

    @Override // com.hz.gui.GContainer
    public void hotKeyPress(int i) {
        if (this.hotKeyTable == null) {
            return;
        }
        int hotKeyValue = Utilities.getHotKeyValue(i);
        int i2 = 0;
        while (true) {
            int[] iArr = this.hotKeyTable;
            if (i2 >= iArr.length) {
                return;
            }
            if (iArr[i2] == hotKeyValue) {
                setFocus(getJavaChild(i2));
                return;
            }
            i2++;
        }
    }

    @Override // com.hz.gui.GContainer
    public void keyPressUp() {
        if (this.canCatchKey && isGWidgetSetting(256)) {
            int i = this.layoutData[0];
            if (i == 4 || i == 8) {
                doGridMove(true, false);
            } else {
                keyPrev();
            }
        }
    }

    @Override // com.hz.gui.GContainer
    public void keyPressDown() {
        if (this.canCatchKey && isGWidgetSetting(512)) {
            int i = this.layoutData[0];
            if (i == 4 || i == 8) {
                doGridMove(true, true);
            } else {
                keyNext();
            }
        }
    }

    @Override // com.hz.gui.GContainer
    public void keyPressLeft() {
        if (this.canCatchKey && isGWidgetSetting(1024)) {
            int i = this.layoutData[0];
            if (i == 4 || i == 8) {
                doGridMove(false, false);
            } else {
                keyPrev();
            }
        }
    }

    @Override // com.hz.gui.GContainer
    public void keyPressRight() {
        if (this.canCatchKey && isGWidgetSetting(2048)) {
            int i = this.layoutData[0];
            if (i == 4 || i == 8) {
                doGridMove(false, true);
            } else {
                keyNext();
            }
        }
    }

    private void keyNext() {
        keyNext(this.children, this.focusIndex);
    }

    private void keyNext(Vector vector, int i) {
        GWidget gWidget;
        if (vector == null) {
            return;
        }
        int size = vector.size();
        for (int i2 = 1; i2 <= size - 1; i2++) {
            int i3 = (i + i2) % size;
            if (i3 >= 0 && i3 < size && (gWidget = (GWidget) vector.elementAt(i3)) != null && gWidget.isEnableFocus() && gWidget.isShow()) {
                setFocus(gWidget);
                return;
            }
        }
    }

    private void keyPrev() {
        keyPrev(this.children, this.focusIndex);
    }

    private void keyPrev(Vector vector, int i) {
        GWidget gWidget;
        if (vector == null) {
            return;
        }
        int size = vector.size();
        if (size == 1) {
            GWidget gWidget2 = (GWidget) vector.elementAt(0);
            if (gWidget2 != null && gWidget2.isEnableFocus() && gWidget2.isShow()) {
                setFocus(gWidget2);
                return;
            }
            return;
        }
        for (int i2 = 1; i2 <= size - 1; i2++) {
            int i3 = ((i - i2) + size) % size;
            if (i3 >= 0 && i3 < size && (gWidget = (GWidget) vector.elementAt(i3)) != null && gWidget.isEnableFocus() && gWidget.isShow()) {
                setFocus(gWidget);
                return;
            }
        }
    }

    private Vector getEnableFocusChild() {
        Vector vector = new Vector();
        for (int i = 0; i < this.children.size(); i++) {
            GWidget gWidget = (GWidget) this.children.elementAt(i);
            if (gWidget != null && gWidget.isEnableFocus() && gWidget.isShow()) {
                vector.addElement(gWidget);
            }
        }
        return vector;
    }

    public int getFocusIndex() {
        return this.focusIndex;
    }

    public void setFirstFocus() {
        setFocus(0);
    }

    public void setFocus(int i) {
        Vector enableFocusChild = getEnableFocusChild();
        if (enableFocusChild.size() > 0 && i >= 0 && i < enableFocusChild.size()) {
            setFocus((GWidget) enableFocusChild.elementAt(i));
            this.oldFocusIndex = this.focusIndex;
        }
    }

    public void setPrevFocus(int i) {
        GWidget javaChild = getJavaChild(i);
        if (javaChild != null && javaChild.isEnableFocus()) {
            setFocus(javaChild);
        } else {
            keyPrev(this.children, i);
        }
    }

    public void setFocus(GWidget gWidget) {
        GWidget gWidget2;
        GWidget gWidget3 = this.focusWidget;
        this.focusWidget = gWidget;
        this.oldFocusIndex = this.focusIndex;
        this.focusIndex = getIndex(gWidget);
        if (gWidget3 != null && (gWidget2 = this.focusWidget) != null && gWidget2.parent != null && this.gsb != null && this.gsb.maxScrollDis > 0) {
            this.focusWidget.parent.setSrollBar(gWidget3, gWidget);
        }
        setGWidgetFocus(gWidget3, false);
        setGWidgetFocus(this.focusWidget, true);
    }

    private void setGWidgetFocus(GWidget gWidget, boolean z) {
        if (gWidget == null) {
            return;
        }
        gWidget.setFocus(z);
    }

    public void addChoiceMenu(GLabel gLabel, String[] strArr, int i) {
        addChoiceMenu(gLabel, strArr, null, null, i);
    }

    public void addChoiceMenu(GLabel gLabel, String[] strArr, int[] iArr, int[] iArr2, int i) {
        int i2;
        int i3;
        if (gLabel == null || strArr == null) {
            return;
        }
        int minW = this.gsb != null ? this.gsb.getMinW() : 0;
        setHotKeyTable(iArr2);
        for (int i4 = 0; i4 < strArr.length; i4++) {
            String str = strArr[i4];
            GLabel gLabel2 = (GLabel) gLabel.getClone();
            gLabel2.setText(str);
            gLabel2.setPowerText(str);
            gLabel2.setObj(str);
            if (!Tool.isArrayIndexOutOfBounds(i4, iArr) && (i3 = iArr[i4]) >= 0) {
                gLabel2.setEventType(i3);
            }
            if (!Tool.isArrayIndexOutOfBounds(i4, iArr2) && (i2 = iArr2[i4]) >= 0) {
                gLabel2.setIconValue((byte) i2, 2048);
            }
            if (i > 0 && i < gLabel2.getMinW()) {
                gLabel2.setMinWidth(i + minW);
            }
            add(gLabel2);
        }
        layout();
        setFirstFocus();
    }

    public void addChoiceMenu2(GLabel gLabel, String[] strArr, int i) {
        addChoiceMenu2(gLabel, strArr, null, null, i);
    }

    public void addChoiceMenu2(GLabel gLabel, String[] strArr, int[] iArr, int[] iArr2, int i) {
        int i2;
        int i3;
        if (gLabel == null || strArr == null) {
            return;
        }
        int minW = this.gsb != null ? this.gsb.getMinW() : 0;
        setHotKeyTable(iArr2);
        for (int i4 = 0; i4 < strArr.length; i4++) {
            String str = strArr[i4];
            GLabel gLabel2 = (GLabel) gLabel.getClone();
            gLabel2.setText(str);
            gLabel2.setPowerText(str);
            gLabel2.setObj(str);
            if (!Tool.isArrayIndexOutOfBounds(i4, iArr) && (i3 = iArr[i4]) >= 0) {
                gLabel2.setEventType(i3);
            }
            if (!Tool.isArrayIndexOutOfBounds(i4, iArr2) && (i2 = iArr2[i4]) >= 0) {
                gLabel2.setIconValue((byte) i2, 2048);
            }
            if (i > 0 && i < gLabel2.getMinW()) {
                gLabel2.setMinWidth(i + minW);
            }
            add(gLabel2);
        }
        layout();
        if (this.needScrollBar && getScrollBar() != null) {
            for (int i5 = 0; i5 < getChildNum(); i5++) {
                GWidget javaChild = getJavaChild(i5);
                javaChild.setMinWidth((javaChild.getMinW() - minW) + 8);
            }
        }
        setFirstFocus();
    }

    public boolean updateJavaChild(GWidget gWidget) {
        if (gWidget == null) {
            return false;
        }
        int childNum = getChildNum();
        for (int i = childNum - 1; i >= 0; i--) {
            remove(getJavaChild(i), false);
        }
        for (int i2 = 0; i2 < childNum; i2++) {
            add(gWidget.getClone());
        }
        show();
        return true;
    }

    @Override // com.hz.gui.GLinePanel, com.hz.gui.GContainer, com.hz.gui.GWidget
    public GWidget getClone() {
        GLinePanel gWindow = new GWindow(getVMDataCopy());
        super.setCloneData(gWindow);
        super.setGContainerData(gWindow);
        super.setGLinePanelData(gWindow);
        return gWindow;
    }
}
