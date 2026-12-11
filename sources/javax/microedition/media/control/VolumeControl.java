package javax.microedition.media.control;

import javax.microedition.media.Control;

/* JADX INFO: loaded from: classes2.dex */
public interface VolumeControl extends Control {
    int getLevel();

    boolean isMuted();

    void setLevel(int i);

    void setMute(boolean z);
}
