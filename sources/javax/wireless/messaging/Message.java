package javax.wireless.messaging;

import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public interface Message {
    String getAddress();

    Date getTimestamp();

    void setAddress(String str);
}
