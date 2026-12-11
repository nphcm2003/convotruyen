package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.databinding.FragmentVerifyPhoneSdkBinding;

/* JADX INFO: compiled from: VerifyPhoneSDKFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class VerifyPhoneSDKFragment$bindingInflater$1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentVerifyPhoneSdkBinding> {
    public static final VerifyPhoneSDKFragment$bindingInflater$1 INSTANCE = new VerifyPhoneSDKFragment$bindingInflater$1();

    VerifyPhoneSDKFragment$bindingInflater$1() {
        super(3, FragmentVerifyPhoneSdkBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lonline/cmn/sdk/databinding/FragmentVerifyPhoneSdkBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ FragmentVerifyPhoneSdkBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
        return invoke(layoutInflater, viewGroup, bool.booleanValue());
    }

    public final FragmentVerifyPhoneSdkBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return FragmentVerifyPhoneSdkBinding.inflate(p0, viewGroup, z);
    }
}
