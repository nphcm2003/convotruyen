package javax.microedition.io;

/* JADX INFO: loaded from: classes2.dex */
public interface ContentConnection extends StreamConnection {
    String getEncoding();

    long getLength();

    String getType();
}
