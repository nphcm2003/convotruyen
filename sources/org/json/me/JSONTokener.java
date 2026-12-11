package org.json.me;

import com.facebook.internal.ServerProtocol;
import kotlinx.serialization.json.internal.JsonReaderKt;

/* JADX INFO: loaded from: classes3.dex */
public class JSONTokener {
    private int myIndex = 0;
    private String mySource;

    public static int dehexchar(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'A' && c <= 'F') {
            return c - '7';
        }
        if (c < 'a' || c > 'f') {
            return -1;
        }
        return c - 'W';
    }

    public JSONTokener(String str) {
        this.mySource = str;
    }

    public void back() {
        int i = this.myIndex;
        if (i > 0) {
            this.myIndex = i - 1;
        }
    }

    public boolean more() {
        return this.myIndex < this.mySource.length();
    }

    public char next() {
        if (!more()) {
            return (char) 0;
        }
        char cCharAt = this.mySource.charAt(this.myIndex);
        this.myIndex++;
        return cCharAt;
    }

    public char next(char c) throws JSONException {
        char next = next();
        if (next == c) {
            return next;
        }
        throw syntaxError(new StringBuffer("Expected '").append(c).append("' and instead saw '").append(next).append("'.").toString());
    }

    public String next(int i) throws JSONException {
        int i2 = this.myIndex;
        int i3 = i2 + i;
        if (i3 >= this.mySource.length()) {
            throw syntaxError("Substring bounds error");
        }
        this.myIndex += i;
        return this.mySource.substring(i2, i3);
    }

    public char nextClean() throws JSONException {
        char next;
        char next2;
        while (true) {
            char next3 = next();
            if (next3 == '/') {
                char next4 = next();
                if (next4 == '*') {
                    while (true) {
                        char next5 = next();
                        if (next5 == 0) {
                            throw syntaxError("Unclosed comment.");
                        }
                        if (next5 == '*') {
                            if (next() == '/') {
                                break;
                            }
                            back();
                        }
                    }
                } else {
                    if (next4 != '/') {
                        back();
                        return '/';
                    }
                    do {
                        next = next();
                        if (next == '\n' || next == '\r') {
                            break;
                        }
                    } while (next != 0);
                }
            } else if (next3 == '#') {
                do {
                    next2 = next();
                    if (next2 == '\n' || next2 == '\r') {
                        break;
                    }
                } while (next2 != 0);
            } else if (next3 == 0 || next3 > ' ') {
                return next3;
            }
        }
    }

    public String nextString(char c) throws JSONException {
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            char next = next();
            if (next == 0 || next == '\n' || next == '\r') {
                break;
            }
            if (next == '\\') {
                char next2 = next();
                if (next2 == 'b') {
                    stringBuffer.append('\b');
                } else if (next2 == 'f') {
                    stringBuffer.append('\f');
                } else if (next2 == 'n') {
                    stringBuffer.append('\n');
                } else if (next2 == 'r') {
                    stringBuffer.append('\r');
                } else if (next2 == 'x') {
                    stringBuffer.append((char) Integer.parseInt(next(2), 16));
                } else if (next2 == 't') {
                    stringBuffer.append('\t');
                } else if (next2 == 'u') {
                    stringBuffer.append((char) Integer.parseInt(next(4), 16));
                } else {
                    stringBuffer.append(next2);
                }
            } else {
                if (next == c) {
                    return stringBuffer.toString();
                }
                stringBuffer.append(next);
            }
        }
        throw syntaxError("Unterminated string");
    }

    public String nextTo(char c) {
        char next;
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            next = next();
            if (next == c || next == 0 || next == '\n' || next == '\r') {
                break;
            }
            stringBuffer.append(next);
        }
        if (next != 0) {
            back();
        }
        return stringBuffer.toString().trim();
    }

    public String nextTo(String str) {
        char next;
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            next = next();
            if (str.indexOf(next) >= 0 || next == 0 || next == '\n' || next == '\r') {
                break;
            }
            stringBuffer.append(next);
        }
        if (next != 0) {
            back();
        }
        return stringBuffer.toString().trim();
    }

    public Object nextValue() throws JSONException {
        char cNextClean = nextClean();
        if (cNextClean == '\"' || cNextClean == '\'') {
            return nextString(cNextClean);
        }
        if (cNextClean == '[') {
            back();
            return new JSONArray(this);
        }
        if (cNextClean == '{') {
            back();
            return new JSONObject(this);
        }
        StringBuffer stringBuffer = new StringBuffer();
        char next = cNextClean;
        while (next >= ' ' && ",:]}/\\\"[{;=#".indexOf(next) < 0) {
            stringBuffer.append(next);
            next = next();
        }
        back();
        String strTrim = stringBuffer.toString().trim();
        if (strTrim.equals("")) {
            throw syntaxError("Missing value.");
        }
        if (strTrim.toLowerCase().equals(ServerProtocol.DIALOG_RETURN_SCOPES_TRUE)) {
            return JSONObject.TRUE;
        }
        if (strTrim.toLowerCase().equals("false")) {
            return JSONObject.FALSE;
        }
        if (strTrim.toLowerCase().equals(JsonReaderKt.NULL)) {
            return JSONObject.NULL;
        }
        if ((cNextClean < '0' || cNextClean > '9') && cNextClean != '.' && cNextClean != '-' && cNextClean != '+') {
            return strTrim;
        }
        if (cNextClean == '0') {
            try {
                if (strTrim.length() > 2 && (strTrim.charAt(1) == 'x' || strTrim.charAt(1) == 'X')) {
                    return new Integer(Integer.parseInt(strTrim.substring(2), 16));
                }
                return new Integer(Integer.parseInt(strTrim, 8));
            } catch (Exception unused) {
            }
        }
        try {
            try {
                return Integer.valueOf(strTrim);
            } catch (Exception unused2) {
                return strTrim;
            }
        } catch (Exception unused3) {
            return new Long(Long.parseLong(strTrim));
        }
    }

    public char skipTo(char c) {
        char next;
        int i = this.myIndex;
        do {
            next = next();
            if (next == 0) {
                this.myIndex = i;
                return next;
            }
        } while (next != c);
        back();
        return next;
    }

    public void skipPast(String str) {
        int iIndexOf = this.mySource.indexOf(str, this.myIndex);
        this.myIndex = iIndexOf;
        if (iIndexOf < 0) {
            this.myIndex = this.mySource.length();
        } else {
            this.myIndex = iIndexOf + str.length();
        }
    }

    public JSONException syntaxError(String str) {
        return new JSONException(new StringBuffer().append(str).append(toString()).toString());
    }

    public String toString() {
        return new StringBuffer(" at character ").append(this.myIndex).append(" of ").append(this.mySource).toString();
    }
}
