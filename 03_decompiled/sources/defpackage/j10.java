package defpackage;

import com.zjwh.android_wh_physicalfitness.mvi.login.LoginActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class j10 implements Runnable {
    public final /* synthetic */ LoginActivity OooO00o;
    public final /* synthetic */ boolean OooO0O0;
    public final /* synthetic */ String OooO0OO;

    public /* synthetic */ j10(LoginActivity loginActivity, boolean z, String str) {
        this.OooO00o = loginActivity;
        this.OooO0O0 = z;
        this.OooO0OO = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LoginActivity.loginFailed$lambda$2(this.OooO00o, this.OooO0O0, this.OooO0OO);
    }
}
