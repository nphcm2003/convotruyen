package com.hz.ui;

import com.hz.common.Utilities;
import com.hz.gui.GContainer;
import com.hz.gui.GGameBar;
import com.hz.gui.GGameIcon;
import com.hz.gui.GIcon;
import com.hz.gui.GImageNumer;
import com.hz.gui.GLabel;
import com.hz.gui.GLinePanel;
import com.hz.gui.GPixelLabel;
import com.hz.gui.GScrollBar;
import com.hz.gui.GSpinner;
import com.hz.gui.GTextArea;
import com.hz.gui.GWidget;
import com.hz.gui.GWindow;
import com.hz.main.GameCanvas;
import com.hz.main.GameView;
import com.hz.main.GameWorld;
import com.hz.sprite.GameSprite;
import java.io.DataInputStream;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class XmlParse {
    public static final byte ATTR_NONE = -1;
    public static final byte ATTR_SET_ADDLIB = 19;
    public static final byte ATTR_SET_ADD_SCROLLBAR = 29;
    public static final byte ATTR_SET_BACK = 10;
    public static final byte ATTR_SET_BACKGROUND_GAMEICON = 21;
    public static final byte ATTR_SET_BACKGROUND_LABEL = 16;
    public static final byte ATTR_SET_BACK_LABEL = 13;
    public static final byte ATTR_SET_BACK_TEXTAREA = 14;
    public static final byte ATTR_SET_BGCOLOR = 24;
    public static final byte ATTR_SET_BORDER = 0;
    public static final byte ATTR_SET_BORDERCOLOR = 23;
    public static final byte ATTR_SET_BOUNDS = 1;
    public static final byte ATTR_SET_COLORTABLE = 42;
    public static final byte ATTR_SET_DATA_GAMEICON = 22;
    public static final byte ATTR_SET_DATA_ICON = 15;
    public static final byte ATTR_SET_DATA_LABEL = 12;
    public static final byte ATTR_SET_DATA_LINEPANEL = 11;
    public static final byte ATTR_SET_DATA_SPINNER = 45;
    public static final byte ATTR_SET_DATA_TEXTAREA = 27;
    public static final byte ATTR_SET_DRAW_VIEW_IMAGE = 48;
    public static final byte ATTR_SET_FGCOLOR = 25;
    public static final byte ATTR_SET_FOCUSCOLORTABLE = 3;
    public static final byte ATTR_SET_FOCUSFRAGMENTTABLE = 44;
    public static final byte ATTR_SET_FOCUS_PIXEL_COLOR_TABLE = 39;
    public static final byte ATTR_SET_FOCUS_SHADE_COLOR_TABLE = 37;
    public static final byte ATTR_SET_FONT = 17;
    public static final byte ATTR_SET_FRAGMENTTABLE = 43;
    public static final byte ATTR_SET_GAMEBAR_TYPE = 46;
    public static final byte ATTR_SET_ICON_NUM_DATA = 31;
    public static final byte ATTR_SET_IMGNUMBER_DATA = 40;
    public static final byte ATTR_SET_IMGNUMBER_STRING = 41;
    public static final byte ATTR_SET_LABEL_STATUS = 47;
    public static final byte ATTR_SET_LAYOUTMODE = 2;
    public static final byte ATTR_SET_LEFT_RIGHT_BG_COLOR_DISABLE = 33;
    public static final byte ATTR_SET_LINECOLOR = 28;
    public static final byte ATTR_SET_LINECOLORTABLE = 18;
    public static final byte ATTR_SET_LINE_SPACE = 34;
    public static final byte ATTR_SET_MAXSIZE = 7;
    public static final byte ATTR_SET_MINSIZE = 6;
    public static final byte ATTR_SET_NONEEDLAYOUT = 4;
    public static final byte ATTR_SET_OFFSETXY = 8;
    public static final byte ATTR_SET_PIXEL_COLOR_TABLE = 38;
    public static final byte ATTR_SET_POS = 5;
    public static final byte ATTR_SET_SELECT_BORDERCOLOR = 35;
    public static final byte ATTR_SET_SHADE_COLOR_TABLE = 36;
    public static final byte ATTR_SET_SIZE = 9;
    public static final byte ATTR_SET_UNDERLINECOLOR = 32;
    public static final byte ATTR_SET_VALUE = 26;
    public static final byte ATTR_SET_WINDOW_CHILD_FOUCS = 30;
    public static final byte BOOLEAN = 5;
    public static final byte BYTE = 1;
    public static final byte INT = 3;
    public static final byte INT_ARRAY = 4;
    public static final byte NONE = 0;
    public static final byte SHORT = 2;
    public static final byte STRING = 6;
    public static final byte STRING_ARRAY = 7;

    public static final int checkInt(int i) {
        int iAbs = Math.abs(i) / 1000;
        if (iAbs == 0) {
            return i;
        }
        int i2 = i % 1000;
        int i3 = iAbs / 10000;
        int i4 = iAbs % 10000;
        int i5 = i4 / 1000;
        int i6 = i4 % 1000;
        int i7 = i6 / 100;
        int i8 = i6 % 100;
        int i9 = i8 / 10;
        int i10 = i8 % 10;
        if (i3 > 0) {
            i2 += i3 * Utilities.FONT_HEIGHT;
        }
        if (i5 > 0 && i7 > 0) {
            i2 += (GameCanvas.SCREEN_WIDTH * i5) / i7;
        }
        return (i9 <= 0 || i10 <= 0) ? i2 : i2 + ((GameCanvas.SCREEN_HEIGHT * i9) / i10);
    }

    private static final boolean readBoolean(DataInputStream dataInputStream) throws Exception {
        return dataInputStream.readByte() == 1;
    }

    private static final int[] readIntArray(DataInputStream dataInputStream) throws Exception {
        return readIntArray(dataInputStream, false);
    }

    private static final int[] readIntArray(DataInputStream dataInputStream, boolean z) throws Exception {
        int i = dataInputStream.readByte() & 255;
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = dataInputStream.readInt();
        }
        if (z) {
            for (int i3 = 0; i3 < i; i3++) {
                iArr[i3] = checkInt(iArr[i3]);
            }
        }
        return iArr;
    }

    private static final String[] readStringArray(DataInputStream dataInputStream) throws Exception {
        int i = dataInputStream.readByte() & 255;
        String[] strArr = new String[i];
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = dataInputStream.readUTF();
        }
        return strArr;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x01d3  */
    private static final void parseMethod(UIHandler uIHandler, GWidget gWidget, DataInputStream dataInputStream) {
        GameSprite gameSpriteCreateSprite;
        if (gWidget == null) {
        }
        try {
            switch (dataInputStream.readByte()) {
                case 0:
                    gWidget.setBorder(dataInputStream.readByte(), dataInputStream.readByte(), dataInputStream.readByte(), dataInputStream.readByte());
                    break;
                case 1:
                    gWidget.setBounds(checkInt(dataInputStream.readInt()), checkInt(dataInputStream.readInt()), checkInt(dataInputStream.readInt()), checkInt(dataInputStream.readInt()));
                    break;
                case 2:
                    if (gWidget instanceof GContainer) {
                        ((GContainer) gWidget).setLayoutMode(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt());
                    }
                    break;
                case 3:
                    gWidget.setFocusColorTable(readIntArray(dataInputStream));
                    break;
                case 4:
                    gWidget.SetNeedLayout(!readBoolean(dataInputStream));
                    break;
                case 5:
                    gWidget.setPos(checkInt(dataInputStream.readInt()), checkInt(dataInputStream.readInt()));
                    break;
                case 6:
                    gWidget.setMinSize(checkInt(dataInputStream.readInt()), checkInt(dataInputStream.readInt()));
                    break;
                case 7:
                    gWidget.setMaxSize(checkInt(dataInputStream.readInt()), checkInt(dataInputStream.readInt()));
                    break;
                case 8:
                    gWidget.setOffsetXY(dataInputStream.readInt(), dataInputStream.readInt());
                    break;
                case 9:
                    gWidget.setSize(checkInt(dataInputStream.readInt()), checkInt(dataInputStream.readInt()));
                    break;
                case 11:
                case 12:
                    if (gWidget instanceof GLinePanel) {
                        ((GLinePanel) gWidget).setData(readIntArray(dataInputStream), GameView.getImageSet(dataInputStream.readInt()), dataInputStream.readInt(), dataInputStream.readInt());
                    } else if (gWidget instanceof GLabel) {
                        ((GLabel) gWidget).setData(dataInputStream.readUTF(), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt());
                    }
                    break;
                case 13:
                case 14:
                    if (gWidget instanceof GTextArea) {
                        ((GTextArea) gWidget).setBack(readIntArray(dataInputStream), GameView.getImageSet(dataInputStream.readInt()), dataInputStream.readShort());
                    } else if (gWidget instanceof GLabel) {
                        ((GLabel) gWidget).setBack(readIntArray(dataInputStream), GameView.getImageSet(dataInputStream.readInt()), dataInputStream.readShort(), dataInputStream.readShort());
                    }
                    break;
                case 15:
                    ((GIcon) gWidget).setIconData(GameView.getImageSet(dataInputStream.readInt()), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt());
                    break;
                case 16:
                    ((GLabel) gWidget).setBackground(GameView.getImageSet(dataInputStream.readInt()), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt());
                    break;
                case 17:
                    ((GPixelLabel) gWidget).setFont(dataInputStream.readByte());
                    break;
                case 18:
                    ((GLabel) gWidget).setLineColorTable(readIntArray(dataInputStream), readBoolean(dataInputStream));
                    break;
                case 19:
                    if (gWidget instanceof GContainer) {
                        ((GContainer) gWidget).batchAdd(uIHandler, uIHandler.getLibGWidget(dataInputStream.readInt()), dataInputStream.readInt(), readIntArray(dataInputStream, true), readStringArray(dataInputStream), readIntArray(dataInputStream));
                    }
                    break;
                case 21:
                    ((GGameIcon) gWidget).setBackground(GameView.getImageSet(dataInputStream.readInt()), dataInputStream.readInt(), dataInputStream.readInt());
                    break;
                case 22:
                    if (gWidget instanceof GGameIcon) {
                        int i = dataInputStream.readInt();
                        boolean z = readBoolean(dataInputStream);
                        ((GGameIcon) gWidget).setRotate(readBoolean(dataInputStream));
                        if (i == 0) {
                            if (GameWorld.myPlayer != null) {
                                gameSpriteCreateSprite = GameSprite.cloneSprite(GameWorld.myPlayer.getPlayerSprite());
                            } else {
                                gameSpriteCreateSprite = null;
                            }
                        } else if (i > 0) {
                            gameSpriteCreateSprite = GameSprite.createSprite(i);
                        } else {
                            gameSpriteCreateSprite = null;
                        }
                        ((GGameIcon) gWidget).setData(gameSpriteCreateSprite, z);
                    }
                    break;
                case 23:
                    ((GLabel) gWidget).setBorderColor(dataInputStream.readInt());
                    break;
                case 24:
                    if (gWidget instanceof GGameBar) {
                        ((GGameBar) gWidget).setBgColor(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt());
                    }
                    break;
                case 25:
                    if (gWidget instanceof GGameBar) {
                        ((GGameBar) gWidget).setFgColor(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt());
                    }
                    break;
                case 26:
                    if (gWidget instanceof GGameBar) {
                        ((GGameBar) gWidget).setValue(dataInputStream.readInt(), dataInputStream.readInt());
                    }
                    break;
                case 27:
                    if (gWidget instanceof GTextArea) {
                        ((GTextArea) gWidget).setData(dataInputStream.readUTF(), dataInputStream.readInt(), dataInputStream.readInt(), readBoolean(dataInputStream));
                    }
                    break;
                case 28:
                    if (gWidget instanceof GTextArea) {
                        ((GTextArea) gWidget).setLineColor(dataInputStream.readInt());
                    }
                    break;
                case 29:
                    ((GContainer) gWidget).addScrollBar(GScrollBar.getScrollBar(dataInputStream.readByte(), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt()));
                    break;
                case 30:
                    ((GWindow) gWidget).setFocus(dataInputStream.readInt());
                    break;
                case 31:
                    ((GIcon) gWidget).setNumberData(GameView.getImageSet(dataInputStream.readInt()), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt());
                    break;
                case 32:
                    ((GLinePanel) gWidget).setUnderLineColor(dataInputStream.readInt());
                    break;
                case 33:
                    if (gWidget instanceof GLabel) {
                        ((GLabel) gWidget).setLeftRightBgColorDisable(readBoolean(dataInputStream));
                    } else if (gWidget instanceof GLinePanel) {
                        ((GLinePanel) gWidget).setLeftRightBgColorDisable(readBoolean(dataInputStream));
                    }
                    break;
                case 34:
                    ((GTextArea) gWidget).setLineSpace(dataInputStream.readInt());
                    break;
                case 35:
                    ((GLabel) gWidget).setSelectBorderColor(dataInputStream.readInt());
                    break;
                case 36:
                    gWidget.setShadeColorTable(readIntArray(dataInputStream));
                    break;
                case 37:
                    gWidget.setFocusShadeColorTable(readIntArray(dataInputStream));
                    break;
                case 38:
                    ((GPixelLabel) gWidget).setPixelColorTable(readIntArray(dataInputStream));
                    break;
                case 39:
                    ((GPixelLabel) gWidget).setFocusPixelColorTable(readIntArray(dataInputStream));
                    break;
                case 40:
                    ((GImageNumer) gWidget).setData(GameView.getImageSet(dataInputStream.readInt()), dataInputStream.readInt(), dataInputStream.readInt());
                    break;
                case 41:
                    ((GImageNumer) gWidget).setNumerString(dataInputStream.readUTF());
                    break;
                case 42:
                    gWidget.setColorTable(readIntArray(dataInputStream));
                    break;
                case 43:
                    gWidget.setFragmentTable(readIntArray(dataInputStream, true));
                    break;
                case 44:
                    gWidget.setFocusFragmentTable(readIntArray(dataInputStream, true));
                    break;
                case 45:
                    ((GSpinner) gWidget).setSpinnerData(GameView.getImageSet(dataInputStream.readInt()), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt());
                    break;
                case 46:
                    if (gWidget instanceof GGameBar) {
                        ((GGameBar) gWidget).setBarType(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt());
                    }
                    break;
                case 47:
                    if (gWidget instanceof GLabel) {
                        ((GLabel) gWidget).setSetting(dataInputStream.readInt(), true);
                    }
                    break;
                case 48:
                    if (gWidget instanceof GLinePanel) {
                        ((GLinePanel) gWidget).setIsDrawViewImage(readBoolean(dataInputStream));
                    }
                    break;
            }
        } catch (Exception unused) {
        }
    }

    private static final GWidget fromGWidget(UIHandler uIHandler, int i, int[] iArr, DataInputStream dataInputStream) throws Exception {
        GWidget gIcon;
        switch (i) {
            case 1:
                gIcon = new GIcon(iArr);
                break;
            case 2:
                gIcon = new GGameIcon(iArr);
                break;
            case 3:
                gIcon = new GImageNumer(iArr);
                break;
            case 4:
                gIcon = new GLabel(iArr);
                break;
            case 5:
                gIcon = new GPixelLabel(iArr);
                break;
            case 6:
                gIcon = new GScrollBar(iArr);
                break;
            case 7:
                gIcon = new GGameBar(iArr);
                break;
            case 8:
                gIcon = new GSpinner(iArr);
                break;
            default:
                switch (i) {
                    case 50:
                        gIcon = new GContainer(iArr);
                        break;
                    case 51:
                        gIcon = new GLinePanel(iArr);
                        break;
                    case 52:
                        gIcon = new GTextArea(iArr);
                        break;
                    case 53:
                        gIcon = new GWindow(iArr);
                        break;
                    default:
                        gIcon = null;
                        break;
                }
                break;
        }
        byte b = dataInputStream.readByte();
        for (int i2 = 0; i2 < b; i2++) {
            parseMethod(uIHandler, gIcon, dataInputStream);
        }
        return gIcon;
    }

    public static Vector parseGWidgetLib(UIHandler uIHandler, DataInputStream dataInputStream) throws Exception {
        Vector vector = new Vector();
        byte b = dataInputStream.readByte();
        for (int i = 0; i < b; i++) {
            vector.addElement(parseUI(uIHandler, dataInputStream));
        }
        return vector;
    }

    public static GWidget parseUI(UIHandler uIHandler, DataInputStream dataInputStream) throws Exception {
        byte b = dataInputStream.readByte();
        int[] iArr = new int[21];
        iArr[19] = -1;
        byte b2 = dataInputStream.readByte();
        for (int i = 0; i < b2; i++) {
            byte b3 = dataInputStream.readByte();
            int i2 = dataInputStream.readInt();
            if (b3 >= 0 && b3 < 21) {
                iArr[b3] = i2;
            }
        }
        GWidget gWidgetFromGWidget = fromGWidget(uIHandler, b, iArr, dataInputStream);
        if (uIHandler != null) {
            uIHandler.addEventGWidget(gWidgetFromGWidget);
        }
        byte b4 = dataInputStream.readByte();
        for (int i3 = 0; i3 < b4; i3++) {
            GWidget ui = parseUI(uIHandler, dataInputStream);
            if (gWidgetFromGWidget instanceof GContainer) {
                ((GContainer) gWidgetFromGWidget).add(ui);
            }
        }
        return gWidgetFromGWidget;
    }
}
