package com.hz.common;

import androidx.core.view.PointerIconCompat;
import com.hz.GameMIDlet;
import com.hz.actor.Model;
import com.hz.core.Define;
import com.hz.main.GameText;
import com.hz.main.GameText2;
import com.hz.main.GameView;
import com.hz.string.PowerString;
import com.lori.app.PipActivity;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.util.Vector;
import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.AlertType;
import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.Item;
import javax.microedition.lcdui.TextField;

/* JADX INFO: loaded from: classes2.dex */
public class Utilities {
    public static final int BAG_KEY = 51;
    public static final int BAG_KEY_NUM = 3;
    public static final int BOTTOM_HCENTER = 33;
    public static final int BOTTOM_LEFT = 36;
    public static final int BOTTOM_RIGHT = 40;
    public static final int COLOR_BACKGROUND = 0;
    public static final int COLOR_BLACK = 0;
    public static final int COLOR_BLUE = 255;
    public static final int COLOR_BROWN = 6710886;
    public static final int COLOR_DARK_BLUE = 4160469;
    public static final int COLOR_DARK_GREEN = 41740;
    public static final int COLOR_DARK_RED = 10366253;
    public static final int COLOR_GOLD_YELLOW = 16439945;
    public static final int COLOR_GOLD_YELLOW2 = 14590764;
    public static final int COLOR_GRAY = 11576954;
    public static final int COLOR_GREEN = 65280;
    public static final int COLOR_MONEY2 = 10144511;
    public static final int COLOR_MONEY3 = 12867346;
    public static final int COLOR_ORANGE = 16753920;
    public static final int COLOR_PINK_PURPLE = 13266943;
    public static final int COLOR_PURPLE = 8388736;
    public static final int COLOR_RED = 16711680;
    public static final int COLOR_WHITE = 16777215;
    public static final int COLOR_YELLOW = 16776960;
    public static final int DIR_KEY = 9999;
    public static final Font FONT;
    public static final int FONT_HEIGHT;
    public static final int FONT_HEIGHT_HALF;
    public static final int FONT_WIDTH;
    public static final int FONT_WIDTH_HALF;
    private static final int HOLD_LENGTH = 8;
    public static final int HOT_KEY_NUM0 = 5;
    public static final int HOT_KEY_NUM1 = 0;
    public static final int HOT_KEY_NUM3 = 1;
    public static final int HOT_KEY_NUM7 = 2;
    public static final int HOT_KEY_NUM9 = 3;
    public static final int HOT_KEY_POUND = 6;
    public static final int HOT_KEY_STAR = 4;
    public static final int HOUR_IN_DAY = 24;
    public static final int H_V = 3;
    public static final int KEY_ALT_STAR = 10752;
    public static final int KEY_DOWN = 56;
    public static final int KEY_FIRE = 53;
    public static final int KEY_LEFT = 52;
    public static final int KEY_NUM0 = 48;
    public static final int KEY_NUM1 = 49;
    public static final int KEY_NUM2 = 50;
    public static final int KEY_NUM3 = 51;
    public static final int KEY_NUM4 = 52;
    public static final int KEY_NUM5 = 53;
    public static final int KEY_NUM6 = 54;
    public static final int KEY_NUM7 = 55;
    public static final int KEY_NUM8 = 56;
    public static final int KEY_NUM9 = 57;
    public static final int KEY_POUND = 35;
    public static final int KEY_RIGHT = 54;
    public static final int KEY_SOFT_LEFT = -6;
    public static final int KEY_SOFT_RIGHT = -7;
    public static final int KEY_STAR = 42;
    public static final int KEY_STAR_NUM0 = 10800;
    public static final int KEY_STAR_NUM1 = 10801;
    public static final int KEY_STAR_NUM2 = 10802;
    public static final int KEY_STAR_NUM3 = 10803;
    public static final int KEY_STAR_NUM4 = 10804;
    public static final int KEY_STAR_NUM5 = 10805;
    public static final int KEY_STAR_NUM6 = 10806;
    public static final int KEY_STAR_NUM7 = 10807;
    public static final int KEY_STAR_NUM8 = 10808;
    public static final int KEY_STAR_NUM9 = 10809;
    public static final int KEY_STAR_POUND = 10787;
    public static final int KEY_STAR_STAR = 10794;
    public static final int KEY_UP = 50;
    public static final int LEFT_VCENTER = 6;
    public static final long MILLIS_IN_DAY = 86400000;
    public static final long MILLIS_IN_HOUR = 3600000;
    public static final int MILLIS_IN_MINUTE = 60000;
    public static final int MILLIS_IN_SECOND = 1000;
    public static final int MINUTE_IN_DAY = 1440;
    public static final int MINUTE_IN_HOUR = 60;
    public static final byte MIRROR = 1;
    public static final byte MIRROR_180 = 2;
    public static final byte MIRROR_270 = 6;
    public static final byte MIRROR_90 = 7;
    public static final byte MIRROR_NO = 0;
    public static final int MISSION_KEY = 55;
    public static final int MISSION_KEY_NUM = 7;
    public static final String NAME_LINK = "_";
    public static final String NAME_PREFIX_BATTLE = "f";
    public static final String NAME_PREFIX_EFFECT = "eff";
    public static final String NAME_PREFIX_MAN = "man";
    public static final String NAME_PREFIX_NPC = "npc";
    public static final String NAME_PREFIX_PET = "p";
    public static final String NAME_PREFIX_TRANSPORT = "hc";
    public static final String NAME_PREFIX_WOMAN = "woman";
    public static final String NAME_SUFFIX_EVENT = ".n";
    public static final String NAME_SUFFIX_FONT = ".t";
    public static final String NAME_SUFFIX_FRAGMENT = ".fr";
    public static final String NAME_SUFFIX_MAP = ".m";
    public static final String NAME_SUFFIX_MAP_MINI = "_mini.m";
    public static final String NAME_SUFFIX_MISSION = ".mss";
    public static final String NAME_SUFFIX_MISSION_TEXT = ".txt";
    public static final String NAME_SUFFIX_PAGE_DATA = ".pd";
    public static final String NAME_SUFFIX_PAGE_NAME = ".pn";
    public static final String NAME_SUFFIX_PL = ".pl";
    public static final String NAME_SUFFIX_PNG = ".png";
    public static final String NAME_SUFFIX_SPRITE = ".spr";
    public static final String NAME_SUFFIX_UI = ".ui";
    public static final String PATH_ANI = "/ani/";
    public static final String PATH_ANI2 = "ani2/";
    public static final String PATH_ANI_2 = "/ani/ani2/";
    public static final String PATH_COMMON = "/common/";
    public static final String PATH_LOGO = "/logo/";
    public static final String PATH_MAP = "/map/";
    public static final String PATH_MISSION = "/mission/";
    public static final String PATH_TITLE = "/title/";
    public static final String PATH_UI = "/ui/";
    public static final int PLAYER_INFO_KEY = 49;
    public static final int PLAYER_KEY_NUM = 1;
    public static final int PL_START_ID = 10000;
    public static final int RIGHT_VCENTER = 10;
    public static final byte ROTATE_180 = 4;
    public static final byte ROTATE_270 = 5;
    public static final byte ROTATE_90 = 3;
    public static final int SECOND_IN_DAY = 86400;
    public static final int SECOND_IN_HOUR = 3600;
    public static final int SECOND_IN_MINUTE = 60;
    public static final int TOP_HCENTER = 17;
    public static final int TOP_LEFT = 20;
    public static final int TOP_RIGHT = 24;
    public static final int TRANS_MIRROR = 2;
    public static final int TRANS_MIRROR_ROT180 = 1;
    public static final int TRANS_MIRROR_ROT270 = 4;
    public static final int TRANS_MIRROR_ROT90 = 7;
    public static final int TRANS_NONE = 0;
    public static final int TRANS_ROT180 = 3;
    public static final int TRANS_ROT270 = 6;
    public static final int TRANS_ROT90 = 5;

