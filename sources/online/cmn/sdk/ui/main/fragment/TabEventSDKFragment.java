package online.cmn.sdk.ui.main.fragment;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import online.cmn.sdk.data.manager.WebViewManager;
import online.cmn.sdk.data.model.UserModel;
import online.cmn.sdk.databinding.FragmentTabEventSdkBinding;
import online.cmn.sdk.ui.base.BaseFragmentSDK;
import online.cmn.sdk.ui.views.CMNWebView;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.ConstantSDK;

/* JADX INFO: compiled from: TabEventSDKFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001c\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0006\u0010\u0018\u001a\u00020\u0013J\b\u0010\u0019\u001a\u00020\u0013H\u0003J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\u0010\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\u0010\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\u0010\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0006H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010\u000b\u001a\u001c\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006 "}, d2 = {"Lonline/cmn/sdk/ui/main/fragment/TabEventSDKFragment;", "Lonline/cmn/sdk/ui/base/BaseFragmentSDK;", "Lonline/cmn/sdk/databinding/FragmentTabEventSdkBinding;", "<init>", "()V", "urlTab", "", "setBrowser", "browserDefault", "browserPrivate", "browserPublic", "bindingInflater", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "", "getBindingInflater", "()Lkotlin/jvm/functions/Function3;", "initValue", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "init", "initWebView", "onClickOnWebView", "url", "openLinkInApp", "openLinkInBrowser", "openLinkInEventDetail", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TabEventSDKFragment extends BaseFragmentSDK<FragmentTabEventSdkBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String urlTab = "";
    private String setBrowser = AppEventsConstants.EVENT_PARAM_VALUE_NO;
    private String browserDefault = AppEventsConstants.EVENT_PARAM_VALUE_NO;
    private String browserPrivate = "1";
    private String browserPublic = ExifInterface.GPS_MEASUREMENT_2D;

    /* JADX INFO: compiled from: TabEventSDKFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lonline/cmn/sdk/ui/main/fragment/TabEventSDKFragment$Companion;", "", "<init>", "()V", "newInstance", "Lonline/cmn/sdk/ui/main/fragment/TabEventSDKFragment;", "link", "", "setBrowser", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TabEventSDKFragment newInstance(String link, String setBrowser) {
            Intrinsics.checkNotNullParameter(link, "link");
            Intrinsics.checkNotNullParameter(setBrowser, "setBrowser");
            TabEventSDKFragment tabEventSDKFragment = new TabEventSDKFragment();
            Bundle bundle = new Bundle();
            bundle.putString(ConstantSDK.KeyIntent.keyUrl, link);
            bundle.putString(ConstantSDK.KeyIntent.keySetBrowser, setBrowser);
            tabEventSDKFragment.setArguments(bundle);
            return tabEventSDKFragment;
        }
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK
    public Function3<LayoutInflater, ViewGroup, Boolean, FragmentTabEventSdkBinding> getBindingInflater() {
        return TabEventSDKFragment$bindingInflater$1.INSTANCE;
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK
    public void initValue(View view, Bundle savedInstanceState) {
        init();
        initWebView();
    }

    public final void init() {
        Bundle arguments = getArguments();
        this.urlTab = AppFuncSDKKt.checkNull(arguments != null ? arguments.getString(ConstantSDK.KeyIntent.keyUrl) : null);
        Bundle arguments2 = getArguments();
        this.setBrowser = AppFuncSDKKt.checkNull(arguments2 != null ? arguments2.getString(ConstantSDK.KeyIntent.keySetBrowser) : null);
        UserModel user = getMainSDKActivity().getUserManager().getUser();
        Context context = getContext();
        if (context == null || user == null) {
            return;
        }
        getBinding().webView.loadUrl(WebViewManager.INSTANCE.getMergedUrl(context, this.urlTab, user.getAccessToken()));
    }

    private final void initWebView() {
        getBinding().webView.setBackgroundColor(0);
        getBinding().webView.setListener(new CMNWebView.EventLoadCMNWebView() { // from class: online.cmn.sdk.ui.main.fragment.TabEventSDKFragment.initWebView.1
            @Override // online.cmn.sdk.ui.views.CMNWebView.EventLoadCMNWebView
            public void onLoadFinish() {
            }

            @Override // online.cmn.sdk.ui.views.CMNWebView.EventLoadCMNWebView
            public /* bridge */ void onLoadError() {
                CMNWebView.EventLoadCMNWebView.CC.$default$onLoadError(this);
            }

            @Override // online.cmn.sdk.ui.views.CMNWebView.EventLoadCMNWebView
            public /* bridge */ void onPageStarted() {
                CMNWebView.EventLoadCMNWebView.CC.$default$onPageStarted(this);
            }

            @Override // online.cmn.sdk.ui.views.CMNWebView.EventLoadCMNWebView
            public void shouldOverrideUrlLoading(String url) {
                if (url != null) {
                    try {
                        TabEventSDKFragment.this.onClickOnWebView(StringsKt.replace$default(url, "https//", "https://", false, 4, (Object) null));
                    } catch (Exception e) {
                        Log.e(ConstantSDK.LOG_TAG_ERROR, e.getMessage() + " at url: " + url);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onClickOnWebView(String url) {
        try {
            AppFuncSDKKt.logMsg("(TabEvent setBrowser= " + this.setBrowser + ") original url: " + url);
            UserModel user = getMainSDKActivity().getUserManager().getUser();
            Context context = getContext();
            if (context != null && user != null) {
                String mergedUrl = WebViewManager.INSTANCE.getMergedUrl(context, url, user.getAccessToken());
                AppFuncSDKKt.logMsg("(TabEvent) mergedUrl: " + mergedUrl);
                if (!WebViewManager.INSTANCE.isSpecialLink(url)) {
                    if (Intrinsics.areEqual(this.setBrowser, this.browserDefault) && !WebViewManager.INSTANCE.isPublicLink(url)) {
                        openLinkInEventDetail(mergedUrl);
                    } else if (!Intrinsics.areEqual(this.setBrowser, this.browserPrivate) || WebViewManager.INSTANCE.isPublicLink(url)) {
                        openLinkInBrowser(mergedUrl);
                    } else {
                        openLinkInApp(mergedUrl);
                    }
                } else {
                    openLinkInBrowser(WebViewManager.INSTANCE.cleanUrl(url));
                }
            }
        } catch (Exception e) {
            Log.e(ConstantSDK.LOG_TAG_ERROR, "onClickOnWebView: " + e.getMessage());
        }
    }

    private final void openLinkInApp(String url) {
        try {
            getBinding().webView.loadUrl(url);
        } catch (Exception e) {
            Log.e(ConstantSDK.LOG_TAG_ERROR, "openLinkInApp: " + e.getMessage());
        }
    }

    private final void openLinkInBrowser(String url) {
        TabEventSDKFragment tabEventSDKFragment = this;
        if (WebViewManager.INSTANCE.isTelURL(url)) {
            url = WebViewManager.INSTANCE.cleanTelUrl(url);
        }
        AppFuncSDKKt.navigateToUrl(tabEventSDKFragment, url);
    }

    private final void openLinkInEventDetail(String url) {
        getMainSDKActivity().getAnalyticsAppManager().setEventClickEventDetail();
        getMainSDKActivity().navigateToWebView(ConstantSDK.RequestSource.EVENT_DETAIL, url);
    }
}
