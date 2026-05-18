package com.byazt.juy;

import android.app.Notification;
import android.content.Intent;
import android.os.IBinder;
import com.byazt.juy.CSJDownloadService;
import com.byazt.yon.DownloadTask;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface ek<T extends CSJDownloadService> {
    void ix(DownloadTask downloadTask);

    boolean ix();

    void k();

    void l();

    void l(DownloadTask downloadTask);

    IBinder st(Intent intent);

    void st(int i);

    void st(int i, Notification notification);

    void st(Intent intent, int i, int i2);

    void st(ax axVar);

    void st(WeakReference<T> weakReference);

    void st(boolean z);

    boolean st();

    void startService();
}
