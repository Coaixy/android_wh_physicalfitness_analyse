package com.byazt.vb;

import android.util.SparseArray;
import com.byazt.tck.ax;
import com.byazt.tck.ek;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTAdNative;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1090, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re implements Function<SparseArray<Object>, Object> {
    public final TTAdNative.RewardVideoAdListener st;

    public re(TTAdNative.RewardVideoAdListener rewardVideoAdListener) {
        this.st = rewardVideoAdListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        ValueSet ix;
        if (this.st != null && (ix = com.byazt.n.l.st(sparseArray).ix()) != null) {
            switch (ix.intValue(-99999987)) {
                case 124101:
                    this.st.onError(ix.intValue(0), ix.stringValue(1));
                    break;
                case 124102:
                    this.st.onRewardVideoAdLoad(new ax(ek.st(ix.objectValue(0, Object.class))));
                    break;
                case 124103:
                    this.st.onRewardVideoCached(new ax(ek.st(ix.objectValue(0, Object.class))));
                    break;
                case 124104:
                    this.st.onRewardVideoCached();
                    break;
            }
        }
        return null;
    }
}
