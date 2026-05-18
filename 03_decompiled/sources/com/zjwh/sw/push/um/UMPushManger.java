package com.zjwh.sw.push.um;

import android.app.Application;
import android.content.Context;
import com.google.android.exoplayer2.util.MimeTypes;
import com.igexin.sdk.PushManager;
import com.igexin.sdk.Tag;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ'\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\u0011\"\u00020\u000e¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\fJ\u0016\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ'\u0010\u0019\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001a0\u0011\"\u00020\u001a¢\u0006\u0002\u0010\u001bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u001c"}, d2 = {"Lcom/zjwh/sw/push/um/UMPushManger;", "", "()V", "pushControl", "Lcom/zjwh/sw/push/um/IPushControl;", "getPushControl", "()Lcom/zjwh/sw/push/um/IPushControl;", "setPushControl", "(Lcom/zjwh/sw/push/um/IPushControl;)V", "deleteAlias", "", "context", "Landroid/content/Context;", PushConstants.SUB_ALIAS_STATUS_NAME, "", "deleteTags", "tags", "", "(Landroid/content/Context;[Ljava/lang/String;)V", "initPushSever", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "onAppStart", "preInit", "setAlias", "setTags", "Lcom/igexin/sdk/Tag;", "(Landroid/content/Context;[Lcom/igexin/sdk/Tag;)V", "push_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class UMPushManger {

    @NotNull
    public static final UMPushManger INSTANCE = new UMPushManger();

    @Nullable
    private static IPushControl pushControl;

    private UMPushManger() {
    }

    public final void deleteAlias(@NotNull Context context, @NotNull String alias) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(alias, "alias");
        PushManager.getInstance().unBindAlias(context, alias, false);
    }

    public final void deleteTags(@NotNull Context context, @NotNull String... tags) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tags, "tags");
    }

    @Nullable
    public final IPushControl getPushControl() {
        return pushControl;
    }

    public final void initPushSever(@NotNull Application application, @NotNull IPushControl pushControl2) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(pushControl2, "pushControl");
        PushManager.getInstance().initialize(application);
        pushControl = pushControl2;
    }

    public final void onAppStart(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void preInit(@NotNull Context application) {
        Intrinsics.checkNotNullParameter(application, "application");
        PushManager.getInstance().preInit(application);
        PushManager.getInstance().setImsiEnable(application, false);
        PushManager.getInstance().setMacEnable(application, false);
        PushManager.getInstance().setIccIdEnable(application, false);
        PushManager.getInstance().setSerialNumberEnable(application, false);
    }

    public final void setAlias(@NotNull Context context, @NotNull String alias) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(alias, "alias");
        PushManager.getInstance().bindAlias(context, alias);
    }

    public final void setPushControl(@Nullable IPushControl iPushControl) {
        pushControl = iPushControl;
    }

    public final void setTags(@NotNull Context context, @NotNull Tag... tags) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tags, "tags");
        PushManager.getInstance().setTag(context, tags, String.valueOf(System.currentTimeMillis()));
    }
}
