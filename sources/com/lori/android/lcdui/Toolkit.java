package com.lori.android.lcdui;

import android.os.Handler;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public interface Toolkit {
    Handler getHandler();

    int getResourceId(String str);

    int getScreenHeight();

    int getScreenWidth();

    View inflate(int i);

    void invokeAndWait(Runnable runnable);

    void sendBackKeyDown();

    void setDefualTypeface(TextView textView);
}
