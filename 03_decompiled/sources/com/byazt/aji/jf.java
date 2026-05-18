package com.byazt.aji;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, 145})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class jf {
    public Map<String, st> st;

    public static jf l(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        jf jfVar = new jf();
        try {
            JSONObject jSONObject = new JSONObject(str);
            HashMap hashMap = new HashMap();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONArray optJSONArray = jSONObject.optJSONArray(next);
                if (optJSONArray != null && optJSONArray.length() == 2) {
                    hashMap.put(next, new st(optJSONArray.optInt(0), optJSONArray.optInt(1)));
                }
            }
            jfVar.st(hashMap);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        return jfVar;
    }

    public int ix(String str) {
        int st2 = st(false);
        Map<String, st> map = this.st;
        if (map != null && map.containsKey(str)) {
            st stVar = this.st.get(str);
            st2 = stVar != null ? st2 + stVar.ix() : st2 + 5000;
        }
        return st2 + 5000;
    }

    public void st(Map<String, st> map) {
        this.st = map;
    }

    @NonNull
    public String toString() {
        if (this.st == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, st> entry : this.st.entrySet()) {
            st value = entry.getValue();
            JSONArray jSONArray = new JSONArray();
            if (value != null) {
                jSONArray.put(value.st());
                jSONArray.put(value.ix());
                try {
                    jSONObject.put(entry.getKey(), jSONArray);
                } catch (JSONException e) {
                    com.byazt.hd.ax.st(e);
                }
            }
        }
        return jSONObject.toString();
    }

    public int st(String str) {
        int st2 = st(true);
        Map<String, st> map = this.st;
        if (map != null && map.containsKey(str)) {
            st stVar = this.st.get(str);
            st2 = stVar != null ? st2 + stVar.st() : st2 + 5000;
        }
        return st2 + 5000;
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, 221})
    public static class st {
        public int ix;
        public int st;

        public st(int i, int i2) {
            this.st = i;
            this.ix = i2;
        }

        public int ix() {
            return this.ix;
        }

        public int st() {
            return this.st;
        }

        public st() {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0078 A[Catch: JSONException -> 0x0051, NumberFormatException -> 0x0054, TryCatch #4 {NumberFormatException -> 0x0054, JSONException -> 0x0051, blocks: (B:23:0x0048, B:26:0x0059, B:29:0x006c, B:31:0x0078, B:32:0x0080, B:34:0x00a5, B:37:0x00ba, B:38:0x00c3, B:41:0x00ae), top: B:22:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a5 A[Catch: JSONException -> 0x0051, NumberFormatException -> 0x0054, TryCatch #4 {NumberFormatException -> 0x0054, JSONException -> 0x0051, blocks: (B:23:0x0048, B:26:0x0059, B:29:0x006c, B:31:0x0078, B:32:0x0080, B:34:0x00a5, B:37:0x00ba, B:38:0x00c3, B:41:0x00ae), top: B:22:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ba A[Catch: JSONException -> 0x0051, NumberFormatException -> 0x0054, TryCatch #4 {NumberFormatException -> 0x0054, JSONException -> 0x0051, blocks: (B:23:0x0048, B:26:0x0059, B:29:0x006c, B:31:0x0078, B:32:0x0080, B:34:0x00a5, B:37:0x00ba, B:38:0x00c3, B:41:0x00ae), top: B:22:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ae A[Catch: JSONException -> 0x0051, NumberFormatException -> 0x0054, TryCatch #4 {NumberFormatException -> 0x0054, JSONException -> 0x0051, blocks: (B:23:0x0048, B:26:0x0059, B:29:0x006c, B:31:0x0078, B:32:0x0080, B:34:0x00a5, B:37:0x00ba, B:38:0x00c3, B:41:0x00ae), top: B:22:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int st(boolean r10) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.aji.jf.st(boolean):int");
    }
}
