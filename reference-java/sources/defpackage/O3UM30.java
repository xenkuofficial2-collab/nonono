package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class O3UM30 implements dLG4I {
    public final /* synthetic */ dLG4I AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ bcOBOeMNL QVd7WzeM;

    public /* synthetic */ O3UM30(dLG4I dlg4i, bcOBOeMNL bcoboemnl, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = dlg4i;
        this.QVd7WzeM = bcoboemnl;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        Float ul9uLJUM;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        bcOBOeMNL bcoboemnl = this.QVd7WzeM;
        dLG4I dlg4i = this.AAWjF6fH;
        switch (i) {
            case 0:
                String str = (String) obj;
                str.getClass();
                bcoboemnl.setValue(str);
                Float YjE2wtb2 = HmzFimK.YjE2wtb2(str);
                if (YjE2wtb2 != null) {
                    Float f = Math.abs(YjE2wtb2.floatValue()) <= Float.MAX_VALUE ? YjE2wtb2 : null;
                    if (f != null) {
                        dlg4i.invoke(f);
                        break;
                    }
                }
                break;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                bcoboemnl.setValue(Boolean.FALSE);
                dlg4i.invoke(str2);
                break;
            case 2:
                String str3 = (String) obj;
                str3.getClass();
                if (!EffectDef_kpF3wsvz.efpUr(str3, (String) bcoboemnl.getValue())) {
                    bcoboemnl.setValue(str3);
                    dlg4i.invoke(str3);
                    break;
                }
                break;
            case 3:
                String str4 = (String) obj;
                str4.getClass();
                StringBuilder sb = new StringBuilder();
                int length = str4.length();
                for (int i2 = 0; i2 < length; i2++) {
                    char charAt = str4.charAt(i2);
                    if (Character.isDigit(charAt) || charAt == '.' || charAt == ',') {
                        sb.append(charAt);
                    }
                }
                String DVehOvVpO = FrFCZD.DVehOvVpO(6, sb.toString());
                bcoboemnl.setValue(DVehOvVpO);
                String replace = DVehOvVpO.replace(',', '.');
                replace.getClass();
                Float YjE2wtb22 = HmzFimK.YjE2wtb2(replace);
                if (YjE2wtb22 != null) {
                    float floatValue = YjE2wtb22.floatValue();
                    if (1.0f <= floatValue && floatValue <= 100.0f && (ul9uLJUM = EffectDef_kpF3wsvz.ul9uLJUM(DVehOvVpO)) != null) {
                        dlg4i.invoke(ul9uLJUM);
                        break;
                    }
                }
                break;
            case 4:
                TYxuuP tYxuuP = (TYxuuP) obj;
                tYxuuP.getClass();
                bcoboemnl.setValue(tYxuuP);
                dlg4i.invoke(tYxuuP.f6rOkeW.AAWjF6fH);
                break;
            default:
                w0ntNMG w0ntnmg = (w0ntNMG) obj;
                w0ntnmg.getClass();
                if (EffectDef_kpF3wsvz.efpUr((String) bcoboemnl.getValue(), w0ntnmg.f6rOkeW)) {
                    bcoboemnl.setValue(null);
                }
                dlg4i.invoke(w0ntnmg);
                break;
        }
        return rHta768t;
    }
}
