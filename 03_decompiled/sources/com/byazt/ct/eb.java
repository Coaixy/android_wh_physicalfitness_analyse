package com.byazt.ct;

import android.util.SparseArray;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPH_DNS_PARSE_TIMEOUT, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb {
    public static Function<SparseArray<Object>, Object> st;

    public static String ix() {
        Function<SparseArray<Object>, Object> function = st;
        if (function != null) {
            Object apply = function.apply(com.byazt.kz.k.st().st(10005).st(String.class).ix());
            if (apply instanceof String) {
                return apply.toString();
            }
        }
        return null;
    }

    public static String l() {
        Function<SparseArray<Object>, Object> function = st;
        if (function != null) {
            Object apply = function.apply(com.byazt.kz.k.st().st(10006).st(String.class).ix());
            if (apply instanceof String) {
                return apply.toString();
            }
        }
        return null;
    }

    public static void st(Function<SparseArray<Object>, Object> function) {
        st = function;
    }

    public static String st() {
        Function<SparseArray<Object>, Object> function = st;
        if (function != null) {
            Object apply = function.apply(com.byazt.kz.k.st().st(10004).st(String.class).ix());
            if (apply instanceof String) {
                return apply.toString();
            }
        }
        return null;
    }
}
