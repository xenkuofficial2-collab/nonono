package defpackage;

import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class Ads_kb0 extends n8 implements ai {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Ads_kb0(int i, Object obj) {
        super("com.google.android.gms.ads.internal.initialization.IInitializationCallback");
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        ArrayList createTypedArrayList = parcel.createTypedArrayList(uh.CREATOR);
        o8.UgSSdblux(parcel);
        jtb1B(createTypedArrayList);
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.ai
    public final void jtb1B(List list) {
        int i;
        ArrayList arrayList;
        switch (this.ADIKda) {
            case 0:
                ((mb0) this.AAWjF6fH).whjgU(list);
                return;
            default:
                gh0 gh0Var = (gh0) this.AAWjF6fH;
                synchronized (gh0Var.ul9uLJUM) {
                    gh0Var.UgSSdblux = false;
                    gh0Var.HFMOOd6dn = true;
                    arrayList = new ArrayList(gh0Var.l844Z);
                    gh0Var.l844Z.clear();
                }
                gh0.f6rOkeW(list);
                int size = arrayList.size();
                for (i = 0; i < size; i++) {
                    PoseTrack_fPHcPXCO fphcpxco = ((t6ITW) arrayList.get(i)).f6rOkeW;
                    if (fphcpxco.qLct9R1Ik() instanceof xOWCxum) {
                        fphcpxco.resumeWith(RHta768t.f6rOkeW);
                    }
                }
                return;
        }
    }
}
