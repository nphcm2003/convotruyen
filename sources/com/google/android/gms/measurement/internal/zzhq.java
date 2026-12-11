package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes2.dex */
final class zzhq implements Runnable {
    final /* synthetic */ zzhr zza;
    private final URL zzb;
    private final String zzc;
    private final zzfj zzd;

    public zzhq(zzhr zzhrVar, String str, URL url, byte[] bArr, Map map, zzfj zzfjVar, byte[] bArr2) {
        this.zza = zzhrVar;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(url);
        Preconditions.checkNotNull(zzfjVar);
        this.zzb = url;
        this.zzd = zzfjVar;
        this.zzc = str;
    }

    private final void zzb(final int i, final Exception exc, final byte[] bArr, final Map<String, List<String>> map) {
        this.zza.zzx.zzau().zzh(new Runnable(this, i, exc, bArr, map) { // from class: com.google.android.gms.measurement.internal.zzhp
            private final zzhq zza;
            private final int zzb;
            private final Exception zzc;
            private final byte[] zzd;
            private final Map zze;

            {
                this.zza = this;
                this.zzb = i;
                this.zzc = exc;
                this.zzd = bArr;
                this.zze = map;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zza(this.zzb, this.zzc, this.zzd, this.zze);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0067  */
    /* JADX WARN: Code duplicated, block: B:47:0x0075  */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int responseCode;
        Map<String, List<String>> map;
        Throwable th;
        HttpURLConnection httpURLConnectionZzd;
        Map<String, List<String>> map2;
        IOException e;
        InputStream inputStream;
        this.zza.zzav();
        try {
            httpURLConnectionZzd = this.zza.zzd(this.zzb);
            try {
                responseCode = httpURLConnectionZzd.getResponseCode();
                try {
                    try {
                        Map<String, List<String>> headerFields = httpURLConnectionZzd.getHeaderFields();
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            inputStream = httpURLConnectionZzd.getInputStream();
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i = inputStream.read(bArr);
                                    if (i <= 0) {
                                        break;
                                    } else {
                                        byteArrayOutputStream.write(bArr, 0, i);
                                    }
                                }
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                if (httpURLConnectionZzd != null) {
                                    httpURLConnectionZzd.disconnect();
                                }
                                zzb(responseCode, null, byteArray, headerFields);
                            } catch (Throwable th2) {
                                th = th2;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            inputStream = null;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        if (httpURLConnectionZzd != null) {
                            httpURLConnectionZzd.disconnect();
                        }
                        zzb(responseCode, e, null, map2);
                    } catch (Throwable th4) {
                        th = th4;
                        if (httpURLConnectionZzd != null) {
                            httpURLConnectionZzd.disconnect();
                        }
                        zzb(responseCode, null, null, map);
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                    map2 = null;
                    if (httpURLConnectionZzd != null) {
                        httpURLConnectionZzd.disconnect();
                    }
                    zzb(responseCode, e, null, map2);
                } catch (Throwable th5) {
                    th = th5;
                    map = null;
                    if (httpURLConnectionZzd != null) {
                        httpURLConnectionZzd.disconnect();
                    }
                    zzb(responseCode, null, null, map);
                    throw th;
                }
            } catch (IOException e4) {
                map2 = null;
                responseCode = 0;
                e = e4;
            } catch (Throwable th6) {
                map = null;
                responseCode = 0;
                th = th6;
            }
        } catch (IOException e5) {
            responseCode = 0;
            map2 = null;
            e = e5;
            httpURLConnectionZzd = null;
        } catch (Throwable th7) {
            responseCode = 0;
            map = null;
            th = th7;
            httpURLConnectionZzd = null;
        }
    }

    final /* synthetic */ void zza(int i, Exception exc, byte[] bArr, Map map) {
        this.zzd.zza(this.zzc, i, exc, bArr, map);
    }
}
