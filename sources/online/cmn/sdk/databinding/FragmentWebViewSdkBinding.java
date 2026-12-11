package online.cmn.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import online.cmn.sdk.R;
import online.cmn.sdk.ui.views.CMNWebView;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentWebViewSdkBinding implements ViewBinding {
    public final TextView btnTryAgain;
    public final RelativeLayout imgClose;
    private final ConstraintLayout rootView;
    public final CMNWebView webView;

    private FragmentWebViewSdkBinding(ConstraintLayout constraintLayout, TextView textView, RelativeLayout relativeLayout, CMNWebView cMNWebView) {
        this.rootView = constraintLayout;
        this.btnTryAgain = textView;
        this.imgClose = relativeLayout;
        this.webView = cMNWebView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentWebViewSdkBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentWebViewSdkBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_web_view_sdk, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentWebViewSdkBinding bind(View view) {
        int i = R.id.btnTryAgain;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.imgClose;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
            if (relativeLayout != null) {
                i = R.id.webView;
                CMNWebView cMNWebView = (CMNWebView) ViewBindings.findChildViewById(view, i);
                if (cMNWebView != null) {
                    return new FragmentWebViewSdkBinding((ConstraintLayout) view, textView, relativeLayout, cMNWebView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
