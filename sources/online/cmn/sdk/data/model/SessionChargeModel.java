package online.cmn.sdk.data.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: SessionChargeModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0002./BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bBa\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003JO\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\rHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001J%\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0001¢\u0006\u0002\b-R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012¨\u00060"}, d2 = {"Lonline/cmn/sdk/data/model/SessionChargeModel;", "", "packageId", "", "serverId", "accessToken", "transactionId", "productID", "otherData", "orderId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPackageId", "()Ljava/lang/String;", "getServerId", "getAccessToken", "getTransactionId", "getProductID", "getOtherData", "getOrderId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$sdk_release", "$serializer", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
public final /* data */ class SessionChargeModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String accessToken;
    private final String orderId;
    private final String otherData;
    private final String packageId;
    private final String productID;
    private final String serverId;
    private final String transactionId;

    public SessionChargeModel() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 127, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ SessionChargeModel copy$default(SessionChargeModel sessionChargeModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sessionChargeModel.packageId;
        }
        if ((i & 2) != 0) {
            str2 = sessionChargeModel.serverId;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = sessionChargeModel.accessToken;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            str4 = sessionChargeModel.transactionId;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = sessionChargeModel.productID;
        }
        String str11 = str5;
        if ((i & 32) != 0) {
            str6 = sessionChargeModel.otherData;
        }
        String str12 = str6;
        if ((i & 64) != 0) {
            str7 = sessionChargeModel.orderId;
        }
        return sessionChargeModel.copy(str, str8, str9, str10, str11, str12, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPackageId() {
        return this.packageId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getServerId() {
        return this.serverId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTransactionId() {
        return this.transactionId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getProductID() {
        return this.productID;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOtherData() {
        return this.otherData;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    public final SessionChargeModel copy(String packageId, String serverId, String accessToken, String transactionId, String productID, String otherData, String orderId) {
        Intrinsics.checkNotNullParameter(packageId, "packageId");
        Intrinsics.checkNotNullParameter(serverId, "serverId");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        Intrinsics.checkNotNullParameter(productID, "productID");
        Intrinsics.checkNotNullParameter(otherData, "otherData");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        return new SessionChargeModel(packageId, serverId, accessToken, transactionId, productID, otherData, orderId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionChargeModel)) {
            return false;
        }
        SessionChargeModel sessionChargeModel = (SessionChargeModel) other;
        return Intrinsics.areEqual(this.packageId, sessionChargeModel.packageId) && Intrinsics.areEqual(this.serverId, sessionChargeModel.serverId) && Intrinsics.areEqual(this.accessToken, sessionChargeModel.accessToken) && Intrinsics.areEqual(this.transactionId, sessionChargeModel.transactionId) && Intrinsics.areEqual(this.productID, sessionChargeModel.productID) && Intrinsics.areEqual(this.otherData, sessionChargeModel.otherData) && Intrinsics.areEqual(this.orderId, sessionChargeModel.orderId);
    }

    public int hashCode() {
        return (((((((((((this.packageId.hashCode() * 31) + this.serverId.hashCode()) * 31) + this.accessToken.hashCode()) * 31) + this.transactionId.hashCode()) * 31) + this.productID.hashCode()) * 31) + this.otherData.hashCode()) * 31) + this.orderId.hashCode();
    }

    public String toString() {
        return "SessionChargeModel(packageId=" + this.packageId + ", serverId=" + this.serverId + ", accessToken=" + this.accessToken + ", transactionId=" + this.transactionId + ", productID=" + this.productID + ", otherData=" + this.otherData + ", orderId=" + this.orderId + ")";
    }

    /* JADX INFO: compiled from: SessionChargeModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lonline/cmn/sdk/data/model/SessionChargeModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lonline/cmn/sdk/data/model/SessionChargeModel;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<SessionChargeModel> serializer() {
            return SessionChargeModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SessionChargeModel(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.packageId = "";
        } else {
            this.packageId = str;
        }
        if ((i & 2) == 0) {
            this.serverId = "";
        } else {
            this.serverId = str2;
        }
        if ((i & 4) == 0) {
            this.accessToken = "";
        } else {
            this.accessToken = str3;
        }
        if ((i & 8) == 0) {
            this.transactionId = "";
        } else {
            this.transactionId = str4;
        }
        if ((i & 16) == 0) {
            this.productID = "";
        } else {
            this.productID = str5;
        }
        if ((i & 32) == 0) {
            this.otherData = "";
        } else {
            this.otherData = str6;
        }
        if ((i & 64) == 0) {
            this.orderId = "";
        } else {
            this.orderId = str7;
        }
    }

    public SessionChargeModel(String packageId, String serverId, String accessToken, String transactionId, String productID, String otherData, String orderId) {
        Intrinsics.checkNotNullParameter(packageId, "packageId");
        Intrinsics.checkNotNullParameter(serverId, "serverId");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        Intrinsics.checkNotNullParameter(productID, "productID");
        Intrinsics.checkNotNullParameter(otherData, "otherData");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        this.packageId = packageId;
        this.serverId = serverId;
        this.accessToken = accessToken;
        this.transactionId = transactionId;
        this.productID = productID;
        this.otherData = otherData;
        this.orderId = orderId;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sdk_release(SessionChargeModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.packageId, "")) {
            output.encodeStringElement(serialDesc, 0, self.packageId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.serverId, "")) {
            output.encodeStringElement(serialDesc, 1, self.serverId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.accessToken, "")) {
            output.encodeStringElement(serialDesc, 2, self.accessToken);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.transactionId, "")) {
            output.encodeStringElement(serialDesc, 3, self.transactionId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.productID, "")) {
            output.encodeStringElement(serialDesc, 4, self.productID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.otherData, "")) {
            output.encodeStringElement(serialDesc, 5, self.otherData);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 6) && Intrinsics.areEqual(self.orderId, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 6, self.orderId);
    }

    public /* synthetic */ SessionChargeModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7);
    }

    public final String getPackageId() {
        return this.packageId;
    }

    public final String getServerId() {
        return this.serverId;
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getTransactionId() {
        return this.transactionId;
    }

    public final String getProductID() {
        return this.productID;
    }

    public final String getOtherData() {
        return this.otherData;
    }

    public final String getOrderId() {
        return this.orderId;
    }
}
