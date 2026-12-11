package online.cmn.sdk.data.model.data_api;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.onesignal.session.internal.influence.impl.InfluenceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataLoginGooglePostAPI.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b.\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u0095\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u00067"}, d2 = {"Lonline/cmn/sdk/data/model/data_api/DataLoginGooglePostAPI;", "", "versionCode", "", "versionBuild", "versionName", "packageName", "url", "appKey", "googleID", "googleTokenID", "deviceID", "clientIP", "clientOS", InfluenceConstants.TIME, "sign", "cPCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVersionCode", "()Ljava/lang/String;", "getVersionBuild", "getVersionName", "getPackageName", "getUrl", "getAppKey", "getGoogleID", "getGoogleTokenID", "getDeviceID", "getClientIP", "getClientOS", "getTime", "getSign", "getCPCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DataLoginGooglePostAPI {
    private final String appKey;
    private final String cPCode;
    private final String clientIP;
    private final String clientOS;
    private final String deviceID;
    private final String googleID;
    private final String googleTokenID;
    private final String packageName;
    private final String sign;
    private final String time;
    private final String url;
    private final String versionBuild;
    private final String versionCode;
    private final String versionName;

    public DataLoginGooglePostAPI() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersionCode() {
        return this.versionCode;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getClientIP() {
        return this.clientIP;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getClientOS() {
        return this.clientOS;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSign() {
        return this.sign;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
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
    public final String getGoogleID() {
        return this.googleID;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getGoogleTokenID() {
        return this.googleTokenID;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDeviceID() {
        return this.deviceID;
    }

    public final DataLoginGooglePostAPI copy(String versionCode, String versionBuild, String versionName, String packageName, String url, String appKey, String googleID, String googleTokenID, String deviceID, String clientIP, String clientOS, String time, String sign, String cPCode) {
        Intrinsics.checkNotNullParameter(versionCode, "versionCode");
        Intrinsics.checkNotNullParameter(versionBuild, "versionBuild");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(googleID, "googleID");
        Intrinsics.checkNotNullParameter(googleTokenID, "googleTokenID");
        Intrinsics.checkNotNullParameter(deviceID, "deviceID");
        Intrinsics.checkNotNullParameter(clientIP, "clientIP");
        Intrinsics.checkNotNullParameter(clientOS, "clientOS");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(sign, "sign");
        Intrinsics.checkNotNullParameter(cPCode, "cPCode");
        return new DataLoginGooglePostAPI(versionCode, versionBuild, versionName, packageName, url, appKey, googleID, googleTokenID, deviceID, clientIP, clientOS, time, sign, cPCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataLoginGooglePostAPI)) {
            return false;
        }
        DataLoginGooglePostAPI dataLoginGooglePostAPI = (DataLoginGooglePostAPI) other;
        return Intrinsics.areEqual(this.versionCode, dataLoginGooglePostAPI.versionCode) && Intrinsics.areEqual(this.versionBuild, dataLoginGooglePostAPI.versionBuild) && Intrinsics.areEqual(this.versionName, dataLoginGooglePostAPI.versionName) && Intrinsics.areEqual(this.packageName, dataLoginGooglePostAPI.packageName) && Intrinsics.areEqual(this.url, dataLoginGooglePostAPI.url) && Intrinsics.areEqual(this.appKey, dataLoginGooglePostAPI.appKey) && Intrinsics.areEqual(this.googleID, dataLoginGooglePostAPI.googleID) && Intrinsics.areEqual(this.googleTokenID, dataLoginGooglePostAPI.googleTokenID) && Intrinsics.areEqual(this.deviceID, dataLoginGooglePostAPI.deviceID) && Intrinsics.areEqual(this.clientIP, dataLoginGooglePostAPI.clientIP) && Intrinsics.areEqual(this.clientOS, dataLoginGooglePostAPI.clientOS) && Intrinsics.areEqual(this.time, dataLoginGooglePostAPI.time) && Intrinsics.areEqual(this.sign, dataLoginGooglePostAPI.sign) && Intrinsics.areEqual(this.cPCode, dataLoginGooglePostAPI.cPCode);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.versionCode.hashCode() * 31) + this.versionBuild.hashCode()) * 31) + this.versionName.hashCode()) * 31) + this.packageName.hashCode()) * 31) + this.url.hashCode()) * 31) + this.appKey.hashCode()) * 31) + this.googleID.hashCode()) * 31) + this.googleTokenID.hashCode()) * 31) + this.deviceID.hashCode()) * 31) + this.clientIP.hashCode()) * 31) + this.clientOS.hashCode()) * 31) + this.time.hashCode()) * 31) + this.sign.hashCode()) * 31) + this.cPCode.hashCode();
    }

    public String toString() {
        return "DataLoginGooglePostAPI(versionCode=" + this.versionCode + ", versionBuild=" + this.versionBuild + ", versionName=" + this.versionName + ", packageName=" + this.packageName + ", url=" + this.url + ", appKey=" + this.appKey + ", googleID=" + this.googleID + ", googleTokenID=" + this.googleTokenID + ", deviceID=" + this.deviceID + ", clientIP=" + this.clientIP + ", clientOS=" + this.clientOS + ", time=" + this.time + ", sign=" + this.sign + ", cPCode=" + this.cPCode + ")";
    }

    public DataLoginGooglePostAPI(String versionCode, String versionBuild, String versionName, String packageName, String url, String appKey, String googleID, String googleTokenID, String deviceID, String clientIP, String clientOS, String time, String sign, String cPCode) {
        Intrinsics.checkNotNullParameter(versionCode, "versionCode");
        Intrinsics.checkNotNullParameter(versionBuild, "versionBuild");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(googleID, "googleID");
        Intrinsics.checkNotNullParameter(googleTokenID, "googleTokenID");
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
        this.googleID = googleID;
        this.googleTokenID = googleTokenID;
        this.deviceID = deviceID;
        this.clientIP = clientIP;
        this.clientOS = clientOS;
        this.time = time;
        this.sign = sign;
        this.cPCode = cPCode;
    }

    public /* synthetic */ DataLoginGooglePostAPI(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? "" : str8, (i & 256) != 0 ? "" : str9, (i & 512) != 0 ? "" : str10, (i & 1024) != 0 ? "" : str11, (i & 2048) != 0 ? "" : str12, (i & 4096) != 0 ? "" : str13, (i & 8192) == 0 ? str14 : "");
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

    public final String getGoogleID() {
        return this.googleID;
    }

    public final String getGoogleTokenID() {
        return this.googleTokenID;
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
