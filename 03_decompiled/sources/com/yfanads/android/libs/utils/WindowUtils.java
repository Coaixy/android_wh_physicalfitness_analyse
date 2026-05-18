package com.yfanads.android.libs.utils;

import android.app.Activity;
import android.view.View;
import java.lang.reflect.Field;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class WindowUtils {
    public static View getAboveDecorView(Activity activity) {
        int i;
        try {
            Class<?> cls = Class.forName("android.view.WindowManagerGlobal");
            Field declaredField = cls.getDeclaredField("mViews");
            declaredField.setAccessible(true);
            cls.getDeclaredField("mRoots").setAccessible(true);
            cls.getDeclaredField("mParams").setAccessible(true);
            Object obj = declaredField.get(cls.getMethod("getInstance", null).invoke(null, null));
            if (obj instanceof List) {
                int indexOf = ((List) obj).indexOf(activity.getWindow().getDecorView());
                if (indexOf > 0 && ((List) obj).size() > (i = indexOf + 1)) {
                    return (View) ((List) obj).get(i);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
