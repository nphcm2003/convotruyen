package online.cmn.sdk.data.manager;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;
import online.cmn.sdk.data.network.utils_network.Resource;
import online.cmn.sdk.data.network.utils_network.ServiceResponseEmpty;

/* JADX INFO: compiled from: IAPTrackingManagerSDK.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lonline/cmn/sdk/data/network/utils_network/Resource;", "Lonline/cmn/sdk/data/network/utils_network/ServiceResponseEmpty;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "online.cmn.sdk.data.manager.IAPTrackingManagerSDK$postIAPTracking$2$1$1$2$1", f = "IAPTrackingManagerSDK.kt", i = {0}, l = {62}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"}, v = 1)
final class IAPTrackingManagerSDK$postIAPTracking$2$1$1$2$1 extends SuspendLambda implements Function2<FlowCollector<? super Resource<ServiceResponseEmpty>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Resource<ServiceResponseEmpty> $value;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IAPTrackingManagerSDK$postIAPTracking$2$1$1$2$1(Resource<ServiceResponseEmpty> resource, Continuation<? super IAPTrackingManagerSDK$postIAPTracking$2$1$1$2$1> continuation) {
        super(2, continuation);
        this.$value = resource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        IAPTrackingManagerSDK$postIAPTracking$2$1$1$2$1 iAPTrackingManagerSDK$postIAPTracking$2$1$1$2$1 = new IAPTrackingManagerSDK$postIAPTracking$2$1$1$2$1(this.$value, continuation);
        iAPTrackingManagerSDK$postIAPTracking$2$1$1$2$1.L$0 = obj;
        return iAPTrackingManagerSDK$postIAPTracking$2$1$1$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super Resource<ServiceResponseEmpty>> flowCollector, Continuation<? super Unit> continuation) {
        return ((IAPTrackingManagerSDK$postIAPTracking$2$1$1$2$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.label = 1;
            if (flowCollector.emit(this.$value, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
