package com.tianmu.c.d;

import android.os.Handler;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.tianmu.ad.base.BaseAdListener;
import com.tianmu.ad.error.TianmuError;
import com.tianmu.biz.utils.f0;
import com.tianmu.biz.utils.f1;
import com.tianmu.biz.utils.o;
import com.tianmu.c.b.b.a;
import com.tianmu.c.b.b.b;
import com.tianmu.c.d.f;
import com.tianmu.c.p.r;
import com.tianmu.config.ErrorConfig;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class e<K extends f, T extends com.tianmu.c.b.b.b, R extends BaseAdListener<T>, E extends com.tianmu.c.b.b.a<R>> implements i, BaseAdListener<T> {

    /* renamed from: a, reason: collision with root package name */
    private Handler f10563a;
    protected E b;
    protected boolean d;
    protected boolean e;
    protected boolean f;
    protected String g;
    protected com.tianmu.c.j.f h;
    protected int i;
    protected String j;
    private boolean m;
    private int n;
    private String o;
    private TianmuError c = new TianmuError();
    protected Map<T, K> k = new HashMap();
    protected Runnable l = new a(this);

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final e f10564a;

        public a(e eVar) {
            this.f10564a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f10564a.a(ErrorConfig.AD_FAILED_TIME_OUT, ErrorConfig.MSG_AD_FAILED_TIME_OUT);
            f0.b("广告位获取超时：" + this.f10564a.g);
            this.f10564a.p();
        }
    }

    public e(E e, Handler handler) {
        this.b = e;
        this.o = e.getAdType();
        this.f10563a = handler;
        w();
    }

    private void t() {
        if (o.b() || com.tianmu.apilib.adapter.a.a.b().a() || this.m || 1 != this.n) {
            return;
        }
        a(com.tianmu.c.p.h.a().a(this.o));
    }

    private void u() {
        TianmuError tianmuError = this.c;
        if (tianmuError != null) {
            tianmuError.release();
            this.c = null;
        }
    }

    private void v() {
        Map<T, K> map = this.k;
        if (map != null) {
            map.clear();
            this.k = null;
        }
    }

    private void w() {
        if (this.f10563a == null || this.l == null || com.tianmu.biz.utils.d.b(this.b)) {
            return;
        }
        this.f10563a.postDelayed(this.l, this.b.getTimeout());
    }

    public abstract K a();

    public void a(int i, int i2, boolean z) {
        com.tianmu.c.c.g.a("winFail", this.i, g(), i2, i, z);
    }

    public com.tianmu.c.j.f b() {
        return this.h;
    }

    public Map<T, K> c() {
        return this.k;
    }

    public String d() {
        if (e() != null) {
            return e().getAdType();
        }
        return null;
    }

    public E e() {
        return this.b;
    }

    public String f() {
        return this.g;
    }

    public String g() {
        return this.j;
    }

    public boolean h() {
        if (b() != null) {
            return b().m();
        }
        return false;
    }

    public boolean i() {
        return this.d;
    }

    public boolean j() {
        Map<T, K> map = this.k;
        return map != null && map.size() > 0;
    }

    public void k() {
        try {
            if (!r.L().u() || r.L().B() || r.L().q()) {
                t();
            } else {
                r.L().F();
            }
        } catch (Exception unused) {
        }
    }

    public void l() {
        if (j() || i() || com.tianmu.biz.utils.d.b(this.b)) {
            return;
        }
        try {
            if (com.tianmu.biz.utils.d.b(this.b)) {
                return;
            }
            k();
            com.tianmu.c.c.g.a(d(), f(), "request", this.i, this.j);
            this.b.requestAdInfo();
        } catch (Throwable th) {
            th.printStackTrace();
            a(new TianmuError(ErrorConfig.AD_FAILED_GET_AD_EXCEPTION, ErrorConfig.MSG_AD_FAILED_GET_AD_EXCEPTION));
        }
    }

    public boolean m() {
        return true;
    }

    public boolean n() {
        return true;
    }

    public void o() {
    }

    @Override // com.tianmu.ad.base.BaseAdListener
    public void onAdClick(T t) {
        if (!j() || t == null) {
            return;
        }
        K k = this.k.get(t);
        if (k != null && !k.a()) {
            k.a(true);
            com.tianmu.c.c.g.a(d(), f(), "click", 1, this.j);
            k();
        }
        if (com.tianmu.biz.utils.d.a(this.b) && b(t)) {
            this.b.getListener().onAdClick(t);
        }
    }

    @Override // com.tianmu.ad.base.BaseAdListener
    public void onAdClose(T t) {
        K k;
        if (!j() || i() || t == null || (k = this.k.get(t)) == null || k.b()) {
            return;
        }
        k.b(true);
        o();
        k();
        if (com.tianmu.biz.utils.d.a(this.b)) {
            this.b.getListener().onAdClose(t);
        }
        if (m()) {
            q();
        }
    }

    @Override // com.tianmu.ad.base.BaseAdListener
    public void onAdExpose(T t) {
        K k;
        if (!j() || t == null || (k = this.k.get(t)) == null || k.c()) {
            return;
        }
        k.c(true);
        com.tianmu.c.c.g.a(d(), f(), CommonConstant.ReqAccessTokenParam.DISPLAY_LABEL, 1, this.j);
        k();
        if (com.tianmu.biz.utils.d.a(this.b)) {
            this.b.getListener().onAdExpose(t);
        }
    }

    @Override // com.tianmu.ad.base.BaseAdListener
    public void onAdFailed(TianmuError tianmuError) {
        a(tianmuError);
    }

    public void p() {
        r();
        if (i()) {
            return;
        }
        this.d = true;
        if (com.tianmu.biz.utils.d.a(this.b)) {
            this.b.getListener().onAdFailed(this.c);
        }
        if (n()) {
            q();
        }
    }

    public void q() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.d = true;
        try {
            this.b = null;
            this.l = null;
            u();
            v();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void r() {
        Runnable runnable;
        Handler handler = this.f10563a;
        if (handler == null || (runnable = this.l) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
    }

    public void s() {
        com.tianmu.c.c.g.a(d(), f(), "winNotice", 1, g());
    }

    private boolean b(T t) {
        return t.getAdData().Z() || t.getAdData().M().c() <= 0;
    }

    public void a(int i, String str) {
        TianmuError tianmuError = this.c;
        if (tianmuError != null) {
            tianmuError.setCode(i);
            this.c.setError(str);
        }
    }

    public void a(TianmuError tianmuError) {
        r();
        if (tianmuError != null) {
            com.tianmu.c.c.g.a(d(), f(), com.alipay.sdk.util.e.f2397a, this.i, this.j, tianmuError);
        }
        if (com.tianmu.biz.utils.d.a(this.b)) {
            this.b.getListener().onAdFailed(tianmuError);
        }
    }

    public void a(com.tianmu.c.j.f fVar, int i) {
        if (fVar == null) {
            onAdFailed(new TianmuError(ErrorConfig.AD_FAILED_AD_FAILED_PLATFORM_POS_IDS_EMPTY, ErrorConfig.MSG_AD_FAILED_AD_FAILED_PLATFORM_POS_IDS_EMPTY));
            q();
            return;
        }
        if (this.e || this.f) {
            return;
        }
        this.h = fVar;
        this.e = true;
        String g = fVar.g();
        this.g = g;
        TianmuError tianmuError = this.c;
        if (tianmuError != null) {
            tianmuError.setPosId(g);
        }
        this.n = fVar.c();
        if (i < 1) {
            this.i = 1;
        } else if (i > 3) {
            this.i = 3;
        } else {
            this.i = i;
        }
        a(f1.a());
        r.L().n();
        r.L().a();
        l();
    }

    public void a(String str) {
        this.j = str;
    }

    public void a(boolean z) {
        this.m = z;
    }

    public boolean a(T t) {
        try {
            return this.k.get(t).c();
        } catch (Exception unused) {
            return false;
        }
    }
}
