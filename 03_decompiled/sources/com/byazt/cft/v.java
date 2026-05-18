package com.byazt.cft;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.jf.RefreshableBannerView;
import com.bykv.vk.component.ttvideo.TTVideoEngine;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 37, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class v {
    public final View.OnAttachStateChangeListener ax;
    public final Handler dm;
    public final Runnable e;
    public re eb;
    public final com.byazt.sx.st ek;
    public final SoftReference<Context> ix;
    public re k;
    public com.byazt.wf.ix l;
    public com.byazt.sx.st lg;
    public com.byazt.sx.k m;
    public final Handler mi;
    public RefreshableBannerView re;
    public int st = 0;
    public SoftReference<Activity> v = new SoftReference<>(null);
    public SoftReference<com.byazt.pz.st> sl = new SoftReference<>(null);
    public SoftReference<Map<String, Object>> t = new SoftReference<>(null);

    @com.byazt.od.st(st = {0, 1, 37, TTVideoEngine.PLAYER_OPTION_OUTPUT_LOG})
    /* renamed from: com.byazt.cft.v$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            v.this.dm.post(new Runnable() { // from class: com.byazt.cft.v.3.1
                @Override // java.lang.Runnable
                public void run() {
                    if (v.this.st == 0 || v.this.eb == null) {
                        return;
                    }
                    View st = v.this.eb.st((Context) v.this.ix.get());
                    if (st != null) {
                        v vVar = v.this;
                        vVar.st(vVar.eb);
                        if (v.this.re != null) {
                            v.this.re.st(st);
                        }
                        v.this.dm.postDelayed(new Runnable() { // from class: com.byazt.cft.v.3.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (v.this.k != null) {
                                    v.this.k.st();
                                }
                                v vVar2 = v.this;
                                vVar2.k = vVar2.eb;
                                v.this.iy();
                            }
                        }, 250L);
                    } else {
                        if (v.this.eb != null) {
                            v.this.eb.st();
                        }
                        v.this.iy();
                    }
                    v.this.ek();
                }
            });
        }
    }

    public v(Context context) {
        View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.byazt.cft.v.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                if (v.this.st == 0) {
                    return;
                }
                v.this.iy();
                v.this.ek();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                v.this.e();
            }
        };
        this.ax = onAttachStateChangeListener;
        this.ek = new com.byazt.sx.st() { // from class: com.byazt.cft.v.2
            @Override // com.byazt.sx.st
            public void f_() {
                v.this.e();
                if (v.this.lg != null) {
                    v.this.lg.f_();
                }
            }

            @Override // com.byazt.sx.st
            public void ix(View view) {
                if (v.this.lg != null) {
                    v.this.lg.ix(view);
                }
            }

            @Override // com.byazt.sx.st
            public void st(View view) {
                if (v.this.lg != null) {
                    v.this.lg.st(view);
                }
            }

            @Override // com.byazt.sx.st
            public void st(com.byazt.rc.st stVar) {
                if (v.this.lg != null) {
                    v.this.lg.st(stVar);
                }
            }
        };
        this.e = new AnonymousClass3();
        this.ix = new SoftReference<>(context);
        this.k = new re(context);
        if (context != null) {
            RefreshableBannerView refreshableBannerView = new RefreshableBannerView(context);
            this.re = refreshableBannerView;
            refreshableBannerView.addOnAttachStateChangeListener(onAttachStateChangeListener);
            this.re.setVisibilityChangeListener(new RefreshableBannerView.st() { // from class: com.byazt.cft.v.4
                @Override // com.byazt.jf.RefreshableBannerView.st
                public void st(boolean z) {
                    if (!z) {
                        v.this.e();
                    } else {
                        if (v.this.st == 0) {
                            return;
                        }
                        v.this.ek();
                    }
                }
            });
        }
        this.mi = new Handler(com.byazt.orw.eb.ix());
        this.dm = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.mi.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ek() {
        this.mi.removeCallbacksAndMessages(null);
        this.mi.postDelayed(this.e, this.st);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void iy() {
        Context context;
        SoftReference<Context> softReference = this.ix;
        if (softReference == null || (context = softReference.get()) == null) {
            return;
        }
        re reVar = new re(context);
        this.eb = reVar;
        reVar.st(this.ek);
        this.eb.st(this.m);
        st(this.l);
        this.eb.st(this.l, (com.byazt.sx.ix) null);
    }

    public com.byazt.uj.k ax() {
        re reVar = this.k;
        if (reVar != null) {
            return reVar.jf();
        }
        return null;
    }

    public com.byazt.rc.l sl() {
        re reVar = this.k;
        if (reVar != null) {
            return reVar.ek();
        }
        return null;
    }

    public int t() {
        re reVar = this.k;
        if (reVar != null) {
            return reVar.iy();
        }
        return -1;
    }

    public List<com.byazt.rc.l> v() {
        re reVar = this.k;
        if (reVar != null) {
            return reVar.sl();
        }
        return null;
    }

    public List<com.byazt.rc.ix> dm() {
        re reVar = this.k;
        return reVar != null ? reVar.m() : new ArrayList();
    }

    @Nullable
    public View eb() {
        re reVar = this.k;
        if (reVar == null) {
            return null;
        }
        View st = reVar.st(this.ix.get());
        re reVar2 = this.k;
        reVar2.st(reVar2.k);
        if (st == null || this.re == null) {
            return null;
        }
        st.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.byazt.cft.v.5
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (view.getVisibility() == 0) {
                    v vVar = v.this;
                    vVar.st(vVar.k);
                    view.removeOnLayoutChangeListener(this);
                }
            }
        });
        this.re.removeAllViews();
        ViewParent parent = st.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            ((ViewGroup) parent).removeView(st);
        }
        this.re.addView(st);
        return this.re;
    }

    public boolean k() {
        re reVar = this.k;
        if (reVar != null) {
            return reVar.l();
        }
        return false;
    }

    public void l() {
        this.dm.removeCallbacksAndMessages(null);
        e();
        RefreshableBannerView refreshableBannerView = this.re;
        if (refreshableBannerView != null) {
            refreshableBannerView.removeOnAttachStateChangeListener(this.ax);
        }
        re reVar = this.k;
        if (reVar != null) {
            reVar.st();
        }
        re reVar2 = this.eb;
        if (reVar2 != null) {
            reVar2.st();
        }
    }

    public List<com.byazt.rc.l> lg() {
        re reVar = this.k;
        if (reVar != null) {
            return reVar.v();
        }
        return null;
    }

    public com.byazt.rc.l m() {
        re reVar = this.k;
        if (reVar != null) {
            return reVar.e();
        }
        return null;
    }

    public Map<String, Object> mi() {
        re reVar = this.k;
        return reVar != null ? reVar.f() : new HashMap();
    }

    public int re() {
        re reVar = this.k;
        if (reVar != null) {
            return reVar.k();
        }
        return 0;
    }

    private void st(com.byazt.wf.ix ixVar) {
        com.byazt.np.ix st;
        if (ixVar == null || (st = com.byazt.cm.ix.ix().st(ixVar.q(), 1, 100)) == null) {
            return;
        }
        int m = st.m(1);
        if (m >= 10000 && m <= 180000) {
            this.st = m;
            com.byazt.orw.ix.st("TMe", "---==-----banner轮播时间：" + this.st);
            return;
        }
        com.byazt.orw.ix.st("TMe", "---==-----banner轮播时间下发不在10*1000～180*1000范围内：" + m + "，禁止banner轮播");
    }

    public void ix() {
        re reVar = this.k;
        if (reVar != null) {
            reVar.re();
        }
    }

    public void st(com.byazt.wf.ix ixVar, com.byazt.sx.ix ixVar2) {
        SoftReference<Context> softReference;
        if (this.k == null || (softReference = this.ix) == null || softReference.get() == null) {
            return;
        }
        this.l = ixVar;
        st(ixVar);
        if (!com.byazt.cm.ix.ix().st(ixVar.q(), 1) && ixVar2 != null) {
            ixVar2.st(new com.byazt.rc.st(840031, com.byazt.rc.st.st(840031)));
        } else if (com.byazt.cm.ix.ix().q()) {
            this.k.st(this.l, ixVar2);
        } else if (ixVar2 != null) {
            ixVar2.st(new com.byazt.rc.st(840032, com.byazt.rc.st.st(840032)));
        }
    }

    public void st(com.byazt.sx.st stVar) {
        this.lg = stVar;
        re reVar = this.k;
        if (reVar != null) {
            reVar.st(this.ek);
        }
    }

    public void st(com.byazt.sx.k kVar) {
        this.m = kVar;
        re reVar = this.k;
        if (reVar != null) {
            reVar.st(kVar);
        }
    }

    public void st() {
        re reVar = this.k;
        if (reVar != null) {
            reVar.eb();
        }
    }

    public void st(com.byazt.pll.l lVar) {
        re reVar = this.k;
        if (reVar != null) {
            reVar.st(lVar);
        }
    }

    public void st(com.byazt.pll.ix ixVar) {
        re reVar = this.k;
        if (reVar != null) {
            reVar.ix(ixVar);
        }
    }

    public void st(com.byazt.ob.l lVar) {
        re reVar = this.k;
        if (reVar != null) {
            reVar.st(lVar);
        }
    }

    public void st(Activity activity, com.byazt.pz.st stVar) {
        this.v = new SoftReference<>(activity);
        this.sl = new SoftReference<>(stVar);
    }

    public void st(Dialog dialog, Integer[] numArr) {
        HashMap hashMap = new HashMap();
        hashMap.put("dislike_dialog", dialog);
        hashMap.put("dislike_ids", numArr);
        this.t = new SoftReference<>(hashMap);
    }

    public com.byazt.uj.mi st(Activity activity) {
        re reVar = this.k;
        if (reVar != null) {
            return reVar.st(activity);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(@NonNull re reVar) {
        Map<String, Object> map = this.t.get();
        if (map != null) {
            Dialog dialog = (Dialog) map.get("dislike_dialog");
            Integer[] numArr = (Integer[]) map.get("dislike_ids");
            if (dialog != null && numArr != null) {
                reVar.st(dialog, numArr);
            }
        }
        Activity activity = this.v.get();
        com.byazt.pz.st stVar = this.sl.get();
        if (activity == null || stVar == null) {
            return;
        }
        reVar.st(activity, stVar);
    }

    public void st(String str) {
        re reVar = this.k;
        if (reVar != null) {
            reVar.k(str);
        }
    }
}
