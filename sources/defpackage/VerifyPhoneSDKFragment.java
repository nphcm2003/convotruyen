package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.Observer;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.Date;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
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
import online.cmn.sdk.R;
import online.cmn.sdk.data.manager.PhoneVerificationManagerSDK;
import online.cmn.sdk.data.manager.SessionManagerSDK;
import online.cmn.sdk.data.manager.WebViewManager;
import online.cmn.sdk.data.model.ConfigModel;
import online.cmn.sdk.data.model.DataVerifyModel;
import online.cmn.sdk.data.model.UserModel;
import online.cmn.sdk.data.model.data_api.DataGetUserByAccessTokenPostAPI;
import online.cmn.sdk.data.network.utils_network.Resource;
import online.cmn.sdk.data.network.utils_network.ResourceKt;
import online.cmn.sdk.data.network.utils_network.ServiceResponse;
import online.cmn.sdk.databinding.FragmentVerifyPhoneSdkBinding;
import online.cmn.sdk.ui.SDKManager;
import online.cmn.sdk.ui.base.BaseFragmentSDK;
import online.cmn.sdk.ui.view_model.user.PostGetUserByAccessTokenVM;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.AppMessage;
import online.cmn.sdk.utils.ConstantSDK;
import online.cmn.sdk.utils.DateTimeUtilsSDK;
import online.cmn.sdk.utils.HashUtilsSDK;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: compiled from: VerifyPhoneSDKFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001c\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0014H\u0002J\b\u0010\u001a\u001a\u00020\u0014H\u0002J\b\u0010\u001b\u001a\u00020\u0014H\u0002J\b\u0010\u001c\u001a\u00020\u0014H\u0002J\b\u0010\u001d\u001a\u00020\u0014H\u0002J\u0018\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010\r\u001a\u001c\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006$"}, d2 = {"LVerifyPhoneSDKFragment;", "Lonline/cmn/sdk/ui/base/BaseFragmentSDK;", "Lonline/cmn/sdk/databinding/FragmentVerifyPhoneSdkBinding;", "<init>", "()V", "postGetUserByAccessTokenVM", "Lonline/cmn/sdk/ui/view_model/user/PostGetUserByAccessTokenVM;", "getPostGetUserByAccessTokenVM", "()Lonline/cmn/sdk/ui/view_model/user/PostGetUserByAccessTokenVM;", "postGetUserByAccessTokenVM$delegate", "Lkotlin/Lazy;", "isVerificationRequired", "", "bindingInflater", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "getBindingInflater", "()Lkotlin/jvm/functions/Function3;", "initValue", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "callAPIRefreshUser", "initAPI", "callApiCheckVerifyStatus", "handleShowVerify", "handlePhoneVerification", "showVerify", "user", "Lonline/cmn/sdk/data/model/UserModel;", "verifyPhoneData", "Lonline/cmn/sdk/data/model/DataVerifyModel;", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VerifyPhoneSDKFragment extends BaseFragmentSDK<FragmentVerifyPhoneSdkBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean isVerificationRequired;

    /* JADX INFO: renamed from: postGetUserByAccessTokenVM$delegate, reason: from kotlin metadata */
    private final Lazy postGetUserByAccessTokenVM;

    public VerifyPhoneSDKFragment() {
        final VerifyPhoneSDKFragment verifyPhoneSDKFragment = this;
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.postGetUserByAccessTokenVM = LazyKt.lazy(new Function0<PostGetUserByAccessTokenVM>() { // from class: VerifyPhoneSDKFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, online.cmn.sdk.ui.view_model.user.PostGetUserByAccessTokenVM] */
            @Override // kotlin.jvm.functions.Function0
            public final PostGetUserByAccessTokenVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(verifyPhoneSDKFragment, Reflection.getOrCreateKotlinClass(PostGetUserByAccessTokenVM.class), qualifier, b);
            }
        });
    }

    private final PostGetUserByAccessTokenVM getPostGetUserByAccessTokenVM() {
        return (PostGetUserByAccessTokenVM) this.postGetUserByAccessTokenVM.getValue();
    }

    /* JADX INFO: compiled from: VerifyPhoneSDKFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"LVerifyPhoneSDKFragment$Companion;", "", "<init>", "()V", "newInstance", "LVerifyPhoneSDKFragment;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final VerifyPhoneSDKFragment newInstance() {
            VerifyPhoneSDKFragment verifyPhoneSDKFragment = new VerifyPhoneSDKFragment();
            verifyPhoneSDKFragment.setArguments(new Bundle());
            return verifyPhoneSDKFragment;
        }
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK
    public Function3<LayoutInflater, ViewGroup, Boolean, FragmentVerifyPhoneSdkBinding> getBindingInflater() {
        return VerifyPhoneSDKFragment$bindingInflater$1.INSTANCE;
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK
    public void initValue(View view, Bundle savedInstanceState) {
        getMainSDKActivity().hideShowScreen(false);
        initAPI();
        handlePhoneVerification();
        getParentFragmentManager().setFragmentResultListener(ConstantSDK.KeyRequestKey.WEBVIEW_RESULT_TO_FRAGMENT, this, new FragmentResultListener() { // from class: VerifyPhoneSDKFragment$$ExternalSyntheticLambda3
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                VerifyPhoneSDKFragment.initValue$lambda$0(this.f$0, str, bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initValue$lambda$0(VerifyPhoneSDKFragment verifyPhoneSDKFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (Intrinsics.areEqual(bundle.getString(ConstantSDK.KeyIntent.keyResultAction), ConstantSDK.ResultAction.SET_DATA_VERIFY)) {
            verifyPhoneSDKFragment.getMainSDKActivity().hideShowScreen(false);
            if (verifyPhoneSDKFragment.isVerificationRequired) {
                verifyPhoneSDKFragment.callApiCheckVerifyStatus();
            } else {
                verifyPhoneSDKFragment.getMainSDKActivity().finish();
            }
        }
    }

    private final void callAPIRefreshUser() {
        UserModel user;
        ConfigModel config;
        Context context = getContext();
        if (context == null || (user = getMainSDKActivity().getUserManager().getUser()) == null || (config = getMainSDKActivity().getConfig()) == null) {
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
        getPostGetUserByAccessTokenVM().callAPI(new DataGetUserByAccessTokenPostAPI(versionCodeGame, versionCodeGame2, versionNameGame, packageNameGame, str, string, user.getAccessToken(), myDeviceId, null, AppFuncSDKKt.getLocalIpAddress(), "android", timeToNumber, HashUtilsSDK.INSTANCE.getHashCodeGetUser(context, user.getAccessToken(), timeToNumber), SessionManagerSDK.INSTANCE.getInstance().getSessionDataCPCode(), 256, null));
    }

    private final void initAPI() {
        getPostGetUserByAccessTokenVM().getResponse().observe(this, new Observer() { // from class: VerifyPhoneSDKFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VerifyPhoneSDKFragment.initAPI$lambda$0(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAPI$lambda$0(final VerifyPhoneSDKFragment verifyPhoneSDKFragment, Resource resource) {
        int status = resource.getStatus();
        if (status == 90) {
            Intrinsics.checkNotNull(resource);
            ResourceKt.getResponse(resource, new Function1() { // from class: VerifyPhoneSDKFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VerifyPhoneSDKFragment.initAPI$lambda$0$0(this.f$0, (ServiceResponse) obj);
                }
            }, new Function0() { // from class: VerifyPhoneSDKFragment$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return VerifyPhoneSDKFragment.initAPI$lambda$0$1(this.f$0);
                }
            });
        } else {
            if (status != 92) {
                return;
            }
            Log.e(ConstantSDK.LOG_TAG_ERROR, "message: " + resource.getMessage());
            verifyPhoneSDKFragment.getMainSDKActivity().finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initAPI$lambda$0$0(VerifyPhoneSDKFragment verifyPhoneSDKFragment, ServiceResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        verifyPhoneSDKFragment.getMainSDKActivity().getUserManager().storeUser((UserModel) response.getData());
        verifyPhoneSDKFragment.handlePhoneVerification();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initAPI$lambda$0$1(VerifyPhoneSDKFragment verifyPhoneSDKFragment) {
        Log.e(ConstantSDK.LOG_TAG_ERROR, "user: null");
        verifyPhoneSDKFragment.getMainSDKActivity().finish();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: VerifyPhoneSDKFragment$callApiCheckVerifyStatus$1, reason: invalid class name */
    /* JADX INFO: compiled from: VerifyPhoneSDKFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "VerifyPhoneSDKFragment$callApiCheckVerifyStatus$1", f = "VerifyPhoneSDKFragment.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VerifyPhoneSDKFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PhoneVerificationManagerSDK phoneVerificationManagerSDK = PhoneVerificationManagerSDK.INSTANCE;
                Context applicationContext = VerifyPhoneSDKFragment.this.getMainSDKActivity().getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                this.label = 1;
                obj = phoneVerificationManagerSDK.callAPICheckVerifyStatus(applicationContext, VerifyPhoneSDKFragment.this.getMainSDKActivity(), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) ((Pair) obj).getFirst()).booleanValue()) {
                VerifyPhoneSDKFragment.this.handlePhoneVerification();
            } else {
                VerifyPhoneSDKFragment.this.getMainSDKActivity().finish();
            }
            return Unit.INSTANCE;
        }
    }

    private final void callApiCheckVerifyStatus() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(null), 3, null);
    }

    private final void handleShowVerify() {
        DataVerifyModel verifyPhoneData;
        UserModel user = getMainSDKActivity().getUserManager().getUser();
        if (user == null || (verifyPhoneData = user.getVerifyPhoneData()) == null) {
            return;
        }
        if (verifyPhoneData.isVerify() != 0) {
            showVerify(user, verifyPhoneData);
        } else {
            getMainSDKActivity().finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlePhoneVerification() {
        try {
            UserModel user = getMainSDKActivity().getUserManager().getUser();
            if (user != null) {
                DataVerifyModel verifyPhoneData = user.getVerifyPhoneData();
                if (verifyPhoneData != null) {
                    if (verifyPhoneData.isVerify() != 0) {
                        showVerify(user, verifyPhoneData);
                    } else {
                        getMainSDKActivity().finish();
                    }
                } else {
                    VerifyPhoneSDKFragment verifyPhoneSDKFragment = this;
                    Log.e(ConstantSDK.LOG_TAG, "data verify null");
                    getMainSDKActivity().finish();
                }
            } else {
                VerifyPhoneSDKFragment verifyPhoneSDKFragment2 = this;
                Log.e(ConstantSDK.LOG_TAG_ERROR, "user null");
                getMainSDKActivity().finish();
            }
        } catch (Exception e) {
            Log.e(ConstantSDK.LOG_TAG_ERROR, AppFuncSDKKt.checkNull(e.getMessage()));
            getMainSDKActivity().finish();
        }
    }

    private final void showVerify(UserModel user, final DataVerifyModel verifyPhoneData) {
        String message = verifyPhoneData.getMessage();
        if (message.length() == 0) {
            message = getString(R.string.please_update_phone_number);
            Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
        }
        WebViewManager webViewManager = WebViewManager.INSTANCE;
        Context applicationContext = getMainSDKActivity().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        final String mergedUrl = webViewManager.getMergedUrl(applicationContext, verifyPhoneData.getUrl(), user.getAccessToken());
        AppMessage.ShowMessage showMessage = new AppMessage.ShowMessage(getMainSDKActivity(), null, null, null, null, 30, null);
        String string = getString(R.string.notification);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        showMessage.setTitle(string);
        showMessage.setMessage(message);
        showMessage.setListener(new AppMessage.EventMessage() { // from class: VerifyPhoneSDKFragment$showVerify$1$1
            @Override // online.cmn.sdk.utils.AppMessage.EventMessage
            public /* bridge */ void onClickCancel() {
                AppMessage.EventMessage.CC.$default$onClickCancel(this);
            }

            @Override // online.cmn.sdk.utils.AppMessage.EventMessage
            public void onClickConfirm() {
                AppMessage.EventMessage.CC.$default$onClickConfirm(this);
                this.this$0.isVerificationRequired = verifyPhoneData.isVerify() == 2;
                this.this$0.getMainSDKActivity().navigateToWebView(ConstantSDK.RequestSource.VERIFY_PHONE, mergedUrl);
            }
        });
        showMessage.show();
    }
}
