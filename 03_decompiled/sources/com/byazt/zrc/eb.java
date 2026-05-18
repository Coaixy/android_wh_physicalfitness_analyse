package com.byazt.zrc;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.byazt.hd.ax;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 52, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class eb implements Handler.Callback {
    public volatile Handler st = new Handler(st.st, this);

    public interface ix {
        long st();
    }

    @com.byazt.od.st(st = {0, 1, 52, 163})
    public static class st {
        public static final Looper st;

        static {
            HandlerThread handlerThread = new HandlerThread("DownloadWatchDog");
            handlerThread.start();
            st = handlerThread.getLooper();
        }
    }

    public static Looper st() {
        return st.st;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        if (message.what != 0) {
            return true;
        }
        try {
            ix ixVar = (ix) message.obj;
            long st2 = ixVar.st();
            if (st2 <= 0) {
                return true;
            }
            st(ixVar, st2);
            return true;
        } catch (Throwable th) {
            ax.st(th);
            return true;
        }
    }

    public void ix() {
        Handler handler = this.st;
        if (handler == null) {
            return;
        }
        this.st = null;
        handler.removeCallbacksAndMessages(null);
    }

    public void st(ix ixVar, long j) {
        Handler handler = this.st;
        if (handler == null) {
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = 0;
        obtain.obj = ixVar;
        handler.sendMessageDelayed(obtain, j);
    }
}
