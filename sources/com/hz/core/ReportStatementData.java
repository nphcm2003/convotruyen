package com.hz.core;

/* JADX INFO: loaded from: classes2.dex */
public class ReportStatementData {
    private String content;
    private byte number;
    private boolean sign = false;

    public ReportStatementData(String str, byte b) {
        setContent(str);
        setNumber(b);
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public byte getNumber() {
        return this.number;
    }

    public void setNumber(byte b) {
        this.number = b;
    }

    public boolean isSign() {
        return this.sign;
    }

    public void setSign(boolean z) {
        this.sign = z;
    }
}
