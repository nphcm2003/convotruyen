package online.cmn.sdk.data.manager;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.data.model.SessionChargeModel;

/* JADX INFO: compiled from: SessionDataChargeSDK.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00192\u00020\u0001:\u0002\u0018\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lonline/cmn/sdk/data/manager/SessionDataChargeSDK;", "", "<init>", "()V", "mPref", "Landroid/content/SharedPreferences;", "mEditor", "Landroid/content/SharedPreferences$Editor;", "mGson", "Lcom/google/gson/Gson;", "PREF_NAME", "", "init", "", "context", "Landroid/content/Context;", "dataCharge", "value", "Lonline/cmn/sdk/data/model/SessionChargeModel;", "sessionDataCharge", "getSessionDataCharge", "()Lonline/cmn/sdk/data/model/SessionChargeModel;", "setSessionDataCharge", "(Lonline/cmn/sdk/data/model/SessionChargeModel;)V", "Holder", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SessionDataChargeSDK {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String PREF_NAME = "SessionDataCharge";
    private final String dataCharge = "SessionDataCharge";
    private SharedPreferences.Editor mEditor;
    private Gson mGson;
    private SharedPreferences mPref;

    @JvmStatic
    public static final SessionDataChargeSDK getInstance() {
        return INSTANCE.getInstance();
    }

    /* JADX INFO: compiled from: SessionDataChargeSDK.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\b\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lonline/cmn/sdk/data/manager/SessionDataChargeSDK$Holder;", "", "<init>", "()V", "INSTANCE", "Lonline/cmn/sdk/data/manager/SessionDataChargeSDK;", "getINSTANCE", "()Lonline/cmn/sdk/data/manager/SessionDataChargeSDK;", "INSTANCE$1", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Holder {
        public static final Holder INSTANCE = new Holder();

        /* JADX INFO: renamed from: INSTANCE$1, reason: from kotlin metadata */
        private static final SessionDataChargeSDK INSTANCE = new SessionDataChargeSDK();

        private Holder() {
        }

        public final SessionDataChargeSDK getINSTANCE() {
            return INSTANCE;
        }
    }

    /* JADX INFO: compiled from: SessionDataChargeSDK.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lonline/cmn/sdk/data/manager/SessionDataChargeSDK$Companion;", "", "<init>", "()V", "getInstance", "Lonline/cmn/sdk/data/manager/SessionDataChargeSDK;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final SessionDataChargeSDK getInstance() {
            return Holder.INSTANCE.getINSTANCE();
        }
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(this.PREF_NAME, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.mPref = sharedPreferences;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPref");
            sharedPreferences = null;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
        this.mEditor = editorEdit;
        this.mGson = new Gson();
    }

    public final SessionChargeModel getSessionDataCharge() {
        SharedPreferences sharedPreferences = this.mPref;
        Gson gson = null;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPref");
            sharedPreferences = null;
        }
        String string = sharedPreferences.getString(this.dataCharge, "");
        String str = string;
        if (str == null || str.length() == 0) {
            return new SessionChargeModel((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 127, (DefaultConstructorMarker) null);
        }
        Gson gson2 = this.mGson;
        if (gson2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGson");
        } else {
            gson = gson2;
        }
        Object objFromJson = gson.fromJson(string, (Class<Object>) SessionChargeModel.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (SessionChargeModel) objFromJson;
    }

    public final void setSessionDataCharge(SessionChargeModel value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Gson gson = this.mGson;
        SharedPreferences.Editor editor = null;
        if (gson == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGson");
            gson = null;
        }
        String json = gson.toJson(value);
        String str = json;
        if (str == null || str.length() == 0) {
            SharedPreferences.Editor editor2 = this.mEditor;
            if (editor2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditor");
                editor2 = null;
            }
            editor2.putString(this.dataCharge, null);
        } else {
            SharedPreferences.Editor editor3 = this.mEditor;
            if (editor3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditor");
                editor3 = null;
            }
            editor3.putString(this.dataCharge, json);
        }
        SharedPreferences.Editor editor4 = this.mEditor;
        if (editor4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditor");
        } else {
            editor = editor4;
        }
        editor.commit();
    }
}
