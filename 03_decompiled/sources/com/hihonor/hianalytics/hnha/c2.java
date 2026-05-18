package com.hihonor.hianalytics.hnha;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.huawei.hms.support.api.entity.common.CommonConstant;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c2 implements r3 {

    /* renamed from: a, reason: collision with root package name */
    private Context f5072a;
    private String b;

    public c2(Context context, String str) {
        this.f5072a = context;
        this.b = str;
    }

    private String a(Context context) {
        return v1.d(context, "cached");
    }

    private void b(Context context) {
        v1.b(context, "cached");
    }

    private void c(Context context) {
        a(context, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
        a(context, "sessioncontext");
        a(context, "flag");
        b(context);
    }

    @Override // java.lang.Runnable
    public void run() {
        a();
    }

    public void a() {
        String a2 = com.hihonor.hianalytics.util.p.a(CommonConstant.ReqAccessTokenParam.STATE_LABEL, "events", "");
        String a3 = com.hihonor.hianalytics.util.p.a(CommonConstant.ReqAccessTokenParam.STATE_LABEL, "activities", "");
        String a4 = a(this.f5072a);
        c(this.f5072a);
        if (TextUtils.isEmpty(a2) && TextUtils.isEmpty(a3) && TextUtils.isEmpty(a4)) {
            j2.c("V1CompatibleReportTask", "checkAndReportV1Data: No cached V1 data found.");
        } else {
            a(a2, a3, a4);
        }
    }

    private void a(Context context, String str) {
        SharedPreferences.Editor edit = com.hihonor.hianalytics.util.p.c(str).edit();
        edit.clear();
        edit.apply();
    }

    private void a(b2 b2Var, String str, String str2) {
        b2Var.b(str, this.b);
        b2Var.a(str2, this.b);
        b2Var.a(this.b);
    }

    private void a(String str, String str2, String str3) {
        a(new d2(), str, str3);
        a(new e2(), str2, str3);
    }
}
