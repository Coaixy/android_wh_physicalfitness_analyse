package com.byazt.fd;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 258, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix implements com.byazt.jw.eb {
    public List<k> st = new ArrayList();

    public ix(View view, List<com.byazt.ft.st> list) {
        Iterator<com.byazt.ft.st> it = list.iterator();
        while (it.hasNext()) {
            k st = l.st().st(view, it.next());
            if (st != null) {
                this.st.add(st);
            }
        }
    }

    @Override // com.byazt.jw.eb
    public void ix() {
        Iterator<k> it = this.st.iterator();
        while (it.hasNext()) {
            try {
                it.next().ix();
            } catch (Exception unused) {
            }
        }
    }

    public void st() {
        Iterator<k> it = this.st.iterator();
        while (it.hasNext()) {
            try {
                it.next().l();
            } catch (Exception unused) {
            }
        }
    }
}
