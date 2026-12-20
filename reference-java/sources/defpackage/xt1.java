package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.Objects;
import org.mozilla.javascript.Parser;

/* loaded from: classes2.dex */
public final class xt1 extends oJAT1m {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ IBinder ETXmI;
    public final /* synthetic */ HashMap K9OlLG;
    public final /* synthetic */ int LyrUgTu;
    public final /* synthetic */ String QVd7WzeM;
    public final /* synthetic */ nz1 VqSO4Lt;
    public final /* synthetic */ Ads_rg0 wZgCypW;
    public final /* synthetic */ int yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public xt1(nz1 nz1Var, String str, String str2, IBinder iBinder, int i, int i2, Ads_rg0 rg0Var, HashMap hashMap) {
        super("com.google.android.play.core.hsdp.protocol.IHpoaServiceListener", 4);
        this.AAWjF6fH = str;
        this.QVd7WzeM = str2;
        this.ETXmI = iBinder;
        this.yzolvGg = i;
        this.LyrUgTu = i2;
        this.wZgCypW = rg0Var;
        this.K9OlLG = hashMap;
        Objects.requireNonNull(nz1Var);
        this.VqSO4Lt = nz1Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.oJAT1m
    public final boolean WAs82OgJ(Parcel parcel, int i) {
        final int i2 = 0;
        final int i3 = 1;
        if (i != 1) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) yl.f6rOkeW(parcel);
        yl.whjgU(parcel);
        int i4 = bundle.getInt("statusCode", 9270);
        if (i4 != 9281) {
            String str = this.QVd7WzeM;
            String str2 = this.AAWjF6fH;
            final nz1 nz1Var = this.VqSO4Lt;
            if (i4 != 9282) {
                switch (i4) {
                    case 9271:
                        bn bnVar = nz1Var.f6rOkeW;
                        if (bnVar != null) {
                            final Bundle bundle2 = new Bundle();
                            bundle2.putString("appId", str2);
                            bundle2.putString("callerId", str);
                            bundle2.putBinder("windowToken", this.ETXmI);
                            bundle2.putInt("clientWindowWidthPx", this.yzolvGg);
                            bundle2.putInt("clientWindowHeightPx", this.LyrUgTu);
                            bnVar.ETXmI(new Runnable() { // from class: yj1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i5 = i2;
                                    Bundle bundle3 = bundle2;
                                    nz1 nz1Var2 = nz1Var;
                                    switch (i5) {
                                        case 0:
                                            try {
                                                bn bnVar2 = nz1Var2.f6rOkeW;
                                                if (bnVar2 == null) {
                                                    throw null;
                                                }
                                                am amVar = (am) ((IInterface) bnVar2.rj2oTU);
                                                if (amVar == null) {
                                                    return;
                                                }
                                                nAvv74nk navv74nk = (nAvv74nk) amVar;
                                                Parcel rinpGNjq6 = navv74nk.rinpGNjq6();
                                                int i6 = yl.f6rOkeW;
                                                rinpGNjq6.writeInt(1);
                                                bundle3.writeToParcel(rinpGNjq6, 0);
                                                navv74nk.oi1me3gJ(rinpGNjq6, 2);
                                                return;
                                            } catch (RemoteException unused) {
                                                return;
                                            }
                                        default:
                                            try {
                                                bn bnVar3 = nz1Var2.f6rOkeW;
                                                if (bnVar3 == null) {
                                                    throw null;
                                                }
                                                am amVar2 = (am) ((IInterface) bnVar3.rj2oTU);
                                                if (amVar2 == null) {
                                                    return;
                                                }
                                                nAvv74nk navv74nk2 = (nAvv74nk) amVar2;
                                                Parcel rinpGNjq62 = navv74nk2.rinpGNjq6();
                                                int i7 = yl.f6rOkeW;
                                                rinpGNjq62.writeInt(1);
                                                bundle3.writeToParcel(rinpGNjq62, 0);
                                                navv74nk2.oi1me3gJ(rinpGNjq62, 3);
                                                return;
                                            } catch (RemoteException unused2) {
                                                return;
                                            }
                                    }
                                }
                            });
                            return true;
                        }
                        break;
                    case 9272:
                        bn bnVar2 = nz1Var.f6rOkeW;
                        if (bnVar2 != null) {
                            bnVar2.O6GpiiET(new c7(bnVar2, i2));
                            return true;
                        }
                        break;
                    case 9273:
                    case 9274:
                    case 9275:
                    case 9276:
                        break;
                    case 9277:
                        bn bnVar3 = nz1Var.f6rOkeW;
                        if (bnVar3 != null) {
                            final Bundle bundle3 = new Bundle();
                            bundle3.putString("appId", str2);
                            bundle3.putString("callerId", str);
                            bnVar3.ETXmI(new Runnable() { // from class: yj1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i5 = i3;
                                    Bundle bundle32 = bundle3;
                                    nz1 nz1Var2 = nz1Var;
                                    switch (i5) {
                                        case 0:
                                            try {
                                                bn bnVar22 = nz1Var2.f6rOkeW;
                                                if (bnVar22 == null) {
                                                    throw null;
                                                }
                                                am amVar = (am) ((IInterface) bnVar22.rj2oTU);
                                                if (amVar == null) {
                                                    return;
                                                }
                                                nAvv74nk navv74nk = (nAvv74nk) amVar;
                                                Parcel rinpGNjq6 = navv74nk.rinpGNjq6();
                                                int i6 = yl.f6rOkeW;
                                                rinpGNjq6.writeInt(1);
                                                bundle32.writeToParcel(rinpGNjq6, 0);
                                                navv74nk.oi1me3gJ(rinpGNjq6, 2);
                                                return;
                                            } catch (RemoteException unused) {
                                                return;
                                            }
                                        default:
                                            try {
                                                bn bnVar32 = nz1Var2.f6rOkeW;
                                                if (bnVar32 == null) {
                                                    throw null;
                                                }
                                                am amVar2 = (am) ((IInterface) bnVar32.rj2oTU);
                                                if (amVar2 == null) {
                                                    return;
                                                }
                                                nAvv74nk navv74nk2 = (nAvv74nk) amVar2;
                                                Parcel rinpGNjq62 = navv74nk2.rinpGNjq6();
                                                int i7 = yl.f6rOkeW;
                                                rinpGNjq62.writeInt(1);
                                                bundle32.writeToParcel(rinpGNjq62, 0);
                                                navv74nk2.oi1me3gJ(rinpGNjq62, 3);
                                                return;
                                            } catch (RemoteException unused2) {
                                                return;
                                            }
                                    }
                                }
                            });
                            return true;
                        }
                        break;
                    default:
                        Bundle bundle4 = new Bundle();
                        if (i4 == 9278) {
                            bundle4.putString("errorMessage", "HPOA internal error");
                        } else if (i4 == 9279) {
                            bundle4.putString("errorMessage", "HPOA authentication error");
                        } else if (i4 == 9280) {
                            bundle4.putString("errorMessage", "HPOA invalid parameter");
                        } else {
                            bundle4.putString("errorMessage", "HPOA unknown error");
                        }
                        this.wZgCypW.BeCsUfuE(bundle4);
                        bn bnVar4 = nz1Var.f6rOkeW;
                        if (bnVar4 != null) {
                            bnVar4.O6GpiiET(new c7(bnVar4, i2));
                            return true;
                        }
                        break;
                }
            } else {
                Activity activity = nz1Var.whjgU;
                String packageName = activity.getPackageName();
                HashMap hashMap = this.K9OlLG;
                Intent nRQYckxJL = EffectDef_lpDEzQ097.nRQYckxJL(str2, str, packageName, hashMap);
                nRQYckxJL.addFlags(536870912);
                if (activity.getPackageManager().resolveActivity(nRQYckxJL, Parser.ARGC_LIMIT) != null) {
                    activity.startActivityForResult(nRQYckxJL, 0);
                    return true;
                }
                activity.startActivity(EffectDef_lpDEzQ097.A05T2PMh(str2, str, hashMap));
            }
        }
        return true;
    }
}
