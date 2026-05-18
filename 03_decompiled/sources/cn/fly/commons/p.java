package cn.fly.commons;

import com.mob.commons.MOBLINK;
import com.mob.commons.MOBPUSH;
import com.mob.commons.SECVERIFY;
import com.mob.commons.SHARESDK;
import com.mob.commons.SMSSDK;
import java.util.LinkedList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    public static final List<Object> f1281a;

    static {
        LinkedList linkedList = new LinkedList();
        f1281a = linkedList;
        try {
            linkedList.add(SHARESDK.class);
        } catch (Throwable unused) {
        }
        try {
            f1281a.add(SMSSDK.class);
        } catch (Throwable unused2) {
        }
        try {
            f1281a.add(MOBLINK.class);
        } catch (Throwable unused3) {
        }
        try {
            f1281a.add(MOBPUSH.class);
        } catch (Throwable unused4) {
        }
        try {
            f1281a.add(SECVERIFY.class);
        } catch (Throwable unused5) {
        }
        try {
            f1281a.add(FLYVERIFY.class);
        } catch (Throwable unused6) {
        }
    }
}
