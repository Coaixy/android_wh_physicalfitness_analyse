package com.byazt.ha;

import com.byazt.tmb.zw;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 736, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class eb implements com.byazt.vma.st {
    public String eb;
    public com.byazt.vma.st ix;
    public Map<String, Object> k;
    public com.byazt.rd.st l;
    public zw st;

    public eb(com.byazt.vma.st stVar, zw zwVar, com.byazt.rd.st stVar2, Map<String, Object> map, String str) {
        this.st = zwVar;
        this.ix = stVar;
        this.l = stVar2;
        this.k = map;
        this.eb = str;
    }

    @Override // com.byazt.vma.st
    public boolean st(final Map<String, Object> map) {
        int st = com.byazt.qd.ix.st().st(this.st, new com.byazt.zr.l() { // from class: com.byazt.ha.eb.1
            @Override // com.byazt.zr.l
            public void st(int i) {
                if (eb.this.ix == null || !eb.this.ix.st(map)) {
                    eb.this.l.ix(eb.this.k);
                }
            }
        }, this.eb);
        if (st == 1 || st == 2) {
            st();
            return true;
        }
        com.byazt.vma.st stVar = this.ix;
        return stVar != null && stVar.st(map);
    }

    private void st() {
        Map<String, Object> hashMap;
        Map<String, Object> map = this.k;
        if (map != null) {
            Object obj = map.get("click_chain");
            Object obj2 = this.k.get("handle_chain_data");
            if (obj == null || !(obj instanceof com.byazt.hmp.l)) {
                return;
            }
            com.byazt.hmp.l lVar = (com.byazt.hmp.l) obj;
            com.byazt.cbt.st stVar = (com.byazt.cbt.st) lVar.st(com.byazt.cbt.st.class);
            if (stVar != null) {
                if (obj2 != null && (obj2 instanceof Map)) {
                    hashMap = (Map) obj2;
                } else {
                    hashMap = new HashMap<>();
                }
                stVar.st(hashMap, lVar);
            }
        }
    }
}
