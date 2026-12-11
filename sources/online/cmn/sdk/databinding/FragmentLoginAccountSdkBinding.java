package online.cmn.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import online.cmn.sdk.R;
import online.cmn.sdk.ui.views.ManualCaptchaView;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentLoginAccountSdkBinding implements ViewBinding {
    public final Barrier barrierForgotPassword;
    public final ImageView btnBackLogin;
    public final TextView btnLogin;
    public final TextView btnRegister;
    public final ManualCaptchaView captchaView;
    public final TextInputLayout elPassword;
    public final TextInputLayout elUserName;
    public final TextInputEditText etPassword;
    public final TextInputEditText etUserName;
    public final Guideline guidelineBegin;
    public final Guideline guidelineEnd;
    public final LinearLayout layoutLoginRegister;
    public final ConstraintLayout layoutMain;
    private final NestedScrollView rootView;
    public final NestedScrollView scrollView;
    public final TextView tvForgotPassword;
    public final TextView tvLogin;
    public final TextView tvPasswordFail;
    public final TextView tvUserNameFail;

    private FragmentLoginAccountSdkBinding(NestedScrollView nestedScrollView, Barrier barrier, ImageView imageView, TextView textView, TextView textView2, ManualCaptchaView manualCaptchaView, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, Guideline guideline, Guideline guideline2, LinearLayout linearLayout, ConstraintLayout constraintLayout, NestedScrollView nestedScrollView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.rootView = nestedScrollView;
        this.barrierForgotPassword = barrier;
        this.btnBackLogin = imageView;
        this.btnLogin = textView;
        this.btnRegister = textView2;
        this.captchaView = manualCaptchaView;
        this.elPassword = textInputLayout;
        this.elUserName = textInputLayout2;
        this.etPassword = textInputEditText;
        this.etUserName = textInputEditText2;
        this.guidelineBegin = guideline;
        this.guidelineEnd = guideline2;
        this.layoutLoginRegister = linearLayout;
        this.layoutMain = constraintLayout;
        this.scrollView = nestedScrollView2;
        this.tvForgotPassword = textView3;
        this.tvLogin = textView4;
        this.tvPasswordFail = textView5;
        this.tvUserNameFail = textView6;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentLoginAccountSdkBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentLoginAccountSdkBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_login_account_sdk, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentLoginAccountSdkBinding bind(View view) {
        int i = R.id.barrierForgotPassword;
        Barrier barrier = (Barrier) ViewBindings.findChildViewById(view, i);
        if (barrier != null) {
            i = R.id.btnBackLogin;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.btnLogin;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.btnRegister;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.captchaView;
                        ManualCaptchaView manualCaptchaView = (ManualCaptchaView) ViewBindings.findChildViewById(view, i);
                        if (manualCaptchaView != null) {
                            i = R.id.elPassword;
                            TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(view, i);
                            if (textInputLayout != null) {
                                i = R.id.elUserName;
                                TextInputLayout textInputLayout2 = (TextInputLayout) ViewBindings.findChildViewById(view, i);
                                if (textInputLayout2 != null) {
                                    i = R.id.etPassword;
                                    TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(view, i);
                                    if (textInputEditText != null) {
                                        i = R.id.etUserName;
                                        TextInputEditText textInputEditText2 = (TextInputEditText) ViewBindings.findChildViewById(view, i);
                                        if (textInputEditText2 != null) {
                                            i = R.id.guidelineBegin;
                                            Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
                                            if (guideline != null) {
                                                i = R.id.guidelineEnd;
                                                Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, i);
                                                if (guideline2 != null) {
                                                    i = R.id.layoutLoginRegister;
                                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                    if (linearLayout != null) {
                                                        i = R.id.layoutMain;
                                                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                        if (constraintLayout != null) {
                                                            NestedScrollView nestedScrollView = (NestedScrollView) view;
                                                            i = R.id.tvForgotPassword;
                                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView3 != null) {
                                                                i = R.id.tvLogin;
                                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView4 != null) {
                                                                    i = R.id.tvPasswordFail;
                                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView5 != null) {
                                                                        i = R.id.tvUserNameFail;
                                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView6 != null) {
                                                                            return new FragmentLoginAccountSdkBinding(nestedScrollView, barrier, imageView, textView, textView2, manualCaptchaView, textInputLayout, textInputLayout2, textInputEditText, textInputEditText2, guideline, guideline2, linearLayout, constraintLayout, nestedScrollView, textView3, textView4, textView5, textView6);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
