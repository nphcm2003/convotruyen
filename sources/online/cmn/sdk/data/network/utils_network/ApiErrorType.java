package online.cmn.sdk.data.network.utils_network;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface ApiErrorType {
    public static final int NETWORK_ERROR = 2;
    public static final int SOCKET_TIMEOUT = 1;
    public static final int UNKNOWN_ERROR = 3;
}
