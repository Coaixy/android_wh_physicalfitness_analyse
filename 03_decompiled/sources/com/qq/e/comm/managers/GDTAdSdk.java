package com.qq.e.comm.managers;

import android.content.Context;
import com.qq.e.comm.util.GDTLogger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class GDTAdSdk {

    public interface OnStartListener {
        void onStartFailed(Exception exc);

        void onStartSuccess();
    }

    public static IGDTAdManager getGDTAdManger() {
        return a.b();
    }

    @Deprecated
    public static void init(Context context, String str) {
        GDTLogger.w("该方法已被废弃，请尽快切换初始化接口为GDTAdSdk#initWithoutStart、GDTAdSdk#start，详见接入文档或咨询技术支持。");
        a.b().b(context, str, true);
    }

    public static void initWithoutStart(Context context, String str) {
        a.b().b(context, str, false);
    }

    public static void start(OnStartListener onStartListener) {
        a.b().a(onStartListener);
    }
}
