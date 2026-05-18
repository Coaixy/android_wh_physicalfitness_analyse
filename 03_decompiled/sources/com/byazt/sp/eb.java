package com.byazt.sp;

import com.byazt.hv.mp;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1330, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb implements com.byazt.kg.l {
    public mp st;

    public eb(mp mpVar) {
        this.st = mpVar;
    }

    @Override // com.byazt.kg.l
    public void st(String str, JSONObject jSONObject) {
        mp mpVar = this.st;
        if (mpVar != null) {
            mpVar.ix(str, jSONObject);
        }
    }
}
