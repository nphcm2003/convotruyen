package com.hz.common;

import androidx.exifinterface.media.ExifInterface;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.internal.ServerProtocol;
import com.hz.GameMIDlet;
import com.hz.main.FragmentData;
import com.hz.main.GameText;
import com.hz.main.MsgHandler;
import com.hz.main.WorldMessage;
import com.hz.ui.UIDefine;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Random;
import java.util.Vector;
import javax.microedition.io.ConnectionNotFoundException;
import javax.microedition.pim.PIMItem;
import kotlin.jvm.internal.CharCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
public class Tool {
    public static final int DIVIDE_TEN_THOUSAND = 1;
    public static final int DIVIDE_THOUSAND = 2;
    private static final int MAX_SEED_VALUE = 10000;
    public static Random random = new Random();

    public static short byte2short(byte b) {
        return (short) (b & 255);
    }

    public static void debug(Object obj) {
    }

    public static char getBase64Char(byte b) {
        int i;
        if (b <= 25) {
            i = b + 65;
        } else if (b <= 51) {
            i = b + UIDefine.SUB_TYPE_PLAYER_TURNMONSTER;
        } else {
            if (b > 61) {
                if (b == 62) {
                    return '-';
                }
                return b == 63 ? '_' : ' ';
            }
            i = b - 4;
        }
        return (char) i;
    }

    public static byte getBase64Value(char c) {
        int i;
        if (c >= 'A' && c <= 'Z') {
            i = c - 'A';
        } else if (c >= 'a' && c <= 'z') {
            i = c - 'G';
        } else {
            if (c < '0' || c > '9') {
                if (c == '-') {
                    return (byte) 62;
                }
                return c == '_' ? (byte) 63 : (byte) 0;
            }
            i = c + 4;
        }
        return (byte) i;
    }

    public static int getMaskBitValue(int i) {
        if (i >= 32) {
            return -1;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 |= 1 << i3;
        }
        return i2;
    }

    public static int getXKey(int i) {
        return i & 65535;
    }

    public static int getYKey(int i) {
        return (i >> 16) & 65535;
    }

    public static boolean isBit(int i, int i2) {
        return (i & i2) != 0;
    }

    public static final boolean isColliding(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        return i3 + i > i5 && i < i5 + i7 && i4 + i2 > i6 && i2 < i6 + i8;
    }

    public static boolean rectContain(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        return i <= i5 && i + i3 >= i5 + i7 && i2 <= i6 && i2 + i4 >= i6 + i8;
    }

    public static final boolean rectIn(int i, int i2, int i3, int i4, int i5, int i6) {
        return i <= i5 && i2 <= i6 && i + i3 >= i5 && i2 + i4 >= i6;
    }

    public static int setBit(boolean z, int i, int i2) {
        return z ? i2 | i : (~i) & i2;
    }

    public static int setKeyXY(int i, int i2) {
        return (i & 65535) | ((i2 & 65535) << 16);
    }

    public static int sumValue(int i, int i2, int i3, int i4) {
        int i5 = i + i2;
        if (i5 >= i3) {
            i3 = i5;
        }
        return i3 > i4 ? i4 : i3;
    }

    public static void sleep(long j) {
        if (j <= 0) {
            return;
        }
        try {
            Thread.sleep(j);
        } catch (Exception unused) {
        }
    }

    public static void safeCloseInputStream(InputStream inputStream) {
        if (inputStream == null) {
            return;
        }
        try {
            inputStream.close();
        } catch (Exception unused) {
        }
    }

