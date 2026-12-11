package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;
import org.apache.http.protocol.HTTP;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes2.dex */
final class zzen implements Runnable {
    final /* synthetic */ zzeo zza;
    private final URL zzb;
    private final byte[] zzc;
    private final zzel zzd;
    private final String zze;
    private final Map<String, String> zzf;

    public zzen(zzeo zzeoVar, String str, URL url, byte[] bArr, Map<String, String> map, zzel zzelVar) {
        this.zza = zzeoVar;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(url);
        Preconditions.checkNotNull(zzelVar);
        this.zzb = url;
        this.zzc = bArr;
        this.zzd = zzelVar;
        this.zze = str;
        this.zzf = map;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a5 A[Catch: all -> 0x00cf, LOOP:1: B:24:0x009f->B:26:0x00a5, LOOP_END, TryCatch #4 {all -> 0x00cf, blocks: (B:23:0x009d, B:24:0x009f, B:26:0x00a5, B:27:0x00a9), top: B:82:0x009d }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00af A[Catch: all -> 0x00d9, IOException -> 0x00dc, TRY_ENTER, TRY_LEAVE, TryCatch #10 {IOException -> 0x00dc, all -> 0x00d9, blocks: (B:29:0x00af, B:40:0x00d5, B:41:0x00d8), top: B:92:0x008e }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:64:0x010e  */
    /* JADX WARN: Code duplicated, block: B:76:0x014e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0132 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x00a9 A[EDGE_INSN: B:95:0x00a9->B:27:0x00a9 BREAK  A[LOOP:1: B:24:0x009f->B:26:0x00a5], SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Throwable th;
        int responseCode;
        HttpURLConnection httpURLConnectionZzc;
        Map map;
        IOException e;
        Map map2;
        IOException iOException;
        zzem zzemVar;
        zzfi zzfiVarZzau;
        InputStream inputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        int i;
        this.zza.zzav();
        OutputStream outputStream = null;
        try {
            httpURLConnectionZzc = this.zza.zzc(this.zzb);
            try {
                Map<String, String> map3 = this.zzf;
                if (map3 != null) {
                    for (Map.Entry<String, String> entry : map3.entrySet()) {
                        httpURLConnectionZzc.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                if (this.zzc != null) {
                    byte[] bArrZzs = this.zza.zza.zzn().zzs(this.zzc);
                    zzeg zzegVarZzk = this.zza.zzx.zzat().zzk();
                    int length = bArrZzs.length;
                    zzegVarZzk.zzb("Uploading data. size", Integer.valueOf(length));
                    httpURLConnectionZzc.setDoOutput(true);
                    httpURLConnectionZzc.addRequestProperty(HTTP.CONTENT_ENCODING, "gzip");
                    httpURLConnectionZzc.setFixedLengthStreamingMode(length);
                    httpURLConnectionZzc.connect();
                    OutputStream outputStream2 = httpURLConnectionZzc.getOutputStream();
                    try {
                        outputStream2.write(bArrZzs);
                        outputStream2.close();
                        responseCode = httpURLConnectionZzc.getResponseCode();
                        try {
                            try {
                                Map<String, List<String>> headerFields = httpURLConnectionZzc.getHeaderFields();
                                try {
                                    byteArrayOutputStream = new ByteArrayOutputStream();
                                    inputStream = httpURLConnectionZzc.getInputStream();
                                    try {
                                        bArr = new byte[1024];
                                        while (true) {
                                            i = inputStream.read(bArr);
                                            if (i > 0) {
                                                break;
                                            } else {
                                                byteArrayOutputStream.write(bArr, 0, i);
                                            }
                                        }
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        if (httpURLConnectionZzc != null) {
                                            httpURLConnectionZzc.disconnect();
                                        }
                                        zzfiVarZzau = this.zza.zzx.zzau();
                                        zzemVar = new zzem(this.zze, this.zzd, responseCode, null, byteArray, headerFields, null);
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
                                iOException = e;
                                if (outputStream != null) {
                                    try {
                                        outputStream.close();
                                    } catch (IOException e3) {
                                        this.zza.zzx.zzat().zzb().zzc("Error closing HTTP compressed POST connection output stream. appId", zzei.zzl(this.zze), e3);
                                    }
                                }
                                if (httpURLConnectionZzc != null) {
                                    httpURLConnectionZzc.disconnect();
                                }
                                zzfiVarZzau = this.zza.zzx.zzau();
                                zzemVar = new zzem(this.zze, this.zzd, responseCode, iOException, null, map2, null);
                            } catch (Throwable th4) {
                                th = th4;
                                if (outputStream != null) {
                                    try {
                                        outputStream.close();
                                    } catch (IOException e4) {
                                        this.zza.zzx.zzat().zzb().zzc("Error closing HTTP compressed POST connection output stream. appId", zzei.zzl(this.zze), e4);
                                    }
                                }
                                if (httpURLConnectionZzc != null) {
                                    httpURLConnectionZzc.disconnect();
                                }
                                this.zza.zzx.zzau().zzh(new zzem(this.zze, this.zzd, responseCode, null, null, map, null));
                                throw th;
                            }
                        } catch (IOException e5) {
                            e = e5;
                            map2 = null;
                            iOException = e;
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            if (httpURLConnectionZzc != null) {
                                httpURLConnectionZzc.disconnect();
                            }
                            zzfiVarZzau = this.zza.zzx.zzau();
                            zzemVar = new zzem(this.zze, this.zzd, responseCode, iOException, null, map2, null);
                        } catch (Throwable th5) {
                            th = th5;
                            map = null;
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            if (httpURLConnectionZzc != null) {
                                httpURLConnectionZzc.disconnect();
                            }
                            this.zza.zzx.zzau().zzh(new zzem(this.zze, this.zzd, responseCode, null, null, map, null));
                            throw th;
                        }
                    } catch (IOException e6) {
                        responseCode = 0;
                        map2 = null;
                        iOException = e6;
                        outputStream = outputStream2;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (httpURLConnectionZzc != null) {
                            httpURLConnectionZzc.disconnect();
                        }
                        zzfiVarZzau = this.zza.zzx.zzau();
                        zzemVar = new zzem(this.zze, this.zzd, responseCode, iOException, null, map2, null);
                    } catch (Throwable th6) {
                        th = th6;
                        responseCode = 0;
                        map = null;
                        outputStream = outputStream2;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (httpURLConnectionZzc != null) {
                            httpURLConnectionZzc.disconnect();
                        }
                        this.zza.zzx.zzau().zzh(new zzem(this.zze, this.zzd, responseCode, null, null, map, null));
                        throw th;
                    }
                } else {
                    responseCode = httpURLConnectionZzc.getResponseCode();
                    Map<String, List<String>> headerFields2 = httpURLConnectionZzc.getHeaderFields();
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    inputStream = httpURLConnectionZzc.getInputStream();
                    bArr = new byte[1024];
                    while (true) {
                        i = inputStream.read(bArr);
                        if (i > 0) {
                            break;
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    }
                    byte[] byteArray2 = byteArrayOutputStream.toByteArray();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (httpURLConnectionZzc != null) {
                        httpURLConnectionZzc.disconnect();
                    }
                    zzfiVarZzau = this.zza.zzx.zzau();
                    zzemVar = new zzem(this.zze, this.zzd, responseCode, null, byteArray2, headerFields2, null);
                }
            } catch (IOException e7) {
                e = e7;
                responseCode = 0;
            } catch (Throwable th7) {
                th = th7;
                responseCode = 0;
            }
        } catch (IOException e8) {
            e = e8;
            responseCode = 0;
            httpURLConnectionZzc = null;
            map2 = null;
        } catch (Throwable th8) {
            th = th8;
            responseCode = 0;
            httpURLConnectionZzc = null;
            map = null;
        }
        zzfiVarZzau.zzh(zzemVar);
    }
}
