package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class nPYtsYGf implements dLG4I {
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ nPYtsYGf(int i) {
        this.ADIKda = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        int i;
        mNIwt f6rOkeW;
        lgwbZ1J lgwbz1j;
        int i2 = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i2) {
            case 0:
                return String.valueOf(((Integer) obj).intValue());
            case 1:
                ((Float) obj).getClass();
                List list = o7Mog.f6rOkeW;
                return LQieKsISC.ADIKda;
            case 2:
                nPYtsYGf npytsygf = PoseTrack_ZdhyOTyW9.f6rOkeW;
                return rHta768t;
            case 3:
                return rHta768t;
            case 4:
                return P70L5.VIhQS3(new DataModel_yluye("speed", Float.valueOf(TimelineKeyframeEngine.ezDzCv6)), new DataModel_yluye("startAngle", Float.valueOf((0.5f - (((float) Math.cos(EffectDef_p54LN8d.j8bBm6Bc(((Float) obj).floatValue(), TimelineKeyframeEngine.ezDzCv6, 1.0f) * 3.1415927f)) * 0.5f)) * 90.0f)));
            case 5:
                Map singletonMap = Collections.singletonMap("bend", Float.valueOf(((0.5f - (((float) Math.cos(EffectDef_p54LN8d.j8bBm6Bc(((Float) obj).floatValue(), TimelineKeyframeEngine.ezDzCv6, 1.0f) * 3.1415927f)) * 0.5f)) * 1.3f) - 0.65f));
                singletonMap.getClass();
                return singletonMap;
            case 6:
                Map singletonMap2 = Collections.singletonMap("travel", Float.valueOf(((Float) obj).floatValue() * 0.25f));
                singletonMap2.getClass();
                return singletonMap2;
            case 7:
                VI0YGtRVO[] vI0YGtRVOArr = PoseTrack_OftZSR.f6rOkeW;
                y2rNGlqb y2rnglqb = bY4lO.ETXmI;
                VI0YGtRVO vI0YGtRVO = PoseTrack_OftZSR.f6rOkeW[5];
                ((ve0l8Zy8R) obj).ETXmI(y2rnglqb, Boolean.TRUE);
                return rHta768t;
            case 8:
                return rHta768t;
            case 9:
                ((Float) obj).getClass();
                return rHta768t;
            case 10:
                String str = (String) obj;
                str.getClass();
                return str;
            case 11:
                ((ixQaRVkBD) obj).getClass();
                return rHta768t;
            case 12:
                ((Long) obj).getClass();
                return rHta768t;
            case 13:
                QardIN qardIN = (QardIN) obj;
                qardIN.getClass();
                return QardIN.f6rOkeW(qardIN, null, null, null, null, false, null, false, "Math.max(0, 100 * Math.sin(time * 4 - textIndex * 0.5))", 511);
            case 14:
                QardIN qardIN2 = (QardIN) obj;
                qardIN2.getClass();
                return QardIN.f6rOkeW(qardIN2, null, null, null, null, false, null, false, "100 * Math.sin(time * 5 - textIndex * 0.6)", 511);
            case 15:
                ((Integer) obj).getClass();
                return Boolean.TRUE;
            case 16:
                yNf4kkN ynf4kkn = (yNf4kkN) obj;
                ynf4kkn.getClass();
                return yNf4kkN.f6rOkeW(ynf4kkn, null, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, new lxsqNz(TimelineKeyframeEngine.ezDzCv6, JvZsrb.TOP), 1048575);
            case 17:
                yNf4kkN ynf4kkn2 = (yNf4kkN) obj;
                ynf4kkn2.getClass();
                return yNf4kkN.f6rOkeW(ynf4kkn2, null, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, 1048575);
            case 18:
                ((Long) obj).getClass();
                return rHta768t;
            case 19:
                VaAjn vaAjn = (VaAjn) obj;
                String str2 = vaAjn.HFMOOd6dn.AAWjF6fH;
                long j = vaAjn.UgSSdblux;
                int i3 = daAp3zg.ezDzCv6;
                int i4 = (int) (j & 4294967295L);
                if (i4 > 0) {
                    nJkLoz v1apS = EffectDef_b7.v1apS();
                    if (v1apS != null) {
                        int whjgU = v1apS.whjgU(str2, i4 - 1);
                        if (whjgU >= 0) {
                            i = whjgU;
                        } else if (i4 > 0) {
                            i = Character.offsetByCodePoints(str2, i4, -1);
                        }
                        if (i == -1) {
                        }
                    } else if (i4 > 0) {
                        i = Character.offsetByCodePoints(str2, i4, -1);
                        if (i == -1) {
                            return null;
                        }
                        return new arVviDp(((int) (vaAjn.UgSSdblux & 4294967295L)) - i, 0);
                    }
                }
                i = -1;
                if (i == -1) {
                }
            case 20:
                VaAjn vaAjn2 = (VaAjn) obj;
                String str3 = vaAjn2.HFMOOd6dn.AAWjF6fH;
                long j2 = vaAjn2.UgSSdblux;
                int i5 = daAp3zg.ezDzCv6;
                int rGxYDgGQl = EffectDef_b7.rGxYDgGQl((int) (j2 & 4294967295L), str3);
                if (rGxYDgGQl != -1) {
                    return new arVviDp(0, rGxYDgGQl - ((int) (vaAjn2.UgSSdblux & 4294967295L)));
                }
                return null;
            case 21:
                VaAjn vaAjn3 = (VaAjn) obj;
                Integer l844Z = vaAjn3.l844Z();
                if (l844Z == null) {
                    return null;
                }
                int intValue = l844Z.intValue();
                long j3 = vaAjn3.UgSSdblux;
                int i6 = daAp3zg.ezDzCv6;
                return new arVviDp(((int) (j3 & 4294967295L)) - intValue, 0);
            case 22:
                VaAjn vaAjn4 = (VaAjn) obj;
                Integer ul9uLJUM = vaAjn4.ul9uLJUM();
                if (ul9uLJUM == null) {
                    return null;
                }
                int intValue2 = ul9uLJUM.intValue();
                long j4 = vaAjn4.UgSSdblux;
                int i7 = daAp3zg.ezDzCv6;
                return new arVviDp(0, intValue2 - ((int) (j4 & 4294967295L)));
            case 23:
                VaAjn vaAjn5 = (VaAjn) obj;
                Integer ezDzCv6 = vaAjn5.ezDzCv6();
                if (ezDzCv6 == null) {
                    return null;
                }
                int intValue3 = ezDzCv6.intValue();
                long j5 = vaAjn5.UgSSdblux;
                int Ads_i8 = daAp3zg.ezDzCv6;
                return new arVviDp(((int) (j5 & 4294967295L)) - intValue3, 0);
            case 24:
                VaAjn vaAjn6 = (VaAjn) obj;
                Integer whjgU2 = vaAjn6.whjgU();
                if (whjgU2 == null) {
                    return null;
                }
                int intValue4 = whjgU2.intValue();
                long j6 = vaAjn6.UgSSdblux;
                int UI_i9 = daAp3zg.ezDzCv6;
                return new arVviDp(0, intValue4 - ((int) (j6 & 4294967295L)));
            case 25:
                List list2 = (List) obj;
                Object obj2 = list2.get(1);
                obj2.getClass();
                m2OfPOg7 m2ofpog7 = ((Boolean) obj2).booleanValue() ? m2OfPOg7.ADIKda : m2OfPOg7.AAWjF6fH;
                Object obj3 = list2.get(0);
                obj3.getClass();
                return new xPzoRE(m2ofpog7, ((Float) obj3).floatValue());
            case 26:
                return rHta768t;
            case 27:
                return Boolean.valueOf(!EffectDef_ahYTF0COw.nxY6Wnl(((Character) obj).charValue()));
            case 28:
                jtMa5 jtma5 = PoseTrack_SOH0xex.f6rOkeW;
                return rHta768t;
            default:
                EMVySC3 eMVySC3 = (EMVySC3) obj;
                Object obj4 = eMVySC3.f6rOkeW;
                if (!(obj4 instanceof NQEN9) || (f6rOkeW = ((NQEN9) obj4).f6rOkeW()) == null || (f6rOkeW.f6rOkeW == null && f6rOkeW.whjgU == null && f6rOkeW.ezDzCv6 == null && f6rOkeW.ul9uLJUM == null)) {
                    return oq9Xze3p.nxY6Wnl(eMVySC3);
                }
                Object obj5 = eMVySC3.f6rOkeW;
                obj5.getClass();
                mNIwt f6rOkeW2 = ((NQEN9) obj5).f6rOkeW();
                if (f6rOkeW2 == null || (lgwbz1j = f6rOkeW2.f6rOkeW) == null) {
                    lgwbz1j = new lgwbZ1J(0L, 0L, (ZSYDwg6) null, (guTeYB) null, (WBBd5wyS) null, (lCFmWy0v) null, (String) null, 0L, (eCyatNGFH) null, (ecOudK) null, (A92Mc) null, 0L, (YTBtfvRE4) null, (PjpjxCns) null, 65535);
                }
                return oq9Xze3p.nxY6Wnl(eMVySC3, new EMVySC3(lgwbz1j, eMVySC3.whjgU, eMVySC3.ezDzCv6));
        }
    }
}
