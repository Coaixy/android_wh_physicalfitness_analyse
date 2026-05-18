package com.meizu.cloud.pushsdk.b;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.platform.message.RegisterStatus;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c extends a {
    @Override // com.meizu.cloud.pushsdk.b.a
    public String b() {
        return PushConstants.METHOD_REGISTER_STATUS;
    }

    @Override // com.meizu.cloud.pushsdk.b.a
    public boolean c() {
        return (TextUtils.isEmpty(this.f6491a) || TextUtils.isEmpty(this.b)) ? false : true;
    }

    @Override // com.meizu.cloud.pushsdk.b.a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public RegisterStatus a() {
        String str;
        RegisterStatus registerStatus = new RegisterStatus();
        registerStatus.setAppId(this.f6491a);
        registerStatus.setCode("20001");
        if (!TextUtils.isEmpty(this.f6491a)) {
            str = TextUtils.isEmpty(this.b) ? "appKey is empty" : "appId is empty";
            return registerStatus;
        }
        registerStatus.setMessage(str);
        return registerStatus;
    }

    @Override // com.meizu.cloud.pushsdk.b.a
    public Intent[] b(Context context) {
        Intent intent = new Intent();
        intent.putExtra("app_id", this.f6491a);
        intent.putExtra("app_key", this.b);
        intent.putExtra(PushConstants.STRATEGY_PACKAGE_NAME, context.getPackageName());
        intent.putExtra(PushConstants.STRATEGY_TYPE, 2);
        return new Intent[]{intent};
    }

    @Override // com.meizu.cloud.pushsdk.b.a
    public String a(RegisterStatus registerStatus) {
        return RegisterStatus.registerStatusToString(registerStatus);
    }
}
