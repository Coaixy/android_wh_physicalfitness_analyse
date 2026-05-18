package com.oplus.instant.router.callback;

import android.database.Cursor;
import com.oplus.instant.router.g.f;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class Callback {

    public static class Response {
        public static final int DENIED = -8;
        public static final int FAIL = -4;
        public static final int SUCCESS = 1;
        public static final int UPDATE_CANCEL = -11;
        public static final String UPDATE_CANCEL_MESSAGE = "platform need update but user canceled";
        public static final int UPDATE_ERROR = -10;
        public static final String UPDATE_ERROR_MESSAGE = "platform need update but error occurred";
        public static final int UPDATE_SUCCESS = 10;
        public static final String UPDATE_SUCCESS_MESSAGE = "platform update success, please call request again";

        /* renamed from: a, reason: collision with root package name */
        int f7099a;
        String b;

        public int getCode() {
            return this.f7099a;
        }

        public String getMsg() {
            return this.b;
        }

        public void setCode(int i) {
            this.f7099a = i;
        }

        public void setMsg(String str) {
            this.b = str;
        }

        public String toString() {
            return this.f7099a + "#" + this.b;
        }
    }

    public abstract void onResponse(Response response);

    public void onResponse(Map<String, Object> map, Cursor cursor) {
        String str;
        Object obj;
        Map<String, Object> a2 = f.a(cursor);
        Response response = new Response();
        if (a2 == null || (obj = a2.get("code")) == null) {
            response.f7099a = -1;
            str = "fail to get response";
        } else {
            response.f7099a = ((Long) obj).intValue();
            str = (String) a2.get("msg");
        }
        response.b = str;
        onResponse(response);
    }
}
