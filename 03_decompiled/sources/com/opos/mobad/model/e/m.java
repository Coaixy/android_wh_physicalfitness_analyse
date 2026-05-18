package com.opos.mobad.model.e;

import android.text.TextUtils;
import java.net.URLEncoder;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    private l f8542a = new l();
    private Map<String, n> b = new ConcurrentHashMap();

    public m a(int i, String str) {
        this.f8542a.a(str, String.valueOf(i));
        return this;
    }

    public String g() {
        String valueOf;
        for (String str : this.b.keySet()) {
            String a2 = this.b.get(str).a();
            if (TextUtils.isEmpty(a2)) {
                this.f8542a.a(str, String.valueOf(0));
            } else {
                try {
                    valueOf = URLEncoder.encode("0-" + a2);
                } catch (Exception unused) {
                    valueOf = String.valueOf(0);
                }
                this.f8542a.a(str, valueOf);
            }
        }
        String a3 = this.f8542a.a();
        if (TextUtils.isEmpty(a3)) {
            return a3;
        }
        try {
            return URLEncoder.encode(a3);
        } catch (Exception unused2) {
            return "";
        }
    }

    public m a(String str, n nVar) {
        if (!TextUtils.isEmpty(str) && nVar != null) {
            this.b.put(str, nVar);
        }
        return this;
    }

    public void a(String str, int i) {
        Map<String, n> map = this.b;
        if (map == null || map.size() <= 0) {
            return;
        }
        for (n nVar : this.b.values()) {
            if (nVar != null) {
                nVar.a(str, i);
            }
        }
    }
}
