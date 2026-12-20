package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class UI_hk extends n8 implements zj {
    public final LrnHpv ADIKda;

    public UI_hk(LrnHpv lrnHpv) {
        super("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
        this.ADIKda = lrnHpv;
    }

    @Override // defpackage.zj
    public final String AAWjF6fH() {
        return this.ADIKda.l844Z;
    }

    @Override // defpackage.zj
    public final double ADIKda() {
        Double d = this.ADIKda.HFMOOd6dn;
        if (d != null) {
            return d.doubleValue();
        }
        return -1.0d;
    }

    @Override // defpackage.zj
    public final jf HFMOOd6dn() {
        kf kfVar = this.ADIKda.ul9uLJUM;
        if (kfVar != null) {
            return new Ads_we(kfVar.whjgU, kfVar.ezDzCv6, kfVar.ul9uLJUM, kfVar.l844Z, kfVar.UgSSdblux, null);
        }
        return null;
    }

    @Override // defpackage.zj
    public final boolean HyZdy() {
        return this.ADIKda.yzolvGg;
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                String whjgU = whjgU();
                parcel2.writeNoException();
                parcel2.writeString(whjgU);
                return true;
            case 3:
                List ezDzCv6 = ezDzCv6();
                parcel2.writeNoException();
                parcel2.writeList(ezDzCv6);
                return true;
            case 4:
                String l844Z = l844Z();
                parcel2.writeNoException();
                parcel2.writeString(l844Z);
                return true;
            case 5:
                jf HFMOOd6dn = HFMOOd6dn();
                parcel2.writeNoException();
                o8.l844Z(parcel2, HFMOOd6dn);
                return true;
            case 6:
                String AAWjF6fH = AAWjF6fH();
                parcel2.writeNoException();
                parcel2.writeString(AAWjF6fH);
                return true;
            case 7:
                String pCMOplmOO = pCMOplmOO();
                parcel2.writeNoException();
                parcel2.writeString(pCMOplmOO);
                return true;
            case 8:
                double ADIKda = ADIKda();
                parcel2.writeNoException();
                parcel2.writeDouble(ADIKda);
                return true;
            case 9:
                String QVd7WzeM = QVd7WzeM();
                parcel2.writeNoException();
                parcel2.writeString(QVd7WzeM);
                return true;
            case 10:
                String yzolvGg = yzolvGg();
                parcel2.writeNoException();
                parcel2.writeString(yzolvGg);
                return true;
            case 11:
                x90 K9OlLG = K9OlLG();
                parcel2.writeNoException();
                o8.l844Z(parcel2, K9OlLG);
                return true;
            case 12:
                parcel2.writeNoException();
                ClassLoader classLoader = o8.f6rOkeW;
                parcel2.writeStrongBinder(null);
                return true;
            case 13:
                PXDHu VqSO4Lt = VqSO4Lt();
                parcel2.writeNoException();
                o8.l844Z(parcel2, VqSO4Lt);
                return true;
            case 14:
                PXDHu LyrUgTu = LyrUgTu();
                parcel2.writeNoException();
                o8.l844Z(parcel2, LyrUgTu);
                return true;
            case 15:
                PXDHu LjzdkTaiR = LjzdkTaiR();
                parcel2.writeNoException();
                o8.l844Z(parcel2, LjzdkTaiR);
                return true;
            case 16:
                Bundle fhnNz6 = fhnNz6();
                parcel2.writeNoException();
                o8.ul9uLJUM(parcel2, fhnNz6);
                return true;
            case 17:
                boolean HyZdy = HyZdy();
                parcel2.writeNoException();
                ClassLoader classLoader2 = o8.f6rOkeW;
                parcel2.writeInt(HyZdy ? 1 : 0);
                return true;
            case 18:
                boolean soZGydHlB = soZGydHlB();
                parcel2.writeNoException();
                ClassLoader classLoader3 = o8.f6rOkeW;
                parcel2.writeInt(soZGydHlB ? 1 : 0);
                return true;
            case 19:
                Jtx7w0m();
                parcel2.writeNoException();
                return true;
            case 20:
                PXDHu MknLd6D = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                OR3ZV9Ue(MknLd6D);
                parcel2.writeNoException();
                return true;
            case 21:
                PXDHu MknLd6D2 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                PXDHu MknLd6D3 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                PXDHu MknLd6D4 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                Iae6nVod2(MknLd6D2, MknLd6D3, MknLd6D4);
                parcel2.writeNoException();
                return true;
            case 22:
                PXDHu MknLd6D5 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                hI1BdXh(MknLd6D5);
                parcel2.writeNoException();
                return true;
            case 23:
                float O6GpiiET = O6GpiiET();
                parcel2.writeNoException();
                parcel2.writeFloat(O6GpiiET);
                return true;
            case 24:
                float jFnKp = jFnKp();
                parcel2.writeNoException();
                parcel2.writeFloat(jFnKp);
                return true;
            case 25:
                float vm8bbaTX = vm8bbaTX();
                parcel2.writeNoException();
                parcel2.writeFloat(vm8bbaTX);
                return true;
            case 26:
                wq7KCH8();
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.zj
    public final void Iae6nVod2(PXDHu pXDHu, PXDHu pXDHu2, PXDHu pXDHu3) {
        View view = (View) Pb4JcqXq.VyNX2(pXDHu);
        this.ADIKda.getClass();
        if (hm.f6rOkeW.get(view) == null) {
            return;
        }
        Analytics_hLre3N.K9OlLG();
    }

    @Override // defpackage.zj
    public final void Jtx7w0m() {
        this.ADIKda.getClass();
    }

    @Override // defpackage.zj
    public final x90 K9OlLG() {
        x90 x90Var;
        FvmIop fvmIop = this.ADIKda.AAWjF6fH;
        if (fvmIop == null) {
            return null;
        }
        synchronized (fvmIop.f6rOkeW) {
            x90Var = fvmIop.whjgU;
        }
        return x90Var;
    }

    @Override // defpackage.zj
    public final PXDHu LjzdkTaiR() {
        Object obj = this.ADIKda.QVd7WzeM;
        if (obj == null) {
            return null;
        }
        return new Pb4JcqXq(obj);
    }

    @Override // defpackage.zj
    public final PXDHu LyrUgTu() {
        this.ADIKda.getClass();
        return null;
    }

    @Override // defpackage.zj
    public final float O6GpiiET() {
        this.ADIKda.getClass();
        return TimelineKeyframeEngine.ezDzCv6;
    }

    @Override // defpackage.zj
    public final void OR3ZV9Ue(PXDHu pXDHu) {
        this.ADIKda.getClass();
    }

    @Override // defpackage.zj
    public final String QVd7WzeM() {
        return this.ADIKda.pCMOplmOO;
    }

    @Override // defpackage.zj
    public final PXDHu VqSO4Lt() {
        this.ADIKda.getClass();
        return null;
    }

    @Override // defpackage.zj
    public final List ezDzCv6() {
        List<kf> list = this.ADIKda.whjgU;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (kf kfVar : list) {
                arrayList.add(new Ads_we(kfVar.whjgU, kfVar.ezDzCv6, kfVar.ul9uLJUM, kfVar.l844Z, kfVar.UgSSdblux, null));
            }
        }
        return arrayList;
    }

    @Override // defpackage.zj
    public final Bundle fhnNz6() {
        return this.ADIKda.ETXmI;
    }

    @Override // defpackage.zj
    public final void hI1BdXh(PXDHu pXDHu) {
        this.ADIKda.getClass();
    }

    @Override // defpackage.zj
    public final float jFnKp() {
        this.ADIKda.getClass();
        return TimelineKeyframeEngine.ezDzCv6;
    }

    @Override // defpackage.zj
    public final String l844Z() {
        return this.ADIKda.ezDzCv6;
    }

    @Override // defpackage.zj
    public final String pCMOplmOO() {
        return this.ADIKda.UgSSdblux;
    }

    @Override // defpackage.zj
    public final bf qLct9R1Ik() {
        return null;
    }

    @Override // defpackage.zj
    public final boolean soZGydHlB() {
        return this.ADIKda.LyrUgTu;
    }

    @Override // defpackage.zj
    public final float vm8bbaTX() {
        this.ADIKda.getClass();
        return TimelineKeyframeEngine.ezDzCv6;
    }

    @Override // defpackage.zj
    public final String whjgU() {
        return this.ADIKda.f6rOkeW;
    }

    @Override // defpackage.zj
    public final void wq7KCH8() {
        this.ADIKda.getClass();
    }

    @Override // defpackage.zj
    public final String yzolvGg() {
        return this.ADIKda.ADIKda;
    }
}
