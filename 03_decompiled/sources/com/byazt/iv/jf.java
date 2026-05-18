package com.byazt.iv;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.idst.nui.FileUtil;
import com.hjq.permissions.Permission;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 111, 145})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class jf {

    @com.byazt.od.st(st = {0, 1, 111, 221})
    public static class st {
        public String ix;
        public String l;
        public String st;

        public st(String str, String str2, String str3) {
            this.st = str;
            this.ix = str2;
            this.l = str3;
        }

        public boolean equals(Object obj) {
            String str;
            if (!(obj instanceof st)) {
                return super.equals(obj);
            }
            st stVar = (st) obj;
            String str2 = this.st;
            return str2 != null && str2.equals(stVar.st) && (str = this.l) != null && str.equals(stVar.l);
        }

        public String toString() {
            try {
                return "<" + this.st + " name=\"" + this.ix + "\" path=\"" + this.l + "\" />";
            } catch (Throwable unused) {
                return super.toString();
            }
        }
    }

    private static List<String> ix() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(com.kuaishou.weapon.p0.g.f6411a);
        arrayList.add(com.kuaishou.weapon.p0.g.b);
        arrayList.add(com.kuaishou.weapon.p0.g.d);
        arrayList.add("android.permission.READ_PHONE_STATE");
        arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        arrayList.add(Permission.REQUEST_INSTALL_PACKAGES);
        arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
        arrayList.add("android.permission.ACCESS_FINE_LOCATION");
        return arrayList;
    }

    private static List<st> k() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new st("external-path", "tt_external_root", FileUtil.FILE_EXTENSION_SEPARATOR));
        return arrayList;
    }

    private static List<st> l() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new st("external-path", "tt_external_download", "Download"));
        arrayList.add(new st("external-files-path", "tt_external_files_download", "Download"));
        arrayList.add(new st("files-path", "tt_internal_file_download", "Download"));
        arrayList.add(new st("cache-path", "tt_internal_cache_download", "Download"));
        return arrayList;
    }

    public static void st() {
        Context context = com.byazt.hv.jf.getContext();
        if (context != null && com.byazt.hd.ax.l()) {
            st(context);
            String packageName = context.getPackageName();
            int i = context.getApplicationInfo().targetSdkVersion;
            PackageManager packageManager = context.getPackageManager();
            boolean z = false;
            boolean z2 = false;
            for (ProviderInfo providerInfo : packageManager.queryContentProviders(context.getApplicationInfo().processName, context.getApplicationInfo().uid, 131072)) {
                if ("com.byazt.nz.TTMultiProvider".equals(providerInfo.name)) {
                    String str = packageName + ".TTMultiProvider";
                    if (TextUtils.isEmpty(str) || !str.equals(providerInfo.authority)) {
                        com.byazt.hd.ax.k("TTAdSdk-InitChecker", "AndroidManifest.xml中TTMultiProvider配置异常：android:authorities，请参考接入文档");
                        com.byazt.br.l.l(3, "0");
                    } else {
                        com.byazt.br.l.l(3, "1");
                    }
                    z = true;
                } else {
                    if (providerInfo.authority.equals(packageName + ".TTFileProvider")) {
                        int i2 = Build.VERSION.SDK_INT;
                        if (i < 24) {
                            com.byazt.hd.ax.st("TTAdSdk-InitChecker", "TTFileProvider不需要适配：target=" + i + "&phone=" + i2 + ", require=24");
                            com.byazt.br.l.l(3, "1");
                        } else {
                            if (providerInfo.exported) {
                                com.byazt.hd.ax.k("TTAdSdk-InitChecker", "AndroidManifest.xml中TTFileProvider配置异常：android:exported，请参考接入文档");
                                com.byazt.br.l.l(3, "0");
                            }
                            if (!providerInfo.grantUriPermissions) {
                                com.byazt.hd.ax.k("TTAdSdk-InitChecker", "AndroidManifest.xml中TTFileProvider配置异常：android:grantUriPermissions，请参考接入文档");
                                com.byazt.br.l.l(3, "0");
                            }
                            try {
                                List<st> st2 = st(context, Integer.valueOf(String.valueOf(packageManager.getProviderInfo(new ComponentName(packageName, providerInfo.name), 128).metaData.get("android.support.FILE_PROVIDER_PATHS"))).intValue());
                                if (st2 == null || st2.isEmpty()) {
                                    com.byazt.hd.ax.k("TTAdSdk-InitChecker", "AndroidManifest.xml中TTFileProvider中路径配置异常，请参考接入文档");
                                    com.byazt.br.l.l(3, "0");
                                } else {
                                    List<st> l = l();
                                    List<st> k = k();
                                    for (st stVar : st2) {
                                        if (stVar != null) {
                                            l.remove(stVar);
                                            k.remove(stVar);
                                        }
                                    }
                                    if (l.isEmpty() && k.isEmpty()) {
                                        com.byazt.br.l.l(3, "1");
                                    } else {
                                        Iterator<st> it = l.iterator();
                                        while (it.hasNext()) {
                                            com.byazt.hd.ax.k("TTAdSdk-InitChecker", "    TTFileProvider缺少必要路径：" + it.next().toString());
                                        }
                                        Iterator<st> it2 = k.iterator();
                                        while (it2.hasNext()) {
                                            com.byazt.hd.ax.k("TTAdSdk-InitChecker", "    TTFileProvider缺少可选路径：" + it2.next().toString());
                                        }
                                        com.byazt.br.l.l(3, "0");
                                    }
                                }
                            } catch (Throwable th) {
                                com.byazt.hd.ax.l("TTAdSdk-InitChecker", "AndroidManifest.xml中TTFileProvider配置错误，请参考接入文档", th);
                                com.byazt.br.l.l(3, "0");
                            }
                        }
                        z2 = true;
                    }
                }
            }
            try {
                String[] strArr = packageManager.getPackageInfo(packageName, 4096).requestedPermissions;
                if (strArr == null || strArr.length <= 0) {
                    com.byazt.hd.ax.k("TTAdSdk-InitChecker", "AndroidManifest.xml中uses-permission配置丢失，请参考接入文档");
                } else {
                    List<String> ix = ix();
                    for (String str2 : strArr) {
                        if (str2 != null) {
                            ix.remove(str2);
                        }
                    }
                    if (!ix.isEmpty()) {
                        Iterator<String> it3 = ix.iterator();
                        while (it3.hasNext()) {
                            com.byazt.hd.ax.k("TTAdSdk-InitChecker", "    可能缺少权限：" + it3.next() + "，请参考接入文档");
                        }
                    }
                }
            } catch (Throwable th2) {
                com.byazt.hd.ax.l("TTAdSdk-InitChecker", "AndroidManifest.xml中uses-permission配置错误，请参考接入文档", th2);
            }
            try {
                int i3 = Build.VERSION.SDK_INT;
                if (i < 23) {
                    com.byazt.hd.ax.st("TTAdSdk-InitChecker", "动态权限不需要适配：target=" + i + "&phone=" + i3 + ", require=23");
                } else {
                    boolean st3 = com.byazt.ixa.eb.st().st(context, "android.permission.READ_PHONE_STATE");
                    boolean st4 = com.byazt.ixa.eb.st().st(context, "android.permission.ACCESS_COARSE_LOCATION");
                    boolean st5 = com.byazt.ixa.eb.st().st(context, "android.permission.ACCESS_FINE_LOCATION");
                    boolean st6 = com.byazt.ixa.eb.st().st(context, "android.permission.WRITE_EXTERNAL_STORAGE");
                    if (!st3) {
                        com.byazt.hd.ax.k("TTAdSdk-InitChecker", "动态权限没有获取，可能影响转化：android.permission.READ_PHONE_STATE");
                    }
                    if (!st4) {
                        com.byazt.hd.ax.k("TTAdSdk-InitChecker", "动态权限没有获取，可能影响转化：android.permission.ACCESS_COARSE_LOCATION");
                    }
                    if (!st5) {
                        com.byazt.hd.ax.k("TTAdSdk-InitChecker", "动态权限没有获取，可能影响转化：android.permission.ACCESS_FINE_LOCATION");
                    }
                    if (!st6) {
                        com.byazt.hd.ax.k("TTAdSdk-InitChecker", "动态权限没有获取，可能影响转化：android.permission.WRITE_EXTERNAL_STORAGE");
                    }
                }
            } catch (Throwable th3) {
                com.byazt.hd.ax.l("TTAdSdk-InitChecker", "动态权限获取异常，请检查并详细阅读接入文档", th3);
            }
            if (!z) {
                com.byazt.hd.ax.k("TTAdSdk-InitChecker", "××您没有配置TTMultiProvider，请参考接入文档，否则影响转化××");
            }
            if (z2) {
                return;
            }
            com.byazt.hd.ax.k("TTAdSdk-InitChecker", "××您没有配置TTFileProvider，请参考接入文档，否则影响转化××");
        }
    }

    private static String st(Context context) {
        try {
            return com.byazt.hd.q.ix(context);
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    private static List<st> st(Context context, int i) {
        XmlResourceParser xmlResourceParser;
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            xmlResourceParser = context.getResources().getXml(i);
        } catch (Throwable unused) {
            xmlResourceParser = null;
        }
        try {
            for (int eventType = xmlResourceParser.getEventType(); eventType != 1; eventType = xmlResourceParser.next()) {
                if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    int attributeCount = xmlResourceParser.getAttributeCount();
                    String str = null;
                    String str2 = null;
                    for (int i2 = 0; i2 < attributeCount; i2++) {
                        String attributeName = xmlResourceParser.getAttributeName(i2);
                        if (attributeName.equals("name")) {
                            str = xmlResourceParser.getAttributeValue(i2);
                        } else if (attributeName.equals("path")) {
                            str2 = xmlResourceParser.getAttributeValue(i2);
                        }
                    }
                    if (!TextUtils.isEmpty(name) && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                        arrayList.add(new st(name, str, str2));
                    }
                }
            }
            xmlResourceParser.close();
            return arrayList;
        } catch (Throwable unused2) {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            return null;
        }
    }
}
