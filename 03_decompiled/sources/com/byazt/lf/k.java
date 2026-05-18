package com.byazt.lf;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.ITTProvider;

@com.byazt.od.st(st = {0, 1, 1401, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {

    @com.byazt.od.st(st = {0, 1, 1401, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_ERROR})
    public static class ix extends com.byazt.ls.k implements st {
        public st st;

        public ix(st stVar) {
            this.st = stVar;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.byazt.ls.k
        public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
            T t = (T) 0;
            switch (i) {
                case -7999907:
                    return this.st != null ? (T) Integer.valueOf(update((Uri) pluginValueSet.objectValue(-7999921, Uri.class), (ContentValues) pluginValueSet.objectValue(-7999922, ContentValues.class), pluginValueSet.stringValue(-7999923, null), (String[]) pluginValueSet.objectValue(-7999924, String[].class))) : t;
                case -7999906:
                    return this.st != null ? (T) Integer.valueOf(delete((Uri) pluginValueSet.objectValue(-7999921, Uri.class), pluginValueSet.stringValue(-7999923, null), (String[]) pluginValueSet.objectValue(-7999924, String[].class))) : t;
                case -7999905:
                    if (this.st != null) {
                        return (T) insert((Uri) pluginValueSet.objectValue(-7999921, Uri.class), (ContentValues) pluginValueSet.objectValue(-7999922, ContentValues.class));
                    }
                    return null;
                case -7999904:
                    if (this.st != null) {
                        return (T) query((Uri) pluginValueSet.objectValue(-7999921, Uri.class), (String[]) pluginValueSet.objectValue(-7999922, String[].class), pluginValueSet.stringValue(-7999923, null), (String[]) pluginValueSet.objectValue(-7999924, String[].class), pluginValueSet.stringValue(-7999925, null));
                    }
                    return null;
                case -7999903:
                    if (this.st != null) {
                        return (T) getType((Uri) pluginValueSet.objectValue(-7999921, Uri.class));
                    }
                    return null;
                case -7999902:
                    init();
                    return null;
                case -7999901:
                    return (T) getTableName();
                case -7999900:
                    if (this.st != null) {
                        injectContext((Context) pluginValueSet.objectValue(-7999920, Context.class));
                    }
                    return null;
                default:
                    return null;
            }
        }

        @Override // com.byazt.lf.k.st
        public int delete(Uri uri, String str, String[] strArr) {
            st stVar = this.st;
            if (stVar != null) {
                return stVar.delete(uri, str, strArr);
            }
            return 0;
        }

        @Override // com.byazt.lf.k.st
        public String getTableName() {
            st stVar = this.st;
            if (stVar != null) {
                return stVar.getTableName();
            }
            return null;
        }

        @Override // com.byazt.lf.k.st
        public String getType(Uri uri) {
            st stVar = this.st;
            if (stVar != null) {
                return stVar.getType(uri);
            }
            return null;
        }

        @Override // com.byazt.lf.k.st
        public void init() {
            st stVar = this.st;
            if (stVar != null) {
                stVar.init();
            }
        }

        @Override // com.byazt.lf.k.st
        public void injectContext(Context context) {
            st stVar = this.st;
            if (stVar != null) {
                stVar.injectContext(context);
            }
        }

        @Override // com.byazt.lf.k.st
        public Uri insert(Uri uri, ContentValues contentValues) {
            st stVar = this.st;
            if (stVar != null) {
                return stVar.insert(uri, contentValues);
            }
            return null;
        }

        @Override // com.byazt.lf.k.st
        public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
            st stVar = this.st;
            if (stVar != null) {
                return stVar.query(uri, strArr, str, strArr2, str2);
            }
            return null;
        }

        @Override // com.byazt.lf.k.st
        public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
            st stVar = this.st;
            if (stVar != null) {
                return stVar.update(uri, contentValues, str, strArr);
            }
            return 0;
        }
    }

    @com.byazt.od.st(st = {0, 1, 1401, 242})
    public static class l implements ITTProvider, st {
        public st st;

        public l(st stVar) {
            this.st = stVar;
        }

        @Override // com.bytedance.sdk.openadsdk.ITTProvider, com.byazt.lf.k.st
        public int delete(Uri uri, String str, String[] strArr) {
            st stVar = this.st;
            if (stVar != null) {
                return stVar.delete(uri, str, strArr);
            }
            return 0;
        }

        @Override // com.bytedance.sdk.openadsdk.ITTProvider, com.byazt.lf.k.st
        public String getTableName() {
            st stVar = this.st;
            if (stVar != null) {
                return stVar.getTableName();
            }
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.ITTProvider, com.byazt.lf.k.st
        public String getType(Uri uri) {
            st stVar = this.st;
            if (stVar != null) {
                return stVar.getType(uri);
            }
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.ITTProvider, com.byazt.lf.k.st
        public void init() {
            st stVar = this.st;
            if (stVar != null) {
                stVar.init();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.ITTProvider, com.byazt.lf.k.st
        public void injectContext(Context context) {
            st stVar = this.st;
            if (stVar != null) {
                stVar.injectContext(context);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.ITTProvider, com.byazt.lf.k.st
        public Uri insert(Uri uri, ContentValues contentValues) {
            st stVar = this.st;
            if (stVar != null) {
                return stVar.insert(uri, contentValues);
            }
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.ITTProvider, com.byazt.lf.k.st
        public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
            st stVar = this.st;
            if (stVar != null) {
                return stVar.query(uri, strArr, str, strArr2, str2);
            }
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.ITTProvider, com.byazt.lf.k.st
        public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
            st stVar = this.st;
            if (stVar != null) {
                return stVar.update(uri, contentValues, str, strArr);
            }
            return 0;
        }
    }

    public interface st {
        int delete(Uri uri, String str, String[] strArr);

        String getTableName();

        String getType(Uri uri);

        void init();

        void injectContext(Context context);

        Uri insert(Uri uri, ContentValues contentValues);

        Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2);

        int update(Uri uri, ContentValues contentValues, String str, String[] strArr);
    }

    public static Object st(st stVar, Class cls, Bundle bundle) {
        if (st(bundle)) {
            return new ix(stVar);
        }
        if (st(cls)) {
            return new l(stVar);
        }
        return null;
    }

    public static boolean st(Class cls, Bundle bundle) {
        if (cls == null) {
            return false;
        }
        return st(cls) || st(bundle);
    }

    private static boolean st(Class cls) {
        return cls != null && "com.bytedance.sdk.openadsdk.ITTProvider".equals(cls.getName());
    }

    private static boolean st(Bundle bundle) {
        return bundle != null && bundle.getBoolean("proto2_ittprovider");
    }
}
