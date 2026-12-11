package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: com.android.billingclient:billing@@9.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public interface zzdk<V> extends Future<V> {
    void zzb(Runnable runnable, Executor executor);
}
