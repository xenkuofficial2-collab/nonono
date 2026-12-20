package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class PoseTrack_YkFAh8Lck implements PointerInputEventHandler {
    public final /* synthetic */ float UgSSdblux;
    public final /* synthetic */ bcOBOeMNL ezDzCv6;
    public final /* synthetic */ float f6rOkeW;
    public final /* synthetic */ bcOBOeMNL l844Z;
    public final /* synthetic */ long ul9uLJUM;
    public final /* synthetic */ boolean whjgU;

    public PoseTrack_YkFAh8Lck(float f, boolean Ads_z, bcOBOeMNL bcoboemnl, long j, bcOBOeMNL bcoboemnl2, float f2) {
        this.f6rOkeW = f;
        this.whjgU = Ads_z;
        this.ezDzCv6 = bcoboemnl;
        this.ul9uLJUM = j;
        this.l844Z = bcoboemnl2;
        this.UgSSdblux = f2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(XNqlM46 xNqlM46, Skjdi skjdi) {
        final DataModel_TXEfk3 tXEfk3 = new DataModel_TXEfk3();
        final DataModel_TXEfk3 tXEfk32 = new DataModel_TXEfk3();
        final boolean Ads_z = this.whjgU;
        final bcOBOeMNL bcoboemnl = this.ezDzCv6;
        final long j = this.ul9uLJUM;
        final bcOBOeMNL bcoboemnl2 = this.l844Z;
        OeH2scV0n oeH2scV0n = new OeH2scV0n() { // from class: rr3F5JkG
            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                vO6l5LZj vo6l5lzj = (vO6l5LZj) bcoboemnl.getValue();
                ArrayList arrayList = vo6l5lzj.f6rOkeW.ezDzCv6;
                int size = arrayList.size();
                boolean z2 = false;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        i = -1;
                        break;
                    }
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (((kZy9MHOj) obj).f6rOkeW == j) {
                        break;
                    }
                    i++;
                }
                kZy9MHOj kzy9mhoj = (kZy9MHOj) BVWVeKmIb.rhcemTaC(arrayList, i);
                if (kzy9mhoj == null) {
                    return null;
                }
                boolean z3 = Ads_z;
                boolean whjgU = z3 ? kzy9mhoj.whjgU() : kzy9mhoj.f6rOkeW();
                boolean f6rOkeW = z3 ? kzy9mhoj.f6rOkeW() : kzy9mhoj.whjgU();
                tXEfk3.ADIKda = !whjgU;
                if (!whjgU && !f6rOkeW) {
                    z2 = true;
                }
                tXEfk32.ADIKda = z2;
                DataModel_yluye yluyeVar = whjgU ? z3 ? new DataModel_yluye(Float.valueOf(kzy9mhoj.UgSSdblux), Float.valueOf(kzy9mhoj.HFMOOd6dn)) : new DataModel_yluye(Float.valueOf(kzy9mhoj.ul9uLJUM), Float.valueOf(kzy9mhoj.l844Z)) : EffectDef_Vc02bE4.A05T2PMh(i, arrayList, z3);
                long f6rOkeW2 = vo6l5lzj.f6rOkeW(kzy9mhoj.whjgU + ((Number) yluyeVar.ADIKda).floatValue(), kzy9mhoj.ezDzCv6 + ((Number) yluyeVar.AAWjF6fH).floatValue(), vo6l5lzj.ezDzCv6(i));
                if (EffectDef_s4.vw9q9qHLp(f6rOkeW2)) {
                    bcoboemnl2.setValue(new GXIrryl0(f6rOkeW2));
                }
                GXIrryl0 gXIrryl0 = new GXIrryl0(f6rOkeW2);
                if (EffectDef_s4.vw9q9qHLp(f6rOkeW2)) {
                    return gXIrryl0;
                }
                return null;
            }
        };
        final float f = this.UgSSdblux;
        Object j8bBm6Bc = EffectDef_a21.j8bBm6Bc(xNqlM46, new gyXLVAJu(oeH2scV0n, this.f6rOkeW, new dLG4I() { // from class: OomAnPnNg
            @Override // defpackage.dLG4I
            public final Object invoke(Object obj) {
                long j2;
                GXIrryl0 gXIrryl0 = (GXIrryl0) obj;
                Float valueOf = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
                vO6l5LZj vo6l5lzj = (vO6l5LZj) bcoboemnl.getValue();
                ArrayList arrayList = vo6l5lzj.f6rOkeW.ezDzCv6;
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (true) {
                    j2 = j;
                    if (i2 >= size) {
                        i = -1;
                        break;
                    }
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    if (((kZy9MHOj) obj2).f6rOkeW == j2) {
                        break;
                    }
                    i++;
                }
                kZy9MHOj kzy9mhoj = (kZy9MHOj) BVWVeKmIb.rhcemTaC(arrayList, i);
                if (kzy9mhoj != null) {
                    float f2 = kzy9mhoj.ezDzCv6;
                    float f3 = kzy9mhoj.whjgU;
                    float ezDzCv6 = vo6l5lzj.ezDzCv6(i);
                    long f6rOkeW = vo6l5lzj.f6rOkeW(f3, f2, ezDzCv6);
                    boolean vw9q9qHLp = EffectDef_s4.vw9q9qHLp(f6rOkeW);
                    boolean z2 = Ads_z;
                    DataModel_TXEfk3 tXEfk33 = tXEfk3;
                    DataModel_TXEfk3 tXEfk34 = tXEfk32;
                    if (!vw9q9qHLp || GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(gXIrryl0.f6rOkeW, f6rOkeW)) >= f) {
                        DataModel_yluye yluyeVar = z2 ? kzy9mhoj.whjgU() : kzy9mhoj.f6rOkeW() ? z2 ? new DataModel_yluye(Float.valueOf(kzy9mhoj.UgSSdblux), Float.valueOf(kzy9mhoj.HFMOOd6dn)) : new DataModel_yluye(Float.valueOf(kzy9mhoj.ul9uLJUM), Float.valueOf(kzy9mhoj.l844Z)) : EffectDef_Vc02bE4.A05T2PMh(i, arrayList, z2);
                        GXIrryl0 whjgU = vo6l5lzj.whjgU(f3 + ((Number) yluyeVar.ADIKda).floatValue(), f2 + ((Number) yluyeVar.AAWjF6fH).floatValue(), ezDzCv6, gXIrryl0.f6rOkeW);
                        if (whjgU != null) {
                            long j3 = whjgU.f6rOkeW;
                            vo6l5lzj.UgSSdblux.UgSSdblux(Long.valueOf(j2), Boolean.valueOf(z2), Float.valueOf(Float.intBitsToFloat((int) (j3 >> 32)) - f3), Float.valueOf(Float.intBitsToFloat((int) (j3 & 4294967295L)) - f2), Boolean.valueOf(tXEfk33.ADIKda), Boolean.valueOf(tXEfk34.ADIKda));
                        }
                    } else {
                        vo6l5lzj.UgSSdblux.UgSSdblux(Long.valueOf(j2), Boolean.valueOf(z2), valueOf, valueOf, Boolean.valueOf(tXEfk33.ADIKda), Boolean.valueOf(tXEfk34.ADIKda));
                    }
                }
                return RHta768t.f6rOkeW;
            }
        }, new UI_b87gYzZ(bcoboemnl2, 7), null), skjdi);
        RHta768t rHta768t = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        if (j8bBm6Bc != chvqd) {
            j8bBm6Bc = rHta768t;
        }
        return j8bBm6Bc == chvqd ? j8bBm6Bc : rHta768t;
    }
}
