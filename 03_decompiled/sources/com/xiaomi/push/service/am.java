package com.xiaomi.push.service;

import android.content.Context;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.xiaomi.push.service.XMPushService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class am {

    /* renamed from: a, reason: collision with root package name */
    private static am f12353a;

    /* renamed from: a, reason: collision with other field name */
    private ConcurrentHashMap<String, HashMap<String, b>> f961a = new ConcurrentHashMap<>();

    /* renamed from: a, reason: collision with other field name */
    private List<a> f960a = new ArrayList();

    public interface a {
        void a();
    }

    public static class b {

        /* renamed from: a, reason: collision with other field name */
        public Context f962a;

        /* renamed from: a, reason: collision with other field name */
        Messenger f964a;

        /* renamed from: a, reason: collision with other field name */
        private XMPushService f966a;

        /* renamed from: a, reason: collision with other field name */
        public h f969a;

        /* renamed from: a, reason: collision with other field name */
        public String f970a;

        /* renamed from: a, reason: collision with other field name */
        public boolean f972a;

        /* renamed from: b, reason: collision with other field name */
        public String f973b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public String i;

        /* renamed from: a, reason: collision with other field name */
        c f968a = c.unbind;

        /* renamed from: a, reason: collision with root package name */
        private int f12354a = 0;

        /* renamed from: a, reason: collision with other field name */
        private final CopyOnWriteArrayList<a> f971a = new CopyOnWriteArrayList<>();
        c b = null;

        /* renamed from: b, reason: collision with other field name */
        private boolean f974b = false;

        /* renamed from: a, reason: collision with other field name */
        private XMPushService.c f965a = new XMPushService.c(this);

        /* renamed from: a, reason: collision with other field name */
        IBinder.DeathRecipient f963a = null;

        /* renamed from: a, reason: collision with other field name */
        final C1175b f967a = new C1175b();

        public interface a {
            void a(c cVar, c cVar2, int i);
        }

        /* renamed from: com.xiaomi.push.service.am$b$b, reason: collision with other inner class name */
        public class C1175b extends XMPushService.j {

            /* renamed from: a, reason: collision with other field name */
            String f975a;
            int b;

            /* renamed from: b, reason: collision with other field name */
            String f976b;
            int c;

            public C1175b() {
                super(0);
            }

            public XMPushService.j a(int i, int i2, String str, String str2) {
                this.b = i;
                this.c = i2;
                this.f976b = str2;
                this.f975a = str;
                return this;
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "notify job";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo462a() {
                if (b.this.a(this.b, this.c, this.f976b)) {
                    b.this.a(this.b, this.c, this.f975a, this.f976b);
                    return;
                }
                com.xiaomi.channel.commonutils.logger.b.b(" ignore notify client :" + b.this.g);
            }
        }

        public class c implements IBinder.DeathRecipient {

            /* renamed from: a, reason: collision with root package name */
            final Messenger f12357a;

            /* renamed from: a, reason: collision with other field name */
            final b f977a;

            public c(b bVar, Messenger messenger) {
                this.f977a = bVar;
                this.f12357a = messenger;
            }

            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                com.xiaomi.channel.commonutils.logger.b.b("peer died, chid = " + this.f977a.g);
                int i = 0;
                b.this.f966a.a(new XMPushService.j(i) { // from class: com.xiaomi.push.service.am.b.c.1
                    @Override // com.xiaomi.push.service.XMPushService.j
                    public String a() {
                        return "clear peer job";
                    }

                    @Override // com.xiaomi.push.service.XMPushService.j
                    /* renamed from: a */
                    public void mo462a() {
                        c cVar = c.this;
                        if (cVar.f12357a == cVar.f977a.f964a) {
                            com.xiaomi.channel.commonutils.logger.b.b("clean peer, chid = " + c.this.f977a.g);
                            c.this.f977a.f964a = null;
                        }
                    }
                }, 0L);
                if ("9".equals(this.f977a.g) && "com.xiaomi.xmsf".equals(b.this.f966a.getPackageName())) {
                    b.this.f966a.a(new XMPushService.j(i) { // from class: com.xiaomi.push.service.am.b.c.2
                        @Override // com.xiaomi.push.service.XMPushService.j
                        public String a() {
                            return "check peer job";
                        }

                        @Override // com.xiaomi.push.service.XMPushService.j
                        /* renamed from: a */
                        public void mo462a() {
                            am a2 = am.a();
                            b bVar = c.this.f977a;
                            if (a2.a(bVar.g, bVar.f973b).f964a == null) {
                                XMPushService xMPushService = b.this.f966a;
                                b bVar2 = c.this.f977a;
                                xMPushService.a(bVar2.g, bVar2.f973b, 2, null, null);
                            }
                        }
                    }, 60000L);
                }
            }
        }

        public b() {
        }

        public long a() {
            return (((long) ((Math.random() * 20.0d) - 10.0d)) + ((this.f12354a + 1) * 15)) * 1000;
        }

        public void b(a aVar) {
            this.f971a.remove(aVar);
        }

        public b(XMPushService xMPushService) {
            this.f966a = xMPushService;
            a(new a() { // from class: com.xiaomi.push.service.am.b.1
                @Override // com.xiaomi.push.service.am.b.a
                public void a(c cVar, c cVar2, int i) {
                    if (cVar2 == c.binding) {
                        b.this.f966a.a(b.this.f965a, 60000L);
                    } else {
                        b.this.f966a.b(b.this.f965a);
                    }
                }
            });
        }

        private boolean b(int i, int i2, String str) {
            return i != 1 ? i != 2 ? i == 3 && !"wait".equals(str) : this.f966a.m752c() : (this.f968a == c.binded || !this.f966a.m752c() || i2 == 21 || (i2 == 7 && "wait".equals(str))) ? false : true;
        }

        public String a(int i) {
            return i != 1 ? i != 2 ? i != 3 ? "unknown" : "KICK" : "CLOSE" : "OPEN";
        }

        public static String a(String str) {
            int lastIndexOf;
            return (TextUtils.isEmpty(str) || (lastIndexOf = str.lastIndexOf("/")) == -1) ? "" : str.substring(lastIndexOf + 1);
        }

        /* renamed from: a, reason: collision with other method in class */
        public void m783a() {
            try {
                Messenger messenger = this.f964a;
                if (messenger != null && this.f963a != null) {
                    messenger.getBinder().unlinkToDeath(this.f963a, 0);
                }
            } catch (Exception unused) {
            }
            this.b = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i, int i2, String str, String str2) {
            c cVar = this.f968a;
            this.b = cVar;
            if (i == 2) {
                this.f969a.a(this.f962a, this, i2);
                return;
            }
            if (i == 3) {
                this.f969a.a(this.f962a, this, str2, str);
                return;
            }
            if (i == 1) {
                boolean z = cVar == c.binded;
                if (!z && "wait".equals(str2)) {
                    this.f12354a++;
                } else if (z) {
                    this.f12354a = 0;
                    if (this.f964a != null) {
                        try {
                            this.f964a.send(Message.obtain(null, 16, this.f966a.f906a));
                        } catch (RemoteException unused) {
                        }
                    }
                }
                this.f969a.a(this.f966a, this, z, i2, str);
            }
        }

        public void a(Messenger messenger) {
            m783a();
            try {
                if (messenger == null) {
                    com.xiaomi.channel.commonutils.logger.b.b("peer linked with old sdk chid = " + this.g);
                } else {
                    this.f964a = messenger;
                    this.f974b = true;
                    this.f963a = new c(this, messenger);
                    messenger.getBinder().linkToDeath(this.f963a, 0);
                }
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.b("peer linkToDeath err: " + e.getMessage());
                this.f964a = null;
                this.f974b = false;
            }
        }

        public void a(a aVar) {
            this.f971a.add(aVar);
        }

        public void a(c cVar, int i, int i2, String str, String str2) {
            boolean z;
            Iterator<a> it = this.f971a.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next != null) {
                    next.a(this.f968a, cVar, i2);
                }
            }
            c cVar2 = this.f968a;
            if (cVar2 != cVar) {
                com.xiaomi.channel.commonutils.logger.b.m131a(String.format("update the client %7$s status. %1$s->%2$s %3$s %4$s %5$s %6$s", cVar2, cVar, a(i), an.a(i2), str, str2, this.g));
                this.f968a = cVar;
            }
            if (this.f969a == null) {
                com.xiaomi.channel.commonutils.logger.b.d("status changed while the client dispatcher is missing");
                return;
            }
            if (cVar == c.binding) {
                return;
            }
            int i3 = (this.b == null || !(z = this.f974b)) ? 0 : (this.f964a == null || !z) ? 10100 : 1000;
            this.f966a.b(this.f967a);
            if (b(i, i2, str2)) {
                a(i, i2, str, str2);
            } else {
                this.f966a.a(this.f967a.a(i, i2, str, str2), i3);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a(int i, int i2, String str) {
            boolean z;
            StringBuilder sb;
            c cVar = this.b;
            if (cVar == null || !(z = this.f974b)) {
                return true;
            }
            if (cVar == this.f968a) {
                sb = new StringBuilder(" status recovered, don't notify client:");
            } else {
                if (this.f964a != null && z) {
                    com.xiaomi.channel.commonutils.logger.b.b("Peer alive notify status to client:" + this.g);
                    return true;
                }
                sb = new StringBuilder("peer died, ignore notify ");
            }
            sb.append(this.g);
            com.xiaomi.channel.commonutils.logger.b.b(sb.toString());
            return false;
        }
    }

    public enum c {
        unbind,
        binding,
        binded
    }

    private am() {
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized int m775a() {
        return this.f961a.size();
    }

    public synchronized void b() {
        this.f960a.clear();
    }

    public synchronized b a(String str, String str2) {
        HashMap<String, b> hashMap = this.f961a.get(str);
        if (hashMap == null) {
            return null;
        }
        return hashMap.get(a(str2));
    }

    public static synchronized am a() {
        am amVar;
        synchronized (am.class) {
            try {
                if (f12353a == null) {
                    f12353a = new am();
                }
                amVar = f12353a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return amVar;
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int indexOf = str.indexOf("@");
        return indexOf > 0 ? str.substring(0, indexOf) : str;
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized ArrayList<b> m776a() {
        ArrayList<b> arrayList;
        arrayList = new ArrayList<>();
        Iterator<HashMap<String, b>> it = this.f961a.values().iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().values());
        }
        return arrayList;
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized Collection<b> m777a(String str) {
        if (this.f961a.containsKey(str)) {
            return ((HashMap) this.f961a.get(str).clone()).values();
        }
        return new ArrayList();
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized List<String> m778a(String str) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<HashMap<String, b>> it = this.f961a.values().iterator();
        while (it.hasNext()) {
            for (b bVar : it.next().values()) {
                if (str.equals(bVar.f970a)) {
                    arrayList.add(bVar.g);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized void m779a() {
        try {
            Iterator<b> it = m776a().iterator();
            while (it.hasNext()) {
                it.next().m783a();
            }
            this.f961a.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void a(Context context) {
        Iterator<HashMap<String, b>> it = this.f961a.values().iterator();
        while (it.hasNext()) {
            Iterator<b> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                it2.next().a(c.unbind, 1, 3, (String) null, (String) null);
            }
        }
    }

    public synchronized void a(Context context, int i) {
        Iterator<HashMap<String, b>> it = this.f961a.values().iterator();
        while (it.hasNext()) {
            Iterator<b> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                it2.next().a(c.unbind, 2, i, (String) null, (String) null);
            }
        }
    }

    public synchronized void a(a aVar) {
        this.f960a.add(aVar);
    }

    public synchronized void a(b bVar) {
        try {
            HashMap<String, b> hashMap = this.f961a.get(bVar.g);
            if (hashMap == null) {
                hashMap = new HashMap<>();
                this.f961a.put(bVar.g, hashMap);
            }
            hashMap.put(a(bVar.f973b), bVar);
            com.xiaomi.channel.commonutils.logger.b.m131a("add active client. " + bVar.f970a);
            Iterator<a> it = this.f960a.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized void m780a(String str) {
        try {
            HashMap<String, b> hashMap = this.f961a.get(str);
            if (hashMap != null) {
                Iterator<b> it = hashMap.values().iterator();
                while (it.hasNext()) {
                    it.next().m783a();
                }
                hashMap.clear();
                this.f961a.remove(str);
            }
            Iterator<a> it2 = this.f960a.iterator();
            while (it2.hasNext()) {
                it2.next().a();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized void m781a(String str, String str2) {
        try {
            HashMap<String, b> hashMap = this.f961a.get(str);
            if (hashMap != null) {
                b bVar = hashMap.get(a(str2));
                if (bVar != null) {
                    bVar.m783a();
                }
                hashMap.remove(a(str2));
                if (hashMap.isEmpty()) {
                    this.f961a.remove(str);
                }
            }
            Iterator<a> it = this.f960a.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
