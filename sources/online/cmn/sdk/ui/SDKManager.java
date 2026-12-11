package online.cmn.sdk.ui;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustAttribution;
import com.adjust.sdk.AdjustConfig;
import com.adjust.sdk.AdjustEventFailure;
import com.adjust.sdk.AdjustEventSuccess;
import com.adjust.sdk.AdjustSessionFailure;
import com.adjust.sdk.AdjustSessionSuccess;
import com.adjust.sdk.LogLevel;
import com.adjust.sdk.OnAttributionChangedListener;
import com.adjust.sdk.OnEventTrackingFailedListener;
import com.adjust.sdk.OnEventTrackingSucceededListener;
import com.adjust.sdk.OnSessionTrackingFailedListener;
import com.adjust.sdk.OnSessionTrackingSucceededListener;
import com.facebook.FacebookSdk;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.AppEventsLogger;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewException;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;
import com.google.android.play.core.review.ReviewManagerFactory;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.FirebaseMessaging;
import com.hz.ui.UIDefine;
import com.onesignal.OneSignal;
import com.onesignal.notifications.INotificationsManager;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import online.cmn.sdk.R;
import online.cmn.sdk.data.manager.AnalyticsAppManagerSDK;
import online.cmn.sdk.data.manager.IAPTrackingManagerSDK;
import online.cmn.sdk.data.manager.LogRoleManagerSDK;
import online.cmn.sdk.data.manager.PhoneVerificationManagerSDK;
import online.cmn.sdk.data.manager.SessionDataChargeSDK;
import online.cmn.sdk.data.manager.SessionManagerSDK;
import online.cmn.sdk.data.manager.UserManagerSDK;
import online.cmn.sdk.data.manager.WebViewManager;
import online.cmn.sdk.data.model.ChargeToGameResultModel;
import online.cmn.sdk.data.model.CheckUpdateModel;
import online.cmn.sdk.data.model.ConfigModel;
import online.cmn.sdk.data.model.UserModel;
import online.cmn.sdk.data.model.data_api.DataCheckUpdatePostAPI;
import online.cmn.sdk.data.network.utils_network.Resource;
import online.cmn.sdk.data.network.utils_network.ResourceKt;
import online.cmn.sdk.data.network.utils_network.ServiceResponse;
import online.cmn.sdk.fcm.MyNotificationOpenedHandler;
import online.cmn.sdk.ui.main.activity.MainSDKActivity;
import online.cmn.sdk.ui.main.activity.PaymentSDKActivity;
import online.cmn.sdk.utils.AdjustUtilsSDK;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.AppMessage;
import online.cmn.sdk.utils.ConstantSDK;
import online.cmn.sdk.utils.DateTimeUtilsSDK;
import online.cmn.sdk.utils.ExtensionsSDKKt;
import online.cmn.sdk.utils.HashUtilsSDK;
import org.koin.android.ext.koin.KoinExtKt;
import org.koin.core.KoinApplication;
import org.koin.core.context.GlobalContextKt;

