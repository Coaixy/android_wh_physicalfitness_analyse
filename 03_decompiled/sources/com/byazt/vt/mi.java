package com.byazt.vt;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 901, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi extends st {
    @Override // com.byazt.vt.lg
    public void st(com.byazt.gg.l lVar) {
        List<com.byazt.gg.l> list;
        String e = lVar.e();
        Map<String, List<com.byazt.gg.l>> mi = lVar.sl().mi();
        synchronized (mi) {
            try {
                list = mi.get(e);
                if (list == null) {
                    list = new LinkedList<>();
                }
            } finally {
            }
        }
        synchronized (list) {
            try {
                list.add(lVar);
                mi.put(e, list);
                if (list.size() <= 1) {
                    lVar.st(new k());
                }
            } finally {
            }
        }
    }

    @Override // com.byazt.vt.lg
    public String st() {
        return "check_duplicate";
    }
}
