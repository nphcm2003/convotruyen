package com.hz.net;

import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.main.GameText;
import com.hz.main.MsgHandler;
import com.hz.main.WorldMessage;
import com.hz.ui.UIHandler;
import com.lori.android.io.AndroidURLConnection;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Random;
import java.util.Vector;
import javax.microedition.io.Connector;
import javax.microedition.io.HttpConnection;
import javax.microedition.midlet.MIDlet;
import org.apache.http.protocol.HTTP;

/* JADX INFO: loaded from: classes2.dex */
public class HttpConnector implements Runnable {
    public static byte[] BUFFER = new byte[256];
    public static final int BUFFER_SIZE = 256;
    public static final int HTTP_RETRY_TIME = 5;
    public static byte errorCounter = 0;
    public static boolean isConnSucess = false;
    private static byte postSendCounter = 0;
    public static boolean proxy = false;
    public static String referer = "";
    public static boolean repeatSendTest = false;
    public static byte sendCounter;
    private boolean sleeping = false;
    public boolean isRunning = true;
    public Vector result = new Vector();
    public Vector requestQueue = new Vector();
    Random random = new Random();

    public static void setConnSucess() {
        isConnSucess = true;
    }

    public static void changeProxy() {
        if (isConnSucess) {
            return;
        }
        proxy = !proxy;
    }

    public HttpConnector() {
        errorCounter = (byte) 0;
        new Thread(this).start();
    }

    public void doSend(HttpRequest httpRequest) {
        if (httpRequest == null || httpRequest.url == null) {
            return;
        }
        this.requestQueue.addElement(httpRequest);
        notifyMe();
    }

    public synchronized void notifyMe() {
        if (this.sleeping) {
            notify();
        }
    }

    public Message[] getResponses() {
        Message[] messageArr;
        synchronized (this.result) {
            messageArr = null;
            if (!this.result.isEmpty()) {
                int i = 0;
                for (int i2 = 0; i2 < this.result.size(); i2++) {
                    Message[] messageArr2 = ((HttpRequest) this.result.elementAt(i2)).parse();
                    if (messageArr2 != null && messageArr2.length > 0) {
                        int length = messageArr2.length + i;
                        Message[] messageArr3 = new Message[length];
                        for (int i3 = 0; i3 < messageArr2.length && i < length; i3++) {
                            messageArr3[i] = messageArr2[i3];
                            i++;
                        }
                        messageArr = messageArr3;
                    }
                }
                this.result.removeAllElements();
            }
        }
        return messageArr;
    }

    public boolean isBusy() {
        return !this.requestQueue.isEmpty();
    }

    public boolean isInResult(HttpRequest httpRequest) {
        if (httpRequest == null) {
            return false;
        }
        return this.result.contains(httpRequest);
    }

    int rand(int i) {
        if (i == 0) {
            return 0;
        }
        return Math.abs(this.random.nextInt() % i);
    }

    @Override // java.lang.Runnable
    public void run() {
        while (this.isRunning) {
            synchronized (this) {
                while (this.requestQueue.size() == 0) {
                    try {
                        this.sleeping = true;
                        wait();
                        this.sleeping = false;
                    } catch (Exception unused) {
                    }
                    if (!this.isRunning) {
                        return;
                    }
                }
            }
            if (this.requestQueue.size() != 0) {
                HttpRequest httpRequest = (HttpRequest) this.requestQueue.elementAt(0);
                sendHttpRequest(httpRequest, false);
                if (httpRequest != null && httpRequest.responseCode != 200) {
                    if (errorCounter >= 5) {
                        this.requestQueue.removeAllElements();
                        errorCounter = (byte) 0;
                        UIHandler.toNetWorkError(1);
                    } else {
                        WorldMessage.addSystemChat(Utilities.manageString(GameText.STR_NETWORK_INSTABILITY, ((int) errorCounter) + ""));
                        Tool.sleep((long) (200 << errorCounter));
                    }
                } else {
                    if (httpRequest != null) {
                        synchronized (this.result) {
                            this.result.addElement(httpRequest);
                        }
                        MsgHandler.msgReceiveTag = MsgHandler.MSG_RECEIVE_HTTP;
                    }
                    try {
                        this.requestQueue.removeElementAt(0);
                        Thread.sleep(200 << errorCounter);
                    } catch (Exception unused2) {
                    }
                }
            }
        }
    }

