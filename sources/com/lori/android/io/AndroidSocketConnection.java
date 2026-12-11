package com.lori.android.io;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import javax.microedition.io.SocketConnection;

/* JADX INFO: loaded from: classes2.dex */
public class AndroidSocketConnection implements SocketConnection {
    protected Socket socket;

    public AndroidSocketConnection() {
    }

    public AndroidSocketConnection(String str, int i) throws IOException {
        this.socket = new Socket(InetAddress.getByName(str), i);
    }

    public AndroidSocketConnection(Socket socket) {
        this.socket = socket;
    }

    @Override // javax.microedition.io.Connection
    public void close() throws IOException {
        this.socket.close();
    }

    @Override // javax.microedition.io.SocketConnection
    public String getAddress() throws IOException {
        Socket socket = this.socket;
        if (socket == null || socket.isClosed()) {
            throw new IOException();
        }
        return this.socket.getInetAddress().toString();
    }

    @Override // javax.microedition.io.SocketConnection
    public String getLocalAddress() throws IOException {
        Socket socket = this.socket;
        if (socket == null || socket.isClosed()) {
            throw new IOException();
        }
        return this.socket.getLocalAddress().toString();
    }

    public int getLocalPort() throws IOException {
        Socket socket = this.socket;
        if (socket == null || socket.isClosed()) {
            throw new IOException();
        }
        return this.socket.getLocalPort();
    }

    @Override // javax.microedition.io.SocketConnection
    public int getPort() throws IOException {
        Socket socket = this.socket;
        if (socket == null || socket.isClosed()) {
            throw new IOException();
        }
        return this.socket.getPort();
    }

    @Override // javax.microedition.io.SocketConnection
    public int getSocketOption(byte b) throws IOException, IllegalArgumentException {
        Socket socket = this.socket;
        if (socket != null && socket.isClosed()) {
            throw new IOException();
        }
        if (b != 0) {
            if (b == 1) {
                int soLinger = this.socket.getSoLinger();
                if (soLinger == -1) {
                    return 0;
                }
                return soLinger;
            }
            if (b != 2) {
                if (b == 3) {
                    return this.socket.getReceiveBufferSize();
                }
                if (b == 4) {
                    return this.socket.getSendBufferSize();
                }
                throw new IllegalArgumentException();
            }
            if (!this.socket.getKeepAlive()) {
                return 0;
            }
        } else if (!this.socket.getTcpNoDelay()) {
            return 0;
        }
        return 1;
    }

    @Override // javax.microedition.io.InputConnection
    public DataInputStream openDataInputStream() throws IOException {
        return new DataInputStream(openInputStream());
    }

    @Override // javax.microedition.io.OutputConnection
    public DataOutputStream openDataOutputStream() throws IOException {
        return new DataOutputStream(openOutputStream());
    }

    @Override // javax.microedition.io.InputConnection
    public InputStream openInputStream() throws IOException {
        return this.socket.getInputStream();
    }

    @Override // javax.microedition.io.OutputConnection
    public OutputStream openOutputStream() throws IOException {
        return this.socket.getOutputStream();
    }

    @Override // javax.microedition.io.SocketConnection
    public void setSocketOption(byte b, int i) throws IOException, IllegalArgumentException {
        if (this.socket.isClosed()) {
            throw new IOException();
        }
        if (b == 0) {
            this.socket.setTcpNoDelay(i != 0);
            return;
        }
        if (b == 1) {
            if (i < 0) {
                throw new IllegalArgumentException();
            }
            this.socket.setSoLinger(i != 0, i);
        } else {
            if (b == 2) {
                this.socket.setKeepAlive(i != 0);
                return;
            }
            if (b == 3) {
                if (i <= 0) {
                    throw new IllegalArgumentException();
                }
                this.socket.setReceiveBufferSize(i);
            } else {
                if (b != 4) {
                    throw new IllegalArgumentException();
                }
                if (i <= 0) {
                    throw new IllegalArgumentException();
                }
                this.socket.setSendBufferSize(i);
            }
        }
    }
}
