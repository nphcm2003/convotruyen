package online.cmn.sdk.data.network.utils_network;

import com.jakewharton.retrofit2.adapter.kotlin.coroutines.CoroutineCallAdapterFactory;
import com.jakewharton.retrofit2.converter.kotlinx.serialization.KotlinSerializationConverterFactory;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import online.cmn.sdk.data.manager.SessionManagerSDK;
import online.cmn.sdk.data.network.ApiService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: RepositoryEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0017\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\u00020\u000f8\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0010\u0010\u0003R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lonline/cmn/sdk/data/network/utils_network/GithubEventAPI;", "", "<init>", "()V", "apiBaseUrl", "", "contentType", "Lokhttp3/MediaType;", "TIMEOUT_CONNECTION", "", "loggingInterceptor", "Lokhttp3/logging/HttpLoggingInterceptor;", "httpClient", "Lokhttp3/OkHttpClient$Builder;", "builder", "Lretrofit2/Retrofit$Builder;", "getBuilder$annotations", "retrofit", "Lretrofit2/Retrofit;", "githubService", "Lonline/cmn/sdk/data/network/ApiService;", "getGithubService", "()Lonline/cmn/sdk/data/network/ApiService;", "getUnsafeOkHttpClient", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GithubEventAPI {
    public static final GithubEventAPI INSTANCE;
    private static final long TIMEOUT_CONNECTION = 15000;
    private static final String apiBaseUrl = "https://game.cmn.vn/sdk-mobile/";
    private static final Retrofit.Builder builder;
    private static final MediaType contentType;
    private static final ApiService githubService;
    private static final OkHttpClient.Builder httpClient;
    private static final HttpLoggingInterceptor loggingInterceptor;
    private static final Retrofit retrofit;

    @ExperimentalSerializationApi
    private static /* synthetic */ void getBuilder$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getUnsafeOkHttpClient$lambda$0(String str, SSLSession sSLSession) {
        return true;
    }

    private GithubEventAPI() {
    }

    static {
        HttpLoggingInterceptor.Level level;
        GithubEventAPI githubEventAPI = new GithubEventAPI();
        INSTANCE = githubEventAPI;
        MediaType mediaType = MediaType.INSTANCE.get("application/json");
        contentType = mediaType;
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(null, 1, 0 == true ? 1 : 0);
        if (SessionManagerSDK.INSTANCE.getInstance().getSessionIsDebugAPI()) {
            level = HttpLoggingInterceptor.Level.BODY;
        } else {
            level = HttpLoggingInterceptor.Level.NONE;
        }
        httpLoggingInterceptor.level(level);
        loggingInterceptor = httpLoggingInterceptor;
        OkHttpClient.Builder builderConnectTimeout = githubEventAPI.getUnsafeOkHttpClient().addInterceptor(httpLoggingInterceptor).retryOnConnectionFailure(true).readTimeout(15000L, TimeUnit.MILLISECONDS).writeTimeout(15000L, TimeUnit.MILLISECONDS).connectTimeout(15000L, TimeUnit.MILLISECONDS);
        httpClient = builderConnectTimeout;
        Retrofit.Builder builderAddCallAdapterFactory = new Retrofit.Builder().baseUrl(apiBaseUrl).addConverterFactory(KotlinSerializationConverterFactory.create(JsonKt.Json$default(null, new Function1() { // from class: online.cmn.sdk.data.network.utils_network.GithubEventAPI$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GithubEventAPI.builder$lambda$0((JsonBuilder) obj);
            }
        }, 1, null), mediaType)).client(builderConnectTimeout.build()).addCallAdapterFactory(CoroutineCallAdapterFactory.INSTANCE.create());
        Intrinsics.checkNotNullExpressionValue(builderAddCallAdapterFactory, "addCallAdapterFactory(...)");
        builder = builderAddCallAdapterFactory;
        Retrofit retrofitBuild = builderAddCallAdapterFactory.build();
        Intrinsics.checkNotNullExpressionValue(retrofitBuild, "build(...)");
        retrofit = retrofitBuild;
        Object objCreate = retrofitBuild.create(ApiService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        githubService = (ApiService) objCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit builder$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setEncodeDefaults(true);
        Json.setLenient(true);
        Json.setCoerceInputValues(true);
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final ApiService getGithubService() {
        return githubService;
    }

    private final OkHttpClient.Builder getUnsafeOkHttpClient() {
        try {
            X509TrustManager[] x509TrustManagerArr = {new X509TrustManager() { // from class: online.cmn.sdk.data.network.utils_network.GithubEventAPI$getUnsafeOkHttpClient$trustAllCerts$1
                @Override // javax.net.ssl.X509TrustManager
                public void checkClientTrusted(X509Certificate[] chain, String authType) throws CertificateException {
                }

                @Override // javax.net.ssl.X509TrustManager
                public void checkServerTrusted(X509Certificate[] chain, String authType) throws CertificateException {
                }

                @Override // javax.net.ssl.X509TrustManager
                public X509Certificate[] getAcceptedIssuers() {
                    return new X509Certificate[0];
                }

                @Override // javax.net.ssl.X509TrustManager
                public final Object[] getAcceptedIssuers() {
                    return new Object[0];
                }
            }};
            SSLContext sSLContext = SSLContext.getInstance("SSL");
            Intrinsics.checkNotNullExpressionValue(sSLContext, "getInstance(...)");
            sSLContext.init(null, x509TrustManagerArr, new SecureRandom());
            SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
            Intrinsics.checkNotNullExpressionValue(socketFactory, "getSocketFactory(...)");
            OkHttpClient.Builder builder2 = new OkHttpClient.Builder();
            X509TrustManager x509TrustManager = x509TrustManagerArr[0];
            Intrinsics.checkNotNull(x509TrustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
            builder2.sslSocketFactory(socketFactory, x509TrustManager);
            builder2.hostnameVerifier(new HostnameVerifier() { // from class: online.cmn.sdk.data.network.utils_network.GithubEventAPI$$ExternalSyntheticLambda0
                @Override // javax.net.ssl.HostnameVerifier
                public final boolean verify(String str, SSLSession sSLSession) {
                    return GithubEventAPI.getUnsafeOkHttpClient$lambda$0(str, sSLSession);
                }
            });
            return builder2;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
