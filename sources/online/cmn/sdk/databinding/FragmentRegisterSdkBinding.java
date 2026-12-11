package online.cmn.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import online.cmn.sdk.R;
import online.cmn.sdk.ui.views.InputCustomView;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentRegisterSdkBinding implements ViewBinding {
    public final ImageView btnBackRegister;
    public final TextView btnRegister;
    public final TextInputEditText edtConfirmPasswordRegister;
    public final TextInputEditText edtPasswordRegister;
    public final TextInputLayout elUserNameRegister;
    public final TextInputEditText etUserNameRegister;
    public final Guideline guidelineBegin;
    public final Guideline guidelineEnd;
    public final InputCustomView inputCustomView;
    public final ConstraintLayout layoutMain;
    private final ConstraintLayout rootView;
    public final NestedScrollView scrollView;
    public final TextInputLayout tlConfirmPasswordRegister;
    public final TextInputLayout tlPasswordRegister;
    public final TextView tvConfirmPasswordRegisterHint;
    public final TextView tvPasswordRegisterHint;
    public final TextView tvRegister;
    public final TextView tvUserNameRegisterHint;

    private FragmentRegisterSdkBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, TextInputLayout textInputLayout, TextInputEditText textInputEditText3, Guideline guideline, Guideline guideline2, InputCustomView inputCustomView, ConstraintLayout constraintLayout2, NestedScrollView nestedScrollView, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.rootView = constraintLayout;
        this.btnBackRegister = imageView;
        this.btnRegister = textView;
        this.edtConfirmPasswordRegister = textInputEditText;
        this.edtPasswordRegister = textInputEditText2;
        this.elUserNameRegister = textInputLayout;
        this.etUserNameRegister = textInputEditText3;
        this.guidelineBegin = guideline;
        this.guidelineEnd = guideline2;
        this.inputCustomView = inputCustomView;
        this.layoutMain = constraintLayout2;
        this.scrollView = nestedScrollView;
        this.tlConfirmPasswordRegister = textInputLayout2;
        this.tlPasswordRegister = textInputLayout3;
        this.tvConfirmPasswordRegisterHint = textView2;
        this.tvPasswordRegisterHint = textView3;
        this.tvRegister = textView4;
        this.tvUserNameRegisterHint = textView5;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentRegisterSdkBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentRegisterSdkBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_register_sdk, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentRegisterSdkBinding bind(View view) {
        int i = R.id.btnBackRegister;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.btnRegister;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.edtConfirmPasswordRegister;
                TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(view, i);
                if (textInputEditText != null) {
                    i = R.id.edtPasswordRegister;
                    TextInputEditText textInputEditText2 = (TextInputEditText) ViewBindings.findChildViewById(view, i);
                    if (textInputEditText2 != null) {
                        i = R.id.elUserNameRegister;
                        TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(view, i);
                        if (textInputLayout != null) {
                            i = R.id.etUserNameRegister;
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
                                            i = R.id.layoutMain;
                                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                            if (constraintLayout != null) {
                                                i = R.id.scrollView;
                                                NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
                                                if (nestedScrollView != null) {
                                                    i = R.id.tlConfirmPasswordRegister;
                                                    TextInputLayout textInputLayout2 = (TextInputLayout) ViewBindings.findChildViewById(view, i);
                                                    if (textInputLayout2 != null) {
                                                        i = R.id.tlPasswordRegister;
                                                        TextInputLayout textInputLayout3 = (TextInputLayout) ViewBindings.findChildViewById(view, i);
                                                        if (textInputLayout3 != null) {
                                                            i = R.id.tvConfirmPasswordRegisterHint;
                                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView2 != null) {
                                                                i = R.id.tvPasswordRegisterHint;
                                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView3 != null) {
                                                                    i = R.id.tvRegister;
                                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView4 != null) {
                                                                        i = R.id.tvUserNameRegisterHint;
                                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView5 != null) {
                                                                            return new FragmentRegisterSdkBinding((ConstraintLayout) view, imageView, textView, textInputEditText, textInputEditText2, textInputLayout, textInputEditText3, guideline, guideline2, inputCustomView, constraintLayout, nestedScrollView, textInputLayout2, textInputLayout3, textView2, textView3, textView4, textView5);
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
