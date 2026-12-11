package online.cmn.sdk.ui.main.fragment.main;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.R;
import online.cmn.sdk.data.manager.UserManagerSDK;
import online.cmn.sdk.data.manager.WebViewManager;
import online.cmn.sdk.data.model.ConfigModel;
import online.cmn.sdk.data.model.DataVerifyModel;
import online.cmn.sdk.data.model.UserModel;
import online.cmn.sdk.databinding.FragmentWebViewSdkBinding;
import online.cmn.sdk.ui.base.BaseFragmentSDK;
import online.cmn.sdk.ui.views.CMNWebView;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.ConstantSDK;

/* JADX INFO: compiled from: WebViewSDKFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001c\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0011H\u0002J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\bH\u0002J\"\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u0011H\u0002J\b\u0010\u001e\u001a\u00020\u0011H\u0002J\b\u0010\u001f\u001a\u00020\u0011H\u0002J\b\u0010 \u001a\u00020\u0011H\u0002J\b\u0010!\u001a\u00020\u0011H\u0002J\b\u0010\"\u001a\u00020\u0011H\u0002J\b\u0010#\u001a\u00020\u0011H\u0002J\u001c\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0%2\u0006\u0010&\u001a\u00020'H\u0002J\u001c\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0%2\u0006\u0010&\u001a\u00020'H\u0002J\u001c\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0%2\u0006\u0010&\u001a\u00020'H\u0002J\u001c\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0%2\u0006\u0010&\u001a\u00020'H\u0002J\u0006\u0010+\u001a\u00020\u0011R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006-"}, d2 = {"Lonline/cmn/sdk/ui/main/fragment/main/WebViewSDKFragment;", "Lonline/cmn/sdk/ui/base/BaseFragmentSDK;", "Lonline/cmn/sdk/databinding/FragmentWebViewSdkBinding;", "<init>", "()V", "requestSource", "Lonline/cmn/sdk/ui/main/fragment/main/RequestSource;", "url", "", "bindingInflater", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "", "getBindingInflater", "()Lkotlin/jvm/functions/Function3;", "initValue", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "initWebView", "shouldCloseWebview", "handleUrlRouting", "context", "Landroid/content/Context;", "user", "Lonline/cmn/sdk/data/model/UserModel;", "initListener", "setDataWebView", "closeWebview", "popStack", "sendResult", "clearData", "handleResultAndExit", "getConfig", "Lkotlin/Pair;", "userManager", "Lonline/cmn/sdk/data/manager/UserManagerSDK;", "getUserData", "getVipLink", "getVerifyInfo", "handleBackPressed", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WebViewSDKFragment extends BaseFragmentSDK<FragmentWebViewSdkBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private RequestSource requestSource = RequestSource.EVENT_DETAIL;
    private String url = "";

    /* JADX INFO: compiled from: WebViewSDKFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RequestSource.values().length];
            try {
                iArr[RequestSource.CONFIG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RequestSource.LOGIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RequestSource.REFRESH_USER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RequestSource.REGISTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RequestSource.SYNC_ACCOUNT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RequestSource.VIP_MEMBER_BANNER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[RequestSource.EVENT_DETAIL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[RequestSource.VERIFY_PHONE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[RequestSource.CHECK_VERIFY_OTP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final /* synthetic */ FragmentWebViewSdkBinding access$getBinding(WebViewSDKFragment webViewSDKFragment) {
        return webViewSDKFragment.getBinding();
    }

    /* JADX INFO: compiled from: WebViewSDKFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lonline/cmn/sdk/ui/main/fragment/main/WebViewSDKFragment$Companion;", "", "<init>", "()V", "newInstance", "Lonline/cmn/sdk/ui/main/fragment/main/WebViewSDKFragment;", "requestSource", "", "url", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ WebViewSDKFragment newInstance$default(Companion companion, String str, String str2, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = "";
            }
            return companion.newInstance(str, str2);
        }

        public final WebViewSDKFragment newInstance(String requestSource, String url) {
            Intrinsics.checkNotNullParameter(requestSource, "requestSource");
            Intrinsics.checkNotNullParameter(url, "url");
            WebViewSDKFragment webViewSDKFragment = new WebViewSDKFragment();
            Bundle bundle = new Bundle();
            bundle.putString(ConstantSDK.KeyIntent.keyRequestSource, requestSource);
            bundle.putString(ConstantSDK.KeyIntent.keyUrl, url);
            webViewSDKFragment.setArguments(bundle);
            return webViewSDKFragment;
        }
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK
    public Function3<LayoutInflater, ViewGroup, Boolean, FragmentWebViewSdkBinding> getBindingInflater() {
        return WebViewSDKFragment$bindingInflater$1.INSTANCE;
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK
    public void initValue(View view, Bundle savedInstanceState) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            WebViewManager webViewManager = WebViewManager.INSTANCE;
            String string = arguments.getString(ConstantSDK.KeyIntent.keyUrl);
            if (string == null) {
                string = "";
            }
            this.url = webViewManager.cleanUrl(string);
            RequestSource.Companion companion = RequestSource.INSTANCE;
            String string2 = arguments.getString(ConstantSDK.KeyIntent.keyRequestSource);
            this.requestSource = companion.fromString(string2 != null ? string2 : "");
        }
        if (SetsKt.setOf((Object[]) new RequestSource[]{RequestSource.REFRESH_USER, RequestSource.SYNC_ACCOUNT, RequestSource.REGISTER, RequestSource.LOGIN, RequestSource.CONFIG}).contains(this.requestSource)) {
            getMainSDKActivity().getAnalyticsAppManager().setEventShowBanner();
        }
        initWebView();
        initListener();
        setDataWebView();
    }

    private final void initWebView() {
        getBinding().webView.setBackgroundColor(0);
        getBinding().webView.setListener(new CMNWebView.EventLoadCMNWebView() { // from class: online.cmn.sdk.ui.main.fragment.main.WebViewSDKFragment.initWebView.1
            @Override // online.cmn.sdk.ui.views.CMNWebView.EventLoadCMNWebView
            public /* bridge */ void onPageStarted() {
                CMNWebView.EventLoadCMNWebView.CC.$default$onPageStarted(this);
            }

            @Override // online.cmn.sdk.ui.views.CMNWebView.EventLoadCMNWebView
            public void onLoadFinish() {
                CMNWebView.EventLoadCMNWebView.CC.$default$onLoadFinish(this);
                WebViewSDKFragment.this.hideLoading();
                WebViewSDKFragment.this.getMainSDKActivity().hideShowScreen(true);
            }

            @Override // online.cmn.sdk.ui.views.CMNWebView.EventLoadCMNWebView
            public void onLoadError() {
                CMNWebView.EventLoadCMNWebView.CC.$default$onLoadError(this);
                WebViewSDKFragment.this.getMainSDKActivity().hideShowScreen(false);
                WebViewSDKFragment.access$getBinding(WebViewSDKFragment.this).btnTryAgain.setVisibility(0);
            }

            @Override // online.cmn.sdk.ui.views.CMNWebView.EventLoadCMNWebView
            public void shouldOverrideUrlLoading(String url) {
                try {
                    Context context = WebViewSDKFragment.this.getContext();
                    if (context != null) {
                        WebViewSDKFragment webViewSDKFragment = WebViewSDKFragment.this;
                        if (url != null) {
                            if (webViewSDKFragment.shouldCloseWebview(url)) {
                                webViewSDKFragment.closeWebview();
                            } else {
                                webViewSDKFragment.handleUrlRouting(context, url, webViewSDKFragment.getMainSDKActivity().getUserManager().getUser());
                            }
                        }
                    }
                } catch (Exception e) {
                    Log.e(ConstantSDK.LOG_TAG_ERROR, e.getMessage() + " at url: " + url);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldCloseWebview(String url) {
        return CollectionsKt.listOf((Object[]) new String[]{ConstantSDK.KeyUrl.CLOSE_BANNER, ConstantSDK.KeyUrl.CLOSE}).contains(url);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleUrlRouting(Context context, String url, UserModel user) {
        AppFuncSDKKt.logMsg("(WebView)original url: " + url);
        WebViewManager webViewManager = WebViewManager.INSTANCE;
        String accessToken = user != null ? user.getAccessToken() : null;
        if (accessToken == null) {
            accessToken = "";
        }
        String mergedUrl = webViewManager.getMergedUrl(context, url, accessToken);
        boolean z = WebViewManager.INSTANCE.isSpecialLink(url) || WebViewManager.INSTANCE.isPublicLink(url);
        boolean z2 = this.requestSource == RequestSource.EVENT_DETAIL || this.requestSource == RequestSource.VERIFY_PHONE || this.requestSource == RequestSource.CHECK_VERIFY_OTP;
        boolean zIsPrivateLink = WebViewManager.INSTANCE.isPrivateLink(url);
        if (z2 || (zIsPrivateLink && !z)) {
            getBinding().webView.loadUrl(mergedUrl);
            AppFuncSDKKt.logMsg("(WebView)loadUrl: " + mergedUrl);
            return;
        }
        if (!WebViewManager.INSTANCE.isTelURL(WebViewManager.INSTANCE.cleanTelUrl(url))) {
            url = mergedUrl;
        }
        AppFuncSDKKt.logMsg("(WebView)finalUrl: " + url);
        AppFuncSDKKt.navigateToUrl(this, url);
    }

    private final void initListener() {
        getBinding().imgClose.setOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.ui.main.fragment.main.WebViewSDKFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.closeWebview();
            }
        });
        getBinding().imgClose.setVisibility(this.requestSource == RequestSource.EVENT_DETAIL ? 0 : 8);
        getBinding().btnTryAgain.setOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.ui.main.fragment.main.WebViewSDKFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.setDataWebView();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDataWebView() {
        Pair<String, String> config;
        showLoading();
        getBinding().btnTryAgain.setVisibility(4);
        UserManagerSDK userManager = getMainSDKActivity().getUserManager();
        switch (WhenMappings.$EnumSwitchMapping$0[this.requestSource.ordinal()]) {
            case 1:
                config = getConfig(userManager);
                break;
            case 2:
            case 3:
            case 4:
            case 5:
                config = getUserData(userManager);
                break;
            case 6:
                config = getVipLink(userManager);
                break;
            case 7:
                config = TuplesKt.to("", this.url);
                break;
            case 8:
                config = TuplesKt.to("", this.url);
                break;
            case 9:
                config = getVerifyInfo(userManager);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String strComponent1 = config.component1();
        String strComponent2 = config.component2();
        if (strComponent1.length() > 0) {
            getBinding().webView.loadDataWithBaseURL(strComponent1);
            return;
        }
        if (strComponent2.length() > 0) {
            getBinding().webView.loadUrl(strComponent2);
            AppFuncSDKKt.logMsg("webview loadUrl: " + strComponent2);
            return;
        }
        String string = getString(R.string.there_was_an_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        AppFuncSDKKt.toast$default((Fragment) this, string, false, 2, (Object) null);
        clearData();
        closeWebview();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeWebview() {
        if (this.requestSource.getIsResultRequired()) {
            sendResult();
            popStack();
        } else if (this.requestSource == RequestSource.EVENT_DETAIL) {
            popStack();
        } else {
            getMainSDKActivity().finish();
        }
    }

    private final void popStack() {
        if (isAdded() && getLifecycle().getState().isAtLeast(Lifecycle.State.STARTED)) {
            getParentFragmentManager().popBackStack();
        } else {
            getParentFragmentManager().beginTransaction().remove(this).commitAllowingStateLoss();
        }
    }

    private final void sendResult() {
        String resultAction = this.requestSource.getResultAction();
        if (resultAction == null) {
            resultAction = "";
        }
        Bundle bundle = new Bundle();
        bundle.putString(ConstantSDK.KeyIntent.keyResultAction, resultAction);
        requireActivity().getSupportFragmentManager().setFragmentResult(ConstantSDK.KeyRequestKey.WEBVIEW_RESULT_TO_ACTIVITY, bundle);
        getParentFragmentManager().setFragmentResult(ConstantSDK.KeyRequestKey.WEBVIEW_RESULT_TO_FRAGMENT, bundle);
    }

    private final void clearData() {
        UserManagerSDK userManager = getMainSDKActivity().getUserManager();
        if (WhenMappings.$EnumSwitchMapping$0[this.requestSource.ordinal()] == 1) {
            userManager.clearConfig();
        } else {
            userManager.clearUser();
        }
    }

    private final void handleResultAndExit() {
        String resultAction = this.requestSource.getResultAction();
        if (resultAction == null) {
            resultAction = "";
        }
        Bundle bundle = new Bundle();
        bundle.putString(ConstantSDK.KeyIntent.keyResultAction, resultAction);
        requireActivity().getSupportFragmentManager().setFragmentResult(ConstantSDK.KeyRequestKey.WEBVIEW_RESULT_TO_ACTIVITY, bundle);
        getParentFragmentManager().setFragmentResult(ConstantSDK.KeyRequestKey.WEBVIEW_RESULT_TO_FRAGMENT, bundle);
        getParentFragmentManager().popBackStack();
    }

    private final Pair<String, String> getConfig(UserManagerSDK userManager) {
        String dataWeb;
        String linkWeb;
        ConfigModel config = userManager.getConfig();
        String str = "";
        if (config == null || (dataWeb = config.getDataWeb()) == null) {
            dataWeb = "";
        }
        if (config != null && (linkWeb = config.getLinkWeb()) != null) {
            str = linkWeb;
        }
        return TuplesKt.to(dataWeb, str);
    }

    private final Pair<String, String> getUserData(UserManagerSDK userManager) {
        String dataWeb;
        String linkWeb;
        UserModel user = userManager.getUser();
        String str = "";
        if (user == null || (dataWeb = user.getDataWeb()) == null) {
            dataWeb = "";
        }
        if (user != null && (linkWeb = user.getLinkWeb()) != null) {
            str = linkWeb;
        }
        return TuplesKt.to(dataWeb, str);
    }

    private final Pair<String, String> getVipLink(UserManagerSDK userManager) {
        String vipMemberLink;
        ConfigModel config = userManager.getConfig();
        if (config == null || (vipMemberLink = config.getVipMemberLink()) == null) {
            vipMemberLink = "";
        }
        return TuplesKt.to("", vipMemberLink);
    }

    private final Pair<String, String> getVerifyInfo(UserManagerSDK userManager) {
        String url;
        UserModel user = userManager.getUser();
        if (user != null) {
            WebViewManager webViewManager = WebViewManager.INSTANCE;
            Context applicationContext = getMainSDKActivity().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            DataVerifyModel verifyPhoneData = user.getVerifyPhoneData();
            if (verifyPhoneData == null || (url = verifyPhoneData.getUrl()) == null) {
                url = "";
            }
            return TuplesKt.to("", webViewManager.getMergedUrl(applicationContext, url, user.getAccessToken()));
        }
        return new Pair<>("", "");
    }

    public final void handleBackPressed() {
        if (this.requestSource == RequestSource.EVENT_DETAIL) {
            popStack();
        }
    }
}
