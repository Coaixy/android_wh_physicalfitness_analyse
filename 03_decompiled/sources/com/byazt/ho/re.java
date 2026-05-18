package com.byazt.ho;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Process;
import android.telephony.TelephonyManager;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.acse.ottn.p3;
import com.byazt.hd.ax;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 296, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re {
    public static Boolean st;

    private static boolean eb() {
        String[] strArr = {st("2f7362696e2f7375"), st("2f73797374656d2f62696e2f7375"), st("2f73797374656d2f7862696e2f7375"), st("2f646174612f6c6f63616c2f7862696e2f7375"), st("2f646174612f6c6f63616c2f62696e2f7375"), st("2f73797374656d2f73642f7862696e2f7375"), st("2f73797374656d2f62696e2f6661696c736166652f7375"), st("2f646174612f6c6f63616c2f7375")};
        for (int i = 0; i < 8; i++) {
            if (new File(strArr[i]).exists()) {
                return true;
            }
        }
        return false;
    }

    public static boolean ix() {
        if (k() == 0) {
            return true;
        }
        return eb();
    }

    private static int k() {
        String str = null;
        try {
            Object invoke = Class.forName("android.os.SystemProperties").getMethod(p3.f, String.class).invoke(null, st("726f2e736563757265"));
            if (invoke != null) {
                str = (String) invoke;
            }
        } catch (Exception unused) {
        }
        return (str == null || !"0".equals(str)) ? 1 : 0;
    }

    public static boolean l(Context context) {
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        return registerReceiver != null && registerReceiver.getIntExtra("plugged", -1) == 2;
    }

    private static boolean re() {
        try {
            HashSet<String> hashSet = new HashSet();
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/maps"));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                if (readLine.endsWith(".so") || readLine.endsWith(".jar")) {
                    hashSet.add(readLine.substring(readLine.lastIndexOf(PPSLabelView.Code) + 1));
                }
            }
            bufferedReader.close();
            for (String str : hashSet) {
                if (str.contains(st("636f6d2e73617572696b2e737562737472617465")) || str.contains(st("58706f7365644272696467652e6a6172")) || str.contains(st("6c696273616e64686f6f6b2e656478702e736f"))) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean st() {
        Boolean bool = st;
        if (bool == null) {
            return true;
        }
        return bool.booleanValue();
    }

    @WorkerThread
    public static synchronized void st(@NonNull Context context) {
        synchronized (re.class) {
            try {
                if (st == null) {
                    st = Boolean.valueOf((ix() || ix(context) || l(context) || !k(context) || l() || eb(context)) ? false : true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean ix(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    @WorkerThread
    public static boolean l() {
        try {
            InetAddress.getByName(st("3132372e302e302e31"));
            new Socket(st("3132372e302e302e31"), Integer.parseInt(st("3237303432")));
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public static boolean k(Context context) {
        int simState;
        try {
            simState = ((TelephonyManager) context.getSystemService("phone")).getSimState();
        } catch (Throwable unused) {
        }
        return (simState == 1 || simState == 0) ? false : true;
    }

    private static String st(@NonNull String str) {
        return com.byazt.eox.re.st(str);
    }

    @WorkerThread
    public static boolean eb(Context context) {
        return re() || re(context);
    }

    private static boolean re(Context context) {
        List asList = Arrays.asList(st("64652e726f62762e616e64726f69642e78706f736564"), st("636f6d2e746f706a6f686e77752e6d616769736b"), st("696f2e76612e6578706f736564"), st("636f6d2e77696e642e636f74746572"), st("6f72672e6d656f776361742e656478706f7365642e6d616e61676572"), st("6d652e7765697368752e657870"), st("636f6d2e73617572696b2e737562737472617465"));
        PackageManager packageManager = context.getPackageManager();
        Iterator it = asList.iterator();
        while (it.hasNext()) {
            try {
            } catch (PackageManager.NameNotFoundException e) {
                ax.st(e);
            }
            if (packageManager.getPackageInfo((String) it.next(), 0) != null) {
                return true;
            }
        }
        return false;
    }
}
