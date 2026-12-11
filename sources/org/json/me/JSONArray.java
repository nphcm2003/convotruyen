package org.json.me;

import com.facebook.internal.ServerProtocol;
import java.io.IOException;
import java.io.Writer;
import java.util.Vector;
import kotlinx.serialization.json.internal.JsonReaderKt;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes3.dex */
public class JSONArray {
    private Vector myArrayList;

    public JSONArray() {
        this.myArrayList = new Vector();
    }

    public JSONArray(JSONTokener jSONTokener) throws JSONException {
        this();
        if (jSONTokener.nextClean() != '[') {
            throw jSONTokener.syntaxError("A JSONArray text must start with '['");
        }
        if (jSONTokener.nextClean() == ']') {
            return;
        }
        jSONTokener.back();
        while (true) {
            if (jSONTokener.nextClean() == ',') {
                jSONTokener.back();
                this.myArrayList.addElement(null);
            } else {
                jSONTokener.back();
                this.myArrayList.addElement(jSONTokener.nextValue());
            }
            char cNextClean = jSONTokener.nextClean();
            if (cNextClean != ',' && cNextClean != ';') {
                if (cNextClean != ']') {
                    throw jSONTokener.syntaxError("Expected a ',' or ']'");
                }
                return;
            } else if (jSONTokener.nextClean() == ']') {
                return;
            } else {
                jSONTokener.back();
            }
        }
    }

    public JSONArray(String str) throws JSONException {
        this(new JSONTokener(str));
    }

    public JSONArray(Vector vector) {
        if (vector == null) {
            this.myArrayList = new Vector();
            return;
        }
        int size = vector.size();
        this.myArrayList = new Vector(size);
        for (int i = 0; i < size; i++) {
            this.myArrayList.addElement(vector.elementAt(i));
        }
    }

    public Object get(int i) throws JSONException {
        Object objOpt = opt(i);
        if (objOpt != null) {
            return objOpt;
        }
        throw new JSONException(new StringBuffer("JSONArray[").append(i).append("] not found.").toString());
    }

    public boolean getBoolean(int i) throws JSONException {
        Object obj = get(i);
        if (obj.equals(JSONObject.FALSE)) {
            return false;
        }
        boolean z = obj instanceof String;
        if (z && ((String) obj).toLowerCase().equals("false")) {
            return false;
        }
        if (obj.equals(JSONObject.TRUE)) {
            return true;
        }
        if (z && ((String) obj).toLowerCase().equals(ServerProtocol.DIALOG_RETURN_SCOPES_TRUE)) {
            return true;
        }
        throw new JSONException(new StringBuffer("JSONArray[").append(i).append("] is not a Boolean.").toString());
    }

    public JSONArray getJSONArray(int i) throws JSONException {
        Object obj = get(i);
        if (obj instanceof JSONArray) {
            return (JSONArray) obj;
        }
        throw new JSONException(new StringBuffer("JSONArray[").append(i).append("] is not a JSONArray.").toString());
    }

    public JSONObject getJSONObject(int i) throws JSONException {
        Object obj = get(i);
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        throw new JSONException(new StringBuffer("JSONArray[").append(i).append("] is not a JSONObject.").toString());
    }

    public String getString(int i) throws JSONException {
        return get(i).toString();
    }

    public boolean isNull(int i) {
        return JSONObject.NULL.equals(opt(i));
    }

