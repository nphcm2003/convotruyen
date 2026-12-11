package javax.microedition.rms;

/* JADX INFO: loaded from: classes2.dex */
public interface RecordEnumeration {
    void destroy();

    boolean hasNextElement();

    boolean hasPreviousElement();

    boolean isKeptUpdated();

    void keepUpdated(boolean z);

    byte[] nextRecord() throws RecordStoreException;

    int nextRecordId() throws InvalidRecordIDException;

    int numRecords();

    byte[] previousRecord() throws RecordStoreException;

    int previousRecordId() throws InvalidRecordIDException;

    void rebuild();

    void reset();
}
