package online.cmn.sdk.ui.views;

import android.util.Log;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.fragment.app.FragmentActivity;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.net.URLDecoder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import online.cmn.sdk.data.manager.SessionManagerSDK;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.ConstantSDK;

/* JADX INFO: compiled from: MyFragmentView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0003J\b\u0010\u000e\u001a\u00020\rH\u0002J\u0006\u0010\u000f\u001a\u00020\rJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lonline/cmn/sdk/ui/views/MyFragmentView;", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "webView", "Landroid/webkit/WebView;", "layoutLoading", "Landroid/view/View;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lonline/cmn/sdk/ui/views/MyFragmentView$EventLoadMyFragment;", "<init>", "(Landroidx/fragment/app/FragmentActivity;Landroid/webkit/WebView;Landroid/view/View;Lonline/cmn/sdk/ui/views/MyFragmentView$EventLoadMyFragment;)V", "initDefaultSettings", "", "setupWebViewClient", "hideButtonCopy", "loadFragment", "str", "", "EventLoadMyFragment", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyFragmentView {
    private final FragmentActivity activity;
    private final View layoutLoading;
    private final EventLoadMyFragment listener;
    private final WebView webView;

    /* JADX INFO: compiled from: MyFragmentView.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006H&J\b\u0010\u000b\u001a\u00020\u0003H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lonline/cmn/sdk/ui/views/MyFragmentView$EventLoadMyFragment;", "", "onFragmentSetupComplete", "", "onLoadFragment", "str", "", "onFragmentResult", "b", "", "message", "onLoadFragmentError", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface EventLoadMyFragment {
        void onFragmentResult(boolean b, String message);

        void onFragmentSetupComplete();

        void onLoadFragment(String str);

        void onLoadFragmentError();
    }

    public MyFragmentView(FragmentActivity fragmentActivity, WebView webView, View layoutLoading, EventLoadMyFragment listener) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(layoutLoading, "layoutLoading");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.activity = fragmentActivity;
        this.webView = webView;
        this.layoutLoading = layoutLoading;
        this.listener = listener;
        initDefaultSettings();
        setupWebViewClient();
    }

    private final void initDefaultSettings() {
        WebView webView = this.webView;
        WebSettings settings = webView.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "getSettings(...)");
        settings.setJavaScriptEnabled(true);
        settings.setBuiltInZoomControls(false);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        settings.setDefaultTextEncodingName("utf-8");
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setBlockNetworkImage(false);
        settings.setCacheMode(1);
        webView.setWebChromeClient(new WebChromeClient());
    }

    /* JADX INFO: renamed from: online.cmn.sdk.ui.views.MyFragmentView$setupWebViewClient$1, reason: invalid class name */
    /* JADX INFO: compiled from: MyFragmentView.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010\b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\n"}, d2 = {"online/cmn/sdk/ui/views/MyFragmentView$setupWebViewClient$1", "Landroid/webkit/WebViewClient;", "onPageCommitVisible", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/webkit/WebView;", "url", "", "shouldOverrideUrlLoading", "", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass1 extends WebViewClient {
        AnonymousClass1() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageCommitVisible(WebView view, String url) {
            super.onPageCommitVisible(view, url);
            try {
                MyFragmentView.this.listener.onFragmentSetupComplete();
            } catch (Exception e) {
                Log.e(ConstantSDK.LOG_TAG_ERROR, "SetUpFragment: " + e.getMessage());
                MyFragmentView.this.listener.onLoadFragmentError();
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            try {
                if (url == null) {
                    final MyFragmentView myFragmentView = MyFragmentView.this;
                    new Function0() { // from class: online.cmn.sdk.ui.views.MyFragmentView$setupWebViewClient$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MyFragmentView.AnonymousClass1.shouldOverrideUrlLoading$lambda$1(myFragmentView);
                        }
                    };
                } else {
                    MyFragmentView myFragmentView2 = MyFragmentView.this;
                    if (SessionManagerSDK.INSTANCE.getInstance().getSessionIsDebugAPI()) {
                        Log.d(ConstantSDK.LOG_TAG, "onFragmentLoading: " + url);
                    }
                    String strDecode = URLDecoder.decode(url, "UTF-8");
                    Intrinsics.checkNotNull(strDecode);
                    String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(strDecode, ConstantSDK.KeyUrl.CLOSE_ERROR, "", false, 4, (Object) null), ConstantSDK.KeyUrl.CLOSE_SUCCESS, "", false, 4, (Object) null), "?m=", "", false, 4, (Object) null);
                    if (StringsKt.startsWith$default(url, ConstantSDK.KeyUrl.CLOSE_ERROR, false, 2, (Object) null)) {
                        myFragmentView2.listener.onFragmentResult(false, strReplace$default);
                    } else if (StringsKt.startsWith$default(url, ConstantSDK.KeyUrl.CLOSE_SUCCESS, false, 2, (Object) null)) {
                        myFragmentView2.listener.onFragmentResult(true, strReplace$default);
                    } else {
                        myFragmentView2.listener.onLoadFragment(url);
                    }
                }
            } catch (Exception e) {
                Log.e(ConstantSDK.LOG_TAG_ERROR, "loadFragment1: " + e.getMessage());
                try {
                    MyFragmentView.this.listener.onLoadFragmentError();
                    Unit unit = Unit.INSTANCE;
                } catch (Exception e2) {
                    Integer.valueOf(Log.e(ConstantSDK.LOG_TAG_ERROR, "shouldOverrideUrlLoading(onLoadFragmentError): " + e2.getMessage()));
                }
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit shouldOverrideUrlLoading$lambda$1(MyFragmentView myFragmentView) {
            myFragmentView.listener.onLoadFragmentError();
            return Unit.INSTANCE;
        }
    }

    private final void setupWebViewClient() {
        this.webView.setWebViewClient(new AnonymousClass1());
    }

    public final void hideButtonCopy() {
        this.webView.evaluateJavascript("(function() {    let buttons = document.getElementsByTagName('button');   for (let i = 0; i < buttons.length; i++) {       if (buttons[i].innerText.includes('Lưu mã QR')) {           buttons[i].style.display = 'none';           return 'Đã ẩn button';       }   }   return 'Không tìm thấy button';})();", null);
        this.webView.evaluateJavascript("    (function() {\n    let el = document.querySelector('.cancelBackTrans');\n    if (el) {\n        el.style.display = 'none';\n        return 'Đã ẩn nút Hủy giao dịch';\n    }\n    return 'Không tìm thấy nút Hủy giao dịch';\n})();", null);
        this.layoutLoading.setVisibility(4);
    }

    public final void loadFragment(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        try {
            if (StringsKt.startsWith$default(str, "https://", false, 2, (Object) null)) {
                AppFuncSDKKt.loadFragment(this.webView, str);
            } else {
                FragmentActivity fragmentActivity = this.activity;
                if (fragmentActivity != null) {
                    AppFuncSDKKt.navigateToUrl(fragmentActivity, str);
                }
            }
        } catch (Exception e) {
            Log.e(ConstantSDK.LOG_TAG_ERROR, "loadFragment2: " + e.getMessage());
            this.listener.onLoadFragmentError();
        }
    }
}
