package online.cmn.sdk.ui.main.fragment.main;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.Arrays;
import java.util.Date;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import online.cmn.sdk.R;
import online.cmn.sdk.data.manager.SessionManagerSDK;
import online.cmn.sdk.data.model.ConfigModel;
import online.cmn.sdk.data.model.data_api.DataForgotPasswordPostAPI;
import online.cmn.sdk.data.network.utils_network.Resource;
import online.cmn.sdk.data.network.utils_network.ResourceKt;
import online.cmn.sdk.data.network.utils_network.ServiceResponseEmpty;
import online.cmn.sdk.databinding.FragmentForgotPasswordSdkBinding;
import online.cmn.sdk.ui.SDKManager;
import online.cmn.sdk.ui.base.BaseFragmentSDK;
import online.cmn.sdk.ui.main.activity.MainSDKActivity;
import online.cmn.sdk.ui.view_model.user.PostForgotPasswordVM;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.DateTimeUtilsSDK;
import online.cmn.sdk.utils.HashUtilsSDK;
import online.cmn.sdk.utils.internet.NetworkUtils;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: compiled from: ForgotPasswordSDKFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001'B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0015H\u0002J\b\u0010\u001b\u001a\u00020\u0015H\u0002J\b\u0010\u001c\u001a\u00020\u0015H\u0002J\b\u0010\u001d\u001a\u00020\u0015H\u0002J\u0012\u0010\u001e\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u001f\u001a\u00020\u0015H\u0002J\b\u0010 \u001a\u00020\u0015H\u0002J\u001a\u0010!\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010$\u001a\u00020%J\b\u0010&\u001a\u00020\u0015H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010\u000e\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006("}, d2 = {"Lonline/cmn/sdk/ui/main/fragment/main/ForgotPasswordSDKFragment;", "Lonline/cmn/sdk/ui/base/BaseFragmentSDK;", "Lonline/cmn/sdk/databinding/FragmentForgotPasswordSdkBinding;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "postForgotPasswordVM", "Lonline/cmn/sdk/ui/view_model/user/PostForgotPasswordVM;", "getPostForgotPasswordVM", "()Lonline/cmn/sdk/ui/view_model/user/PostForgotPasswordVM;", "postForgotPasswordVM$delegate", "Lkotlin/Lazy;", "isForgotPassSuccess", "", "bindingInflater", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "getBindingInflater", "()Lkotlin/jvm/functions/Function3;", "initValue", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "init", "initEventClick", "initTextSupport", "initAPI", "onClick", "handleForgotPasswordSuccess", "callAPIForgotPassword", "setConfigApp", "config", "Lonline/cmn/sdk/data/model/ConfigModel;", "typeGetConfig", "", "onDestroy", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ForgotPasswordSDKFragment extends BaseFragmentSDK<FragmentForgotPasswordSdkBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean isForgotPassSuccess;

    /* JADX INFO: renamed from: postForgotPasswordVM$delegate, reason: from kotlin metadata */
    private final Lazy postForgotPasswordVM;

    public ForgotPasswordSDKFragment() {
        final ForgotPasswordSDKFragment forgotPasswordSDKFragment = this;
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.postForgotPasswordVM = LazyKt.lazy(new Function0<PostForgotPasswordVM>() { // from class: online.cmn.sdk.ui.main.fragment.main.ForgotPasswordSDKFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, online.cmn.sdk.ui.view_model.user.PostForgotPasswordVM] */
            @Override // kotlin.jvm.functions.Function0
            public final PostForgotPasswordVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(forgotPasswordSDKFragment, Reflection.getOrCreateKotlinClass(PostForgotPasswordVM.class), qualifier, b);
            }
        });
    }

    private final PostForgotPasswordVM getPostForgotPasswordVM() {
        return (PostForgotPasswordVM) this.postForgotPasswordVM.getValue();
    }

    /* JADX INFO: compiled from: ForgotPasswordSDKFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lonline/cmn/sdk/ui/main/fragment/main/ForgotPasswordSDKFragment$Companion;", "", "<init>", "()V", "newInstance", "Lonline/cmn/sdk/ui/main/fragment/main/ForgotPasswordSDKFragment;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ForgotPasswordSDKFragment newInstance() {
            ForgotPasswordSDKFragment forgotPasswordSDKFragment = new ForgotPasswordSDKFragment();
            forgotPasswordSDKFragment.setArguments(new Bundle());
            return forgotPasswordSDKFragment;
        }
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK
    public Function3<LayoutInflater, ViewGroup, Boolean, FragmentForgotPasswordSdkBinding> getBindingInflater() {
        return ForgotPasswordSDKFragment$bindingInflater$1.INSTANCE;
    }

    @Override // online.cmn.sdk.ui.base.BaseFragmentSDK
    public void initValue(View view, Bundle savedInstanceState) {
        init();
        initTextSupport();
        initEventClick();
        initAPI();
    }

    private final void init() {
        getMainSDKActivity().getAnalyticsAppManager().setEventShowForgetPass();
    }

    private final void initEventClick() {
        ForgotPasswordSDKFragment forgotPasswordSDKFragment = this;
        getBinding().ivBackForgotPassword.setOnClickListener(forgotPasswordSDKFragment);
        getBinding().btnNextForgotPassword.setOnClickListener(forgotPasswordSDKFragment);
    }

    private final void initTextSupport() {
        final String string = getString(R.string.hotline);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        final String string2 = getString(R.string.mail_support);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string3 = getString(R.string.content_support);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String str = String.format(string3, Arrays.copyOf(new Object[]{string, string2}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String str2 = str;
        int iIndexOf = StringsKt.indexOf((CharSequence) str2, string, 0, false);
        int iIndexOf2 = StringsKt.indexOf((CharSequence) str2, string2, 0, false);
        StringsKt.getLastIndex(str2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str2);
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: online.cmn.sdk.ui.main.fragment.main.ForgotPasswordSDKFragment.initTextSupport.1
            @Override // android.text.style.ClickableSpan
            public void onClick(View textView) {
                Intrinsics.checkNotNullParameter(textView, "textView");
                AppFuncSDKKt.makeCallPhone(ForgotPasswordSDKFragment.this.getMainSDKActivity(), string);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                textPaint.setTypeface(Typeface.DEFAULT_BOLD);
                textPaint.setUnderlineText(true);
            }
        }, iIndexOf, string.length() + iIndexOf, 0);
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: online.cmn.sdk.ui.main.fragment.main.ForgotPasswordSDKFragment.initTextSupport.2
            @Override // android.text.style.ClickableSpan
            public void onClick(View textView) {
                Intrinsics.checkNotNullParameter(textView, "textView");
                AppFuncSDKKt.sendMail(ForgotPasswordSDKFragment.this.getMainSDKActivity(), string2);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                textPaint.setTypeface(Typeface.DEFAULT_BOLD);
                textPaint.setUnderlineText(true);
            }
        }, iIndexOf2, string2.length() + iIndexOf2, 0);
    }

    private final void initAPI() {
        getPostForgotPasswordVM().getResponse().observe(this, new Observer() { // from class: online.cmn.sdk.ui.main.fragment.main.ForgotPasswordSDKFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ForgotPasswordSDKFragment.initAPI$lambda$0(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAPI$lambda$0(final ForgotPasswordSDKFragment forgotPasswordSDKFragment, Resource resource) {
        switch (resource.getStatus()) {
            case 90:
                Intrinsics.checkNotNull(resource);
                ResourceKt.getResponse(resource, new Function1() { // from class: online.cmn.sdk.ui.main.fragment.main.ForgotPasswordSDKFragment$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ForgotPasswordSDKFragment.initAPI$lambda$0$0(this.f$0, (ServiceResponseEmpty) obj);
                    }
                }, new Function0() { // from class: online.cmn.sdk.ui.main.fragment.main.ForgotPasswordSDKFragment$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ForgotPasswordSDKFragment.initAPI$lambda$0$1(this.f$0);
                    }
                });
                forgotPasswordSDKFragment.hideLoading();
                break;
            case 91:
                forgotPasswordSDKFragment.showLoading();
                break;
            case 92:
                forgotPasswordSDKFragment.hideLoading();
                forgotPasswordSDKFragment.getBinding().tvErrorApi.setText(resource.getMessage());
                AppFuncSDKKt.toast$default((Fragment) forgotPasswordSDKFragment, resource.getMessage(), false, 2, (Object) null);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initAPI$lambda$0$0(ForgotPasswordSDKFragment forgotPasswordSDKFragment, ServiceResponseEmpty response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.getCode() == 0) {
            forgotPasswordSDKFragment.handleForgotPasswordSuccess();
        } else {
            forgotPasswordSDKFragment.getBinding().tvErrorApi.setText(response.getMessage());
            AppFuncSDKKt.toast$default((Fragment) forgotPasswordSDKFragment, response.getMessage(), false, 2, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initAPI$lambda$0$1(ForgotPasswordSDKFragment forgotPasswordSDKFragment) {
        ForgotPasswordSDKFragment forgotPasswordSDKFragment2 = forgotPasswordSDKFragment;
        String string = forgotPasswordSDKFragment.getString(R.string.there_was_an_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        AppFuncSDKKt.toast$default((Fragment) forgotPasswordSDKFragment2, string, false, 2, (Object) null);
        return Unit.INSTANCE;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R.id.ivBackForgotPassword;
        if (numValueOf != null && numValueOf.intValue() == i) {
            getMainSDKActivity().closeScreen();
            return;
        }
        int i2 = R.id.btnNextForgotPassword;
        if (numValueOf != null && numValueOf.intValue() == i2) {
            if (this.isForgotPassSuccess) {
                getMainSDKActivity().closeScreen();
            } else if (String.valueOf(getBinding().edtEmailForgotPassword.getText()).length() > 0) {
                hideKeyboard();
                getMainSDKActivity().getAnalyticsAppManager().setEventClickForgetPass();
                callAPIForgotPassword();
            }
        }
    }

    private final void handleForgotPasswordSuccess() {
        this.isForgotPassSuccess = true;
        getBinding().tvSupport.setVisibility(0);
        getBinding().elEmailForgotPassword.setVisibility(8);
        getBinding().tvErrorApi.setText("");
        getBinding().btnNextForgotPassword.setText(getString(R.string.back_to_login));
    }

    private final void callAPIForgotPassword() {
        Object objCallAPI;
        Context context = getContext();
        if (context != null) {
            ConfigModel config = getMainSDKActivity().getUserManager().getConfig();
            if (config != null) {
                if (NetworkUtils.INSTANCE.isNetworkConnected(context)) {
                    showLoading();
                    String timeToNumber = DateTimeUtilsSDK.INSTANCE.formatTimeToNumber(new Date());
                    String myDeviceId = AppFuncSDKKt.getMyDeviceId(context);
                    String versionCodeGame = SDKManager.INSTANCE.getVersionCodeGame();
                    String versionCodeGame2 = SDKManager.INSTANCE.getVersionCodeGame();
                    String versionNameGame = SDKManager.INSTANCE.getVersionNameGame();
                    String packageNameGame = SDKManager.INSTANCE.getPackageNameGame();
                    String str = config.getDomainApi() + "/" + config.getUrlLostPassword();
                    String string = getString(R.string.APP_KEY);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    objCallAPI = getPostForgotPasswordVM().callAPI(new DataForgotPasswordPostAPI(versionCodeGame, versionCodeGame2, versionNameGame, packageNameGame, str, string, myDeviceId, AppFuncSDKKt.checkNull(String.valueOf(getBinding().edtEmailForgotPassword.getText())), AppFuncSDKKt.getLocalIpAddress(), "android", timeToNumber, HashUtilsSDK.INSTANCE.getHashCodeForgotPassword(context, String.valueOf(getBinding().edtEmailForgotPassword.getText()), timeToNumber), SessionManagerSDK.INSTANCE.getInstance().getSessionDataCPCode()));
                } else {
                    String string2 = getString(R.string.not_connect_internet);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    AppFuncSDKKt.toast$default((Fragment) this, string2, false, 2, (Object) null);
                    objCallAPI = Unit.INSTANCE;
                }
                if (objCallAPI != null) {
                    return;
                }
            }
            getMainSDKActivity().getConfigApp(MainSDKActivity.TYPE_GET_CONFIG_FORGOT_PASSWORD);
            Unit unit = Unit.INSTANCE;
        }
    }

    public static /* synthetic */ void setConfigApp$default(ForgotPasswordSDKFragment forgotPasswordSDKFragment, ConfigModel configModel, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        forgotPasswordSDKFragment.setConfigApp(configModel, str);
    }

    public final void setConfigApp(ConfigModel config, String typeGetConfig) {
        Intrinsics.checkNotNullParameter(typeGetConfig, "typeGetConfig");
        if (config == null || !Intrinsics.areEqual(typeGetConfig, MainSDKActivity.TYPE_GET_CONFIG_FORGOT_PASSWORD)) {
            return;
        }
        callAPIForgotPassword();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        hideKeyboard();
        super.onDestroy();
    }
}
