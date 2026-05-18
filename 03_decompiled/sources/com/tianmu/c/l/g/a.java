package com.tianmu.c.l.g;

import android.os.Handler;
import com.tianmu.biz.utils.k0;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class a extends d {
    private Handler b;

    /* renamed from: com.tianmu.c.l.g.a$a, reason: collision with other inner class name */
    public class RunnableC1090a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final int f10692a;
        final String b;
        final a c;

        public RunnableC1090a(a aVar, int i, String str) {
            this.c = aVar;
            this.f10692a = i;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.a(this.f10692a, this.b);
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final a f10693a;

        public b(a aVar) {
            this.f10693a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f10693a.a();
        }
    }

    public a(Handler handler) {
        this.b = handler;
    }

    public abstract void a();

    public abstract void a(int i, String str);

    @Override // com.tianmu.c.l.g.d
    public void a(String str, String str2, Map<String, List<String>> map) {
    }

    @Override // com.tianmu.http.listener.SimpleHttpListener, com.tianmu.http.listener.HttpListener
    public final void onRequestFailed(int i, String str) {
        if (k0.e()) {
            a(i, str);
            return;
        }
        Handler handler = this.b;
        if (handler != null) {
            handler.post(new RunnableC1090a(this, i, str));
        }
    }

    @Override // com.tianmu.http.listener.SimpleHttpListener, com.tianmu.http.listener.HttpListener
    public void onRequestSuccess(String str) {
        Handler handler = this.b;
        if (handler != null) {
            handler.post(new b(this));
        }
    }
}
