package com.tianmu.c.p;

import android.app.Application;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.tianmu.TianmuSDK;
import com.tianmu.ad.error.TianmuError;
import com.tianmu.biz.bean.MockBean;
import com.tianmu.biz.utils.b0;
import com.tianmu.biz.utils.f0;
import com.tianmu.biz.utils.k0;
import com.tianmu.biz.utils.r0;
import com.tianmu.biz.utils.s0;
import com.tianmu.c.p.k;
import com.tianmu.config.ErrorConfig;
import com.tianmu.config.TianmuInitConfig;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class r {
    private static r x;

    /* renamed from: a, reason: collision with root package name */
    private com.tianmu.c.j.m f10770a;
    private boolean b;
    private boolean c;
    private boolean d;
    private boolean f;
    private com.tianmu.c.j.b g;
    private long h;
    private int i;
    private boolean o;
    private boolean p;
    private boolean q;
    private MockBean v;
    private boolean w;
    private TianmuError e = new TianmuError(ErrorConfig.SDK_UNINITIALIZED, ErrorConfig.MSG_SDK_UNINITIALIZED);
    private Handler j = new Handler(Looper.getMainLooper());
    private final List<com.tianmu.biz.listener.c> k = new ArrayList();
    private boolean l = false;
    private boolean m = false;
    private boolean n = false;
    private boolean r = false;
    private boolean s = false;
    private boolean t = false;
    private boolean u = false;

    public class a extends com.tianmu.c.l.g.f {
        final r d;

        /* renamed from: com.tianmu.c.p.r$a$a, reason: collision with other inner class name */
        public class C1098a implements k.b {

            /* renamed from: a, reason: collision with root package name */
            final a f10771a;

            public C1098a(a aVar) {
                this.f10771a = aVar;
            }

            @Override // com.tianmu.c.p.k.b
            public void a() {
                this.f10771a.d.J();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(r rVar, Handler handler) {
            super(handler);
            this.d = rVar;
        }

        @Override // com.tianmu.c.l.g.f
        public void a() {
            f0.a("init data request success... use local data");
            this.d.d = false;
            this.d.s = true;
            o.h().e();
            this.d.N();
            if (this.d.B()) {
                this.d.F();
            }
            this.d.Q();
            this.d.u = false;
        }

        @Override // com.tianmu.c.l.g.f
        public void a(com.tianmu.c.j.m mVar) {
            f0.a("init data request success...");
            this.d.d = false;
            this.d.s = true;
            o.h().e();
            this.d.a(mVar, false);
            this.d.N();
            if (this.d.B()) {
                this.d.F();
            }
            this.d.Q();
            this.d.u = false;
            s.i().c();
        }

        @Override // com.tianmu.c.l.g.f
        public void a(boolean z, int i, String str) {
            f0.a("init data request failed--> code : " + i + ", error : " + str);
            if (i == -1003 && o.h().d() && o.h().b() > 0) {
                o.h().g();
                this.d.J();
            } else {
                this.d.d = z;
                this.d.a(new TianmuError(i, str));
                this.d.u = false;
                k.b().a(new C1098a(this));
            }
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final r f10772a;

        public b(r rVar) {
            this.f10772a = rVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f10772a.l) {
                return;
            }
            this.f10772a.T();
            this.f10772a.l = true;
        }
    }

    public class c extends com.tianmu.c.l.g.a {
        final r c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(r rVar, Handler handler) {
            super(handler);
            this.c = rVar;
        }

        @Override // com.tianmu.c.l.g.a
        public void a() {
        }

        @Override // com.tianmu.c.l.g.a
        public void a(int i, String str) {
            if (i == -1003 && o.h().d() && o.h().a() > 0) {
                o.h().f();
                this.c.T();
            }
        }
    }

    public class d extends com.tianmu.c.l.g.b {
        final r c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(r rVar, Handler handler) {
            super(handler);
            this.c = rVar;
        }

        @Override // com.tianmu.c.l.g.b
        public void a() {
        }

        @Override // com.tianmu.c.l.g.b
        public void a(int i, String str) {
        }

        @Override // com.tianmu.c.l.g.b
        public void a(com.tianmu.c.j.b bVar) {
            this.c.g = bVar;
        }
    }

    public class e implements com.tianmu.biz.listener.g {

        /* renamed from: a, reason: collision with root package name */
        final r f10773a;

        public e(r rVar) {
            this.f10773a = rVar;
        }

        @Override // com.tianmu.biz.listener.g
        public void a(int i, String str) {
            r.L().a(new TianmuError(i, str));
        }

        @Override // com.tianmu.biz.listener.g
        public void b() {
            this.f10773a.m();
        }
    }

    private r() {
    }

    private void I() {
        this.m = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        com.tianmu.c.c.e.a(new a(this, this.j), this.p);
    }

    private void K() {
        if (this.l) {
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new b(this), 600L);
    }

    public static r L() {
        if (x == null) {
            synchronized (r.class) {
                try {
                    if (x == null) {
                        x = new r();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return x;
    }

    private void M() {
        com.tianmu.c.j.b b2 = com.tianmu.biz.utils.b.b();
        if (b2 != null) {
            this.g = b2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        if (this.m) {
            return;
        }
        U();
        this.m = true;
    }

    private void O() {
        this.c = false;
        if (this.b) {
            return;
        }
        this.b = true;
        try {
            TianmuSDK.getInstance().callInitSuccess();
            List<com.tianmu.biz.listener.c> list = this.k;
            if (list == null || list.size() <= 0) {
                return;
            }
            for (int i = 0; i < this.k.size(); i++) {
                this.k.get(i).onInitFinished();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void P() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        if (this.f10770a == null) {
            return;
        }
        v.a().a(this.f10770a);
    }

    private void R() {
        String processName;
        if (this.t) {
            return;
        }
        this.t = true;
        if (Build.VERSION.SDK_INT < 28 || this.n) {
            return;
        }
        this.n = true;
        processName = Application.getProcessName();
        String c2 = k0.c(TianmuSDK.getInstance().getContext());
        if (TextUtils.isEmpty(processName) || processName.equals(c2)) {
            return;
        }
        try {
            WebView.setDataDirectorySuffix(processName);
        } catch (Exception unused) {
        }
    }

    private void S() {
        if (s0.a().a("tm_is_use_package_strategy")) {
            f0.a("strategy---> getTianmuPackageName isUse");
            s0.a().a("tm_is_use_package_strategy", false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T() {
        com.tianmu.c.c.f.a(new c(this, this.j));
    }

    private void U() {
        com.tianmu.c.c.c.a(new d(this, this.j));
    }

    public boolean A() {
        com.tianmu.c.j.m mVar = this.f10770a;
        return mVar != null && mVar.d() == 1;
    }

    public boolean B() {
        com.tianmu.c.j.j d2 = d();
        if (d2 != null) {
            return d2.j();
        }
        return true;
    }

    public boolean C() {
        return this.o;
    }

    public boolean D() {
        com.tianmu.c.j.m mVar = this.f10770a;
        if (mVar != null) {
            return mVar.n();
        }
        return false;
    }

    public boolean E() {
        com.tianmu.c.j.m mVar = this.f10770a;
        if (mVar != null) {
            return mVar.o();
        }
        return true;
    }

    public void F() {
        com.tianmu.c.j.m mVar = this.f10770a;
        if (mVar == null || this.r) {
            return;
        }
        this.r = true;
        String f = mVar.f();
        this.f = "11.11".equals(f);
        com.tianmu.c.j.j a2 = this.f10770a.a();
        if (a2 != null) {
            h.a().a(a2);
            s0.a().a("tm_request_header_ctl", a2.l());
        }
        if (a2 != null) {
            h.a().c(f);
            h.a().a(this.f10770a.a().b(), this.f10770a.a().a());
        }
    }

    public void G() {
        s.i().a(new e(this));
    }

    public void H() {
        TianmuInitConfig config = TianmuSDK.getInstance().getConfig();
        if (config == null || !config.isSandbox()) {
            com.tianmu.biz.utils.j.b(config.isDebug(), config.isFlag());
        } else {
            f0.a("is sandbox model open");
            com.tianmu.biz.utils.j.a(config.isDebug(), config.isFlag());
        }
    }

    public String b(String str, String str2) {
        com.tianmu.c.j.b bVar = this.g;
        return bVar != null ? bVar.b(str, str2) : "";
    }

    public com.tianmu.c.j.j d() {
        com.tianmu.c.j.m mVar = this.f10770a;
        if (mVar == null) {
            return null;
        }
        return mVar.a();
    }

    @Nullable
    public long e() {
        if (this.f10770a != null) {
            return r0.c() * 60000;
        }
        return 0L;
    }

    @Nullable
    public List<String> f() {
        com.tianmu.c.j.b bVar = this.g;
        if (bVar == null) {
            return null;
        }
        return bVar.a();
    }

    public int g() {
        com.tianmu.c.j.m mVar = this.f10770a;
        if (mVar == null) {
            return 0;
        }
        return mVar.e();
    }

    public int h() {
        com.tianmu.c.j.m mVar = this.f10770a;
        if (mVar != null) {
            return mVar.g();
        }
        return 2;
    }

    public TianmuError i() {
        return this.e;
    }

    public MockBean j() {
        return this.v;
    }

    public String k() {
        com.tianmu.c.j.m mVar = this.f10770a;
        if (mVar == null) {
            return null;
        }
        return mVar.h();
    }

    public String l() {
        com.tianmu.c.j.m mVar = this.f10770a;
        if (mVar != null) {
            String m = mVar.m();
            if (!TextUtils.isEmpty(m)) {
                return m;
            }
        }
        TianmuInitConfig config = TianmuSDK.getInstance().getConfig();
        if (config != null) {
            String wXAppId = config.getWXAppId();
            if (!TextUtils.isEmpty(wXAppId)) {
                return wXAppId;
            }
        }
        return "";
    }

    public void m() {
        this.u = true;
        K();
        com.tianmu.c.j.m c2 = b0.c();
        this.p = c2 != null;
        a(c2, true);
        M();
        J();
        com.tianmu.biz.utils.r.a(TianmuSDK.getInstance().getContext());
    }

    public void n() {
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.h;
        if (j <= 0 || currentTimeMillis - j <= 259200000) {
            return;
        }
        b();
        I();
        J();
    }

    public boolean o() {
        return this.f10770a != null;
    }

    public void p() {
        f0.a("TianmuSDK Version : " + TianmuSDK.getInstance().getSdkVersion());
        s.i().f();
        H();
        R();
        P();
        L().G();
    }

    public boolean q() {
        return this.r;
    }

    public boolean r() {
        return this.q;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0022, code lost:
    
        if (r0 != null) goto L5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x000c, code lost:
    
        if (r0 != null) goto L5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:?, code lost:
    
        return r0.isCanUseOaid();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean s() {
        /*
            r3 = this;
            com.tianmu.TianmuSDK r0 = com.tianmu.TianmuSDK.getInstance()
            com.tianmu.config.TianmuInitConfig r0 = r0.getConfig()
            com.tianmu.c.j.m r1 = r3.f10770a
            if (r1 != 0) goto L13
            if (r0 == 0) goto L30
        Le:
            boolean r0 = r0.isCanUseOaid()
            goto L31
        L13:
            int r1 = r1.j()
            if (r1 == 0) goto L30
            com.tianmu.c.j.m r1 = r3.f10770a
            int r1 = r1.j()
            r2 = 1
            if (r1 != r2) goto L25
            if (r0 == 0) goto L30
            goto Le
        L25:
            com.tianmu.c.j.m r0 = r3.f10770a
            int r0 = r0.j()
            r1 = 2
            if (r0 != r1) goto L30
            r0 = r2
            goto L31
        L30:
            r0 = 0
        L31:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.c.p.r.s():boolean");
    }

    public boolean t() {
        com.tianmu.c.j.m mVar = this.f10770a;
        return mVar != null && mVar.j() == 2;
    }

    public boolean u() {
        return this.s;
    }

    public boolean v() {
        return this.c;
    }

    public boolean w() {
        return this.b;
    }

    public boolean x() {
        return this.u;
    }

    public boolean y() {
        return this.w;
    }

    public boolean z() {
        return this.d;
    }

    public com.tianmu.c.j.f a(String str) {
        com.tianmu.c.j.m mVar = this.f10770a;
        if (mVar == null || mVar.i() == null) {
            return null;
        }
        return this.f10770a.i().get(str);
    }

    public void b() {
        this.i = 0;
    }

    public boolean c() {
        return this.f;
    }

    public String a(String str, String str2) {
        com.tianmu.c.j.b bVar = this.g;
        return bVar != null ? bVar.a(str, str2) : "";
    }

    public void a() {
        if (g() <= 0) {
            return;
        }
        int i = this.i + 1;
        this.i = i;
        if (i >= g()) {
            b();
            J();
        }
    }

    public void a(TianmuError tianmuError) {
        this.c = true;
        if (tianmuError == null) {
            tianmuError = new TianmuError(-1000, ErrorConfig.MSG_INIT_ERROR);
        }
        this.e = tianmuError;
        try {
            f0.b(this.e.toString());
            TianmuSDK.getInstance().callFailed(this.e);
            List<com.tianmu.biz.listener.c> list = this.k;
            if (list == null || list.size() <= 0) {
                return;
            }
            for (int i = 0; i < this.k.size(); i++) {
                this.k.get(i).a();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(com.tianmu.biz.listener.c cVar) {
        if (cVar != null) {
            this.k.add(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.tianmu.c.j.m mVar, boolean z) {
        if (mVar == null) {
            f0.a("initData---> initData is null, isLocalData : " + z);
            return;
        }
        if (!a(mVar)) {
            a(new TianmuError(ErrorConfig.AD_FAILED_SHA1_CHECK_ILLEGAL_FAILED, ErrorConfig.ERROR_MEGA_SHA1_CHECK_ILLEGAL));
            return;
        }
        this.h = System.currentTimeMillis();
        H();
        f0.a("initData---> initData is not null, isLocalData : " + z);
        f0.a("privacy----> privacy is " + TianmuSDK.getInstance().getConfig().isAgreePrivacyStrategy());
        S();
        this.f10770a = mVar;
        O();
    }

    public <T extends com.tianmu.biz.listener.c> void a(List<T> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.k.removeAll(list);
    }

    public void a(boolean z) {
        this.q = z;
    }

    private boolean a(com.tianmu.c.j.m mVar) {
        String a2 = r0.a(TianmuSDK.getInstance().getContext());
        String k = mVar.k();
        String l = mVar.l();
        if (TextUtils.isEmpty(a2) || TextUtils.isEmpty(k)) {
            return false;
        }
        if (!a2.equals(k.toUpperCase())) {
            if (!a2.equals(l.toUpperCase())) {
                return false;
            }
            f0.a("当前为测试SHA1，上线记得使用正式签名");
        }
        return true;
    }
}
