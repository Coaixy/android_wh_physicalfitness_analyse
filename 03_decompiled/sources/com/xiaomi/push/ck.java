package com.xiaomi.push;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class ck implements Comparable<ck> {

    /* renamed from: a, reason: collision with root package name */
    protected int f12107a;

    /* renamed from: a, reason: collision with other field name */
    private long f238a;

    /* renamed from: a, reason: collision with other field name */
    String f239a;

    /* renamed from: a, reason: collision with other field name */
    private final LinkedList<cc> f240a;

    public ck() {
        this(null, 0);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ck ckVar) {
        if (ckVar == null) {
            return 1;
        }
        return ckVar.f12107a - this.f12107a;
    }

    public String toString() {
        return this.f239a + ":" + this.f12107a;
    }

    public ck(String str) {
        this(str, 0);
    }

    public synchronized ck a(JSONObject jSONObject) {
        this.f238a = jSONObject.getLong(TtmlNode.TAG_TT);
        this.f12107a = jSONObject.getInt("wt");
        this.f239a = jSONObject.getString("host");
        JSONArray jSONArray = jSONObject.getJSONArray("ah");
        for (int i = 0; i < jSONArray.length(); i++) {
            this.f240a.add(new cc().a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    public ck(String str, int i) {
        this.f240a = new LinkedList<>();
        this.f238a = 0L;
        this.f239a = str;
        this.f12107a = i;
    }

    public synchronized JSONObject a() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            jSONObject.put(TtmlNode.TAG_TT, this.f238a);
            jSONObject.put("wt", this.f12107a);
            jSONObject.put("host", this.f239a);
            JSONArray jSONArray = new JSONArray();
            Iterator<cc> it = this.f240a.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().m300a());
            }
            jSONObject.put("ah", jSONArray);
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject;
    }

    public synchronized void a(cc ccVar) {
        if (ccVar != null) {
            try {
                this.f240a.add(ccVar);
                int a2 = ccVar.a();
                if (a2 > 0) {
                    this.f12107a += ccVar.a();
                } else {
                    int i = 0;
                    for (int size = this.f240a.size() - 1; size >= 0 && this.f240a.get(size).a() < 0; size--) {
                        i++;
                    }
                    this.f12107a += a2 * i;
                }
                if (this.f240a.size() > 30) {
                    this.f12107a -= this.f240a.remove().a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
