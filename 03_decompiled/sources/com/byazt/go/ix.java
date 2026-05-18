package com.byazt.go;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hd.q;
import com.byazt.ul.eb;
import com.byazt.ul.k;
import com.byazt.ul.lg;
import com.byazt.ul.mi;
import com.byazt.ul.re;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1421, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix implements mi {
    public static volatile com.byazt.pc.st k;
    public Context ix;
    public lg l;
    public eb st;

    public ix(com.byazt.ul.st stVar) {
        st(stVar);
    }

    public static com.byazt.pc.st eb() {
        if (k == null) {
            synchronized (ix.class) {
                try {
                    if (k == null) {
                        k = new com.byazt.bz.st();
                    }
                } finally {
                }
            }
        }
        return k;
    }

    private boolean re() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    public void ix(eb ebVar) {
        this.st = ebVar;
        this.ix = ebVar.getContext();
        this.l = new com.byazt.qp.ix(this.st);
    }

    @Override // com.byazt.ul.mi
    public k k() {
        eb ebVar = this.st;
        if (ebVar == null) {
            return null;
        }
        return ebVar.k();
    }

    @Override // com.byazt.ul.mi
    public lg l() {
        return this.l;
    }

    public ix() {
    }

    @Override // com.byazt.ul.mi
    public eb ix() {
        eb ebVar = this.st;
        if (ebVar == null) {
            return null;
        }
        return ebVar;
    }

    @Override // com.byazt.ul.mi
    public void ix(boolean z) {
        eb ebVar = this.st;
        if (ebVar != null) {
            ebVar.st(z);
        }
    }

    public void st(eb ebVar) {
        ix(ebVar);
    }

    private void ix(final com.byazt.ul.ix ixVar) {
        eb ebVar = this.st;
        if (ebVar != null && this.l != null) {
            final k k2 = ebVar.k();
            if (ixVar == null || k2 == null || this.st.getContext() == null || k2.dm() == null) {
                return;
            }
            if (this.st.v()) {
                if (st(this.st.getContext(), k2)) {
                    this.l.st(ixVar);
                    return;
                }
                re();
                if (re()) {
                    k2.dm().execute(new com.byazt.bz.ix("dispatchEvent") { // from class: com.byazt.go.ix.2
                        @Override // java.lang.Runnable
                        public void run() {
                            ix.this.st(ixVar, k2.m());
                        }
                    });
                    return;
                } else {
                    st(ixVar, k2.m());
                    return;
                }
            }
            this.l.st(ixVar);
            return;
        }
        ax.k("log_error", "dispatch event configManager is null");
    }

    @Override // com.byazt.ul.mi
    public void st(re reVar) {
        eb ebVar = this.st;
        if (ebVar != null) {
            if (reVar == null) {
                reVar = com.byazt.dr.ix.st;
            }
            ebVar.st(reVar);
        }
    }

    private boolean st(Context context, k kVar) {
        if (context == null || kVar == null) {
            return false;
        }
        if (kVar.m() == 1) {
            return kVar.t();
        }
        try {
            return q.st(context);
        } catch (Throwable th) {
            ax.st(th);
            return true;
        }
    }

    @Override // com.byazt.ul.mi
    public void st(final boolean z) {
        final k k2;
        eb ebVar = this.st;
        if (ebVar == null || (k2 = ebVar.k()) == null || this.st.getContext() == null || k2.dm() == null) {
            return;
        }
        if (this.st.v()) {
            if (st(this.st.getContext(), k2)) {
                lg lgVar = this.l;
                if (lgVar != null) {
                    lgVar.st(z);
                    return;
                }
                return;
            }
            if (re()) {
                k2.dm().execute(new com.byazt.bz.ix("start") { // from class: com.byazt.go.ix.1
                    @Override // java.lang.Runnable
                    public void run() {
                        eb unused = ix.this.st;
                        ix.this.st(k2.m(), z);
                    }
                });
                return;
            } else {
                st(k2.m(), z);
                return;
            }
        }
        lg lgVar2 = this.l;
        if (lgVar2 != null) {
            lgVar2.st(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i, boolean z) {
        if (i == 0 || i == 2) {
            com.byazt.ej.st.st(this.st, z);
        } else if (i == 1) {
            com.byazt.ej.ix.st(this.st, z);
        }
    }

    @Override // com.byazt.ul.mi
    public void st(com.byazt.ul.ix ixVar) {
        ix(ixVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.ul.ix ixVar, int i) {
        if (i == 0 || i == 2) {
            com.byazt.ej.st.st(ixVar, this.st);
        } else if (i == 1) {
            com.byazt.ej.ix.st(ixVar, this.st);
        }
    }

    @Override // com.byazt.ul.mi
    public void st(final String str, final List<String> list, final boolean z, Map<String, String> map, final JSONObject jSONObject) {
        eb ebVar = this.st;
        if (ebVar == null) {
            ax.k("log_error", "track configManager is null");
            return;
        }
        final k k2 = ebVar.k();
        if (k2 == null || this.st.getContext() == null || k2.dm() == null || !k2.re()) {
            return;
        }
        if (k2.m() == 1) {
            if (list == null || list.isEmpty()) {
                return;
            }
        } else if (k2.m() == 0 && (TextUtils.isEmpty(str) || list == null || list.isEmpty())) {
            return;
        }
        if (this.st.v() && !st(this.st.getContext(), k2)) {
            if (re()) {
                k2.dm().execute(new com.byazt.bz.ix("trackFailed") { // from class: com.byazt.go.ix.3
                    @Override // java.lang.Runnable
                    public void run() {
                        ix.this.st(str, (List<String>) list, z, k2.m(), jSONObject);
                    }
                });
                return;
            } else {
                st(str, list, z, k2.m(), jSONObject);
                return;
            }
        }
        com.byazt.nn.st.st(this.st).st(str, list, z, map, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(String str, List<String> list, boolean z, int i, JSONObject jSONObject) {
        if (i == 0) {
            com.byazt.ej.st.st(str, list, z, this.st, jSONObject);
        } else if (i == 1) {
            com.byazt.ej.ix.st(str, list, z, this.st);
        }
    }

    @Override // com.byazt.ul.mi
    public void st(final String str) {
        eb ebVar = this.st;
        if (ebVar == null) {
            com.byazt.bw.l.l("log_error", "trackFailedUrls configManager is null", ebVar);
            return;
        }
        final k k2 = ebVar.k();
        if (k2 == null || this.st.getContext() == null || k2.dm() == null || !k2.re()) {
            return;
        }
        if (k2.m() == 0 && TextUtils.isEmpty(str)) {
            return;
        }
        if (this.st.v() && !st(this.st.getContext(), k2)) {
            if (re()) {
                k2.dm().execute(new com.byazt.bz.ix("trackFailed") { // from class: com.byazt.go.ix.4
                    @Override // java.lang.Runnable
                    public void run() {
                        ix.this.st(str, k2.m());
                    }
                });
                return;
            } else {
                st(str, k2.m());
                return;
            }
        }
        com.byazt.nn.st.st(this.st).st(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(String str, int i) {
        if (i == 0) {
            com.byazt.ej.st.st(str, this.st);
        } else if (i == 1) {
            com.byazt.ej.ix.st(str, this.st);
        }
    }

    @Override // com.byazt.ul.mi
    public void st() {
        lg lgVar = this.l;
        if (lgVar != null) {
            lgVar.st();
        }
    }
}
