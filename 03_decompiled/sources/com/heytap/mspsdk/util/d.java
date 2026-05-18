package com.heytap.mspsdk.util;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class d {
    public static Object a(Class<?> cls) {
        if (Integer.class == cls || Integer.TYPE.isAssignableFrom(cls)) {
            return 0;
        }
        if (Character.class == cls || Character.TYPE.isAssignableFrom(cls)) {
            return '0';
        }
        if (Float.class == cls || Float.TYPE.isAssignableFrom(cls)) {
            return Float.valueOf(0.0f);
        }
        if (Double.class == cls || Double.TYPE.isAssignableFrom(cls)) {
            return Double.valueOf(0.0d);
        }
        if (Byte.class == cls || Byte.TYPE.isAssignableFrom(cls)) {
            return (byte) 0;
        }
        if (Boolean.class == cls || Boolean.TYPE.isAssignableFrom(cls)) {
            return Boolean.FALSE;
        }
        return null;
    }
}
