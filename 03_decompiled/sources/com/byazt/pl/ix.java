package com.byazt.pl;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.ty.t;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.framework.common.BundleUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 265, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public String dm;
    public double eb;
    public t lg;
    public double mi;
    public int re;
    public Map<String, l> st = new HashMap();
    public Map<String, l> ix = new HashMap();
    public Map<String, l> l = new HashMap();
    public double k = Math.random();

    @com.byazt.od.st(st = {0, 1, 265, 293})
    /* renamed from: com.byazt.pl.ix$ix, reason: collision with other inner class name */
    public static class C0247ix {
        public float eb;
        public int ix;
        public double k;
        public int l;
        public float st;

        public static JSONObject st(C0247ix c0247ix) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(TtmlNode.ATTR_TTS_FONT_SIZE, c0247ix.st);
                jSONObject.put("letterSpacing", c0247ix.ix);
                jSONObject.put("lineHeight", c0247ix.k);
                jSONObject.put("maxWidth", c0247ix.eb);
                jSONObject.put(TtmlNode.ATTR_TTS_FONT_WEIGHT, c0247ix.l);
            } catch (JSONException e) {
                ax.st(e);
            }
            return jSONObject;
        }
    }

    @com.byazt.od.st(st = {0, 1, 265, 2330})
    public static class l {
        public float ix;
        public float st;

        public l() {
        }

        public String toString() {
            return "UnitSize{width=" + this.st + ", height=" + this.ix + '}';
        }

        public l(float f, float f2) {
            this.st = f;
            this.ix = f2;
        }
    }

    @com.byazt.od.st(st = {0, 1, 265, 29})
    public static class st implements Cloneable {
        public boolean ix;
        public float l;
        public float st;

        public Object clone() {
            try {
                return (st) super.clone();
            } catch (CloneNotSupportedException e) {
                ax.st(e);
                return null;
            }
        }
    }

    public ix(double d, int i, double d2, String str, t tVar) {
        this.eb = d;
        this.re = i;
        this.mi = d2;
        this.dm = str;
        this.lg = tVar;
    }

    private l eb(com.byazt.ft.dm dmVar, float f, float f2) {
        String str = dmVar.l() + BundleUtil.UNDERLINE_TAG + f + BundleUtil.UNDERLINE_TAG + f2;
        if (this.l.containsKey(str)) {
            return this.l.get(str);
        }
        l re = re(dmVar, f, f2);
        this.l.put(str, re);
        return re;
    }

    private l re(com.byazt.ft.dm dmVar, float f, float f2) {
        com.byazt.ft.re eb = dmVar.m().eb();
        float f3 = eb.f();
        int ja = eb.ja();
        double a2 = eb.a();
        int nh = eb.nh();
        boolean zw = eb.zw();
        boolean s = eb.s();
        int gu = eb.gu();
        C0247ix c0247ix = new C0247ix();
        c0247ix.st = f3;
        c0247ix.ix = ja;
        c0247ix.l = nh;
        c0247ix.k = a2;
        c0247ix.eb = f;
        return st(dmVar.m().ix(), c0247ix, zw, s, gu, dmVar);
    }

    public l ix(com.byazt.ft.dm dmVar, float f, float f2) {
        l lVar = new l();
        if (dmVar.m().eb() == null) {
            return lVar;
        }
        l eb = eb(dmVar, f, f2);
        float f3 = eb.st;
        float f4 = eb.ix;
        lVar.st = Math.min(f3, f);
        lVar.ix = Math.min(f4, f2);
        return lVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.byazt.pl.ix.l k(com.byazt.ft.dm r21, float r22, float r23) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.pl.ix.k(com.byazt.ft.dm, float, float):com.byazt.pl.ix$l");
    }

    public l l(com.byazt.ft.dm dmVar, float f, float f2) {
        if (dmVar == null) {
            return null;
        }
        l st2 = st(dmVar);
        if (st2 != null && (st2.st != 0.0f || st2.ix != 0.0f)) {
            return st2;
        }
        l k = k(dmVar, f, f2);
        st(dmVar, k);
        return k;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.byazt.pl.ix.l st(com.byazt.ft.dm r13, float r14, float r15) {
        /*
            r12 = this;
            com.byazt.ft.eb r0 = r13.m()
            java.lang.String r0 = r0.ix()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 0
            if (r0 == 0) goto L23
            com.byazt.ft.eb r0 = r13.m()
            com.byazt.ft.re r0 = r0.eb()
            java.lang.String r0 = r0.aa()
            if (r0 != 0) goto L23
            com.byazt.pl.ix$l r13 = new com.byazt.pl.ix$l
            r13.<init>(r1, r1)
            return r13
        L23:
            com.byazt.ft.eb r0 = r13.m()
            java.lang.String r0 = r0.getType()
            java.lang.String r2 = "creative-playable-bait"
            boolean r0 = android.text.TextUtils.equals(r0, r2)
            if (r0 == 0) goto L39
            com.byazt.pl.ix$l r13 = new com.byazt.pl.ix$l
            r13.<init>(r1, r1)
            return r13
        L39:
            float r0 = r13.dm()
            float r1 = r13.lg()
            com.byazt.ft.eb r2 = r13.m()
            com.byazt.ft.re r2 = r2.eb()
            java.lang.String r3 = r2.qj()
            java.lang.String r2 = r2.gi()
            int r4 = r13.t()
            float r4 = (float) r4
            int r5 = r13.ax()
            float r5 = (float) r5
            float r6 = r13.ek()
            float r7 = r13.e()
            java.lang.String r8 = "fixed"
            boolean r9 = android.text.TextUtils.equals(r3, r8)
            java.lang.String r10 = "flex"
            java.lang.String r11 = "auto"
            if (r9 == 0) goto L86
            float r14 = java.lang.Math.min(r0, r14)
            boolean r0 = android.text.TextUtils.equals(r2, r11)
            if (r0 == 0) goto Lb7
            float r0 = r14 - r6
            float r1 = r15 - r7
            com.byazt.pl.ix$l r13 = r12.ix(r13, r0, r1)
            float r13 = r13.ix
        L83:
            float r1 = r13 + r7
            goto Lb7
        L86:
            boolean r9 = android.text.TextUtils.equals(r3, r11)
            if (r9 == 0) goto L9f
            float r14 = r14 - r6
            float r0 = r15 - r7
            com.byazt.pl.ix$l r13 = r12.ix(r13, r14, r0)
            float r14 = r13.st
            float r14 = r14 + r6
            boolean r0 = android.text.TextUtils.equals(r2, r11)
            if (r0 == 0) goto Lb7
            float r13 = r13.ix
            goto L83
        L9f:
            boolean r3 = android.text.TextUtils.equals(r3, r10)
            if (r3 == 0) goto Lb6
            boolean r0 = android.text.TextUtils.equals(r2, r11)
            if (r0 == 0) goto Lb7
            float r0 = r14 - r6
            float r1 = r15 - r7
            com.byazt.pl.ix$l r13 = r12.ix(r13, r0, r1)
            float r13 = r13.ix
            goto L83
        Lb6:
            r14 = r0
        Lb7:
            java.lang.String r13 = "scale"
            boolean r13 = android.text.TextUtils.equals(r2, r13)
            if (r13 == 0) goto Ld9
            float r13 = r14 - r4
            float r13 = r13 / r1
            int r13 = java.lang.Math.round(r13)
            float r13 = (float) r13
            float r13 = r13 + r5
            int r0 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r0 <= 0) goto Ld7
            float r13 = r15 - r5
            float r13 = r13 * r1
            int r13 = java.lang.Math.round(r13)
            float r13 = (float) r13
            float r14 = r13 + r4
            goto Led
        Ld7:
            r15 = r13
            goto Led
        Ld9:
            boolean r13 = android.text.TextUtils.equals(r2, r8)
            if (r13 == 0) goto Le5
            float r1 = r1 + r5
            float r15 = java.lang.Math.min(r1, r15)
            goto Led
        Le5:
            boolean r13 = android.text.TextUtils.equals(r2, r10)
            if (r13 == 0) goto Lec
            goto Led
        Lec:
            r15 = r1
        Led:
            com.byazt.pl.ix$l r13 = new com.byazt.pl.ix$l
            r13.<init>()
            r13.st = r14
            r13.ix = r15
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.pl.ix.st(com.byazt.ft.dm, float, float):com.byazt.pl.ix$l");
    }

    private l l(List<com.byazt.ft.dm> list, float f, float f2) {
        float f3;
        k(list);
        l lVar = new l();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (com.byazt.ft.dm dmVar : list) {
            com.byazt.ft.re eb = dmVar.m().eb();
            if (eb.sp() == 1 || eb.sp() == 2) {
                arrayList.add(dmVar);
            }
            if (eb.sp() != 1 && eb.sp() != 2) {
                arrayList2.add(dmVar);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            l((com.byazt.ft.dm) it.next(), f, f2);
        }
        if (arrayList2.size() <= 0) {
            return lVar;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<com.byazt.ft.dm> it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Float.valueOf(l(it2.next(), f, f2).st));
        }
        ArrayList arrayList4 = new ArrayList();
        int i = 0;
        while (true) {
            if (i >= arrayList2.size()) {
                break;
            }
            com.byazt.ft.dm dmVar2 = arrayList2.get(i);
            String qj = dmVar2.m().eb().qj();
            float dm = dmVar2.dm();
            boolean equals = TextUtils.equals(qj, "flex");
            if (TextUtils.equals(qj, "auto")) {
                List<List<com.byazt.ft.dm>> iy = dmVar2.iy();
                if (iy != null && iy.size() > 0) {
                    Iterator<List<com.byazt.ft.dm>> it3 = iy.iterator();
                    while (it3.hasNext()) {
                        if (ix(it3.next())) {
                            equals = true;
                            break;
                        }
                    }
                }
                equals = false;
            }
            st stVar = new st();
            if (!equals) {
                dm = ((Float) arrayList3.get(i)).floatValue();
            }
            stVar.st = dm;
            stVar.ix = !equals;
            if (equals) {
                f3 = ((Float) arrayList3.get(i)).floatValue();
            }
            stVar.l = f3;
            arrayList4.add(stVar);
            i++;
        }
        st(arrayList4, f, arrayList2);
        List<st> st2 = m.st(f, arrayList4);
        float f4 = 0.0f;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            f4 += st2.get(i2).st;
            if (((Float) arrayList3.get(i2)).floatValue() != st2.get(i2).st) {
                k(arrayList2.get(i2));
            }
        }
        Iterator<com.byazt.ft.dm> it4 = arrayList2.iterator();
        int i3 = 0;
        boolean z = false;
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            i3++;
            if (!ix(it4.next())) {
                z = false;
                break;
            }
            if (i3 == arrayList2.size()) {
                z = true;
            }
        }
        f3 = z ? f2 : 0.0f;
        ArrayList arrayList5 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            com.byazt.ft.dm dmVar3 = arrayList2.get(i4);
            l l2 = l(dmVar3, st2.get(i4).st, f2);
            if (!ix(dmVar3)) {
                f3 = Math.max(f3, l2.ix);
            }
            arrayList5.add(l2);
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            arrayList6.add(Float.valueOf(((l) it5.next()).ix));
        }
        if (!z) {
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                com.byazt.ft.dm dmVar4 = arrayList2.get(i5);
                if (ix(dmVar4) && ((Float) arrayList6.get(i5)).floatValue() != f3) {
                    k(dmVar4);
                    l(dmVar4, st2.get(i5).st, f3);
                }
            }
        }
        lVar.st = f4;
        lVar.ix = f3;
        return lVar;
    }

    private boolean ix(List<com.byazt.ft.dm> list) {
        List<List<com.byazt.ft.dm>> iy;
        Iterator<com.byazt.ft.dm> it = list.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().m().eb().qj(), "flex")) {
                return true;
            }
        }
        while (true) {
            boolean z = false;
            for (com.byazt.ft.dm dmVar : list) {
                if (TextUtils.equals(dmVar.m().eb().qj(), "auto") && (iy = dmVar.iy()) != null) {
                    int i = 0;
                    for (List<com.byazt.ft.dm> list2 : iy) {
                        i++;
                        if (!ix(list2)) {
                            break;
                        }
                        if (i == list2.size()) {
                            z = true;
                        }
                    }
                }
            }
            return z;
        }
    }

    private String eb(com.byazt.ft.dm dmVar) {
        return dmVar.l();
    }

    private l ix(List<com.byazt.ft.dm> list, float f, float f2) {
        l st2 = st(list);
        if (st2 != null && (st2.st != 0.0f || st2.ix != 0.0f)) {
            return st2;
        }
        l l2 = l(list, f, f2);
        st(list, l2);
        return l2;
    }

    private boolean ix(com.byazt.ft.dm dmVar) {
        if (dmVar == null) {
            return false;
        }
        if (TextUtils.equals(dmVar.m().eb().gi(), "flex")) {
            return true;
        }
        return l(dmVar);
    }

    private l st(String str, C0247ix c0247ix, boolean z, boolean z2, int i, com.byazt.ft.dm dmVar) {
        return v.st(str, dmVar.m().getType(), C0247ix.st(c0247ix).toString(), z, z2, i, dmVar, this.eb, this.re, this.mi, this.dm, this.lg);
    }

    private void st(List<List<com.byazt.ft.dm>> list, float f, float f2) {
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<List<com.byazt.ft.dm>> it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (st(it.next(), false)) {
                z = true;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (List<com.byazt.ft.dm> list2 : list) {
            st stVar = new st();
            boolean st2 = st(list2, !z);
            stVar.st = st2 ? 1.0f : ix(list2, f, f2).ix;
            stVar.ix = !st2;
            arrayList.add(stVar);
        }
        List<st> st3 = m.st(f2, arrayList);
        for (int i = 0; i < list.size(); i++) {
            if (((st) arrayList.get(i)).st != st3.get(i).st) {
                List<com.byazt.ft.dm> list3 = list.get(i);
                l(list3);
                ix(list3, f, st3.get(i).st);
            }
        }
    }

    private void k(com.byazt.ft.dm dmVar) {
        this.st.remove(eb(dmVar));
        List<List<com.byazt.ft.dm>> iy = dmVar.iy();
        if (iy == null || iy.size() <= 0) {
            return;
        }
        Iterator<List<com.byazt.ft.dm>> it = iy.iterator();
        while (it.hasNext()) {
            l(it.next());
        }
    }

    private String k(List<com.byazt.ft.dm> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            String l2 = list.get(i).l();
            if (i < list.size() - 1) {
                sb.append(l2);
                sb.append("-");
            } else {
                sb.append(l2);
            }
        }
        return sb.toString();
    }

    private boolean st(List<com.byazt.ft.dm> list, boolean z) {
        for (com.byazt.ft.dm dmVar : list) {
            com.byazt.ft.re eb = dmVar.m().eb();
            String gi = eb.gi();
            if (TextUtils.equals(gi, "flex") || (z && ((TextUtils.equals(eb.qj(), "flex") && TextUtils.equals(eb.gi(), "scale") && com.byazt.ft.eb.st.get(dmVar.m().getType()).intValue() == 7) || TextUtils.equals(gi, "flex")))) {
                return true;
            }
        }
        Iterator<com.byazt.ft.dm> it = list.iterator();
        while (it.hasNext()) {
            if (l(it.next())) {
                return true;
            }
        }
        return false;
    }

    private boolean l(com.byazt.ft.dm dmVar) {
        List<List<com.byazt.ft.dm>> iy;
        if (!dmVar.f() && TextUtils.equals(dmVar.m().eb().gi(), "auto") && (iy = dmVar.iy()) != null && iy.size() > 0) {
            if (iy.size() == 1) {
                Iterator<com.byazt.ft.dm> it = iy.get(0).iterator();
                while (it.hasNext()) {
                    if (!ix(it.next())) {
                        return false;
                    }
                }
                return true;
            }
            Iterator<List<com.byazt.ft.dm>> it2 = iy.iterator();
            while (it2.hasNext()) {
                if (st(it2.next(), true)) {
                    return true;
                }
            }
        }
        return false;
    }

    private void st(List<st> list, float f, List<com.byazt.ft.dm> list2) {
        float f2 = 0.0f;
        for (st stVar : list) {
            if (stVar.ix) {
                f2 += stVar.st;
            }
        }
        if (f2 > f) {
            int i = 0;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (list.get(i2).ix && list2.get(i2).i()) {
                    i++;
                }
            }
            if (i > 0) {
                float ceil = (float) (Math.ceil(((f2 - f) / i) * 1000.0f) / 1000.0d);
                for (int i3 = 0; i3 < list2.size(); i3++) {
                    st stVar2 = list.get(i3);
                    if (stVar2.ix && list2.get(i3).i()) {
                        stVar2.st -= ceil;
                    }
                }
            }
        }
    }

    private void l(List<com.byazt.ft.dm> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.ix.remove(k(list));
        Iterator<com.byazt.ft.dm> it = list.iterator();
        while (it.hasNext()) {
            k(it.next());
        }
    }

    public void st() {
        this.l.clear();
        this.st.clear();
        this.ix.clear();
    }

    public l st(com.byazt.ft.dm dmVar) {
        return this.st.get(eb(dmVar));
    }

    public l st(List<com.byazt.ft.dm> list) {
        return this.ix.get(k(list));
    }

    private void st(com.byazt.ft.dm dmVar, l lVar) {
        this.st.put(eb(dmVar), lVar);
    }

    private void st(List<com.byazt.ft.dm> list, l lVar) {
        this.ix.put(k(list), lVar);
    }
}
