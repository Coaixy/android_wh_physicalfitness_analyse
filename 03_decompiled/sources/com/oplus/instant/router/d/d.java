package com.oplus.instant.router.d;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.col.p0003nsl.nt;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d extends a {
    public d(b bVar) {
        super(bVar);
    }

    private Map<String, Object> a() {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(this.f)) {
            hashMap.putAll(com.oplus.instant.router.a.a.a(this.f));
        }
        Map<String, String> map = this.c;
        if (map != null && map.size() > 0 && this.f7102a.containsKey(nt.i)) {
            try {
                JSONObject jSONObject = new JSONObject(this.f7102a.get(nt.i));
                for (String str : this.c.keySet()) {
                    jSONObject.put(str, this.c.get(str));
                }
                this.f7102a.put(nt.i, jSONObject.toString());
            } catch (Exception unused) {
            }
        }
        hashMap.putAll(this.f7102a);
        if (!hashMap.containsKey("scheme")) {
            hashMap.put("scheme", "oaps");
        }
        if (!hashMap.containsKey("host")) {
            hashMap.put("host", "instant");
        }
        return hashMap;
    }

    @Override // com.oplus.instant.router.Instant.Req
    public void preload(Context context) {
        com.oplus.instant.router.g.e.b(context.getApplicationContext(), com.oplus.instant.router.a.a.a(a()), this.f7102a, this.b, this.c, this.d, this.e);
    }

    @Override // com.oplus.instant.router.Instant.Req
    public void request(Context context) {
        com.oplus.instant.router.g.e.a(context, com.oplus.instant.router.a.a.a(a()), this.f7102a, this.b, this.c, this.d, this.e);
    }
}
