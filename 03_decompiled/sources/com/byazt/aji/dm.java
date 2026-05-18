package com.byazt.aji;

import com.byazt.hv.mp;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dm {
    public static void st(NativeExpressView nativeExpressView) {
        if (nativeExpressView == null) {
            return;
        }
        mp jsObject = nativeExpressView.getJsObject();
        if (jsObject != null) {
            jsObject.ix("notifyAdClicked", (JSONObject) null);
        }
        com.byazt.qw.mi uGenV3Render = nativeExpressView.getUGenV3Render();
        if (uGenV3Render != null) {
            uGenV3Render.st("notifyAdClicked", (Map<String, String>) null);
        }
    }
}
