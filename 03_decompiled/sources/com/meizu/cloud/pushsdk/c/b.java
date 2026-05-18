package com.meizu.cloud.pushsdk.c;

import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.meizu.cloud.pushsdk.handler.MzPushMessage;
import com.meizu.cloud.pushsdk.response.data.MessageData;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private int f6494a;
    private String b = String.valueOf(-1);
    private String c = "";
    private String d = "";
    private int e = -1;
    private String f = "";

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public String f6495a;
        public String b;
        String c;

        public a(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (!jSONObject.isNull("code")) {
                    a(jSONObject.getString("code"));
                }
                if (!jSONObject.isNull("message")) {
                    b(jSONObject.getString("message"));
                }
                if (jSONObject.isNull("value")) {
                    return;
                }
                c(jSONObject.getString("value"));
            } catch (JSONException e) {
                com.meizu.cloud.pushsdk.f.a.b("SecurityMessageData", "covert json error " + e.getMessage());
            }
        }

        public String a() {
            return this.c;
        }

        public void b(String str) {
            this.b = str;
        }

        public void c(String str) {
            this.c = str;
        }

        public String toString() {
            return "PublicKeyStatus{code='" + this.f6495a + "', message='" + this.b + "', publicKey='" + this.c + "'}";
        }

        public void a(String str) {
            this.f6495a = str;
        }
    }

    public static boolean a(String str, MessageData messageData) {
        String str2;
        b a2 = a(str);
        com.meizu.cloud.pushsdk.f.a.c("SecurityMessageData", "securityMessageData " + a2);
        if (System.currentTimeMillis() / 1000 > a2.e()) {
            str2 = "message expire";
        } else if (!messageData.getTitle().contains(a2.f())) {
            str2 = "invalid title";
        } else if (!messageData.getContent().contains(a2.b())) {
            str2 = "invalid content";
        } else if (!String.valueOf(-1).equals(a2.d()) && !a2.d().equals(messageData.getTaskId())) {
            str2 = "invalid taskId";
        } else {
            if (a2.a() != -1) {
                int a3 = a2.a();
                if (a3 == 1) {
                    if (!messageData.getActivity().contains(a2.c())) {
                        str2 = "invalid click activity";
                    }
                    return true;
                }
                if (a3 == 2) {
                    if (!messageData.getWebUrl().contains(a2.c())) {
                        str2 = "invalid web url";
                    }
                    return true;
                }
                if (a3 == 3 && !MzPushMessage.fromMessage(messageData).getSelfDefineContentString().contains(a2.c())) {
                    str2 = "invalid self define";
                }
                return true;
            }
            str2 = "invalid click type";
        }
        com.meizu.cloud.pushsdk.f.a.b("SecurityMessageData", str2);
        return false;
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.f;
    }

    public String d() {
        return this.b;
    }

    public int e() {
        return this.f6494a;
    }

    public String f() {
        return this.c;
    }

    public String toString() {
        return "SecurityMessageData{timestamp=" + this.f6494a + ", taskId='" + this.b + "', title='" + this.c + "', content='" + this.d + "', clickType=" + this.e + ", params='" + this.f + "'}";
    }

    public int a() {
        return this.e;
    }

    public void b(String str) {
        this.d = str;
    }

    public void c(String str) {
        this.f = str;
    }

    public void d(String str) {
        this.b = str;
    }

    public void e(String str) {
        this.c = str;
    }

    public static String a(MessageData messageData) {
        return messageData.getNotificationCoreData().getSecurityEncryption();
    }

    public void b(int i) {
        this.f6494a = i;
    }

    private static b a(String str) {
        b bVar = new b();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.isNull(TtmlNode.TAG_TT)) {
                bVar.b(jSONObject.getInt(TtmlNode.TAG_TT));
            }
            if (!jSONObject.isNull("ti")) {
                bVar.d(jSONObject.getString("ti"));
            }
            if (!jSONObject.isNull("tl")) {
                bVar.e(jSONObject.getString("tl"));
            }
            if (!jSONObject.isNull("cont")) {
                bVar.b(jSONObject.getString("cont"));
            }
            if (!jSONObject.isNull(SocializeProtocolConstants.PROTOCOL_KEY_COMMENT_TEXT)) {
                bVar.a(jSONObject.getInt(SocializeProtocolConstants.PROTOCOL_KEY_COMMENT_TEXT));
            }
            if (!jSONObject.isNull("pm")) {
                bVar.c(jSONObject.getString("pm"));
            }
        } catch (Exception e) {
            com.meizu.cloud.pushsdk.f.a.b("SecurityMessageData", "parse decryptSign error " + e.getMessage());
        }
        return bVar;
    }

    public void a(int i) {
        this.e = i;
    }
}
