package com.hz.net;

/* JADX INFO: loaded from: classes2.dex */
public class Message {
    private final short MAX_SIZE;
    private byte[] conData;
    private int inc;
    StringBuffer sb;
    StringBuffer tempSb;
    private short type;

    public void addMsgInfo(String str) {
        if (str == null) {
            return;
        }
        if (this.sb == null) {
            this.sb = new StringBuffer();
        }
        this.sb.append(str);
    }

    public String getMsgInfo() {
        StringBuffer stringBuffer = this.sb;
        if (stringBuffer == null) {
            return "";
        }
        return stringBuffer.toString();
    }

    public void addTempSb(String str) {
        if (str == null) {
            return;
        }
        if (this.tempSb == null) {
            this.tempSb = new StringBuffer();
        }
        this.tempSb.append(str);
    }

    public String getTempSb() {
        StringBuffer stringBuffer = this.tempSb;
        if (stringBuffer == null) {
            return "";
        }
        return stringBuffer.toString();
    }

    public Message(int i, int i2) {
        this.conData = null;
        this.inc = 0;
        this.MAX_SIZE = (short) 1024;
        this.type = (short) i;
        this.conData = new byte[i2];
        this.inc = 0;
    }

    public Message(int i) {
        this.MAX_SIZE = (short) 1024;
        this.type = (short) i;
        this.conData = new byte[1024];
        this.inc = 0;
    }

    public Message(int i, byte[] bArr) {
        this.MAX_SIZE = (short) 1024;
        this.type = (short) i;
        this.conData = bArr;
        this.inc = 0;
    }

    public void reset() {
        this.inc = 0;
    }

    public void clean() {
        this.inc = 0;
        this.type = (short) 0;
        this.conData = null;
    }

    public void putBoolean(boolean z) {
        byte[] bArr = this.conData;
        int i = this.inc;
        this.inc = i + 1;
        bArr[i] = z ? (byte) 1 : (byte) 0;
    }

    public boolean getBoolean() {
        byte[] bArr = this.conData;
        int i = this.inc;
        this.inc = i + 1;
        return bArr[i] == 1;
    }

    public void putByte(byte b) {
        byte[] bArr = this.conData;
        int i = this.inc;
        this.inc = i + 1;
        bArr[i] = b;
    }

    public byte getByte() {
        byte[] bArr = this.conData;
        int i = this.inc;
        this.inc = i + 1;
        return bArr[i];
    }

    public void putBytes(byte[] bArr) {
        if (bArr == null) {
            putLength(0);
            return;
        }
        putLength(bArr.length);
        for (byte b : bArr) {
            putByte(b);
        }
    }

