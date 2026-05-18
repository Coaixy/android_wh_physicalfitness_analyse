package com.byazt.gk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1488, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re extends l {
    public final Context eb;

    public re(Context context) {
        super(false, false);
        this.eb = context;
    }

    public static String ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new String(Base64.decode(str.getBytes("UTF-8"), 0));
        } catch (UnsupportedEncodingException e) {
            com.byazt.hd.ax.st(e);
            return str;
        }
    }

    @Override // com.byazt.gk.l
    public boolean st(JSONObject jSONObject) throws JSONException {
        SharedPreferences ix = com.byazt.nt.ix.ix(this.eb, "snssdk_openudid", 0);
        String ix2 = ix(ix.getString("custom_a", null));
        if (TextUtils.isEmpty(ix2)) {
            ix2 = ix.getString("clientudid", null);
        }
        if (!lg.st(ix2)) {
            try {
                ix2 = UUID.randomUUID().toString();
                ix2 = st("clientudid.dat", ix2);
            } catch (Exception unused) {
            }
            String st = st(ix2);
            SharedPreferences.Editor edit = ix.edit();
            edit.putString("custom_a", st);
            edit.apply();
        }
        jSONObject.put("clientudid", ix2);
        return true;
    }

    public static String st(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return Base64.encodeToString(str.getBytes("UTF-8"), 0);
        } catch (UnsupportedEncodingException e) {
            com.byazt.hd.ax.st(e);
            return str;
        }
    }
}
