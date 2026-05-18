package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.navi.model.search.Tip;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class fk {

    /* renamed from: a, reason: collision with root package name */
    private fm f2618a;

    public interface a {
        void a(List<Tip> list, int i);
    }

    public fk(Context context, fl flVar) {
        this.f2618a = null;
        try {
            this.f2618a = new fm(context, flVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void a(a aVar) {
        fm fmVar = this.f2618a;
        if (fmVar != null) {
            fmVar.a(aVar);
        }
    }

    public final void a() {
        fm fmVar = this.f2618a;
        if (fmVar != null) {
            fmVar.a();
        }
    }
}
