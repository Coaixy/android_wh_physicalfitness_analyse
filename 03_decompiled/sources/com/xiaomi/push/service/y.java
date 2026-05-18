package com.xiaomi.push.service;

import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class y {

    /* renamed from: a, reason: collision with root package name */
    private static Object f12424a = new Object();

    /* renamed from: a, reason: collision with other field name */
    private static Map<String, Queue<String>> f1069a = new HashMap();

    public static boolean a(XMPushService xMPushService, String str, String str2) {
        synchronized (f12424a) {
            try {
                SharedPreferences sharedPreferences = xMPushService.getSharedPreferences("push_message_ids", 0);
                Queue<String> queue = f1069a.get(str);
                if (queue == null) {
                    String[] split = sharedPreferences.getString(str, "").split(",");
                    LinkedList linkedList = new LinkedList();
                    for (String str3 : split) {
                        linkedList.add(str3);
                    }
                    f1069a.put(str, linkedList);
                    queue = linkedList;
                }
                if (queue.contains(str2)) {
                    return true;
                }
                queue.add(str2);
                if (queue.size() > 25) {
                    queue.poll();
                }
                String a2 = com.xiaomi.push.bc.a(queue, ",");
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putString(str, a2);
                edit.commit();
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
