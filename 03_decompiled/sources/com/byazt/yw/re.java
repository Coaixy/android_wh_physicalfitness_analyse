package com.byazt.yw;

import android.os.Bundle;
import com.byazt.gk.dm;
import com.byazt.gk.lg;
import com.byazt.oeb.m;
import com.byazt.oeb.t;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1598, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re extends ix {
    public static final long[] ix = {60000};
    public boolean k;
    public long l;

    public re(k kVar) {
        super(kVar);
        this.k = true;
    }

    @Override // com.byazt.yw.ix
    public long[] ix() {
        return ix;
    }

    @Override // com.byazt.yw.ix
    public String k() {
        return "s";
    }

    @Override // com.byazt.yw.ix
    public boolean l() {
        Bundle st;
        long currentTimeMillis = System.currentTimeMillis();
        mi re = this.st.re();
        if (re != null && (st = re.st(currentTimeMillis, 50000L)) != null) {
            com.byazt.un.st.st("play_session", st, 1);
            com.byazt.un.st.ix();
        }
        com.byazt.oyg.ix ix2 = this.st.ix();
        lg k = this.st.k();
        if (k.sl() != 0) {
            JSONObject l = t.l(k.st());
            if (l != null) {
                st(ix2.st(l));
                this.l = System.currentTimeMillis();
                return true;
            }
            m.ix((Throwable) null);
        }
        return false;
    }

    public void st(boolean z) {
        this.k = z;
    }

    @Override // com.byazt.yw.ix
    public long st() {
        long c = this.st.l().c();
        if (c > 60000 || c <= 0) {
            c = 60000;
        }
        ix[0] = c;
        return this.l + c;
    }

    private void st(ArrayList<com.byazt.oyg.mi> arrayList) {
        int i;
        com.byazt.oyg.ix ix2 = this.st.ix();
        ArrayList<com.byazt.oyg.mi> arrayList2 = new ArrayList<>();
        ArrayList<com.byazt.oyg.mi> arrayList3 = new ArrayList<>();
        dm l = this.st.l();
        ArrayList arrayList4 = new ArrayList();
        if (!arrayList.isEmpty()) {
            arrayList4.addAll(arrayList);
        }
        ArrayList<com.byazt.oyg.mi> st = ix2.st();
        if (!st.isEmpty()) {
            arrayList4.addAll(st);
        }
        if (arrayList4.size() > 0) {
            Iterator it = arrayList4.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                com.byazt.oyg.mi miVar = (com.byazt.oyg.mi) it.next();
                byte[] bArr = miVar.sl;
                if (bArr != null && bArr.length > 0) {
                    if (this.k) {
                        k kVar = this.st;
                        i = com.byazt.co.st.st(com.byazt.co.ix.st(kVar, kVar.getContext(), this.st.k().st()), miVar.sl, l);
                    } else {
                        i = 200;
                    }
                    if (com.byazt.co.st.st(i)) {
                        if (arrayList.contains(miVar)) {
                            miVar.ax = i;
                            arrayList3.add(miVar);
                        }
                    } else if (i == 200) {
                        arrayList2.add(miVar);
                    } else {
                        miVar.ax = i;
                        arrayList3.add(miVar);
                    }
                } else {
                    arrayList2.add(miVar);
                }
            }
            if (arrayList2.size() > 0 || arrayList3.size() > 0) {
                ix2.setResult(arrayList2, arrayList3, arrayList);
            }
            m.k(k() + PPSLabelView.Code + arrayList2.size() + PPSLabelView.Code + arrayList4.size(), null);
        }
    }
}
