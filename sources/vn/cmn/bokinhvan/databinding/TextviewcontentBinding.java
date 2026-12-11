package vn.cmn.bokinhvan.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import vn.cmn.bokinhvan.R;

/* JADX INFO: loaded from: classes3.dex */
public final class TextviewcontentBinding implements ViewBinding {
    private final TextView rootView;

    private TextviewcontentBinding(TextView textView) {
        this.rootView = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public TextView getRoot() {
        return this.rootView;
    }

    public static TextviewcontentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static TextviewcontentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.textviewcontent, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static TextviewcontentBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new TextviewcontentBinding((TextView) view);
    }
}
