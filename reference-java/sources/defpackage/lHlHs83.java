package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.room.MultiInstanceInvalidationService;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public final class lHlHs83 extends Binder implements IInterface {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;

    public lHlHs83(pvwaZB pvwazb) {
        this.AAWjF6fH = pvwazb;
        attachInterface(this, "com.google.android.gms.appset.internal.IAppSetIdCallback");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int i = this.ADIKda;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0011, code lost:
    
        if (super.onTransact(r7, r8, r9, r10) != false) goto L7;
     */
    @Override // android.os.Binder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        lm9pz lm9pzVar = null;
        lm9pz lm9pzVar2 = null;
        int i3 = 0;
        switch (this.ADIKda) {
            case 0:
                if (i >= 1 && i <= 16777215) {
                    parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
                }
                if (i == 1598968902) {
                    parcel2.writeString("androidx.room.IMultiInstanceInvalidationService");
                    return true;
                }
                if (i == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
                        if (queryLocalInterface == null || !(queryLocalInterface instanceof lm9pz)) {
                            lm9pzVar = new lm9pz();
                            lm9pzVar.ADIKda = readStrongBinder;
                        } else {
                            lm9pzVar = (lm9pz) queryLocalInterface;
                        }
                    }
                    String readString = parcel.readString();
                    lm9pzVar.getClass();
                    if (readString != null) {
                        MultiInstanceInvalidationService multiInstanceInvalidationService = (MultiInstanceInvalidationService) this.AAWjF6fH;
                        synchronized (multiInstanceInvalidationService.QVd7WzeM) {
                            try {
                                int i4 = multiInstanceInvalidationService.ADIKda + 1;
                                multiInstanceInvalidationService.ADIKda = i4;
                                if (multiInstanceInvalidationService.QVd7WzeM.register(lm9pzVar, Integer.valueOf(i4))) {
                                    multiInstanceInvalidationService.AAWjF6fH.put(Integer.valueOf(i4), readString);
                                    i3 = i4;
                                } else {
                                    multiInstanceInvalidationService.ADIKda--;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                }
                if (i == 2) {
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
                        if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof lm9pz)) {
                            lm9pzVar2 = new lm9pz();
                            lm9pzVar2.ADIKda = readStrongBinder2;
                        } else {
                            lm9pzVar2 = (lm9pz) queryLocalInterface2;
                        }
                    }
                    int readInt = parcel.readInt();
                    lm9pzVar2.getClass();
                    MultiInstanceInvalidationService multiInstanceInvalidationService2 = (MultiInstanceInvalidationService) this.AAWjF6fH;
                    synchronized (multiInstanceInvalidationService2.QVd7WzeM) {
                        multiInstanceInvalidationService2.QVd7WzeM.unregister(lm9pzVar2);
                    }
                    parcel2.writeNoException();
                    return true;
                }
                if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                int readInt2 = parcel.readInt();
                String[] createStringArray = parcel.createStringArray();
                createStringArray.getClass();
                MultiInstanceInvalidationService multiInstanceInvalidationService3 = (MultiInstanceInvalidationService) this.AAWjF6fH;
                synchronized (multiInstanceInvalidationService3.QVd7WzeM) {
                    try {
                        String str = (String) multiInstanceInvalidationService3.AAWjF6fH.get(Integer.valueOf(readInt2));
                        if (str == null) {
                            return true;
                        }
                        int beginBroadcast = multiInstanceInvalidationService3.QVd7WzeM.beginBroadcast();
                        while (true) {
                            YTWWO ytwwo = multiInstanceInvalidationService3.QVd7WzeM;
                            if (i3 >= beginBroadcast) {
                                ytwwo.finishBroadcast();
                                return true;
                            }
                            try {
                                Object broadcastCookie = ytwwo.getBroadcastCookie(i3);
                                broadcastCookie.getClass();
                                Integer num = (Integer) broadcastCookie;
                                int intValue = num.intValue();
                                String str2 = (String) multiInstanceInvalidationService3.AAWjF6fH.get(num);
                                if (readInt2 != intValue && str.equals(str2)) {
                                    try {
                                        ((lm9pz) multiInstanceInvalidationService3.QVd7WzeM.getBroadcastItem(i3)).vnhhF08tq(createStringArray);
                                    } catch (RemoteException unused) {
                                    }
                                }
                                i3++;
                            } catch (Throwable th2) {
                                multiInstanceInvalidationService3.QVd7WzeM.finishBroadcast();
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                break;
            default:
                if (i > 16777215) {
                    break;
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                if (i != 1) {
                    return false;
                }
                Parcelable.Creator<Status> creator = Status.CREATOR;
                int i5 = vl.f6rOkeW;
                Status createFromParcel = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                gm createFromParcel2 = parcel.readInt() == 0 ? null : gm.CREATOR.createFromParcel(parcel);
                sIi4PQFt sii4pqft = createFromParcel2 != null ? new sIi4PQFt(createFromParcel2.ADIKda, createFromParcel2.AAWjF6fH) : null;
                pvwaZB pvwazb = (pvwaZB) this.AAWjF6fH;
                if (createFromParcel.ADIKda <= 0) {
                    pvwazb.f6rOkeW(sii4pqft);
                } else {
                    pvwazb.f6rOkeW.LyrUgTu(createFromParcel.QVd7WzeM != null ? new KsCzd(createFromParcel) : new TXjpR0(createFromParcel));
                }
                return true;
        }
    }

    public lHlHs83(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.AAWjF6fH = multiInstanceInvalidationService;
        attachInterface(this, "androidx.room.IMultiInstanceInvalidationService");
    }
}
