package online.cmn.sdk.ui.main.activity;

import android.view.LayoutInflater;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.databinding.ActivityMainSdkBinding;

/* JADX INFO: compiled from: MainSDKActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class MainSDKActivity$bindingInflater$1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityMainSdkBinding> {
    public static final MainSDKActivity$bindingInflater$1 INSTANCE = new MainSDKActivity$bindingInflater$1();

    MainSDKActivity$bindingInflater$1() {
        super(1, ActivityMainSdkBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lonline/cmn/sdk/databinding/ActivityMainSdkBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final ActivityMainSdkBinding invoke(LayoutInflater p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ActivityMainSdkBinding.inflate(p0);
    }
}
