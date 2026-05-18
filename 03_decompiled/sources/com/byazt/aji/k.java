package com.byazt.aji;

import android.graphics.Color;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    private static String ix(String str, JSONObject jSONObject) {
        int st = com.byazt.brl.st.st(str);
        try {
            int optInt = jSONObject.optInt("gray_threshold", 20);
            int optInt2 = jSONObject.optInt("dark_gray_threshold", 30);
            int red = Color.red(st);
            int green = Color.green(st);
            int blue = Color.blue(st);
            int alpha = Color.alpha(st);
            if (alpha < 0) {
                alpha = 1;
            }
            return Math.max(red, Math.max(green, blue)) - Math.min(red, Math.min(green, blue)) < optInt ? st(alpha, 255 - red, 255 - green, 255 - blue) : st(alpha, optInt2, optInt2, optInt2);
        } catch (Exception unused) {
            return str;
        }
    }

    private static String k(String str, JSONObject jSONObject) {
        int st = com.byazt.brl.st.st(str);
        try {
            int optInt = jSONObject.optInt("black_bright_offset", 20);
            int red = Color.red(st);
            int green = Color.green(st);
            int blue = Color.blue(st);
            int alpha = Color.alpha(st);
            int max = Math.max(0, Math.min(100, optInt));
            return st(alpha, Math.min(255, red + ((255 - red) * (max / 100))), Math.min(255, green + ((255 - green) * (max / 100))), Math.min(255, blue + ((255 - blue) * (max / 100))));
        } catch (Exception unused) {
            return str;
        }
    }

    private static String l(String str, JSONObject jSONObject) {
        int st = com.byazt.brl.st.st(str);
        try {
            int optInt = jSONObject.optInt("gray_threshold", 20);
            int optInt2 = jSONObject.optInt("light_gray_threshold", 225);
            int red = Color.red(st);
            int green = Color.green(st);
            int blue = Color.blue(st);
            int alpha = Color.alpha(st);
            if (alpha < 0) {
                alpha = 1;
            }
            return Math.max(red, Math.max(green, blue)) - Math.min(red, Math.min(green, blue)) < optInt ? st(alpha, 255 - red, 255 - green, 255 - blue) : st(alpha, optInt2, optInt2, optInt2);
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void st(org.json.JSONObject r4, org.json.JSONObject r5) throws java.lang.Exception {
        /*
            if (r5 == 0) goto L7c
            java.lang.String r0 = "xAppInfo"
            org.json.JSONObject r0 = r5.optJSONObject(r0)
            if (r0 == 0) goto L7c
            java.lang.String r1 = "themeStatus"
            int r0 = r0.optInt(r1)
            r1 = 1
            if (r0 != r1) goto L7c
            java.lang.String r0 = "xSetting"
            org.json.JSONObject r2 = r5.optJSONObject(r0)
            if (r2 == 0) goto L36
            org.json.JSONObject r2 = r5.optJSONObject(r0)
            java.util.Objects.requireNonNull(r2)
            java.lang.String r3 = "dark_mode_config"
            org.json.JSONObject r2 = r2.optJSONObject(r3)
            if (r2 == 0) goto L36
            org.json.JSONObject r5 = r5.optJSONObject(r0)
            java.util.Objects.requireNonNull(r5)
            org.json.JSONObject r5 = r5.optJSONObject(r3)
            goto L37
        L36:
            r5 = 0
        L37:
            if (r5 != 0) goto L3e
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
        L3e:
            java.lang.String r0 = "backgroundColor"
            java.lang.String r2 = r4.optString(r0)
            int r2 = st(r2, r5)
            if (r2 == r1) goto L5a
            r3 = 2
            if (r2 == r3) goto L4e
            goto L65
        L4e:
            java.lang.String r2 = r4.optString(r0)
            java.lang.String r2 = ix(r2, r5)
            r4.put(r0, r2)
            goto L65
        L5a:
            java.lang.String r2 = r4.optString(r0)
            java.lang.String r2 = k(r2, r5)
            r4.put(r0, r2)
        L65:
            java.lang.String r0 = "textColor"
            java.lang.String r2 = r4.optString(r0)
            int r2 = st(r2, r5)
            if (r2 != r1) goto L7c
            java.lang.String r1 = r4.optString(r0)
            java.lang.String r5 = l(r1, r5)
            r4.put(r0, r5)
        L7c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.aji.k.st(org.json.JSONObject, org.json.JSONObject):void");
    }

    private static int st(String str, JSONObject jSONObject) {
        int optInt;
        int optInt2;
        int optInt3;
        try {
            optInt = jSONObject.optInt("luminance_upper", 90);
            optInt2 = jSONObject.optInt("luminance_lower", 40);
            optInt3 = jSONObject.optInt("gray_threshold", 20);
        } catch (Exception unused) {
        }
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        int st = com.byazt.brl.st.st(str);
        int red = Color.red(st);
        int green = Color.green(st);
        int blue = Color.blue(st);
        int max = Math.max(red, Math.max(green, blue));
        int min = Math.min(red, Math.min(green, blue));
        int i = (max + min) / 2;
        int i2 = max - min;
        if (i <= optInt || i2 >= optInt3) {
            return (i >= optInt2 || i2 >= optInt3) ? 0 : 1;
        }
        return 2;
    }

    private static String st(int i, int i2, int i3, int i4) {
        return String.format("#%02X%02X%02X%02X", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
    }
}
