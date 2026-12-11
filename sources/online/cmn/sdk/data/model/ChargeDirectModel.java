package online.cmn.sdk.data.model;

import com.facebook.appevents.AppEventsConstants;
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

/* JADX INFO: compiled from: ChargeDirectModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002)*B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tB?\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001J%\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\b(R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\"\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017¨\u0006+"}, d2 = {"Lonline/cmn/sdk/data/model/ChargeDirectModel;", "", "ic", "", "am", "mth", "", "Lonline/cmn/sdk/data/model/MethodModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIc$annotations", "()V", "getIc", "()Ljava/lang/String;", "getAm$annotations", "getAm", "getMth$annotations", "getMth", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$sdk_release", "$serializer", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
public final /* data */ class ChargeDirectModel {
    private final String am;
    private final String ic;
    private final List<MethodModel> mth;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: online.cmn.sdk.data.model.ChargeDirectModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ChargeDirectModel._childSerializers$_anonymous_();
        }
    })};

    public ChargeDirectModel() {
        this((String) null, (String) null, (List) null, 7, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(MethodModel$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChargeDirectModel copy$default(ChargeDirectModel chargeDirectModel, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = chargeDirectModel.ic;
        }
        if ((i & 2) != 0) {
            str2 = chargeDirectModel.am;
        }
        if ((i & 4) != 0) {
            list = chargeDirectModel.mth;
        }
        return chargeDirectModel.copy(str, str2, list);
    }

    @SerialName("Amount")
    public static /* synthetic */ void getAm$annotations() {
    }

    @SerialName("IconGame")
    public static /* synthetic */ void getIc$annotations() {
    }

    @SerialName("Method")
    public static /* synthetic */ void getMth$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIc() {
        return this.ic;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAm() {
        return this.am;
    }

    public final List<MethodModel> component3() {
        return this.mth;
    }

    public final ChargeDirectModel copy(String ic, String am, List<MethodModel> mth) {
        Intrinsics.checkNotNullParameter(ic, "ic");
        Intrinsics.checkNotNullParameter(am, "am");
        Intrinsics.checkNotNullParameter(mth, "mth");
        return new ChargeDirectModel(ic, am, mth);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChargeDirectModel)) {
            return false;
        }
        ChargeDirectModel chargeDirectModel = (ChargeDirectModel) other;
        return Intrinsics.areEqual(this.ic, chargeDirectModel.ic) && Intrinsics.areEqual(this.am, chargeDirectModel.am) && Intrinsics.areEqual(this.mth, chargeDirectModel.mth);
    }

    public int hashCode() {
        return (((this.ic.hashCode() * 31) + this.am.hashCode()) * 31) + this.mth.hashCode();
    }

    public String toString() {
        return "ChargeDirectModel(ic=" + this.ic + ", am=" + this.am + ", mth=" + this.mth + ")";
    }

    /* JADX INFO: compiled from: ChargeDirectModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lonline/cmn/sdk/data/model/ChargeDirectModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lonline/cmn/sdk/data/model/ChargeDirectModel;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ChargeDirectModel> serializer() {
            return ChargeDirectModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ChargeDirectModel(int i, String str, String str2, List list, SerializationConstructorMarker serializationConstructorMarker) {
        this.ic = (i & 1) == 0 ? "" : str;
        if ((i & 2) == 0) {
            this.am = AppEventsConstants.EVENT_PARAM_VALUE_NO;
        } else {
            this.am = str2;
        }
        if ((i & 4) == 0) {
            this.mth = CollectionsKt.emptyList();
        } else {
            this.mth = list;
        }
    }

    public ChargeDirectModel(String ic, String am, List<MethodModel> mth) {
        Intrinsics.checkNotNullParameter(ic, "ic");
        Intrinsics.checkNotNullParameter(am, "am");
        Intrinsics.checkNotNullParameter(mth, "mth");
        this.ic = ic;
        this.am = am;
        this.mth = mth;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sdk_release(ChargeDirectModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.ic, "")) {
            output.encodeStringElement(serialDesc, 0, self.ic);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.am, AppEventsConstants.EVENT_PARAM_VALUE_NO)) {
            output.encodeStringElement(serialDesc, 1, self.am);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && Intrinsics.areEqual(self.mth, CollectionsKt.emptyList())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.mth);
    }

    public /* synthetic */ ChargeDirectModel(String str, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? AppEventsConstants.EVENT_PARAM_VALUE_NO : str2, (i & 4) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final String getIc() {
        return this.ic;
    }

    public final String getAm() {
        return this.am;
    }

    public final List<MethodModel> getMth() {
        return this.mth;
    }
}
