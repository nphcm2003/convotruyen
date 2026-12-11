package com.google.android.gms.internal.measurement;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes2.dex */
final class zzgj implements Comparator<zzgs> {
    zzgj() {
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(zzgs zzgsVar, zzgs zzgsVar2) {
        zzgs zzgsVar3 = zzgsVar;
        zzgs zzgsVar4 = zzgsVar2;
        zzgi zzgiVar = new zzgi(zzgsVar3);
        zzgi zzgiVar2 = new zzgi(zzgsVar4);
        while (zzgiVar.hasNext() && zzgiVar2.hasNext()) {
            int iCompare = Integer.compare(zzgiVar.zza() & 255, zzgiVar2.zza() & 255);
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return Integer.compare(zzgsVar3.zzc(), zzgsVar4.zzc());
    }
}
