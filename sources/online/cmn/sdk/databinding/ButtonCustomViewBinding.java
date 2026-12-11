package online.cmn.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import online.cmn.sdk.R;
import online.cmn.sdk.ui.views.ItemButtonCustomView;

/* JADX INFO: loaded from: classes3.dex */
public final class ButtonCustomViewBinding implements ViewBinding {
    public final ItemButtonCustomView btnFive;
    public final ItemButtonCustomView btnFour;
    public final ItemButtonCustomView btnOne;
    public final ItemButtonCustomView btnThree;
    public final ItemButtonCustomView btnTwo;
    public final LinearLayout lnButton;
    private final LinearLayout rootView;

    private ButtonCustomViewBinding(LinearLayout linearLayout, ItemButtonCustomView itemButtonCustomView, ItemButtonCustomView itemButtonCustomView2, ItemButtonCustomView itemButtonCustomView3, ItemButtonCustomView itemButtonCustomView4, ItemButtonCustomView itemButtonCustomView5, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.btnFive = itemButtonCustomView;
        this.btnFour = itemButtonCustomView2;
        this.btnOne = itemButtonCustomView3;
        this.btnThree = itemButtonCustomView4;
        this.btnTwo = itemButtonCustomView5;
        this.lnButton = linearLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ButtonCustomViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ButtonCustomViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.button_custom_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ButtonCustomViewBinding bind(View view) {
        int i = R.id.btnFive;
        ItemButtonCustomView itemButtonCustomView = (ItemButtonCustomView) ViewBindings.findChildViewById(view, i);
        if (itemButtonCustomView != null) {
            i = R.id.btnFour;
            ItemButtonCustomView itemButtonCustomView2 = (ItemButtonCustomView) ViewBindings.findChildViewById(view, i);
            if (itemButtonCustomView2 != null) {
                i = R.id.btnOne;
                ItemButtonCustomView itemButtonCustomView3 = (ItemButtonCustomView) ViewBindings.findChildViewById(view, i);
                if (itemButtonCustomView3 != null) {
                    i = R.id.btnThree;
                    ItemButtonCustomView itemButtonCustomView4 = (ItemButtonCustomView) ViewBindings.findChildViewById(view, i);
                    if (itemButtonCustomView4 != null) {
                        i = R.id.btnTwo;
                        ItemButtonCustomView itemButtonCustomView5 = (ItemButtonCustomView) ViewBindings.findChildViewById(view, i);
                        if (itemButtonCustomView5 != null) {
                            i = R.id.lnButton;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout != null) {
                                return new ButtonCustomViewBinding((LinearLayout) view, itemButtonCustomView, itemButtonCustomView2, itemButtonCustomView3, itemButtonCustomView4, itemButtonCustomView5, linearLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
