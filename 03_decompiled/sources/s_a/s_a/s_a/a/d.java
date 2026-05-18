package s_a.s_a.s_a.a;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import com.yfanads.android.model.YFAdError;
import s_a.s_a.s_a.c.h;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class d extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f12789a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(c cVar, Looper looper) {
        super(looper);
        this.f12789a = cVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        String str;
        StringBuilder sb;
        ServiceConnection serviceConnection;
        super.handleMessage(message);
        String string = message.getData().getString("IdType");
        int i = message.what;
        if (i == 1) {
            h.a("2017");
            c cVar = this.f12789a;
            if (!cVar.i && cVar.f12787a == null) {
                sb = new StringBuilder();
                sb.append(this.f12789a.b);
                sb.append(" 1009");
                Log.e("IDHelper", sb.toString());
                h.a("2018");
            }
            try {
                String a2 = this.f12789a.a(string);
                c cVar2 = this.f12789a;
                cVar2.a(cVar2.h, string, a2);
                synchronized (this.f12789a.d) {
                    this.f12789a.d.notify();
                }
            } catch (RemoteException e) {
                e = e;
                str = YFAdError.ERROR_TOTAL_TIMEOUT;
                h.a(str, e);
                h.a("2018");
            } catch (Exception e2) {
                e = e2;
                str = "1054";
                h.a(str, e);
                h.a("2018");
            }
            h.a("2018");
        }
        if (i == 2) {
            c cVar3 = this.f12789a;
            synchronized (cVar3) {
                try {
                    try {
                        if (cVar3.f12787a != null) {
                            h.a("2019");
                            Context context = cVar3.h;
                            if (context != null && (serviceConnection = cVar3.e) != null) {
                                context.unbindService(serviceConnection);
                            }
                            cVar3.f12787a = null;
                        }
                    } catch (Exception e3) {
                        h.a("1010", e3);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (i != 3) {
            return;
        }
        h.a("2017");
        if (this.f12789a.f12787a == null) {
            sb = new StringBuilder();
            sb.append(this.f12789a.b);
            sb.append(" 1009");
            Log.e("IDHelper", sb.toString());
            h.a("2018");
        }
        try {
            this.f12789a.a(string);
            synchronized (this.f12789a.d) {
                this.f12789a.d.notify();
            }
        } catch (RemoteException e4) {
            e = e4;
            str = "1055";
            h.a(str, e);
            h.a("2018");
        } catch (Exception e5) {
            e = e5;
            str = "1056";
            h.a(str, e);
            h.a("2018");
        }
        h.a("2018");
    }
}
