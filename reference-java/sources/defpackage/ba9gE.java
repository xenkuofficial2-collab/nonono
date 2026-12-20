package defpackage;

import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class ba9gE extends armd1bwwd {
    public final h41 ezDzCv6;
    public final String whjgU;

    public ba9gE(String str, String str2, l51 l51Var) {
        super(str);
        PoseTrack_ATPsxy9L.IexGxNR(!l51Var.isEmpty());
        this.whjgU = str2;
        h41 O6GpiiET = h41.O6GpiiET(l51Var);
        this.ezDzCv6 = O6GpiiET;
    }

    public static ArrayList whjgU(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ba9gE.class != obj.getClass()) {
            return false;
        }
        ba9gE ba9ge = (ba9gE) obj;
        return this.f6rOkeW.equals(ba9ge.f6rOkeW) && Objects.equals(this.whjgU, ba9ge.whjgU) && this.ezDzCv6.equals(ba9ge.ezDzCv6);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01aa A[Catch: NumberFormatException | StringIndexOutOfBoundsException -> 0x023d, TryCatch #0 {NumberFormatException | StringIndexOutOfBoundsException -> 0x023d, blocks: (B:6:0x015a, B:18:0x01a1, B:20:0x01aa, B:21:0x01b4, B:27:0x004e, B:29:0x0057, B:30:0x0061, B:84:0x01f8), top: B:2:0x0010 }] */
    @Override // defpackage.b0RV0Gzu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f6rOkeW(kLzv3a0 klzv3a0) {
        Integer valueOf;
        String str = this.f6rOkeW;
        int hashCode = str.hashCode();
        h41 h41Var = this.ezDzCv6;
        try {
            switch (hashCode) {
                case 82815:
                    if (!str.equals("TAL")) {
                    }
                    klzv3a0.ezDzCv6 = (CharSequence) h41Var.get(0);
                    break;
                case 82878:
                    if (!str.equals("TCM")) {
                    }
                    klzv3a0.rj2oTU = (CharSequence) h41Var.get(0);
                    break;
                case 82897:
                    if (!str.equals("TDA")) {
                    }
                    String str2 = (String) h41Var.get(0);
                    int parseInt = Integer.parseInt(str2.substring(2, 4));
                    int parseInt2 = Integer.parseInt(str2.substring(0, 2));
                    klzv3a0.yzolvGg = Integer.valueOf(parseInt);
                    klzv3a0.LyrUgTu = Integer.valueOf(parseInt2);
                    break;
                case 83253:
                    if (!str.equals("TP1")) {
                    }
                    klzv3a0.whjgU = (CharSequence) h41Var.get(0);
                    break;
                case 83254:
                    if (!str.equals("TP2")) {
                    }
                    klzv3a0.ul9uLJUM = (CharSequence) h41Var.get(0);
                    break;
                case 83255:
                    if (!str.equals("TP3")) {
                    }
                    klzv3a0.rGxYDgGQl = (CharSequence) h41Var.get(0);
                    break;
                case 83341:
                    if (!str.equals("TRK")) {
                    }
                    String str3 = (String) h41Var.get(0);
                    String str4 = to0.f6rOkeW;
                    String[] split = str3.split("/", -1);
                    int parseInt3 = Integer.parseInt(split[0]);
                    valueOf = split.length > 1 ? Integer.valueOf(Integer.parseInt(split[1])) : null;
                    klzv3a0.pCMOplmOO = Integer.valueOf(parseInt3);
                    klzv3a0.ADIKda = valueOf;
                    break;
                case 83378:
                    if (!str.equals("TT2")) {
                    }
                    klzv3a0.f6rOkeW = (CharSequence) h41Var.get(0);
                    break;
                case 83536:
                    if (!str.equals("TXT")) {
                    }
                    klzv3a0.qLct9R1Ik = (CharSequence) h41Var.get(0);
                    break;
                case 83552:
                    if (!str.equals("TYE")) {
                    }
                    klzv3a0.ETXmI = Integer.valueOf(Integer.parseInt((String) h41Var.get(0)));
                    break;
                case 2567331:
                    if (!str.equals("TALB")) {
                    }
                    klzv3a0.ezDzCv6 = (CharSequence) h41Var.get(0);
                    break;
                case 2569357:
                    if (!str.equals("TCOM")) {
                    }
                    klzv3a0.rj2oTU = (CharSequence) h41Var.get(0);
                    break;
                case 2569358:
                    if (str.equals("TCON")) {
                        Integer LjzdkTaiR = EffectDef_QiFiuoIc.LjzdkTaiR((String) h41Var.get(0));
                        if (LjzdkTaiR != null) {
                            String f6rOkeW = p6lktn.f6rOkeW(LjzdkTaiR.intValue());
                            if (f6rOkeW != null) {
                                klzv3a0.kYyJL6z = f6rOkeW;
                                break;
                            }
                        } else {
                            klzv3a0.kYyJL6z = (CharSequence) h41Var.get(0);
                            break;
                        }
                    }
                    break;
                case 2569891:
                    if (!str.equals("TDAT")) {
                    }
                    String str22 = (String) h41Var.get(0);
                    int parseInt4 = Integer.parseInt(str22.substring(2, 4));
                    int parseInt22 = Integer.parseInt(str22.substring(0, 2));
                    klzv3a0.yzolvGg = Integer.valueOf(parseInt4);
                    klzv3a0.LyrUgTu = Integer.valueOf(parseInt22);
                    break;
                case 2570401:
                    if (str.equals("TDRC")) {
                        ArrayList whjgU = whjgU((String) h41Var.get(0));
                        int size = whjgU.size();
                        if (size != 1) {
                            if (size != 2) {
                                if (size == 3) {
                                    klzv3a0.LyrUgTu = (Integer) whjgU.get(2);
                                }
                            }
                            klzv3a0.yzolvGg = (Integer) whjgU.get(1);
                        }
                        klzv3a0.ETXmI = (Integer) whjgU.get(0);
                        break;
                    }
                    break;
                case 2570410:
                    if (str.equals("TDRL")) {
                        ArrayList whjgU2 = whjgU((String) h41Var.get(0));
                        int size2 = whjgU2.size();
                        if (size2 != 1) {
                            if (size2 != 2) {
                                if (size2 == 3) {
                                    klzv3a0.VqSO4Lt = (Integer) whjgU2.get(2);
                                }
                            }
                            klzv3a0.K9OlLG = (Integer) whjgU2.get(1);
                        }
                        klzv3a0.wZgCypW = (Integer) whjgU2.get(0);
                        break;
                    }
                    break;
                case 2571565:
                    if (!str.equals("TEXT")) {
                    }
                    klzv3a0.qLct9R1Ik = (CharSequence) h41Var.get(0);
                    break;
                case 2575251:
                    if (!str.equals("TIT2")) {
                    }
                    klzv3a0.f6rOkeW = (CharSequence) h41Var.get(0);
                    break;
                case 2581512:
                    if (!str.equals("TPE1")) {
                    }
                    klzv3a0.whjgU = (CharSequence) h41Var.get(0);
                    break;
                case 2581513:
                    if (!str.equals("TPE2")) {
                    }
                    klzv3a0.ul9uLJUM = (CharSequence) h41Var.get(0);
                    break;
                case 2581514:
                    if (!str.equals("TPE3")) {
                    }
                    klzv3a0.rGxYDgGQl = (CharSequence) h41Var.get(0);
                    break;
                case 2581856:
                    if (str.equals("TPOS")) {
                        String str5 = (String) h41Var.get(0);
                        String str6 = to0.f6rOkeW;
                        String[] split2 = str5.split("/", -1);
                        int parseInt5 = Integer.parseInt(split2[0]);
                        valueOf = split2.length > 1 ? Integer.valueOf(Integer.parseInt(split2[1])) : null;
                        klzv3a0.v1apS = Integer.valueOf(parseInt5);
                        klzv3a0.LjzdkTaiR = valueOf;
                        break;
                    }
                    break;
                case 2583398:
                    if (!str.equals("TRCK")) {
                    }
                    String str32 = (String) h41Var.get(0);
                    String str42 = to0.f6rOkeW;
                    String[] split3 = str32.split("/", -1);
                    int parseInt32 = Integer.parseInt(split3[0]);
                    if (split3.length > 1) {
                    }
                    klzv3a0.pCMOplmOO = Integer.valueOf(parseInt32);
                    klzv3a0.ADIKda = valueOf;
                    break;
                case 2584864:
                    if (str.equals("TSST")) {
                        klzv3a0.O6GpiiET = (CharSequence) h41Var.get(0);
                        break;
                    }
                    break;
                case 2590194:
                    if (!str.equals("TYER")) {
                    }
                    klzv3a0.ETXmI = Integer.valueOf(Integer.parseInt((String) h41Var.get(0)));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final int hashCode() {
        int hashCode = this.f6rOkeW.hashCode() + 527;
        String str = this.whjgU;
        return this.ezDzCv6.hashCode() + (((hashCode * 31) + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // defpackage.armd1bwwd
    public final String toString() {
        String valueOf = String.valueOf(this.ezDzCv6);
        String str = this.f6rOkeW;
        int length = str.length();
        String str2 = this.whjgU;
        StringBuilder sb = new StringBuilder(length + 14 + String.valueOf(str2).length() + 9 + valueOf.length());
        x81uH1X.O6GpiiET(sb, str, ": description=", str2, ": values=");
        sb.append(valueOf);
        return sb.toString();
    }
}
