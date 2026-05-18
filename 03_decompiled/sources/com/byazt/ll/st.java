package com.byazt.ll;

import com.byazt.uj.t;
import com.byazt.ym.eb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1831, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends com.byazt.ve.st<eb, List<t>> {
    public static final st ix = new st();

    private st() {
    }

    public static st k() {
        return ix;
    }

    @Override // com.byazt.ve.st
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public List<String> st(List<t> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<t> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().c());
        }
        return arrayList;
    }

    @Override // com.byazt.ve.st
    public int st() {
        return 1;
    }

    @Override // com.byazt.ve.st
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public String ix(List<t> list) {
        Map<String, Object> i;
        if (list == null || list.isEmpty() || (i = list.get(0).i()) == null || i.get("request_id") == null) {
            return null;
        }
        return (String) i.get("request_id");
    }

    @Override // com.byazt.ve.st
    public void st(eb ebVar, List<t> list) {
        if (ebVar != null) {
            ebVar.st(list);
        }
    }

    @Override // com.byazt.ve.st
    public void st(eb ebVar, int i, String str) {
        if (ebVar != null) {
            ebVar.st(i, str);
        }
    }
}
