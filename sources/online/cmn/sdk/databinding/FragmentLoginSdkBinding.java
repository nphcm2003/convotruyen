package online.cmn.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import online.cmn.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentLoginSdkBinding implements ViewBinding {
    public final ConstraintLayout btnAccount;
    public final LinearLayout btnLoginFacebook;
    public final LinearLayout btnLoginGoogle;
    public final ConstraintLayout btnPlayNow;
    public final ConstraintLayout clOr;
    public final Guideline guidelineBegin;
    public final Guideline guidelineEnd;
    public final ImageView ivLoginFacebook;
    public final ImageView ivLoginGoogle;
    public final LinearLayout layoutAccount;
    private final NestedScrollView rootView;
    public final NestedScrollView scrollView;
    public final TextView tvLogin;
    public final TextView tvLoginFacebook;
    public final TextView tvLoginGoogle;
    public final TextView tvOr;
    public final TextView tvSDKVer;
    public final View view1;
    public final View view2;
    public final View viewPaddingLoginSocial;

    private FragmentLoginSdkBinding(NestedScrollView nestedScrollView, ConstraintLayout constraintLayout, LinearLayout linearLayout, LinearLayout linearLayout2, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, Guideline guideline, Guideline guideline2, ImageView imageView, ImageView imageView2, LinearLayout linearLayout3, NestedScrollView nestedScrollView2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, View view, View view2, View view3) {
        this.rootView = nestedScrollView;
        this.btnAccount = constraintLayout;
        this.btnLoginFacebook = linearLayout;
        this.btnLoginGoogle = linearLayout2;
        this.btnPlayNow = constraintLayout2;
        this.clOr = constraintLayout3;
        this.guidelineBegin = guideline;
        this.guidelineEnd = guideline2;
        this.ivLoginFacebook = imageView;
        this.ivLoginGoogle = imageView2;
        this.layoutAccount = linearLayout3;
        this.scrollView = nestedScrollView2;
        this.tvLogin = textView;
        this.tvLoginFacebook = textView2;
        this.tvLoginGoogle = textView3;
        this.tvOr = textView4;
        this.tvSDKVer = textView5;
        this.view1 = view;
        this.view2 = view2;
        this.viewPaddingLoginSocial = view3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentLoginSdkBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentLoginSdkBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_login_sdk, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentLoginSdkBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        int i = R.id.btnAccount;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null) {
            i = R.id.btnLoginFacebook;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.btnLoginGoogle;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout2 != null) {
                    i = R.id.btnPlayNow;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                    if (constraintLayout2 != null) {
                        i = R.id.clOr;
                        ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                        if (constraintLayout3 != null) {
                            i = R.id.guidelineBegin;
                            Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
                            if (guideline != null) {
                                i = R.id.guidelineEnd;
                                Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, i);
                                if (guideline2 != null) {
                                    i = R.id.ivLoginFacebook;
                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView != null) {
                                        i = R.id.ivLoginGoogle;
                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                        if (imageView2 != null) {
                                            i = R.id.layoutAccount;
                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout3 != null) {
                                                NestedScrollView nestedScrollView = (NestedScrollView) view;
                                                i = R.id.tvLogin;
                                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView != null) {
                                                    i = R.id.tvLoginFacebook;
                                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView2 != null) {
                                                        i = R.id.tvLoginGoogle;
                                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView3 != null) {
                                                            i = R.id.tvOr;
                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView4 != null) {
                                                                i = R.id.tvSDKVer;
                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView5 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.view1))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.view2))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.viewPaddingLoginSocial))) != null) {
                                                                    return new FragmentLoginSdkBinding(nestedScrollView, constraintLayout, linearLayout, linearLayout2, constraintLayout2, constraintLayout3, guideline, guideline2, imageView, imageView2, linearLayout3, nestedScrollView, textView, textView2, textView3, textView4, textView5, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3);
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
