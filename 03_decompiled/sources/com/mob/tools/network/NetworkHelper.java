package com.mob.tools.network;

import android.content.Context;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetworkHelper;
import com.google.common.net.HttpHeaders;
import com.igexin.push.g.s;
import com.mob.commons.a;
import com.mob.tools.MobLog;
import com.mob.tools.network.wrapper.b;
import com.mob.tools.network.wrapper.c;
import com.mob.tools.proguard.EverythingKeeper;
import com.mob.tools.proguard.PublicMemberKeeper;
import com.mob.tools.utils.HashonHelper;
import com.obs.services.internal.utils.Mimetypes;
import com.tianmu.http.constant.HttpConstant;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class NetworkHelper implements EverythingKeeper {
    public static int connectionTimeout = 0;
    private static boolean followRedirects = true;
    public static int readTimout;
    private cn.fly.tools.network.NetworkHelper flyImpl;
    protected boolean instanceFollowRedirects = followRedirects;

    public static class NetworkTimeOut implements PublicMemberKeeper {
        public int connectionTimeout;
        public int readTimout;
    }

    public NetworkHelper() {
        cn.fly.tools.network.NetworkHelper networkHelper = new cn.fly.tools.network.NetworkHelper();
        this.flyImpl = networkHelper;
        networkHelper.instanceFollowRedirects = this.instanceFollowRedirects;
    }

    @Deprecated
    public static String checkHttpRequestUrl(String str) {
        return NetCommunicator.checkHttpRequestUrl(str);
    }

    @Deprecated
    private ByteArrayPart getDataPostHttpPart(HttpURLConnection httpURLConnection, String str, byte[] bArr) throws Throwable {
        ByteArrayPart byteArrayPart = new ByteArrayPart();
        byteArrayPart.append(bArr);
        return byteArrayPart;
    }

    @Deprecated
    private HTTPPart getFilePostHTTPPart(HttpURLConnection httpURLConnection, String str, ArrayList<KVPair<String>> arrayList, ArrayList<KVPair<String>> arrayList2) throws Throwable {
        String uuid = UUID.randomUUID().toString();
        httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + uuid);
        MultiPart multiPart = new MultiPart();
        StringPart stringPart = new StringPart();
        if (arrayList != null) {
            Iterator<KVPair<String>> it = arrayList.iterator();
            while (it.hasNext()) {
                KVPair<String> next = it.next();
                stringPart.append("--").append(uuid).append("\r\n");
                stringPart.append("Content-Disposition: form-data; name=\"").append(next.name).append("\"\r\n\r\n");
                stringPart.append(next.value).append("\r\n");
            }
        }
        multiPart.append(stringPart);
        Iterator<KVPair<String>> it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            KVPair<String> next2 = it2.next();
            StringPart stringPart2 = new StringPart();
            File file = new File(next2.value);
            stringPart2.append("--").append(uuid).append("\r\n");
            stringPart2.append("Content-Disposition: form-data; name=\"").append(next2.name).append("\"; filename=\"").append(file.getName()).append("\"\r\n");
            String contentTypeFor = URLConnection.getFileNameMap().getContentTypeFor(next2.value);
            if (contentTypeFor == null || contentTypeFor.length() <= 0) {
                if (next2.value.toLowerCase().endsWith("jpg") || next2.value.toLowerCase().endsWith("jpeg")) {
                    contentTypeFor = "image/jpeg";
                } else if (next2.value.toLowerCase().endsWith("png")) {
                    contentTypeFor = "image/png";
                } else if (next2.value.toLowerCase().endsWith("gif")) {
                    contentTypeFor = "image/gif";
                } else {
                    FileInputStream fileInputStream = null;
                    try {
                        FileInputStream fileInputStream2 = new FileInputStream(next2.value);
                        try {
                            contentTypeFor = URLConnection.guessContentTypeFromStream(fileInputStream2);
                            a.a(fileInputStream2);
                            if (contentTypeFor == null || contentTypeFor.length() <= 0) {
                                contentTypeFor = Mimetypes.MIMETYPE_OCTET_STREAM;
                            }
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream = fileInputStream2;
                            a.a(fileInputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            }
            stringPart2.append("Content-Type: ").append(contentTypeFor).append("\r\n\r\n");
            multiPart.append(stringPart2);
            FilePart filePart = new FilePart();
            filePart.setFile(next2.value);
            multiPart.append(filePart);
            StringPart stringPart3 = new StringPart();
            stringPart3.append("\r\n");
            multiPart.append(stringPart3);
        }
        StringPart stringPart4 = new StringPart();
        stringPart4.append("--").append(uuid).append("--\r\n");
        multiPart.append(stringPart4);
        return multiPart;
    }

    @Deprecated
    private HTTPPart getTextPostHTTPPart(HttpURLConnection httpURLConnection, String str, ArrayList<KVPair<String>> arrayList) throws Throwable {
        httpURLConnection.setRequestProperty("Content-Type", HttpConstant.DEFAULT_CONTENT_TYPE);
        StringPart stringPart = new StringPart();
        if (arrayList != null) {
            stringPart.append(this.flyImpl.requestParamsToUrl(kvPairsToObjHashMap(arrayList)));
        }
        return stringPart;
    }

    public static NetworkHelper.NetworkTimeOut getTimeoutWrapper(NetworkTimeOut networkTimeOut) {
        if (networkTimeOut == null) {
            return null;
        }
        NetworkHelper.NetworkTimeOut networkTimeOut2 = new NetworkHelper.NetworkTimeOut();
        networkTimeOut2.connectionTimeout = networkTimeOut.connectionTimeout;
        networkTimeOut2.readTimout = networkTimeOut.readTimout;
        return networkTimeOut2;
    }

    @Deprecated
    private HashMap<String, Object> kvPairsToObjHashMap(ArrayList<KVPair<String>> arrayList) throws Throwable {
        if (arrayList == null) {
            return null;
        }
        HashMap<String, Object> hashMap = new HashMap<>();
        Iterator<KVPair<String>> it = arrayList.iterator();
        while (it.hasNext()) {
            KVPair<String> next = it.next();
            hashMap.put(next.name, next.value);
        }
        return hashMap;
    }

    @Deprecated
    private HashMap<String, String> kvPairsToStrHashMap(ArrayList<KVPair<String>> arrayList) throws Throwable {
        if (arrayList == null) {
            return null;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        Iterator<KVPair<String>> it = arrayList.iterator();
        while (it.hasNext()) {
            KVPair<String> next = it.next();
            hashMap.put(next.name, next.value);
        }
        return hashMap;
    }

    public void download(String str, OutputStream outputStream, NetworkTimeOut networkTimeOut) throws Throwable {
        this.flyImpl.download(str, outputStream, getTimeoutWrapper(networkTimeOut));
    }

    public String downloadCache(Context context, String str, String str2, boolean z, NetworkTimeOut networkTimeOut) throws Throwable {
        return downloadCache(context, str, str2, z, networkTimeOut, null);
    }

    @Deprecated
    public String httpGet(String str, ArrayList<KVPair<String>> arrayList, ArrayList<KVPair<String>> arrayList2, NetworkTimeOut networkTimeOut) throws Throwable {
        return this.flyImpl.httpGetNew(str, kvPairsToObjHashMap(arrayList), kvPairsToStrHashMap(arrayList2), getTimeoutWrapper(networkTimeOut));
    }

    public String httpGetNew(String str, HashMap<String, Object> hashMap, HashMap<String, String> hashMap2, NetworkTimeOut networkTimeOut) throws Throwable {
        return this.flyImpl.httpGetNew(str, hashMap, hashMap2, getTimeoutWrapper(networkTimeOut));
    }

    @Deprecated
    public String httpPost(String str, ArrayList<KVPair<String>> arrayList, KVPair<String> kVPair, ArrayList<KVPair<String>> arrayList2, NetworkTimeOut networkTimeOut) throws Throwable {
        return httpPostNew(str, kvPairsToObjHashMap(arrayList), kvPairsToStrHashMap(arrayList2), networkTimeOut);
    }

    @Deprecated
    public String httpPostFiles(String str, ArrayList<KVPair<String>> arrayList, ArrayList<KVPair<String>> arrayList2, ArrayList<KVPair<String>> arrayList3, int i, NetworkTimeOut networkTimeOut) throws Throwable {
        final HashMap hashMap = new HashMap();
        httpPost(str, arrayList, arrayList2, arrayList3, i, new HttpResponseCallback() { // from class: com.mob.tools.network.NetworkHelper.1
            @Override // com.mob.tools.network.HttpResponseCallback
            public void onResponse(HttpConnection httpConnection) throws Throwable {
                InputStreamReader inputStreamReader;
                InputStreamReader inputStreamReader2;
                BufferedReader bufferedReader;
                int responseCode = httpConnection.getResponseCode();
                BufferedReader bufferedReader2 = null;
                if (responseCode != 200 && responseCode >= 300) {
                    StringBuilder sb = new StringBuilder();
                    try {
                        inputStreamReader2 = new InputStreamReader(httpConnection.getErrorStream(), Charset.forName(s.b));
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader2);
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStreamReader2 = null;
                    }
                    try {
                        for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            sb.append(readLine);
                        }
                        a.a(bufferedReader, inputStreamReader2);
                        HashMap hashMap2 = new HashMap();
                        hashMap2.put("error", sb.toString());
                        hashMap2.put("status", Integer.valueOf(responseCode));
                        new HashonHelper();
                        throw new Throwable(HashonHelper.fromHashMap(hashMap2));
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader2 = bufferedReader;
                        a.a(bufferedReader2, inputStreamReader2);
                        throw th;
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                try {
                    inputStreamReader = new InputStreamReader(httpConnection.getInputStream(), Charset.forName(s.b));
                    try {
                        BufferedReader bufferedReader3 = new BufferedReader(inputStreamReader);
                        try {
                            for (String readLine2 = bufferedReader3.readLine(); readLine2 != null; readLine2 = bufferedReader3.readLine()) {
                                if (sb2.length() > 0) {
                                    sb2.append('\n');
                                }
                                sb2.append(readLine2);
                            }
                            a.a(bufferedReader3, inputStreamReader);
                            hashMap.put("resp", sb2.toString());
                        } catch (Throwable th4) {
                            th = th4;
                            bufferedReader2 = bufferedReader3;
                            a.a(bufferedReader2, inputStreamReader);
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    inputStreamReader = null;
                }
            }
        }, networkTimeOut);
        return (String) hashMap.get("resp");
    }

    @Deprecated
    public String httpPostFilesChecked(String str, ArrayList<KVPair<String>> arrayList, byte[] bArr, ArrayList<KVPair<String>> arrayList2, int i, NetworkTimeOut networkTimeOut) throws Throwable {
        final HashMap hashMap = new HashMap();
        httpPost(str, arrayList, bArr, arrayList2, i, new HttpResponseCallback() { // from class: com.mob.tools.network.NetworkHelper.2
            @Override // com.mob.tools.network.HttpResponseCallback
            public void onResponse(HttpConnection httpConnection) throws Throwable {
                InputStreamReader inputStreamReader;
                InputStreamReader inputStreamReader2;
                BufferedReader bufferedReader;
                int responseCode = httpConnection.getResponseCode();
                BufferedReader bufferedReader2 = null;
                if (responseCode != 200 && responseCode >= 300) {
                    StringBuilder sb = new StringBuilder();
                    try {
                        inputStreamReader2 = new InputStreamReader(httpConnection.getErrorStream(), Charset.forName(s.b));
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader2);
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStreamReader2 = null;
                    }
                    try {
                        for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            sb.append(readLine);
                        }
                        a.a(bufferedReader, inputStreamReader2);
                        HashMap hashMap2 = new HashMap();
                        hashMap2.put("error", sb.toString());
                        hashMap2.put("status", Integer.valueOf(responseCode));
                        new HashonHelper();
                        throw new Throwable(HashonHelper.fromHashMap(hashMap2));
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader2 = bufferedReader;
                        a.a(bufferedReader2, inputStreamReader2);
                        throw th;
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                try {
                    inputStreamReader = new InputStreamReader(httpConnection.getInputStream(), Charset.forName(s.b));
                    try {
                        BufferedReader bufferedReader3 = new BufferedReader(inputStreamReader);
                        try {
                            for (String readLine2 = bufferedReader3.readLine(); readLine2 != null; readLine2 = bufferedReader3.readLine()) {
                                if (sb2.length() > 0) {
                                    sb2.append('\n');
                                }
                                sb2.append(readLine2);
                            }
                            a.a(bufferedReader3, inputStreamReader);
                            hashMap.put("resp", sb2.toString());
                        } catch (Throwable th4) {
                            th = th4;
                            bufferedReader2 = bufferedReader3;
                            a.a(bufferedReader2, inputStreamReader);
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    inputStreamReader = null;
                }
            }
        }, networkTimeOut);
        return (String) hashMap.get("resp");
    }

    public String httpPostNew(String str, HashMap<String, Object> hashMap, HashMap<String, String> hashMap2, NetworkTimeOut networkTimeOut) throws Throwable {
        return this.flyImpl.httpPostNew(str, hashMap, hashMap2, getTimeoutWrapper(networkTimeOut));
    }

    public void httpPostWithBytes(String str, byte[] bArr, HashMap<String, String> hashMap, int i, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        this.flyImpl.httpPostWithBytes(str, bArr, hashMap, i, b.a(httpResponseCallback), getTimeoutWrapper(networkTimeOut));
    }

    @Deprecated
    public String httpPut(String str, ArrayList<KVPair<String>> arrayList, KVPair<String> kVPair, ArrayList<KVPair<String>> arrayList2, NetworkTimeOut networkTimeOut) throws Throwable {
        return httpPut(str, kvPairsToObjHashMap(arrayList), kVPair, arrayList2, networkTimeOut, null);
    }

    @Deprecated
    public String jsonPost(String str, ArrayList<KVPair<String>> arrayList, ArrayList<KVPair<String>> arrayList2, NetworkTimeOut networkTimeOut) throws Throwable {
        return this.flyImpl.jsonPost(str, kvPairsToObjHashMap(arrayList), kvPairsToStrHashMap(arrayList2), getTimeoutWrapper(networkTimeOut));
    }

    @Deprecated
    public void rawGet(String str, ArrayList<KVPair<String>> arrayList, RawNetworkCallback rawNetworkCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        this.flyImpl.rawGet(str, kvPairsToStrHashMap(arrayList), c.a(rawNetworkCallback), getTimeoutWrapper(networkTimeOut));
    }

    @Deprecated
    public void rawPost(String str, ArrayList<KVPair<String>> arrayList, HTTPPart hTTPPart, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        rawPost(str, arrayList, hTTPPart, 0, httpResponseCallback, networkTimeOut);
    }

    @Deprecated
    private void jsonPost(String str, ArrayList<KVPair<String>> arrayList, ArrayList<KVPair<String>> arrayList2, NetworkTimeOut networkTimeOut, HttpResponseCallback httpResponseCallback) throws Throwable {
        HashMap<String, Object> hashMap = new HashMap<>();
        Iterator<KVPair<String>> it = arrayList.iterator();
        while (it.hasNext()) {
            KVPair<String> next = it.next();
            hashMap.put(next.name, next.value);
        }
        jsonPost(str, hashMap, arrayList2, networkTimeOut, httpResponseCallback);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:15|(1:145)(3:21|(3:23|(2:25|(2:32|33)(2:29|30))(1:34)|31)|35)|(10:(4:37|(4:43|(1:45)(1:64)|46|(3:48|(1:50)|51)(3:52|(1:54)(1:63)|(1:62)))|65|(19:74|(1:76)|77|(1:79)|(3:131|132|(2:134|(2:136|137)(1:138)))|81|82|83|84|85|86|87|(1:(3:89|(3:(1:92)(1:115)|93|(2:95|96)(1:113))(2:116|117)|114)(2:118|119))|(2:98|(6:100|(1:102)|103|104|105|106)(1:107))|108|109|110|111|112)(4:69|(1:71)|72|73))|86|87|(2:(0)(0)|114)|(0)|108|109|110|111|112)|144|65|(1:67)|74|(0)|77|(0)|(0)|81|82|83|84|85) */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x02c0, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02c1, code lost:
    
        r1 = null;
        r15 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x02c3, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x02c5, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x02c6, code lost:
    
        r1 = null;
        r15 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0254 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01e6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0213 A[Catch: all -> 0x023c, TryCatch #5 {all -> 0x023c, blocks: (B:87:0x020a, B:89:0x0213, B:93:0x0228, B:98:0x0258, B:100:0x025e, B:102:0x0264, B:103:0x0267, B:107:0x0278, B:108:0x028d, B:114:0x0249, B:115:0x0222), top: B:86:0x020a }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0258 A[Catch: all -> 0x023c, TryCatch #5 {all -> 0x023c, blocks: (B:87:0x020a, B:89:0x0213, B:93:0x0228, B:98:0x0258, B:100:0x025e, B:102:0x0264, B:103:0x0267, B:107:0x0278, B:108:0x028d, B:114:0x0249, B:115:0x0222), top: B:86:0x020a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String downloadCache(android.content.Context r23, java.lang.String r24, java.lang.String r25, boolean r26, com.mob.tools.network.NetworkHelper.NetworkTimeOut r27, com.mob.tools.network.FileDownloadListener r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 894
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mob.tools.network.NetworkHelper.downloadCache(android.content.Context, java.lang.String, java.lang.String, boolean, com.mob.tools.network.NetworkHelper$NetworkTimeOut, com.mob.tools.network.FileDownloadListener):java.lang.String");
    }

    public String httpGet(String str, HashMap<String, Object> hashMap, HashMap<String, String> hashMap2) throws Throwable {
        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
        networkTimeOut.readTimout = 30000;
        networkTimeOut.connectionTimeout = 10000;
        return this.flyImpl.httpGetNew(str, hashMap, hashMap2, networkTimeOut);
    }

    @Deprecated
    public void httpPost(String str, ArrayList<KVPair<String>> arrayList, ArrayList<KVPair<String>> arrayList2, ArrayList<KVPair<String>> arrayList3, int i, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        HTTPPart textPostHTTPPart;
        OutputStream outputStream;
        long currentTimeMillis = System.currentTimeMillis();
        NetworkHelper.NetworkTimeOut timeoutWrapper = getTimeoutWrapper(networkTimeOut);
        FlyLog.getInstance().i("httpPost: " + str);
        HttpURLConnection connection = this.flyImpl.getConnection(str, timeoutWrapper);
        connection.setDoOutput(true);
        connection.setRequestProperty("Connection", HttpHeaders.KEEP_ALIVE);
        if (arrayList2 == null || arrayList2.size() <= 0) {
            textPostHTTPPart = getTextPostHTTPPart(connection, str, arrayList);
            connection.setFixedLengthStreamingMode((int) textPostHTTPPart.length());
        } else {
            textPostHTTPPart = getFilePostHTTPPart(connection, str, arrayList, arrayList2);
            if (i >= 0) {
                connection.setChunkedStreamingMode(i);
            }
        }
        if (arrayList3 != null) {
            Iterator<KVPair<String>> it = arrayList3.iterator();
            while (it.hasNext()) {
                KVPair<String> next = it.next();
                connection.setRequestProperty(next.name, next.value);
            }
        }
        connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
        connection.connect();
        InputStream inputStream = null;
        try {
            outputStream = connection.getOutputStream();
            try {
                inputStream = textPostHTTPPart.toInputStream();
                byte[] bArr = new byte[65536];
                for (int read = inputStream.read(bArr); read > 0; read = inputStream.read(bArr)) {
                    outputStream.write(bArr, 0, read);
                }
                outputStream.flush();
                a.a(inputStream, outputStream);
                if (httpResponseCallback != null) {
                    try {
                        httpResponseCallback.onResponse(new HttpConnectionImpl23(connection));
                        connection.disconnect();
                    } finally {
                    }
                }
                FlyLog.getInstance().i("use time: " + (System.currentTimeMillis() - currentTimeMillis));
            } catch (Throwable th) {
                th = th;
                a.a(inputStream, outputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            outputStream = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public String httpPut(String str, HashMap<String, Object> hashMap, KVPair<String> kVPair, ArrayList<KVPair<String>> arrayList, NetworkTimeOut networkTimeOut, OnReadListener onReadListener) throws Throwable {
        OutputStream outputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        InputStreamReader inputStreamReader2;
        Throwable th;
        BufferedReader bufferedReader2;
        long currentTimeMillis = System.currentTimeMillis();
        MobLog.getInstance().i("httpPut: " + str);
        if (hashMap != null) {
            String requestParamsToUrl = this.flyImpl.requestParamsToUrl(hashMap);
            if (requestParamsToUrl.length() > 0) {
                str = str + "?" + requestParamsToUrl;
            }
        }
        HttpURLConnection connection = this.flyImpl.getConnection(str, getTimeoutWrapper(networkTimeOut));
        connection.setDoOutput(true);
        connection.setChunkedStreamingMode(0);
        connection.setRequestMethod("PUT");
        connection.setRequestProperty("Content-Type", Mimetypes.MIMETYPE_OCTET_STREAM);
        this.flyImpl.setHeader(connection, kvPairsToStrHashMap(arrayList));
        connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
        connection.connect();
        InputStream inputStream = null;
        try {
            outputStream = connection.getOutputStream();
            try {
                FilePart filePart = new FilePart();
                if (onReadListener != null) {
                    filePart.setOnReadListener(onReadListener);
                }
                filePart.setFile(kVPair.value);
                InputStream inputStream2 = filePart.toInputStream();
                try {
                    byte[] bArr = new byte[65536];
                    for (int read = inputStream2.read(bArr); read > 0; read = inputStream2.read(bArr)) {
                        outputStream.write(bArr, 0, read);
                    }
                    outputStream.flush();
                    a.a(inputStream2, outputStream);
                    int responseCode = connection.getResponseCode();
                    if (responseCode == 200 || responseCode == 201) {
                        StringBuilder sb = new StringBuilder();
                        try {
                            inputStreamReader = new InputStreamReader(connection.getInputStream(), Charset.forName(s.b));
                            try {
                                bufferedReader = new BufferedReader(inputStreamReader);
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            inputStreamReader = null;
                        }
                        try {
                            for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                                if (sb.length() > 0) {
                                    sb.append('\n');
                                }
                                sb.append(readLine);
                            }
                            a.a(bufferedReader, inputStreamReader);
                            connection.disconnect();
                            String sb2 = sb.toString();
                            MobLog.getInstance().i("use time: " + (System.currentTimeMillis() - currentTimeMillis));
                            return sb2;
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream = bufferedReader;
                            a.a(inputStream, inputStreamReader);
                            throw th;
                        }
                    }
                    StringBuilder sb3 = new StringBuilder();
                    try {
                        inputStreamReader2 = new InputStreamReader(connection.getErrorStream(), Charset.forName(s.b));
                        try {
                            bufferedReader2 = new BufferedReader(inputStreamReader2);
                        } catch (Throwable th5) {
                            th = th5;
                            bufferedReader2 = null;
                        }
                    } catch (Throwable th6) {
                        inputStreamReader2 = null;
                        th = th6;
                        bufferedReader2 = null;
                    }
                    try {
                        for (String readLine2 = bufferedReader2.readLine(); readLine2 != null; readLine2 = bufferedReader2.readLine()) {
                            if (sb3.length() > 0) {
                                sb3.append('\n');
                            }
                            sb3.append(readLine2);
                        }
                        a.a(bufferedReader2, inputStreamReader2);
                        HashMap hashMap2 = new HashMap();
                        hashMap2.put("error", sb3.toString());
                        hashMap2.put("status", Integer.valueOf(responseCode));
                        new HashonHelper();
                        throw new Throwable(HashonHelper.fromHashMap(hashMap2));
                    } catch (Throwable th7) {
                        th = th7;
                        a.a(bufferedReader2, inputStreamReader2);
                        throw th;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    inputStream = inputStream2;
                    a.a(inputStream, outputStream);
                    throw th;
                }
            } catch (Throwable th9) {
                th = th9;
            }
        } catch (Throwable th10) {
            th = th10;
            outputStream = null;
        }
    }

    @Deprecated
    public void rawPost(String str, ArrayList<KVPair<String>> arrayList, HTTPPart hTTPPart, int i, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        this.flyImpl.rawPost(str, kvPairsToStrHashMap(arrayList), com.mob.tools.network.wrapper.a.a(hTTPPart), 0, b.a(httpResponseCallback), getTimeoutWrapper(networkTimeOut));
    }

    @Deprecated
    public void rawGet(String str, ArrayList<KVPair<String>> arrayList, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        this.flyImpl.rawGet(str, kvPairsToStrHashMap(arrayList), b.a(httpResponseCallback), getTimeoutWrapper(networkTimeOut));
    }

    public void rawGet(String str, RawNetworkCallback rawNetworkCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        rawGet(str, new HashMap<>(), rawNetworkCallback, networkTimeOut);
    }

    public void rawPost(String str, HashMap<String, String> hashMap, HTTPPart hTTPPart, int i, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        this.flyImpl.rawPost(str, hashMap, com.mob.tools.network.wrapper.a.a(hTTPPart), i, b.a(httpResponseCallback), getTimeoutWrapper(networkTimeOut));
    }

    @Deprecated
    public void jsonPost(String str, HashMap<String, Object> hashMap, ArrayList<KVPair<String>> arrayList, NetworkTimeOut networkTimeOut, HttpResponseCallback httpResponseCallback) throws Throwable {
        this.flyImpl.jsonPost(str, hashMap, kvPairsToStrHashMap(arrayList), getTimeoutWrapper(networkTimeOut), b.a(httpResponseCallback));
    }

    public void rawGet(String str, HashMap<String, String> hashMap, RawNetworkCallback rawNetworkCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        this.flyImpl.rawGet(str, hashMap, c.a(rawNetworkCallback), getTimeoutWrapper(networkTimeOut));
    }

    public void rawGet(String str, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        rawGet(str, new HashMap<>(), httpResponseCallback, networkTimeOut);
    }

    public void rawGet(String str, HashMap<String, String> hashMap, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        this.flyImpl.rawGet(str, hashMap, b.a(httpResponseCallback), getTimeoutWrapper(networkTimeOut));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public void rawPost(String str, ArrayList<KVPair<String>> arrayList, HTTPPart hTTPPart, RawNetworkCallback rawNetworkCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        OutputStream outputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        long currentTimeMillis = System.currentTimeMillis();
        NetworkHelper.NetworkTimeOut timeoutWrapper = getTimeoutWrapper(networkTimeOut);
        FlyLog.getInstance().i("rawpost: " + str);
        HttpURLConnection connection = this.flyImpl.getConnection(str, timeoutWrapper);
        connection.setDoOutput(true);
        connection.setChunkedStreamingMode(0);
        if (arrayList != null) {
            Iterator<KVPair<String>> it = arrayList.iterator();
            while (it.hasNext()) {
                KVPair<String> next = it.next();
                connection.setRequestProperty(next.name, next.value);
            }
        }
        connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
        connection.connect();
        InputStream inputStream = null;
        try {
            outputStream = connection.getOutputStream();
            try {
                InputStream inputStream2 = hTTPPart.toInputStream();
                try {
                    byte[] bArr = new byte[65536];
                    for (int read = inputStream2.read(bArr); read > 0; read = inputStream2.read(bArr)) {
                        outputStream.write(bArr, 0, read);
                    }
                    outputStream.flush();
                    a.a(inputStream2, outputStream);
                    int responseCode = connection.getResponseCode();
                    if (responseCode == 200) {
                        if (rawNetworkCallback != null) {
                            InputStream inputStream3 = connection.getInputStream();
                            try {
                                rawNetworkCallback.onResponse(inputStream3);
                                a.a(inputStream3);
                                connection.disconnect();
                            } finally {
                            }
                        } else {
                            connection.disconnect();
                        }
                        FlyLog.getInstance().i("use time: " + (System.currentTimeMillis() - currentTimeMillis));
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    try {
                        inputStreamReader = new InputStreamReader(connection.getErrorStream(), Charset.forName(s.b));
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader);
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStreamReader = null;
                    }
                    try {
                        for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            sb.append(readLine);
                        }
                        a.a(bufferedReader, inputStreamReader);
                        connection.disconnect();
                        HashMap hashMap = new HashMap();
                        hashMap.put("error", sb.toString());
                        hashMap.put("status", Integer.valueOf(responseCode));
                        new HashonHelper();
                        throw new Throwable(HashonHelper.fromHashMap(hashMap));
                    } catch (Throwable th3) {
                        th = th3;
                        inputStream = bufferedReader;
                        a.a(inputStream, inputStreamReader);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    inputStream = inputStream2;
                    a.a(inputStream, outputStream);
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            outputStream = null;
        }
    }

    @Deprecated
    public void httpPost(String str, ArrayList<KVPair<String>> arrayList, byte[] bArr, ArrayList<KVPair<String>> arrayList2, int i, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        HTTPPart textPostHTTPPart;
        OutputStream outputStream;
        long currentTimeMillis = System.currentTimeMillis();
        FlyLog.getInstance().i("httpPost: " + str);
        HttpURLConnection connection = this.flyImpl.getConnection(str, getTimeoutWrapper(networkTimeOut));
        connection.setDoOutput(true);
        connection.setRequestProperty("Connection", HttpHeaders.KEEP_ALIVE);
        if (bArr != null && bArr.length > 0) {
            textPostHTTPPart = getDataPostHttpPart(connection, str, bArr);
            if (i >= 0) {
                connection.setChunkedStreamingMode(i);
            }
        } else {
            textPostHTTPPart = getTextPostHTTPPart(connection, str, arrayList);
            connection.setFixedLengthStreamingMode((int) textPostHTTPPart.length());
        }
        if (arrayList2 != null) {
            Iterator<KVPair<String>> it = arrayList2.iterator();
            while (it.hasNext()) {
                KVPair<String> next = it.next();
                connection.setRequestProperty(next.name, next.value);
            }
        }
        connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
        connection.connect();
        InputStream inputStream = null;
        try {
            outputStream = connection.getOutputStream();
        } catch (Throwable th) {
            th = th;
            outputStream = null;
        }
        try {
            inputStream = textPostHTTPPart.toInputStream();
            byte[] bArr2 = new byte[65536];
            for (int read = inputStream.read(bArr2); read > 0; read = inputStream.read(bArr2)) {
                outputStream.write(bArr2, 0, read);
            }
            outputStream.flush();
            a.a(inputStream, outputStream);
            if (httpResponseCallback != null) {
                try {
                    httpResponseCallback.onResponse(new HttpConnectionImpl23(connection));
                    connection.disconnect();
                } finally {
                }
            }
            FlyLog.getInstance().i("use time: " + (System.currentTimeMillis() - currentTimeMillis));
        } catch (Throwable th2) {
            th = th2;
            a.a(inputStream, outputStream);
            throw th;
        }
    }

    @Deprecated
    public String httpPost(String str, ArrayList<KVPair<String>> arrayList, int i, NetworkTimeOut networkTimeOut) throws Throwable {
        final HashMap hashMap = new HashMap();
        httpPost(str, arrayList, i, new HttpResponseCallback() { // from class: com.mob.tools.network.NetworkHelper.3
            @Override // com.mob.tools.network.HttpResponseCallback
            public void onResponse(HttpConnection httpConnection) throws Throwable {
                InputStreamReader inputStreamReader;
                InputStreamReader inputStreamReader2;
                BufferedReader bufferedReader;
                int responseCode = httpConnection.getResponseCode();
                BufferedReader bufferedReader2 = null;
                if (responseCode != 200 && responseCode >= 300) {
                    StringBuilder sb = new StringBuilder();
                    try {
                        inputStreamReader2 = new InputStreamReader(httpConnection.getErrorStream(), Charset.forName(s.b));
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader2);
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStreamReader2 = null;
                    }
                    try {
                        for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            sb.append(readLine);
                        }
                        a.a(bufferedReader, inputStreamReader2);
                        HashMap hashMap2 = new HashMap();
                        hashMap2.put("error", sb.toString());
                        hashMap2.put("status", Integer.valueOf(responseCode));
                        new HashonHelper();
                        throw new Throwable(HashonHelper.fromHashMap(hashMap2));
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader2 = bufferedReader;
                        a.a(bufferedReader2, inputStreamReader2);
                        throw th;
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                try {
                    inputStreamReader = new InputStreamReader(httpConnection.getInputStream(), Charset.forName(s.b));
                    try {
                        BufferedReader bufferedReader3 = new BufferedReader(inputStreamReader);
                        try {
                            for (String readLine2 = bufferedReader3.readLine(); readLine2 != null; readLine2 = bufferedReader3.readLine()) {
                                if (sb2.length() > 0) {
                                    sb2.append('\n');
                                }
                                sb2.append(readLine2);
                            }
                            a.a(bufferedReader3, inputStreamReader);
                            hashMap.put("resp", sb2.toString());
                        } catch (Throwable th4) {
                            th = th4;
                            bufferedReader2 = bufferedReader3;
                            a.a(bufferedReader2, inputStreamReader);
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    inputStreamReader = null;
                }
            }
        }, networkTimeOut);
        return (String) hashMap.get("resp");
    }

    @Deprecated
    public void httpPost(String str, ArrayList<KVPair<String>> arrayList, int i, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        OutputStream outputStream;
        long currentTimeMillis = System.currentTimeMillis();
        FlyLog.getInstance().i("httpPost: " + str);
        HttpURLConnection connection = this.flyImpl.getConnection(str, getTimeoutWrapper(networkTimeOut));
        connection.setDoOutput(true);
        connection.setRequestProperty("Connection", HttpHeaders.KEEP_ALIVE);
        if (arrayList != null) {
            Iterator<KVPair<String>> it = arrayList.iterator();
            while (it.hasNext()) {
                KVPair<String> next = it.next();
                connection.setRequestProperty(next.name, next.value);
            }
        }
        StringPart stringPart = new StringPart();
        InputStream inputStream = null;
        stringPart.append(null);
        connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
        connection.connect();
        try {
            outputStream = connection.getOutputStream();
            try {
                inputStream = stringPart.toInputStream();
                byte[] bArr = new byte[65536];
                for (int read = inputStream.read(bArr); read > 0; read = inputStream.read(bArr)) {
                    outputStream.write(bArr, 0, read);
                }
                outputStream.flush();
                a.a(inputStream, outputStream);
                if (httpResponseCallback != null) {
                    try {
                        httpResponseCallback.onResponse(new HttpConnectionImpl23(connection));
                        connection.disconnect();
                    } finally {
                    }
                }
                FlyLog.getInstance().i("use time: " + (System.currentTimeMillis() - currentTimeMillis));
            } catch (Throwable th) {
                th = th;
                a.a(inputStream, outputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            outputStream = null;
        }
    }
}
