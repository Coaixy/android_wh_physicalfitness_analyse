package com.zx.a.I8b7;

import android.net.Network;
import com.zx.a.I8b7.w2;
import com.zx.a.I8b7.x2;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class t implements x2.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f12710a;

    public t(String str) {
        this.f12710a = str;
    }

    @Override // com.zx.a.I8b7.x2.b
    public void a(int i, String str) {
    }

    public final void b(Network network) {
        try {
            JSONArray jSONArray = new JSONObject(this.f12710a).getJSONArray(com.igexin.push.core.b.X);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                x3.l.put(network != null ? k0.a(network, jSONObject) : l0.a(jSONObject));
            }
            w2 w2Var = w2.a.f12724a;
            h4 h4Var = w2Var.f12723a;
            JSONArray jSONArray2 = x3.l;
            h4Var.getClass();
            if (jSONArray2 == null) {
                return;
            }
            w2Var.f12723a.a(63, jSONArray2.toString(), true);
            c3.a("reqBZ had changed refresh:" + jSONArray2);
        } catch (Throwable th) {
            c3.a(th.getMessage());
        }
    }

    @Override // com.zx.a.I8b7.x2.b
    public void a(Network network) {
        b(network);
    }

    @Override // com.zx.a.I8b7.x2.b
    public void a() {
        b(null);
    }
}
