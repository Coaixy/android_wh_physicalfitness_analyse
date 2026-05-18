package com.byazt.iv;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

@com.byazt.od.st(st = {0, 1, 111, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class gi {
    public static Method ix;
    public static Method l;
    public static Method st;

    static {
        try {
            st = Class.class.getDeclaredMethod("forName", String.class);
            ix = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            l = Class.class.getDeclaredMethod("getDeclaredField", String.class);
        } catch (NoSuchMethodException | NullPointerException unused) {
        }
    }

    public static Object st(Object obj, String str, String str2, Object obj2) {
        try {
            Field st2 = st(str, str2);
            if (st2 == null) {
                return obj2;
            }
            st2.setAccessible(true);
            return st2.get(obj);
        } catch (IllegalAccessException unused) {
            return obj2;
        }
    }

    public static Field st(String str, String str2) {
        if (!st()) {
            return null;
        }
        try {
            Field field = (Field) l.invoke((Class) st.invoke(null, str), str2);
            try {
                field.setAccessible(true);
            } catch (Throwable unused) {
            }
            return field;
        } catch (Throwable unused2) {
            return null;
        }
    }

    private static boolean st() {
        return (st == null || ix == null || l == null) ? false : true;
    }
}
