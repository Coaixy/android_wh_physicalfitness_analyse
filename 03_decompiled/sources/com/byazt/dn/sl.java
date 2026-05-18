package com.byazt.dn;

import android.net.Uri;
import android.text.TextUtils;
import com.byazt.dn.re;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Set;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_PREFER_NEAREST_SAMPLE, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class sl {
    public static re.st st(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        re.st stVar = new re.st();
        String st = com.byazt.zt.ix.st(str, jSONObject);
        if (st.contains("#")) {
            st = st.replace("#", "%23");
        }
        Uri parse = Uri.parse(st);
        if (parse == null) {
            return null;
        }
        stVar.l(st);
        if (!TextUtils.isEmpty(parse.getScheme())) {
            stVar.st(parse.getScheme());
        }
        String authority = parse.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            authority = parse.getPath();
        }
        stVar.ix(authority);
        stVar.k(stVar.st() + "://" + stVar.ix());
        HashMap hashMap = new HashMap();
        Set<String> queryParameterNames = parse.getQueryParameterNames();
        if (queryParameterNames != null && queryParameterNames.size() > 0) {
            for (String str2 : queryParameterNames) {
                hashMap.put(str2, com.byazt.zt.ix.st(parse.getQueryParameter(str2), jSONObject));
            }
        }
        stVar.st(hashMap);
        return stVar;
    }
}
