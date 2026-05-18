package com.byazt.ya;

import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 50, TbsListener.ErrorCode.RENAME_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class iy {
    public static Interpolator st(float f, float f2, float f3, float f4) {
        return new PathInterpolator(f, f2, f3, f4);
    }
}
