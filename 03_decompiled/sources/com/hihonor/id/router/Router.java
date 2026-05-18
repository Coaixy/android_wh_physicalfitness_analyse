package com.hihonor.id.router;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.util.Log;
import com.yfanads.android.adx.core.TransparentActivity;
import java.util.concurrent.Executor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class Router {
    public static boolean bindService(Context context, Intent intent, int i, Executor executor, ServiceConnection serviceConnection) {
        if (context == null) {
            Log.e(TransparentActivity.TAG, "Invalid Context for binding service. ");
            return false;
        }
        if (intent == null) {
            Log.e(TransparentActivity.TAG, "Invalid Intent for binding service. ");
            return false;
        }
        if (serviceConnection == null) {
            Log.e(TransparentActivity.TAG, "Invalid ServiceConnection for binding service. ");
            return false;
        }
        ComponentName component = intent.getComponent();
        if (component == null) {
            Log.e(TransparentActivity.TAG, "Invalid componentName in Intent. ");
            return false;
        }
        String packageName = component.getPackageName();
        String className = component.getClassName();
        if (TextUtils.isEmpty(packageName)) {
            Log.e(TransparentActivity.TAG, "Unable to determine plugin from Intent. ");
            return false;
        }
        if (TextUtils.isEmpty(className)) {
            Log.e(TransparentActivity.TAG, "Unable to determine service from Intent. ");
            return false;
        }
        Bundle a2 = c.a(intent, serviceConnection, i, executor);
        Uri build = new Uri.Builder().scheme("content").authority("com.hihonor.id.router.routercontentprovider").build();
        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver == null) {
            Log.e(TransparentActivity.TAG, "Unable to get valid ContentResolver. ");
            return false;
        }
        try {
            Bundle call = contentResolver.call(build, "routeBindService", (String) null, a2);
            if (call == null) {
                return false;
            }
            return call.getBoolean("routeResult", false);
        } catch (IllegalArgumentException unused) {
            Log.e(TransparentActivity.TAG, "Unable to find RouterContentProvider. ");
            return false;
        } catch (Exception unused2) {
            Log.e(TransparentActivity.TAG, "Unexpected error occurred when binding service. ");
            return false;
        }
    }

    public static int delete(Context context, Uri uri, Bundle bundle) {
        String str;
        int delete;
        if (Build.VERSION.SDK_INT < 30) {
            return 0;
        }
        if (context == null) {
            str = "Invalid context for deleting. ";
        } else if (uri == null) {
            str = "Invalid uri for deleting. ";
        } else {
            Uri a2 = c.a(uri);
            if (a2 == null) {
                str = "Unable to build valid uri for deleting. ";
            } else {
                ContentResolver contentResolver = context.getContentResolver();
                if (contentResolver == null) {
                    str = "Unable to get valid ContentResolver. ";
                } else {
                    try {
                        delete = contentResolver.delete(a2, bundle);
                        return delete;
                    } catch (IllegalArgumentException unused) {
                        str = "Unable to find RouterContentProvider. ";
                    } catch (Exception unused2) {
                        str = "Unexpected error occurred when deleting. ";
                    }
                }
            }
        }
        Log.e(TransparentActivity.TAG, str);
        return 0;
    }

    public static Uri insert(Context context, Uri uri, ContentValues contentValues) {
        String str;
        if (context == null) {
            str = "Invalid context for inserting. ";
        } else if (uri == null) {
            str = "Invalid uri for inserting. ";
        } else {
            Uri a2 = c.a(uri);
            if (a2 == null) {
                str = "Unable to build valid uri for inserting. ";
            } else {
                ContentResolver contentResolver = context.getContentResolver();
                if (contentResolver == null) {
                    str = "Unable to get valid ContentResolver. ";
                } else {
                    try {
                        return contentResolver.insert(a2, contentValues);
                    } catch (IllegalArgumentException unused) {
                        str = "Unable to find RouterContentProvider. ";
                    } catch (Exception unused2) {
                        str = "Unexpected error occurred when inserting. ";
                    }
                }
            }
        }
        Log.e(TransparentActivity.TAG, str);
        return null;
    }

    public static boolean isNeedUpdate(Context context, String str) {
        if (context == null) {
            Log.e(TransparentActivity.TAG, "Invalid Context for isNeedUpdate. ");
            return false;
        }
        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver == null) {
            Log.e(TransparentActivity.TAG, "Unable to get valid ContentResolver. ");
            return false;
        }
        int i = c.c;
        try {
            Bundle call = contentResolver.call(new Uri.Builder().scheme("content").authority("com.hihonor.id.router.routercontentprovider").build(), "queryUpdate", str, (Bundle) null);
            if (call == null) {
                return false;
            }
            return call.getBoolean("routeResult", false);
        } catch (IllegalArgumentException unused) {
            Log.e(TransparentActivity.TAG, "Unable to find RouterContentProvider. ");
            return false;
        } catch (Exception unused2) {
            Log.e(TransparentActivity.TAG, "Unexpected error occurred when binding service. ");
            return false;
        }
    }

    public static Cursor query(Context context, Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal) {
        String str;
        if (context == null) {
            str = "Invalid context for querying. ";
        } else if (uri == null) {
            str = "Invalid uri for querying. ";
        } else {
            Uri a2 = c.a(uri);
            if (a2 == null) {
                str = "Unable to build valid uri for querying. ";
            } else {
                ContentResolver contentResolver = context.getContentResolver();
                if (contentResolver == null) {
                    str = "Unable to get valid ContentResolver. ";
                } else {
                    try {
                        return contentResolver.query(a2, strArr, bundle, cancellationSignal);
                    } catch (IllegalArgumentException unused) {
                        str = "Unable to find RouterContentProvider. ";
                    } catch (Exception unused2) {
                        str = "Unexpected error occurred when querying. ";
                    }
                }
            }
        }
        Log.e(TransparentActivity.TAG, str);
        return null;
    }

    public static Bundle queryPluginVersion(Context context, String str) {
        if (context == null) {
            Log.e(TransparentActivity.TAG, "Invalid Context for calling RouterContentProvider. ");
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            Log.e(TransparentActivity.TAG, "Invalid pluginName for querying version. ");
            return null;
        }
        int i = c.c;
        Uri build = new Uri.Builder().scheme("content").authority("com.hihonor.id.router.routercontentprovider").build();
        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver == null) {
            Log.e(TransparentActivity.TAG, "Unable to get valid ContentResolver. ");
            return null;
        }
        try {
            return contentResolver.call(build, "queryPluginVersion", str, (Bundle) null);
        } catch (IllegalArgumentException unused) {
            Log.e(TransparentActivity.TAG, "Unable to find RouterContentProvider. ");
            return null;
        } catch (Exception unused2) {
            Log.e(TransparentActivity.TAG, "Unexpected error occurred when querying plugin version. ");
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int silentUpdate(android.content.Context r5, java.lang.String r6) {
        /*
            r0 = -1
            java.lang.String r1 = "Router"
            if (r5 != 0) goto Lb
            java.lang.String r5 = "Invalid Context for isNeedUpdate. "
        L7:
            android.util.Log.e(r1, r5)
            return r0
        Lb:
            android.content.ContentResolver r5 = r5.getContentResolver()
            if (r5 != 0) goto L14
            java.lang.String r5 = "Unable to get valid ContentResolver. "
            goto L7
        L14:
            int r2 = com.hihonor.id.router.c.c
            android.net.Uri$Builder r2 = new android.net.Uri$Builder
            r2.<init>()
            java.lang.String r3 = "content"
            android.net.Uri$Builder r2 = r2.scheme(r3)
            java.lang.String r3 = "com.hihonor.id.router.routercontentprovider"
            android.net.Uri$Builder r2 = r2.authority(r3)
            android.net.Uri r2 = r2.build()
            r3 = 0
            java.lang.String r4 = "silentUpdate"
            android.os.Bundle r3 = r5.call(r2, r4, r6, r3)     // Catch: java.lang.Exception -> L33 java.lang.IllegalArgumentException -> L39
            goto L3c
        L33:
            java.lang.String r5 = "Unexpected error occurred when binding service. "
        L35:
            android.util.Log.e(r1, r5)
            goto L3c
        L39:
            java.lang.String r5 = "Unable to find RouterContentProvider. "
            goto L35
        L3c:
            if (r3 != 0) goto L3f
            return r0
        L3f:
            java.lang.String r5 = "routeResult"
            int r5 = r3.getInt(r5, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.id.router.Router.silentUpdate(android.content.Context, java.lang.String):int");
    }

    public static int startActivity(Activity activity, Intent intent, Bundle bundle) {
        String str;
        if (activity == null) {
            str = "Empty activity in startActivity. ";
        } else if (intent == null) {
            str = "Empty intent in startActivity. ";
        } else {
            Intent a2 = c.a(intent);
            if (a2 != null) {
                try {
                    activity.startActivity(a2, bundle);
                    return -1;
                } catch (ActivityNotFoundException unused) {
                    Log.e(TransparentActivity.TAG, "Unable to find RouterActivity. ");
                    return 1001;
                } catch (Exception unused2) {
                    Log.e(TransparentActivity.TAG, "Unexpected error occurred in startActivity. ");
                    return 1002;
                }
            }
            str = "Unable to build valid intent for startActivity from Activity. ";
        }
        Log.e(TransparentActivity.TAG, str);
        return 1000;
    }

    public static int startActivityForResult(Activity activity, Intent intent, int i) {
        return startActivityForResult(activity, intent, i, null);
    }

    public static int startInstallGuideActivityForResult(Activity activity, String str, int i) {
        if (activity == null) {
            return 1000;
        }
        Intent intent = new Intent("com.hihonor.id.MMS_INSTALL_GUIDE");
        intent.setPackage("com.hihonor.id");
        intent.putExtra("pluginName", str);
        try {
            activity.startActivityForResult(intent, i);
            return -1;
        } catch (ActivityNotFoundException unused) {
            Log.e(TransparentActivity.TAG, "Unable to find RouterActivity. ");
            return 1001;
        } catch (Exception unused2) {
            Log.e(TransparentActivity.TAG, "Unexpected error occurred in startActivityForResult. ");
            return 1002;
        }
    }

    public static void unbindService(Context context, ServiceConnection serviceConnection) {
        String str;
        String str2;
        if (context == null) {
            str2 = "Invalid Context for unbinding service. ";
        } else if (serviceConnection == null) {
            str2 = "Invalid ServiceConnection for unbinding service. ";
        } else {
            Bundle a2 = c.a(serviceConnection);
            if (a2 != null) {
                Uri build = new Uri.Builder().scheme("content").authority("com.hihonor.id.router.routercontentprovider").build();
                ContentResolver contentResolver = context.getContentResolver();
                if (contentResolver == null) {
                    return;
                }
                try {
                    new StringBuilder("Route for unbind service result: ").append(contentResolver.call(build, "routeUnbindService", (String) null, a2).getBoolean("routeResult", false));
                    return;
                } catch (IllegalArgumentException unused) {
                    str = "Unable to find RouterContentProvider. ";
                    Log.e(TransparentActivity.TAG, str);
                    return;
                } catch (Exception unused2) {
                    str = "Unexpected error occurred when unbinding service. ";
                    Log.e(TransparentActivity.TAG, str);
                    return;
                }
            }
            str2 = "Unable to build valid bundle for unbinding service. ";
        }
        Log.e(TransparentActivity.TAG, str2);
    }

    public static int update(Context context, Uri uri, ContentValues contentValues, Bundle bundle) {
        String str;
        int update;
        if (Build.VERSION.SDK_INT < 30) {
            return 0;
        }
        if (context == null) {
            str = "Invalid context for updating. ";
        } else if (uri == null) {
            str = "Invalid uri for updating. ";
        } else {
            Uri a2 = c.a(uri);
            if (a2 == null) {
                str = "Unable to build valid uri for updating. ";
            } else {
                ContentResolver contentResolver = context.getContentResolver();
                if (contentResolver == null) {
                    str = "Unable to get valid ContentResolver. ";
                } else {
                    try {
                        update = contentResolver.update(a2, contentValues, bundle);
                        return update;
                    } catch (IllegalArgumentException unused) {
                        str = "Unable to find RouterContentProvider. ";
                    } catch (Exception unused2) {
                        str = "Unexpected error occurred when updating. ";
                    }
                }
            }
        }
        Log.e(TransparentActivity.TAG, str);
        return 0;
    }

    public static int delete(Context context, Uri uri, String str, String[] strArr) {
        String str2;
        if (context == null) {
            str2 = "Invalid context for deleting. ";
        } else if (uri == null) {
            str2 = "Invalid uri for deleting. ";
        } else {
            Uri a2 = c.a(uri);
            if (a2 == null) {
                str2 = "Unable to build valid uri for deleting. ";
            } else {
                ContentResolver contentResolver = context.getContentResolver();
                if (contentResolver == null) {
                    str2 = "Unable to get valid ContentResolver. ";
                } else {
                    try {
                        return contentResolver.delete(a2, str, strArr);
                    } catch (IllegalArgumentException unused) {
                        str2 = "Unable to find RouterContentProvider. ";
                    } catch (Exception unused2) {
                        str2 = "Unexpected error occurred when deleting. ";
                    }
                }
            }
        }
        Log.e(TransparentActivity.TAG, str2);
        return 0;
    }

    public static Uri insert(Context context, Uri uri, ContentValues contentValues, Bundle bundle) {
        String str;
        Uri insert;
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        if (context == null) {
            str = "Invalid context for inserting. ";
        } else if (uri == null) {
            str = "Invalid uri for inserting. ";
        } else {
            Uri a2 = c.a(uri);
            if (a2 == null) {
                str = "Unable to build valid uri for inserting. ";
            } else {
                ContentResolver contentResolver = context.getContentResolver();
                if (contentResolver == null) {
                    str = "Unable to get valid ContentResolver. ";
                } else {
                    try {
                        insert = contentResolver.insert(a2, contentValues, bundle);
                        return insert;
                    } catch (IllegalArgumentException unused) {
                        str = "Unable to find RouterContentProvider. ";
                    } catch (Exception unused2) {
                        str = "Unexpected error occurred when inserting. ";
                    }
                }
            }
        }
        Log.e(TransparentActivity.TAG, str);
        return null;
    }

    public static Cursor query(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return query(context, uri, strArr, str, strArr2, str2, null);
    }

    public static int startActivity(Context context, Intent intent) {
        return startActivity(context, intent, (Bundle) null);
    }

    public static int startActivityForResult(Activity activity, Intent intent, int i, Bundle bundle) {
        String str;
        if (activity == null) {
            str = "Invalid activity for startActivityForResult. ";
        } else if (intent == null) {
            str = "Invalid intent for startActivityForResult. ";
        } else {
            Intent a2 = c.a(intent);
            if (a2 != null) {
                a2.putExtra("routeForResult", true);
                try {
                    activity.startActivityForResult(a2, i, bundle);
                    return -1;
                } catch (ActivityNotFoundException unused) {
                    Log.e(TransparentActivity.TAG, "Unable to find RouterActivity. ");
                    return 1001;
                } catch (Exception unused2) {
                    Log.e(TransparentActivity.TAG, "Unexpected error occurred in startActivityForResult. ");
                    return 1002;
                }
            }
            str = "Unable to build valid intent for startActivityForResult. ";
        }
        Log.e(TransparentActivity.TAG, str);
        return 1000;
    }

    public static int update(Context context, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        String str2;
        if (context == null) {
            str2 = "Invalid context for updating. ";
        } else if (uri == null) {
            str2 = "Invalid uri for updating. ";
        } else {
            Uri a2 = c.a(uri);
            if (a2 == null) {
                str2 = "Unable to build valid uri for updating. ";
            } else {
                ContentResolver contentResolver = context.getContentResolver();
                if (contentResolver == null) {
                    str2 = "Unable to get valid ContentResolver. ";
                } else {
                    try {
                        return contentResolver.update(a2, contentValues, str, strArr);
                    } catch (IllegalArgumentException unused) {
                        str2 = "Unable to find RouterContentProvider. ";
                    } catch (Exception unused2) {
                        str2 = "Unexpected error occurred when updating. ";
                    }
                }
            }
        }
        Log.e(TransparentActivity.TAG, str2);
        return 0;
    }

    public static boolean bindService(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        return bindService(context, intent, i, null, serviceConnection);
    }

    public static Cursor query(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
        String str3;
        if (context == null) {
            str3 = "Invalid context for querying. ";
        } else if (uri == null) {
            str3 = "Invalid uri for querying. ";
        } else {
            Uri a2 = c.a(uri);
            if (a2 == null) {
                str3 = "Unable to build valid uri for querying. ";
            } else {
                ContentResolver contentResolver = context.getContentResolver();
                if (contentResolver == null) {
                    str3 = "Unable to get valid ContentResolver. ";
                } else {
                    try {
                        return contentResolver.query(a2, strArr, str, strArr2, str2, cancellationSignal);
                    } catch (IllegalArgumentException unused) {
                        str3 = "Unable to find RouterContentProvider. ";
                    } catch (Exception unused2) {
                        str3 = "Unexpected error occurred when querying. ";
                    }
                }
            }
        }
        Log.e(TransparentActivity.TAG, str3);
        return null;
    }

    public static int startActivity(Context context, Intent intent, Bundle bundle) {
        String str;
        if (context == null) {
            str = "Invalid context for startActivity. ";
        } else if (intent == null) {
            str = "Invalid intent for startActivity. ";
        } else {
            Intent a2 = c.a(intent);
            if (a2 != null) {
                a2.addFlags(268435456);
                try {
                    context.startActivity(a2, bundle);
                    return -1;
                } catch (ActivityNotFoundException unused) {
                    Log.e(TransparentActivity.TAG, "Unable to find RouterActivity. ");
                    return 1001;
                } catch (Exception unused2) {
                    Log.e(TransparentActivity.TAG, "Unexpected error occurred in startActivity. ");
                    return 1002;
                }
            }
            str = "Unable to build valid intent for startActivity from Context. ";
        }
        Log.e(TransparentActivity.TAG, str);
        return 1000;
    }
}
