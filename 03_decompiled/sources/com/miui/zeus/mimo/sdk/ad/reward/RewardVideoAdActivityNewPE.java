package com.miui.zeus.mimo.sdk.ad.reward;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.common.ViewMeasureHelper;
import com.miui.zeus.mimo.sdk.v1;
import com.miui.zeus.mimo.sdk.w1;
import com.miui.zeus.mimo.sdk.x1;
import com.tencent.smtt.sdk.TbsListener;
import ijiami_1011.NCall;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class RewardVideoAdActivityNewPE extends Activity implements w1 {
    public static final String f = null;

    /* renamed from: a, reason: collision with root package name */
    public v1 f6568a;
    public String b;
    public MimoAdInfo c;
    public ViewMeasureHelper d;
    public x1 e;

    static {
        NCall.IV(new Object[]{Integer.valueOf(TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL)});
    }

    public native v1 a(MimoAdInfo mimoAdInfo);

    public native void a();

    @Override // android.app.Activity
    public native void onBackPressed();

    @Override // android.app.Activity
    public native void onCreate(@Nullable Bundle bundle);

    @Override // android.app.Activity
    public native void onDestroy();

    @Override // android.app.Activity
    public native void onPause();

    @Override // android.app.Activity
    public native void onResume();
}
