package com.kwad.sdk.api.loader;

import android.content.Context;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class f implements Thread.UncaughtExceptionHandler {
    private static f aHm;
    private Thread.UncaughtExceptionHandler aHn;
    private int aHo;
    private long aHq;
    private Context mContext;
    private boolean DEBUG = false;
    private final AtomicBoolean aHp = new AtomicBoolean();

    private f(Context context) {
        this.mContext = context;
    }

    public static f bm(Context context) {
        if (aHm == null) {
            synchronized (f.class) {
                try {
                    if (aHm == null) {
                        aHm = new f(context);
                    }
                } finally {
                }
            }
        }
        return aHm;
    }

    public final void cancel() {
        this.aHp.set(true);
    }

    public final void de(int i) {
        this.aHq = System.currentTimeMillis();
        this.aHo = i;
    }

    public final void setDefaultUncaughtExceptionHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        if (uncaughtExceptionHandler != this) {
            this.aHn = uncaughtExceptionHandler;
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            if (this.DEBUG) {
                StringBuilder sb = new StringBuilder("AutoRevertHandler uncaughtException, mStartCheckTime:");
                sb.append(this.aHq);
                sb.append(",mMaxDuration:");
                sb.append(this.aHo);
                sb.append(",mIsCancel:");
                sb.append(this.aHp.get());
            }
            if (!this.aHp.get() && this.aHq > 0 && System.currentTimeMillis() - this.aHq <= this.aHo) {
                Boolean bool = (Boolean) com.kwad.sdk.api.c.g("filterStack", th);
                boolean booleanValue = bool != null ? bool.booleanValue() : true;
                Context context = this.mContext;
                if (context != null && booleanValue) {
                    b.a(context, i.aHu, true);
                }
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.aHn;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        } catch (Throwable th2) {
            try {
                th2.printStackTrace();
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.aHn;
                if (uncaughtExceptionHandler2 != null) {
                    uncaughtExceptionHandler2.uncaughtException(thread, th);
                }
            } catch (Throwable th3) {
                if (this.aHn != null) {
                    this.aHn.uncaughtException(thread, th);
                }
                throw th3;
            }
        }
    }
}
