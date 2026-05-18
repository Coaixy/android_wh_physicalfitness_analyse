package com.miui.zeus.landingpage.sdk;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.landingpage.sdk.LPWebView;
import com.miui.zeus.mimo.sdk.m;
import com.miui.zeus.mimo.sdk.p8;
import com.miui.zeus.mimo.sdk.q8;
import ijiami_1011.s.s.s;
import java.io.IOException;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public static String f6536a;
    public static String b;

    public class a implements LPWebView.OnWebPageFinishedListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ LPWebView f6537a;

        public a(LPWebView lPWebView) {
            this.f6537a = lPWebView;
        }

        @Override // com.miui.zeus.landingpage.sdk.LPWebView.OnWebPageFinishedListener
        public void onReceivedTitle(WebView webView, String str) {
        }

        @Override // com.miui.zeus.landingpage.sdk.LPWebView.OnWebPageFinishedListener
        public void onWebPageError(WebView webView, String str) {
        }

        @Override // com.miui.zeus.landingpage.sdk.LPWebView.OnWebPageFinishedListener
        public void onWebPageFinished(WebView webView, String str) {
            this.f6537a.destroy();
        }

        @Override // com.miui.zeus.landingpage.sdk.LPWebView.OnWebPageFinishedListener
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return false;
        }
    }

    public static WebResourceResponse a(Context context, Uri uri) {
        String str;
        try {
            String uri2 = uri.toString();
            String path = uri.getPath();
            String a2 = a(path);
            if (com.miui.zeus.mimo.sdk.b.g(a2)) {
                return null;
            }
            if (a2.equals(s.d(new byte[]{16, 1, 75, 69, Ascii.GS, 91, Ascii.NAK, 8, 94}, "dd3123"))) {
                uri2 = uri.getScheme() + s.d(new byte[]{89, Ascii.CAN, Ascii.CAN}, "c77db9") + uri.getAuthority() + uri.getPath();
            }
            if (com.miui.zeus.mimo.sdk.b.a(b, s.d(new byte[]{44, 114, 5}, "a60b3d"))) {
                str = q8.a(uri2);
            } else if (com.miui.zeus.mimo.sdk.b.a(b, s.d(new byte[]{123, Byte.MAX_VALUE, 41, 121}, "66d649"))) {
                str = q8.a(uri2) + s.d(new byte[]{72, 8}, "f8a25c");
            } else {
                str = path;
            }
            WebResourceResponse webResourceResponse = new WebResourceResponse(a2, s.d(new byte[]{100, 97, 126, 26, 94}, "1587f7"), context.getAssets().open(str));
            HashMap hashMap = new HashMap();
            hashMap.put(s.d(new byte[]{34, 84, 82, 93, Ascii.ETB, 68, 76, 38, 93, 94, 67, Ascii.DC4, 12, 91, Ascii.FS, 121, 8, 91, 14, Ascii.DC2, Ascii.US, Byte.MAX_VALUE, 69, 15, 4, 94, 95}, "c718d7"), s.d(new byte[]{Ascii.FS}, "6851e7"));
            webResourceResponse.setResponseHeaders(hashMap);
            m.d(s.d(new byte[]{45, 91, 91, 83, 89, 50, 4, 7, 100, 89, 82, 17, 34, 88, 81, 87, 91, 17}, "a4825e"), s.d(new byte[]{15, 90, 7, 86, 37, 65, 14, 8, 115, 67, 68, 3, Ascii.ETB, 70, 92, Ascii.DC2}, "c5f2c3") + path);
            return webResourceResponse;
        } catch (IOException e) {
            m.b(s.d(new byte[]{45, 87, 83, 3, 93, 101, 4, 7, 100, 89, 82, 17, 34, 84, 89, 7, 95, 70}, "a80b12"), s.d(new byte[]{36, 65, 66, 9, SignedBytes.MAX_POWER_OF_TWO, 65, 13, 10, 83, 84, 94, 8, 6, 19, 86, Ascii.DC4, 93, 12, 65, 4, 65, 67, 82, Ascii.DC2, Ascii.DC2, 9, 16}, "a30f2a") + e.getMessage());
            return null;
        }
    }

    public static WebResourceResponse b(Context context, Uri uri) {
        if (!TextUtils.isEmpty(f6536a) && com.miui.zeus.mimo.sdk.b.h(uri.getPath())) {
            return f6536a.startsWith(s.d(new byte[]{86, 15, 88, 93, 91, Ascii.EM, 78, 74, 83, 94, 83, Ascii.DC4, 95, 15, 80, 103, 0, 69, Ascii.DC2, 0, 70, Ascii.US}, "0f48a6")) ? a(context, uri) : a(uri);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00cb A[Catch: IOException -> 0x005b, TRY_LEAVE, TryCatch #0 {IOException -> 0x005b, blocks: (B:3:0x000a, B:7:0x001d, B:9:0x002e, B:10:0x005e, B:12:0x0071, B:14:0x00aa, B:16:0x00cb, B:18:0x0111, B:22:0x0077, B:24:0x008a), top: B:2:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.webkit.WebResourceResponse a(android.net.Uri r11) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miui.zeus.landingpage.sdk.e.a(android.net.Uri):android.webkit.WebResourceResponse");
    }

    public static void b(String str) {
        if (com.miui.zeus.mimo.sdk.b.b(str)) {
            String d = s.d(new byte[]{Ascii.DC4, Ascii.ETB, 86, 95, 87, 7, 5}, "de338f");
            String d2 = s.d(new byte[]{76, 74, 16, 4}, "88eaf6");
            try {
                Uri.Builder buildUpon = Uri.parse(str).buildUpon();
                buildUpon.appendQueryParameter(d, d2);
                buildUpon.build().toString();
            } catch (Exception unused) {
            }
            LPWebView lPWebView = new LPWebView(p8.f6839a);
            lPWebView.setPreloadWithWebView(true);
            lPWebView.loadUrl(str);
            lPWebView.setOnWebPageFinishedListener(new a(lPWebView));
        }
    }

    public static String a(String str) {
        String substring = str.substring(str.lastIndexOf(s.d(new byte[]{74}, "dc7803")) + 1);
        if (substring.equalsIgnoreCase(s.d(new byte[]{92, 77, 92, 95}, "491326")) || substring.equalsIgnoreCase(s.d(new byte[]{12, Ascii.NAK, 92}, "da1967"))) {
            return s.d(new byte[]{77, 92, 79, 68, 76, 12, Ascii.NAK, 8, 94}, "9970cd");
        }
        if (substring.equalsIgnoreCase(s.d(new byte[]{80, 17, 65}, "3b20b7"))) {
            return s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 82, 65, 67, Ascii.GS, 6, Ascii.DC2, Ascii.SYN}, "47972e");
        }
        return substring.equalsIgnoreCase(s.d(new byte[]{14, 70}, "d513b3")) ? s.d(new byte[]{89, 17, Ascii.SYN, 9, 11, 81, 0, 17, 91, 95, 89, 73, 82, 0, 16, 4, 17, 81, 19, 12, 66, 68}, "8afeb2") : substring.equalsIgnoreCase(s.d(new byte[]{65, 89, 5}, "17ba59")) ? s.d(new byte[]{12, 85, 85, 81, 0, Ascii.ETB, 17, 11, 85}, "e846e8") : (substring.equalsIgnoreCase(s.d(new byte[]{93, 70, 85}, "7628de")) || substring.equalsIgnoreCase(s.d(new byte[]{14, Ascii.DC2, 93, 5}, "db8b88"))) ? s.d(new byte[]{8, 90, 85, 2, 81, Ascii.ESC, 11, Ascii.NAK, 87, 87}, "a74e44") : substring.equalsIgnoreCase(s.d(new byte[]{6, 94, 95}, "a79527")) ? s.d(new byte[]{90, 88, 80, 95, 83, Ascii.US, 6, 12, 84}, "351860") : s.d(new byte[]{80, 67, Ascii.SYN, 14, 13, 84, 0, 17, 91, 95, 89, 73, 94, 80, Ascii.DC2, 7, 16, 26, Ascii.DC2, 17, SignedBytes.MAX_POWER_OF_TWO, 85, 86, 11}, "13fbd7");
    }

    public static void a(String str, String str2) {
        f6536a = str;
        b = str2;
    }
}
