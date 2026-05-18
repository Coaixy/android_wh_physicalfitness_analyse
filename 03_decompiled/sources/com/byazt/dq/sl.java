package com.byazt.dq;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.regex.Pattern;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 225, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class sl implements lg {
    @Override // com.byazt.dq.lg
    public Object st(JSONObject jSONObject, Object[] objArr) {
        String obj;
        int intValue;
        if (objArr == null || objArr.length < 2) {
            return null;
        }
        String str = objArr[0];
        Object obj2 = objArr[1];
        Object obj3 = objArr.length >= 3 ? objArr[2] : null;
        if (!(obj2 instanceof String)) {
            return null;
        }
        String str2 = (String) obj2;
        if (str == null) {
            return null;
        }
        if (str instanceof String) {
            obj = str;
        } else {
            if (!(str instanceof Number)) {
                return null;
            }
            obj = str.toString();
        }
        String[] split = obj.split(Pattern.quote(str2), -1);
        if (obj3 == null) {
            return split;
        }
        if (!(obj3 instanceof Number) || (intValue = ((Number) obj3).intValue()) < 0 || intValue >= split.length) {
            return null;
        }
        return split[intValue];
    }
}
