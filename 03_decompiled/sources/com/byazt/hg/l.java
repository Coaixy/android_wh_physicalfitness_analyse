package com.byazt.hg;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1483, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class l implements Function<SparseArray<Object>, Object> {
    public final TTAppDownloadListener st;

    public l(TTAppDownloadListener tTAppDownloadListener) {
        this.st = tTAppDownloadListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x008b, code lost:
    
        return null;
     */
    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object apply(android.util.SparseArray<java.lang.Object> r22) {
        /*
            r21 = this;
            r0 = r21
            com.bytedance.sdk.openadsdk.TTAppDownloadListener r1 = r0.st
            r2 = 0
            if (r1 != 0) goto L8
            return r2
        L8:
            com.byazt.n.l r1 = com.byazt.n.l.st(r22)
            com.bykv.vk.openvk.api.proto.ValueSet r1 = r1.ix()
            r3 = -99999987(0xfffffffffa0a1f0d, float:-1.7929169E35)
            int r3 = r1.intValue(r3)
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            switch(r3) {
                case 221101: goto L86;
                case 221102: goto L6c;
                case 221103: goto L56;
                case 221104: goto L40;
                case 221105: goto L2e;
                case 221106: goto L20;
                default: goto L1e;
            }
        L1e:
            goto L8b
        L20:
            java.lang.String r3 = r1.stringValue(r7)
            java.lang.String r1 = r1.stringValue(r6)
            com.bytedance.sdk.openadsdk.TTAppDownloadListener r4 = r0.st
            r4.onInstalled(r3, r1)
            goto L8b
        L2e:
            long r3 = r1.longValue(r7)
            java.lang.String r6 = r1.stringValue(r6)
            java.lang.String r1 = r1.stringValue(r5)
            com.bytedance.sdk.openadsdk.TTAppDownloadListener r5 = r0.st
            r5.onDownloadFinished(r3, r6, r1)
            goto L8b
        L40:
            long r8 = r1.longValue(r7)
            long r10 = r1.longValue(r6)
            java.lang.String r12 = r1.stringValue(r5)
            java.lang.String r13 = r1.stringValue(r4)
            com.bytedance.sdk.openadsdk.TTAppDownloadListener r7 = r0.st
            r7.onDownloadFailed(r8, r10, r12, r13)
            goto L8b
        L56:
            long r15 = r1.longValue(r7)
            long r17 = r1.longValue(r6)
            java.lang.String r19 = r1.stringValue(r5)
            java.lang.String r20 = r1.stringValue(r4)
            com.bytedance.sdk.openadsdk.TTAppDownloadListener r14 = r0.st
            r14.onDownloadPaused(r15, r17, r19, r20)
            goto L8b
        L6c:
            long r7 = r1.longValue(r7)
            long r9 = r1.longValue(r6)
            java.lang.String r11 = r1.stringValue(r5)
            java.lang.String r1 = r1.stringValue(r4)
            com.bytedance.sdk.openadsdk.TTAppDownloadListener r3 = r0.st
            r4 = r7
            r6 = r9
            r8 = r11
            r9 = r1
            r3.onDownloadActive(r4, r6, r8, r9)
            goto L8b
        L86:
            com.bytedance.sdk.openadsdk.TTAppDownloadListener r1 = r0.st
            r1.onIdle()
        L8b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.hg.l.apply(android.util.SparseArray):java.lang.Object");
    }
}
