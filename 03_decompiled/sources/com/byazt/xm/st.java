package com.byazt.xm;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.byazt.uj.v;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 204, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends v {
    public com.byazt.vj.st ix;
    public com.byazt.cft.dm st;

    public st(com.byazt.cft.dm dmVar) {
        this.st = dmVar;
        re();
    }

    private void re() {
        com.byazt.cft.dm dmVar = this.st;
        if (dmVar == null) {
            return;
        }
        dmVar.st(new com.byazt.rnh.st() { // from class: com.byazt.xm.st.1
            @Override // com.byazt.rnh.st
            public void eb() {
                if (st.this.ix instanceof com.byazt.rw.ix) {
                    ((com.byazt.rw.ix) st.this.ix).eb();
                }
            }

            @Override // com.byazt.rnh.st
            public void g_() {
                if (st.this.ix != null) {
                    st.this.ix.st(null);
                }
            }

            @Override // com.byazt.rnh.st
            public void h_() {
                if (st.this.ix != null) {
                    st.this.ix.st();
                }
            }

            @Override // com.byazt.rnh.st
            public void k() {
                if (st.this.ix != null) {
                    st.this.ix.l();
                }
            }

            @Override // com.byazt.rnh.st
            public void l() {
                if (st.this.ix != null) {
                    st.this.ix.ix();
                }
            }

            @Override // com.byazt.rnh.st
            public void re() {
                if (st.this.ix != null) {
                    st.this.ix.k();
                }
            }

            @Override // com.byazt.rnh.st
            public void st(com.byazt.rc.st stVar) {
                if (stVar == null || !(st.this.ix instanceof com.byazt.rw.ix)) {
                    return;
                }
                ((com.byazt.rw.ix) st.this.ix).st(stVar.st, stVar.ix);
            }

            @Override // com.byazt.rnh.st
            public void st(com.byazt.ucq.st stVar) {
                if (st.this.ix instanceof com.byazt.rw.ix) {
                    ((com.byazt.rw.ix) st.this.ix).ix(k.st(stVar));
                }
            }
        });
    }

    @Override // com.byazt.uj.v
    public com.byazt.yq.k eb() {
        return new dm(new ix(this.st));
    }

    @Override // com.byazt.uj.dm
    public void ix(Double d) {
    }

    @Override // com.byazt.uj.v
    public long k() {
        return Long.MAX_VALUE;
    }

    @Override // com.byazt.uj.v
    public int l() {
        return 0;
    }

    @Override // com.byazt.uj.dm
    public void st(Double d) {
    }

    @Override // com.byazt.uj.v
    public Map<String, Object> ix() {
        com.byazt.cft.dm dmVar = this.st;
        if (dmVar != null) {
            return dmVar.f();
        }
        return null;
    }

    @Override // com.byazt.uj.dm
    public void st(Double d, String str, String str2) {
    }

    @Override // com.byazt.uj.v
    public void st(com.byazt.vj.st stVar) {
        this.ix = stVar;
    }

    @Override // com.byazt.uj.v
    public void st(final com.byazt.pll.l lVar) {
        com.byazt.cft.dm dmVar = this.st;
        if (dmVar != null) {
            dmVar.st(new com.byazt.bru.ix() { // from class: com.byazt.xm.st.2
                @Override // com.byazt.bru.ix
                public void ix() {
                }

                @Override // com.byazt.bru.ix
                public void st() {
                    com.byazt.pll.l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.st();
                    }
                }

                @Override // com.byazt.bru.ix
                public void ix(long j, long j2, @Nullable String str, @Nullable String str2) {
                    com.byazt.pll.l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.l(j, j2, str, str2);
                    }
                }

                @Override // com.byazt.bru.ix
                public void st(long j, long j2, int i, int i2, @Nullable String str, @Nullable String str2) {
                    com.byazt.pll.l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.st(j, j2, str, str2);
                    }
                }

                @Override // com.byazt.bru.ix
                public void st(long j, long j2, @Nullable String str, @Nullable String str2) {
                    com.byazt.pll.l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.ix(j, j2, str, str2);
                    }
                }

                @Override // com.byazt.bru.ix
                public void st(long j, @Nullable String str, @Nullable String str2) {
                    com.byazt.pll.l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.st(j, str, str2);
                    }
                }

                @Override // com.byazt.bru.ix
                public void st(@Nullable String str, @Nullable String str2) {
                    com.byazt.pll.l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.st(str, str2);
                    }
                }
            });
        }
    }

    @Override // com.byazt.uj.v
    public int st() {
        com.byazt.cft.dm dmVar = this.st;
        if (dmVar != null) {
            return dmVar.iy();
        }
        return -1;
    }

    @Override // com.byazt.uj.v
    public void st(Activity activity) {
        com.byazt.cft.dm dmVar = this.st;
        if (dmVar != null) {
            dmVar.st(activity);
        }
    }

    @Override // com.byazt.uj.v
    public void st(Activity activity, Object obj, String str) {
        com.byazt.cft.dm dmVar = this.st;
        if (dmVar != null) {
            dmVar.ix(activity, obj, str);
        }
    }

    @Override // com.byazt.uj.dm
    public void st(com.byazt.pll.ix ixVar) {
        com.byazt.cft.dm dmVar = this.st;
        if (dmVar != null) {
            dmVar.st(ixVar);
        }
    }
}