    public static void safeCloseOutputStream(OutputStream outputStream) {
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.close();
        } catch (Exception unused) {
        }
    }

    public static int parseInt(String str, int i) {
        if (str != null && str.length() > 0) {
            try {
                return Integer.parseInt(str.trim());
            } catch (Exception unused) {
            }
        }
        return i;
    }

    public static int parseInt(String str) {
        return parseInt(str, 0);
    }

    public static long parseLong(String str, long j) {
        if (str != null && str.length() > 0) {
            try {
                return Long.parseLong(str.trim());
            } catch (Exception unused) {
            }
        }
        return j;
    }

    public static long parseLong(String str) {
        return parseLong(str, 0L);
    }

    public static int parseInt16(String str, int i) {
        if (str != null && str.length() > 0) {
            try {
                return Integer.parseInt(str.trim(), 16);
            } catch (Exception unused) {
            }
        }
        return i;
    }

    public static String encode(byte[] bArr) {
        int i;
        if (bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int length = bArr.length;
        stringBuffer.append(getBase64Char((byte) ((length >> 18) & 63)));
        stringBuffer.append(getBase64Char((byte) ((length >> 12) & 63)));
        stringBuffer.append(getBase64Char((byte) ((length >> 6) & 63)));
        stringBuffer.append(getBase64Char((byte) (length & 63)));
        int length2 = bArr.length % 3;
        int length3 = bArr.length - length2;
        for (int i2 = 0; i2 < length3 && (i = i2 + 2) < length; i2 += 3) {
            byte[] bArrBase256ToBase64 = base256ToBase64(bArr[i2], bArr[i2 + 1], bArr[i]);
            stringBuffer.append(getBase64Char(bArrBase256ToBase64[0]));
            stringBuffer.append(getBase64Char(bArrBase256ToBase64[1]));
            stringBuffer.append(getBase64Char(bArrBase256ToBase64[2]));
            stringBuffer.append(getBase64Char(bArrBase256ToBase64[3]));
        }
        if (length2 == 0) {
            return stringBuffer.toString();
        }
        if (length2 == 1) {
            byte[] bArrBase256ToBase65 = base256ToBase64(bArr[length3], (byte) 0, (byte) 0);
            stringBuffer.append(getBase64Char(bArrBase256ToBase65[0]));
            stringBuffer.append(getBase64Char(bArrBase256ToBase65[1]));
            stringBuffer.append(getBase64Char(bArrBase256ToBase65[2]));
            stringBuffer.append(getBase64Char(bArrBase256ToBase65[3]));
        } else {
            byte[] bArrBase256ToBase66 = base256ToBase64(bArr[length3], bArr[length3 + 1], (byte) 0);
            stringBuffer.append(getBase64Char(bArrBase256ToBase66[0]));
            stringBuffer.append(getBase64Char(bArrBase256ToBase66[1]));
            stringBuffer.append(getBase64Char(bArrBase256ToBase66[2]));
            stringBuffer.append(getBase64Char(bArrBase256ToBase66[3]));
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String urlDecode(String str) throws Throwable {
        DataOutputStream dataOutputStream;
        char[] charArray = str.toCharArray();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream2 = null;
        try {
            dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            int i = 0;
            while (i < charArray.length) {
                try {
                    int i2 = i + 1;
                    char cIntValue = charArray[i];
                    if (cIntValue == 37) {
                        StringBuffer stringBuffer = new StringBuffer();
                        int i3 = i + 2;
                        i += 3;
                        stringBuffer.append(charArray[i2]).append(charArray[i3]);
                        cIntValue = Integer.valueOf(stringBuffer.toString(), 16).intValue();
                    } else {
                        i = i2;
                    }
                    dataOutputStream.writeByte(cIntValue);
                } catch (Exception unused) {
                    if (dataOutputStream != null) {
                        try {
                            dataOutputStream.close();
                        } catch (Exception unused2) {
                            return null;
                        }
                    }
                    byteArrayOutputStream.close();
                    return null;
                } catch (Throwable th) {
                    th = th;
                    dataOutputStream2 = dataOutputStream;
                    if (dataOutputStream2 != null) {
                        try {
                            dataOutputStream2.close();
                        } catch (Exception unused3) {
                            throw th;
                        }
                    }
                    byteArrayOutputStream.close();
                    throw th;
                }
            }
            dataOutputStream.flush();
            byteArrayOutputStream.flush();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            String strUrlDecodeArray = urlDecodeArray(byteArray, 0, byteArray.length);
            try {
                dataOutputStream.close();
                byteArrayOutputStream.close();
            } catch (Exception unused4) {
            }
            return strUrlDecodeArray;
        } catch (Exception unused5) {
            dataOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String urlDecodeArray(byte[] bArr, int i, int i2) {
        char c;
        char c2;
        int i3;
        StringBuffer stringBuffer = new StringBuffer();
        int i4 = i2 + i;
        while (i < i4) {
            int i5 = bArr[i];
            if ((i5 & 128) != 0) {
                if ((i5 & 224) == 192) {
                    i++;
                    c2 = (char) ((i5 & 31) << 6);
                    i3 = bArr[i];
                } else if ((i5 & 240) == 224) {
                    int i6 = i + 1;
                    i += 2;
                    c2 = (char) (((char) ((i5 & 15) << 12)) | ((bArr[i6] & 63) << 6));
                    i3 = bArr[i];
                } else if ((i5 & PIMItem.STRING_ARRAY) == 240) {
                    int i7 = i + 2;
                    char c3 = (char) (((char) ((i5 & 7) << 18)) | ((bArr[i + 1] & 63) << 12));
                    i += 3;
                    c2 = (char) (c3 | ((bArr[i7] & 63) << 6));
                    i3 = bArr[i];
                } else {
                    c = '?';
                }
                i5 = c2 | (i3 & 63);
                c = (char) i5;
            } else {
                c = (char) i5;
            }
            stringBuffer.append(c);
            i++;
        }
        return stringBuffer.toString();
    }

    public static String encodeUTF8Simple(String str) {
        try {
            int length = str.length();
            StringBuffer stringBuffer = new StringBuffer();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                int i2 = 65535 & cCharAt;
                if (i2 < 0 || i2 >= 128) {
                    stringBuffer.append(cCharAt);
                } else if (cCharAt == ' ') {
                    stringBuffer.append("%20");
                } else if (cCharAt == '#') {
                    stringBuffer.append("%23");
                } else if (cCharAt == '+') {
                    stringBuffer.append("%2b");
                } else if (cCharAt == '{') {
                    stringBuffer.append("%7b");
                } else if (cCharAt == '.') {
                    stringBuffer.append("%2E");
                } else if (cCharAt == '/') {
                    stringBuffer.append("%2F");
                } else if (cCharAt == '}') {
                    stringBuffer.append("%7d");
                } else if (cCharAt != '~') {
                    switch (cCharAt) {
                        case '%':
                            stringBuffer.append("%25");
                            break;
                        case '&':
                            stringBuffer.append("%26");
                            break;
                        case '\'':
                            stringBuffer.append("%27");
                            break;
                        default:
                            switch (cCharAt) {
                                case '<':
                                    stringBuffer.append("%3c");
                                    break;
                                case '=':
                                    stringBuffer.append("%3d");
                                    break;
                                case '>':
                                    stringBuffer.append("%3e");
                                    break;
                                default:
                                    switch (cCharAt) {
                                        case '[':
                                            stringBuffer.append("%5b");
                                            break;
                                        case '\\':
                                            stringBuffer.append("%5c");
                                            break;
                                        case ']':
                                            stringBuffer.append("%5d");
                                            break;
                                        case '^':
                                            stringBuffer.append("%5e");
                                            break;
                                        default:
                                            stringBuffer.append(cCharAt);
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    stringBuffer.append("%73");
                }
            }
            return stringBuffer.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public static String encodeUTF8(String str) {
        try {
            int length = str.length();
            StringBuffer stringBuffer = new StringBuffer();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                int i2 = cCharAt & CharCompanionObject.MAX_VALUE;
                if (i2 < 0 || i2 >= 128) {
                    if (i2 > 127 && i2 < 2048) {
                        stringBuffer.append("%");
                        stringBuffer.append(byteArrayToHexString(new byte[]{(byte) (((i2 >>> 6) & 31) | GameText.TI_CHAT_SAME_CHANNEL)}));
                        stringBuffer.append("%");
                        stringBuffer.append(byteArrayToHexString(new byte[]{(byte) ((cCharAt & '?') | 128)}));
                    } else if (i2 > 2047 && i2 < 65536) {
                        stringBuffer.append("%");
                        stringBuffer.append(byteArrayToHexString(new byte[]{(byte) (((i2 >>> 12) & 15) | 224)}));
                        stringBuffer.append("%");
                        stringBuffer.append(byteArrayToHexString(new byte[]{(byte) (((i2 >>> 6) & 63) | 128)}));
                        stringBuffer.append("%");
                        stringBuffer.append(byteArrayToHexString(new byte[]{(byte) ((cCharAt & '?') | 128)}));
                    } else if (i2 > 65535 && i2 < 1048575) {
                        stringBuffer.append("%");
                        stringBuffer.append(byteArrayToHexString(new byte[]{(byte) 240}));
                        stringBuffer.append("%");
                        stringBuffer.append(byteArrayToHexString(new byte[]{(byte) (((i2 >>> 12) & 63) | 128)}));
                        stringBuffer.append("%");
                        stringBuffer.append(byteArrayToHexString(new byte[]{(byte) (((i2 >>> 6) & 63) | 128)}));
                        stringBuffer.append("%");
                        stringBuffer.append(byteArrayToHexString(new byte[]{(byte) ((cCharAt & '?') | 128)}));
                    }
                } else if (cCharAt == ' ') {
                    stringBuffer.append("%20");
                } else if (cCharAt == '#') {
                    stringBuffer.append("%23");
                } else if (cCharAt == '+') {
                    stringBuffer.append("%2b");
                } else if (cCharAt == '{') {
                    stringBuffer.append("%7b");
                } else if (cCharAt == '.') {
                    stringBuffer.append("%2E");
                } else if (cCharAt == '/') {
                    stringBuffer.append("%2F");
                } else if (cCharAt == '}') {
                    stringBuffer.append("%7d");
                } else if (cCharAt != '~') {
                    switch (cCharAt) {
                        case '%':
                            stringBuffer.append("%25");
                            break;
                        case '&':
                            stringBuffer.append("%26");
                            break;
                        case '\'':
                            stringBuffer.append("%27");
                            break;
                        default:
                            switch (cCharAt) {
                                case '<':
                                    stringBuffer.append("%3c");
                                    break;
                                case '=':
                                    stringBuffer.append("%3d");
                                    break;
                                case '>':
                                    stringBuffer.append("%3e");
                                    break;
                                default:
                                    switch (cCharAt) {
                                        case '[':
                                            stringBuffer.append("%5b");
                                            break;
                                        case '\\':
                                            stringBuffer.append("%5c");
                                            break;
                                        case ']':
                                            stringBuffer.append("%5d");
                                            break;
                                        case '^':
                                            stringBuffer.append("%5e");
                                            break;
                                        default:
                                            stringBuffer.append(cCharAt);
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    stringBuffer.append("%73");
                }
            }
            return stringBuffer.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    static String byteArrayToHexString(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        String[] strArr = {AppEventsConstants.EVENT_PARAM_VALUE_NO, "1", ExifInterface.GPS_MEASUREMENT_2D, "3", "4", "5", "6", "7", "8", "9", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C", "D", ExifInterface.LONGITUDE_EAST, "F"};
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            stringBuffer.append(strArr[(byte) (((byte) (((byte) (bArr[i] & MsgHandler.CREATE_ERR_REGISTER)) >>> 4)) & 15)]);
            stringBuffer.append(strArr[(byte) (bArr[i] & 15)]);
        }
        return new String(stringBuffer);
    }

    public static byte[] decode(String str) {
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        if (length < 4) {
            return null;
        }
        int base64Value = 0;
        for (int i = 0; i < 4; i++) {
            base64Value = (base64Value << 6) | (getBase64Value(charArray[i]) & 255);
        }
        if (base64Value <= 0) {
            return new byte[0];
        }
        if ((length & 3) != 0) {
            return null;
        }
        byte[] bArr = new byte[base64Value];
        int i2 = 0;
        for (int i3 = 4; i3 < length; i3 += 4) {
            byte[] bArrBase64Tobase256 = base64Tobase256(getBase64Value(charArray[i3]), getBase64Value(charArray[i3 + 1]), getBase64Value(charArray[i3 + 2]), getBase64Value(charArray[i3 + 3]));
            int i4 = i2 + 3 > base64Value ? base64Value - i2 : 3;
            System.arraycopy(bArrBase64Tobase256, 0, bArr, i2, i4);
            i2 += i4;
        }
        return bArr;
    }

    public static byte[] base256ToBase64(byte b, byte b2, byte b3) {
        int i = ((b & 255) << 16) | ((b2 & 255) << 8) | (b3 & 255);
        return new byte[]{(byte) ((i >> 18) & 63), (byte) ((i >> 12) & 63), (byte) ((i >> 6) & 63), (byte) (i & 63)};
    }

    public static byte[] base64Tobase256(byte b, byte b2, byte b3, byte b4) {
        int i = ((b & 63) << 18) | ((b2 & 63) << 12) | ((b3 & 63) << 6) | (b4 & 63);
        return new byte[]{(byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    public static final String[] split(String str, String str2) {
        if (str == null || "".equals(str) || str2 == null || "".equals(str2)) {
            return null;
        }
        Vector vector = new Vector();
        int iIndexOf = str.indexOf(str2);
        while (iIndexOf >= 0) {
            vector.addElement(str.substring(0, iIndexOf));
            str = str.substring(iIndexOf + 1);
            iIndexOf = str.indexOf(str2);
        }
        vector.addElement(str);
        String[] strArr = new String[vector.size()];
        int i = 0;
        for (int i2 = 0; i2 < vector.size(); i2++) {
            String str3 = (String) vector.elementAt(i2);
            if (str3 != null && !"".equals(str3)) {
                strArr[i] = str3;
                i++;
            }
        }
        String[] strArr2 = new String[i];
        System.arraycopy(strArr, 0, strArr2, 0, i);
        return strArr2;
    }

    public static int[] rectGetIntersection(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i5 > i ? i5 : i;
        int i10 = i6 > i2 ? i6 : i2;
        int i11 = i + i3;
        int i12 = i5 + i7;
        if (i12 < i11) {
            i11 = i12;
        }
        int i13 = i2 + i4;
        int i14 = i6 + i8;
        if (i14 < i13) {
            i13 = i14;
        }
        int i15 = i11 - i9;
        int i16 = i13 - i10;
        if (i15 < 0 || i16 < 0) {
            i15 = 0;
            i16 = 0;
        }
        return new int[]{i9, i10, i15, i16};
    }

    public static boolean rectIntersect(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        return isColliding(i, i2, i3, i4, i5, i6, i7, i8);
    }

    public static short getShort(byte[] bArr, int i) {
        int i2;
        if (bArr == null || (i2 = i + 1) >= bArr.length) {
            return (short) 0;
        }
        return (short) ((bArr[i2] & 255) | ((bArr[i] & 255) << 8));
    }

    public static int getInt(byte[] bArr, int i) {
        int i2;
        if (bArr == null || (i2 = i + 3) >= bArr.length) {
            return 0;
        }
        return (bArr[i2] & 255) | (((bArr[i + 2] & 255) | ((((bArr[i] & 255) << 8) | (bArr[i + 1] & 255)) << 8)) << 8);
    }

    public static int getLong(byte[] bArr, int i) {
        int i2;
        if (bArr == null || (i2 = i + 7) >= bArr.length) {
            return 0;
        }
        return (bArr[i2] & 255) | (((bArr[i + 6] & 255) | ((((((((((((bArr[i] & 255) << 8) | (bArr[i + 1] & 255)) << 8) | (bArr[i + 2] & 255)) << 8) | (bArr[i + 3] & 255)) << 8) | (bArr[i + 4] & 255)) << 8) | (bArr[i + 5] & 255)) << 8)) << 8);
    }

    public static String getUTF(byte[] bArr, int i) {
        if (bArr == null || i >= bArr.length - 2) {
            return null;
        }
        short s = getShort(bArr, i);
        int i2 = i + 2;
        if (i2 + s > bArr.length) {
            return null;
        }
        try {
            return new String(bArr, i2, s, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return new String(bArr, i2, (int) s);
        }
    }

    public static final int rand(int i) {
        if (i == 0) {
            return 0;
        }
        return Math.abs(random.nextInt() % i);
    }

    public static final int rand(int i, int i2) {
        int iNextInt = random.nextInt();
        if (iNextInt < 0) {
            iNextInt = -iNextInt;
        }
        return (iNextInt % ((i2 - i) + 1)) + i;
    }

    public static final int nextSeed(int i) {
        return (i + 1) % 10000;
    }

    public static int[] getCopyData(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        int[] iArr2 = new int[iArr.length];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    public static byte[] getCopyByteData(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public static int getOffsetValue(int i, int i2, int i3, int i4) {
        if (i2 <= i3) {
            return (i3 - i2) / 2;
        }
        int i5 = i4 - i;
        if (i5 > 0) {
            return 0;
        }
        int i6 = i3 - i2;
        return i5 < i6 ? i6 : i5;
    }

    public static final int entropy(int i, int i2) {
        return entropy(i, i2, false);
    }

    public static final int entropy(int i, int i2, boolean z) {
        int i3;
        if (i != i2) {
            return ((!z || Math.abs(i - i2) >= 30) && i != (i3 = ((i * 3) + (i2 * 2)) / 5)) ? i3 : i2;
        }
        return i;
    }

    public static int sqrt(int i) {
        if (i < 100) {
            int i2 = 9;
            while (i < i2 * i2) {
                i2--;
            }
            return i2;
        }
        int iSqrt = sqrt(i / 100);
        int i3 = i - ((iSqrt * iSqrt) * 100);
        int i4 = iSqrt * 20;
        int i5 = i3 / i4;
        while ((i4 + i5) * i5 > i3) {
            i5--;
        }
        return (iSqrt * 10) + i5;
    }

    public static int getCost(int i, int i2, int i3, int i4) {
        int iAbs = Math.abs(i - i3);
        int iAbs2 = Math.abs(i2 - i4);
        return sqrt((iAbs * iAbs) + (iAbs2 * iAbs2));
    }

    public static String appendString(String[] strArr, int i, int i2) {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        if (strArr != null) {
            while (i < i2) {
                if (i >= 0 && i < strArr.length && (str = strArr[i]) != null) {
                    stringBuffer.append(str);
                }
                i++;
            }
        }
        return stringBuffer.toString();
    }

    public static void error(Object obj) {
        if (obj == null) {
            return;
        }
        WorldMessage.addSystemChat(obj.toString());
    }

    public static void log(Object obj) {
        if (obj == null) {
            return;
        }
        System.err.println("世界OL= " + obj.toString());
    }

    public static String join(short[] sArr, String str) {
        StringBuffer stringBuffer = new StringBuffer();
        if (sArr == null) {
            return "";
        }
        for (short s : sArr) {
            stringBuffer.append((int) s);
            stringBuffer.append(str);
        }
        return stringBuffer.toString();
    }

    public static String join(byte[] bArr, String str) {
        StringBuffer stringBuffer = new StringBuffer();
        if (bArr == null) {
            return "";
        }
        for (byte b : bArr) {
            stringBuffer.append((int) b);
            stringBuffer.append(str);
        }
        return stringBuffer.toString();
    }

    public static String join(int[] iArr, String str) {
        StringBuffer stringBuffer = new StringBuffer();
        if (iArr == null) {
            return "";
        }
        for (int i : iArr) {
            stringBuffer.append(i);
            stringBuffer.append(str);
        }
        return stringBuffer.toString();
    }

    public static String join(String[] strArr, String str) {
        StringBuffer stringBuffer = new StringBuffer();
        if (strArr == null) {
            return "";
        }
        for (String str2 : strArr) {
            stringBuffer.append(str2);
            stringBuffer.append(str);
        }
        return stringBuffer.toString();
    }

    public static void printArray(Object[] objArr, String str) {
        if (objArr == null) {
            error("printArray == null");
            return;
        }
        for (int i = 0; i < objArr.length; i++) {
            debug(str + "[" + i + "]=" + objArr[i]);
        }
    }

    public static boolean isEmulator() {
        char c;
        try {
            c = Class.forName("java.applet.Applet") != null ? (char) 1 : (char) 0;
        } catch (Exception unused) {
        }
        if (c == 0) {
            try {
                if (Class.forName("emulator.Emulator") != null) {
                    c = 2;
                }
            } catch (Exception unused2) {
            }
        }
        if (c == 0 && Runtime.getRuntime().totalMemory() - 3146203 == 4853797) {
            c = 3;
        }
        return c != 0;
    }

    public static boolean isCameraSupport() {
        String property = System.getProperty("supports.video.capture");
        return property != null && property.indexOf(ServerProtocol.DIALOG_RETURN_SCOPES_TRUE) >= 0;
    }

    public static final Integer getSkillKey(int i, byte b) {
        return new Integer((i & 16777215) | (b << 24));
    }

    public static final String[] getStringArrayByVector(Vector vector) {
        if (vector == null || vector.size() <= 0) {
            return null;
        }
        String[] strArr = new String[vector.size()];
        for (int i = 0; i < vector.size(); i++) {
            String str = (String) vector.elementAt(i);
            if (str != null) {
                strArr[i] = str;
            }
        }
        return strArr;
    }

    public static final int[] getIntArrayByVector(Vector vector) {
        if (vector == null || vector.size() <= 0) {
            return null;
        }
        int[] iArr = new int[vector.size()];
        for (int i = 0; i < vector.size(); i++) {
            Integer num = (Integer) vector.elementAt(i);
            if (num == null) {
                iArr[i] = -1;
            } else {
                iArr[i] = num.intValue();
            }
        }
        return iArr;
    }

    public static boolean isArrayIndexOutOfBounds(int i, Object obj) {
        int size;
        if (obj == null) {
            return true;
        }
        if (obj instanceof byte[]) {
            size = ((byte[]) obj).length;
        } else if (obj instanceof short[]) {
            size = ((short[]) obj).length;
        } else if (obj instanceof int[]) {
            size = ((int[]) obj).length;
        } else if (obj instanceof String[]) {
            size = ((String[]) obj).length;
        } else {
            size = obj instanceof Vector ? ((Vector) obj).size() : 0;
        }
        return i < 0 || i >= size;
    }

    public static final int binarySearch(short[] sArr, int i) {
        if (sArr == null) {
            return -1;
        }
        int length = sArr.length - 1;
        int i2 = length >> 1;
        int i3 = 0;
        while (i3 <= length) {
            short s = sArr[i2];
            if (i == s) {
                return i2;
            }
            if (i > s) {
                i3 = i2 + 1;
            } else {
                length = i2 - 1;
            }
            i2 = (i3 + length) >> 1;
        }
        return -1;
    }

    public static int countByteArrayHashSize(Hashtable hashtable) {
        int length;
        int length2 = 0;
        if (hashtable == null) {
            return 0;
        }
        Enumeration enumerationElements = hashtable.elements();
        while (enumerationElements.hasMoreElements()) {
            Object objNextElement = enumerationElements.nextElement();
            if (objNextElement != null) {
                if (objNextElement instanceof byte[]) {
                    length = ((byte[]) objNextElement).length;
                } else if (objNextElement instanceof FragmentData) {
                    FragmentData fragmentData = (FragmentData) objNextElement;
                    if (fragmentData.data != null) {
                        length2 += fragmentData.data.length;
                    }
                    if (fragmentData.pngData != null) {
                        length = fragmentData.pngData.length;
                    }
                }
                length2 += length;
            }
        }
        return length2;
    }

    public static String getPointValue(int i, int i2) {
        if (i == 0 || i2 <= 0) {
            return String.valueOf(i);
        }
        String strValueOf = String.valueOf(i < 0 ? -i : i);
        try {
            int length = strValueOf.length() - i2;
            if (length > 0) {
                strValueOf = strValueOf.substring(0, length) + "." + strValueOf.substring(length);
            } else {
                int i3 = -length;
                for (int i4 = 0; i4 < i3; i4++) {
                    strValueOf = AppEventsConstants.EVENT_PARAM_VALUE_NO + strValueOf;
                }
                strValueOf = "0." + strValueOf;
            }
            while (strValueOf.length() > 0) {
                char cCharAt = strValueOf.charAt(strValueOf.length() - 1);
                if (cCharAt != '0') {
                    if (cCharAt != '.') {
                        break;
                    }
                    strValueOf = strValueOf.substring(0, strValueOf.length() - 1);
                    break;
                }
                strValueOf = strValueOf.substring(0, strValueOf.length() - 1);
            }
        } catch (Exception unused) {
        }
        if (i >= 0) {
            return strValueOf;
        }
        return "-" + strValueOf;
    }

    public static String doubleDivideCal(int i, int i2) {
        char cCharAt;
        if (i2 <= 0) {
            return null;
        }
        int length = Integer.toString(i2).length();
        int i3 = 1;
        for (int i4 = 0; i4 < length; i4++) {
            i3 *= 10;
        }
        String strSubstring = ((i * i3) / i2) + "";
        int i5 = 0;
        while (i5 < length) {
            int i6 = i5 + 1;
            if (strSubstring.length() <= i6) {
                strSubstring = AppEventsConstants.EVENT_PARAM_VALUE_NO + strSubstring;
            }
            if (i5 == length - 1) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - length) + "." + strSubstring.substring(strSubstring.length() - length, strSubstring.length());
                break;
            }
            i5 = i6;
        }
        while (strSubstring.length() > 0 && ((cCharAt = strSubstring.charAt(strSubstring.length() - 1)) == '0' || cCharAt == '.')) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        return strSubstring;
    }

    public static void addChoiceMenu(Vector vector, String str, Vector vector2, int i) {
        vector.addElement(str);
        vector2.addElement(i <= 0 ? null : new Integer(i));
    }

    public static void addChoiceMenu(Vector vector, String str, Vector vector2, int i, Vector vector3, int i2) {
        vector.addElement(str);
        vector2.addElement(i <= 0 ? null : new Integer(i));
        vector3.addElement(new Integer(i2));
    }

    public static boolean isNullText(String str) {
        return str == null || str.trim().equals("");
    }

    public static int getBitNum(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < 8; i3++) {
            if (isBit(1 << i3, i)) {
                i2++;
            }
        }
        return i2;
    }

    public static final boolean platformRequest(String str) {
        try {
            GameMIDlet.instance.platformRequest(str);
            return true;
        } catch (ConnectionNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean isNumberString(String str) {
        if (isNullText(str)) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt < '0' || cCharAt > '9') {
                return false;
            }
        }
        return true;
    }

    public static boolean isPhoneString(String str, StringBuffer stringBuffer) {
        if (stringBuffer == null) {
            stringBuffer = new StringBuffer();
        }
        if (!isNumberString(str)) {
            stringBuffer.append(GameText.STR_TEL_PHONE_TYPE_ERROR);
            return false;
        }
        if (str.length() != 11) {
            stringBuffer.append(GameText.STR_TEL_PHONE_NUM_ERROR);
            return false;
        }
        if (str.startsWith("1")) {
            return true;
        }
        stringBuffer.append(GameText.STR_TEL_PHONE_ERROR);
        return false;
    }

    public static String getMoneyText(int i, int i2) {
        if (i <= 0) {
            return i + "";
        }
        return i + "";
    }

    public static boolean CheckArrayContains(int[] iArr, int[] iArr2) {
        if (iArr.length > 0 && iArr2.length > 0) {
            for (int i = 0; i < iArr.length; i++) {
                if (iArr[i] == iArr2[0]) {
                    for (int i2 = 0; i2 < iArr2.length; i2++) {
                        if (iArr2[i2] != iArr[i + i2]) {
                            return false;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static int sizeOfInt(int i) {
        return (i + "").length();
    }
}
