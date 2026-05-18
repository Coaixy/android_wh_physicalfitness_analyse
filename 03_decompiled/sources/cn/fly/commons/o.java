package cn.fly.commons;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    private static o f1280a;
    private HashMap<String, Object> b;

    private o() {
        HashMap<String, Object> c = c();
        this.b = c;
        if (c == null) {
            this.b = new HashMap<>();
        }
        ArrayList<FlyProduct> b = ad.b();
        if (b == null || b.isEmpty()) {
            return;
        }
        Iterator<FlyProduct> it = b.iterator();
        while (it.hasNext()) {
            FlyProduct next = it.next();
            if (!this.b.containsKey(next.getProductTag())) {
                this.b.put(next.getProductTag(), 0);
            }
        }
    }

    public static o a() {
        if (f1280a == null) {
            synchronized (o.class) {
                try {
                    if (f1280a == null) {
                        f1280a = new o();
                    }
                } finally {
                }
            }
        }
        return f1280a;
    }

    private HashMap<String, Object> c() {
        try {
            return ae.b().g();
        } catch (Throwable unused) {
            return null;
        }
    }

    public HashMap<String, Object> b() {
        return this.b;
    }

    public void a(FlyProduct flyProduct, int i) {
        if (flyProduct != null) {
            this.b.put(flyProduct.getProductTag(), Integer.valueOf(i));
            a(this.b);
        }
    }

    private void a(HashMap<String, Object> hashMap) {
        try {
            ae.b().a(hashMap);
        } catch (Throwable unused) {
        }
    }

    public static String a(String str) {
        return C1257r.a(str, 99);
    }
}
