package com.zx.a.I8b7;

import android.database.sqlite.SQLiteOpenHelper;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class e {
    public SQLiteOpenHelper b;

    /* renamed from: a, reason: collision with root package name */
    public Map<Class<? extends f>, f> f12628a = new HashMap();
    public AtomicBoolean c = new AtomicBoolean(false);

    public abstract String a();

    public final SQLiteOpenHelper b() {
        SQLiteOpenHelper sQLiteOpenHelper = this.b;
        if (sQLiteOpenHelper != null) {
            return sQLiteOpenHelper;
        }
        StringBuilder a2 = q3.a("db ");
        a2.append(a());
        a2.append(" has not been initialized");
        throw new RuntimeException(a2.toString());
    }

    public abstract int c();
}
