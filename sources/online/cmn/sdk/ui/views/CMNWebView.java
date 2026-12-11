package online.cmn.sdk.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.ConstantSDK;

/* JADX INFO: compiled from: CMNWebView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\b\u0010\u0010\u001a\u00020\u000fH\u0007J\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lonline/cmn/sdk/ui/views/CMNWebView;", "Landroid/webkit/WebView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lonline/cmn/sdk/ui/views/CMNWebView$EventLoadCMNWebView;", InAppPurchaseConstants.METHOD_SET_LISTENER, "", "initDefaultSetting", "loadDataWithBaseURL", "data", "", "EventLoadCMNWebView", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CMNWebView extends WebView {
    private EventLoadCMNWebView listener;

    public final void setListener(EventLoadCMNWebView listener) {
        this.listener = listener;
        setWebViewClient(new CMNWebViewClient(this.listener));
    }

    /* JADX INFO: compiled from: CMNWebView.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lonline/cmn/sdk/ui/views/CMNWebView$EventLoadCMNWebView;", "", "onPageStarted", "", "onLoadFinish", "onLoadError", "shouldOverrideUrlLoading", "url", "", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface EventLoadCMNWebView {
        void onLoadError();

        void onLoadFinish();

        void onPageStarted();

        void shouldOverrideUrlLoading(String url);

        /* JADX INFO: renamed from: online.cmn.sdk.ui.views.CMNWebView$EventLoadCMNWebView$-CC, reason: invalid class name */
        /* JADX INFO: compiled from: CMNWebView.kt */
        public final /* synthetic */ class CC {
            public static void $default$onLoadError(EventLoadCMNWebView _this) {
            }

            public static void $default$onLoadFinish(EventLoadCMNWebView _this) {
            }

            public static void $default$onPageStarted(EventLoadCMNWebView _this) {
            }
        }

        /* JADX INFO: compiled from: CMNWebView.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static void onPageStarted(EventLoadCMNWebView eventLoadCMNWebView) {
                CC.$default$onPageStarted(eventLoadCMNWebView);
            }

            @Deprecated
            public static void onLoadFinish(EventLoadCMNWebView eventLoadCMNWebView) {
                CC.$default$onLoadFinish(eventLoadCMNWebView);
            }

            @Deprecated
            public static void onLoadError(EventLoadCMNWebView eventLoadCMNWebView) {
                CC.$default$onLoadError(eventLoadCMNWebView);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CMNWebView(Context context) {
        super(context);
        Intrinsics.checkNotNull(context);
        initDefaultSetting();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CMNWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNull(context);
        initDefaultSetting();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CMNWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNull(context);
        initDefaultSetting();
    }

    public final void initDefaultSetting() {
        try {
            WebSettings settings = getSettings();
            Intrinsics.checkNotNullExpressionValue(settings, "getSettings(...)");
            settings.setJavaScriptEnabled(true);
            settings.setBuiltInZoomControls(false);
            settings.setAllowFileAccess(true);
            settings.setAllowContentAccess(true);
            settings.setDefaultTextEncodingName("utf-8");
            setWebChromeClient(new WebChromeClient());
            setWebViewClient(new CMNWebViewClient(this.listener));
        } catch (Exception e) {
            Log.e(ConstantSDK.LOG_TAG_ERROR, AppFuncSDKKt.checkNull(e.getMessage()));
        }
    }

    public final void loadDataWithBaseURL(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        loadDataWithBaseURL("", String.valueOf(AppFuncSDKKt.stringToHtml(data)), "text/html", "utf-8", "");
    }
}
