package com.byazt.mt;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.byazt.cft.t;
import com.byazt.eqa.k;
import com.byazt.yq.mi;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 872, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends com.byazt.uj.ix {
    public k eb = new k() { // from class: com.byazt.mt.st.2
        @Override // com.byazt.eqa.k
        public Activity getActivity() {
            return null;
        }

        @Override // com.byazt.eqa.k
        public void ix() {
            if (st.this.l != null) {
                st.this.l.ix();
            }
        }

        @Override // com.byazt.eqa.k
        public void l() {
            if (st.this.l != null) {
                st.this.l.st();
            }
        }

        @Override // com.byazt.eqa.k
        public void st() {
            if (st.this.l != null) {
                st.this.l.st(st.this);
            }
        }
    };
    public com.byazt.wc.st ix;
    public com.byazt.ym.st k;
    public com.byazt.wc.ix l;
    public t st;

    public st(t tVar, com.byazt.ym.st stVar) {
        this.st = tVar;
        this.k = stVar;
        lg();
    }

    private void lg() {
        this.st.st(new com.byazt.eqa.ix() { // from class: com.byazt.mt.st.1
            @Override // com.byazt.eqa.ix
            public void eb() {
                if (st.this.ix != null) {
                    st.this.ix.st(st.this);
                }
            }

            @Override // com.byazt.eqa.ix
            public void ix(int i) {
                if (st.this.ix != null) {
                    st.this.ix.st(st.this, i);
                }
            }

            @Override // com.byazt.eqa.ix
            public void k() {
                if (st.this.ix != null) {
                    st.this.ix.ix(st.this);
                }
            }

            @Override // com.byazt.eqa.ix
            public void st(com.byazt.rc.st stVar) {
                if (st.this.k == null || stVar == null) {
                    return;
                }
                st.this.k.st(st.this, new com.byazt.bg.st(stVar.st, stVar.ix));
            }

            @Override // com.byazt.eqa.ix
            public void st(int i) {
                if (st.this.ix != null) {
                    st.this.ix.st(st.this, i);
                }
            }
        });
        this.st.st(this.eb);
    }

    @Override // com.byazt.uj.ix
    public mi dm() {
        return new com.byazt.vm.st(new ix(this.st));
    }

    @Override // com.byazt.uj.ix
    public int eb() {
        t tVar = this.st;
        if (tVar != null) {
            return tVar.iy();
        }
        return -1;
    }

    @Override // com.byazt.uj.ix
    public String ix() {
        return null;
    }

    @Override // com.byazt.uj.ix
    public View k() {
        t tVar = this.st;
        if (tVar != null) {
            return tVar.re();
        }
        return null;
    }

    @Override // com.byazt.uj.ix
    public void mi() {
        t tVar = this.st;
        if (tVar != null) {
            tVar.x();
        }
    }

    @Override // com.byazt.uj.ix
    public Map<String, Object> re() {
        t tVar = this.st;
        if (tVar != null) {
            return tVar.f();
        }
        return null;
    }

    @Override // com.byazt.uj.dm
    public void st(Double d) {
    }

    @Override // com.byazt.uj.dm
    public void ix(Double d) {
    }

    @Override // com.byazt.uj.ix
    public View l() {
        t tVar = this.st;
        if (tVar != null) {
            return tVar.i();
        }
        return null;
    }

    @Override // com.byazt.uj.dm
    public void st(Double d, String str, String str2) {
    }

    @Override // com.byazt.uj.ix
    public PluginValueSet st() {
        return com.byazt.n.st.st(super.st()).st(1, com.byazt.ra.ix.st()).ix();
    }

    @Override // com.byazt.uj.ix
    public void st(final com.byazt.pll.l lVar) {
        t tVar = this.st;
        if (tVar != null) {
            tVar.st(new com.byazt.bru.ix() { // from class: com.byazt.mt.st.3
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

    @Override // com.byazt.uj.ix
    public void st(com.byazt.wc.st stVar) {
        this.ix = stVar;
    }

    @Override // com.byazt.uj.ix
    public void st(com.byazt.wc.ix ixVar) {
        this.l = ixVar;
    }

    @Override // com.byazt.uj.ix
    public void st(ViewGroup viewGroup) {
        t tVar = this.st;
        if (tVar == null || viewGroup == null) {
            return;
        }
        tVar.st(viewGroup);
    }

    @Override // com.byazt.uj.ix
    public void st(ViewGroup viewGroup, Activity activity) {
        t tVar = this.st;
        if (tVar == null || viewGroup == null || activity == null) {
            return;
        }
        tVar.st(viewGroup, activity);
    }

    @Override // com.byazt.uj.dm
    public void st(com.byazt.pll.ix ixVar) {
        t tVar = this.st;
        if (tVar != null) {
            tVar.st(ixVar);
        }
    }
}
