package com.byazt.y;

import android.text.TextUtils;
import com.byazt.lx.ax;
import com.byazt.lx.e;
import com.byazt.lx.sl;
import java.io.IOException;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 193, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements ix {
    public sl st;

    public k() {
        this.st = null;
        this.st = com.byazt.fo.ix.l();
    }

    @Override // com.byazt.y.ix
    public st st(eb ebVar) throws IOException {
        ax.st stVar = new ax.st();
        try {
            Map<String, String> map = ebVar.eb;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (!TextUtils.isEmpty(key)) {
                        String value = entry.getValue();
                        if (value == null) {
                            value = "";
                        }
                        stVar.ix(key, value);
                    }
                }
            }
            e ix = this.st.st(stVar.st(ebVar.ix).st().ix()).ix();
            com.byazt.k.l.st("NetworkSoureVolleyImpl", "response code = ", Integer.valueOf(ix.l()));
            return new re(ix, ebVar);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
            return null;
        }
    }
}
