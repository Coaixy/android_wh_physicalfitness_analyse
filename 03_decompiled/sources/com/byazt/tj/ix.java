package com.byazt.tj;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 184, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public final List<jf> st = new ArrayList();

    public void st(jf jfVar) {
        this.st.add(jfVar);
    }

    public void st(Path path) {
        for (int size = this.st.size() - 1; size >= 0; size--) {
            com.byazt.fn.lg.st(path, this.st.get(size));
        }
    }
}
