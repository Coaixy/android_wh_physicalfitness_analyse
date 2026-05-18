package com.miui.zeus.mimo.sdk;

import android.text.TextUtils;
import android.util.Log;
import com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep;
import com.miui.zeus.mimo.sdk.utils.error.MimoAdError;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class h4 {

    /* renamed from: a, reason: collision with root package name */
    public DiagnosisStep f6729a;
    public String b;
    public int c;
    public String d;

    public static h4 a(DiagnosisStep diagnosisStep, MimoAdError mimoAdError) {
        h4 h4Var = new h4();
        h4Var.f6729a = diagnosisStep;
        h4Var.c = mimoAdError.ERROR_CODE;
        h4Var.d = mimoAdError.ERROR_MSG;
        return h4Var;
    }

    public static h4 a(DiagnosisStep diagnosisStep, String str) {
        h4 h4Var = new h4();
        h4Var.f6729a = diagnosisStep;
        h4Var.b = str;
        return h4Var;
    }

    public static h4 a(DiagnosisStep diagnosisStep, Throwable th) {
        h4 h4Var = new h4();
        h4Var.f6729a = diagnosisStep;
        String stackTraceString = Log.getStackTraceString(th);
        if (TextUtils.isEmpty(stackTraceString)) {
            stackTraceString = th.getMessage();
        }
        if (!TextUtils.isEmpty(stackTraceString)) {
            stackTraceString = "    " + stackTraceString;
        }
        h4Var.b = stackTraceString;
        return h4Var;
    }
}
