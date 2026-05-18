package com.flyjingfish.android_aop_annotation;

import androidx.exifinterface.media.ExifInterface;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.huawei.hms.ads.ContentClassification;
import defpackage.o8;
import java.util.regex.Pattern;
import okhttp3.HttpUrl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class Conversions {
    private static final Pattern classnameArrayPattern = Pattern.compile("\\[\\]");

    private Conversions() {
    }

    public static Object booleanObject(boolean z) {
        return Boolean.valueOf(z);
    }

    public static boolean booleanValue(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        throw new ClassCastException(obj.getClass().getName() + " can not be converted to boolean");
    }

    public static Object byteObject(byte b) {
        return Byte.valueOf(b);
    }

    public static byte byteValue(Object obj) {
        if (obj == null) {
            return (byte) 0;
        }
        if (obj instanceof Number) {
            return ((Number) obj).byteValue();
        }
        throw new ClassCastException(obj.getClass().getName() + " can not be converted to byte");
    }

    public static Object charObject(char c) {
        return Character.valueOf(c);
    }

    public static char charValue(Object obj) {
        if (obj == null) {
            return (char) 0;
        }
        if (obj instanceof Character) {
            return ((Character) obj).charValue();
        }
        throw new ClassCastException(obj.getClass().getName() + " can not be converted to char");
    }

    public static Object doubleObject(double d) {
        return Double.valueOf(d);
    }

    public static double doubleValue(Object obj) {
        if (obj == null) {
            return 0.0d;
        }
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        throw new ClassCastException(obj.getClass().getName() + " can not be converted to double");
    }

    public static Object floatObject(float f) {
        return Float.valueOf(f);
    }

    public static float floatValue(Object obj) {
        if (obj == null) {
            return 0.0f;
        }
        if (obj instanceof Number) {
            return ((Number) obj).floatValue();
        }
        throw new ClassCastException(obj.getClass().getName() + " can not be converted to float");
    }

    private static String getArrayClazzName(String str) {
        int i = 0;
        int i2 = 0;
        while (true) {
            int indexOf = str.indexOf(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, i);
            if (indexOf == -1) {
                return o8.OooO00o("[", i2) + getTypeInternal(classnameArrayPattern.matcher(str).replaceAll(""));
            }
            i = indexOf + 2;
            i2++;
        }
    }

    public static Class<?> getClass_(String str) throws ClassNotFoundException {
        return IAdInterListener.AdProdType.PRODUCT_INTERSTITIAL.equals(str) ? Integer.TYPE : "short".equals(str) ? Short.TYPE : "byte".equals(str) ? Byte.TYPE : "char".equals(str) ? Character.TYPE : "long".equals(str) ? Long.TYPE : "float".equals(str) ? Float.TYPE : "double".equals(str) ? Double.TYPE : "boolean".equals(str) ? Boolean.TYPE : classnameArrayPattern.matcher(str).find() ? Class.forName(getArrayClazzName(str)) : Class.forName(str);
    }

    public static Class<?> getReturnClass(String str) {
        try {
            if (str.startsWith("[")) {
                return Class.forName(str);
            }
            if (str.startsWith("L")) {
                return Class.forName(str.substring(1, str.length() - 1));
            }
            return null;
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    private static String getTypeInternal(String str) {
        str.hashCode();
        switch (str) {
            case "double":
                return "D";
            case "int":
                return "I";
            case "byte":
                return "B";
            case "char":
                return "C";
            case "long":
                return ContentClassification.AD_CONTENT_CLASSIFICATION_J;
            case "boolean":
                return "Z";
            case "float":
                return "F";
            case "short":
                return ExifInterface.LATITUDE_SOUTH;
            default:
                return "L" + str + ";";
        }
    }

    public static Object intObject(int i) {
        return Integer.valueOf(i);
    }

    public static int intValue(Object obj) {
        if (obj == null) {
            return 0;
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        throw new ClassCastException(obj.getClass().getName() + " can not be converted to int");
    }

    public static Object longObject(long j) {
        return Long.valueOf(j);
    }

    public static long longValue(Object obj) {
        if (obj == null) {
            return 0L;
        }
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        throw new ClassCastException(obj.getClass().getName() + " can not be converted to long");
    }

    public static Object return2Type(Class<?> cls, Object obj) {
        return cls == Integer.class ? Integer.valueOf(intValue(obj)) : cls == Short.class ? Short.valueOf(shortValue(obj)) : cls == Byte.class ? Byte.valueOf(byteValue(obj)) : cls == Character.class ? Character.valueOf(charValue(obj)) : cls == Long.class ? Long.valueOf(longValue(obj)) : cls == Float.class ? Float.valueOf(floatValue(obj)) : cls == Double.class ? Double.valueOf(doubleValue(obj)) : cls == Boolean.class ? Boolean.valueOf(booleanValue(obj)) : obj;
    }

    public static Object shortObject(short s) {
        return Short.valueOf(s);
    }

    public static short shortValue(Object obj) {
        if (obj == null) {
            return (short) 0;
        }
        if (obj instanceof Number) {
            return ((Number) obj).shortValue();
        }
        throw new ClassCastException(obj.getClass().getName() + " can not be converted to short");
    }

    public static String stringValue(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        throw new ClassCastException(obj.getClass().getName() + " can not be converted to boolean");
    }

    public static Object voidObject() {
        return null;
    }

    public static Object voidValue(Object obj) {
        return obj;
    }
}
