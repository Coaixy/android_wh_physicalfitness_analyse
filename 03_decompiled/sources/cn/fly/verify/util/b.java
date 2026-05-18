package cn.fly.verify.util;

import android.text.TextUtils;
import cn.fly.commons.FLYVERIFY;
import cn.fly.tools.network.NetCommunicator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static volatile String f1646a;
    public static ExecutorService b = Executors.newSingleThreadExecutor();

    public static String a() {
        if (TextUtils.isEmpty(f1646a)) {
            f1646a = NetCommunicator.getDUID(new FLYVERIFY());
        }
        return f1646a;
    }
}
