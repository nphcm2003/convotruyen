package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.internal.play_billing.zzjj;
import com.google.android.gms.internal.play_billing.zzjl;
import com.google.android.gms.internal.play_billing.zzjn;
import com.google.android.gms.internal.play_billing.zzjp;
import com.google.android.gms.internal.play_billing.zzjq;
import com.google.android.gms.internal.play_billing.zzjs;
import com.google.android.gms.internal.play_billing.zzju;
import com.google.android.gms.internal.play_billing.zzjx;
import com.google.android.gms.internal.play_billing.zzle;
import com.google.android.gms.internal.play_billing.zzlg;
import com.google.android.gms.internal.play_billing.zzlk;
import com.google.android.gms.internal.play_billing.zzll;
import com.google.android.gms.internal.play_billing.zzln;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.android.billingclient:billing@@9.1.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzbz implements ServiceConnection {
    final /* synthetic */ BillingClientImpl zza;
    private final BillingClientStateListener zzb;
    private final com.google.android.gms.internal.play_billing.zzbn zzc;
    private final com.google.android.gms.internal.play_billing.zzbn zzd;
    private final int zze;

    /* synthetic */ zzbz(BillingClientImpl billingClientImpl, BillingClientStateListener billingClientStateListener, int i, zzcm zzcmVar) {
        Objects.requireNonNull(billingClientImpl);
        this.zza = billingClientImpl;
        this.zzc = com.google.android.gms.internal.play_billing.zzbn.zzc(billingClientImpl.zzN);
        this.zzd = com.google.android.gms.internal.play_billing.zzbn.zzc(billingClientImpl.zzN);
        this.zzb = billingClientStateListener;
        this.zze = i;
    }

    /* JADX WARN: Code duplicated, block: B:165:0x01ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0105  */
    /* JADX WARN: Code duplicated, block: B:77:0x016b  */
    public static /* synthetic */ Object zza(zzbz zzbzVar) {
        Bundle bundle;
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        zzjs zzjsVar;
        int i;
        long j;
        char c;
        long j2;
        BillingClientImpl billingClientImpl = zzbzVar.zza;
        synchronized (billingClientImpl.zza) {
            if (billingClientImpl.zzb != 3) {
                boolean z = billingClientImpl.zzb == 1;
                if (TextUtils.isEmpty(null)) {
                    bundle = null;
                } else {
                    bundle = new Bundle();
                    bundle.putString("accountName", null);
                    com.google.android.gms.internal.play_billing.zzc.zzc(bundle, billingClientImpl.zzc, billingClientImpl.zzd, billingClientImpl.zzM.longValue());
                }
                zzjs zzjsVar2 = zzjs.REASON_UNSPECIFIED;
                synchronized (billingClientImpl.zza) {
                    zzarVar = billingClientImpl.zzi;
                }
                if (zzarVar != null) {
                    String packageName = zzbzVar.zza.zzg.getPackageName();
                    try {
                        char c2 = 25;
                        if (zzarVar.zzb(25, packageName, BillingClient.ProductType.INAPP) == 0) {
                            BillingClientImpl billingClientImpl2 = zzbzVar.zza;
                            long jZzb = zzet.zzb(billingClientImpl2.zzg);
                            long jZzc = zzet.zzc(billingClientImpl2.zzg);
                            double dZza = zzet.zza(billingClientImpl2.zzg);
                            long jZzd = zzet.zzd(billingClientImpl2.zzg);
                            int i2 = 0;
                            long jMin = jZzc;
                            Exception e = null;
                            while (true) {
                                long j3 = i2;
                                if (j3 > jZzb) {
                                    break;
                                }
                                try {
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(z);
                                        try {
                                            Bundle bundle2 = new Bundle();
                                            try {
                                                bundle2.putString("callingPackage", billingClientImpl2.zzg.getPackageName());
                                                long j4 = jMin;
                                                int i3 = i2;
                                                try {
                                                    try {
                                                        com.google.android.gms.internal.play_billing.zzc.zzc(bundle2, billingClientImpl2.zzc, billingClientImpl2.zzd, billingClientImpl2.zzM.longValue());
                                                        if (billingClientImpl2.zzG != null) {
                                                            try {
                                                                if (billingClientImpl2.zzG.isEnabledForOneTimeProducts()) {
                                                                    bundle2.putBoolean(InAppPurchaseConstants.METHOD_ENABLE_PENDING_PURCHASES, true);
                                                                }
                                                            } catch (SecurityException e2) {
                                                                e = e2;
                                                                i2 = i3;
                                                                zzbzVar.zzl(e, z, i2);
                                                            }
                                                        }
                                                        if (billingClientImpl2.zzG != null) {
                                                            try {
                                                                if (billingClientImpl2.zzG.isEnabledForPrepaidPlans()) {
                                                                    bundle2.putBoolean("enablePendingPurchaseForSubscriptions", true);
                                                                }
                                                            } catch (Exception e3) {
                                                                e = e3;
                                                                j = j4;
                                                                c = 25;
                                                                i = i3;
                                                                j2 = jZzd;
                                                                if (j3 != jZzb) {
                                                                    StringBuilder sb = new StringBuilder("Transient error during initialize(), retrying in ");
                                                                    long j5 = j;
                                                                    sb.append(j5);
                                                                    sb.append("ms");
                                                                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", sb.toString(), e);
                                                                    try {
                                                                        Thread.sleep(j5);
                                                                        jMin = (long) Math.min(j5 * dZza, j2);
                                                                        i2 = i + 1;
                                                                        c2 = c;
                                                                        jZzd = j2;
                                                                        billingClientImpl2 = billingClientImpl2;
                                                                        jZzb = jZzb;
                                                                    } catch (InterruptedException e4) {
                                                                        Thread.currentThread().interrupt();
                                                                        zzbzVar.zzl(e4, z, i);
                                                                    }
                                                                } else {
                                                                    i2 = i;
                                                                    zzbzVar.zzl(e, z, i2);
                                                                }
                                                                return null;
                                                            }
                                                        }
                                                        String packageName2 = billingClientImpl2.zzg.getPackageName();
                                                        BillingClientImpl billingClientImpl3 = billingClientImpl2;
                                                        j = j4;
                                                        i = i3;
                                                        billingClientImpl2 = billingClientImpl2;
                                                        jZzb = jZzb;
                                                        j2 = jZzd;
                                                        try {
                                                            try {
                                                                c = 25;
                                                                try {
                                                                    zzarVar.zzq(25, packageName2, bundle2, new zzcg(billingClientImpl3, zzbzVar, boolValueOf, i, null));
                                                                } catch (Exception e5) {
                                                                    e = e5;
                                                                    if (j3 != jZzb) {
                                                                        StringBuilder sb2 = new StringBuilder("Transient error during initialize(), retrying in ");
                                                                        long j6 = j;
                                                                        sb2.append(j6);
                                                                        sb2.append("ms");
                                                                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", sb2.toString(), e);
                                                                        Thread.sleep(j6);
                                                                        jMin = (long) Math.min(j6 * dZza, j2);
                                                                        i2 = i + 1;
                                                                        c2 = c;
                                                                        jZzd = j2;
                                                                        billingClientImpl2 = billingClientImpl2;
                                                                        jZzb = jZzb;
                                                                    } else {
                                                                        i2 = i;
                                                                        zzbzVar.zzl(e, z, i2);
                                                                    }
                                                                }
                                                            } catch (Exception e6) {
                                                                e = e6;
                                                                c = 25;
                                                            }
                                                        } catch (SecurityException e7) {
                                                            e = e7;
                                                            i2 = i;
                                                            zzbzVar.zzl(e, z, i2);
                                                        }
                                                    } catch (Exception e8) {
                                                        e = e8;
                                                    }
                                                } catch (SecurityException e9) {
                                                    e = e9;
                                                    i = i3;
                                                }
                                            } catch (Exception e10) {
                                                e = e10;
                                                i = i2;
                                                j = jMin;
                                                c = 25;
                                            }
                                        } catch (SecurityException e11) {
                                            e = e11;
                                        }
                                    } catch (SecurityException e12) {
                                        e = e12;
                                    }
                                } catch (Exception e13) {
                                    e = e13;
                                    i = i2;
                                    j = jMin;
                                    c = c2;
                                }
                                jMin = (long) Math.min(j6 * dZza, j2);
                                i2 = i + 1;
                                c2 = c;
                                jZzd = j2;
                                billingClientImpl2 = billingClientImpl2;
                                jZzb = jZzb;
                            }
                            zzbzVar.zzl(e, z, i2);
                        } else {
                            int iZzb = 3;
                            int i4 = 29;
                            while (true) {
                                if (i4 < 3) {
                                    i4 = 0;
                                    break;
                                }
                                try {
                                    com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", zza.zza(i4, "trying subs apiVersion: "));
                                    iZzb = bundle == null ? zzarVar.zzb(i4, packageName, BillingClient.ProductType.SUBS) : zzarVar.zzc(i4, packageName, BillingClient.ProductType.SUBS, bundle);
                                    if (iZzb == 0) {
                                        com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", zza.zza(i4, "highestLevelSupportedForSubs: "));
                                        break;
                                    }
                                    i4--;
                                } catch (Exception e14) {
                                    zzbzVar.zzm(e14, z);
                                }
                            }
                            BillingClientImpl billingClientImpl4 = zzbzVar.zza;
                            billingClientImpl4.zzl = i4 >= 5;
                            billingClientImpl4.zzk = i4 >= 3;
                            if (i4 < 3) {
                                zzjsVar2 = zzjs.SUBSCRIPTIONS_NOT_SUPPORTED;
                                com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", "In-app billing API does not support subscription on this device.");
                            }
                            for (int i5 = 29; i5 >= 3; i5--) {
                                com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", zza.zza(i5, "trying inapp apiVersion: "));
                                iZzb = bundle == null ? zzarVar.zzb(i5, packageName, BillingClient.ProductType.INAPP) : zzarVar.zzc(i5, packageName, BillingClient.ProductType.INAPP, bundle);
                                if (iZzb == 0) {
                                    billingClientImpl4.zzm = i5;
                                    com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", "mHighestLevelSupportedForInApp: " + billingClientImpl4.zzm);
                                    break;
                                }
                            }
                            BillingClientImpl.zzat(billingClientImpl4, billingClientImpl4.zzm);
                            if (billingClientImpl4.zzm < 3) {
                                zzjs zzjsVar3 = zzjs.ONE_TIME_PRODUCT_NOT_SUPPORTED;
                                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                zzjsVar = zzjsVar3;
                            } else {
                                zzjsVar = zzjsVar2;
                            }
                            BillingClientImpl.zzav(billingClientImpl4, iZzb);
                            if (iZzb == 0) {
                                zzbzVar.zzj(z, 0);
                                zzbzVar.zzk(zzdh.zzi);
                            } else {
                                BillingResult billingResult = zzdh.zzb;
                                zzbzVar.zzi(billingResult, zzjsVar, null, z, 0);
                                zzbzVar.zzk(billingResult);
                            }
                        }
                    } catch (Exception e15) {
                        zzbzVar.zzm(e15, z);
                    }
                    return null;
                }
                BillingClientImpl billingClientImpl5 = zzbzVar.zza;
                billingClientImpl5.zzbs(0);
                int i6 = zzbzVar.zze;
                zzjs zzjsVar4 = zzjs.SERVICE_RESET_TO_NULL;
                BillingResult billingResult2 = zzdh.zzj;
                billingClientImpl5.zzbr(zzjsVar4, billingResult2, i6);
                zzbzVar.zzk(billingResult2);
            }
        }
        return null;
    }

    public static /* synthetic */ void zzb(zzbz zzbzVar) {
        BillingClientImpl billingClientImpl = zzbzVar.zza;
        billingClientImpl.zzbs(0);
        zzjs zzjsVar = zzjs.EXECUTE_ASYNC_TIMEOUT;
        BillingResult billingResult = zzdh.zzk;
        billingClientImpl.zzbr(zzjsVar, billingResult, zzbzVar.zze);
        zzbzVar.zzk(billingResult);
    }

    private final Long zzh(boolean z) {
        try {
            if (z) {
                synchronized (this.zza.zza) {
                    com.google.android.gms.internal.play_billing.zzbn zzbnVar = this.zzc;
                    if (!zzbnVar.zzg()) {
                        return null;
                    }
                    zzbnVar.zzf();
                    return Long.valueOf(zzbnVar.zza(TimeUnit.MILLISECONDS));
                }
            }
            synchronized (this.zza.zza) {
                com.google.android.gms.internal.play_billing.zzbn zzbnVar2 = this.zzd;
                if (!zzbnVar2.zzg()) {
                    return null;
                }
                zzbnVar2.zzf();
                return Long.valueOf(zzbnVar2.zza(TimeUnit.MILLISECONDS));
            }
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Exception getting connection establishment duration.", th);
        }
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Exception getting connection establishment duration.", th);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzi(BillingResult billingResult, zzjs zzjsVar, String str, boolean z, int i) {
        try {
            zzjq zzjqVarZza = zzju.zza();
            zzjqVarZza.zzp(billingResult.getResponseCode());
            zzjqVarZza.zzb(billingResult.getDebugMessage());
            zzjqVarZza.zze(zzjsVar);
            zzjqVarZza.zzc(i);
            if (str != null) {
                zzjqVarZza.zza(str);
            }
            Long lZzh = zzh(z);
            if (!z) {
                zzle zzleVarZza = zzlg.zza();
                zzleVarZza.zza(zzjqVarZza);
                if (lZzh != null) {
                    zzleVarZza.zzb(lZzh.longValue());
                }
                this.zza.zzh.zzm((zzlg) zzleVarZza.zzi());
                return;
            }
            zzll zzllVarZza = zzln.zza();
            int i2 = this.zze;
            zzllVarZza.zza(i2 > 0);
            zzllVarZza.zzb(i2);
            zzllVarZza.zzd(i);
            if (lZzh != null) {
                zzllVarZza.zzc(lZzh.longValue());
            }
            BillingClientImpl billingClientImpl = this.zza;
            zzjj zzjjVarZza = zzjl.zza();
            zzjjVarZza.zzb(zzjqVarZza);
            zzjjVarZza.zzp(6);
            zzjjVarZza.zze(zzllVarZza);
            billingClientImpl.zzbo((zzjl) zzjjVarZza.zzi());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzj(boolean z, int i) {
        try {
            Long lZzh = zzh(z);
            if (!z) {
                zzle zzleVarZza = zzlg.zza();
                zzjq zzjqVarZza = zzju.zza();
                zzjqVarZza.zzp(0);
                zzjqVarZza.zzc(i);
                zzleVarZza.zza(zzjqVarZza);
                if (lZzh != null) {
                    zzleVarZza.zzb(lZzh.longValue());
                }
                this.zza.zzh.zzm((zzlg) zzleVarZza.zzi());
                return;
            }
            zzjn zzjnVarZza = zzjp.zza();
            zzjnVarZza.zze(6);
            zzll zzllVarZza = zzln.zza();
            int i2 = this.zze;
            zzllVarZza.zza(i2 > 0);
            zzllVarZza.zzb(i2);
            zzllVarZza.zzd(i);
            if (lZzh != null) {
                zzllVarZza.zzc(lZzh.longValue());
            }
            BillingClientImpl billingClientImpl = this.zza;
            zzjnVarZza.zzd(zzllVarZza);
            billingClientImpl.zzbq((zzjp) zzjnVarZza.zzi());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzk(BillingResult billingResult) {
        BillingClientImpl billingClientImpl = this.zza;
        synchronized (billingClientImpl.zza) {
            if (billingClientImpl.zzb == 3) {
                return;
            }
            try {
                this.zzb.onBillingSetupFinished(billingResult);
            } catch (Throwable th) {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    private final void zzl(Exception exc, boolean z, int i) {
        zzjs zzjsVar;
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Exception while invoking initialize AIDL method", exc);
        if (exc instanceof DeadObjectException) {
            zzjsVar = zzjs.INITIALIZE_DEAD_OBJECT_EXCEPTION;
        } else if (exc instanceof RemoteException) {
            zzjsVar = zzjs.INITIALIZE_REMOTE_EXCEPTION;
        } else {
            zzjsVar = exc instanceof SecurityException ? zzjs.INITIALIZE_SECURITY_EXCEPTION : zzjs.INITIALIZE_SERVICE_CALL_EXCEPTION;
        }
        zzjs zzjsVar2 = zzjsVar;
        String strZza = zzdc.zza(exc);
        this.zza.zzbs(0);
        zzi(BillingClientImpl.zzn(exc), zzjsVar2, strZza, z, i);
        zzk(BillingClientImpl.zzn(exc));
    }

    private final void zzm(Exception exc, boolean z) {
        zzjs zzjsVar;
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Exception while checking if billing is supported; try to reconnect", exc);
        if (exc instanceof DeadObjectException) {
            zzjsVar = zzjs.IS_BILLING_SUPPORTED_DEAD_OBJECT_EXCEPTION;
        } else if (exc instanceof RemoteException) {
            zzjsVar = zzjs.IS_BILLING_SUPPORTED_REMOTE_EXCEPTION;
        } else {
            zzjsVar = exc instanceof SecurityException ? zzjs.IS_BILLING_SUPPORTED_SECURITY_EXCEPTION : zzjs.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION;
        }
        zzjs zzjsVar2 = zzjsVar;
        String strZza = zzjsVar2.equals(zzjs.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION) ? zzdc.zza(exc) : null;
        this.zza.zzbs(0);
        zzi(BillingClientImpl.zzn(exc), zzjsVar2, strZza, z, 0);
        zzk(BillingClientImpl.zzn(exc));
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Billing service died.");
        try {
            BillingClientImpl billingClientImpl = this.zza;
            if (BillingClientImpl.zzaz(billingClientImpl)) {
                zzdd zzddVar = billingClientImpl.zzh;
                zzjj zzjjVarZza = zzjl.zza();
                zzjjVarZza.zzp(6);
                zzjq zzjqVarZza = zzju.zza();
                zzjqVarZza.zze(zzjs.BINDING_DIED);
                zzjjVarZza.zzb(zzjqVarZza);
                zzll zzllVarZza = zzln.zza();
                int i = this.zze;
                zzllVarZza.zza(i > 0);
                zzllVarZza.zzb(i);
                zzjjVarZza.zze(zzllVarZza);
                zzddVar.zza((zzjl) zzjjVarZza.zzi());
            } else {
                billingClientImpl.zzh.zzi(zzjx.zzb());
            }
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unable to log.", th);
        }
        BillingClientImpl billingClientImpl2 = this.zza;
        synchronized (billingClientImpl2.zza) {
            if (billingClientImpl2.zzb != 3 && billingClientImpl2.zzb != 0) {
                billingClientImpl2.zzbs(0);
                billingClientImpl2.zzbv();
                try {
                    this.zzb.onBillingServiceDisconnected();
                } catch (Throwable th2) {
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", "Billing service connected.");
        BillingClientImpl billingClientImpl = this.zza;
        synchronized (billingClientImpl.zza) {
            if (billingClientImpl.zzb == 3) {
                return;
            }
            billingClientImpl.zzi = com.google.android.gms.internal.play_billing.zzaq.zzu(iBinder);
            if (BillingClientImpl.zzP(new Callable() { // from class: com.android.billingclient.api.zzbx
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    zzbz.zza(this.zza);
                    return null;
                }
            }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzby
                @Override // java.lang.Runnable
                public final void run() {
                    zzbz.zzb(this.zza);
                }
            }, billingClientImpl.zzaE(), billingClientImpl.zzO()) == null) {
                int i = this.zze;
                BillingResult billingResultZzaH = billingClientImpl.zzaH();
                billingClientImpl.zzbr(zzjs.MISSING_RESULT_FROM_EXECUTE_ASYNC, billingResultZzaH, i);
                zzk(billingResultZzaH);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Billing service disconnected.");
        try {
            BillingClientImpl billingClientImpl = this.zza;
            if (BillingClientImpl.zzaz(billingClientImpl)) {
                zzdd zzddVar = billingClientImpl.zzh;
                zzjj zzjjVarZza = zzjl.zza();
                zzjjVarZza.zzp(6);
                zzjq zzjqVarZza = zzju.zza();
                zzjqVarZza.zze(zzjs.SERVICE_DISCONNECTED);
                zzjjVarZza.zzb(zzjqVarZza);
                zzll zzllVarZza = zzln.zza();
                int i = this.zze;
                zzllVarZza.zza(i > 0);
                zzllVarZza.zzb(i);
                zzjjVarZza.zze(zzllVarZza);
                zzddVar.zza((zzjl) zzjjVarZza.zzi());
            } else {
                billingClientImpl.zzh.zzn(zzlk.zzb());
            }
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unable to log.", th);
        }
        BillingClientImpl billingClientImpl2 = this.zza;
        synchronized (billingClientImpl2.zza) {
            if (zzdq.zzi()) {
                if (billingClientImpl2.zzb != 3 && billingClientImpl2.zzb != 0) {
                    com.google.android.gms.internal.play_billing.zzbn zzbnVar = this.zzd;
                    zzbnVar.zzd();
                    zzbnVar.zze();
                }
                return;
            }
            com.google.android.gms.internal.play_billing.zzbn zzbnVar2 = this.zzd;
            zzbnVar2.zzd();
            zzbnVar2.zze();
            if (billingClientImpl2.zzb == 3) {
                return;
            }
            billingClientImpl2.zzbs(0);
            try {
                this.zzb.onBillingServiceDisconnected();
            } catch (Throwable th2) {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }

    public final void zzf() {
        synchronized (this.zza.zza) {
            com.google.android.gms.internal.play_billing.zzbn zzbnVar = this.zzc;
            zzbnVar.zzd();
            zzbnVar.zze();
        }
    }

    final boolean zzg() {
        return this.zze > 0;
    }
}
