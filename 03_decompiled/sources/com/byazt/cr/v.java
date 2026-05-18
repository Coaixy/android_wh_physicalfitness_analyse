package com.byazt.cr;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.ads.ClickAreaSource;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class v extends com.byazt.se.eb<JSONObject, JSONObject> {
    public com.byazt.hv.mp ix;
    public com.byazt.tmb.zw st;

    public v(com.byazt.tmb.zw zwVar, com.byazt.hv.mp mpVar) {
        this.st = zwVar;
        this.ix = mpVar;
    }

    public static void st(com.byazt.se.iy iyVar, com.byazt.tmb.zw zwVar, com.byazt.hv.mp mpVar) {
        iyVar.st("adViewInfo", (com.byazt.se.eb<?, ?>) new v(zwVar, mpVar));
    }

    @Override // com.byazt.se.eb
    @Nullable
    public JSONObject st(@NonNull JSONObject jSONObject, @NonNull com.byazt.se.re reVar) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(TtmlNode.RUBY_CONTAINER, this.ix.st());
        jSONObject2.put(ClickAreaSource.CREATIVE, this.ix.ix());
        return jSONObject2;
    }
}
