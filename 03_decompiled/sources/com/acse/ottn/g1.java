package com.acse.ottn;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.parser.Feature;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.regex.Pattern;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.Okio;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Converter;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class g1<T> implements Converter<ResponseBody, T> {

    /* renamed from: a, reason: collision with root package name */
    public final Type f1986a;

    public g1(Type type) {
        this.f1986a = type;
    }

    public static String b(String str) {
        StringBuilder sb;
        String str2;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (Integer.toHexString(charAt).length() == 1) {
                sb = new StringBuilder();
                str2 = "u0";
            } else {
                sb = new StringBuilder();
                str2 = "u";
            }
            sb.append(str2);
            sb.append(Integer.toHexString(charAt));
            stringBuffer.append(sb.toString());
        }
        return Pattern.compile("u02").matcher(stringBuffer).replaceAll("");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean] */
    @Override // retrofit2.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public T convert(ResponseBody responseBody) throws IOException {
        String a2;
        int i;
        BufferedSource buffer = Okio.buffer(responseBody.getBodySource());
        String readUtf8 = buffer.readUtf8();
        buffer.close();
        T t = (T) null;
        try {
            JSONObject jSONObject = new JSONObject(readUtf8);
            try {
                jSONObject.getInt(com.kuaishou.weapon.p0.t.k);
                t = (T) JSON.parseObject(readUtf8, this.f1986a, new Feature[0]);
                return t;
            } catch (Exception unused) {
                boolean z = true;
                if (jSONObject.getInt("heart_beat") != 1) {
                    z = false;
                }
                a2 = l0.a(z);
                i = t;
                if (TextUtils.isEmpty(a2)) {
                    return (T) JSON.parseObject(readUtf8, this.f1986a, new Feature[i]);
                }
                h2.a(q3.e, "samon responese data = " + a(b(g.a().a(readUtf8, a2))));
                return (T) JSON.parseObject(a(b(g.a().a(readUtf8, a2))), this.f1986a, new Feature[i]);
            }
        } catch (JSONException unused2) {
            a2 = l0.a((boolean) t);
            i = t;
        }
    }

    public static String a(String str) {
        if (!str.contains("u")) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer();
        String[] split = str.split("u");
        for (int i = 1; i < split.length; i++) {
            stringBuffer.append((char) Integer.parseInt(split[i], 16));
        }
        return stringBuffer.toString();
    }
}
