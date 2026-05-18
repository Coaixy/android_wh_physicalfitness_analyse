package com.byazt.yr;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import com.huawei.openalliance.ad.constant.ba;
import com.tencent.smtt.sdk.TbsListener;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import java.io.File;
import java.io.FileInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 602, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    private static PackageInfo ix(@NonNull Context context, @NonNull File file, int i) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            st("unzip_getpackagearchiveinfo", "packageManager == null");
            return null;
        }
        try {
            return packageManager.getPackageArchiveInfo(file.getPath(), i);
        } catch (Throwable th) {
            st("unzip_getpackagearchiveinfo", "pm.getPackageArchiveInfo failed: " + th.getMessage());
            return null;
        }
    }

    public static PackageInfo st(@NonNull File file) {
        FileInputStream fileInputStream;
        ZipInputStream zipInputStream;
        ZipEntry nextEntry;
        int ix;
        long j;
        st stVar = null;
        String str = null;
        stVar = null;
        stVar = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                ZipInputStream zipInputStream2 = new ZipInputStream(fileInputStream);
                while (true) {
                    nextEntry = zipInputStream2.getNextEntry();
                    if (nextEntry == null) {
                        zipInputStream = null;
                        break;
                    }
                    if (!nextEntry.isDirectory()) {
                        if ("AndroidManifest.xml".equals(nextEntry.getName())) {
                            zipInputStream = zipInputStream2;
                            break;
                        }
                        zipInputStream2.closeEntry();
                    } else {
                        try {
                            zipInputStream2.closeEntry();
                        } catch (Throwable unused) {
                        }
                    }
                }
                if (nextEntry != null) {
                    try {
                        if ("AndroidManifest.xml".equals(nextEntry.getName())) {
                            st stVar2 = new st();
                            try {
                                stVar2.st(zipInputStream);
                                do {
                                    ix = stVar2.ix();
                                    if (ix == 1) {
                                        throw new l("已达到END_DOCUMENT");
                                    }
                                } while (ix != 2);
                                int eb = stVar2.eb();
                                String str2 = null;
                                String str3 = null;
                                for (int i = 0; i != eb; i++) {
                                    if (CacheDataUtils.DEVICE_KEY_VERSION_NAME.equals(stVar2.st(i))) {
                                        str3 = st(stVar2, i);
                                    } else if (ba.aX.equals(stVar2.st(i))) {
                                        str = st(stVar2, i);
                                    } else if ("package".equals(stVar2.st(i))) {
                                        str2 = st(stVar2, i);
                                    }
                                }
                                try {
                                    j = Long.parseLong(str);
                                } catch (l unused2) {
                                    j = -1;
                                }
                                if (j == -1) {
                                    throw new l("versionCode获取失败: ".concat(String.valueOf(str)));
                                }
                                PackageInfo packageInfo = new PackageInfo();
                                packageInfo.versionName = str3;
                                packageInfo.versionCode = (int) j;
                                packageInfo.packageName = str2;
                                try {
                                    zipInputStream2.closeEntry();
                                } catch (Throwable unused3) {
                                }
                                try {
                                    stVar2.st();
                                } catch (Throwable unused4) {
                                }
                                if (zipInputStream != null) {
                                    try {
                                        zipInputStream.close();
                                    } catch (Throwable unused5) {
                                    }
                                }
                                try {
                                    fileInputStream.close();
                                } catch (Throwable unused6) {
                                }
                                return packageInfo;
                            } catch (Throwable th) {
                                th = th;
                                stVar = stVar2;
                                try {
                                    throw new l("throwable: " + th.getMessage() + th.toString());
                                } finally {
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                throw new l("没有找到AndroidManifest.xml entry");
            } catch (Throwable th3) {
                th = th3;
                zipInputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
            zipInputStream = null;
        }
    }

    public static PackageInfo st(@NonNull Context context, @NonNull File file, int i) {
        com.byazt.eox.st.st(268435456);
        return ix(context, file, i);
    }

    private static void st(@NonNull String str, @NonNull String str2) {
        if (com.byazt.juy.l.mi() == null) {
            return;
        }
        try {
            new JSONObject().put("message", str2);
        } catch (JSONException unused) {
        }
    }

    private static String st(int i) {
        if ((i >>> 24) == 1) {
            return "android:";
        }
        return "";
    }

    private static String st(st stVar, int i) {
        int ix = stVar.ix(i);
        int l = stVar.l(i);
        if (ix == 3) {
            return stVar.k(i);
        }
        if (ix == 2) {
            return String.format("?%s%08X", st(l), Integer.valueOf(l));
        }
        if (ix >= 16 && ix <= 31) {
            return String.valueOf(l);
        }
        return String.format("<0x%X, type 0x%02X>", Integer.valueOf(l), Integer.valueOf(ix));
    }

    public static String st(Context context, PackageInfo packageInfo, String str) {
        ApplicationInfo applicationInfo;
        if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null) {
            return null;
        }
        applicationInfo.sourceDir = str;
        applicationInfo.publicSourceDir = str;
        try {
            return applicationInfo.loadLabel(context.getPackageManager()).toString();
        } catch (OutOfMemoryError e) {
            st("getPackageInfo::fail_load_label", e.getMessage());
            return null;
        }
    }
}
