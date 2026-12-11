package online.cmn.sdk.ui.view_model.check_update;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.data.model.CheckUpdateModel;
import online.cmn.sdk.data.model.data_api.DataCheckUpdatePostAPI;
import online.cmn.sdk.data.network.utils_network.BaseService;
import online.cmn.sdk.data.network.utils_network.BaseServiceKt;
import online.cmn.sdk.data.network.utils_network.Resource;
import online.cmn.sdk.data.network.utils_network.ServiceResponse;

/* JADX INFO: compiled from: PostCheckUpdateVM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0006J\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lonline/cmn/sdk/ui/view_model/check_update/PostCheckUpdateVM;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "dataPost", "Landroidx/lifecycle/MutableLiveData;", "Lonline/cmn/sdk/data/model/data_api/DataCheckUpdatePostAPI;", "responseResult", "Landroidx/lifecycle/LiveData;", "Lonline/cmn/sdk/data/network/utils_network/Resource;", "Lonline/cmn/sdk/data/network/utils_network/ServiceResponse;", "Lonline/cmn/sdk/data/model/CheckUpdateModel;", "callAPI", "dataPostAPI", "getResponse", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PostCheckUpdateVM extends ViewModel {
    private final MutableLiveData<DataCheckUpdatePostAPI> dataPost;
    private LiveData<Resource<ServiceResponse<CheckUpdateModel>>> responseResult;

    public PostCheckUpdateVM() {
        MutableLiveData<DataCheckUpdatePostAPI> mutableLiveData = new MutableLiveData<>();
        this.dataPost = mutableLiveData;
        this.responseResult = Transformations.switchMap(mutableLiveData, new Function1() { // from class: online.cmn.sdk.ui.view_model.check_update.PostCheckUpdateVM$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PostCheckUpdateVM.responseResult$lambda$0((DataCheckUpdatePostAPI) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LiveData responseResult$lambda$0(final DataCheckUpdatePostAPI dataCheckUpdatePostAPI) {
        return BaseServiceKt.callAPIServiceLiveData$default(new Function1() { // from class: online.cmn.sdk.ui.view_model.check_update.PostCheckUpdateVM$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PostCheckUpdateVM.responseResult$lambda$0$0(dataCheckUpdatePostAPI, (BaseService) obj);
            }
        }, 0L, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit responseResult$lambda$0$0(DataCheckUpdatePostAPI dataCheckUpdatePostAPI, BaseService callAPIServiceLiveData) {
        Intrinsics.checkNotNullParameter(callAPIServiceLiveData, "$this$callAPIServiceLiveData");
        callAPIServiceLiveData.setRequestFunc(new PostCheckUpdateVM$responseResult$1$1$1(dataCheckUpdatePostAPI, null));
        return Unit.INSTANCE;
    }

    public final PostCheckUpdateVM callAPI(DataCheckUpdatePostAPI dataPostAPI) {
        Intrinsics.checkNotNullParameter(dataPostAPI, "dataPostAPI");
        this.dataPost.setValue(dataPostAPI);
        return this;
    }

    public final LiveData<Resource<ServiceResponse<CheckUpdateModel>>> getResponse() {
        return this.responseResult;
    }
}
