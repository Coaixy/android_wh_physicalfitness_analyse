package com.tianmu.nis.sdkwrapper;

import android.content.Context;
import android.os.Looper;
import android.widget.Toast;
import androidx.exifinterface.media.ExifInterface;
import com.alibaba.idst.nui.FileUtil;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.fasterxml.jackson.core.JsonPointer;
import com.huawei.hms.ads.ContentClassification;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class Utils {
    static {
        System.loadLibrary("secsdk_tianmu");
    }

    private static String doTypeShort(String str) {
        if (str.startsWith("[")) {
            return str.replace(FileUtil.FILE_EXTENSION_SEPARATOR, "/");
        }
        if (str.equals(IAdInterListener.AdProdType.PRODUCT_INTERSTITIAL)) {
            return "I";
        }
        if (str.equals("float")) {
            return "F";
        }
        if (str.equals("long")) {
            return ContentClassification.AD_CONTENT_CLASSIFICATION_J;
        }
        if (str.equals("double")) {
            return "D";
        }
        if (str.equals("short")) {
            return ExifInterface.LATITUDE_SOUTH;
        }
        if (str.equals("char")) {
            return "C";
        }
        if (str.equals("boolean")) {
            return "Z";
        }
        if (str.equals("byte")) {
            return "B";
        }
        return ("L" + str + ";").replace(FileUtil.FILE_EXTENSION_SEPARATOR, "/");
    }

    public static String getFieldSCDesc(Class cls, String str, String str2) {
        while (cls != null) {
            String vGetFieldSCDesc = vGetFieldSCDesc(cls, str, str2);
            if (vGetFieldSCDesc != "") {
                return vGetFieldSCDesc;
            }
            cls = cls.getSuperclass();
        }
        return "";
    }

    public static Object getStaticFO(String str, String str2) {
        try {
            Field field = Class.forName(str.replace(JsonPointer.SEPARATOR, '.')).getField(str2);
            Class<?> type = field.getType();
            return type == Integer.TYPE ? Integer.valueOf(field.getInt(null)) : type == Float.TYPE ? Float.valueOf(field.getFloat(null)) : type == Long.TYPE ? Long.valueOf(field.getLong(null)) : type == Double.TYPE ? Double.valueOf(field.getDouble(null)) : type == Short.TYPE ? Short.valueOf(field.getShort(null)) : type == Character.TYPE ? Character.valueOf(field.getChar(null)) : type == Boolean.TYPE ? Boolean.valueOf(field.getBoolean(null)) : type == Byte.TYPE ? Byte.valueOf(field.getByte(null)) : field.get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static native Object rL(Object[] objArr);

    public static void showRiskMessage(Context context, String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            Toast.makeText(context, str, 0).show();
            return;
        }
        Looper.prepare();
        Toast.makeText(context, str, 0).show();
        Looper.loop();
    }

    private static String vGetFieldSCDesc(Class cls, String str, String str2) {
        try {
            Field[] declaredFields = cls.getDeclaredFields();
            AccessibleObject.setAccessible(declaredFields, true);
            for (Field field : declaredFields) {
                String replace = field.getType().toString().replace("class ", "").replace("interface ", "");
                if (Modifier.isStatic(field.getModifiers()) && field.getName().equals(str) && str2.equals(doTypeShort(replace))) {
                    return field.getDeclaringClass().getName().replace(FileUtil.FILE_EXTENSION_SEPARATOR, "/");
                }
            }
            return "";
        } catch (NoClassDefFoundError unused) {
            return "NoClassDefFoundError";
        }
    }
}
