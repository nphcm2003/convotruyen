package javax.microedition.rms;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import com.lori.app.PipActivity;
import javax.microedition.midlet.MIDlet;

/* JADX INFO: loaded from: classes2.dex */
public class SqlDao {
    public static final String COLUMNNAME_RECORDSTORE_NAME = "name";
    public static final String COLUMNNAME_RECORDSTORE_NEXTID = "nextId";
    public static final String COLUMNNAME_RECORDSTORE_NUMBER_OF_RECORDS = "number_of_records";
    public static final String COLUMNNAME_RECORDSTORE_RECORDSTORE_PK = "recordstore_pk";
    public static final String COLUMNNAME_RECORDSTORE_SIZE = "current_size";
    public static final String COLUMNNAME_RECORDSTORE_VERSION = "version";
    public static final String COLUMNNAME_RECORD_DATA = "bytes";
    public static final String COLUMNNAME_RECORD_RECORDNUMBER = "record_number";
    public static final String COLUMNNAME_RECORD_RECORDSTORE_FK = "recordstore_fk";
    public static final String COLUMNNAME_RECORD_RECORD_PK = "record_pk";
    public static final String TABLENAME_RECORD = "record";
    public static final String TABLENAME_RECORDSTORE = "recordstore";
    private static SQLiteDatabase database;
    private static SqlDao instance;

    final class RecordStoreSqliteOpenHelper extends SQLiteOpenHelper {
        SqlDao this$0;

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.beginTransaction();
            sQLiteDatabase.execSQL("CREATE TABLE recordstore (recordstore_pk INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,name VARCHAR(30) NOT NULL,current_size INT DEFAULT 0,nextId INT DEFAULT 1,auth_mode INT DEFAULT 0,writeable TINYINT(1) DEFAULT 0,version INT DEFAULT 0,number_of_records INT DEFAULT 0,timestamp INT DEFAULT 0);");
            sQLiteDatabase.execSQL("CREATE TABLE record (record_pk INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,recordstore_fk INT NOT NULL,bytes BLOB,record_number INT NOT NULL);");
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
        }

        RecordStoreSqliteOpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
            super(context, str, cursorFactory, i);
            this.this$0 = SqlDao.this;
        }
    }

    private SqlDao() {
        init();
    }

    private RecordStore extractRecordStore(Cursor cursor) {
        RecordStore recordStore;
        synchronized (this) {
            try {
                try {
                    cursor.moveToFirst();
                    int i = cursor.getInt(cursor.getColumnIndex(COLUMNNAME_RECORDSTORE_RECORDSTORE_PK));
                    int i2 = cursor.getInt(cursor.getColumnIndex("version"));
                    int i3 = cursor.getInt(cursor.getColumnIndex(COLUMNNAME_RECORDSTORE_NEXTID));
                    String string = cursor.getString(cursor.getColumnIndex("name"));
                    int i4 = cursor.getInt(cursor.getColumnIndex(COLUMNNAME_RECORDSTORE_NUMBER_OF_RECORDS));
                    int i5 = cursor.getInt(cursor.getColumnIndex(COLUMNNAME_RECORDSTORE_SIZE));
                    recordStore = new RecordStore(string, i);
                    recordStore.setVersion(i2);
                    recordStore.setNextId(i3);
                    recordStore.setNumberOfRecords(i4);
                    recordStore.setSize(i5);
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return recordStore;
    }

    public static SqlDao getInstance() {
        if (instance == null) {
            instance = new SqlDao();
        }
        return instance;
    }

    private void init() {
        database = new RecordStoreSqliteOpenHelper(((PipActivity) MIDlet.DEFAULT_ACTIVITY).getDefaultView().getContext(), "recordstoredb", null, 3).getWritableDatabase();
    }

    public int addRecord(long j, byte[] bArr) throws RecordStoreException {
        int i;
        synchronized (this) {
            Cursor cursor = null;
            try {
                Cursor cursorQuery = database.query(TABLENAME_RECORDSTORE, null, "recordstore_pk = ?", new String[]{j + ""}, null, null, null);
                try {
                    cursorQuery.moveToFirst();
                    int i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("version"));
                    i = cursorQuery.getInt(cursorQuery.getColumnIndex(COLUMNNAME_RECORDSTORE_NEXTID));
                    int i3 = cursorQuery.getInt(cursorQuery.getColumnIndex(COLUMNNAME_RECORDSTORE_NUMBER_OF_RECORDS));
                    int i4 = cursorQuery.getInt(cursorQuery.getColumnIndex(COLUMNNAME_RECORDSTORE_SIZE));
                    try {
                        cursorQuery.close();
                    } catch (Exception unused) {
                    }
                    ContentValues contentValues = new ContentValues();
                    try {
                        contentValues.put(COLUMNNAME_RECORD_DATA, bArr);
                        contentValues.put(COLUMNNAME_RECORD_RECORDNUMBER, new Integer(i));
                        contentValues.put(COLUMNNAME_RECORD_RECORDSTORE_FK, new Long(j));
                        database.beginTransaction();
                        database.insertOrThrow(TABLENAME_RECORD, null, contentValues);
                        database.setTransactionSuccessful();
                        database.endTransaction();
                        try {
                            contentValues.clear();
                            int length = i4 + bArr.length;
                            contentValues.put("version", new Integer(i2 + 1));
                            contentValues.put(COLUMNNAME_RECORDSTORE_NEXTID, new Integer(i + 1));
                            contentValues.put(COLUMNNAME_RECORDSTORE_NUMBER_OF_RECORDS, new Integer(i3 + 1));
                            contentValues.put(COLUMNNAME_RECORDSTORE_SIZE, new Integer(length));
                            database.beginTransaction();
                            database.update(TABLENAME_RECORDSTORE, contentValues, "recordstore_pk= ?", new String[]{Long.toString(j)});
                            database.setTransactionSuccessful();
                            database.endTransaction();
                        } catch (Exception e) {
                            throw new RecordStoreException(e.toString());
                        }
                    } catch (SQLException e2) {
                        throw new RecordStoreException(e2.toString());
                    }
                } catch (Exception e3) {
                    e = e3;
                    throw new RecordStoreException(e.toString());
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    try {
                        cursor.close();
                    } catch (Exception unused2) {
                    }
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
            }
        }
        return i;
    }

    public RecordStore createRecordStore(String str) throws RecordStoreException {
        RecordStore recordStore;
        synchronized (this) {
            if (str == null) {
                throw new IllegalArgumentException("The parameter 'recordStoreName' must not be null.");
            }
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("name", str);
                database.beginTransaction();
                long jInsertOrThrow = database.insertOrThrow(TABLENAME_RECORDSTORE, null, contentValues);
                database.setTransactionSuccessful();
                database.endTransaction();
                if (jInsertOrThrow != -1) {
                    recordStore = new RecordStore(str, jInsertOrThrow);
                } else {
                    throw new RecordStoreException("Could not insert record store row with name '" + str + "'. Reason: The method 'SQLiteDatabase.insertOrThrow' returned '-1' instead of throwing an exception.");
                }
            } catch (SQLException e) {
                throw new RecordStoreException("Could not insert record store row with name '" + str + "'. Reason: " + e);
            }
        }
        return recordStore;
    }

    public void deleteRecordStore(String str) throws RecordStoreNotFoundException {
        synchronized (this) {
            RecordStore recordStore = getRecordStore(str);
            if (recordStore == null) {
                throw new RecordStoreNotFoundException("Could not delete row in table 'recordstore' with value '" + str + "'");
            }
            try {
                database.beginTransaction();
                database.delete(TABLENAME_RECORDSTORE, "name = ?", new String[]{str});
                database.delete(TABLENAME_RECORD, "recordstore_fk = ?", new String[]{Long.toString(recordStore.recordStorePk)});
                database.setTransactionSuccessful();
                database.endTransaction();
            } catch (Exception unused) {
                Log.d("SqlDao", "deleteRecordStore() ERROR!!!!!!!!!!!!!!");
            }
        }
    }

    public void destroy() {
        synchronized (this) {
            try {
                database.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v0, types: [long] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    public byte[] getRecord(long j, int i) {
        Cursor cursorQuery;
        byte[] blob;
        synchronized (this) {
            ?? r0 = 0;
            blob = null;
            blob = null;
            try {
                try {
                    cursorQuery = database.query(TABLENAME_RECORD, new String[]{COLUMNNAME_RECORD_DATA}, "record_number=? AND recordstore_fk=?", new String[]{Long.toString(i), Long.toString(j)}, null, null, null);
                    try {
                        int count = cursorQuery.getCount();
                        j = cursorQuery;
                        if (count != 0) {
                            cursorQuery.moveToFirst();
                            blob = cursorQuery.getBlob(0);
                            j = cursorQuery;
                        }
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                        j = cursorQuery;
                    }
                } catch (Exception e2) {
                    e = e2;
                    cursorQuery = null;
                } catch (Throwable th) {
                    th = th;
                    try {
                        r0.close();
                    } catch (Exception unused) {
                    }
                    throw th;
                }
                try {
                    j.close();
                } catch (Exception unused2) {
                }
            } catch (Throwable th2) {
                th = th2;
                r0 = j;
            }
        }
        return blob;
    }

    public int[] getRecordIdsForRecordStore(long j) {
        int[] iArr;
        int[] iArr2;
        synchronized (this) {
            Cursor cursor = null;
            try {
                Cursor cursorQuery = database.query(TABLENAME_RECORD, new String[]{COLUMNNAME_RECORD_RECORDNUMBER}, "recordstore_fk=?", new String[]{Long.toString(j)}, null, null, "record_number ASC");
                try {
                    int count = cursorQuery.getCount();
                    if (count == 0) {
                        iArr2 = new int[0];
                        try {
                            cursorQuery.close();
                        } catch (Exception unused) {
                        }
                        return iArr2;
                    }
                    cursorQuery.moveToFirst();
                    int[] iArr3 = new int[count];
                    for (int i = 0; i < count; i++) {
                        iArr3[i] = cursorQuery.getInt(0);
                        cursorQuery.moveToNext();
                    }
                    cursorQuery.close();
                    try {
                        cursorQuery.close();
                    } catch (Exception unused2) {
                    }
                    return iArr3;
                } catch (Exception e) {
                    e = e;
                    cursor = cursorQuery;
                    iArr = null;
                    e.printStackTrace();
                    try {
                        cursor.close();
                    } catch (Exception unused3) {
                    }
                    iArr2 = iArr;
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    try {
                        cursor.close();
                    } catch (Exception unused4) {
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                iArr = null;
            }
        }
    }

    public int getRecordSize() {
        synchronized (this) {
        }
        return 0;
    }

    public RecordStore getRecordStore(long j) {
        Cursor cursorQuery;
        RecordStore recordStoreExtractRecordStore;
        synchronized (this) {
            try {
                if (j == 0) {
                    throw new IllegalArgumentException("The parameter 'recordStoreName' must not have a negative value.");
                }
                Cursor cursor = null;
                recordStoreExtractRecordStore = null;
                recordStoreExtractRecordStore = null;
                try {
                    cursorQuery = database.query(TABLENAME_RECORDSTORE, null, "recordstore_pk = ?", new String[]{j + ""}, null, null, null);
                    try {
                        try {
                            if (cursorQuery.getCount() != 0) {
                                recordStoreExtractRecordStore = extractRecordStore(cursorQuery);
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursor = cursorQuery;
                            try {
                                cursor.close();
                            } catch (Exception unused) {
                            }
                            throw th;
                        }
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                    }
                } catch (Exception e2) {
                    e = e2;
                    cursorQuery = null;
                } catch (Throwable th2) {
                    th = th2;
                    cursor.close();
                    throw th;
                }
                try {
                    cursorQuery.close();
                } catch (Exception unused2) {
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return recordStoreExtractRecordStore;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9, types: [android.database.Cursor] */
    public RecordStore getRecordStore(String str) {
        RecordStore recordStoreExtractRecordStore;
        Throwable th;
        Cursor cursorQuery;
        synchronized (this) {
            try {
                if (str == 0) {
                    throw new IllegalArgumentException("The parameter 'recordStoreName' must not be null.");
                }
                recordStoreExtractRecordStore = null;
                try {
                    try {
                        cursorQuery = database.query(TABLENAME_RECORDSTORE, null, "name = ?", new String[]{str}, null, null, null);
                        try {
                            int count = cursorQuery.getCount();
                            str = cursorQuery;
                            if (count != 0) {
                                recordStoreExtractRecordStore = extractRecordStore(cursorQuery);
                                str = cursorQuery;
                            }
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            str = cursorQuery;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        cursorQuery = null;
                    } catch (Throwable th2) {
                        th = th2;
                        str = 0;
                        try {
                            str.close();
                        } catch (Exception unused) {
                        }
                        throw th;
                    }
                    try {
                        str.close();
                    } catch (Exception unused2) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str.close();
                    throw th;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return recordStoreExtractRecordStore;
    }

    public String[] listRecordStores() {
        Cursor cursorQuery;
        Throwable th;
        String[] strArr;
        synchronized (this) {
            Cursor cursor = null;
            try {
                try {
                    try {
                        cursorQuery = database.query(TABLENAME_RECORDSTORE, new String[]{"name"}, null, null, null, null, null);
                        try {
                            int count = cursorQuery.getCount();
                            strArr = new String[count];
                            for (int i = 0; i < count; i++) {
                                cursorQuery.move(1);
                                strArr[i] = cursorQuery.getString(0);
                            }
                            try {
                                cursorQuery.close();
                            } catch (Exception unused) {
                            }
                        } catch (Exception e) {
                            e = e;
                            cursor = cursorQuery;
                            e.printStackTrace();
                            try {
                                cursor.close();
                            } catch (Exception unused2) {
                            }
                            strArr = null;
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                cursorQuery.close();
                            } catch (Exception unused3) {
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        cursorQuery = cursor;
                        th = th3;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return strArr;
    }

    public void removeRecord(long j, int i) throws RecordStoreException {
        synchronized (this) {
            try {
                RecordStore recordStore = getRecordStore(j);
                byte[] record = getRecord(j, i);
                ContentValues contentValues = new ContentValues();
                int size = recordStore.getSize() - record.length;
                int version = recordStore.getVersion() + 1;
                contentValues.put(COLUMNNAME_RECORDSTORE_SIZE, new Integer(size));
                contentValues.put("version", new Integer(version));
                database.update(TABLENAME_RECORDSTORE, contentValues, "recordstore_pk= ?", new String[]{Long.toString(j)});
                database.delete(TABLENAME_RECORD, "record_pk=? AND recordstore_fk=?", new String[]{Integer.toString(i), Long.toString(j)});
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void setRecord(long j, int i, byte[] bArr) throws RecordStoreException {
        synchronized (this) {
            try {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(COLUMNNAME_RECORD_DATA, bArr);
                    database.beginTransaction();
                    database.update(TABLENAME_RECORD, contentValues, "recordstore_fk= ? AND record_number=?", new String[]{Long.toString(j), Integer.toString(i)});
                    database.setTransactionSuccessful();
                    database.endTransaction();
                    RecordStore recordStore = getRecordStore(j);
                    byte[] record = getRecord(j, i);
                    contentValues.clear();
                    int size = recordStore.getSize() + (-record.length) + bArr.length;
                    int version = recordStore.getVersion() + 1;
                    contentValues.put(COLUMNNAME_RECORDSTORE_SIZE, new Integer(size));
                    contentValues.put("version", new Integer(version));
                    database.update(TABLENAME_RECORDSTORE, contentValues, "recordstore_pk= ?", new String[]{Long.toString(j)});
                } catch (Exception e) {
                    throw new RecordStoreException(e.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
