package cn.fly.tcp;

import android.text.TextUtils;
import cn.fly.commons.f;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.utils.j;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static volatile b f1313a;
    private volatile String c;
    private volatile boolean e;
    private volatile String f;
    private volatile boolean b = false;
    private byte[] d = new byte[0];

    private b() {
    }

    public void b() {
        if (this.b) {
            cn.fly.tcp.a.c.a().b("MclGlobal already initialized");
        } else {
            new j() { // from class: cn.fly.tcp.b.1
                @Override // cn.fly.tools.utils.j
                public void a() throws Throwable {
                    cn.fly.tcp.a.c.a().b("MclGlobal init: start");
                    b.this.f();
                    b.this.b = true;
                    cn.fly.tcp.a.c.a().b("MclGlobal init: done");
                }
            }.start();
        }
    }

    public String c() {
        if (TextUtils.isEmpty(this.c)) {
            cn.fly.tcp.a.c.a().b("WARNING: getDuidQuick got null!");
        }
        return this.c;
    }

    public boolean d() {
        return this.e;
    }

    public String e() {
        return this.f;
    }

    public String f() {
        HashMap<String, Object> b;
        if (TextUtils.isEmpty(this.c)) {
            synchronized (this.d) {
                try {
                    if (TextUtils.isEmpty(this.c) && (b = f.b(null)) != null) {
                        this.c = (String) b.get(NetCommunicator.KEY_DUID);
                        this.e = ((Boolean) b.get("isModified")).booleanValue();
                        this.f = (String) b.get("duidPrevious");
                        cn.fly.tcp.a.c.a().b("MC Global -> duid: " + this.c + ", duidPre: " + this.f + ", isModified: " + this.e);
                    }
                } finally {
                }
            }
        }
        return this.c;
    }

    public static b a() {
        if (f1313a == null) {
            synchronized (b.class) {
                try {
                    if (f1313a == null) {
                        f1313a = new b();
                    }
                } finally {
                }
            }
        }
        return f1313a;
    }
}
