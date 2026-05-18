package com.miui.zeus.landingpage.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import ijiami_1011.s.s.s;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c {
    public static void a(Intent intent, Context context) {
        ResolveInfo b;
        if (intent == null || intent.getScheme() == null || (b = b(intent, context)) == null) {
            return;
        }
        intent.setPackage(b.activityInfo.packageName);
    }

    public static ResolveInfo b(Intent intent, Context context) {
        PackageManager packageManager = context.getPackageManager();
        List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 64);
        if (queryIntentActivities.size() != 1) {
            ResolveInfo resolveInfo = null;
            if (queryIntentActivities.size() <= 1) {
                return null;
            }
            Collections.sort(queryIntentActivities, new ResolveInfo.DisplayNameComparator(packageManager));
            ResolveInfo resolveInfo2 = null;
            ResolveInfo resolveInfo3 = null;
            for (ResolveInfo resolveInfo4 : queryIntentActivities) {
                if (TextUtils.equals(resolveInfo4.activityInfo.packageName, s.d(new byte[]{84, 14, 88, Ascii.ETB, 85, 8, 5, Ascii.ETB, 93, 89, 83, 72, 85, 19, 90, 78, 71, 3, 19}, "7a594f"))) {
                    resolveInfo3 = resolveInfo4;
                } else if (TextUtils.equals(resolveInfo4.activityInfo.packageName, s.d(new byte[]{86, 14, 84, Ascii.EM, 75, 15, 0, 10, 95, 89, Ascii.EM, 11, 84, 19, 82, 82, 71}, "5a973f"))) {
                    resolveInfo2 = resolveInfo4;
                }
            }
            if (resolveInfo2 != null) {
                return resolveInfo2;
            }
            Iterator<ResolveInfo> it = queryIntentActivities.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ResolveInfo next = it.next();
                if (a(intent, next)) {
                    resolveInfo = next;
                    break;
                }
            }
            if (resolveInfo != null) {
                return resolveInfo;
            }
            if (resolveInfo3 != null) {
                return resolveInfo3;
            }
        }
        return queryIntentActivities.get(0);
    }

    public static boolean a(Intent intent, ResolveInfo resolveInfo) {
        Uri data = intent.getData();
        if (data != null && resolveInfo.filter.hasDataAuthority(data)) {
            Iterator<IntentFilter.AuthorityEntry> authoritiesIterator = resolveInfo.filter.authoritiesIterator();
            while (authoritiesIterator != null && authoritiesIterator.hasNext()) {
                if (TextUtils.equals(authoritiesIterator.next().getHost(), data.getHost())) {
                    return true;
                }
            }
        }
        return false;
    }
}
