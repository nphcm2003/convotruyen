package online.cmn.sdk.ui.views;

import android.graphics.Bitmap;
import android.os.Build;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CMNWebViewClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0016J&\u0010\u000e\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0016J&\u0010\u0013\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lonline/cmn/sdk/ui/views/CMNWebViewClient;", "Landroid/webkit/WebViewClient;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lonline/cmn/sdk/ui/views/CMNWebView$EventLoadCMNWebView;", "<init>", "(Lonline/cmn/sdk/ui/views/CMNWebView$EventLoadCMNWebView;)V", "shouldOverrideUrlLoading", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/webkit/WebView;", "request", "Landroid/webkit/WebResourceRequest;", "url", "", "onPageStarted", "", "favicon", "Landroid/graphics/Bitmap;", "onPageFinished", "onReceivedError", "error", "Landroid/webkit/WebResourceError;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CMNWebViewClient extends WebViewClient {
    private final CMNWebView.EventLoadCMNWebView listener;

    public CMNWebViewClient(CMNWebView.EventLoadCMNWebView eventLoadCMNWebView) {
        this.listener = eventLoadCMNWebView;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        if (Build.VERSION.SDK_INT >= 24 && request.isRedirect()) {
            return false;
        }
        CMNWebView.EventLoadCMNWebView eventLoadCMNWebView = this.listener;
        if (eventLoadCMNWebView == null) {
            return true;
        }
        eventLoadCMNWebView.shouldOverrideUrlLoading(request.getUrl().toString());
        return true;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        CMNWebView.EventLoadCMNWebView eventLoadCMNWebView = this.listener;
        if (eventLoadCMNWebView == null) {
            return true;
        }
        eventLoadCMNWebView.shouldOverrideUrlLoading(url);
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        super.onPageStarted(view, url, favicon);
        CMNWebView.EventLoadCMNWebView eventLoadCMNWebView = this.listener;
        if (eventLoadCMNWebView != null) {
            eventLoadCMNWebView.onPageStarted();
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        CMNWebView.EventLoadCMNWebView eventLoadCMNWebView = this.listener;
        if (eventLoadCMNWebView != null) {
            eventLoadCMNWebView.onLoadFinish();
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
        CMNWebView.EventLoadCMNWebView eventLoadCMNWebView;
        super.onReceivedError(view, request, error);
        if (request == null || !request.isForMainFrame() || (eventLoadCMNWebView = this.listener) == null) {
            return;
        }
        eventLoadCMNWebView.onLoadError();
    }
}
