package com.byazt.lz;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.ft.re;
import com.byazt.hd.ax;
import com.byazt.hd.lg;
import com.byazt.jw.DynamicRootView;
import com.byazt.qh.eb;
import com.byazt.sr.ThemeStatusBroadcastReceiver;
import com.byazt.ty.dm;
import com.byazt.ty.k;
import com.byazt.ty.mi;
import com.byazt.ty.t;
import com.byazt.ty.v;
import com.byazt.xf.l;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_READ_BLOCK_TIMEOUT, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements k<DynamicRootView>, v {
    public dm eb;
    public com.byazt.pl.dm ix;
    public mi k;
    public Context l;
    public ScheduledFuture<?> mi;
    public t re;
    public DynamicRootView st;
    public AtomicBoolean dm = new AtomicBoolean(false);
    public volatile boolean lg = false;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_READ_BLOCK_TIMEOUT, 230})
    /* renamed from: com.byazt.lz.st$st, reason: collision with other inner class name */
    public class RunnableC0214st implements Runnable {
        public int ix;

        public RunnableC0214st(int i) {
            this.ix = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.ix == 2) {
                st.this.st.st(st.this.ix instanceof com.byazt.pl.mi ? 127 : 117, (String) null);
            }
        }
    }

    public st(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, com.byazt.pl.dm dmVar, t tVar, com.byazt.qf.st stVar) {
        this.l = context;
        DynamicRootView dynamicRootView = new DynamicRootView(context, themeStatusBroadcastReceiver, z, tVar, stVar);
        this.st = dynamicRootView;
        this.ix = dmVar;
        this.re = tVar;
        dynamicRootView.setRenderListener(this);
        this.re = tVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dm() {
        this.re.mi().ix(l());
        JSONObject eb = this.re.eb();
        if (com.byazt.to.ix.st(eb)) {
            this.ix.st(new com.byazt.qf.ix() { // from class: com.byazt.lz.st.3
                @Override // com.byazt.qf.ix
                public void st(final com.byazt.ft.dm dmVar) {
                    st.this.m();
                    st.this.re.mi().l(st.this.l());
                    st.this.st(dmVar);
                    st.this.ix(dmVar);
                    if (st.this.lg) {
                        st.this.l(dmVar);
                    } else {
                        lg.ix().post(new Runnable() { // from class: com.byazt.lz.st.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                st.this.l(dmVar);
                            }
                        });
                    }
                    if (st.this.st == null || dmVar == null) {
                        return;
                    }
                    st.this.st.setBgColor(dmVar.st());
                    st.this.st.setBgMaterialCenterCalcColor(dmVar.ix());
                }
            });
            this.ix.st(this.re);
            return;
        }
        int i = this.ix instanceof com.byazt.pl.mi ? TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED : 113;
        DynamicRootView dynamicRootView = this.st;
        StringBuilder sb = new StringBuilder("data null is ");
        sb.append(eb == null);
        dynamicRootView.st(i, sb.toString());
    }

    private boolean lg() {
        DynamicRootView dynamicRootView = this.st;
        return (dynamicRootView == null || dynamicRootView.getChildCount() == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        try {
            ScheduledFuture<?> scheduledFuture = this.mi;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.mi.cancel(false);
            this.mi = null;
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    public void eb() {
        this.st.ix();
    }

    public void k() {
        this.st.st();
    }

    public DynamicRootView re() {
        return this.st;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(com.byazt.ft.dm dmVar) {
        float f;
        float f2;
        List<com.byazt.ft.dm> v;
        if (dmVar == null) {
            return;
        }
        List<com.byazt.ft.dm> v2 = dmVar.v();
        if (v2 == null || v2.size() <= 0) {
            f = 0.0f;
        } else {
            f = 0.0f;
            for (com.byazt.ft.dm dmVar2 : v2) {
                if (dmVar2.mi() > dmVar.mi() - dmVar2.lg() || (v = dmVar2.v()) == null || v.size() <= 0) {
                    f2 = 0.0f;
                } else {
                    f2 = 0.0f;
                    for (com.byazt.ft.dm dmVar3 : v) {
                        if (dmVar3.m().getType().equals("logo-union")) {
                            f2 = dmVar3.m().re();
                            f = (((-f2) + dmVar.mi()) - dmVar2.mi()) + dmVar2.m().eb().od();
                        }
                    }
                }
                ix(dmVar2);
                if (f2 <= -15.0f) {
                    dmVar2.re(dmVar2.lg() - f2);
                    dmVar2.k(dmVar2.mi() + f2);
                    for (com.byazt.ft.dm dmVar4 : dmVar2.v()) {
                        dmVar4.k(dmVar4.mi() - f2);
                    }
                }
            }
        }
        com.byazt.ft.dm sl = dmVar.sl();
        if (sl == null) {
            return;
        }
        float re = dmVar.re() - sl.re();
        float mi = dmVar.mi() - sl.mi();
        dmVar.l(re);
        dmVar.k(mi);
        if (f > 0.0f) {
            dmVar.k(dmVar.mi() - f);
            dmVar.re(dmVar.lg() + f);
            for (com.byazt.ft.dm dmVar5 : dmVar.v()) {
                dmVar5.k(dmVar5.mi() + f);
            }
        }
    }

    @Override // com.byazt.ty.k
    public int l() {
        return this.ix instanceof com.byazt.pl.mi ? 3 : 2;
    }

    @Override // com.byazt.ty.k
    public void st(mi miVar) {
        this.k = miVar;
        int dm = this.re.dm();
        if (dm < 0) {
            int i = this.ix instanceof com.byazt.pl.mi ? 127 : 117;
            this.st.st(i, "time is " + dm);
            return;
        }
        this.mi = eb.st(new RunnableC0214st(2), dm, TimeUnit.MILLISECONDS);
        if (this.lg) {
            lg.l().postDelayed(new Runnable() { // from class: com.byazt.lz.st.1
                @Override // java.lang.Runnable
                public void run() {
                    st.this.dm();
                }
            }, this.re.sl());
        } else if (Looper.getMainLooper() == Looper.myLooper() && this.re.sl() <= 0) {
            dm();
        } else {
            lg.ix().postDelayed(new Runnable() { // from class: com.byazt.lz.st.2
                @Override // java.lang.Runnable
                public void run() {
                    st.this.dm();
                }
            }, this.re.sl());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(com.byazt.ft.dm dmVar) {
        if (dmVar == null) {
            this.st.st(this.ix instanceof com.byazt.pl.mi ? TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED : 113, "layoutUnit is null");
            return;
        }
        this.re.mi().k(l());
        try {
            this.st.st(dmVar, l());
        } catch (Exception e) {
            int i = this.ix instanceof com.byazt.pl.mi ? 128 : 118;
            this.st.st(i, "exception is " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.ft.dm dmVar) {
        List<com.byazt.ft.dm> v;
        if (dmVar == null || (v = dmVar.v()) == null || v.size() <= 0) {
            return;
        }
        Collections.sort(v, new Comparator<com.byazt.ft.dm>() { // from class: com.byazt.lz.st.4
            @Override // java.util.Comparator
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public int compare(com.byazt.ft.dm dmVar2, com.byazt.ft.dm dmVar3) {
                re eb = dmVar2.m().eb();
                re eb2 = dmVar3.m().eb();
                if (eb == null || eb2 == null) {
                    return 0;
                }
                return eb.id() >= eb2.id() ? 1 : -1;
            }
        });
        for (com.byazt.ft.dm dmVar2 : v) {
            if (dmVar2 != null) {
                st(dmVar2);
            }
        }
    }

    @Override // com.byazt.ty.k
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public DynamicRootView mi() {
        return re();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void st(View view) {
        if (view == 0) {
            return;
        }
        if (view instanceof ViewGroup) {
            int i = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i >= viewGroup.getChildCount()) {
                    break;
                }
                st(viewGroup.getChildAt(i));
                i++;
            }
        }
        if (view instanceof com.byazt.jw.eb) {
            ((com.byazt.jw.eb) view).ix();
        }
    }

    public void ix() {
        st(mi());
    }

    @Override // com.byazt.ty.v
    public void ix(View view, int i, l lVar, int i2) {
        dm dmVar = this.eb;
        if (dmVar != null) {
            dmVar.ix(view, i, lVar, i2);
        }
    }

    public void st(boolean z) {
        this.st.setSoundMute(z);
    }

    public void ix(boolean z) {
        this.lg = z;
    }

    public void st(dm dmVar) {
        this.eb = dmVar;
    }

    @Override // com.byazt.ty.v
    public void st(com.byazt.ty.ax axVar) {
        if (this.dm.get()) {
            return;
        }
        this.dm.set(true);
        if (axVar.l() && lg()) {
            this.st.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.k.st(mi(), axVar);
            return;
        }
        this.k.st(axVar.v(), axVar.m());
    }

    @Override // com.byazt.ty.v
    public void st(View view, int i, l lVar, int i2) {
        dm dmVar = this.eb;
        if (dmVar != null) {
            dmVar.st(view, i, lVar, i2);
        }
    }
}
