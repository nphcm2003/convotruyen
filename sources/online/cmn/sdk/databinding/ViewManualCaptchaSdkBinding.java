package online.cmn.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import online.cmn.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewManualCaptchaSdkBinding implements ViewBinding {
    public final ImageButton btnRefresh;
    public final EditText edtCode;
    private final LinearLayout rootView;
    public final TextView tvCode;

    private ViewManualCaptchaSdkBinding(LinearLayout linearLayout, ImageButton imageButton, EditText editText, TextView textView) {
        this.rootView = linearLayout;
        this.btnRefresh = imageButton;
        this.edtCode = editText;
        this.tvCode = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewManualCaptchaSdkBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewManualCaptchaSdkBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_manual_captcha_sdk, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ViewManualCaptchaSdkBinding bind(View view) {
        int i = R.id.btnRefresh;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.edtCode;
            EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
            if (editText != null) {
                i = R.id.tvCode;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    return new ViewManualCaptchaSdkBinding((LinearLayout) view, imageButton, editText, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
