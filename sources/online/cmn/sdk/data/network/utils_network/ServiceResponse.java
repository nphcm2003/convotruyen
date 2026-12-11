package online.cmn.sdk.data.network.utils_network;

import androidx.exifinterface.media.ExifInterface;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: BaseService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 '*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002&'B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005B7\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0004\u0010\rJ\u000e\u0010\u0013\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001b\u001a\u00020\nHÖ\u0001JE\u0010\u001c\u001a\u00020\u001d\"\n\b\u0001\u0010\u0001*\u0004\u0018\u00010\u00192\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u00010\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00010$H\u0001¢\u0006\u0002\b%R\u001e\u0010\u0003\u001a\u00028\u00008\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0012\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006("}, d2 = {"Lonline/cmn/sdk/data/network/utils_network/ServiceResponse;", ExifInterface.GPS_DIRECTION_TRUE, "Lonline/cmn/sdk/data/network/utils_network/BaseApiResponse;", "data", "<init>", "(Ljava/lang/Object;)V", "seen0", "", "code", "message", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Ljava/lang/Object;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getData$annotations", "()V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lonline/cmn/sdk/data/network/utils_network/ServiceResponse;", "equals", "", "other", "", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "typeSerial0", "Lkotlinx/serialization/KSerializer;", "write$Self$sdk_release", "$serializer", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
public final /* data */ class ServiceResponse<T> extends BaseApiResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final T data;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ServiceResponse copy$default(ServiceResponse serviceResponse, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = serviceResponse.data;
        }
        return serviceResponse.copy(obj);
    }

    @SerialName("r_a")
    public static /* synthetic */ void getData$annotations() {
    }

    public final T component1() {
        return this.data;
    }

    public final ServiceResponse<T> copy(T data) {
        return new ServiceResponse<>(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ServiceResponse) && Intrinsics.areEqual(this.data, ((ServiceResponse) other).data);
    }

    public int hashCode() {
        T t = this.data;
        if (t == null) {
            return 0;
        }
        return t.hashCode();
    }

    public String toString() {
        return "ServiceResponse(data=" + this.data + ")";
    }

    /* JADX INFO: compiled from: BaseService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00070\u00060\u0005\"\u0004\b\u0001\u0010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0005¨\u0006\t"}, d2 = {"Lonline/cmn/sdk/data/network/utils_network/ServiceResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lonline/cmn/sdk/data/network/utils_network/ServiceResponse;", ExifInterface.GPS_DIRECTION_TRUE, "typeSerial0", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final <T> KSerializer<ServiceResponse<T>> serializer(KSerializer<T> typeSerial0) {
            Intrinsics.checkNotNullParameter(typeSerial0, "typeSerial0");
            return new ServiceResponse$$serializer(typeSerial0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ServiceResponse(int i, int i2, String str, Object obj, SerializationConstructorMarker serializationConstructorMarker) {
        super(i, i2, str, serializationConstructorMarker);
        if ((i & 4) == 0) {
            throw new MissingFieldException("r_a");
        }
        this.data = obj;
    }

    public ServiceResponse(T t) {
        this.data = t;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sdk_release(ServiceResponse self, CompositeEncoder output, SerialDescriptor serialDesc, KSerializer typeSerial0) {
        BaseApiResponse.write$Self(self, output, serialDesc);
        output.encodeSerializableElement(serialDesc, 2, typeSerial0, self.data);
    }

    public final T getData() {
        return this.data;
    }
}
