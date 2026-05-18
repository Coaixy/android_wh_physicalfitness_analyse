package com.byazt.pa;

import android.util.SparseArray;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements Function<SparseArray<Object>, Object> {
    public final TTAdDislike.DislikeInteractionCallback st;

    public st(TTAdDislike.DislikeInteractionCallback dislikeInteractionCallback) {
        this.st = dislikeInteractionCallback;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0039, code lost:
    
        return null;
     */
    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object apply(android.util.SparseArray<java.lang.Object> r5) {
        /*
            r4 = this;
            com.bytedance.sdk.openadsdk.TTAdDislike$DislikeInteractionCallback r0 = r4.st
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.byazt.n.l r5 = com.byazt.n.l.st(r5)
            com.bykv.vk.openvk.api.proto.ValueSet r5 = r5.ix()
            r0 = -99999987(0xfffffffffa0a1f0d, float:-1.7929169E35)
            int r0 = r5.intValue(r0)
            switch(r0) {
                case 244101: goto L34;
                case 244102: goto L1f;
                case 244103: goto L19;
                default: goto L18;
            }
        L18:
            goto L39
        L19:
            com.bytedance.sdk.openadsdk.TTAdDislike$DislikeInteractionCallback r5 = r4.st
            r5.onCancel()
            goto L39
        L1f:
            r0 = 0
            int r0 = r5.intValue(r0)
            r2 = 1
            java.lang.String r2 = r5.stringValue(r2)
            r3 = 2
            boolean r5 = r5.booleanValue(r3)
            com.bytedance.sdk.openadsdk.TTAdDislike$DislikeInteractionCallback r3 = r4.st
            r3.onSelected(r0, r2, r5)
            goto L39
        L34:
            com.bytedance.sdk.openadsdk.TTAdDislike$DislikeInteractionCallback r5 = r4.st
            r5.onShow()
        L39:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.pa.st.apply(android.util.SparseArray):java.lang.Object");
    }
}
