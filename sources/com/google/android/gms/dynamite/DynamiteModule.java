package com.google.android.gms.dynamite;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.facebook.internal.Utility$$ExternalSyntheticApiModelOutline0;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CrashUtils;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class DynamiteModule {
    public static final int LOCAL = -1;
    public static final int NONE = 0;
    public static final int NO_SELECTION = 0;
    public static final int REMOTE = 1;
    private static Boolean zzc = null;
    private static String zzd = null;
    private static boolean zze = false;
    private static int zzf = -1;
    private static Boolean zzg;
    private static zzp zzl;
    private static zzq zzm;
    private final Context zzk;
    private static final ThreadLocal zzh = new ThreadLocal();
    private static final ThreadLocal zzi = new zze();
    private static final VersionPolicy.IVersions zzj = new zzf();
    public static final VersionPolicy PREFER_REMOTE = new zzg();
    public static final VersionPolicy PREFER_LOCAL = new zzh();
    public static final VersionPolicy PREFER_REMOTE_VERSION_NO_FORCE_STAGING = new zzi();
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION = new zzj();
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING = new zzk();
    public static final VersionPolicy PREFER_HIGHEST_OR_REMOTE_VERSION = new zzl();
    public static final VersionPolicy zza = new zzm();
    public static final VersionPolicy zzb = new zzc();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public static class LoadingException extends Exception {
        /* synthetic */ LoadingException(String str, Throwable th, byte[] bArr) {
            super(str, th);
        }

        /* synthetic */ LoadingException(String str, byte[] bArr) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public interface VersionPolicy {

        /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
        public interface IVersions {
            int zza(Context context, String str, boolean z) throws LoadingException;

            int zzb(Context context, String str);
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
        public static class SelectionResult {
            public int localVersion = 0;
            public int remoteVersion = 0;
            public int selection = 0;
        }

        SelectionResult selectModule(Context context, String str, IVersions iVersions) throws LoadingException;
    }

    private DynamiteModule(Context context) {
        Preconditions.checkNotNull(context);
        this.zzk = context;
    }

    public static int getLocalVersion(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (Objects.equal(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String strValueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf).length() + 50 + String.valueOf(str).length() + 1);
            sb2.append("Module descriptor id '");
            sb2.append(strValueOf);
            sb2.append("' didn't match expected id '");
            sb2.append(str);
            sb2.append("'");
            Log.e("DynamiteModule", sb2.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 45);
            sb3.append("Local module descriptor class for ");
            sb3.append(str);
            sb3.append(" not found.");
            Log.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (Exception e) {
            String message = e.getMessage();
            String.valueOf(message);
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(message)));
            return 0;
        }
    }

    public static int getRemoteVersion(Context context, String str) {
        return zza(context, str, false);
    }

    /* JADX WARN: Code duplicated, block: B:123:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:124:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:127:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:132:0x02f2 A[Catch: all -> 0x0365, TryCatch #4 {all -> 0x0365, blocks: (B:5:0x0043, B:9:0x00ba, B:14:0x00c2, B:17:0x00c8, B:30:0x00e6, B:104:0x0271, B:105:0x027c, B:116:0x0292, B:118:0x02ba, B:120:0x02c9, B:130:0x02e9, B:131:0x02f1, B:108:0x0280, B:110:0x0282, B:111:0x028c, B:132:0x02f2, B:133:0x0313, B:134:0x0314, B:135:0x0364), top: B:151:0x0043 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0131 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x00eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x00c8 A[Catch: all -> 0x0365, TRY_LEAVE, TryCatch #4 {all -> 0x0365, blocks: (B:5:0x0043, B:9:0x00ba, B:14:0x00c2, B:17:0x00c8, B:30:0x00e6, B:104:0x0271, B:105:0x027c, B:116:0x0292, B:118:0x02ba, B:120:0x02c9, B:130:0x02e9, B:131:0x02f1, B:108:0x0280, B:110:0x0282, B:111:0x028c, B:132:0x02f2, B:133:0x0313, B:134:0x0314, B:135:0x0364), top: B:151:0x0043 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:21:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:24:0x00db  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f1 A[Catch: all -> 0x026b, TryCatch #7 {, blocks: (B:33:0x00eb, B:35:0x00f1, B:36:0x00f3, B:97:0x0262, B:98:0x026a), top: B:155:0x00eb }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00f6 A[Catch: all -> 0x026e, LoadingException -> 0x027d, RemoteException -> 0x0281, TRY_ENTER, TryCatch #8 {RemoteException -> 0x0281, LoadingException -> 0x027d, all -> 0x026e, blocks: (B:32:0x00ea, B:38:0x00f6, B:40:0x00fd, B:41:0x0130, B:45:0x0136, B:47:0x013e, B:49:0x0142, B:50:0x014e, B:57:0x015d, B:59:0x0162, B:61:0x0189, B:63:0x0191, B:64:0x0198, B:65:0x01a0, B:60:0x0176, B:68:0x01a3, B:69:0x01a4, B:70:0x01ac, B:71:0x01ad, B:72:0x01b5, B:75:0x01b8, B:76:0x01b9, B:78:0x01f0, B:80:0x01f7, B:82:0x01ff, B:88:0x0238, B:90:0x023e, B:91:0x0247, B:92:0x024f, B:83:0x020e, B:84:0x0216, B:86:0x0219, B:87:0x0229, B:93:0x0250, B:94:0x0258, B:95:0x0259, B:96:0x0261, B:101:0x026d), top: B:156:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00fd A[Catch: all -> 0x026e, LoadingException -> 0x027d, RemoteException -> 0x0281, TryCatch #8 {RemoteException -> 0x0281, LoadingException -> 0x027d, all -> 0x026e, blocks: (B:32:0x00ea, B:38:0x00f6, B:40:0x00fd, B:41:0x0130, B:45:0x0136, B:47:0x013e, B:49:0x0142, B:50:0x014e, B:57:0x015d, B:59:0x0162, B:61:0x0189, B:63:0x0191, B:64:0x0198, B:65:0x01a0, B:60:0x0176, B:68:0x01a3, B:69:0x01a4, B:70:0x01ac, B:71:0x01ad, B:72:0x01b5, B:75:0x01b8, B:76:0x01b9, B:78:0x01f0, B:80:0x01f7, B:82:0x01ff, B:88:0x0238, B:90:0x023e, B:91:0x0247, B:92:0x024f, B:83:0x020e, B:84:0x0216, B:86:0x0219, B:87:0x0229, B:93:0x0250, B:94:0x0258, B:95:0x0259, B:96:0x0261, B:101:0x026d), top: B:156:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0136 A[Catch: all -> 0x026e, LoadingException -> 0x027d, RemoteException -> 0x0281, TRY_ENTER, TryCatch #8 {RemoteException -> 0x0281, LoadingException -> 0x027d, all -> 0x026e, blocks: (B:32:0x00ea, B:38:0x00f6, B:40:0x00fd, B:41:0x0130, B:45:0x0136, B:47:0x013e, B:49:0x0142, B:50:0x014e, B:57:0x015d, B:59:0x0162, B:61:0x0189, B:63:0x0191, B:64:0x0198, B:65:0x01a0, B:60:0x0176, B:68:0x01a3, B:69:0x01a4, B:70:0x01ac, B:71:0x01ad, B:72:0x01b5, B:75:0x01b8, B:76:0x01b9, B:78:0x01f0, B:80:0x01f7, B:82:0x01ff, B:88:0x0238, B:90:0x023e, B:91:0x0247, B:92:0x024f, B:83:0x020e, B:84:0x0216, B:86:0x0219, B:87:0x0229, B:93:0x0250, B:94:0x0258, B:95:0x0259, B:96:0x0261, B:101:0x026d), top: B:156:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01ad A[Catch: all -> 0x026e, LoadingException -> 0x027d, RemoteException -> 0x0281, TryCatch #8 {RemoteException -> 0x0281, LoadingException -> 0x027d, all -> 0x026e, blocks: (B:32:0x00ea, B:38:0x00f6, B:40:0x00fd, B:41:0x0130, B:45:0x0136, B:47:0x013e, B:49:0x0142, B:50:0x014e, B:57:0x015d, B:59:0x0162, B:61:0x0189, B:63:0x0191, B:64:0x0198, B:65:0x01a0, B:60:0x0176, B:68:0x01a3, B:69:0x01a4, B:70:0x01ac, B:71:0x01ad, B:72:0x01b5, B:75:0x01b8, B:76:0x01b9, B:78:0x01f0, B:80:0x01f7, B:82:0x01ff, B:88:0x0238, B:90:0x023e, B:91:0x0247, B:92:0x024f, B:83:0x020e, B:84:0x0216, B:86:0x0219, B:87:0x0229, B:93:0x0250, B:94:0x0258, B:95:0x0259, B:96:0x0261, B:101:0x026d), top: B:156:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01b9 A[Catch: all -> 0x026e, LoadingException -> 0x027d, RemoteException -> 0x0281, TryCatch #8 {RemoteException -> 0x0281, LoadingException -> 0x027d, all -> 0x026e, blocks: (B:32:0x00ea, B:38:0x00f6, B:40:0x00fd, B:41:0x0130, B:45:0x0136, B:47:0x013e, B:49:0x0142, B:50:0x014e, B:57:0x015d, B:59:0x0162, B:61:0x0189, B:63:0x0191, B:64:0x0198, B:65:0x01a0, B:60:0x0176, B:68:0x01a3, B:69:0x01a4, B:70:0x01ac, B:71:0x01ad, B:72:0x01b5, B:75:0x01b8, B:76:0x01b9, B:78:0x01f0, B:80:0x01f7, B:82:0x01ff, B:88:0x0238, B:90:0x023e, B:91:0x0247, B:92:0x024f, B:83:0x020e, B:84:0x0216, B:86:0x0219, B:87:0x0229, B:93:0x0250, B:94:0x0258, B:95:0x0259, B:96:0x0261, B:101:0x026d), top: B:156:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01f0 A[Catch: all -> 0x026e, LoadingException -> 0x027d, RemoteException -> 0x0281, TryCatch #8 {RemoteException -> 0x0281, LoadingException -> 0x027d, all -> 0x026e, blocks: (B:32:0x00ea, B:38:0x00f6, B:40:0x00fd, B:41:0x0130, B:45:0x0136, B:47:0x013e, B:49:0x0142, B:50:0x014e, B:57:0x015d, B:59:0x0162, B:61:0x0189, B:63:0x0191, B:64:0x0198, B:65:0x01a0, B:60:0x0176, B:68:0x01a3, B:69:0x01a4, B:70:0x01ac, B:71:0x01ad, B:72:0x01b5, B:75:0x01b8, B:76:0x01b9, B:78:0x01f0, B:80:0x01f7, B:82:0x01ff, B:88:0x0238, B:90:0x023e, B:91:0x0247, B:92:0x024f, B:83:0x020e, B:84:0x0216, B:86:0x0219, B:87:0x0229, B:93:0x0250, B:94:0x0258, B:95:0x0259, B:96:0x0261, B:101:0x026d), top: B:156:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01f7 A[Catch: all -> 0x026e, LoadingException -> 0x027d, RemoteException -> 0x0281, TryCatch #8 {RemoteException -> 0x0281, LoadingException -> 0x027d, all -> 0x026e, blocks: (B:32:0x00ea, B:38:0x00f6, B:40:0x00fd, B:41:0x0130, B:45:0x0136, B:47:0x013e, B:49:0x0142, B:50:0x014e, B:57:0x015d, B:59:0x0162, B:61:0x0189, B:63:0x0191, B:64:0x0198, B:65:0x01a0, B:60:0x0176, B:68:0x01a3, B:69:0x01a4, B:70:0x01ac, B:71:0x01ad, B:72:0x01b5, B:75:0x01b8, B:76:0x01b9, B:78:0x01f0, B:80:0x01f7, B:82:0x01ff, B:88:0x0238, B:90:0x023e, B:91:0x0247, B:92:0x024f, B:83:0x020e, B:84:0x0216, B:86:0x0219, B:87:0x0229, B:93:0x0250, B:94:0x0258, B:95:0x0259, B:96:0x0261, B:101:0x026d), top: B:156:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01ff A[Catch: all -> 0x026e, LoadingException -> 0x027d, RemoteException -> 0x0281, TryCatch #8 {RemoteException -> 0x0281, LoadingException -> 0x027d, all -> 0x026e, blocks: (B:32:0x00ea, B:38:0x00f6, B:40:0x00fd, B:41:0x0130, B:45:0x0136, B:47:0x013e, B:49:0x0142, B:50:0x014e, B:57:0x015d, B:59:0x0162, B:61:0x0189, B:63:0x0191, B:64:0x0198, B:65:0x01a0, B:60:0x0176, B:68:0x01a3, B:69:0x01a4, B:70:0x01ac, B:71:0x01ad, B:72:0x01b5, B:75:0x01b8, B:76:0x01b9, B:78:0x01f0, B:80:0x01f7, B:82:0x01ff, B:88:0x0238, B:90:0x023e, B:91:0x0247, B:92:0x024f, B:83:0x020e, B:84:0x0216, B:86:0x0219, B:87:0x0229, B:93:0x0250, B:94:0x0258, B:95:0x0259, B:96:0x0261, B:101:0x026d), top: B:156:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:83:0x020e A[Catch: all -> 0x026e, LoadingException -> 0x027d, RemoteException -> 0x0281, TryCatch #8 {RemoteException -> 0x0281, LoadingException -> 0x027d, all -> 0x026e, blocks: (B:32:0x00ea, B:38:0x00f6, B:40:0x00fd, B:41:0x0130, B:45:0x0136, B:47:0x013e, B:49:0x0142, B:50:0x014e, B:57:0x015d, B:59:0x0162, B:61:0x0189, B:63:0x0191, B:64:0x0198, B:65:0x01a0, B:60:0x0176, B:68:0x01a3, B:69:0x01a4, B:70:0x01ac, B:71:0x01ad, B:72:0x01b5, B:75:0x01b8, B:76:0x01b9, B:78:0x01f0, B:80:0x01f7, B:82:0x01ff, B:88:0x0238, B:90:0x023e, B:91:0x0247, B:92:0x024f, B:83:0x020e, B:84:0x0216, B:86:0x0219, B:87:0x0229, B:93:0x0250, B:94:0x0258, B:95:0x0259, B:96:0x0261, B:101:0x026d), top: B:156:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0217 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0219 A[Catch: all -> 0x026e, LoadingException -> 0x027d, RemoteException -> 0x0281, TryCatch #8 {RemoteException -> 0x0281, LoadingException -> 0x027d, all -> 0x026e, blocks: (B:32:0x00ea, B:38:0x00f6, B:40:0x00fd, B:41:0x0130, B:45:0x0136, B:47:0x013e, B:49:0x0142, B:50:0x014e, B:57:0x015d, B:59:0x0162, B:61:0x0189, B:63:0x0191, B:64:0x0198, B:65:0x01a0, B:60:0x0176, B:68:0x01a3, B:69:0x01a4, B:70:0x01ac, B:71:0x01ad, B:72:0x01b5, B:75:0x01b8, B:76:0x01b9, B:78:0x01f0, B:80:0x01f7, B:82:0x01ff, B:88:0x0238, B:90:0x023e, B:91:0x0247, B:92:0x024f, B:83:0x020e, B:84:0x0216, B:86:0x0219, B:87:0x0229, B:93:0x0250, B:94:0x0258, B:95:0x0259, B:96:0x0261, B:101:0x026d), top: B:156:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0229 A[Catch: all -> 0x026e, LoadingException -> 0x027d, RemoteException -> 0x0281, TryCatch #8 {RemoteException -> 0x0281, LoadingException -> 0x027d, all -> 0x026e, blocks: (B:32:0x00ea, B:38:0x00f6, B:40:0x00fd, B:41:0x0130, B:45:0x0136, B:47:0x013e, B:49:0x0142, B:50:0x014e, B:57:0x015d, B:59:0x0162, B:61:0x0189, B:63:0x0191, B:64:0x0198, B:65:0x01a0, B:60:0x0176, B:68:0x01a3, B:69:0x01a4, B:70:0x01ac, B:71:0x01ad, B:72:0x01b5, B:75:0x01b8, B:76:0x01b9, B:78:0x01f0, B:80:0x01f7, B:82:0x01ff, B:88:0x0238, B:90:0x023e, B:91:0x0247, B:92:0x024f, B:83:0x020e, B:84:0x0216, B:86:0x0219, B:87:0x0229, B:93:0x0250, B:94:0x0258, B:95:0x0259, B:96:0x0261, B:101:0x026d), top: B:156:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:90:0x023e A[Catch: all -> 0x026e, LoadingException -> 0x027d, RemoteException -> 0x0281, TryCatch #8 {RemoteException -> 0x0281, LoadingException -> 0x027d, all -> 0x026e, blocks: (B:32:0x00ea, B:38:0x00f6, B:40:0x00fd, B:41:0x0130, B:45:0x0136, B:47:0x013e, B:49:0x0142, B:50:0x014e, B:57:0x015d, B:59:0x0162, B:61:0x0189, B:63:0x0191, B:64:0x0198, B:65:0x01a0, B:60:0x0176, B:68:0x01a3, B:69:0x01a4, B:70:0x01ac, B:71:0x01ad, B:72:0x01b5, B:75:0x01b8, B:76:0x01b9, B:78:0x01f0, B:80:0x01f7, B:82:0x01ff, B:88:0x0238, B:90:0x023e, B:91:0x0247, B:92:0x024f, B:83:0x020e, B:84:0x0216, B:86:0x0219, B:87:0x0229, B:93:0x0250, B:94:0x0258, B:95:0x0259, B:96:0x0261, B:101:0x026d), top: B:156:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0247 A[Catch: all -> 0x026e, LoadingException -> 0x027d, RemoteException -> 0x0281, TryCatch #8 {RemoteException -> 0x0281, LoadingException -> 0x027d, all -> 0x026e, blocks: (B:32:0x00ea, B:38:0x00f6, B:40:0x00fd, B:41:0x0130, B:45:0x0136, B:47:0x013e, B:49:0x0142, B:50:0x014e, B:57:0x015d, B:59:0x0162, B:61:0x0189, B:63:0x0191, B:64:0x0198, B:65:0x01a0, B:60:0x0176, B:68:0x01a3, B:69:0x01a4, B:70:0x01ac, B:71:0x01ad, B:72:0x01b5, B:75:0x01b8, B:76:0x01b9, B:78:0x01f0, B:80:0x01f7, B:82:0x01ff, B:88:0x0238, B:90:0x023e, B:91:0x0247, B:92:0x024f, B:83:0x020e, B:84:0x0216, B:86:0x0219, B:87:0x0229, B:93:0x0250, B:94:0x0258, B:95:0x0259, B:96:0x0261, B:101:0x026d), top: B:156:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0250 A[Catch: all -> 0x026e, LoadingException -> 0x027d, RemoteException -> 0x0281, TryCatch #8 {RemoteException -> 0x0281, LoadingException -> 0x027d, all -> 0x026e, blocks: (B:32:0x00ea, B:38:0x00f6, B:40:0x00fd, B:41:0x0130, B:45:0x0136, B:47:0x013e, B:49:0x0142, B:50:0x014e, B:57:0x015d, B:59:0x0162, B:61:0x0189, B:63:0x0191, B:64:0x0198, B:65:0x01a0, B:60:0x0176, B:68:0x01a3, B:69:0x01a4, B:70:0x01ac, B:71:0x01ad, B:72:0x01b5, B:75:0x01b8, B:76:0x01b9, B:78:0x01f0, B:80:0x01f7, B:82:0x01ff, B:88:0x0238, B:90:0x023e, B:91:0x0247, B:92:0x024f, B:83:0x020e, B:84:0x0216, B:86:0x0219, B:87:0x0229, B:93:0x0250, B:94:0x0258, B:95:0x0259, B:96:0x0261, B:101:0x026d), top: B:156:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0259 A[Catch: all -> 0x026e, LoadingException -> 0x027d, RemoteException -> 0x0281, TryCatch #8 {RemoteException -> 0x0281, LoadingException -> 0x027d, all -> 0x026e, blocks: (B:32:0x00ea, B:38:0x00f6, B:40:0x00fd, B:41:0x0130, B:45:0x0136, B:47:0x013e, B:49:0x0142, B:50:0x014e, B:57:0x015d, B:59:0x0162, B:61:0x0189, B:63:0x0191, B:64:0x0198, B:65:0x01a0, B:60:0x0176, B:68:0x01a3, B:69:0x01a4, B:70:0x01ac, B:71:0x01ad, B:72:0x01b5, B:75:0x01b8, B:76:0x01b9, B:78:0x01f0, B:80:0x01f7, B:82:0x01ff, B:88:0x0238, B:90:0x023e, B:91:0x0247, B:92:0x024f, B:83:0x020e, B:84:0x0216, B:86:0x0219, B:87:0x0229, B:93:0x0250, B:94:0x0258, B:95:0x0259, B:96:0x0261, B:101:0x026d), top: B:156:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0262 A[Catch: all -> 0x026b, TRY_ENTER, TryCatch #7 {, blocks: (B:33:0x00eb, B:35:0x00f1, B:36:0x00f3, B:97:0x0262, B:98:0x026a), top: B:155:0x00eb }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r30v0, types: [com.google.android.gms.dynamite.DynamiteModule$VersionPolicy] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v10, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static DynamiteModule load(Context context, VersionPolicy versionPolicy, String str) throws LoadingException {
        int i;
        DynamiteModule dynamiteModuleZze;
        Cursor cursor;
        int i2;
        Boolean bool;
        zzp zzpVarZzg;
        int iZzi;
        IObjectWrapper iObjectWrapperZze;
        Object objUnwrap;
        zzn zznVar;
        zzq zzqVar;
        zzn zznVar2;
        boolean z;
        Boolean boolValueOf;
        IObjectWrapper iObjectWrapperZze2;
        Cursor cursor2;
        ?? r4 = ":";
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new LoadingException("null application Context", null);
        }
        ThreadLocal threadLocal = zzh;
        zzn zznVar3 = (zzn) threadLocal.get();
        zzn zznVar4 = new zzn(null);
        threadLocal.set(zznVar4);
        ThreadLocal threadLocal2 = zzi;
        Long l = (Long) threadLocal2.get();
        long jLongValue = l.longValue();
        try {
            threadLocal2.set(Long.valueOf(SystemClock.uptimeMillis()));
            VersionPolicy.SelectionResult selectionResultSelectModule = versionPolicy.selectModule(context, str, zzj);
            int i3 = selectionResultSelectModule.localVersion;
            int i4 = selectionResultSelectModule.remoteVersion;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 26 + String.valueOf(i3).length() + 19 + String.valueOf(str).length() + 1 + String.valueOf(i4).length());
            sb.append("Considering local module ");
            sb.append(str);
            sb.append(":");
            sb.append(i3);
            sb.append(" and remote module ");
            sb.append(str);
            sb.append(":");
            sb.append(i4);
            Log.i("DynamiteModule", sb.toString());
            int i5 = selectionResultSelectModule.selection;
            if (i5 != 0) {
                if (i5 != -1) {
                    if (i5 == 1 || selectionResultSelectModule.remoteVersion != 0) {
                        if (i5 == -1) {
                            DynamiteModule dynamiteModuleZze2 = zze(applicationContext, str);
                            if (jLongValue == 0) {
                                threadLocal2.remove();
                            } else {
                                threadLocal2.set(l);
                            }
                            cursor2 = zznVar4.zza;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(zznVar3);
                            return dynamiteModuleZze2;
                        }
                        if (i5 == 1) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i5).length() + 36);
                            sb2.append("VersionPolicy returned invalid code:");
                            sb2.append(i5);
                            throw new LoadingException(sb2.toString(), null);
                        }
                        try {
                            try {
                                i2 = selectionResultSelectModule.remoteVersion;
                                try {
                                    synchronized (DynamiteModule.class) {
                                        if (zzb(context)) {
                                            throw new LoadingException("Remote loading disabled", null);
                                        }
                                        bool = zzc;
                                    }
                                    if (bool != null) {
                                        throw new LoadingException("Failed to determine which loading route to use.", null);
                                    }
                                    if (bool.booleanValue()) {
                                        StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i2).length());
                                        sb3.append("Selected remote version of ");
                                        sb3.append(str);
                                        sb3.append(", version >= ");
                                        sb3.append(i2);
                                        Log.i("DynamiteModule", sb3.toString());
                                        synchronized (DynamiteModule.class) {
                                            zzqVar = zzm;
                                        }
                                        if (zzqVar != null) {
                                            throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                        }
                                        zznVar2 = (zzn) threadLocal.get();
                                        if (zznVar2 != null || zznVar2.zza == null) {
                                            throw new LoadingException("No result cursor", null);
                                        }
                                        Context applicationContext2 = context.getApplicationContext();
                                        Cursor cursor3 = zznVar2.zza;
                                        ObjectWrapper.wrap(null);
                                        synchronized (DynamiteModule.class) {
                                            z = zzf >= 2;
                                            boolValueOf = Boolean.valueOf(z);
                                        }
                                        boolValueOf.getClass();
                                        if (z) {
                                            Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                            iObjectWrapperZze2 = zzqVar.zzf(ObjectWrapper.wrap(applicationContext2), str, i2, ObjectWrapper.wrap(cursor3));
                                        } else {
                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                            iObjectWrapperZze2 = zzqVar.zze(ObjectWrapper.wrap(applicationContext2), str, i2, ObjectWrapper.wrap(cursor3));
                                        }
                                        Context context2 = (Context) ObjectWrapper.unwrap(iObjectWrapperZze2);
                                        if (context2 == null) {
                                            throw new LoadingException("Failed to get module context", null);
                                        }
                                        dynamiteModuleZze = new DynamiteModule(context2);
                                    } else {
                                        StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i2).length());
                                        sb4.append("Selected remote version of ");
                                        sb4.append(str);
                                        sb4.append(", version >= ");
                                        sb4.append(i2);
                                        Log.i("DynamiteModule", sb4.toString());
                                        zzpVarZzg = zzg(context);
                                        if (zzpVarZzg != null) {
                                            throw new LoadingException("Failed to create IDynamiteLoader.", null);
                                        }
                                        iZzi = zzpVarZzg.zzi();
                                        if (iZzi >= 3) {
                                            zznVar = (zzn) threadLocal.get();
                                            if (zznVar != null) {
                                                throw new LoadingException("No cached result cursor holder", null);
                                            }
                                            iObjectWrapperZze = zzpVarZzg.zzk(ObjectWrapper.wrap(context), str, i2, ObjectWrapper.wrap(zznVar.zza));
                                        } else if (iZzi == 2) {
                                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                                            iObjectWrapperZze = zzpVarZzg.zzg(ObjectWrapper.wrap(context), str, i2);
                                        } else {
                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                            iObjectWrapperZze = zzpVarZzg.zze(ObjectWrapper.wrap(context), str, i2);
                                        }
                                        objUnwrap = ObjectWrapper.unwrap(iObjectWrapperZze);
                                        if (objUnwrap != null) {
                                            throw new LoadingException("Failed to load remote module.", null);
                                        }
                                        dynamiteModuleZze = new DynamiteModule((Context) objUnwrap);
                                    }
                                    if (jLongValue == 0) {
                                        zzi.remove();
                                    } else {
                                        zzi.set(l);
                                    }
                                    cursor = zznVar4.zza;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    zzh.set(zznVar3);
                                    return dynamiteModuleZze;
                                } catch (RemoteException e) {
                                    throw new LoadingException("Failed to load remote module.", e, null);
                                } catch (LoadingException e2) {
                                    throw e2;
                                } catch (Throwable th) {
                                    CrashUtils.addDynamiteErrorToDropBox(context, th);
                                    throw new LoadingException("Failed to load remote module.", th, null);
                                }
                            } catch (LoadingException e3) {
                                e = e3;
                                r4 = context;
                                String message = e.getMessage();
                                StringBuilder sb5 = new StringBuilder(String.valueOf(message).length() + 30);
                                sb5.append("Failed to load remote module: ");
                                sb5.append(message);
                                Log.w("DynamiteModule", sb5.toString());
                                i = selectionResultSelectModule.localVersion;
                                if (i != 0) {
                                }
                                throw new LoadingException("Remote load failed. No local fallback found.", e, null);
                            }
                        } catch (LoadingException e4) {
                            e = e4;
                            String message2 = e.getMessage();
                            StringBuilder sb6 = new StringBuilder(String.valueOf(message2).length() + 30);
                            sb6.append("Failed to load remote module: ");
                            sb6.append(message2);
                            Log.w("DynamiteModule", sb6.toString());
                            i = selectionResultSelectModule.localVersion;
                            if (i != 0 || versionPolicy.selectModule(r4, str, new zzo(i, 0)).selection != -1) {
                                throw new LoadingException("Remote load failed. No local fallback found.", e, null);
                            }
                            dynamiteModuleZze = zze(applicationContext, str);
                        }
                    }
                } else if (selectionResultSelectModule.localVersion != 0) {
                    i5 = -1;
                    if (i5 == 1) {
                    }
                    if (i5 == -1) {
                        DynamiteModule dynamiteModuleZze3 = zze(applicationContext, str);
                        if (jLongValue == 0) {
                            threadLocal2.remove();
                        } else {
                            threadLocal2.set(l);
                        }
                        cursor2 = zznVar4.zza;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        threadLocal.set(zznVar3);
                        return dynamiteModuleZze3;
                    }
                    if (i5 == 1) {
                        StringBuilder sb7 = new StringBuilder(String.valueOf(i5).length() + 36);
                        sb7.append("VersionPolicy returned invalid code:");
                        sb7.append(i5);
                        throw new LoadingException(sb7.toString(), null);
                    }
                    i2 = selectionResultSelectModule.remoteVersion;
                    synchronized (DynamiteModule.class) {
                        if (zzb(context)) {
                            throw new LoadingException("Remote loading disabled", null);
                        }
                        bool = zzc;
                        if (bool != null) {
                            throw new LoadingException("Failed to determine which loading route to use.", null);
                        }
                        if (bool.booleanValue()) {
                            StringBuilder sb8 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i2).length());
                            sb8.append("Selected remote version of ");
                            sb8.append(str);
                            sb8.append(", version >= ");
                            sb8.append(i2);
                            Log.i("DynamiteModule", sb8.toString());
                            synchronized (DynamiteModule.class) {
                                zzqVar = zzm;
                                if (zzqVar != null) {
                                    throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                }
                                zznVar2 = (zzn) threadLocal.get();
                                if (zznVar2 != null) {
                                }
                                throw new LoadingException("No result cursor", null);
                            }
                        }
                        StringBuilder sb9 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i2).length());
                        sb9.append("Selected remote version of ");
                        sb9.append(str);
                        sb9.append(", version >= ");
                        sb9.append(i2);
                        Log.i("DynamiteModule", sb9.toString());
                        zzpVarZzg = zzg(context);
                        if (zzpVarZzg != null) {
                            throw new LoadingException("Failed to create IDynamiteLoader.", null);
                        }
                        iZzi = zzpVarZzg.zzi();
                        if (iZzi >= 3) {
                            zznVar = (zzn) threadLocal.get();
                            if (zznVar != null) {
                                throw new LoadingException("No cached result cursor holder", null);
                            }
                            iObjectWrapperZze = zzpVarZzg.zzk(ObjectWrapper.wrap(context), str, i2, ObjectWrapper.wrap(zznVar.zza));
                        } else if (iZzi == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                            iObjectWrapperZze = zzpVarZzg.zzg(ObjectWrapper.wrap(context), str, i2);
                        } else {
                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                            iObjectWrapperZze = zzpVarZzg.zze(ObjectWrapper.wrap(context), str, i2);
                        }
                        objUnwrap = ObjectWrapper.unwrap(iObjectWrapperZze);
                        if (objUnwrap != null) {
                            throw new LoadingException("Failed to load remote module.", null);
                        }
                        dynamiteModuleZze = new DynamiteModule((Context) objUnwrap);
                        if (jLongValue == 0) {
                            zzi.remove();
                        } else {
                            zzi.set(l);
                        }
                        cursor = zznVar4.zza;
                        if (cursor != null) {
                            cursor.close();
                        }
                        zzh.set(zznVar3);
                        return dynamiteModuleZze;
                    }
                }
            }
            int i6 = selectionResultSelectModule.localVersion;
            int i7 = selectionResultSelectModule.remoteVersion;
            StringBuilder sb10 = new StringBuilder(String.valueOf(str).length() + 46 + String.valueOf(i6).length() + 23 + String.valueOf(i7).length() + 1);
            sb10.append("No acceptable module ");
            sb10.append(str);
            sb10.append(" found. Local version is ");
            sb10.append(i6);
            sb10.append(" and remote version is ");
            sb10.append(i7);
            sb10.append(".");
            throw new LoadingException(sb10.toString(), null);
        } catch (Throwable th2) {
            if (jLongValue == 0) {
                zzi.remove();
            } else {
                zzi.set(l);
            }
            Cursor cursor4 = zznVar4.zza;
            if (cursor4 != null) {
                cursor4.close();
            }
            zzh.set(zznVar3);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:89:0x0173 A[PHI: r0
  0x0173: PHI (r0v5 ??) = (r0v16 ??), (r0v17 ??) binds: [B:85:0x016a, B:87:0x0170] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x0184 A[Catch: all -> 0x01e8, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x01e8, blocks: (B:4:0x0006, B:62:0x00ed, B:64:0x00f3, B:69:0x011c, B:91:0x0176, B:95:0x0184, B:116:0x01e1, B:117:0x01e4, B:111:0x01d9, B:67:0x00f9, B:120:0x01e7, B:5:0x0007, B:8:0x000d, B:9:0x002a, B:60:0x00ea, B:20:0x004b, B:42:0x00a7, B:45:0x00aa, B:53:0x00c3, B:61:0x00ec, B:59:0x00c9), top: B:129:0x0006, inners: #3, #9 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.StringBuilder] */
    public static int zza(Context context, String str, boolean z) {
        Throwable th;
        RemoteException e;
        ?? r0;
        ?? r1;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = zzc;
                Cursor cursor2 = null;
                int iZzf = 0;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                            if (classLoader == ClassLoader.getSystemClassLoader()) {
                                bool = Boolean.FALSE;
                            } else if (classLoader != null) {
                                try {
                                    zzf(classLoader);
                                } catch (LoadingException unused) {
                                }
                                bool = Boolean.TRUE;
                            } else {
                                if (!zzb(context)) {
                                    return 0;
                                }
                                if (zze || Boolean.TRUE.equals(null)) {
                                    declaredField.set(null, ClassLoader.getSystemClassLoader());
                                    bool = Boolean.FALSE;
                                } else {
                                    try {
                                        int iZzc = zzc(context, str, z, true);
                                        String str2 = zzd;
                                        if (str2 != null && !str2.isEmpty()) {
                                            ClassLoader classLoaderZza = zzb.zza();
                                            if (classLoaderZza == null) {
                                                if (Build.VERSION.SDK_INT >= 29) {
                                                    Utility$$ExternalSyntheticApiModelOutline0.m$5();
                                                    String str3 = zzd;
                                                    Preconditions.checkNotNull(str3);
                                                    classLoaderZza = Utility$$ExternalSyntheticApiModelOutline0.m(str3, ClassLoader.getSystemClassLoader());
                                                } else {
                                                    String str4 = zzd;
                                                    Preconditions.checkNotNull(str4);
                                                    classLoaderZza = new zzd(str4, ClassLoader.getSystemClassLoader());
                                                }
                                            }
                                            zzf(classLoaderZza);
                                            declaredField.set(null, classLoaderZza);
                                            zzc = Boolean.TRUE;
                                            return iZzc;
                                        }
                                        return iZzc;
                                    } catch (LoadingException unused2) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                            zzc = bool;
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
                        String string = e2.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 30);
                        sb.append("Failed to load module via V2: ");
                        sb.append(string);
                        Log.w("DynamiteModule", sb.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return zzc(context, str, z, false);
                    } catch (LoadingException e3) {
                        String message = e3.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 42);
                        sb2.append("Failed to retrieve remote module version: ");
                        sb2.append(message);
                        Log.w("DynamiteModule", sb2.toString());
                        return 0;
                    }
                }
                ?? r2 = "Failed to retrieve remote module version: ";
                zzp zzpVarZzg = zzg(context);
                if (zzpVarZzg != null) {
                    try {
                        try {
                            int iZzi = zzpVarZzg.zzi();
                            if (iZzi >= 3) {
                                zzn zznVar = (zzn) zzh.get();
                                if (zznVar == null || (cursor = zznVar.zza) == null) {
                                    Cursor cursor3 = (Cursor) ObjectWrapper.unwrap(zzpVarZzg.zzj(ObjectWrapper.wrap(context), str, z, ((Long) zzi.get()).longValue()));
                                    if (cursor3 != null) {
                                        try {
                                            if (cursor3.moveToFirst()) {
                                                int i = cursor3.getInt(0);
                                                ?? r3 = r2;
                                                if (i > 0) {
                                                    boolean zZzd = zzd(cursor3);
                                                    r1 = zZzd;
                                                    r3 = zZzd;
                                                    if (!zZzd) {
                                                        cursor2 = cursor3;
                                                        r1 = r3;
                                                    }
                                                } else {
                                                    cursor2 = cursor3;
                                                    r1 = r3;
                                                }
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                iZzf = i;
                                                r2 = r1;
                                            } else {
                                                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                                r2 = r2;
                                                if (cursor3 != null) {
                                                    cursor3.close();
                                                    r2 = r2;
                                                }
                                            }
                                        } catch (RemoteException e4) {
                                            e = e4;
                                            cursor2 = cursor3;
                                            r0 = r2;
                                            String message2 = e.getMessage();
                                            ?? sb3 = new StringBuilder(String.valueOf(message2).length() + 42);
                                            sb3.append(r0);
                                            sb3.append(message2);
                                            Log.w("DynamiteModule", sb3.toString());
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            cursor2 = cursor3;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            throw th;
                                        }
                                    } else {
                                        Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                        r2 = r2;
                                        if (cursor3 != null) {
                                            cursor3.close();
                                            r2 = r2;
                                        }
                                    }
                                } else {
                                    iZzf = cursor.getInt(0);
                                    r2 = r2;
                                }
                            } else if (iZzi == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                iZzf = zzpVarZzg.zzh(ObjectWrapper.wrap(context), str, z);
                                r2 = r2;
                            } else {
                                Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                iZzf = zzpVarZzg.zzf(ObjectWrapper.wrap(context), str, z);
                                r2 = r2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (RemoteException e5) {
                        e = e5;
                        r0 = r2;
                    }
                }
                return iZzf;
            }
        } catch (Throwable th4) {
            CrashUtils.addDynamiteErrorToDropBox(context, th4);
            throw th4;
        }
    }

    private static boolean zzb(Context context) {
        if (Boolean.TRUE.equals(null) || Boolean.TRUE.equals(zzg)) {
            return true;
        }
        boolean z = false;
        if (zzg == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", true != PlatformVersion.isAtLeastQ() ? 0 : 268435456);
            if (GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z = true;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            zzg = boolValueOf;
            boolValueOf.getClass();
            if (z && providerInfoResolveContentProvider.applicationInfo != null && (providerInfoResolveContentProvider.applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                zze = true;
            }
        }
        if (!z) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x017f  */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x017c: MOVE (r2 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:100:0x017c */
    private static int zzc(Context context, String str, boolean z, boolean z2) throws Throwable {
        Cursor cursor;
        MatrixCursor matrixCursor;
        Cursor cursor2 = null;
        byte b = 0;
        byte b2 = 0;
        byte b3 = 0;
        try {
            try {
                boolean z3 = true;
                Uri uriBuild = new Uri.Builder().scheme(FirebaseAnalytics.Param.CONTENT).authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartUptime", String.valueOf(((Long) zzi.get()).longValue())).build();
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
                boolean z4 = false;
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    matrixCursor = null;
                } else {
                    try {
                        Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, null, null, null, null);
                        if (cursorQuery == null) {
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                            matrixCursor = null;
                        } else {
                            try {
                                int count = cursorQuery.getCount();
                                int columnCount = cursorQuery.getColumnCount();
                                matrixCursor = new MatrixCursor(cursorQuery.getColumnNames(), count);
                                for (int i = 0; i < count; i++) {
                                    if (!cursorQuery.moveToPosition(i)) {
                                        throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                    }
                                    Object[] objArr = new Object[columnCount];
                                    for (int i2 = 0; i2 < columnCount; i2++) {
                                        int type = cursorQuery.getType(i2);
                                        if (type == 0) {
                                            objArr[i2] = null;
                                        } else if (type == 1) {
                                            objArr[i2] = Long.valueOf(cursorQuery.getLong(i2));
                                        } else if (type == 2) {
                                            objArr[i2] = Double.valueOf(cursorQuery.getDouble(i2));
                                        } else if (type == 3) {
                                            objArr[i2] = cursorQuery.getString(i2);
                                        } else {
                                            if (type != 4) {
                                                throw new RemoteException("Unknown column type");
                                            }
                                            objArr[i2] = cursorQuery.getBlob(i2);
                                        }
                                    }
                                    matrixCursor.addRow(objArr);
                                }
                                cursorQuery.close();
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } catch (Throwable th) {
                                try {
                                    cursorQuery.close();
                                    throw th;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                    throw th;
                                }
                            }
                        }
                    } catch (RemoteException unused) {
                    } catch (Throwable th3) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th3;
                    }
                }
                if (matrixCursor != null) {
                    try {
                        if (matrixCursor.moveToFirst()) {
                            int i3 = matrixCursor.getInt(0);
                            if (i3 > 0) {
                                synchronized (DynamiteModule.class) {
                                    zzd = matrixCursor.getString(2);
                                    int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                    if (columnIndex >= 0) {
                                        zzf = matrixCursor.getInt(columnIndex);
                                    }
                                    int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                    if (columnIndex2 >= 0) {
                                        if (matrixCursor.getInt(columnIndex2) == 0) {
                                            z3 = false;
                                        }
                                        zze = z3;
                                        z4 = z3;
                                    }
                                }
                                if (zzd(matrixCursor)) {
                                    matrixCursor = null;
                                }
                            }
                            if (z2 && z4) {
                                throw new LoadingException("forcing fallback to container DynamiteLoader impl", b2 == true ? 1 : 0);
                            }
                            if (matrixCursor != null) {
                                matrixCursor.close();
                            }
                            return i3;
                        }
                    } catch (Exception e) {
                        e = e;
                        if (e instanceof LoadingException) {
                            throw e;
                        }
                        String message = e.getMessage();
                        StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 25);
                        sb.append("V2 version check failed: ");
                        sb.append(message);
                        throw new LoadingException(sb.toString(), e, b == true ? 1 : 0);
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new LoadingException("Failed to connect to dynamite module ContentResolver.", b3 == true ? 1 : 0);
            } catch (Exception e2) {
                e = e2;
            } catch (Throwable th4) {
                th = th4;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            cursor2 = cursor;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    private static boolean zzd(Cursor cursor) {
        zzn zznVar = (zzn) zzh.get();
        if (zznVar == null || zznVar.zza != null) {
            return false;
        }
        zznVar.zza = cursor;
        return true;
    }

    private static DynamiteModule zze(Context context, String str) {
        String.valueOf(str);
        Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
        return new DynamiteModule(context);
    }

    private static void zzf(ClassLoader classLoader) throws LoadingException {
        zzq zzqVar;
        byte[] bArr = null;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder == null) {
                zzqVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                zzqVar = iInterfaceQueryLocalInterface instanceof zzq ? (zzq) iInterfaceQueryLocalInterface : new zzq(iBinder);
            }
            zzm = zzqVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            throw new LoadingException("Failed to instantiate dynamite loader", e, bArr);
        }
    }

    private static zzp zzg(Context context) {
        zzp zzpVar;
        synchronized (DynamiteModule.class) {
            zzp zzpVar2 = zzl;
            if (zzpVar2 != null) {
                return zzpVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    zzpVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    zzpVar = iInterfaceQueryLocalInterface instanceof zzp ? (zzp) iInterfaceQueryLocalInterface : new zzp(iBinder);
                }
                if (zzpVar != null) {
                    zzl = zzpVar;
                    return zzpVar;
                }
            } catch (Exception e) {
                String message = e.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 45);
                sb.append("Failed to load IDynamiteLoader from GmsCore: ");
                sb.append(message);
                Log.e("DynamiteModule", sb.toString());
            }
            return null;
        }
    }

    public Context getModuleContext() {
        return this.zzk;
    }

    public IBinder instantiate(String str) throws LoadingException {
        try {
            return (IBinder) this.zzk.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            String.valueOf(str);
            throw new LoadingException("Failed to instantiate module class: ".concat(String.valueOf(str)), e, null);
        }
    }
}
