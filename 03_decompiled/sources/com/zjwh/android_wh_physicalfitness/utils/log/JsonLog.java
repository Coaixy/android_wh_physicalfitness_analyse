package com.zjwh.android_wh_physicalfitness.utils.log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class JsonLog extends BaseLog {
    public static void printJson(String tag, String msg, String headString) {
        try {
            if (msg.startsWith("{")) {
                msg = new JSONObject(msg).toString(4);
            } else if (msg.startsWith("[")) {
                msg = new JSONArray(msg).toString(4);
            }
        } catch (JSONException unused) {
        }
        BaseLog.printLine(tag, true);
        StringBuilder sb = new StringBuilder();
        sb.append(headString);
        String str = Constant.LINE_SEPARATOR;
        sb.append(str);
        sb.append(msg);
        for (String str2 : sb.toString().split(str)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("║ ");
            sb2.append(str2);
        }
        BaseLog.printLine(tag, false);
    }
}
