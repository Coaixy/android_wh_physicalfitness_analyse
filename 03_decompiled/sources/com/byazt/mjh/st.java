package com.byazt.mjh;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.dn.v;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1139, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends ix implements com.byazt.iwb.ix {
    public String v;

    public st(Context context) {
        super(context);
    }

    @Override // com.byazt.iwb.ix
    public void ix() {
        v vVar;
        if ((TextUtils.equals(this.v, "complete") || TextUtils.isEmpty(this.v)) && (vVar = this.st) != null) {
            vVar.st(this.ix, this.re, this.l.ix());
        }
    }

    @Override // com.byazt.mjh.ix
    public boolean st(Object... objArr) {
        com.byazt.lr.l lVar;
        com.byazt.lr.l ix;
        com.byazt.iwb.st m;
        Map<String, String> map = this.eb;
        if (map != null && map.size() > 0) {
            String str = this.eb.get("name");
            this.v = this.eb.get(CommonConstant.ReqAccessTokenParam.STATE_LABEL);
            if (!TextUtils.isEmpty(str) && (ix = (lVar = this.ix).ix(lVar)) != null && (m = ix.re(str).m(str)) != null) {
                m.st(this);
            }
        }
        return false;
    }

    @Override // com.byazt.iwb.ix
    public void st() {
        v vVar;
        if ((TextUtils.equals(this.v, "start") || TextUtils.isEmpty(this.v)) && (vVar = this.st) != null) {
            vVar.st(this.ix, this.re, this.l.ix());
        }
    }
}
