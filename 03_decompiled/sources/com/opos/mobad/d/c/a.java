package com.opos.mobad.d.c;

import android.os.SystemClock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private c f8201a;
    private b b;

    /* renamed from: com.opos.mobad.d.c.a$a, reason: collision with other inner class name */
    public interface InterfaceC0931a {
        void a();

        void b();
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private int f8202a;
        private int b;
        private InterfaceC0931a e;
        private volatile long c = -1;
        private volatile long d = -1;
        private Object f = new Object();

        public b(int i, int i2) {
            this.f8202a = i;
            this.b = i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(InterfaceC0931a interfaceC0931a, boolean z) {
            if (interfaceC0931a != this.e) {
                return;
            }
            synchronized (this.f) {
                try {
                    if (this.e == interfaceC0931a) {
                        this.c = -1L;
                        if (z) {
                            this.d = SystemClock.elapsedRealtime();
                        }
                        this.e = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void a(c cVar) {
            if (cVar == null) {
                com.opos.cmn.an.f.a.b("action driver", "start but null action");
                return;
            }
            if (this.c <= 0 || this.f8202a <= SystemClock.elapsedRealtime() - this.c) {
                if (this.d <= 0 || this.b <= SystemClock.elapsedRealtime() - this.d) {
                    synchronized (this.f) {
                        try {
                            if (this.c <= 0 || this.f8202a <= SystemClock.elapsedRealtime() - this.c) {
                                if (this.d <= 0 || this.b <= SystemClock.elapsedRealtime() - this.d) {
                                    this.c = SystemClock.elapsedRealtime();
                                    this.d = -1L;
                                    InterfaceC0931a interfaceC0931a = new InterfaceC0931a() { // from class: com.opos.mobad.d.c.a.b.1
                                        @Override // com.opos.mobad.d.c.a.InterfaceC0931a
                                        public void a() {
                                            b.this.a(this, true);
                                        }

                                        @Override // com.opos.mobad.d.c.a.InterfaceC0931a
                                        public void b() {
                                            b.this.a(this, false);
                                        }
                                    };
                                    this.e = interfaceC0931a;
                                    cVar.a(interfaceC0931a);
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        }
    }

    public interface c {
        void a(InterfaceC0931a interfaceC0931a);
    }

    public a(c cVar, int i, int i2) {
        this.f8201a = cVar;
        this.b = new b(i, i2);
    }

    public void a() {
        this.b.a(this.f8201a);
    }
}
