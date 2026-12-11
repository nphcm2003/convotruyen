package online.cmn.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import online.cmn.sdk.R;
import online.cmn.sdk.ui.views.CMNWebView;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityBannerSdkBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final CMNWebView webView;

    private ActivityBannerSdkBinding(LinearLayout linearLayout, CMNWebView cMNWebView) {
        this.rootView = linearLayout;
        this.webView = cMNWebView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ActivityBannerSdkBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityBannerSdkBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_banner_sdk, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityBannerSdkBinding bind(View view) {
        int i = R.id.webView;
        CMNWebView cMNWebView = (CMNWebView) ViewBindings.findChildViewById(view, i);
        if (cMNWebView != null) {
            return new ActivityBannerSdkBinding((LinearLayout) view, cMNWebView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
