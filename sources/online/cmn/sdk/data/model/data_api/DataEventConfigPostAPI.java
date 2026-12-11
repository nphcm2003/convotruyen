package online.cmn.sdk.data.model.data_api;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataEventConfigPostAPI.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lonline/cmn/sdk/data/model/data_api/DataEventConfigPostAPI;", "", "appKey", "", "deviceID", "clientOS", "accessToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppKey", "()Ljava/lang/String;", "getDeviceID", "getClientOS", "getAccessToken", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DataEventConfigPostAPI {
    private final String accessToken;
    private final String appKey;
    private final String clientOS;
    private final String deviceID;

    public DataEventConfigPostAPI() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ DataEventConfigPostAPI copy$default(DataEventConfigPostAPI dataEventConfigPostAPI, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dataEventConfigPostAPI.appKey;
        }
        if ((i & 2) != 0) {
            str2 = dataEventConfigPostAPI.deviceID;
        }
        if ((i & 4) != 0) {
            str3 = dataEventConfigPostAPI.clientOS;
        }
        if ((i & 8) != 0) {
            str4 = dataEventConfigPostAPI.accessToken;
        }
        return dataEventConfigPostAPI.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppKey() {
        return this.appKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceID() {
        return this.deviceID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getClientOS() {
        return this.clientOS;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    public final DataEventConfigPostAPI copy(String appKey, String deviceID, String clientOS, String accessToken) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(deviceID, "deviceID");
        Intrinsics.checkNotNullParameter(clientOS, "clientOS");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        return new DataEventConfigPostAPI(appKey, deviceID, clientOS, accessToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataEventConfigPostAPI)) {
            return false;
        }
        DataEventConfigPostAPI dataEventConfigPostAPI = (DataEventConfigPostAPI) other;
        return Intrinsics.areEqual(this.appKey, dataEventConfigPostAPI.appKey) && Intrinsics.areEqual(this.deviceID, dataEventConfigPostAPI.deviceID) && Intrinsics.areEqual(this.clientOS, dataEventConfigPostAPI.clientOS) && Intrinsics.areEqual(this.accessToken, dataEventConfigPostAPI.accessToken);
    }

    public int hashCode() {
        return (((((this.appKey.hashCode() * 31) + this.deviceID.hashCode()) * 31) + this.clientOS.hashCode()) * 31) + this.accessToken.hashCode();
    }

    public String toString() {
        return "DataEventConfigPostAPI(appKey=" + this.appKey + ", deviceID=" + this.deviceID + ", clientOS=" + this.clientOS + ", accessToken=" + this.accessToken + ")";
    }

    public DataEventConfigPostAPI(String appKey, String deviceID, String clientOS, String accessToken) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(deviceID, "deviceID");
        Intrinsics.checkNotNullParameter(clientOS, "clientOS");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        this.appKey = appKey;
        this.deviceID = deviceID;
        this.clientOS = clientOS;
        this.accessToken = accessToken;
    }

    public /* synthetic */ DataEventConfigPostAPI(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
    }

    public final String getAppKey() {
        return this.appKey;
    }

    public final String getDeviceID() {
        return this.deviceID;
    }

    public final String getClientOS() {
        return this.clientOS;
    }

    public final String getAccessToken() {
        return this.accessToken;
    }
}
