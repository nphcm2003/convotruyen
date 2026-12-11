package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzlo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes2.dex */
final class zzy extends zzjv {
    private String zzb;
    private Set<Integer> zzc;
    private Map<Integer, zzt> zzd;
    private Long zze;
    private Long zzf;

    zzy(zzkd zzkdVar) {
        super(zzkdVar);
    }

    private final zzt zzc(Integer num) {
        if (this.zzd.containsKey(num)) {
            return this.zzd.get(num);
        }
        zzt zztVar = new zzt(this, this.zzb, null);
        this.zzd.put(num, zztVar);
        return zztVar;
    }

    private final boolean zzd(int i, int i2) {
        zzt zztVar = this.zzd.get(Integer.valueOf(i));
        if (zztVar == null) {
            return false;
        }
        return zztVar.zze.get(i2);
    }

    @Override // com.google.android.gms.measurement.internal.zzjv
    protected final boolean zzaz() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x025f  */
    /* JADX WARN: Code duplicated, block: B:103:0x026a  */
    /* JADX WARN: Code duplicated, block: B:106:0x027f  */
    /* JADX WARN: Code duplicated, block: B:110:0x02a8 A[Catch: all -> 0x02e0, SQLiteException -> 0x02e3, LOOP:11: B:110:0x02a8->B:509:?, LOOP_START, TryCatch #0 {all -> 0x02e0, blocks: (B:108:0x02a2, B:110:0x02a8, B:112:0x02b9, B:113:0x02c1, B:117:0x02d9, B:128:0x02eb), top: B:432:0x0297 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x02b9 A[Catch: all -> 0x02e0, SQLiteException -> 0x02e3, TryCatch #0 {all -> 0x02e0, blocks: (B:108:0x02a2, B:110:0x02a8, B:112:0x02b9, B:113:0x02c1, B:117:0x02d9, B:128:0x02eb), top: B:432:0x0297 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x02d5 A[PHI: r0 r5
  0x02d5: PHI (r0v59 java.util.Map) = (r0v40 java.util.Map), (r0v61 java.util.Map), (r0v34 java.util.Map) binds: [B:129:0x0302, B:118:0x02dd, B:115:0x02d3] A[DONT_GENERATE, DONT_INLINE]
  0x02d5: PHI (r5v12 android.database.Cursor) = (r5v9 android.database.Cursor), (r5v13 android.database.Cursor), (r5v13 android.database.Cursor) binds: [B:129:0x0302, B:118:0x02dd, B:115:0x02d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:117:0x02d9 A[Catch: all -> 0x02e0, SQLiteException -> 0x02e3, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x02e0, blocks: (B:108:0x02a2, B:110:0x02a8, B:112:0x02b9, B:113:0x02c1, B:117:0x02d9, B:128:0x02eb), top: B:432:0x0297 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0313  */
    /* JADX WARN: Code duplicated, block: B:136:0x032a  */
    /* JADX WARN: Code duplicated, block: B:161:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:163:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:167:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:169:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:175:0x040c  */
    /* JADX WARN: Code duplicated, block: B:179:0x0428  */
    /* JADX WARN: Code duplicated, block: B:180:0x0431  */
    /* JADX WARN: Code duplicated, block: B:184:0x0441  */
    /* JADX WARN: Code duplicated, block: B:190:0x0456  */
    /* JADX WARN: Code duplicated, block: B:197:0x048e  */
    /* JADX WARN: Code duplicated, block: B:200:0x0497  */
    /* JADX WARN: Code duplicated, block: B:202:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:204:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:205:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:210:0x04e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:234:0x0583  */
    /* JADX WARN: Code duplicated, block: B:237:0x0597  */
    /* JADX WARN: Code duplicated, block: B:239:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:241:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:242:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:245:0x0646  */
    /* JADX WARN: Code duplicated, block: B:251:0x0689  */
    /* JADX WARN: Code duplicated, block: B:258:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:260:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:269:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:271:0x06ee A[LOOP:8: B:252:0x068b->B:271:0x06ee, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:276:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:279:0x0705 A[PHI: r0 r11 r13 r25 r27 r29
  0x0705: PHI (r0v92 java.util.Map) = (r0v94 java.util.Map), (r0v102 java.util.Map) binds: [B:294:0x073b, B:278:0x0703] A[DONT_GENERATE, DONT_INLINE]
  0x0705: PHI (r11v10 android.database.Cursor) = (r11v11 android.database.Cursor), (r11v12 android.database.Cursor) binds: [B:294:0x073b, B:278:0x0703] A[DONT_GENERATE, DONT_INLINE]
  0x0705: PHI (r13v12 java.lang.String) = (r13v13 java.lang.String), (r13v16 java.lang.String) binds: [B:294:0x073b, B:278:0x0703] A[DONT_GENERATE, DONT_INLINE]
  0x0705: PHI (r25v5 java.lang.String) = (r25v6 java.lang.String), (r25v8 java.lang.String) binds: [B:294:0x073b, B:278:0x0703] A[DONT_GENERATE, DONT_INLINE]
  0x0705: PHI (r27v7 java.lang.String) = (r27v8 java.lang.String), (r27v13 java.lang.String) binds: [B:294:0x073b, B:278:0x0703] A[DONT_GENERATE, DONT_INLINE]
  0x0705: PHI (r29v7 java.lang.String) = (r29v8 java.lang.String), (r29v14 java.lang.String) binds: [B:294:0x073b, B:278:0x0703] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:302:0x074a  */
    /* JADX WARN: Code duplicated, block: B:306:0x0760  */
    /* JADX WARN: Code duplicated, block: B:312:0x0791  */
    /* JADX WARN: Code duplicated, block: B:314:0x07c1 A[LOOP:10: B:310:0x078b->B:314:0x07c1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:318:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:325:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:328:0x080e  */
    /* JADX WARN: Code duplicated, block: B:330:0x0821  */
    /* JADX WARN: Code duplicated, block: B:334:0x085f A[Catch: SQLiteException -> 0x08ca, all -> 0x08f1, LOOP:4: B:334:0x085f->B:351:0x08b9, LOOP_START, PHI: r3
  0x085f: PHI (r3v48 java.util.Iterator<com.google.android.gms.internal.measurement.zzdu>) = 
  (r3v41 java.util.Iterator<com.google.android.gms.internal.measurement.zzdu>)
  (r3v50 java.util.Iterator<com.google.android.gms.internal.measurement.zzdu>)
 binds: [B:333:0x085d, B:351:0x08b9] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #12 {all -> 0x08f1, blocks: (B:332:0x0859, B:334:0x085f, B:335:0x0864, B:337:0x0875, B:339:0x0885, B:341:0x0890, B:346:0x08ac, B:343:0x0897, B:345:0x08a5, B:364:0x08d5, B:353:0x08be), top: B:447:0x0859 }] */
    /* JADX WARN: Code duplicated, block: B:339:0x0885 A[Catch: SQLiteException -> 0x08ca, all -> 0x08f1, TryCatch #12 {all -> 0x08f1, blocks: (B:332:0x0859, B:334:0x085f, B:335:0x0864, B:337:0x0875, B:339:0x0885, B:341:0x0890, B:346:0x08ac, B:343:0x0897, B:345:0x08a5, B:364:0x08d5, B:353:0x08be), top: B:447:0x0859 }] */
    /* JADX WARN: Code duplicated, block: B:340:0x088e  */
    /* JADX WARN: Code duplicated, block: B:349:0x08b4  */
    /* JADX WARN: Code duplicated, block: B:351:0x08b9 A[LOOP:4: B:334:0x085f->B:351:0x08b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:352:0x08bc  */
    /* JADX WARN: Code duplicated, block: B:355:0x08c4 A[PHI: r0 r13 r67
  0x08c4: PHI (r0v144 java.util.Map) = (r0v146 java.util.Map), (r0v151 java.util.Map) binds: [B:365:0x08ea, B:354:0x08c2] A[DONT_GENERATE, DONT_INLINE]
  0x08c4: PHI (r13v41 android.database.Cursor) = (r13v42 android.database.Cursor), (r13v43 android.database.Cursor) binds: [B:365:0x08ea, B:354:0x08c2] A[DONT_GENERATE, DONT_INLINE]
  0x08c4: PHI (r67v7 java.util.Iterator<com.google.android.gms.internal.measurement.zzdu>) = 
  (r67v8 java.util.Iterator<com.google.android.gms.internal.measurement.zzdu>)
  (r67v11 java.util.Iterator<com.google.android.gms.internal.measurement.zzdu>)
 binds: [B:365:0x08ea, B:354:0x08c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:373:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:377:0x090d  */
    /* JADX WARN: Code duplicated, block: B:380:0x092e  */
    /* JADX WARN: Code duplicated, block: B:383:0x093f  */
    /* JADX WARN: Code duplicated, block: B:385:0x0956  */
    /* JADX WARN: Code duplicated, block: B:387:0x0966  */
    /* JADX WARN: Code duplicated, block: B:388:0x096f  */
    /* JADX WARN: Code duplicated, block: B:390:0x099f  */
    /* JADX WARN: Code duplicated, block: B:393:0x09a7  */
    /* JADX WARN: Code duplicated, block: B:402:0x09f0  */
    /* JADX WARN: Code duplicated, block: B:403:0x09f9  */
    /* JADX WARN: Code duplicated, block: B:407:0x0a08 A[PHI: r68
  0x0a08: PHI (r68v3 java.util.Map) = (r68v4 java.util.Map), (r0v124 java.util.Map) binds: [B:406:0x0a06, B:404:0x09fa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:413:0x0a33  */
    /* JADX WARN: Code duplicated, block: B:418:0x0a8f A[Catch: SQLiteException -> 0x0aa3, TRY_LEAVE, TryCatch #16 {SQLiteException -> 0x0aa3, blocks: (B:416:0x0a85, B:418:0x0a8f), top: B:452:0x0a85 }] */
    /* JADX WARN: Code duplicated, block: B:483:0x0aba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:488:0x08b2 A[EDGE_INSN: B:488:0x08b2->B:348:0x08b2 BREAK  A[LOOP:4: B:334:0x085f->B:351:0x08b9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:489:0x091f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:491:0x0a0d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:492:0x09da A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:495:0x0a04 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:498:0x07f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:499:0x06e6 A[EDGE_INSN: B:499:0x06e6->B:268:0x06e6 BREAK  A[LOOP:8: B:252:0x068b->B:271:0x06ee], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:501:0x0780 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:502:0x0772 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:506:0x07d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:507:0x07cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:512:0x03b6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:525:0x053e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:531:0x0418 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:534:0x0406 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:537:0x0462 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:540:0x0450 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:550:0x020f A[EDGE_INSN: B:550:0x020f->B:79:0x020f BREAK  A[LOOP:20: B:68:0x01c3->B:82:0x0217], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0178  */
    /* JADX WARN: Code duplicated, block: B:63:0x01ae A[Catch: SQLiteException -> 0x0222, all -> 0x0abf, TRY_LEAVE, TryCatch #6 {SQLiteException -> 0x0222, blocks: (B:61:0x01a8, B:63:0x01ae, B:67:0x01be, B:68:0x01c3, B:69:0x01cd, B:70:0x01dd, B:72:0x01ec), top: B:438:0x01a8 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:67:0x01be A[Catch: SQLiteException -> 0x0222, all -> 0x0abf, TRY_ENTER, TryCatch #6 {SQLiteException -> 0x0222, blocks: (B:61:0x01a8, B:63:0x01ae, B:67:0x01be, B:68:0x01c3, B:69:0x01cd, B:70:0x01dd, B:72:0x01ec), top: B:438:0x01a8 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0211  */
    /* JADX WARN: Code duplicated, block: B:82:0x0217 A[LOOP:20: B:68:0x01c3->B:82:0x0217, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x024b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v207, types: [android.content.ContentValues] */
    /* JADX WARN: Type inference failed for: r4v39, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v35, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v39, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.database.Cursor] */
    final List<com.google.android.gms.internal.measurement.zzcx> zzb(String str, List<com.google.android.gms.internal.measurement.zzdb> list, List<com.google.android.gms.internal.measurement.zzdu> list2, Long l, Long l2) throws Throwable {
        int i;
        int i2;
        boolean z;
        ?? r5;
        Map map;
        Cursor cursor;
        String str2;
        Cursor cursorQuery;
        Map map2;
        Map map3;
        com.google.android.gms.internal.measurement.zzdq zzdqVar;
        BitSet bitSet;
        BitSet bitSet2;
        ArrayMap arrayMap;
        List<com.google.android.gms.internal.measurement.zzbw> list3;
        int i3;
        String str3;
        Iterator<com.google.android.gms.internal.measurement.zzds> it;
        com.google.android.gms.internal.measurement.zzds next;
        Long lValueOf;
        String str4;
        ArrayMap arrayMap2;
        Map arrayMap3;
        ?? Zze;
        Cursor cursorRawQuery;
        Iterator it2;
        Integer num;
        com.google.android.gms.internal.measurement.zzdq zzdqVar2;
        List<Integer> list4;
        Map map4;
        Integer numValueOf;
        List arrayList;
        String str5;
        String str6;
        String str7;
        zzs zzsVar;
        zzu zzuVar;
        ArrayMap arrayMap4;
        Iterator<com.google.android.gms.internal.measurement.zzdb> it3;
        com.google.android.gms.internal.measurement.zzdb next2;
        com.google.android.gms.internal.measurement.zzdb zzdbVarZza;
        zzai zzaiVarZzi;
        String str8;
        String strZzd;
        zzao zzaoVarZzf;
        zzao zzaoVar;
        long j;
        String strZzd2;
        Map mapEmptyMap;
        String str9;
        String str10;
        Iterator it4;
        Integer num2;
        int iIntValue;
        Iterator it5;
        boolean zZzd;
        Map map5;
        Iterator it6;
        ArrayMap arrayMap5;
        zzv zzvVar;
        zzai zzaiVarZzi2;
        String str11;
        ArrayMap arrayMap6;
        Cursor cursor2;
        Cursor cursorQuery2;
        Integer numValueOf2;
        List list5;
        List arrayList2;
        String str12;
        ArrayMap arrayMap7;
        Iterator<com.google.android.gms.internal.measurement.zzdu> it7;
        String strZzc;
        Map mapEmptyMap2;
        String str13;
        String str14;
        Iterator it8;
        boolean zZzd2;
        com.google.android.gms.internal.measurement.zzcf zzcfVar;
        Integer numValueOf3;
        zzx zzxVar;
        Integer numValueOf4;
        zzai zzaiVarZzi3;
        String str15;
        ArrayMap arrayMap8;
        Cursor cursor3;
        Cursor cursorQuery3;
        Integer numValueOf5;
        List list6;
        List arrayList3;
        String str16;
        ArrayList arrayList4;
        zzai zzaiVarZzi4;
        String str17;
        ContentValues contentValues;
        ArrayMap arrayMap9;
        int i4;
        Cursor cursorQuery4;
        List arrayList5;
        String str18 = "current_results";
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(list);
        Preconditions.checkNotNull(list2);
        this.zzb = str;
        this.zzc = new HashSet();
        this.zzd = new ArrayMap();
        this.zze = l;
        this.zzf = l2;
        Iterator<com.google.android.gms.internal.measurement.zzdb> it9 = list.iterator();
        while (true) {
            i = 0;
            i2 = 1;
            if (!it9.hasNext()) {
                z = false;
                break;
            }
            if ("_s".equals(it9.next().zzd())) {
                z = true;
                break;
            }
        }
        zzlo.zzb();
        boolean zZzn = this.zzx.zzc().zzn(this.zzb, zzdw.zzaa);
        zzlo.zzb();
        boolean zZzn2 = this.zzx.zzc().zzn(this.zzb, zzdw.zzZ);
        if (z) {
            zzai zzaiVarZzi5 = this.zza.zzi();
            String str19 = this.zzb;
            zzaiVarZzi5.zzX();
            zzaiVarZzi5.zzg();
            Preconditions.checkNotEmpty(str19);
            ?? contentValues2 = new ContentValues();
            int i5 = 0;
            contentValues2.put("current_session_count", 0);
            try {
                i5 = new String[]{str19};
                zzaiVarZzi5.zze().update("events", contentValues2, "app_id = ?", i5);
                r5 = i5;
            } catch (SQLiteException e) {
                zzaiVarZzi5.zzx.zzat().zzb().zzc("Error resetting session-scoped event counts. appId", zzei.zzl(str19), e);
                r5 = i5;
            }
        }
        Map mapEmptyMap3 = Collections.emptyMap();
        String str20 = "Failed to merge filter. appId";
        String str21 = "Database error querying filters. appId";
        String str22 = "data";
        String str23 = "audience_id";
        if (zZzn2 && zZzn) {
            zzai zzaiVarZzi6 = this.zza.zzi();
            String str24 = this.zzb;
            Preconditions.checkNotEmpty(str24);
            ArrayMap arrayMap10 = new ArrayMap();
            try {
                try {
                    cursorQuery4 = zzaiVarZzi6.zze().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str24}, null, null, null);
                    try {
                        if (cursorQuery4.moveToFirst()) {
                            while (true) {
                                try {
                                    com.google.android.gms.internal.measurement.zzbw zzbwVarZzaA = ((com.google.android.gms.internal.measurement.zzbv) zzkf.zzt(com.google.android.gms.internal.measurement.zzbw.zzn(), cursorQuery4.getBlob(i2))).zzaA();
                                    if (zzbwVarZzaA.zzg()) {
                                        Integer numValueOf6 = Integer.valueOf(cursorQuery4.getInt(i));
                                        List list7 = (List) arrayMap10.get(numValueOf6);
                                        if (list7 == null) {
                                            arrayList5 = new ArrayList();
                                            arrayMap10.put(numValueOf6, arrayList5);
                                        } else {
                                            arrayList5 = list7;
                                        }
                                        arrayList5.add(zzbwVarZzaA);
                                    }
                                } catch (IOException e2) {
                                    zzaiVarZzi6.zzx.zzat().zzb().zzc("Failed to merge filter. appId", zzei.zzl(str24), e2);
                                }
                                if (!cursorQuery4.moveToNext()) {
                                    break;
                                }
                                i = 0;
                                i2 = 1;
                            }
                            if (cursorQuery4 != null) {
                                cursorQuery4.close();
                            }
                            map = arrayMap10;
                        } else {
                            mapEmptyMap3 = Collections.emptyMap();
                            if (cursorQuery4 != null) {
                                cursorQuery4.close();
                            }
                            map = mapEmptyMap3;
                        }
                    } catch (SQLiteException e3) {
                        e = e3;
                        zzaiVarZzi6.zzx.zzat().zzb().zzc("Database error querying filters. appId", zzei.zzl(str24), e);
                        mapEmptyMap3 = Collections.emptyMap();
                        if (cursorQuery4 != null) {
                        }
                        map = mapEmptyMap3;
                        zzai zzaiVarZzi7 = this.zza.zzi();
                        String str25 = this.zzb;
                        zzaiVarZzi7.zzX();
                        zzaiVarZzi7.zzg();
                        Preconditions.checkNotEmpty(str25);
                        cursorQuery = zzaiVarZzi7.zze().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str25}, null, null, null);
                        try {
                            if (cursorQuery.moveToFirst()) {
                                arrayMap9 = new ArrayMap();
                                while (true) {
                                    i4 = cursorQuery.getInt(0);
                                    try {
                                        arrayMap9.put(Integer.valueOf(i4), ((com.google.android.gms.internal.measurement.zzdp) zzkf.zzt(com.google.android.gms.internal.measurement.zzdq.zzk(), cursorQuery.getBlob(1))).zzaA());
                                        str2 = str23;
                                    } catch (IOException e4) {
                                        str2 = str23;
                                        try {
                                            zzaiVarZzi7.zzx.zzat().zzb().zzd("Failed to merge filter results. appId, audienceId, error", zzei.zzl(str25), Integer.valueOf(i4), e4);
                                        } catch (SQLiteException e5) {
                                            e = e5;
                                            str22 = str22;
                                            zzaiVarZzi7.zzx.zzat().zzb().zzc("Database error querying filter results. appId", zzei.zzl(str25), e);
                                            Map mapEmptyMap4 = Collections.emptyMap();
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            map2 = mapEmptyMap4;
                                            if (!map2.isEmpty()) {
                                                HashSet<Integer> hashSet = new HashSet(map2.keySet());
                                                if (z) {
                                                    str4 = this.zzb;
                                                    Preconditions.checkNotEmpty(str4);
                                                    Preconditions.checkNotNull(map2);
                                                    arrayMap2 = new ArrayMap();
                                                    if (!map2.isEmpty()) {
                                                        zzai zzaiVarZzi8 = this.zza.zzi();
                                                        zzaiVarZzi8.zzX();
                                                        zzaiVarZzi8.zzg();
                                                        Preconditions.checkNotEmpty(str4);
                                                        arrayMap3 = new ArrayMap();
                                                        Zze = zzaiVarZzi8.zze();
                                                        try {
                                                            try {
                                                                cursorRawQuery = Zze.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str4, str4});
                                                                try {
                                                                    if (cursorRawQuery.moveToFirst()) {
                                                                        do {
                                                                            numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                                                            arrayList = (List) arrayMap3.get(numValueOf);
                                                                            if (arrayList == null) {
                                                                                arrayList = new ArrayList();
                                                                                arrayMap3.put(numValueOf, arrayList);
                                                                            }
                                                                            arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                                        } while (cursorRawQuery.moveToNext());
                                                                        if (cursorRawQuery != null) {
                                                                            cursorRawQuery.close();
                                                                        }
                                                                    } else {
                                                                        arrayMap3 = Collections.emptyMap();
                                                                        if (cursorRawQuery != null) {
                                                                            cursorRawQuery.close();
                                                                        }
                                                                    }
                                                                } catch (SQLiteException e6) {
                                                                    e = e6;
                                                                    zzaiVarZzi8.zzx.zzat().zzb().zzc("Database error querying scoped filters. appId", zzei.zzl(str4), e);
                                                                    arrayMap3 = Collections.emptyMap();
                                                                    if (cursorRawQuery != null) {
                                                                    }
                                                                    it2 = map2.keySet().iterator();
                                                                    while (it2.hasNext()) {
                                                                        num = (Integer) it2.next();
                                                                        num.intValue();
                                                                        zzdqVar2 = (com.google.android.gms.internal.measurement.zzdq) map2.get(num);
                                                                        list4 = (List) arrayMap3.get(num);
                                                                        if (list4 != null) {
                                                                        }
                                                                        map4 = arrayMap3;
                                                                        arrayMap2.put(num, zzdqVar2);
                                                                        arrayMap3 = map4;
                                                                        it2 = it2;
                                                                    }
                                                                    map3 = arrayMap2;
                                                                    for (Integer num3 : hashSet) {
                                                                        num3.intValue();
                                                                        zzdqVar = (com.google.android.gms.internal.measurement.zzdq) map3.get(num3);
                                                                        bitSet = new BitSet();
                                                                        bitSet2 = new BitSet();
                                                                        arrayMap = new ArrayMap();
                                                                        if (zzdqVar != null) {
                                                                            for (com.google.android.gms.internal.measurement.zzcz zzczVar : zzdqVar.zze()) {
                                                                                if (zzczVar.zza()) {
                                                                                    Map map6 = map3;
                                                                                    Integer numValueOf7 = Integer.valueOf(zzczVar.zzb());
                                                                                    if (zzczVar.zzc()) {
                                                                                        lValueOf = Long.valueOf(zzczVar.zzd());
                                                                                    } else {
                                                                                        lValueOf = null;
                                                                                    }
                                                                                    arrayMap.put(numValueOf7, lValueOf);
                                                                                    map3 = map6;
                                                                                }
                                                                            }
                                                                        }
                                                                        Map map7 = map3;
                                                                        ArrayMap arrayMap11 = new ArrayMap();
                                                                        if (zzdqVar != null) {
                                                                            it = zzdqVar.zzh().iterator();
                                                                            while (it.hasNext()) {
                                                                                next = it.next();
                                                                                if (!next.zza()) {
                                                                                }
                                                                            }
                                                                        }
                                                                        String str26 = str21;
                                                                        if (zzdqVar != null) {
                                                                            i3 = 0;
                                                                            while (i3 < zzdqVar.zzb() * 64) {
                                                                                if (zzkf.zzm(zzdqVar.zza(), i3)) {
                                                                                    str3 = str20;
                                                                                    this.zzx.zzat().zzk().zzc("Filter already evaluated. audience ID, filter ID", num3, Integer.valueOf(i3));
                                                                                    bitSet2.set(i3);
                                                                                    if (zzkf.zzm(zzdqVar.zzc(), i3)) {
                                                                                        bitSet.set(i3);
                                                                                    }
                                                                                    i3++;
                                                                                    str20 = str3;
                                                                                } else {
                                                                                    str3 = str20;
                                                                                }
                                                                                arrayMap.remove(Integer.valueOf(i3));
                                                                                i3++;
                                                                                str20 = str3;
                                                                            }
                                                                        }
                                                                        String str27 = str20;
                                                                        com.google.android.gms.internal.measurement.zzdq zzdqVar3 = (com.google.android.gms.internal.measurement.zzdq) map2.get(num3);
                                                                        if (!zZzn2) {
                                                                        }
                                                                        this.zzd.put(num3, new zzt(this, this.zzb, zzdqVar3, bitSet, bitSet2, arrayMap, arrayMap11, null));
                                                                        map2 = map2;
                                                                        str21 = str26;
                                                                        map = map;
                                                                        map3 = map7;
                                                                        str2 = str2;
                                                                        str20 = str27;
                                                                    }
                                                                    String str28 = str21;
                                                                    str5 = str20;
                                                                    str6 = str2;
                                                                    str7 = str22;
                                                                    zzsVar = null;
                                                                    if (!list.isEmpty()) {
                                                                        zzuVar = new zzu(this, zzsVar);
                                                                        arrayMap4 = new ArrayMap();
                                                                        it3 = list.iterator();
                                                                        while (it3.hasNext()) {
                                                                            next2 = it3.next();
                                                                            zzdbVarZza = zzuVar.zza(this.zzb, next2);
                                                                            if (zzdbVarZza != null) {
                                                                                zzaiVarZzi = this.zza.zzi();
                                                                                str8 = this.zzb;
                                                                                strZzd = zzdbVarZza.zzd();
                                                                                zzaoVarZzf = zzaiVarZzi.zzf(str8, next2.zzd());
                                                                                if (zzaoVarZzf == null) {
                                                                                    zzaiVarZzi.zzx.zzat().zze().zzc("Event aggregate wasn't created during raw event logging. appId, event", zzei.zzl(str8), zzaiVarZzi.zzx.zzm().zzc(strZzd));
                                                                                    zzaoVar = new zzao(str8, next2.zzd(), 1L, 1L, 1L, next2.zzf(), 0L, null, null, null, null);
                                                                                } else {
                                                                                    zzaoVar = new zzao(zzaoVarZzf.zza, zzaoVarZzf.zzb, zzaoVarZzf.zzc + 1, zzaoVarZzf.zzd + 1, zzaoVarZzf.zze + 1, zzaoVarZzf.zzf, zzaoVarZzf.zzg, zzaoVarZzf.zzh, zzaoVarZzf.zzi, zzaoVarZzf.zzj, zzaoVarZzf.zzk);
                                                                                }
                                                                                this.zza.zzi().zzh(zzaoVar);
                                                                                j = zzaoVar.zzc;
                                                                                strZzd2 = zzdbVarZza.zzd();
                                                                                mapEmptyMap = (Map) arrayMap4.get(strZzd2);
                                                                                if (mapEmptyMap == null) {
                                                                                    zzaiVarZzi2 = this.zza.zzi();
                                                                                    str11 = this.zzb;
                                                                                    zzaiVarZzi2.zzX();
                                                                                    zzaiVarZzi2.zzg();
                                                                                    Preconditions.checkNotEmpty(str11);
                                                                                    Preconditions.checkNotEmpty(strZzd2);
                                                                                    arrayMap6 = new ArrayMap();
                                                                                    str6 = str6;
                                                                                    str7 = str7;
                                                                                    try {
                                                                                        try {
                                                                                            str9 = str18;
                                                                                            try {
                                                                                                cursorQuery2 = zzaiVarZzi2.zze().query("event_filters", new String[]{str6, str7}, "app_id=? AND event_name=?", new String[]{str11, strZzd2}, null, null, null);
                                                                                                try {
                                                                                                    try {
                                                                                                        if (cursorQuery2.moveToFirst()) {
                                                                                                            str7 = str7;
                                                                                                            while (true) {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        com.google.android.gms.internal.measurement.zzbw zzbwVarZzaA2 = ((com.google.android.gms.internal.measurement.zzbv) zzkf.zzt(com.google.android.gms.internal.measurement.zzbw.zzn(), cursorQuery2.getBlob(1))).zzaA();
                                                                                                                        numValueOf2 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                                                                        list5 = (List) arrayMap6.get(numValueOf2);
                                                                                                                        if (list5 == null) {
                                                                                                                            str6 = str6;
                                                                                                                            try {
                                                                                                                                arrayList2 = new ArrayList();
                                                                                                                                arrayMap6.put(numValueOf2, arrayList2);
                                                                                                                            } catch (SQLiteException e7) {
                                                                                                                                e = e7;
                                                                                                                                str10 = str5;
                                                                                                                                zzaiVarZzi2.zzx.zzat().zzb().zzc(str28, zzei.zzl(str11), e);
                                                                                                                                mapEmptyMap = Collections.emptyMap();
                                                                                                                                if (cursorQuery2 != null) {
                                                                                                                                    cursorQuery2.close();
                                                                                                                                }
                                                                                                                                arrayMap4.put(strZzd2, mapEmptyMap);
                                                                                                                                it4 = mapEmptyMap.keySet().iterator();
                                                                                                                                while (it4.hasNext()) {
                                                                                                                                    num2 = (Integer) it4.next();
                                                                                                                                    iIntValue = num2.intValue();
                                                                                                                                    if (this.zzc.contains(num2)) {
                                                                                                                                        this.zzx.zzat().zzk().zzb("Skipping failed audience ID", num2);
                                                                                                                                    } else {
                                                                                                                                        it5 = ((List) mapEmptyMap.get(num2)).iterator();
                                                                                                                                        zZzd = true;
                                                                                                                                        while (true) {
                                                                                                                                            if (!it5.hasNext()) {
                                                                                                                                                map5 = mapEmptyMap;
                                                                                                                                                it6 = it4;
                                                                                                                                                arrayMap5 = arrayMap4;
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            com.google.android.gms.internal.measurement.zzbw zzbwVar = (com.google.android.gms.internal.measurement.zzbw) it5.next();
                                                                                                                                            map5 = mapEmptyMap;
                                                                                                                                            zzvVar = new zzv(this, this.zzb, iIntValue, zzbwVar);
                                                                                                                                            it6 = it4;
                                                                                                                                            arrayMap5 = arrayMap4;
                                                                                                                                            zZzd = zzvVar.zzd(this.zze, this.zzf, zzdbVarZza, j, zzaoVar, zzd(iIntValue, zzbwVar.zzb()));
                                                                                                                                            if (!zZzd) {
                                                                                                                                                this.zzc.add(num2);
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            zzc(num2).zza(zzvVar);
                                                                                                                                            mapEmptyMap = map5;
                                                                                                                                            it4 = it6;
                                                                                                                                            arrayMap4 = arrayMap5;
                                                                                                                                        }
                                                                                                                                        if (!zZzd) {
                                                                                                                                            this.zzc.add(num2);
                                                                                                                                        }
                                                                                                                                        mapEmptyMap = map5;
                                                                                                                                        it4 = it6;
                                                                                                                                        arrayMap4 = arrayMap5;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                it3 = it3;
                                                                                                                                str5 = str10;
                                                                                                                                zzuVar = zzuVar;
                                                                                                                                str18 = str9;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            str6 = str6;
                                                                                                                            arrayList2 = list5;
                                                                                                                        }
                                                                                                                        arrayList2.add(zzbwVarZzaA2);
                                                                                                                        str10 = str5;
                                                                                                                    } catch (IOException e8) {
                                                                                                                        str6 = str6;
                                                                                                                        str10 = str5;
                                                                                                                        zzaiVarZzi2.zzx.zzat().zzb().zzc(str10, zzei.zzl(str11), e8);
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        if (!cursorQuery2.moveToNext()) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        str5 = str10;
                                                                                                                        arrayMap6 = arrayMap6;
                                                                                                                        str6 = str6;
                                                                                                                    } catch (SQLiteException e9) {
                                                                                                                        e = e9;
                                                                                                                        zzaiVarZzi2.zzx.zzat().zzb().zzc(str28, zzei.zzl(str11), e);
                                                                                                                        mapEmptyMap = Collections.emptyMap();
                                                                                                                        if (cursorQuery2 != null) {
                                                                                                                            cursorQuery2.close();
                                                                                                                        }
                                                                                                                    }
                                                                                                                } catch (SQLiteException e10) {
                                                                                                                    e = e10;
                                                                                                                    str6 = str6;
                                                                                                                    str10 = str5;
                                                                                                                    zzaiVarZzi2.zzx.zzat().zzb().zzc(str28, zzei.zzl(str11), e);
                                                                                                                    mapEmptyMap = Collections.emptyMap();
                                                                                                                    if (cursorQuery2 != null) {
                                                                                                                        cursorQuery2.close();
                                                                                                                    }
                                                                                                                    arrayMap4.put(strZzd2, mapEmptyMap);
                                                                                                                    it4 = mapEmptyMap.keySet().iterator();
                                                                                                                    while (it4.hasNext()) {
                                                                                                                        num2 = (Integer) it4.next();
                                                                                                                        iIntValue = num2.intValue();
                                                                                                                        if (this.zzc.contains(num2)) {
                                                                                                                            this.zzx.zzat().zzk().zzb("Skipping failed audience ID", num2);
                                                                                                                        } else {
                                                                                                                            it5 = ((List) mapEmptyMap.get(num2)).iterator();
                                                                                                                            zZzd = true;
                                                                                                                            while (true) {
                                                                                                                                if (!it5.hasNext()) {
                                                                                                                                    map5 = mapEmptyMap;
                                                                                                                                    it6 = it4;
                                                                                                                                    arrayMap5 = arrayMap4;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                com.google.android.gms.internal.measurement.zzbw zzbwVar2 = (com.google.android.gms.internal.measurement.zzbw) it5.next();
                                                                                                                                map5 = mapEmptyMap;
                                                                                                                                zzvVar = new zzv(this, this.zzb, iIntValue, zzbwVar2);
                                                                                                                                it6 = it4;
                                                                                                                                arrayMap5 = arrayMap4;
                                                                                                                                zZzd = zzvVar.zzd(this.zze, this.zzf, zzdbVarZza, j, zzaoVar, zzd(iIntValue, zzbwVar2.zzb()));
                                                                                                                                if (!zZzd) {
                                                                                                                                    this.zzc.add(num2);
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                zzc(num2).zza(zzvVar);
                                                                                                                                mapEmptyMap = map5;
                                                                                                                                it4 = it6;
                                                                                                                                arrayMap4 = arrayMap5;
                                                                                                                            }
                                                                                                                            if (!zZzd) {
                                                                                                                                this.zzc.add(num2);
                                                                                                                            }
                                                                                                                            mapEmptyMap = map5;
                                                                                                                            it4 = it6;
                                                                                                                            arrayMap4 = arrayMap5;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    it3 = it3;
                                                                                                                    str5 = str10;
                                                                                                                    zzuVar = zzuVar;
                                                                                                                    str18 = str9;
                                                                                                                }
                                                                                                            }
                                                                                                            if (cursorQuery2 != null) {
                                                                                                                cursorQuery2.close();
                                                                                                            }
                                                                                                            mapEmptyMap = arrayMap6;
                                                                                                        } else {
                                                                                                            str7 = str7;
                                                                                                            str6 = str6;
                                                                                                            str10 = str5;
                                                                                                            mapEmptyMap = Collections.emptyMap();
                                                                                                            if (cursorQuery2 != null) {
                                                                                                                cursorQuery2.close();
                                                                                                            }
                                                                                                        }
                                                                                                    } catch (SQLiteException e11) {
                                                                                                        e = e11;
                                                                                                        str7 = str7;
                                                                                                    }
                                                                                                } catch (Throwable th) {
                                                                                                    th = th;
                                                                                                    cursor2 = cursorQuery2;
                                                                                                    if (cursor2 != null) {
                                                                                                        cursor2.close();
                                                                                                    }
                                                                                                    throw th;
                                                                                                }
                                                                                            } catch (SQLiteException e12) {
                                                                                                e = e12;
                                                                                                str10 = str5;
                                                                                                cursorQuery2 = null;
                                                                                                zzaiVarZzi2.zzx.zzat().zzb().zzc(str28, zzei.zzl(str11), e);
                                                                                                mapEmptyMap = Collections.emptyMap();
                                                                                                if (cursorQuery2 != null) {
                                                                                                    cursorQuery2.close();
                                                                                                }
                                                                                                arrayMap4.put(strZzd2, mapEmptyMap);
                                                                                                it4 = mapEmptyMap.keySet().iterator();
                                                                                                while (it4.hasNext()) {
                                                                                                    num2 = (Integer) it4.next();
                                                                                                    iIntValue = num2.intValue();
                                                                                                    if (this.zzc.contains(num2)) {
                                                                                                        this.zzx.zzat().zzk().zzb("Skipping failed audience ID", num2);
                                                                                                    } else {
                                                                                                        it5 = ((List) mapEmptyMap.get(num2)).iterator();
                                                                                                        zZzd = true;
                                                                                                        while (true) {
                                                                                                            if (!it5.hasNext()) {
                                                                                                                map5 = mapEmptyMap;
                                                                                                                it6 = it4;
                                                                                                                arrayMap5 = arrayMap4;
                                                                                                                break;
                                                                                                            }
                                                                                                            com.google.android.gms.internal.measurement.zzbw zzbwVar3 = (com.google.android.gms.internal.measurement.zzbw) it5.next();
                                                                                                            map5 = mapEmptyMap;
                                                                                                            zzvVar = new zzv(this, this.zzb, iIntValue, zzbwVar3);
                                                                                                            it6 = it4;
                                                                                                            arrayMap5 = arrayMap4;
                                                                                                            zZzd = zzvVar.zzd(this.zze, this.zzf, zzdbVarZza, j, zzaoVar, zzd(iIntValue, zzbwVar3.zzb()));
                                                                                                            if (!zZzd) {
                                                                                                                this.zzc.add(num2);
                                                                                                                break;
                                                                                                            }
                                                                                                            zzc(num2).zza(zzvVar);
                                                                                                            mapEmptyMap = map5;
                                                                                                            it4 = it6;
                                                                                                            arrayMap4 = arrayMap5;
                                                                                                        }
                                                                                                        if (!zZzd) {
                                                                                                            this.zzc.add(num2);
                                                                                                        }
                                                                                                        mapEmptyMap = map5;
                                                                                                        it4 = it6;
                                                                                                        arrayMap4 = arrayMap5;
                                                                                                    }
                                                                                                }
                                                                                                it3 = it3;
                                                                                                str5 = str10;
                                                                                                zzuVar = zzuVar;
                                                                                                str18 = str9;
                                                                                            }
                                                                                        } catch (Throwable th2) {
                                                                                            th = th2;
                                                                                            cursor2 = null;
                                                                                        }
                                                                                    } catch (SQLiteException e13) {
                                                                                        e = e13;
                                                                                        str9 = str18;
                                                                                    }
                                                                                    arrayMap4.put(strZzd2, mapEmptyMap);
                                                                                } else {
                                                                                    str9 = str18;
                                                                                    str10 = str5;
                                                                                }
                                                                                it4 = mapEmptyMap.keySet().iterator();
                                                                                while (it4.hasNext()) {
                                                                                    num2 = (Integer) it4.next();
                                                                                    iIntValue = num2.intValue();
                                                                                    if (this.zzc.contains(num2)) {
                                                                                        this.zzx.zzat().zzk().zzb("Skipping failed audience ID", num2);
                                                                                    } else {
                                                                                        it5 = ((List) mapEmptyMap.get(num2)).iterator();
                                                                                        zZzd = true;
                                                                                        while (true) {
                                                                                            if (!it5.hasNext()) {
                                                                                                map5 = mapEmptyMap;
                                                                                                it6 = it4;
                                                                                                arrayMap5 = arrayMap4;
                                                                                                break;
                                                                                            }
                                                                                            com.google.android.gms.internal.measurement.zzbw zzbwVar4 = (com.google.android.gms.internal.measurement.zzbw) it5.next();
                                                                                            map5 = mapEmptyMap;
                                                                                            zzvVar = new zzv(this, this.zzb, iIntValue, zzbwVar4);
                                                                                            it6 = it4;
                                                                                            arrayMap5 = arrayMap4;
                                                                                            zZzd = zzvVar.zzd(this.zze, this.zzf, zzdbVarZza, j, zzaoVar, zzd(iIntValue, zzbwVar4.zzb()));
                                                                                            if (!zZzd) {
                                                                                                this.zzc.add(num2);
                                                                                                break;
                                                                                            }
                                                                                            zzc(num2).zza(zzvVar);
                                                                                            mapEmptyMap = map5;
                                                                                            it4 = it6;
                                                                                            arrayMap4 = arrayMap5;
                                                                                        }
                                                                                        if (!zZzd) {
                                                                                            this.zzc.add(num2);
                                                                                        }
                                                                                        mapEmptyMap = map5;
                                                                                        it4 = it6;
                                                                                        arrayMap4 = arrayMap5;
                                                                                    }
                                                                                }
                                                                                it3 = it3;
                                                                                str5 = str10;
                                                                                zzuVar = zzuVar;
                                                                                str18 = str9;
                                                                            }
                                                                        }
                                                                    }
                                                                    str12 = str18;
                                                                    if (!list2.isEmpty()) {
                                                                        arrayMap7 = new ArrayMap();
                                                                        it7 = list2.iterator();
                                                                        while (it7.hasNext()) {
                                                                            com.google.android.gms.internal.measurement.zzdu next3 = it7.next();
                                                                            strZzc = next3.zzc();
                                                                            mapEmptyMap2 = (Map) arrayMap7.get(strZzc);
                                                                            if (mapEmptyMap2 == null) {
                                                                                zzaiVarZzi3 = this.zza.zzi();
                                                                                str15 = this.zzb;
                                                                                zzaiVarZzi3.zzX();
                                                                                zzaiVarZzi3.zzg();
                                                                                Preconditions.checkNotEmpty(str15);
                                                                                Preconditions.checkNotEmpty(strZzc);
                                                                                arrayMap8 = new ArrayMap();
                                                                                str13 = str6;
                                                                                str14 = str7;
                                                                                try {
                                                                                    cursorQuery3 = zzaiVarZzi3.zze().query("property_filters", new String[]{str13, str14}, "app_id=? AND property_name=?", new String[]{str15, strZzc}, null, null, null);
                                                                                    try {
                                                                                        try {
                                                                                            if (cursorQuery3.moveToFirst()) {
                                                                                                while (true) {
                                                                                                    try {
                                                                                                        com.google.android.gms.internal.measurement.zzcf zzcfVarZzaA = ((com.google.android.gms.internal.measurement.zzce) zzkf.zzt(com.google.android.gms.internal.measurement.zzcf.zzi(), cursorQuery3.getBlob(1))).zzaA();
                                                                                                        numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                                                                                        list6 = (List) arrayMap8.get(numValueOf5);
                                                                                                        if (list6 == null) {
                                                                                                            arrayList3 = new ArrayList();
                                                                                                            arrayMap8.put(numValueOf5, arrayList3);
                                                                                                        } else {
                                                                                                            arrayList3 = list6;
                                                                                                        }
                                                                                                        arrayList3.add(zzcfVarZzaA);
                                                                                                    } catch (IOException e14) {
                                                                                                        zzaiVarZzi3.zzx.zzat().zzb().zzc("Failed to merge filter", zzei.zzl(str15), e14);
                                                                                                    }
                                                                                                    try {
                                                                                                        if (!cursorQuery3.moveToNext()) {
                                                                                                            break;
                                                                                                        }
                                                                                                        it7 = it7;
                                                                                                    } catch (SQLiteException e15) {
                                                                                                        e = e15;
                                                                                                        zzaiVarZzi3.zzx.zzat().zzb().zzc(str28, zzei.zzl(str15), e);
                                                                                                        mapEmptyMap2 = Collections.emptyMap();
                                                                                                        if (cursorQuery3 != null) {
                                                                                                            cursorQuery3.close();
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                if (cursorQuery3 != null) {
                                                                                                    cursorQuery3.close();
                                                                                                }
                                                                                                mapEmptyMap2 = arrayMap8;
                                                                                            } else {
                                                                                                it7 = it7;
                                                                                                mapEmptyMap2 = Collections.emptyMap();
                                                                                                if (cursorQuery3 != null) {
                                                                                                    cursorQuery3.close();
                                                                                                }
                                                                                            }
                                                                                        } catch (SQLiteException e16) {
                                                                                            e = e16;
                                                                                            it7 = it7;
                                                                                        }
                                                                                        arrayMap7.put(strZzc, mapEmptyMap2);
                                                                                    } catch (Throwable th3) {
                                                                                        th = th3;
                                                                                        cursor3 = cursorQuery3;
                                                                                        if (cursor3 != null) {
                                                                                            cursor3.close();
                                                                                        }
                                                                                        throw th;
                                                                                    }
                                                                                } catch (SQLiteException e17) {
                                                                                    e = e17;
                                                                                    it7 = it7;
                                                                                    cursorQuery3 = null;
                                                                                } catch (Throwable th4) {
                                                                                    th = th4;
                                                                                    cursor3 = null;
                                                                                }
                                                                            } else {
                                                                                it7 = it7;
                                                                                str13 = str6;
                                                                                str14 = str7;
                                                                            }
                                                                            for (Integer num4 : mapEmptyMap2.keySet()) {
                                                                                int iIntValue2 = num4.intValue();
                                                                                if (this.zzc.contains(num4)) {
                                                                                    this.zzx.zzat().zzk().zzb("Skipping failed audience ID", num4);
                                                                                    break;
                                                                                }
                                                                                it8 = ((List) mapEmptyMap2.get(num4)).iterator();
                                                                                zZzd2 = true;
                                                                                while (true) {
                                                                                    if (it8.hasNext()) {
                                                                                        zzcfVar = (com.google.android.gms.internal.measurement.zzcf) it8.next();
                                                                                        if (Log.isLoggable(this.zzx.zzat().zzn(), 2)) {
                                                                                            zzeg zzegVarZzk = this.zzx.zzat().zzk();
                                                                                            if (zzcfVar.zza()) {
                                                                                                numValueOf4 = Integer.valueOf(zzcfVar.zzb());
                                                                                            } else {
                                                                                                numValueOf4 = null;
                                                                                            }
                                                                                            zzegVarZzk.zzd("Evaluating filter. audience, filter, property", num4, numValueOf4, this.zzx.zzm().zze(zzcfVar.zzc()));
                                                                                            this.zzx.zzat().zzk().zzb("Filter definition", this.zza.zzn().zzj(zzcfVar));
                                                                                        }
                                                                                        if (zzcfVar.zza()) {
                                                                                        }
                                                                                        zzeg zzegVarZze = this.zzx.zzat().zze();
                                                                                        Object objZzl = zzei.zzl(this.zzb);
                                                                                        if (zzcfVar.zza()) {
                                                                                            numValueOf3 = Integer.valueOf(zzcfVar.zzb());
                                                                                        } else {
                                                                                            numValueOf3 = null;
                                                                                        }
                                                                                        zzegVarZze.zzc("Invalid property filter ID. appId, id", objZzl, String.valueOf(numValueOf3));
                                                                                        this.zzc.add(num4);
                                                                                        mapEmptyMap2 = mapEmptyMap2;
                                                                                    } else {
                                                                                        mapEmptyMap2 = mapEmptyMap2;
                                                                                    }
                                                                                    if (!zZzd2) {
                                                                                        this.zzc.add(num4);
                                                                                    }
                                                                                    mapEmptyMap2 = mapEmptyMap2;
                                                                                    zzc(num4).zza(zzxVar);
                                                                                    mapEmptyMap2 = mapEmptyMap2;
                                                                                }
                                                                            }
                                                                            it7 = it7;
                                                                            str7 = str14;
                                                                            str6 = str13;
                                                                        }
                                                                    }
                                                                    str16 = str6;
                                                                    arrayList4 = new ArrayList();
                                                                    Set<Integer> setKeySet = this.zzd.keySet();
                                                                    setKeySet.removeAll(this.zzc);
                                                                    for (Integer num5 : setKeySet) {
                                                                        int iIntValue3 = num5.intValue();
                                                                        zzt zztVar = this.zzd.get(num5);
                                                                        Preconditions.checkNotNull(zztVar);
                                                                        com.google.android.gms.internal.measurement.zzcx zzcxVarZzb = zztVar.zzb(iIntValue3);
                                                                        arrayList4.add(zzcxVarZzb);
                                                                        zzaiVarZzi4 = this.zza.zzi();
                                                                        str17 = this.zzb;
                                                                        com.google.android.gms.internal.measurement.zzdq zzdqVarZzc = zzcxVarZzb.zzc();
                                                                        zzaiVarZzi4.zzX();
                                                                        zzaiVarZzi4.zzg();
                                                                        Preconditions.checkNotEmpty(str17);
                                                                        Preconditions.checkNotNull(zzdqVarZzc);
                                                                        byte[] bArrZzbp = zzdqVarZzc.zzbp();
                                                                        contentValues = new ContentValues();
                                                                        contentValues.put("app_id", str17);
                                                                        contentValues.put(str16, num5);
                                                                        String str29 = str12;
                                                                        contentValues.put(str29, bArrZzbp);
                                                                        try {
                                                                            try {
                                                                                if (zzaiVarZzi4.zze().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                                                    zzaiVarZzi4.zzx.zzat().zzb().zzb("Failed to insert filter results (got -1). appId", zzei.zzl(str17));
                                                                                }
                                                                            } catch (SQLiteException e18) {
                                                                                e = e18;
                                                                                zzaiVarZzi4.zzx.zzat().zzb().zzc("Error storing filter results. appId", zzei.zzl(str17), e);
                                                                            }
                                                                        } catch (SQLiteException e19) {
                                                                            e = e19;
                                                                        }
                                                                        str12 = str29;
                                                                    }
                                                                    return arrayList4;
                                                                }
                                                            } catch (SQLiteException e20) {
                                                                e = e20;
                                                                cursorRawQuery = null;
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                Zze = 0;
                                                                if (Zze != 0) {
                                                                    Zze.close();
                                                                }
                                                                throw th;
                                                            }
                                                            it2 = map2.keySet().iterator();
                                                            while (it2.hasNext()) {
                                                                num = (Integer) it2.next();
                                                                num.intValue();
                                                                zzdqVar2 = (com.google.android.gms.internal.measurement.zzdq) map2.get(num);
                                                                list4 = (List) arrayMap3.get(num);
                                                                if (list4 != null) {
                                                                }
                                                                map4 = arrayMap3;
                                                                arrayMap2.put(num, zzdqVar2);
                                                                arrayMap3 = map4;
                                                                it2 = it2;
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            if (Zze != 0) {
                                                                Zze.close();
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    map3 = arrayMap2;
                                                } else {
                                                    map3 = map2;
                                                }
                                                while (r16.hasNext()) {
                                                    num3.intValue();
                                                    zzdqVar = (com.google.android.gms.internal.measurement.zzdq) map3.get(num3);
                                                    bitSet = new BitSet();
                                                    bitSet2 = new BitSet();
                                                    arrayMap = new ArrayMap();
                                                    if (zzdqVar != null) {
                                                        while (r2.hasNext()) {
                                                            if (zzczVar.zza()) {
                                                                Map map8 = map3;
                                                                Integer numValueOf8 = Integer.valueOf(zzczVar.zzb());
                                                                if (zzczVar.zzc()) {
                                                                    lValueOf = Long.valueOf(zzczVar.zzd());
                                                                } else {
                                                                    lValueOf = null;
                                                                }
                                                                arrayMap.put(numValueOf8, lValueOf);
                                                                map3 = map8;
                                                            }
                                                        }
                                                    }
                                                    Map map9 = map3;
                                                    ArrayMap arrayMap12 = new ArrayMap();
                                                    if (zzdqVar != null) {
                                                        it = zzdqVar.zzh().iterator();
                                                        while (it.hasNext()) {
                                                            next = it.next();
                                                            if (!next.zza()) {
                                                            }
                                                        }
                                                    }
                                                    String str210 = str21;
                                                    if (zzdqVar != null) {
                                                        i3 = 0;
                                                        while (i3 < zzdqVar.zzb() * 64) {
                                                            if (zzkf.zzm(zzdqVar.zza(), i3)) {
                                                                str3 = str20;
                                                                this.zzx.zzat().zzk().zzc("Filter already evaluated. audience ID, filter ID", num3, Integer.valueOf(i3));
                                                                bitSet2.set(i3);
                                                                if (zzkf.zzm(zzdqVar.zzc(), i3)) {
                                                                    bitSet.set(i3);
                                                                }
                                                                i3++;
                                                                str20 = str3;
                                                            } else {
                                                                str3 = str20;
                                                            }
                                                            arrayMap.remove(Integer.valueOf(i3));
                                                            i3++;
                                                            str20 = str3;
                                                        }
                                                    }
                                                    String str211 = str20;
                                                    com.google.android.gms.internal.measurement.zzdq zzdqVar4 = (com.google.android.gms.internal.measurement.zzdq) map2.get(num3);
                                                    if (!zZzn2) {
                                                    }
                                                    this.zzd.put(num3, new zzt(this, this.zzb, zzdqVar4, bitSet, bitSet2, arrayMap, arrayMap12, null));
                                                    map2 = map2;
                                                    str21 = str210;
                                                    map = map;
                                                    map3 = map9;
                                                    str2 = str2;
                                                    str20 = str211;
                                                }
                                            }
                                            String str212 = str21;
                                            str5 = str20;
                                            str6 = str2;
                                            str7 = str22;
                                            zzsVar = null;
                                            if (!list.isEmpty()) {
                                                zzuVar = new zzu(this, zzsVar);
                                                arrayMap4 = new ArrayMap();
                                                it3 = list.iterator();
                                                while (it3.hasNext()) {
                                                    next2 = it3.next();
                                                    zzdbVarZza = zzuVar.zza(this.zzb, next2);
                                                    if (zzdbVarZza != null) {
                                                        zzaiVarZzi = this.zza.zzi();
                                                        str8 = this.zzb;
                                                        strZzd = zzdbVarZza.zzd();
                                                        zzaoVarZzf = zzaiVarZzi.zzf(str8, next2.zzd());
                                                        if (zzaoVarZzf == null) {
                                                            zzaiVarZzi.zzx.zzat().zze().zzc("Event aggregate wasn't created during raw event logging. appId, event", zzei.zzl(str8), zzaiVarZzi.zzx.zzm().zzc(strZzd));
                                                            zzaoVar = new zzao(str8, next2.zzd(), 1L, 1L, 1L, next2.zzf(), 0L, null, null, null, null);
                                                        } else {
                                                            zzaoVar = new zzao(zzaoVarZzf.zza, zzaoVarZzf.zzb, zzaoVarZzf.zzc + 1, zzaoVarZzf.zzd + 1, zzaoVarZzf.zze + 1, zzaoVarZzf.zzf, zzaoVarZzf.zzg, zzaoVarZzf.zzh, zzaoVarZzf.zzi, zzaoVarZzf.zzj, zzaoVarZzf.zzk);
                                                        }
                                                        this.zza.zzi().zzh(zzaoVar);
                                                        j = zzaoVar.zzc;
                                                        strZzd2 = zzdbVarZza.zzd();
                                                        mapEmptyMap = (Map) arrayMap4.get(strZzd2);
                                                        if (mapEmptyMap == null) {
                                                            zzaiVarZzi2 = this.zza.zzi();
                                                            str11 = this.zzb;
                                                            zzaiVarZzi2.zzX();
                                                            zzaiVarZzi2.zzg();
                                                            Preconditions.checkNotEmpty(str11);
                                                            Preconditions.checkNotEmpty(strZzd2);
                                                            arrayMap6 = new ArrayMap();
                                                            str6 = str6;
                                                            str7 = str7;
                                                            str9 = str18;
                                                            cursorQuery2 = zzaiVarZzi2.zze().query("event_filters", new String[]{str6, str7}, "app_id=? AND event_name=?", new String[]{str11, strZzd2}, null, null, null);
                                                            if (cursorQuery2.moveToFirst()) {
                                                                str7 = str7;
                                                                while (true) {
                                                                    com.google.android.gms.internal.measurement.zzbw zzbwVarZzaA3 = ((com.google.android.gms.internal.measurement.zzbv) zzkf.zzt(com.google.android.gms.internal.measurement.zzbw.zzn(), cursorQuery2.getBlob(1))).zzaA();
                                                                    numValueOf2 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                    list5 = (List) arrayMap6.get(numValueOf2);
                                                                    if (list5 == null) {
                                                                        str6 = str6;
                                                                        arrayList2 = new ArrayList();
                                                                        arrayMap6.put(numValueOf2, arrayList2);
                                                                    } else {
                                                                        str6 = str6;
                                                                        arrayList2 = list5;
                                                                    }
                                                                    arrayList2.add(zzbwVarZzaA3);
                                                                    str10 = str5;
                                                                    if (!cursorQuery2.moveToNext()) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    str5 = str10;
                                                                    arrayMap6 = arrayMap6;
                                                                    str6 = str6;
                                                                }
                                                                if (cursorQuery2 != null) {
                                                                    cursorQuery2.close();
                                                                }
                                                                mapEmptyMap = arrayMap6;
                                                            } else {
                                                                str7 = str7;
                                                                str6 = str6;
                                                                str10 = str5;
                                                                mapEmptyMap = Collections.emptyMap();
                                                                if (cursorQuery2 != null) {
                                                                    cursorQuery2.close();
                                                                }
                                                            }
                                                            arrayMap4.put(strZzd2, mapEmptyMap);
                                                        } else {
                                                            str9 = str18;
                                                            str10 = str5;
                                                        }
                                                        it4 = mapEmptyMap.keySet().iterator();
                                                        while (it4.hasNext()) {
                                                            num2 = (Integer) it4.next();
                                                            iIntValue = num2.intValue();
                                                            if (this.zzc.contains(num2)) {
                                                                this.zzx.zzat().zzk().zzb("Skipping failed audience ID", num2);
                                                            } else {
                                                                it5 = ((List) mapEmptyMap.get(num2)).iterator();
                                                                zZzd = true;
                                                                while (true) {
                                                                    if (!it5.hasNext()) {
                                                                        map5 = mapEmptyMap;
                                                                        it6 = it4;
                                                                        arrayMap5 = arrayMap4;
                                                                        break;
                                                                    }
                                                                    com.google.android.gms.internal.measurement.zzbw zzbwVar5 = (com.google.android.gms.internal.measurement.zzbw) it5.next();
                                                                    map5 = mapEmptyMap;
                                                                    zzvVar = new zzv(this, this.zzb, iIntValue, zzbwVar5);
                                                                    it6 = it4;
                                                                    arrayMap5 = arrayMap4;
                                                                    zZzd = zzvVar.zzd(this.zze, this.zzf, zzdbVarZza, j, zzaoVar, zzd(iIntValue, zzbwVar5.zzb()));
                                                                    if (!zZzd) {
                                                                        this.zzc.add(num2);
                                                                        break;
                                                                    }
                                                                    zzc(num2).zza(zzvVar);
                                                                    mapEmptyMap = map5;
                                                                    it4 = it6;
                                                                    arrayMap4 = arrayMap5;
                                                                }
                                                                if (!zZzd) {
                                                                    this.zzc.add(num2);
                                                                }
                                                                mapEmptyMap = map5;
                                                                it4 = it6;
                                                                arrayMap4 = arrayMap5;
                                                            }
                                                        }
                                                        it3 = it3;
                                                        str5 = str10;
                                                        zzuVar = zzuVar;
                                                        str18 = str9;
                                                    }
                                                }
                                            }
                                            str12 = str18;
                                            if (!list2.isEmpty()) {
                                                arrayMap7 = new ArrayMap();
                                                it7 = list2.iterator();
                                                while (it7.hasNext()) {
                                                    com.google.android.gms.internal.measurement.zzdu next4 = it7.next();
                                                    strZzc = next4.zzc();
                                                    mapEmptyMap2 = (Map) arrayMap7.get(strZzc);
                                                    if (mapEmptyMap2 == null) {
                                                        zzaiVarZzi3 = this.zza.zzi();
                                                        str15 = this.zzb;
                                                        zzaiVarZzi3.zzX();
                                                        zzaiVarZzi3.zzg();
                                                        Preconditions.checkNotEmpty(str15);
                                                        Preconditions.checkNotEmpty(strZzc);
                                                        arrayMap8 = new ArrayMap();
                                                        str13 = str6;
                                                        str14 = str7;
                                                        cursorQuery3 = zzaiVarZzi3.zze().query("property_filters", new String[]{str13, str14}, "app_id=? AND property_name=?", new String[]{str15, strZzc}, null, null, null);
                                                        if (cursorQuery3.moveToFirst()) {
                                                            while (true) {
                                                                com.google.android.gms.internal.measurement.zzcf zzcfVarZzaA2 = ((com.google.android.gms.internal.measurement.zzce) zzkf.zzt(com.google.android.gms.internal.measurement.zzcf.zzi(), cursorQuery3.getBlob(1))).zzaA();
                                                                numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                                                list6 = (List) arrayMap8.get(numValueOf5);
                                                                if (list6 == null) {
                                                                    arrayList3 = new ArrayList();
                                                                    arrayMap8.put(numValueOf5, arrayList3);
                                                                } else {
                                                                    arrayList3 = list6;
                                                                }
                                                                arrayList3.add(zzcfVarZzaA2);
                                                                if (!cursorQuery3.moveToNext()) {
                                                                    break;
                                                                    break;
                                                                }
                                                                it7 = it7;
                                                            }
                                                            if (cursorQuery3 != null) {
                                                                cursorQuery3.close();
                                                            }
                                                            mapEmptyMap2 = arrayMap8;
                                                        } else {
                                                            it7 = it7;
                                                            mapEmptyMap2 = Collections.emptyMap();
                                                            if (cursorQuery3 != null) {
                                                                cursorQuery3.close();
                                                            }
                                                        }
                                                        arrayMap7.put(strZzc, mapEmptyMap2);
                                                    } else {
                                                        it7 = it7;
                                                        str13 = str6;
                                                        str14 = str7;
                                                    }
                                                    while (r3.hasNext()) {
                                                        int iIntValue4 = num4.intValue();
                                                        if (this.zzc.contains(num4)) {
                                                            this.zzx.zzat().zzk().zzb("Skipping failed audience ID", num4);
                                                            break;
                                                            break;
                                                        }
                                                        it8 = ((List) mapEmptyMap2.get(num4)).iterator();
                                                        zZzd2 = true;
                                                        while (true) {
                                                            if (it8.hasNext()) {
                                                                zzcfVar = (com.google.android.gms.internal.measurement.zzcf) it8.next();
                                                                if (Log.isLoggable(this.zzx.zzat().zzn(), 2)) {
                                                                    zzeg zzegVarZzk2 = this.zzx.zzat().zzk();
                                                                    if (zzcfVar.zza()) {
                                                                        numValueOf4 = Integer.valueOf(zzcfVar.zzb());
                                                                    } else {
                                                                        numValueOf4 = null;
                                                                    }
                                                                    zzegVarZzk2.zzd("Evaluating filter. audience, filter, property", num4, numValueOf4, this.zzx.zzm().zze(zzcfVar.zzc()));
                                                                    this.zzx.zzat().zzk().zzb("Filter definition", this.zza.zzn().zzj(zzcfVar));
                                                                }
                                                                if (zzcfVar.zza()) {
                                                                }
                                                                zzeg zzegVarZze2 = this.zzx.zzat().zze();
                                                                Object objZzl2 = zzei.zzl(this.zzb);
                                                                if (zzcfVar.zza()) {
                                                                    numValueOf3 = Integer.valueOf(zzcfVar.zzb());
                                                                } else {
                                                                    numValueOf3 = null;
                                                                }
                                                                zzegVarZze2.zzc("Invalid property filter ID. appId, id", objZzl2, String.valueOf(numValueOf3));
                                                                this.zzc.add(num4);
                                                                mapEmptyMap2 = mapEmptyMap2;
                                                            } else {
                                                                mapEmptyMap2 = mapEmptyMap2;
                                                            }
                                                            if (!zZzd2) {
                                                                this.zzc.add(num4);
                                                            }
                                                            mapEmptyMap2 = mapEmptyMap2;
                                                            zzc(num4).zza(zzxVar);
                                                            mapEmptyMap2 = mapEmptyMap2;
                                                        }
                                                    }
                                                    it7 = it7;
                                                    str7 = str14;
                                                    str6 = str13;
                                                }
                                            }
                                            str16 = str6;
                                            arrayList4 = new ArrayList();
                                            Set<Integer> setKeySet2 = this.zzd.keySet();
                                            setKeySet2.removeAll(this.zzc);
                                            while (r2.hasNext()) {
                                                int iIntValue5 = num5.intValue();
                                                zzt zztVar2 = this.zzd.get(num5);
                                                Preconditions.checkNotNull(zztVar2);
                                                com.google.android.gms.internal.measurement.zzcx zzcxVarZzb2 = zztVar2.zzb(iIntValue5);
                                                arrayList4.add(zzcxVarZzb2);
                                                zzaiVarZzi4 = this.zza.zzi();
                                                str17 = this.zzb;
                                                com.google.android.gms.internal.measurement.zzdq zzdqVarZzc2 = zzcxVarZzb2.zzc();
                                                zzaiVarZzi4.zzX();
                                                zzaiVarZzi4.zzg();
                                                Preconditions.checkNotEmpty(str17);
                                                Preconditions.checkNotNull(zzdqVarZzc2);
                                                byte[] bArrZzbp2 = zzdqVarZzc2.zzbp();
                                                contentValues = new ContentValues();
                                                contentValues.put("app_id", str17);
                                                contentValues.put(str16, num5);
                                                String str213 = str12;
                                                contentValues.put(str213, bArrZzbp2);
                                                if (zzaiVarZzi4.zze().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                    zzaiVarZzi4.zzx.zzat().zzb().zzb("Failed to insert filter results (got -1). appId", zzei.zzl(str17));
                                                }
                                                str12 = str213;
                                            }
                                            return arrayList4;
                                        }
                                    }
                                    try {
                                        if (!cursorQuery.moveToNext()) {
                                            break;
                                        }
                                        arrayMap9 = arrayMap9;
                                        str23 = str2;
                                        str22 = str22;
                                    } catch (SQLiteException e21) {
                                        e = e21;
                                        zzaiVarZzi7.zzx.zzat().zzb().zzc("Database error querying filter results. appId", zzei.zzl(str25), e);
                                        Map mapEmptyMap5 = Collections.emptyMap();
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        map2 = mapEmptyMap5;
                                    }
                                }
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                map2 = arrayMap9;
                            } else {
                                Map mapEmptyMap6 = Collections.emptyMap();
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                map2 = mapEmptyMap6;
                                str2 = "audience_id";
                                str22 = "data";
                            }
                            if (!map2.isEmpty()) {
                                HashSet<Integer> hashSet2 = new HashSet(map2.keySet());
                                if (z) {
                                    str4 = this.zzb;
                                    Preconditions.checkNotEmpty(str4);
                                    Preconditions.checkNotNull(map2);
                                    arrayMap2 = new ArrayMap();
                                    if (!map2.isEmpty()) {
                                        zzai zzaiVarZzi9 = this.zza.zzi();
                                        zzaiVarZzi9.zzX();
                                        zzaiVarZzi9.zzg();
                                        Preconditions.checkNotEmpty(str4);
                                        arrayMap3 = new ArrayMap();
                                        Zze = zzaiVarZzi9.zze();
                                        cursorRawQuery = Zze.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str4, str4});
                                        if (cursorRawQuery.moveToFirst()) {
                                            do {
                                                numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                                arrayList = (List) arrayMap3.get(numValueOf);
                                                if (arrayList == null) {
                                                    arrayList = new ArrayList();
                                                    arrayMap3.put(numValueOf, arrayList);
                                                }
                                                arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                            } while (cursorRawQuery.moveToNext());
                                            if (cursorRawQuery != null) {
                                                cursorRawQuery.close();
                                            }
                                        } else {
                                            arrayMap3 = Collections.emptyMap();
                                            if (cursorRawQuery != null) {
                                                cursorRawQuery.close();
                                            }
                                        }
                                        it2 = map2.keySet().iterator();
                                        while (it2.hasNext()) {
                                            num = (Integer) it2.next();
                                            num.intValue();
                                            zzdqVar2 = (com.google.android.gms.internal.measurement.zzdq) map2.get(num);
                                            list4 = (List) arrayMap3.get(num);
                                            if (list4 != null) {
                                            }
                                            map4 = arrayMap3;
                                            arrayMap2.put(num, zzdqVar2);
                                            arrayMap3 = map4;
                                            it2 = it2;
                                        }
                                    }
                                    map3 = arrayMap2;
                                } else {
                                    map3 = map2;
                                }
                                while (r16.hasNext()) {
                                    num3.intValue();
                                    zzdqVar = (com.google.android.gms.internal.measurement.zzdq) map3.get(num3);
                                    bitSet = new BitSet();
                                    bitSet2 = new BitSet();
                                    arrayMap = new ArrayMap();
                                    if (zzdqVar != null) {
                                        while (r2.hasNext()) {
                                            if (zzczVar.zza()) {
                                                Map map10 = map3;
                                                Integer numValueOf9 = Integer.valueOf(zzczVar.zzb());
                                                if (zzczVar.zzc()) {
                                                    lValueOf = Long.valueOf(zzczVar.zzd());
                                                } else {
                                                    lValueOf = null;
                                                }
                                                arrayMap.put(numValueOf9, lValueOf);
                                                map3 = map10;
                                            }
                                        }
                                    }
                                    Map map11 = map3;
                                    ArrayMap arrayMap13 = new ArrayMap();
                                    if (zzdqVar != null) {
                                        it = zzdqVar.zzh().iterator();
                                        while (it.hasNext()) {
                                            next = it.next();
                                            if (!next.zza()) {
                                            }
                                        }
                                    }
                                    String str214 = str21;
                                    if (zzdqVar != null) {
                                        i3 = 0;
                                        while (i3 < zzdqVar.zzb() * 64) {
                                            if (zzkf.zzm(zzdqVar.zza(), i3)) {
                                                str3 = str20;
                                                this.zzx.zzat().zzk().zzc("Filter already evaluated. audience ID, filter ID", num3, Integer.valueOf(i3));
                                                bitSet2.set(i3);
                                                if (zzkf.zzm(zzdqVar.zzc(), i3)) {
                                                    bitSet.set(i3);
                                                }
                                                i3++;
                                                str20 = str3;
                                            } else {
                                                str3 = str20;
                                            }
                                            arrayMap.remove(Integer.valueOf(i3));
                                            i3++;
                                            str20 = str3;
                                        }
                                    }
                                    String str215 = str20;
                                    com.google.android.gms.internal.measurement.zzdq zzdqVar5 = (com.google.android.gms.internal.measurement.zzdq) map2.get(num3);
                                    if (!zZzn2) {
                                    }
                                    this.zzd.put(num3, new zzt(this, this.zzb, zzdqVar5, bitSet, bitSet2, arrayMap, arrayMap13, null));
                                    map2 = map2;
                                    str21 = str214;
                                    map = map;
                                    map3 = map11;
                                    str2 = str2;
                                    str20 = str215;
                                }
                            }
                            String str216 = str21;
                            str5 = str20;
                            str6 = str2;
                            str7 = str22;
                            zzsVar = null;
                            if (!list.isEmpty()) {
                                zzuVar = new zzu(this, zzsVar);
                                arrayMap4 = new ArrayMap();
                                it3 = list.iterator();
                                while (it3.hasNext()) {
                                    next2 = it3.next();
                                    zzdbVarZza = zzuVar.zza(this.zzb, next2);
                                    if (zzdbVarZza != null) {
                                        zzaiVarZzi = this.zza.zzi();
                                        str8 = this.zzb;
                                        strZzd = zzdbVarZza.zzd();
                                        zzaoVarZzf = zzaiVarZzi.zzf(str8, next2.zzd());
                                        if (zzaoVarZzf == null) {
                                            zzaiVarZzi.zzx.zzat().zze().zzc("Event aggregate wasn't created during raw event logging. appId, event", zzei.zzl(str8), zzaiVarZzi.zzx.zzm().zzc(strZzd));
                                            zzaoVar = new zzao(str8, next2.zzd(), 1L, 1L, 1L, next2.zzf(), 0L, null, null, null, null);
                                        } else {
                                            zzaoVar = new zzao(zzaoVarZzf.zza, zzaoVarZzf.zzb, zzaoVarZzf.zzc + 1, zzaoVarZzf.zzd + 1, zzaoVarZzf.zze + 1, zzaoVarZzf.zzf, zzaoVarZzf.zzg, zzaoVarZzf.zzh, zzaoVarZzf.zzi, zzaoVarZzf.zzj, zzaoVarZzf.zzk);
                                        }
                                        this.zza.zzi().zzh(zzaoVar);
                                        j = zzaoVar.zzc;
                                        strZzd2 = zzdbVarZza.zzd();
                                        mapEmptyMap = (Map) arrayMap4.get(strZzd2);
                                        if (mapEmptyMap == null) {
                                            zzaiVarZzi2 = this.zza.zzi();
                                            str11 = this.zzb;
                                            zzaiVarZzi2.zzX();
                                            zzaiVarZzi2.zzg();
                                            Preconditions.checkNotEmpty(str11);
                                            Preconditions.checkNotEmpty(strZzd2);
                                            arrayMap6 = new ArrayMap();
                                            str6 = str6;
                                            str7 = str7;
                                            str9 = str18;
                                            cursorQuery2 = zzaiVarZzi2.zze().query("event_filters", new String[]{str6, str7}, "app_id=? AND event_name=?", new String[]{str11, strZzd2}, null, null, null);
                                            if (cursorQuery2.moveToFirst()) {
                                                str7 = str7;
                                                while (true) {
                                                    com.google.android.gms.internal.measurement.zzbw zzbwVarZzaA4 = ((com.google.android.gms.internal.measurement.zzbv) zzkf.zzt(com.google.android.gms.internal.measurement.zzbw.zzn(), cursorQuery2.getBlob(1))).zzaA();
                                                    numValueOf2 = Integer.valueOf(cursorQuery2.getInt(0));
                                                    list5 = (List) arrayMap6.get(numValueOf2);
                                                    if (list5 == null) {
                                                        str6 = str6;
                                                        arrayList2 = new ArrayList();
                                                        arrayMap6.put(numValueOf2, arrayList2);
                                                    } else {
                                                        str6 = str6;
                                                        arrayList2 = list5;
                                                    }
                                                    arrayList2.add(zzbwVarZzaA4);
                                                    str10 = str5;
                                                    if (!cursorQuery2.moveToNext()) {
                                                        break;
                                                        break;
                                                    }
                                                    str5 = str10;
                                                    arrayMap6 = arrayMap6;
                                                    str6 = str6;
                                                }
                                                if (cursorQuery2 != null) {
                                                    cursorQuery2.close();
                                                }
                                                mapEmptyMap = arrayMap6;
                                            } else {
                                                str7 = str7;
                                                str6 = str6;
                                                str10 = str5;
                                                mapEmptyMap = Collections.emptyMap();
                                                if (cursorQuery2 != null) {
                                                    cursorQuery2.close();
                                                }
                                            }
                                            arrayMap4.put(strZzd2, mapEmptyMap);
                                        } else {
                                            str9 = str18;
                                            str10 = str5;
                                        }
                                        it4 = mapEmptyMap.keySet().iterator();
                                        while (it4.hasNext()) {
                                            num2 = (Integer) it4.next();
                                            iIntValue = num2.intValue();
                                            if (this.zzc.contains(num2)) {
                                                this.zzx.zzat().zzk().zzb("Skipping failed audience ID", num2);
                                            } else {
                                                it5 = ((List) mapEmptyMap.get(num2)).iterator();
                                                zZzd = true;
                                                while (true) {
                                                    if (!it5.hasNext()) {
                                                        map5 = mapEmptyMap;
                                                        it6 = it4;
                                                        arrayMap5 = arrayMap4;
                                                        break;
                                                    }
                                                    com.google.android.gms.internal.measurement.zzbw zzbwVar6 = (com.google.android.gms.internal.measurement.zzbw) it5.next();
                                                    map5 = mapEmptyMap;
                                                    zzvVar = new zzv(this, this.zzb, iIntValue, zzbwVar6);
                                                    it6 = it4;
                                                    arrayMap5 = arrayMap4;
                                                    zZzd = zzvVar.zzd(this.zze, this.zzf, zzdbVarZza, j, zzaoVar, zzd(iIntValue, zzbwVar6.zzb()));
                                                    if (!zZzd) {
                                                        this.zzc.add(num2);
                                                        break;
                                                    }
                                                    zzc(num2).zza(zzvVar);
                                                    mapEmptyMap = map5;
                                                    it4 = it6;
                                                    arrayMap4 = arrayMap5;
                                                }
                                                if (!zZzd) {
                                                    this.zzc.add(num2);
                                                }
                                                mapEmptyMap = map5;
                                                it4 = it6;
                                                arrayMap4 = arrayMap5;
                                            }
                                        }
                                        it3 = it3;
                                        str5 = str10;
                                        zzuVar = zzuVar;
                                        str18 = str9;
                                    }
                                }
                            }
                            str12 = str18;
                            if (!list2.isEmpty()) {
                                arrayMap7 = new ArrayMap();
                                it7 = list2.iterator();
                                while (it7.hasNext()) {
                                    com.google.android.gms.internal.measurement.zzdu next5 = it7.next();
                                    strZzc = next5.zzc();
                                    mapEmptyMap2 = (Map) arrayMap7.get(strZzc);
                                    if (mapEmptyMap2 == null) {
                                        zzaiVarZzi3 = this.zza.zzi();
                                        str15 = this.zzb;
                                        zzaiVarZzi3.zzX();
                                        zzaiVarZzi3.zzg();
                                        Preconditions.checkNotEmpty(str15);
                                        Preconditions.checkNotEmpty(strZzc);
                                        arrayMap8 = new ArrayMap();
                                        str13 = str6;
                                        str14 = str7;
                                        cursorQuery3 = zzaiVarZzi3.zze().query("property_filters", new String[]{str13, str14}, "app_id=? AND property_name=?", new String[]{str15, strZzc}, null, null, null);
                                        if (cursorQuery3.moveToFirst()) {
                                            while (true) {
                                                com.google.android.gms.internal.measurement.zzcf zzcfVarZzaA3 = ((com.google.android.gms.internal.measurement.zzce) zzkf.zzt(com.google.android.gms.internal.measurement.zzcf.zzi(), cursorQuery3.getBlob(1))).zzaA();
                                                numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                                list6 = (List) arrayMap8.get(numValueOf5);
                                                if (list6 == null) {
                                                    arrayList3 = new ArrayList();
                                                    arrayMap8.put(numValueOf5, arrayList3);
                                                } else {
                                                    arrayList3 = list6;
                                                }
                                                arrayList3.add(zzcfVarZzaA3);
                                                if (!cursorQuery3.moveToNext()) {
                                                    break;
                                                    break;
                                                }
                                                it7 = it7;
                                            }
                                            if (cursorQuery3 != null) {
                                                cursorQuery3.close();
                                            }
                                            mapEmptyMap2 = arrayMap8;
                                        } else {
                                            it7 = it7;
                                            mapEmptyMap2 = Collections.emptyMap();
                                            if (cursorQuery3 != null) {
                                                cursorQuery3.close();
                                            }
                                        }
                                        arrayMap7.put(strZzc, mapEmptyMap2);
                                    } else {
                                        it7 = it7;
                                        str13 = str6;
                                        str14 = str7;
                                    }
                                    while (r3.hasNext()) {
                                        int iIntValue6 = num4.intValue();
                                        if (this.zzc.contains(num4)) {
                                            this.zzx.zzat().zzk().zzb("Skipping failed audience ID", num4);
                                            break;
                                            break;
                                        }
                                        it8 = ((List) mapEmptyMap2.get(num4)).iterator();
                                        zZzd2 = true;
                                        while (true) {
                                            if (it8.hasNext()) {
                                                zzcfVar = (com.google.android.gms.internal.measurement.zzcf) it8.next();
                                                if (Log.isLoggable(this.zzx.zzat().zzn(), 2)) {
                                                    zzeg zzegVarZzk3 = this.zzx.zzat().zzk();
                                                    if (zzcfVar.zza()) {
                                                        numValueOf4 = Integer.valueOf(zzcfVar.zzb());
                                                    } else {
                                                        numValueOf4 = null;
                                                    }
                                                    zzegVarZzk3.zzd("Evaluating filter. audience, filter, property", num4, numValueOf4, this.zzx.zzm().zze(zzcfVar.zzc()));
                                                    this.zzx.zzat().zzk().zzb("Filter definition", this.zza.zzn().zzj(zzcfVar));
                                                }
                                                if (zzcfVar.zza()) {
                                                }
                                                zzeg zzegVarZze3 = this.zzx.zzat().zze();
                                                Object objZzl3 = zzei.zzl(this.zzb);
                                                if (zzcfVar.zza()) {
                                                    numValueOf3 = Integer.valueOf(zzcfVar.zzb());
                                                } else {
                                                    numValueOf3 = null;
                                                }
                                                zzegVarZze3.zzc("Invalid property filter ID. appId, id", objZzl3, String.valueOf(numValueOf3));
                                                this.zzc.add(num4);
                                                mapEmptyMap2 = mapEmptyMap2;
                                            } else {
                                                mapEmptyMap2 = mapEmptyMap2;
                                            }
                                            if (!zZzd2) {
                                                this.zzc.add(num4);
                                            }
                                            mapEmptyMap2 = mapEmptyMap2;
                                            zzc(num4).zza(zzxVar);
                                            mapEmptyMap2 = mapEmptyMap2;
                                        }
                                    }
                                    it7 = it7;
                                    str7 = str14;
                                    str6 = str13;
                                }
                            }
                            str16 = str6;
                            arrayList4 = new ArrayList();
                            Set<Integer> setKeySet3 = this.zzd.keySet();
                            setKeySet3.removeAll(this.zzc);
                            while (r2.hasNext()) {
                                int iIntValue7 = num5.intValue();
                                zzt zztVar3 = this.zzd.get(num5);
                                Preconditions.checkNotNull(zztVar3);
                                com.google.android.gms.internal.measurement.zzcx zzcxVarZzb3 = zztVar3.zzb(iIntValue7);
                                arrayList4.add(zzcxVarZzb3);
                                zzaiVarZzi4 = this.zza.zzi();
                                str17 = this.zzb;
                                com.google.android.gms.internal.measurement.zzdq zzdqVarZzc3 = zzcxVarZzb3.zzc();
                                zzaiVarZzi4.zzX();
                                zzaiVarZzi4.zzg();
                                Preconditions.checkNotEmpty(str17);
                                Preconditions.checkNotNull(zzdqVarZzc3);
                                byte[] bArrZzbp3 = zzdqVarZzc3.zzbp();
                                contentValues = new ContentValues();
                                contentValues.put("app_id", str17);
                                contentValues.put(str16, num5);
                                String str217 = str12;
                                contentValues.put(str217, bArrZzbp3);
                                if (zzaiVarZzi4.zze().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                    zzaiVarZzi4.zzx.zzat().zzb().zzb("Failed to insert filter results (got -1). appId", zzei.zzl(str17));
                                }
                                str12 = str217;
                            }
                            return arrayList4;
                        } catch (Throwable th7) {
                            th = th7;
                            cursor = cursorQuery;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                } catch (SQLiteException e22) {
                    e = e22;
                    cursorQuery4 = null;
                } catch (Throwable th8) {
                    th = th8;
                    r5 = 0;
                    if (r5 != 0) {
                        r5.close();
                    }
                    throw th;
                }
            } catch (Throwable th9) {
                th = th9;
                if (r5 != 0) {
                    r5.close();
                }
                throw th;
            }
        } else {
            map = mapEmptyMap3;
        }
        zzai zzaiVarZzi10 = this.zza.zzi();
        String str218 = this.zzb;
        zzaiVarZzi10.zzX();
        zzaiVarZzi10.zzg();
        Preconditions.checkNotEmpty(str218);
        try {
            cursorQuery = zzaiVarZzi10.zze().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str218}, null, null, null);
            try {
                if (cursorQuery.moveToFirst()) {
                    Map mapEmptyMap7 = Collections.emptyMap();
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    map2 = mapEmptyMap7;
                    str2 = "audience_id";
                    str22 = "data";
                } else {
                    arrayMap9 = new ArrayMap();
                    while (true) {
                        i4 = cursorQuery.getInt(0);
                        arrayMap9.put(Integer.valueOf(i4), ((com.google.android.gms.internal.measurement.zzdp) zzkf.zzt(com.google.android.gms.internal.measurement.zzdq.zzk(), cursorQuery.getBlob(1))).zzaA());
                        str2 = str23;
                        if (!cursorQuery.moveToNext()) {
                            break;
                            break;
                        }
                        arrayMap9 = arrayMap9;
                        str23 = str2;
                        str22 = str22;
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    map2 = arrayMap9;
                }
            } catch (SQLiteException e23) {
                e = e23;
                str2 = "audience_id";
            }
        } catch (SQLiteException e24) {
            e = e24;
            str2 = "audience_id";
            str22 = "data";
            cursorQuery = null;
        } catch (Throwable th10) {
            th = th10;
            cursor = null;
        }
        if (!map2.isEmpty()) {
            HashSet<Integer> hashSet3 = new HashSet(map2.keySet());
            if (z) {
                str4 = this.zzb;
                Preconditions.checkNotEmpty(str4);
                Preconditions.checkNotNull(map2);
                arrayMap2 = new ArrayMap();
                if (!map2.isEmpty()) {
                    zzai zzaiVarZzi11 = this.zza.zzi();
                    zzaiVarZzi11.zzX();
                    zzaiVarZzi11.zzg();
                    Preconditions.checkNotEmpty(str4);
                    arrayMap3 = new ArrayMap();
                    Zze = zzaiVarZzi11.zze();
                    cursorRawQuery = Zze.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str4, str4});
                    if (cursorRawQuery.moveToFirst()) {
                        do {
                            numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                            arrayList = (List) arrayMap3.get(numValueOf);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                arrayMap3.put(numValueOf, arrayList);
                            }
                            arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                        } while (cursorRawQuery.moveToNext());
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    } else {
                        arrayMap3 = Collections.emptyMap();
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    }
                    it2 = map2.keySet().iterator();
                    while (it2.hasNext()) {
                        num = (Integer) it2.next();
                        num.intValue();
                        zzdqVar2 = (com.google.android.gms.internal.measurement.zzdq) map2.get(num);
                        list4 = (List) arrayMap3.get(num);
                        if (list4 != null || list4.isEmpty()) {
                            map4 = arrayMap3;
                            arrayMap2.put(num, zzdqVar2);
                            arrayMap3 = map4;
                            it2 = it2;
                        } else {
                            map4 = arrayMap3;
                            List<Long> listZzo = this.zza.zzn().zzo(zzdqVar2.zzc(), list4);
                            if (listZzo.isEmpty()) {
                                arrayMap3 = map4;
                            } else {
                                com.google.android.gms.internal.measurement.zzdp zzdpVarZzbu = zzdqVar2.zzbu();
                                zzdpVarZzbu.zzd();
                                zzdpVarZzbu.zzc(listZzo);
                                List<Long> listZzo2 = this.zza.zzn().zzo(zzdqVar2.zza(), list4);
                                zzdpVarZzbu.zzb();
                                zzdpVarZzbu.zza(listZzo2);
                                for (int i6 = 0; i6 < zzdqVar2.zzf(); i6++) {
                                    if (list4.contains(Integer.valueOf(zzdqVar2.zzg(i6).zzb()))) {
                                        zzdpVarZzbu.zzf(i6);
                                    }
                                }
                                for (int i7 = 0; i7 < zzdqVar2.zzi(); i7++) {
                                    if (list4.contains(Integer.valueOf(zzdqVar2.zzj(i7).zzb()))) {
                                        zzdpVarZzbu.zzh(i7);
                                    }
                                }
                                arrayMap2.put(num, zzdpVarZzbu.zzaA());
                                arrayMap3 = map4;
                                it2 = it2;
                            }
                        }
                    }
                }
                map3 = arrayMap2;
            } else {
                map3 = map2;
            }
            while (r16.hasNext()) {
                num3.intValue();
                zzdqVar = (com.google.android.gms.internal.measurement.zzdq) map3.get(num3);
                bitSet = new BitSet();
                bitSet2 = new BitSet();
                arrayMap = new ArrayMap();
                if (zzdqVar != null && zzdqVar.zzf() != 0) {
                    while (r2.hasNext()) {
                        if (zzczVar.zza()) {
                            Map map12 = map3;
                            Integer numValueOf10 = Integer.valueOf(zzczVar.zzb());
                            if (zzczVar.zzc()) {
                                lValueOf = Long.valueOf(zzczVar.zzd());
                            } else {
                                lValueOf = null;
                            }
                            arrayMap.put(numValueOf10, lValueOf);
                            map3 = map12;
                        }
                    }
                }
                Map map13 = map3;
                ArrayMap arrayMap14 = new ArrayMap();
                if (zzdqVar != null && zzdqVar.zzi() != 0) {
                    it = zzdqVar.zzh().iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        if (!next.zza() && next.zzd() > 0) {
                            arrayMap14.put(Integer.valueOf(next.zzb()), Long.valueOf(next.zze(next.zzd() - 1)));
                            it = it;
                            str21 = str21;
                        }
                    }
                }
                String str219 = str21;
                if (zzdqVar != null) {
                    i3 = 0;
                    while (i3 < zzdqVar.zzb() * 64) {
                        if (zzkf.zzm(zzdqVar.zza(), i3)) {
                            str3 = str20;
                            this.zzx.zzat().zzk().zzc("Filter already evaluated. audience ID, filter ID", num3, Integer.valueOf(i3));
                            bitSet2.set(i3);
                            if (zzkf.zzm(zzdqVar.zzc(), i3)) {
                                bitSet.set(i3);
                            }
                            i3++;
                            str20 = str3;
                        } else {
                            str3 = str20;
                        }
                        arrayMap.remove(Integer.valueOf(i3));
                        i3++;
                        str20 = str3;
                    }
                }
                String str2110 = str20;
                com.google.android.gms.internal.measurement.zzdq zzdqVar6 = (com.google.android.gms.internal.measurement.zzdq) map2.get(num3);
                if (!zZzn2 && zZzn && (list3 = (List) map.get(num3)) != null && this.zzf != null && this.zze != null) {
                    for (com.google.android.gms.internal.measurement.zzbw zzbwVar7 : list3) {
                        int iZzb = zzbwVar7.zzb();
                        long jLongValue = this.zzf.longValue() / 1000;
                        if (zzbwVar7.zzj()) {
                            jLongValue = this.zze.longValue() / 1000;
                        }
                        Integer numValueOf11 = Integer.valueOf(iZzb);
                        if (arrayMap.containsKey(numValueOf11)) {
                            arrayMap.put(numValueOf11, Long.valueOf(jLongValue));
                        }
                        if (arrayMap14.containsKey(numValueOf11)) {
                            arrayMap14.put(numValueOf11, Long.valueOf(jLongValue));
                        }
                    }
                }
                this.zzd.put(num3, new zzt(this, this.zzb, zzdqVar6, bitSet, bitSet2, arrayMap, arrayMap14, null));
                map2 = map2;
                str21 = str219;
                map = map;
                map3 = map13;
                str2 = str2;
                str20 = str2110;
            }
        }
        String str2111 = str21;
        str5 = str20;
        str6 = str2;
        str7 = str22;
        zzsVar = null;
        if (!list.isEmpty()) {
            zzuVar = new zzu(this, zzsVar);
            arrayMap4 = new ArrayMap();
            it3 = list.iterator();
            while (it3.hasNext()) {
                next2 = it3.next();
                zzdbVarZza = zzuVar.zza(this.zzb, next2);
                if (zzdbVarZza != null) {
                    zzaiVarZzi = this.zza.zzi();
                    str8 = this.zzb;
                    strZzd = zzdbVarZza.zzd();
                    zzaoVarZzf = zzaiVarZzi.zzf(str8, next2.zzd());
                    if (zzaoVarZzf == null) {
                        zzaiVarZzi.zzx.zzat().zze().zzc("Event aggregate wasn't created during raw event logging. appId, event", zzei.zzl(str8), zzaiVarZzi.zzx.zzm().zzc(strZzd));
                        zzaoVar = new zzao(str8, next2.zzd(), 1L, 1L, 1L, next2.zzf(), 0L, null, null, null, null);
                    } else {
                        zzaoVar = new zzao(zzaoVarZzf.zza, zzaoVarZzf.zzb, zzaoVarZzf.zzc + 1, zzaoVarZzf.zzd + 1, zzaoVarZzf.zze + 1, zzaoVarZzf.zzf, zzaoVarZzf.zzg, zzaoVarZzf.zzh, zzaoVarZzf.zzi, zzaoVarZzf.zzj, zzaoVarZzf.zzk);
                    }
                    this.zza.zzi().zzh(zzaoVar);
                    j = zzaoVar.zzc;
                    strZzd2 = zzdbVarZza.zzd();
                    mapEmptyMap = (Map) arrayMap4.get(strZzd2);
                    if (mapEmptyMap == null) {
                        zzaiVarZzi2 = this.zza.zzi();
                        str11 = this.zzb;
                        zzaiVarZzi2.zzX();
                        zzaiVarZzi2.zzg();
                        Preconditions.checkNotEmpty(str11);
                        Preconditions.checkNotEmpty(strZzd2);
                        arrayMap6 = new ArrayMap();
                        str6 = str6;
                        str7 = str7;
                        str9 = str18;
                        cursorQuery2 = zzaiVarZzi2.zze().query("event_filters", new String[]{str6, str7}, "app_id=? AND event_name=?", new String[]{str11, strZzd2}, null, null, null);
                        if (cursorQuery2.moveToFirst()) {
                            str7 = str7;
                            while (true) {
                                com.google.android.gms.internal.measurement.zzbw zzbwVarZzaA5 = ((com.google.android.gms.internal.measurement.zzbv) zzkf.zzt(com.google.android.gms.internal.measurement.zzbw.zzn(), cursorQuery2.getBlob(1))).zzaA();
                                numValueOf2 = Integer.valueOf(cursorQuery2.getInt(0));
                                list5 = (List) arrayMap6.get(numValueOf2);
                                if (list5 == null) {
                                    str6 = str6;
                                    arrayList2 = new ArrayList();
                                    arrayMap6.put(numValueOf2, arrayList2);
                                } else {
                                    str6 = str6;
                                    arrayList2 = list5;
                                }
                                arrayList2.add(zzbwVarZzaA5);
                                str10 = str5;
                                if (!cursorQuery2.moveToNext()) {
                                    break;
                                    break;
                                }
                                str5 = str10;
                                arrayMap6 = arrayMap6;
                                str6 = str6;
                            }
                            if (cursorQuery2 != null) {
                                cursorQuery2.close();
                            }
                            mapEmptyMap = arrayMap6;
                        } else {
                            str7 = str7;
                            str6 = str6;
                            str10 = str5;
                            mapEmptyMap = Collections.emptyMap();
                            if (cursorQuery2 != null) {
                                cursorQuery2.close();
                            }
                        }
                        arrayMap4.put(strZzd2, mapEmptyMap);
                    } else {
                        str9 = str18;
                        str10 = str5;
                    }
                    it4 = mapEmptyMap.keySet().iterator();
                    while (it4.hasNext()) {
                        num2 = (Integer) it4.next();
                        iIntValue = num2.intValue();
                        if (this.zzc.contains(num2)) {
                            this.zzx.zzat().zzk().zzb("Skipping failed audience ID", num2);
                        } else {
                            it5 = ((List) mapEmptyMap.get(num2)).iterator();
                            zZzd = true;
                            while (true) {
                                if (!it5.hasNext()) {
                                    map5 = mapEmptyMap;
                                    it6 = it4;
                                    arrayMap5 = arrayMap4;
                                    break;
                                }
                                com.google.android.gms.internal.measurement.zzbw zzbwVar8 = (com.google.android.gms.internal.measurement.zzbw) it5.next();
                                map5 = mapEmptyMap;
                                zzvVar = new zzv(this, this.zzb, iIntValue, zzbwVar8);
                                it6 = it4;
                                arrayMap5 = arrayMap4;
                                zZzd = zzvVar.zzd(this.zze, this.zzf, zzdbVarZza, j, zzaoVar, zzd(iIntValue, zzbwVar8.zzb()));
                                if (!zZzd) {
                                    this.zzc.add(num2);
                                    break;
                                }
                                zzc(num2).zza(zzvVar);
                                mapEmptyMap = map5;
                                it4 = it6;
                                arrayMap4 = arrayMap5;
                            }
                            if (!zZzd) {
                                this.zzc.add(num2);
                            }
                            mapEmptyMap = map5;
                            it4 = it6;
                            arrayMap4 = arrayMap5;
                        }
                    }
                    it3 = it3;
                    str5 = str10;
                    zzuVar = zzuVar;
                    str18 = str9;
                }
            }
        }
        str12 = str18;
        if (!list2.isEmpty()) {
            arrayMap7 = new ArrayMap();
            it7 = list2.iterator();
            while (it7.hasNext()) {
                com.google.android.gms.internal.measurement.zzdu next6 = it7.next();
                strZzc = next6.zzc();
                mapEmptyMap2 = (Map) arrayMap7.get(strZzc);
                if (mapEmptyMap2 == null) {
                    zzaiVarZzi3 = this.zza.zzi();
                    str15 = this.zzb;
                    zzaiVarZzi3.zzX();
                    zzaiVarZzi3.zzg();
                    Preconditions.checkNotEmpty(str15);
                    Preconditions.checkNotEmpty(strZzc);
                    arrayMap8 = new ArrayMap();
                    str13 = str6;
                    str14 = str7;
                    cursorQuery3 = zzaiVarZzi3.zze().query("property_filters", new String[]{str13, str14}, "app_id=? AND property_name=?", new String[]{str15, strZzc}, null, null, null);
                    if (cursorQuery3.moveToFirst()) {
                        while (true) {
                            com.google.android.gms.internal.measurement.zzcf zzcfVarZzaA4 = ((com.google.android.gms.internal.measurement.zzce) zzkf.zzt(com.google.android.gms.internal.measurement.zzcf.zzi(), cursorQuery3.getBlob(1))).zzaA();
                            numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                            list6 = (List) arrayMap8.get(numValueOf5);
                            if (list6 == null) {
                                arrayList3 = new ArrayList();
                                arrayMap8.put(numValueOf5, arrayList3);
                            } else {
                                arrayList3 = list6;
                            }
                            arrayList3.add(zzcfVarZzaA4);
                            if (!cursorQuery3.moveToNext()) {
                                break;
                                break;
                            }
                            it7 = it7;
                        }
                        if (cursorQuery3 != null) {
                            cursorQuery3.close();
                        }
                        mapEmptyMap2 = arrayMap8;
                    } else {
                        it7 = it7;
                        mapEmptyMap2 = Collections.emptyMap();
                        if (cursorQuery3 != null) {
                            cursorQuery3.close();
                        }
                    }
                    arrayMap7.put(strZzc, mapEmptyMap2);
                } else {
                    it7 = it7;
                    str13 = str6;
                    str14 = str7;
                }
                while (r3.hasNext()) {
                    int iIntValue8 = num4.intValue();
                    if (this.zzc.contains(num4)) {
                        this.zzx.zzat().zzk().zzb("Skipping failed audience ID", num4);
                        break;
                        break;
                    }
                    it8 = ((List) mapEmptyMap2.get(num4)).iterator();
                    zZzd2 = true;
                    while (true) {
                        if (it8.hasNext()) {
                            zzcfVar = (com.google.android.gms.internal.measurement.zzcf) it8.next();
                            if (Log.isLoggable(this.zzx.zzat().zzn(), 2)) {
                                zzeg zzegVarZzk4 = this.zzx.zzat().zzk();
                                if (zzcfVar.zza()) {
                                    numValueOf4 = Integer.valueOf(zzcfVar.zzb());
                                } else {
                                    numValueOf4 = null;
                                }
                                zzegVarZzk4.zzd("Evaluating filter. audience, filter, property", num4, numValueOf4, this.zzx.zzm().zze(zzcfVar.zzc()));
                                this.zzx.zzat().zzk().zzb("Filter definition", this.zza.zzn().zzj(zzcfVar));
                            }
                            if (zzcfVar.zza() || zzcfVar.zzb() > 256) {
                                zzeg zzegVarZze4 = this.zzx.zzat().zze();
                                Object objZzl4 = zzei.zzl(this.zzb);
                                if (zzcfVar.zza()) {
                                    numValueOf3 = Integer.valueOf(zzcfVar.zzb());
                                } else {
                                    numValueOf3 = null;
                                }
                                zzegVarZze4.zzc("Invalid property filter ID. appId, id", objZzl4, String.valueOf(numValueOf3));
                                this.zzc.add(num4);
                                mapEmptyMap2 = mapEmptyMap2;
                            } else {
                                zzxVar = new zzx(this, this.zzb, iIntValue8, zzcfVar);
                                zZzd2 = zzxVar.zzd(this.zze, this.zzf, next6, zzd(iIntValue8, zzcfVar.zzb()));
                                if (zZzd2) {
                                    zzc(num4).zza(zzxVar);
                                    mapEmptyMap2 = mapEmptyMap2;
                                } else {
                                    this.zzc.add(num4);
                                }
                            }
                        } else {
                            mapEmptyMap2 = mapEmptyMap2;
                        }
                        if (!zZzd2) {
                            this.zzc.add(num4);
                        }
                        mapEmptyMap2 = mapEmptyMap2;
                    }
                }
                it7 = it7;
                str7 = str14;
                str6 = str13;
            }
        }
        str16 = str6;
        arrayList4 = new ArrayList();
        Set<Integer> setKeySet4 = this.zzd.keySet();
        setKeySet4.removeAll(this.zzc);
        while (r2.hasNext()) {
            int iIntValue9 = num5.intValue();
            zzt zztVar4 = this.zzd.get(num5);
            Preconditions.checkNotNull(zztVar4);
            com.google.android.gms.internal.measurement.zzcx zzcxVarZzb4 = zztVar4.zzb(iIntValue9);
            arrayList4.add(zzcxVarZzb4);
            zzaiVarZzi4 = this.zza.zzi();
            str17 = this.zzb;
            com.google.android.gms.internal.measurement.zzdq zzdqVarZzc4 = zzcxVarZzb4.zzc();
            zzaiVarZzi4.zzX();
            zzaiVarZzi4.zzg();
            Preconditions.checkNotEmpty(str17);
            Preconditions.checkNotNull(zzdqVarZzc4);
            byte[] bArrZzbp4 = zzdqVarZzc4.zzbp();
            contentValues = new ContentValues();
            contentValues.put("app_id", str17);
            contentValues.put(str16, num5);
            String str2112 = str12;
            contentValues.put(str2112, bArrZzbp4);
            if (zzaiVarZzi4.zze().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                zzaiVarZzi4.zzx.zzat().zzb().zzb("Failed to insert filter results (got -1). appId", zzei.zzl(str17));
            }
            str12 = str2112;
        }
        return arrayList4;
    }
}
