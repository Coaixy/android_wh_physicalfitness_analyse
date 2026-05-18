package com.jd.ad.sdk.jad_kn;

import android.content.Context;
import android.os.Process;
import com.cdo.oaps.ad.Launcher;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.kuaishou.weapon.p0.an;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_cp {
    public static long jad_an;

    public static Boolean jad_an() {
        BufferedReader bufferedReader;
        String readLine;
        HashSet hashSet = new HashSet();
        StringBuilder jad_an2 = com.jd.ad.sdk.jad_bo.jad_bo.jad_an("/proc/");
        jad_an2.append(Process.myPid());
        jad_an2.append("/maps");
        try {
            bufferedReader = new BufferedReader(new FileReader(jad_an2.toString()));
        } catch (Exception e) {
            e.printStackTrace();
        }
        do {
            readLine = bufferedReader.readLine();
            if (readLine == null) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!str.contains("com.saurik.substrate") && !str.contains("XposedBridge.jar")) {
                    }
                    return Boolean.TRUE;
                }
                bufferedReader.close();
                return Boolean.FALSE;
            }
            if (!readLine.endsWith(".jar")) {
                if (readLine.endsWith(".so")) {
                }
            }
            hashSet.add(readLine.substring(readLine.lastIndexOf(PPSLabelView.Code) + 1));
        } while (!readLine.toLowerCase().contains("frida"));
        return Boolean.TRUE;
    }

    public static Boolean jad_an(Context context) {
        try {
            throw new Exception("Deteck hook");
        } catch (Exception e) {
            int i = 0;
            for (StackTraceElement stackTraceElement : e.getStackTrace()) {
                if (("com.saurik.substrate.MS$2".equals(stackTraceElement.getClassName()) && Launcher.Method.INVOKE_CALLBACK.equals(stackTraceElement.getMethodName())) || ((an.b.equals(stackTraceElement.getClassName()) && "main".equals(stackTraceElement.getMethodName())) || (an.b.equals(stackTraceElement.getClassName()) && "handleHookedMethod".equals(stackTraceElement.getMethodName())))) {
                    return Boolean.TRUE;
                }
                if ("com.android.internal.os.ZygoteInit".equals(stackTraceElement.getClassName()) && (i = i + 1) == 2) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        }
    }
}
