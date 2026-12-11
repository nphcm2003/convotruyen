package online.cmn.sdk.data.manager;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import online.cmn.sdk.data.model.data_api.DataIAPTrackPostAPI;
import online.cmn.sdk.data.network.RepositoryManager;
import online.cmn.sdk.data.network.utils_network.BaseServiceKt;
import online.cmn.sdk.data.network.utils_network.Resource;
import online.cmn.sdk.data.network.utils_network.ServiceResponseEmpty;

/* JADX INFO: compiled from: IAPTrackingManagerSDK.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "online.cmn.sdk.data.manager.IAPTrackingManagerSDK$postIAPTracking$2$1$1", f = "IAPTrackingManagerSDK.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class IAPTrackingManagerSDK$postIAPTracking$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Continuation<Boolean> $continuation;
    final /* synthetic */ DataIAPTrackPostAPI $dataPostAPI;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    IAPTrackingManagerSDK$postIAPTracking$2$1$1(DataIAPTrackPostAPI dataIAPTrackPostAPI, Continuation<? super Boolean> continuation, Continuation<? super IAPTrackingManagerSDK$postIAPTracking$2$1$1> continuation2) {
        super(2, continuation2);
        this.$dataPostAPI = dataIAPTrackPostAPI;
        this.$continuation = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IAPTrackingManagerSDK$postIAPTracking$2$1$1(this.$dataPostAPI, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((IAPTrackingManagerSDK$postIAPTracking$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: online.cmn.sdk.data.manager.IAPTrackingManagerSDK$postIAPTracking$2$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: IAPTrackingManagerSDK.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lonline/cmn/sdk/data/network/utils_network/ServiceResponseEmpty;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "online.cmn.sdk.data.manager.IAPTrackingManagerSDK$postIAPTracking$2$1$1$1", f = "IAPTrackingManagerSDK.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super ServiceResponseEmpty>, Object> {
        final /* synthetic */ DataIAPTrackPostAPI $dataPostAPI;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(DataIAPTrackPostAPI dataIAPTrackPostAPI, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$dataPostAPI = dataIAPTrackPostAPI;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$dataPostAPI, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ServiceResponseEmpty> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = RepositoryManager.Payment.INSTANCE.postIAPTrack(this.$dataPostAPI, this);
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

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (FlowKt.collectLatest(FlowKt.transformLatest(FlowKt.distinctUntilChanged(BaseServiceKt.callAPIServiceFlow(new AnonymousClass1(this.$dataPostAPI, null), 0L)), new IAPTrackingManagerSDK$postIAPTracking$2$1$1$invokeSuspend$$inlined$flatMapLatest$1(null)), new AnonymousClass3(this.$continuation, null), this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: online.cmn.sdk.data.manager.IAPTrackingManagerSDK$postIAPTracking$2$1$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: IAPTrackingManagerSDK.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "response", "Lonline/cmn/sdk/data/network/utils_network/Resource;", "Lonline/cmn/sdk/data/network/utils_network/ServiceResponseEmpty;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "online.cmn.sdk.data.manager.IAPTrackingManagerSDK$postIAPTracking$2$1$1$3", f = "IAPTrackingManagerSDK.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<Resource<ServiceResponseEmpty>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Continuation<Boolean> $continuation;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(Continuation<? super Boolean> continuation, Continuation<? super AnonymousClass3> continuation2) {
            super(2, continuation2);
            this.$continuation = continuation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$continuation, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Resource<ServiceResponseEmpty> resource, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(resource, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Resource resource = (Resource) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int status = resource.getStatus();
            if (status != 90) {
                if (status == 92) {
                    Continuation<Boolean> continuation = this.$continuation;
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m517constructorimpl(Boxing.boxBoolean(false)));
                }
            } else if (resource.getCode() == 0) {
                Continuation<Boolean> continuation2 = this.$continuation;
                Result.Companion companion2 = Result.INSTANCE;
                continuation2.resumeWith(Result.m517constructorimpl(Boxing.boxBoolean(true)));
            } else {
                Continuation<Boolean> continuation3 = this.$continuation;
                Result.Companion companion3 = Result.INSTANCE;
                continuation3.resumeWith(Result.m517constructorimpl(Boxing.boxBoolean(false)));
            }
            return Unit.INSTANCE;
        }
    }
}
