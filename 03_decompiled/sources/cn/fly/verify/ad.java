package cn.fly.verify;

import android.net.Network;
import com.zjwh.android_wh_physicalfitness.statistics.TrackingModelId;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class ad {
    public String a(Network network, String str, Map<String, String> map, String str2) throws Throwable {
        HttpURLConnection httpURLConnection;
        URL url = new URL(str);
        if (str.startsWith("https")) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) (network != null ? network.openConnection(url) : url.openConnection());
            httpsURLConnection.setHostnameVerifier(new HostnameVerifier() { // from class: cn.fly.verify.ad.1
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String str3, SSLSession sSLSession) {
                    return true;
                }
            });
            httpURLConnection = httpsURLConnection;
        } else {
            httpURLConnection = (HttpURLConnection) (network != null ? network.openConnection(url) : url.openConnection());
        }
        httpURLConnection.setConnectTimeout(5000);
        httpURLConnection.setReadTimeout(5000);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("Accept", "application/json");
        httpURLConnection.setRequestProperty("Charset", com.igexin.push.g.s.b);
        httpURLConnection.setRequestProperty("Host", url.getHost());
        if (map != null && map.size() > 0) {
            for (String str3 : map.keySet()) {
                map.get(str3);
                httpURLConnection.setRequestProperty(str3, map.get(str3));
            }
        }
        httpURLConnection.connect();
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream());
        outputStreamWriter.write(str2);
        outputStreamWriter.flush();
        outputStreamWriter.close();
        if (httpURLConnection.getResponseCode() == 200 || httpURLConnection.getResponseCode() == 302) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
            httpURLConnection.disconnect();
            return bufferedReader.readLine();
        }
        throw new aa(TrackingModelId.SCHOOL_MENU, "网络请求失败，状态码：" + httpURLConnection.getResponseCode() + "，原因：" + httpURLConnection.getResponseMessage());
    }
}
