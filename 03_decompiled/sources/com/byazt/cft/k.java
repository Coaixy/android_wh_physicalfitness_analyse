package com.byazt.cft;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.cm.ix;
import com.byazt.hd.ax;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.msdk.api.activity.TTTransparentActivity;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import com.xiaomi.onetrack.g.b;
import java.lang.ref.SoftReference;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@com.byazt.od.st(st = {0, 1, 37, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class k extends m {
    public int c;
    public com.byazt.esl.l dw;
    public boolean e;
    public SoftReference<Activity> g;
    public Object gi;
    public int i;
    public volatile boolean ix;
    public Handler jf;
    public int p;
    public SoftReference<Activity> q;
    public String qj;
    public boolean st;
    public int x;
    public final Application.ActivityLifecycleCallbacks z;

    @com.byazt.od.st(st = {0, 1, 37, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public static class st implements Runnable {
        public final int ix;
        public final Handler l;
        public Toast st;

        @Override // java.lang.Runnable
        public void run() {
            if (this.ix <= 0) {
                this.st.cancel();
                return;
            }
            this.st.cancel();
            Toast makeText = Toast.makeText(com.byazt.cm.ix.getContext(), this.ix + "秒后播放下一个广告", 0);
            this.st = makeText;
            makeText.show();
            Handler handler = this.l;
            handler.postDelayed(new st(this.st, this.ix - 1, handler), 1000L);
        }

        private st(Toast toast, int i, Handler handler) {
            this.st = toast;
            this.ix = i;
            this.l = handler;
        }
    }

    public k(Context context) {
        super(context);
        this.st = false;
        this.e = true;
        this.ix = false;
        this.q = new SoftReference<>(null);
        this.g = new SoftReference<>(null);
        this.i = 0;
        this.p = 2;
        this.x = 0;
        this.c = b.b;
        this.z = new Application.ActivityLifecycleCallbacks() { // from class: com.byazt.cft.k.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(@NonNull @ForbidWrapParam Activity activity, @Nullable Bundle bundle) {
                com.byazt.orw.ix.ix("TTMediationSDK", "--==--- onActivityCreated: activity: ".concat(String.valueOf(activity)));
                Activity activity2 = (Activity) k.this.g.get();
                if (activity2 == null) {
                    com.byazt.orw.ix.ix("TTMediationSDK", "--==--- onActivityCreated: start transparent activity");
                    if (activity instanceof TTTransparentActivity) {
                        k.this.g = new SoftReference(activity);
                        com.byazt.orw.ix.ix("TTMediationSDK", "--==--- onActivityCreated: start transparent activity, callSuperShowAd");
                        k kVar = k.this;
                        kVar.ix(kVar.dw, activity, k.this.gi, k.this.qj);
                        com.byazt.orw.ix.ix("TTMediationSDK", "--==--- onActivityCreated: end");
                        return;
                    }
                    return;
                }
                com.byazt.orw.ix.ix("TTMediationSDK", "--==--- onActivityCreated again, showingActivity: ".concat(String.valueOf(activity2)));
                String name = activity.getClass().getName();
                if ((activity2 instanceof TTTransparentActivity) && com.byazt.ylr.st.ix(name)) {
                    com.byazt.orw.ix.ix("TTMediationSDK", "--==--- onActivityCreated again, is adn ad activity: ".concat(String.valueOf(activity)));
                    activity2.finish();
                    k.this.g = new SoftReference(activity);
                } else {
                    com.byazt.orw.ix.ix("TTMediationSDK", "--==--- onActivityCreated again, is not adn ad activity");
                }
                com.byazt.orw.ix.ix("TTMediationSDK", "--==--- onActivityCreated: end 2");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(@NonNull @ForbidWrapParam Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(@NonNull @ForbidWrapParam Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(@NonNull @ForbidWrapParam Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(@NonNull @ForbidWrapParam Activity activity, @NonNull Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(@NonNull @ForbidWrapParam Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(@NonNull @ForbidWrapParam Activity activity) {
            }
        };
    }

    private int re() {
        CopyOnWriteArrayList<com.byazt.esl.l> copyOnWriteArrayList;
        CopyOnWriteArrayList<com.byazt.esl.l> copyOnWriteArrayList2;
        CopyOnWriteArrayList<com.byazt.esl.l> copyOnWriteArrayList3;
        boolean z;
        com.byazt.qjd.ix ixVar = this.l;
        List<com.byazt.np.m> list = null;
        if (ixVar != null) {
            copyOnWriteArrayList = ixVar.mi();
            copyOnWriteArrayList2 = this.l.m();
            copyOnWriteArrayList3 = this.l.dm();
        } else {
            copyOnWriteArrayList = null;
            copyOnWriteArrayList2 = null;
            copyOnWriteArrayList3 = null;
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            z = false;
        } else {
            z = false;
            for (com.byazt.esl.l lVar : copyOnWriteArrayList) {
                if (lVar != null && lVar.vr(this.eb) && !lVar.ja()) {
                    if (!k(lVar) && !com.byazt.ylr.st.st(lVar.px(), lVar.h(), lVar.tp())) {
                        return 0;
                    }
                    z = true;
                }
            }
        }
        if (copyOnWriteArrayList3 != null && copyOnWriteArrayList3.size() > 0) {
            for (com.byazt.esl.l lVar2 : copyOnWriteArrayList3) {
                if (lVar2 != null && lVar2.vr(this.eb) && !lVar2.ja()) {
                    if (!k(lVar2) && !com.byazt.ylr.st.st(lVar2.px(), lVar2.h(), lVar2.tp())) {
                        return 0;
                    }
                    z = true;
                }
            }
        }
        if (copyOnWriteArrayList2 != null && copyOnWriteArrayList2.size() > 0) {
            for (com.byazt.esl.l lVar3 : copyOnWriteArrayList2) {
                if (lVar3 != null && lVar3.vr(this.eb) && !lVar3.ja()) {
                    if (!k(lVar3) && !com.byazt.ylr.st.st(lVar3.px(), lVar3.h(), lVar3.tp())) {
                        return 0;
                    }
                    z = true;
                }
            }
        }
        try {
            list = ix();
        } catch (Throwable th) {
            ax.st(th);
        }
        if (list != null && list.size() > 0) {
            for (com.byazt.np.m mVar : list) {
                String f = mVar.f();
                if (mVar.g() && com.byazt.jkx.st.st().k(this.eb, f, q()) && com.byazt.jkx.st.st().st(f, this.re, false) == 3) {
                    if (!st(mVar) && !com.byazt.ylr.st.st(mVar.ek(), mVar.t(), mVar.re())) {
                        return 0;
                    }
                    z = true;
                }
            }
        }
        return z ? 1 : 2;
    }

    public final void i() {
        if (l()) {
            this.e = true;
            this.i++;
            final Activity activity = this.q.get();
            final Activity activity2 = this.g.get();
            final com.byazt.esl.l lVar = this.dw;
            if (!st(activity2, activity, lVar)) {
                eb();
                return;
            }
            Handler handler = this.jf;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                st(this.jf, activity2);
                this.jf.postDelayed(new Runnable() { // from class: com.byazt.cft.k.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!k.this.st(activity2)) {
                            k.this.eb();
                            return;
                        }
                        com.byazt.orw.ix.ix("TTMediationSDK", "--==--- 插全屏轮播 开始，先showingActivity finish");
                        k.this.e = false;
                        activity2.finish();
                        lVar.f();
                        k.this.g = new SoftReference(null);
                        com.byazt.orw.ix.ix("TTMediationSDK", "--==--- 插全屏轮播开始 showingActivity finish end");
                        k.this.st = true;
                        k kVar = k.this;
                        kVar.st(activity, kVar.gi, k.this.qj);
                    }
                }, this.c);
            }
        }
    }

    @Override // com.byazt.cft.m
    public boolean jf() {
        return this.st;
    }

    public final void p() {
        if (l()) {
            if (!this.e) {
                com.byazt.orw.ix.ix("TTMediationSDK", "--==--- 调用finish触发了close回调");
                return;
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "--==--- 用户关闭了广告，停止轮播");
            Activity activity = this.g.get();
            if (activity instanceof TTTransparentActivity) {
                com.byazt.orw.ix.ix("TTMediationSDK", "--==--- 用户关闭了广告，finish showingActivity");
                activity.finish();
                this.g = new SoftReference<>(null);
            }
            eb();
        }
    }

    public void st(Activity activity, Object obj, String str) {
    }

    public final void x() {
        if (l()) {
            com.byazt.orw.ix.ix("TTMediationSDK", "--==--- 用户点击了广告，停止轮播");
            eb();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eb() {
        Handler handler = this.jf;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        Application st2 = ix.st.st();
        if (st2 != null) {
            st2.unregisterActivityLifecycleCallbacks(this.z);
        }
    }

    private void k() {
        if (this.ix) {
            return;
        }
        Application st2 = ix.st.st();
        if (st2 == null) {
            com.byazt.orw.ix.ix("TTMediationSDK", "--==--- app is null, 插全屏轮播直接return");
            return;
        }
        st2.unregisterActivityLifecycleCallbacks(this.z);
        st2.registerActivityLifecycleCallbacks(this.z);
        this.ix = true;
    }

    private boolean l() {
        return this.x != 0;
    }

    public void ix(com.byazt.wf.ix ixVar) {
        st(ixVar);
        com.byazt.np.ix ixVar2 = this.mi;
        if (ixVar2 != null) {
            this.x = ixVar2.ek();
            if (!l()) {
                com.byazt.orw.ix.ix("TTMediationSDK", "--==--- inter full refresh is not enabled");
                return;
            }
            this.p = this.mi.e();
            com.byazt.np.ix ixVar3 = this.mi;
            int m = ixVar3.m(ixVar3.by());
            this.c = m;
            if (m <= 0) {
                this.c = b.b;
            }
            this.jf = new Handler(Looper.getMainLooper());
        }
    }

    @Override // com.byazt.cft.m
    public void st(com.byazt.esl.l lVar, Activity activity, Object obj, String str) {
        if (l()) {
            k();
            this.q = new SoftReference<>(activity);
            this.dw = lVar;
            this.k = lVar;
            this.gi = obj;
            this.qj = str;
            Intent intent = new Intent(com.byazt.cm.ix.getContext(), (Class<?>) TTTransparentActivity.class);
            intent.addFlags(268435456);
            com.byazt.cm.ix.getContext().startActivity(intent);
            return;
        }
        super.st(lVar, activity, obj, str);
    }

    private boolean k(com.byazt.esl.l lVar) {
        return lVar.hp() && lVar.x() != 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(com.byazt.esl.l lVar, Activity activity, Object obj, String str) {
        super.st(lVar, activity, obj, str);
    }

    private void st(final Handler handler, final Activity activity) {
        int i = this.c - 2000;
        if (i <= 0) {
            return;
        }
        handler.postDelayed(new Runnable() { // from class: com.byazt.cft.k.2
            @Override // java.lang.Runnable
            public void run() {
                if (!k.this.st(activity)) {
                    k.this.eb();
                    return;
                }
                Toast makeText = Toast.makeText(com.byazt.cm.ix.getContext(), "2秒后播放下一个广告", 0);
                makeText.show();
                Handler handler2 = handler;
                handler2.postDelayed(new st(makeText, 1, handler2), 1000L);
            }
        }, i);
    }

    private boolean st(com.byazt.np.m mVar) {
        return mVar.j() && mVar.st() != 1;
    }

    private boolean st(Activity activity, Activity activity2, com.byazt.esl.l lVar) {
        if (this.i >= this.p) {
            com.byazt.orw.ix.ix("TTMediationSDK", "--==--- 插全屏轮播，轮播次数已达上限: " + this.p);
            return false;
        }
        if (activity2 == null) {
            com.byazt.orw.ix.ix("TTMediationSDK", "--==--- 插全屏轮播 停止轮播 developerActivity为null");
            return false;
        }
        if (lVar == null) {
            com.byazt.orw.ix.ix("TTMediationSDK", "--==--- 插全屏轮播，ttBaseAd为null，不轮播");
            return false;
        }
        if (k(lVar)) {
            com.byazt.orw.ix.ix("TTMediationSDK", "--==--- 插全屏轮播，展示的是自定义adn，则不轮播");
            return false;
        }
        if (!com.byazt.ylr.st.st(lVar.px(), lVar.h(), lVar.tp())) {
            if (activity != null) {
                return true;
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "--==--- 插全屏轮播，showingActivity是null，停止轮播");
            com.byazt.vmi.re.st(this.re, 81010);
            return false;
        }
        com.byazt.orw.ix.ix("TTMediationSDK", "--==--- 插全屏轮播，当前展示的广告不支持轮播: " + lVar.px() + ", adtype: " + lVar.h() + ", subType: " + lVar.tp());
        com.byazt.vmi.re.st(this.re, 81011);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean st(Activity activity) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            com.byazt.orw.ix.ix("TTMediationSDK", "--==--- 插全屏轮播，showingActivity正在finish或已经destroy，停止轮播");
            return false;
        }
        int re = re();
        if (re == 2) {
            com.byazt.orw.ix.ix("TTMediationSDK", "--==--- 插全屏轮播，无任何广告可用，停止轮播");
            com.byazt.vmi.re.st(this.re, 81008);
            return false;
        }
        if (re == 1) {
            com.byazt.orw.ix.ix("TTMediationSDK", "--==--- 插全屏轮播，仅有自定义adn广告可用，停止轮播");
            com.byazt.vmi.re.st(this.re, 81009);
            return false;
        }
        int ix = ix.ix(this.eb);
        if (ix == 0) {
            return true;
        }
        com.byazt.orw.ix.ix("TTMediationSDK", "--==--- 插全屏轮播，命中了展示频控，停止轮播");
        com.byazt.vmi.re.st(this.re, ix);
        return false;
    }
}
