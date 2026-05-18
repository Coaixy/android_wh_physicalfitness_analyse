package com.miui.zeus.mimo.sdk;

import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class s {
    public static volatile s c = null;
    public static boolean d = false;

    /* renamed from: a, reason: collision with root package name */
    public q f6860a;
    public HashMap<String, o> b = new HashMap<>();

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f6861a;

        public a(String str) {
            this.f6861a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            s.this.f6860a.a(this.f6861a, (String) null);
        }
    }

    public s() {
        b();
    }

    public static s a() {
        if (c == null) {
            synchronized (s.class) {
                try {
                    if (c == null) {
                        c = new s();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public o b(String str) {
        return this.b.get(str);
    }

    public boolean a(String str) {
        d = false;
        o8.i.execute(new a(str));
        return true;
    }

    public void b() {
        this.f6860a = new q(p8.f6839a);
    }

    public void a(String str, int i) {
        o oVar = this.b.get(str);
        if (oVar == null) {
            oVar = new o(i, 0);
        } else {
            oVar.b = i;
        }
        this.b.put(str, oVar);
    }
}
