package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.nativead.NativeAd;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public final class Ads_ol extends NativeAd {
    public final hg f6rOkeW;
    public final ArrayList whjgU = new ArrayList();
    public final ArrayList ezDzCv6 = new ArrayList();

    public Ads_ol(hg hgVar) {
        new AtomicLong();
        this.f6rOkeW = hgVar;
        try {
            List ezDzCv6 = hgVar.ezDzCv6();
            if (ezDzCv6 != null) {
                for (Object obj : ezDzCv6) {
                    jf kwUGX = obj instanceof IBinder ? Ads_we.kwUGX((IBinder) obj) : null;
                    if (kwUGX != null) {
                        this.whjgU.add(new Ads_rg0(kwUGX));
                    }
                }
            }
        } catch (RemoteException unused) {
            s90.l844Z();
        }
        try {
            List O6GpiiET = this.f6rOkeW.O6GpiiET();
            if (O6GpiiET != null) {
                for (Object obj2 : O6GpiiET) {
                    e20 kwUGX2 = obj2 instanceof IBinder ? Ads_ei0.kwUGX((IBinder) obj2) : null;
                    if (kwUGX2 != null) {
                        this.ezDzCv6.add(new x91(kwUGX2));
                    }
                }
            }
        } catch (RemoteException unused2) {
            s90.l844Z();
        }
        try {
            jf HFMOOd6dn = this.f6rOkeW.HFMOOd6dn();
            if (HFMOOd6dn != null) {
                try {
                    PXDHu f6rOkeW = HFMOOd6dn.f6rOkeW();
                    if (f6rOkeW != null) {
                    }
                } catch (RemoteException unused3) {
                    s90.l844Z();
                }
                try {
                    HFMOOd6dn.ul9uLJUM();
                } catch (RemoteException unused4) {
                    s90.l844Z();
                }
                try {
                    HFMOOd6dn.UgSSdblux();
                } catch (RemoteException unused5) {
                    s90.l844Z();
                }
                try {
                    HFMOOd6dn.ETXmI();
                } catch (RemoteException unused6) {
                    s90.l844Z();
                }
                try {
                    HFMOOd6dn.whjgU();
                } catch (RemoteException unused7) {
                    s90.l844Z();
                }
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.gUDwEioZs)).booleanValue()) {
                    try {
                        HFMOOd6dn.ezDzCv6();
                    } catch (RemoteException unused8) {
                    }
                }
            }
        } catch (RemoteException unused9) {
            s90.l844Z();
        }
        try {
            if (this.f6rOkeW.LyrUgTu() != null) {
                bf LyrUgTu = this.f6rOkeW.LyrUgTu();
                ArrayList arrayList = new ArrayList();
                try {
                    LyrUgTu.f6rOkeW();
                } catch (RemoteException unused10) {
                    s90.l844Z();
                }
                try {
                    ArrayList ul9uLJUM = LyrUgTu.ul9uLJUM();
                    int size = ul9uLJUM.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = ul9uLJUM.get(i);
                        i++;
                        jf kwUGX3 = obj3 instanceof IBinder ? Ads_we.kwUGX((IBinder) obj3) : null;
                        if (kwUGX3 != null) {
                            arrayList.add(new Ads_rg0(kwUGX3));
                        }
                    }
                } catch (RemoteException unused11) {
                    s90.l844Z();
                }
            }
        } catch (RemoteException unused12) {
            s90.l844Z();
        }
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final rZopcBX ezDzCv6() {
        l80 l80Var;
        try {
            l80Var = this.f6rOkeW.nATouEU();
        } catch (RemoteException unused) {
            s90.l844Z();
            l80Var = null;
        }
        if (l80Var != null) {
            return new rZopcBX(l80Var);
        }
        return null;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final String f6rOkeW() {
        try {
            return this.f6rOkeW.l844Z();
        } catch (RemoteException unused) {
            s90.l844Z();
            return null;
        }
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final void recordEvent(Bundle bundle) {
        try {
            this.f6rOkeW.g3Qmkc9(bundle);
        } catch (RemoteException unused) {
            s90.l844Z();
        }
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final /* bridge */ /* synthetic */ PXDHu ul9uLJUM() {
        try {
            return this.f6rOkeW.u7AVZt5();
        } catch (RemoteException unused) {
            s90.l844Z();
            return null;
        }
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final String whjgU() {
        try {
            return this.f6rOkeW.whjgU();
        } catch (RemoteException unused) {
            s90.l844Z();
            return null;
        }
    }
}
