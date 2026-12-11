package online.cmn.sdk.fcm;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.media.RingtoneManager;
import android.os.Build;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.facebook.internal.Utility$$ExternalSyntheticApiModelOutline0;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.onesignal.core.internal.database.impl.OneSignalDbContract;
import com.onesignal.notifications.internal.common.NotificationFormatHelper;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.path.PathTreeWalk$$ExternalSyntheticApiModelOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import online.cmn.sdk.R;
import online.cmn.sdk.data.manager.SessionManagerSDK;
import online.cmn.sdk.data.model.NotificationModel;
import online.cmn.sdk.ui.main.activity.NotificationSDKActivity;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.ConstantSDK;
import org.json.JSONObject;

/* JADX INFO: compiled from: MyFirebaseMessagingServiceSDK.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0007H\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0007H\u0002J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lonline/cmn/sdk/fcm/MyFirebaseMessagingServiceSDK;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "<init>", "()V", "isOneSignal", "", "TAG", "", "onMessageReceived", "", "remoteMessage", "Lcom/google/firebase/messaging/RemoteMessage;", "onNewToken", "token", "sendRegistrationToServer", "sendNotification", "fcmModel", "Lonline/cmn/sdk/data/model/NotificationModel;", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyFirebaseMessagingServiceSDK extends FirebaseMessagingService {
    public static final String KEY_DATA_NOTIFICATION = "DataNotification";
    private boolean isOneSignal = true;
    private final String TAG = "MyFirebaseMsgService";

    private final void sendRegistrationToServer(String token) {
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(RemoteMessage remoteMessage) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        if (!new JSONObject(remoteMessage.getData()).has(NotificationFormatHelper.PAYLOAD_OS_ROOT_CUSTOM)) {
            this.isOneSignal = false;
        }
        if (this.isOneSignal) {
            return;
        }
        try {
            if (SessionManagerSDK.INSTANCE.getInstance().getSessionIsDebugAPI()) {
                Log.d(ConstantSDK.LOG_TAG, "FirebaseMessagingService - From: " + remoteMessage.getFrom());
            }
        } catch (Exception e) {
            Log.d(ConstantSDK.LOG_TAG_ERROR, "onMessageReceived: " + e.getMessage());
        }
        Map<String, String> data = remoteMessage.getData();
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        if (!data.isEmpty()) {
            try {
                if (SessionManagerSDK.INSTANCE.getInstance().getSessionIsDebugAPI()) {
                    Log.d(ConstantSDK.LOG_TAG, "Message data payload: " + remoteMessage.getData());
                }
            } catch (Exception e2) {
                Log.d(ConstantSDK.LOG_TAG_ERROR, "onMessageReceived: " + e2.getMessage());
            }
            try {
                Map<String, String> data2 = remoteMessage.getData();
                Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                jSONObject = new JSONObject(data2);
            } catch (Throwable th) {
                th.printStackTrace();
                jSONObject = null;
            }
            if (jSONObject != null) {
                String string = jSONObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (string.length() > 0) {
                    Json jsonParser = AppFuncSDKKt.getJsonParser();
                    KSerializer<Object> kSerializerSerializer = SerializersKt.serializer(jsonParser.getSerializersModule(), Reflection.typeOf(NotificationModel.class));
                    if (kSerializerSerializer != null) {
                        sendNotification((NotificationModel) jsonParser.decodeFromString(kSerializerSerializer, string));
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.serialization.KSerializer<T>");
                }
                Log.d(ConstantSDK.LOG_TAG_ERROR, "Message data payload: Empty");
                return;
            }
            return;
        }
        Log.d(ConstantSDK.LOG_TAG_ERROR, "Message data payload: Empty");
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        Log.d(this.TAG, "Refreshed token: " + token);
        sendRegistrationToServer(token);
    }

    private final void sendNotification(NotificationModel fcmModel) {
        try {
            if (SessionManagerSDK.INSTANCE.getInstance().getSessionIsDebugAPI()) {
                Log.d(ConstantSDK.LOG_TAG, "Notification data: " + fcmModel);
            }
        } catch (Exception e) {
            Log.d(ConstantSDK.LOG_TAG_ERROR, "sendNotification: " + e.getMessage());
        }
        Intent intent = new Intent(getBaseContext(), (Class<?>) NotificationSDKActivity.class);
        intent.addFlags(603979776);
        Json jsonParser = AppFuncSDKKt.getJsonParser();
        KSerializer<Object> kSerializerSerializer = SerializersKt.serializer(jsonParser.getSerializersModule(), Reflection.typeOf(NotificationModel.class));
        if (kSerializerSerializer != null) {
            intent.putExtra("DataNotification", jsonParser.encodeToString(kSerializerSerializer, fcmModel));
            MyFirebaseMessagingServiceSDK myFirebaseMessagingServiceSDK = this;
            PendingIntent activity = PendingIntent.getActivity(myFirebaseMessagingServiceSDK, 0, intent, Build.VERSION.SDK_INT >= 31 ? 1140850688 : 1073741824);
            String string = getString(R.string.default_notification_channel_id);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            NotificationCompat.Builder group = new NotificationCompat.Builder(myFirebaseMessagingServiceSDK, string).setContentTitle(fcmModel.getTitle()).setContentText(fcmModel.getContent()).setStyle(new NotificationCompat.BigTextStyle().bigText(fcmModel.getContent())).setSmallIcon(R.drawable.ic_notification_sdk).setColor(ContextCompat.getColor(getBaseContext(), R.color.colorNotification)).setAutoCancel(true).setPriority(2).setSound(RingtoneManager.getDefaultUri(2)).setContentIntent(activity).setGroup("groupKey");
            Intrinsics.checkNotNullExpressionValue(group, "setGroup(...)");
            Object systemService = getSystemService(OneSignalDbContract.NotificationTable.TABLE_NAME);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager notificationManager = (NotificationManager) systemService;
            if (Build.VERSION.SDK_INT >= 26) {
                PathTreeWalk$$ExternalSyntheticApiModelOutline0.m1760m();
                notificationManager.createNotificationChannel(Utility$$ExternalSyntheticApiModelOutline0.m(string, getString(R.string.channel_title), 4));
            }
            notificationManager.notify(fcmModel.getId(), group.build());
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.serialization.KSerializer<T>");
    }
}
