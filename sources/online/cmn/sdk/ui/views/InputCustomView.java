package online.cmn.sdk.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import com.facebook.appevents.AppEventsConstants;
import com.wdullaer.materialdatetimepicker.date.DatePickerDialog;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.R;
import online.cmn.sdk.data.model.InputRegisterModel;
import online.cmn.sdk.databinding.InputCustomViewBinding;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.ConstantSDK;
import online.cmn.sdk.utils.DateTimeUtilsSDK;

/* JADX INFO: compiled from: InputCustomView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u001c\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u0015J\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u0017J\u0006\u0010\u0019\u001a\u00020\u001aJ \u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lonline/cmn/sdk/ui/views/InputCustomView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lonline/cmn/sdk/databinding/InputCustomViewBinding;", "initView", "", "setData", "inputRegister", "", "Lonline/cmn/sdk/data/model/InputRegisterModel;", "childFragmentManager", "Landroidx/fragment/app/FragmentManager;", "getInputData", "", "", "validateInput", "", "showDatePicker", "editText", "Lonline/cmn/sdk/ui/views/TextInputCustomView;", "data", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class InputCustomView extends LinearLayout {
    private InputCustomViewBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputCustomView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputCustomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputCustomView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    private final void initView(Context context) {
        InputCustomViewBinding inputCustomViewBindingInflate = InputCustomViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inputCustomViewBindingInflate, "inflate(...)");
        this.binding = inputCustomViewBindingInflate;
    }

    public final void setData(List<InputRegisterModel> inputRegister, final FragmentManager childFragmentManager) {
        Intrinsics.checkNotNullParameter(inputRegister, "inputRegister");
        Intrinsics.checkNotNullParameter(childFragmentManager, "childFragmentManager");
        for (final InputRegisterModel inputRegisterModel : inputRegister) {
            String typeInput = inputRegisterModel.getTypeInput();
            InputCustomViewBinding inputCustomViewBinding = null;
            if (Intrinsics.areEqual(typeInput, ConstantSDK.KeyInputType.RADIO)) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                RadioGroupCustomView radioGroupCustomView = new RadioGroupCustomView(context);
                radioGroupCustomView.setData(inputRegisterModel);
                InputCustomViewBinding inputCustomViewBinding2 = this.binding;
                if (inputCustomViewBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    inputCustomViewBinding = inputCustomViewBinding2;
                }
                inputCustomViewBinding.lnContainer.addView(radioGroupCustomView);
            } else if (Intrinsics.areEqual(typeInput, ConstantSDK.KeyInputType.READ_TEXT)) {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                CheckBoxCustomView checkBoxCustomView = new CheckBoxCustomView(context2);
                checkBoxCustomView.setData(inputRegisterModel);
                InputCustomViewBinding inputCustomViewBinding3 = this.binding;
                if (inputCustomViewBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    inputCustomViewBinding = inputCustomViewBinding3;
                }
                inputCustomViewBinding.lnContainer.addView(checkBoxCustomView);
            } else {
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                final TextInputCustomView textInputCustomView = new TextInputCustomView(context3);
                textInputCustomView.setTextInput(inputRegisterModel);
                textInputCustomView.setListener(new TextInputCustomView.EventInputListener() { // from class: online.cmn.sdk.ui.views.InputCustomView$setData$1$1
                    @Override // online.cmn.sdk.ui.views.TextInputCustomView.EventInputListener
                    public void onClickInput() {
                        this.this$0.showDatePicker(textInputCustomView, inputRegisterModel, childFragmentManager);
                    }
                });
                InputCustomViewBinding inputCustomViewBinding4 = this.binding;
                if (inputCustomViewBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    inputCustomViewBinding = inputCustomViewBinding4;
                }
                inputCustomViewBinding.lnContainer.addView(textInputCustomView);
            }
        }
    }

    public final Map<String, String> getInputData() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InputCustomViewBinding inputCustomViewBinding = this.binding;
        if (inputCustomViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inputCustomViewBinding = null;
        }
        LinearLayout lnContainer = inputCustomViewBinding.lnContainer;
        Intrinsics.checkNotNullExpressionValue(lnContainer, "lnContainer");
        int childCount = lnContainer.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = lnContainer.getChildAt(i);
            if (childAt instanceof TextInputCustomView) {
                TextInputCustomView textInputCustomView = (TextInputCustomView) childAt;
                linkedHashMap.put(textInputCustomView.getKeyInput(), textInputCustomView.getText());
            } else if (childAt instanceof RadioGroupCustomView) {
                RadioGroupCustomView radioGroupCustomView = (RadioGroupCustomView) childAt;
                linkedHashMap.put(radioGroupCustomView.getKey(), radioGroupCustomView.getIndexValue());
            }
        }
        return linkedHashMap;
    }

    public final boolean validateInput() {
        InputCustomViewBinding inputCustomViewBinding = this.binding;
        if (inputCustomViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inputCustomViewBinding = null;
        }
        LinearLayout lnContainer = inputCustomViewBinding.lnContainer;
        Intrinsics.checkNotNullExpressionValue(lnContainer, "lnContainer");
        int childCount = lnContainer.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = lnContainer.getChildAt(i);
            if (childAt instanceof TextInputCustomView) {
                if (!((TextInputCustomView) childAt).validate()) {
                    return false;
                }
            } else if (childAt instanceof RadioGroupCustomView) {
                if (!((RadioGroupCustomView) childAt).validate()) {
                    return false;
                }
            } else if ((childAt instanceof CheckBoxCustomView) && !((CheckBoxCustomView) childAt).validate()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDatePicker(final TextInputCustomView editText, InputRegisterModel data, FragmentManager childFragmentManager) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
            Calendar calendar = Calendar.getInstance();
            Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
            Calendar calendar2 = Calendar.getInstance();
            Intrinsics.checkNotNullExpressionValue(calendar2, "getInstance(...)");
            calendar2.setTime(simpleDateFormat.parse(data.getMinLength()));
            calendar.setTime(simpleDateFormat.parse(data.getMaxLength()));
            String valueInput = data.getValueInput();
            String yearFromBirthDay = DateTimeUtilsSDK.INSTANCE.getYearFromBirthDay(valueInput);
            String monthFromBirthDay = DateTimeUtilsSDK.INSTANCE.getMonthFromBirthDay(valueInput);
            String dayFromBirthDay = DateTimeUtilsSDK.INSTANCE.getDayFromBirthDay(valueInput);
            Calendar calendar3 = Calendar.getInstance(Locale.getDefault());
            Intrinsics.checkNotNullExpressionValue(calendar3, "getInstance(...)");
            calendar3.set(1, yearFromBirthDay.length() > 0 ? Integer.parseInt(yearFromBirthDay) : calendar.get(1));
            calendar3.set(2, monthFromBirthDay.length() > 0 ? Integer.parseInt(monthFromBirthDay) - 1 : calendar.get(2));
            calendar3.set(5, dayFromBirthDay.length() > 0 ? Integer.parseInt(dayFromBirthDay) : calendar.get(5));
            DatePickerDialog datePickerDialogNewInstance = DatePickerDialog.newInstance(new DatePickerDialog.OnDateSetListener() { // from class: online.cmn.sdk.ui.views.InputCustomView$$ExternalSyntheticLambda0
                @Override // com.wdullaer.materialdatetimepicker.date.DatePickerDialog.OnDateSetListener
                public final void onDateSet(DatePickerDialog datePickerDialog, int i, int i2, int i3) {
                    InputCustomView.showDatePicker$lambda$0(editText, datePickerDialog, i, i2, i3);
                }
            }, calendar3);
            Intrinsics.checkNotNullExpressionValue(datePickerDialogNewInstance, "newInstance(...)");
            datePickerDialogNewInstance.setOkColor(ContextCompat.getColor(getContext(), R.color.colorMain));
            datePickerDialogNewInstance.setCancelColor(ContextCompat.getColor(getContext(), R.color.colorBlack));
            datePickerDialogNewInstance.setAccentColor(ContextCompat.getColor(getContext(), R.color.colorMain));
            datePickerDialogNewInstance.setMinDate(calendar2);
            datePickerDialogNewInstance.setMaxDate(calendar);
            datePickerDialogNewInstance.setVersion(DatePickerDialog.Version.VERSION_1);
            datePickerDialogNewInstance.show(childFragmentManager, "DatePickerDialog");
        } catch (Exception e) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AppFuncSDKKt.toast$default(context, AppFuncSDKKt.checkNull(e.getMessage()), false, 2, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDatePicker$lambda$0(TextInputCustomView textInputCustomView, DatePickerDialog datePickerDialog, int i, int i2, int i3) {
        String strValueOf;
        String strValueOf2;
        if (i3 < 10) {
            strValueOf = AppEventsConstants.EVENT_PARAM_VALUE_NO + i3;
        } else {
            strValueOf = String.valueOf(i3);
        }
        int i4 = i2 + 1;
        if (i4 < 10) {
            strValueOf2 = AppEventsConstants.EVENT_PARAM_VALUE_NO + i4;
        } else {
            strValueOf2 = String.valueOf(i4);
        }
        textInputCustomView.setText(strValueOf + "-" + strValueOf2 + "-" + i);
    }
}
