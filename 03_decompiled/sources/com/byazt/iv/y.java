package com.byazt.iv;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 111, 193})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class y {
    public String st;

    private y() {
        ix();
    }

    private void ix() {
        File st;
        Context context = com.byazt.hv.jf.getContext();
        if (context == null) {
            return;
        }
        try {
            if ("mounted".equals(com.byazt.nf.l.st()) && (st = com.byazt.nt.ix.st(context, "TTCache")) != null) {
                st.mkdirs();
                this.st = st.getPath();
            }
            if (TextUtils.isEmpty(this.st)) {
                File file = new File(com.byazt.nt.ix.st(context), "TTCache");
                file.mkdirs();
                this.st = file.getPath();
            }
        } catch (Throwable unused) {
        }
    }

    private void l() {
        try {
            com.byazt.yd.st.st().l();
        } catch (Throwable unused) {
        }
        try {
            com.byazt.aq.st.st().ix();
        } catch (Throwable unused2) {
        }
        try {
            com.byazt.kl.dm.st();
        } catch (Throwable unused3) {
        }
        try {
            com.byazt.to.ix.ix();
            com.byazt.pu.st.ix().re();
        } catch (Throwable unused4) {
        }
        try {
            Function<SparseArray<Object>, Object> j = com.byazt.hv.dm.iy().j();
            if (j != null) {
                j.apply(com.byazt.kz.k.st().st(7).st(Void.class).ix());
            }
        } catch (Throwable unused5) {
        }
        try {
            com.byazt.eb.l.st().m();
            com.byazt.eb.k.st().p();
            com.byazt.eb.eb.st().e();
        } catch (Throwable unused6) {
        }
    }

    public static y st() {
        return new y();
    }

    public void st(Thread thread, Throwable th, String str) {
        boolean z = false;
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            String stringWriter2 = stringWriter.toString();
            if (stringWriter2 != null) {
                if (TextUtils.isEmpty(str)) {
                    str = TTAdConstant.class.getPackage().getName();
                }
                z = stringWriter2.contains(str);
            }
            com.byazt.uk.k.st().st(thread, th);
        } catch (Throwable th2) {
            com.byazt.hd.ax.st(th2);
        }
        if (z) {
            st(thread, th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0108 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.Properties] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.Properties] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void st(java.lang.Thread r17, java.lang.Throwable r18) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.iv.y.st(java.lang.Thread, java.lang.Throwable):void");
    }
}
