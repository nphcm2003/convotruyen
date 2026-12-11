package javax.microedition.io;

import android.util.Log;
import com.lori.android.io.AndroidSocketConnection;
import com.lori.android.io.AndroidURLConnection;
import com.lori.android.io.file.AndroidFileConnection;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.wireless.messaging.MessageConnectionImpl;

/* JADX INFO: loaded from: classes2.dex */
public class Connector {
    private static final String PROTOCOL_FILE = "file:";
    private static final String PROTOCOL_HTTP = "http:";
    private static final String PROTOCOL_SOCKET = "socket:";
    public static final int READ = 1;
    public static final int READ_WRITE = 3;
    public static final int WRITE = 2;

    public static final Connection open(String str) throws IOException {
        return open(str, 3);
    }

    public static final Connection open(String str, int i) throws IOException {
        Connection androidURLConnection;
        Log.i("", "Connection.open:" + str);
        if (str.startsWith(PROTOCOL_FILE)) {
            androidURLConnection = new AndroidFileConnection(str);
        } else if (str.startsWith(PROTOCOL_SOCKET)) {
            int iLastIndexOf = str.lastIndexOf(58);
            androidURLConnection = new AndroidSocketConnection(str.substring(9, iLastIndexOf), Integer.parseInt(str.substring(iLastIndexOf + 1)));
        } else if (str.startsWith("sms://")) {
            androidURLConnection = new MessageConnectionImpl(str, 0, false);
        } else {
            System.getProperties();
            if (str.startsWith("p")) {
                androidURLConnection = new AndroidURLConnection(str.substring(1));
            } else {
                androidURLConnection = new AndroidURLConnection(str);
            }
        }
        return androidURLConnection;
    }

    public static final Connection open(String str, int i, boolean z) throws IOException {
        return open(str, i);
    }

    public static final DataInputStream openDataInputStream(String str) throws IOException {
        return new DataInputStream(openInputStream(str));
    }

    public static final DataOutputStream openDataOutputStream(String str) throws IOException {
        return new DataOutputStream(openOutputStream(str));
    }

    public static final InputStream openInputStream(String str) throws IOException {
        return ((InputConnection) open(str, 1)).openInputStream();
    }

    public static final OutputStream openOutputStream(String str) throws IOException {
        return ((OutputConnection) open(str, 2)).openOutputStream();
    }
}
