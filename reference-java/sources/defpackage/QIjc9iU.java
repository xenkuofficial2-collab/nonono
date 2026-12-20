package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class QIjc9iU implements dLG4I {
    public final /* synthetic */ bcOBOeMNL AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ QIjc9iU(bcOBOeMNL bcoboemnl, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = bcoboemnl;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        bcOBOeMNL bcoboemnl = this.AAWjF6fH;
        switch (i) {
            case 0:
                EuNWYEeI euNWYEeI = (EuNWYEeI) obj;
                euNWYEeI.getClass();
                bcoboemnl.setValue(Boolean.valueOf(euNWYEeI.whjgU()));
                break;
            case 1:
                bcoboemnl.setValue((HCC68jVF) obj);
                break;
            case 2:
                TYxuuP tYxuuP = (TYxuuP) obj;
                tYxuuP.getClass();
                String str = tYxuuP.f6rOkeW.AAWjF6fH;
                if (str.length() == 0 || str.equals("-") || IfHYK.wDcZsq(10, str) != null) {
                    bcoboemnl.setValue(tYxuuP);
                    break;
                }
                break;
            case 3:
                ((OeH2scV0n) bcoboemnl.getValue()).f6rOkeW();
                break;
            case 4:
                bcoboemnl.setValue((HCC68jVF) obj);
                break;
            case 5:
                List list = (List) obj;
                if (bcoboemnl != null) {
                    bcoboemnl.setValue(list);
                    break;
                }
                break;
            case 6:
                qRwOEwYe qrwoewye = (qRwOEwYe) obj;
                bcoboemnl.setValue(qrwoewye.ezDzCv6 ? qrwoewye.whjgU : qrwoewye.f6rOkeW);
                break;
            case 7:
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                gH189hEdB.getClass();
                EffectDef_mkhcLAB.Nz1TwXGk(gH189hEdB, ((float[]) bcoboemnl.getValue())[0] / 360.0f);
                break;
            case 8:
                ((HSWWpyqj) obj).getClass();
                break;
            case 9:
                Float f = (Float) obj;
                f.getClass();
                ((dLG4I) bcoboemnl.getValue()).invoke(f);
                break;
            case 10:
                F8Zhz f8Zhz = (F8Zhz) obj;
                f8Zhz.getClass();
                bcoboemnl.setValue(f8Zhz);
                break;
            case 11:
                tjvwl tjvwlVar = EffectDef_gcCRFU.f6rOkeW;
                bcoboemnl.setValue(Boolean.TRUE);
                break;
            case 12:
                tjvwl tjvwlVar2 = EffectDef_gcCRFU.f6rOkeW;
                ((OeH2scV0n) bcoboemnl.getValue()).f6rOkeW();
                break;
            case 13:
                String str2 = (String) obj;
                str2.getClass();
                bcoboemnl.setValue(FrFCZD.DVehOvVpO(80, str2));
                break;
            case 14:
                String str3 = (String) obj;
                str3.getClass();
                bcoboemnl.setValue(str3);
                break;
            case 15:
                String str4 = (String) obj;
                str4.getClass();
                bcoboemnl.setValue(FrFCZD.DVehOvVpO(80, str4));
                break;
            case 16:
                bcoboemnl.setValue((DataModel_yluye) EffectDef_NDs8Sf.f6rOkeW.get(((Integer) obj).intValue()));
                break;
            case 17:
                String str5 = (String) obj;
                str5.getClass();
                bcoboemnl.setValue(new ChBnp(str5));
                break;
            case 18:
                String str6 = (String) obj;
                str6.getClass();
                bcoboemnl.setValue(FrFCZD.DVehOvVpO(80, str6));
                break;
            case 19:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                bcoboemnl.setValue(bool);
                break;
            case 20:
                String str7 = (String) obj;
                str7.getClass();
                bcoboemnl.setValue(str7);
                break;
            case 21:
                Integer num = (Integer) obj;
                num.intValue();
                bcoboemnl.setValue(num);
                break;
            case 22:
                String str8 = (String) obj;
                str8.getClass();
                bcoboemnl.setValue(str8);
                break;
            case 23:
                String str9 = (String) obj;
                str9.getClass();
                bcoboemnl.setValue(str9);
                break;
            case 24:
                bcoboemnl.setValue((J2DyI) obj);
                break;
            case 25:
                String str10 = (String) obj;
                str10.getClass();
                bcoboemnl.setValue(str10);
                break;
            case 26:
                Rm7UYhg rm7UYhg = (Rm7UYhg) obj;
                rm7UYhg.getClass();
                bcoboemnl.setValue(rm7UYhg);
                break;
            case 27:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                bcoboemnl.setValue(bool2);
                break;
            case 28:
                PoseTrack_GLtgT5Hin gLtgT5Hin = (PoseTrack_GLtgT5Hin) obj;
                gLtgT5Hin.getClass();
                bcoboemnl.setValue(gLtgT5Hin);
                break;
            default:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                bcoboemnl.setValue(bool3);
                break;
        }
        return rHta768t;
    }
}
