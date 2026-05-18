package com.miui.zeus.landingpage.sdk.js;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.landingpage.sdk.OnAppLaunchListener;
import com.miui.zeus.landingpage.sdk.a;
import com.miui.zeus.mimo.sdk.C1261r;
import com.miui.zeus.mimo.sdk.m;
import com.miui.zeus.mimo.sdk.n;
import com.miui.zeus.mimo.sdk.o;
import com.miui.zeus.mimo.sdk.o8;
import com.miui.zeus.mimo.sdk.p8;
import com.miui.zeus.mimo.sdk.u;
import com.miui.zeus.mimo.sdk.w;
import com.miui.zeus.mimo.sdk.w8;
import com.miui.zeus.mimo.sdk.y;
import ijiami_1011.s.s.s;
import java.util.Iterator;
import java.util.Set;
import kotlin.io.encoding.Base64;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class LPJsCallee {
    private static final int DEEPLINK_EXIST_DEEPLINK_DONE = 3;
    private static final int DEEPLINK_EXIST_PACKAGE_DONE = 4;
    private static final int DEEPLINK_EXIST_PACKAGE_FAIL = 5;
    private static final int DEEPLINK_NOT_EXIST_PACKAGE_DONE = 1;
    private static final int DEEPLINK_NOT_EXIST_PACKAGE_FAIL = 2;
    private static final String TAG = s.d(new byte[]{117, 101, Byte.MAX_VALUE, 71, 112, 7, 13, 9, 87, 85}, "95543f");
    private static final int TYPE_DEEPLINK = 1;
    private static final int TYPE_DOWNLOAD = 0;
    private AppLaunchProxy mAppLaunchProxy;
    private Context mContext;
    private n mDownloadListener;
    private C1261r mMiMarketHelper;
    private int mProgress;
    private final WebView mWebView;
    private boolean mRegister = false;
    private String mMethodName = "";
    private String mPackageName = "";
    private String mDowndloadUrl = "";

    public interface AppLaunchProxy {
        void appLaunchCallBack(OnAppLaunchProxyCallBack onAppLaunchProxyCallBack);
    }

    public interface OnAppLaunchProxyCallBack {
        void appLaunchCallBack(boolean z);
    }

    public LPJsCallee(Context context, WebView webView) {
        this.mContext = context;
        this.mWebView = webView;
        this.mMiMarketHelper = new C1261r(context);
        initDownloadListener();
    }

    private void addExtraData(Uri.Builder builder, String str) {
        if (TextUtils.isEmpty(str)) {
            m.a(TAG, s.d(new byte[]{85, 7, 0, 124, Ascii.GS, Ascii.DC2, 19, 4, 118, 81, 67, 7, Ascii.DC4, 6, Ascii.FS, 77, Ascii.ETB, 7, 48, 16, 87, 66, 78, 54, 85, 17, 5, 84, Ascii.SYN, 70, 8, Ascii.SYN, Ascii.DC2, 85, 90, Ascii.SYN, SignedBytes.MAX_POWER_OF_TWO, 26}, "4cd9ef"));
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optBoolean(s.d(new byte[]{85, 26, 16, 57, 90, 84, Ascii.DC4, 11, 81, 88, 96, 14, 85, 12, 45, 8, 69, 65, 0, 9, 94, 85, 83}, "0bdf65"), false)) {
                builder.appendQueryParameter(s.d(new byte[]{8, 82, 17, 15, 7, 95, 54, 13, 87, 94, 126, 8, Ascii.ETB, 71, 5, 13, 8, 82, 5}, "d3dad7"), String.valueOf(true));
                jSONObject.remove(s.d(new byte[]{80, 74, 71, Base64.padSymbol, 92, 81, Ascii.DC4, 11, 81, 88, 96, 14, 80, 92, 122, 12, 67, 68, 0, 9, 94, 85, 83}, "523b00"));
            }
            builder.appendQueryParameter(s.d(new byte[]{4, Ascii.GS, 76, Ascii.SYN, 84, 107, 16, 16, 87, 66, 78, 57, 17, 4, 74, 5, 88, 71}, "ae8d54"), jSONObject.toString());
        } catch (JSONException e) {
            builder.appendQueryParameter(s.d(new byte[]{1, Ascii.ESC, Ascii.ETB, 67, 5, 107, 16, 16, 87, 66, 78, 57, Ascii.DC4, 2, 17, 80, 9, 71}, "dcc1d4"), str);
            m.b(TAG, s.d(new byte[]{84, 93, 83, 118, 78, 76, 19, 4, 118, 81, 67, 7, Ascii.NAK, 115, 100, 124, 120, 125, Ascii.EM, 6, 87, SignedBytes.MAX_POWER_OF_TWO, 67, 15, 90, 87, 13}, "597368"), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callbackAppLaunchResult(String str, String str2) {
        Set<OnAppLaunchListener> b = a.a().b();
        boolean z = false;
        if (!TextUtils.isEmpty(str)) {
            String str3 = s.d(new byte[]{69, 7, 68, 123, 5, 91, 13, 7, 83, 83, 92, 32, 89, 16, 126, 87, 16, 94, 7, Ascii.FS, 115, SignedBytes.MAX_POWER_OF_TWO, 71, 42, 87, Ascii.ETB, 94, 91, 12, Ascii.ETB, 5, 0, 87, SignedBytes.MAX_POWER_OF_TWO, 123, 15, 88, 9, 13}, "6b08d7") + str;
            String str4 = TAG;
            m.a(str4, str3);
            Context context = this.mContext;
            int i = w8.f6983a;
            try {
                m.a(s.d(new byte[]{119, 88, 84, Ascii.ETB, 14, 12, 5, 48, 70, 89, 91, Ascii.NAK}, "660eae"), s.d(new byte[]{10, Ascii.SYN, 3, 12, 17, 103, 19, 9, Ascii.DC2}, "effb12") + str);
            } catch (Exception unused) {
            }
            if (!TextUtils.isEmpty(str)) {
                Intent intent = new Intent(s.d(new byte[]{4, 13, 0, Ascii.ETB, 88, 15, 5, 75, 91, 94, 67, 3, 11, Ascii.ETB, 74, 4, 84, Ascii.DC2, 8, 10, 92, Ascii.RS, 97, 47, 32, 52}, "ecde7f"));
                intent.setData(Uri.parse(str));
                intent.setFlags(268435456);
                context.startActivity(intent);
                m.a(str4, s.d(new byte[]{71, 85, 71, 114, 0, 91, 13, 7, 83, 83, 92, 32, 91, 66, 125, 94, Ascii.NAK, 94, 7, Ascii.FS, 115, SignedBytes.MAX_POWER_OF_TWO, 71, 42, 85, 69, 93, 82, 9, Ascii.ETB, Ascii.ETB, 12, 83, 16, 83, 3, 81, SignedBytes.MAX_POWER_OF_TWO, 95, 88, 15, 92, 65, Ascii.SYN, 71, 83, 84, 3, 71, 67}, "4031a7"));
                postMessageToJs(1, this.mMethodName, String.valueOf(3));
                z = true;
            }
            if (w8.c(this.mContext, str2)) {
                m.a(TAG, s.d(new byte[]{68, 87, Ascii.SYN, 122, 88, 92, 13, 7, 83, 83, 92, 32, 88, SignedBytes.MAX_POWER_OF_TWO, 44, 86, 77, 89, 7, Ascii.FS, 115, SignedBytes.MAX_POWER_OF_TWO, 71, 42, 86, 71, 12, 90, 81, 16, 5, 0, 87, SignedBytes.MAX_POWER_OF_TWO, 91, 15, 89, 89, 66, 95, 88, 89, 13, 0, 86, 16, 65, 15, 86, Ascii.DC2, Ascii.DC2, 88, 90, 91, 0, 2, 87, 126, 86, 11, 82, Ascii.DC2, 17, 76, 90, 83, 4, Ascii.SYN, 65}, "72b990"));
                postMessageToJs(1, this.mMethodName, String.valueOf(4));
                z = true;
            } else {
                m.a(TAG, s.d(new byte[]{68, 85, 66, 115, 89, 91, 13, 7, 83, 83, 92, 32, 88, 66, 120, 95, 76, 94, 7, Ascii.FS, 115, SignedBytes.MAX_POWER_OF_TWO, 71, 42, 86, 69, 88, 83, 80, Ascii.ETB, 5, 0, 87, SignedBytes.MAX_POWER_OF_TWO, 91, 15, 89, 91, Ascii.SYN, 86, 89, 94, 13, 0, 86, 16, 65, 15, 86, 16, 70, 81, 91, 92, 0, 2, 87, 126, 86, 11, 82, 16, 80, 81, 81, 91, 4, 1}, "706087"));
                postMessageToJs(1, this.mMethodName, String.valueOf(5));
            }
        } else if (w8.c(this.mContext, str2)) {
            m.a(TAG, s.d(new byte[]{70, 0, 70, 32, 86, 15, 13, 7, 83, 83, 92, 32, 90, Ascii.ETB, 124, 12, 67, 10, 7, Ascii.FS, 115, SignedBytes.MAX_POWER_OF_TWO, 71, 42, 84, 16, 92, 0, 95, 67, Ascii.ETB, 12, 83, 16, 71, 7, 86, 14, 83, 4, 82, 45, 0, 8, 87, 16, 68, 19, 86, 6, 87, 16, 68}, "5e2c7c"));
            postMessageToJs(1, this.mMethodName, String.valueOf(1));
            z = true;
        } else {
            m.a(TAG, s.d(new byte[]{69, 1, 71, 39, 83, 8, 13, 7, 83, 83, 92, 32, 89, Ascii.SYN, 125, 11, 70, 13, 7, Ascii.FS, 115, SignedBytes.MAX_POWER_OF_TWO, 71, 42, 87, 17, 93, 7, 90, 68, Ascii.ETB, 12, 83, 16, 71, 7, 85, 15, 82, 3, 87, 42, 0, 8, 87, 16, 81, 7, 95, 8, 86, 0}, "6d3d2d"));
            postMessageToJs(1, this.mMethodName, String.valueOf(2));
        }
        for (OnAppLaunchListener onAppLaunchListener : b) {
            if (z) {
                onAppLaunchListener.onSuccess(str2);
            } else {
                onAppLaunchListener.onFailed(str2);
            }
        }
    }

    private void initDownloadListener() {
        this.mDownloadListener = new n() { // from class: com.miui.zeus.landingpage.sdk.js.LPJsCallee.1
            @Override // com.miui.zeus.mimo.sdk.n
            public void onCancelDownload(String str) {
                m.a(s.d(new byte[]{45, 52, 123, 69, 119, 86, 13, 9, 87, 85}, "ad1647"), s.d(new byte[]{88, 87, 37, 84, 8, 86, 4, 9, 118, 95, SignedBytes.MAX_POWER_OF_TWO, 8, 91, 86, 7, 81, 70, 69, 0, 6, 89, 81, 80, 3, 121, 88, 11, 80, 91}, "79f5f5") + str);
                if (TextUtils.equals(LPJsCallee.this.mPackageName, str)) {
                    LPJsCallee lPJsCallee = LPJsCallee.this;
                    lPJsCallee.postMessageToJs(0, lPJsCallee.mMethodName, Integer.toString(-8), s.d(new byte[]{7}, "73a7cf"), s.d(new byte[]{3}, "3905b7"));
                    LPJsCallee.this.downloadCancel(str);
                }
            }

            @Override // com.miui.zeus.mimo.sdk.n
            public void onDownloadFailed(String str, int i) {
                m.a(s.d(new byte[]{46, 104, 44, 70, 119, 86, 13, 9, 87, 85}, "b8f547"), s.d(new byte[]{11, 88, 117, 89, 79, 12, 13, 10, 83, 84, 113, 7, 13, 90, 84, 82, Ascii.CAN, Ascii.DC2, 0, 6, 89, 81, 80, 3, 42, 87, 92, 83, 5}, "d6168b") + str + s.d(new byte[]{Ascii.NAK, 74, 66, 85, Ascii.SYN, 66, Ascii.DC2, 38, 93, 84, 82, 91}, "9964b7") + i);
                if (TextUtils.equals(LPJsCallee.this.mPackageName, str)) {
                    LPJsCallee lPJsCallee = LPJsCallee.this;
                    lPJsCallee.postMessageToJs(0, lPJsCallee.mMethodName, Integer.toString(-2), Integer.toString(LPJsCallee.this.mProgress), Integer.toString(i));
                    LPJsCallee.this.downloadFailed(str, i);
                }
            }

            @Override // com.miui.zeus.mimo.sdk.n
            public void onDownloadFinished(String str) {
                m.a(s.d(new byte[]{41, 50, 44, 16, 37, 85, 13, 9, 87, 85}, "ebfcf4"), s.d(new byte[]{93, 8, 37, 87, 79, 94, 13, 10, 83, 84, 113, 15, 92, 15, Ascii.DC2, 80, 93, 84, 65, Ascii.NAK, 83, 83, 92, 7, 85, 3, 47, 89, 85, 85, 92}, "2fa880") + str);
                if (TextUtils.equals(LPJsCallee.this.mPackageName, str)) {
                    LPJsCallee lPJsCallee = LPJsCallee.this;
                    lPJsCallee.postMessageToJs(0, lPJsCallee.mMethodName, Integer.toString(2), s.d(new byte[]{6, 86, 83}, "7fc250"), s.d(new byte[]{1}, "17cc7d"));
                    LPJsCallee.this.downloadFinished(str);
                }
            }

            @Override // com.miui.zeus.mimo.sdk.n
            public void onDownloadPaused(String str) {
                m.a(s.d(new byte[]{Byte.MAX_VALUE, 105, 44, 71, 38, 85, 13, 9, 87, 85}, "39f4e4"), s.d(new byte[]{13, 89, 113, 12, 68, 88, 13, 10, 83, 84, 103, 7, Ascii.ETB, 68, 80, 7, 19, 70, 0, 6, 89, 81, 80, 3, 44, 86, 88, 6, 14}, "b75c36") + str);
                if (TextUtils.equals(LPJsCallee.this.mPackageName, str)) {
                    LPJsCallee lPJsCallee = LPJsCallee.this;
                    lPJsCallee.postMessageToJs(0, lPJsCallee.mMethodName, Integer.toString(5), s.d(new byte[]{8}, "896298"), Integer.toString(-3));
                    LPJsCallee.this.downloadPaused(str);
                }
            }

            @Override // com.miui.zeus.mimo.sdk.n
            public void onDownloadProgressUpdated(String str, int i) {
                m.a(s.d(new byte[]{47, 54, 126, 17, 38, 80, 13, 9, 87, 85}, "cf4be1"), s.d(new byte[]{11, 10, 125, 90, 17, 90, 13, 10, 83, 84, 103, Ascii.DC4, 11, 3, 75, 80, Ascii.NAK, 71, 52, Ascii.NAK, 86, 81, 67, 3, 0, 68, 73, 84, 5, 95, 0, 2, 87, 126, 86, 11, 1, 89}, "dd95f4") + str + s.d(new byte[]{Ascii.NAK, Ascii.DC2, 69, 94, 2, Ascii.ETB, 4, Ascii.SYN, 65, 13}, "9b71ee") + i);
                if (TextUtils.equals(LPJsCallee.this.mPackageName, str)) {
                    LPJsCallee.this.mProgress = i;
                    LPJsCallee lPJsCallee = LPJsCallee.this;
                    lPJsCallee.postMessageToJs(0, lPJsCallee.mMethodName, Integer.toString(5), Integer.toString(i), Integer.toString(-2));
                    LPJsCallee.this.downloadProgressUpdated(str, i);
                }
            }

            @Override // com.miui.zeus.mimo.sdk.n
            public void onDownloadStarted(String str) {
                m.a(s.d(new byte[]{41, 53, 114, 75, 117, 84, 13, 9, 87, 85}, "ee8865"), s.d(new byte[]{86, 92, 115, 86, 67, 91, 13, 10, 83, 84, 100, Ascii.DC2, 88, SignedBytes.MAX_POWER_OF_TWO, 67, 92, 80, Ascii.NAK, 17, 4, 81, 91, 86, 1, 92, 124, 86, 84, 81, 8}, "927945") + str);
                if (TextUtils.equals(LPJsCallee.this.mPackageName, str)) {
                    LPJsCallee lPJsCallee = LPJsCallee.this;
                    lPJsCallee.postMessageToJs(0, lPJsCallee.mMethodName, Integer.toString(1), s.d(new byte[]{5}, "5c87fe"), s.d(new byte[]{9}, "957701"));
                    LPJsCallee.this.downloadStart(str);
                }
            }

            @Override // com.miui.zeus.mimo.sdk.n
            public void onExistDownload(String str) {
                LPJsCallee lPJsCallee = LPJsCallee.this;
                lPJsCallee.postMessageToJs(0, lPJsCallee.mMethodName, s.d(new byte[]{75, 80}, "fb6fa7"), String.valueOf(0), s.d(new byte[]{5}, "50e722"));
            }

            @Override // com.miui.zeus.mimo.sdk.n
            public void onInstallFailed(String str, int i) {
                m.a(s.d(new byte[]{117, 54, 47, Ascii.DC2, 37, 2, 13, 9, 87, 85}, "9feafc"), s.d(new byte[]{93, 95, 40, 10, 74, Ascii.DC2, 0, 9, 94, 118, 86, 15, 94, 84, 5, 68, 73, 7, 2, 14, 83, 87, 82, 40, 83, 92, 4, 89}, "21ad9f") + str + s.d(new byte[]{79, Ascii.DC2, SignedBytes.MAX_POWER_OF_TWO, 2, Ascii.NAK, 16, Ascii.DC2, 38, 93, 84, 82, 91}, "ca4cae") + i);
                if (TextUtils.equals(LPJsCallee.this.mPackageName, str)) {
                    LPJsCallee lPJsCallee = LPJsCallee.this;
                    lPJsCallee.postMessageToJs(0, lPJsCallee.mMethodName, Integer.toString(-3), s.d(new byte[]{84, 8, 4}, "e84257"), Integer.toString(i));
                    LPJsCallee.this.installFailed(str, i);
                }
            }

            @Override // com.miui.zeus.mimo.sdk.n
            public void onInstallStart(String str) {
                m.a(s.d(new byte[]{Byte.MAX_VALUE, 52, 124, SignedBytes.MAX_POWER_OF_TWO, 119, 80, 13, 9, 87, 85}, "3d6341"), s.d(new byte[]{14, 93, Byte.MAX_VALUE, 11, 75, SignedBytes.MAX_POWER_OF_TWO, 0, 9, 94, 99, 67, 7, 19, 71, Ascii.SYN, Ascii.NAK, 89, 87, 10, 4, 85, 85, 121, 7, 12, 86, 11}, "a36e84") + str);
                if (TextUtils.equals(LPJsCallee.this.mPackageName, str)) {
                    LPJsCallee lPJsCallee = LPJsCallee.this;
                    lPJsCallee.postMessageToJs(0, lPJsCallee.mMethodName, Integer.toString(3), s.d(new byte[]{1, 9, 9}, "099e0c"), s.d(new byte[]{83}, "c5cf39"));
                    LPJsCallee.this.installStart(str);
                }
            }

            @Override // com.miui.zeus.mimo.sdk.n
            public void onInstallSuccess(String str) {
                m.a(s.d(new byte[]{121, 99, 125, 74, 123, 3, 13, 9, 87, 85}, "53798b"), s.d(new byte[]{95, 94, 112, 86, 16, 65, 0, 9, 94, 99, 66, 5, 83, 85, 74, 75, 67, 69, 0, 6, 89, 81, 80, 3, 126, 81, 84, 93, 94}, "0098c5") + str);
                if (TextUtils.equals(LPJsCallee.this.mPackageName, str)) {
                    LPJsCallee lPJsCallee = LPJsCallee.this;
                    lPJsCallee.postMessageToJs(0, lPJsCallee.mMethodName, Integer.toString(4), s.d(new byte[]{3, 9, 0}, "2903ef"), s.d(new byte[]{1}, "1554da"));
                    LPJsCallee.this.installSuccess(str);
                }
            }
        };
    }

    private void registerDownloadListener() {
        if (this.mRegister) {
            return;
        }
        m.a(TAG, s.d(new byte[]{16, 85, 1, 91, Ascii.NAK, 67, 4, Ascii.ETB, 118, 95, SignedBytes.MAX_POWER_OF_TWO, 8, 14, 95, 7, 86, 42, 94, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4}, "b0f2f7"));
        this.mMiMarketHelper.a(this.mPackageName, this.mDownloadListener);
        this.mRegister = true;
    }

    @JavascriptInterface
    public void cancelDownloadAppDirectly(String str, String str2, String str3) {
        String str4 = s.d(new byte[]{82, 83, 11, 87, 3, 91, 37, 10, 69, 94, 91, 9, 80, 86, 36, 68, Ascii.SYN, 115, 8, Ascii.ETB, 87, 83, 67, 10, 72, Ascii.DC2, Ascii.NAK, 85, 5, 92, 0, 2, 87, 126, 86, 11, 84, 15}, "12e4f7") + str;
        String str5 = TAG;
        m.a(str5, str4);
        this.mPackageName = str;
        this.mMethodName = str3;
        m.a(str5, s.d(new byte[]{2, 0, 89, 7, 86, 89, 37, 10, 69, 94, 91, 9, 0, 5, 118, Ascii.DC4, 67, 113, 8, Ascii.ETB, 87, 83, 67, 10, Ascii.CAN, 65, 66, Ascii.SYN, 95, 8}, "aa7d35") + str2);
        com.miui.zeus.mimo.sdk.s a2 = com.miui.zeus.mimo.sdk.s.a();
        a2.getClass();
        com.miui.zeus.mimo.sdk.s.d = true;
        o8.i.execute(new y(a2, str2));
        m.a(str5, s.d(new byte[]{87, 0, 91, 81, 81, 89, 37, 10, 69, 94, 91, 9, 85, 5, 116, 66, 68, 113, 8, Ascii.ETB, 87, 83, 67, 10, 77, 65, 70, 71, 87, 86, 4, Ascii.SYN, 65, 13}, "4a5245") + true);
    }

    public void downloadCancel(String str) {
        com.miui.zeus.mimo.sdk.s.a().b.remove(str);
    }

    public void downloadFailed(String str, int i) {
        com.miui.zeus.mimo.sdk.s.a().b.remove(str);
    }

    public void downloadFinished(String str) {
        com.miui.zeus.mimo.sdk.s.a().b.remove(str);
    }

    public void downloadPaused(String str) {
        com.miui.zeus.mimo.sdk.s.a().a(str, 2);
    }

    public void downloadProgressUpdated(String str, int i) {
        com.miui.zeus.mimo.sdk.s.a().a(str, 3);
    }

    public void downloadStart(String str) {
        com.miui.zeus.mimo.sdk.s.a().a(str, 1);
    }

    @JavascriptInterface
    public int getApkVersion(String str) {
        return w8.a(this.mContext, str);
    }

    @JavascriptInterface
    public String getAppDownloadState(String str) {
        String str2 = s.d(new byte[]{1, 87, 70, 121, 71, 73, 37, 10, 69, 94, 91, 9, 7, 86, 97, 76, 86, 77, 4, 69, 66, 81, 84, 13, 7, 85, 87, 118, 86, 84, 4, 88}, "f22879") + str;
        String str3 = TAG;
        m.a(str3, str2);
        if (w8.b(this.mContext, str)) {
            o oVar = new o(4, 100);
            m.a(str3, oVar.toString());
            return oVar.toString();
        }
        o oVar2 = com.miui.zeus.mimo.sdk.s.a().b.get(str);
        if (oVar2 != null) {
            m.a(str3, oVar2.toString());
            return oVar2.toString();
        }
        m.a(str3, new o(-1, 0).toString());
        return new o(-1, 0).toString();
    }

    public void installFailed(String str, int i) {
        com.miui.zeus.mimo.sdk.s.a().b.remove(str);
    }

    public void installStart(String str) {
    }

    public void installSuccess(String str) {
        com.miui.zeus.mimo.sdk.s.a().b.remove(str);
    }

    @JavascriptInterface
    public boolean isFeatureSupport(int i) {
        return i >= 0 && i <= 4;
    }

    public void onDestroy() {
        m.a(TAG, s.d(new byte[]{12, 95, 119, 0, SignedBytes.MAX_POWER_OF_TWO, Ascii.SYN, 19, 10, 75}, "c13e3b"));
        C1261r c1261r = this.mMiMarketHelper;
        if (c1261r != null) {
            c1261r.a();
            this.mMiMarketHelper = null;
        }
        AppLaunchProxy appLaunchProxy = this.mAppLaunchProxy;
        if (appLaunchProxy != null) {
            appLaunchProxy.appLaunchCallBack(null);
        }
    }

    @JavascriptInterface
    public void pauseDownloadAppDirectly(String str, String str2, String str3) {
        String str4 = s.d(new byte[]{71, 89, 68, 70, 6, 112, 14, Ascii.DC2, 92, 92, 88, 7, 83, 121, 65, 69, 39, 93, 19, 0, 81, 68, 91, Ascii.US, Ascii.ETB, 92, 80, 65, 2, 9}, "7815c4") + this.mDowndloadUrl;
        String str5 = TAG;
        m.a(str5, str4);
        com.miui.zeus.mimo.sdk.s a2 = com.miui.zeus.mimo.sdk.s.a();
        String str6 = this.mDowndloadUrl;
        a2.getClass();
        o8.i.execute(new u(a2, str6));
        m.a(str5, s.d(new byte[]{Ascii.NAK, 3, 65, 66, 85, 39, 14, Ascii.DC2, 92, 92, 88, 7, 1, 35, 68, 65, 116, 10, 19, 0, 81, 68, 91, Ascii.US, 69, 17, 65, 82, 83, 6, Ascii.DC2, Ascii.SYN, 15}, "eb410c") + true);
    }

    public void postMessageToJs(final int i, final String str, final String... strArr) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        p8.b.post(new Runnable() { // from class: com.miui.zeus.landingpage.sdk.js.LPJsCallee.3
            @Override // java.lang.Runnable
            public void run() {
                String str2;
                WebView webView;
                ValueCallback<String> valueCallback;
                int i2 = i;
                if (i2 == 0) {
                    str2 = s.d(new byte[]{12, 0, Ascii.DC2, 89, Ascii.DC2, 81, 19, 12, 66, 68, 13}, "fad8a2") + str + s.d(new byte[]{26}, "2faf0b") + strArr[0] + s.d(new byte[]{Ascii.NAK}, "970c6a") + strArr[1] + s.d(new byte[]{73, 17}, "e3dfa1") + LPJsCallee.this.mPackageName + s.d(new byte[]{Ascii.NAK, Ascii.NAK}, "798e10") + strArr[2] + s.d(new byte[]{Ascii.CAN}, "140e0c");
                    m.a(s.d(new byte[]{42, 99, 125, 67, 122, 89, 13, 9, 87, 85}, "f37098"), s.d(new byte[]{50, 105, 54, 118, 108, 117, 46, 50, 124, 124, 120, 39, 34, 16, 2, 92, 68, 95, 45, 10, 83, 84, 122, 3, Ascii.DC2, 88, 9, 87, 96, 69, 19, 88}, "f0f331") + str2);
                    webView = LPJsCallee.this.mWebView;
                    valueCallback = new ValueCallback<String>() { // from class: com.miui.zeus.landingpage.sdk.js.LPJsCallee.3.2
                        @Override // android.webkit.ValueCallback
                        public void onReceiveValue(String str3) {
                        }
                    };
                } else {
                    if (i2 != 1) {
                        return;
                    }
                    str2 = s.d(new byte[]{91, 82, 16, 89, SignedBytes.MAX_POWER_OF_TWO, 83, 19, 12, 66, 68, 13}, "13f830") + str + s.d(new byte[]{73, 71}, "aea110") + LPJsCallee.this.mPackageName + s.d(new byte[]{26, Ascii.DC4}, "88c9ae") + strArr[0] + s.d(new byte[]{77}, "dc0577");
                    m.a(s.d(new byte[]{117, 99, 41, 65, 34, 83, 13, 9, 87, 85}, "93c2a2"), s.d(new byte[]{53, 60, 104, 115, 109, 113, 36, 32, 98, 124, 126, 40, 42, 69, 92, 83, 87, 69, 45, 12, 92, 91, 122, 3, Ascii.NAK, 13, 87, 82, 97, 65, 19, 88}, "ae8625") + str2);
                    webView = LPJsCallee.this.mWebView;
                    valueCallback = new ValueCallback<String>() { // from class: com.miui.zeus.landingpage.sdk.js.LPJsCallee.3.1
                        @Override // android.webkit.ValueCallback
                        public void onReceiveValue(String str3) {
                        }
                    };
                }
                webView.evaluateJavascript(str2, valueCallback);
            }
        });
    }

    @JavascriptInterface
    public void quitCurrentWebview() {
        m.a(TAG, s.d(new byte[]{71, 17, 94, Ascii.DC2, 115, 71, 19, Ascii.ETB, 87, 94, 67, 49, 83, 6, 65, 15, 85, 69}, "6d7f02"));
        try {
            Context context = this.mContext;
            if (context == null || !(context instanceof Activity)) {
                return;
            }
            ((Activity) context).finish();
        } catch (Exception e) {
            m.b(TAG, s.d(new byte[]{66, 71, 81, Ascii.SYN, 38, Ascii.SYN, 19, Ascii.ETB, 87, 94, 67, 49, 86, 80, 78, 11, 0, Ascii.DC4, 65, 0, 8}, "328bec"), e);
        }
    }

    @JavascriptInterface
    public void resumeDownloadAppDirectly(String str, String str2) {
        String str3 = s.d(new byte[]{Ascii.SYN, 85, Ascii.DC2, 65, 8, 87, 37, 10, 69, 94, 91, 9, 5, 84, 32, 68, Ascii.NAK, 118, 8, Ascii.ETB, 87, 83, 67, 10, Ascii.GS, 16, 17, 85, 6, 89, 0, 2, 87, 126, 86, 11, 1, 13}, "d0a4e2") + str;
        String str4 = TAG;
        m.a(str4, str3);
        this.mPackageName = str;
        registerDownloadListener();
        m.a(str4, s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 80, 71, 71, 88, 92, 37, 10, 69, 94, 91, 9, 83, 81, 117, 66, 69, 125, 8, Ascii.ETB, 87, 83, 67, 10, 75, Ascii.NAK, 80, 83, 65, 88, 92}, "254259") + this.mDowndloadUrl);
        com.miui.zeus.mimo.sdk.s a2 = com.miui.zeus.mimo.sdk.s.a();
        String str5 = this.mDowndloadUrl;
        a2.getClass();
        com.miui.zeus.mimo.sdk.s.d = false;
        o8.i.execute(new w(a2, str5));
        m.a(str4, s.d(new byte[]{16, 1, 68, 65, 89, 84, 37, 10, 69, 94, 91, 9, 3, 0, 118, 68, 68, 117, 8, Ascii.ETB, 87, 83, 67, 10, Ascii.ESC, 68, 68, 65, 87, 82, 4, Ascii.SYN, 65, 13}, "bd7441") + true);
    }

    public void setAppLaunchProxy(AppLaunchProxy appLaunchProxy) {
        this.mAppLaunchProxy = appLaunchProxy;
    }

    @JavascriptInterface
    public void setCallbackForNotifyAppLaunch(final String str, final String str2, String str3) {
        this.mPackageName = str2;
        this.mMethodName = str3;
        AppLaunchProxy appLaunchProxy = this.mAppLaunchProxy;
        if (appLaunchProxy != null) {
            appLaunchProxy.appLaunchCallBack(new OnAppLaunchProxyCallBack() { // from class: com.miui.zeus.landingpage.sdk.js.LPJsCallee.2
                @Override // com.miui.zeus.landingpage.sdk.js.LPJsCallee.OnAppLaunchProxyCallBack
                public void appLaunchCallBack(boolean z) {
                    if (!z) {
                        LPJsCallee.this.callbackAppLaunchResult(str, str2);
                        return;
                    }
                    if (TextUtils.isEmpty(str)) {
                        LPJsCallee lPJsCallee = LPJsCallee.this;
                        lPJsCallee.postMessageToJs(1, lPJsCallee.mMethodName, String.valueOf(1));
                    } else {
                        LPJsCallee lPJsCallee2 = LPJsCallee.this;
                        lPJsCallee2.postMessageToJs(1, lPJsCallee2.mMethodName, String.valueOf(3));
                    }
                    Iterator<OnAppLaunchListener> it = a.a().b().iterator();
                    while (it.hasNext()) {
                        it.next().onSuccess(str2);
                    }
                }
            });
        } else {
            callbackAppLaunchResult(str, str2);
        }
    }

    @JavascriptInterface
    public void startInstallAppDirectly(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        String str9 = TAG;
        m.a(str9, s.d(new byte[]{75, Ascii.DC2, 2, Ascii.DC4, 71, 126, 15, Ascii.SYN, 70, 81, 91, 10, 121, Ascii.SYN, 19, 34, 90, 69, 4, 6, 70, 92, 78, 70, 81, 8}, "8fcf37"));
        this.mMethodName = str8;
        this.mPackageName = str;
        Uri.Builder buildUpon = Uri.parse(s.d(new byte[]{91, 5, Ascii.DC4, 15, 80, 17, 91, 74, Ascii.GS, 84, 82, Ascii.DC2, 87, 13, 10, Ascii.ETB, 26, 1, 4, 17, 83, 89, 91, 0, 90, 11, 7, 16}, "6dfd5e")).buildUpon();
        buildUpon.appendQueryParameter(s.d(new byte[]{11, 92}, "b85b81"), str);
        buildUpon.appendQueryParameter(s.d(new byte[]{70, 4, 91, 94, 5, 82, 4, 43, 83, 93, 82}, "6e85d5"), str);
        buildUpon.appendQueryParameter(s.d(new byte[]{69, 80, 84}, "7528f7"), str2);
        buildUpon.appendQueryParameter(s.d(new byte[]{7, 72, 19, 113, 10, 10, 4, 11, 70, 121, 83}, "f8c2fc"), str3);
        buildUpon.appendQueryParameter(s.d(new byte[]{Ascii.SYN, 3, 11, 5, 87, 68, 49, 4, 81, 91, 86, 1, 0, 40, 4, 12, 87}, "efea26"), this.mContext.getPackageName());
        buildUpon.appendQueryParameter(s.d(new byte[]{83, 66, 73, 54, 12, 94, 15, 4, 70, 69, 69, 3}, "229ee9"), str4);
        buildUpon.appendQueryParameter(s.d(new byte[]{8, 87, 10, 84, 93}, "f8d789"), str5);
        buildUpon.appendQueryParameter(s.d(new byte[]{16, 93, 93, SignedBytes.MAX_POWER_OF_TWO, 59, 5, Ascii.NAK, 4}, "c527df"), Boolean.toString(true));
        buildUpon.appendQueryParameter(s.d(new byte[]{86, Ascii.DC2, 86, 16, 91, 0, Ascii.CAN, 53, 93, 67, 94, Ascii.DC2, 80, 11, 93}, "9d3b7a"), Integer.toString(1));
        buildUpon.appendQueryParameter(s.d(new byte[]{71, 17, 88, 70, 77, 118, 14, Ascii.DC2, 92, 92, 88, 7, 80}, "4e9492"), Boolean.toString(true));
        addExtraData(buildUpon, str7);
        String decode = Uri.decode(buildUpon.toString());
        m.a(str9, s.d(new byte[]{Ascii.ETB, 69, 2, 16, 71, 125, 15, Ascii.SYN, 70, 81, 91, 10, 37, 65, 19, 38, 90, 70, 4, 6, 70, 92, 78, 70, 0, 80, Ascii.ETB, 3, 14}, "d1cb34") + decode);
        this.mDowndloadUrl = decode;
        registerDownloadListener();
        com.miui.zeus.mimo.sdk.s.a().a(decode);
        m.a(str9, s.d(new byte[]{17, SignedBytes.MAX_POWER_OF_TWO, 83, 17, Ascii.ETB, 43, 15, Ascii.SYN, 70, 81, 91, 10, 35, 68, 66, 39, 10, 16, 4, 6, 70, 92, 78, 70, 17, 65, 81, 0, 6, 17, Ascii.DC2, 88}, "b42ccb") + true);
    }

    @JavascriptInterface
    public void startInstallAppDirectly1(String str, String str2, String str3) {
        String str4 = s.d(new byte[]{65, 67, 5, 70, Ascii.ETB, 122, 15, Ascii.SYN, 70, 81, 91, 10, 115, 71, Ascii.DC4, 112, 10, 65, 4, 6, 70, 92, 78, 87, Ascii.DC2, 66, Ascii.SYN, 88, 94}, "27d4c3") + str2;
        String str5 = TAG;
        m.a(str5, str4);
        this.mMethodName = str3;
        this.mPackageName = str;
        this.mDowndloadUrl = str2;
        registerDownloadListener();
        com.miui.zeus.mimo.sdk.s.a().a(str2);
        m.a(str5, s.d(new byte[]{74, 66, 85, 19, 16, 124, 15, Ascii.SYN, 70, 81, 91, 10, 120, 70, 68, 37, 13, 71, 4, 6, 70, 92, 78, 87, Ascii.EM, 69, 65, 2, 7, 80, Ascii.DC2, Ascii.SYN, 15}, "964ad5") + true);
    }
}
