package com.autonavi.extra;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private List<a> f3500a = new ArrayList();

    public final void a() {
        synchronized (b.class) {
            try {
                List<a> list = this.f3500a;
                if (list != null) {
                    list.add(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (b.class) {
            try {
                Iterator<a> it = this.f3500a.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (b.class) {
            try {
                Iterator<a> it = this.f3500a.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (b.class) {
            try {
                Iterator<a> it = this.f3500a.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        synchronized (b.class) {
            try {
                Iterator<a> it = this.f3500a.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        synchronized (b.class) {
            try {
                Iterator<a> it = this.f3500a.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                this.f3500a.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String g() {
        String stringBuffer;
        synchronized (b.class) {
            try {
                StringBuffer stringBuffer2 = new StringBuffer();
                for (a aVar : this.f3500a) {
                    if (aVar != null) {
                        String a2 = aVar.a();
                        if (!TextUtils.isEmpty(a2)) {
                            stringBuffer2.append(a2);
                            if (!a2.endsWith(";")) {
                                stringBuffer2.append(";");
                            }
                        }
                    }
                }
                stringBuffer = stringBuffer2.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return stringBuffer;
    }

    public final void h() {
        synchronized (b.class) {
            try {
                Iterator<a> it = this.f3500a.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i() {
        synchronized (b.class) {
            try {
                Iterator<a> it = this.f3500a.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object j() {
        Object b;
        synchronized (b.class) {
            try {
                for (a aVar : this.f3500a) {
                    if (aVar != null && (b = aVar.b()) != null) {
                        return b;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
