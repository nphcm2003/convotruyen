package online.cmn.sdk.utils;

import android.content.Context;
import android.util.Base64;
import com.onesignal.session.internal.influence.impl.InfluenceConstants;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Formatter;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import javax.microedition.rms.SqlDao;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import online.cmn.sdk.R;

/* JADX INFO: compiled from: HashUtilsSDK.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tJ\b\u0010\r\u001a\u00020\tH\u0002J\u0016\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0005J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0018\u0010\u0015\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0016\u001a\u00020\u0005J(\u0010\u0017\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005J(\u0010\u001a\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005J \u0010\u001d\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005J(\u0010\u001f\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005J \u0010\"\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005J(\u0010#\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005J \u0010$\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010%\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005J0\u0010&\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005J&\u0010'\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005J\u001e\u0010(\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005J0\u0010)\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005J8\u0010+\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005J0\u0010/\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u0005J6\u00104\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\t2\u0006\u00105\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005J\u0010\u00108\u001a\u0002092\u0006\u0010\u0010\u001a\u00020\u0005H\u0002J\u000e\u0010:\u001a\u00020\u00052\u0006\u0010;\u001a\u00020\u0005J\u0010\u0010<\u001a\u00020\u00052\b\u0010=\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lonline/cmn/sdk/utils/HashUtilsSDK;", "", "<init>", "()V", "HMAC_SHA256", "", "HMAC_MD5", HashUtilsSDK.AES, "appContext", "Landroid/content/Context;", "init", "", "context", "requireContext", "hashCode256", "input", "key", "hashCodeMD5", "toHexString", SqlDao.COLUMNNAME_RECORD_DATA, "", "getHashCodeConfig", "dateTime", "getHashCodeLoginFB", "accessToken", "userId", "getHashCodeLoginGG", "idToken", "googleId", "getHashCodeLoginQuickDevice", "deviceId", "getHashCodeLogin", "userName", "password", "getHashCodeGetUser", "getHashCodeRegister", "getHashCodeForgotPassword", "email", "getHashCodeSyncAccount", "getHashCodeLogRole", "getHashCodeGetListDefinePackage", "getHashCodeGetCreateTrans", "packageId", "getHashCodeGetChargeToGame", "orderId", "orderIDIAP", "productId", "getHashCodeIAPTrack", "deviceID", "clientOS", "clientIP", InfluenceConstants.TIME, "getHashCodeGetCheckUpdate", "appKey", "versionSDK", "versionBuild", "getSecretKeyFromString", "Ljavax/crypto/spec/SecretKeySpec;", "encryptAES", "data", "decryptAES", "encryptedData", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HashUtilsSDK {
    private static final String AES = "AES";
    private static final String HMAC_MD5 = "MD5";
    private static final String HMAC_SHA256 = "HmacSHA256";
    public static final HashUtilsSDK INSTANCE = new HashUtilsSDK();
    private static Context appContext;

    private HashUtilsSDK() {
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        appContext = context.getApplicationContext();
    }

    private final Context requireContext() {
        Context context = appContext;
        if (context != null) {
            return context;
        }
        throw new IllegalStateException("HashUtilsSDK chưa được init. Gọi init(context) trước.");
    }

    public final String hashCode256(String input, String key) throws NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(key, "key");
        byte[] bytes = key.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, HMAC_SHA256);
        Mac mac = Mac.getInstance(HMAC_SHA256);
        mac.init(secretKeySpec);
        byte[] bytes2 = input.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        byte[] bArrDoFinal = mac.doFinal(bytes2);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return toHexString(bArrDoFinal);
    }

    public final String hashCodeMD5(String input) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(input, "input");
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        Intrinsics.checkNotNullExpressionValue(messageDigest, "getInstance(...)");
        byte[] bytes = input.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        messageDigest.update(bytes);
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return toHexString(bArrDigest);
    }

    private final String toHexString(byte[] bytes) {
        Formatter formatter = new Formatter();
        for (byte b : bytes) {
            formatter.format("%02x", Byte.valueOf(b));
        }
        String string = formatter.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String getHashCodeConfig(Context context, String dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        return hashCode256((context != null ? context.getString(R.string.APP_KEY) : null) + "1.0.3" + dateTime, AppFuncSDKKt.checkNull(context != null ? context.getString(R.string.SECRET_KEY) : null));
    }

    public final String getHashCodeLoginFB(Context context, String accessToken, String userId, String dateTime) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        return hashCode256(accessToken + userId + dateTime, AppFuncSDKKt.checkNull(context != null ? context.getString(R.string.SECRET_KEY) : null));
    }

    public final String getHashCodeLoginGG(Context context, String idToken, String googleId, String dateTime) {
        Intrinsics.checkNotNullParameter(idToken, "idToken");
        Intrinsics.checkNotNullParameter(googleId, "googleId");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        return hashCode256(idToken + googleId + dateTime, AppFuncSDKKt.checkNull(context != null ? context.getString(R.string.SECRET_KEY) : null));
    }

    public final String getHashCodeLoginQuickDevice(Context context, String deviceId, String dateTime) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        return hashCode256(deviceId + "android" + dateTime, AppFuncSDKKt.checkNull(context != null ? context.getString(R.string.SECRET_KEY) : null));
    }

    public final String getHashCodeLogin(Context context, String userName, String password, String dateTime) {
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        return hashCode256(userName + password + dateTime, AppFuncSDKKt.checkNull(context != null ? context.getString(R.string.SECRET_KEY) : null));
    }

    public final String getHashCodeGetUser(Context context, String accessToken, String dateTime) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        return hashCode256(accessToken + dateTime, AppFuncSDKKt.checkNull(context != null ? context.getString(R.string.SECRET_KEY) : null));
    }

    public final String getHashCodeRegister(Context context, String userName, String password, String dateTime) {
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        return hashCode256(userName + password + dateTime, AppFuncSDKKt.checkNull(context != null ? context.getString(R.string.SECRET_KEY) : null));
    }

    public final String getHashCodeForgotPassword(Context context, String email, String dateTime) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        return hashCode256(email + dateTime, AppFuncSDKKt.checkNull(context != null ? context.getString(R.string.SECRET_KEY) : null));
    }

    public final String getHashCodeSyncAccount(Context context, String deviceId, String userName, String password, String dateTime) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        return hashCode256(deviceId + userName + password + dateTime, AppFuncSDKKt.checkNull(context != null ? context.getString(R.string.SECRET_KEY) : null));
    }

    public final String getHashCodeLogRole(Context context, String userId, String deviceId, String dateTime) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        return hashCode256(userId + deviceId + dateTime, AppFuncSDKKt.checkNull(context.getString(R.string.SECRET_KEY)));
    }

    public final String getHashCodeGetListDefinePackage(Context context, String accessToken, String dateTime) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        return hashCode256(accessToken + dateTime, AppFuncSDKKt.checkNull(context.getString(R.string.SECRET_KEY)));
    }

    public final String getHashCodeGetCreateTrans(Context context, String accessToken, String packageId, String deviceId, String dateTime) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(packageId, "packageId");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        return hashCode256(accessToken + packageId + deviceId + dateTime, AppFuncSDKKt.checkNull(context != null ? context.getString(R.string.SECRET_KEY) : null));
    }

    public final String getHashCodeGetChargeToGame(Context context, String accessToken, String orderId, String orderIDIAP, String productId, String dateTime) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(orderIDIAP, "orderIDIAP");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        return hashCode256(accessToken + orderId + orderIDIAP + productId + dateTime, AppFuncSDKKt.checkNull(context != null ? context.getString(R.string.SECRET_KEY) : null));
    }

    public final String getHashCodeIAPTrack(Context context, String deviceID, String clientOS, String clientIP, String time) {
        Intrinsics.checkNotNullParameter(deviceID, "deviceID");
        Intrinsics.checkNotNullParameter(clientOS, "clientOS");
        Intrinsics.checkNotNullParameter(clientIP, "clientIP");
        Intrinsics.checkNotNullParameter(time, "time");
        return hashCode256(deviceID + clientOS + clientIP + time, AppFuncSDKKt.checkNull(context != null ? context.getString(R.string.SECRET_KEY) : null));
    }

    public final String getHashCodeGetCheckUpdate(Context context, String appKey, String versionSDK, String versionBuild, String clientOS, String dateTime) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(versionSDK, "versionSDK");
        Intrinsics.checkNotNullParameter(versionBuild, "versionBuild");
        Intrinsics.checkNotNullParameter(clientOS, "clientOS");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        return hashCode256(appKey + versionSDK + versionBuild + clientOS + dateTime, AppFuncSDKKt.checkNull(context.getString(R.string.SECRET_KEY)));
    }

    private final SecretKeySpec getSecretKeyFromString(String key) {
        String strPadEnd;
        if (key.length() >= 32) {
            strPadEnd = StringsKt.takeLast(key, 32);
        } else {
            strPadEnd = StringsKt.padEnd(key, 32, 'x');
        }
        byte[] bytes = strPadEnd.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrCopyOf = Arrays.copyOf(bytes, 32);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return new SecretKeySpec(bArrCopyOf, AES);
    }

    public final String encryptAES(String data) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(data, "data");
        SecretKeySpec secretKeyFromString = getSecretKeyFromString(AppFuncSDKKt.checkNull(requireContext().getString(R.string.SECRET_KEY)));
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(1, secretKeyFromString);
        byte[] bytes = data.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(cipher.doFinal(bytes), 0);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public final String decryptAES(String encryptedData) {
        try {
            SecretKeySpec secretKeyFromString = getSecretKeyFromString(AppFuncSDKKt.checkNull(requireContext().getString(R.string.SECRET_KEY)));
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(2, secretKeyFromString);
            byte[] bArrDoFinal = cipher.doFinal(Base64.decode(encryptedData, 0));
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
            return new String(bArrDoFinal, Charsets.UTF_8);
        } catch (Exception unused) {
            return "";
        }
    }
}
