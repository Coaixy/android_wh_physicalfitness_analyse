package com.baidu.oauth.sdkbqt.auth;

import android.os.Looper;
import com.baidu.oauth.sdkbqt.callback.QrLoginStatusCheckCallback;
import com.baidu.oauth.sdkbqt.result.OauthResult;
import com.baidu.oauth.sdkbqt.result.QrLoginStatusCheckResult;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class g extends com.baidu.oauth.sdkbqt.a.a.f {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f3672a;
    final /* synthetic */ QrLoginStatusCheckCallback b;
    final /* synthetic */ QrLoginStatusCheckResult c;
    final /* synthetic */ String d;
    final /* synthetic */ c e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(c cVar, Looper looper, boolean z, QrLoginStatusCheckCallback qrLoginStatusCheckCallback, QrLoginStatusCheckResult qrLoginStatusCheckResult, String str) {
        super(looper);
        this.e = cVar;
        this.f3672a = z;
        this.b = qrLoginStatusCheckCallback;
        this.c = qrLoginStatusCheckResult;
        this.d = str;
    }

    @Override // com.baidu.oauth.sdkbqt.a.a.f
    public void a() {
        if (this.f3672a) {
            this.b.onStart();
        }
    }

    @Override // com.baidu.oauth.sdkbqt.a.a.f
    public void b() {
    }

    @Override // com.baidu.oauth.sdkbqt.a.a.f
    public void a(Throwable th, int i, String str) {
        this.c.setResultCode(i);
        this.b.onFailure(this.c);
        this.b.onFinish();
    }

    @Override // com.baidu.oauth.sdkbqt.a.a.f
    public void a(int i, String str) {
        String str2;
        try {
            JSONObject jSONObject = new JSONObject(str.substring(3, str.length() - 2));
            int optInt = jSONObject.optInt("errno", -1);
            String optString = jSONObject.optString("errmsg");
            this.c.setResultCode(optInt);
            this.c.setResultMsg(optString);
            if (optInt == 0) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.optString("channel_v"));
                int optInt2 = jSONObject2.optInt("status");
                if (optInt2 == 0) {
                    this.c.setCode(jSONObject2.optString("code"));
                    QrLoginStatusCheckResult qrLoginStatusCheckResult = this.c;
                    str2 = c.c;
                    qrLoginStatusCheckResult.setState(str2);
                    this.b.onSuccess(this.c);
                } else if (optInt2 == 1) {
                    this.b.onScanQrCodeDone(this.c);
                    this.e.a(this.d, false, this.b);
                } else if (optInt2 == 2) {
                    this.c.setResultCode(-208);
                    this.b.onFailure(this.c);
                    this.b.onFinish();
                } else {
                    this.c.setResultCode(OauthResult.ERROR_CODE_UNKNOW_ERROR);
                    this.b.onFailure(this.c);
                    this.b.onFinish();
                }
            } else if (optInt == 1) {
                this.e.a(this.d, false, this.b);
            } else {
                this.b.onFailure(this.c);
                this.b.onFinish();
            }
        } catch (Exception e) {
            this.c.setResultCode(OauthResult.ERROR_CODE_UNKNOW_ERROR);
            this.b.onFailure(this.c);
            this.b.onFinish();
            com.baidu.oauth.sdkbqt.a.d.a(e);
        }
    }
}
