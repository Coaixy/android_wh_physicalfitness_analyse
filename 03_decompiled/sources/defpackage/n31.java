package defpackage;

import com.zjwh.android_wh_physicalfitness.databinding.ActivityVipWebviewBinding;
import com.zjwh.android_wh_physicalfitness.mvi.me.VipPayActivity;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeHandler;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.CallBackFunction;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class n31 implements BridgeHandler {
    public final /* synthetic */ VipPayActivity OooO00o;
    public final /* synthetic */ ActivityVipWebviewBinding OooO0O0;

    public /* synthetic */ n31(VipPayActivity vipPayActivity, ActivityVipWebviewBinding activityVipWebviewBinding) {
        this.OooO00o = vipPayActivity;
        this.OooO0O0 = activityVipWebviewBinding;
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeHandler
    public final void handler(String str, CallBackFunction callBackFunction) {
        VipPayActivity.registerHandler$lambda$8$lambda$2(this.OooO00o, this.OooO0O0, str, callBackFunction);
    }
}
