package com.byazt.ur;

import android.annotation.SuppressLint;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.byazt.ur.k;
import com.byazt.yyx.sl;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.kuaishou.weapon.p0.t;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface l extends IInterface {

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ALGORITHM, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static abstract class st extends Binder implements l {
        public static String st = "";

        @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ALGORITHM, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_APKFILE})
        /* renamed from: com.byazt.ur.l$st$st, reason: collision with other inner class name */
        public static class C0290st implements l {
            public IBinder st;

            public C0290st(IBinder iBinder) {
                if (TextUtils.isEmpty(st.st)) {
                    JSONObject lg = sl.lg();
                    String unused = st.st = com.byazt.ho.l.st(lg.optString(t.k), lg.optString("s"));
                }
                this.st = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.st;
            }

            @Override // com.byazt.ur.l
            public void st(ix ixVar, k kVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(st.st);
                    if (ixVar != null) {
                        obtain.writeInt(1);
                        ixVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(kVar != null ? kVar.asBinder() : null);
                    this.st.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }
        }

        @Override // android.os.Binder
        @SuppressLint({"WrongConstant"})
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString(st);
                return true;
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(st);
            st(parcel.readInt() != 0 ? ix.CREATOR.createFromParcel(parcel) : null, k.st.st(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }

        public static l st(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(st);
            if (queryLocalInterface != null && (queryLocalInterface instanceof l)) {
                return (l) queryLocalInterface;
            }
            return new C0290st(iBinder);
        }
    }

    void st(ix ixVar, k kVar) throws RemoteException;
}
