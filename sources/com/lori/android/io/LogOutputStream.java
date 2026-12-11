package com.lori.android.io;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public class LogOutputStream extends OutputStream {
    public static final int LOG_LEVEL = 2;
    private ByteArrayOutputStream bos = new ByteArrayOutputStream();
    private String name;

    public LogOutputStream(String str) {
        this.name = str;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        if (i == 10) {
            Log.v(this.name, new String(this.bos.toByteArray()));
            this.bos = new ByteArrayOutputStream();
            return;
        }
        this.bos.write(i);
    }
}
