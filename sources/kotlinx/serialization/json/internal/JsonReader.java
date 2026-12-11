package kotlinx.serialization.json.internal;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: JsonReader.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\f\n\u0002\b\b\n\u0002\u0010\u0001\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\fH\u0002J\u0018\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\fH\u0002J \u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\fH\u0002J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\fJ\u0018\u0010\"\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010#\u001a\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\fH\u0002J\u0018\u0010$\u001a\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\fH\u0002J\u0006\u0010%\u001a\u00020\u0014J\u0010\u0010&\u001a\u0004\u0018\u00010\u00032\u0006\u0010'\u001a\u00020\bJ1\u0010(\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\b2\b\b\u0002\u0010!\u001a\u00020\f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030*H\u0080\bø\u0001\u0000¢\u0006\u0002\b+J-\u0010,\u001a\u00020\u00142\u0006\u0010-\u001a\u00020\u00112\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00030/H\u0080\bø\u0001\u0000¢\u0006\u0002\b0J\u0006\u00101\u001a\u00020\u0014J\u0006\u00102\u001a\u00020\u0003J\u0006\u00103\u001a\u00020\u0003J\u0012\u00104\u001a\u00020\u00032\b\b\u0002\u00105\u001a\u00020\bH\u0002J\u0006\u00106\u001a\u00020\u0003J\b\u00107\u001a\u00020\u0003H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\r\u0010\nR\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00068"}, d2 = {"Lkotlinx/serialization/json/internal/JsonReader;", "", "source", "", "(Ljava/lang/String;)V", "buf", "", "canBeginValue", "", "getCanBeginValue", "()Z", "currentPosition", "", "isDone", "length", "offset", "tokenClass", "", "tokenPosition", "append", "", "ch", "", "appendEsc", "startPosition", "appendHex", "startPos", "appendRange", "fromIndex", "toIndex", "fail", "", "message", "position", "fromHexChar", "nextLiteral", "nextString", "nextToken", "peekString", "isLenient", "require", "condition", "Lkotlin/Function0;", "require$kotlinx_serialization_json", "requireTokenClass", "expected", "errorMessage", "Lkotlin/Function1;", "requireTokenClass$kotlinx_serialization_json", "skipElement", "takeBooleanStringUnquoted", "takeString", "takeStringInternal", "advance", "takeStringQuoted", InAppPurchaseConstants.METHOD_TO_STRING, "kotlinx-serialization-json"}, k = 1, mv = {1, 4, 0})
public final class JsonReader {
    private char[] buf;
    public int currentPosition;
    private int length;
    private int offset;
    private final String source;
    public byte tokenClass;
    private int tokenPosition;

    public JsonReader(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
        this.tokenClass = (byte) 12;
        this.offset = -1;
        this.buf = new char[16];
        nextToken();
    }

    public final boolean isDone() {
        return this.tokenClass == 12;
    }

    public final boolean getCanBeginValue() {
        byte b = this.tokenClass;
        return b == 0 || b == 1 || b == 6 || b == 8 || b == 10;
    }

    public final void requireTokenClass$kotlinx_serialization_json(byte expected, Function1<? super Character, String> errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        byte b = this.tokenClass;
        if (b == expected) {
            return;
        }
        fail(errorMessage.invoke(Character.valueOf((char) b)), this.tokenPosition);
        throw new KotlinNothingValueException();
    }

    public final String takeString() {
        byte b = this.tokenClass;
        if (b != 0 && b != 1) {
            fail("Expected string or non-null literal", this.tokenPosition);
            throw new KotlinNothingValueException();
        }
        return takeStringInternal$default(this, false, 1, null);
    }

    public final String peekString(boolean isLenient) {
        byte b = this.tokenClass;
        if (b == 1 || (isLenient && b == 0)) {
            return takeStringInternal(false);
        }
        return null;
    }

    public final String takeStringQuoted() {
        byte b = this.tokenClass;
        if (b == 1) {
            return takeStringInternal$default(this, false, 1, null);
        }
        if (b == 10) {
            fail("Expected string literal but 'null' literal was found.\nUse 'coerceInputValues = true' in 'Json {}` builder to coerce nulls to default values.", this.tokenPosition);
            throw new KotlinNothingValueException();
        }
        fail("Expected string literal with quotes.\nUse 'isLenient = true' in 'Json {}` builder to accept non-compliant JSON.", this.tokenPosition);
        throw new KotlinNothingValueException();
    }