    public static int getHotKeyValue(int i) {
        if (i == 35) {
            return 6;
        }
        if (i == 42) {
            return 4;
        }
        if (i == 51) {
            return 1;
        }
        if (i == 55) {
            return 2;
        }
        if (i == 57) {
            return 3;
        }
        if (i != 48) {
            return i != 49 ? -1 : 0;
        }
        return 5;
    }

    public static int getPlKey_imgID(int i) {
        return (i >> 5) & 32767;
    }

    public static int getPlKey_plID(int i) {
        return i & 31;
    }

    public static byte getTransfromAfterMirror(int i) {
        if (i == 0) {
            return (byte) 2;
        }
        if (i == 1) {
            return (byte) 3;
        }
        if (i == 3) {
            return (byte) 1;
        }
        if (i == 4) {
            return (byte) 5;
        }
        if (i == 5) {
            return (byte) 4;
        }
        if (i != 6) {
            return i != 7 ? (byte) 0 : (byte) 6;
        }
        return (byte) 7;
    }

    public static byte getTranslate(byte b) {
        switch (b) {
            case 1:
                return (byte) 2;
            case 2:
                return (byte) 1;
            case 3:
                return (byte) 5;
            case 4:
                return (byte) 3;
            case 5:
                return (byte) 6;
            case 6:
                return (byte) 4;
            case 7:
                return (byte) 7;
            default:
                return (byte) 0;
        }
    }

