package online.cmn.sdk.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DateTimeUtilsSDK.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lonline/cmn/sdk/utils/DateTimeUtilsSDK;", "", "<init>", "()V", "TIME_DATE_FORMAT", "", "formatTimeToNumber", "date", "Ljava/util/Date;", "getYearFromBirthDay", "getMonthFromBirthDay", "getDayFromBirthDay", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DateTimeUtilsSDK {
    public static final DateTimeUtilsSDK INSTANCE = new DateTimeUtilsSDK();
    private static final String TIME_DATE_FORMAT = "yyyyMMddHHmmss";

    private DateTimeUtilsSDK() {
    }

    public final String formatTimeToNumber(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        String str = new SimpleDateFormat(TIME_DATE_FORMAT).format(Long.valueOf(date.getTime()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String getYearFromBirthDay(String date) {
        if (date != null) {
            try {
                Date date2 = new SimpleDateFormat("dd-MM-yyyy").parse(date);
                String str = new SimpleDateFormat("yyyy").format(date2 != null ? date2 : "");
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            } catch (ParseException unused) {
            }
        }
        return "";
    }

    public final String getMonthFromBirthDay(String date) {
        if (date != null) {
            try {
                Date date2 = new SimpleDateFormat("dd-MM-yyyy").parse(date);
                String str = new SimpleDateFormat("MM").format(date2 != null ? date2 : "");
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            } catch (ParseException unused) {
            }
        }
        return "";
    }

    public final String getDayFromBirthDay(String date) {
        if (date != null) {
            try {
                Date date2 = new SimpleDateFormat("dd-MM-yyyy").parse(date);
                String str = new SimpleDateFormat("dd").format(date2 != null ? date2 : "");
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            } catch (ParseException unused) {
            }
        }
        return "";
    }
}
