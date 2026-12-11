package online.cmn.sdk.ui.base;

import android.app.ActionBar;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.viewbinding.ViewBinding;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.hz.ui.UIHandler;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.R;
import online.cmn.sdk.data.manager.AnalyticsAppManagerSDK;
import online.cmn.sdk.data.manager.UserManagerSDK;
import online.cmn.sdk.data.model.ConfigModel;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.internet.NetworkUtils;

/* JADX INFO: compiled from: BaseActivitySDK.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000{\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u001e\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0004J\u0006\u0010\u001b\u001a\u00020\u0018J\u0006\u0010\u001c\u001a\u00020\u001aJ\u0012\u0010 \u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010\"H\u0014J\u001c\u0010#\u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010%H\u0014J\b\u0010&\u001a\u00020\u0016H\u0016J\b\u0010'\u001a\u00020\u0016H\u0016J\b\u0010(\u001a\u00020\u0016H\u0016J\b\u0010)\u001a\u00020\u0016H\u0004J\b\u0010*\u001a\u00020\u0016H\u0004J\u0012\u0010+\u001a\u00020\u00162\b\u0010,\u001a\u0004\u0018\u00010-H\u0014J\b\u0010.\u001a\u00020\u0016H\u0014J\b\u0010/\u001a\u00020\u0016H\u0014J\b\u00100\u001a\u00020\u0016H\u0014J\b\u00101\u001a\u000202H\u0016J\u0018\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0016J\b\u00109\u001a\u00020\u0016H\u0014J\b\u0010:\u001a\u00020\u0016H\u0014R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00028\u00008DX\u0084\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u0005\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u00000\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001f¨\u0006;"}, d2 = {"Lonline/cmn/sdk/ui/base/BaseActivitySDK;", "VB", "Landroidx/viewbinding/ViewBinding;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "mProgressDialog", "Landroid/app/Dialog;", "_binding", "binding", "getBinding$annotations", "getBinding", "()Landroidx/viewbinding/ViewBinding;", "bindingInflater", "Lkotlin/Function1;", "Landroid/view/LayoutInflater;", "getBindingInflater", "()Lkotlin/jvm/functions/Function1;", "config", "Lonline/cmn/sdk/data/model/ConfigModel;", "getConfig", "setConfig", "", "userManager", "Lonline/cmn/sdk/data/manager/UserManagerSDK;", "analyticsAppManager", "Lonline/cmn/sdk/data/manager/AnalyticsAppManagerSDK;", "getUserManager", "getAnalyticsAppManager", "onBackPressedCallback", "online/cmn/sdk/ui/base/BaseActivitySDK$onBackPressedCallback$1", "Lonline/cmn/sdk/ui/base/BaseActivitySDK$onBackPressedCallback$1;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "initValue", "intent", "Landroid/content/Intent;", "hideStatusBar", "changeStatusBarColor", "resetStatusBarColor", "hideStatusBarModern", "hideStatusBarLegacy", "showKeyboard", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "hideKeyboard", "showLoading", "hideLoading", "isNetworkConnected", "", "makeFragmentName", "", "viewId", "", "id", "", "onBackNavigationRequested", "onDestroy", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseActivitySDK<VB extends ViewBinding> extends AppCompatActivity {
    private ViewBinding _binding;
    private AnalyticsAppManagerSDK analyticsAppManager;
    private ConfigModel config;
    private Dialog mProgressDialog;
    private final BaseActivitySDK$onBackPressedCallback$1 onBackPressedCallback = new OnBackPressedCallback(this) { // from class: online.cmn.sdk.ui.base.BaseActivitySDK$onBackPressedCallback$1
        final /* synthetic */ BaseActivitySDK<VB> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(true);
            this.this$0 = this;
        }

        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            this.this$0.onBackNavigationRequested();
        }
    };
    private UserManagerSDK userManager;

    protected static /* synthetic */ void getBinding$annotations() {
    }

    public abstract Function1<LayoutInflater, VB> getBindingInflater();

    protected void initValue(Bundle savedInstanceState, Intent intent) {
    }

    protected void onBackNavigationRequested() {
    }

    protected final VB getBinding() {
        VB vb = (VB) this._binding;
        Intrinsics.checkNotNull(vb, "null cannot be cast to non-null type VB of online.cmn.sdk.ui.base.BaseActivitySDK");
        return vb;
    }

    public final ConfigModel getConfig() {
        return this.config;
    }

    protected final void setConfig(ConfigModel config) {
        this.config = config;
    }

    public final UserManagerSDK getUserManager() {
        UserManagerSDK userManagerSDK = this.userManager;
        if (userManagerSDK != null) {
            return userManagerSDK;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userManager");
        return null;
    }

    public final AnalyticsAppManagerSDK getAnalyticsAppManager() {
        AnalyticsAppManagerSDK analyticsAppManagerSDK = this.analyticsAppManager;
        if (analyticsAppManagerSDK != null) {
            return analyticsAppManagerSDK;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsAppManager");
        return null;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Function1<LayoutInflater, VB> bindingInflater = getBindingInflater();
        LayoutInflater layoutInflater = getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
        VB vbInvoke = bindingInflater.invoke(layoutInflater);
        this._binding = vbInvoke;
        if (vbInvoke != null) {
            setContentView(vbInvoke.getRoot());
            getOnBackPressedDispatcher().addCallback(this, this.onBackPressedCallback);
            if (Build.VERSION.SDK_INT >= 30) {
                WindowInsetsController insetsController = getWindow().getInsetsController();
                if (insetsController != null) {
                    insetsController.hide(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
                    insetsController.setSystemBarsBehavior(2);
                }
            } else {
                getWindow().getDecorView().setSystemUiVisibility(UIHandler.EVENT_KEY_SHOP_UP_WINDOW);
                ActionBar actionBar = getActionBar();
                if (actionBar != null) {
                    actionBar.hide();
                }
            }
            Context baseContext = getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
            this.userManager = new UserManagerSDK(baseContext);
            Context baseContext2 = getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext2, "getBaseContext(...)");
            Context baseContext3 = getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext3, "getBaseContext(...)");
            this.analyticsAppManager = new AnalyticsAppManagerSDK(baseContext2, AppFuncSDKKt.getMyDeviceId(baseContext3));
            initValue(savedInstanceState, getIntent());
            return;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    public void hideStatusBar() {
        if (Build.VERSION.SDK_INT >= 30) {
            hideStatusBarModern();
        } else {
            hideStatusBarLegacy();
        }
        hideStatusBarModern();
    }

    public void changeStatusBarColor() {
        getWindow().setStatusBarColor(ContextCompat.getColor(this, R.color.colorTop));
    }

    public void resetStatusBarColor() {
        getWindow().setStatusBarColor(0);
    }

    protected final void hideStatusBarModern() {
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(insetsController, "getInsetsController(...)");
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        insetsController.hide(WindowInsetsCompat.Type.statusBars());
    }

    protected final void hideStatusBarLegacy() {
        if (Build.VERSION.SDK_INT < 30) {
            getWindow().getDecorView().setSystemUiVisibility(5124);
            androidx.appcompat.app.ActionBar supportActionBar = getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.hide();
            }
        }
    }

    protected void showKeyboard(View view) {
        if (view != null) {
            view.requestFocus();
        }
        Object systemService = getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).toggleSoftInput(2, 0);
    }

    protected void hideKeyboard() {
        try {
            Object systemService = getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            if (getCurrentFocus() != null) {
                View currentFocus = getCurrentFocus();
                Intrinsics.checkNotNull(currentFocus);
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
        } catch (Exception unused) {
        }
    }

    protected void showLoading() {
        Dialog dialog = this.mProgressDialog;
        if (dialog == null || !dialog.isShowing()) {
            hideLoading();
            if (isFinishing()) {
                return;
            }
            this.mProgressDialog = AppFuncSDKKt.showLoadingDialog(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void hideLoading() {
        Dialog dialog = this.mProgressDialog;
        if (dialog != null) {
            if (dialog.isShowing() && dialog.getWindow() != null && getBinding() != null && !isFinishing()) {
                dialog.cancel();
                dialog.dismiss();
            }
            this.mProgressDialog = null;
        }
    }

    public boolean isNetworkConnected() {
        NetworkUtils networkUtils = NetworkUtils.INSTANCE;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return networkUtils.isNetworkConnected(applicationContext);
    }

    public String makeFragmentName(int viewId, long id) {
        return "android:switcher:" + viewId + ":" + id;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this._binding = null;
    }
}
