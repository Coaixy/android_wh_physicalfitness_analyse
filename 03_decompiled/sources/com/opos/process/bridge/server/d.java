package com.opos.process.bridge.server;

import android.app.Service;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class d {

    /* renamed from: a, reason: collision with root package name */
    private static final d f9755a = new d();
    private List<Service> b = Collections.synchronizedList(new ArrayList());

    private d() {
    }

    public static d a() {
        return f9755a;
    }

    public boolean b(Service service) {
        return this.b.remove(service);
    }

    public boolean a(Service service) {
        return this.b.add(service);
    }
}
