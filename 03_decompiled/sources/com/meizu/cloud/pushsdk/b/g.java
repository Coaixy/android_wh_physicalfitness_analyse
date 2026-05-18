package com.meizu.cloud.pushsdk.b;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.platform.message.UnRegisterStatus;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class g extends a {
    @Override // com.meizu.cloud.pushsdk.b.a
    public String b() {
        return PushConstants.METHOD_UNREGISTER_STATUS;
    }

    @Override // com.meizu.cloud.pushsdk.b.a
    public boolean c() {
        return (TextUtils.isEmpty(this.f6491a) || TextUtils.isEmpty(this.b)) ? false : true;
    }

    @Override // com.meizu.cloud.pushsdk.b.a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public UnRegisterStatus a() {
        String str;
        UnRegisterStatus unRegisterStatus = new UnRegisterStatus();
        unRegisterStatus.setAppId(this.f6491a);
        unRegisterStatus.setCode("20001");
        if (!TextUtils.isEmpty(this.f6491a)) {
            str = TextUtils.isEmpty(this.b) ? "appKey is empty" : "appId is empty";
            return unRegisterStatus;
        }
        unRegisterStatus.setMessage(str);
        return unRegisterStatus;
    }

    @Override // com.meizu.cloud.pushsdk.b.a
    public Intent[] b(Context context) {
        Intent intent = new Intent();
        intent.putExtra("app_id", this.f6491a);
        intent.putExtra("app_key", this.b);
        intent.putExtra(PushConstants.STRATEGY_PACKAGE_NAME, context.getPackageName());
        intent.putExtra(PushConstants.STRATEGY_TYPE, 32);
        return new Intent[]{intent};
    }

    @Override // com.meizu.cloud.pushsdk.b.a
    public String a(UnRegisterStatus unRegisterStatus) {
        return UnRegisterStatus.unregisterStatusToString(unRegisterStatus);
    }
}
