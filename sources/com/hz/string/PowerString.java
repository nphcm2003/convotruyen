package com.hz.string;

import com.facebook.appevents.AppEventsConstants;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import java.util.Vector;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes2.dex */
public class PowerString {
    private static final char CHAR_BAG = 'b';
    private static final char CHAR_COLOR_STRING = 'c';
    private static final char CHAR_END = 'p';
    private static final char CHAR_FACE_ICON = 'f';
    private static final char CHAR_ICON = 'i';
    private static final char CHAR_MISSION = 'm';
    private static final char CHAR_SPLIT = '/';
    public static final int LENGTH_BAG = 4;
    public static final int LENGTH_FACE_ICON = 4;
    public static final int LENGTH_ICON = 7;
    public static final int LENGTH_MISSION = 6;
    public static final int LENGTH_STRING = 8;
    public static final String UNDERLINE_CHAR = "{}";
    private StringEntity[] entities;
    private Font font;
    private int height;
    private int iconOffset = 0;
    private int width;

    public static String makeItemIconString(int i, int i2, int i3) {
        return makeIndexValue(CHAR_ICON, i3, i, i2 + 1);
    }

    public static String makeIconString(int i, int i2) {
        return makeIndexValue(CHAR_ICON, i, i2, 0);
    }

    public static String makeFaceString(int i) {
        return makeIndexValue(CHAR_FACE_ICON, i, -1, -1);
    }

    public static String makeBagString(int i) {
        return makeIndexValue(CHAR_BAG, i, -1, -1);
    }

    public static String makeCountryString() {
        return "<c>";
    }

    public static String makeMissionString(int i) {
        String strMakeIndexValue = makeIndexValue(CHAR_MISSION, i, -1, -1);
        int length = 6 - strMakeIndexValue.length();
        if (length <= 0 || strMakeIndexValue.length() <= 2) {
            return strMakeIndexValue;
        }
        String str = "";
        for (int i2 = 0; i2 < length; i2++) {
            str = str + AppEventsConstants.EVENT_PARAM_VALUE_NO;
        }
        return strMakeIndexValue.substring(0, 2) + str + strMakeIndexValue.substring(2);
    }

    public static String makeColorString(String str, int i) {
        return makeColorString(str, i, false);
    }

    public static String makeColorString(String str, int i, boolean z) {
        StringBuffer stringBuffer = new StringBuffer("/c");
        stringBuffer.append(toHexString(i));
        if (z) {
            stringBuffer.append(UNDERLINE_CHAR);
        }
        stringBuffer.append(str);
        stringBuffer.append("/p");
        return stringBuffer.toString();
    }

    private static final String makeIndexValue(char c, int i, int i2, int i3) {
        StringBuffer stringBuffer = new StringBuffer("/");
        stringBuffer.append(c);
        if (i < 10) {
            stringBuffer.append(AppEventsConstants.EVENT_PARAM_VALUE_NO);
        }
        stringBuffer.append(i);
        if (i2 >= 0) {
            if (i2 < 10) {
                stringBuffer.append(AppEventsConstants.EVENT_PARAM_VALUE_NO);
            }
            stringBuffer.append(i2);
        }
        if (i3 >= 0) {
            stringBuffer.append(i3);
        }
        return stringBuffer.toString();
    }

    private static final String toHexString(int i) {
        try {
            String hexString = Integer.toHexString(i);
            try {
                int length = hexString.length();
                if (length <= 0 || length >= 6) {
                    return hexString;
                }
                for (int i2 = 0; i2 < 6 - length; i2++) {
                    hexString = AppEventsConstants.EVENT_PARAM_VALUE_NO + hexString;
                }
                return hexString;
            } catch (Exception unused) {
                return hexString;
            }
        } catch (Exception unused2) {
            return "";
        }
    }

