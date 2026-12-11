package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.collection.ArrayMap;
import androidx.work.WorkRequest;
import com.adjust.sdk.AdjustConfig;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzlc;
import com.google.android.gms.internal.measurement.zzlu;
import com.google.android.gms.internal.measurement.zzmg;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.hz.common.Utilities;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.zip.GZIPInputStream;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzkd implements zzgg {
    private static volatile zzkd zzb;
    long zza;
    private final zzfc zzc;
    private final zzeo zzd;
    private zzai zze;
    private zzeq zzf;
    private zzjt zzg;
    private zzy zzh;
    private final zzkf zzi;
    private zzhs zzj;
    private zzjc zzk;
    private final zzfl zzl;
    private boolean zzn;
    private List<Runnable> zzo;
    private int zzp;
    private int zzq;
    private boolean zzr;
    private boolean zzs;
    private boolean zzt;
    private FileLock zzu;
    private FileChannel zzv;
    private List<Long> zzw;
    private List<Long> zzx;
    private long zzy;
    private final Map<String, zzaf> zzz;
    private boolean zzm = false;
    private final zzkj zzA = new zzkb(this);

    zzkd(zzke zzkeVar, zzfl zzflVar) {
        Preconditions.checkNotNull(zzkeVar);
        zzfl zzflVarZzC = zzfl.zzC(zzkeVar.zza, null, null);
        this.zzl = zzflVarZzC;
        this.zzy = -1L;
        zzkf zzkfVar = new zzkf(this);
        zzkfVar.zzY();
        this.zzi = zzkfVar;
        zzeo zzeoVar = new zzeo(this);
        zzeoVar.zzY();
        this.zzd = zzeoVar;
        zzfc zzfcVar = new zzfc(this);
        zzfcVar.zzY();
        this.zzc = zzfcVar;
        this.zzz = new HashMap();
        zzflVarZzC.zzau().zzh(new zzjw(this, zzkeVar));
    }

    public static zzkd zza(Context context) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (zzb == null) {
            synchronized (zzkd.class) {
                if (zzb == null) {
                    zzb = new zzkd(new zzke(context), null);
                }
            }
        }
        return zzb;
    }

    static /* synthetic */ void zzaa(zzkd zzkdVar, zzke zzkeVar) {
        zzkdVar.zzl.zzau().zzg();
        zzai zzaiVar = new zzai(zzkdVar);
        zzaiVar.zzY();
        zzkdVar.zze = zzaiVar;
        zzkdVar.zzl.zzc().zza(zzkdVar.zzc);
        zzjc zzjcVar = new zzjc(zzkdVar);
        zzjcVar.zzY();
        zzkdVar.zzk = zzjcVar;
        zzy zzyVar = new zzy(zzkdVar);
        zzyVar.zzY();
        zzkdVar.zzh = zzyVar;
        zzhs zzhsVar = new zzhs(zzkdVar);
        zzhsVar.zzY();
        zzkdVar.zzj = zzhsVar;
        zzjt zzjtVar = new zzjt(zzkdVar);
        zzjtVar.zzY();
        zzkdVar.zzg = zzjtVar;
        zzkdVar.zzf = new zzeq(zzkdVar);
        if (zzkdVar.zzp != zzkdVar.zzq) {
            zzkdVar.zzl.zzat().zzb().zzc("Not all upload components initialized", Integer.valueOf(zzkdVar.zzp), Integer.valueOf(zzkdVar.zzq));
        }
        zzkdVar.zzm = true;
    }

    static final void zzac(com.google.android.gms.internal.measurement.zzda zzdaVar, int i, String str) {
        List<com.google.android.gms.internal.measurement.zzdf> listZza = zzdaVar.zza();
        for (int i2 = 0; i2 < listZza.size(); i2++) {
            if ("_err".equals(listZza.get(i2).zzb())) {
                return;
            }
        }
        com.google.android.gms.internal.measurement.zzde zzdeVarZzn = com.google.android.gms.internal.measurement.zzdf.zzn();
        zzdeVarZzn.zza("_err");
        long j = i;
        Long.valueOf(j).getClass();
        zzdeVarZzn.zzd(j);
        com.google.android.gms.internal.measurement.zzdf zzdfVarZzaA = zzdeVarZzn.zzaA();
        com.google.android.gms.internal.measurement.zzde zzdeVarZzn2 = com.google.android.gms.internal.measurement.zzdf.zzn();
        zzdeVarZzn2.zza("_ev");
        zzdeVarZzn2.zzb(str);
        com.google.android.gms.internal.measurement.zzdf zzdfVarZzaA2 = zzdeVarZzn2.zzaA();
        zzdaVar.zzf(zzdfVarZzaA);
        zzdaVar.zzf(zzdfVarZzaA2);
    }

    static final void zzad(com.google.android.gms.internal.measurement.zzda zzdaVar, String str) {
        List<com.google.android.gms.internal.measurement.zzdf> listZza = zzdaVar.zza();
        for (int i = 0; i < listZza.size(); i++) {
            if (str.equals(listZza.get(i).zzb())) {
                zzdaVar.zzj(i);
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x039e A[Catch: all -> 0x0e60, TryCatch #0 {all -> 0x0e60, blocks: (B:3:0x000f, B:5:0x0026, B:8:0x002e, B:9:0x0058, B:12:0x006a, B:15:0x0090, B:17:0x00c7, B:20:0x00d8, B:22:0x00e2, B:213:0x069e, B:24:0x010c, B:26:0x011a, B:29:0x013e, B:31:0x0144, B:33:0x0156, B:35:0x0164, B:37:0x0174, B:38:0x0183, B:39:0x0188, B:42:0x01a0, B:112:0x03d1, B:113:0x03dd, B:116:0x03e8, B:122:0x040b, B:119:0x03fa, B:144:0x048e, B:146:0x049a, B:149:0x04ab, B:151:0x04bc, B:153:0x04c8, B:202:0x062e, B:204:0x0638, B:206:0x063e, B:207:0x0658, B:209:0x0669, B:210:0x0683, B:212:0x068c, B:159:0x04f7, B:161:0x0506, B:164:0x0519, B:166:0x052b, B:168:0x0537, B:175:0x055b, B:177:0x0573, B:179:0x057f, B:182:0x0590, B:184:0x05a3, B:186:0x05e6, B:188:0x05ed, B:190:0x05f3, B:192:0x05fb, B:194:0x0602, B:196:0x0608, B:198:0x0612, B:199:0x0622, B:126:0x0413, B:128:0x041f, B:130:0x042b, B:142:0x0472, B:134:0x044a, B:137:0x045c, B:139:0x0462, B:141:0x046c, B:67:0x01fe, B:70:0x0208, B:72:0x0216, B:77:0x0261, B:73:0x0234, B:75:0x0245, B:81:0x0272, B:84:0x02a3, B:85:0x02cf, B:87:0x0305, B:89:0x030b, B:92:0x0317, B:94:0x034c, B:95:0x0369, B:97:0x036f, B:99:0x037d, B:103:0x0390, B:100:0x0385, B:106:0x0397, B:109:0x039e, B:110:0x03b6, B:218:0x06b9, B:220:0x06c7, B:222:0x06d0, B:233:0x0702, B:223:0x06d8, B:225:0x06e1, B:227:0x06e7, B:230:0x06f3, B:232:0x06fd, B:235:0x0707, B:236:0x0713, B:239:0x071b, B:241:0x072d, B:242:0x0738, B:244:0x0740, B:248:0x0767, B:250:0x078a, B:252:0x079a, B:254:0x07a0, B:256:0x07ac, B:257:0x07dd, B:259:0x07e3, B:261:0x07f1, B:262:0x07f5, B:263:0x07f8, B:264:0x07fb, B:265:0x0809, B:267:0x080f, B:269:0x081f, B:270:0x0826, B:272:0x0832, B:273:0x0839, B:274:0x083c, B:282:0x08ae, B:284:0x08c7, B:285:0x08d8, B:287:0x08dc, B:289:0x08e8, B:290:0x08f0, B:292:0x08f4, B:294:0x08fa, B:295:0x0908, B:296:0x0911, B:301:0x0935, B:309:0x0975, B:310:0x097d, B:312:0x0983, B:314:0x0995, B:321:0x09bd, B:305:0x093c, B:245:0x0745, B:247:0x074b), top: B:459:0x000f, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x03b6 A[Catch: all -> 0x0e60, TryCatch #0 {all -> 0x0e60, blocks: (B:3:0x000f, B:5:0x0026, B:8:0x002e, B:9:0x0058, B:12:0x006a, B:15:0x0090, B:17:0x00c7, B:20:0x00d8, B:22:0x00e2, B:213:0x069e, B:24:0x010c, B:26:0x011a, B:29:0x013e, B:31:0x0144, B:33:0x0156, B:35:0x0164, B:37:0x0174, B:38:0x0183, B:39:0x0188, B:42:0x01a0, B:112:0x03d1, B:113:0x03dd, B:116:0x03e8, B:122:0x040b, B:119:0x03fa, B:144:0x048e, B:146:0x049a, B:149:0x04ab, B:151:0x04bc, B:153:0x04c8, B:202:0x062e, B:204:0x0638, B:206:0x063e, B:207:0x0658, B:209:0x0669, B:210:0x0683, B:212:0x068c, B:159:0x04f7, B:161:0x0506, B:164:0x0519, B:166:0x052b, B:168:0x0537, B:175:0x055b, B:177:0x0573, B:179:0x057f, B:182:0x0590, B:184:0x05a3, B:186:0x05e6, B:188:0x05ed, B:190:0x05f3, B:192:0x05fb, B:194:0x0602, B:196:0x0608, B:198:0x0612, B:199:0x0622, B:126:0x0413, B:128:0x041f, B:130:0x042b, B:142:0x0472, B:134:0x044a, B:137:0x045c, B:139:0x0462, B:141:0x046c, B:67:0x01fe, B:70:0x0208, B:72:0x0216, B:77:0x0261, B:73:0x0234, B:75:0x0245, B:81:0x0272, B:84:0x02a3, B:85:0x02cf, B:87:0x0305, B:89:0x030b, B:92:0x0317, B:94:0x034c, B:95:0x0369, B:97:0x036f, B:99:0x037d, B:103:0x0390, B:100:0x0385, B:106:0x0397, B:109:0x039e, B:110:0x03b6, B:218:0x06b9, B:220:0x06c7, B:222:0x06d0, B:233:0x0702, B:223:0x06d8, B:225:0x06e1, B:227:0x06e7, B:230:0x06f3, B:232:0x06fd, B:235:0x0707, B:236:0x0713, B:239:0x071b, B:241:0x072d, B:242:0x0738, B:244:0x0740, B:248:0x0767, B:250:0x078a, B:252:0x079a, B:254:0x07a0, B:256:0x07ac, B:257:0x07dd, B:259:0x07e3, B:261:0x07f1, B:262:0x07f5, B:263:0x07f8, B:264:0x07fb, B:265:0x0809, B:267:0x080f, B:269:0x081f, B:270:0x0826, B:272:0x0832, B:273:0x0839, B:274:0x083c, B:282:0x08ae, B:284:0x08c7, B:285:0x08d8, B:287:0x08dc, B:289:0x08e8, B:290:0x08f0, B:292:0x08f4, B:294:0x08fa, B:295:0x0908, B:296:0x0911, B:301:0x0935, B:309:0x0975, B:310:0x097d, B:312:0x0983, B:314:0x0995, B:321:0x09bd, B:305:0x093c, B:245:0x0745, B:247:0x074b), top: B:459:0x000f, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x03d1 A[Catch: all -> 0x0e60, TryCatch #0 {all -> 0x0e60, blocks: (B:3:0x000f, B:5:0x0026, B:8:0x002e, B:9:0x0058, B:12:0x006a, B:15:0x0090, B:17:0x00c7, B:20:0x00d8, B:22:0x00e2, B:213:0x069e, B:24:0x010c, B:26:0x011a, B:29:0x013e, B:31:0x0144, B:33:0x0156, B:35:0x0164, B:37:0x0174, B:38:0x0183, B:39:0x0188, B:42:0x01a0, B:112:0x03d1, B:113:0x03dd, B:116:0x03e8, B:122:0x040b, B:119:0x03fa, B:144:0x048e, B:146:0x049a, B:149:0x04ab, B:151:0x04bc, B:153:0x04c8, B:202:0x062e, B:204:0x0638, B:206:0x063e, B:207:0x0658, B:209:0x0669, B:210:0x0683, B:212:0x068c, B:159:0x04f7, B:161:0x0506, B:164:0x0519, B:166:0x052b, B:168:0x0537, B:175:0x055b, B:177:0x0573, B:179:0x057f, B:182:0x0590, B:184:0x05a3, B:186:0x05e6, B:188:0x05ed, B:190:0x05f3, B:192:0x05fb, B:194:0x0602, B:196:0x0608, B:198:0x0612, B:199:0x0622, B:126:0x0413, B:128:0x041f, B:130:0x042b, B:142:0x0472, B:134:0x044a, B:137:0x045c, B:139:0x0462, B:141:0x046c, B:67:0x01fe, B:70:0x0208, B:72:0x0216, B:77:0x0261, B:73:0x0234, B:75:0x0245, B:81:0x0272, B:84:0x02a3, B:85:0x02cf, B:87:0x0305, B:89:0x030b, B:92:0x0317, B:94:0x034c, B:95:0x0369, B:97:0x036f, B:99:0x037d, B:103:0x0390, B:100:0x0385, B:106:0x0397, B:109:0x039e, B:110:0x03b6, B:218:0x06b9, B:220:0x06c7, B:222:0x06d0, B:233:0x0702, B:223:0x06d8, B:225:0x06e1, B:227:0x06e7, B:230:0x06f3, B:232:0x06fd, B:235:0x0707, B:236:0x0713, B:239:0x071b, B:241:0x072d, B:242:0x0738, B:244:0x0740, B:248:0x0767, B:250:0x078a, B:252:0x079a, B:254:0x07a0, B:256:0x07ac, B:257:0x07dd, B:259:0x07e3, B:261:0x07f1, B:262:0x07f5, B:263:0x07f8, B:264:0x07fb, B:265:0x0809, B:267:0x080f, B:269:0x081f, B:270:0x0826, B:272:0x0832, B:273:0x0839, B:274:0x083c, B:282:0x08ae, B:284:0x08c7, B:285:0x08d8, B:287:0x08dc, B:289:0x08e8, B:290:0x08f0, B:292:0x08f4, B:294:0x08fa, B:295:0x0908, B:296:0x0911, B:301:0x0935, B:309:0x0975, B:310:0x097d, B:312:0x0983, B:314:0x0995, B:321:0x09bd, B:305:0x093c, B:245:0x0745, B:247:0x074b), top: B:459:0x000f, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x03e8 A[Catch: all -> 0x0e60, TRY_ENTER, TryCatch #0 {all -> 0x0e60, blocks: (B:3:0x000f, B:5:0x0026, B:8:0x002e, B:9:0x0058, B:12:0x006a, B:15:0x0090, B:17:0x00c7, B:20:0x00d8, B:22:0x00e2, B:213:0x069e, B:24:0x010c, B:26:0x011a, B:29:0x013e, B:31:0x0144, B:33:0x0156, B:35:0x0164, B:37:0x0174, B:38:0x0183, B:39:0x0188, B:42:0x01a0, B:112:0x03d1, B:113:0x03dd, B:116:0x03e8, B:122:0x040b, B:119:0x03fa, B:144:0x048e, B:146:0x049a, B:149:0x04ab, B:151:0x04bc, B:153:0x04c8, B:202:0x062e, B:204:0x0638, B:206:0x063e, B:207:0x0658, B:209:0x0669, B:210:0x0683, B:212:0x068c, B:159:0x04f7, B:161:0x0506, B:164:0x0519, B:166:0x052b, B:168:0x0537, B:175:0x055b, B:177:0x0573, B:179:0x057f, B:182:0x0590, B:184:0x05a3, B:186:0x05e6, B:188:0x05ed, B:190:0x05f3, B:192:0x05fb, B:194:0x0602, B:196:0x0608, B:198:0x0612, B:199:0x0622, B:126:0x0413, B:128:0x041f, B:130:0x042b, B:142:0x0472, B:134:0x044a, B:137:0x045c, B:139:0x0462, B:141:0x046c, B:67:0x01fe, B:70:0x0208, B:72:0x0216, B:77:0x0261, B:73:0x0234, B:75:0x0245, B:81:0x0272, B:84:0x02a3, B:85:0x02cf, B:87:0x0305, B:89:0x030b, B:92:0x0317, B:94:0x034c, B:95:0x0369, B:97:0x036f, B:99:0x037d, B:103:0x0390, B:100:0x0385, B:106:0x0397, B:109:0x039e, B:110:0x03b6, B:218:0x06b9, B:220:0x06c7, B:222:0x06d0, B:233:0x0702, B:223:0x06d8, B:225:0x06e1, B:227:0x06e7, B:230:0x06f3, B:232:0x06fd, B:235:0x0707, B:236:0x0713, B:239:0x071b, B:241:0x072d, B:242:0x0738, B:244:0x0740, B:248:0x0767, B:250:0x078a, B:252:0x079a, B:254:0x07a0, B:256:0x07ac, B:257:0x07dd, B:259:0x07e3, B:261:0x07f1, B:262:0x07f5, B:263:0x07f8, B:264:0x07fb, B:265:0x0809, B:267:0x080f, B:269:0x081f, B:270:0x0826, B:272:0x0832, B:273:0x0839, B:274:0x083c, B:282:0x08ae, B:284:0x08c7, B:285:0x08d8, B:287:0x08dc, B:289:0x08e8, B:290:0x08f0, B:292:0x08f4, B:294:0x08fa, B:295:0x0908, B:296:0x0911, B:301:0x0935, B:309:0x0975, B:310:0x097d, B:312:0x0983, B:314:0x0995, B:321:0x09bd, B:305:0x093c, B:245:0x0745, B:247:0x074b), top: B:459:0x000f, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:119:0x03fa A[Catch: all -> 0x0e60, TryCatch #0 {all -> 0x0e60, blocks: (B:3:0x000f, B:5:0x0026, B:8:0x002e, B:9:0x0058, B:12:0x006a, B:15:0x0090, B:17:0x00c7, B:20:0x00d8, B:22:0x00e2, B:213:0x069e, B:24:0x010c, B:26:0x011a, B:29:0x013e, B:31:0x0144, B:33:0x0156, B:35:0x0164, B:37:0x0174, B:38:0x0183, B:39:0x0188, B:42:0x01a0, B:112:0x03d1, B:113:0x03dd, B:116:0x03e8, B:122:0x040b, B:119:0x03fa, B:144:0x048e, B:146:0x049a, B:149:0x04ab, B:151:0x04bc, B:153:0x04c8, B:202:0x062e, B:204:0x0638, B:206:0x063e, B:207:0x0658, B:209:0x0669, B:210:0x0683, B:212:0x068c, B:159:0x04f7, B:161:0x0506, B:164:0x0519, B:166:0x052b, B:168:0x0537, B:175:0x055b, B:177:0x0573, B:179:0x057f, B:182:0x0590, B:184:0x05a3, B:186:0x05e6, B:188:0x05ed, B:190:0x05f3, B:192:0x05fb, B:194:0x0602, B:196:0x0608, B:198:0x0612, B:199:0x0622, B:126:0x0413, B:128:0x041f, B:130:0x042b, B:142:0x0472, B:134:0x044a, B:137:0x045c, B:139:0x0462, B:141:0x046c, B:67:0x01fe, B:70:0x0208, B:72:0x0216, B:77:0x0261, B:73:0x0234, B:75:0x0245, B:81:0x0272, B:84:0x02a3, B:85:0x02cf, B:87:0x0305, B:89:0x030b, B:92:0x0317, B:94:0x034c, B:95:0x0369, B:97:0x036f, B:99:0x037d, B:103:0x0390, B:100:0x0385, B:106:0x0397, B:109:0x039e, B:110:0x03b6, B:218:0x06b9, B:220:0x06c7, B:222:0x06d0, B:233:0x0702, B:223:0x06d8, B:225:0x06e1, B:227:0x06e7, B:230:0x06f3, B:232:0x06fd, B:235:0x0707, B:236:0x0713, B:239:0x071b, B:241:0x072d, B:242:0x0738, B:244:0x0740, B:248:0x0767, B:250:0x078a, B:252:0x079a, B:254:0x07a0, B:256:0x07ac, B:257:0x07dd, B:259:0x07e3, B:261:0x07f1, B:262:0x07f5, B:263:0x07f8, B:264:0x07fb, B:265:0x0809, B:267:0x080f, B:269:0x081f, B:270:0x0826, B:272:0x0832, B:273:0x0839, B:274:0x083c, B:282:0x08ae, B:284:0x08c7, B:285:0x08d8, B:287:0x08dc, B:289:0x08e8, B:290:0x08f0, B:292:0x08f4, B:294:0x08fa, B:295:0x0908, B:296:0x0911, B:301:0x0935, B:309:0x0975, B:310:0x097d, B:312:0x0983, B:314:0x0995, B:321:0x09bd, B:305:0x093c, B:245:0x0745, B:247:0x074b), top: B:459:0x000f, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x040a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0411  */
    /* JADX WARN: Code duplicated, block: B:126:0x0413 A[Catch: all -> 0x0e60, TryCatch #0 {all -> 0x0e60, blocks: (B:3:0x000f, B:5:0x0026, B:8:0x002e, B:9:0x0058, B:12:0x006a, B:15:0x0090, B:17:0x00c7, B:20:0x00d8, B:22:0x00e2, B:213:0x069e, B:24:0x010c, B:26:0x011a, B:29:0x013e, B:31:0x0144, B:33:0x0156, B:35:0x0164, B:37:0x0174, B:38:0x0183, B:39:0x0188, B:42:0x01a0, B:112:0x03d1, B:113:0x03dd, B:116:0x03e8, B:122:0x040b, B:119:0x03fa, B:144:0x048e, B:146:0x049a, B:149:0x04ab, B:151:0x04bc, B:153:0x04c8, B:202:0x062e, B:204:0x0638, B:206:0x063e, B:207:0x0658, B:209:0x0669, B:210:0x0683, B:212:0x068c, B:159:0x04f7, B:161:0x0506, B:164:0x0519, B:166:0x052b, B:168:0x0537, B:175:0x055b, B:177:0x0573, B:179:0x057f, B:182:0x0590, B:184:0x05a3, B:186:0x05e6, B:188:0x05ed, B:190:0x05f3, B:192:0x05fb, B:194:0x0602, B:196:0x0608, B:198:0x0612, B:199:0x0622, B:126:0x0413, B:128:0x041f, B:130:0x042b, B:142:0x0472, B:134:0x044a, B:137:0x045c, B:139:0x0462, B:141:0x046c, B:67:0x01fe, B:70:0x0208, B:72:0x0216, B:77:0x0261, B:73:0x0234, B:75:0x0245, B:81:0x0272, B:84:0x02a3, B:85:0x02cf, B:87:0x0305, B:89:0x030b, B:92:0x0317, B:94:0x034c, B:95:0x0369, B:97:0x036f, B:99:0x037d, B:103:0x0390, B:100:0x0385, B:106:0x0397, B:109:0x039e, B:110:0x03b6, B:218:0x06b9, B:220:0x06c7, B:222:0x06d0, B:233:0x0702, B:223:0x06d8, B:225:0x06e1, B:227:0x06e7, B:230:0x06f3, B:232:0x06fd, B:235:0x0707, B:236:0x0713, B:239:0x071b, B:241:0x072d, B:242:0x0738, B:244:0x0740, B:248:0x0767, B:250:0x078a, B:252:0x079a, B:254:0x07a0, B:256:0x07ac, B:257:0x07dd, B:259:0x07e3, B:261:0x07f1, B:262:0x07f5, B:263:0x07f8, B:264:0x07fb, B:265:0x0809, B:267:0x080f, B:269:0x081f, B:270:0x0826, B:272:0x0832, B:273:0x0839, B:274:0x083c, B:282:0x08ae, B:284:0x08c7, B:285:0x08d8, B:287:0x08dc, B:289:0x08e8, B:290:0x08f0, B:292:0x08f4, B:294:0x08fa, B:295:0x0908, B:296:0x0911, B:301:0x0935, B:309:0x0975, B:310:0x097d, B:312:0x0983, B:314:0x0995, B:321:0x09bd, B:305:0x093c, B:245:0x0745, B:247:0x074b), top: B:459:0x000f, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0449  */
    /* JADX WARN: Code duplicated, block: B:134:0x044a A[Catch: all -> 0x0e60, TryCatch #0 {all -> 0x0e60, blocks: (B:3:0x000f, B:5:0x0026, B:8:0x002e, B:9:0x0058, B:12:0x006a, B:15:0x0090, B:17:0x00c7, B:20:0x00d8, B:22:0x00e2, B:213:0x069e, B:24:0x010c, B:26:0x011a, B:29:0x013e, B:31:0x0144, B:33:0x0156, B:35:0x0164, B:37:0x0174, B:38:0x0183, B:39:0x0188, B:42:0x01a0, B:112:0x03d1, B:113:0x03dd, B:116:0x03e8, B:122:0x040b, B:119:0x03fa, B:144:0x048e, B:146:0x049a, B:149:0x04ab, B:151:0x04bc, B:153:0x04c8, B:202:0x062e, B:204:0x0638, B:206:0x063e, B:207:0x0658, B:209:0x0669, B:210:0x0683, B:212:0x068c, B:159:0x04f7, B:161:0x0506, B:164:0x0519, B:166:0x052b, B:168:0x0537, B:175:0x055b, B:177:0x0573, B:179:0x057f, B:182:0x0590, B:184:0x05a3, B:186:0x05e6, B:188:0x05ed, B:190:0x05f3, B:192:0x05fb, B:194:0x0602, B:196:0x0608, B:198:0x0612, B:199:0x0622, B:126:0x0413, B:128:0x041f, B:130:0x042b, B:142:0x0472, B:134:0x044a, B:137:0x045c, B:139:0x0462, B:141:0x046c, B:67:0x01fe, B:70:0x0208, B:72:0x0216, B:77:0x0261, B:73:0x0234, B:75:0x0245, B:81:0x0272, B:84:0x02a3, B:85:0x02cf, B:87:0x0305, B:89:0x030b, B:92:0x0317, B:94:0x034c, B:95:0x0369, B:97:0x036f, B:99:0x037d, B:103:0x0390, B:100:0x0385, B:106:0x0397, B:109:0x039e, B:110:0x03b6, B:218:0x06b9, B:220:0x06c7, B:222:0x06d0, B:233:0x0702, B:223:0x06d8, B:225:0x06e1, B:227:0x06e7, B:230:0x06f3, B:232:0x06fd, B:235:0x0707, B:236:0x0713, B:239:0x071b, B:241:0x072d, B:242:0x0738, B:244:0x0740, B:248:0x0767, B:250:0x078a, B:252:0x079a, B:254:0x07a0, B:256:0x07ac, B:257:0x07dd, B:259:0x07e3, B:261:0x07f1, B:262:0x07f5, B:263:0x07f8, B:264:0x07fb, B:265:0x0809, B:267:0x080f, B:269:0x081f, B:270:0x0826, B:272:0x0832, B:273:0x0839, B:274:0x083c, B:282:0x08ae, B:284:0x08c7, B:285:0x08d8, B:287:0x08dc, B:289:0x08e8, B:290:0x08f0, B:292:0x08f4, B:294:0x08fa, B:295:0x0908, B:296:0x0911, B:301:0x0935, B:309:0x0975, B:310:0x097d, B:312:0x0983, B:314:0x0995, B:321:0x09bd, B:305:0x093c, B:245:0x0745, B:247:0x074b), top: B:459:0x000f, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x045b  */
    /* JADX WARN: Code duplicated, block: B:139:0x0462 A[Catch: all -> 0x0e60, TryCatch #0 {all -> 0x0e60, blocks: (B:3:0x000f, B:5:0x0026, B:8:0x002e, B:9:0x0058, B:12:0x006a, B:15:0x0090, B:17:0x00c7, B:20:0x00d8, B:22:0x00e2, B:213:0x069e, B:24:0x010c, B:26:0x011a, B:29:0x013e, B:31:0x0144, B:33:0x0156, B:35:0x0164, B:37:0x0174, B:38:0x0183, B:39:0x0188, B:42:0x01a0, B:112:0x03d1, B:113:0x03dd, B:116:0x03e8, B:122:0x040b, B:119:0x03fa, B:144:0x048e, B:146:0x049a, B:149:0x04ab, B:151:0x04bc, B:153:0x04c8, B:202:0x062e, B:204:0x0638, B:206:0x063e, B:207:0x0658, B:209:0x0669, B:210:0x0683, B:212:0x068c, B:159:0x04f7, B:161:0x0506, B:164:0x0519, B:166:0x052b, B:168:0x0537, B:175:0x055b, B:177:0x0573, B:179:0x057f, B:182:0x0590, B:184:0x05a3, B:186:0x05e6, B:188:0x05ed, B:190:0x05f3, B:192:0x05fb, B:194:0x0602, B:196:0x0608, B:198:0x0612, B:199:0x0622, B:126:0x0413, B:128:0x041f, B:130:0x042b, B:142:0x0472, B:134:0x044a, B:137:0x045c, B:139:0x0462, B:141:0x046c, B:67:0x01fe, B:70:0x0208, B:72:0x0216, B:77:0x0261, B:73:0x0234, B:75:0x0245, B:81:0x0272, B:84:0x02a3, B:85:0x02cf, B:87:0x0305, B:89:0x030b, B:92:0x0317, B:94:0x034c, B:95:0x0369, B:97:0x036f, B:99:0x037d, B:103:0x0390, B:100:0x0385, B:106:0x0397, B:109:0x039e, B:110:0x03b6, B:218:0x06b9, B:220:0x06c7, B:222:0x06d0, B:233:0x0702, B:223:0x06d8, B:225:0x06e1, B:227:0x06e7, B:230:0x06f3, B:232:0x06fd, B:235:0x0707, B:236:0x0713, B:239:0x071b, B:241:0x072d, B:242:0x0738, B:244:0x0740, B:248:0x0767, B:250:0x078a, B:252:0x079a, B:254:0x07a0, B:256:0x07ac, B:257:0x07dd, B:259:0x07e3, B:261:0x07f1, B:262:0x07f5, B:263:0x07f8, B:264:0x07fb, B:265:0x0809, B:267:0x080f, B:269:0x081f, B:270:0x0826, B:272:0x0832, B:273:0x0839, B:274:0x083c, B:282:0x08ae, B:284:0x08c7, B:285:0x08d8, B:287:0x08dc, B:289:0x08e8, B:290:0x08f0, B:292:0x08f4, B:294:0x08fa, B:295:0x0908, B:296:0x0911, B:301:0x0935, B:309:0x0975, B:310:0x097d, B:312:0x0983, B:314:0x0995, B:321:0x09bd, B:305:0x093c, B:245:0x0745, B:247:0x074b), top: B:459:0x000f, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x046c A[Catch: all -> 0x0e60, LOOP:3: B:137:0x045c->B:141:0x046c, LOOP_END, TryCatch #0 {all -> 0x0e60, blocks: (B:3:0x000f, B:5:0x0026, B:8:0x002e, B:9:0x0058, B:12:0x006a, B:15:0x0090, B:17:0x00c7, B:20:0x00d8, B:22:0x00e2, B:213:0x069e, B:24:0x010c, B:26:0x011a, B:29:0x013e, B:31:0x0144, B:33:0x0156, B:35:0x0164, B:37:0x0174, B:38:0x0183, B:39:0x0188, B:42:0x01a0, B:112:0x03d1, B:113:0x03dd, B:116:0x03e8, B:122:0x040b, B:119:0x03fa, B:144:0x048e, B:146:0x049a, B:149:0x04ab, B:151:0x04bc, B:153:0x04c8, B:202:0x062e, B:204:0x0638, B:206:0x063e, B:207:0x0658, B:209:0x0669, B:210:0x0683, B:212:0x068c, B:159:0x04f7, B:161:0x0506, B:164:0x0519, B:166:0x052b, B:168:0x0537, B:175:0x055b, B:177:0x0573, B:179:0x057f, B:182:0x0590, B:184:0x05a3, B:186:0x05e6, B:188:0x05ed, B:190:0x05f3, B:192:0x05fb, B:194:0x0602, B:196:0x0608, B:198:0x0612, B:199:0x0622, B:126:0x0413, B:128:0x041f, B:130:0x042b, B:142:0x0472, B:134:0x044a, B:137:0x045c, B:139:0x0462, B:141:0x046c, B:67:0x01fe, B:70:0x0208, B:72:0x0216, B:77:0x0261, B:73:0x0234, B:75:0x0245, B:81:0x0272, B:84:0x02a3, B:85:0x02cf, B:87:0x0305, B:89:0x030b, B:92:0x0317, B:94:0x034c, B:95:0x0369, B:97:0x036f, B:99:0x037d, B:103:0x0390, B:100:0x0385, B:106:0x0397, B:109:0x039e, B:110:0x03b6, B:218:0x06b9, B:220:0x06c7, B:222:0x06d0, B:233:0x0702, B:223:0x06d8, B:225:0x06e1, B:227:0x06e7, B:230:0x06f3, B:232:0x06fd, B:235:0x0707, B:236:0x0713, B:239:0x071b, B:241:0x072d, B:242:0x0738, B:244:0x0740, B:248:0x0767, B:250:0x078a, B:252:0x079a, B:254:0x07a0, B:256:0x07ac, B:257:0x07dd, B:259:0x07e3, B:261:0x07f1, B:262:0x07f5, B:263:0x07f8, B:264:0x07fb, B:265:0x0809, B:267:0x080f, B:269:0x081f, B:270:0x0826, B:272:0x0832, B:273:0x0839, B:274:0x083c, B:282:0x08ae, B:284:0x08c7, B:285:0x08d8, B:287:0x08dc, B:289:0x08e8, B:290:0x08f0, B:292:0x08f4, B:294:0x08fa, B:295:0x0908, B:296:0x0911, B:301:0x0935, B:309:0x0975, B:310:0x097d, B:312:0x0983, B:314:0x0995, B:321:0x09bd, B:305:0x093c, B:245:0x0745, B:247:0x074b), top: B:459:0x000f, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x048d  */
    /* JADX WARN: Code duplicated, block: B:146:0x049a A[Catch: all -> 0x0e60, TryCatch #0 {all -> 0x0e60, blocks: (B:3:0x000f, B:5:0x0026, B:8:0x002e, B:9:0x0058, B:12:0x006a, B:15:0x0090, B:17:0x00c7, B:20:0x00d8, B:22:0x00e2, B:213:0x069e, B:24:0x010c, B:26:0x011a, B:29:0x013e, B:31:0x0144, B:33:0x0156, B:35:0x0164, B:37:0x0174, B:38:0x0183, B:39:0x0188, B:42:0x01a0, B:112:0x03d1, B:113:0x03dd, B:116:0x03e8, B:122:0x040b, B:119:0x03fa, B:144:0x048e, B:146:0x049a, B:149:0x04ab, B:151:0x04bc, B:153:0x04c8, B:202:0x062e, B:204:0x0638, B:206:0x063e, B:207:0x0658, B:209:0x0669, B:210:0x0683, B:212:0x068c, B:159:0x04f7, B:161:0x0506, B:164:0x0519, B:166:0x052b, B:168:0x0537, B:175:0x055b, B:177:0x0573, B:179:0x057f, B:182:0x0590, B:184:0x05a3, B:186:0x05e6, B:188:0x05ed, B:190:0x05f3, B:192:0x05fb, B:194:0x0602, B:196:0x0608, B:198:0x0612, B:199:0x0622, B:126:0x0413, B:128:0x041f, B:130:0x042b, B:142:0x0472, B:134:0x044a, B:137:0x045c, B:139:0x0462, B:141:0x046c, B:67:0x01fe, B:70:0x0208, B:72:0x0216, B:77:0x0261, B:73:0x0234, B:75:0x0245, B:81:0x0272, B:84:0x02a3, B:85:0x02cf, B:87:0x0305, B:89:0x030b, B:92:0x0317, B:94:0x034c, B:95:0x0369, B:97:0x036f, B:99:0x037d, B:103:0x0390, B:100:0x0385, B:106:0x0397, B:109:0x039e, B:110:0x03b6, B:218:0x06b9, B:220:0x06c7, B:222:0x06d0, B:233:0x0702, B:223:0x06d8, B:225:0x06e1, B:227:0x06e7, B:230:0x06f3, B:232:0x06fd, B:235:0x0707, B:236:0x0713, B:239:0x071b, B:241:0x072d, B:242:0x0738, B:244:0x0740, B:248:0x0767, B:250:0x078a, B:252:0x079a, B:254:0x07a0, B:256:0x07ac, B:257:0x07dd, B:259:0x07e3, B:261:0x07f1, B:262:0x07f5, B:263:0x07f8, B:264:0x07fb, B:265:0x0809, B:267:0x080f, B:269:0x081f, B:270:0x0826, B:272:0x0832, B:273:0x0839, B:274:0x083c, B:282:0x08ae, B:284:0x08c7, B:285:0x08d8, B:287:0x08dc, B:289:0x08e8, B:290:0x08f0, B:292:0x08f4, B:294:0x08fa, B:295:0x0908, B:296:0x0911, B:301:0x0935, B:309:0x0975, B:310:0x097d, B:312:0x0983, B:314:0x0995, B:321:0x09bd, B:305:0x093c, B:245:0x0745, B:247:0x074b), top: B:459:0x000f, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:156:0x04de  */
    /* JADX WARN: Code duplicated, block: B:158:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:159:0x04f7 A[Catch: all -> 0x0e60, TryCatch #0 {all -> 0x0e60, blocks: (B:3:0x000f, B:5:0x0026, B:8:0x002e, B:9:0x0058, B:12:0x006a, B:15:0x0090, B:17:0x00c7, B:20:0x00d8, B:22:0x00e2, B:213:0x069e, B:24:0x010c, B:26:0x011a, B:29:0x013e, B:31:0x0144, B:33:0x0156, B:35:0x0164, B:37:0x0174, B:38:0x0183, B:39:0x0188, B:42:0x01a0, B:112:0x03d1, B:113:0x03dd, B:116:0x03e8, B:122:0x040b, B:119:0x03fa, B:144:0x048e, B:146:0x049a, B:149:0x04ab, B:151:0x04bc, B:153:0x04c8, B:202:0x062e, B:204:0x0638, B:206:0x063e, B:207:0x0658, B:209:0x0669, B:210:0x0683, B:212:0x068c, B:159:0x04f7, B:161:0x0506, B:164:0x0519, B:166:0x052b, B:168:0x0537, B:175:0x055b, B:177:0x0573, B:179:0x057f, B:182:0x0590, B:184:0x05a3, B:186:0x05e6, B:188:0x05ed, B:190:0x05f3, B:192:0x05fb, B:194:0x0602, B:196:0x0608, B:198:0x0612, B:199:0x0622, B:126:0x0413, B:128:0x041f, B:130:0x042b, B:142:0x0472, B:134:0x044a, B:137:0x045c, B:139:0x0462, B:141:0x046c, B:67:0x01fe, B:70:0x0208, B:72:0x0216, B:77:0x0261, B:73:0x0234, B:75:0x0245, B:81:0x0272, B:84:0x02a3, B:85:0x02cf, B:87:0x0305, B:89:0x030b, B:92:0x0317, B:94:0x034c, B:95:0x0369, B:97:0x036f, B:99:0x037d, B:103:0x0390, B:100:0x0385, B:106:0x0397, B:109:0x039e, B:110:0x03b6, B:218:0x06b9, B:220:0x06c7, B:222:0x06d0, B:233:0x0702, B:223:0x06d8, B:225:0x06e1, B:227:0x06e7, B:230:0x06f3, B:232:0x06fd, B:235:0x0707, B:236:0x0713, B:239:0x071b, B:241:0x072d, B:242:0x0738, B:244:0x0740, B:248:0x0767, B:250:0x078a, B:252:0x079a, B:254:0x07a0, B:256:0x07ac, B:257:0x07dd, B:259:0x07e3, B:261:0x07f1, B:262:0x07f5, B:263:0x07f8, B:264:0x07fb, B:265:0x0809, B:267:0x080f, B:269:0x081f, B:270:0x0826, B:272:0x0832, B:273:0x0839, B:274:0x083c, B:282:0x08ae, B:284:0x08c7, B:285:0x08d8, B:287:0x08dc, B:289:0x08e8, B:290:0x08f0, B:292:0x08f4, B:294:0x08fa, B:295:0x0908, B:296:0x0911, B:301:0x0935, B:309:0x0975, B:310:0x097d, B:312:0x0983, B:314:0x0995, B:321:0x09bd, B:305:0x093c, B:245:0x0745, B:247:0x074b), top: B:459:0x000f, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0506 A[Catch: all -> 0x0e60, TryCatch #0 {all -> 0x0e60, blocks: (B:3:0x000f, B:5:0x0026, B:8:0x002e, B:9:0x0058, B:12:0x006a, B:15:0x0090, B:17:0x00c7, B:20:0x00d8, B:22:0x00e2, B:213:0x069e, B:24:0x010c, B:26:0x011a, B:29:0x013e, B:31:0x0144, B:33:0x0156, B:35:0x0164, B:37:0x0174, B:38:0x0183, B:39:0x0188, B:42:0x01a0, B:112:0x03d1, B:113:0x03dd, B:116:0x03e8, B:122:0x040b, B:119:0x03fa, B:144:0x048e, B:146:0x049a, B:149:0x04ab, B:151:0x04bc, B:153:0x04c8, B:202:0x062e, B:204:0x0638, B:206:0x063e, B:207:0x0658, B:209:0x0669, B:210:0x0683, B:212:0x068c, B:159:0x04f7, B:161:0x0506, B:164:0x0519, B:166:0x052b, B:168:0x0537, B:175:0x055b, B:177:0x0573, B:179:0x057f, B:182:0x0590, B:184:0x05a3, B:186:0x05e6, B:188:0x05ed, B:190:0x05f3, B:192:0x05fb, B:194:0x0602, B:196:0x0608, B:198:0x0612, B:199:0x0622, B:126:0x0413, B:128:0x041f, B:130:0x042b, B:142:0x0472, B:134:0x044a, B:137:0x045c, B:139:0x0462, B:141:0x046c, B:67:0x01fe, B:70:0x0208, B:72:0x0216, B:77:0x0261, B:73:0x0234, B:75:0x0245, B:81:0x0272, B:84:0x02a3, B:85:0x02cf, B:87:0x0305, B:89:0x030b, B:92:0x0317, B:94:0x034c, B:95:0x0369, B:97:0x036f, B:99:0x037d, B:103:0x0390, B:100:0x0385, B:106:0x0397, B:109:0x039e, B:110:0x03b6, B:218:0x06b9, B:220:0x06c7, B:222:0x06d0, B:233:0x0702, B:223:0x06d8, B:225:0x06e1, B:227:0x06e7, B:230:0x06f3, B:232:0x06fd, B:235:0x0707, B:236:0x0713, B:239:0x071b, B:241:0x072d, B:242:0x0738, B:244:0x0740, B:248:0x0767, B:250:0x078a, B:252:0x079a, B:254:0x07a0, B:256:0x07ac, B:257:0x07dd, B:259:0x07e3, B:261:0x07f1, B:262:0x07f5, B:263:0x07f8, B:264:0x07fb, B:265:0x0809, B:267:0x080f, B:269:0x081f, B:270:0x0826, B:272:0x0832, B:273:0x0839, B:274:0x083c, B:282:0x08ae, B:284:0x08c7, B:285:0x08d8, B:287:0x08dc, B:289:0x08e8, B:290:0x08f0, B:292:0x08f4, B:294:0x08fa, B:295:0x0908, B:296:0x0911, B:301:0x0935, B:309:0x0975, B:310:0x097d, B:312:0x0983, B:314:0x0995, B:321:0x09bd, B:305:0x093c, B:245:0x0745, B:247:0x074b), top: B:459:0x000f, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0517  */
    /* JADX WARN: Code duplicated, block: B:171:0x054a  */
    /* JADX WARN: Code duplicated, block: B:173:0x0555  */
    /* JADX WARN: Code duplicated, block: B:175:0x055b A[Catch: all -> 0x0e60, TryCatch #0 {all -> 0x0e60, blocks: (B:3:0x000f, B:5:0x0026, B:8:0x002e, B:9:0x0058, B:12:0x006a, B:15:0x0090, B:17:0x00c7, B:20:0x00d8, B:22:0x00e2, B:213:0x069e, B:24:0x010c, B:26:0x011a, B:29:0x013e, B:31:0x0144, B:33:0x0156, B:35:0x0164, B:37:0x0174, B:38:0x0183, B:39:0x0188, B:42:0x01a0, B:112:0x03d1, B:113:0x03dd, B:116:0x03e8, B:122:0x040b, B:119:0x03fa, B:144:0x048e, B:146:0x049a, B:149:0x04ab, B:151:0x04bc, B:153:0x04c8, B:202:0x062e, B:204:0x0638, B:206:0x063e, B:207:0x0658, B:209:0x0669, B:210:0x0683, B:212:0x068c, B:159:0x04f7, B:161:0x0506, B:164:0x0519, B:166:0x052b, B:168:0x0537, B:175:0x055b, B:177:0x0573, B:179:0x057f, B:182:0x0590, B:184:0x05a3, B:186:0x05e6, B:188:0x05ed, B:190:0x05f3, B:192:0x05fb, B:194:0x0602, B:196:0x0608, B:198:0x0612, B:199:0x0622, B:126:0x0413, B:128:0x041f, B:130:0x042b, B:142:0x0472, B:134:0x044a, B:137:0x045c, B:139:0x0462, B:141:0x046c, B:67:0x01fe, B:70:0x0208, B:72:0x0216, B:77:0x0261, B:73:0x0234, B:75:0x0245, B:81:0x0272, B:84:0x02a3, B:85:0x02cf, B:87:0x0305, B:89:0x030b, B:92:0x0317, B:94:0x034c, B:95:0x0369, B:97:0x036f, B:99:0x037d, B:103:0x0390, B:100:0x0385, B:106:0x0397, B:109:0x039e, B:110:0x03b6, B:218:0x06b9, B:220:0x06c7, B:222:0x06d0, B:233:0x0702, B:223:0x06d8, B:225:0x06e1, B:227:0x06e7, B:230:0x06f3, B:232:0x06fd, B:235:0x0707, B:236:0x0713, B:239:0x071b, B:241:0x072d, B:242:0x0738, B:244:0x0740, B:248:0x0767, B:250:0x078a, B:252:0x079a, B:254:0x07a0, B:256:0x07ac, B:257:0x07dd, B:259:0x07e3, B:261:0x07f1, B:262:0x07f5, B:263:0x07f8, B:264:0x07fb, B:265:0x0809, B:267:0x080f, B:269:0x081f, B:270:0x0826, B:272:0x0832, B:273:0x0839, B:274:0x083c, B:282:0x08ae, B:284:0x08c7, B:285:0x08d8, B:287:0x08dc, B:289:0x08e8, B:290:0x08f0, B:292:0x08f4, B:294:0x08fa, B:295:0x0908, B:296:0x0911, B:301:0x0935, B:309:0x0975, B:310:0x097d, B:312:0x0983, B:314:0x0995, B:321:0x09bd, B:305:0x093c, B:245:0x0745, B:247:0x074b), top: B:459:0x000f, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:211:0x068a  */
    /* JADX WARN: Code duplicated, block: B:223:0x06d8 A[Catch: all -> 0x0e60, TryCatch #0 {all -> 0x0e60, blocks: (B:3:0x000f, B:5:0x0026, B:8:0x002e, B:9:0x0058, B:12:0x006a, B:15:0x0090, B:17:0x00c7, B:20:0x00d8, B:22:0x00e2, B:213:0x069e, B:24:0x010c, B:26:0x011a, B:29:0x013e, B:31:0x0144, B:33:0x0156, B:35:0x0164, B:37:0x0174, B:38:0x0183, B:39:0x0188, B:42:0x01a0, B:112:0x03d1, B:113:0x03dd, B:116:0x03e8, B:122:0x040b, B:119:0x03fa, B:144:0x048e, B:146:0x049a, B:149:0x04ab, B:151:0x04bc, B:153:0x04c8, B:202:0x062e, B:204:0x0638, B:206:0x063e, B:207:0x0658, B:209:0x0669, B:210:0x0683, B:212:0x068c, B:159:0x04f7, B:161:0x0506, B:164:0x0519, B:166:0x052b, B:168:0x0537, B:175:0x055b, B:177:0x0573, B:179:0x057f, B:182:0x0590, B:184:0x05a3, B:186:0x05e6, B:188:0x05ed, B:190:0x05f3, B:192:0x05fb, B:194:0x0602, B:196:0x0608, B:198:0x0612, B:199:0x0622, B:126:0x0413, B:128:0x041f, B:130:0x042b, B:142:0x0472, B:134:0x044a, B:137:0x045c, B:139:0x0462, B:141:0x046c, B:67:0x01fe, B:70:0x0208, B:72:0x0216, B:77:0x0261, B:73:0x0234, B:75:0x0245, B:81:0x0272, B:84:0x02a3, B:85:0x02cf, B:87:0x0305, B:89:0x030b, B:92:0x0317, B:94:0x034c, B:95:0x0369, B:97:0x036f, B:99:0x037d, B:103:0x0390, B:100:0x0385, B:106:0x0397, B:109:0x039e, B:110:0x03b6, B:218:0x06b9, B:220:0x06c7, B:222:0x06d0, B:233:0x0702, B:223:0x06d8, B:225:0x06e1, B:227:0x06e7, B:230:0x06f3, B:232:0x06fd, B:235:0x0707, B:236:0x0713, B:239:0x071b, B:241:0x072d, B:242:0x0738, B:244:0x0740, B:248:0x0767, B:250:0x078a, B:252:0x079a, B:254:0x07a0, B:256:0x07ac, B:257:0x07dd, B:259:0x07e3, B:261:0x07f1, B:262:0x07f5, B:263:0x07f8, B:264:0x07fb, B:265:0x0809, B:267:0x080f, B:269:0x081f, B:270:0x0826, B:272:0x0832, B:273:0x0839, B:274:0x083c, B:282:0x08ae, B:284:0x08c7, B:285:0x08d8, B:287:0x08dc, B:289:0x08e8, B:290:0x08f0, B:292:0x08f4, B:294:0x08fa, B:295:0x0908, B:296:0x0911, B:301:0x0935, B:309:0x0975, B:310:0x097d, B:312:0x0983, B:314:0x0995, B:321:0x09bd, B:305:0x093c, B:245:0x0745, B:247:0x074b), top: B:459:0x000f, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:225:0x06e1 A[Catch: all -> 0x0e60, TryCatch #0 {all -> 0x0e60, blocks: (B:3:0x000f, B:5:0x0026, B:8:0x002e, B:9:0x0058, B:12:0x006a, B:15:0x0090, B:17:0x00c7, B:20:0x00d8, B:22:0x00e2, B:213:0x069e, B:24:0x010c, B:26:0x011a, B:29:0x013e, B:31:0x0144, B:33:0x0156, B:35:0x0164, B:37:0x0174, B:38:0x0183, B:39:0x0188, B:42:0x01a0, B:112:0x03d1, B:113:0x03dd, B:116:0x03e8, B:122:0x040b, B:119:0x03fa, B:144:0x048e, B:146:0x049a, B:149:0x04ab, B:151:0x04bc, B:153:0x04c8, B:202:0x062e, B:204:0x0638, B:206:0x063e, B:207:0x0658, B:209:0x0669, B:210:0x0683, B:212:0x068c, B:159:0x04f7, B:161:0x0506, B:164:0x0519, B:166:0x052b, B:168:0x0537, B:175:0x055b, B:177:0x0573, B:179:0x057f, B:182:0x0590, B:184:0x05a3, B:186:0x05e6, B:188:0x05ed, B:190:0x05f3, B:192:0x05fb, B:194:0x0602, B:196:0x0608, B:198:0x0612, B:199:0x0622, B:126:0x0413, B:128:0x041f, B:130:0x042b, B:142:0x0472, B:134:0x044a, B:137:0x045c, B:139:0x0462, B:141:0x046c, B:67:0x01fe, B:70:0x0208, B:72:0x0216, B:77:0x0261, B:73:0x0234, B:75:0x0245, B:81:0x0272, B:84:0x02a3, B:85:0x02cf, B:87:0x0305, B:89:0x030b, B:92:0x0317, B:94:0x034c, B:95:0x0369, B:97:0x036f, B:99:0x037d, B:103:0x0390, B:100:0x0385, B:106:0x0397, B:109:0x039e, B:110:0x03b6, B:218:0x06b9, B:220:0x06c7, B:222:0x06d0, B:233:0x0702, B:223:0x06d8, B:225:0x06e1, B:227:0x06e7, B:230:0x06f3, B:232:0x06fd, B:235:0x0707, B:236:0x0713, B:239:0x071b, B:241:0x072d, B:242:0x0738, B:244:0x0740, B:248:0x0767, B:250:0x078a, B:252:0x079a, B:254:0x07a0, B:256:0x07ac, B:257:0x07dd, B:259:0x07e3, B:261:0x07f1, B:262:0x07f5, B:263:0x07f8, B:264:0x07fb, B:265:0x0809, B:267:0x080f, B:269:0x081f, B:270:0x0826, B:272:0x0832, B:273:0x0839, B:274:0x083c, B:282:0x08ae, B:284:0x08c7, B:285:0x08d8, B:287:0x08dc, B:289:0x08e8, B:290:0x08f0, B:292:0x08f4, B:294:0x08fa, B:295:0x0908, B:296:0x0911, B:301:0x0935, B:309:0x0975, B:310:0x097d, B:312:0x0983, B:314:0x0995, B:321:0x09bd, B:305:0x093c, B:245:0x0745, B:247:0x074b), top: B:459:0x000f, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:227:0x06e7 A[Catch: all -> 0x0e60, TryCatch #0 {all -> 0x0e60, blocks: (B:3:0x000f, B:5:0x0026, B:8:0x002e, B:9:0x0058, B:12:0x006a, B:15:0x0090, B:17:0x00c7, B:20:0x00d8, B:22:0x00e2, B:213:0x069e, B:24:0x010c, B:26:0x011a, B:29:0x013e, B:31:0x0144, B:33:0x0156, B:35:0x0164, B:37:0x0174, B:38:0x0183, B:39:0x0188, B:42:0x01a0, B:112:0x03d1, B:113:0x03dd, B:116:0x03e8, B:122:0x040b, B:119:0x03fa, B:144:0x048e, B:146:0x049a, B:149:0x04ab, B:151:0x04bc, B:153:0x04c8, B:202:0x062e, B:204:0x0638, B:206:0x063e, B:207:0x0658, B:209:0x0669, B:210:0x0683, B:212:0x068c, B:159:0x04f7, B:161:0x0506, B:164:0x0519, B:166:0x052b, B:168:0x0537, B:175:0x055b, B:177:0x0573, B:179:0x057f, B:182:0x0590, B:184:0x05a3, B:186:0x05e6, B:188:0x05ed, B:190:0x05f3, B:192:0x05fb, B:194:0x0602, B:196:0x0608, B:198:0x0612, B:199:0x0622, B:126:0x0413, B:128:0x041f, B:130:0x042b, B:142:0x0472, B:134:0x044a, B:137:0x045c, B:139:0x0462, B:141:0x046c, B:67:0x01fe, B:70:0x0208, B:72:0x0216, B:77:0x0261, B:73:0x0234, B:75:0x0245, B:81:0x0272, B:84:0x02a3, B:85:0x02cf, B:87:0x0305, B:89:0x030b, B:92:0x0317, B:94:0x034c, B:95:0x0369, B:97:0x036f, B:99:0x037d, B:103:0x0390, B:100:0x0385, B:106:0x0397, B:109:0x039e, B:110:0x03b6, B:218:0x06b9, B:220:0x06c7, B:222:0x06d0, B:233:0x0702, B:223:0x06d8, B:225:0x06e1, B:227:0x06e7, B:230:0x06f3, B:232:0x06fd, B:235:0x0707, B:236:0x0713, B:239:0x071b, B:241:0x072d, B:242:0x0738, B:244:0x0740, B:248:0x0767, B:250:0x078a, B:252:0x079a, B:254:0x07a0, B:256:0x07ac, B:257:0x07dd, B:259:0x07e3, B:261:0x07f1, B:262:0x07f5, B:263:0x07f8, B:264:0x07fb, B:265:0x0809, B:267:0x080f, B:269:0x081f, B:270:0x0826, B:272:0x0832, B:273:0x0839, B:274:0x083c, B:282:0x08ae, B:284:0x08c7, B:285:0x08d8, B:287:0x08dc, B:289:0x08e8, B:290:0x08f0, B:292:0x08f4, B:294:0x08fa, B:295:0x0908, B:296:0x0911, B:301:0x0935, B:309:0x0975, B:310:0x097d, B:312:0x0983, B:314:0x0995, B:321:0x09bd, B:305:0x093c, B:245:0x0745, B:247:0x074b), top: B:459:0x000f, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:228:0x06f0  */
    /* JADX WARN: Code duplicated, block: B:414:0x0cca A[Catch: all -> 0x0e5e, TryCatch #6 {all -> 0x0e5e, blocks: (B:378:0x0bab, B:398:0x0c22, B:400:0x0c28, B:402:0x0c3f, B:405:0x0c46, B:410:0x0c77, B:412:0x0cb8, B:415:0x0ced, B:416:0x0cf1, B:417:0x0cfb, B:419:0x0d3e, B:420:0x0d4c, B:422:0x0d5c, B:426:0x0d76, B:428:0x0d8f, B:414:0x0cca, B:406:0x0c4e, B:408:0x0c5a, B:409:0x0c5e, B:429:0x0da7, B:430:0x0dbf, B:433:0x0dc7, B:434:0x0dcc, B:435:0x0ddc, B:437:0x0df7, B:438:0x0e12, B:439:0x0e1a, B:444:0x0e39, B:443:0x0e26, B:379:0x0bc5, B:381:0x0bcd, B:383:0x0bd7, B:385:0x0bde, B:391:0x0bee, B:393:0x0bf5, B:395:0x0c14, B:397:0x0c1b, B:396:0x0c18, B:392:0x0bf2, B:384:0x0bdb, B:450:0x0e4e), top: B:471:0x0024, inners: #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:483:0x040b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:485:0x0472 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:497:0x0702 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x01e3  */
    private final boolean zzae(String str, long j) throws Throwable {
        String str2;
        long j2;
        long jLongValue;
        com.google.android.gms.internal.measurement.zzdi zzdiVar;
        zzkc zzkcVar;
        long j3;
        int iZzk;
        zzkc zzkcVar2;
        HashMap map;
        zzkd zzkdVar;
        zzg zzgVarZzs;
        com.google.android.gms.internal.measurement.zzdf zzdfVarZzz;
        Long lValueOf;
        String str3;
        String str4;
        boolean z;
        int i;
        String str5;
        com.google.android.gms.internal.measurement.zzdi zzdiVar2;
        int i2;
        String str6;
        String str7;
        com.google.android.gms.internal.measurement.zzdi zzdiVar3;
        int i3;
        com.google.android.gms.internal.measurement.zzdi zzdiVar4;
        int i4;
        int i5;
        String str8;
        int i6;
        com.google.android.gms.internal.measurement.zzda zzdaVar;
        int i7;
        int i8;
        com.google.android.gms.internal.measurement.zzda zzdaVar2;
        ArrayList arrayList;
        int i9;
        int i10;
        int i11;
        String strZzd;
        int iCharCount;
        int iCodePointAt;
        byte b;
        zzkd zzkdVar2 = this;
        String str9 = "_sn";
        String str10 = "_npa";
        String str11 = "_ai";
        zzi().zzb();
        try {
            zzkc zzkcVar3 = new zzkc(zzkdVar2, null);
            zzi().zzU(null, j, zzkdVar2.zzy, zzkcVar3);
            List<com.google.android.gms.internal.measurement.zzdb> list = zzkcVar3.zzc;
            try {
                if (list != null && !list.isEmpty()) {
                    com.google.android.gms.internal.measurement.zzdi zzdiVarZzbu = zzkcVar3.zza.zzbu();
                    zzdiVarZzbu.zzh();
                    boolean zZzn = zzkdVar2.zzl.zzc().zzn(zzkcVar3.zza.zzA(), zzdw.zzT);
                    com.google.android.gms.internal.measurement.zzda zzdaVar3 = null;
                    com.google.android.gms.internal.measurement.zzda zzdaVar4 = null;
                    int i12 = -1;
                    int i13 = 0;
                    int i14 = -1;
                    long jLongValue2 = 0;
                    int i15 = 0;
                    int i16 = 0;
                    while (true) {
                        String str12 = "_fr";
                        String str13 = "_et";
                        str2 = str10;
                        j2 = jLongValue2;
                        if (i13 >= zzkcVar3.zzc.size()) {
                            break;
                        }
                        com.google.android.gms.internal.measurement.zzda zzdaVarZzbu = zzkcVar3.zzc.get(i13).zzbu();
                        int i17 = i13;
                        if (zzf().zzi(zzkcVar3.zza.zzA(), zzdaVarZzbu.zzk())) {
                            zzkdVar2.zzl.zzat().zze().zzc("Dropping blacklisted raw event. appId", zzei.zzl(zzkcVar3.zza.zzA()), zzkdVar2.zzl.zzm().zzc(zzdaVarZzbu.zzk()));
                            if (!zzf().zzl(zzkcVar3.zza.zzA()) && !zzf().zzm(zzkcVar3.zza.zzA()) && !"_err".equals(zzdaVarZzbu.zzk())) {
                                zzkdVar2.zzl.zzl().zzM(zzkdVar2.zzA, zzkcVar3.zza.zzA(), 11, "_ev", zzdaVarZzbu.zzk(), 0);
                            }
                            str3 = str11;
                            zzdiVar4 = zzdiVarZzbu;
                            z = zZzn;
                            jLongValue2 = j2;
                            i7 = i17;
                            str4 = str9;
                        } else {
                            if (zzdaVarZzbu.zzk().equals(zzgi.zza(str11))) {
                                zzdaVarZzbu.zzl(str11);
                                zzkdVar2.zzl.zzat().zzk().zza("Renaming ad_impression to _ai");
                                if (Log.isLoggable(zzkdVar2.zzl.zzat().zzn(), 5)) {
                                    int i18 = 0;
                                    while (i18 < zzdaVarZzbu.zzb()) {
                                        String str14 = str11;
                                        if (FirebaseAnalytics.Param.AD_PLATFORM.equals(zzdaVarZzbu.zzc(i18).zzb()) && !TextUtils.isEmpty(zzdaVarZzbu.zzc(i18).zzd()) && AdjustConfig.AD_REVENUE_ADMOB.equalsIgnoreCase(zzdaVarZzbu.zzc(i18).zzd())) {
                                            zzkdVar2.zzl.zzat().zzh().zza("AdMob ad impression logged from app. Potentially duplicative.");
                                        }
                                        i18++;
                                        str11 = str14;
                                    }
                                }
                            }
                            str3 = str11;
                            boolean zZzj = zzf().zzj(zzkcVar3.zza.zzA(), zzdaVarZzbu.zzk());
                            if (zZzj) {
                                str4 = str9;
                                z = zZzn;
                                i = i14;
                            } else {
                                zzn();
                                String strZzk = zzdaVarZzbu.zzk();
                                Preconditions.checkNotEmpty(strZzk);
                                z = zZzn;
                                int iHashCode = strZzk.hashCode();
                                str4 = str9;
                                i = i14;
                                if (iHashCode != 94660) {
                                    if (iHashCode != 95025) {
                                        if (iHashCode == 95027 && strZzk.equals("_ui")) {
                                            b = 1;
                                        } else {
                                            b = -1;
                                        }
                                    } else if (strZzk.equals("_ug")) {
                                        b = 2;
                                    } else {
                                        b = -1;
                                    }
                                } else if (strZzk.equals("_in")) {
                                    b = 0;
                                } else {
                                    b = -1;
                                }
                                if (b != 0 && b != 1 && b != 2) {
                                    zzdiVar2 = zzdiVarZzbu;
                                    i2 = i12;
                                    str6 = "_fr";
                                    str5 = "_et";
                                    zZzj = false;
                                    str7 = "_e";
                                }
                                if (zZzj) {
                                    arrayList = new ArrayList(zzdaVarZzbu.zza());
                                    i10 = -1;
                                    i11 = -1;
                                    for (i9 = 0; i9 < arrayList.size(); i9++) {
                                        if ("value".equals(((com.google.android.gms.internal.measurement.zzdf) arrayList.get(i9)).zzb())) {
                                            i10 = i9;
                                        } else if (FirebaseAnalytics.Param.CURRENCY.equals(((com.google.android.gms.internal.measurement.zzdf) arrayList.get(i9)).zzb())) {
                                            i11 = i9;
                                        }
                                    }
                                    if (i10 != -1) {
                                        if (!((com.google.android.gms.internal.measurement.zzdf) arrayList.get(i10)).zze() || ((com.google.android.gms.internal.measurement.zzdf) arrayList.get(i10)).zzi()) {
                                            if (i11 == -1) {
                                                strZzd = ((com.google.android.gms.internal.measurement.zzdf) arrayList.get(i11)).zzd();
                                                if (strZzd.length() == 3) {
                                                    iCharCount = 0;
                                                    while (iCharCount < strZzd.length()) {
                                                        iCodePointAt = strZzd.codePointAt(iCharCount);
                                                        if (Character.isLetter(iCodePointAt)) {
                                                            iCharCount += Character.charCount(iCodePointAt);
                                                        }
                                                    }
                                                }
                                            }
                                            zzkdVar2.zzl.zzat().zzh().zza("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");
                                            zzdaVarZzbu.zzj(i10);
                                            zzad(zzdaVarZzbu, "_c");
                                            zzac(zzdaVarZzbu, 19, FirebaseAnalytics.Param.CURRENCY);
                                            break;
                                        }
                                        zzkdVar2.zzl.zzat().zzh().zza("Value must be specified with a numeric type.");
                                        zzdaVarZzbu.zzj(i10);
                                        zzad(zzdaVarZzbu, "_c");
                                        zzac(zzdaVarZzbu, 18, "value");
                                    }
                                }
                                if (str7.equals(zzdaVarZzbu.zzk())) {
                                    zzn();
                                    if (zzkf.zzz(zzdaVarZzbu.zzaA(), str6) == null) {
                                        if (zzdaVar4 != null || Math.abs(zzdaVar4.zzn() - zzdaVarZzbu.zzn()) > 1000) {
                                            zzdiVar4 = zzdiVar2;
                                            zzdaVar3 = zzdaVarZzbu;
                                            i12 = i2;
                                            i14 = i15;
                                        } else {
                                            com.google.android.gms.internal.measurement.zzda zzdaVarZzay = zzdaVar4.clone();
                                            if (zzkdVar2.zzag(zzdaVarZzbu, zzdaVarZzay)) {
                                                zzdiVar4 = zzdiVar2;
                                                i8 = i2;
                                                zzdiVar4.zze(i8, zzdaVarZzay);
                                                i14 = i;
                                                zzdaVar2 = null;
                                                zzdaVar4 = null;
                                            } else {
                                                zzdiVar4 = zzdiVar2;
                                                i8 = i2;
                                                zzdaVar2 = zzdaVarZzbu;
                                                i14 = i15;
                                            }
                                            zzdaVar3 = zzdaVar2;
                                            i12 = i8;
                                        }
                                        str4 = str4;
                                        str8 = str5;
                                    } else {
                                        zzdiVar4 = zzdiVar2;
                                        i4 = i2;
                                        i5 = i;
                                        str8 = str5;
                                        i14 = i5;
                                        i12 = i4;
                                    }
                                } else {
                                    zzdiVar4 = zzdiVar2;
                                    i4 = i2;
                                    if ("_vs".equals(zzdaVarZzbu.zzk())) {
                                        zzn();
                                        str8 = str5;
                                        if (zzkf.zzz(zzdaVarZzbu.zzaA(), str8) == null) {
                                            if (zzdaVar3 != null || Math.abs(zzdaVar3.zzn() - zzdaVarZzbu.zzn()) > 1000) {
                                                i14 = i;
                                                zzdaVar4 = zzdaVarZzbu;
                                                i12 = i15;
                                            } else {
                                                com.google.android.gms.internal.measurement.zzda zzdaVarZzay2 = zzdaVar3.clone();
                                                if (zzkdVar2.zzag(zzdaVarZzay2, zzdaVarZzbu)) {
                                                    i6 = i;
                                                    zzdiVar4.zze(i6, zzdaVarZzay2);
                                                    i12 = i4;
                                                    zzdaVar = null;
                                                    zzdaVar3 = null;
                                                } else {
                                                    i6 = i;
                                                    zzdaVar = zzdaVarZzbu;
                                                    i12 = i15;
                                                }
                                                zzdaVar4 = zzdaVar;
                                                i14 = i6;
                                            }
                                            str4 = str4;
                                        } else {
                                            i5 = i;
                                            i14 = i5;
                                            i12 = i4;
                                        }
                                    } else {
                                        i5 = i;
                                        str8 = str5;
                                        if (zzkdVar2.zzl.zzc().zzn(zzkcVar3.zza.zzA(), zzdw.zzak) && "_ab".equals(zzdaVarZzbu.zzk())) {
                                            zzn();
                                            if (zzkf.zzz(zzdaVarZzbu.zzaA(), str8) != null && zzdaVar3 != null && Math.abs(zzdaVar3.zzn() - zzdaVarZzbu.zzn()) <= 4000) {
                                                com.google.android.gms.internal.measurement.zzda zzdaVarZzay3 = zzdaVar3.clone();
                                                zzkdVar2.zzah(zzdaVarZzay3, zzdaVarZzbu);
                                                Preconditions.checkArgument(str7.equals(zzdaVarZzay3.zzk()));
                                                zzn();
                                                str4 = str4;
                                                com.google.android.gms.internal.measurement.zzdf zzdfVarZzz2 = zzkf.zzz(zzdaVarZzay3.zzaA(), str4);
                                                zzn();
                                                com.google.android.gms.internal.measurement.zzdf zzdfVarZzz3 = zzkf.zzz(zzdaVarZzay3.zzaA(), "_sc");
                                                zzn();
                                                com.google.android.gms.internal.measurement.zzdf zzdfVarZzz4 = zzkf.zzz(zzdaVarZzay3.zzaA(), "_si");
                                                String strZzd2 = zzdfVarZzz2 != null ? zzdfVarZzz2.zzd() : "";
                                                if (!TextUtils.isEmpty(strZzd2)) {
                                                    zzn();
                                                    zzkf.zzx(zzdaVarZzbu, str4, strZzd2);
                                                }
                                                String strZzd3 = zzdfVarZzz3 != null ? zzdfVarZzz3.zzd() : "";
                                                if (!TextUtils.isEmpty(strZzd3)) {
                                                    zzn();
                                                    zzkf.zzx(zzdaVarZzbu, "_sc", strZzd3);
                                                }
                                                if (zzdfVarZzz4 != null) {
                                                    zzn();
                                                    zzkf.zzx(zzdaVarZzbu, "_si", Long.valueOf(zzdfVarZzz4.zzf()));
                                                }
                                                zzdiVar4.zze(i5, zzdaVarZzay3);
                                                i14 = i5;
                                                i12 = i4;
                                                zzdaVar3 = null;
                                            }
                                        }
                                        i14 = i5;
                                        i12 = i4;
                                    }
                                }
                                if (z && str7.equals(zzdaVarZzbu.zzk())) {
                                    if (zzdaVarZzbu.zzb() == 0) {
                                        zzkdVar2.zzl.zzat().zze().zzb("Engagement event does not contain any parameters. appId", zzei.zzl(zzkcVar3.zza.zzA()));
                                    } else {
                                        zzn();
                                        Long l = (Long) zzkf.zzA(zzdaVarZzbu.zzaA(), str8);
                                        if (l == null) {
                                            zzkdVar2.zzl.zzat().zze().zzb("Engagement event does not include duration. appId", zzei.zzl(zzkcVar3.zza.zzA()));
                                        } else {
                                            jLongValue2 = j2 + l.longValue();
                                        }
                                    }
                                    jLongValue2 = j2;
                                } else {
                                    jLongValue2 = j2;
                                }
                                i7 = i17;
                                zzkcVar3.zzc.set(i7, zzdaVarZzbu.zzaA());
                                i15++;
                                zzdiVar4.zzf(zzdaVarZzbu);
                            }
                            int i19 = 0;
                            boolean z2 = false;
                            boolean z3 = false;
                            while (true) {
                                str5 = str13;
                                if (i19 >= zzdaVarZzbu.zzb()) {
                                    break;
                                }
                                if ("_c".equals(zzdaVarZzbu.zzc(i19).zzb())) {
                                    com.google.android.gms.internal.measurement.zzde zzdeVarZzbu = zzdaVarZzbu.zzc(i19).zzbu();
                                    zzdiVar3 = zzdiVarZzbu;
                                    i3 = i12;
                                    zzdeVarZzbu.zzd(1L);
                                    zzdaVarZzbu.zzd(i19, zzdeVarZzbu.zzaA());
                                    z2 = true;
                                } else {
                                    zzdiVar3 = zzdiVarZzbu;
                                    i3 = i12;
                                    if ("_r".equals(zzdaVarZzbu.zzc(i19).zzb())) {
                                        com.google.android.gms.internal.measurement.zzde zzdeVarZzbu2 = zzdaVarZzbu.zzc(i19).zzbu();
                                        zzdeVarZzbu2.zzd(1L);
                                        zzdaVarZzbu.zzd(i19, zzdeVarZzbu2.zzaA());
                                        z3 = true;
                                    }
                                }
                                i19++;
                                str12 = str12;
                                zzdiVarZzbu = zzdiVar3;
                                str13 = str5;
                                i12 = i3;
                            }
                            zzdiVar2 = zzdiVarZzbu;
                            i2 = i12;
                            str6 = str12;
                            if (!z2 && zZzj) {
                                zzkdVar2.zzl.zzat().zzk().zzb("Marking event as conversion", zzkdVar2.zzl.zzm().zzc(zzdaVarZzbu.zzk()));
                                com.google.android.gms.internal.measurement.zzde zzdeVarZzn = com.google.android.gms.internal.measurement.zzdf.zzn();
                                zzdeVarZzn.zza("_c");
                                zzdeVarZzn.zzd(1L);
                                zzdaVarZzbu.zzg(zzdeVarZzn);
                            }
                            if (!z3) {
                                zzkdVar2.zzl.zzat().zzk().zzb("Marking event as real-time", zzkdVar2.zzl.zzm().zzc(zzdaVarZzbu.zzk()));
                                com.google.android.gms.internal.measurement.zzde zzdeVarZzn2 = com.google.android.gms.internal.measurement.zzdf.zzn();
                                zzdeVarZzn2.zza("_r");
                                zzdeVarZzn2.zzd(1L);
                                zzdaVarZzbu.zzg(zzdeVarZzn2);
                            }
                            str7 = "_e";
                            if (zzi().zzu(zzy(), zzkcVar3.zza.zzA(), false, false, false, false, true).zze > zzkdVar2.zzl.zzc().zzk(zzkcVar3.zza.zzA(), zzdw.zzn)) {
                                zzad(zzdaVarZzbu, "_r");
                            } else {
                                i16 = 1;
                            }
                            if (zzkk.zzh(zzdaVarZzbu.zzk()) && zZzj && zzi().zzu(zzy(), zzkcVar3.zza.zzA(), false, false, true, false, false).zzc > zzkdVar2.zzl.zzc().zzk(zzkcVar3.zza.zzA(), zzdw.zzm)) {
                                zzkdVar2.zzl.zzat().zze().zzb("Too many conversions. Not logging as conversion. appId", zzei.zzl(zzkcVar3.zza.zzA()));
                                com.google.android.gms.internal.measurement.zzde zzdeVarZzbu3 = null;
                                boolean z4 = false;
                                int i20 = -1;
                                for (int i21 = 0; i21 < zzdaVarZzbu.zzb(); i21++) {
                                    com.google.android.gms.internal.measurement.zzdf zzdfVarZzc = zzdaVarZzbu.zzc(i21);
                                    if ("_c".equals(zzdfVarZzc.zzb())) {
                                        zzdeVarZzbu3 = zzdfVarZzc.zzbu();
                                        i20 = i21;
                                    } else if ("_err".equals(zzdfVarZzc.zzb())) {
                                        z4 = true;
                                    }
                                }
                                if (z4) {
                                    if (zzdeVarZzbu3 != null) {
                                        zzdaVarZzbu.zzj(i20);
                                    } else {
                                        zzdeVarZzbu3 = null;
                                        if (zzdeVarZzbu3 != null) {
                                            com.google.android.gms.internal.measurement.zzde zzdeVarZzay = zzdeVarZzbu3.clone();
                                            zzdeVarZzay.zza("_err");
                                            zzdeVarZzay.zzd(10L);
                                            zzdaVarZzbu.zzd(i20, zzdeVarZzay.zzaA());
                                        } else {
                                            zzkdVar2.zzl.zzat().zzb().zzb("Did not find conversion parameter. appId", zzei.zzl(zzkcVar3.zza.zzA()));
                                        }
                                    }
                                } else if (zzdeVarZzbu3 != null) {
                                    com.google.android.gms.internal.measurement.zzde zzdeVarZzay2 = zzdeVarZzbu3.clone();
                                    zzdeVarZzay2.zza("_err");
                                    zzdeVarZzay2.zzd(10L);
                                    zzdaVarZzbu.zzd(i20, zzdeVarZzay2.zzaA());
                                } else {
                                    zzkdVar2.zzl.zzat().zzb().zzb("Did not find conversion parameter. appId", zzei.zzl(zzkcVar3.zza.zzA()));
                                }
                            }
                            if (zZzj) {
                                arrayList = new ArrayList(zzdaVarZzbu.zza());
                                i10 = -1;
                                i11 = -1;
                                while (i9 < arrayList.size()) {
                                    if ("value".equals(((com.google.android.gms.internal.measurement.zzdf) arrayList.get(i9)).zzb())) {
                                        i10 = i9;
                                    } else if (FirebaseAnalytics.Param.CURRENCY.equals(((com.google.android.gms.internal.measurement.zzdf) arrayList.get(i9)).zzb())) {
                                        i11 = i9;
                                    }
                                }
                                if (i10 != -1) {
                                    if (((com.google.android.gms.internal.measurement.zzdf) arrayList.get(i10)).zze()) {
                                    }
                                    if (i11 == -1) {
                                        strZzd = ((com.google.android.gms.internal.measurement.zzdf) arrayList.get(i11)).zzd();
                                        if (strZzd.length() == 3) {
                                            iCharCount = 0;
                                            while (iCharCount < strZzd.length()) {
                                                iCodePointAt = strZzd.codePointAt(iCharCount);
                                                if (Character.isLetter(iCodePointAt)) {
                                                    iCharCount += Character.charCount(iCodePointAt);
                                                }
                                            }
                                        }
                                    }
                                    zzkdVar2.zzl.zzat().zzh().zza("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");
                                    zzdaVarZzbu.zzj(i10);
                                    zzad(zzdaVarZzbu, "_c");
                                    zzac(zzdaVarZzbu, 19, FirebaseAnalytics.Param.CURRENCY);
                                    break;
                                }
                            }
                            if (str7.equals(zzdaVarZzbu.zzk())) {
                                zzn();
                                if (zzkf.zzz(zzdaVarZzbu.zzaA(), str6) == null) {
                                    if (zzdaVar4 != null) {
                                        zzdiVar4 = zzdiVar2;
                                        zzdaVar3 = zzdaVarZzbu;
                                        i12 = i2;
                                        i14 = i15;
                                    } else {
                                        zzdiVar4 = zzdiVar2;
                                        zzdaVar3 = zzdaVarZzbu;
                                        i12 = i2;
                                        i14 = i15;
                                    }
                                    str4 = str4;
                                    str8 = str5;
                                } else {
                                    zzdiVar4 = zzdiVar2;
                                    i4 = i2;
                                    i5 = i;
                                    str8 = str5;
                                    i14 = i5;
                                    i12 = i4;
                                }
                            } else {
                                zzdiVar4 = zzdiVar2;
                                i4 = i2;
                                if ("_vs".equals(zzdaVarZzbu.zzk())) {
                                    zzn();
                                    str8 = str5;
                                    if (zzkf.zzz(zzdaVarZzbu.zzaA(), str8) == null) {
                                        if (zzdaVar3 != null) {
                                            i14 = i;
                                            zzdaVar4 = zzdaVarZzbu;
                                            i12 = i15;
                                        } else {
                                            i14 = i;
                                            zzdaVar4 = zzdaVarZzbu;
                                            i12 = i15;
                                        }
                                        str4 = str4;
                                    } else {
                                        i5 = i;
                                        i14 = i5;
                                        i12 = i4;
                                    }
                                } else {
                                    i5 = i;
                                    str8 = str5;
                                    if (zzkdVar2.zzl.zzc().zzn(zzkcVar3.zza.zzA(), zzdw.zzak)) {
                                        zzn();
                                        if (zzkf.zzz(zzdaVarZzbu.zzaA(), str8) != null) {
                                        }
                                    }
                                    i14 = i5;
                                    i12 = i4;
                                }
                            }
                            if (z) {
                                jLongValue2 = j2;
                            } else {
                                jLongValue2 = j2;
                            }
                            i7 = i17;
                            zzkcVar3.zzc.set(i7, zzdaVarZzbu.zzaA());
                            i15++;
                            zzdiVar4.zzf(zzdaVarZzbu);
                        }
                        i13 = i7 + 1;
                        zzdiVarZzbu = zzdiVar4;
                        str9 = str4;
                        str10 = str2;
                        zZzn = z;
                        str11 = str3;
                    }
                    com.google.android.gms.internal.measurement.zzdi zzdiVar5 = zzdiVarZzbu;
                    if (zZzn) {
                        int i22 = i15;
                        jLongValue = j2;
                        int i23 = 0;
                        while (i23 < i22) {
                            com.google.android.gms.internal.measurement.zzdb zzdbVarZzd = zzdiVar5.zzd(i23);
                            if ("_e".equals(zzdbVarZzd.zzd())) {
                                zzn();
                                if (zzkf.zzz(zzdbVarZzd, "_fr") != null) {
                                    zzdiVar5.zzi(i23);
                                    i22--;
                                    i23--;
                                } else {
                                    zzn();
                                    zzdfVarZzz = zzkf.zzz(zzdbVarZzd, "_et");
                                    if (zzdfVarZzz == null) {
                                        if (zzdfVarZzz.zze()) {
                                            lValueOf = Long.valueOf(zzdfVarZzz.zzf());
                                        } else {
                                            lValueOf = null;
                                        }
                                        if (lValueOf == null && lValueOf.longValue() > 0) {
                                            jLongValue += lValueOf.longValue();
                                        }
                                    }
                                }
                            } else {
                                zzn();
                                zzdfVarZzz = zzkf.zzz(zzdbVarZzd, "_et");
                                if (zzdfVarZzz == null) {
                                    if (zzdfVarZzz.zze()) {
                                        lValueOf = Long.valueOf(zzdfVarZzz.zzf());
                                    } else {
                                        lValueOf = null;
                                    }
                                    if (lValueOf == null) {
                                    }
                                }
                            }
                            i23++;
                        }
                    } else {
                        jLongValue = j2;
                    }
                    zzkdVar2.zzaf(zzdiVar5, jLongValue, false);
                    Iterator<com.google.android.gms.internal.measurement.zzdb> it = zzdiVar5.zzb().iterator();
                    while (it.hasNext()) {
                        if ("_s".equals(it.next().zzd())) {
                            zzi().zzi(zzdiVar5.zzG(), "_se");
                            break;
                        }
                    }
                    if (zzkf.zzu(zzdiVar5, "_sid") >= 0) {
                        zzkdVar2.zzaf(zzdiVar5, jLongValue, true);
                    } else {
                        int iZzu = zzkf.zzu(zzdiVar5, "_se");
                        if (iZzu >= 0) {
                            zzdiVar5.zzq(iZzu);
                            zzkdVar2.zzl.zzat().zzb().zzb("Session engagement user property is in the bundle without session ID. appId", zzei.zzl(zzkcVar3.zza.zzA()));
                        }
                    }
                    zzkf zzkfVarZzn = zzn();
                    zzkfVarZzn.zzx.zzat().zzk().zza("Checking account type status for ad personalization signals");
                    if (zzkfVarZzn.zza.zzf().zzf(zzdiVar5.zzG()) && (zzgVarZzs = zzkfVarZzn.zza.zzi().zzs(zzdiVar5.zzG())) != null && zzgVarZzs.zzaf() && zzkfVarZzn.zzx.zzz().zzf()) {
                        zzkfVarZzn.zzx.zzat().zzj().zza("Turning off ad personalization due to account type");
                        com.google.android.gms.internal.measurement.zzdt zzdtVarZzj = com.google.android.gms.internal.measurement.zzdu.zzj();
                        zzdtVarZzj.zzb(str2);
                        zzdtVarZzj.zza(zzkfVarZzn.zzx.zzz().zzd());
                        zzdtVarZzj.zze(1L);
                        com.google.android.gms.internal.measurement.zzdu zzduVarZzaA = zzdtVarZzj.zzaA();
                        int i24 = 0;
                        while (true) {
                            if (i24 >= zzdiVar5.zzk()) {
                                zzdiVar5.zzn(zzduVarZzaA);
                                break;
                            }
                            if (str2.equals(zzdiVar5.zzl(i24).zzc())) {
                                zzdiVar5.zzm(i24, zzduVarZzaA);
                                break;
                            }
                            i24++;
                        }
                    }
                    zzdiVar5.zzt(Long.MAX_VALUE);
                    zzdiVar5.zzv(Long.MIN_VALUE);
                    for (int i25 = 0; i25 < zzdiVar5.zzc(); i25++) {
                        com.google.android.gms.internal.measurement.zzdb zzdbVarZzd2 = zzdiVar5.zzd(i25);
                        if (zzdbVarZzd2.zzf() < zzdiVar5.zzs()) {
                            zzdiVar5.zzt(zzdbVarZzd2.zzf());
                        }
                        if (zzdbVarZzd2.zzf() > zzdiVar5.zzu()) {
                            zzdiVar5.zzv(zzdbVarZzd2.zzf());
                        }
                    }
                    zzdiVar5.zzac();
                    zzdiVar5.zzZ();
                    zzdiVar5.zzY(zzl().zzb(zzdiVar5.zzG(), zzdiVar5.zzb(), zzdiVar5.zzj(), Long.valueOf(zzdiVar5.zzs()), Long.valueOf(zzdiVar5.zzu())));
                    if (zzkdVar2.zzl.zzc().zzx(zzkcVar3.zza.zzA())) {
                        try {
                            HashMap map2 = new HashMap();
                            ArrayList arrayList2 = new ArrayList();
                            SecureRandom secureRandomZzf = zzkdVar2.zzl.zzl().zzf();
                            int i26 = 0;
                            while (i26 < zzdiVar5.zzc()) {
                                com.google.android.gms.internal.measurement.zzda zzdaVarZzbu2 = zzdiVar5.zzd(i26).zzbu();
                                if (zzdaVarZzbu2.zzk().equals("_ep")) {
                                    zzn();
                                    String str15 = (String) zzkf.zzA(zzdaVarZzbu2.zzaA(), "_en");
                                    zzao zzaoVarZzf = (zzao) map2.get(str15);
                                    if (zzaoVarZzf == null) {
                                        zzaoVarZzf = zzi().zzf(zzkcVar3.zza.zzA(), str15);
                                        map2.put(str15, zzaoVarZzf);
                                    }
                                    if (zzaoVarZzf.zzi == null) {
                                        if (zzaoVarZzf.zzj.longValue() > 1) {
                                            zzn();
                                            zzkf.zzx(zzdaVarZzbu2, "_sr", zzaoVarZzf.zzj);
                                        }
                                        Boolean bool = zzaoVarZzf.zzk;
                                        if (bool != null && bool.booleanValue()) {
                                            zzn();
                                            zzkf.zzx(zzdaVarZzbu2, "_efs", 1L);
                                        }
                                        arrayList2.add(zzdaVarZzbu2.zzaA());
                                    }
                                    zzdiVar5.zze(i26, zzdaVarZzbu2);
                                    zzkcVar2 = zzkcVar3;
                                    secureRandomZzf = secureRandomZzf;
                                    map = map2;
                                } else {
                                    zzfc zzfcVarZzf = zzf();
                                    String strZzA = zzkcVar3.zza.zzA();
                                    String strZza = zzfcVarZzf.zza(strZzA, "measurement.account.time_zone_offset_minutes");
                                    if (TextUtils.isEmpty(strZza)) {
                                        j3 = 0;
                                    } else {
                                        try {
                                            j3 = Long.parseLong(strZza);
                                        } catch (NumberFormatException e) {
                                            zzfcVarZzf.zzx.zzat().zze().zzc("Unable to parse timezone offset. appId", zzei.zzl(strZzA), e);
                                            j3 = 0;
                                        }
                                    }
                                    long jZzab = zzkdVar2.zzl.zzl().zzab(zzdaVarZzbu2.zzn(), j3);
                                    com.google.android.gms.internal.measurement.zzdb zzdbVarZzaA = zzdaVarZzbu2.zzaA();
                                    long j4 = j3;
                                    Long l2 = 1L;
                                    if (!TextUtils.isEmpty("_dbg")) {
                                        Iterator<com.google.android.gms.internal.measurement.zzdf> it2 = zzdbVarZzaA.zza().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                com.google.android.gms.internal.measurement.zzdf next = it2.next();
                                                Iterator<com.google.android.gms.internal.measurement.zzdf> it3 = it2;
                                                if ("_dbg".equals(next.zzb())) {
                                                    if (!l2.equals(Long.valueOf(next.zzf()))) {
                                                        break;
                                                    }
                                                    iZzk = 1;
                                                    break;
                                                }
                                                it2 = it3;
                                            }
                                            iZzk = zzf().zzk(zzkcVar3.zza.zzA(), zzdaVarZzbu2.zzk());
                                            break;
                                        }
                                    }
                                    iZzk = zzf().zzk(zzkcVar3.zza.zzA(), zzdaVarZzbu2.zzk());
                                    break;
                                    if (iZzk <= 0) {
                                        zzkdVar2.zzl.zzat().zze().zzc("Sample rate must be positive. event, rate", zzdaVarZzbu2.zzk(), Integer.valueOf(iZzk));
                                        arrayList2.add(zzdaVarZzbu2.zzaA());
                                        zzdiVar5.zze(i26, zzdaVarZzbu2);
                                        zzkcVar2 = zzkcVar3;
                                        secureRandomZzf = secureRandomZzf;
                                        map = map2;
                                    } else {
                                        zzao zzaoVarZzc = (zzao) map2.get(zzdaVarZzbu2.zzk());
                                        if (zzaoVarZzc == null && (zzaoVarZzc = zzi().zzf(zzkcVar3.zza.zzA(), zzdaVarZzbu2.zzk())) == null) {
                                            zzkdVar2.zzl.zzat().zze().zzc("Event being bundled has no eventAggregate. appId, eventName", zzkcVar3.zza.zzA(), zzdaVarZzbu2.zzk());
                                            zzaoVarZzc = new zzao(zzkcVar3.zza.zzA(), zzdaVarZzbu2.zzk(), 1L, 1L, 1L, zzdaVarZzbu2.zzn(), 0L, null, null, null, null);
                                        }
                                        zzn();
                                        Long l3 = (Long) zzkf.zzA(zzdaVarZzbu2.zzaA(), "_eid");
                                        boolean z5 = l3 != null;
                                        Boolean boolValueOf = Boolean.valueOf(z5);
                                        zzkcVar2 = zzkcVar3;
                                        if (iZzk == 1) {
                                            arrayList2.add(zzdaVarZzbu2.zzaA());
                                            boolValueOf.getClass();
                                            if (z5 && (zzaoVarZzc.zzi != null || zzaoVarZzc.zzj != null || zzaoVarZzc.zzk != null)) {
                                                map2.put(zzdaVarZzbu2.zzk(), zzaoVarZzc.zzc(null, null, null));
                                            }
                                            zzdiVar5.zze(i26, zzdaVarZzbu2);
                                            secureRandomZzf = secureRandomZzf;
                                            map = map2;
                                        } else {
                                            if (secureRandomZzf.nextInt(iZzk) == 0) {
                                                zzn();
                                                Long lValueOf2 = Long.valueOf(iZzk);
                                                zzkf.zzx(zzdaVarZzbu2, "_sr", lValueOf2);
                                                arrayList2.add(zzdaVarZzbu2.zzaA());
                                                boolValueOf.getClass();
                                                if (z5) {
                                                    zzaoVarZzc = zzaoVarZzc.zzc(null, lValueOf2, null);
                                                }
                                                map2.put(zzdaVarZzbu2.zzk(), zzaoVarZzc.zzb(zzdaVarZzbu2.zzn(), jZzab));
                                                map = map2;
                                            } else {
                                                Long l4 = zzaoVarZzc.zzh;
                                                if ((l4 != null ? l4.longValue() : this.zzl.zzl().zzab(zzdaVarZzbu2.zzp(), j4)) != jZzab) {
                                                    zzn();
                                                    zzkf.zzx(zzdaVarZzbu2, "_efs", 1L);
                                                    zzn();
                                                    Long lValueOf3 = Long.valueOf(iZzk);
                                                    zzkf.zzx(zzdaVarZzbu2, "_sr", lValueOf3);
                                                    arrayList2.add(zzdaVarZzbu2.zzaA());
                                                    boolValueOf.getClass();
                                                    if (z5) {
                                                        zzaoVarZzc = zzaoVarZzc.zzc(null, lValueOf3, true);
                                                    }
                                                    map = map2;
                                                    map.put(zzdaVarZzbu2.zzk(), zzaoVarZzc.zzb(zzdaVarZzbu2.zzn(), jZzab));
                                                } else {
                                                    map = map2;
                                                    boolValueOf.getClass();
                                                    if (z5) {
                                                        map.put(zzdaVarZzbu2.zzk(), zzaoVarZzc.zzc(l3, null, null));
                                                    }
                                                }
                                            }
                                            zzdiVar5.zze(i26, zzdaVarZzbu2);
                                        }
                                    }
                                }
                                i26++;
                                zzdiVar5 = zzdiVar5;
                                map2 = map;
                                zzkcVar3 = zzkcVar2;
                                zzkdVar2 = this;
                                secureRandomZzf = secureRandomZzf;
                            }
                            HashMap map3 = map2;
                            zzdiVar = zzdiVar5;
                            zzkc zzkcVar4 = zzkcVar3;
                            if (arrayList2.size() < zzdiVar.zzc()) {
                                zzdiVar.zzh();
                                zzdiVar.zzg(arrayList2);
                            }
                            Iterator it4 = map3.entrySet().iterator();
                            while (it4.hasNext()) {
                                zzi().zzh((zzao) ((Map.Entry) it4.next()).getValue());
                            }
                            zzkcVar = zzkcVar4;
                        } catch (Throwable th) {
                            th = th;
                            Throwable th2 = th;
                            zzi().zzd();
                            throw th2;
                        }
                    } else {
                        zzdiVar = zzdiVar5;
                        zzkcVar = zzkcVar3;
                    }
                    String strZzA2 = zzkcVar.zza.zzA();
                    zzg zzgVarZzs2 = zzi().zzs(strZzA2);
                    if (zzgVarZzs2 == null) {
                        zzkdVar = this;
                        zzkdVar.zzl.zzat().zzb().zzb("Bundling raw events w/o app info. appId", zzei.zzl(zzkcVar.zza.zzA()));
                    } else {
                        zzkdVar = this;
                        if (zzdiVar.zzc() > 0) {
                            long jZzr = zzgVarZzs2.zzr();
                            if (jZzr != 0) {
                                zzdiVar.zzy(jZzr);
                            } else {
                                zzdiVar.zzz();
                            }
                            long jZzp = zzgVarZzs2.zzp();
                            if (jZzp != 0) {
                                jZzr = jZzp;
                            }
                            if (jZzr != 0) {
                                zzdiVar.zzw(jZzr);
                            } else {
                                zzdiVar.zzx();
                            }
                            zzgVarZzs2.zzN();
                            zzdiVar.zzS((int) zzgVarZzs2.zzI());
                            zzgVarZzs2.zzq(zzdiVar.zzs());
                            zzgVarZzs2.zzs(zzdiVar.zzu());
                            String strZzab = zzgVarZzs2.zzab();
                            if (strZzab != null) {
                                zzdiVar.zzT(strZzab);
                            } else {
                                zzdiVar.zzU();
                            }
                            zzi().zzt(zzgVarZzs2);
                        }
                    }
                    if (zzdiVar.zzc() > 0) {
                        zzkdVar.zzl.zzas();
                        com.google.android.gms.internal.measurement.zzcp zzcpVarZzb = zzf().zzb(zzkcVar.zza.zzA());
                        if (zzcpVarZzb != null && zzcpVarZzb.zza()) {
                            zzdiVar.zzad(zzcpVarZzb.zzb());
                        } else if (TextUtils.isEmpty(zzkcVar.zza.zzP())) {
                            zzdiVar.zzad(-1L);
                        } else {
                            zzkdVar.zzl.zzat().zze().zzb("Did not find measurement config or missing version info. appId", zzei.zzl(zzkcVar.zza.zzA()));
                        }
                        zzai zzaiVarZzi = zzi();
                        com.google.android.gms.internal.measurement.zzdj zzdjVarZzaA = zzdiVar.zzaA();
                        zzaiVarZzi.zzg();
                        zzaiVarZzi.zzX();
                        Preconditions.checkNotNull(zzdjVarZzaA);
                        Preconditions.checkNotEmpty(zzdjVarZzaA.zzA());
                        Preconditions.checkState(zzdjVarZzaA.zzn());
                        zzaiVarZzi.zzy();
                        long jCurrentTimeMillis = zzaiVarZzi.zzx.zzax().currentTimeMillis();
                        long jZzo = zzdjVarZzaA.zzo();
                        zzaiVarZzi.zzx.zzc();
                        if (jZzo >= jCurrentTimeMillis - zzae.zzA()) {
                            long jZzo2 = zzdjVarZzaA.zzo();
                            zzaiVarZzi.zzx.zzc();
                            if (jZzo2 > zzae.zzA() + jCurrentTimeMillis) {
                                zzaiVarZzi.zzx.zzat().zze().zzd("Storing bundle outside of the max uploading time span. appId, now, timestamp", zzei.zzl(zzdjVarZzaA.zzA()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(zzdjVarZzaA.zzo()));
                            }
                        } else {
                            zzaiVarZzi.zzx.zzat().zze().zzd("Storing bundle outside of the max uploading time span. appId, now, timestamp", zzei.zzl(zzdjVarZzaA.zzA()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(zzdjVarZzaA.zzo()));
                        }
                        try {
                            byte[] bArrZzs = zzaiVarZzi.zza.zzn().zzs(zzdjVarZzaA.zzbp());
                            zzaiVarZzi.zzx.zzat().zzk().zzb("Saving bundle, size", Integer.valueOf(bArrZzs.length));
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("app_id", zzdjVarZzaA.zzA());
                            contentValues.put("bundle_end_timestamp", Long.valueOf(zzdjVarZzaA.zzo()));
                            contentValues.put("data", bArrZzs);
                            contentValues.put("has_realtime", Integer.valueOf(i16));
                            if (zzdjVarZzaA.zzab()) {
                                contentValues.put("retry_count", Integer.valueOf(zzdjVarZzaA.zzac()));
                            }
                            try {
                                if (zzaiVarZzi.zze().insert("queue", null, contentValues) == -1) {
                                    zzaiVarZzi.zzx.zzat().zzb().zzb("Failed to insert bundle (got -1). appId", zzei.zzl(zzdjVarZzaA.zzA()));
                                }
                            } catch (SQLiteException e2) {
                                zzaiVarZzi.zzx.zzat().zzb().zzc("Error storing bundle. appId", zzei.zzl(zzdjVarZzaA.zzA()), e2);
                            }
                        } catch (IOException e3) {
                            zzaiVarZzi.zzx.zzat().zzb().zzc("Data loss. Failed to serialize bundle. appId", zzei.zzl(zzdjVarZzaA.zzA()), e3);
                        }
                    }
                    zzai zzaiVarZzi2 = zzi();
                    List<Long> list2 = zzkcVar.zzb;
                    Preconditions.checkNotNull(list2);
                    zzaiVarZzi2.zzg();
                    zzaiVarZzi2.zzX();
                    StringBuilder sb = new StringBuilder("rowid in (");
                    for (int i27 = 0; i27 < list2.size(); i27++) {
                        if (i27 != 0) {
                            sb.append(",");
                        }
                        sb.append(list2.get(i27).longValue());
                    }
                    sb.append(")");
                    int iDelete = zzaiVarZzi2.zze().delete("raw_events", sb.toString(), null);
                    if (iDelete != list2.size()) {
                        zzaiVarZzi2.zzx.zzat().zzb().zzc("Deleted fewer rows from raw events table than expected", Integer.valueOf(iDelete), Integer.valueOf(list2.size()));
                    }
                    zzai zzaiVarZzi3 = zzi();
                    try {
                        zzaiVarZzi3.zze().execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{strZzA2, strZzA2});
                    } catch (SQLiteException e4) {
                        zzaiVarZzi3.zzx.zzat().zzb().zzc("Failed to remove unused event metadata. appId", zzei.zzl(strZzA2), e4);
                    }
                    zzi().zzc();
                    zzi().zzd();
                    return true;
                }
                zzi().zzc();
                zzi().zzd();
                return false;
            } catch (Throwable th3) {
                th = th3;
                Throwable th4 = th;
                zzi().zzd();
                throw th4;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    private final boolean zzag(com.google.android.gms.internal.measurement.zzda zzdaVar, com.google.android.gms.internal.measurement.zzda zzdaVar2) {
        Preconditions.checkArgument("_e".equals(zzdaVar.zzk()));
        zzn();
        com.google.android.gms.internal.measurement.zzdf zzdfVarZzz = zzkf.zzz(zzdaVar.zzaA(), "_sc");
        String strZzd = zzdfVarZzz == null ? null : zzdfVarZzz.zzd();
        zzn();
        com.google.android.gms.internal.measurement.zzdf zzdfVarZzz2 = zzkf.zzz(zzdaVar2.zzaA(), "_pc");
        String strZzd2 = zzdfVarZzz2 != null ? zzdfVarZzz2.zzd() : null;
        if (strZzd2 == null || !strZzd2.equals(strZzd)) {
            return false;
        }
        zzah(zzdaVar, zzdaVar2);
        return true;
    }

    private final void zzah(com.google.android.gms.internal.measurement.zzda zzdaVar, com.google.android.gms.internal.measurement.zzda zzdaVar2) {
        Preconditions.checkArgument("_e".equals(zzdaVar.zzk()));
        zzn();
        com.google.android.gms.internal.measurement.zzdf zzdfVarZzz = zzkf.zzz(zzdaVar.zzaA(), "_et");
        if (!zzdfVarZzz.zze() || zzdfVarZzz.zzf() <= 0) {
            return;
        }
        long jZzf = zzdfVarZzz.zzf();
        zzn();
        com.google.android.gms.internal.measurement.zzdf zzdfVarZzz2 = zzkf.zzz(zzdaVar2.zzaA(), "_et");
        if (zzdfVarZzz2 != null && zzdfVarZzz2.zzf() > 0) {
            jZzf += zzdfVarZzz2.zzf();
        }
        zzn();
        zzkf.zzx(zzdaVar2, "_et", Long.valueOf(jZzf));
        zzn();
        zzkf.zzx(zzdaVar, "_fr", 1L);
    }

    private final boolean zzai() {
        this.zzl.zzau().zzg();
        zzs();
        return zzi().zzE() || !TextUtils.isEmpty(zzi().zzw());
    }

    private final void zzaj() {
        long jMax;
        long jMax2;
        this.zzl.zzau().zzg();
        zzs();
        if (this.zza > 0) {
            long jAbs = Utilities.MILLIS_IN_HOUR - Math.abs(this.zzl.zzax().elapsedRealtime() - this.zza);
            if (jAbs > 0) {
                this.zzl.zzat().zzk().zzb("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(jAbs));
                zzj().zzb();
                zzk().zzd();
                return;
            }
            this.zza = 0L;
        }
        if (!this.zzl.zzL() || !zzai()) {
            this.zzl.zzat().zzk().zza("Nothing to upload or uploading impossible");
            zzj().zzb();
            zzk().zzd();
            return;
        }
        long jCurrentTimeMillis = this.zzl.zzax().currentTimeMillis();
        this.zzl.zzc();
        long jMax3 = Math.max(0L, zzdw.zzz.zzb(null).longValue());
        boolean z = true;
        if (!zzi().zzF() && !zzi().zzx()) {
            z = false;
        }
        if (z) {
            String strZzu = this.zzl.zzc().zzu();
            if (TextUtils.isEmpty(strZzu) || ".none.".equals(strZzu)) {
                this.zzl.zzc();
                jMax = Math.max(0L, zzdw.zzt.zzb(null).longValue());
            } else {
                this.zzl.zzc();
                jMax = Math.max(0L, zzdw.zzu.zzb(null).longValue());
            }
        } else {
            this.zzl.zzc();
            jMax = Math.max(0L, zzdw.zzs.zzb(null).longValue());
        }
        long jZza = this.zzl.zzd().zzc.zza();
        long jZza2 = this.zzl.zzd().zzd.zza();
        boolean z2 = z;
        long jMax4 = Math.max(zzi().zzB(), zzi().zzD());
        if (jMax4 != 0) {
            long jAbs2 = jCurrentTimeMillis - Math.abs(jMax4 - jCurrentTimeMillis);
            long jAbs3 = Math.abs(jZza - jCurrentTimeMillis);
            long jAbs4 = jCurrentTimeMillis - Math.abs(jZza2 - jCurrentTimeMillis);
            long jMax5 = Math.max(jCurrentTimeMillis - jAbs3, jAbs4);
            jMax2 = jAbs2 + jMax3;
            if (z2 && jMax5 > 0) {
                jMax2 = Math.min(jAbs2, jMax5) + jMax;
            }
            if (!zzn().zzq(jMax5, jMax)) {
                jMax2 = jMax5 + jMax;
            }
            if (jAbs4 != 0 && jAbs4 >= jAbs2) {
                int i = 0;
                while (true) {
                    this.zzl.zzc();
                    if (i >= Math.min(20, Math.max(0, zzdw.zzB.zzb(null).intValue()))) {
                        jMax2 = 0;
                        break;
                    }
                    this.zzl.zzc();
                    jMax2 += Math.max(0L, zzdw.zzA.zzb(null).longValue()) * (1 << i);
                    if (jMax2 > jAbs4) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        } else {
            jMax2 = 0;
            break;
        }
        if (jMax2 == 0) {
            this.zzl.zzat().zzk().zza("Next upload time is 0");
            zzj().zzb();
            zzk().zzd();
            return;
        }
        if (!zzh().zzb()) {
            this.zzl.zzat().zzk().zza("No network");
            zzj().zza();
            zzk().zzd();
            return;
        }
        long jZza3 = this.zzl.zzd().zze.zza();
        this.zzl.zzc();
        long jMax6 = Math.max(0L, zzdw.zzq.zzb(null).longValue());
        if (!zzn().zzq(jZza3, jMax6)) {
            jMax2 = Math.max(jMax2, jZza3 + jMax6);
        }
        zzj().zzb();
        long jCurrentTimeMillis2 = jMax2 - this.zzl.zzax().currentTimeMillis();
        if (jCurrentTimeMillis2 <= 0) {
            this.zzl.zzc();
            jCurrentTimeMillis2 = Math.max(0L, zzdw.zzv.zzb(null).longValue());
            this.zzl.zzd().zzc.zzb(this.zzl.zzax().currentTimeMillis());
        }
        this.zzl.zzat().zzk().zzb("Upload scheduled in approximately ms", Long.valueOf(jCurrentTimeMillis2));
        zzk().zzc(jCurrentTimeMillis2);
    }

    private final void zzak() {
        this.zzl.zzau().zzg();
        if (this.zzr || this.zzs || this.zzt) {
            this.zzl.zzat().zzk().zzd("Not stopping services. fetch, network, upload", Boolean.valueOf(this.zzr), Boolean.valueOf(this.zzs), Boolean.valueOf(this.zzt));
            return;
        }
        this.zzl.zzat().zzk().zza("Stopping uploading service(s)");
        List<Runnable> list = this.zzo;
        if (list == null) {
            return;
        }
        Iterator<Runnable> it = list.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        this.zzo.clear();
    }

    private final Boolean zzal(zzg zzgVar) {
        try {
            if (zzgVar.zzv() != -2147483648L) {
                if (zzgVar.zzv() == Wrappers.packageManager(this.zzl.zzaw()).getPackageInfo(zzgVar.zzc(), 0).versionCode) {
                    return true;
                }
            } else {
                String str = Wrappers.packageManager(this.zzl.zzaw()).getPackageInfo(zzgVar.zzc(), 0).versionName;
                if (zzgVar.zzt() != null && zzgVar.zzt().equals(str)) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private final zzp zzam(String str) {
        zzg zzgVarZzs = zzi().zzs(str);
        if (zzgVarZzs == null || TextUtils.isEmpty(zzgVarZzs.zzt())) {
            this.zzl.zzat().zzj().zzb("No app data available; dropping", str);
            return null;
        }
        Boolean boolZzal = zzal(zzgVarZzs);
        if (boolZzal != null && !boolZzal.booleanValue()) {
            this.zzl.zzat().zzb().zzb("App version does not match; dropping. appId", zzei.zzl(str));
            return null;
        }
        String strZzf = zzgVarZzs.zzf();
        String strZzt = zzgVarZzs.zzt();
        long jZzv = zzgVarZzs.zzv();
        String strZzx = zzgVarZzs.zzx();
        long jZzz = zzgVarZzs.zzz();
        long jZzB = zzgVarZzs.zzB();
        boolean zZzF = zzgVarZzs.zzF();
        String strZzn = zzgVarZzs.zzn();
        long jZzad = zzgVarZzs.zzad();
        boolean zZzaf = zzgVarZzs.zzaf();
        String strZzh = zzgVarZzs.zzh();
        Boolean boolZzah = zzgVarZzs.zzah();
        long jZzD = zzgVarZzs.zzD();
        List<String> listZzaj = zzgVarZzs.zzaj();
        zzmg.zzb();
        String strZzj = this.zzl.zzc().zzn(str, zzdw.zzah) ? zzgVarZzs.zzj() : null;
        zzlc.zzb();
        return new zzp(str, strZzf, strZzt, jZzv, strZzx, jZzz, jZzB, (String) null, zZzF, false, strZzn, jZzad, 0L, 0, zZzaf, false, strZzh, boolZzah, jZzD, listZzaj, strZzj, this.zzl.zzc().zzn(null, zzdw.zzay) ? zzx(str).zzd() : "");
    }

    private final boolean zzan(zzp zzpVar) {
        zzmg.zzb();
        if (this.zzl.zzc().zzn(zzpVar.zza, zzdw.zzah)) {
            return (TextUtils.isEmpty(zzpVar.zzb) && TextUtils.isEmpty(zzpVar.zzu) && TextUtils.isEmpty(zzpVar.zzq)) ? false : true;
        }
        return (TextUtils.isEmpty(zzpVar.zzb) && TextUtils.isEmpty(zzpVar.zzq)) ? false : true;
    }

    private static final void zzao(zzjv zzjvVar) {
        if (zzjvVar == null) {
            throw new IllegalStateException("Upload Component not created");
        }
        if (zzjvVar.zzW()) {
            return;
        }
        String strValueOf = String.valueOf(zzjvVar.getClass());
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 27);
        sb.append("Component not initialized: ");
        sb.append(strValueOf);
        throw new IllegalStateException(sb.toString());
    }

    final void zzA(zzas zzasVar, zzp zzpVar) {
        zzej zzejVarZza = zzej.zza(zzasVar);
        this.zzl.zzl().zzH(zzejVarZza.zzd, zzi().zzI(zzpVar.zza));
        this.zzl.zzl().zzG(zzejVarZza, this.zzl.zzc().zzd(zzpVar.zza));
        zzas zzasVarZzb = zzejVarZza.zzb();
        if (this.zzl.zzc().zzn(null, zzdw.zzac) && Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(zzasVarZzb.zza) && "referrer API v2".equals(zzasVarZzb.zzb.zzd("_cis"))) {
            String strZzd = zzasVarZzb.zzb.zzd("gclid");
            if (!TextUtils.isEmpty(strZzd)) {
                zzN(new zzkg("_lgclid", zzasVarZzb.zzd, strZzd, DebugKt.DEBUG_PROPERTY_VALUE_AUTO), zzpVar);
            }
        }
        zzB(zzasVarZzb, zzpVar);
    }

    final void zzB(zzas zzasVar, zzp zzpVar) {
        List<zzaa> listZzr;
        List<zzaa> listZzr2;
        List<zzaa> listZzr3;
        zzas zzasVar2 = zzasVar;
        Preconditions.checkNotNull(zzpVar);
        Preconditions.checkNotEmpty(zzpVar.zza);
        this.zzl.zzau().zzg();
        zzs();
        String str = zzpVar.zza;
        long j = zzasVar2.zzd;
        zzn();
        if (zzkf.zzy(zzasVar, zzpVar)) {
            if (!zzpVar.zzh) {
                zzX(zzpVar);
                return;
            }
            List<String> list = zzpVar.zzt;
            if (list != null) {
                if (!list.contains(zzasVar2.zza)) {
                    this.zzl.zzat().zzj().zzd("Dropping non-safelisted event. appId, event name, origin", str, zzasVar2.zza, zzasVar2.zzc);
                    return;
                } else {
                    Bundle bundleZzf = zzasVar2.zzb.zzf();
                    bundleZzf.putLong("ga_safelisted", 1L);
                    zzasVar2 = new zzas(zzasVar2.zza, new zzaq(bundleZzf), zzasVar2.zzc, zzasVar2.zzd);
                }
            }
            zzi().zzb();
            try {
                zzai zzaiVarZzi = zzi();
                Preconditions.checkNotEmpty(str);
                zzaiVarZzi.zzg();
                zzaiVarZzi.zzX();
                if (j < 0) {
                    zzaiVarZzi.zzx.zzat().zze().zzc("Invalid time querying timed out conditional properties", zzei.zzl(str), Long.valueOf(j));
                    listZzr = Collections.emptyList();
                } else {
                    listZzr = zzaiVarZzi.zzr("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str, String.valueOf(j)});
                }
                for (zzaa zzaaVar : listZzr) {
                    if (zzaaVar != null) {
                        this.zzl.zzat().zzk().zzd("User property timed out", zzaaVar.zza, this.zzl.zzm().zze(zzaaVar.zzc.zzb), zzaaVar.zzc.zza());
                        zzas zzasVar3 = zzaaVar.zzg;
                        if (zzasVar3 != null) {
                            zzC(new zzas(zzasVar3, j), zzpVar);
                        }
                        zzi().zzp(str, zzaaVar.zzc.zzb);
                    }
                }
                zzai zzaiVarZzi2 = zzi();
                Preconditions.checkNotEmpty(str);
                zzaiVarZzi2.zzg();
                zzaiVarZzi2.zzX();
                if (j < 0) {
                    zzaiVarZzi2.zzx.zzat().zze().zzc("Invalid time querying expired conditional properties", zzei.zzl(str), Long.valueOf(j));
                    listZzr2 = Collections.emptyList();
                } else {
                    listZzr2 = zzaiVarZzi2.zzr("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str, String.valueOf(j)});
                }
                ArrayList arrayList = new ArrayList(listZzr2.size());
                for (zzaa zzaaVar2 : listZzr2) {
                    if (zzaaVar2 != null) {
                        this.zzl.zzat().zzk().zzd("User property expired", zzaaVar2.zza, this.zzl.zzm().zze(zzaaVar2.zzc.zzb), zzaaVar2.zzc.zza());
                        zzi().zzi(str, zzaaVar2.zzc.zzb);
                        zzas zzasVar4 = zzaaVar2.zzk;
                        if (zzasVar4 != null) {
                            arrayList.add(zzasVar4);
                        }
                        zzi().zzp(str, zzaaVar2.zzc.zzb);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    zzC(new zzas((zzas) it.next(), j), zzpVar);
                }
                zzai zzaiVarZzi3 = zzi();
                String str2 = zzasVar2.zza;
                Preconditions.checkNotEmpty(str);
                Preconditions.checkNotEmpty(str2);
                zzaiVarZzi3.zzg();
                zzaiVarZzi3.zzX();
                if (j < 0) {
                    zzaiVarZzi3.zzx.zzat().zze().zzd("Invalid time querying triggered conditional properties", zzei.zzl(str), zzaiVarZzi3.zzx.zzm().zzc(str2), Long.valueOf(j));
                    listZzr3 = Collections.emptyList();
                } else {
                    listZzr3 = zzaiVarZzi3.zzr("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str, str2, String.valueOf(j)});
                }
                ArrayList arrayList2 = new ArrayList(listZzr3.size());
                for (zzaa zzaaVar3 : listZzr3) {
                    if (zzaaVar3 != null) {
                        zzkg zzkgVar = zzaaVar3.zzc;
                        zzki zzkiVar = new zzki(zzaaVar3.zza, zzaaVar3.zzb, zzkgVar.zzb, j, zzkgVar.zza());
                        if (zzi().zzj(zzkiVar)) {
                            this.zzl.zzat().zzk().zzd("User property triggered", zzaaVar3.zza, this.zzl.zzm().zze(zzkiVar.zzc), zzkiVar.zze);
                        } else {
                            this.zzl.zzat().zzb().zzd("Too many active user properties, ignoring", zzei.zzl(zzaaVar3.zza), this.zzl.zzm().zze(zzkiVar.zzc), zzkiVar.zze);
                        }
                        zzas zzasVar5 = zzaaVar3.zzi;
                        if (zzasVar5 != null) {
                            arrayList2.add(zzasVar5);
                        }
                        zzaaVar3.zzc = new zzkg(zzkiVar);
                        zzaaVar3.zze = true;
                        zzi().zzn(zzaaVar3);
                    }
                }
                zzC(zzasVar2, zzpVar);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    zzC(new zzas((zzas) it2.next(), j), zzpVar);
                }
                zzi().zzc();
            } finally {
                zzi().zzd();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0323 A[Catch: all -> 0x0b91, TryCatch #1 {all -> 0x0b91, blocks: (B:41:0x017e, B:44:0x018e, B:46:0x0199, B:51:0x01a5, B:103:0x0362, B:112:0x0399, B:114:0x03d9, B:116:0x03de, B:117:0x03f7, B:121:0x0408, B:123:0x0422, B:125:0x0429, B:126:0x0442, B:131:0x046c, B:135:0x048f, B:136:0x04a8, B:139:0x04b7, B:142:0x04d8, B:143:0x04f0, B:145:0x04fa, B:147:0x0506, B:149:0x050c, B:150:0x0517, B:151:0x0524, B:153:0x0539, B:155:0x054a, B:167:0x0573, B:168:0x058a, B:170:0x05b4, B:173:0x05cd, B:176:0x0615, B:178:0x0641, B:180:0x067f, B:181:0x0684, B:183:0x068c, B:184:0x0691, B:186:0x0699, B:187:0x069e, B:189:0x06a7, B:190:0x06ab, B:192:0x06b8, B:193:0x06bd, B:195:0x06cf, B:196:0x06e6, B:198:0x06f9, B:200:0x0703, B:202:0x070b, B:203:0x0710, B:205:0x071a, B:207:0x0724, B:209:0x072c, B:215:0x0749, B:217:0x0751, B:218:0x0754, B:220:0x076b, B:223:0x0773, B:224:0x078d, B:226:0x0793, B:228:0x07a8, B:230:0x07b4, B:232:0x07c1, B:236:0x07db, B:237:0x07eb, B:241:0x07f4, B:242:0x07f7, B:244:0x0819, B:253:0x084b, B:255:0x0891, B:256:0x0896, B:258:0x089e, B:260:0x08b0, B:262:0x08b7, B:264:0x08bd, B:261:0x08b4, B:265:0x08c0, B:267:0x08cc, B:269:0x08e7, B:271:0x08f6, B:273:0x0912, B:278:0x0928, B:280:0x095e, B:281:0x0963, B:277:0x091c, B:270:0x08ef, B:282:0x096f, B:284:0x0981, B:289:0x0998, B:291:0x09a2, B:292:0x09a9, B:293:0x09b5, B:295:0x09bb, B:297:0x09ea, B:298:0x0a2f, B:299:0x0a3b, B:300:0x0a46, B:302:0x0a4c, B:310:0x0a97, B:311:0x0ae7, B:313:0x0af8, B:327:0x0b5e, B:316:0x0b10, B:318:0x0b14, B:305:0x0a59, B:307:0x0a81, B:322:0x0b2d, B:323:0x0b44, B:326:0x0b47, B:286:0x0987, B:288:0x0991, B:246:0x081f, B:248:0x0831, B:250:0x0835, B:252:0x0840, B:210:0x0732, B:212:0x073c, B:214:0x0744, B:177:0x0633, B:164:0x055b, B:106:0x037a, B:107:0x0381, B:109:0x0387, B:111:0x0393, B:57:0x01bd, B:60:0x01ca, B:62:0x01e1, B:68:0x01ff, B:76:0x023f, B:78:0x0245, B:80:0x0253, B:82:0x025f, B:85:0x026b, B:87:0x0275, B:90:0x027c, B:99:0x0319, B:101:0x0323, B:92:0x02b0, B:93:0x02d6, B:98:0x02fd, B:97:0x02ea, B:84:0x0265, B:71:0x020d, B:75:0x0235), top: B:335:0x017e, inners: #0, #2, #3, #7 }] */
    /* JADX WARN: Code duplicated, block: B:239:0x07f1  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ca A[Catch: all -> 0x0b91, TRY_ENTER, TryCatch #1 {all -> 0x0b91, blocks: (B:41:0x017e, B:44:0x018e, B:46:0x0199, B:51:0x01a5, B:103:0x0362, B:112:0x0399, B:114:0x03d9, B:116:0x03de, B:117:0x03f7, B:121:0x0408, B:123:0x0422, B:125:0x0429, B:126:0x0442, B:131:0x046c, B:135:0x048f, B:136:0x04a8, B:139:0x04b7, B:142:0x04d8, B:143:0x04f0, B:145:0x04fa, B:147:0x0506, B:149:0x050c, B:150:0x0517, B:151:0x0524, B:153:0x0539, B:155:0x054a, B:167:0x0573, B:168:0x058a, B:170:0x05b4, B:173:0x05cd, B:176:0x0615, B:178:0x0641, B:180:0x067f, B:181:0x0684, B:183:0x068c, B:184:0x0691, B:186:0x0699, B:187:0x069e, B:189:0x06a7, B:190:0x06ab, B:192:0x06b8, B:193:0x06bd, B:195:0x06cf, B:196:0x06e6, B:198:0x06f9, B:200:0x0703, B:202:0x070b, B:203:0x0710, B:205:0x071a, B:207:0x0724, B:209:0x072c, B:215:0x0749, B:217:0x0751, B:218:0x0754, B:220:0x076b, B:223:0x0773, B:224:0x078d, B:226:0x0793, B:228:0x07a8, B:230:0x07b4, B:232:0x07c1, B:236:0x07db, B:237:0x07eb, B:241:0x07f4, B:242:0x07f7, B:244:0x0819, B:253:0x084b, B:255:0x0891, B:256:0x0896, B:258:0x089e, B:260:0x08b0, B:262:0x08b7, B:264:0x08bd, B:261:0x08b4, B:265:0x08c0, B:267:0x08cc, B:269:0x08e7, B:271:0x08f6, B:273:0x0912, B:278:0x0928, B:280:0x095e, B:281:0x0963, B:277:0x091c, B:270:0x08ef, B:282:0x096f, B:284:0x0981, B:289:0x0998, B:291:0x09a2, B:292:0x09a9, B:293:0x09b5, B:295:0x09bb, B:297:0x09ea, B:298:0x0a2f, B:299:0x0a3b, B:300:0x0a46, B:302:0x0a4c, B:310:0x0a97, B:311:0x0ae7, B:313:0x0af8, B:327:0x0b5e, B:316:0x0b10, B:318:0x0b14, B:305:0x0a59, B:307:0x0a81, B:322:0x0b2d, B:323:0x0b44, B:326:0x0b47, B:286:0x0987, B:288:0x0991, B:246:0x081f, B:248:0x0831, B:250:0x0835, B:252:0x0840, B:210:0x0732, B:212:0x073c, B:214:0x0744, B:177:0x0633, B:164:0x055b, B:106:0x037a, B:107:0x0381, B:109:0x0387, B:111:0x0393, B:57:0x01bd, B:60:0x01ca, B:62:0x01e1, B:68:0x01ff, B:76:0x023f, B:78:0x0245, B:80:0x0253, B:82:0x025f, B:85:0x026b, B:87:0x0275, B:90:0x027c, B:99:0x0319, B:101:0x0323, B:92:0x02b0, B:93:0x02d6, B:98:0x02fd, B:97:0x02ea, B:84:0x0265, B:71:0x020d, B:75:0x0235), top: B:335:0x017e, inners: #0, #2, #3, #7 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01e1 A[Catch: all -> 0x0b91, TryCatch #1 {all -> 0x0b91, blocks: (B:41:0x017e, B:44:0x018e, B:46:0x0199, B:51:0x01a5, B:103:0x0362, B:112:0x0399, B:114:0x03d9, B:116:0x03de, B:117:0x03f7, B:121:0x0408, B:123:0x0422, B:125:0x0429, B:126:0x0442, B:131:0x046c, B:135:0x048f, B:136:0x04a8, B:139:0x04b7, B:142:0x04d8, B:143:0x04f0, B:145:0x04fa, B:147:0x0506, B:149:0x050c, B:150:0x0517, B:151:0x0524, B:153:0x0539, B:155:0x054a, B:167:0x0573, B:168:0x058a, B:170:0x05b4, B:173:0x05cd, B:176:0x0615, B:178:0x0641, B:180:0x067f, B:181:0x0684, B:183:0x068c, B:184:0x0691, B:186:0x0699, B:187:0x069e, B:189:0x06a7, B:190:0x06ab, B:192:0x06b8, B:193:0x06bd, B:195:0x06cf, B:196:0x06e6, B:198:0x06f9, B:200:0x0703, B:202:0x070b, B:203:0x0710, B:205:0x071a, B:207:0x0724, B:209:0x072c, B:215:0x0749, B:217:0x0751, B:218:0x0754, B:220:0x076b, B:223:0x0773, B:224:0x078d, B:226:0x0793, B:228:0x07a8, B:230:0x07b4, B:232:0x07c1, B:236:0x07db, B:237:0x07eb, B:241:0x07f4, B:242:0x07f7, B:244:0x0819, B:253:0x084b, B:255:0x0891, B:256:0x0896, B:258:0x089e, B:260:0x08b0, B:262:0x08b7, B:264:0x08bd, B:261:0x08b4, B:265:0x08c0, B:267:0x08cc, B:269:0x08e7, B:271:0x08f6, B:273:0x0912, B:278:0x0928, B:280:0x095e, B:281:0x0963, B:277:0x091c, B:270:0x08ef, B:282:0x096f, B:284:0x0981, B:289:0x0998, B:291:0x09a2, B:292:0x09a9, B:293:0x09b5, B:295:0x09bb, B:297:0x09ea, B:298:0x0a2f, B:299:0x0a3b, B:300:0x0a46, B:302:0x0a4c, B:310:0x0a97, B:311:0x0ae7, B:313:0x0af8, B:327:0x0b5e, B:316:0x0b10, B:318:0x0b14, B:305:0x0a59, B:307:0x0a81, B:322:0x0b2d, B:323:0x0b44, B:326:0x0b47, B:286:0x0987, B:288:0x0991, B:246:0x081f, B:248:0x0831, B:250:0x0835, B:252:0x0840, B:210:0x0732, B:212:0x073c, B:214:0x0744, B:177:0x0633, B:164:0x055b, B:106:0x037a, B:107:0x0381, B:109:0x0387, B:111:0x0393, B:57:0x01bd, B:60:0x01ca, B:62:0x01e1, B:68:0x01ff, B:76:0x023f, B:78:0x0245, B:80:0x0253, B:82:0x025f, B:85:0x026b, B:87:0x0275, B:90:0x027c, B:99:0x0319, B:101:0x0323, B:92:0x02b0, B:93:0x02d6, B:98:0x02fd, B:97:0x02ea, B:84:0x0265, B:71:0x020d, B:75:0x0235), top: B:335:0x017e, inners: #0, #2, #3, #7 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:74:0x0233  */
    /* JADX WARN: Code duplicated, block: B:78:0x0245 A[Catch: all -> 0x0b91, TryCatch #1 {all -> 0x0b91, blocks: (B:41:0x017e, B:44:0x018e, B:46:0x0199, B:51:0x01a5, B:103:0x0362, B:112:0x0399, B:114:0x03d9, B:116:0x03de, B:117:0x03f7, B:121:0x0408, B:123:0x0422, B:125:0x0429, B:126:0x0442, B:131:0x046c, B:135:0x048f, B:136:0x04a8, B:139:0x04b7, B:142:0x04d8, B:143:0x04f0, B:145:0x04fa, B:147:0x0506, B:149:0x050c, B:150:0x0517, B:151:0x0524, B:153:0x0539, B:155:0x054a, B:167:0x0573, B:168:0x058a, B:170:0x05b4, B:173:0x05cd, B:176:0x0615, B:178:0x0641, B:180:0x067f, B:181:0x0684, B:183:0x068c, B:184:0x0691, B:186:0x0699, B:187:0x069e, B:189:0x06a7, B:190:0x06ab, B:192:0x06b8, B:193:0x06bd, B:195:0x06cf, B:196:0x06e6, B:198:0x06f9, B:200:0x0703, B:202:0x070b, B:203:0x0710, B:205:0x071a, B:207:0x0724, B:209:0x072c, B:215:0x0749, B:217:0x0751, B:218:0x0754, B:220:0x076b, B:223:0x0773, B:224:0x078d, B:226:0x0793, B:228:0x07a8, B:230:0x07b4, B:232:0x07c1, B:236:0x07db, B:237:0x07eb, B:241:0x07f4, B:242:0x07f7, B:244:0x0819, B:253:0x084b, B:255:0x0891, B:256:0x0896, B:258:0x089e, B:260:0x08b0, B:262:0x08b7, B:264:0x08bd, B:261:0x08b4, B:265:0x08c0, B:267:0x08cc, B:269:0x08e7, B:271:0x08f6, B:273:0x0912, B:278:0x0928, B:280:0x095e, B:281:0x0963, B:277:0x091c, B:270:0x08ef, B:282:0x096f, B:284:0x0981, B:289:0x0998, B:291:0x09a2, B:292:0x09a9, B:293:0x09b5, B:295:0x09bb, B:297:0x09ea, B:298:0x0a2f, B:299:0x0a3b, B:300:0x0a46, B:302:0x0a4c, B:310:0x0a97, B:311:0x0ae7, B:313:0x0af8, B:327:0x0b5e, B:316:0x0b10, B:318:0x0b14, B:305:0x0a59, B:307:0x0a81, B:322:0x0b2d, B:323:0x0b44, B:326:0x0b47, B:286:0x0987, B:288:0x0991, B:246:0x081f, B:248:0x0831, B:250:0x0835, B:252:0x0840, B:210:0x0732, B:212:0x073c, B:214:0x0744, B:177:0x0633, B:164:0x055b, B:106:0x037a, B:107:0x0381, B:109:0x0387, B:111:0x0393, B:57:0x01bd, B:60:0x01ca, B:62:0x01e1, B:68:0x01ff, B:76:0x023f, B:78:0x0245, B:80:0x0253, B:82:0x025f, B:85:0x026b, B:87:0x0275, B:90:0x027c, B:99:0x0319, B:101:0x0323, B:92:0x02b0, B:93:0x02d6, B:98:0x02fd, B:97:0x02ea, B:84:0x0265, B:71:0x020d, B:75:0x0235), top: B:335:0x017e, inners: #0, #2, #3, #7 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0253 A[Catch: all -> 0x0b91, TryCatch #1 {all -> 0x0b91, blocks: (B:41:0x017e, B:44:0x018e, B:46:0x0199, B:51:0x01a5, B:103:0x0362, B:112:0x0399, B:114:0x03d9, B:116:0x03de, B:117:0x03f7, B:121:0x0408, B:123:0x0422, B:125:0x0429, B:126:0x0442, B:131:0x046c, B:135:0x048f, B:136:0x04a8, B:139:0x04b7, B:142:0x04d8, B:143:0x04f0, B:145:0x04fa, B:147:0x0506, B:149:0x050c, B:150:0x0517, B:151:0x0524, B:153:0x0539, B:155:0x054a, B:167:0x0573, B:168:0x058a, B:170:0x05b4, B:173:0x05cd, B:176:0x0615, B:178:0x0641, B:180:0x067f, B:181:0x0684, B:183:0x068c, B:184:0x0691, B:186:0x0699, B:187:0x069e, B:189:0x06a7, B:190:0x06ab, B:192:0x06b8, B:193:0x06bd, B:195:0x06cf, B:196:0x06e6, B:198:0x06f9, B:200:0x0703, B:202:0x070b, B:203:0x0710, B:205:0x071a, B:207:0x0724, B:209:0x072c, B:215:0x0749, B:217:0x0751, B:218:0x0754, B:220:0x076b, B:223:0x0773, B:224:0x078d, B:226:0x0793, B:228:0x07a8, B:230:0x07b4, B:232:0x07c1, B:236:0x07db, B:237:0x07eb, B:241:0x07f4, B:242:0x07f7, B:244:0x0819, B:253:0x084b, B:255:0x0891, B:256:0x0896, B:258:0x089e, B:260:0x08b0, B:262:0x08b7, B:264:0x08bd, B:261:0x08b4, B:265:0x08c0, B:267:0x08cc, B:269:0x08e7, B:271:0x08f6, B:273:0x0912, B:278:0x0928, B:280:0x095e, B:281:0x0963, B:277:0x091c, B:270:0x08ef, B:282:0x096f, B:284:0x0981, B:289:0x0998, B:291:0x09a2, B:292:0x09a9, B:293:0x09b5, B:295:0x09bb, B:297:0x09ea, B:298:0x0a2f, B:299:0x0a3b, B:300:0x0a46, B:302:0x0a4c, B:310:0x0a97, B:311:0x0ae7, B:313:0x0af8, B:327:0x0b5e, B:316:0x0b10, B:318:0x0b14, B:305:0x0a59, B:307:0x0a81, B:322:0x0b2d, B:323:0x0b44, B:326:0x0b47, B:286:0x0987, B:288:0x0991, B:246:0x081f, B:248:0x0831, B:250:0x0835, B:252:0x0840, B:210:0x0732, B:212:0x073c, B:214:0x0744, B:177:0x0633, B:164:0x055b, B:106:0x037a, B:107:0x0381, B:109:0x0387, B:111:0x0393, B:57:0x01bd, B:60:0x01ca, B:62:0x01e1, B:68:0x01ff, B:76:0x023f, B:78:0x0245, B:80:0x0253, B:82:0x025f, B:85:0x026b, B:87:0x0275, B:90:0x027c, B:99:0x0319, B:101:0x0323, B:92:0x02b0, B:93:0x02d6, B:98:0x02fd, B:97:0x02ea, B:84:0x0265, B:71:0x020d, B:75:0x0235), top: B:335:0x017e, inners: #0, #2, #3, #7 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x025f A[Catch: all -> 0x0b91, TryCatch #1 {all -> 0x0b91, blocks: (B:41:0x017e, B:44:0x018e, B:46:0x0199, B:51:0x01a5, B:103:0x0362, B:112:0x0399, B:114:0x03d9, B:116:0x03de, B:117:0x03f7, B:121:0x0408, B:123:0x0422, B:125:0x0429, B:126:0x0442, B:131:0x046c, B:135:0x048f, B:136:0x04a8, B:139:0x04b7, B:142:0x04d8, B:143:0x04f0, B:145:0x04fa, B:147:0x0506, B:149:0x050c, B:150:0x0517, B:151:0x0524, B:153:0x0539, B:155:0x054a, B:167:0x0573, B:168:0x058a, B:170:0x05b4, B:173:0x05cd, B:176:0x0615, B:178:0x0641, B:180:0x067f, B:181:0x0684, B:183:0x068c, B:184:0x0691, B:186:0x0699, B:187:0x069e, B:189:0x06a7, B:190:0x06ab, B:192:0x06b8, B:193:0x06bd, B:195:0x06cf, B:196:0x06e6, B:198:0x06f9, B:200:0x0703, B:202:0x070b, B:203:0x0710, B:205:0x071a, B:207:0x0724, B:209:0x072c, B:215:0x0749, B:217:0x0751, B:218:0x0754, B:220:0x076b, B:223:0x0773, B:224:0x078d, B:226:0x0793, B:228:0x07a8, B:230:0x07b4, B:232:0x07c1, B:236:0x07db, B:237:0x07eb, B:241:0x07f4, B:242:0x07f7, B:244:0x0819, B:253:0x084b, B:255:0x0891, B:256:0x0896, B:258:0x089e, B:260:0x08b0, B:262:0x08b7, B:264:0x08bd, B:261:0x08b4, B:265:0x08c0, B:267:0x08cc, B:269:0x08e7, B:271:0x08f6, B:273:0x0912, B:278:0x0928, B:280:0x095e, B:281:0x0963, B:277:0x091c, B:270:0x08ef, B:282:0x096f, B:284:0x0981, B:289:0x0998, B:291:0x09a2, B:292:0x09a9, B:293:0x09b5, B:295:0x09bb, B:297:0x09ea, B:298:0x0a2f, B:299:0x0a3b, B:300:0x0a46, B:302:0x0a4c, B:310:0x0a97, B:311:0x0ae7, B:313:0x0af8, B:327:0x0b5e, B:316:0x0b10, B:318:0x0b14, B:305:0x0a59, B:307:0x0a81, B:322:0x0b2d, B:323:0x0b44, B:326:0x0b47, B:286:0x0987, B:288:0x0991, B:246:0x081f, B:248:0x0831, B:250:0x0835, B:252:0x0840, B:210:0x0732, B:212:0x073c, B:214:0x0744, B:177:0x0633, B:164:0x055b, B:106:0x037a, B:107:0x0381, B:109:0x0387, B:111:0x0393, B:57:0x01bd, B:60:0x01ca, B:62:0x01e1, B:68:0x01ff, B:76:0x023f, B:78:0x0245, B:80:0x0253, B:82:0x025f, B:85:0x026b, B:87:0x0275, B:90:0x027c, B:99:0x0319, B:101:0x0323, B:92:0x02b0, B:93:0x02d6, B:98:0x02fd, B:97:0x02ea, B:84:0x0265, B:71:0x020d, B:75:0x0235), top: B:335:0x017e, inners: #0, #2, #3, #7 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0265 A[Catch: all -> 0x0b91, TryCatch #1 {all -> 0x0b91, blocks: (B:41:0x017e, B:44:0x018e, B:46:0x0199, B:51:0x01a5, B:103:0x0362, B:112:0x0399, B:114:0x03d9, B:116:0x03de, B:117:0x03f7, B:121:0x0408, B:123:0x0422, B:125:0x0429, B:126:0x0442, B:131:0x046c, B:135:0x048f, B:136:0x04a8, B:139:0x04b7, B:142:0x04d8, B:143:0x04f0, B:145:0x04fa, B:147:0x0506, B:149:0x050c, B:150:0x0517, B:151:0x0524, B:153:0x0539, B:155:0x054a, B:167:0x0573, B:168:0x058a, B:170:0x05b4, B:173:0x05cd, B:176:0x0615, B:178:0x0641, B:180:0x067f, B:181:0x0684, B:183:0x068c, B:184:0x0691, B:186:0x0699, B:187:0x069e, B:189:0x06a7, B:190:0x06ab, B:192:0x06b8, B:193:0x06bd, B:195:0x06cf, B:196:0x06e6, B:198:0x06f9, B:200:0x0703, B:202:0x070b, B:203:0x0710, B:205:0x071a, B:207:0x0724, B:209:0x072c, B:215:0x0749, B:217:0x0751, B:218:0x0754, B:220:0x076b, B:223:0x0773, B:224:0x078d, B:226:0x0793, B:228:0x07a8, B:230:0x07b4, B:232:0x07c1, B:236:0x07db, B:237:0x07eb, B:241:0x07f4, B:242:0x07f7, B:244:0x0819, B:253:0x084b, B:255:0x0891, B:256:0x0896, B:258:0x089e, B:260:0x08b0, B:262:0x08b7, B:264:0x08bd, B:261:0x08b4, B:265:0x08c0, B:267:0x08cc, B:269:0x08e7, B:271:0x08f6, B:273:0x0912, B:278:0x0928, B:280:0x095e, B:281:0x0963, B:277:0x091c, B:270:0x08ef, B:282:0x096f, B:284:0x0981, B:289:0x0998, B:291:0x09a2, B:292:0x09a9, B:293:0x09b5, B:295:0x09bb, B:297:0x09ea, B:298:0x0a2f, B:299:0x0a3b, B:300:0x0a46, B:302:0x0a4c, B:310:0x0a97, B:311:0x0ae7, B:313:0x0af8, B:327:0x0b5e, B:316:0x0b10, B:318:0x0b14, B:305:0x0a59, B:307:0x0a81, B:322:0x0b2d, B:323:0x0b44, B:326:0x0b47, B:286:0x0987, B:288:0x0991, B:246:0x081f, B:248:0x0831, B:250:0x0835, B:252:0x0840, B:210:0x0732, B:212:0x073c, B:214:0x0744, B:177:0x0633, B:164:0x055b, B:106:0x037a, B:107:0x0381, B:109:0x0387, B:111:0x0393, B:57:0x01bd, B:60:0x01ca, B:62:0x01e1, B:68:0x01ff, B:76:0x023f, B:78:0x0245, B:80:0x0253, B:82:0x025f, B:85:0x026b, B:87:0x0275, B:90:0x027c, B:99:0x0319, B:101:0x0323, B:92:0x02b0, B:93:0x02d6, B:98:0x02fd, B:97:0x02ea, B:84:0x0265, B:71:0x020d, B:75:0x0235), top: B:335:0x017e, inners: #0, #2, #3, #7 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0275 A[Catch: all -> 0x0b91, TryCatch #1 {all -> 0x0b91, blocks: (B:41:0x017e, B:44:0x018e, B:46:0x0199, B:51:0x01a5, B:103:0x0362, B:112:0x0399, B:114:0x03d9, B:116:0x03de, B:117:0x03f7, B:121:0x0408, B:123:0x0422, B:125:0x0429, B:126:0x0442, B:131:0x046c, B:135:0x048f, B:136:0x04a8, B:139:0x04b7, B:142:0x04d8, B:143:0x04f0, B:145:0x04fa, B:147:0x0506, B:149:0x050c, B:150:0x0517, B:151:0x0524, B:153:0x0539, B:155:0x054a, B:167:0x0573, B:168:0x058a, B:170:0x05b4, B:173:0x05cd, B:176:0x0615, B:178:0x0641, B:180:0x067f, B:181:0x0684, B:183:0x068c, B:184:0x0691, B:186:0x0699, B:187:0x069e, B:189:0x06a7, B:190:0x06ab, B:192:0x06b8, B:193:0x06bd, B:195:0x06cf, B:196:0x06e6, B:198:0x06f9, B:200:0x0703, B:202:0x070b, B:203:0x0710, B:205:0x071a, B:207:0x0724, B:209:0x072c, B:215:0x0749, B:217:0x0751, B:218:0x0754, B:220:0x076b, B:223:0x0773, B:224:0x078d, B:226:0x0793, B:228:0x07a8, B:230:0x07b4, B:232:0x07c1, B:236:0x07db, B:237:0x07eb, B:241:0x07f4, B:242:0x07f7, B:244:0x0819, B:253:0x084b, B:255:0x0891, B:256:0x0896, B:258:0x089e, B:260:0x08b0, B:262:0x08b7, B:264:0x08bd, B:261:0x08b4, B:265:0x08c0, B:267:0x08cc, B:269:0x08e7, B:271:0x08f6, B:273:0x0912, B:278:0x0928, B:280:0x095e, B:281:0x0963, B:277:0x091c, B:270:0x08ef, B:282:0x096f, B:284:0x0981, B:289:0x0998, B:291:0x09a2, B:292:0x09a9, B:293:0x09b5, B:295:0x09bb, B:297:0x09ea, B:298:0x0a2f, B:299:0x0a3b, B:300:0x0a46, B:302:0x0a4c, B:310:0x0a97, B:311:0x0ae7, B:313:0x0af8, B:327:0x0b5e, B:316:0x0b10, B:318:0x0b14, B:305:0x0a59, B:307:0x0a81, B:322:0x0b2d, B:323:0x0b44, B:326:0x0b47, B:286:0x0987, B:288:0x0991, B:246:0x081f, B:248:0x0831, B:250:0x0835, B:252:0x0840, B:210:0x0732, B:212:0x073c, B:214:0x0744, B:177:0x0633, B:164:0x055b, B:106:0x037a, B:107:0x0381, B:109:0x0387, B:111:0x0393, B:57:0x01bd, B:60:0x01ca, B:62:0x01e1, B:68:0x01ff, B:76:0x023f, B:78:0x0245, B:80:0x0253, B:82:0x025f, B:85:0x026b, B:87:0x0275, B:90:0x027c, B:99:0x0319, B:101:0x0323, B:92:0x02b0, B:93:0x02d6, B:98:0x02fd, B:97:0x02ea, B:84:0x0265, B:71:0x020d, B:75:0x0235), top: B:335:0x017e, inners: #0, #2, #3, #7 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x027b  */
    /* JADX WARN: Code duplicated, block: B:90:0x027c A[Catch: all -> 0x0b91, TryCatch #1 {all -> 0x0b91, blocks: (B:41:0x017e, B:44:0x018e, B:46:0x0199, B:51:0x01a5, B:103:0x0362, B:112:0x0399, B:114:0x03d9, B:116:0x03de, B:117:0x03f7, B:121:0x0408, B:123:0x0422, B:125:0x0429, B:126:0x0442, B:131:0x046c, B:135:0x048f, B:136:0x04a8, B:139:0x04b7, B:142:0x04d8, B:143:0x04f0, B:145:0x04fa, B:147:0x0506, B:149:0x050c, B:150:0x0517, B:151:0x0524, B:153:0x0539, B:155:0x054a, B:167:0x0573, B:168:0x058a, B:170:0x05b4, B:173:0x05cd, B:176:0x0615, B:178:0x0641, B:180:0x067f, B:181:0x0684, B:183:0x068c, B:184:0x0691, B:186:0x0699, B:187:0x069e, B:189:0x06a7, B:190:0x06ab, B:192:0x06b8, B:193:0x06bd, B:195:0x06cf, B:196:0x06e6, B:198:0x06f9, B:200:0x0703, B:202:0x070b, B:203:0x0710, B:205:0x071a, B:207:0x0724, B:209:0x072c, B:215:0x0749, B:217:0x0751, B:218:0x0754, B:220:0x076b, B:223:0x0773, B:224:0x078d, B:226:0x0793, B:228:0x07a8, B:230:0x07b4, B:232:0x07c1, B:236:0x07db, B:237:0x07eb, B:241:0x07f4, B:242:0x07f7, B:244:0x0819, B:253:0x084b, B:255:0x0891, B:256:0x0896, B:258:0x089e, B:260:0x08b0, B:262:0x08b7, B:264:0x08bd, B:261:0x08b4, B:265:0x08c0, B:267:0x08cc, B:269:0x08e7, B:271:0x08f6, B:273:0x0912, B:278:0x0928, B:280:0x095e, B:281:0x0963, B:277:0x091c, B:270:0x08ef, B:282:0x096f, B:284:0x0981, B:289:0x0998, B:291:0x09a2, B:292:0x09a9, B:293:0x09b5, B:295:0x09bb, B:297:0x09ea, B:298:0x0a2f, B:299:0x0a3b, B:300:0x0a46, B:302:0x0a4c, B:310:0x0a97, B:311:0x0ae7, B:313:0x0af8, B:327:0x0b5e, B:316:0x0b10, B:318:0x0b14, B:305:0x0a59, B:307:0x0a81, B:322:0x0b2d, B:323:0x0b44, B:326:0x0b47, B:286:0x0987, B:288:0x0991, B:246:0x081f, B:248:0x0831, B:250:0x0835, B:252:0x0840, B:210:0x0732, B:212:0x073c, B:214:0x0744, B:177:0x0633, B:164:0x055b, B:106:0x037a, B:107:0x0381, B:109:0x0387, B:111:0x0393, B:57:0x01bd, B:60:0x01ca, B:62:0x01e1, B:68:0x01ff, B:76:0x023f, B:78:0x0245, B:80:0x0253, B:82:0x025f, B:85:0x026b, B:87:0x0275, B:90:0x027c, B:99:0x0319, B:101:0x0323, B:92:0x02b0, B:93:0x02d6, B:98:0x02fd, B:97:0x02ea, B:84:0x0265, B:71:0x020d, B:75:0x0235), top: B:335:0x017e, inners: #0, #2, #3, #7 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x02b0 A[Catch: all -> 0x0b91, TRY_LEAVE, TryCatch #1 {all -> 0x0b91, blocks: (B:41:0x017e, B:44:0x018e, B:46:0x0199, B:51:0x01a5, B:103:0x0362, B:112:0x0399, B:114:0x03d9, B:116:0x03de, B:117:0x03f7, B:121:0x0408, B:123:0x0422, B:125:0x0429, B:126:0x0442, B:131:0x046c, B:135:0x048f, B:136:0x04a8, B:139:0x04b7, B:142:0x04d8, B:143:0x04f0, B:145:0x04fa, B:147:0x0506, B:149:0x050c, B:150:0x0517, B:151:0x0524, B:153:0x0539, B:155:0x054a, B:167:0x0573, B:168:0x058a, B:170:0x05b4, B:173:0x05cd, B:176:0x0615, B:178:0x0641, B:180:0x067f, B:181:0x0684, B:183:0x068c, B:184:0x0691, B:186:0x0699, B:187:0x069e, B:189:0x06a7, B:190:0x06ab, B:192:0x06b8, B:193:0x06bd, B:195:0x06cf, B:196:0x06e6, B:198:0x06f9, B:200:0x0703, B:202:0x070b, B:203:0x0710, B:205:0x071a, B:207:0x0724, B:209:0x072c, B:215:0x0749, B:217:0x0751, B:218:0x0754, B:220:0x076b, B:223:0x0773, B:224:0x078d, B:226:0x0793, B:228:0x07a8, B:230:0x07b4, B:232:0x07c1, B:236:0x07db, B:237:0x07eb, B:241:0x07f4, B:242:0x07f7, B:244:0x0819, B:253:0x084b, B:255:0x0891, B:256:0x0896, B:258:0x089e, B:260:0x08b0, B:262:0x08b7, B:264:0x08bd, B:261:0x08b4, B:265:0x08c0, B:267:0x08cc, B:269:0x08e7, B:271:0x08f6, B:273:0x0912, B:278:0x0928, B:280:0x095e, B:281:0x0963, B:277:0x091c, B:270:0x08ef, B:282:0x096f, B:284:0x0981, B:289:0x0998, B:291:0x09a2, B:292:0x09a9, B:293:0x09b5, B:295:0x09bb, B:297:0x09ea, B:298:0x0a2f, B:299:0x0a3b, B:300:0x0a46, B:302:0x0a4c, B:310:0x0a97, B:311:0x0ae7, B:313:0x0af8, B:327:0x0b5e, B:316:0x0b10, B:318:0x0b14, B:305:0x0a59, B:307:0x0a81, B:322:0x0b2d, B:323:0x0b44, B:326:0x0b47, B:286:0x0987, B:288:0x0991, B:246:0x081f, B:248:0x0831, B:250:0x0835, B:252:0x0840, B:210:0x0732, B:212:0x073c, B:214:0x0744, B:177:0x0633, B:164:0x055b, B:106:0x037a, B:107:0x0381, B:109:0x0387, B:111:0x0393, B:57:0x01bd, B:60:0x01ca, B:62:0x01e1, B:68:0x01ff, B:76:0x023f, B:78:0x0245, B:80:0x0253, B:82:0x025f, B:85:0x026b, B:87:0x0275, B:90:0x027c, B:99:0x0319, B:101:0x0323, B:92:0x02b0, B:93:0x02d6, B:98:0x02fd, B:97:0x02ea, B:84:0x0265, B:71:0x020d, B:75:0x0235), top: B:335:0x017e, inners: #0, #2, #3, #7 }] */
    final void zzC(zzas zzasVar, zzp zzpVar) {
        String strZzd;
        long jLongValue;
        String upperCase;
        String strValueOf;
        String str;
        String str2;
        zzki zzkiVarZzk;
        zzai zzaiVarZzi;
        zzki zzkiVar;
        zzki zzkiVar2;
        Object obj;
        double dDoubleValue;
        long length;
        String str3;
        long jDelete;
        zzao zzaoVarZza;
        ArrayList arrayList;
        zzki zzkiVarZzk2;
        String string;
        Preconditions.checkNotNull(zzpVar);
        Preconditions.checkNotEmpty(zzpVar.zza);
        System.nanoTime();
        this.zzl.zzau().zzg();
        zzs();
        String str4 = zzpVar.zza;
        zzn();
        if (zzkf.zzy(zzasVar, zzpVar)) {
            if (!zzpVar.zzh) {
                zzX(zzpVar);
                return;
            }
            String str5 = "_err";
            if (zzf().zzi(str4, zzasVar.zza)) {
                this.zzl.zzat().zze().zzc("Dropping blacklisted event. appId", zzei.zzl(str4), this.zzl.zzm().zzc(zzasVar.zza));
                if (!zzf().zzl(str4) && !zzf().zzm(str4)) {
                    if ("_err".equals(zzasVar.zza)) {
                        return;
                    }
                    this.zzl.zzl().zzM(this.zzA, str4, 11, "_ev", zzasVar.zza, 0);
                    return;
                }
                zzg zzgVarZzs = zzi().zzs(str4);
                if (zzgVarZzs != null) {
                    long jAbs = Math.abs(this.zzl.zzax().currentTimeMillis() - Math.max(zzgVarZzs.zzL(), zzgVarZzs.zzJ()));
                    this.zzl.zzc();
                    if (jAbs > zzdw.zzy.zzb(null).longValue()) {
                        this.zzl.zzat().zzj().zza("Fetching config for blacklisted app");
                        zzH(zzgVarZzs);
                        return;
                    }
                    return;
                }
                return;
            }
            zzej zzejVarZza = zzej.zza(zzasVar);
            this.zzl.zzl().zzG(zzejVarZza, this.zzl.zzc().zzd(str4));
            zzas zzasVarZzb = zzejVarZza.zzb();
            if (Log.isLoggable(this.zzl.zzat().zzn(), 2)) {
                zzeg zzegVarZzk = this.zzl.zzat().zzk();
                zzed zzedVarZzm = this.zzl.zzm();
                if (zzedVarZzm.zzb()) {
                    StringBuilder sb = new StringBuilder("origin=");
                    sb.append(zzasVarZzb.zzc);
                    sb.append(",name=");
                    sb.append(zzedVarZzm.zzc(zzasVarZzb.zza));
                    sb.append(",params=");
                    zzaq zzaqVar = zzasVarZzb.zzb;
                    sb.append(zzaqVar == null ? null : !zzedVarZzm.zzb() ? zzaqVar.toString() : zzedVarZzm.zzf(zzaqVar.zzf()));
                    string = sb.toString();
                } else {
                    string = zzasVarZzb.toString();
                }
                zzegVarZzk.zzb("Logging event", string);
            }
            zzi().zzb();
            try {
                zzX(zzpVar);
                boolean z = FirebaseAnalytics.Event.ECOMMERCE_PURCHASE.equals(zzasVarZzb.zza) || FirebaseAnalytics.Event.PURCHASE.equals(zzasVarZzb.zza) || FirebaseAnalytics.Event.REFUND.equals(zzasVarZzb.zza);
                if ("_iap".equals(zzasVarZzb.zza)) {
                    strZzd = zzasVarZzb.zzb.zzd(FirebaseAnalytics.Param.CURRENCY);
                    if (z) {
                        dDoubleValue = zzasVarZzb.zzb.zzc("value").doubleValue() * 1000000.0d;
                        if (dDoubleValue == 0.0d) {
                            dDoubleValue = zzasVarZzb.zzb.zzb("value").longValue() * 1000000.0d;
                        }
                        if (dDoubleValue <= 9.223372036854776E18d || dDoubleValue < -9.223372036854776E18d) {
                            this.zzl.zzat().zze().zzc("Data lost. Currency value is too big. appId", zzei.zzl(str4), Double.valueOf(dDoubleValue));
                            zzi().zzc();
                            zzi().zzd();
                            return;
                        } else {
                            jLongValue = Math.round(dDoubleValue);
                            if (FirebaseAnalytics.Event.REFUND.equals(zzasVarZzb.zza)) {
                                jLongValue = -jLongValue;
                            }
                        }
                    } else {
                        str5 = "_err";
                        jLongValue = zzasVarZzb.zzb.zzb("value").longValue();
                    }
                    if (!TextUtils.isEmpty(strZzd)) {
                        upperCase = strZzd.toUpperCase(Locale.US);
                        if (upperCase.matches("[A-Z]{3}")) {
                            strValueOf = String.valueOf(upperCase);
                            if (strValueOf.length() != 0) {
                                str = "_ltv_".concat(strValueOf);
                            } else {
                                str = new String("_ltv_");
                            }
                            str2 = str;
                            zzkiVarZzk = zzi().zzk(str4, str2);
                            if (zzkiVarZzk != null) {
                                obj = zzkiVarZzk.zze;
                                if (obj instanceof Long) {
                                    zzkiVar = new zzki(str4, zzasVarZzb.zzc, str2, this.zzl.zzax().currentTimeMillis(), Long.valueOf(((Long) obj).longValue() + jLongValue));
                                } else {
                                    zzaiVarZzi = zzi();
                                    int iZzk = this.zzl.zzc().zzk(str4, zzdw.zzD) - 1;
                                    Preconditions.checkNotEmpty(str4);
                                    zzaiVarZzi.zzg();
                                    zzaiVarZzi.zzX();
                                    try {
                                        zzaiVarZzi.zze().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str4, str4, String.valueOf(iZzk)});
                                    } catch (SQLiteException e) {
                                        zzaiVarZzi.zzx.zzat().zzb().zzc("Error pruning currencies. appId", zzei.zzl(str4), e);
                                    }
                                    zzkiVar = new zzki(str4, zzasVarZzb.zzc, str2, this.zzl.zzax().currentTimeMillis(), Long.valueOf(jLongValue));
                                }
                                zzkiVar2 = zzkiVar;
                                if (!zzi().zzj(zzkiVar2)) {
                                    this.zzl.zzat().zzb().zzd("Too many unique user properties are set. Ignoring user property. appId", zzei.zzl(str4), this.zzl.zzm().zze(zzkiVar2.zzc), zzkiVar2.zze);
                                    this.zzl.zzl().zzM(this.zzA, str4, 9, null, null, 0);
                                }
                            } else {
                                zzaiVarZzi = zzi();
                                int iZzk2 = this.zzl.zzc().zzk(str4, zzdw.zzD) - 1;
                                Preconditions.checkNotEmpty(str4);
                                zzaiVarZzi.zzg();
                                zzaiVarZzi.zzX();
                                zzaiVarZzi.zze().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str4, str4, String.valueOf(iZzk2)});
                                zzkiVar = new zzki(str4, zzasVarZzb.zzc, str2, this.zzl.zzax().currentTimeMillis(), Long.valueOf(jLongValue));
                                zzkiVar2 = zzkiVar;
                                if (!zzi().zzj(zzkiVar2)) {
                                    this.zzl.zzat().zzb().zzd("Too many unique user properties are set. Ignoring user property. appId", zzei.zzl(str4), this.zzl.zzm().zze(zzkiVar2.zzc), zzkiVar2.zze);
                                    this.zzl.zzl().zzM(this.zzA, str4, 9, null, null, 0);
                                }
                            }
                        }
                    }
                    str5 = str5;
                } else if (z) {
                    z = true;
                    strZzd = zzasVarZzb.zzb.zzd(FirebaseAnalytics.Param.CURRENCY);
                    if (z) {
                        dDoubleValue = zzasVarZzb.zzb.zzc("value").doubleValue() * 1000000.0d;
                        if (dDoubleValue == 0.0d) {
                            dDoubleValue = zzasVarZzb.zzb.zzb("value").longValue() * 1000000.0d;
                        }
                        if (dDoubleValue <= 9.223372036854776E18d) {
                        }
                        this.zzl.zzat().zze().zzc("Data lost. Currency value is too big. appId", zzei.zzl(str4), Double.valueOf(dDoubleValue));
                        zzi().zzc();
                        zzi().zzd();
                        return;
                    }
                    str5 = "_err";
                    jLongValue = zzasVarZzb.zzb.zzb("value").longValue();
                    if (!TextUtils.isEmpty(strZzd)) {
                        upperCase = strZzd.toUpperCase(Locale.US);
                        if (upperCase.matches("[A-Z]{3}")) {
                            strValueOf = String.valueOf(upperCase);
                            if (strValueOf.length() != 0) {
                                str = "_ltv_".concat(strValueOf);
                            } else {
                                str = new String("_ltv_");
                            }
                            str2 = str;
                            zzkiVarZzk = zzi().zzk(str4, str2);
                            if (zzkiVarZzk != null) {
                                obj = zzkiVarZzk.zze;
                                if (obj instanceof Long) {
                                    zzaiVarZzi = zzi();
                                    int iZzk3 = this.zzl.zzc().zzk(str4, zzdw.zzD) - 1;
                                    Preconditions.checkNotEmpty(str4);
                                    zzaiVarZzi.zzg();
                                    zzaiVarZzi.zzX();
                                    zzaiVarZzi.zze().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str4, str4, String.valueOf(iZzk3)});
                                    zzkiVar = new zzki(str4, zzasVarZzb.zzc, str2, this.zzl.zzax().currentTimeMillis(), Long.valueOf(jLongValue));
                                } else {
                                    zzkiVar = new zzki(str4, zzasVarZzb.zzc, str2, this.zzl.zzax().currentTimeMillis(), Long.valueOf(((Long) obj).longValue() + jLongValue));
                                }
                                zzkiVar2 = zzkiVar;
                                if (!zzi().zzj(zzkiVar2)) {
                                    this.zzl.zzat().zzb().zzd("Too many unique user properties are set. Ignoring user property. appId", zzei.zzl(str4), this.zzl.zzm().zze(zzkiVar2.zzc), zzkiVar2.zze);
                                    this.zzl.zzl().zzM(this.zzA, str4, 9, null, null, 0);
                                }
                            } else {
                                zzaiVarZzi = zzi();
                                int iZzk4 = this.zzl.zzc().zzk(str4, zzdw.zzD) - 1;
                                Preconditions.checkNotEmpty(str4);
                                zzaiVarZzi.zzg();
                                zzaiVarZzi.zzX();
                                zzaiVarZzi.zze().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str4, str4, String.valueOf(iZzk4)});
                                zzkiVar = new zzki(str4, zzasVarZzb.zzc, str2, this.zzl.zzax().currentTimeMillis(), Long.valueOf(jLongValue));
                                zzkiVar2 = zzkiVar;
                                if (!zzi().zzj(zzkiVar2)) {
                                    this.zzl.zzat().zzb().zzd("Too many unique user properties are set. Ignoring user property. appId", zzei.zzl(str4), this.zzl.zzm().zze(zzkiVar2.zzc), zzkiVar2.zze);
                                    this.zzl.zzl().zzM(this.zzA, str4, 9, null, null, 0);
                                }
                            }
                        }
                    }
                    str5 = str5;
                } else {
                    str5 = "_err";
                }
                boolean zZzh = zzkk.zzh(zzasVarZzb.zza);
                boolean zEquals = str5.equals(zzasVarZzb.zza);
                this.zzl.zzl();
                zzaq zzaqVar2 = zzasVarZzb.zzb;
                if (zzaqVar2 == null) {
                    length = 0;
                } else {
                    zzap zzapVar = new zzap(zzaqVar2);
                    length = 0;
                    while (zzapVar.hasNext()) {
                        Object objZza = zzaqVar2.zza(zzapVar.next());
                        if (objZza instanceof Parcelable[]) {
                            length += (long) ((Parcelable[]) objZza).length;
                        }
                    }
                }
                zzag zzagVarZzv = zzi().zzv(zzy(), str4, length + 1, true, zZzh, false, zEquals, false);
                long j = zzagVarZzv.zzb;
                this.zzl.zzc();
                long jIntValue = j - ((long) zzdw.zzj.zzb(null).intValue());
                if (jIntValue > 0) {
                    if (jIntValue % 1000 == 1) {
                        this.zzl.zzat().zzb().zzc("Data loss. Too many events logged. appId, count", zzei.zzl(str4), Long.valueOf(zzagVarZzv.zzb));
                    }
                    zzi().zzc();
                    zzi().zzd();
                    return;
                }
                if (zZzh) {
                    long j2 = zzagVarZzv.zza;
                    this.zzl.zzc();
                    long jIntValue2 = j2 - ((long) zzdw.zzl.zzb(null).intValue());
                    if (jIntValue2 > 0) {
                        if (jIntValue2 % 1000 == 1) {
                            this.zzl.zzat().zzb().zzc("Data loss. Too many public events logged. appId, count", zzei.zzl(str4), Long.valueOf(zzagVarZzv.zza));
                        }
                        this.zzl.zzl().zzM(this.zzA, str4, 16, "_ev", zzasVarZzb.zza, 0);
                        zzi().zzc();
                        zzi().zzd();
                        return;
                    }
                }
                if (zEquals) {
                    long jMax = zzagVarZzv.zzd - ((long) Math.max(0, Math.min(1000000, this.zzl.zzc().zzk(zzpVar.zza, zzdw.zzk))));
                    if (jMax > 0) {
                        if (jMax == 1) {
                            this.zzl.zzat().zzb().zzc("Too many error events logged. appId, count", zzei.zzl(str4), Long.valueOf(zzagVarZzv.zzd));
                        }
                        zzi().zzc();
                        zzi().zzd();
                        return;
                    }
                }
                Bundle bundleZzf = zzasVarZzb.zzb.zzf();
                this.zzl.zzl().zzL(bundleZzf, "_o", zzasVarZzb.zzc);
                if (this.zzl.zzl().zzT(str4)) {
                    this.zzl.zzl().zzL(bundleZzf, "_dbg", 1L);
                    this.zzl.zzl().zzL(bundleZzf, "_r", 1L);
                }
                if ("_s".equals(zzasVarZzb.zza) && (zzkiVarZzk2 = zzi().zzk(zzpVar.zza, "_sno")) != null && (zzkiVarZzk2.zze instanceof Long)) {
                    this.zzl.zzl().zzL(bundleZzf, "_sno", zzkiVarZzk2.zze);
                }
                zzai zzaiVarZzi2 = zzi();
                Preconditions.checkNotEmpty(str4);
                zzaiVarZzi2.zzg();
                zzaiVarZzi2.zzX();
                try {
                    try {
                        str3 = "raw_events";
                        try {
                            jDelete = zzaiVarZzi2.zze().delete(str3, "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str4, String.valueOf(Math.max(0, Math.min(1000000, zzaiVarZzi2.zzx.zzc().zzk(str4, zzdw.zzo))))});
                        } catch (SQLiteException e2) {
                            e = e2;
                            zzaiVarZzi2.zzx.zzat().zzb().zzc("Error deleting over the limit events. appId", zzei.zzl(str4), e);
                            jDelete = 0;
                        }
                    } catch (SQLiteException e3) {
                        e = e3;
                        str3 = "raw_events";
                    }
                } catch (SQLiteException e4) {
                    e = e4;
                    str3 = "raw_events";
                }
                if (jDelete > 0) {
                    this.zzl.zzat().zze().zzc("Data lost. Too many events stored on disk, deleted. appId", zzei.zzl(str4), Long.valueOf(jDelete));
                }
                zzfl zzflVar = this.zzl;
                String str6 = zzasVarZzb.zzc;
                String str7 = zzasVarZzb.zza;
                long j3 = zzasVarZzb.zzd;
                String str8 = str3;
                int i = 0;
                zzan zzanVar = new zzan(zzflVar, str6, str4, str7, j3, 0L, bundleZzf);
                zzao zzaoVarZzf = zzi().zzf(str4, zzanVar.zzb);
                if (zzaoVarZzf != null) {
                    zzanVar = zzanVar.zza(this.zzl, zzaoVarZzf.zzf);
                    zzaoVarZza = zzaoVarZzf.zza(zzanVar.zzd);
                } else {
                    if (zzi().zzG(str4) >= this.zzl.zzc().zze(str4) && zZzh) {
                        this.zzl.zzat().zzb().zzd("Too many event names used, ignoring event. appId, name, supported count", zzei.zzl(str4), this.zzl.zzm().zzc(zzanVar.zzb), Integer.valueOf(this.zzl.zzc().zze(str4)));
                        this.zzl.zzl().zzM(this.zzA, str4, 8, null, null, 0);
                        zzi().zzd();
                        return;
                    }
                    zzaoVarZza = new zzao(str4, zzanVar.zzb, 0L, 0L, 0L, zzanVar.zzd, 0L, null, null, null, null);
                }
                zzi().zzh(zzaoVarZza);
                this.zzl.zzau().zzg();
                zzs();
                Preconditions.checkNotNull(zzanVar);
                Preconditions.checkNotNull(zzpVar);
                Preconditions.checkNotEmpty(zzanVar.zza);
                Preconditions.checkArgument(zzanVar.zza.equals(zzpVar.zza));
                com.google.android.gms.internal.measurement.zzdi zzdiVarZzaj = com.google.android.gms.internal.measurement.zzdj.zzaj();
                zzdiVarZzaj.zza(1);
                zzdiVarZzaj.zzA("android");
                if (!TextUtils.isEmpty(zzpVar.zza)) {
                    zzdiVarZzaj.zzH(zzpVar.zza);
                }
                if (!TextUtils.isEmpty(zzpVar.zzd)) {
                    zzdiVarZzaj.zzF(zzpVar.zzd);
                }
                if (!TextUtils.isEmpty(zzpVar.zzc)) {
                    zzdiVarZzaj.zzI(zzpVar.zzc);
                }
                long j4 = zzpVar.zzj;
                if (j4 != -2147483648L) {
                    zzdiVarZzaj.zzab((int) j4);
                }
                zzdiVarZzaj.zzJ(zzpVar.zze);
                if (!TextUtils.isEmpty(zzpVar.zzb)) {
                    zzdiVarZzaj.zzW(zzpVar.zzb);
                }
                zzlc.zzb();
                if (this.zzl.zzc().zzn(null, zzdw.zzay)) {
                    zzdiVarZzaj.zzap(zzx(zzpVar.zza).zzk(zzaf.zzc(zzpVar.zzv)).zzd());
                }
                zzmg.zzb();
                if (this.zzl.zzc().zzn(zzpVar.zza, zzdw.zzah)) {
                    if (TextUtils.isEmpty(zzdiVarZzaj.zzV()) && !TextUtils.isEmpty(zzpVar.zzu)) {
                        zzdiVarZzaj.zzao(zzpVar.zzu);
                    }
                    if (TextUtils.isEmpty(zzdiVarZzaj.zzV()) && TextUtils.isEmpty(zzdiVarZzaj.zzan()) && !TextUtils.isEmpty(zzpVar.zzq)) {
                        zzdiVarZzaj.zzai(zzpVar.zzq);
                    }
                } else if (TextUtils.isEmpty(zzdiVarZzaj.zzV()) && !TextUtils.isEmpty(zzpVar.zzq)) {
                    zzdiVarZzaj.zzai(zzpVar.zzq);
                }
                long j5 = zzpVar.zzf;
                if (j5 != 0) {
                    zzdiVarZzaj.zzR(j5);
                }
                zzdiVarZzaj.zzal(zzpVar.zzs);
                zzkf zzkfVarZzn = zzn();
                Map<String, String> mapZza = zzdw.zza(zzkfVarZzn.zza.zzl.zzaw());
                if (mapZza == null || mapZza.size() == 0) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList();
                    int iIntValue = zzdw.zzO.zzb(null).intValue();
                    for (Map.Entry<String, String> entry : mapZza.entrySet()) {
                        if (entry.getKey().startsWith("measurement.id.")) {
                            try {
                                int i2 = Integer.parseInt(entry.getValue());
                                if (i2 != 0) {
                                    arrayList.add(Integer.valueOf(i2));
                                    if (arrayList.size() >= iIntValue) {
                                        zzkfVarZzn.zzx.zzat().zze().zzb("Too many experiment IDs. Number of IDs", Integer.valueOf(arrayList.size()));
                                        break;
                                    }
                                    continue;
                                } else {
                                    continue;
                                }
                            } catch (NumberFormatException e5) {
                                zzkfVarZzn.zzx.zzat().zze().zzb("Experiment ID NumberFormatException", e5);
                            }
                        }
                    }
                    if (arrayList.size() == 0) {
                        arrayList = null;
                    }
                }
                if (arrayList != null) {
                    zzdiVarZzaj.zzak(arrayList);
                }
                zzaf zzafVarZzk = zzx(zzpVar.zza).zzk(zzaf.zzc(zzpVar.zzv));
                zzlc.zzb();
                if (!this.zzl.zzc().zzn(null, zzdw.zzay) || zzafVarZzk.zzf()) {
                    Pair<String, Boolean> pairZzc = this.zzk.zzc(zzpVar.zza, zzafVarZzk);
                    if (!TextUtils.isEmpty((CharSequence) pairZzc.first) && zzpVar.zzo) {
                        zzdiVarZzaj.zzL((String) pairZzc.first);
                        if (pairZzc.second != null) {
                            zzdiVarZzaj.zzN(((Boolean) pairZzc.second).booleanValue());
                        }
                    }
                }
                this.zzl.zzz().zzv();
                zzdiVarZzaj.zzC(Build.MODEL);
                this.zzl.zzz().zzv();
                zzdiVarZzaj.zzB(Build.VERSION.RELEASE);
                zzdiVarZzaj.zzE((int) this.zzl.zzz().zzb());
                zzdiVarZzaj.zzD(this.zzl.zzz().zzc());
                if (!this.zzl.zzc().zzn(null, zzdw.zzav)) {
                    zzdiVarZzaj.zzae(zzpVar.zzl);
                }
                if (this.zzl.zzF()) {
                    zzlc.zzb();
                    if (this.zzl.zzc().zzn(null, zzdw.zzay)) {
                        zzdiVarZzaj.zzG();
                    } else {
                        zzdiVarZzaj.zzG();
                    }
                    if (!TextUtils.isEmpty(null)) {
                        zzdiVarZzaj.zzaf(null);
                    }
                }
                zzg zzgVarZzs2 = zzi().zzs(zzpVar.zza);
                if (zzgVarZzs2 == null) {
                    zzgVarZzs2 = new zzg(this.zzl, zzpVar.zza);
                    zzlc.zzb();
                    if (this.zzl.zzc().zzn(null, zzdw.zzay)) {
                        zzgVarZzs2.zze(zzD(zzafVarZzk));
                    } else {
                        zzgVarZzs2.zze(zzE());
                    }
                    zzgVarZzs2.zzo(zzpVar.zzk);
                    zzgVarZzs2.zzg(zzpVar.zzb);
                    zzlc.zzb();
                    if (!this.zzl.zzc().zzn(null, zzdw.zzay) || zzafVarZzk.zzf()) {
                        zzgVarZzs2.zzm(this.zzk.zzf(zzpVar.zza));
                    }
                    zzgVarZzs2.zzH(0L);
                    zzgVarZzs2.zzq(0L);
                    zzgVarZzs2.zzs(0L);
                    zzgVarZzs2.zzu(zzpVar.zzc);
                    zzgVarZzs2.zzw(zzpVar.zzj);
                    zzgVarZzs2.zzy(zzpVar.zzd);
                    zzgVarZzs2.zzA(zzpVar.zze);
                    zzgVarZzs2.zzC(zzpVar.zzf);
                    zzgVarZzs2.zzG(zzpVar.zzh);
                    if (!this.zzl.zzc().zzn(null, zzdw.zzav)) {
                        zzgVarZzs2.zzae(zzpVar.zzl);
                    }
                    zzgVarZzs2.zzE(zzpVar.zzs);
                    zzi().zzt(zzgVarZzs2);
                }
                zzlc.zzb();
                if ((!this.zzl.zzc().zzn(null, zzdw.zzay) || zzafVarZzk.zzh()) && !TextUtils.isEmpty(zzgVarZzs2.zzd())) {
                    zzdiVarZzaj.zzP(zzgVarZzs2.zzd());
                }
                if (!TextUtils.isEmpty(zzgVarZzs2.zzn())) {
                    zzdiVarZzaj.zzaa(zzgVarZzs2.zzn());
                }
                List<zzki> listZzl = zzi().zzl(zzpVar.zza);
                for (int i3 = 0; i3 < listZzl.size(); i3++) {
                    com.google.android.gms.internal.measurement.zzdt zzdtVarZzj = com.google.android.gms.internal.measurement.zzdu.zzj();
                    zzdtVarZzj.zzb(listZzl.get(i3).zzc);
                    zzdtVarZzj.zza(listZzl.get(i3).zzd);
                    zzn().zzc(zzdtVarZzj, listZzl.get(i3).zze);
                    zzdiVarZzaj.zzo(zzdtVarZzj);
                }
                try {
                    zzai zzaiVarZzi3 = zzi();
                    com.google.android.gms.internal.measurement.zzdj zzdjVar = (com.google.android.gms.internal.measurement.zzdj) zzdiVarZzaj.zzaA();
                    zzaiVarZzi3.zzg();
                    zzaiVarZzi3.zzX();
                    Preconditions.checkNotNull(zzdjVar);
                    Preconditions.checkNotEmpty(zzdjVar.zzA());
                    byte[] bArrZzbp = zzdjVar.zzbp();
                    long jZzr = zzaiVarZzi3.zza.zzn().zzr(bArrZzbp);
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("app_id", zzdjVar.zzA());
                    contentValues.put("metadata_fingerprint", Long.valueOf(jZzr));
                    contentValues.put("metadata", bArrZzbp);
                    try {
                        zzaiVarZzi3.zze().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
                        zzai zzaiVarZzi4 = zzi();
                        zzap zzapVar2 = new zzap(zzanVar.zzf);
                        while (true) {
                            if (!zzapVar2.hasNext()) {
                                boolean zZzj = zzf().zzj(zzanVar.zza, zzanVar.zzb);
                                zzag zzagVarZzu = zzi().zzu(zzy(), zzanVar.zza, false, false, false, false, false);
                                if (!zZzj || zzagVarZzu.zze >= this.zzl.zzc().zzk(zzanVar.zza, zzdw.zzn)) {
                                    break;
                                    break;
                                }
                            } else if ("_r".equals(zzapVar2.next())) {
                            }
                            i = 1;
                            break;
                        }
                        zzaiVarZzi4.zzg();
                        zzaiVarZzi4.zzX();
                        Preconditions.checkNotNull(zzanVar);
                        Preconditions.checkNotEmpty(zzanVar.zza);
                        byte[] bArrZzbp2 = zzaiVarZzi4.zza.zzn().zzf(zzanVar).zzbp();
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put("app_id", zzanVar.zza);
                        contentValues2.put("name", zzanVar.zzb);
                        contentValues2.put("timestamp", Long.valueOf(zzanVar.zzd));
                        contentValues2.put("metadata_fingerprint", Long.valueOf(jZzr));
                        contentValues2.put("data", bArrZzbp2);
                        contentValues2.put("realtime", Integer.valueOf(i));
                        try {
                            if (zzaiVarZzi4.zze().insert(str8, null, contentValues2) == -1) {
                                zzaiVarZzi4.zzx.zzat().zzb().zzb("Failed to insert raw event (got -1). appId", zzei.zzl(zzanVar.zza));
                            } else {
                                this.zza = 0L;
                            }
                        } catch (SQLiteException e6) {
                            zzaiVarZzi4.zzx.zzat().zzb().zzc("Error storing raw event. appId", zzei.zzl(zzanVar.zza), e6);
                        }
                    } catch (SQLiteException e7) {
                        zzaiVarZzi3.zzx.zzat().zzb().zzc("Error storing raw event metadata. appId", zzei.zzl(zzdjVar.zzA()), e7);
                        throw e7;
                    }
                } catch (IOException e8) {
                    this.zzl.zzat().zzb().zzc("Data loss. Failed to insert raw event metadata. appId", zzei.zzl(zzdiVarZzaj.zzG()), e8);
                }
                zzi().zzc();
                zzi().zzd();
                zzaj();
                this.zzl.zzat().zzk().zzb("Background event processing time, ms", Long.valueOf(((System.nanoTime() - 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0b8d: INVOKE 
                      (wrap com.google.android.gms.measurement.internal.zzeg:0x0b75: INVOKE 
                      (wrap com.google.android.gms.measurement.internal.zzei:0x0b71: INVOKE 
                      (wrap com.google.android.gms.measurement.internal.zzfl:0x0b6f: IGET (r33v0 'this' com.google.android.gms.measurement.internal.zzkd A[IMMUTABLE_TYPE, THIS]) A[WRAPPED] com.google.android.gms.measurement.internal.zzkd.zzl com.google.android.gms.measurement.internal.zzfl)
                     VIRTUAL call: com.google.android.gms.measurement.internal.zzfl.zzat():com.google.android.gms.measurement.internal.zzei A[MD:():com.google.android.gms.measurement.internal.zzei (m), WRAPPED] (LINE:357))
                     VIRTUAL call: com.google.android.gms.measurement.internal.zzei.zzk():com.google.android.gms.measurement.internal.zzeg A[MD:():com.google.android.gms.measurement.internal.zzeg (m), WRAPPED] (LINE:358))
                      ("Background event processing time, ms")
                      (wrap java.lang.Long:0x0b87: INVOKE 
                      (wrap long:0x0b86: ARITH (wrap long:0x0b82: ARITH (wrap long:0x0b7d: ARITH (wrap long:0x0b79: INVOKE  STATIC call: java.lang.System.nanoTime():long A[MD:():long (c), WRAPPED] (LINE:359)) - (r8v1 long) A[WRAPPED] (LINE:359)) + (500000 long) A[WRAPPED] (LINE:359)) / (1000000 long) A[WRAPPED] (LINE:359))
                     STATIC call: java.lang.Long.valueOf(long):java.lang.Long A[MD:(long):java.lang.Long (c), WRAPPED] (LINE:359))
                     VIRTUAL call: com.google.android.gms.measurement.internal.zzeg.zzb(java.lang.String, java.lang.Object):void A[MD:(java.lang.String, java.lang.Object):void (m)] (LINE:360) in method: com.google.android.gms.measurement.internal.zzkd.zzC(com.google.android.gms.measurement.internal.zzas, com.google.android.gms.measurement.internal.zzp):void, file: classes2.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                    	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r8v1 long
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 2971
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkd.zzC(com.google.android.gms.measurement.internal.zzas, com.google.android.gms.measurement.internal.zzp):void");
            }

            final String zzD(zzaf zzafVar) {
                zzlc.zzb();
                if (!this.zzl.zzc().zzn(null, zzdw.zzay) || zzafVar.zzh()) {
                    return zzE();
                }
                return null;
            }

            @Deprecated
            final String zzE() {
                byte[] bArr = new byte[16];
                this.zzl.zzl().zzf().nextBytes(bArr);
                return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
            }

            /* JADX INFO: Removed unreachable split cross block B:280:0x0034 */
            /* JADX WARN: Code duplicated, block: B:102:0x021c A[Catch: SQLiteException -> 0x0295, all -> 0x0517, TryCatch #5 {SQLiteException -> 0x0295, blocks: (B:89:0x01ef, B:91:0x01f5, B:92:0x01ff, B:94:0x0205, B:98:0x020b, B:100:0x0216, B:102:0x021c, B:103:0x0223, B:121:0x027e, B:105:0x0238, B:108:0x024d, B:114:0x0256, B:115:0x0265, B:120:0x026b), top: B:263:0x01ef }] */
            /* JADX WARN: Code duplicated, block: B:107:0x024c  */
            /* JADX WARN: Code duplicated, block: B:123:0x0284 A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:127:0x0290 A[Catch: all -> 0x05a5, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x05a5, blocks: (B:3:0x0012, B:11:0x003c, B:15:0x0054, B:20:0x0062, B:24:0x0081, B:28:0x00a0, B:34:0x00ce, B:38:0x00f7, B:40:0x0107, B:68:0x0152, B:72:0x017d, B:76:0x0185, B:140:0x02bf, B:142:0x02c5, B:144:0x02d7, B:164:0x0336, B:166:0x0353, B:168:0x0365, B:172:0x0372, B:174:0x0384, B:179:0x0392, B:181:0x03a4, B:188:0x03b5, B:190:0x03f1, B:191:0x03f4, B:194:0x0408, B:196:0x0410, B:197:0x0413, B:199:0x0421, B:200:0x0436, B:201:0x043f, B:203:0x0452, B:205:0x0462, B:206:0x047d, B:208:0x048f, B:210:0x04a6, B:212:0x04b5, B:213:0x04be, B:209:0x049f, B:215:0x0502, B:146:0x02e1, B:147:0x02e5, B:149:0x02eb, B:151:0x02ff, B:155:0x0308, B:157:0x030e, B:163:0x0333, B:160:0x0323, B:162:0x032d, B:127:0x0290, B:139:0x02bc, B:219:0x051b, B:220:0x051e, B:221:0x051f, B:227:0x0561, B:242:0x0585, B:244:0x058b, B:246:0x0595, B:251:0x05a1, B:252:0x05a4), top: B:260:0x0012, inners: #8 }] */
            /* JADX WARN: Code duplicated, block: B:142:0x02c5 A[Catch: all -> 0x05a5, TryCatch #3 {all -> 0x05a5, blocks: (B:3:0x0012, B:11:0x003c, B:15:0x0054, B:20:0x0062, B:24:0x0081, B:28:0x00a0, B:34:0x00ce, B:38:0x00f7, B:40:0x0107, B:68:0x0152, B:72:0x017d, B:76:0x0185, B:140:0x02bf, B:142:0x02c5, B:144:0x02d7, B:164:0x0336, B:166:0x0353, B:168:0x0365, B:172:0x0372, B:174:0x0384, B:179:0x0392, B:181:0x03a4, B:188:0x03b5, B:190:0x03f1, B:191:0x03f4, B:194:0x0408, B:196:0x0410, B:197:0x0413, B:199:0x0421, B:200:0x0436, B:201:0x043f, B:203:0x0452, B:205:0x0462, B:206:0x047d, B:208:0x048f, B:210:0x04a6, B:212:0x04b5, B:213:0x04be, B:209:0x049f, B:215:0x0502, B:146:0x02e1, B:147:0x02e5, B:149:0x02eb, B:151:0x02ff, B:155:0x0308, B:157:0x030e, B:163:0x0333, B:160:0x0323, B:162:0x032d, B:127:0x0290, B:139:0x02bc, B:219:0x051b, B:220:0x051e, B:221:0x051f, B:227:0x0561, B:242:0x0585, B:244:0x058b, B:246:0x0595, B:251:0x05a1, B:252:0x05a4), top: B:260:0x0012, inners: #8 }] */
            /* JADX WARN: Code duplicated, block: B:144:0x02d7 A[Catch: all -> 0x05a5, TryCatch #3 {all -> 0x05a5, blocks: (B:3:0x0012, B:11:0x003c, B:15:0x0054, B:20:0x0062, B:24:0x0081, B:28:0x00a0, B:34:0x00ce, B:38:0x00f7, B:40:0x0107, B:68:0x0152, B:72:0x017d, B:76:0x0185, B:140:0x02bf, B:142:0x02c5, B:144:0x02d7, B:164:0x0336, B:166:0x0353, B:168:0x0365, B:172:0x0372, B:174:0x0384, B:179:0x0392, B:181:0x03a4, B:188:0x03b5, B:190:0x03f1, B:191:0x03f4, B:194:0x0408, B:196:0x0410, B:197:0x0413, B:199:0x0421, B:200:0x0436, B:201:0x043f, B:203:0x0452, B:205:0x0462, B:206:0x047d, B:208:0x048f, B:210:0x04a6, B:212:0x04b5, B:213:0x04be, B:209:0x049f, B:215:0x0502, B:146:0x02e1, B:147:0x02e5, B:149:0x02eb, B:151:0x02ff, B:155:0x0308, B:157:0x030e, B:163:0x0333, B:160:0x0323, B:162:0x032d, B:127:0x0290, B:139:0x02bc, B:219:0x051b, B:220:0x051e, B:221:0x051f, B:227:0x0561, B:242:0x0585, B:244:0x058b, B:246:0x0595, B:251:0x05a1, B:252:0x05a4), top: B:260:0x0012, inners: #8 }] */
            /* JADX WARN: Code duplicated, block: B:146:0x02e1 A[Catch: all -> 0x05a5, TryCatch #3 {all -> 0x05a5, blocks: (B:3:0x0012, B:11:0x003c, B:15:0x0054, B:20:0x0062, B:24:0x0081, B:28:0x00a0, B:34:0x00ce, B:38:0x00f7, B:40:0x0107, B:68:0x0152, B:72:0x017d, B:76:0x0185, B:140:0x02bf, B:142:0x02c5, B:144:0x02d7, B:164:0x0336, B:166:0x0353, B:168:0x0365, B:172:0x0372, B:174:0x0384, B:179:0x0392, B:181:0x03a4, B:188:0x03b5, B:190:0x03f1, B:191:0x03f4, B:194:0x0408, B:196:0x0410, B:197:0x0413, B:199:0x0421, B:200:0x0436, B:201:0x043f, B:203:0x0452, B:205:0x0462, B:206:0x047d, B:208:0x048f, B:210:0x04a6, B:212:0x04b5, B:213:0x04be, B:209:0x049f, B:215:0x0502, B:146:0x02e1, B:147:0x02e5, B:149:0x02eb, B:151:0x02ff, B:155:0x0308, B:157:0x030e, B:163:0x0333, B:160:0x0323, B:162:0x032d, B:127:0x0290, B:139:0x02bc, B:219:0x051b, B:220:0x051e, B:221:0x051f, B:227:0x0561, B:242:0x0585, B:244:0x058b, B:246:0x0595, B:251:0x05a1, B:252:0x05a4), top: B:260:0x0012, inners: #8 }] */
            /* JADX WARN: Code duplicated, block: B:149:0x02eb A[Catch: all -> 0x05a5, TryCatch #3 {all -> 0x05a5, blocks: (B:3:0x0012, B:11:0x003c, B:15:0x0054, B:20:0x0062, B:24:0x0081, B:28:0x00a0, B:34:0x00ce, B:38:0x00f7, B:40:0x0107, B:68:0x0152, B:72:0x017d, B:76:0x0185, B:140:0x02bf, B:142:0x02c5, B:144:0x02d7, B:164:0x0336, B:166:0x0353, B:168:0x0365, B:172:0x0372, B:174:0x0384, B:179:0x0392, B:181:0x03a4, B:188:0x03b5, B:190:0x03f1, B:191:0x03f4, B:194:0x0408, B:196:0x0410, B:197:0x0413, B:199:0x0421, B:200:0x0436, B:201:0x043f, B:203:0x0452, B:205:0x0462, B:206:0x047d, B:208:0x048f, B:210:0x04a6, B:212:0x04b5, B:213:0x04be, B:209:0x049f, B:215:0x0502, B:146:0x02e1, B:147:0x02e5, B:149:0x02eb, B:151:0x02ff, B:155:0x0308, B:157:0x030e, B:163:0x0333, B:160:0x0323, B:162:0x032d, B:127:0x0290, B:139:0x02bc, B:219:0x051b, B:220:0x051e, B:221:0x051f, B:227:0x0561, B:242:0x0585, B:244:0x058b, B:246:0x0595, B:251:0x05a1, B:252:0x05a4), top: B:260:0x0012, inners: #8 }] */
            /* JADX WARN: Code duplicated, block: B:154:0x0307  */
            /* JADX WARN: Code duplicated, block: B:157:0x030e A[Catch: all -> 0x05a5, TryCatch #3 {all -> 0x05a5, blocks: (B:3:0x0012, B:11:0x003c, B:15:0x0054, B:20:0x0062, B:24:0x0081, B:28:0x00a0, B:34:0x00ce, B:38:0x00f7, B:40:0x0107, B:68:0x0152, B:72:0x017d, B:76:0x0185, B:140:0x02bf, B:142:0x02c5, B:144:0x02d7, B:164:0x0336, B:166:0x0353, B:168:0x0365, B:172:0x0372, B:174:0x0384, B:179:0x0392, B:181:0x03a4, B:188:0x03b5, B:190:0x03f1, B:191:0x03f4, B:194:0x0408, B:196:0x0410, B:197:0x0413, B:199:0x0421, B:200:0x0436, B:201:0x043f, B:203:0x0452, B:205:0x0462, B:206:0x047d, B:208:0x048f, B:210:0x04a6, B:212:0x04b5, B:213:0x04be, B:209:0x049f, B:215:0x0502, B:146:0x02e1, B:147:0x02e5, B:149:0x02eb, B:151:0x02ff, B:155:0x0308, B:157:0x030e, B:163:0x0333, B:160:0x0323, B:162:0x032d, B:127:0x0290, B:139:0x02bc, B:219:0x051b, B:220:0x051e, B:221:0x051f, B:227:0x0561, B:242:0x0585, B:244:0x058b, B:246:0x0595, B:251:0x05a1, B:252:0x05a4), top: B:260:0x0012, inners: #8 }] */
            /* JADX WARN: Code duplicated, block: B:159:0x0322 A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:160:0x0323 A[Catch: all -> 0x05a5, TryCatch #3 {all -> 0x05a5, blocks: (B:3:0x0012, B:11:0x003c, B:15:0x0054, B:20:0x0062, B:24:0x0081, B:28:0x00a0, B:34:0x00ce, B:38:0x00f7, B:40:0x0107, B:68:0x0152, B:72:0x017d, B:76:0x0185, B:140:0x02bf, B:142:0x02c5, B:144:0x02d7, B:164:0x0336, B:166:0x0353, B:168:0x0365, B:172:0x0372, B:174:0x0384, B:179:0x0392, B:181:0x03a4, B:188:0x03b5, B:190:0x03f1, B:191:0x03f4, B:194:0x0408, B:196:0x0410, B:197:0x0413, B:199:0x0421, B:200:0x0436, B:201:0x043f, B:203:0x0452, B:205:0x0462, B:206:0x047d, B:208:0x048f, B:210:0x04a6, B:212:0x04b5, B:213:0x04be, B:209:0x049f, B:215:0x0502, B:146:0x02e1, B:147:0x02e5, B:149:0x02eb, B:151:0x02ff, B:155:0x0308, B:157:0x030e, B:163:0x0333, B:160:0x0323, B:162:0x032d, B:127:0x0290, B:139:0x02bc, B:219:0x051b, B:220:0x051e, B:221:0x051f, B:227:0x0561, B:242:0x0585, B:244:0x058b, B:246:0x0595, B:251:0x05a1, B:252:0x05a4), top: B:260:0x0012, inners: #8 }] */
            /* JADX WARN: Code duplicated, block: B:166:0x0353 A[Catch: all -> 0x05a5, TryCatch #3 {all -> 0x05a5, blocks: (B:3:0x0012, B:11:0x003c, B:15:0x0054, B:20:0x0062, B:24:0x0081, B:28:0x00a0, B:34:0x00ce, B:38:0x00f7, B:40:0x0107, B:68:0x0152, B:72:0x017d, B:76:0x0185, B:140:0x02bf, B:142:0x02c5, B:144:0x02d7, B:164:0x0336, B:166:0x0353, B:168:0x0365, B:172:0x0372, B:174:0x0384, B:179:0x0392, B:181:0x03a4, B:188:0x03b5, B:190:0x03f1, B:191:0x03f4, B:194:0x0408, B:196:0x0410, B:197:0x0413, B:199:0x0421, B:200:0x0436, B:201:0x043f, B:203:0x0452, B:205:0x0462, B:206:0x047d, B:208:0x048f, B:210:0x04a6, B:212:0x04b5, B:213:0x04be, B:209:0x049f, B:215:0x0502, B:146:0x02e1, B:147:0x02e5, B:149:0x02eb, B:151:0x02ff, B:155:0x0308, B:157:0x030e, B:163:0x0333, B:160:0x0323, B:162:0x032d, B:127:0x0290, B:139:0x02bc, B:219:0x051b, B:220:0x051e, B:221:0x051f, B:227:0x0561, B:242:0x0585, B:244:0x058b, B:246:0x0595, B:251:0x05a1, B:252:0x05a4), top: B:260:0x0012, inners: #8 }] */
            /* JADX WARN: Code duplicated, block: B:168:0x0365 A[Catch: all -> 0x05a5, TryCatch #3 {all -> 0x05a5, blocks: (B:3:0x0012, B:11:0x003c, B:15:0x0054, B:20:0x0062, B:24:0x0081, B:28:0x00a0, B:34:0x00ce, B:38:0x00f7, B:40:0x0107, B:68:0x0152, B:72:0x017d, B:76:0x0185, B:140:0x02bf, B:142:0x02c5, B:144:0x02d7, B:164:0x0336, B:166:0x0353, B:168:0x0365, B:172:0x0372, B:174:0x0384, B:179:0x0392, B:181:0x03a4, B:188:0x03b5, B:190:0x03f1, B:191:0x03f4, B:194:0x0408, B:196:0x0410, B:197:0x0413, B:199:0x0421, B:200:0x0436, B:201:0x043f, B:203:0x0452, B:205:0x0462, B:206:0x047d, B:208:0x048f, B:210:0x04a6, B:212:0x04b5, B:213:0x04be, B:209:0x049f, B:215:0x0502, B:146:0x02e1, B:147:0x02e5, B:149:0x02eb, B:151:0x02ff, B:155:0x0308, B:157:0x030e, B:163:0x0333, B:160:0x0323, B:162:0x032d, B:127:0x0290, B:139:0x02bc, B:219:0x051b, B:220:0x051e, B:221:0x051f, B:227:0x0561, B:242:0x0585, B:244:0x058b, B:246:0x0595, B:251:0x05a1, B:252:0x05a4), top: B:260:0x0012, inners: #8 }] */
            /* JADX WARN: Code duplicated, block: B:171:0x0371  */
            /* JADX WARN: Code duplicated, block: B:174:0x0384 A[Catch: all -> 0x05a5, TryCatch #3 {all -> 0x05a5, blocks: (B:3:0x0012, B:11:0x003c, B:15:0x0054, B:20:0x0062, B:24:0x0081, B:28:0x00a0, B:34:0x00ce, B:38:0x00f7, B:40:0x0107, B:68:0x0152, B:72:0x017d, B:76:0x0185, B:140:0x02bf, B:142:0x02c5, B:144:0x02d7, B:164:0x0336, B:166:0x0353, B:168:0x0365, B:172:0x0372, B:174:0x0384, B:179:0x0392, B:181:0x03a4, B:188:0x03b5, B:190:0x03f1, B:191:0x03f4, B:194:0x0408, B:196:0x0410, B:197:0x0413, B:199:0x0421, B:200:0x0436, B:201:0x043f, B:203:0x0452, B:205:0x0462, B:206:0x047d, B:208:0x048f, B:210:0x04a6, B:212:0x04b5, B:213:0x04be, B:209:0x049f, B:215:0x0502, B:146:0x02e1, B:147:0x02e5, B:149:0x02eb, B:151:0x02ff, B:155:0x0308, B:157:0x030e, B:163:0x0333, B:160:0x0323, B:162:0x032d, B:127:0x0290, B:139:0x02bc, B:219:0x051b, B:220:0x051e, B:221:0x051f, B:227:0x0561, B:242:0x0585, B:244:0x058b, B:246:0x0595, B:251:0x05a1, B:252:0x05a4), top: B:260:0x0012, inners: #8 }] */
            /* JADX WARN: Code duplicated, block: B:178:0x0391  */
            /* JADX WARN: Code duplicated, block: B:181:0x03a4 A[Catch: all -> 0x05a5, TryCatch #3 {all -> 0x05a5, blocks: (B:3:0x0012, B:11:0x003c, B:15:0x0054, B:20:0x0062, B:24:0x0081, B:28:0x00a0, B:34:0x00ce, B:38:0x00f7, B:40:0x0107, B:68:0x0152, B:72:0x017d, B:76:0x0185, B:140:0x02bf, B:142:0x02c5, B:144:0x02d7, B:164:0x0336, B:166:0x0353, B:168:0x0365, B:172:0x0372, B:174:0x0384, B:179:0x0392, B:181:0x03a4, B:188:0x03b5, B:190:0x03f1, B:191:0x03f4, B:194:0x0408, B:196:0x0410, B:197:0x0413, B:199:0x0421, B:200:0x0436, B:201:0x043f, B:203:0x0452, B:205:0x0462, B:206:0x047d, B:208:0x048f, B:210:0x04a6, B:212:0x04b5, B:213:0x04be, B:209:0x049f, B:215:0x0502, B:146:0x02e1, B:147:0x02e5, B:149:0x02eb, B:151:0x02ff, B:155:0x0308, B:157:0x030e, B:163:0x0333, B:160:0x0323, B:162:0x032d, B:127:0x0290, B:139:0x02bc, B:219:0x051b, B:220:0x051e, B:221:0x051f, B:227:0x0561, B:242:0x0585, B:244:0x058b, B:246:0x0595, B:251:0x05a1, B:252:0x05a4), top: B:260:0x0012, inners: #8 }] */
            /* JADX WARN: Code duplicated, block: B:185:0x03b1  */
            /* JADX WARN: Code duplicated, block: B:188:0x03b5 A[Catch: all -> 0x05a5, TryCatch #3 {all -> 0x05a5, blocks: (B:3:0x0012, B:11:0x003c, B:15:0x0054, B:20:0x0062, B:24:0x0081, B:28:0x00a0, B:34:0x00ce, B:38:0x00f7, B:40:0x0107, B:68:0x0152, B:72:0x017d, B:76:0x0185, B:140:0x02bf, B:142:0x02c5, B:144:0x02d7, B:164:0x0336, B:166:0x0353, B:168:0x0365, B:172:0x0372, B:174:0x0384, B:179:0x0392, B:181:0x03a4, B:188:0x03b5, B:190:0x03f1, B:191:0x03f4, B:194:0x0408, B:196:0x0410, B:197:0x0413, B:199:0x0421, B:200:0x0436, B:201:0x043f, B:203:0x0452, B:205:0x0462, B:206:0x047d, B:208:0x048f, B:210:0x04a6, B:212:0x04b5, B:213:0x04be, B:209:0x049f, B:215:0x0502, B:146:0x02e1, B:147:0x02e5, B:149:0x02eb, B:151:0x02ff, B:155:0x0308, B:157:0x030e, B:163:0x0333, B:160:0x0323, B:162:0x032d, B:127:0x0290, B:139:0x02bc, B:219:0x051b, B:220:0x051e, B:221:0x051f, B:227:0x0561, B:242:0x0585, B:244:0x058b, B:246:0x0595, B:251:0x05a1, B:252:0x05a4), top: B:260:0x0012, inners: #8 }] */
            /* JADX WARN: Code duplicated, block: B:190:0x03f1 A[Catch: all -> 0x05a5, TryCatch #3 {all -> 0x05a5, blocks: (B:3:0x0012, B:11:0x003c, B:15:0x0054, B:20:0x0062, B:24:0x0081, B:28:0x00a0, B:34:0x00ce, B:38:0x00f7, B:40:0x0107, B:68:0x0152, B:72:0x017d, B:76:0x0185, B:140:0x02bf, B:142:0x02c5, B:144:0x02d7, B:164:0x0336, B:166:0x0353, B:168:0x0365, B:172:0x0372, B:174:0x0384, B:179:0x0392, B:181:0x03a4, B:188:0x03b5, B:190:0x03f1, B:191:0x03f4, B:194:0x0408, B:196:0x0410, B:197:0x0413, B:199:0x0421, B:200:0x0436, B:201:0x043f, B:203:0x0452, B:205:0x0462, B:206:0x047d, B:208:0x048f, B:210:0x04a6, B:212:0x04b5, B:213:0x04be, B:209:0x049f, B:215:0x0502, B:146:0x02e1, B:147:0x02e5, B:149:0x02eb, B:151:0x02ff, B:155:0x0308, B:157:0x030e, B:163:0x0333, B:160:0x0323, B:162:0x032d, B:127:0x0290, B:139:0x02bc, B:219:0x051b, B:220:0x051e, B:221:0x051f, B:227:0x0561, B:242:0x0585, B:244:0x058b, B:246:0x0595, B:251:0x05a1, B:252:0x05a4), top: B:260:0x0012, inners: #8 }] */
            /* JADX WARN: Code duplicated, block: B:193:0x0406 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:194:0x0408 A[Catch: all -> 0x05a5, TryCatch #3 {all -> 0x05a5, blocks: (B:3:0x0012, B:11:0x003c, B:15:0x0054, B:20:0x0062, B:24:0x0081, B:28:0x00a0, B:34:0x00ce, B:38:0x00f7, B:40:0x0107, B:68:0x0152, B:72:0x017d, B:76:0x0185, B:140:0x02bf, B:142:0x02c5, B:144:0x02d7, B:164:0x0336, B:166:0x0353, B:168:0x0365, B:172:0x0372, B:174:0x0384, B:179:0x0392, B:181:0x03a4, B:188:0x03b5, B:190:0x03f1, B:191:0x03f4, B:194:0x0408, B:196:0x0410, B:197:0x0413, B:199:0x0421, B:200:0x0436, B:201:0x043f, B:203:0x0452, B:205:0x0462, B:206:0x047d, B:208:0x048f, B:210:0x04a6, B:212:0x04b5, B:213:0x04be, B:209:0x049f, B:215:0x0502, B:146:0x02e1, B:147:0x02e5, B:149:0x02eb, B:151:0x02ff, B:155:0x0308, B:157:0x030e, B:163:0x0333, B:160:0x0323, B:162:0x032d, B:127:0x0290, B:139:0x02bc, B:219:0x051b, B:220:0x051e, B:221:0x051f, B:227:0x0561, B:242:0x0585, B:244:0x058b, B:246:0x0595, B:251:0x05a1, B:252:0x05a4), top: B:260:0x0012, inners: #8 }] */
            /* JADX WARN: Code duplicated, block: B:196:0x0410 A[Catch: all -> 0x05a5, TryCatch #3 {all -> 0x05a5, blocks: (B:3:0x0012, B:11:0x003c, B:15:0x0054, B:20:0x0062, B:24:0x0081, B:28:0x00a0, B:34:0x00ce, B:38:0x00f7, B:40:0x0107, B:68:0x0152, B:72:0x017d, B:76:0x0185, B:140:0x02bf, B:142:0x02c5, B:144:0x02d7, B:164:0x0336, B:166:0x0353, B:168:0x0365, B:172:0x0372, B:174:0x0384, B:179:0x0392, B:181:0x03a4, B:188:0x03b5, B:190:0x03f1, B:191:0x03f4, B:194:0x0408, B:196:0x0410, B:197:0x0413, B:199:0x0421, B:200:0x0436, B:201:0x043f, B:203:0x0452, B:205:0x0462, B:206:0x047d, B:208:0x048f, B:210:0x04a6, B:212:0x04b5, B:213:0x04be, B:209:0x049f, B:215:0x0502, B:146:0x02e1, B:147:0x02e5, B:149:0x02eb, B:151:0x02ff, B:155:0x0308, B:157:0x030e, B:163:0x0333, B:160:0x0323, B:162:0x032d, B:127:0x0290, B:139:0x02bc, B:219:0x051b, B:220:0x051e, B:221:0x051f, B:227:0x0561, B:242:0x0585, B:244:0x058b, B:246:0x0595, B:251:0x05a1, B:252:0x05a4), top: B:260:0x0012, inners: #8 }] */
            /* JADX WARN: Code duplicated, block: B:199:0x0421 A[Catch: all -> 0x05a5, TryCatch #3 {all -> 0x05a5, blocks: (B:3:0x0012, B:11:0x003c, B:15:0x0054, B:20:0x0062, B:24:0x0081, B:28:0x00a0, B:34:0x00ce, B:38:0x00f7, B:40:0x0107, B:68:0x0152, B:72:0x017d, B:76:0x0185, B:140:0x02bf, B:142:0x02c5, B:144:0x02d7, B:164:0x0336, B:166:0x0353, B:168:0x0365, B:172:0x0372, B:174:0x0384, B:179:0x0392, B:181:0x03a4, B:188:0x03b5, B:190:0x03f1, B:191:0x03f4, B:194:0x0408, B:196:0x0410, B:197:0x0413, B:199:0x0421, B:200:0x0436, B:201:0x043f, B:203:0x0452, B:205:0x0462, B:206:0x047d, B:208:0x048f, B:210:0x04a6, B:212:0x04b5, B:213:0x04be, B:209:0x049f, B:215:0x0502, B:146:0x02e1, B:147:0x02e5, B:149:0x02eb, B:151:0x02ff, B:155:0x0308, B:157:0x030e, B:163:0x0333, B:160:0x0323, B:162:0x032d, B:127:0x0290, B:139:0x02bc, B:219:0x051b, B:220:0x051e, B:221:0x051f, B:227:0x0561, B:242:0x0585, B:244:0x058b, B:246:0x0595, B:251:0x05a1, B:252:0x05a4), top: B:260:0x0012, inners: #8 }] */
            /* JADX WARN: Code duplicated, block: B:203:0x0452 A[Catch: all -> 0x05a5, TryCatch #3 {all -> 0x05a5, blocks: (B:3:0x0012, B:11:0x003c, B:15:0x0054, B:20:0x0062, B:24:0x0081, B:28:0x00a0, B:34:0x00ce, B:38:0x00f7, B:40:0x0107, B:68:0x0152, B:72:0x017d, B:76:0x0185, B:140:0x02bf, B:142:0x02c5, B:144:0x02d7, B:164:0x0336, B:166:0x0353, B:168:0x0365, B:172:0x0372, B:174:0x0384, B:179:0x0392, B:181:0x03a4, B:188:0x03b5, B:190:0x03f1, B:191:0x03f4, B:194:0x0408, B:196:0x0410, B:197:0x0413, B:199:0x0421, B:200:0x0436, B:201:0x043f, B:203:0x0452, B:205:0x0462, B:206:0x047d, B:208:0x048f, B:210:0x04a6, B:212:0x04b5, B:213:0x04be, B:209:0x049f, B:215:0x0502, B:146:0x02e1, B:147:0x02e5, B:149:0x02eb, B:151:0x02ff, B:155:0x0308, B:157:0x030e, B:163:0x0333, B:160:0x0323, B:162:0x032d, B:127:0x0290, B:139:0x02bc, B:219:0x051b, B:220:0x051e, B:221:0x051f, B:227:0x0561, B:242:0x0585, B:244:0x058b, B:246:0x0595, B:251:0x05a1, B:252:0x05a4), top: B:260:0x0012, inners: #8 }] */
            /* JADX WARN: Code duplicated, block: B:204:0x0461  */
            /* JADX WARN: Code duplicated, block: B:208:0x048f A[Catch: MalformedURLException -> 0x0502, all -> 0x05a5, TryCatch #8 {MalformedURLException -> 0x0502, blocks: (B:206:0x047d, B:208:0x048f, B:210:0x04a6, B:212:0x04b5, B:213:0x04be, B:209:0x049f), top: B:266:0x047d, outer: #3 }] */
            /* JADX WARN: Code duplicated, block: B:209:0x049f A[Catch: MalformedURLException -> 0x0502, all -> 0x05a5, TryCatch #8 {MalformedURLException -> 0x0502, blocks: (B:206:0x047d, B:208:0x048f, B:210:0x04a6, B:212:0x04b5, B:213:0x04be, B:209:0x049f), top: B:266:0x047d, outer: #3 }] */
            /* JADX WARN: Code duplicated, block: B:212:0x04b5 A[Catch: MalformedURLException -> 0x0502, all -> 0x05a5, TryCatch #8 {MalformedURLException -> 0x0502, blocks: (B:206:0x047d, B:208:0x048f, B:210:0x04a6, B:212:0x04b5, B:213:0x04be, B:209:0x049f), top: B:266:0x047d, outer: #3 }] */
            /* JADX WARN: Code duplicated, block: B:227:0x0561 A[Catch: all -> 0x05a5, PHI: r4 r9
  0x0561: PHI (r4v6 android.database.Cursor) = (r4v63 android.database.Cursor), (r4v64 android.database.Cursor), (r4v65 android.database.Cursor) binds: [B:240:0x0582, B:231:0x056a, B:226:0x055f] A[DONT_GENERATE, DONT_INLINE]
  0x0561: PHI (r9v2 java.lang.String) = (r9v20 java.lang.String), (r9v3 java.lang.String), (r9v21 java.lang.String) binds: [B:240:0x0582, B:231:0x056a, B:226:0x055f] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x05a5, blocks: (B:3:0x0012, B:11:0x003c, B:15:0x0054, B:20:0x0062, B:24:0x0081, B:28:0x00a0, B:34:0x00ce, B:38:0x00f7, B:40:0x0107, B:68:0x0152, B:72:0x017d, B:76:0x0185, B:140:0x02bf, B:142:0x02c5, B:144:0x02d7, B:164:0x0336, B:166:0x0353, B:168:0x0365, B:172:0x0372, B:174:0x0384, B:179:0x0392, B:181:0x03a4, B:188:0x03b5, B:190:0x03f1, B:191:0x03f4, B:194:0x0408, B:196:0x0410, B:197:0x0413, B:199:0x0421, B:200:0x0436, B:201:0x043f, B:203:0x0452, B:205:0x0462, B:206:0x047d, B:208:0x048f, B:210:0x04a6, B:212:0x04b5, B:213:0x04be, B:209:0x049f, B:215:0x0502, B:146:0x02e1, B:147:0x02e5, B:149:0x02eb, B:151:0x02ff, B:155:0x0308, B:157:0x030e, B:163:0x0333, B:160:0x0323, B:162:0x032d, B:127:0x0290, B:139:0x02bc, B:219:0x051b, B:220:0x051e, B:221:0x051f, B:227:0x0561, B:242:0x0585, B:244:0x058b, B:246:0x0595, B:251:0x05a1, B:252:0x05a4), top: B:260:0x0012, inners: #8 }] */
            /* JADX WARN: Code duplicated, block: B:244:0x058b A[Catch: all -> 0x05a5, TryCatch #3 {all -> 0x05a5, blocks: (B:3:0x0012, B:11:0x003c, B:15:0x0054, B:20:0x0062, B:24:0x0081, B:28:0x00a0, B:34:0x00ce, B:38:0x00f7, B:40:0x0107, B:68:0x0152, B:72:0x017d, B:76:0x0185, B:140:0x02bf, B:142:0x02c5, B:144:0x02d7, B:164:0x0336, B:166:0x0353, B:168:0x0365, B:172:0x0372, B:174:0x0384, B:179:0x0392, B:181:0x03a4, B:188:0x03b5, B:190:0x03f1, B:191:0x03f4, B:194:0x0408, B:196:0x0410, B:197:0x0413, B:199:0x0421, B:200:0x0436, B:201:0x043f, B:203:0x0452, B:205:0x0462, B:206:0x047d, B:208:0x048f, B:210:0x04a6, B:212:0x04b5, B:213:0x04be, B:209:0x049f, B:215:0x0502, B:146:0x02e1, B:147:0x02e5, B:149:0x02eb, B:151:0x02ff, B:155:0x0308, B:157:0x030e, B:163:0x0333, B:160:0x0323, B:162:0x032d, B:127:0x0290, B:139:0x02bc, B:219:0x051b, B:220:0x051e, B:221:0x051f, B:227:0x0561, B:242:0x0585, B:244:0x058b, B:246:0x0595, B:251:0x05a1, B:252:0x05a4), top: B:260:0x0012, inners: #8 }] */
            /* JADX WARN: Code duplicated, block: B:246:0x0595 A[Catch: all -> 0x05a5, TRY_LEAVE, TryCatch #3 {all -> 0x05a5, blocks: (B:3:0x0012, B:11:0x003c, B:15:0x0054, B:20:0x0062, B:24:0x0081, B:28:0x00a0, B:34:0x00ce, B:38:0x00f7, B:40:0x0107, B:68:0x0152, B:72:0x017d, B:76:0x0185, B:140:0x02bf, B:142:0x02c5, B:144:0x02d7, B:164:0x0336, B:166:0x0353, B:168:0x0365, B:172:0x0372, B:174:0x0384, B:179:0x0392, B:181:0x03a4, B:188:0x03b5, B:190:0x03f1, B:191:0x03f4, B:194:0x0408, B:196:0x0410, B:197:0x0413, B:199:0x0421, B:200:0x0436, B:201:0x043f, B:203:0x0452, B:205:0x0462, B:206:0x047d, B:208:0x048f, B:210:0x04a6, B:212:0x04b5, B:213:0x04be, B:209:0x049f, B:215:0x0502, B:146:0x02e1, B:147:0x02e5, B:149:0x02eb, B:151:0x02ff, B:155:0x0308, B:157:0x030e, B:163:0x0333, B:160:0x0323, B:162:0x032d, B:127:0x0290, B:139:0x02bc, B:219:0x051b, B:220:0x051e, B:221:0x051f, B:227:0x0561, B:242:0x0585, B:244:0x058b, B:246:0x0595, B:251:0x05a1, B:252:0x05a4), top: B:260:0x0012, inners: #8 }] */
            /* JADX WARN: Code duplicated, block: B:293:0x0436 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:294:0x0304 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:295:0x02ff A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:296:? A[LOOP:2: B:147:0x02e5->B:296:?, LOOP_END, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:303:0x028e A[ADDED_TO_REGION, EDGE_INSN: B:303:0x028e->B:126:0x028e BREAK  A[LOOP:4: B:85:0x01cc->B:125:0x0287], REMOVE, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:305:0x01f5 A[EDGE_INSN: B:305:0x01f5->B:91:0x01f5 BREAK  A[LOOP:5: B:263:0x01ef->B:108:0x024d], SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:48:0x0124 A[Catch: all -> 0x0038, PHI: r7 r11
  0x0124: PHI (r7v3 long) = (r7v0 long), (r7v5 long), (r7v0 long) binds: [B:60:0x0144, B:51:0x012c, B:47:0x0122] A[DONT_GENERATE, DONT_INLINE]
  0x0124: PHI (r11v5 android.database.Cursor) = (r11v4 android.database.Cursor), (r11v7 android.database.Cursor), (r11v7 android.database.Cursor) binds: [B:60:0x0144, B:51:0x012c, B:47:0x0122] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #15 {all -> 0x0038, blocks: (B:5:0x0023, B:13:0x0042, B:18:0x005c, B:22:0x006f, B:26:0x008b, B:31:0x00c5, B:37:0x00de, B:43:0x010d, B:48:0x0124, B:62:0x0147, B:66:0x014e, B:67:0x0151, B:82:0x01bf), top: B:274:0x0021 }] */
            /* JADX WARN: Code duplicated, block: B:70:0x017a  */
            /* JADX WARN: Code duplicated, block: B:71:0x017c  */
            /* JADX WARN: Code duplicated, block: B:74:0x0182  */
            /* JADX WARN: Code duplicated, block: B:75:0x0184  */
            /* JADX WARN: Code duplicated, block: B:80:0x01b9 A[Catch: SQLiteException -> 0x0297, all -> 0x0517, TRY_LEAVE, TryCatch #0 {SQLiteException -> 0x0297, blocks: (B:78:0x01b3, B:80:0x01b9, B:84:0x01c6, B:85:0x01cc, B:86:0x01d0, B:87:0x01da), top: B:257:0x01b3 }] */
            /* JADX WARN: Code duplicated, block: B:82:0x01bf A[Catch: all -> 0x0038, TRY_ENTER, TRY_LEAVE, TryCatch #15 {all -> 0x0038, blocks: (B:5:0x0023, B:13:0x0042, B:18:0x005c, B:22:0x006f, B:26:0x008b, B:31:0x00c5, B:37:0x00de, B:43:0x010d, B:48:0x0124, B:62:0x0147, B:66:0x014e, B:67:0x0151, B:82:0x01bf), top: B:274:0x0021 }] */
            /* JADX WARN: Code duplicated, block: B:84:0x01c6 A[Catch: SQLiteException -> 0x0297, all -> 0x0517, TRY_ENTER, TryCatch #0 {SQLiteException -> 0x0297, blocks: (B:78:0x01b3, B:80:0x01b9, B:84:0x01c6, B:85:0x01cc, B:86:0x01d0, B:87:0x01da), top: B:257:0x01b3 }] */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r10v19, types: [com.google.android.gms.internal.measurement.zzdi, com.google.android.gms.internal.measurement.zzho] */
            /* JADX WARN: Type inference failed for: r11v0, types: [long] */
            /* JADX WARN: Type inference failed for: r11v11, types: [long] */
            /* JADX WARN: Type inference failed for: r11v12 */
            /* JADX WARN: Type inference failed for: r11v13, types: [com.google.android.gms.measurement.internal.zzeo, com.google.android.gms.measurement.internal.zzge, com.google.android.gms.measurement.internal.zzjv] */
            /* JADX WARN: Type inference failed for: r11v2 */
            /* JADX WARN: Type inference failed for: r11v21, types: [long] */
            /* JADX WARN: Type inference failed for: r11v28 */
            /* JADX WARN: Type inference failed for: r11v29 */
            /* JADX WARN: Type inference failed for: r11v30 */
            /* JADX WARN: Type inference failed for: r11v31 */
            /* JADX WARN: Type inference failed for: r11v32 */
            /* JADX WARN: Type inference failed for: r11v33 */
            /* JADX WARN: Type inference failed for: r20v0 */
            /* JADX WARN: Type inference failed for: r20v1 */
            /* JADX WARN: Type inference failed for: r20v10 */
            /* JADX WARN: Type inference failed for: r20v11 */
            /* JADX WARN: Type inference failed for: r20v12 */
            /* JADX WARN: Type inference failed for: r20v13 */
            /* JADX WARN: Type inference failed for: r20v14 */
            /* JADX WARN: Type inference failed for: r20v15 */
            /* JADX WARN: Type inference failed for: r20v16 */
            /* JADX WARN: Type inference failed for: r20v17 */
            /* JADX WARN: Type inference failed for: r20v18 */
            /* JADX WARN: Type inference failed for: r20v19 */
            /* JADX WARN: Type inference failed for: r20v2 */
            /* JADX WARN: Type inference failed for: r20v20 */
            /* JADX WARN: Type inference failed for: r20v21 */
            /* JADX WARN: Type inference failed for: r20v3 */
            /* JADX WARN: Type inference failed for: r20v4 */
            /* JADX WARN: Type inference failed for: r20v5 */
            /* JADX WARN: Type inference failed for: r20v6 */
            /* JADX WARN: Type inference failed for: r20v7 */
            /* JADX WARN: Type inference failed for: r20v8 */
            /* JADX WARN: Type inference failed for: r20v9 */
            /* JADX WARN: Type inference failed for: r2v20, types: [com.google.android.gms.internal.measurement.zzdg, com.google.android.gms.internal.measurement.zzho] */
            /* JADX WARN: Type inference failed for: r2v24, types: [com.google.android.gms.measurement.internal.zzeg] */
            /* JADX WARN: Type inference failed for: r3v26, types: [java.io.ByteArrayOutputStream] */
            /* JADX WARN: Type inference failed for: r4v1, types: [long] */
            /* JADX WARN: Type inference failed for: r4v10 */
            /* JADX WARN: Type inference failed for: r4v12 */
            /* JADX WARN: Type inference failed for: r4v24, types: [java.util.ArrayList, java.util.Collection, java.util.List] */
            /* JADX WARN: Type inference failed for: r4v25 */
            /* JADX WARN: Type inference failed for: r4v28, types: [com.google.android.gms.measurement.internal.zzeu] */
            /* JADX WARN: Type inference failed for: r4v30, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r4v35 */
            /* JADX WARN: Type inference failed for: r4v37 */
            /* JADX WARN: Type inference failed for: r4v38 */
            /* JADX WARN: Type inference failed for: r4v39 */
            /* JADX WARN: Type inference failed for: r4v40, types: [int] */
            /* JADX WARN: Type inference failed for: r4v45 */
            /* JADX WARN: Type inference failed for: r4v46 */
            /* JADX WARN: Type inference failed for: r4v47 */
            /* JADX WARN: Type inference failed for: r4v48 */
            /* JADX WARN: Type inference failed for: r4v49 */
            /* JADX WARN: Type inference failed for: r4v50 */
            /* JADX WARN: Type inference failed for: r4v51 */
            /* JADX WARN: Type inference failed for: r4v52 */
            /* JADX WARN: Type inference failed for: r4v53 */
            /* JADX WARN: Type inference failed for: r4v54 */
            /* JADX WARN: Type inference failed for: r4v55 */
            /* JADX WARN: Type inference failed for: r4v56 */
            /* JADX WARN: Type inference failed for: r4v57 */
            /* JADX WARN: Type inference failed for: r4v60 */
            /* JADX WARN: Type inference failed for: r4v61 */
            /* JADX WARN: Type inference failed for: r4v62 */
            /* JADX WARN: Type inference failed for: r4v9 */
            /* JADX WARN: Type inference failed for: r9v0 */
            /* JADX WARN: Type inference failed for: r9v23 */
            /* JADX WARN: Type inference failed for: r9v4, types: [android.database.Cursor] */
            /* JADX WARN: Type inference failed for: r9v5 */
            /* JADX WARN: Type inference failed for: r9v6, types: [android.database.Cursor] */
            /* JADX WARN: Type inference failed for: r9v7 */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            final void zzF() {
                boolean z;
                Cursor cursorRawQuery;
                Cursor cursor;
                zzg zzgVarZzs;
                Cursor cursor2;
                Throwable th;
                ?? r11;
                Cursor cursorRawQuery2;
                int iZzk;
                int iMax;
                zzai zzaiVarZzi;
                boolean z2;
                boolean z3;
                Cursor cursor3;
                ?? r20;
                Cursor cursorQuery;
                List listEmptyList;
                ?? r21;
                Cursor cursor4;
                ?? r4;
                Iterator it;
                String strZzG;
                int i;
                com.google.android.gms.internal.measurement.zzdj zzdjVar;
                com.google.android.gms.internal.measurement.zzdj zzdjVar2;
                ?? Zzc;
                int size;
                ?? arrayList;
                boolean z4;
                boolean z5;
                boolean z6;
                int i2;
                ?? r22;
                ?? Zzh;
                String strZzh;
                String strZzb;
                com.google.android.gms.internal.measurement.zzdi zzdiVarZzbu;
                ArrayList arrayList2;
                int length;
                ?? r5;
                long j;
                ?? r6;
                GZIPInputStream gZIPInputStream;
                ?? byteArrayOutputStream;
                byte[] bArr;
                byte[] byteArray;
                com.google.android.gms.internal.measurement.zzdi zzdiVar;
                boolean zIsNull;
                int i3;
                this.zzl.zzau().zzg();
                zzs();
                int i4 = 1;
                this.zzt = true;
                int i5 = 0;
                try {
                    this.zzl.zzas();
                    Boolean boolZzC = this.zzl.zzy().zzC();
                    try {
                        if (boolZzC == null) {
                            this.zzl.zzat().zze().zza("Upload data called on the client side before use of service was decided");
                            this.zzt = false;
                        } else if (boolZzC.booleanValue()) {
                            this.zzl.zzat().zzb().zza("Upload called in the client side when service should be used");
                            this.zzt = false;
                        } else if (this.zza > 0) {
                            zzaj();
                            this.zzt = false;
                        } else {
                            this.zzl.zzau().zzg();
                            if (this.zzw != null) {
                                this.zzl.zzat().zzk().zza("Uploading requested multiple times");
                                this.zzt = false;
                            } else if (zzh().zzb()) {
                                ?? CurrentTimeMillis = this.zzl.zzax().currentTimeMillis();
                                ?? r9 = 0;
                                ?? r10 = 0;
                                string = null;
                                string = null;
                                string = null;
                                String string = null;
                                int iZzk2 = this.zzl.zzc().zzk(null, zzdw.zzP);
                                this.zzl.zzc();
                                long jZzz = CurrentTimeMillis - zzae.zzz();
                                for (int i6 = 0; i6 < iZzk2 && zzae(null, jZzz); i6++) {
                                }
                                long jZza = this.zzl.zzd().zzc.zza();
                                if (jZza != 0) {
                                    this.zzl.zzat().zzj().zzb("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(CurrentTimeMillis - jZza)));
                                }
                                String strZzw = zzi().zzw();
                                long j2 = -1;
                                if (TextUtils.isEmpty(strZzw)) {
                                    try {
                                        ?? r12 = CurrentTimeMillis;
                                        this.zzy = -1L;
                                        zzai zzaiVarZzi2 = zzi();
                                        this.zzl.zzc();
                                        long jZzz2 = r12 - zzae.zzz();
                                        zzaiVarZzi2.zzg();
                                        zzaiVarZzi2.zzX();
                                        try {
                                            cursorRawQuery = zzaiVarZzi2.zze().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(jZzz2)});
                                            try {
                                                if (cursorRawQuery.moveToFirst()) {
                                                    string = cursorRawQuery.getString(0);
                                                    cursor2 = cursorRawQuery;
                                                    cursor = cursorRawQuery;
                                                    if (cursorRawQuery != null) {
                                                        cursor2.close();
                                                        cursor = cursor2;
                                                    }
                                                } else {
                                                    zzaiVarZzi2.zzx.zzat().zzk().zza("No expired configs for apps with pending events");
                                                    cursor2 = cursorRawQuery;
                                                    cursor = cursorRawQuery;
                                                    if (cursorRawQuery != null) {
                                                        cursor2.close();
                                                        cursor = cursor2;
                                                    }
                                                }
                                            } catch (SQLiteException e) {
                                                e = e;
                                                zzaiVarZzi2.zzx.zzat().zzb().zzb("Error selecting expired configs", e);
                                                cursor2 = cursorRawQuery;
                                                cursor = cursorRawQuery;
                                                if (cursorRawQuery != null) {
                                                }
                                                CurrentTimeMillis = cursor;
                                                r11 = r12;
                                                if (!TextUtils.isEmpty(string)) {
                                                    zzgVarZzs = zzi().zzs(string);
                                                    CurrentTimeMillis = cursor;
                                                    r11 = r12;
                                                    if (zzgVarZzs != null) {
                                                        zzH(zzgVarZzs);
                                                        CurrentTimeMillis = cursor;
                                                        r11 = r12;
                                                    }
                                                }
                                                this.zzt = false;
                                                zzak();
                                            }
                                        } catch (SQLiteException e2) {
                                            e = e2;
                                            cursorRawQuery = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            if (r9 != 0) {
                                                r9.close();
                                            }
                                            throw th;
                                        }
                                        CurrentTimeMillis = cursor;
                                        r11 = r12;
                                        if (!TextUtils.isEmpty(string)) {
                                            zzgVarZzs = zzi().zzs(string);
                                            CurrentTimeMillis = cursor;
                                            r11 = r12;
                                            if (zzgVarZzs != null) {
                                                zzH(zzgVarZzs);
                                                CurrentTimeMillis = cursor;
                                                r11 = r12;
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        r9 = CurrentTimeMillis;
                                    }
                                } else {
                                    if (this.zzy == -1) {
                                        try {
                                            zzai zzaiVarZzi3 = zzi();
                                            try {
                                                cursorRawQuery2 = zzaiVarZzi3.zze().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                                                try {
                                                    if (cursorRawQuery2.moveToFirst()) {
                                                        j2 = cursorRawQuery2.getLong(0);
                                                        if (cursorRawQuery2 != null) {
                                                            cursorRawQuery2.close();
                                                        }
                                                    } else if (cursorRawQuery2 != null) {
                                                        cursorRawQuery2.close();
                                                    }
                                                } catch (SQLiteException e3) {
                                                    e = e3;
                                                    zzaiVarZzi3.zzx.zzat().zzb().zzb("Error querying raw events", e);
                                                    if (cursorRawQuery2 != null) {
                                                    }
                                                    this.zzy = j2;
                                                    iZzk = this.zzl.zzc().zzk(strZzw, zzdw.zzf);
                                                    iMax = Math.max(0, this.zzl.zzc().zzk(strZzw, zzdw.zzg));
                                                    zzaiVarZzi = zzi();
                                                    zzaiVarZzi.zzg();
                                                    zzaiVarZzi.zzX();
                                                    if (iZzk > 0) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    Preconditions.checkArgument(z2);
                                                    if (iMax > 0) {
                                                        z3 = true;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    Preconditions.checkArgument(z3);
                                                    Preconditions.checkNotEmpty(strZzw);
                                                    cursorQuery = zzaiVarZzi.zze().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{strZzw}, null, null, "rowid", String.valueOf(iZzk));
                                                    try {
                                                        if (cursorQuery.moveToFirst()) {
                                                            arrayList2 = new ArrayList();
                                                            length = 0;
                                                            r5 = CurrentTimeMillis;
                                                            while (true) {
                                                                j = cursorQuery.getLong(i5);
                                                                try {
                                                                    byte[] blob = cursorQuery.getBlob(i4);
                                                                    zzkf zzkfVarZzn = zzaiVarZzi.zza.zzn();
                                                                    try {
                                                                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(blob);
                                                                        gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                                                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                                                        bArr = new byte[1024];
                                                                        r20 = r5;
                                                                        while (true) {
                                                                            try {
                                                                                try {
                                                                                    r6 = gZIPInputStream.read(bArr);
                                                                                    if (r6 <= 0) {
                                                                                        break;
                                                                                    } else {
                                                                                        byteArrayOutputStream.write(bArr, 0, r6);
                                                                                    }
                                                                                } catch (IOException e4) {
                                                                                    e = e4;
                                                                                    try {
                                                                                        zzkfVarZzn.zzx.zzat().zzb().zzb("Failed to ungzip content", e);
                                                                                        throw e;
                                                                                    } catch (IOException e5) {
                                                                                        e = e5;
                                                                                        zzeg zzegVarZzb = zzaiVarZzi.zzx.zzat().zzb();
                                                                                        Object objZzl = zzei.zzl(strZzw);
                                                                                        zzegVarZzb.zzc("Failed to unzip queued bundle. appId", objZzl, e);
                                                                                        r6 = objZzl;
                                                                                        r20 = r20;
                                                                                        if (cursorQuery.moveToNext()) {
                                                                                            break;
                                                                                        } else {
                                                                                            break;
                                                                                        }
                                                                                        if (cursorQuery != null) {
                                                                                            cursorQuery.close();
                                                                                        }
                                                                                        listEmptyList = arrayList2;
                                                                                        r4 = r6;
                                                                                        cursor4 = cursorQuery;
                                                                                        r21 = r20;
                                                                                        CurrentTimeMillis = r4;
                                                                                        r11 = cursor4;
                                                                                        if (!listEmptyList.isEmpty()) {
                                                                                            zzlc.zzb();
                                                                                            if (this.zzl.zzc().zzn(null, zzdw.zzay)) {
                                                                                                it = listEmptyList.iterator();
                                                                                                while (true) {
                                                                                                    if (!it.hasNext()) {
                                                                                                        strZzG = null;
                                                                                                        break;
                                                                                                    }
                                                                                                    zzdjVar2 = (com.google.android.gms.internal.measurement.zzdj) ((Pair) it.next()).first;
                                                                                                    if (!TextUtils.isEmpty(zzdjVar2.zzG())) {
                                                                                                        strZzG = zzdjVar2.zzG();
                                                                                                        break;
                                                                                                    }
                                                                                                }
                                                                                                if (strZzG != null) {
                                                                                                    for (i = 0; i < listEmptyList.size(); i++) {
                                                                                                        zzdjVar = (com.google.android.gms.internal.measurement.zzdj) ((Pair) listEmptyList.get(i)).first;
                                                                                                        if (TextUtils.isEmpty(zzdjVar.zzG())) {
                                                                                                            listEmptyList = listEmptyList.subList(0, i);
                                                                                                            break;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                it = listEmptyList.iterator();
                                                                                                while (true) {
                                                                                                    if (!it.hasNext()) {
                                                                                                        strZzG = null;
                                                                                                        break;
                                                                                                    }
                                                                                                    zzdjVar2 = (com.google.android.gms.internal.measurement.zzdj) ((Pair) it.next()).first;
                                                                                                    if (!TextUtils.isEmpty(zzdjVar2.zzG())) {
                                                                                                        strZzG = zzdjVar2.zzG();
                                                                                                        break;
                                                                                                    }
                                                                                                }
                                                                                                if (strZzG != null) {
                                                                                                    while (i < listEmptyList.size()) {
                                                                                                        zzdjVar = (com.google.android.gms.internal.measurement.zzdj) ((Pair) listEmptyList.get(i)).first;
                                                                                                        if (TextUtils.isEmpty(zzdjVar.zzG())) {
                                                                                                            listEmptyList = listEmptyList.subList(0, i);
                                                                                                            break;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            Zzc = com.google.android.gms.internal.measurement.zzdh.zzc();
                                                                                            size = listEmptyList.size();
                                                                                            arrayList = new ArrayList(listEmptyList.size());
                                                                                            if (this.zzl.zzc().zzw(strZzw)) {
                                                                                                zzlc.zzb();
                                                                                                if (this.zzl.zzc().zzn(null, zzdw.zzay)) {
                                                                                                }
                                                                                                z4 = true;
                                                                                            } else {
                                                                                                z4 = false;
                                                                                            }
                                                                                            zzlc.zzb();
                                                                                            if (this.zzl.zzc().zzn(null, zzdw.zzay)) {
                                                                                                z5 = true;
                                                                                            } else {
                                                                                                z5 = true;
                                                                                            }
                                                                                            zzlc.zzb();
                                                                                            if (this.zzl.zzc().zzn(null, zzdw.zzay)) {
                                                                                                z6 = true;
                                                                                            } else {
                                                                                                z6 = true;
                                                                                            }
                                                                                            i2 = 0;
                                                                                            r22 = r21;
                                                                                            while (i2 < size) {
                                                                                                zzdiVarZzbu = ((com.google.android.gms.internal.measurement.zzdj) ((Pair) listEmptyList.get(i2)).first).zzbu();
                                                                                                arrayList.add((Long) ((Pair) listEmptyList.get(i2)).second);
                                                                                                this.zzl.zzc().zzf();
                                                                                                zzdiVarZzbu.zzK(39000L);
                                                                                                ?? r13 = r22;
                                                                                                zzdiVarZzbu.zzr(r13);
                                                                                                this.zzl.zzas();
                                                                                                zzdiVarZzbu.zzX(false);
                                                                                                if (!z4) {
                                                                                                    zzdiVarZzbu.zzag();
                                                                                                }
                                                                                                zzlc.zzb();
                                                                                                if (this.zzl.zzc().zzn(null, zzdw.zzay)) {
                                                                                                    if (!z5) {
                                                                                                        zzdiVarZzbu.zzM();
                                                                                                        zzdiVarZzbu.zzO();
                                                                                                    }
                                                                                                    if (!z6) {
                                                                                                        zzdiVarZzbu.zzQ();
                                                                                                    }
                                                                                                }
                                                                                                if (this.zzl.zzc().zzn(strZzw, zzdw.zzV)) {
                                                                                                    zzdiVarZzbu.zzam(zzn().zzr(((com.google.android.gms.internal.measurement.zzdj) zzdiVarZzbu.zzaA()).zzbp()));
                                                                                                }
                                                                                                Zzc.zzb(zzdiVarZzbu);
                                                                                                i2++;
                                                                                                r22 = r13;
                                                                                            }
                                                                                            Zzh = r22;
                                                                                            if (Log.isLoggable(this.zzl.zzat().zzn(), 2)) {
                                                                                                strZzh = zzn().zzh((com.google.android.gms.internal.measurement.zzdh) Zzc.zzaA());
                                                                                            } else {
                                                                                                strZzh = null;
                                                                                            }
                                                                                            zzn();
                                                                                            byte[] bArrZzbp = ((com.google.android.gms.internal.measurement.zzdh) Zzc.zzaA()).zzbp();
                                                                                            this.zzl.zzc();
                                                                                            strZzb = zzdw.zzp.zzb(null);
                                                                                            try {
                                                                                                URL url = new URL(strZzb);
                                                                                                Preconditions.checkArgument(!arrayList.isEmpty());
                                                                                                if (this.zzw != null) {
                                                                                                    this.zzl.zzat().zzb().zza("Set uploading progress before finishing the previous upload");
                                                                                                } else {
                                                                                                    this.zzw = new ArrayList((Collection) arrayList);
                                                                                                }
                                                                                                this.zzl.zzd().zzd.zzb(Zzh);
                                                                                                arrayList = size > 0 ? Zzc.zza(0).zzA() : "?";
                                                                                                this.zzl.zzat().zzk().zzd("Uploading data. app, uncompressed size, data", arrayList, Integer.valueOf(bArrZzbp.length), strZzh);
                                                                                                this.zzs = true;
                                                                                                Zzh = zzh();
                                                                                                zzjx zzjxVar = new zzjx(this, strZzw);
                                                                                                Zzh.zzg();
                                                                                                Zzh.zzX();
                                                                                                Preconditions.checkNotNull(url);
                                                                                                Preconditions.checkNotNull(bArrZzbp);
                                                                                                Preconditions.checkNotNull(zzjxVar);
                                                                                                Zzh.zzx.zzau().zzk(new zzen(Zzh, strZzw, url, bArrZzbp, null, zzjxVar));
                                                                                                CurrentTimeMillis = arrayList;
                                                                                                r11 = Zzh;
                                                                                            } catch (MalformedURLException unused) {
                                                                                                this.zzl.zzat().zzb().zzc("Failed to parse upload URL. Not uploading. appId", zzei.zzl(strZzw), strZzb);
                                                                                                CurrentTimeMillis = arrayList;
                                                                                                r11 = Zzh;
                                                                                            }
                                                                                        }
                                                                                        this.zzt = false;
                                                                                        zzak();
                                                                                    }
                                                                                }
                                                                            } catch (SQLiteException e6) {
                                                                                e = e6;
                                                                                zzeg zzegVarZzb2 = zzaiVarZzi.zzx.zzat().zzb();
                                                                                Object objZzl2 = zzei.zzl(strZzw);
                                                                                zzegVarZzb2.zzc("Error querying bundles. appId", objZzl2, e);
                                                                                listEmptyList = Collections.emptyList();
                                                                                r4 = objZzl2;
                                                                                cursor4 = cursorQuery;
                                                                                r21 = r20;
                                                                                if (cursorQuery != null) {
                                                                                    cursorQuery.close();
                                                                                    r4 = objZzl2;
                                                                                    cursor4 = cursorQuery;
                                                                                    r21 = r20;
                                                                                }
                                                                            }
                                                                        }
                                                                        gZIPInputStream.close();
                                                                        byteArrayInputStream.close();
                                                                        byteArray = byteArrayOutputStream.toByteArray();
                                                                        if (arrayList2.isEmpty()) {
                                                                        }
                                                                        try {
                                                                            zzdiVar = (com.google.android.gms.internal.measurement.zzdi) zzkf.zzt(com.google.android.gms.internal.measurement.zzdj.zzaj(), byteArray);
                                                                            zIsNull = cursorQuery.isNull(2);
                                                                            i3 = zIsNull;
                                                                            if (!zIsNull) {
                                                                                int i7 = cursorQuery.getInt(2);
                                                                                zzdiVar.zzah(i7);
                                                                                i3 = i7;
                                                                            }
                                                                            length += byteArray.length;
                                                                            arrayList2.add(Pair.create(zzdiVar.zzaA(), Long.valueOf(j)));
                                                                            r6 = i3;
                                                                            r20 = r20;
                                                                        } catch (IOException e7) {
                                                                            zzeg zzegVarZzb3 = zzaiVarZzi.zzx.zzat().zzb();
                                                                            Object objZzl3 = zzei.zzl(strZzw);
                                                                            zzegVarZzb3.zzc("Failed to merge queued bundle. appId", objZzl3, e7);
                                                                            r6 = objZzl3;
                                                                            r20 = r20;
                                                                        }
                                                                        if (cursorQuery.moveToNext()) {
                                                                            break;
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        r5 = r20;
                                                                        i4 = 1;
                                                                        i5 = 0;
                                                                    } catch (IOException e8) {
                                                                        e = e8;
                                                                        r20 = r5;
                                                                    }
                                                                } catch (IOException e9) {
                                                                    e = e9;
                                                                    r20 = r5;
                                                                }
                                                            }
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            listEmptyList = arrayList2;
                                                            r4 = r6;
                                                            cursor4 = cursorQuery;
                                                            r21 = r20;
                                                        } else {
                                                            listEmptyList = Collections.emptyList();
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            r21 = CurrentTimeMillis;
                                                            r4 = CurrentTimeMillis;
                                                            cursor4 = cursorQuery;
                                                        }
                                                        CurrentTimeMillis = r4;
                                                        r11 = cursor4;
                                                        if (!listEmptyList.isEmpty()) {
                                                            zzlc.zzb();
                                                            if (this.zzl.zzc().zzn(null, zzdw.zzay)) {
                                                                it = listEmptyList.iterator();
                                                                while (true) {
                                                                    if (!it.hasNext()) {
                                                                        strZzG = null;
                                                                        break;
                                                                    }
                                                                    zzdjVar2 = (com.google.android.gms.internal.measurement.zzdj) ((Pair) it.next()).first;
                                                                    if (!TextUtils.isEmpty(zzdjVar2.zzG())) {
                                                                        strZzG = zzdjVar2.zzG();
                                                                        break;
                                                                    }
                                                                }
                                                                if (strZzG != null) {
                                                                    while (i < listEmptyList.size()) {
                                                                        zzdjVar = (com.google.android.gms.internal.measurement.zzdj) ((Pair) listEmptyList.get(i)).first;
                                                                        if (TextUtils.isEmpty(zzdjVar.zzG())) {
                                                                            listEmptyList = listEmptyList.subList(0, i);
                                                                            break;
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                it = listEmptyList.iterator();
                                                                while (true) {
                                                                    if (!it.hasNext()) {
                                                                        strZzG = null;
                                                                        break;
                                                                    }
                                                                    zzdjVar2 = (com.google.android.gms.internal.measurement.zzdj) ((Pair) it.next()).first;
                                                                    if (!TextUtils.isEmpty(zzdjVar2.zzG())) {
                                                                        strZzG = zzdjVar2.zzG();
                                                                        break;
                                                                    }
                                                                }
                                                                if (strZzG != null) {
                                                                    while (i < listEmptyList.size()) {
                                                                        zzdjVar = (com.google.android.gms.internal.measurement.zzdj) ((Pair) listEmptyList.get(i)).first;
                                                                        if (TextUtils.isEmpty(zzdjVar.zzG())) {
                                                                            listEmptyList = listEmptyList.subList(0, i);
                                                                            break;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            Zzc = com.google.android.gms.internal.measurement.zzdh.zzc();
                                                            size = listEmptyList.size();
                                                            arrayList = new ArrayList(listEmptyList.size());
                                                            if (this.zzl.zzc().zzw(strZzw)) {
                                                                zzlc.zzb();
                                                                if (this.zzl.zzc().zzn(null, zzdw.zzay)) {
                                                                }
                                                                z4 = true;
                                                            } else {
                                                                z4 = false;
                                                            }
                                                            zzlc.zzb();
                                                            if (this.zzl.zzc().zzn(null, zzdw.zzay)) {
                                                                z5 = true;
                                                            } else {
                                                                z5 = true;
                                                            }
                                                            zzlc.zzb();
                                                            if (this.zzl.zzc().zzn(null, zzdw.zzay)) {
                                                                z6 = true;
                                                            } else {
                                                                z6 = true;
                                                            }
                                                            i2 = 0;
                                                            r22 = r21;
                                                            while (i2 < size) {
                                                                zzdiVarZzbu = ((com.google.android.gms.internal.measurement.zzdj) ((Pair) listEmptyList.get(i2)).first).zzbu();
                                                                arrayList.add((Long) ((Pair) listEmptyList.get(i2)).second);
                                                                this.zzl.zzc().zzf();
                                                                zzdiVarZzbu.zzK(39000L);
                                                                ?? r14 = r22;
                                                                zzdiVarZzbu.zzr(r14);
                                                                this.zzl.zzas();
                                                                zzdiVarZzbu.zzX(false);
                                                                if (!z4) {
                                                                    zzdiVarZzbu.zzag();
                                                                }
                                                                zzlc.zzb();
                                                                if (this.zzl.zzc().zzn(null, zzdw.zzay)) {
                                                                    if (!z5) {
                                                                        zzdiVarZzbu.zzM();
                                                                        zzdiVarZzbu.zzO();
                                                                    }
                                                                    if (!z6) {
                                                                        zzdiVarZzbu.zzQ();
                                                                    }
                                                                }
                                                                if (this.zzl.zzc().zzn(strZzw, zzdw.zzV)) {
                                                                    zzdiVarZzbu.zzam(zzn().zzr(((com.google.android.gms.internal.measurement.zzdj) zzdiVarZzbu.zzaA()).zzbp()));
                                                                }
                                                                Zzc.zzb(zzdiVarZzbu);
                                                                i2++;
                                                                r22 = r14;
                                                            }
                                                            Zzh = r22;
                                                            if (Log.isLoggable(this.zzl.zzat().zzn(), 2)) {
                                                                strZzh = zzn().zzh((com.google.android.gms.internal.measurement.zzdh) Zzc.zzaA());
                                                            } else {
                                                                strZzh = null;
                                                            }
                                                            zzn();
                                                            byte[] bArrZzbp2 = ((com.google.android.gms.internal.measurement.zzdh) Zzc.zzaA()).zzbp();
                                                            this.zzl.zzc();
                                                            strZzb = zzdw.zzp.zzb(null);
                                                            URL url2 = new URL(strZzb);
                                                            Preconditions.checkArgument(!arrayList.isEmpty());
                                                            if (this.zzw != null) {
                                                                this.zzl.zzat().zzb().zza("Set uploading progress before finishing the previous upload");
                                                            } else {
                                                                this.zzw = new ArrayList((Collection) arrayList);
                                                            }
                                                            this.zzl.zzd().zzd.zzb(Zzh);
                                                            if (size > 0) {
                                                            }
                                                            this.zzl.zzat().zzk().zzd("Uploading data. app, uncompressed size, data", arrayList, Integer.valueOf(bArrZzbp2.length), strZzh);
                                                            this.zzs = true;
                                                            Zzh = zzh();
                                                            zzjx zzjxVar2 = new zzjx(this, strZzw);
                                                            Zzh.zzg();
                                                            Zzh.zzX();
                                                            Preconditions.checkNotNull(url2);
                                                            Preconditions.checkNotNull(bArrZzbp2);
                                                            Preconditions.checkNotNull(zzjxVar2);
                                                            Zzh.zzx.zzau().zzk(new zzen(Zzh, strZzw, url2, bArrZzbp2, null, zzjxVar2));
                                                            CurrentTimeMillis = arrayList;
                                                            r11 = Zzh;
                                                        }
                                                        this.zzt = false;
                                                        zzak();
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        cursor3 = cursorQuery;
                                                        if (cursor3 != null) {
                                                            cursor3.close();
                                                        }
                                                        throw th;
                                                    }
                                                }
                                            } catch (SQLiteException e10) {
                                                e = e10;
                                                cursorRawQuery2 = null;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                if (r10 != 0) {
                                                    r10.close();
                                                }
                                                throw th;
                                            }
                                            this.zzy = j2;
                                        } catch (Throwable th6) {
                                            th = th6;
                                            r10 = r11;
                                        }
                                    }
                                    iZzk = this.zzl.zzc().zzk(strZzw, zzdw.zzf);
                                    iMax = Math.max(0, this.zzl.zzc().zzk(strZzw, zzdw.zzg));
                                    zzaiVarZzi = zzi();
                                    zzaiVarZzi.zzg();
                                    zzaiVarZzi.zzX();
                                    if (iZzk > 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    Preconditions.checkArgument(z2);
                                    if (iMax > 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    Preconditions.checkArgument(z3);
                                    Preconditions.checkNotEmpty(strZzw);
                                    try {
                                        cursorQuery = zzaiVarZzi.zze().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{strZzw}, null, null, "rowid", String.valueOf(iZzk));
                                        try {
                                            if (cursorQuery.moveToFirst()) {
                                                listEmptyList = Collections.emptyList();
                                                if (cursorQuery != null) {
                                                    cursorQuery.close();
                                                }
                                                r21 = CurrentTimeMillis;
                                                r4 = CurrentTimeMillis;
                                                cursor4 = cursorQuery;
                                            } else {
                                                arrayList2 = new ArrayList();
                                                length = 0;
                                                r5 = CurrentTimeMillis;
                                                while (true) {
                                                    j = cursorQuery.getLong(i5);
                                                    byte[] blob2 = cursorQuery.getBlob(i4);
                                                    zzkf zzkfVarZzn2 = zzaiVarZzi.zza.zzn();
                                                    ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(blob2);
                                                    gZIPInputStream = new GZIPInputStream(byteArrayInputStream2);
                                                    byteArrayOutputStream = new ByteArrayOutputStream();
                                                    bArr = new byte[1024];
                                                    r20 = r5;
                                                    while (true) {
                                                        r6 = gZIPInputStream.read(bArr);
                                                        if (r6 <= 0) {
                                                            break;
                                                            break;
                                                        }
                                                        byteArrayOutputStream.write(bArr, 0, r6);
                                                    }
                                                    gZIPInputStream.close();
                                                    byteArrayInputStream2.close();
                                                    byteArray = byteArrayOutputStream.toByteArray();
                                                    if (arrayList2.isEmpty() && byteArray.length + length > iMax) {
                                                        break;
                                                    }
                                                    zzdiVar = (com.google.android.gms.internal.measurement.zzdi) zzkf.zzt(com.google.android.gms.internal.measurement.zzdj.zzaj(), byteArray);
                                                    zIsNull = cursorQuery.isNull(2);
                                                    i3 = zIsNull;
                                                    if (!zIsNull) {
                                                        int i8 = cursorQuery.getInt(2);
                                                        zzdiVar.zzah(i8);
                                                        i3 = i8;
                                                    }
                                                    length += byteArray.length;
                                                    arrayList2.add(Pair.create(zzdiVar.zzaA(), Long.valueOf(j)));
                                                    r6 = i3;
                                                    r20 = r20;
                                                    if (cursorQuery.moveToNext() || length > iMax) {
                                                        break;
                                                        break;
                                                    } else {
                                                        r5 = r20;
                                                        i4 = 1;
                                                        i5 = 0;
                                                    }
                                                }
                                                if (cursorQuery != null) {
                                                    cursorQuery.close();
                                                }
                                                listEmptyList = arrayList2;
                                                r4 = r6;
                                                cursor4 = cursorQuery;
                                                r21 = r20;
                                            }
                                        } catch (SQLiteException e11) {
                                            e = e11;
                                            r20 = CurrentTimeMillis;
                                        }
                                    } catch (SQLiteException e12) {
                                        e = e12;
                                        r20 = CurrentTimeMillis;
                                        cursorQuery = null;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        cursor3 = null;
                                    }
                                    CurrentTimeMillis = r4;
                                    r11 = cursor4;
                                    if (!listEmptyList.isEmpty()) {
                                        zzlc.zzb();
                                        if (this.zzl.zzc().zzn(null, zzdw.zzay) || zzx(strZzw).zzf()) {
                                            it = listEmptyList.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    strZzG = null;
                                                    break;
                                                }
                                                zzdjVar2 = (com.google.android.gms.internal.measurement.zzdj) ((Pair) it.next()).first;
                                                if (!TextUtils.isEmpty(zzdjVar2.zzG())) {
                                                    strZzG = zzdjVar2.zzG();
                                                    break;
                                                }
                                            }
                                            if (strZzG != null) {
                                                while (i < listEmptyList.size()) {
                                                    zzdjVar = (com.google.android.gms.internal.measurement.zzdj) ((Pair) listEmptyList.get(i)).first;
                                                    if (TextUtils.isEmpty(zzdjVar.zzG()) && !zzdjVar.zzG().equals(strZzG)) {
                                                        listEmptyList = listEmptyList.subList(0, i);
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        Zzc = com.google.android.gms.internal.measurement.zzdh.zzc();
                                        size = listEmptyList.size();
                                        arrayList = new ArrayList(listEmptyList.size());
                                        if (this.zzl.zzc().zzw(strZzw)) {
                                            zzlc.zzb();
                                            if (this.zzl.zzc().zzn(null, zzdw.zzay) || zzx(strZzw).zzf()) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                        } else {
                                            z4 = false;
                                        }
                                        zzlc.zzb();
                                        if (this.zzl.zzc().zzn(null, zzdw.zzay) || zzx(strZzw).zzf()) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        zzlc.zzb();
                                        if (this.zzl.zzc().zzn(null, zzdw.zzay) || zzx(strZzw).zzh()) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        i2 = 0;
                                        r22 = r21;
                                        while (i2 < size) {
                                            zzdiVarZzbu = ((com.google.android.gms.internal.measurement.zzdj) ((Pair) listEmptyList.get(i2)).first).zzbu();
                                            arrayList.add((Long) ((Pair) listEmptyList.get(i2)).second);
                                            this.zzl.zzc().zzf();
                                            zzdiVarZzbu.zzK(39000L);
                                            ?? r15 = r22;
                                            zzdiVarZzbu.zzr(r15);
                                            this.zzl.zzas();
                                            zzdiVarZzbu.zzX(false);
                                            if (!z4) {
                                                zzdiVarZzbu.zzag();
                                            }
                                            zzlc.zzb();
                                            if (this.zzl.zzc().zzn(null, zzdw.zzay)) {
                                                if (!z5) {
                                                    zzdiVarZzbu.zzM();
                                                    zzdiVarZzbu.zzO();
                                                }
                                                if (!z6) {
                                                    zzdiVarZzbu.zzQ();
                                                }
                                            }
                                            if (this.zzl.zzc().zzn(strZzw, zzdw.zzV)) {
                                                zzdiVarZzbu.zzam(zzn().zzr(((com.google.android.gms.internal.measurement.zzdj) zzdiVarZzbu.zzaA()).zzbp()));
                                            }
                                            Zzc.zzb(zzdiVarZzbu);
                                            i2++;
                                            r22 = r15;
                                        }
                                        Zzh = r22;
                                        if (Log.isLoggable(this.zzl.zzat().zzn(), 2)) {
                                            strZzh = zzn().zzh((com.google.android.gms.internal.measurement.zzdh) Zzc.zzaA());
                                        } else {
                                            strZzh = null;
                                        }
                                        zzn();
                                        byte[] bArrZzbp3 = ((com.google.android.gms.internal.measurement.zzdh) Zzc.zzaA()).zzbp();
                                        this.zzl.zzc();
                                        strZzb = zzdw.zzp.zzb(null);
                                        URL url3 = new URL(strZzb);
                                        Preconditions.checkArgument(!arrayList.isEmpty());
                                        if (this.zzw != null) {
                                            this.zzl.zzat().zzb().zza("Set uploading progress before finishing the previous upload");
                                        } else {
                                            this.zzw = new ArrayList((Collection) arrayList);
                                        }
                                        this.zzl.zzd().zzd.zzb(Zzh);
                                        if (size > 0) {
                                        }
                                        this.zzl.zzat().zzk().zzd("Uploading data. app, uncompressed size, data", arrayList, Integer.valueOf(bArrZzbp3.length), strZzh);
                                        this.zzs = true;
                                        Zzh = zzh();
                                        zzjx zzjxVar3 = new zzjx(this, strZzw);
                                        Zzh.zzg();
                                        Zzh.zzX();
                                        Preconditions.checkNotNull(url3);
                                        Preconditions.checkNotNull(bArrZzbp3);
                                        Preconditions.checkNotNull(zzjxVar3);
                                        Zzh.zzx.zzau().zzk(new zzen(Zzh, strZzw, url3, bArrZzbp3, null, zzjxVar3));
                                        CurrentTimeMillis = arrayList;
                                        r11 = Zzh;
                                    }
                                }
                                this.zzt = false;
                            } else {
                                this.zzl.zzat().zzk().zza("Network not connected, ignoring upload request");
                                zzaj();
                                this.zzt = false;
                            }
                        }
                        zzak();
                    } catch (Throwable th8) {
                        th = th8;
                        z = false;
                        this.zzt = z;
                        zzak();
                        throw th;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    z = false;
                }
            }

            /* JADX WARN: Code duplicated, block: B:16:0x006f A[Catch: all -> 0x00f2, TRY_LEAVE, TryCatch #0 {all -> 0x00f2, blocks: (B:13:0x0065, B:14:0x0069, B:16:0x006f, B:17:0x0075, B:18:0x008f, B:21:0x009d, B:22:0x00a4, B:24:0x00a6, B:25:0x00b5, B:27:0x00b7, B:29:0x00bb, B:32:0x00c2, B:33:0x00c3), top: B:57:0x0065, inners: #2 }] */
            /* JADX WARN: Code duplicated, block: B:39:0x00e7 A[Catch: SQLiteException -> 0x00fb, all -> 0x0182, TryCatch #4 {SQLiteException -> 0x00fb, blocks: (B:12:0x0021, B:34:0x00ca, B:36:0x00dd, B:38:0x00e3, B:40:0x00ee, B:39:0x00e7, B:42:0x00f3, B:43:0x00fa), top: B:63:0x0021, outer: #1 }] */
            /* JADX WARN: Code duplicated, block: B:46:0x012d A[Catch: all -> 0x0182, PHI: r8
  0x012d: PHI (r8v20 int) = (r8v2 int), (r8v0 int) binds: [B:11:0x001f, B:9:0x001c] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0182, blocks: (B:4:0x000f, B:5:0x0011, B:46:0x012d, B:51:0x0172, B:50:0x015d, B:12:0x0021, B:34:0x00ca, B:36:0x00dd, B:38:0x00e3, B:40:0x00ee, B:39:0x00e7, B:42:0x00f3, B:43:0x00fa, B:45:0x00fc), top: B:58:0x000f, inners: #4 }] */
            /* JADX WARN: Code duplicated, block: B:48:0x0159  */
            /* JADX WARN: Code duplicated, block: B:50:0x015d A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x000f, B:5:0x0011, B:46:0x012d, B:51:0x0172, B:50:0x015d, B:12:0x0021, B:34:0x00ca, B:36:0x00dd, B:38:0x00e3, B:40:0x00ee, B:39:0x00e7, B:42:0x00f3, B:43:0x00fa, B:45:0x00fc), top: B:58:0x000f, inners: #4 }] */
            /* JADX WARN: Code duplicated, block: B:63:0x0021 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:64:0x009d A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:66:0x009c A[SYNTHETIC] */
            final void zzG(int i, Throwable th, byte[] bArr, String str) {
                zzai zzaiVarZzi;
                long jLongValue;
                this.zzl.zzau().zzg();
                zzs();
                if (bArr == null) {
                    try {
                        bArr = new byte[0];
                    } catch (Throwable th2) {
                        this.zzs = false;
                        zzak();
                        throw th2;
                    }
                }
                List<Long> list = this.zzw;
                this.zzw = null;
                if (i == 200) {
                    if (th == null) {
                        try {
                            this.zzl.zzd().zzc.zzb(this.zzl.zzax().currentTimeMillis());
                            this.zzl.zzd().zzd.zzb(0L);
                            zzaj();
                            this.zzl.zzat().zzk().zzc("Successful upload. Got network response. code, size", Integer.valueOf(i), Integer.valueOf(bArr.length));
                            zzi().zzb();
                            try {
                                for (Long l : list) {
                                    try {
                                        zzaiVarZzi = zzi();
                                        jLongValue = l.longValue();
                                        zzaiVarZzi.zzg();
                                        zzaiVarZzi.zzX();
                                        try {
                                            if (zzaiVarZzi.zze().delete("queue", "rowid=?", new String[]{String.valueOf(jLongValue)}) == 1) {
                                                throw new SQLiteException("Deleted fewer rows from queue than expected");
                                            }
                                        } catch (SQLiteException e) {
                                            zzaiVarZzi.zzx.zzat().zzb().zzb("Failed to delete a bundle in a queue table", e);
                                            throw e;
                                        }
                                    } catch (SQLiteException e2) {
                                        List<Long> list2 = this.zzx;
                                        if (list2 == null || !list2.contains(l)) {
                                            throw e2;
                                        }
                                    }
                                }
                                zzi().zzc();
                                zzi().zzd();
                                this.zzx = null;
                                if (zzh().zzb() || !zzai()) {
                                    this.zzy = -1L;
                                    zzaj();
                                } else {
                                    zzF();
                                }
                                this.zza = 0L;
                            } catch (Throwable th3) {
                                zzi().zzd();
                                throw th3;
                            }
                        } catch (SQLiteException e3) {
                            this.zzl.zzat().zzb().zzb("Database error while trying to delete uploaded bundles", e3);
                            this.zza = this.zzl.zzax().elapsedRealtime();
                            this.zzl.zzat().zzk().zzb("Disable upload, time", Long.valueOf(this.zza));
                        }
                    } else {
                        this.zzl.zzat().zzk().zzc("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
                        this.zzl.zzd().zzd.zzb(this.zzl.zzax().currentTimeMillis());
                        if (i != 503 || i == 429) {
                            this.zzl.zzd().zze.zzb(this.zzl.zzax().currentTimeMillis());
                        }
                        zzi().zzz(list);
                        zzaj();
                    }
                } else if (i == 204) {
                    i = 204;
                    if (th == null) {
                        this.zzl.zzd().zzc.zzb(this.zzl.zzax().currentTimeMillis());
                        this.zzl.zzd().zzd.zzb(0L);
                        zzaj();
                        this.zzl.zzat().zzk().zzc("Successful upload. Got network response. code, size", Integer.valueOf(i), Integer.valueOf(bArr.length));
                        zzi().zzb();
                        while (r8.hasNext()) {
                            zzaiVarZzi = zzi();
                            jLongValue = l.longValue();
                            zzaiVarZzi.zzg();
                            zzaiVarZzi.zzX();
                            if (zzaiVarZzi.zze().delete("queue", "rowid=?", new String[]{String.valueOf(jLongValue)}) == 1) {
                                throw new SQLiteException("Deleted fewer rows from queue than expected");
                            }
                        }
                        zzi().zzc();
                        zzi().zzd();
                        this.zzx = null;
                        if (zzh().zzb()) {
                            this.zzy = -1L;
                            zzaj();
                        } else {
                            this.zzy = -1L;
                            zzaj();
                        }
                        this.zza = 0L;
                    } else {
                        this.zzl.zzat().zzk().zzc("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
                        this.zzl.zzd().zzd.zzb(this.zzl.zzax().currentTimeMillis());
                        if (i != 503) {
                            this.zzl.zzd().zze.zzb(this.zzl.zzax().currentTimeMillis());
                        } else {
                            this.zzl.zzd().zze.zzb(this.zzl.zzax().currentTimeMillis());
                        }
                        zzi().zzz(list);
                        zzaj();
                    }
                } else {
                    this.zzl.zzat().zzk().zzc("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
                    this.zzl.zzd().zzd.zzb(this.zzl.zzax().currentTimeMillis());
                    if (i != 503) {
                        this.zzl.zzd().zze.zzb(this.zzl.zzax().currentTimeMillis());
                    } else {
                        this.zzl.zzd().zze.zzb(this.zzl.zzax().currentTimeMillis());
                    }
                    zzi().zzz(list);
                    zzaj();
                }
                this.zzs = false;
                zzak();
            }

            final void zzH(zzg zzgVar) {
                this.zzl.zzau().zzg();
                zzmg.zzb();
                if (this.zzl.zzc().zzn(zzgVar.zzc(), zzdw.zzah)) {
                    if (TextUtils.isEmpty(zzgVar.zzf()) && TextUtils.isEmpty(zzgVar.zzj()) && TextUtils.isEmpty(zzgVar.zzh())) {
                        zzI(zzgVar.zzc(), 204, null, null, null);
                        return;
                    }
                } else if (TextUtils.isEmpty(zzgVar.zzf()) && TextUtils.isEmpty(zzgVar.zzh())) {
                    zzI(zzgVar.zzc(), 204, null, null, null);
                    return;
                }
                zzae zzaeVarZzc = this.zzl.zzc();
                Uri.Builder builder = new Uri.Builder();
                String strZzf = zzgVar.zzf();
                if (TextUtils.isEmpty(strZzf)) {
                    zzmg.zzb();
                    if (zzaeVarZzc.zzx.zzc().zzn(zzgVar.zzc(), zzdw.zzah)) {
                        strZzf = zzgVar.zzj();
                        if (TextUtils.isEmpty(strZzf)) {
                            strZzf = zzgVar.zzh();
                        }
                    } else {
                        strZzf = zzgVar.zzh();
                    }
                }
                ArrayMap arrayMap = null;
                Uri.Builder builderEncodedAuthority = builder.scheme(zzdw.zzd.zzb(null)).encodedAuthority(zzdw.zze.zzb(null));
                String strValueOf = String.valueOf(strZzf);
                Uri.Builder builderAppendQueryParameter = builderEncodedAuthority.path(strValueOf.length() != 0 ? "config/app/".concat(strValueOf) : new String("config/app/")).appendQueryParameter("app_instance_id", zzgVar.zzd()).appendQueryParameter("platform", "android");
                zzaeVarZzc.zzf();
                builderAppendQueryParameter.appendQueryParameter("gmp_version", String.valueOf(39000L));
                String string = builder.build().toString();
                try {
                    URL url = new URL(string);
                    this.zzl.zzat().zzk().zzb("Fetching remote configuration", zzgVar.zzc());
                    com.google.android.gms.internal.measurement.zzcp zzcpVarZzb = zzf().zzb(zzgVar.zzc());
                    String strZzc = zzf().zzc(zzgVar.zzc());
                    if (zzcpVarZzb != null && !TextUtils.isEmpty(strZzc)) {
                        arrayMap = new ArrayMap();
                        arrayMap.put("If-Modified-Since", strZzc);
                    }
                    this.zzr = true;
                    zzeo zzeoVarZzh = zzh();
                    String strZzc2 = zzgVar.zzc();
                    zzjy zzjyVar = new zzjy(this);
                    zzeoVarZzh.zzg();
                    zzeoVarZzh.zzX();
                    Preconditions.checkNotNull(url);
                    Preconditions.checkNotNull(zzjyVar);
                    zzeoVarZzh.zzx.zzau().zzk(new zzen(zzeoVarZzh, strZzc2, url, null, arrayMap, zzjyVar));
                } catch (MalformedURLException unused) {
                    this.zzl.zzat().zzb().zzc("Failed to parse config URL. Not fetching. appId", zzei.zzl(zzgVar.zzc()), string);
                }
            }

            /* JADX WARN: Code duplicated, block: B:13:0x0047  */
            /* JADX WARN: Code duplicated, block: B:14:0x0049 A[PHI: r8
  0x0049: PHI (r8v14 int) = (r8v2 int), (r8v0 int) binds: [B:12:0x0045, B:10:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:51:0x011f A[Catch: all -> 0x017b, TRY_ENTER, TryCatch #1 {all -> 0x017b, blocks: (B:6:0x0030, B:16:0x004c, B:61:0x016f, B:21:0x0068, B:26:0x00c8, B:25:0x00b3, B:29:0x00d0, B:32:0x00dc, B:34:0x00e2, B:39:0x00ef, B:51:0x011f, B:53:0x0135, B:55:0x0158, B:57:0x0162, B:59:0x0168, B:60:0x016c, B:54:0x0145, B:45:0x0106, B:47:0x0110), top: B:70:0x0030, outer: #0 }] */
            /* JADX WARN: Code duplicated, block: B:53:0x0135 A[Catch: all -> 0x017b, TryCatch #1 {all -> 0x017b, blocks: (B:6:0x0030, B:16:0x004c, B:61:0x016f, B:21:0x0068, B:26:0x00c8, B:25:0x00b3, B:29:0x00d0, B:32:0x00dc, B:34:0x00e2, B:39:0x00ef, B:51:0x011f, B:53:0x0135, B:55:0x0158, B:57:0x0162, B:59:0x0168, B:60:0x016c, B:54:0x0145, B:45:0x0106, B:47:0x0110), top: B:70:0x0030, outer: #0 }] */
            /* JADX WARN: Code duplicated, block: B:54:0x0145 A[Catch: all -> 0x017b, TryCatch #1 {all -> 0x017b, blocks: (B:6:0x0030, B:16:0x004c, B:61:0x016f, B:21:0x0068, B:26:0x00c8, B:25:0x00b3, B:29:0x00d0, B:32:0x00dc, B:34:0x00e2, B:39:0x00ef, B:51:0x011f, B:53:0x0135, B:55:0x0158, B:57:0x0162, B:59:0x0168, B:60:0x016c, B:54:0x0145, B:45:0x0106, B:47:0x0110), top: B:70:0x0030, outer: #0 }] */
            /* JADX WARN: Code duplicated, block: B:60:0x016c A[Catch: all -> 0x017b, TryCatch #1 {all -> 0x017b, blocks: (B:6:0x0030, B:16:0x004c, B:61:0x016f, B:21:0x0068, B:26:0x00c8, B:25:0x00b3, B:29:0x00d0, B:32:0x00dc, B:34:0x00e2, B:39:0x00ef, B:51:0x011f, B:53:0x0135, B:55:0x0158, B:57:0x0162, B:59:0x0168, B:60:0x016c, B:54:0x0145, B:45:0x0106, B:47:0x0110), top: B:70:0x0030, outer: #0 }] */
            final void zzI(String str, int i, Throwable th, byte[] bArr, Map<String, List<String>> map) {
                boolean z;
                zzai zzaiVarZzi;
                this.zzl.zzau().zzg();
                zzs();
                Preconditions.checkNotEmpty(str);
                if (bArr == null) {
                    try {
                        bArr = new byte[0];
                    } catch (Throwable th2) {
                        this.zzr = false;
                        zzak();
                        throw th2;
                    }
                }
                zzeg zzegVarZzk = this.zzl.zzat().zzk();
                Integer numValueOf = Integer.valueOf(bArr.length);
                zzegVarZzk.zzb("onConfigFetched. Response size", numValueOf);
                zzi().zzb();
                try {
                    zzg zzgVarZzs = zzi().zzs(str);
                    if (i == 200 || i == 204) {
                        if (th == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else if (i == 304) {
                        i = 304;
                        if (th == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    if (zzgVarZzs == null) {
                        this.zzl.zzat().zze().zzb("App does not exist in onConfigFetched. appId", zzei.zzl(str));
                    } else {
                        if (z || i == 404) {
                            List<String> list = map != null ? map.get("Last-Modified") : null;
                            String str2 = (list == null || list.size() <= 0) ? null : list.get(0);
                            if (i == 404 || i == 304) {
                                if (zzf().zzb(str) != null || zzf().zzh(str, null, null)) {
                                    zzgVarZzs.zzK(this.zzl.zzax().currentTimeMillis());
                                    zzi().zzt(zzgVarZzs);
                                    if (i == 404) {
                                        this.zzl.zzat().zzh().zzb("Config not found. Using empty config. appId", str);
                                    } else {
                                        this.zzl.zzat().zzk().zzc("Successfully fetched config. Got network response. code, size", Integer.valueOf(i), numValueOf);
                                    }
                                    if (zzh().zzb() || !zzai()) {
                                        zzaj();
                                    } else {
                                        zzF();
                                    }
                                } else {
                                    zzaiVarZzi = zzi();
                                }
                            } else if (zzf().zzh(str, bArr, str2)) {
                                zzgVarZzs.zzK(this.zzl.zzax().currentTimeMillis());
                                zzi().zzt(zzgVarZzs);
                                if (i == 404) {
                                    this.zzl.zzat().zzh().zzb("Config not found. Using empty config. appId", str);
                                } else {
                                    this.zzl.zzat().zzk().zzc("Successfully fetched config. Got network response. code, size", Integer.valueOf(i), numValueOf);
                                }
                                if (zzh().zzb()) {
                                    zzaj();
                                } else {
                                    zzaj();
                                }
                            } else {
                                zzaiVarZzi = zzi();
                            }
                            zzaiVarZzi.zzd();
                            this.zzr = false;
                            zzak();
                        }
                        zzgVarZzs.zzM(this.zzl.zzax().currentTimeMillis());
                        zzi().zzt(zzgVarZzs);
                        this.zzl.zzat().zzk().zzc("Fetching config failed. code, error", Integer.valueOf(i), th);
                        zzf().zzd(str);
                        this.zzl.zzd().zzd.zzb(this.zzl.zzax().currentTimeMillis());
                        if (i == 503 || i == 429) {
                            this.zzl.zzd().zze.zzb(this.zzl.zzax().currentTimeMillis());
                        }
                        zzaj();
                    }
                    zzi().zzc();
                    zzaiVarZzi = zzi();
                    zzaiVarZzi.zzd();
                    this.zzr = false;
                    zzak();
                } catch (Throwable th3) {
                    zzi().zzd();
                    throw th3;
                }
            }

            final void zzJ(Runnable runnable) {
                this.zzl.zzau().zzg();
                if (this.zzo == null) {
                    this.zzo = new ArrayList();
                }
                this.zzo.add(runnable);
            }

            final void zzK() {
                this.zzl.zzau().zzg();
                zzs();
                if (this.zzn) {
                    return;
                }
                this.zzn = true;
                if (zzL()) {
                    FileChannel fileChannel = this.zzv;
                    this.zzl.zzau().zzg();
                    int i = 0;
                    if (fileChannel == null || !fileChannel.isOpen()) {
                        this.zzl.zzat().zzb().zza("Bad channel to read from");
                    } else {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
                        try {
                            fileChannel.position(0L);
                            int i2 = fileChannel.read(byteBufferAllocate);
                            if (i2 == 4) {
                                byteBufferAllocate.flip();
                                i = byteBufferAllocate.getInt();
                            } else if (i2 != -1) {
                                this.zzl.zzat().zze().zzb("Unexpected data length. Bytes read", Integer.valueOf(i2));
                            }
                        } catch (IOException e) {
                            this.zzl.zzat().zzb().zzb("Failed to read from channel", e);
                        }
                    }
                    int iZzm = this.zzl.zzA().zzm();
                    this.zzl.zzau().zzg();
                    if (i > iZzm) {
                        this.zzl.zzat().zzb().zzc("Panic: can't downgrade version. Previous, current version", Integer.valueOf(i), Integer.valueOf(iZzm));
                        return;
                    }
                    if (i < iZzm) {
                        FileChannel fileChannel2 = this.zzv;
                        this.zzl.zzau().zzg();
                        if (fileChannel2 == null || !fileChannel2.isOpen()) {
                            this.zzl.zzat().zzb().zza("Bad channel to read from");
                        } else {
                            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
                            byteBufferAllocate2.putInt(iZzm);
                            byteBufferAllocate2.flip();
                            try {
                                fileChannel2.truncate(0L);
                                this.zzl.zzc().zzn(null, zzdw.zzaq);
                                fileChannel2.write(byteBufferAllocate2);
                                fileChannel2.force(true);
                                if (fileChannel2.size() != 4) {
                                    this.zzl.zzat().zzb().zzb("Error writing to channel. Bytes written", Long.valueOf(fileChannel2.size()));
                                }
                                this.zzl.zzat().zzk().zzc("Storage version upgraded. Previous, current version", Integer.valueOf(i), Integer.valueOf(iZzm));
                                return;
                            } catch (IOException e2) {
                                this.zzl.zzat().zzb().zzb("Failed to write to channel", e2);
                            }
                        }
                        this.zzl.zzat().zzb().zzc("Storage version upgrade failed. Previous, current version", Integer.valueOf(i), Integer.valueOf(iZzm));
                    }
                }
            }

            final boolean zzL() {
                FileLock fileLock;
                this.zzl.zzau().zzg();
                if (this.zzl.zzc().zzn(null, zzdw.zzag) && (fileLock = this.zzu) != null && fileLock.isValid()) {
                    this.zzl.zzat().zzk().zza("Storage concurrent access okay");
                    return true;
                }
                this.zze.zzx.zzc();
                try {
                    FileChannel channel = new RandomAccessFile(new File(this.zzl.zzaw().getFilesDir(), "google_app_measurement.db"), "rw").getChannel();
                    this.zzv = channel;
                    FileLock fileLockTryLock = channel.tryLock();
                    this.zzu = fileLockTryLock;
                    if (fileLockTryLock != null) {
                        this.zzl.zzat().zzk().zza("Storage concurrent access okay");
                        return true;
                    }
                    this.zzl.zzat().zzb().zza("Storage concurrent data access panic");
                    return false;
                } catch (FileNotFoundException e) {
                    this.zzl.zzat().zzb().zzb("Failed to acquire storage lock", e);
                    return false;
                } catch (IOException e2) {
                    this.zzl.zzat().zzb().zzb("Failed to access storage lock file", e2);
                    return false;
                } catch (OverlappingFileLockException e3) {
                    this.zzl.zzat().zze().zzb("Storage lock already acquired", e3);
                    return false;
                }
            }

            final void zzM(zzp zzpVar) {
                if (this.zzw != null) {
                    ArrayList arrayList = new ArrayList();
                    this.zzx = arrayList;
                    arrayList.addAll(this.zzw);
                }
                zzai zzaiVarZzi = zzi();
                String str = zzpVar.zza;
                Preconditions.checkNotEmpty(str);
                zzaiVarZzi.zzg();
                zzaiVarZzi.zzX();
                try {
                    SQLiteDatabase sQLiteDatabaseZze = zzaiVarZzi.zze();
                    String[] strArr = {str};
                    int iDelete = sQLiteDatabaseZze.delete("apps", "app_id=?", strArr) + sQLiteDatabaseZze.delete("events", "app_id=?", strArr) + sQLiteDatabaseZze.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseZze.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseZze.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseZze.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseZze.delete("queue", "app_id=?", strArr) + sQLiteDatabaseZze.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseZze.delete("main_event_params", "app_id=?", strArr) + sQLiteDatabaseZze.delete("default_event_params", "app_id=?", strArr);
                    if (iDelete > 0) {
                        zzaiVarZzi.zzx.zzat().zzk().zzc("Reset analytics data. app, records", str, Integer.valueOf(iDelete));
                    }
                } catch (SQLiteException e) {
                    zzaiVarZzi.zzx.zzat().zzb().zzc("Error resetting analytics data. appId, error", zzei.zzl(str), e);
                }
                if (zzpVar.zzh) {
                    zzS(zzpVar);
                }
            }

            /* JADX WARN: Code duplicated, block: B:36:0x00db A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:37:0x00dd  */
            /* JADX WARN: Code duplicated, block: B:40:0x00fc  */
            /* JADX WARN: Code duplicated, block: B:41:0x0112  */
            final void zzN(zzkg zzkgVar, zzp zzpVar) {
                zzao zzaoVarZzf;
                long jLongValue;
                this.zzl.zzau().zzg();
                zzs();
                if (zzan(zzpVar)) {
                    if (!zzpVar.zzh) {
                        zzX(zzpVar);
                        return;
                    }
                    int iZzo = this.zzl.zzl().zzo(zzkgVar.zzb);
                    int length = 0;
                    if (iZzo != 0) {
                        zzkk zzkkVarZzl = this.zzl.zzl();
                        String str = zzkgVar.zzb;
                        this.zzl.zzc();
                        String strZzC = zzkkVarZzl.zzC(str, 24, true);
                        String str2 = zzkgVar.zzb;
                        this.zzl.zzl().zzM(this.zzA, zzpVar.zza, iZzo, "_ev", strZzC, str2 != null ? str2.length() : 0);
                        return;
                    }
                    int iZzJ = this.zzl.zzl().zzJ(zzkgVar.zzb, zzkgVar.zza());
                    if (iZzJ != 0) {
                        zzkk zzkkVarZzl2 = this.zzl.zzl();
                        String str3 = zzkgVar.zzb;
                        this.zzl.zzc();
                        String strZzC2 = zzkkVarZzl2.zzC(str3, 24, true);
                        Object objZza = zzkgVar.zza();
                        if (objZza != null && ((objZza instanceof String) || (objZza instanceof CharSequence))) {
                            length = String.valueOf(objZza).length();
                        }
                        this.zzl.zzl().zzM(this.zzA, zzpVar.zza, iZzJ, "_ev", strZzC2, length);
                        return;
                    }
                    Object objZzK = this.zzl.zzl().zzK(zzkgVar.zzb, zzkgVar.zza());
                    if (objZzK == null) {
                        return;
                    }
                    if ("_sid".equals(zzkgVar.zzb)) {
                        long j = zzkgVar.zzc;
                        String str4 = zzkgVar.zzf;
                        zzki zzkiVarZzk = zzi().zzk(zzpVar.zza, "_sno");
                        if (zzkiVarZzk != null) {
                            Object obj = zzkiVarZzk.zze;
                            if (obj instanceof Long) {
                                jLongValue = ((Long) obj).longValue();
                            } else {
                                if (zzkiVarZzk != null) {
                                    this.zzl.zzat().zze().zzb("Retrieved last session number from database does not contain a valid (long) value", zzkiVarZzk.zze);
                                }
                                zzaoVarZzf = zzi().zzf(zzpVar.zza, "_s");
                                if (zzaoVarZzf != null) {
                                    jLongValue = zzaoVarZzf.zzc;
                                    this.zzl.zzat().zzk().zzb("Backfill the session number. Last used session number", Long.valueOf(jLongValue));
                                } else {
                                    jLongValue = 0;
                                }
                            }
                        } else {
                            if (zzkiVarZzk != null) {
                                this.zzl.zzat().zze().zzb("Retrieved last session number from database does not contain a valid (long) value", zzkiVarZzk.zze);
                            }
                            zzaoVarZzf = zzi().zzf(zzpVar.zza, "_s");
                            if (zzaoVarZzf != null) {
                                jLongValue = zzaoVarZzf.zzc;
                                this.zzl.zzat().zzk().zzb("Backfill the session number. Last used session number", Long.valueOf(jLongValue));
                            } else {
                                jLongValue = 0;
                            }
                        }
                        zzN(new zzkg("_sno", j, Long.valueOf(jLongValue + 1), str4), zzpVar);
                    }
                    zzki zzkiVar = new zzki(zzpVar.zza, zzkgVar.zzf, zzkgVar.zzb, zzkgVar.zzc, objZzK);
                    this.zzl.zzat().zzk().zzc("Setting user property", this.zzl.zzm().zze(zzkiVar.zzc), objZzK);
                    zzi().zzb();
                    try {
                        zzX(zzpVar);
                        boolean zZzj = zzi().zzj(zzkiVar);
                        zzi().zzc();
                        if (!zZzj) {
                            this.zzl.zzat().zzb().zzc("Too many unique user properties are set. Ignoring user property", this.zzl.zzm().zze(zzkiVar.zzc), zzkiVar.zze);
                            this.zzl.zzl().zzM(this.zzA, zzpVar.zza, 9, null, null, 0);
                        }
                    } finally {
                        zzi().zzd();
                    }
                }
            }

            final void zzO(zzkg zzkgVar, zzp zzpVar) {
                this.zzl.zzau().zzg();
                zzs();
                if (zzan(zzpVar)) {
                    if (!zzpVar.zzh) {
                        zzX(zzpVar);
                        return;
                    }
                    if ("_npa".equals(zzkgVar.zzb) && zzpVar.zzr != null) {
                        this.zzl.zzat().zzj().zza("Falling back to manifest metadata value for ad personalization");
                        zzN(new zzkg("_npa", this.zzl.zzax().currentTimeMillis(), Long.valueOf(true != zzpVar.zzr.booleanValue() ? 0L : 1L), DebugKt.DEBUG_PROPERTY_VALUE_AUTO), zzpVar);
                        return;
                    }
                    this.zzl.zzat().zzj().zzb("Removing user property", this.zzl.zzm().zze(zzkgVar.zzb));
                    zzi().zzb();
                    try {
                        zzX(zzpVar);
                        zzi().zzi(zzpVar.zza, zzkgVar.zzb);
                        zzi().zzc();
                        this.zzl.zzat().zzj().zzb("User property removed", this.zzl.zzm().zze(zzkgVar.zzb));
                    } finally {
                        zzi().zzd();
                    }
                }
            }

            final void zzP() {
                this.zzp++;
            }

            final void zzQ() {
                this.zzq++;
            }

            final zzfl zzR() {
                return this.zzl;
            }

            final void zzS(zzp zzpVar) {
                zzao zzaoVarZzf;
                boolean z;
                PackageInfo packageInfo;
                int i;
                ApplicationInfo applicationInfo;
                long j;
                boolean z2;
                this.zzl.zzau().zzg();
                zzs();
                Preconditions.checkNotNull(zzpVar);
                Preconditions.checkNotEmpty(zzpVar.zza);
                if (zzan(zzpVar)) {
                    zzg zzgVarZzs = zzi().zzs(zzpVar.zza);
                    if (zzgVarZzs != null && TextUtils.isEmpty(zzgVarZzs.zzf()) && !TextUtils.isEmpty(zzpVar.zzb)) {
                        zzgVarZzs.zzK(0L);
                        zzi().zzt(zzgVarZzs);
                        zzf().zze(zzpVar.zza);
                    }
                    if (!zzpVar.zzh) {
                        zzX(zzpVar);
                        return;
                    }
                    long jCurrentTimeMillis = zzpVar.zzm;
                    if (jCurrentTimeMillis == 0) {
                        jCurrentTimeMillis = this.zzl.zzax().currentTimeMillis();
                    }
                    this.zzl.zzz().zze();
                    int i2 = zzpVar.zzn;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            this.zzl.zzat().zze().zzc("Incorrect app type, assuming installed app. appId, appType", zzei.zzl(zzpVar.zza), Integer.valueOf(i2));
                            i2 = 0;
                        } else {
                            i2 = 1;
                        }
                    }
                    zzi().zzb();
                    try {
                        zzki zzkiVarZzk = zzi().zzk(zzpVar.zza, "_npa");
                        if (zzkiVarZzk == null || DebugKt.DEBUG_PROPERTY_VALUE_AUTO.equals(zzkiVarZzk.zzb)) {
                            Boolean bool = zzpVar.zzr;
                            if (bool != null) {
                                zzkg zzkgVar = new zzkg("_npa", jCurrentTimeMillis, Long.valueOf(true != bool.booleanValue() ? 0L : 1L), DebugKt.DEBUG_PROPERTY_VALUE_AUTO);
                                if (zzkiVarZzk == null || !zzkiVarZzk.zze.equals(zzkgVar.zzd)) {
                                    zzN(zzkgVar, zzpVar);
                                }
                            } else if (zzkiVarZzk != null) {
                                zzO(new zzkg("_npa", jCurrentTimeMillis, null, DebugKt.DEBUG_PROPERTY_VALUE_AUTO), zzpVar);
                            }
                        }
                        zzg zzgVarZzs2 = zzi().zzs(zzpVar.zza);
                        if (zzgVarZzs2 != null && this.zzl.zzl().zzB(zzpVar.zzb, zzgVarZzs2.zzf(), zzpVar.zzq, zzgVarZzs2.zzh())) {
                            this.zzl.zzat().zze().zzb("New GMP App Id passed in. Removing cached database data. appId", zzei.zzl(zzgVarZzs2.zzc()));
                            zzai zzaiVarZzi = zzi();
                            String strZzc = zzgVarZzs2.zzc();
                            zzaiVarZzi.zzX();
                            zzaiVarZzi.zzg();
                            Preconditions.checkNotEmpty(strZzc);
                            try {
                                SQLiteDatabase sQLiteDatabaseZze = zzaiVarZzi.zze();
                                String[] strArr = {strZzc};
                                int iDelete = sQLiteDatabaseZze.delete("events", "app_id=?", strArr) + sQLiteDatabaseZze.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseZze.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseZze.delete("apps", "app_id=?", strArr) + sQLiteDatabaseZze.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseZze.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseZze.delete("event_filters", "app_id=?", strArr) + sQLiteDatabaseZze.delete("property_filters", "app_id=?", strArr) + sQLiteDatabaseZze.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseZze.delete("consent_settings", "app_id=?", strArr);
                                if (iDelete > 0) {
                                    zzaiVarZzi.zzx.zzat().zzk().zzc("Deleted application data. app, records", strZzc, Integer.valueOf(iDelete));
                                }
                            } catch (SQLiteException e) {
                                zzaiVarZzi.zzx.zzat().zzb().zzc("Error deleting application data. appId, error", zzei.zzl(strZzc), e);
                            }
                            zzgVarZzs2 = null;
                        }
                        if (zzgVarZzs2 != null) {
                            if (((zzgVarZzs2.zzv() != -2147483648L || zzgVarZzs2.zzt() == null || zzgVarZzs2.zzt().equals(zzpVar.zzc)) ? false : true) | ((zzgVarZzs2.zzv() == -2147483648L || zzgVarZzs2.zzv() == zzpVar.zzj) ? false : true)) {
                                Bundle bundle = new Bundle();
                                bundle.putString("_pv", zzgVarZzs2.zzt());
                                zzB(new zzas("_au", new zzaq(bundle), DebugKt.DEBUG_PROPERTY_VALUE_AUTO, jCurrentTimeMillis), zzpVar);
                            }
                        }
                        zzX(zzpVar);
                        if (i2 == 0) {
                            zzaoVarZzf = zzi().zzf(zzpVar.zza, "_f");
                            z = false;
                        } else {
                            zzaoVarZzf = zzi().zzf(zzpVar.zza, "_v");
                            z = true;
                        }
                        if (zzaoVarZzf == null) {
                            long j2 = ((jCurrentTimeMillis / Utilities.MILLIS_IN_HOUR) + 1) * Utilities.MILLIS_IN_HOUR;
                            if (z) {
                                zzN(new zzkg("_fvt", jCurrentTimeMillis, Long.valueOf(j2), DebugKt.DEBUG_PROPERTY_VALUE_AUTO), zzpVar);
                                this.zzl.zzau().zzg();
                                zzs();
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("_c", 1L);
                                bundle2.putLong("_r", 1L);
                                bundle2.putLong("_et", 1L);
                                if (zzpVar.zzp) {
                                    bundle2.putLong("_dac", 1L);
                                }
                                zzA(new zzas("_v", new zzaq(bundle2), DebugKt.DEBUG_PROPERTY_VALUE_AUTO, jCurrentTimeMillis), zzpVar);
                            } else {
                                zzN(new zzkg("_fot", jCurrentTimeMillis, Long.valueOf(j2), DebugKt.DEBUG_PROPERTY_VALUE_AUTO), zzpVar);
                                this.zzl.zzau().zzg();
                                this.zzl.zzi().zza(zzpVar.zza);
                                this.zzl.zzau().zzg();
                                zzs();
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("_c", 1L);
                                bundle3.putLong("_r", 1L);
                                bundle3.putLong("_uwa", 0L);
                                bundle3.putLong("_pfo", 0L);
                                bundle3.putLong("_sys", 0L);
                                bundle3.putLong("_sysu", 0L);
                                bundle3.putLong("_et", 1L);
                                if (zzpVar.zzp) {
                                    bundle3.putLong("_dac", 1L);
                                }
                                zzai zzaiVarZzi2 = zzi();
                                String str = zzpVar.zza;
                                Preconditions.checkNotEmpty(str);
                                zzaiVarZzi2.zzg();
                                zzaiVarZzi2.zzX();
                                long jZzC = zzaiVarZzi2.zzC(str, "first_open_count");
                                if (this.zzl.zzaw().getPackageManager() == null) {
                                    this.zzl.zzat().zzb().zzb("PackageManager is null, first open report might be inaccurate. appId", zzei.zzl(zzpVar.zza));
                                    bundle3 = bundle3;
                                } else {
                                    try {
                                        try {
                                            packageInfo = Wrappers.packageManager(this.zzl.zzaw()).getPackageInfo(zzpVar.zza, 0);
                                        } catch (PackageManager.NameNotFoundException e2) {
                                            e = e2;
                                            this.zzl.zzat().zzb().zzc("Package info is null, first open report might be inaccurate. appId", zzei.zzl(zzpVar.zza), e);
                                            packageInfo = null;
                                        }
                                    } catch (PackageManager.NameNotFoundException e3) {
                                        e = e3;
                                    }
                                    if (packageInfo == null || packageInfo.firstInstallTime == 0) {
                                        i = 0;
                                    } else {
                                        if (packageInfo.firstInstallTime != packageInfo.lastUpdateTime) {
                                            if (!this.zzl.zzc().zzn(null, zzdw.zzal) || jZzC == 0) {
                                                bundle3.putLong("_uwa", 1L);
                                            }
                                            z2 = false;
                                        } else {
                                            z2 = true;
                                        }
                                        i = 0;
                                        zzN(new zzkg("_fi", jCurrentTimeMillis, Long.valueOf(true != z2 ? 0L : 1L), DebugKt.DEBUG_PROPERTY_VALUE_AUTO), zzpVar);
                                    }
                                    try {
                                        applicationInfo = Wrappers.packageManager(this.zzl.zzaw()).getApplicationInfo(zzpVar.zza, i);
                                    } catch (PackageManager.NameNotFoundException e4) {
                                        this.zzl.zzat().zzb().zzc("Application info is null, first open report might be inaccurate. appId", zzei.zzl(zzpVar.zza), e4);
                                        applicationInfo = null;
                                    }
                                    if (applicationInfo != null) {
                                        if ((applicationInfo.flags & 1) != 0) {
                                            j = 1;
                                            bundle3.putLong("_sys", 1L);
                                        } else {
                                            j = 1;
                                        }
                                        if ((applicationInfo.flags & 128) != 0) {
                                            bundle3.putLong("_sysu", j);
                                        }
                                    }
                                }
                                if (jZzC >= 0) {
                                    bundle3.putLong("_pfo", jZzC);
                                }
                                zzA(new zzas("_f", new zzaq(bundle3), DebugKt.DEBUG_PROPERTY_VALUE_AUTO, jCurrentTimeMillis), zzpVar);
                            }
                            if (!this.zzl.zzc().zzn(zzpVar.zza, zzdw.zzT)) {
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("_et", 1L);
                                bundle4.putLong("_fr", 1L);
                                zzA(new zzas("_e", new zzaq(bundle4), DebugKt.DEBUG_PROPERTY_VALUE_AUTO, jCurrentTimeMillis), zzpVar);
                            }
                        } else if (zzpVar.zzi) {
                            zzA(new zzas("_cd", new zzaq(new Bundle()), DebugKt.DEBUG_PROPERTY_VALUE_AUTO, jCurrentTimeMillis), zzpVar);
                        }
                        zzi().zzc();
                        zzi().zzd();
                    } catch (Throwable th) {
                        zzi().zzd();
                        throw th;
                    }
                }
            }

            final void zzT(zzaa zzaaVar) {
                zzp zzpVarZzam = zzam(zzaaVar.zza);
                if (zzpVarZzam != null) {
                    zzU(zzaaVar, zzpVarZzam);
                }
            }

            final void zzU(zzaa zzaaVar, zzp zzpVar) {
                zzas zzasVar;
                Preconditions.checkNotNull(zzaaVar);
                Preconditions.checkNotEmpty(zzaaVar.zza);
                Preconditions.checkNotNull(zzaaVar.zzb);
                Preconditions.checkNotNull(zzaaVar.zzc);
                Preconditions.checkNotEmpty(zzaaVar.zzc.zzb);
                this.zzl.zzau().zzg();
                zzs();
                if (zzan(zzpVar)) {
                    if (!zzpVar.zzh) {
                        zzX(zzpVar);
                        return;
                    }
                    zzaa zzaaVar2 = new zzaa(zzaaVar);
                    boolean z = false;
                    zzaaVar2.zze = false;
                    zzi().zzb();
                    try {
                        zzaa zzaaVarZzo = zzi().zzo(zzaaVar2.zza, zzaaVar2.zzc.zzb);
                        if (zzaaVarZzo != null && !zzaaVarZzo.zzb.equals(zzaaVar2.zzb)) {
                            this.zzl.zzat().zze().zzd("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.zzl.zzm().zze(zzaaVar2.zzc.zzb), zzaaVar2.zzb, zzaaVarZzo.zzb);
                        }
                        if (zzaaVarZzo != null && zzaaVarZzo.zze) {
                            zzaaVar2.zzb = zzaaVarZzo.zzb;
                            zzaaVar2.zzd = zzaaVarZzo.zzd;
                            zzaaVar2.zzh = zzaaVarZzo.zzh;
                            zzaaVar2.zzf = zzaaVarZzo.zzf;
                            zzaaVar2.zzi = zzaaVarZzo.zzi;
                            zzaaVar2.zze = true;
                            zzkg zzkgVar = zzaaVar2.zzc;
                            zzaaVar2.zzc = new zzkg(zzkgVar.zzb, zzaaVarZzo.zzc.zzc, zzkgVar.zza(), zzaaVarZzo.zzc.zzf);
                        } else if (TextUtils.isEmpty(zzaaVar2.zzf)) {
                            zzkg zzkgVar2 = zzaaVar2.zzc;
                            zzaaVar2.zzc = new zzkg(zzkgVar2.zzb, zzaaVar2.zzd, zzkgVar2.zza(), zzaaVar2.zzc.zzf);
                            zzaaVar2.zze = true;
                            z = true;
                        }
                        if (zzaaVar2.zze) {
                            zzkg zzkgVar3 = zzaaVar2.zzc;
                            zzki zzkiVar = new zzki(zzaaVar2.zza, zzaaVar2.zzb, zzkgVar3.zzb, zzkgVar3.zzc, zzkgVar3.zza());
                            if (zzi().zzj(zzkiVar)) {
                                this.zzl.zzat().zzj().zzd("User property updated immediately", zzaaVar2.zza, this.zzl.zzm().zze(zzkiVar.zzc), zzkiVar.zze);
                            } else {
                                this.zzl.zzat().zzb().zzd("(2)Too many active user properties, ignoring", zzei.zzl(zzaaVar2.zza), this.zzl.zzm().zze(zzkiVar.zzc), zzkiVar.zze);
                            }
                            if (z && (zzasVar = zzaaVar2.zzi) != null) {
                                zzC(new zzas(zzasVar, zzaaVar2.zzd), zzpVar);
                            }
                        }
                        if (zzi().zzn(zzaaVar2)) {
                            this.zzl.zzat().zzj().zzd("Conditional property added", zzaaVar2.zza, this.zzl.zzm().zze(zzaaVar2.zzc.zzb), zzaaVar2.zzc.zza());
                        } else {
                            this.zzl.zzat().zzb().zzd("Too many conditional properties, ignoring", zzei.zzl(zzaaVar2.zza), this.zzl.zzm().zze(zzaaVar2.zzc.zzb), zzaaVar2.zzc.zza());
                        }
                        zzi().zzc();
                    } finally {
                        zzi().zzd();
                    }
                }
            }

            final void zzV(zzaa zzaaVar) {
                zzp zzpVarZzam = zzam(zzaaVar.zza);
                if (zzpVarZzam != null) {
                    zzW(zzaaVar, zzpVarZzam);
                }
            }

            final void zzW(zzaa zzaaVar, zzp zzpVar) {
                Preconditions.checkNotNull(zzaaVar);
                Preconditions.checkNotEmpty(zzaaVar.zza);
                Preconditions.checkNotNull(zzaaVar.zzc);
                Preconditions.checkNotEmpty(zzaaVar.zzc.zzb);
                this.zzl.zzau().zzg();
                zzs();
                if (zzan(zzpVar)) {
                    if (!zzpVar.zzh) {
                        zzX(zzpVar);
                        return;
                    }
                    zzi().zzb();
                    try {
                        zzX(zzpVar);
                        zzaa zzaaVarZzo = zzi().zzo(zzaaVar.zza, zzaaVar.zzc.zzb);
                        if (zzaaVarZzo != null) {
                            this.zzl.zzat().zzj().zzc("Removing conditional user property", zzaaVar.zza, this.zzl.zzm().zze(zzaaVar.zzc.zzb));
                            zzi().zzp(zzaaVar.zza, zzaaVar.zzc.zzb);
                            if (zzaaVarZzo.zze) {
                                zzi().zzi(zzaaVar.zza, zzaaVar.zzc.zzb);
                            }
                            zzas zzasVar = zzaaVar.zzk;
                            if (zzasVar != null) {
                                zzaq zzaqVar = zzasVar.zzb;
                                Bundle bundleZzf = zzaqVar != null ? zzaqVar.zzf() : null;
                                zzkk zzkkVarZzl = this.zzl.zzl();
                                String str = zzaaVar.zza;
                                zzas zzasVar2 = zzaaVar.zzk;
                                zzC(zzkkVarZzl.zzV(str, zzasVar2.zza, bundleZzf, zzaaVarZzo.zzb, zzasVar2.zzd, true, false), zzpVar);
                            }
                        } else {
                            this.zzl.zzat().zze().zzc("Conditional user property doesn't exist", zzei.zzl(zzaaVar.zza), this.zzl.zzm().zze(zzaaVar.zzc.zzb));
                        }
                        zzi().zzc();
                    } finally {
                        zzi().zzd();
                    }
                }
            }

            /* JADX WARN: Code duplicated, block: B:102:0x02a3  */
            /* JADX WARN: Code duplicated, block: B:105:0x02b5  */
            /* JADX WARN: Code duplicated, block: B:128:0x0334  */
            /* JADX WARN: Code duplicated, block: B:136:0x0358  */
            /* JADX WARN: Code duplicated, block: B:139:0x0366  */
            /* JADX WARN: Code duplicated, block: B:152:0x03ac  */
            /* JADX WARN: Code duplicated, block: B:155:0x03ba  */
            /* JADX WARN: Code duplicated, block: B:156:0x03c0  */
            /* JADX WARN: Code duplicated, block: B:162:0x03d5 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:163:0x03d7  */
            final zzg zzX(zzp zzpVar) {
                boolean z;
                long j;
                String str;
                long j2;
                this.zzl.zzau().zzg();
                zzs();
                Preconditions.checkNotNull(zzpVar);
                Preconditions.checkNotEmpty(zzpVar.zza);
                zzg zzgVarZzs = zzi().zzs(zzpVar.zza);
                zzaf zzafVarZzk = zzaf.zza;
                zzlc.zzb();
                if (this.zzl.zzc().zzn(null, zzdw.zzay)) {
                    zzafVarZzk = zzx(zzpVar.zza).zzk(zzaf.zzc(zzpVar.zzv));
                }
                zzlc.zzb();
                String strZzf = (!this.zzl.zzc().zzn(null, zzdw.zzay) || zzafVarZzk.zzf()) ? this.zzk.zzf(zzpVar.zza) : "";
                zzlu.zzb();
                if (this.zzl.zzc().zzn(null, zzdw.zzam)) {
                    if (zzgVarZzs == null) {
                        zzgVarZzs = new zzg(this.zzl, zzpVar.zza);
                        zzlc.zzb();
                        if (this.zzl.zzc().zzn(null, zzdw.zzay)) {
                            if (zzafVarZzk.zzh()) {
                                zzgVarZzs.zze(zzD(zzafVarZzk));
                            }
                            if (zzafVarZzk.zzf()) {
                                zzgVarZzs.zzm(strZzf);
                            }
                        } else {
                            zzgVarZzs.zze(zzE());
                            zzgVarZzs.zzm(strZzf);
                        }
                    } else {
                        zzlc.zzb();
                        if ((!this.zzl.zzc().zzn(null, zzdw.zzay) || zzafVarZzk.zzf()) && !strZzf.equals(zzgVarZzs.zzl())) {
                            zzgVarZzs.zzm(strZzf);
                            zzlc.zzb();
                            if (this.zzl.zzc().zzn(null, zzdw.zzay)) {
                                zzgVarZzs.zze(zzD(zzafVarZzk));
                            } else {
                                zzgVarZzs.zze(zzE());
                            }
                        } else {
                            zzlc.zzb();
                            if (this.zzl.zzc().zzn(null, zzdw.zzay) && TextUtils.isEmpty(zzgVarZzs.zzd()) && zzafVarZzk.zzh()) {
                                zzgVarZzs.zze(zzD(zzafVarZzk));
                            }
                        }
                    }
                    zzgVarZzs.zzg(zzpVar.zzb);
                    zzgVarZzs.zzi(zzpVar.zzq);
                    zzmg.zzb();
                    if (this.zzl.zzc().zzn(zzgVarZzs.zzc(), zzdw.zzah)) {
                        zzgVarZzs.zzk(zzpVar.zzu);
                    }
                    if (!TextUtils.isEmpty(zzpVar.zzk)) {
                        zzgVarZzs.zzo(zzpVar.zzk);
                    }
                    long j3 = zzpVar.zze;
                    if (j3 != 0) {
                        zzgVarZzs.zzA(j3);
                    }
                    if (!TextUtils.isEmpty(zzpVar.zzc)) {
                        zzgVarZzs.zzu(zzpVar.zzc);
                    }
                    zzgVarZzs.zzw(zzpVar.zzj);
                    String str2 = zzpVar.zzd;
                    if (str2 != null) {
                        zzgVarZzs.zzy(str2);
                    }
                    zzgVarZzs.zzC(zzpVar.zzf);
                    zzgVarZzs.zzG(zzpVar.zzh);
                    if (!TextUtils.isEmpty(zzpVar.zzg)) {
                        zzgVarZzs.zzac(zzpVar.zzg);
                    }
                    if (!this.zzl.zzc().zzn(null, zzdw.zzav)) {
                        zzgVarZzs.zzae(zzpVar.zzl);
                    }
                    zzgVarZzs.zzag(zzpVar.zzo);
                    zzgVarZzs.zzai(zzpVar.zzr);
                    zzgVarZzs.zzE(zzpVar.zzs);
                    if (zzgVarZzs.zza()) {
                        zzi().zzt(zzgVarZzs);
                    }
                    return zzgVarZzs;
                }
                zzaf zzafVarZzk2 = zzaf.zza;
                zzlc.zzb();
                if (this.zzl.zzc().zzn(null, zzdw.zzay)) {
                    zzafVarZzk2 = zzx(zzpVar.zza).zzk(zzaf.zzc(zzpVar.zzv));
                }
                boolean z2 = true;
                if (zzgVarZzs == null) {
                    zzgVarZzs = new zzg(this.zzl, zzpVar.zza);
                    zzlc.zzb();
                    if (this.zzl.zzc().zzn(null, zzdw.zzay)) {
                        if (zzafVarZzk2.zzh()) {
                            zzgVarZzs.zze(zzD(zzafVarZzk2));
                        }
                        if (zzafVarZzk2.zzf()) {
                            zzgVarZzs.zzm(strZzf);
                        }
                    } else {
                        zzgVarZzs.zze(zzE());
                        zzgVarZzs.zzm(strZzf);
                    }
                } else {
                    zzlc.zzb();
                    if ((this.zzl.zzc().zzn(null, zzdw.zzay) && !zzafVarZzk2.zzf()) || strZzf.equals(zzgVarZzs.zzl())) {
                        zzlc.zzb();
                        z = false;
                        if (this.zzl.zzc().zzn(null, zzdw.zzay) && TextUtils.isEmpty(zzgVarZzs.zzd()) && zzafVarZzk2.zzh()) {
                            zzgVarZzs.zze(zzD(zzafVarZzk2));
                        }
                        if (!TextUtils.equals(zzpVar.zzb, zzgVarZzs.zzf())) {
                            zzgVarZzs.zzg(zzpVar.zzb);
                            z = true;
                        }
                        if (!TextUtils.equals(zzpVar.zzq, zzgVarZzs.zzh())) {
                            zzgVarZzs.zzi(zzpVar.zzq);
                            z = true;
                        }
                        zzmg.zzb();
                        if (this.zzl.zzc().zzn(zzgVarZzs.zzc(), zzdw.zzah) && !TextUtils.equals(zzpVar.zzu, zzgVarZzs.zzj())) {
                            zzgVarZzs.zzk(zzpVar.zzu);
                            z = true;
                        }
                        if (!TextUtils.isEmpty(zzpVar.zzk) && !zzpVar.zzk.equals(zzgVarZzs.zzn())) {
                            zzgVarZzs.zzo(zzpVar.zzk);
                            z = true;
                        }
                        j = zzpVar.zze;
                        if (j != 0 && j != zzgVarZzs.zzz()) {
                            zzgVarZzs.zzA(zzpVar.zze);
                            z = true;
                        }
                        if (!TextUtils.isEmpty(zzpVar.zzc) && !zzpVar.zzc.equals(zzgVarZzs.zzt())) {
                            zzgVarZzs.zzu(zzpVar.zzc);
                            z = true;
                        }
                        if (zzpVar.zzj != zzgVarZzs.zzv()) {
                            zzgVarZzs.zzw(zzpVar.zzj);
                            z = true;
                        }
                        str = zzpVar.zzd;
                        if (str != null && !str.equals(zzgVarZzs.zzx())) {
                            zzgVarZzs.zzy(zzpVar.zzd);
                            z = true;
                        }
                        if (zzpVar.zzf != zzgVarZzs.zzB()) {
                            zzgVarZzs.zzC(zzpVar.zzf);
                            z = true;
                        }
                        if (zzpVar.zzh != zzgVarZzs.zzF()) {
                            zzgVarZzs.zzG(zzpVar.zzh);
                            z = true;
                        }
                        if (!TextUtils.isEmpty(zzpVar.zzg) && !zzpVar.zzg.equals(zzgVarZzs.zzaa())) {
                            zzgVarZzs.zzac(zzpVar.zzg);
                            z = true;
                        }
                        if (!this.zzl.zzc().zzn(null, zzdw.zzav) && zzpVar.zzl != zzgVarZzs.zzad()) {
                            zzgVarZzs.zzae(zzpVar.zzl);
                            z = true;
                        }
                        if (zzpVar.zzo != zzgVarZzs.zzaf()) {
                            zzgVarZzs.zzag(zzpVar.zzo);
                            z = true;
                        }
                        if (zzpVar.zzr != zzgVarZzs.zzah()) {
                            zzgVarZzs.zzai(zzpVar.zzr);
                        } else {
                            z2 = z;
                        }
                        j2 = zzpVar.zzs;
                        if (j2 != 0 || j2 == zzgVarZzs.zzD()) {
                            if (z2) {
                            }
                            return zzgVarZzs;
                        }
                        zzgVarZzs.zzE(zzpVar.zzs);
                        zzi().zzt(zzgVarZzs);
                        return zzgVarZzs;
                    }
                    zzgVarZzs.zzm(strZzf);
                    zzlc.zzb();
                    if (!this.zzl.zzc().zzn(null, zzdw.zzay)) {
                        zzgVarZzs.zze(zzE());
                    } else if (zzafVarZzk2.zzh()) {
                        zzgVarZzs.zze(zzD(zzafVarZzk2));
                    }
                }
                z = true;
                if (!TextUtils.equals(zzpVar.zzb, zzgVarZzs.zzf())) {
                    zzgVarZzs.zzg(zzpVar.zzb);
                    z = true;
                }
                if (!TextUtils.equals(zzpVar.zzq, zzgVarZzs.zzh())) {
                    zzgVarZzs.zzi(zzpVar.zzq);
                    z = true;
                }
                zzmg.zzb();
                if (this.zzl.zzc().zzn(zzgVarZzs.zzc(), zzdw.zzah)) {
                    zzgVarZzs.zzk(zzpVar.zzu);
                    z = true;
                }
                if (!TextUtils.isEmpty(zzpVar.zzk)) {
                    zzgVarZzs.zzo(zzpVar.zzk);
                    z = true;
                }
                j = zzpVar.zze;
                if (j != 0) {
                    zzgVarZzs.zzA(zzpVar.zze);
                    z = true;
                }
                if (!TextUtils.isEmpty(zzpVar.zzc)) {
                    zzgVarZzs.zzu(zzpVar.zzc);
                    z = true;
                }
                if (zzpVar.zzj != zzgVarZzs.zzv()) {
                    zzgVarZzs.zzw(zzpVar.zzj);
                    z = true;
                }
                str = zzpVar.zzd;
                if (str != null) {
                    zzgVarZzs.zzy(zzpVar.zzd);
                    z = true;
                }
                if (zzpVar.zzf != zzgVarZzs.zzB()) {
                    zzgVarZzs.zzC(zzpVar.zzf);
                    z = true;
                }
                if (zzpVar.zzh != zzgVarZzs.zzF()) {
                    zzgVarZzs.zzG(zzpVar.zzh);
                    z = true;
                }
                if (!TextUtils.isEmpty(zzpVar.zzg)) {
                    zzgVarZzs.zzac(zzpVar.zzg);
                    z = true;
                }
                if (!this.zzl.zzc().zzn(null, zzdw.zzav)) {
                    zzgVarZzs.zzae(zzpVar.zzl);
                    z = true;
                }
                if (zzpVar.zzo != zzgVarZzs.zzaf()) {
                    zzgVarZzs.zzag(zzpVar.zzo);
                    z = true;
                }
                if (zzpVar.zzr != zzgVarZzs.zzah()) {
                    zzgVarZzs.zzai(zzpVar.zzr);
                } else {
                    z2 = z;
                }
                j2 = zzpVar.zzs;
                if (j2 != 0) {
                    if (z2) {
                        zzi().zzt(zzgVarZzs);
                    }
                } else if (z2) {
                    zzi().zzt(zzgVarZzs);
                }
                return zzgVarZzs;
            }

            final String zzY(zzp zzpVar) {
                try {
                    return (String) this.zzl.zzau().zze(new zzjz(this, zzpVar)).get(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, TimeUnit.MILLISECONDS);
                } catch (InterruptedException | ExecutionException | TimeoutException e) {
                    this.zzl.zzat().zzb().zzc("Failed to get app instance id. appId", zzei.zzl(zzpVar.zza), e);
                    return null;
                }
            }

            final void zzZ(boolean z) {
                zzaj();
            }

            @Override // com.google.android.gms.measurement.internal.zzgg
            public final zzz zzas() {
                throw null;
            }

            @Override // com.google.android.gms.measurement.internal.zzgg
            public final zzei zzat() {
                return this.zzl.zzat();
            }

            @Override // com.google.android.gms.measurement.internal.zzgg
            public final zzfi zzau() {
                return this.zzl.zzau();
            }

            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Context zzaw() {
                return this.zzl.zzaw();
            }

            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Clock zzax() {
                return this.zzl.zzax();
            }

            protected final void zzc() {
                this.zzl.zzau().zzg();
                zzi().zzy();
                if (this.zzl.zzd().zzc.zza() == 0) {
                    this.zzl.zzd().zzc.zzb(this.zzl.zzax().currentTimeMillis());
                }
                zzaj();
            }

            public final zzae zzd() {
                return this.zzl.zzc();
            }

            public final zzfc zzf() {
                zzao(this.zzc);
                return this.zzc;
            }

            public final zzeo zzh() {
                zzao(this.zzd);
                return this.zzd;
            }

            public final zzai zzi() {
                zzao(this.zze);
                return this.zze;
            }

            public final zzeq zzj() {
                zzeq zzeqVar = this.zzf;
                if (zzeqVar != null) {
                    return zzeqVar;
                }
                throw new IllegalStateException("Network broadcast receiver not created");
            }

            public final zzjt zzk() {
                zzao(this.zzg);
                return this.zzg;
            }

            public final zzy zzl() {
                zzao(this.zzh);
                return this.zzh;
            }

            public final zzhs zzm() {
                zzao(this.zzj);
                return this.zzj;
            }

            public final zzkf zzn() {
                zzao(this.zzi);
                return this.zzi;
            }

            public final zzjc zzo() {
                return this.zzk;
            }

            public final zzed zzq() {
                return this.zzl.zzm();
            }

            public final zzkk zzr() {
                return this.zzl.zzl();
            }

            final void zzs() {
                if (!this.zzm) {
                    throw new IllegalStateException("UploadController is not initialized");
                }
            }

            final void zzt(zzp zzpVar) {
                this.zzl.zzau().zzg();
                zzs();
                Preconditions.checkNotEmpty(zzpVar.zza);
                zzX(zzpVar);
            }

            final void zzu(zzp zzpVar) {
                zzlc.zzb();
                if (this.zzl.zzc().zzn(null, zzdw.zzay)) {
                    this.zzl.zzau().zzg();
                    zzs();
                    Preconditions.checkNotEmpty(zzpVar.zza);
                    zzaf zzafVarZzc = zzaf.zzc(zzpVar.zzv);
                    zzaf zzafVarZzx = zzx(zzpVar.zza);
                    this.zzl.zzat().zzk().zzc("Setting consent, package, consent", zzpVar.zza, zzafVarZzc);
                    zzv(zzpVar.zza, zzafVarZzc);
                    if (zzafVarZzc.zzi(zzafVarZzx)) {
                        zzM(zzpVar);
                    }
                }
            }

            final void zzv(String str, zzaf zzafVar) {
                zzlc.zzb();
                if (this.zzl.zzc().zzn(null, zzdw.zzay)) {
                    this.zzl.zzau().zzg();
                    zzs();
                    this.zzz.put(str, zzafVar);
                    zzai zzaiVarZzi = zzi();
                    zzlc.zzb();
                    if (zzaiVarZzi.zzx.zzc().zzn(null, zzdw.zzay)) {
                        Preconditions.checkNotNull(str);
                        Preconditions.checkNotNull(zzafVar);
                        zzaiVarZzi.zzg();
                        zzaiVarZzi.zzX();
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("app_id", str);
                        contentValues.put("consent_state", zzafVar.zzd());
                        try {
                            if (zzaiVarZzi.zze().insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                                zzaiVarZzi.zzx.zzat().zzb().zzb("Failed to insert/update consent setting (got -1). appId", zzei.zzl(str));
                            }
                        } catch (SQLiteException e) {
                            zzaiVarZzi.zzx.zzat().zzb().zzc("Error storing consent setting. appId, error", zzei.zzl(str), e);
                        }
                    }
                }
            }

            final zzaf zzx(String str) {
                String string;
                zzaf zzafVar = zzaf.zza;
                zzlc.zzb();
                Cursor cursorRawQuery = null;
                if (this.zzl.zzc().zzn(null, zzdw.zzay)) {
                    this.zzl.zzau().zzg();
                    zzs();
                    zzafVar = this.zzz.get(str);
                    if (zzafVar == null) {
                        zzai zzaiVarZzi = zzi();
                        Preconditions.checkNotNull(str);
                        zzaiVarZzi.zzg();
                        zzaiVarZzi.zzX();
                        try {
                            try {
                                cursorRawQuery = zzaiVarZzi.zze().rawQuery("select consent_state from consent_settings where app_id=? limit 1;", new String[]{str});
                                if (cursorRawQuery.moveToFirst()) {
                                    string = cursorRawQuery.getString(0);
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                } else {
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    string = "G1";
                                }
                                zzaf zzafVarZzc = zzaf.zzc(string);
                                zzv(str, zzafVarZzc);
                                return zzafVarZzc;
                            } catch (SQLiteException e) {
                                zzaiVarZzi.zzx.zzat().zzb().zzc("Database error", "select consent_state from consent_settings where app_id=? limit 1;", e);
                                throw e;
                            }
                        } catch (Throwable th) {
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            throw th;
                        }
                    }
                }
                return zzafVar;
            }

            final long zzy() {
                long jCurrentTimeMillis = this.zzl.zzax().currentTimeMillis();
                zzex zzexVarZzd = this.zzl.zzd();
                zzexVarZzd.zzv();
                zzexVarZzd.zzg();
                long jZza = zzexVarZzd.zzg.zza();
                if (jZza == 0) {
                    jZza = ((long) zzexVarZzd.zzx.zzl().zzf().nextInt(86400000)) + 1;
                    zzexVarZzd.zzg.zzb(jZza);
                }
                return ((((jCurrentTimeMillis + jZza) / 1000) / 60) / 60) / 24;
            }

            final void zzz(zzas zzasVar, String str) {
                zzg zzgVarZzs = zzi().zzs(str);
                if (zzgVarZzs == null || TextUtils.isEmpty(zzgVarZzs.zzt())) {
                    this.zzl.zzat().zzj().zzb("No app data available; dropping event", str);
                    return;
                }
                Boolean boolZzal = zzal(zzgVarZzs);
                if (boolZzal == null) {
                    if (!"_ui".equals(zzasVar.zza)) {
                        this.zzl.zzat().zze().zzb("Could not find package. appId", zzei.zzl(str));
                    }
                } else if (!boolZzal.booleanValue()) {
                    this.zzl.zzat().zzb().zzb("App version does not match; dropping event. appId", zzei.zzl(str));
                    return;
                }
                String strZzf = zzgVarZzs.zzf();
                String strZzt = zzgVarZzs.zzt();
                long jZzv = zzgVarZzs.zzv();
                String strZzx = zzgVarZzs.zzx();
                long jZzz = zzgVarZzs.zzz();
                long jZzB = zzgVarZzs.zzB();
                boolean zZzF = zzgVarZzs.zzF();
                String strZzn = zzgVarZzs.zzn();
                long jZzad = zzgVarZzs.zzad();
                boolean zZzaf = zzgVarZzs.zzaf();
                String strZzh = zzgVarZzs.zzh();
                Boolean boolZzah = zzgVarZzs.zzah();
                long jZzD = zzgVarZzs.zzD();
                List<String> listZzaj = zzgVarZzs.zzaj();
                zzmg.zzb();
                String strZzj = this.zzl.zzc().zzn(zzgVarZzs.zzc(), zzdw.zzah) ? zzgVarZzs.zzj() : null;
                zzlc.zzb();
                zzA(zzasVar, new zzp(str, strZzf, strZzt, jZzv, strZzx, jZzz, jZzB, (String) null, zZzF, false, strZzn, jZzad, 0L, 0, zZzaf, false, strZzh, boolZzah, jZzD, listZzaj, strZzj, this.zzl.zzc().zzn(null, zzdw.zzay) ? zzx(str).zzd() : ""));
            }

            private final void zzaf(com.google.android.gms.internal.measurement.zzdi zzdiVar, long j, boolean z) {
                zzki zzkiVar;
                String str = true != z ? "_lte" : "_se";
                zzki zzkiVarZzk = zzi().zzk(zzdiVar.zzG(), str);
                if (zzkiVarZzk == null || zzkiVarZzk.zze == null) {
                    zzkiVar = new zzki(zzdiVar.zzG(), DebugKt.DEBUG_PROPERTY_VALUE_AUTO, str, this.zzl.zzax().currentTimeMillis(), Long.valueOf(j));
                } else {
                    zzkiVar = new zzki(zzdiVar.zzG(), DebugKt.DEBUG_PROPERTY_VALUE_AUTO, str, this.zzl.zzax().currentTimeMillis(), Long.valueOf(((Long) zzkiVarZzk.zze).longValue() + j));
                }
                com.google.android.gms.internal.measurement.zzdt zzdtVarZzj = com.google.android.gms.internal.measurement.zzdu.zzj();
                zzdtVarZzj.zzb(str);
                zzdtVarZzj.zza(this.zzl.zzax().currentTimeMillis());
                zzdtVarZzj.zze(((Long) zzkiVar.zze).longValue());
                com.google.android.gms.internal.measurement.zzdu zzduVarZzaA = zzdtVarZzj.zzaA();
                int iZzu = zzkf.zzu(zzdiVar, str);
                if (iZzu >= 0) {
                    zzdiVar.zzm(iZzu, zzduVarZzaA);
                } else {
                    zzdiVar.zzn(zzduVarZzaA);
                }
                if (j > 0) {
                    zzi().zzj(zzkiVar);
                    this.zzl.zzat().zzk().zzc("Updated engagement user property. scope, value", true != z ? "lifetime" : "session-scoped", zzkiVar.zze);
                }
            }
        }
