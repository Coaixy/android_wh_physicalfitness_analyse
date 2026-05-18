package com.byazt.jv;

import android.util.SparseArray;
import com.byazt.kz.k;
import com.byazt.lfw.l;
import com.tencent.smtt.sdk.TbsListener;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_FAILED, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static l st(final Function<SparseArray<Object>, Object> function) {
        if (function != null) {
            return new l() { // from class: com.byazt.jv.st.1
                @Override // com.byazt.tuv.eb
                public void ix(long j) {
                    function.apply(k.st().st(8167).st(Void.class).st(8074, Long.valueOf(j)).ix());
                }

                @Override // com.byazt.tuv.eb
                public void l(long j) {
                    function.apply(k.st().st(8169).st(Void.class).st(8074, Long.valueOf(j)).ix());
                }

                @Override // com.byazt.tuv.eb
                public void st(long j) {
                    function.apply(k.st().st(8166).st(Void.class).st(8074, Long.valueOf(j)).ix());
                }

                @Override // com.byazt.tuv.eb
                public void ix() {
                    function.apply(k.st().st(8170).st(Void.class).ix());
                }

                @Override // com.byazt.tuv.eb
                public void st() {
                    function.apply(k.st().st(8168).st(Void.class).ix());
                }

                @Override // com.byazt.tuv.eb
                public void st(int i, int i2) {
                    function.apply(k.st().st(8171).st(Void.class).st(8014, Integer.valueOf(i)).st(8075, Integer.valueOf(i2)).ix());
                }

                @Override // com.byazt.tuv.eb
                public void st(long j, int i, int i2) {
                    function.apply(k.st().st(8172).st(Void.class).st(8014, Integer.valueOf(i)).st(8075, Integer.valueOf(i2)).st(8074, Long.valueOf(j)).ix());
                }
            };
        }
        return null;
    }
}
