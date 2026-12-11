package online.cmn.sdk.fcm;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.google.gson.Gson;
import com.onesignal.notifications.INotificationClickEvent;
import com.onesignal.notifications.INotificationClickListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import online.cmn.sdk.data.model.NotificationModel;
import online.cmn.sdk.ui.main.activity.NotificationSDKActivity;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.ConstantSDK;
import org.json.JSONObject;

/* JADX INFO: compiled from: MyNotificationOpenedHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lonline/cmn/sdk/fcm/MyNotificationOpenedHandler;", "Lcom/onesignal/notifications/INotificationClickListener;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "onClick", "", NotificationCompat.CATEGORY_EVENT, "Lcom/onesignal/notifications/INotificationClickEvent;", "sendNotification", "fcmModel", "Lonline/cmn/sdk/data/model/NotificationModel;", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyNotificationOpenedHandler implements INotificationClickListener {
    public static final String KEY_DATA_NOTIFICATION = "DataNotification";
    private final Context context;

    public MyNotificationOpenedHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.onesignal.notifications.INotificationClickListener
    public void onClick(INotificationClickEvent event) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            jSONObject = new JSONObject(event.getNotification().getRawPayload());
        } catch (Throwable th) {
            th.printStackTrace();
            jSONObject = null;
        }
        if (jSONObject != null) {
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (string.length() > 0) {
                Object objFromJson = new Gson().fromJson(string, (Class<Object>) NotificationModel.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                sendNotification((NotificationModel) objFromJson);
            }
        }
        Log.d(ConstantSDK.LOG_TAG, "notificationOpened");
    }

    private final void sendNotification(NotificationModel fcmModel) {
        Intent intent = new Intent(this.context, (Class<?>) NotificationSDKActivity.class);
        Json jsonParser = AppFuncSDKKt.getJsonParser();
        KSerializer<Object> kSerializerSerializer = SerializersKt.serializer(jsonParser.getSerializersModule(), Reflection.typeOf(NotificationModel.class));
        if (kSerializerSerializer != null) {
            intent.putExtra("DataNotification", jsonParser.encodeToString(kSerializerSerializer, fcmModel));
            intent.addFlags(872415232);
            this.context.startActivity(intent);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.serialization.KSerializer<T>");
    }
}
