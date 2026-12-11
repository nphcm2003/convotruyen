package com.hz.core;

import com.hz.common.Tool;
import com.hz.main.MsgHandler;
import com.hz.net.Message;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;
import javax.microedition.io.Connector;
import javax.microedition.io.file.FileConnection;
import javax.microedition.io.file.FileSystemRegistry;

/* JADX INFO: loaded from: classes2.dex */
public class AniResourceSave {
    public static final String ANIRESOURCESAVE_ANI_PATH = "sjolani/";
    public static boolean isHasGetNewAniResource = false;
    public static boolean isJavaSupport = false;
    public static String strAniFilePath = "";

    public static void doCheckHasFold(boolean z) throws Throwable {
        String str = (String) FileSystemRegistry.listRoots().nextElement();
        if (Tool.isNullText(str)) {
            return;
        }
        String str2 = "file:///" + str + ANIRESOURCESAVE_ANI_PATH;
        FileConnection fileConnection = null;
        try {
            try {
                FileConnection fileConnection2 = (FileConnection) Connector.open(str2, 3);
                if (z) {
                    try {
                        if (fileConnection2.exists()) {
                            doDelDirFiles(str2);
                        }
                    } catch (IOException unused) {
                        fileConnection = fileConnection2;
                        if (fileConnection == null || !fileConnection.isOpen()) {
                            return;
                        } else {
                            fileConnection.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileConnection = fileConnection2;
                        if (fileConnection != null && fileConnection.isOpen()) {
                            try {
                                fileConnection.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                }
                if (!fileConnection2.exists()) {
                    fileConnection2.mkdir();
                }
                strAniFilePath = str2;
                fileConnection2.close();
                if (fileConnection2 == null || !fileConnection2.isOpen()) {
                    return;
                }
                fileConnection2.close();
            } catch (IOException unused3) {
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException unused4) {
        }
    }

    public static void doGetNewAniResource() {
        Message receiveMsg;
        Message receiveMsg2;
        if (isHasGetNewAniResource) {
            return;
        }
        strAniFilePath = com.lori.common.Tool.doCheckHasFold(false);
        int iDoGetAniResourceVersion = doGetAniResourceVersion(null, "version.txt");
        Message message = new Message(10535);
        message.putInt(iDoGetAniResourceVersion);
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            byte b = receiveMsg.getByte();
            Vector vector = new Vector();
            for (int i = 0; i < b; i++) {
                vector.addElement(new Integer(receiveMsg.getInt()));
            }
            for (int i2 = 0; i2 < vector.size(); i2++) {
                Object objElementAt = vector.elementAt(i2);
                if (objElementAt != null) {
                    int iIntValue = ((Integer) objElementAt).intValue();
                    Message message2 = new Message(10534);
                    message2.putInt(iDoGetAniResourceVersion);
                    message2.putInt(iIntValue);
                    if (!MsgHandler.waitForRequest(message2) || (receiveMsg2 = MsgHandler.getReceiveMsg()) == null) {
                        return;
                    }
                    if (receiveMsg2.getBoolean()) {
                        if (i2 == 0) {
                            strAniFilePath = com.lori.common.Tool.doCheckHasFold(true);
                        }
                        short s = receiveMsg2.getShort();
                        for (int i3 = 0; i3 < s; i3++) {
                            String string = receiveMsg2.getString();
                            com.lori.common.Tool.doSavedataFile(strAniFilePath + string, receiveMsg2.getBytes());
                        }
                    }
                }
            }
            isHasGetNewAniResource = true;
        }
    }

    public static void doSetFileData(FileConnection fileConnection, String str, byte[] bArr) {
        Tool.isNullText(str);
    }

    public static int doGetAniResourceVersion(FileConnection fileConnection, String str) {
        byte[] bArrDoGetDataFromFile;
        if (Tool.isNullText(str) || (bArrDoGetDataFromFile = com.lori.common.Tool.doGetDataFromFile(strAniFilePath, str)) == null) {
            return 0;
        }
        String str2 = new String(bArrDoGetDataFromFile, 0, bArrDoGetDataFromFile.length);
        String strSubstring = str2.substring(0, str2.indexOf(","));
        if (Tool.isNullText(strSubstring)) {
            return 0;
        }
        return Integer.parseInt(strSubstring);
    }

    public static byte[] doGetAniResourceFromBytes(String str) {
        if (Tool.isNullText(strAniFilePath) || Tool.isNullText(str)) {
            if (!Tool.isNullText(strAniFilePath)) {
                Tool.debug("AniResourceSave.doGetAniResourceFromBytes() strAniFilePath=" + strAniFilePath);
            }
            if (Tool.isNullText(str)) {
                return null;
            }
            Tool.debug("AniResourceSave.doGetAniResourceFromBytes() fileName=" + str);
            return null;
        }
        return com.lori.common.Tool.doGetDataFromFile(strAniFilePath, str);
    }

    public static void doDelDirFiles(String str) throws Throwable {
        if (Tool.isNullText(str)) {
            return;
        }
        FileConnection fileConnection = null;
        try {
            try {
                FileConnection fileConnection2 = (FileConnection) Connector.open(str, 3);
                try {
                    if (fileConnection2.exists()) {
                        if (!fileConnection2.canWrite()) {
                            fileConnection2.setReadable(true);
                        }
                        if (fileConnection2.isDirectory()) {
                            Enumeration list = fileConnection2.list();
                            while (list.hasMoreElements()) {
                                doDelDirFiles(str + list.nextElement());
                            }
                        } else {
                            fileConnection2.delete();
                        }
                    }
                    fileConnection2.close();
                    if (fileConnection2 == null || !fileConnection2.isOpen()) {
                        return;
                    }
                    fileConnection2.close();
                } catch (IOException unused) {
                    fileConnection = fileConnection2;
                    if (fileConnection == null || !fileConnection.isOpen()) {
                    } else {
                        fileConnection.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    fileConnection = fileConnection2;
                    if (fileConnection != null && fileConnection.isOpen()) {
                        try {
                            fileConnection.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused3) {
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException unused4) {
        }
    }
}
