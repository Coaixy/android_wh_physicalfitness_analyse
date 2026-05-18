package com.kwad.sdk.core.network.idc.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.utils.ac;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b implements com.kwad.sdk.core.b {
    private final Map<String, List<String>> aTF = new ConcurrentHashMap();

    @NonNull
    private Map<String, List<String>> Mn() {
        return this.aTF;
    }

    public static b eQ(String str) {
        b bVar = new b();
        if (str != null && !str.isEmpty()) {
            try {
                bVar.parseJson(new JSONObject(str));
            } catch (JSONException e) {
                c.printStackTraceOnly(e);
            }
        }
        return bVar;
    }

    @NonNull
    public final Set<String> Mo() {
        return this.aTF.keySet();
    }

    public final void a(b bVar) {
        this.aTF.clear();
        if (bVar != null) {
            this.aTF.putAll(bVar.Mn());
        }
    }

    @NonNull
    public final List<String> eP(String str) {
        List<String> list;
        Map<String, List<String>> map = this.aTF;
        return (map == null || (list = map.get(str)) == null) ? Collections.emptyList() : list;
    }

    public final boolean isEmpty() {
        return this.aTF.isEmpty();
    }

    @Override // com.kwad.sdk.core.b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!TextUtils.isEmpty(next)) {
                hashMap.put(next, ac.h(jSONObject.optJSONArray(next)));
            }
        }
        this.aTF.clear();
        this.aTF.putAll(hashMap);
    }

    @Override // com.kwad.sdk.core.b
    public final JSONObject toJson() {
        Map<String, List<String>> map = this.aTF;
        JSONObject jSONObject = new JSONObject();
        for (String str : map.keySet()) {
            ac.putValue(jSONObject, str, ac.Y(map.get(str)));
        }
        return jSONObject;
    }
}
