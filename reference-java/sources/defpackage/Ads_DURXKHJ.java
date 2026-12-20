package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.ads.OutOfContextTestingActivity;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.util.Objects;

/* loaded from: classes.dex */
public final class Ads_DURXKHJ extends Ads_p2 {
    public final /* synthetic */ Ads_nj ezDzCv6;
    public final /* synthetic */ OutOfContextTestingActivity whjgU;

    public Ads_DURXKHJ(t1 t1Var, OutOfContextTestingActivity outOfContextTestingActivity, Ads_nj njVar) {
        this.whjgU = outOfContextTestingActivity;
        this.ezDzCv6 = njVar;
        Objects.requireNonNull(t1Var);
    }

    @Override // defpackage.Ads_p2
    public final Object ezDzCv6(cu cuVar) {
        OutOfContextTestingActivity outOfContextTestingActivity = this.whjgU;
        Pb4JcqXq pb4JcqXq = new Pb4JcqXq(outOfContextTestingActivity);
        PoseTrack_tc.f6rOkeW(outOfContextTestingActivity);
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.IFTc1ZGJ)).booleanValue()) {
            return cuVar.xiLTFQbO(pb4JcqXq, this.ezDzCv6, ModuleDescriptor.MODULE_VERSION);
        }
        return null;
    }

    @Override // defpackage.Ads_p2
    public final /* bridge */ /* synthetic */ Object f6rOkeW() {
        t1.kYyJL6z(this.whjgU, "out_of_context_tester");
        return null;
    }

    @Override // defpackage.Ads_p2
    public final Object whjgU() {
        Ads_c70 c70Var;
        OutOfContextTestingActivity outOfContextTestingActivity = this.whjgU;
        Pb4JcqXq pb4JcqXq = new Pb4JcqXq(outOfContextTestingActivity);
        PoseTrack_tc.f6rOkeW(outOfContextTestingActivity);
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.IFTc1ZGJ)).booleanValue()) {
            try {
                try {
                    IBinder whjgU = PoseTrack_uoUWWh.v1apS(outOfContextTestingActivity).whjgU("com.google.android.gms.ads.DynamiteOutOfContextTesterCreatorImpl");
                    if (whjgU == null) {
                        c70Var = null;
                    } else {
                        IInterface queryLocalInterface = whjgU.queryLocalInterface("com.google.android.gms.ads.internal.client.IOutOfContextTesterCreator");
                        c70Var = queryLocalInterface instanceof Ads_c70 ? (Ads_c70) queryLocalInterface : new Ads_c70(whjgU, "com.google.android.gms.ads.internal.client.IOutOfContextTesterCreator", 4);
                    }
                    return c70Var.ubMtR(pb4JcqXq, this.ezDzCv6);
                } catch (Exception e) {
                    throw new e12(e);
                }
            } catch (RemoteException e2) {
                e = e2;
                bn.HFMOOd6dn(outOfContextTestingActivity).AAWjF6fH("ClientApiBroker.getOutOfContextTester", e);
                return null;
            } catch (e12 e3) {
                e = e3;
                bn.HFMOOd6dn(outOfContextTestingActivity).AAWjF6fH("ClientApiBroker.getOutOfContextTester", e);
                return null;
            } catch (NullPointerException e4) {
                e = e4;
                bn.HFMOOd6dn(outOfContextTestingActivity).AAWjF6fH("ClientApiBroker.getOutOfContextTester", e);
                return null;
            }
        }
        return null;
    }
}
