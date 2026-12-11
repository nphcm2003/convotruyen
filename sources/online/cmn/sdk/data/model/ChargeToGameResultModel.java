package online.cmn.sdk.data.model;

import com.onesignal.session.internal.influence.impl.InfluenceConstants;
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

/* JADX INFO: compiled from: ChargeToGameResultModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 /2\u00020\u0001:\u0002./BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rBi\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\f\u0010\u0012J%\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0001¢\u0006\u0002\b-R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\u0016R\u001c\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0014\u001a\u0004\b!\u0010\u0016R\u001c\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0014\u001a\u0004\b#\u0010\u0016R\u001c\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0014\u001a\u0004\b%\u0010\u0016¨\u00060"}, d2 = {"Lonline/cmn/sdk/data/model/ChargeToGameResultModel;", "", "orderID", "", "packageID", "packages", "amount", "", InfluenceConstants.TIME, "timeSDKServer", "other", "otherData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getOrderID$annotations", "()V", "getOrderID", "()Ljava/lang/String;", "getPackageID$annotations", "getPackageID", "getPackages$annotations", "getPackages", "getAmount$annotations", "getAmount", "()J", "getTime$annotations", "getTime", "getTimeSDKServer$annotations", "getTimeSDKServer", "getOther$annotations", "getOther", "getOtherData$annotations", "getOtherData", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$sdk_release", "$serializer", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
public final class ChargeToGameResultModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long amount;
    private final String orderID;
    private final String other;
    private final String otherData;
    private final String packageID;
    private final String packages;
    private final String time;
    private final String timeSDKServer;

    public ChargeToGameResultModel() {
        this((String) null, (String) null, (String) null, 0L, (String) null, (String) null, (String) null, (String) null, 255, (DefaultConstructorMarker) null);
    }

    @SerialName("Amount")
    public static /* synthetic */ void getAmount$annotations() {
    }

    @SerialName("OrderID")
    public static /* synthetic */ void getOrderID$annotations() {
    }

    @SerialName("Other")
    public static /* synthetic */ void getOther$annotations() {
    }

    @SerialName("OtherData")
    public static /* synthetic */ void getOtherData$annotations() {
    }

    @SerialName("PackageID")
    public static /* synthetic */ void getPackageID$annotations() {
    }

    @SerialName("Package")
    public static /* synthetic */ void getPackages$annotations() {
    }

    @SerialName("Time")
    public static /* synthetic */ void getTime$annotations() {
    }

    @SerialName("TimeSDKServer")
    public static /* synthetic */ void getTimeSDKServer$annotations() {
    }

    /* JADX INFO: compiled from: ChargeToGameResultModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lonline/cmn/sdk/data/model/ChargeToGameResultModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lonline/cmn/sdk/data/model/ChargeToGameResultModel;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ChargeToGameResultModel> serializer() {
            return ChargeToGameResultModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ChargeToGameResultModel(int i, String str, String str2, String str3, long j, String str4, String str5, String str6, String str7, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.orderID = "";
        } else {
            this.orderID = str;
        }
        if ((i & 2) == 0) {
            this.packageID = "";
        } else {
            this.packageID = str2;
        }
        if ((i & 4) == 0) {
            this.packages = "";
        } else {
            this.packages = str3;
        }
        if ((i & 8) == 0) {
            this.amount = 0L;
        } else {
            this.amount = j;
        }
        if ((i & 16) == 0) {
            this.time = "";
        } else {
            this.time = str4;
        }
        if ((i & 32) == 0) {
            this.timeSDKServer = "";
        } else {
            this.timeSDKServer = str5;
        }
        if ((i & 64) == 0) {
            this.other = "";
        } else {
            this.other = str6;
        }
        if ((i & 128) == 0) {
            this.otherData = "";
        } else {
            this.otherData = str7;
        }
    }

    public ChargeToGameResultModel(String orderID, String packageID, String packages, long j, String time, String timeSDKServer, String other, String otherData) {
        Intrinsics.checkNotNullParameter(orderID, "orderID");
        Intrinsics.checkNotNullParameter(packageID, "packageID");
        Intrinsics.checkNotNullParameter(packages, "packages");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(timeSDKServer, "timeSDKServer");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(otherData, "otherData");
        this.orderID = orderID;
        this.packageID = packageID;
        this.packages = packages;
        this.amount = j;
        this.time = time;
        this.timeSDKServer = timeSDKServer;
        this.other = other;
        this.otherData = otherData;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sdk_release(ChargeToGameResultModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.orderID, "")) {
            output.encodeStringElement(serialDesc, 0, self.orderID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.packageID, "")) {
            output.encodeStringElement(serialDesc, 1, self.packageID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.packages, "")) {
            output.encodeStringElement(serialDesc, 2, self.packages);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.amount != 0) {
            output.encodeLongElement(serialDesc, 3, self.amount);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.time, "")) {
            output.encodeStringElement(serialDesc, 4, self.time);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.timeSDKServer, "")) {
            output.encodeStringElement(serialDesc, 5, self.timeSDKServer);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.other, "")) {
            output.encodeStringElement(serialDesc, 6, self.other);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 7) && Intrinsics.areEqual(self.otherData, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 7, self.otherData);
    }

    public /* synthetic */ ChargeToGameResultModel(String str, String str2, String str3, long j, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? 0L : j, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? "" : str5, (i & 64) != 0 ? "" : str6, (i & 128) == 0 ? str7 : "");
    }

    public final String getOrderID() {
        return this.orderID;
    }

    public final String getPackageID() {
        return this.packageID;
    }

    public final String getPackages() {
        return this.packages;
    }

    public final long getAmount() {
        return this.amount;
    }

    public final String getTime() {
        return this.time;
    }

    public final String getTimeSDKServer() {
        return this.timeSDKServer;
    }

    public final String getOther() {
        return this.other;
    }

    public final String getOtherData() {
        return this.otherData;
    }
}
