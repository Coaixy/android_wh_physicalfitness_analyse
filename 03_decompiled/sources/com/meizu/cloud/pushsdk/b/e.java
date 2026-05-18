package com.meizu.cloud.pushsdk.b;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.platform.message.SubTagsStatus;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class e extends a {
    private String c;
    private int d = 3;
    private String e;

    @Override // com.meizu.cloud.pushsdk.b.a
    public String b() {
        return PushConstants.METHOD_SUB_TAGS_STATUS;
    }

    @Override // com.meizu.cloud.pushsdk.b.a
    public boolean c() {
        return (TextUtils.isEmpty(this.f6491a) || TextUtils.isEmpty(this.b) || TextUtils.isEmpty(this.c)) ? false : true;
    }

    @Override // com.meizu.cloud.pushsdk.b.a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public SubTagsStatus a() {
        String str;
        SubTagsStatus subTagsStatus = new SubTagsStatus();
        subTagsStatus.setAppId(this.f6491a);
        subTagsStatus.setCode("20001");
        if (TextUtils.isEmpty(this.f6491a)) {
            str = "appId is empty";
        } else {
            if (!TextUtils.isEmpty(this.b)) {
                if (TextUtils.isEmpty(this.c)) {
                    str = "pushId is empty";
                }
                return subTagsStatus;
            }
            str = "appKey is empty";
        }
        subTagsStatus.setMessage(str);
        return subTagsStatus;
    }

    @Override // com.meizu.cloud.pushsdk.b.a
    public Intent[] b(Context context) {
        Intent intent = new Intent();
        intent.putExtra("app_id", this.f6491a);
        intent.putExtra("app_key", this.b);
        intent.putExtra(PushConstants.STRATEGY_PACKAGE_NAME, context.getPackageName());
        intent.putExtra("push_id", this.c);
        intent.putExtra(PushConstants.STRATEGY_TYPE, 4);
        intent.putExtra(PushConstants.STRATEGY_CHILD_TYPE, this.d);
        intent.putExtra(PushConstants.STRATEGY_PARAMS, this.e);
        return new Intent[]{intent};
    }

    public void c(String str) {
        this.c = str;
    }

    public void d(String str) {
        this.e = str;
    }

    @Override // com.meizu.cloud.pushsdk.b.a
    public String a(SubTagsStatus subTagsStatus) {
        return SubTagsStatus.subTagsStatusToString(subTagsStatus);
    }

    public void a(int i) {
        this.d = i;
    }
}
