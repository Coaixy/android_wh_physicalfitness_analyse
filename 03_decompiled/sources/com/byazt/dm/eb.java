package com.byazt.dm;

import android.text.TextUtils;
import com.byazt.dn.re;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb extends st {
    public eb(com.byazt.lr.l lVar, String str, re.st stVar) {
        super(lVar, str, stVar);
    }

    @Override // com.byazt.dm.st
    public void st() {
        Map<String, String> map = this.re;
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = this.re.get("id");
        if (TextUtils.isEmpty(str)) {
            st(this.l);
            return;
        }
        com.byazt.lr.l lVar = this.l;
        com.byazt.lr.l ix = lVar.ix(lVar);
        if (ix == null) {
            return;
        }
        st(ix.k(str));
    }

    private void st(com.byazt.lr.l lVar) {
        if (lVar == null) {
            return;
        }
        for (String str : this.re.keySet()) {
            if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, "id")) {
                lVar.st(str, this.re.get(str));
            }
        }
        lVar.st(this.re.containsKey("width"), this.re.containsKey("height"));
        lVar.ix();
    }
}
