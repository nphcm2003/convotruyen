package com.lori.android.media;

import android.media.MediaPlayer;
import android.util.Log;
import com.lori.app.PipActivity;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Vector;
import javax.microedition.midlet.MIDlet;

/* JADX INFO: loaded from: classes2.dex */
public class SoundPlayer implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener {
    public static Vector playerMrg = new Vector();
    File file;
    public MediaPlayer mediaPlayer;

    public void notifyVM(String str, int i, int i2) {
    }

    public void setVolume(int i) {
    }

    public SoundPlayer(String str) throws Throwable {
        File file;
        Log.d("--New SoundPlayer", "fileName=" + str);
        if (str.startsWith("/")) {
            file = new File(str);
        } else {
            file = getFile(str);
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.mediaPlayer = mediaPlayer;
            mediaPlayer.setDataSource(fileInputStream.getFD());
            this.mediaPlayer.setAudioStreamType(3);
            this.mediaPlayer.setOnBufferingUpdateListener(this);
            this.mediaPlayer.setOnCompletionListener(this);
            this.mediaPlayer.setOnErrorListener(this);
            this.mediaPlayer.setOnPreparedListener(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void pauseAll() {
        int size = playerMrg.size();
        for (int i = 0; i < size; i++) {
            ((SoundPlayer) playerMrg.elementAt(i)).pause();
        }
    }

    public static void resumeAll() {
        int size = playerMrg.size();
        for (int i = 0; i < size; i++) {
            ((SoundPlayer) playerMrg.elementAt(i)).resume();
        }
    }

    public void close() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            playerMrg.remove(mediaPlayer);
            this.mediaPlayer.release();
            this.mediaPlayer = null;
        }
    }

    public int getCurrentPosition() {
        return this.mediaPlayer.getCurrentPosition();
    }

    public int getDuration() {
        return this.mediaPlayer.getDuration();
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x009b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.io.FileOutputStream, java.io.OutputStream] */
    public File getFile(String str) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2;
        ?? resourceAsStream = "assets";
        File file = new File(PipActivity.baseDir, (String) str);
        if (file.exists()) {
            return file;
        }
        try {
            try {
                resourceAsStream = PipActivity.DEFAULT_ACTIVITY.getClass().getClassLoader().getResourceAsStream("assets" + ((String) str));
                if (resourceAsStream == 0) {
                    if (resourceAsStream != 0) {
                        try {
                            resourceAsStream.close();
                        } catch (Exception unused) {
                        }
                    }
                    return null;
                }
                try {
                    file.createNewFile();
                    str = MIDlet.DEFAULT_ACTIVITY.openFileOutput(str, 0);
                    try {
                        bufferedOutputStream2 = new BufferedOutputStream(str);
                        try {
                            byte[] bArr = new byte[8192];
                            while (true) {
                                int i = resourceAsStream.read(bArr);
                                if (i <= 0) {
                                    try {
                                        break;
                                    } catch (Exception unused2) {
                                    }
                                } else {
                                    bufferedOutputStream2.write(bArr, 0, i);
                                    bufferedOutputStream2.flush();
                                }
                            }
                            bufferedOutputStream2.close();
                            if (str != 0) {
                                try {
                                    str.close();
                                } catch (Exception unused3) {
                                }
                            }
                            if (resourceAsStream != 0) {
                                try {
                                    resourceAsStream.close();
                                } catch (Exception unused4) {
                                }
                            }
                            return file;
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            if (bufferedOutputStream2 != null) {
                                try {
                                    bufferedOutputStream2.close();
                                } catch (Exception unused5) {
                                }
                            }
                            if (str != 0) {
                                try {
                                    str.close();
                                } catch (Exception unused6) {
                                }
                            }
                            if (resourceAsStream != 0) {
                                try {
                                    resourceAsStream.close();
                                } catch (Exception unused7) {
                                }
                            }
                            return null;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        bufferedOutputStream2 = null;
                    } catch (Throwable th) {
                        bufferedOutputStream = null;
                        th = th;
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
                            } catch (Exception unused8) {
                            }
                        }
                        if (str != 0) {
                            try {
                                str.close();
                            } catch (Exception unused9) {
                            }
                        }
                        if (resourceAsStream != 0) {
                            throw th;
                        }
                        try {
                            resourceAsStream.close();
                            throw th;
                        } catch (Exception unused10) {
                            throw th;
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    str = 0;
                    bufferedOutputStream2 = null;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedOutputStream = null;
                    resourceAsStream = resourceAsStream;
                    th = th;
                    str = bufferedOutputStream;
                    if (bufferedOutputStream != null) {
                        bufferedOutputStream.close();
                    }
                    if (str != 0) {
                        str.close();
                    }
                    if (resourceAsStream != 0) {
                        throw th;
                    }
                    resourceAsStream.close();
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                str = 0;
                resourceAsStream = 0;
                bufferedOutputStream2 = null;
            } catch (Throwable th3) {
                th = th3;
                resourceAsStream = 0;
                bufferedOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public boolean isLooping() {
        return this.mediaPlayer.isLooping();
    }

    public boolean isPlaying() {
        return this.mediaPlayer.isPlaying();
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        notifyVM("OnBufferingUpdate", i, 0);
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        notifyVM("OnCompletion", 0, 0);
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        notifyVM("OnError", i, i2);
        return true;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        notifyVM("onPrepared", 0, 0);
    }

    public void pause() {
        this.mediaPlayer.pause();
    }

    public void play(boolean z) throws IllegalStateException, IOException, IllegalArgumentException {
        this.mediaPlayer.setLooping(z);
        this.mediaPlayer.prepare();
        this.mediaPlayer.start();
        playerMrg.add(this);
    }

    public void reset() {
        this.mediaPlayer.reset();
    }

    public void resume() {
        this.mediaPlayer.start();
    }

    public void seekTo(int i) {
        this.mediaPlayer.seekTo(i);
    }

    public void stop() {
        this.mediaPlayer.stop();
    }
}
