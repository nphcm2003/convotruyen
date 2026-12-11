package org.json.me.util;

import java.util.Hashtable;
import org.json.me.JSONException;
import org.json.me.JSONObject;
import org.json.me.JSONTokener;

/* JADX INFO: loaded from: classes3.dex */
public class XMLTokener extends JSONTokener {
    public static final Hashtable entity;

    private static boolean isLetterOrDigit(char c) {
        switch (c) {
            case '0':
            case '1':
            case '2':
            case '3':
            case '4':
            case '5':
            case '6':
            case '7':
            case '8':
            case '9':
                return true;
            default:
                switch (c) {
                    case 'A':
                    case 'B':
                    case 'C':
                    case 'D':
                    case 'E':
                    case 'F':
                    case 'G':
                    case 'H':
                    case 'I':
                    case 'J':
                    case 'K':
                    case 'L':
                    case 'M':
                    case 'N':
                    case 'O':
                    case 'P':
                    case 'Q':
                    case 'R':
                    case 'S':
                    case 'T':
                    case 'U':
                    case 'V':
                    case 'W':
                    case 'X':
                    case 'Y':
                    case 'Z':
                        return true;
                    default:
                        switch (c) {
                            case 'a':
                            case 'b':
                            case 'c':
                            case 'd':
                            case 'e':
                            case 'f':
                            case 'g':
                            case 'h':
                            case 'i':
                            case 'j':
                            case 'k':
                            case 'l':
                            case 'm':
                            case 'n':
                            case 'o':
                            case 'p':
                            case 'q':
                            case 'r':
                            case 's':
                            case 't':
                            case 'u':
                            case 'v':
                            case 'w':
                            case 'x':
                            case 'y':
                            case 'z':
                                return true;
                            default:
                                return false;
                        }
                }
        }
    }

    private static boolean isWhitespace(char c) {
        return c == '\t' || c == '\n' || c == '\r' || c == ' ';
    }

    static {
        Hashtable hashtable = new Hashtable(8);
        entity = hashtable;
        hashtable.put("amp", XML.AMP);
        hashtable.put("apos", XML.APOS);
        hashtable.put("gt", XML.GT);
        hashtable.put("lt", XML.LT);
        hashtable.put("quot", XML.QUOT);
    }

    public XMLTokener(String str) {
        super(str);
    }

    public String nextCDATA() throws JSONException {
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            char next = next();
            if (next == 0) {
                throw syntaxError("Unclosed CDATA.");
            }
            stringBuffer.append(next);
            int length = stringBuffer.length();
            int i = length - 3;
            if (i >= 0 && stringBuffer.charAt(i) == ']' && stringBuffer.charAt(length - 2) == ']' && stringBuffer.charAt(length - 1) == '>') {
                stringBuffer.setLength(i);
                return stringBuffer.toString();
            }
        }
    }

    public Object nextContent() throws JSONException {
        char next;
        do {
            next = next();
        } while (isWhitespace(next));
        if (next == 0) {
            return null;
        }
        if (next == '<') {
            return XML.LT;
        }
        StringBuffer stringBuffer = new StringBuffer();
        while (next != '<' && next != 0) {
            if (next == '&') {
                stringBuffer.append(nextEntity(next));
            } else {
                stringBuffer.append(next);
            }
            next = next();
        }
        back();
        return stringBuffer.toString().trim();
    }

    public Object nextEntity(char c) throws JSONException {
        char next;
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            next = next();
            if (!isLetterOrDigit(next) && next != '#') {
                break;
            }
            stringBuffer.append(Character.toLowerCase(next));
        }
        if (next != ';') {
            throw syntaxError(new StringBuffer("Missing ';' in XML entity: &").append((Object) stringBuffer).toString());
        }
        String string = stringBuffer.toString();
        Object obj = entity.get(string);
        return obj != null ? obj : new StringBuffer().append(c).append(string).append(";").toString();
    }

    public Object nextMeta() throws JSONException {
        char next;
        char next2;
        do {
            next = next();
        } while (isWhitespace(next));
        if (next == 0) {
            throw syntaxError("Misshaped meta tag.");
        }
        if (next != '\'') {
            if (next == '/') {
                return XML.SLASH;
            }
            if (next == '!') {
                return XML.BANG;
            }
            if (next != '\"') {
                switch (next) {
                    case '<':
                        return XML.LT;
                    case '=':
                        return XML.EQ;
                    case '>':
                        return XML.GT;
                    case '?':
                        return XML.QUEST;
                }
                while (true) {
                    char next3 = next();
                    if (!isWhitespace(next3)) {
                        if (next3 != 0 && next3 != '\'' && next3 != '/' && next3 != '!' && next3 != '\"') {
                            switch (next3) {
                                case '<':
                                case '=':
                                case '>':
                                case '?':
                                    break;
                                default:
                                    break;
                            }
                        }
                    } else {
                        return JSONObject.TRUE;
                    }
                }
                back();
                return JSONObject.TRUE;
            }
        }
        do {
            next2 = next();
            if (next2 == 0) {
                throw syntaxError("Unterminated string.");
            }
        } while (next2 != next);
        return JSONObject.TRUE;
    }

    public Object nextToken() throws JSONException {
        char next;
        do {
            next = next();
        } while (isWhitespace(next));
        if (next == 0) {
            throw syntaxError("Misshaped element.");
        }
        if (next != '\'') {
            if (next == '/') {
                return XML.SLASH;
            }
            if (next == '!') {
                return XML.BANG;
            }
            if (next != '\"') {
                switch (next) {
                    case '<':
                        throw syntaxError("Misplaced '<'.");
                    case '=':
                        return XML.EQ;
                    case '>':
                        return XML.GT;
                    case '?':
                        return XML.QUEST;
                    default:
                        StringBuffer stringBuffer = new StringBuffer();
                        while (true) {
                            stringBuffer.append(next);
                            next = next();
                            if (isWhitespace(next)) {
                                return stringBuffer.toString();
                            }
                            if (next != 0) {
                                if (next != '\'') {
                                    if (next != '/' && next != '[' && next != ']' && next != '!') {
                                        if (next != '\"') {
                                            switch (next) {
                                                case '<':
                                                    break;
                                                case '=':
                                                case '>':
                                                case '?':
                                                    break;
                                                default:
                                                    break;
                                            }
                                        }
                                    }
                                }
                                throw syntaxError("Bad character in a name.");
                            }
                            back();
                            return stringBuffer.toString();
                        }
                }
            }
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        while (true) {
            char next2 = next();
            if (next2 == 0) {
                throw syntaxError("Unterminated string.");
            }
            if (next2 == next) {
                return stringBuffer2.toString();
            }
            if (next2 == '&') {
                stringBuffer2.append(nextEntity(next2));
            } else {
                stringBuffer2.append(next2);
            }
        }
    }
}
