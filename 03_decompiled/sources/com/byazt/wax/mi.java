package com.byazt.wax;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 201, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class mi {
    public static ix<e> st = new ix<e>() { // from class: com.byazt.wax.mi.1
        @Override // com.byazt.wax.ix
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public e st(Object... objArr) {
            return new e((Context) objArr[0]);
        }
    };

    @AnyThread
    public static void st(@NonNull Context context) {
        st.ix(context).ix();
    }

    @WorkerThread
    public static String st(SharedPreferences sharedPreferences) {
        SystemClock.elapsedRealtime();
        return k.st(sharedPreferences);
    }

    @Nullable
    @WorkerThread
    public static Map<String, String> st(@NonNull Context context, @NonNull SharedPreferences sharedPreferences) {
        SystemClock.elapsedRealtime();
        e ix = st.ix(context);
        return ix.st(ix.st() instanceof sl ? 200 : 100);
    }

    @Nullable
    @AnyThread
    public static String st(@Nullable JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optString("id", null);
        }
        return null;
    }

    @AnyThread
    public static void st(@Nullable com.byazt.un.eb ebVar) {
        e.st(ebVar);
    }
}
