package online.cmn.sdk.ui.main.fragment.main;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import online.cmn.sdk.utils.ConstantSDK;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'VIP_MEMBER_BANNER' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: WebViewSDKFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B\u001d\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0015"}, d2 = {"Lonline/cmn/sdk/ui/main/fragment/main/RequestSource;", "", "isResultRequired", "", "resultAction", "", "<init>", "(Ljava/lang/String;IZLjava/lang/String;)V", "()Z", "getResultAction", "()Ljava/lang/String;", "CONFIG", "LOGIN", "REFRESH_USER", "REGISTER", ConstantSDK.RequestSource.SYNC_ACCOUNT, "VIP_MEMBER_BANNER", ConstantSDK.RequestSource.EVENT_DETAIL, ConstantSDK.RequestSource.CHECK_VERIFY_OTP, ConstantSDK.RequestSource.VERIFY_PHONE, "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RequestSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RequestSource[] $VALUES;
    public static final RequestSource CHECK_VERIFY_OTP;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final RequestSource VIP_MEMBER_BANNER;
    private final boolean isResultRequired;
    private final String resultAction;
    public static final RequestSource CONFIG = new RequestSource("CONFIG", 0, true, ConstantSDK.ResultAction.SET_DATA_CONFIG);
    public static final RequestSource LOGIN = new RequestSource("LOGIN", 1, true, ConstantSDK.ResultAction.SET_DATA_LOGIN);
    public static final RequestSource REFRESH_USER = new RequestSource("REFRESH_USER", 2, true, ConstantSDK.ResultAction.SET_DATA_REFRESH_USER);
    public static final RequestSource REGISTER = new RequestSource("REGISTER", 3, true, ConstantSDK.ResultAction.SET_DATA_REGISTER);
    public static final RequestSource SYNC_ACCOUNT = new RequestSource(ConstantSDK.RequestSource.SYNC_ACCOUNT, 4, true, ConstantSDK.ResultAction.SET_DATA_SYNC_ACCOUNT);
    public static final RequestSource EVENT_DETAIL = new RequestSource(ConstantSDK.RequestSource.EVENT_DETAIL, 6, false, null, 2, null);
    public static final RequestSource VERIFY_PHONE = new RequestSource(ConstantSDK.RequestSource.VERIFY_PHONE, 8, true, ConstantSDK.ResultAction.SET_DATA_VERIFY);

    private static final /* synthetic */ RequestSource[] $values() {
        return new RequestSource[]{CONFIG, LOGIN, REFRESH_USER, REGISTER, SYNC_ACCOUNT, VIP_MEMBER_BANNER, EVENT_DETAIL, CHECK_VERIFY_OTP, VERIFY_PHONE};
    }

    public static EnumEntries<RequestSource> getEntries() {
        return $ENTRIES;
    }

    public static RequestSource valueOf(String str) {
        return (RequestSource) Enum.valueOf(RequestSource.class, str);
    }

    public static RequestSource[] values() {
        return (RequestSource[]) $VALUES.clone();
    }

    private RequestSource(String str, int i, boolean z, String str2) {
        super(str, i);
        this.isResultRequired = z;
        this.resultAction = str2;
    }

    /* synthetic */ RequestSource(String str, int i, boolean z, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, z, (i2 & 2) != 0 ? null : str2);
    }

    public final String getResultAction() {
        return this.resultAction;
    }

    /* JADX INFO: renamed from: isResultRequired, reason: from getter */
    public final boolean getIsResultRequired() {
        return this.isResultRequired;
    }

    static {
        int i = 2;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z = false;
        String str = null;
        VIP_MEMBER_BANNER = new RequestSource("VIP_MEMBER_BANNER", 5, z, str, i, defaultConstructorMarker);
        CHECK_VERIFY_OTP = new RequestSource(ConstantSDK.RequestSource.CHECK_VERIFY_OTP, 7, z, str, i, defaultConstructorMarker);
        RequestSource[] requestSourceArr$values = $values();
        $VALUES = requestSourceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(requestSourceArr$values);
        INSTANCE = new Companion(null);
    }

    /* JADX INFO: compiled from: WebViewSDKFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lonline/cmn/sdk/ui/main/fragment/main/RequestSource$Companion;", "", "<init>", "()V", "fromString", "Lonline/cmn/sdk/ui/main/fragment/main/RequestSource;", "value", "", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0021  */
        /* JADX WARN: Code duplicated, block: B:14:? A[RETURN, SYNTHETIC] */
        public final RequestSource fromString(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            for (RequestSource requestSource : RequestSource.values()) {
                if (Intrinsics.areEqual(requestSource.name(), value)) {
                    if (requestSource == null) {
                        return RequestSource.EVENT_DETAIL;
                    }
                    return requestSource;
                }
            }
            requestSource = null;
            if (requestSource == null) {
                return RequestSource.EVENT_DETAIL;
            }
            return requestSource;
        }
    }
}
