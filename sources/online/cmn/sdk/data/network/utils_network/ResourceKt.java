package online.cmn.sdk.data.network.utils_network;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Resource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a4\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\u0004*\b\u0012\u0004\u0012\u0002H\u00030\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\u00020\u0007\u001aH\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\b\"\b\b\u0002\u0010\u0003*\u00020\u0004*\b\u0012\u0004\u0012\u0002H\u00030\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\b0\u000b¨\u0006\f"}, d2 = {"getResponse", "", "R", ExifInterface.GPS_DIRECTION_TRUE, "Lonline/cmn/sdk/data/network/utils_network/BaseApiResponse;", "Lonline/cmn/sdk/data/network/utils_network/Resource;", "func", "Lkotlin/Function1;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "isNotNull", "isNull", "Lkotlin/Function0;", "sdk_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ResourceKt {
    public static final <R, T extends BaseApiResponse> void getResponse(Resource<T> resource, Function1<? super T, ? extends R> func) {
        Intrinsics.checkNotNullParameter(resource, "<this>");
        Intrinsics.checkNotNullParameter(func, "func");
        BaseApiResponse data = resource.getData();
        if (data != null) {
            func.invoke(data);
        }
    }

    public static final <R, A, T extends BaseApiResponse> void getResponse(Resource<T> resource, Function1<? super T, ? extends R> isNotNull, Function0<? extends A> isNull) {
        Intrinsics.checkNotNullParameter(resource, "<this>");
        Intrinsics.checkNotNullParameter(isNotNull, "isNotNull");
        Intrinsics.checkNotNullParameter(isNull, "isNull");
        BaseApiResponse data = resource.getData();
        if (data != null) {
            isNotNull.invoke(data);
        }
    }
}
