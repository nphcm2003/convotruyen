package online.cmn.sdk.ui.main.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.R;
import online.cmn.sdk.data.manager.WebViewManager;
import online.cmn.sdk.data.model.ConfigModel;
import online.cmn.sdk.data.model.EventBusModel;
import online.cmn.sdk.data.model.UserModel;
import online.cmn.sdk.databinding.ActivityBannerSdkBinding;
import online.cmn.sdk.ui.base.BaseActivitySDK;
import online.cmn.sdk.ui.views.CMNWebView;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.ConstantSDK;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: compiled from: BannerSDKActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001c\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0018\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0002J\b\u0010\u0018\u001a\u00020\rH\u0002J\u0012\u0010\u0019\u001a\u00020\r2\b\b\u0002\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\rH\u0002J\b\u0010\u001d\u001a\u00020\rH\u0002J\b\u0010\u001e\u001a\u00020\rH\u0017R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006 "}, d2 = {"Lonline/cmn/sdk/ui/main/activity/BannerSDKActivity;", "Lonline/cmn/sdk/ui/base/BaseActivitySDK;", "Lonline/cmn/sdk/databinding/ActivityBannerSdkBinding;", "<init>", "()V", "dataType", "", "bindingInflater", "Lkotlin/Function1;", "Landroid/view/LayoutInflater;", "getBindingInflater", "()Lkotlin/jvm/functions/Function1;", "initValue", "", "savedInstanceState", "Landroid/os/Bundle;", "intent", "Landroid/content/Intent;", "getErrorMessage", "code", "", "loadBannerView", "data", "link", "clearData", "closeBanner", "isClearData", "", "init", "initWebView", "onBackPressed", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BannerSDKActivity extends BaseActivitySDK<ActivityBannerSdkBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String dataType = "";

    @Override // online.cmn.sdk.ui.base.BaseActivitySDK
    public Function1<LayoutInflater, ActivityBannerSdkBinding> getBindingInflater() {
        return BannerSDKActivity$bindingInflater$1.INSTANCE;
    }

    /* JADX INFO: compiled from: BannerSDKActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lonline/cmn/sdk/ui/main/activity/BannerSDKActivity$Companion;", "", "<init>", "()V", "startBannerSDKActivity", "", "context", "Landroid/content/Context;", "dataType", "", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void startBannerSDKActivity(Context context, String dataType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(dataType, "dataType");
            Intent intent = new Intent(context, (Class<?>) BannerSDKActivity.class);
            intent.putExtra(ConstantSDK.KeyIntent.keyDataType, dataType);
            intent.addFlags(536870912);
            context.startActivity(intent);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x007c A[Catch: Exception -> 0x00a7, TryCatch #0 {Exception -> 0x00a7, blocks: (B:3:0x000b, B:5:0x0013, B:7:0x0019, B:11:0x002d, B:14:0x0036, B:16:0x0040, B:36:0x0090, B:17:0x0049, B:20:0x0052, B:22:0x005c, B:23:0x0061, B:32:0x007c, B:34:0x0086, B:26:0x006a, B:29:0x0073, B:37:0x0094), top: B:42:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086 A[Catch: Exception -> 0x00a7, TryCatch #0 {Exception -> 0x00a7, blocks: (B:3:0x000b, B:5:0x0013, B:7:0x0019, B:11:0x002d, B:14:0x0036, B:16:0x0040, B:36:0x0090, B:17:0x0049, B:20:0x0052, B:22:0x005c, B:23:0x0061, B:32:0x007c, B:34:0x0086, B:26:0x006a, B:29:0x0073, B:37:0x0094), top: B:42:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:35:0x008f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // online.cmn.sdk.ui.base.BaseActivitySDK
    protected void initValue(Bundle savedInstanceState, Intent intent) {
        String linkWeb;
        UserModel user;
        ConfigModel config;
        ConfigModel config2;
        super.initValue(savedInstanceState, intent);
        try {
            init();
            initWebView();
            if (intent != null) {
                if (intent.hasExtra(ConstantSDK.KeyIntent.keyDataType)) {
                    String strValueOf = String.valueOf(intent.getStringExtra(ConstantSDK.KeyIntent.keyDataType));
                    this.dataType = strValueOf;
                    String dataWeb = "";
                    switch (strValueOf.hashCode()) {
                        case -1994294577:
                            if (strValueOf.equals("REFRESH_USER")) {
                                user = getUserManager().getUser();
                                if (user != null) {
                                    dataWeb = user.getDataWeb();
                                    linkWeb = user.getLinkWeb();
                                }
                                break;
                            }
                            linkWeb = "";
                            break;
                        case 72611657:
                            if (strValueOf.equals("LOGIN")) {
                                user = getUserManager().getUser();
                                if (user != null) {
                                    dataWeb = user.getDataWeb();
                                    linkWeb = user.getLinkWeb();
                                }
                                break;
                            }
                            linkWeb = "";
                            break;
                        case 92413603:
                            if (strValueOf.equals("REGISTER")) {
                                user = getUserManager().getUser();
                                if (user != null) {
                                    dataWeb = user.getDataWeb();
                                    linkWeb = user.getLinkWeb();
                                }
                                break;
                            }
                            linkWeb = "";
                            break;
                        case 937824175:
                            if (!strValueOf.equals("VIP_MEMBER_BANNER") || (config = getUserManager().getConfig()) == null) {
                                linkWeb = "";
                            } else {
                                linkWeb = config.getVipMemberLink();
                            }
                            break;
                        case 1993504578:
                            if (!strValueOf.equals("CONFIG") || (config2 = getUserManager().getConfig()) == null) {
                                linkWeb = "";
                            } else {
                                dataWeb = config2.getDataWeb();
                                linkWeb = config2.getLinkWeb();
                            }
                            break;
                        default:
                            linkWeb = "";
                            break;
                    }
                    loadBannerView(dataWeb, linkWeb);
                    return;
                }
                return;
            }
            Log.e(ConstantSDK.LOG_TAG_ERROR, "intent null");
            AppFuncSDKKt.toast$default((Context) this, getErrorMessage(2), false, 2, (Object) null);
            closeBanner$default(this, false, 1, null);
        } catch (Exception e) {
            Log.e(ConstantSDK.LOG_TAG_ERROR, String.valueOf(e.getMessage()));
            AppFuncSDKKt.toast$default((Context) this, getErrorMessage(1), false, 2, (Object) null);
            closeBanner$default(this, false, 1, null);
        }
    }

    private final String getErrorMessage(int code) {
        return getString(R.string.there_was_an_error) + ": " + code;
    }

    private final void loadBannerView(String data, String link) {
        try {
            if (data.length() > 0) {
                getBinding().webView.loadDataWithBaseURL(data);
            } else if (link.length() <= 0) {
                Log.e(ConstantSDK.LOG_TAG_ERROR, "Empty Banner Data");
                closeBanner$default(this, false, 1, null);
            } else {
                getBinding().webView.loadUrl(link);
            }
        } catch (Exception e) {
            Log.e(ConstantSDK.LOG_TAG_ERROR, String.valueOf(e.getMessage()));
            closeBanner$default(this, false, 1, null);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void clearData() {
        String str = this.dataType;
        switch (str.hashCode()) {
            case -1994294577:
                if (!str.equals("REFRESH_USER")) {
                    return;
                }
                break;
            case 72611657:
                if (!str.equals("LOGIN")) {
                    return;
                }
                break;
            case 92413603:
                if (!str.equals("REGISTER")) {
                    return;
                }
                break;
            case 1993504578:
                if (str.equals("CONFIG")) {
                    getUserManager().clearConfig();
                    return;
                }
                return;
            default:
                return;
        }
        getUserManager().clearUser();
    }

    static /* synthetic */ void closeBanner$default(BannerSDKActivity bannerSDKActivity, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        bannerSDKActivity.closeBanner(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void closeBanner(boolean isClearData) {
        if (isClearData) {
            clearData();
        }
        String str = this.dataType;
        switch (str.hashCode()) {
            case -1994294577:
                if (str.equals("REFRESH_USER")) {
                    EventBus.getDefault().post(new EventBusModel(ConstantSDK.TypeEvent.GET_DATA_REFRESH_USER));
                    finish();
                    return;
                }
                break;
            case 72611657:
                if (str.equals("LOGIN")) {
                    EventBus.getDefault().post(new EventBusModel(ConstantSDK.TypeEvent.GET_DATA_LOGIN));
                    finish();
                    return;
                }
                break;
            case 92413603:
                if (str.equals("REGISTER")) {
                    EventBus.getDefault().post(new EventBusModel(ConstantSDK.TypeEvent.GET_DATA_REGISTER));
                    finish();
                    return;
                }
                break;
            case 1993504578:
                if (str.equals("CONFIG")) {
                    EventBus.getDefault().post(new EventBusModel(ConstantSDK.TypeEvent.GET_DATA_CONFIG));
                    finish();
                    return;
                }
                break;
        }
        finish();
    }

    private final void init() {
        getAnalyticsAppManager().setEventShowBanner();
        hideStatusBar();
    }

    private final void initWebView() {
        getBinding().webView.setBackgroundColor(0);
        getBinding().webView.setListener(new CMNWebView.EventLoadCMNWebView() { // from class: online.cmn.sdk.ui.main.activity.BannerSDKActivity.initWebView.1
            @Override // online.cmn.sdk.ui.views.CMNWebView.EventLoadCMNWebView
            public void onLoadFinish() {
            }

            @Override // online.cmn.sdk.ui.views.CMNWebView.EventLoadCMNWebView
            public void onPageStarted() {
            }

            @Override // online.cmn.sdk.ui.views.CMNWebView.EventLoadCMNWebView
            public /* bridge */ void onLoadError() {
                CMNWebView.EventLoadCMNWebView.CC.$default$onLoadError(this);
            }

            @Override // online.cmn.sdk.ui.views.CMNWebView.EventLoadCMNWebView
            public void shouldOverrideUrlLoading(String url) {
                if (url != null) {
                    try {
                        BannerSDKActivity bannerSDKActivity = BannerSDKActivity.this;
                        if (Intrinsics.areEqual(url, ConstantSDK.KeyUrl.CLOSE_BANNER) || Intrinsics.areEqual(url, ConstantSDK.KeyUrl.CLOSE)) {
                            bannerSDKActivity.closeBanner(false);
                        } else {
                            WebViewManager webViewManager = WebViewManager.INSTANCE;
                            Context baseContext = bannerSDKActivity.getBaseContext();
                            Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
                            String mergedUrl$default = WebViewManager.getMergedUrl$default(webViewManager, baseContext, url, null, 4, null);
                            AppFuncSDKKt.navigateToUrl(bannerSDKActivity, mergedUrl$default);
                            AppFuncSDKKt.logMsg("mergeUrl: " + mergedUrl$default);
                        }
                        AppFuncSDKKt.logMsg("urlOriginal: " + url);
                    } catch (Exception e) {
                        Log.e(ConstantSDK.LOG_TAG_ERROR, e.getMessage() + " at url: " + url);
                    }
                }
            }
        });
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        if (Intrinsics.areEqual(this.dataType, "VIP_MEMBER_BANNER")) {
            finish();
        }
    }
}
