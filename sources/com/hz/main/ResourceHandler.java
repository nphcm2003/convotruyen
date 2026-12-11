package com.hz.main;

import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.map.GameMap;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes2.dex */
public class ResourceHandler {
    private static final int ANI_PNG_PAK = 19;
    public static final int MAX_MAP_CACHE = 50000;
    public static final int PACKAGE_DATA_FR = 3;
    public static final int PACKAGE_DATA_MAP = 1;
    public static final int PACKAGE_DATA_PL = 2;
    public static Hashtable mapImage = new Hashtable();
    public static byte[][] packFrData;
    public static short[] packFrIDList;
    public static byte[][] packImgData;
    public static short[] packImgIDList;

    private static final int getAniPlPakIDByIndex(int i) {
        if (i < 6000) {
            return 200;
        }
        if (i < 8000) {
            return 201;
        }
        if (i < 8385) {
            return 202;
        }
        if (i < 10000) {
            return 203;
        }
        return i < 20000 ? 204 : -1;
    }

    private static final int getAniPngPakIDByIndex(int i) {
        if (i < 2000) {
            return 10;
        }
        if (i < 4000) {
            return 11;
        }
        if (i < 5000) {
            return 12;
        }
        if (i < 6000) {
            return 13;
        }
        if (i < 7000) {
            return 14;
        }
        if (i < 8000) {
            return 15;
        }
        if (i < 8065) {
            return 30;
        }
        if (i < 8129) {
            return 31;
        }
        if (i < 8193) {
            return 32;
        }
        if (i < 8257) {
            return 33;
        }
        if (i < 8321) {
            return 34;
        }
        if (i < 8385) {
            return 35;
        }
        if (i < 8449) {
            return 36;
        }
        if (i < 8513) {
            return 37;
        }
        if (i < 8577) {
            return 38;
        }
        if (i < 8641) {
            return 39;
        }
        if (i < 8705) {
            return 40;
        }
        if (i < 8833) {
            return 41;
        }
        if (i < 12000) {
            return 16;
        }
        if (i < 14000) {
            return i >= 12117 ? 22 : 17;
        }
        if (i < 14061) {
            return 18;
        }
        if (i < 14125) {
            return 49;
        }
        if (i < 15000) {
            return 48;
        }
        if (i < 16000) {
            return 19;
        }
        if (i < 17000) {
            return 20;
        }
        if (i < 18082) {
            return 21;
        }
        if (i < 19000) {
            return 23;
        }
        return i < 20000 ? 24 : -1;
    }

    private static final int getUIPakIDByIndex(int i) {
        if (i < 60) {
            return 1;
        }
        if (i < 80) {
            return 2;
        }
        if (i < 110) {
            return 3;
        }
        if (i < 160) {
            return 4;
        }
        return i < 300 ? 5 : -1;
    }

    public static boolean isNeedChangeColorId(int i) {
        if (i < 11000) {
            return true;
        }
        if (i >= 30000 && i < 32000) {
            return true;
        }
        if (i < 12000 || i >= 13000) {
            return i >= 14000 && i < 15000;
        }
        return true;
    }

    public static void clearPageData() {
        packImgData = null;
    }

    public static void loadAllIDList() {
        packImgIDList = loadPackageName(Utilities.PATH_MAP, 1);
        packFrIDList = loadPackageName(Utilities.PATH_ANI, 3);
        packFrData = loadPackageData(Utilities.PATH_ANI, 3);
    }

