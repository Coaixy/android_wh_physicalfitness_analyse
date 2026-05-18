package com.byazt.lr;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.byazt.brl.dm;
import com.byazt.brl.st;
import com.byazt.dn.ax;
import com.byazt.dn.t;
import com.byazt.gnl.k;
import com.byazt.gnl.st;
import com.byazt.iwb.re;
import com.byazt.lib.eb;
import com.byazt.lib.k;
import com.byazt.lr.st;
import com.byazt.pvb.e;
import com.byazt.pvb.f;
import com.byazt.pvb.g;
import com.byazt.pvb.i;
import com.byazt.pvb.iy;
import com.byazt.pvb.lg;
import com.byazt.pvb.m;
import com.byazt.pvb.mi;
import com.fasterxml.jackson.core.JsonPointer;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.text.Typography;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1085, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class l<T extends View> implements View.OnTouchListener, k, f.ix, f.st {

    /* renamed from: a, reason: collision with root package name */
    public boolean f3802a;
    public com.byazt.iwb.st aa;
    public float ab;
    public float af;
    public boolean an;
    public int au;
    public float ax;
    public float b;
    public int by;
    public boolean c;
    public g ca;
    public boolean ce;
    public st.C0129st co;
    public boolean d;
    public lg.st dm;
    public float ds;
    public boolean dv;
    public float dw;
    public float e;
    public T eb;
    public boolean eg;
    public float ek;
    public f el;
    public boolean er;
    public com.byazt.dn.lg eu;
    public float ez;
    public float f;
    public ax fh;

    @Deprecated
    public eb fi;
    public i fq;
    public float g;
    public t gc;
    public float gh;
    public float gi;
    public float gu;
    public String gv;

    @Deprecated
    public com.byazt.lib.l h;
    public boolean hb;
    public boolean hp;
    public boolean hu;
    public boolean i;
    public float id;
    public Context ix;
    public float iy;
    public String j;
    public boolean ja;
    public float jf;
    public boolean jm;
    public float jn;
    public JSONObject jr;
    public long jx;
    public float jz;
    public JSONObject k;
    public JSONObject l;
    public com.byazt.pvb.ax lg;
    public GradientDrawable lk;
    public boolean m;
    public st<ViewGroup> mi;
    public boolean mj;
    public boolean mp;
    public re n;
    public boolean nb;
    public boolean nh;
    public boolean nx;
    public ViewGroup.LayoutParams o;
    public boolean oc;
    public boolean od;
    public float oj;
    public String or;
    public boolean ow;
    public float oy;
    public boolean p;

    @Deprecated
    public k.st pr;
    public String px;
    public float q;
    public float qj;
    public boolean qk;
    public float qm;
    public com.byazt.bp.st r;
    public st<ViewGroup> re;
    public mi rh;
    public float rt;
    public float s;
    public boolean sj;
    public String sl;
    public int sp;
    public boolean st;
    public float t;
    public float tf;
    public boolean tk;
    public boolean tp;

    @Deprecated
    public com.byazt.lib.re u;
    public float uh;
    public float uj;
    public boolean us;
    public boolean ut;
    public String v;
    public boolean vr;
    public float vu;
    public float vz;
    public m w;
    public boolean wd;
    public float wg;
    public boolean ws;
    public boolean wy;
    public boolean x;
    public com.byazt.pvb.t xb;
    public boolean y;
    public Map<Integer, e> yi;
    public ImageView.ScaleType yq;

    @Deprecated
    public com.byazt.lib.ix yx;
    public float z;
    public boolean zh;
    public com.byazt.pvb.st zr;
    public boolean zw;

    public l(Context context) {
        this(context, null);
    }

    private void au() {
        float f = this.f3802a ? this.rt : this.gu;
        float f2 = this.ja ? this.jz : this.gu;
        float f3 = this.an ? this.oj : this.gu;
        float f4 = this.nh ? this.b : this.gu;
        this.lk.setCornerRadii(new float[]{f, f, f2, f2, f4, f4, f3, f3});
    }

    @Deprecated
    private void dm() {
        com.byazt.lib.k k;
        this.eb.setVisibility(this.au);
        float f = this.ez;
        if (f != 0.0f) {
            this.eb.setRotation(f);
        }
        lg.st stVar = this.dm;
        if (stVar != null && TextUtils.isEmpty(stVar.ix())) {
            this.eb.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.lr.l.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    l lVar = l.this;
                    if (lVar.w == null || !lVar.sj) {
                        return;
                    }
                    l lVar2 = l.this;
                    lVar2.w.st(lVar2);
                }
            });
        } else if (st(1) && !this.er) {
            this.eb.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.lr.l.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    l lVar = l.this;
                    if (lVar.el == null || !lVar.sj) {
                        return;
                    }
                    l lVar2 = l.this;
                    f fVar = lVar2.el;
                    e eVar = lVar2.yi.get(1);
                    l lVar3 = l.this;
                    fVar.st(eVar, lVar3, lVar3);
                }
            });
        }
        if (this.el != null && st(4)) {
            if (st(1)) {
                this.ow = true;
                this.fi = new eb(this.ix, this.yi.get(4), this.yi.get(1), this.ow, ja(), this.jm);
            } else {
                this.fi = new eb(this.ix, this.yi.get(4), this.ow, ja(), this.jm);
            }
        }
        if (this.el != null && st(1) && this.er) {
            this.h = new com.byazt.lib.l(this.ix, this.yi.get(1));
        }
        s();
        if (this.el != null && st(3) && (k = com.byazt.gnl.eb.st().k()) != null) {
            k.st stVar2 = this.pr;
            if (stVar2 != null) {
                stVar2.ix();
            }
            k.st st = k.st(this.ix, this);
            this.pr = st;
            st.st(this.af);
            this.pr.st();
            this.pr.st(new k.ix() { // from class: com.byazt.lr.l.3
                @Override // com.byazt.lib.k.ix
                public void st(int i) {
                    l lVar;
                    f fVar;
                    l.this.pr.ix();
                    if (l.this.eb.isShown() && (fVar = (lVar = l.this).el) != null && i == 1) {
                        e eVar = lVar.yi.get(3);
                        l lVar2 = l.this;
                        fVar.st(eVar, lVar2, lVar2);
                    }
                }
            });
        }
        if (this.el != null && st(9)) {
            com.byazt.lib.re reVar = new com.byazt.lib.re(this.ix, this.yi.get(9), this);
            this.u = reVar;
            reVar.st(this.el);
        }
        if (st(10)) {
            com.byazt.lib.ix ixVar = new com.byazt.lib.ix(this.ix, this.yi.get(10), this);
            this.yx = ixVar;
            ixVar.st(this.el);
        }
    }

    private void mi() {
        if (this.st) {
            this.eb.setTranslationX(this.oy);
        }
        if (this.wd) {
            this.eb.setTranslationY(this.qm);
        }
        if (this.hu) {
            this.eb.setScaleX(this.wg);
        }
        if (this.nb) {
            this.eb.setScaleY(this.vu);
        }
        if (this.dv) {
            this.eb.setRotation(this.uj);
        }
        if (this.od) {
            this.eb.setRotationX(this.gh);
        }
        if (this.qk) {
            this.eb.setRotationY(-this.jn);
        }
        if (this.eg) {
            this.eb.setAlpha(this.id);
        }
        float f = this.ez;
        if (f != 0.0f) {
            this.eb.setRotation(f);
        }
        if (this.dv || this.od || this.qk) {
            this.eb.setCameraDistance(10000.0f);
        }
    }

    private void px() {
        if (TextUtils.equals("dashed", this.px)) {
            GradientDrawable gradientDrawable = this.lk;
            float f = this.s;
            gradientDrawable.setStroke((int) f, this.sp, 3.0f * f, f);
        } else {
            if (!TextUtils.equals("dotted", this.px)) {
                this.lk.setStroke((int) this.s, this.sp);
                return;
            }
            GradientDrawable gradientDrawable2 = this.lk;
            float f2 = this.s;
            gradientDrawable2.setStroke((int) f2, this.sp, f2 / 2.0f, f2);
        }
    }

    private void s() {
        e eVar;
        if (this.el == null || !st(18) || (eVar = this.yi.get(18)) == null) {
            return;
        }
        JSONObject l = eVar.l();
        if (l != null) {
            try {
                l.put("rotateZ", com.byazt.zt.ix.st(l.optString("rotateZ"), this.k));
            } catch (JSONException unused) {
            }
        }
        this.el.st(eVar, this, this);
    }

    private void sp() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.v);
        this.eb.setContentDescription(sb);
    }

    public boolean a() {
        return this.mj;
    }

    public st ab() {
        return this.re;
    }

    public ax an() {
        return this.fh;
    }

    public float ax() {
        return this.qm;
    }

    public float b() {
        T t = this.eb;
        if (t instanceof com.byazt.iwb.mi) {
            return ((com.byazt.iwb.mi) t).getRubIn();
        }
        return 0.0f;
    }

    public boolean by() {
        return this.d;
    }

    public void c() {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        if (TextUtils.isEmpty(this.j)) {
            if (this.zh) {
                st(this.co);
                return;
            } else {
                this.lk.setColor(this.by);
                l(this.by);
                return;
            }
        }
        if (!this.j.startsWith("local://")) {
            dw();
            return;
        }
        String replace = this.j.replace("local://", "");
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = this.tp ? Bitmap.Config.ARGB_4444 : Bitmap.Config.RGB_565;
            options.inPurgeable = true;
            options.inInputShareable = true;
            Bitmap decodeStream = BitmapFactory.decodeStream(this.ix.getResources().openRawResource(com.byazt.brl.k.ix(this.ix, replace)), null, options);
            if (this.tp) {
                Bitmap st = dm.st(this.ix, decodeStream, (int) this.uh);
                if (st != null) {
                    bitmapDrawable2 = new BitmapDrawable(this.ix.getResources(), st);
                    st(bitmapDrawable2);
                }
                bitmapDrawable = new BitmapDrawable(this.ix.getResources(), decodeStream);
            } else {
                bitmapDrawable = new BitmapDrawable(this.ix.getResources(), decodeStream);
            }
            bitmapDrawable2 = bitmapDrawable;
            st(bitmapDrawable2);
        } catch (Throwable unused) {
        }
    }

    public void dw() {
        mi miVar = this.rh;
        if (miVar != null) {
            miVar.st();
        }
        com.byazt.gnl.eb.st().ix().st(this.lg, this.j, new st.InterfaceC0162st() { // from class: com.byazt.lr.l.4
            @Override // com.byazt.gnl.st.InterfaceC0162st
            public void st(final Bitmap bitmap) {
                if (bitmap == null) {
                    l lVar = l.this;
                    mi miVar2 = lVar.rh;
                    if (miVar2 != null) {
                        miVar2.ix(lVar, lVar.j);
                        return;
                    }
                    return;
                }
                l lVar2 = l.this;
                mi miVar3 = lVar2.rh;
                if (miVar3 != null) {
                    miVar3.st(lVar2, lVar2.j);
                }
                l lVar3 = l.this;
                if (!lVar3.tp) {
                    dm.st(new Runnable() { // from class: com.byazt.lr.l.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            l.this.st(new BitmapDrawable(bitmap));
                        }
                    });
                    return;
                }
                final Bitmap st = dm.st(lVar3.ix, bitmap, (int) lVar3.uh);
                if (st != null) {
                    dm.st(new Runnable() { // from class: com.byazt.lr.l.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            l.this.st(new BitmapDrawable(st));
                        }
                    });
                }
            }
        });
    }

    public float e() {
        return this.vu;
    }

    @Override // com.byazt.gnl.k
    public void eb() {
        com.byazt.pvb.st stVar = this.zr;
        if (stVar != null) {
            com.byazt.pvb.t tVar = new com.byazt.pvb.t(this.eb, stVar);
            this.xb = tVar;
            tVar.st();
        }
        com.byazt.iwb.st stVar2 = this.aa;
        if (stVar2 != null) {
            stVar2.st();
        }
        re reVar = this.n;
        if (reVar != null) {
            reVar.ix();
        }
        i iVar = this.fq;
        if (iVar != null) {
            iVar.k();
        }
        com.byazt.dn.lg lgVar = this.eu;
        if (lgVar != null) {
            lgVar.re();
        }
        if (this.yx != null && st(10)) {
            this.yx.st();
        }
        if (this.u != null && st(9)) {
            this.u.st();
        }
        eb ebVar = this.fi;
        if (ebVar != null) {
            ebVar.st();
        }
        this.jx = System.currentTimeMillis();
    }

    public float ek() {
        return this.wg;
    }

    public float f() {
        return this.jn;
    }

    public float g() {
        return this.id;
    }

    public ViewGroup.LayoutParams gi() {
        return this.o;
    }

    public boolean gu() {
        return this.ds > 0.0f;
    }

    public f i() {
        return this.el;
    }

    public void ix(JSONObject jSONObject) {
        this.k = jSONObject;
        v();
    }

    public float iy() {
        return this.gh;
    }

    public int j() {
        return this.by;
    }

    public boolean ja() {
        return this.us;
    }

    public float jf() {
        return this.gu;
    }

    public float jz() {
        T t = this.eb;
        if (t instanceof com.byazt.iwb.mi) {
            return ((com.byazt.iwb.mi) t).getStretch();
        }
        return 0.0f;
    }

    public T lg() {
        return this.eb;
    }

    public JSONObject m() {
        return this.k;
    }

    public String mp() {
        return this.sl;
    }

    public t nh() {
        return this.gc;
    }

    public float oj() {
        T t = this.eb;
        if (t instanceof com.byazt.iwb.mi) {
            return ((com.byazt.iwb.mi) t).getShine();
        }
        return 0.0f;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        eb ebVar;
        f fVar;
        com.byazt.lib.l lVar;
        int action = motionEvent.getAction();
        if (action == 0) {
            uh();
        } else if (action == 1 || action == 3) {
            tp();
        }
        g gVar = this.ca;
        if (gVar != null) {
            gVar.st(this, motionEvent);
        }
        if (st(17) && motionEvent.getAction() == 0) {
            this.el.st(this.yi.get(17), this, this);
        }
        if (st(1) && this.er && (fVar = this.el) != null && (lVar = this.h) != null) {
            return lVar.st(fVar, this, motionEvent);
        }
        f fVar2 = this.el;
        if (fVar2 != null && (ebVar = this.fi) != null) {
            return ebVar.st(fVar2, this, motionEvent, ja());
        }
        com.byazt.dn.lg lgVar = this.eu;
        if (lgVar != null) {
            return lgVar.st(motionEvent);
        }
        return false;
    }

    public long p() {
        return this.jx;
    }

    public float q() {
        return this.ez;
    }

    public lg.st qj() {
        return this.dm;
    }

    @Override // com.byazt.gnl.k
    public void re() {
        com.byazt.pvb.t tVar = this.xb;
        if (tVar != null) {
            tVar.ix();
        }
        com.byazt.iwb.st stVar = this.aa;
        if (stVar != null) {
            stVar.l();
        }
        re reVar = this.n;
        if (reVar != null) {
            reVar.l();
        }
        i iVar = this.fq;
        if (iVar != null) {
            iVar.eb();
        }
        k.st stVar2 = this.pr;
        if (stVar2 != null) {
            stVar2.ix();
        }
    }

    public float rt() {
        T t = this.eb;
        if (t instanceof com.byazt.iwb.mi) {
            return ((com.byazt.iwb.mi) t).getRipple();
        }
        return 0.0f;
    }

    public void sl() {
        this.eb.setPadding((int) (this.mp ? this.gi : this.dw), (int) (this.vr ? this.z : this.dw), (int) (this.y ? this.qj : this.dw), (int) (this.ut ? this.ab : this.dw));
    }

    public T st() {
        return null;
    }

    public float t() {
        return this.oy;
    }

    public void tp() {
    }

    public void uh() {
    }

    public com.byazt.pvb.ax ut() {
        return this.lg;
    }

    public void v() {
        this.us = this.k.optBoolean("gesture_through_enable", false);
        this.jm = this.k.optBoolean("is_adapt_two_finger", false);
    }

    public int vr() {
        return (int) this.ax;
    }

    public String wy() {
        return this.v;
    }

    public JSONObject x() {
        return this.l;
    }

    public int y() {
        return (int) this.t;
    }

    public com.byazt.bp.st yq() {
        return this.r;
    }

    public boolean z() {
        return this.m;
    }

    public void zw() {
        eb ebVar = this.fi;
        if (ebVar != null) {
            ebVar.ix();
        }
    }

    public l(Context context, st<ViewGroup> stVar) {
        this.t = -2.0f;
        this.ax = -2.0f;
        this.px = "solid";
        this.au = 0;
        this.d = true;
        this.tf = 0.0f;
        this.oy = 0.0f;
        this.qm = 0.0f;
        this.vz = 1.0f;
        this.wg = 1.0f;
        this.vu = 1.0f;
        this.uj = 0.0f;
        this.gh = 0.0f;
        this.jn = 0.0f;
        this.ez = 0.0f;
        this.id = 1.0f;
        this.ws = true;
        this.sj = true;
        this.hp = false;
        this.tk = false;
        this.us = false;
        this.jm = false;
        this.af = 12.0f;
        this.ix = context;
        this.re = stVar;
        this.yi = new HashMap();
        this.lk = new GradientDrawable();
        this.eb = st();
    }

    public l<T> k(String str) {
        return st(str);
    }

    public void l(JSONObject jSONObject) {
        this.l = jSONObject;
    }

    public List<com.byazt.mjh.ix> lg(String str) {
        com.byazt.dn.lg lgVar;
        if (TextUtils.isEmpty(str) || (lgVar = this.eu) == null) {
            return null;
        }
        return lgVar.st(str);
    }

    public com.byazt.iwb.st m(String str) {
        com.byazt.iwb.st stVar = this.aa;
        if (stVar != null && TextUtils.equals(str, stVar.eb())) {
            return this.aa;
        }
        re reVar = this.n;
        if (reVar != null) {
            return reVar.st(str);
        }
        return null;
    }

    @Override // com.byazt.gnl.k
    public void st(String str, Map<String, Object> map) {
    }

    private ImageView.ScaleType v(String str) {
        str.hashCode();
        switch (str) {
            case "center":
                this.yq = ImageView.ScaleType.CENTER;
                break;
            case "fit":
                this.yq = ImageView.ScaleType.FIT_CENTER;
                break;
            case "crop":
                this.yq = ImageView.ScaleType.CENTER_CROP;
                break;
            default:
                this.yq = ImageView.ScaleType.FIT_XY;
                break;
        }
        return this.yq;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void ix() {
        c();
        sl();
        ix(this.au);
        mi();
        dm();
        com.byazt.dn.lg lgVar = this.eu;
        if (lgVar != null) {
            lgVar.ix();
            this.eu.l();
            this.eu.k();
        }
        this.eb.setOnTouchListener(this);
        sp();
        ViewGroup viewGroup = (ViewGroup) this.eb.getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(!this.ws);
        }
        com.byazt.iwb.st stVar = this.aa;
        if (stVar != null) {
            stVar.k();
        }
        re reVar = this.n;
        if (reVar != null) {
            reVar.st();
        }
        com.byazt.dn.lg lgVar2 = this.eu;
        if (lgVar2 != null) {
            lgVar2.eb();
        }
        if (this.el == null || !st(22)) {
            return;
        }
        this.el.st(this.yi.get(22), this, this);
    }

    @Override // com.byazt.gnl.k
    public void k() {
        if (this.fq == null || this.nx) {
            return;
        }
        this.nx = true;
    }

    public void l(int i) {
        this.lk.setShape(0);
        this.lk.setColor(i);
        au();
        px();
        this.eb.setBackground(this.lk);
    }

    public void st(JSONObject jSONObject) {
        this.k = jSONObject;
        v();
        JSONObject jSONObject2 = this.l;
        if (jSONObject2 == null) {
            return;
        }
        Iterator<String> keys = jSONObject2.keys();
        st<ViewGroup> stVar = this.re;
        st.C0208st dm = stVar instanceof st ? stVar.dm() : null;
        while (keys.hasNext()) {
            String next = keys.next();
            String st = com.byazt.zt.ix.st(this.l.optString(next), jSONObject);
            st(next, st);
            if (dm != null) {
                dm.st(this.ix, next, st);
            }
        }
        if (dm != null) {
            st(dm.st());
        }
        if (this.jr == null || this.k == null) {
            return;
        }
        try {
            if (z()) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("i18n", this.jr);
                this.k.put("xNode", jSONObject3);
                return;
            }
            this.k.put("i18n", this.jr);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    private boolean sl(String str) {
        return TextUtils.isEmpty(str) || !TextUtils.equals(str, "hidden");
    }

    public void k(int i) {
        if (z()) {
            T t = this.eb;
            if (t instanceof ix) {
                ((ix) t).st(i);
                return;
            }
            ViewParent viewParent = (ViewGroup) t.getParent();
            if (viewParent instanceof ix) {
                ((ix) viewParent).st(this.eb, i);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.eb.getLayoutParams();
        layoutParams.width = i;
        this.eb.setLayoutParams(layoutParams);
    }

    public l<T> l(String str) {
        if (m(str) != null) {
            return this;
        }
        return null;
    }

    public void l(boolean z) {
        this.m = z;
    }

    @Override // com.byazt.gnl.k
    public void l() {
        if (this.fq == null || this.ce) {
            return;
        }
        this.ce = true;
    }

    public l<T> re(String str) {
        return l(str);
    }

    public l<T> eb(String str) {
        return ix(str);
    }

    public void eb(int i) {
        if (z()) {
            T t = this.eb;
            if (t instanceof ix) {
                ((ix) t).ix(i);
                return;
            }
            ViewParent viewParent = (ViewGroup) t.getParent();
            if (viewParent instanceof ix) {
                ((ix) viewParent).ix(this.eb, i);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.eb.getLayoutParams();
        layoutParams.height = i;
        this.eb.setLayoutParams(layoutParams);
    }

    public void mi(String str) {
        this.v = str;
    }

    public void st(i iVar) {
        this.fq = iVar;
    }

    @Override // com.byazt.gnl.k
    public void st(boolean z) {
        i iVar = this.fq;
        if (iVar != null) {
            iVar.st(z);
        }
    }

    public void ix(boolean z) {
        this.er = z;
    }

    public boolean st(int i) {
        Map<Integer, e> map = this.yi;
        return map != null && map.containsKey(Integer.valueOf(i));
    }

    public void ix(int i) {
        ViewParent viewParent = (ViewGroup) this.eb.getParent();
        if (viewParent instanceof ix) {
            ((ix) viewParent).l(this.eb, i);
        } else {
            this.eb.setVisibility(i);
        }
    }

    public void st(g gVar) {
        this.ca = gVar;
    }

    public void st(f fVar) {
        this.el = fVar;
    }

    public void st(st.C0129st c0129st) {
        if (c0129st == null) {
            return;
        }
        this.lk.setShape(0);
        this.lk.setOrientation(c0129st.st);
        if (Build.VERSION.SDK_INT >= 29) {
            this.lk.setColors(c0129st.ix, c0129st.l);
        } else {
            this.lk.setColors(c0129st.ix);
        }
        au();
        px();
        this.eb.setBackground(this.lk);
    }

    public l<T> ix(String str) {
        if (TextUtils.isEmpty(this.sl) || !TextUtils.equals(this.sl, str)) {
            return null;
        }
        return this;
    }

    public void dm(String str) {
        this.sl = str;
    }

    public void ix(String str, String str2) {
        if (TextUtils.isEmpty(str2) || this.yi == null) {
            return;
        }
        try {
            int type = iy.st(str).getType();
            e eVar = new e();
            eVar.st(type);
            eVar.st(this);
            JSONObject jSONObject = new JSONObject(str2);
            if (type == 3) {
                try {
                    this.af = Float.parseFloat(com.byazt.zt.ix.st(jSONObject.optString("shakeAmplitude"), this.k));
                } catch (NumberFormatException unused) {
                    this.af = 12.0f;
                }
            }
            f fVar = this.el;
            if (!(fVar instanceof com.byazt.xsv.ix)) {
                st(type, jSONObject, eVar);
            } else if (!((com.byazt.xsv.ix) fVar).st()) {
                st(type, jSONObject, eVar);
            } else {
                eVar.st(jSONObject);
                this.yi.put(Integer.valueOf(type), eVar);
            }
        } catch (JSONException unused2) {
        }
    }

    public void st(Drawable drawable) {
        this.eb.setBackground(drawable);
    }

    public void st(ViewGroup.LayoutParams layoutParams) {
        T t = this.eb;
        if (t != null) {
            t.setLayoutParams(layoutParams);
        }
        this.o = layoutParams;
    }

    public void st(boolean z, boolean z2) {
        if (this.eb != null) {
            st(this.o);
            if (z) {
                k((int) this.t);
            }
            if (z2) {
                eb((int) this.ax);
            }
        }
    }

    public void st(lg.st stVar) {
        this.dm = stVar;
    }

    public l<T> st(String str) {
        if (TextUtils.isEmpty(this.v) || !TextUtils.equals(this.v, str)) {
            return null;
        }
        return this;
    }

    public void st(st stVar) {
        this.re = stVar;
    }

    @Override // com.byazt.gnl.k
    public void ix(Canvas canvas) {
        if (this instanceof st) {
            com.byazt.iwb.st stVar = this.aa;
            if (stVar != null) {
                stVar.ix(canvas);
            }
            re reVar = this.n;
            if (reVar != null) {
                reVar.ix(canvas);
            }
        }
    }

    public void st(com.byazt.pvb.ax axVar) {
        this.lg = axVar;
    }

    public void st(m mVar) {
        this.w = mVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void st(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1964681502:
                if (str.equals("clickable")) {
                    c = 0;
                    break;
                }
                break;
            case -1901681170:
                if (str.equals("onRenderSuccess")) {
                    c = 1;
                    break;
                }
                break;
            case -1721943862:
                if (str.equals("translateX")) {
                    c = 2;
                    break;
                }
                break;
            case -1721943861:
                if (str.equals("translateY")) {
                    c = 3;
                    break;
                }
                break;
            case -1501175880:
                if (str.equals("paddingLeft")) {
                    c = 4;
                    break;
                }
                break;
            case -1375815020:
                if (str.equals("minWidth")) {
                    c = 5;
                    break;
                }
                break;
            case -1351184668:
                if (str.equals("onDelay")) {
                    c = 6;
                    break;
                }
                break;
            case -1337252761:
                if (str.equals("onShake")) {
                    c = 7;
                    break;
                }
                break;
            case -1337126126:
                if (str.equals("onSlide")) {
                    c = '\b';
                    break;
                }
                break;
            case -1336288090:
                if (str.equals("onTimer")) {
                    c = '\t';
                    break;
                }
                break;
            case -1335874424:
                if (str.equals("onTwist")) {
                    c = '\n';
                    break;
                }
                break;
            case -1332194002:
                if (str.equals("background")) {
                    c = 11;
                    break;
                }
                break;
            case -1291329255:
                if (str.equals("events")) {
                    c = '\f';
                    break;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    c = '\r';
                    break;
                }
                break;
            case -1228066334:
                if (str.equals("borderTopLeftRadius")) {
                    c = 14;
                    break;
                }
                break;
            case -1221029593:
                if (str.equals("height")) {
                    c = 15;
                    break;
                }
                break;
            case -1081309778:
                if (str.equals("margin")) {
                    c = 16;
                    break;
                }
                break;
            case -1044792121:
                if (str.equals("marginTop")) {
                    c = 17;
                    break;
                }
                break;
            case -1013407967:
                if (str.equals("onDown")) {
                    c = 18;
                    break;
                }
                break;
            case -933876756:
                if (str.equals("backgroundDrawable")) {
                    c = 19;
                    break;
                }
                break;
            case -925180581:
                if (str.equals("rotate")) {
                    c = 20;
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c = 21;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c = 22;
                    break;
                }
                break;
            case -806339567:
                if (str.equals("padding")) {
                    c = 23;
                    break;
                }
                break;
            case -681357156:
                if (str.equals("triggerFunc")) {
                    c = 24;
                    break;
                }
                break;
            case -289173127:
                if (str.equals("marginBottom")) {
                    c = 25;
                    break;
                }
                break;
            case -133587431:
                if (str.equals("minHeight")) {
                    c = 26;
                    break;
                }
                break;
            case 3355:
                if (str.equals("id")) {
                    c = 27;
                    break;
                }
                break;
            case 3176990:
                if (str.equals("i18n")) {
                    c = 28;
                    break;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    c = 29;
                    break;
                }
                break;
            case 87811796:
                if (str.equals("backgroundImageBlur")) {
                    c = 30;
                    break;
                }
                break;
            case 90130308:
                if (str.equals("paddingTop")) {
                    c = 31;
                    break;
                }
                break;
            case 94750088:
                if (str.equals("click")) {
                    c = ' ';
                    break;
                }
                break;
            case 105871684:
                if (str.equals("onTap")) {
                    c = '!';
                    break;
                }
                break;
            case 108285963:
                if (str.equals("ratio")) {
                    c = '\"';
                    break;
                }
                break;
            case 109250890:
                if (str.equals("scale")) {
                    c = '#';
                    break;
                }
                break;
            case 113126854:
                if (str.equals("width")) {
                    c = Typography.dollar;
                    break;
                }
                break;
            case 202355100:
                if (str.equals("paddingBottom")) {
                    c = '%';
                    break;
                }
                break;
            case 314070383:
                if (str.equals("animations")) {
                    c = Typography.amp;
                    break;
                }
                break;
            case 320386138:
                if (str.equals("onLoadMore")) {
                    c = '\'';
                    break;
                }
                break;
            case 333432965:
                if (str.equals("borderTopRightRadius")) {
                    c = '(';
                    break;
                }
                break;
            case 529642498:
                if (str.equals("overflow")) {
                    c = ')';
                    break;
                }
                break;
            case 581268560:
                if (str.equals("borderBottomLeftRadius")) {
                    c = '*';
                    break;
                }
                break;
            case 588239831:
                if (str.equals("borderBottomRightRadius")) {
                    c = '+';
                    break;
                }
                break;
            case 713848971:
                if (str.equals("paddingRight")) {
                    c = ',';
                    break;
                }
                break;
            case 722830999:
                if (str.equals("borderColor")) {
                    c = '-';
                    break;
                }
                break;
            case 737768677:
                if (str.equals("borderStyle")) {
                    c = '.';
                    break;
                }
                break;
            case 741115130:
                if (str.equals("borderWidth")) {
                    c = JsonPointer.SEPARATOR;
                    break;
                }
                break;
            case 843948038:
                if (str.equals("onExposure")) {
                    c = '0';
                    break;
                }
                break;
            case 975087886:
                if (str.equals("marginRight")) {
                    c = '1';
                    break;
                }
                break;
            case 1052832078:
                if (str.equals("translate")) {
                    c = '2';
                    break;
                }
                break;
            case 1087723621:
                if (str.equals("onAnimation")) {
                    c = '3';
                    break;
                }
                break;
            case 1118509956:
                if (str.equals("animation")) {
                    c = '4';
                    break;
                }
                break;
            case 1151851515:
                if (str.equals("animatorSet")) {
                    c = '5';
                    break;
                }
                break;
            case 1158381436:
                if (str.equals("onPullToRefresh")) {
                    c = '6';
                    break;
                }
                break;
            case 1287124693:
                if (str.equals(TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                    c = '7';
                    break;
                }
                break;
            case 1292595405:
                if (str.equals("backgroundImage")) {
                    c = '8';
                    break;
                }
                break;
            case 1301532860:
                if (str.equals("backgroundScale")) {
                    c = '9';
                    break;
                }
                break;
            case 1349188574:
                if (str.equals("borderRadius")) {
                    c = ':';
                    break;
                }
                break;
            case 1384173149:
                if (str.equals("rotateX")) {
                    c = ';';
                    break;
                }
                break;
            case 1384173150:
                if (str.equals("rotateY")) {
                    c = Typography.less;
                    break;
                }
                break;
            case 1384173151:
                if (str.equals("rotateZ")) {
                    c = '=';
                    break;
                }
                break;
            case 1490730380:
                if (str.equals("onScroll")) {
                    c = Typography.greater;
                    break;
                }
                break;
            case 1671308008:
                if (str.equals("disable")) {
                    c = '?';
                    break;
                }
                break;
            case 1685004456:
                if (str.equals("onLongTap")) {
                    c = '@';
                    break;
                }
                break;
            case 1941332754:
                if (str.equals(RemoteMessageConst.Notification.VISIBILITY)) {
                    c = 'A';
                    break;
                }
                break;
            case 1970934485:
                if (str.equals("marginLeft")) {
                    c = 'B';
                    break;
                }
                break;
            case 1997542747:
                if (str.equals("availability")) {
                    c = 'C';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                this.sj = com.byazt.brl.l.st(str2, true);
                break;
            case 1:
            case 6:
            case 7:
            case '\b':
            case '\t':
            case '\n':
            case 18:
            case '!':
            case '\'':
            case '0':
            case '3':
            case '6':
            case '>':
            case '@':
                ix(str, str2);
                break;
            case 2:
                this.st = true;
                this.oy = dm.st(this.ix, com.byazt.brl.l.st(str2, 0.0f));
                break;
            case 3:
                this.wd = true;
                this.qm = dm.st(this.ix, com.byazt.brl.l.st(str2, 0.0f));
                break;
            case 4:
                this.gi = dm.st(this.ix, str2);
                this.mp = true;
                break;
            case 5:
                this.g = com.byazt.brl.l.st(str2, 0.0f);
                break;
            case 11:
            case '7':
                if (com.byazt.brl.st.l(str2)) {
                    this.zh = true;
                    this.co = com.byazt.brl.st.ix(str2);
                    break;
                } else {
                    this.by = com.byazt.brl.st.st(str2, 0);
                    this.zh = false;
                    break;
                }
            case '\f':
                this.eu = com.byazt.dn.lg.st(this, str2);
                break;
            case '\r':
                this.eg = true;
                this.id = com.byazt.brl.l.st(str2, 1.0f);
                break;
            case 14:
                this.rt = dm.st(this.ix, str2);
                this.f3802a = true;
                break;
            case 15:
                if (TextUtils.equals(str2, "match_parent")) {
                    this.ax = -1.0f;
                } else if (TextUtils.equals(str2, "wrap_content")) {
                    this.ax = -2.0f;
                } else {
                    this.ax = dm.st(this.ix, str2);
                }
                this.tk = true;
                break;
            case 16:
                this.ek = dm.st(this.ix, str2);
                break;
            case 17:
                this.f = dm.st(this.ix, str2);
                this.x = true;
                break;
            case 19:
            case '8':
                this.j = str2;
                break;
            case 20:
                this.dv = true;
                this.uj = com.byazt.brl.l.st(str2, 0.0f);
                break;
            case 21:
                this.hu = true;
                this.wg = com.byazt.brl.l.st(str2, 0.0f);
                break;
            case 22:
                this.nb = true;
                this.vu = com.byazt.brl.l.st(str2, 0.0f);
                break;
            case 23:
                this.dw = dm.st(this.ix, str2);
                this.wy = true;
                break;
            case 24:
                this.gv = str2;
                break;
            case 25:
                this.q = dm.st(this.ix, str2);
                this.c = true;
                break;
            case 26:
                this.jf = com.byazt.brl.l.st(str2, 0.0f);
                break;
            case 27:
                this.v = str2;
                break;
            case 28:
                this.jr = com.byazt.brl.ix.st(str2, (JSONObject) null);
                break;
            case 29:
                this.sl = str2;
                break;
            case 30:
                float st = com.byazt.brl.l.st(str2, 0.0f);
                this.uh = st;
                if (st > 0.0f) {
                    this.tp = true;
                    break;
                }
                break;
            case 31:
                this.z = dm.st(this.ix, str2);
                this.vr = true;
                break;
            case ' ':
                this.or = str2;
                break;
            case '\"':
                this.ds = com.byazt.brl.l.st(str2, 0.0f);
                break;
            case '#':
                this.hu = true;
                this.nb = true;
                float[] l = com.byazt.iwb.k.l(str2);
                this.wg = l[0];
                this.vu = l[1];
                break;
            case '$':
                if (TextUtils.equals(str2, "match_parent")) {
                    this.t = -1.0f;
                } else if (TextUtils.equals(str2, "wrap_content")) {
                    this.t = -2.0f;
                } else {
                    this.t = dm.st(this.ix, str2);
                }
                this.hp = true;
                break;
            case '%':
                this.ab = dm.st(this.ix, str2);
                this.ut = true;
                break;
            case '&':
                List<com.byazt.iwb.l> st2 = com.byazt.iwb.k.st(str2, this.k);
                if (st2 != null && !st2.isEmpty()) {
                    this.n = new re(this.ix, this, st2);
                    break;
                }
                break;
            case '(':
                this.jz = dm.st(this.ix, str2);
                this.ja = true;
                break;
            case ')':
                this.ws = sl(str2);
                break;
            case '*':
                this.oj = dm.st(this.ix, str2);
                this.an = true;
                break;
            case '+':
                this.b = dm.st(this.ix, str2);
                this.nh = true;
                break;
            case ',':
                this.qj = dm.st(this.ix, str2);
                this.y = true;
                break;
            case '-':
                this.sp = com.byazt.brl.st.st(str2);
                break;
            case '.':
                this.px = str2;
                break;
            case '/':
                this.s = dm.st(this.ix, str2);
                break;
            case '1':
                this.iy = dm.st(this.ix, str2);
                this.p = true;
                break;
            case '2':
                this.st = true;
                this.wd = true;
                float[] l2 = com.byazt.iwb.k.l(str2);
                this.oy = dm.st(this.ix, l2[0]);
                this.qm = dm.st(this.ix, l2[1]);
                break;
            case '4':
                try {
                    this.aa = new com.byazt.iwb.st(this.ix, this, com.byazt.iwb.k.st(new JSONObject(str2), this.k));
                    break;
                } catch (JSONException e) {
                    com.byazt.hd.ax.st(e);
                    return;
                }
            case '5':
                this.zr = com.byazt.pvb.st.st(str2, this);
                break;
            case '9':
                this.zw = true;
                this.yq = v(str2);
                break;
            case ':':
                this.gu = dm.st(this.ix, str2);
                break;
            case ';':
                this.od = true;
                this.gh = com.byazt.brl.l.st(str2, 0.0f);
                break;
            case '<':
                this.qk = true;
                this.jn = com.byazt.brl.l.st(str2, 0.0f);
                break;
            case '=':
                this.ez = com.byazt.brl.l.st(str2, 0.0f);
                break;
            case '?':
                this.mj = com.byazt.brl.l.st(str2, false);
                break;
            case 'A':
                if (TextUtils.equals("visible", str2)) {
                    this.au = 0;
                } else if (TextUtils.equals("invisible", str2)) {
                    this.au = 4;
                } else if (TextUtils.equals("gone", str2) || TextUtils.equals("hidden", str2)) {
                    this.au = 8;
                }
                this.eb.setVisibility(this.au);
                break;
            case 'B':
                this.e = dm.st(this.ix, str2);
                this.i = true;
                break;
            case 'C':
                this.d = !TextUtils.equals(str2, "unavailable");
                break;
        }
    }

    @Override // com.byazt.gnl.k
    public void ix(int i, int i2, int i3, int i4) {
        com.byazt.pvb.t tVar = this.xb;
        if (tVar != null) {
            tVar.st(i, i2);
        }
        com.byazt.iwb.st stVar = this.aa;
        if (stVar != null) {
            stVar.st(i, i2);
        }
        re reVar = this.n;
        if (reVar != null) {
            reVar.st(i, i2);
        }
    }

    public l ix(l lVar) {
        return (lVar.ab() == null && (lVar instanceof st)) ? lVar : ix(lVar.ab());
    }

    @Deprecated
    public void st(int i, JSONObject jSONObject, e eVar) {
        JSONObject optJSONObject = jSONObject.optJSONObject("success");
        if (optJSONObject != null) {
            e eVar2 = new e();
            eVar2.st(optJSONObject);
            eVar2.st(this);
            eVar.st(eVar2);
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("fail");
        if (optJSONObject2 != null) {
            e eVar3 = new e();
            eVar3.st(optJSONObject2);
            eVar3.st(this);
            eVar.ix(eVar3);
        }
        eVar.st(jSONObject);
        this.yi.put(Integer.valueOf(i), eVar);
    }

    @Override // com.byazt.gnl.k
    public int[] st(int i, int i2) {
        if (this.ds > 0.0f) {
            if (this.hp) {
                int size = View.MeasureSpec.getSize(i);
                float f = this.ds;
                if (f != 0.0f) {
                    i2 = View.MeasureSpec.makeMeasureSpec((int) (size / f), 1073741824);
                }
            } else if (this.tk) {
                int size2 = View.MeasureSpec.getSize(i2);
                float f2 = this.ds;
                if (f2 != 0.0f) {
                    i = View.MeasureSpec.makeMeasureSpec((int) (size2 * f2), 1073741824);
                }
            }
        }
        if (this.fq != null && !this.hb) {
            this.hb = true;
        }
        return new int[]{i, i2};
    }

    @Override // com.byazt.gnl.k
    public void st(int i, int i2, int i3, int i4) {
        if (this.fq == null || this.oc) {
            return;
        }
        this.oc = true;
    }

    @Override // com.byazt.gnl.k
    public void st(Canvas canvas, com.byazt.pvb.eb ebVar) {
        com.byazt.pvb.t tVar = this.xb;
        if (tVar != null) {
            tVar.st(canvas, ebVar);
        }
    }

    @Override // com.byazt.gnl.k
    public void st(Canvas canvas) {
        if (this instanceof st) {
            return;
        }
        com.byazt.iwb.st stVar = this.aa;
        if (stVar != null) {
            stVar.st(canvas);
        }
        re reVar = this.n;
        if (reVar != null) {
            reVar.st(canvas);
        }
    }

    @Override // com.byazt.pvb.f.ix
    public void st(e eVar) {
        st<ViewGroup> stVar;
        l<T> k;
        if (eVar == null || eVar.l() == null) {
            return;
        }
        k.st stVar2 = this.pr;
        if (stVar2 != null) {
            stVar2.ix();
        }
        if (TextUtils.equals(eVar.l().optString("type"), "onDismiss")) {
            String optString = eVar.l().optString("nodeId");
            ix(8);
            this.mi = (st) ix(this);
            if (TextUtils.isEmpty(optString) || (stVar = this.mi) == null || (k = stVar.k(optString)) == null) {
                return;
            }
            k.ix(8);
        }
    }

    public void st(com.byazt.bp.st stVar) {
        this.r = stVar;
    }

    public void st(String str, Object... objArr) {
        List<com.byazt.mjh.ix> lg = lg(str);
        if (lg == null || lg.isEmpty()) {
            return;
        }
        for (com.byazt.mjh.ix ixVar : lg) {
            ixVar.st(this.eu);
            ixVar.st(objArr);
        }
    }

    public void st(com.byazt.pvb.re reVar) {
        com.byazt.dn.lg lgVar = this.eu;
        if (lgVar != null) {
            lgVar.st(reVar);
        }
    }

    public void st(mi miVar) {
        this.rh = miVar;
    }

    public void st(ax axVar) {
        com.byazt.dn.lg lgVar = this.eu;
        if (lgVar != null) {
            lgVar.st(axVar);
        }
        this.fh = axVar;
    }

    public void st(t tVar) {
        com.byazt.dn.lg lgVar = this.eu;
        if (lgVar != null) {
            lgVar.st(tVar);
        }
        this.gc = tVar;
    }
}
