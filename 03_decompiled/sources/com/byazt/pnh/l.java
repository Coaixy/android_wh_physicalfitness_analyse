package com.byazt.pnh;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.byazt.aji.c;
import com.byazt.aji.p;
import com.byazt.ce.CreativeContainer;
import com.byazt.hd.f;
import com.byazt.hv.g;
import com.byazt.hv.i;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.ld.ix;
import com.byazt.pep.ix;
import com.byazt.qe.dm;
import com.byazt.qe.eb;
import com.byazt.qe.v;
import com.byazt.sq.NativeVideoTsView;
import com.byazt.sv.st;
import com.byazt.tmb.a;
import com.byazt.tmb.ez;
import com.byazt.tmb.gi;
import com.byazt.tmb.lg;
import com.byazt.tmb.m;
import com.byazt.tmb.mp;
import com.byazt.tmb.uj;
import com.byazt.tmb.x;
import com.byazt.tmb.yq;
import com.byazt.tmb.zw;
import com.byazt.uj.ax;
import com.byazt.uj.k;
import com.byazt.uj.mi;
import com.byazt.uj.re;
import com.byazt.uj.sl;
import com.byazt.uj.t;
import com.byazt.zg.UpieImageView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_POSITION_UPDATE_INTERVAL, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends t {
    public int dm;
    public eb dw;
    public float e;
    public mi eb;
    public float ek;
    public com.byazt.xr.st g;
    public v gi;
    public final zw ix;
    public TextView jf;
    public Dialog k;
    public final Context l;
    public com.byazt.cy.ix lg;
    public ax m;
    public int mi;
    public com.byazt.xr.l q;
    public com.byazt.uj.eb re;
    public View sl;
    public final g st;
    public volatile ViewGroup v;
    public final boolean x;
    public boolean t = false;
    public boolean ax = true;
    public AtomicBoolean iy = new AtomicBoolean(false);
    public AtomicBoolean f = new AtomicBoolean(false);
    public boolean i = false;
    public boolean p = false;
    public volatile WeakReference<NativeVideoTsView> c = null;
    public final com.byazt.sq.st qj = new com.byazt.sq.st() { // from class: com.byazt.pnh.l.1
        @Override // com.byazt.sq.st
        public void st() {
            com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.pnh.l.1.1
                @Override // java.lang.Runnable
                public void run() {
                    l.this.wy();
                    l.this.ab();
                }
            }, jf.ix().fh());
        }
    };
    public volatile boolean z = false;
    public com.byazt.xr.st ab = null;

    public l(Context context, zw zwVar, int i, com.byazt.cy.ix ixVar, boolean z) {
        f.st(zwVar, "materialMeta不能为null");
        this.x = z;
        this.ix = zwVar;
        if (context == null) {
            this.l = jf.getContext();
        } else {
            this.l = context;
        }
        this.mi = i;
        this.lg = ixVar;
        g gVar = new g(this.l, this, zwVar, st(i));
        this.st = gVar;
        gVar.st(i);
        ax st = st(zwVar);
        this.m = st;
        if (st == null) {
            com.byazt.zu.st.st(zwVar, ixVar, i, c());
        }
        st();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ab() {
        NativeVideoTsView nativeVideoTsView;
        dm st = this.dw.st();
        if (st != null) {
            st.k();
        }
        if (!zw.ix(this.ix)) {
            this.dw.st(this.v, ix(this.v));
            return;
        }
        if (this.c == null || this.c.get() == null) {
            nativeVideoTsView = null;
        } else {
            nativeVideoTsView = this.c.get();
            nativeVideoTsView.setEasyPlayableEventSender(st);
        }
        this.dw.st(this.v, nativeVideoTsView);
    }

    private boolean mp() {
        zw zwVar = this.ix;
        if (zwVar == null || zwVar.hb() == 5) {
            return false;
        }
        if (this.dm == 0) {
            this.dm = uh.sl(this.ix);
        }
        return jf.ix().mi(this.dm) == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ut() {
        Dialog dialog = this.k;
        if (dialog != null) {
            dialog.show();
            return;
        }
        mi miVar = this.eb;
        if (miVar != null) {
            miVar.st();
        } else {
            TTDelegateActivity.st(getContext(), this.ix);
        }
    }

    private void vr() {
        if (this.v == null || this.m == null || this.sl == null) {
            return;
        }
        this.v.removeAllViews();
        if (this.sl.getParent() != null) {
            ((ViewGroup) this.sl.getParent()).removeAllViews();
        }
        this.v.addView(this.sl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wy() {
        if (zw.ix(this.ix)) {
            this.gi.st(this.v, (this.c == null || this.c.get() == null) ? null : this.c.get());
        } else {
            this.gi.st(this.v, ix(this.v));
        }
    }

    private void y() {
        com.byazt.xr.l lVar;
        if (this.m == null) {
            com.byazt.xr.l lVar2 = this.q;
            if (lVar2 != null) {
                lVar2.st(this.v, this.lg.dm(), this.lg.lg(), false);
                return;
            }
            return;
        }
        if (this.iy.get() && (lVar = this.q) != null) {
            lVar.st(this.sl, this.ek, this.e, this.f.get());
        } else {
            this.m.st(new com.byazt.ob.ix(null) { // from class: com.byazt.pnh.l.9
                @Override // com.byazt.ob.ix
                public void ix(View view, int i) {
                    com.byazt.zu.st.st(l.this.c(), false);
                    if (l.this.g != null) {
                        l.this.g.st(l.this);
                    }
                    if (l.this.dw != null && l.this.dw.st() != null) {
                        l.this.dw.st().k();
                    }
                    if (!l.this.ix.l() || l.this.ix.ps() == null) {
                        return;
                    }
                    com.byazt.bv.st.st().st(l.this.l, l.this.ix.ps().ix());
                }

                @Override // com.byazt.ob.ix
                public void st(View view, int i) {
                    com.byazt.zu.st.l(l.this.c());
                    if (l.this.g != null) {
                        l.this.g.st(view, l.this);
                    }
                }

                @Override // com.byazt.ob.ix
                public void st(View view, String str, int i) {
                    l.this.iy.set(true);
                    l lVar3 = l.this;
                    lVar3.sl = lVar3.v;
                    l lVar4 = l.this;
                    lVar4.ek = lVar4.lg.dm();
                    l lVar5 = l.this;
                    lVar5.e = lVar5.lg.lg();
                    if (l.this.q != null) {
                        l.this.q.st(l.this.v, l.this.lg.dm(), l.this.lg.lg(), false);
                    }
                }

                @Override // com.byazt.ob.ix
                public void st(View view, float f, float f2) {
                    l.this.iy.set(true);
                    l.this.f.set(true);
                    l.this.sl = view;
                    l.this.ek = f;
                    l.this.e = f2;
                    if (l.this.q != null) {
                        l.this.q.st(view, f, f2, true);
                    }
                }
            });
            this.m.k();
        }
    }

    @Override // com.byazt.uj.t
    public String c() {
        zw zwVar = this.ix;
        if (zwVar != null) {
            return zwVar.st();
        }
        return null;
    }

    @Override // com.byazt.uj.t
    public com.byazt.yq.eb dw() {
        return new com.byazt.za.l();
    }

    @Override // com.byazt.uj.t
    public k f() {
        zw zwVar = this.ix;
        if (zwVar == null || zwVar.vc() == null) {
            return null;
        }
        this.ix.vc().ix(st(this.mi));
        return new com.byazt.su.st(this.ix.vc());
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (this.z) {
            return;
        }
        x();
    }

    @Override // com.byazt.uj.t
    public com.byazt.uj.eb g() {
        if (this.m != null && this.iy.get()) {
            return null;
        }
        zw zwVar = this.ix;
        boolean z = zwVar != null && zwVar.hb() == 4;
        if (this.re == null && this.st != null && z) {
            this.re = new com.byazt.uj.eb() { // from class: com.byazt.pnh.l.6
                @Override // com.byazt.uj.eb
                public void ix() {
                    com.byazt.sv.l st;
                    if (l.this.ab == null || (st = l.this.st.st()) == null) {
                        return;
                    }
                    st.eb();
                }

                @Override // com.byazt.uj.eb
                public void st() {
                    int t;
                    if (l.this.ab != null) {
                        com.byazt.sv.l st = l.this.st.st();
                        if ((st instanceof com.byazt.pq.st) && (1 == (t = ((com.byazt.pq.st) st).t()) || 4 == t || 6 == t || 7 == t)) {
                            HashMap hashMap = new HashMap();
                            hashMap.put("downloadstatuscontroller_type", 1);
                            l lVar = l.this;
                            String st2 = lVar.st(lVar.mi);
                            lg.st stVar = new lg.st();
                            float re = tp.re(l.this.l);
                            com.byazt.zc.k.st("click", l.this.ix, stVar.st(re).st(tp.dm(l.this.l)).ix(tp.mi(l.this.l)).st(), st2, true, hashMap, 1, false, false);
                        }
                        if (st != null) {
                            st.l(true);
                            st.st(uh.i(l.this.ix), false);
                        }
                    }
                }
            };
        }
        return this.re;
    }

    public Context getContext() {
        return this.l;
    }

    public zw gi() {
        return this.ix;
    }

    @Override // com.byazt.uj.t
    public Map<String, Object> i() {
        zw zwVar = this.ix;
        if (zwVar != null) {
            return zwVar.hn();
        }
        return null;
    }

    @Override // com.byazt.uj.t
    public int iy() {
        zw zwVar = this.ix;
        if (zwVar == null) {
            return -1;
        }
        List<mp> r = zwVar.r();
        return (r == null || r.isEmpty() || r.get(0) == null || !r.get(0).eb() || !CreativeContainer.st(this.ix)) ? this.ix.lx() : r.get(0).ix() >= r.get(0).l() ? 5 : 15;
    }

    @Override // com.byazt.uj.t
    public View jf() {
        return null;
    }

    @Override // com.byazt.uj.t
    public void p() {
        y();
        com.byazt.uk.k.st().st(this.ix).st(this.mi).ix(this.dm);
    }

    public boolean qj() {
        return this.ax;
    }

    @Override // com.byazt.uj.t
    public void st(Activity activity, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.byazt.xr.st stVar, com.byazt.ml.k kVar) {
    }

    @Override // com.byazt.uj.t
    public void x() {
        com.byazt.zu.st.l(c(), 2);
        this.z = true;
        ax axVar = this.m;
        if (axVar != null) {
            axVar.eb();
        }
        zw zwVar = this.ix;
        if (zwVar != null) {
            i.st(zwVar.db());
        }
        g gVar = this.st;
        if (gVar != null) {
            gVar.ix();
        }
        this.dw.ix();
        this.gi.st();
    }

    public boolean z() {
        return this.t;
    }

    private NativeVideoTsView l(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if ("ado_tag".equals(childAt.getTag()) && (childAt instanceof NativeVideoTsView)) {
                return (NativeVideoTsView) childAt;
            }
        }
        return null;
    }

    @Override // com.byazt.uj.t
    public sl ax() {
        return com.byazt.sqp.st.st(this.ix) ? TextUtils.isEmpty(yq.lg(this.ix)) ? mp.st(0, 0, "", 0.0d) : mp.st(yq.v(this.ix), yq.m(this.ix), yq.lg(this.ix), 0.0d) : this.ix.nx() == null ? mp.st(0, 0, "", 0.0d) : mp.st(this.ix.nx());
    }

    @Override // com.byazt.uj.t
    public String dm() {
        zw zwVar = this.ix;
        if (zwVar == null) {
            return "";
        }
        if (com.byazt.sqp.st.st(zwVar) && !TextUtils.isEmpty(yq.re(this.ix))) {
            return yq.re(this.ix);
        }
        if (jf.ix().gv()) {
            if (!TextUtils.isEmpty(this.ix.gc())) {
                return this.ix.gc();
            }
            if (!TextUtils.isEmpty(this.ix.af())) {
                return this.ix.af();
            }
        } else {
            if (!TextUtils.isEmpty(this.ix.af())) {
                return this.ix.af();
            }
            if (!TextUtils.isEmpty(this.ix.gc())) {
                return this.ix.gc();
            }
        }
        return "";
    }

    @Override // com.byazt.uj.t
    public int e() {
        zw zwVar = this.ix;
        if (zwVar == null) {
            return -1;
        }
        return zwVar.hb();
    }

    @Override // com.byazt.uj.t
    public sl eb() {
        zw zwVar = this.ix;
        if (zwVar == null) {
            return mp.st(0, 0, "", 0.0d);
        }
        if (com.byazt.sqp.st.st(zwVar)) {
            return TextUtils.isEmpty(yq.dm(this.ix)) ? mp.st(0, 0, "", 0.0d) : mp.st(yq.t(this.ix), yq.sl(this.ix), yq.dm(this.ix), 0.0d);
        }
        if (ez.ek(this.ix) != null) {
            return mp.st(ez.l(this.ix), ez.k(this.ix), ez.ix(this.ix), 0.0d);
        }
        List<mp> r = this.ix.r();
        if (r == null || r.isEmpty() || r.get(0) == null || !r.get(0).eb() || !CreativeContainer.st(this.ix)) {
            return mp.st(0, 0, "", 0.0d);
        }
        return mp.st(r.get(0).l(), r.get(0).ix(), r.get(0).st(), 0.0d);
    }

    @Override // com.byazt.uj.t
    public List<sl> ek() {
        ArrayList arrayList = new ArrayList();
        if (this.ix.r() != null && !this.ix.r().isEmpty()) {
            Iterator<mp> it = this.ix.r().iterator();
            while (it.hasNext()) {
                sl st = mp.st(it.next());
                if (st != null) {
                    arrayList.add(st);
                }
            }
        }
        return arrayList;
    }

    public g k() {
        return this.st;
    }

    @Override // com.byazt.uj.t
    public String lg() {
        return this.ix.vf();
    }

    @Override // com.byazt.uj.t
    public int m() {
        if (this.ix.iv() != null) {
            return this.ix.iv().eb();
        }
        return 0;
    }

    @Override // com.byazt.uj.t
    public String mi() {
        zw zwVar = this.ix;
        if (zwVar == null) {
            return "";
        }
        if (com.byazt.sqp.st.st(zwVar) && !TextUtils.isEmpty(yq.l(this.ix))) {
            return yq.l(this.ix);
        }
        if (jf.ix().gv()) {
            if (!TextUtils.isEmpty(this.ix.af())) {
                return this.ix.af();
            }
            if (this.ix.iv() != null && !TextUtils.isEmpty(this.ix.iv().l())) {
                return this.ix.iv().l();
            }
            if (!TextUtils.isEmpty(t())) {
                return t();
            }
        } else {
            if (this.ix.iv() != null && !TextUtils.isEmpty(this.ix.iv().l())) {
                return this.ix.iv().l();
            }
            if (!TextUtils.isEmpty(t())) {
                return t();
            }
            if (!TextUtils.isEmpty(this.ix.af())) {
                return this.ix.af();
            }
        }
        return "";
    }

    @Override // com.byazt.uj.t
    public Bitmap re() {
        zw zwVar = this.ix;
        if (zwVar == null) {
            return BitmapFactory.decodeResource(this.l.getResources(), com.byazt.hd.i.eb(jf.getContext(), "tt_ad_logo_new"));
        }
        String ht = zwVar.ht();
        if (TextUtils.isEmpty(ht)) {
            return BitmapFactory.decodeResource(this.l.getResources(), com.byazt.hd.i.eb(jf.getContext(), "tt_ad_logo_new"));
        }
        if (this.jf == null) {
            this.jf = new TextView(jf.getContext());
            this.jf.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        }
        tp.st(this.jf, ht, jf.getContext());
        return tp.mi(this.jf);
    }

    @Override // com.byazt.uj.t
    public int sl() {
        if (this.ix.iv() != null) {
            return this.ix.iv().mi();
        }
        return 0;
    }

    @Override // com.byazt.uj.t
    public String t() {
        return this.ix.ce();
    }

    @Override // com.byazt.uj.t
    public int v() {
        if (this.ix.iv() != null) {
            return this.ix.iv().re();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean ix(List<View> list, View view) {
        if (view != null && list != null) {
            for (int i = 0; i < list.size(); i++) {
                View view2 = list.get(i);
                if (view2 == view) {
                    return true;
                }
                if ((view2 instanceof ViewGroup) && st((ViewGroup) view2, view)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(boolean z) {
        NativeVideoTsView nativeVideoTsView = (this.c == null || this.c.get() == null) ? null : this.c.get();
        if (nativeVideoTsView == null) {
            return;
        }
        nativeVideoTsView.ix(z, true);
        nativeVideoTsView.setIsQuiet(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View ix(ViewGroup viewGroup) {
        ImageView imageView = null;
        if (viewGroup != null) {
            ArrayList arrayList = new ArrayList();
            UpieImageView[] upieImageViewArr = {null};
            st(viewGroup, arrayList, upieImageViewArr);
            UpieImageView upieImageView = upieImageViewArr[0];
            if (upieImageView != null) {
                return upieImageView;
            }
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ImageView imageView2 = arrayList.get(i);
                    if (imageView == null || (imageView2.getWidth() > imageView.getWidth() && imageView2.getHeight() > imageView.getHeight())) {
                        imageView = imageView2;
                    }
                }
            }
        }
        return imageView;
    }

    @Override // com.byazt.uj.t
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public com.byazt.tmb.sl q() {
        zw zwVar = this.ix;
        if (zwVar == null || zwVar.hb() != 4) {
            return null;
        }
        return new com.byazt.tmb.sl(this.ix);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.content.Context] */
    private void l(Activity activity) {
        Context context = this.l;
        Activity activity2 = activity;
        if (context instanceof Activity) {
            activity2 = activity;
            if (!((Activity) context).isFinishing()) {
                activity2 = this.l;
            }
        }
        com.byazt.ld.ix ixVar = new com.byazt.ld.ix(activity2, this.ix.vc(), st(this.mi), false, com.byazt.va.ix.st()) { // from class: com.byazt.pnh.l.8
            @Override // com.byazt.ld.ix, com.byazt.uj.mi
            public void st(final com.byazt.pz.st stVar) {
                st(new ix.st() { // from class: com.byazt.pnh.l.8.1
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
                        com.byazt.zu.st.l(l.this.c(), 1);
                        com.byazt.pz.st stVar2 = stVar;
                        if (stVar2 != null) {
                            stVar2.st(i, str, z);
                        }
                    }
                });
            }
        };
        this.eb = ixVar;
        com.byazt.on.l.st(activity2, this.ix, ixVar);
    }

    public void st() {
        com.byazt.qe.st stVar = new com.byazt.qe.st() { // from class: com.byazt.pnh.l.2
            @Override // com.byazt.aji.v
            public void eb() {
            }

            @Override // com.byazt.aji.v
            public void ix(int i) {
            }

            @Override // com.byazt.aji.v
            public void k() {
            }

            @Override // com.byazt.aji.v
            public int l() {
                return 0;
            }

            @Override // com.byazt.aji.v
            public void setPauseFromExpressView(boolean z) {
            }

            @Override // com.byazt.aji.v
            public void st(float f) {
            }

            @Override // com.byazt.aji.v
            public int ix() {
                NativeVideoTsView nativeVideoTsView;
                if (l.this.c == null || (nativeVideoTsView = (NativeVideoTsView) l.this.c.get()) == null) {
                    return 0;
                }
                com.byazt.r.l nativeVideoController = nativeVideoTsView.getNativeVideoController();
                if (nativeVideoController == null) {
                    return 4;
                }
                if (nativeVideoController.g()) {
                    return 5;
                }
                if (nativeVideoController.i()) {
                    return 1;
                }
                return ((nativeVideoController instanceof com.byazt.sq.k) && ((com.byazt.sq.k) nativeVideoController).tp()) ? 2 : 3;
            }

            @Override // com.byazt.aji.v
            public void k(int i) {
            }

            @Override // com.byazt.aji.v
            public void l(int i) {
            }

            @Override // com.byazt.aji.v
            public void st(int i) {
            }

            @Override // com.byazt.aji.v
            public void st(int i, String str) {
            }

            @Override // com.byazt.qe.st
            public void st(ViewGroup viewGroup) {
            }

            @Override // com.byazt.aji.v
            public void st(zw zwVar) {
            }

            @Override // com.byazt.aji.v
            public long st() {
                NativeVideoTsView nativeVideoTsView;
                com.byazt.r.l nativeVideoController;
                if (l.this.c == null || (nativeVideoTsView = (NativeVideoTsView) l.this.c.get()) == null || (nativeVideoController = nativeVideoTsView.getNativeVideoController()) == null) {
                    return 0L;
                }
                return ((int) nativeVideoController.v()) / 1000;
            }

            @Override // com.byazt.qe.st
            public void st(View view) {
                com.byazt.zu.st.l(l.this.c());
                if (l.this.g != null) {
                    l.this.g.st(view, l.this);
                }
                com.byazt.qe.l.ix(l.this.ix, (com.byazt.tmb.t) gi.mi(l.this.ix), true, (JSONObject) null);
            }

            @Override // com.byazt.qe.st
            public void st(View view, int i, com.byazt.xf.l lVar, uj ujVar) {
                String str;
                m mVar;
                boolean z;
                if (lVar instanceof x) {
                    x xVar = (x) lVar;
                    mVar = new m();
                    mVar.st(xVar.st);
                    mVar.ix(xVar.ix);
                    mVar.l(xVar.l);
                    mVar.k(xVar.k);
                    mVar.st(xVar.eb);
                    mVar.ix(xVar.re);
                    mVar.ix(xVar.ek);
                    mVar.st(true);
                    str = xVar.st().optString("uchain_event_name");
                    mVar.l(str);
                    z = xVar.st().optBoolean("isLottieInternalClick", false);
                } else {
                    str = "";
                    mVar = null;
                    z = false;
                }
                boolean st = com.byazt.qe.l.st(l.this.c == null ? null : (NativeVideoTsView) l.this.c.get(), lVar);
                if (i == 1) {
                    l.this.st.ix(view, mVar);
                    com.byazt.qe.l.st(l.this.ix, ujVar, st, (JSONObject) null, z);
                    return;
                }
                if (i == 2) {
                    l.this.st.st(view, mVar);
                    com.byazt.qe.l.st(l.this.ix, ujVar, st, (JSONObject) null, z);
                } else {
                    if (i == 3) {
                        l.this.ut();
                        return;
                    }
                    if (i != 5) {
                        if (i == 7 && !uh.st(str, l.this.ix, l.this.l)) {
                            com.byazt.iv.mi.st(l.this.l, l.this.ix);
                            return;
                        }
                        return;
                    }
                    l.this.k(!(l.this.ix.er() == 1));
                }
            }

            @Override // com.byazt.qe.st
            public void st(View view, int i, com.byazt.xf.l lVar, int i2) {
                m mVar;
                if ((i == 1 || i == 2) && (lVar instanceof x)) {
                    x xVar = (x) lVar;
                    mVar = new m();
                    mVar.st(xVar.st);
                    mVar.ix(xVar.ix);
                    mVar.l(xVar.l);
                    mVar.k(xVar.k);
                    mVar.st(xVar.eb);
                    mVar.ix(xVar.re);
                    mVar.ix(xVar.ek);
                } else {
                    mVar = null;
                }
                if (i == 2) {
                    l.this.st.st(view, mVar);
                }
                if (i == 1) {
                    l.this.st.ix(view, mVar);
                }
            }
        };
        this.dw = new eb(this.ix, stVar, this.lg, this.l);
        this.gi = new v(this.ix, stVar, this.lg, this.l);
    }

    @Override // com.byazt.uj.t
    public void st(ViewGroup viewGroup, View view, com.byazt.xr.st stVar) {
        f.st(viewGroup != null || this.f.get(), "container不能为null");
        f.st(view != null || this.f.get(), "clickView不能为null");
        this.v = viewGroup;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(view);
        st(viewGroup, arrayList, null, stVar);
    }

    private void l(boolean z) {
        com.byazt.vl.ax.st().st(this.mi, this.ix, z);
    }

    public void ix() {
        if (this.c == null || this.c.get() == null) {
            return;
        }
        this.c.get().setEasyPlayableEventSender(this.dw.st());
    }

    @Override // com.byazt.uj.t
    public void ix(Activity activity) {
        if (activity != null) {
            this.st.st(activity);
        }
    }

    @Override // com.byazt.uj.t
    public void st(ViewGroup viewGroup, List<View> list, List<View> list2, com.byazt.xr.st stVar) {
        f.st(viewGroup != null || this.f.get(), "container不能为null");
        f.st(list != null || this.f.get(), "clickView不能为null");
        f.st(list != null && list.size() > 0, "clickViews数量必须大于等于1");
        this.v = viewGroup;
        st(viewGroup, list, list2, (View) null, stVar);
    }

    @Override // com.byazt.uj.t
    public void ix(final Dialog dialog, final Integer[] numArr) {
        ax axVar = this.m;
        if (axVar != null) {
            axVar.st(dialog, numArr);
        }
        try {
            dialog.getWindow().getDecorView().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.byazt.pnh.l.7
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    com.byazt.su.ix vc = l.this.ix != null ? l.this.ix.vc() : null;
                    if (vc != null) {
                        com.byazt.pep.ix.st(vc, dialog, numArr, new ix.st() { // from class: com.byazt.pnh.l.7.1
                            @Override // com.byazt.pep.ix.st
                            public void st(re reVar) {
                                com.byazt.zu.st.l(l.this.c(), 1);
                            }
                        });
                    }
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                }
            });
        } catch (Throwable unused) {
        }
        st(dialog);
    }

    public void ix(boolean z) {
        this.t = z;
    }

    @Override // com.byazt.uj.t
    public void st(ViewGroup viewGroup, List<View> list, List<View> list2, View view, com.byazt.xr.st stVar) {
        f.st(viewGroup != null || this.f.get(), "container不能为null");
        f.st(list != null || this.f.get(), "clickView不能为null");
        f.st(list != null && list.size() > 0, "clickViews数量必须大于等于1");
        this.v = viewGroup;
        st(viewGroup, null, list, list2, view, stVar);
    }

    @Override // com.byazt.uj.dm
    public void ix(Double d) {
        g gVar = this.st;
        if (gVar != null) {
            gVar.st(d);
        }
    }

    @Override // com.byazt.uj.t
    public void st(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, View view, com.byazt.xr.st stVar) {
        f.st(viewGroup != null || this.f.get(), "container不能为null");
        f.st(list2 != null || this.f.get(), "clickView不能为null");
        f.st(list2 != null && list2.size() > 0, "clickViews数量必须大于等于1");
        this.v = viewGroup;
        st(viewGroup, list, list2, list3, (List<View>) null, view, stVar);
    }

    @Override // com.byazt.uj.t
    public void st(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, List<View> list4, View view, com.byazt.xr.st stVar) {
        int i;
        List<View> list5 = list3;
        boolean z = false;
        f.st(viewGroup != null || this.f.get(), "container不能为null");
        f.st(list2 != null || this.f.get(), "clickView不能为null");
        f.st(list2 != null && list2.size() > 0, "clickViews数量必须大于等于1");
        this.v = viewGroup;
        this.g = stVar;
        if (list5 != null && list3.size() > 0) {
            z = true;
        }
        l(z);
        if (mp()) {
            list5 = st(list2, list5);
        }
        List<View> list6 = list5;
        if (this.f.get() && ((i = this.mi) == 5 || i == 1 || i == 9)) {
            vr();
        }
        if (!this.f.get()) {
            g gVar = this.st;
            if (gVar != null) {
                gVar.st(this.qj);
                this.st.st(viewGroup, list, list2, list6, list4, view, stVar, this.ab);
            }
            st(viewGroup);
        }
        mi miVar = this.eb;
        if (miVar instanceof com.byazt.ld.ix) {
            ((com.byazt.ld.ix) miVar).st(this.v);
        }
        if (!jf.ix().lg() || zw.ix(this.ix) || CreativeContainer.st(this.ix)) {
            return;
        }
        st(viewGroup, list, list2, list6, list4);
    }

    private void st(final ViewGroup viewGroup, final List<View> list, final List<View> list2, final List<View> list3, final List<View> list4) {
        com.byazt.nf.mi.l(new Runnable() { // from class: com.byazt.pnh.l.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    View ix = l.this.ix(viewGroup);
                    com.byazt.vl.ax.st().st(l.this.ix, l.this.mi, l.ix((List<View>) list2, ix) ? 1 : l.ix((List<View>) list3, ix) ? 2 : l.ix((List<View>) list4, ix) ? 3 : l.ix((List<View>) list, ix) ? 4 : 0, ix);
                } catch (Throwable th) {
                    com.byazt.hd.ax.st(th);
                }
            }
        });
    }

    private static boolean st(ViewGroup viewGroup, View view) {
        if (viewGroup != null && view != null) {
            if (viewGroup == view) {
                return true;
            }
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt == view) {
                    return true;
                }
                if (childAt instanceof ViewGroup) {
                    return st((ViewGroup) childAt, view);
                }
            }
        }
        return false;
    }

    private void st(ViewGroup viewGroup, List<ImageView> list, UpieImageView[] upieImageViewArr) {
        if (viewGroup != null) {
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof ImageView) {
                    list.add((ImageView) childAt);
                } else if (childAt instanceof UpieImageView) {
                    upieImageViewArr[0] = (UpieImageView) childAt;
                    return;
                } else if (childAt instanceof ViewGroup) {
                    st((ViewGroup) childAt, list, upieImageViewArr);
                }
            }
        }
    }

    private List<View> st(List<View> list, List<View> list2) {
        LinkedList linkedList = new LinkedList();
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                linkedList.add(list.get(i));
            }
        }
        if (list2 != null && !list2.isEmpty()) {
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                linkedList.add(list2.get(i2));
            }
        }
        return linkedList;
    }

    public void st(WeakReference<NativeVideoTsView> weakReference) {
        this.c = weakReference;
        g gVar = this.st;
        if (gVar != null) {
            gVar.st(weakReference);
        }
    }

    public void st(ViewGroup viewGroup) {
        if (viewGroup != null && this.x && com.byazt.nf.v.st(this.ix)) {
            NativeVideoTsView l = l(viewGroup);
            if (l != null) {
                if (5 == this.mi) {
                    l.setIsAutoPlay(this.t ? this.lg.eb() : this.ax);
                    return;
                } else {
                    l.setIsAutoPlay(this.ax);
                    return;
                }
            }
            NativeVideoTsView nativeVideoTsView = new NativeVideoTsView(this.l, this.ix, false, false, uh.ix(this.mi), false, false);
            if (5 == this.mi) {
                nativeVideoTsView.setIsAutoPlay(this.t ? this.lg.eb() : this.ax);
            } else {
                nativeVideoTsView.setIsAutoPlay(this.ax);
            }
            nativeVideoTsView.setTag("ado_tag");
            nativeVideoTsView.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
            viewGroup.addView(nativeVideoTsView);
        }
    }

    @Override // com.byazt.uj.t
    public void st(com.byazt.pll.l lVar) {
        f.st(lVar, "downloadListener不能为null");
        this.st.st(st.C0276st.st(lVar));
        ax axVar = this.m;
        if (axVar != null) {
            axVar.st(lVar);
        }
    }

    @Override // com.byazt.uj.t
    public mi st(Activity activity) {
        if (this.m != null && this.f.get()) {
            return this.m.st(activity);
        }
        if (this.eb == null) {
            l(activity);
        }
        return this.eb;
    }

    @Override // com.byazt.uj.t
    public mi st(final Dialog dialog, Integer[] numArr) {
        if (dialog != null) {
            com.byazt.pep.ix.st(this.ix.vc(), dialog, numArr, new ix.st() { // from class: com.byazt.pnh.l.4
                @Override // com.byazt.pep.ix.st
                public void st(re reVar) {
                    com.byazt.zu.st.l(l.this.c(), 1);
                }
            });
            return new mi() { // from class: com.byazt.pnh.l.5
                @Override // com.byazt.uj.mi
                public void ix() {
                }

                @Override // com.byazt.uj.mi
                public boolean l() {
                    return false;
                }

                @Override // com.byazt.uj.mi
                public void st(com.byazt.pz.st stVar) {
                }

                @Override // com.byazt.uj.mi
                public void st(String str) {
                }

                @Override // com.byazt.uj.mi
                public void st() {
                    if (!(dialog.getContext() instanceof Activity) || ((Activity) dialog.getContext()).isFinishing()) {
                        return;
                    }
                    dialog.show();
                }
            };
        }
        throw new IllegalArgumentException("dialog is null, please check");
    }

    @Override // com.byazt.uj.t
    public void st(com.byazt.xr.l lVar) {
        this.q = lVar;
    }

    @Override // com.byazt.uj.t
    public void st(com.byazt.xr.ix ixVar) {
        this.dw.st(ixVar);
    }

    @Override // com.byazt.uj.t
    public void st(Activity activity, com.byazt.pz.st stVar) {
        ax axVar;
        if (stVar == null || activity == null || (axVar = this.m) == null) {
            return;
        }
        axVar.st(activity, stVar);
    }

    @Override // com.byazt.uj.t
    public void st(String str) {
        com.byazt.zc.k.ix(this.ix, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String st(int i) {
        if (i == 1) {
            return "banner_ad";
        }
        if (i == 2) {
            return "interaction";
        }
        if (i == 5) {
            return "embeded_ad";
        }
        if (i == 6) {
            return "stream";
        }
        if (i != 9) {
            return "embeded_ad";
        }
        return "draw_ad";
    }

    private ax st(zw zwVar) {
        zw zwVar2 = this.ix;
        if (zwVar2 == null || a.st(zwVar2) != 2) {
            return null;
        }
        boolean z = ez.ek(zwVar) != null;
        int i = this.mi;
        if (i == 1) {
            if (z) {
                return new com.byazt.ksu.l(this.l, zwVar, this.lg);
            }
            return new com.byazt.ksu.ix(this.l, zwVar, this.lg);
        }
        if (i != 5) {
            if (i != 9) {
                return null;
            }
            return new com.byazt.aji.x(this.l, zwVar, this.lg, i);
        }
        if (z) {
            return new c(this.l, zwVar, this.lg, i);
        }
        return new p(this.l, zwVar, this.lg, i);
    }

    private void st(Dialog dialog) {
        if (dialog == null) {
            com.byazt.hd.ax.l("dialog is null, please check");
        } else {
            this.k = dialog;
        }
    }

    @Override // com.byazt.uj.dm
    public void st(Double d) {
        if (this.i) {
            return;
        }
        com.byazt.iv.mp.st(this.ix, d);
        this.i = true;
    }

    @Override // com.byazt.uj.dm
    public void st(Double d, String str, String str2) {
        if (this.p) {
            return;
        }
        com.byazt.iv.mp.st(this.ix, d, str, str2);
        this.p = true;
    }

    public void st(boolean z) {
        this.ax = z;
    }

    @Override // com.byazt.uj.dm
    public void st(com.byazt.pll.ix ixVar) {
        zw zwVar = this.ix;
        if (zwVar != null) {
            i.st(zwVar.db(), ixVar, com.byazt.pll.ix.class);
        }
    }

    public void st(com.byazt.xr.st stVar) {
        this.ab = stVar;
    }
}
