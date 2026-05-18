package com.zx.a.I8b7;

import com.zx.a.I8b7.f0;
import com.zx.sdk.api.ZXIDListener;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class a3 extends g1 {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<String, LinkedList<ZXIDListener>> f12604a = new ConcurrentHashMap<>();

    @Override // com.zx.a.I8b7.g1
    public void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt("code");
            String optString = jSONObject.optString("message");
            for (String str2 : this.f12604a.keySet()) {
                Iterator<ZXIDListener> it = this.f12604a.get(str2).iterator();
                while (it.hasNext()) {
                    ZXIDListener next = it.next();
                    if (i == 0) {
                        next.onSuccess(a(str2, jSONObject.getString("data")));
                    } else {
                        f0 f0Var = f0.b.f12637a;
                        f0Var.getClass();
                        try {
                            f0Var.a(new g0(f0Var, i, optString));
                        } catch (Throwable th) {
                            c3.a(th);
                        }
                        next.onFailed(i, optString);
                    }
                }
                this.f12604a.remove(str2);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
