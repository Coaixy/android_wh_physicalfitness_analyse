package com.zjwh.android_wh_physicalfitness.mvi;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.CallBackFunction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "adSuccess", "", "AdFinish", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class WebViewGameActivity$registerHandler$2$1 extends Lambda implements Function2<Boolean, Boolean, Unit> {
    final /* synthetic */ CallBackFunction $function;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewGameActivity$registerHandler$2$1(CallBackFunction callBackFunction) {
        super(2);
        this.$function = callBackFunction;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
        invoke(bool.booleanValue(), bool2.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, boolean z2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", z);
            jSONObject.put("finish", z2);
            this.$function.onCallBack(jSONObject.toString());
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
