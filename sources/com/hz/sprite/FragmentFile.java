package com.hz.sprite;

import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.core.AniResourceSave;
import com.hz.image.GameImage;
import com.hz.main.ResourceHandler;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentFile {
    private short fragmentNameID;
    protected GameImage gameImage;
    protected short[] heightCoords;
    protected byte[] ids;
    protected short[] widthCoords;
    protected short[] xCoords;
    protected short[] yCoords;

    private final boolean isRotate(int i) {
        return i == 5 || i == 6;
    }

    protected FragmentFile(short s) {
        this.fragmentNameID = s;
        this.gameImage = new GameImage(s, -1);
    }

    public int getNameID() {
        return this.fragmentNameID;
    }

    public int getPalID() {
        GameImage gameImage = this.gameImage;
        if (gameImage == null) {
            return -1;
        }
        return gameImage.getPalID();
    }

    public void clearImage() {
        this.gameImage = null;
    }

    protected boolean isNullImage() {
        GameImage gameImage = this.gameImage;
        return gameImage == null || gameImage.getImage() == null;
    }

    protected final void loadImage(String str, short s) {
        loadImage(str, s, null);
    }

    protected final void loadImage(String str, short s, byte[] bArr) {
        Image imageLoadColorImage;
        if (bArr != null) {
            imageLoadColorImage = Utilities.loadColorImage(bArr, null);
        } else if (str == Utilities.PATH_COMMON) {
            imageLoadColorImage = Utilities.readPNGFile(str + ((int) s) + Utilities.NAME_SUFFIX_PNG);
        } else {
            int i = (s - 1) & 3;
            if (i > 0 && ResourceHandler.isNeedChangeColorId(s)) {
                byte[] bArrDoGetAniResourceFromBytes = AniResourceSave.doGetAniResourceFromBytes(((int) s) + Utilities.NAME_SUFFIX_PL);
                if (bArrDoGetAniResourceFromBytes == null) {
                    bArrDoGetAniResourceFromBytes = Utilities.getFileByte(Utilities.PATH_ANI_2 + ((int) s) + Utilities.NAME_SUFFIX_PL);
                }
                if (bArrDoGetAniResourceFromBytes == null) {
                    bArrDoGetAniResourceFromBytes = ResourceHandler.getAniPlDataInPack(s);
                }
                StringBuilder sb = new StringBuilder();
                int i2 = s - i;
                sb.append(i2);
                sb.append(Utilities.NAME_SUFFIX_PNG);
                byte[] bArrDoGetAniResourceFromBytes2 = AniResourceSave.doGetAniResourceFromBytes(sb.toString());
                if (bArrDoGetAniResourceFromBytes2 == null) {
                    bArrDoGetAniResourceFromBytes2 = Utilities.getFileByte(Utilities.PATH_ANI_2 + i2 + Utilities.NAME_SUFFIX_PNG);
                }
                if (bArrDoGetAniResourceFromBytes2 == null) {
                    bArrDoGetAniResourceFromBytes2 = ResourceHandler.getAniPngDataInPack(i2);
                }
                imageLoadColorImage = Utilities.loadColorImage(bArrDoGetAniResourceFromBytes2, bArrDoGetAniResourceFromBytes);
            } else {
                byte[] bArrDoGetAniResourceFromBytes3 = AniResourceSave.doGetAniResourceFromBytes(((int) s) + Utilities.NAME_SUFFIX_PNG);
                if (bArrDoGetAniResourceFromBytes3 == null) {
                    bArrDoGetAniResourceFromBytes3 = Utilities.getFileByte(Utilities.PATH_ANI_2 + ((int) s) + Utilities.NAME_SUFFIX_PNG);
                }
                if (bArrDoGetAniResourceFromBytes3 == null) {
                    bArrDoGetAniResourceFromBytes3 = ResourceHandler.getAniPngDataInPack(s);
                }
                imageLoadColorImage = Utilities.loadColorImage(bArrDoGetAniResourceFromBytes3, null);
            }
        }
        if (this.gameImage == null) {
            this.gameImage = new GameImage(this.fragmentNameID, -1);
        }
        this.gameImage.setImage(imageLoadColorImage);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002c A[Catch: all -> 0x0061, Exception -> 0x0063, TryCatch #4 {Exception -> 0x0063, all -> 0x0061, blocks: (B:6:0x000d, B:8:0x0013, B:10:0x0017, B:12:0x002c, B:14:0x0041, B:17:0x004d, B:22:0x0067, B:23:0x007a), top: B:37:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:14:0x0041 A[Catch: all -> 0x0061, Exception -> 0x0063, TryCatch #4 {Exception -> 0x0063, all -> 0x0061, blocks: (B:6:0x000d, B:8:0x0013, B:10:0x0017, B:12:0x002c, B:14:0x0041, B:17:0x004d, B:22:0x0067, B:23:0x007a), top: B:37:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:15:0x004a  */
    /* JADX WARN: Instruction removed from duplicated block: B:12:0x002c, please report this as an issue */
    public static FragmentFile createFragmentFile(String str, short s, boolean z, byte[] bArr, byte[] bArr2) throws Throwable {
        DataInputStream dataInputStream;
        int i;
        byte[] bArrDoGetAniResourceFromBytes;
        DataInputStream dataInputStream2 = null;
        if (bArr == null) {
            int i2 = (s - 1) & 3;
            if (i2 > 0) {
                try {
                    if (ResourceHandler.isNeedChangeColorId(s)) {
                        i = s - i2;
                    }
                    bArrDoGetAniResourceFromBytes = AniResourceSave.doGetAniResourceFromBytes(i + Utilities.NAME_SUFFIX_FRAGMENT);
                    if (bArrDoGetAniResourceFromBytes == null) {
                        bArrDoGetAniResourceFromBytes = Utilities.getFileByte(Utilities.PATH_ANI_2 + i + Utilities.NAME_SUFFIX_FRAGMENT);
                    }
                    if (bArrDoGetAniResourceFromBytes == null) {
                        bArr = ResourceHandler.getPackImageData(ResourceHandler.packFrData, ResourceHandler.packFrIDList, i);
                    } else {
                        bArr = bArrDoGetAniResourceFromBytes;
                    }
                } catch (Exception unused) {
                    dataInputStream = null;
                    Tool.safeCloseInputStream(dataInputStream);
                    return null;
                } catch (Throwable th) {
                    th = th;
                    Tool.safeCloseInputStream(dataInputStream2);
                    throw th;
                }
            }
            i = s;
            bArrDoGetAniResourceFromBytes = AniResourceSave.doGetAniResourceFromBytes(i + Utilities.NAME_SUFFIX_FRAGMENT);
            if (bArrDoGetAniResourceFromBytes == null) {
                bArrDoGetAniResourceFromBytes = Utilities.getFileByte(Utilities.PATH_ANI_2 + i + Utilities.NAME_SUFFIX_FRAGMENT);
            }
            if (bArrDoGetAniResourceFromBytes == null) {
                bArr = ResourceHandler.getPackImageData(ResourceHandler.packFrData, ResourceHandler.packFrIDList, i);
            } else {
                bArr = bArrDoGetAniResourceFromBytes;
            }
        }
        if (bArr == null) {
            bArr = AniResourceSave.doGetAniResourceFromBytes(((int) s) + Utilities.NAME_SUFFIX_FRAGMENT);
        }
        if (bArr == null) {
            bArr = Utilities.getFileByte(Utilities.PATH_ANI_2 + ((int) s) + Utilities.NAME_SUFFIX_FRAGMENT);
        }
        dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
        try {
            FragmentFile fragmentFile = new FragmentFile(s);
            if (z) {
                fragmentFile.loadImage(str, s, bArr2);
            }
            fragmentFile.fromBytes(dataInputStream, false);
            Tool.safeCloseInputStream(dataInputStream);
            return fragmentFile;
        } catch (Exception unused2) {
            Tool.safeCloseInputStream(dataInputStream);
            return null;
        } catch (Throwable th2) {
            th = th2;
            dataInputStream2 = dataInputStream;
            Tool.safeCloseInputStream(dataInputStream2);
            throw th;
        }
    }

    protected final void fromBytes(DataInputStream dataInputStream, boolean z) throws Exception {
        int iByte2short = Tool.byte2short(dataInputStream.readByte());
        if (iByte2short <= 0) {
            return;
        }
        this.ids = new byte[iByte2short];
        this.xCoords = new short[iByte2short];
        this.yCoords = new short[iByte2short];
        this.widthCoords = new short[iByte2short];
        this.heightCoords = new short[iByte2short];
        for (int i = 0; i < iByte2short; i++) {
            this.ids[i] = dataInputStream.readByte();
            if (z) {
                this.xCoords[i] = dataInputStream.readShort();
                this.yCoords[i] = dataInputStream.readShort();
                this.widthCoords[i] = dataInputStream.readShort();
                this.heightCoords[i] = dataInputStream.readShort();
            } else {
                this.xCoords[i] = Tool.byte2short(dataInputStream.readByte());
                this.yCoords[i] = Tool.byte2short(dataInputStream.readByte());
                this.widthCoords[i] = Tool.byte2short(dataInputStream.readByte());
                this.heightCoords[i] = Tool.byte2short(dataInputStream.readByte());
            }
        }
    }

    public static FragmentFile cloneFragmentFile(FragmentFile fragmentFile) {
        if (fragmentFile == null) {
            return null;
        }
        FragmentFile fragmentFile2 = new FragmentFile(fragmentFile.fragmentNameID);
        fragmentFile2.gameImage = fragmentFile.gameImage;
        fragmentFile2.ids = fragmentFile.ids;
        fragmentFile2.xCoords = fragmentFile.xCoords;
        fragmentFile2.yCoords = fragmentFile.yCoords;
        fragmentFile2.widthCoords = fragmentFile.widthCoords;
        fragmentFile2.heightCoords = fragmentFile.heightCoords;
        return fragmentFile2;
    }

    public byte getIndexById(byte b) {
        byte[] bArr = this.ids;
        if (bArr == null) {
            return (byte) -1;
        }
        int length = bArr.length;
        if (length == 1) {
            return (byte) 0;
        }
        for (byte b2 = 0; b2 < length; b2 = (byte) (b2 + 1)) {
            if (this.ids[b2] == b) {
                return b2;
            }
        }
        return (byte) -1;
    }

    public int getWidthByIndex(int i, int i2) {
        short[] sArr = this.widthCoords;
        if (sArr == null || i < 0 || i >= sArr.length) {
            return 0;
        }
        if (isRotate(i2)) {
            return this.heightCoords[i];
        }
        return this.widthCoords[i];
    }

    public int getHeightByIndex(int i, int i2) {
        short[] sArr;
        short s = this.fragmentNameID;
        if (s >= 8000 && s <= 10000) {
            return 0;
        }
        if (s >= 30000 && s <= 32000) {
            return 0;
        }
        if ((s >= 15000 && s < 16000) || (sArr = this.heightCoords) == null || i < 0 || i >= sArr.length) {
            return 0;
        }
        if (isRotate(i2)) {
            return this.widthCoords[i];
        }
        return this.heightCoords[i];
    }

    public void draw(Graphics graphics, int i, int i2, int i3, boolean z, int i4, int i5) {
        short[] sArr;
        int i6;
        int transfromAfterMirror;
        if (this.gameImage != null && (sArr = this.xCoords) != null && i >= 0 && i < sArr.length) {
            short s = sArr[i];
            short s2 = this.yCoords[i];
            short s3 = this.widthCoords[i];
            short s4 = this.heightCoords[i];
            if (z) {
                i6 = i2 - (s3 & 1);
                transfromAfterMirror = Utilities.getTransfromAfterMirror(i4);
            } else {
                i6 = i2;
                transfromAfterMirror = i4;
            }
            Utilities.drawGameRegion(graphics, this.gameImage.getImage(), s, s2, s3, s4, transfromAfterMirror, i6, i3, i5);
        }
    }
}
