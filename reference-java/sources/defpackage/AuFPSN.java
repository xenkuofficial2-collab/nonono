package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final /* synthetic */ class AuFPSN implements dLG4I {
    public final /* synthetic */ i54hsDt AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ AuFPSN(i54hsDt i54hsdt, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = i54hsdt;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        i54hsDt i54hsdt = this.AAWjF6fH;
        switch (i) {
            case 0:
                T77YT68 t77yt68 = (T77YT68) obj;
                t77yt68.getClass();
                IPZeZUvD1 iPZeZUvD1 = t77yt68.ADIKda;
                t77yt68.whjgU();
                if (i54hsdt.ul9uLJUM.HFMOOd6dn() > 0 && Float.intBitsToFloat((int) (iPZeZUvD1.l844Z() & 4294967295L)) > TimelineKeyframeEngine.ezDzCv6) {
                    float JYycKj = t77yt68.JYycKj(7.0f);
                    float intBitsToFloat = Float.intBitsToFloat((int) (iPZeZUvD1.l844Z() & 4294967295L)) - (JYycKj * 2.0f);
                    float f = intBitsToFloat >= 1.0f ? intBitsToFloat : 1.0f;
                    float intBitsToFloat2 = (Float.intBitsToFloat((int) (iPZeZUvD1.l844Z() & 4294967295L)) * f) / (Float.intBitsToFloat((int) (iPZeZUvD1.l844Z() & 4294967295L)) + r9.HFMOOd6dn());
                    float JYycKj2 = t77yt68.JYycKj(24.0f);
                    if (JYycKj2 > f) {
                        JYycKj2 = f;
                    }
                    float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(intBitsToFloat2, JYycKj2, f);
                    float JYycKj3 = t77yt68.JYycKj(3.0f);
                    float intBitsToFloat3 = (Float.intBitsToFloat((int) (iPZeZUvD1.l844Z() >> 32)) - JYycKj3) - t77yt68.JYycKj(3.0f);
                    float HFMOOd6dn = (((f - j8bBm6Bc) * i54hsdt.f6rOkeW.HFMOOd6dn()) / r9.HFMOOd6dn()) + JYycKj;
                    float f2 = JYycKj3 / 2.0f;
                    long floatToRawIntBits = (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L);
                    GH189hEdB.u7AVZt5(t77yt68, XcKdE5p6S.rj2oTU, (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(JYycKj) & 4294967295L), (Float.floatToRawIntBits(JYycKj3) << 32) | (Float.floatToRawIntBits(f) & 4294967295L), floatToRawIntBits, null, TimelineKeyframeEngine.ezDzCv6, 240);
                    GH189hEdB.u7AVZt5(t77yt68, XcKdE5p6S.vnhhF08tq, (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(HFMOOd6dn) & 4294967295L), (Float.floatToRawIntBits(JYycKj3) << 32) | (Float.floatToRawIntBits(j8bBm6Bc) & 4294967295L), floatToRawIntBits, null, TimelineKeyframeEngine.ezDzCv6, 240);
                }
                return rHta768t;
            case 1:
                T77YT68 t77yt682 = (T77YT68) obj;
                t77yt682.getClass();
                IPZeZUvD1 iPZeZUvD12 = t77yt682.ADIKda;
                t77yt682.whjgU();
                if (i54hsdt.f6rOkeW.HFMOOd6dn() > 0) {
                    float JYycKj4 = t77yt682.JYycKj(10.0f);
                    DataModel_yluye[] yluyeVarArr = {new DataModel_yluye(Float.valueOf(TimelineKeyframeEngine.ezDzCv6), new FLGa5(FLGa5.ezDzCv6(FLGa5.whjgU, 0.55f))), new DataModel_yluye(Float.valueOf(1.0f), new FLGa5(FLGa5.ETXmI))};
                    float intBitsToFloat4 = Float.intBitsToFloat((int) (iPZeZUvD12.l844Z() & 4294967295L));
                    float intBitsToFloat5 = Float.intBitsToFloat((int) (iPZeZUvD12.l844Z() & 4294967295L)) + JYycKj4;
                    DataModel_yluye[] yluyeVarArr2 = (DataModel_yluye[]) Arrays.copyOf(yluyeVarArr, 2);
                    long floatToRawIntBits2 = (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L);
                    long floatToRawIntBits3 = (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(intBitsToFloat5) & 4294967295L);
                    ArrayList arrayList = new ArrayList(yluyeVarArr2.length);
                    for (DataModel_yluye yluyeVar : yluyeVarArr2) {
                        arrayList.add(new FLGa5(((FLGa5) yluyeVar.AAWjF6fH).f6rOkeW));
                    }
                    int length = yluyeVarArr2.length;
                    ArrayList arrayList2 = new ArrayList(length);
                    while (r7 < length) {
                        arrayList2.add(Float.valueOf(((Number) yluyeVarArr2[r7].ADIKda).floatValue()));
                        r7++;
                    }
                    GH189hEdB.KGq6Kc274(t77yt682, new JBZ1R(floatToRawIntBits2, floatToRawIntBits3, arrayList2, arrayList), (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (iPZeZUvD12.l844Z() & 4294967295L))) & 4294967295L), (Float.floatToRawIntBits(JYycKj4) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (iPZeZUvD12.l844Z() >> 32))) << 32), TimelineKeyframeEngine.ezDzCv6, null, 120);
                }
                return rHta768t;
            default:
                float floatValue = ((Float) obj).floatValue();
                DataModel_rDGEZzxE rdgezzxe = i54hsdt.f6rOkeW;
                float HFMOOd6dn2 = rdgezzxe.HFMOOd6dn() + floatValue + i54hsdt.l844Z;
                float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(HFMOOd6dn2, TimelineKeyframeEngine.ezDzCv6, i54hsdt.ul9uLJUM.HFMOOd6dn());
                r7 = HFMOOd6dn2 == j8bBm6Bc2 ? 1 : 0;
                float HFMOOd6dn3 = j8bBm6Bc2 - rdgezzxe.HFMOOd6dn();
                int round = Math.round(HFMOOd6dn3);
                rdgezzxe.ADIKda(rdgezzxe.HFMOOd6dn() + round);
                i54hsdt.l844Z = HFMOOd6dn3 - round;
                if (r7 == 0) {
                    floatValue = HFMOOd6dn3;
                }
                return Float.valueOf(floatValue);
        }
    }
}
