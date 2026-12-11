package com.hz.main;

import com.hz.actor.Player;
import com.hz.common.Tool;
import com.hz.core.Notice;
import com.hz.net.HttpConnector;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.rms.RecordStore;

/* JADX INFO: loaded from: classes2.dex */
public class GameStore {
    public static final int GUIDE_CARD_SCREENSHOT = 4;
    public static final int GUIDE_INTO_CITY = 1;
    public static final int GUIDE_PLAYER = 2;
    public static String RECORD_STORE = "sjol";
    private static final byte REC_SYSTEM = 0;
    private static int gameSetting = 0;
    private static int guideSetting = 0;
    public static boolean isFirstInstance = false;
    public static String newGameIP = "";

    public static void setGuideSetting(boolean z, int i) {
        guideSetting = Tool.setBit(z, i, guideSetting);
    }

    public static boolean isGuideSetting(int i) {
        return Tool.isBit(i, guideSetting);
    }

    public static int getGameSetting() {
        return gameSetting;
    }

    public static void setGameSetting(int i) {
        gameSetting = i;
    }

    public static boolean isGameSetting(int i) {
        return Tool.isBit(i, gameSetting);
    }

    public static void saveSetting() {
        Player player = GameWorld.myPlayer;
        if (player == null) {
            return;
        }
        gameSetting = player.getSetting();
        saveSystem();
    }

    public static int getLoginSetting() {
        int i = 0;
        for (int i2 = 18; i2 <= 30; i2++) {
            int i3 = 1 << i2;
            if (Tool.isBit(i3, gameSetting)) {
                i |= i3;
            }
        }
        return i;
    }

    public static void readSystem() {
        DataInputStream dataInputStream;
        ByteArrayInputStream byteArrayInputStream = null;
        try {
            byte[] bArrLoadRecord = loadRecord(RECORD_STORE, 0);
            if (bArrLoadRecord != null) {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrLoadRecord);
                try {
                    dataInputStream = new DataInputStream(byteArrayInputStream2);
                    try {
                        GameWorld.username = dataInputStream.readUTF();
                        GameWorld.isSave = dataInputStream.readBoolean();
                        GameWorld.isAgree = dataInputStream.readBoolean();
                        GameWorld.password = dataInputStream.readUTF();
                        GameWorld.tempUsername = GameWorld.username;
                        GameWorld.tempPassword = GameWorld.password;
                        ServerInfo.loadRMS(dataInputStream);
                        HttpConnector.proxy = dataInputStream.readBoolean();
                        GameWorld.lastPlayerID = dataInputStream.readInt();
                        gameSetting = dataInputStream.readInt();
                        guideSetting = dataInputStream.readInt();
                        newGameIP = dataInputStream.readUTF();
                        isFirstInstance = dataInputStream.readBoolean();
                        Notice.isCloseNotice = dataInputStream.readBoolean();
                        Notice.saveTime = dataInputStream.readLong();
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    dataInputStream = null;
                }
                byteArrayInputStream = byteArrayInputStream2;
            } else {
                dataInputStream = null;
            }
        } catch (Exception unused3) {
        }
        Tool.safeCloseInputStream(dataInputStream);
        Tool.safeCloseInputStream(byteArrayInputStream);
    }

    public static void saveSystem() {
        DataOutputStream dataOutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    dataOutputStream.writeUTF(GameWorld.username.trim());
                    dataOutputStream.writeBoolean(GameWorld.isSave);
                    dataOutputStream.writeBoolean(GameWorld.isAgree);
                    if (GameWorld.isSave) {
                        dataOutputStream.writeUTF(GameWorld.password.trim());
                    } else {
                        dataOutputStream.writeUTF("");
                    }
                    ServerInfo.saveRMS(dataOutputStream);
                    dataOutputStream.writeBoolean(HttpConnector.proxy);
                    dataOutputStream.writeInt(GameWorld.lastPlayerID);
                    dataOutputStream.writeInt(gameSetting);
                    dataOutputStream.writeInt(guideSetting);
                    dataOutputStream.writeUTF(newGameIP);
                    dataOutputStream.writeBoolean(isFirstInstance);
                    dataOutputStream.writeBoolean(Notice.isCloseNotice);
                    dataOutputStream.writeLong(Notice.saveTime);
                    saveRecord(RECORD_STORE, 0, byteArrayOutputStream.toByteArray());
                } catch (Exception unused) {
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    byteArrayOutputStream = byteArrayOutputStream2;
                }
            } catch (Exception unused2) {
                dataOutputStream = null;
            }
        } catch (Exception unused3) {
            dataOutputStream = null;
        }
        Tool.safeCloseOutputStream(dataOutputStream);
        Tool.safeCloseOutputStream(byteArrayOutputStream);
    }

    public static byte[] loadRecord(String str, int i) throws Throwable {
        RecordStore recordStoreOpenRecordStore;
        RecordStore recordStore = null;
        try {
            recordStoreOpenRecordStore = RecordStore.openRecordStore(str, true);
            try {
                int numRecords = recordStoreOpenRecordStore.getNumRecords();
                if (numRecords != 0 && i < numRecords) {
                    byte[] record = recordStoreOpenRecordStore.getRecord(i + 1);
                    safeCloseRecord(recordStoreOpenRecordStore);
                    return record;
                }
                safeCloseRecord(recordStoreOpenRecordStore);
                return null;
            } catch (Exception unused) {
                safeCloseRecord(recordStoreOpenRecordStore);
                return null;
            } catch (Throwable th) {
                th = th;
                recordStore = recordStoreOpenRecordStore;
                safeCloseRecord(recordStore);
                throw th;
            }
        } catch (Exception unused2) {
            recordStoreOpenRecordStore = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void saveRecord(String str, int i, byte[] bArr) {
        RecordStore recordStoreOpenRecordStore;
        RecordStore recordStore = null;
        try {
            recordStoreOpenRecordStore = RecordStore.openRecordStore(str, false);
            try {
                int numRecords = recordStoreOpenRecordStore.getNumRecords();
                if (numRecords <= i) {
                    while (numRecords < i) {
                        recordStoreOpenRecordStore.addRecord(null, 0, 0);
                        numRecords++;
                    }
                    recordStoreOpenRecordStore.addRecord(bArr, 0, bArr.length);
                } else {
                    recordStoreOpenRecordStore.setRecord(i + 1, bArr, 0, bArr.length);
                }
            } catch (Exception unused) {
                recordStore = recordStoreOpenRecordStore;
                recordStoreOpenRecordStore = recordStore;
            }
        } catch (Exception unused2) {
        }
        safeCloseRecord(recordStoreOpenRecordStore);
    }

    private static final void safeCloseRecord(RecordStore recordStore) {
        if (recordStore != null) {
            try {
                recordStore.closeRecordStore();
            } catch (Exception unused) {
            }
        }
    }
}