    private PowerString(Font font) {
        this.font = font;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public Font getFont() {
        return this.font;
    }

    private void initWidthAndHeight() {
        if (this.entities == null) {
            return;
        }
        int i = 0;
        int width = 0;
        int height = 0;
        while (true) {
            StringEntity[] stringEntityArr = this.entities;
            if (i < stringEntityArr.length) {
                StringEntity stringEntity = stringEntityArr[i];
                if (stringEntity != null) {
                    width += stringEntity.getWidth();
                    if (stringEntity.getHeight() > height) {
                        height = stringEntity.getHeight();
                    }
                }
                i++;
            } else {
                this.width = width;
                this.height = height;
                return;
            }
        }
    }

    public String getValue() {
        String str = "";
        if (this.entities == null) {
            return "";
        }
        int i = 0;
        while (true) {
            StringEntity[] stringEntityArr = this.entities;
            if (i >= stringEntityArr.length) {
                return str;
            }
            StringEntity stringEntity = stringEntityArr[i];
            if (stringEntity != null) {
                str = str + stringEntity.getStrValue();
            }
            i++;
        }
    }

    public void setIconOffset(int i) {
        this.iconOffset = i;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0020  */
    /* JADX WARN: Code duplicated, block: B:18:0x0024  */
    /* JADX WARN: Code duplicated, block: B:22:0x003b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0051 A[SYNTHETIC] */
    public void draw(Graphics graphics, int i, int i2, int i3) {
        int i4;
        int i5;
        int color;
        int i6;
        int i7;
        StringEntity[] stringEntityArr;
        StringEntity stringEntity;
        if (this.entities == null) {
            return;
        }
        if ((i3 & 1) != 0) {
            i4 = this.width >> 1;
        } else {
            if ((i3 & 8) != 0) {
                i4 = this.width;
            }
            if ((i3 & 2) != 0) {
                i5 = this.height >> 1;
            } else {
                if ((i3 & 32) != 0) {
                    i5 = this.height;
                }
                color = graphics.getColor();
                graphics.setFont(this.font);
                i6 = i2 + (this.height >> 1);
                i7 = 0;
                while (true) {
                    stringEntityArr = this.entities;
                    if (i7 < stringEntityArr.length) {
                        stringEntity = stringEntityArr[i7];
                        if (stringEntity == null) {
                            stringEntity.setIconOffset(this.iconOffset);
                            stringEntity.draw(graphics, i, i6, 6);
                            graphics.setColor(color);
                            i += stringEntity.getWidth();
                        }
                        i7++;
                    } else {
                        graphics.setColor(color);
                        graphics.setFont(Utilities.FONT);
                        return;
                    }
                }
            }
            i2 -= i5;
            color = graphics.getColor();
            graphics.setFont(this.font);
            i6 = i2 + (this.height >> 1);
            i7 = 0;
            while (true) {
                stringEntityArr = this.entities;
                if (i7 < stringEntityArr.length) {
                    stringEntity = stringEntityArr[i7];
                    if (stringEntity == null) {
                        stringEntity.setIconOffset(this.iconOffset);
                        stringEntity.draw(graphics, i, i6, 6);
                        graphics.setColor(color);
                        i += stringEntity.getWidth();
                    }
                    i7++;
                } else {
                    graphics.setColor(color);
                    graphics.setFont(Utilities.FONT);
                    return;
                }
            }
        }
        i -= i4;
        if ((i3 & 2) != 0) {
            i5 = this.height >> 1;
        } else {
            if ((i3 & 32) != 0) {
                i5 = this.height;
            }
            color = graphics.getColor();
            graphics.setFont(this.font);
            i6 = i2 + (this.height >> 1);
            i7 = 0;
            while (true) {
                stringEntityArr = this.entities;
                if (i7 < stringEntityArr.length) {
                    stringEntity = stringEntityArr[i7];
                    if (stringEntity == null) {
                        stringEntity.setIconOffset(this.iconOffset);
                        stringEntity.draw(graphics, i, i6, 6);
                        graphics.setColor(color);
                        i += stringEntity.getWidth();
                    }
                    i7++;
                } else {
                    graphics.setColor(color);
                    graphics.setFont(Utilities.FONT);
                    return;
                }
            }
        }
        i2 -= i5;
        color = graphics.getColor();
        graphics.setFont(this.font);
        i6 = i2 + (this.height >> 1);
        i7 = 0;
        while (true) {
            stringEntityArr = this.entities;
            if (i7 < stringEntityArr.length) {
                stringEntity = stringEntityArr[i7];
                if (stringEntity == null) {
                    stringEntity.setIconOffset(this.iconOffset);
                    stringEntity.draw(graphics, i, i6, 6);
                    graphics.setColor(color);
                    i += stringEntity.getWidth();
                }
                i7++;
            } else {
                graphics.setColor(color);
                graphics.setFont(Utilities.FONT);
                return;
            }
        }
    }

    private final int findEndCharIndex(String str, int i, int i2) {
        int i3;
        int i4 = 0;
        while (i < i2) {
            if (str.charAt(i) == '/' && (i3 = i + 1) < i2) {
                char cCharAt = str.charAt(i3);
                if (cCharAt == 'c') {
                    i4++;
                } else if (cCharAt == 'p') {
                    if (i4 <= 0) {
                        return i;
                    }
                    i4--;
                }
                i += 2;
            }
            i++;
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0153  */
    private final void analyzeString(String str, int i, boolean z) {
        int i2;
        int iFindEndCharIndex;
        boolean z2;
        int length;
        if (str == null || str.equals("")) {
            return;
        }
        int length2 = str.length();
        int i3 = 0;
        int length3 = 0;
        while (i3 < length2) {
            char cCharAt = str.charAt(i3);
            boolean z3 = true;
            if (cCharAt == '\n') {
                if (length3 < i3) {
                    addNormalStringEntity(str.substring(length3, i3), i, z, this.font);
                }
                StringEntity stringEntity = new StringEntity((byte) 7);
                stringEntity.setLength(1);
                addEntity(stringEntity);
                length3 = stringEntity.getLength() + i3;
                i3 = length3;
            } else {
                if (cCharAt != '/' || (i2 = i3 + 1) >= length2) {
                    z3 = false;
                } else {
                    char cCharAt2 = str.charAt(i2);
                    if (cCharAt2 == 'c') {
                        int i4 = i3 + 8;
                        if (i4 < length2 && (iFindEndCharIndex = findEndCharIndex(str, i4, length2)) != -1) {
                            if (length3 < i3) {
                                addNormalStringEntity(str.substring(length3, i3), i, z, this.font);
                            }
                            int int16 = Tool.parseInt16(str.substring(i3 + 2, i4), -1);
                            String strSubstring = str.substring(i4, iFindEndCharIndex);
                            if (strSubstring == null || strSubstring.length() < 2 || !strSubstring.startsWith(UNDERLINE_CHAR)) {
                                z2 = false;
                            } else {
                                strSubstring = strSubstring.substring(2);
                                z2 = true;
                            }
                            analyzeString(strSubstring, int16, z2);
                            i3 = iFindEndCharIndex + 2;
                            length3 = i3;
                        } else {
                            z3 = false;
                        }
                    } else if (cCharAt2 != 'f') {
                        if (cCharAt2 == 'i' && i3 + 7 <= length2) {
                            if (length3 < i3) {
                                addNormalStringEntity(str.substring(length3, i3), i, z, this.font);
                            }
                            StringEntity stringEntity2 = new StringEntity((byte) 3);
                            int i5 = Tool.parseInt("" + str.charAt(i3 + 2) + str.charAt(i3 + 3), -1);
                            int i6 = Tool.parseInt("" + str.charAt(i3 + 4) + str.charAt(i3 + 5), -1);
                            StringBuilder sb = new StringBuilder("");
                            sb.append(str.charAt(i3 + 6));
                            stringEntity2.initIconData(i5, i6, Tool.parseInt(sb.toString(), -1));
                            addEntity(stringEntity2);
                            length = stringEntity2.getLength();
                            i3 += length;
                            length3 = i3;
                        } else {
                            z3 = false;
                        }
                    } else if (i3 + 4 > length2) {
                        z3 = false;
                    } else {
                        if (length3 < i3) {
                            addNormalStringEntity(str.substring(length3, i3), i, z, this.font);
                        }
                        StringEntity stringEntity3 = new StringEntity((byte) 4);
                        stringEntity3.initFaceIconData(Tool.parseInt("" + str.charAt(i3 + 2) + str.charAt(i3 + 3), -1));
                        addEntity(stringEntity3);
                        length = stringEntity3.getLength();
                        i3 += length;
                        length3 = i3;
                    }
                }
                if (!z3) {
                    i3++;
                }
            }
        }
        if (length3 < length2) {
            addNormalStringEntity(str.substring(length3, length2), i, z, this.font);
        }
    }

    private StringEntity addNormalStringEntity(String str, int i, boolean z, Font font) {
        StringEntity stringEntity = new StringEntity((byte) 1);
        stringEntity.initStringData(str, i, z, font);
        addEntity(stringEntity);
        return stringEntity;
    }

    private void addEntity(StringEntity stringEntity) {
        if (stringEntity == null) {
            return;
        }
        StringEntity[] stringEntityArr = this.entities;
        if (stringEntityArr == null) {
            this.entities = new StringEntity[]{stringEntity};
            return;
        }
        int length = stringEntityArr.length;
        StringEntity[] stringEntityArr2 = new StringEntity[length + 1];
        System.arraycopy(stringEntityArr, 0, stringEntityArr2, 0, stringEntityArr.length);
        stringEntityArr2[length] = stringEntity;
        this.entities = stringEntityArr2;
    }

    private PowerString[] split(int i) {
        if (this.entities == null) {
            return new PowerString[]{this};
        }
        Vector vector = new Vector();
        PowerString powerString = new PowerString(this.font);
        int i2 = 0;
        int width = 0;
        while (true) {
            StringEntity[] stringEntityArr = this.entities;
            if (i2 >= stringEntityArr.length) {
                break;
            }
            StringEntity stringEntity = stringEntityArr[i2];
            if (stringEntity != null) {
                if (stringEntity.getType() == 7) {
                    vector.addElement(powerString);
                    powerString = new PowerString(this.font);
                    width = stringEntity.getWidth();
                } else if (stringEntity.getWidth() + width <= i) {
                    width += stringEntity.getWidth();
                    powerString.addEntity(stringEntity);
                } else if (!stringEntity.isStringEntity()) {
                    vector.addElement(powerString);
                    powerString = new PowerString(this.font);
                    powerString.addEntity(stringEntity);
                    width = stringEntity.getWidth();
                } else {
                    String strValue = stringEntity.getStrValue();
                    int i3 = i - width;
                    String[] strArrSplitString = Utilities.splitString(strValue, this.font, i3);
                    if (strArrSplitString != null && strArrSplitString.length > 0) {
                        String str = strArrSplitString[0];
                        if (this.font.stringWidth(str) <= i3) {
                            powerString.addNormalStringEntity(str, stringEntity.index, stringEntity.isUnderLine(), this.font);
                            strValue = Tool.appendString(strArrSplitString, 1, strArrSplitString.length);
                        }
                        vector.addElement(powerString);
                        powerString = new PowerString(this.font);
                        String[] strArrSplitString2 = Utilities.splitString(strValue, this.font, i);
                        if (strArrSplitString2 == null || strArrSplitString2.length <= 0) {
                            width = 0;
                        } else {
                            for (int i4 = 0; i4 < strArrSplitString2.length - 1; i4++) {
                                PowerString powerString2 = new PowerString(this.font);
                                powerString2.addNormalStringEntity(strArrSplitString2[i4], stringEntity.index, stringEntity.isUnderLine(), this.font);
                                vector.addElement(powerString2);
                            }
                            powerString = new PowerString(this.font);
                            width = powerString.addNormalStringEntity(strArrSplitString2[strArrSplitString2.length - 1], stringEntity.index, stringEntity.isUnderLine(), this.font).getWidth();
                        }
                    }
                }
            }
            i2++;
        }
        if (width != 0) {
            vector.addElement(powerString);
        }
        if (vector.size() == 0) {
            return null;
        }
        int size = vector.size();
        PowerString[] powerStringArr = new PowerString[size];
        for (int i5 = 0; i5 < size; i5++) {
            PowerString powerString3 = (PowerString) vector.elementAt(i5);
            powerStringArr[i5] = powerString3;
            if (powerString3 != null) {
                powerString3.initWidthAndHeight();
            }
        }
        return powerStringArr;
    }

    private static final PowerString[] spiltPowerString(PowerString powerString, int i) {
        if (powerString == null) {
            return new PowerString[0];
        }
        return powerString.split(i);
    }

    public static PowerString createPowerString(String str, Font font) {
        PowerString powerString = new PowerString(font);
        try {
            powerString.analyzeString(str, -1, false);
        } catch (Exception unused) {
        }
        powerString.initWidthAndHeight();
        return powerString;
    }

    public static PowerString[] splitPowerString(String str, Font font, int i) {
        return spiltPowerString(createPowerString(str, font), i);
    }
}
