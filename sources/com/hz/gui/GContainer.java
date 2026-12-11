package com.hz.gui;

import com.hz.common.Tool;
import com.hz.ui.UIHandler;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class GContainer extends GWidget {
    public static final int GW_BORDER_LAYOUT_CENTER = 4;
    public static final int GW_BORDER_LAYOUT_EAST = 3;
    public static final int GW_BORDER_LAYOUT_NORTH = 0;
    public static final int GW_BORDER_LAYOUT_SOUTH = 1;
    public static final int GW_BORDER_LAYOUT_WEST = 2;
    public static final int GW_LAYOUT_ALIGN_FILL = 256;
    public static final int GW_LAYOUT_ALIGN_HCENTER = 512;
    public static final int GW_LAYOUT_ALIGN_NONE = 0;
    public static final int GW_LAYOUT_ALIGN_VCENTER = 1024;
    public static final int GW_LAYOUT_TYPE_BORDER = 17;
    public static final int GW_LAYOUT_TYPE_GRID = 4;
    public static final int GW_LAYOUT_TYPE_GRID2 = 8;
    public static final int GW_LAYOUT_TYPE_GRID3 = 16;
    public static final int GW_LAYOUT_TYPE_H = 1;
    public static final int GW_LAYOUT_TYPE_NONE = 0;
    public static final int GW_LAYOUT_TYPE_V = 2;
    private static final int LAYOUT_DATA_SIZE = 6;
    public static final int L_ALIGN = 3;
    public static final int L_COLS = 5;
    public static final int L_DOWN_GAP = 2;
    public static final int L_GRID_H = 5;
    public static final int L_GRID_W = 4;
    public static final int L_HGAP = 1;
    public static final int L_LEFT_GAP = 3;
    public static final int L_MODE = 0;
    public static final int L_RIGHT_GAP = 4;
    public static final int L_ROWS = 4;
    public static final int L_UP_GAP = 1;
    public static final int L_VGAP = 2;
    private static final int MAX_VIEW_INDEX = 65535;
    static Object lock = new Object();
    protected boolean canCatchKey;
    public Vector children;
    public int firstInViewIndex;
    GScrollBar gsb;
    protected boolean isCatchHotKey;
    public boolean isIntersectView;
    public int lastInViewIndex;
    public int[] layoutData;
    public boolean needScrollBar;
    public Vector topDrawVector;

    public void hotKeyPress(int i) {
    }

    public void keyPressDown() {
    }

    public void keyPressLeft() {
    }

    public void keyPressRight() {
    }

    public void keyPressUp() {
    }

    public void moveDownPage() {
    }

    public void moveUpPage() {
    }

    public void addTopDraw(IGTopDraw iGTopDraw) {
        if (this.topDrawVector == null) {
            this.topDrawVector = new Vector();
        }
        this.topDrawVector.addElement(iGTopDraw);
    }

    public Object getJavaTopDraw(int i) {
        Vector vector = this.topDrawVector;
        if (vector != null && i >= 0 && i < vector.size()) {
            return this.topDrawVector.elementAt(i);
        }
        return null;
    }

    public GContainer(int[] iArr) {
        super(iArr);
        this.children = new Vector();
        this.firstInViewIndex = -1;
        this.lastInViewIndex = -1;
        this.layoutData = new int[6];
        setScale(true);
        setType(50);
    }

    public void clear() {
        destroyChild();
        resetGSB();
    }

    public void takeAway() {
        for (int size = this.children.size() - 1; size >= 0; size--) {
            GWidget gWidget = (GWidget) this.children.elementAt(size);
            if (gWidget != null) {
                remove(gWidget, false);
            }
        }
        resetGSB();
    }

    public void resetGSB() {
        GScrollBar gScrollBar = this.gsb;
        if (gScrollBar != null) {
            gScrollBar.reset();
        }
    }

    public void remove(GWidget gWidget, boolean z) {
        if (gWidget == null) {
            return;
        }
        this.children.removeElement(gWidget);
        if (z && (gWidget instanceof GContainer)) {
            ((GContainer) gWidget).destroy();
        }
        GWindow parentWindow = gWidget.getParentWindow();
        if (parentWindow == null || parentWindow.focusWidget != gWidget) {
            return;
        }
        parentWindow.focusWidget = null;
    }

    public void destroy() {
        GWindow parentWindow = getParentWindow();
        destroyChild();
        if (parentWindow == null || parentWindow.focusWidget != this) {
            return;
        }
        parentWindow.focusWidget = null;
    }

    private void destroyChild() {
        for (int size = this.children.size() - 1; size >= 0; size--) {
            GWidget gWidget = (GWidget) this.children.elementAt(size);
            if (gWidget != null) {
                remove(gWidget, true);
            }
        }
    }

    private GWidget getBorderLayoutGWidget(int i) {
        int size = this.children.size();
        for (int i2 = 0; i2 < size; i2++) {
            GWidget gWidget = (GWidget) this.children.elementAt(i2);
            if (gWidget != null && gWidget.borderLayoutType == i) {
                return gWidget;
            }
        }
        return null;
    }

    private int getPerfectHeight(GWidget gWidget, int i, int i2) {
        if (gWidget == null) {
            return 0;
        }
        int minH = gWidget.getMinH();
        if (gWidget.getType() == 52 && gWidget.getH() > minH) {
            minH = gWidget.getH();
        }
        return (minH <= i2 || i2 <= 0) ? minH : i2;
    }

    private int getPerfectWidth(GWidget gWidget, int i) {
        if (gWidget == null) {
            return 0;
        }
        int minW = gWidget.getMinW();
        if (gWidget.getType() == 52 && gWidget.getW() > minW) {
            minW = gWidget.getW();
        }
        return (minW <= i || i <= 0) ? minW : i;
    }

    private void initChild(GWidget gWidget) {
        gWidget.parent = this;
    }

    private void layoutG() {
        int[] iArr = this.layoutData;
        int i = iArr[4];
        int i2 = iArr[5];
        int i3 = iArr[1];
        int i4 = iArr[2];
        if (i <= 0 || i2 <= 0) {
            return;
        }
        int i5 = (this.vmData[4] - this.vmData[8]) - this.vmData[10];
        int i6 = (this.vmData[5] - this.vmData[9]) - this.vmData[11];
        layoutGrid(this.vmData[8], this.vmData[9], i5, i6, ((i3 + i5) / i2) - i3, ((i4 + i6) / i) - i4, i, i2);
    }

    public int getLayoutGColumn() {
        int[] iArr = this.layoutData;
        if (iArr[0] == 8) {
            int i = (this.vmData[4] - this.vmData[8]) - this.vmData[10];
            int[] iArr2 = this.layoutData;
            int i2 = iArr2[1];
            return (i + i2) / (iArr2[4] + i2);
        }
        return iArr[5];
    }

    private void layoutG2() {
        int[] iArr = this.layoutData;
        int i = iArr[4];
        int i2 = iArr[5];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = (this.vmData[4] - this.vmData[8]) - this.vmData[10];
        int i6 = (this.vmData[5] - this.vmData[9]) - this.vmData[11];
        int i7 = (i4 + i6) / (i4 + i2);
        layoutGrid(this.vmData[8], this.vmData[9], i5, i6, i, i2, i7, (i3 + i5) / (i3 + i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v8 */
    private void layoutGrid(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int[] iArr = this.layoutData;
        boolean z = true;
        int i9 = 2;
        int i10 = i + ((i3 - ((iArr[1] + i5) * i8)) / 2);
        int i11 = i2 + ((i4 - ((iArr[2] + i6) * i7)) / 2);
        int size = this.children.size();
        int i12 = size / i8;
        if (size % i8 > 0) {
            i12++;
        }
        int i13 = 0;
        while (i13 < i12) {
            int i14 = 0;
            ?? r5 = z;
            while (i14 < i8) {
                int i15 = (i13 * i8) + i14;
                if (i15 <= size - 1) {
                    int[] iArr2 = this.layoutData;
                    int i16 = iArr2[r5];
                    int i17 = ((i16 + i5) * i14) + i10 + (i16 / i9);
                    int i18 = iArr2[i9];
                    int i19 = ((i18 + i6) * i13) + i11 + (i18 / i9);
                    GWidget gWidget = (GWidget) this.children.elementAt(i15);
                    if (gWidget.isScale()) {
                        gWidget.setBounds(i17, i19, i5, i6);
                    } else {
                        gWidget.setBounds(((i5 - gWidget.vmData[4]) / i9) + i17, ((i6 - gWidget.vmData[5]) / i9) + i19, gWidget.vmData[4], gWidget.vmData[5]);
                    }
                }
                i14++;
                r5 = 1;
                i9 = 2;
            }
            i13++;
            z = true;
            i9 = 2;
        }
        int size2 = this.children.size();
        int i20 = i8 * i7;
        if (i20 < size2) {
            this.needScrollBar = z;
            this.outHeight = (i12 - i7) * (this.layoutData[i9] + i6);
            GScrollBar gScrollBar = this.gsb;
            if (gScrollBar != null) {
                gScrollBar.maxScrollDis = this.outHeight;
                this.gsb.showDis = i7 * (this.layoutData[i9] + i6);
            }
            this.firstInViewIndex = 0;
            this.lastInViewIndex = i20 - 1;
            while (i20 < size2) {
                ((GWidget) this.children.elementAt(i20)).setOutView(z);
                i20++;
            }
            return;
        }
        this.needScrollBar = false;
        GScrollBar gScrollBar2 = this.gsb;
        if (gScrollBar2 != null) {
            gScrollBar2.maxScrollDis = 0;
        }
        this.firstInViewIndex = 0;
        this.lastInViewIndex = size2 - 1;
        for (int i21 = 0; i21 < size2; i21++) {
            ((GWidget) this.children.elementAt(i21)).setOutView(false);
        }
    }

    private void layoutH() {
        int size = this.children.size();
        int i = this.vmData[8];
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            GWidget gWidget = (GWidget) this.children.elementAt(i3);
            if (!gWidget.getNoNeedLayout()) {
                if (gWidget instanceof GContainer) {
                    ((GContainer) gWidget).layout2();
                }
                int perfectWidth = getPerfectWidth(gWidget, 0);
                int perfectHeight = getPerfectHeight(gWidget, perfectWidth, 0);
                gWidget.setBounds(i, this.vmData[9], perfectWidth, perfectHeight);
                i += this.layoutData[1] + perfectWidth;
                if (perfectHeight > i2) {
                    i2 = perfectHeight;
                }
            }
        }
        if (isScale()) {
            int maxW = (this.vmData[10] + i) - this.layoutData[1];
            int maxH = this.vmData[9] + i2 + this.vmData[11];
            if (maxW < getMinW()) {
                maxW = getMinW();
            } else if (maxW > getMaxW()) {
                maxW = getMaxW();
            }
            if (maxH < getMinH()) {
                maxH = getMinH();
            } else if (maxH > getMaxH()) {
                maxH = getMaxH();
            }
            setSize(maxW, maxH);
            setMinSize(maxW, maxH);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0072  */
    /* JADX WARN: Code duplicated, block: B:79:0x0147 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private void layoutV() {
        int minH;
        int i;
        int size = this.children.size();
        int i2 = this.vmData[9];
        int i3 = this.layoutData[2];
        this.firstInViewIndex = 65535;
        this.lastInViewIndex = 65535;
        boolean z = false;
        int i4 = 0;
        int minH2 = 0;
        int i5 = 0;
        boolean z2 = false;
        while (i4 < size) {
            GWidget gWidget = (GWidget) this.children.elementAt(i4);
            gWidget.setOutView(z);
            if (gWidget.getNoNeedLayout()) {
                i4++;
            } else {
                if (gWidget instanceof GContainer) {
                    ((GContainer) gWidget).layout2();
                }
                int perfectWidth = getPerfectWidth(gWidget, z ? 1 : 0);
                int perfectHeight = getPerfectHeight(gWidget, perfectWidth, z ? 1 : 0);
                gWidget.setBounds(this.vmData[8], i2, perfectWidth, perfectHeight);
                z2 = z2;
                if (minH2 == 0) {
                    if (this.isIntersectView) {
                        z2 = z2;
                        if (i2 > getMaxH() - this.vmData[11]) {
                            z2 = true;
                        }
                    } else {
                        z2 = z2;
                        if (i2 + perfectHeight > getMaxH() - this.vmData[11]) {
                            z2 = true;
                        }
                    }
                }
                if (z2) {
                    gWidget.setOutView(true);
                }
                if (z2 && minH2 == 0) {
                    if (this.firstInViewIndex == 65535) {
                        this.firstInViewIndex = 0;
                    }
                    if (this.lastInViewIndex == 65535) {
                        this.lastInViewIndex = i4 - 1;
                    }
                    if (getMinH() != getMaxH() || i2 >= getMinH() - this.vmData[11]) {
                        minH2 = i2;
                    } else {
                        gWidget.setOutView(false);
                        minH2 = getMinH() - this.vmData[11];
                    }
                }
                i2 += perfectHeight + i3;
                if (perfectWidth > i5) {
                    i5 = perfectWidth;
                }
                i4++;
                z = false;
            }
        }
        if (this.firstInViewIndex == 65535) {
            this.firstInViewIndex = 0;
        }
        if (this.lastInViewIndex == 65535) {
            this.lastInViewIndex = size - 1;
        }
        this.realHeight = (i2 - i3) + this.vmData[11];
        if (minH2 > 0) {
            this.needScrollBar = true;
            this.outHeight = i2 - minH2;
            GScrollBar gScrollBar = this.gsb;
            if (gScrollBar != null) {
                gScrollBar.maxScrollDis = this.outHeight;
                this.gsb.showDis = minH2;
            }
            i2 = minH2;
        } else {
            this.needScrollBar = false;
        }
        if (isScale()) {
            int i6 = i2 - i3;
            int maxW = this.vmData[8] + i5 + this.vmData[10];
            if (maxW < getMinW()) {
                maxW = getMinW();
            } else if (maxW > getMaxW()) {
                maxW = getMaxW();
            }
            if (this.vmData[11] + i6 > getMaxH()) {
                minH = getMaxH();
                i = this.vmData[11];
            } else {
                if (this.vmData[11] + i6 < getMinH()) {
                    minH = getMinH();
                    i = this.vmData[11];
                }
                synchronized (lock) {
                    setSize(maxW, this.vmData[11] + i6);
                }
                setMinSize(maxW, this.vmData[11] + i6);
            }
            i6 = minH - i;
            synchronized (lock) {
                setSize(maxW, this.vmData[11] + i6);
                setMinSize(maxW, this.vmData[11] + i6);
            }
        }
    }

    private void borderLayout() {
        int i = this.vmData[8];
        int i2 = this.vmData[9];
        int i3 = (this.vmData[4] - this.vmData[8]) - this.vmData[10];
        int perfectHeight = (this.vmData[5] - this.vmData[9]) - this.vmData[11];
        GWidget borderLayoutGWidget = getBorderLayoutGWidget(0);
        GWidget borderLayoutGWidget2 = getBorderLayoutGWidget(1);
        GWidget borderLayoutGWidget3 = getBorderLayoutGWidget(2);
        GWidget borderLayoutGWidget4 = getBorderLayoutGWidget(3);
        GWidget borderLayoutGWidget5 = getBorderLayoutGWidget(4);
        if (borderLayoutGWidget != null) {
            borderLayoutGWidget.vmData[4] = i3;
            if ((borderLayoutGWidget instanceof GContainer) && !borderLayoutGWidget.getNoNeedLayout()) {
                ((GContainer) borderLayoutGWidget).layout2();
            }
            borderLayoutGWidget.setBounds(i, i2, i3, getPerfectHeight(borderLayoutGWidget, i3, perfectHeight));
            i2 += borderLayoutGWidget.vmData[5] + this.layoutData[1];
            perfectHeight = (perfectHeight - borderLayoutGWidget.vmData[5]) - this.layoutData[1];
        }
        if (borderLayoutGWidget2 != null) {
            borderLayoutGWidget2.vmData[4] = i3;
            if ((borderLayoutGWidget2 instanceof GContainer) && !borderLayoutGWidget2.getNoNeedLayout()) {
                ((GContainer) borderLayoutGWidget2).layout2();
            }
            int perfectHeight2 = getPerfectHeight(borderLayoutGWidget2, i3, perfectHeight);
            borderLayoutGWidget2.setBounds(i, (this.vmData[5] - perfectHeight2) - this.vmData[11], i3, perfectHeight2);
            perfectHeight = (perfectHeight - borderLayoutGWidget2.vmData[5]) - this.layoutData[2];
        }
        if (borderLayoutGWidget3 != null) {
            if ((borderLayoutGWidget3 instanceof GContainer) && !borderLayoutGWidget3.getNoNeedLayout()) {
                ((GContainer) borderLayoutGWidget3).layout2();
            }
            int perfectWidth = getPerfectWidth(borderLayoutGWidget3, i3);
            if (perfectHeight == 0) {
                perfectHeight = getPerfectHeight(borderLayoutGWidget3, perfectWidth, perfectHeight);
            }
            borderLayoutGWidget3.setBounds(i, i2, perfectWidth, perfectHeight);
            i += borderLayoutGWidget3.vmData[4] + this.layoutData[3];
            i3 = (i3 - borderLayoutGWidget3.vmData[4]) - this.layoutData[3];
        }
        if (borderLayoutGWidget4 != null) {
            if ((borderLayoutGWidget4 instanceof GContainer) && !borderLayoutGWidget4.getNoNeedLayout()) {
                ((GContainer) borderLayoutGWidget4).layout2();
            }
            int perfectWidth2 = getPerfectWidth(borderLayoutGWidget4, i3);
            if (perfectHeight == 0) {
                perfectHeight = getPerfectHeight(borderLayoutGWidget4, perfectWidth2, perfectHeight);
            }
            borderLayoutGWidget4.setBounds((this.vmData[4] - perfectWidth2) - this.vmData[10], i2, perfectWidth2, perfectHeight);
            i3 = (i3 - borderLayoutGWidget4.vmData[4]) - this.layoutData[4];
        }
        if (borderLayoutGWidget5 != null) {
            borderLayoutGWidget5.setBounds(i, i2, i3, perfectHeight);
            if ((borderLayoutGWidget5 instanceof GContainer) && !borderLayoutGWidget5.getNoNeedLayout()) {
                ((GContainer) borderLayoutGWidget5).layout2();
            }
            borderLayoutGWidget5.setBounds(i, i2, i3, perfectHeight);
        }
        if (i3 == 0) {
            int i4 = borderLayoutGWidget != null ? borderLayoutGWidget.vmData[4] : 0;
            if (borderLayoutGWidget2 != null && i4 < borderLayoutGWidget2.vmData[4]) {
                i4 = borderLayoutGWidget2.vmData[4];
            }
            int[] iArr = this.layoutData;
            int i5 = iArr[3] + iArr[4];
            if (borderLayoutGWidget3 != null) {
                i5 += borderLayoutGWidget3.vmData[4];
            }
            if (borderLayoutGWidget4 != null) {
                i5 += borderLayoutGWidget4.vmData[4];
            }
            if (borderLayoutGWidget5 != null) {
                i5 += borderLayoutGWidget5.vmData[4];
            }
            if (i4 < i5) {
                i4 = i5;
            }
            setMinWidth(i4);
        }
        if (perfectHeight == 0) {
            int i6 = borderLayoutGWidget3 != null ? borderLayoutGWidget3.vmData[5] : 0;
            if (borderLayoutGWidget4 != null && i6 < borderLayoutGWidget4.vmData[5]) {
                i6 = borderLayoutGWidget4.vmData[5];
            }
            if (borderLayoutGWidget5 != null && i6 < borderLayoutGWidget5.vmData[5]) {
                i6 = borderLayoutGWidget5.vmData[5];
            }
            int[] iArr2 = this.layoutData;
            int i7 = i6 + iArr2[1] + iArr2[2];
            if (borderLayoutGWidget != null) {
                i7 += borderLayoutGWidget.vmData[5];
            }
            if (borderLayoutGWidget2 != null) {
                i7 += borderLayoutGWidget2.vmData[5];
            }
            setMinHeight(i7);
        }
    }

    private void layout2() {
        int i = this.layoutData[0];
        if (i == 0) {
            for (int i2 = 0; i2 < this.children.size(); i2++) {
                GWidget gWidget = (GWidget) this.children.elementAt(i2);
                if (gWidget != null && !gWidget.getNoNeedLayout() && (gWidget instanceof GContainer)) {
                    ((GContainer) gWidget).layout2();
                }
            }
            return;
        }
        if (i == 1) {
            layoutH();
            return;
        }
        if (i == 2) {
            layoutV();
            return;
        }
        if (i == 4) {
            layoutG();
        } else if (i == 8) {
            layoutG2();
        } else {
            if (i != 17) {
                return;
            }
            borderLayout();
        }
    }

    public void layout() {
        layout2();
        align();
    }

    public void align() {
        int i;
        int size = this.children.size();
        int[] iArr = this.layoutData;
        int i2 = iArr[3];
        int i3 = 0;
        if (i2 == 0) {
            for (int i4 = 0; i4 < size; i4++) {
                GWidget gWidget = (GWidget) this.children.elementAt(i4);
                if (gWidget != null && !gWidget.getNoNeedLayout() && (gWidget instanceof GContainer)) {
                    ((GContainer) gWidget).align();
                }
            }
        } else if (i2 == 256) {
            int i5 = iArr[0] == 1 ? (((this.vmData[4] - this.vmData[8]) - this.vmData[10]) - ((size - 1) * this.layoutData[1])) / size : 0;
            int i6 = 0;
            while (i6 < size) {
                GWidget gWidget2 = (GWidget) this.children.elementAt(i6);
                if (gWidget2 != null && !gWidget2.getNoNeedLayout()) {
                    int i7 = this.layoutData[i3];
                    if (i7 == 2) {
                        gWidget2.setBounds(gWidget2.vmData[2], gWidget2.vmData[3], (this.vmData[4] - this.vmData[8]) - this.vmData[10], gWidget2.vmData[5]);
                    } else if (i7 == 1) {
                        int i8 = this.vmData[8] + ((this.layoutData[1] + i5) * i6);
                        if (isScale()) {
                            i = i5;
                        } else {
                            i = gWidget2.vmData[4];
                            i8 += (i5 - i) / 2;
                        }
                        gWidget2.setBounds(i8, gWidget2.vmData[3], i, gWidget2.vmData[5]);
                    }
                    if (gWidget2 instanceof GContainer) {
                        ((GContainer) gWidget2).align();
                    }
                }
                i6++;
                i3 = 0;
            }
        } else if (i2 == 512) {
            while (i3 < size) {
                GWidget gWidget3 = (GWidget) this.children.elementAt(i3);
                if (gWidget3 != null && !gWidget3.getNoNeedLayout()) {
                    gWidget3.setPos(gWidget3.vmData[2] + ((((this.vmData[4] - this.vmData[8]) - this.vmData[10]) - gWidget3.vmData[4]) / 2), gWidget3.vmData[3]);
                    if (gWidget3 instanceof GContainer) {
                        ((GContainer) gWidget3).align();
                    }
                }
                i3++;
            }
        } else if (i2 == 1024) {
            while (i3 < size) {
                GWidget gWidget4 = (GWidget) this.children.elementAt(i3);
                if (gWidget4 != null && !gWidget4.getNoNeedLayout()) {
                    gWidget4.setPos(gWidget4.vmData[2], gWidget4.vmData[3] + ((((this.vmData[5] - this.vmData[9]) - this.vmData[11]) - gWidget4.vmData[5]) / 2));
                    if (gWidget4 instanceof GContainer) {
                        ((GContainer) gWidget4).align();
                    }
                }
                i3++;
            }
        }
        refreshScrollBar();
    }

    @Override // com.hz.gui.GWidget
    public void move(int i, int i2) {
        super.move(i, i2);
        setAbs();
    }

    public void moveDown() {
        int i = this.firstInViewIndex;
        if (i <= -1 || i <= 0) {
            return;
        }
        int i2 = i - 1;
        GWidget gWidget = (GWidget) this.children.elementAt(i2);
        GWidget gWidget2 = (GWidget) this.children.elementAt(this.firstInViewIndex);
        int h = gWidget2.vmData[3] - gWidget.vmData[3];
        if (i2 == 0) {
            h += gWidget2.getH();
        }
        setChildrenOffset(0, h);
    }

    public void moveUp() {
        int i;
        int i2 = this.lastInViewIndex;
        if (i2 <= -1 || (i = i2 + 1) >= this.children.size()) {
            return;
        }
        GWidget gWidget = (GWidget) this.children.elementAt(this.lastInViewIndex);
        GWidget gWidget2 = (GWidget) this.children.elementAt(i);
        int h = gWidget.vmData[3] - gWidget2.vmData[3];
        if (i == this.children.size() - 1) {
            h -= gWidget2.getH();
        }
        setChildrenOffset(0, h);
    }

    public void pointerDrag(int i, int i2) {
        if (this.needScrollBar && this.gsb != null) {
            setChildrenOffset(i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void cycleContainer() {
        if (this instanceof IGCycle) {
            ((IGCycle) this).cycle();
        }
        cycleChildren();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void cycleChildren() {
        int size = this.children.size();
        for (int i = 0; i < size; i++) {
            GWidget gWidget = (GWidget) this.children.elementAt(i);
            if (!gWidget.isOutView() && gWidget.isShow()) {
                if (gWidget instanceof IGCycle) {
                    ((IGCycle) gWidget).cycle();
                }
                if (gWidget instanceof GContainer) {
                    ((GContainer) gWidget).cycleChildren();
                }
            }
        }
    }

    private void paintTopDrawVector() {
        if (this.topDrawVector == null) {
            return;
        }
        for (int i = 0; i < this.topDrawVector.size(); i++) {
            IGTopDraw iGTopDraw = (IGTopDraw) this.topDrawVector.elementAt(i);
            if (iGTopDraw != null) {
                iGTopDraw.draw();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void paintContainer() {
        if (this instanceof IGPaint) {
            ((IGPaint) this).paint();
        }
        paintChildren();
        paintTopDrawVector();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void paintChildren() {
        int size = this.children.size();
        for (int i = 0; i < size; i++) {
            GWidget gWidget = (GWidget) this.children.elementAt(i);
            if (!gWidget.isOutView() && gWidget.isShow()) {
                if (gWidget instanceof IGPaint) {
                    ((IGPaint) gWidget).paint();
                }
                if (gWidget instanceof GContainer) {
                    GContainer gContainer = (GContainer) gWidget;
                    gContainer.paintChildren();
                    gContainer.paintTopDrawVector();
                }
            }
        }
        GScrollBar gScrollBar = this.gsb;
        if (gScrollBar != null && this.needScrollBar && (gScrollBar instanceof IGPaint)) {
            gScrollBar.paint();
        }
    }

    public int getIndex(GWidget gWidget) {
        for (int i = 0; i < this.children.size(); i++) {
            GWidget gWidget2 = (GWidget) this.children.elementAt(i);
            if (gWidget2 != null && gWidget2 == gWidget) {
                return i;
            }
        }
        return -1;
    }

    public GWidget getJavaChild(int i) {
        if (i < 0 || i >= this.children.size()) {
            return null;
        }
        return (GWidget) this.children.elementAt(i);
    }

    public GWidget getJavaChildByEvent(int i) {
        Vector vector = this.children;
        if (vector == null && vector.size() <= 0) {
            return null;
        }
        for (int i2 = 0; i2 < this.children.size(); i2++) {
            GWidget gWidget = (GWidget) this.children.elementAt(i2);
            if (gWidget != null && gWidget.getEventType() == i) {
                return gWidget;
            }
        }
        return null;
    }

    public Object[] getJavaChildren() {
        Object[] objArr = new Object[this.children.size()];
        this.children.copyInto(objArr);
        return objArr;
    }

    public int getChildNum() {
        Vector vector = this.children;
        if (vector == null) {
            return 0;
        }
        return vector.size();
    }

    public GScrollBar getScrollBar() {
        return this.gsb;
    }

    public void grid3Layout() {
        char c;
        char c2;
        char c3;
        int i = this.vmData[8];
        int i2 = this.vmData[9];
        char c4 = 4;
        int i3 = (this.vmData[4] - this.vmData[8]) - this.vmData[10];
        char c5 = 5;
        int i4 = (this.vmData[5] - this.vmData[9]) - this.vmData[11];
        int[] iArr = this.layoutData;
        int i5 = iArr[5];
        int i6 = i3 / i5;
        int i7 = i4 / iArr[4];
        int i8 = i5 * i6;
        char c6 = 1;
        int i9 = (i3 % i6) + 1;
        int size = this.children.size();
        char c7 = 0;
        int i10 = 0;
        while (i10 < size) {
            GWidget gWidget = (GWidget) this.children.elementAt(i10);
            if (gWidget.grid3Data == null) {
                c3 = c5;
                c = c7;
                c2 = c4;
            } else {
                int i11 = (gWidget.grid3Data[c7] * i6) + i + gWidget.grid3Data[6];
                int i12 = (gWidget.grid3Data[c6] * i7) + i2 + gWidget.grid3Data[c4];
                int i13 = ((gWidget.grid3Data[2] * i6) - gWidget.grid3Data[6]) - gWidget.grid3Data[7];
                int i14 = ((gWidget.grid3Data[3] * i7) - gWidget.grid3Data[c4]) - gWidget.grid3Data[5];
                c = 0;
                if ((gWidget.grid3Data[0] + gWidget.grid3Data[2]) * i6 == i8) {
                    i13 += i9;
                }
                if (gWidget.isScale()) {
                    gWidget.setBounds(i11, i12, i13, i14);
                    c2 = 4;
                    c3 = 5;
                } else {
                    c2 = 4;
                    int i15 = ((i13 - gWidget.vmData[4]) / 2) + i11;
                    c3 = 5;
                    gWidget.setBounds(i15, ((i14 - gWidget.vmData[5]) / 2) + i12, gWidget.vmData[4], gWidget.vmData[5]);
                }
            }
            i10++;
            c4 = c2;
            c5 = c3;
            c7 = c;
            c6 = 1;
        }
    }

    public void insert(GWidget gWidget, int i) {
        if (gWidget == null) {
            return;
        }
        this.children.insertElementAt(gWidget, i);
        initChild(gWidget);
    }

    public void add(GWidget gWidget) {
        if (gWidget == null) {
            return;
        }
        this.children.addElement(gWidget);
        initChild(gWidget);
    }

    public void add(GWidget gWidget, int i) {
        if (gWidget == null) {
            return;
        }
        add(gWidget);
        gWidget.borderLayoutType = i;
    }

    public void addScrollBar(GScrollBar gScrollBar) {
        this.gsb = gScrollBar;
        if (gScrollBar != null) {
            gScrollBar.parent = this;
        }
    }

    public GWidget batchAdd(GWidget gWidget, int i) {
        GWidget clone = gWidget.getClone();
        add(clone);
        return clone;
    }

    public void batchAdd(UIHandler uIHandler, GWidget gWidget, int i, int[] iArr, String[] strArr, int[] iArr2) {
        if (gWidget == null || iArr == null || strArr == null || iArr2 == null) {
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            GWidget clone = gWidget.getClone();
            if (clone instanceof GLabel) {
                GLabel gLabel = (GLabel) clone;
                gLabel.setText("");
                if (i2 < strArr.length) {
                    gLabel.setText(strArr[i2]);
                }
            } else if (clone instanceof GTextArea) {
                GTextArea gTextArea = (GTextArea) clone;
                gTextArea.setText("");
                if (i2 < strArr.length) {
                    gTextArea.setText(strArr[i2]);
                }
            }
            int i3 = i2 * 2;
            int i4 = i3 + 1;
            if (i4 < iArr.length) {
                clone.setPos(iArr[i3], iArr[i4]);
            }
            if (i2 < iArr2.length) {
                clone.setEventType(iArr2[i2]);
            }
            add(clone);
            if (uIHandler != null) {
                uIHandler.addEventGWidget(clone);
            }
        }
    }

    public boolean isPointAtScrollBar(int i, int i2, int i3) {
        GScrollBar gScrollBar;
        if (this.needScrollBar && (gScrollBar = this.gsb) != null && gScrollBar.isGWidgetSetting(i)) {
            return Tool.rectIn(this.gsb.vmData[6] + this.gsb.vmData[17], this.gsb.vmData[7], this.gsb.vmData[4], this.gsb.vmData[5], i2, i3);
        }
        return false;
    }

    public GWidget searchDragGWidget(int i, int i2) {
        if (!isShow() || isOutView()) {
            return null;
        }
        if (isPointAtScrollBar(64, i, i2)) {
            return this.gsb;
        }
        if (isGWidgetSetting(64) && Tool.rectIn(this.vmData[6], this.vmData[7], this.vmData[4], this.vmData[5], i, i2)) {
            return this;
        }
        int size = this.children.size();
        for (int i3 = 0; i3 < size; i3++) {
            GWidget gWidget = (GWidget) this.children.elementAt(i3);
            if (gWidget != null) {
                if (gWidget instanceof GContainer) {
                    GWidget gWidgetSearchDragGWidget = ((GContainer) gWidget).searchDragGWidget(i, i2);
                    if (gWidgetSearchDragGWidget != null) {
                        return gWidgetSearchDragGWidget;
                    }
                } else if (gWidget.isGWidgetSetting(64) && gWidget.isShow() && !gWidget.isOutView()) {
                    if (Tool.rectIn(gWidget.vmData[6], gWidget.vmData[7], gWidget.vmData[4], gWidget.vmData[5], i, i2)) {
                        return gWidget;
                    }
                }
            }
        }
        return null;
    }

    public GWidget searchRepeatedGWidget(int i, int i2) {
        return searchPressGWidget(i, i2, 4096);
    }

    public GWidget searchPressGWidget(int i, int i2) {
        return searchPressGWidget(i, i2, 32);
    }

    private GWidget searchPressGWidget(int i, int i2, int i3) {
        if (!isShow() || isOutView()) {
            return null;
        }
        if (isPointAtScrollBar(i3, i, i2)) {
            return this.gsb;
        }
        int size = this.children.size();
        for (int i4 = 0; i4 < size; i4++) {
            GWidget gWidget = (GWidget) this.children.elementAt(i4);
            if (gWidget != null) {
                if (gWidget instanceof GContainer) {
                    GWidget gWidgetSearchPressGWidget = ((GContainer) gWidget).searchPressGWidget(i, i2, i3);
                    if (gWidgetSearchPressGWidget != null) {
                        return gWidgetSearchPressGWidget;
                    }
                } else if (gWidget.isEnableFocus() && gWidget.isGWidgetSetting(i3) && gWidget.isShow() && !gWidget.isOutView() && Tool.rectIn(gWidget.vmData[6], gWidget.vmData[7], gWidget.vmData[4], gWidget.vmData[5], i, i2)) {
                    return gWidget;
                }
            }
        }
        if (isEnableFocus() && isGWidgetSetting(i3) && Tool.rectIn(this.vmData[6], this.vmData[7], this.vmData[4], this.vmData[5], i, i2)) {
            return this;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003d  */
    public void setChildrenOffset(int i, int i2) {
        int i3;
        byte b;
        byte b2 = -1;
        this.firstInViewIndex = -1;
        this.lastInViewIndex = -1;
        GScrollBar gScrollBar = this.gsb;
        if (gScrollBar == null) {
            i3 = i2;
        } else if (gScrollBar.scrollPos - i2 <= this.gsb.maxScrollDis) {
            i3 = this.gsb.scrollPos;
            this.gsb.scrollPos -= i2;
            if (this.gsb.scrollPos < 0) {
                this.gsb.scrollPos = 0;
            } else {
                i3 = i2;
            }
        } else {
            i3 = this.gsb.scrollPos - this.gsb.maxScrollDis;
            GScrollBar gScrollBar2 = this.gsb;
            gScrollBar2.scrollPos = gScrollBar2.maxScrollDis;
        }
        int size = this.children.size();
        int i4 = 0;
        while (i4 < size) {
            GWidget gWidget = (GWidget) this.children.elementAt(i4);
            if (gWidget == null) {
                b = b2;
            } else {
                gWidget.setPos(gWidget.vmData[2] + i, gWidget.vmData[3] + i3);
                if (Tool.rectIntersect(this.vmData[8], this.vmData[9], (this.vmData[4] - this.vmData[8]) - this.vmData[10], (this.vmData[5] - this.vmData[9]) - this.vmData[11], gWidget.vmData[2], gWidget.vmData[3], gWidget.vmData[4], gWidget.vmData[5])) {
                    gWidget.setOutView(false);
                    b = -1;
                    if (this.firstInViewIndex == -1) {
                        this.firstInViewIndex = i4;
                    }
                    if (i4 == size - 1 && this.lastInViewIndex == -1) {
                        this.lastInViewIndex = i4;
                    }
                } else {
                    b = -1;
                    gWidget.setOutView(true);
                    if (this.lastInViewIndex == -1 && this.firstInViewIndex != -1) {
                        this.lastInViewIndex = i4 - 1;
                    }
                }
            }
            i4++;
            b2 = b;
        }
        setAbs();
    }

    public void show() {
        setAbs();
        layout();
    }

    public void setAbs() {
        int size = this.children.size();
        for (int i = 0; i < size; i++) {
            GWidget gWidget = (GWidget) this.children.elementAt(i);
            if (gWidget != null) {
                gWidget.vmData[6] = gWidget.getAbsX();
                gWidget.vmData[7] = gWidget.getAbsY();
                if (gWidget instanceof GContainer) {
                    GContainer gContainer = (GContainer) gWidget;
                    gContainer.setAbs();
                    GScrollBar gScrollBar = gContainer.gsb;
                    if (gScrollBar != null) {
                        gScrollBar.vmData[6] = gContainer.gsb.getAbsX();
                        gContainer.gsb.vmData[7] = gContainer.gsb.getAbsY();
                    }
                }
            }
        }
    }

    public void setBorderLayout(int i, int i2, int i3, int i4) {
        int[] iArr = this.layoutData;
        iArr[0] = 17;
        iArr[1] = i;
        iArr[2] = i2;
        iArr[3] = i3;
        iArr[4] = i4;
    }

    public void setGrid2Layout(int i, int i2, int i3, int i4) {
        int[] iArr = this.layoutData;
        iArr[0] = 8;
        iArr[1] = i;
        iArr[2] = i2;
        iArr[4] = i3;
        iArr[5] = i4;
        iArr[3] = 256;
    }

    public void setGrid3Layout(int i, int i2) {
        int[] iArr = this.layoutData;
        iArr[0] = 16;
        iArr[4] = i;
        iArr[5] = i2;
    }

    public void setGridLayout(int i, int i2) {
        int[] iArr = this.layoutData;
        iArr[0] = 4;
        iArr[4] = i;
        iArr[5] = i2;
    }

    public void setLayoutMode(int i, int i2, int i3, int i4, int i5, int i6) {
        int[] iArr = this.layoutData;
        iArr[0] = i;
        iArr[1] = i2;
        iArr[2] = i3;
        iArr[3] = i4;
        iArr[4] = i5;
        iArr[5] = i6;
    }

    public void setIntersectView(boolean z) {
        this.isIntersectView = z;
    }

    @Override // com.hz.gui.GWidget
    public void setPos(int i, int i2) {
        int minW;
        super.setPos(i, i2);
        setAbs();
        GScrollBar gScrollBar = this.gsb;
        if (gScrollBar == null) {
            return;
        }
        int i3 = gScrollBar.align;
        if (i3 == 1) {
            minW = (this.vmData[4] - this.gsb.getMinW()) / 2;
        } else {
            minW = i3 != 2 ? 0 : this.vmData[4] - this.gsb.getMinW();
        }
        this.gsb.setPos(minW, 0);
    }

    public void setScrollBar(GWidget gWidget) {
        GScrollBar gScrollBar = this.gsb;
        if (gScrollBar == null || gScrollBar.maxScrollDis <= 0) {
            return;
        }
        this.gsb.scrollPos = 0;
        if (this.children.size() <= 0) {
            return;
        }
        setSrollBar((GWidget) this.children.elementAt(0), gWidget);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0114  */
    public void setSrollBar(GWidget gWidget, GWidget gWidget2) {
        int i;
        int iMin;
        int i2;
        int i3;
        int iMax;
        int i4;
        if (gWidget == gWidget2 || gWidget2 == null) {
            return;
        }
        try {
            int i5 = this.vmData[9];
            int i6 = this.vmData[5] - this.vmData[11];
            boolean z = gWidget2.vmData[3] < i5 && gWidget2.vmData[3] + gWidget2.vmData[5] > i5;
            if (!z && gWidget2.vmData[3] < i6 && gWidget2.vmData[3] + gWidget2.vmData[5] > i6) {
                z = true;
            }
            if (gWidget2.isOutView() || z) {
                GWidget gWidget3 = (GWidget) this.children.elementAt(this.firstInViewIndex);
                GWidget gWidget4 = (GWidget) this.children.elementAt(this.lastInViewIndex);
                if (this.children.elementAt(0) != gWidget2) {
                    Vector vector = this.children;
                    if (gWidget2 == vector.elementAt(vector.size() - 1)) {
                        iMin = Math.min(gWidget4.vmData[3] + gWidget4.vmData[5], i6);
                        i2 = gWidget2.vmData[3];
                        i3 = gWidget2.vmData[5];
                    } else if (gWidget2.vmData[3] < gWidget.vmData[3]) {
                        if (gWidget.isOutView()) {
                            if (gWidget2.vmData[3] < gWidget.vmData[3]) {
                                iMax = gWidget3.vmData[3] + gWidget3.vmData[5];
                                i4 = gWidget2.vmData[3];
                            } else {
                                i = 0;
                            }
                        } else if (z) {
                            i = i5 - gWidget2.vmData[3];
                        } else {
                            iMax = Math.max(gWidget3.vmData[3], i5);
                            i4 = gWidget2.vmData[3];
                        }
                        i = iMax - i4;
                    } else if (gWidget.isOutView()) {
                        if (gWidget2.vmData[3] > gWidget.vmData[3]) {
                            i = (-gWidget.vmData[3]) + gWidget3.vmData[3];
                        } else {
                            i = 0;
                        }
                    } else if (z) {
                        i = i6 - (gWidget2.vmData[3] + gWidget2.vmData[5]);
                    } else {
                        iMin = Math.min(gWidget4.vmData[3] + gWidget4.vmData[5], i6);
                        i2 = gWidget2.vmData[3];
                        i3 = gWidget2.vmData[5];
                    }
                    i = iMin - (i2 + i3);
                } else {
                    GScrollBar gScrollBar = this.gsb;
                    if (gScrollBar != null) {
                        i = gScrollBar.scrollPos;
                    } else {
                        i = 0;
                    }
                }
                setChildrenOffset(0, i);
            }
        } catch (Exception unused) {
        }
    }

    public void setHLayout(int i, int i2) {
        int[] iArr = this.layoutData;
        iArr[0] = 1;
        iArr[1] = i;
        iArr[3] = i2;
    }

    public void setVLayout(int i, int i2) {
        int[] iArr = this.layoutData;
        iArr[0] = 2;
        iArr[2] = i;
        iArr[3] = i2;
    }

    @Override // com.hz.gui.GWidget
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        setAbs();
        refreshScrollBar();
    }

    public void refreshScrollBar() {
        int minW;
        GScrollBar gScrollBar = this.gsb;
        if (gScrollBar == null) {
            return;
        }
        int i = gScrollBar.align;
        if (i == 1) {
            minW = (this.vmData[4] - this.gsb.getMinW()) / 2;
        } else {
            minW = i != 2 ? 0 : this.vmData[4] - this.gsb.getMinW();
        }
        GScrollBar gScrollBar2 = this.gsb;
        gScrollBar2.setBounds(minW, 0, gScrollBar2.getMinW(), this.vmData[5]);
    }

    public void toBottom(int i) {
        GWidget gWidget = (GWidget) this.children.elementAt(i);
        this.children.removeElementAt(i);
        insert(gWidget, 0);
    }

    public void toTop(int i) {
        GWidget gWidget = (GWidget) this.children.elementAt(i);
        this.children.removeElementAt(i);
        add(gWidget);
    }

    public void setCatchKey(boolean z) {
        this.canCatchKey = z;
    }

    public boolean canCatchKey() {
        return this.canCatchKey;
    }

    public void setCatchHotKey(boolean z) {
        this.isCatchHotKey = z;
    }

    public GContainer getCatchKeyContainer(boolean z, int i) {
        if (this instanceof GContainer) {
            if (z) {
                if (this.isCatchHotKey) {
                    return this;
                }
            } else if (canCatchKey() && isGWidgetSetting(i)) {
                return this;
            }
        }
        int size = this.children.size();
        for (int i2 = 0; i2 < size; i2++) {
            GWidget gWidget = (GWidget) this.children.elementAt(i2);
            if (gWidget != null && gWidget.isShow() && (gWidget instanceof GContainer)) {
                GContainer gContainer = (GContainer) gWidget;
                if (z) {
                    if (gContainer.isCatchHotKey) {
                        return gContainer;
                    }
                } else if (gContainer.canCatchKey() && gContainer.isGWidgetSetting(i)) {
                    return gContainer;
                }
                GContainer catchKeyContainer = gContainer.getCatchKeyContainer(z, i);
                if (catchKeyContainer != null) {
                    return catchKeyContainer;
                }
            }
        }
        return null;
    }

    @Override // com.hz.gui.GWidget
    public GWidget getClone() {
        GContainer gContainer = new GContainer(getVMDataCopy());
        super.setCloneData(gContainer);
        setGContainerData(gContainer);
        return gContainer;
    }

    protected void setGContainerData(GContainer gContainer) {
        gContainer.firstInViewIndex = this.firstInViewIndex;
        gContainer.lastInViewIndex = this.lastInViewIndex;
        GScrollBar gScrollBar = this.gsb;
        if (gScrollBar != null) {
            gContainer.gsb = (GScrollBar) gScrollBar.getClone();
        }
        gContainer.isIntersectView = this.isIntersectView;
        gContainer.layoutData = Tool.getCopyData(this.layoutData);
        gContainer.needScrollBar = this.needScrollBar;
        gContainer.canCatchKey = this.canCatchKey;
        int size = this.children.size();
        for (int i = 0; i < size; i++) {
            gContainer.add(((GWidget) this.children.elementAt(i)).getClone());
        }
    }
}