/* JADX INFO: compiled from: SDKManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001:\u0005ijklmB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u00102\u001a\u00020/J\u0006\u00103\u001a\u00020/J\u0006\u00104\u001a\u00020/J\u000e\u00105\u001a\u0002062\u0006\u00107\u001a\u000208J\u0010\u00109\u001a\u0002062\u0006\u00107\u001a\u000208H\u0002J\u0010\u0010:\u001a\u0002062\u0006\u00107\u001a\u000208H\u0002J\u0010\u0010;\u001a\u0002062\u0006\u00107\u001a\u000208H\u0002J\u0010\u0010<\u001a\u0002062\u0006\u00107\u001a\u000208H\u0002J\u001e\u0010=\u001a\u0002062\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020/2\u0006\u0010A\u001a\u00020BJ\u0006\u0010C\u001a\u00020/J\u0006\u0010D\u001a\u00020/J\u000e\u0010E\u001a\u0002062\u0006\u0010>\u001a\u00020?J\u0018\u0010F\u001a\u0002062\u0006\u0010G\u001a\u00020H2\b\u0010I\u001a\u0004\u0018\u00010\u0017J\u000e\u0010J\u001a\u0002062\u0006\u0010>\u001a\u00020?J:\u0010K\u001a\u0002062\u0006\u0010>\u001a\u00020?2\u0006\u0010L\u001a\u00020/2\u0006\u0010M\u001a\u00020/2\u0006\u0010N\u001a\u00020/2\n\b\u0002\u0010O\u001a\u0004\u0018\u00010/2\u0006\u0010I\u001a\u00020\u001fJ\u0018\u0010P\u001a\u0002062\u0006\u0010>\u001a\u00020?2\b\u0010I\u001a\u0004\u0018\u00010\u0019J\u001e\u0010Q\u001a\u0002062\u0006\u0010G\u001a\u00020H2\u0006\u0010R\u001a\u00020\u00052\u0006\u0010I\u001a\u00020\u0019J(\u0010S\u001a\u0002062\u0006\u0010G\u001a\u00020H2\u0006\u0010T\u001a\u00020U2\b\b\u0002\u0010V\u001a\u00020\u00052\u0006\u0010I\u001a\u00020%J(\u0010W\u001a\u0002062\u0006\u0010G\u001a\u00020H2\u0006\u0010T\u001a\u00020U2\u0006\u0010X\u001a\u00020\u00052\b\u0010I\u001a\u0004\u0018\u00010\u0019J\u001e\u0010[\u001a\u0002062\u0006\u0010>\u001a\u00020?2\u0006\u0010T\u001a\u00020U2\u0006\u0010\\\u001a\u00020]J\u0010\u0010^\u001a\u0002062\u0006\u0010>\u001a\u00020?H\u0002J\u000e\u0010_\u001a\u0002062\u0006\u0010>\u001a\u00020?J&\u0010`\u001a\u0002062\u0006\u0010>\u001a\u00020?2\u0006\u0010a\u001a\u00020/2\u0006\u0010b\u001a\u00020/2\u0006\u0010N\u001a\u00020/J&\u0010c\u001a\u0002062\u0006\u0010>\u001a\u00020?2\u0006\u0010a\u001a\u00020/2\u0006\u0010b\u001a\u00020/2\u0006\u0010N\u001a\u00020/J\u000e\u0010d\u001a\u0002062\u0006\u0010e\u001a\u00020/J\u000e\u0010f\u001a\u0002062\u0006\u0010e\u001a\u00020/J\u0010\u0010g\u001a\u0002062\u0006\u00107\u001a\u000208H\u0002J\b\u0010h\u001a\u000206H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0006\"\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\bR\u001a\u0010\u0011\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020ZX\u0082T¢\u0006\u0002\n\u0000¨\u0006n"}, d2 = {"Lonline/cmn/sdk/ui/SDKManager;", "", "<init>", "()V", "isShowPopupLoginSuccess", "", "()Z", "setShowPopupLoginSuccess", "(Z)V", "isShowPopupRegisterSuccess", "setShowPopupRegisterSuccess", "isShowPopupSyncAccountSuccess", "setShowPopupSyncAccountSuccess", "isShowPopupPaymentSuccess", "setShowPopupPaymentSuccess", "isCallLoginWhenLogout", "setCallLoginWhenLogout", "isShowPopupRefreshUserSuccess", "setShowPopupRefreshUserSuccess", "initialized", "userManager", "Lonline/cmn/sdk/data/manager/UserManagerSDK;", "feedBackCallback", "Lonline/cmn/sdk/ui/SDKManager$FeedbackAppCallback;", "authCallback", "Lonline/cmn/sdk/ui/SDKManager$AuthCallback;", "getAuthCallback$sdk_release", "()Lonline/cmn/sdk/ui/SDKManager$AuthCallback;", "setAuthCallback$sdk_release", "(Lonline/cmn/sdk/ui/SDKManager$AuthCallback;)V", "paymentCallback", "Lonline/cmn/sdk/ui/SDKManager$PaymentCallback;", "getPaymentCallback$sdk_release", "()Lonline/cmn/sdk/ui/SDKManager$PaymentCallback;", "setPaymentCallback$sdk_release", "(Lonline/cmn/sdk/ui/SDKManager$PaymentCallback;)V", "checkUpdateCallback", "Lonline/cmn/sdk/ui/SDKManager$CheckUpdateCallback;", "getCheckUpdateCallback$sdk_release", "()Lonline/cmn/sdk/ui/SDKManager$CheckUpdateCallback;", "setCheckUpdateCallback$sdk_release", "(Lonline/cmn/sdk/ui/SDKManager$CheckUpdateCallback;)V", "reviewManager", "Lcom/google/android/play/core/review/ReviewManager;", "analyticsAppManager", "Lonline/cmn/sdk/data/manager/AnalyticsAppManagerSDK;", "versionCodeGame", "", "versionNameGame", "packageNameGame", "getVersionCodeGame", "getVersionNameGame", "getPackageNameGame", "initSDK", "", "application", "Landroid/app/Application;", "initRateApp", "initSessionData", "initOneSignal", "initFacebookSdk", "addEventFirebaseSDK", "context", "Landroid/content/Context;", "nameOfEvent", "params", "Landroid/os/Bundle;", "getVersionNameSDK", "getVersionCodeSDK", "debugLog", "feedbackApp", "activity", "Landroid/app/Activity;", "callback", "showPopupEvent", "payment", "packageId", "orderId", "serverId", "otherData", FirebaseAnalytics.Event.LOGIN, "logout", "isShowConfirm", "checkUpdate", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "isUpdateInSDK", "checkVerifyOtp", "isVerifyInSDK", "MILLIS_IN_SECOND", "", "verifyPhone", "timeRepeat", "", "showPopupVerify", "showVipMemberBanner", "logRoleCreate", "roleId", "roleName", "logRoleLogin", "registerTopicFCM", "topic", "unRegisterTopicFCM", "initAdjust", "sdkInitialized", "SdkLifecycleCallbacks", "AuthCallback", "FeedbackAppCallback", "PaymentCallback", "CheckUpdateCallback", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SDKManager {
    private static final long MILLIS_IN_SECOND = 1000;
    private static AnalyticsAppManagerSDK analyticsAppManager;
    private static AuthCallback authCallback;
    private static CheckUpdateCallback checkUpdateCallback;
    private static FeedbackAppCallback feedBackCallback;
    private static boolean initialized;
    private static boolean isCallLoginWhenLogout;
    private static boolean isShowPopupLoginSuccess;
    private static boolean isShowPopupPaymentSuccess;
    private static boolean isShowPopupRefreshUserSuccess;
    private static boolean isShowPopupRegisterSuccess;
    private static boolean isShowPopupSyncAccountSuccess;
    private static PaymentCallback paymentCallback;
    private static ReviewManager reviewManager;
    private static UserManagerSDK userManager;
    public static final SDKManager INSTANCE = new SDKManager();
    private static String versionCodeGame = "";
    private static String versionNameGame = "";
    private static String packageNameGame = "";

    /* JADX INFO: compiled from: SDKManager.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lonline/cmn/sdk/ui/SDKManager$CheckUpdateCallback;", "", "onCheckUpdateSuccess", "", "isShow", "", "data", "Lonline/cmn/sdk/data/model/CheckUpdateModel;", "onPlayGame", "onUpdate", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface CheckUpdateCallback {
        void onCheckUpdateSuccess(int isShow, CheckUpdateModel data);

        void onPlayGame();

        void onUpdate();
    }

    /* JADX INFO: compiled from: SDKManager.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lonline/cmn/sdk/ui/SDKManager$FeedbackAppCallback;", "", "onFeedbackAppResult", "", "result", "", "e", "", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface FeedbackAppCallback {
        void onFeedbackAppResult(boolean result, String e);
    }

    /* JADX INFO: compiled from: SDKManager.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lonline/cmn/sdk/ui/SDKManager$PaymentCallback;", "", "onPaymentSuccess", "", "chargeToGameResult", "Lonline/cmn/sdk/data/model/ChargeToGameResultModel;", "onPaymentFail", "e", "", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface PaymentCallback {
        void onPaymentFail(String e);

        void onPaymentSuccess(ChargeToGameResultModel chargeToGameResult);
    }

    private SDKManager() {
    }

    public final boolean isShowPopupLoginSuccess() {
        return isShowPopupLoginSuccess;
    }

    public final void setShowPopupLoginSuccess(boolean z) {
        isShowPopupLoginSuccess = z;
    }

    public final boolean isShowPopupRegisterSuccess() {
        return isShowPopupRegisterSuccess;
    }

    public final void setShowPopupRegisterSuccess(boolean z) {
        isShowPopupRegisterSuccess = z;
    }

    public final boolean isShowPopupSyncAccountSuccess() {
        return isShowPopupSyncAccountSuccess;
    }

    public final void setShowPopupSyncAccountSuccess(boolean z) {
        isShowPopupSyncAccountSuccess = z;
    }

    public final boolean isShowPopupPaymentSuccess() {
        return isShowPopupPaymentSuccess;
    }

    public final void setShowPopupPaymentSuccess(boolean z) {
        isShowPopupPaymentSuccess = z;
    }

    public final boolean isCallLoginWhenLogout() {
        return isCallLoginWhenLogout;
    }

    public final void setCallLoginWhenLogout(boolean z) {
        isCallLoginWhenLogout = z;
    }

    public final boolean isShowPopupRefreshUserSuccess() {
        return isShowPopupRefreshUserSuccess;
    }

    public final void setShowPopupRefreshUserSuccess(boolean z) {
        isShowPopupRefreshUserSuccess = z;
    }

    public final AuthCallback getAuthCallback$sdk_release() {
        return authCallback;
    }

    public final void setAuthCallback$sdk_release(AuthCallback authCallback2) {
        authCallback = authCallback2;
    }

    public final PaymentCallback getPaymentCallback$sdk_release() {
        return paymentCallback;
    }

    public final void setPaymentCallback$sdk_release(PaymentCallback paymentCallback2) {
        paymentCallback = paymentCallback2;
    }

    public final CheckUpdateCallback getCheckUpdateCallback$sdk_release() {
        return checkUpdateCallback;
    }

    public final void setCheckUpdateCallback$sdk_release(CheckUpdateCallback checkUpdateCallback2) {
        checkUpdateCallback = checkUpdateCallback2;
    }

    public final String getVersionCodeGame() {
        return versionCodeGame;
    }

    public final String getVersionNameGame() {
        return versionNameGame;
    }

    public final String getPackageNameGame() {
        return packageNameGame;
    }

    public final void initSDK(final Application application) throws PackageManager.NameNotFoundException {
        int longVersionCode;
        Intrinsics.checkNotNullParameter(application, "application");
        initialized = true;
        GlobalContextKt.stopKoin();
        GlobalContextKt.startKoin(new Function1() { // from class: online.cmn.sdk.ui.SDKManager$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SDKManager.initSDK$lambda$0(application, (KoinApplication) obj);
            }
        });
        String packageName = application.getPackageName();
        Intrinsics.checkNotNull(packageName);
        packageNameGame = packageName;
        PackageInfo packageInfo = application.getPackageManager().getPackageInfo(application.getPackageName(), 0);
        Intrinsics.checkNotNullExpressionValue(packageInfo, "getPackageInfo(...)");
        if (Build.VERSION.SDK_INT >= 28) {
            longVersionCode = (int) packageInfo.getLongVersionCode();
        } else {
            longVersionCode = packageInfo.versionCode;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(longVersionCode);
        versionCodeGame = sb.toString();
        versionNameGame = String.valueOf(application.getPackageManager().getPackageInfo(application.getPackageName(), 0).versionName);
        Application application2 = application;
        HashUtilsSDK.INSTANCE.init(application2);
        userManager = new UserManagerSDK(application2);
        initAdjust(application);
        initSessionData(application);
        initFacebookSdk(application);
        initOneSignal(application);
        initRateApp(application);
        AnalyticsAppManagerSDK analyticsAppManagerSDK = new AnalyticsAppManagerSDK(application2, AppFuncSDKKt.getMyDeviceId(application2));
        analyticsAppManager = analyticsAppManagerSDK;
        analyticsAppManagerSDK.setEventInitSDK();
        FirebaseApp.initializeApp(application2);
        registerTopicFCM(ConstantSDK.KeyTopicFCM.KeyAll);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass2(application, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initSDK$lambda$0(Application application, KoinApplication startKoin) {
        Intrinsics.checkNotNullParameter(startKoin, "$this$startKoin");
        KoinExtKt.androidLogger$default(startKoin, null, 1, null);
        KoinExtKt.androidContext(startKoin, application);
        startKoin.modules(CollectionsKt.listOf(ExtensionsSDKKt.getViewModelModule()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: online.cmn.sdk.ui.SDKManager$initSDK$2, reason: invalid class name */
    /* JADX INFO: compiled from: SDKManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "online.cmn.sdk.ui.SDKManager$initSDK$2", f = "SDKManager.kt", i = {}, l = {177}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Application $application;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Application application, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$application = application;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$application, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            UserManagerSDK userManagerSDK = null;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = IAPTrackingManagerSDK.INSTANCE.postIAPTracking(this.$application, null, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    SessionManagerSDK.INSTANCE.getInstance().handleClearAllItemChargeToGame();
                }
                UserManagerSDK userManagerSDK2 = SDKManager.userManager;
                if (userManagerSDK2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("userManager");
                } else {
                    userManagerSDK = userManagerSDK2;
                }
                userManagerSDK.clearConfig();
            } catch (Exception e) {
                Log.e(ConstantSDK.LOG_TAG_ERROR, AppFuncSDKKt.checkNull(e.getMessage()));
            }
            return Unit.INSTANCE;
        }
    }

    private final void initRateApp(Application application) {
        reviewManager = ReviewManagerFactory.create(application);
    }

    private final void initSessionData(Application application) {
        Application application2 = application;
        SessionManagerSDK.INSTANCE.getInstance().init(application2);
        SessionDataChargeSDK.INSTANCE.getInstance().init(application2);
    }

    private final void initOneSignal(Application application) {
        String string = application.getString(R.string.onesignal_app_id);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        OneSignal.initWithContext(application, string);
        INotificationsManager notifications = OneSignal.getNotifications();
        Context baseContext = application.getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        notifications.mo474addClickListener(new MyNotificationOpenedHandler(baseContext));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C03241(null), 3, null);
    }

    /* JADX INFO: renamed from: online.cmn.sdk.ui.SDKManager$initOneSignal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SDKManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "online.cmn.sdk.ui.SDKManager$initOneSignal$1", f = "SDKManager.kt", i = {}, l = {201}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C03241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C03241(Continuation<? super C03241> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C03241(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C03241) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (OneSignal.getNotifications().requestPermission(true, this) == coroutine_suspended) {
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

    private final void initFacebookSdk(Application application) {
        FacebookSdk.setAutoLogAppEventsEnabled(true);
        AppEventsLogger.INSTANCE.activateApp(application);
    }

    public final void addEventFirebaseSDK(Context context, String nameOfEvent, Bundle params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nameOfEvent, "nameOfEvent");
        Intrinsics.checkNotNullParameter(params, "params");
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(context);
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        firebaseAnalytics.logEvent(nameOfEvent, params);
    }

    public final String getVersionNameSDK() {
        return "1.0.3";
    }

    public final String getVersionCodeSDK() {
        return "3";
    }

    public final void debugLog(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (SessionManagerSDK.INSTANCE.getInstance().getSessionIsDebugAPI()) {
            registerTopicFCM(ConstantSDK.KeyTopicFCM.KeyAll);
            unRegisterTopicFCM(ConstantSDK.KeyTopicFCM.KeyAndroidTest);
            SessionManagerSDK.INSTANCE.getInstance().setSessionIsDebugAPI(false);
            AppFuncSDKKt.toast$default(context, context.getString(R.string.close_function_log_debug) + " (1.0.3)", false, 2, (Object) null);
            return;
        }
        registerTopicFCM(ConstantSDK.KeyTopicFCM.KeyAndroidTest);
        registerTopicFCM(ConstantSDK.KeyTopicFCM.KeyAndroidTest);
        SessionManagerSDK.INSTANCE.getInstance().setSessionIsDebugAPI(true);
        AppFuncSDKKt.toast$default(context, context.getString(R.string.open_function_log_debug) + " (1.0.3)", false, 2, (Object) null);
    }

    public final void feedbackApp(final Activity activity, FeedbackAppCallback callback) throws Exception {
        Intrinsics.checkNotNullParameter(activity, "activity");
        sdkInitialized();
        AnalyticsAppManagerSDK analyticsAppManagerSDK = analyticsAppManager;
        AnalyticsAppManagerSDK analyticsAppManagerSDK2 = null;
        if (analyticsAppManagerSDK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsAppManager");
            analyticsAppManagerSDK = null;
        }
        analyticsAppManagerSDK.setEventClickFeedbackApp();
        AnalyticsAppManagerSDK analyticsAppManagerSDK3 = analyticsAppManager;
        if (analyticsAppManagerSDK3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsAppManager");
        } else {
            analyticsAppManagerSDK2 = analyticsAppManagerSDK3;
        }
        analyticsAppManagerSDK2.setEventCallSDK();
        feedBackCallback = callback;
        try {
            ReviewManager reviewManager2 = reviewManager;
            Intrinsics.checkNotNull(reviewManager2);
            Intrinsics.checkNotNull(reviewManager2.requestReviewFlow().addOnCompleteListener(new OnCompleteListener() { // from class: online.cmn.sdk.ui.SDKManager$$ExternalSyntheticLambda5
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    SDKManager.feedbackApp$lambda$0(activity, task);
                }
            }));
        } catch (Exception e) {
            FeedbackAppCallback feedbackAppCallback = feedBackCallback;
            if (feedbackAppCallback != null) {
                feedbackAppCallback.onFeedbackAppResult(false, AppFuncSDKKt.checkNull(e.getMessage()));
            }
            Log.e(ConstantSDK.LOG_TAG_ERROR, AppFuncSDKKt.checkNull(e.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void feedbackApp$lambda$0(Activity activity, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isSuccessful()) {
            ReviewInfo reviewInfo = (ReviewInfo) task.getResult();
            ReviewManager reviewManager2 = reviewManager;
            Intrinsics.checkNotNull(reviewManager2);
            reviewManager2.launchReviewFlow(activity, reviewInfo).addOnFailureListener(new OnFailureListener() { // from class: online.cmn.sdk.ui.SDKManager$$ExternalSyntheticLambda6
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    SDKManager.feedbackApp$lambda$0$0(exc);
                }
            }).addOnCompleteListener(new OnCompleteListener() { // from class: online.cmn.sdk.ui.SDKManager$$ExternalSyntheticLambda7
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task2) {
                    SDKManager.feedbackApp$lambda$0$1(task2);
                }
            });
            return;
        }
        Exception exception = task.getException();
        if (exception instanceof ReviewException) {
            int errorCode = ((ReviewException) exception).getErrorCode();
            FeedbackAppCallback feedbackAppCallback = feedBackCallback;
            if (feedbackAppCallback != null) {
                feedbackAppCallback.onFeedbackAppResult(false, String.valueOf(errorCode));
            }
        } else {
            FeedbackAppCallback feedbackAppCallback2 = feedBackCallback;
            if (feedbackAppCallback2 != null) {
                feedbackAppCallback2.onFeedbackAppResult(false, "In-App Request Failed");
            }
        }
        AppFuncSDKKt.logMsg("onFeedbackAppResult: false, In-App Request Failed");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void feedbackApp$lambda$0$0(Exception it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FeedbackAppCallback feedbackAppCallback = feedBackCallback;
        if (feedbackAppCallback != null) {
            feedbackAppCallback.onFeedbackAppResult(false, "Feedback Failed");
        }
        AppFuncSDKKt.logMsg("onFeedbackAppResult: false, Feedback Failed");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void feedbackApp$lambda$0$1(Task reviewTask) {
        Intrinsics.checkNotNullParameter(reviewTask, "reviewTask");
        if (reviewTask.isSuccessful()) {
            FeedbackAppCallback feedbackAppCallback = feedBackCallback;
            if (feedbackAppCallback != null) {
                feedbackAppCallback.onFeedbackAppResult(true, "Feedback Completed, Thank You!");
            }
            AppFuncSDKKt.logMsg("onFeedbackAppResult: true, Feedback Completed");
            return;
        }
        FeedbackAppCallback feedbackAppCallback2 = feedBackCallback;
        if (feedbackAppCallback2 != null) {
            feedbackAppCallback2.onFeedbackAppResult(false, "Feedback Dismissed");
        }
        AppFuncSDKKt.logMsg("onFeedbackAppResult: false, Feedback Dismissed");
    }

    public final void showPopupEvent(final Context context) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        sdkInitialized();
        AnalyticsAppManagerSDK analyticsAppManagerSDK = analyticsAppManager;
        if (analyticsAppManagerSDK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsAppManager");
            analyticsAppManagerSDK = null;
        }
        analyticsAppManagerSDK.setEventClickEvent();
        AnalyticsAppManagerSDK analyticsAppManagerSDK2 = analyticsAppManager;
        if (analyticsAppManagerSDK2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsAppManager");
            analyticsAppManagerSDK2 = null;
        }
        analyticsAppManagerSDK2.setEventCallSDK();
        UserManagerSDK userManagerSDK = userManager;
        if (userManagerSDK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userManager");
            userManagerSDK = null;
        }
        if (!userManagerSDK.isLogged()) {
            INSTANCE.login(context, null);
        } else {
            WebViewManager.INSTANCE.validateWebView(context, new WebViewManager.WebViewCallBack() { // from class: online.cmn.sdk.ui.SDKManager.showPopupEvent.1
                @Override // online.cmn.sdk.data.manager.WebViewManager.WebViewCallBack
                public void onWebViewReady() {
                    MainSDKActivity.INSTANCE.startMainSDKActivity(context, ConstantSDK.KeyScreen.keyScreenEvent);
                }

                @Override // online.cmn.sdk.data.manager.WebViewManager.WebViewCallBack
                public void onWebViewError(String message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    Context context2 = context;
                    Toast.makeText(context2, context2.getString(R.string.web_view_error), 1).show();
                }
            });
        }
    }

    public static /* synthetic */ void payment$default(SDKManager sDKManager, Context context, String str, String str2, String str3, String str4, PaymentCallback paymentCallback2, int i, Object obj) throws Exception {
        if ((i & 16) != 0) {
            str4 = null;
        }
        sDKManager.payment(context, str, str2, str3, str4, paymentCallback2);
    }

    public final void payment(Context context, String packageId, String orderId, String serverId, String otherData, PaymentCallback callback) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageId, "packageId");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(serverId, "serverId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        sdkInitialized();
        AdjustUtilsSDK adjustUtilsSDK = AdjustUtilsSDK.INSTANCE;
        String string = context.getString(R.string.ADJUST_EVENT_TOKEN_CLICK_PAYMENT);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        adjustUtilsSDK.adjustTrackEvent(string);
        AnalyticsAppManagerSDK analyticsAppManagerSDK = analyticsAppManager;
        if (analyticsAppManagerSDK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsAppManager");
            analyticsAppManagerSDK = null;
        }
        analyticsAppManagerSDK.setEventClickPayment();
        AnalyticsAppManagerSDK analyticsAppManagerSDK2 = analyticsAppManager;
        if (analyticsAppManagerSDK2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsAppManager");
            analyticsAppManagerSDK2 = null;
        }
        analyticsAppManagerSDK2.setEventCallSDK();
        paymentCallback = callback;
        UserManagerSDK userManagerSDK = userManager;
        if (userManagerSDK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userManager");
            userManagerSDK = null;
        }
        if (!userManagerSDK.isLogged()) {
            INSTANCE.login(context, null);
        } else {
            PaymentSDKActivity.INSTANCE.startPaymentActivity(context, packageId, orderId, serverId, otherData);
        }
    }

    public final void login(Context context, AuthCallback callback) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        sdkInitialized();
        authCallback = callback;
        AdjustUtilsSDK adjustUtilsSDK = AdjustUtilsSDK.INSTANCE;
        String string = context.getString(R.string.ADJUST_EVENT_TOKEN_CLICK_LOGIN);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        adjustUtilsSDK.adjustTrackEvent(string);
        AnalyticsAppManagerSDK analyticsAppManagerSDK = analyticsAppManager;
        AnalyticsAppManagerSDK analyticsAppManagerSDK2 = null;
        if (analyticsAppManagerSDK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsAppManager");
            analyticsAppManagerSDK = null;
        }
        analyticsAppManagerSDK.setEventClickLogin();
        AnalyticsAppManagerSDK analyticsAppManagerSDK3 = analyticsAppManager;
        if (analyticsAppManagerSDK3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsAppManager");
        } else {
            analyticsAppManagerSDK2 = analyticsAppManagerSDK3;
        }
        analyticsAppManagerSDK2.setEventCallSDK();
        MainSDKActivity.INSTANCE.startMainSDKActivity(context, ConstantSDK.KeyScreen.keyScreenLogin);
    }

    public final void logout(final Activity activity, boolean isShowConfirm, final AuthCallback callback) throws Exception {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        sdkInitialized();
        AnalyticsAppManagerSDK analyticsAppManagerSDK = analyticsAppManager;
        UserManagerSDK userManagerSDK = null;
        if (analyticsAppManagerSDK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsAppManager");
            analyticsAppManagerSDK = null;
        }
        analyticsAppManagerSDK.setEventClickLogout();
        AnalyticsAppManagerSDK analyticsAppManagerSDK2 = analyticsAppManager;
        if (analyticsAppManagerSDK2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsAppManager");
            analyticsAppManagerSDK2 = null;
        }
        analyticsAppManagerSDK2.setEventCallSDK();
        authCallback = callback;
        UserManagerSDK userManagerSDK2 = userManager;
        if (userManagerSDK2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userManager");
            userManagerSDK2 = null;
        }
        if (!userManagerSDK2.isLogged()) {
            Toast.makeText(activity, activity.getString(R.string.you_are_not_login), 0).show();
            callback.onLogoutResult(false);
            return;
        }
        if (!isShowConfirm) {
            UserManagerSDK userManagerSDK3 = userManager;
            if (userManagerSDK3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("userManager");
            } else {
                userManagerSDK = userManagerSDK3;
            }
            userManagerSDK.logout();
            callback.onLogoutResult(true);
            if (isCallLoginWhenLogout) {
                login(activity, callback);
            }
            AppFuncSDKKt.logMsg("logoutSuccess");
            return;
        }
        AppMessage.ShowMessageConfirm showMessageConfirm = new AppMessage.ShowMessageConfirm(activity, null, null, null, null, null, 62, null);
        String string = activity.getString(R.string.notification);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        showMessageConfirm.setTitle(string);
        String string2 = activity.getString(R.string.you_want_to_logout_your_account);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        showMessageConfirm.setMessage(string2);
        String string3 = activity.getString(R.string.confirm);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        showMessageConfirm.setTextConfirm(string3);
        String string4 = activity.getString(R.string.cancel);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        showMessageConfirm.setTextCancel(string4);
        showMessageConfirm.setListener(new AppMessage.EventMessage() { // from class: online.cmn.sdk.ui.SDKManager$logout$1$1
            @Override // online.cmn.sdk.utils.AppMessage.EventMessage
            public void onClickConfirm() throws Exception {
                AppMessage.EventMessage.CC.$default$onClickConfirm(this);
                UserManagerSDK userManagerSDK4 = SDKManager.userManager;
                if (userManagerSDK4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("userManager");
                    userManagerSDK4 = null;
                }
                userManagerSDK4.logout();
                callback.onLogoutResult(true);
                if (SDKManager.INSTANCE.isCallLoginWhenLogout()) {
                    SDKManager.INSTANCE.login(activity, callback);
                }
            }

            @Override // online.cmn.sdk.utils.AppMessage.EventMessage
            public void onClickCancel() {
                AppMessage.EventMessage.CC.$default$onClickCancel(this);
                callback.onLogoutResult(false);
            }
        });
        showMessageConfirm.show();
    }

    public static /* synthetic */ void checkUpdate$default(SDKManager sDKManager, Activity activity, LifecycleOwner lifecycleOwner, boolean z, CheckUpdateCallback checkUpdateCallback2, int i, Object obj) throws Exception {
        if ((i & 4) != 0) {
            z = true;
        }
        sDKManager.checkUpdate(activity, lifecycleOwner, z, checkUpdateCallback2);
    }

    private static final void checkUpdate$showPopupUpdate(Activity activity, CheckUpdateModel checkUpdateModel) {
        AppMessage.ShowPopupCheckUpdate.Builder builder = new AppMessage.ShowPopupCheckUpdate.Builder(activity, null, null, null, null, null, null, 126, null);
        String string = activity.getString(R.string.notification);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        builder.setTitle(string).setMessage(AppFuncSDKKt.checkNull(checkUpdateModel.getDesc())).setListButtonAction(checkUpdateModel.getButton()).setListener(new AppMessage.EventPopup() { // from class: online.cmn.sdk.ui.SDKManager$checkUpdate$showPopupUpdate$1
            @Override // online.cmn.sdk.utils.AppMessage.EventPopup
            public void onClick(boolean isUpdate) {
                AppMessage.EventPopup.CC.$default$onClick(this, isUpdate);
                if (isUpdate) {
                    SDKManager.CheckUpdateCallback checkUpdateCallback$sdk_release = SDKManager.INSTANCE.getCheckUpdateCallback$sdk_release();
                    if (checkUpdateCallback$sdk_release != null) {
                        checkUpdateCallback$sdk_release.onUpdate();
                        return;
                    }
                    return;
                }
                SDKManager.CheckUpdateCallback checkUpdateCallback$sdk_release2 = SDKManager.INSTANCE.getCheckUpdateCallback$sdk_release();
                if (checkUpdateCallback$sdk_release2 != null) {
                    checkUpdateCallback$sdk_release2.onPlayGame();
                }
            }

            @Override // online.cmn.sdk.utils.AppMessage.EventPopup
            public void onClosePopup() {
                AppMessage.EventPopup.CC.$default$onClosePopup(this);
                SDKManager.CheckUpdateCallback checkUpdateCallback$sdk_release = SDKManager.INSTANCE.getCheckUpdateCallback$sdk_release();
                if (checkUpdateCallback$sdk_release != null) {
                    checkUpdateCallback$sdk_release.onPlayGame();
                }
            }
        }).build();
    }

    /* JADX INFO: compiled from: SDKManager.kt */
    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rJ\u0013\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"online/cmn/sdk/ui/SDKManager$checkUpdate$CheckUpdateSDKManager", "", "<init>", "()V", "requestChannel", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lonline/cmn/sdk/data/model/data_api/DataCheckUpdatePostAPI;", "response", "Landroidx/lifecycle/LiveData;", "Lonline/cmn/sdk/data/network/utils_network/Resource;", "Lonline/cmn/sdk/data/network/utils_network/ServiceResponse;", "Lonline/cmn/sdk/data/model/CheckUpdateModel;", "reset", "", "callAPI", "dataPostAPI", "(Lonline/cmn/sdk/data/model/data_api/DataCheckUpdatePostAPI;)Lonline/cmn/sdk/ui/SDKManager$checkUpdate$CheckUpdateSDKManager;", "getResponse", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CheckUpdateSDKManager {
        private final MutableStateFlow<DataCheckUpdatePostAPI> requestChannel;
        private LiveData<Resource<ServiceResponse<CheckUpdateModel>>> response;

        public CheckUpdateSDKManager() {
            MutableStateFlow<DataCheckUpdatePostAPI> MutableStateFlow = StateFlowKt.MutableStateFlow(new DataCheckUpdatePostAPI(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null));
            this.requestChannel = MutableStateFlow;
            final MutableStateFlow<DataCheckUpdatePostAPI> mutableStateFlow = MutableStateFlow;
            this.response = FlowLiveDataConversions.asLiveData$default(FlowKt.transformLatest(new Flow<DataCheckUpdatePostAPI>() { // from class: online.cmn.sdk.ui.SDKManager$checkUpdate$CheckUpdateSDKManager$special$$inlined$filter$1
                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super DataCheckUpdatePostAPI> flowCollector, Continuation continuation) {
                    Object objCollect = mutableStateFlow.collect(new AnonymousClass2(flowCollector), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: online.cmn.sdk.ui.SDKManager$checkUpdate$CheckUpdateSDKManager$special$$inlined$filter$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, k = 3, mv = {2, 2, 0}, xi = 48)
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ FlowCollector $this_unsafeFlow;

                    /* JADX INFO: renamed from: online.cmn.sdk.ui.SDKManager$checkUpdate$CheckUpdateSDKManager$special$$inlined$filter$1$2$1, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                    @DebugMetadata(c = "online.cmn.sdk.ui.SDKManager$checkUpdate$CheckUpdateSDKManager$special$$inlined$filter$1$2", f = "SDKManager.kt", i = {0, 0, 0, 0, 0}, l = {UIDefine.TYPE_WISH_LIST}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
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
                            DataCheckUpdatePostAPI dataCheckUpdatePostAPI = (DataCheckUpdatePostAPI) obj;
                            if (AppFuncSDKKt.filterParamsAPI(dataCheckUpdatePostAPI.getAppKey(), dataCheckUpdatePostAPI.getUrl())) {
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
            }, new SDKManager$checkUpdate$CheckUpdateSDKManager$special$$inlined$flatMapLatest$1(null)), (CoroutineContext) null, 0L, 3, (Object) null);
        }

        public final void reset() {
            this.requestChannel.setValue(new DataCheckUpdatePostAPI(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null));
        }

        public final CheckUpdateSDKManager callAPI(DataCheckUpdatePostAPI dataPostAPI) {
            Intrinsics.checkNotNullParameter(dataPostAPI, "dataPostAPI");
            this.requestChannel.setValue(dataPostAPI);
            return this;
        }

        public final LiveData<Resource<ServiceResponse<CheckUpdateModel>>> getResponse() {
            return this.response;
        }
    }

    public final void checkUpdate(final Activity activity, LifecycleOwner lifecycleOwner, final boolean isUpdateInSDK, CheckUpdateCallback callback) throws Exception {
        int longVersionCode;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(callback, "callback");
        sdkInitialized();
        checkUpdateCallback = callback;
        AnalyticsAppManagerSDK analyticsAppManagerSDK = analyticsAppManager;
        AnalyticsAppManagerSDK analyticsAppManagerSDK2 = null;
        if (analyticsAppManagerSDK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsAppManager");
            analyticsAppManagerSDK = null;
        }
        analyticsAppManagerSDK.setEventCallCheckUpdate();
        AnalyticsAppManagerSDK analyticsAppManagerSDK3 = analyticsAppManager;
        if (analyticsAppManagerSDK3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsAppManager");
        } else {
            analyticsAppManagerSDK2 = analyticsAppManagerSDK3;
        }
        analyticsAppManagerSDK2.setEventCallSDK();
        final CheckUpdateSDKManager checkUpdateSDKManager = new CheckUpdateSDKManager();
        checkUpdateSDKManager.getResponse().observe(lifecycleOwner, new Observer() { // from class: online.cmn.sdk.ui.SDKManager$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SDKManager.checkUpdate$lambda$0(checkUpdateSDKManager, isUpdateInSDK, activity, (Resource) obj);
            }
        });
        String packageName = activity.getPackageName();
        PackageInfo packageInfo = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 0);
        Intrinsics.checkNotNullExpressionValue(packageInfo, "getPackageInfo(...)");
        if (Build.VERSION.SDK_INT >= 28) {
            longVersionCode = (int) packageInfo.getLongVersionCode();
        } else {
            longVersionCode = packageInfo.versionCode;
        }
        String versionNameSDK = getVersionNameSDK();
        String timeToNumber = DateTimeUtilsSDK.INSTANCE.formatTimeToNumber(new Date());
        SDKManager sDKManager = INSTANCE;
        String versionCodeGame2 = sDKManager.getVersionCodeGame();
        String versionNameGame2 = sDKManager.getVersionNameGame();
        String packageNameGame2 = sDKManager.getPackageNameGame();
        String string = activity.getString(R.string.URL_CHECK_UPDATE);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String strCheckNull = AppFuncSDKKt.checkNull(versionNameSDK);
        String strCheckNull2 = AppFuncSDKKt.checkNull(String.valueOf(longVersionCode));
        String string2 = activity.getString(R.string.APP_KEY);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        Intrinsics.checkNotNull(packageName);
        Activity activity2 = activity;
        String myDeviceId = AppFuncSDKKt.getMyDeviceId(activity2);
        String sessionDataCPCode = SessionManagerSDK.INSTANCE.getInstance().getSessionDataCPCode();
        HashUtilsSDK hashUtilsSDK = HashUtilsSDK.INSTANCE;
        String string3 = activity.getString(R.string.APP_KEY);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        checkUpdateSDKManager.callAPI(new DataCheckUpdatePostAPI(versionCodeGame2, versionNameGame2, packageNameGame2, string, string2, strCheckNull, strCheckNull2, packageName, myDeviceId, AppFuncSDKKt.getLocalIpAddress(), "android", timeToNumber, hashUtilsSDK.getHashCodeGetCheckUpdate(activity2, string3, AppFuncSDKKt.checkNull(versionNameSDK), AppFuncSDKKt.checkNull(String.valueOf(longVersionCode)), "android", timeToNumber), sessionDataCPCode));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkUpdate$lambda$0(CheckUpdateSDKManager checkUpdateSDKManager, final boolean z, final Activity activity, Resource resource) {
        int status = resource.getStatus();
        if (status == 90) {
            Intrinsics.checkNotNull(resource);
            ResourceKt.getResponse(resource, new Function1() { // from class: online.cmn.sdk.ui.SDKManager$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SDKManager.checkUpdate$lambda$0$0(z, activity, (ServiceResponse) obj);
                }
            }, new Function0() { // from class: online.cmn.sdk.ui.SDKManager$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SDKManager.checkUpdate$lambda$0$1();
                }
            });
            checkUpdateSDKManager.reset();
        } else {
            if (status != 92) {
                return;
            }
            CheckUpdateCallback checkUpdateCallback2 = checkUpdateCallback;
            if (checkUpdateCallback2 != null) {
                checkUpdateCallback2.onPlayGame();
            }
            checkUpdateSDKManager.reset();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit checkUpdate$lambda$0$0(boolean z, Activity activity, ServiceResponse responseData) {
        Intrinsics.checkNotNullParameter(responseData, "responseData");
        if (z) {
            int iIsShow = ((CheckUpdateModel) responseData.getData()).isShow();
            if (iIsShow == 1 || iIsShow == 2) {
                checkUpdate$showPopupUpdate(activity, (CheckUpdateModel) responseData.getData());
                return Unit.INSTANCE;
            }
            CheckUpdateCallback checkUpdateCallback2 = checkUpdateCallback;
            if (checkUpdateCallback2 == null) {
                return null;
            }
            checkUpdateCallback2.onPlayGame();
            return Unit.INSTANCE;
        }
        CheckUpdateCallback checkUpdateCallback3 = checkUpdateCallback;
        if (checkUpdateCallback3 == null) {
            return null;
        }
        checkUpdateCallback3.onCheckUpdateSuccess(((CheckUpdateModel) responseData.getData()).isShow(), (CheckUpdateModel) responseData.getData());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit checkUpdate$lambda$0$1() {
        CheckUpdateCallback checkUpdateCallback2 = checkUpdateCallback;
        if (checkUpdateCallback2 == null) {
            return null;
        }
        checkUpdateCallback2.onPlayGame();
        return Unit.INSTANCE;
    }

    public final void checkVerifyOtp(Activity activity, LifecycleOwner lifecycleOwner, boolean isVerifyInSDK, AuthCallback callback) throws Exception {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        sdkInitialized();
        AnalyticsAppManagerSDK analyticsAppManagerSDK = analyticsAppManager;
        UserManagerSDK userManagerSDK = null;
        if (analyticsAppManagerSDK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsAppManager");
            analyticsAppManagerSDK = null;
        }
        analyticsAppManagerSDK.setEventCheckVerifyOTP();
        AnalyticsAppManagerSDK analyticsAppManagerSDK2 = analyticsAppManager;
        if (analyticsAppManagerSDK2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsAppManager");
            analyticsAppManagerSDK2 = null;
        }
        analyticsAppManagerSDK2.setEventCallSDK();
        authCallback = callback;
        Context applicationContext = activity.getApplicationContext();
        UserManagerSDK userManagerSDK2 = userManager;
        if (userManagerSDK2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userManager");
        } else {
            userManagerSDK = userManagerSDK2;
        }
        if (userManagerSDK.isLogged()) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new AnonymousClass1(applicationContext, lifecycleOwner, isVerifyInSDK, activity, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: online.cmn.sdk.ui.SDKManager$checkVerifyOtp$1, reason: invalid class name */
    /* JADX INFO: compiled from: SDKManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "online.cmn.sdk.ui.SDKManager$checkVerifyOtp$1", f = "SDKManager.kt", i = {}, l = {522}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ Context $appContext;
        final /* synthetic */ boolean $isVerifyInSDK;
        final /* synthetic */ LifecycleOwner $lifecycleOwner;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, LifecycleOwner lifecycleOwner, boolean z, Activity activity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$appContext = context;
            this.$lifecycleOwner = lifecycleOwner;
            this.$isVerifyInSDK = z;
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$appContext, this.$lifecycleOwner, this.$isVerifyInSDK, this.$activity, continuation);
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
                PhoneVerificationManagerSDK phoneVerificationManagerSDK = PhoneVerificationManagerSDK.INSTANCE;
                Context context = this.$appContext;
                Intrinsics.checkNotNull(context);
                this.label = 1;
                obj = phoneVerificationManagerSDK.requestCheckVerifyOTP(context, this.$lifecycleOwner, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Pair pair = (Pair) obj;
            AuthCallback authCallback$sdk_release = SDKManager.INSTANCE.getAuthCallback$sdk_release();
            if (authCallback$sdk_release != null) {
                authCallback$sdk_release.onCheckVerifyOTP(((Number) pair.getFirst()).intValue(), (String) pair.getSecond());
            }
            if (((Number) pair.getFirst()).intValue() == 0 && this.$isVerifyInSDK) {
                Activity activity = this.$activity;
                final Context context2 = this.$appContext;
                AppMessage.ShowMessage showMessage = new AppMessage.ShowMessage(activity, null, null, null, null, 30, null);
                String string = context2.getString(R.string.notification);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                showMessage.setTitle(string);
                showMessage.setMessage((String) pair.getSecond());
                showMessage.setListener(new AppMessage.EventMessage() { // from class: online.cmn.sdk.ui.SDKManager$checkVerifyOtp$1$1$1
                    @Override // online.cmn.sdk.utils.AppMessage.EventMessage
                    public /* bridge */ void onClickCancel() {
                        AppMessage.EventMessage.CC.$default$onClickCancel(this);
                    }

                    @Override // online.cmn.sdk.utils.AppMessage.EventMessage
                    public void onClickConfirm() {
                        AppMessage.EventMessage.CC.$default$onClickConfirm(this);
                        MainSDKActivity.Companion companion = MainSDKActivity.INSTANCE;
                        Context context3 = context2;
                        Intrinsics.checkNotNull(context3);
                        companion.startMainSDKActivity(context3, ConstantSDK.KeyScreen.keyScreenCheckVerifyOTP);
                    }
                });
                showMessage.show();
            }
            return Unit.INSTANCE;
        }
    }

    public final void verifyPhone(Context context, LifecycleOwner lifecycleOwner, int timeRepeat) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        sdkInitialized();
        AppFuncSDKKt.logMsg("delay verify (" + timeRepeat + " giây)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new C03261(timeRepeat, context, lifecycleOwner, context.getApplicationContext(), null), 3, null);
    }

    /* JADX INFO: renamed from: online.cmn.sdk.ui.SDKManager$verifyPhone$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SDKManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "online.cmn.sdk.ui.SDKManager$verifyPhone$1", f = "SDKManager.kt", i = {0, 0, 1, 1}, l = {555, 556}, m = "invokeSuspend", n = {"$this$launch", "delayTime", "$this$launch", "delayTime"}, s = {"L$0", "J$0", "L$0", "J$0"}, v = 1)
    static final class C03261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $appContext;
        final /* synthetic */ Context $context;
        final /* synthetic */ LifecycleOwner $lifecycleOwner;
        final /* synthetic */ int $timeRepeat;
        long J$0;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03261(int i, Context context, LifecycleOwner lifecycleOwner, Context context2, Continuation<? super C03261> continuation) {
            super(2, continuation);
            this.$timeRepeat = i;
            this.$context = context;
            this.$lifecycleOwner = lifecycleOwner;
            this.$appContext = context2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03261 c03261 = new C03261(this.$timeRepeat, this.$context, this.$lifecycleOwner, this.$appContext, continuation);
            c03261.L$0 = obj;
            return c03261;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C03261) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0030 A[Catch: Exception -> 0x0024, TryCatch #0 {Exception -> 0x0024, blocks: (B:6:0x0012, B:26:0x0062, B:28:0x007a, B:30:0x0082, B:31:0x0088, B:16:0x002a, B:18:0x0030, B:20:0x003c, B:23:0x004c, B:11:0x0020), top: B:36:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:20:0x003c A[Catch: Exception -> 0x0024, TryCatch #0 {Exception -> 0x0024, blocks: (B:6:0x0012, B:26:0x0062, B:28:0x007a, B:30:0x0082, B:31:0x0088, B:16:0x002a, B:18:0x0030, B:20:0x003c, B:23:0x004c, B:11:0x0020), top: B:36:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:22:0x004b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:25:0x0061 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:29:0x0080 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:30:0x0082 A[Catch: Exception -> 0x0024, TryCatch #0 {Exception -> 0x0024, blocks: (B:6:0x0012, B:26:0x0062, B:28:0x007a, B:30:0x0082, B:31:0x0088, B:16:0x002a, B:18:0x0030, B:20:0x003c, B:23:0x004c, B:11:0x0020), top: B:36:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:31:0x0088 A[Catch: Exception -> 0x0024, TRY_LEAVE, TryCatch #0 {Exception -> 0x0024, blocks: (B:6:0x0012, B:26:0x0062, B:28:0x007a, B:30:0x0082, B:31:0x0088, B:16:0x002a, B:18:0x0030, B:20:0x003c, B:23:0x004c, B:11:0x0020), top: B:36:0x000c }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005f -> B:26:0x0062). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = r9.L$0
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r9.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L27
                if (r2 == r4) goto L1e
                if (r2 != r3) goto L16
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L24
                goto L62
            L16:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L1e:
                long r5 = r9.J$0
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L24
                goto L4c
            L24:
                r10 = move-exception
                goto L98
            L27:
                kotlin.ResultKt.throwOnFailure(r10)
            L2a:
                boolean r10 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)     // Catch: java.lang.Exception -> L24
                if (r10 == 0) goto La5
                int r10 = r9.$timeRepeat     // Catch: java.lang.Exception -> L24
                long r5 = (long) r10     // Catch: java.lang.Exception -> L24
                r7 = 1000(0x3e8, double:4.94E-321)
                long r5 = r5 * r7
                r7 = 0
                int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r10 <= 0) goto La5
                r10 = r9
                kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10     // Catch: java.lang.Exception -> L24
                r9.L$0 = r0     // Catch: java.lang.Exception -> L24
                r9.J$0 = r5     // Catch: java.lang.Exception -> L24
                r9.label = r4     // Catch: java.lang.Exception -> L24
                java.lang.Object r10 = kotlinx.coroutines.DelayKt.delay(r5, r10)     // Catch: java.lang.Exception -> L24
                if (r10 != r1) goto L4c
                return r1
            L4c:
                online.cmn.sdk.data.manager.PhoneVerificationManagerSDK r10 = online.cmn.sdk.data.manager.PhoneVerificationManagerSDK.INSTANCE     // Catch: java.lang.Exception -> L24
                android.content.Context r2 = r9.$context     // Catch: java.lang.Exception -> L24
                androidx.lifecycle.LifecycleOwner r7 = r9.$lifecycleOwner     // Catch: java.lang.Exception -> L24
                r8 = r9
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8     // Catch: java.lang.Exception -> L24
                r9.L$0 = r0     // Catch: java.lang.Exception -> L24
                r9.J$0 = r5     // Catch: java.lang.Exception -> L24
                r9.label = r3     // Catch: java.lang.Exception -> L24
                java.lang.Object r10 = r10.callAPICheckVerifyStatus(r2, r7, r8)     // Catch: java.lang.Exception -> L24
                if (r10 != r1) goto L62
                return r1
            L62:
                kotlin.Pair r10 = (kotlin.Pair) r10     // Catch: java.lang.Exception -> L24
                java.lang.Object r2 = r10.component1()     // Catch: java.lang.Exception -> L24
                java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Exception -> L24
                boolean r2 = r2.booleanValue()     // Catch: java.lang.Exception -> L24
                java.lang.Object r10 = r10.component2()     // Catch: java.lang.Exception -> L24
                java.lang.Number r10 = (java.lang.Number) r10     // Catch: java.lang.Exception -> L24
                int r10 = r10.intValue()     // Catch: java.lang.Exception -> L24
                if (r2 != 0) goto L80
                java.lang.String r10 = "Dừng Poller (!isNeedVerify)."
                online.cmn.sdk.utils.AppFuncSDKKt.logMsg(r10)     // Catch: java.lang.Exception -> L24
                goto La5
            L80:
                if (r10 > 0) goto L88
                java.lang.String r10 = "Dừng Poller (timeRp <= 0)."
                online.cmn.sdk.utils.AppFuncSDKKt.logMsg(r10)     // Catch: java.lang.Exception -> L24
                goto La5
            L88:
                java.lang.String r10 = "Chưa verify."
                online.cmn.sdk.utils.AppFuncSDKKt.logMsg(r10)     // Catch: java.lang.Exception -> L24
                online.cmn.sdk.ui.SDKManager r10 = online.cmn.sdk.ui.SDKManager.INSTANCE     // Catch: java.lang.Exception -> L24
                android.content.Context r2 = r9.$appContext     // Catch: java.lang.Exception -> L24
                kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: java.lang.Exception -> L24
                online.cmn.sdk.ui.SDKManager.access$showPopupVerify(r10, r2)     // Catch: java.lang.Exception -> L24
                goto L2a
            L98:
                java.lang.String r10 = r10.getMessage()
                java.lang.String r10 = online.cmn.sdk.utils.AppFuncSDKKt.checkNull(r10)
                java.lang.String r0 = "[SDK_LOG_ERROR]"
                android.util.Log.e(r0, r10)
            La5:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: online.cmn.sdk.ui.SDKManager.C03261.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPopupVerify(Context context) {
        AnalyticsAppManagerSDK analyticsAppManagerSDK = analyticsAppManager;
        AnalyticsAppManagerSDK analyticsAppManagerSDK2 = null;
        if (analyticsAppManagerSDK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsAppManager");
            analyticsAppManagerSDK = null;
        }
        analyticsAppManagerSDK.setEventVerifyPhone();
        AnalyticsAppManagerSDK analyticsAppManagerSDK3 = analyticsAppManager;
        if (analyticsAppManagerSDK3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsAppManager");
        } else {
            analyticsAppManagerSDK2 = analyticsAppManagerSDK3;
        }
        analyticsAppManagerSDK2.setEventCallSDK();
        MainSDKActivity.INSTANCE.startMainSDKActivity(context, ConstantSDK.KeyScreen.keyScreenVerifyPhone);
    }

    public final void showVipMemberBanner(Context context) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        sdkInitialized();
        AnalyticsAppManagerSDK analyticsAppManagerSDK = analyticsAppManager;
        AnalyticsAppManagerSDK analyticsAppManagerSDK2 = null;
        if (analyticsAppManagerSDK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsAppManager");
            analyticsAppManagerSDK = null;
        }
        analyticsAppManagerSDK.setEventShowVipMemberBanner();
        AnalyticsAppManagerSDK analyticsAppManagerSDK3 = analyticsAppManager;
        if (analyticsAppManagerSDK3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsAppManager");
        } else {
            analyticsAppManagerSDK2 = analyticsAppManagerSDK3;
        }
        analyticsAppManagerSDK2.setEventCallSDK();
        MainSDKActivity.INSTANCE.startMainSDKActivity(context, ConstantSDK.KeyScreen.keyScreenVipMember);
    }

    public final void logRoleCreate(Context context, String roleId, String roleName, String serverId) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roleId, "roleId");
        Intrinsics.checkNotNullParameter(roleName, "roleName");
        Intrinsics.checkNotNullParameter(serverId, "serverId");
        sdkInitialized();
        AnalyticsAppManagerSDK analyticsAppManagerSDK = analyticsAppManager;
        if (analyticsAppManagerSDK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsAppManager");
            analyticsAppManagerSDK = null;
        }
        analyticsAppManagerSDK.setEventLogRoleCreate();
        AnalyticsAppManagerSDK analyticsAppManagerSDK2 = analyticsAppManager;
        if (analyticsAppManagerSDK2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsAppManager");
            analyticsAppManagerSDK2 = null;
        }
        analyticsAppManagerSDK2.setEventCallSDK();
        try {
            UserManagerSDK userManagerSDK = userManager;
            if (userManagerSDK == null) {
                Intrinsics.throwUninitializedPropertyAccessException("userManager");
                userManagerSDK = null;
            }
            if (!userManagerSDK.isLogged()) {
                INSTANCE.login(context, null);
                return;
            }
            ConfigModel config = new UserManagerSDK(context).getConfig();
            if (config != null) {
                LogRoleManagerSDK.INSTANCE.postLogRole(context, config.getDomainApi() + "/" + config.getUrlLogRoleCreate(), roleId, roleName, serverId);
                return;
            }
            SDKManager sDKManager = this;
            Log.e(ConstantSDK.LOG_TAG_ERROR, "config: NULL");
        } catch (Exception e) {
            Log.e(ConstantSDK.LOG_TAG_ERROR, "message: " + e.getMessage());
        }
    }

    public final void logRoleLogin(Context context, String roleId, String roleName, String serverId) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roleId, "roleId");
        Intrinsics.checkNotNullParameter(roleName, "roleName");
        Intrinsics.checkNotNullParameter(serverId, "serverId");
        sdkInitialized();
        AnalyticsAppManagerSDK analyticsAppManagerSDK = analyticsAppManager;
        if (analyticsAppManagerSDK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsAppManager");
            analyticsAppManagerSDK = null;
        }
        analyticsAppManagerSDK.setEventLogRoleLogin();
        AnalyticsAppManagerSDK analyticsAppManagerSDK2 = analyticsAppManager;
        if (analyticsAppManagerSDK2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsAppManager");
            analyticsAppManagerSDK2 = null;
        }
        analyticsAppManagerSDK2.setEventCallSDK();
        try {
            UserManagerSDK userManagerSDK = userManager;
            if (userManagerSDK == null) {
                Intrinsics.throwUninitializedPropertyAccessException("userManager");
                userManagerSDK = null;
            }
            if (!userManagerSDK.isLogged()) {
                INSTANCE.login(context, null);
                return;
            }
            ConfigModel config = new UserManagerSDK(context).getConfig();
            if (config != null) {
                LogRoleManagerSDK.INSTANCE.postLogRole(context, config.getDomainApi() + "/" + config.getUrlLogRoleLogin(), roleId, roleName, serverId);
                return;
            }
            SDKManager sDKManager = this;
            Log.e(ConstantSDK.LOG_TAG_ERROR, "config: NULL");
        } catch (Exception e) {
            Log.e(ConstantSDK.LOG_TAG_ERROR, "message: " + e.getMessage());
        }
    }

    public final void registerTopicFCM(String topic) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        FirebaseMessaging.getInstance().subscribeToTopic(topic);
    }

    public final void unRegisterTopicFCM(String topic) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        FirebaseMessaging.getInstance().unsubscribeFromTopic(topic);
    }

    private final void initAdjust(Application application) {
        ConfigModel config = new UserManagerSDK(application).getConfig();
        String str = AdjustConfig.ENVIRONMENT_PRODUCTION;
        if (config != null && Intrinsics.areEqual(config.getEnvironment(), AppEventsConstants.EVENT_PARAM_VALUE_NO)) {
            str = AdjustConfig.ENVIRONMENT_SANDBOX;
        }
        AdjustConfig adjustConfig = new AdjustConfig(application.getApplicationContext(), application.getString(R.string.ADJUST_APP_TOKEN), str);
        adjustConfig.setLogLevel(LogLevel.VERBOSE);
        adjustConfig.setOnAttributionChangedListener(new OnAttributionChangedListener() { // from class: online.cmn.sdk.ui.SDKManager$$ExternalSyntheticLambda8
            @Override // com.adjust.sdk.OnAttributionChangedListener
            public final void onAttributionChanged(AdjustAttribution adjustAttribution) {
                SDKManager.initAdjust$lambda$1(adjustAttribution);
            }
        });
        adjustConfig.setOnEventTrackingSucceededListener(new OnEventTrackingSucceededListener() { // from class: online.cmn.sdk.ui.SDKManager$$ExternalSyntheticLambda9
            @Override // com.adjust.sdk.OnEventTrackingSucceededListener
            public final void onFinishedEventTrackingSucceeded(AdjustEventSuccess adjustEventSuccess) {
                SDKManager.initAdjust$lambda$2(adjustEventSuccess);
            }
        });
        adjustConfig.setOnEventTrackingFailedListener(new OnEventTrackingFailedListener() { // from class: online.cmn.sdk.ui.SDKManager$$ExternalSyntheticLambda10
            @Override // com.adjust.sdk.OnEventTrackingFailedListener
            public final void onFinishedEventTrackingFailed(AdjustEventFailure adjustEventFailure) {
                SDKManager.initAdjust$lambda$3(adjustEventFailure);
            }
        });
        adjustConfig.setOnSessionTrackingSucceededListener(new OnSessionTrackingSucceededListener() { // from class: online.cmn.sdk.ui.SDKManager$$ExternalSyntheticLambda11
            @Override // com.adjust.sdk.OnSessionTrackingSucceededListener
            public final void onFinishedSessionTrackingSucceeded(AdjustSessionSuccess adjustSessionSuccess) {
                SDKManager.initAdjust$lambda$4(adjustSessionSuccess);
            }
        });
        adjustConfig.setOnSessionTrackingFailedListener(new OnSessionTrackingFailedListener() { // from class: online.cmn.sdk.ui.SDKManager$$ExternalSyntheticLambda12
            @Override // com.adjust.sdk.OnSessionTrackingFailedListener
            public final void onFinishedSessionTrackingFailed(AdjustSessionFailure adjustSessionFailure) {
                SDKManager.initAdjust$lambda$5(adjustSessionFailure);
            }
        });
        adjustConfig.setOnAttributionChangedListener(new OnAttributionChangedListener() { // from class: online.cmn.sdk.ui.SDKManager$$ExternalSyntheticLambda13
            @Override // com.adjust.sdk.OnAttributionChangedListener
            public final void onAttributionChanged(AdjustAttribution adjustAttribution) {
                SDKManager.initAdjust$lambda$6(adjustAttribution);
            }
        });
        adjustConfig.setSendInBackground(true);
        Adjust.onCreate(adjustConfig);
        application.registerActivityLifecycleCallbacks(new SdkLifecycleCallbacks());
        Adjust.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAdjust$lambda$1(AdjustAttribution adjustAttribution) {
        Log.d(ConstantSDK.LOG_TAG_ADJUST, "Attribution callback called!");
        Log.d(ConstantSDK.LOG_TAG_ADJUST, "Attribution: " + adjustAttribution);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAdjust$lambda$2(AdjustEventSuccess adjustEventSuccess) {
        Log.d(ConstantSDK.LOG_TAG_ADJUST, "Event success callback called!");
        Log.d(ConstantSDK.LOG_TAG_ADJUST, "Event success data: " + adjustEventSuccess);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAdjust$lambda$3(AdjustEventFailure adjustEventFailure) {
        Log.d(ConstantSDK.LOG_TAG_ADJUST, "Event failure callback called!");
        Log.d(ConstantSDK.LOG_TAG_ADJUST, "Event failure data: " + adjustEventFailure);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAdjust$lambda$4(AdjustSessionSuccess adjustSessionSuccess) {
        Log.d(ConstantSDK.LOG_TAG_ADJUST, "Session success callback called!");
        Log.d(ConstantSDK.LOG_TAG_ADJUST, "Session success data: " + adjustSessionSuccess);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAdjust$lambda$5(AdjustSessionFailure adjustSessionFailure) {
        Log.d(ConstantSDK.LOG_TAG_ADJUST, "Session failure callback called!");
        Log.d(ConstantSDK.LOG_TAG_ADJUST, "Session failure data: " + adjustSessionFailure);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAdjust$lambda$6(AdjustAttribution adjustAttribution) {
        SessionManagerSDK.INSTANCE.getInstance().setSessionDataCPCode(AppFuncSDKKt.checkNull(adjustAttribution != null ? adjustAttribution.clickLabel : null));
    }

    /* JADX INFO: compiled from: SDKManager.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001a\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u0011"}, d2 = {"Lonline/cmn/sdk/ui/SDKManager$SdkLifecycleCallbacks;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "<init>", "()V", "onActivityResumed", "", "activity", "Landroid/app/Activity;", "onActivityPaused", "onActivityStopped", "onActivitySaveInstanceState", "outState", "Landroid/os/Bundle;", "onActivityDestroyed", "onActivityCreated", "savedInstanceState", "onActivityStarted", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class SdkLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Adjust.onResume();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Adjust.onPause();
        }
    }

    private final void sdkInitialized() throws Exception {
        if (!initialized) {
            throw new Exception("Error developer: The SDK has not been initialized, make sure to call SDKManager.initSDK(application: Application) first.");
        }
    }

    /* JADX INFO: compiled from: SDKManager.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0012\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eH&J\u001a\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\bH\u0016¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lonline/cmn/sdk/ui/SDKManager$AuthCallback;", "", "onLoginSuccess", "", "user", "Lonline/cmn/sdk/data/model/UserModel;", "onLoginFail", "e", "", "onLogoutResult", "result", "", "onNeedVerifyPhone", "timeRepeat", "", "onCheckVerifyOTP", "status", "message", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface AuthCallback {
        void onCheckVerifyOTP(int status, String message);

        void onLoginFail(String e);

        void onLoginSuccess(UserModel user);

        void onLogoutResult(boolean result);

        void onNeedVerifyPhone(int timeRepeat);

        /* JADX INFO: renamed from: online.cmn.sdk.ui.SDKManager$AuthCallback$-CC, reason: invalid class name */
        /* JADX INFO: compiled from: SDKManager.kt */
        public final /* synthetic */ class CC {
            public static /* synthetic */ void onNeedVerifyPhone$default(AuthCallback authCallback, int i, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onNeedVerifyPhone");
                }
                if ((i2 & 1) != 0) {
                    i = 0;
                }
                authCallback.onNeedVerifyPhone(i);
            }

            public static /* synthetic */ void onCheckVerifyOTP$default(AuthCallback authCallback, int i, String str, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onCheckVerifyOTP");
                }
                if ((i2 & 1) != 0) {
                    i = 0;
                }
                authCallback.onCheckVerifyOTP(i, str);
            }
        }

        /* JADX INFO: compiled from: SDKManager.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static void onCheckVerifyOTP(AuthCallback authCallback, int i, String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(message, "message");
            }
        }
    }
}
