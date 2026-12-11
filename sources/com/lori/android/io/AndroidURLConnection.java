package com.lori.android.io;

import android.net.http.Headers;
import com.hz.core.Define;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.microedition.io.Connection;
import javax.microedition.io.HttpConnection;
import javax.microedition.io.InputConnection;
import javax.microedition.io.OutputConnection;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes2.dex */
public class AndroidURLConnection implements HttpConnection, OutputConnection, InputConnection, Connection {
    protected boolean connected;
    protected HttpURLConnection connection;

    public AndroidURLConnection(String str) throws IOException {
        this(new URL(str));
    }

    public AndroidURLConnection(HttpURLConnection httpURLConnection) {
        this.connected = false;
        this.connection = httpURLConnection;
        httpURLConnection.setDoOutput(true);
    }

    public AndroidURLConnection(URL url) throws IOException {
        this.connected = false;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        this.connection = httpURLConnection;
        httpURLConnection.setConnectTimeout(20000);
        this.connection.setReadTimeout(Define.ITEM_ID_IDENTIFY_SCROLL);
        this.connection.setDoOutput(true);
    }

    @Override // javax.microedition.io.HttpConnection
    public void setConnectTimeout(int i) {
        this.connection.setConnectTimeout(i);
    }

    @Override // javax.microedition.io.Connection
    public void close() throws IOException {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection != null) {
            if (httpURLConnection instanceof HttpURLConnection) {
                httpURLConnection.disconnect();
            }
            this.connection = null;
        }
    }

    @Override // javax.microedition.io.HttpConnection
    public long getDate() throws IOException {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null) {
            throw new IOException();
        }
        if (!this.connected) {
            httpURLConnection.connect();
            this.connected = true;
        }
        return this.connection.getDate();
    }

    @Override // javax.microedition.io.ContentConnection
    public String getEncoding() {
        Object headerField;
        try {
            headerField = getHeaderField(Headers.CONTENT_ENCODING);
        } catch (IOException unused) {
            headerField = 0;
        }
        return (String) headerField;
    }

    @Override // javax.microedition.io.HttpConnection
    public long getExpiration() throws IOException {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null) {
            throw new IOException();
        }
        if (!this.connected) {
            httpURLConnection.connect();
            this.connected = true;
        }
        return this.connection.getExpiration();
    }

    @Override // javax.microedition.io.HttpConnection
    public String getFile() {
        Object file;
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null) {
            file = 0;
        } else {
            file = httpURLConnection.getURL().getFile();
        }
        return (String) file;
    }

    @Override // javax.microedition.io.HttpConnection
    public String getHeaderField(int i) throws IOException {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null) {
            throw new IOException();
        }
        if (!this.connected) {
            httpURLConnection.connect();
            this.connected = true;
        }
        return this.connection.getHeaderField(i);
    }

    @Override // javax.microedition.io.HttpConnection
    public String getHeaderField(String str) throws IOException {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null) {
            throw new IOException();
        }
        if (!this.connected) {
            httpURLConnection.connect();
            this.connected = true;
        }
        return this.connection.getHeaderField(str);
    }

    @Override // javax.microedition.io.HttpConnection
    public long getHeaderFieldDate(String str, long j) throws IOException {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null) {
            throw new IOException();
        }
        if (!this.connected) {
            httpURLConnection.connect();
            this.connected = true;
        }
        return this.connection.getHeaderFieldDate(str, j);
    }

    @Override // javax.microedition.io.HttpConnection
    public int getHeaderFieldInt(String str, int i) throws IOException {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null) {
            throw new IOException();
        }
        if (!this.connected) {
            httpURLConnection.connect();
            this.connected = true;
        }
        return this.connection.getHeaderFieldInt(str, i);
    }

    @Override // javax.microedition.io.HttpConnection
    public String getHeaderFieldKey(int i) throws IOException {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null) {
            throw new IOException();
        }
        if (!this.connected) {
            httpURLConnection.connect();
            this.connected = true;
        }
        return this.connection.getHeaderFieldKey(i);
    }

    @Override // javax.microedition.io.HttpConnection
    public String getHost() {
        Object host;
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null) {
            host = 0;
        } else {
            host = httpURLConnection.getURL().getHost();
        }
        return (String) host;
    }

    @Override // javax.microedition.io.HttpConnection
    public long getLastModified() throws IOException {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null) {
            throw new IOException();
        }
        if (!this.connected) {
            httpURLConnection.connect();
            this.connected = true;
        }
        return this.connection.getLastModified();
    }

    @Override // javax.microedition.io.ContentConnection
    public long getLength() {
        try {
            return getHeaderFieldInt(Headers.CONTENT_LEN, -1);
        } catch (IOException unused) {
            return WebSocketProtocol.PAYLOAD_SHORT_MAX;
        }
    }

    @Override // javax.microedition.io.HttpConnection
    public int getPort() {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null) {
            return -1;
        }
        int port = httpURLConnection.getURL().getPort();
        if (port == -1) {
            return 80;
        }
        return port;
    }

    @Override // javax.microedition.io.HttpConnection
    public String getProtocol() {
        return this.connection.getURL().getProtocol();
    }

    @Override // javax.microedition.io.HttpConnection
    public String getQuery() {
        Object query;
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null) {
            query = 0;
        } else {
            query = httpURLConnection.getURL().getQuery();
        }
        return (String) query;
    }

    @Override // javax.microedition.io.HttpConnection
    public String getRef() {
        Object ref;
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null) {
            ref = 0;
        } else {
            ref = httpURLConnection.getURL().getRef();
        }
        return (String) ref;
    }

    @Override // javax.microedition.io.HttpConnection
    public String getRequestMethod() {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null) {
            return null;
        }
        Boolean.valueOf(httpURLConnection instanceof HttpURLConnection);
        HttpURLConnection httpURLConnection2 = this.connection;
        if (httpURLConnection2 instanceof HttpURLConnection) {
            return httpURLConnection2.getRequestMethod();
        }
        return null;
    }

    @Override // javax.microedition.io.HttpConnection
    public String getRequestProperty(String str) {
        Object requestProperty;
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null) {
            requestProperty = 0;
        } else {
            requestProperty = httpURLConnection.getRequestProperty(str);
        }
        return (String) requestProperty;
    }

    @Override // javax.microedition.io.HttpConnection
    public int getResponseCode() throws IOException {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null) {
            throw new IOException();
        }
        if (!this.connected) {
            httpURLConnection.connect();
            this.connected = true;
        }
        HttpURLConnection httpURLConnection2 = this.connection;
        if (httpURLConnection2 instanceof HttpURLConnection) {
            return httpURLConnection2.getResponseCode();
        }
        return -1;
    }

    @Override // javax.microedition.io.HttpConnection
    public String getResponseMessage() throws IOException {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null) {
            throw new IOException();
        }
        if (!this.connected) {
            httpURLConnection.connect();
            this.connected = true;
        }
        HttpURLConnection httpURLConnection2 = this.connection;
        if (httpURLConnection2 instanceof HttpURLConnection) {
            return httpURLConnection2.getResponseMessage();
        }
        return null;
    }

    @Override // javax.microedition.io.ContentConnection
    public String getType() {
        Object headerField;
        try {
            headerField = getHeaderField(Headers.CONTENT_TYPE);
        } catch (IOException unused) {
            headerField = 0;
        }
        return (String) headerField;
    }

    @Override // javax.microedition.io.HttpConnection
    public String getURL() {
        Object string;
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null) {
            string = 0;
        } else {
            string = httpURLConnection.getURL().toString();
        }
        return (String) string;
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
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null) {
            throw new IOException();
        }
        this.connected = true;
        return httpURLConnection.getInputStream();
    }

    @Override // javax.microedition.io.OutputConnection
    public OutputStream openOutputStream() throws IOException {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null) {
            throw new IOException();
        }
        this.connected = true;
        return httpURLConnection.getOutputStream();
    }

    @Override // javax.microedition.io.HttpConnection
    public void setRequestMethod(String str) throws IOException {
        if (this.connection == null) {
            throw new IOException();
        }
        if (str.equals("POST")) {
            this.connection.setDoOutput(true);
        }
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection instanceof HttpURLConnection) {
            httpURLConnection.setRequestMethod(str);
        }
    }

    @Override // javax.microedition.io.HttpConnection
    public void setRequestProperty(String str, String str2) throws IOException {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null || this.connected) {
            throw new IOException();
        }
        httpURLConnection.setRequestProperty(str, str2);
    }
}
