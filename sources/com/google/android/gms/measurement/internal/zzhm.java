package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.adjust.sdk.Constants;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes2.dex */
final class zzhm implements Application.ActivityLifecycleCallbacks {
    final /* synthetic */ zzhn zza;

    /* synthetic */ zzhm(zzhn zzhnVar, zzgz zzgzVar) {
        this.zza = zzhnVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        zzfl zzflVar;
        Uri data;
        try {
            try {
                this.zza.zzx.zzat().zzk().zza("onActivityCreated");
                Intent intent = activity.getIntent();
                if (intent == null || (data = intent.getData()) == null || !data.isHierarchical()) {
                    zzflVar = this.zza.zzx;
                } else {
                    this.zza.zzx.zzl();
                    String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
                    this.zza.zzx.zzau().zzh(new zzhl(this, bundle == null, data, ("android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra)) ? "gs" : DebugKt.DEBUG_PROPERTY_VALUE_AUTO, data.getQueryParameter(Constants.REFERRER)));
                    zzflVar = this.zza.zzx;
                }
            } catch (Exception e) {
                this.zza.zzx.zzat().zzb().zzb("Throwable caught in onActivityCreated", e);
                zzflVar = this.zza.zzx;
            }
            zzib zzibVarZzx = zzflVar.zzx();
        } finally {
            this.zza.zzx.zzx().zzo(activity, bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.zza.zzx.zzx().zzt(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.zza.zzx.zzx().zzr(activity);
        zzjq zzjqVarZzh = this.zza.zzx.zzh();
        zzjqVarZzh.zzx.zzau().zzh(new zzjj(zzjqVarZzh, zzjqVarZzh.zzx.zzax().elapsedRealtime()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        zzjq zzjqVarZzh = this.zza.zzx.zzh();
        zzjqVarZzh.zzx.zzau().zzh(new zzji(zzjqVarZzh, zzjqVarZzh.zzx.zzax().elapsedRealtime()));
        this.zza.zzx.zzx().zzq(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.zza.zzx.zzx().zzs(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
