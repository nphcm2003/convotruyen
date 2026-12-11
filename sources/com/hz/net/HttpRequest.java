package com.hz.net;

import com.hz.common.Tool;
import com.hz.main.MsgHandler;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import kotlin.UShort;

/* JADX INFO: loaded from: classes2.dex */
public class HttpRequest {
    public static final byte CONN_CONNECTION_ERROR = 99;
    public static final byte CONN_GETREADY = 103;
    public static final int IS_ABANDOMED = 1;
    public static final int IS_POST = 2;
    public static final int IS_RESPONSE_RECEIVED = 4;
    public static final int IS_SHORT_TIME_OUT = 8;
    public static final int IS_UC_REQUEST = 16;
    private int intValue1;
    public String url;
    public int responseCode = 103;
    public byte[] response = null;
    public byte[] postData = null;

    public void setTabStatus(boolean z, int i) {
        if (z) {
            this.intValue1 |= i;
        } else {
            this.intValue1 &= ~i;
        }
    }

    public boolean isTabStatus(int i) {
        return (i & this.intValue1) != 0;
    }

    public HttpRequest(String str) {
        this.url = str;
    }

    public void setPostData(byte[] bArr) {
        if (bArr == null) {
            setTabStatus(false, 2);
        } else {
            this.postData = bArr;
            setTabStatus(true, 2);
        }
    }

    public Message parsePhoto() {
        if (this.response == null) {
            return null;
        }
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(this.response));
        try {
            short s = dataInputStream.readShort();
            short s2 = dataInputStream.readShort();
            int i = (short) (s - 4);
            if (i < 0) {
                return null;
            }
            byte[] bArr = new byte[i];
            if (i > 0) {
                dataInputStream.readFully(bArr);
            }
            return new Message(s2, bArr);
        } catch (Exception unused) {
            return null;
        } finally {
            Tool.safeCloseInputStream(dataInputStream);
        }
    }

    public Message[] parse() {
        if (this.response == null) {
            return null;
        }
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(this.response));
        try {
            int i = dataInputStream.readInt();
            if (i >= 0) {
                MsgHandler.timeStamp = i;
            }
            int i2 = dataInputStream.readShort();
            Message[] messageArr = new Message[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = dataInputStream.readShort() & UShort.MAX_VALUE;
                short s = dataInputStream.readShort();
                int i5 = i4 - 4;
                if (i5 >= 0) {
                    byte[] bArr = new byte[i5];
                    if (i5 > 0) {
                        dataInputStream.readFully(bArr);
                    }
                    messageArr[i3] = new Message(s, bArr);
                }
            }
            return messageArr;
        } catch (Exception unused) {
            return null;
        } finally {
            Tool.safeCloseInputStream(dataInputStream);
        }
    }
}
