package com.hz.net;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class OutPut implements Runnable {
    public static int sendSize;
    private DataOutputStream out;
    private SocketServer server;
    private Vector msgs = new Vector();
    private boolean runing = true;

    public OutPut(DataOutputStream dataOutputStream, SocketServer socketServer) {
        this.out = null;
        this.out = dataOutputStream;
        this.server = socketServer;
        new Thread(this).start();
    }

    public boolean isRuning() {
        return this.runing;
    }

    public void stop() {
        this.runing = false;
        synchronized (this) {
            notifyAll();
        }
    }

    public void addMsg(byte[] bArr) {
        this.msgs.addElement(bArr);
        synchronized (this) {
            notifyAll();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (this.runing) {
            if (this.msgs.size() > 0) {
                byte[] bArr = (byte[]) this.msgs.elementAt(0);
                this.msgs.removeElementAt(0);
                try {
                    this.out.write(bArr);
                    this.out.flush();
                    sendSize += bArr.length;
                } catch (Exception unused) {
                    this.server.stopNetwork();
                }
            } else {
                synchronized (this) {
                    if (this.runing) {
                        try {
                            wait();
                        } catch (InterruptedException unused2) {
                        }
                    }
                }
                break;
            }
        }
        try {
            this.out.close();
        } catch (IOException unused3) {
        }
    }
}
