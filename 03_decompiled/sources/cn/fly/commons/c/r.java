package cn.fly.commons.c;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import cn.fly.commons.c.h;
import cn.fly.tools.FlyLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class r extends h {
    public r(Context context) {
        super(context);
    }

    private void e() {
        try {
            Intent intent = new Intent();
            intent.setClassName(cn.fly.commons.m.a("012e4fmfhfnfhfefkfefnfhhkTf"), cn.fly.commons.m.a("033e)fmfhfnfhfefkfefnfhhkCf0fnhk4hJflfffk=eh:fnjehkFfUke9iBgn4hWflfffk<eh"));
            intent.setAction(cn.fly.commons.m.a("032e(fmfhfnhhfiNg:fnfhhkOf+fnDfek0fkfm,gJfnhk9kf;fl$k2fnhkYh^flfffk!eh"));
            intent.putExtra(cn.fly.commons.m.a("025e+fmfhfnhhfiJg'fnfhhk,f4fn=lf[fl5f)fhfnCl^gjgl^gf!fh%h"), this.b);
            intent.putExtra(cn.fly.commons.m.a("026e1fmfhfnhhfiWgIfnfhhk*fQfnYlf$flMfXfhfnflfi1g%fk>g!hkOhk"), true);
            this.f1212a.startService(intent);
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    @Override // cn.fly.commons.c.h
    public Intent a() {
        e();
        Intent intent = new Intent();
        intent.setClassName(cn.fly.commons.m.a("012e+fmfhfnfhfefkfefnfhhkQf"), cn.fly.commons.m.a("033e6fmfhfnfhfefkfefnfhhkGf.fnhk:h!flfffkAeh=fnjehk^fQggfegnFh1flfffkJeh"));
        intent.setAction(cn.fly.commons.m.a("033e5fmfhfnhhfiBgFfnfhhk-fSfn9fekYfkfm0g<fnhhfkVgAfe!kCfmfnhkVhYflfffkOeh"));
        intent.putExtra(cn.fly.commons.m.a("025e<fmfhfnhhfiJg!fnfhhk6fHfn<lf fl9f%fhfnRl'gjglPgfXfh>h"), this.b);
        return intent;
    }

    @Override // cn.fly.commons.c.h
    public h.b a(IBinder iBinder) {
        h.b bVar = new h.b();
        bVar.f1214a = a(cn.fly.commons.m.a("0046fm>f+fkfe"), iBinder, cn.fly.commons.m.a("026eUfmfhfnhhfi>g'fn!i7fkhhfnjehk+f7ggfegg_gkh>flgh%feh"), 3, new String[0]);
        return bVar;
    }
}
