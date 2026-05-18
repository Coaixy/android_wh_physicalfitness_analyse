package com.miui.zeus.mimo.sdk.server.http;

import android.net.Uri;
import android.util.Pair;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.d5;
import com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep;
import com.miui.zeus.mimo.sdk.f5;
import com.miui.zeus.mimo.sdk.g5;
import ijiami_1011.s.s.s;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class HttpRequest {
    public String b;
    public String c;
    public String d;
    public boolean e;

    /* renamed from: a, reason: collision with root package name */
    public Method f6879a = Method.GET;
    public List<f5> f = new ArrayList();
    public List<f5> g = new ArrayList();

    public enum Method {
        POST,
        GET
    }

    public HttpRequest(String str, String str2, boolean z) {
        Uri parse = Uri.parse(str);
        this.d = parse.getHost();
        this.c = parse.getPath();
        this.b = str;
        this.e = z;
    }

    public static g5<HttpRequest> a(String str, String str2, boolean z) {
        try {
            return new g5<>(new HttpRequest(str, str2, z));
        } catch (Exception e) {
            return g5.a(Error.EXCEPTION, new d5(z ? DiagnosisStep.KEY_EXCEPTION_WHEN_BUILD_DOWNLOAD_HTTP_REQUEST : DiagnosisStep.KEY_EXCEPTION_WHEN_BUILD_AD_HTTP_REQUEST, s.d(new byte[]{6, 65, 10, 92, 0, 16, 9, 17, 70, SignedBytes.MAX_POWER_OF_TWO, 101, 3, Ascii.NAK, 65, 6, 67, 16, 16, 4, Ascii.GS, 81, 85, 71, Ascii.DC2, 13, 91, 13, 16, 94, 16}, "d4c0d0"), e));
        }
    }

    public String toString() {
        try {
            Uri.Builder buildUpon = Uri.parse(this.b).buildUpon();
            for (f5 f5Var : this.f) {
                if (((String) ((Pair) f5Var).second) != null) {
                    buildUpon.appendQueryParameter(URLEncoder.encode((String) ((Pair) f5Var).first, s.d(new byte[]{98, 108, 117, 79, 12}, "783b40")), URLEncoder.encode((String) ((Pair) f5Var).second, s.d(new byte[]{54, 53, 118, Ascii.DC4, 90}, "ca09be")));
                }
            }
            return buildUpon.build().toString();
        } catch (Exception unused) {
            return this.b;
        }
    }

    public String a() {
        if (this.f6879a != Method.GET) {
            return this.b;
        }
        Uri.Builder buildUpon = Uri.parse(this.b).buildUpon();
        for (f5 f5Var : this.f) {
            if (((String) ((Pair) f5Var).second) != null) {
                try {
                    buildUpon.appendQueryParameter(URLEncoder.encode((String) ((Pair) f5Var).first, s.d(new byte[]{52, 96, Byte.MAX_VALUE, Ascii.RS, 0}, "a49384")), URLEncoder.encode((String) ((Pair) f5Var).second, s.d(new byte[]{98, 97, 126, Ascii.EM, 10}, "758429")));
                } catch (Exception unused) {
                }
            }
        }
        return buildUpon.build().toString();
    }
}
