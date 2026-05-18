package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.col.p0003nsl.mg;
import com.amap.api.maps.AMapException;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class bx<T, V> {

    /* renamed from: a, reason: collision with root package name */
    protected T f2502a;
    protected int b = 3;
    protected Context c;

    public bx(Context context, T t) {
        a(context, t);
    }

    private void a(Context context, T t) {
        this.c = context;
        this.f2502a = t;
    }

    private V d() throws AMapException {
        int i;
        String str;
        AMapException aMapException;
        int i2 = 0;
        V v = null;
        mg.b bVar = null;
        while (i2 < this.b) {
            try {
                bVar = mg.a(this.c, dy.a(), a(), b());
                v = a(a(bVar));
                i2 = this.b;
            } finally {
                if (i2 < i) {
                    continue;
                }
            }
        }
        return v;
    }

    public abstract V a(JSONObject jSONObject) throws AMapException;

    public abstract String a();

    public abstract JSONObject a(mg.b bVar);

    public abstract Map<String, String> b();

    public final V c() throws AMapException {
        if (this.f2502a != null) {
            return d();
        }
        return null;
    }
}
