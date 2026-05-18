package com.baidu.oauth.sdkbqt.auth;

import android.text.TextUtils;
import android.webkit.JsPromptResult;
import com.baidu.oauth.sdkbqt.auth.i;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class w implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f3692a;
    final /* synthetic */ JsPromptResult b;
    final /* synthetic */ String[] c;
    final /* synthetic */ u d;

    public w(u uVar, String str, JsPromptResult jsPromptResult, String[] strArr) {
        this.d = uVar;
        this.f3692a = str;
        this.b = jsPromptResult;
        this.c = strArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map map;
        Map map2;
        i.e a2 = i.e.a(this.f3692a);
        if (a2 == null) {
            this.b.cancel();
            return;
        }
        String a3 = a2.a();
        if ("oauth_sso_hash".equals(a3)) {
            this.d.f3690a.u = this.b;
        }
        if (!TextUtils.isEmpty(a3)) {
            map = this.d.f3690a.d;
            if (map.get(a3) != null) {
                String[] strArr = this.c;
                map2 = this.d.f3690a.d;
                strArr[0] = ((i.a) map2.get(a3)).a(a2);
            }
        }
        if (a2.b().size() > 2 && "prompt_on_cancel".equals(a2.b().get(2))) {
            this.b.cancel();
        } else {
            if ("oauth_sso_hash".equals(a3)) {
                return;
            }
            this.b.confirm(this.c[0]);
        }
    }
}
