package online.cmn.sdk.ui.views;

import android.content.Context;
import android.os.Build;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import online.cmn.sdk.R;
import online.cmn.sdk.data.model.InputRegisterModel;
import online.cmn.sdk.databinding.CheckBoxCustomViewBinding;
import online.cmn.sdk.utils.AppFuncSDKKt;

/* JADX INFO: compiled from: CheckBoxCustomView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\tJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u000fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lonline/cmn/sdk/ui/views/CheckBoxCustomView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "binding", "Lonline/cmn/sdk/databinding/CheckBoxCustomViewBinding;", "inputRegister", "Lonline/cmn/sdk/data/model/InputRegisterModel;", "initView", "", "setData", "data", "isChecked", "", "getKey", "", "validate", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckBoxCustomView extends LinearLayout {
    private CheckBoxCustomViewBinding binding;
    private InputRegisterModel inputRegister;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckBoxCustomView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.inputRegister = new InputRegisterModel((String) null, (String) null, (String) null, (String) null, (String) null, (JsonElement) null, (String) null, (String) null, (String) null, 0, (String) null, 2047, (DefaultConstructorMarker) null);
        initView(context);
    }

    private final void initView(Context context) {
        CheckBoxCustomViewBinding checkBoxCustomViewBindingInflate = CheckBoxCustomViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(checkBoxCustomViewBindingInflate, "inflate(...)");
        this.binding = checkBoxCustomViewBindingInflate;
    }

    public final void setData(InputRegisterModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.inputRegister = data;
        String strReplace$default = StringsKt.replace$default(StringsKt.dropLast(StringsKt.drop(data.getData(), 1), 1), "\\", "", false, 4, (Object) null);
        CheckBoxCustomViewBinding checkBoxCustomViewBinding = null;
        if (Build.VERSION.SDK_INT >= 24) {
            CheckBoxCustomViewBinding checkBoxCustomViewBinding2 = this.binding;
            if (checkBoxCustomViewBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                checkBoxCustomViewBinding2 = null;
            }
            checkBoxCustomViewBinding2.tvReadText.setText(Html.fromHtml(strReplace$default, 0));
        } else {
            CheckBoxCustomViewBinding checkBoxCustomViewBinding3 = this.binding;
            if (checkBoxCustomViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                checkBoxCustomViewBinding3 = null;
            }
            checkBoxCustomViewBinding3.tvReadText.setText(Html.fromHtml(strReplace$default));
        }
        CheckBoxCustomViewBinding checkBoxCustomViewBinding4 = this.binding;
        if (checkBoxCustomViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            checkBoxCustomViewBinding4 = null;
        }
        checkBoxCustomViewBinding4.tvReadText.setClickable(true);
        CheckBoxCustomViewBinding checkBoxCustomViewBinding5 = this.binding;
        if (checkBoxCustomViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            checkBoxCustomViewBinding5 = null;
        }
        checkBoxCustomViewBinding5.tvReadText.setMovementMethod(LinkMovementMethod.getInstance());
        CheckBoxCustomViewBinding checkBoxCustomViewBinding6 = this.binding;
        if (checkBoxCustomViewBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            checkBoxCustomViewBinding = checkBoxCustomViewBinding6;
        }
        checkBoxCustomViewBinding.cbReadText.setChecked(true);
    }

    public final boolean isChecked() {
        CheckBoxCustomViewBinding checkBoxCustomViewBinding = this.binding;
        if (checkBoxCustomViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            checkBoxCustomViewBinding = null;
        }
        return checkBoxCustomViewBinding.cbReadText.isChecked();
    }

    public final String getKey() {
        return this.inputRegister.getKeyInput();
    }

    public final boolean validate() {
        if (this.inputRegister.getRequireInput() != 1 || isChecked()) {
            return true;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String string = getContext().getString(R.string.please_agree_to_the_terms);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        AppFuncSDKKt.toast$default(context, string, false, 2, (Object) null);
        return false;
    }
}