    public final String takeBooleanStringUnquoted() {
        if (this.tokenClass != 0) {
            fail("Expected start of the unquoted boolean literal.\nUse 'isLenient = true' in 'Json {}` builder to accept non-compliant JSON.", this.tokenPosition);
            throw new KotlinNothingValueException();
        }
        return takeStringInternal$default(this, false, 1, null);
    }

    static /* synthetic */ String takeStringInternal$default(JsonReader jsonReader, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return jsonReader.takeStringInternal(z);
    }

    private final String takeStringInternal(boolean advance) {
        String strSubstring;
        int i = this.offset;
        if (i < 0) {
            strSubstring = StringsKt.concatToString(this.buf, 0, this.length);
        } else {
            String str = this.source;
            int i2 = this.length + i;
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            strSubstring = str.substring(i, i2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        if (advance) {
            nextToken();
        }
        return strSubstring;
    }

    private final void append(char ch) {
        int i = this.length;
        char[] cArr = this.buf;
        if (i >= cArr.length) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(cArrCopyOf, "java.util.Arrays.copyOf(this, newSize)");
            this.buf = cArrCopyOf;
        }
        char[] cArr2 = this.buf;
        int i2 = this.length;
        this.length = i2 + 1;
        cArr2[i2] = ch;
    }

    private final void appendRange(String source, int fromIndex, int toIndex) {
        int i = toIndex - fromIndex;
        int i2 = this.length;
        int i3 = i2 + i;
        char[] cArr = this.buf;
        if (i3 > cArr.length) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, RangesKt.coerceAtLeast(i3, cArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(cArrCopyOf, "java.util.Arrays.copyOf(this, newSize)");
            this.buf = cArrCopyOf;
        }
        for (int i4 = 0; i4 < i; i4++) {
            this.buf[i2 + i4] = source.charAt(fromIndex + i4);
        }
        this.length += i;
    }

    public final void nextToken() {
        String str = this.source;
        int i = this.currentPosition;
        while (i < str.length()) {
            byte bCharToTokenClass = JsonReaderKt.charToTokenClass(str.charAt(i));
            if (bCharToTokenClass == 0) {
                nextLiteral(str, i);
                return;
            }
            if (bCharToTokenClass == 1) {
                nextString(str, i);
                return;
            } else {
                if (bCharToTokenClass != 3) {
                    this.tokenPosition = i;
                    this.tokenClass = bCharToTokenClass;
                    this.currentPosition = i + 1;
                    return;
                }
                i++;
            }
        }
        this.tokenPosition = i;
        this.tokenClass = (byte) 12;
    }

    private final void nextLiteral(String source, int startPos) {
        this.tokenPosition = startPos;
        this.offset = startPos;
        while (startPos < source.length() && JsonReaderKt.charToTokenClass(source.charAt(startPos)) == 0) {
            startPos++;
        }
        this.currentPosition = startPos;
        int i = this.offset;
        int i2 = startPos - i;
        this.length = i2;
        this.tokenClass = JsonReaderKt.rangeEquals(source, i, i2, JsonReaderKt.NULL) ? (byte) 10 : (byte) 0;
    }

    private final void nextString(String source, int startPosition) {
        this.tokenPosition = startPosition;
        this.length = 0;
        int i = startPosition + 1;
        if (i >= source.length()) {
            fail("EOF", i);
            throw new KotlinNothingValueException();
        }
        int i2 = i;
        int iAppendEsc = i2;
        while (source.charAt(i2) != '\"') {
            if (source.charAt(i2) == '\\') {
                appendRange(source, iAppendEsc, i2);
                iAppendEsc = appendEsc(source, i2 + 1);
                i2 = iAppendEsc;
            } else {
                i2++;
                if (i2 >= source.length()) {
                    fail("EOF", i2);
                    throw new KotlinNothingValueException();
                }
            }
        }
        if (iAppendEsc == i) {
            this.offset = iAppendEsc;
            this.length = i2 - iAppendEsc;
        } else {
            appendRange(source, iAppendEsc, i2);
            this.offset = -1;
        }
        this.currentPosition = i2 + 1;
        this.tokenClass = (byte) 1;
    }

    private final int appendEsc(String source, int startPosition) {
        if (!(startPosition < source.length())) {
            fail("Unexpected EOF after escape character", startPosition);
            throw new KotlinNothingValueException();
        }
        int i = startPosition + 1;
        char cCharAt = source.charAt(startPosition);
        if (cCharAt == 'u') {
            return appendHex(source, i);
        }
        char cEscapeToChar = JsonReaderKt.escapeToChar(cCharAt);
        if (!(cEscapeToChar != 0)) {
            fail("Invalid escaped char '" + cCharAt + '\'', i);
            throw new KotlinNothingValueException();
        }
        append(cEscapeToChar);
        return i;
    }

    private final int appendHex(String source, int startPos) {
        int i = startPos + 3;
        int iFromHexChar = (fromHexChar(source, startPos) << 12) + (fromHexChar(source, startPos + 1) << 8) + (fromHexChar(source, startPos + 2) << 4);
        int i2 = startPos + 4;
        append((char) (iFromHexChar + fromHexChar(source, i)));
        return i2;
    }

    public final void skipElement() {
        byte b = this.tokenClass;
        if (b != 6 && b != 8) {
            nextToken();
            return;
        }
        ArrayList arrayList = new ArrayList();
        do {
            byte b2 = this.tokenClass;
            switch (b2) {
                case 6:
                case 8:
                    arrayList.add(Byte.valueOf(b2));
                    break;
                case 7:
                    if (((Number) CollectionsKt.last((List) arrayList)).byteValue() != 6) {
                        throw JsonExceptionsKt.JsonDecodingException(this.currentPosition, "found } instead of ]", this.source);
                    }
                    arrayList.remove(arrayList.size() - 1);
                    break;
                    break;
                case 9:
                    if (((Number) CollectionsKt.last((List) arrayList)).byteValue() != 8) {
                        throw JsonExceptionsKt.JsonDecodingException(this.currentPosition, "found ] instead of }", this.source);
                    }
                    arrayList.remove(arrayList.size() - 1);
                    break;
                    break;
            }
            nextToken();
        } while (!arrayList.isEmpty());
    }

    public String toString() {
        return "JsonReader(source='" + this.source + "', currentPosition=" + this.currentPosition + ", tokenClass=" + ((int) this.tokenClass) + ", tokenPosition=" + this.tokenPosition + ", offset=" + this.offset + ')';
    }

    public static /* synthetic */ Void fail$default(JsonReader jsonReader, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = jsonReader.currentPosition;
        }
        return jsonReader.fail(str, i);
    }

