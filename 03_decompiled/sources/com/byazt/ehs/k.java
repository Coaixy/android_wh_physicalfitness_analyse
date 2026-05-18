package com.byazt.ehs;

import android.content.pm.PackageInfo;
import com.byazt.qi.mi;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.huawei.openalliance.ad.constant.ai;
import com.huawei.openalliance.ad.constant.ba;
import java.io.File;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

@com.byazt.od.st(st = {0, 1, ai.y, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public static eb st(File file) {
        ZipFile zipFile;
        st stVar;
        PackageInfo packageInfo;
        int ix;
        int i;
        try {
            if (!file.exists()) {
                ZeusLogger.w(ZeusLogger.TAG_INSTALL, file.getAbsolutePath() + " not exists!");
                mi.st((ZipFile) null);
                return null;
            }
            ZipFile zipFile2 = new ZipFile(file);
            try {
                ZipEntry entry = zipFile2.getEntry("AndroidManifest.xml");
                if (entry == null) {
                    ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "没有找到AndroidManifest.xml entry");
                    mi.st(zipFile2);
                    return null;
                }
                stVar = new st();
                try {
                    stVar.st(zipFile2.getInputStream(entry));
                    do {
                        ix = stVar.ix();
                        if (ix == 1) {
                            ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "已达到END_DOCUMENT");
                            try {
                                stVar.st();
                            } catch (Throwable unused) {
                            }
                            mi.st(zipFile2);
                            return null;
                        }
                    } while (ix != 2);
                    int l = stVar.l();
                    String str = null;
                    String str2 = null;
                    for (int i2 = 0; i2 != l; i2++) {
                        if (ba.aX.equals(stVar.st(i2))) {
                            str = st(stVar, i2);
                        } else if ("package".equals(stVar.st(i2))) {
                            str2 = st(stVar, i2);
                        }
                    }
                    try {
                        i = Integer.parseInt(str);
                    } catch (Throwable unused2) {
                        i = -1;
                    }
                    if (i == -1) {
                        ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "versionCode获取失败:".concat(String.valueOf(str)));
                        try {
                            stVar.st();
                        } catch (Throwable unused3) {
                        }
                        mi.st(zipFile2);
                        return null;
                    }
                    eb ebVar = new eb(str2, i);
                    try {
                        stVar.st();
                    } catch (Throwable unused4) {
                    }
                    mi.st(zipFile2);
                    return ebVar;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    zipFile = zipFile2;
                    th = th2;
                    try {
                        packageInfo = Zeus.getAppApplication().getPackageManager().getPackageArchiveInfo(file.getPath(), 0);
                    } catch (Throwable unused5) {
                        packageInfo = null;
                    }
                    try {
                        if (packageInfo == null) {
                            ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "packageArchiveInfo == null", th);
                            return null;
                        }
                        eb ebVar2 = new eb(packageInfo.packageName, packageInfo.versionCode);
                        if (stVar != null) {
                            try {
                                stVar.st();
                            } catch (Throwable unused6) {
                            }
                        }
                        mi.st(zipFile);
                        return ebVar2;
                    } finally {
                        if (stVar != null) {
                            try {
                                stVar.st();
                            } catch (Throwable unused7) {
                            }
                        }
                        mi.st(zipFile);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                stVar = null;
            }
        } catch (Throwable th4) {
            th = th4;
            zipFile = null;
            stVar = null;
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
}
