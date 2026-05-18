package com.opos.cmn.biz.monitor.a;

import android.os.SystemClock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private b f7305a;
    private int b;
    private int c;
    private InterfaceC0846a f;
    private volatile long d = -1;
    private volatile long e = -1;
    private Object g = new Object();

    /* renamed from: com.opos.cmn.biz.monitor.a.a$a, reason: collision with other inner class name */
    public interface InterfaceC0846a {
        void a();

        void b();
    }

    public interface b {
        void a(InterfaceC0846a interfaceC0846a);
    }

    public a(b bVar, int i, int i2) {
        this.f7305a = bVar;
        this.b = i;
        this.c = i2;
    }

    public void a() {
        if (this.d <= 0 || this.b <= SystemClock.elapsedRealtime() - this.d) {
            if (this.e <= 0 || this.c <= SystemClock.elapsedRealtime() - this.e) {
                synchronized (this.g) {
                    try {
                        if (this.d <= 0 || this.b <= SystemClock.elapsedRealtime() - this.d) {
                            if (this.e <= 0 || this.c <= SystemClock.elapsedRealtime() - this.e) {
                                this.d = SystemClock.elapsedRealtime();
                                this.e = -1L;
                                InterfaceC0846a interfaceC0846a = new InterfaceC0846a() { // from class: com.opos.cmn.biz.monitor.a.a.1
                                    @Override // com.opos.cmn.biz.monitor.a.a.InterfaceC0846a
                                    public void a() {
                                        a.this.a(this);
                                    }

                                    @Override // com.opos.cmn.biz.monitor.a.a.InterfaceC0846a
                                    public void b() {
                                        a.this.a(this);
                                    }
                                };
                                this.f = interfaceC0846a;
                                this.f7305a.a(interfaceC0846a);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(InterfaceC0846a interfaceC0846a) {
        if (interfaceC0846a != this.f) {
            return;
        }
        synchronized (this.g) {
            try {
                if (this.f == interfaceC0846a) {
                    this.d = -1L;
                    this.e = SystemClock.elapsedRealtime();
                    this.f = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
