package com.getui.gs.b;

import com.getui.gs.h.b;
import com.getui.gtc.base.GtcProvider;
import com.getui.gtc.base.db.DbManager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public b f4571a;
    public c b;
    public f c;
    public com.getui.gs.b.a d;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final e f4572a = new e(0);
    }

    private e() {
        try {
            DbManager.init(GtcProvider.context(), d.class, b.class, c.class, f.class, com.getui.gs.b.a.class);
            this.f4571a = (b) DbManager.getTable(d.class, b.class);
            this.b = (c) DbManager.getTable(d.class, c.class);
            this.c = (f) DbManager.getTable(d.class, f.class);
            this.d = (com.getui.gs.b.a) DbManager.getTable(d.class, com.getui.gs.b.a.class);
        } catch (Throwable th) {
            b.a.f4600a.f4599a.e(th);
        }
    }

    public /* synthetic */ e(byte b) {
        this();
    }
}
