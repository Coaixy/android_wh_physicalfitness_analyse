package com.byazt.hv;

import android.os.Bundle;
import android.util.SparseArray;
import androidx.annotation.Keep;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 26, MediaPlayer.MEDIA_PLAYER_OPTION_SUB_FIRST_LOAD_TIME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class AdSdkInitializerHolder implements com.byazt.ze.eb, Function {

    @Keep
    public static final String PACKAGE_NAME = "com.byted.pangle";
    public static volatile Object ix;
    public static volatile l st;

    @Keep
    public static Object getNewInstance(Bundle bundle) {
        com.byazt.ze.t tVar;
        if (st == null) {
            synchronized (AdSdkInitializerHolder.class) {
                try {
                    if (st == null) {
                        st = new l(bundle);
                        if (z.st.booleanValue() && (tVar = (com.byazt.ze.t) com.byazt.zx.l.st("m")) != null) {
                            ix = tVar.getDispatchAdSdkInitializer(bundle, st);
                        }
                    }
                } finally {
                }
            }
        }
        int i = bundle.getInt("api_sdk_version", 0);
        if (i == 0) {
            i = l();
            com.byazt.hd.ax.st("wzj,通过反射取apiSdkVersion值=".concat(String.valueOf(i)));
            if (i == 0) {
                return null;
            }
        }
        com.byazt.m.st.st().st(i);
        return i < 6803 ? ix != null ? new com.byazt.kdt.ix((Function) ix) : new com.byazt.kdt.st(st) : ix != null ? ix : st;
    }

    public static boolean ix() {
        if (st != null) {
            return st.st();
        }
        return false;
    }

    private static int l() {
        try {
            return TTAdSdk.class.getField("SDK_VERSION_CODE").getInt(null);
        } catch (Throwable th) {
            com.byazt.vl.ax.st().st("init", th);
            com.byazt.hd.ax.st(th);
            return 0;
        }
    }

    public static boolean st() {
        return ix != null;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        if (((Integer) sparseArray.get(0)).intValue() != 1) {
            return null;
        }
        return getInitialInstance((Bundle) sparseArray.get(1));
    }

    @Override // com.byazt.ze.eb
    public Object getInitialInstance(Bundle bundle) {
        return getNewInstance(bundle);
    }
}
