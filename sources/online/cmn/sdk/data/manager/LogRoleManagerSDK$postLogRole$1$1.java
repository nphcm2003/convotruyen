package online.cmn.sdk.data.manager;

import android.util.Log;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import online.cmn.sdk.data.model.data_api.DataLogRolePostAPI;
import online.cmn.sdk.data.network.RepositoryManager;
import online.cmn.sdk.data.network.utils_network.BaseServiceKt;
import online.cmn.sdk.data.network.utils_network.Resource;
import online.cmn.sdk.data.network.utils_network.ServiceResponseEmpty;
import online.cmn.sdk.utils.ConstantSDK;

/* JADX INFO: compiled from: LogRoleManagerSDK.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "online.cmn.sdk.data.manager.LogRoleManagerSDK$postLogRole$1$1", f = "LogRoleManagerSDK.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class LogRoleManagerSDK$postLogRole$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DataLogRolePostAPI $dataPostAPI;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LogRoleManagerSDK$postLogRole$1$1(DataLogRolePostAPI dataLogRolePostAPI, Continuation<? super LogRoleManagerSDK$postLogRole$1$1> continuation) {
        super(2, continuation);
        this.$dataPostAPI = dataLogRolePostAPI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LogRoleManagerSDK$postLogRole$1$1(this.$dataPostAPI, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LogRoleManagerSDK$postLogRole$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: online.cmn.sdk.data.manager.LogRoleManagerSDK$postLogRole$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: LogRoleManagerSDK.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lonline/cmn/sdk/data/network/utils_network/ServiceResponseEmpty;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "online.cmn.sdk.data.manager.LogRoleManagerSDK$postLogRole$1$1$1", f = "LogRoleManagerSDK.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super ServiceResponseEmpty>, Object> {
        final /* synthetic */ DataLogRolePostAPI $dataPostAPI;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(DataLogRolePostAPI dataLogRolePostAPI, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$dataPostAPI = dataLogRolePostAPI;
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
                obj = RepositoryManager.User.INSTANCE.postLogRole(this.$dataPostAPI, this);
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
            if (FlowKt.collectLatest(FlowKt.transformLatest(FlowKt.distinctUntilChanged(BaseServiceKt.callAPIServiceFlow(new AnonymousClass1(this.$dataPostAPI, null), 0L)), new LogRoleManagerSDK$postLogRole$1$1$invokeSuspend$$inlined$flatMapLatest$1(null)), new AnonymousClass3(null), this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: online.cmn.sdk.data.manager.LogRoleManagerSDK$postLogRole$1$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: LogRoleManagerSDK.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "resource", "Lonline/cmn/sdk/data/network/utils_network/Resource;", "Lonline/cmn/sdk/data/network/utils_network/ServiceResponseEmpty;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "online.cmn.sdk.data.manager.LogRoleManagerSDK$postLogRole$1$1$3", f = "LogRoleManagerSDK.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<Resource<ServiceResponseEmpty>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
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
            if (resource.getStatus() == 92) {
                Log.e(ConstantSDK.LOG_TAG_ERROR, "logRole fail: " + resource.getMessage());
            }
            return Unit.INSTANCE;
        }
    }
}
