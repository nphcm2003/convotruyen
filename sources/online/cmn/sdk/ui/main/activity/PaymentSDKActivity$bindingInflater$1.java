package online.cmn.sdk.ui.main.activity;

import android.view.LayoutInflater;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.databinding.ActivityPaymentSdkBinding;

/* JADX INFO: compiled from: PaymentSDKActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class PaymentSDKActivity$bindingInflater$1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityPaymentSdkBinding> {
    public static final PaymentSDKActivity$bindingInflater$1 INSTANCE = new PaymentSDKActivity$bindingInflater$1();

    PaymentSDKActivity$bindingInflater$1() {
        super(1, ActivityPaymentSdkBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lonline/cmn/sdk/databinding/ActivityPaymentSdkBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final ActivityPaymentSdkBinding invoke(LayoutInflater p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ActivityPaymentSdkBinding.inflate(p0);
    }
}
