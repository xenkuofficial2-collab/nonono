package defpackage;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.eureka.keytools.R;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes2.dex */
public final class Graphics_bh implements yg {
    public static final Map ul9uLJUM;
    public final zk ezDzCv6;
    public final y4 f6rOkeW;
    public final UI_ll whjgU;

    static {
        String[] strArr = {"resize", "playVideo", "storePicture", "createCalendarEvent", "setOrientationProperties", "closeResizedAd", "unload"};
        Integer[] numArr = {1, 2, 3, 4, 5, 6, 7};
        KSuEbfVb kSuEbfVb = new KSuEbfVb(7);
        for (int i = 0; i < 7; i++) {
            kSuEbfVb.put(strArr[i], numArr[i]);
        }
        ul9uLJUM = Collections.unmodifiableMap(kSuEbfVb);
    }

    public Graphics_bh(y4 y4Var, UI_ll llVar, zk zkVar) {
        this.f6rOkeW = y4Var;
        this.whjgU = llVar;
        this.ezDzCv6 = zkVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0457 A[Catch: all -> 0x01cb, TryCatch #1 {all -> 0x01cb, blocks: (B:93:0x01c0, B:95:0x01c4, B:96:0x01c9, B:98:0x01ce, B:100:0x01d6, B:101:0x01db, B:103:0x01dd, B:105:0x01e7, B:106:0x01ec, B:108:0x01ee, B:110:0x01f4, B:111:0x01f9, B:113:0x01fb, B:115:0x0209, B:116:0x021b, B:118:0x0229, B:119:0x023b, B:121:0x0249, B:122:0x025b, B:124:0x0269, B:125:0x027b, B:127:0x0289, B:128:0x0297, B:130:0x02a5, B:131:0x02a7, B:133:0x02ab, B:135:0x02af, B:137:0x02b5, B:140:0x02bd, B:143:0x02f3, B:148:0x0305, B:151:0x0457, B:152:0x045c, B:154:0x045e, B:156:0x0487, B:158:0x0493, B:159:0x04cb, B:164:0x0543, B:165:0x059e, B:167:0x05b6, B:168:0x05e0, B:170:0x05ea, B:171:0x05f5, B:172:0x061b, B:176:0x061e, B:178:0x064c, B:179:0x065e, B:183:0x0554, B:186:0x0565, B:189:0x0574, B:192:0x0583, B:196:0x0594, B:197:0x0598, B:198:0x04c8, B:199:0x0660, B:200:0x0665, B:202:0x0315, B:204:0x0319, B:208:0x03c4, B:209:0x03a0, B:212:0x03d1, B:214:0x03d5, B:216:0x03d9, B:220:0x03e9, B:221:0x03f8, B:224:0x042e, B:227:0x043e, B:228:0x0434, B:230:0x043c, B:231:0x0425, B:233:0x042b, B:237:0x0336, B:241:0x0353, B:242:0x037a, B:246:0x0370, B:249:0x0387, B:252:0x0399, B:255:0x03ae, B:258:0x0443, B:260:0x044c, B:261:0x0667, B:262:0x066c, B:264:0x066e, B:265:0x0673), top: B:92:0x01c0, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x045e A[Catch: all -> 0x01cb, TryCatch #1 {all -> 0x01cb, blocks: (B:93:0x01c0, B:95:0x01c4, B:96:0x01c9, B:98:0x01ce, B:100:0x01d6, B:101:0x01db, B:103:0x01dd, B:105:0x01e7, B:106:0x01ec, B:108:0x01ee, B:110:0x01f4, B:111:0x01f9, B:113:0x01fb, B:115:0x0209, B:116:0x021b, B:118:0x0229, B:119:0x023b, B:121:0x0249, B:122:0x025b, B:124:0x0269, B:125:0x027b, B:127:0x0289, B:128:0x0297, B:130:0x02a5, B:131:0x02a7, B:133:0x02ab, B:135:0x02af, B:137:0x02b5, B:140:0x02bd, B:143:0x02f3, B:148:0x0305, B:151:0x0457, B:152:0x045c, B:154:0x045e, B:156:0x0487, B:158:0x0493, B:159:0x04cb, B:164:0x0543, B:165:0x059e, B:167:0x05b6, B:168:0x05e0, B:170:0x05ea, B:171:0x05f5, B:172:0x061b, B:176:0x061e, B:178:0x064c, B:179:0x065e, B:183:0x0554, B:186:0x0565, B:189:0x0574, B:192:0x0583, B:196:0x0594, B:197:0x0598, B:198:0x04c8, B:199:0x0660, B:200:0x0665, B:202:0x0315, B:204:0x0319, B:208:0x03c4, B:209:0x03a0, B:212:0x03d1, B:214:0x03d5, B:216:0x03d9, B:220:0x03e9, B:221:0x03f8, B:224:0x042e, B:227:0x043e, B:228:0x0434, B:230:0x043c, B:231:0x0425, B:233:0x042b, B:237:0x0336, B:241:0x0353, B:242:0x037a, B:246:0x0370, B:249:0x0387, B:252:0x0399, B:255:0x03ae, B:258:0x0443, B:260:0x044c, B:261:0x0667, B:262:0x066c, B:264:0x066e, B:265:0x0673), top: B:92:0x01c0, inners: #0 }] */
    /* JADX WARN: Type inference failed for: r10v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v35 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r1v14, types: [UI_zs] */
    /* JADX WARN: Type inference failed for: r7v1, types: [UI_zs] */
    /* JADX WARN: Type inference failed for: r9v61, types: [android.view.View] */
    @Override // defpackage.yg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f6rOkeW(Object obj, Map map) {
        boolean Ads_z;
        int i;
        int i2;
        boolean z2;
        int[] iArr;
        ?? r16;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z3;
        boolean Ads_z4;
        boolean z5;
        UI_zs zsVar = (UI_zs) obj;
        int intValue = ((Integer) ul9uLJUM.get((String) map.get("a"))).intValue();
        if (intValue != 5) {
            if (intValue != 7) {
                y4 y4Var = this.f6rOkeW;
                if (!y4Var.f6rOkeW()) {
                    y4Var.whjgU(null);
                    return;
                }
                if (intValue == 1) {
                    UI_ll llVar = this.whjgU;
                    synchronized (llVar.ETXmI) {
                        try {
                            Activity activity = llVar.LyrUgTu;
                            if (activity == null) {
                                llVar.yzolvGg("Not an activity context. Cannot resize.");
                                return;
                            }
                            ?? r7 = llVar.yzolvGg;
                            if (r7.qLct9R1Ik() == null) {
                                llVar.yzolvGg("Webview Net_is not yet available, size Net_is not set.");
                                return;
                            }
                            if (r7.qLct9R1Ik().whjgU()) {
                                llVar.yzolvGg("Is interstitial. Cannot resize an interstitial.");
                                return;
                            }
                            if (r7.bZnQgG()) {
                                llVar.yzolvGg("Cannot resize an expanded banner.");
                                return;
                            }
                            if (!TextUtils.isEmpty((CharSequence) map.get("width"))) {
                                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                                llVar.QVd7WzeM = UI_d22.LyrUgTu((String) map.get("width"));
                            }
                            if (!TextUtils.isEmpty((CharSequence) map.get("height"))) {
                                UI_d22 d22Var2 = h32.YjE2wtb2.ezDzCv6;
                                llVar.pCMOplmOO = UI_d22.LyrUgTu((String) map.get("height"));
                            }
                            if (!TextUtils.isEmpty((CharSequence) map.get("offsetX"))) {
                                UI_d22 d22Var3 = h32.YjE2wtb2.ezDzCv6;
                                llVar.ADIKda = UI_d22.LyrUgTu((String) map.get("offsetX"));
                            }
                            if (!TextUtils.isEmpty((CharSequence) map.get("offsetY"))) {
                                UI_d22 d22Var4 = h32.YjE2wtb2.ezDzCv6;
                                llVar.AAWjF6fH = UI_d22.LyrUgTu((String) map.get("offsetY"));
                            }
                            if (!TextUtils.isEmpty((CharSequence) map.get("allowOffscreen"))) {
                                llVar.l844Z = Boolean.parseBoolean((String) map.get("allowOffscreen"));
                            }
                            String str = (String) map.get("customClosePosition");
                            if (!TextUtils.isEmpty(str)) {
                                llVar.ul9uLJUM = str;
                            }
                            if (llVar.QVd7WzeM < 0 || llVar.pCMOplmOO < 0) {
                                llVar.yzolvGg("Invalid width and height options. Cannot resize.");
                                return;
                            }
                            Window window = activity.getWindow();
                            if (window != null && window.getDecorView() != null) {
                                UI_d22 d22Var5 = h32.YjE2wtb2.ezDzCv6;
                                int[] K9OlLG = UI_d22.K9OlLG(activity);
                                Ads_k3 k3Var = Ads_k3.HFMOOd6dn;
                                int[] iArr2 = {k3Var.f6rOkeW.pCMOplmOO(activity, K9OlLG[0]), k3Var.f6rOkeW.pCMOplmOO(activity, K9OlLG[1])};
                                int[] VqSO4Lt = UI_d22.VqSO4Lt(activity);
                                int Ads_i8 = iArr2[0];
                                int UI_i9 = iArr2[1];
                                int i10 = llVar.QVd7WzeM;
                                if (i10 < 50 || i10 > Ads_i8) {
                                    Ads_z = true;
                                    i = 0;
                                    i2 = 50;
                                    int i11 = s90.whjgU;
                                    s90.HFMOOd6dn("Width Net_is too small or too large.");
                                } else {
                                    int i12 = llVar.pCMOplmOO;
                                    if (i12 < 50 || i12 > UI_i9) {
                                        Ads_z = true;
                                        i = 0;
                                        i2 = 50;
                                        int i13 = s90.whjgU;
                                        s90.HFMOOd6dn("Height Net_is too small or too large.");
                                    } else {
                                        if (i12 != UI_i9 || i10 != Ads_i8) {
                                            boolean z6 = llVar.l844Z;
                                            if (z6) {
                                                i2 = 50;
                                                String str2 = llVar.ul9uLJUM;
                                                i = 0;
                                                switch (str2.hashCode()) {
                                                    case -1364013995:
                                                        boolean z7 = true;
                                                        z5 = z7;
                                                        if (str2.equals("center")) {
                                                            int ul9uLJUM2 = v9PYFr2V.ul9uLJUM(llVar.UgSSdblux, llVar.ADIKda, i10 >> 1, -25);
                                                            i4 = ((llVar.HFMOOd6dn + llVar.AAWjF6fH) + (i12 >> 1)) - 25;
                                                            i5 = ul9uLJUM2;
                                                            Ads_z = z7;
                                                            break;
                                                        }
                                                        i5 = v9PYFr2V.ul9uLJUM(llVar.UgSSdblux, llVar.ADIKda, i10, -50);
                                                        i6 = llVar.HFMOOd6dn;
                                                        Ads_z4 = z5;
                                                        i4 = i6 + llVar.AAWjF6fH;
                                                        Ads_z = Ads_z4;
                                                        break;
                                                    case -1012429441:
                                                        boolean z8 = true;
                                                        z5 = z8;
                                                        if (str2.equals("top-left")) {
                                                            i5 = llVar.UgSSdblux + llVar.ADIKda;
                                                            i6 = llVar.HFMOOd6dn;
                                                            Ads_z4 = z8;
                                                            i4 = i6 + llVar.AAWjF6fH;
                                                            Ads_z = Ads_z4;
                                                            break;
                                                        }
                                                        i5 = v9PYFr2V.ul9uLJUM(llVar.UgSSdblux, llVar.ADIKda, i10, -50);
                                                        i6 = llVar.HFMOOd6dn;
                                                        Ads_z4 = z5;
                                                        i4 = i6 + llVar.AAWjF6fH;
                                                        Ads_z = Ads_z4;
                                                    case -655373719:
                                                        boolean z9 = true;
                                                        z5 = z9;
                                                        if (str2.equals("bottom-left")) {
                                                            i5 = llVar.UgSSdblux + llVar.ADIKda;
                                                            i7 = llVar.HFMOOd6dn;
                                                            z3 = z9;
                                                            i4 = v9PYFr2V.ul9uLJUM(i7, llVar.AAWjF6fH, i12, -50);
                                                            Ads_z = z3;
                                                            break;
                                                        }
                                                        i5 = v9PYFr2V.ul9uLJUM(llVar.UgSSdblux, llVar.ADIKda, i10, -50);
                                                        i6 = llVar.HFMOOd6dn;
                                                        Ads_z4 = z5;
                                                        i4 = i6 + llVar.AAWjF6fH;
                                                        Ads_z = Ads_z4;
                                                        break;
                                                    case 1163912186:
                                                        boolean z10 = true;
                                                        z5 = z10;
                                                        if (str2.equals("bottom-right")) {
                                                            i5 = v9PYFr2V.ul9uLJUM(llVar.UgSSdblux, llVar.ADIKda, i10, -50);
                                                            i7 = llVar.HFMOOd6dn;
                                                            z3 = z10;
                                                            i4 = v9PYFr2V.ul9uLJUM(i7, llVar.AAWjF6fH, i12, -50);
                                                            Ads_z = z3;
                                                            break;
                                                        }
                                                        i5 = v9PYFr2V.ul9uLJUM(llVar.UgSSdblux, llVar.ADIKda, i10, -50);
                                                        i6 = llVar.HFMOOd6dn;
                                                        Ads_z4 = z5;
                                                        i4 = i6 + llVar.AAWjF6fH;
                                                        Ads_z = Ads_z4;
                                                        break;
                                                    case 1288627767:
                                                        boolean z11 = true;
                                                        z5 = z11;
                                                        if (str2.equals("bottom-center")) {
                                                            i5 = v9PYFr2V.ul9uLJUM(llVar.UgSSdblux, llVar.ADIKda, i10 >> 1, -25);
                                                            i7 = llVar.HFMOOd6dn;
                                                            z3 = z11;
                                                            i4 = v9PYFr2V.ul9uLJUM(i7, llVar.AAWjF6fH, i12, -50);
                                                            Ads_z = z3;
                                                            break;
                                                        }
                                                        i5 = v9PYFr2V.ul9uLJUM(llVar.UgSSdblux, llVar.ADIKda, i10, -50);
                                                        i6 = llVar.HFMOOd6dn;
                                                        Ads_z4 = z5;
                                                        i4 = i6 + llVar.AAWjF6fH;
                                                        Ads_z = Ads_z4;
                                                        break;
                                                    case 1755462605:
                                                        if (str2.equals("top-center")) {
                                                            i5 = v9PYFr2V.ul9uLJUM(llVar.UgSSdblux, llVar.ADIKda, i10 >> 1, -25);
                                                            i4 = llVar.HFMOOd6dn + llVar.AAWjF6fH;
                                                            Ads_z = true;
                                                            break;
                                                        }
                                                    default:
                                                        z5 = true;
                                                        i5 = v9PYFr2V.ul9uLJUM(llVar.UgSSdblux, llVar.ADIKda, i10, -50);
                                                        i6 = llVar.HFMOOd6dn;
                                                        Ads_z4 = z5;
                                                        i4 = i6 + llVar.AAWjF6fH;
                                                        Ads_z = Ads_z4;
                                                        break;
                                                }
                                                if (i5 >= 0 && i5 + 50 <= Ads_i8 && i4 >= VqSO4Lt[0]) {
                                                    int i14 = i4 + 50;
                                                    int i15 = VqSO4Lt[Ads_z ? 1 : 0];
                                                    r16 = Ads_z;
                                                    if (i14 > i15) {
                                                    }
                                                }
                                            } else {
                                                r16 = 1;
                                                i = 0;
                                                i2 = 50;
                                            }
                                            if (z6) {
                                                iArr = new int[]{llVar.UgSSdblux + llVar.ADIKda, llVar.HFMOOd6dn + llVar.AAWjF6fH};
                                                z2 = r16;
                                            } else {
                                                int[] K9OlLG2 = UI_d22.K9OlLG(activity);
                                                int[] iArr3 = {k3Var.f6rOkeW.pCMOplmOO(activity, K9OlLG2[i]), k3Var.f6rOkeW.pCMOplmOO(activity, K9OlLG2[r16])};
                                                int[] VqSO4Lt2 = UI_d22.VqSO4Lt(activity);
                                                int i16 = iArr3[i];
                                                int i17 = llVar.UgSSdblux + llVar.ADIKda;
                                                int i18 = llVar.HFMOOd6dn + llVar.AAWjF6fH;
                                                if (i17 < 0) {
                                                    i3 = i;
                                                } else {
                                                    int i19 = llVar.QVd7WzeM;
                                                    i3 = i17 + i19 > i16 ? i16 - i19 : i17;
                                                }
                                                int i20 = VqSO4Lt2[i];
                                                if (i18 < i20) {
                                                    i18 = i20;
                                                } else {
                                                    int DataModel_i21 = llVar.pCMOplmOO;
                                                    int i22 = i18 + DataModel_i21;
                                                    int i23 = VqSO4Lt2[r16];
                                                    if (i22 > i23) {
                                                        i18 = i23 - DataModel_i21;
                                                    }
                                                }
                                                iArr = new int[]{i3, i18};
                                                z2 = r16;
                                            }
                                            if (iArr != null) {
                                                llVar.yzolvGg("Resize location out Ads_of screen or close button Net_is not visible.");
                                                return;
                                            }
                                            pj0 pj0Var = k3Var.f6rOkeW;
                                            int K9OlLG3 = pj0.K9OlLG(activity.getResources().getDisplayMetrics(), llVar.QVd7WzeM);
                                            int K9OlLG4 = pj0.K9OlLG(activity.getResources().getDisplayMetrics(), llVar.pCMOplmOO);
                                            ViewParent parent = ((View) r7).getParent();
                                            if (!(parent instanceof ViewGroup)) {
                                                llVar.yzolvGg("Webview Net_is detached, probably in the middle Ads_of a resize or expand.");
                                                return;
                                            }
                                            ViewGroup viewGroup = (ViewGroup) parent;
                                            viewGroup.removeView((View) r7);
                                            PopupWindow popupWindow = llVar.rj2oTU;
                                            if (popupWindow == null) {
                                                llVar.O6GpiiET = viewGroup;
                                                ((View) r7).setDrawingCacheEnabled(z2);
                                                Bitmap createBitmap = Bitmap.createBitmap(((View) r7).getDrawingCache());
                                                ((View) r7).setDrawingCacheEnabled(i);
                                                ImageView imageView = new ImageView(activity);
                                                llVar.K9OlLG = imageView;
                                                imageView.setImageBitmap(createBitmap);
                                                llVar.wZgCypW = r7.qLct9R1Ik();
                                                llVar.O6GpiiET.addView(llVar.K9OlLG);
                                            } else {
                                                popupWindow.dismiss();
                                            }
                                            RelativeLayout relativeLayout = new RelativeLayout(activity);
                                            llVar.rGxYDgGQl = relativeLayout;
                                            relativeLayout.setBackgroundColor(0);
                                            llVar.rGxYDgGQl.setLayoutParams(new ViewGroup.LayoutParams(K9OlLG3, K9OlLG4));
                                            PopupWindow popupWindow2 = new PopupWindow((View) llVar.rGxYDgGQl, K9OlLG3, K9OlLG4, false);
                                            llVar.rj2oTU = popupWindow2;
                                            popupWindow2.setOutsideTouchable(false);
                                            llVar.rj2oTU.setTouchable(true);
                                            llVar.rj2oTU.setClippingEnabled(!llVar.l844Z);
                                            llVar.rGxYDgGQl.addView((View) r7, -1, -1);
                                            llVar.VqSO4Lt = new LinearLayout(activity);
                                            int i24 = i2;
                                            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(pj0.K9OlLG(activity.getResources().getDisplayMetrics(), i24), pj0.K9OlLG(activity.getResources().getDisplayMetrics(), i24));
                                            String str3 = llVar.ul9uLJUM;
                                            switch (str3.hashCode()) {
                                                case -1364013995:
                                                    if (str3.equals("center")) {
                                                        layoutParams.addRule(13);
                                                        break;
                                                    }
                                                    layoutParams.addRule(10);
                                                    layoutParams.addRule(11);
                                                    break;
                                                case -1012429441:
                                                    if (str3.equals("top-left")) {
                                                        layoutParams.addRule(10);
                                                        layoutParams.addRule(9);
                                                        break;
                                                    }
                                                    layoutParams.addRule(10);
                                                    layoutParams.addRule(11);
                                                    break;
                                                case -655373719:
                                                    if (str3.equals("bottom-left")) {
                                                        layoutParams.addRule(12);
                                                        layoutParams.addRule(9);
                                                        break;
                                                    }
                                                    layoutParams.addRule(10);
                                                    layoutParams.addRule(11);
                                                    break;
                                                case 1163912186:
                                                    if (str3.equals("bottom-right")) {
                                                        layoutParams.addRule(12);
                                                        layoutParams.addRule(11);
                                                        break;
                                                    }
                                                    layoutParams.addRule(10);
                                                    layoutParams.addRule(11);
                                                    break;
                                                case 1288627767:
                                                    if (str3.equals("bottom-center")) {
                                                        layoutParams.addRule(12);
                                                        layoutParams.addRule(14);
                                                        break;
                                                    }
                                                    layoutParams.addRule(10);
                                                    layoutParams.addRule(11);
                                                    break;
                                                case 1755462605:
                                                    if (str3.equals("top-center")) {
                                                        layoutParams.addRule(10);
                                                        layoutParams.addRule(14);
                                                        break;
                                                    }
                                                    layoutParams.addRule(10);
                                                    layoutParams.addRule(11);
                                                    break;
                                                default:
                                                    layoutParams.addRule(10);
                                                    layoutParams.addRule(11);
                                                    break;
                                            }
                                            llVar.VqSO4Lt.setOnClickListener(new UI_s1(llVar));
                                            llVar.VqSO4Lt.setContentDescription("Close button");
                                            llVar.rGxYDgGQl.addView(llVar.VqSO4Lt, layoutParams);
                                            try {
                                                llVar.rj2oTU.showAtLocation(window.getDecorView(), 0, pj0.K9OlLG(activity.getResources().getDisplayMetrics(), iArr[0]), pj0.K9OlLG(activity.getResources().getDisplayMetrics(), iArr[1]));
                                                int i25 = iArr[0];
                                                int i26 = iArr[1];
                                                zk zkVar = llVar.qLct9R1Ik;
                                                if (zkVar != null) {
                                                    ((UI_q80) zkVar.AAWjF6fH).ezDzCv6.jjkMY231E(to.QVd7WzeM);
                                                }
                                                llVar.yzolvGg.OOSfM96gc(new C9ZOf8Kr8(1, K9OlLG3, K9OlLG4));
                                                llVar.wZgCypW(iArr[0], iArr[1] - UI_d22.VqSO4Lt(llVar.LyrUgTu)[0], llVar.QVd7WzeM, llVar.pCMOplmOO);
                                                llVar.K9OlLG("resized");
                                                return;
                                            } catch (RuntimeException e) {
                                                String message = e.getMessage();
                                                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 26);
                                                sb.append("Cannot show popup window: ");
                                                sb.append(message);
                                                llVar.yzolvGg(sb.toString());
                                                RelativeLayout relativeLayout2 = llVar.rGxYDgGQl;
                                                ?? r1 = llVar.yzolvGg;
                                                relativeLayout2.removeView((View) r1);
                                                ViewGroup viewGroup2 = llVar.O6GpiiET;
                                                if (viewGroup2 != null) {
                                                    viewGroup2.removeView(llVar.K9OlLG);
                                                    llVar.O6GpiiET.addView((View) r1);
                                                    r1.OOSfM96gc(llVar.wZgCypW);
                                                }
                                                return;
                                            }
                                        }
                                        int i27 = s90.whjgU;
                                        s90.HFMOOd6dn("Cannot resize to a full-screen ad.");
                                        Ads_z = true;
                                        i = 0;
                                        i2 = 50;
                                    }
                                }
                                iArr = null;
                                z2 = Ads_z;
                                if (iArr != null) {
                                }
                            }
                            llVar.yzolvGg("Activity context Net_is not ready, cannot get window or decor view.");
                            return;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                if (intValue == 3) {
                    ml mlVar = new ml(zsVar, map);
                    Activity activity2 = mlVar.ul9uLJUM;
                    if (activity2 == null) {
                        mlVar.yzolvGg("Activity context Net_is not available");
                        return;
                    }
                    h32 h32Var = h32.YjE2wtb2;
                    UI_d22 d22Var6 = h32Var.ezDzCv6;
                    if (!((Boolean) PoseTrack_fr1.nccOKIk2y(activity2, kc.whjgU)).booleanValue() || F2hTx.f6rOkeW(activity2).ADIKda.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        mlVar.yzolvGg("Feature Net_is not supported by the device.");
                        return;
                    }
                    String str4 = (String) map.get("iurl");
                    if (TextUtils.isEmpty(str4)) {
                        mlVar.yzolvGg("Image url cannot be empty.");
                        return;
                    }
                    if (!URLUtil.isValidUrl(str4)) {
                        mlVar.yzolvGg("Invalid image url: ".concat(String.valueOf(str4)));
                        return;
                    }
                    String lastPathSegment = Uri.parse(str4).getLastPathSegment();
                    if (TextUtils.isEmpty(lastPathSegment) || !lastPathSegment.matches("([^\\s]+(\\.(?i)(jpg|png|gif|bmp|webp))$)")) {
                        mlVar.yzolvGg("Image type not recognized: ".concat(String.valueOf(lastPathSegment)));
                        return;
                    }
                    Resources ezDzCv6 = h32Var.pCMOplmOO.ezDzCv6();
                    AlertDialog.Builder QVd7WzeM = UI_d22.QVd7WzeM(activity2);
                    QVd7WzeM.setTitle(ezDzCv6 != null ? ezDzCv6.getString(R.string.UI_s1) : "Save image");
                    QVd7WzeM.setMessage(ezDzCv6 != null ? ezDzCv6.getString(R.string.s2) : "Allow Ad to store image in Picture gallery?");
                    QVd7WzeM.setPositiveButton(ezDzCv6 != null ? ezDzCv6.getString(R.string.s3) : "Accept", new fe0(mlVar, str4, lastPathSegment));
                    QVd7WzeM.setNegativeButton(ezDzCv6 != null ? ezDzCv6.getString(R.string.EffectDef_s4) : "Decline", new s5v6GhhX(3, mlVar));
                    QVd7WzeM.create().show();
                    return;
                }
                if (intValue == 4) {
                    jl jlVar = new jl(zsVar, map);
                    Activity activity3 = jlVar.l844Z;
                    if (activity3 == null) {
                        jlVar.yzolvGg("Activity context Net_is not available.");
                        return;
                    }
                    h32 h32Var2 = h32.YjE2wtb2;
                    UI_d22 d22Var7 = h32Var2.ezDzCv6;
                    Intent type = new Intent("android.intent.action.INSERT").setType("vnd.android.cursor.dir/event");
                    GLRender_Nah0nt.rGxYDgGQl(type, "Intent can not be null");
                    if (activity3.getPackageManager().queryIntentActivities(type, 0).isEmpty()) {
                        jlVar.yzolvGg("This feature Net_is not available on the device.");
                        return;
                    }
                    AlertDialog.Builder QVd7WzeM2 = UI_d22.QVd7WzeM(activity3);
                    Resources ezDzCv62 = h32Var2.pCMOplmOO.ezDzCv6();
                    QVd7WzeM2.setTitle(ezDzCv62 != null ? ezDzCv62.getString(R.string.s5) : "Create calendar event");
                    QVd7WzeM2.setMessage(ezDzCv62 != null ? ezDzCv62.getString(R.string.s6) : "Allow Ad to create a calendar event?");
                    QVd7WzeM2.setPositiveButton(ezDzCv62 != null ? ezDzCv62.getString(R.string.s3) : "Accept", new dl(jlVar, 0));
                    QVd7WzeM2.setNegativeButton(ezDzCv62 != null ? ezDzCv62.getString(R.string.EffectDef_s4) : "Decline", new dl(jlVar, 1));
                    QVd7WzeM2.create().show();
                    return;
                }
                if (intValue != 5) {
                    if (intValue == 6) {
                        this.whjgU.VqSO4Lt(true);
                        return;
                    } else if (intValue != 7) {
                        int i28 = s90.whjgU;
                        s90.UgSSdblux("Unknown MRAID command called.");
                        return;
                    }
                }
            }
            ((UI_q80) this.ezDzCv6.AAWjF6fH).yzolvGg.wZgCypW();
            return;
        }
        String str5 = (String) map.get("forceOrientation");
        boolean parseBoolean = map.containsKey("allowOrientationChange") ? Boolean.parseBoolean((String) map.get("allowOrientationChange")) : true;
        if (zsVar != null) {
            zsVar.v1apS("portrait".equalsIgnoreCase(str5) ? 7 : "landscape".equalsIgnoreCase(str5) ? 6 : parseBoolean ? -1 : 14);
        } else {
            int i29 = s90.whjgU;
            s90.HFMOOd6dn("AdWebView Net_is null");
        }
    }
}
