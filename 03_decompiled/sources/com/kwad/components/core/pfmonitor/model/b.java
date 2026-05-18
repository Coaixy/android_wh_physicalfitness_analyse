package com.kwad.components.core.pfmonitor.model;

import android.text.TextUtils;
import com.ksad.json.annotation.KsJson;
import java.util.List;
import org.json.JSONObject;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends com.kwad.sdk.core.response.a.a {
    public int ahK;
    public List<a> ahL;

    public static b bd(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            b bVar = new b();
            bVar.parseJson(new JSONObject(str));
            return bVar;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
            return null;
        }
    }

    public final List<a> vr() {
        return this.ahL;
    }
}
