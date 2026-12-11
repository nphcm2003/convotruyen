package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes2.dex */
final class zzjd {
    private static final zzjc zza;
    private static final zzjc zzb;

    static {
        zzjc zzjcVar = null;
        try {
            zzjcVar = (zzjc) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        zza = zzjcVar;
        zzb = new zzjc();
    }

    static zzjc zza() {
        return zza;
    }

    static zzjc zzb() {
        return zzb;
    }
}
