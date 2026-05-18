package cn.fly.tools;

import cn.fly.commons.ac;
import cn.fly.tools.proguard.PublicMemberKeeper;
import cn.fly.tools.utils.i;
import java.util.ArrayList;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class MDP implements PublicMemberKeeper {

    /* renamed from: a, reason: collision with root package name */
    private static Object f1352a = new Object();

    public static Object get(String str, ArrayList<Object> arrayList) {
        return get(str, arrayList, false, 0);
    }

    private static Object a(String str, BlockingQueue blockingQueue) throws InterruptedException {
        return blockingQueue.poll(("gia".equals(str) || "gal".equals(str) || "gsl".equals(str) || "giafce".equals(str)) ? 30000 : "glctn".equals(str) ? 60000 : 3000, TimeUnit.MILLISECONDS);
    }

    public static Object get(String str, ArrayList<Object> arrayList, int i) {
        return get(str, arrayList, false, i);
    }

    public static Object get(String str, ArrayList<Object> arrayList, boolean z) {
        return get(str, arrayList, z, 0);
    }

    public static Object get(final String str, final ArrayList<Object> arrayList, boolean z, int i) {
        Object poll;
        if (z) {
            return cn.fly.tools.c.a.a(str, arrayList);
        }
        final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        ac.c.execute(new i() { // from class: cn.fly.tools.MDP.1
            @Override // cn.fly.tools.utils.i
            public void a() {
                Object a2 = cn.fly.tools.c.a.a(str, arrayList);
                if (a2 == null) {
                    a2 = MDP.f1352a;
                }
                linkedBlockingQueue.offer(a2);
            }
        });
        try {
            if (i <= 0) {
                poll = a(str, linkedBlockingQueue);
            } else {
                poll = linkedBlockingQueue.poll(i, TimeUnit.MILLISECONDS);
            }
            if (poll == f1352a) {
                return null;
            }
            return poll;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return null;
        }
    }
}
