package online.cmn.sdk.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.internal.AnalyticsEvents;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import online.cmn.sdk.databinding.ViewManualCaptchaSdkBinding;

/* JADX INFO: compiled from: ManualCaptchaView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lonline/cmn/sdk/ui/views/ManualCaptchaView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", AnalyticsEvents.PARAMETER_LIKE_VIEW_STYLE, "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "currentCode", "binding", "Lonline/cmn/sdk/databinding/ViewManualCaptchaSdkBinding;", "checkCaptcha", "", "generateCode", "", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ManualCaptchaView extends LinearLayout {
    private ViewManualCaptchaSdkBinding binding;
    private int currentCode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ManualCaptchaView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ManualCaptchaView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManualCaptchaView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewManualCaptchaSdkBinding viewManualCaptchaSdkBindingInflate = ViewManualCaptchaSdkBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewManualCaptchaSdkBindingInflate, "inflate(...)");
        this.binding = viewManualCaptchaSdkBindingInflate;
        viewManualCaptchaSdkBindingInflate.btnRefresh.setOnClickListener(new View.OnClickListener() { // from class: online.cmn.sdk.ui.views.ManualCaptchaView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.generateCode();
            }
        });
        generateCode();
    }

    public /* synthetic */ ManualCaptchaView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final boolean checkCaptcha() {
        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) this.binding.edtCode.getText().toString()).toString());
        return intOrNull != null && this.currentCode == intOrNull.intValue();
    }

    public final void generateCode() {
        this.currentCode = Random.INSTANCE.nextInt(0, 999);
        this.binding.tvCode.setText(StringsKt.padStart(String.valueOf(this.currentCode), 3, '0'));
        this.binding.edtCode.setText("");
    }
}
