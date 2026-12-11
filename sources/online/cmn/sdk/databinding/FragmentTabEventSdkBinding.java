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
public final class FragmentTabEventSdkBinding implements ViewBinding {
    public final LinearLayout layoutWebView;
    private final LinearLayout rootView;
    public final CMNWebView webView;

    private FragmentTabEventSdkBinding(LinearLayout linearLayout, LinearLayout linearLayout2, CMNWebView cMNWebView) {
        this.rootView = linearLayout;
        this.layoutWebView = linearLayout2;
        this.webView = cMNWebView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentTabEventSdkBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentTabEventSdkBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_tab_event_sdk, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentTabEventSdkBinding bind(View view) {
        int i = R.id.layoutWebView;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.webView;
            CMNWebView cMNWebView = (CMNWebView) ViewBindings.findChildViewById(view, i);
            if (cMNWebView != null) {
                return new FragmentTabEventSdkBinding((LinearLayout) view, linearLayout, cMNWebView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
