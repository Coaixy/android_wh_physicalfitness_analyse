package com.byazt.v;

import android.content.Context;
import com.byazt.id.lg;
import com.byazt.t.k;
import java.io.File;

@com.byazt.od.st(st = {0, 1, 98, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends st {
    public final File st;

    public File eb(String str) {
        return new File(this.st, str);
    }

    public void ix() {
        com.byazt.t.l.st().ix();
        Context context = k.getContext();
        if (context != null) {
            com.byazt.f.l.st(context).st(1);
        }
        for (File file : this.st.listFiles()) {
            try {
                file.delete();
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.byazt.v.st
    public File k(String str) {
        return eb(str);
    }

    @Override // com.byazt.v.st
    public File l(String str) {
        return eb(str);
    }

    public void st() {
        com.byazt.s.st.st(new lg("clear") { // from class: com.byazt.v.ix.1
            @Override // java.lang.Runnable
            public void run() {
                ix.this.ix();
            }
        });
    }
}
