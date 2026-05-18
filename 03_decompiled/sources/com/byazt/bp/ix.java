package com.byazt.bp;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@com.byazt.od.st(st = {0, 1, 748, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix implements l {
    public List<k> st = new CopyOnWriteArrayList();

    @Override // com.byazt.bp.l
    public void st(k kVar) {
        this.st.add(kVar);
    }

    @Override // com.byazt.bp.l
    public void st(String str) {
        if (this.st.isEmpty()) {
            return;
        }
        Iterator<k> it = this.st.iterator();
        while (it.hasNext()) {
            it.next().st(str);
        }
    }
}
