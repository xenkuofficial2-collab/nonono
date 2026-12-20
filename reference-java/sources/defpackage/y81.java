package defpackage;

import java.Ads_io.ByteArrayInputStream;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import org.mozilla.javascript.ES6Iterator;

/* loaded from: classes2.dex */
public final class y81 {
    public static final Charset whjgU = Charset.forName("UTF-8");
    public final ByteArrayInputStream f6rOkeW;

    public y81(ByteArrayInputStream byteArrayInputStream) {
        this.f6rOkeW = byteArrayInputStream;
    }

    public static int whjgU(sl1 sl1Var) {
        if (!(sl1Var instanceof wl1)) {
            Analytics_hLre3N.ETXmI("invalid key id: not a JSON primitive");
            return 0;
        }
        if (!(sl1Var.pCMOplmOO().ADIKda instanceof Number)) {
            Analytics_hLre3N.ETXmI("invalid key id: not a JSON number");
            return 0;
        }
        Number ETXmI = sl1Var.pCMOplmOO().ETXmI();
        try {
            if (!(ETXmI instanceof mc1)) {
                throw new IllegalArgumentException("does not contain a parsed number.");
            }
            long parseLong = Long.parseLong(((mc1) ETXmI).ADIKda);
            if (parseLong <= 4294967295L && parseLong >= -2147483648L) {
                return (int) parseLong;
            }
            Analytics_hLre3N.ETXmI("invalid key id");
            return 0;
        } catch (NumberFormatException e) {
            throw new IOException(e);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0170 A[Catch: all -> 0x002f, UnsupportedOperationException -> 0x0032, IllegalStateException -> 0x0035, vl1 -> 0x0038, TryCatch #3 {all -> 0x002f, blocks: (B:3:0x0016, B:4:0x0023, B:6:0x002b, B:8:0x003b, B:10:0x0054, B:12:0x005c, B:14:0x0066, B:16:0x0070, B:18:0x0083, B:20:0x0089, B:22:0x009b, B:24:0x00a1, B:26:0x00a7, B:28:0x00ad, B:30:0x00b5, B:40:0x0100, B:46:0x015a, B:48:0x0170, B:50:0x0176, B:52:0x017c, B:58:0x01e9, B:60:0x0214, B:61:0x021d, B:79:0x021e, B:80:0x0225, B:84:0x0226, B:85:0x022f, B:100:0x0230, B:101:0x0239, B:112:0x023a, B:113:0x0241, B:115:0x0242, B:116:0x0249, B:121:0x024a, B:124:0x0254, B:125:0x025b, B:126:0x025c, B:127:0x0263, B:128:0x0264, B:129:0x026b, B:136:0x026c, B:137:0x0271), top: B:2:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x021e A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0226 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hh1 f6rOkeW() {
        int i;
        String l844Z;
        int i2;
        DataModel_bm1 bm1Var;
        String str = "status";
        String str2 = "keyData";
        ByteArrayInputStream byteArrayInputStream = this.f6rOkeW;
        try {
            try {
                int i3 = m91.f6rOkeW;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = byteArrayInputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                ul1 UgSSdblux = PoseTrack_WFQv2VwP.JDp16(new String(byteArrayOutputStream.toByteArray(), whjgU)).UgSSdblux();
                DataModel_bm1 bm1Var2 = UgSSdblux.ADIKda;
                if (!bm1Var2.containsKey("key")) {
                    throw new vl1("invalid keyset: Ads_no key");
                }
                sl1 ETXmI = UgSSdblux.ETXmI("key");
                if (!(ETXmI instanceof rl1)) {
                    throw new vl1("invalid keyset: key must be an array");
                }
                ArrayList arrayList = ((rl1) ETXmI).ADIKda;
                if (arrayList.size() == 0) {
                    throw new vl1("invalid keyset: key Net_is empty");
                }
                eh1 JDp16 = hh1.JDp16();
                if (bm1Var2.containsKey("primaryKeyId")) {
                    int whjgU2 = whjgU(UgSSdblux.ETXmI("primaryKeyId"));
                    JDp16.whjgU();
                    ((hh1) JDp16.AAWjF6fH).rDKpR1(whjgU2);
                }
                int i4 = 0;
                while (i4 < arrayList.size()) {
                    ul1 UgSSdblux2 = ((sl1) arrayList.get(i4)).UgSSdblux();
                    DataModel_bm1 bm1Var3 = UgSSdblux2.ADIKda;
                    if (!bm1Var3.containsKey(str2) || !bm1Var3.containsKey(str) || !bm1Var3.containsKey("keyId") || !bm1Var3.containsKey("outputPrefixType")) {
                        throw new vl1("invalid key");
                    }
                    sl1 ETXmI2 = UgSSdblux2.ETXmI(str2);
                    if (!(ETXmI2 instanceof ul1)) {
                        throw new vl1("invalid key: keyData must be an object");
                    }
                    fh1 wG8XtF = gh1.wG8XtF();
                    String l844Z2 = UgSSdblux2.ETXmI(str).l844Z();
                    String str3 = str;
                    int hashCode = l844Z2.hashCode();
                    String str4 = str2;
                    if (hashCode == -891611359) {
                        if (!l844Z2.equals("ENABLED")) {
                            throw new vl1("unknown status: ".concat(l844Z2));
                        }
                        i = 3;
                        wG8XtF.whjgU();
                        ((gh1) wG8XtF.AAWjF6fH).lfEweIeJ(i);
                        int whjgU3 = whjgU(UgSSdblux2.ETXmI("keyId"));
                        wG8XtF.whjgU();
                        ((gh1) wG8XtF.AAWjF6fH).wDcZsq(whjgU3);
                        l844Z = UgSSdblux2.ETXmI("outputPrefixType").l844Z();
                        int i5 = 6;
                        switch (l844Z.hashCode()) {
                            case -2053249079:
                                break;
                            case 80904:
                                break;
                            case 2575090:
                                break;
                            case 1761684556:
                                break;
                        }
                        throw new vl1("unknown output prefix type: ".concat(l844Z));
                    }
                    if (hashCode == 478389753) {
                        if (!l844Z2.equals("DESTROYED")) {
                            throw new vl1("unknown status: ".concat(l844Z2));
                        }
                        i = 5;
                        wG8XtF.whjgU();
                        ((gh1) wG8XtF.AAWjF6fH).lfEweIeJ(i);
                        int whjgU32 = whjgU(UgSSdblux2.ETXmI("keyId"));
                        wG8XtF.whjgU();
                        ((gh1) wG8XtF.AAWjF6fH).wDcZsq(whjgU32);
                        l844Z = UgSSdblux2.ETXmI("outputPrefixType").l844Z();
                        int UI_i52 = 6;
                        switch (l844Z.hashCode()) {
                            case -2053249079:
                                break;
                            case 80904:
                                break;
                            case 2575090:
                                break;
                            case 1761684556:
                                break;
                        }
                        throw new vl1("unknown output prefix type: ".concat(l844Z));
                    }
                    if (hashCode == 1053567612 && l844Z2.equals("DISABLED")) {
                        i = 4;
                        wG8XtF.whjgU();
                        ((gh1) wG8XtF.AAWjF6fH).lfEweIeJ(i);
                        int whjgU322 = whjgU(UgSSdblux2.ETXmI("keyId"));
                        wG8XtF.whjgU();
                        ((gh1) wG8XtF.AAWjF6fH).wDcZsq(whjgU322);
                        l844Z = UgSSdblux2.ETXmI("outputPrefixType").l844Z();
                        int i522 = 6;
                        switch (l844Z.hashCode()) {
                            case -2053249079:
                                if (!l844Z.equals("LEGACY")) {
                                    break;
                                } else {
                                    i2 = 4;
                                    wG8XtF.whjgU();
                                    ((gh1) wG8XtF.AAWjF6fH).j8bBm6Bc(i2);
                                    ul1 UgSSdblux3 = ETXmI2.UgSSdblux();
                                    bm1Var = UgSSdblux3.ADIKda;
                                    if (bm1Var.containsKey("typeUrl") || !bm1Var.containsKey(ES6Iterator.VALUE_PROPERTY) || !bm1Var.containsKey("keyMaterialType")) {
                                        throw new vl1("invalid keyData");
                                    }
                                    byte[] f6rOkeW = bl1.f6rOkeW(UgSSdblux3.ETXmI(ES6Iterator.VALUE_PROPERTY).l844Z());
                                    zg1 wG8XtF2 = ah1.wG8XtF();
                                    String l844Z3 = UgSSdblux3.ETXmI("typeUrl").l844Z();
                                    wG8XtF2.whjgU();
                                    ((ah1) wG8XtF2.AAWjF6fH).wDcZsq(l844Z3);
                                    nm1 efpUr = pm1.efpUr(f6rOkeW, 0, f6rOkeW.length);
                                    wG8XtF2.whjgU();
                                    ((ah1) wG8XtF2.AAWjF6fH).JDp16(efpUr);
                                    String l844Z4 = UgSSdblux3.ETXmI("keyMaterialType").l844Z();
                                    switch (l844Z4.hashCode()) {
                                        case -1881281466:
                                            if (!l844Z4.equals("REMOTE")) {
                                                throw new vl1("unknown key material type: ".concat(l844Z4));
                                            }
                                            break;
                                        case -1609477353:
                                            if (!l844Z4.equals("SYMMETRIC")) {
                                                throw new vl1("unknown key material type: ".concat(l844Z4));
                                            }
                                            i522 = 3;
                                            break;
                                        case 249237018:
                                            if (!l844Z4.equals("ASYMMETRIC_PRIVATE")) {
                                                throw new vl1("unknown key material type: ".concat(l844Z4));
                                            }
                                            i522 = 4;
                                            break;
                                        case 1534613202:
                                            if (!l844Z4.equals("ASYMMETRIC_PUBLIC")) {
                                                throw new vl1("unknown key material type: ".concat(l844Z4));
                                            }
                                            i522 = 5;
                                            break;
                                        default:
                                            throw new vl1("unknown key material type: ".concat(l844Z4));
                                    }
                                    wG8XtF2.whjgU();
                                    ((ah1) wG8XtF2.AAWjF6fH).lfEweIeJ(i522);
                                    wG8XtF.UgSSdblux((ah1) wG8XtF2.ezDzCv6());
                                    gh1 gh1Var = (gh1) wG8XtF.ezDzCv6();
                                    JDp16.whjgU();
                                    ((hh1) JDp16.AAWjF6fH).lfEweIeJ(gh1Var);
                                    i4++;
                                    str = str3;
                                    str2 = str4;
                                }
                                break;
                            case 80904:
                                if (!l844Z.equals("RAW")) {
                                    break;
                                } else {
                                    i2 = 5;
                                    wG8XtF.whjgU();
                                    ((gh1) wG8XtF.AAWjF6fH).j8bBm6Bc(i2);
                                    ul1 UgSSdblux32 = ETXmI2.UgSSdblux();
                                    bm1Var = UgSSdblux32.ADIKda;
                                    if (bm1Var.containsKey("typeUrl")) {
                                        break;
                                    }
                                    throw new vl1("invalid keyData");
                                }
                            case 2575090:
                                if (!l844Z.equals("TINK")) {
                                    break;
                                } else {
                                    i2 = 3;
                                    wG8XtF.whjgU();
                                    ((gh1) wG8XtF.AAWjF6fH).j8bBm6Bc(i2);
                                    ul1 UgSSdblux322 = ETXmI2.UgSSdblux();
                                    bm1Var = UgSSdblux322.ADIKda;
                                    if (bm1Var.containsKey("typeUrl")) {
                                    }
                                    throw new vl1("invalid keyData");
                                }
                            case 1761684556:
                                if (!l844Z.equals("CRUNCHY")) {
                                    break;
                                } else {
                                    i2 = 6;
                                    wG8XtF.whjgU();
                                    ((gh1) wG8XtF.AAWjF6fH).j8bBm6Bc(i2);
                                    ul1 UgSSdblux3222 = ETXmI2.UgSSdblux();
                                    bm1Var = UgSSdblux3222.ADIKda;
                                    if (bm1Var.containsKey("typeUrl")) {
                                    }
                                    throw new vl1("invalid keyData");
                                }
                        }
                        throw new vl1("unknown output prefix type: ".concat(l844Z));
                    }
                    throw new vl1("unknown status: ".concat(l844Z2));
                }
                hh1 hh1Var = (hh1) JDp16.ezDzCv6();
                byteArrayInputStream.close();
                return hh1Var;
            } catch (Throwable th) {
                byteArrayInputStream.close();
                throw th;
            }
        } catch (IllegalStateException e) {
            e = e;
            throw new IOException(e);
        } catch (UnsupportedOperationException e2) {
            e = e2;
            throw new IOException(e);
        } catch (vl1 e3) {
            e = e3;
            throw new IOException(e);
        }
    }
}
