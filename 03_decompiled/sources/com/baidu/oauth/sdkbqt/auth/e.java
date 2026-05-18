package com.baidu.oauth.sdkbqt.auth;

import android.os.Looper;
import com.baidu.oauth.sdkbqt.callback.QrCodeCallback;
import com.baidu.oauth.sdkbqt.result.OauthResult;
import com.baidu.oauth.sdkbqt.result.QrCodeResult;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class e extends com.baidu.oauth.sdkbqt.a.a.f {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ QrCodeCallback f3670a;
    final /* synthetic */ QrCodeResult b;
    final /* synthetic */ c c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(c cVar, Looper looper, QrCodeCallback qrCodeCallback, QrCodeResult qrCodeResult) {
        super(looper);
        this.c = cVar;
        this.f3670a = qrCodeCallback;
        this.b = qrCodeResult;
    }

    @Override // com.baidu.oauth.sdkbqt.a.a.f
    public void a() {
        this.f3670a.onStart();
    }

    @Override // com.baidu.oauth.sdkbqt.a.a.f
    public void b() {
        this.f3670a.onFinish();
    }

    @Override // com.baidu.oauth.sdkbqt.a.a.f
    public void a(Throwable th, int i, String str) {
        this.b.setResultCode(i);
        this.f3670a.onFailure(this.b);
    }

    @Override // com.baidu.oauth.sdkbqt.a.a.f
    public void a(int i, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.b.channelId = jSONObject.optString("channelid");
            this.b.url = jSONObject.optString("url");
            this.f3670a.onSuccess(this.b);
        } catch (JSONException e) {
            com.baidu.oauth.sdkbqt.a.d.a(e);
            this.b.setResultCode(OauthResult.ERROR_CODE_UNKNOW_ERROR);
            this.f3670a.onFailure(this.b);
        }
    }
}
