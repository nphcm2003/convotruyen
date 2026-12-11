package online.cmn.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import online.cmn.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentForgotPasswordSdkBinding implements ViewBinding {
    public final TextView btnBackLogin;
    public final TextView btnNextForgotPassword;
    public final TextView btnResendForgotPassword;
    public final TextInputEditText edtEmailForgotPassword;
    public final TextInputLayout elEmailForgotPassword;
    public final Guideline guidelineEnd;
    public final Guideline guidelineForgotPassword1;
    public final ImageView ivBackForgotPassword;
    public final LinearLayout layoutAccount;
    public final ConstraintLayout layoutMain;
    public final LinearLayout llResendForgotPassword;
    public final ProgressBar pgbLoading;
    private final ConstraintLayout rootView;
    public final TextView tvEmailFail;
    public final TextView tvErrorApi;
    public final TextView tvSupport;
    public final TextView tvTitleForgotPassword;

    private FragmentForgotPasswordSdkBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, TextInputEditText textInputEditText, TextInputLayout textInputLayout, Guideline guideline, Guideline guideline2, ImageView imageView, LinearLayout linearLayout, ConstraintLayout constraintLayout2, LinearLayout linearLayout2, ProgressBar progressBar, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        this.rootView = constraintLayout;
        this.btnBackLogin = textView;
        this.btnNextForgotPassword = textView2;
        this.btnResendForgotPassword = textView3;
        this.edtEmailForgotPassword = textInputEditText;
        this.elEmailForgotPassword = textInputLayout;
        this.guidelineEnd = guideline;
        this.guidelineForgotPassword1 = guideline2;
        this.ivBackForgotPassword = imageView;
        this.layoutAccount = linearLayout;
        this.layoutMain = constraintLayout2;
        this.llResendForgotPassword = linearLayout2;
        this.pgbLoading = progressBar;
        this.tvEmailFail = textView4;
        this.tvErrorApi = textView5;
        this.tvSupport = textView6;
        this.tvTitleForgotPassword = textView7;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentForgotPasswordSdkBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentForgotPasswordSdkBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_forgot_password_sdk, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentForgotPasswordSdkBinding bind(View view) {
        int i = R.id.btnBackLogin;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.btnNextForgotPassword;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.btnResendForgotPassword;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView3 != null) {
                    i = R.id.edtEmailForgotPassword;
                    TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(view, i);
                    if (textInputEditText != null) {
                        i = R.id.elEmailForgotPassword;
                        TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(view, i);
                        if (textInputLayout != null) {
                            i = R.id.guidelineEnd;
                            Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
                            if (guideline != null) {
                                i = R.id.guidelineForgotPassword1;
                                Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, i);
                                if (guideline2 != null) {
                                    i = R.id.ivBackForgotPassword;
                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView != null) {
                                        i = R.id.layoutAccount;
                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout != null) {
                                            i = R.id.layoutMain;
                                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                            if (constraintLayout != null) {
                                                i = R.id.llResendForgotPassword;
                                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                if (linearLayout2 != null) {
                                                    i = R.id.pgbLoading;
                                                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
                                                    if (progressBar != null) {
                                                        i = R.id.tvEmailFail;
                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView4 != null) {
                                                            i = R.id.tvErrorApi;
                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView5 != null) {
                                                                i = R.id.tvSupport;
                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView6 != null) {
                                                                    i = R.id.tvTitleForgotPassword;
                                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView7 != null) {
                                                                        return new FragmentForgotPasswordSdkBinding((ConstraintLayout) view, textView, textView2, textView3, textInputEditText, textInputLayout, guideline, guideline2, imageView, linearLayout, constraintLayout, linearLayout2, progressBar, textView4, textView5, textView6, textView7);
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
