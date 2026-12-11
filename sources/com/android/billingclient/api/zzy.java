package com.android.billingclient.api;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.google.android.gms.internal.play_billing.zzjl;
import com.google.android.gms.internal.play_billing.zzjs;
import com.google.android.gms.internal.play_billing.zzjz;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;

/* JADX INFO: compiled from: com.android.billingclient:billing@@9.1.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzy extends BroadcastReceiver {
    final /* synthetic */ zzz zza;
    private boolean zzb;
    private final boolean zzc;

    zzy(zzz zzzVar, boolean z) {
        Objects.requireNonNull(zzzVar);
        this.zza = zzzVar;
        this.zzc = z;
    }

    private final void zzd(Bundle bundle, BillingResult billingResult, int i, zzjz zzjzVar, long j, boolean z) {
        try {
            if (bundle.getByteArray("FAILURE_LOGGING_PAYLOAD") != null) {
                this.zza.zze.zzd(zzjl.zzc(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD")), j, z);
            } else {
                this.zza.zze.zzd(zzdc.zzb(zzjs.BILLING_RESULT_RECEIVED_FROM_PHONESKY, i, billingResult, null, zzjzVar), j, z);
            }
        } catch (Throwable unused) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        byte b;
        zzjz zzjzVar;
        int i;
        BillingResult billingResultZzi;
        int iIntValue;
        String action = intent.getAction();
        int iHashCode = action.hashCode();
        if (iHashCode != -1484087650) {
            if (iHashCode != -337612916) {
                if (iHashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                    b = 2;
                } else {
                    b = -1;
                }
            } else if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                b = 1;
            } else {
                b = -1;
            }
        } else if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
            b = 0;
        } else {
            b = -1;
        }
        if (b == 0) {
            zzjzVar = zzjz.PURCHASES_UPDATED_ACTION;
        } else if (b != 1) {
            zzjzVar = b != 2 ? zzjz.BROADCAST_ACTION_UNSPECIFIED : zzjz.ALTERNATIVE_BILLING_ACTION;
        } else {
            zzjzVar = zzjz.LOCAL_PURCHASES_UPDATED_ACTION;
        }
        zzjz zzjzVar2 = zzjzVar;
        zzjz zzjzVar3 = zzjz.LOCAL_PURCHASES_UPDATED_ACTION;
        if (zzjzVar2.equals(zzjzVar3) || zzjzVar2.equals(zzjz.ALTERNATIVE_BILLING_ACTION)) {
            i = 2;
        } else {
            i = zzjzVar2.equals(zzjz.PURCHASES_UPDATED_ACTION) ? 32 : 1;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingBroadcastManager", "Bundle is null.");
            zzz zzzVar = this.zza;
            zzdd zzddVar = zzzVar.zze;
            zzjs zzjsVar = zzjs.NULL_BUNDLE_IN_BROADCAST_RECEIVER;
            BillingResult billingResult = zzdh.zzh;
            zzddVar.zza(zzdc.zzb(zzjsVar, i, billingResult, null, zzjzVar2));
            if (zzzVar.zzb != null) {
                zzzVar.zzb.onPurchasesUpdated(billingResult, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = com.google.android.gms.internal.play_billing.zzc.zza;
            if (intent == null) {
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingHelper", "Got null intent!");
                BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
                builderNewBuilder.setResponseCode(6);
                builderNewBuilder.setOnPurchasesUpdatedSubResponseCode(0);
                builderNewBuilder.setDebugMessage("An internal error occurred.");
                billingResultZzi = builderNewBuilder.build();
            } else {
                BillingResult.Builder builderNewBuilder2 = BillingResult.newBuilder();
                builderNewBuilder2.setResponseCode(com.google.android.gms.internal.play_billing.zzc.zzb(intent.getExtras(), "BillingBroadcastManager"));
                Bundle extras2 = intent.getExtras();
                if (extras2 == null) {
                    com.google.android.gms.internal.play_billing.zzc.zzn("BillingBroadcastManager", "Unexpected null bundle received!");
                } else {
                    Object obj = extras2.get("SUB_RESPONSE_CODE");
                    if (obj == null) {
                        com.google.android.gms.internal.play_billing.zzc.zzm("BillingBroadcastManager", "getOnPurchasesUpdatedSubResponseCodeFromBundle() got null response code, assuming OK");
                    } else {
                        if (obj instanceof Integer) {
                            iIntValue = ((Integer) obj).intValue();
                        } else {
                            com.google.android.gms.internal.play_billing.zzc.zzn("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(String.valueOf(obj.getClass().getName())));
                        }
                        builderNewBuilder2.setOnPurchasesUpdatedSubResponseCode(iIntValue);
                        builderNewBuilder2.setDebugMessage(com.google.android.gms.internal.play_billing.zzc.zzj(intent.getExtras(), "BillingBroadcastManager"));
                        billingResultZzi = builderNewBuilder2.build();
                    }
                }
                iIntValue = 0;
                builderNewBuilder2.setOnPurchasesUpdatedSubResponseCode(iIntValue);
                builderNewBuilder2.setDebugMessage(com.google.android.gms.internal.play_billing.zzc.zzj(intent.getExtras(), "BillingBroadcastManager"));
                billingResultZzi = builderNewBuilder2.build();
            }
        } else {
            billingResultZzi = com.google.android.gms.internal.play_billing.zzc.zzi(intent, "BillingBroadcastManager");
        }
        long j = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (zzjzVar2.equals(zzjz.PURCHASES_UPDATED_ACTION) || zzjzVar2.equals(zzjzVar3)) {
            zzz zzzVar2 = this.zza;
            List<Purchase> listZzl = com.google.android.gms.internal.play_billing.zzc.zzl(extras, zzzVar2.zzi);
            if (billingResultZzi.getResponseCode() == 0) {
                zzzVar2.zze.zzh(zzdc.zzc(i, zzjzVar2), j, z);
            } else {
                zzd(extras, billingResultZzi, i, zzjzVar2, j, z);
            }
            zzzVar2.zzb.onPurchasesUpdated(billingResultZzi, listZzl);
            return;
        }
        if (zzjzVar2.equals(zzjz.ALTERNATIVE_BILLING_ACTION)) {
            if (billingResultZzi.getResponseCode() != 0) {
                zzd(extras, billingResultZzi, i, zzjzVar2, j, z);
                this.zza.zzb.onPurchasesUpdated(billingResultZzi, com.google.android.gms.internal.play_billing.zzca.zzk());
                return;
            }
            zzz zzzVar3 = this.zza;
            if (zzzVar3.zzc == null && zzzVar3.zzd == null) {
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingBroadcastManager", "No valid alternative billing listener is registered.");
                zzdd zzddVar2 = zzzVar3.zze;
                zzjs zzjsVar2 = zzjs.NULL_DEVELOPER_MANAGED_BILLING_LISTENER;
                BillingResult billingResult2 = zzdh.zzh;
                zzddVar2.zzd(zzdc.zzb(zzjsVar2, i, billingResult2, null, zzjzVar2), j, z);
                zzzVar3.zzb.onPurchasesUpdated(billingResult2, com.google.android.gms.internal.play_billing.zzca.zzk());
                return;
            }
            String string = extras.getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
            if (string == null) {
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingBroadcastManager", "Couldn't find alternative billing user choice data in bundle.");
                zzdd zzddVar3 = zzzVar3.zze;
                zzjs zzjsVar3 = zzjs.MISSING_ALTERNATIVE_BILLING_USER_CHOICE_DATA;
                BillingResult billingResult3 = zzdh.zzh;
                zzddVar3.zzd(zzdc.zzb(zzjsVar3, i, billingResult3, null, zzjzVar2), j, z);
                zzzVar3.zzb.onPurchasesUpdated(billingResult3, com.google.android.gms.internal.play_billing.zzca.zzk());
                return;
            }
            try {
                if (zzzVar3.zzc != null) {
                    zzzVar3.zzc.userSelectedAlternativeBilling(new UserChoiceDetails(string));
                } else {
                    zzzVar3.zzd.onUserSelectedDeveloperBilling(new DeveloperProvidedBillingDetails(string));
                }
                this.zza.zze.zzh(zzdc.zzc(i, zzjzVar2), j, z);
            } catch (JSONException unused) {
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingBroadcastManager", String.format("Error when parsing invalid user choice data: [%s]", string));
                zzz zzzVar4 = this.zza;
                zzdd zzddVar4 = zzzVar4.zze;
                zzjs zzjsVar4 = zzjs.INVALID_ALTERNATIVE_BILLING_USER_CHOICE_DATA;
                BillingResult billingResult4 = zzdh.zzh;
                zzddVar4.zzd(zzdc.zzb(zzjsVar4, i, billingResult4, null, zzjzVar2), j, z);
                zzzVar4.zzb.onPurchasesUpdated(billingResult4, com.google.android.gms.internal.play_billing.zzca.zzk());
            }
        }
    }

    public final synchronized void zza(Context context, IntentFilter intentFilter) {
        if (this.zzb) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            context.registerReceiver(this, intentFilter, true != this.zzc ? 4 : 2);
        } else {
            context.registerReceiver(this, intentFilter);
        }
        this.zzb = true;
    }

    public final synchronized void zzb(Context context, IntentFilter intentFilter, String str) {
        if (this.zzb) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            context.registerReceiver(this, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.zzc ? 4 : 2);
        } else {
            context.registerReceiver(this, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
        }
        this.zzb = true;
    }

    public final synchronized void zzc(Context context) {
        if (!this.zzb) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingBroadcastManager", "Receiver is not registered.");
        } else {
            context.unregisterReceiver(this);
            this.zzb = false;
        }
    }
}
