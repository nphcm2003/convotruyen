package online.cmn.sdk.ui.views;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import online.cmn.sdk.R;
import online.cmn.sdk.data.model.InputRegisterModel;
import online.cmn.sdk.databinding.RadioGroupCustomViewBinding;
import online.cmn.sdk.utils.AppFuncSDKKt;
import org.json.JSONArray;

/* JADX INFO: compiled from: RadioGroupCustomView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\tJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lonline/cmn/sdk/ui/views/RadioGroupCustomView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "binding", "Lonline/cmn/sdk/databinding/RadioGroupCustomViewBinding;", "inputRegister", "Lonline/cmn/sdk/data/model/InputRegisterModel;", "initView", "", "setData", "data", "getIndexValue", "", "getKey", "validate", "", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RadioGroupCustomView extends LinearLayout {
    private RadioGroupCustomViewBinding binding;
    private InputRegisterModel inputRegister;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadioGroupCustomView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.inputRegister = new InputRegisterModel((String) null, (String) null, (String) null, (String) null, (String) null, (JsonElement) null, (String) null, (String) null, (String) null, 0, (String) null, 2047, (DefaultConstructorMarker) null);
        initView(context);
    }

    private final void initView(Context context) {
        RadioGroupCustomViewBinding radioGroupCustomViewBindingInflate = RadioGroupCustomViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(radioGroupCustomViewBindingInflate, "inflate(...)");
        this.binding = radioGroupCustomViewBindingInflate;
    }

    public final void setData(InputRegisterModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.inputRegister = data;
        RadioGroupCustomViewBinding radioGroupCustomViewBinding = this.binding;
        if (radioGroupCustomViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            radioGroupCustomViewBinding = null;
        }
        radioGroupCustomViewBinding.tvHintInput.setText(data.getHintInput());
        try {
            JSONArray jSONArray = new JSONArray(data.getData());
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String string = jSONArray.getString(i);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                arrayList.add(string);
            }
            int i2 = 0;
            for (Object obj : arrayList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                RadioButton radioButton = new RadioButton(getContext());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMargins(10, 0, 10, 0);
                radioButton.setLayoutParams(layoutParams);
                radioButton.setText(str);
                radioButton.setTag(str);
                radioButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: online.cmn.sdk.ui.views.RadioGroupCustomView$setData$1$1
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    }
                });
                RadioGroupCustomViewBinding radioGroupCustomViewBinding2 = this.binding;
                if (radioGroupCustomViewBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    radioGroupCustomViewBinding2 = null;
                }
                radioGroupCustomViewBinding2.rdgDefault.addView(radioButton);
                i2 = i3;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final String getIndexValue() {
        try {
            RadioGroupCustomViewBinding radioGroupCustomViewBinding = this.binding;
            RadioGroupCustomViewBinding radioGroupCustomViewBinding2 = null;
            if (radioGroupCustomViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                radioGroupCustomViewBinding = null;
            }
            RadioGroup radioGroup = radioGroupCustomViewBinding.rdgDefault;
            RadioGroupCustomViewBinding radioGroupCustomViewBinding3 = this.binding;
            if (radioGroupCustomViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                radioGroupCustomViewBinding2 = radioGroupCustomViewBinding3;
            }
            return ((RadioButton) radioGroup.findViewById(radioGroupCustomViewBinding2.rdgDefault.getCheckedRadioButtonId())).getText().toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public final String getKey() {
        return this.inputRegister.getKeyInput();
    }

    public final boolean validate() {
        if (this.inputRegister.getRequireInput() != 1 || getIndexValue().length() != 0) {
            return true;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        AppFuncSDKKt.toast$default(context, getContext().getString(R.string.please_choose) + " " + this.inputRegister.getHintInput(), false, 2, (Object) null);
        return false;
    }
}
