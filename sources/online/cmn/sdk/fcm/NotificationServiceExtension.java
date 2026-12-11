package online.cmn.sdk.fcm;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.onesignal.OneSignal;
import com.onesignal.notifications.INotificationReceivedEvent;
import com.onesignal.notifications.INotificationServiceExtension;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.utils.ConstantSDK;

/* JADX INFO: compiled from: NotificationServiceExtension.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lonline/cmn/sdk/fcm/NotificationServiceExtension;", "Lcom/onesignal/notifications/INotificationServiceExtension;", "<init>", "()V", "onNotificationReceived", "", NotificationCompat.CATEGORY_EVENT, "Lcom/onesignal/notifications/INotificationReceivedEvent;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NotificationServiceExtension implements INotificationServiceExtension {
    @Override // com.onesignal.notifications.INotificationServiceExtension
    public void onNotificationReceived(INotificationReceivedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Log.d(ConstantSDK.LOG_TAG, "onNotificationReceived do addClickListener");
        OneSignal.getNotifications().mo474addClickListener(new MyNotificationOpenedHandler(event.getContext()));
    }
}
