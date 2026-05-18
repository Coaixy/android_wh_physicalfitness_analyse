package com.tianmu.f.d;

import android.os.Handler;
import android.text.TextUtils;
import com.tianmu.http.listener.HttpListener;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a extends com.tianmu.f.d.b implements Runnable {
    private final Handler h;
    private final HttpListener i;
    private final Map<HttpListener, List<WeakReference<Future<?>>>> j;
    private String k;

    /* renamed from: com.tianmu.f.d.a$a, reason: collision with other inner class name */
    public class RunnableC1132a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final a f11127a;

        public RunnableC1132a(a aVar) {
            this.f11127a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11127a.i.onRequestStart();
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final a f11128a;

        public b(a aVar) {
            this.f11128a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = this.f11128a;
            int i = aVar.c;
            HttpListener httpListener = aVar.i;
            if (i != -2001) {
                a aVar2 = this.f11128a;
                httpListener.onRequestFailed(aVar2.c, aVar2.e);
                return;
            }
            a aVar3 = this.f11128a;
            int i2 = aVar3.c;
            String str = aVar3.e;
            com.tianmu.f.b.a aVar4 = aVar3.f;
            httpListener.onRequestFailed(i2, str, aVar4 == null ? "" : aVar4.f());
        }
    }

    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final String f11129a;
        final a b;

        public c(a aVar, String str) {
            this.b = aVar;
            this.f11129a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.i.onRequestSuccess(this.f11129a);
            a aVar = this.b;
            if (aVar.f11130a) {
                HttpListener httpListener = aVar.i;
                String str = this.f11129a;
                a aVar2 = this.b;
                httpListener.onRequestSuccess(str, aVar2.g, aVar2.k);
            }
        }
    }

    public a(Handler handler, com.tianmu.f.b.a aVar, Map<HttpListener, List<WeakReference<Future<?>>>> map, HttpListener httpListener, String str) {
        super(aVar);
        this.h = handler;
        this.j = map;
        this.i = httpListener;
        this.k = str;
    }

    private void c() {
        if (b()) {
            this.h.post(new b(this));
        }
    }

    private void d() {
        if (b()) {
            this.h.post(new RunnableC1132a(this));
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        d();
        String a2 = a();
        if (this.d == 200 || !TextUtils.isEmpty(a2)) {
            a(a2);
        } else {
            c();
        }
    }

    private void a(String str) {
        if (b()) {
            this.h.post(new c(this, str));
        }
    }

    private boolean b() {
        HttpListener httpListener;
        Map<HttpListener, List<WeakReference<Future<?>>>> map;
        return (this.h == null || (httpListener = this.i) == null || (map = this.j) == null || map.get(httpListener) == null) ? false : true;
    }
}
