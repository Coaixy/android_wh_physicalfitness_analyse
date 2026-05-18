package com.kwad.sdk.crash.online.monitor.a;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a extends com.kwad.sdk.core.response.a.a {
    public double aJk;
    public List<String> bep = new ArrayList();
    public List<String> beq = new ArrayList();
    public List<String> ber = new ArrayList();
    public List<String> bes = new ArrayList();
    public List<b> bet = new ArrayList();
    public Map<String, b> beu = new HashMap();
    public int bev;
    public int bew;
    public int bex;

    public final boolean Qs() {
        return (this.bex & 4) != 0;
    }

    public final boolean Qt() {
        return (this.bex & 1) != 0;
    }

    public final boolean Qu() {
        return (this.bex & 2) != 0;
    }

    public final boolean Qv() {
        return this.bex == 0;
    }

    @Override // com.kwad.sdk.core.response.a.a
    public void afterParseJson(JSONObject jSONObject) {
        super.afterParseJson(jSONObject);
        List<b> list = this.bet;
        if (list != null) {
            for (b bVar : list) {
                this.beu.put(bVar.appId, bVar);
            }
            this.bet.clear();
        }
    }

    @Nullable
    public final b gz(String str) {
        if (this.beu == null) {
            return null;
        }
        b bVar = TextUtils.isEmpty(str) ? null : this.beu.get(str);
        return bVar == null ? this.beu.get("000000000") : bVar;
    }
}
