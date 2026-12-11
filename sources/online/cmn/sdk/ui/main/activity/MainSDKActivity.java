package online.cmn.sdk.ui.main.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import defpackage.LoginSDKFragment;
import defpackage.VerifyPhoneSDKFragment;
import java.util.Date;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import online.cmn.sdk.R;
import online.cmn.sdk.data.manager.PhoneVerificationManagerSDK;
import online.cmn.sdk.data.manager.SessionManagerSDK;
import online.cmn.sdk.data.manager.WebViewManager;
import online.cmn.sdk.data.model.ConfigModel;
import online.cmn.sdk.data.model.DataVerifyModel;
import online.cmn.sdk.data.model.UserModel;
import online.cmn.sdk.data.model.data_api.DataConfigPostAPI;
import online.cmn.sdk.data.network.utils_network.Resource;
import online.cmn.sdk.data.network.utils_network.ResourceKt;
import online.cmn.sdk.data.network.utils_network.ServiceResponse;
import online.cmn.sdk.databinding.ActivityMainSdkBinding;
import online.cmn.sdk.ui.SDKManager;
import online.cmn.sdk.ui.base.BaseActivitySDK;
import online.cmn.sdk.ui.main.fragment.main.EventSDKFragment;
import online.cmn.sdk.ui.main.fragment.main.ForgotPasswordSDKFragment;
import online.cmn.sdk.ui.main.fragment.main.LoginAccountSDKFragment;
import online.cmn.sdk.ui.main.fragment.main.RegisterSDKFragment;
import online.cmn.sdk.ui.main.fragment.main.SyncAccountSDKFragment;
import online.cmn.sdk.ui.main.fragment.main.WebViewSDKFragment;
import online.cmn.sdk.ui.view_model.GetConfigVM;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.AppMessage;
import online.cmn.sdk.utils.ConstantSDK;
import online.cmn.sdk.utils.DateTimeUtilsSDK;
import online.cmn.sdk.utils.HashUtilsSDK;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: compiled from: MainSDKActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 D2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\u0012\u001a\u00020\u0010J\u0006\u0010\u0013\u001a\u00020\u0010J\u001c\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0014J\b\u0010\u001f\u001a\u00020\u001aH\u0002J\u0012\u0010 \u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\b\u0010!\u001a\u00020\u001aH\u0002J\b\u0010\"\u001a\u00020\u001aH\u0002J\u0014\u0010#\u001a\u00020\u001a2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u000eH\u0002J\b\u0010%\u001a\u00020\u001aH\u0002J\u000e\u0010&\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u000eJ\u0018\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u000e2\b\b\u0002\u0010+\u001a\u00020\u000eJ\u0018\u0010,\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u000eH\u0002J\u0018\u0010-\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\u000eH\u0002J\u000e\u0010/\u001a\u00020\u001a2\u0006\u00100\u001a\u000201J\b\u00102\u001a\u00020\u001aH\u0002J\u0006\u00103\u001a\u00020\u001aJ\u0010\u00104\u001a\u00020\u001a2\b\b\u0002\u00105\u001a\u00020\u0010J\b\u00106\u001a\u00020\u001aH\u0002J\u0006\u00107\u001a\u00020\u001aJ\u0006\u00108\u001a\u00020\u001aJ\b\u00109\u001a\u00020\u001aH\u0002J\b\u0010:\u001a\u00020\u001aH\u0014J\u0006\u0010;\u001a\u00020\u001aJ\b\u0010<\u001a\u00020\u001aH\u0014J\u0010\u0010=\u001a\u00020\u001a2\u0006\u0010>\u001a\u00020\u001cH\u0014J\"\u0010?\u001a\u00020\u001a2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020A2\b\u0010C\u001a\u0004\u0018\u00010\u001eH\u0014R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006E"}, d2 = {"Lonline/cmn/sdk/ui/main/activity/MainSDKActivity;", "Lonline/cmn/sdk/ui/base/BaseActivitySDK;", "Lonline/cmn/sdk/databinding/ActivityMainSdkBinding;", "<init>", "()V", "getConfigVM", "Lonline/cmn/sdk/ui/view_model/GetConfigVM;", "getGetConfigVM", "()Lonline/cmn/sdk/ui/view_model/GetConfigVM;", "getConfigVM$delegate", "Lkotlin/Lazy;", "fragmentCurrent", "Landroidx/fragment/app/Fragment;", "typeGetConfig", "", "isRefreshUserPayment", "", "isRefreshUserEvent", "getIsRefreshUserPayment", "getIsRefreshUserEvent", "bindingInflater", "Lkotlin/Function1;", "Landroid/view/LayoutInflater;", "getBindingInflater", "()Lkotlin/jvm/functions/Function1;", "initValue", "", "savedInstanceState", "Landroid/os/Bundle;", "intent", "Landroid/content/Intent;", "initWebViewResultListener", "init", "updateFragmentCurrent", "initAPI", "onFailedGetConfig", "e", "sentDataConfig", "getConfigApp", "openScreen", "screen", "navigateToWebView", "requestSource", "url", "openWebViewScreen", "handleWebViewError", "errorMessage", "checkVerifyPhone", "user", "Lonline/cmn/sdk/data/model/UserModel;", "addFragment", "closeScreen", "hideShowScreen", "b", "setDataConfig", "setResultRefreshAccessTokenPayment", "setResultRefreshAccessTokenEvent", "closeAllScreen", "onBackNavigationRequested", "handleChangeScreenSize", "onStart", "onSaveInstanceState", "outState", "onActivityResult", "requestCode", "", "resultCode", "data", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MainSDKActivity extends BaseActivitySDK<ActivityMainSdkBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int REQUEST_CODE_REFRESH_ACCESS_TOKEN = 2102;
    public static final String TYPE_GET_CONFIG_FORGOT_PASSWORD = "type-get-config-forgot-password";
    public static final String TYPE_GET_CONFIG_INIT = "type-get-config-init";
    public static final String TYPE_GET_CONFIG_LOGIN_FACEBOOK = "type-get-config-login-facebook";
    public static final String TYPE_GET_CONFIG_LOGIN_GOOGLE = "type-get-config-login-google";
    public static final String TYPE_GET_CONFIG_LOGIN_SDK = "type-get-config-login-sdk";
    public static final String TYPE_GET_CONFIG_PLAY_NOW = "type-get-config-login-play-now";
    public static final String TYPE_GET_CONFIG_REFRESH_USER = "type-get-config-refresh-user";
    public static final String TYPE_GET_CONFIG_REGISTER = "type-get-config-register";
    public static final String TYPE_GET_CONFIG_SYNC_ACCOUNT = "type-get-config-sync_account";
    private Fragment fragmentCurrent;

    /* JADX INFO: renamed from: getConfigVM$delegate, reason: from kotlin metadata */
    private final Lazy getConfigVM;
    private boolean isRefreshUserEvent;
    private boolean isRefreshUserPayment;
    private String typeGetConfig;

    public MainSDKActivity() {
        final MainSDKActivity mainSDKActivity = this;
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.getConfigVM = LazyKt.lazy(new Function0<GetConfigVM>() { // from class: online.cmn.sdk.ui.main.activity.MainSDKActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, online.cmn.sdk.ui.view_model.GetConfigVM] */
            @Override // kotlin.jvm.functions.Function0
            public final GetConfigVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(mainSDKActivity, Reflection.getOrCreateKotlinClass(GetConfigVM.class), qualifier, b);
            }
        });
        this.typeGetConfig = "";
    }

    private final GetConfigVM getGetConfigVM() {
        return (GetConfigVM) this.getConfigVM.getValue();
    }

    public final boolean getIsRefreshUserPayment() {
        return this.isRefreshUserPayment;
    }

    public final boolean getIsRefreshUserEvent() {
        return this.isRefreshUserEvent;
    }

    @Override // online.cmn.sdk.ui.base.BaseActivitySDK
    public Function1<LayoutInflater, ActivityMainSdkBinding> getBindingInflater() {
        return MainSDKActivity$bindingInflater$1.INSTANCE;
    }

    /* JADX INFO: compiled from: MainSDKActivity.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0007J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u0018J \u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lonline/cmn/sdk/ui/main/activity/MainSDKActivity$Companion;", "", "<init>", "()V", "REQUEST_CODE_REFRESH_ACCESS_TOKEN", "", "TYPE_GET_CONFIG_INIT", "", "TYPE_GET_CONFIG_REGISTER", "TYPE_GET_CONFIG_LOGIN_SDK", "TYPE_GET_CONFIG_LOGIN_FACEBOOK", "TYPE_GET_CONFIG_LOGIN_GOOGLE", "TYPE_GET_CONFIG_PLAY_NOW", "TYPE_GET_CONFIG_FORGOT_PASSWORD", "TYPE_GET_CONFIG_SYNC_ACCOUNT", "TYPE_GET_CONFIG_REFRESH_USER", "startMainSDKActivity", "", "context", "Landroid/content/Context;", "screenAction", "activity", "Landroid/app/Activity;", "isRefreshUserPayment", "", "startMainSDKActivityRefreshUserEvent", "isRefreshUserEvent", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void startMainSDKActivity(Context context, String screenAction) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(screenAction, "screenAction");
            Intent intent = new Intent(context, (Class<?>) MainSDKActivity.class);
            intent.addFlags(268435456);
            intent.addFlags(536870912);
            intent.putExtra(ConstantSDK.KeyIntent.keyScreenAction, screenAction);
            context.startActivity(intent);
        }

        public static /* synthetic */ void startMainSDKActivity$default(Companion companion, Activity activity, String str, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            companion.startMainSDKActivity(activity, str, z);
        }

        public final void startMainSDKActivity(Activity activity, String screenAction, boolean isRefreshUserPayment) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(screenAction, "screenAction");
            Intent intent = new Intent(activity, (Class<?>) MainSDKActivity.class);
            intent.putExtra(ConstantSDK.KeyIntent.keyScreenAction, screenAction);
            intent.putExtra(ConstantSDK.KeyIntent.keyIsRefreshUserPayment, isRefreshUserPayment);
            activity.startActivityForResult(intent, 2102);
        }

        public static /* synthetic */ void startMainSDKActivityRefreshUserEvent$default(Companion companion, Activity activity, String str, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            companion.startMainSDKActivityRefreshUserEvent(activity, str, z);
        }

        public final void startMainSDKActivityRefreshUserEvent(Activity activity, String screenAction, boolean isRefreshUserEvent) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(screenAction, "screenAction");
            Intent intent = new Intent(activity, (Class<?>) MainSDKActivity.class);
            intent.putExtra(ConstantSDK.KeyIntent.keyScreenAction, screenAction);
            intent.putExtra(ConstantSDK.KeyIntent.keyIsRefreshUserEvent, isRefreshUserEvent);
            activity.startActivityForResult(intent, 2102);
        }
    }

    @Override // online.cmn.sdk.ui.base.BaseActivitySDK
    protected void initValue(Bundle savedInstanceState, Intent intent) {
        super.initValue(savedInstanceState, intent);
        initWebViewResultListener();
        init(savedInstanceState);
        initAPI();
        getConfigApp(TYPE_GET_CONFIG_INIT);
    }

    private final void initWebViewResultListener() {
        getSupportFragmentManager().setFragmentResultListener(ConstantSDK.KeyRequestKey.WEBVIEW_RESULT_TO_ACTIVITY, this, new FragmentResultListener() { // from class: online.cmn.sdk.ui.main.activity.MainSDKActivity$$ExternalSyntheticLambda2
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                MainSDKActivity.initWebViewResultListener$lambda$0(this.f$0, str, bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initWebViewResultListener$lambda$0(MainSDKActivity mainSDKActivity, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (Intrinsics.areEqual(bundle.getString(ConstantSDK.KeyIntent.keyResultAction), ConstantSDK.ResultAction.SET_DATA_CONFIG)) {
            mainSDKActivity.setDataConfig();
        }
    }

    private final void init(Bundle savedInstanceState) {
        hideLoading();
        this.isRefreshUserPayment = getIntent().getBooleanExtra(ConstantSDK.KeyIntent.keyIsRefreshUserPayment, false);
        this.isRefreshUserEvent = getIntent().getBooleanExtra(ConstantSDK.KeyIntent.keyIsRefreshUserEvent, false);
        if (savedInstanceState == null || !savedInstanceState.getBoolean(ConstantSDK.KeyIntent.keyScreenActionActive, false)) {
            openScreen(AppFuncSDKKt.checkNull(getIntent().getStringExtra(ConstantSDK.KeyIntent.keyScreenAction)));
        } else {
            updateFragmentCurrent();
            if (savedInstanceState != null) {
                this.isRefreshUserPayment = savedInstanceState.getBoolean(ConstantSDK.KeyIntent.keyIsRefreshUserPayment, false);
                this.isRefreshUserEvent = savedInstanceState.getBoolean(ConstantSDK.KeyIntent.keyIsRefreshUserEvent, false);
            }
        }
        getSupportFragmentManager().addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() { // from class: online.cmn.sdk.ui.main.activity.MainSDKActivity$$ExternalSyntheticLambda0
            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            public final void onBackStackChanged() {
                this.f$0.updateFragmentCurrent();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateFragmentCurrent() {
        if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
            this.fragmentCurrent = getSupportFragmentManager().findFragmentByTag(getSupportFragmentManager().getBackStackEntryAt(getSupportFragmentManager().getBackStackEntryCount() - 1).getName());
            handleChangeScreenSize();
        }
    }

    private final void initAPI() {
        getGetConfigVM().getResponse().observe(this, new Observer() { // from class: online.cmn.sdk.ui.main.activity.MainSDKActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainSDKActivity.initAPI$lambda$0(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAPI$lambda$0(final MainSDKActivity mainSDKActivity, Resource resource) {
        switch (resource.getStatus()) {
            case 90:
                Intrinsics.checkNotNull(resource);
                ResourceKt.getResponse(resource, new Function1() { // from class: online.cmn.sdk.ui.main.activity.MainSDKActivity$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainSDKActivity.initAPI$lambda$0$0(this.f$0, (ServiceResponse) obj);
                    }
                }, new Function0() { // from class: online.cmn.sdk.ui.main.activity.MainSDKActivity$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainSDKActivity.initAPI$lambda$0$1(this.f$0);
                    }
                });
                mainSDKActivity.hideLoading();
                break;
            case 91:
                mainSDKActivity.showLoading();
                break;
            case 92:
                mainSDKActivity.hideLoading();
                AppFuncSDKKt.toast$default((Context) mainSDKActivity, resource.getMessage(), false, 2, (Object) null);
                mainSDKActivity.onFailedGetConfig(resource.getMessage());
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initAPI$lambda$0$0(MainSDKActivity mainSDKActivity, ServiceResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        mainSDKActivity.getUserManager().storeConfig((ConfigModel) response.getData());
        if (WebViewManager.INSTANCE.needShowBanner((ConfigModel) response.getData())) {
            navigateToWebView$default(mainSDKActivity, "CONFIG", null, 2, null);
        } else {
            if (SessionManagerSDK.INSTANCE.getInstance().getSessionIsFirstLogin() && Intrinsics.areEqual(((ConfigModel) response.getData()).getForceQuickPlay(), "1") && mainSDKActivity.getUserManager().getUser() == null) {
                mainSDKActivity.typeGetConfig = TYPE_GET_CONFIG_PLAY_NOW;
            }
            mainSDKActivity.setConfig((ConfigModel) response.getData());
            mainSDKActivity.getUserManager().storeConfig((ConfigModel) response.getData());
            mainSDKActivity.sentDataConfig();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initAPI$lambda$0$1(MainSDKActivity mainSDKActivity) {
        onFailedGetConfig$default(mainSDKActivity, null, 1, null);
        return Unit.INSTANCE;
    }

    static /* synthetic */ void onFailedGetConfig$default(MainSDKActivity mainSDKActivity, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mainSDKActivity.getString(R.string.an_error_occurred_would_you_like_to_try_again);
        }
        mainSDKActivity.onFailedGetConfig(str);
    }

    private final void onFailedGetConfig(String e) {
        setConfig(null);
        AppMessage.ShowMessageConfirm showMessageConfirm = new AppMessage.ShowMessageConfirm(this, null, null, null, null, null, 62, null);
        String string = getString(R.string.notification);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        showMessageConfirm.setTitle(string);
        Intrinsics.checkNotNull(e);
        showMessageConfirm.setMessage(e);
        String string2 = getString(R.string.try_again);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        showMessageConfirm.setTextConfirm(string2);
        String string3 = getString(R.string.exit);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        showMessageConfirm.setTextCancel(string3);
        showMessageConfirm.setListener(new AppMessage.EventMessage() { // from class: online.cmn.sdk.ui.main.activity.MainSDKActivity$onFailedGetConfig$1$1
            @Override // online.cmn.sdk.utils.AppMessage.EventMessage
            public void onClickCancel() {
                AppMessage.EventMessage.CC.$default$onClickCancel(this);
                this.this$0.finish();
                this.this$0.moveTaskToBack(true);
                Process.killProcess(Process.myPid());
                System.exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            }

            @Override // online.cmn.sdk.utils.AppMessage.EventMessage
            public void onClickConfirm() {
                AppMessage.EventMessage.CC.$default$onClickConfirm(this);
                MainSDKActivity mainSDKActivity = this.this$0;
                mainSDKActivity.getConfigApp(mainSDKActivity.typeGetConfig);
            }
        });
        showMessageConfirm.show();
    }

    private final void sentDataConfig() {
        if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
            int backStackEntryCount = getSupportFragmentManager().getBackStackEntryCount();
            for (int i = 0; i < backStackEntryCount; i++) {
                Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(getSupportFragmentManager().getBackStackEntryAt(i).getName());
                ConfigModel config = getConfig();
                if (config != null) {
                    if (fragmentFindFragmentByTag instanceof LoginSDKFragment) {
                        ((LoginSDKFragment) fragmentFindFragmentByTag).setConfigApp(config, this.typeGetConfig);
                    } else if (fragmentFindFragmentByTag instanceof LoginAccountSDKFragment) {
                        ((LoginAccountSDKFragment) fragmentFindFragmentByTag).setConfigApp(config, this.typeGetConfig);
                    } else if (fragmentFindFragmentByTag instanceof RegisterSDKFragment) {
                        ((RegisterSDKFragment) fragmentFindFragmentByTag).setConfigApp(config, this.typeGetConfig);
                    } else if (fragmentFindFragmentByTag instanceof ForgotPasswordSDKFragment) {
                        ((ForgotPasswordSDKFragment) fragmentFindFragmentByTag).setConfigApp(config, this.typeGetConfig);
                    } else if (fragmentFindFragmentByTag instanceof SyncAccountSDKFragment) {
                        ((SyncAccountSDKFragment) fragmentFindFragmentByTag).setConfigApp(config, this.typeGetConfig);
                    } else if (fragmentFindFragmentByTag instanceof EventSDKFragment) {
                        ((EventSDKFragment) fragmentFindFragmentByTag).setConfigApp(config, this.typeGetConfig);
                    }
                }
            }
        }
    }

    public final void getConfigApp(String typeGetConfig) {
        Intrinsics.checkNotNullParameter(typeGetConfig, "typeGetConfig");
        if (getConfig() == null) {
            this.typeGetConfig = typeGetConfig;
            String timeToNumber = DateTimeUtilsSDK.INSTANCE.formatTimeToNumber(new Date());
            String string = getString(R.string.BASE_URL);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String versionCodeGame = SDKManager.INSTANCE.getVersionCodeGame();
            String versionCodeGame2 = SDKManager.INSTANCE.getVersionCodeGame();
            String versionNameGame = SDKManager.INSTANCE.getVersionNameGame();
            String packageNameGame = SDKManager.INSTANCE.getPackageNameGame();
            String string2 = getString(R.string.APP_KEY);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            getGetConfigVM().callAPI(new DataConfigPostAPI(versionCodeGame, versionCodeGame2, versionNameGame, packageNameGame, string, string2, AppFuncSDKKt.getMyDeviceId(this), SDKManager.INSTANCE.getVersionNameSDK(), AppFuncSDKKt.getLocalIpAddress(), "android", timeToNumber, HashUtilsSDK.INSTANCE.getHashCodeConfig(getBaseContext(), timeToNumber), SessionManagerSDK.INSTANCE.getInstance().getSessionDataCPCode()));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void openScreen(String screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.fragmentCurrent = null;
        switch (screen.hashCode()) {
            case -2084123217:
                if (screen.equals(ConstantSDK.KeyScreen.keyScreenEvent)) {
                    this.fragmentCurrent = EventSDKFragment.INSTANCE.newInstance();
                }
                break;
            case -2081559961:
                if (screen.equals(ConstantSDK.KeyScreen.keyScreenSyncAccount)) {
                    this.fragmentCurrent = SyncAccountSDKFragment.Companion.newInstance();
                }
                break;
            case -2077865346:
                if (screen.equals(ConstantSDK.KeyScreen.keyScreenLogin)) {
                    this.fragmentCurrent = LoginSDKFragment.Companion.newInstance();
                }
                break;
            case -1933018263:
                if (screen.equals(ConstantSDK.KeyScreen.keyScreenForgotPassword)) {
                    this.fragmentCurrent = ForgotPasswordSDKFragment.INSTANCE.newInstance();
                }
                break;
            case -1225121846:
                if (screen.equals(ConstantSDK.KeyScreen.keyScreenVerifyPhone)) {
                    this.fragmentCurrent = VerifyPhoneSDKFragment.INSTANCE.newInstance();
                }
                break;
            case -1035763858:
                if (screen.equals(ConstantSDK.KeyScreen.keyScreenRegister)) {
                    this.fragmentCurrent = RegisterSDKFragment.INSTANCE.newInstance();
                }
                break;
            case -101536305:
                if (screen.equals(ConstantSDK.KeyScreen.keyScreenLoginAccount)) {
                    this.fragmentCurrent = LoginAccountSDKFragment.INSTANCE.newInstance();
                }
                break;
            case 575323564:
                if (screen.equals(ConstantSDK.KeyScreen.keyScreenVipMember)) {
                    navigateToWebView$default(this, "VIP_MEMBER_BANNER", null, 2, null);
                    return;
                }
                break;
            case 1876057173:
                if (screen.equals(ConstantSDK.KeyScreen.keyScreenCheckVerifyOTP)) {
                    navigateToWebView$default(this, ConstantSDK.RequestSource.CHECK_VERIFY_OTP, null, 2, null);
                    return;
                }
                break;
        }
        addFragment();
    }

    public static /* synthetic */ void navigateToWebView$default(MainSDKActivity mainSDKActivity, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        mainSDKActivity.navigateToWebView(str, str2);
    }

    public final void navigateToWebView(final String requestSource, final String url) {
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        Intrinsics.checkNotNullParameter(url, "url");
        WebViewManager.INSTANCE.validateWebView(this, new WebViewManager.WebViewCallBack() { // from class: online.cmn.sdk.ui.main.activity.MainSDKActivity.navigateToWebView.1
            @Override // online.cmn.sdk.data.manager.WebViewManager.WebViewCallBack
            public void onWebViewReady() {
                MainSDKActivity.this.openWebViewScreen(requestSource, url);
            }

            @Override // online.cmn.sdk.data.manager.WebViewManager.WebViewCallBack
            public void onWebViewError(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                MainSDKActivity.this.handleWebViewError(requestSource, message);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openWebViewScreen(String requestSource, String url) {
        this.fragmentCurrent = null;
        this.fragmentCurrent = WebViewSDKFragment.INSTANCE.newInstance(requestSource, url);
        addFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void handleWebViewError(String requestSource, String errorMessage) {
        AppFuncSDKKt.toast((Context) this, errorMessage, true);
        switch (requestSource.hashCode()) {
            case -1994294577:
                if (!requestSource.equals("REFRESH_USER")) {
                    return;
                }
                break;
            case -1331812856:
                if (!requestSource.equals(ConstantSDK.RequestSource.VERIFY_PHONE)) {
                    return;
                }
                break;
            case -275577751:
                if (!requestSource.equals(ConstantSDK.RequestSource.SYNC_ACCOUNT)) {
                    return;
                }
                break;
            case 72611657:
                if (!requestSource.equals("LOGIN")) {
                    return;
                }
                break;
            case 92413603:
                if (!requestSource.equals("REGISTER")) {
                    return;
                }
                break;
            case 937824175:
                if (requestSource.equals("VIP_MEMBER_BANNER")) {
                    finish();
                    return;
                }
                return;
            case 1269477814:
                if (requestSource.equals(ConstantSDK.RequestSource.EVENT_DETAIL)) {
                    closeScreen();
                    return;
                }
                return;
            case 1993504578:
                if (requestSource.equals("CONFIG")) {
                    onFailedGetConfig$default(this, null, 1, null);
                    return;
                }
                return;
            default:
                return;
        }
        getUserManager().clearUser();
    }

    public final void checkVerifyPhone(UserModel user) {
        SDKManager.AuthCallback authCallback$sdk_release;
        Intrinsics.checkNotNullParameter(user, "user");
        closeAllScreen();
        Pair<Boolean, Integer> pairCheckVerifyPhoneStatus = PhoneVerificationManagerSDK.INSTANCE.checkVerifyPhoneStatus(user);
        boolean zBooleanValue = pairCheckVerifyPhoneStatus.component1().booleanValue();
        int iIntValue = pairCheckVerifyPhoneStatus.component2().intValue();
        if (zBooleanValue) {
            getAnalyticsAppManager().setEventVerifyPhone();
            hideShowScreen(false);
            openScreen(ConstantSDK.KeyScreen.keyScreenVerifyPhone);
            DataVerifyModel verifyPhoneData = user.getVerifyPhoneData();
            if (verifyPhoneData == null || verifyPhoneData.isVerify() != 1 || iIntValue <= 0 || (authCallback$sdk_release = SDKManager.INSTANCE.getAuthCallback$sdk_release()) == null) {
                return;
            }
            authCallback$sdk_release.onNeedVerifyPhone(iIntValue);
            return;
        }
        finish();
    }

    private final void addFragment() {
        Fragment fragment = this.fragmentCurrent;
        if (fragment == null) {
            String string = getString(R.string.unspecified_request);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            AppFuncSDKKt.toast$default((Context) this, string, false, 2, (Object) null);
            finish();
            return;
        }
        Map mapEmptyMap = MapsKt.emptyMap();
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.open_screen_anim, R.anim.close_screen_anim, R.anim.open_screen_anim, R.anim.close_screen_anim);
        fragmentTransactionBeginTransaction.add(R.id.frmContainer, fragment, fragment.getClass().getSimpleName());
        fragmentTransactionBeginTransaction.addToBackStack(fragment.getClass().getSimpleName());
        for (Map.Entry entry : mapEmptyMap.entrySet()) {
            String str = (String) entry.getKey();
            View view = (View) entry.getValue();
            ViewCompat.setTransitionName(view, str);
            fragmentTransactionBeginTransaction.addSharedElement(view, str);
        }
        fragmentTransactionBeginTransaction.commit();
    }

    public final void closeScreen() {
        if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
            getSupportFragmentManager().popBackStack();
        }
    }

    public static /* synthetic */ void hideShowScreen$default(MainSDKActivity mainSDKActivity, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        mainSDKActivity.hideShowScreen(z);
    }

    public final void hideShowScreen(boolean b) {
        getBinding().frmContainer.setVisibility(b ? 0 : 8);
    }

    private final void setDataConfig() {
        ConfigModel config = getUserManager().getConfig();
        if (config != null) {
            setConfig(config);
            sentDataConfig();
        } else {
            onFailedGetConfig$default(this, null, 1, null);
        }
    }

    public final void setResultRefreshAccessTokenPayment() {
        Intent intent = new Intent();
        intent.putExtra(ConstantSDK.KeyIntent.keyIsRefreshUserPayment, true);
        setResult(-1, intent);
        finish();
    }

    public final void setResultRefreshAccessTokenEvent() {
        Intent intent = new Intent();
        intent.putExtra(ConstantSDK.KeyIntent.keyIsRefreshUserEvent, true);
        setResult(-1, intent);
        finish();
    }

    private final void closeAllScreen() {
        if (getSupportFragmentManager().getBackStackEntryCount() <= 0) {
            return;
        }
        int backStackEntryCount = getSupportFragmentManager().getBackStackEntryCount();
        int i = 1;
        if (1 > backStackEntryCount) {
            return;
        }
        while (true) {
            getSupportFragmentManager().popBackStack();
            if (i == backStackEntryCount) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // online.cmn.sdk.ui.base.BaseActivitySDK
    protected void onBackNavigationRequested() {
        super.onBackNavigationRequested();
        if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
            Fragment fragment = this.fragmentCurrent;
            if (fragment instanceof SyncAccountSDKFragment) {
                Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type online.cmn.sdk.ui.main.fragment.main.SyncAccountSDKFragment");
                ((SyncAccountSDKFragment) fragment).onSyncAccountNone();
            } else {
                if (fragment instanceof EventSDKFragment) {
                    finish();
                    return;
                }
                if (fragment instanceof WebViewSDKFragment) {
                    Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type online.cmn.sdk.ui.main.fragment.main.WebViewSDKFragment");
                    ((WebViewSDKFragment) fragment).handleBackPressed();
                } else if (getSupportFragmentManager().getBackStackEntryCount() > 1) {
                    closeScreen();
                }
            }
        }
    }

    public final void handleChangeScreenSize() {
        Fragment fragment = this.fragmentCurrent;
        if ((fragment instanceof EventSDKFragment) || (fragment instanceof VerifyPhoneSDKFragment) || (fragment instanceof WebViewSDKFragment)) {
            getBinding().frmContainer.setAlpha(1.0f);
            AppFuncSDKKt.handleSizeContentTabEvent(this);
            changeStatusBarColor();
        } else {
            resetStatusBarColor();
            getBinding().frmContainer.setAlpha(0.9f);
            AppFuncSDKKt.handleSizeContent(this);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        handleChangeScreenSize();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean(ConstantSDK.KeyIntent.keyScreenActionActive, true);
        outState.putBoolean(ConstantSDK.KeyIntent.keyIsRefreshUserPayment, this.isRefreshUserPayment);
        outState.putBoolean(ConstantSDK.KeyIntent.keyIsRefreshUserEvent, this.isRefreshUserEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Fragment fragment = this.fragmentCurrent;
        if (fragment instanceof LoginSDKFragment) {
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type <root>.LoginSDKFragment");
            ((LoginSDKFragment) fragment).handleResult(requestCode, resultCode, data);
        } else if (fragment instanceof EventSDKFragment) {
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type online.cmn.sdk.ui.main.fragment.main.EventSDKFragment");
            ((EventSDKFragment) fragment).handleResult(requestCode, resultCode, data);
        }
    }
}
