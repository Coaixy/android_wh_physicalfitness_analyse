package com.zjwh.android_wh_physicalfitness.utils;

import android.content.Context;
import android.os.PowerManager;
import java.lang.reflect.Method;
import java.util.concurrent.ThreadFactory;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class PowerManagerUtil {
    private PowerManager pm = null;
    private PowerManager.WakeLock pmLock = null;
    private long mLastWakupTime = System.currentTimeMillis();
    private long mMinWakupInterval = 300000;
    private InnerThreadFactory mInnerThreadFactory = null;

    public static class Holder {
        public static PowerManagerUtil instance = new PowerManagerUtil();

        private Holder() {
        }
    }

    public class InnerThreadFactory implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable);
        }

        private InnerThreadFactory() {
        }
    }

    private void acquirePowerLock(final Context context, final int levelAndFlags) {
        if (context == null) {
            throw new NullPointerException("when invoke aquirePowerLock ,  context is null which is unacceptable");
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.mLastWakupTime < this.mMinWakupInterval) {
            return;
        }
        this.mLastWakupTime = currentTimeMillis;
        if (this.mInnerThreadFactory == null) {
            this.mInnerThreadFactory = new InnerThreadFactory();
        }
        this.mInnerThreadFactory.newThread(new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.utils.PowerManagerUtil.1
            @Override // java.lang.Runnable
            public void run() {
                if (PowerManagerUtil.this.pm == null) {
                    PowerManagerUtil.this.pm = (PowerManager) context.getSystemService("power");
                }
                if (PowerManagerUtil.this.pmLock != null) {
                    PowerManagerUtil.this.pmLock.release();
                    PowerManagerUtil.this.pmLock = null;
                }
                PowerManagerUtil powerManagerUtil = PowerManagerUtil.this;
                powerManagerUtil.pmLock = powerManagerUtil.pm.newWakeLock(levelAndFlags, ":RunLocationService");
                PowerManagerUtil.this.pmLock.acquire();
                PowerManagerUtil.this.pmLock.release();
            }
        }).start();
    }

    public static PowerManagerUtil getInstance() {
        return Holder.instance;
    }

    public boolean isScreenOn(final Context context) {
        try {
            Method method = PowerManager.class.getMethod("isScreenOn", null);
            if (this.pm == null) {
                this.pm = (PowerManager) context.getSystemService("power");
            }
            return ((Boolean) method.invoke(this.pm, null)).booleanValue();
        } catch (Exception unused) {
            return true;
        }
    }

    public void wakeUpScreen(final Context context) {
        acquirePowerLock(context, 268435462);
    }
}
