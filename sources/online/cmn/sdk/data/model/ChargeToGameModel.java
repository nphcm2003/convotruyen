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

/* JADX INFO: compiled from: ChargeToGameModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 [2\u00020\u0001:\u0002Z[B§\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014B»\u0001\b\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0013\u0010\u0019J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J©\u0001\u0010L\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0003HÆ\u0001J\u0013\u0010M\u001a\u00020N2\b\u0010O\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010P\u001a\u00020\u0016HÖ\u0001J\t\u0010Q\u001a\u00020\u0003HÖ\u0001J%\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020\u00002\u0006\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020XH\u0001¢\u0006\u0002\bYR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001dR\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u001b\u001a\u0004\b#\u0010\u001dR\u001c\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u001b\u001a\u0004\b%\u0010\u001dR\u001c\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b&\u0010\u001b\u001a\u0004\b'\u0010\u001dR\u001c\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\u001b\u001a\u0004\b)\u0010\u001dR\u001c\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b*\u0010\u001b\u001a\u0004\b+\u0010\u001dR\u001c\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b,\u0010\u001b\u001a\u0004\b-\u0010\u001dR\u001c\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b.\u0010\u001b\u001a\u0004\b/\u0010\u001dR\u001c\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b0\u0010\u001b\u001a\u0004\b1\u0010\u001dR\u001c\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b2\u0010\u001b\u001a\u0004\b3\u0010\u001dR\u001c\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b4\u0010\u001b\u001a\u0004\b5\u0010\u001dR\u001c\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b6\u0010\u001b\u001a\u0004\b7\u0010\u001dR\u001c\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b8\u0010\u001b\u001a\u0004\b9\u0010\u001dR\u001c\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b:\u0010\u001b\u001a\u0004\b;\u0010\u001d¨\u0006\\"}, d2 = {"Lonline/cmn/sdk/data/model/ChargeToGameModel;", "", "AppKey", "", "AccessToken", "TransactionID", "PackageID", "OrderIDIAP", "ProductID", "OtherData", "SignatureIAP", "PurchaseToken", "DataReceipt", "OrderID", "ServerID", "ClientOS", "DeviceID", "Time", "Sign", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAppKey$annotations", "()V", "getAppKey", "()Ljava/lang/String;", "getAccessToken$annotations", "getAccessToken", "getTransactionID$annotations", "getTransactionID", "getPackageID$annotations", "getPackageID", "getOrderIDIAP$annotations", "getOrderIDIAP", "getProductID$annotations", "getProductID", "getOtherData$annotations", "getOtherData", "getSignatureIAP$annotations", "getSignatureIAP", "getPurchaseToken$annotations", "getPurchaseToken", "getDataReceipt$annotations", "getDataReceipt", "getOrderID$annotations", "getOrderID", "getServerID$annotations", "getServerID", "getClientOS$annotations", "getClientOS", "getDeviceID$annotations", "getDeviceID", "getTime$annotations", "getTime", "getSign$annotations", "getSign", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$sdk_release", "$serializer", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
public final /* data */ class ChargeToGameModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String AccessToken;
    private final String AppKey;
    private final String ClientOS;
    private final String DataReceipt;
    private final String DeviceID;
    private final String OrderID;
    private final String OrderIDIAP;
    private final String OtherData;
    private final String PackageID;
    private final String ProductID;
    private final String PurchaseToken;
    private final String ServerID;
    private final String Sign;
    private final String SignatureIAP;
    private final String Time;
    private final String TransactionID;

    public ChargeToGameModel() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 65535, (DefaultConstructorMarker) null);
    }

    @SerialName("AccessToken")
    public static /* synthetic */ void getAccessToken$annotations() {
    }

    @SerialName("AppKey")
    public static /* synthetic */ void getAppKey$annotations() {
    }

    @SerialName("ClientOS")
    public static /* synthetic */ void getClientOS$annotations() {
    }

    @SerialName("DataReceipt")
    public static /* synthetic */ void getDataReceipt$annotations() {
    }

    @SerialName("DeviceID")
    public static /* synthetic */ void getDeviceID$annotations() {
    }

    @SerialName("OrderID")
    public static /* synthetic */ void getOrderID$annotations() {
    }

    @SerialName("OrderIDIAP")
    public static /* synthetic */ void getOrderIDIAP$annotations() {
    }

    @SerialName("OtherData")
    public static /* synthetic */ void getOtherData$annotations() {
    }

    @SerialName("PackageID")
    public static /* synthetic */ void getPackageID$annotations() {
    }

    @SerialName("ProductID")
    public static /* synthetic */ void getProductID$annotations() {
    }

    @SerialName("PurchaseToken")
    public static /* synthetic */ void getPurchaseToken$annotations() {
    }

    @SerialName("ServerID")
    public static /* synthetic */ void getServerID$annotations() {
    }

    @SerialName("Sign")
    public static /* synthetic */ void getSign$annotations() {
    }

    @SerialName("SignatureIAP")
    public static /* synthetic */ void getSignatureIAP$annotations() {
    }

    @SerialName("Time")
    public static /* synthetic */ void getTime$annotations() {
    }

    @SerialName("TransactionID")
    public static /* synthetic */ void getTransactionID$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppKey() {
        return this.AppKey;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDataReceipt() {
        return this.DataReceipt;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getOrderID() {
        return this.OrderID;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getServerID() {
        return this.ServerID;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getClientOS() {
        return this.ClientOS;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getDeviceID() {
        return this.DeviceID;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getTime() {
        return this.Time;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getSign() {
        return this.Sign;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccessToken() {
        return this.AccessToken;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTransactionID() {
        return this.TransactionID;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPackageID() {
        return this.PackageID;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOrderIDIAP() {
        return this.OrderIDIAP;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getProductID() {
        return this.ProductID;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOtherData() {
        return this.OtherData;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSignatureIAP() {
        return this.SignatureIAP;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPurchaseToken() {
        return this.PurchaseToken;
    }

    public final ChargeToGameModel copy(String AppKey, String AccessToken, String TransactionID, String PackageID, String OrderIDIAP, String ProductID, String OtherData, String SignatureIAP, String PurchaseToken, String DataReceipt, String OrderID, String ServerID, String ClientOS, String DeviceID, String Time, String Sign) {
        Intrinsics.checkNotNullParameter(AppKey, "AppKey");
        Intrinsics.checkNotNullParameter(AccessToken, "AccessToken");
        Intrinsics.checkNotNullParameter(TransactionID, "TransactionID");
        Intrinsics.checkNotNullParameter(PackageID, "PackageID");
        Intrinsics.checkNotNullParameter(OrderIDIAP, "OrderIDIAP");
        Intrinsics.checkNotNullParameter(ProductID, "ProductID");
        Intrinsics.checkNotNullParameter(OtherData, "OtherData");
        Intrinsics.checkNotNullParameter(SignatureIAP, "SignatureIAP");
        Intrinsics.checkNotNullParameter(PurchaseToken, "PurchaseToken");
        Intrinsics.checkNotNullParameter(DataReceipt, "DataReceipt");
        Intrinsics.checkNotNullParameter(OrderID, "OrderID");
        Intrinsics.checkNotNullParameter(ServerID, "ServerID");
        Intrinsics.checkNotNullParameter(ClientOS, "ClientOS");
        Intrinsics.checkNotNullParameter(DeviceID, "DeviceID");
        Intrinsics.checkNotNullParameter(Time, "Time");
        Intrinsics.checkNotNullParameter(Sign, "Sign");
        return new ChargeToGameModel(AppKey, AccessToken, TransactionID, PackageID, OrderIDIAP, ProductID, OtherData, SignatureIAP, PurchaseToken, DataReceipt, OrderID, ServerID, ClientOS, DeviceID, Time, Sign);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChargeToGameModel)) {
            return false;
        }
        ChargeToGameModel chargeToGameModel = (ChargeToGameModel) other;
        return Intrinsics.areEqual(this.AppKey, chargeToGameModel.AppKey) && Intrinsics.areEqual(this.AccessToken, chargeToGameModel.AccessToken) && Intrinsics.areEqual(this.TransactionID, chargeToGameModel.TransactionID) && Intrinsics.areEqual(this.PackageID, chargeToGameModel.PackageID) && Intrinsics.areEqual(this.OrderIDIAP, chargeToGameModel.OrderIDIAP) && Intrinsics.areEqual(this.ProductID, chargeToGameModel.ProductID) && Intrinsics.areEqual(this.OtherData, chargeToGameModel.OtherData) && Intrinsics.areEqual(this.SignatureIAP, chargeToGameModel.SignatureIAP) && Intrinsics.areEqual(this.PurchaseToken, chargeToGameModel.PurchaseToken) && Intrinsics.areEqual(this.DataReceipt, chargeToGameModel.DataReceipt) && Intrinsics.areEqual(this.OrderID, chargeToGameModel.OrderID) && Intrinsics.areEqual(this.ServerID, chargeToGameModel.ServerID) && Intrinsics.areEqual(this.ClientOS, chargeToGameModel.ClientOS) && Intrinsics.areEqual(this.DeviceID, chargeToGameModel.DeviceID) && Intrinsics.areEqual(this.Time, chargeToGameModel.Time) && Intrinsics.areEqual(this.Sign, chargeToGameModel.Sign);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((this.AppKey.hashCode() * 31) + this.AccessToken.hashCode()) * 31) + this.TransactionID.hashCode()) * 31) + this.PackageID.hashCode()) * 31) + this.OrderIDIAP.hashCode()) * 31) + this.ProductID.hashCode()) * 31) + this.OtherData.hashCode()) * 31) + this.SignatureIAP.hashCode()) * 31) + this.PurchaseToken.hashCode()) * 31) + this.DataReceipt.hashCode()) * 31) + this.OrderID.hashCode()) * 31) + this.ServerID.hashCode()) * 31) + this.ClientOS.hashCode()) * 31) + this.DeviceID.hashCode()) * 31) + this.Time.hashCode()) * 31) + this.Sign.hashCode();
    }

    public String toString() {
        return "ChargeToGameModel(AppKey=" + this.AppKey + ", AccessToken=" + this.AccessToken + ", TransactionID=" + this.TransactionID + ", PackageID=" + this.PackageID + ", OrderIDIAP=" + this.OrderIDIAP + ", ProductID=" + this.ProductID + ", OtherData=" + this.OtherData + ", SignatureIAP=" + this.SignatureIAP + ", PurchaseToken=" + this.PurchaseToken + ", DataReceipt=" + this.DataReceipt + ", OrderID=" + this.OrderID + ", ServerID=" + this.ServerID + ", ClientOS=" + this.ClientOS + ", DeviceID=" + this.DeviceID + ", Time=" + this.Time + ", Sign=" + this.Sign + ")";
    }

    /* JADX INFO: compiled from: ChargeToGameModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lonline/cmn/sdk/data/model/ChargeToGameModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lonline/cmn/sdk/data/model/ChargeToGameModel;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ChargeToGameModel> serializer() {
            return ChargeToGameModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ChargeToGameModel(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.AppKey = "";
        } else {
            this.AppKey = str;
        }
        if ((i & 2) == 0) {
            this.AccessToken = "";
        } else {
            this.AccessToken = str2;
        }
        if ((i & 4) == 0) {
            this.TransactionID = "";
        } else {
            this.TransactionID = str3;
        }
        if ((i & 8) == 0) {
            this.PackageID = "";
        } else {
            this.PackageID = str4;
        }
        if ((i & 16) == 0) {
            this.OrderIDIAP = "";
        } else {
            this.OrderIDIAP = str5;
        }
        if ((i & 32) == 0) {
            this.ProductID = "";
        } else {
            this.ProductID = str6;
        }
        if ((i & 64) == 0) {
            this.OtherData = "";
        } else {
            this.OtherData = str7;
        }
        if ((i & 128) == 0) {
            this.SignatureIAP = "";
        } else {
            this.SignatureIAP = str8;
        }
        if ((i & 256) == 0) {
            this.PurchaseToken = "";
        } else {
            this.PurchaseToken = str9;
        }
        if ((i & 512) == 0) {
            this.DataReceipt = "";
        } else {
            this.DataReceipt = str10;
        }
        if ((i & 1024) == 0) {
            this.OrderID = "";
        } else {
            this.OrderID = str11;
        }
        if ((i & 2048) == 0) {
            this.ServerID = "";
        } else {
            this.ServerID = str12;
        }
        if ((i & 4096) == 0) {
            this.ClientOS = "";
        } else {
            this.ClientOS = str13;
        }
        if ((i & 8192) == 0) {
            this.DeviceID = "";
        } else {
            this.DeviceID = str14;
        }
        if ((i & 16384) == 0) {
            this.Time = "";
        } else {
            this.Time = str15;
        }
        if ((i & 32768) == 0) {
            this.Sign = "";
        } else {
            this.Sign = str16;
        }
    }

    public ChargeToGameModel(String AppKey, String AccessToken, String TransactionID, String PackageID, String OrderIDIAP, String ProductID, String OtherData, String SignatureIAP, String PurchaseToken, String DataReceipt, String OrderID, String ServerID, String ClientOS, String DeviceID, String Time, String Sign) {
        Intrinsics.checkNotNullParameter(AppKey, "AppKey");
        Intrinsics.checkNotNullParameter(AccessToken, "AccessToken");
        Intrinsics.checkNotNullParameter(TransactionID, "TransactionID");
        Intrinsics.checkNotNullParameter(PackageID, "PackageID");
        Intrinsics.checkNotNullParameter(OrderIDIAP, "OrderIDIAP");
        Intrinsics.checkNotNullParameter(ProductID, "ProductID");
        Intrinsics.checkNotNullParameter(OtherData, "OtherData");
        Intrinsics.checkNotNullParameter(SignatureIAP, "SignatureIAP");
        Intrinsics.checkNotNullParameter(PurchaseToken, "PurchaseToken");
        Intrinsics.checkNotNullParameter(DataReceipt, "DataReceipt");
        Intrinsics.checkNotNullParameter(OrderID, "OrderID");
        Intrinsics.checkNotNullParameter(ServerID, "ServerID");
        Intrinsics.checkNotNullParameter(ClientOS, "ClientOS");
        Intrinsics.checkNotNullParameter(DeviceID, "DeviceID");
        Intrinsics.checkNotNullParameter(Time, "Time");
        Intrinsics.checkNotNullParameter(Sign, "Sign");
        this.AppKey = AppKey;
        this.AccessToken = AccessToken;
        this.TransactionID = TransactionID;
        this.PackageID = PackageID;
        this.OrderIDIAP = OrderIDIAP;
        this.ProductID = ProductID;
        this.OtherData = OtherData;
        this.SignatureIAP = SignatureIAP;
        this.PurchaseToken = PurchaseToken;
        this.DataReceipt = DataReceipt;
        this.OrderID = OrderID;
        this.ServerID = ServerID;
        this.ClientOS = ClientOS;
        this.DeviceID = DeviceID;
        this.Time = Time;
        this.Sign = Sign;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sdk_release(ChargeToGameModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.AppKey, "")) {
            output.encodeStringElement(serialDesc, 0, self.AppKey);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.AccessToken, "")) {
            output.encodeStringElement(serialDesc, 1, self.AccessToken);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.TransactionID, "")) {
            output.encodeStringElement(serialDesc, 2, self.TransactionID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.PackageID, "")) {
            output.encodeStringElement(serialDesc, 3, self.PackageID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.OrderIDIAP, "")) {
            output.encodeStringElement(serialDesc, 4, self.OrderIDIAP);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.ProductID, "")) {
            output.encodeStringElement(serialDesc, 5, self.ProductID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.OtherData, "")) {
            output.encodeStringElement(serialDesc, 6, self.OtherData);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.SignatureIAP, "")) {
            output.encodeStringElement(serialDesc, 7, self.SignatureIAP);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.PurchaseToken, "")) {
            output.encodeStringElement(serialDesc, 8, self.PurchaseToken);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || !Intrinsics.areEqual(self.DataReceipt, "")) {
            output.encodeStringElement(serialDesc, 9, self.DataReceipt);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || !Intrinsics.areEqual(self.OrderID, "")) {
            output.encodeStringElement(serialDesc, 10, self.OrderID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || !Intrinsics.areEqual(self.ServerID, "")) {
            output.encodeStringElement(serialDesc, 11, self.ServerID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || !Intrinsics.areEqual(self.ClientOS, "")) {
            output.encodeStringElement(serialDesc, 12, self.ClientOS);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || !Intrinsics.areEqual(self.DeviceID, "")) {
            output.encodeStringElement(serialDesc, 13, self.DeviceID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || !Intrinsics.areEqual(self.Time, "")) {
            output.encodeStringElement(serialDesc, 14, self.Time);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 15) && Intrinsics.areEqual(self.Sign, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 15, self.Sign);
    }

    public /* synthetic */ ChargeToGameModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? "" : str8, (i & 256) != 0 ? "" : str9, (i & 512) != 0 ? "" : str10, (i & 1024) != 0 ? "" : str11, (i & 2048) != 0 ? "" : str12, (i & 4096) != 0 ? "" : str13, (i & 8192) != 0 ? "" : str14, (i & 16384) != 0 ? "" : str15, (i & 32768) != 0 ? "" : str16);
    }

    public final String getAppKey() {
        return this.AppKey;
    }

    public final String getAccessToken() {
        return this.AccessToken;
    }

    public final String getTransactionID() {
        return this.TransactionID;
    }

    public final String getPackageID() {
        return this.PackageID;
    }

    public final String getOrderIDIAP() {
        return this.OrderIDIAP;
    }

    public final String getProductID() {
        return this.ProductID;
    }

    public final String getOtherData() {
        return this.OtherData;
    }

    public final String getSignatureIAP() {
        return this.SignatureIAP;
    }

    public final String getPurchaseToken() {
        return this.PurchaseToken;
    }

    public final String getDataReceipt() {
        return this.DataReceipt;
    }

    public final String getOrderID() {
        return this.OrderID;
    }

    public final String getServerID() {
        return this.ServerID;
    }

    public final String getClientOS() {
        return this.ClientOS;
    }

    public final String getDeviceID() {
        return this.DeviceID;
    }

    public final String getTime() {
        return this.Time;
    }

    public final String getSign() {
        return this.Sign;
    }
}
