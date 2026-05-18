package com.bytedance.sdk.openadsdk.mediation.bridge.init;

import android.util.SparseArray;
import com.byazt.ip.re;
import com.byazt.od.st;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.function.Function;

@st(st = {0, 86, 87, 88, 89, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_START_INDEX, 90, 691})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class AdnManagerConfig {
    private static volatile Function<SparseArray<Object>, Object> dm;
    private static volatile Function<SparseArray<Object>, Object> eb;
    private static volatile Function<SparseArray<Object>, Object> ix;
    private static volatile Function<SparseArray<Object>, Object> k;
    private static volatile Function<SparseArray<Object>, Object> l;
    private static volatile Function<SparseArray<Object>, Object> mi;
    private static volatile Function<SparseArray<Object>, Object> re;
    private static volatile Function<SparseArray<Object>, Object> st;

    public static Function<SparseArray<Object>, Object> getAdapterManager(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
        }
        return null;
    }

    public static boolean initAdnManager(String str, String str2) {
        return st(str, str2);
    }

    private static boolean st(String str, String str2) {
        char c;
        if (str2 == null) {
            return false;
        }
        try {
            Object newInstance = Class.forName(str).newInstance();
            if (newInstance instanceof Function) {
                SparseArray sparseArray = new SparseArray();
                sparseArray.put(-99999987, 9000);
                sparseArray.put(-99999985, Object.class);
                Object apply = ((Function) newInstance).apply(sparseArray);
                if (apply instanceof Function) {
                    Function<SparseArray<Object>, Object> function = (Function) apply;
                    switch (str2.hashCode()) {
                        case -902468465:
                            if (str2.equals(MediationConstant.ADN_SIGMOB)) {
                                c = 5;
                                break;
                            }
                            c = 65535;
                            break;
                        case -759499589:
                            if (str2.equals("xiaomi")) {
                                c = 7;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3432:
                            if (str2.equals(MediationConstant.ADN_KS)) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case 102199:
                            if (str2.equals(MediationConstant.ADN_GDT)) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case 92668925:
                            if (str2.equals(MediationConstant.ADN_ADMOB)) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        case 93498907:
                            if (str2.equals("baidu")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case 111433589:
                            if (str2.equals(MediationConstant.ADN_UNITY)) {
                                c = 6;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1126045977:
                            if (str2.equals(MediationConstant.ADN_MINTEGRAL)) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
                    switch (c) {
                        case 0:
                            k = function;
                            return true;
                        case 1:
                            l = function;
                            return true;
                        case 2:
                            ix = function;
                            return true;
                        case 3:
                            eb = function;
                            return true;
                        case 4:
                            st = function;
                            return true;
                        case 5:
                            re = function;
                            return true;
                        case 6:
                            mi = function;
                            return true;
                        case 7:
                            dm = function;
                            return true;
                        default:
                            return true;
                    }
                }
            }
        } catch (Throwable th) {
            re.st(th);
        }
        return false;
    }
}
