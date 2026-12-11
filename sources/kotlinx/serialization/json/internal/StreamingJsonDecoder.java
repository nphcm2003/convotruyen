package kotlinx.serialization.json.internal;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.encoding.AbstractDecoder;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: StreamingJsonDecoder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\rH\u0002J\b\u0010\u001b\u001a\u00020\u0019H\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u0017H\u0016J\b\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020\rH\u0016J\b\u0010(\u001a\u00020)H\u0016J\u0010\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\u001dH\u0002J\b\u0010,\u001a\u00020-H\u0016J\u0010\u0010.\u001a\u00020\r2\u0006\u0010+\u001a\u00020\u001dH\u0002J\b\u0010/\u001a\u00020\u0019H\u0016J\n\u00100\u001a\u0004\u0018\u000101H\u0016J\u0018\u00102\u001a\u00020\r2\u0006\u0010+\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J!\u00103\u001a\u0002H4\"\u0004\b\u0000\u001042\f\u00105\u001a\b\u0012\u0004\u0012\u0002H406H\u0016¢\u0006\u0002\u00107J\b\u00108\u001a\u000209H\u0016J\b\u0010:\u001a\u00020;H\u0016J\u0010\u0010<\u001a\u00020=2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J9\u0010>\u001a\u0002H4\"\u0004\b\u0000\u00104*\u00020;2\u0006\u0010?\u001a\u00020;2\u0017\u0010@\u001a\u0013\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u0002H40A¢\u0006\u0002\bBH\u0082\b¢\u0006\u0002\u0010CR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006D"}, d2 = {"Lkotlinx/serialization/json/internal/StreamingJsonDecoder;", "Lkotlinx/serialization/json/JsonDecoder;", "Lkotlinx/serialization/encoding/AbstractDecoder;", "json", "Lkotlinx/serialization/json/Json;", "mode", "Lkotlinx/serialization/json/internal/WriteMode;", "reader", "Lkotlinx/serialization/json/internal/JsonReader;", "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/internal/WriteMode;Lkotlinx/serialization/json/internal/JsonReader;)V", "configuration", "Lkotlinx/serialization/json/internal/JsonConf;", "currentIndex", "", "getJson", "()Lkotlinx/serialization/json/Json;", "serializersModule", "Lkotlinx/serialization/modules/SerializersModule;", "getSerializersModule", "()Lkotlinx/serialization/modules/SerializersModule;", "beginStructure", "Lkotlinx/serialization/encoding/CompositeDecoder;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "coerceInputValue", "", FirebaseAnalytics.Param.INDEX, "decodeBoolean", "decodeByte", "", "decodeChar", "", "decodeDouble", "", "decodeElementIndex", "decodeEnum", "enumDescriptor", "decodeFloat", "", "decodeInt", "decodeJsonElement", "Lkotlinx/serialization/json/JsonElement;", "decodeListIndex", "tokenClass", "decodeLong", "", "decodeMapIndex", "decodeNotNullMark", "decodeNull", "", "decodeObjectIndex", "decodeSerializableValue", ExifInterface.GPS_DIRECTION_TRUE, "deserializer", "Lkotlinx/serialization/DeserializationStrategy;", "(Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "decodeShort", "", "decodeString", "", "endStructure", "", "parse", "type", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "kotlinx-serialization-json"}, k = 1, mv = {1, 4, 0})
public final class StreamingJsonDecoder extends AbstractDecoder implements JsonDecoder {
    private final JsonConf configuration;
    private int currentIndex;
    private final Json json;
    private final WriteMode mode;
    public final JsonReader reader;
    private final SerializersModule serializersModule;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[WriteMode.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[WriteMode.LIST.ordinal()] = 1;
            iArr[WriteMode.MAP.ordinal()] = 2;
            iArr[WriteMode.POLY_OBJ.ordinal()] = 3;
            int[] iArr2 = new int[WriteMode.values().length];
            $EnumSwitchMapping$1 = iArr2;
            iArr2[WriteMode.LIST.ordinal()] = 1;
            iArr2[WriteMode.MAP.ordinal()] = 2;
            iArr2[WriteMode.POLY_OBJ.ordinal()] = 3;
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public int decodeCollectionSize(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return JsonDecoder.DefaultImpls.decodeCollectionSize(this, descriptor);
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.CompositeDecoder
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Please migrate to decodeElement method which accepts old value.Feel free to ignore it if your format does not support updates.")
    public /* synthetic */ <T> T decodeNullableSerializableElement(SerialDescriptor descriptor, int i, DeserializationStrategy<T> deserializer) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return (T) JsonDecoder.DefaultImpls.decodeNullableSerializableElement(this, descriptor, i, deserializer);
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    @ExperimentalSerializationApi
    public <T> T decodeNullableSerializableValue(DeserializationStrategy<T> deserializer) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return (T) JsonDecoder.DefaultImpls.decodeNullableSerializableValue(this, deserializer);
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.CompositeDecoder
    @ExperimentalSerializationApi
    public boolean decodeSequentially() {
        return JsonDecoder.DefaultImpls.decodeSequentially(this);
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.CompositeDecoder
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Please migrate to decodeElement method which accepts old value.Feel free to ignore it if your format does not support updates.")
    public /* synthetic */ <T> T decodeSerializableElement(SerialDescriptor descriptor, int i, DeserializationStrategy<T> deserializer) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return (T) JsonDecoder.DefaultImpls.decodeSerializableElement(this, descriptor, i, deserializer);
    }

    @Override // kotlinx.serialization.json.JsonDecoder
    public Json getJson() {
        return this.json;
    }

    public StreamingJsonDecoder(Json json, WriteMode mode, JsonReader reader) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.json = json;
        this.mode = mode;
        this.reader = reader;
        this.serializersModule = getJson().getSerializersModule();
        this.currentIndex = -1;
        this.configuration = getJson().getConfiguration();
    }

    @Override // kotlinx.serialization.encoding.Decoder, kotlinx.serialization.encoding.CompositeDecoder
    public SerializersModule getSerializersModule() {
        return this.serializersModule;
    }

    @Override // kotlinx.serialization.json.JsonDecoder
    public JsonElement decodeJsonElement() {
        return new JsonParser(getJson().getConfiguration(), this.reader).read();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public <T> T decodeSerializableValue(DeserializationStrategy<T> deserializer) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return (T) PolymorphicKt.decodeSerializableValuePolymorphic(this, deserializer);
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public CompositeDecoder beginStructure(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        WriteMode writeModeSwitchMode = WriteModeKt.switchMode(getJson(), descriptor);
        if (writeModeSwitchMode.begin != 0) {
            JsonReader jsonReader = this.reader;
            if (jsonReader.tokenClass == writeModeSwitchMode.beginTc) {
                this.reader.nextToken();
            } else {
                byte b = jsonReader.tokenClass;
                jsonReader.fail("Expected '" + writeModeSwitchMode.begin + ", kind: " + descriptor.getKind() + '\'', jsonReader.tokenPosition);
                throw new KotlinNothingValueException();
            }
        }
        int i = WhenMappings.$EnumSwitchMapping$0[writeModeSwitchMode.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return new StreamingJsonDecoder(getJson(), writeModeSwitchMode, this.reader);
        }
        return this.mode == writeModeSwitchMode ? this : new StreamingJsonDecoder(getJson(), writeModeSwitchMode, this.reader);
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public void endStructure(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (this.mode.end != 0) {
            JsonReader jsonReader = this.reader;
            if (jsonReader.tokenClass == this.mode.endTc) {
                this.reader.nextToken();
                return;
            }
            byte b = jsonReader.tokenClass;
            jsonReader.fail("Expected '" + this.mode.end + '\'', jsonReader.tokenPosition);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public boolean decodeNotNullMark() {
        return this.reader.tokenClass != 10;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public Void decodeNull() {
        JsonReader jsonReader = this.reader;
        if (jsonReader.tokenClass == 10) {
            this.reader.nextToken();
            return null;
        }
        byte b = jsonReader.tokenClass;
        jsonReader.fail("Expected 'null' literal", jsonReader.tokenPosition);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public int decodeElementIndex(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        byte b = this.reader.tokenClass;
        if (b == 4) {
            JsonReader jsonReader = this.reader;
            boolean z = this.currentIndex != -1;
            int i = jsonReader.currentPosition;
            if (!z) {
                jsonReader.fail("Unexpected leading comma", i);
                throw new KotlinNothingValueException();
            }
            this.reader.nextToken();
        }
        int i2 = WhenMappings.$EnumSwitchMapping$1[this.mode.ordinal()];
        if (i2 == 1) {
            return decodeListIndex(b);
        }
        if (i2 == 2) {
            return decodeMapIndex(b);
        }
        if (i2 == 3) {
            int i3 = this.currentIndex + 1;
            this.currentIndex = i3;
            if (i3 != 0) {
                return i3 != 1 ? -1 : 1;
            }
            return 0;
        }
        return decodeObjectIndex(b, descriptor);
    }

    private final int decodeMapIndex(byte tokenClass) {
        if (tokenClass != 4 && this.currentIndex % 2 == 1) {
            JsonReader jsonReader = this.reader;
            if (jsonReader.tokenClass != 7) {
                byte b = jsonReader.tokenClass;
                jsonReader.fail("Expected end of the object or comma", jsonReader.tokenPosition);
                throw new KotlinNothingValueException();
            }
        }
        if (this.currentIndex % 2 == 0) {
            JsonReader jsonReader2 = this.reader;
            if (jsonReader2.tokenClass == 5) {
                this.reader.nextToken();
            } else {
                byte b2 = jsonReader2.tokenClass;
                jsonReader2.fail("Expected ':' after the key", jsonReader2.tokenPosition);
                throw new KotlinNothingValueException();
            }
        }
        if (!this.reader.getCanBeginValue()) {
            JsonReader jsonReader3 = this.reader;
            boolean z = tokenClass != 4;
            int i = jsonReader3.currentPosition;
            if (z) {
                return -1;
            }
            jsonReader3.fail("Unexpected trailing comma", i);
            throw new KotlinNothingValueException();
        }
        int i2 = this.currentIndex + 1;
        this.currentIndex = i2;
        return i2;
    }

    private final boolean coerceInputValue(SerialDescriptor descriptor, int index) {
        String strPeekString;
        SerialDescriptor elementDescriptor = descriptor.getElementDescriptor(index);
        if (this.reader.tokenClass != 10 || elementDescriptor.isNullable()) {
            return Intrinsics.areEqual(elementDescriptor.getKind(), SerialKind.ENUM.INSTANCE) && (strPeekString = this.reader.peekString(this.configuration.isLenient)) != null && elementDescriptor.getElementIndex(strPeekString) == -3;
        }
        return true;
    }

    private final int decodeObjectIndex(byte tokenClass, SerialDescriptor descriptor) {
        if (tokenClass == 4 && !this.reader.getCanBeginValue()) {
            JsonReader.fail$default(this.reader, "Unexpected trailing comma", 0, 2, null);
            throw new KotlinNothingValueException();
        }
        while (this.reader.getCanBeginValue()) {
            this.currentIndex++;
            String strDecodeString = decodeString();
            JsonReader jsonReader = this.reader;
            if (jsonReader.tokenClass == 5) {
                this.reader.nextToken();
                int elementIndex = descriptor.getElementIndex(strDecodeString);
                if (elementIndex != -3) {
                    if (!this.configuration.coerceInputValues || !coerceInputValue(descriptor, elementIndex)) {
                        return elementIndex;
                    }
                } else if (!this.configuration.ignoreUnknownKeys) {
                    JsonReader.fail$default(this.reader, "Encountered an unknown key '" + strDecodeString + "'.\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.", 0, 2, null);
                    throw new KotlinNothingValueException();
                }
                this.reader.skipElement();
                if (this.reader.tokenClass == 4) {
                    this.reader.nextToken();
                    JsonReader jsonReader2 = this.reader;
                    boolean canBeginValue = jsonReader2.getCanBeginValue();
                    int i = this.reader.currentPosition;
                    if (!canBeginValue) {
                        jsonReader2.fail("Unexpected trailing comma", i);
                        throw new KotlinNothingValueException();
                    }
                }
            } else {
                byte b = jsonReader.tokenClass;
                jsonReader.fail("Expected ':'", jsonReader.tokenPosition);
                throw new KotlinNothingValueException();
            }
        }
        return -1;
    }

    private final int decodeListIndex(byte tokenClass) {
        if (tokenClass != 4 && this.currentIndex != -1) {
            JsonReader jsonReader = this.reader;
            if (jsonReader.tokenClass != 9) {
                byte b = jsonReader.tokenClass;
                jsonReader.fail("Expected end of the array or comma", jsonReader.tokenPosition);
                throw new KotlinNothingValueException();
            }
        }
        if (!this.reader.getCanBeginValue()) {
            JsonReader jsonReader2 = this.reader;
            boolean z = tokenClass != 4;
            int i = jsonReader2.currentPosition;
            if (z) {
                return -1;
            }
            jsonReader2.fail("Unexpected trailing comma", i);
            throw new KotlinNothingValueException();
        }
        int i2 = this.currentIndex + 1;
        this.currentIndex = i2;
        return i2;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public boolean decodeBoolean() {
        if (this.configuration.isLenient) {
            return StringOpsKt.toBooleanStrict(this.reader.takeString());
        }
        return StringOpsKt.toBooleanStrict(this.reader.takeBooleanStringUnquoted());
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public byte decodeByte() {
        try {
            return Byte.parseByte(this.reader.takeString());
        } catch (Throwable unused) {
            JsonReader.fail$default(this.reader, "Failed to parse 'byte'", 0, 2, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public short decodeShort() {
        try {
            return Short.parseShort(this.reader.takeString());
        } catch (Throwable unused) {
            JsonReader.fail$default(this.reader, "Failed to parse 'short'", 0, 2, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public int decodeInt() {
        try {
            return Integer.parseInt(this.reader.takeString());
        } catch (Throwable unused) {
            JsonReader.fail$default(this.reader, "Failed to parse 'int'", 0, 2, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public long decodeLong() {
        try {
            return Long.parseLong(this.reader.takeString());
        } catch (Throwable unused) {
            JsonReader.fail$default(this.reader, "Failed to parse 'long'", 0, 2, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public float decodeFloat() {
        try {
            float f = Float.parseFloat(this.reader.takeString());
            if (getJson().getConfiguration().allowSpecialFloatingPointValues || !(Float.isInfinite(f) || Float.isNaN(f))) {
                return f;
            }
            JsonExceptionsKt.throwInvalidFloatingPointDecoded(this.reader, Float.valueOf(f));
            throw new KotlinNothingValueException();
        } catch (Throwable unused) {
            JsonReader.fail$default(this.reader, "Failed to parse 'float'", 0, 2, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public double decodeDouble() {
        try {
            double d = Double.parseDouble(this.reader.takeString());
            if (getJson().getConfiguration().allowSpecialFloatingPointValues || !(Double.isInfinite(d) || Double.isNaN(d))) {
                return d;
            }
            JsonExceptionsKt.throwInvalidFloatingPointDecoded(this.reader, Double.valueOf(d));
            throw new KotlinNothingValueException();
        } catch (Throwable unused) {
            JsonReader.fail$default(this.reader, "Failed to parse 'double'", 0, 2, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public char decodeChar() {
        try {
            return StringsKt.single(this.reader.takeString());
        } catch (Throwable unused) {
            JsonReader.fail$default(this.reader, "Failed to parse 'char'", 0, 2, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public String decodeString() {
        if (this.configuration.isLenient) {
            return this.reader.takeString();
        }
        return this.reader.takeStringQuoted();
    }

    private final <T> T parse(String str, String str2, Function1<? super String, ? extends T> function1) {
        try {
            return function1.invoke(str);
        } catch (Throwable unused) {
            JsonReader.fail$default(this.reader, "Failed to parse '" + str2 + '\'', 0, 2, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public int decodeEnum(SerialDescriptor enumDescriptor) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        return TreeJsonDecoderKt.getElementIndexOrThrow(enumDescriptor, decodeString());
    }
}
