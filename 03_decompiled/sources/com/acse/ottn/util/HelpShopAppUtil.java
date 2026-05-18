package com.acse.ottn.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.acse.ottn.R;
import com.acse.ottn.h2;
import com.acse.ottn.i3;
import com.acse.ottn.n1;
import com.acse.ottn.n3;
import com.acse.ottn.o1;
import com.cdo.oaps.ad.p;
import com.tencent.mmkv.MMKV;
import java.io.ObjectStreamException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class HelpShopAppUtil {
    private static char[] hexCode = "0123456789ABCDEF".toCharArray();
    private static HelpShopAppUtil instance;
    private static Context mContext;

    private HelpShopAppUtil() {
    }

    private static String getAppIdFromMainfest(String str) {
        Bundle bundle;
        try {
            Context context = mContext;
            if (context == null) {
                return "S1_fa3451ccdb42c4383ce5dcd9ad74d919";
            }
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(mContext.getPackageName(), 128);
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                return bundle.getString(str);
            }
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Context getContext() {
        return mContext;
    }

    public static String getHmKey() {
        try {
            if (n3.a() == null) {
                return "S1_fa3451ccdb42c4383ce5dcd9ad74d919";
            }
            String e = n3.a().e("APP_KEY");
            if (TextUtils.isEmpty(e) || e == null) {
                e = getAppIdFromMainfest("APP_KEY");
                n3.a().b("APP_KEY", e);
            }
            h2.a("HelpShopAppUtil", "APP_KEY =" + e);
            return e;
        } catch (Exception e2) {
            h2.a("TAG", e2.getMessage());
            return "S1_fa3451ccdb42c4383ce5dcd9ad74d919";
        }
    }

    public static HelpShopAppUtil getInstance() {
        if (instance == null) {
            synchronized (HelpShopAppUtil.class) {
                try {
                    if (instance == null) {
                        instance = new HelpShopAppUtil();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    private static String getSessionId(String str) {
        byte[] bArr = new byte[0];
        try {
            bArr = MessageDigest.getInstance("MD5").digest(str.getBytes());
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        return printHexBinary(bArr);
    }

    private static void getWindowInfo() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) mContext.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        if (n3.a() != null) {
            n3.a().a("screenWidth", i);
            n3.a().a("screenHight", i2);
        }
    }

    public static void init(Context context) {
        mContext = context;
        MMKV.initialize(context);
        getWindowInfo();
        getHmKey();
    }

    public static void playVideo(Context context) {
        MediaPlayer create = MediaPlayer.create(context, R.raw.lucky_money);
        create.setVolume(0.3f, 0.3f);
        create.start();
    }

    private static String printHexBinary(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append(hexCode[(b >> 4) & 15]);
            sb.append(hexCode[b & 15]);
        }
        return sb.toString();
    }

    public static String randomSessionExID() {
        if (n3.a() == null) {
            return "";
        }
        String e = n3.a().e("sessionID");
        if (e != null && !"".equals(e)) {
            return e;
        }
        String substring = i3.c(String.valueOf((int) ((Math.random() * 9.9999999E7d) + 1.0d))).substring(0, 16);
        String replace = String.format("%32s", "0" + Long.toHexString(new Long(System.currentTimeMillis()).longValue()) + substring).replace(' ', 'f');
        n3.a().b("sessionID", replace);
        return replace;
    }

    public static String randomSessionNewID() {
        if (n3.a() == null) {
            return "";
        }
        String d = n1.a().d("sessionID");
        if (d != null && !"".equals(d)) {
            return d;
        }
        String substring = i3.c(String.valueOf((int) ((Math.random() * 9.9999999E7d) + 1.0d))).substring(0, 16);
        String replace = String.format("%32s", "0" + Long.toHexString(new Long(System.currentTimeMillis()).longValue()) + substring).replace(' ', 'f');
        n1.a().b("sessionID", replace);
        return replace;
    }

    private Object readResolve() throws ObjectStreamException {
        return instance;
    }

    public static String sessionExID() {
        if (n3.a() == null || n1.a() == null) {
            return "";
        }
        String d = n1.a().d("sessionID");
        if (TextUtils.isEmpty(d)) {
            String e = n3.a().e("sessionID");
            return TextUtils.isEmpty(e) ? randomSessionExID() : e;
        }
        n3.a().b("sessionID", d);
        n1.a().b("sessionID", "");
        return d;
    }

    public static String sessionID() {
        String d = n1.a().d("sessionID");
        return TextUtils.isEmpty(d) ? randomSessionNewID() : d;
    }

    public Long createRandomNumber() {
        if (n3.a() == null) {
            return 14400L;
        }
        if (n3.a().d("random_num") == 0) {
            n3.a().a("random_num", new Random().nextInt(p.j) + 10800);
        }
        return Long.valueOf(n3.a().d("random_num"));
    }

    public String getAppName() {
        return o1.c().b();
    }
}
