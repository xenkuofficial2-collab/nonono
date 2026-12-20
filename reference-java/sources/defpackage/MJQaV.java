package defpackage;

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class MJQaV implements amj2pv0 {
    public final h41 f6rOkeW;
    public final int whjgU;

    public MJQaV(int i, l51 l51Var) {
        this.whjgU = i;
        this.f6rOkeW = l51Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static MJQaV whjgU(int i, xi0 xi0Var) {
        String str;
        amj2pv0 gf6pW;
        String str2;
        PoseTrack_WFQv2VwP.rDKpR1(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i2 = xi0Var.ezDzCv6;
        int i3 = -2;
        int i4 = 0;
        while (xi0Var.wG8XtF() > 8) {
            int ezDzCv6 = xi0Var.ezDzCv6();
            int ezDzCv62 = xi0Var.whjgU + xi0Var.ezDzCv6();
            xi0Var.YjE2wtb2(ezDzCv62);
            if (ezDzCv6 != 1414744396) {
                zhUiZE zhuize = null;
                switch (ezDzCv6) {
                    case 1718776947:
                        if (i3 == 2) {
                            xi0Var.lfEweIeJ(4);
                            int ezDzCv63 = xi0Var.ezDzCv6();
                            int ezDzCv64 = xi0Var.ezDzCv6();
                            xi0Var.lfEweIeJ(4);
                            int ezDzCv65 = xi0Var.ezDzCv6();
                            switch (ezDzCv65) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str2 = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str2 = "video/avc";
                                    break;
                                case 842289229:
                                    str2 = "video/mp42";
                                    break;
                                case 859066445:
                                    str2 = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str2 = "video/mjpeg";
                                    break;
                                default:
                                    str2 = null;
                                    break;
                            }
                            if (str2 != null) {
                                f32 f32Var = new f32();
                                f32Var.O6GpiiET = ezDzCv63;
                                f32Var.v1apS = ezDzCv64;
                                f32Var.l844Z(str2);
                                gf6pW = new Gf6pW(new i42(f32Var));
                                break;
                            } else {
                                cJndfciT.u7AVZt5("Ignoring track with unsupported compression ", ezDzCv65, new StringBuilder(String.valueOf(ezDzCv65).length() + 44));
                                gf6pW = zhuize;
                                break;
                            }
                        } else {
                            if (i3 == 1) {
                                int HyZdy = xi0Var.HyZdy();
                                String str3 = HyZdy != 1 ? HyZdy != 85 ? HyZdy != 255 ? HyZdy != 8192 ? HyZdy != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                                if (str3 != null) {
                                    int HyZdy2 = xi0Var.HyZdy();
                                    int ezDzCv66 = xi0Var.ezDzCv6();
                                    xi0Var.lfEweIeJ(6);
                                    int whjgU = to0.whjgU(xi0Var.HyZdy(), ByteOrder.LITTLE_ENDIAN);
                                    int HyZdy3 = xi0Var.wG8XtF() > 0 ? xi0Var.HyZdy() : 0;
                                    f32 f32Var2 = new f32();
                                    f32Var2.l844Z(str3);
                                    f32Var2.lfEweIeJ = HyZdy2;
                                    f32Var2.Nz1TwXGk = ezDzCv66;
                                    if (str3.equals("audio/raw") && whjgU != 0) {
                                        f32Var2.IexGxNR = whjgU;
                                    }
                                    if (str3.equals("audio/mp4a-latm") && HyZdy3 > 0) {
                                        byte[] bArr = new byte[HyZdy3];
                                        xi0Var.j8bBm6Bc(bArr, 0, HyZdy3);
                                        f32Var2.VqSO4Lt = h41.VqSO4Lt(bArr);
                                    }
                                    gf6pW = new Gf6pW(new i42(f32Var2));
                                    break;
                                } else {
                                    cJndfciT.u7AVZt5("Ignoring track with unsupported format tag ", HyZdy, new StringBuilder(String.valueOf(HyZdy).length() + 43));
                                }
                            } else {
                                String str4 = to0.f6rOkeW;
                                switch (i3) {
                                    case -2:
                                        str = "none";
                                        break;
                                    case -1:
                                        str = "unknown";
                                        break;
                                    case 0:
                                        str = "default";
                                        break;
                                    case 1:
                                        str = "audio";
                                        break;
                                    case 2:
                                        str = "video";
                                        break;
                                    case 3:
                                        str = "text";
                                        break;
                                    case 4:
                                        str = "image";
                                        break;
                                    case 5:
                                        str = "metadata";
                                        break;
                                    default:
                                        str = "camera motion";
                                        break;
                                }
                                EffectDef_ZbzY8.EdgpIq("Ignoring strf box for unsupported track type: ".concat(str));
                            }
                            gf6pW = zhuize;
                        }
                    case 1751742049:
                        int ezDzCv67 = xi0Var.ezDzCv6();
                        xi0Var.lfEweIeJ(8);
                        int ezDzCv68 = xi0Var.ezDzCv6();
                        int ezDzCv69 = xi0Var.ezDzCv6();
                        xi0Var.lfEweIeJ(4);
                        xi0Var.ezDzCv6();
                        xi0Var.lfEweIeJ(12);
                        gf6pW = new Idfup(ezDzCv67, ezDzCv68, ezDzCv69);
                        break;
                    case 1752331379:
                        int ezDzCv610 = xi0Var.ezDzCv6();
                        xi0Var.lfEweIeJ(12);
                        xi0Var.ezDzCv6();
                        int ezDzCv611 = xi0Var.ezDzCv6();
                        int ezDzCv612 = xi0Var.ezDzCv6();
                        xi0Var.lfEweIeJ(4);
                        int ezDzCv613 = xi0Var.ezDzCv6();
                        int ezDzCv614 = xi0Var.ezDzCv6();
                        xi0Var.lfEweIeJ(4);
                        zhuize = new zhUiZE(ezDzCv610, ezDzCv611, ezDzCv612, ezDzCv613, ezDzCv614, xi0Var.ezDzCv6());
                        gf6pW = zhuize;
                        break;
                    case 1852994675:
                        gf6pW = new y9QAycK(xi0Var.QVd7WzeM(xi0Var.wG8XtF(), StandardCharsets.UTF_8));
                        break;
                    default:
                        gf6pW = zhuize;
                        break;
                }
            } else {
                gf6pW = whjgU(xi0Var.ezDzCv6(), xi0Var);
            }
            if (gf6pW != null) {
                if (gf6pW.f6rOkeW() == 1752331379) {
                    i3 = ((zhUiZE) gf6pW).whjgU();
                }
                int length = objArr.length;
                int i5 = i4 + 1;
                int ul9uLJUM = a41.ul9uLJUM(length, i5);
                if (ul9uLJUM > length) {
                    objArr = Arrays.copyOf(objArr, ul9uLJUM);
                }
                objArr[i4] = gf6pW;
                i4 = i5;
            }
            xi0Var.JDp16(ezDzCv62);
            xi0Var.YjE2wtb2(i2);
        }
        return new MJQaV(i, h41.LjzdkTaiR(i4, objArr));
    }

    public final amj2pv0 ezDzCv6(Class cls) {
        h41 h41Var = this.f6rOkeW;
        int size = h41Var.size();
        int i = 0;
        while (i < size) {
            amj2pv0 amj2pv0Var = (amj2pv0) h41Var.get(i);
            i++;
            if (amj2pv0Var.getClass() == cls) {
                return amj2pv0Var;
            }
        }
        return null;
    }

    @Override // defpackage.amj2pv0
    public final int f6rOkeW() {
        return this.whjgU;
    }
}
