package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes2.dex */
final class zzit {
    private static final zzis zza;
    private static final zzis zzb;

    static {
        zzis zzisVar = null;
        try {
            zzisVar = (zzis) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        zza = zzisVar;
        zzb = new zzis();
    }

    static zzis zza() {
        return zza;
    }

    static zzis zzb() {
        return zzb;
    }
}
