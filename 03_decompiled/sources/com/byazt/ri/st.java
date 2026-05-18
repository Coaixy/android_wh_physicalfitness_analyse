package com.byazt.ri;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.ze.iy;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

@com.byazt.od.st(st = {0, 1, 1990, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements iy {
    @SuppressLint({"[ByDesign12.1]UsingRuntimeExec"})
    private String st(String str) {
        BufferedReader bufferedReader;
        Throwable th;
        Process process;
        try {
            process = Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str)));
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()), 1024);
                try {
                    String readLine = bufferedReader.readLine();
                    try {
                        bufferedReader.close();
                    } catch (IOException e) {
                        ax.l("SystemPropAdb", "Exception while closing InputStream", e);
                    }
                    try {
                        process.destroy();
                    } catch (Throwable unused) {
                    }
                    return readLine;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        ax.l("SystemPropAdb", "Unable to read sysprop ".concat(String.valueOf(str)), th);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e2) {
                                ax.l("SystemPropAdb", "Exception while closing InputStream", e2);
                            }
                        }
                        if (process == null) {
                            return "";
                        }
                        try {
                            process.destroy();
                            return "";
                        } catch (Throwable unused2) {
                            return "";
                        }
                    } finally {
                    }
                }
            } catch (Throwable th3) {
                bufferedReader = null;
                th = th3;
            }
        } catch (Throwable th4) {
            bufferedReader = null;
            th = th4;
            process = null;
        }
    }

    @Override // com.byazt.ze.iy
    public String get(String str) {
        return st(str);
    }

    @Override // com.byazt.ze.iy
    public boolean getBoolean(String str) {
        String st = st(str);
        if (TextUtils.isEmpty(st)) {
            return false;
        }
        try {
            return Boolean.parseBoolean(st);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.byazt.ze.iy
    public int getInt(String str) {
        String st = st(str);
        if (TextUtils.isEmpty(st)) {
            return 0;
        }
        try {
            return Integer.parseInt(st);
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // com.byazt.ze.iy
    public long getLong(String str) {
        String st = st(str);
        if (TextUtils.isEmpty(st)) {
            return 0L;
        }
        try {
            return Long.parseLong(st);
        } catch (Exception unused) {
            return 0L;
        }
    }

    @Override // com.byazt.ze.iy
    public void set(String str, String str2) {
    }
}
