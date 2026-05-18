package com.byazt.hv;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.cbt.l;
import com.byazt.ce.CreativeContainer;
import com.byazt.hd.x;
import com.byazt.hv.EmptyView;
import com.byazt.iv.j;
import com.byazt.iv.uh;
import com.byazt.sn.st;
import com.byazt.sq.NativeVideoTsView;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.hihonor.adsdk.base.g.j.e.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 26, 173})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class g {
    public WeakReference<ViewGroup> ax;
    public volatile com.byazt.rv.st c;
    public com.byazt.xr.st dm;
    public com.byazt.rv.st dw;
    public com.byazt.xr.st e;
    public View ek;
    public com.byazt.hd.x f;
    public com.byazt.rv.st gi;
    public EmptyView i;
    public final Context ix;
    public com.byazt.uj.t k;
    public volatile com.byazt.sv.l l;
    public String mi;
    public CreativeContainer mp;
    public View p;
    public com.byazt.sv.st q;
    public Activity qj;
    public final com.byazt.zc.eb re;
    public final zw st;
    public ViewGroup t;
    public com.byazt.sq.st wy;
    public volatile com.byazt.rv.ix x;
    public st y;
    public WeakReference<NativeVideoTsView> z;
    public List<View> eb = new ArrayList();
    public Double lg = null;
    public AtomicBoolean m = new AtomicBoolean(false);
    public AtomicBoolean v = new AtomicBoolean(false);
    public AtomicBoolean sl = new AtomicBoolean(false);
    public int iy = 5;
    public volatile long g = 0;
    public volatile boolean jf = true;
    public volatile boolean ab = false;

    @com.byazt.od.st(st = {0, 1, 26, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_AVPH_DNS_PARSE})
    public static class st implements View.OnLayoutChangeListener {
        public final ViewGroup ix;
        public final com.byazt.zc.eb st;

        public st(com.byazt.zc.eb ebVar, ViewGroup viewGroup) {
            this.st = ebVar;
            this.ix = viewGroup;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.st.st(vr.ix(this.ix), 17);
        }
    }

    public g(Context context, com.byazt.uj.t tVar, zw zwVar, String str) {
        this.mi = "embeded_ad";
        this.k = tVar;
        this.st = zwVar;
        this.ix = context;
        this.mi = str;
        this.re = new com.byazt.zc.eb(zwVar, str);
    }

    private com.byazt.tmb.v eb() {
        zw zwVar;
        com.byazt.tmb.v vd;
        if (this.iy == 5 && (zwVar = this.st) != null && (vd = zwVar.vd()) != null && vd.st() == 1) {
            return vd;
        }
        return null;
    }

    private View ix(ViewGroup viewGroup) {
        Object obj;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            Object tag = childAt.getTag();
            String str = "";
            if ((tag instanceof Map) && (obj = ((Map) tag).get("tag")) != null) {
                str = obj.toString();
            }
            if ("shake_compat".equals(str)) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (this.l != null) {
            if (this.x != null) {
                ((com.byazt.sn.st) this.x.st(com.byazt.sn.st.class)).st(this.l);
            }
            if (this.c != null) {
                ((com.byazt.sn.st) this.c.st(com.byazt.sn.st.class)).st(this.l);
            }
            com.byazt.rv.st stVar = this.gi;
            if (stVar != null) {
                ((com.byazt.sn.st) stVar.st(com.byazt.sn.st.class)).st(this.l);
            }
            com.byazt.rv.st stVar2 = this.dw;
            if (stVar2 != null) {
                ((com.byazt.sn.st) stVar2.st(com.byazt.sn.st.class)).st(this.l);
            }
            try {
                this.l.st();
                this.l.st(this.q);
            } catch (Exception e) {
                com.byazt.hd.ax.st(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        zw zwVar = this.st;
        if (zwVar == null || zwVar.hb() != 4) {
            return;
        }
        if (this.ab) {
            k();
        } else {
            this.ab = true;
            com.byazt.nf.mi.st(new com.byazt.id.lg("feed_register_download") { // from class: com.byazt.hv.g.1
                @Override // java.lang.Runnable
                public void run() {
                    if (g.this.l == null) {
                        g gVar = g.this;
                        gVar.l = com.byazt.ln.dm.st(gVar.ix, g.this.st, g.this.mi);
                    }
                    g.this.l.st(g.this.qj);
                    g.this.k();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Object> mi() {
        NativeVideoTsView nativeVideoTsView;
        HashMap hashMap = new HashMap();
        if (this.eb != null) {
            JSONArray jSONArray = new JSONArray();
            for (View view : this.eb) {
                if (view != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("width", view.getWidth());
                        jSONObject.put("height", view.getHeight());
                        jSONObject.put("alpha", view.getAlpha());
                    } catch (Throwable unused) {
                    }
                    jSONArray.put(jSONObject);
                }
            }
            hashMap.put("image_view", jSONArray.toString());
        }
        if (this.t != null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("width", this.t.getWidth());
                jSONObject2.put("height", this.t.getHeight());
                jSONObject2.put("alpha", this.t.getAlpha());
            } catch (Throwable unused2) {
            }
            hashMap.put("root_view", jSONObject2.toString());
        }
        WeakReference<NativeVideoTsView> weakReference = this.z;
        if (weakReference != null && (nativeVideoTsView = weakReference.get()) != null) {
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("width", nativeVideoTsView.getWidth());
                jSONObject3.put("height", nativeVideoTsView.getHeight());
                jSONObject3.put("alpha", nativeVideoTsView.getAlpha());
            } catch (JSONException unused3) {
            }
            hashMap.put("video_view", jSONObject3.toString());
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re() {
        com.byazt.tmb.v eb = eb();
        if (eb == null) {
            return;
        }
        final float ix = eb.ix();
        final float l = eb.l();
        if (this.f == null) {
            this.f = new com.byazt.hd.x(jf.getContext(), 1, dm.iy().eb());
        }
        this.f.ix(this.st.ph());
        this.f.st(this.st.vg());
        this.f.ix(this.st.bh());
        this.f.re(this.st.wd());
        this.f.l(this.st.pj());
        this.f.st(this.st.cz());
        this.f.eb(this.st.eu());
        this.f.st(new x.st() { // from class: com.byazt.hv.g.7
            @Override // com.byazt.hd.x.st
            public void st(int i) {
                if (i == 1 && g.this.jf && vr.st(g.this.t)) {
                    com.byazt.iv.by.st(g.this.ax, ix, l, g.this.g);
                }
            }
        });
        com.byazt.hd.x xVar = this.f;
        zw zwVar = this.st;
        xVar.st(zwVar != null ? zwVar.dm() : 0);
    }

    public void st(com.byazt.uj.t tVar) {
        this.k = tVar;
    }

    public void st(Activity activity) {
        this.qj = activity;
        if (this.l != null) {
            this.l.st(activity);
        }
    }

    private EmptyView l(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof EmptyView) {
                return (EmptyView) childAt;
            }
        }
        return null;
    }

    public void st(View view, int i) {
        com.byazt.uj.t tVar = this.k;
        com.byazt.zu.st.l(tVar != null ? tVar.c() : null);
        com.byazt.xr.st stVar = this.dm;
        if (stVar != null) {
            stVar.ix(view, this.k);
        }
    }

    public void ix(View view, com.byazt.tmb.m mVar) {
        if (this.x != null) {
            this.x.st(view, mVar);
        }
    }

    public void ix() {
        st stVar;
        if (this.l != null) {
            this.l.l();
        }
        WeakReference<ViewGroup> weakReference = this.ax;
        if (weakReference != null) {
            weakReference.clear();
        }
        final ViewGroup viewGroup = this.t;
        final EmptyView emptyView = this.i;
        if (viewGroup != null && emptyView != null) {
            com.byazt.hd.lg.ix().post(new Runnable() { // from class: com.byazt.hv.g.9
                @Override // java.lang.Runnable
                public void run() {
                    viewGroup.removeView(emptyView);
                }
            });
            st stVar2 = this.y;
            if (stVar2 != null) {
                viewGroup.removeOnLayoutChangeListener(stVar2);
            }
        }
        final View view = this.p;
        if (viewGroup != null && view != null) {
            com.byazt.hd.lg.ix().post(new Runnable() { // from class: com.byazt.hv.g.10
                @Override // java.lang.Runnable
                public void run() {
                    viewGroup.removeView(view);
                }
            });
        }
        com.byazt.hd.x xVar = this.f;
        if (xVar != null) {
            zw zwVar = this.st;
            xVar.ix(zwVar != null ? zwVar.dm() : 0);
        }
        zw zwVar2 = this.st;
        j.ix(zwVar2 != null ? zwVar2.dm() : 0);
        CreativeContainer creativeContainer = this.mp;
        if (creativeContainer != null) {
            creativeContainer.setOnClickListener(null);
        }
        int i = this.iy;
        if (i == 9 && this.t != null && com.byazt.yg.st.k(i)) {
            com.byazt.yg.l.st().ix(this.t.getContext(), this.st, true);
        }
        if (viewGroup != null && (stVar = this.y) != null) {
            viewGroup.removeOnLayoutChangeListener(stVar);
        }
        com.byazt.hd.lg.ix().post(new Runnable() { // from class: com.byazt.hv.g.2
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.zc.eb ebVar = g.this.re;
                if (ebVar != null) {
                    ebVar.st(16);
                }
            }
        });
    }

    public void st(CreativeContainer creativeContainer) {
        this.mp = creativeContainer;
        if (creativeContainer == null || this.x == null) {
            return;
        }
        this.mp.setOnClickListener(this.x);
    }

    public com.byazt.sv.l st() {
        return this.l;
    }

    public void st(final ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, List<View> list4, View view, final com.byazt.xr.st stVar, com.byazt.xr.st stVar2) {
        EmptyView emptyView;
        this.dm = stVar;
        this.t = viewGroup;
        this.ax = new WeakReference<>(this.t);
        this.ek = view;
        this.e = stVar2;
        com.byazt.zc.k.st(this.st);
        Context context = this.ix;
        zw zwVar = this.st;
        String str = this.mi;
        this.gi = new com.byazt.rv.st(context, zwVar, str, uh.l(str));
        st stVar3 = new st(this.re, viewGroup);
        this.y = stVar3;
        viewGroup.addOnLayoutChangeListener(stVar3);
        st(viewGroup);
        EmptyView l = l(viewGroup);
        if (l == null) {
            zw zwVar2 = this.st;
            EmptyView emptyView2 = new EmptyView(this.ix, viewGroup, zwVar2 != null ? zwVar2.pf() : 1000) { // from class: com.byazt.hv.g.3
                @Override // android.view.View
                public void onVisibilityChanged(View view2, int i) {
                    super.onVisibilityChanged(view2, i);
                    com.byazt.hd.x xVar = g.this.f;
                    if (xVar == null) {
                        return;
                    }
                    try {
                        g.this.jf = isShown();
                        if (isShown()) {
                            xVar.st(g.this.st != null ? g.this.st.dm() : 0);
                        } else {
                            xVar.ix(g.this.st != null ? g.this.st.dm() : 0);
                        }
                    } catch (Throwable unused) {
                    }
                }
            };
            emptyView2.setAdType(this.iy);
            emptyView2.st(this.st, this.mi);
            viewGroup.addView(emptyView2);
            emptyView = emptyView2;
        } else {
            emptyView = l;
        }
        emptyView.st();
        emptyView.setRefClickViews(list2);
        emptyView.setRefCreativeViews(list3);
        emptyView.setRefDirectDownloadViews(list4);
        this.i = emptyView;
        st(this.gi, this.t, this.ek, stVar, this.e, 3);
        this.eb = list;
        Context context2 = this.ix;
        zw zwVar3 = this.st;
        String str2 = this.mi;
        this.x = new com.byazt.rv.ix(context2, zwVar3, str2, uh.l(str2));
        st(this.x, viewGroup, view, stVar, stVar2, 0);
        Context context3 = this.ix;
        zw zwVar4 = this.st;
        String str3 = this.mi;
        this.c = new com.byazt.rv.st(context3, zwVar4, str3, uh.l(str3));
        st(this.c, viewGroup, view, stVar, stVar2, 1);
        if (!com.byazt.hd.sl.st(list4)) {
            Context context4 = this.ix;
            zw zwVar5 = this.st;
            String str4 = this.mi;
            com.byazt.rv.st stVar4 = new com.byazt.rv.st(context4, zwVar5, str4, uh.l(str4));
            this.dw = stVar4;
            stVar4.st(2);
            st(this.dw, viewGroup, view, stVar, stVar2, 2);
        }
        CreativeContainer creativeContainer = this.mp;
        if (creativeContainer != null) {
            creativeContainer.setOnClickListener(this.x);
        }
        emptyView.st(list2, this.x);
        emptyView.st(list3, this.c);
        emptyView.st(list4, this.dw);
        emptyView.setCallback(new EmptyView.st() { // from class: com.byazt.hv.g.4
            @Override // com.byazt.hv.EmptyView.st
            public void ix() {
                if (g.this.l != null) {
                    g.this.l.l();
                }
                try {
                    if (g.this.f != null) {
                        g.this.f.ix(g.this.st != null ? g.this.st.dm() : 0);
                    }
                } catch (Throwable th) {
                    com.byazt.hd.ax.k("ShakeUtils", "onPause error:" + th.getMessage());
                }
                g.this.m.set(false);
                g.this.v.set(false);
                if (g.this.iy == 9) {
                    com.byazt.yg.l.st().ix(g.this.t.getContext(), g.this.st, true);
                }
                g.this.re.st(vr.ix(viewGroup), 15);
            }

            @Override // com.byazt.hv.EmptyView.st
            public void st(boolean z) {
                g.this.re.st(vr.ix(viewGroup), z ? 12 : 13);
                com.byazt.hd.x xVar = g.this.f;
                if (xVar != null) {
                    if (z) {
                        xVar.st(g.this.st != null ? g.this.st.dm() : 0);
                    } else {
                        try {
                            xVar.ix(g.this.st != null ? g.this.st.dm() : 0);
                        } catch (Throwable th) {
                            com.byazt.hd.ax.k("ShakeUtils", "onPause error:" + th.getMessage());
                        }
                    }
                }
                if (g.this.iy == 9) {
                    if (z) {
                        com.byazt.yg.l.st().st(g.this.t.getContext(), g.this.st, uh.c(g.this.st));
                    } else {
                        com.byazt.yg.l.st().ix(g.this.t.getContext(), g.this.st, true);
                    }
                }
            }

            @Override // com.byazt.hv.EmptyView.st
            public void st() {
                g.this.l();
                if (g.this.iy == 9) {
                    com.byazt.yg.l.st().st(g.this.t.getContext(), g.this.st, uh.c(g.this.st));
                }
                g.this.re.st(vr.ix(viewGroup), 14);
            }

            @Override // com.byazt.hv.EmptyView.st
            public void st(View view2, Map<String, Object> map) {
                com.byazt.ve.st.st(g.this.iy, g.this.st);
                g.this.l();
                g.this.re.st(vr.ix(viewGroup), 11);
                Map mi = g.this.mi();
                mi.put("is_repeat", Boolean.valueOf(g.this.sl.get()));
                if (map != null && map.containsKey("show_send_type")) {
                    mi.put("show_send_type", map.get("show_send_type"));
                }
                mi.put("is_repeat", Boolean.valueOf(g.this.sl.get()));
                g.this.m.set(true);
                if (!g.this.v.get()) {
                    g.this.v.set(true);
                    com.byazt.zc.k.st(g.this.st, g.this.mi, (Map<String, Object>) mi, g.this.lg);
                    com.byazt.bq.st.st().k();
                    j.st(g.this.st != null ? g.this.st.dm() : 0);
                }
                if (stVar != null) {
                    boolean af = jf.ix().af();
                    if (!g.this.sl.getAndSet(true) || af) {
                        com.byazt.zu.st.st(g.this.k != null ? g.this.k.c() : null, false);
                        stVar.st(g.this.k);
                        if (g.this.st != null && g.this.st.l() && g.this.st.ps() != null) {
                            com.byazt.bv.st.st().st(g.this.ix, g.this.st.ps().ix());
                        }
                    }
                    g.this.g = System.currentTimeMillis();
                    g.this.re();
                }
                if (g.this.wy != null) {
                    g.this.wy.st();
                }
            }
        });
        emptyView.setNeedCheckingShow(true);
        l();
    }

    public void st(com.byazt.sq.st stVar) {
        this.wy = stVar;
    }

    public void st(WeakReference<NativeVideoTsView> weakReference) {
        this.z = weakReference;
    }

    private void st(final com.byazt.rv.ix ixVar, ViewGroup viewGroup, View view, final com.byazt.xr.st stVar, final com.byazt.xr.st stVar2, int i) {
        st((com.byazt.cbt.l) ixVar.st(com.byazt.cbt.l.class));
        if (i != 3) {
            HashMap hashMap = new HashMap();
            hashMap.put(a.hnadsh, 1);
            ((com.byazt.cbt.st) ixVar.st(com.byazt.cbt.st.class)).st(hashMap);
        }
        ixVar.st(viewGroup);
        ixVar.ix(view);
        ((com.byazt.sn.st) ixVar.st(com.byazt.sn.st.class)).st(this.k);
        ((com.byazt.sn.st) ixVar.st(com.byazt.sn.st.class)).st(new st.InterfaceC0272st() { // from class: com.byazt.hv.g.5
            @Override // com.byazt.sn.st.InterfaceC0272st
            public void st(View view2, int i2) {
                com.byazt.zu.st.l(g.this.k != null ? g.this.k.c() : null);
                if (ixVar instanceof com.byazt.rv.st) {
                    com.byazt.xr.st stVar3 = stVar;
                    if (stVar3 != null) {
                        stVar3.ix(view2, g.this.k);
                    }
                    com.byazt.xr.st stVar4 = stVar2;
                    if (stVar4 != null) {
                        stVar4.ix(view2, g.this.k);
                    }
                } else {
                    com.byazt.xr.st stVar5 = stVar;
                    if (stVar5 != null) {
                        stVar5.st(view2, g.this.k);
                    }
                    com.byazt.xr.st stVar6 = stVar2;
                    if (stVar6 != null) {
                        stVar6.st(view2, g.this.k);
                    }
                }
                if (i2 != 2 || g.this.st == null) {
                    return;
                }
                g.this.st.l(true);
            }
        });
    }

    public void st(int i) {
        this.iy = i;
    }

    private void st(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        View ix = ix(viewGroup);
        if (ix != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("tag", "shake_compat");
            hashMap.put("click_listener", this.gi);
            try {
                ix.setTag(com.byazt.iv.by.st, hashMap);
            } catch (Throwable th) {
                com.byazt.hd.ax.k("ShakeUtils", "onPause error:" + th.getMessage());
                com.byazt.iv.by.st(com.byazt.iv.by.st, th.getMessage());
            }
            this.p = ix;
            return;
        }
        View view = new View(this.ix);
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.byazt.hv.g.6
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view2) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view2) {
                try {
                    if (g.this.f != null) {
                        g.this.f.ix(g.this.st != null ? g.this.st.dm() : 0);
                    }
                } catch (Throwable th2) {
                    com.byazt.hd.ax.k("ShakeUtils", "onPause error:" + th2.getMessage());
                }
            }
        });
        HashMap hashMap2 = new HashMap();
        hashMap2.put("tag", "shake_compat");
        hashMap2.put("click_listener", this.gi);
        try {
            view.setTag(com.byazt.iv.by.st, hashMap2);
        } catch (Throwable th2) {
            com.byazt.hd.ax.k("ShakeUtils", "onPause error:" + th2.getMessage());
            com.byazt.iv.by.st(com.byazt.iv.by.st, th2.getMessage());
        }
        view.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        viewGroup.addView(view);
        this.p = view;
    }

    public void st(final com.byazt.cbt.l lVar) {
        lVar.st(new l.st() { // from class: com.byazt.hv.g.8
            @Override // com.byazt.cbt.l.st
            public boolean st() {
                lVar.st(g.this.i);
                lVar.st(g.this.mi());
                lVar.st(g.this.mi);
                lVar.st(g.this.lg);
                return g.this.m.get();
            }
        });
    }

    public void st(com.byazt.sv.st stVar) {
        this.q = stVar;
    }

    public void st(View view, com.byazt.tmb.m mVar) {
        if (this.c != null) {
            this.c.st(view, mVar);
        }
    }

    public void st(Double d) {
        this.lg = d;
    }
}
