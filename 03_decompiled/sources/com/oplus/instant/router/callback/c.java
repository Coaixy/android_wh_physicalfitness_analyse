package com.oplus.instant.router.callback;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.oplus.instant.router.callback.Callback;
import com.oplus.instant.router.g.d;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c extends Callback {

    /* renamed from: a, reason: collision with root package name */
    private Context f7101a;
    private String b;
    private Callback c;

    public c(Context context, String str, Callback callback) {
        this.f7101a = context;
        this.b = str;
        this.c = callback;
    }

    private String a(String str) {
        return str.replace("hap://app/", "hap://on_stack/");
    }

    @Override // com.oplus.instant.router.callback.Callback
    public void onResponse(Callback.Response response) {
        String str;
        StringBuilder sb;
        if (this.c == null) {
            return;
        }
        if (this.f7101a instanceof Activity) {
            if (response.f7099a == 1) {
                Intent intent = new Intent("android.intent.action.instant.on_stack", Uri.parse(a(this.b)));
                intent.putExtra("in_one_task", "1");
                if (intent.resolveActivity(this.f7101a.getPackageManager()) != null) {
                    sb = new StringBuilder();
                } else {
                    intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(this.b));
                    if (intent.resolveActivity(this.f7101a.getPackageManager()) != null) {
                        sb = new StringBuilder();
                    } else {
                        response.f7099a = 200;
                        str = "QuickApp is not support";
                    }
                }
                sb.append("req_uri: ");
                sb.append(intent.getDataString());
                d.a("OneTaskCallback", sb.toString());
                this.f7101a.startActivity(intent);
            }
            this.c.onResponse(response);
        }
        response.f7099a = 200;
        str = "context is not activity";
        response.b = str;
        this.c.onResponse(response);
    }
}
