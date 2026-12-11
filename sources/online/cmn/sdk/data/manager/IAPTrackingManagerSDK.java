package online.cmn.sdk.data.manager;

import android.app.Application;
import com.google.gson.Gson;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import online.cmn.sdk.R;
import online.cmn.sdk.data.model.ChargeToGameModel;
import online.cmn.sdk.data.model.ConfigModel;
import online.cmn.sdk.data.model.data_api.DataIAPTrackPostAPI;
import online.cmn.sdk.ui.SDKManager;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.DateTimeUtilsSDK;
import online.cmn.sdk.utils.HashUtilsSDK;

/* JADX INFO: compiled from: IAPTrackingManagerSDK.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lonline/cmn/sdk/data/manager/IAPTrackingManagerSDK;", "", "<init>", "()V", "postIAPTracking", "", "application", "Landroid/app/Application;", "itemChargeToGame", "Lonline/cmn/sdk/data/model/ChargeToGameModel;", "(Landroid/app/Application;Lonline/cmn/sdk/data/model/ChargeToGameModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IAPTrackingManagerSDK {
    public static final IAPTrackingManagerSDK INSTANCE = new IAPTrackingManagerSDK();

    private IAPTrackingManagerSDK() {
    }

    public static /* synthetic */ Object postIAPTracking$default(IAPTrackingManagerSDK iAPTrackingManagerSDK, Application application, ChargeToGameModel chargeToGameModel, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            chargeToGameModel = null;
        }
        return iAPTrackingManagerSDK.postIAPTracking(application, chargeToGameModel, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x010a A[Catch: Exception -> 0x011a, TRY_LEAVE, TryCatch #0 {Exception -> 0x011a, blocks: (B:3:0x000f, B:5:0x001d, B:7:0x003f, B:9:0x0075, B:11:0x008c, B:10:0x0083, B:12:0x00f9, B:14:0x010a), top: B:21:0x000f }] */
    public final Object postIAPTracking(Application application, ChargeToGameModel chargeToGameModel, Continuation<? super Boolean> continuation) {
        Object objLaunch$default;
        String json;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        SafeContinuation safeContinuation2 = safeContinuation;
        try {
            ConfigModel config = new UserManagerSDK(application).getConfig();
            if (config != null) {
                String timeToNumber = DateTimeUtilsSDK.INSTANCE.formatTimeToNumber(new Date());
                String localIpAddress = AppFuncSDKKt.getLocalIpAddress();
                List<ChargeToGameModel> sessionChargeToGame = SessionManagerSDK.INSTANCE.getInstance().getSessionChargeToGame();
                if (!sessionChargeToGame.isEmpty()) {
                    String str = config.getDomainApi() + "/" + config.getUrlIAPTrack();
                    String versionCodeGame = SDKManager.INSTANCE.getVersionCodeGame();
                    String versionCodeGame2 = SDKManager.INSTANCE.getVersionCodeGame();
                    String versionNameGame = SDKManager.INSTANCE.getVersionNameGame();
                    String packageNameGame = SDKManager.INSTANCE.getPackageNameGame();
                    if (chargeToGameModel != null) {
                        json = new Gson().toJson(CollectionsKt.listOf(chargeToGameModel));
                    } else {
                        json = new Gson().toJson(sessionChargeToGame);
                    }
                    Intrinsics.checkNotNullExpressionValue(json, "ifIsNotNull(...)");
                    String hashCodeIAPTrack = HashUtilsSDK.INSTANCE.getHashCodeIAPTrack(application, AppFuncSDKKt.getMyDeviceId(application), "android", localIpAddress, timeToNumber);
                    String string = application.getString(R.string.APP_KEY);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    objLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new IAPTrackingManagerSDK$postIAPTracking$2$1$1(new DataIAPTrackPostAPI(versionCodeGame, versionCodeGame2, versionNameGame, packageNameGame, str, string, SDKManager.INSTANCE.getVersionNameSDK(), localIpAddress, json, AppFuncSDKKt.getMyDeviceId(application), "android", timeToNumber, hashCodeIAPTrack, SessionManagerSDK.INSTANCE.getInstance().getSessionDataCPCode()), safeContinuation2, null), 3, null);
                } else {
                    Result.Companion companion = Result.INSTANCE;
                    safeContinuation2.resumeWith(Result.m517constructorimpl(Boxing.boxBoolean(false)));
                    objLaunch$default = Unit.INSTANCE;
                }
                if (objLaunch$default == null) {
                    Result.Companion companion2 = Result.INSTANCE;
                    safeContinuation2.resumeWith(Result.m517constructorimpl(Boxing.boxBoolean(false)));
                    Unit unit = Unit.INSTANCE;
                }
            } else {
                Result.Companion companion3 = Result.INSTANCE;
                safeContinuation2.resumeWith(Result.m517constructorimpl(Boxing.boxBoolean(false)));
                Unit unit2 = Unit.INSTANCE;
            }
        } catch (Exception unused) {
            Result.Companion companion4 = Result.INSTANCE;
            safeContinuation2.resumeWith(Result.m517constructorimpl(Boxing.boxBoolean(false)));
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
