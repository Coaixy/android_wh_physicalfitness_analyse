package com.vivo.push.restructure.a.a;

import android.text.TextUtils;
import com.vivo.push.util.t;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class m {

    /* renamed from: a, reason: collision with root package name */
    private String f11685a;
    private String b;

    public m(com.vivo.push.restructure.a.a aVar, String str) {
        if (aVar != null) {
            this.f11685a = aVar.a();
        }
        this.b = str;
    }

    public final com.vivo.push.b.h a() {
        if (!TextUtils.isEmpty(this.f11685a) && !TextUtils.isEmpty(this.b)) {
            return new com.vivo.push.b.h(this.f11685a, this.b);
        }
        t.a("convertOffLineMsg() error, mMessageID = " + this.f11685a + ", mNodeArrayInfo = " + this.b);
        return null;
    }
}
