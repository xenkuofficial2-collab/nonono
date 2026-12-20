package defpackage;

import java.Ads_io.File;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class B3boyOt implements OeH2scV0n {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ B3boyOt(Object obj, boolean Ads_z, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.AAWjF6fH = Ads_z;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        Y5jj7 ADIKda;
        Object qTFpCLH;
        Object qTFpCLH2;
        int i = this.ADIKda;
        boolean Ads_z = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj = this.QVd7WzeM;
        switch (i) {
            case 0:
                UI_aDP1pn6EH adp1pn6eh = (UI_aDP1pn6EH) obj;
                if (Ads_z && (ADIKda = adp1pn6eh.ADIKda()) != null) {
                    ((cTdogJy) ADIKda).VqSO4Lt(rHta768t);
                    break;
                }
                break;
            case 1:
                OeH2scV0n oeH2scV0n = (OeH2scV0n) obj;
                if (!Ads_z) {
                    oeH2scV0n.f6rOkeW();
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                String str2 = Timeline_EckHGY.UgSSdblux;
                if (str2 != null) {
                    LinkedHashMap linkedHashMap = Timeline_EckHGY.l844Z;
                    e1XgQsvpp e1xgqsvpp = (e1XgQsvpp) linkedHashMap.get(str);
                    if (e1xgqsvpp != null) {
                        String VqSO4Lt = cJndfciT.VqSO4Lt(str2, "/", str, "/.disabled");
                        boolean z2 = this.AAWjF6fH;
                        if (z2) {
                            File file = new File(VqSO4Lt);
                            if (file.exists()) {
                                try {
                                    qTFpCLH2 = Boolean.valueOf(GQ54eJClC.Jtx7w0m(file));
                                } catch (Throwable th) {
                                    qTFpCLH2 = new DataModel_QTFpCLH(th);
                                }
                                Object obj2 = Boolean.FALSE;
                                if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                                    qTFpCLH2 = obj2;
                                }
                                if (((Boolean) qTFpCLH2).booleanValue()) {
                                    file.exists();
                                }
                            }
                        } else {
                            byte[] bArr = new byte[0];
                            try {
                                File file2 = new File(VqSO4Lt);
                                File parentFile = file2.getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                }
                                GQ54eJClC.Kw4VCW3(file2, bArr);
                                qTFpCLH = Boolean.TRUE;
                            } catch (Throwable th2) {
                                qTFpCLH = new DataModel_QTFpCLH(th2);
                            }
                            Object obj3 = Boolean.FALSE;
                            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                qTFpCLH = obj3;
                            }
                        }
                        linkedHashMap.put(str, new e1XgQsvpp(FwjSc.f6rOkeW(e1xgqsvpp.f6rOkeW, z2, 0L, null, 7167), e1xgqsvpp.whjgU, e1xgqsvpp.ezDzCv6));
                        Timeline_EckHGY eckHGY = Timeline_EckHGY.f6rOkeW;
                        Timeline_EckHGY.ul9uLJUM();
                        break;
                    }
                }
                break;
            default:
                ((DiUbf) obj).QVd7WzeM.setValue(Boolean.valueOf(!Ads_z));
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ B3boyOt(boolean Ads_z, Object obj, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = obj;
    }
}
