package defpackage;

import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeHandler;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.CallBackFunction;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class i51 implements BridgeHandler {
    public final /* synthetic */ WebViewActivity OooO00o;

    @Override // com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeHandler
    public final void handler(String str, CallBackFunction callBackFunction) {
        WebViewActivity.registerHandler$lambda$29$lambda$13(this.OooO00o, str, callBackFunction);
    }
}
