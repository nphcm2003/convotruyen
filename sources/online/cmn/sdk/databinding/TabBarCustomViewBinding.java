package online.cmn.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import online.cmn.sdk.R;
import online.cmn.sdk.ui.views.ItemTabBarCustomView;

/* JADX INFO: loaded from: classes3.dex */
public final class TabBarCustomViewBinding implements ViewBinding {
    public final LinearLayout lnTabBar;
    private final LinearLayout rootView;
    public final ItemTabBarCustomView tabFour;
    public final ItemTabBarCustomView tabFourCopy;
    public final ItemTabBarCustomView tabOne;
    public final ItemTabBarCustomView tabOneCopy;
    public final ItemTabBarCustomView tabThree;
    public final ItemTabBarCustomView tabThreeCopy;
    public final ItemTabBarCustomView tabTwo;
    public final ItemTabBarCustomView tabTwoCopy;

    private TabBarCustomViewBinding(LinearLayout linearLayout, LinearLayout linearLayout2, ItemTabBarCustomView itemTabBarCustomView, ItemTabBarCustomView itemTabBarCustomView2, ItemTabBarCustomView itemTabBarCustomView3, ItemTabBarCustomView itemTabBarCustomView4, ItemTabBarCustomView itemTabBarCustomView5, ItemTabBarCustomView itemTabBarCustomView6, ItemTabBarCustomView itemTabBarCustomView7, ItemTabBarCustomView itemTabBarCustomView8) {
        this.rootView = linearLayout;
        this.lnTabBar = linearLayout2;
        this.tabFour = itemTabBarCustomView;
        this.tabFourCopy = itemTabBarCustomView2;
        this.tabOne = itemTabBarCustomView3;
        this.tabOneCopy = itemTabBarCustomView4;
        this.tabThree = itemTabBarCustomView5;
        this.tabThreeCopy = itemTabBarCustomView6;
        this.tabTwo = itemTabBarCustomView7;
        this.tabTwoCopy = itemTabBarCustomView8;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static TabBarCustomViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static TabBarCustomViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.tab_bar_custom_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static TabBarCustomViewBinding bind(View view) {
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.lnTabBar);
        int i = R.id.tabFour;
        ItemTabBarCustomView itemTabBarCustomView = (ItemTabBarCustomView) ViewBindings.findChildViewById(view, i);
        if (itemTabBarCustomView != null) {
            ItemTabBarCustomView itemTabBarCustomView2 = (ItemTabBarCustomView) ViewBindings.findChildViewById(view, R.id.tabFourCopy);
            i = R.id.tabOne;
            ItemTabBarCustomView itemTabBarCustomView3 = (ItemTabBarCustomView) ViewBindings.findChildViewById(view, i);
            if (itemTabBarCustomView3 != null) {
                ItemTabBarCustomView itemTabBarCustomView4 = (ItemTabBarCustomView) ViewBindings.findChildViewById(view, R.id.tabOneCopy);
                i = R.id.tabThree;
                ItemTabBarCustomView itemTabBarCustomView5 = (ItemTabBarCustomView) ViewBindings.findChildViewById(view, i);
                if (itemTabBarCustomView5 != null) {
                    ItemTabBarCustomView itemTabBarCustomView6 = (ItemTabBarCustomView) ViewBindings.findChildViewById(view, R.id.tabThreeCopy);
                    i = R.id.tabTwo;
                    ItemTabBarCustomView itemTabBarCustomView7 = (ItemTabBarCustomView) ViewBindings.findChildViewById(view, i);
                    if (itemTabBarCustomView7 != null) {
                        return new TabBarCustomViewBinding((LinearLayout) view, linearLayout, itemTabBarCustomView, itemTabBarCustomView2, itemTabBarCustomView3, itemTabBarCustomView4, itemTabBarCustomView5, itemTabBarCustomView6, itemTabBarCustomView7, (ItemTabBarCustomView) ViewBindings.findChildViewById(view, R.id.tabTwoCopy));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
