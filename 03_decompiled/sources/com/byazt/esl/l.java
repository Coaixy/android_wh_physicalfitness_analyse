package com.byazt.esl;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.bru.eb;
import com.byazt.hd.ax;
import com.byazt.ls.k;
import com.byazt.per.re;
import com.byazt.tuv.dm;
import com.byazt.tuv.lg;
import com.byazt.tuv.m;
import com.byazt.uj.mi;
import com.byazt.uj.sl;
import com.byazt.ys.jf;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.gromore.R;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 291, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class l extends k implements Comparable<l> {

    /* renamed from: a, reason: collision with root package name */
    public String f3786a;
    public long ab;
    public String an;
    public int ax;
    public String b;
    public double by;
    public boolean c;
    public String ca;
    public volatile boolean co;
    public String dm;
    public String dw;
    public String e;
    public lg eb;
    public String eg;
    public int ek;
    public volatile boolean eu;
    public String ez;
    public double f;
    public String g;
    public int gh;
    public boolean gi;
    public String hu;
    public int i;
    public String id;
    public dm ix;
    public String iy;
    public double j;
    public String ja;
    public double jf;
    public int jn;
    public int jz;
    public eb k;
    public com.byazt.bru.ix l;
    public String lg;
    public com.byazt.pz.st lk;
    public String m;
    public re mi;
    public String mp;
    public int n;
    public String nb;
    public boolean nh;
    public String od;
    public int oj;
    public int oy;
    public String qj;
    public String qk;
    public String qm;
    public com.byazt.lfw.st re;
    public String rh;
    public String rt;
    public int s;
    public int sl;
    public com.byazt.tuv.ix st;
    public int t;
    public int tf;
    public int uj;
    public Map<String, Object> ut;
    public String v;
    public Map<String, String> vr;
    public boolean vz;
    public int w;
    public long wd;
    public String wg;
    public st ws;
    public String wy;
    public int x;
    public String y;
    public String yi;
    public int yq;
    public String z;
    public boolean zh;
    public List<String> q = new ArrayList();
    public int p = -1;
    public int uh = 1;
    public int tp = 1;
    public int zw = 1;
    public int gu = 1;
    public volatile boolean sp = false;
    public volatile boolean px = false;
    public volatile boolean au = false;
    public volatile boolean ds = false;
    public final Map<String, Object> d = new jf();
    public boolean o = false;
    public boolean aa = false;
    public boolean vu = false;
    public String el = "1";
    public Map<String, Object> dv = new HashMap();
    public Map<String, Object> mj = new ConcurrentHashMap();

    public interface st {
        void st();

        void st(l lVar);
    }

    public String a() {
        return this.hu;
    }

    public int aa() {
        return this.p;
    }

    public boolean ab() {
        if (this.sp) {
            return true;
        }
        this.sp = true;
        return false;
    }

    public int af() {
        return 0;
    }

    public boolean an() {
        return this.eu;
    }

    @Override // com.byazt.ls.k
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        return null;
    }

    public String au() {
        return this.yi;
    }

    public void ax(String str) {
        this.hu = str;
    }

    public String b() {
        return this.nb;
    }

    public String by() {
        return this.an;
    }

    public int c() {
        return this.tf;
    }

    public double ca() {
        return this.by;
    }

    public String ce() {
        return null;
    }

    public boolean co() {
        return this.jn == 2;
    }

    public String d() {
        return this.ca;
    }

    public com.byazt.tuv.eb dm() {
        return null;
    }

    public String ds() {
        return TextUtils.isEmpty(this.rh) ? this.yi : this.rh;
    }

    public boolean dv() {
        return this.jn == 100;
    }

    public int dw() {
        return this.n;
    }

    public void e() {
    }

    public void eb(String str) {
        this.b = str;
    }

    public abstract boolean eb();

    public int eg() {
        return this.gh;
    }

    public void ek(String str) {
        this.el = str;
    }

    public double el() {
        if (!co()) {
            return this.jf;
        }
        if (ca() < 0.0d) {
            return 0.0d;
        }
        return ca();
    }

    public long er() {
        return 0L;
    }

    public boolean eu() {
        int i = this.jn;
        return i == 0 || i == 100;
    }

    public Map<String, String> ez() {
        return this.vr;
    }

    public void f(String str) {
        this.ca = str;
    }

    public com.byazt.uj.eb fh() {
        return null;
    }

    public String fi() {
        return this.dm;
    }

    public String fq() {
        return null;
    }

    public boolean g() {
        return false;
    }

    public boolean gc() {
        return this.vu;
    }

    public String gh() {
        return this.mp;
    }

    public boolean gi() {
        return this.aa;
    }

    public String gu() {
        return this.qk;
    }

    public String gv() {
        return this.g;
    }

    public int h() {
        return this.x;
    }

    public int hb() {
        return this.ax;
    }

    public boolean hp() {
        return (this instanceof com.byazt.iz.ix) || (this instanceof com.byazt.odn.l);
    }

    public boolean hu() {
        return this.jn == 3;
    }

    public boolean i() {
        return this.vz;
    }

    public Map<String, Object> id() {
        return this.ut;
    }

    public mi ix(Dialog dialog, Integer[] numArr) {
        return null;
    }

    public void iy() {
    }

    public String j() {
        return this.b;
    }

    public boolean ja() {
        return this.co;
    }

    public String jf() {
        return this.wg;
    }

    public sl jm() {
        return null;
    }

    public String jn() {
        return this.y;
    }

    public re jr() {
        return this.mi;
    }

    public void jx() {
    }

    public final Map<String, Object> jz() {
        return this.dv;
    }

    public int k() {
        return -1;
    }

    public void l() {
    }

    public View lg() {
        return null;
    }

    public String lk() {
        return this.v;
    }

    public View m() {
        return null;
    }

    public String mi() {
        return null;
    }

    public String mj() {
        return this.m;
    }

    public boolean mp() {
        if (this.au) {
            return true;
        }
        this.au = true;
        return false;
    }

    public int n() {
        return this.i;
    }

    public boolean nb() {
        return this.jn == 0;
    }

    public final long nh() {
        return this.wd;
    }

    public int nx() {
        return this.ek;
    }

    public boolean o() {
        return this.c;
    }

    public boolean oc() {
        return false;
    }

    public int od() {
        return this.jn;
    }

    public String oj() {
        return this.od;
    }

    public int or() {
        return this.sl;
    }

    public long ow() {
        return 0L;
    }

    public String oy() {
        return this.id;
    }

    public void p(int i) {
    }

    public String pr() {
        return this.lg;
    }

    public String px() {
        return this.rh;
    }

    public void q(String str) {
        this.ez = str;
    }

    public boolean qj() {
        return this.o;
    }

    public int qk() {
        return this.uj;
    }

    public boolean qm() {
        if (!TextUtils.isEmpty(this.qj) || !TextUtils.isEmpty(this.z) || this.ab > 0 || !TextUtils.isEmpty(this.wy)) {
            return true;
        }
        Map<String, String> map = this.vr;
        return ((map == null || map.size() <= 0) && TextUtils.isEmpty(this.mp) && TextUtils.isEmpty(this.y) && TextUtils.isEmpty(this.od)) ? false : true;
    }

    public double r() {
        return 0.0d;
    }

    public void re(String str) {
        this.f3786a = str;
    }

    public double rh() {
        return this.j;
    }

    public String rt() {
        return this.eg;
    }

    public Map<String, Object> s() {
        return this.mj;
    }

    public boolean sj() {
        return this.zh;
    }

    public void sl(String str) {
        this.od = str;
    }

    public String sp() {
        return this.el;
    }

    public mi st(Activity activity) {
        return null;
    }

    public void t(String str) {
        this.nb = str;
    }

    public int tf() {
        return this.w;
    }

    public com.byazt.uj.k tk() {
        return null;
    }

    public int tp() {
        return this.jz;
    }

    public String u() {
        return this.e;
    }

    public boolean uh() {
        return false;
    }

    public String uj() {
        return this.wy;
    }

    public Bitmap us() {
        return null;
    }

    public void ut(String str) {
    }

    public void v() {
    }

    public st vf() {
        return this.ws;
    }

    public boolean vr() {
        return this.nh;
    }

    public long vu() {
        return this.ab;
    }

    public String vz() {
        return this.qj;
    }

    public double w() {
        try {
        } catch (NumberFormatException e) {
            ax.st(e);
        }
        if (co()) {
            if (ca() < 0.0d) {
                return 0.0d;
            }
            return ca();
        }
        if (wd() || hu()) {
            return this.jf * Double.valueOf(this.el).doubleValue();
        }
        return this.jf;
    }

    public boolean wd() {
        return this.jn == 1;
    }

    public String wg() {
        return this.z;
    }

    public List<String> ws() {
        return this.q;
    }

    public boolean wy() {
        if (this.px) {
            return true;
        }
        this.px = true;
        return false;
    }

    public int x() {
        return this.oy;
    }

    public double xb() {
        return this.f;
    }

    public int y() {
        return this.s;
    }

    public String yi() {
        return co() ? ca() < 0.0d ? "-1" : String.valueOf(ca()) : String.valueOf(w());
    }

    public String yq() {
        return this.f3786a;
    }

    public int yx() {
        return this.yq;
    }

    public Map<String, Object> z() {
        return this.d;
    }

    public String zh() {
        return co() ? rh() < 0.0d ? "-1" : String.valueOf(rh()) : String.valueOf(w());
    }

    public int zr() {
        return this.t;
    }

    public int zw() {
        return this.oj;
    }

    public void ax(int i) {
        this.x = i;
    }

    public void c(String str) {
        this.mp = str;
    }

    public void dm(int i) {
        this.gu = i;
    }

    public void dw(String str) {
        this.y = str;
    }

    public void e(String str) {
        this.rh = str;
    }

    public void eb(int i) {
        this.jz = i;
    }

    public void ek(int i) {
        this.jn = i;
    }

    public void f(int i) {
        this.sl = i;
    }

    public void g(String str) {
        this.id = str;
    }

    public void gi(String str) {
        this.m = str;
    }

    public void i(String str) {
        this.qj = str;
    }

    public void ix() {
    }

    public void iy(String str) {
        this.yi = str;
    }

    public void jf(String str) {
        this.dw = str;
    }

    public void k(int i) {
        this.s = i;
    }

    public void l(int i) {
        this.n = i;
    }

    public void lg(int i) {
        this.uh = i;
    }

    public void m(boolean z) {
    }

    public void mi(String str) {
        this.rt = str;
    }

    public String p() {
        return this.qm;
    }

    public void q(int i) {
        this.t = i;
    }

    public void qj(String str) {
        this.v = str;
    }

    public void re(int i) {
        this.oj = i;
    }

    public void sl(int i) {
        this.p = i;
    }

    public void st() {
    }

    public void t(int i) {
        this.w = i;
    }

    public String ut() {
        return this.ja;
    }

    public void v(String str) {
        this.eg = str;
    }

    public final boolean vr(String str) {
        Integer re = re();
        return re.intValue() == 1 ? !com.byazt.jkx.st.st().st(str, this) : re.intValue() == 2;
    }

    public void x(String str) {
        this.wy = str;
    }

    public void y(String str) {
        this.g = str;
    }

    public void z(String str) {
        this.e = str;
    }

    public void ab(String str) {
        this.iy = str;
    }

    public com.byazt.bru.ix ax() {
        return this.l;
    }

    public int dm(String str) {
        if (TextUtils.equals(str, this.rt)) {
            return this.zw;
        }
        return this.uh;
    }

    public void e(int i) {
        this.uj = i;
    }

    public void eb(boolean z) {
        this.co = z;
    }

    public com.byazt.lfw.st ek() {
        return this.re;
    }

    public void f() {
        this.st = null;
        this.ix = null;
        this.l = null;
    }

    public void g(int i) {
        this.yq = i;
    }

    public void i(int i) {
        this.ek = i;
    }

    public void ix(Activity activity) {
    }

    public void iy(int i) {
        this.gh = i;
    }

    public void jf(int i) {
        this.ax = i;
    }

    public void k(boolean z) {
        this.nh = z;
    }

    public void l(boolean z) {
        this.o = z;
    }

    public int lg(String str) {
        if (TextUtils.equals(str, this.rt)) {
            return this.gu;
        }
        return this.tp;
    }

    public void m(int i) {
        this.tp = i;
    }

    public void mi(int i) {
        this.zw = i;
    }

    public void mp(String str) {
        this.lg = str;
    }

    public void p(String str) {
        this.z = str;
    }

    public com.byazt.pz.st q() {
        return this.lk;
    }

    public void re(boolean z) {
        this.eu = z;
    }

    public com.byazt.tuv.ix sl() {
        return this.st;
    }

    public void st(Activity activity, Object obj, String str) {
    }

    public dm t() {
        return this.ix;
    }

    public void v(int i) {
        this.i = i;
    }

    public void wy(String str) {
        this.dm = str;
    }

    public void eb(Map<String, String> map) {
        this.vr = map;
    }

    public void ix(Map<String, Object> map) {
    }

    public void k(String str) {
        this.an = str;
    }

    public void l(Map<String, Object> map) {
        if (map != null) {
            this.d.putAll(map);
        }
    }

    public void m(String str) {
        this.qk = str;
    }

    public void mi(boolean z) {
        this.c = z;
    }

    public Integer re() {
        return 1;
    }

    public void st(Dialog dialog, Integer[] numArr) {
    }

    public void v(boolean z) {
        this.vu = z;
    }

    public void ix(String str) {
        this.qm = str;
    }

    public void k(Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        this.dv.putAll(map);
    }

    public void l(String str) {
        this.ja = str;
    }

    public void st(Bitmap bitmap, int i) {
    }

    public void dm(boolean z) {
        this.gi = z;
    }

    public void ix(int i) {
        this.tf = i;
    }

    public void l(double d) {
        this.j = d;
    }

    public void lg(boolean z) {
        this.zh = z;
    }

    public void st(ViewGroup viewGroup) {
    }

    public void ix(boolean z) {
        this.aa = z;
    }

    public void k(double d) {
        this.f = d;
    }

    public void st(ViewGroup viewGroup, Activity activity) {
    }

    public void ix(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        this.mj.put(str, obj);
    }

    public void st(com.byazt.ai.st stVar) {
    }

    public void st(com.byazt.ob.l lVar) {
    }

    public void ix(long j) {
        this.ab = j;
    }

    public void st(com.byazt.pll.ix ixVar) {
    }

    public void ix(double d) {
        this.by = d;
    }

    public void st(com.byazt.pll.l lVar) {
    }

    public void ix(View view) {
        if (view != null) {
            try {
                ViewParent parent = view.getParent();
                if (parent == null || !(parent instanceof ViewGroup)) {
                    return;
                }
                ((ViewGroup) parent).removeView(view);
            } catch (Exception e) {
                ax.st(e);
            }
        }
    }

    public void st(Map<String, Object> map) {
    }

    public void st(String str) {
        this.wg = str;
    }

    public void st(boolean z) {
        this.vz = z;
    }

    public void st(int i) {
        this.oy = i;
    }

    private void ix(@NonNull ViewGroup viewGroup) {
        try {
            if (viewGroup.getChildCount() == 0) {
                return;
            }
            int i = 0;
            if (tf() != 3 && (viewGroup.getChildAt(0) instanceof ViewGroup)) {
                ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(0);
                if (!MediationConstant.TT_GDT_NATIVE_ROOT_VIEW_TAG.equals(viewGroup2.getTag(R.id.tt_mediation_gdt_developer_view_root_tag_key))) {
                    if (MediationConstant.TT_GDT_NATIVE_ROOT_VIEW_TAG.equals(viewGroup2.getTag(2114387452))) {
                    }
                }
                viewGroup.removeView(viewGroup2);
                int i2 = 0;
                while (i2 < viewGroup2.getChildCount()) {
                    View childAt = viewGroup2.getChildAt(i2);
                    if (childAt == null || (!MediationConstant.TT_GDT_NATIVE_VIEW_TAG.equals(childAt.getTag(R.id.tt_mediation_gdt_developer_view_tag_key)) && !MediationConstant.TT_GDT_NATIVE_VIEW_TAG.equals(childAt.getTag(2114387451)))) {
                        i2++;
                    }
                    viewGroup2.removeView(childAt);
                    viewGroup.addView(childAt, childAt.getLayoutParams());
                }
            }
            if (tf() == 2 || !(viewGroup.getChildAt(0) instanceof ViewGroup)) {
                return;
            }
            ViewGroup viewGroup3 = (ViewGroup) viewGroup.getChildAt(0);
            if (MediationConstant.TT_ADMOB_NATIVE_VIEW_ROOT_TAG.equals(viewGroup3.getTag(R.id.tt_mediation_admob_developer_view_root_tag_key))) {
                viewGroup.removeView(viewGroup3);
                while (i < viewGroup3.getChildCount()) {
                    View childAt2 = viewGroup3.getChildAt(i);
                    if (childAt2 != null) {
                        Object tag = childAt2.getTag(R.id.tt_mediation_admob_developer_view_tag_key);
                        if ((tag instanceof String) && tag.equals(MediationConstant.TT_ADMOB_NATIVE_VIEW_TAG)) {
                            viewGroup3.removeView(childAt2);
                            viewGroup.addView(childAt2, childAt2.getLayoutParams());
                        }
                    }
                    i++;
                }
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    public void st(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        this.dv.put(str, obj);
    }

    public final void st(long j) {
        if (this.wd == 0) {
            this.wd = j;
        }
    }

    public void st(double d) {
        this.jf = d;
    }

    public void st(List<String> list) {
        if (list != null) {
            this.q.addAll(list);
        }
    }

    private void st(ViewGroup viewGroup, m mVar) {
        ix(viewGroup);
        View findViewById = viewGroup.findViewById(R.id.tt_mediation_mtg_ad_choice);
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        if (mVar != null) {
            st(viewGroup.findViewById(mVar.sl));
        }
    }

    public void st(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, List<View> list4, View view) {
        st(viewGroup, (m) null);
    }

    public void st(@NonNull Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, m mVar, List<View> list4) {
        if (list3 != null) {
            if (list2 == null) {
                list2 = new ArrayList<>();
            }
            list2.addAll(list3);
        }
        st(viewGroup, mVar);
    }

    public void st(View view) {
        if (view != null) {
            view.setVisibility(0);
            if (view instanceof ViewGroup) {
                ((ViewGroup) view).removeAllViews();
            } else if (view instanceof ImageView) {
                ((ImageView) view).setImageDrawable(null);
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public int compareTo(l lVar) {
        if (lVar == null || this.gh > lVar.eg()) {
            return 1;
        }
        if (this.gh < lVar.eg()) {
            return -1;
        }
        if (this.uj > lVar.qk()) {
            return 1;
        }
        return this.uj < lVar.qk() ? -1 : 0;
    }

    public void st(lg lgVar) {
        this.eb = lgVar;
    }

    public void st(eb ebVar) {
        this.k = ebVar;
    }

    public void st(com.byazt.tuv.ix ixVar) {
        this.st = ixVar;
    }

    public void st(dm dmVar) {
        this.ix = dmVar;
    }

    public void st(final com.byazt.bru.ix ixVar) {
        if (ixVar != null) {
            this.l = new com.byazt.bru.ix() { // from class: com.byazt.esl.l.1
                @Override // com.byazt.bru.ix
                public void ix() {
                    com.byazt.orw.eb.l(new Runnable() { // from class: com.byazt.esl.l.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            ixVar.ix();
                        }
                    });
                }

                @Override // com.byazt.bru.ix
                public void st() {
                    com.byazt.orw.eb.l(new Runnable() { // from class: com.byazt.esl.l.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ixVar.st();
                        }
                    });
                }

                @Override // com.byazt.bru.ix
                public void ix(final long j, final long j2, @Nullable final String str, @Nullable final String str2) {
                    com.byazt.orw.eb.l(new Runnable() { // from class: com.byazt.esl.l.1.5
                        @Override // java.lang.Runnable
                        public void run() {
                            ixVar.ix(j, j2, str, str2);
                        }
                    });
                }

                @Override // com.byazt.bru.ix
                public void st(final long j, final long j2, final int i, final int i2, @Nullable final String str, @Nullable final String str2) {
                    com.byazt.orw.eb.l(new Runnable() { // from class: com.byazt.esl.l.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            ixVar.st(j, j2, i, i2, str, str2);
                        }
                    });
                }

                @Override // com.byazt.bru.ix
                public void st(final long j, final long j2, @Nullable final String str, @Nullable final String str2) {
                    com.byazt.orw.eb.l(new Runnable() { // from class: com.byazt.esl.l.1.4
                        @Override // java.lang.Runnable
                        public void run() {
                            ixVar.st(j, j2, str, str2);
                        }
                    });
                }

                @Override // com.byazt.bru.ix
                public void st(final long j, @Nullable final String str, @Nullable final String str2) {
                    com.byazt.orw.eb.l(new Runnable() { // from class: com.byazt.esl.l.1.6
                        @Override // java.lang.Runnable
                        public void run() {
                            ixVar.st(j, str, str2);
                        }
                    });
                }

                @Override // com.byazt.bru.ix
                public void st(@Nullable final String str, @Nullable final String str2) {
                    com.byazt.orw.eb.l(new Runnable() { // from class: com.byazt.esl.l.1.7
                        @Override // java.lang.Runnable
                        public void run() {
                            ixVar.st(str, str2);
                        }
                    });
                }
            };
        }
    }

    public void st(com.byazt.lfw.st stVar) {
        this.re = stVar;
    }

    public void st(re reVar) {
        this.mi = reVar;
    }

    public void st(Activity activity, com.byazt.pz.st stVar) {
        this.lk = stVar;
    }

    public void st(st stVar) {
        this.ws = stVar;
    }
}
