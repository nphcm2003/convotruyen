package online.cmn.sdk.ui.main.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import androidx.lifecycle.Observer;
import com.android.billingclient.api.Purchase;
import com.facebook.appevents.internal.Constants;
import java.util.Date;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import online.cmn.sdk.R;
import online.cmn.sdk.data.manager.AnalyticsAppManagerSDK;
import online.cmn.sdk.data.manager.SDKFragmentController;
import online.cmn.sdk.data.manager.SessionDataChargeSDK;
import online.cmn.sdk.data.manager.SessionManagerSDK;
import online.cmn.sdk.data.manager.iap.IAPManager;
import online.cmn.sdk.data.model.ChargeDirectModel;
import online.cmn.sdk.data.model.ChargeToGameModel;
import online.cmn.sdk.data.model.ChargeToGameResultModel;
import online.cmn.sdk.data.model.ConfigModel;
import online.cmn.sdk.data.model.DataDefinePackageModel;
import online.cmn.sdk.data.model.DataPaymentModel;
import online.cmn.sdk.data.model.PackageModel;
import online.cmn.sdk.data.model.SessionChargeModel;
import online.cmn.sdk.data.model.TransactionModel;
import online.cmn.sdk.data.model.UserModel;
import online.cmn.sdk.data.model.data_api.DataChargeToGamePostAPI;
import online.cmn.sdk.data.model.data_api.DataConfigPostAPI;
import online.cmn.sdk.data.model.data_api.DataCreateTransPostAPI;
import online.cmn.sdk.data.model.data_api.DataDefinePackagePostAPI;
import online.cmn.sdk.data.model.data_api.DataGetUserByAccessTokenPostAPI;
import online.cmn.sdk.data.network.utils_network.Resource;
import online.cmn.sdk.data.network.utils_network.ResourceKt;
import online.cmn.sdk.data.network.utils_network.ServiceResponse;
import online.cmn.sdk.databinding.ActivityPaymentSdkBinding;
import online.cmn.sdk.ui.SDKManager;
import online.cmn.sdk.ui.base.BaseActivitySDK;
import online.cmn.sdk.ui.view_model.GetConfigVM;
import online.cmn.sdk.ui.view_model.payment.GetChargeToGameVM;
import online.cmn.sdk.ui.view_model.payment.GetCreateTransVM;
import online.cmn.sdk.ui.view_model.payment.GetDefinePackageVM;
import online.cmn.sdk.ui.view_model.user.PostGetUserByAccessTokenVM;
import online.cmn.sdk.utils.AdjustUtilsSDK;
import online.cmn.sdk.utils.AppFuncSDKKt;
import online.cmn.sdk.utils.AppMessage;
import online.cmn.sdk.utils.AppMessageSDKKt;
import online.cmn.sdk.utils.ConstantSDK;
import online.cmn.sdk.utils.DateTimeUtilsSDK;
import online.cmn.sdk.utils.HashUtilsSDK;
import online.cmn.sdk.utils.internet.NetworkUtils;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: compiled from: PaymentSDKActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 Q2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001QB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001c\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u000104H\u0014J\b\u00105\u001a\u000200H\u0002J\b\u00106\u001a\u000200H\u0002J\b\u00107\u001a\u000200H\u0002J\b\u00108\u001a\u000200H\u0002J\b\u00109\u001a\u000200H\u0002J\u0012\u0010:\u001a\u0002002\b\b\u0002\u0010#\u001a\u00020$H\u0002J\b\u0010;\u001a\u000200H\u0002J\b\u0010<\u001a\u000200H\u0002J2\u0010=\u001a\u0002002\u0006\u0010>\u001a\u00020$2\u0006\u0010?\u001a\u00020$2\u0006\u0010@\u001a\u00020$2\u0006\u0010A\u001a\u00020$2\b\b\u0002\u0010B\u001a\u00020$H\u0002J\u0010\u0010C\u001a\u0002002\u0006\u0010D\u001a\u00020EH\u0002J\u0012\u0010F\u001a\u0002002\b\u0010G\u001a\u0004\u0018\u00010$H\u0002J\b\u0010H\u001a\u000200H\u0002J\"\u0010I\u001a\u0002002\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020K2\b\u0010M\u001a\u0004\u0018\u000104H\u0014J\u0012\u0010N\u001a\u0002002\b\u00103\u001a\u0004\u0018\u000104H\u0014J\b\u0010O\u001a\u000200H\u0014J\b\u0010P\u001a\u000200H\u0014R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\n\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010*\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00020+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u0006R"}, d2 = {"Lonline/cmn/sdk/ui/main/activity/PaymentSDKActivity;", "Lonline/cmn/sdk/ui/base/BaseActivitySDK;", "Lonline/cmn/sdk/databinding/ActivityPaymentSdkBinding;", "<init>", "()V", "getDefinePackageVM", "Lonline/cmn/sdk/ui/view_model/payment/GetDefinePackageVM;", "getGetDefinePackageVM", "()Lonline/cmn/sdk/ui/view_model/payment/GetDefinePackageVM;", "getDefinePackageVM$delegate", "Lkotlin/Lazy;", "getConfigVM", "Lonline/cmn/sdk/ui/view_model/GetConfigVM;", "getGetConfigVM", "()Lonline/cmn/sdk/ui/view_model/GetConfigVM;", "getConfigVM$delegate", "getCreateTransVM", "Lonline/cmn/sdk/ui/view_model/payment/GetCreateTransVM;", "getGetCreateTransVM", "()Lonline/cmn/sdk/ui/view_model/payment/GetCreateTransVM;", "getCreateTransVM$delegate", "getChargeToGameVM", "Lonline/cmn/sdk/ui/view_model/payment/GetChargeToGameVM;", "getGetChargeToGameVM", "()Lonline/cmn/sdk/ui/view_model/payment/GetChargeToGameVM;", "getChargeToGameVM$delegate", "postGetUserByAccessTokenVM", "Lonline/cmn/sdk/ui/view_model/user/PostGetUserByAccessTokenVM;", "getPostGetUserByAccessTokenVM", "()Lonline/cmn/sdk/ui/view_model/user/PostGetUserByAccessTokenVM;", "postGetUserByAccessTokenVM$delegate", "iAPManager", "Lonline/cmn/sdk/data/manager/iap/IAPManager;", "sdkFragmentController", "Lonline/cmn/sdk/data/manager/SDKFragmentController;", "typeGetConfig", "", "dataPaymentModel", "Lonline/cmn/sdk/data/model/DataPaymentModel;", "handler", "Landroid/os/Handler;", "userIdOld", "bindingInflater", "Lkotlin/Function1;", "Landroid/view/LayoutInflater;", "getBindingInflater", "()Lkotlin/jvm/functions/Function1;", "initValue", "", "savedInstanceState", "Landroid/os/Bundle;", "intent", "Landroid/content/Intent;", "init", "initIAP", "initFragment", "initAPI", "callAPIRefreshUser", "callAPIGetConfigData", "callAPIGetDefinePackage", "callAPIGetCreateTrans", "callAPIGetChargeToGame", "dataReceipt", "orderIDIAP", "signatureIAP", Constants.GP_IAP_PURCHASE_TOKEN, "useKul", "onPaymentSuccess", "chargeToGameResult", "Lonline/cmn/sdk/data/model/ChargeToGameResultModel;", "onPaymentFail", "e", "refreshVM", "onActivityResult", "requestCode", "", "resultCode", "data", "onNewIntent", "onBackNavigationRequested", "onDestroy", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PaymentSDKActivity extends BaseActivitySDK<ActivityPaymentSdkBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String EXTRA_ORDER = "order-id";
    public static final String EXTRA_OTHER_DATA = "other-data";
    public static final String EXTRA_PACKAGE = "package-id";
    public static final String EXTRA_SERVER = "server-id";
    public static final int REQUEST_CODE_REFRESH_ACCESS_TOKEN = 2102;
    public static final String TYPE_GET_CONFIG_CREATE_TRANS = "type-get-config-create-trans";
    public static final String TYPE_GET_CONFIG_INIT_IAP = "type-get-config-init-iap";
    public static final String TYPE_GET_CONFIG_PAYMENT = "type-get-config-payment";
    public static final String TYPE_GET_CONFIG_REFRESH_USER = "type-get-config-refresh-user";
    private DataPaymentModel dataPaymentModel;

    /* JADX INFO: renamed from: getChargeToGameVM$delegate, reason: from kotlin metadata */
    private final Lazy getChargeToGameVM;

    /* JADX INFO: renamed from: getConfigVM$delegate, reason: from kotlin metadata */
    private final Lazy getConfigVM;

    /* JADX INFO: renamed from: getCreateTransVM$delegate, reason: from kotlin metadata */
    private final Lazy getCreateTransVM;

    /* JADX INFO: renamed from: getDefinePackageVM$delegate, reason: from kotlin metadata */
    private final Lazy getDefinePackageVM;
    private Handler handler;
    private IAPManager iAPManager;

    /* JADX INFO: renamed from: postGetUserByAccessTokenVM$delegate, reason: from kotlin metadata */
    private final Lazy postGetUserByAccessTokenVM;
    private SDKFragmentController sdkFragmentController;
    private String typeGetConfig;
    private String userIdOld;

    public PaymentSDKActivity() {
        final PaymentSDKActivity paymentSDKActivity = this;
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.getDefinePackageVM = LazyKt.lazy(new Function0<GetDefinePackageVM>() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, online.cmn.sdk.ui.view_model.payment.GetDefinePackageVM] */
            @Override // kotlin.jvm.functions.Function0
            public final GetDefinePackageVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(paymentSDKActivity, Reflection.getOrCreateKotlinClass(GetDefinePackageVM.class), qualifier, b);
            }
        });
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.getConfigVM = LazyKt.lazy(new Function0<GetConfigVM>() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, online.cmn.sdk.ui.view_model.GetConfigVM] */
            @Override // kotlin.jvm.functions.Function0
            public final GetConfigVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(paymentSDKActivity, Reflection.getOrCreateKotlinClass(GetConfigVM.class), b2, b3);
            }
        });
        final byte b4 = 0 == true ? 1 : 0;
        final byte b5 = 0 == true ? 1 : 0;
        this.getCreateTransVM = LazyKt.lazy(new Function0<GetCreateTransVM>() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$special$$inlined$viewModel$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, online.cmn.sdk.ui.view_model.payment.GetCreateTransVM] */
            @Override // kotlin.jvm.functions.Function0
            public final GetCreateTransVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(paymentSDKActivity, Reflection.getOrCreateKotlinClass(GetCreateTransVM.class), b4, b5);
            }
        });
        final byte b6 = 0 == true ? 1 : 0;
        final byte b7 = 0 == true ? 1 : 0;
        this.getChargeToGameVM = LazyKt.lazy(new Function0<GetChargeToGameVM>() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$special$$inlined$viewModel$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, online.cmn.sdk.ui.view_model.payment.GetChargeToGameVM] */
            @Override // kotlin.jvm.functions.Function0
            public final GetChargeToGameVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(paymentSDKActivity, Reflection.getOrCreateKotlinClass(GetChargeToGameVM.class), b6, b7);
            }
        });
        final byte b8 = 0 == true ? 1 : 0;
        final byte b9 = 0 == true ? 1 : 0;
        this.postGetUserByAccessTokenVM = LazyKt.lazy(new Function0<PostGetUserByAccessTokenVM>() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$special$$inlined$viewModel$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, online.cmn.sdk.ui.view_model.user.PostGetUserByAccessTokenVM] */
            @Override // kotlin.jvm.functions.Function0
            public final PostGetUserByAccessTokenVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(paymentSDKActivity, Reflection.getOrCreateKotlinClass(PostGetUserByAccessTokenVM.class), b8, b9);
            }
        });
        this.typeGetConfig = "";
        this.dataPaymentModel = new DataPaymentModel(null, null, null, null, null, null, null, null, null, 511, null);
        this.handler = new Handler(Looper.getMainLooper());
        this.userIdOld = "";
    }

    private final GetDefinePackageVM getGetDefinePackageVM() {
        return (GetDefinePackageVM) this.getDefinePackageVM.getValue();
    }

    private final GetConfigVM getGetConfigVM() {
        return (GetConfigVM) this.getConfigVM.getValue();
    }

    private final GetCreateTransVM getGetCreateTransVM() {
        return (GetCreateTransVM) this.getCreateTransVM.getValue();
    }

    private final GetChargeToGameVM getGetChargeToGameVM() {
        return (GetChargeToGameVM) this.getChargeToGameVM.getValue();
    }

    private final PostGetUserByAccessTokenVM getPostGetUserByAccessTokenVM() {
        return (PostGetUserByAccessTokenVM) this.postGetUserByAccessTokenVM.getValue();
    }

    /* JADX INFO: compiled from: PaymentSDKActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lonline/cmn/sdk/ui/main/activity/PaymentSDKActivity$Companion;", "", "<init>", "()V", "REQUEST_CODE_REFRESH_ACCESS_TOKEN", "", "EXTRA_PACKAGE", "", "EXTRA_ORDER", "EXTRA_SERVER", "EXTRA_OTHER_DATA", "TYPE_GET_CONFIG_PAYMENT", "TYPE_GET_CONFIG_REFRESH_USER", "TYPE_GET_CONFIG_INIT_IAP", "TYPE_GET_CONFIG_CREATE_TRANS", "startPaymentActivity", "", "context", "Landroid/content/Context;", "packageId", "orderId", "serverId", "otherData", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ void startPaymentActivity$default(Companion companion, Context context, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 16) != 0) {
                str4 = null;
            }
            companion.startPaymentActivity(context, str, str2, str3, str4);
        }

        public final void startPaymentActivity(Context context, String packageId, String orderId, String serverId, String otherData) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(packageId, "packageId");
            Intrinsics.checkNotNullParameter(orderId, "orderId");
            Intrinsics.checkNotNullParameter(serverId, "serverId");
            Intent intent = new Intent(context, (Class<?>) PaymentSDKActivity.class);
            intent.addFlags(268435456);
            intent.putExtra(PaymentSDKActivity.EXTRA_PACKAGE, packageId);
            intent.putExtra(PaymentSDKActivity.EXTRA_ORDER, orderId);
            intent.putExtra(PaymentSDKActivity.EXTRA_SERVER, serverId);
            intent.putExtra(PaymentSDKActivity.EXTRA_OTHER_DATA, otherData);
            context.startActivity(intent);
        }
    }

    @Override // online.cmn.sdk.ui.base.BaseActivitySDK
    public Function1<LayoutInflater, ActivityPaymentSdkBinding> getBindingInflater() {
        return PaymentSDKActivity$bindingInflater$1.INSTANCE;
    }

    @Override // online.cmn.sdk.ui.base.BaseActivitySDK
    protected void initValue(Bundle savedInstanceState, Intent intent) {
        super.initValue(savedInstanceState, intent);
        init();
        initAPI();
        initIAP();
        initFragment();
    }

    private final void init() {
        setConfig(getUserManager().getConfig());
        this.dataPaymentModel.setDateTime(DateTimeUtilsSDK.INSTANCE.formatTimeToNumber(new Date()));
        this.dataPaymentModel.setDeviceId(AppFuncSDKKt.getMyDeviceId(this));
        DataPaymentModel dataPaymentModel = this.dataPaymentModel;
        UserModel user = getUserManager().getUser();
        dataPaymentModel.setAccessToken(user != null ? user.getAccessToken() : null);
        Intent intent = getIntent();
        if (intent != null) {
            this.dataPaymentModel.setPackageId(AppFuncSDKKt.checkNull(intent.getStringExtra(EXTRA_PACKAGE)));
            this.dataPaymentModel.setOrderId(AppFuncSDKKt.checkNull(intent.getStringExtra(EXTRA_ORDER)));
            this.dataPaymentModel.setServerId(AppFuncSDKKt.checkNull(intent.getStringExtra(EXTRA_SERVER)));
            this.dataPaymentModel.setOtherData(AppFuncSDKKt.checkNull(intent.getStringExtra(EXTRA_OTHER_DATA)));
        }
        AppFuncSDKKt.logMsg("packageId: " + this.dataPaymentModel.getPackageId());
    }

    private final void initIAP() {
        ConfigModel config = getConfig();
        if (config != null) {
            NetworkUtils networkUtils = NetworkUtils.INSTANCE;
            Context baseContext = getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
            if (networkUtils.isNetworkConnected(baseContext)) {
                IAPManager iAPManager = new IAPManager(this, config.getAndroidPKey(), new IAPManager.EventIAPManager() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$initIAP$1$1
                    @Override // online.cmn.sdk.data.manager.iap.IAPManager.EventIAPManager
                    public void onPaymentReady() {
                        this.this$0.callAPIRefreshUser();
                    }

                    @Override // online.cmn.sdk.data.manager.iap.IAPManager.EventIAPManager
                    public void onPaymentSuccess(Purchase purchase) {
                        Intrinsics.checkNotNullParameter(purchase, "purchase");
                        PaymentSDKActivity paymentSDKActivity = this.this$0;
                        String originalJson = purchase.getOriginalJson();
                        Intrinsics.checkNotNullExpressionValue(originalJson, "getOriginalJson(...)");
                        String strCheckNull = AppFuncSDKKt.checkNull(purchase.getOrderId());
                        String signature = purchase.getSignature();
                        Intrinsics.checkNotNullExpressionValue(signature, "getSignature(...)");
                        String purchaseToken = purchase.getPurchaseToken();
                        Intrinsics.checkNotNullExpressionValue(purchaseToken, "getPurchaseToken(...)");
                        paymentSDKActivity.callAPIGetChargeToGame(originalJson, strCheckNull, signature, purchaseToken, "");
                    }

                    @Override // online.cmn.sdk.data.manager.iap.IAPManager.EventIAPManager
                    public void onPaymentConnectionErrors(int responseCode) {
                        if (responseCode == 3) {
                            this.this$0.callAPIRefreshUser();
                            return;
                        }
                        PaymentSDKActivity paymentSDKActivity = this.this$0;
                        paymentSDKActivity.onPaymentFail("responseCode: " + responseCode + paymentSDKActivity.getString(R.string.connection_errors_payment));
                    }

                    @Override // online.cmn.sdk.data.manager.iap.IAPManager.EventIAPManager
                    public void onPaymentFailed(String message) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        this.this$0.onPaymentFail(message);
                    }
                });
                this.iAPManager = iAPManager;
                iAPManager.startConnectionIAP();
                return;
            }
            onPaymentFail(getString(R.string.not_connect_internet));
            return;
        }
        callAPIGetConfigData(TYPE_GET_CONFIG_INIT_IAP);
    }

    private final void initFragment() {
        this.sdkFragmentController = new SDKFragmentController(this, this.handler, new SDKFragmentController.EventFragment() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity.initFragment.1
            @Override // online.cmn.sdk.data.manager.SDKFragmentController.EventFragment
            public void onSuccess(long amount) {
                PaymentSDKActivity paymentSDKActivity = PaymentSDKActivity.this;
                paymentSDKActivity.onPaymentSuccess(new ChargeToGameResultModel(AppFuncSDKKt.checkNull(paymentSDKActivity.dataPaymentModel.getOrderId()), AppFuncSDKKt.checkNull(PaymentSDKActivity.this.dataPaymentModel.getPackageId()), (String) null, amount, (String) null, (String) null, (String) null, AppFuncSDKKt.checkNull(PaymentSDKActivity.this.dataPaymentModel.getOtherData()), 116, (DefaultConstructorMarker) null));
            }

            @Override // online.cmn.sdk.data.manager.SDKFragmentController.EventFragment
            public void onFailed(String message, boolean callAgain) {
                Intrinsics.checkNotNullParameter(message, "message");
                if (callAgain) {
                    PaymentSDKActivity.this.refreshVM();
                    PaymentSDKActivity.this.callAPIRefreshUser();
                } else {
                    PaymentSDKActivity.this.onPaymentFail(message);
                }
            }
        });
    }

    private final void initAPI() {
        PaymentSDKActivity paymentSDKActivity = this;
        getPostGetUserByAccessTokenVM().getResponse().observe(paymentSDKActivity, new Observer() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PaymentSDKActivity.initAPI$lambda$0(this.f$0, (Resource) obj);
            }
        });
        getGetDefinePackageVM().getResponse().observe(paymentSDKActivity, new Observer() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PaymentSDKActivity.initAPI$lambda$1(this.f$0, (Resource) obj);
            }
        });
        getGetCreateTransVM().getResponse().observe(paymentSDKActivity, new Observer() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PaymentSDKActivity.initAPI$lambda$2(this.f$0, (Resource) obj);
            }
        });
        getGetChargeToGameVM().getResponse().observe(paymentSDKActivity, new Observer() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PaymentSDKActivity.initAPI$lambda$3(this.f$0, (Resource) obj);
            }
        });
        getGetConfigVM().getResponse().observe(paymentSDKActivity, new Observer() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$$ExternalSyntheticLambda10
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PaymentSDKActivity.initAPI$lambda$4(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAPI$lambda$0(final PaymentSDKActivity paymentSDKActivity, Resource resource) {
        if (paymentSDKActivity.getPostGetUserByAccessTokenVM().getHasFetchedData()) {
            return;
        }
        switch (resource.getStatus()) {
            case 90:
                paymentSDKActivity.callAPIGetDefinePackage();
                paymentSDKActivity.getPostGetUserByAccessTokenVM().setHasFetchedData(true);
                break;
            case 91:
                paymentSDKActivity.showLoading();
                break;
            case 92:
                try {
                    AppMessage.ShowMessageConfirm showMessageConfirm = new AppMessage.ShowMessageConfirm(paymentSDKActivity, null, null, null, null, null, 62, null);
                    String string = paymentSDKActivity.getString(R.string.notification);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    showMessageConfirm.setTitle(string);
                    String string2 = paymentSDKActivity.getString(R.string.access_token_expired_request_login);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    showMessageConfirm.setMessage(string2);
                    showMessageConfirm.setListener(new AppMessage.EventMessage() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$initAPI$1$1$1
                        @Override // online.cmn.sdk.utils.AppMessage.EventMessage
                        public void onClickCancel() {
                            AppMessage.EventMessage.CC.$default$onClickCancel(this);
                            PaymentSDKActivity paymentSDKActivity2 = this.this$0;
                            paymentSDKActivity2.onPaymentFail(paymentSDKActivity2.getString(R.string.payment_has_been_canceled));
                        }

                        @Override // online.cmn.sdk.utils.AppMessage.EventMessage
                        public void onClickConfirm() {
                            AppMessage.EventMessage.CC.$default$onClickConfirm(this);
                            PaymentSDKActivity paymentSDKActivity2 = this.this$0;
                            UserModel user = paymentSDKActivity2.getUserManager().getUser();
                            paymentSDKActivity2.userIdOld = AppFuncSDKKt.checkNull(user != null ? user.getUserId() : null);
                            this.this$0.hideLoading();
                            this.this$0.getUserManager().logout();
                            MainSDKActivity.INSTANCE.startMainSDKActivity(this.this$0, ConstantSDK.KeyScreen.keyScreenLogin, true);
                        }
                    });
                    showMessageConfirm.show();
                    break;
                } catch (Exception unused) {
                }
                paymentSDKActivity.getPostGetUserByAccessTokenVM().setHasFetchedData(true);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAPI$lambda$1(final PaymentSDKActivity paymentSDKActivity, Resource resource) {
        if (paymentSDKActivity.getGetDefinePackageVM().getHasFetchedData()) {
            return;
        }
        int status = resource.getStatus();
        if (status == 90) {
            Intrinsics.checkNotNull(resource);
            ResourceKt.getResponse(resource, new Function1() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PaymentSDKActivity.initAPI$lambda$1$0(this.f$0, (ServiceResponse) obj);
                }
            }, new Function0() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PaymentSDKActivity.initAPI$lambda$1$1(this.f$0);
                }
            });
            paymentSDKActivity.hideLoading();
            paymentSDKActivity.getGetDefinePackageVM().setHasFetchedData(true);
            return;
        }
        if (status != 92) {
            return;
        }
        paymentSDKActivity.hideLoading();
        paymentSDKActivity.onPaymentFail(resource.getMessage());
        paymentSDKActivity.getGetDefinePackageVM().setHasFetchedData(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initAPI$lambda$1$0(PaymentSDKActivity paymentSDKActivity, ServiceResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        for (PackageModel packageModel : ((DataDefinePackageModel) response.getData()).getData()) {
            if (Intrinsics.areEqual(packageModel.getPackageID(), paymentSDKActivity.dataPaymentModel.getPackageId())) {
                paymentSDKActivity.dataPaymentModel.setProductID(packageModel.getProductIDStore());
                paymentSDKActivity.callAPIGetCreateTrans();
                return Unit.INSTANCE;
            }
        }
        paymentSDKActivity.onPaymentFail(paymentSDKActivity.getString(R.string.no_matching_packages_found));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initAPI$lambda$1$1(PaymentSDKActivity paymentSDKActivity) {
        paymentSDKActivity.onPaymentFail(paymentSDKActivity.getString(R.string.there_was_an_error));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAPI$lambda$2(final PaymentSDKActivity paymentSDKActivity, Resource resource) {
        if (paymentSDKActivity.getGetCreateTransVM().getHasFetchedData()) {
            return;
        }
        int status = resource.getStatus();
        if (status == 90) {
            Intrinsics.checkNotNull(resource);
            ResourceKt.getResponse(resource, new Function1() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PaymentSDKActivity.initAPI$lambda$2$0(this.f$0, (ServiceResponse) obj);
                }
            }, new Function0() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PaymentSDKActivity.initAPI$lambda$2$1(this.f$0);
                }
            });
            paymentSDKActivity.getGetCreateTransVM().setHasFetchedData(true);
        } else {
            if (status != 92) {
                return;
            }
            paymentSDKActivity.onPaymentFail(resource.getMessage());
            paymentSDKActivity.getGetCreateTransVM().setHasFetchedData(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x00e9  */
    public static final Unit initAPI$lambda$2$0(final PaymentSDKActivity paymentSDKActivity, final ServiceResponse response) {
        SDKFragmentController sDKFragmentController;
        Intrinsics.checkNotNullParameter(response, "response");
        paymentSDKActivity.dataPaymentModel.setTransactionId(((TransactionModel) response.getData()).getTransactionID());
        DataPaymentModel dataPaymentModel = paymentSDKActivity.dataPaymentModel;
        UserModel user = paymentSDKActivity.getUserManager().getUser();
        IAPManager iAPManager = null;
        chargeDirectModel = null;
        chargeDirectModel = null;
        ChargeDirectModel chargeDirectModel = null;
        dataPaymentModel.setAccessToken(AppFuncSDKKt.checkNull(user != null ? user.getAccessToken() : null));
        SessionDataChargeSDK.INSTANCE.getInstance().setSessionDataCharge(new SessionChargeModel(AppFuncSDKKt.checkNull(paymentSDKActivity.dataPaymentModel.getPackageId()), AppFuncSDKKt.checkNull(paymentSDKActivity.dataPaymentModel.getServerId()), AppFuncSDKKt.checkNull(paymentSDKActivity.dataPaymentModel.getAccessToken()), AppFuncSDKKt.checkNull(paymentSDKActivity.dataPaymentModel.getTransactionId()), AppFuncSDKKt.checkNull(paymentSDKActivity.dataPaymentModel.getProductID()), AppFuncSDKKt.checkNull(paymentSDKActivity.dataPaymentModel.getOtherData()), AppFuncSDKKt.checkNull(paymentSDKActivity.dataPaymentModel.getOrderId())));
        if (AppFuncSDKKt.checkNull(((TransactionModel) response.getData()).getDenyIAP()).length() > 0) {
            ChargeDirectModel chDr = ((TransactionModel) response.getData()).getChDr();
            if (chDr == null) {
                Handler handler = paymentSDKActivity.handler;
                String string = paymentSDKActivity.getString(R.string.notification);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String denyIAP = ((TransactionModel) response.getData()).getDenyIAP();
                Intrinsics.checkNotNull(denyIAP);
                AppFuncSDKKt.showPopupMessage$default(paymentSDKActivity, handler, string, denyIAP, null, true, new Function0() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PaymentSDKActivity.initAPI$lambda$2$0$2$0(this.f$0, response);
                    }
                }, 8, null);
            } else {
                if (chDr.getIc().length() > 0 && chDr.getAm().length() > 0 && chDr.getMth().size() > 0) {
                    chargeDirectModel = chDr;
                }
                if (chargeDirectModel != null) {
                    if (!paymentSDKActivity.isFinishing() && !paymentSDKActivity.isDestroyed() && (sDKFragmentController = paymentSDKActivity.sdkFragmentController) != null) {
                        sDKFragmentController.setData((TransactionModel) response.getData());
                    }
                } else {
                    Handler handler2 = paymentSDKActivity.handler;
                    String string2 = paymentSDKActivity.getString(R.string.notification);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String denyIAP2 = ((TransactionModel) response.getData()).getDenyIAP();
                    Intrinsics.checkNotNull(denyIAP2);
                    AppFuncSDKKt.showPopupMessage$default(paymentSDKActivity, handler2, string2, denyIAP2, null, true, new Function0() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PaymentSDKActivity.initAPI$lambda$2$0$2$0(this.f$0, response);
                        }
                    }, 8, null);
                }
            }
        } else if (AppFuncSDKKt.checkNull(((TransactionModel) response.getData()).getAskUseCoin()).length() > 0) {
            AppMessage.ShowMessageConfirm.Builder builderShowMessageConfirm = AppMessageSDKKt.showMessageConfirm(paymentSDKActivity);
            String string3 = paymentSDKActivity.getString(R.string.request_request);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            builderShowMessageConfirm.setTitle(string3).setMessage(AppFuncSDKKt.checkNull(((TransactionModel) response.getData()).getAskUseCoin())).setListener(new AppMessage.EventMessage() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$initAPI$3$1$4
                @Override // online.cmn.sdk.utils.AppMessage.EventMessage
                public void onClickConfirm() {
                    AppMessage.EventMessage.CC.$default$onClickConfirm(this);
                    PaymentSDKActivity paymentSDKActivity2 = this.this$0;
                    paymentSDKActivity2.callAPIGetChargeToGame(AppFuncSDKKt.checkNull(paymentSDKActivity2.dataPaymentModel.getOrderId()), AppFuncSDKKt.checkNull(this.this$0.dataPaymentModel.getOrderId()), AppFuncSDKKt.checkNull(this.this$0.dataPaymentModel.getOrderId()), AppFuncSDKKt.checkNull(this.this$0.dataPaymentModel.getOrderId()), "1");
                }

                @Override // online.cmn.sdk.utils.AppMessage.EventMessage
                public void onClickCancel() {
                    AppMessage.EventMessage.CC.$default$onClickCancel(this);
                    PaymentSDKActivity paymentSDKActivity2 = this.this$0;
                    paymentSDKActivity2.onPaymentFail(paymentSDKActivity2.getString(R.string.payment_has_been_canceled));
                }
            }).build();
        } else {
            IAPManager iAPManager2 = paymentSDKActivity.iAPManager;
            if (iAPManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iAPManager");
            } else {
                iAPManager = iAPManager2;
            }
            iAPManager.callIAP(AppFuncSDKKt.checkNull(paymentSDKActivity.dataPaymentModel.getProductID()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initAPI$lambda$2$0$2$0(PaymentSDKActivity paymentSDKActivity, ServiceResponse serviceResponse) {
        paymentSDKActivity.onPaymentFail(((TransactionModel) serviceResponse.getData()).getDenyIAP());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initAPI$lambda$2$1(PaymentSDKActivity paymentSDKActivity) {
        paymentSDKActivity.onPaymentFail(paymentSDKActivity.getString(R.string.there_was_an_error));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAPI$lambda$3(final PaymentSDKActivity paymentSDKActivity, Resource resource) {
        if (paymentSDKActivity.getGetChargeToGameVM().getHasFetchedData()) {
            return;
        }
        switch (resource.getStatus()) {
            case 90:
                paymentSDKActivity.hideLoading();
                Intrinsics.checkNotNull(resource);
                ResourceKt.getResponse(resource, new Function1() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PaymentSDKActivity.initAPI$lambda$3$0(this.f$0, (ServiceResponse) obj);
                    }
                }, new Function0() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PaymentSDKActivity.initAPI$lambda$3$1(this.f$0);
                    }
                });
                break;
            case 91:
                paymentSDKActivity.showLoading();
                break;
            case 92:
                paymentSDKActivity.hideLoading();
                paymentSDKActivity.onPaymentFail(resource.getMessage());
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initAPI$lambda$3$0(PaymentSDKActivity paymentSDKActivity, ServiceResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        SessionManagerSDK.INSTANCE.getInstance().handleDeleteItemChargeToGame(((ChargeToGameResultModel) response.getData()).getOrderID());
        paymentSDKActivity.onPaymentSuccess((ChargeToGameResultModel) response.getData());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initAPI$lambda$3$1(PaymentSDKActivity paymentSDKActivity) {
        paymentSDKActivity.onPaymentFail(paymentSDKActivity.getString(R.string.there_was_an_error));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAPI$lambda$4(final PaymentSDKActivity paymentSDKActivity, Resource resource) {
        if (paymentSDKActivity.getGetConfigVM().getHasFetchedData()) {
            return;
        }
        switch (resource.getStatus()) {
            case 90:
                Intrinsics.checkNotNull(resource);
                ResourceKt.getResponse(resource, new Function1() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PaymentSDKActivity.initAPI$lambda$4$0(this.f$0, (ServiceResponse) obj);
                    }
                }, new Function0() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PaymentSDKActivity.initAPI$lambda$4$1(this.f$0);
                    }
                });
                paymentSDKActivity.hideLoading();
                paymentSDKActivity.getGetConfigVM().setHasFetchedData(true);
                break;
            case 91:
                paymentSDKActivity.showLoading();
                break;
            case 92:
                paymentSDKActivity.hideLoading();
                paymentSDKActivity.onPaymentFail(resource.getMessage());
                paymentSDKActivity.getGetConfigVM().setHasFetchedData(true);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Unit initAPI$lambda$4$0(PaymentSDKActivity paymentSDKActivity, ServiceResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        paymentSDKActivity.getUserManager().storeConfig((ConfigModel) response.getData());
        paymentSDKActivity.setConfig((ConfigModel) response.getData());
        String str = paymentSDKActivity.typeGetConfig;
        switch (str.hashCode()) {
            case -1041441378:
                if (str.equals("type-get-config-refresh-user")) {
                    paymentSDKActivity.callAPIRefreshUser();
                }
                break;
            case -501232456:
                if (str.equals(TYPE_GET_CONFIG_CREATE_TRANS)) {
                    paymentSDKActivity.callAPIGetCreateTrans();
                }
                break;
            case 76837564:
                if (str.equals(TYPE_GET_CONFIG_INIT_IAP)) {
                    paymentSDKActivity.initIAP();
                }
                break;
            case 2116669253:
                if (str.equals(TYPE_GET_CONFIG_PAYMENT)) {
                    paymentSDKActivity.callAPIGetDefinePackage();
                }
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initAPI$lambda$4$1(PaymentSDKActivity paymentSDKActivity) {
        paymentSDKActivity.onPaymentFail(paymentSDKActivity.getString(R.string.there_was_an_error));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void callAPIRefreshUser() {
        UserModel user;
        Context baseContext = getBaseContext();
        if (baseContext == null || (user = getUserManager().getUser()) == null || !getUserManager().isLogged()) {
            return;
        }
        ConfigModel config = getConfig();
        if (config != null) {
            String timeToNumber = DateTimeUtilsSDK.INSTANCE.formatTimeToNumber(new Date());
            String myDeviceId = AppFuncSDKKt.getMyDeviceId(baseContext);
            String versionCodeGame = SDKManager.INSTANCE.getVersionCodeGame();
            String versionCodeGame2 = SDKManager.INSTANCE.getVersionCodeGame();
            String versionNameGame = SDKManager.INSTANCE.getVersionNameGame();
            String packageNameGame = SDKManager.INSTANCE.getPackageNameGame();
            String str = config.getDomainApi() + "/" + config.getUrlGetUserToken();
            String string = getString(R.string.APP_KEY);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (getPostGetUserByAccessTokenVM().callAPI(new DataGetUserByAccessTokenPostAPI(versionCodeGame, versionCodeGame2, versionNameGame, packageNameGame, str, string, user.getAccessToken(), myDeviceId, null, AppFuncSDKKt.getLocalIpAddress(), "android", timeToNumber, HashUtilsSDK.INSTANCE.getHashCodeGetUser(baseContext, user.getAccessToken(), timeToNumber), SessionManagerSDK.INSTANCE.getInstance().getSessionDataCPCode(), 256, null)) != null) {
                return;
            }
        }
        callAPIGetConfigData("type-get-config-refresh-user");
        Unit unit = Unit.INSTANCE;
    }

    static /* synthetic */ void callAPIGetConfigData$default(PaymentSDKActivity paymentSDKActivity, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        paymentSDKActivity.callAPIGetConfigData(str);
    }

    private final void callAPIGetConfigData(String typeGetConfig) {
        this.typeGetConfig = typeGetConfig;
        this.dataPaymentModel.setDateTime(DateTimeUtilsSDK.INSTANCE.formatTimeToNumber(new Date()));
        String versionCodeGame = SDKManager.INSTANCE.getVersionCodeGame();
        String versionCodeGame2 = SDKManager.INSTANCE.getVersionCodeGame();
        String versionNameGame = SDKManager.INSTANCE.getVersionNameGame();
        String packageNameGame = SDKManager.INSTANCE.getPackageNameGame();
        String string = getString(R.string.BASE_URL);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R.string.APP_KEY);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        getGetConfigVM().callAPI(new DataConfigPostAPI(versionCodeGame, versionCodeGame2, versionNameGame, packageNameGame, string, string2, this.dataPaymentModel.getDeviceId(), SDKManager.INSTANCE.getVersionNameSDK(), null, "android", this.dataPaymentModel.getDateTime(), HashUtilsSDK.INSTANCE.getHashCodeConfig(getBaseContext(), this.dataPaymentModel.getDateTime()), SessionManagerSDK.INSTANCE.getInstance().getSessionDataCPCode(), 256, null));
    }

    private final void callAPIGetDefinePackage() {
        Object objCallAPI;
        ConfigModel config = getConfig();
        if (config != null) {
            NetworkUtils networkUtils = NetworkUtils.INSTANCE;
            Context baseContext = getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
            if (networkUtils.isNetworkConnected(baseContext)) {
                this.dataPaymentModel.setDateTime(DateTimeUtilsSDK.INSTANCE.formatTimeToNumber(new Date()));
                UserModel user = getUserManager().getUser();
                String strCheckNull = AppFuncSDKKt.checkNull(user != null ? user.getAccessToken() : null);
                String versionCodeGame = SDKManager.INSTANCE.getVersionCodeGame();
                String versionCodeGame2 = SDKManager.INSTANCE.getVersionCodeGame();
                String versionNameGame = SDKManager.INSTANCE.getVersionNameGame();
                String packageNameGame = SDKManager.INSTANCE.getPackageNameGame();
                String str = config.getDomainApi() + "/" + config.getUrlIAPDefinePackage();
                String deviceId = this.dataPaymentModel.getDeviceId();
                String string = getString(R.string.APP_KEY);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String versionNameSDK = SDKManager.INSTANCE.getVersionNameSDK();
                String localIpAddress = AppFuncSDKKt.getLocalIpAddress();
                String dateTime = this.dataPaymentModel.getDateTime();
                HashUtilsSDK hashUtilsSDK = HashUtilsSDK.INSTANCE;
                Context baseContext2 = getBaseContext();
                Intrinsics.checkNotNullExpressionValue(baseContext2, "getBaseContext(...)");
                objCallAPI = getGetDefinePackageVM().callAPI(new DataDefinePackagePostAPI(versionCodeGame, versionCodeGame2, versionNameGame, packageNameGame, str, string, versionNameSDK, localIpAddress, "android", dateTime, strCheckNull, deviceId, hashUtilsSDK.getHashCodeGetListDefinePackage(baseContext2, strCheckNull, this.dataPaymentModel.getDateTime()), SessionManagerSDK.INSTANCE.getInstance().getSessionDataCPCode()));
            } else {
                onPaymentFail(getString(R.string.not_connect_internet));
                objCallAPI = Unit.INSTANCE;
            }
            if (objCallAPI != null) {
                return;
            }
        }
        callAPIGetConfigData(TYPE_GET_CONFIG_PAYMENT);
        Unit unit = Unit.INSTANCE;
    }

    private final void callAPIGetCreateTrans() {
        Object objCallAPI;
        ConfigModel config = getConfig();
        if (config != null) {
            NetworkUtils networkUtils = NetworkUtils.INSTANCE;
            Context baseContext = getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
            if (networkUtils.isNetworkConnected(baseContext)) {
                this.dataPaymentModel.setDateTime(DateTimeUtilsSDK.INSTANCE.formatTimeToNumber(new Date()));
                UserModel user = getUserManager().getUser();
                String strCheckNull = AppFuncSDKKt.checkNull(user != null ? user.getAccessToken() : null);
                String versionCodeGame = SDKManager.INSTANCE.getVersionCodeGame();
                String versionCodeGame2 = SDKManager.INSTANCE.getVersionCodeGame();
                String versionNameGame = SDKManager.INSTANCE.getVersionNameGame();
                String packageNameGame = SDKManager.INSTANCE.getPackageNameGame();
                String str = config.getDomainApi() + "/" + config.getUrlIAPCreateTrans();
                String deviceId = this.dataPaymentModel.getDeviceId();
                String string = getString(R.string.APP_KEY);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                objCallAPI = getGetCreateTransVM().callAPI(new DataCreateTransPostAPI(versionCodeGame, versionCodeGame2, versionNameGame, packageNameGame, str, string, SDKManager.INSTANCE.getVersionNameSDK(), AppFuncSDKKt.getLocalIpAddress(), "android", this.dataPaymentModel.getDateTime(), AppFuncSDKKt.checkNull(this.dataPaymentModel.getOrderId()), AppFuncSDKKt.checkNull(this.dataPaymentModel.getPackageId()), AppFuncSDKKt.checkNull(this.dataPaymentModel.getServerId()), AppFuncSDKKt.checkNull(this.dataPaymentModel.getOtherData()), strCheckNull, deviceId, HashUtilsSDK.INSTANCE.getHashCodeGetCreateTrans(getBaseContext(), AppFuncSDKKt.checkNull(strCheckNull), AppFuncSDKKt.checkNull(this.dataPaymentModel.getPackageId()), this.dataPaymentModel.getDeviceId(), this.dataPaymentModel.getDateTime()), SessionManagerSDK.INSTANCE.getInstance().getSessionDataCPCode()));
            } else {
                onPaymentFail(getString(R.string.not_connect_internet));
                objCallAPI = Unit.INSTANCE;
            }
            if (objCallAPI != null) {
                return;
            }
        }
        callAPIGetConfigData(TYPE_GET_CONFIG_CREATE_TRANS);
        Unit unit = Unit.INSTANCE;
    }

    static /* synthetic */ void callAPIGetChargeToGame$default(PaymentSDKActivity paymentSDKActivity, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 16) != 0) {
            str5 = "";
        }
        paymentSDKActivity.callAPIGetChargeToGame(str, str2, str3, str4, str5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void callAPIGetChargeToGame(String dataReceipt, String orderIDIAP, String signatureIAP, String purchaseToken, String useKul) {
        Object objCallAPI;
        String strCheckNull = AppFuncSDKKt.checkNull(this.dataPaymentModel.getTransactionId());
        String strCheckNull2 = AppFuncSDKKt.checkNull(this.dataPaymentModel.getAccessToken());
        String strCheckNull3 = AppFuncSDKKt.checkNull(this.dataPaymentModel.getPackageId());
        String strCheckNull4 = AppFuncSDKKt.checkNull(this.dataPaymentModel.getProductID());
        String strCheckNull5 = AppFuncSDKKt.checkNull(this.dataPaymentModel.getOrderId());
        String strCheckNull6 = AppFuncSDKKt.checkNull(this.dataPaymentModel.getServerId());
        String strCheckNull7 = AppFuncSDKKt.checkNull(this.dataPaymentModel.getOtherData());
        this.dataPaymentModel.setDateTime(DateTimeUtilsSDK.INSTANCE.formatTimeToNumber(new Date()));
        this.dataPaymentModel.setDeviceId(AppFuncSDKKt.getMyDeviceId(this));
        if (strCheckNull.length() == 0 || strCheckNull5.length() == 0 || strCheckNull3.length() == 0) {
            strCheckNull2 = AppFuncSDKKt.checkNull(SessionDataChargeSDK.INSTANCE.getInstance().getSessionDataCharge().getAccessToken());
            strCheckNull = AppFuncSDKKt.checkNull(SessionDataChargeSDK.INSTANCE.getInstance().getSessionDataCharge().getTransactionId());
            strCheckNull3 = AppFuncSDKKt.checkNull(SessionDataChargeSDK.INSTANCE.getInstance().getSessionDataCharge().getPackageId());
            strCheckNull4 = AppFuncSDKKt.checkNull(SessionDataChargeSDK.INSTANCE.getInstance().getSessionDataCharge().getProductID());
            strCheckNull5 = AppFuncSDKKt.checkNull(SessionDataChargeSDK.INSTANCE.getInstance().getSessionDataCharge().getOrderId());
            strCheckNull6 = AppFuncSDKKt.checkNull(SessionDataChargeSDK.INSTANCE.getInstance().getSessionDataCharge().getServerId());
            strCheckNull7 = AppFuncSDKKt.checkNull(SessionDataChargeSDK.INSTANCE.getInstance().getSessionDataCharge().getOtherData());
        }
        String string = getBaseContext().getString(R.string.APP_KEY);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = strCheckNull;
        String str2 = strCheckNull3;
        SessionManagerSDK.INSTANCE.getInstance().handleAddItemChargeToGame(new ChargeToGameModel(string, strCheckNull2, strCheckNull, strCheckNull3, AppFuncSDKKt.checkNull(orderIDIAP), strCheckNull4, strCheckNull7, AppFuncSDKKt.checkNull(signatureIAP), AppFuncSDKKt.checkNull(purchaseToken), AppFuncSDKKt.checkNull(dataReceipt), strCheckNull5, strCheckNull6, "android", this.dataPaymentModel.getDeviceId(), this.dataPaymentModel.getDateTime(), HashUtilsSDK.INSTANCE.getHashCodeGetChargeToGame(getBaseContext(), strCheckNull2, strCheckNull5, orderIDIAP, strCheckNull4, this.dataPaymentModel.getDateTime())));
        ConfigModel config = getConfig();
        if (config != null) {
            NetworkUtils networkUtils = NetworkUtils.INSTANCE;
            Context baseContext = getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
            if (networkUtils.isNetworkConnected(baseContext)) {
                String versionCodeGame = SDKManager.INSTANCE.getVersionCodeGame();
                String versionCodeGame2 = SDKManager.INSTANCE.getVersionCodeGame();
                String versionNameGame = SDKManager.INSTANCE.getVersionNameGame();
                String packageNameGame = SDKManager.INSTANCE.getPackageNameGame();
                String str3 = config.getDomainApi() + "/" + config.getUrlIAPChargeToGame();
                String deviceId = this.dataPaymentModel.getDeviceId();
                String strCheckNull8 = AppFuncSDKKt.checkNull(orderIDIAP);
                String strCheckNull9 = AppFuncSDKKt.checkNull(signatureIAP);
                String strCheckNull10 = AppFuncSDKKt.checkNull(purchaseToken);
                String strCheckNull11 = AppFuncSDKKt.checkNull(dataReceipt);
                String localIpAddress = AppFuncSDKKt.getLocalIpAddress();
                String versionNameSDK = SDKManager.INSTANCE.getVersionNameSDK();
                String string2 = getString(R.string.APP_KEY);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                objCallAPI = getGetChargeToGameVM().callAPI(new DataChargeToGamePostAPI(versionCodeGame, versionCodeGame2, versionNameGame, packageNameGame, str3, string2, versionNameSDK, localIpAddress, "android", this.dataPaymentModel.getDateTime(), str2, str, strCheckNull8, strCheckNull10, strCheckNull4, strCheckNull7, useKul, strCheckNull9, strCheckNull11, strCheckNull5, strCheckNull6, strCheckNull2, deviceId, HashUtilsSDK.INSTANCE.getHashCodeGetChargeToGame(getBaseContext(), strCheckNull2, strCheckNull5, orderIDIAP, strCheckNull4, this.dataPaymentModel.getDateTime()), SessionManagerSDK.INSTANCE.getInstance().getSessionDataCPCode()));
            } else {
                onPaymentFail(getString(R.string.not_connect_internet));
                objCallAPI = Unit.INSTANCE;
            }
            if (objCallAPI != null) {
                return;
            }
        }
        onPaymentFail(getString(R.string.there_was_an_error));
        Unit unit = Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPaymentSuccess(final ChargeToGameResultModel chargeToGameResult) {
        AdjustUtilsSDK adjustUtilsSDK = AdjustUtilsSDK.INSTANCE;
        String string = getString(R.string.ADJUST_EVENT_TOTAL_PAYMENT);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        double amount = chargeToGameResult.getAmount();
        UserModel user = getUserManager().getUser();
        adjustUtilsSDK.adjustTrackEventTotalPaymentSuccess(string, amount, user != null ? user.getUserId() : "");
        AdjustUtilsSDK adjustUtilsSDK2 = AdjustUtilsSDK.INSTANCE;
        String string2 = getString(R.string.ADJUST_EVENT_TOKEN_PAYMENT_SUCCESS);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        adjustUtilsSDK2.adjustTrackEvent(string2);
        AnalyticsAppManagerSDK analyticsAppManager = getAnalyticsAppManager();
        UserModel user2 = getUserManager().getUser();
        analyticsAppManager.setEventPaymentSuccess(AppFuncSDKKt.checkNull(user2 != null ? user2.getUserId() : null));
        AnalyticsAppManagerSDK analyticsAppManager2 = getAnalyticsAppManager();
        double amount2 = chargeToGameResult.getAmount();
        UserModel user3 = getUserManager().getUser();
        analyticsAppManager2.setEventTotalPayment(amount2, AppFuncSDKKt.checkNull(user3 != null ? user3.getUserId() : null));
        hideLoading();
        if (SDKManager.INSTANCE.isShowPopupPaymentSuccess()) {
            Handler handler = this.handler;
            String string3 = getString(R.string.notification);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String string4 = getString(R.string.payment_success);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            String string5 = getString(R.string.confirm);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            AppFuncSDKKt.showPopupMessage(this, handler, string3, string4, string5, true, new Function0() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PaymentSDKActivity.onPaymentSuccess$lambda$2(chargeToGameResult, this);
                }
            });
            return;
        }
        SDKManager.PaymentCallback paymentCallback$sdk_release = SDKManager.INSTANCE.getPaymentCallback$sdk_release();
        if (paymentCallback$sdk_release != null) {
            paymentCallback$sdk_release.onPaymentSuccess(chargeToGameResult);
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onPaymentSuccess$lambda$2(ChargeToGameResultModel chargeToGameResultModel, PaymentSDKActivity paymentSDKActivity) {
        SDKManager.PaymentCallback paymentCallback$sdk_release = SDKManager.INSTANCE.getPaymentCallback$sdk_release();
        if (paymentCallback$sdk_release != null) {
            paymentCallback$sdk_release.onPaymentSuccess(chargeToGameResultModel);
        }
        paymentSDKActivity.finish();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPaymentFail(final String e) {
        runOnUiThread(new Runnable() { // from class: online.cmn.sdk.ui.main.activity.PaymentSDKActivity$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                PaymentSDKActivity.onPaymentFail$lambda$0(this.f$0, e);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPaymentFail$lambda$0(PaymentSDKActivity paymentSDKActivity, String str) {
        AdjustUtilsSDK adjustUtilsSDK = AdjustUtilsSDK.INSTANCE;
        String string = paymentSDKActivity.getString(R.string.ADJUST_EVENT_TOKEN_PAYMENT_FAILED);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        adjustUtilsSDK.adjustTrackEvent(string);
        AnalyticsAppManagerSDK analyticsAppManager = paymentSDKActivity.getAnalyticsAppManager();
        UserModel user = paymentSDKActivity.getUserManager().getUser();
        analyticsAppManager.setEventPaymentFailed(AppFuncSDKKt.checkNull(user != null ? user.getUserId() : null), AppFuncSDKKt.checkNull(str));
        AppFuncSDKKt.toast$default((Context) paymentSDKActivity, String.valueOf(str), false, 2, (Object) null);
        paymentSDKActivity.hideLoading();
        SDKManager.PaymentCallback paymentCallback$sdk_release = SDKManager.INSTANCE.getPaymentCallback$sdk_release();
        if (paymentCallback$sdk_release != null) {
            if (str == null) {
                str = paymentSDKActivity.getString(R.string.payment_failed);
                Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
            }
            paymentCallback$sdk_release.onPaymentFail(str);
        }
        paymentSDKActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshVM() {
        getGetConfigVM().setHasFetchedData(false);
        getPostGetUserByAccessTokenVM().setHasFetchedData(false);
        getGetDefinePackageVM().setHasFetchedData(false);
        getGetCreateTransVM().setHasFetchedData(false);
        getGetChargeToGameVM().setHasFetchedData(false);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 2102 && resultCode == -1 && data != null && data.getBooleanExtra(ConstantSDK.KeyIntent.keyIsRefreshUserPayment, false)) {
            UserModel user = getUserManager().getUser();
            String strCheckNull = AppFuncSDKKt.checkNull(user != null ? user.getUserId() : null);
            if (Intrinsics.areEqual(this.userIdOld, strCheckNull) && strCheckNull.length() > 0) {
                refreshVM();
                callAPIRefreshUser();
                return;
            }
            String string = getString(R.string.account_invalid_please_login_again_to_continue);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            AppFuncSDKKt.toast$default((Context) this, string, false, 2, (Object) null);
            hideLoading();
            getUserManager().logout();
            MainSDKActivity.INSTANCE.startMainSDKActivity(this, ConstantSDK.KeyScreen.keyScreenLogin, true);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        SDKFragmentController sDKFragmentController = this.sdkFragmentController;
        if (sDKFragmentController != null) {
            sDKFragmentController.handleIntent(intent);
        }
    }

    @Override // online.cmn.sdk.ui.base.BaseActivitySDK
    protected void onBackNavigationRequested() {
        super.onBackNavigationRequested();
        SDKFragmentController sDKFragmentController = this.sdkFragmentController;
        if (sDKFragmentController != null) {
            sDKFragmentController.handleBackPressed();
        }
    }

    @Override // online.cmn.sdk.ui.base.BaseActivitySDK, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        hideKeyboard();
        SDKFragmentController sDKFragmentController = this.sdkFragmentController;
        if (sDKFragmentController != null) {
            sDKFragmentController.onDestroy();
        }
        this.handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
