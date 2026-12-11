package online.cmn.sdk.ui.main.fragment.main;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.R;
import online.cmn.sdk.databinding.FragmentSdkBinding;
import online.cmn.sdk.ui.base.BaseFragmentSDK;
import online.cmn.sdk.ui.views.MyFragmentView;
import online.cmn.sdk.utils.AppMessage;
import online.cmn.sdk.utils.ConstantSDK;

/* JADX INFO: compiled from: SDKFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00014B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u001a\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001e\u001a\u00020\u0018H\u0002J\b\u0010\u001f\u001a\u00020\u0018H\u0003J\b\u0010 \u001a\u00020\u0018H\u0002J$\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u00142\b\b\u0002\u0010#\u001a\u00020\u00142\b\b\u0002\u0010$\u001a\u00020\u000bH\u0002J\u0016\u0010%\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u000bJ\b\u0010&\u001a\u00020\u0018H\u0002J\u0010\u0010'\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u000bH\u0002J\u0010\u0010(\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u000bH\u0002J\b\u0010)\u001a\u00020\u0018H\u0002J\b\u0010*\u001a\u00020\u0018H\u0002J)\u0010+\u001a\u00020\u00182\u0006\u0010,\u001a\u00020\u001a2\u0012\u0010-\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001a0.\"\u00020\u001aH\u0002¢\u0006\u0002\u0010/J\b\u00100\u001a\u000201H\u0002J\b\u00102\u001a\u00020\u0018H\u0016J\u0012\u00103\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR.\u0010\u0010\u001a\u001c\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u00065"}, d2 = {"Lonline/cmn/sdk/ui/main/fragment/main/SDKFragment;", "Lonline/cmn/sdk/ui/base/BaseFragmentSDK;", "Lonline/cmn/sdk/databinding/FragmentSdkBinding;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "handler", "Landroid/os/Handler;", "fragment", "Lonline/cmn/sdk/ui/views/MyFragmentView;", "name", "", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "bindingInflater", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "", "getBindingInflater", "()Lkotlin/jvm/functions/Function3;", "initValue", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "initFragment", "init", "initEventClick", "returnResult", "isSuccess", "callAgain", "message", "handleResultFragment", "onProcessing", "onSuccess", "onFail", "cancelTransaction", "collapsedFragmentView", "updateUI", "visibleView", "goneViews", "", "(Landroid/view/View;[Landroid/view/View;)V", "toYDelta", "", "onDestroyView", "onClick", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SDKFragment extends BaseFragmentSDK<FragmentSdkBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private MyFragmentView fragment;
    private Handler handler = new Handler(Looper.getMainLooper());
    private String name = "";

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initEventClick$lambda$1(View view) {
    }

    public static final /* synthetic */ FragmentSdkBinding access$getBinding(SDKFragment sDKFragment) {
        return sDKFragment.getBinding();
    }

    /* JADX INFO: compiled from: SDKFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lonline/cmn/sdk/ui/main/fragment/main/SDKFragment$Companion;", "", "<init>", "()V", "newInstance", "Lonline/cmn/sdk/ui/main/fragment/main/SDKFragment;", "name", "", "str", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SDKFragment newInstance(String name, String str) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(str, "str");
            SDKFragment sDKFragment = new SDKFragment();
            Bundle bundle = new Bundle();
            bundle.putString(ConstantSDK.KeyIntent.keyName, name);
            bundle.putString(ConstantSDK.KeyIntent.keyStr, str);
            sDKFragment.setArguments(bundle);
            return sDKFragment;
        }
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK
    public Function3<LayoutInflater, ViewGroup, Boolean, FragmentSdkBinding> getBindingInflater() {
        return SDKFragment$bindingInflater$1.INSTANCE;
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK
    public void initValue(View view, Bundle savedInstanceState) {
        initFragment();
        init();
        initEventClick();
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(R.id.layoutFragmentView);
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i = (int) (((double) displayMetrics.widthPixels) * 0.79d);
        int i2 = (int) (((double) displayMetrics.heightPixels) * 0.9d);
        if (getResources().getConfiguration().orientation == 2) {
            layoutParams.width = i;
        }
        layoutParams.height = i2;
        constraintLayout.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: online.cmn.sdk.ui.main.fragment.main.SDKFragment$initFragment$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SDKFragment.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016¨\u0006\f"}, d2 = {"online/cmn/sdk/ui/main/fragment/main/SDKFragment$initFragment$1", "Lonline/cmn/sdk/ui/views/MyFragmentView$EventLoadMyFragment;", "onFragmentSetupComplete", "", "onLoadFragment", "str", "", "onFragmentResult", "b", "", "message", "onLoadFragmentError", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C03271 implements MyFragmentView.EventLoadMyFragment {
        C03271() {
        }

        @Override // online.cmn.sdk.ui.views.MyFragmentView.EventLoadMyFragment
        public void onFragmentSetupComplete() {
            Handler handler = SDKFragment.this.handler;
            final SDKFragment sDKFragment = SDKFragment.this;
            handler.postDelayed(new Runnable() { // from class: online.cmn.sdk.ui.main.fragment.main.SDKFragment$initFragment$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    SDKFragment.C03271.onFragmentSetupComplete$lambda$0(sDKFragment);
                }
            }, 2500L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onFragmentSetupComplete$lambda$0(SDKFragment sDKFragment) {
            FragmentActivity activity;
            FragmentActivity activity2;
            if (!sDKFragment.isAdded() || sDKFragment.isRemoving() || (activity = sDKFragment.getActivity()) == null || activity.isFinishing() || (activity2 = sDKFragment.getActivity()) == null || activity2.isDestroyed()) {
                return;
            }
            MyFragmentView myFragmentView = sDKFragment.fragment;
            if (myFragmentView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragment");
                myFragmentView = null;
            }
            myFragmentView.hideButtonCopy();
        }

        @Override // online.cmn.sdk.ui.views.MyFragmentView.EventLoadMyFragment
        public void onLoadFragment(String str) {
            FragmentActivity activity;
            Intrinsics.checkNotNullParameter(str, "str");
            if (!SDKFragment.this.isAdded() || (activity = SDKFragment.this.getActivity()) == null || activity.isDestroyed()) {
                return;
            }
            MyFragmentView myFragmentView = SDKFragment.this.fragment;
            if (myFragmentView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragment");
                myFragmentView = null;
            }
            myFragmentView.loadFragment(str);
        }

        @Override // online.cmn.sdk.ui.views.MyFragmentView.EventLoadMyFragment
        public void onFragmentResult(boolean b, String message) {
            FragmentActivity activity;
            Intrinsics.checkNotNullParameter(message, "message");
            if (!SDKFragment.this.isAdded() || (activity = SDKFragment.this.getActivity()) == null || activity.isDestroyed()) {
                return;
            }
            SDKFragment.this.handleResultFragment(b, message);
        }

        @Override // online.cmn.sdk.ui.views.MyFragmentView.EventLoadMyFragment
        public void onLoadFragmentError() {
            FragmentActivity activity = SDKFragment.this.getActivity();
            if (!SDKFragment.this.isAdded() || activity == null || activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            try {
                String string = activity.getString(R.string.there_was_an_error);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                SDKFragment.returnResult$default(SDKFragment.this, false, false, string, 2, null);
            } catch (Exception unused) {
                SDKFragment.returnResult$default(SDKFragment.this, false, false, "There was an error", 2, null);
            }
        }
    }

    private final void initFragment() {
        FragmentActivity activity = getActivity();
        WebView fragmentView = getBinding().fragmentView;
        Intrinsics.checkNotNullExpressionValue(fragmentView, "fragmentView");
        LinearLayout layoutLoading = getBinding().layoutLoading;
        Intrinsics.checkNotNullExpressionValue(layoutLoading, "layoutLoading");
        this.fragment = new MyFragmentView(activity, fragmentView, layoutLoading, new C03271());
    }

    private final void init() {
        Bundle arguments = getArguments();
        MyFragmentView myFragmentView = null;
        String string = arguments != null ? arguments.getString(ConstantSDK.KeyIntent.keyStr) : null;
        Bundle arguments2 = getArguments();
        this.name = String.valueOf(arguments2 != null ? arguments2.getString(ConstantSDK.KeyIntent.keyName) : null);
        if (string != null) {
            if (string.length() > 0) {
                MyFragmentView myFragmentView2 = this.fragment;
                if (myFragmentView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fragment");
                } else {
                    myFragmentView = myFragmentView2;
                }
                myFragmentView.loadFragment(string);
                return;
            }
            String string2 = getString(R.string.there_was_an_error);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            returnResult$default(this, false, false, string2, 2, null);
            return;
        }
        new Function0() { // from class: online.cmn.sdk.ui.main.fragment.main.SDKFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SDKFragment.init$lambda$1(this.f$0);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit init$lambda$1(SDKFragment sDKFragment) {
        String string = sDKFragment.getString(R.string.there_was_an_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        returnResult$default(sDKFragment, false, false, string, 2, null);
        return Unit.INSTANCE;
    }

    private final void initEventClick() {
        SDKFragment sDKFragment = this;
        getBinding().imvClose.setOnClickListener(sDKFragment);
        getBinding().btnTryAgain.setOnClickListener(sDKFragment);
        getBinding().layoutClose.setOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.ui.main.fragment.main.SDKFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.cancelTransaction();
            }
        });
        getBinding().layoutFragmentView.setOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.ui.main.fragment.main.SDKFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SDKFragment.initEventClick$lambda$1(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void returnResult$default(SDKFragment sDKFragment, boolean z, boolean z2, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            str = "";
        }
        sDKFragment.returnResult(z, z2, str);
    }

    private final void returnResult(boolean isSuccess, boolean callAgain, String message) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(ConstantSDK.KeyIntent.keyIsSuccess, isSuccess);
        bundle.putBoolean(ConstantSDK.KeyIntent.keyIsCallAgain, callAgain);
        bundle.putString(ConstantSDK.KeyIntent.keyMessage, message);
        getParentFragmentManager().setFragmentResult(ConstantSDK.KeyResult.FRAGMENT_SDK_RESULT, bundle);
    }

    public final void handleResultFragment(boolean isSuccess, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        getBinding().layoutLoading.setVisibility(4);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, toYDelta());
        translateAnimation.setDuration(400L);
        translateAnimation.setFillAfter(true);
        getBinding().layoutFragmentView.startAnimation(translateAnimation);
        translateAnimation.setAnimationListener(new AnonymousClass1(isSuccess, message));
    }

    /* JADX INFO: renamed from: online.cmn.sdk.ui.main.fragment.main.SDKFragment$handleResultFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: SDKFragment.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"online/cmn/sdk/ui/main/fragment/main/SDKFragment$handleResultFragment$1", "Landroid/view/animation/Animation$AnimationListener;", "onAnimationStart", "", "animation", "Landroid/view/animation/Animation;", "onAnimationEnd", "onAnimationRepeat", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass1 implements Animation.AnimationListener {
        final /* synthetic */ boolean $isSuccess;
        final /* synthetic */ String $message;

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        AnonymousClass1(boolean z, String str) {
            this.$isSuccess = z;
            this.$message = str;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            SDKFragment.access$getBinding(SDKFragment.this).fragmentView.setVisibility(4);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            SDKFragment.this.collapsedFragmentView();
            SDKFragment.this.onProcessing();
            Handler handler = SDKFragment.this.handler;
            final boolean z = this.$isSuccess;
            final SDKFragment sDKFragment = SDKFragment.this;
            final String str = this.$message;
            handler.postDelayed(new Runnable() { // from class: online.cmn.sdk.ui.main.fragment.main.SDKFragment$handleResultFragment$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    SDKFragment.AnonymousClass1.onAnimationEnd$lambda$0(z, sDKFragment, str);
                }
            }, 1000L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onAnimationEnd$lambda$0(boolean z, SDKFragment sDKFragment, String str) {
            if (z) {
                sDKFragment.onSuccess(str);
            } else {
                sDKFragment.onFail(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onProcessing() {
        ConstraintLayout layoutResult = getBinding().layoutResult;
        Intrinsics.checkNotNullExpressionValue(layoutResult, "layoutResult");
        WebView fragmentView = getBinding().fragmentView;
        Intrinsics.checkNotNullExpressionValue(fragmentView, "fragmentView");
        ImageView imvClose = getBinding().imvClose;
        Intrinsics.checkNotNullExpressionValue(imvClose, "imvClose");
        LinearLayout layoutLoading = getBinding().layoutLoading;
        Intrinsics.checkNotNullExpressionValue(layoutLoading, "layoutLoading");
        updateUI(layoutResult, fragmentView, imvClose, layoutLoading);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSuccess(final String message) {
        Drawable drawable = getBinding().imvDone.getDrawable();
        Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.AnimatedVectorDrawable");
        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
        LinearLayout layoutSuccess = getBinding().layoutSuccess;
        Intrinsics.checkNotNullExpressionValue(layoutSuccess, "layoutSuccess");
        LinearLayout layoutProcessing = getBinding().layoutProcessing;
        Intrinsics.checkNotNullExpressionValue(layoutProcessing, "layoutProcessing");
        updateUI(layoutSuccess, layoutProcessing);
        animatedVectorDrawable.registerAnimationCallback(new Animatable2.AnimationCallback() { // from class: online.cmn.sdk.ui.main.fragment.main.SDKFragment.onSuccess.1
            @Override // android.graphics.drawable.Animatable2.AnimationCallback
            public void onAnimationEnd(Drawable drawable2) {
                super.onAnimationEnd(drawable2);
                SDKFragment.returnResult$default(SDKFragment.this, true, false, message, 2, null);
            }
        });
        animatedVectorDrawable.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFail(String message) {
        this.name = "";
        LinearLayout layoutFail = getBinding().layoutFail;
        Intrinsics.checkNotNullExpressionValue(layoutFail, "layoutFail");
        WebView fragmentView = getBinding().fragmentView;
        Intrinsics.checkNotNullExpressionValue(fragmentView, "fragmentView");
        LinearLayout layoutProcessing = getBinding().layoutProcessing;
        Intrinsics.checkNotNullExpressionValue(layoutProcessing, "layoutProcessing");
        updateUI(layoutFail, fragmentView, layoutProcessing);
        String str = message;
        if (str.length() > 0) {
            getBinding().tvDescription.setText(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelTransaction() {
        if (!Intrinsics.areEqual(this.name, ConstantSDK.QR_CODE)) {
            String string = getString(R.string.payment_has_been_canceled);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            returnResult$default(this, false, false, string, 2, null);
            return;
        }
        AppMessage.ShowMessageConfirm showMessageConfirm = new AppMessage.ShowMessageConfirm(getPaymentActivity(), null, null, null, null, null, 62, null);
        String string2 = getString(R.string.notification);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        showMessageConfirm.setTitle(string2);
        String string3 = getString(R.string.note_cancel_qr_code);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        showMessageConfirm.setMessage(string3);
        showMessageConfirm.setListener(new AppMessage.EventMessage() { // from class: online.cmn.sdk.ui.main.fragment.main.SDKFragment$cancelTransaction$1$1
            @Override // online.cmn.sdk.utils.AppMessage.EventMessage
            public void onClickCancel() {
                AppMessage.EventMessage.CC.$default$onClickCancel(this);
            }

            @Override // online.cmn.sdk.utils.AppMessage.EventMessage
            public void onClickConfirm() {
                AppMessage.EventMessage.CC.$default$onClickConfirm(this);
                SDKFragment sDKFragment = this.this$0;
                String string4 = sDKFragment.getString(R.string.payment_has_been_canceled);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                SDKFragment.returnResult$default(sDKFragment, false, false, string4, 2, null);
            }
        });
        showMessageConfirm.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void collapsedFragmentView() {
        ConstraintLayout layoutFragmentView = getBinding().layoutFragmentView;
        Intrinsics.checkNotNullExpressionValue(layoutFragmentView, "layoutFragmentView");
        ViewGroup.LayoutParams layoutParams = layoutFragmentView.getLayoutParams();
        layoutParams.height = getResources().getDimensionPixelSize(R.dimen.collapsed_height);
        layoutFragmentView.setLayoutParams(layoutParams);
        layoutFragmentView.requestLayout();
        layoutFragmentView.clearAnimation();
    }

    private final float toYDelta() {
        return getBinding().layoutFragmentView.getHeight() - getResources().getDimensionPixelSize(R.dimen.collapsed_height);
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.handler.removeCallbacksAndMessages(null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R.id.imvClose;
        if (numValueOf != null && numValueOf.intValue() == i) {
            cancelTransaction();
            return;
        }
        int i2 = R.id.btnTryAgain;
        if (numValueOf != null && numValueOf.intValue() == i2) {
            returnResult$default(this, false, true, null, 4, null);
        }
    }

    private final void updateUI(View visibleView, View... goneViews) {
        for (View view : goneViews) {
            view.setVisibility(8);
        }
        visibleView.setVisibility(0);
    }
}
