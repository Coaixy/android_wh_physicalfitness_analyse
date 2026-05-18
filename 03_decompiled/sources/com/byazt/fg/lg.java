package com.byazt.fg;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.jw.DynamicBaseWidget;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.cdo.oaps.ad.wrapper.BaseWrapper;
import com.tencent.connect.common.Constants;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_OUTLET_DROPCOUNT_ONCE, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class lg {
    public static mi st(Context context, DynamicBaseWidget dynamicBaseWidget, com.byazt.ft.mi miVar, com.byazt.ft.m mVar, com.byazt.ty.t tVar) {
        String tp;
        String gi;
        mi axVar;
        m mVar2;
        String str = null;
        if (context == null || dynamicBaseWidget == null || miVar == null) {
            return null;
        }
        tp = miVar.tp();
        gi = tVar.gi();
        tp.hashCode();
        switch (tp) {
            case "0":
                return new eb(context, dynamicBaseWidget, miVar);
            case "1":
                return new l(context, dynamicBaseWidget, miVar);
            case "2":
                return new ix(context, dynamicBaseWidget, miVar);
            case "5":
                return miVar.gu() == 1 ? new iy(context, dynamicBaseWidget, miVar, miVar.au()) : new e(context, dynamicBaseWidget, miVar);
            case "6":
            case "11":
                return new t(context, dynamicBaseWidget, miVar);
            case "7":
            case "14":
                return new v(context, dynamicBaseWidget, miVar);
            case "8":
                return new sl(context, dynamicBaseWidget, miVar);
            case "9":
            case "16":
                axVar = new ax(context, dynamicBaseWidget, miVar, tp, mVar, tVar.lg(), tVar.z());
                return axVar;
            case "10":
                return new k(context, dynamicBaseWidget, miVar);
            case "12":
                return new e(context, dynamicBaseWidget, miVar);
            case "13":
                return new iy(context, dynamicBaseWidget, miVar);
            case "17":
            case "18":
                axVar = new q(context, dynamicBaseWidget, miVar, tp, mVar, tVar.lg(), tVar.z());
                return axVar;
            case "20":
                if (com.byazt.xf.k.st()) {
                    mVar2 = new m(context, dynamicBaseWidget, miVar, gi + "static/lotties/glass-swipe/glass-swipe.json", BaseWrapper.ENTER_ID_SYSTEM_HELPER);
                } else {
                    if (!TextUtils.isEmpty(gi)) {
                        str = gi + "brush_mask.json";
                    }
                    mVar2 = new m(context, dynamicBaseWidget, miVar, str, BaseWrapper.ENTER_ID_SYSTEM_HELPER);
                }
                return mVar2;
            case "22":
                if (!com.byazt.xf.k.st()) {
                    return new f(context, dynamicBaseWidget, miVar);
                }
                mVar2 = new m(context, dynamicBaseWidget, miVar, gi + "static/lotties/202327swiper-up-star/index.json", "22");
                return mVar2;
            case "23":
                if (!com.byazt.xf.k.st()) {
                    return null;
                }
                mVar2 = new m(context, dynamicBaseWidget, miVar, gi + "static/lotties/202327swiper-up-star/click.json", "23");
                return mVar2;
            case "24":
                if (com.byazt.xf.k.st()) {
                    return new st(context, dynamicBaseWidget, miVar);
                }
                if (!TextUtils.isEmpty(gi)) {
                    str = gi + "swiper_up_star.json";
                }
                mVar2 = new m(context, dynamicBaseWidget, miVar, str, Constants.VIA_REPORT_TYPE_CHAT_AIO);
                return mVar2;
            case "25":
                if (!com.byazt.xf.k.st()) {
                    return null;
                }
                mVar2 = new m(context, dynamicBaseWidget, miVar, gi + "static/lotties/gesture-slide.json", Constants.VIA_REPORT_TYPE_CHAT_AUDIO);
                return mVar2;
            case "29":
                return new re(context, dynamicBaseWidget, miVar, mVar, tVar.lg(), tVar.z());
            default:
                return null;
        }
    }
}
