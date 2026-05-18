package com.byazt.jt;

import com.byazt.lx.ax;
import com.byazt.lx.e;
import com.byazt.lx.lg;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 664, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re implements lg {
    public int st;

    public void st(int i) {
        this.st = i;
    }

    @Override // com.byazt.lx.lg
    public e st(lg.st stVar) throws IOException {
        IOException iOException;
        ax st = stVar.st();
        if (mi.st().st(this.st).ix() != null) {
            mi.st().st(this.st).ix().eb();
        }
        String miVar = st.ix().toString();
        String st2 = mi.st().st(this.st).st(miVar);
        if (!miVar.equals(st2)) {
            st = st.mi().st(st2).ix();
        }
        e eVar = null;
        try {
            iOException = null;
            eVar = stVar.st(st);
        } catch (Exception e) {
            iOException = new IOException(e.getMessage());
            mi.st().st(this.st).st(st, e);
        }
        mi.st().st(this.st).st(st, eVar);
        if (iOException == null) {
            return eVar == null ? stVar.st(st) : eVar;
        }
        throw iOException;
    }
}
