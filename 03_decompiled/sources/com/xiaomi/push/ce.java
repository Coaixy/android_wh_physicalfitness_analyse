package com.xiaomi.push;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class ce {

    /* renamed from: a, reason: collision with root package name */
    private String f12101a;

    /* renamed from: a, reason: collision with other field name */
    private final ArrayList<cd> f224a = new ArrayList<>();

    public ce() {
    }

    public synchronized cd a() {
        for (int size = this.f224a.size() - 1; size >= 0; size--) {
            cd cdVar = this.f224a.get(size);
            if (cdVar.m304a()) {
                ch.a().m315a(cdVar.a());
                return cdVar;
            }
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f12101a);
        sb.append("\n");
        Iterator<cd> it = this.f224a.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        return sb.toString();
    }

    public ce(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        }
        this.f12101a = str;
    }

    public synchronized ce a(JSONObject jSONObject) {
        this.f12101a = jSONObject.getString("host");
        JSONArray jSONArray = jSONObject.getJSONArray("fbs");
        for (int i = 0; i < jSONArray.length(); i++) {
            this.f224a.add(new cd(this.f12101a).a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m305a() {
        return this.f12101a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public ArrayList<cd> m306a() {
        return this.f224a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized JSONObject m307a() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            jSONObject.put("host", this.f12101a);
            JSONArray jSONArray = new JSONArray();
            Iterator<cd> it = this.f224a.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().m302a());
            }
            jSONObject.put("fbs", jSONArray);
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject;
    }

    public synchronized void a(cd cdVar) {
        int i = 0;
        while (true) {
            try {
                if (i >= this.f224a.size()) {
                    break;
                }
                if (this.f224a.get(i).a(cdVar)) {
                    this.f224a.set(i, cdVar);
                    break;
                }
                i++;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i >= this.f224a.size()) {
            this.f224a.add(cdVar);
        }
    }

    public synchronized void a(boolean z) {
        ArrayList<cd> arrayList;
        try {
            for (int size = this.f224a.size() - 1; size >= 0; size--) {
                cd cdVar = this.f224a.get(size);
                if (z) {
                    if (cdVar.c()) {
                        arrayList = this.f224a;
                        arrayList.remove(size);
                    }
                } else if (!cdVar.b()) {
                    arrayList = this.f224a;
                    arrayList.remove(size);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
