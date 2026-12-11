package javax.microedition.media;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class Manager {
    public static final String TONE_DEVICE_LOCATOR = "tone_device";

    public static Player createPlayer(InputStream inputStream, String str) throws IOException, MediaException {
        return null;
    }

    public static void playTone(int i, int i2, int i3) throws MediaException {
    }

    public static Player createPlayer(String str) throws IOException, MediaException {
        if (TONE_DEVICE_LOCATOR.equals(str)) {
            return new TonePlayer();
        }
        return null;
    }

    public static String[] getSupportedContentTypes(String str) {
        return new String[0];
    }

    public String[] getSupportedProtocols(String str) {
        return new String[0];
    }
}
