package defpackage;

import java.Ads_io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class qvLrDS implements dLG4I {
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ qvLrDS(Graphics_yhKfRoIU yhkfroiu) {
        this.ADIKda = 24;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                return rHta768t;
            case 1:
                return rHta768t;
            case 2:
                return rHta768t;
            case 3:
                Map singletonMap = Collections.singletonMap("evolution", Float.valueOf(((Float) obj).floatValue() * 2.5f));
                singletonMap.getClass();
                return singletonMap;
            case 4:
                Map singletonMap2 = Collections.singletonMap("evolution", Float.valueOf(((Float) obj).floatValue() * 1.5f));
                singletonMap2.getClass();
                return singletonMap2;
            case 5:
                ((Long) obj).getClass();
                return rHta768t;
            case 6:
                ((Long) obj).getClass();
                return rHta768t;
            case 7:
                l7wYZH l7wyzh = (l7wYZH) obj;
                l7wyzh.getClass();
                return l7wYZH.f6rOkeW(l7wyzh, null, null, null, null, null, !l7wyzh.UgSSdblux, null, null, 223);
            case 8:
                return v9PYFr2V.HFMOOd6dn(((Integer) obj).intValue(), "%");
            case 9:
                return v9PYFr2V.HFMOOd6dn(((Integer) obj).intValue(), " px");
            case 10:
                String str = (String) obj;
                str.getClass();
                return str + "_" + Graphics_BpEJa7.f6rOkeW.updateAndGet(new yZr6WWeHK());
            case 11:
                int i2 = PoseTrack_rfFmAGly.whjgU;
                return Boolean.TRUE;
            case 12:
                PoseTrack_OftZSR.HFMOOd6dn((ve0l8Zy8R) obj);
                return rHta768t;
            case 13:
                VI0YGtRVO[] vI0YGtRVOArr = PoseTrack_OftZSR.f6rOkeW;
                ((ve0l8Zy8R) obj).ETXmI(bY4lO.LjzdkTaiR, rHta768t);
                return rHta768t;
            case 14:
                ((String) obj).getClass();
                return rHta768t;
            case 15:
                ((File) obj).getClass();
                return rHta768t;
            case 16:
                ((Float) obj).getClass();
                return rHta768t;
            case 17:
                SuirMGP suirMGP = (SuirMGP) obj;
                suirMGP.getClass();
                long j = 0;
                while (suirMGP.whjgU.values().iterator().hasNext()) {
                    j += ((lSDO98) r14.next()).ezDzCv6.length;
                }
                F6ohoFf f6ohoFf = suirMGP.ul9uLJUM;
                long f6rOkeW = j + (f6ohoFf != null ? f6ohoFf.f6rOkeW() : 0L);
                long j2 = 0;
                for (NgIcUzJPz ngIcUzJPz : suirMGP.f6rOkeW) {
                    j2 += (ngIcUzJPz.pCMOplmOO != null ? ((float[]) r7.l844Z).length * 4 : 0L) + (ngIcUzJPz.UgSSdblux != null ? (UI_r6.whjgU.length * 4) + (UI_r6.f6rOkeW.length * 4) : 0L);
                }
                long j3 = f6rOkeW + j2;
                faUi95Od faui95od = suirMGP.l844Z;
                return Long.valueOf(j3 + (faui95od != null ? faui95od.f6rOkeW() : 0L) > PoseTrack_enhMgvW.ul9uLJUM ? Long.MAX_VALUE : suirMGP.f6rOkeW());
            case 18:
                int intValue = ((Integer) obj).intValue();
                String pCMOplmOO = intValue == 0 ? "uTexture" : lwH0w.pCMOplmOO(intValue, "uColor");
                String yzolvGg = lwH0w.yzolvGg("vec2(uFallback[", "], uFallbackLow[", intValue, "])", intValue);
                StringBuilder sb = new StringBuilder("    vec4 c");
                sb.append(intValue);
                sb.append(" = texture2D(");
                sb.append(pCMOplmOO);
                sb.append(", vTex);\n    vec3 k");
                H6OWkXZ5h.nccOKIk2y(intValue, intValue, " = vec3(surface(uDepth", ", ", sb);
                sb.append(yzolvGg);
                sb.append("), -");
                sb.append(intValue);
                sb.append(".0);");
                return sb.toString();
            case 19:
                DataModel_yluye yluyeVar = (DataModel_yluye) obj;
                yluyeVar.getClass();
                int intValue2 = ((Number) yluyeVar.ADIKda).intValue();
                int intValue3 = ((Number) yluyeVar.AAWjF6fH).intValue();
                StringBuilder qLct9R1Ik = lwH0w.qLct9R1Ik("    order(c", ", k", intValue2, ", c", intValue2);
                qLct9R1Ik.append(intValue3);
                qLct9R1Ik.append(", k");
                qLct9R1Ik.append(intValue3);
                qLct9R1Ik.append(");");
                return qLct9R1Ik.toString();
            case 20:
                return lwH0w.ADIKda(((Integer) obj).intValue(), "    o += (1.0 - o.a) * c", ";");
            case 21:
                return lwH0w.ADIKda(((Integer) obj).intValue(), "uniform vec4 uMorph", ";");
            case 22:
                int intValue4 = ((Integer) obj).intValue();
                StringBuilder qLct9R1Ik2 = lwH0w.qLct9R1Ik("\n                    if (aMorphRow >= 0.0 && uMorph", ".y != 0.0) {\n                        morphPosition += morphDelta(uMorph", intValue4, ".x, 0.0) * uMorph", intValue4);
                H6OWkXZ5h.nccOKIk2y(intValue4, intValue4, ".y;\n                        morphNormal += morphDelta(uMorph", ".x, 1.0) * uMorph", qLct9R1Ik2);
                H6OWkXZ5h.nccOKIk2y(intValue4, intValue4, ".y;\n                        morphTangent += morphDelta(uMorph", ".x, 2.0) * uMorph", qLct9R1Ik2);
                qLct9R1Ik2.append(intValue4);
                qLct9R1Ik2.append(".y;\n                    }\n                ");
                return ziIvO.nccOKIk2y(qLct9R1Ik2.toString());
            case 23:
                WfefWIz4 wfefWIz4 = (WfefWIz4) obj;
                wfefWIz4.getClass();
                wfefWIz4.f6rOkeW();
                return rHta768t;
            case 24:
                String str2 = (String) obj;
                str2.getClass();
                Graphics_yhKfRoIU.UwABhz(str2);
                return str2;
            case 25:
                ((Integer) obj).getClass();
                return 0;
            case 26:
                OeH2scV0n oeH2scV0n = (OeH2scV0n) obj;
                oeH2scV0n.getClass();
                EffectDef_kpF3wsvz.udFZ2CUi(VLibvLcJ.wZgCypW, null, null, new YI9iFzkso(oeH2scV0n, null, 5), 3);
                return rHta768t;
            case 27:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 28:
                ((Integer) obj).intValue();
                throw new IllegalStateException("Preset sphere has Ads_no Matcap material");
            default:
                R9L5E r9l5e = (R9L5E) obj;
                r9l5e.getClass();
                return Boolean.valueOf(r9l5e.ezDzCv6().length() > 0);
        }
    }

    public /* synthetic */ qvLrDS(int i) {
        this.ADIKda = i;
    }
}
