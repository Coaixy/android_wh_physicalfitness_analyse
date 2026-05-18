package com.tianmu.biz.bean;

import android.content.Context;
import com.tianmu.TianmuSDK;
import com.tianmu.biz.utils.j0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class VideoAutoPlayType {
    public static int AUTO_PLAY = 1;
    public static int DEFAULT_PLAY = 0;
    public static int NO_AUTO_PLAY = -1;

    public static boolean isNativeAutoPlayVideo() {
        Context context = TianmuSDK.getInstance().getContext();
        if (context != null) {
            String a2 = j0.a(context);
            a2.hashCode();
            switch (a2) {
                case "unknown":
                case "4g":
                case "5g":
                case "wifi":
                    return true;
            }
        }
        return false;
    }
}
