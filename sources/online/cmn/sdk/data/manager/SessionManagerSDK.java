package online.cmn.sdk.data.manager;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.data.model.ChargeToGameModel;
import online.cmn.sdk.data.model.DataVerifyModel;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.HashUtilsSDK;

/* JADX INFO: compiled from: SessionManagerSDK.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 <2\u00020\u0001:\u0002;<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010.\u001a\u00020\r2\b\u0010/\u001a\u0004\u0018\u00010\u000bJ\u0006\u00100\u001a\u00020\rJ\u000e\u00101\u001a\u00020\r2\u0006\u00102\u001a\u00020(J\u0006\u0010:\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R$\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u000e\u0010\u001c\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R$\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R$\u0010#\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R\u000e\u0010&\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R0\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020(0'8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u000e\u00103\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R$\u00105\u001a\u0002042\u0006\u0010\u0011\u001a\u0002048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006="}, d2 = {"Lonline/cmn/sdk/data/manager/SessionManagerSDK;", "", "<init>", "()V", "mPref", "Landroid/content/SharedPreferences;", "mEditor", "Landroid/content/SharedPreferences$Editor;", "mGson", "Lcom/google/gson/Gson;", "PREF_NAME", "", "init", "", "context", "Landroid/content/Context;", "dataIsDebugAPI", "value", "", "sessionIsDebugAPI", "getSessionIsDebugAPI", "()Z", "setSessionIsDebugAPI", "(Z)V", "dataIsFirstLogin", "sessionIsFirstLogin", "getSessionIsFirstLogin", "setSessionIsFirstLogin", "dataReferrer", "sessionDataReferrer", "getSessionDataReferrer", "()Ljava/lang/String;", "setSessionDataReferrer", "(Ljava/lang/String;)V", "dataCPCode", "sessionDataCPCode", "getSessionDataCPCode", "setSessionDataCPCode", "chargeToGame", "", "Lonline/cmn/sdk/data/model/ChargeToGameModel;", "sessionChargeToGame", "getSessionChargeToGame", "()Ljava/util/List;", "setSessionChargeToGame", "(Ljava/util/List;)V", "handleDeleteItemChargeToGame", "orderID", "handleClearAllItemChargeToGame", "handleAddItemChargeToGame", "itemChargeToGame", "dataVerify", "Lonline/cmn/sdk/data/model/DataVerifyModel;", "sessionDataVerify", "getSessionDataVerify", "()Lonline/cmn/sdk/data/model/DataVerifyModel;", "setSessionDataVerify", "(Lonline/cmn/sdk/data/model/DataVerifyModel;)V", "clearSessionVerify", "Holder", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SessionManagerSDK {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private SharedPreferences.Editor mEditor;
    private Gson mGson;
    private SharedPreferences mPref;
    private final String PREF_NAME = "SessionManager";
    private final String dataIsDebugAPI = "SessionIsDebugAPI";
    private final String dataIsFirstLogin = "SessionIsFirstLogin";
    private final String dataReferrer = "SessionDataReferrer";
    private final String dataCPCode = "SessionDataCPCode";
    private final String chargeToGame = "SessionChargeToGame";
    private final String dataVerify = "SessionDataVerify";

    @JvmStatic
    public static final SessionManagerSDK getInstance() {
        return INSTANCE.getInstance();
    }

    /* JADX INFO: compiled from: SessionManagerSDK.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\b\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lonline/cmn/sdk/data/manager/SessionManagerSDK$Holder;", "", "<init>", "()V", "INSTANCE", "Lonline/cmn/sdk/data/manager/SessionManagerSDK;", "getINSTANCE", "()Lonline/cmn/sdk/data/manager/SessionManagerSDK;", "INSTANCE$1", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Holder {
        public static final Holder INSTANCE = new Holder();

        /* JADX INFO: renamed from: INSTANCE$1, reason: from kotlin metadata */
        private static final SessionManagerSDK INSTANCE = new SessionManagerSDK();

        private Holder() {
        }

        public final SessionManagerSDK getINSTANCE() {
            return INSTANCE;
        }
    }

    /* JADX INFO: compiled from: SessionManagerSDK.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lonline/cmn/sdk/data/manager/SessionManagerSDK$Companion;", "", "<init>", "()V", "getInstance", "Lonline/cmn/sdk/data/manager/SessionManagerSDK;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final SessionManagerSDK getInstance() {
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

    public final boolean getSessionIsDebugAPI() {
        SharedPreferences sharedPreferences = this.mPref;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPref");
            sharedPreferences = null;
        }
        return sharedPreferences.getBoolean(this.dataIsDebugAPI, false);
    }

    public final void setSessionIsDebugAPI(boolean z) {
        SharedPreferences.Editor editor = this.mEditor;
        SharedPreferences.Editor editor2 = null;
        if (editor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditor");
            editor = null;
        }
        editor.putBoolean(this.dataIsDebugAPI, z);
        SharedPreferences.Editor editor3 = this.mEditor;
        if (editor3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditor");
        } else {
            editor2 = editor3;
        }
        editor2.commit();
    }

    public final boolean getSessionIsFirstLogin() {
        SharedPreferences sharedPreferences = this.mPref;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPref");
            sharedPreferences = null;
        }
        return sharedPreferences.getBoolean(this.dataIsFirstLogin, true);
    }

    public final void setSessionIsFirstLogin(boolean z) {
        SharedPreferences.Editor editor = this.mEditor;
        SharedPreferences.Editor editor2 = null;
        if (editor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditor");
            editor = null;
        }
        editor.putBoolean(this.dataIsFirstLogin, z);
        SharedPreferences.Editor editor3 = this.mEditor;
        if (editor3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditor");
        } else {
            editor2 = editor3;
        }
        editor2.commit();
    }

    public final String getSessionDataReferrer() {
        SharedPreferences sharedPreferences = this.mPref;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPref");
            sharedPreferences = null;
        }
        return AppFuncSDKKt.checkNull(sharedPreferences.getString(this.dataReferrer, ""));
    }

    public final void setSessionDataReferrer(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferences.Editor editor = this.mEditor;
        SharedPreferences.Editor editor2 = null;
        if (editor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditor");
            editor = null;
        }
        editor.putString(this.dataReferrer, value);
        SharedPreferences.Editor editor3 = this.mEditor;
        if (editor3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditor");
        } else {
            editor2 = editor3;
        }
        editor2.commit();
    }

    public final String getSessionDataCPCode() {
        SharedPreferences sharedPreferences = this.mPref;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPref");
            sharedPreferences = null;
        }
        return AppFuncSDKKt.checkNull(sharedPreferences.getString(this.dataCPCode, ""));
    }

    public final void setSessionDataCPCode(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferences.Editor editor = this.mEditor;
        SharedPreferences.Editor editor2 = null;
        if (editor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditor");
            editor = null;
        }
        editor.putString(this.dataCPCode, value);
        SharedPreferences.Editor editor3 = this.mEditor;
        if (editor3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditor");
        } else {
            editor2 = editor3;
        }
        editor2.commit();
    }

    public final List<ChargeToGameModel> getSessionChargeToGame() {
        SharedPreferences sharedPreferences = this.mPref;
        Gson gson = null;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPref");
            sharedPreferences = null;
        }
        String string = sharedPreferences.getString(this.chargeToGame, "");
        String str = string;
        if (str == null || str.length() == 0) {
            return new ArrayList();
        }
        Type type = new TypeToken<List<? extends ChargeToGameModel>>() { // from class: online.cmn.sdk.data.manager.SessionManagerSDK$sessionChargeToGame$typeToken$1
        }.getType();
        Gson gson2 = this.mGson;
        if (gson2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGson");
        } else {
            gson = gson2;
        }
        Object objFromJson = gson.fromJson(HashUtilsSDK.INSTANCE.decryptAES(string), type);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (List) objFromJson;
    }

    public final void setSessionChargeToGame(List<ChargeToGameModel> value) {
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
            editor2.putString(this.chargeToGame, null);
        } else {
            SharedPreferences.Editor editor3 = this.mEditor;
            if (editor3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditor");
                editor3 = null;
            }
            editor3.putString(this.chargeToGame, HashUtilsSDK.INSTANCE.encryptAES(json));
        }
        SharedPreferences.Editor editor4 = this.mEditor;
        if (editor4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditor");
        } else {
            editor = editor4;
        }
        editor.commit();
    }

    public final void handleDeleteItemChargeToGame(String orderID) {
        List<ChargeToGameModel> sessionChargeToGame = getSessionChargeToGame();
        if (orderID != null) {
            Iterator<T> it = sessionChargeToGame.iterator();
            int i = 0;
            while (it.hasNext()) {
                int i2 = i + 1;
                if (Intrinsics.areEqual(orderID, ((ChargeToGameModel) it.next()).getOrderID())) {
                    sessionChargeToGame.remove(i);
                    break;
                }
                i = i2;
            }
        } else {
            sessionChargeToGame.clear();
        }
        setSessionChargeToGame(sessionChargeToGame);
    }

    public final void handleClearAllItemChargeToGame() {
        getSessionChargeToGame().clear();
        setSessionChargeToGame(new ArrayList());
    }

    public final void handleAddItemChargeToGame(ChargeToGameModel itemChargeToGame) {
        Intrinsics.checkNotNullParameter(itemChargeToGame, "itemChargeToGame");
        List<ChargeToGameModel> sessionChargeToGame = getSessionChargeToGame();
        Iterator<T> it = sessionChargeToGame.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            if (Intrinsics.areEqual(((ChargeToGameModel) it.next()).getOrderID(), itemChargeToGame.getOrderID())) {
                sessionChargeToGame.set(i, itemChargeToGame);
                setSessionChargeToGame(sessionChargeToGame);
            }
            i = i2;
        }
        sessionChargeToGame.add(itemChargeToGame);
        setSessionChargeToGame(sessionChargeToGame);
    }

    public final DataVerifyModel getSessionDataVerify() {
        SharedPreferences sharedPreferences = this.mPref;
        Gson gson = null;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPref");
            sharedPreferences = null;
        }
        String string = sharedPreferences.getString(this.dataVerify, "");
        String str = string;
        if (str == null || str.length() == 0) {
            return new DataVerifyModel(0, 0, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
        }
        Gson gson2 = this.mGson;
        if (gson2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGson");
        } else {
            gson = gson2;
        }
        Object objFromJson = gson.fromJson(string, (Class<Object>) DataVerifyModel.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (DataVerifyModel) objFromJson;
    }

    public final void setSessionDataVerify(DataVerifyModel value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Gson gson = this.mGson;
        SharedPreferences.Editor editor = null;
        if (gson == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGson");
            gson = null;
        }
        String json = gson.toJson(value);
        SharedPreferences.Editor editor2 = this.mEditor;
        if (editor2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditor");
            editor2 = null;
        }
        editor2.putString(this.dataVerify, json);
        SharedPreferences.Editor editor3 = this.mEditor;
        if (editor3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditor");
        } else {
            editor = editor3;
        }
        editor.commit();
    }

    public final void clearSessionVerify() {
        SharedPreferences.Editor editor = this.mEditor;
        SharedPreferences.Editor editor2 = null;
        if (editor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditor");
            editor = null;
        }
        editor.remove(this.dataVerify);
        SharedPreferences.Editor editor3 = this.mEditor;
        if (editor3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditor");
        } else {
            editor2 = editor3;
        }
        editor2.apply();
    }
}
