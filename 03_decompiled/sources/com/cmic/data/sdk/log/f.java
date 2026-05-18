package com.cmic.data.sdk.log;

import com.gtups.sdk.core.ErrorCode;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class f {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x01af -> B:21:0x01b6). Please report as a decompilation issue!!! */
    public static String a(String str, String str2, String str3) {
        HttpsURLConnection httpsURLConnection;
        String str4 = "UTF-8";
        o.b("TYRZDataAgent", "traceId :" + str2);
        o.b("TYRZDataAgent", "run into httppost :" + str + "   ,data" + str3);
        HttpsURLConnection httpsURLConnection2 = null;
        httpsURLConnection2 = null;
        httpsURLConnection2 = null;
        httpsURLConnection2 = null;
        try {
            try {
                try {
                    o.b("HttpUtilRun", "post start");
                    httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e) {
                e = e;
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            o.b("HttpUtilRun", e3.toString());
            httpsURLConnection2 = httpsURLConnection2;
        }
        try {
            httpsURLConnection.setReadTimeout(10000);
            httpsURLConnection.setConnectTimeout(10000);
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.setDoInput(true);
            httpsURLConnection.setUseCaches(false);
            httpsURLConnection.setRequestMethod("POST");
            byte[] bytes = str3.getBytes("UTF-8");
            httpsURLConnection.setRequestProperty("Content-length", "" + bytes.length);
            httpsURLConnection.setRequestProperty("Content-Type", "application/json");
            httpsURLConnection.setRequestProperty("Charset", "UTF-8");
            httpsURLConnection.addRequestProperty("interfaceVersion", "2.0");
            httpsURLConnection.addRequestProperty("appId", k.a());
            httpsURLConnection.addRequestProperty("traceId", str2);
            httpsURLConnection.addRequestProperty("timestamp", l.c());
            httpsURLConnection.setRequestProperty("protocolVersion", "1.0");
            OutputStream outputStream = httpsURLConnection.getOutputStream();
            outputStream.write(bytes, 0, bytes.length);
            outputStream.flush();
            outputStream.close();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()));
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                stringBuffer.append(new String(readLine.getBytes(), com.igexin.push.g.s.b));
            }
            str4 = stringBuffer.toString();
            JSONObject jSONObject = new JSONObject(str4);
            if (jSONObject.has("configlist")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("configlist");
                TYRZDataAgent.c.b("postsyslogURL", jSONObject2.optString("postsyslogURL", ""));
                TYRZDataAgent.c.b("posteventlogURL", jSONObject2.optString("posteventlogURL", ""));
            }
            bufferedReader.close();
            httpsURLConnection.disconnect();
            if (200 == httpsURLConnection.getResponseCode()) {
                String optString = jSONObject.optString("resultcode", "2");
                jSONObject.remove("resultcode");
                jSONObject.put(ErrorCode.RESULT_CODE, optString);
                str4 = jSONObject.toString();
                o.b("TYRZDataAgent", "send success");
            }
            try {
                httpsURLConnection.getInputStream().close();
            } catch (Exception e4) {
                o.b("HttpUtilRun", e4.toString());
            }
            httpsURLConnection.disconnect();
            httpsURLConnection2 = jSONObject;
        } catch (IOException e5) {
            e = e5;
            httpsURLConnection2 = httpsURLConnection;
            o.b("HttpUtilRun", e.toString());
            str4 = g.a("200025", e.getMessage(), str2).toString();
            if (httpsURLConnection2 != null) {
                try {
                    httpsURLConnection2.getInputStream().close();
                } catch (Exception e6) {
                    o.b("HttpUtilRun", e6.toString());
                }
                httpsURLConnection2.disconnect();
                httpsURLConnection2 = httpsURLConnection2;
            }
            o.b("HttpUtilRun", "run out http post : result:" + str4);
            return str4;
        } catch (Exception e7) {
            e = e7;
            httpsURLConnection2 = httpsURLConnection;
            o.b("HttpUtilRun", e.toString());
            str4 = g.a("200025", e.getMessage(), str2).toString();
            if (httpsURLConnection2 != null) {
                try {
                    httpsURLConnection2.getInputStream().close();
                } catch (Exception e8) {
                    o.b("HttpUtilRun", e8.toString());
                }
                httpsURLConnection2.disconnect();
                httpsURLConnection2 = httpsURLConnection2;
            }
            o.b("HttpUtilRun", "run out http post : result:" + str4);
            return str4;
        } catch (Throwable th2) {
            th = th2;
            httpsURLConnection2 = httpsURLConnection;
            if (httpsURLConnection2 != null) {
                try {
                    httpsURLConnection2.getInputStream().close();
                } catch (Exception e9) {
                    o.b("HttpUtilRun", e9.toString());
                }
                try {
                    httpsURLConnection2.disconnect();
                } catch (Exception e10) {
                    o.b("HttpUtilRun", e10.toString());
                }
            }
            throw th;
        }
        o.b("HttpUtilRun", "run out http post : result:" + str4);
        return str4;
    }
}
