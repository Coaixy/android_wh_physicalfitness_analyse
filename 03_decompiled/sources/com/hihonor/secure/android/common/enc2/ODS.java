package com.hihonor.secure.android.common.enc2;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.obs.services.internal.Constants;
import com.umeng.analytics.pro.bm;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.codec.binary.Hex;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ODS {
    public ODS() {
        System.loadLibrary("ods");
    }

    private native byte[] getwbwkc(byte[] bArr, byte[] bArr2);

    public String getAkInfo(String str, String str2) {
        String str3;
        if (TextUtils.isEmpty(str)) {
            Log.e("ODS", "error： 0x010201");
            return null;
        }
        if (str2 == null || str2.length() <= 56 || str2.length() % 2 != 0) {
            Log.e("ODS", "error： 0x010202");
            return null;
        }
        try {
            byte[] bArr = getwbwkc(null, Hex.decodeHex(str2.toCharArray()));
            if (TextUtils.isEmpty(str) || bArr == null) {
                str3 = "error： 0x010401";
            } else {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, Constants.HMAC_SHA256_ALGORITHM);
                    Mac mac = Mac.getInstance(secretKeySpec.getAlgorithm());
                    mac.init(secretKeySpec);
                    return new String(Hex.encodeHex(mac.doFinal(str.getBytes(StandardCharsets.UTF_8))));
                } catch (InvalidKeyException | NoSuchAlgorithmException unused) {
                    str3 = "error： 0x010402";
                }
            }
            Log.e("ODS", str3);
            return null;
        } catch (DecoderException unused2) {
            Log.e("ODS", "error： 0x010203");
            return null;
        }
    }

    public String getDeviceInfoHash(Context context) {
        String str;
        String str2;
        String str3;
        String str4;
        if (context == null) {
            Log.e("ODS", "error： 0x010101");
            throw new Exception("context is null, not allowed！");
        }
        String str5 = Build.FINGERPRINT;
        String str6 = "";
        if (str5 != null) {
            Charset charset = StandardCharsets.UTF_8;
            str = new String(Base64.encodeBase64(str5.getBytes(charset)), charset);
        } else {
            str = "";
        }
        List<Sensor> sensorList = ((SensorManager) context.getSystemService(bm.ac)).getSensorList(-1);
        StringBuilder sb = new StringBuilder();
        Iterator<Sensor> it = sensorList.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(System.lineSeparator());
        }
        try {
            byte[] digest = MessageDigest.getInstance("SHA256").digest(sb.toString().getBytes(StandardCharsets.UTF_8));
            StringBuilder sb2 = new StringBuilder();
            for (byte b : digest) {
                sb2.append(Integer.toString((b & 255) + 256, 16).substring(1));
            }
            str2 = sb2.toString();
        } catch (NoSuchAlgorithmException unused) {
            Log.e("ODS", "error： 0x020101");
            str2 = null;
        }
        if (str2 != null) {
            Charset charset2 = StandardCharsets.UTF_8;
            str3 = new String(Base64.encodeBase64(str2.getBytes(charset2)), charset2);
        } else {
            str3 = "";
        }
        String string = Settings.Global.getString(context.getContentResolver(), bm.J);
        if (string != null) {
            Charset charset3 = StandardCharsets.UTF_8;
            str4 = new String(Base64.encodeBase64(string.getBytes(charset3)), charset3);
        } else {
            str4 = "";
        }
        String property = System.getProperty("os.version");
        if (property != null) {
            Charset charset4 = StandardCharsets.UTF_8;
            str6 = new String(Base64.encodeBase64(property.getBytes(charset4)), charset4);
        }
        String str7 = str + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + str3 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + str4 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + str6;
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str3) && TextUtils.isEmpty(str4) && TextUtils.isEmpty(str6)) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                Charset charset5 = StandardCharsets.UTF_8;
                return new String(Base64.encodeBase64(messageDigest.digest("['0','0','0','0','0','0','0','0','0','0','0','0','0','0','0','0']".getBytes(charset5))), charset5);
            } catch (NoSuchAlgorithmException unused2) {
                Log.e("ODS", "error： 0x010301");
                return null;
            }
        }
        try {
            MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
            Charset charset6 = StandardCharsets.UTF_8;
            return new String(Base64.encodeBase64(messageDigest2.digest(str7.getBytes(charset6))), charset6);
        } catch (NoSuchAlgorithmException unused3) {
            Log.e("ODS", "error： 0x010301");
            return null;
        }
    }
}
