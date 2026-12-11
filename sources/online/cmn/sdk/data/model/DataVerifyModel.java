package online.cmn.sdk.data.model;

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

/* JADX INFO: compiled from: DataVerifyModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002*+B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB?\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J1\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\u0006HÖ\u0001J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0002\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000f\u001a\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0017\u0010\u0015¨\u0006,"}, d2 = {"Lonline/cmn/sdk/data/model/DataVerifyModel;", "", "isVerify", "", "timeRepeat", "url", "", "message", "<init>", "(IILjava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "isVerify$annotations", "()V", "()I", "getTimeRepeat$annotations", "getTimeRepeat", "getUrl$annotations", "getUrl", "()Ljava/lang/String;", "getMessage$annotations", "getMessage", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$sdk_release", "$serializer", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
public final /* data */ class DataVerifyModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int isVerify;
    private final String message;
    private final int timeRepeat;
    private final String url;

    public DataVerifyModel() {
        this(0, 0, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ DataVerifyModel copy$default(DataVerifyModel dataVerifyModel, int i, int i2, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = dataVerifyModel.isVerify;
        }
        if ((i3 & 2) != 0) {
            i2 = dataVerifyModel.timeRepeat;
        }
        if ((i3 & 4) != 0) {
            str = dataVerifyModel.url;
        }
        if ((i3 & 8) != 0) {
            str2 = dataVerifyModel.message;
        }
        return dataVerifyModel.copy(i, i2, str, str2);
    }

    @SerialName("Message")
    public static /* synthetic */ void getMessage$annotations() {
    }

    @SerialName("TimeRepeat")
    public static /* synthetic */ void getTimeRepeat$annotations() {
    }

    @SerialName("URL_Verify")
    public static /* synthetic */ void getUrl$annotations() {
    }

    @SerialName("isVerify")
    public static /* synthetic */ void isVerify$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIsVerify() {
        return this.isVerify;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTimeRepeat() {
        return this.timeRepeat;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final DataVerifyModel copy(int isVerify, int timeRepeat, String url, String message) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(message, "message");
        return new DataVerifyModel(isVerify, timeRepeat, url, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataVerifyModel)) {
            return false;
        }
        DataVerifyModel dataVerifyModel = (DataVerifyModel) other;
        return this.isVerify == dataVerifyModel.isVerify && this.timeRepeat == dataVerifyModel.timeRepeat && Intrinsics.areEqual(this.url, dataVerifyModel.url) && Intrinsics.areEqual(this.message, dataVerifyModel.message);
    }

    public int hashCode() {
        return (((((this.isVerify * 31) + this.timeRepeat) * 31) + this.url.hashCode()) * 31) + this.message.hashCode();
    }

    public String toString() {
        return "DataVerifyModel(isVerify=" + this.isVerify + ", timeRepeat=" + this.timeRepeat + ", url=" + this.url + ", message=" + this.message + ")";
    }

    /* JADX INFO: compiled from: DataVerifyModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lonline/cmn/sdk/data/model/DataVerifyModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lonline/cmn/sdk/data/model/DataVerifyModel;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<DataVerifyModel> serializer() {
            return DataVerifyModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ DataVerifyModel(int i, int i2, int i3, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.isVerify = 0;
        } else {
            this.isVerify = i2;
        }
        if ((i & 2) == 0) {
            this.timeRepeat = 0;
        } else {
            this.timeRepeat = i3;
        }
        if ((i & 4) == 0) {
            this.url = "";
        } else {
            this.url = str;
        }
        if ((i & 8) == 0) {
            this.message = "";
        } else {
            this.message = str2;
        }
    }

    public DataVerifyModel(int i, int i2, String url, String message) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(message, "message");
        this.isVerify = i;
        this.timeRepeat = i2;
        this.url = url;
        this.message = message;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sdk_release(DataVerifyModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.isVerify != 0) {
            output.encodeIntElement(serialDesc, 0, self.isVerify);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.timeRepeat != 0) {
            output.encodeIntElement(serialDesc, 1, self.timeRepeat);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.url, "")) {
            output.encodeStringElement(serialDesc, 2, self.url);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && Intrinsics.areEqual(self.message, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 3, self.message);
    }

    public /* synthetic */ DataVerifyModel(int i, int i2, String str, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? "" : str, (i3 & 8) != 0 ? "" : str2);
    }

    public final int isVerify() {
        return this.isVerify;
    }

    public final int getTimeRepeat() {
        return this.timeRepeat;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getMessage() {
        return this.message;
    }
}
