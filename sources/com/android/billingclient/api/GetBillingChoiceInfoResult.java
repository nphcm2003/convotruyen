package com.android.billingclient.api;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.android.billingclient:billing-ktx@@9.1.0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0086\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/android/billingclient/api/GetBillingChoiceInfoResult;", "", "billingResult", "Lcom/android/billingclient/api/BillingResult;", "billingChoiceInfo", "Lcom/android/billingclient/api/BillingChoiceInfo;", "<init>", "(Lcom/android/billingclient/api/BillingResult;Lcom/android/billingclient/api/BillingChoiceInfo;)V", "getBillingResult", "()Lcom/android/billingclient/api/BillingResult;", "getBillingChoiceInfo", "()Lcom/android/billingclient/api/BillingChoiceInfo;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "java.com.google.android.libraries.play.billing.public.ktbilling_granule"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetBillingChoiceInfoResult {
    private final BillingResult zza;
    private final BillingChoiceInfo zzb;

    public GetBillingChoiceInfoResult(BillingResult billingResult, BillingChoiceInfo billingChoiceInfo) {
        Intrinsics.checkNotNullParameter(billingResult, "billingResult");
        this.zza = billingResult;
        this.zzb = billingChoiceInfo;
    }

    public static /* synthetic */ GetBillingChoiceInfoResult copy$default(GetBillingChoiceInfoResult getBillingChoiceInfoResult, BillingResult billingResult, BillingChoiceInfo billingChoiceInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            billingResult = getBillingChoiceInfoResult.zza;
        }
        if ((i & 2) != 0) {
            billingChoiceInfo = getBillingChoiceInfoResult.zzb;
        }
        return getBillingChoiceInfoResult.copy(billingResult, billingChoiceInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BillingResult getZza() {
        return this.zza;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BillingChoiceInfo getZzb() {
        return this.zzb;
    }

    public final GetBillingChoiceInfoResult copy(BillingResult billingResult, BillingChoiceInfo billingChoiceInfo) {
        Intrinsics.checkNotNullParameter(billingResult, "billingResult");
        return new GetBillingChoiceInfoResult(billingResult, billingChoiceInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetBillingChoiceInfoResult)) {
            return false;
        }
        GetBillingChoiceInfoResult getBillingChoiceInfoResult = (GetBillingChoiceInfoResult) other;
        return Intrinsics.areEqual(this.zza, getBillingChoiceInfoResult.zza) && Intrinsics.areEqual(this.zzb, getBillingChoiceInfoResult.zzb);
    }

    public final BillingChoiceInfo getBillingChoiceInfo() {
        return this.zzb;
    }

    public final BillingResult getBillingResult() {
        return this.zza;
    }

    public int hashCode() {
        int iHashCode = this.zza.hashCode() * 31;
        BillingChoiceInfo billingChoiceInfo = this.zzb;
        return iHashCode + (billingChoiceInfo == null ? 0 : billingChoiceInfo.hashCode());
    }

    public String toString() {
        return "GetBillingChoiceInfoResult(billingResult=" + this.zza + ", billingChoiceInfo=" + this.zzb + ")";
    }
}
