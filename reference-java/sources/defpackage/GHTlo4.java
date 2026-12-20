package defpackage;

import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final /* synthetic */ class GHTlo4 implements dLG4I {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ int QVd7WzeM;

    public /* synthetic */ GHTlo4(int i, bcOBOeMNL bcoboemnl, boolean Ads_z) {
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = i;
        this.ETXmI = bcoboemnl;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        boolean matches;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.ETXmI;
        int i2 = this.QVd7WzeM;
        boolean Ads_z = this.AAWjF6fH;
        switch (i) {
            case 0:
                ve0l8Zy8R ve0l8zy8r = (ve0l8Zy8R) obj;
                ve0l8zy8r.getClass();
                PoseTrack_OftZSR.UgSSdblux(ve0l8zy8r, Ads_z);
                PoseTrack_OftZSR.whjgU(ve0l8zy8r, ((clnTCv2M) obj2).getColor() + " " + (i2 + 1));
                break;
            default:
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj2;
                TYxuuP tYxuuP = (TYxuuP) obj;
                tYxuuP.getClass();
                Zmx3Uz2p zmx3Uz2p = tYxuuP.f6rOkeW;
                if (Ads_z) {
                    String str = zmx3Uz2p.AAWjF6fH;
                    str.getClass();
                    Pattern compile = Pattern.compile("[+-]?\\d*(?:[xX][+-]?\\d*(?:[.,]\\d{0," + i2 + "})?|[.,]\\d{0," + i2 + "})?°?");
                    compile.getClass();
                    matches = compile.matcher(str).matches();
                } else {
                    String str2 = zmx3Uz2p.AAWjF6fH;
                    str2.getClass();
                    Pattern compile2 = Pattern.compile(i2 <= 0 ? "-?\\d*" : lwH0w.ADIKda(i2, "-?\\d*([.,]\\d{0,", "})?"));
                    compile2.getClass();
                    matches = compile2.matcher(str2).matches();
                }
                if (matches) {
                    bcoboemnl.setValue(tYxuuP);
                    break;
                }
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ GHTlo4(boolean Ads_z, clnTCv2M clntcv2m, int i) {
        this.AAWjF6fH = Ads_z;
        this.ETXmI = clntcv2m;
        this.QVd7WzeM = i;
    }
}
