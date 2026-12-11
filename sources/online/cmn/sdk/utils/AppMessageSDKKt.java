package online.cmn.sdk.utils;

import android.app.Activity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppMessageSDK.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0002\u001a)\u0010\u0000\u001a\u00020\u0005*\u00020\u00022\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\b\tH\u0086\bø\u0001\u0000\u001a)\u0010\u0003\u001a\u00020\u0005*\u00020\u00022\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\b\tH\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b"}, d2 = {"showMessage", "Lonline/cmn/sdk/utils/AppMessage$ShowMessage$Builder;", "Landroid/app/Activity;", "showMessageConfirm", "Lonline/cmn/sdk/utils/AppMessage$ShowMessageConfirm$Builder;", "", "block", "Lkotlin/Function1;", "Lonline/cmn/sdk/utils/AppMessage$ShowMessage;", "Lkotlin/ExtensionFunctionType;", "Lonline/cmn/sdk/utils/AppMessage$ShowMessageConfirm;", "sdk_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AppMessageSDKKt {
    public static final AppMessage.ShowMessage.Builder showMessage(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        return new AppMessage.ShowMessage.Builder(activity, null, null, null, null, 30, null);
    }

    public static final AppMessage.ShowMessageConfirm.Builder showMessageConfirm(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        return new AppMessage.ShowMessageConfirm.Builder(activity, null, null, false, null, null, null, 126, null);
    }

    public static final void showMessage(Activity activity, Function1<? super AppMessage.ShowMessage, Unit> block) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        AppMessage.ShowMessage showMessage = new AppMessage.ShowMessage(activity, null, null, null, null, 30, null);
        block.invoke(showMessage);
        showMessage.show();
    }

    public static final void showMessageConfirm(Activity activity, Function1<? super AppMessage.ShowMessageConfirm, Unit> block) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        AppMessage.ShowMessageConfirm showMessageConfirm = new AppMessage.ShowMessageConfirm(activity, null, null, null, null, null, 62, null);
        block.invoke(showMessageConfirm);
        showMessageConfirm.show();
    }
}
