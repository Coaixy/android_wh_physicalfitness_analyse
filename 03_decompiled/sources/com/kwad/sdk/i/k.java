package com.kwad.sdk.i;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class k implements b {
    public JSONObject bhQ = new JSONObject();
    public String actionId = UUID.randomUUID().toString();

    public k(String str, String str2, i iVar) {
        JSONObject RC = h.RG().RK().RC();
        Iterator<String> keys = RC.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            c.a(RC, next, RC.opt(next));
        }
        c.putValue(this.bhQ, "customKey", str);
        c.putValue(this.bhQ, "customValue", str2);
        c.putValue(this.bhQ, "timestamp", iVar.bhN);
        c.putValue(this.bhQ, "actionId", this.actionId);
    }

    @Override // com.kwad.sdk.i.b
    public final JSONObject toJson() {
        return this.bhQ;
    }

    @NonNull
    public final String toString() {
        return this.bhQ.toString();
    }
}
