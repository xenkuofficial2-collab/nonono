package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class CjvSq788t implements dLG4I {
    public final /* synthetic */ float AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ float QVd7WzeM;

    public /* synthetic */ CjvSq788t(float f, float f2, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = f;
        this.QVd7WzeM = f2;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        float f = this.QVd7WzeM;
        float f2 = this.AAWjF6fH;
        switch (i) {
            case 0:
                return Float.valueOf((((Float) obj).floatValue() * f) + f2);
            case 1:
                oL8HshFc ol8hshfc = (oL8HshFc) obj;
                ol8hshfc.getClass();
                ol8hshfc.AAWjF6fH(f2, f);
                ol8hshfc.whjgU(1.0f, 1.0f, false, true, 1.0f, -1.0f);
                ol8hshfc.HFMOOd6dn(2.0f);
                ol8hshfc.whjgU(1.0f, 1.0f, false, true, 1.0f, 1.0f);
                ol8hshfc.LyrUgTu(2.0f);
                ol8hshfc.whjgU(1.0f, 1.0f, false, true, -1.0f, 1.0f);
                ol8hshfc.HFMOOd6dn(-2.0f);
                ol8hshfc.whjgU(1.0f, 1.0f, false, true, -1.0f, -1.0f);
                ol8hshfc.ADIKda(TimelineKeyframeEngine.ezDzCv6, -2.0f);
                return RHta768t.f6rOkeW;
            case 2:
                PUehrk pUehrk = (PUehrk) obj;
                pUehrk.getClass();
                return new ZA65D(EffectDef_Vc02bE4.ADIKda(pUehrk), EffectDef_Vc02bE4.HyZdy(pUehrk), pUehrk.whjgU("Md  "), EffectDef_Vc02bE4.JDp16(pUehrk, f2), EffectDef_Vc02bE4.w1oFEcp8(pUehrk, "Dstn") * f, EffectDef_Vc02bE4.udFZ2CUi(pUehrk, "Ckmt"), EffectDef_Vc02bE4.w1oFEcp8(pUehrk, "blur") * f, EffectDef_Vc02bE4.udFZ2CUi(pUehrk, "Nose"));
            case 3:
                PUehrk pUehrk2 = (PUehrk) obj;
                pUehrk2.getClass();
                String whjgU = pUehrk2.whjgU("bvlS");
                if (whjgU == null) {
                    whjgU = "InrB";
                }
                String str = whjgU;
                String whjgU2 = pUehrk2.whjgU("bvlT");
                if (whjgU2 == null) {
                    whjgU2 = "SfBL";
                }
                String str2 = whjgU2;
                Double ezDzCv6 = pUehrk2.ezDzCv6("srgR");
                float doubleValue = (float) (ezDzCv6 != null ? ezDzCv6.doubleValue() : 100.0d);
                Float valueOf = Float.valueOf(doubleValue);
                if (Math.abs(doubleValue) > Float.MAX_VALUE) {
                    valueOf = null;
                }
                float floatValue = valueOf != null ? valueOf.floatValue() : 100.0f;
                String whjgU3 = pUehrk2.whjgU("bvlD");
                if (whjgU3 == null) {
                    whjgU3 = "In  ";
                }
                boolean Ads_z = !whjgU3.equals("Out ");
                float w1oFEcp8 = EffectDef_Vc02bE4.w1oFEcp8(pUehrk2, "blur") * f2;
                float w1oFEcp82 = EffectDef_Vc02bE4.w1oFEcp8(pUehrk2, "Sftn") * f2;
                float JDp16 = EffectDef_Vc02bE4.JDp16(pUehrk2, f);
                Double ezDzCv62 = pUehrk2.ezDzCv6("Lald");
                float doubleValue2 = (float) (ezDzCv62 != null ? ezDzCv62.doubleValue() : 30.0d);
                Float valueOf2 = Math.abs(doubleValue2) <= Float.MAX_VALUE ? Float.valueOf(doubleValue2) : null;
                float j8bBm6Bc = valueOf2 != null ? EffectDef_p54LN8d.j8bBm6Bc(valueOf2.floatValue(), TimelineKeyframeEngine.ezDzCv6, 90.0f) : 30.0f;
                PUehrk ul9uLJUM = pUehrk2.ul9uLJUM("hglC");
                n3SbmCd AAWjF6fH = ul9uLJUM != null ? EffectDef_Vc02bE4.AAWjF6fH(ul9uLJUM) : n3SbmCd.l844Z;
                float O6GpiiET = EffectDef_Vc02bE4.O6GpiiET(pUehrk2, "hglO");
                String whjgU4 = pUehrk2.whjgU("hglM");
                PUehrk ul9uLJUM2 = pUehrk2.ul9uLJUM("sdwC");
                return new TC1DdAa(str, str2, floatValue, Ads_z, w1oFEcp8, w1oFEcp82, JDp16, j8bBm6Bc, AAWjF6fH, O6GpiiET, whjgU4, ul9uLJUM2 != null ? EffectDef_Vc02bE4.AAWjF6fH(ul9uLJUM2) : n3SbmCd.ul9uLJUM, EffectDef_Vc02bE4.O6GpiiET(pUehrk2, "sdwO"), pUehrk2.whjgU("sdwM"));
            case 4:
                PUehrk pUehrk3 = (PUehrk) obj;
                pUehrk3.getClass();
                return new wnVfe0ha(EffectDef_Vc02bE4.ADIKda(pUehrk3), EffectDef_Vc02bE4.HyZdy(pUehrk3), EffectDef_Vc02bE4.JDp16(pUehrk3, f2), EffectDef_Vc02bE4.w1oFEcp8(pUehrk3, "Dstn") * f, EffectDef_Vc02bE4.w1oFEcp8(pUehrk3, "blur") * f);
            case 5:
                double floatValue2 = ((Float) obj).floatValue();
                return new DataModel_yluye(Float.valueOf((f2 / 2.0f) * ((float) Math.cos(floatValue2))), Float.valueOf((f / 2.0f) * ((float) Math.sin(floatValue2))));
            default:
                double floatValue3 = ((Float) obj).floatValue();
                return new DataModel_yluye(Float.valueOf((f2 / 2.0f) * ((float) Math.sin(floatValue3))), Float.valueOf(f * ((float) Math.sin(floatValue3)) * ((float) Math.cos(floatValue3))));
        }
    }
}
