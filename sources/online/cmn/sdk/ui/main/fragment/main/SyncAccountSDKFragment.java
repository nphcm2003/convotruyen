package online.cmn.sdk.ui.main.fragment.main;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.Observer;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import online.cmn.sdk.R;
import online.cmn.sdk.data.manager.AnalyticsAppManagerSDK;
import online.cmn.sdk.data.manager.SessionManagerSDK;
import online.cmn.sdk.data.manager.WebViewManager;
import online.cmn.sdk.data.model.ConfigModel;
import online.cmn.sdk.data.model.DataVerifyModel;
import online.cmn.sdk.data.model.InputRegisterModel;
import online.cmn.sdk.data.model.UserModel;
import online.cmn.sdk.data.model.data_api.DataSyncAccountPostAPI;
import online.cmn.sdk.data.network.utils_network.Resource;
import online.cmn.sdk.data.network.utils_network.ResourceKt;
import online.cmn.sdk.data.network.utils_network.ServiceResponse;
import online.cmn.sdk.databinding.FragmentSyncAccountSdkBinding;
import online.cmn.sdk.ui.SDKManager;
import online.cmn.sdk.ui.base.BaseFragmentSDK;
import online.cmn.sdk.ui.main.activity.MainSDKActivity;
import online.cmn.sdk.ui.view_model.user.PostSyncAccountVM;
import online.cmn.sdk.ui.views.InputCustomView;
import online.cmn.sdk.utils.AdjustUtilsSDK;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.ConstantSDK;
import online.cmn.sdk.utils.DateTimeUtilsSDK;
import online.cmn.sdk.utils.HashUtilsSDK;
import online.cmn.sdk.utils.internet.NetworkUtils;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: compiled from: SyncAccountSDKFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001/B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u001a\u0010\u001b\u001a\u00020\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001fJ\b\u0010 \u001a\u00020\u0016H\u0002J\b\u0010!\u001a\u00020\u0016H\u0002J\b\u0010\"\u001a\u00020\u0016H\u0002J\u0012\u0010#\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020&H\u0002J\u001c\u0010'\u001a\u00020\u00162\u0012\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0*0)H\u0002J\u0006\u0010+\u001a\u00020\u0016J\b\u0010,\u001a\u00020\u0016H\u0002J\b\u0010-\u001a\u00020\u0012H\u0002J\b\u0010.\u001a\u00020\u0016H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010\u000e\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u00060"}, d2 = {"Lonline/cmn/sdk/ui/main/fragment/main/SyncAccountSDKFragment;", "Lonline/cmn/sdk/ui/base/BaseFragmentSDK;", "Lonline/cmn/sdk/databinding/FragmentSyncAccountSdkBinding;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "postSyncAccountVM", "Lonline/cmn/sdk/ui/view_model/user/PostSyncAccountVM;", "getPostSyncAccountVM", "()Lonline/cmn/sdk/ui/view_model/user/PostSyncAccountVM;", "postSyncAccountVM$delegate", "Lkotlin/Lazy;", "handler", "Landroid/os/Handler;", "bindingInflater", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "", "getBindingInflater", "()Lkotlin/jvm/functions/Function3;", "initValue", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "setConfigApp", "config", "Lonline/cmn/sdk/data/model/ConfigModel;", "typeGetConfig", "", "init", "initEventClick", "initAPI", "onClick", "onSyncAccountSuccess", "userModel", "Lonline/cmn/sdk/data/model/UserModel;", "handleResultSyncAccount", "resource", "Lonline/cmn/sdk/data/network/utils_network/Resource;", "Lonline/cmn/sdk/data/network/utils_network/ServiceResponse;", "onSyncAccountNone", "callAPISyncAccount", "validate", "onDestroy", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SyncAccountSDKFragment extends BaseFragmentSDK<FragmentSyncAccountSdkBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Handler handler;

    /* JADX INFO: renamed from: postSyncAccountVM$delegate, reason: from kotlin metadata */
    private final Lazy postSyncAccountVM;

    public SyncAccountSDKFragment() {
        final SyncAccountSDKFragment syncAccountSDKFragment = this;
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.postSyncAccountVM = LazyKt.lazy(new Function0<PostSyncAccountVM>() { // from class: online.cmn.sdk.ui.main.fragment.main.SyncAccountSDKFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, online.cmn.sdk.ui.view_model.user.PostSyncAccountVM] */
            @Override // kotlin.jvm.functions.Function0
            public final PostSyncAccountVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(syncAccountSDKFragment, Reflection.getOrCreateKotlinClass(PostSyncAccountVM.class), qualifier, b);
            }
        });
        this.handler = new Handler(Looper.getMainLooper());
    }

    private final PostSyncAccountVM getPostSyncAccountVM() {
        return (PostSyncAccountVM) this.postSyncAccountVM.getValue();
    }

    /* JADX INFO: compiled from: SyncAccountSDKFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lonline/cmn/sdk/ui/main/fragment/main/SyncAccountSDKFragment$Companion;", "", "<init>", "()V", "newInstance", "Lonline/cmn/sdk/ui/main/fragment/main/SyncAccountSDKFragment;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SyncAccountSDKFragment newInstance() {
            SyncAccountSDKFragment syncAccountSDKFragment = new SyncAccountSDKFragment();
            syncAccountSDKFragment.setArguments(new Bundle());
            return syncAccountSDKFragment;
        }
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK
    public Function3<LayoutInflater, ViewGroup, Boolean, FragmentSyncAccountSdkBinding> getBindingInflater() {
        return SyncAccountSDKFragment$bindingInflater$1.INSTANCE;
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK
    public void initValue(View view, Bundle savedInstanceState) {
        init();
        initEventClick();
        initAPI();
        ConfigModel config = getMainSDKActivity().getConfig();
        if (config != null) {
            InputCustomView inputCustomView = getBinding().inputCustomView;
            List<InputRegisterModel> inputRegister = config.getInputRegister();
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            inputCustomView.setData(inputRegister, childFragmentManager);
        }
        getParentFragmentManager().setFragmentResultListener(ConstantSDK.KeyRequestKey.WEBVIEW_RESULT_TO_FRAGMENT, this, new FragmentResultListener() { // from class: online.cmn.sdk.ui.main.fragment.main.SyncAccountSDKFragment$$ExternalSyntheticLambda4
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                SyncAccountSDKFragment.initValue$lambda$1(this.f$0, str, bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initValue$lambda$1(SyncAccountSDKFragment syncAccountSDKFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (Intrinsics.areEqual(bundle.getString(ConstantSDK.KeyIntent.keyResultAction), ConstantSDK.ResultAction.SET_DATA_SYNC_ACCOUNT)) {
            syncAccountSDKFragment.onSyncAccountNone();
        }
    }

    public static /* synthetic */ void setConfigApp$default(SyncAccountSDKFragment syncAccountSDKFragment, ConfigModel configModel, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        syncAccountSDKFragment.setConfigApp(configModel, str);
    }

    public final void setConfigApp(ConfigModel config, String typeGetConfig) {
        Intrinsics.checkNotNullParameter(typeGetConfig, "typeGetConfig");
        if (config == null || !Intrinsics.areEqual(typeGetConfig, MainSDKActivity.TYPE_GET_CONFIG_SYNC_ACCOUNT)) {
            return;
        }
        callAPISyncAccount();
    }

    private final void init() {
        getMainSDKActivity().getAnalyticsAppManager().setEventShowSync();
        Context context = getContext();
        if (context != null) {
            TextInputLayout tlPasswordSyncAccount = getBinding().tlPasswordSyncAccount;
            Intrinsics.checkNotNullExpressionValue(tlPasswordSyncAccount, "tlPasswordSyncAccount");
            TextInputEditText edtPasswordSyncAccount = getBinding().edtPasswordSyncAccount;
            Intrinsics.checkNotNullExpressionValue(edtPasswordSyncAccount, "edtPasswordSyncAccount");
            AppFuncSDKKt.handleHideShowPassword(context, tlPasswordSyncAccount, edtPasswordSyncAccount);
        }
        Context context2 = getContext();
        if (context2 != null) {
            TextInputLayout tlConfirmPasswordSyncAccount = getBinding().tlConfirmPasswordSyncAccount;
            Intrinsics.checkNotNullExpressionValue(tlConfirmPasswordSyncAccount, "tlConfirmPasswordSyncAccount");
            TextInputEditText etConfirmPasswordSyncAccount = getBinding().etConfirmPasswordSyncAccount;
            Intrinsics.checkNotNullExpressionValue(etConfirmPasswordSyncAccount, "etConfirmPasswordSyncAccount");
            AppFuncSDKKt.handleHideShowPassword(context2, tlConfirmPasswordSyncAccount, etConfirmPasswordSyncAccount);
        }
    }

    private final void initEventClick() {
        SyncAccountSDKFragment syncAccountSDKFragment = this;
        getBinding().ivCloseSync.setOnClickListener(syncAccountSDKFragment);
        getBinding().btnSync.setOnClickListener(syncAccountSDKFragment);
        TextView textView = getBinding().btnCancel;
        textView.setOnClickListener(syncAccountSDKFragment);
        textView.setClickable(false);
        ImageView ivCloseSync = getBinding().ivCloseSync;
        Intrinsics.checkNotNullExpressionValue(ivCloseSync, "ivCloseSync");
        AppFuncSDKKt.countdownUnLockView$default(ivCloseSync, 3, null, 4, null);
        TextView btnCancel = getBinding().btnCancel;
        Intrinsics.checkNotNullExpressionValue(btnCancel, "btnCancel");
        String string = getString(R.string.ignore);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        AppFuncSDKKt.countdownUnLockView(btnCancel, 3, string);
    }

    private final void initAPI() {
        getPostSyncAccountVM().getResponse().observe(this, new Observer() { // from class: online.cmn.sdk.ui.main.fragment.main.SyncAccountSDKFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SyncAccountSDKFragment.initAPI$lambda$0(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAPI$lambda$0(SyncAccountSDKFragment syncAccountSDKFragment, Resource resource) {
        switch (resource.getStatus()) {
            case 90:
                AdjustUtilsSDK adjustUtilsSDK = AdjustUtilsSDK.INSTANCE;
                String string = syncAccountSDKFragment.getString(R.string.ADJUST_EVENT_TOKEN_SYNC_ACCOUNT_SUCCESS);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                adjustUtilsSDK.adjustTrackEvent(string);
                syncAccountSDKFragment.getMainSDKActivity().getAnalyticsAppManager().setEventSyncAccountSuccess();
                Intrinsics.checkNotNull(resource);
                syncAccountSDKFragment.handleResultSyncAccount(resource);
                syncAccountSDKFragment.hideLoading();
                break;
            case 91:
                syncAccountSDKFragment.showLoading();
                break;
            case 92:
                syncAccountSDKFragment.hideLoading();
                AdjustUtilsSDK adjustUtilsSDK2 = AdjustUtilsSDK.INSTANCE;
                String string2 = syncAccountSDKFragment.getString(R.string.ADJUST_EVENT_TOKEN_SYNC_ACCOUNT_FAILED);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                adjustUtilsSDK2.adjustTrackEvent(string2);
                syncAccountSDKFragment.getMainSDKActivity().getAnalyticsAppManager().setEventSyncAccountFailed(AppFuncSDKKt.checkNull(resource.getMessage()));
                AppFuncSDKKt.toast$default((Fragment) syncAccountSDKFragment, resource.getMessage(), false, 2, (Object) null);
                break;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R.id.ivCloseSync;
        if (numValueOf != null && numValueOf.intValue() == i) {
            onSyncAccountNone();
            return;
        }
        int i2 = R.id.btnCancel;
        if (numValueOf != null && numValueOf.intValue() == i2) {
            onSyncAccountNone();
            return;
        }
        int i3 = R.id.btnSync;
        if (numValueOf != null && numValueOf.intValue() == i3 && validate()) {
            hideKeyboard();
            getMainSDKActivity().getAnalyticsAppManager().setEventClickSyncAccount();
            callAPISyncAccount();
        }
    }

    private final void onSyncAccountSuccess(final UserModel userModel) {
        if (SDKManager.INSTANCE.isShowPopupSyncAccountSuccess()) {
            MainSDKActivity mainSDKActivity = getMainSDKActivity();
            Handler handler = this.handler;
            String string = getString(R.string.notification);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(R.string.sync_account_success);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            AppFuncSDKKt.showPopupMessage$default(mainSDKActivity, handler, string, string2, null, true, new Function0() { // from class: online.cmn.sdk.ui.main.fragment.main.SyncAccountSDKFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SyncAccountSDKFragment.onSyncAccountSuccess$lambda$0(userModel);
                }
            }, 8, null);
            return;
        }
        SDKManager.AuthCallback authCallback$sdk_release = SDKManager.INSTANCE.getAuthCallback$sdk_release();
        if (authCallback$sdk_release != null) {
            authCallback$sdk_release.onLoginSuccess(userModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onSyncAccountSuccess$lambda$0(UserModel userModel) {
        SDKManager.AuthCallback authCallback$sdk_release = SDKManager.INSTANCE.getAuthCallback$sdk_release();
        if (authCallback$sdk_release != null) {
            authCallback$sdk_release.onLoginSuccess(userModel);
        }
        return Unit.INSTANCE;
    }

    private final void handleResultSyncAccount(Resource<ServiceResponse<UserModel>> resource) {
        ResourceKt.getResponse(resource, new Function1() { // from class: online.cmn.sdk.ui.main.fragment.main.SyncAccountSDKFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncAccountSDKFragment.handleResultSyncAccount$lambda$0(this.f$0, (ServiceResponse) obj);
            }
        }, new Function0() { // from class: online.cmn.sdk.ui.main.fragment.main.SyncAccountSDKFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SyncAccountSDKFragment.handleResultSyncAccount$lambda$1(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleResultSyncAccount$lambda$0(SyncAccountSDKFragment syncAccountSDKFragment, ServiceResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        String userName = ((UserModel) response.getData()).getUserName();
        syncAccountSDKFragment.getMainSDKActivity().getUserManager().storeUser((UserModel) response.getData());
        syncAccountSDKFragment.getMainSDKActivity().getUserManager().storeUserNameLoginLast(userName);
        if (WebViewManager.INSTANCE.needShowBanner((UserModel) response.getData())) {
            MainSDKActivity.navigateToWebView$default(syncAccountSDKFragment.getMainSDKActivity(), ConstantSDK.RequestSource.SYNC_ACCOUNT, null, 2, null);
        } else {
            syncAccountSDKFragment.onSyncAccountSuccess((UserModel) response.getData());
            AppFuncSDKKt.wellComeUser(syncAccountSDKFragment, userName);
            syncAccountSDKFragment.getMainSDKActivity().checkVerifyPhone((UserModel) response.getData());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleResultSyncAccount$lambda$1(SyncAccountSDKFragment syncAccountSDKFragment) {
        String string = syncAccountSDKFragment.getString(R.string.there_was_an_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        AppFuncSDKKt.toast$default((Fragment) syncAccountSDKFragment, string, false, 2, (Object) null);
        AdjustUtilsSDK adjustUtilsSDK = AdjustUtilsSDK.INSTANCE;
        String string2 = syncAccountSDKFragment.getString(R.string.ADJUST_EVENT_TOKEN_SYNC_ACCOUNT_FAILED);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        adjustUtilsSDK.adjustTrackEvent(string2);
        AnalyticsAppManagerSDK analyticsAppManager = syncAccountSDKFragment.getMainSDKActivity().getAnalyticsAppManager();
        String string3 = syncAccountSDKFragment.getString(R.string.there_was_an_error);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        analyticsAppManager.setEventSyncAccountFailed(string3);
        return Unit.INSTANCE;
    }

    public final void onSyncAccountNone() {
        AdjustUtilsSDK adjustUtilsSDK = AdjustUtilsSDK.INSTANCE;
        String string = getString(R.string.ADJUST_EVENT_TOKEN_LOGIN_SUCCESS);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        adjustUtilsSDK.adjustTrackEvent(string);
        AnalyticsAppManagerSDK analyticsAppManager = getMainSDKActivity().getAnalyticsAppManager();
        String string2 = getString(R.string.quick_device);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        analyticsAppManager.setEventLoginSuccess(string2);
        SDKManager.AuthCallback authCallback$sdk_release = SDKManager.INSTANCE.getAuthCallback$sdk_release();
        if (authCallback$sdk_release != null) {
            UserModel user = getMainSDKActivity().getUserManager().getUser();
            if (user == null) {
                user = new UserModel((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DataVerifyModel) null, (String) null, (String) null, 0, (String) null, (String) null, 8191, (DefaultConstructorMarker) null);
            }
            authCallback$sdk_release.onLoginSuccess(user);
        }
        UserModel user2 = getMainSDKActivity().getUserManager().getUser();
        if (user2 != null) {
            AppFuncSDKKt.wellComeUser(this, user2.getUserName());
            getMainSDKActivity().checkVerifyPhone(user2);
        }
    }

    private final void callAPISyncAccount() {
        Object objCallAPI;
        Context context = getContext();
        if (context != null) {
            ConfigModel config = getMainSDKActivity().getConfig();
            if (config != null) {
                if (NetworkUtils.INSTANCE.isNetworkConnected(context)) {
                    String timeToNumber = DateTimeUtilsSDK.INSTANCE.formatTimeToNumber(new Date());
                    String string = StringsKt.trim((CharSequence) String.valueOf(getBinding().etUserNameSyncAccount.getText())).toString();
                    String strCheckNull = AppFuncSDKKt.checkNull(HashUtilsSDK.INSTANCE.hashCodeMD5(StringsKt.trim((CharSequence) String.valueOf(getBinding().edtPasswordSyncAccount.getText())).toString()));
                    String myDeviceId = AppFuncSDKKt.getMyDeviceId(context);
                    Map<String, String> inputData = getBinding().inputCustomView.getInputData();
                    HashMap map = new HashMap();
                    for (Map.Entry<String, String> entry : inputData.entrySet()) {
                        map.put(entry.getKey(), AppFuncSDKKt.convertToRequestBody(entry.getValue()));
                    }
                    String versionCodeGame = SDKManager.INSTANCE.getVersionCodeGame();
                    String versionCodeGame2 = SDKManager.INSTANCE.getVersionCodeGame();
                    String versionNameGame = SDKManager.INSTANCE.getVersionNameGame();
                    String packageNameGame = SDKManager.INSTANCE.getPackageNameGame();
                    String str = config.getDomainApi() + "/" + config.getUrlSynQuickDevice();
                    String string2 = getString(R.string.APP_KEY);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    objCallAPI = getPostSyncAccountVM().callAPI(new DataSyncAccountPostAPI(versionCodeGame, versionCodeGame2, versionNameGame, packageNameGame, str, string2, myDeviceId, string, strCheckNull, map, AppFuncSDKKt.getLocalIpAddress(), "android", timeToNumber, HashUtilsSDK.INSTANCE.getHashCodeSyncAccount(context, myDeviceId, String.valueOf(getBinding().etUserNameSyncAccount.getText()), strCheckNull, timeToNumber), SessionManagerSDK.INSTANCE.getInstance().getSessionDataCPCode()));
                } else {
                    String string3 = getString(R.string.not_connect_internet);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    AppFuncSDKKt.toast$default((Fragment) this, string3, false, 2, (Object) null);
                    objCallAPI = Unit.INSTANCE;
                }
                if (objCallAPI != null) {
                    return;
                }
            }
            getMainSDKActivity().getConfigApp(MainSDKActivity.TYPE_GET_CONFIG_SYNC_ACCOUNT);
            Unit unit = Unit.INSTANCE;
        }
    }

    private final boolean validate() {
        if (TextUtils.isEmpty(getBinding().etUserNameSyncAccount.getText())) {
            getBinding().tvUserNameSyncAccountFail.setVisibility(0);
            getBinding().tvUserNameSyncAccountFail.setText(getString(R.string.please_enter_your_account_name));
            String string = getString(R.string.please_enter_your_account_name);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            AppFuncSDKKt.toast$default((Fragment) this, string, false, 2, (Object) null);
            return false;
        }
        getBinding().tvUserNameSyncAccountFail.setVisibility(4);
        if (TextUtils.isEmpty(getBinding().edtPasswordSyncAccount.getText())) {
            getBinding().tvPasswordSyncAccountFail.setVisibility(0);
            getBinding().tvPasswordSyncAccountFail.setText(getString(R.string.please_enter_password));
            String string2 = getString(R.string.please_enter_password);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            AppFuncSDKKt.toast$default((Fragment) this, string2, false, 2, (Object) null);
            return false;
        }
        getBinding().tvPasswordSyncAccountFail.setVisibility(4);
        if (TextUtils.isEmpty(getBinding().etConfirmPasswordSyncAccount.getText())) {
            getBinding().tvConfirmPasswordSyncAccountFail.setVisibility(0);
            getBinding().tvConfirmPasswordSyncAccountFail.setText(getString(R.string.please_enter_confirm_password));
            String string3 = getString(R.string.please_enter_confirm_password);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            AppFuncSDKKt.toast$default((Fragment) this, string3, false, 2, (Object) null);
            return false;
        }
        getBinding().tvConfirmPasswordSyncAccountFail.setVisibility(4);
        if (getBinding().etUserNameSyncAccount.length() < 6) {
            getBinding().tvUserNameSyncAccountFail.setVisibility(0);
            getBinding().tvUserNameSyncAccountFail.setText(getString(R.string.account_name_must_be_more_than_6_characters));
            String string4 = getString(R.string.account_name_must_be_more_than_6_characters);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            AppFuncSDKKt.toast$default((Fragment) this, string4, false, 2, (Object) null);
            return false;
        }
        getBinding().tvUserNameSyncAccountFail.setVisibility(4);
        if (getBinding().edtPasswordSyncAccount.length() < 6) {
            getBinding().tvPasswordSyncAccountFail.setVisibility(0);
            getBinding().tvPasswordSyncAccountFail.setText(getString(R.string.password_must_be_more_than_6_characters));
            String string5 = getString(R.string.password_must_be_more_than_6_characters);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            AppFuncSDKKt.toast$default((Fragment) this, string5, false, 2, (Object) null);
            return false;
        }
        getBinding().tvPasswordSyncAccountFail.setVisibility(4);
        if (!Intrinsics.areEqual(String.valueOf(getBinding().edtPasswordSyncAccount.getText()), String.valueOf(getBinding().etConfirmPasswordSyncAccount.getText()))) {
            getBinding().tvConfirmPasswordSyncAccountFail.setVisibility(0);
            getBinding().tvConfirmPasswordSyncAccountFail.setText(getString(R.string.the_confirmation_password_is_incorrect));
            String string6 = getString(R.string.the_confirmation_password_is_incorrect);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            AppFuncSDKKt.toast$default((Fragment) this, string6, false, 2, (Object) null);
            return false;
        }
        getBinding().tvConfirmPasswordSyncAccountFail.setVisibility(4);
        return getBinding().inputCustomView.validateInput();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        hideKeyboard();
        this.handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
