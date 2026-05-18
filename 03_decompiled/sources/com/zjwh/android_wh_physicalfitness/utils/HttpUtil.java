package com.zjwh.android_wh_physicalfitness.utils;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.collection.ArrayMap;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.huawei.hms.push.AttributionReporter;
import com.igexin.push.core.b;
import com.tencent.connect.common.Constants;
import com.umeng.analytics.MobclickAgent;
import com.zjwh.android_wh_physicalfitness.adapter.DoubleTypeAdapter;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.config.RequestParam;
import com.zjwh.android_wh_physicalfitness.entity.UploadExerciseSignEntity;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.entity.UploadSignEntity;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.othe.JPushCmdUtils;
import com.zjwh.android_wh_physicalfitness.secruity.SecretUtils;
import com.zjwh.android_wh_physicalfitness.service.BluetoothService;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.Map;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;
import org.json.JSONObject;
import org.xutils.common.Callback;
import org.xutils.http.HttpMethod;
import org.xutils.http.RequestParams;
import org.xutils.x;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class HttpUtil {
    private static int AUTHORITY_ERR = 401;
    private static int DECRYPT_ERR = -999;
    private static int NETWORK_ERR = 666;
    private static int REQUEST_TYPE_GET = 1;
    private static int REQUEST_TYPE_GET_OPTION = 3;
    private static int REQUEST_TYPE_POST = 2;
    private static int REQUEST_TYPE_POST_OPTION = 4;
    private static int RESOURCE_ERR = 404;
    private static int RESULT_ERR = 400;
    private static int SERVICE_ERR = 500;
    private static int UNKNOWN_ERR = 402;
    public static boolean isLogging;
    private static Gson gson = new GsonBuilder().registerTypeAdapter(Double.class, new DoubleTypeAdapter()).create();
    private static SSLContext s_sSLContext = null;

    public static void clearLoginMessage(Context context) {
        try {
            JPushCmdUtils.clearAliasAndTags();
            ((NotificationManager) context.getSystemService("notification")).cancelAll();
            context.stopService(new Intent(context, (Class<?>) BluetoothService.class));
            CacheDataUtils.clearCache(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Map<String, String> getHeaderMap(Context context) {
        UserInfo userInfo;
        String str;
        String str2 = (String) SPUtils.getParam(MyKey.HTTP_TOKEN, "");
        int intValue = ((Integer) SPUtils.getParam(MyKey.HTTP_UID, -1)).intValue();
        if ((TextUtils.isEmpty(str2) || intValue == -1) && (userInfo = UserManager.getInstance().getUserInfo()) != null && !userInfo.isLogout()) {
            if (TextUtils.isEmpty(str2)) {
                str2 = userInfo.getToken();
            }
            if (intValue == -1) {
                intValue = userInfo.getUid();
            }
            SPUtils.setParam(MyKey.HTTP_TOKEN, TextUtils.isEmpty(str2) ? "" : str2);
            SPUtils.setParam(MyKey.HTTP_UID, Integer.valueOf(intValue));
        }
        String str3 = (String) SPUtils.getParam("CustomDeviceId", "");
        String str4 = System.currentTimeMillis() + "";
        if (TextUtils.isEmpty(str3)) {
            String md5Old = Utils.md5Old(context, str4);
            if (md5Old == null) {
                md5Old = "";
            }
            SPUtils.setParam("CustomDeviceId", md5Old);
        }
        if (!TextUtils.isEmpty(str2) && intValue >= 0) {
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put("timeStamp", str4);
            arrayMap.put("token", str2);
            arrayMap.put("uid", Integer.valueOf(intValue));
            try {
                str = SignCode.getSign(arrayMap);
            } catch (Exception e) {
                e.printStackTrace();
                MobclickAgent.reportError(MyApplication.getMInstance(), "header tokenSign ali sign error!");
            }
            ArrayMap arrayMap2 = new ArrayMap();
            arrayMap2.put("osType", "0");
            arrayMap2.put("DeviceId", CacheDataUtils.getDeviceId());
            arrayMap2.put(CacheDataUtils.DEVICE_KEY_OS_VERSION, CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_OS_VERSION));
            arrayMap2.put(CacheDataUtils.DEVICE_KEY_DEVICE_NAME, CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_DEVICE_NAME));
            arrayMap2.put(CacheDataUtils.DEVICE_KEY_IMEI, "");
            arrayMap2.put(CacheDataUtils.DEVICE_KEY_LOGIC_PIXEL, CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_LOGIC_PIXEL));
            arrayMap2.put(CacheDataUtils.DEVICE_KEY_PHYSIC_PIXEL, CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_PHYSIC_PIXEL));
            arrayMap2.put(CacheDataUtils.DEVICE_KEY_ANDROID_ID, "");
            arrayMap2.put(CacheDataUtils.DEVICE_KEY_BL_MAC, "");
            arrayMap2.put(CacheDataUtils.DEVICE_KEY_WIFI_MAC, "");
            arrayMap2.put(CacheDataUtils.DEVICE_KEY_CPU_MODEL, CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_CPU_MODEL));
            arrayMap2.put(CacheDataUtils.DEVICE_KEY_ROOT, CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_ROOT));
            arrayMap2.put(CacheDataUtils.DEVICE_KEY_UPDATETIME, CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_UPDATETIME));
            arrayMap2.put(CacheDataUtils.DEVICE_KEY_INSTALLTIME, CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_INSTALLTIME));
            arrayMap2.put(Constants.NONCE, Utils.getUUID());
            arrayMap2.put("timeStamp", str4);
            arrayMap2.put("CustomDeviceId", "");
            arrayMap2.put("uid", String.valueOf(intValue));
            arrayMap2.put("token", str2);
            arrayMap2.put("tokenSign", str);
            return arrayMap2;
        }
        str = "";
        ArrayMap arrayMap22 = new ArrayMap();
        arrayMap22.put("osType", "0");
        arrayMap22.put("DeviceId", CacheDataUtils.getDeviceId());
        arrayMap22.put(CacheDataUtils.DEVICE_KEY_OS_VERSION, CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_OS_VERSION));
        arrayMap22.put(CacheDataUtils.DEVICE_KEY_DEVICE_NAME, CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_DEVICE_NAME));
        arrayMap22.put(CacheDataUtils.DEVICE_KEY_IMEI, "");
        arrayMap22.put(CacheDataUtils.DEVICE_KEY_LOGIC_PIXEL, CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_LOGIC_PIXEL));
        arrayMap22.put(CacheDataUtils.DEVICE_KEY_PHYSIC_PIXEL, CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_PHYSIC_PIXEL));
        arrayMap22.put(CacheDataUtils.DEVICE_KEY_ANDROID_ID, "");
        arrayMap22.put(CacheDataUtils.DEVICE_KEY_BL_MAC, "");
        arrayMap22.put(CacheDataUtils.DEVICE_KEY_WIFI_MAC, "");
        arrayMap22.put(CacheDataUtils.DEVICE_KEY_CPU_MODEL, CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_CPU_MODEL));
        arrayMap22.put(CacheDataUtils.DEVICE_KEY_ROOT, CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_ROOT));
        arrayMap22.put(CacheDataUtils.DEVICE_KEY_UPDATETIME, CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_UPDATETIME));
        arrayMap22.put(CacheDataUtils.DEVICE_KEY_INSTALLTIME, CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_INSTALLTIME));
        arrayMap22.put(Constants.NONCE, Utils.getUUID());
        arrayMap22.put("timeStamp", str4);
        arrayMap22.put("CustomDeviceId", "");
        arrayMap22.put("uid", String.valueOf(intValue));
        arrayMap22.put("token", str2);
        arrayMap22.put("tokenSign", str);
        return arrayMap22;
    }

    private static SSLContext getSSLContext(Context context) {
        SSLContext sSLContext = s_sSLContext;
        if (sSLContext != null) {
            return sSLContext;
        }
        try {
            Certificate generateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(context.getAssets().open("leichi.crt"));
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            keyStore.load(null, null);
            keyStore.setCertificateEntry(b.ab, generateCertificate);
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init(keyStore);
            SSLContext sSLContext2 = SSLContext.getInstance("TLS");
            s_sSLContext = sSLContext2;
            sSLContext2.init(null, trustManagerFactory.getTrustManagers(), null);
            return s_sSLContext;
        } catch (IOException | KeyManagementException | KeyStoreException | NoSuchAlgorithmException | CertificateException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean send(Context context, RequestParam params, Callback.CommonCallback callBack) {
        SSLContext sSLContext = getSSLContext(context);
        if (sSLContext == null) {
            return false;
        }
        params.setSslSocketFactory(sSLContext.getSocketFactory());
        x.http().request(HttpMethod.POST, params, callBack);
        return true;
    }

    public static void setAuthorization(RequestParams params) {
        UserInfo userInfo = UserManager.getInstance().getUserInfo();
        if (userInfo == null) {
            return;
        }
        String username = userInfo.getUsername();
        String psw = userInfo.getPsw();
        StringBuilder sb = new StringBuilder();
        sb.append("Basic ");
        sb.append(BaseCode64.encode(username + ":" + psw));
        params.setHeader("Authorization", sb.toString());
    }

    private static void setHeader(Context context, RequestParams params, Map<String, String> sportMap) {
        params.setAsJsonContent(true);
        params.setHeader("Accept", "application/json");
        params.setHeader("Content-Type", "application/json");
        params.setHeader(AttributionReporter.APP_VERSION, CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_VERSION_NAME));
        Map<String, String> headerMap = getHeaderMap(context);
        if (sportMap != null) {
            headerMap.putAll(sportMap);
        }
        try {
            params.setHeader("headerSign", SecretUtils.getSecretManager().encryptStringToServer(new JSONObject(headerMap).toString()));
            headerMap.clear();
        } catch (Exception e) {
            e.printStackTrace();
        }
        params.setConnectTimeout(com.xiaomi.onetrack.g.b.b);
    }

    public static String signExerciseRunRecord(UploadFormatEntity ue) {
        try {
            Map<String, Object> mapParams = new UploadExerciseSignEntity(ue).getMapParams();
            ue.setSignature(SignCode.getSign(mapParams));
            mapParams.clear();
            return GsonUtil.GsonString(ue);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String signRunRecord(UploadFormatEntity ue, boolean isDueRun) {
        try {
            Map<String, Object> mapParams = new UploadSignEntity(ue).getMapParams();
            if (isDueRun) {
                mapParams.put(MyKey.ROOM_ID, Integer.valueOf(ue.getRoomId()));
            }
            ue.setOriginalSign(SignCode.getPreSign(mapParams));
            ue.setSignature(SignCode.getSign(mapParams));
            mapParams.clear();
            return GsonUtil.GsonString(ue);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String signRunRecord2(UploadFormatEntity ue, boolean isDueRun) {
        try {
            Map<String, Object> mapParams = new UploadSignEntity(ue).getMapParams();
            if (isDueRun) {
                mapParams.put(MyKey.ROOM_ID, Integer.valueOf(ue.getRoomId()));
            }
            String sign2 = SignCode.getSign2(mapParams);
            ue.setSignature(sign2);
            mapParams.clear();
            return sign2;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String singDraw(int drawType, int rrid) {
        String str;
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("drawType", Integer.valueOf(drawType));
        arrayMap.put("recordId", Integer.valueOf(rrid));
        try {
            str = SignCode.getSign(arrayMap);
        } catch (Exception e) {
            e.printStackTrace();
            str = "";
        }
        arrayMap.clear();
        return str;
    }
}
