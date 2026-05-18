package com.yfanads.android.db;

import com.yfanads.android.callback.OnResultListener;
import com.yfanads.android.libs.net.NetCallBack;
import com.yfanads.android.libs.thirdpart.gson.GsonBuilder;
import com.yfanads.android.model.SdkConfModel;
import com.yfanads.android.net.d;
import com.yfanads.android.upload.b;
import com.yfanads.android.utils.YFAdsConst;
import com.yfanads.android.utils.YFLog;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class a extends NetCallBack.NetCallBackString {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OnResultListener f12526a;
    public final /* synthetic */ d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, com.yfanads.android.a aVar) {
        super(false);
        this.b = dVar;
        this.f12526a = aVar;
    }

    @Override // com.yfanads.android.libs.net.NetCallBack
    /* renamed from: onFailure */
    public final void lambda$onError$0(int i, String str) {
        YFLog.error("getSdkConf onFailure " + i);
        boolean z = com.yfanads.android.upload.b.e;
        b.a.f12572a.a(YFAdsConst.ReportETypeValue.APP_CONFIG_FAIL.getValue(), "");
        this.f12526a.onFailed(i, str);
        if (i == 99500) {
            d.b.f12541a.a(com.yfanads.android.net.a.API, false);
        }
    }

    @Override // com.yfanads.android.libs.net.NetCallBack
    /* renamed from: onResponse */
    public final void lambda$onSuccess$3(String str) {
        String str2 = str;
        boolean z = com.yfanads.android.upload.b.e;
        b.a.f12572a.a(YFAdsConst.ReportETypeValue.APP_CONFIG_SUCCESS.getValue(), "");
        d dVar = this.b;
        OnResultListener onResultListener = this.f12526a;
        dVar.getClass();
        try {
            if (str2 != null) {
                JSONObject jSONObject = new JSONObject(str2);
                int optInt = jSONObject.optInt("code");
                String optString = jSONObject.optString("msg");
                JSONObject optJSONObject = jSONObject.optJSONObject("data");
                YFLog.high(" resultCode " + optInt);
                if (optInt == 0 && optJSONObject != null) {
                    onResultListener.onSuccess((SdkConfModel) new GsonBuilder().create().fromJson(optJSONObject.toString(), SdkConfModel.class));
                } else if (optInt == 1) {
                    onResultListener.onSuccess(null);
                } else {
                    onResultListener.onFailed(optInt, optString);
                }
            } else {
                onResultListener.onFailed(-1, "response empty");
            }
        } catch (Throwable th) {
            YFLog.error("DataManager toGetData " + th.getMessage());
            onResultListener.onFailed(-2, th.getMessage());
        }
        d.b.f12541a.a(com.yfanads.android.net.a.API, true);
    }
}
