package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    private static volatile p f11828a;

    /* renamed from: a, reason: collision with other field name */
    private Context f101a;

    /* renamed from: a, reason: collision with other field name */
    private List<n> f102a = new ArrayList();

    private p(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f101a = applicationContext;
        if (applicationContext == null) {
            this.f101a = context;
        }
    }

    public int a(String str) {
        synchronized (this.f102a) {
            try {
                n nVar = new n();
                nVar.f99a = str;
                if (this.f102a.contains(nVar)) {
                    for (n nVar2 : this.f102a) {
                        if (nVar2.equals(nVar)) {
                            return nVar2.f11826a;
                        }
                    }
                }
                return 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(String str) {
        synchronized (this.f102a) {
            try {
                n nVar = new n();
                nVar.f99a = str;
                if (this.f102a.contains(nVar)) {
                    Iterator<n> it = this.f102a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        n next = it.next();
                        if (nVar.equals(next)) {
                            nVar = next;
                            break;
                        }
                    }
                }
                nVar.f11826a++;
                this.f102a.remove(nVar);
                this.f102a.add(nVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c(String str) {
        synchronized (this.f102a) {
            try {
                n nVar = new n();
                nVar.f99a = str;
                if (this.f102a.contains(nVar)) {
                    this.f102a.remove(nVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static p a(Context context) {
        if (f11828a == null) {
            synchronized (p.class) {
                try {
                    if (f11828a == null) {
                        f11828a = new p(context);
                    }
                } finally {
                }
            }
        }
        return f11828a;
    }

    public synchronized String a(v vVar) {
        return this.f101a.getSharedPreferences("mipush_extra", 0).getString(vVar.name(), "");
    }

    public synchronized void a(v vVar, String str) {
        SharedPreferences sharedPreferences = this.f101a.getSharedPreferences("mipush_extra", 0);
        sharedPreferences.edit().putString(vVar.name(), str).apply();
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m187a(String str) {
        synchronized (this.f102a) {
            try {
                n nVar = new n();
                nVar.f11826a = 0;
                nVar.f99a = str;
                if (this.f102a.contains(nVar)) {
                    this.f102a.remove(nVar);
                }
                this.f102a.add(nVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m188a(String str) {
        synchronized (this.f102a) {
            try {
                n nVar = new n();
                nVar.f99a = str;
                return this.f102a.contains(nVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
