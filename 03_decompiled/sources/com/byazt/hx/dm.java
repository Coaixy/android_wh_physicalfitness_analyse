package com.byazt.hx;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.byazt.mg.JumpUnknownSourceActivity;
import com.byazt.yah.st;
import com.byazt.yon.DownloadInfo;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.igexin.push.config.c;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.ref.SoftReference;
import java.util.ArrayDeque;
import java.util.Queue;

@com.byazt.od.st(st = {0, 1, 108, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {
    public SoftReference<JumpUnknownSourceActivity> eb;
    public boolean ix;
    public long k;
    public long l;
    public Runnable mi;
    public Handler re;
    public final Queue<Integer> st;

    @com.byazt.od.st(st = {0, 1, 108, 109})
    public static class st {
        public static final dm st = new dm();
    }

    private dm() {
        this.st = new ArrayDeque();
        this.ix = false;
        this.re = new Handler(Looper.getMainLooper());
        this.mi = new Runnable() { // from class: com.byazt.hx.dm.1
            @Override // java.lang.Runnable
            public void run() {
                dm.this.l();
            }
        };
        com.byazt.yah.st.st().st(new st.InterfaceC0315st() { // from class: com.byazt.hx.dm.2
            @Override // com.byazt.yah.st.InterfaceC0315st
            public void ix() {
                boolean hasCallbacks;
                if (dm.this.st.isEmpty()) {
                    return;
                }
                long st2 = com.byazt.ytr.st.l().st("install_on_resume_install_interval", c.l);
                long currentTimeMillis = System.currentTimeMillis() - dm.this.k;
                if (currentTimeMillis >= st2) {
                    dm.this.k = System.currentTimeMillis();
                    dm.this.l();
                } else {
                    hasCallbacks = dm.this.re.hasCallbacks(dm.this.mi);
                    if (hasCallbacks) {
                        return;
                    }
                    dm.this.re.postDelayed(dm.this.mi, st2 - currentTimeMillis);
                }
            }

            @Override // com.byazt.yah.st.InterfaceC0315st
            public void l() {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int ix(Context context, int i, boolean z) {
        int ix = l.ix(context, i, z);
        if (ix == 1) {
            this.ix = true;
        }
        this.l = System.currentTimeMillis();
        return ix;
    }

    private boolean k() {
        return System.currentTimeMillis() - this.l < 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        final Integer poll;
        if (Build.VERSION.SDK_INT < 29 || com.byazt.yah.st.st().ix()) {
            synchronized (this.st) {
                poll = this.st.poll();
            }
            this.re.removeCallbacks(this.mi);
            if (poll == null) {
                this.ix = false;
                return;
            }
            final Context zw = com.byazt.juy.l.zw();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                this.re.post(new Runnable() { // from class: com.byazt.hx.dm.3
                    @Override // java.lang.Runnable
                    public void run() {
                        dm.this.ix(zw, poll.intValue(), false);
                    }
                });
            } else {
                ix(zw, poll.intValue(), false);
            }
            this.re.postDelayed(this.mi, SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US);
        }
    }

    public void st(DownloadInfo downloadInfo, String str) {
        if (downloadInfo == null || TextUtils.isEmpty(str)) {
            return;
        }
        l();
    }

    public JumpUnknownSourceActivity ix() {
        SoftReference<JumpUnknownSourceActivity> softReference = this.eb;
        JumpUnknownSourceActivity jumpUnknownSourceActivity = softReference == null ? null : softReference.get();
        this.eb = null;
        return jumpUnknownSourceActivity;
    }

    public static dm st() {
        return st.st;
    }

    public int st(final Context context, final int i, final boolean z) {
        if (z) {
            return ix(context, i, z);
        }
        if (k()) {
            this.re.postDelayed(new Runnable() { // from class: com.byazt.hx.dm.4
                @Override // java.lang.Runnable
                public void run() {
                    dm.this.st(context, i, z);
                }
            }, 1000L);
            return 1;
        }
        if (com.byazt.yah.st.st().ix()) {
            com.byazt.vej.st.l("leaves", "on Foreground");
            return ix(context, i, z);
        }
        if (ix.st()) {
            return 1;
        }
        boolean z2 = Build.VERSION.SDK_INT < 29;
        if (this.st.isEmpty() && !this.ix && z2) {
            return ix(context, i, z);
        }
        int st2 = com.byazt.ytr.st.l().st("install_queue_size", 3);
        synchronized (this.st) {
            while (this.st.size() > st2) {
                try {
                    this.st.poll();
                } finally {
                }
            }
        }
        if (z2) {
            this.re.removeCallbacks(this.mi);
            this.re.postDelayed(this.mi, com.byazt.ytr.st.st(i).st("install_queue_timeout", SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US));
        }
        synchronized (this.st) {
            try {
                if (!this.st.contains(Integer.valueOf(i))) {
                    this.st.offer(Integer.valueOf(i));
                }
            } finally {
            }
        }
        return 1;
    }

    public void st(JumpUnknownSourceActivity jumpUnknownSourceActivity) {
        this.eb = new SoftReference<>(jumpUnknownSourceActivity);
    }
}
