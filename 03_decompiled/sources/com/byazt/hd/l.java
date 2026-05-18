package com.byazt.hd;

import android.content.Context;
import android.content.pm.Signature;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;

@com.byazt.od.st(st = {0, 1, 874, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class l {
    public static HashMap<String, ArrayList<String>> st = new HashMap<>();

    private static Signature[] ix(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 64).signatures;
        } catch (Exception e) {
            ax.l(e.toString());
            return null;
        }
    }

    public static ArrayList<String> st(Context context, String str) {
        ArrayList<String> arrayList = null;
        if (context != null && str != null) {
            String packageName = context.getPackageName();
            if (packageName == null) {
                return null;
            }
            if (st.get(str) != null) {
                return st.get(str);
            }
            arrayList = new ArrayList<>();
            try {
                for (Signature signature : ix(context, packageName)) {
                    String str2 = "error!";
                    if ("MD5".equals(str)) {
                        str2 = st(signature, "MD5");
                    } else if ("SHA1".equals(str)) {
                        str2 = st(signature, "SHA1");
                    } else if ("SHA256".equals(str)) {
                        str2 = st(signature, "SHA256");
                    }
                    arrayList.add(str2);
                }
            } catch (Exception e) {
                ax.l(e.toString());
            }
            st.put(str, arrayList);
        }
        return arrayList;
    }

    public static String st(Context context) {
        StringBuilder sb = new StringBuilder();
        ArrayList<String> st2 = st(context, "SHA1");
        if (st2 != null && st2.size() != 0) {
            for (int i = 0; i < st2.size(); i++) {
                sb.append(st2.get(i));
                if (i < st2.size() - 1) {
                    sb.append(",");
                }
            }
        }
        return sb.toString();
    }

    private static String st(Signature signature, String str) {
        byte[] byteArray = signature.toByteArray();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            if (messageDigest == null) {
                return "error!";
            }
            byte[] digest = messageDigest.digest(byteArray);
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3).toUpperCase());
                sb.append(":");
            }
            return sb.substring(0, sb.length() - 1).toString();
        } catch (Exception e) {
            ax.l(e.toString());
            return "error!";
        }
    }
}
