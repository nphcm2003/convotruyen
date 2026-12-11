package org.json.me;

import com.facebook.internal.ServerProtocol;
import java.io.IOException;
import java.io.Writer;
import kotlinx.serialization.json.internal.JsonReaderKt;

/* JADX INFO: loaded from: classes3.dex */
public class JSONWriter {
    private static final int maxdepth = 20;
    private boolean comma = false;
    protected char mode = 'i';
    private char[] stack = new char[20];
    private int top = 0;
    protected Writer writer;

    public JSONWriter(Writer writer) {
        this.writer = writer;
    }

    private JSONWriter append(String str) throws JSONException {
        if (str == null) {
            throw new JSONException("Null pointer");
        }
        char c = this.mode;
        if (c == 'o' || c == 'a') {
            try {
                if (this.comma && c == 'a') {
                    this.writer.write(44);
                }
                this.writer.write(str);
                if (this.mode == 'o') {
                    this.mode = 'k';
                }
                this.comma = true;
                return this;
            } catch (IOException e) {
                throw new JSONException(e);
            }
        }
        throw new JSONException("Value out of sequence.");
    }

    public JSONWriter array() throws JSONException {
        char c = this.mode;
        if (c == 'i' || c == 'o' || c == 'a') {
            push('a');
            append("[");
            this.comma = false;
            return this;
        }
        throw new JSONException("Misplaced array.");
    }

    private JSONWriter end(char c, char c2) throws JSONException {
        if (this.mode != c) {
            throw new JSONException(c == 'o' ? "Misplaced endObject." : "Misplaced endArray.");
        }
        pop(c);
        try {
            this.writer.write(c2);
            this.comma = true;
            return this;
        } catch (IOException e) {
            throw new JSONException(e);
        }
    }

    public JSONWriter endArray() throws JSONException {
        return end('a', JsonReaderKt.END_LIST);
    }

    public JSONWriter endObject() throws JSONException {
        return end('k', JsonReaderKt.END_OBJ);
    }

    public JSONWriter key(String str) throws JSONException {
        if (str == null) {
            throw new JSONException("Null key.");
        }
        if (this.mode == 'k') {
            try {
                if (this.comma) {
                    this.writer.write(44);
                }
                this.writer.write(JSONObject.quote(str));
                this.writer.write(58);
                this.comma = false;
                this.mode = 'o';
                return this;
            } catch (IOException e) {
                throw new JSONException(e);
            }
        }
        throw new JSONException("Misplaced key.");
    }

    public JSONWriter object() throws JSONException {
        if (this.mode == 'i') {
            this.mode = 'o';
        }
        char c = this.mode;
        if (c == 'o' || c == 'a') {
            append("{");
            push('k');
            this.comma = false;
            return this;
        }
        throw new JSONException("Misplaced object.");
    }

    private void pop(char c) throws JSONException {
        int i = this.top;
        if (i > 0) {
            char[] cArr = this.stack;
            if (cArr[i - 1] == c) {
                int i2 = i - 1;
                this.top = i2;
                this.mode = i2 == 0 ? 'd' : cArr[i - 2];
                return;
            }
        }
        throw new JSONException("Nesting error.");
    }

    private void push(char c) throws JSONException {
        int i = this.top;
        if (i >= 20) {
            throw new JSONException("Nesting too deep.");
        }
        this.stack[i] = c;
        this.mode = c;
        this.top = i + 1;
    }

    public JSONWriter value(boolean z) throws JSONException {
        return append(z ? ServerProtocol.DIALOG_RETURN_SCOPES_TRUE : "false");
    }

    public JSONWriter value(long j) throws JSONException {
        return append(Long.toString(j));
    }

    public JSONWriter value(Object obj) throws JSONException {
        return append(JSONObject.valueToString(obj));
    }
}
