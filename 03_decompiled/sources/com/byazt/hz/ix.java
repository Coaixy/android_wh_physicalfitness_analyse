package com.byazt.hz;

import java.net.URLDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 715, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static JSONObject st(String str) {
        String decode;
        int indexOf;
        JSONObject jSONObject = new JSONObject();
        try {
            decode = URLDecoder.decode(str, "UTF-8");
            indexOf = decode.indexOf(63);
        } catch (Throwable unused) {
        }
        if (indexOf == -1) {
            return jSONObject;
        }
        Matcher matcher = Pattern.compile("([^&=]+)=((?:\\$\\{[^}]+\\})|[^&]+)").matcher(decode.substring(indexOf + 1));
        while (matcher.find()) {
            jSONObject.put(matcher.group(1), matcher.group(2));
        }
        return jSONObject;
    }
}
