package online.cmn.sdk.ui.main.activity;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import androidx.activity.OnBackPressedCallback;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import online.cmn.sdk.data.model.NotificationModel;
import online.cmn.sdk.databinding.ActivityNotificationSdkBinding;
import online.cmn.sdk.ui.base.BaseActivitySDK;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.AppMessage;
import online.cmn.sdk.utils.ConstantSDK;

/* JADX INFO: compiled from: NotificationSDKActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0011\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u000bH\u0002J\b\u0010\u0013\u001a\u00020\u000bH\u0014R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lonline/cmn/sdk/ui/main/activity/NotificationSDKActivity;", "Lonline/cmn/sdk/ui/base/BaseActivitySDK;", "Lonline/cmn/sdk/databinding/ActivityNotificationSdkBinding;", "<init>", "()V", "bindingInflater", "Lkotlin/Function1;", "Landroid/view/LayoutInflater;", "getBindingInflater", "()Lkotlin/jvm/functions/Function1;", "initValue", "", "savedInstanceState", "Landroid/os/Bundle;", "intent", "Landroid/content/Intent;", "onNewIntent", "handleActionNotificationFCM", "startLauncherActivity", "onBackNavigationRequested", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NotificationSDKActivity extends BaseActivitySDK<ActivityNotificationSdkBinding> {
    @Override // online.cmn.sdk.ui.base.BaseActivitySDK
    public Function1<LayoutInflater, ActivityNotificationSdkBinding> getBindingInflater() {
        return NotificationSDKActivity$bindingInflater$1.INSTANCE;
    }

    @Override // online.cmn.sdk.ui.base.BaseActivitySDK
    protected void initValue(Bundle savedInstanceState, Intent intent) {
        super.initValue(savedInstanceState, intent);
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: online.cmn.sdk.ui.main.activity.NotificationSDKActivity$initValue$onBackPressedCallback$1
            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
            }
        });
        handleActionNotificationFCM(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        handleActionNotificationFCM(intent);
    }

    private final void handleActionNotificationFCM(Intent intent) {
        if (intent == null || !intent.hasExtra("DataNotification")) {
            return;
        }
        try {
            String strCheckNull = AppFuncSDKKt.checkNull(intent.getStringExtra("DataNotification"));
            if (AppFuncSDKKt.checkNull(strCheckNull).length() <= 0) {
                Log.d(ConstantSDK.LOG_TAG_ERROR, "Notification Data is empty");
                finish();
                startLauncherActivity();
                return;
            }
            Json jsonParser = AppFuncSDKKt.getJsonParser();
            KSerializer<Object> kSerializerSerializer = SerializersKt.serializer(jsonParser.getSerializersModule(), Reflection.typeOf(NotificationModel.class));
            if (kSerializerSerializer != null) {
                NotificationModel notificationModel = (NotificationModel) jsonParser.decodeFromString(kSerializerSerializer, strCheckNull);
                if (notificationModel.isShowDialog()) {
                    if (notificationModel.isDialogMessage()) {
                        AppMessage.ShowMessage showMessage = new AppMessage.ShowMessage(this, null, null, null, null, 30, null);
                        showMessage.setTitle(notificationModel.getTitleDialog());
                        showMessage.setMessage(notificationModel.getMessageDialog());
                        showMessage.setListener(new AppMessage.EventMessage() { // from class: online.cmn.sdk.ui.main.activity.NotificationSDKActivity$handleActionNotificationFCM$1$1$1
                            @Override // online.cmn.sdk.utils.AppMessage.EventMessage
                            public /* bridge */ void onClickCancel() {
                                AppMessage.EventMessage.CC.$default$onClickCancel(this);
                            }

                            @Override // online.cmn.sdk.utils.AppMessage.EventMessage
                            public void onClickConfirm() {
                                AppMessage.EventMessage.CC.$default$onClickConfirm(this);
                                this.this$0.finish();
                            }
                        });
                        showMessage.show();
                        return;
                    }
                    AppMessage.ShowMessageConfirm showMessageConfirm = new AppMessage.ShowMessageConfirm(this, null, null, null, null, null, 62, null);
                    showMessageConfirm.setTitle(notificationModel.getTitleDialog());
                    showMessageConfirm.setMessage(notificationModel.getMessageDialog());
                    showMessageConfirm.setListener(new AppMessage.EventMessage() { // from class: online.cmn.sdk.ui.main.activity.NotificationSDKActivity$handleActionNotificationFCM$1$2$1
                        @Override // online.cmn.sdk.utils.AppMessage.EventMessage
                        public void onClickConfirm() {
                            AppMessage.EventMessage.CC.$default$onClickConfirm(this);
                            this.this$0.finish();
                        }

                        @Override // online.cmn.sdk.utils.AppMessage.EventMessage
                        public void onClickCancel() {
                            AppMessage.EventMessage.CC.$default$onClickCancel(this);
                            this.this$0.finish();
                        }
                    });
                    showMessageConfirm.show();
                    return;
                }
                finish();
                startLauncherActivity();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.serialization.KSerializer<T>");
        } catch (Exception e) {
            Log.d(ConstantSDK.LOG_TAG_ERROR, AppFuncSDKKt.checkNull(e.getMessage()));
            finish();
            startLauncherActivity();
        }
    }

    private final void startLauncherActivity() {
        try {
            PackageManager packageManager = getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            startActivity(packageManager.getLaunchIntentForPackage(getPackageName()));
        } catch (Exception e) {
            Log.e(ConstantSDK.LOG_TAG_ERROR, "startLauncherActivity: " + AppFuncSDKKt.checkNull(e.getMessage()));
        }
    }

    @Override // online.cmn.sdk.ui.base.BaseActivitySDK
    protected void onBackNavigationRequested() {
        super.onBackNavigationRequested();
    }
}
