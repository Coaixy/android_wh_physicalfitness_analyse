package com.opos.mobad.g.a.d;

import com.opos.cmn.i.a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicInteger f8295a = new AtomicInteger(0);
    private final AtomicBoolean b = new AtomicBoolean(false);
    private com.opos.cmn.i.a c = new com.opos.cmn.i.a(new a.b() { // from class: com.opos.mobad.g.a.d.a.1
        @Override // com.opos.cmn.i.a.b
        public void a(a.InterfaceC0869a interfaceC0869a) {
            a.this.b();
            interfaceC0869a.a();
        }
    }, Integer.MAX_VALUE, 6000);

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b() {
        if (this.b.get()) {
            return true;
        }
        if (this.f8295a.incrementAndGet() < 3) {
            return false;
        }
        com.opos.cmn.an.f.a.b("Ads-Intercept", "meet server intercept count");
        return this.b.compareAndSet(false, true);
    }

    public boolean a() {
        return this.b.get();
    }
}
