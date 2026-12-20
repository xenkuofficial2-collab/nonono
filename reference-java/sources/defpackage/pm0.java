package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class pm0 implements zX5Xkbz, y10, j10, h10, o10, i20, em0, c40 {
    public final yn0 ADIKda;
    public final AtomicReference AAWjF6fH = new AtomicReference();
    public final AtomicReference QVd7WzeM = new AtomicReference();
    public final AtomicReference ETXmI = new AtomicReference();
    public final AtomicReference yzolvGg = new AtomicReference();
    public final AtomicReference LyrUgTu = new AtomicReference();
    public final AtomicReference wZgCypW = new AtomicReference();
    public final AtomicReference K9OlLG = new AtomicReference();
    public final AtomicReference VqSO4Lt = new AtomicReference();
    public pm0 qLct9R1Ik = null;

    public pm0(yn0 yn0Var) {
        this.ADIKda = yn0Var;
    }

    @Override // defpackage.h10
    public final void DeqBrqJkz() {
        pm0 pm0Var = this.qLct9R1Ik;
        if (pm0Var != null) {
            pm0Var.DeqBrqJkz();
            return;
        }
        yc0 yc0Var = this.ADIKda.f6rOkeW;
        if (yc0Var != null) {
            Graphics_o35Jb o35jb = (Graphics_o35Jb) yc0Var.AAWjF6fH;
            synchronized (o35jb) {
                o35jb.AAWjF6fH = 1;
                o35jb.jFnKp();
            }
        }
        Object obj = this.ETXmI.get();
        if (obj != null) {
            try {
                ((mo) obj).ezDzCv6();
            } catch (RemoteException e) {
                int i = s90.whjgU;
                s90.ADIKda(e, "#007 Could not call remote method.");
            } catch (NullPointerException unused) {
                int i2 = s90.whjgU;
                s90.AAWjF6fH(5);
            }
        }
        Object obj2 = this.yzolvGg.get();
        if (obj2 != null) {
            try {
                Ads_xn xnVar = (Ads_xn) obj2;
                xnVar.WAs82OgJ(xnVar.ZcicS(), 4);
            } catch (RemoteException e2) {
                int i3 = s90.whjgU;
                s90.ADIKda(e2, "#007 Could not call remote method.");
            } catch (NullPointerException unused2) {
                int i4 = s90.whjgU;
                s90.AAWjF6fH(5);
            }
        }
        Object obj3 = this.VqSO4Lt.get();
        if (obj3 == null) {
            return;
        }
        try {
            ((ar0) obj3).f6rOkeW();
        } catch (RemoteException e3) {
            int i5 = s90.whjgU;
            s90.ADIKda(e3, "#007 Could not call remote method.");
        } catch (NullPointerException unused3) {
            int i6 = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }

    @Override // defpackage.j10
    public final void Dvw0y(Ads_q90 q90Var) {
        pm0 pm0Var = this.qLct9R1Ik;
        if (pm0Var != null) {
            pm0Var.Dvw0y(q90Var);
            return;
        }
        int i = q90Var.ADIKda;
        AtomicReference atomicReference = this.QVd7WzeM;
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                ((qo) obj).rGxYDgGQl(q90Var);
            } catch (RemoteException e) {
                int i2 = s90.whjgU;
                s90.ADIKda(e, "#007 Could not call remote method.");
            } catch (NullPointerException unused) {
                int i3 = s90.whjgU;
                s90.AAWjF6fH(5);
            }
        }
        Object obj2 = atomicReference.get();
        if (obj2 != null) {
            try {
                ((qo) obj2).v1apS(i);
            } catch (RemoteException e2) {
                int i4 = s90.whjgU;
                s90.ADIKda(e2, "#007 Could not call remote method.");
            } catch (NullPointerException unused2) {
                int i5 = s90.whjgU;
                s90.AAWjF6fH(5);
            }
        }
        Object obj3 = this.yzolvGg.get();
        if (obj3 == null) {
            return;
        }
        try {
            Ads_xn xnVar = (Ads_xn) obj3;
            Parcel ZcicS = xnVar.ZcicS();
            ZcicS.writeInt(i);
            xnVar.WAs82OgJ(ZcicS, 7);
        } catch (RemoteException e3) {
            int i6 = s90.whjgU;
            s90.ADIKda(e3, "#007 Could not call remote method.");
        } catch (NullPointerException unused3) {
            int i7 = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }

    @Override // defpackage.i20
    public final void UgSSdblux(c32 c32Var) {
        pm0 pm0Var = this.qLct9R1Ik;
        if (pm0Var != null) {
            pm0Var.UgSSdblux(c32Var);
            return;
        }
        Object obj = this.K9OlLG.get();
        if (obj == null) {
            return;
        }
        try {
            ((f50) obj).oqUbWdr(c32Var);
        } catch (RemoteException e) {
            int i = s90.whjgU;
            s90.ADIKda(e, "#007 Could not call remote method.");
        } catch (NullPointerException unused) {
            int i2 = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }

    @Override // defpackage.h10
    public final void efpUr() {
        pm0 pm0Var = this.qLct9R1Ik;
        if (pm0Var != null) {
            pm0Var.efpUr();
            return;
        }
        Object obj = this.yzolvGg.get();
        if (obj == null) {
            return;
        }
        try {
            Ads_xn xnVar = (Ads_xn) obj;
            xnVar.WAs82OgJ(xnVar.ZcicS(), 6);
        } catch (RemoteException e) {
            int i = s90.whjgU;
            s90.ADIKda(e, "#007 Could not call remote method.");
        } catch (NullPointerException unused) {
            int i2 = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }

    @Override // defpackage.h10
    public final void ezDzCv6() {
        pm0 pm0Var = this.qLct9R1Ik;
        if (pm0Var != null) {
            pm0Var.ezDzCv6();
            return;
        }
        Object obj = this.yzolvGg.get();
        if (obj == null) {
            return;
        }
        try {
            Ads_xn xnVar = (Ads_xn) obj;
            xnVar.WAs82OgJ(xnVar.ZcicS(), 8);
        } catch (RemoteException e) {
            int i = s90.whjgU;
            s90.ADIKda(e, "#007 Could not call remote method.");
        } catch (NullPointerException unused) {
            int i2 = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }

    @Override // defpackage.c40
    public final void jaf6vzc1U() {
        pm0 pm0Var = this.qLct9R1Ik;
        if (pm0Var != null) {
            pm0Var.jaf6vzc1U();
        } else {
            PoseTrack_hIZMnwM.YjE2wtb2(this.ETXmI, to.nccOKIk2y);
        }
    }

    @Override // defpackage.y10
    public final void l844Z() {
        pm0 pm0Var = this.qLct9R1Ik;
        if (pm0Var != null) {
            pm0Var.l844Z();
            return;
        }
        Object obj = this.QVd7WzeM.get();
        if (obj != null) {
            try {
                ((qo) obj).whjgU();
            } catch (RemoteException e) {
                int i = s90.whjgU;
                s90.ADIKda(e, "#007 Could not call remote method.");
            } catch (NullPointerException unused) {
                int i2 = s90.whjgU;
                s90.AAWjF6fH(5);
            }
        }
        Object obj2 = this.yzolvGg.get();
        if (obj2 == null) {
            return;
        }
        try {
            Ads_xn xnVar = (Ads_xn) obj2;
            xnVar.WAs82OgJ(xnVar.ZcicS(), 1);
        } catch (RemoteException e2) {
            int i3 = s90.whjgU;
            s90.ADIKda(e2, "#007 Could not call remote method.");
        } catch (NullPointerException unused2) {
            int i4 = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }

    @Override // defpackage.h10
    public final void lfEweIeJ(Ads_vn vnVar, String str, String str2) {
        int i = vnVar.AAWjF6fH;
        String str3 = vnVar.ADIKda;
        pm0 pm0Var = this.qLct9R1Ik;
        if (pm0Var != null) {
            pm0Var.lfEweIeJ(vnVar, str, str2);
            return;
        }
        Object obj = this.ETXmI.get();
        if (obj != null) {
            try {
                ((mo) obj).d15MIt(new Ads_wo(str3, i));
            } catch (RemoteException e) {
                int i2 = s90.whjgU;
                s90.ADIKda(e, "#007 Could not call remote method.");
            } catch (NullPointerException unused) {
                int i3 = s90.whjgU;
                s90.AAWjF6fH(5);
            }
        }
        Object obj2 = this.LyrUgTu.get();
        if (obj2 != null) {
            try {
                ro roVar = (ro) obj2;
                Ads_wo woVar = new Ads_wo(str3, i);
                Parcel ZcicS = roVar.ZcicS();
                o8.l844Z(ZcicS, woVar);
                ZcicS.writeString(str);
                ZcicS.writeString(str2);
                roVar.WAs82OgJ(ZcicS, 2);
            } catch (RemoteException e2) {
                int i4 = s90.whjgU;
                s90.ADIKda(e2, "#007 Could not call remote method.");
            } catch (NullPointerException unused2) {
                int i5 = s90.whjgU;
                s90.AAWjF6fH(5);
            }
        }
        Object obj3 = this.yzolvGg.get();
        if (obj3 != null) {
            try {
                Ads_xn xnVar = (Ads_xn) obj3;
                Parcel ZcicS2 = xnVar.ZcicS();
                o8.l844Z(ZcicS2, vnVar);
                xnVar.WAs82OgJ(ZcicS2, 5);
            } catch (RemoteException e3) {
                int i6 = s90.whjgU;
                s90.ADIKda(e3, "#007 Could not call remote method.");
            } catch (NullPointerException unused3) {
                int i7 = s90.whjgU;
                s90.AAWjF6fH(5);
            }
        }
        Object obj4 = this.wZgCypW.get();
        if (obj4 == null) {
            return;
        }
        try {
            wn wnVar = (wn) obj4;
            Parcel ZcicS3 = wnVar.ZcicS();
            o8.l844Z(ZcicS3, vnVar);
            ZcicS3.writeString(str);
            ZcicS3.writeString(str2);
            wnVar.WAs82OgJ(ZcicS3, 2);
        } catch (RemoteException e4) {
            int Ads_i8 = s90.whjgU;
            s90.ADIKda(e4, "#007 Could not call remote method.");
        } catch (NullPointerException unused4) {
            int UI_i9 = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }

    @Override // defpackage.h10
    public final void rDKpR1() {
        pm0 pm0Var = this.qLct9R1Ik;
        if (pm0Var != null) {
            pm0Var.rDKpR1();
            return;
        }
        AtomicReference atomicReference = this.ETXmI;
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                ((mo) obj).whjgU();
            } catch (RemoteException e) {
                int i = s90.whjgU;
                s90.ADIKda(e, "#007 Could not call remote method.");
            } catch (NullPointerException unused) {
                int i2 = s90.whjgU;
                s90.AAWjF6fH(5);
            }
        }
        Object obj2 = this.yzolvGg.get();
        if (obj2 != null) {
            try {
                Ads_xn xnVar = (Ads_xn) obj2;
                xnVar.WAs82OgJ(xnVar.ZcicS(), 2);
            } catch (RemoteException e2) {
                int i3 = s90.whjgU;
                s90.ADIKda(e2, "#007 Could not call remote method.");
            } catch (NullPointerException unused2) {
                int i4 = s90.whjgU;
                s90.AAWjF6fH(5);
            }
        }
        Object obj3 = atomicReference.get();
        if (obj3 == null) {
            return;
        }
        try {
            ((mo) obj3).pCMOplmOO();
        } catch (RemoteException e3) {
            int i5 = s90.whjgU;
            s90.ADIKda(e3, "#007 Could not call remote method.");
        } catch (NullPointerException unused3) {
            int i6 = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }

    @Override // defpackage.em0
    public final void rj2oTU(em0 em0Var) {
        this.qLct9R1Ik = (pm0) em0Var;
    }

    @Override // defpackage.o10
    public final void ul9uLJUM(Ads_q90 q90Var) {
        pm0 pm0Var = this.qLct9R1Ik;
        if (pm0Var != null) {
            pm0Var.ul9uLJUM(q90Var);
            return;
        }
        AtomicReference atomicReference = this.ETXmI;
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                ((mo) obj).gXH4ys8L(q90Var);
            } catch (RemoteException e) {
                int i = s90.whjgU;
                s90.ADIKda(e, "#007 Could not call remote method.");
            } catch (NullPointerException unused) {
                int i2 = s90.whjgU;
                s90.AAWjF6fH(5);
            }
        }
        Object obj2 = atomicReference.get();
        if (obj2 == null) {
            return;
        }
        try {
            ((mo) obj2).YjE2wtb2(q90Var.ADIKda);
        } catch (RemoteException e2) {
            int i3 = s90.whjgU;
            s90.ADIKda(e2, "#007 Could not call remote method.");
        } catch (NullPointerException unused2) {
            int i4 = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }

    @Override // defpackage.c40
    public final void vm8bbaTX() {
    }

    @Override // defpackage.zX5Xkbz
    public final void wZgCypW() {
        pm0 pm0Var = this.qLct9R1Ik;
        if (pm0Var != null) {
            pm0Var.wZgCypW();
        } else {
            PoseTrack_hIZMnwM.YjE2wtb2(this.AAWjF6fH, UI_ap.nccOKIk2y);
        }
    }

    @Override // defpackage.h10
    public final void whjgU() {
        pm0 pm0Var = this.qLct9R1Ik;
        if (pm0Var != null) {
            pm0Var.whjgU();
            return;
        }
        Object obj = this.yzolvGg.get();
        if (obj == null) {
            return;
        }
        try {
            Ads_xn xnVar = (Ads_xn) obj;
            xnVar.WAs82OgJ(xnVar.ZcicS(), 3);
        } catch (RemoteException e) {
            int i = s90.whjgU;
            s90.ADIKda(e, "#007 Could not call remote method.");
        } catch (NullPointerException unused) {
            int i2 = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }
}
