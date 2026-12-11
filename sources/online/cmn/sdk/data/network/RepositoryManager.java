package online.cmn.sdk.data.network;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.RequestBody;
import online.cmn.sdk.data.model.ChargeToGameResultModel;
import online.cmn.sdk.data.model.CheckUpdateModel;
import online.cmn.sdk.data.model.ConfigModel;
import online.cmn.sdk.data.model.DataDefinePackageModel;
import online.cmn.sdk.data.model.DataEventButtonModel;
import online.cmn.sdk.data.model.TransactionModel;
import online.cmn.sdk.data.model.UserModel;
import online.cmn.sdk.data.model.data_api.DataChargeToGamePostAPI;
import online.cmn.sdk.data.model.data_api.DataCheckUpdatePostAPI;
import online.cmn.sdk.data.model.data_api.DataConfigPostAPI;
import online.cmn.sdk.data.model.data_api.DataCreateTransPostAPI;
import online.cmn.sdk.data.model.data_api.DataDefinePackagePostAPI;
import online.cmn.sdk.data.model.data_api.DataEventConfigPostAPI;
import online.cmn.sdk.data.model.data_api.DataForgotPasswordPostAPI;
import online.cmn.sdk.data.model.data_api.DataGetUserByAccessTokenPostAPI;
import online.cmn.sdk.data.model.data_api.DataIAPTrackPostAPI;
import online.cmn.sdk.data.model.data_api.DataLogRolePostAPI;
import online.cmn.sdk.data.model.data_api.DataLoginFacebookPostAPI;
import online.cmn.sdk.data.model.data_api.DataLoginGooglePostAPI;
import online.cmn.sdk.data.model.data_api.DataLoginPostAPI;
import online.cmn.sdk.data.model.data_api.DataLoginQuickDevicePostAPI;
import online.cmn.sdk.data.model.data_api.DataRegisterPostAPI;
import online.cmn.sdk.data.model.data_api.DataSyncAccountPostAPI;
import online.cmn.sdk.data.network.utils_network.GithubAPI;
import online.cmn.sdk.data.network.utils_network.GithubEventAPI;
import online.cmn.sdk.data.network.utils_network.ServiceResponse;
import online.cmn.sdk.data.network.utils_network.ServiceResponseEmpty;
import online.cmn.sdk.utils.AppFuncSDKKt;

