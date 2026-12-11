package online.cmn.sdk.data.network.utils_network;

import kotlin.Metadata;
import online.cmn.sdk.data.network.utils_network.BaseApiResponse;

/* JADX INFO: compiled from: BaseService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lonline/cmn/sdk/data/network/utils_network/EventCallAPI;", "RESPONSE", "Lonline/cmn/sdk/data/network/utils_network/BaseApiResponse;", "", "onCollect", "", "response", "Lonline/cmn/sdk/data/network/utils_network/Resource;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface EventCallAPI<RESPONSE extends BaseApiResponse> {
    void onCollect(Resource<RESPONSE> response);
}
