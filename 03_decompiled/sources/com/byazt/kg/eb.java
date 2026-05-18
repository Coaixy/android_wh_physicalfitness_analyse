package com.byazt.kg;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Environment;
import android.util.Base64;
import androidx.annotation.RequiresApi;
import com.byazt.hd.ax;
import com.hjq.permissions.Permission;
import com.huawei.hms.framework.common.BundleUtil;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Calendar;

@com.byazt.od.st(st = {0, 1, 152, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public static int dm = 2;
    public static long eb = 15360;
    public static String ix = null;
    public static int k = 30;
    public static int l = 1;
    public static int lg = 4;
    public static int m = 8;
    public static int mi = 1;
    public static int re = 0;
    public static int sl = 32;
    public static String st = "images";
    public static int v = 16;

    public static Bitmap ix(String str) {
        byte[] decode = Base64.decode(str, 2);
        return BitmapFactory.decodeByteArray(decode, 0, decode.length);
    }

    public static boolean st(Context context, String str) {
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            if (strArr.length > 0) {
                for (String str2 : strArr) {
                    if (str.equals(str2)) {
                        return true;
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    @RequiresApi(api = 23)
    public static boolean ix(Context context, String str) {
        return context.checkSelfPermission(str) == 0;
    }

    public static File st() {
        try {
            File file = new File(Environment.getExternalStorageDirectory(), Environment.DIRECTORY_DCIM + File.separator + st);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, "JPG_Playable_Photo.jpg");
            if (!file2.exists()) {
                file2.createNewFile();
            }
            ix = file2.getAbsolutePath();
            return file2;
        } catch (IOException unused) {
            return null;
        }
    }

    public static File st(String str) {
        try {
            File file = new File(Environment.getExternalStorageDirectory(), Environment.DIRECTORY_DCIM + File.separator + "Camera");
            if (!file.exists()) {
                file.mkdirs();
            }
            Calendar calendar = Calendar.getInstance();
            File file2 = new File(file, (calendar.get(12) + BundleUtil.UNDERLINE_TAG + calendar.get(13) + BundleUtil.UNDERLINE_TAG + calendar.get(14)) + BundleUtil.UNDERLINE_TAG + str);
            if (!file2.exists()) {
                file2.createNewFile();
            }
            return file2;
        } catch (IOException unused) {
            return null;
        }
    }

    public static File st(String str, String str2) {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            File st2 = st(str);
            if (st2 != null && st2.exists()) {
                byte[] decode = Base64.decode(str2, 2);
                fileOutputStream = new FileOutputStream(st2);
                try {
                    fileOutputStream.write(decode, 0, decode.length);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    try {
                        fileOutputStream.close();
                    } catch (IOException e) {
                        ax.st(e);
                    }
                    return st2;
                } catch (IOException unused) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e2) {
                            ax.st(e2);
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException e3) {
                            ax.st(e3);
                        }
                    }
                    throw th;
                }
            }
            return null;
        } catch (IOException unused2) {
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean st(Context context, int i) {
        boolean st2;
        boolean st3;
        if (re == 0) {
            if (Build.VERSION.SDK_INT >= 33) {
                st2 = st(context, Permission.READ_MEDIA_IMAGES);
                st3 = true;
            } else {
                st2 = st(context, "android.permission.READ_EXTERNAL_STORAGE");
                st3 = st(context, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
            boolean st4 = st(context, Permission.CAMERA);
            boolean st5 = st(context, Permission.RECORD_AUDIO);
            PackageManager packageManager = context.getPackageManager();
            if (st2 && st3) {
                re |= mi;
            }
            if (st4 && packageManager.hasSystemFeature("android.hardware.camera")) {
                re |= dm;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.gyroscope")) {
                re |= lg;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.accelerometer")) {
                re |= m;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.compass")) {
                re |= v;
            }
            if (st5 && packageManager.hasSystemFeature("android.hardware.microphone")) {
                re |= sl;
            }
        }
        return (re & i) != 0;
    }

    @RequiresApi(api = 23)
    public static boolean st(Context context) {
        boolean z;
        boolean z2;
        if (Build.VERSION.SDK_INT >= 33) {
            z = context.checkSelfPermission(Permission.READ_MEDIA_IMAGES) == 0;
        } else {
            z = context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0;
            if (context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                z2 = false;
                return !z2 && z;
            }
        }
        z2 = true;
        if (z2) {
        }
    }
}
