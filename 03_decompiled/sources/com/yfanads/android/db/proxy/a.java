package com.yfanads.android.db.proxy;

import com.yfanads.android.db.imp.e;
import com.yfanads.android.db.imp.f;
import com.yfanads.android.model.StrategyModel;
import com.yfanads.android.utils.YFLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final com.yfanads.android.db.inf.a<String> f12536a;
    public final com.yfanads.android.db.inf.a<String> b;
    public StrategyModel c;

    public a(e eVar, f fVar) {
        this.f12536a = eVar;
        this.b = fVar;
    }

    public final boolean a(String str, boolean z) {
        YFLog.high("loadMemSuccess start");
        StrategyModel covertModel = StrategyModel.covertModel(this.f12536a.a(str));
        this.c = covertModel;
        boolean z2 = covertModel != null && (!z ? !covertModel.isDataValid() : !covertModel.isValid());
        YFLog.high("loadMemSuccess end " + z2);
        return z2;
    }

    public final boolean b(String str, boolean z) {
        YFLog.high("loadSPSuccess start");
        String a2 = this.b.a(str);
        StrategyModel covertModel = StrategyModel.covertModel(a2);
        this.c = covertModel;
        boolean z2 = covertModel != null && (!z ? !covertModel.isDataValid() : !covertModel.isValid());
        if (z2) {
            this.f12536a.a(str, a2);
        }
        YFLog.high("loadSPSuccess end " + z2);
        return z2;
    }
}
