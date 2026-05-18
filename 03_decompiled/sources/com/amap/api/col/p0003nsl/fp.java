package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.col.p0003nsl.fo;
import com.amap.api.navi.model.search.PoiItem;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class fp implements fj {

    /* renamed from: a, reason: collision with root package name */
    private fo.b f2625a;
    private Context b;

    public fp(Context context) {
        this.b = context.getApplicationContext();
        a();
    }

    @Override // com.amap.api.col.p0003nsl.fj
    public final Map<String, PoiItem> a(fn fnVar) throws fi {
        return new fv(this.b, fnVar).c();
    }

    private void a() {
        this.f2625a = null;
    }
}
