package com.byazt.uf;

import android.os.Handler;
import android.os.HandlerThread;
import com.byazt.hd.ab;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_STALL_COUNTER, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public Handler ix;
    public Handler l;
    public final k<ix> st;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_STALL_COUNTER, 230})
    /* renamed from: com.byazt.uf.st$st, reason: collision with other inner class name */
    public static class C0287st {
        public static final st st = new st();
    }

    public Handler ix() {
        if (this.ix == null) {
            synchronized (st.class) {
                try {
                    if (this.ix == null) {
                        this.ix = st("csj_io_handler");
                    }
                } finally {
                }
            }
        }
        return this.ix;
    }

    public Handler l() {
        if (this.l == null) {
            synchronized (st.class) {
                try {
                    if (this.l == null) {
                        this.l = st("csj_main_handler");
                    }
                } finally {
                }
            }
        }
        return this.l;
    }

    private st() {
        this.st = k.st(2);
    }

    public static st st() {
        return C0287st.st;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final Handler handler, final Handler handler2) {
        if (handler.getLooper().getQueue().isIdle()) {
            handler.removeCallbacksAndMessages(null);
            handler.getLooper().quit();
        } else {
            handler2.postDelayed(new Runnable() { // from class: com.byazt.uf.st.1
                @Override // java.lang.Runnable
                public void run() {
                    st.this.st(handler, handler2);
                }
            }, 1000L);
        }
    }

    private ix ix(ab.st stVar, String str) {
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        return new ix(handlerThread, stVar);
    }

    public ab st(ab.st stVar, final String str) {
        ix st = this.st.st();
        if (st != null) {
            st.st(stVar);
            st.post(new Runnable() { // from class: com.byazt.uf.st.2
                @Override // java.lang.Runnable
                public void run() {
                    Thread.currentThread().setName(str);
                }
            });
            return st;
        }
        return ix(stVar, str);
    }

    public ab st(String str) {
        return st((ab.st) null, str);
    }

    public boolean st(ab abVar) {
        if (!(abVar instanceof ix)) {
            return false;
        }
        ix ixVar = (ix) abVar;
        if (this.st.st((k<ix>) ixVar)) {
            return true;
        }
        ixVar.ix();
        return true;
    }
}
