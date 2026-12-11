package online.cmn.sdk.ui.views;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import online.cmn.sdk.R;
import online.cmn.sdk.data.model.InputRegisterModel;
import online.cmn.sdk.databinding.TextInputCustomViewBinding;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.ConstantSDK;
import online.cmn.sdk.utils.ImageLoader;

/* JADX INFO: compiled from: TextInputCustomView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0019B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u0003H\u0003J\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000bJ\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0012J\u0006\u0010\u0015\u001a\u00020\u0012J\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u0017H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lonline/cmn/sdk/ui/views/TextInputCustomView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "binding", "Lonline/cmn/sdk/databinding/TextInputCustomViewBinding;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lonline/cmn/sdk/ui/views/TextInputCustomView$EventInputListener;", "inputRegister", "Lonline/cmn/sdk/data/model/InputRegisterModel;", InAppPurchaseConstants.METHOD_SET_LISTENER, "", "initView", "setTextInput", "data", "getKeyInput", "", "setText", "text", "getText", "validate", "", "isDateInput", "EventInputListener", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TextInputCustomView extends LinearLayout {
    private TextInputCustomViewBinding binding;
    private InputRegisterModel inputRegister;
    private EventInputListener listener;

    /* JADX INFO: compiled from: TextInputCustomView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lonline/cmn/sdk/ui/views/TextInputCustomView$EventInputListener;", "", "onClickInput", "", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface EventInputListener {
        void onClickInput();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextInputCustomView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.inputRegister = new InputRegisterModel((String) null, (String) null, (String) null, (String) null, (String) null, (JsonElement) null, (String) null, (String) null, (String) null, 0, (String) null, 2047, (DefaultConstructorMarker) null);
        initView(context);
    }

    public final void setListener(EventInputListener listener) {
        this.listener = listener;
    }

    private final void initView(Context context) {
        TextInputCustomViewBinding textInputCustomViewBindingInflate = TextInputCustomViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(textInputCustomViewBindingInflate, "inflate(...)");
        this.binding = textInputCustomViewBindingInflate;
    }

    public final void setTextInput(InputRegisterModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.inputRegister = data;
        TextInputCustomViewBinding textInputCustomViewBinding = null;
        if (isDateInput()) {
            TextInputCustomViewBinding textInputCustomViewBinding2 = this.binding;
            if (textInputCustomViewBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                textInputCustomViewBinding2 = null;
            }
            textInputCustomViewBinding2.etDefault.setFocusable(false);
            TextInputCustomViewBinding textInputCustomViewBinding3 = this.binding;
            if (textInputCustomViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                textInputCustomViewBinding3 = null;
            }
            textInputCustomViewBinding3.etDefault.setClickable(false);
            TextInputCustomViewBinding textInputCustomViewBinding4 = this.binding;
            if (textInputCustomViewBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                textInputCustomViewBinding4 = null;
            }
            textInputCustomViewBinding4.etDefault.setOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.ui.views.TextInputCustomView$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TextInputCustomView.setTextInput$lambda$0(this.f$0, view);
                }
            });
            TextInputCustomViewBinding textInputCustomViewBinding5 = this.binding;
            if (textInputCustomViewBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                textInputCustomViewBinding5 = null;
            }
            textInputCustomViewBinding5.imvEnd.setImageResource(R.drawable.ic_calendar_gray);
        }
        if (Intrinsics.areEqual(data.getTypeInput(), ConstantSDK.KeyInputType.NUMBER)) {
            TextInputCustomViewBinding textInputCustomViewBinding6 = this.binding;
            if (textInputCustomViewBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                textInputCustomViewBinding6 = null;
            }
            textInputCustomViewBinding6.etDefault.setInputType(2);
        } else if (Intrinsics.areEqual(data.getTypeInput(), ConstantSDK.KeyInputType.PHONE_NUMBER)) {
            TextInputCustomViewBinding textInputCustomViewBinding7 = this.binding;
            if (textInputCustomViewBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                textInputCustomViewBinding7 = null;
            }
            textInputCustomViewBinding7.etDefault.setInputType(3);
        } else if (Intrinsics.areEqual(data.getTypeInput(), ConstantSDK.KeyInputType.EMAIL)) {
            TextInputCustomViewBinding textInputCustomViewBinding8 = this.binding;
            if (textInputCustomViewBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                textInputCustomViewBinding8 = null;
            }
            textInputCustomViewBinding8.etDefault.setInputType(32);
        } else {
            TextInputCustomViewBinding textInputCustomViewBinding9 = this.binding;
            if (textInputCustomViewBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                textInputCustomViewBinding9 = null;
            }
            textInputCustomViewBinding9.etDefault.setInputType(1);
        }
        TextInputCustomViewBinding textInputCustomViewBinding10 = this.binding;
        if (textInputCustomViewBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            textInputCustomViewBinding10 = null;
        }
        textInputCustomViewBinding10.etDefault.setText(data.getValueInput());
        TextInputCustomViewBinding textInputCustomViewBinding11 = this.binding;
        if (textInputCustomViewBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            textInputCustomViewBinding11 = null;
        }
        textInputCustomViewBinding11.etDefault.setHint(data.getHintInput());
        if (data.getIcon().length() == 0) {
            TextInputCustomViewBinding textInputCustomViewBinding12 = this.binding;
            if (textInputCustomViewBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                textInputCustomViewBinding12 = null;
            }
            textInputCustomViewBinding12.imvStart.setVisibility(4);
            TextInputCustomViewBinding textInputCustomViewBinding13 = this.binding;
            if (textInputCustomViewBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                textInputCustomViewBinding13 = null;
            }
            textInputCustomViewBinding13.elDefault.setStartIconDrawable((Drawable) null);
            return;
        }
        ImageLoader.Companion companion = ImageLoader.INSTANCE;
        String icon = data.getIcon();
        TextInputCustomViewBinding textInputCustomViewBinding14 = this.binding;
        if (textInputCustomViewBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            textInputCustomViewBinding = textInputCustomViewBinding14;
        }
        ImageView imvStart = textInputCustomViewBinding.imvStart;
        Intrinsics.checkNotNullExpressionValue(imvStart, "imvStart");
        companion.loadImage(icon, imvStart);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTextInput$lambda$0(TextInputCustomView textInputCustomView, View view) {
        EventInputListener eventInputListener = textInputCustomView.listener;
        if (eventInputListener != null) {
            eventInputListener.onClickInput();
        }
    }

    public final String getKeyInput() {
        return this.inputRegister.getKeyInput();
    }

    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextInputCustomViewBinding textInputCustomViewBinding = this.binding;
        if (textInputCustomViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            textInputCustomViewBinding = null;
        }
        textInputCustomViewBinding.etDefault.setText(text);
    }

    public final String getText() {
        TextInputCustomViewBinding textInputCustomViewBinding = this.binding;
        if (textInputCustomViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            textInputCustomViewBinding = null;
        }
        return StringsKt.trim((CharSequence) String.valueOf(textInputCustomViewBinding.etDefault.getText())).toString();
    }

    public final boolean validate() {
        String typeInput = this.inputRegister.getTypeInput();
        int requireInput = this.inputRegister.getRequireInput();
        TextInputCustomViewBinding textInputCustomViewBinding = this.binding;
        TextInputCustomViewBinding textInputCustomViewBinding2 = null;
        if (textInputCustomViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            textInputCustomViewBinding = null;
        }
        String strCheckNull = AppFuncSDKKt.checkNull(String.valueOf(textInputCustomViewBinding.etDefault.getText()));
        String hintInput = this.inputRegister.getHintInput();
        TextInputCustomViewBinding textInputCustomViewBinding3 = this.binding;
        if (textInputCustomViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            textInputCustomViewBinding3 = null;
        }
        int length = textInputCustomViewBinding3.etDefault.length();
        String minLength = this.inputRegister.getMinLength();
        String maxLength = this.inputRegister.getMaxLength();
        if (requireInput == 1 && TextUtils.isEmpty(strCheckNull)) {
            if (isDateInput()) {
                TextInputCustomViewBinding textInputCustomViewBinding4 = this.binding;
                if (textInputCustomViewBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    textInputCustomViewBinding4 = null;
                }
                textInputCustomViewBinding4.tvDefaultHint.setVisibility(0);
                TextInputCustomViewBinding textInputCustomViewBinding5 = this.binding;
                if (textInputCustomViewBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    textInputCustomViewBinding5 = null;
                }
                textInputCustomViewBinding5.tvDefaultHint.setText(getContext().getString(R.string.please_choose) + " " + hintInput);
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                AppFuncSDKKt.toast$default(context, getContext().getString(R.string.please_choose) + " " + hintInput, false, 2, (Object) null);
                return false;
            }
            TextInputCustomViewBinding textInputCustomViewBinding6 = this.binding;
            if (textInputCustomViewBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                textInputCustomViewBinding6 = null;
            }
            textInputCustomViewBinding6.tvDefaultHint.setVisibility(0);
            TextInputCustomViewBinding textInputCustomViewBinding7 = this.binding;
            if (textInputCustomViewBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                textInputCustomViewBinding7 = null;
            }
            textInputCustomViewBinding7.tvDefaultHint.setText(getContext().getString(R.string.please_enter) + " " + hintInput);
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            AppFuncSDKKt.toast$default(context2, getContext().getString(R.string.please_enter) + " " + hintInput, false, 2, (Object) null);
            return false;
        }
        if (strCheckNull.length() > 0 && !isDateInput()) {
            if (length < Integer.parseInt(minLength) || length > Integer.parseInt(maxLength)) {
                TextInputCustomViewBinding textInputCustomViewBinding8 = this.binding;
                if (textInputCustomViewBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    textInputCustomViewBinding8 = null;
                }
                textInputCustomViewBinding8.tvDefaultHint.setVisibility(0);
                TextInputCustomViewBinding textInputCustomViewBinding9 = this.binding;
                if (textInputCustomViewBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    textInputCustomViewBinding9 = null;
                }
                textInputCustomViewBinding9.tvDefaultHint.setText(hintInput + " dài " + minLength + "-" + maxLength + " ký tự");
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                AppFuncSDKKt.toast$default(context3, hintInput + " dài " + minLength + "-" + maxLength + " ký tự", false, 2, (Object) null);
                return false;
            }
            if (Intrinsics.areEqual(typeInput, ConstantSDK.KeyInputType.PHONE_NUMBER) && !AppFuncSDKKt.isPhoneNumber(strCheckNull)) {
                TextInputCustomViewBinding textInputCustomViewBinding10 = this.binding;
                if (textInputCustomViewBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    textInputCustomViewBinding10 = null;
                }
                textInputCustomViewBinding10.tvDefaultHint.setVisibility(0);
                TextInputCustomViewBinding textInputCustomViewBinding11 = this.binding;
                if (textInputCustomViewBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    textInputCustomViewBinding11 = null;
                }
                textInputCustomViewBinding11.tvDefaultHint.setText(getContext().getString(R.string.phone_number_not_invalid));
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                String string = getContext().getString(R.string.phone_number_not_invalid);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                AppFuncSDKKt.toast$default(context4, string, false, 2, (Object) null);
                return false;
            }
            if (Intrinsics.areEqual(typeInput, ConstantSDK.KeyInputType.EMAIL) && !AppFuncSDKKt.isEmail(strCheckNull)) {
                TextInputCustomViewBinding textInputCustomViewBinding12 = this.binding;
                if (textInputCustomViewBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    textInputCustomViewBinding12 = null;
                }
                textInputCustomViewBinding12.tvDefaultHint.setVisibility(0);
                TextInputCustomViewBinding textInputCustomViewBinding13 = this.binding;
                if (textInputCustomViewBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    textInputCustomViewBinding13 = null;
                }
                textInputCustomViewBinding13.tvDefaultHint.setText(getContext().getString(R.string.email_not_invalid));
                Context context5 = getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                String string2 = getContext().getString(R.string.email_not_invalid);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                AppFuncSDKKt.toast$default(context5, string2, false, 2, (Object) null);
                return false;
            }
            TextInputCustomViewBinding textInputCustomViewBinding14 = this.binding;
            if (textInputCustomViewBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                textInputCustomViewBinding2 = textInputCustomViewBinding14;
            }
            textInputCustomViewBinding2.tvDefaultHint.setVisibility(4);
        } else {
            TextInputCustomViewBinding textInputCustomViewBinding15 = this.binding;
            if (textInputCustomViewBinding15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                textInputCustomViewBinding2 = textInputCustomViewBinding15;
            }
            textInputCustomViewBinding2.tvDefaultHint.setVisibility(4);
        }
        return true;
    }

    private final boolean isDateInput() {
        return Intrinsics.areEqual(this.inputRegister.getTypeInput(), ConstantSDK.KeyInputType.DATE);
    }
}
