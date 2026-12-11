package online.cmn.sdk.ui.main.activity;

import android.view.LayoutInflater;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.databinding.ActivityNotificationSdkBinding;

/* JADX INFO: compiled from: NotificationSDKActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class NotificationSDKActivity$bindingInflater$1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityNotificationSdkBinding> {
    public static final NotificationSDKActivity$bindingInflater$1 INSTANCE = new NotificationSDKActivity$bindingInflater$1();

    NotificationSDKActivity$bindingInflater$1() {
        super(1, ActivityNotificationSdkBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lonline/cmn/sdk/databinding/ActivityNotificationSdkBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final ActivityNotificationSdkBinding invoke(LayoutInflater p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ActivityNotificationSdkBinding.inflate(p0);
    }
}
