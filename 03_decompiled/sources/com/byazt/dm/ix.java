package com.byazt.dm;

import com.byazt.dn.re;
import com.tencent.smtt.sdk.TbsListener;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix extends st {
    public List<com.byazt.bp.k> lg;

    public ix(com.byazt.lr.l lVar, String str, re.st stVar) {
        super(lVar, str, stVar);
        this.lg = new CopyOnWriteArrayList();
    }

    @Override // com.byazt.dm.st
    public void st() {
        com.byazt.bp.l st;
        Map<String, String> map = this.re;
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = this.re.get("name");
        com.byazt.bp.st yq = this.l.yq();
        if (yq == null || (st = yq.st(str)) == null) {
            return;
        }
        st.st(str);
    }
}
