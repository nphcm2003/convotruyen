package com.google.android.play.core.review;

import com.facebook.internal.AnalyticsEvents;
import com.hz.ui.UIHandler;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.2 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzj {
    private static final Map zza;

    static {
        new HashSet(Arrays.asList(AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE, "unity"));
        zza = new HashMap();
        new com.google.android.play.core.review.internal.zzi("PlayCoreVersion");
    }

    public static synchronized Map zza() {
        Map map;
        map = zza;
        map.put("java", Integer.valueOf(UIHandler.EVENT_TEAMBOSS_SCORE));
        return map;
    }
}