    boolean equalData(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2 == null;
        }
        if (bArr2 == null || bArr.length != bArr2.length) {
            return false;
        }
        for (int i = 0; i < bArr.length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public static void postHttpRequest(HttpRequest httpRequest, byte[] bArr) {
        if (bArr == null || httpRequest == null) {
            return;
        }
        HttpConnection httpConnection = null;
        try {
            try {
                try {
                    HttpConnection httpConnection2 = (HttpConnection) Connector.open(httpRequest.url, 3, true);
                    try {
                        httpConnection2.setRequestMethod("POST");
                        httpConnection2.setRequestProperty(HTTP.CONN_DIRECTIVE, "close");
                        httpConnection2.setRequestProperty(HTTP.USER_AGENT, "Profile/MIDP-2.0 Configuration/CLDC-1.0");
                        httpConnection2.setRequestProperty(HTTP.CONTENT_TYPE, "application/octet-stream");
                        httpConnection2.setRequestProperty(HTTP.CONTENT_LEN, String.valueOf(bArr.length));
                        OutputStream outputStreamOpenOutputStream = httpConnection2.openOutputStream();
                        outputStreamOpenOutputStream.write(bArr);
                        outputStreamOpenOutputStream.flush();
                        httpRequest.responseCode = httpConnection2.getResponseCode();
                        if (httpRequest.responseCode != 200) {
                            byte b = postSendCounter;
                            if (b <= 1) {
                                postSendCounter = (byte) (b + 1);
                                postHttpRequest(httpRequest, bArr);
                                if (httpConnection2 != null) {
                                    try {
                                        httpConnection2.close();
                                        return;
                                    } catch (Exception unused) {
                                        return;
                                    }
                                }
                                return;
                            }
                            postSendCounter = (byte) 0;
                            httpConnection2.close();
                            if (httpConnection2 != null) {
                                try {
                                    httpConnection2.close();
                                    return;
                                } catch (Exception unused2) {
                                    return;
                                }
                            }
                            return;
                        }
                        postSendCounter = (byte) 0;
                        InputStream inputStreamOpenInputStream = httpConnection2.openInputStream();
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr2 = new byte[1024];
                        loop0: while (true) {
                            int i = 0;
                            do {
                                int i2 = inputStreamOpenInputStream.read(bArr2, i, 1024 - i);
                                if (i2 < 0) {
                                    break loop0;
                                }
                                byteArrayOutputStream.write(bArr2, i, i2);
                                i += i2;
                            } while (i < 1024);
                        }
                        httpRequest.response = byteArrayOutputStream.toByteArray();
                        Tool.safeCloseInputStream(inputStreamOpenInputStream);
                        Tool.safeCloseOutputStream(outputStreamOpenOutputStream);
                        if (httpConnection2 != null) {
                            httpConnection2.close();
                        }
                    } catch (IOException unused3) {
                        httpConnection = httpConnection2;
                        httpRequest.responseCode = 99;
                        postSendCounter = (byte) 0;
                        if (httpConnection == null) {
                        } else {
                            httpConnection.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        httpConnection = httpConnection2;
                        if (httpConnection != null) {
                            try {
                                httpConnection.close();
                            } catch (Exception unused4) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException unused5) {
            }
        } catch (Exception unused6) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0147 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0117 A[EXC_TOP_SPLITTER, PHI: r0
  0x0117: PHI (r0v5 javax.microedition.io.HttpConnection) = (r0v4 javax.microedition.io.HttpConnection), (r0v10 javax.microedition.io.HttpConnection) binds: [B:78:0x013b, B:65:0x0115] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v3, types: [javax.microedition.io.HttpConnection] */
    public static void sendHttpRequest(HttpRequest httpRequest, boolean z) {
        HttpConnection httpConnection;
        String str;
        int iIndexOf;
        ?? r0 = "http://10.0.0.172:80";
        if (httpRequest == null) {
            return;
        }
        String str2 = httpRequest.url;
        try {
            try {
                if (httpRequest.url.startsWith(MIDlet.PROTOCOL_HTTP)) {
                    httpRequest.url = httpRequest.url.substring(7);
                }
                if (proxy) {
                    iIndexOf = httpRequest.url.indexOf(47);
                    str = "http://10.0.0.172:80" + httpRequest.url.substring(iIndexOf);
                } else {
                    str = MIDlet.PROTOCOL_HTTP + httpRequest.url;
                    iIndexOf = 0;
                }
                httpConnection = (HttpConnection) Connector.open(str, 1, true);
                try {
                    if (httpRequest.isTabStatus(8)) {
                        ((AndroidURLConnection) httpConnection).setConnectTimeout(10000);
                    }
                    httpConnection.setRequestMethod("GET");
                    if (proxy) {
                        httpConnection.setRequestProperty("X-Online-Host", httpRequest.url.substring(0, iIndexOf));
                    }
                    int responseCode = httpConnection.getResponseCode();
                    httpRequest.responseCode = responseCode;
                    Thread.yield();
                    if (responseCode != 200 && responseCode != 302) {
                        errorCounter = (byte) (errorCounter + 1);
                        httpRequest.responseCode = responseCode;
                        httpConnection.close();
                        Tool.safeCloseInputStream(null);
                        if (httpConnection != null) {
                            try {
                                httpConnection.close();
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        return;
                    }
                    if (responseCode == 302) {
                        String headerField = httpConnection.getHeaderField("Location");
                        byte b = (byte) (errorCounter + 1);
                        errorCounter = b;
                        if (b > 2) {
                            Tool.safeCloseInputStream(null);
                            if (httpConnection != null) {
                                try {
                                    httpConnection.close();
                                    return;
                                } catch (Exception unused2) {
                                    return;
                                }
                            }
                            return;
                        }
                        httpRequest.url = headerField;
                        sendHttpRequest(httpRequest, true);
                        Tool.safeCloseInputStream(null);
                        if (httpConnection != null) {
                            try {
                                httpConnection.close();
                                return;
                            } catch (Exception unused3) {
                                return;
                            }
                        }
                        return;
                    }
                    String type = httpConnection.getType();
                    if (type != null && !type.startsWith("audio/midi") && !z) {
                        byte b2 = sendCounter;
                        if (b2 >= 1) {
                            sendCounter = (byte) 0;
                            Tool.safeCloseInputStream(null);
                            if (httpConnection != null) {
                                try {
                                    httpConnection.close();
                                    return;
                                } catch (Exception unused4) {
                                    return;
                                }
                            }
                            return;
                        }
                        sendCounter = (byte) (b2 + 1);
                        httpRequest.url = str2;
                        sendHttpRequest(httpRequest, false);
                        Tool.safeCloseInputStream(null);
                        if (httpConnection != null) {
                            try {
                                httpConnection.close();
                                return;
                            } catch (Exception unused5) {
                                return;
                            }
                        }
                        return;
                    }
                    errorCounter = (byte) 0;
                    InputStream inputStreamOpenInputStream = httpConnection.openInputStream();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int i = 0;
                    while (true) {
                        int i2 = inputStreamOpenInputStream.read(BUFFER, i, 256 - i);
                        if (i2 < 0) {
                            break;
                        }
                        byteArrayOutputStream.write(BUFFER, i, i2);
                        i += i2;
                        if (i >= 256) {
                            i = 0;
                        }
                        Thread.yield();
                    }
                    httpRequest.response = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    Tool.safeCloseInputStream(inputStreamOpenInputStream);
                    if (httpConnection != null) {
                        try {
                            httpConnection.close();
                        } catch (Exception unused6) {
                        }
                    }
                    sendCounter = (byte) 0;
                } catch (Exception unused7) {
                    errorCounter = (byte) (errorCounter + 1);
                    httpRequest.responseCode = 99;
                    Tool.safeCloseInputStream(null);
                    if (httpConnection != null) {
                        httpConnection.close();
                    }
                }
            } catch (Exception unused8) {
                httpConnection = null;
            } catch (Throwable th) {
                th = th;
                r0 = 0;
                Tool.safeCloseInputStream(null);
                if (r0 != 0) {
                    try {
                        r0.close();
                    } catch (Exception unused9) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            Tool.safeCloseInputStream(null);
            if (r0 != 0) {
                r0.close();
            }
            throw th;
        }
    }
}
