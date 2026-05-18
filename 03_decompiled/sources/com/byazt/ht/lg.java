package com.byazt.ht;

import android.os.Build;
import androidx.annotation.NonNull;
import com.byazt.yyx.sl;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class lg {
    public static boolean st(@NonNull com.byazt.js.st stVar) {
        return com.byazt.ho.eb.eb() && Build.VERSION.SDK_INT < 29 && sl.sl() != null && sl.sl().st() && com.byazt.cvx.eb.st(stVar).ix("invoke_app_form_background_switch") == 1 && stVar.iy();
    }
}
