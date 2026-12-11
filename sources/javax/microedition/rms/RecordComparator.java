package javax.microedition.rms;

/* JADX INFO: loaded from: classes2.dex */
public interface RecordComparator {
    public static final int EQUIVALENT = 0;
    public static final int FOLLOWS = 1;
    public static final int PRECEDES = 255;

    int compare(byte[] bArr, byte[] bArr2);
}
