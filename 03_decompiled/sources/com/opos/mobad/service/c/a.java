package com.opos.mobad.service.c;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LruCache;
import com.opos.cmn.an.j.b;
import com.opos.mobad.b.a.ah;
import com.opos.mobad.b.a.ai;
import com.opos.mobad.service.g.b;
import java.io.IOException;
import okio.BufferedSource;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private Context f8670a;
    private ah.a b;
    private LruCache<String, C0963a> c = new LruCache<>(100);

    /* renamed from: com.opos.mobad.service.c.a$a, reason: collision with other inner class name */
    public static class C0963a {

        /* renamed from: a, reason: collision with root package name */
        private final boolean f8673a;
        private final long b;

        public C0963a(boolean z, long j) {
            this.f8673a = z;
            this.b = j;
        }
    }

    private void b(final String str) {
        if (this.b == null || TextUtils.isEmpty("https://adx.ads.heytapmobi.com/show/frequency/req/check")) {
            return;
        }
        b.b(new Runnable() { // from class: com.opos.mobad.service.c.a.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                T t;
                a aVar;
                String str2;
                int intValue;
                boolean z;
                b.C0970b a2 = com.opos.mobad.service.g.b.a(a.this.f8670a, "https://adx.ads.heytapmobi.com/show/frequency/req/check", a.this.b.a(com.opos.mobad.service.g.a.a(a.this.f8670a)).a(com.opos.mobad.service.g.a.a()).a(com.opos.mobad.service.g.a.b()).a(com.opos.mobad.service.g.a.b(a.this.f8670a)).c(str).b().b(), new b.a<ai>() { // from class: com.opos.mobad.service.c.a.1.1
                    @Override // com.opos.mobad.service.g.b.a
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public ai b(BufferedSource bufferedSource) throws IOException {
                        return ai.c.a(bufferedSource);
                    }
                });
                com.opos.cmn.an.f.a.b("StateManager", "refresh:" + a2.f8710a + "," + a2.c);
                if (a2.f8710a != 200 || (t = a2.c) == 0) {
                    return;
                }
                if (((ai) t).f.intValue() == 0) {
                    aVar = a.this;
                    str2 = str;
                    intValue = ((ai) a2.c).g.intValue();
                    z = true;
                } else {
                    if (((ai) a2.c).f.intValue() != 1035) {
                        return;
                    }
                    aVar = a.this;
                    str2 = str;
                    intValue = ((ai) a2.c).g.intValue();
                    z = false;
                }
                aVar.b(str2, z, intValue);
            }
        });
    }

    public synchronized void a(Context context, String str, String str2, int i, int i2) {
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                if (this.f8670a != null) {
                    return;
                }
                this.f8670a = context;
                this.b = new ah.a().a(str).b(str2).a(Integer.valueOf(i)).b(Integer.valueOf(i2)).d(context.getPackageName());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, boolean z, int i) {
        com.opos.cmn.an.f.a.b("StateManager", "update, " + str + ", " + z + "," + i);
        this.c.put(str, new C0963a(z, SystemClock.elapsedRealtime() + ((long) i)));
    }

    private void a(String str, C0963a c0963a) {
        if (c0963a == null || a(c0963a)) {
            b(str);
        }
    }

    public void a(String str, boolean z, int i) {
        b(str, z, i);
    }

    private boolean a(C0963a c0963a) {
        return c0963a == null || SystemClock.elapsedRealtime() >= c0963a.b;
    }

    public boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        C0963a c0963a = this.c.get(str);
        if (c0963a == null) {
            b(str);
            return true;
        }
        if (c0963a.f8673a) {
            a(str, c0963a);
            return true;
        }
        if (!a(c0963a)) {
            return false;
        }
        b(str);
        return true;
    }
}
