package vn.cmn.bokinhvan.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TableLayout;
import androidx.viewbinding.ViewBinding;
import vn.cmn.bokinhvan.R;

/* JADX INFO: loaded from: classes3.dex */
public final class CommandareaBinding implements ViewBinding {
    private final TableLayout rootView;

    private CommandareaBinding(TableLayout tableLayout) {
        this.rootView = tableLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public TableLayout getRoot() {
        return this.rootView;
    }

    public static CommandareaBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommandareaBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commandarea, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static CommandareaBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new CommandareaBinding((TableLayout) view);
    }
}
