package online.cmn.sdk.ui.main.fragment.main;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.databinding.FragmentLoginAccountSdkBinding;

/* JADX INFO: compiled from: LoginAccountSDKFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class LoginAccountSDKFragment$bindingInflater$1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentLoginAccountSdkBinding> {
    public static final LoginAccountSDKFragment$bindingInflater$1 INSTANCE = new LoginAccountSDKFragment$bindingInflater$1();

    LoginAccountSDKFragment$bindingInflater$1() {
        super(3, FragmentLoginAccountSdkBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lonline/cmn/sdk/databinding/FragmentLoginAccountSdkBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ FragmentLoginAccountSdkBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
        return invoke(layoutInflater, viewGroup, bool.booleanValue());
    }

    public final FragmentLoginAccountSdkBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return FragmentLoginAccountSdkBinding.inflate(p0, viewGroup, z);
    }
}
