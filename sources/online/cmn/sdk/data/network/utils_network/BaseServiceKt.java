package online.cmn.sdk.data.network.utils_network;

import androidx.lifecycle.CoroutineLiveDataKt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.LiveDataScope;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.io.IOException;
import java.net.SocketTimeoutException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import online.cmn.sdk.utils.AppFuncSDKKt;
import retrofit2.HttpException;
import retrofit2.Response;

/* JADX INFO: compiled from: BaseService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u0002H\u0002H\u0002¢\u0006\u0002\u0010\u0004\u001a\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0006H\u0002\u001a=\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u001d\u0010\b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0082@¢\u0006\u0002\u0010\r\u001aE\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00010\u000f\"\b\b\u0000\u0010\u0002*\u00020\u00032\u001d\u0010\b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u001a<\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u001c\u0010\u0013\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\tH\u0082@¢\u0006\u0002\u0010\r\u001aI\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00010\u0017\"\b\b\u0000\u0010\u0002*\u00020\u00032\u001c\u0010\u0013\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\t2\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0018\u001aQ\u0010\u0019\u001a\u00020\u000b\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u001a2\u001c\u0010\u0013\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\t2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u001cH\u0007¢\u0006\u0002\u0010\u001d¨\u0006\u001e"}, d2 = {"safeResponse", "Lonline/cmn/sdk/data/network/utils_network/Resource;", "RESPONSE", "Lonline/cmn/sdk/data/network/utils_network/BaseApiResponse;", "(Lonline/cmn/sdk/data/network/utils_network/BaseApiResponse;)Lonline/cmn/sdk/data/network/utils_network/Resource;", "getError", "", "networkCallLiveData", "block", "Lkotlin/Function1;", "Lonline/cmn/sdk/data/network/utils_network/BaseService;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callAPIServiceLiveData", "Landroidx/lifecycle/LiveData;", "delay", "", "networkCallFlow", "request", "Lkotlin/coroutines/Continuation;", "", "callAPIServiceFlow", "Lkotlinx/coroutines/flow/Flow;", "(Lkotlin/jvm/functions/Function1;J)Lkotlinx/coroutines/flow/Flow;", "callAPI", "Landroidx/lifecycle/LifecycleCoroutineScope;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lonline/cmn/sdk/data/network/utils_network/EventCallAPI;", "(Landroidx/lifecycle/LifecycleCoroutineScope;Lkotlin/jvm/functions/Function1;JLonline/cmn/sdk/data/network/utils_network/EventCallAPI;)V", "sdk_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class BaseServiceKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final <RESPONSE extends BaseApiResponse> Resource<RESPONSE> safeResponse(RESPONSE response) {
        if (response.getCode() == 0) {
            return Resource.INSTANCE.success(response, response.getCode());
        }
        return Resource.INSTANCE.error(0, response.getCode(), AppFuncSDKKt.checkNull(response.getMessage()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <RESPONSE extends BaseApiResponse> Resource<RESPONSE> getError(Throwable th) {
        if (!(th instanceof HttpException)) {
            if (th instanceof SocketTimeoutException) {
                return Resource.Companion.error$default(Resource.INSTANCE, 1, 0, "Network Timeout", 2, null);
            }
            return th instanceof IOException ? Resource.Companion.error$default(Resource.INSTANCE, 2, 0, "Network Error", 2, null) : Resource.Companion.error$default(Resource.INSTANCE, 3, 0, "DataModel Parse Error", 2, null);
        }
        Resource.Companion companion = Resource.INSTANCE;
        String message = th.getMessage();
        HttpException httpException = (HttpException) th;
        Response<?> response = httpException.response();
        return companion.error(0, httpException.code(), message + " | code " + (response != null ? Integer.valueOf(response.code()) : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <RESPONSE extends BaseApiResponse> Object networkCallLiveData(Function1<? super BaseService<RESPONSE>, Unit> function1, Continuation<? super Resource<RESPONSE>> continuation) {
        BaseService baseService = new BaseService();
        function1.invoke(baseService);
        return BaseService.apiCall$default(baseService, null, continuation, 1, null);
    }

    /* JADX INFO: Add missing generic type declarations: [RESPONSE] */
    /* JADX INFO: renamed from: online.cmn.sdk.data.network.utils_network.BaseServiceKt$callAPIServiceLiveData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u0004H\n"}, d2 = {"<anonymous>", "", "RESPONSE", "Lonline/cmn/sdk/data/network/utils_network/BaseApiResponse;", "Landroidx/lifecycle/LiveDataScope;", "Lonline/cmn/sdk/data/network/utils_network/Resource;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "online.cmn.sdk.data.network.utils_network.BaseServiceKt$callAPIServiceLiveData$1", f = "BaseService.kt", i = {0, 1, 2, 3}, l = {56, 57, 58, 58}, m = "invokeSuspend", n = {"$this$liveData", "$this$liveData", "$this$liveData", "$this$liveData"}, s = {"L$0", "L$0", "L$0", "L$0"}, v = 1)
    static final class C03231<RESPONSE> extends SuspendLambda implements Function2<LiveDataScope<Resource<RESPONSE>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<BaseService<RESPONSE>, Unit> $block;
        final /* synthetic */ long $delay;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C03231(long j, Function1<? super BaseService<RESPONSE>, Unit> function1, Continuation<? super C03231> continuation) {
            super(2, continuation);
            this.$delay = j;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03231 c03231 = new C03231(this.$delay, this.$block, continuation);
            c03231.L$0 = obj;
            return c03231;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(LiveDataScope<Resource<RESPONSE>> liveDataScope, Continuation<? super Unit> continuation) {
            return ((C03231) create(liveDataScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0070 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x0071  */
        /* JADX WARN: Code duplicated, block: B:26:0x0086 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LiveDataScope liveDataScope;
            LiveDataScope liveDataScope2 = (LiveDataScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = liveDataScope2;
                this.label = 1;
                if (liveDataScope2.emit(Resource.INSTANCE.loading(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(liveDataScope2);
                    this.L$1 = liveDataScope2;
                    this.label = 3;
                    obj = BaseServiceKt.networkCallLiveData(this.$block, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    liveDataScope = liveDataScope2;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(liveDataScope2);
                    this.L$1 = null;
                    this.label = 4;
                    if (liveDataScope.emit(obj, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 3) {
                    liveDataScope = (LiveDataScope) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(liveDataScope2);
                    this.L$1 = null;
                    this.label = 4;
                    if (liveDataScope.emit(obj, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            this.L$0 = liveDataScope2;
            this.label = 2;
            if (DelayKt.delay(this.$delay, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(liveDataScope2);
            this.L$1 = liveDataScope2;
            this.label = 3;
            obj = BaseServiceKt.networkCallLiveData(this.$block, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            liveDataScope = liveDataScope2;
            this.L$0 = SpillingKt.nullOutSpilledVariable(liveDataScope2);
            this.L$1 = null;
            this.label = 4;
            if (liveDataScope.emit(obj, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ LiveData callAPIServiceLiveData$default(Function1 function1, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        return callAPIServiceLiveData(function1, j);
    }

    public static final <RESPONSE extends BaseApiResponse> LiveData<Resource<RESPONSE>> callAPIServiceLiveData(Function1<? super BaseService<RESPONSE>, Unit> block, long j) {
        Intrinsics.checkNotNullParameter(block, "block");
        return CoroutineLiveDataKt.liveData$default((CoroutineContext) null, 0L, new C03231(j, block, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <RESPONSE extends BaseApiResponse> Object networkCallFlow(Function1<? super Continuation<? super RESPONSE>, ? extends Object> function1, Continuation<? super Resource<RESPONSE>> continuation) {
        return new BaseService().apiCall(function1, continuation);
    }

    /* JADX INFO: Add missing generic type declarations: [RESPONSE] */
    /* JADX INFO: renamed from: online.cmn.sdk.data.network.utils_network.BaseServiceKt$callAPIServiceFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u0004H\n"}, d2 = {"<anonymous>", "", "RESPONSE", "Lonline/cmn/sdk/data/network/utils_network/BaseApiResponse;", "Lkotlinx/coroutines/flow/FlowCollector;", "Lonline/cmn/sdk/data/network/utils_network/Resource;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "online.cmn.sdk.data.network.utils_network.BaseServiceKt$callAPIServiceFlow$1", f = "BaseService.kt", i = {0, 1, 2, 3}, l = {67, 68, 69, 69}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "$this$flow", "$this$flow"}, s = {"L$0", "L$0", "L$0", "L$0"}, v = 1)
    static final class C03221<RESPONSE> extends SuspendLambda implements Function2<FlowCollector<? super Resource<RESPONSE>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $delay;
        final /* synthetic */ Function1<Continuation<? super RESPONSE>, Object> $request;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C03221(long j, Function1<? super Continuation<? super RESPONSE>, ? extends Object> function1, Continuation<? super C03221> continuation) {
            super(2, continuation);
            this.$delay = j;
            this.$request = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03221 c03221 = new C03221(this.$delay, this.$request, continuation);
            c03221.L$0 = obj;
            return c03221;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Resource<RESPONSE>> flowCollector, Continuation<? super Unit> continuation) {
            return ((C03221) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0070 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x0071  */
        /* JADX WARN: Code duplicated, block: B:26:0x0086 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector;
            FlowCollector flowCollector2 = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = flowCollector2;
                this.label = 1;
                if (flowCollector2.emit(Resource.INSTANCE.loading(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector2);
                    this.L$1 = flowCollector2;
                    this.label = 3;
                    obj = BaseServiceKt.networkCallFlow(this.$request, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    flowCollector = flowCollector2;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector2);
                    this.L$1 = null;
                    this.label = 4;
                    if (flowCollector.emit(obj, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 3) {
                    flowCollector = (FlowCollector) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector2);
                    this.L$1 = null;
                    this.label = 4;
                    if (flowCollector.emit(obj, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            this.L$0 = flowCollector2;
            this.label = 2;
            if (DelayKt.delay(this.$delay, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector2);
            this.L$1 = flowCollector2;
            this.label = 3;
            obj = BaseServiceKt.networkCallFlow(this.$request, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            flowCollector = flowCollector2;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector2);
            this.L$1 = null;
            this.label = 4;
            if (flowCollector.emit(obj, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ Flow callAPIServiceFlow$default(Function1 function1, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        return callAPIServiceFlow(function1, j);
    }

    public static final <RESPONSE extends BaseApiResponse> Flow<Resource<RESPONSE>> callAPIServiceFlow(Function1<? super Continuation<? super RESPONSE>, ? extends Object> request, long j) {
        Intrinsics.checkNotNullParameter(request, "request");
        return FlowKt.flowOn(FlowKt.flow(new C03221(j, request, null)), Dispatchers.getIO());
    }

    public static /* synthetic */ void callAPI$default(LifecycleCoroutineScope lifecycleCoroutineScope, Function1 function1, long j, EventCallAPI eventCallAPI, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        callAPI(lifecycleCoroutineScope, function1, j, eventCallAPI);
    }

    /* JADX INFO: renamed from: online.cmn.sdk.data.network.utils_network.BaseServiceKt$callAPI$1, reason: invalid class name */
    /* JADX INFO: compiled from: BaseService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "online.cmn.sdk.data.network.utils_network.BaseServiceKt$callAPI$1", f = "BaseService.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $delay;
        final /* synthetic */ EventCallAPI<RESPONSE> $listener;
        final /* synthetic */ Function1<Continuation<? super RESPONSE>, Object> $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Function1<? super Continuation<? super RESPONSE>, ? extends Object> function1, long j, EventCallAPI<RESPONSE> eventCallAPI, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$request = function1;
            this.$delay = j;
            this.$listener = eventCallAPI;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$request, this.$delay, this.$listener, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FlowKt.collectLatest(BaseServiceKt.callAPIServiceFlow(this.$request, this.$delay), new C00271(this.$listener, null), this) == coroutine_suspended) {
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

        /* JADX INFO: Add missing generic type declarations: [RESPONSE] */
        /* JADX INFO: renamed from: online.cmn.sdk.data.network.utils_network.BaseServiceKt$callAPI$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: BaseService.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "RESPONSE", "Lonline/cmn/sdk/data/network/utils_network/BaseApiResponse;", "it", "Lonline/cmn/sdk/data/network/utils_network/Resource;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "online.cmn.sdk.data.network.utils_network.BaseServiceKt$callAPI$1$1", f = "BaseService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00271<RESPONSE> extends SuspendLambda implements Function2<Resource<RESPONSE>, Continuation<? super Unit>, Object> {
            final /* synthetic */ EventCallAPI<RESPONSE> $listener;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00271(EventCallAPI<RESPONSE> eventCallAPI, Continuation<? super C00271> continuation) {
                super(2, continuation);
                this.$listener = eventCallAPI;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00271 c00271 = new C00271(this.$listener, continuation);
                c00271.L$0 = obj;
                return c00271;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Resource<RESPONSE> resource, Continuation<? super Unit> continuation) {
                return ((C00271) create(resource, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Resource resource = (Resource) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$listener.onCollect(resource);
                return Unit.INSTANCE;
            }
        }
    }

    public static final <RESPONSE extends BaseApiResponse> void callAPI(LifecycleCoroutineScope lifecycleCoroutineScope, Function1<? super Continuation<? super RESPONSE>, ? extends Object> request, long j, EventCallAPI<RESPONSE> listener) {
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(listener, "listener");
        BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope, null, null, new AnonymousClass1(request, j, listener, null), 3, null);
    }
}
