package com.byazt.gs;

import android.content.Context;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.byazt.mjm.ax;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1409, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st implements com.byazt.sa.k {
    private void dm() {
        lg();
    }

    private void lg() {
        ix.ix(ix.st(ix.st(), "personal_ads_type", com.byazt.cm.st.v().ix().mi() ? "0" : "1"));
    }

    @Override // com.byazt.sa.k
    public long eb() {
        return 0L;
    }

    @Override // com.byazt.sa.k
    public Map<String, Object> ix(Context context, Map<String, Object> map) {
        return null;
    }

    @Override // com.byazt.sa.k
    public void k() {
    }

    @Override // com.byazt.sa.k
    public String l() {
        return com.byazt.ra.ix.k();
    }

    @Override // com.byazt.sa.k
    public void mi() {
    }

    @Override // com.byazt.sa.k
    public int re() {
        return 0;
    }

    @Override // com.byazt.sa.k
    public int st(com.byazt.mjm.l lVar) {
        return 0;
    }

    @Override // com.byazt.sa.k
    public String ix() {
        return com.byazt.ra.ix.l();
    }

    @Override // com.byazt.sa.k
    public String st() {
        return ix() + ".0";
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x0077, code lost:
    
        if (r4 != 8) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0084, code lost:
    
        if (r4 == 3) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x005f, code lost:
    
        if (r4 == 2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x006a, code lost:
    
        if (r4 == 4) goto L33;
     */
    @Override // com.byazt.sa.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String st(android.content.Context r19, java.util.Map<java.lang.String, java.lang.Object> r20) {
        /*
            Method dump skipped, instructions count: 613
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.gs.st.st(android.content.Context, java.util.Map):java.lang.String");
    }

    @Override // com.byazt.sa.k
    public void st(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        Object obj = map.get(com.byazt.sa.st.eb);
        int intValue = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
        if (intValue == 0 || intValue == 1) {
            com.byazt.ra.ix.st(intValue);
        }
    }

    @Override // com.byazt.sa.k
    public void st(ax axVar, SparseArray<Object> sparseArray) {
        com.byazt.cm.st.v().ix().ix(sparseArray);
        dm();
    }

    @Override // com.byazt.sa.ix
    public void st(@NonNull Context context, @NonNull Map<String, Object> map, @NonNull com.byazt.sa.l lVar) {
        lg();
        lVar.st();
    }
}
