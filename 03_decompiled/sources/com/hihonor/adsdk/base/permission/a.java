package com.hihonor.adsdk.base.permission;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.common.f.f;
import com.hihonor.adsdk.common.f.r;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {
    private static final String hnadsb = "a";
    public static final String hnadsc = "PERMISSION_ACTIVITY_KEY";
    private final CopyOnWriteArrayList<String> hnadsa;

    public static class b {
        private static final a hnadsa = new a();

        private b() {
        }
    }

    public static a hnadsa() {
        return b.hnadsa;
    }

    private void hnadsb() {
        hnadsa(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"});
    }

    private a() {
        this.hnadsa = new CopyOnWriteArrayList<>();
        hnadsb();
    }

    private void hnadsa(@NonNull String str) {
        this.hnadsa.add(str);
    }

    public void hnadsb(@NonNull Context context) {
        String str = hnadsb;
        com.hihonor.adsdk.common.b.b.hnadsc(str, "request permissions from context.", new Object[0]);
        ArrayList<String> hnadsa = hnadsa(context);
        if (f.hnadsa((Collection<?>) hnadsa)) {
            com.hihonor.adsdk.common.b.b.hnadsc(str, "notGrantPermissions is empty.", new Object[0]);
        } else {
            hnadsa(context, hnadsa(hnadsa));
        }
    }

    private void hnadsa(@NonNull String[] strArr) {
        for (String str : strArr) {
            hnadsa(str);
        }
    }

    private ArrayList<String> hnadsa(Context context) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsb, "get permissions.", new Object[0]);
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<String> it = this.hnadsa.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (r.hnadsa(context, next)) {
                com.hihonor.adsdk.common.b.b.hnadsc(hnadsb, "GrantPermission: " + next, new Object[0]);
            } else {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    private void hnadsa(@NonNull Context context, String[] strArr) {
        try {
            String str = hnadsb;
            com.hihonor.adsdk.common.b.b.hnadsc(str, "request permissions reserve start.", new Object[0]);
            Intent intent = new Intent(context, (Class<?>) PermissionActivity.class);
            intent.addFlags(268435456);
            intent.putExtra(hnadsc, strArr);
            context.startActivity(intent);
            com.hihonor.adsdk.common.b.b.hnadsc(str, "request permissions reserve finish.", new Object[0]);
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsb, "request permissions reserve exception. msg is " + e.getMessage(), new Object[0]);
        }
    }

    private String[] hnadsa(ArrayList<String> arrayList) {
        String str = hnadsb;
        com.hihonor.adsdk.common.b.b.hnadsc(str, "get request permissions string arr.", new Object[0]);
        if (f.hnadsa((Collection<?>) arrayList)) {
            com.hihonor.adsdk.common.b.b.hnadsc(str, "finalPermissions is empty.", new Object[0]);
            return new String[0];
        }
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            String str2 = arrayList.get(i);
            if (str2 != null) {
                strArr[i] = str2;
            }
        }
        return strArr;
    }
}
