package online.cmn.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import online.cmn.sdk.R;
import online.cmn.sdk.ui.views.InputCustomView;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentSyncAccountSdkBinding implements ViewBinding {
    public final TextView btnCancel;
    public final TextView btnSync;
    public final TextInputEditText edtPasswordSyncAccount;
    public final TextInputLayout elUserNameSyncAccount;
    public final TextInputEditText etConfirmPasswordSyncAccount;
    public final TextInputEditText etUserNameSyncAccount;
    public final Guideline guidelineBegin;
    public final Guideline guidelineEnd;
    public final InputCustomView inputCustomView;
    public final ImageView ivCloseSync;
    public final ConstraintLayout layoutMain;
    public final ProgressBar pgbLoading;
    private final ConstraintLayout rootView;
    public final TextInputLayout tlConfirmPasswordSyncAccount;
    public final TextInputLayout tlPasswordSyncAccount;
    public final TextView tvConfirmPasswordSyncAccountFail;
    public final TextView tvPasswordSyncAccountFail;
    public final TextView tvSupport;
    public final TextView tvTitleSyncAccount;
    public final TextView tvUserNameSyncAccountFail;

    private FragmentSyncAccountSdkBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextInputEditText textInputEditText, TextInputLayout textInputLayout, TextInputEditText textInputEditText2, TextInputEditText textInputEditText3, Guideline guideline, Guideline guideline2, InputCustomView inputCustomView, ImageView imageView, ConstraintLayout constraintLayout2, ProgressBar progressBar, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        this.rootView = constraintLayout;
        this.btnCancel = textView;
        this.btnSync = textView2;
        this.edtPasswordSyncAccount = textInputEditText;
        this.elUserNameSyncAccount = textInputLayout;
        this.etConfirmPasswordSyncAccount = textInputEditText2;
        this.etUserNameSyncAccount = textInputEditText3;
        this.guidelineBegin = guideline;
        this.guidelineEnd = guideline2;
        this.inputCustomView = inputCustomView;
        this.ivCloseSync = imageView;
        this.layoutMain = constraintLayout2;
        this.pgbLoading = progressBar;
        this.tlConfirmPasswordSyncAccount = textInputLayout2;
        this.tlPasswordSyncAccount = textInputLayout3;
        this.tvConfirmPasswordSyncAccountFail = textView3;
        this.tvPasswordSyncAccountFail = textView4;
        this.tvSupport = textView5;
        this.tvTitleSyncAccount = textView6;
        this.tvUserNameSyncAccountFail = textView7;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentSyncAccountSdkBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentSyncAccountSdkBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_sync_account_sdk, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentSyncAccountSdkBinding bind(View view) {
        int i = R.id.btnCancel;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.btnSync;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.edtPasswordSyncAccount;
                TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(view, i);
                if (textInputEditText != null) {
                    i = R.id.elUserNameSyncAccount;
                    TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(view, i);
                    if (textInputLayout != null) {
                        i = R.id.etConfirmPasswordSyncAccount;
                        TextInputEditText textInputEditText2 = (TextInputEditText) ViewBindings.findChildViewById(view, i);
                        if (textInputEditText2 != null) {
                            i = R.id.etUserNameSyncAccount;
                            TextInputEditText textInputEditText3 = (TextInputEditText) ViewBindings.findChildViewById(view, i);
                            if (textInputEditText3 != null) {
                                i = R.id.guidelineBegin;
                                Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
                                if (guideline != null) {
                                    i = R.id.guidelineEnd;
                                    Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, i);
                                    if (guideline2 != null) {
                                        i = R.id.inputCustomView;
                                        InputCustomView inputCustomView = (InputCustomView) ViewBindings.findChildViewById(view, i);
                                        if (inputCustomView != null) {
                                            i = R.id.ivCloseSync;
                                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                            if (imageView != null) {
                                                i = R.id.layoutMain;
                                                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                if (constraintLayout != null) {
                                                    i = R.id.pgbLoading;
                                                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
                                                    if (progressBar != null) {
                                                        i = R.id.tlConfirmPasswordSyncAccount;
                                                        TextInputLayout textInputLayout2 = (TextInputLayout) ViewBindings.findChildViewById(view, i);
                                                        if (textInputLayout2 != null) {
                                                            i = R.id.tlPasswordSyncAccount;
                                                            TextInputLayout textInputLayout3 = (TextInputLayout) ViewBindings.findChildViewById(view, i);
                                                            if (textInputLayout3 != null) {
                                                                i = R.id.tvConfirmPasswordSyncAccountFail;
                                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView3 != null) {
                                                                    i = R.id.tvPasswordSyncAccountFail;
                                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView4 != null) {
                                                                        i = R.id.tvSupport;
                                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView5 != null) {
                                                                            i = R.id.tvTitleSyncAccount;
                                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView6 != null) {
                                                                                i = R.id.tvUserNameSyncAccountFail;
                                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView7 != null) {
                                                                                    return new FragmentSyncAccountSdkBinding((ConstraintLayout) view, textView, textView2, textInputEditText, textInputLayout, textInputEditText2, textInputEditText3, guideline, guideline2, inputCustomView, imageView, constraintLayout, progressBar, textInputLayout2, textInputLayout3, textView3, textView4, textView5, textView6, textView7);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
