package com.byazt.nf;

import android.content.Context;
import com.byazt.hv.jf;
import com.byazt.hv.q;
import com.byazt.hv.z;
import com.byazt.vl.ax;
import com.kwad.sdk.collector.AppStatusRules;
import dalvik.system.BaseDexClassLoader;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.Method;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 788, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public static Method ix = null;
    public static boolean l = st().exists();
    public static Boolean st;

    private static boolean ix(String str) {
        try {
            if (ix == null) {
                Method declaredMethod = Runtime.class.getDeclaredMethod("nativeLoad", String.class, ClassLoader.class);
                ix = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            BaseDexClassLoader baseDexClassLoader = (BaseDexClassLoader) re.class.getClassLoader();
            if (ix != null && baseDexClassLoader != null) {
                String findLibrary = baseDexClassLoader.findLibrary(str);
                synchronized (re.class) {
                    ix.invoke(null, findLibrary, baseDexClassLoader);
                }
                return true;
            }
        } catch (Throwable th) {
            l = false;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("lib", str);
                jSONObject.putOpt("msg", "lock load failed!");
            } catch (JSONException unused) {
            }
            ax.st().st("so_load_fail", jSONObject, th);
        }
        return false;
    }

    public static File st() {
        return new File(com.byazt.nt.ix.st(jf.getContext()), ".csj_so");
    }

    public static void st(String str) {
        try {
            if (l && ix(str)) {
                return;
            }
            System.loadLibrary(str);
        } catch (Throwable th) {
            th.printStackTrace();
            st(str, th);
        }
    }

    private static boolean st(String str, Throwable th) {
        String mi = z.mi();
        String str2 = "lib" + str + ".so";
        File file = new File(mi, "/lib/".concat(String.valueOf(str2)));
        if (file.exists() && file.length() > 0) {
            return st(str, file.getAbsolutePath());
        }
        File file2 = new File(mi, "apk/base-1.apk");
        if (file2.exists() && file2.length() > 0) {
            st(file2, file, str2);
            File file3 = new File(mi, "/lib/".concat(String.valueOf(str2)));
            if (file3.exists() && file3.length() > 0) {
                try {
                    System.loadLibrary(str);
                    return true;
                } catch (Throwable unused) {
                    return st(str, file3.getAbsolutePath());
                }
            }
            st(str, str2 + " unzip failed !", th);
            return false;
        }
        st(str, "load so filed! apk not exist! ", th);
        return false;
    }

    public static boolean ix() {
        Boolean bool = st;
        if (bool != null) {
            return bool.booleanValue();
        }
        st = Boolean.FALSE;
        try {
            Context context = jf.getContext();
            if ((context.getPackageManager().getPackageInfo(context.getPackageName(), 16384).applicationInfo.flags & 1) != 0) {
                st = Boolean.TRUE;
            }
        } catch (Exception e) {
            com.byazt.hd.ax.ix("SoLoaderUtil", e);
        }
        return st.booleanValue();
    }

    private static boolean st(String str, String str2) {
        try {
            System.load(str2);
            return true;
        } catch (Throwable th) {
            new File(str2).delete();
            st(str, "load so " + str + " filed! ", th);
            throw th;
        }
    }

    private static void st(File file, File file2, String str) {
        BufferedInputStream bufferedInputStream;
        FileOutputStream fileOutputStream;
        Throwable th;
        BufferedOutputStream bufferedOutputStream;
        try {
            ZipFile zipFile = new ZipFile(file);
            ZipEntry entry = zipFile.getEntry("lib/" + com.byazt.tg.ix.st() + "/" + str);
            if (entry == null) {
                entry = zipFile.getEntry("lib/armeabi/".concat(String.valueOf(str)));
            }
            if (entry == null) {
                return;
            }
            file2.getParentFile().mkdirs();
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(entry));
                    try {
                        bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedOutputStream = null;
                    }
                    try {
                        byte[] bArr = new byte[AppStatusRules.UploadConfig.DEFAULT_FILE_MAX_SIZE];
                        while (true) {
                            int read = bufferedInputStream.read(bArr);
                            if (read != -1) {
                                bufferedOutputStream.write(bArr, 0, read);
                            } else {
                                com.byazt.mo.ix.st(bufferedInputStream);
                                com.byazt.mo.ix.st(bufferedOutputStream);
                                com.byazt.mo.ix.st(fileOutputStream);
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        com.byazt.mo.ix.st(bufferedInputStream);
                        com.byazt.mo.ix.st(bufferedOutputStream);
                        com.byazt.mo.ix.st(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th4) {
                    bufferedInputStream = null;
                    th = th4;
                    bufferedOutputStream = null;
                }
            } catch (Throwable th5) {
                bufferedInputStream = null;
                fileOutputStream = null;
                th = th5;
                bufferedOutputStream = null;
            }
        } catch (Throwable th6) {
            com.byazt.hd.ax.ix("SoLoaderUtil", th6);
        }
    }

    private static void st(String str, String str2, Throwable th) {
        if ("maparmor".equals(str)) {
            q.st = false;
        }
        if (ix()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("lib", str);
            jSONObject.putOpt("msg", str2);
        } catch (JSONException unused) {
        }
        ax.st().st("so_load_fail", jSONObject, th);
    }
}
