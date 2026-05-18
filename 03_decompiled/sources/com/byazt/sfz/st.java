package com.byazt.sfz;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byazt.aji.v;
import com.byazt.hd.i;
import com.byazt.hd.z;
import com.byazt.hv.jf;
import com.byazt.hv.q;
import com.byazt.id.lg;
import com.byazt.iv.g;
import com.byazt.iv.j;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.li.RecyclerView;
import com.byazt.mr.e;
import com.byazt.mr.x;
import com.byazt.nc.l;
import com.byazt.ow.l;
import com.byazt.sfz.eb;
import com.byazt.tmb.ax;
import com.byazt.tmb.lg;
import com.byazt.tmb.m;
import com.byazt.tmb.zw;
import com.byazt.zp.GifView;
import com.huawei.openalliance.ad.constant.dd;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 767, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st implements v, dm, k, l {
    public JSONObject ax;
    public FrameLayout c;
    public com.byazt.lr.l<View> dm;
    public boolean dw;
    public int e;
    public zw eb;
    public int ek;
    public int f;
    public InterfaceC0269st g;
    public Context ix;
    public int iy;
    public com.byazt.zc.mi k;
    public ViewGroup l;
    public List<com.byazt.mb.l> lg;
    public com.byazt.lr.l<View> mi;
    public ix q;
    public com.byazt.emq.st re;
    public String sl;
    public com.byazt.rk.st st;
    public Map<String, Object> t;
    public re x;
    public boolean i = true;
    public boolean p = true;
    public AtomicInteger jf = new AtomicInteger(2);
    public AtomicInteger m = new AtomicInteger();
    public Map<Integer, Boolean> v = new HashMap();

    @com.byazt.od.st(st = {0, 1, 767, 516})
    /* renamed from: com.byazt.sfz.st$6, reason: invalid class name */
    public class AnonymousClass6 extends lg {
        public final /* synthetic */ com.byazt.lr.l st;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(String str, com.byazt.lr.l lVar) {
            super(str);
            this.st = lVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            st stVar = st.this;
            com.byazt.xn.ix.st(stVar.eb, stVar.ax, new com.byazt.ww.k() { // from class: com.byazt.sfz.st.6.1
                @Override // com.byazt.ww.k
                public void st(boolean z, List<zw> list, boolean z2) {
                    if (list == null || list.size() <= 0) {
                        if (st.this.jf.get() > 0) {
                            AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                            st.this.st(anonymousClass6.st);
                            st.this.jf.decrementAndGet();
                            return;
                        } else {
                            InterfaceC0269st interfaceC0269st = st.this.g;
                            if (interfaceC0269st != null) {
                                interfaceC0269st.st();
                                return;
                            }
                            return;
                        }
                    }
                    st.this.e = list.size();
                    st.this.iy += list.size();
                    st stVar2 = st.this;
                    stVar2.f = stVar2.ax();
                    zw zwVar = list.get(0);
                    if (zwVar != null) {
                        st.this.ax = zwVar.we();
                    }
                    final List<com.byazt.mb.l> st = st.this.st(list);
                    q.re().post(new Runnable() { // from class: com.byazt.sfz.st.6.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            com.byazt.lr.l lVar = AnonymousClass6.this.st;
                            if (lVar == null || !(lVar instanceof com.byazt.mb.re)) {
                                return;
                            }
                            ((com.byazt.mb.re) lVar).ix(st);
                        }
                    });
                }
            }, st.this.eb.tf());
        }
    }

    /* renamed from: com.byazt.sfz.st$st, reason: collision with other inner class name */
    public interface InterfaceC0269st {
        void st();
    }

    public st(Context context, ViewGroup viewGroup, com.byazt.zc.mi miVar, zw zwVar, String str, int i) {
        this.ix = context;
        this.l = viewGroup;
        this.k = miVar;
        this.eb = zwVar;
        this.sl = str;
        this.st = zwVar.wy();
        re reVar = new re(this.ix, this.k, zwVar, str, i);
        this.x = reVar;
        reVar.st((k) this);
        this.x.st((l) this);
        if (this.eb.hp() != null) {
            this.x.st((dm) this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    public View e() {
        this.c = new FrameLayout(this.ix);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(18.0f);
        gradientDrawable.setColor(Color.parseColor("#99000000"));
        gradientDrawable.setShape(0);
        this.c.setBackground(gradientDrawable);
        final GifView gifView = new GifView(this.ix);
        com.byazt.va.ix.st(com.byazt.pv.l.st("shop_page_guide_gif.gif")).type(3).config(Bitmap.Config.RGB_565).to(new x() { // from class: com.byazt.sfz.st.3
            @Override // com.byazt.mr.x
            public void onFailed(int i, String str, Throwable th) {
            }

            @Override // com.byazt.mr.x
            public void onSuccess(e eVar) {
                Object result = eVar.getResult();
                try {
                    if (result instanceof byte[]) {
                        if (eVar.isGif()) {
                            gifView.st((byte[]) result, false);
                        } else {
                            gifView.setImageDrawable(g.st((byte[]) result, 0));
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
        int l = tp.l(this.ix, 120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(l, l);
        layoutParams.gravity = 17;
        layoutParams.bottomMargin = tp.l(this.ix, 10.0f);
        gifView.setLayoutParams(layoutParams);
        this.c.addView(gifView);
        TextView textView = new TextView(this.ix);
        textView.setText("需要浏览页面才能领取奖励");
        textView.setTextSize(14.0f);
        textView.setTypeface(Typeface.SERIF, 1);
        textView.setTextColor(Color.parseColor("#ffffff"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        layoutParams2.topMargin = tp.l(this.ix, 70.0f);
        textView.setLayoutParams(layoutParams2);
        this.c.addView(textView);
        this.c.setOnTouchListener(new com.byazt.ow.l(this.ix, new l.st() { // from class: com.byazt.sfz.st.4
            @Override // com.byazt.ow.l.st
            public void ix() {
                st.this.c.setVisibility(8);
            }

            @Override // com.byazt.ow.l.st
            public void st() {
                com.byazt.lr.l<View> lVar = st.this.dm;
                if ((lVar instanceof com.byazt.mb.re) && lVar.lg() != null) {
                    ((RecyclerView) st.this.dm.lg()).ix(1);
                }
                st stVar = st.this;
                stVar.st(stVar.dm);
                st.this.c.setVisibility(8);
                com.byazt.zc.k.st(st.this.eb, com.huawei.openalliance.ad.constant.x.dh, "in_web_click", (com.byazt.ao.st) null);
            }
        }, 200));
        this.c.postDelayed(new Runnable() { // from class: com.byazt.sfz.st.5
            @Override // java.lang.Runnable
            public void run() {
                st.this.c.setVisibility(8);
            }
        }, 3000L);
        return this.c;
    }

    public int ax() {
        int i = this.e;
        int i2 = this.ek;
        return Math.max(i < i2 ? this.iy - i : this.iy - i2, 0);
    }

    public void ek() {
        zw zwVar = this.eb;
        j.ix(zwVar != null ? zwVar.dm() : 0);
    }

    public void sl() {
        try {
            this.lg = v();
            eb.st(this.st, new eb.st() { // from class: com.byazt.sfz.st.1
                @Override // com.byazt.sfz.eb.st
                public void st(JSONObject jSONObject) {
                    if (jSONObject != null) {
                        st stVar = st.this;
                        stVar.st(jSONObject, stVar.lg);
                        return;
                    }
                    st.this.k.st(-1, "template info load fail");
                    com.byazt.emq.st stVar2 = st.this.re;
                    if (stVar2 != null) {
                        stVar2.st(-1);
                    }
                }
            });
        } catch (Exception e) {
            this.k.st(-3, e.getMessage());
            com.byazt.emq.st stVar = this.re;
            if (stVar != null) {
                stVar.st(-3);
            }
        }
    }

    public boolean t() {
        com.byazt.lr.l<View> k;
        com.byazt.lr.l<View> lVar = this.mi;
        return (lVar == null || (k = lVar.k("interactionWebView")) == null || k.lg() == null || k.lg().getVisibility() != 0) ? false : true;
    }

    public abstract List<com.byazt.mb.l> v();

    public void ix(boolean z) {
        this.dw = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(zw zwVar, com.byazt.lr.l lVar) {
        String ix = uh.ix(this.eb);
        com.byazt.rv.st stVar = new com.byazt.rv.st(this.ix, zwVar, ix, uh.l(ix));
        Map<String, Object> eb = ((com.byazt.cbt.st) stVar.st(com.byazt.cbt.st.class)).eb();
        eb.put("click_element_type", lVar.wy());
        Map<String, Object> map = this.t;
        if (map != null) {
            eb.putAll(map);
        }
        final String yj = zwVar.yj();
        com.byazt.sv.k ix2 = com.byazt.ln.dm.ix(this.ix, zwVar, ix);
        ((com.byazt.sn.st) stVar.st(com.byazt.sn.st.class)).st((com.byazt.sv.l) ix2);
        stVar.st(null, new m());
        if (ix2 != null) {
            ix2.st(new com.byazt.sv.st() { // from class: com.byazt.sfz.st.9
                @Override // com.byazt.sv.st
                public void ix(long j, long j2, String str, String str2) {
                    com.byazt.ii.st.ix(yj, j, j2);
                }

                @Override // com.byazt.sv.st
                public void l(long j, long j2, String str, String str2) {
                    com.byazt.ii.st.l(yj, j, j2);
                }

                @Override // com.byazt.sv.st
                public void st() {
                    com.byazt.ii.st.st(yj);
                }

                @Override // com.byazt.sv.st
                public void st(long j, long j2, String str, String str2) {
                    com.byazt.ii.st.st(yj, j, j2);
                }

                @Override // com.byazt.sv.st
                public void st(long j, String str, String str2) {
                    com.byazt.ii.st.ix(yj);
                }

                @Override // com.byazt.sv.st
                public void st(String str, String str2) {
                    com.byazt.ii.st.l(yj);
                }
            });
        }
        Object obj = this.ix;
        if (obj instanceof com.byazt.pv.ix) {
            ((com.byazt.pv.ix) obj).st(2);
        }
    }

    public void st(com.byazt.emq.st stVar) {
        this.re = stVar;
    }

    public void st(JSONObject jSONObject, List<com.byazt.mb.l> list) {
        this.k.ix();
        this.x.st((v) this);
        this.x.st(jSONObject, list, new mi() { // from class: com.byazt.sfz.st.2
            @Override // com.byazt.sfz.mi
            public void st(int i, String str) {
                com.byazt.emq.st stVar = st.this.re;
                if (stVar != null) {
                    stVar.st(i);
                }
            }

            @Override // com.byazt.sfz.mi
            public void st(com.byazt.lr.l<View> lVar) {
                st stVar = st.this;
                stVar.mi = lVar;
                stVar.dm = stVar.x.st();
                st.this.l.addView(lVar.lg(), new FrameLayout.LayoutParams(lVar.y(), lVar.vr()));
                if (st.this.dw) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(tp.l(st.this.ix, 200.0f), tp.l(st.this.ix, 200.0f));
                    layoutParams.gravity = 17;
                    st stVar2 = st.this;
                    stVar2.l.addView(stVar2.e(), layoutParams);
                }
                com.byazt.emq.st stVar3 = st.this.re;
                if (stVar3 != null) {
                    stVar3.st(lVar.lg());
                }
                st stVar4 = st.this;
                com.byazt.zc.k.st(stVar4.eb, stVar4.sl, "ugeno_coin_eCommerce_page_show_success", (com.byazt.ao.st) null);
            }
        });
    }

    public void st(ix ixVar) {
        this.q = ixVar;
        re reVar = this.x;
        if (reVar != null) {
            reVar.st(ixVar);
        }
    }

    public void st(com.byazt.lr.l lVar) {
        com.byazt.id.mi.ix(new AnonymousClass6("shop_page", lVar));
    }

    public List<com.byazt.mb.l> st(List<zw> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (zw zwVar : list) {
            com.byazt.mb.l lVar = new com.byazt.mb.l();
            JSONObject cb = zwVar.cb();
            try {
                cb.put("voice_btn_position", com.byazt.tmb.q.iy(this.eb));
            } catch (JSONException unused) {
            }
            lVar.st(-2134548432);
            lVar.st(cb);
            arrayList.add(lVar);
        }
        return arrayList;
    }

    private void ix(zw zwVar) {
        com.byazt.ow.st mp;
        JSONObject ix;
        ax st;
        if (zwVar == null || (mp = zwVar.mp()) == null || (ix = mp.ix()) == null || (st = ax.st(ix)) == null) {
            return;
        }
        if (st.l() == 0 || st.l() == 5) {
            zwVar.st(st);
        }
    }

    public void st(final zw zwVar, final com.byazt.lr.l lVar) {
        if (TextUtils.equals(lVar.wy(), dd.C)) {
            com.byazt.lr.st ab = lVar.ab();
            if (ab != null) {
                com.byazt.lr.l k = ab.k("video_" + zwVar.lx());
                if (k instanceof com.byazt.ac.ix) {
                    com.byazt.ac.ix ixVar = (com.byazt.ac.ix) k;
                    if (ixVar.dm()) {
                        ixVar.k(false);
                        if (lVar instanceof com.byazt.me.ix) {
                            ((com.byazt.me.ix) lVar).ix(i.l(this.ix, "tt_unmute"));
                            return;
                        }
                        return;
                    }
                    ixVar.k(true);
                    if (lVar instanceof com.byazt.me.ix) {
                        ((com.byazt.me.ix) lVar).ix(i.l(this.ix, "tt_mute"));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (this.i) {
            if (!com.byazt.gx.m.re(this.eb)) {
                st(this.eb, this.t);
            }
            com.byazt.zc.k.st(zwVar, this.sl, "ugeno_coin_eCommerce_click_content", (com.byazt.ao.st) null);
            com.byazt.zc.k.st(zwVar, this.sl, "page_click", (com.byazt.ao.st) null);
            this.i = false;
        }
        ix(zwVar);
        if (this instanceof com.byazt.ow.k) {
            zwVar.m(1);
            zw zwVar2 = this.eb;
            if (zwVar2 != null) {
                zwVar.st(zwVar2.wy());
            }
        }
        if (com.byazt.nc.l.st(zwVar, true)) {
            com.byazt.nc.l lVar2 = new com.byazt.nc.l(zwVar, this.ix);
            lVar2.st(new l.ix() { // from class: com.byazt.sfz.st.7
                @Override // com.byazt.nc.l.ix
                public void st() {
                    q.re().post(new Runnable() { // from class: com.byazt.sfz.st.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            zw zwVar3 = zwVar;
                            if (zwVar3 == null || zwVar3.sc() == null) {
                                return;
                            }
                            AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                            z.st(st.this.ix, zwVar.sc().k(), 0);
                        }
                    });
                    st.this.ix(zwVar, lVar);
                }

                @Override // com.byazt.nc.l.ix
                public void st(final String str, final boolean z) {
                    q.re().post(new Runnable() { // from class: com.byazt.sfz.st.7.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (z && "has_applied".equals(str)) {
                                z.st(st.this.ix, "你已领券，快去直播间下单吧", 0);
                            } else {
                                z.st(st.this.ix, "领券失败", 0);
                            }
                        }
                    });
                    st.this.ix(zwVar, lVar);
                }
            });
            lVar2.st(new l.st() { // from class: com.byazt.sfz.st.8
                @Override // com.byazt.nc.l.st
                public void st() {
                }
            });
            return;
        }
        ix(zwVar, lVar);
    }

    @Override // com.byazt.sfz.dm
    public void ix(com.byazt.lr.l lVar) {
        zw zwVar = this.eb;
        if (zwVar == null || zwVar.hp() == null) {
            return;
        }
        lVar.ix(0);
    }

    public void st(JSONObject jSONObject) {
        zw st;
        if (jSONObject == null || (st = com.byazt.hv.st.st(jSONObject)) == null) {
            return;
        }
        String ix = uh.ix(this.eb);
        HashMap hashMap = new HashMap();
        hashMap.put("is_slide", this.m);
        com.byazt.zc.k.st(st, ix, hashMap, (Double) null);
        com.byazt.bq.st.st().k();
        zw zwVar = this.eb;
        j.st(zwVar != null ? zwVar.dm() : 0);
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (this.p && this.m.get() == 0) {
                return;
            }
            jSONObject2.put("is_slide", this.m);
            jSONObject2.put("timestamp", System.currentTimeMillis());
            com.byazt.zc.k.st(st, ix, "is_slide", jSONObject2, (com.byazt.ao.st) null);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public void st(Map<String, Object> map) {
        this.t = map;
    }

    public void st(InterfaceC0269st interfaceC0269st) {
        this.g = interfaceC0269st;
    }

    private void st(zw zwVar, Map<String, Object> map) {
        if (zwVar == null) {
            return;
        }
        String ix = uh.ix(zwVar);
        int dm = tp.dm(jf.getContext());
        com.byazt.zc.k.st("click", zwVar, new lg.st().re(-1.0f).eb(-1.0f).k(-1.0f).l(-1.0f).ix(-1L).st(-1L).l(-1).k(-1).eb(-1024).ix(com.byazt.hv.dm.iy().l() ? 1 : 2).st(dm).st(tp.re(jf.getContext())).ix(tp.mi(jf.getContext())).st(), ix, true, map, -1, false, false);
    }
}
