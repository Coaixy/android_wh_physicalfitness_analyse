package com.meizu.cloud.pushsdk.b;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.platform.message.PushSwitchStatus;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class f extends a {
    private String c;
    private int d = 0;
    private boolean e;

    @Override // com.meizu.cloud.pushsdk.b.a
    public String b() {
        return PushConstants.METHOD_SWITCH_STATUS;
    }

    @Override // com.meizu.cloud.pushsdk.b.a
    public boolean c() {
        return (TextUtils.isEmpty(this.f6491a) || TextUtils.isEmpty(this.b) || TextUtils.isEmpty(this.c)) ? false : true;
    }

    @Override // com.meizu.cloud.pushsdk.b.a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public PushSwitchStatus a() {
        String str;
        PushSwitchStatus pushSwitchStatus = new PushSwitchStatus();
        pushSwitchStatus.setAppId(this.f6491a);
        pushSwitchStatus.setCode("20001");
        if (TextUtils.isEmpty(this.f6491a)) {
            str = "appId is empty";
        } else {
            if (!TextUtils.isEmpty(this.b)) {
                if (TextUtils.isEmpty(this.c)) {
                    str = "pushId is empty";
                }
                return pushSwitchStatus;
            }
            str = "appKey is empty";
        }
        pushSwitchStatus.setMessage(str);
        return pushSwitchStatus;
    }

    @Override // com.meizu.cloud.pushsdk.b.a
    public Intent[] b(Context context) {
        Intent intent = new Intent();
        intent.putExtra("app_id", this.f6491a);
        intent.putExtra("app_key", this.b);
        intent.putExtra(PushConstants.STRATEGY_PACKAGE_NAME, context.getPackageName());
        intent.putExtra("push_id", this.c);
        intent.putExtra(PushConstants.STRATEGY_TYPE, 16);
        intent.putExtra(PushConstants.STRATEGY_CHILD_TYPE, this.d);
        intent.putExtra(PushConstants.STRATEGY_PARAMS, this.e ? "1" : "0");
        return new Intent[]{intent};
    }

    public void c(String str) {
        this.c = str;
    }

    @Override // com.meizu.cloud.pushsdk.b.a
    public String a(PushSwitchStatus pushSwitchStatus) {
        return PushSwitchStatus.switchStatusToString(pushSwitchStatus);
    }

    public void a(int i) {
        this.d = i;
    }

    public void a(boolean z) {
        this.e = z;
    }
}
