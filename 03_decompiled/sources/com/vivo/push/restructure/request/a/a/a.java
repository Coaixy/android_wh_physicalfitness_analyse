package com.vivo.push.restructure.request.a.a;

import com.vivo.push.restructure.request.a.a.c;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private int f11694a;
    private int b;
    private JSONArray c;

    public a() {
        this.f11694a = 0;
        this.c = new JSONArray();
    }

    public final int a() {
        int i = this.f11694a;
        if (i >= this.b) {
            return 0;
        }
        JSONArray jSONArray = this.c;
        this.f11694a = i + 1;
        return jSONArray.getInt(i);
    }

    public final long b() {
        int i = this.f11694a;
        if (i >= this.b) {
            return 0L;
        }
        JSONArray jSONArray = this.c;
        this.f11694a = i + 1;
        return jSONArray.getLong(i);
    }

    public final String c() {
        int i = this.f11694a;
        if (i >= this.b) {
            return null;
        }
        JSONArray jSONArray = this.c;
        this.f11694a = i + 1;
        return jSONArray.getString(i);
    }

    public final boolean d() {
        int i = this.f11694a;
        if (i >= this.b) {
            return false;
        }
        JSONArray jSONArray = this.c;
        this.f11694a = i + 1;
        return jSONArray.getBoolean(i);
    }

    public final String e() {
        JSONArray jSONArray = this.c;
        return jSONArray != null ? jSONArray.toString() : "";
    }

    public a(String str) {
        this.f11694a = 0;
        JSONArray jSONArray = new JSONArray(str);
        this.c = jSONArray;
        this.f11694a = 0;
        this.b = jSONArray.length();
    }

    public final void a(int i) {
        this.c.put(i);
    }

    public final void a(long j) {
        this.c.put(j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends c> void a(c.a<T> aVar, List<T> list) {
        c cVar;
        int i = this.f11694a;
        if (i < this.b ? this.c.isNull(i) : true) {
            this.f11694a++;
            return;
        }
        JSONArray jSONArray = this.c;
        int i2 = this.f11694a;
        this.f11694a = i2 + 1;
        int i3 = jSONArray.getInt(i2);
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = this.f11694a;
            if (i5 < this.b) {
                JSONArray jSONArray2 = this.c;
                this.f11694a = i5 + 1;
                cVar = aVar.a(jSONArray2.getString(i5));
            } else {
                cVar = null;
            }
            list.add(cVar);
        }
    }

    public final void a(String str) {
        this.c.put(str);
    }

    public final <T extends c> void a(List<T> list) {
        if (list == null) {
            this.c.put((Object) null);
            return;
        }
        this.c.put(list.size());
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            this.c.put(it.next().a());
        }
    }

    public final void a(boolean z) {
        this.c.put(z);
    }
}
