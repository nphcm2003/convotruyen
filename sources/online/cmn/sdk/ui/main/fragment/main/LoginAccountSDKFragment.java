package online.cmn.sdk.ui.main.fragment.main;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.Observer;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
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
import online.cmn.sdk.data.manager.SessionManagerSDK;
import online.cmn.sdk.data.manager.WebViewManager;
import online.cmn.sdk.data.model.ConfigModel;
import online.cmn.sdk.data.model.UserModel;
import online.cmn.sdk.data.model.data_api.DataLoginPostAPI;
import online.cmn.sdk.data.network.utils_network.Resource;
import online.cmn.sdk.data.network.utils_network.ResourceKt;
import online.cmn.sdk.data.network.utils_network.ServiceResponse;
import online.cmn.sdk.databinding.FragmentLoginAccountSdkBinding;
import online.cmn.sdk.ui.SDKManager;
import online.cmn.sdk.ui.base.BaseFragmentSDK;
import online.cmn.sdk.ui.main.activity.MainSDKActivity;
import online.cmn.sdk.ui.view_model.user.PostLoginVM;
import online.cmn.sdk.ui.views.ManualCaptchaView;
import online.cmn.sdk.utils.AdjustUtilsSDK;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.ConstantSDK;
import online.cmn.sdk.utils.DateTimeUtilsSDK;
import online.cmn.sdk.utils.HashUtilsSDK;
import online.cmn.sdk.utils.internet.NetworkUtils;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: compiled from: LoginAccountSDKFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0019H\u0002J\b\u0010\u001f\u001a\u00020\u0019H\u0002J\b\u0010 \u001a\u00020\u0019H\u0002J$\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\r2\u0012\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%0$H\u0002J\u0010\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020&H\u0002J\u0012\u0010)\u001a\u00020\u00192\b\b\u0002\u0010*\u001a\u00020\rH\u0002J\b\u0010+\u001a\u00020\u0019H\u0002J\b\u0010,\u001a\u00020\u0019H\u0002J\b\u0010-\u001a\u00020\rH\u0002J\u0010\u0010.\u001a\u00020\u00192\u0006\u0010/\u001a\u00020\rH\u0002J\u001a\u00100\u001a\u00020\u00192\b\u00101\u001a\u0004\u0018\u0001022\b\b\u0002\u00103\u001a\u000204J\u0012\u00105\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u00106\u001a\u00020\u0019H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010\u0012\u001a\u001c\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u00068"}, d2 = {"Lonline/cmn/sdk/ui/main/fragment/main/LoginAccountSDKFragment;", "Lonline/cmn/sdk/ui/base/BaseFragmentSDK;", "Lonline/cmn/sdk/databinding/FragmentLoginAccountSdkBinding;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "postLoginVM", "Lonline/cmn/sdk/ui/view_model/user/PostLoginVM;", "getPostLoginVM", "()Lonline/cmn/sdk/ui/view_model/user/PostLoginVM;", "postLoginVM$delegate", "Lkotlin/Lazy;", "isNeedInputCaptcha", "", "handler", "Landroid/os/Handler;", "jobDebugLog", "Lkotlinx/coroutines/Job;", "bindingInflater", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "getBindingInflater", "()Lkotlin/jvm/functions/Function3;", "initValue", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "initEventClick", "init", "initAPI", "handleResultLogin", "isSuccess", "resource", "Lonline/cmn/sdk/data/network/utils_network/Resource;", "Lonline/cmn/sdk/data/network/utils_network/ServiceResponse;", "Lonline/cmn/sdk/data/model/UserModel;", "onLoginSuccess", "user", "callAPILoginAccount", "isLoadConfig", "setDataLogin", "resetCaptcha", "validate", "setEnableButtonAction", "isEnable", "setConfigApp", "config", "Lonline/cmn/sdk/data/model/ConfigModel;", "typeGetConfig", "", "onClick", "onDestroy", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LoginAccountSDKFragment extends BaseFragmentSDK<FragmentLoginAccountSdkBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Handler handler;
    private boolean isNeedInputCaptcha;
    private Job jobDebugLog;

    /* JADX INFO: renamed from: postLoginVM$delegate, reason: from kotlin metadata */
    private final Lazy postLoginVM;

    public LoginAccountSDKFragment() {
        final LoginAccountSDKFragment loginAccountSDKFragment = this;
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.postLoginVM = LazyKt.lazy(new Function0<PostLoginVM>() { // from class: online.cmn.sdk.ui.main.fragment.main.LoginAccountSDKFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, online.cmn.sdk.ui.view_model.user.PostLoginVM] */
            @Override // kotlin.jvm.functions.Function0
            public final PostLoginVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(loginAccountSDKFragment, Reflection.getOrCreateKotlinClass(PostLoginVM.class), qualifier, b);
            }
        });
        this.handler = new Handler(Looper.getMainLooper());
    }

    private final PostLoginVM getPostLoginVM() {
        return (PostLoginVM) this.postLoginVM.getValue();
    }

    /* JADX INFO: compiled from: LoginAccountSDKFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lonline/cmn/sdk/ui/main/fragment/main/LoginAccountSDKFragment$Companion;", "", "<init>", "()V", "newInstance", "Lonline/cmn/sdk/ui/main/fragment/main/LoginAccountSDKFragment;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LoginAccountSDKFragment newInstance() {
            LoginAccountSDKFragment loginAccountSDKFragment = new LoginAccountSDKFragment();
            loginAccountSDKFragment.setArguments(new Bundle());
            return loginAccountSDKFragment;
        }
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK
    public Function3<LayoutInflater, ViewGroup, Boolean, FragmentLoginAccountSdkBinding> getBindingInflater() {
        return LoginAccountSDKFragment$bindingInflater$1.INSTANCE;
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK
    public void initValue(View view, Bundle savedInstanceState) {
        init();
        initEventClick();
        initAPI();
        ConfigModel config = getMainSDKActivity().getConfig();
        if (config != null) {
            setConfigApp(config, MainSDKActivity.TYPE_GET_CONFIG_INIT);
        }
        getParentFragmentManager().setFragmentResultListener(ConstantSDK.KeyRequestKey.WEBVIEW_RESULT_TO_FRAGMENT, this, new FragmentResultListener() { // from class: online.cmn.sdk.ui.main.fragment.main.LoginAccountSDKFragment$$ExternalSyntheticLambda6
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                LoginAccountSDKFragment.initValue$lambda$1(this.f$0, str, bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initValue$lambda$1(LoginAccountSDKFragment loginAccountSDKFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (Intrinsics.areEqual(bundle.getString(ConstantSDK.KeyIntent.keyResultAction), ConstantSDK.ResultAction.SET_DATA_LOGIN)) {
            loginAccountSDKFragment.setDataLogin();
        }
    }

    private final void initEventClick() {
        LoginAccountSDKFragment loginAccountSDKFragment = this;
        getBinding().btnBackLogin.setOnClickListener(loginAccountSDKFragment);
        getBinding().btnLogin.setOnClickListener(loginAccountSDKFragment);
        getBinding().tvForgotPassword.setOnClickListener(loginAccountSDKFragment);
        getBinding().btnRegister.setOnClickListener(loginAccountSDKFragment);
    }

    private final void init() {
        setEnableButtonAction(getMainSDKActivity().getConfig() != null);
        getMainSDKActivity().getAnalyticsAppManager().setEventShowLogin();
        resetCaptcha();
        getBinding().etUserName.setText(getMainSDKActivity().getUserManager().getUserNameLoginLast());
        Context context = getContext();
        if (context != null) {
            TextInputLayout elPassword = getBinding().elPassword;
            Intrinsics.checkNotNullExpressionValue(elPassword, "elPassword");
            TextInputEditText etPassword = getBinding().etPassword;
            Intrinsics.checkNotNullExpressionValue(etPassword, "etPassword");
            AppFuncSDKKt.handleHideShowPassword(context, elPassword, etPassword);
        }
        final MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(false);
        final MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(false);
        getBinding().btnRegister.setOnLongClickListener(new View.OnLongClickListener() { // from class: online.cmn.sdk.ui.main.fragment.main.LoginAccountSDKFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return LoginAccountSDKFragment.init$lambda$0(MutableStateFlow2, view);
            }
        });
        getBinding().btnLogin.setOnLongClickListener(new View.OnLongClickListener() { // from class: online.cmn.sdk.ui.main.fragment.main.LoginAccountSDKFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return LoginAccountSDKFragment.init$lambda$1(MutableStateFlow, view);
            }
        });
        this.jobDebugLog = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass3(MutableStateFlow, MutableStateFlow2, this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean init$lambda$0(MutableStateFlow mutableStateFlow, View view) {
        mutableStateFlow.setValue(true);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new LoginAccountSDKFragment$init$1$1(mutableStateFlow, null), 3, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean init$lambda$1(MutableStateFlow mutableStateFlow, View view) {
        mutableStateFlow.setValue(true);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new LoginAccountSDKFragment$init$2$1(mutableStateFlow, null), 3, null);
        return true;
    }

    /* JADX INFO: renamed from: online.cmn.sdk.ui.main.fragment.main.LoginAccountSDKFragment$init$3, reason: invalid class name */
    /* JADX INFO: compiled from: LoginAccountSDKFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "online.cmn.sdk.ui.main.fragment.main.LoginAccountSDKFragment$init$3", f = "LoginAccountSDKFragment.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableStateFlow<Boolean> $valueDebugLeft;
        final /* synthetic */ MutableStateFlow<Boolean> $valueDebugRight;
        int label;
        final /* synthetic */ LoginAccountSDKFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(MutableStateFlow<Boolean> mutableStateFlow, MutableStateFlow<Boolean> mutableStateFlow2, LoginAccountSDKFragment loginAccountSDKFragment, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$valueDebugRight = mutableStateFlow;
            this.$valueDebugLeft = mutableStateFlow2;
            this.this$0 = loginAccountSDKFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$valueDebugRight, this.$valueDebugLeft, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: online.cmn.sdk.ui.main.fragment.main.LoginAccountSDKFragment$init$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: LoginAccountSDKFragment.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "r", "l"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "online.cmn.sdk.ui.main.fragment.main.LoginAccountSDKFragment$init$3$1", f = "LoginAccountSDKFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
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
                Flow<Boolean> flow = new Flow<Boolean>() { // from class: online.cmn.sdk.ui.main.fragment.main.LoginAccountSDKFragment$init$3$invokeSuspend$$inlined$filter$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                        Object objCollect = flowCombine.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: online.cmn.sdk.ui.main.fragment.main.LoginAccountSDKFragment$init$3$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, k = 3, mv = {2, 2, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* JADX INFO: renamed from: online.cmn.sdk.ui.main.fragment.main.LoginAccountSDKFragment$init$3$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                        /* JADX INFO: compiled from: Emitters.kt */
                        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                        @DebugMetadata(c = "online.cmn.sdk.ui.main.fragment.main.LoginAccountSDKFragment$init$3$invokeSuspend$$inlined$filter$1$2", f = "LoginAccountSDKFragment.kt", i = {0, 0, 0, 0, 0}, l = {UIDefine.TYPE_WISH_LIST}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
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
                final LoginAccountSDKFragment loginAccountSDKFragment = this.this$0;
                this.label = 1;
                if (flow.collect(new FlowCollector() { // from class: online.cmn.sdk.ui.main.fragment.main.LoginAccountSDKFragment.init.3.3
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        SDKManager.INSTANCE.debugLog(loginAccountSDKFragment.getMainSDKActivity());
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

    private final void initAPI() {
        getPostLoginVM().getResponse().observe(this, new Observer() { // from class: online.cmn.sdk.ui.main.fragment.main.LoginAccountSDKFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LoginAccountSDKFragment.initAPI$lambda$0(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAPI$lambda$0(final LoginAccountSDKFragment loginAccountSDKFragment, Resource resource) {
        switch (resource.getStatus()) {
            case 90:
                AdjustUtilsSDK adjustUtilsSDK = AdjustUtilsSDK.INSTANCE;
                String string = loginAccountSDKFragment.getString(R.string.ADJUST_EVENT_TOKEN_LOGIN_SUCCESS);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                adjustUtilsSDK.adjustTrackEvent(string);
                AnalyticsAppManagerSDK analyticsAppManager = loginAccountSDKFragment.getMainSDKActivity().getAnalyticsAppManager();
                String string2 = loginAccountSDKFragment.getString(R.string.account3);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                analyticsAppManager.setEventLoginSuccess(string2);
                Intrinsics.checkNotNull(resource);
                ResourceKt.getResponse(resource, new Function1() { // from class: online.cmn.sdk.ui.main.fragment.main.LoginAccountSDKFragment$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LoginAccountSDKFragment.initAPI$lambda$0$0(this.f$0, (ServiceResponse) obj);
                    }
                }, new Function0() { // from class: online.cmn.sdk.ui.main.fragment.main.LoginAccountSDKFragment$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                });
                loginAccountSDKFragment.handleResultLogin(true, resource);
                break;
            case 91:
                loginAccountSDKFragment.setEnableButtonAction(false);
                loginAccountSDKFragment.showLoading();
                break;
            case 92:
                AdjustUtilsSDK adjustUtilsSDK2 = AdjustUtilsSDK.INSTANCE;
                String string3 = loginAccountSDKFragment.getString(R.string.ADJUST_EVENT_TOKEN_LOGIN_FAILED);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                adjustUtilsSDK2.adjustTrackEvent(string3);
                AnalyticsAppManagerSDK analyticsAppManager2 = loginAccountSDKFragment.getMainSDKActivity().getAnalyticsAppManager();
                String strCheckNull = AppFuncSDKKt.checkNull(resource.getMessage());
                String string4 = loginAccountSDKFragment.getString(R.string.account3);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                analyticsAppManager2.setEventLoginFailed(strCheckNull, string4);
                int loginFailStatus = loginAccountSDKFragment.getMainSDKActivity().getUserManager().getLoginFailStatus() + 1;
                loginAccountSDKFragment.getMainSDKActivity().getUserManager().storeLoginFailStatus(loginFailStatus);
                if (loginFailStatus >= 5) {
                    loginAccountSDKFragment.isNeedInputCaptcha = true;
                    loginAccountSDKFragment.resetCaptcha();
                } else {
                    loginAccountSDKFragment.isNeedInputCaptcha = false;
                }
                Intrinsics.checkNotNull(resource);
                loginAccountSDKFragment.handleResultLogin(false, resource);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initAPI$lambda$0$0(LoginAccountSDKFragment loginAccountSDKFragment, ServiceResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        loginAccountSDKFragment.getMainSDKActivity().getUserManager().storeLoginPlayNowStatus(false);
        loginAccountSDKFragment.getMainSDKActivity().getUserManager().storeLoginFailStatus(0);
        loginAccountSDKFragment.getMainSDKActivity().getUserManager().storeUser((UserModel) response.getData());
        loginAccountSDKFragment.getMainSDKActivity().getUserManager().storeUserNameLoginLast(((UserModel) response.getData()).getUserName());
        return Unit.INSTANCE;
    }

    private final void handleResultLogin(boolean isSuccess, Resource<ServiceResponse<UserModel>> resource) {
        hideLoading();
        setEnableButtonAction(true);
        if (isSuccess) {
            ResourceKt.getResponse(resource, new Function1() { // from class: online.cmn.sdk.ui.main.fragment.main.LoginAccountSDKFragment$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LoginAccountSDKFragment.handleResultLogin$lambda$0(this.f$0, (ServiceResponse) obj);
                }
            }, new Function0() { // from class: online.cmn.sdk.ui.main.fragment.main.LoginAccountSDKFragment$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LoginAccountSDKFragment.handleResultLogin$lambda$1(this.f$0);
                }
            });
        } else {
            AppFuncSDKKt.toast$default((Fragment) this, AppFuncSDKKt.checkNull(resource.getMessage()), false, 2, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleResultLogin$lambda$0(final LoginAccountSDKFragment loginAccountSDKFragment, final ServiceResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        loginAccountSDKFragment.getMainSDKActivity().getUserManager().storeUser((UserModel) response.getData());
        if (WebViewManager.INSTANCE.needShowBanner((UserModel) response.getData())) {
            MainSDKActivity.navigateToWebView$default(loginAccountSDKFragment.getMainSDKActivity(), "LOGIN", null, 2, null);
            return Unit.INSTANCE;
        }
        if (SDKManager.INSTANCE.isShowPopupLoginSuccess()) {
            FragmentActivity activity = loginAccountSDKFragment.getActivity();
            if (activity == null) {
                return null;
            }
            Handler handler = loginAccountSDKFragment.handler;
            String string = loginAccountSDKFragment.getString(R.string.notification);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = loginAccountSDKFragment.getString(R.string.login_success);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            AppFuncSDKKt.showPopupMessage$default(activity, handler, string, string2, null, true, new Function0() { // from class: online.cmn.sdk.ui.main.fragment.main.LoginAccountSDKFragment$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LoginAccountSDKFragment.handleResultLogin$lambda$0$0(this.f$0, response);
                }
            }, 8, null);
            return Unit.INSTANCE;
        }
        loginAccountSDKFragment.onLoginSuccess((UserModel) response.getData());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleResultLogin$lambda$0$0(LoginAccountSDKFragment loginAccountSDKFragment, ServiceResponse serviceResponse) {
        loginAccountSDKFragment.onLoginSuccess((UserModel) serviceResponse.getData());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleResultLogin$lambda$1(LoginAccountSDKFragment loginAccountSDKFragment) {
        LoginAccountSDKFragment loginAccountSDKFragment2 = loginAccountSDKFragment;
        String string = loginAccountSDKFragment.getString(R.string.there_was_an_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        AppFuncSDKKt.toast$default((Fragment) loginAccountSDKFragment2, string, false, 2, (Object) null);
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

    static /* synthetic */ void callAPILoginAccount$default(LoginAccountSDKFragment loginAccountSDKFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        loginAccountSDKFragment.callAPILoginAccount(z);
    }

    private final void callAPILoginAccount(boolean isLoadConfig) {
        Context context = getContext();
        if (context != null) {
            ConfigModel config = getMainSDKActivity().getConfig();
            if (config == null) {
                if (!isLoadConfig) {
                    getMainSDKActivity().getConfigApp(MainSDKActivity.TYPE_GET_CONFIG_LOGIN_SDK);
                    return;
                }
                String string = getString(R.string.there_was_an_error);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                AppFuncSDKKt.toast$default((Fragment) this, string, false, 2, (Object) null);
                return;
            }
            if (NetworkUtils.INSTANCE.isNetworkConnected(context)) {
                if (this.isNeedInputCaptcha && !getBinding().captchaView.checkCaptcha()) {
                    String string2 = getString(R.string.captcha_fail);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    AppFuncSDKKt.toast$default((Fragment) this, string2, false, 2, (Object) null);
                    getBinding().captchaView.generateCode();
                    return;
                }
                String timeToNumber = DateTimeUtilsSDK.INSTANCE.formatTimeToNumber(new Date());
                String strCheckNull = AppFuncSDKKt.checkNull(HashUtilsSDK.INSTANCE.hashCodeMD5(String.valueOf(getBinding().etPassword.getText())));
                String myDeviceId = AppFuncSDKKt.getMyDeviceId(context);
                String versionCodeGame = SDKManager.INSTANCE.getVersionCodeGame();
                String versionCodeGame2 = SDKManager.INSTANCE.getVersionCodeGame();
                String versionNameGame = SDKManager.INSTANCE.getVersionNameGame();
                String packageNameGame = SDKManager.INSTANCE.getPackageNameGame();
                String str = config.getDomainApi() + "/" + config.getUrlLogin();
                String string3 = getString(R.string.APP_KEY);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                getPostLoginVM().callAPI(new DataLoginPostAPI(versionCodeGame, versionCodeGame2, versionNameGame, packageNameGame, str, string3, myDeviceId, AppFuncSDKKt.checkNull(String.valueOf(getBinding().etUserName.getText())), strCheckNull, AppFuncSDKKt.getLocalIpAddress(), "android", timeToNumber, HashUtilsSDK.INSTANCE.getHashCodeLogin(context, String.valueOf(getBinding().etUserName.getText()), strCheckNull, timeToNumber), SessionManagerSDK.INSTANCE.getInstance().getSessionDataCPCode()));
                return;
            }
            String string4 = getString(R.string.not_connect_internet);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            AppFuncSDKKt.toast$default((Fragment) this, string4, false, 2, (Object) null);
        }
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
                    AppFuncSDKKt.showPopupMessage$default(activity, handler, string, string2, null, true, new Function0() { // from class: online.cmn.sdk.ui.main.fragment.main.LoginAccountSDKFragment$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LoginAccountSDKFragment.setDataLogin$lambda$0$0(this.f$0, user);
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
        String string3 = getString(R.string.there_was_an_error);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        AppFuncSDKKt.toast$default((Fragment) this, string3, false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setDataLogin$lambda$0$0(LoginAccountSDKFragment loginAccountSDKFragment, UserModel userModel) {
        loginAccountSDKFragment.onLoginSuccess(userModel);
        return Unit.INSTANCE;
    }

    private final void resetCaptcha() {
        int i;
        ManualCaptchaView manualCaptchaView = getBinding().captchaView;
        if (this.isNeedInputCaptcha) {
            getBinding().captchaView.generateCode();
            i = 0;
        } else {
            i = 8;
        }
        manualCaptchaView.setVisibility(i);
    }

    private final boolean validate() {
        if (TextUtils.isEmpty(getBinding().etUserName.getText())) {
            getBinding().tvUserNameFail.setText(getString(R.string.please_enter_your_account_name));
            getBinding().tvUserNameFail.setVisibility(0);
            return false;
        }
        getBinding().tvUserNameFail.setVisibility(4);
        if (TextUtils.isEmpty(getBinding().etPassword.getText())) {
            getBinding().tvPasswordFail.setVisibility(0);
            getBinding().tvPasswordFail.setText(getString(R.string.please_enter_password));
            return false;
        }
        getBinding().tvPasswordFail.setVisibility(4);
        Editable text = getBinding().etUserName.getText();
        if ((text != null ? text.length() : 0) < 6) {
            getBinding().tvUserNameFail.setText(getString(R.string.account_name_must_be_more_than_6_characters));
            getBinding().tvUserNameFail.setVisibility(0);
            return false;
        }
        getBinding().tvUserNameFail.setVisibility(4);
        Editable text2 = getBinding().etPassword.getText();
        if ((text2 != null ? text2.length() : 0) < 6) {
            getBinding().tvPasswordFail.setVisibility(0);
            getBinding().tvPasswordFail.setText(getString(R.string.password_must_be_more_than_6_characters));
            return false;
        }
        getBinding().tvPasswordFail.setVisibility(4);
        return true;
    }

    private final void setEnableButtonAction(boolean isEnable) {
        try {
            getBinding().btnLogin.setEnabled(isEnable);
        } catch (Exception e) {
            Log.d("LoginAccountSDKFragment", AppFuncSDKKt.checkNull(e.getMessage()));
        }
    }

    public static /* synthetic */ void setConfigApp$default(LoginAccountSDKFragment loginAccountSDKFragment, ConfigModel configModel, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        loginAccountSDKFragment.setConfigApp(configModel, str);
    }

    public final void setConfigApp(ConfigModel config, String typeGetConfig) {
        Intrinsics.checkNotNullParameter(typeGetConfig, "typeGetConfig");
        setEnableButtonAction(true);
        if (config != null) {
            getMainSDKActivity().getUserManager().storeConfig(config);
            if (Intrinsics.areEqual(typeGetConfig, MainSDKActivity.TYPE_GET_CONFIG_LOGIN_SDK)) {
                callAPILoginAccount(true);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R.id.btnBackLogin;
        if (numValueOf != null && numValueOf.intValue() == i) {
            getMainSDKActivity().closeScreen();
            return;
        }
        int i2 = R.id.tvForgotPassword;
        if (numValueOf != null && numValueOf.intValue() == i2) {
            hideKeyboard();
            getMainSDKActivity().openScreen(ConstantSDK.KeyScreen.keyScreenForgotPassword);
            return;
        }
        int i3 = R.id.btnRegister;
        if (numValueOf != null && numValueOf.intValue() == i3) {
            hideKeyboard();
            getMainSDKActivity().getAnalyticsAppManager().setEventClickRegister();
            getMainSDKActivity().openScreen(ConstantSDK.KeyScreen.keyScreenRegister);
            return;
        }
        int i4 = R.id.btnLogin;
        if (numValueOf != null && numValueOf.intValue() == i4 && validate()) {
            hideKeyboard();
            getMainSDKActivity().getAnalyticsAppManager().setEventClickLoginAccount();
            callAPILoginAccount$default(this, false, 1, null);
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
