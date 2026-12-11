package online.cmn.sdk.ui.view_model.check_update;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.data.model.CheckUpdateModel;
import online.cmn.sdk.data.model.data_api.DataCheckUpdatePostAPI;
import online.cmn.sdk.data.network.RepositoryManager;
import online.cmn.sdk.data.network.utils_network.ServiceResponse;

/* JADX INFO: compiled from: PostCheckUpdateVM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lonline/cmn/sdk/data/network/utils_network/ServiceResponse;", "Lonline/cmn/sdk/data/model/CheckUpdateModel;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "online.cmn.sdk.ui.view_model.check_update.PostCheckUpdateVM$responseResult$1$1$1", f = "PostCheckUpdateVM.kt", i = {}, l = {18}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class PostCheckUpdateVM$responseResult$1$1$1 extends SuspendLambda implements Function1<Continuation<? super ServiceResponse<CheckUpdateModel>>, Object> {
    final /* synthetic */ DataCheckUpdatePostAPI $dataPostAPI;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PostCheckUpdateVM$responseResult$1$1$1(DataCheckUpdatePostAPI dataCheckUpdatePostAPI, Continuation<? super PostCheckUpdateVM$responseResult$1$1$1> continuation) {
        super(1, continuation);
        this.$dataPostAPI = dataCheckUpdatePostAPI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PostCheckUpdateVM$responseResult$1$1$1(this.$dataPostAPI, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super ServiceResponse<CheckUpdateModel>> continuation) {
        return ((PostCheckUpdateVM$responseResult$1$1$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RepositoryManager.CheckUpdate.Companion companion = RepositoryManager.CheckUpdate.INSTANCE;
            DataCheckUpdatePostAPI dataCheckUpdatePostAPI = this.$dataPostAPI;
            Intrinsics.checkNotNull(dataCheckUpdatePostAPI);
            this.label = 1;
            obj = companion.postCheckUpdate(dataCheckUpdatePostAPI, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
