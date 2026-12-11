package online.cmn.sdk.data.model.data_api;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.onesignal.session.internal.influence.impl.InfluenceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataLogRolePostAPI.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003Jm\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006+"}, d2 = {"Lonline/cmn/sdk/data/model/data_api/DataLogRolePostAPI;", "", "url", "", "appKey", "userID", "roleID", "roleName", "serverID", "clientOS", "deviceID", InfluenceConstants.TIME, "sign", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getAppKey", "getUserID", "getRoleID", "getRoleName", "getServerID", "getClientOS", "getDeviceID", "getTime", "getSign", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DataLogRolePostAPI {
    private final String appKey;
    private final String clientOS;
    private final String deviceID;
    private final String roleID;
    private final String roleName;
    private final String serverID;
    private final String sign;
    private final String time;
    private final String url;
    private final String userID;

    public DataLogRolePostAPI() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSign() {
        return this.sign;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppKey() {
        return this.appKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUserID() {
        return this.userID;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRoleID() {
        return this.roleID;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRoleName() {
        return this.roleName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getServerID() {
        return this.serverID;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getClientOS() {
        return this.clientOS;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDeviceID() {
        return this.deviceID;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    public final DataLogRolePostAPI copy(String url, String appKey, String userID, String roleID, String roleName, String serverID, String clientOS, String deviceID, String time, String sign) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(userID, "userID");
        Intrinsics.checkNotNullParameter(roleID, "roleID");
        Intrinsics.checkNotNullParameter(roleName, "roleName");
        Intrinsics.checkNotNullParameter(serverID, "serverID");
        Intrinsics.checkNotNullParameter(clientOS, "clientOS");
        Intrinsics.checkNotNullParameter(deviceID, "deviceID");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(sign, "sign");
        return new DataLogRolePostAPI(url, appKey, userID, roleID, roleName, serverID, clientOS, deviceID, time, sign);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataLogRolePostAPI)) {
            return false;
        }
        DataLogRolePostAPI dataLogRolePostAPI = (DataLogRolePostAPI) other;
        return Intrinsics.areEqual(this.url, dataLogRolePostAPI.url) && Intrinsics.areEqual(this.appKey, dataLogRolePostAPI.appKey) && Intrinsics.areEqual(this.userID, dataLogRolePostAPI.userID) && Intrinsics.areEqual(this.roleID, dataLogRolePostAPI.roleID) && Intrinsics.areEqual(this.roleName, dataLogRolePostAPI.roleName) && Intrinsics.areEqual(this.serverID, dataLogRolePostAPI.serverID) && Intrinsics.areEqual(this.clientOS, dataLogRolePostAPI.clientOS) && Intrinsics.areEqual(this.deviceID, dataLogRolePostAPI.deviceID) && Intrinsics.areEqual(this.time, dataLogRolePostAPI.time) && Intrinsics.areEqual(this.sign, dataLogRolePostAPI.sign);
    }

    public int hashCode() {
        return (((((((((((((((((this.url.hashCode() * 31) + this.appKey.hashCode()) * 31) + this.userID.hashCode()) * 31) + this.roleID.hashCode()) * 31) + this.roleName.hashCode()) * 31) + this.serverID.hashCode()) * 31) + this.clientOS.hashCode()) * 31) + this.deviceID.hashCode()) * 31) + this.time.hashCode()) * 31) + this.sign.hashCode();
    }

    public String toString() {
        return "DataLogRolePostAPI(url=" + this.url + ", appKey=" + this.appKey + ", userID=" + this.userID + ", roleID=" + this.roleID + ", roleName=" + this.roleName + ", serverID=" + this.serverID + ", clientOS=" + this.clientOS + ", deviceID=" + this.deviceID + ", time=" + this.time + ", sign=" + this.sign + ")";
    }

    public DataLogRolePostAPI(String url, String appKey, String userID, String roleID, String roleName, String serverID, String clientOS, String deviceID, String time, String sign) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(userID, "userID");
        Intrinsics.checkNotNullParameter(roleID, "roleID");
        Intrinsics.checkNotNullParameter(roleName, "roleName");
        Intrinsics.checkNotNullParameter(serverID, "serverID");
        Intrinsics.checkNotNullParameter(clientOS, "clientOS");
        Intrinsics.checkNotNullParameter(deviceID, "deviceID");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(sign, "sign");
        this.url = url;
        this.appKey = appKey;
        this.userID = userID;
        this.roleID = roleID;
        this.roleName = roleName;
        this.serverID = serverID;
        this.clientOS = clientOS;
        this.deviceID = deviceID;
        this.time = time;
        this.sign = sign;
    }

    public /* synthetic */ DataLogRolePostAPI(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? "" : str8, (i & 256) != 0 ? "" : str9, (i & 512) == 0 ? str10 : "");
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getAppKey() {
        return this.appKey;
    }

    public final String getUserID() {
        return this.userID;
    }

    public final String getRoleID() {
        return this.roleID;
    }

    public final String getRoleName() {
        return this.roleName;
    }

    public final String getServerID() {
        return this.serverID;
    }

    public final String getClientOS() {
        return this.clientOS;
    }

    public final String getDeviceID() {
        return this.deviceID;
    }

    public final String getTime() {
        return this.time;
    }

    public final String getSign() {
        return this.sign;
    }
}
