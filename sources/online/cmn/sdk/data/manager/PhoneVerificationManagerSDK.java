package online.cmn.sdk.data.manager;

import android.content.Context;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.hz.ui.UIDefine;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import online.cmn.sdk.R;
import online.cmn.sdk.data.model.ConfigModel;
import online.cmn.sdk.data.model.DataVerifyModel;
import online.cmn.sdk.data.model.UserModel;
import online.cmn.sdk.data.model.data_api.DataGetUserByAccessTokenPostAPI;
import online.cmn.sdk.data.network.utils_network.Resource;
import online.cmn.sdk.data.network.utils_network.ResourceKt;
import online.cmn.sdk.data.network.utils_network.ServiceResponse;
import online.cmn.sdk.ui.SDKManager;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.ConstantSDK;
import online.cmn.sdk.utils.DateTimeUtilsSDK;
import online.cmn.sdk.utils.HashUtilsSDK;

/* JADX INFO: compiled from: PhoneVerificationManagerSDK.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fJ*\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00110\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u001c\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00110\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J*\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\n¨\u0006\u0015"}, d2 = {"Lonline/cmn/sdk/data/manager/PhoneVerificationManagerSDK;", "", "<init>", "()V", "requestVerifyPhoneStatus", "", "context", "Landroid/content/Context;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "(Landroid/content/Context;Landroidx/lifecycle/LifecycleOwner;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkVerifyPhoneStatus", "Lkotlin/Pair;", "", "user", "Lonline/cmn/sdk/data/model/UserModel;", "requestCheckVerifyOTP", "", "checkVerifyOTPStatus", "callAPICheckVerifyStatus", "VerifyPhoneSDKManager", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhoneVerificationManagerSDK {
    public static final PhoneVerificationManagerSDK INSTANCE = new PhoneVerificationManagerSDK();

    private PhoneVerificationManagerSDK() {
    }

    /* JADX INFO: compiled from: PhoneVerificationManagerSDK.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0006J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lonline/cmn/sdk/data/manager/PhoneVerificationManagerSDK$VerifyPhoneSDKManager;", "", "<init>", "()V", "requestChannel", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lonline/cmn/sdk/data/model/data_api/DataGetUserByAccessTokenPostAPI;", "response", "Landroidx/lifecycle/LiveData;", "Lonline/cmn/sdk/data/network/utils_network/Resource;", "Lonline/cmn/sdk/data/network/utils_network/ServiceResponse;", "Lonline/cmn/sdk/data/model/UserModel;", "callAPI", "dataPostAPI", "reset", "", "getResponse", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class VerifyPhoneSDKManager {
        private final MutableStateFlow<DataGetUserByAccessTokenPostAPI> requestChannel;
        private LiveData<Resource<ServiceResponse<UserModel>>> response;

        public VerifyPhoneSDKManager() {
            MutableStateFlow<DataGetUserByAccessTokenPostAPI> MutableStateFlow = StateFlowKt.MutableStateFlow(new DataGetUserByAccessTokenPostAPI(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null));
            this.requestChannel = MutableStateFlow;
            final MutableStateFlow<DataGetUserByAccessTokenPostAPI> mutableStateFlow = MutableStateFlow;
            this.response = FlowLiveDataConversions.asLiveData$default(FlowKt.transformLatest(new Flow<DataGetUserByAccessTokenPostAPI>() { // from class: online.cmn.sdk.data.manager.PhoneVerificationManagerSDK$VerifyPhoneSDKManager$special$$inlined$filter$1

                /* JADX INFO: renamed from: online.cmn.sdk.data.manager.PhoneVerificationManagerSDK$VerifyPhoneSDKManager$special$$inlined$filter$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, k = 3, mv = {2, 2, 0}, xi = 48)
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ FlowCollector $this_unsafeFlow;

                    /* JADX INFO: renamed from: online.cmn.sdk.data.manager.PhoneVerificationManagerSDK$VerifyPhoneSDKManager$special$$inlined$filter$1$2$1, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                    @DebugMetadata(c = "online.cmn.sdk.data.manager.PhoneVerificationManagerSDK$VerifyPhoneSDKManager$special$$inlined$filter$1$2", f = "PhoneVerificationManagerSDK.kt", i = {0, 0, 0, 0, 0}, l = {UIDefine.TYPE_WISH_LIST}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        int I$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector) {
                        this.$this_unsafeFlow = flowCollector;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label -= Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = anonymousClass1.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj2);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            DataGetUserByAccessTokenPostAPI dataGetUserByAccessTokenPostAPI = (DataGetUserByAccessTokenPostAPI) obj;
                            if (AppFuncSDKKt.filterParamsAPI(dataGetUserByAccessTokenPostAPI.getAppKey(), dataGetUserByAccessTokenPostAPI.getUrl())) {
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i2 = anonymousClass1.I$0;
                            Object obj3 = anonymousClass1.L$2;
                            Object obj4 = anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj2);
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super DataGetUserByAccessTokenPostAPI> flowCollector, Continuation continuation) {
                    Object objCollect = mutableStateFlow.collect(new AnonymousClass2(flowCollector), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            }, new PhoneVerificationManagerSDK$VerifyPhoneSDKManager$special$$inlined$flatMapLatest$1(null)), (CoroutineContext) null, 0L, 3, (Object) null);
        }

        public final VerifyPhoneSDKManager callAPI(DataGetUserByAccessTokenPostAPI dataPostAPI) {
            Intrinsics.checkNotNullParameter(dataPostAPI, "dataPostAPI");
            this.requestChannel.setValue(dataPostAPI);
            return this;
        }

        public final void reset() {
            this.requestChannel.setValue(new DataGetUserByAccessTokenPostAPI(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null));
        }

        public final LiveData<Resource<ServiceResponse<UserModel>>> getResponse() {
            return this.response;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:8:0x00ba  */
    public final Object requestVerifyPhoneStatus(final Context context, LifecycleOwner lifecycleOwner, Continuation<? super Boolean> continuation) throws Throwable {
        Object objCallAPI;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        final SafeContinuation safeContinuation2 = safeContinuation;
        final VerifyPhoneSDKManager verifyPhoneSDKManager = new VerifyPhoneSDKManager();
        verifyPhoneSDKManager.getResponse().observe(lifecycleOwner, new Observer() { // from class: online.cmn.sdk.data.manager.PhoneVerificationManagerSDK$requestVerifyPhoneStatus$2$1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Resource<ServiceResponse<UserModel>> resource) {
                int status = resource.getStatus();
                if (status == 90) {
                    Intrinsics.checkNotNull(resource);
                    final Context context2 = context;
                    final Continuation<Boolean> continuation2 = safeContinuation2;
                    Function1<ServiceResponse<UserModel>, Unit> function1 = new Function1<ServiceResponse<UserModel>, Unit>() { // from class: online.cmn.sdk.data.manager.PhoneVerificationManagerSDK$requestVerifyPhoneStatus$2$1.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(ServiceResponse<UserModel> serviceResponse) {
                            invoke2(serviceResponse);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(ServiceResponse<UserModel> response) {
                            Intrinsics.checkNotNullParameter(response, "response");
                            new UserManagerSDK(context2).storeUser(response.getData());
                            Continuation<Boolean> continuation3 = continuation2;
                            Result.Companion companion = Result.INSTANCE;
                            continuation3.resumeWith(Result.m517constructorimpl(PhoneVerificationManagerSDK.INSTANCE.checkVerifyPhoneStatus(response.getData()).getFirst()));
                        }
                    };
                    final Continuation<Boolean> continuation3 = safeContinuation2;
                    ResourceKt.getResponse(resource, function1, new Function0<Unit>() { // from class: online.cmn.sdk.data.manager.PhoneVerificationManagerSDK$requestVerifyPhoneStatus$2$1.2
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            Log.e(ConstantSDK.LOG_TAG_ERROR, "verifyPhone fail: dataVerifyNull");
                            Continuation<Boolean> continuation4 = continuation3;
                            Result.Companion companion = Result.INSTANCE;
                            continuation4.resumeWith(Result.m517constructorimpl(false));
                        }
                    });
                    verifyPhoneSDKManager.reset();
                    return;
                }
                if (status != 92) {
                    return;
                }
                Log.e(ConstantSDK.LOG_TAG_ERROR, "verifyPhone fail: " + resource.getMessage());
                verifyPhoneSDKManager.reset();
                Continuation<Boolean> continuation4 = safeContinuation2;
                Result.Companion companion = Result.INSTANCE;
                continuation4.resumeWith(Result.m517constructorimpl(false));
            }
        });
        String timeToNumber = DateTimeUtilsSDK.INSTANCE.formatTimeToNumber(new Date());
        String myDeviceId = AppFuncSDKKt.getMyDeviceId(context);
        UserManagerSDK userManagerSDK = new UserManagerSDK(context);
        ConfigModel config = userManagerSDK.getConfig();
        if (config != null) {
            UserModel user = userManagerSDK.getUser();
            if (user != null) {
                String versionCodeGame = SDKManager.INSTANCE.getVersionCodeGame();
                String versionCodeGame2 = SDKManager.INSTANCE.getVersionCodeGame();
                String versionNameGame = SDKManager.INSTANCE.getVersionNameGame();
                String packageNameGame = SDKManager.INSTANCE.getPackageNameGame();
                String str = config.getDomainApi() + "/" + config.getUrlGetUserToken();
                String string = context.getString(R.string.APP_KEY);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                objCallAPI = verifyPhoneSDKManager.callAPI(new DataGetUserByAccessTokenPostAPI(versionCodeGame, versionCodeGame2, versionNameGame, packageNameGame, str, string, user.getAccessToken(), myDeviceId, null, AppFuncSDKKt.getLocalIpAddress(), "android", timeToNumber, HashUtilsSDK.INSTANCE.getHashCodeGetUser(context, user.getAccessToken(), timeToNumber), SessionManagerSDK.INSTANCE.getInstance().getSessionDataCPCode(), 256, null));
                if (objCallAPI == null) {
                    Result.Companion companion = Result.INSTANCE;
                    safeContinuation2.resumeWith(Result.m517constructorimpl(Boxing.boxBoolean(false)));
                    objCallAPI = Unit.INSTANCE;
                }
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                safeContinuation2.resumeWith(Result.m517constructorimpl(Boxing.boxBoolean(false)));
                objCallAPI = Unit.INSTANCE;
            }
            if (objCallAPI == null) {
                Result.Companion companion3 = Result.INSTANCE;
                safeContinuation2.resumeWith(Result.m517constructorimpl(Boxing.boxBoolean(false)));
                Unit unit = Unit.INSTANCE;
            }
        } else {
            Result.Companion companion4 = Result.INSTANCE;
            safeContinuation2.resumeWith(Result.m517constructorimpl(Boxing.boxBoolean(false)));
            Unit unit2 = Unit.INSTANCE;
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0028  */
    public final Pair<Boolean, Integer> checkVerifyPhoneStatus(UserModel user) {
        boolean z;
        Intrinsics.checkNotNullParameter(user, "user");
        DataVerifyModel verifyPhoneData = user.getVerifyPhoneData();
        if (verifyPhoneData == null || verifyPhoneData.getUrl().length() <= 0) {
            z = false;
        } else {
            z = true;
            if (verifyPhoneData.isVerify() != 1 && verifyPhoneData.isVerify() != 2) {
                z = false;
            }
        }
        DataVerifyModel verifyPhoneData2 = user.getVerifyPhoneData();
        return new Pair<>(Boolean.valueOf(z), Integer.valueOf(verifyPhoneData2 != null ? verifyPhoneData2.getTimeRepeat() : 0));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x00b8  */
    public final Object requestCheckVerifyOTP(final Context context, LifecycleOwner lifecycleOwner, Continuation<? super Pair<Integer, String>> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        final SafeContinuation safeContinuation2 = safeContinuation;
        final VerifyPhoneSDKManager verifyPhoneSDKManager = new VerifyPhoneSDKManager();
        verifyPhoneSDKManager.getResponse().observe(lifecycleOwner, new Observer() { // from class: online.cmn.sdk.data.manager.PhoneVerificationManagerSDK$requestCheckVerifyOTP$2$1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Resource<ServiceResponse<UserModel>> resource) {
                int status = resource.getStatus();
                if (status == 90) {
                    Intrinsics.checkNotNull(resource);
                    final Context context2 = context;
                    final Continuation<Pair<Integer, String>> continuation2 = safeContinuation2;
                    Function1<ServiceResponse<UserModel>, Unit> function1 = new Function1<ServiceResponse<UserModel>, Unit>() { // from class: online.cmn.sdk.data.manager.PhoneVerificationManagerSDK$requestCheckVerifyOTP$2$1.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(ServiceResponse<UserModel> serviceResponse) {
                            invoke2(serviceResponse);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(ServiceResponse<UserModel> response) {
                            Intrinsics.checkNotNullParameter(response, "response");
                            UserModel data = response.getData();
                            new UserManagerSDK(context2).storeUser(data);
                            Continuation<Pair<Integer, String>> continuation3 = continuation2;
                            Result.Companion companion = Result.INSTANCE;
                            continuation3.resumeWith(Result.m517constructorimpl(PhoneVerificationManagerSDK.INSTANCE.checkVerifyOTPStatus(data)));
                        }
                    };
                    final Continuation<Pair<Integer, String>> continuation3 = safeContinuation2;
                    ResourceKt.getResponse(resource, function1, new Function0<Unit>() { // from class: online.cmn.sdk.data.manager.PhoneVerificationManagerSDK$requestCheckVerifyOTP$2$1.2
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            Log.e(ConstantSDK.LOG_TAG_ERROR, "verifyPhone fail: dataVerifyNull");
                            Continuation<Pair<Integer, String>> continuation4 = continuation3;
                            Result.Companion companion = Result.INSTANCE;
                            continuation4.resumeWith(Result.m517constructorimpl(new Pair(3, "Session expired")));
                        }
                    });
                    verifyPhoneSDKManager.reset();
                    return;
                }
                if (status != 92) {
                    return;
                }
                Log.e(ConstantSDK.LOG_TAG_ERROR, "verifyPhone fail: " + resource.getMessage());
                verifyPhoneSDKManager.reset();
                Continuation<Pair<Integer, String>> continuation4 = safeContinuation2;
                Result.Companion companion = Result.INSTANCE;
                continuation4.resumeWith(Result.m517constructorimpl(new Pair(3, resource.getMessage())));
            }
        });
        String timeToNumber = DateTimeUtilsSDK.INSTANCE.formatTimeToNumber(new Date());
        String myDeviceId = AppFuncSDKKt.getMyDeviceId(context);
        UserManagerSDK userManagerSDK = new UserManagerSDK(context);
        ConfigModel config = userManagerSDK.getConfig();
        if (config != null) {
            UserModel user = userManagerSDK.getUser();
            if (user != null) {
                String versionCodeGame = SDKManager.INSTANCE.getVersionCodeGame();
                String versionCodeGame2 = SDKManager.INSTANCE.getVersionCodeGame();
                String versionNameGame = SDKManager.INSTANCE.getVersionNameGame();
                String packageNameGame = SDKManager.INSTANCE.getPackageNameGame();
                String str = config.getDomainApi() + "/" + config.getUrlGetUserToken();
                String string = context.getString(R.string.APP_KEY);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (verifyPhoneSDKManager.callAPI(new DataGetUserByAccessTokenPostAPI(versionCodeGame, versionCodeGame2, versionNameGame, packageNameGame, str, string, user.getAccessToken(), myDeviceId, null, AppFuncSDKKt.getLocalIpAddress(), "android", timeToNumber, HashUtilsSDK.INSTANCE.getHashCodeGetUser(context, user.getAccessToken(), timeToNumber), SessionManagerSDK.INSTANCE.getInstance().getSessionDataCPCode(), 256, null)) == null) {
                    Result.Companion companion = Result.INSTANCE;
                    safeContinuation2.resumeWith(Result.m517constructorimpl(new Pair(Boxing.boxInt(3), "Session expired.")));
                    Unit unit = Unit.INSTANCE;
                }
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                safeContinuation2.resumeWith(Result.m517constructorimpl(new Pair(Boxing.boxInt(3), "Session expired.")));
                Unit unit2 = Unit.INSTANCE;
            }
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<Integer, String> checkVerifyOTPStatus(UserModel user) {
        DataVerifyModel verifyPhoneData = user.getVerifyPhoneData();
        if (verifyPhoneData == null) {
            return new Pair<>(2, "No verification needed.");
        }
        if (verifyPhoneData.getUrl().length() == 0 && verifyPhoneData.getMessage().length() == 0) {
            return new Pair<>(2, "No verification needed.");
        }
        if (verifyPhoneData.isVerify() == 0) {
            return new Pair<>(1, "Verified.");
        }
        String message = verifyPhoneData.getMessage();
        if (message == null) {
            message = "";
        }
        return new Pair<>(0, message);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x00db  */
    /* JADX WARN: Code duplicated, block: B:8:0x00c1  */
    public final Object callAPICheckVerifyStatus(final Context context, LifecycleOwner lifecycleOwner, Continuation<? super Pair<Boolean, Integer>> continuation) throws Throwable {
        Object objCallAPI;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        final SafeContinuation safeContinuation2 = safeContinuation;
        final VerifyPhoneSDKManager verifyPhoneSDKManager = new VerifyPhoneSDKManager();
        verifyPhoneSDKManager.getResponse().observe(lifecycleOwner, new PhoneVerificationManagerSDK$sam$androidx_lifecycle_Observer$0(new Function1<Resource<ServiceResponse<UserModel>>, Unit>() { // from class: online.cmn.sdk.data.manager.PhoneVerificationManagerSDK$callAPICheckVerifyStatus$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Resource<ServiceResponse<UserModel>> resource) {
                invoke2(resource);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Resource<ServiceResponse<UserModel>> resource) {
                int status = resource.getStatus();
                if (status == 90) {
                    Intrinsics.checkNotNull(resource);
                    final Context context2 = context;
                    final Continuation<Pair<Boolean, Integer>> continuation2 = safeContinuation2;
                    Function1<ServiceResponse<UserModel>, Unit> function1 = new Function1<ServiceResponse<UserModel>, Unit>() { // from class: online.cmn.sdk.data.manager.PhoneVerificationManagerSDK$callAPICheckVerifyStatus$2$1.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(ServiceResponse<UserModel> serviceResponse) {
                            invoke2(serviceResponse);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(ServiceResponse<UserModel> response) {
                            Intrinsics.checkNotNullParameter(response, "response");
                            new UserManagerSDK(context2).storeUser(response.getData());
                            Continuation<Pair<Boolean, Integer>> continuation3 = continuation2;
                            Result.Companion companion = Result.INSTANCE;
                            continuation3.resumeWith(Result.m517constructorimpl(PhoneVerificationManagerSDK.INSTANCE.checkVerifyPhoneStatus(response.getData())));
                        }
                    };
                    final Continuation<Pair<Boolean, Integer>> continuation3 = safeContinuation2;
                    ResourceKt.getResponse(resource, function1, new Function0<Unit>() { // from class: online.cmn.sdk.data.manager.PhoneVerificationManagerSDK$callAPICheckVerifyStatus$2$1.2
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            Log.e(ConstantSDK.LOG_TAG_ERROR, "verifyPhone fail: dataVerifyNull");
                            Continuation<Pair<Boolean, Integer>> continuation4 = continuation3;
                            Result.Companion companion = Result.INSTANCE;
                            continuation4.resumeWith(Result.m517constructorimpl(new Pair(false, 0)));
                        }
                    });
                    verifyPhoneSDKManager.reset();
                    return;
                }
                if (status != 92) {
                    return;
                }
                Log.e(ConstantSDK.LOG_TAG_ERROR, "verifyPhone fail: " + resource.getMessage());
                verifyPhoneSDKManager.reset();
                Continuation<Pair<Boolean, Integer>> continuation4 = safeContinuation2;
                Result.Companion companion = Result.INSTANCE;
                continuation4.resumeWith(Result.m517constructorimpl(new Pair(false, 0)));
            }
        }));
        String timeToNumber = DateTimeUtilsSDK.INSTANCE.formatTimeToNumber(new Date());
        String myDeviceId = AppFuncSDKKt.getMyDeviceId(context);
        UserManagerSDK userManagerSDK = new UserManagerSDK(context);
        ConfigModel config = userManagerSDK.getConfig();
        if (config != null) {
            UserModel user = userManagerSDK.getUser();
            if (user != null) {
                String versionCodeGame = SDKManager.INSTANCE.getVersionCodeGame();
                String versionCodeGame2 = SDKManager.INSTANCE.getVersionCodeGame();
                String versionNameGame = SDKManager.INSTANCE.getVersionNameGame();
                String packageNameGame = SDKManager.INSTANCE.getPackageNameGame();
                String str = config.getDomainApi() + "/" + config.getUrlGetUserToken();
                String string = context.getString(R.string.APP_KEY);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                objCallAPI = verifyPhoneSDKManager.callAPI(new DataGetUserByAccessTokenPostAPI(versionCodeGame, versionCodeGame2, versionNameGame, packageNameGame, str, string, user.getAccessToken(), myDeviceId, null, AppFuncSDKKt.getLocalIpAddress(), "android", timeToNumber, HashUtilsSDK.INSTANCE.getHashCodeGetUser(context, user.getAccessToken(), timeToNumber), SessionManagerSDK.INSTANCE.getInstance().getSessionDataCPCode(), 256, null));
                if (objCallAPI == null) {
                    Result.Companion companion = Result.INSTANCE;
                    safeContinuation2.resumeWith(Result.m517constructorimpl(new Pair(Boxing.boxBoolean(false), Boxing.boxInt(0))));
                    objCallAPI = Unit.INSTANCE;
                }
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                safeContinuation2.resumeWith(Result.m517constructorimpl(new Pair(Boxing.boxBoolean(false), Boxing.boxInt(0))));
                objCallAPI = Unit.INSTANCE;
            }
            if (objCallAPI == null) {
                Result.Companion companion3 = Result.INSTANCE;
                safeContinuation2.resumeWith(Result.m517constructorimpl(new Pair(Boxing.boxBoolean(false), Boxing.boxInt(0))));
                Unit unit = Unit.INSTANCE;
            }
        } else {
            Result.Companion companion4 = Result.INSTANCE;
            safeContinuation2.resumeWith(Result.m517constructorimpl(new Pair(Boxing.boxBoolean(false), Boxing.boxInt(0))));
            Unit unit2 = Unit.INSTANCE;
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
