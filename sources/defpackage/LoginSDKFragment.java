package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.Observer;
import com.facebook.FacebookException;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.login.LoginResult;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.hz.ui.UIDefine;
import java.util.Date;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import online.cmn.sdk.R;
import online.cmn.sdk.data.manager.AnalyticsAppManagerSDK;
import online.cmn.sdk.data.manager.LoginFbGoogleManagerSDK;
import online.cmn.sdk.data.manager.SessionManagerSDK;
import online.cmn.sdk.data.manager.WebViewManager;
import online.cmn.sdk.data.model.ConfigModel;
import online.cmn.sdk.data.model.UserModel;
import online.cmn.sdk.data.model.data_api.DataGetUserByAccessTokenPostAPI;
import online.cmn.sdk.data.model.data_api.DataLoginFacebookPostAPI;
import online.cmn.sdk.data.model.data_api.DataLoginGooglePostAPI;
import online.cmn.sdk.data.model.data_api.DataLoginQuickDevicePostAPI;
import online.cmn.sdk.data.network.utils_network.Resource;
import online.cmn.sdk.data.network.utils_network.ResourceKt;
import online.cmn.sdk.data.network.utils_network.ServiceResponse;
import online.cmn.sdk.databinding.FragmentLoginSdkBinding;
import online.cmn.sdk.ui.SDKManager;
import online.cmn.sdk.ui.base.BaseFragmentSDK;
import online.cmn.sdk.ui.main.activity.MainSDKActivity;
import online.cmn.sdk.ui.view_model.user.PostGetUserByAccessTokenVM;
import online.cmn.sdk.ui.view_model.user.PostLoginFacebookVM;
import online.cmn.sdk.ui.view_model.user.PostLoginGoogleVM;
import online.cmn.sdk.ui.view_model.user.PostLoginQuickDeviceVM;
import online.cmn.sdk.utils.AdjustUtilsSDK;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.ConstantSDK;
import online.cmn.sdk.utils.DateTimeUtilsSDK;
import online.cmn.sdk.utils.HashUtilsSDK;
import online.cmn.sdk.utils.internet.NetworkUtils;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: compiled from: LoginSDKFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 [2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001[B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u000101H\u0016J\b\u00102\u001a\u00020-H\u0002J\b\u00103\u001a\u00020-H\u0002J\b\u0010:\u001a\u00020-H\u0002J\b\u0010;\u001a\u00020-H\u0002J\b\u0010<\u001a\u00020-H\u0002J\u001c\u0010=\u001a\u00020-2\u0012\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0@0?H\u0002J$\u0010B\u001a\u00020-2\u0006\u0010C\u001a\u00020)2\u0012\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0@0?H\u0002J\u0010\u0010D\u001a\u00020-2\u0006\u0010E\u001a\u00020AH\u0002J\u0012\u0010F\u001a\u00020-2\b\b\u0002\u0010G\u001a\u00020)H\u0002J\u0012\u0010H\u001a\u00020-2\b\b\u0002\u0010G\u001a\u00020)H\u0002J\u0012\u0010I\u001a\u00020-2\b\b\u0002\u0010G\u001a\u00020)H\u0002J\b\u0010J\u001a\u00020-H\u0002J\b\u0010K\u001a\u00020-H\u0002J\b\u0010L\u001a\u00020-H\u0002J \u0010M\u001a\u00020-2\u0006\u0010N\u001a\u0002052\u0006\u0010O\u001a\u0002052\b\u0010P\u001a\u0004\u0018\u00010QJ\u0010\u0010R\u001a\u00020-2\u0006\u0010S\u001a\u00020)H\u0002J\u001a\u0010T\u001a\u00020-2\b\u0010U\u001a\u0004\u0018\u00010V2\b\b\u0002\u0010W\u001a\u00020XJ\u0012\u0010Y\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\b\u0010Z\u001a\u00020-H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010%\u001a\u001c\u0012\u0004\u0012\u00020'\u0012\u0006\u0012\u0004\u0018\u00010(\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u001a\u00104\u001a\u000205X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006\\"}, d2 = {"LLoginSDKFragment;", "Lonline/cmn/sdk/ui/base/BaseFragmentSDK;", "Lonline/cmn/sdk/databinding/FragmentLoginSdkBinding;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "postLoginQuickDeviceVM", "Lonline/cmn/sdk/ui/view_model/user/PostLoginQuickDeviceVM;", "getPostLoginQuickDeviceVM", "()Lonline/cmn/sdk/ui/view_model/user/PostLoginQuickDeviceVM;", "postLoginQuickDeviceVM$delegate", "Lkotlin/Lazy;", "postLoginFacebookVM", "Lonline/cmn/sdk/ui/view_model/user/PostLoginFacebookVM;", "getPostLoginFacebookVM", "()Lonline/cmn/sdk/ui/view_model/user/PostLoginFacebookVM;", "postLoginFacebookVM$delegate", "postLoginGoogleVM", "Lonline/cmn/sdk/ui/view_model/user/PostLoginGoogleVM;", "getPostLoginGoogleVM", "()Lonline/cmn/sdk/ui/view_model/user/PostLoginGoogleVM;", "postLoginGoogleVM$delegate", "postGetUserByAccessTokenVM", "Lonline/cmn/sdk/ui/view_model/user/PostGetUserByAccessTokenVM;", "getPostGetUserByAccessTokenVM", "()Lonline/cmn/sdk/ui/view_model/user/PostGetUserByAccessTokenVM;", "postGetUserByAccessTokenVM$delegate", "loginFbGoogleManager", "Lonline/cmn/sdk/data/manager/LoginFbGoogleManagerSDK;", "loginFaceBookResult", "Lcom/facebook/login/LoginResult;", "loginGoogleResult", "Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;", "handler", "Landroid/os/Handler;", "jobDebugLog", "Lkotlinx/coroutines/Job;", "bindingInflater", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "", "getBindingInflater", "()Lkotlin/jvm/functions/Function3;", "initValue", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "initFragmentResultListener", "initEventClick", "enableDebug", "", "getEnableDebug", "()I", "setEnableDebug", "(I)V", "init", "initLoginManager", "initAPI", "handleResultRefreshUser", "resource", "Lonline/cmn/sdk/data/network/utils_network/Resource;", "Lonline/cmn/sdk/data/network/utils_network/ServiceResponse;", "Lonline/cmn/sdk/data/model/UserModel;", "handleResultLogin", "isSuccess", "onLoginSuccess", "user", "callAPILoginGoogle", "isLoadConfig", "callAPILoginFacebook", "callAPILoginQuickDevice", "callAPIRefreshUser", "setDataLogin", "setDataRefreshUser", "handleResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "setEnableButtonAction", "isEnable", "setConfigApp", "config", "Lonline/cmn/sdk/data/model/ConfigModel;", "typeGetConfig", "", "onClick", "onDestroy", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LoginSDKFragment extends BaseFragmentSDK<FragmentLoginSdkBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private int enableDebug;
    private Handler handler;
    private Job jobDebugLog;
    private LoginResult loginFaceBookResult;
    private LoginFbGoogleManagerSDK loginFbGoogleManager;
    private GoogleSignInAccount loginGoogleResult;

    /* JADX INFO: renamed from: postGetUserByAccessTokenVM$delegate, reason: from kotlin metadata */
    private final Lazy postGetUserByAccessTokenVM;

    /* JADX INFO: renamed from: postLoginFacebookVM$delegate, reason: from kotlin metadata */
    private final Lazy postLoginFacebookVM;

    /* JADX INFO: renamed from: postLoginGoogleVM$delegate, reason: from kotlin metadata */
    private final Lazy postLoginGoogleVM;

    /* JADX INFO: renamed from: postLoginQuickDeviceVM$delegate, reason: from kotlin metadata */
    private final Lazy postLoginQuickDeviceVM;

    public LoginSDKFragment() {
        final LoginSDKFragment loginSDKFragment = this;
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.postLoginQuickDeviceVM = LazyKt.lazy(new Function0<PostLoginQuickDeviceVM>() { // from class: LoginSDKFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, online.cmn.sdk.ui.view_model.user.PostLoginQuickDeviceVM] */
            @Override // kotlin.jvm.functions.Function0
            public final PostLoginQuickDeviceVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(loginSDKFragment, Reflection.getOrCreateKotlinClass(PostLoginQuickDeviceVM.class), qualifier, b);
            }
        });
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.postLoginFacebookVM = LazyKt.lazy(new Function0<PostLoginFacebookVM>() { // from class: LoginSDKFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, online.cmn.sdk.ui.view_model.user.PostLoginFacebookVM] */
            @Override // kotlin.jvm.functions.Function0
            public final PostLoginFacebookVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(loginSDKFragment, Reflection.getOrCreateKotlinClass(PostLoginFacebookVM.class), b2, b3);
            }
        });
        final byte b4 = 0 == true ? 1 : 0;
        final byte b5 = 0 == true ? 1 : 0;
        this.postLoginGoogleVM = LazyKt.lazy(new Function0<PostLoginGoogleVM>() { // from class: LoginSDKFragment$special$$inlined$viewModel$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, online.cmn.sdk.ui.view_model.user.PostLoginGoogleVM] */
            @Override // kotlin.jvm.functions.Function0
            public final PostLoginGoogleVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(loginSDKFragment, Reflection.getOrCreateKotlinClass(PostLoginGoogleVM.class), b4, b5);
            }
        });
        final byte b6 = 0 == true ? 1 : 0;
        final byte b7 = 0 == true ? 1 : 0;
        this.postGetUserByAccessTokenVM = LazyKt.lazy(new Function0<PostGetUserByAccessTokenVM>() { // from class: LoginSDKFragment$special$$inlined$viewModel$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, online.cmn.sdk.ui.view_model.user.PostGetUserByAccessTokenVM] */
            @Override // kotlin.jvm.functions.Function0
            public final PostGetUserByAccessTokenVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(loginSDKFragment, Reflection.getOrCreateKotlinClass(PostGetUserByAccessTokenVM.class), b6, b7);
            }
        });
        this.handler = new Handler(Looper.getMainLooper());
    }

    private final PostLoginQuickDeviceVM getPostLoginQuickDeviceVM() {
        return (PostLoginQuickDeviceVM) this.postLoginQuickDeviceVM.getValue();
    }

    private final PostLoginFacebookVM getPostLoginFacebookVM() {
        return (PostLoginFacebookVM) this.postLoginFacebookVM.getValue();
    }

    private final PostLoginGoogleVM getPostLoginGoogleVM() {
        return (PostLoginGoogleVM) this.postLoginGoogleVM.getValue();
    }

    private final PostGetUserByAccessTokenVM getPostGetUserByAccessTokenVM() {
        return (PostGetUserByAccessTokenVM) this.postGetUserByAccessTokenVM.getValue();
    }

    /* JADX INFO: compiled from: LoginSDKFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"LLoginSDKFragment$Companion;", "", "<init>", "()V", "newInstance", "LLoginSDKFragment;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LoginSDKFragment newInstance() {
            LoginSDKFragment loginSDKFragment = new LoginSDKFragment();
            loginSDKFragment.setArguments(new Bundle());
            return loginSDKFragment;
        }
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK
    public Function3<LayoutInflater, ViewGroup, Boolean, FragmentLoginSdkBinding> getBindingInflater() {
        return LoginSDKFragment$bindingInflater$1.INSTANCE;
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK
    public void initValue(View view, Bundle savedInstanceState) {
        init();
        initFragmentResultListener();
        initLoginManager();
        initEventClick();
        initAPI();
        ConfigModel config = getMainSDKActivity().getConfig();
        if (config != null) {
            setConfigApp(config, MainSDKActivity.TYPE_GET_CONFIG_INIT);
        }
        AppFuncSDKKt.getHashKey(getMainSDKActivity());
    }

    private final void initFragmentResultListener() {
        getParentFragmentManager().setFragmentResultListener(ConstantSDK.KeyRequestKey.WEBVIEW_RESULT_TO_FRAGMENT, this, new FragmentResultListener() { // from class: LoginSDKFragment$$ExternalSyntheticLambda5
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                LoginSDKFragment.initFragmentResultListener$lambda$0(this.f$0, str, bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initFragmentResultListener$lambda$0(LoginSDKFragment loginSDKFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString(ConstantSDK.KeyIntent.keyResultAction);
        if (Intrinsics.areEqual(string, ConstantSDK.ResultAction.SET_DATA_LOGIN)) {
            loginSDKFragment.setDataLogin();
        } else if (Intrinsics.areEqual(string, ConstantSDK.ResultAction.SET_DATA_REFRESH_USER)) {
            loginSDKFragment.setDataRefreshUser();
        }
    }

    private final void initEventClick() {
        LoginSDKFragment loginSDKFragment = this;
        getBinding().btnAccount.setOnClickListener(loginSDKFragment);
        getBinding().btnPlayNow.setOnClickListener(loginSDKFragment);
        getBinding().btnLoginFacebook.setOnClickListener(loginSDKFragment);
        getBinding().btnLoginGoogle.setOnClickListener(loginSDKFragment);
    }

    public final int getEnableDebug() {
        return this.enableDebug;
    }

    public final void setEnableDebug(int i) {
        this.enableDebug = i;
    }

    private final void init() {
        setEnableButtonAction(getMainSDKActivity().getConfig() != null);
        getMainSDKActivity().getAnalyticsAppManager().setEventShowLogin();
        getBinding().tvSDKVer.setOnClickListener(new View.OnClickListener() { // from class: LoginSDKFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginSDKFragment.init$lambda$0(this.f$0, view);
            }
        });
        getBinding().tvSDKVer.setText("1.0.3");
        this.jobDebugLog = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass2(StateFlowKt.MutableStateFlow(false), StateFlowKt.MutableStateFlow(false), this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0(LoginSDKFragment loginSDKFragment, View view) {
        int i = loginSDKFragment.enableDebug + 1;
        loginSDKFragment.enableDebug = i;
        if (i > 5) {
            SDKManager.INSTANCE.debugLog(loginSDKFragment.getMainSDKActivity());
        }
    }

    /* JADX INFO: renamed from: LoginSDKFragment$init$2, reason: invalid class name */
    /* JADX INFO: compiled from: LoginSDKFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "LoginSDKFragment$init$2", f = "LoginSDKFragment.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableStateFlow<Boolean> $valueDebugLeft;
        final /* synthetic */ MutableStateFlow<Boolean> $valueDebugRight;
        int label;
        final /* synthetic */ LoginSDKFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(MutableStateFlow<Boolean> mutableStateFlow, MutableStateFlow<Boolean> mutableStateFlow2, LoginSDKFragment loginSDKFragment, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$valueDebugRight = mutableStateFlow;
            this.$valueDebugLeft = mutableStateFlow2;
            this.this$0 = loginSDKFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$valueDebugRight, this.$valueDebugLeft, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: LoginSDKFragment$init$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: LoginSDKFragment.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "r", "l"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "LoginSDKFragment$init$2$1", f = "LoginSDKFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function3<Boolean, Boolean, Continuation<? super Boolean>, Object> {
            /* synthetic */ boolean Z$0;
            /* synthetic */ boolean Z$1;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Boolean bool2, Continuation<? super Boolean> continuation) {
                return invoke(bool.booleanValue(), bool2.booleanValue(), continuation);
            }

            public final Object invoke(boolean z, boolean z2, Continuation<? super Boolean> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.Z$0 = z;
                anonymousClass1.Z$1 = z2;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z = this.Z$0;
                boolean z2 = this.Z$1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && z2);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final Flow flowCombine = FlowKt.combine(this.$valueDebugRight, this.$valueDebugLeft, new AnonymousClass1(null));
                Flow<Boolean> flow = new Flow<Boolean>() { // from class: LoginSDKFragment$init$2$invokeSuspend$$inlined$filter$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                        Object objCollect = flowCombine.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: LoginSDKFragment$init$2$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, k = 3, mv = {2, 2, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* JADX INFO: renamed from: LoginSDKFragment$init$2$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                        /* JADX INFO: compiled from: Emitters.kt */
                        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                        @DebugMetadata(c = "LoginSDKFragment$init$2$invokeSuspend$$inlined$filter$1$2", f = "LoginSDKFragment.kt", i = {0, 0, 0, 0, 0}, l = {UIDefine.TYPE_WISH_LIST}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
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
                                if (((Boolean) obj).booleanValue()) {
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
                };
                final LoginSDKFragment loginSDKFragment = this.this$0;
                this.label = 1;
                if (flow.collect(new FlowCollector() { // from class: LoginSDKFragment.init.2.3
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        SDKManager.INSTANCE.debugLog(loginSDKFragment.getMainSDKActivity());
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initLoginManager$loginManagerFailed(LoginSDKFragment loginSDKFragment) {
        loginSDKFragment.setEnableButtonAction(true);
        LoginFbGoogleManagerSDK loginFbGoogleManagerSDK = loginSDKFragment.loginFbGoogleManager;
        if (loginFbGoogleManagerSDK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loginFbGoogleManager");
            loginFbGoogleManagerSDK = null;
        }
        loginFbGoogleManagerSDK.logout();
        loginSDKFragment.getMainSDKActivity().getUserManager().logout();
    }

    private final void initLoginManager() {
        this.loginFbGoogleManager = new LoginFbGoogleManagerSDK(getMainSDKActivity(), new LoginFbGoogleManagerSDK.CallBackLogin() { // from class: LoginSDKFragment.initLoginManager.1
            @Override // online.cmn.sdk.data.manager.LoginFbGoogleManagerSDK.CallBackLogin
            public void onLoginGoogleSuccess(GoogleSignInAccount account) {
                LoginSDKFragment.this.setEnableButtonAction(true);
                LoginSDKFragment loginSDKFragment = LoginSDKFragment.this;
                if (account != null) {
                    loginSDKFragment.loginGoogleResult = account;
                    LoginSDKFragment.callAPILoginGoogle$default(loginSDKFragment, false, 1, null);
                } else {
                    LoginSDKFragment loginSDKFragment2 = loginSDKFragment;
                    String string = loginSDKFragment.getString(R.string.login_google_failed);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    AppFuncSDKKt.toast$default((Fragment) loginSDKFragment2, string, false, 2, (Object) null);
                }
            }

            @Override // online.cmn.sdk.data.manager.LoginFbGoogleManagerSDK.CallBackLogin
            public void onLoginGoogleFailed() {
                LoginSDKFragment.initLoginManager$loginManagerFailed(LoginSDKFragment.this);
                LoginSDKFragment loginSDKFragment = LoginSDKFragment.this;
                LoginSDKFragment loginSDKFragment2 = loginSDKFragment;
                String string = loginSDKFragment.getString(R.string.login_google_failed);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                AppFuncSDKKt.toast$default((Fragment) loginSDKFragment2, string, false, 2, (Object) null);
            }

            @Override // online.cmn.sdk.data.manager.LoginFbGoogleManagerSDK.CallBackLogin
            public void onLoginFacebookSuccess(LoginResult loginResult) {
                LoginSDKFragment.this.setEnableButtonAction(true);
                LoginSDKFragment loginSDKFragment = LoginSDKFragment.this;
                if (loginResult != null) {
                    loginSDKFragment.loginFaceBookResult = loginResult;
                    LoginSDKFragment.callAPILoginFacebook$default(loginSDKFragment, false, 1, null);
                } else {
                    LoginSDKFragment loginSDKFragment2 = loginSDKFragment;
                    String string = loginSDKFragment.getString(R.string.login_facebook_failed);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    AppFuncSDKKt.toast$default((Fragment) loginSDKFragment2, string, false, 2, (Object) null);
                }
            }

            @Override // online.cmn.sdk.data.manager.LoginFbGoogleManagerSDK.CallBackLogin
            public void onCancel() {
                LoginSDKFragment.initLoginManager$loginManagerFailed(LoginSDKFragment.this);
                LoginSDKFragment loginSDKFragment = LoginSDKFragment.this;
                LoginSDKFragment loginSDKFragment2 = loginSDKFragment;
                String string = loginSDKFragment.getString(R.string.login_cancelled);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                AppFuncSDKKt.toast$default((Fragment) loginSDKFragment2, string, false, 2, (Object) null);
            }

            @Override // online.cmn.sdk.data.manager.LoginFbGoogleManagerSDK.CallBackLogin
            public void onLoginFacebookFailed(FacebookException exception) {
                LoginSDKFragment.initLoginManager$loginManagerFailed(LoginSDKFragment.this);
                AppFuncSDKKt.toast$default((Fragment) LoginSDKFragment.this, AppFuncSDKKt.checkNull(exception != null ? exception.getMessage() : null), false, 2, (Object) null);
                AnalyticsAppManagerSDK analyticsAppManager = LoginSDKFragment.this.getMainSDKActivity().getAnalyticsAppManager();
                String str = "Facebook signInResult:failed message=" + (exception != null ? exception.getMessage() : null);
                String string = LoginSDKFragment.this.getString(R.string.facebook);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                analyticsAppManager.setEventLoginFailed(str, string);
            }
        });
    }

    private final void initAPI() {
        LoginSDKFragment loginSDKFragment = this;
        getPostGetUserByAccessTokenVM().getResponse().observe(loginSDKFragment, new Observer() { // from class: LoginSDKFragment$$ExternalSyntheticLambda14
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LoginSDKFragment.initAPI$lambda$0(this.f$0, (Resource) obj);
            }
        });
        getPostLoginQuickDeviceVM().getResponse().observe(loginSDKFragment, new Observer() { // from class: LoginSDKFragment$$ExternalSyntheticLambda15
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LoginSDKFragment.initAPI$lambda$1(this.f$0, (Resource) obj);
            }
        });
        getPostLoginFacebookVM().getResponse().observe(loginSDKFragment, new Observer() { // from class: LoginSDKFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LoginSDKFragment.initAPI$lambda$2(this.f$0, (Resource) obj);
            }
        });
        getPostLoginGoogleVM().getResponse().observe(loginSDKFragment, new Observer() { // from class: LoginSDKFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LoginSDKFragment.initAPI$lambda$3(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAPI$lambda$0(LoginSDKFragment loginSDKFragment, Resource resource) {
        switch (resource.getStatus()) {
            case 90:
                AdjustUtilsSDK adjustUtilsSDK = AdjustUtilsSDK.INSTANCE;
                String string = loginSDKFragment.getString(R.string.ADJUST_EVENT_TOKEN_SYNC_ACCOUNT_SUCCESS);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                adjustUtilsSDK.adjustTrackEvent(string);
                loginSDKFragment.getMainSDKActivity().getAnalyticsAppManager().setEventSyncAccountSuccess();
                Intrinsics.checkNotNull(resource);
                loginSDKFragment.handleResultRefreshUser(resource);
                break;
            case 91:
                loginSDKFragment.setEnableButtonAction(false);
                loginSDKFragment.showLoading();
                break;
            case 92:
                AdjustUtilsSDK adjustUtilsSDK2 = AdjustUtilsSDK.INSTANCE;
                String string2 = loginSDKFragment.getString(R.string.ADJUST_EVENT_TOKEN_SYNC_ACCOUNT_FAILED);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                adjustUtilsSDK2.adjustTrackEvent(string2);
                loginSDKFragment.getMainSDKActivity().getAnalyticsAppManager().setEventSyncAccountFailed(AppFuncSDKKt.checkNull(resource.getMessage()));
                Intrinsics.checkNotNull(resource);
                loginSDKFragment.handleResultLogin(false, resource);
                loginSDKFragment.getMainSDKActivity().getUserManager().logout();
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAPI$lambda$1(LoginSDKFragment loginSDKFragment, Resource resource) {
        switch (resource.getStatus()) {
            case 90:
                AdjustUtilsSDK adjustUtilsSDK = AdjustUtilsSDK.INSTANCE;
                String string = loginSDKFragment.getString(R.string.ADJUST_EVENT_TOKEN_LOGIN_SUCCESS);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                adjustUtilsSDK.adjustTrackEvent(string);
                AnalyticsAppManagerSDK analyticsAppManager = loginSDKFragment.getMainSDKActivity().getAnalyticsAppManager();
                String string2 = loginSDKFragment.getString(R.string.quick_device);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                analyticsAppManager.setEventLoginSuccess(string2);
                loginSDKFragment.getMainSDKActivity().getUserManager().storeLoginPlayNowStatus(true);
                loginSDKFragment.getMainSDKActivity().getUserManager().storeUserNameLoginLast("");
                Intrinsics.checkNotNull(resource);
                loginSDKFragment.handleResultLogin(true, resource);
                break;
            case 91:
                loginSDKFragment.setEnableButtonAction(false);
                loginSDKFragment.showLoading();
                break;
            case 92:
                AdjustUtilsSDK adjustUtilsSDK2 = AdjustUtilsSDK.INSTANCE;
                String string3 = loginSDKFragment.getString(R.string.ADJUST_EVENT_TOKEN_LOGIN_FAILED);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                adjustUtilsSDK2.adjustTrackEvent(string3);
                AnalyticsAppManagerSDK analyticsAppManager2 = loginSDKFragment.getMainSDKActivity().getAnalyticsAppManager();
                String strCheckNull = AppFuncSDKKt.checkNull(resource.getMessage());
                String string4 = loginSDKFragment.getString(R.string.quick_device);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                analyticsAppManager2.setEventLoginFailed(strCheckNull, string4);
                Intrinsics.checkNotNull(resource);
                loginSDKFragment.handleResultLogin(false, resource);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAPI$lambda$2(LoginSDKFragment loginSDKFragment, Resource resource) {
        switch (resource.getStatus()) {
            case 90:
                AdjustUtilsSDK adjustUtilsSDK = AdjustUtilsSDK.INSTANCE;
                String string = loginSDKFragment.getString(R.string.ADJUST_EVENT_TOKEN_LOGIN_SUCCESS);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                adjustUtilsSDK.adjustTrackEvent(string);
                AnalyticsAppManagerSDK analyticsAppManager = loginSDKFragment.getMainSDKActivity().getAnalyticsAppManager();
                String string2 = loginSDKFragment.getString(R.string.facebook);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                analyticsAppManager.setEventLoginSuccess(string2);
                loginSDKFragment.getMainSDKActivity().getUserManager().storeLoginPlayNowStatus(false);
                loginSDKFragment.getMainSDKActivity().getUserManager().storeUserNameLoginLast("");
                Intrinsics.checkNotNull(resource);
                loginSDKFragment.handleResultLogin(true, resource);
                break;
            case 91:
                loginSDKFragment.setEnableButtonAction(false);
                loginSDKFragment.showLoading();
                break;
            case 92:
                AdjustUtilsSDK adjustUtilsSDK2 = AdjustUtilsSDK.INSTANCE;
                String string3 = loginSDKFragment.getString(R.string.ADJUST_EVENT_TOKEN_LOGIN_FAILED);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                adjustUtilsSDK2.adjustTrackEvent(string3);
                AnalyticsAppManagerSDK analyticsAppManager2 = loginSDKFragment.getMainSDKActivity().getAnalyticsAppManager();
                String strCheckNull = AppFuncSDKKt.checkNull(resource.getMessage());
                String string4 = loginSDKFragment.getString(R.string.facebook);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                analyticsAppManager2.setEventLoginFailed(strCheckNull, string4);
                Intrinsics.checkNotNull(resource);
                loginSDKFragment.handleResultLogin(false, resource);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAPI$lambda$3(LoginSDKFragment loginSDKFragment, Resource resource) {
        switch (resource.getStatus()) {
            case 90:
                AdjustUtilsSDK adjustUtilsSDK = AdjustUtilsSDK.INSTANCE;
                String string = loginSDKFragment.getString(R.string.ADJUST_EVENT_TOKEN_LOGIN_SUCCESS);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                adjustUtilsSDK.adjustTrackEvent(string);
                AnalyticsAppManagerSDK analyticsAppManager = loginSDKFragment.getMainSDKActivity().getAnalyticsAppManager();
                String string2 = loginSDKFragment.getString(R.string.google);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                analyticsAppManager.setEventLoginSuccess(string2);
                loginSDKFragment.getMainSDKActivity().getUserManager().storeLoginPlayNowStatus(false);
                loginSDKFragment.getMainSDKActivity().getUserManager().storeUserNameLoginLast("");
                Intrinsics.checkNotNull(resource);
                loginSDKFragment.handleResultLogin(true, resource);
                break;
            case 91:
                loginSDKFragment.setEnableButtonAction(false);
                loginSDKFragment.showLoading();
                break;
            case 92:
                AdjustUtilsSDK adjustUtilsSDK2 = AdjustUtilsSDK.INSTANCE;
                String string3 = loginSDKFragment.getString(R.string.ADJUST_EVENT_TOKEN_LOGIN_FAILED);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                adjustUtilsSDK2.adjustTrackEvent(string3);
                AnalyticsAppManagerSDK analyticsAppManager2 = loginSDKFragment.getMainSDKActivity().getAnalyticsAppManager();
                String strCheckNull = AppFuncSDKKt.checkNull(resource.getMessage());
                String string4 = loginSDKFragment.getString(R.string.google);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                analyticsAppManager2.setEventLoginFailed(strCheckNull, string4);
                Intrinsics.checkNotNull(resource);
                loginSDKFragment.handleResultLogin(false, resource);
                break;
        }
    }

    private final void handleResultRefreshUser(Resource<ServiceResponse<UserModel>> resource) {
        hideLoading();
        setEnableButtonAction(true);
        ResourceKt.getResponse(resource, new Function1() { // from class: LoginSDKFragment$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginSDKFragment.handleResultRefreshUser$lambda$0(this.f$0, (ServiceResponse) obj);
            }
        }, new Function0() { // from class: LoginSDKFragment$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginSDKFragment.handleResultRefreshUser$lambda$1(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleResultRefreshUser$lambda$0(final LoginSDKFragment loginSDKFragment, final ServiceResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        Object data = response.getData();
        if (data == null) {
            String string = loginSDKFragment.getString(R.string.there_was_an_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            AppFuncSDKKt.toast$default((Fragment) loginSDKFragment, string, false, 2, (Object) null);
            loginSDKFragment.getMainSDKActivity().getUserManager().logout();
            return Unit.INSTANCE;
        }
        UserModel userModel = (UserModel) data;
        loginSDKFragment.getMainSDKActivity().getUserManager().storeUser(userModel);
        boolean loginPlayNowStatus = loginSDKFragment.getMainSDKActivity().getUserManager().getLoginPlayNowStatus();
        if (WebViewManager.INSTANCE.needShowBanner((UserModel) response.getData())) {
            MainSDKActivity.navigateToWebView$default(loginSDKFragment.getMainSDKActivity(), "REFRESH_USER", null, 2, null);
            return Unit.INSTANCE;
        }
        if (loginPlayNowStatus && userModel.isSyn() == 0) {
            loginSDKFragment.getMainSDKActivity().openScreen(ConstantSDK.KeyScreen.keyScreenSyncAccount);
            return Unit.INSTANCE;
        }
        if (SDKManager.INSTANCE.isShowPopupRefreshUserSuccess()) {
            FragmentActivity activity = loginSDKFragment.getActivity();
            if (activity == null) {
                return null;
            }
            Handler handler = loginSDKFragment.handler;
            String string2 = loginSDKFragment.getString(R.string.notification);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = loginSDKFragment.getString(R.string.login_success);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            AppFuncSDKKt.showPopupMessage$default(activity, handler, string2, string3, null, true, new Function0() { // from class: LoginSDKFragment$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LoginSDKFragment.handleResultRefreshUser$lambda$0$0$0(this.f$0, response);
                }
            }, 8, null);
            return Unit.INSTANCE;
        }
        loginSDKFragment.onLoginSuccess((UserModel) response.getData());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleResultRefreshUser$lambda$0$0$0(LoginSDKFragment loginSDKFragment, ServiceResponse serviceResponse) {
        loginSDKFragment.onLoginSuccess((UserModel) serviceResponse.getData());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleResultRefreshUser$lambda$1(LoginSDKFragment loginSDKFragment) {
        String string = loginSDKFragment.getString(R.string.there_was_an_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        AppFuncSDKKt.toast$default((Fragment) loginSDKFragment, string, false, 2, (Object) null);
        loginSDKFragment.getMainSDKActivity().getUserManager().logout();
        return Unit.INSTANCE;
    }

    private final void handleResultLogin(boolean isSuccess, Resource<ServiceResponse<UserModel>> resource) {
        hideLoading();
        setEnableButtonAction(true);
        if (isSuccess) {
            ResourceKt.getResponse(resource, new Function1() { // from class: LoginSDKFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LoginSDKFragment.handleResultLogin$lambda$0(this.f$0, (ServiceResponse) obj);
                }
            }, new Function0() { // from class: LoginSDKFragment$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LoginSDKFragment.handleResultLogin$lambda$1(this.f$0);
                }
            });
        } else {
            AppFuncSDKKt.toast$default((Fragment) this, AppFuncSDKKt.checkNull(resource.getMessage()), false, 2, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleResultLogin$lambda$0(final LoginSDKFragment loginSDKFragment, final ServiceResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        loginSDKFragment.getMainSDKActivity().getUserManager().storeUser((UserModel) response.getData());
        if (WebViewManager.INSTANCE.needShowBanner((UserModel) response.getData())) {
            MainSDKActivity.navigateToWebView$default(loginSDKFragment.getMainSDKActivity(), "LOGIN", null, 2, null);
            return Unit.INSTANCE;
        }
        if (SDKManager.INSTANCE.isShowPopupLoginSuccess()) {
            FragmentActivity activity = loginSDKFragment.getActivity();
            if (activity == null) {
                return null;
            }
            Handler handler = loginSDKFragment.handler;
            String string = loginSDKFragment.getString(R.string.notification);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = loginSDKFragment.getString(R.string.login_success);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            AppFuncSDKKt.showPopupMessage$default(activity, handler, string, string2, null, true, new Function0() { // from class: LoginSDKFragment$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LoginSDKFragment.handleResultLogin$lambda$0$0(this.f$0, response);
                }
            }, 8, null);
            return Unit.INSTANCE;
        }
        loginSDKFragment.onLoginSuccess((UserModel) response.getData());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleResultLogin$lambda$0$0(LoginSDKFragment loginSDKFragment, ServiceResponse serviceResponse) {
        loginSDKFragment.onLoginSuccess((UserModel) serviceResponse.getData());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleResultLogin$lambda$1(LoginSDKFragment loginSDKFragment) {
        LoginSDKFragment loginSDKFragment2 = loginSDKFragment;
        String string = loginSDKFragment.getString(R.string.there_was_an_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        AppFuncSDKKt.toast$default((Fragment) loginSDKFragment2, string, false, 2, (Object) null);
        return Unit.INSTANCE;
    }

    private final void onLoginSuccess(UserModel user) {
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

    static /* synthetic */ void callAPILoginGoogle$default(LoginSDKFragment loginSDKFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        loginSDKFragment.callAPILoginGoogle(z);
    }

    private final void callAPILoginGoogle(boolean isLoadConfig) {
        Object objCallAPI;
        GoogleSignInAccount googleSignInAccount = this.loginGoogleResult;
        if (googleSignInAccount != null) {
            String strCheckNull = AppFuncSDKKt.checkNull(googleSignInAccount.getIdToken());
            String strCheckNull2 = AppFuncSDKKt.checkNull(googleSignInAccount.getId());
            Context context = getContext();
            if (context != null) {
                ConfigModel config = getMainSDKActivity().getConfig();
                if (config != null) {
                    if (NetworkUtils.INSTANCE.isNetworkConnected(context)) {
                        String timeToNumber = DateTimeUtilsSDK.INSTANCE.formatTimeToNumber(new Date());
                        String myDeviceId = AppFuncSDKKt.getMyDeviceId(context);
                        String versionCodeGame = SDKManager.INSTANCE.getVersionCodeGame();
                        String versionCodeGame2 = SDKManager.INSTANCE.getVersionCodeGame();
                        String versionNameGame = SDKManager.INSTANCE.getVersionNameGame();
                        String packageNameGame = SDKManager.INSTANCE.getPackageNameGame();
                        String str = config.getDomainApi() + "/" + config.getUrlGGAccessToken();
                        String string = getString(R.string.APP_KEY);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        objCallAPI = getPostLoginGoogleVM().callAPI(new DataLoginGooglePostAPI(versionCodeGame, versionCodeGame2, versionNameGame, packageNameGame, str, string, strCheckNull2, strCheckNull, myDeviceId, AppFuncSDKKt.getLocalIpAddress(), "android", timeToNumber, HashUtilsSDK.INSTANCE.getHashCodeLoginGG(context, strCheckNull, strCheckNull2, timeToNumber), SessionManagerSDK.INSTANCE.getInstance().getSessionDataCPCode()));
                    } else {
                        String string2 = getString(R.string.not_connect_internet);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        AppFuncSDKKt.toast$default((Fragment) this, string2, false, 2, (Object) null);
                        objCallAPI = Unit.INSTANCE;
                    }
                    if (objCallAPI != null) {
                        return;
                    }
                }
                LoginSDKFragment loginSDKFragment = this;
                String string3 = getString(R.string.config_app_missing_data_error);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                AppFuncSDKKt.toast$default((Fragment) loginSDKFragment, string3, false, 2, (Object) null);
                if (!isLoadConfig) {
                    getMainSDKActivity().getConfigApp(MainSDKActivity.TYPE_GET_CONFIG_LOGIN_GOOGLE);
                } else {
                    String string4 = getString(R.string.there_was_an_error);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    AppFuncSDKKt.toast$default((Fragment) loginSDKFragment, string4, false, 2, (Object) null);
                }
                Unit unit = Unit.INSTANCE;
                return;
            }
            return;
        }
        String string5 = getString(R.string.login_google_failed);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        AppFuncSDKKt.toast$default((Fragment) this, string5, false, 2, (Object) null);
        Unit unit2 = Unit.INSTANCE;
    }

    static /* synthetic */ void callAPILoginFacebook$default(LoginSDKFragment loginSDKFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        loginSDKFragment.callAPILoginFacebook(z);
    }

    private final void callAPILoginFacebook(boolean isLoadConfig) {
        Object objCallAPI;
        LoginResult loginResult = this.loginFaceBookResult;
        if (loginResult != null) {
            String strCheckNull = AppFuncSDKKt.checkNull(loginResult.getAccessToken().getToken());
            String strCheckNull2 = AppFuncSDKKt.checkNull(loginResult.getAccessToken().getUserId());
            Context context = getContext();
            if (context != null) {
                ConfigModel config = getMainSDKActivity().getConfig();
                if (config != null) {
                    if (NetworkUtils.INSTANCE.isNetworkConnected(context)) {
                        String timeToNumber = DateTimeUtilsSDK.INSTANCE.formatTimeToNumber(new Date());
                        String myDeviceId = AppFuncSDKKt.getMyDeviceId(context);
                        String versionCodeGame = SDKManager.INSTANCE.getVersionCodeGame();
                        String versionCodeGame2 = SDKManager.INSTANCE.getVersionCodeGame();
                        String versionNameGame = SDKManager.INSTANCE.getVersionNameGame();
                        String packageNameGame = SDKManager.INSTANCE.getPackageNameGame();
                        String str = config.getDomainApi() + "/" + config.getUrlFBAccessToken();
                        String string = getString(R.string.APP_KEY);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        objCallAPI = getPostLoginFacebookVM().callAPI(new DataLoginFacebookPostAPI(versionCodeGame, versionCodeGame2, versionNameGame, packageNameGame, str, string, strCheckNull2, strCheckNull, myDeviceId, AppFuncSDKKt.getLocalIpAddress(), "android", timeToNumber, HashUtilsSDK.INSTANCE.getHashCodeLoginFB(context, strCheckNull, strCheckNull2, timeToNumber), SessionManagerSDK.INSTANCE.getInstance().getSessionDataCPCode()));
                    } else {
                        String string2 = getString(R.string.not_connect_internet);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        AppFuncSDKKt.toast$default((Fragment) this, string2, false, 2, (Object) null);
                        objCallAPI = Unit.INSTANCE;
                    }
                    if (objCallAPI != null) {
                        return;
                    }
                }
                if (!isLoadConfig) {
                    getMainSDKActivity().getConfigApp(MainSDKActivity.TYPE_GET_CONFIG_LOGIN_FACEBOOK);
                } else {
                    String string3 = getString(R.string.there_was_an_error);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    AppFuncSDKKt.toast$default((Fragment) this, string3, false, 2, (Object) null);
                }
                Unit unit = Unit.INSTANCE;
                return;
            }
            return;
        }
        String string4 = getString(R.string.login_facebook_failed);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        AppFuncSDKKt.toast$default((Fragment) this, string4, false, 2, (Object) null);
        Unit unit2 = Unit.INSTANCE;
    }

    static /* synthetic */ void callAPILoginQuickDevice$default(LoginSDKFragment loginSDKFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        loginSDKFragment.callAPILoginQuickDevice(z);
    }

    private final void callAPILoginQuickDevice(boolean isLoadConfig) {
        Object objCallAPI;
        Context context = getContext();
        if (context != null) {
            ConfigModel config = getMainSDKActivity().getConfig();
            if (config != null) {
                if (NetworkUtils.INSTANCE.isNetworkConnected(context)) {
                    String timeToNumber = DateTimeUtilsSDK.INSTANCE.formatTimeToNumber(new Date());
                    String myDeviceId = AppFuncSDKKt.getMyDeviceId(context);
                    String versionCodeGame = SDKManager.INSTANCE.getVersionCodeGame();
                    String versionCodeGame2 = SDKManager.INSTANCE.getVersionCodeGame();
                    String versionNameGame = SDKManager.INSTANCE.getVersionNameGame();
                    String packageNameGame = SDKManager.INSTANCE.getPackageNameGame();
                    String str = config.getDomainApi() + "/" + config.getUrlLoginQuickDevice();
                    String string = getString(R.string.APP_KEY);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    objCallAPI = getPostLoginQuickDeviceVM().callAPI(new DataLoginQuickDevicePostAPI(versionCodeGame, versionCodeGame2, versionNameGame, packageNameGame, str, string, myDeviceId, AppFuncSDKKt.getLocalIpAddress(), "android", timeToNumber, HashUtilsSDK.INSTANCE.getHashCodeLoginQuickDevice(context, myDeviceId, timeToNumber), SessionManagerSDK.INSTANCE.getInstance().getSessionDataCPCode()));
                } else {
                    String string2 = getString(R.string.not_connect_internet);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    AppFuncSDKKt.toast$default((Fragment) this, string2, false, 2, (Object) null);
                    objCallAPI = Unit.INSTANCE;
                }
                if (objCallAPI != null) {
                    return;
                }
            }
            if (!isLoadConfig) {
                getMainSDKActivity().getConfigApp(MainSDKActivity.TYPE_GET_CONFIG_PLAY_NOW);
            } else {
                String string3 = getString(R.string.there_was_an_error);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                AppFuncSDKKt.toast$default((Fragment) this, string3, false, 2, (Object) null);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void callAPIRefreshUser() {
        UserModel user;
        ConfigModel config;
        Context context = getContext();
        if (context == null || (user = getMainSDKActivity().getUserManager().getUser()) == null || !getMainSDKActivity().getUserManager().isLogged() || (config = getMainSDKActivity().getConfig()) == null) {
            return;
        }
        String timeToNumber = DateTimeUtilsSDK.INSTANCE.formatTimeToNumber(new Date());
        String myDeviceId = AppFuncSDKKt.getMyDeviceId(context);
        String versionCodeGame = SDKManager.INSTANCE.getVersionCodeGame();
        String versionCodeGame2 = SDKManager.INSTANCE.getVersionCodeGame();
        String versionNameGame = SDKManager.INSTANCE.getVersionNameGame();
        String packageNameGame = SDKManager.INSTANCE.getPackageNameGame();
        String str = config.getDomainApi() + "/" + config.getUrlGetUserToken();
        String string = getString(R.string.APP_KEY);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        getPostGetUserByAccessTokenVM().callAPI(new DataGetUserByAccessTokenPostAPI(versionCodeGame, versionCodeGame2, versionNameGame, packageNameGame, str, string, user.getAccessToken(), myDeviceId, "1", AppFuncSDKKt.getLocalIpAddress(), "android", timeToNumber, HashUtilsSDK.INSTANCE.getHashCodeGetUser(context, user.getAccessToken(), timeToNumber), SessionManagerSDK.INSTANCE.getInstance().getSessionDataCPCode()));
    }

    private final void setDataLogin() {
        Unit unit;
        final UserModel user = getMainSDKActivity().getUserManager().getUser();
        if (user != null) {
            if (SDKManager.INSTANCE.isShowPopupLoginSuccess()) {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    Handler handler = this.handler;
                    String string = getString(R.string.notification);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = getString(R.string.login_success);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    AppFuncSDKKt.showPopupMessage$default(activity, handler, string, string2, null, true, new Function0() { // from class: LoginSDKFragment$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LoginSDKFragment.setDataLogin$lambda$0$0(this.f$0, user);
                        }
                    }, 8, null);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
            } else {
                onLoginSuccess(user);
                unit = Unit.INSTANCE;
            }
            if (unit != null) {
                return;
            }
        }
        new Function0() { // from class: LoginSDKFragment$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginSDKFragment.setDataLogin$lambda$1(this.f$0);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setDataLogin$lambda$0$0(LoginSDKFragment loginSDKFragment, UserModel userModel) {
        loginSDKFragment.onLoginSuccess(userModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setDataLogin$lambda$1(LoginSDKFragment loginSDKFragment) {
        LoginSDKFragment loginSDKFragment2 = loginSDKFragment;
        String string = loginSDKFragment.getString(R.string.there_was_an_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        AppFuncSDKKt.toast$default((Fragment) loginSDKFragment2, string, false, 2, (Object) null);
        return Unit.INSTANCE;
    }

    private final void setDataRefreshUser() {
        Unit unit;
        final UserModel user = getMainSDKActivity().getUserManager().getUser();
        if (user != null) {
            if (getMainSDKActivity().getUserManager().getLoginPlayNowStatus() && user.isSyn() == 0) {
                getMainSDKActivity().openScreen(ConstantSDK.KeyScreen.keyScreenSyncAccount);
                unit = Unit.INSTANCE;
            } else if (SDKManager.INSTANCE.isShowPopupRefreshUserSuccess()) {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    Handler handler = this.handler;
                    String string = getString(R.string.notification);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = getString(R.string.login_success);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    AppFuncSDKKt.showPopupMessage$default(activity, handler, string, string2, null, true, new Function0() { // from class: LoginSDKFragment$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LoginSDKFragment.setDataRefreshUser$lambda$0$0(this.f$0, user);
                        }
                    }, 8, null);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
            } else {
                onLoginSuccess(user);
                unit = Unit.INSTANCE;
            }
            if (unit != null) {
                return;
            }
        }
        new Function0() { // from class: LoginSDKFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginSDKFragment.setDataRefreshUser$lambda$1(this.f$0);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setDataRefreshUser$lambda$0$0(LoginSDKFragment loginSDKFragment, UserModel userModel) {
        loginSDKFragment.onLoginSuccess(userModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setDataRefreshUser$lambda$1(LoginSDKFragment loginSDKFragment) {
        String string = loginSDKFragment.getString(R.string.there_was_an_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        AppFuncSDKKt.toast$default((Fragment) loginSDKFragment, string, false, 2, (Object) null);
        loginSDKFragment.getMainSDKActivity().getUserManager().logout();
        return Unit.INSTANCE;
    }

    public final void handleResult(int requestCode, int resultCode, Intent data) {
        LoginFbGoogleManagerSDK loginFbGoogleManagerSDK = this.loginFbGoogleManager;
        LoginFbGoogleManagerSDK loginFbGoogleManagerSDK2 = null;
        if (loginFbGoogleManagerSDK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loginFbGoogleManager");
            loginFbGoogleManagerSDK = null;
        }
        loginFbGoogleManagerSDK.getCallbackManager().onActivityResult(requestCode, resultCode, data);
        LoginFbGoogleManagerSDK loginFbGoogleManagerSDK3 = this.loginFbGoogleManager;
        if (loginFbGoogleManagerSDK3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loginFbGoogleManager");
        } else {
            loginFbGoogleManagerSDK2 = loginFbGoogleManagerSDK3;
        }
        loginFbGoogleManagerSDK2.handleResultGoogle(requestCode, resultCode, data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setEnableButtonAction(boolean isEnable) {
        try {
            getBinding().btnPlayNow.setEnabled(isEnable);
            getBinding().btnLoginFacebook.setEnabled(isEnable);
            getBinding().btnLoginGoogle.setEnabled(isEnable);
            getBinding().btnAccount.setEnabled(isEnable);
        } catch (Exception e) {
            Log.d("LoginSDKFragment", AppFuncSDKKt.checkNull(e.getMessage()));
        }
    }

    public static /* synthetic */ void setConfigApp$default(LoginSDKFragment loginSDKFragment, ConfigModel configModel, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        loginSDKFragment.setConfigApp(configModel, str);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void setConfigApp(ConfigModel config, String typeGetConfig) {
        Intrinsics.checkNotNullParameter(typeGetConfig, "typeGetConfig");
        setEnableButtonAction(true);
        if (config != null) {
            getMainSDKActivity().getUserManager().storeConfig(config);
            if (getBinding().btnPlayNow != null) {
                getBinding().btnPlayNow.setVisibility(Intrinsics.areEqual(config.isShowQuickPlay(), AppEventsConstants.EVENT_PARAM_VALUE_NO) ? 8 : 0);
                getBinding().btnLoginFacebook.setVisibility(Intrinsics.areEqual(config.isShowLoginFB(), AppEventsConstants.EVENT_PARAM_VALUE_NO) ? 8 : 0);
                getBinding().btnLoginGoogle.setVisibility(Intrinsics.areEqual(config.isShowLoginGG(), AppEventsConstants.EVENT_PARAM_VALUE_NO) ? 8 : 0);
                getBinding().viewPaddingLoginSocial.setVisibility((Intrinsics.areEqual(config.isShowLoginFB(), AppEventsConstants.EVENT_PARAM_VALUE_NO) || Intrinsics.areEqual(config.isShowLoginGG(), AppEventsConstants.EVENT_PARAM_VALUE_NO)) ? 8 : 0);
                getBinding().clOr.setVisibility((Intrinsics.areEqual(config.isShowLoginFB(), AppEventsConstants.EVENT_PARAM_VALUE_NO) && Intrinsics.areEqual(config.isShowLoginGG(), AppEventsConstants.EVENT_PARAM_VALUE_NO)) ? 8 : 0);
            }
            switch (typeGetConfig.hashCode()) {
                case -1490992501:
                    if (typeGetConfig.equals(MainSDKActivity.TYPE_GET_CONFIG_LOGIN_FACEBOOK)) {
                        callAPILoginFacebook(true);
                        break;
                    }
                    break;
                case -110520190:
                    if (typeGetConfig.equals(MainSDKActivity.TYPE_GET_CONFIG_PLAY_NOW)) {
                        callAPILoginQuickDevice(true);
                        break;
                    }
                    break;
                case 1409280049:
                    if (typeGetConfig.equals(MainSDKActivity.TYPE_GET_CONFIG_INIT)) {
                        callAPIRefreshUser();
                    }
                    break;
                case 1416901438:
                    if (typeGetConfig.equals(MainSDKActivity.TYPE_GET_CONFIG_LOGIN_GOOGLE)) {
                        callAPILoginGoogle(true);
                        break;
                    }
                    break;
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        LoginFbGoogleManagerSDK loginFbGoogleManagerSDK = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R.id.btnAccount;
        if (numValueOf != null && numValueOf.intValue() == i) {
            hideKeyboard();
            getMainSDKActivity().openScreen(ConstantSDK.KeyScreen.keyScreenLoginAccount);
            return;
        }
        int i2 = R.id.btnPlayNow;
        if (numValueOf != null && numValueOf.intValue() == i2) {
            hideKeyboard();
            getMainSDKActivity().getAnalyticsAppManager().setEventClickPlayNow();
            callAPILoginQuickDevice$default(this, false, 1, null);
            return;
        }
        int i3 = R.id.btnLoginFacebook;
        if (numValueOf != null && numValueOf.intValue() == i3) {
            setEnableButtonAction(false);
            hideKeyboard();
            getMainSDKActivity().getAnalyticsAppManager().setEventClickLoginFacebook();
            LoginFbGoogleManagerSDK loginFbGoogleManagerSDK2 = this.loginFbGoogleManager;
            if (loginFbGoogleManagerSDK2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loginFbGoogleManager");
            } else {
                loginFbGoogleManagerSDK = loginFbGoogleManagerSDK2;
            }
            loginFbGoogleManagerSDK.handleLoginFb(getActivity());
            return;
        }
        int i4 = R.id.btnLoginGoogle;
        if (numValueOf != null && numValueOf.intValue() == i4) {
            setEnableButtonAction(false);
            hideKeyboard();
            getMainSDKActivity().getAnalyticsAppManager().setEventClickLoginGoogle();
            LoginFbGoogleManagerSDK loginFbGoogleManagerSDK3 = this.loginFbGoogleManager;
            if (loginFbGoogleManagerSDK3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loginFbGoogleManager");
            } else {
                loginFbGoogleManagerSDK = loginFbGoogleManagerSDK3;
            }
            loginFbGoogleManagerSDK.handleLoginGoogle(getActivity());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        hideKeyboard();
        Job job = this.jobDebugLog;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
