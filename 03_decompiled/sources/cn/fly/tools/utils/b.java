package cn.fly.tools.utils;

import cn.fly.FlySDK;
import cn.fly.commons.a.l;
import cn.fly.commons.ae;
import cn.fly.commons.z;
import java.io.File;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1546a = l.a("003Pidelgg");
    private static final String b = l.a("005Mhdeeeefm)k");
    private static final String c = l.a("009!fgeeeeeiBd?eggjeiig");
    private static final String d = l.a("013Regelggei d5elegegelXf'gjeiig");

    public static synchronized boolean a() {
        synchronized (b.class) {
            try {
                File file = new File(new File(FlySDK.getContext().getFilesDir(), f1546a), d);
                if (!file.exists() || file.length() <= 0) {
                    return false;
                }
                File file2 = new File(FlySDK.getContext().getFilesDir(), b);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                FileUtils.copyFile(file, new File(file2, c));
                ae.b().a((ArrayList<String>) null);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized boolean b() {
        synchronized (b.class) {
            File file = new File(new File(FlySDK.getContext().getFilesDir(), l.a("007Midelgghm3gXekgj")), l.a("008CegelggeiedXiAeiig"));
            if (!file.exists() || file.length() <= 56320) {
                return false;
            }
            z.a().a(1);
            return true;
        }
    }
}
