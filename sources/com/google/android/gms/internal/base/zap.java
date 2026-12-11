package com.google.android.gms.internal.base;

import android.os.Build;
import com.hz.core.Define;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zap {
    public static final int zaa;

    static {
        zaa = Build.VERSION.SDK_INT >= 31 ? Define.SETTING_MAP_IMG_MINI : 0;
    }
}
