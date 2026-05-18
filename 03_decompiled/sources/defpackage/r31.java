package defpackage;

import com.zjwh.android_wh_physicalfitness.mvi.me.VipPayActivity;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeHandler;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.CallBackFunction;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class r31 implements BridgeHandler {
    public final /* synthetic */ VipPayActivity OooO00o;

    @Override // com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeHandler
    public final void handler(String str, CallBackFunction callBackFunction) {
        VipPayActivity.registerHandler$lambda$8$lambda$6(this.OooO00o, str, callBackFunction);
    }
}
