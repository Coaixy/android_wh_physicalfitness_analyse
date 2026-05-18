package com.heytap.pictorial.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\rJ%\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/heytap/pictorial/sdk/PictorialSDK;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/os/ResultReceiver;", "resultReceiver", "", "dismissKeyGuard", "(Landroid/content/Context;Landroid/os/ResultReceiver;)V", "", "queryUnlock", "(Landroid/content/Context;)Z", "queryVerify", "", "appName", "verify", "(Landroid/content/Context;Ljava/lang/String;Landroid/os/ResultReceiver;)V", "Companion", "pictorial_sdk_debug"}, k = 1, mv = {1, 6, 0})
/* renamed from: com.heytap.pictorial.a.a, reason: from Kotlin metadata */
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class PictorialSDK {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f4928a = new a(null);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/heytap/pictorial/sdk/PictorialSDK$Companion;", "", "()V", "PROVIDER_URI", "", "RESULT_RECEIVER_KEY", "TAG", "isSupport", "", "context", "Landroid/content/Context;", "transResultReceiver", "Landroid/os/ResultReceiver;", "actualReceiver", "pictorial_sdk_debug"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* renamed from: com.heytap.pictorial.a.a$a */
    public static final class a {
        private a() {
        }

        @NotNull
        public final ResultReceiver a(@NotNull ResultReceiver actualReceiver) {
            Intrinsics.checkNotNullParameter(actualReceiver, "actualReceiver");
            Parcel obtain = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(obtain, "obtain()");
            actualReceiver.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            ResultReceiver receiverForSending = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            Intrinsics.checkNotNullExpressionValue(receiverForSending, "receiverForSending");
            return receiverForSending;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(@NotNull Context context) {
            PackageInfo packageInfo;
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                if (context.checkSelfPermission("oppo.permission.OPPO_COMPONENT_SAFE") != 0 && context.checkSelfPermission("com.oplus.permission.safe.SECURITY") != 0) {
                    return false;
                }
                try {
                    packageInfo = context.getPackageManager().getPackageInfo("com.heytap.pictorial", 0);
                } catch (Throwable unused) {
                    packageInfo = null;
                }
                if (packageInfo == null) {
                    packageInfo = context.getPackageManager().getPackageInfo("com.coloros.pictorial", 0);
                }
                if (packageInfo == null) {
                    return false;
                }
                Intrinsics.stringPlus("isSupport info code = ", Integer.valueOf(packageInfo.versionCode));
                return packageInfo.versionCode >= 500091500;
            } catch (Throwable th) {
                Intrinsics.stringPlus("isSupport Throwable ", th.getMessage());
                return false;
            }
        }
    }

    public final void a(@NotNull Context context, @NotNull ResultReceiver resultReceiver) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resultReceiver, "resultReceiver");
        Intent intent = new Intent();
        intent.setAction("com.heytap.pictorial.UnlockActivity");
        intent.putExtra("result_receiver", f4928a.a(resultReceiver));
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        context.startActivity(intent);
    }

    public final void a(@NotNull Context context, @NotNull String appName, @NotNull ResultReceiver resultReceiver) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(resultReceiver, "resultReceiver");
        Intent intent = new Intent();
        intent.putExtra("APP_NAME", appName);
        intent.setAction("com.heytap.pictorial.action.VerifyActivity");
        intent.putExtra("result_receiver", f4928a.a(resultReceiver));
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        context.startActivity(intent);
    }

    public final boolean a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Boolean bool = null;
            Bundle call = context.getContentResolver().call(Uri.parse("content://com.heytap.pictorial.data.provider.PictorialUIProvider"), "queryVerify", (String) null, (Bundle) null);
            if (call != null) {
                bool = Boolean.valueOf(call.getBoolean("queryVerifyResult"));
            }
            if (bool == null) {
                return true;
            }
            return bool.booleanValue();
        } catch (Throwable th) {
            Log.e("PictorialSDK", Intrinsics.stringPlus("error call queryVerify ", th.getMessage()));
            return true;
        }
    }
}
