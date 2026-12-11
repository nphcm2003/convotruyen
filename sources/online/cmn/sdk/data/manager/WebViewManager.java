package online.cmn.sdk.data.manager;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.webkit.CookieManager;
import android.webkit.WebView;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import online.cmn.sdk.R;
import online.cmn.sdk.data.model.ConfigModel;
import online.cmn.sdk.data.model.UserModel;
import online.cmn.sdk.ui.SDKManager;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.ConstantSDK;

/* JADX INFO: compiled from: WebViewManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\f\u0010\n\u001a\u00020\u000b*\u0004\u0018\u00010\fJ\f\u0010\n\u001a\u00020\u000b*\u0004\u0018\u00010\rJ\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010J \u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u001b\u001a\u00020\u0010¨\u0006\u001d"}, d2 = {"Lonline/cmn/sdk/data/manager/WebViewManager;", "", "<init>", "()V", "validateWebView", "", "context", "Landroid/content/Context;", "callback", "Lonline/cmn/sdk/data/manager/WebViewManager$WebViewCallBack;", "needShowBanner", "", "Lonline/cmn/sdk/data/model/UserModel;", "Lonline/cmn/sdk/data/model/ConfigModel;", "isSystemWebViewReady", "cleanUrl", "", "url", "cleanTelUrl", "isTelURL", "isEmailURL", "isFb", "isZl", "isSpecialLink", "isPrivateLink", "isPublicLink", "getMergedUrl", "accessToken", "WebViewCallBack", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WebViewManager {
    public static final WebViewManager INSTANCE = new WebViewManager();

    /* JADX INFO: compiled from: WebViewManager.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lonline/cmn/sdk/data/manager/WebViewManager$WebViewCallBack;", "", "onWebViewReady", "", "onWebViewError", "message", "", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface WebViewCallBack {
        void onWebViewError(String message);

        void onWebViewReady();
    }

    private WebViewManager() {
    }

    public final void validateWebView(Context context, WebViewCallBack callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (isSystemWebViewReady(context)) {
            callback.onWebViewReady();
            return;
        }
        String string = context.getString(R.string.web_view_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        callback.onWebViewError(string);
    }

    public final boolean needShowBanner(UserModel userModel) {
        String dataWeb = userModel != null ? userModel.getDataWeb() : null;
        if (dataWeb == null || dataWeb.length() == 0) {
            String linkWeb = userModel != null ? userModel.getLinkWeb() : null;
            if (linkWeb == null || linkWeb.length() == 0) {
                return false;
            }
        }
        return true;
    }

    public final boolean needShowBanner(ConfigModel configModel) {
        String dataWeb = configModel != null ? configModel.getDataWeb() : null;
        if (dataWeb == null || dataWeb.length() == 0) {
            String linkWeb = configModel != null ? configModel.getLinkWeb() : null;
            if (linkWeb == null || linkWeb.length() == 0) {
                return false;
            }
        }
        return true;
    }

    private final boolean isSystemWebViewReady(Context context) {
        if (Build.VERSION.SDK_INT >= 26 && WebView.getCurrentWebViewPackage() != null) {
            return true;
        }
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"com.google.android.webview", "com.android.webview", "com.android.chrome"});
        PackageManager packageManager = context.getPackageManager();
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            try {
                ApplicationInfo applicationInfo = packageManager.getPackageInfo((String) it.next(), 0).applicationInfo;
                Intrinsics.checkNotNull(applicationInfo);
                if (applicationInfo.enabled) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        try {
            CookieManager.getInstance();
            return true;
        } catch (Exception unused2) {
            return false;
        }
    }

    public final String cleanUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return StringsKt.removePrefix(StringsKt.removePrefix(url, (CharSequence) ConstantSDK.KeyUrl.PUBLIC), (CharSequence) ConstantSDK.KeyUrl.PRIVATE);
    }

    public final String cleanTelUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return StringsKt.replace$default(url, "//", "", false, 4, (Object) null);
    }

    public final boolean isTelURL(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return StringsKt.startsWith$default(url, "tel:", false, 2, (Object) null);
    }

    public final boolean isEmailURL(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return StringsKt.startsWith$default(url, "mailto:", false, 2, (Object) null);
    }

    public final boolean isFb(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return StringsKt.startsWith$default(url, ConstantSDK.KeyUrl.FB, false, 2, (Object) null);
    }

    public final boolean isZl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return StringsKt.startsWith$default(url, ConstantSDK.KeyUrl.ZL, false, 2, (Object) null);
    }

    public final boolean isSpecialLink(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return isTelURL(url) || isEmailURL(url) || isFb(url) || isZl(url);
    }

    public final boolean isPrivateLink(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return StringsKt.startsWith$default(url, ConstantSDK.KeyUrl.PRIVATE, false, 2, (Object) null);
    }

    public final boolean isPublicLink(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return StringsKt.startsWith$default(url, ConstantSDK.KeyUrl.PUBLIC, false, 2, (Object) null);
    }

    public static /* synthetic */ String getMergedUrl$default(WebViewManager webViewManager, Context context, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "";
        }
        return webViewManager.getMergedUrl(context, str, str2);
    }

    public final String getMergedUrl(Context context, String url, String accessToken) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        String myDeviceId = AppFuncSDKKt.getMyDeviceId(context);
        String strCleanUrl = cleanUrl(url);
        String string = context.getString(R.string.APP_KEY);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String versionCodeGame = SDKManager.INSTANCE.getVersionCodeGame();
        String versionNameGame = SDKManager.INSTANCE.getVersionNameGame();
        String versionCodeSDK = SDKManager.INSTANCE.getVersionCodeSDK();
        String versionNameSDK = SDKManager.INSTANCE.getVersionNameSDK();
        String packageNameGame = SDKManager.INSTANCE.getPackageNameGame();
        String sessionDataCPCode = SessionManagerSDK.INSTANCE.getInstance().getSessionDataCPCode();
        String string2 = Uri.parse(strCleanUrl).buildUpon().appendQueryParameter("DeviceID", myDeviceId).appendQueryParameter("ClientOS", "android").appendQueryParameter("AppKey", string).appendQueryParameter("VersionCode", versionCodeGame).appendQueryParameter("VersionName", versionNameGame).appendQueryParameter("VersionSDKCode", versionCodeSDK).appendQueryParameter("VersionSDKName", versionNameSDK).appendQueryParameter("BundleId", packageNameGame).appendQueryParameter("CPCode", sessionDataCPCode).appendQueryParameter("ClientIP", AppFuncSDKKt.getLocalIpAddress()).appendQueryParameter("AccessToken", accessToken).build().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }
}
