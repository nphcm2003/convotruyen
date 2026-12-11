package online.cmn.sdk.data.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: CheckUpdateModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002)*B+\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nB=\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000eJ\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J-\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\bHÖ\u0001J\t\u0010 \u001a\u00020\u0006HÖ\u0001J%\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\b(R\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0007\u0010\u0017¨\u0006+"}, d2 = {"Lonline/cmn/sdk/data/model/CheckUpdateModel;", "", "button", "", "Lonline/cmn/sdk/data/model/ButtonCheckUpdateModel;", "desc", "", "isShow", "", "<init>", "(Ljava/util/List;Ljava/lang/String;I)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/lang/String;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getButton$annotations", "()V", "getButton", "()Ljava/util/List;", "getDesc$annotations", "getDesc", "()Ljava/lang/String;", "isShow$annotations", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$sdk_release", "$serializer", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
public final /* data */ class CheckUpdateModel {
    private final List<ButtonCheckUpdateModel> button;
    private final String desc;
    private final int isShow;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: online.cmn.sdk.data.model.CheckUpdateModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CheckUpdateModel._childSerializers$_anonymous_();
        }
    }), null, null};

    public CheckUpdateModel() {
        this((List) null, (String) null, 0, 7, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(ButtonCheckUpdateModel$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckUpdateModel copy$default(CheckUpdateModel checkUpdateModel, List list, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = checkUpdateModel.button;
        }
        if ((i2 & 2) != 0) {
            str = checkUpdateModel.desc;
        }
        if ((i2 & 4) != 0) {
            i = checkUpdateModel.isShow;
        }
        return checkUpdateModel.copy(list, str, i);
    }

    @SerialName("Button")
    public static /* synthetic */ void getButton$annotations() {
    }

    @SerialName("Desc")
    public static /* synthetic */ void getDesc$annotations() {
    }

    @SerialName("isShow")
    public static /* synthetic */ void isShow$annotations() {
    }

    public final List<ButtonCheckUpdateModel> component1() {
        return this.button;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIsShow() {
        return this.isShow;
    }

    public final CheckUpdateModel copy(List<ButtonCheckUpdateModel> button, String desc, int isShow) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(desc, "desc");
        return new CheckUpdateModel(button, desc, isShow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckUpdateModel)) {
            return false;
        }
        CheckUpdateModel checkUpdateModel = (CheckUpdateModel) other;
        return Intrinsics.areEqual(this.button, checkUpdateModel.button) && Intrinsics.areEqual(this.desc, checkUpdateModel.desc) && this.isShow == checkUpdateModel.isShow;
    }

    public int hashCode() {
        return (((this.button.hashCode() * 31) + this.desc.hashCode()) * 31) + this.isShow;
    }

    public String toString() {
        return "CheckUpdateModel(button=" + this.button + ", desc=" + this.desc + ", isShow=" + this.isShow + ")";
    }

    /* JADX INFO: compiled from: CheckUpdateModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lonline/cmn/sdk/data/model/CheckUpdateModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lonline/cmn/sdk/data/model/CheckUpdateModel;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<CheckUpdateModel> serializer() {
            return CheckUpdateModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ CheckUpdateModel(int i, List list, String str, int i2, SerializationConstructorMarker serializationConstructorMarker) {
        this.button = (i & 1) == 0 ? CollectionsKt.emptyList() : list;
        if ((i & 2) == 0) {
            this.desc = "";
        } else {
            this.desc = str;
        }
        if ((i & 4) == 0) {
            this.isShow = 0;
        } else {
            this.isShow = i2;
        }
    }

    public CheckUpdateModel(List<ButtonCheckUpdateModel> button, String desc, int i) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.button = button;
        this.desc = desc;
        this.isShow = i;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sdk_release(CheckUpdateModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.button, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.button);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.desc, "")) {
            output.encodeStringElement(serialDesc, 1, self.desc);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.isShow == 0) {
            return;
        }
        output.encodeIntElement(serialDesc, 2, self.isShow);
    }

    public /* synthetic */ CheckUpdateModel(List list, String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? CollectionsKt.emptyList() : list, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? 0 : i);
    }

    public final List<ButtonCheckUpdateModel> getButton() {
        return this.button;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int isShow() {
        return this.isShow;
    }
}
