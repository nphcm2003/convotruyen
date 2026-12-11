package online.cmn.sdk.data.manager.iap;

import com.android.billingclient.api.Purchase;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: IAPManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "online.cmn.sdk.data.manager.iap.IAPManager$startConnectionIAP$1$onBillingSetupFinished$1$1", f = "IAPManager.kt", i = {0, 0, 0, 0, 0}, l = {63}, m = "invokeSuspend", n = {"$this$forEach$iv", "element$iv", "it", "$i$f$forEach", "$i$a$-forEach-IAPManager$startConnectionIAP$1$onBillingSetupFinished$1$1$1"}, s = {"L$0", "L$3", "L$4", "I$0", "I$1"}, v = 1)
final class IAPManager$startConnectionIAP$1$onBillingSetupFinished$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Purchase> $purchases;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ IAPManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IAPManager$startConnectionIAP$1$onBillingSetupFinished$1$1(List<Purchase> list, IAPManager iAPManager, Continuation<? super IAPManager$startConnectionIAP$1$onBillingSetupFinished$1$1> continuation) {
        super(2, continuation);
        this.$purchases = list;
        this.this$0 = iAPManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IAPManager$startConnectionIAP$1$onBillingSetupFinished$1$1(this.$purchases, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((IAPManager$startConnectionIAP$1$onBillingSetupFinished$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0046 A[Catch: Exception -> 0x009e, TryCatch #0 {Exception -> 0x009e, blocks: (B:6:0x0020, B:19:0x007e, B:12:0x0040, B:14:0x0046, B:16:0x0056, B:20:0x0089, B:11:0x002f), top: B:29:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:18:0x007d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0089 A[Catch: Exception -> 0x009e, LOOP:0: B:12:0x0040->B:20:0x0089, LOOP_END, TRY_LEAVE, TryCatch #0 {Exception -> 0x009e, blocks: (B:6:0x0020, B:19:0x007e, B:12:0x0040, B:14:0x0046, B:16:0x0056, B:20:0x0089, B:11:0x002f), top: B:29:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x007b -> B:19:0x007e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 0
            java.lang.String r3 = "getString(...)"
            r4 = 1
            if (r1 == 0) goto L2c
            if (r1 != r4) goto L24
            int r1 = r11.I$0
            java.lang.Object r5 = r11.L$4
            com.android.billingclient.api.Purchase r5 = (com.android.billingclient.api.Purchase) r5
            java.lang.Object r6 = r11.L$2
            java.util.Iterator r6 = (java.util.Iterator) r6
            java.lang.Object r7 = r11.L$1
            online.cmn.sdk.data.manager.iap.IAPManager r7 = (online.cmn.sdk.data.manager.iap.IAPManager) r7
            java.lang.Object r8 = r11.L$0
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L9e
            goto L7e
        L24:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L2c:
            kotlin.ResultKt.throwOnFailure(r12)
            java.util.List<com.android.billingclient.api.Purchase> r12 = r11.$purchases     // Catch: java.lang.Exception -> L9e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12)     // Catch: java.lang.Exception -> L9e
            java.lang.Iterable r12 = (java.lang.Iterable) r12     // Catch: java.lang.Exception -> L9e
            online.cmn.sdk.data.manager.iap.IAPManager r1 = r11.this$0     // Catch: java.lang.Exception -> L9e
            java.util.Iterator r5 = r12.iterator()     // Catch: java.lang.Exception -> L9e
            r8 = r12
            r7 = r1
            r1 = r2
            r6 = r5
        L40:
            boolean r12 = r6.hasNext()     // Catch: java.lang.Exception -> L9e
            if (r12 == 0) goto Lbd
            java.lang.Object r12 = r6.next()     // Catch: java.lang.Exception -> L9e
            r5 = r12
            com.android.billingclient.api.Purchase r5 = (com.android.billingclient.api.Purchase) r5     // Catch: java.lang.Exception -> L9e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: java.lang.Exception -> L9e
            boolean r9 = online.cmn.sdk.data.manager.iap.IAPManager.access$isPurchaseSignatureValid(r7, r5)     // Catch: java.lang.Exception -> L9e
            if (r9 == 0) goto L89
            java.lang.String r9 = r5.getPurchaseToken()     // Catch: java.lang.Exception -> L9e
            java.lang.String r10 = "getPurchaseToken(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r10)     // Catch: java.lang.Exception -> L9e
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)     // Catch: java.lang.Exception -> L9e
            r11.L$0 = r10     // Catch: java.lang.Exception -> L9e
            r11.L$1 = r7     // Catch: java.lang.Exception -> L9e
            r11.L$2 = r6     // Catch: java.lang.Exception -> L9e
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)     // Catch: java.lang.Exception -> L9e
            r11.L$3 = r12     // Catch: java.lang.Exception -> L9e
            r11.L$4 = r5     // Catch: java.lang.Exception -> L9e
            r11.I$0 = r1     // Catch: java.lang.Exception -> L9e
            r11.I$1 = r2     // Catch: java.lang.Exception -> L9e
            r11.label = r4     // Catch: java.lang.Exception -> L9e
            java.lang.Object r12 = online.cmn.sdk.data.manager.iap.IAPManager.access$consume(r7, r9, r11)     // Catch: java.lang.Exception -> L9e
            if (r12 != r0) goto L7e
            return r0
        L7e:
            online.cmn.sdk.data.manager.iap.IAPManager$EventIAPManager r12 = r7.getListener()     // Catch: java.lang.Exception -> L9e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: java.lang.Exception -> L9e
            r12.onPaymentSuccess(r5)     // Catch: java.lang.Exception -> L9e
            goto L40
        L89:
            online.cmn.sdk.data.manager.iap.IAPManager$EventIAPManager r12 = r7.getListener()     // Catch: java.lang.Exception -> L9e
            android.app.Activity r5 = r7.getActivity()     // Catch: java.lang.Exception -> L9e
            int r9 = online.cmn.sdk.R.string.purchase_signature_not_validity     // Catch: java.lang.Exception -> L9e
            java.lang.String r5 = r5.getString(r9)     // Catch: java.lang.Exception -> L9e
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r3)     // Catch: java.lang.Exception -> L9e
            r12.onPaymentFailed(r5)     // Catch: java.lang.Exception -> L9e
            goto L40
        L9e:
            r12 = move-exception
            online.cmn.sdk.data.manager.iap.IAPManager r0 = r11.this$0
            online.cmn.sdk.data.manager.iap.IAPManager$EventIAPManager r0 = r0.getListener()
            java.lang.String r12 = r12.getMessage()
            if (r12 != 0) goto Lba
            online.cmn.sdk.data.manager.iap.IAPManager r12 = r11.this$0
            android.app.Activity r12 = r12.getActivity()
            int r1 = online.cmn.sdk.R.string.payment_failed
            java.lang.String r12 = r12.getString(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r3)
        Lba:
            r0.onPaymentFailed(r12)
        Lbd:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: online.cmn.sdk.data.manager.iap.IAPManager$startConnectionIAP$1$onBillingSetupFinished$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
