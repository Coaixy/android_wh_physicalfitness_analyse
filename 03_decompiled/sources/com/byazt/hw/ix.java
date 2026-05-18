package com.byazt.hw;

import android.util.SparseArray;
import com.byazt.n.l;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1671, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements Function<SparseArray<Object>, Object> {
    public final TTFeedAd.VideoRewardListener st;

    public ix(TTFeedAd.VideoRewardListener videoRewardListener) {
        this.st = videoRewardListener;
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.st == null) {
            return null;
        }
        ValueSet ix = l.st(sparseArray).ix();
        if (ix.intValue(-99999987) == 163101) {
            this.st.onFeedRewardCountDown(ix.intValue(0));
        }
        return null;
    }
}
