package online.cmn.sdk.data.model;

import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementSerializer;

/* JADX INFO: compiled from: InputRegisterModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 O2\u00020\u0001:\u0002NOBw\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011B\u0087\u0001\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0010\u0010\u0015J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u000eHÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003Jy\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010D\u001a\u00020\u000eHÖ\u0001J\t\u0010E\u001a\u00020\u0003HÖ\u0001J%\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020\u00002\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020LH\u0001¢\u0006\u0002\bMR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R\u001c\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\u0019R&\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\"\u0010\u0017\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0019\"\u0004\b(\u0010)R$\u0010\u000b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b*\u0010\u0017\u001a\u0004\b+\u0010\u0019\"\u0004\b,\u0010)R$\u0010\f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b-\u0010\u0017\u001a\u0004\b.\u0010\u0019\"\u0004\b/\u0010)R\u001c\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b0\u0010\u0017\u001a\u0004\b1\u00102R\u001c\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b3\u0010\u0017\u001a\u0004\b4\u0010\u0019¨\u0006P"}, d2 = {"Lonline/cmn/sdk/data/model/InputRegisterModel;", "", "keyInput", "", "valueInput", "hintInput", "warningInput", "typeInput", "dataJsElement", "Lkotlinx/serialization/json/JsonElement;", "data", "minLength", "maxLength", "requireInput", "", "icon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getKeyInput$annotations", "()V", "getKeyInput", "()Ljava/lang/String;", "getValueInput$annotations", "getValueInput", "getHintInput$annotations", "getHintInput", "getWarningInput$annotations", "getWarningInput", "getTypeInput$annotations", "getTypeInput", "getDataJsElement$annotations", "getDataJsElement", "()Lkotlinx/serialization/json/JsonElement;", "setDataJsElement", "(Lkotlinx/serialization/json/JsonElement;)V", "getData", "setData", "(Ljava/lang/String;)V", "getMinLength$annotations", "getMinLength", "setMinLength", "getMaxLength$annotations", "getMaxLength", "setMaxLength", "getRequireInput$annotations", "getRequireInput", "()I", "getIcon$annotations", "getIcon", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$sdk_release", "$serializer", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
public final /* data */ class InputRegisterModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String data;
    private JsonElement dataJsElement;
    private final String hintInput;
    private final String icon;
    private final String keyInput;
    private String maxLength;
    private String minLength;
    private final int requireInput;
    private final String typeInput;
    private final String valueInput;
    private final String warningInput;

    public InputRegisterModel() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (JsonElement) null, (String) null, (String) null, (String) null, 0, (String) null, 2047, (DefaultConstructorMarker) null);
    }

    @SerialName("Data")
    public static /* synthetic */ void getDataJsElement$annotations() {
    }

    @SerialName("HintInput")
    public static /* synthetic */ void getHintInput$annotations() {
    }

    @SerialName("Icon")
    public static /* synthetic */ void getIcon$annotations() {
    }

    @SerialName("KeyInput")
    public static /* synthetic */ void getKeyInput$annotations() {
    }

    @SerialName("MaxLenght")
    public static /* synthetic */ void getMaxLength$annotations() {
    }

    @SerialName("MinLenght")
    public static /* synthetic */ void getMinLength$annotations() {
    }

    @SerialName("RequireInput")
    public static /* synthetic */ void getRequireInput$annotations() {
    }

    @SerialName("TypeInput")
    public static /* synthetic */ void getTypeInput$annotations() {
    }

    @SerialName("ValueInput")
    public static /* synthetic */ void getValueInput$annotations() {
    }

    @SerialName("WarningInput")
    public static /* synthetic */ void getWarningInput$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKeyInput() {
        return this.keyInput;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getRequireInput() {
        return this.requireInput;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValueInput() {
        return this.valueInput;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHintInput() {
        return this.hintInput;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getWarningInput() {
        return this.warningInput;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTypeInput() {
        return this.typeInput;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final JsonElement getDataJsElement() {
        return this.dataJsElement;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMinLength() {
        return this.minLength;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMaxLength() {
        return this.maxLength;
    }

    public final InputRegisterModel copy(String keyInput, String valueInput, String hintInput, String warningInput, String typeInput, JsonElement dataJsElement, String data, String minLength, String maxLength, int requireInput, String icon) {
        Intrinsics.checkNotNullParameter(keyInput, "keyInput");
        Intrinsics.checkNotNullParameter(valueInput, "valueInput");
        Intrinsics.checkNotNullParameter(hintInput, "hintInput");
        Intrinsics.checkNotNullParameter(warningInput, "warningInput");
        Intrinsics.checkNotNullParameter(typeInput, "typeInput");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(minLength, "minLength");
        Intrinsics.checkNotNullParameter(maxLength, "maxLength");
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new InputRegisterModel(keyInput, valueInput, hintInput, warningInput, typeInput, dataJsElement, data, minLength, maxLength, requireInput, icon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InputRegisterModel)) {
            return false;
        }
        InputRegisterModel inputRegisterModel = (InputRegisterModel) other;
        return Intrinsics.areEqual(this.keyInput, inputRegisterModel.keyInput) && Intrinsics.areEqual(this.valueInput, inputRegisterModel.valueInput) && Intrinsics.areEqual(this.hintInput, inputRegisterModel.hintInput) && Intrinsics.areEqual(this.warningInput, inputRegisterModel.warningInput) && Intrinsics.areEqual(this.typeInput, inputRegisterModel.typeInput) && Intrinsics.areEqual(this.dataJsElement, inputRegisterModel.dataJsElement) && Intrinsics.areEqual(this.data, inputRegisterModel.data) && Intrinsics.areEqual(this.minLength, inputRegisterModel.minLength) && Intrinsics.areEqual(this.maxLength, inputRegisterModel.maxLength) && this.requireInput == inputRegisterModel.requireInput && Intrinsics.areEqual(this.icon, inputRegisterModel.icon);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.keyInput.hashCode() * 31) + this.valueInput.hashCode()) * 31) + this.hintInput.hashCode()) * 31) + this.warningInput.hashCode()) * 31) + this.typeInput.hashCode()) * 31;
        JsonElement jsonElement = this.dataJsElement;
        return ((((((((((iHashCode + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31) + this.data.hashCode()) * 31) + this.minLength.hashCode()) * 31) + this.maxLength.hashCode()) * 31) + this.requireInput) * 31) + this.icon.hashCode();
    }

    public String toString() {
        return "InputRegisterModel(keyInput=" + this.keyInput + ", valueInput=" + this.valueInput + ", hintInput=" + this.hintInput + ", warningInput=" + this.warningInput + ", typeInput=" + this.typeInput + ", dataJsElement=" + this.dataJsElement + ", data=" + this.data + ", minLength=" + this.minLength + ", maxLength=" + this.maxLength + ", requireInput=" + this.requireInput + ", icon=" + this.icon + ")";
    }

    /* JADX INFO: compiled from: InputRegisterModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lonline/cmn/sdk/data/model/InputRegisterModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lonline/cmn/sdk/data/model/InputRegisterModel;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<InputRegisterModel> serializer() {
            return InputRegisterModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InputRegisterModel(int i, String str, String str2, String str3, String str4, String str5, JsonElement jsonElement, String str6, String str7, String str8, int i2, String str9, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.keyInput = "";
        } else {
            this.keyInput = str;
        }
        if ((i & 2) == 0) {
            this.valueInput = "";
        } else {
            this.valueInput = str2;
        }
        if ((i & 4) == 0) {
            this.hintInput = "";
        } else {
            this.hintInput = str3;
        }
        if ((i & 8) == 0) {
            this.warningInput = "";
        } else {
            this.warningInput = str4;
        }
        if ((i & 16) == 0) {
            this.typeInput = "";
        } else {
            this.typeInput = str5;
        }
        if ((i & 32) == 0) {
            this.dataJsElement = null;
        } else {
            this.dataJsElement = jsonElement;
        }
        if ((i & 64) == 0) {
            this.data = "";
        } else {
            this.data = str6;
        }
        if ((i & 128) == 0) {
            this.minLength = AppEventsConstants.EVENT_PARAM_VALUE_NO;
        } else {
            this.minLength = str7;
        }
        if ((i & 256) == 0) {
            this.maxLength = AppEventsConstants.EVENT_PARAM_VALUE_NO;
        } else {
            this.maxLength = str8;
        }
        if ((i & 512) == 0) {
            this.requireInput = 0;
        } else {
            this.requireInput = i2;
        }
        if ((i & 1024) == 0) {
            this.icon = "";
        } else {
            this.icon = str9;
        }
    }

    public InputRegisterModel(String keyInput, String valueInput, String hintInput, String warningInput, String typeInput, JsonElement jsonElement, String data, String minLength, String maxLength, int i, String icon) {
        Intrinsics.checkNotNullParameter(keyInput, "keyInput");
        Intrinsics.checkNotNullParameter(valueInput, "valueInput");
        Intrinsics.checkNotNullParameter(hintInput, "hintInput");
        Intrinsics.checkNotNullParameter(warningInput, "warningInput");
        Intrinsics.checkNotNullParameter(typeInput, "typeInput");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(minLength, "minLength");
        Intrinsics.checkNotNullParameter(maxLength, "maxLength");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.keyInput = keyInput;
        this.valueInput = valueInput;
        this.hintInput = hintInput;
        this.warningInput = warningInput;
        this.typeInput = typeInput;
        this.dataJsElement = jsonElement;
        this.data = data;
        this.minLength = minLength;
        this.maxLength = maxLength;
        this.requireInput = i;
        this.icon = icon;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sdk_release(InputRegisterModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.keyInput, "")) {
            output.encodeStringElement(serialDesc, 0, self.keyInput);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.valueInput, "")) {
            output.encodeStringElement(serialDesc, 1, self.valueInput);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.hintInput, "")) {
            output.encodeStringElement(serialDesc, 2, self.hintInput);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.warningInput, "")) {
            output.encodeStringElement(serialDesc, 3, self.warningInput);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.typeInput, "")) {
            output.encodeStringElement(serialDesc, 4, self.typeInput);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.dataJsElement != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, JsonElementSerializer.INSTANCE, self.dataJsElement);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.data, "")) {
            output.encodeStringElement(serialDesc, 6, self.data);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.minLength, AppEventsConstants.EVENT_PARAM_VALUE_NO)) {
            output.encodeStringElement(serialDesc, 7, self.minLength);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.maxLength, AppEventsConstants.EVENT_PARAM_VALUE_NO)) {
            output.encodeStringElement(serialDesc, 8, self.maxLength);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.requireInput != 0) {
            output.encodeIntElement(serialDesc, 9, self.requireInput);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 10) && Intrinsics.areEqual(self.icon, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 10, self.icon);
    }

    public /* synthetic */ InputRegisterModel(String str, String str2, String str3, String str4, String str5, JsonElement jsonElement, String str6, String str7, String str8, int i, String str9, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? null : jsonElement, (i2 & 64) != 0 ? "" : str6, (i2 & 128) != 0 ? AppEventsConstants.EVENT_PARAM_VALUE_NO : str7, (i2 & 256) == 0 ? str8 : AppEventsConstants.EVENT_PARAM_VALUE_NO, (i2 & 512) != 0 ? 0 : i, (i2 & 1024) == 0 ? str9 : "");
    }

    public final String getKeyInput() {
        return this.keyInput;
    }

    public final String getValueInput() {
        return this.valueInput;
    }

    public final String getHintInput() {
        return this.hintInput;
    }

    public final String getWarningInput() {
        return this.warningInput;
    }

    public final String getTypeInput() {
        return this.typeInput;
    }

    public final JsonElement getDataJsElement() {
        return this.dataJsElement;
    }

    public final void setDataJsElement(JsonElement jsonElement) {
        this.dataJsElement = jsonElement;
    }

    public final String getData() {
        return this.data;
    }

    public final void setData(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.data = str;
    }

    public final String getMinLength() {
        return this.minLength;
    }

    public final void setMinLength(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.minLength = str;
    }

    public final String getMaxLength() {
        return this.maxLength;
    }

    public final void setMaxLength(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.maxLength = str;
    }

    public final int getRequireInput() {
        return this.requireInput;
    }

    public final String getIcon() {
        return this.icon;
    }
}
