package online.cmn.sdk.data.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.integrity.IntegrityManager;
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

/* JADX INFO: compiled from: UserModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 U2\u00020\u0001:\u0002TUB\u008b\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013B\u009b\u0001\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0012\u0010\u0017J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u000fHÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\u008d\u0001\u0010F\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u0010G\u001a\u00020H2\b\u0010I\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010J\u001a\u00020\u000fHÖ\u0001J\t\u0010K\u001a\u00020\u0003HÖ\u0001J%\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020\u00002\u0006\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020RH\u0001¢\u0006\u0002\bSR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u001bR\u001c\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0019\u001a\u0004\b#\u0010\u001bR\u001c\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u001bR\u001c\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b&\u0010\u0019\u001a\u0004\b'\u0010\u001bR&\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b(\u0010\u0019\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b-\u0010\u0019\u001a\u0004\b.\u0010\u001bR\u001c\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b/\u0010\u0019\u001a\u0004\b0\u0010\u001bR\u001c\u0010\u000e\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b1\u0010\u0019\u001a\u0004\b\u000e\u00102R$\u0010\u0010\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b3\u0010\u0019\u001a\u0004\b4\u0010\u001b\"\u0004\b5\u00106R\u001c\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b7\u0010\u0019\u001a\u0004\b8\u0010\u001b¨\u0006V"}, d2 = {"Lonline/cmn/sdk/data/model/UserModel;", "", "accessToken", "", "userId", "userName", "displayName", "avatar", "email", "primaryMobile", "verifyPhoneData", "Lonline/cmn/sdk/data/model/DataVerifyModel;", IntegrityManager.INTEGRITY_TYPE_ADDRESS, "fbId", "isSyn", "", "linkWeb", "dataWeb", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lonline/cmn/sdk/data/model/DataVerifyModel;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lonline/cmn/sdk/data/model/DataVerifyModel;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAccessToken$annotations", "()V", "getAccessToken", "()Ljava/lang/String;", "getUserId$annotations", "getUserId", "getUserName$annotations", "getUserName", "getDisplayName$annotations", "getDisplayName", "getAvatar$annotations", "getAvatar", "getEmail$annotations", "getEmail", "getPrimaryMobile$annotations", "getPrimaryMobile", "getVerifyPhoneData$annotations", "getVerifyPhoneData", "()Lonline/cmn/sdk/data/model/DataVerifyModel;", "setVerifyPhoneData", "(Lonline/cmn/sdk/data/model/DataVerifyModel;)V", "getAddress$annotations", "getAddress", "getFbId$annotations", "getFbId", "isSyn$annotations", "()I", "getLinkWeb$annotations", "getLinkWeb", "setLinkWeb", "(Ljava/lang/String;)V", "getDataWeb$annotations", "getDataWeb", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$sdk_release", "$serializer", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
public final /* data */ class UserModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String accessToken;
    private final String address;
    private final String avatar;
    private final String dataWeb;
    private final String displayName;
    private final String email;
    private final String fbId;
    private final int isSyn;
    private String linkWeb;
    private final String primaryMobile;
    private final String userId;
    private final String userName;
    private DataVerifyModel verifyPhoneData;

    public UserModel() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DataVerifyModel) null, (String) null, (String) null, 0, (String) null, (String) null, 8191, (DefaultConstructorMarker) null);
    }

    @SerialName("AccessToken")
    public static /* synthetic */ void getAccessToken$annotations() {
    }

    @SerialName("Address")
    public static /* synthetic */ void getAddress$annotations() {
    }

    @SerialName("Avatar")
    public static /* synthetic */ void getAvatar$annotations() {
    }

    @SerialName("dataWeb")
    public static /* synthetic */ void getDataWeb$annotations() {
    }

    @SerialName("DisplayName")
    public static /* synthetic */ void getDisplayName$annotations() {
    }

    @SerialName("Email")
    public static /* synthetic */ void getEmail$annotations() {
    }

    @SerialName("FBID")
    public static /* synthetic */ void getFbId$annotations() {
    }

    @SerialName("linkWeb")
    public static /* synthetic */ void getLinkWeb$annotations() {
    }

    @SerialName("PrimaryMobile")
    public static /* synthetic */ void getPrimaryMobile$annotations() {
    }

    @SerialName("UserID")
    public static /* synthetic */ void getUserId$annotations() {
    }

    @SerialName("UserName")
    public static /* synthetic */ void getUserName$annotations() {
    }

    @SerialName("VerifyPhoneData")
    public static /* synthetic */ void getVerifyPhoneData$annotations() {
    }

    @SerialName("isSyn")
    public static /* synthetic */ void isSyn$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getFbId() {
        return this.fbId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getIsSyn() {
        return this.isSyn;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getLinkWeb() {
        return this.linkWeb;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getDataWeb() {
        return this.dataWeb;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPrimaryMobile() {
        return this.primaryMobile;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final DataVerifyModel getVerifyPhoneData() {
        return this.verifyPhoneData;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    public final UserModel copy(String accessToken, String userId, String userName, String displayName, String avatar, String email, String primaryMobile, DataVerifyModel verifyPhoneData, String address, String fbId, int isSyn, String linkWeb, String dataWeb) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(primaryMobile, "primaryMobile");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(fbId, "fbId");
        Intrinsics.checkNotNullParameter(linkWeb, "linkWeb");
        Intrinsics.checkNotNullParameter(dataWeb, "dataWeb");
        return new UserModel(accessToken, userId, userName, displayName, avatar, email, primaryMobile, verifyPhoneData, address, fbId, isSyn, linkWeb, dataWeb);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserModel)) {
            return false;
        }
        UserModel userModel = (UserModel) other;
        return Intrinsics.areEqual(this.accessToken, userModel.accessToken) && Intrinsics.areEqual(this.userId, userModel.userId) && Intrinsics.areEqual(this.userName, userModel.userName) && Intrinsics.areEqual(this.displayName, userModel.displayName) && Intrinsics.areEqual(this.avatar, userModel.avatar) && Intrinsics.areEqual(this.email, userModel.email) && Intrinsics.areEqual(this.primaryMobile, userModel.primaryMobile) && Intrinsics.areEqual(this.verifyPhoneData, userModel.verifyPhoneData) && Intrinsics.areEqual(this.address, userModel.address) && Intrinsics.areEqual(this.fbId, userModel.fbId) && this.isSyn == userModel.isSyn && Intrinsics.areEqual(this.linkWeb, userModel.linkWeb) && Intrinsics.areEqual(this.dataWeb, userModel.dataWeb);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.accessToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.userName.hashCode()) * 31) + this.displayName.hashCode()) * 31) + this.avatar.hashCode()) * 31) + this.email.hashCode()) * 31) + this.primaryMobile.hashCode()) * 31;
        DataVerifyModel dataVerifyModel = this.verifyPhoneData;
        return ((((((((((iHashCode + (dataVerifyModel == null ? 0 : dataVerifyModel.hashCode())) * 31) + this.address.hashCode()) * 31) + this.fbId.hashCode()) * 31) + this.isSyn) * 31) + this.linkWeb.hashCode()) * 31) + this.dataWeb.hashCode();
    }

    public String toString() {
        return "UserModel(accessToken=" + this.accessToken + ", userId=" + this.userId + ", userName=" + this.userName + ", displayName=" + this.displayName + ", avatar=" + this.avatar + ", email=" + this.email + ", primaryMobile=" + this.primaryMobile + ", verifyPhoneData=" + this.verifyPhoneData + ", address=" + this.address + ", fbId=" + this.fbId + ", isSyn=" + this.isSyn + ", linkWeb=" + this.linkWeb + ", dataWeb=" + this.dataWeb + ")";
    }

    /* JADX INFO: compiled from: UserModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lonline/cmn/sdk/data/model/UserModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lonline/cmn/sdk/data/model/UserModel;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<UserModel> serializer() {
            return UserModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ UserModel(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, DataVerifyModel dataVerifyModel, String str8, String str9, int i2, String str10, String str11, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.accessToken = "";
        } else {
            this.accessToken = str;
        }
        if ((i & 2) == 0) {
            this.userId = "";
        } else {
            this.userId = str2;
        }
        if ((i & 4) == 0) {
            this.userName = "";
        } else {
            this.userName = str3;
        }
        if ((i & 8) == 0) {
            this.displayName = "";
        } else {
            this.displayName = str4;
        }
        if ((i & 16) == 0) {
            this.avatar = "";
        } else {
            this.avatar = str5;
        }
        if ((i & 32) == 0) {
            this.email = "";
        } else {
            this.email = str6;
        }
        if ((i & 64) == 0) {
            this.primaryMobile = "";
        } else {
            this.primaryMobile = str7;
        }
        this.verifyPhoneData = (i & 128) == 0 ? null : dataVerifyModel;
        if ((i & 256) == 0) {
            this.address = "";
        } else {
            this.address = str8;
        }
        if ((i & 512) == 0) {
            this.fbId = "";
        } else {
            this.fbId = str9;
        }
        this.isSyn = (i & 1024) == 0 ? 0 : i2;
        if ((i & 2048) == 0) {
            this.linkWeb = "";
        } else {
            this.linkWeb = str10;
        }
        if ((i & 4096) == 0) {
            this.dataWeb = "";
        } else {
            this.dataWeb = str11;
        }
    }

    public UserModel(String accessToken, String userId, String userName, String displayName, String avatar, String email, String primaryMobile, DataVerifyModel dataVerifyModel, String address, String fbId, int i, String linkWeb, String dataWeb) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(primaryMobile, "primaryMobile");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(fbId, "fbId");
        Intrinsics.checkNotNullParameter(linkWeb, "linkWeb");
        Intrinsics.checkNotNullParameter(dataWeb, "dataWeb");
        this.accessToken = accessToken;
        this.userId = userId;
        this.userName = userName;
        this.displayName = displayName;
        this.avatar = avatar;
        this.email = email;
        this.primaryMobile = primaryMobile;
        this.verifyPhoneData = dataVerifyModel;
        this.address = address;
        this.fbId = fbId;
        this.isSyn = i;
        this.linkWeb = linkWeb;
        this.dataWeb = dataWeb;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sdk_release(UserModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.accessToken, "")) {
            output.encodeStringElement(serialDesc, 0, self.accessToken);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.userId, "")) {
            output.encodeStringElement(serialDesc, 1, self.userId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.userName, "")) {
            output.encodeStringElement(serialDesc, 2, self.userName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.displayName, "")) {
            output.encodeStringElement(serialDesc, 3, self.displayName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.avatar, "")) {
            output.encodeStringElement(serialDesc, 4, self.avatar);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.email, "")) {
            output.encodeStringElement(serialDesc, 5, self.email);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.primaryMobile, "")) {
            output.encodeStringElement(serialDesc, 6, self.primaryMobile);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.verifyPhoneData != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, DataVerifyModel$$serializer.INSTANCE, self.verifyPhoneData);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.address, "")) {
            output.encodeStringElement(serialDesc, 8, self.address);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || !Intrinsics.areEqual(self.fbId, "")) {
            output.encodeStringElement(serialDesc, 9, self.fbId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.isSyn != 0) {
            output.encodeIntElement(serialDesc, 10, self.isSyn);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || !Intrinsics.areEqual(self.linkWeb, "")) {
            output.encodeStringElement(serialDesc, 11, self.linkWeb);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 12) && Intrinsics.areEqual(self.dataWeb, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 12, self.dataWeb);
    }

    public /* synthetic */ UserModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, DataVerifyModel dataVerifyModel, String str8, String str9, int i, String str10, String str11, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? "" : str7, (i2 & 128) != 0 ? null : dataVerifyModel, (i2 & 256) != 0 ? "" : str8, (i2 & 512) != 0 ? "" : str9, (i2 & 1024) != 0 ? 0 : i, (i2 & 2048) != 0 ? "" : str10, (i2 & 4096) == 0 ? str11 : "");
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getPrimaryMobile() {
        return this.primaryMobile;
    }

    public final DataVerifyModel getVerifyPhoneData() {
        return this.verifyPhoneData;
    }

    public final void setVerifyPhoneData(DataVerifyModel dataVerifyModel) {
        this.verifyPhoneData = dataVerifyModel;
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getFbId() {
        return this.fbId;
    }

    public final int isSyn() {
        return this.isSyn;
    }

    public final String getLinkWeb() {
        return this.linkWeb;
    }

    public final void setLinkWeb(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.linkWeb = str;
    }

    public final String getDataWeb() {
        return this.dataWeb;
    }
}
