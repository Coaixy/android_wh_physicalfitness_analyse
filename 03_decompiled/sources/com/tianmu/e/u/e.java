package com.tianmu.e.u;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface e {

    public enum a {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);


        /* renamed from: a, reason: collision with root package name */
        private final boolean f11096a;

        a(boolean z) {
            this.f11096a = z;
        }

        public boolean a() {
            return this.f11096a;
        }
    }

    boolean a();

    boolean b(d dVar);

    void c(d dVar);

    boolean d(d dVar);

    void e(d dVar);

    e f();

    boolean f(d dVar);
}
