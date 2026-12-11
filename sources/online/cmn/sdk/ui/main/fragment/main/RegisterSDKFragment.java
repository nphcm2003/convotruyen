package online.cmn.sdk.ui.main.fragment.main;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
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
import online.cmn.sdk.data.manager.SessionManagerSDK;
import online.cmn.sdk.data.manager.WebViewManager;
import online.cmn.sdk.data.model.ConfigModel;
import online.cmn.sdk.data.model.InputRegisterModel;
import online.cmn.sdk.data.model.UserModel;
import online.cmn.sdk.data.model.data_api.DataRegisterPostAPI;
import online.cmn.sdk.data.network.utils_network.Resource;
import online.cmn.sdk.data.network.utils_network.ResourceKt;
import online.cmn.sdk.data.network.utils_network.ServiceResponse;
import online.cmn.sdk.databinding.FragmentRegisterSdkBinding;
import online.cmn.sdk.ui.SDKManager;
import online.cmn.sdk.ui.base.BaseFragmentSDK;
import online.cmn.sdk.ui.main.activity.MainSDKActivity;
import online.cmn.sdk.ui.view_model.user.PostRegisterVM;
import online.cmn.sdk.ui.views.InputCustomView;
import online.cmn.sdk.utils.AdjustUtilsSDK;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.ConstantSDK;
import online.cmn.sdk.utils.DateTimeUtilsSDK;
import online.cmn.sdk.utils.HashUtilsSDK;
import online.cmn.sdk.utils.internet.NetworkUtils;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: compiled from: RegisterSDKFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00013B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\u001c\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u000fH\u0002J\u001a\u0010\u001d\u001a\u00020\u000f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!J\b\u0010\"\u001a\u00020\u000fH\u0002J\b\u0010#\u001a\u00020\u000fH\u0002J$\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u00142\u0012\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0'H\u0002J\u0010\u0010*\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020)H\u0002J\u0012\u0010,\u001a\u00020\u000f2\b\b\u0002\u0010-\u001a\u00020\u0014H\u0002J\u0010\u0010.\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u0014H\u0002J\b\u00100\u001a\u00020\u0014H\u0002J\u0012\u00101\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u00102\u001a\u00020\u000fH\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010\u0010\u001a\u001c\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u00064"}, d2 = {"Lonline/cmn/sdk/ui/main/fragment/main/RegisterSDKFragment;", "Lonline/cmn/sdk/ui/base/BaseFragmentSDK;", "Lonline/cmn/sdk/databinding/FragmentRegisterSdkBinding;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "postRegisterVM", "Lonline/cmn/sdk/ui/view_model/user/PostRegisterVM;", "getPostRegisterVM", "()Lonline/cmn/sdk/ui/view_model/user/PostRegisterVM;", "postRegisterVM$delegate", "Lkotlin/Lazy;", "handler", "Landroid/os/Handler;", "setDataRegister", "", "bindingInflater", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "", "getBindingInflater", "()Lkotlin/jvm/functions/Function3;", "initValue", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "init", "setConfigApp", "config", "Lonline/cmn/sdk/data/model/ConfigModel;", "typeGetConfig", "", "initEventClick", "initAPI", "handleResultRegister", "isSuccess", "resource", "Lonline/cmn/sdk/data/network/utils_network/Resource;", "Lonline/cmn/sdk/data/network/utils_network/ServiceResponse;", "Lonline/cmn/sdk/data/model/UserModel;", "onRegisterSuccess", "user", "callAPIRegister", "isLoadConfig", "setEnableButtonAction", "isEnable", "validate", "onClick", "onDestroy", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RegisterSDKFragment extends BaseFragmentSDK<FragmentRegisterSdkBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Handler handler;

    /* JADX INFO: renamed from: postRegisterVM$delegate, reason: from kotlin metadata */
    private final Lazy postRegisterVM;

    public RegisterSDKFragment() {
        final RegisterSDKFragment registerSDKFragment = this;
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.postRegisterVM = LazyKt.lazy(new Function0<PostRegisterVM>() { // from class: online.cmn.sdk.ui.main.fragment.main.RegisterSDKFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, online.cmn.sdk.ui.view_model.user.PostRegisterVM] */
            @Override // kotlin.jvm.functions.Function0
            public final PostRegisterVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(registerSDKFragment, Reflection.getOrCreateKotlinClass(PostRegisterVM.class), qualifier, b);
            }
        });
        this.handler = new Handler(Looper.getMainLooper());
    }

    private final PostRegisterVM getPostRegisterVM() {
        return (PostRegisterVM) this.postRegisterVM.getValue();
    }

    /* JADX INFO: compiled from: RegisterSDKFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lonline/cmn/sdk/ui/main/fragment/main/RegisterSDKFragment$Companion;", "", "<init>", "()V", "newInstance", "Lonline/cmn/sdk/ui/main/fragment/main/RegisterSDKFragment;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RegisterSDKFragment newInstance() {
            RegisterSDKFragment registerSDKFragment = new RegisterSDKFragment();
            registerSDKFragment.setArguments(new Bundle());
            return registerSDKFragment;
        }
    }

    private final void setDataRegister() {
        Unit unit;
        final UserModel user = getMainSDKActivity().getUserManager().getUser();
        if (user != null) {
            if (SDKManager.INSTANCE.isShowPopupRegisterSuccess()) {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    Handler handler = this.handler;
                    String string = getString(R.string.notification);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = getString(R.string.register_success2);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    AppFuncSDKKt.showPopupMessage$default(activity, handler, string, string2, null, true, new Function0() { // from class: online.cmn.sdk.ui.main.fragment.main.RegisterSDKFragment$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RegisterSDKFragment.setDataRegister$lambda$0$0(this.f$0, user);
                        }
                    }, 8, null);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
            } else {
                onRegisterSuccess(user);
                unit = Unit.INSTANCE;
            }
            if (unit != null) {
                return;
            }
        }
        String string3 = getString(R.string.there_was_an_error);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        AppFuncSDKKt.toast$default((Fragment) this, string3, false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setDataRegister$lambda$0$0(RegisterSDKFragment registerSDKFragment, UserModel userModel) {
        registerSDKFragment.onRegisterSuccess(userModel);
        return Unit.INSTANCE;
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK
    public Function3<LayoutInflater, ViewGroup, Boolean, FragmentRegisterSdkBinding> getBindingInflater() {
        return RegisterSDKFragment$bindingInflater$1.INSTANCE;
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
            setConfigApp(config, MainSDKActivity.TYPE_GET_CONFIG_INIT);
        }
    }

    private final void init() {
        getMainSDKActivity().getAnalyticsAppManager().setEventShowRegister();
        Context context = getContext();
        if (context != null) {
            TextInputLayout tlPasswordRegister = getBinding().tlPasswordRegister;
            Intrinsics.checkNotNullExpressionValue(tlPasswordRegister, "tlPasswordRegister");
            TextInputEditText edtPasswordRegister = getBinding().edtPasswordRegister;
            Intrinsics.checkNotNullExpressionValue(edtPasswordRegister, "edtPasswordRegister");
            AppFuncSDKKt.handleHideShowPassword(context, tlPasswordRegister, edtPasswordRegister);
        }
        Context context2 = getContext();
        if (context2 != null) {
            TextInputLayout tlConfirmPasswordRegister = getBinding().tlConfirmPasswordRegister;
            Intrinsics.checkNotNullExpressionValue(tlConfirmPasswordRegister, "tlConfirmPasswordRegister");
            TextInputEditText edtConfirmPasswordRegister = getBinding().edtConfirmPasswordRegister;
            Intrinsics.checkNotNullExpressionValue(edtConfirmPasswordRegister, "edtConfirmPasswordRegister");
            AppFuncSDKKt.handleHideShowPassword(context2, tlConfirmPasswordRegister, edtConfirmPasswordRegister);
        }
        getParentFragmentManager().setFragmentResultListener(ConstantSDK.KeyRequestKey.WEBVIEW_RESULT_TO_FRAGMENT, this, new FragmentResultListener() { // from class: online.cmn.sdk.ui.main.fragment.main.RegisterSDKFragment$$ExternalSyntheticLambda1
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                RegisterSDKFragment.init$lambda$0(this.f$0, str, bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0(RegisterSDKFragment registerSDKFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (Intrinsics.areEqual(bundle.getString(ConstantSDK.KeyIntent.keyResultAction), ConstantSDK.ResultAction.SET_DATA_REGISTER)) {
            registerSDKFragment.setDataRegister();
        }
    }

    public static /* synthetic */ void setConfigApp$default(RegisterSDKFragment registerSDKFragment, ConfigModel configModel, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        registerSDKFragment.setConfigApp(configModel, str);
    }

    public final void setConfigApp(ConfigModel config, String typeGetConfig) {
        Intrinsics.checkNotNullParameter(typeGetConfig, "typeGetConfig");
        setEnableButtonAction(true);
        if (config == null || !Intrinsics.areEqual(typeGetConfig, MainSDKActivity.TYPE_GET_CONFIG_REGISTER)) {
            return;
        }
        callAPIRegister(true);
    }

    private final void initEventClick() {
        RegisterSDKFragment registerSDKFragment = this;
        getBinding().btnBackRegister.setOnClickListener(registerSDKFragment);
        getBinding().btnRegister.setOnClickListener(registerSDKFragment);
    }

    private final void initAPI() {
        getPostRegisterVM().getResponse().observe(this, new Observer() { // from class: online.cmn.sdk.ui.main.fragment.main.RegisterSDKFragment$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RegisterSDKFragment.initAPI$lambda$0(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAPI$lambda$0(final RegisterSDKFragment registerSDKFragment, Resource resource) {
        switch (resource.getStatus()) {
            case 90:
                Intrinsics.checkNotNull(resource);
                ResourceKt.getResponse(resource, new Function1() { // from class: online.cmn.sdk.ui.main.fragment.main.RegisterSDKFragment$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RegisterSDKFragment.initAPI$lambda$0$0(this.f$0, (ServiceResponse) obj);
                    }
                }, new Function0() { // from class: online.cmn.sdk.ui.main.fragment.main.RegisterSDKFragment$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                });
                AdjustUtilsSDK adjustUtilsSDK = AdjustUtilsSDK.INSTANCE;
                String string = registerSDKFragment.getString(R.string.ADJUST_EVENT_TOKEN_REGISTER_SUCCESS);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                adjustUtilsSDK.adjustTrackEvent(string);
                registerSDKFragment.getMainSDKActivity().getAnalyticsAppManager().setEventRegisterSuccess();
                registerSDKFragment.handleResultRegister(true, resource);
                break;
            case 91:
                registerSDKFragment.setEnableButtonAction(false);
                registerSDKFragment.showLoading();
                break;
            case 92:
                AdjustUtilsSDK adjustUtilsSDK2 = AdjustUtilsSDK.INSTANCE;
                String string2 = registerSDKFragment.getString(R.string.ADJUST_EVENT_TOKEN_REGISTER_FAILED);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                adjustUtilsSDK2.adjustTrackEvent(string2);
                registerSDKFragment.getMainSDKActivity().getAnalyticsAppManager().setEventRegisterFailed(AppFuncSDKKt.checkNull(resource.getMessage()));
                Intrinsics.checkNotNull(resource);
                registerSDKFragment.handleResultRegister(false, resource);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initAPI$lambda$0$0(RegisterSDKFragment registerSDKFragment, ServiceResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        registerSDKFragment.getMainSDKActivity().getUserManager().storeLoginPlayNowStatus(false);
        registerSDKFragment.getMainSDKActivity().getUserManager().storeUser((UserModel) response.getData());
        registerSDKFragment.getMainSDKActivity().getUserManager().storeUserNameLoginLast(((UserModel) response.getData()).getUserName());
        return Unit.INSTANCE;
    }

    private final void handleResultRegister(boolean isSuccess, Resource<ServiceResponse<UserModel>> resource) {
        hideLoading();
        setEnableButtonAction(true);
        if (isSuccess) {
            ResourceKt.getResponse(resource, new Function1() { // from class: online.cmn.sdk.ui.main.fragment.main.RegisterSDKFragment$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RegisterSDKFragment.handleResultRegister$lambda$0(this.f$0, (ServiceResponse) obj);
                }
            }, new Function0() { // from class: online.cmn.sdk.ui.main.fragment.main.RegisterSDKFragment$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RegisterSDKFragment.handleResultRegister$lambda$1(this.f$0);
                }
            });
        } else {
            AppFuncSDKKt.toast$default((Fragment) this, AppFuncSDKKt.checkNull(resource.getMessage()), false, 2, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleResultRegister$lambda$0(final RegisterSDKFragment registerSDKFragment, final ServiceResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        registerSDKFragment.getMainSDKActivity().getUserManager().storeUser((UserModel) response.getData());
        if (WebViewManager.INSTANCE.needShowBanner((UserModel) response.getData())) {
            MainSDKActivity.navigateToWebView$default(registerSDKFragment.getMainSDKActivity(), "REGISTER", null, 2, null);
            RegisterSDKFragment registerSDKFragment2 = registerSDKFragment;
            String string = registerSDKFragment.getString(R.string.register_success);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            AppFuncSDKKt.toast$default((Fragment) registerSDKFragment2, string, false, 2, (Object) null);
            return Unit.INSTANCE;
        }
        if (SDKManager.INSTANCE.isShowPopupRegisterSuccess()) {
            FragmentActivity activity = registerSDKFragment.getActivity();
            if (activity == null) {
                return null;
            }
            Handler handler = registerSDKFragment.handler;
            String string2 = registerSDKFragment.getString(R.string.notification);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = registerSDKFragment.getString(R.string.register_success2);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            AppFuncSDKKt.showPopupMessage$default(activity, handler, string2, string3, null, true, new Function0() { // from class: online.cmn.sdk.ui.main.fragment.main.RegisterSDKFragment$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RegisterSDKFragment.handleResultRegister$lambda$0$0(this.f$0, response);
                }
            }, 8, null);
            return Unit.INSTANCE;
        }
        registerSDKFragment.onRegisterSuccess((UserModel) response.getData());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleResultRegister$lambda$0$0(RegisterSDKFragment registerSDKFragment, ServiceResponse serviceResponse) {
        registerSDKFragment.onRegisterSuccess((UserModel) serviceResponse.getData());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleResultRegister$lambda$1(RegisterSDKFragment registerSDKFragment) {
        RegisterSDKFragment registerSDKFragment2 = registerSDKFragment;
        String string = registerSDKFragment.getString(R.string.there_was_an_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        AppFuncSDKKt.toast$default((Fragment) registerSDKFragment2, string, false, 2, (Object) null);
        return Unit.INSTANCE;
    }

    private final void onRegisterSuccess(UserModel user) {
        if (getMainSDKActivity().getIsRefreshUserPayment()) {
            getMainSDKActivity().setResultRefreshAccessTokenPayment();
            return;
        }
        if (getMainSDKActivity().getIsRefreshUserEvent()) {
            getMainSDKActivity().setResultRefreshAccessTokenEvent();
            return;
        }
        SDKManager.AuthCallback authCallback$sdk_release = SDKManager.INSTANCE.getAuthCallback$sdk_release();
        if (authCallback$sdk_release != null) {
            authCallback$sdk_release.onLoginSuccess(user);
        }
        AppFuncSDKKt.wellComeUser(this, user.getUserName());
        getMainSDKActivity().checkVerifyPhone(user);
    }

    static /* synthetic */ void callAPIRegister$default(RegisterSDKFragment registerSDKFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        registerSDKFragment.callAPIRegister(z);
    }

    private final void callAPIRegister(boolean isLoadConfig) {
        Object objCallAPI;
        Context context = getContext();
        if (context != null) {
            ConfigModel config = getMainSDKActivity().getConfig();
            if (config != null) {
                if (NetworkUtils.INSTANCE.isNetworkConnected(context)) {
                    String timeToNumber = DateTimeUtilsSDK.INSTANCE.formatTimeToNumber(new Date());
                    String string = StringsKt.trim((CharSequence) String.valueOf(getBinding().etUserNameRegister.getText())).toString();
                    String strCheckNull = AppFuncSDKKt.checkNull(HashUtilsSDK.INSTANCE.hashCodeMD5(StringsKt.trim((CharSequence) String.valueOf(getBinding().edtPasswordRegister.getText())).toString()));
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
                    String str = config.getDomainApi() + "/" + config.getUrlRegister();
                    String string2 = getString(R.string.APP_KEY);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    objCallAPI = getPostRegisterVM().callAPI(new DataRegisterPostAPI(versionCodeGame, versionCodeGame2, versionNameGame, packageNameGame, str, string2, myDeviceId, string, strCheckNull, map, AppFuncSDKKt.getLocalIpAddress(), "android", timeToNumber, HashUtilsSDK.INSTANCE.getHashCodeRegister(context, string, strCheckNull, timeToNumber), SessionManagerSDK.INSTANCE.getInstance().getSessionDataCPCode()));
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
            if (!isLoadConfig) {
                getMainSDKActivity().getConfigApp(MainSDKActivity.TYPE_GET_CONFIG_REGISTER);
            } else {
                String string4 = getString(R.string.there_was_an_error);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                AppFuncSDKKt.toast$default((Fragment) this, string4, false, 2, (Object) null);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void setEnableButtonAction(boolean isEnable) {
        try {
            getBinding().btnRegister.setEnabled(isEnable);
        } catch (Exception unused) {
        }
    }

    private final boolean validate() {
        if (TextUtils.isEmpty(getBinding().etUserNameRegister.getText())) {
            getBinding().tvUserNameRegisterHint.setVisibility(0);
            getBinding().tvUserNameRegisterHint.setText(getString(R.string.please_enter_your_account_name));
            String string = getString(R.string.please_enter_your_account_name);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            AppFuncSDKKt.toast$default((Fragment) this, string, false, 2, (Object) null);
            return false;
        }
        getBinding().tvUserNameRegisterHint.setVisibility(4);
        if (TextUtils.isEmpty(getBinding().edtPasswordRegister.getText())) {
            getBinding().tvPasswordRegisterHint.setVisibility(0);
            getBinding().tvPasswordRegisterHint.setText(getString(R.string.please_enter_password));
            String string2 = getString(R.string.please_enter_password);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            AppFuncSDKKt.toast$default((Fragment) this, string2, false, 2, (Object) null);
            return false;
        }
        getBinding().tvPasswordRegisterHint.setVisibility(4);
        if (TextUtils.isEmpty(getBinding().edtConfirmPasswordRegister.getText())) {
            getBinding().tvConfirmPasswordRegisterHint.setVisibility(0);
            getBinding().tvConfirmPasswordRegisterHint.setText(getString(R.string.please_enter_confirm_password));
            String string3 = getString(R.string.please_enter_confirm_password);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            AppFuncSDKKt.toast$default((Fragment) this, string3, false, 2, (Object) null);
            return false;
        }
        getBinding().tvConfirmPasswordRegisterHint.setVisibility(4);
        if (getBinding().etUserNameRegister.length() < 6) {
            getBinding().tvUserNameRegisterHint.setVisibility(0);
            getBinding().tvUserNameRegisterHint.setText(getString(R.string.account_name_must_be_more_than_6_characters));
            String string4 = getString(R.string.account_name_must_be_more_than_6_characters);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            AppFuncSDKKt.toast$default((Fragment) this, string4, false, 2, (Object) null);
            return false;
        }
        getBinding().tvUserNameRegisterHint.setVisibility(4);
        if (getBinding().edtPasswordRegister.length() < 6) {
            getBinding().tvPasswordRegisterHint.setVisibility(0);
            getBinding().tvPasswordRegisterHint.setText(getString(R.string.password_must_be_more_than_6_characters));
            String string5 = getString(R.string.password_must_be_more_than_6_characters);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            AppFuncSDKKt.toast$default((Fragment) this, string5, false, 2, (Object) null);
            return false;
        }
        getBinding().tvPasswordRegisterHint.setVisibility(4);
        if (!Intrinsics.areEqual(String.valueOf(getBinding().edtPasswordRegister.getText()), String.valueOf(getBinding().edtConfirmPasswordRegister.getText()))) {
            getBinding().tvConfirmPasswordRegisterHint.setVisibility(0);
            getBinding().tvConfirmPasswordRegisterHint.setText(getString(R.string.the_confirmation_password_is_incorrect));
            String string6 = getString(R.string.the_confirmation_password_is_incorrect);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            AppFuncSDKKt.toast$default((Fragment) this, string6, false, 2, (Object) null);
            return false;
        }
        getBinding().tvConfirmPasswordRegisterHint.setVisibility(4);
        return getBinding().inputCustomView.validateInput();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R.id.btnBackRegister;
        if (numValueOf != null && numValueOf.intValue() == i) {
            getMainSDKActivity().closeScreen();
            return;
        }
        int i2 = R.id.btnRegister;
        if (numValueOf != null && numValueOf.intValue() == i2 && validate()) {
            setEnableButtonAction(false);
            hideKeyboard();
            getMainSDKActivity().getAnalyticsAppManager().setEventClickRegister();
            callAPIRegister$default(this, false, 1, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        hideKeyboard();
        this.handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
