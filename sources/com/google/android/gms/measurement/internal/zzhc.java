package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes2.dex */
final class zzhc implements zzkj {
    final /* synthetic */ zzhn zza;

    zzhc(zzhn zzhnVar) {
        this.zza = zzhnVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzkj
    public final void zza(String str, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            this.zza.zzs(DebugKt.DEBUG_PROPERTY_VALUE_AUTO, "_err", bundle);
            return;
        }
        zzhn zzhnVar = this.zza;
        zzfl.zzP();
        zzhnVar.zzx(DebugKt.DEBUG_PROPERTY_VALUE_AUTO, "_err", zzhnVar.zzx.zzax().currentTimeMillis(), bundle, false, true, false, str);
    }
}
