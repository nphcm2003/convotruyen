package online.cmn.sdk.ui.main.activity;

import android.view.LayoutInflater;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.databinding.ActivityBannerSdkBinding;

/* JADX INFO: compiled from: BannerSDKActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class BannerSDKActivity$bindingInflater$1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityBannerSdkBinding> {
    public static final BannerSDKActivity$bindingInflater$1 INSTANCE = new BannerSDKActivity$bindingInflater$1();

    BannerSDKActivity$bindingInflater$1() {
        super(1, ActivityBannerSdkBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lonline/cmn/sdk/databinding/ActivityBannerSdkBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final ActivityBannerSdkBinding invoke(LayoutInflater p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ActivityBannerSdkBinding.inflate(p0);
    }
}
