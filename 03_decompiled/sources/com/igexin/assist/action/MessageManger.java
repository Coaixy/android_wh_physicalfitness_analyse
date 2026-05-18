package com.igexin.assist.action;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.igexin.assist.MessageBean;
import com.igexin.assist.control.AbstractPushManager;
import com.igexin.assist.sdk.AssistPushConsts;
import com.igexin.assist.util.AssistUtils;
import com.igexin.push.core.d;
import com.igexin.push.core.e;
import com.igexin.push.core.e.d;
import com.igexin.push.core.e.f;
import com.igexin.push.core.l;
import com.igexin.push.extension.mod.PushTaskBean;
import com.igexin.sdk.PushConsts;
import com.igexin.sdk.main.FeedbackImpl;
import com.igexin.sdk.message.GTTransmitMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class MessageManger {

    /* renamed from: a, reason: collision with root package name */
    private static final String f5922a = "Assist_MessageManger";
    private String b;

    /* renamed from: com.igexin.assist.action.MessageManger$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f5923a;
        final /* synthetic */ boolean b;
        final /* synthetic */ Context c;

        public AnonymousClass1(String str, boolean z, Context context) {
            this.f5923a = str;
            this.b = z;
            this.c = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (e.m.get()) {
                com.igexin.c.a.c.a.b(MessageManger.f5922a, "delay 1s save token = " + this.f5923a);
                MessageManger.b(this.f5923a, this.b);
                return;
            }
            Context context = this.c;
            if (context == null) {
                com.igexin.c.a.c.a.b(MessageManger.f5922a, " save token in SP ,but context is null " + this.f5923a);
                return;
            }
            d a2 = d.a(context);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("token", this.f5923a);
                jSONObject.put("isForce", this.b);
            } catch (JSONException e) {
                com.igexin.c.a.c.a.a(e);
            }
            a2.a(jSONObject);
        }
    }

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        MessageBean f5924a;

        public a(MessageBean messageBean) {
            this.f5924a = messageBean;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00b2 A[Catch: all -> 0x0032, TRY_LEAVE, TryCatch #0 {all -> 0x0032, blocks: (B:2:0x0000, B:4:0x0004, B:16:0x0054, B:18:0x0060, B:20:0x0070, B:22:0x0078, B:29:0x0082, B:31:0x008e, B:33:0x009e, B:35:0x00a6, B:40:0x00b2, B:42:0x0028, B:45:0x0035, B:48:0x003f), top: B:1:0x0000 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                r6 = this;
                com.igexin.assist.MessageBean r0 = r6.f5924a     // Catch: java.lang.Throwable -> L32
                if (r0 == 0) goto Lcd
                android.content.Context r0 = r0.getContext()     // Catch: java.lang.Throwable -> L32
                com.getui.gtc.base.GtcProvider.setContext(r0)     // Catch: java.lang.Throwable -> L32
                com.igexin.assist.MessageBean r0 = r6.f5924a     // Catch: java.lang.Throwable -> L32
                java.lang.String r0 = r0.getMessageType()     // Catch: java.lang.Throwable -> L32
                int r1 = r0.hashCode()     // Catch: java.lang.Throwable -> L32
                r2 = -1161803523(0xffffffffbac048fd, float:-0.001467019)
                r3 = 2
                r4 = 0
                r5 = 1
                if (r1 == r2) goto L3f
                r2 = -786701938(0xffffffffd11be18e, float:-4.1844007E10)
                if (r1 == r2) goto L35
                r2 = 110541305(0x696b9f9, float:5.669699E-35)
                if (r1 == r2) goto L28
                goto L49
            L28:
                java.lang.String r1 = "token"
                boolean r0 = r0.equals(r1)     // Catch: java.lang.Throwable -> L32
                if (r0 == 0) goto L49
                r0 = r4
                goto L4a
            L32:
                r0 = move-exception
                goto Lce
            L35:
                java.lang.String r1 = "payload"
                boolean r0 = r0.equals(r1)     // Catch: java.lang.Throwable -> L32
                if (r0 == 0) goto L49
                r0 = r5
                goto L4a
            L3f:
                java.lang.String r1 = "actions"
                boolean r0 = r0.equals(r1)     // Catch: java.lang.Throwable -> L32
                if (r0 == 0) goto L49
                r0 = r3
                goto L4a
            L49:
                r0 = -1
            L4a:
                if (r0 == 0) goto Lb2
                java.lang.String r1 = "PT"
                if (r0 == r5) goto L82
                if (r0 == r3) goto L54
                goto Lcd
            L54:
                com.igexin.assist.MessageBean r0 = r6.f5924a     // Catch: java.lang.Throwable -> L32
                java.lang.String r0 = r0.getStringMessage()     // Catch: java.lang.Throwable -> L32
                boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L32
                if (r0 != 0) goto Lcd
                com.igexin.assist.action.a r0 = new com.igexin.assist.action.a     // Catch: java.lang.Throwable -> L32
                r0.<init>()     // Catch: java.lang.Throwable -> L32
                com.igexin.assist.MessageBean r2 = r6.f5924a     // Catch: java.lang.Throwable -> L32
                r0.a(r2)     // Catch: java.lang.Throwable -> L32
                boolean r2 = r0.a(r5)     // Catch: java.lang.Throwable -> L32
                if (r2 == 0) goto Lcd
                java.lang.String r2 = r0.e     // Catch: java.lang.Throwable -> L32
                boolean r1 = r2.equals(r1)     // Catch: java.lang.Throwable -> L32
                if (r1 == 0) goto Lcd
                com.igexin.assist.MessageBean r1 = r6.f5924a     // Catch: java.lang.Throwable -> L32
                android.content.Context r1 = r1.getContext()     // Catch: java.lang.Throwable -> L32
                com.igexin.assist.action.MessageManger.a(r1, r0)     // Catch: java.lang.Throwable -> L32
                goto Lcd
            L82:
                com.igexin.assist.MessageBean r0 = r6.f5924a     // Catch: java.lang.Throwable -> L32
                java.lang.String r0 = r0.getStringMessage()     // Catch: java.lang.Throwable -> L32
                boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L32
                if (r0 != 0) goto Lcd
                com.igexin.assist.action.a r0 = new com.igexin.assist.action.a     // Catch: java.lang.Throwable -> L32
                r0.<init>()     // Catch: java.lang.Throwable -> L32
                com.igexin.assist.MessageBean r2 = r6.f5924a     // Catch: java.lang.Throwable -> L32
                r0.a(r2)     // Catch: java.lang.Throwable -> L32
                boolean r2 = r0.a(r4)     // Catch: java.lang.Throwable -> L32
                if (r2 == 0) goto Lb1
                java.lang.String r2 = r0.e     // Catch: java.lang.Throwable -> L32
                boolean r1 = r2.equals(r1)     // Catch: java.lang.Throwable -> L32
                if (r1 == 0) goto Lb1
                com.igexin.assist.action.MessageManger r1 = com.igexin.assist.action.MessageManger.this     // Catch: java.lang.Throwable -> L32
                com.igexin.assist.MessageBean r2 = r6.f5924a     // Catch: java.lang.Throwable -> L32
                android.content.Context r2 = r2.getContext()     // Catch: java.lang.Throwable -> L32
                com.igexin.assist.action.MessageManger.a(r1, r0, r2)     // Catch: java.lang.Throwable -> L32
            Lb1:
                return
            Lb2:
                com.igexin.assist.MessageBean r0 = r6.f5924a     // Catch: java.lang.Throwable -> L32
                java.lang.String r0 = r0.getStringMessage()     // Catch: java.lang.Throwable -> L32
                com.igexin.assist.MessageBean r1 = r6.f5924a     // Catch: java.lang.Throwable -> L32
                android.os.Bundle r1 = r1.extra     // Catch: java.lang.Throwable -> L32
                java.lang.String r2 = "isForce"
                boolean r1 = r1.getBoolean(r2)     // Catch: java.lang.Throwable -> L32
                com.igexin.assist.action.MessageManger r2 = com.igexin.assist.action.MessageManger.this     // Catch: java.lang.Throwable -> L32
                com.igexin.assist.MessageBean r3 = r6.f5924a     // Catch: java.lang.Throwable -> L32
                android.content.Context r3 = r3.getContext()     // Catch: java.lang.Throwable -> L32
                com.igexin.assist.action.MessageManger.a(r2, r3, r0, r1)     // Catch: java.lang.Throwable -> L32
            Lcd:
                return
            Lce:
                com.igexin.c.a.c.a.a(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.igexin.assist.action.MessageManger.a.run():void");
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final MessageManger f5925a = new MessageManger(0);

        private b() {
        }
    }

    private MessageManger() {
    }

    private static PushTaskBean a(com.igexin.assist.action.a aVar) {
        long currentTimeMillis = System.currentTimeMillis();
        PushTaskBean pushTaskBean = new PushTaskBean();
        pushTaskBean.setAppid(aVar.d);
        pushTaskBean.setMessageId(aVar.c);
        pushTaskBean.setTaskId(aVar.b);
        pushTaskBean.setId(String.valueOf(currentTimeMillis));
        pushTaskBean.setCurrentActionid(1);
        return pushTaskBean;
    }

    private static void b(Context context, com.igexin.assist.action.a aVar) {
        if (!e.m.get()) {
            AssistUtils.startGetuiService(context);
        }
        if (aVar == null) {
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = com.igexin.push.core.b.T;
        obtain.obj = aVar.f;
        Bundle bundle = new Bundle();
        bundle.putString("content", aVar.f);
        byte[] bArr = aVar.f5926a;
        if (bArr != null) {
            bundle.putByteArray(AssistPushConsts.MSG_TYPE_PAYLOAD, bArr);
        }
        obtain.setData(bundle);
        d.a.f6125a.a(obtain);
    }

    public static MessageManger getInstance() {
        return b.f5925a;
    }

    public void addMessage(MessageBean messageBean) {
        com.igexin.b.a.a().f5931a.execute(new a(messageBean));
    }

    public void feedbackPushMessage(Context context, com.igexin.assist.action.a aVar, String str) {
        try {
            if (e.m.get()) {
                FeedbackImpl feedbackImpl = FeedbackImpl.getInstance();
                long currentTimeMillis = System.currentTimeMillis();
                PushTaskBean pushTaskBean = new PushTaskBean();
                pushTaskBean.setAppid(aVar.d);
                pushTaskBean.setMessageId(aVar.c);
                pushTaskBean.setTaskId(aVar.b);
                pushTaskBean.setId(String.valueOf(currentTimeMillis));
                pushTaskBean.setCurrentActionid(1);
                feedbackImpl.feedbackMultiBrandMessageAction(pushTaskBean, str);
                return;
            }
            com.igexin.push.core.e.d a2 = com.igexin.push.core.e.d.a(context);
            long currentTimeMillis2 = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", String.valueOf(currentTimeMillis2));
            jSONObject.put("messageid", aVar.c);
            jSONObject.put("taskid", aVar.b);
            jSONObject.put("multaid", str);
            jSONObject.put("timestamp", String.valueOf(System.currentTimeMillis()));
            a2.a(aVar.b, jSONObject);
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
    }

    public String getBrandCode() {
        if (!TextUtils.isEmpty(this.b)) {
            return this.b;
        }
        AbstractPushManager abstractPushManager = com.igexin.assist.sdk.a.a().b;
        String brandCode = abstractPushManager == null ? "" : abstractPushManager.getBrandCode();
        this.b = brandCode;
        return brandCode;
    }

    public /* synthetic */ MessageManger(byte b2) {
        this();
    }

    public static /* synthetic */ void a(Context context, com.igexin.assist.action.a aVar) {
        if (!e.m.get()) {
            AssistUtils.startGetuiService(context);
        }
        Message obtain = Message.obtain();
        obtain.what = com.igexin.push.core.b.T;
        obtain.obj = aVar.f;
        Bundle bundle = new Bundle();
        bundle.putString("content", aVar.f);
        byte[] bArr = aVar.f5926a;
        if (bArr != null) {
            bundle.putByteArray(AssistPushConsts.MSG_TYPE_PAYLOAD, bArr);
        }
        obtain.setData(bundle);
        d.a.f6125a.a(obtain);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, boolean z) {
        a(str);
        if (!z) {
            try {
                if (str.equals(e.I)) {
                    return;
                }
            } catch (Exception e) {
                com.igexin.c.a.c.a.a(e);
                return;
            }
        }
        f.a().b(str);
        if (e.u) {
            com.igexin.c.a.c.a.b(f5922a, "online, send addphoneinfo");
            com.igexin.push.core.a.b.d().i();
        } else if (z) {
            f.a().c("");
        }
    }

    private void a(Context context, String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.igexin.c.a.c.a.e.a(f5922a, "other token = ".concat(String.valueOf(str)));
        if (e.m.get()) {
            b(str, z);
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new AnonymousClass1(str, z, context), 1000L);
        }
    }

    public static /* synthetic */ void a(MessageManger messageManger, Context context, String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.igexin.c.a.c.a.e.a(f5922a, "other token = ".concat(String.valueOf(str)));
        if (e.m.get()) {
            b(str, z);
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(messageManger.new AnonymousClass1(str, z, context), 1000L);
        }
    }

    public static /* synthetic */ void a(MessageManger messageManger, com.igexin.assist.action.a aVar, Context context) {
        if (context == null) {
            return;
        }
        try {
            com.igexin.push.core.e.d a2 = com.igexin.push.core.e.d.a(context);
            if (a2.a(aVar.b)) {
                messageManger.feedbackPushMessage(context, aVar, messageManger.getBrandCode() + "1");
                return;
            }
            a2.b(aVar.b);
            Bundle bundle = new Bundle();
            bundle.putInt("action", 10001);
            bundle.putSerializable(PushConsts.KEY_MESSAGE_DATA, new GTTransmitMessage(aVar.b, aVar.c, aVar.c + ":" + aVar.b, aVar.f5926a, false, true));
            l.a(context);
            l.a().a(bundle);
            messageManger.feedbackPushMessage(context, aVar, messageManger.getBrandCode() + "0");
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
    }

    private void a(com.igexin.assist.action.a aVar, Context context) {
        if (aVar == null || context == null) {
            return;
        }
        try {
            com.igexin.push.core.e.d a2 = com.igexin.push.core.e.d.a(context);
            if (a2.a(aVar.b)) {
                feedbackPushMessage(context, aVar, getBrandCode() + "1");
                return;
            }
            a2.b(aVar.b);
            Bundle bundle = new Bundle();
            bundle.putInt("action", 10001);
            bundle.putSerializable(PushConsts.KEY_MESSAGE_DATA, new GTTransmitMessage(aVar.b, aVar.c, aVar.c + ":" + aVar.b, aVar.f5926a, false, true));
            l.a(context);
            l.a().a(bundle);
            feedbackPushMessage(context, aVar, getBrandCode() + "0");
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
    }

    private static void a(String str) {
        try {
            l.a().a(str);
        } catch (Exception e) {
            com.igexin.c.a.c.a.a(e);
        }
    }
}
