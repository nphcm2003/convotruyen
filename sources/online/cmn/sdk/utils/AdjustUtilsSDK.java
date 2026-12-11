package online.cmn.sdk.utils;

import android.util.Log;
import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdjustUtilsSDK.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J \u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007¨\u0006\f"}, d2 = {"Lonline/cmn/sdk/utils/AdjustUtilsSDK;", "", "<init>", "()V", "adjustTrackEvent", "", "eventToken", "", "adjustTrackEventTotalPaymentSuccess", "revenue", "", "userId", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdjustUtilsSDK {
    public static final AdjustUtilsSDK INSTANCE = new AdjustUtilsSDK();

    private AdjustUtilsSDK() {
    }

    public final void adjustTrackEvent(String eventToken) {
        Intrinsics.checkNotNullParameter(eventToken, "eventToken");
        Log.d(ConstantSDK.LOG_TAG_ADJUST, "AdjustEvent: Token = " + eventToken);
        Adjust.trackEvent(new AdjustEvent(eventToken));
    }

    public final void adjustTrackEventTotalPaymentSuccess(String eventToken, double revenue, String userId) {
        Intrinsics.checkNotNullParameter(eventToken, "eventToken");
        Log.d(ConstantSDK.LOG_TAG_ADJUST, "AdjustEvent: Token = " + eventToken);
        AdjustEvent adjustEvent = new AdjustEvent(eventToken);
        adjustEvent.setRevenue(revenue, "vnd");
        adjustEvent.addCallbackParameter("userId", AppFuncSDKKt.checkNull(userId));
        Adjust.trackEvent(adjustEvent);
    }
}
