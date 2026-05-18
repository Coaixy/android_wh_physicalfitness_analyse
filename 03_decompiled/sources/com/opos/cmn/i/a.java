package com.opos.cmn.i;

import android.os.SystemClock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private b f7497a;
    private int b;
    private int c;
    private volatile long d;
    private volatile long e;
    private InterfaceC0869a f;
    private Object g;

    /* renamed from: com.opos.cmn.i.a$a, reason: collision with other inner class name */
    public interface InterfaceC0869a {
        void a();

        void b();
    }

    public interface b {
        void a(InterfaceC0869a interfaceC0869a);
    }

    public a(b bVar) {
        this(bVar, Integer.MAX_VALUE, 0);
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
                                InterfaceC0869a interfaceC0869a = new InterfaceC0869a() { // from class: com.opos.cmn.i.a.1
                                    @Override // com.opos.cmn.i.a.InterfaceC0869a
                                    public void a() {
                                        a.this.a(this, true);
                                    }

                                    @Override // com.opos.cmn.i.a.InterfaceC0869a
                                    public void b() {
                                        a.this.a(this, false);
                                    }
                                };
                                this.f = interfaceC0869a;
                                this.f7497a.a(interfaceC0869a);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public a(b bVar, int i, int i2) {
        this.d = -1L;
        this.e = -1L;
        this.g = new Object();
        this.f7497a = bVar;
        this.b = i;
        this.c = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(InterfaceC0869a interfaceC0869a, boolean z) {
        if (interfaceC0869a != this.f) {
            return;
        }
        synchronized (this.g) {
            try {
                if (this.f == interfaceC0869a) {
                    this.d = -1L;
                    if (z) {
                        this.e = SystemClock.elapsedRealtime();
                    }
                    this.f = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
