package com.byazt.ykm;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.byazt.mjm.mi;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 73, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends com.byazt.uh.l {
    public com.byazt.mjm.ix st;

    public ix(Activity activity, Map<String, Object> map, com.byazt.sx.l lVar) {
        if (lVar == null || activity == null) {
            return;
        }
        if (map != null) {
            this.st = lVar.st(activity, map);
        } else {
            this.st = lVar.st(activity);
        }
    }

    @Override // com.byazt.uh.l
    public void st() {
        com.byazt.mjm.ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.st();
        }
    }

    @Override // com.byazt.uh.l
    public void st(final com.byazt.ml.st stVar) {
        com.byazt.mjm.ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.st(new mi() { // from class: com.byazt.ykm.ix.1
                @Override // com.byazt.mjm.mi
                public void ix() {
                    com.byazt.ml.st stVar2 = stVar;
                    if (stVar2 != null) {
                        stVar2.ix();
                    }
                }

                @Override // com.byazt.mjm.mi
                public void st(int i, @Nullable String str) {
                    com.byazt.ml.st stVar2 = stVar;
                    if (stVar2 != null) {
                        stVar2.st(i, str);
                    }
                }

                @Override // com.byazt.mjm.mi
                public void st() {
                    com.byazt.ml.st stVar2 = stVar;
                    if (stVar2 != null) {
                        stVar2.st();
                    }
                }
            });
        }
    }

    public ix(com.byazt.mjm.ix ixVar) {
        this.st = ixVar;
    }
}
