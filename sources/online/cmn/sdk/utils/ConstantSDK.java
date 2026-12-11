package online.cmn.sdk.utils;

import kotlin.Metadata;

/* JADX INFO: compiled from: ConstantSDK.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001:\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lonline/cmn/sdk/utils/ConstantSDK;", "", "<init>", "()V", "VERSION_SDK", "", "CLIENT_OS", "CLIENT_IP", "LOG_TAG", "LOG_TAG_ERROR", "LOG_TAG_ADJUST", "QR_CODE", "KeyTopicFCM", "KeyUrl", "KeyIntent", "TypeEvent", "KeyScreen", "KeyResult", "KeyInputType", "DataType", "RequestSource", "ResultAction", "KeyRequestKey", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConstantSDK {
    public static final String CLIENT_IP = "";
    public static final String CLIENT_OS = "android";
    public static final ConstantSDK INSTANCE = new ConstantSDK();
    public static final String LOG_TAG = "[SDK_LOG_DEBUG]";
    public static final String LOG_TAG_ADJUST = "[SDK_LOG_ADJUST]";
    public static final String LOG_TAG_ERROR = "[SDK_LOG_ERROR]";
    public static final String QR_CODE = "QR Code";
    public static final String VERSION_SDK = "1.0.3";

    /* JADX INFO: compiled from: ConstantSDK.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lonline/cmn/sdk/utils/ConstantSDK$DataType;", "", "<init>", "()V", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DataType {
        public static final String CONFIG = "CONFIG";
        public static final String LOGIN = "LOGIN";
        public static final String REFRESH_USER = "REFRESH_USER";
        public static final String REGISTER = "REGISTER";
        public static final String VIP_MEMBER_BANNER = "VIP_MEMBER_BANNER";
    }

    /* JADX INFO: compiled from: ConstantSDK.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lonline/cmn/sdk/utils/ConstantSDK$KeyInputType;", "", "<init>", "()V", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class KeyInputType {
        public static final String DATE = "DATE";
        public static final String EMAIL = "EMAIL";
        public static final String NUMBER = "NUMBER";
        public static final String PHONE_NUMBER = "PHONENUMBER";
        public static final String RADIO = "RADIO";
        public static final String READ_TEXT = "READTEXT";
    }

    /* JADX INFO: compiled from: ConstantSDK.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lonline/cmn/sdk/utils/ConstantSDK$KeyIntent;", "", "<init>", "()V", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class KeyIntent {
        public static final String keyAm = "keyAm";
        public static final String keyData = "keyData";
        public static final String keyDataType = "keyDataType";
        public static final String keyIsCallAgain = "keyIsCallAgain";
        public static final String keyIsRefreshUserEvent = "keyIsRefreshUserEvent";
        public static final String keyIsRefreshUserPayment = "keyIsRefreshUserPayment";
        public static final String keyIsSuccess = "keyIsSuccess";
        public static final String keyMessage = "keyMessage";
        public static final String keyName = "keyName";
        public static final String keyRequestSource = "keyRequestSource";
        public static final String keyResultAction = "keyResultAction";
        public static final String keyScreenAction = "keyScreenAction";
        public static final String keyScreenActionActive = "keyScreenActionActive";
        public static final String keySetBrowser = "keySetBrowser";
        public static final String keyStr = "keyStr";
        public static final String keyUrl = "keyUrl";
    }

    /* JADX INFO: compiled from: ConstantSDK.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lonline/cmn/sdk/utils/ConstantSDK$KeyRequestKey;", "", "<init>", "()V", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class KeyRequestKey {
        public static final String WEBVIEW_RESULT_TO_ACTIVITY = "WEBVIEW_RESULT_TO_ACTIVITY";
        public static final String WEBVIEW_RESULT_TO_FRAGMENT = "WEBVIEW_RESULT_TO_FRAGMENT";
    }

    /* JADX INFO: compiled from: ConstantSDK.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lonline/cmn/sdk/utils/ConstantSDK$KeyResult;", "", "<init>", "()V", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class KeyResult {
        public static final String FRAGMENT_SDK_RESULT = "FRAGMENT_SDK_RESULT";
        public static final String HOST_FAIL = "p_mm_error";
        public static final String HOST_SUCCESS = "p_mm_success";
        public static final String MT_RESULT = "MT_RESULT";
    }

    /* JADX INFO: compiled from: ConstantSDK.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lonline/cmn/sdk/utils/ConstantSDK$KeyScreen;", "", "<init>", "()V", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class KeyScreen {
        public static final String keyFragmentSDK = "keyFragmentSDK";
        public static final String keyMt = "keytMt";
        public static final String keyScreenCheckVerifyOTP = "keyScreenCheckVerifyOTP";
        public static final String keyScreenEvent = "keyScreenEvent";
        public static final String keyScreenForgotPassword = "keyScreenForgotPassword";
        public static final String keyScreenLogin = "keyScreenLogin";
        public static final String keyScreenLoginAccount = "keyScreenLoginAccount";
        public static final String keyScreenRegister = "keyScreenRegister";
        public static final String keyScreenSyncAccount = "keyScreenSyncAccount";
        public static final String keyScreenVerifyPhone = "keyScreenVerifyPhone";
        public static final String keyScreenVipMember = "keyScreenVipMember";
    }

    /* JADX INFO: compiled from: ConstantSDK.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lonline/cmn/sdk/utils/ConstantSDK$KeyTopicFCM;", "", "<init>", "()V", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class KeyTopicFCM {
        public static final String KeyAll = "All";
        public static final String KeyAndroidTest = "AndroidTest";
    }

    /* JADX INFO: compiled from: ConstantSDK.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lonline/cmn/sdk/utils/ConstantSDK$KeyUrl;", "", "<init>", "()V", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class KeyUrl {
        public static final String CLOSE = "cmn://close";
        public static final String CLOSE_BANNER = "https://apisdk.cmn.vn/close";
        public static final String CLOSE_ERROR = "cmn://close_error";
        public static final String CLOSE_SUCCESS = "cmn://close_success";
        public static final String DEFAULT = "https://";
        public static final String FB = "https://www.facebook.com/";
        public static final String MAIL = "mailto:";
        public static final String PRIVATE = "privatecmn://";
        public static final String PUBLIC = "publiccmn://";
        public static final String TEL = "tel:";
        public static final String ZL = "https://zalo.me";
    }

    /* JADX INFO: compiled from: ConstantSDK.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lonline/cmn/sdk/utils/ConstantSDK$RequestSource;", "", "<init>", "()V", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RequestSource {
        public static final String CHECK_VERIFY_OTP = "CHECK_VERIFY_OTP";
        public static final String CONFIG = "CONFIG";
        public static final String EVENT_DETAIL = "EVENT_DETAIL";
        public static final String LOGIN = "LOGIN";
        public static final String REFRESH_USER = "REFRESH_USER";
        public static final String REGISTER = "REGISTER";
        public static final String SYNC_ACCOUNT = "SYNC_ACCOUNT";
        public static final String VERIFY_PHONE = "VERIFY_PHONE";
        public static final String VIP_MEMBER_BANNER = "VIP_MEMBER_BANNER";
    }

    /* JADX INFO: compiled from: ConstantSDK.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lonline/cmn/sdk/utils/ConstantSDK$ResultAction;", "", "<init>", "()V", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ResultAction {
        public static final String SET_DATA_CONFIG = "SET_DATA_CONFIG";
        public static final String SET_DATA_LOGIN = "SET_DATA_LOGIN";
        public static final String SET_DATA_REFRESH_USER = "SET_DATA_REFRESH_USER";
        public static final String SET_DATA_REGISTER = "SET_DATA_REGISTER";
        public static final String SET_DATA_SYNC_ACCOUNT = "SET_DATA_SYNC_ACCOUNT";
        public static final String SET_DATA_VERIFY = "SET_DATA_VERIFY";
    }

    /* JADX INFO: compiled from: ConstantSDK.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lonline/cmn/sdk/utils/ConstantSDK$TypeEvent;", "", "<init>", "()V", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TypeEvent {
        public static final String GET_DATA_CONFIG = "GET_DATA_CONFIG";
        public static final String GET_DATA_LOGIN = "GET_DATA_LOGIN";
        public static final String GET_DATA_REFRESH_USER = "GET_DATA_REFRESH_USER";
        public static final String GET_DATA_REGISTER = "GET_DATA_REGISTER";
    }

    private ConstantSDK() {
    }
}
