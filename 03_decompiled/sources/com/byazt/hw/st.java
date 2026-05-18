package com.byazt.hw;

import android.util.SparseArray;
import com.byazt.n.l;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1671, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements Function<SparseArray<Object>, Object> {
    public final TTFeedAd.VideoAdListener ix;
    public ValueSet st = l.st;

    public st(TTFeedAd.VideoAdListener videoAdListener) {
        this.ix = videoAdListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0098, code lost:
    
        return null;
     */
    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object apply(android.util.SparseArray<java.lang.Object> r8) {
        /*
            r7 = this;
            com.bytedance.sdk.openadsdk.TTFeedAd$VideoAdListener r0 = r7.ix
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.byazt.n.l r8 = com.byazt.n.l.st(r8)
            com.bykv.vk.openvk.api.proto.ValueSet r8 = r8.ix()
            r0 = -99999987(0xfffffffffa0a1f0d, float:-1.7929169E35)
            int r0 = r8.intValue(r0)
            r2 = 1
            java.lang.Class<java.lang.Object> r3 = java.lang.Object.class
            r4 = 0
            switch(r0) {
                case 161101: goto L86;
                case 161102: goto L78;
                case 161103: goto L65;
                case 161104: goto L52;
                case 161105: goto L3f;
                case 161106: goto L31;
                case 161107: goto L1e;
                default: goto L1c;
            }
        L1c:
            goto L98
        L1e:
            com.byazt.tck.lg r0 = new com.byazt.tck.lg
            java.lang.Object r8 = r8.objectValue(r4, r3)
            java.util.function.Function r8 = com.byazt.tck.ek.st(r8)
            r0.<init>(r8)
            com.bytedance.sdk.openadsdk.TTFeedAd$VideoAdListener r8 = r7.ix
            r8.onVideoAdComplete(r0)
            goto L98
        L31:
            long r3 = r8.longValue(r4)
            long r5 = r8.longValue(r2)
            com.bytedance.sdk.openadsdk.TTFeedAd$VideoAdListener r8 = r7.ix
            r8.onProgressUpdate(r3, r5)
            goto L98
        L3f:
            com.byazt.tck.lg r0 = new com.byazt.tck.lg
            java.lang.Object r8 = r8.objectValue(r4, r3)
            java.util.function.Function r8 = com.byazt.tck.ek.st(r8)
            r0.<init>(r8)
            com.bytedance.sdk.openadsdk.TTFeedAd$VideoAdListener r8 = r7.ix
            r8.onVideoAdContinuePlay(r0)
            goto L98
        L52:
            com.byazt.tck.lg r0 = new com.byazt.tck.lg
            java.lang.Object r8 = r8.objectValue(r4, r3)
            java.util.function.Function r8 = com.byazt.tck.ek.st(r8)
            r0.<init>(r8)
            com.bytedance.sdk.openadsdk.TTFeedAd$VideoAdListener r8 = r7.ix
            r8.onVideoAdStartPlay(r0)
            goto L98
        L65:
            com.byazt.tck.lg r0 = new com.byazt.tck.lg
            java.lang.Object r8 = r8.objectValue(r4, r3)
            java.util.function.Function r8 = com.byazt.tck.ek.st(r8)
            r0.<init>(r8)
            com.bytedance.sdk.openadsdk.TTFeedAd$VideoAdListener r8 = r7.ix
            r8.onVideoAdPaused(r0)
            goto L98
        L78:
            int r0 = r8.intValue(r4)
            int r8 = r8.intValue(r2)
            com.bytedance.sdk.openadsdk.TTFeedAd$VideoAdListener r2 = r7.ix
            r2.onVideoError(r0, r8)
            goto L98
        L86:
            com.byazt.tck.lg r0 = new com.byazt.tck.lg
            java.lang.Object r8 = r8.objectValue(r4, r3)
            java.util.function.Function r8 = com.byazt.tck.ek.st(r8)
            r0.<init>(r8)
            com.bytedance.sdk.openadsdk.TTFeedAd$VideoAdListener r8 = r7.ix
            r8.onVideoLoad(r0)
        L98:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.hw.st.apply(android.util.SparseArray):java.lang.Object");
    }
}
