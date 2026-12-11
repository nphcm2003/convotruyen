package online.cmn.sdk.data.manager;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.internal.AnalyticsEvents;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import online.cmn.sdk.utils.AppFuncSDKKt;

/* JADX INFO: compiled from: AnalyticsAppManagerSDK.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b'\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\u000fJ\u0006\u0010\u0013\u001a\u00020\u000fJ\u0006\u0010\u0014\u001a\u00020\u000fJ\u0006\u0010\u0015\u001a\u00020\u000fJ\u0006\u0010\u0016\u001a\u00020\u000fJ\u0006\u0010\u0017\u001a\u00020\u000fJ\u0006\u0010\u0018\u001a\u00020\u000fJ\u0006\u0010\u0019\u001a\u00020\u000fJ\u0006\u0010\u001a\u001a\u00020\u000fJ\u0006\u0010\u001b\u001a\u00020\u000fJ\u0006\u0010\u001c\u001a\u00020\u000fJ\u0006\u0010\u001d\u001a\u00020\u000fJ\u0006\u0010\u001e\u001a\u00020\u000fJ\u0006\u0010\u001f\u001a\u00020\u000fJ\u0006\u0010 \u001a\u00020\u000fJ\u0006\u0010!\u001a\u00020\u000fJ\u0006\u0010\"\u001a\u00020\u000fJ\u0006\u0010#\u001a\u00020\u000fJ\u0006\u0010$\u001a\u00020\u000fJ\u0006\u0010%\u001a\u00020\u000fJ\u0016\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005J\u000e\u0010)\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u0005J\u000e\u0010*\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u0005J\u0016\u0010,\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005J\u000e\u0010-\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u0005J\u0006\u0010.\u001a\u00020\u000fJ\u000e\u0010/\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u0005J\u0006\u00100\u001a\u00020\u000fJ\u0006\u00101\u001a\u00020\u000fJ\u0006\u00102\u001a\u00020\u000fJ\u0006\u00103\u001a\u00020\u000fJ\u0006\u00104\u001a\u00020\u000fJ\u0016\u00105\u001a\u00020\u000f2\u0006\u00106\u001a\u0002072\u0006\u0010+\u001a\u00020\u0005J\b\u00108\u001a\u000209H\u0002J\n\u0010:\u001a\u0004\u0018\u00010\u0005H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lonline/cmn/sdk/data/manager/AnalyticsAppManagerSDK;", "", "context", "Landroid/content/Context;", "deviceId", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "getDeviceId", "()Ljava/lang/String;", "setDeviceId", "(Ljava/lang/String;)V", "firebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "setEventInitSDK", "", "setEventCallSDK", "setEventCallCheckUpdate", "setEventShowLogin", "setEventShowRegister", "setEventShowSync", "setEventShowForgetPass", "setEventShowEvent", "setEventShowVipMemberBanner", "setEventLogRoleCreate", "setEventLogRoleLogin", "setEventCheckVerifyOTP", "setEventVerifyPhone", "setEventClickRegister", "setEventClickForgetPass", "setEventClickSyncAccount", "setEventClickPlayNow", "setEventClickLoginFacebook", "setEventClickLoginAccount", "setEventClickLoginGoogle", "setEventClickLogout", "setEventClickLogin", "setEventClickPayment", "setEventLoginFailed", "message", "type", "setEventLoginSuccess", "setEventPaymentSuccess", "userId", "setEventPaymentFailed", "setEventRegisterFailed", "setEventRegisterSuccess", "setEventSyncAccountFailed", "setEventSyncAccountSuccess", "setEventClickEvent", "setEventClickEventDetail", "setEventClickFeedbackApp", "setEventShowBanner", "setEventTotalPayment", "totalPayment", "", "getParams", "Landroid/os/Bundle;", "getDeviceName", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AnalyticsAppManagerSDK {
    private String deviceId;
    private FirebaseAnalytics firebaseAnalytics;

    public AnalyticsAppManagerSDK(Context context, String deviceId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        this.deviceId = deviceId;
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(context);
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        this.firebaseAnalytics = firebaseAnalytics;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final void setDeviceId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceId = str;
    }

    public final void setEventInitSDK() {
        this.firebaseAnalytics.logEvent("counter_init_sdk", getParams());
    }

    public final void setEventCallSDK() {
        this.firebaseAnalytics.logEvent("counter_call_sdk", getParams());
    }

    public final void setEventCallCheckUpdate() {
        this.firebaseAnalytics.logEvent("counter_call_check_update", getParams());
    }

    public final void setEventShowLogin() {
        this.firebaseAnalytics.logEvent("counter_show_login", getParams());
    }

    public final void setEventShowRegister() {
        this.firebaseAnalytics.logEvent("counter_show_register", getParams());
    }

    public final void setEventShowSync() {
        this.firebaseAnalytics.logEvent("counter_show_sync", getParams());
    }

    public final void setEventShowForgetPass() {
        this.firebaseAnalytics.logEvent("counter_show_forget_pass", getParams());
    }

    public final void setEventShowEvent() {
        this.firebaseAnalytics.logEvent("counter_show_event", getParams());
    }

    public final void setEventShowVipMemberBanner() {
        this.firebaseAnalytics.logEvent("counter_show_vip_member_banner", getParams());
    }

    public final void setEventLogRoleCreate() {
        this.firebaseAnalytics.logEvent("counter_log_role_create", getParams());
    }

    public final void setEventLogRoleLogin() {
        this.firebaseAnalytics.logEvent("counter_log_role_login", getParams());
    }

    public final void setEventCheckVerifyOTP() {
        this.firebaseAnalytics.logEvent("counter_check_verify_otp", getParams());
    }

    public final void setEventVerifyPhone() {
        this.firebaseAnalytics.logEvent("counter_verify_phone", getParams());
    }

    public final void setEventClickRegister() {
        this.firebaseAnalytics.logEvent("event_click_register", getParams());
    }

    public final void setEventClickForgetPass() {
        this.firebaseAnalytics.logEvent("event_click_forget_pass", getParams());
    }

    public final void setEventClickSyncAccount() {
        this.firebaseAnalytics.logEvent("event_click_sync_account", getParams());
    }

    public final void setEventClickPlayNow() {
        this.firebaseAnalytics.logEvent("event_click_play_now", getParams());
    }

    public final void setEventClickLoginFacebook() {
        this.firebaseAnalytics.logEvent("event_click_login_facebook", getParams());
    }

    public final void setEventClickLoginAccount() {
        this.firebaseAnalytics.logEvent("event_click_login_account", getParams());
    }

    public final void setEventClickLoginGoogle() {
        this.firebaseAnalytics.logEvent("event_click_login_google", getParams());
    }

    public final void setEventClickLogout() {
        this.firebaseAnalytics.logEvent("event_click_logout", getParams());
    }

    public final void setEventClickLogin() {
        this.firebaseAnalytics.logEvent("event_click_login", getParams());
    }

    public final void setEventClickPayment() {
        this.firebaseAnalytics.logEvent("event_click_payment", getParams());
    }

    public final void setEventLoginFailed(String message, String type) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(type, "type");
        Bundle params = getParams();
        params.putString("message", message);
        params.putString("type", type);
        this.firebaseAnalytics.logEvent("event_login_failed", params);
    }

    public final void setEventLoginSuccess(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Bundle params = getParams();
        params.putString("type", type);
        this.firebaseAnalytics.logEvent("event_login_success", params);
    }

    public final void setEventPaymentSuccess(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Bundle params = getParams();
        params.putString(AccessToken.USER_ID_KEY, userId);
        this.firebaseAnalytics.logEvent("event_payment_success", params);
    }

    public final void setEventPaymentFailed(String userId, String message) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(message, "message");
        Bundle params = getParams();
        params.putString(AccessToken.USER_ID_KEY, userId);
        params.putString("message", message);
        this.firebaseAnalytics.logEvent("event_payment_failed", params);
    }

    public final void setEventRegisterFailed(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Bundle params = getParams();
        params.putString("message", message);
        this.firebaseAnalytics.logEvent("event_register_failed", params);
    }

    public final void setEventRegisterSuccess() {
        this.firebaseAnalytics.logEvent("event_register_success", getParams());
    }

    public final void setEventSyncAccountFailed(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Bundle params = getParams();
        params.putString("message", message);
        this.firebaseAnalytics.logEvent("event_sync_account_failed", params);
    }

    public final void setEventSyncAccountSuccess() {
        this.firebaseAnalytics.logEvent("event_sync_account_success", getParams());
    }

    public final void setEventClickEvent() {
        this.firebaseAnalytics.logEvent("event_click_event", getParams());
    }

    public final void setEventClickEventDetail() {
        this.firebaseAnalytics.logEvent("event_click_event_detail", getParams());
    }

    public final void setEventClickFeedbackApp() {
        this.firebaseAnalytics.logEvent("event_click_feedback_app", getParams());
    }

    public final void setEventShowBanner() {
        this.firebaseAnalytics.logEvent("counter_show_banner", getParams());
    }

    public final void setEventTotalPayment(double totalPayment, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Bundle params = getParams();
        params.putDouble("payment", totalPayment);
        params.putString(AccessToken.USER_ID_KEY, userId);
        this.firebaseAnalytics.logEvent("event_total_payment", params);
    }

    private final Bundle getParams() {
        Bundle bundle = new Bundle();
        bundle.putString("device_id", this.deviceId);
        bundle.putString("device_os", "Android");
        bundle.putString("timestamp", AppFuncSDKKt.getTimeStamp());
        bundle.putString("device_version_code", String.valueOf(Build.VERSION.SDK_INT));
        int length = AppFuncSDKKt.checkNull(Build.MODEL).length();
        String strCheckNull = AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
        bundle.putString("device_model", length == 0 ? AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN : AppFuncSDKKt.checkNull(Build.MODEL));
        if (AppFuncSDKKt.checkNull(getDeviceName()).length() != 0) {
            strCheckNull = AppFuncSDKKt.checkNull(getDeviceName());
        }
        bundle.putString("device_name", strCheckNull);
        return bundle;
    }

    private final String getDeviceName() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        Intrinsics.checkNotNull(str2);
        Intrinsics.checkNotNull(str);
        if (StringsKt.startsWith$default(str2, str, false, 2, (Object) null)) {
            return str2;
        }
        return str + " " + str2;
    }
}
