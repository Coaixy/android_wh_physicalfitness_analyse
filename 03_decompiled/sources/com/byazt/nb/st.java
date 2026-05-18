package com.byazt.nb;

import android.util.SparseArray;
import com.byazt.n.l;
import com.byazt.tck.ek;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.CSJSplashAd;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 110, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements Function<SparseArray<Object>, Object> {
    public final CSJSplashAd.SplashAdListener st;

    public st(CSJSplashAd.SplashAdListener splashAdListener) {
        this.st = splashAdListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.st != null && sparseArray != null) {
            ValueSet ix = l.st(sparseArray).ix();
            switch (ix.intValue(-99999987)) {
                case 111101:
                    this.st.onSplashAdShow(new com.byazt.tck.ix(ek.st(ix.objectValue(0, Object.class))));
                    break;
                case 111102:
                    this.st.onSplashAdClick(new com.byazt.tck.ix(ek.st(ix.objectValue(0, Object.class))));
                    break;
                case 111103:
                    this.st.onSplashAdClose(new com.byazt.tck.ix(ek.st(ix.objectValue(0, Object.class))), ix.intValue(1));
                    break;
            }
        }
        return null;
    }
}
