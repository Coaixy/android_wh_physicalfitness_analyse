package com.byazt.uaa;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@com.byazt.od.st(st = {0, 1, 266, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public List<l> st = new ArrayList();

    public List<l> st() {
        return this.st;
    }

    public void st(Set<String> set) {
        ArrayList arrayList = new ArrayList();
        for (l lVar : this.st) {
            if (!set.contains(lVar.sl())) {
                arrayList.add(lVar);
            }
        }
        this.st = arrayList;
    }

    public void st(List<l> list) {
        this.st = list;
    }
}
