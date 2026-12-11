package online.cmn.sdk.data.network.utils_network;

import androidx.exifinterface.media.ExifInterface;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.data.network.utils_network.BaseApiResponse;

/* JADX INFO: compiled from: Resource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \"*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0002\"#B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\u0014JH\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÖ\u0003J\t\u0010 \u001a\u00020\u0005HÖ\u0001J\t\u0010!\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0015\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006$"}, d2 = {"Lonline/cmn/sdk/data/network/utils_network/Resource;", ExifInterface.GPS_DIRECTION_TRUE, "Lonline/cmn/sdk/data/network/utils_network/BaseApiResponse;", "", "status", "", "message", "", "code", "errorType", "data", "<init>", "(ILjava/lang/String;IILonline/cmn/sdk/data/network/utils_network/BaseApiResponse;)V", "getStatus", "()I", "getMessage", "()Ljava/lang/String;", "getCode", "getErrorType", "getData", "()Lonline/cmn/sdk/data/network/utils_network/BaseApiResponse;", "Lonline/cmn/sdk/data/network/utils_network/BaseApiResponse;", "component1", "component2", "component3", "component4", "component5", "copy", "(ILjava/lang/String;IILonline/cmn/sdk/data/network/utils_network/BaseApiResponse;)Lonline/cmn/sdk/data/network/utils_network/Resource;", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "Status", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Resource<T extends BaseApiResponse> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int ERROR = 92;
    public static final int LOADING = 91;
    public static final int SUCCESS = 90;
    private final int code;
    private final T data;
    private final int errorType;
    private final String message;
    private final int status;

    /* JADX INFO: compiled from: Resource.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lonline/cmn/sdk/data/network/utils_network/Resource$Status;", "", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface Status {
    }

    public Resource() {
        this(0, null, 0, 0, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Resource copy$default(Resource resource, int i, String str, int i2, int i3, BaseApiResponse baseApiResponse, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = resource.status;
        }
        if ((i4 & 2) != 0) {
            str = resource.message;
        }
        String str2 = str;
        if ((i4 & 4) != 0) {
            i2 = resource.code;
        }
        int i5 = i2;
        if ((i4 & 8) != 0) {
            i3 = resource.errorType;
        }
        int i6 = i3;
        if ((i4 & 16) != 0) {
            baseApiResponse = resource.data;
        }
        return resource.copy(i, str2, i5, i6, baseApiResponse);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getErrorType() {
        return this.errorType;
    }

    public final T component5() {
        return this.data;
    }

    public final Resource<T> copy(int status, String message, int code, int errorType, T data) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new Resource<>(status, message, code, errorType, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Resource)) {
            return false;
        }
        Resource resource = (Resource) other;
        return this.status == resource.status && Intrinsics.areEqual(this.message, resource.message) && this.code == resource.code && this.errorType == resource.errorType && Intrinsics.areEqual(this.data, resource.data);
    }

    public int hashCode() {
        int iHashCode = ((((((this.status * 31) + this.message.hashCode()) * 31) + this.code) * 31) + this.errorType) * 31;
        T t = this.data;
        return iHashCode + (t == null ? 0 : t.hashCode());
    }

    public String toString() {
        return "Resource(status=" + this.status + ", message=" + this.message + ", code=" + this.code + ", errorType=" + this.errorType + ", data=" + this.data + ")";
    }

    public Resource(int i, String message, int i2, int i3, T t) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.status = i;
        this.message = message;
        this.code = i2;
        this.errorType = i3;
        this.data = t;
    }

    public final int getStatus() {
        return this.status;
    }

    public /* synthetic */ Resource(int i, String str, int i2, int i3, BaseApiResponse baseApiResponse, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? "" : str, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) == 0 ? i3 : 0, (i4 & 16) != 0 ? null : baseApiResponse);
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getCode() {
        return this.code;
    }

    public final int getErrorType() {
        return this.errorType;
    }

    public final T getData() {
        return this.data;
    }

    /* JADX INFO: compiled from: Resource.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0001\u0010\n*\u00020\u000bJ4\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0001\u0010\n*\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u0010J/\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0001\u0010\n*\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u0001H\n2\b\b\u0002\u0010\u000e\u001a\u00020\u0005¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lonline/cmn/sdk/data/network/utils_network/Resource$Companion;", "", "<init>", "()V", "SUCCESS", "", "LOADING", "ERROR", "loading", "Lonline/cmn/sdk/data/network/utils_network/Resource;", ExifInterface.GPS_DIRECTION_TRUE, "Lonline/cmn/sdk/data/network/utils_network/BaseApiResponse;", "error", "errorType", "code", "message", "", "success", "data", "(Lonline/cmn/sdk/data/network/utils_network/BaseApiResponse;I)Lonline/cmn/sdk/data/network/utils_network/Resource;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final <T extends BaseApiResponse> Resource<T> loading() {
            return new Resource<>(91, null, 0, 0, null, 30, null);
        }

        public static /* synthetic */ Resource error$default(Companion companion, int i, int i2, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = 0;
            }
            if ((i3 & 4) != 0) {
                str = "";
            }
            return companion.error(i, i2, str);
        }

        public final <T extends BaseApiResponse> Resource<T> error(int errorType, int code, String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new Resource<>(92, message, code, errorType, null, 16, null);
        }

        public static /* synthetic */ Resource success$default(Companion companion, BaseApiResponse baseApiResponse, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return companion.success(baseApiResponse, i);
        }

        public final <T extends BaseApiResponse> Resource<T> success(T data, int code) {
            return new Resource<>(90, null, code, 0, data, 10, null);
        }
    }
}
