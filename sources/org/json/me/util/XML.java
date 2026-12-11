package org.json.me.util;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Enumeration;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.JsonReaderKt;
import org.json.me.JSONArray;
import org.json.me.JSONException;
import org.json.me.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class XML {
    public static final Character AMP = new Character(Typography.amp);
    public static final Character APOS = new Character('\'');
    public static final Character BANG = new Character('!');
    public static final Character EQ = new Character('=');
    public static final Character GT = new Character(Typography.greater);
    public static final Character LT = new Character(Typography.less);
    public static final Character QUEST = new Character('?');
    public static final Character QUOT = new Character('\"');
    public static final Character SLASH = new Character('/');

    public static String escape(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\"') {
                stringBuffer.append("&quot;");
            } else if (cCharAt == '&') {
                stringBuffer.append("&amp;");
            } else if (cCharAt == '<') {
                stringBuffer.append("&lt;");
            } else if (cCharAt == '>') {
                stringBuffer.append("&gt;");
            } else {
                stringBuffer.append(cCharAt);
            }
        }
        return stringBuffer.toString();
    }

    private static boolean parse(XMLTokener xMLTokener, JSONObject jSONObject, String str) throws JSONException {
        String str2;
        Object objNextToken = xMLTokener.nextToken();
        int i = 1;
        if (objNextToken == BANG) {
            char next = xMLTokener.next();
            if (next == '-') {
                if (xMLTokener.next() == '-') {
                    xMLTokener.skipPast("-->");
                    return false;
                }
                xMLTokener.back();
            } else if (next == '[') {
                if (xMLTokener.nextToken().equals("CDATA") && xMLTokener.next() == '[') {
                    String strNextCDATA = xMLTokener.nextCDATA();
                    if (strNextCDATA.length() > 0) {
                        jSONObject.accumulate(FirebaseAnalytics.Param.CONTENT, strNextCDATA);
                    }
                    return false;
                }
                throw xMLTokener.syntaxError("Expected 'CDATA['");
            }
            do {
                Object objNextMeta = xMLTokener.nextMeta();
                if (objNextMeta == null) {
                    throw xMLTokener.syntaxError("Missing '>' after '<!'.");
                }
                if (objNextMeta == LT) {
                    i++;
                } else if (objNextMeta == GT) {
                    i--;
                }
            } while (i > 0);
            return false;
        }
        if (objNextToken == QUEST) {
            xMLTokener.skipPast("?>");
            return false;
        }
        if (objNextToken == SLASH) {
            if (str == null || !xMLTokener.nextToken().equals(str)) {
                throw xMLTokener.syntaxError("Mismatched close tag");
            }
            if (xMLTokener.nextToken() == GT) {
                return true;
            }
            throw xMLTokener.syntaxError("Misshaped close tag");
        }
        if (objNextToken instanceof Character) {
            throw xMLTokener.syntaxError("Misshaped tag");
        }
        String str3 = (String) objNextToken;
        JSONObject jSONObject2 = new JSONObject();
        while (true) {
            Object objNextToken2 = null;
            while (true) {
                if (objNextToken2 == null) {
                    objNextToken2 = xMLTokener.nextToken();
                }
                if (objNextToken2 instanceof String) {
                    str2 = (String) objNextToken2;
                    Object objNextToken3 = xMLTokener.nextToken();
                    if (objNextToken3 == EQ) {
                        break;
                    }
                    jSONObject2.accumulate(str2, "");
                    objNextToken2 = objNextToken3;
                } else {
                    if (objNextToken2 == SLASH) {
                        if (xMLTokener.nextToken() != GT) {
                            throw xMLTokener.syntaxError("Misshaped tag");
                        }
                        jSONObject.accumulate(str3, jSONObject2);
                        return false;
                    }
                    if (objNextToken2 != GT) {
                        throw xMLTokener.syntaxError("Misshaped tag");
                    }
                    while (true) {
                        Object objNextContent = xMLTokener.nextContent();
                        if (objNextContent == null) {
                            if (str == null) {
                                return false;
                            }
                            throw xMLTokener.syntaxError(new StringBuffer("Unclosed tag ").append(str).toString());
                        }
                        if (objNextContent instanceof String) {
                            String str4 = (String) objNextContent;
                            if (str4.length() > 0) {
                                jSONObject2.accumulate(FirebaseAnalytics.Param.CONTENT, str4);
                            }
                        } else if (objNextContent == LT && parse(xMLTokener, jSONObject2, str3)) {
                            if (jSONObject2.length() == 0) {
                                jSONObject.accumulate(str3, "");
                            } else if (jSONObject2.length() == 1 && jSONObject2.opt(FirebaseAnalytics.Param.CONTENT) != null) {
                                jSONObject.accumulate(str3, jSONObject2.opt(FirebaseAnalytics.Param.CONTENT));
                            } else {
                                jSONObject.accumulate(str3, jSONObject2);
                            }
                            return false;
                        }
                    }
                }
            }
            Object objNextToken4 = xMLTokener.nextToken();
            if (!(objNextToken4 instanceof String)) {
                throw xMLTokener.syntaxError("Missing value");
            }
            jSONObject2.accumulate(str2, objNextToken4);
        }
    }

    public static JSONObject toJSONObject(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        XMLTokener xMLTokener = new XMLTokener(str);
        while (xMLTokener.more()) {
            xMLTokener.skipPast("<");
            parse(xMLTokener, jSONObject, null);
        }
        return jSONObject;
    }

    public static String toString(Object obj) throws JSONException {
        return toString(obj, null);
    }

    public static String toString(Object obj, String str) throws JSONException {
        StringBuffer stringBufferAppend;
        StringBuffer stringBuffer = new StringBuffer();
        if (obj instanceof JSONObject) {
            if (str != null) {
                stringBuffer.append(Typography.less);
                stringBuffer.append(str);
                stringBuffer.append(Typography.greater);
            }
            JSONObject jSONObject = (JSONObject) obj;
            Enumeration enumerationKeys = jSONObject.keys();
            while (enumerationKeys.hasMoreElements()) {
                String string = enumerationKeys.nextElement().toString();
                Object obj2 = jSONObject.get(string);
                if (obj2 instanceof String) {
                }
                if (string.equals(FirebaseAnalytics.Param.CONTENT)) {
                    if (obj2 instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj2;
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            if (i > 0) {
                                stringBuffer.append('\n');
                            }
                            stringBuffer.append(escape(jSONArray.get(i).toString()));
                        }
                    } else {
                        stringBuffer.append(escape(obj2.toString()));
                    }
                } else if (obj2 instanceof JSONArray) {
                    JSONArray jSONArray2 = (JSONArray) obj2;
                    int length2 = jSONArray2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        stringBuffer.append(toString(jSONArray2.get(i2), string));
                    }
                } else if (obj2.equals("")) {
                    stringBuffer.append(Typography.less);
                    stringBuffer.append(string);
                    stringBuffer.append("/>");
                } else {
                    stringBuffer.append(toString(obj2, string));
                }
            }
            if (str != null) {
                stringBuffer.append("</");
                stringBuffer.append(str);
                stringBuffer.append(Typography.greater);
            }
            return stringBuffer.toString();
        }
        if (obj instanceof JSONArray) {
            JSONArray jSONArray3 = (JSONArray) obj;
            int length3 = jSONArray3.length();
            for (int i3 = 0; i3 < length3; i3++) {
                stringBuffer.append(toString(jSONArray3.opt(i3), str == null ? "array" : str));
            }
            return stringBuffer.toString();
        }
        String strEscape = obj == null ? JsonReaderKt.NULL : escape(obj.toString());
        if (str == null) {
            stringBufferAppend = new StringBuffer("\"").append(strEscape).append("\"");
        } else {
            stringBufferAppend = strEscape.length() == 0 ? new StringBuffer("<").append(str).append("/>") : new StringBuffer("<").append(str).append(">").append(strEscape).append("</").append(str).append(">");
        }
        return stringBufferAppend.toString();
    }
}
