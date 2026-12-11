package online.cmn.sdk.data.model.data_api;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.onesignal.session.internal.influence.impl.InfluenceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataLoginQuickDevicePostAPI.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u0081\u0001\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u00061"}, d2 = {"Lonline/cmn/sdk/data/model/data_api/DataLoginQuickDevicePostAPI;", "", "versionCode", "", "versionBuild", "versionName", "packageName", "url", "appKey", "deviceID", "clientIP", "clientOS", InfluenceConstants.TIME, "sign", "cPCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVersionCode", "()Ljava/lang/String;", "getVersionBuild", "getVersionName", "getPackageName", "getUrl", "getAppKey", "getDeviceID", "getClientIP", "getClientOS", "getTime", "getSign", "getCPCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DataLoginQuickDevicePostAPI {
    private final String appKey;
    private final String cPCode;
    private final String clientIP;
    private final String clientOS;
    private final String deviceID;
    private final String packageName;
    private final String sign;
    private final String time;
    private final String url;
    private final String versionBuild;
    private final String versionCode;
    private final String versionName;

    public DataLoginQuickDevicePostAPI() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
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
    public final String getSign() {
        return this.sign;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCPCode() {
        return this.cPCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVersionBuild() {
        return this.versionBuild;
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
    public final String getDeviceID() {
        return this.deviceID;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getClientIP() {
        return this.clientIP;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getClientOS() {
        return this.clientOS;
    }

    public final DataLoginQuickDevicePostAPI copy(String versionCode, String versionBuild, String versionName, String packageName, String url, String appKey, String deviceID, String clientIP, String clientOS, String time, String sign, String cPCode) {
        Intrinsics.checkNotNullParameter(versionCode, "versionCode");
        Intrinsics.checkNotNullParameter(versionBuild, "versionBuild");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(deviceID, "deviceID");
        Intrinsics.checkNotNullParameter(clientIP, "clientIP");
        Intrinsics.checkNotNullParameter(clientOS, "clientOS");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(sign, "sign");
        Intrinsics.checkNotNullParameter(cPCode, "cPCode");
        return new DataLoginQuickDevicePostAPI(versionCode, versionBuild, versionName, packageName, url, appKey, deviceID, clientIP, clientOS, time, sign, cPCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataLoginQuickDevicePostAPI)) {
            return false;
        }
        DataLoginQuickDevicePostAPI dataLoginQuickDevicePostAPI = (DataLoginQuickDevicePostAPI) other;
        return Intrinsics.areEqual(this.versionCode, dataLoginQuickDevicePostAPI.versionCode) && Intrinsics.areEqual(this.versionBuild, dataLoginQuickDevicePostAPI.versionBuild) && Intrinsics.areEqual(this.versionName, dataLoginQuickDevicePostAPI.versionName) && Intrinsics.areEqual(this.packageName, dataLoginQuickDevicePostAPI.packageName) && Intrinsics.areEqual(this.url, dataLoginQuickDevicePostAPI.url) && Intrinsics.areEqual(this.appKey, dataLoginQuickDevicePostAPI.appKey) && Intrinsics.areEqual(this.deviceID, dataLoginQuickDevicePostAPI.deviceID) && Intrinsics.areEqual(this.clientIP, dataLoginQuickDevicePostAPI.clientIP) && Intrinsics.areEqual(this.clientOS, dataLoginQuickDevicePostAPI.clientOS) && Intrinsics.areEqual(this.time, dataLoginQuickDevicePostAPI.time) && Intrinsics.areEqual(this.sign, dataLoginQuickDevicePostAPI.sign) && Intrinsics.areEqual(this.cPCode, dataLoginQuickDevicePostAPI.cPCode);
    }

    public int hashCode() {
        return (((((((((((((((((((((this.versionCode.hashCode() * 31) + this.versionBuild.hashCode()) * 31) + this.versionName.hashCode()) * 31) + this.packageName.hashCode()) * 31) + this.url.hashCode()) * 31) + this.appKey.hashCode()) * 31) + this.deviceID.hashCode()) * 31) + this.clientIP.hashCode()) * 31) + this.clientOS.hashCode()) * 31) + this.time.hashCode()) * 31) + this.sign.hashCode()) * 31) + this.cPCode.hashCode();
    }

    public String toString() {
        return "DataLoginQuickDevicePostAPI(versionCode=" + this.versionCode + ", versionBuild=" + this.versionBuild + ", versionName=" + this.versionName + ", packageName=" + this.packageName + ", url=" + this.url + ", appKey=" + this.appKey + ", deviceID=" + this.deviceID + ", clientIP=" + this.clientIP + ", clientOS=" + this.clientOS + ", time=" + this.time + ", sign=" + this.sign + ", cPCode=" + this.cPCode + ")";
    }

    public DataLoginQuickDevicePostAPI(String versionCode, String versionBuild, String versionName, String packageName, String url, String appKey, String deviceID, String clientIP, String clientOS, String time, String sign, String cPCode) {
        Intrinsics.checkNotNullParameter(versionCode, "versionCode");
        Intrinsics.checkNotNullParameter(versionBuild, "versionBuild");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(deviceID, "deviceID");
        Intrinsics.checkNotNullParameter(clientIP, "clientIP");
        Intrinsics.checkNotNullParameter(clientOS, "clientOS");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(sign, "sign");
        Intrinsics.checkNotNullParameter(cPCode, "cPCode");
        this.versionCode = versionCode;
        this.versionBuild = versionBuild;
        this.versionName = versionName;
        this.packageName = packageName;
        this.url = url;
        this.appKey = appKey;
        this.deviceID = deviceID;
        this.clientIP = clientIP;
        this.clientOS = clientOS;
        this.time = time;
        this.sign = sign;
        this.cPCode = cPCode;
    }

    public /* synthetic */ DataLoginQuickDevicePostAPI(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? "" : str8, (i & 256) != 0 ? "" : str9, (i & 512) != 0 ? "" : str10, (i & 1024) != 0 ? "" : str11, (i & 2048) == 0 ? str12 : "");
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

    public final String getDeviceID() {
        return this.deviceID;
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

    public final String getSign() {
        return this.sign;
    }

    public final String getCPCode() {
        return this.cPCode;
    }
}
