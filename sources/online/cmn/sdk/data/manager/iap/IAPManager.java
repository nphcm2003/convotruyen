package online.cmn.sdk.data.manager.iap;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ConsumeParams;
import com.android.billingclient.api.ConsumeResponseListener;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.ProductDetailsResponseListener;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesResponseListener;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.android.billingclient.api.QueryProductDetailsResult;
import com.android.billingclient.api.QueryPurchasesParams;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.internal.Constants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import online.cmn.sdk.R;
import online.cmn.sdk.utils.ConstantSDK;

/* JADX INFO: compiled from: IAPManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002,-B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0006\u0010\u0019\u001a\u00020\u0016J\u000e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0005J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010#\u001a\u00020$H\u0082@¢\u0006\u0002\u0010%J\u001e\u0010&\u001a\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010#\u001a\u00020'H\u0082@¢\u0006\u0002\u0010(J\u0016\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lonline/cmn/sdk/data/manager/iap/IAPManager;", "", "activity", "Landroid/app/Activity;", "base64Key", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lonline/cmn/sdk/data/manager/iap/IAPManager$EventIAPManager;", "<init>", "(Landroid/app/Activity;Ljava/lang/String;Lonline/cmn/sdk/data/manager/iap/IAPManager$EventIAPManager;)V", "getActivity", "()Landroid/app/Activity;", "getBase64Key", "()Ljava/lang/String;", "getListener", "()Lonline/cmn/sdk/data/manager/iap/IAPManager$EventIAPManager;", "billingClient", "Lcom/android/billingclient/api/BillingClient;", "purchaseChannel", "Lkotlinx/coroutines/channels/Channel;", "Lonline/cmn/sdk/data/manager/iap/IAPManager$PurchaseResult;", "setupBillingClient", "", "context", "Landroid/content/Context;", "startConnectionIAP", "callIAP", "productID", "isPurchaseSignatureValid", "", FirebaseAnalytics.Event.PURCHASE, "Lcom/android/billingclient/api/Purchase;", "queryProductDetails", "", "Lcom/android/billingclient/api/ProductDetails;", "params", "Lcom/android/billingclient/api/QueryProductDetailsParams$Builder;", "(Lcom/android/billingclient/api/QueryProductDetailsParams$Builder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startPurchaseFlow", "Lcom/android/billingclient/api/BillingFlowParams;", "(Landroid/app/Activity;Lcom/android/billingclient/api/BillingFlowParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consume", Constants.GP_IAP_PURCHASE_TOKEN, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "PurchaseResult", "EventIAPManager", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IAPManager {
    private final Activity activity;
    private final String base64Key;
    private BillingClient billingClient;
    private final EventIAPManager listener;
    private final Channel<PurchaseResult> purchaseChannel;

    /* JADX INFO: compiled from: IAPManager.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lonline/cmn/sdk/data/manager/iap/IAPManager$EventIAPManager;", "", "onPaymentSuccess", "", FirebaseAnalytics.Event.PURCHASE, "Lcom/android/billingclient/api/Purchase;", "onPaymentReady", "onPaymentConnectionErrors", "responseCode", "", "onPaymentFailed", "message", "", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface EventIAPManager {
        void onPaymentConnectionErrors(int responseCode);

        void onPaymentFailed(String message);

        void onPaymentReady();

        void onPaymentSuccess(Purchase purchase);
    }

    public IAPManager(Activity activity, String base64Key, EventIAPManager listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(base64Key, "base64Key");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.activity = activity;
        this.base64Key = base64Key;
        this.listener = listener;
        this.purchaseChannel = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
        setupBillingClient(activity);
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final String getBase64Key() {
        return this.base64Key;
    }

    public final EventIAPManager getListener() {
        return this.listener;
    }

    /* JADX INFO: compiled from: IAPManager.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lonline/cmn/sdk/data/manager/iap/IAPManager$PurchaseResult;", "", "responseCode", "", "purchases", "", "Lcom/android/billingclient/api/Purchase;", "<init>", "(ILjava/util/List;)V", InAppPurchaseConstants.METHOD_GET_RESPONSE_CODE, "()I", "getPurchases", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PurchaseResult {
        private final List<Purchase> purchases;
        private final int responseCode;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PurchaseResult copy$default(PurchaseResult purchaseResult, int i, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = purchaseResult.responseCode;
            }
            if ((i2 & 2) != 0) {
                list = purchaseResult.purchases;
            }
            return purchaseResult.copy(i, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getResponseCode() {
            return this.responseCode;
        }

        public final List<Purchase> component2() {
            return this.purchases;
        }

        public final PurchaseResult copy(int responseCode, List<? extends Purchase> purchases) {
            return new PurchaseResult(responseCode, purchases);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PurchaseResult)) {
                return false;
            }
            PurchaseResult purchaseResult = (PurchaseResult) other;
            return this.responseCode == purchaseResult.responseCode && Intrinsics.areEqual(this.purchases, purchaseResult.purchases);
        }

        public int hashCode() {
            int i = this.responseCode * 31;
            List<Purchase> list = this.purchases;
            return i + (list == null ? 0 : list.hashCode());
        }

        public String toString() {
            return "PurchaseResult(responseCode=" + this.responseCode + ", purchases=" + this.purchases + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public PurchaseResult(int i, List<? extends Purchase> list) {
            this.responseCode = i;
            this.purchases = list;
        }

        public final List<Purchase> getPurchases() {
            return this.purchases;
        }

        public final int getResponseCode() {
            return this.responseCode;
        }
    }

    private final void setupBillingClient(Context context) {
        PendingPurchasesParams pendingPurchasesParamsBuild = PendingPurchasesParams.newBuilder().enableOneTimeProducts().build();
        Intrinsics.checkNotNullExpressionValue(pendingPurchasesParamsBuild, "build(...)");
        BillingClient billingClientBuild = BillingClient.newBuilder(context).enablePendingPurchases(pendingPurchasesParamsBuild).setListener(new PurchasesUpdatedListener() { // from class: online.cmn.sdk.data.manager.iap.IAPManager$$ExternalSyntheticLambda0
            @Override // com.android.billingclient.api.PurchasesUpdatedListener
            public final void onPurchasesUpdated(BillingResult billingResult, List list) {
                IAPManager.setupBillingClient$lambda$0(this.f$0, billingResult, list);
            }
        }).build();
        Intrinsics.checkNotNullExpressionValue(billingClientBuild, "build(...)");
        this.billingClient = billingClientBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupBillingClient$lambda$0(IAPManager iAPManager, BillingResult billingResult, List list) {
        Intrinsics.checkNotNullParameter(billingResult, "billingResult");
        iAPManager.purchaseChannel.mo2052trySendJP2dKIU(new PurchaseResult(billingResult.getResponseCode(), list));
    }

    /* JADX INFO: renamed from: online.cmn.sdk.data.manager.iap.IAPManager$startConnectionIAP$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: IAPManager.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"online/cmn/sdk/data/manager/iap/IAPManager$startConnectionIAP$1", "Lcom/android/billingclient/api/BillingClientStateListener;", InAppPurchaseConstants.METHOD_ON_BILLING_SETUP_FINISHED, "", "billingResult", "Lcom/android/billingclient/api/BillingResult;", InAppPurchaseConstants.METHOD_ON_BILLING_SERVICE_DISCONNECTED, "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C03211 implements BillingClientStateListener {
        C03211() {
        }

        @Override // com.android.billingclient.api.BillingClientStateListener
        public void onBillingSetupFinished(BillingResult billingResult) {
            Intrinsics.checkNotNullParameter(billingResult, "billingResult");
            if (billingResult.getResponseCode() == 0) {
                BillingClient billingClient = IAPManager.this.billingClient;
                if (billingClient == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("billingClient");
                    billingClient = null;
                }
                QueryPurchasesParams queryPurchasesParamsBuild = QueryPurchasesParams.newBuilder().setProductType(BillingClient.ProductType.INAPP).build();
                final IAPManager iAPManager = IAPManager.this;
                billingClient.queryPurchasesAsync(queryPurchasesParamsBuild, new PurchasesResponseListener() { // from class: online.cmn.sdk.data.manager.iap.IAPManager$startConnectionIAP$1$$ExternalSyntheticLambda0
                    @Override // com.android.billingclient.api.PurchasesResponseListener
                    public final void onQueryPurchasesResponse(BillingResult billingResult2, List list) {
                        IAPManager.C03211.onBillingSetupFinished$lambda$0(iAPManager, billingResult2, list);
                    }
                });
                return;
            }
            if (billingResult.getResponseCode() == 3) {
                IAPManager.this.getListener().onPaymentConnectionErrors(billingResult.getResponseCode());
                return;
            }
            IAPManager.this.getListener().onPaymentFailed("responseCode: " + billingResult.getResponseCode() + " " + IAPManager.this.getActivity().getString(R.string.connection_errors_payment));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBillingSetupFinished$lambda$0(IAPManager iAPManager, BillingResult billingResult, List purchases) {
            Intrinsics.checkNotNullParameter(billingResult, "<unused var>");
            Intrinsics.checkNotNullParameter(purchases, "purchases");
            if (!purchases.isEmpty()) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new IAPManager$startConnectionIAP$1$onBillingSetupFinished$1$1(purchases, iAPManager, null), 3, null);
            } else {
                iAPManager.getListener().onPaymentReady();
            }
        }

        @Override // com.android.billingclient.api.BillingClientStateListener
        public void onBillingServiceDisconnected() {
            Log.e(ConstantSDK.LOG_TAG_ERROR, InAppPurchaseConstants.METHOD_ON_BILLING_SERVICE_DISCONNECTED);
        }
    }

    public final void startConnectionIAP() {
        BillingClient billingClient = this.billingClient;
        if (billingClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("billingClient");
            billingClient = null;
        }
        billingClient.startConnection(new C03211());
    }

    /* JADX INFO: renamed from: online.cmn.sdk.data.manager.iap.IAPManager$callIAP$1, reason: invalid class name */
    /* JADX INFO: compiled from: IAPManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "online.cmn.sdk.data.manager.iap.IAPManager$callIAP$1", f = "IAPManager.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {111, 128, 136}, m = "invokeSuspend", n = {"billingResult", "productList", "params", "billingResult", "productList", "params", "productDetails", "productDetailsParamsList", "billingFlowParams", "billingResult", "productList", "params", "productDetails", "productDetailsParamsList", "billingFlowParams", "purchases", "$this$forEach$iv", "element$iv", "it", "$i$f$forEach", "$i$a$-forEach-IAPManager$callIAP$1$1"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$10", "L$11", "I$0", "I$1"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $productID;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$productID = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IAPManager.this.new AnonymousClass1(this.$productID, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:47:0x01a2 A[Catch: Exception -> 0x008c, TRY_LEAVE, TryCatch #0 {Exception -> 0x008c, blocks: (B:8:0x0044, B:45:0x019c, B:47:0x01a2, B:58:0x022a, B:13:0x006d, B:39:0x0172, B:41:0x017d, B:44:0x0185, B:60:0x0233, B:16:0x0084, B:30:0x00f9, B:32:0x0101, B:35:0x0109, B:61:0x024c, B:24:0x00ab, B:26:0x00b1), top: B:69:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:49:0x01af  */
        /* JADX WARN: Code duplicated, block: B:52:0x0208 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:56:0x0217 A[Catch: Exception -> 0x0213, TRY_LEAVE, TryCatch #1 {Exception -> 0x0213, blocks: (B:53:0x0209, B:50:0x01b1, B:56:0x0217), top: B:70:0x0209 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0206 -> B:70:0x0209). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x022a -> B:59:0x0230). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 646
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: online.cmn.sdk.data.manager.iap.IAPManager.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void callIAP(String productID) {
        Intrinsics.checkNotNullParameter(productID, "productID");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(productID, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isPurchaseSignatureValid(Purchase purchase) {
        Security security = Security.INSTANCE;
        String str = this.base64Key;
        String originalJson = purchase.getOriginalJson();
        Intrinsics.checkNotNullExpressionValue(originalJson, "getOriginalJson(...)");
        String signature = purchase.getSignature();
        Intrinsics.checkNotNullExpressionValue(signature, "getSignature(...)");
        return security.verifyPurchase(str, originalJson, signature);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object queryProductDetails(QueryProductDetailsParams.Builder builder, Continuation<? super List<ProductDetails>> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        final SafeContinuation safeContinuation2 = safeContinuation;
        BillingClient billingClient = this.billingClient;
        if (billingClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("billingClient");
            billingClient = null;
        }
        billingClient.queryProductDetailsAsync(builder.build(), new ProductDetailsResponseListener() { // from class: online.cmn.sdk.data.manager.iap.IAPManager$queryProductDetails$2$1
            @Override // com.android.billingclient.api.ProductDetailsResponseListener
            public final void onProductDetailsResponse(BillingResult billingResult, QueryProductDetailsResult productDetailsResult) {
                Intrinsics.checkNotNullParameter(billingResult, "billingResult");
                Intrinsics.checkNotNullParameter(productDetailsResult, "productDetailsResult");
                if (billingResult.getResponseCode() == 0) {
                    List<ProductDetails> productDetailsList = productDetailsResult.getProductDetailsList();
                    Intrinsics.checkNotNullExpressionValue(productDetailsList, "getProductDetailsList(...)");
                    if (!productDetailsList.isEmpty()) {
                        Continuation<List<ProductDetails>> continuation2 = safeContinuation2;
                        Result.Companion companion = Result.INSTANCE;
                        continuation2.resumeWith(Result.m517constructorimpl(productDetailsList));
                        return;
                    } else {
                        Continuation<List<ProductDetails>> continuation3 = safeContinuation2;
                        Result.Companion companion2 = Result.INSTANCE;
                        continuation3.resumeWith(Result.m517constructorimpl(ResultKt.createFailure(new Exception(this.getActivity().getString(R.string.no_matching_packages_found)))));
                        return;
                    }
                }
                Continuation<List<ProductDetails>> continuation4 = safeContinuation2;
                Result.Companion companion3 = Result.INSTANCE;
                continuation4.resumeWith(Result.m517constructorimpl(ResultKt.createFailure(new Exception("responseCode: " + billingResult.getResponseCode() + " - " + this.getActivity().getString(R.string.there_was_an_error)))));
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object startPurchaseFlow(Activity activity, BillingFlowParams billingFlowParams, Continuation<? super PurchaseResult> continuation) {
        BillingClient billingClient = this.billingClient;
        if (billingClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("billingClient");
            billingClient = null;
        }
        billingClient.launchBillingFlow(activity, billingFlowParams);
        return this.purchaseChannel.receive(continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object consume(String str, Continuation<? super String> continuation) throws Throwable {
        ConsumeParams consumeParamsBuild = ConsumeParams.newBuilder().setPurchaseToken(str).build();
        Intrinsics.checkNotNullExpressionValue(consumeParamsBuild, "build(...)");
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        final SafeContinuation safeContinuation2 = safeContinuation;
        BillingClient billingClient = this.billingClient;
        if (billingClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("billingClient");
            billingClient = null;
        }
        billingClient.consumeAsync(consumeParamsBuild, new ConsumeResponseListener() { // from class: online.cmn.sdk.data.manager.iap.IAPManager$consume$2$1
            @Override // com.android.billingclient.api.ConsumeResponseListener
            public final void onConsumeResponse(BillingResult billingResult, String purchaseToken) {
                Intrinsics.checkNotNullParameter(billingResult, "billingResult");
                Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
                int responseCode = billingResult.getResponseCode();
                if (responseCode == 0) {
                    Continuation<String> continuation2 = safeContinuation2;
                    Result.Companion companion = Result.INSTANCE;
                    continuation2.resumeWith(Result.m517constructorimpl(purchaseToken));
                    return;
                }
                if (responseCode == 1) {
                    Continuation<String> continuation3 = safeContinuation2;
                    Result.Companion companion2 = Result.INSTANCE;
                    continuation3.resumeWith(Result.m517constructorimpl(ResultKt.createFailure(new Exception("responseCode: " + billingResult.getResponseCode() + " - " + this.getActivity().getString(R.string.you_have_canceled_your_payment)))));
                    return;
                }
                if (responseCode == 5) {
                    Continuation<String> continuation4 = safeContinuation2;
                    Result.Companion companion3 = Result.INSTANCE;
                    continuation4.resumeWith(Result.m517constructorimpl(ResultKt.createFailure(new Exception("responseCode: " + billingResult.getResponseCode() + " - " + this.getActivity().getString(R.string.payments_are_being_processed_please_try_again_in_a_few_minutes)))));
                    return;
                }
                if (responseCode == 12) {
                    Continuation<String> continuation5 = safeContinuation2;
                    Result.Companion companion4 = Result.INSTANCE;
                    continuation5.resumeWith(Result.m517constructorimpl(ResultKt.createFailure(new Exception("responseCode: " + billingResult.getResponseCode() + " - " + this.getActivity().getString(R.string.not_connect_internet)))));
                    return;
                }
                Continuation<String> continuation6 = safeContinuation2;
                Result.Companion companion5 = Result.INSTANCE;
                continuation6.resumeWith(Result.m517constructorimpl(ResultKt.createFailure(new Exception("responseCode: " + billingResult.getResponseCode() + " - " + this.getActivity().getString(R.string.payment_failed)))));
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
