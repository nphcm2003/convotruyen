package com.hz.net;

import com.hz.common.Tool;
import java.io.IOException;
import javax.microedition.io.Connector;
import javax.microedition.io.SocketConnection;

/* JADX INFO: loaded from: classes2.dex */
public class SocketServer implements Runnable {
    public static final byte IS_CLIENT_DO_CLOSE = 4;
    protected static final byte IS_CONN_END = 1;
    protected static final byte IS_THREAD_CLOSE = 2;
    protected byte setting;
    public Thread thread;
    public String url;
    private OutPut out = null;
    private Input in = null;
    private SocketConnection conServer = null;

    public boolean isSetting(byte b) {
        return (b & this.setting) != 0;
    }

    public void setSetting(boolean z, byte b) {
        this.setting = (byte) Tool.setBit(z, b, this.setting);
    }

    protected SocketServer(String str) {
        this.url = str;
    }

    public boolean isNetOk() {
        Input input;
        OutPut outPut = this.out;
        return outPut != null && outPut.isRuning() && (input = this.in) != null && input.isRuning();
    }

    private void connectTo(String str) throws IOException {
        this.url = str;
        this.conServer = (SocketConnection) Connector.open(str);
        this.out = new OutPut(this.conServer.openDataOutputStream(), this);
        this.in = new Input(this.conServer.openDataInputStream(), this);
    }

    public static SocketServer getSocketServer(String str) {
        SocketServer socketServer = new SocketServer(str);
        Thread thread = new Thread(socketServer);
        socketServer.thread = thread;
        thread.start();
        return socketServer;
    }

    public void safeCloseThread() {
        try {
            setSetting(true, (byte) 2);
            stopNetwork();
        } catch (Exception unused) {
        }
        setSetting(true, (byte) 1);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            connectTo(this.url);
        } catch (Exception unused) {
            stopNetwork();
        }
        setSetting(true, (byte) 1);
        if (isSetting((byte) 2)) {
            try {
                stopNetwork();
            } catch (Exception unused2) {
            }
        }
    }

    public boolean isConnectEnd() {
        return isSetting((byte) 1);
    }

    public boolean sendMessage(Message message) {
        if (this.out == null) {
            return false;
        }
        byte[] dataBytes = message.getDataBytes();
        if (dataBytes == null) {
            return true;
        }
        this.out.addMsg(dataBytes);
        return true;
    }

    public void stopNetwork() {
        OutPut outPut = this.out;
        if (outPut != null) {
            outPut.stop();
            this.out = null;
        }
        Input input = this.in;
        if (input != null) {
            input.stop();
            this.in = null;
        }
        SocketConnection socketConnection = this.conServer;
        if (socketConnection != null) {
            try {
                socketConnection.close();
            } catch (IOException unused) {
            }
            this.conServer = null;
        }
    }
}
