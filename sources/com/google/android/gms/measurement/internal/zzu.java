package com.google.android.gms.measurement.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes2.dex */
final class zzu {
    final /* synthetic */ zzy zza;
    private com.google.android.gms.internal.measurement.zzdb zzb;
    private Long zzc;
    private long zzd;

    /* synthetic */ zzu(zzy zzyVar, zzs zzsVar) {
        this.zza = zzyVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0065  */
    /* JADX WARN: Code duplicated, block: B:20:0x008c A[Catch: SQLiteException -> 0x00dd, all -> 0x01d7, TryCatch #2 {all -> 0x01d7, blocks: (B:18:0x0086, B:20:0x008c, B:23:0x009e, B:24:0x00ac, B:25:0x00bc, B:29:0x00c7, B:38:0x00e5), top: B:85:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x009d  */
    /* JADX WARN: Code duplicated, block: B:23:0x009e A[Catch: SQLiteException -> 0x00dd, all -> 0x01d7, TRY_LEAVE, TryCatch #2 {all -> 0x01d7, blocks: (B:18:0x0086, B:20:0x008c, B:23:0x009e, B:24:0x00ac, B:25:0x00bc, B:29:0x00c7, B:38:0x00e5), top: B:85:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:70:0x01db  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r8v9, types: [long] */
    final com.google.android.gms.internal.measurement.zzdb zza(String str, com.google.android.gms.internal.measurement.zzdb zzdbVar) {
        zzai zzaiVarZzi;
        SQLiteException e;
        Cursor cursorRawQuery;
        Pair pairCreate;
        ?? LongValue;
        String strZzd = zzdbVar.zzd();
        List<com.google.android.gms.internal.measurement.zzdf> listZza = zzdbVar.zza();
        this.zza.zza.zzn();
        Long l = (Long) zzkf.zzA(zzdbVar, "_eid");
        if (l != null) {
            if (strZzd.equals("_ep")) {
                Preconditions.checkNotNull(l);
                this.zza.zza.zzn();
                strZzd = (String) zzkf.zzA(zzdbVar, "_en");
                ?? r7 = 0;
                if (TextUtils.isEmpty(strZzd)) {
                    this.zza.zzx.zzat().zzc().zzb("Extra parameter without an event name. eventId", l);
                    return null;
                }
                if (this.zzb == null || this.zzc == null) {
                    zzaiVarZzi = this.zza.zza.zzi();
                    zzaiVarZzi.zzg();
                    zzaiVarZzi.zzX();
                    try {
                        try {
                            cursorRawQuery = zzaiVarZzi.zze().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, String.valueOf(l)});
                            try {
                                if (cursorRawQuery.moveToFirst()) {
                                    try {
                                        pairCreate = Pair.create(((com.google.android.gms.internal.measurement.zzda) zzkf.zzt(com.google.android.gms.internal.measurement.zzdb.zzk(), cursorRawQuery.getBlob(0))).zzaA(), Long.valueOf(cursorRawQuery.getLong(1)));
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                    } catch (IOException e2) {
                                        zzaiVarZzi.zzx.zzat().zzb().zzd("Failed to merge main event. appId, eventId", zzei.zzl(str), l, e2);
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                        pairCreate = null;
                                    }
                                } else {
                                    zzaiVarZzi.zzx.zzat().zzk().zza("Main event not found");
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    pairCreate = null;
                                }
                            } catch (SQLiteException e3) {
                                e = e3;
                                zzaiVarZzi.zzx.zzat().zzb().zzb("Error selecting main event", e);
                                if (cursorRawQuery != null) {
                                }
                                pairCreate = null;
                                if (pairCreate != null) {
                                }
                                this.zza.zzx.zzat().zzc().zzc("Extra parameter without existing main event. eventName, eventId", strZzd, l);
                                return null;
                            }
                        } catch (SQLiteException e4) {
                            e = e4;
                            cursorRawQuery = null;
                        } catch (Throwable th) {
                            th = th;
                            if (r7 != 0) {
                                r7.close();
                            }
                            throw th;
                        }
                        if (pairCreate != null || pairCreate.first == null) {
                            this.zza.zzx.zzat().zzc().zzc("Extra parameter without existing main event. eventName, eventId", strZzd, l);
                            return null;
                        }
                        this.zzb = (com.google.android.gms.internal.measurement.zzdb) pairCreate.first;
                        this.zzd = ((Long) pairCreate.second).longValue();
                        this.zza.zza.zzn();
                        this.zzc = (Long) zzkf.zzA(this.zzb, "_eid");
                    } catch (Throwable th2) {
                        th = th2;
                        r7 = LongValue;
                        if (r7 != 0) {
                            r7.close();
                        }
                        throw th;
                    }
                } else {
                    LongValue = l.longValue();
                    if (LongValue != this.zzc.longValue()) {
                        zzaiVarZzi = this.zza.zza.zzi();
                        zzaiVarZzi.zzg();
                        zzaiVarZzi.zzX();
                        cursorRawQuery = zzaiVarZzi.zze().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, String.valueOf(l)});
                        if (cursorRawQuery.moveToFirst()) {
                            zzaiVarZzi.zzx.zzat().zzk().zza("Main event not found");
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            pairCreate = null;
                        } else {
                            pairCreate = Pair.create(((com.google.android.gms.internal.measurement.zzda) zzkf.zzt(com.google.android.gms.internal.measurement.zzdb.zzk(), cursorRawQuery.getBlob(0))).zzaA(), Long.valueOf(cursorRawQuery.getLong(1)));
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                        }
                        if (pairCreate != null) {
                        }
                        this.zza.zzx.zzat().zzc().zzc("Extra parameter without existing main event. eventName, eventId", strZzd, l);
                        return null;
                    }
                }
                long j = this.zzd - 1;
                this.zzd = j;
                if (j <= 0) {
                    zzai zzaiVarZzi2 = this.zza.zza.zzi();
                    zzaiVarZzi2.zzg();
                    zzaiVarZzi2.zzx.zzat().zzk().zzb("Clearing complex main event info. appId", str);
                    try {
                        zzaiVarZzi2.zze().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                    } catch (SQLiteException e5) {
                        zzaiVarZzi2.zzx.zzat().zzb().zzb("Error clearing complex main event", e5);
                    }
                } else {
                    this.zza.zza.zzi().zzH(str, l, this.zzd, this.zzb);
                }
                ArrayList arrayList = new ArrayList();
                for (com.google.android.gms.internal.measurement.zzdf zzdfVar : this.zzb.zza()) {
                    this.zza.zza.zzn();
                    if (zzkf.zzz(zzdbVar, zzdfVar.zzb()) == null) {
                        arrayList.add(zzdfVar);
                    }
                }
                if (arrayList.isEmpty()) {
                    this.zza.zzx.zzat().zzc().zzb("No unique parameters in main event. eventName", strZzd);
                } else {
                    arrayList.addAll(listZza);
                    listZza = arrayList;
                }
            } else {
                this.zzc = l;
                this.zzb = zzdbVar;
                this.zza.zza.zzn();
                Object objZzA = zzkf.zzA(zzdbVar, "_epc");
                long jLongValue = ((Long) (objZzA != null ? objZzA : 0L)).longValue();
                this.zzd = jLongValue;
                if (jLongValue <= 0) {
                    this.zza.zzx.zzat().zzc().zzb("Complex event with zero extra param count. eventName", strZzd);
                } else {
                    this.zza.zza.zzi().zzH(str, (Long) Preconditions.checkNotNull(l), this.zzd, zzdbVar);
                }
            }
        }
        com.google.android.gms.internal.measurement.zzda zzdaVarZzbu = zzdbVar.zzbu();
        zzdaVarZzbu.zzl(strZzd);
        zzdaVarZzbu.zzi();
        zzdaVarZzbu.zzh(listZza);
        return zzdaVarZzbu.zzaA();
    }
}
