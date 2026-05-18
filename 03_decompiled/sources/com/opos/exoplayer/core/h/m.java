package com.opos.exoplayer.core.h;

import android.content.Context;
import com.opos.exoplayer.core.h.g;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class m implements g.a {

    /* renamed from: a, reason: collision with root package name */
    private final Context f7818a;
    private final t<? super g> b;
    private final g.a c;

    public m(Context context, t<? super g> tVar, g.a aVar) {
        this.f7818a = context.getApplicationContext();
        this.b = tVar;
        this.c = aVar;
    }

    @Override // com.opos.exoplayer.core.h.g.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public l a() {
        return new l(this.f7818a, this.b, this.c.a());
    }

    public m(Context context, String str) {
        this(context, str, (t<? super g>) null);
    }

    public m(Context context, String str, t<? super g> tVar) {
        this(context, tVar, new o(str, tVar));
    }
}
