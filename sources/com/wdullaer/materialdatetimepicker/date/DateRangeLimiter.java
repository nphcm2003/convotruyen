package com.wdullaer.materialdatetimepicker.date;

import android.os.Parcelable;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public interface DateRangeLimiter extends Parcelable {
    Calendar getEndDate();

    int getMaxYear();

    int getMinYear();

    Calendar getStartDate();

    boolean isOutOfRange(int i, int i2, int i3);

    Calendar setToNearestDate(Calendar calendar);

    /* JADX INFO: renamed from: com.wdullaer.materialdatetimepicker.date.DateRangeLimiter$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
    }
}
