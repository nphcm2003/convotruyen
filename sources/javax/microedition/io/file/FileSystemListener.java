package javax.microedition.io.file;

/* JADX INFO: loaded from: classes2.dex */
public interface FileSystemListener {
    public static final int ROOT_ADDED = 0;
    public static final int ROOT_REMOVED = 1;

    void rootChanged(int i, String str);
}
