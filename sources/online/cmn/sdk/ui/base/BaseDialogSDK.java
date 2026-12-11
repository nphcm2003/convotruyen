package online.cmn.sdk.ui.base;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewbinding.ViewBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.internet.NetworkUtils;

/* JADX INFO: compiled from: BaseDialogSDK.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020\u001e2\b\u0010%\u001a\u0004\u0018\u00010\u001f2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u0012\u0010(\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\b\u0010)\u001a\u00020*H\u0016J\b\u0010+\u001a\u00020*H\u0016J\u0010\u0010,\u001a\u00020*2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0012\u0010-\u001a\u00020*2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u0012\u0010.\u001a\u00020*2\b\u0010&\u001a\u0004\u0018\u00010'H&J\b\u0010/\u001a\u00020*H&J\u0012\u00100\u001a\u00020*2\b\u00101\u001a\u0004\u0018\u000102H\u0016J\b\u00103\u001a\u00020*H\u0004J\u0010\u00104\u001a\u00020*2\u0006\u00105\u001a\u00020\nH\u0004J\u0010\u00106\u001a\u00020*2\u0006\u00107\u001a\u00020\u000eH\u0004J\u0010\u00108\u001a\u00020*2\u0006\u00109\u001a\u00020\nH\u0004J\u0010\u0010:\u001a\u00020*2\u0006\u0010;\u001a\u00020\nH\u0004J\b\u0010<\u001a\u00020\nH\u0004J\b\u0010=\u001a\u00020*H\u0004J\b\u0010>\u001a\u00020*H\u0002J\b\u0010?\u001a\u00020*H\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u00028\u00008DX\u0084\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u0005\u001a\u0004\b\u001a\u0010\u001bR,\u0010\u001c\u001a\u001c\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\u001dX¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006@"}, d2 = {"Lonline/cmn/sdk/ui/base/BaseDialogSDK;", "VB", "Landroidx/viewbinding/ViewBinding;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "mDialog", "Landroid/app/Dialog;", "mProgressDialog", "isShowLoadingFirst", "", "isDialogMatchParent", "isTouchOutSideCancelable", "marginDialogValue", "", "styleDialog", "getStyleDialog", "()I", "setStyleDialog", "(I)V", "gravityDialog", "getGravityDialog", "setGravityDialog", "_binding", "binding", "getBinding$annotations", "getBinding", "()Landroidx/viewbinding/ViewBinding;", "bindingInflater", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "getBindingInflater", "()Lkotlin/jvm/functions/Function3;", "onCreateView", "Landroid/view/View;", "inflater", "container", "savedInstanceState", "Landroid/os/Bundle;", "onCreateDialog", "onDestroy", "", "onStart", "setHeightMatchParent", "onActivityCreated", "initValue", "initFirst", "show", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "setFullScreen", "setShowLoadingFirst", "isShow", "setMarginDialog", "margin", "setTouchCancel", "isCancel", "setDialogMatchParent", "isMatchParent", "isNetworkConnected", "hideKeyboard", "showLoading", "hideLoading", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseDialogSDK<VB extends ViewBinding> extends DialogFragment {
    private ViewBinding _binding;
    private boolean isDialogMatchParent;
    private boolean isShowLoadingFirst;
    private Dialog mDialog;
    private Dialog mProgressDialog;
    private int styleDialog;
    private boolean isTouchOutSideCancelable = isCancelable();
    private int marginDialogValue = 30;
    private int gravityDialog = 17;

    protected static /* synthetic */ void getBinding$annotations() {
    }

    public abstract Function3<LayoutInflater, ViewGroup, Boolean, VB> getBindingInflater();

    public abstract void initFirst();

    public abstract void initValue(Bundle savedInstanceState);

    public final int getStyleDialog() {
        return this.styleDialog;
    }

    public final void setStyleDialog(int i) {
        this.styleDialog = i;
    }

    public final int getGravityDialog() {
        return this.gravityDialog;
    }

    public final void setGravityDialog(int i) {
        this.gravityDialog = i;
    }

    protected final VB getBinding() {
        VB vb = (VB) this._binding;
        Intrinsics.checkNotNull(vb, "null cannot be cast to non-null type VB of online.cmn.sdk.ui.base.BaseDialogSDK");
        return vb;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        initFirst();
        VB vbInvoke = getBindingInflater().invoke(inflater, container, false);
        this._binding = vbInvoke;
        if (vbInvoke != null) {
            return vbInvoke.getRoot();
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialog = null;
        if (this.styleDialog != 0) {
            Context context = getContext();
            if (context != null) {
                dialog = new Dialog(context, this.styleDialog);
            }
        } else {
            Context context2 = getContext();
            if (context2 != null) {
                dialog = new Dialog(context2);
            }
        }
        this.mDialog = dialog;
        Intrinsics.checkNotNull(dialog);
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this._binding = null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = this.mDialog;
        Intrinsics.checkNotNull(dialog);
        if (dialog.getWindow() != null) {
            Dialog dialog2 = this.mDialog;
            Intrinsics.checkNotNull(dialog2);
            dialog2.setCanceledOnTouchOutside(this.isTouchOutSideCancelable);
            Dialog dialog3 = this.mDialog;
            Intrinsics.checkNotNull(dialog3);
            dialog3.setCancelable(isCancelable());
            ColorDrawable colorDrawable = new ColorDrawable(0);
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            InsetDrawable insetDrawable = new InsetDrawable((Drawable) colorDrawable, (int) AppFuncSDKKt.dpFromPx(context, this.marginDialogValue));
            Dialog dialog4 = this.mDialog;
            Intrinsics.checkNotNull(dialog4);
            Window window = dialog4.getWindow();
            Intrinsics.checkNotNull(window);
            window.setBackgroundDrawable(insetDrawable);
            Dialog dialog5 = this.mDialog;
            Intrinsics.checkNotNull(dialog5);
            Window window2 = dialog5.getWindow();
            Intrinsics.checkNotNull(window2);
            window2.setSoftInputMode(2);
            setHeightMatchParent(this.isDialogMatchParent);
        }
        if (this.isShowLoadingFirst) {
            showLoading();
        }
    }

    private final void setHeightMatchParent(boolean isDialogMatchParent) {
        Dialog dialog = this.mDialog;
        Intrinsics.checkNotNull(dialog);
        if (dialog.getWindow() != null) {
            Dialog dialog2 = this.mDialog;
            Intrinsics.checkNotNull(dialog2);
            Window window = dialog2.getWindow();
            Intrinsics.checkNotNull(window);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            if (isDialogMatchParent) {
                attributes.height = -1;
            } else {
                attributes.height = -2;
            }
            attributes.gravity = this.gravityDialog;
            Dialog dialog3 = this.mDialog;
            Intrinsics.checkNotNull(dialog3);
            Window window2 = dialog3.getWindow();
            Intrinsics.checkNotNull(window2);
            window2.setAttributes(attributes);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        initValue(savedInstanceState);
    }

    public void show(FragmentManager fragmentManager) {
        if (fragmentManager != null) {
            super.show(fragmentManager, (String) null);
        }
    }

    protected final void setFullScreen() {
        Dialog dialog = getDialog();
        Intrinsics.checkNotNull(dialog);
        dialog.requestWindowFeature(1);
        if (Build.VERSION.SDK_INT >= 30) {
            Dialog dialog2 = getDialog();
            Intrinsics.checkNotNull(dialog2);
            Window window = dialog2.getWindow();
            Intrinsics.checkNotNull(window);
            WindowInsetsController insetsController = window.getInsetsController();
            if (insetsController != null) {
                insetsController.hide(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
                insetsController.setSystemBarsBehavior(2);
                return;
            }
            return;
        }
        Dialog dialog3 = getDialog();
        Intrinsics.checkNotNull(dialog3);
        Window window2 = dialog3.getWindow();
        Intrinsics.checkNotNull(window2);
        window2.setFlags(1024, 1024);
    }

    protected final void setShowLoadingFirst(boolean isShow) {
        this.isShowLoadingFirst = isShow;
    }

    protected final void setMarginDialog(int margin) {
        this.marginDialogValue = margin;
    }

    protected final void setTouchCancel(boolean isCancel) {
        setCancelable(isCancel);
        this.isTouchOutSideCancelable = isCancel;
    }

    protected final void setDialogMatchParent(boolean isMatchParent) {
        this.isDialogMatchParent = isMatchParent;
    }

    protected final void hideKeyboard() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            try {
                Object systemService = activity.getSystemService("input_method");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                InputMethodManager inputMethodManager = (InputMethodManager) systemService;
                if (activity.getCurrentFocus() != null) {
                    View currentFocus = activity.getCurrentFocus();
                    Intrinsics.checkNotNull(currentFocus);
                    inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
                }
            } catch (Exception unused) {
            }
        }
    }

    private final void showLoading() {
        Dialog dialog = this.mProgressDialog;
        if (dialog != null) {
            Intrinsics.checkNotNull(dialog);
            if (dialog.isShowing()) {
                return;
            }
        }
        hideLoading();
        if (isRemoving()) {
            return;
        }
        FragmentActivity activity = getActivity();
        this.mProgressDialog = activity != null ? AppFuncSDKKt.showLoadingDialog(activity) : null;
    }

    private final void hideLoading() {
        Dialog dialog = this.mProgressDialog;
        if (dialog != null) {
            Intrinsics.checkNotNull(dialog);
            if (dialog.isShowing()) {
                Dialog dialog2 = this.mProgressDialog;
                Intrinsics.checkNotNull(dialog2);
                dialog2.cancel();
            }
        }
    }

    protected final boolean isNetworkConnected() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return false;
        }
        NetworkUtils networkUtils = NetworkUtils.INSTANCE;
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return networkUtils.isNetworkConnected(applicationContext);
    }
}
