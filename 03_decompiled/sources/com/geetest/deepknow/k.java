package com.geetest.deepknow;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class k {
    public static String a(String str, byte[] bArr, int i) {
        HttpURLConnection httpURLConnection;
        HttpsURLConnection httpsURLConnection;
        o.b("REQUEST URL: " + str);
        URL a2 = a(str);
        try {
            HttpURLConnection httpURLConnection2 = null;
            if (!"https".equals(a2.getProtocol().toLowerCase())) {
                try {
                    try {
                        httpURLConnection = (HttpURLConnection) a2.openConnection();
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    httpURLConnection.setConnectTimeout(i);
                    httpURLConnection.setReadTimeout(i);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setDoOutput(false);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setUseCaches(false);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(bArr);
                    outputStream.flush();
                    outputStream.close();
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200) {
                        String a3 = a(httpURLConnection.getInputStream());
                        httpURLConnection.disconnect();
                        return a3;
                    }
                    String str2 = "responseCode:" + responseCode;
                    httpURLConnection.disconnect();
                    return str2;
                } catch (Exception e2) {
                    e = e2;
                    httpURLConnection2 = httpURLConnection;
                    String str3 = "error:" + e.toString();
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    return str3;
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection2 = httpURLConnection;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    throw th;
                }
            }
            try {
                try {
                    httpsURLConnection = (HttpsURLConnection) a2.openConnection();
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                httpsURLConnection.setConnectTimeout(i);
                httpsURLConnection.setReadTimeout(i);
                httpsURLConnection.setDoInput(true);
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setRequestMethod("POST");
                httpsURLConnection.setUseCaches(false);
                OutputStream outputStream2 = httpsURLConnection.getOutputStream();
                outputStream2.write(bArr);
                outputStream2.flush();
                outputStream2.close();
                int responseCode2 = httpsURLConnection.getResponseCode();
                if (responseCode2 == 200) {
                    String a4 = a(httpsURLConnection.getInputStream());
                    httpsURLConnection.disconnect();
                    return a4;
                }
                String str4 = "Url: " + str + "  responseCode:" + responseCode2;
                httpsURLConnection.disconnect();
                return str4;
            } catch (Exception e4) {
                e = e4;
                httpURLConnection2 = httpsURLConnection;
                String str5 = "Url: " + str + "  error:" + e.toString();
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                return str5;
            } catch (Throwable th4) {
                th = th4;
                httpURLConnection2 = httpsURLConnection;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                throw th;
            }
        } catch (Exception e5) {
            return "error:" + e5.toString();
        }
    }

    private static String a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        inputStream.close();
        return new String(byteArrayOutputStream.toByteArray());
    }

    private static URL a(String str) {
        try {
            return new URL(str);
        } catch (Exception e) {
            o.a("url parse error：" + e.toString());
            return null;
        }
    }
}
