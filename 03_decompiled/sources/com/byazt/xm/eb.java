package com.byazt.xm;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.byazt.uj.v;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 204, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends v {
    public com.byazt.vj.st ix;
    public com.byazt.cft.st st;

    public eb(com.byazt.cft.st stVar) {
        this.st = stVar;
        re();
    }

    private void re() {
        com.byazt.cft.st stVar = this.st;
        if (stVar == null) {
            return;
        }
        stVar.st(new com.byazt.gst.st() { // from class: com.byazt.xm.eb.1
            @Override // com.byazt.gst.st
            public void dm() {
                if (eb.this.ix instanceof com.byazt.rw.ix) {
                    ((com.byazt.rw.ix) eb.this.ix).mi();
                }
            }

            @Override // com.byazt.gst.st
            public void eb() {
                if (eb.this.ix instanceof com.byazt.rw.ix) {
                    ((com.byazt.rw.ix) eb.this.ix).eb();
                }
            }

            @Override // com.byazt.gst.st
            public void ix() {
                if (eb.this.ix != null) {
                    eb.this.ix.st();
                }
            }

            @Override // com.byazt.gst.st
            public void k() {
                if (eb.this.ix != null) {
                    eb.this.ix.l();
                }
            }

            @Override // com.byazt.gst.st
            public void l() {
                if (eb.this.ix != null) {
                    eb.this.ix.ix();
                }
            }

            @Override // com.byazt.gst.st
            public void mi() {
                if (eb.this.ix instanceof com.byazt.rw.ix) {
                    ((com.byazt.rw.ix) eb.this.ix).re();
                }
            }

            @Override // com.byazt.gst.st
            public void re() {
                if (eb.this.ix != null) {
                    eb.this.ix.k();
                }
            }

            @Override // com.byazt.gst.st
            public void st() {
                if (eb.this.ix != null) {
                    eb.this.ix.st(null);
                }
            }

            @Override // com.byazt.gst.st
            public void st(com.byazt.rc.st stVar2) {
                if (stVar2 == null || !(eb.this.ix instanceof com.byazt.rw.ix)) {
                    return;
                }
                ((com.byazt.rw.ix) eb.this.ix).st(stVar2.st, stVar2.ix);
            }

            @Override // com.byazt.gst.st
            public void st(com.byazt.ucq.st stVar2) {
                if (eb.this.ix instanceof com.byazt.rw.ix) {
                    ((com.byazt.rw.ix) eb.this.ix).ix(k.st(stVar2));
                }
            }
        });
    }

    @Override // com.byazt.uj.v
    public com.byazt.yq.k eb() {
        return new dm(new re(this.st));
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
        com.byazt.cft.st stVar = this.st;
        if (stVar != null) {
            return stVar.f();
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
        com.byazt.cft.st stVar = this.st;
        if (stVar != null) {
            stVar.st(new com.byazt.bru.ix() { // from class: com.byazt.xm.eb.2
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
        com.byazt.cft.st stVar = this.st;
        if (stVar != null) {
            return stVar.iy();
        }
        return -1;
    }

    @Override // com.byazt.uj.v
    public void st(Activity activity) {
        com.byazt.cft.st stVar = this.st;
        if (stVar != null) {
            stVar.st(activity);
        }
    }

    @Override // com.byazt.uj.v
    public void st(Activity activity, Object obj, String str) {
        com.byazt.cft.st stVar = this.st;
        if (stVar != null) {
            stVar.st(activity, obj, str);
        }
    }

    @Override // com.byazt.uj.dm
    public void st(com.byazt.pll.ix ixVar) {
        com.byazt.cft.st stVar = this.st;
        if (stVar != null) {
            stVar.st(ixVar);
        }
    }
}
