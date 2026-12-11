package kotlinx.serialization;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;

/* JADX INFO: compiled from: SerializationException.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlinx/serialization/UnknownFieldException;", "Lkotlinx/serialization/SerializationException;", FirebaseAnalytics.Param.INDEX, "", "(I)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 4, 0})
public final class UnknownFieldException extends SerializationException {
    public UnknownFieldException(int i) {
        super("An unknown field for index " + i);
    }
}
