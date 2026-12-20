package defpackage;

/* loaded from: classes.dex */
public final class DhbmbeV {
    public final vu2EyTO f6rOkeW = new vu2EyTO(new YJHUTS[16]);
    public static final DhbmbeV whjgU = new DhbmbeV();
    public static final DhbmbeV ezDzCv6 = new DhbmbeV();
    public static final DhbmbeV ul9uLJUM = new DhbmbeV();

    public static void whjgU(DhbmbeV dhbmbeV) {
        dhbmbeV.getClass();
        int i = 1;
        dhbmbeV.f6rOkeW(new fQFPqep4(i, i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0049, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f6rOkeW(dLG4I dlg4i) {
        if (this == whjgU) {
            Analytics_xd5R7wH.UgSSdblux("\n    Please check whether the focusRequester Net_is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return false;
        }
        if (this == ezDzCv6) {
            Analytics_xd5R7wH.UgSSdblux("\n    Please check whether the focusRequester Net_is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return false;
        }
        vu2EyTO vu2eyto = this.f6rOkeW;
        int i = vu2eyto.QVd7WzeM;
        if (i == 0) {
            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester Net_is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return false;
        }
        Object[] objArr = vu2eyto.ADIKda;
        boolean Ads_z = false;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = (YJHUTS) objArr[i2];
            if (!((WPeoRG) obj).ADIKda.v1apS) {
                C7CkTP.whjgU("visitChildren called on an unattached node");
            }
            vu2EyTO vu2eyto2 = new vu2EyTO(new WPeoRG[16]);
            WPeoRG wPeoRG = ((WPeoRG) obj).ADIKda;
            WPeoRG wPeoRG2 = wPeoRG.LyrUgTu;
            if (wPeoRG2 == null) {
                EffectDef_ts0.JDp16(vu2eyto2, wPeoRG);
            } else {
                vu2eyto2.ezDzCv6(wPeoRG2);
            }
            while (true) {
                int i3 = vu2eyto2.QVd7WzeM;
                if (i3 != 0) {
                    WPeoRG wPeoRG3 = (WPeoRG) vu2eyto2.yzolvGg(i3 - 1);
                    if ((wPeoRG3.ETXmI & 1024) == 0) {
                        EffectDef_ts0.JDp16(vu2eyto2, wPeoRG3);
                    } else {
                        while (true) {
                            if (wPeoRG3 == null) {
                                break;
                            }
                            if ((wPeoRG3.QVd7WzeM & 1024) != 0) {
                                vu2EyTO vu2eyto3 = null;
                                while (wPeoRG3 != null) {
                                    if (wPeoRG3 instanceof WQHbpS) {
                                        WQHbpS wQHbpS = (WQHbpS) wPeoRG3;
                                        if (wQHbpS.tDwmhV29().f6rOkeW ? ((Boolean) dlg4i.invoke(wQHbpS)).booleanValue() : EffectDef_BglaSBzKQ.O6GpiiET(wQHbpS, 7, dlg4i)) {
                                            Ads_z = true;
                                            break;
                                        }
                                    } else if ((wPeoRG3.QVd7WzeM & 1024) != 0 && (wPeoRG3 instanceof QHaOL)) {
                                        int i4 = 0;
                                        for (WPeoRG wPeoRG4 = ((QHaOL) wPeoRG3).kYyJL6z; wPeoRG4 != null; wPeoRG4 = wPeoRG4.LyrUgTu) {
                                            if ((wPeoRG4.QVd7WzeM & 1024) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    wPeoRG3 = wPeoRG4;
                                                } else {
                                                    if (vu2eyto3 == null) {
                                                        vu2eyto3 = new vu2EyTO(new WPeoRG[16]);
                                                    }
                                                    if (wPeoRG3 != null) {
                                                        vu2eyto3.ezDzCv6(wPeoRG3);
                                                        wPeoRG3 = null;
                                                    }
                                                    vu2eyto3.ezDzCv6(wPeoRG4);
                                                }
                                            }
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    wPeoRG3 = EffectDef_ts0.j8bBm6Bc(vu2eyto3);
                                }
                            } else {
                                wPeoRG3 = wPeoRG3.LyrUgTu;
                            }
                        }
                    }
                }
            }
        }
        return Ads_z;
    }
}
