package com.huawei.openalliance.ad.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class v {
    private Handler Code;

    public v(Handler handler) {
        this.Code = handler;
    }

    public void Code(Runnable runnable) {
        Code(runnable, null, 0L);
    }

    public void Code(Runnable runnable, long j) {
        Code(runnable, null, j);
    }

    public void Code(Runnable runnable, String str) {
        Code(runnable, str, 0L);
    }

    public void Code(Runnable runnable, String str, long j) {
        if (this.Code == null || runnable == null) {
            return;
        }
        if (j < 0) {
            j = 0;
        }
        bh bhVar = new bh(runnable);
        if (j == 0 && Code()) {
            bhVar.run();
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis() + j;
        try {
            Message obtain = Message.obtain(this.Code, bhVar);
            obtain.setAsynchronous(true);
            obtain.obj = str;
            this.Code.sendMessageAtTime(obtain, uptimeMillis);
        } catch (Throwable unused) {
            this.Code.postAtTime(bhVar, str, uptimeMillis);
        }
    }

    public void Code(String str) {
        Handler handler = this.Code;
        if (handler == null || str == null) {
            return;
        }
        handler.removeCallbacksAndMessages(str);
    }

    private boolean Code() {
        Looper looper;
        Handler handler = this.Code;
        if (handler == null || (looper = handler.getLooper()) == null) {
            return false;
        }
        return Thread.currentThread() == looper.getThread();
    }
}
