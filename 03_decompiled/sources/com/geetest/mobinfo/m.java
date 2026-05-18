package com.geetest.mobinfo;

import android.content.Context;
import android.os.Debug;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.FileReader;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class m {
    public static JSONObject a(Context context, String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, c(context) + "");
            jSONObject.put(str2, a(context) + "");
            jSONObject.put(str3, a() + "");
            if (z) {
                jSONObject.put(str4, "false");
            } else {
                jSONObject.put(str4, c() + "");
            }
            jSONObject.put(str5, b(context) + "");
            jSONObject.put(str6, b());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static boolean b(Context context) {
        try {
            boolean z = Settings.Secure.getInt(context.getContentResolver(), "mock_location", 0) != 0;
            if (z) {
                return false;
            }
            return z;
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean c(Context context) {
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", 0) > 0;
        } catch (Exception unused) {
            return false;
        }
    }

    private static String b() {
        String a2 = k.a().a("getprop init.svc.adbd");
        return (TextUtils.isEmpty(a2) || a2.length() <= 0 || a2.charAt(a2.length() + (-1)) != '\n') ? TextUtils.isEmpty(a2) ? "$unknown" : a2 : a2.substring(0, a2.length() - 1);
    }

    private static boolean c() {
        String readLine;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/status"));
            do {
                readLine = bufferedReader.readLine();
            } while (!readLine.contains("TracerPid"));
            String trim = readLine.substring(readLine.indexOf(":") + 1, readLine.length()).trim();
            bufferedReader.close();
            return !"0".equals(trim);
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean a(Context context) {
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean a() {
        try {
            return Debug.isDebuggerConnected();
        } catch (Exception unused) {
            return false;
        }
    }
}
