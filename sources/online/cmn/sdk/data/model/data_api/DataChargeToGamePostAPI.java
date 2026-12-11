package online.cmn.sdk.data.model.data_api;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.internal.Constants;
import com.onesignal.session.internal.influence.impl.InfluenceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataChargeToGamePostAPI.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\bO\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0081\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\u0083\u0002\u0010Q\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010R\u001a\u00020S2\b\u0010T\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010U\u001a\u00020VHÖ\u0001J\t\u0010W\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001fR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001fR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001fR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001fR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001fR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001fR\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001fR\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001fR\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001fR\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001fR\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u001fR\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u001fR\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u001f¨\u0006X"}, d2 = {"Lonline/cmn/sdk/data/model/data_api/DataChargeToGamePostAPI;", "", "versionCode", "", "versionBuild", "versionName", "packageName", "url", "appKey", "versionSDK", "clientIP", "clientOS", InfluenceConstants.TIME, "packageID", "transactionID", "orderIDIAP", Constants.GP_IAP_PURCHASE_TOKEN, "productID", "otherData", "useKul", "signatureIAP", "dataReceipt", "orderID", "serverID", "accessToken", "deviceID", "sign", "cPCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVersionCode", "()Ljava/lang/String;", "getVersionBuild", "getVersionName", "getPackageName", "getUrl", "getAppKey", "getVersionSDK", "getClientIP", "getClientOS", "getTime", "getPackageID", "getTransactionID", "getOrderIDIAP", "getPurchaseToken", "getProductID", "getOtherData", "getUseKul", "getSignatureIAP", "getDataReceipt", "getOrderID", "getServerID", "getAccessToken", "getDeviceID", "getSign", "getCPCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DataChargeToGamePostAPI {
    private final String accessToken;
    private final String appKey;
    private final String cPCode;
    private final String clientIP;
    private final String clientOS;
    private final String dataReceipt;
    private final String deviceID;
    private final String orderID;
    private final String orderIDIAP;
    private final String otherData;
    private final String packageID;
    private final String packageName;
    private final String productID;
    private final String purchaseToken;
    private final String serverID;
    private final String sign;
    private final String signatureIAP;
    private final String time;
    private final String transactionID;
    private final String url;
    private final String useKul;
    private final String versionBuild;
    private final String versionCode;
    private final String versionName;
    private final String versionSDK;

    public DataChargeToGamePostAPI() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 33554431, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersionCode() {
        return this.versionCode;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPackageID() {
        return this.packageID;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getTransactionID() {
        return this.transactionID;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getOrderIDIAP() {
        return this.orderIDIAP;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getProductID() {
        return this.productID;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getOtherData() {
        return this.otherData;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getUseKul() {
        return this.useKul;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getSignatureIAP() {
        return this.signatureIAP;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getDataReceipt() {
        return this.dataReceipt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVersionBuild() {
        return this.versionBuild;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getOrderID() {
        return this.orderID;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getServerID() {
        return this.serverID;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getDeviceID() {
        return this.deviceID;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getSign() {
        return this.sign;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getCPCode() {
        return this.cPCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVersionName() {
        return this.versionName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAppKey() {
        return this.appKey;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVersionSDK() {
        return this.versionSDK;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getClientIP() {
        return this.clientIP;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getClientOS() {
        return this.clientOS;
    }

    public final DataChargeToGamePostAPI copy(String versionCode, String versionBuild, String versionName, String packageName, String url, String appKey, String versionSDK, String clientIP, String clientOS, String time, String packageID, String transactionID, String orderIDIAP, String purchaseToken, String productID, String otherData, String useKul, String signatureIAP, String dataReceipt, String orderID, String serverID, String accessToken, String deviceID, String sign, String cPCode) {
        Intrinsics.checkNotNullParameter(versionCode, "versionCode");
        Intrinsics.checkNotNullParameter(versionBuild, "versionBuild");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(versionSDK, "versionSDK");
        Intrinsics.checkNotNullParameter(clientIP, "clientIP");
        Intrinsics.checkNotNullParameter(clientOS, "clientOS");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(packageID, "packageID");
        Intrinsics.checkNotNullParameter(transactionID, "transactionID");
        Intrinsics.checkNotNullParameter(orderIDIAP, "orderIDIAP");
        Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
        Intrinsics.checkNotNullParameter(productID, "productID");
        Intrinsics.checkNotNullParameter(otherData, "otherData");
        Intrinsics.checkNotNullParameter(useKul, "useKul");
        Intrinsics.checkNotNullParameter(signatureIAP, "signatureIAP");
        Intrinsics.checkNotNullParameter(dataReceipt, "dataReceipt");
        Intrinsics.checkNotNullParameter(orderID, "orderID");
        Intrinsics.checkNotNullParameter(serverID, "serverID");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(deviceID, "deviceID");
        Intrinsics.checkNotNullParameter(sign, "sign");
        Intrinsics.checkNotNullParameter(cPCode, "cPCode");
        return new DataChargeToGamePostAPI(versionCode, versionBuild, versionName, packageName, url, appKey, versionSDK, clientIP, clientOS, time, packageID, transactionID, orderIDIAP, purchaseToken, productID, otherData, useKul, signatureIAP, dataReceipt, orderID, serverID, accessToken, deviceID, sign, cPCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataChargeToGamePostAPI)) {
            return false;
        }
        DataChargeToGamePostAPI dataChargeToGamePostAPI = (DataChargeToGamePostAPI) other;
        return Intrinsics.areEqual(this.versionCode, dataChargeToGamePostAPI.versionCode) && Intrinsics.areEqual(this.versionBuild, dataChargeToGamePostAPI.versionBuild) && Intrinsics.areEqual(this.versionName, dataChargeToGamePostAPI.versionName) && Intrinsics.areEqual(this.packageName, dataChargeToGamePostAPI.packageName) && Intrinsics.areEqual(this.url, dataChargeToGamePostAPI.url) && Intrinsics.areEqual(this.appKey, dataChargeToGamePostAPI.appKey) && Intrinsics.areEqual(this.versionSDK, dataChargeToGamePostAPI.versionSDK) && Intrinsics.areEqual(this.clientIP, dataChargeToGamePostAPI.clientIP) && Intrinsics.areEqual(this.clientOS, dataChargeToGamePostAPI.clientOS) && Intrinsics.areEqual(this.time, dataChargeToGamePostAPI.time) && Intrinsics.areEqual(this.packageID, dataChargeToGamePostAPI.packageID) && Intrinsics.areEqual(this.transactionID, dataChargeToGamePostAPI.transactionID) && Intrinsics.areEqual(this.orderIDIAP, dataChargeToGamePostAPI.orderIDIAP) && Intrinsics.areEqual(this.purchaseToken, dataChargeToGamePostAPI.purchaseToken) && Intrinsics.areEqual(this.productID, dataChargeToGamePostAPI.productID) && Intrinsics.areEqual(this.otherData, dataChargeToGamePostAPI.otherData) && Intrinsics.areEqual(this.useKul, dataChargeToGamePostAPI.useKul) && Intrinsics.areEqual(this.signatureIAP, dataChargeToGamePostAPI.signatureIAP) && Intrinsics.areEqual(this.dataReceipt, dataChargeToGamePostAPI.dataReceipt) && Intrinsics.areEqual(this.orderID, dataChargeToGamePostAPI.orderID) && Intrinsics.areEqual(this.serverID, dataChargeToGamePostAPI.serverID) && Intrinsics.areEqual(this.accessToken, dataChargeToGamePostAPI.accessToken) && Intrinsics.areEqual(this.deviceID, dataChargeToGamePostAPI.deviceID) && Intrinsics.areEqual(this.sign, dataChargeToGamePostAPI.sign) && Intrinsics.areEqual(this.cPCode, dataChargeToGamePostAPI.cPCode);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((this.versionCode.hashCode() * 31) + this.versionBuild.hashCode()) * 31) + this.versionName.hashCode()) * 31) + this.packageName.hashCode()) * 31) + this.url.hashCode()) * 31) + this.appKey.hashCode()) * 31) + this.versionSDK.hashCode()) * 31) + this.clientIP.hashCode()) * 31) + this.clientOS.hashCode()) * 31) + this.time.hashCode()) * 31) + this.packageID.hashCode()) * 31) + this.transactionID.hashCode()) * 31) + this.orderIDIAP.hashCode()) * 31) + this.purchaseToken.hashCode()) * 31) + this.productID.hashCode()) * 31) + this.otherData.hashCode()) * 31) + this.useKul.hashCode()) * 31) + this.signatureIAP.hashCode()) * 31) + this.dataReceipt.hashCode()) * 31) + this.orderID.hashCode()) * 31) + this.serverID.hashCode()) * 31) + this.accessToken.hashCode()) * 31) + this.deviceID.hashCode()) * 31) + this.sign.hashCode()) * 31) + this.cPCode.hashCode();
    }

    public String toString() {
        return "DataChargeToGamePostAPI(versionCode=" + this.versionCode + ", versionBuild=" + this.versionBuild + ", versionName=" + this.versionName + ", packageName=" + this.packageName + ", url=" + this.url + ", appKey=" + this.appKey + ", versionSDK=" + this.versionSDK + ", clientIP=" + this.clientIP + ", clientOS=" + this.clientOS + ", time=" + this.time + ", packageID=" + this.packageID + ", transactionID=" + this.transactionID + ", orderIDIAP=" + this.orderIDIAP + ", purchaseToken=" + this.purchaseToken + ", productID=" + this.productID + ", otherData=" + this.otherData + ", useKul=" + this.useKul + ", signatureIAP=" + this.signatureIAP + ", dataReceipt=" + this.dataReceipt + ", orderID=" + this.orderID + ", serverID=" + this.serverID + ", accessToken=" + this.accessToken + ", deviceID=" + this.deviceID + ", sign=" + this.sign + ", cPCode=" + this.cPCode + ")";
    }

    public DataChargeToGamePostAPI(String versionCode, String versionBuild, String versionName, String packageName, String url, String appKey, String versionSDK, String clientIP, String clientOS, String time, String packageID, String transactionID, String orderIDIAP, String purchaseToken, String productID, String otherData, String useKul, String signatureIAP, String dataReceipt, String orderID, String serverID, String accessToken, String deviceID, String sign, String cPCode) {
        Intrinsics.checkNotNullParameter(versionCode, "versionCode");
        Intrinsics.checkNotNullParameter(versionBuild, "versionBuild");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(versionSDK, "versionSDK");
        Intrinsics.checkNotNullParameter(clientIP, "clientIP");
        Intrinsics.checkNotNullParameter(clientOS, "clientOS");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(packageID, "packageID");
        Intrinsics.checkNotNullParameter(transactionID, "transactionID");
        Intrinsics.checkNotNullParameter(orderIDIAP, "orderIDIAP");
        Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
        Intrinsics.checkNotNullParameter(productID, "productID");
        Intrinsics.checkNotNullParameter(otherData, "otherData");
        Intrinsics.checkNotNullParameter(useKul, "useKul");
        Intrinsics.checkNotNullParameter(signatureIAP, "signatureIAP");
        Intrinsics.checkNotNullParameter(dataReceipt, "dataReceipt");
        Intrinsics.checkNotNullParameter(orderID, "orderID");
        Intrinsics.checkNotNullParameter(serverID, "serverID");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(deviceID, "deviceID");
        Intrinsics.checkNotNullParameter(sign, "sign");
        Intrinsics.checkNotNullParameter(cPCode, "cPCode");
        this.versionCode = versionCode;
        this.versionBuild = versionBuild;
        this.versionName = versionName;
        this.packageName = packageName;
        this.url = url;
        this.appKey = appKey;
        this.versionSDK = versionSDK;
        this.clientIP = clientIP;
        this.clientOS = clientOS;
        this.time = time;
        this.packageID = packageID;
        this.transactionID = transactionID;
        this.orderIDIAP = orderIDIAP;
        this.purchaseToken = purchaseToken;
        this.productID = productID;
        this.otherData = otherData;
        this.useKul = useKul;
        this.signatureIAP = signatureIAP;
        this.dataReceipt = dataReceipt;
        this.orderID = orderID;
        this.serverID = serverID;
        this.accessToken = accessToken;
        this.deviceID = deviceID;
        this.sign = sign;
        this.cPCode = cPCode;
    }

    public /* synthetic */ DataChargeToGamePostAPI(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? "" : str8, (i & 256) != 0 ? "" : str9, (i & 512) != 0 ? "" : str10, (i & 1024) != 0 ? "" : str11, (i & 2048) != 0 ? "" : str12, (i & 4096) != 0 ? "" : str13, (i & 8192) != 0 ? "" : str14, (i & 16384) != 0 ? "" : str15, (i & 32768) != 0 ? "" : str16, (i & 65536) != 0 ? "" : str17, (i & 131072) != 0 ? "" : str18, (i & 262144) != 0 ? "" : str19, (i & 524288) != 0 ? "" : str20, (i & 1048576) != 0 ? "" : str21, (i & 2097152) != 0 ? "" : str22, (i & 4194304) != 0 ? "" : str23, (i & 8388608) != 0 ? "" : str24, (i & 16777216) != 0 ? "" : str25);
    }

    public final String getVersionCode() {
        return this.versionCode;
    }

    public final String getVersionBuild() {
        return this.versionBuild;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getAppKey() {
        return this.appKey;
    }

    public final String getVersionSDK() {
        return this.versionSDK;
    }

    public final String getClientIP() {
        return this.clientIP;
    }

    public final String getClientOS() {
        return this.clientOS;
    }

    public final String getTime() {
        return this.time;
    }

    public final String getPackageID() {
        return this.packageID;
    }

    public final String getTransactionID() {
        return this.transactionID;
    }

    public final String getOrderIDIAP() {
        return this.orderIDIAP;
    }

    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    public final String getProductID() {
        return this.productID;
    }

    public final String getOtherData() {
        return this.otherData;
    }

    public final String getUseKul() {
        return this.useKul;
    }

    public final String getSignatureIAP() {
        return this.signatureIAP;
    }

    public final String getDataReceipt() {
        return this.dataReceipt;
    }

    public final String getOrderID() {
        return this.orderID;
    }

    public final String getServerID() {
        return this.serverID;
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getDeviceID() {
        return this.deviceID;
    }

    public final String getSign() {
        return this.sign;
    }

    public final String getCPCode() {
        return this.cPCode;
    }
}