    public static byte[][] loadPackageData(String str, int i) throws Throwable {
        DataInputStream dataInputStream;
        DataInputStream dataInputStream2 = null;
        try {
            dataInputStream = new DataInputStream(Utilities.getResourceAsStream(str + i + Utilities.NAME_SUFFIX_PAGE_DATA));
            try {
                byte[][] bArrFormBytesPackData = formBytesPackData(dataInputStream);
                Tool.safeCloseInputStream(dataInputStream);
                return bArrFormBytesPackData;
            } catch (Exception unused) {
                Tool.safeCloseInputStream(dataInputStream);
                return null;
            } catch (Throwable th) {
                th = th;
                dataInputStream2 = dataInputStream;
                Tool.safeCloseInputStream(dataInputStream2);
                throw th;
            }
        } catch (Exception unused2) {
            dataInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static short[] loadPackageName(String str, int i) throws Throwable {
        DataInputStream dataInputStream;
        DataInputStream dataInputStream2 = null;
        try {
            dataInputStream = new DataInputStream(Utilities.getResourceAsStream(str + i + Utilities.NAME_SUFFIX_PAGE_NAME));
            try {
                short[] sArrFormBytesPackName = formBytesPackName(dataInputStream);
                Tool.safeCloseInputStream(dataInputStream);
                return sArrFormBytesPackName;
            } catch (Exception unused) {
                Tool.safeCloseInputStream(dataInputStream);
                return null;
            } catch (Throwable th) {
                th = th;
                dataInputStream2 = dataInputStream;
                Tool.safeCloseInputStream(dataInputStream2);
                throw th;
            }
        } catch (Exception unused2) {
            dataInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static final byte[][] formBytesPackData(DataInputStream dataInputStream) throws IOException {
        int i = dataInputStream.readShort();
        byte[][] bArr = new byte[i][];
        for (int i2 = 0; i2 < i; i2++) {
            byte[] bArr2 = new byte[dataInputStream.readShort()];
            bArr[i2] = bArr2;
            dataInputStream.readFully(bArr2);
        }
        return bArr;
    }

    private static final short[] formBytesPackName(DataInputStream dataInputStream) throws IOException {
        int i = dataInputStream.readShort();
        short[] sArr = new short[i];
        for (int i2 = 0; i2 < i; i2++) {
            sArr[i2] = dataInputStream.readShort();
        }
        return sArr;
    }

    private static final short[] fromBytesOffsetName(DataInputStream dataInputStream) throws IOException {
        return formBytesPackName(dataInputStream);
    }

    public static void allClear() {
        mapImage.clear();
    }

    public static void checkMapCache() {
        int iCountByteArrayHashSize = Tool.countByteArrayHashSize(mapImage);
        if (iCountByteArrayHashSize < 50000) {
            return;
        }
        Enumeration enumerationKeys = mapImage.keys();
        while (enumerationKeys.hasMoreElements()) {
            Integer num = (Integer) enumerationKeys.nextElement();
            byte[] bArr = (byte[]) mapImage.get(num);
            if (bArr != null) {
                iCountByteArrayHashSize -= bArr.length;
                mapImage.remove(num);
                if (iCountByteArrayHashSize <= 50000) {
                    return;
                }
            }
        }
    }

    public static short[] getRequireMapImageAndPlList() {
        GameMap gameMap = GameWorld.gameMap;
        if (gameMap == null) {
            return null;
        }
        return gameMap.getReqImageAndPlList();
    }

    public static boolean isMapImageInPack(short s) {
        return Tool.binarySearch(packImgIDList, s) >= 0;
    }

    public static byte[] getPackImageData(byte[][] bArr, short[] sArr, int i) {
        int iBinarySearch;
        if (bArr == null || bArr.length <= 0 || (iBinarySearch = Tool.binarySearch(sArr, i)) < 0) {
            return null;
        }
        return bArr[iBinarySearch];
    }

    public static byte[] getUIDataInPack(int i) {
        int uIPakIDByIndex = getUIPakIDByIndex(i);
        if (uIPakIDByIndex < 0) {
            return null;
        }
        return getAniData(i, uIPakIDByIndex, Utilities.PATH_UI);
    }

    public static byte[] getAniPlDataInPack(int i) {
        int aniPlPakIDByIndex = getAniPlPakIDByIndex(i);
        if (aniPlPakIDByIndex < 0) {
            return null;
        }
        return getAniData(i, aniPlPakIDByIndex, Utilities.PATH_ANI);
    }

    public static byte[] getAniPngDataInPack(int i) {
        int aniPngPakIDByIndex = getAniPngPakIDByIndex(i);
        if (aniPngPakIDByIndex != 19) {
            if (aniPngPakIDByIndex < 0) {
                return null;
            }
            return getAniData(i, aniPngPakIDByIndex, Utilities.PATH_ANI);
        }
        return Utilities.getFileByte(Utilities.PATH_ANI + i + Utilities.NAME_SUFFIX_PNG);
    }

    public static byte[] getAniSprDataInPack(int i) {
        int aniSprPakIDByIndex = getAniSprPakIDByIndex(i);
        if (aniSprPakIDByIndex < 0) {
            return null;
        }
        return getAniData(i, aniSprPakIDByIndex, Utilities.PATH_ANI);
    }

    public static byte[] getAniData(int i, int i2, String str) {
        short[] sArrFromBytesOffsetName;
        try {
            DataInputStream dataInputStream = new DataInputStream(Utilities.getResourceAsStream(str + i2 + Utilities.NAME_SUFFIX_PAGE_DATA));
            int iBinarySearch = Tool.binarySearch(formBytesPackName(dataInputStream), i);
            if (iBinarySearch < 0 || (sArrFromBytesOffsetName = fromBytesOffsetName(dataInputStream)) == null) {
                return null;
            }
            int i3 = sArrFromBytesOffsetName[iBinarySearch] & 65535;
            byte[] bArr = new byte[(sArrFromBytesOffsetName[iBinarySearch + 1] & 65535) - i3];
            dataInputStream.skip(i3);
            dataInputStream.readFully(bArr);
            dataInputStream.close();
            return bArr;
        } catch (Exception unused) {
            return null;
        }
    }

    private static final int getAniSprPakIDByIndex(int i) {
        if (i < 100) {
            return 50;
        }
        if (i < 200) {
            return 100;
        }
        if (i < 300) {
            return 101;
        }
        if (i < 400) {
            return 102;
        }
        if (i < 500) {
            return 103;
        }
        if (i < 600) {
            return 104;
        }
        if (i < 621) {
            return 105;
        }
        if (i < 700) {
            return 98;
        }
        if (i < 800) {
            return 106;
        }
        if (i < 1100) {
            return 109;
        }
        if (i < 1300) {
            return 107;
        }
        if (i < 1400) {
            return 108;
        }
        if (i >= 2000 && i < 4000) {
            int i2 = ((i - 2000) / 100) + 120;
            if (i2 != 129 || i < 2963 || i >= 3000) {
                return i2;
            }
            return 130;
        }
        if (i < 30000 || i >= 34999) {
            return -1;
        }
        int i3 = ((i - 30000) / 100) + 150;
        if (i3 != 154 || i < 30463 || i >= 30500) {
            return i3;
        }
        return 180;
    }
}
