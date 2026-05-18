package cn.fly.commons.eventrecoder;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.u;
import cn.fly.commons.v;
import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.PublicMemberKeeper;
import cn.fly.tools.utils.FileLocker;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.igexin.push.g.s;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.util.LinkedList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class EventRecorder implements PublicMemberKeeper {

    /* renamed from: a, reason: collision with root package name */
    private static File f1254a;
    private static FileOutputStream b;

    public static final synchronized void addBegin(String str, String str2) {
        synchronized (EventRecorder.class) {
            a(str + PPSLabelView.Code + str2 + " 0\n");
        }
    }

    public static final synchronized void addEnd(String str, String str2) {
        synchronized (EventRecorder.class) {
            a(str + PPSLabelView.Code + str2 + " 1\n");
        }
    }

    public static final synchronized String checkRecord(final String str) {
        synchronized (EventRecorder.class) {
            final LinkedList linkedList = new LinkedList();
            a(new u() { // from class: cn.fly.commons.eventrecoder.EventRecorder.3
                @Override // cn.fly.commons.u
                public boolean a(FileLocker fileLocker) {
                    int indexOf;
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(EventRecorder.f1254a), s.b));
                        for (String readLine = bufferedReader.readLine(); !TextUtils.isEmpty(readLine); readLine = bufferedReader.readLine()) {
                            String[] split = readLine.split(PPSLabelView.Code);
                            if (str.equals(split[0])) {
                                if ("0".equals(split[2])) {
                                    linkedList.add(split[1]);
                                } else if ("1".equals(split[2]) && (indexOf = linkedList.indexOf(split[1])) != -1) {
                                    linkedList.remove(indexOf);
                                }
                            }
                        }
                        bufferedReader.close();
                    } catch (Throwable th) {
                        FlyLog.getInstance().d(th);
                    }
                    return false;
                }
            });
            if (linkedList.size() <= 0) {
                return null;
            }
            return (String) linkedList.get(0);
        }
    }

    public static final synchronized void clear() {
        synchronized (EventRecorder.class) {
            a(new u() { // from class: cn.fly.commons.eventrecoder.EventRecorder.4
                @Override // cn.fly.commons.u
                public boolean a(FileLocker fileLocker) {
                    try {
                        EventRecorder.b.close();
                        EventRecorder.f1254a.delete();
                        File unused = EventRecorder.f1254a = new File(FlySDK.getContext().getFilesDir(), ".mrecord");
                        EventRecorder.f1254a.createNewFile();
                        FileOutputStream unused2 = EventRecorder.b = new FileOutputStream(EventRecorder.f1254a, true);
                        return false;
                    } catch (Throwable th) {
                        FlyLog.getInstance().w(th);
                        return false;
                    }
                }
            });
        }
    }

    public static final synchronized void prepare() {
        synchronized (EventRecorder.class) {
            a(new u() { // from class: cn.fly.commons.eventrecoder.EventRecorder.1
                @Override // cn.fly.commons.u
                public boolean a(FileLocker fileLocker) {
                    try {
                        File unused = EventRecorder.f1254a = new File(FlySDK.getContext().getFilesDir(), ".mrecord");
                        if (!EventRecorder.f1254a.exists()) {
                            EventRecorder.f1254a.createNewFile();
                        }
                        FileOutputStream unused2 = EventRecorder.b = new FileOutputStream(EventRecorder.f1254a, true);
                        return false;
                    } catch (Throwable th) {
                        FlyLog.getInstance().w(th);
                        return false;
                    }
                }
            });
        }
    }

    private static final void a(u uVar) {
        v.a(new File(FlySDK.getContext().getFilesDir(), v.f1289a), uVar);
    }

    private static final void a(final String str) {
        a(new u() { // from class: cn.fly.commons.eventrecoder.EventRecorder.2
            @Override // cn.fly.commons.u
            public boolean a(FileLocker fileLocker) {
                try {
                    EventRecorder.b.write(str.getBytes(s.b));
                    EventRecorder.b.flush();
                    return false;
                } catch (Throwable th) {
                    FlyLog.getInstance().w(th);
                    return false;
                }
            }
        });
    }
}
