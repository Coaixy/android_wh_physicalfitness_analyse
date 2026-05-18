package com.byazt.ft;

import android.text.TextUtils;
import com.alibaba.idst.nui.FileUtil;
import com.byazt.hd.ax;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 971, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public JSONObject ix;
    public HashMap<String, Object> st = new HashMap<>();

    public l(JSONObject jSONObject) {
        this.ix = jSONObject;
    }

    public boolean ix(String str) {
        return this.st.containsKey(str);
    }

    public Object st(String str) {
        if (this.st.containsKey(str)) {
            return this.st.get(str);
        }
        return null;
    }

    public void st() {
        Iterator<String> keys = this.ix.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object opt = this.ix.opt(next);
            int i = 0;
            if (TextUtils.equals("image", next)) {
                if (opt instanceof JSONArray) {
                    while (true) {
                        JSONArray jSONArray = (JSONArray) opt;
                        if (i < jSONArray.length()) {
                            JSONObject optJSONObject = jSONArray.optJSONObject(i);
                            if (optJSONObject != null) {
                                Iterator<String> keys2 = optJSONObject.keys();
                                while (keys2.hasNext()) {
                                    String next2 = keys2.next();
                                    Object opt2 = optJSONObject.opt(next2);
                                    this.st.put(next + FileUtil.FILE_EXTENSION_SEPARATOR + i + FileUtil.FILE_EXTENSION_SEPARATOR + next2, opt2);
                                }
                            }
                            i++;
                        }
                    }
                }
            } else if (TextUtils.equals("dynamic_creative", next)) {
                if (opt instanceof String) {
                    try {
                        JSONObject jSONObject = new JSONObject((String) opt);
                        Iterator<String> keys3 = jSONObject.keys();
                        while (keys3.hasNext()) {
                            String next3 = keys3.next();
                            Object opt3 = jSONObject.opt(next3);
                            if ((opt3 instanceof JSONArray) && !TextUtils.equals(next3, "short_phrase") && !TextUtils.equals(next3, "long_phrase")) {
                                for (int i2 = 0; i2 < ((JSONArray) opt3).length(); i2++) {
                                    this.st.put(next + FileUtil.FILE_EXTENSION_SEPARATOR + next3 + FileUtil.FILE_EXTENSION_SEPARATOR + i2, ((JSONArray) opt3).opt(i2));
                                }
                            } else if ((opt3 instanceof JSONObject) && TextUtils.equals(next3, "coupon")) {
                                Iterator<String> keys4 = ((JSONObject) opt3).keys();
                                while (keys4.hasNext()) {
                                    String next4 = keys4.next();
                                    Object opt4 = ((JSONObject) opt3).opt(next4);
                                    this.st.put(next + FileUtil.FILE_EXTENSION_SEPARATOR + next3 + FileUtil.FILE_EXTENSION_SEPARATOR + next4, opt4);
                                }
                            } else if ((opt3 instanceof JSONObject) && TextUtils.equals(next3, "live_room_data")) {
                                st(next, next3, opt3);
                            } else {
                                this.st.put(next + FileUtil.FILE_EXTENSION_SEPARATOR + next3, opt3);
                            }
                        }
                    } catch (JSONException e) {
                        ax.st(e);
                    }
                }
            } else if (!(opt instanceof JSONObject)) {
                this.st.put(next, opt);
                if (opt instanceof String) {
                    this.st.put(next, opt);
                }
            } else if (opt != null) {
                JSONObject jSONObject2 = (JSONObject) opt;
                Iterator<String> keys5 = jSONObject2.keys();
                while (keys5.hasNext()) {
                    String next5 = keys5.next();
                    Object opt5 = jSONObject2.opt(next5);
                    this.st.put(next + FileUtil.FILE_EXTENSION_SEPARATOR + next5, opt5);
                }
            }
        }
    }

    private void st(String str, String str2, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object opt = jSONObject.opt(next);
            if ((opt instanceof JSONArray) && TextUtils.equals(next, "product_infos")) {
                int i = 0;
                while (true) {
                    JSONArray jSONArray = (JSONArray) opt;
                    if (i < jSONArray.length()) {
                        JSONObject optJSONObject = jSONArray.optJSONObject(i);
                        Iterator<String> keys2 = optJSONObject.keys();
                        while (keys2.hasNext()) {
                            String next2 = keys2.next();
                            Object opt2 = optJSONObject.opt(next2);
                            this.st.put(str + FileUtil.FILE_EXTENSION_SEPARATOR + str2 + FileUtil.FILE_EXTENSION_SEPARATOR + next + FileUtil.FILE_EXTENSION_SEPARATOR + i + FileUtil.FILE_EXTENSION_SEPARATOR + next2, opt2);
                        }
                        i++;
                    }
                }
            } else {
                this.st.put(str + FileUtil.FILE_EXTENSION_SEPARATOR + str2 + FileUtil.FILE_EXTENSION_SEPARATOR + next, opt);
            }
        }
    }
}
