package com.getui.gtc.e;

import com.getui.gtc.base.GtcProvider;
import com.getui.gtc.base.db.DbManager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public d f4734a;
    public com.getui.gtc.e.a b;
    private e c;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final c f4735a = new c(0);
    }

    private c() {
        try {
            DbManager.init(GtcProvider.context(), b.class, com.getui.gtc.e.a.class, d.class, e.class);
            this.f4734a = (d) DbManager.getTable(b.class, d.class);
            this.c = (e) DbManager.getTable(b.class, e.class);
            this.b = (com.getui.gtc.e.a) DbManager.getTable(b.class, com.getui.gtc.e.a.class);
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.c(th);
        }
    }

    public /* synthetic */ c(byte b) {
        this();
    }
}
