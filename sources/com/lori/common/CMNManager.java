package com.lori.common;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.util.Log;
import com.lori.app.PipActivity;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.data.model.ChargeToGameResultModel;
import online.cmn.sdk.data.model.CheckUpdateModel;
import online.cmn.sdk.data.model.UserModel;
import online.cmn.sdk.ui.SDKManager;

/* JADX INFO: loaded from: classes2.dex */
public class CMNManager implements SDKManager.PaymentCallback, SDKManager.AuthCallback, SDKManager.CheckUpdateCallback {
    public static Handler handler = null;
    public static boolean isDebug = false;
    private static boolean isLogining = false;
    private String TAG = "CMNManager";
    private String token = "";
    private boolean isCheakUpdate = false;

    public void Log(String str) {
        if (isDebug) {
            Log.d(this.TAG, str);
        }
    }

    public String getToken() {
        return this.token;
    }

    public static boolean isLogin() {
        return isLogining;
    }

    public void doClearToken() {
        this.token = "";
        isLogining = false;
    }

    public void Init(Application application) {
        Log("初始化");
        SDKManager.INSTANCE.initSDK(application);
    }

    public void CheckUpdate(final Activity activity) {
        Log("检测更新");
        handler.post(new Runnable() { // from class: com.lori.common.CMNManager$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() throws Exception {
                this.f$0.lambda$CheckUpdate$0(activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$CheckUpdate$0(Activity activity) throws Exception {
        SDKManager.INSTANCE.checkUpdate(activity, PipActivity.DEFAULT_ACTIVITY, true, this);
    }

    public void Login(final Context context) {
        Log("登录");
        handler.post(new Runnable() { // from class: com.lori.common.CMNManager$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() throws Exception {
                this.f$0.lambda$Login$1(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$Login$1(Context context) throws Exception {
        if (this.isCheakUpdate) {
            if (!isLogin()) {
                doClearToken();
                SDKManager.INSTANCE.login(context, this);
            } else {
                Log("已登录，请勿重复登录");
            }
        }
    }

    public void Logout(final Activity activity) {
        Log("登出");
        handler.post(new Runnable() { // from class: com.lori.common.CMNManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws Exception {
                this.f$0.lambda$Logout$2(activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$Logout$2(Activity activity) throws Exception {
        SDKManager.INSTANCE.logout(activity, true, this);
    }

    public void Payment(final Context context, final String str, final String str2, final String str3, final String str4) {
        Log("支付");
        Log("packageId=" + str);
        Log("orderId=" + str2);
        Log("serverId=" + str3);
        Log("otherData=" + str4);
        handler.post(new Runnable() { // from class: com.lori.common.CMNManager$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() throws Exception {
                this.f$0.lambda$Payment$3(context, str, str2, str3, str4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$Payment$3(Context context, String str, String str2, String str3, String str4) throws Exception {
        SDKManager.INSTANCE.payment(context, str, str2, str3, str4, this);
    }

    public void SwitchAccount(final Context context) {
        Log("切换账号");
        handler.post(new Runnable() { // from class: com.lori.common.CMNManager$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() throws Exception {
                this.f$0.lambda$SwitchAccount$4(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$SwitchAccount$4(final Context context) throws Exception {
        SDKManager.INSTANCE.logout((Activity) context, false, new SDKManager.AuthCallback() { // from class: com.lori.common.CMNManager.1
            @Override // online.cmn.sdk.ui.SDKManager.AuthCallback
            public void onLoginFail(String str) {
            }

            @Override // online.cmn.sdk.ui.SDKManager.AuthCallback
            public void onLoginSuccess(UserModel userModel) {
            }

            @Override // online.cmn.sdk.ui.SDKManager.AuthCallback
            public void onCheckVerifyOTP(int i, String str) {
                Intrinsics.checkNotNullParameter(str, "message");
            }

            @Override // online.cmn.sdk.ui.SDKManager.AuthCallback
            public void onNeedVerifyPhone(int i) throws Exception {
                SDKManager.INSTANCE.verifyPhone(PipActivity.DEFAULT_ACTIVITY, PipActivity.DEFAULT_ACTIVITY, i);
            }

            @Override // online.cmn.sdk.ui.SDKManager.AuthCallback
            public void onLogoutResult(boolean z) {
                if (z) {
                    CMNManager.this.doClearToken();
                    CMNManager.this.Login(context);
                }
            }
        });
    }

    public void ShowPopupEvent(final Context context) {
        Log("新闻入口");
        handler.post(new Runnable() { // from class: com.lori.common.CMNManager$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() throws Exception {
                SDKManager.INSTANCE.showPopupEvent(context);
            }
        });
    }

    public void FeedbackApp(final Activity activity) {
        Log("谷歌好评");
        handler.post(new Runnable() { // from class: com.lori.common.CMNManager$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$FeedbackApp$6(activity);
            }
        });
    }

    /* JADX INFO: renamed from: com.lori.common.CMNManager$2, reason: invalid class name */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ Activity val$activity;

        AnonymousClass2(Activity activity) {
            this.val$activity = activity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$run$0(boolean z, String str) {
            CMNManager.this.Log("谷歌好评,b=" + z + ", s=" + str);
        }

        @Override // java.lang.Runnable
        public void run() throws Exception {
            SDKManager.INSTANCE.feedbackApp(this.val$activity, new SDKManager.FeedbackAppCallback() { // from class: com.lori.common.CMNManager$2$$ExternalSyntheticLambda0
                @Override // online.cmn.sdk.ui.SDKManager.FeedbackAppCallback
                public final void onFeedbackAppResult(boolean z, String str) {
                    this.f$0.lambda$run$0(z, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$FeedbackApp$6(Activity activity) {
        activity.runOnUiThread(new AnonymousClass2(activity));
    }

    @Override // online.cmn.sdk.ui.SDKManager.AuthCallback
    public void onLoginFail(String str) {
        Log("登录失败：" + str);
        doClearToken();
    }

    @Override // online.cmn.sdk.ui.SDKManager.AuthCallback
    public void onLoginSuccess(UserModel userModel) {
        this.token = userModel.getAccessToken();
        Log("登录成功 token=" + this.token);
        isLogining = true;
    }

    @Override // online.cmn.sdk.ui.SDKManager.AuthCallback
    public void onLogoutResult(boolean z) {
        Log("登出：" + z);
        if (z) {
            doClearToken();
            PipActivity.DEFAULT_ACTIVITY.finish();
        }
    }

    @Override // online.cmn.sdk.ui.SDKManager.CheckUpdateCallback
    public void onCheckUpdateSuccess(int i, CheckUpdateModel checkUpdateModel) {
        Log("onCheckUpdateSuccess i:" + i);
        Log("CheckUpdateModel getDesc:" + checkUpdateModel.getDesc());
    }

    @Override // online.cmn.sdk.ui.SDKManager.CheckUpdateCallback
    public void onPlayGame() {
        Log("onPlayGame");
        this.isCheakUpdate = true;
    }

    @Override // online.cmn.sdk.ui.SDKManager.CheckUpdateCallback
    public void onUpdate() {
        Log("onUpdate");
    }

    @Override // online.cmn.sdk.ui.SDKManager.PaymentCallback
    public void onPaymentFail(String str) {
        Log("onPaymentFail:" + str);
    }

    @Override // online.cmn.sdk.ui.SDKManager.PaymentCallback
    public void onPaymentSuccess(ChargeToGameResultModel chargeToGameResultModel) {
        Log("onPaymentSuccess:" + chargeToGameResultModel.toString());
    }

    @Override // online.cmn.sdk.ui.SDKManager.AuthCallback
    public void onNeedVerifyPhone(int i) throws Exception {
        SDKManager.INSTANCE.verifyPhone(PipActivity.DEFAULT_ACTIVITY, PipActivity.DEFAULT_ACTIVITY, i);
    }

    @Override // online.cmn.sdk.ui.SDKManager.AuthCallback
    public void onCheckVerifyOTP(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "message");
    }
}