/* JADX INFO: compiled from: RepositoryManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\t"}, d2 = {"Lonline/cmn/sdk/data/network/RepositoryManager;", "", "<init>", "()V", "User", "EventConfig", "Config", "CheckUpdate", "Payment", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RepositoryManager {

    /* JADX INFO: compiled from: RepositoryManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lonline/cmn/sdk/data/network/RepositoryManager$User;", "", "<init>", "()V", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class User {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: RepositoryManager.kt */
        @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010\tJ\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010\u0016J\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010\u0019J\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u001cJ\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010\u001fJ\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020!H\u0086@¢\u0006\u0002\u0010\"¨\u0006#"}, d2 = {"Lonline/cmn/sdk/data/network/RepositoryManager$User$Companion;", "", "<init>", "()V", "postSyncAccount", "Lonline/cmn/sdk/data/network/utils_network/ServiceResponse;", "Lonline/cmn/sdk/data/model/UserModel;", "dataPostAPI", "Lonline/cmn/sdk/data/model/data_api/DataSyncAccountPostAPI;", "(Lonline/cmn/sdk/data/model/data_api/DataSyncAccountPostAPI;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postRegister", "Lonline/cmn/sdk/data/model/data_api/DataRegisterPostAPI;", "(Lonline/cmn/sdk/data/model/data_api/DataRegisterPostAPI;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postLogin", "Lonline/cmn/sdk/data/model/data_api/DataLoginPostAPI;", "(Lonline/cmn/sdk/data/model/data_api/DataLoginPostAPI;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postLogRole", "Lonline/cmn/sdk/data/network/utils_network/ServiceResponseEmpty;", "Lonline/cmn/sdk/data/model/data_api/DataLogRolePostAPI;", "(Lonline/cmn/sdk/data/model/data_api/DataLogRolePostAPI;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postForgotPassword", "Lonline/cmn/sdk/data/model/data_api/DataForgotPasswordPostAPI;", "(Lonline/cmn/sdk/data/model/data_api/DataForgotPasswordPostAPI;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postGetUserByAccessToken", "Lonline/cmn/sdk/data/model/data_api/DataGetUserByAccessTokenPostAPI;", "(Lonline/cmn/sdk/data/model/data_api/DataGetUserByAccessTokenPostAPI;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postLoginQuickDevice", "Lonline/cmn/sdk/data/model/data_api/DataLoginQuickDevicePostAPI;", "(Lonline/cmn/sdk/data/model/data_api/DataLoginQuickDevicePostAPI;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postLoginGoogle", "Lonline/cmn/sdk/data/model/data_api/DataLoginGooglePostAPI;", "(Lonline/cmn/sdk/data/model/data_api/DataLoginGooglePostAPI;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postLoginFacebook", "Lonline/cmn/sdk/data/model/data_api/DataLoginFacebookPostAPI;", "(Lonline/cmn/sdk/data/model/data_api/DataLoginFacebookPostAPI;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Object postSyncAccount(DataSyncAccountPostAPI dataSyncAccountPostAPI, Continuation<? super ServiceResponse<UserModel>> continuation) {
                ApiService githubService = GithubAPI.INSTANCE.getGithubService();
                String url = dataSyncAccountPostAPI.getUrl();
                RequestBody requestBodyConvertToRequestBody = AppFuncSDKKt.convertToRequestBody(dataSyncAccountPostAPI.getVersionCode());
                RequestBody requestBodyConvertToRequestBody2 = AppFuncSDKKt.convertToRequestBody(dataSyncAccountPostAPI.getVersionName());
                return githubService.postSyncAccountAsync(url, requestBodyConvertToRequestBody, AppFuncSDKKt.convertToRequestBody(dataSyncAccountPostAPI.getVersionCode()), requestBodyConvertToRequestBody2, AppFuncSDKKt.convertToRequestBody(dataSyncAccountPostAPI.getPackageName()), AppFuncSDKKt.convertToRequestBody(dataSyncAccountPostAPI.getAppKey()), AppFuncSDKKt.convertToRequestBody(dataSyncAccountPostAPI.getUserName()), AppFuncSDKKt.convertToRequestBody(dataSyncAccountPostAPI.getDeviceID()), AppFuncSDKKt.convertToRequestBody(dataSyncAccountPostAPI.getPassword()), dataSyncAccountPostAPI.getInput(), AppFuncSDKKt.convertToRequestBody(dataSyncAccountPostAPI.getClientIP()), AppFuncSDKKt.convertToRequestBody(dataSyncAccountPostAPI.getClientOS()), AppFuncSDKKt.convertToRequestBody(dataSyncAccountPostAPI.getTime()), AppFuncSDKKt.convertToRequestBody(dataSyncAccountPostAPI.getSign()), AppFuncSDKKt.convertToRequestBody(dataSyncAccountPostAPI.getCPCode()), continuation);
            }

            public final Object postRegister(DataRegisterPostAPI dataRegisterPostAPI, Continuation<? super ServiceResponse<UserModel>> continuation) {
                ApiService githubService = GithubAPI.INSTANCE.getGithubService();
                String url = dataRegisterPostAPI.getUrl();
                RequestBody requestBodyConvertToRequestBody = AppFuncSDKKt.convertToRequestBody(dataRegisterPostAPI.getVersionCode());
                RequestBody requestBodyConvertToRequestBody2 = AppFuncSDKKt.convertToRequestBody(dataRegisterPostAPI.getVersionName());
                return githubService.postRegisterAsync(url, requestBodyConvertToRequestBody, AppFuncSDKKt.convertToRequestBody(dataRegisterPostAPI.getVersionCode()), requestBodyConvertToRequestBody2, AppFuncSDKKt.convertToRequestBody(dataRegisterPostAPI.getPackageName()), AppFuncSDKKt.convertToRequestBody(dataRegisterPostAPI.getAppKey()), AppFuncSDKKt.convertToRequestBody(dataRegisterPostAPI.getUserName()), AppFuncSDKKt.convertToRequestBody(dataRegisterPostAPI.getDeviceID()), AppFuncSDKKt.convertToRequestBody(dataRegisterPostAPI.getPassword()), dataRegisterPostAPI.getInput(), AppFuncSDKKt.convertToRequestBody(dataRegisterPostAPI.getClientIP()), AppFuncSDKKt.convertToRequestBody(dataRegisterPostAPI.getClientOS()), AppFuncSDKKt.convertToRequestBody(dataRegisterPostAPI.getTime()), AppFuncSDKKt.convertToRequestBody(dataRegisterPostAPI.getSign()), AppFuncSDKKt.convertToRequestBody(dataRegisterPostAPI.getCPCode()), continuation);
            }

            public final Object postLogin(DataLoginPostAPI dataLoginPostAPI, Continuation<? super ServiceResponse<UserModel>> continuation) {
                ApiService githubService = GithubAPI.INSTANCE.getGithubService();
                String url = dataLoginPostAPI.getUrl();
                RequestBody requestBodyConvertToRequestBody = AppFuncSDKKt.convertToRequestBody(dataLoginPostAPI.getVersionCode());
                RequestBody requestBodyConvertToRequestBody2 = AppFuncSDKKt.convertToRequestBody(dataLoginPostAPI.getVersionName());
                return githubService.postLoginAsync(url, requestBodyConvertToRequestBody, AppFuncSDKKt.convertToRequestBody(dataLoginPostAPI.getVersionCode()), requestBodyConvertToRequestBody2, AppFuncSDKKt.convertToRequestBody(dataLoginPostAPI.getPackageName()), AppFuncSDKKt.convertToRequestBody(dataLoginPostAPI.getAppKey()), AppFuncSDKKt.convertToRequestBody(dataLoginPostAPI.getUserName()), AppFuncSDKKt.convertToRequestBody(dataLoginPostAPI.getDeviceID()), AppFuncSDKKt.convertToRequestBody(dataLoginPostAPI.getPassword()), AppFuncSDKKt.convertToRequestBody(dataLoginPostAPI.getClientIP()), AppFuncSDKKt.convertToRequestBody(dataLoginPostAPI.getClientOS()), AppFuncSDKKt.convertToRequestBody(dataLoginPostAPI.getTime()), AppFuncSDKKt.convertToRequestBody(dataLoginPostAPI.getSign()), AppFuncSDKKt.convertToRequestBody(dataLoginPostAPI.getCPCode()), continuation);
            }

            public final Object postLogRole(DataLogRolePostAPI dataLogRolePostAPI, Continuation<? super ServiceResponseEmpty> continuation) {
                return GithubAPI.INSTANCE.getGithubService().postLogRoleAsync(dataLogRolePostAPI.getUrl(), AppFuncSDKKt.convertToRequestBody(dataLogRolePostAPI.getAppKey()), AppFuncSDKKt.convertToRequestBody(dataLogRolePostAPI.getUserID()), AppFuncSDKKt.convertToRequestBody(dataLogRolePostAPI.getRoleID()), AppFuncSDKKt.convertToRequestBody(dataLogRolePostAPI.getRoleName()), AppFuncSDKKt.convertToRequestBody(dataLogRolePostAPI.getServerID()), AppFuncSDKKt.convertToRequestBody(dataLogRolePostAPI.getClientOS()), AppFuncSDKKt.convertToRequestBody(dataLogRolePostAPI.getDeviceID()), AppFuncSDKKt.convertToRequestBody(dataLogRolePostAPI.getTime()), AppFuncSDKKt.convertToRequestBody(dataLogRolePostAPI.getSign()), continuation);
            }

            public final Object postForgotPassword(DataForgotPasswordPostAPI dataForgotPasswordPostAPI, Continuation<? super ServiceResponseEmpty> continuation) {
                ApiService githubService = GithubAPI.INSTANCE.getGithubService();
                String url = dataForgotPasswordPostAPI.getUrl();
                RequestBody requestBodyConvertToRequestBody = AppFuncSDKKt.convertToRequestBody(dataForgotPasswordPostAPI.getVersionCode());
                RequestBody requestBodyConvertToRequestBody2 = AppFuncSDKKt.convertToRequestBody(dataForgotPasswordPostAPI.getVersionName());
                return githubService.postForgotPasswordAsync(url, requestBodyConvertToRequestBody, AppFuncSDKKt.convertToRequestBody(dataForgotPasswordPostAPI.getVersionCode()), requestBodyConvertToRequestBody2, AppFuncSDKKt.convertToRequestBody(dataForgotPasswordPostAPI.getPackageName()), AppFuncSDKKt.convertToRequestBody(dataForgotPasswordPostAPI.getAppKey()), AppFuncSDKKt.convertToRequestBody(dataForgotPasswordPostAPI.getUserName()), AppFuncSDKKt.convertToRequestBody(dataForgotPasswordPostAPI.getDeviceID()), AppFuncSDKKt.convertToRequestBody(dataForgotPasswordPostAPI.getClientIP()), AppFuncSDKKt.convertToRequestBody(dataForgotPasswordPostAPI.getClientOS()), AppFuncSDKKt.convertToRequestBody(dataForgotPasswordPostAPI.getTime()), AppFuncSDKKt.convertToRequestBody(dataForgotPasswordPostAPI.getSign()), AppFuncSDKKt.convertToRequestBody(dataForgotPasswordPostAPI.getCPCode()), continuation);
            }

            public final Object postGetUserByAccessToken(DataGetUserByAccessTokenPostAPI dataGetUserByAccessTokenPostAPI, Continuation<? super ServiceResponse<UserModel>> continuation) {
                ApiService githubService = GithubAPI.INSTANCE.getGithubService();
                String url = dataGetUserByAccessTokenPostAPI.getUrl();
                RequestBody requestBodyConvertToRequestBody = AppFuncSDKKt.convertToRequestBody(dataGetUserByAccessTokenPostAPI.getVersionCode());
                RequestBody requestBodyConvertToRequestBody2 = AppFuncSDKKt.convertToRequestBody(dataGetUserByAccessTokenPostAPI.getVersionName());
                return githubService.postGetUserByAccessToken(url, requestBodyConvertToRequestBody, AppFuncSDKKt.convertToRequestBody(dataGetUserByAccessTokenPostAPI.getVersionCode()), requestBodyConvertToRequestBody2, AppFuncSDKKt.convertToRequestBody(dataGetUserByAccessTokenPostAPI.getPackageName()), AppFuncSDKKt.convertToRequestBody(dataGetUserByAccessTokenPostAPI.getAppKey()), AppFuncSDKKt.convertToRequestBody(dataGetUserByAccessTokenPostAPI.getAccessToken()), AppFuncSDKKt.convertToRequestBody(dataGetUserByAccessTokenPostAPI.getDeviceID()), AppFuncSDKKt.convertToRequestBody(dataGetUserByAccessTokenPostAPI.isLogin()), AppFuncSDKKt.convertToRequestBody(dataGetUserByAccessTokenPostAPI.getClientIP()), AppFuncSDKKt.convertToRequestBody(dataGetUserByAccessTokenPostAPI.getClientOS()), AppFuncSDKKt.convertToRequestBody(dataGetUserByAccessTokenPostAPI.getTime()), AppFuncSDKKt.convertToRequestBody(dataGetUserByAccessTokenPostAPI.getSign()), AppFuncSDKKt.convertToRequestBody(dataGetUserByAccessTokenPostAPI.getCPCode()), continuation);
            }

            public final Object postLoginQuickDevice(DataLoginQuickDevicePostAPI dataLoginQuickDevicePostAPI, Continuation<? super ServiceResponse<UserModel>> continuation) {
                ApiService githubService = GithubAPI.INSTANCE.getGithubService();
                String url = dataLoginQuickDevicePostAPI.getUrl();
                RequestBody requestBodyConvertToRequestBody = AppFuncSDKKt.convertToRequestBody(dataLoginQuickDevicePostAPI.getVersionCode());
                RequestBody requestBodyConvertToRequestBody2 = AppFuncSDKKt.convertToRequestBody(dataLoginQuickDevicePostAPI.getVersionName());
                return githubService.postLoginQuickDeviceAsync(url, requestBodyConvertToRequestBody, AppFuncSDKKt.convertToRequestBody(dataLoginQuickDevicePostAPI.getVersionCode()), requestBodyConvertToRequestBody2, AppFuncSDKKt.convertToRequestBody(dataLoginQuickDevicePostAPI.getPackageName()), AppFuncSDKKt.convertToRequestBody(dataLoginQuickDevicePostAPI.getAppKey()), AppFuncSDKKt.convertToRequestBody(dataLoginQuickDevicePostAPI.getDeviceID()), AppFuncSDKKt.convertToRequestBody(dataLoginQuickDevicePostAPI.getClientIP()), AppFuncSDKKt.convertToRequestBody(dataLoginQuickDevicePostAPI.getClientOS()), AppFuncSDKKt.convertToRequestBody(dataLoginQuickDevicePostAPI.getTime()), AppFuncSDKKt.convertToRequestBody(dataLoginQuickDevicePostAPI.getSign()), AppFuncSDKKt.convertToRequestBody(dataLoginQuickDevicePostAPI.getCPCode()), continuation);
            }

            public final Object postLoginGoogle(DataLoginGooglePostAPI dataLoginGooglePostAPI, Continuation<? super ServiceResponse<UserModel>> continuation) {
                ApiService githubService = GithubAPI.INSTANCE.getGithubService();
                String url = dataLoginGooglePostAPI.getUrl();
                RequestBody requestBodyConvertToRequestBody = AppFuncSDKKt.convertToRequestBody(dataLoginGooglePostAPI.getVersionCode());
                RequestBody requestBodyConvertToRequestBody2 = AppFuncSDKKt.convertToRequestBody(dataLoginGooglePostAPI.getVersionName());
                return githubService.postLoginGoogleAsync(url, requestBodyConvertToRequestBody, AppFuncSDKKt.convertToRequestBody(dataLoginGooglePostAPI.getVersionCode()), requestBodyConvertToRequestBody2, AppFuncSDKKt.convertToRequestBody(dataLoginGooglePostAPI.getPackageName()), AppFuncSDKKt.convertToRequestBody(dataLoginGooglePostAPI.getAppKey()), AppFuncSDKKt.convertToRequestBody(dataLoginGooglePostAPI.getGoogleID()), AppFuncSDKKt.convertToRequestBody(dataLoginGooglePostAPI.getGoogleTokenID()), AppFuncSDKKt.convertToRequestBody(dataLoginGooglePostAPI.getDeviceID()), AppFuncSDKKt.convertToRequestBody(dataLoginGooglePostAPI.getClientIP()), AppFuncSDKKt.convertToRequestBody(dataLoginGooglePostAPI.getClientOS()), AppFuncSDKKt.convertToRequestBody(dataLoginGooglePostAPI.getTime()), AppFuncSDKKt.convertToRequestBody(dataLoginGooglePostAPI.getSign()), AppFuncSDKKt.convertToRequestBody(dataLoginGooglePostAPI.getCPCode()), continuation);
            }

            public final Object postLoginFacebook(DataLoginFacebookPostAPI dataLoginFacebookPostAPI, Continuation<? super ServiceResponse<UserModel>> continuation) {
                ApiService githubService = GithubAPI.INSTANCE.getGithubService();
                String url = dataLoginFacebookPostAPI.getUrl();
                RequestBody requestBodyConvertToRequestBody = AppFuncSDKKt.convertToRequestBody(dataLoginFacebookPostAPI.getVersionCode());
                RequestBody requestBodyConvertToRequestBody2 = AppFuncSDKKt.convertToRequestBody(dataLoginFacebookPostAPI.getVersionName());
                return githubService.postLoginFacebookAsync(url, requestBodyConvertToRequestBody, AppFuncSDKKt.convertToRequestBody(dataLoginFacebookPostAPI.getVersionCode()), requestBodyConvertToRequestBody2, AppFuncSDKKt.convertToRequestBody(dataLoginFacebookPostAPI.getPackageName()), AppFuncSDKKt.convertToRequestBody(dataLoginFacebookPostAPI.getAppKey()), AppFuncSDKKt.convertToRequestBody(dataLoginFacebookPostAPI.getFacebookID()), AppFuncSDKKt.convertToRequestBody(dataLoginFacebookPostAPI.getFacebookAccessToken()), AppFuncSDKKt.convertToRequestBody(dataLoginFacebookPostAPI.getDeviceID()), AppFuncSDKKt.convertToRequestBody(dataLoginFacebookPostAPI.getClientIP()), AppFuncSDKKt.convertToRequestBody(dataLoginFacebookPostAPI.getClientOS()), AppFuncSDKKt.convertToRequestBody(dataLoginFacebookPostAPI.getTime()), AppFuncSDKKt.convertToRequestBody(dataLoginFacebookPostAPI.getSign()), AppFuncSDKKt.convertToRequestBody(dataLoginFacebookPostAPI.getCPCode()), continuation);
            }
        }
    }

    /* JADX INFO: compiled from: RepositoryManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lonline/cmn/sdk/data/network/RepositoryManager$EventConfig;", "", "<init>", "()V", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EventConfig {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: RepositoryManager.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lonline/cmn/sdk/data/network/RepositoryManager$EventConfig$Companion;", "", "<init>", "()V", "getEventConfig", "Lonline/cmn/sdk/data/network/utils_network/ServiceResponse;", "Lonline/cmn/sdk/data/model/DataEventButtonModel;", "dataPostAPI", "Lonline/cmn/sdk/data/model/data_api/DataEventConfigPostAPI;", "(Lonline/cmn/sdk/data/model/data_api/DataEventConfigPostAPI;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Object getEventConfig(DataEventConfigPostAPI dataEventConfigPostAPI, Continuation<? super ServiceResponse<DataEventButtonModel>> continuation) {
                return GithubEventAPI.INSTANCE.getGithubService().getEventConfigAsync(dataEventConfigPostAPI.getAppKey(), AppFuncSDKKt.convertToRequestBody(dataEventConfigPostAPI.getDeviceID()), dataEventConfigPostAPI.getClientOS(), dataEventConfigPostAPI.getAccessToken(), continuation);
            }
        }
    }

    /* JADX INFO: compiled from: RepositoryManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lonline/cmn/sdk/data/network/RepositoryManager$Config;", "", "<init>", "()V", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Config {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: RepositoryManager.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lonline/cmn/sdk/data/network/RepositoryManager$Config$Companion;", "", "<init>", "()V", "getConfig", "Lonline/cmn/sdk/data/network/utils_network/ServiceResponse;", "Lonline/cmn/sdk/data/model/ConfigModel;", "dataPostAPI", "Lonline/cmn/sdk/data/model/data_api/DataConfigPostAPI;", "(Lonline/cmn/sdk/data/model/data_api/DataConfigPostAPI;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Object getConfig(DataConfigPostAPI dataConfigPostAPI, Continuation<? super ServiceResponse<ConfigModel>> continuation) {
                ApiService githubService = GithubAPI.INSTANCE.getGithubService();
                String url = dataConfigPostAPI.getUrl();
                RequestBody requestBodyConvertToRequestBody = AppFuncSDKKt.convertToRequestBody(dataConfigPostAPI.getVersionCode());
                RequestBody requestBodyConvertToRequestBody2 = AppFuncSDKKt.convertToRequestBody(dataConfigPostAPI.getVersionName());
                RequestBody requestBodyConvertToRequestBody3 = AppFuncSDKKt.convertToRequestBody(dataConfigPostAPI.getVersionCode());
                RequestBody requestBodyConvertToRequestBody4 = AppFuncSDKKt.convertToRequestBody(dataConfigPostAPI.getPackageName());
                RequestBody requestBodyConvertToRequestBody5 = AppFuncSDKKt.convertToRequestBody(dataConfigPostAPI.getVersionSDK());
                RequestBody requestBodyConvertToRequestBody6 = AppFuncSDKKt.convertToRequestBody(dataConfigPostAPI.getAppKey());
                return githubService.getConfigAsync(url, requestBodyConvertToRequestBody, requestBodyConvertToRequestBody3, requestBodyConvertToRequestBody2, requestBodyConvertToRequestBody4, requestBodyConvertToRequestBody5, AppFuncSDKKt.convertToRequestBody(dataConfigPostAPI.getDeviceID()), AppFuncSDKKt.convertToRequestBody(dataConfigPostAPI.getClientOS()), AppFuncSDKKt.convertToRequestBody(dataConfigPostAPI.getClientIP()), requestBodyConvertToRequestBody6, AppFuncSDKKt.convertToRequestBody(dataConfigPostAPI.getTime()), AppFuncSDKKt.convertToRequestBody(dataConfigPostAPI.getSign()), AppFuncSDKKt.convertToRequestBody(dataConfigPostAPI.getCPCode()), continuation);
            }
        }
    }

    /* JADX INFO: compiled from: RepositoryManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lonline/cmn/sdk/data/network/RepositoryManager$CheckUpdate;", "", "<init>", "()V", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CheckUpdate {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: RepositoryManager.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lonline/cmn/sdk/data/network/RepositoryManager$CheckUpdate$Companion;", "", "<init>", "()V", "postCheckUpdate", "Lonline/cmn/sdk/data/network/utils_network/ServiceResponse;", "Lonline/cmn/sdk/data/model/CheckUpdateModel;", "dataPostAPI", "Lonline/cmn/sdk/data/model/data_api/DataCheckUpdatePostAPI;", "(Lonline/cmn/sdk/data/model/data_api/DataCheckUpdatePostAPI;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Object postCheckUpdate(DataCheckUpdatePostAPI dataCheckUpdatePostAPI, Continuation<? super ServiceResponse<CheckUpdateModel>> continuation) {
                ApiService githubService = GithubAPI.INSTANCE.getGithubService();
                RequestBody requestBodyConvertToRequestBody = AppFuncSDKKt.convertToRequestBody(dataCheckUpdatePostAPI.getVersionCode());
                RequestBody requestBodyConvertToRequestBody2 = AppFuncSDKKt.convertToRequestBody(dataCheckUpdatePostAPI.getVersionName());
                return githubService.postCheckUpdateAsync(dataCheckUpdatePostAPI.getUrl(), requestBodyConvertToRequestBody, requestBodyConvertToRequestBody2, AppFuncSDKKt.convertToRequestBody(dataCheckUpdatePostAPI.getPackageName()), AppFuncSDKKt.convertToRequestBody(dataCheckUpdatePostAPI.getAppKey()), AppFuncSDKKt.convertToRequestBody(dataCheckUpdatePostAPI.getVersionSDK()), AppFuncSDKKt.convertToRequestBody(dataCheckUpdatePostAPI.getVersionBuild()), AppFuncSDKKt.convertToRequestBody(dataCheckUpdatePostAPI.getBundleId()), AppFuncSDKKt.convertToRequestBody(dataCheckUpdatePostAPI.getDeviceID()), AppFuncSDKKt.convertToRequestBody(dataCheckUpdatePostAPI.getClientIP()), AppFuncSDKKt.convertToRequestBody(dataCheckUpdatePostAPI.getClientOS()), AppFuncSDKKt.convertToRequestBody(dataCheckUpdatePostAPI.getTime()), AppFuncSDKKt.convertToRequestBody(dataCheckUpdatePostAPI.getSign()), AppFuncSDKKt.convertToRequestBody(dataCheckUpdatePostAPI.getCPCode()), continuation);
            }
        }
    }

    /* JADX INFO: compiled from: RepositoryManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lonline/cmn/sdk/data/network/RepositoryManager$Payment;", "", "<init>", "()V", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Payment {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: RepositoryManager.kt */
        @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0006\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\u0006\u0010\u0006\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u0010\u0006\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0015¨\u0006\u0016"}, d2 = {"Lonline/cmn/sdk/data/network/RepositoryManager$Payment$Companion;", "", "<init>", "()V", "postIAPTrack", "Lonline/cmn/sdk/data/network/utils_network/ServiceResponseEmpty;", "dataPostAPI", "Lonline/cmn/sdk/data/model/data_api/DataIAPTrackPostAPI;", "(Lonline/cmn/sdk/data/model/data_api/DataIAPTrackPostAPI;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getListDefinePackage", "Lonline/cmn/sdk/data/network/utils_network/ServiceResponse;", "Lonline/cmn/sdk/data/model/DataDefinePackageModel;", "Lonline/cmn/sdk/data/model/data_api/DataDefinePackagePostAPI;", "(Lonline/cmn/sdk/data/model/data_api/DataDefinePackagePostAPI;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCreateTrans", "Lonline/cmn/sdk/data/model/TransactionModel;", "Lonline/cmn/sdk/data/model/data_api/DataCreateTransPostAPI;", "(Lonline/cmn/sdk/data/model/data_api/DataCreateTransPostAPI;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getChargeToGame", "Lonline/cmn/sdk/data/model/ChargeToGameResultModel;", "Lonline/cmn/sdk/data/model/data_api/DataChargeToGamePostAPI;", "(Lonline/cmn/sdk/data/model/data_api/DataChargeToGamePostAPI;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Object postIAPTrack(DataIAPTrackPostAPI dataIAPTrackPostAPI, Continuation<? super ServiceResponseEmpty> continuation) {
                ApiService githubService = GithubAPI.INSTANCE.getGithubService();
                String url = dataIAPTrackPostAPI.getUrl();
                RequestBody requestBodyConvertToRequestBody = AppFuncSDKKt.convertToRequestBody(dataIAPTrackPostAPI.getVersionCode());
                RequestBody requestBodyConvertToRequestBody2 = AppFuncSDKKt.convertToRequestBody(dataIAPTrackPostAPI.getVersionName());
                RequestBody requestBodyConvertToRequestBody3 = AppFuncSDKKt.convertToRequestBody(dataIAPTrackPostAPI.getVersionCode());
                RequestBody requestBodyConvertToRequestBody4 = AppFuncSDKKt.convertToRequestBody(dataIAPTrackPostAPI.getPackageName());
                RequestBody requestBodyConvertToRequestBody5 = AppFuncSDKKt.convertToRequestBody(dataIAPTrackPostAPI.getVersionSDK());
                RequestBody requestBodyConvertToRequestBody6 = AppFuncSDKKt.convertToRequestBody(dataIAPTrackPostAPI.getDeviceID());
                RequestBody requestBodyConvertToRequestBody7 = AppFuncSDKKt.convertToRequestBody(dataIAPTrackPostAPI.getAppKey());
                RequestBody requestBodyConvertToRequestBody8 = AppFuncSDKKt.convertToRequestBody(dataIAPTrackPostAPI.getClientIP());
                return githubService.postIAPTrackAsync(url, requestBodyConvertToRequestBody, requestBodyConvertToRequestBody3, requestBodyConvertToRequestBody2, requestBodyConvertToRequestBody4, requestBodyConvertToRequestBody5, AppFuncSDKKt.convertToRequestBody(dataIAPTrackPostAPI.getClientOS()), AppFuncSDKKt.convertToRequestBody(dataIAPTrackPostAPI.getData()), requestBodyConvertToRequestBody8, requestBodyConvertToRequestBody7, requestBodyConvertToRequestBody6, AppFuncSDKKt.convertToRequestBody(dataIAPTrackPostAPI.getTime()), AppFuncSDKKt.convertToRequestBody(dataIAPTrackPostAPI.getSign()), AppFuncSDKKt.convertToRequestBody(dataIAPTrackPostAPI.getCPCode()), continuation);
            }

            public final Object getListDefinePackage(DataDefinePackagePostAPI dataDefinePackagePostAPI, Continuation<? super ServiceResponse<DataDefinePackageModel>> continuation) {
                ApiService githubService = GithubAPI.INSTANCE.getGithubService();
                String url = dataDefinePackagePostAPI.getUrl();
                RequestBody requestBodyConvertToRequestBody = AppFuncSDKKt.convertToRequestBody(dataDefinePackagePostAPI.getVersionCode());
                RequestBody requestBodyConvertToRequestBody2 = AppFuncSDKKt.convertToRequestBody(dataDefinePackagePostAPI.getVersionName());
                RequestBody requestBodyConvertToRequestBody3 = AppFuncSDKKt.convertToRequestBody(dataDefinePackagePostAPI.getVersionCode());
                RequestBody requestBodyConvertToRequestBody4 = AppFuncSDKKt.convertToRequestBody(dataDefinePackagePostAPI.getPackageName());
                RequestBody requestBodyConvertToRequestBody5 = AppFuncSDKKt.convertToRequestBody(dataDefinePackagePostAPI.getVersionSDK());
                RequestBody requestBodyConvertToRequestBody6 = AppFuncSDKKt.convertToRequestBody(dataDefinePackagePostAPI.getDeviceID());
                RequestBody requestBodyConvertToRequestBody7 = AppFuncSDKKt.convertToRequestBody(dataDefinePackagePostAPI.getAppKey());
                RequestBody requestBodyConvertToRequestBody8 = AppFuncSDKKt.convertToRequestBody(dataDefinePackagePostAPI.getClientIP());
                return githubService.getListDefinePackageAsync(url, requestBodyConvertToRequestBody, requestBodyConvertToRequestBody3, requestBodyConvertToRequestBody2, requestBodyConvertToRequestBody4, requestBodyConvertToRequestBody5, AppFuncSDKKt.convertToRequestBody(dataDefinePackagePostAPI.getClientOS()), requestBodyConvertToRequestBody8, requestBodyConvertToRequestBody7, AppFuncSDKKt.convertToRequestBody(dataDefinePackagePostAPI.getAccessToken()), requestBodyConvertToRequestBody6, AppFuncSDKKt.convertToRequestBody(dataDefinePackagePostAPI.getTime()), AppFuncSDKKt.convertToRequestBody(dataDefinePackagePostAPI.getSign()), AppFuncSDKKt.convertToRequestBody(dataDefinePackagePostAPI.getCPCode()), continuation);
            }

            public final Object getCreateTrans(DataCreateTransPostAPI dataCreateTransPostAPI, Continuation<? super ServiceResponse<TransactionModel>> continuation) {
                ApiService githubService = GithubAPI.INSTANCE.getGithubService();
                String url = dataCreateTransPostAPI.getUrl();
                RequestBody requestBodyConvertToRequestBody = AppFuncSDKKt.convertToRequestBody(dataCreateTransPostAPI.getVersionCode());
                RequestBody requestBodyConvertToRequestBody2 = AppFuncSDKKt.convertToRequestBody(dataCreateTransPostAPI.getVersionName());
                RequestBody requestBodyConvertToRequestBody3 = AppFuncSDKKt.convertToRequestBody(dataCreateTransPostAPI.getVersionCode());
                RequestBody requestBodyConvertToRequestBody4 = AppFuncSDKKt.convertToRequestBody(dataCreateTransPostAPI.getPackageName());
                RequestBody requestBodyConvertToRequestBody5 = AppFuncSDKKt.convertToRequestBody(dataCreateTransPostAPI.getVersionSDK());
                RequestBody requestBodyConvertToRequestBody6 = AppFuncSDKKt.convertToRequestBody(dataCreateTransPostAPI.getAppKey());
                RequestBody requestBodyConvertToRequestBody7 = AppFuncSDKKt.convertToRequestBody(dataCreateTransPostAPI.getClientIP());
                return githubService.getCreateTransAsync(url, requestBodyConvertToRequestBody, requestBodyConvertToRequestBody3, requestBodyConvertToRequestBody2, requestBodyConvertToRequestBody4, requestBodyConvertToRequestBody5, AppFuncSDKKt.convertToRequestBody(dataCreateTransPostAPI.getClientOS()), requestBodyConvertToRequestBody7, requestBodyConvertToRequestBody6, AppFuncSDKKt.convertToRequestBody(dataCreateTransPostAPI.getOrderId()), AppFuncSDKKt.convertToRequestBody(dataCreateTransPostAPI.getPackageID()), AppFuncSDKKt.convertToRequestBody(dataCreateTransPostAPI.getServerID()), AppFuncSDKKt.convertToRequestBody(dataCreateTransPostAPI.getOtherData()), AppFuncSDKKt.convertToRequestBody(dataCreateTransPostAPI.getAccessToken()), AppFuncSDKKt.convertToRequestBody(dataCreateTransPostAPI.getDeviceID()), AppFuncSDKKt.convertToRequestBody(dataCreateTransPostAPI.getTime()), AppFuncSDKKt.convertToRequestBody(dataCreateTransPostAPI.getSign()), AppFuncSDKKt.convertToRequestBody(dataCreateTransPostAPI.getCPCode()), continuation);
            }

            public final Object getChargeToGame(DataChargeToGamePostAPI dataChargeToGamePostAPI, Continuation<? super ServiceResponse<ChargeToGameResultModel>> continuation) {
                ApiService githubService = GithubAPI.INSTANCE.getGithubService();
                String url = dataChargeToGamePostAPI.getUrl();
                RequestBody requestBodyConvertToRequestBody = AppFuncSDKKt.convertToRequestBody(dataChargeToGamePostAPI.getVersionCode());
                RequestBody requestBodyConvertToRequestBody2 = AppFuncSDKKt.convertToRequestBody(dataChargeToGamePostAPI.getVersionName());
                RequestBody requestBodyConvertToRequestBody3 = AppFuncSDKKt.convertToRequestBody(dataChargeToGamePostAPI.getVersionCode());
                RequestBody requestBodyConvertToRequestBody4 = AppFuncSDKKt.convertToRequestBody(dataChargeToGamePostAPI.getPackageName());
                RequestBody requestBodyConvertToRequestBody5 = AppFuncSDKKt.convertToRequestBody(dataChargeToGamePostAPI.getVersionSDK());
                RequestBody requestBodyConvertToRequestBody6 = AppFuncSDKKt.convertToRequestBody(dataChargeToGamePostAPI.getAppKey());
                RequestBody requestBodyConvertToRequestBody7 = AppFuncSDKKt.convertToRequestBody(dataChargeToGamePostAPI.getClientIP());
                RequestBody requestBodyConvertToRequestBody8 = AppFuncSDKKt.convertToRequestBody(dataChargeToGamePostAPI.getClientOS());
                RequestBody requestBodyConvertToRequestBody9 = AppFuncSDKKt.convertToRequestBody(dataChargeToGamePostAPI.getPackageID());
                RequestBody requestBodyConvertToRequestBody10 = AppFuncSDKKt.convertToRequestBody(dataChargeToGamePostAPI.getTime());
                return githubService.getChargeToGameAsync(url, requestBodyConvertToRequestBody, requestBodyConvertToRequestBody3, requestBodyConvertToRequestBody2, requestBodyConvertToRequestBody4, requestBodyConvertToRequestBody5, requestBodyConvertToRequestBody8, requestBodyConvertToRequestBody7, requestBodyConvertToRequestBody6, requestBodyConvertToRequestBody9, AppFuncSDKKt.convertToRequestBody(dataChargeToGamePostAPI.getAccessToken()), AppFuncSDKKt.convertToRequestBody(dataChargeToGamePostAPI.getTransactionID()), AppFuncSDKKt.convertToRequestBody(dataChargeToGamePostAPI.getOrderIDIAP()), AppFuncSDKKt.convertToRequestBody(dataChargeToGamePostAPI.getPurchaseToken()), AppFuncSDKKt.convertToRequestBody(dataChargeToGamePostAPI.getProductID()), AppFuncSDKKt.convertToRequestBody(dataChargeToGamePostAPI.getOtherData()), AppFuncSDKKt.convertToRequestBody(dataChargeToGamePostAPI.getUseKul()), AppFuncSDKKt.convertToRequestBody(dataChargeToGamePostAPI.getSignatureIAP()), AppFuncSDKKt.convertToRequestBody(dataChargeToGamePostAPI.getDataReceipt()), AppFuncSDKKt.convertToRequestBody(dataChargeToGamePostAPI.getOrderID()), AppFuncSDKKt.convertToRequestBody(dataChargeToGamePostAPI.getServerID()), AppFuncSDKKt.convertToRequestBody(dataChargeToGamePostAPI.getDeviceID()), requestBodyConvertToRequestBody10, AppFuncSDKKt.convertToRequestBody(dataChargeToGamePostAPI.getSign()), AppFuncSDKKt.convertToRequestBody(dataChargeToGamePostAPI.getCPCode()), continuation);
            }
        }
    }
}