    public String join(String str) throws JSONException {
        int length = length();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < length; i++) {
            if (i > 0) {
                stringBuffer.append(str);
            }
            stringBuffer.append(JSONObject.valueToString(this.myArrayList.elementAt(i)));
        }
        return stringBuffer.toString();
    }

    public int length() {
        return this.myArrayList.size();
    }

    public Object opt(int i) {
        if (i < 0 || i >= length()) {
            return null;
        }
        return this.myArrayList.elementAt(i);
    }

    public boolean optBoolean(int i) {
        return optBoolean(i, false);
    }

    public boolean optBoolean(int i, boolean z) {
        try {
            return getBoolean(i);
        } catch (Exception unused) {
            return z;
        }
    }

    public JSONArray optJSONArray(int i) {
        Object objOpt = opt(i);
        if (objOpt instanceof JSONArray) {
            return (JSONArray) objOpt;
        }
        return null;
    }

    public JSONObject optJSONObject(int i) {
        Object objOpt = opt(i);
        if (objOpt instanceof JSONObject) {
            return (JSONObject) objOpt;
        }
        return null;
    }

    public String optString(int i) {
        return optString(i, "");
    }

    public String optString(int i, String str) {
        Object objOpt = opt(i);
        return objOpt != null ? objOpt.toString() : str;
    }

    public JSONArray put(boolean z) {
        put(z ? JSONObject.TRUE : JSONObject.FALSE);
        return this;
    }

    public JSONArray put(Vector vector) {
        put(new JSONArray(vector));
        return this;
    }

    public JSONArray put(int i) {
        put(new Integer(i));
        return this;
    }

    public JSONArray put(long j) {
        put(new Long(j));
        return this;
    }

    public JSONArray put(Object obj) {
        this.myArrayList.addElement(obj);
        return this;
    }

    public JSONArray put(int i, boolean z) throws JSONException {
        put(i, z ? JSONObject.TRUE : JSONObject.FALSE);
        return this;
    }

    public JSONArray put(int i, Vector vector) throws JSONException {
        put(i, new JSONArray(vector));
        return this;
    }

    public JSONArray put(int i, int i2) throws JSONException {
        put(i, new Integer(i2));
        return this;
    }

    public JSONArray put(int i, long j) throws JSONException {
        put(i, new Long(j));
        return this;
    }

    public JSONArray put(int i, Object obj) throws JSONException {
        JSONObject.testValidity(obj);
        if (i < 0) {
            throw new JSONException(new StringBuffer("JSONArray[").append(i).append("] not found.").toString());
        }
        if (i < length()) {
            this.myArrayList.setElementAt(obj, i);
        } else {
            while (i != length()) {
                put(JSONObject.NULL);
            }
            put(obj);
        }
        return this;
    }

    public JSONObject toJSONObject(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0 || length() == 0) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < jSONArray.length(); i++) {
            jSONObject.put(jSONArray.getString(i), opt(i));
        }
        return jSONObject;
    }

    public String toString() {
        try {
            return new StringBuffer("[").append(join(",")).append(JsonReaderKt.END_LIST).toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public String toString(int i) throws JSONException {
        return toString(i, 0);
    }

    String toString(int i, int i2) throws JSONException {
        int length = length();
        if (length == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuffer stringBuffer = new StringBuffer("[");
        if (length == 1) {
            stringBuffer.append(JSONObject.valueToString(this.myArrayList.elementAt(0), i, i2));
        } else {
            int i3 = i2 + i;
            stringBuffer.append('\n');
            for (int i4 = 0; i4 < length; i4++) {
                if (i4 > 0) {
                    stringBuffer.append(",\n");
                }
                for (int i5 = 0; i5 < i3; i5++) {
                    stringBuffer.append(' ');
                }
                stringBuffer.append(JSONObject.valueToString(this.myArrayList.elementAt(i4), i, i3));
            }
            stringBuffer.append('\n');
            for (int i6 = 0; i6 < i2; i6++) {
                stringBuffer.append(' ');
            }
        }
        stringBuffer.append(JsonReaderKt.END_LIST);
        return stringBuffer.toString();
    }

    public Writer write(Writer writer) throws JSONException {
        try {
            int length = length();
            writer.write(91);
            int i = 0;
            boolean z = false;
            while (i < length) {
                if (z) {
                    writer.write(44);
                }
                Object objElementAt = this.myArrayList.elementAt(i);
                if (objElementAt instanceof JSONObject) {
                    ((JSONObject) objElementAt).write(writer);
                } else if (objElementAt instanceof JSONArray) {
                    ((JSONArray) objElementAt).write(writer);
                } else {
                    writer.write(JSONObject.valueToString(objElementAt));
                }
                i++;
                z = true;
            }
            writer.write(93);
            return writer;
        } catch (IOException e) {
            throw new JSONException(e);
        }
    }
}