    public final Void fail(String message, int position) {
        Intrinsics.checkNotNullParameter(message, "message");
        throw JsonExceptionsKt.JsonDecodingException(position, message, this.source);
    }

    public static /* synthetic */ void require$kotlinx_serialization_json$default(JsonReader jsonReader, boolean z, int i, Function0 message, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = jsonReader.currentPosition;
        }
        Intrinsics.checkNotNullParameter(message, "message");
        if (z) {
            return;
        }
        jsonReader.fail((String) message.invoke(), i);
        throw new KotlinNothingValueException();
    }

    public final void require$kotlinx_serialization_json(boolean condition, int position, Function0<String> message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (condition) {
            return;
        }
        fail(message.invoke(), position);
        throw new KotlinNothingValueException();
    }

    private final int fromHexChar(String source, int currentPosition) {
        if (!(currentPosition < source.length())) {
            fail("Unexpected EOF during unicode escape", currentPosition);
            throw new KotlinNothingValueException();
        }
        char cCharAt = source.charAt(currentPosition);
        if ('0' <= cCharAt && '9' >= cCharAt) {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && 'f' >= cCharAt) {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && 'F' >= cCharAt) {
            return cCharAt - '7';
        }
        fail$default(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, 2, null);
        throw new KotlinNothingValueException();
    }
}
