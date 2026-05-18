package com.byazt.sl;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.framework.common.ContainerUtils;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class t extends st {
    public t(Context context, com.byazt.ytr.st stVar, String str) {
        super(context, stVar, str);
    }

    public static String st(Map<String, String> map) {
        if (map == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            stringBuffer.append(entry.getKey());
            stringBuffer.append(ContainerUtils.KEY_VALUE_DELIMITER);
            stringBuffer.append(URLEncoder.encode(entry.getValue()));
            stringBuffer.append("&");
        }
        String stringBuffer2 = stringBuffer.toString();
        return stringBuffer2.endsWith("&") ? stringBuffer2.substring(0, stringBuffer2.length() - 1) : stringBuffer2;
    }

    @Override // com.byazt.sl.eb
    public Intent ix() {
        String l = this.ix.l("s");
        String st = com.byazt.ho.l.st(this.ix.l("bb"), l);
        if (!TextUtils.isEmpty(st) && st.split(",").length == 2) {
            String st2 = com.byazt.ho.l.st(this.ix.l("bc"), l);
            if (!TextUtils.isEmpty(st2) && st2.split(",").length == 2) {
                String[] split = st.split(",");
                String[] split2 = st2.split(",");
                String st3 = com.byazt.ho.l.st(this.ix.l("bd"), l);
                String st4 = com.byazt.ho.l.st(this.ix.l("be"), l);
                String st5 = com.byazt.ho.l.st(this.ix.l("bf"), l);
                HashMap hashMap = new HashMap();
                hashMap.put(split[0], split[1]);
                hashMap.put(split2[0], split2[1]);
                hashMap.put(st3, this.l);
                Intent intent = new Intent();
                intent.setAction(st5);
                intent.setData(Uri.parse(st4 + st(hashMap)));
                intent.addFlags(268468224);
                return intent;
            }
        }
        return null;
    }
}
