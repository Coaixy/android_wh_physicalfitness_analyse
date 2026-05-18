package com.byazt.xe;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.igexin.push.core.b;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 292, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static String ix(String str) throws IOException {
        return st(str, null);
    }

    public static com.byazt.ja.l l(String str) {
        try {
            JSONObject jSONObject = new JSONObject(ix(str));
            com.byazt.ja.l lVar = new com.byazt.ja.l();
            lVar.st(jSONObject.optString("url"));
            lVar.st(jSONObject.optJSONObject(TtmlNode.TAG_BODY));
            lVar.ix(jSONObject.optString("dump_file"));
            lVar.st(jSONObject.optBoolean("encrypt", false));
            return lVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void st(@NonNull File file, @NonNull String str, boolean z) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        file.getParentFile().mkdirs();
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file, z);
            try {
                fileOutputStream2.write(str.getBytes());
                fileOutputStream2.flush();
                re.st(fileOutputStream2);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                re.st(fileOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean st(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.delete();
    }

    public static boolean st(File file) {
        return file.exists() && file.delete();
    }

    public static String st(String str, String str2) throws IOException {
        BufferedReader bufferedReader = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
            while (true) {
                try {
                    String readLine = bufferedReader2.readLine();
                    if (readLine != null) {
                        sb.append(readLine);
                        if (str2 != null) {
                            sb.append(str2);
                        }
                    } else {
                        re.st(bufferedReader2);
                        return sb.toString();
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    re.st(bufferedReader);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String st(File file, String str, String str2, JSONObject jSONObject, boolean z) {
        return st(file, str, str2, jSONObject, null, z);
    }

    public static String st(File file, String str, String str2, JSONObject jSONObject, String str3, boolean z) {
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, str);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("url", str2);
            jSONObject2.put(TtmlNode.TAG_BODY, jSONObject);
            if (str3 == null) {
                str3 = "";
            }
            jSONObject2.put("dump_file", str3);
            jSONObject2.put("encrypt", z);
            st(file2, jSONObject2.toString(), false);
        } catch (IOException e) {
            com.byazt.hd.ax.st(e);
        } catch (JSONException e2) {
            com.byazt.hd.ax.st(e2);
        }
        return file2.getAbsolutePath();
    }

    public static void st(Context context, String str, String str2) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(System.currentTimeMillis());
            sb.append(PPSLabelView.Code);
            if (str == null) {
                str = b.m;
            }
            sb.append(str);
            sb.append(PPSLabelView.Code);
            if (str2 == null) {
                str2 = b.m;
            }
            sb.append(str2);
            sb.append("\n");
            st(dm.ix(context), sb.toString(), true);
        } catch (IOException e) {
            com.byazt.hd.ax.st(e);
        }
    }
}
