package com.byazt.qh;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.byazt.hd.i;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.opos.acs.st.STManager;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Locale;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_VIDEO_FIRSTSEG_CONNECT_TIME, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {
    public static boolean st;

    private static float eb(Context context) {
        try {
            if (st) {
                context.getClassLoader().loadClass("android.util.DisplayMetrics").getDeclaredMethod("getDeviceDensity", null).setAccessible(true);
                return ((Integer) r1.invoke(r0, null)).intValue() / 160.0f;
            }
        } catch (Exception unused) {
        }
        return context.getResources().getDisplayMetrics().density;
    }

    public static int ix(Context context, float f) {
        if (context == null) {
            context = com.byazt.cb.st.st().l().getContext();
        }
        float eb = eb(context);
        if (eb <= 0.0f) {
            eb = 1.0f;
        }
        return (int) ((f / eb) + 0.5f);
    }

    public static String k(Context context) {
        String str;
        try {
            Locale locale = i.st(context).getConfiguration().getLocales().get(0);
            str = locale.getLanguage();
            try {
                if (locale.getCountry().equals(STManager.REGION_OF_TW)) {
                    str = "zhHant";
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            str = "";
        }
        return st(str);
    }

    public static float l(Context context, float f) {
        if (context == null) {
            context = com.byazt.cb.st.st().l().getContext();
        }
        return f * eb(context);
    }

    public static int st(float f, float f2, float f3, float f4) {
        return (((int) ((f * 255.0f) + 0.5f)) << 24) | (((int) ((f2 * 255.0f) + 0.5f)) << 16) | (((int) ((f3 * 255.0f) + 0.5f)) << 8) | ((int) ((f4 * 255.0f) + 0.5f));
    }

    public static float st(Context context, float f) {
        if (context == null) {
            context = com.byazt.cb.st.st().l().getContext();
        }
        return (f * eb(context)) + 0.5f;
    }

    public static int ix(Context context) {
        if (context == null) {
            context = com.byazt.cb.st.st().l().getContext();
        }
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    public static int l(Context context) {
        if (context == null) {
            context = com.byazt.cb.st.st().l().getContext();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static int st(Context context) {
        if (context == null) {
            context = com.byazt.cb.st.st().l().getContext();
        }
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    private static String st(String str) {
        str.hashCode();
        switch (str) {
            case "ar":
                return "aa";
            case "ja":
                return "japan";
            case "ko":
                return "korea";
            case "ms":
                return "my";
            case "zh":
                return "cn";
            default:
                return str;
        }
    }
}
