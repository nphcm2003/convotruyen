package online.cmn.sdk.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.onesignal.inAppMessages.internal.InAppMessageContent;
import com.onesignal.inAppMessages.internal.display.impl.WebViewManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyWebView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\b\u0010\u0010\u001a\u00020\u000fH\u0003J\u0010\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0010\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lonline/cmn/sdk/ui/views/MyWebView;", "Landroid/webkit/WebView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lonline/cmn/sdk/ui/views/MyWebView$EventLoadMyWebView;", InAppPurchaseConstants.METHOD_SET_LISTENER, "", "initDefaultSetting", "load", "url", "", "loadDataWithBaseUrl", InAppMessageContent.HTML, "EventLoadMyWebView", "WebAppInterface", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyWebView extends WebView {
    private EventLoadMyWebView listener;

    /* JADX INFO: compiled from: MyWebView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lonline/cmn/sdk/ui/views/MyWebView$EventLoadMyWebView;", "", "onLoadFinish", "", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface EventLoadMyWebView {
        void onLoadFinish();
    }

    public final void setListener(EventLoadMyWebView listener) {
        this.listener = listener;
        setWebViewClient(new MyWebViewClient(this.listener));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyWebView(Context context) {
        super(context);
        Intrinsics.checkNotNull(context);
        initDefaultSetting();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNull(context);
        initDefaultSetting();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNull(context);
        initDefaultSetting();
    }

    private final void initDefaultSetting() {
        WebSettings settings = getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "getSettings(...)");
        settings.setJavaScriptEnabled(true);
        getSettings().setLoadWithOverviewMode(true);
        getSettings().setUseWideViewPort(true);
        setWebChromeClient(new WebChromeClient());
        setWebViewClient(new MyWebViewClient(this.listener));
        requestFocus();
        settings.setLightTouchEnabled(true);
        settings.setGeolocationEnabled(true);
        setSoundEffectsEnabled(true);
        addJavascriptInterface(new WebAppInterface.Callback() { // from class: online.cmn.sdk.ui.views.MyWebView.initDefaultSetting.1
            @Override // online.cmn.sdk.ui.views.MyWebView.WebAppInterface.Callback
            public void heightChange(float height) {
            }
        }, "AndroidFunction");
    }

    public final void load(String url) {
        Intrinsics.checkNotNull(url);
        loadUrl(url);
        Log.e("MyWebView", url);
    }

    public final void loadDataWithBaseUrl(String html) {
        Intrinsics.checkNotNull(html);
        loadDataWithBaseURL("", html, "text/html", "utf-8", "");
    }

    /* JADX INFO: compiled from: MyWebView.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\nB\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lonline/cmn/sdk/ui/views/MyWebView$WebAppInterface;", "", "callback", "Lonline/cmn/sdk/ui/views/MyWebView$WebAppInterface$Callback;", "<init>", "(Lonline/cmn/sdk/ui/views/MyWebView$WebAppInterface$Callback;)V", WebViewManager.EVENT_TYPE_RESIZE, "", ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, "", "Callback", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class WebAppInterface {
        private final Callback callback;

        /* JADX INFO: compiled from: MyWebView.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lonline/cmn/sdk/ui/views/MyWebView$WebAppInterface$Callback;", "", "heightChange", "", ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, "", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public interface Callback {
            void heightChange(float height);
        }

        public WebAppInterface(Callback callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.callback = callback;
        }

        @JavascriptInterface
        public final void resize(float height) {
            this.callback.heightChange(height);
        }
    }
}
