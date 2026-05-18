package com.zjwh.android_wh_physicalfitness.utils;

import android.os.Environment;
import android.text.TextUtils;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import java.io.File;
import java.math.BigDecimal;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class CacheFileUtils {
    public static final String APK_FILE = "apks";
    public static final String APP_FOLDER = "zjwh";
    private static final String KEY_SDCARD = Environment.getExternalStorageDirectory().getPath();

    public static boolean checkApkExist(String apkPath) {
        return new File(getApkPath(apkPath)).exists();
    }

    public static void delApkTemp(String fileName) {
        File file = new File(fileName);
        if (file.exists()) {
            file.delete();
        }
    }

    private static boolean deleteDir(File dir) {
        if (dir != null && dir.isDirectory()) {
            for (String str : dir.list()) {
                if (!deleteDir(new File(dir, str))) {
                    return false;
                }
            }
        }
        return dir.delete();
    }

    public static String getApkPath(String fileName) {
        return getApkRootPath() + File.separator + fileName;
    }

    public static String getApkRootPath() {
        File externalFilesDir = MyApplication.getMInstance().getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS);
        if (externalFilesDir == null) {
            return "";
        }
        String path = externalFilesDir.getPath();
        File file = new File(path);
        if (!file.exists()) {
            file.mkdirs();
        }
        return path;
    }

    public static String getFormatSize(double size) {
        double d = size / 1024.0d;
        if (d < 1.0d) {
            return "0K";
        }
        double d2 = d / 1024.0d;
        if (d2 < 1.0d) {
            return new BigDecimal(Double.toString(d)).setScale(2, 4).toPlainString() + "KB";
        }
        double d3 = d2 / 1024.0d;
        if (d3 < 1.0d) {
            return new BigDecimal(Double.toString(d2)).setScale(2, 4).toPlainString() + "MB";
        }
        double d4 = d3 / 1024.0d;
        if (d4 < 1.0d) {
            return new BigDecimal(Double.toString(d3)).setScale(2, 4).toPlainString() + "GB";
        }
        return new BigDecimal(d4).setScale(2, 4).toPlainString() + "TB";
    }

    public static String getRootPath() {
        String sDPath = getSDPath();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(sDPath);
        stringBuffer.append(File.separator);
        stringBuffer.append(APP_FOLDER);
        String stringBuffer2 = stringBuffer.toString();
        File file = new File(stringBuffer2);
        if (!file.exists()) {
            file.mkdirs();
        }
        return stringBuffer2;
    }

    public static String getRunPointResPath() {
        String str = getRootPath() + File.separator + "res";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str;
    }

    public static String getSDPath() {
        File externalStorageDirectory = isSDCardAvailable() ? Environment.getExternalStorageDirectory() : Environment.getRootDirectory();
        return (externalStorageDirectory == null || TextUtils.isEmpty(externalStorageDirectory.getPath())) ? KEY_SDCARD : externalStorageDirectory.getPath();
    }

    public static String getSportLogPath() {
        File externalFilesDir;
        String rootPath = getRootPath();
        if (SdkVersionUtil.greaterOrEqualQ() && (externalFilesDir = MyApplication.getMInstance().getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS)) != null) {
            rootPath = externalFilesDir.getPath();
        }
        File file = new File(rootPath);
        if (!file.exists()) {
            file.mkdirs();
        }
        return rootPath;
    }

    public static boolean isSDCardAvailable() {
        try {
            return Environment.getExternalStorageState().equals("mounted");
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
