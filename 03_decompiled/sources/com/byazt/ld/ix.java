package com.byazt.ld;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.byazt.hd.ax;
import com.byazt.hd.lg;
import com.byazt.uj.mi;
import com.byazt.uj.re;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 879, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends mi {
    public SoftReference<View> dm;
    public TTDislikeToast eb;
    public com.byazt.su.ix ix;
    public l k;
    public k l;
    public HandlerC0203ix lg;
    public st m;
    public boolean mi;
    public AtomicBoolean re;
    public final Context st;
    public final List<com.byazt.mi.st> v;

    @com.byazt.od.st(st = {0, 1, 879, 293})
    /* renamed from: com.byazt.ld.ix$ix, reason: collision with other inner class name */
    public static class HandlerC0203ix extends Handler {
        public WeakReference<Context> st;

        public HandlerC0203ix(Context context) {
            this.st = new WeakReference<>(context);
        }
    }

    public interface st {
        void ix();

        void st();

        void st(int i, String str, boolean z);
    }

    public ix(Context context, com.byazt.su.ix ixVar, String str, boolean z, final com.byazt.ld.st stVar) {
        this.re = new AtomicBoolean(false);
        this.v = new ArrayList();
        ixVar.ix(str);
        ixVar.st("other");
        this.st = context;
        if (context == null) {
            return;
        }
        if (!(context instanceof Activity)) {
            ax.l("Dislike 初始化必须使用activity,请在TTAdManager.createAdNative(activity)中传入");
            return;
        }
        this.ix = ixVar;
        this.mi = z;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            st(stVar);
        } else {
            lg.ix().post(new Runnable() { // from class: com.byazt.ld.ix.1
                @Override // java.lang.Runnable
                public void run() {
                    ix.this.st(stVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eb() {
        com.byazt.su.ix ixVar = this.ix;
        if (ixVar == null) {
            return;
        }
        final String dm = ixVar.dm();
        if ("slide_banner_ad".equals(dm) || "banner_ad".equals(dm) || "embeded_ad".equals(dm)) {
            if (this.dm.get() != null && this.ix.lg()) {
                this.dm.get().setVisibility(8);
            }
            if (this.lg == null) {
                this.lg = new HandlerC0203ix(this.st);
            }
            this.lg.postDelayed(new Runnable() { // from class: com.byazt.ld.ix.5
                @Override // java.lang.Runnable
                public void run() {
                    ix.this.ix.ix("dislike");
                    if (ix.this.dm == null || ix.this.dm.get() == null || !((View) ix.this.dm.get()).isShown()) {
                        com.byazt.pep.st.st().st(ix.this.st, ix.this.ix, "close_success");
                    } else {
                        com.byazt.pep.st.st().st(ix.this.st, ix.this.ix, "close_fail");
                    }
                    ix.this.ix.ix(dm);
                }
            }, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if ((this.st instanceof Activity) && (!((Activity) r0).isFinishing()) && !this.k.isShowing()) {
            this.k.show();
        }
    }

    @Override // com.byazt.uj.mi
    public void ix() {
        if (this.st instanceof Activity) {
            k kVar = this.l;
            if (kVar != null) {
                kVar.hide();
            }
            l lVar = this.k;
            if (lVar != null) {
                lVar.st();
            }
            TTDislikeToast tTDislikeToast = this.eb;
            if (tTDislikeToast != null) {
                tTDislikeToast.l();
            }
            this.re.set(false);
        }
    }

    @Override // com.byazt.uj.mi
    public boolean l() {
        if (!(this.st instanceof Activity)) {
            return false;
        }
        k kVar = this.l;
        boolean isShowing = kVar != null ? kVar.isShowing() : false;
        l lVar = this.k;
        return lVar != null ? isShowing | lVar.isShowing() : isShowing;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.ld.st stVar) {
        ViewGroup viewGroup;
        k kVar = new k(this.st, this.ix, stVar);
        this.l = kVar;
        kVar.st(new com.byazt.mi.l() { // from class: com.byazt.ld.ix.2
            @Override // com.byazt.mi.l
            public void ix() {
                if (ix.this.m != null) {
                    ix.this.m.st();
                }
            }

            @Override // com.byazt.mi.l
            public void l() {
                ax.k("TTAdDislikeImpl", "onDislikeHide: ");
                try {
                    if (ix.this.m == null || ix.this.l()) {
                        return;
                    }
                    ix.this.m.ix();
                } catch (Throwable th) {
                    ax.l("TTAdDislikeImpl", "dislike callback cancel error: ", th);
                }
            }

            @Override // com.byazt.mi.l
            public void st() {
                ix.this.k();
            }

            @Override // com.byazt.mi.l
            public void st(int i, re reVar) {
                try {
                    if (!ix.this.v.isEmpty()) {
                        String k = ix.this.k != null ? ix.this.k.k() : "";
                        Iterator it = ix.this.v.iterator();
                        while (it.hasNext()) {
                            ((com.byazt.mi.st) it.next()).st(reVar, k, ix.this.k);
                        }
                    }
                    if (!reVar.mi()) {
                        if (ix.this.m != null) {
                            ix.this.m.st(i, reVar.ix(), ix.this.ix != null ? ix.this.ix.lg() : false);
                        }
                        ix.this.re.set(true);
                        if ("99:1".equals(reVar.st())) {
                            return;
                        }
                        if (ix.this.eb != null) {
                            ix.this.eb.st();
                        }
                        ix.this.eb();
                    }
                    ax.k("TTAdDislikeImpl", "onDislikeSelected: " + i + ", " + reVar.ix());
                } catch (Throwable th) {
                    ax.l("TTAdDislikeImpl", "dislike callback selected error: ", th);
                }
            }
        });
        l lVar = new l(this.st, this.ix);
        this.k = lVar;
        lVar.st(new com.byazt.mi.ix() { // from class: com.byazt.ld.ix.3
            @Override // com.byazt.mi.ix
            public void st() {
                try {
                    if (ix.this.re.get()) {
                        return;
                    }
                    ix.this.l.show();
                    if (ix.this.k != null) {
                        String k = ix.this.k.k();
                        if (TextUtils.isEmpty(k)) {
                            return;
                        }
                        ix.this.l.st(k);
                    }
                } catch (Throwable th) {
                    ax.l("TTAdDislikeImpl", "dislike callback selected error: ", th);
                }
            }

            @Override // com.byazt.mi.ix
            public void st(int i, re reVar) {
                try {
                    if (reVar.mi()) {
                        return;
                    }
                    if (ix.this.m != null) {
                        ix.this.m.st(i, reVar.ix(), ix.this.ix != null ? ix.this.ix.lg() : false);
                    }
                    ix.this.re.set(true);
                    if (ix.this.eb != null) {
                        ix.this.eb.st();
                    }
                    ix.this.eb();
                } catch (Throwable th) {
                    ax.l("TTAdDislikeImpl", "comment callback selected error: ", th);
                }
            }
        });
        if ((this.st instanceof Activity) && this.mi) {
            this.eb = new TTDislikeToast(this.st);
            Window window = ((Activity) this.st).getWindow();
            if (window == null || (viewGroup = (ViewGroup) window.getDecorView()) == null) {
                return;
            }
            viewGroup.addView(this.eb);
        }
    }

    @Override // com.byazt.uj.mi
    public void st() {
        TTDislikeToast tTDislikeToast;
        Context context = this.st;
        boolean z = (context instanceof Activity) && !((Activity) context).isFinishing();
        if (this.re.get() && this.mi && (tTDislikeToast = this.eb) != null) {
            tTDislikeToast.ix();
        } else {
            if (!z || l()) {
                return;
            }
            this.l.show();
        }
    }

    public ix(Context context, com.byazt.su.ix ixVar, boolean z, com.byazt.ld.st stVar) {
        this(context, ixVar, null, z, stVar);
    }

    public void st(com.byazt.su.ix ixVar) {
        if ((this.st instanceof Activity) && ixVar != null) {
            this.l.st(ixVar);
            this.k.st(ixVar);
        }
    }

    @Override // com.byazt.uj.mi
    public void st(final com.byazt.pz.st stVar) {
        this.m = new st() { // from class: com.byazt.ld.ix.4
            @Override // com.byazt.ld.ix.st
            public void ix() {
                com.byazt.pz.st stVar2 = stVar;
                if (stVar2 != null) {
                    stVar2.ix();
                }
            }

            @Override // com.byazt.ld.ix.st
            public void st() {
                com.byazt.pz.st stVar2 = stVar;
                if (stVar2 != null) {
                    stVar2.st();
                }
            }

            @Override // com.byazt.ld.ix.st
            public void st(int i, String str, boolean z) {
                com.byazt.pz.st stVar2 = stVar;
                if (stVar2 != null) {
                    stVar2.st(i, str, z);
                }
            }
        };
    }

    public void st(st stVar) {
        this.m = stVar;
    }

    @Override // com.byazt.uj.mi
    public void st(String str) {
        com.byazt.su.ix ixVar = this.ix;
        if (ixVar != null) {
            ixVar.st(str);
        }
    }

    public void st(View view) {
        this.dm = new SoftReference<>(view);
    }

    public void st(com.byazt.mi.st stVar) {
        this.v.add(stVar);
        l lVar = this.k;
        if (lVar != null) {
            lVar.st(stVar);
        }
    }
}
