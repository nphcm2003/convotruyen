package com.hz.net;

import com.hz.common.Utilities;
import com.hz.main.GameText;
import com.hz.main.MsgHandler;
import com.hz.main.ServerInfo;

/* JADX INFO: loaded from: classes2.dex */
public class HttpThread implements Runnable {
    private static final byte TYPE_NONE = -1;
    private static final byte TYPE_OPEN_CONNECT = 0;
    private static final byte TYPE_SEND_REQUEST = 1;
    private static HttpThread sendHttpThread;
    HttpRequest request;
    ServerInfo serverInfo;
    byte type = -1;
    private boolean isRunning = true;
    private boolean sleeping = false;

    public synchronized void notifyMe() {
        if (this.sleeping) {
            notify();
        }
    }

    public static void closeHttpThread() {
        HttpThread httpThread = sendHttpThread;
        if (httpThread != null) {
            httpThread.isRunning = false;
            httpThread.notifyMe();
        }
    }

    public static void addOpenConnect(ServerInfo serverInfo) {
        HttpThread httpThread = new HttpThread();
        httpThread.serverInfo = serverInfo;
        httpThread.type = (byte) 0;
        new Thread(httpThread).start();
    }

    public static boolean addHttpSend(HttpRequest httpRequest) {
        HttpThread httpThread = sendHttpThread;
        if (httpThread == null) {
            HttpThread httpThread2 = new HttpThread();
            sendHttpThread = httpThread2;
            httpThread2.request = httpRequest;
            httpThread2.type = (byte) 1;
            new Thread(sendHttpThread).start();
        } else {
            if (httpThread.request != null) {
                return false;
            }
            httpThread.request = httpRequest;
            httpThread.notifyMe();
        }
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        byte b = this.type;
        if (b == 0) {
            try {
                doOpenConnect();
            } catch (Exception unused) {
            }
        } else {
            if (b != 1) {
                return;
            }
            logicSendRequest();
        }
    }

    private final void logicSendRequest() {
        HttpRequest httpRequest;
        while (this.isRunning) {
            synchronized (this) {
                while (true) {
                    httpRequest = this.request;
                    if (httpRequest == null) {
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
                break;
            }
            if (httpRequest != null) {
                doHttpRequest(false);
            }
        }
    }

    private final boolean doOpenConnect() {
        if (this.serverInfo == null || MsgHandler.socketConn != null) {
            return true;
        }
        if (doHttpOpen(this.serverInfo.httpUrl)) {
            this.serverInfo.connResult = (byte) 1;
        } else {
            this.serverInfo.connResult = (byte) 2;
        }
        this.serverInfo = null;
        return true;
    }

    private final boolean doHttpOpen(String str) {
        MsgHandler.loadingText = GameText.STR_HTTP_TRY_OPEN_WAIT;
        MsgHandler.waitingStartTime = System.currentTimeMillis();
        HttpRequest httpSendURL = MsgHandler.getHttpSendURL(str, MsgHandler.createCheckHttpMsg());
        HttpConnector.proxy = true;
        httpSendURL.setTabStatus(true, 8);
        this.request = httpSendURL;
        doHttpRequest(true);
        return httpSendURL.responseCode == 200;
    }

    private final boolean doHttpRequest(boolean z) {
        if (this.request == null) {
            return true;
        }
        sendRequest();
        if (this.request.responseCode == 200) {
            HttpConnector.setConnSucess();
        } else if (!HttpConnector.isConnSucess && (!z || MsgHandler.socketConn == null)) {
            HttpConnector.changeProxy();
            MsgHandler.loadingText = Utilities.manageString(GameText.STR_CUTOFF_PROXY_WAIT, HttpConnector.proxy ? GameText.STR_ON : "Đóng");
            MsgHandler.waitingStartTime = System.currentTimeMillis();
            sendRequest();
        }
        this.request.setTabStatus(true, 4);
        this.request = null;
        return true;
    }

    private final void sendRequest() {
        HttpRequest httpRequest = this.request;
        if (httpRequest == null) {
            return;
        }
        if (httpRequest.isTabStatus(2)) {
            HttpRequest httpRequest2 = this.request;
            HttpConnector.postHttpRequest(httpRequest2, httpRequest2.postData);
        } else {
            HttpConnector.sendHttpRequest(this.request, false);
        }
    }
}
