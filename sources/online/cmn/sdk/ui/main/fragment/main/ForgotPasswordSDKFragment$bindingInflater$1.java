package online.cmn.sdk.ui.main.fragment.main;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.databinding.FragmentForgotPasswordSdkBinding;

/* JADX INFO: compiled from: ForgotPasswordSDKFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ForgotPasswordSDKFragment$bindingInflater$1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentForgotPasswordSdkBinding> {
    public static final ForgotPasswordSDKFragment$bindingInflater$1 INSTANCE = new ForgotPasswordSDKFragment$bindingInflater$1();

    ForgotPasswordSDKFragment$bindingInflater$1() {
        super(3, FragmentForgotPasswordSdkBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lonline/cmn/sdk/databinding/FragmentForgotPasswordSdkBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ FragmentForgotPasswordSdkBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
        return invoke(layoutInflater, viewGroup, bool.booleanValue());
    }

    public final FragmentForgotPasswordSdkBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return FragmentForgotPasswordSdkBinding.inflate(p0, viewGroup, z);
    }
}
