package com.zx.a.I8b7;

import com.zx.sdk.api.ZXIDChangedListener;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class b3 extends g1 {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<String, LinkedList<ZXIDChangedListener>> f12615a = new ConcurrentHashMap<>();

    @Override // com.zx.a.I8b7.g1
    public void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt("code");
            for (String str2 : this.f12615a.keySet()) {
                Iterator<ZXIDChangedListener> it = this.f12615a.get(str2).iterator();
                while (it.hasNext()) {
                    ZXIDChangedListener next = it.next();
                    if (i == 0) {
                        next.onChange(a(str2, jSONObject.getString("data")));
                    }
                }
                this.f12615a.remove(str2);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
