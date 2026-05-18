package com.meizu.cloud.pushsdk.b;

import android.content.Context;
import android.content.Intent;
import com.meizu.cloud.pushsdk.PushManager;
import com.meizu.cloud.pushsdk.b.a;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.platform.message.BasicStatus;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    protected String f6491a;
    protected String b;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void c(Context context) {
        if (!c()) {
            com.meizu.cloud.pushsdk.f.a.b("BaseStrategy", "exec fail, mismatch condition");
            BasicStatus a2 = a();
            if (a2 != null) {
                a(context, a(a2));
                return;
            }
            return;
        }
        Intent[] b = b(context);
        if (b == null || b.length <= 0) {
            return;
        }
        for (Intent intent : b) {
            a(context, intent);
        }
    }

    public abstract BasicStatus a();

    public abstract String a(BasicStatus basicStatus);

    public boolean a(final Context context) {
        if (PushManager.isBrandMeizu()) {
            com.meizu.cloud.pushsdk.j.b.a().execute(new Runnable() { // from class: cb1
                @Override // java.lang.Runnable
                public final void run() {
                    a.this.c(context);
                }
            });
            return true;
        }
        com.meizu.cloud.pushsdk.f.a.b("BaseStrategy", "please invoke api on meizu device Build-in FlymeOS");
        return false;
    }

    public abstract String b();

    public void b(String str) {
        this.b = str;
    }

    public abstract Intent[] b(Context context);

    public abstract boolean c();

    public void a(Context context, String str) {
        try {
            Intent intent = new Intent();
            intent.addCategory(context.getPackageName());
            intent.setPackage(context.getPackageName());
            intent.setAction(PushConstants.PUSH_MESSAGE_ACTION);
            intent.putExtra("method", b());
            intent.putExtra(PushConstants.MESSAGE_VALUE, str);
            context.sendBroadcast(intent);
        } catch (Exception e) {
            com.meizu.cloud.pushsdk.f.a.b("BaseStrategy", "sendCallbackMessage error " + e.getMessage());
        }
    }

    public void a(Context context, Intent intent) {
        try {
            intent.setPackage(PushConstants.PUSH_PACKAGE_NAME);
            intent.setAction(PushConstants.PUSH_MANAGER_SERVICE_ACTION);
            context.startService(intent);
        } catch (Exception e) {
            com.meizu.cloud.pushsdk.f.a.b("BaseStrategy", "sendRequestMessage error " + e.getMessage());
        }
    }

    public void a(String str) {
        this.f6491a = str;
    }
}
