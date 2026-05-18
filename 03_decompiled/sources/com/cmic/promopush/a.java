package com.cmic.promopush;

import android.content.Context;
import android.text.TextUtils;
import com.cmic.tyrz_android_common.utils.m;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class a {

    /* renamed from: com.cmic.promopush.a$a, reason: collision with other inner class name */
    public static class C0363a {

        /* renamed from: a, reason: collision with root package name */
        private static final a f4011a = new a();
    }

    public String a(Context context, String str) {
        return a(context) + File.separator + com.cmic.tyrz_android_common.utils.e.a(str);
    }

    public boolean b() {
        String a2 = m.a("promo_push_content_file_V20230823").a("key_promo_content", HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
        return (TextUtils.isEmpty(a2) || HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(a2)) ? false : true;
    }

    private String a(Context context) {
        String str = context.getExternalFilesDir(null).getPath() + File.separator + "adImage";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str;
    }

    public List<com.cmic.promopush.bean.b> a(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String optString = jSONObject.optString("contactId", "");
                ArrayList arrayList2 = new ArrayList();
                JSONArray optJSONArray = jSONObject.optJSONArray("actsList");
                if (optJSONArray != null) {
                    for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                        com.cmic.promopush.bean.c cVar = new com.cmic.promopush.bean.c((JSONObject) optJSONArray.opt(i2));
                        if (!cVar.l()) {
                            arrayList2.add(cVar);
                        }
                    }
                    if (arrayList2.size() > 0) {
                        arrayList.add(new com.cmic.promopush.bean.b(optString, arrayList2, jSONObject.toString()));
                    }
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public static a a() {
        return C0363a.f4011a;
    }
}
