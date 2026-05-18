package com.baidu.mobads.sdk.internal;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.baidu.mobads.sdk.api.IXAdContainerFactory;
import com.huawei.hms.framework.common.BundleUtil;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class aa {

    /* renamed from: a, reason: collision with root package name */
    private static final String f3506a = "LoadRemoteDex";
    private static aa i;
    private IXAdContainerFactory b;
    private bp c;
    private Runnable f;
    private Context g;
    private boolean k;
    private int d = 5000;
    private Handler e = new Handler(Looper.getMainLooper());
    private bv h = bv.a();
    private AtomicBoolean j = new AtomicBoolean(false);

    public interface a {

        /* renamed from: a, reason: collision with root package name */
        public static final int f3507a = 1;
        public static final int b = 2;

        void onFailure();

        void onSuccess();
    }

    private aa() {
    }

    private void f() {
        this.j.set(true);
        if (ao.a()) {
            h();
        } else {
            g();
        }
    }

    private void g() {
        synchronized (aa.class) {
            try {
                bp bpVar = new bp(Class.forName(z.aQ, true, getClass().getClassLoader()), this.g);
                this.c = bpVar;
                this.b = bpVar.a();
                k();
            } catch (Exception unused) {
                a("反射调用remote失败");
            }
        }
    }

    private void h() {
        this.f = new ab(this);
        j();
        if (h.f3610a == null) {
            synchronized (cb.class) {
                try {
                    if (h.f3610a == null) {
                        h.f3610a = new cb(this.g);
                    }
                } finally {
                }
            }
        }
        if (this.b != null) {
            k();
            return;
        }
        if (h.f3610a == null) {
            this.h.a(f3506a, "BaiduXAdSDKContext.mApkLoader == null,not load apk");
            return;
        }
        this.h.a(f3506a, "start load apk");
        try {
            h.f3610a.a(new ac(this));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void i() {
        Runnable runnable = this.f;
        if (runnable != null) {
            this.e.removeCallbacks(runnable);
        }
        this.f = null;
    }

    private void j() {
        Runnable runnable = this.f;
        if (runnable != null) {
            this.e.postDelayed(runnable, this.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        this.j.set(false);
        bn.a(this.g);
        i();
        s.a().a(1);
        cp.a(this.g).b();
        cp.a(this.g).a();
    }

    public IXAdContainerFactory c() {
        if (this.g == null) {
            return null;
        }
        if (this.b == null && !this.j.get()) {
            f();
        }
        return this.b;
    }

    public String d() {
        if (this.b == null) {
            return "";
        }
        return BundleUtil.UNDERLINE_TAG + this.b.getRemoteVersion();
    }

    public boolean e() {
        return this.k;
    }

    public Context b() {
        return this.g;
    }

    public static aa a() {
        if (i == null) {
            synchronized (aa.class) {
                try {
                    if (i == null) {
                        i = new aa();
                    }
                } finally {
                }
            }
        }
        return i;
    }

    public void a(Context context, a aVar) {
        if (context == null) {
            this.h.c(f3506a, "init Context is null,error");
            return;
        }
        this.g = context.getApplicationContext();
        s.a().a(aVar);
        if (this.b != null) {
            k();
        } else {
            if (this.j.get()) {
                return;
            }
            f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        this.h.a(f3506a, "加载dex失败原因=" + str);
        this.j.set(false);
        i();
        s.a().a(2);
    }
}
