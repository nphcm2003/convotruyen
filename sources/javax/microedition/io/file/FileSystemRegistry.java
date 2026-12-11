package javax.microedition.io.file;

import java.io.File;
import java.util.Enumeration;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class FileSystemRegistry {
    public static boolean addFileSystemListener(FileSystemListener fileSystemListener) {
        return false;
    }

    public static boolean removeFileSystemListener(FileSystemListener fileSystemListener) {
        return false;
    }

    public static Enumeration listRoots() {
        try {
            File[] fileArrListRoots = File.listRoots();
            if (fileArrListRoots == null) {
                return null;
            }
            Vector vector = new Vector();
            for (File file : fileArrListRoots) {
                String path = file.getPath();
                if (path != null) {
                    vector.addElement(path.trim());
                }
            }
            return vector.elements();
        } catch (SecurityException e) {
            e.printStackTrace();
            return null;
        }
    }
}
