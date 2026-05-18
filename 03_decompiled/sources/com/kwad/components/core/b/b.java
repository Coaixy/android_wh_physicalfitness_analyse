package com.kwad.components.core.b;

import android.graphics.Color;
import com.ksad.json.annotation.KsJson;
import org.json.JSONObject;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends com.kwad.sdk.core.response.a.a {
    public String Om = null;
    public String On = null;
    public String title;

    public b() {
    }

    public static b c(JSONObject jSONObject) {
        b bVar = new b();
        bVar.parseJson(jSONObject);
        return bVar;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int oq() {
        try {
            String str = this.Om;
            if (str != null) {
                return Color.parseColor(str);
            }
            return -1;
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
            return -1;
        }
    }

    public final int or() {
        try {
            String str = this.On;
            if (str != null) {
                return Color.parseColor(str);
            }
            return -1;
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
            return -1;
        }
    }

    public b(String str) {
        this.title = str;
    }
}
