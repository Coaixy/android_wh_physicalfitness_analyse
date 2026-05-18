package com.byazt.nf;

import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.hd.ax;
import com.byazt.hv.z;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 788, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class sl {
    public static Map<String, Field> st = new HashMap();

    public static ClassLoader dm(String str) {
        try {
            Function<SparseArray<Object>, Object> re = com.byazt.hv.dm.iy().re(4);
            if (re != null) {
                return (ClassLoader) re.apply(com.byazt.kz.k.st().st(4).st(ClassLoader.class).st(0, str).ix());
            }
            return null;
        } catch (Throwable th) {
            ax.ix("ZeusUtil", th);
            return null;
        }
    }

    public static boolean eb(String str) {
        Object apply;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Function<SparseArray<Object>, Object> re = com.byazt.hv.dm.iy().re(4);
            if (re != null && (apply = re.apply(com.byazt.kz.k.st().st(5).st(Boolean.class).st(0, str).ix())) != null) {
                return ((Boolean) apply).booleanValue();
            }
        } catch (Throwable th) {
            ax.ix("ZeusUtil", th);
        }
        return false;
    }

    public static int ix(String str) {
        return TextUtils.equals("com.byted.pangle", str) ? z.k : st(str, 101);
    }

    public static int k(String str) {
        return TextUtils.equals("com.byted.pangle", str) ? z.k : st(str, 102);
    }

    public static int l(String str) {
        if (TextUtils.equals("com.byted.pangle", str)) {
            return 7421;
        }
        return st(str, 103);
    }

    private static void lg(String str) {
        try {
            Class.forName("com.bytedance.pangle.Zeus").getDeclaredMethod("unInstallPlugin", String.class).invoke(null, str);
        } catch (Throwable unused) {
        }
    }

    public static boolean mi(String str) {
        Object apply;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Function<SparseArray<Object>, Object> re = com.byazt.hv.dm.iy().re(4);
            if (re != null && (apply = re.apply(com.byazt.kz.k.st().st(105).st(Boolean.class).st(0, str).ix())) != null) {
                return ((Boolean) apply).booleanValue();
            }
        } catch (Throwable th) {
            ax.ix("ZeusUtil", th);
        }
        return false;
    }

    public static JSONObject re(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Function<SparseArray<Object>, Object> re = com.byazt.hv.dm.iy().re(4);
            if (re != null) {
                Object apply = re.apply(com.byazt.kz.k.st().st(13).st(JSONObject.class).st(0, str).ix());
                if (apply instanceof JSONObject) {
                    return (JSONObject) apply;
                }
            }
        } catch (Throwable th) {
            ax.ix("ZeusUtil", th);
        }
        return null;
    }

    public static void st(String str) {
        try {
            if (z.k < 5500) {
                lg(str);
                return;
            }
            Function<SparseArray<Object>, Object> re = com.byazt.hv.dm.iy().re(4);
            if (re != null) {
                re.apply(com.byazt.kz.k.st().st(100).st(Void.class).st(0, str).ix());
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    public static int st(String str, int i) {
        Object apply;
        try {
            Function<SparseArray<Object>, Object> re = com.byazt.hv.dm.iy().re(4);
            if (re != null && (apply = re.apply(com.byazt.kz.k.st().st(i).st(Integer.class).st(0, str).ix())) != null) {
                return ((Integer) apply).intValue();
            }
        } catch (Throwable th) {
            ax.ix("ZeusUtil", th);
        }
        return 0;
    }

    public static void st() {
        try {
            Function<SparseArray<Object>, Object> re = com.byazt.hv.dm.iy().re(4);
            if (re != null) {
                re.apply(com.byazt.kz.k.st().st(109).st(Boolean.class).ix());
            }
        } catch (Throwable th) {
            ax.ix("ZeusUtil", th);
        }
    }
}
