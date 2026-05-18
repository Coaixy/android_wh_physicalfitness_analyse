package com.byazt.yr;

import com.byazt.hd.ax;
import com.tencent.smtt.sdk.TbsListener;
import java.io.PrintStream;

@com.byazt.od.st(st = {0, 1, 602, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm extends Exception {
    public int ix;
    public int l;
    public Throwable st;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public dm(java.lang.String r4, com.byazt.yr.mi r5, java.lang.Throwable r6) {
        /*
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = ""
            if (r4 != 0) goto Lb
            r4 = r1
            goto L1c
        Lb:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r4)
            java.lang.String r4 = " "
            r2.append(r4)
            java.lang.String r4 = r2.toString()
        L1c:
            r0.append(r4)
            if (r5 != 0) goto L23
            r4 = r1
            goto L3a
        L23:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r2 = "(position:"
            r4.<init>(r2)
            java.lang.String r2 = r5.k()
            r4.append(r2)
            java.lang.String r2 = ") "
            r4.append(r2)
            java.lang.String r4 = r4.toString()
        L3a:
            r0.append(r4)
            if (r6 != 0) goto L40
            goto L4e
        L40:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r1 = "caused by: "
            r4.<init>(r1)
            r4.append(r6)
            java.lang.String r1 = r4.toString()
        L4e:
            r0.append(r1)
            java.lang.String r4 = r0.toString()
            r3.<init>(r4)
            r4 = -1
            r3.ix = r4
            r3.l = r4
            if (r5 == 0) goto L6b
            int r4 = r5.l()
            r3.ix = r4
            int r4 = r5.re()
            r3.l = r4
        L6b:
            r3.st = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.yr.dm.<init>(java.lang.String, com.byazt.yr.mi, java.lang.Throwable):void");
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        if (this.st == null) {
            super.printStackTrace();
            return;
        }
        PrintStream printStream = System.err;
        synchronized (printStream) {
            printStream.println(super.getMessage() + "; nested exception is:");
            ax.st(this.st);
        }
    }
}
