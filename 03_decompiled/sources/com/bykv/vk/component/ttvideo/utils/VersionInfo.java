package com.bykv.vk.component.ttvideo.utils;

import android.os.Build;
import com.byazt.hd.ax;
import java.io.BufferedReader;
import java.io.FileReader;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class VersionInfo {
    private static String[] mVersion;

    public static String[] getVersion() {
        FileReader fileReader;
        if (mVersion == null) {
            String[] strArr = {com.igexin.push.core.b.m, com.igexin.push.core.b.m, com.igexin.push.core.b.m, com.igexin.push.core.b.m};
            BufferedReader bufferedReader = null;
            try {
                try {
                    fileReader = new FileReader("/proc/version");
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(fileReader, 8192);
                        try {
                            strArr[0] = bufferedReader2.readLine().split("\\s+")[2];
                            try {
                                bufferedReader2.close();
                                fileReader.close();
                            } catch (Throwable th) {
                                try {
                                    ax.st(th);
                                    fileReader.close();
                                } finally {
                                    try {
                                        fileReader.close();
                                    } catch (Throwable th2) {
                                        ax.st(th2);
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Throwable th3) {
                                    try {
                                        ax.st(th3);
                                        if (fileReader != null) {
                                            fileReader.close();
                                        }
                                    } catch (Throwable th4) {
                                        if (fileReader != null) {
                                        }
                                        throw th4;
                                    }
                                }
                            }
                            if (fileReader != null) {
                                fileReader.close();
                            }
                            strArr[1] = Build.VERSION.RELEASE;
                            strArr[2] = Build.MODEL;
                            strArr[3] = Build.DISPLAY;
                            mVersion = strArr;
                            return mVersion;
                        }
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    fileReader = null;
                }
            } catch (Throwable th5) {
                ax.st(th5);
            }
            strArr[1] = Build.VERSION.RELEASE;
            strArr[2] = Build.MODEL;
            strArr[3] = Build.DISPLAY;
            mVersion = strArr;
        }
        return mVersion;
    }
}
