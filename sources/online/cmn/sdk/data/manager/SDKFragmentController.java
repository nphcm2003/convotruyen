package online.cmn.sdk.data.manager;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.R;
import online.cmn.sdk.data.model.ChargeDirectModel;
import online.cmn.sdk.data.model.TransactionModel;
import online.cmn.sdk.ui.SDKManager;
import online.cmn.sdk.ui.main.fragment.main.MtSDKFragment;
import online.cmn.sdk.ui.main.fragment.main.SDKFragment;
import online.cmn.sdk.utils.AppMessage;
import online.cmn.sdk.utils.ConstantSDK;

/* JADX INFO: compiled from: SDKFragmentController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001'B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0013\u001a\u00020\u0014H\u0002J\u000e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\rJ\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u000fH\u0002J\b\u0010\u0019\u001a\u00020\u0014H\u0002J&\u0010\u001a\u001a\u00020\u00142\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u000f2\b\b\u0002\u0010\u001e\u001a\u00020\u001cH\u0002J\u001a\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u000fH\u0002J\u0010\u0010 \u001a\u00020\u00142\b\u0010!\u001a\u0004\u0018\u00010\"J\u0006\u0010#\u001a\u00020\u0014J\u0006\u0010$\u001a\u00020\u0014J\b\u0010%\u001a\u00020\u0014H\u0002J\u0006\u0010&\u001a\u00020\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lonline/cmn/sdk/data/manager/SDKFragmentController;", "", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "handler", "Landroid/os/Handler;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lonline/cmn/sdk/data/manager/SDKFragmentController$EventFragment;", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;Landroid/os/Handler;Lonline/cmn/sdk/data/manager/SDKFragmentController$EventFragment;)V", "fragmentCurrent", "Landroidx/fragment/app/Fragment;", "dataT", "Lonline/cmn/sdk/data/model/TransactionModel;", "name", "", "str", "am", "", "initFragmentResultListener", "", "setData", "data", "openFragment", "fragment", "updateFragmentCurrent", "handleResult", "isSuccess", "", "message", "callAgain", "sendResult", "handleIntent", "intent", "Landroid/content/Intent;", "closeFragment", "handleBackPressed", "cancelTransaction", "onDestroy", "EventFragment", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SDKFragmentController {
    private final AppCompatActivity activity;
    private long am;
    private TransactionModel dataT;
    private Fragment fragmentCurrent;
    private final Handler handler;
    private final EventFragment listener;
    private String name;
    private String str;

    public SDKFragmentController(AppCompatActivity activity, Handler handler, EventFragment listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.activity = activity;
        this.handler = handler;
        this.listener = listener;
        this.dataT = new TransactionModel((String) null, (String) null, (String) null, (String) null, (ChargeDirectModel) null, 31, (DefaultConstructorMarker) null);
        this.name = "";
        this.str = "";
        activity.getSupportFragmentManager().addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() { // from class: online.cmn.sdk.data.manager.SDKFragmentController$$ExternalSyntheticLambda2
            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            public final void onBackStackChanged() {
                this.f$0.updateFragmentCurrent();
            }
        });
        initFragmentResultListener();
    }

    private final void initFragmentResultListener() {
        this.activity.getSupportFragmentManager().setFragmentResultListener(ConstantSDK.KeyResult.MT_RESULT, this.activity, new FragmentResultListener() { // from class: online.cmn.sdk.data.manager.SDKFragmentController$$ExternalSyntheticLambda3
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                SDKFragmentController.initFragmentResultListener$lambda$0(this.f$0, str, bundle);
            }
        });
        this.activity.getSupportFragmentManager().setFragmentResultListener(ConstantSDK.KeyResult.FRAGMENT_SDK_RESULT, this.activity, new FragmentResultListener() { // from class: online.cmn.sdk.data.manager.SDKFragmentController$$ExternalSyntheticLambda4
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                SDKFragmentController.initFragmentResultListener$lambda$1(this.f$0, str, bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initFragmentResultListener$lambda$0(SDKFragmentController sDKFragmentController, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        boolean z = bundle.getBoolean(ConstantSDK.KeyIntent.keyIsSuccess, false);
        String string = bundle.getString(ConstantSDK.KeyIntent.keyMessage, sDKFragmentController.activity.getString(R.string.there_was_an_error));
        String string2 = bundle.getString(ConstantSDK.KeyIntent.keyName, "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        sDKFragmentController.name = string2;
        String string3 = bundle.getString(ConstantSDK.KeyIntent.keyStr, "");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        sDKFragmentController.str = string3;
        sDKFragmentController.am = bundle.getLong(ConstantSDK.KeyIntent.keyAm);
        sDKFragmentController.closeFragment();
        if (z && sDKFragmentController.str.length() > 0 && sDKFragmentController.name.length() > 0) {
            sDKFragmentController.openFragment(ConstantSDK.KeyScreen.keyFragmentSDK);
        } else {
            Intrinsics.checkNotNull(string);
            handleResult$default(sDKFragmentController, false, string, false, 5, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initFragmentResultListener$lambda$1(SDKFragmentController sDKFragmentController, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        boolean z = bundle.getBoolean(ConstantSDK.KeyIntent.keyIsSuccess, false);
        boolean z2 = bundle.getBoolean(ConstantSDK.KeyIntent.keyIsCallAgain, false);
        String string = bundle.getString(ConstantSDK.KeyIntent.keyMessage, "");
        sDKFragmentController.activity.getSupportFragmentManager().popBackStack();
        Intrinsics.checkNotNull(string);
        sDKFragmentController.handleResult(z, string, z2);
    }

    public final void setData(TransactionModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.dataT = data;
        openFragment(ConstantSDK.KeyScreen.keyMt);
    }

    private final void openFragment(String fragment) {
        this.fragmentCurrent = null;
        if (Intrinsics.areEqual(fragment, ConstantSDK.KeyScreen.keyMt)) {
            this.fragmentCurrent = MtSDKFragment.INSTANCE.newInstance(this.dataT);
        } else if (Intrinsics.areEqual(fragment, ConstantSDK.KeyScreen.keyFragmentSDK)) {
            this.fragmentCurrent = SDKFragment.INSTANCE.newInstance(this.name, this.str);
        }
        Fragment fragment2 = this.fragmentCurrent;
        if (fragment2 != null) {
            AppCompatActivity appCompatActivity = this.activity;
            Map mapEmptyMap = MapsKt.emptyMap();
            FragmentTransaction fragmentTransactionBeginTransaction = appCompatActivity.getSupportFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_up, R.anim.slide_down, R.anim.slide_up, R.anim.slide_down);
            fragmentTransactionBeginTransaction.add(R.id.frmContainer, fragment2, fragment2.getClass().getSimpleName());
            fragmentTransactionBeginTransaction.addToBackStack(fragment2.getClass().getSimpleName());
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                String str = (String) entry.getKey();
                View view = (View) entry.getValue();
                ViewCompat.setTransitionName(view, str);
                fragmentTransactionBeginTransaction.addSharedElement(view, str);
            }
            fragmentTransactionBeginTransaction.commit();
            return;
        }
        String string = this.activity.getString(R.string.unspecified_request);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        handleResult$default(this, false, string, false, 5, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateFragmentCurrent() {
        if (this.activity.getSupportFragmentManager().getBackStackEntryCount() > 0) {
            this.fragmentCurrent = this.activity.getSupportFragmentManager().findFragmentByTag(this.activity.getSupportFragmentManager().getBackStackEntryAt(this.activity.getSupportFragmentManager().getBackStackEntryCount() - 1).getName());
        }
    }

    static /* synthetic */ void handleResult$default(SDKFragmentController sDKFragmentController, boolean z, String str, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            str = "";
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        sDKFragmentController.handleResult(z, str, z2);
    }

    private final void handleResult(final boolean isSuccess, final String message, final boolean callAgain) {
        this.handler.postDelayed(new Runnable() { // from class: online.cmn.sdk.data.manager.SDKFragmentController$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SDKFragmentController.handleResult$lambda$0(isSuccess, this, message, callAgain);
            }
        }, 400L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleResult$lambda$0(boolean z, SDKFragmentController sDKFragmentController, String str, boolean z2) {
        if (z) {
            sDKFragmentController.listener.onSuccess(sDKFragmentController.am);
        } else {
            sDKFragmentController.listener.onFailed(str, z2);
        }
    }

    static /* synthetic */ void sendResult$default(SDKFragmentController sDKFragmentController, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        sDKFragmentController.sendResult(z, str);
    }

    private final void sendResult(final boolean isSuccess, final String message) {
        this.handler.postDelayed(new Runnable() { // from class: online.cmn.sdk.data.manager.SDKFragmentController$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                SDKFragmentController.sendResult$lambda$0(this.f$0, isSuccess, message);
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendResult$lambda$0(SDKFragmentController sDKFragmentController, boolean z, String str) {
        if (sDKFragmentController.activity.getSupportFragmentManager().getBackStackEntryCount() > 0) {
            int backStackEntryCount = sDKFragmentController.activity.getSupportFragmentManager().getBackStackEntryCount();
            for (int i = 0; i < backStackEntryCount; i++) {
                Fragment fragmentFindFragmentByTag = sDKFragmentController.activity.getSupportFragmentManager().findFragmentByTag(sDKFragmentController.activity.getSupportFragmentManager().getBackStackEntryAt(i).getName());
                if (fragmentFindFragmentByTag instanceof SDKFragment) {
                    ((SDKFragment) fragmentFindFragmentByTag).handleResultFragment(z, str);
                }
            }
        }
    }

    public final void handleIntent(Intent intent) {
        Uri data = intent != null ? intent.getData() : null;
        if (data == null || !Intrinsics.areEqual(data.getScheme(), SDKManager.INSTANCE.getPackageNameGame())) {
            return;
        }
        if (Intrinsics.areEqual(data.getHost(), ConstantSDK.KeyResult.HOST_SUCCESS)) {
            sendResult$default(this, true, null, 2, null);
        } else if (Intrinsics.areEqual(data.getHost(), ConstantSDK.KeyResult.HOST_FAIL)) {
            sendResult$default(this, false, null, 2, null);
        }
    }

    public final void closeFragment() {
        if (this.activity.getSupportFragmentManager().getBackStackEntryCount() > 0) {
            this.activity.getSupportFragmentManager().popBackStack();
        }
    }

    public final void handleBackPressed() {
        if (!Intrinsics.areEqual(this.name, ConstantSDK.QR_CODE)) {
            cancelTransaction();
            return;
        }
        AppMessage.ShowMessageConfirm showMessageConfirm = new AppMessage.ShowMessageConfirm(this.activity, null, null, null, null, null, 62, null);
        Activity activity = showMessageConfirm.getActivity();
        Intrinsics.checkNotNull(activity);
        String string = activity.getString(R.string.notification);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        showMessageConfirm.setTitle(string);
        Activity activity2 = showMessageConfirm.getActivity();
        Intrinsics.checkNotNull(activity2);
        String string2 = activity2.getString(R.string.note_cancel_qr_code);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        showMessageConfirm.setMessage(string2);
        showMessageConfirm.setListener(new AppMessage.EventMessage() { // from class: online.cmn.sdk.data.manager.SDKFragmentController$handleBackPressed$1$1
            @Override // online.cmn.sdk.utils.AppMessage.EventMessage
            public void onClickCancel() {
                AppMessage.EventMessage.CC.$default$onClickCancel(this);
            }

            @Override // online.cmn.sdk.utils.AppMessage.EventMessage
            public void onClickConfirm() {
                AppMessage.EventMessage.CC.$default$onClickConfirm(this);
                this.this$0.cancelTransaction();
            }
        });
        showMessageConfirm.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelTransaction() {
        if (this.activity.getSupportFragmentManager().getBackStackEntryCount() > 0) {
            int backStackEntryCount = this.activity.getSupportFragmentManager().getBackStackEntryCount();
            int i = 1;
            if (1 <= backStackEntryCount) {
                while (true) {
                    this.activity.getSupportFragmentManager().popBackStack();
                    if (i == backStackEntryCount) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        String string = this.activity.getString(R.string.payment_has_been_canceled);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        handleResult$default(this, false, string, false, 5, null);
    }

    public final void onDestroy() {
        this.handler.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: compiled from: SDKFragmentController.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lonline/cmn/sdk/data/manager/SDKFragmentController$EventFragment;", "", "onSuccess", "", "amount", "", "onFailed", "message", "", "callAgain", "", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface EventFragment {
        void onFailed(String message, boolean callAgain);

        void onSuccess(long amount);

        /* JADX INFO: renamed from: online.cmn.sdk.data.manager.SDKFragmentController$EventFragment$-CC, reason: invalid class name */
        /* JADX INFO: compiled from: SDKFragmentController.kt */
        public final /* synthetic */ class CC {
            public static /* synthetic */ void onFailed$default(EventFragment eventFragment, String str, boolean z, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onFailed");
                }
                if ((i & 2) != 0) {
                    z = false;
                }
                eventFragment.onFailed(str, z);
            }
        }

        /* JADX INFO: compiled from: SDKFragmentController.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
        }
    }
}