    private static final boolean isChinese(int i) {
        return (i >= 11904 && i < 44032) || (i >= 63744 && i < 64256) || (i >= 65280 && i < 65504);
    }

    public static boolean isPl(int i) {
        return i >= 10000;
    }

    public static int setPlKey(int i, int i2) {
        return ((i & 32767) << 5) | (i2 & 31);
    }

    static {
        Font font = Font.getFont(0, 0, 0);
        FONT = font;
        int height = font.getHeight();
        FONT_HEIGHT = height;
        FONT_HEIGHT_HALF = height / 2;
        int iStringWidth = font.stringWidth(GameText.STR_FONT);
        FONT_WIDTH = iStringWidth;
        FONT_WIDTH_HALF = iStringWidth / 2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0022  */
    /* JADX WARN: Code duplicated, block: B:17:0x0026  */
    public static void drawGameImage(Graphics graphics, Image image, int i, int i2, int i3) {
        int width;
        int height;
        if (image == null) {
            return;
        }
        if ((i3 & 8) != 0) {
            width = image.getWidth();
        } else {
            if ((i3 & 1) != 0) {
                width = image.getWidth() >> 1;
            }
            if ((i3 & 32) != 0) {
                height = image.getHeight();
            } else {
                if ((i3 & 2) != 0) {
                    height = image.getHeight() >> 1;
                }
                graphics.drawImage(image, i, i2, 20);
            }
            i2 -= height;
            graphics.drawImage(image, i, i2, 20);
        }
        i -= width;
        if ((i3 & 32) != 0) {
            height = image.getHeight();
        } else {
            if ((i3 & 2) != 0) {
                height = image.getHeight() >> 1;
            }
            graphics.drawImage(image, i, i2, 20);
        }
        i2 -= height;
        graphics.drawImage(image, i, i2, 20);
    }

    public static void drawGameImage(Graphics graphics, Image image, int i, int i2, int i3, int i4) {
        if (image == null) {
            return;
        }
        drawGameRegion(graphics, image, 0, 0, image.getWidth(), image.getHeight(), getTranslate((byte) i4), i, i2, i3);
    }

    public static void drawGameRegion(Graphics graphics, Image image, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (image == null) {
            return;
        }
        graphics.drawRegion(image, i, i2, i3, i4, i5, i6, i7, i8);
    }

    public static final byte[] getFileByte(String str) {
        InputStream resourceAsStream = getResourceAsStream(str);
        if (resourceAsStream == null) {
            return null;
        }
        return getFileByte(resourceAsStream);
    }

    public static final byte[] getFileByte(InputStream inputStream) throws Throwable {
        DataInputStream dataInputStream;
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] byteArray = null;
        try {
            dataInputStream = new DataInputStream(inputStream);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[Model.START_SHOULDER];
                    while (true) {
                        int i = dataInputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    }
                    byteArray = byteArrayOutputStream.toByteArray();
                } catch (Exception unused) {
                } catch (Throwable th2) {
                    th = th2;
                    Tool.safeCloseInputStream(dataInputStream);
                    Tool.safeCloseOutputStream(byteArrayOutputStream);
                    throw th;
                }
            } catch (Exception unused2) {
                byteArrayOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream = null;
            }
        } catch (Exception unused3) {
            byteArrayOutputStream = null;
            dataInputStream = null;
        } catch (Throwable th4) {
            dataInputStream = null;
            th = th4;
            byteArrayOutputStream = null;
        }
        Tool.safeCloseInputStream(dataInputStream);
        Tool.safeCloseOutputStream(byteArrayOutputStream);
        return byteArray;
    }

    public static Image readPNGFile(String str) {
        try {
            return Image.createImage(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static InputStream getResourceAsStream(String str) {
        return PipActivity.DEFAULT_ACTIVITY.getClass().getClassLoader().getResourceAsStream("assets" + str);
    }

    public static Image loadColorImage(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return null;
        }
        try {
            if (bArr2 == null) {
                return Image.createImage(bArr, 0, bArr.length);
            }
            byte[] bArr3 = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
            int palette = parsePalette(bArr3);
            if (palette >= 0) {
                applyPalette(bArr3, bArr2, palette);
            }
            return Image.createImage(bArr3, 0, bArr.length);
        } catch (Exception unused) {
            return null;
        }
    }

    private static final int parsePalette(byte[] bArr) {
        int i = 8;
        int length = bArr.length - 8;
        while (i < length) {
            int i2 = Tool.getInt(bArr, i);
            if (bArr[i + 4] == 80 && bArr[i + 5] == 76 && bArr[i + 6] == 84 && bArr[i + 7] == 69) {
                return i;
            }
            i = i + 12 + i2;
        }
        return -1;
    }

    private static final void applyPalette(byte[] bArr, byte[] bArr2, int i) {
        if (bArr == null || bArr2 == null) {
            return;
        }
        int i2 = i + 8;
        try {
            int length = Tool.getInt(bArr, i) + 4;
            if (length > bArr2.length) {
                length = bArr2.length;
            }
            for (int i3 = 0; i3 < length; i3++) {
                bArr[i2 + i3] = bArr2[i3];
            }
        } catch (Exception unused) {
        }
    }

    public static String[] getForm(Form form) {
        int size = form.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            if ((form.get(i2) instanceof ChoiceGroup) || (form.get(i2) instanceof TextField)) {
                i++;
            }
        }
        String[] strArr = new String[i];
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Item item = form.get(i4);
            if (item instanceof ChoiceGroup) {
                ChoiceGroup choiceGroup = (ChoiceGroup) item;
                if (choiceGroup.size() == 1) {
                    strArr[i3] = "" + choiceGroup.isSelected(0);
                } else {
                    strArr[i3] = "" + choiceGroup.getSelectedIndex();
                }
            } else {
                if (item instanceof TextField) {
                    strArr[i3] = ((TextField) item).getString();
                }
            }
            i3++;
        }
        return strArr;
    }

    public static final String manageString(String str, String str2, String str3, boolean z) {
        do {
            int iIndexOf = str.indexOf(str2);
            if (iIndexOf == -1) {
                break;
            }
            str = str.substring(0, iIndexOf) + str3 + str.substring(iIndexOf + str2.length());
        } while (z);
        return str;
    }

    public static String manageString(String str, String[] strArr) {
        String str2 = new String(str);
        for (String str3 : strArr) {
            str2 = manageString(str2, GameText.STR_STALL_PLACE, str3, false);
        }
        return str2;
    }

    public static String manageString(String str, String str2) {
        return manageString(str, GameText.STR_STALL_PLACE, str2, true);
    }

    public static final String[] splitString(String str, Font font, int i) {
        if (str == null || str.equals("")) {
            return new String[]{""};
        }
        Vector vector = new Vector();
        int length = str.length();
        String str2 = null;
        int i2 = 0;
        do {
            int iIndexOf = str.indexOf(10, i2);
            int i3 = i2;
            while (true) {
                int iSplitString = splitString(str, i3);
                if (iIndexOf > -1 && iIndexOf < iSplitString) {
                    iSplitString = iIndexOf;
                }
                String strSubstring = str.substring(i2, iSplitString);
                if (font.stringWidth(strSubstring) > i) {
                    if (i3 != i2) {
                        i2 = i3;
                        break;
                    }
                    for (int length2 = strSubstring.length() - 1; length2 > 0; length2--) {
                        String strSubstring2 = strSubstring.substring(0, length2);
                        if (font.stringWidth(strSubstring2) <= i) {
                            iSplitString = i3 + length2;
                            strSubstring = strSubstring2;
                            break;
                        }
                    }
                } else if (iSplitString == iIndexOf) {
                    iSplitString++;
                } else if (iSplitString < length) {
                    i3 = iSplitString;
                    str2 = strSubstring;
                }
                i2 = iSplitString;
                str2 = strSubstring;
                break;
            }
            vector.addElement(str2);
        } while (i2 < length);
        String[] strArr = new String[vector.size()];
        vector.copyInto(strArr);
        return strArr;
    }

    private static final int splitString(String str, int i) {
        int iIndexOf;
        if (isChinese(str.charAt(i))) {
            return i + 1;
        }
        while (true) {
            iIndexOf = str.indexOf(32, i);
            if (iIndexOf != 0) {
                break;
            }
            i++;
        }
        int length = iIndexOf == -1 ? str.length() : iIndexOf + 1;
        do {
            i++;
            if (i >= length) {
                return length;
            }
        } while (!isChinese(str.charAt(i)));
        return i;
    }

    public static final int getMenuWidth(String[] strArr) {
        return getMenuWidth(strArr, FONT);
    }

    public static final int getMenuWidth(String[] strArr, Font font) {
        if (strArr == null || font == null) {
            return 0;
        }
        int i = 0;
        for (String str : strArr) {
            int iStringWidth = font.stringWidth(str);
            if (i < iStringWidth) {
                i = iStringWidth;
            }
        }
        return i;
    }

    public static String getTimeStrByMin(int i, boolean z) {
        if (i <= 0) {
            return "";
        }
        if (i < 60) {
            return manageString(GameText.STR_MINUTE, i + "");
        }
        int i2 = i / 60;
        if (i / 1440 > 0) {
            return getTimeStrByHour(i2, z);
        }
        int i3 = i % 60;
        String strManageString = manageString(GameText.STR_HOUR, i2 + "");
        if (i3 <= 0 || !z) {
            return strManageString;
        }
        return strManageString + manageString(GameText.STR_MINUTE, i3 + "");
    }

    private static final String getTimeStrByHour(int i, boolean z) {
        if (i <= 0) {
            return "";
        }
        if (i < 24) {
            return manageString(GameText.STR_HOUR, i + "");
        }
        int i2 = i / 24;
        int i3 = i % 24;
        String strManageString = manageString(GameText.STR_DAY, i2 + "");
        if (i3 <= 0 || !z) {
            return strManageString;
        }
        return strManageString + manageString(GameText.STR_HOUR, i3 + "");
    }

    public static String getTimeStrBySec(long j) {
        String string;
        long jCurrentTimeMillis = j - System.currentTimeMillis();
        if (jCurrentTimeMillis <= 0) {
            return "";
        }
        int i = (int) (jCurrentTimeMillis / MILLIS_IN_DAY);
        if (i <= 0) {
            string = "";
        } else {
            StringBuilder sb = new StringBuilder("");
            sb.append(manageString(GameText.STR_DAY, i + ""));
            string = sb.toString();
        }
        long j2 = jCurrentTimeMillis - (((long) i) * MILLIS_IN_DAY);
        int i2 = (int) (j2 / MILLIS_IN_HOUR);
        if (i2 > 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(manageString(GameText.STR_HOUR, i2 + ""));
            string = sb2.toString();
        }
        long j3 = j2 - (((long) i2) * MILLIS_IN_HOUR);
        int i3 = (int) (j3 / 60000);
        if (i3 > 0) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string);
            sb3.append(manageString(GameText.STR_MINUTE, i3 + ""));
            string = sb3.toString();
        }
        int i4 = (int) ((j3 - ((long) (i3 * 60000))) / 1000);
        if (i4 <= 0) {
            return string;
        }
        return string + manageString(GameText2.STR_SECOND, i4 + "");
    }

    public static int[][] getMoneyArray(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 2, 2);
        int i = 0;
        while (true) {
            if (i >= 2) {
                i = 0;
                break;
            }
            if (iArr[i] > 0) {
                break;
            }
            i++;
        }
        int length = iArr.length - 1;
        for (int i2 = i + 1; i2 < iArr.length; i2++) {
            if (iArr[i2] > 0) {
                length = i2;
                break;
            }
        }
        int[] iArr3 = iArr2[0];
        iArr3[0] = iArr[i];
        iArr3[1] = i;
        int[] iArr4 = iArr2[1];
        iArr4[0] = iArr[length];
        iArr4[1] = length;
        return iArr2;
    }

    public static final boolean checkName(String str) {
        String[] strArr = {" ", "\u3000", ".", "。", "%", "&", "*", "#"};
        for (int i = 0; i < 8; i++) {
            if (str.indexOf(strArr[i]) >= 0) {
                return false;
            }
        }
        return true;
    }

    public static final boolean isLetterOrNumber(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if ((cCharAt < '0' || cCharAt > '9') && ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z'))) {
                return false;
            }
        }
        return true;
    }

    public static void alertForm(String str, Displayable displayable) {
        Alert alert = new Alert("", str, null, AlertType.INFO);
        alert.setTimeout(-2);
        GameMIDlet.display.setCurrent(alert, displayable);
    }

    public static String compareColorText(int i, int i2) {
        return ("" + i + " -> ") + compareColorText(i, i2, "" + i2);
    }

    public static String compareColorText(int i, int i2, int i3, int i4, String str) {
        String str2 = (("(" + i + str + i2 + ") -> (") + compareColorText(i, i3, "" + i3)) + str;
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(compareColorText(i2, i4, "" + i4));
        return sb.toString() + ")";
    }

    public static String comparePower(int i, short s, int i2, short s2) {
        String str;
        boolean z = i == i2;
        String strMakeColorString = GameText.STR_NOT_EFFECT;
        if (i <= 0 || i == 131) {
            str = GameText.STR_NOT_EFFECT;
        } else {
            String powerDesc = Define.getPowerDesc(i, s);
            if (Tool.isNullText(powerDesc)) {
                powerDesc = GameText.STR_NOT_EFFECT;
            } else if (!z) {
                powerDesc = PowerString.makeColorString(powerDesc, 65280);
            }
            str = "" + powerDesc;
        }
        String str2 = str + " -> ";
        if (i2 <= 0 || i2 == 131) {
            return str2 + GameText.STR_NOT_EFFECT;
        }
        String powerDesc2 = Define.getPowerDesc(i2, s2);
        if (!Tool.isNullText(powerDesc2)) {
            if (z) {
                strMakeColorString = compareColorText(s, s2, powerDesc2);
            } else {
                strMakeColorString = PowerString.makeColorString(powerDesc2, 65280);
            }
        }
        return str2 + strMakeColorString;
    }

    public static String compareColorText(int i, int i2, String str) {
        if (i2 > i) {
            return "" + PowerString.makeColorString(str, 65280);
        }
        if (i2 == i) {
            return "" + str;
        }
        return "" + PowerString.makeColorString(str, 16711680);
    }

    public static String composeString(Vector vector, int i, int i2) {
        String str;
        if (vector == null || vector.size() <= 0) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        boolean zAppenDescString = true;
        for (int i3 = 0; i3 < vector.size(); i3++) {
            int iIntValue = -1;
            if (vector.elementAt(i3) != null) {
                Object[] objArr = (Object[]) vector.elementAt(i3);
                str = (String) objArr[0];
                Object obj = objArr[1];
                if (obj != null) {
                    iIntValue = ((Integer) obj).intValue();
                }
            } else {
                str = null;
            }
            zAppenDescString = appenDescString(str, zAppenDescString, stringBuffer, i / 2, iIntValue);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(stringBuffer.toString());
        sb.append(zAppenDescString ? "" : "\n");
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    /* JADX WARN: Code duplicated, block: B:21:0x004f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0052  */
    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:26:0x005e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0062 A[LOOP:0: B:28:0x0062->B:34:?, LOOP_START, PHI: r1
  0x0062: PHI (r1v1 int) = (r1v0 int), (r1v2 int) binds: [B:25:0x005c, B:34:?] A[DONT_GENERATE, DONT_INLINE]] */
    private static final boolean appenDescString(String str, boolean z, StringBuffer stringBuffer, int i, int i2) {
        boolean z2;
        StringBuilder sb;
        int iStringWidth;
        if (stringBuffer == null || Tool.isNullText(str)) {
            return z;
        }
        Font font = FONT;
        int iStringWidth2 = font.stringWidth(str);
        if (i != -1) {
            if (i < iStringWidth2) {
                if (!z) {
                    sb = new StringBuilder("\n");
                } else {
                    sb = new StringBuilder();
                }
                sb.append(str);
                sb.append("\n");
                str = sb.toString();
            } else {
                z2 = false;
            }
            if (i2 == -1) {
                stringBuffer.append(str);
            } else {
                stringBuffer.append(PowerString.makeColorString(str, i2));
            }
            if (z2) {
                return true;
            }
            if (!z) {
                stringBuffer.append("\n");
            } else {
                iStringWidth = font.stringWidth(" ");
                if (iStringWidth <= 0) {
                    stringBuffer.append("\n");
                    return false;
                }
                do {
                    stringBuffer.append(" ");
                    iStringWidth2 += iStringWidth;
                } while (iStringWidth2 < i);
            }
            return !z;
        }
        str = str + "\n";
        z2 = true;
        if (i2 == -1) {
            stringBuffer.append(str);
        } else {
            stringBuffer.append(PowerString.makeColorString(str, i2));
        }
        if (z2) {
            return true;
        }
        if (!z) {
            stringBuffer.append("\n");
        } else {
            iStringWidth = font.stringWidth(" ");
            if (iStringWidth <= 0) {
                stringBuffer.append("\n");
                return false;
            }
            do {
                stringBuffer.append(" ");
                iStringWidth2 += iStringWidth;
            } while (iStringWidth2 < i);
        }
        return !z;
    }

    public static Image zoomImage(Image image, int i, int i2, boolean z) {
        if (image == null) {
            return null;
        }
        return com.lori.common.Tool.zoomImage(image, i, i2, z);
    }

    public static Image j2meZoomImage(Image image, int i, int i2, boolean z) {
        int i3 = i;
        int i4 = i2;
        if (image == null) {
            return null;
        }
        int width = image.getWidth();
        int height = image.getHeight();
        if (z) {
            if (width <= i3 && height <= i4) {
                return image;
            }
            int i5 = (i3 * 100) / width;
            int i6 = (i4 * 100) / height;
            if (i5 > i6) {
                i3 = (i6 * width) / 100;
            } else if (i6 > i5) {
                i4 = (i5 * height) / 100;
            }
        }
        int i7 = i3;
        int i8 = i4;
        int[] iArr = new int[width * height];
        image.getRGB(iArr, 0, width, 0, 0, width, height);
        int[] iArr2 = new int[i7];
        int[] iArr3 = new int[i8];
        int i9 = height > i8 ? height : i8;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 <= i9; i14++) {
            iArr3[i10] = i11;
            i12 += height;
            i13 += i8;
            if (i12 > i9) {
                i12 -= i9;
                i11++;
            }
            if (i13 > i9) {
                i13 -= i9;
                i10++;
            }
        }
        int i15 = width > i7 ? width : i7;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        for (int i20 = 0; i20 <= i15; i20++) {
            iArr2[i16] = i17;
            i18 += width;
            i19 += i7;
            if (i18 > i15) {
                i18 -= i15;
                i17++;
            }
            if (i19 > i15) {
                i19 -= i15;
                i16++;
            }
        }
        int[] iArr4 = new int[i7 * i8];
        int i21 = -1;
        int i22 = 0;
        int i23 = 0;
        for (int i24 = 0; i24 < i8; i24++) {
            if (i21 == iArr3[i24]) {
                System.arraycopy(iArr4, i22 - i7, iArr4, i22, i7);
            } else {
                int i25 = 0;
                for (int i26 = 0; i26 < i7; i26++) {
                    iArr4[i22 + i25] = iArr[i23 + iArr2[i26]];
                    i25++;
                }
                i23 += (iArr3[i24] - i21) * width;
            }
            i21 = iArr3[i24];
            i22 += i7;
        }
        return Image.createRGBImage(iArr4, i7, i8, true);
    }

    public static void drawThumbnail(Graphics graphics, Image image, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        if (image != null && i + i3 <= image.getWidth() && i2 + i4 <= image.getHeight()) {
            int i10 = i3 / i6;
            int i11 = i4 / i6;
            for (int i12 = 0; i12 < i11; i12++) {
                int i13 = i2 + (i12 * i6);
                for (int i14 = 0; i14 < i10; i14++) {
                    drawGameRegion(graphics, image, i + (i14 * i6), i13, 1, 1, i5, i7 + i14, i8 + i12, i9);
                }
            }
        }
    }

    public static Image createRGBImage(int i, int i2, int i3) {
        int i4 = i2 * i3;
        int[] iArr = new int[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            iArr[i5] = i;
        }
        return createRGBImage(iArr, i2, i3);
    }

    public static Image createRGBImage(int[] iArr, int i, int i2) {
        return Image.createRGBImage(iArr, i, i2, true);
    }

    public static int getPlanTime(long j) {
        return (int) (j - System.currentTimeMillis());
    }

    public static void drawPlanTime(Graphics graphics, long j, int i, int i2, int i3) {
        drawPlanTime(graphics, j, i, i2, i3, false);
    }

    public static void drawPlanTime(Graphics graphics, long j, int i, int i2, int i3, boolean z) {
        int planTime = getPlanTime(j);
        if (planTime <= 0) {
            return;
        }
        int i4 = planTime / 1000;
        if (i4 <= 0) {
            i4 = 0;
        }
        if (planTime % 1000 != 0) {
            i4++;
        }
        if (z) {
            int i5 = i4 / 60;
            if (i4 % 60 != 0) {
                i5++;
            }
            i4 = i5;
        }
        GameView.drawImageNumber(graphics, GameView.getImageSet(PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW), 0, String.valueOf(i4), i, i2, 0, i3);
    }

    public static void drawPlanTimeStype(Graphics graphics, long j, int i, int i2, int i3, boolean z, short s) {
        int planTime = getPlanTime(j);
        if (planTime <= 0) {
            return;
        }
        int i4 = planTime / 1000;
        if (i4 <= 0) {
            i4 = 0;
        }
        if (planTime % 1000 != 0) {
            i4++;
        }
        if (z) {
            int i5 = i4 / 60;
            if (i4 % 60 != 0) {
                i5++;
            }
            i4 = i5;
        }
        GameView.drawImageNumber(graphics, GameView.getImageSet(s), 0, String.valueOf(i4), i, i2, 0, i3);
    }

    public static void drawBoldLine(int i, int i2, int i3, int i4, int i5, Graphics graphics) {
        graphics.setColor(i5);
        graphics.drawLine(i, i2, i3, i4);
        graphics.drawLine(i - 1, i2, i3 - 1, i4);
        graphics.drawLine(i + 1, i2, i3 + 1, i4);
        graphics.drawLine(i, i2 - 1, i3, i4 - 1);
        graphics.drawLine(i, i2 + 1, i3, i4 + 1);
    }

    public static String getQQToken(String str, boolean z) {
        int iIndexOf;
        String strSubstring;
        if (Tool.isNullText(str) || (iIndexOf = str.indexOf(38)) < 0) {
            return null;
        }
        if (z) {
            strSubstring = str.substring(0, iIndexOf);
        } else {
            strSubstring = str.substring(iIndexOf, str.length());
        }
        int iIndexOf2 = strSubstring.indexOf(61);
        if (iIndexOf2 < 0) {
            return null;
        }
        return strSubstring.substring(iIndexOf2 + 1, strSubstring.length());
    }

    public static String getChangeChnChar(int i) {
        if (i >= 100) {
            return "";
        }
        if (i <= 10) {
            return getChangeChar2(i);
        }
        int i2 = i / 10;
        if (i2 == 1) {
            i2 = 10;
        }
        return getChangeChar2(i2) + getChangeChar2(i % 10);
    }

    public static String getChangeChar2(int i) {
        if (i < 1 || i > 10) {
            return "";
        }
        switch (i) {
            case 1:
                return "一";
            case 2:
                return "二";
            case 3:
                return "三";
            case 4:
                return "四";
            case 5:
                return "五";
            case 6:
                return "六";
            case 7:
                return "七";
            case 8:
                return "八";
            case 9:
                return "九";
            case 10:
                return "十";
            default:
                return "";
        }
    }
}
