package com.jd.ad.sdk.jad_qd;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.util.Log;
import com.jd.ad.sdk.jad_qd.jad_fs;
import com.jd.ad.sdk.jad_uh.jad_an;
import com.jd.ad.sdk.logger.Logger;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_er {
    public static int jad_an(Context context) {
        if (!jad_fs.jad_an.jad_an.jad_an("plugged")) {
            return -1;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), null, null);
            int intExtra = registerReceiver.getIntExtra("level", -1);
            int intExtra2 = registerReceiver.getIntExtra("plugged", -1);
            int intExtra3 = registerReceiver.getIntExtra("status", -1);
            jSONObject.put("level", intExtra);
            jSONObject.put("plugged", intExtra2);
            jSONObject.put("status", intExtra3);
        } catch (Exception e) {
            StringBuilder jad_an = com.jd.ad.sdk.jad_bo.jad_bo.jad_an("Exception while getBatteryInfo: ");
            jad_an.append(Log.getStackTraceString(e));
            Logger.d(jad_an.toString());
        }
        return jSONObject.optInt("plugged");
    }

    public static String jad_bo() {
        String str = "";
        if (!jad_fs.jad_an.jad_an.jad_an("hwModel")) {
            return "";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("hwModel", true)) {
            return jad_anVar.jad_dq("hwModel");
        }
        str = Build.DEVICE;
        jad_anVar.jad_bo("hwModel", str);
        return str;
    }

    public static String jad_cp() {
        String str = "";
        if (!jad_fs.jad_an.jad_an.jad_an("sysMemory")) {
            return "";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("sysMemory", true)) {
            return jad_anVar.jad_dq("sysMemory");
        }
        str = com.jd.ad.sdk.jad_fq.jad_er.jad_an();
        jad_anVar.jad_bo("sysMemory", str);
        return str;
    }

    public static String jad_an() {
        String str = "";
        if (!jad_fs.jad_an.jad_an.jad_an("board")) {
            return "";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("board", true)) {
            return (String) jad_anVar.jad_bo("board");
        }
        str = Build.BOARD;
        jad_anVar.jad_bo("board", str);
        return str;
    }

    public static String jad_bo(Context context) {
        String str = "";
        if (!jad_fs.jad_an.jad_an.jad_an("sysDiskSize")) {
            return "";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("sysDiskSize", true)) {
            str = jad_anVar.jad_dq("sysDiskSize");
        } else if (context != null) {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            str = String.valueOf(statFs.getBlockCount() * statFs.getBlockSize());
            jad_anVar.jad_bo("sysDiskSize", str);
        }
        return str;
    }
}
