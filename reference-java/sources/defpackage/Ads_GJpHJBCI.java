package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class Ads_GJpHJBCI extends Ads_p2 {
    public final /* synthetic */ Ads_nj ezDzCv6;
    public final /* synthetic */ Context whjgU;

    public Ads_GJpHJBCI(t1 t1Var, Context context, Ads_nj njVar) {
        this.whjgU = context;
        this.ezDzCv6 = njVar;
        Objects.requireNonNull(t1Var);
    }

    @Override // defpackage.Ads_p2
    public final Object ezDzCv6(cu cuVar) {
        return cuVar.KjEUYn(new Pb4JcqXq(this.whjgU), this.ezDzCv6, ModuleDescriptor.MODULE_VERSION);
    }

    @Override // defpackage.Ads_p2
    public final /* bridge */ /* synthetic */ Object f6rOkeW() {
        return null;
    }

    @Override // defpackage.Ads_p2
    public final Object whjgU() {
        IInterface upVar;
        Context context = this.whjgU;
        Pb4JcqXq pb4JcqXq = new Pb4JcqXq(context);
        try {
            try {
                IBinder whjgU = PoseTrack_uoUWWh.v1apS(context).whjgU("com.google.android.gms.ads.DynamiteSignalGeneratorCreatorImpl");
                int i = vp.ADIKda;
                if (whjgU == null) {
                    upVar = null;
                } else {
                    IInterface queryLocalInterface = whjgU.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalGeneratorCreator");
                    upVar = queryLocalInterface instanceof wp ? (wp) queryLocalInterface : new Ads_up(whjgU, "com.google.android.gms.ads.internal.signals.ISignalGeneratorCreator", 4);
                }
                return ((Ads_up) upVar).ubMtR(pb4JcqXq, this.ezDzCv6);
            } catch (Exception e) {
                throw new e12(e);
            }
        } catch (RemoteException | e12 | NullPointerException unused) {
            return null;
        }
    }
}
