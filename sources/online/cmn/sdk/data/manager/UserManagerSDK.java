package online.cmn.sdk.data.manager;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.facebook.login.LoginManager;
import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.data.model.ConfigModel;
import online.cmn.sdk.data.model.InputRegisterModel;
import online.cmn.sdk.data.model.UserModel;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.ConstantSDK;
import online.cmn.sdk.utils.HashUtilsSDK;

/* JADX INFO: compiled from: UserManagerSDK.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010J\u0006\u0010\u0012\u001a\u00020\rJ\u0006\u0010\u0013\u001a\u00020\u000bJ\u000e\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000bJ\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0017J\u000e\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cJ\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cJ\u0006\u0010\u001e\u001a\u00020\rJ\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020 J\u0006\u0010#\u001a\u00020\u000bJ\u000e\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u000bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lonline/cmn/sdk/data/manager/UserManagerSDK;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "gson", "Lcom/google/gson/Gson;", "isLogged", "", "logout", "", "storeUser", "user", "Lonline/cmn/sdk/data/model/UserModel;", "getUser", "clearUser", "getNeedSyncAccountStatus", "storeNeedSyncAccountStatus", "isPlayNow", "getUserNameLoginLast", "", "storeUserNameLoginLast", "userName", "storeConfig", "config", "Lonline/cmn/sdk/data/model/ConfigModel;", "getConfig", "clearConfig", "getLoginFailStatus", "", "storeLoginFailStatus", "i", "getLoginPlayNowStatus", "storeLoginPlayNowStatus", "isLogin", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UserManagerSDK {
    private static final String KEY_SHARED_PREFERENCES_CONFIG = "config-sdk";
    private static final String KEY_SHARED_PREFERENCES_LOGIN_FAIL = "login-fail";
    private static final String KEY_SHARED_PREFERENCES_LOGIN_PLAY_NOW = "login-play-now";
    private static final String KEY_SHARED_PREFERENCES_LOG_DEBUG = "log-debug";
    private static final String KEY_SHARED_PREFERENCES_NEED_SYNC_ACCOUNT_STATUS = "need-sync-account-status";
    private static final String KEY_SHARED_PREFERENCES_SDK = "user-manager-sdk";
    private static final String KEY_SHARED_PREFERENCES_USER = "user-sdk";
    private static final String KEY_USERNAME_LOGIN_LAST = "user-login_last";
    private final Gson gson;
    private final SharedPreferences sharedPreferences;

    public UserManagerSDK(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(KEY_SHARED_PREFERENCES_SDK, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.sharedPreferences = sharedPreferences;
        this.gson = new Gson();
    }

    public final boolean isLogged() {
        try {
            return ((UserModel) this.gson.fromJson(HashUtilsSDK.INSTANCE.decryptAES(this.sharedPreferences.getString(KEY_SHARED_PREFERENCES_USER, null)), UserModel.class)) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void logout() {
        try {
            LoginManager.INSTANCE.getInstance().logOut();
            clearUser();
            SessionManagerSDK.INSTANCE.getInstance().setSessionIsFirstLogin(false);
        } catch (Exception e) {
            Log.d(ConstantSDK.LOG_TAG_ERROR, AppFuncSDKKt.checkNull(e.getMessage()));
        }
    }

    public final void storeUser(UserModel user) {
        Intrinsics.checkNotNullParameter(user, "user");
        String json = this.gson.toJson(user);
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        HashUtilsSDK hashUtilsSDK = HashUtilsSDK.INSTANCE;
        Intrinsics.checkNotNull(json);
        editorEdit.putString(KEY_SHARED_PREFERENCES_USER, hashUtilsSDK.encryptAES(json)).apply();
    }

    public final UserModel getUser() {
        return (UserModel) this.gson.fromJson(HashUtilsSDK.INSTANCE.decryptAES(this.sharedPreferences.getString(KEY_SHARED_PREFERENCES_USER, null)), UserModel.class);
    }

    public final void clearUser() {
        this.sharedPreferences.edit().remove(KEY_SHARED_PREFERENCES_USER).commit();
    }

    public final boolean getNeedSyncAccountStatus() {
        return this.sharedPreferences.getBoolean(KEY_SHARED_PREFERENCES_NEED_SYNC_ACCOUNT_STATUS, true);
    }

    public final void storeNeedSyncAccountStatus(boolean isPlayNow) {
        this.sharedPreferences.edit().putBoolean(KEY_SHARED_PREFERENCES_NEED_SYNC_ACCOUNT_STATUS, isPlayNow).apply();
    }

    public final String getUserNameLoginLast() {
        return AppFuncSDKKt.checkNull(this.sharedPreferences.getString(KEY_USERNAME_LOGIN_LAST, ""));
    }

    public final void storeUserNameLoginLast(String userName) {
        Intrinsics.checkNotNullParameter(userName, "userName");
        this.sharedPreferences.edit().putString(KEY_USERNAME_LOGIN_LAST, userName).apply();
    }

    public final void storeConfig(ConfigModel config) {
        Intrinsics.checkNotNullParameter(config, "config");
        for (InputRegisterModel inputRegisterModel : config.getInputRegister()) {
            if (inputRegisterModel.getDataJsElement() != null) {
                inputRegisterModel.setData(String.valueOf(inputRegisterModel.getDataJsElement()));
            }
            inputRegisterModel.setDataJsElement(null);
        }
        String json = this.gson.toJson(config);
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        HashUtilsSDK hashUtilsSDK = HashUtilsSDK.INSTANCE;
        Intrinsics.checkNotNull(json);
        editorEdit.putString(KEY_SHARED_PREFERENCES_CONFIG, hashUtilsSDK.encryptAES(json)).apply();
    }

    public final ConfigModel getConfig() {
        return (ConfigModel) this.gson.fromJson(HashUtilsSDK.INSTANCE.decryptAES(this.sharedPreferences.getString(KEY_SHARED_PREFERENCES_CONFIG, null)), ConfigModel.class);
    }

    public final void clearConfig() {
        this.sharedPreferences.edit().putString(KEY_SHARED_PREFERENCES_CONFIG, null).apply();
    }

    public final int getLoginFailStatus() {
        return this.sharedPreferences.getInt(KEY_SHARED_PREFERENCES_LOGIN_FAIL, 0);
    }

    public final void storeLoginFailStatus(int i) {
        this.sharedPreferences.edit().putInt(KEY_SHARED_PREFERENCES_LOGIN_FAIL, i).apply();
    }

    public final boolean getLoginPlayNowStatus() {
        return this.sharedPreferences.getBoolean(KEY_SHARED_PREFERENCES_LOGIN_PLAY_NOW, false);
    }

    public final void storeLoginPlayNowStatus(boolean isLogin) {
        this.sharedPreferences.edit().putBoolean(KEY_SHARED_PREFERENCES_LOGIN_PLAY_NOW, isLogin).apply();
    }
}
