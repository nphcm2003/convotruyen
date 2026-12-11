package com.hz.net;

import com.hz.common.Tool;
import com.hz.main.MsgHandler;
import com.hz.ui.UIHandler;
import java.io.DataInputStream;
import java.io.IOException;
import kotlin.UShort;

/* JADX INFO: loaded from: classes2.dex */
public class Input implements Runnable {
    public static int getSize;
    private DataInputStream in;
    private SocketServer server;
    private short type = 0;
    private int size = 0;
    private boolean runing = true;
    private final short[] zipMsgType = new short[0];
    int reSize = 0;

    public Input(DataInputStream dataInputStream, SocketServer socketServer) {
        this.in = dataInputStream;
        this.server = socketServer;
        new Thread(this).start();
    }

    public boolean isRuning() {
        return this.runing;
    }

    public void stop() {
        this.runing = false;
    }

    @Override // java.lang.Runnable
    public void run() {
        byte[] bArr;
        while (this.runing) {
            try {
                short s = this.in.readShort();
                this.size = s;
                if (s == -1) {
                    break;
                }
                this.size = s & UShort.MAX_VALUE;
                this.type = this.in.readShort();
                int i = 0;
                while (true) {
                    short[] sArr = this.zipMsgType;
                    if (i >= sArr.length) {
                        bArr = null;
                        break;
                    } else {
                        if (this.type == sArr[i]) {
                            this.in.readByte();
                            bArr = new byte[this.size - 5];
                            break;
                        }
                        i++;
                    }
                }
                if (bArr == null) {
                    bArr = new byte[this.size - 4];
                }
                int i2 = this.in.read(bArr);
                this.reSize = i2;
                if (i2 != bArr.length) {
                    while (true) {
                        int i3 = this.reSize;
                        if (i3 < bArr.length) {
                            this.reSize = i3 + 1;
                            bArr[i3] = this.in.readByte();
                        }
                    }
                }
                MsgHandler.addMessage(new Message(this.type, bArr));
                getSize += this.size;
            } catch (Exception e) {
                Tool.debug("~~~~网络故障,收消息时出现错误~~~~");
                e.printStackTrace();
                if (!this.runing) {
                    break;
                }
                this.server.stopNetwork();
                if (!this.server.isSetting((byte) 4)) {
                    UIHandler.toNetWorkError(2);
                    break;
                }
                break;
            }
        }
        try {
            this.in.close();
        } catch (IOException unused) {
        }
        this.runing = false;
    }
}
