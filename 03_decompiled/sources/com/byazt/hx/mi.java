package com.byazt.hx;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import com.alipay.sdk.util.f;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, 108, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class mi {

    @com.byazt.od.st(st = {0, 1, 108, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE})
    public static class st {
        public String eb;
        public String ix;
        public String k;
        public Drawable l;
        public boolean mi;
        public int re;
        public String st;

        public st(String str, String str2, Drawable drawable, String str3, String str4, int i, boolean z) {
            ix(str2);
            st(drawable);
            st(str);
            l(str3);
            k(str4);
            st(i);
            st(z);
        }

        public String eb() {
            return this.k;
        }

        public boolean ix() {
            return this.mi;
        }

        public String k() {
            return this.ix;
        }

        public String l() {
            return this.st;
        }

        public String mi() {
            return this.eb;
        }

        public int re() {
            return this.re;
        }

        public Drawable st() {
            return this.l;
        }

        public String toString() {
            return "{\n  pkg name: " + l() + "\n  app icon: " + st() + "\n  app name: " + k() + "\n  app path: " + eb() + "\n  app v name: " + mi() + "\n  app v code: " + re() + "\n  is system: " + ix() + f.d;
        }

        public void ix(String str) {
            this.ix = str;
        }

        public void k(String str) {
            this.eb = str;
        }

        public void l(String str) {
            this.k = str;
        }

        public void st(Drawable drawable) {
            this.l = drawable;
        }

        public void st(boolean z) {
            this.mi = z;
        }

        public void st(String str) {
            this.st = str;
        }

        public void st(int i) {
            this.re = i;
        }
    }

    public static st ix(String str) {
        try {
            PackageManager packageManager = com.byazt.juy.l.zw().getPackageManager();
            if (packageManager == null) {
                return null;
            }
            return st(packageManager, packageManager.getPackageInfo(str, 0));
        } catch (PackageManager.NameNotFoundException e) {
            com.byazt.vej.st.eb("AppUtils", "getAppInfo:" + e.getMessage());
            return null;
        }
    }

    private static boolean l(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static int st(String str) {
        if (l(str)) {
            return -1;
        }
        try {
            PackageInfo packageInfo = com.byazt.juy.l.zw().getPackageManager().getPackageInfo(str, 0);
            if (packageInfo == null) {
                return -1;
            }
            return packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            com.byazt.vej.st.eb("AppUtils", "getAppVersionCode:" + e.getMessage());
            return -1;
        }
    }

    private static st st(PackageManager packageManager, PackageInfo packageInfo) {
        String str;
        Drawable drawable = null;
        if (packageInfo == null) {
            return null;
        }
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        String str2 = packageInfo.packageName;
        if (applicationInfo != null && applicationInfo.loadLabel(packageManager) != null) {
            str = applicationInfo.loadLabel(packageManager).toString();
        } else {
            str = "";
        }
        String str3 = str;
        try {
            drawable = applicationInfo.loadIcon(packageManager);
        } catch (Exception unused) {
        }
        return new st(str2, str3, drawable, applicationInfo.sourceDir, packageInfo.versionName, packageInfo.versionCode, (applicationInfo.flags & 1) != 0);
    }
}
