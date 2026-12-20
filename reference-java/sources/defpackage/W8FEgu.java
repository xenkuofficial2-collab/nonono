package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class W8FEgu implements dLG4I {
    public final /* synthetic */ Context AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ bcOBOeMNL QVd7WzeM;

    public /* synthetic */ W8FEgu(Context context, bcOBOeMNL bcoboemnl, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = context;
        this.QVd7WzeM = bcoboemnl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [bcOBOeMNL] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        ?? tDwmhV29;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        ?? r3 = this.QVd7WzeM;
        Context context = this.AAWjF6fH;
        switch (i) {
            case 0:
                jpJVk jpjvk = (jpJVk) obj;
                jpjvk.getClass();
                List list = m6o74.f6rOkeW;
                context.getClass();
                List<jpJVk> ul9uLJUM = m6o74.ul9uLJUM(context, "pinned");
                if (!ul9uLJUM.isEmpty()) {
                    for (jpJVk jpjvk2 : ul9uLJUM) {
                        UWR1GYI6 uwr1gyi6 = jpJVk.f6rOkeW;
                        if (jpjvk2.f6rOkeW(jpjvk)) {
                            tDwmhV29 = new ArrayList();
                            for (Object obj2 : ul9uLJUM) {
                                if (!((jpJVk) obj2).f6rOkeW(jpjvk)) {
                                    tDwmhV29.add(obj2);
                                }
                            }
                            m6o74.l844Z(context, "pinned", tDwmhV29);
                            r3.setValue(tDwmhV29);
                            break;
                        }
                    }
                }
                tDwmhV29 = BVWVeKmIb.tDwmhV29(BVWVeKmIb.UwABhz(ul9uLJUM, Timeline_xc1.LjzdkTaiR(jpjvk)), 12);
                m6o74.l844Z(context, "pinned", tDwmhV29);
                r3.setValue(tDwmhV29);
            case 1:
                r3.setValue(EffectDef_rFNUJbAal.QVd7WzeM(context, ((Long) obj).longValue()));
                break;
            case 2:
                r3.setValue(EffectDef_rFNUJbAal.jFnKp(context, ((Long) obj).longValue()));
                break;
            case 3:
                r3.setValue(EffectDef_rFNUJbAal.QVd7WzeM(context, ((Long) obj).longValue()));
                break;
            case 4:
                r3.setValue(EffectDef_rFNUJbAal.jFnKp(context, ((Long) obj).longValue()));
                break;
            case 5:
                r3.setValue(EffectDef_rFNUJbAal.QVd7WzeM(context, ((Long) obj).longValue()));
                break;
            case 6:
                r3.setValue(EffectDef_rFNUJbAal.jFnKp(context, ((Long) obj).longValue()));
                break;
            case 7:
                r3.setValue(EffectDef_rFNUJbAal.QVd7WzeM(context, ((Long) obj).longValue()));
                break;
            case 8:
                r3.setValue(EffectDef_rFNUJbAal.jFnKp(context, ((Long) obj).longValue()));
                break;
            case 9:
                r3.setValue(EffectDef_rFNUJbAal.QVd7WzeM(context, ((Long) obj).longValue()));
                break;
            case 10:
                r3.setValue(EffectDef_rFNUJbAal.jFnKp(context, ((Long) obj).longValue()));
                break;
            case 11:
                r3.setValue(EffectDef_rFNUJbAal.QVd7WzeM(context, ((Long) obj).longValue()));
                break;
            case 12:
                r3.setValue(EffectDef_rFNUJbAal.jFnKp(context, ((Long) obj).longValue()));
                break;
            case 13:
                r3.setValue(EffectDef_rFNUJbAal.QVd7WzeM(context, ((Long) obj).longValue()));
                break;
            case 14:
                r3.setValue(EffectDef_rFNUJbAal.jFnKp(context, ((Long) obj).longValue()));
                break;
            case 15:
                r3.setValue(EffectDef_rFNUJbAal.QVd7WzeM(context, ((Long) obj).longValue()));
                break;
            case 16:
                r3.setValue(EffectDef_rFNUJbAal.jFnKp(context, ((Long) obj).longValue()));
                break;
            case 17:
                r3.setValue(EffectDef_rFNUJbAal.QVd7WzeM(context, ((Long) obj).longValue()));
                break;
            case 18:
                r3.setValue(EffectDef_rFNUJbAal.jFnKp(context, ((Long) obj).longValue()));
                break;
            case 19:
                r3.setValue(EffectDef_rFNUJbAal.QVd7WzeM(context, ((Long) obj).longValue()));
                break;
            case 20:
                r3.setValue(EffectDef_rFNUJbAal.jFnKp(context, ((Long) obj).longValue()));
                break;
            case 21:
                oV6mVb ov6mvb = (oV6mVb) obj;
                ov6mvb.getClass();
                r3.setValue(ov6mvb);
                context.getClass();
                WorkMgr_ODfsaj udFZ2CUi = EffectDef_merbN6e.udFZ2CUi(context, "keyflow_settings");
                if (ov6mvb.equals(oV6mVb.ezDzCv6)) {
                    ((SharedPreferences) udFZ2CUi.AAWjF6fH).edit().remove("export_bitrate").apply();
                    break;
                } else {
                    udFZ2CUi.wZgCypW("export_bitrate", ov6mvb.f6rOkeW.ADIKda + ":" + EffectDef_VVuLd.LjzdkTaiR(EffectDef_VVuLd.IexGxNR(ov6mvb.whjgU)));
                    break;
                }
            case 22:
                r3.setValue(EffectDef_rFNUJbAal.QVd7WzeM(context, ((Long) obj).longValue()));
                break;
            case 23:
                r3.setValue(EffectDef_rFNUJbAal.jFnKp(context, ((Long) obj).longValue()));
                break;
            case 24:
                NwgEerz nwgEerz = (NwgEerz) obj;
                nwgEerz.getClass();
                r3.setValue(nwgEerz);
                context.getClass();
                EffectDef_merbN6e.udFZ2CUi(context, "keyflow_settings").wZgCypW("replace_media_fit", nwgEerz.name());
                break;
            case 25:
                JdZMxY jdZMxY = (JdZMxY) obj;
                jdZMxY.getClass();
                r3.setValue(jdZMxY);
                context.getClass();
                EffectDef_merbN6e.udFZ2CUi(context, "keyflow_settings").wZgCypW("import_arrangement", jdZMxY.name());
                break;
            default:
                s1O9w6Ua s1o9w6ua = (s1O9w6Ua) obj;
                s1o9w6ua.getClass();
                String str = s1o9w6ua.f6rOkeW;
                context.getClass();
                str.getClass();
                List LjzdkTaiR = EffectDef_sTjtLM2WD.LjzdkTaiR(context);
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : LjzdkTaiR) {
                    if (!EffectDef_kpF3wsvz.efpUr(((s1O9w6Ua) obj3).f6rOkeW, str)) {
                        arrayList.add(obj3);
                    }
                }
                EffectDef_sTjtLM2WD.nccOKIk2y(context, arrayList);
                r3.setValue(arrayList);
                break;
        }
        return rHta768t;
    }
}
