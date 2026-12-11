package online.cmn.sdk.data.manager;

import androidx.exifinterface.media.ExifInterface;
import com.hz.main.GameText;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import online.cmn.sdk.data.model.UserModel;
import online.cmn.sdk.data.model.data_api.DataGetUserByAccessTokenPostAPI;
import online.cmn.sdk.data.network.utils_network.BaseServiceKt;
import online.cmn.sdk.data.network.utils_network.Resource;
import online.cmn.sdk.data.network.utils_network.ServiceResponse;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\u0006\u0010\u0005\u001a\u0002H\u0002H\u008a@¨\u0006\u0006"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "online.cmn.sdk.data.manager.PhoneVerificationManagerSDK$VerifyPhoneSDKManager$special$$inlined$flatMapLatest$1", f = "PhoneVerificationManagerSDK.kt", i = {0, 0}, l = {GameText.TI_SYSTEM_CHAT_SET}, m = "invokeSuspend", n = {"$this$transformLatest", "it"}, s = {"L$0", "L$1"}, v = 1)
public final class PhoneVerificationManagerSDK$VerifyPhoneSDKManager$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super Resource<ServiceResponse<UserModel>>>, DataGetUserByAccessTokenPostAPI, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public PhoneVerificationManagerSDK$VerifyPhoneSDKManager$special$$inlined$flatMapLatest$1(Continuation continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super Resource<ServiceResponse<UserModel>>> flowCollector, DataGetUserByAccessTokenPostAPI dataGetUserByAccessTokenPostAPI, Continuation<? super Unit> continuation) {
        PhoneVerificationManagerSDK$VerifyPhoneSDKManager$special$$inlined$flatMapLatest$1 phoneVerificationManagerSDK$VerifyPhoneSDKManager$special$$inlined$flatMapLatest$1 = new PhoneVerificationManagerSDK$VerifyPhoneSDKManager$special$$inlined$flatMapLatest$1(continuation);
        phoneVerificationManagerSDK$VerifyPhoneSDKManager$special$$inlined$flatMapLatest$1.L$0 = flowCollector;
        phoneVerificationManagerSDK$VerifyPhoneSDKManager$special$$inlined$flatMapLatest$1.L$1 = dataGetUserByAccessTokenPostAPI;
        return phoneVerificationManagerSDK$VerifyPhoneSDKManager$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object obj2 = this.L$1;
            Flow flowCallAPIServiceFlow$default = BaseServiceKt.callAPIServiceFlow$default(new PhoneVerificationManagerSDK$VerifyPhoneSDKManager$response$2$1((DataGetUserByAccessTokenPostAPI) obj2, null), 0L, 2, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowCallAPIServiceFlow$default, this) == coroutine_suspended) {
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