    public byte[] getBytes() {
        int length = getLength();
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = getByte();
        }
        return bArr;
    }

    public void putShort(short s) {
        byte[] bArr = this.conData;
        int i = this.inc;
        int i2 = i + 1;
        this.inc = i2;
        bArr[i] = (byte) ((s >>> 8) & 255);
        this.inc = i + 2;
        bArr[i2] = (byte) (s & 255);
    }

    public short getShort() {
        byte[] bArr = this.conData;
        int i = this.inc;
        int i2 = i + 1;
        this.inc = i2;
        int i3 = (bArr[i] & 255) << 8;
        this.inc = i + 2;
        return (short) (i3 + (bArr[i2] & 255));
    }

    public void putInt(int i) {
        byte[] bArr = this.conData;
        int i2 = this.inc;
        int i3 = i2 + 1;
        this.inc = i3;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i2 + 2;
        this.inc = i4;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i2 + 3;
        this.inc = i5;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        this.inc = i2 + 4;
        bArr[i5] = (byte) (i & 255);
    }

    public int getInt() {
        byte[] bArr = this.conData;
        int i = this.inc;
        int i2 = i + 1;
        this.inc = i2;
        int i3 = (bArr[i] & 255) << 24;
        int i4 = i + 2;
        this.inc = i4;
        int i5 = i3 + ((bArr[i2] & 255) << 16);
        int i6 = i + 3;
        this.inc = i6;
        int i7 = i5 + ((bArr[i4] & 255) << 8);
        this.inc = i + 4;
        return i7 + (bArr[i6] & 255);
    }

    public void putLength(int i) {
        byte[] bArr = this.conData;
        int i2 = this.inc;
        int i3 = i2 + 1;
        this.inc = i3;
        bArr[i2] = (byte) ((i >>> 16) & 255);
        int i4 = i2 + 2;
        this.inc = i4;
        bArr[i3] = (byte) ((i >>> 8) & 255);
        this.inc = i2 + 3;
        bArr[i4] = (byte) (i & 255);
    }

    public int getLength() {
        byte[] bArr = this.conData;
        int i = this.inc;
        int i2 = i + 1;
        this.inc = i2;
        int i3 = (bArr[i] & 255) << 16;
        int i4 = i + 2;
        this.inc = i4;
        int i5 = i3 + ((bArr[i2] & 255) << 8);
        this.inc = i + 3;
        return i5 + (bArr[i4] & 255);
    }

    public void putLong(long j) {
        byte[] bArr = this.conData;
        int i = this.inc;
        int i2 = i + 1;
        this.inc = i2;
        bArr[i] = (byte) ((j >>> 56) & 255);
        int i3 = i + 2;
        this.inc = i3;
        bArr[i2] = (byte) ((j >>> 48) & 255);
        int i4 = i + 3;
        this.inc = i4;
        bArr[i3] = (byte) ((j >>> 40) & 255);
        int i5 = i + 4;
        this.inc = i5;
        bArr[i4] = (byte) ((j >>> 32) & 255);
        int i6 = i + 5;
        this.inc = i6;
        bArr[i5] = (byte) ((j >>> 24) & 255);
        int i7 = i + 6;
        this.inc = i7;
        bArr[i6] = (byte) ((j >>> 16) & 255);
        int i8 = i + 7;
        this.inc = i8;
        bArr[i7] = (byte) ((j >>> 8) & 255);
        this.inc = i + 8;
        bArr[i8] = (byte) (j & 255);
    }

    public long getLong() {
        byte[] bArr = this.conData;
        int i = this.inc;
        int i2 = i + 1;
        this.inc = i2;
        long j = ((long) (bArr[i] & 255)) << 56;
        int i3 = i + 2;
        this.inc = i3;
        long j2 = j + (((long) (bArr[i2] & 255)) << 48);
        int i4 = i + 3;
        this.inc = i4;
        long j3 = j2 + (((long) (bArr[i3] & 255)) << 40);
        int i5 = i + 4;
        this.inc = i5;
        long j4 = j3 + (((long) (bArr[i4] & 255)) << 32);
        int i6 = i + 5;
        this.inc = i6;
        long j5 = j4 + (((long) (bArr[i5] & 255)) << 24);
        int i7 = i + 6;
        this.inc = i7;
        long j6 = j5 + (((long) (bArr[i6] & 255)) << 16);
        int i8 = i + 7;
        this.inc = i8;
        long j7 = j6 + (((long) (bArr[i7] & 255)) << 8);
        this.inc = i + 8;
        return j7 + (((long) bArr[i8]) & 255);
    }

    public void putChar(char c) {
        byte[] bArr = this.conData;
        int i = this.inc;
        int i2 = i + 1;
        this.inc = i2;
        bArr[i] = (byte) ((c >>> '\b') & 255);
        this.inc = i + 2;
        bArr[i2] = (byte) (c & 255);
    }

    public char getChar() {
        byte[] bArr = this.conData;
        int i = this.inc;
        int i2 = i + 1;
        this.inc = i2;
        int i3 = (bArr[i] & 255) << 8;
        this.inc = i + 2;
        return (char) (i3 + (bArr[i2] & 255));
    }

    public void putString(String str) {
        if (str == null) {
            str = "";
        }
        putLength(str.length());
        for (int i = 0; i < str.length(); i++) {
            putChar(str.charAt(i));
        }
    }

    public String getString() {
        int length = getLength();
        StringBuffer stringBuffer = new StringBuffer(length);
        for (int i = 0; i < length; i++) {
            stringBuffer.append(getChar());
        }
        return stringBuffer.toString();
    }

    public short getType() {
        return this.type;
    }

    public void setType(short s) {
        this.type = s;
    }

    public byte[] getConData() {
        int i = this.inc;
        byte[] bArr = this.conData;
        if (i == bArr.length) {
            return bArr;
        }
        if (i <= 0) {
            return null;
        }
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        return bArr2;
    }

    public byte[] getDataBytes() {
        short s;
        int i = this.inc;
        int i2 = i + 4;
        byte[] bArr = new byte[i2];
        if (i2 > 32767 || (s = this.type) > Short.MAX_VALUE) {
            return null;
        }
        bArr[0] = (byte) ((i2 >>> 8) & 255);
        bArr[1] = (byte) (i2 & 255);
        bArr[2] = (byte) ((s >>> 8) & 255);
        bArr[3] = (byte) (s & 255);
        if (i > 0) {
            System.arraycopy(this.conData, 0, bArr, 4, i);
        }
        return bArr;
    }

    public void setConData(byte[] bArr) {
        this.conData = bArr;
        this.inc = 0;
    }

    public void unGzip() {
        byte[] bArr = this.conData;
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            this.conData = GZIP.inflate(bArr);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
