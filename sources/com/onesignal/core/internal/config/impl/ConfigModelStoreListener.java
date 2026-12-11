package com.onesignal.core.internal.config.impl;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.onesignal.common.modeling.ISingletonModelStoreChangeHandler;
import com.onesignal.common.modeling.ModelChangeTags;
import com.onesignal.common.modeling.ModelChangedArgs;
import com.onesignal.common.threading.ThreadUtilsKt;
import com.onesignal.core.BuildConfig;
import com.onesignal.core.internal.backend.IParamsBackendService;
import com.onesignal.core.internal.config.ConfigModel;
import com.onesignal.core.internal.config.ConfigModelStore;
import com.onesignal.core.internal.startup.IStartableService;
import com.onesignal.user.internal.subscriptions.ISubscriptionManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfigModelStoreListener.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00152\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u0015B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/onesignal/core/internal/config/impl/ConfigModelStoreListener;", "Lcom/onesignal/core/internal/startup/IStartableService;", "Lcom/onesignal/common/modeling/ISingletonModelStoreChangeHandler;", "Lcom/onesignal/core/internal/config/ConfigModel;", "_configModelStore", "Lcom/onesignal/core/internal/config/ConfigModelStore;", "_paramsBackendService", "Lcom/onesignal/core/internal/backend/IParamsBackendService;", "_subscriptionManager", "Lcom/onesignal/user/internal/subscriptions/ISubscriptionManager;", "(Lcom/onesignal/core/internal/config/ConfigModelStore;Lcom/onesignal/core/internal/backend/IParamsBackendService;Lcom/onesignal/user/internal/subscriptions/ISubscriptionManager;)V", "fetchParams", "", "onModelReplaced", DeviceRequestsHelper.DEVICE_INFO_MODEL, ViewHierarchyConstants.TAG_KEY, "", "onModelUpdated", "args", "Lcom/onesignal/common/modeling/ModelChangedArgs;", "start", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ConfigModelStoreListener implements IStartableService, ISingletonModelStoreChangeHandler<ConfigModel> {
    private static final int INCREASE_BETWEEN_RETRIES = 10000;
    private static final int MAX_WAIT_BETWEEN_RETRIES = 90000;
    private static final int MIN_WAIT_BETWEEN_RETRIES = 30000;
    private final ConfigModelStore _configModelStore;
    private final IParamsBackendService _paramsBackendService;
    private final ISubscriptionManager _subscriptionManager;

    public ConfigModelStoreListener(ConfigModelStore _configModelStore, IParamsBackendService _paramsBackendService, ISubscriptionManager _subscriptionManager) {
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_paramsBackendService, "_paramsBackendService");
        Intrinsics.checkNotNullParameter(_subscriptionManager, "_subscriptionManager");
        this._configModelStore = _configModelStore;
        this._paramsBackendService = _paramsBackendService;
        this._subscriptionManager = _subscriptionManager;
    }

    @Override // com.onesignal.core.internal.startup.IStartableService
    public void start() {
        this._configModelStore.subscribe((ISingletonModelStoreChangeHandler) this);
        fetchParams();
    }

    @Override // com.onesignal.common.modeling.ISingletonModelStoreChangeHandler
    public void onModelUpdated(ModelChangedArgs args, String tag) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.areEqual(args.getProperty(), "appId")) {
            fetchParams();
        }
    }

    @Override // com.onesignal.common.modeling.ISingletonModelStoreChangeHandler
    public void onModelReplaced(ConfigModel model, String tag) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.areEqual(tag, ModelChangeTags.NORMAL)) {
            fetchParams();
        }
    }

    private final void fetchParams() {
        String appId = this._configModelStore.getModel().getAppId();
        if (appId.length() == 0) {
            return;
        }
        ThreadUtilsKt.suspendifyOnThread$default(0, new AnonymousClass1(appId, this, null), 1, null);
    }

    /* JADX INFO: renamed from: com.onesignal.core.internal.config.impl.ConfigModelStoreListener$fetchParams$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConfigModelStoreListener.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.core.internal.config.impl.ConfigModelStoreListener$fetchParams$1", f = "ConfigModelStoreListener.kt", i = {0, 0, 1, 1}, l = {70, 120}, m = "invokeSuspend", n = {"androidParamsRetries", "success", "androidParamsRetries", "success"}, s = {"I$0", "I$1", "I$0", "I$1"})
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $appId;
        int I$0;
        int I$1;
        int label;
        final /* synthetic */ ConfigModelStoreListener this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, ConfigModelStoreListener configModelStoreListener, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$appId = str;
            this.this$0 = configModelStoreListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$appId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0065  */
        /* JADX WARN: Code duplicated, block: B:20:0x0077 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x0078  */
        /* JADX WARN: Code duplicated, block: B:24:0x00d8 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007b, B:24:0x00d8, B:25:0x00df, B:27:0x00e5, B:28:0x00ec, B:30:0x00f2, B:31:0x00f9, B:33:0x00ff, B:34:0x0106, B:36:0x010c, B:37:0x0113, B:39:0x0119, B:40:0x0120, B:42:0x0126, B:43:0x012d, B:45:0x0133, B:46:0x013a, B:48:0x0140, B:49:0x0147, B:51:0x014d, B:52:0x0158, B:54:0x015e, B:55:0x0167, B:57:0x0171, B:58:0x017e, B:60:0x0188, B:61:0x0195, B:63:0x019f, B:64:0x01ac, B:66:0x01b6, B:67:0x01c3, B:69:0x01cd, B:70:0x01d8, B:72:0x01e2, B:73:0x01ed, B:75:0x01f7, B:76:0x0202, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:27:0x00e5 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007b, B:24:0x00d8, B:25:0x00df, B:27:0x00e5, B:28:0x00ec, B:30:0x00f2, B:31:0x00f9, B:33:0x00ff, B:34:0x0106, B:36:0x010c, B:37:0x0113, B:39:0x0119, B:40:0x0120, B:42:0x0126, B:43:0x012d, B:45:0x0133, B:46:0x013a, B:48:0x0140, B:49:0x0147, B:51:0x014d, B:52:0x0158, B:54:0x015e, B:55:0x0167, B:57:0x0171, B:58:0x017e, B:60:0x0188, B:61:0x0195, B:63:0x019f, B:64:0x01ac, B:66:0x01b6, B:67:0x01c3, B:69:0x01cd, B:70:0x01d8, B:72:0x01e2, B:73:0x01ed, B:75:0x01f7, B:76:0x0202, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x00f2 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007b, B:24:0x00d8, B:25:0x00df, B:27:0x00e5, B:28:0x00ec, B:30:0x00f2, B:31:0x00f9, B:33:0x00ff, B:34:0x0106, B:36:0x010c, B:37:0x0113, B:39:0x0119, B:40:0x0120, B:42:0x0126, B:43:0x012d, B:45:0x0133, B:46:0x013a, B:48:0x0140, B:49:0x0147, B:51:0x014d, B:52:0x0158, B:54:0x015e, B:55:0x0167, B:57:0x0171, B:58:0x017e, B:60:0x0188, B:61:0x0195, B:63:0x019f, B:64:0x01ac, B:66:0x01b6, B:67:0x01c3, B:69:0x01cd, B:70:0x01d8, B:72:0x01e2, B:73:0x01ed, B:75:0x01f7, B:76:0x0202, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:33:0x00ff A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007b, B:24:0x00d8, B:25:0x00df, B:27:0x00e5, B:28:0x00ec, B:30:0x00f2, B:31:0x00f9, B:33:0x00ff, B:34:0x0106, B:36:0x010c, B:37:0x0113, B:39:0x0119, B:40:0x0120, B:42:0x0126, B:43:0x012d, B:45:0x0133, B:46:0x013a, B:48:0x0140, B:49:0x0147, B:51:0x014d, B:52:0x0158, B:54:0x015e, B:55:0x0167, B:57:0x0171, B:58:0x017e, B:60:0x0188, B:61:0x0195, B:63:0x019f, B:64:0x01ac, B:66:0x01b6, B:67:0x01c3, B:69:0x01cd, B:70:0x01d8, B:72:0x01e2, B:73:0x01ed, B:75:0x01f7, B:76:0x0202, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:36:0x010c A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007b, B:24:0x00d8, B:25:0x00df, B:27:0x00e5, B:28:0x00ec, B:30:0x00f2, B:31:0x00f9, B:33:0x00ff, B:34:0x0106, B:36:0x010c, B:37:0x0113, B:39:0x0119, B:40:0x0120, B:42:0x0126, B:43:0x012d, B:45:0x0133, B:46:0x013a, B:48:0x0140, B:49:0x0147, B:51:0x014d, B:52:0x0158, B:54:0x015e, B:55:0x0167, B:57:0x0171, B:58:0x017e, B:60:0x0188, B:61:0x0195, B:63:0x019f, B:64:0x01ac, B:66:0x01b6, B:67:0x01c3, B:69:0x01cd, B:70:0x01d8, B:72:0x01e2, B:73:0x01ed, B:75:0x01f7, B:76:0x0202, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x0119 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007b, B:24:0x00d8, B:25:0x00df, B:27:0x00e5, B:28:0x00ec, B:30:0x00f2, B:31:0x00f9, B:33:0x00ff, B:34:0x0106, B:36:0x010c, B:37:0x0113, B:39:0x0119, B:40:0x0120, B:42:0x0126, B:43:0x012d, B:45:0x0133, B:46:0x013a, B:48:0x0140, B:49:0x0147, B:51:0x014d, B:52:0x0158, B:54:0x015e, B:55:0x0167, B:57:0x0171, B:58:0x017e, B:60:0x0188, B:61:0x0195, B:63:0x019f, B:64:0x01ac, B:66:0x01b6, B:67:0x01c3, B:69:0x01cd, B:70:0x01d8, B:72:0x01e2, B:73:0x01ed, B:75:0x01f7, B:76:0x0202, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:42:0x0126 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007b, B:24:0x00d8, B:25:0x00df, B:27:0x00e5, B:28:0x00ec, B:30:0x00f2, B:31:0x00f9, B:33:0x00ff, B:34:0x0106, B:36:0x010c, B:37:0x0113, B:39:0x0119, B:40:0x0120, B:42:0x0126, B:43:0x012d, B:45:0x0133, B:46:0x013a, B:48:0x0140, B:49:0x0147, B:51:0x014d, B:52:0x0158, B:54:0x015e, B:55:0x0167, B:57:0x0171, B:58:0x017e, B:60:0x0188, B:61:0x0195, B:63:0x019f, B:64:0x01ac, B:66:0x01b6, B:67:0x01c3, B:69:0x01cd, B:70:0x01d8, B:72:0x01e2, B:73:0x01ed, B:75:0x01f7, B:76:0x0202, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:45:0x0133 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007b, B:24:0x00d8, B:25:0x00df, B:27:0x00e5, B:28:0x00ec, B:30:0x00f2, B:31:0x00f9, B:33:0x00ff, B:34:0x0106, B:36:0x010c, B:37:0x0113, B:39:0x0119, B:40:0x0120, B:42:0x0126, B:43:0x012d, B:45:0x0133, B:46:0x013a, B:48:0x0140, B:49:0x0147, B:51:0x014d, B:52:0x0158, B:54:0x015e, B:55:0x0167, B:57:0x0171, B:58:0x017e, B:60:0x0188, B:61:0x0195, B:63:0x019f, B:64:0x01ac, B:66:0x01b6, B:67:0x01c3, B:69:0x01cd, B:70:0x01d8, B:72:0x01e2, B:73:0x01ed, B:75:0x01f7, B:76:0x0202, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:48:0x0140 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007b, B:24:0x00d8, B:25:0x00df, B:27:0x00e5, B:28:0x00ec, B:30:0x00f2, B:31:0x00f9, B:33:0x00ff, B:34:0x0106, B:36:0x010c, B:37:0x0113, B:39:0x0119, B:40:0x0120, B:42:0x0126, B:43:0x012d, B:45:0x0133, B:46:0x013a, B:48:0x0140, B:49:0x0147, B:51:0x014d, B:52:0x0158, B:54:0x015e, B:55:0x0167, B:57:0x0171, B:58:0x017e, B:60:0x0188, B:61:0x0195, B:63:0x019f, B:64:0x01ac, B:66:0x01b6, B:67:0x01c3, B:69:0x01cd, B:70:0x01d8, B:72:0x01e2, B:73:0x01ed, B:75:0x01f7, B:76:0x0202, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:51:0x014d A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007b, B:24:0x00d8, B:25:0x00df, B:27:0x00e5, B:28:0x00ec, B:30:0x00f2, B:31:0x00f9, B:33:0x00ff, B:34:0x0106, B:36:0x010c, B:37:0x0113, B:39:0x0119, B:40:0x0120, B:42:0x0126, B:43:0x012d, B:45:0x0133, B:46:0x013a, B:48:0x0140, B:49:0x0147, B:51:0x014d, B:52:0x0158, B:54:0x015e, B:55:0x0167, B:57:0x0171, B:58:0x017e, B:60:0x0188, B:61:0x0195, B:63:0x019f, B:64:0x01ac, B:66:0x01b6, B:67:0x01c3, B:69:0x01cd, B:70:0x01d8, B:72:0x01e2, B:73:0x01ed, B:75:0x01f7, B:76:0x0202, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:54:0x015e A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007b, B:24:0x00d8, B:25:0x00df, B:27:0x00e5, B:28:0x00ec, B:30:0x00f2, B:31:0x00f9, B:33:0x00ff, B:34:0x0106, B:36:0x010c, B:37:0x0113, B:39:0x0119, B:40:0x0120, B:42:0x0126, B:43:0x012d, B:45:0x0133, B:46:0x013a, B:48:0x0140, B:49:0x0147, B:51:0x014d, B:52:0x0158, B:54:0x015e, B:55:0x0167, B:57:0x0171, B:58:0x017e, B:60:0x0188, B:61:0x0195, B:63:0x019f, B:64:0x01ac, B:66:0x01b6, B:67:0x01c3, B:69:0x01cd, B:70:0x01d8, B:72:0x01e2, B:73:0x01ed, B:75:0x01f7, B:76:0x0202, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x0171 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007b, B:24:0x00d8, B:25:0x00df, B:27:0x00e5, B:28:0x00ec, B:30:0x00f2, B:31:0x00f9, B:33:0x00ff, B:34:0x0106, B:36:0x010c, B:37:0x0113, B:39:0x0119, B:40:0x0120, B:42:0x0126, B:43:0x012d, B:45:0x0133, B:46:0x013a, B:48:0x0140, B:49:0x0147, B:51:0x014d, B:52:0x0158, B:54:0x015e, B:55:0x0167, B:57:0x0171, B:58:0x017e, B:60:0x0188, B:61:0x0195, B:63:0x019f, B:64:0x01ac, B:66:0x01b6, B:67:0x01c3, B:69:0x01cd, B:70:0x01d8, B:72:0x01e2, B:73:0x01ed, B:75:0x01f7, B:76:0x0202, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:60:0x0188 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007b, B:24:0x00d8, B:25:0x00df, B:27:0x00e5, B:28:0x00ec, B:30:0x00f2, B:31:0x00f9, B:33:0x00ff, B:34:0x0106, B:36:0x010c, B:37:0x0113, B:39:0x0119, B:40:0x0120, B:42:0x0126, B:43:0x012d, B:45:0x0133, B:46:0x013a, B:48:0x0140, B:49:0x0147, B:51:0x014d, B:52:0x0158, B:54:0x015e, B:55:0x0167, B:57:0x0171, B:58:0x017e, B:60:0x0188, B:61:0x0195, B:63:0x019f, B:64:0x01ac, B:66:0x01b6, B:67:0x01c3, B:69:0x01cd, B:70:0x01d8, B:72:0x01e2, B:73:0x01ed, B:75:0x01f7, B:76:0x0202, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:63:0x019f A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007b, B:24:0x00d8, B:25:0x00df, B:27:0x00e5, B:28:0x00ec, B:30:0x00f2, B:31:0x00f9, B:33:0x00ff, B:34:0x0106, B:36:0x010c, B:37:0x0113, B:39:0x0119, B:40:0x0120, B:42:0x0126, B:43:0x012d, B:45:0x0133, B:46:0x013a, B:48:0x0140, B:49:0x0147, B:51:0x014d, B:52:0x0158, B:54:0x015e, B:55:0x0167, B:57:0x0171, B:58:0x017e, B:60:0x0188, B:61:0x0195, B:63:0x019f, B:64:0x01ac, B:66:0x01b6, B:67:0x01c3, B:69:0x01cd, B:70:0x01d8, B:72:0x01e2, B:73:0x01ed, B:75:0x01f7, B:76:0x0202, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:66:0x01b6 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007b, B:24:0x00d8, B:25:0x00df, B:27:0x00e5, B:28:0x00ec, B:30:0x00f2, B:31:0x00f9, B:33:0x00ff, B:34:0x0106, B:36:0x010c, B:37:0x0113, B:39:0x0119, B:40:0x0120, B:42:0x0126, B:43:0x012d, B:45:0x0133, B:46:0x013a, B:48:0x0140, B:49:0x0147, B:51:0x014d, B:52:0x0158, B:54:0x015e, B:55:0x0167, B:57:0x0171, B:58:0x017e, B:60:0x0188, B:61:0x0195, B:63:0x019f, B:64:0x01ac, B:66:0x01b6, B:67:0x01c3, B:69:0x01cd, B:70:0x01d8, B:72:0x01e2, B:73:0x01ed, B:75:0x01f7, B:76:0x0202, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:69:0x01cd A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007b, B:24:0x00d8, B:25:0x00df, B:27:0x00e5, B:28:0x00ec, B:30:0x00f2, B:31:0x00f9, B:33:0x00ff, B:34:0x0106, B:36:0x010c, B:37:0x0113, B:39:0x0119, B:40:0x0120, B:42:0x0126, B:43:0x012d, B:45:0x0133, B:46:0x013a, B:48:0x0140, B:49:0x0147, B:51:0x014d, B:52:0x0158, B:54:0x015e, B:55:0x0167, B:57:0x0171, B:58:0x017e, B:60:0x0188, B:61:0x0195, B:63:0x019f, B:64:0x01ac, B:66:0x01b6, B:67:0x01c3, B:69:0x01cd, B:70:0x01d8, B:72:0x01e2, B:73:0x01ed, B:75:0x01f7, B:76:0x0202, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:72:0x01e2 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007b, B:24:0x00d8, B:25:0x00df, B:27:0x00e5, B:28:0x00ec, B:30:0x00f2, B:31:0x00f9, B:33:0x00ff, B:34:0x0106, B:36:0x010c, B:37:0x0113, B:39:0x0119, B:40:0x0120, B:42:0x0126, B:43:0x012d, B:45:0x0133, B:46:0x013a, B:48:0x0140, B:49:0x0147, B:51:0x014d, B:52:0x0158, B:54:0x015e, B:55:0x0167, B:57:0x0171, B:58:0x017e, B:60:0x0188, B:61:0x0195, B:63:0x019f, B:64:0x01ac, B:66:0x01b6, B:67:0x01c3, B:69:0x01cd, B:70:0x01d8, B:72:0x01e2, B:73:0x01ed, B:75:0x01f7, B:76:0x0202, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:75:0x01f7 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:22:0x007b, B:24:0x00d8, B:25:0x00df, B:27:0x00e5, B:28:0x00ec, B:30:0x00f2, B:31:0x00f9, B:33:0x00ff, B:34:0x0106, B:36:0x010c, B:37:0x0113, B:39:0x0119, B:40:0x0120, B:42:0x0126, B:43:0x012d, B:45:0x0133, B:46:0x013a, B:48:0x0140, B:49:0x0147, B:51:0x014d, B:52:0x0158, B:54:0x015e, B:55:0x0167, B:57:0x0171, B:58:0x017e, B:60:0x0188, B:61:0x0195, B:63:0x019f, B:64:0x01ac, B:66:0x01b6, B:67:0x01c3, B:69:0x01cd, B:70:0x01d8, B:72:0x01e2, B:73:0x01ed, B:75:0x01f7, B:76:0x0202, B:10:0x0025), top: B:96:0x0025 }] */
        /* JADX WARN: Code duplicated, block: B:92:0x025c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x020f -> B:91:0x025a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x0255 -> B:90:0x0258). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:21:0x0078
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 607
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.config.impl.ConfigModelStoreListener.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
