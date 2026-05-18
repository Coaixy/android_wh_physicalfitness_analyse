package com.byazt.sl;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.pw.BaseConstants;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.openalliance.ad.constant.br;
import com.huawei.openalliance.ad.constant.x;
import java.util.Iterator;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends st {
    public final JSONObject k;

    public l(Context context, com.byazt.ytr.st stVar, String str, JSONObject jSONObject) {
        super(context, stVar, str);
        this.k = jSONObject;
    }

    private static void st(@NonNull Intent intent, JSONObject jSONObject, JSONObject jSONObject2) {
        Iterator<String> keys;
        if (jSONObject == null || jSONObject2 == null || jSONObject.length() != jSONObject2.length() || intent == null || (keys = jSONObject.keys()) == null) {
            return;
        }
        while (keys.hasNext()) {
            String next = keys.next();
            String optString = jSONObject2.optString(next);
            if (optString != null) {
                st(jSONObject, next, optString, intent);
            }
        }
    }

    @Override // com.byazt.sl.eb
    public Intent ix() {
        String optString = this.k.optString("action");
        String optString2 = this.k.optString(x.cy);
        int optInt = this.k.optInt(br.f.z, 1342210048);
        String optString3 = this.k.optString("path_extra_key");
        String optString4 = this.k.optString("path_data_key");
        JSONObject optJSONObject = this.k.optJSONObject(BaseConstants.EVENT_LABEL_EXTRA);
        JSONObject optJSONObject2 = this.k.optJSONObject("extra_type");
        if (TextUtils.isEmpty(optString)) {
            return null;
        }
        Intent intent = new Intent(optString);
        if (!TextUtils.isEmpty(optString2)) {
            intent.addCategory(optString2);
        }
        if (!TextUtils.isEmpty(optString4)) {
            try {
                intent.setData(Uri.parse(String.format(optString4, this.l)));
            } catch (Throwable unused) {
            }
        }
        intent.setFlags(optInt);
        if (!TextUtils.isEmpty(optString3)) {
            intent.putExtra(optString3, this.l);
        }
        st(intent, optJSONObject, optJSONObject2);
        return intent;
    }

    private static void st(JSONObject jSONObject, String str, String str2, Intent intent) {
        str2.hashCode();
        switch (str2) {
            case "double":
                intent.putExtra(str, jSONObject.optDouble(str));
                break;
            case "string":
                intent.putExtra(str, jSONObject.optString(str));
                break;
            case "int":
                intent.putExtra(str, jSONObject.optInt(str));
                break;
            case "long":
                intent.putExtra(str, jSONObject.optLong(str));
                break;
            case "boolean":
                intent.putExtra(str, jSONObject.optBoolean(str));
                break;
        }
    }
}
