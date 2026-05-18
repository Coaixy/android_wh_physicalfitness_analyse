package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.col.p0003nsl.mg;
import com.amap.api.maps.AMapException;
import java.util.Hashtable;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class bb extends bx<String, ba> {
    public bb(Context context, String str) {
        super(context, str);
    }

    @Override // com.amap.api.col.p0003nsl.bx
    public final /* synthetic */ ba a(JSONObject jSONObject) throws AMapException {
        return b(jSONObject);
    }

    @Override // com.amap.api.col.p0003nsl.bx
    public final Map<String, String> b() {
        Hashtable hashtable = new Hashtable(16);
        hashtable.put("mapver", this.f2502a);
        return hashtable;
    }

    @Override // com.amap.api.col.p0003nsl.bx
    public final JSONObject a(mg.b bVar) {
        JSONObject jSONObject;
        if (bVar == null || (jSONObject = bVar.f) == null) {
            return null;
        }
        return jSONObject.optJSONObject("016");
    }

    private static ba b(JSONObject jSONObject) throws AMapException {
        ba baVar = new ba();
        try {
            String optString = jSONObject.optString("update", "");
            if (optString.equals("0")) {
                baVar.a(false);
            } else if (optString.equals("1")) {
                baVar.a(true);
            }
            baVar.a(jSONObject.optString("version", ""));
        } catch (Throwable th) {
            nv.c(th, "OfflineInitHandlerAbstract", "loadData parseJson");
        }
        return baVar;
    }

    @Override // com.amap.api.col.p0003nsl.bx
    public final String a() {
        return "016";
    }
}
