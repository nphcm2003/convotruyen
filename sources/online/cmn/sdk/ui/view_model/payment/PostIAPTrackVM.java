package online.cmn.sdk.ui.view_model.payment;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.data.model.data_api.DataIAPTrackPostAPI;
import online.cmn.sdk.data.network.utils_network.BaseService;
import online.cmn.sdk.data.network.utils_network.BaseServiceKt;
import online.cmn.sdk.data.network.utils_network.Resource;
import online.cmn.sdk.data.network.utils_network.ServiceResponseEmpty;

/* JADX INFO: compiled from: PostIAPTrackVM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0006J\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lonline/cmn/sdk/ui/view_model/payment/PostIAPTrackVM;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "dataPost", "Landroidx/lifecycle/MutableLiveData;", "Lonline/cmn/sdk/data/model/data_api/DataIAPTrackPostAPI;", "responseResult", "Landroidx/lifecycle/LiveData;", "Lonline/cmn/sdk/data/network/utils_network/Resource;", "Lonline/cmn/sdk/data/network/utils_network/ServiceResponseEmpty;", "callAPI", "dataPostAPI", "getResponse", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PostIAPTrackVM extends ViewModel {
    private final MutableLiveData<DataIAPTrackPostAPI> dataPost;
    private LiveData<Resource<ServiceResponseEmpty>> responseResult;

    public PostIAPTrackVM() {
        MutableLiveData<DataIAPTrackPostAPI> mutableLiveData = new MutableLiveData<>();
        this.dataPost = mutableLiveData;
        this.responseResult = Transformations.switchMap(mutableLiveData, new Function1() { // from class: online.cmn.sdk.ui.view_model.payment.PostIAPTrackVM$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PostIAPTrackVM.responseResult$lambda$0((DataIAPTrackPostAPI) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LiveData responseResult$lambda$0(final DataIAPTrackPostAPI dataIAPTrackPostAPI) {
        return BaseServiceKt.callAPIServiceLiveData$default(new Function1() { // from class: online.cmn.sdk.ui.view_model.payment.PostIAPTrackVM$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PostIAPTrackVM.responseResult$lambda$0$0(dataIAPTrackPostAPI, (BaseService) obj);
            }
        }, 0L, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit responseResult$lambda$0$0(DataIAPTrackPostAPI dataIAPTrackPostAPI, BaseService callAPIServiceLiveData) {
        Intrinsics.checkNotNullParameter(callAPIServiceLiveData, "$this$callAPIServiceLiveData");
        callAPIServiceLiveData.setRequestFunc(new PostIAPTrackVM$responseResult$1$1$1(dataIAPTrackPostAPI, null));
        return Unit.INSTANCE;
    }

    public final PostIAPTrackVM callAPI(DataIAPTrackPostAPI dataPostAPI) {
        Intrinsics.checkNotNullParameter(dataPostAPI, "dataPostAPI");
        this.dataPost.setValue(dataPostAPI);
        return this;
    }

    public final LiveData<Resource<ServiceResponseEmpty>> getResponse() {
        return this.responseResult;
    }
}
