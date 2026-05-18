package com.xiaomi.push;

import com.xiaomi.push.dq;
import com.xiaomi.push.fb;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class fa implements fk {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f12196a = false;

    /* renamed from: a, reason: collision with other field name */
    private fb f460a;

    /* renamed from: a, reason: collision with other field name */
    private SimpleDateFormat f463a = new SimpleDateFormat("hh:mm:ss aaa");

    /* renamed from: a, reason: collision with other field name */
    private a f459a = null;
    private a b = null;

    /* renamed from: a, reason: collision with other field name */
    private fe f461a = null;

    /* renamed from: a, reason: collision with other field name */
    private final String f462a = "[Slim] ";

    public class a implements fg, fl {

        /* renamed from: a, reason: collision with other field name */
        String f464a;

        /* renamed from: a, reason: collision with other field name */
        private boolean f465a;

        public a(boolean z) {
            this.f465a = z;
            this.f464a = z ? " RCV " : " Sent ";
        }

        @Override // com.xiaomi.push.fg
        public void a(es esVar) {
            StringBuilder sb;
            String str;
            if (fa.f12196a) {
                sb = new StringBuilder("[Slim] ");
                sb.append(fa.this.f463a.format(new Date()));
                sb.append(this.f464a);
                str = esVar.toString();
            } else {
                sb = new StringBuilder("[Slim] ");
                sb.append(fa.this.f463a.format(new Date()));
                sb.append(this.f464a);
                sb.append(" Blob [");
                sb.append(esVar.m473a());
                sb.append(",");
                sb.append(esVar.a());
                sb.append(",");
                sb.append(com.xiaomi.push.service.aj.a(esVar.e()));
                str = "]";
            }
            sb.append(str);
            com.xiaomi.channel.commonutils.logger.b.c(sb.toString());
            if (esVar == null || esVar.a() != 99999) {
                return;
            }
            String m473a = esVar.m473a();
            es esVar2 = null;
            if (!this.f465a) {
                if ("BIND".equals(m473a)) {
                    com.xiaomi.channel.commonutils.logger.b.m131a("build binded result for loopback.");
                    dq.d dVar = new dq.d();
                    dVar.a(true);
                    dVar.c("login success.");
                    dVar.b("success");
                    dVar.a("success");
                    es esVar3 = new es();
                    esVar3.a(dVar.m455a(), (String) null);
                    esVar3.a((short) 2);
                    esVar3.a(99999);
                    esVar3.a("BIND", (String) null);
                    esVar3.a(esVar.e());
                    esVar3.b((String) null);
                    esVar3.c(esVar.g());
                    esVar2 = esVar3;
                } else if (!"UBND".equals(m473a) && "SECMSG".equals(m473a)) {
                    es esVar4 = new es();
                    esVar4.a(99999);
                    esVar4.a("SECMSG", (String) null);
                    esVar4.c(esVar.g());
                    esVar4.a(esVar.e());
                    esVar4.a(esVar.m475a());
                    esVar4.b(esVar.f());
                    esVar4.a(esVar.m478a(com.xiaomi.push.service.am.a().a("99999", esVar.g()).h), (String) null);
                    esVar2 = esVar4;
                }
            }
            if (esVar2 != null) {
                for (Map.Entry<fg, fb.a> entry : fa.this.f460a.m498a().entrySet()) {
                    if (fa.this.f459a != entry.getKey()) {
                        entry.getValue().a(esVar2);
                    }
                }
            }
        }

        @Override // com.xiaomi.push.fg
        public void a(fp fpVar) {
            StringBuilder sb;
            String str;
            if (fa.f12196a) {
                sb = new StringBuilder("[Slim] ");
                sb.append(fa.this.f463a.format(new Date()));
                sb.append(this.f464a);
                sb.append(" PKT ");
                str = fpVar.mo514a();
            } else {
                sb = new StringBuilder("[Slim] ");
                sb.append(fa.this.f463a.format(new Date()));
                sb.append(this.f464a);
                sb.append(" PKT [");
                sb.append(fpVar.k());
                sb.append(",");
                sb.append(fpVar.j());
                str = "]";
            }
            sb.append(str);
            com.xiaomi.channel.commonutils.logger.b.c(sb.toString());
        }

        @Override // com.xiaomi.push.fl
        /* renamed from: a */
        public boolean mo323a(fp fpVar) {
            return true;
        }
    }

    public fa(fb fbVar) {
        this.f460a = fbVar;
        a();
    }

    private void a() {
        this.f459a = new a(true);
        this.b = new a(false);
        fb fbVar = this.f460a;
        a aVar = this.f459a;
        fbVar.a(aVar, aVar);
        fb fbVar2 = this.f460a;
        a aVar2 = this.b;
        fbVar2.b(aVar2, aVar2);
        this.f461a = new fe() { // from class: com.xiaomi.push.fa.1
            @Override // com.xiaomi.push.fe
            public void a(fb fbVar3) {
                com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + fa.this.f463a.format(new Date()) + " Connection started (" + fa.this.f460a.hashCode() + ")");
            }

            @Override // com.xiaomi.push.fe
            public void b(fb fbVar3) {
                com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + fa.this.f463a.format(new Date()) + " Connection reconnected (" + fa.this.f460a.hashCode() + ")");
            }

            @Override // com.xiaomi.push.fe
            public void a(fb fbVar3, int i, Exception exc) {
                com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + fa.this.f463a.format(new Date()) + " Connection closed (" + fa.this.f460a.hashCode() + ")");
            }

            @Override // com.xiaomi.push.fe
            public void a(fb fbVar3, Exception exc) {
                com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + fa.this.f463a.format(new Date()) + " Reconnection failed due to an exception (" + fa.this.f460a.hashCode() + ")");
                exc.printStackTrace();
            }
        };
    }
}
