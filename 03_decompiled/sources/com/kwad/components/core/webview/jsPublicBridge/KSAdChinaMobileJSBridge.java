package com.kwad.components.core.webview.jsPublicBridge;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.annotation.Keep;
import androidx.core.content.ContextCompat;
import com.acse.ottn.p3;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.kwad.sdk.core.a.b;
import com.kwad.sdk.core.a.g;
import com.kwad.sdk.core.config.e;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.a.f;
import com.kwad.sdk.utils.SystemUtil;
import com.kwad.sdk.utils.ac;
import com.kwad.sdk.utils.aq;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class KSAdChinaMobileJSBridge {
    private static int aoi = 5000;
    private static final List<String> aoj = Arrays.asList("46000", "46002", "46007", "46004");
    private static final List<String> aok = Arrays.asList("46003", "46005", "46011");
    private static final List<String> aol = Arrays.asList("46001", "46006", "46009");
    private WebView acz;
    private ConnectivityManager aog;
    private TelephonyManager aoh;
    private Context mContext;

    public enum OperatorType {
        CHINA_MOBILE(1),
        CHINA_TELECOM(2),
        CHINA_UNICOM(3),
        NO_PHONE_NUMBER_ACCESS_PERMISSION_UNDER_WIFI(-1),
        DATA_NOT_OPENED(-2),
        FAIL(-3);

        public final int value;

        OperatorType(int i) {
            this.value = i;
        }
    }

    public KSAdChinaMobileJSBridge(WebView webView) {
        this.acz = webView;
        try {
            Context context = ServiceProvider.getContext();
            this.mContext = context;
            this.aog = (ConnectivityManager) context.getSystemService("connectivity");
            this.aoh = (TelephonyManager) this.mContext.getSystemService("phone");
            c.d("KSAdChinaMobileJSBridge", "init KSAdChinaMobileJSBridge succeed");
        } catch (Exception e) {
            c.printStackTraceOnly(e);
        }
    }

    private void bt(String str) {
        try {
            Map<String, String> parseJSON2MapString = ac.parseJSON2MapString(str);
            String str2 = parseJSON2MapString.get("url");
            if (str2.isEmpty()) {
                s(-2, "url参数为空");
                return;
            }
            final URL url = new URL(str2);
            final String bx = bx(parseJSON2MapString.get("method"));
            if (bx.isEmpty()) {
                s(-2, "method参数为空");
                return;
            }
            parseJSON2MapString.get("operType");
            String str3 = parseJSON2MapString.get("headers");
            if (str3.isEmpty()) {
                s(-2, "headers参数为空");
                return;
            }
            final Map<String, String> parseJSON2MapString2 = ac.parseJSON2MapString(str3);
            final String str4 = parseJSON2MapString.get("params");
            if (str4.isEmpty()) {
                s(-2, "params参数为空");
                return;
            }
            this.aog.requestNetwork(new NetworkRequest.Builder().addCapability(12).addTransportType(0).build(), new ConnectivityManager.NetworkCallback() { // from class: com.kwad.components.core.webview.jsPublicBridge.KSAdChinaMobileJSBridge.1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onAvailable(final Network network) {
                    new Thread(new Runnable() { // from class: com.kwad.components.core.webview.jsPublicBridge.KSAdChinaMobileJSBridge.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                if (!KSAdChinaMobileJSBridge.this.aog.getNetworkCapabilities(network).hasTransport(0)) {
                                    KSAdChinaMobileJSBridge.this.s(-1, "network 移动数据未打开");
                                    return;
                                }
                                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) network.openConnection(url);
                                httpsURLConnection.setConnectTimeout(KSAdChinaMobileJSBridge.aoi);
                                httpsURLConnection.setReadTimeout(KSAdChinaMobileJSBridge.aoi);
                                httpsURLConnection.setRequestMethod(bx);
                                for (Map.Entry entry : parseJSON2MapString2.entrySet()) {
                                    httpsURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                                }
                                HashMap hashMap = new HashMap();
                                String[] b = KSAdChinaMobileJSBridge.b(KSAdChinaMobileJSBridge.this);
                                hashMap.put("ipv4List", b[0]);
                                hashMap.put("ipv6List", b[1]);
                                hashMap.put("networkType", String.valueOf(KSAdChinaMobileJSBridge.this.yl()));
                                hashMap.put(CommonConstant.ReqAccessTokenParam.PACKAGE_NAME, ((f) ServiceProvider.get(f.class)).getAppName());
                                String[] bw = KSAdChinaMobileJSBridge.this.bw(ac.parseMap2JSON(hashMap).toString());
                                if (!bw[0].isEmpty() && !bw[1].isEmpty()) {
                                    httpsURLConnection.setRequestProperty("sdkSecret", bw[0]);
                                    httpsURLConnection.setRequestProperty("sdkData", bw[1]);
                                    if (bx.equals("POST")) {
                                        httpsURLConnection.setDoOutput(true);
                                        httpsURLConnection.setRequestProperty("Charset", "UTF-8");
                                        httpsURLConnection.setRequestProperty("Content-Type", "application/json");
                                        OutputStream outputStream = httpsURLConnection.getOutputStream();
                                        outputStream.write(str4.getBytes());
                                        outputStream.close();
                                    } else {
                                        httpsURLConnection.setDoOutput(false);
                                    }
                                    int responseCode = httpsURLConnection.getResponseCode();
                                    if (responseCode != 200) {
                                        KSAdChinaMobileJSBridge.this.s(responseCode, httpsURLConnection.getErrorStream().toString());
                                        return;
                                    }
                                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream(), "UTF-8"));
                                    String str5 = "";
                                    while (true) {
                                        String readLine = bufferedReader.readLine();
                                        if (readLine == null) {
                                            bufferedReader.close();
                                            KSAdChinaMobileJSBridge.this.bu(str5);
                                            KSAdChinaMobileJSBridge.this.aog.unregisterNetworkCallback(this);
                                            return;
                                        }
                                        str5 = str5 + readLine;
                                    }
                                }
                            } catch (Exception e) {
                                c.printStackTraceOnly(e);
                                KSAdChinaMobileJSBridge.this.s(-5, e.getMessage());
                            }
                        }
                    }).start();
                }
            });
        } catch (Exception e) {
            c.printStackTraceOnly(e);
            s(-5, e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bu(String str) {
        final String format = String.format(Locale.US, "javascript:window.receiveNetworkSwitch({data:\"%s\", netType:%d})", bv(str), Integer.valueOf(yl()));
        this.acz.post(new Runnable() { // from class: com.kwad.components.core.webview.jsPublicBridge.KSAdChinaMobileJSBridge.2
            @Override // java.lang.Runnable
            public final void run() {
                c.d("KSAdChinaMobileJSBridge", "jsSuccessCall: " + format);
                KSAdChinaMobileJSBridge.this.acz.evaluateJavascript(format, null);
            }
        });
    }

    private static String bv(String str) {
        if (str == null) {
            return null;
        }
        return str.replace("\"", "\\\"");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String[] bw(String str) {
        String[] strArr = new String[2];
        try {
            String KS = e.KS();
            c.d("KSAdChinaMobileJSBridge", "public key is " + KS);
            byte[] bArr = new byte[16];
            new SecureRandom().nextBytes(bArr);
            c.d("KSAdChinaMobileJSBridge", "aesKey: " + bArr);
            byte[] encode = com.kwad.sdk.core.a.c.LH().encode(g.e(bArr, KS));
            Charset charset = StandardCharsets.UTF_8;
            String str2 = new String(encode, charset);
            c.d("KSAdChinaMobileJSBridge", "sdkScret: " + str2);
            String str3 = new String(com.kwad.sdk.core.a.c.LH().encode(b.d(bArr, str)), charset);
            c.d("KSAdChinaMobileJSBridge", "sdkData: " + str3);
            strArr[0] = str2;
            strArr[1] = str3;
        } catch (Exception e) {
            s(-3, e.getMessage());
        }
        return strArr;
    }

    private static String bx(String str) {
        return str.equals("post") ? "POST" : str.equals(p3.f) ? "GET" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(int i, String str) {
        final String format = String.format(Locale.US, "javascript:window.receiveNetworkSwitch({resultCode: %d, desc: %s})", Integer.valueOf(i), str);
        this.acz.post(new Runnable() { // from class: com.kwad.components.core.webview.jsPublicBridge.KSAdChinaMobileJSBridge.3
            @Override // java.lang.Runnable
            public final void run() {
                c.d("KSAdChinaMobileJSBridge", "jsFailCall: " + format);
                KSAdChinaMobileJSBridge.this.acz.evaluateJavascript(format, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int yl() {
        try {
            if (this.aog == null) {
                return -1;
            }
            boolean isDataEnabled = this.aoh.isDataEnabled();
            boolean isWifiConnected = aq.isWifiConnected(this.mContext);
            if (isDataEnabled && isWifiConnected) {
                return 3;
            }
            if (isDataEnabled) {
                return 1;
            }
            return isWifiConnected ? 2 : -1;
        } catch (Exception e) {
            c.printStackTraceOnly(e);
            return -1;
        }
    }

    private static String[] ym() {
        String[] strArr = {"", ""};
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface nextElement = networkInterfaces.nextElement();
                if (!nextElement.getName().toLowerCase().contains("wlan")) {
                    Enumeration<InetAddress> inetAddresses = nextElement.getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress nextElement2 = inetAddresses.nextElement();
                        if (!nextElement2.isLoopbackAddress() && !nextElement2.isLinkLocalAddress()) {
                            String hostAddress = nextElement2.getHostAddress();
                            if (!TextUtils.isEmpty(hostAddress)) {
                                if (nextElement2 instanceof Inet6Address) {
                                    sb.append(hostAddress);
                                    sb.append(",");
                                } else if (nextElement2 instanceof Inet4Address) {
                                    sb2.append(hostAddress);
                                    sb2.append(",");
                                }
                            }
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(sb)) {
                sb = sb.delete(sb.length() - 1, sb.length());
            }
            if (!TextUtils.isEmpty(sb2)) {
                sb2 = sb2.delete(sb2.length() - 1, sb2.length());
            }
            strArr[0] = sb2.toString();
            strArr[1] = sb.toString();
            c.d("KSAdChinaMobileJSBridge", "ipv4List: " + strArr[0]);
            c.d("KSAdChinaMobileJSBridge", "ipv6List: " + strArr[1]);
        } catch (Exception unused) {
        }
        return strArr;
    }

    @JavascriptInterface
    @Keep
    public int ksadGetOperJudge() {
        try {
            c.d("KSAdChinaMobileJSBridge", "ksadGetOperJudge called");
            String simOperator = this.aoh.getSimOperator();
            if (aoj.contains(simOperator)) {
                return OperatorType.CHINA_MOBILE.value;
            }
            if (aok.contains(simOperator)) {
                return OperatorType.CHINA_TELECOM.value;
            }
            if (aol.contains(simOperator)) {
                return OperatorType.CHINA_UNICOM.value;
            }
            c.d("KSAdChinaMobileJSBridge", "ksadGetOperJudge operator:" + simOperator + " not in list");
            return OperatorType.FAIL.value;
        } catch (Exception e) {
            c.printStackTraceOnly(e);
            return OperatorType.FAIL.value;
        }
    }

    @JavascriptInterface
    @Keep
    public void ksadGetPhoneNumber(String str) {
        if (!SystemUtil.b(this.mContext, com.kuaishou.weapon.p0.g.b)) {
            s(-1, "无网络权限");
            return;
        }
        try {
            c.d("KSAdChinaMobileJSBridge", "ksadGetPhoneNumber called, data:" + str);
            int type = this.aog.getActiveNetworkInfo().getType();
            if (type == 0) {
                bt(str);
                return;
            }
            boolean z = true;
            if (type == 1) {
                boolean z2 = 1 != this.aoh.getSimState();
                if (ContextCompat.checkSelfPermission(this.mContext, "android.permission.CHANGE_NETWORK_STATE") != 0) {
                    z = false;
                }
                Boolean valueOf = Boolean.valueOf(this.aoh.isDataEnabled());
                if (z2 && z && valueOf.booleanValue()) {
                    bt(str);
                    return;
                }
                if (!z2) {
                    s(-1, "sim卡不可用");
                } else if (!z) {
                    s(-1, "无网络切换权限");
                } else {
                    if (valueOf.booleanValue()) {
                        return;
                    }
                    s(-1, "移动数据未打开");
                }
            }
        } catch (Exception e) {
            s(-5, e.toString());
        }
    }

    public static /* synthetic */ String[] b(KSAdChinaMobileJSBridge kSAdChinaMobileJSBridge) {
        return ym();
    }
}
