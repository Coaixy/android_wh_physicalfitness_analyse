package com.byazt.zd;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1479, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements Function<SparseArray<Object>, Object> {
    private final IMediationAdSlot st;

    public st(IMediationAdSlot iMediationAdSlot) {
        this.st = iMediationAdSlot;
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.st == null) {
            return null;
        }
        int intValue = com.byazt.n.l.st(sparseArray).ix().intValue(-99999987);
        if (intValue == 8260031) {
            return this.st;
        }
        switch (intValue) {
            case 266001:
                break;
            case 266002:
                break;
            case 266003:
                break;
            case 266004:
                break;
            case 266005:
                break;
            case 266006:
                break;
            case 266007:
                break;
            case 266008:
                break;
            case 266009:
                break;
            case 266010:
                break;
            case 266011:
                break;
            case 266012:
                break;
            default:
                switch (intValue) {
                }
        }
        return null;
    }
}
