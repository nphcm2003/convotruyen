package online.cmn.sdk.data.network.utils_network;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import online.cmn.sdk.data.network.utils_network.BaseApiResponse;

/* JADX INFO: compiled from: BaseService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J6\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2 \b\u0002\u0010\u0010\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0007H\u0086@¢\u0006\u0002\u0010\u0011R2\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007X\u0086.¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lonline/cmn/sdk/data/network/utils_network/BaseService;", "RESPONSE", "Lonline/cmn/sdk/data/network/utils_network/BaseApiResponse;", "", "<init>", "()V", "requestFunc", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "getRequestFunc", "()Lkotlin/jvm/functions/Function1;", "setRequestFunc", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function1;", "apiCall", "Lonline/cmn/sdk/data/network/utils_network/Resource;", "request", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BaseService<RESPONSE extends BaseApiResponse> {
    public Function1<? super Continuation<? super RESPONSE>, ? extends Object> requestFunc;

    /* JADX INFO: renamed from: online.cmn.sdk.data.network.utils_network.BaseService$apiCall$1, reason: invalid class name */
    /* JADX INFO: compiled from: BaseService.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "online.cmn.sdk.data.network.utils_network.BaseService", f = "BaseService.kt", i = {0}, l = {24}, m = "apiCall", n = {"request"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ BaseService<RESPONSE> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(BaseService<RESPONSE> baseService, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = baseService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.apiCall(null, this);
        }
    }

    public final Function1<Continuation<? super RESPONSE>, Object> getRequestFunc() {
        Function1<? super Continuation<? super RESPONSE>, ? extends Object> function1 = this.requestFunc;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("requestFunc");
        return null;
    }

    public final void setRequestFunc(Function1<? super Continuation<? super RESPONSE>, ? extends Object> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.requestFunc = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object apiCall$default(BaseService baseService, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        return baseService.apiCall(function1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object apiCall(Function1<? super Continuation<? super RESPONSE>, ? extends Object> function1, Continuation<? super Resource<RESPONSE>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(this, continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(this, continuation);
        }
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objWithContext);
                CoroutineDispatcher io = Dispatchers.getIO();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(function1, this, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                anonymousClass1.label = 1;
                objWithContext = BuildersKt.withContext(io, anonymousClass2, anonymousClass1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithContext);
            }
            return BaseServiceKt.safeResponse((BaseApiResponse) objWithContext);
        } catch (Throwable th) {
            th.printStackTrace();
            return BaseServiceKt.getError(th);
        }
    }

    /* JADX INFO: renamed from: online.cmn.sdk.data.network.utils_network.BaseService$apiCall$2, reason: invalid class name */
    /* JADX INFO: compiled from: BaseService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "RESPONSE", "Lonline/cmn/sdk/data/network/utils_network/BaseApiResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "online.cmn.sdk.data.network.utils_network.BaseService$apiCall$2", f = "BaseService.kt", i = {}, l = {24, 24}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RESPONSE>, Object> {
        final /* synthetic */ Function1<Continuation<? super RESPONSE>, Object> $request;
        int label;
        final /* synthetic */ BaseService<RESPONSE> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function1<? super Continuation<? super RESPONSE>, ? extends Object> function1, BaseService<RESPONSE> baseService, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$request = function1;
            this.this$0 = baseService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$request, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RESPONSE> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0040 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (BaseApiResponse) obj;
            }
            ResultKt.throwOnFailure(obj);
            Function1<Continuation<? super RESPONSE>, Object> function1 = this.$request;
            if (function1 != null) {
                this.label = 1;
                obj = function1.invoke(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Function1<Continuation<? super RESPONSE>, Object> requestFunc = this.this$0.getRequestFunc();
            this.label = 2;
            obj = requestFunc.invoke(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (BaseApiResponse) obj;
            BaseApiResponse baseApiResponse = (BaseApiResponse) obj;
            if (baseApiResponse != null) {
                return baseApiResponse;
            }
            Function1<Continuation<? super RESPONSE>, Object> requestFunc2 = this.this$0.getRequestFunc();
            this.label = 2;
            obj = requestFunc2.invoke(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (BaseApiResponse) obj;
        }
    }
}
