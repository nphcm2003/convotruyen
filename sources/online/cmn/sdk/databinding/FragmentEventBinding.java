package online.cmn.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import online.cmn.sdk.R;
import online.cmn.sdk.ui.views.ButtonCustomView;
import online.cmn.sdk.ui.views.NonSwipeViewPager;
import online.cmn.sdk.ui.views.TabBarCustomView;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentEventBinding implements ViewBinding {
    public final ButtonCustomView btnLinkToWebView;
    public final Guideline guidelineBottom;
    public final Guideline guidelineEnd;
    public final Guideline guidelineStart;
    public final Guideline guidelineTop;
    public final RelativeLayout imgClose;
    public final ConstraintLayout layoutEvent;
    private final ConstraintLayout rootView;
    public final TabBarCustomView tabBarCustomView;
    public final NonSwipeViewPager viewPager;

    private FragmentEventBinding(ConstraintLayout constraintLayout, ButtonCustomView buttonCustomView, Guideline guideline, Guideline guideline2, Guideline guideline3, Guideline guideline4, RelativeLayout relativeLayout, ConstraintLayout constraintLayout2, TabBarCustomView tabBarCustomView, NonSwipeViewPager nonSwipeViewPager) {
        this.rootView = constraintLayout;
        this.btnLinkToWebView = buttonCustomView;
        this.guidelineBottom = guideline;
        this.guidelineEnd = guideline2;
        this.guidelineStart = guideline3;
        this.guidelineTop = guideline4;
        this.imgClose = relativeLayout;
        this.layoutEvent = constraintLayout2;
        this.tabBarCustomView = tabBarCustomView;
        this.viewPager = nonSwipeViewPager;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentEventBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentEventBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_event, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentEventBinding bind(View view) {
        int i = R.id.btnLinkToWebView;
        ButtonCustomView buttonCustomView = (ButtonCustomView) ViewBindings.findChildViewById(view, i);
        if (buttonCustomView != null) {
            i = R.id.guidelineBottom;
            Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
            if (guideline != null) {
                i = R.id.guidelineEnd;
                Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, i);
                if (guideline2 != null) {
                    i = R.id.guidelineStart;
                    Guideline guideline3 = (Guideline) ViewBindings.findChildViewById(view, i);
                    if (guideline3 != null) {
                        i = R.id.guidelineTop;
                        Guideline guideline4 = (Guideline) ViewBindings.findChildViewById(view, i);
                        if (guideline4 != null) {
                            i = R.id.imgClose;
                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                            if (relativeLayout != null) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                i = R.id.tabBarCustomView;
                                TabBarCustomView tabBarCustomView = (TabBarCustomView) ViewBindings.findChildViewById(view, i);
                                if (tabBarCustomView != null) {
                                    i = R.id.viewPager;
                                    NonSwipeViewPager nonSwipeViewPager = (NonSwipeViewPager) ViewBindings.findChildViewById(view, i);
                                    if (nonSwipeViewPager != null) {
                                        return new FragmentEventBinding(constraintLayout, buttonCustomView, guideline, guideline2, guideline3, guideline4, relativeLayout, constraintLayout, tabBarCustomView, nonSwipeViewPager);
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
