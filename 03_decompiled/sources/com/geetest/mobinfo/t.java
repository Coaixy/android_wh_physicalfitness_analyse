package com.geetest.mobinfo;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.kuaishou.weapon.p0.an;
import java.lang.reflect.Field;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class t {
    public static JSONObject a(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        JSONObject jSONObject = new JSONObject();
        s sVar = new s();
        String a2 = a(context);
        try {
            Object newInstance = ClassLoader.getSystemClassLoader().loadClass(an.f6325a).newInstance();
            a(newInstance, "fieldCache", sVar, a2);
            a(newInstance, "methodCache", sVar, a2);
            a(newInstance, "constructorCache", sVar, a2);
            jSONObject.put(str, sVar.c() + "");
            jSONObject.put(str2, sVar.d() + "");
            jSONObject.put(str3, sVar.i() + "");
            jSONObject.put(str4, sVar.j() + "");
            jSONObject.put(str5, sVar.h() + "");
            jSONObject.put(str6, sVar.a() + "");
            jSONObject.put(str7, sVar.b() + "");
            jSONObject.put(str8, sVar.e() + "");
            jSONObject.put(str9, sVar.f() + "");
            jSONObject.put(str10, sVar.g() + "");
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static boolean a(Object obj, String str, s sVar, String str2) {
        try {
            Field declaredField = obj.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            Map map = (Map) declaredField.get(obj);
            if (map.isEmpty()) {
                return false;
            }
            for (Object obj2 : map.keySet()) {
                if (obj2.toString().contains(str2)) {
                    sVar.c(true);
                }
                if (obj2.toString().toLowerCase().contains("getDeviceId".toLowerCase())) {
                    sVar.d(true);
                }
                if (obj2.toString().toLowerCase().contains("SERIAL".toLowerCase())) {
                    sVar.i(true);
                }
                if (obj2.toString().toLowerCase().contains("getSSID".toLowerCase())) {
                    sVar.j(true);
                }
                if (obj2.toString().toLowerCase().contains("getMacAddress".toLowerCase())) {
                    sVar.h(true);
                }
                if (obj2.toString().toLowerCase().contains("BluetoothAdapter#getAddress".toLowerCase())) {
                    sVar.a(true);
                }
                if (obj2.toString().toLowerCase().contains("Secure#getString".toLowerCase())) {
                    sVar.b(true);
                }
                if (obj2.toString().toLowerCase().contains("getSubscriberId".toLowerCase())) {
                    sVar.e(true);
                }
                if (obj2.toString().toLowerCase().contains("getLatitude".toLowerCase())) {
                    sVar.f(true);
                }
                if (obj2.toString().toLowerCase().contains("getLongitude".toLowerCase())) {
                    sVar.g(true);
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    private static String a(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            if (packageInfo != null) {
                return packageInfo.packageName;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
