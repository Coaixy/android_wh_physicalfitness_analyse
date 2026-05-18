package com.byazt.lq;

import android.text.TextUtils;
import com.byazt.wg.k;
import com.byazt.wg.l;

@com.byazt.od.st(st = {0, 1, 1053, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class l {
    public String ix;
    public com.byazt.yl.st st;

    public void ix() {
        com.byazt.yl.st stVar = this.st;
        if (stVar != null) {
            stVar.st(this.ix, com.byazt.sh.st.REQ);
        }
    }

    public void st() {
        com.byazt.yl.st stVar = this.st;
        if (stVar != null) {
            stVar.st(this.ix, com.byazt.sh.st.START);
        }
    }

    public void st(final boolean z) {
        com.byazt.yl.st stVar = this.st;
        if (stVar != null) {
            stVar.st(this.ix, new l.st() { // from class: com.byazt.lq.l.1
                @Override // com.byazt.wg.l.st
                public void st(com.byazt.wg.st stVar2) {
                    if (stVar2 instanceof st) {
                        ((st) stVar2).ix = z;
                    }
                }
            });
            this.st.st(this.ix, com.byazt.sh.st.RECEIVE);
        }
    }

    public void st(final String str, final boolean z, final com.byazt.th.l lVar) {
        com.byazt.yl.st stVar = this.st;
        if (stVar != null) {
            stVar.st(this.ix, new l.st() { // from class: com.byazt.lq.l.2
                @Override // com.byazt.wg.l.st
                public void st(com.byazt.wg.st stVar2) {
                    if (stVar2 instanceof st) {
                        st stVar3 = (st) stVar2;
                        stVar3.l = z;
                        stVar3.k = lVar;
                        if (TextUtils.isEmpty(str)) {
                            return;
                        }
                        stVar3.eb.add(str);
                    }
                }
            });
            if (!TextUtils.isEmpty(str)) {
                ((com.byazt.yl.ix) k.st(1)).st(str, new l.st() { // from class: com.byazt.lq.l.3
                    @Override // com.byazt.wg.l.st
                    public void st(com.byazt.wg.st stVar2) {
                        if (stVar2 instanceof ix) {
                            ((ix) stVar2).st = l.this.ix;
                        }
                    }
                });
            }
            this.st.st(this.ix, com.byazt.sh.st.LOADED);
        }
    }
}
