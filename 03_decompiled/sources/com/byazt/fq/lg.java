package com.byazt.fq;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.hv.EmptyView;
import com.byazt.sn.st;
import com.byazt.tmb.d;
import com.byazt.tmb.zw;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 268, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class lg {
    public SoftReference<com.byazt.pll.l> dm;
    public com.byazt.rv.st eb;
    public zw ix;
    public l k;
    public FrameLayout l;
    public Handler lg = new Handler(Looper.getMainLooper());
    public SoftReference<com.byazt.fq.st> mi;
    public com.byazt.sv.l re;
    public Context st;

    public interface st {
        Context getActivity();

        void ix();

        void st();

        void st(long j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        this.lg.postDelayed(new Runnable() { // from class: com.byazt.fq.lg.4
            @Override // java.lang.Runnable
            public void run() {
                if (!com.byazt.ewo.re.st) {
                    lg.this.ix();
                    return;
                }
                com.byazt.ewo.re.st = false;
                if (lg.this.re instanceof com.byazt.pq.st) {
                    ((com.byazt.pq.st) lg.this.re).dm().st(new com.byazt.qn.st() { // from class: com.byazt.fq.lg.4.1
                        @Override // com.byazt.qn.st
                        public void st() {
                            lg.this.ix();
                        }
                    });
                }
            }
        }, 100L);
    }

    public void ix() {
        l lVar = this.k;
        if (lVar != null) {
            lVar.ix();
        }
    }

    public void st(Context context, zw zwVar) {
        this.st = context;
        this.ix = zwVar;
        this.l = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.l.setLayoutParams(layoutParams);
        d.ix(this.ix);
    }

    public ViewGroup st() {
        return this.l;
    }

    public void st(String str, int i, com.byazt.fq.st stVar, com.byazt.pll.l lVar) {
        this.mi = new SoftReference<>(stVar);
        if (lVar != null) {
            this.dm = new SoftReference<>(lVar);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("splash_show_type", Integer.valueOf(i));
        com.byazt.rv.st stVar2 = new com.byazt.rv.st(this.st, this.ix, str, 4);
        ((com.byazt.sn.st) stVar2.st(com.byazt.sn.st.class)).st(this);
        ((com.byazt.cbt.st) stVar2.st(com.byazt.cbt.st.class)).st(hashMap);
        SoftReference<com.byazt.pll.l> softReference = this.dm;
        if (softReference == null) {
            st(str, this.l, null);
        } else {
            st(str, this.l, softReference.get());
        }
        ((com.byazt.sn.st) stVar2.st(com.byazt.sn.st.class)).st(this.re);
        ((com.byazt.sn.st) stVar2.st(com.byazt.sn.st.class)).st(new st.InterfaceC0272st() { // from class: com.byazt.fq.lg.1
            @Override // com.byazt.sn.st.InterfaceC0272st
            public void st(View view, int i2) {
                if (lg.this.mi != null && lg.this.mi.get() != null) {
                    ((com.byazt.fq.st) lg.this.mi.get()).ix();
                }
                lg.this.l();
            }
        });
        this.eb = stVar2;
        l lVar2 = this.k;
        if (lVar2 != null) {
            lVar2.st(stVar2);
        }
    }

    private com.byazt.sv.l st(zw zwVar, String str) {
        if (zwVar.hb() == 4) {
            return com.byazt.ln.dm.st(this.st, zwVar, str);
        }
        return null;
    }

    private void st(String str, final ViewGroup viewGroup, com.byazt.pll.l lVar) {
        zw zwVar = this.ix;
        if (zwVar == null || this.st == null || viewGroup == null) {
            return;
        }
        this.re = st(zwVar, str);
        EmptyView emptyView = new EmptyView(this.st, viewGroup, this.ix.pf());
        emptyView.st(this.ix, str);
        emptyView.setAdType(3);
        viewGroup.addView(emptyView);
        if (lVar != null) {
            st(lVar);
        }
        emptyView.setCallback(new EmptyView.st() { // from class: com.byazt.fq.lg.2
            @Override // com.byazt.hv.EmptyView.st
            public void ix() {
                if (lg.this.re != null) {
                    lg.this.re.l();
                }
            }

            @Override // com.byazt.hv.EmptyView.st
            public void st(View view, Map<String, Object> map) {
            }

            @Override // com.byazt.hv.EmptyView.st
            public void st(boolean z) {
                if (lg.this.re != null && z) {
                    lg.this.re.ix();
                }
                lg.this.st(z);
            }

            @Override // com.byazt.hv.EmptyView.st
            public void st() {
                ViewGroup viewGroup2;
                Context context;
                if (lg.this.re != null) {
                    lg.this.re.st();
                }
                if (lg.this.re == null || (viewGroup2 = viewGroup) == null || viewGroup2.getParent() == null) {
                    return;
                }
                try {
                    context = ((View) viewGroup.getParent()).getContext();
                } catch (Exception unused) {
                    context = null;
                }
                if (context == null || !(context instanceof Activity)) {
                    return;
                }
                lg.this.re.st((Activity) context);
            }
        });
    }

    private void st(final com.byazt.pll.l lVar) {
        com.byazt.sv.l lVar2 = this.re;
        if (lVar2 == null) {
            return;
        }
        lVar2.st(new com.byazt.sv.st() { // from class: com.byazt.fq.lg.3
            @Override // com.byazt.sv.st
            public void ix(long j, long j2, String str, String str2) {
                com.byazt.pll.l lVar3 = lVar;
                if (lVar3 != null) {
                    lVar3.ix(j, j2, str, str2);
                }
            }

            @Override // com.byazt.sv.st
            public void l(long j, long j2, String str, String str2) {
                com.byazt.pll.l lVar3 = lVar;
                if (lVar3 != null) {
                    lVar3.l(j, j2, str, str2);
                }
            }

            @Override // com.byazt.sv.st
            public void st() {
                com.byazt.pll.l lVar3 = lVar;
                if (lVar3 != null) {
                    lVar3.st();
                }
            }

            @Override // com.byazt.sv.st
            public void st(long j, long j2, String str, String str2) {
                com.byazt.pll.l lVar3 = lVar;
                if (lVar3 != null) {
                    lVar3.st(j, j2, str, str2);
                }
            }

            @Override // com.byazt.sv.st
            public void st(long j, String str, String str2) {
                com.byazt.pll.l lVar3 = lVar;
                if (lVar3 != null) {
                    lVar3.st(j, str, str2);
                }
            }

            @Override // com.byazt.sv.st
            public void st(String str, String str2) {
                com.byazt.pll.l lVar3 = lVar;
                if (lVar3 != null) {
                    lVar3.st(str, str2);
                }
            }
        });
    }

    public void st(int i) {
        if (i == 2 && d.st(this.ix)) {
            this.k = new k();
        }
        l lVar = this.k;
        if (lVar != null) {
            lVar.st(this.st, this.l, this.ix);
            this.k.st(this.eb);
        }
    }

    public void st(com.byazt.sq.k kVar, st stVar) {
        l lVar = this.k;
        if (lVar != null) {
            lVar.st(kVar, stVar);
        }
    }

    public void st(boolean z) {
        l lVar = this.k;
        if (lVar != null) {
            lVar.st(z);
        }
    }
}
