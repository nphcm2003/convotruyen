package kotlinx.serialization.json.internal;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: JsonParser.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\f\u001a\u00020\nH\u0002J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\bH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lkotlinx/serialization/json/internal/JsonParser;", "", "configuration", "Lkotlinx/serialization/json/internal/JsonConf;", "reader", "Lkotlinx/serialization/json/internal/JsonReader;", "(Lkotlinx/serialization/json/internal/JsonConf;Lkotlinx/serialization/json/internal/JsonReader;)V", "isLenient", "", "read", "Lkotlinx/serialization/json/JsonElement;", "readArray", "readObject", "readValue", "isString", "kotlinx-serialization-json"}, k = 1, mv = {1, 4, 0})
public final class JsonParser {
    private final boolean isLenient;
    private final JsonReader reader;

    public JsonParser(JsonConf configuration, JsonReader reader) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.reader = reader;
        this.isLenient = configuration.isLenient;
    }

    private final JsonElement readObject() {
        JsonReader jsonReader;
        JsonReader jsonReader2 = this.reader;
        if (jsonReader2.tokenClass == 6) {
            this.reader.nextToken();
            JsonReader jsonReader3 = this.reader;
            boolean z = jsonReader3.tokenClass != 4;
            int i = this.reader.currentPosition;
            if (!z) {
                jsonReader3.fail("Unexpected leading comma", i);
                throw new KotlinNothingValueException();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            do {
                boolean z2 = false;
                while (true) {
                    if (this.reader.getCanBeginValue()) {
                        String strTakeString = this.isLenient ? this.reader.takeString() : this.reader.takeStringQuoted();
                        JsonReader jsonReader4 = this.reader;
                        if (jsonReader4.tokenClass == 5) {
                            this.reader.nextToken();
                            linkedHashMap.put(strTakeString, read());
                            if (this.reader.tokenClass != 4) {
                                break;
                            }
                            this.reader.nextToken();
                            z2 = true;
                        } else {
                            byte b = jsonReader4.tokenClass;
                            jsonReader4.fail("Expected ':'", jsonReader4.tokenPosition);
                            throw new KotlinNothingValueException();
                        }
                    } else {
                        JsonReader jsonReader5 = this.reader;
                        boolean z3 = !z2 && jsonReader5.tokenClass == 7;
                        int i2 = this.reader.currentPosition;
                        if (!z3) {
                            jsonReader5.fail("Expected end of the object", i2);
                            throw new KotlinNothingValueException();
                        }
                        this.reader.nextToken();
                        return new JsonObject(linkedHashMap);
                    }
                }
                jsonReader = this.reader;
            } while (jsonReader.tokenClass == 7);
            byte b2 = jsonReader.tokenClass;
            jsonReader.fail("Expected end of the object or comma", jsonReader.tokenPosition);
            throw new KotlinNothingValueException();
        }
        byte b3 = jsonReader2.tokenClass;
        jsonReader2.fail("Expected start of the object", jsonReader2.tokenPosition);
        throw new KotlinNothingValueException();
    }

    private final JsonElement readArray() {
        JsonReader jsonReader;
        JsonReader jsonReader2 = this.reader;
        if (jsonReader2.tokenClass == 8) {
            this.reader.nextToken();
            JsonReader jsonReader3 = this.reader;
            boolean z = jsonReader3.tokenClass != 4;
            int i = this.reader.currentPosition;
            if (!z) {
                jsonReader3.fail("Unexpected leading comma", i);
                throw new KotlinNothingValueException();
            }
            ArrayList arrayList = new ArrayList();
            do {
                boolean z2 = false;
                while (true) {
                    if (this.reader.getCanBeginValue()) {
                        arrayList.add(read());
                        if (this.reader.tokenClass != 4) {
                            break;
                        }
                        this.reader.nextToken();
                        z2 = true;
                    } else {
                        JsonReader jsonReader4 = this.reader;
                        int i2 = jsonReader4.currentPosition;
                        if (z2) {
                            jsonReader4.fail("Unexpected trailing comma", i2);
                            throw new KotlinNothingValueException();
                        }
                        this.reader.nextToken();
                        return new JsonArray(arrayList);
                    }
                }
                jsonReader = this.reader;
            } while (jsonReader.tokenClass == 9);
            byte b = jsonReader.tokenClass;
            jsonReader.fail("Expected end of the array or comma", jsonReader.tokenPosition);
            throw new KotlinNothingValueException();
        }
        byte b2 = jsonReader2.tokenClass;
        jsonReader2.fail("Expected start of the array", jsonReader2.tokenPosition);
        throw new KotlinNothingValueException();
    }

    private final JsonElement readValue(boolean isString) {
        String strTakeStringQuoted;
        if (this.isLenient) {
            strTakeStringQuoted = this.reader.takeString();
        } else {
            JsonReader jsonReader = this.reader;
            strTakeStringQuoted = isString ? jsonReader.takeStringQuoted() : jsonReader.takeString();
        }
        return new JsonLiteral(strTakeStringQuoted, isString);
    }

    public final JsonElement read() {
        if (!this.reader.getCanBeginValue()) {
            JsonReader.fail$default(this.reader, "Can't begin reading value from here", 0, 2, null);
            throw new KotlinNothingValueException();
        }
        byte b = this.reader.tokenClass;
        if (b == 0) {
            return readValue(false);
        }
        if (b == 1) {
            return readValue(true);
        }
        if (b == 6) {
            return readObject();
        }
        if (b == 8) {
            return readArray();
        }
        if (b == 10) {
            JsonNull jsonNull = JsonNull.INSTANCE;
            this.reader.nextToken();
            return jsonNull;
        }
        JsonReader.fail$default(this.reader, "Can't begin reading element, unexpected token", 0, 2, null);
        throw new KotlinNothingValueException();
    }
}
