package cn.fly.commons.c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import cn.fly.commons.c.h;
import cn.fly.commons.x;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class b extends h {
    public b(Context context) {
        super(context);
    }

    @Override // cn.fly.commons.c.h
    public Intent a() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(x.b("027bRcjceck3b4cjcj+ficWcbckcbFe^ccchIbe6chcbehcf@ii@cjciLh"), x.b("043b9cjceckLb1cjcj[fic[cbckcb2eXccch:beLchcbehcfGiiTcjciXh ckekWe*ccch*be7ddcbdkOe>ciccchAbe")));
        return intent;
    }

    @Override // cn.fly.commons.c.h
    public h.b a(IBinder iBinder) {
        h.b bVar = new h.b();
        bVar.f1214a = a(x.b("004 cj9cAchcb"), iBinder, x.b("044b:cjceck?b!cjcjAfic<cbckcb_e)ccchHbeAchcbehcfKiiXcjciDhUckddekFe6ccch8be?ddcbgb*cdc.di+e7ci"), 2, this.b);
        return bVar;
    }
}
