package com.byazt.y;

import com.byazt.t.re;
import java.io.InputStream;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 193, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st {
    public eb ix;
    public List<re.ix> st;

    public eb eb() {
        return this.ix;
    }

    public abstract boolean ix();

    public abstract InputStream k();

    public abstract List<re.ix> l();

    public abstract int st();

    public re.ix st(String str) {
        List<re.ix> list;
        if (str != null && (list = this.st) != null && list.size() > 0) {
            for (re.ix ixVar : this.st) {
                if (str.equals(ixVar.st)) {
                    return ixVar;
                }
            }
        }
        return null;
    }

    public abstract String st(String str, String str2);
}
