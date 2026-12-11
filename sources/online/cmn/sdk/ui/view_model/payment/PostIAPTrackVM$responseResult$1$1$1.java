package online.cmn.sdk.ui.view_model.payment;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.data.model.data_api.DataIAPTrackPostAPI;
import online.cmn.sdk.data.network.RepositoryManager;
import online.cmn.sdk.data.network.utils_network.ServiceResponseEmpty;

/* JADX INFO: compiled from: PostIAPTrackVM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lonline/cmn/sdk/data/network/utils_network/ServiceResponseEmpty;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "online.cmn.sdk.ui.view_model.payment.PostIAPTrackVM$responseResult$1$1$1", f = "PostIAPTrackVM.kt", i = {}, l = {17}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class PostIAPTrackVM$responseResult$1$1$1 extends SuspendLambda implements Function1<Continuation<? super ServiceResponseEmpty>, Object> {
    final /* synthetic */ DataIAPTrackPostAPI $dataPostAPI;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PostIAPTrackVM$responseResult$1$1$1(DataIAPTrackPostAPI dataIAPTrackPostAPI, Continuation<? super PostIAPTrackVM$responseResult$1$1$1> continuation) {
        super(1, continuation);
        this.$dataPostAPI = dataIAPTrackPostAPI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PostIAPTrackVM$responseResult$1$1$1(this.$dataPostAPI, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super ServiceResponseEmpty> continuation) {
        return ((PostIAPTrackVM$responseResult$1$1$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RepositoryManager.Payment.Companion companion = RepositoryManager.Payment.INSTANCE;
            DataIAPTrackPostAPI dataIAPTrackPostAPI = this.$dataPostAPI;
            Intrinsics.checkNotNull(dataIAPTrackPostAPI);
            this.label = 1;
            obj = companion.postIAPTrack(dataIAPTrackPostAPI, this);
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
