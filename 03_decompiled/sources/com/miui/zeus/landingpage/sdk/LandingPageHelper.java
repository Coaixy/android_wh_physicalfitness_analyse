package com.miui.zeus.landingpage.sdk;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.m;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class LandingPageHelper {
    private static final String TAG = s.d(new byte[]{116, 88, 87, 81, 93, 89, 6, 53, 83, 87, 82, 46, 93, 85, 73, 80, 70}, "899547");
    public static final String PRE_LOCALPATH_STRATEGY_URL_MD5 = s.d(new byte[]{121, 34, 3}, "4f6a62");
    public static final String PRE_LOCALPATH_STRATEGY_PATH = s.d(new byte[]{101, 39, 96, 42}, "5f4bf6");
    public static final String PRE_LOCALPATH_STRATEGY_URL_MIMO = s.d(new byte[]{41, 126, 124, 43}, "d71d39");

    public static boolean land(String str) {
        return land(str, false);
    }

    public static void preLoadWithLocalPath(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            m.b(TAG, s.d(new byte[]{Ascii.NAK, 84, 71, 92, 66, 15, Ascii.DC2, 69, 87, 93, 71, Ascii.DC2, Ascii.FS}, "e534bf"));
        } else {
            e.a(str, str2);
        }
    }

    public static void preLoadWithWebView(String str) {
        if (TextUtils.isEmpty(str)) {
            m.b(TAG, s.d(new byte[]{Ascii.ETB, 69, 95, 17, 12, 75, 65, 0, 95, SignedBytes.MAX_POWER_OF_TWO, 67, Ascii.US}, "b731e8"));
        } else {
            e.b(str);
        }
    }

    public static void registerAppLaunchListener(OnAppLaunchListener onAppLaunchListener) {
        a.a().a(onAppLaunchListener);
    }

    public static void registerDownloadListener(DownloadListener downloadListener) {
        b.a().a(downloadListener);
    }

    public static void unRegisterAppLaunchListener(OnAppLaunchListener onAppLaunchListener) {
        a.a().b(onAppLaunchListener);
    }

    public static void unRegisterDownloadListener(DownloadListener downloadListener) {
        b.a().b(downloadListener);
    }

    public static boolean land(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            m.b(TAG, s.d(new byte[]{Ascii.SYN, 19, 85, 68, 13, 66, 65, 0, 95, SignedBytes.MAX_POWER_OF_TWO, 67, Ascii.US}, "ca9dd1"));
            return false;
        }
        boolean a2 = d.a(str, z, -1);
        m.a(TAG, s.d(new byte[]{75, 80, 69, 76, 13, 68, 92}, "9569a0") + a2);
        return a2;
    }

    public static boolean land(String str, boolean z, int i) {
        if (TextUtils.isEmpty(str)) {
            m.b(TAG, s.d(new byte[]{70, Ascii.DC4, 9, Ascii.ETB, 81, SignedBytes.MAX_POWER_OF_TWO, 65, 0, 95, SignedBytes.MAX_POWER_OF_TWO, 67, Ascii.US}, "3fe783"));
            return false;
        }
        boolean a2 = d.a(str, z, i);
        m.a(TAG, s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 93, Ascii.DC2, 65, 84, 76, 92}, "28a488") + a2);
        return a2;
    }
}
