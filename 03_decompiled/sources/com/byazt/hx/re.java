package com.byazt.hx;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.byazt.bgw.IDownloadFileUriProvider;
import com.byazt.bgw.IDownloadListener;
import com.byazt.bgw.ax;
import com.byazt.bgw.f;
import com.byazt.bgw.t;
import com.byazt.bgw.wy;
import com.byazt.bgw.x;
import com.byazt.juy.q;
import com.byazt.oqj.EnqueueType;
import com.byazt.wmm.AdBaseConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 108, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {

    /* renamed from: a, reason: collision with root package name */
    public boolean f3791a;
    public String aa;
    public boolean ab;
    public String an;
    public boolean au;
    public IDownloadListener ax;
    public wy b;
    public String c;
    public String d;
    public List<com.byazt.yon.l> dm;
    public long dw;
    public String eb;
    public String ek;
    public com.byazt.juy.mi f;
    public q g;
    public boolean gi;
    public com.byazt.gxl.re gu;
    public boolean i;
    public Context ix;
    public boolean iy;
    public JSONObject ja;
    public com.byazt.nmb.st jf;
    public boolean jz;
    public List<String> k;
    public String l;
    public String mi;
    public int[] n;
    public f oj;
    public boolean p;
    public int px;
    public com.byazt.juy.dm q;
    public String re;
    public IDownloadFileUriProvider rt;
    public int s;
    public long sp;
    public Activity st;
    public IDownloadListener t;
    public x tp;
    public boolean ut;
    public boolean vr;
    public String wy;
    public String x;
    public boolean y;
    public int yq;
    public int z;
    public ax zw;
    public boolean lg = true;
    public boolean m = false;
    public boolean v = true;
    public boolean sl = false;
    public String e = AdBaseConstants.MIME_APK;
    public int qj = 5;
    public boolean mp = true;
    public EnqueueType by = EnqueueType.ENQUEUE_NONE;
    public int j = 150;
    public boolean uh = true;
    public List<t> nh = new ArrayList();
    public boolean ds = true;
    public boolean o = true;

    public re(@NonNull Context context, @NonNull String str) {
        this.ix = context.getApplicationContext();
        this.l = str;
    }

    public int a() {
        return this.s;
    }

    public int ab() {
        return this.j;
    }

    public boolean an() {
        return this.o;
    }

    public String au() {
        return this.an;
    }

    public com.byazt.nmb.st ax() {
        return this.jf;
    }

    public boolean b() {
        return this.f3791a;
    }

    public EnqueueType by() {
        return this.by;
    }

    public boolean c() {
        return this.ab;
    }

    public f d() {
        return this.oj;
    }

    public boolean dm() {
        return this.sl;
    }

    public List<String> ds() {
        return this.k;
    }

    public String dw() {
        return this.wy;
    }

    public com.byazt.juy.mi e() {
        return this.f;
    }

    public boolean eb() {
        return this.lg;
    }

    public com.byazt.juy.dm ek() {
        return this.q;
    }

    public boolean f() {
        return this.p;
    }

    public String g() {
        return this.x;
    }

    public Activity getActivity() {
        return this.st;
    }

    public Context getContext() {
        return this.ix;
    }

    public boolean gi() {
        return this.mp;
    }

    public IDownloadFileUriProvider gu() {
        return this.rt;
    }

    public long i() {
        return this.dw;
    }

    public String ix() {
        return this.eb;
    }

    public boolean iy() {
        return this.i;
    }

    public boolean j() {
        return this.gi;
    }

    public long ja() {
        return this.sp;
    }

    public String jf() {
        return this.c;
    }

    public String jz() {
        return this.d;
    }

    public List<com.byazt.yon.l> k() {
        return this.dm;
    }

    public String l() {
        return this.mi;
    }

    public IDownloadListener lg() {
        return this.t;
    }

    public IDownloadListener m() {
        return this.ax;
    }

    public boolean mi() {
        return this.v;
    }

    public boolean mp() {
        return this.vr;
    }

    public String nh() {
        return this.aa;
    }

    public JSONObject o() {
        return this.ja;
    }

    public List<t> oj() {
        return this.nh;
    }

    public int p() {
        return this.qj;
    }

    public boolean px() {
        return this.ds;
    }

    public int q() {
        return this.px;
    }

    public boolean qj() {
        return this.y;
    }

    public boolean re() {
        return this.m;
    }

    public wy rt() {
        return this.b;
    }

    public int[] s() {
        return this.n;
    }

    public String sl() {
        return this.e;
    }

    public boolean sp() {
        return this.au;
    }

    public String st() {
        return this.l;
    }

    public boolean t() {
        return this.iy;
    }

    public ax tp() {
        return this.zw;
    }

    public x uh() {
        return this.tp;
    }

    public boolean ut() {
        return this.jz;
    }

    public String v() {
        return this.ek;
    }

    public boolean vr() {
        return this.uh;
    }

    public int wy() {
        return this.yq;
    }

    public int x() {
        return this.z;
    }

    public boolean y() {
        return this.ut;
    }

    public String yq() {
        return this.re;
    }

    public q z() {
        return this.g;
    }

    public com.byazt.gxl.re zw() {
        return this.gu;
    }

    public re ax(boolean z) {
        this.gi = z;
        return this;
    }

    public re dm(String str) {
        this.c = str;
        return this;
    }

    public re e(boolean z) {
        this.ds = z;
        return this;
    }

    public re eb(String str) {
        this.ek = str;
        return this;
    }

    public re ek(boolean z) {
        this.au = z;
        return this;
    }

    public re ix(String str) {
        this.re = str;
        return this;
    }

    public re k(String str) {
        this.d = str;
        return this;
    }

    public re l(@NonNull String str) {
        this.mi = str;
        return this;
    }

    public re lg(String str) {
        this.wy = str;
        return this;
    }

    public re m(boolean z) {
        this.y = z;
        return this;
    }

    public re mi(String str) {
        this.x = str;
        return this;
    }

    public re re(String str) {
        this.e = str;
        return this;
    }

    public re sl(boolean z) {
        this.ut = z;
        return this;
    }

    public void st(int i) {
        this.px = i;
    }

    public re t(boolean z) {
        this.uh = z;
        return this;
    }

    public re v(boolean z) {
        this.vr = z;
        return this;
    }

    public re dm(boolean z) {
        this.jz = z;
        return this;
    }

    public re eb(boolean z) {
        this.i = z;
        return this;
    }

    public re ix(boolean z) {
        this.m = z;
        return this;
    }

    public re k(boolean z) {
        this.iy = z;
        return this;
    }

    public re l(boolean z) {
        this.sl = z;
        return this;
    }

    public re lg(boolean z) {
        this.mp = z;
        return this;
    }

    public re m(String str) {
        this.aa = str;
        return this;
    }

    public re mi(boolean z) {
        this.ab = z;
        return this;
    }

    public re re(boolean z) {
        this.p = z;
        return this;
    }

    public re st(String str) {
        this.eb = str;
        return this;
    }

    public re v(String str) {
        this.an = str;
        return this;
    }

    public re eb(int i) {
        this.yq = i;
        return this;
    }

    public re ix(int i) {
        this.qj = i;
        return this;
    }

    public re k(int i) {
        this.j = i;
        return this;
    }

    public re l(int i) {
        this.z = i;
        return this;
    }

    public re re(int i) {
        this.s = i;
        return this;
    }

    public re st(List<com.byazt.yon.l> list) {
        this.dm = list;
        return this;
    }

    public re ix(List<String> list) {
        this.k = list;
        return this;
    }

    public re st(boolean z) {
        this.lg = z;
        return this;
    }

    public re st(IDownloadListener iDownloadListener) {
        this.t = iDownloadListener;
        return this;
    }

    public re st(long j) {
        this.dw = j;
        return this;
    }

    public re st(EnqueueType enqueueType) {
        this.by = enqueueType;
        return this;
    }

    public re st(IDownloadFileUriProvider iDownloadFileUriProvider) {
        this.rt = iDownloadFileUriProvider;
        return this;
    }

    public re st(f fVar) {
        this.oj = fVar;
        return this;
    }

    public re st(JSONObject jSONObject) {
        this.ja = jSONObject;
        return this;
    }

    public re st(t tVar) {
        synchronized (this.nh) {
            if (tVar != null) {
                try {
                    if (!this.nh.contains(tVar)) {
                        this.nh.add(tVar);
                        return this;
                    }
                } finally {
                }
            }
            return this;
        }
    }
}
