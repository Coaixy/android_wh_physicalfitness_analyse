package com.tianmu.c.p;

import android.text.TextUtils;
import com.tencent.connect.common.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static c f10743a;

    public class a implements com.tianmu.c.h.e.c {

        /* renamed from: a, reason: collision with root package name */
        final com.tianmu.c.h.e.e f10744a;

        public a(c cVar, com.tianmu.c.h.e.e eVar) {
            this.f10744a = eVar;
        }

        @Override // com.tianmu.c.h.e.c
        public void a() {
            com.tianmu.c.h.e.e eVar = this.f10744a;
            if (eVar != null) {
                eVar.a();
            }
        }

        @Override // com.tianmu.c.h.e.c
        public void a(List<com.tianmu.c.h.d.a> list) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                com.tianmu.c.h.d.a aVar = list.get(i);
                try {
                    com.tianmu.c.j.c g = com.tianmu.biz.utils.s.g(new JSONObject(aVar.e()));
                    g.b(true);
                    g.d(aVar.d());
                    arrayList.add(g);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (this.f10744a != null) {
                if (arrayList.size() > 0) {
                    this.f10744a.a(arrayList);
                } else {
                    this.f10744a.a();
                }
            }
        }
    }

    private c() {
    }

    public static c a() {
        if (f10743a == null) {
            synchronized (c.class) {
                try {
                    if (f10743a == null) {
                        f10743a = new c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10743a;
    }

    public void a(List<String> list, com.tianmu.c.h.e.e eVar) {
        if (list == null || list.size() == 0) {
            eVar.a();
            return;
        }
        com.tianmu.c.p.a.d().a(new String[]{"material", Constants.PARAM_EXPIRES_TIME}, "ad_id IN (" + TextUtils.join(",", Collections.nCopies(list.size(), "?")) + ")", (String[]) list.toArray(new String[0]), (String) null, new a(this, eVar));
    }
}
