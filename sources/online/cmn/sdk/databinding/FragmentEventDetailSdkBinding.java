package online.cmn.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import online.cmn.sdk.R;
import online.cmn.sdk.ui.views.CMNWebView;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentEventDetailSdkBinding implements ViewBinding {
    public final ImageView imgClose;
    private final ConstraintLayout rootView;
    public final CMNWebView webView;

    private FragmentEventDetailSdkBinding(ConstraintLayout constraintLayout, ImageView imageView, CMNWebView cMNWebView) {
        this.rootView = constraintLayout;
        this.imgClose = imageView;
        this.webView = cMNWebView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentEventDetailSdkBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentEventDetailSdkBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_event_detail_sdk, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentEventDetailSdkBinding bind(View view) {
        int i = R.id.imgClose;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.webView;
            CMNWebView cMNWebView = (CMNWebView) ViewBindings.findChildViewById(view, i);
            if (cMNWebView != null) {
                return new FragmentEventDetailSdkBinding((ConstraintLayout) view, imageView, cMNWebView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
