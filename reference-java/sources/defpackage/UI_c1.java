package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.widget.FrameLayout;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.util.Objects;

/* loaded from: classes.dex */
public final class UI_c1 extends Ads_p2 {
    public final /* synthetic */ FrameLayout ezDzCv6;
    public final /* synthetic */ t1 l844Z;
    public final /* synthetic */ Context ul9uLJUM;
    public final /* synthetic */ UI_I1Xq7qpV whjgU;

    public UI_c1(t1 t1Var, UI_I1Xq7qpV i1Xq7qpV, FrameLayout frameLayout, Context context) {
        this.whjgU = i1Xq7qpV;
        this.ezDzCv6 = frameLayout;
        this.ul9uLJUM = context;
        Objects.requireNonNull(t1Var);
        this.l844Z = t1Var;
    }

    @Override // defpackage.Ads_p2
    public final Object ezDzCv6(cu cuVar) {
        return cuVar.K54fJgGL(new Pb4JcqXq(this.whjgU), new Pb4JcqXq(this.ezDzCv6));
    }

    @Override // defpackage.Ads_p2
    public final Object f6rOkeW() {
        t1.kYyJL6z(this.ul9uLJUM, "native_ad_view_delegate");
        return new om0();
    }

    @Override // defpackage.Ads_p2
    public final Object whjgU() {
        qf ofVar;
        Context context = this.ul9uLJUM;
        PoseTrack_tc.f6rOkeW(context);
        boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.p8uHFfBP)).booleanValue();
        t1 t1Var = this.l844Z;
        FrameLayout frameLayout = this.ezDzCv6;
        UI_I1Xq7qpV i1Xq7qpV = this.whjgU;
        if (!booleanValue) {
            Ads_ig igVar = (Ads_ig) t1Var.ETXmI;
            try {
                Pb4JcqXq pb4JcqXq = new Pb4JcqXq(context);
                Pb4JcqXq pb4JcqXq2 = new Pb4JcqXq(i1Xq7qpV);
                Pb4JcqXq pb4JcqXq3 = new Pb4JcqXq(frameLayout);
                Ads_of ofVar2 = (Ads_of) ((qf) igVar.l844Z(context));
                Parcel ZcicS = ofVar2.ZcicS();
                o8.l844Z(ZcicS, pb4JcqXq);
                o8.l844Z(ZcicS, pb4JcqXq2);
                o8.l844Z(ZcicS, pb4JcqXq3);
                ZcicS.writeInt(ModuleDescriptor.MODULE_VERSION);
                Parcel ofb4fG = ofVar2.ofb4fG(ZcicS, 1);
                IBinder readStrongBinder = ofb4fG.readStrongBinder();
                ofb4fG.recycle();
                if (readStrongBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
                return queryLocalInterface instanceof nf ? (nf) queryLocalInterface : new Ads_lf(readStrongBinder);
            } catch (QALzkRA | RemoteException unused) {
                s90.AAWjF6fH(5);
                return null;
            }
        }
        try {
            Pb4JcqXq pb4JcqXq4 = new Pb4JcqXq(context);
            Pb4JcqXq pb4JcqXq5 = new Pb4JcqXq(i1Xq7qpV);
            Pb4JcqXq pb4JcqXq6 = new Pb4JcqXq(frameLayout);
            try {
                IBinder whjgU = PoseTrack_uoUWWh.v1apS(context).whjgU("com.google.android.gms.ads.ChimeraNativeAdViewDelegateCreatorImpl");
                int i = pf.ADIKda;
                if (whjgU == null) {
                    ofVar = null;
                } else {
                    IInterface queryLocalInterface2 = whjgU.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegateCreator");
                    ofVar = queryLocalInterface2 instanceof qf ? (qf) queryLocalInterface2 : new Ads_of(whjgU);
                }
                Ads_of ofVar3 = (Ads_of) ofVar;
                Parcel ZcicS2 = ofVar3.ZcicS();
                o8.l844Z(ZcicS2, pb4JcqXq4);
                o8.l844Z(ZcicS2, pb4JcqXq5);
                o8.l844Z(ZcicS2, pb4JcqXq6);
                ZcicS2.writeInt(ModuleDescriptor.MODULE_VERSION);
                Parcel ofb4fG2 = ofVar3.ofb4fG(ZcicS2, 1);
                IBinder readStrongBinder2 = ofb4fG2.readStrongBinder();
                ofb4fG2.recycle();
                int i2 = Ads_mf.ADIKda;
                if (readStrongBinder2 == null) {
                    return null;
                }
                IInterface queryLocalInterface3 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
                return queryLocalInterface3 instanceof nf ? (nf) queryLocalInterface3 : new Ads_lf(readStrongBinder2);
            } catch (Exception e) {
                throw new e12(e);
            }
        } catch (RemoteException | e12 | NullPointerException e2) {
            dn HFMOOd6dn = bn.HFMOOd6dn(context);
            t1Var.getClass();
            HFMOOd6dn.AAWjF6fH("ClientApiBroker.createNativeAdViewDelegate", e2);
            return null;
        }
    }
}
