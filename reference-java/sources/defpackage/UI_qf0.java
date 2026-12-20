package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;
import org.mozilla.javascript.ES6Iterator;

/* loaded from: classes2.dex */
public final class UI_qf0 implements oe0 {
    public final vQk05GH HFMOOd6dn;
    public final ba0 UgSSdblux;
    public final Graphics_hp ezDzCv6;
    public final bv f6rOkeW;
    public final e80 l844Z;
    public final Context pCMOplmOO;
    public final wn0 ul9uLJUM;
    public final jq whjgU;

    public UI_qf0(bv bvVar, jq jqVar, Graphics_hp hpVar, wn0 wn0Var, e80 e80Var, ba0 ba0Var, vQk05GH vqk05gh, Context context, UI_ap apVar) {
        this.HFMOOd6dn = vqk05gh;
        this.pCMOplmOO = context;
        this.f6rOkeW = bvVar;
        this.whjgU = jqVar;
        this.ezDzCv6 = hpVar;
        this.ul9uLJUM = wn0Var;
        this.l844Z = e80Var;
        this.UgSSdblux = ba0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0449  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final s71 ezDzCv6(final in0 in0Var, final zm0 zm0Var, final JSONObject jSONObject) {
        y4 y4Var;
        zo zoVar;
        h2YQEP h2yqep;
        Graphics_hp hpVar;
        ba0 ba0Var;
        String str;
        y4 y4Var2;
        zo zoVar2;
        Graphics_g70 g70Var;
        String str2;
        Executor executor;
        bn0 bn0Var;
        h2YQEP h2yqep2;
        int i;
        Graphics_hp hpVar2;
        h2YQEP h2yqep3;
        c12 c12Var;
        h2YQEP h2yqep4;
        JSONObject optJSONObject;
        bn0 bn0Var2;
        String str3;
        y4 y4Var3;
        h2YQEP l844Z;
        JSONObject lfEweIeJ;
        boolean Ads_z;
        JSONObject optJSONObject2;
        String str4;
        h2YQEP h2yqep5;
        jq jqVar;
        String str5;
        h2YQEP h2yqep6;
        h2YQEP ul9uLJUM;
        Graphics_g70 g70Var2;
        y4 y4Var4;
        zo zoVar3;
        ba0 ba0Var2;
        c81 c81Var;
        JSONArray optJSONArray;
        c81 c81Var2;
        h2YQEP h2yqep7;
        h2YQEP h2yqep8;
        h2YQEP vnhhF08tq;
        JSONArray jSONArray;
        int i2;
        h2YQEP h2yqep9;
        Net_M1A8Hm7 m1A8Hm7;
        String str6;
        Future future;
        h2YQEP nxY6Wnl;
        JSONArray optJSONArray2;
        boolean z2;
        g71 nxY6Wnl2;
        zo zoVar4;
        qc qcVar = PoseTrack_tc.IiCqZky;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
            cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, this.UgSSdblux, "rendering-webview-creation-start");
        }
        final h2YQEP whjgU = this.ul9uLJUM.whjgU();
        boolean booleanValue = ((Boolean) scVar2.f6rOkeW(PoseTrack_tc.aVT8UTdKa)).booleanValue();
        Context context = this.pCMOplmOO;
        if (booleanValue) {
            bp bpVar = zm0Var.efpUr;
            if (bpVar != null) {
                dn0 dn0Var = zm0Var.rj2oTU;
                zoVar4 = new zo(context, this.HFMOOd6dn, bpVar, dn0Var == null ? null : dn0Var.whjgU);
            } else {
                zoVar4 = null;
            }
            y4Var = new y4(context, zoVar4);
            zoVar = zoVar4;
        } else {
            y4Var = new y4(context, null);
            zoVar = null;
        }
        y4 y4Var5 = y4Var;
        Graphics_hp hpVar3 = this.ezDzCv6;
        jq jqVar2 = (jq) hpVar3.AAWjF6fH;
        Graphics_g70 g70Var3 = (Graphics_g70) hpVar3.QVd7WzeM;
        ye yeVar = g70Var3.pCMOplmOO;
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.IeSHm)).booleanValue()) {
            cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, (ba0) hpVar3.yzolvGg, "rendering-native-assets-loading-start");
        }
        h2YQEP whjgU2 = jqVar2.whjgU(new UI_z60(hpVar3, in0Var, zm0Var, jSONObject, 0));
        hpVar3.VqSO4Lt(46, whjgU2);
        Executor executor2 = g70Var3.HFMOOd6dn;
        ba0 ba0Var3 = g70Var3.qLct9R1Ik;
        final h2YQEP f6rOkeW = g70Var3.f6rOkeW(jSONObject.optJSONArray("images"), yeVar.AAWjF6fH, yeVar.ETXmI, 47);
        hpVar3.VqSO4Lt(48, f6rOkeW);
        bn0 bn0Var3 = (bn0) in0Var.whjgU.AAWjF6fH;
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.z0RjZJX)).booleanValue()) {
            JSONArray optJSONArray3 = jSONObject.optJSONArray("images");
            if (optJSONArray3 == null || optJSONArray3.length() <= 0) {
                h2yqep = whjgU2;
                hpVar = hpVar3;
                ba0Var = ba0Var3;
                str = "images";
                y4Var2 = y4Var5;
                zoVar2 = zoVar;
                g70Var = g70Var3;
                str2 = "html";
                executor = executor2;
                bn0Var = bn0Var3;
                h2yqep2 = c81.AAWjF6fH;
            } else {
                JSONObject optJSONObject3 = optJSONArray3.optJSONObject(0);
                if (optJSONObject3 == null) {
                    h2yqep4 = c81.AAWjF6fH;
                } else if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.gUDwEioZs)).booleanValue() && optJSONObject3.has((String) scVar2.f6rOkeW(PoseTrack_tc.bGaas))) {
                    h2yqep4 = c81.AAWjF6fH;
                } else {
                    String optString = optJSONObject3.optString("base_url");
                    String optString2 = optJSONObject3.optString("html");
                    int optInt = optJSONObject3.optInt("width", 0);
                    int optInt2 = optJSONObject3.optInt("height", 0);
                    if (optInt != 0) {
                        i = optInt;
                    } else if (optInt2 != 0) {
                        i = 0;
                    } else {
                        h2yqep3 = whjgU2;
                        hpVar2 = hpVar3;
                        c12Var = c12.f6rOkeW();
                        if (TextUtils.isEmpty(optString2)) {
                            if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.iWnsRg)).booleanValue()) {
                                cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, ba0Var3, "native-assets-loading-image-composition-start");
                            }
                            str2 = "html";
                            ba0Var = ba0Var3;
                            str = "images";
                            zo zoVar5 = zoVar;
                            h2yqep = h2yqep3;
                            hpVar = hpVar2;
                            g70Var = g70Var3;
                            bn0Var = bn0Var3;
                            y4Var2 = y4Var5;
                            zoVar2 = zoVar5;
                            g71 nxY6Wnl3 = PoseTrack_fr1.nxY6Wnl(c81.AAWjF6fH, new Ads_e70(g70Var3, c12Var, zm0Var, bn0Var3, y4Var5, zoVar5, optString, optString2, 0), kq.UgSSdblux);
                            h2yqep2 = PoseTrack_fr1.nxY6Wnl(nxY6Wnl3, new f70(nxY6Wnl3, 0), kq.pCMOplmOO);
                            if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.l8D8scy7d)).booleanValue()) {
                                executor = executor2;
                                EffectDef_L2rF0s4.jFnKp(h2yqep2, "NativeAssetsLoader.loadImageHtml", executor);
                            } else {
                                executor = executor2;
                            }
                        } else {
                            ba0Var = ba0Var3;
                            str = "images";
                            y4Var2 = y4Var5;
                            zoVar2 = zoVar;
                            g70Var = g70Var3;
                            str2 = "html";
                            h2yqep = h2yqep3;
                            hpVar = hpVar2;
                            executor = executor2;
                            bn0Var = bn0Var3;
                            h2yqep2 = c81.AAWjF6fH;
                        }
                    }
                    h2yqep3 = whjgU2;
                    hpVar2 = hpVar3;
                    c12Var = new c12(g70Var3.f6rOkeW, new bbMhSW(i, optInt2));
                    if (TextUtils.isEmpty(optString2)) {
                    }
                }
            }
            final Graphics_hp hpVar4 = hpVar;
            hpVar4.VqSO4Lt(50, h2yqep2);
            h2YQEP whjgU3 = g70Var.whjgU(jSONObject.optJSONObject("secondary_image"), yeVar.AAWjF6fH, 51);
            hpVar4.VqSO4Lt(52, whjgU3);
            h2YQEP whjgU4 = g70Var.whjgU(jSONObject.optJSONObject("app_icon"), yeVar.AAWjF6fH, 53);
            hpVar4.VqSO4Lt(54, whjgU4);
            optJSONObject = jSONObject.optJSONObject("attribution");
            if (optJSONObject != null) {
                l844Z = c81.AAWjF6fH;
                str3 = "image";
                bn0Var2 = bn0Var;
                y4Var3 = y4Var2;
            } else {
                JSONArray optJSONArray4 = optJSONObject.optJSONArray(str);
                bn0Var2 = bn0Var;
                JSONObject optJSONObject4 = optJSONObject.optJSONObject("image");
                if (optJSONArray4 == null && optJSONObject4 != null) {
                    optJSONArray4 = new JSONArray();
                    optJSONArray4.put(optJSONObject4);
                }
                str3 = "image";
                y4Var3 = y4Var2;
                l844Z = g70Var.l844Z("NativeAssetsLoader.loadAttributionInfo", optJSONObject.optBoolean("require"), PoseTrack_fr1.vnhhF08tq(g70Var.f6rOkeW(optJSONArray4, false, true, 55), new qRkRQ(g70Var, 2, optJSONObject), executor));
            }
            h2YQEP h2yqep10 = l844Z;
            hpVar4.VqSO4Lt(56, h2yqep10);
            String[] strArr = {"html_containers", "instream"};
            lfEweIeJ = EffectShapeDefinitions.lfEweIeJ(jSONObject, strArr);
            if (lfEweIeJ != null) {
                optJSONObject2 = null;
                Ads_z = true;
            } else {
                Ads_z = true;
                optJSONObject2 = lfEweIeJ.optJSONObject(strArr[1]);
            }
            if (optJSONObject2 != null) {
                JSONObject optJSONObject5 = jSONObject.optJSONObject("video");
                if (optJSONObject5 == null) {
                    ul9uLJUM = c81.AAWjF6fH;
                } else {
                    String optString3 = optJSONObject5.optString("vast_xml");
                    boolean z3 = (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.NSe0qPs3)).booleanValue() && optJSONObject5.has(str2)) ? Ads_z : false;
                    if (!TextUtils.isEmpty(optString3) || z3) {
                        if (z3) {
                            str4 = "video";
                            h2yqep5 = h2yqep10;
                            jqVar = jqVar2;
                            str5 = str3;
                            z2 = z3;
                            nxY6Wnl2 = g70Var.ul9uLJUM(optJSONObject5, zm0Var, bn0Var2, y4Var3, zoVar2);
                            h2yqep6 = whjgU4;
                        } else {
                            str4 = "video";
                            h2yqep5 = h2yqep10;
                            jqVar = jqVar2;
                            str5 = str3;
                            z2 = z3;
                            y4 y4Var6 = y4Var3;
                            Ads_n70 n70Var = g70Var.ADIKda;
                            n70Var.getClass();
                            if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.iWnsRg)).booleanValue()) {
                                h2yqep6 = whjgU4;
                                cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, n70Var.AAWjF6fH, "native-assets-loading-video-start");
                            } else {
                                h2yqep6 = whjgU4;
                            }
                            c81 c81Var3 = c81.AAWjF6fH;
                            UI_xfa2X5Hye xfa2x5hye = new UI_xfa2X5Hye(2, n70Var, y4Var6, zoVar2);
                            Executor executor3 = n70Var.whjgU;
                            y4Var3 = y4Var6;
                            nxY6Wnl2 = PoseTrack_fr1.nxY6Wnl(PoseTrack_fr1.nxY6Wnl(c81Var3, xfa2x5hye, executor3), new c5(n70Var, 5, optJSONObject5), executor3);
                        }
                        ul9uLJUM = g70Var.l844Z(true != z2 ? "NativeAssetsLoader.loadVideoView" : "NativeAssetsLoader.loadVideoHtml", false, PoseTrack_fr1.DeqBrqJkz(nxY6Wnl2, ((Integer) scVar2.f6rOkeW(PoseTrack_tc.jTq6z)).intValue(), TimeUnit.SECONDS, g70Var.QVd7WzeM));
                        g70Var2 = g70Var;
                        zoVar3 = zoVar2;
                        y4Var4 = y4Var3;
                        hpVar4.VqSO4Lt(58, ul9uLJUM);
                        int i3 = 3;
                        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.mCGmCRW)).booleanValue()) {
                            String str7 = str4;
                            if (jSONObject.has(str7)) {
                                JSONObject optJSONObject6 = jSONObject.optJSONObject(str7);
                                if (optJSONObject6.has("flags") && (optJSONArray2 = optJSONObject6.optJSONArray("flags")) != null) {
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= optJSONArray2.length()) {
                                            break;
                                        }
                                        JSONObject optJSONObject7 = optJSONArray2.optJSONObject(i4);
                                        if (optJSONObject7 == null || !optJSONObject7.optString("key").equals("afma_video_player_type")) {
                                            i4++;
                                            ba0Var = ba0Var;
                                            i3 = 3;
                                        } else {
                                            try {
                                                if (Integer.parseInt(optJSONObject7.optString(ES6Iterator.VALUE_PROPERTY)) == i3) {
                                                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.iWnsRg)).booleanValue()) {
                                                        ba0Var2 = ba0Var;
                                                        cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, ba0Var2, "native-assets-loading-media-start");
                                                    } else {
                                                        ba0Var2 = ba0Var;
                                                    }
                                                    pq pqVar = new pq();
                                                    ul9uLJUM.l844Z(new Ads_z71(ul9uLJUM, 0, new mc(g70Var2, pqVar)), kq.UgSSdblux);
                                                    hpVar4.VqSO4Lt(61, pqVar);
                                                    c81Var = pqVar;
                                                }
                                            } catch (NumberFormatException unused) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        ba0Var2 = ba0Var;
                        c81Var = PoseTrack_fr1.YjE2wtb2(new Bundle());
                        Net_M1A8Hm7 m1A8Hm72 = (Net_M1A8Hm7) hpVar4.ETXmI;
                        Executor executor4 = (Executor) m1A8Hm72.AAWjF6fH;
                        optJSONArray = jSONObject.optJSONArray("custom_assets");
                        if (optJSONArray == null) {
                            vnhhF08tq = PoseTrack_fr1.YjE2wtb2(Collections.EMPTY_LIST);
                            h2yqep7 = ul9uLJUM;
                            c81Var2 = c81Var;
                            h2yqep8 = whjgU3;
                        } else {
                            c81Var2 = c81Var;
                            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.iWnsRg)).booleanValue()) {
                                h2yqep7 = ul9uLJUM;
                                cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, (ba0) m1A8Hm72.ETXmI, "native-assets-loading-custom-start");
                            } else {
                                h2yqep7 = ul9uLJUM;
                            }
                            ArrayList arrayList = new ArrayList();
                            int length = optJSONArray.length();
                            int i5 = 0;
                            while (i5 < length) {
                                int i6 = length;
                                JSONObject optJSONObject8 = optJSONArray.optJSONObject(i5);
                                if (optJSONObject8 == null) {
                                    future = c81.AAWjF6fH;
                                    h2yqep9 = whjgU3;
                                    jSONArray = optJSONArray;
                                } else {
                                    jSONArray = optJSONArray;
                                    String optString4 = optJSONObject8.optString("name");
                                    if (optString4 == null) {
                                        future = c81.AAWjF6fH;
                                        h2yqep9 = whjgU3;
                                    } else {
                                        i2 = i5;
                                        String optString5 = optJSONObject8.optString("type");
                                        h2yqep9 = whjgU3;
                                        if ("string".equals(optString5)) {
                                            future = PoseTrack_fr1.YjE2wtb2(new h70(optString4, optJSONObject8.optString("string_value")));
                                            str6 = str5;
                                            m1A8Hm7 = m1A8Hm72;
                                            arrayList.add(future);
                                            i5 = i2 + 1;
                                            length = i6;
                                            optJSONArray = jSONArray;
                                            whjgU3 = h2yqep9;
                                            m1A8Hm72 = m1A8Hm7;
                                            str5 = str6;
                                        } else {
                                            String str8 = str5;
                                            if (str8.equals(optString5)) {
                                                Graphics_g70 g70Var4 = (Graphics_g70) m1A8Hm72.QVd7WzeM;
                                                m1A8Hm7 = m1A8Hm72;
                                                str6 = str8;
                                                future = PoseTrack_fr1.vnhhF08tq(g70Var4.whjgU(optJSONObject8.optJSONObject("image_value"), g70Var4.pCMOplmOO.AAWjF6fH, 0), new ug(optString4, 2), executor4);
                                            } else {
                                                m1A8Hm7 = m1A8Hm72;
                                                str6 = str8;
                                                future = c81.AAWjF6fH;
                                            }
                                            arrayList.add(future);
                                            i5 = i2 + 1;
                                            length = i6;
                                            optJSONArray = jSONArray;
                                            whjgU3 = h2yqep9;
                                            m1A8Hm72 = m1A8Hm7;
                                            str5 = str6;
                                        }
                                    }
                                }
                                i2 = i5;
                                str6 = str5;
                                m1A8Hm7 = m1A8Hm72;
                                arrayList.add(future);
                                i5 = i2 + 1;
                                length = i6;
                                optJSONArray = jSONArray;
                                whjgU3 = h2yqep9;
                                m1A8Hm72 = m1A8Hm7;
                                str5 = str6;
                            }
                            h2yqep8 = whjgU3;
                            vnhhF08tq = PoseTrack_fr1.vnhhF08tq(PoseTrack_fr1.udFZ2CUi(arrayList), xUr1Qlpx.QVd7WzeM, executor4);
                        }
                        hpVar4.VqSO4Lt(63, vnhhF08tq);
                        if (jSONObject.optBoolean("enable_omid")) {
                            JSONObject optJSONObject9 = jSONObject.optJSONObject("omid_settings");
                            if (optJSONObject9 == null) {
                                nxY6Wnl = c81.AAWjF6fH;
                            } else {
                                String optString6 = optJSONObject9.optString("omid_html");
                                if (TextUtils.isEmpty(optString6)) {
                                    nxY6Wnl = c81.AAWjF6fH;
                                } else {
                                    qc qcVar2 = PoseTrack_tc.iWnsRg;
                                    g5 g5Var2 = g5.l844Z;
                                    if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(qcVar2)).booleanValue()) {
                                        cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, ba0Var2, "native-assets-loading-omid-start");
                                    }
                                    nxY6Wnl = PoseTrack_fr1.nxY6Wnl(c81.AAWjF6fH, new UI_gj(g70Var2, optString6, zoVar3, y4Var4), kq.UgSSdblux);
                                    if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(PoseTrack_tc.l8D8scy7d)).booleanValue()) {
                                        EffectDef_L2rF0s4.jFnKp(nxY6Wnl, "NativeAssetsLoader.omidWebView", executor);
                                    }
                                }
                            }
                        } else {
                            nxY6Wnl = c81.AAWjF6fH;
                        }
                        final h2YQEP h2yqep11 = nxY6Wnl;
                        hpVar4.VqSO4Lt(65, h2yqep11);
                        ArrayList arrayList2 = new ArrayList();
                        final h2YQEP h2yqep12 = h2yqep;
                        arrayList2.add(h2yqep12);
                        arrayList2.add(f6rOkeW);
                        arrayList2.add(h2yqep2);
                        final h2YQEP h2yqep13 = h2yqep8;
                        arrayList2.add(h2yqep13);
                        final h2YQEP h2yqep14 = h2yqep6;
                        arrayList2.add(h2yqep14);
                        final h2YQEP h2yqep15 = h2yqep5;
                        arrayList2.add(h2yqep15);
                        final h2YQEP h2yqep16 = h2yqep7;
                        arrayList2.add(h2yqep16);
                        final c81 c81Var4 = c81Var2;
                        arrayList2.add(c81Var4);
                        arrayList2.add(vnhhF08tq);
                        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.pFgXR)).booleanValue() || jSONObject.optInt("template_id") == 3) {
                            arrayList2.add(h2yqep11);
                        }
                        h41 O6GpiiET = h41.O6GpiiET(arrayList2);
                        final zo zoVar6 = zoVar3;
                        final h2YQEP h2yqep17 = vnhhF08tq;
                        final h2YQEP h2yqep18 = h2yqep2;
                        Callable callable = new Callable() { // from class: y60
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                List list;
                                JSONObject optJSONObject10;
                                Graphics_hp hpVar5 = Graphics_hp.this;
                                h2YQEP h2yqep19 = h2yqep12;
                                h2YQEP h2yqep20 = f6rOkeW;
                                h2YQEP h2yqep21 = h2yqep14;
                                h2YQEP h2yqep22 = h2yqep13;
                                h2YQEP h2yqep23 = h2yqep15;
                                JSONObject jSONObject2 = jSONObject;
                                h2YQEP h2yqep24 = h2yqep16;
                                h2YQEP h2yqep25 = c81Var4;
                                h2YQEP h2yqep26 = h2yqep18;
                                h2YQEP h2yqep27 = h2yqep11;
                                h2YQEP h2yqep28 = h2yqep17;
                                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.IeSHm)).booleanValue()) {
                                    cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, (ba0) hpVar5.yzolvGg, "rendering-native-assets-loading-end");
                                }
                                UI_u50 u50Var = (UI_u50) h2yqep19.get();
                                List list2 = (List) h2yqep20.get();
                                synchronized (u50Var) {
                                    u50Var.l844Z = list2;
                                }
                                jf jfVar = (jf) h2yqep21.get();
                                synchronized (u50Var) {
                                    u50Var.rj2oTU = jfVar;
                                }
                                jf jfVar2 = (jf) h2yqep22.get();
                                synchronized (u50Var) {
                                    u50Var.rGxYDgGQl = jfVar2;
                                }
                                bf bfVar = (bf) h2yqep23.get();
                                synchronized (u50Var) {
                                    u50Var.ezDzCv6 = bfVar;
                                }
                                JSONObject optJSONObject11 = jSONObject2.optJSONObject("mute");
                                if (optJSONObject11 == null) {
                                    d41 d41Var = h41.AAWjF6fH;
                                    list = l51.yzolvGg;
                                } else {
                                    JSONArray optJSONArray5 = optJSONObject11.optJSONArray("reasons");
                                    if (optJSONArray5 == null || optJSONArray5.length() <= 0) {
                                        d41 d41Var2 = h41.AAWjF6fH;
                                        list = l51.yzolvGg;
                                    } else {
                                        ArrayList arrayList3 = new ArrayList();
                                        for (int i7 = 0; i7 < optJSONArray5.length(); i7++) {
                                            Ads_ei0 UgSSdblux = Graphics_g70.UgSSdblux(optJSONArray5.optJSONObject(i7));
                                            if (UgSSdblux != null) {
                                                arrayList3.add(UgSSdblux);
                                            }
                                        }
                                        list = h41.O6GpiiET(arrayList3);
                                    }
                                }
                                synchronized (u50Var) {
                                    u50Var.UgSSdblux = list;
                                }
                                JSONObject optJSONObject12 = jSONObject2.optJSONObject("mute");
                                Ads_ei0 UgSSdblux2 = (optJSONObject12 == null || (optJSONObject10 = optJSONObject12.optJSONObject("default_reason")) == null) ? null : Graphics_g70.UgSSdblux(optJSONObject10);
                                synchronized (u50Var) {
                                    u50Var.HFMOOd6dn = UgSSdblux2;
                                }
                                UI_zs zsVar = (UI_zs) h2yqep24.get();
                                if (zsVar != null) {
                                    synchronized (u50Var) {
                                        u50Var.ADIKda = zsVar;
                                    }
                                    View EdgpIq = zsVar.EdgpIq();
                                    synchronized (u50Var) {
                                        u50Var.wZgCypW = EdgpIq;
                                    }
                                    vt HFMOOd6dn = zsVar.HFMOOd6dn();
                                    synchronized (u50Var) {
                                        u50Var.whjgU = HFMOOd6dn;
                                    }
                                }
                                u50Var.ul9uLJUM().putAll((Bundle) h2yqep25.get());
                                UI_zs zsVar2 = (UI_zs) h2yqep26.get();
                                if (zsVar2 != null) {
                                    synchronized (u50Var) {
                                        u50Var.AAWjF6fH = zsVar2;
                                    }
                                    View EdgpIq2 = zsVar2.EdgpIq();
                                    synchronized (u50Var) {
                                        u50Var.K9OlLG = EdgpIq2;
                                    }
                                }
                                if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.pFgXR)).booleanValue() || jSONObject2.optInt("template_id") == 3) {
                                    UI_zs zsVar3 = (UI_zs) h2yqep27.get();
                                    if (zsVar3 != null) {
                                        synchronized (u50Var) {
                                            u50Var.QVd7WzeM = zsVar3;
                                        }
                                    }
                                } else {
                                    synchronized (u50Var) {
                                        u50Var.yzolvGg = h2yqep27;
                                    }
                                    pq pqVar2 = new pq();
                                    synchronized (u50Var) {
                                        u50Var.LyrUgTu = pqVar2;
                                    }
                                }
                                for (h70 h70Var : (List) h2yqep28.get()) {
                                    int Ads_i8 = h70Var.f6rOkeW;
                                    String str9 = h70Var.whjgU;
                                    if (Ads_i8 != 1) {
                                        Ads_we weVar = h70Var.ul9uLJUM;
                                        synchronized (u50Var) {
                                            ZFJHZ41h zFJHZ41h = u50Var.v1apS;
                                            if (weVar == null) {
                                                zFJHZ41h.remove(str9);
                                            } else {
                                                zFJHZ41h.put(str9, weVar);
                                            }
                                        }
                                    } else {
                                        u50Var.wZgCypW(str9, h70Var.ezDzCv6);
                                    }
                                }
                                return u50Var;
                            }
                        };
                        final s71 s71Var = new s71(O6GpiiET, false, false);
                        s71Var.kYyJL6z = new r71(s71Var, callable, jqVar);
                        s71Var.LjzdkTaiR();
                        l51 v1apS = h41.v1apS(new h2YQEP[]{whjgU, s71Var});
                        final y4 y4Var7 = y4Var4;
                        Callable callable2 = new Callable() { // from class: pf0
                            /* JADX WARN: Removed duplicated region for block: B:42:0x0957  */
                            @Override // java.util.concurrent.Callable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final Object call() {
                                UI_qf0 qf0Var;
                                UI_u50 u50Var;
                                final int i7;
                                UI_qf0 qf0Var2;
                                final int Ads_i8;
                                UI_qf0 qf0Var3 = UI_qf0.this;
                                s71 s71Var2 = s71Var;
                                h2YQEP h2yqep19 = whjgU;
                                in0 in0Var2 = in0Var;
                                zm0 zm0Var2 = zm0Var;
                                JSONObject jSONObject2 = jSONObject;
                                y4 y4Var8 = y4Var7;
                                zo zoVar7 = zoVar6;
                                UI_u50 u50Var2 = (UI_u50) s71Var2.get();
                                b80 b80Var = (b80) h2yqep19.get();
                                qc qcVar3 = PoseTrack_tc.IiCqZky;
                                g5 g5Var3 = g5.l844Z;
                                if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(qcVar3)).booleanValue()) {
                                    cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, qf0Var3.UgSSdblux, "rendering-webview-creation-end");
                                }
                                bv bvVar = qf0Var3.f6rOkeW;
                                Net_M1A8Hm7 m1A8Hm73 = new Net_M1A8Hm7(in0Var2, zm0Var2, (String) null);
                                l10 l10Var = new l10(3, u50Var2);
                                PoseTrack_BwRocq bwRocq = new PoseTrack_BwRocq(jSONObject2, b80Var, y4Var8, zoVar7);
                                Ads_cv cvVar = bvVar.whjgU;
                                bv bvVar2 = bvVar.ezDzCv6;
                                or1 f6rOkeW2 = or1.f6rOkeW(new aw(cvVar.Wfzx5PyIL, 12));
                                fz fzVar = new fz(m1A8Hm73, 0);
                                h50 h50Var = new h50(bwRocq, 0);
                                v40 v40Var = new v40(or1.f6rOkeW(new UI_op(fzVar, h50Var, 14)), 1);
                                or1 f6rOkeW3 = or1.f6rOkeW(new v5(12, v40Var));
                                wu wuVar = cvVar.pCMOplmOO;
                                MLInfer_p40 p40Var = Timeline_an1.pCMOplmOO;
                                or1 f6rOkeW4 = or1.f6rOkeW(new fp(wuVar, f6rOkeW3, p40Var, 1));
                                or1 f6rOkeW5 = or1.f6rOkeW(new mx(cvVar.HFMOOd6dn, f6rOkeW4, 0));
                                or1 f6rOkeW6 = or1.f6rOkeW(new ju(f6rOkeW4, f6rOkeW2, 3));
                                or1 or1Var = cvVar.ezDzCv6;
                                or1 or1Var2 = cvVar.UgSSdblux;
                                or1 f6rOkeW7 = or1.f6rOkeW(new px(f6rOkeW2, f6rOkeW5, or1Var, f6rOkeW6, or1Var2));
                                or1 f6rOkeW8 = or1.f6rOkeW(new ju(f6rOkeW7, f6rOkeW3, 5));
                                MLInfer_p40 p40Var2 = new MLInfer_p40(3);
                                fz fzVar2 = new fz(m1A8Hm73, 3);
                                or1 f6rOkeW9 = or1.f6rOkeW(new v00(bvVar2.pCMOplmOO, fzVar, p40Var2, fzVar2, or1Var2, cvVar.yzolvGg, cvVar.NypfFTf));
                                or1 f6rOkeW10 = or1.f6rOkeW(new b00(f6rOkeW9, 9));
                                int UI_i9 = ur1.ezDzCv6;
                                ArrayList arrayList3 = new ArrayList(1);
                                ArrayList arrayList4 = new ArrayList(3);
                                arrayList4.add(bvVar2.VqSO4Lt);
                                arrayList4.add(bvVar2.qLct9R1Ik);
                                arrayList4.add(f6rOkeW8);
                                arrayList3.add(f6rOkeW10);
                                or1 f6rOkeW11 = or1.f6rOkeW(new g10(new ur1(arrayList3, arrayList4), 3));
                                or1 f6rOkeW12 = or1.f6rOkeW(EffectDef_r20.QVd7WzeM);
                                or1 or1Var3 = cvVar.ezDzCv6;
                                or1 f6rOkeW13 = or1.f6rOkeW(new mx(f6rOkeW12, (tr1) or1Var3, 4));
                                fz fzVar3 = new fz(m1A8Hm73, 2);
                                pu puVar = cvVar.HFMOOd6dn;
                                or1 f6rOkeW14 = or1.f6rOkeW(new aw(puVar, 24));
                                or1 f6rOkeW15 = or1.f6rOkeW(EffectDef_rFNUJbAal.ADIKda);
                                or1 f6rOkeW16 = or1.f6rOkeW(new tw(puVar, cvVar.lfEweIeJ, f6rOkeW14, f6rOkeW15, cvVar.vw9q9qHLp, cvVar.ul9uLJUM));
                                or1 f6rOkeW17 = or1.f6rOkeW(new tw(cvVar.nxY6Wnl, cvVar.DeqBrqJkz, fzVar, fzVar3, f6rOkeW16, bvVar2.l844Z));
                                MLInfer_p40 p40Var3 = new MLInfer_p40(5);
                                or1 f6rOkeW18 = or1.f6rOkeW(new mx(f6rOkeW12, (tr1) or1Var3, 9));
                                or1 f6rOkeW19 = or1.f6rOkeW(EffectDef_b22.qLct9R1Ik);
                                v40 v40Var2 = new v40(f6rOkeW19, 4);
                                ArrayList arrayList5 = new ArrayList(2);
                                ArrayList arrayList6 = new ArrayList(1);
                                arrayList6.add(bvVar2.LjzdkTaiR);
                                arrayList5.add(f6rOkeW18);
                                arrayList5.add(v40Var2);
                                or1 f6rOkeW20 = or1.f6rOkeW(new fp(new ur1(arrayList5, arrayList6), fzVar, fzVar2, 5));
                                or1 f6rOkeW21 = or1.f6rOkeW(new v5(9, fzVar2));
                                or1 f6rOkeW22 = or1.f6rOkeW(new UI_ix(cvVar.HFMOOd6dn, cvVar.ezDzCv6, cvVar.ul9uLJUM, fzVar2, fzVar, bvVar2.yzolvGg, f6rOkeW17, p40Var3, p40Var2, cvVar.BeCsUfuE, bvVar2.LyrUgTu, bvVar2.l844Z, bvVar2.v1apS, f6rOkeW20, f6rOkeW21, bvVar2.QVd7WzeM));
                                n2 n2Var = new n2(f6rOkeW22, 25);
                                b00 b00Var = new b00(or1.f6rOkeW(new vw(fzVar, cvVar.QsFrG, 0)), 13);
                                ArrayList arrayList7 = new ArrayList(4);
                                ArrayList arrayList8 = new ArrayList(2);
                                arrayList7.add(bvVar2.rj2oTU);
                                arrayList8.add(bvVar2.rGxYDgGQl);
                                arrayList8.add(bvVar2.O6GpiiET);
                                arrayList7.add(f6rOkeW13);
                                arrayList7.add(n2Var);
                                arrayList7.add(b00Var);
                                or1 f6rOkeW23 = or1.f6rOkeW(new g10(new ur1(arrayList7, arrayList8), 4));
                                or1 f6rOkeW24 = or1.f6rOkeW(new v00(cvVar.HFMOOd6dn, cvVar.ZcicS, cvVar.yzolvGg, fzVar2, fzVar, cvVar.HyZdy, p40Var));
                                or1 f6rOkeW25 = or1.f6rOkeW(new b00(f6rOkeW24, 6));
                                or1 f6rOkeW26 = or1.f6rOkeW(new mx(f6rOkeW12, (tr1) cvVar.ezDzCv6, 3));
                                or1 f6rOkeW27 = or1.f6rOkeW(new b00(or1.f6rOkeW(new jy(cvVar.NrZbcH, bvVar2.ul9uLJUM, 1)), 4));
                                n2 n2Var2 = new n2(f6rOkeW22, 24);
                                ArrayList arrayList9 = new ArrayList(5);
                                ArrayList arrayList10 = new ArrayList(3);
                                arrayList9.add(bvVar2.kYyJL6z);
                                arrayList9.add(bvVar2.u7AVZt5);
                                arrayList10.add(bvVar2.nccOKIk2y);
                                arrayList10.add(bvVar2.efpUr);
                                arrayList9.add(f6rOkeW25);
                                arrayList9.add(f6rOkeW26);
                                arrayList10.add(f6rOkeW27);
                                arrayList9.add(n2Var2);
                                or1 f6rOkeW28 = or1.f6rOkeW(new g10(new ur1(arrayList9, arrayList10), 0));
                                or1 f6rOkeW29 = or1.f6rOkeW(new ju(f6rOkeW7, f6rOkeW3, 4));
                                or1 f6rOkeW30 = or1.f6rOkeW(new b00(f6rOkeW24, 7));
                                or1 f6rOkeW31 = or1.f6rOkeW(new b00(f6rOkeW9, 8));
                                or1 or1Var4 = cvVar.ezDzCv6;
                                or1 f6rOkeW32 = or1.f6rOkeW(new mx(f6rOkeW12, (tr1) or1Var4, 6));
                                or1 f6rOkeW33 = or1.f6rOkeW(new aw(bvVar2.HFMOOd6dn, 14));
                                n2 n2Var3 = new n2(f6rOkeW20, 13);
                                n2 n2Var4 = new n2(f6rOkeW22, 27);
                                v5 v5Var = new v5(14, l10Var);
                                v40 v40Var3 = new v40(or1.f6rOkeW(new fp(v5Var, v40Var, or1Var4, 7)), 3);
                                ArrayList arrayList11 = new ArrayList(9);
                                ArrayList arrayList12 = new ArrayList(3);
                                arrayList11.add(bvVar2.wG8XtF);
                                arrayList11.add(bvVar2.YjE2wtb2);
                                arrayList12.add(bvVar2.wDcZsq);
                                arrayList12.add(bvVar2.JDp16);
                                arrayList12.add(f6rOkeW29);
                                arrayList11.add(f6rOkeW30);
                                arrayList11.add(f6rOkeW31);
                                arrayList11.add(f6rOkeW32);
                                arrayList11.add(f6rOkeW33);
                                arrayList11.add(n2Var3);
                                arrayList11.add(n2Var4);
                                arrayList11.add(v40Var3);
                                or1 f6rOkeW34 = or1.f6rOkeW(new g10(new ur1(arrayList11, arrayList12), 2));
                                b00 b00Var2 = new b00(f6rOkeW22, 0);
                                ArrayList arrayList13 = new ArrayList(1);
                                ArrayList arrayList14 = new ArrayList(1);
                                arrayList14.add(bvVar2.rDKpR1);
                                arrayList13.add(b00Var2);
                                or1 f6rOkeW35 = or1.f6rOkeW(new g10(new ur1(arrayList13, arrayList14), 19));
                                n2 n2Var5 = new n2(or1.f6rOkeW(new vw(fzVar, cvVar.nxY6Wnl, 1)), 23);
                                ArrayList arrayList15 = new ArrayList(1);
                                new ArrayList(1).add(bvVar2.lfEweIeJ);
                                arrayList15.add(n2Var5);
                                int i10 = 10;
                                or1 f6rOkeW36 = or1.f6rOkeW(new mx(f6rOkeW12, (tr1) cvVar.ezDzCv6, i10));
                                ArrayList arrayList16 = new ArrayList(1);
                                ArrayList arrayList17 = new ArrayList(1);
                                arrayList17.add(bvVar2.j8bBm6Bc);
                                arrayList16.add(f6rOkeW36);
                                or1 f6rOkeW37 = or1.f6rOkeW(new g10(new ur1(arrayList16, arrayList17), 20));
                                or1 f6rOkeW38 = or1.f6rOkeW(new b00(f6rOkeW9, i10));
                                n2 n2Var6 = new n2(f6rOkeW22, 28);
                                ArrayList arrayList18 = new ArrayList(7);
                                ArrayList arrayList19 = new ArrayList(4);
                                arrayList18.add(bvVar2.Nz1TwXGk);
                                arrayList19.add(bvVar2.IexGxNR);
                                arrayList18.add(bvVar2.BeCsUfuE);
                                arrayList18.add(bvVar2.jFnKp);
                                arrayList19.add(bvVar2.HyZdy);
                                arrayList19.add(bvVar2.DeqBrqJkz);
                                arrayList19.add(bvVar2.nxY6Wnl);
                                arrayList18.add(bvVar2.vnhhF08tq);
                                arrayList18.add(bvVar2.udFZ2CUi);
                                arrayList18.add(f6rOkeW38);
                                arrayList18.add(n2Var6);
                                or1 f6rOkeW39 = or1.f6rOkeW(new g10(new ur1(arrayList18, arrayList19), 5));
                                b00 b00Var3 = new b00(or1.f6rOkeW(new n2(f6rOkeW23, 12)), 2);
                                or1 f6rOkeW40 = or1.f6rOkeW(new mx(f6rOkeW12, (tr1) cvVar.ezDzCv6, 8));
                                ArrayList arrayList20 = new ArrayList(2);
                                ArrayList arrayList21 = new ArrayList(1);
                                arrayList21.add(bvVar2.w1oFEcp8);
                                arrayList20.add(b00Var3);
                                arrayList20.add(f6rOkeW40);
                                or1 f6rOkeW41 = or1.f6rOkeW(new g10(new ur1(arrayList20, arrayList21), 9));
                                List list = Collections.EMPTY_LIST;
                                new ArrayList(1).add(bvVar2.UhKhm3qDn);
                                int i11 = 5;
                                or1 f6rOkeW42 = or1.f6rOkeW(new b00(f6rOkeW24, i11));
                                ArrayList arrayList22 = new ArrayList(1);
                                List list2 = Collections.EMPTY_LIST;
                                arrayList22.add(f6rOkeW42);
                                or1 f6rOkeW43 = or1.f6rOkeW(new mx(f6rOkeW12, (tr1) cvVar.ezDzCv6, i11));
                                n2 n2Var7 = new n2(f6rOkeW22, 26);
                                ArrayList arrayList23 = new ArrayList(2);
                                new ArrayList(1).add(bvVar2.EdgpIq);
                                arrayList23.add(f6rOkeW43);
                                arrayList23.add(n2Var7);
                                or1 f6rOkeW44 = or1.f6rOkeW(new b00(f6rOkeW24, 1));
                                ArrayList arrayList24 = new ArrayList(1);
                                List list3 = Collections.EMPTY_LIST;
                                arrayList24.add(f6rOkeW44);
                                fz fzVar4 = new fz(m1A8Hm73, 1);
                                ei6MKI ei6mki = new ei6MKI(fzVar, fzVar4, bvVar2.ADIKda, fzVar3, bvVar2.UgSSdblux, 3);
                                ArrayList arrayList25 = new ArrayList(1);
                                ArrayList arrayList26 = new ArrayList(1);
                                arrayList26.add(bvVar2.A05T2PMh);
                                arrayList25.add(bvVar2.VIhQS3);
                                yz yzVar = new yz(fzVar2, fzVar, f6rOkeW11, f6rOkeW39, bvVar2.ABtCvv, ei6mki, f6rOkeW12, new g10(new ur1(arrayList25, arrayList26), 6), f6rOkeW35, f6rOkeW21, cvVar.tbvUv);
                                h50 h50Var2 = new h50(bwRocq, 1);
                                or1 f6rOkeW45 = or1.f6rOkeW(new i60(h50Var2, cvVar.UgSSdblux));
                                or1 f6rOkeW46 = or1.f6rOkeW(new ju(f6rOkeW7, f6rOkeW3, 6));
                                List list4 = Collections.EMPTY_LIST;
                                ArrayList arrayList27 = new ArrayList(2);
                                arrayList27.add(bvVar2.Je7HgT);
                                arrayList27.add(f6rOkeW46);
                                ur1 ur1Var = new ur1(list4, arrayList27);
                                or1 or1Var5 = bvVar2.pCMOplmOO;
                                or1 f6rOkeW47 = or1.f6rOkeW(new fp(or1Var5, ur1Var, fzVar, 6));
                                or1 f6rOkeW48 = or1.f6rOkeW(new h50(bwRocq, 2));
                                or1 f6rOkeW49 = or1.f6rOkeW(new h50(bwRocq, 3));
                                a50 a50Var = bvVar2.AAWjF6fH;
                                or1 or1Var6 = cvVar.BeCsUfuE;
                                wu wuVar2 = cvVar.pCMOplmOO;
                                b10 b10Var = bvVar2.ul9uLJUM;
                                or1 or1Var7 = cvVar.UgSSdblux;
                                v40 v40Var4 = new v40(or1.f6rOkeW(new e50(or1Var5, a50Var, h50Var, h50Var2, v5Var, or1Var6, f6rOkeW34, f6rOkeW28, f6rOkeW37, fzVar, wuVar2, b10Var, f6rOkeW7, f6rOkeW45, or1Var7, f6rOkeW47, cvVar.nxY6Wnl, bvVar2.l844Z, cvVar.vnhhF08tq, f6rOkeW15, cvVar.Iae6nVod2, f6rOkeW20, f6rOkeW48, f6rOkeW49, f6rOkeW21)), 2);
                                or1 f6rOkeW50 = or1.f6rOkeW(new aw(wuVar2, 18));
                                or1 or1Var8 = cvVar.ezDzCv6;
                                or1 f6rOkeW51 = or1.f6rOkeW(new i50(f6rOkeW50, or1Var8, or1Var5, or1Var7, 0));
                                or1 or1Var9 = bvVar2.wZgCypW;
                                h3 h3Var = new h3(or1Var9, h50Var2, f6rOkeW51, v40Var4);
                                i60 i60Var = new i60(or1Var9, h50Var2);
                                or1 f6rOkeW52 = or1.f6rOkeW(new v5(13, new k50(v5Var, 0)));
                                e60 e60Var = new e60(cvVar.lfEweIeJ, b10Var, v40Var, v5Var, h3Var, i60Var, or1Var8, f6rOkeW52);
                                kj0 kj0Var = new kj0();
                                or1 f6rOkeW53 = or1.f6rOkeW(new r70(fzVar4, kj0Var, v5Var, 1));
                                or1 f6rOkeW54 = or1.f6rOkeW(new r70(fzVar4, kj0Var, v5Var, 0));
                                or1 f6rOkeW55 = or1.f6rOkeW(new h3((tr1) fzVar4, (tr1) kj0Var, (tr1) v5Var, (tr1) cvVar.yzolvGg, 10));
                                or1 f6rOkeW56 = or1.f6rOkeW(new UI_op(kj0Var, v5Var, 17));
                                pu puVar2 = cvVar.HFMOOd6dn;
                                or1 f6rOkeW57 = or1.f6rOkeW(new h3(puVar2, v5Var, e60Var, kj0Var, 9));
                                kj0.f6rOkeW(kj0Var, or1.f6rOkeW(new r50(yzVar, or1Var8, v5Var, v40Var4, e60Var, v40Var, a50Var, f6rOkeW53, f6rOkeW54, f6rOkeW55, f6rOkeW56, f6rOkeW57, new z50(puVar2, b10Var), or1Var6, wuVar2, puVar2, f6rOkeW52, f6rOkeW19, cvVar.jdqpC)));
                                or1 or1Var10 = bvVar2.nRQYckxJL;
                                or1 or1Var11 = bvVar2.NypfFTf;
                                or1 f6rOkeW58 = or1.f6rOkeW(new e60(f6rOkeW28, f6rOkeW23, or1Var10, f6rOkeW41, or1Var11, fzVar, fzVar3, f6rOkeW16));
                                or1 f6rOkeW59 = or1.f6rOkeW(new ei6MKI(cvVar.ezDzCv6, f6rOkeW51, or1.f6rOkeW(new vw(bvVar2.pCMOplmOO, fzVar)), f6rOkeW16, f6rOkeW21));
                                or1 f6rOkeW60 = or1.f6rOkeW(new UI_zx(f6rOkeW28, f6rOkeW23, or1Var10, f6rOkeW41, or1Var11, f6rOkeW37, cvVar.yzolvGg, cvVar.nxY6Wnl, cvVar.HyZdy, f6rOkeW16));
                                if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(qcVar3)).booleanValue()) {
                                    h32.YjE2wtb2.QVd7WzeM.getClass();
                                    long currentTimeMillis = System.currentTimeMillis();
                                    qf0Var = qf0Var3;
                                    ba0 ba0Var4 = qf0Var.UgSSdblux;
                                    ba0Var4.ezDzCv6(currentTimeMillis, "rendering-ad-component-creation-end");
                                    ba0Var4.ezDzCv6(currentTimeMillis, "rendering-configure-webview-start");
                                } else {
                                    qf0Var = qf0Var3;
                                }
                                y50 y50Var = (y50) bvVar2.f6rOkeW.AAWjF6fH;
                                Graphics_ucfY3hUbt.lfEweIeJ(y50Var);
                                Graphics_ucfY3hUbt.lfEweIeJ(u50Var2);
                                Graphics_ucfY3hUbt.lfEweIeJ(b80Var);
                                MLInfer_ri riVar = new MLInfer_ri(y50Var, u50Var2, b80Var, or1.whjgU(f6rOkeW57));
                                if (((yf) riVar.whjgU) != null) {
                                    ((b80) riVar.ezDzCv6).whjgU("/nativeAdCustomClick", riVar);
                                }
                                z70 z70Var = (z70) f6rOkeW58.ul9uLJUM();
                                v10 v10Var = z70Var.whjgU;
                                v70 v70Var = b80Var.f6rOkeW;
                                Objects.requireNonNull(v10Var);
                                y70 y70Var = new y70(0, v10Var);
                                f10 f10Var = z70Var.f6rOkeW;
                                b20 b20Var = z70Var.ezDzCv6;
                                g20 g20Var = z70Var.ul9uLJUM;
                                a30 a30Var = z70Var.l844Z;
                                synchronized (v70Var) {
                                    v70Var.ADIKda = f10Var;
                                    v70Var.AAWjF6fH = b20Var;
                                    v70Var.QVd7WzeM = g20Var;
                                    v70Var.ETXmI = a30Var;
                                    v70Var.yzolvGg = y70Var;
                                }
                                UI_qf0 qf0Var4 = qf0Var;
                                zm0 zm0Var3 = z70Var.UgSSdblux;
                                bn0 bn0Var4 = z70Var.HFMOOd6dn;
                                sw swVar = z70Var.pCMOplmOO;
                                synchronized (b80Var) {
                                    h71 h71Var = b80Var.LyrUgTu;
                                    if (h71Var == null) {
                                        u50Var = u50Var2;
                                        i7 = 0;
                                        qf0Var2 = qf0Var4;
                                        Ads_i8 = 1;
                                    } else {
                                        u50Var = u50Var2;
                                        i7 = 0;
                                        qf0Var2 = qf0Var4;
                                        Ads_i8 = 1;
                                        h71Var.l844Z(new Ads_z71(h71Var, i7, new UI_ktUO5n5xH(b80Var, zm0Var3, bn0Var4, swVar, false, 16)), b80Var.l844Z);
                                    }
                                }
                                final k70 k70Var = (k70) f6rOkeW59.ul9uLJUM();
                                UI_zs pCMOplmOO = u50Var.pCMOplmOO();
                                if (pCMOplmOO == null) {
                                    k70Var.getClass();
                                } else {
                                    UI_a40 a40Var = k70Var.ezDzCv6;
                                    a40Var.zPZt4ZDH(pCMOplmOO.EdgpIq());
                                    i70 i70Var = new i70(pCMOplmOO, Ads_i8);
                                    Executor executor5 = k70Var.f6rOkeW;
                                    a40Var.ojng3(i70Var, executor5);
                                    a40Var.ojng3(new i70(pCMOplmOO, i7), executor5);
                                    qx qxVar = k70Var.whjgU;
                                    a40Var.ojng3(qxVar, executor5);
                                    qxVar.ADIKda = pCMOplmOO;
                                    Graphics_xt WfEYtijf = pCMOplmOO.WfEYtijf();
                                    if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(PoseTrack_tc.AUtMIa)).booleanValue() && WfEYtijf != null) {
                                        sw swVar2 = k70Var.ul9uLJUM;
                                        WfEYtijf.ul9uLJUM("/click");
                                        c40 c40Var = WfEYtijf.rj2oTU;
                                        UI_rg rgVar = xg.f6rOkeW;
                                        WfEYtijf.ezDzCv6("/click", new PoseTrack_vg(c40Var, i7, swVar2));
                                        WfEYtijf.DeqBrqJkz(swVar2, null, null);
                                    }
                                    pCMOplmOO.f14kZkD("/trackActiveViewUnit", new yg() { // from class: j70
                                        @Override // defpackage.yg
                                        public final void f6rOkeW(Object obj, Map map) {
                                            int i12 = i7;
                                            k70 k70Var2 = k70Var;
                                            switch (i12) {
                                                case 0:
                                                    qx qxVar2 = k70Var2.whjgU;
                                                    qxVar2.yzolvGg = true;
                                                    qxVar2.whjgU();
                                                    break;
                                                default:
                                                    k70Var2.whjgU.yzolvGg = false;
                                                    break;
                                            }
                                        }
                                    });
                                    pCMOplmOO.f14kZkD("/untrackActiveViewUnit", new yg() { // from class: j70
                                        @Override // defpackage.yg
                                        public final void f6rOkeW(Object obj, Map map) {
                                            int i12 = Ads_i8;
                                            k70 k70Var2 = k70Var;
                                            switch (i12) {
                                                case 0:
                                                    qx qxVar2 = k70Var2.whjgU;
                                                    qxVar2.yzolvGg = true;
                                                    qxVar2.whjgU();
                                                    break;
                                                default:
                                                    k70Var2.whjgU.yzolvGg = false;
                                                    break;
                                            }
                                        }
                                    });
                                    pCMOplmOO.WfEYtijf().Nz1TwXGk = k70Var.l844Z;
                                }
                                d80 d80Var = (d80) f6rOkeW60.ul9uLJUM();
                                e80 e80Var = qf0Var2.l844Z;
                                UI_zs ADIKda = u50Var.ADIKda();
                                d80Var.getClass();
                                c80 c80Var = e80Var.f6rOkeW;
                                v10 v10Var2 = d80Var.whjgU;
                                Objects.requireNonNull(v10Var2);
                                y70 y70Var2 = new y70(Ads_i8, v10Var2);
                                f10 f10Var2 = d80Var.f6rOkeW;
                                b20 b20Var2 = d80Var.ezDzCv6;
                                g20 g20Var2 = d80Var.ul9uLJUM;
                                a30 a30Var2 = d80Var.l844Z;
                                b40 b40Var = d80Var.UgSSdblux;
                                synchronized (c80Var) {
                                    synchronized (c80Var) {
                                        c80Var.ADIKda = f10Var2;
                                        c80Var.AAWjF6fH = b20Var2;
                                        c80Var.QVd7WzeM = g20Var2;
                                        c80Var.ETXmI = a30Var2;
                                        c80Var.yzolvGg = y70Var2;
                                    }
                                    if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(PoseTrack_tc.f83ILs3)).booleanValue() && ADIKda != null && ADIKda.WfEYtijf() != null) {
                                        Graphics_xt WfEYtijf2 = ADIKda.WfEYtijf();
                                        sw swVar3 = d80Var.AAWjF6fH;
                                        be0 be0Var = d80Var.ADIKda;
                                        WfEYtijf2.HyZdy(swVar3, be0Var, d80Var.pCMOplmOO);
                                        WfEYtijf2.DeqBrqJkz(swVar3, be0Var, d80Var.HFMOOd6dn);
                                    }
                                    if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(qcVar3)).booleanValue()) {
                                        cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, qf0Var2.UgSSdblux, "rendering-configure-webview-end");
                                    }
                                    return (UI_o50) kj0Var.ul9uLJUM();
                                }
                                c80Var.LyrUgTu = b40Var;
                                if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(PoseTrack_tc.f83ILs3)).booleanValue()) {
                                    Graphics_xt WfEYtijf22 = ADIKda.WfEYtijf();
                                    sw swVar32 = d80Var.AAWjF6fH;
                                    be0 be0Var2 = d80Var.ADIKda;
                                    WfEYtijf22.HyZdy(swVar32, be0Var2, d80Var.pCMOplmOO);
                                    WfEYtijf22.DeqBrqJkz(swVar32, be0Var2, d80Var.HFMOOd6dn);
                                }
                                if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(qcVar3)).booleanValue()) {
                                }
                                return (UI_o50) kj0Var.ul9uLJUM();
                            }
                        };
                        s71 s71Var2 = new s71(v1apS, true, false);
                        s71Var2.kYyJL6z = new r71(s71Var2, callable2, this.whjgU);
                        s71Var2.LjzdkTaiR();
                        return s71Var2;
                    }
                    int i7 = s90.whjgU;
                    s90.HFMOOd6dn("Required field 'vast_xml' or 'html' Net_is missing");
                    ul9uLJUM = c81.AAWjF6fH;
                }
                str4 = "video";
                h2yqep5 = h2yqep10;
                h2yqep6 = whjgU4;
                jqVar = jqVar2;
                str5 = str3;
                y4Var4 = y4Var3;
                g70Var2 = g70Var;
            } else {
                str4 = "video";
                h2yqep5 = h2yqep10;
                jqVar = jqVar2;
                bn0 bn0Var4 = bn0Var2;
                str5 = str3;
                y4 y4Var8 = y4Var3;
                h2yqep6 = whjgU4;
                ul9uLJUM = g70Var.ul9uLJUM(optJSONObject2, zm0Var, bn0Var4, y4Var8, zoVar2);
                g70Var2 = g70Var;
                y4Var4 = y4Var8;
            }
            zoVar3 = zoVar2;
            hpVar4.VqSO4Lt(58, ul9uLJUM);
            int i32 = 3;
            if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.mCGmCRW)).booleanValue()) {
            }
            ba0Var2 = ba0Var;
            c81Var = PoseTrack_fr1.YjE2wtb2(new Bundle());
            Net_M1A8Hm7 m1A8Hm722 = (Net_M1A8Hm7) hpVar4.ETXmI;
            Executor executor42 = (Executor) m1A8Hm722.AAWjF6fH;
            optJSONArray = jSONObject.optJSONArray("custom_assets");
            if (optJSONArray == null) {
            }
            hpVar4.VqSO4Lt(63, vnhhF08tq);
            if (jSONObject.optBoolean("enable_omid")) {
            }
            final h2YQEP h2yqep112 = nxY6Wnl;
            hpVar4.VqSO4Lt(65, h2yqep112);
            ArrayList arrayList22 = new ArrayList();
            final h2YQEP h2yqep122 = h2yqep;
            arrayList22.add(h2yqep122);
            arrayList22.add(f6rOkeW);
            arrayList22.add(h2yqep2);
            final h2YQEP h2yqep132 = h2yqep8;
            arrayList22.add(h2yqep132);
            final h2YQEP h2yqep142 = h2yqep6;
            arrayList22.add(h2yqep142);
            final h2YQEP h2yqep152 = h2yqep5;
            arrayList22.add(h2yqep152);
            final h2YQEP h2yqep162 = h2yqep7;
            arrayList22.add(h2yqep162);
            final h2YQEP c81Var42 = c81Var2;
            arrayList22.add(c81Var42);
            arrayList22.add(vnhhF08tq);
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.pFgXR)).booleanValue()) {
            }
            arrayList22.add(h2yqep112);
            h41 O6GpiiET2 = h41.O6GpiiET(arrayList22);
            final zo zoVar62 = zoVar3;
            final h2YQEP h2yqep172 = vnhhF08tq;
            final h2YQEP h2yqep182 = h2yqep2;
            Callable callable3 = new Callable() { // from class: y60
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    List list;
                    JSONObject optJSONObject10;
                    Graphics_hp hpVar5 = Graphics_hp.this;
                    h2YQEP h2yqep19 = h2yqep122;
                    h2YQEP h2yqep20 = f6rOkeW;
                    h2YQEP h2yqep21 = h2yqep142;
                    h2YQEP h2yqep22 = h2yqep132;
                    h2YQEP h2yqep23 = h2yqep152;
                    JSONObject jSONObject2 = jSONObject;
                    h2YQEP h2yqep24 = h2yqep162;
                    h2YQEP h2yqep25 = c81Var42;
                    h2YQEP h2yqep26 = h2yqep182;
                    h2YQEP h2yqep27 = h2yqep112;
                    h2YQEP h2yqep28 = h2yqep172;
                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.IeSHm)).booleanValue()) {
                        cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, (ba0) hpVar5.yzolvGg, "rendering-native-assets-loading-end");
                    }
                    UI_u50 u50Var = (UI_u50) h2yqep19.get();
                    List list2 = (List) h2yqep20.get();
                    synchronized (u50Var) {
                        u50Var.l844Z = list2;
                    }
                    jf jfVar = (jf) h2yqep21.get();
                    synchronized (u50Var) {
                        u50Var.rj2oTU = jfVar;
                    }
                    jf jfVar2 = (jf) h2yqep22.get();
                    synchronized (u50Var) {
                        u50Var.rGxYDgGQl = jfVar2;
                    }
                    bf bfVar = (bf) h2yqep23.get();
                    synchronized (u50Var) {
                        u50Var.ezDzCv6 = bfVar;
                    }
                    JSONObject optJSONObject11 = jSONObject2.optJSONObject("mute");
                    if (optJSONObject11 == null) {
                        d41 d41Var = h41.AAWjF6fH;
                        list = l51.yzolvGg;
                    } else {
                        JSONArray optJSONArray5 = optJSONObject11.optJSONArray("reasons");
                        if (optJSONArray5 == null || optJSONArray5.length() <= 0) {
                            d41 d41Var2 = h41.AAWjF6fH;
                            list = l51.yzolvGg;
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            for (int i72 = 0; i72 < optJSONArray5.length(); i72++) {
                                Ads_ei0 UgSSdblux = Graphics_g70.UgSSdblux(optJSONArray5.optJSONObject(i72));
                                if (UgSSdblux != null) {
                                    arrayList3.add(UgSSdblux);
                                }
                            }
                            list = h41.O6GpiiET(arrayList3);
                        }
                    }
                    synchronized (u50Var) {
                        u50Var.UgSSdblux = list;
                    }
                    JSONObject optJSONObject12 = jSONObject2.optJSONObject("mute");
                    Ads_ei0 UgSSdblux2 = (optJSONObject12 == null || (optJSONObject10 = optJSONObject12.optJSONObject("default_reason")) == null) ? null : Graphics_g70.UgSSdblux(optJSONObject10);
                    synchronized (u50Var) {
                        u50Var.HFMOOd6dn = UgSSdblux2;
                    }
                    UI_zs zsVar = (UI_zs) h2yqep24.get();
                    if (zsVar != null) {
                        synchronized (u50Var) {
                            u50Var.ADIKda = zsVar;
                        }
                        View EdgpIq = zsVar.EdgpIq();
                        synchronized (u50Var) {
                            u50Var.wZgCypW = EdgpIq;
                        }
                        vt HFMOOd6dn = zsVar.HFMOOd6dn();
                        synchronized (u50Var) {
                            u50Var.whjgU = HFMOOd6dn;
                        }
                    }
                    u50Var.ul9uLJUM().putAll((Bundle) h2yqep25.get());
                    UI_zs zsVar2 = (UI_zs) h2yqep26.get();
                    if (zsVar2 != null) {
                        synchronized (u50Var) {
                            u50Var.AAWjF6fH = zsVar2;
                        }
                        View EdgpIq2 = zsVar2.EdgpIq();
                        synchronized (u50Var) {
                            u50Var.K9OlLG = EdgpIq2;
                        }
                    }
                    if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.pFgXR)).booleanValue() || jSONObject2.optInt("template_id") == 3) {
                        UI_zs zsVar3 = (UI_zs) h2yqep27.get();
                        if (zsVar3 != null) {
                            synchronized (u50Var) {
                                u50Var.QVd7WzeM = zsVar3;
                            }
                        }
                    } else {
                        synchronized (u50Var) {
                            u50Var.yzolvGg = h2yqep27;
                        }
                        pq pqVar2 = new pq();
                        synchronized (u50Var) {
                            u50Var.LyrUgTu = pqVar2;
                        }
                    }
                    for (h70 h70Var : (List) h2yqep28.get()) {
                        int Ads_i8 = h70Var.f6rOkeW;
                        String str9 = h70Var.whjgU;
                        if (Ads_i8 != 1) {
                            Ads_we weVar = h70Var.ul9uLJUM;
                            synchronized (u50Var) {
                                ZFJHZ41h zFJHZ41h = u50Var.v1apS;
                                if (weVar == null) {
                                    zFJHZ41h.remove(str9);
                                } else {
                                    zFJHZ41h.put(str9, weVar);
                                }
                            }
                        } else {
                            u50Var.wZgCypW(str9, h70Var.ezDzCv6);
                        }
                    }
                    return u50Var;
                }
            };
            final s71 s71Var3 = new s71(O6GpiiET2, false, false);
            s71Var3.kYyJL6z = new r71(s71Var3, callable3, jqVar);
            s71Var3.LjzdkTaiR();
            l51 v1apS2 = h41.v1apS(new h2YQEP[]{whjgU, s71Var3});
            final y4 y4Var72 = y4Var4;
            Callable callable22 = new Callable() { // from class: pf0
                /* JADX WARN: Removed duplicated region for block: B:42:0x0957  */
                @Override // java.util.concurrent.Callable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object call() {
                    UI_qf0 qf0Var;
                    UI_u50 u50Var;
                    final int i72;
                    UI_qf0 qf0Var2;
                    final int Ads_i8;
                    UI_qf0 qf0Var3 = UI_qf0.this;
                    s71 s71Var22 = s71Var3;
                    h2YQEP h2yqep19 = whjgU;
                    in0 in0Var2 = in0Var;
                    zm0 zm0Var2 = zm0Var;
                    JSONObject jSONObject2 = jSONObject;
                    y4 y4Var82 = y4Var72;
                    zo zoVar7 = zoVar62;
                    UI_u50 u50Var2 = (UI_u50) s71Var22.get();
                    b80 b80Var = (b80) h2yqep19.get();
                    qc qcVar3 = PoseTrack_tc.IiCqZky;
                    g5 g5Var3 = g5.l844Z;
                    if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(qcVar3)).booleanValue()) {
                        cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, qf0Var3.UgSSdblux, "rendering-webview-creation-end");
                    }
                    bv bvVar = qf0Var3.f6rOkeW;
                    Net_M1A8Hm7 m1A8Hm73 = new Net_M1A8Hm7(in0Var2, zm0Var2, (String) null);
                    l10 l10Var = new l10(3, u50Var2);
                    PoseTrack_BwRocq bwRocq = new PoseTrack_BwRocq(jSONObject2, b80Var, y4Var82, zoVar7);
                    Ads_cv cvVar = bvVar.whjgU;
                    bv bvVar2 = bvVar.ezDzCv6;
                    or1 f6rOkeW2 = or1.f6rOkeW(new aw(cvVar.Wfzx5PyIL, 12));
                    fz fzVar = new fz(m1A8Hm73, 0);
                    h50 h50Var = new h50(bwRocq, 0);
                    v40 v40Var = new v40(or1.f6rOkeW(new UI_op(fzVar, h50Var, 14)), 1);
                    or1 f6rOkeW3 = or1.f6rOkeW(new v5(12, v40Var));
                    wu wuVar = cvVar.pCMOplmOO;
                    MLInfer_p40 p40Var = Timeline_an1.pCMOplmOO;
                    or1 f6rOkeW4 = or1.f6rOkeW(new fp(wuVar, f6rOkeW3, p40Var, 1));
                    or1 f6rOkeW5 = or1.f6rOkeW(new mx(cvVar.HFMOOd6dn, f6rOkeW4, 0));
                    or1 f6rOkeW6 = or1.f6rOkeW(new ju(f6rOkeW4, f6rOkeW2, 3));
                    or1 or1Var = cvVar.ezDzCv6;
                    or1 or1Var2 = cvVar.UgSSdblux;
                    or1 f6rOkeW7 = or1.f6rOkeW(new px(f6rOkeW2, f6rOkeW5, or1Var, f6rOkeW6, or1Var2));
                    or1 f6rOkeW8 = or1.f6rOkeW(new ju(f6rOkeW7, f6rOkeW3, 5));
                    MLInfer_p40 p40Var2 = new MLInfer_p40(3);
                    fz fzVar2 = new fz(m1A8Hm73, 3);
                    or1 f6rOkeW9 = or1.f6rOkeW(new v00(bvVar2.pCMOplmOO, fzVar, p40Var2, fzVar2, or1Var2, cvVar.yzolvGg, cvVar.NypfFTf));
                    or1 f6rOkeW10 = or1.f6rOkeW(new b00(f6rOkeW9, 9));
                    int UI_i9 = ur1.ezDzCv6;
                    ArrayList arrayList3 = new ArrayList(1);
                    ArrayList arrayList4 = new ArrayList(3);
                    arrayList4.add(bvVar2.VqSO4Lt);
                    arrayList4.add(bvVar2.qLct9R1Ik);
                    arrayList4.add(f6rOkeW8);
                    arrayList3.add(f6rOkeW10);
                    or1 f6rOkeW11 = or1.f6rOkeW(new g10(new ur1(arrayList3, arrayList4), 3));
                    or1 f6rOkeW12 = or1.f6rOkeW(EffectDef_r20.QVd7WzeM);
                    or1 or1Var3 = cvVar.ezDzCv6;
                    or1 f6rOkeW13 = or1.f6rOkeW(new mx(f6rOkeW12, (tr1) or1Var3, 4));
                    fz fzVar3 = new fz(m1A8Hm73, 2);
                    pu puVar = cvVar.HFMOOd6dn;
                    or1 f6rOkeW14 = or1.f6rOkeW(new aw(puVar, 24));
                    or1 f6rOkeW15 = or1.f6rOkeW(EffectDef_rFNUJbAal.ADIKda);
                    or1 f6rOkeW16 = or1.f6rOkeW(new tw(puVar, cvVar.lfEweIeJ, f6rOkeW14, f6rOkeW15, cvVar.vw9q9qHLp, cvVar.ul9uLJUM));
                    or1 f6rOkeW17 = or1.f6rOkeW(new tw(cvVar.nxY6Wnl, cvVar.DeqBrqJkz, fzVar, fzVar3, f6rOkeW16, bvVar2.l844Z));
                    MLInfer_p40 p40Var3 = new MLInfer_p40(5);
                    or1 f6rOkeW18 = or1.f6rOkeW(new mx(f6rOkeW12, (tr1) or1Var3, 9));
                    or1 f6rOkeW19 = or1.f6rOkeW(EffectDef_b22.qLct9R1Ik);
                    v40 v40Var2 = new v40(f6rOkeW19, 4);
                    ArrayList arrayList5 = new ArrayList(2);
                    ArrayList arrayList6 = new ArrayList(1);
                    arrayList6.add(bvVar2.LjzdkTaiR);
                    arrayList5.add(f6rOkeW18);
                    arrayList5.add(v40Var2);
                    or1 f6rOkeW20 = or1.f6rOkeW(new fp(new ur1(arrayList5, arrayList6), fzVar, fzVar2, 5));
                    or1 f6rOkeW21 = or1.f6rOkeW(new v5(9, fzVar2));
                    or1 f6rOkeW22 = or1.f6rOkeW(new UI_ix(cvVar.HFMOOd6dn, cvVar.ezDzCv6, cvVar.ul9uLJUM, fzVar2, fzVar, bvVar2.yzolvGg, f6rOkeW17, p40Var3, p40Var2, cvVar.BeCsUfuE, bvVar2.LyrUgTu, bvVar2.l844Z, bvVar2.v1apS, f6rOkeW20, f6rOkeW21, bvVar2.QVd7WzeM));
                    n2 n2Var = new n2(f6rOkeW22, 25);
                    b00 b00Var = new b00(or1.f6rOkeW(new vw(fzVar, cvVar.QsFrG, 0)), 13);
                    ArrayList arrayList7 = new ArrayList(4);
                    ArrayList arrayList8 = new ArrayList(2);
                    arrayList7.add(bvVar2.rj2oTU);
                    arrayList8.add(bvVar2.rGxYDgGQl);
                    arrayList8.add(bvVar2.O6GpiiET);
                    arrayList7.add(f6rOkeW13);
                    arrayList7.add(n2Var);
                    arrayList7.add(b00Var);
                    or1 f6rOkeW23 = or1.f6rOkeW(new g10(new ur1(arrayList7, arrayList8), 4));
                    or1 f6rOkeW24 = or1.f6rOkeW(new v00(cvVar.HFMOOd6dn, cvVar.ZcicS, cvVar.yzolvGg, fzVar2, fzVar, cvVar.HyZdy, p40Var));
                    or1 f6rOkeW25 = or1.f6rOkeW(new b00(f6rOkeW24, 6));
                    or1 f6rOkeW26 = or1.f6rOkeW(new mx(f6rOkeW12, (tr1) cvVar.ezDzCv6, 3));
                    or1 f6rOkeW27 = or1.f6rOkeW(new b00(or1.f6rOkeW(new jy(cvVar.NrZbcH, bvVar2.ul9uLJUM, 1)), 4));
                    n2 n2Var2 = new n2(f6rOkeW22, 24);
                    ArrayList arrayList9 = new ArrayList(5);
                    ArrayList arrayList10 = new ArrayList(3);
                    arrayList9.add(bvVar2.kYyJL6z);
                    arrayList9.add(bvVar2.u7AVZt5);
                    arrayList10.add(bvVar2.nccOKIk2y);
                    arrayList10.add(bvVar2.efpUr);
                    arrayList9.add(f6rOkeW25);
                    arrayList9.add(f6rOkeW26);
                    arrayList10.add(f6rOkeW27);
                    arrayList9.add(n2Var2);
                    or1 f6rOkeW28 = or1.f6rOkeW(new g10(new ur1(arrayList9, arrayList10), 0));
                    or1 f6rOkeW29 = or1.f6rOkeW(new ju(f6rOkeW7, f6rOkeW3, 4));
                    or1 f6rOkeW30 = or1.f6rOkeW(new b00(f6rOkeW24, 7));
                    or1 f6rOkeW31 = or1.f6rOkeW(new b00(f6rOkeW9, 8));
                    or1 or1Var4 = cvVar.ezDzCv6;
                    or1 f6rOkeW32 = or1.f6rOkeW(new mx(f6rOkeW12, (tr1) or1Var4, 6));
                    or1 f6rOkeW33 = or1.f6rOkeW(new aw(bvVar2.HFMOOd6dn, 14));
                    n2 n2Var3 = new n2(f6rOkeW20, 13);
                    n2 n2Var4 = new n2(f6rOkeW22, 27);
                    v5 v5Var = new v5(14, l10Var);
                    v40 v40Var3 = new v40(or1.f6rOkeW(new fp(v5Var, v40Var, or1Var4, 7)), 3);
                    ArrayList arrayList11 = new ArrayList(9);
                    ArrayList arrayList12 = new ArrayList(3);
                    arrayList11.add(bvVar2.wG8XtF);
                    arrayList11.add(bvVar2.YjE2wtb2);
                    arrayList12.add(bvVar2.wDcZsq);
                    arrayList12.add(bvVar2.JDp16);
                    arrayList12.add(f6rOkeW29);
                    arrayList11.add(f6rOkeW30);
                    arrayList11.add(f6rOkeW31);
                    arrayList11.add(f6rOkeW32);
                    arrayList11.add(f6rOkeW33);
                    arrayList11.add(n2Var3);
                    arrayList11.add(n2Var4);
                    arrayList11.add(v40Var3);
                    or1 f6rOkeW34 = or1.f6rOkeW(new g10(new ur1(arrayList11, arrayList12), 2));
                    b00 b00Var2 = new b00(f6rOkeW22, 0);
                    ArrayList arrayList13 = new ArrayList(1);
                    ArrayList arrayList14 = new ArrayList(1);
                    arrayList14.add(bvVar2.rDKpR1);
                    arrayList13.add(b00Var2);
                    or1 f6rOkeW35 = or1.f6rOkeW(new g10(new ur1(arrayList13, arrayList14), 19));
                    n2 n2Var5 = new n2(or1.f6rOkeW(new vw(fzVar, cvVar.nxY6Wnl, 1)), 23);
                    ArrayList arrayList15 = new ArrayList(1);
                    new ArrayList(1).add(bvVar2.lfEweIeJ);
                    arrayList15.add(n2Var5);
                    int i10 = 10;
                    or1 f6rOkeW36 = or1.f6rOkeW(new mx(f6rOkeW12, (tr1) cvVar.ezDzCv6, i10));
                    ArrayList arrayList16 = new ArrayList(1);
                    ArrayList arrayList17 = new ArrayList(1);
                    arrayList17.add(bvVar2.j8bBm6Bc);
                    arrayList16.add(f6rOkeW36);
                    or1 f6rOkeW37 = or1.f6rOkeW(new g10(new ur1(arrayList16, arrayList17), 20));
                    or1 f6rOkeW38 = or1.f6rOkeW(new b00(f6rOkeW9, i10));
                    n2 n2Var6 = new n2(f6rOkeW22, 28);
                    ArrayList arrayList18 = new ArrayList(7);
                    ArrayList arrayList19 = new ArrayList(4);
                    arrayList18.add(bvVar2.Nz1TwXGk);
                    arrayList19.add(bvVar2.IexGxNR);
                    arrayList18.add(bvVar2.BeCsUfuE);
                    arrayList18.add(bvVar2.jFnKp);
                    arrayList19.add(bvVar2.HyZdy);
                    arrayList19.add(bvVar2.DeqBrqJkz);
                    arrayList19.add(bvVar2.nxY6Wnl);
                    arrayList18.add(bvVar2.vnhhF08tq);
                    arrayList18.add(bvVar2.udFZ2CUi);
                    arrayList18.add(f6rOkeW38);
                    arrayList18.add(n2Var6);
                    or1 f6rOkeW39 = or1.f6rOkeW(new g10(new ur1(arrayList18, arrayList19), 5));
                    b00 b00Var3 = new b00(or1.f6rOkeW(new n2(f6rOkeW23, 12)), 2);
                    or1 f6rOkeW40 = or1.f6rOkeW(new mx(f6rOkeW12, (tr1) cvVar.ezDzCv6, 8));
                    ArrayList arrayList20 = new ArrayList(2);
                    ArrayList arrayList21 = new ArrayList(1);
                    arrayList21.add(bvVar2.w1oFEcp8);
                    arrayList20.add(b00Var3);
                    arrayList20.add(f6rOkeW40);
                    or1 f6rOkeW41 = or1.f6rOkeW(new g10(new ur1(arrayList20, arrayList21), 9));
                    List list = Collections.EMPTY_LIST;
                    new ArrayList(1).add(bvVar2.UhKhm3qDn);
                    int i11 = 5;
                    or1 f6rOkeW42 = or1.f6rOkeW(new b00(f6rOkeW24, i11));
                    ArrayList arrayList222 = new ArrayList(1);
                    List list2 = Collections.EMPTY_LIST;
                    arrayList222.add(f6rOkeW42);
                    or1 f6rOkeW43 = or1.f6rOkeW(new mx(f6rOkeW12, (tr1) cvVar.ezDzCv6, i11));
                    n2 n2Var7 = new n2(f6rOkeW22, 26);
                    ArrayList arrayList23 = new ArrayList(2);
                    new ArrayList(1).add(bvVar2.EdgpIq);
                    arrayList23.add(f6rOkeW43);
                    arrayList23.add(n2Var7);
                    or1 f6rOkeW44 = or1.f6rOkeW(new b00(f6rOkeW24, 1));
                    ArrayList arrayList24 = new ArrayList(1);
                    List list3 = Collections.EMPTY_LIST;
                    arrayList24.add(f6rOkeW44);
                    fz fzVar4 = new fz(m1A8Hm73, 1);
                    ei6MKI ei6mki = new ei6MKI(fzVar, fzVar4, bvVar2.ADIKda, fzVar3, bvVar2.UgSSdblux, 3);
                    ArrayList arrayList25 = new ArrayList(1);
                    ArrayList arrayList26 = new ArrayList(1);
                    arrayList26.add(bvVar2.A05T2PMh);
                    arrayList25.add(bvVar2.VIhQS3);
                    yz yzVar = new yz(fzVar2, fzVar, f6rOkeW11, f6rOkeW39, bvVar2.ABtCvv, ei6mki, f6rOkeW12, new g10(new ur1(arrayList25, arrayList26), 6), f6rOkeW35, f6rOkeW21, cvVar.tbvUv);
                    h50 h50Var2 = new h50(bwRocq, 1);
                    or1 f6rOkeW45 = or1.f6rOkeW(new i60(h50Var2, cvVar.UgSSdblux));
                    or1 f6rOkeW46 = or1.f6rOkeW(new ju(f6rOkeW7, f6rOkeW3, 6));
                    List list4 = Collections.EMPTY_LIST;
                    ArrayList arrayList27 = new ArrayList(2);
                    arrayList27.add(bvVar2.Je7HgT);
                    arrayList27.add(f6rOkeW46);
                    ur1 ur1Var = new ur1(list4, arrayList27);
                    or1 or1Var5 = bvVar2.pCMOplmOO;
                    or1 f6rOkeW47 = or1.f6rOkeW(new fp(or1Var5, ur1Var, fzVar, 6));
                    or1 f6rOkeW48 = or1.f6rOkeW(new h50(bwRocq, 2));
                    or1 f6rOkeW49 = or1.f6rOkeW(new h50(bwRocq, 3));
                    a50 a50Var = bvVar2.AAWjF6fH;
                    or1 or1Var6 = cvVar.BeCsUfuE;
                    wu wuVar2 = cvVar.pCMOplmOO;
                    b10 b10Var = bvVar2.ul9uLJUM;
                    or1 or1Var7 = cvVar.UgSSdblux;
                    v40 v40Var4 = new v40(or1.f6rOkeW(new e50(or1Var5, a50Var, h50Var, h50Var2, v5Var, or1Var6, f6rOkeW34, f6rOkeW28, f6rOkeW37, fzVar, wuVar2, b10Var, f6rOkeW7, f6rOkeW45, or1Var7, f6rOkeW47, cvVar.nxY6Wnl, bvVar2.l844Z, cvVar.vnhhF08tq, f6rOkeW15, cvVar.Iae6nVod2, f6rOkeW20, f6rOkeW48, f6rOkeW49, f6rOkeW21)), 2);
                    or1 f6rOkeW50 = or1.f6rOkeW(new aw(wuVar2, 18));
                    or1 or1Var8 = cvVar.ezDzCv6;
                    or1 f6rOkeW51 = or1.f6rOkeW(new i50(f6rOkeW50, or1Var8, or1Var5, or1Var7, 0));
                    or1 or1Var9 = bvVar2.wZgCypW;
                    h3 h3Var = new h3(or1Var9, h50Var2, f6rOkeW51, v40Var4);
                    i60 i60Var = new i60(or1Var9, h50Var2);
                    or1 f6rOkeW52 = or1.f6rOkeW(new v5(13, new k50(v5Var, 0)));
                    e60 e60Var = new e60(cvVar.lfEweIeJ, b10Var, v40Var, v5Var, h3Var, i60Var, or1Var8, f6rOkeW52);
                    kj0 kj0Var = new kj0();
                    or1 f6rOkeW53 = or1.f6rOkeW(new r70(fzVar4, kj0Var, v5Var, 1));
                    or1 f6rOkeW54 = or1.f6rOkeW(new r70(fzVar4, kj0Var, v5Var, 0));
                    or1 f6rOkeW55 = or1.f6rOkeW(new h3((tr1) fzVar4, (tr1) kj0Var, (tr1) v5Var, (tr1) cvVar.yzolvGg, 10));
                    or1 f6rOkeW56 = or1.f6rOkeW(new UI_op(kj0Var, v5Var, 17));
                    pu puVar2 = cvVar.HFMOOd6dn;
                    or1 f6rOkeW57 = or1.f6rOkeW(new h3(puVar2, v5Var, e60Var, kj0Var, 9));
                    kj0.f6rOkeW(kj0Var, or1.f6rOkeW(new r50(yzVar, or1Var8, v5Var, v40Var4, e60Var, v40Var, a50Var, f6rOkeW53, f6rOkeW54, f6rOkeW55, f6rOkeW56, f6rOkeW57, new z50(puVar2, b10Var), or1Var6, wuVar2, puVar2, f6rOkeW52, f6rOkeW19, cvVar.jdqpC)));
                    or1 or1Var10 = bvVar2.nRQYckxJL;
                    or1 or1Var11 = bvVar2.NypfFTf;
                    or1 f6rOkeW58 = or1.f6rOkeW(new e60(f6rOkeW28, f6rOkeW23, or1Var10, f6rOkeW41, or1Var11, fzVar, fzVar3, f6rOkeW16));
                    or1 f6rOkeW59 = or1.f6rOkeW(new ei6MKI(cvVar.ezDzCv6, f6rOkeW51, or1.f6rOkeW(new vw(bvVar2.pCMOplmOO, fzVar)), f6rOkeW16, f6rOkeW21));
                    or1 f6rOkeW60 = or1.f6rOkeW(new UI_zx(f6rOkeW28, f6rOkeW23, or1Var10, f6rOkeW41, or1Var11, f6rOkeW37, cvVar.yzolvGg, cvVar.nxY6Wnl, cvVar.HyZdy, f6rOkeW16));
                    if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(qcVar3)).booleanValue()) {
                        h32.YjE2wtb2.QVd7WzeM.getClass();
                        long currentTimeMillis = System.currentTimeMillis();
                        qf0Var = qf0Var3;
                        ba0 ba0Var4 = qf0Var.UgSSdblux;
                        ba0Var4.ezDzCv6(currentTimeMillis, "rendering-ad-component-creation-end");
                        ba0Var4.ezDzCv6(currentTimeMillis, "rendering-configure-webview-start");
                    } else {
                        qf0Var = qf0Var3;
                    }
                    y50 y50Var = (y50) bvVar2.f6rOkeW.AAWjF6fH;
                    Graphics_ucfY3hUbt.lfEweIeJ(y50Var);
                    Graphics_ucfY3hUbt.lfEweIeJ(u50Var2);
                    Graphics_ucfY3hUbt.lfEweIeJ(b80Var);
                    MLInfer_ri riVar = new MLInfer_ri(y50Var, u50Var2, b80Var, or1.whjgU(f6rOkeW57));
                    if (((yf) riVar.whjgU) != null) {
                        ((b80) riVar.ezDzCv6).whjgU("/nativeAdCustomClick", riVar);
                    }
                    z70 z70Var = (z70) f6rOkeW58.ul9uLJUM();
                    v10 v10Var = z70Var.whjgU;
                    v70 v70Var = b80Var.f6rOkeW;
                    Objects.requireNonNull(v10Var);
                    y70 y70Var = new y70(0, v10Var);
                    f10 f10Var = z70Var.f6rOkeW;
                    b20 b20Var = z70Var.ezDzCv6;
                    g20 g20Var = z70Var.ul9uLJUM;
                    a30 a30Var = z70Var.l844Z;
                    synchronized (v70Var) {
                        v70Var.ADIKda = f10Var;
                        v70Var.AAWjF6fH = b20Var;
                        v70Var.QVd7WzeM = g20Var;
                        v70Var.ETXmI = a30Var;
                        v70Var.yzolvGg = y70Var;
                    }
                    UI_qf0 qf0Var4 = qf0Var;
                    zm0 zm0Var3 = z70Var.UgSSdblux;
                    bn0 bn0Var42 = z70Var.HFMOOd6dn;
                    sw swVar = z70Var.pCMOplmOO;
                    synchronized (b80Var) {
                        h71 h71Var = b80Var.LyrUgTu;
                        if (h71Var == null) {
                            u50Var = u50Var2;
                            i72 = 0;
                            qf0Var2 = qf0Var4;
                            Ads_i8 = 1;
                        } else {
                            u50Var = u50Var2;
                            i72 = 0;
                            qf0Var2 = qf0Var4;
                            Ads_i8 = 1;
                            h71Var.l844Z(new Ads_z71(h71Var, i72, new UI_ktUO5n5xH(b80Var, zm0Var3, bn0Var42, swVar, false, 16)), b80Var.l844Z);
                        }
                    }
                    final k70 k70Var = (k70) f6rOkeW59.ul9uLJUM();
                    UI_zs pCMOplmOO = u50Var.pCMOplmOO();
                    if (pCMOplmOO == null) {
                        k70Var.getClass();
                    } else {
                        UI_a40 a40Var = k70Var.ezDzCv6;
                        a40Var.zPZt4ZDH(pCMOplmOO.EdgpIq());
                        i70 i70Var = new i70(pCMOplmOO, Ads_i8);
                        Executor executor5 = k70Var.f6rOkeW;
                        a40Var.ojng3(i70Var, executor5);
                        a40Var.ojng3(new i70(pCMOplmOO, i72), executor5);
                        qx qxVar = k70Var.whjgU;
                        a40Var.ojng3(qxVar, executor5);
                        qxVar.ADIKda = pCMOplmOO;
                        Graphics_xt WfEYtijf = pCMOplmOO.WfEYtijf();
                        if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(PoseTrack_tc.AUtMIa)).booleanValue() && WfEYtijf != null) {
                            sw swVar2 = k70Var.ul9uLJUM;
                            WfEYtijf.ul9uLJUM("/click");
                            c40 c40Var = WfEYtijf.rj2oTU;
                            UI_rg rgVar = xg.f6rOkeW;
                            WfEYtijf.ezDzCv6("/click", new PoseTrack_vg(c40Var, i72, swVar2));
                            WfEYtijf.DeqBrqJkz(swVar2, null, null);
                        }
                        pCMOplmOO.f14kZkD("/trackActiveViewUnit", new yg() { // from class: j70
                            @Override // defpackage.yg
                            public final void f6rOkeW(Object obj, Map map) {
                                int i12 = i72;
                                k70 k70Var2 = k70Var;
                                switch (i12) {
                                    case 0:
                                        qx qxVar2 = k70Var2.whjgU;
                                        qxVar2.yzolvGg = true;
                                        qxVar2.whjgU();
                                        break;
                                    default:
                                        k70Var2.whjgU.yzolvGg = false;
                                        break;
                                }
                            }
                        });
                        pCMOplmOO.f14kZkD("/untrackActiveViewUnit", new yg() { // from class: j70
                            @Override // defpackage.yg
                            public final void f6rOkeW(Object obj, Map map) {
                                int i12 = Ads_i8;
                                k70 k70Var2 = k70Var;
                                switch (i12) {
                                    case 0:
                                        qx qxVar2 = k70Var2.whjgU;
                                        qxVar2.yzolvGg = true;
                                        qxVar2.whjgU();
                                        break;
                                    default:
                                        k70Var2.whjgU.yzolvGg = false;
                                        break;
                                }
                            }
                        });
                        pCMOplmOO.WfEYtijf().Nz1TwXGk = k70Var.l844Z;
                    }
                    d80 d80Var = (d80) f6rOkeW60.ul9uLJUM();
                    e80 e80Var = qf0Var2.l844Z;
                    UI_zs ADIKda = u50Var.ADIKda();
                    d80Var.getClass();
                    c80 c80Var = e80Var.f6rOkeW;
                    v10 v10Var2 = d80Var.whjgU;
                    Objects.requireNonNull(v10Var2);
                    y70 y70Var2 = new y70(Ads_i8, v10Var2);
                    f10 f10Var2 = d80Var.f6rOkeW;
                    b20 b20Var2 = d80Var.ezDzCv6;
                    g20 g20Var2 = d80Var.ul9uLJUM;
                    a30 a30Var2 = d80Var.l844Z;
                    b40 b40Var = d80Var.UgSSdblux;
                    synchronized (c80Var) {
                        synchronized (c80Var) {
                            c80Var.ADIKda = f10Var2;
                            c80Var.AAWjF6fH = b20Var2;
                            c80Var.QVd7WzeM = g20Var2;
                            c80Var.ETXmI = a30Var2;
                            c80Var.yzolvGg = y70Var2;
                        }
                        if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(PoseTrack_tc.f83ILs3)).booleanValue() && ADIKda != null && ADIKda.WfEYtijf() != null) {
                            Graphics_xt WfEYtijf22 = ADIKda.WfEYtijf();
                            sw swVar32 = d80Var.AAWjF6fH;
                            be0 be0Var2 = d80Var.ADIKda;
                            WfEYtijf22.HyZdy(swVar32, be0Var2, d80Var.pCMOplmOO);
                            WfEYtijf22.DeqBrqJkz(swVar32, be0Var2, d80Var.HFMOOd6dn);
                        }
                        if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(qcVar3)).booleanValue()) {
                            cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, qf0Var2.UgSSdblux, "rendering-configure-webview-end");
                        }
                        return (UI_o50) kj0Var.ul9uLJUM();
                    }
                    c80Var.LyrUgTu = b40Var;
                    if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(PoseTrack_tc.f83ILs3)).booleanValue()) {
                        Graphics_xt WfEYtijf222 = ADIKda.WfEYtijf();
                        sw swVar322 = d80Var.AAWjF6fH;
                        be0 be0Var22 = d80Var.ADIKda;
                        WfEYtijf222.HyZdy(swVar322, be0Var22, d80Var.pCMOplmOO);
                        WfEYtijf222.DeqBrqJkz(swVar322, be0Var22, d80Var.HFMOOd6dn);
                    }
                    if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(qcVar3)).booleanValue()) {
                    }
                    return (UI_o50) kj0Var.ul9uLJUM();
                }
            };
            s71 s71Var22 = new s71(v1apS2, true, false);
            s71Var22.kYyJL6z = new r71(s71Var22, callable22, this.whjgU);
            s71Var22.LjzdkTaiR();
            return s71Var22;
        }
        h2yqep4 = c81.AAWjF6fH;
        h2yqep = whjgU2;
        hpVar = hpVar3;
        ba0Var = ba0Var3;
        str = "images";
        y4Var2 = y4Var5;
        zoVar2 = zoVar;
        g70Var = g70Var3;
        str2 = "html";
        h2yqep2 = h2yqep4;
        executor = executor2;
        bn0Var = bn0Var3;
        final Graphics_hp hpVar42 = hpVar;
        hpVar42.VqSO4Lt(50, h2yqep2);
        h2YQEP whjgU32 = g70Var.whjgU(jSONObject.optJSONObject("secondary_image"), yeVar.AAWjF6fH, 51);
        hpVar42.VqSO4Lt(52, whjgU32);
        h2YQEP whjgU42 = g70Var.whjgU(jSONObject.optJSONObject("app_icon"), yeVar.AAWjF6fH, 53);
        hpVar42.VqSO4Lt(54, whjgU42);
        optJSONObject = jSONObject.optJSONObject("attribution");
        if (optJSONObject != null) {
        }
        h2YQEP h2yqep102 = l844Z;
        hpVar42.VqSO4Lt(56, h2yqep102);
        String[] strArr2 = {"html_containers", "instream"};
        lfEweIeJ = EffectShapeDefinitions.lfEweIeJ(jSONObject, strArr2);
        if (lfEweIeJ != null) {
        }
        if (optJSONObject2 != null) {
        }
        zoVar3 = zoVar2;
        hpVar42.VqSO4Lt(58, ul9uLJUM);
        int i322 = 3;
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.mCGmCRW)).booleanValue()) {
        }
        ba0Var2 = ba0Var;
        c81Var = PoseTrack_fr1.YjE2wtb2(new Bundle());
        Net_M1A8Hm7 m1A8Hm7222 = (Net_M1A8Hm7) hpVar42.ETXmI;
        Executor executor422 = (Executor) m1A8Hm7222.AAWjF6fH;
        optJSONArray = jSONObject.optJSONArray("custom_assets");
        if (optJSONArray == null) {
        }
        hpVar42.VqSO4Lt(63, vnhhF08tq);
        if (jSONObject.optBoolean("enable_omid")) {
        }
        final h2YQEP h2yqep1122 = nxY6Wnl;
        hpVar42.VqSO4Lt(65, h2yqep1122);
        ArrayList arrayList222 = new ArrayList();
        final h2YQEP h2yqep1222 = h2yqep;
        arrayList222.add(h2yqep1222);
        arrayList222.add(f6rOkeW);
        arrayList222.add(h2yqep2);
        final h2YQEP h2yqep1322 = h2yqep8;
        arrayList222.add(h2yqep1322);
        final h2YQEP h2yqep1422 = h2yqep6;
        arrayList222.add(h2yqep1422);
        final h2YQEP h2yqep1522 = h2yqep5;
        arrayList222.add(h2yqep1522);
        final h2YQEP h2yqep1622 = h2yqep7;
        arrayList222.add(h2yqep1622);
        final h2YQEP c81Var422 = c81Var2;
        arrayList222.add(c81Var422);
        arrayList222.add(vnhhF08tq);
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.pFgXR)).booleanValue()) {
        }
        arrayList222.add(h2yqep1122);
        h41 O6GpiiET22 = h41.O6GpiiET(arrayList222);
        final zo zoVar622 = zoVar3;
        final h2YQEP h2yqep1722 = vnhhF08tq;
        final h2YQEP h2yqep1822 = h2yqep2;
        Callable callable32 = new Callable() { // from class: y60
            @Override // java.util.concurrent.Callable
            public final Object call() {
                List list;
                JSONObject optJSONObject10;
                Graphics_hp hpVar5 = Graphics_hp.this;
                h2YQEP h2yqep19 = h2yqep1222;
                h2YQEP h2yqep20 = f6rOkeW;
                h2YQEP h2yqep21 = h2yqep1422;
                h2YQEP h2yqep22 = h2yqep1322;
                h2YQEP h2yqep23 = h2yqep1522;
                JSONObject jSONObject2 = jSONObject;
                h2YQEP h2yqep24 = h2yqep1622;
                h2YQEP h2yqep25 = c81Var422;
                h2YQEP h2yqep26 = h2yqep1822;
                h2YQEP h2yqep27 = h2yqep1122;
                h2YQEP h2yqep28 = h2yqep1722;
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.IeSHm)).booleanValue()) {
                    cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, (ba0) hpVar5.yzolvGg, "rendering-native-assets-loading-end");
                }
                UI_u50 u50Var = (UI_u50) h2yqep19.get();
                List list2 = (List) h2yqep20.get();
                synchronized (u50Var) {
                    u50Var.l844Z = list2;
                }
                jf jfVar = (jf) h2yqep21.get();
                synchronized (u50Var) {
                    u50Var.rj2oTU = jfVar;
                }
                jf jfVar2 = (jf) h2yqep22.get();
                synchronized (u50Var) {
                    u50Var.rGxYDgGQl = jfVar2;
                }
                bf bfVar = (bf) h2yqep23.get();
                synchronized (u50Var) {
                    u50Var.ezDzCv6 = bfVar;
                }
                JSONObject optJSONObject11 = jSONObject2.optJSONObject("mute");
                if (optJSONObject11 == null) {
                    d41 d41Var = h41.AAWjF6fH;
                    list = l51.yzolvGg;
                } else {
                    JSONArray optJSONArray5 = optJSONObject11.optJSONArray("reasons");
                    if (optJSONArray5 == null || optJSONArray5.length() <= 0) {
                        d41 d41Var2 = h41.AAWjF6fH;
                        list = l51.yzolvGg;
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        for (int i72 = 0; i72 < optJSONArray5.length(); i72++) {
                            Ads_ei0 UgSSdblux = Graphics_g70.UgSSdblux(optJSONArray5.optJSONObject(i72));
                            if (UgSSdblux != null) {
                                arrayList3.add(UgSSdblux);
                            }
                        }
                        list = h41.O6GpiiET(arrayList3);
                    }
                }
                synchronized (u50Var) {
                    u50Var.UgSSdblux = list;
                }
                JSONObject optJSONObject12 = jSONObject2.optJSONObject("mute");
                Ads_ei0 UgSSdblux2 = (optJSONObject12 == null || (optJSONObject10 = optJSONObject12.optJSONObject("default_reason")) == null) ? null : Graphics_g70.UgSSdblux(optJSONObject10);
                synchronized (u50Var) {
                    u50Var.HFMOOd6dn = UgSSdblux2;
                }
                UI_zs zsVar = (UI_zs) h2yqep24.get();
                if (zsVar != null) {
                    synchronized (u50Var) {
                        u50Var.ADIKda = zsVar;
                    }
                    View EdgpIq = zsVar.EdgpIq();
                    synchronized (u50Var) {
                        u50Var.wZgCypW = EdgpIq;
                    }
                    vt HFMOOd6dn = zsVar.HFMOOd6dn();
                    synchronized (u50Var) {
                        u50Var.whjgU = HFMOOd6dn;
                    }
                }
                u50Var.ul9uLJUM().putAll((Bundle) h2yqep25.get());
                UI_zs zsVar2 = (UI_zs) h2yqep26.get();
                if (zsVar2 != null) {
                    synchronized (u50Var) {
                        u50Var.AAWjF6fH = zsVar2;
                    }
                    View EdgpIq2 = zsVar2.EdgpIq();
                    synchronized (u50Var) {
                        u50Var.K9OlLG = EdgpIq2;
                    }
                }
                if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.pFgXR)).booleanValue() || jSONObject2.optInt("template_id") == 3) {
                    UI_zs zsVar3 = (UI_zs) h2yqep27.get();
                    if (zsVar3 != null) {
                        synchronized (u50Var) {
                            u50Var.QVd7WzeM = zsVar3;
                        }
                    }
                } else {
                    synchronized (u50Var) {
                        u50Var.yzolvGg = h2yqep27;
                    }
                    pq pqVar2 = new pq();
                    synchronized (u50Var) {
                        u50Var.LyrUgTu = pqVar2;
                    }
                }
                for (h70 h70Var : (List) h2yqep28.get()) {
                    int Ads_i8 = h70Var.f6rOkeW;
                    String str9 = h70Var.whjgU;
                    if (Ads_i8 != 1) {
                        Ads_we weVar = h70Var.ul9uLJUM;
                        synchronized (u50Var) {
                            ZFJHZ41h zFJHZ41h = u50Var.v1apS;
                            if (weVar == null) {
                                zFJHZ41h.remove(str9);
                            } else {
                                zFJHZ41h.put(str9, weVar);
                            }
                        }
                    } else {
                        u50Var.wZgCypW(str9, h70Var.ezDzCv6);
                    }
                }
                return u50Var;
            }
        };
        final s71 s71Var32 = new s71(O6GpiiET22, false, false);
        s71Var32.kYyJL6z = new r71(s71Var32, callable32, jqVar);
        s71Var32.LjzdkTaiR();
        l51 v1apS22 = h41.v1apS(new h2YQEP[]{whjgU, s71Var32});
        final y4 y4Var722 = y4Var4;
        Callable callable222 = new Callable() { // from class: pf0
            /* JADX WARN: Removed duplicated region for block: B:42:0x0957  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object call() {
                UI_qf0 qf0Var;
                UI_u50 u50Var;
                final int i72;
                UI_qf0 qf0Var2;
                final int Ads_i8;
                UI_qf0 qf0Var3 = UI_qf0.this;
                s71 s71Var222 = s71Var32;
                h2YQEP h2yqep19 = whjgU;
                in0 in0Var2 = in0Var;
                zm0 zm0Var2 = zm0Var;
                JSONObject jSONObject2 = jSONObject;
                y4 y4Var82 = y4Var722;
                zo zoVar7 = zoVar622;
                UI_u50 u50Var2 = (UI_u50) s71Var222.get();
                b80 b80Var = (b80) h2yqep19.get();
                qc qcVar3 = PoseTrack_tc.IiCqZky;
                g5 g5Var3 = g5.l844Z;
                if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(qcVar3)).booleanValue()) {
                    cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, qf0Var3.UgSSdblux, "rendering-webview-creation-end");
                }
                bv bvVar = qf0Var3.f6rOkeW;
                Net_M1A8Hm7 m1A8Hm73 = new Net_M1A8Hm7(in0Var2, zm0Var2, (String) null);
                l10 l10Var = new l10(3, u50Var2);
                PoseTrack_BwRocq bwRocq = new PoseTrack_BwRocq(jSONObject2, b80Var, y4Var82, zoVar7);
                Ads_cv cvVar = bvVar.whjgU;
                bv bvVar2 = bvVar.ezDzCv6;
                or1 f6rOkeW2 = or1.f6rOkeW(new aw(cvVar.Wfzx5PyIL, 12));
                fz fzVar = new fz(m1A8Hm73, 0);
                h50 h50Var = new h50(bwRocq, 0);
                v40 v40Var = new v40(or1.f6rOkeW(new UI_op(fzVar, h50Var, 14)), 1);
                or1 f6rOkeW3 = or1.f6rOkeW(new v5(12, v40Var));
                wu wuVar = cvVar.pCMOplmOO;
                MLInfer_p40 p40Var = Timeline_an1.pCMOplmOO;
                or1 f6rOkeW4 = or1.f6rOkeW(new fp(wuVar, f6rOkeW3, p40Var, 1));
                or1 f6rOkeW5 = or1.f6rOkeW(new mx(cvVar.HFMOOd6dn, f6rOkeW4, 0));
                or1 f6rOkeW6 = or1.f6rOkeW(new ju(f6rOkeW4, f6rOkeW2, 3));
                or1 or1Var = cvVar.ezDzCv6;
                or1 or1Var2 = cvVar.UgSSdblux;
                or1 f6rOkeW7 = or1.f6rOkeW(new px(f6rOkeW2, f6rOkeW5, or1Var, f6rOkeW6, or1Var2));
                or1 f6rOkeW8 = or1.f6rOkeW(new ju(f6rOkeW7, f6rOkeW3, 5));
                MLInfer_p40 p40Var2 = new MLInfer_p40(3);
                fz fzVar2 = new fz(m1A8Hm73, 3);
                or1 f6rOkeW9 = or1.f6rOkeW(new v00(bvVar2.pCMOplmOO, fzVar, p40Var2, fzVar2, or1Var2, cvVar.yzolvGg, cvVar.NypfFTf));
                or1 f6rOkeW10 = or1.f6rOkeW(new b00(f6rOkeW9, 9));
                int UI_i9 = ur1.ezDzCv6;
                ArrayList arrayList3 = new ArrayList(1);
                ArrayList arrayList4 = new ArrayList(3);
                arrayList4.add(bvVar2.VqSO4Lt);
                arrayList4.add(bvVar2.qLct9R1Ik);
                arrayList4.add(f6rOkeW8);
                arrayList3.add(f6rOkeW10);
                or1 f6rOkeW11 = or1.f6rOkeW(new g10(new ur1(arrayList3, arrayList4), 3));
                or1 f6rOkeW12 = or1.f6rOkeW(EffectDef_r20.QVd7WzeM);
                or1 or1Var3 = cvVar.ezDzCv6;
                or1 f6rOkeW13 = or1.f6rOkeW(new mx(f6rOkeW12, (tr1) or1Var3, 4));
                fz fzVar3 = new fz(m1A8Hm73, 2);
                pu puVar = cvVar.HFMOOd6dn;
                or1 f6rOkeW14 = or1.f6rOkeW(new aw(puVar, 24));
                or1 f6rOkeW15 = or1.f6rOkeW(EffectDef_rFNUJbAal.ADIKda);
                or1 f6rOkeW16 = or1.f6rOkeW(new tw(puVar, cvVar.lfEweIeJ, f6rOkeW14, f6rOkeW15, cvVar.vw9q9qHLp, cvVar.ul9uLJUM));
                or1 f6rOkeW17 = or1.f6rOkeW(new tw(cvVar.nxY6Wnl, cvVar.DeqBrqJkz, fzVar, fzVar3, f6rOkeW16, bvVar2.l844Z));
                MLInfer_p40 p40Var3 = new MLInfer_p40(5);
                or1 f6rOkeW18 = or1.f6rOkeW(new mx(f6rOkeW12, (tr1) or1Var3, 9));
                or1 f6rOkeW19 = or1.f6rOkeW(EffectDef_b22.qLct9R1Ik);
                v40 v40Var2 = new v40(f6rOkeW19, 4);
                ArrayList arrayList5 = new ArrayList(2);
                ArrayList arrayList6 = new ArrayList(1);
                arrayList6.add(bvVar2.LjzdkTaiR);
                arrayList5.add(f6rOkeW18);
                arrayList5.add(v40Var2);
                or1 f6rOkeW20 = or1.f6rOkeW(new fp(new ur1(arrayList5, arrayList6), fzVar, fzVar2, 5));
                or1 f6rOkeW21 = or1.f6rOkeW(new v5(9, fzVar2));
                or1 f6rOkeW22 = or1.f6rOkeW(new UI_ix(cvVar.HFMOOd6dn, cvVar.ezDzCv6, cvVar.ul9uLJUM, fzVar2, fzVar, bvVar2.yzolvGg, f6rOkeW17, p40Var3, p40Var2, cvVar.BeCsUfuE, bvVar2.LyrUgTu, bvVar2.l844Z, bvVar2.v1apS, f6rOkeW20, f6rOkeW21, bvVar2.QVd7WzeM));
                n2 n2Var = new n2(f6rOkeW22, 25);
                b00 b00Var = new b00(or1.f6rOkeW(new vw(fzVar, cvVar.QsFrG, 0)), 13);
                ArrayList arrayList7 = new ArrayList(4);
                ArrayList arrayList8 = new ArrayList(2);
                arrayList7.add(bvVar2.rj2oTU);
                arrayList8.add(bvVar2.rGxYDgGQl);
                arrayList8.add(bvVar2.O6GpiiET);
                arrayList7.add(f6rOkeW13);
                arrayList7.add(n2Var);
                arrayList7.add(b00Var);
                or1 f6rOkeW23 = or1.f6rOkeW(new g10(new ur1(arrayList7, arrayList8), 4));
                or1 f6rOkeW24 = or1.f6rOkeW(new v00(cvVar.HFMOOd6dn, cvVar.ZcicS, cvVar.yzolvGg, fzVar2, fzVar, cvVar.HyZdy, p40Var));
                or1 f6rOkeW25 = or1.f6rOkeW(new b00(f6rOkeW24, 6));
                or1 f6rOkeW26 = or1.f6rOkeW(new mx(f6rOkeW12, (tr1) cvVar.ezDzCv6, 3));
                or1 f6rOkeW27 = or1.f6rOkeW(new b00(or1.f6rOkeW(new jy(cvVar.NrZbcH, bvVar2.ul9uLJUM, 1)), 4));
                n2 n2Var2 = new n2(f6rOkeW22, 24);
                ArrayList arrayList9 = new ArrayList(5);
                ArrayList arrayList10 = new ArrayList(3);
                arrayList9.add(bvVar2.kYyJL6z);
                arrayList9.add(bvVar2.u7AVZt5);
                arrayList10.add(bvVar2.nccOKIk2y);
                arrayList10.add(bvVar2.efpUr);
                arrayList9.add(f6rOkeW25);
                arrayList9.add(f6rOkeW26);
                arrayList10.add(f6rOkeW27);
                arrayList9.add(n2Var2);
                or1 f6rOkeW28 = or1.f6rOkeW(new g10(new ur1(arrayList9, arrayList10), 0));
                or1 f6rOkeW29 = or1.f6rOkeW(new ju(f6rOkeW7, f6rOkeW3, 4));
                or1 f6rOkeW30 = or1.f6rOkeW(new b00(f6rOkeW24, 7));
                or1 f6rOkeW31 = or1.f6rOkeW(new b00(f6rOkeW9, 8));
                or1 or1Var4 = cvVar.ezDzCv6;
                or1 f6rOkeW32 = or1.f6rOkeW(new mx(f6rOkeW12, (tr1) or1Var4, 6));
                or1 f6rOkeW33 = or1.f6rOkeW(new aw(bvVar2.HFMOOd6dn, 14));
                n2 n2Var3 = new n2(f6rOkeW20, 13);
                n2 n2Var4 = new n2(f6rOkeW22, 27);
                v5 v5Var = new v5(14, l10Var);
                v40 v40Var3 = new v40(or1.f6rOkeW(new fp(v5Var, v40Var, or1Var4, 7)), 3);
                ArrayList arrayList11 = new ArrayList(9);
                ArrayList arrayList12 = new ArrayList(3);
                arrayList11.add(bvVar2.wG8XtF);
                arrayList11.add(bvVar2.YjE2wtb2);
                arrayList12.add(bvVar2.wDcZsq);
                arrayList12.add(bvVar2.JDp16);
                arrayList12.add(f6rOkeW29);
                arrayList11.add(f6rOkeW30);
                arrayList11.add(f6rOkeW31);
                arrayList11.add(f6rOkeW32);
                arrayList11.add(f6rOkeW33);
                arrayList11.add(n2Var3);
                arrayList11.add(n2Var4);
                arrayList11.add(v40Var3);
                or1 f6rOkeW34 = or1.f6rOkeW(new g10(new ur1(arrayList11, arrayList12), 2));
                b00 b00Var2 = new b00(f6rOkeW22, 0);
                ArrayList arrayList13 = new ArrayList(1);
                ArrayList arrayList14 = new ArrayList(1);
                arrayList14.add(bvVar2.rDKpR1);
                arrayList13.add(b00Var2);
                or1 f6rOkeW35 = or1.f6rOkeW(new g10(new ur1(arrayList13, arrayList14), 19));
                n2 n2Var5 = new n2(or1.f6rOkeW(new vw(fzVar, cvVar.nxY6Wnl, 1)), 23);
                ArrayList arrayList15 = new ArrayList(1);
                new ArrayList(1).add(bvVar2.lfEweIeJ);
                arrayList15.add(n2Var5);
                int i10 = 10;
                or1 f6rOkeW36 = or1.f6rOkeW(new mx(f6rOkeW12, (tr1) cvVar.ezDzCv6, i10));
                ArrayList arrayList16 = new ArrayList(1);
                ArrayList arrayList17 = new ArrayList(1);
                arrayList17.add(bvVar2.j8bBm6Bc);
                arrayList16.add(f6rOkeW36);
                or1 f6rOkeW37 = or1.f6rOkeW(new g10(new ur1(arrayList16, arrayList17), 20));
                or1 f6rOkeW38 = or1.f6rOkeW(new b00(f6rOkeW9, i10));
                n2 n2Var6 = new n2(f6rOkeW22, 28);
                ArrayList arrayList18 = new ArrayList(7);
                ArrayList arrayList19 = new ArrayList(4);
                arrayList18.add(bvVar2.Nz1TwXGk);
                arrayList19.add(bvVar2.IexGxNR);
                arrayList18.add(bvVar2.BeCsUfuE);
                arrayList18.add(bvVar2.jFnKp);
                arrayList19.add(bvVar2.HyZdy);
                arrayList19.add(bvVar2.DeqBrqJkz);
                arrayList19.add(bvVar2.nxY6Wnl);
                arrayList18.add(bvVar2.vnhhF08tq);
                arrayList18.add(bvVar2.udFZ2CUi);
                arrayList18.add(f6rOkeW38);
                arrayList18.add(n2Var6);
                or1 f6rOkeW39 = or1.f6rOkeW(new g10(new ur1(arrayList18, arrayList19), 5));
                b00 b00Var3 = new b00(or1.f6rOkeW(new n2(f6rOkeW23, 12)), 2);
                or1 f6rOkeW40 = or1.f6rOkeW(new mx(f6rOkeW12, (tr1) cvVar.ezDzCv6, 8));
                ArrayList arrayList20 = new ArrayList(2);
                ArrayList arrayList21 = new ArrayList(1);
                arrayList21.add(bvVar2.w1oFEcp8);
                arrayList20.add(b00Var3);
                arrayList20.add(f6rOkeW40);
                or1 f6rOkeW41 = or1.f6rOkeW(new g10(new ur1(arrayList20, arrayList21), 9));
                List list = Collections.EMPTY_LIST;
                new ArrayList(1).add(bvVar2.UhKhm3qDn);
                int i11 = 5;
                or1 f6rOkeW42 = or1.f6rOkeW(new b00(f6rOkeW24, i11));
                ArrayList arrayList2222 = new ArrayList(1);
                List list2 = Collections.EMPTY_LIST;
                arrayList2222.add(f6rOkeW42);
                or1 f6rOkeW43 = or1.f6rOkeW(new mx(f6rOkeW12, (tr1) cvVar.ezDzCv6, i11));
                n2 n2Var7 = new n2(f6rOkeW22, 26);
                ArrayList arrayList23 = new ArrayList(2);
                new ArrayList(1).add(bvVar2.EdgpIq);
                arrayList23.add(f6rOkeW43);
                arrayList23.add(n2Var7);
                or1 f6rOkeW44 = or1.f6rOkeW(new b00(f6rOkeW24, 1));
                ArrayList arrayList24 = new ArrayList(1);
                List list3 = Collections.EMPTY_LIST;
                arrayList24.add(f6rOkeW44);
                fz fzVar4 = new fz(m1A8Hm73, 1);
                ei6MKI ei6mki = new ei6MKI(fzVar, fzVar4, bvVar2.ADIKda, fzVar3, bvVar2.UgSSdblux, 3);
                ArrayList arrayList25 = new ArrayList(1);
                ArrayList arrayList26 = new ArrayList(1);
                arrayList26.add(bvVar2.A05T2PMh);
                arrayList25.add(bvVar2.VIhQS3);
                yz yzVar = new yz(fzVar2, fzVar, f6rOkeW11, f6rOkeW39, bvVar2.ABtCvv, ei6mki, f6rOkeW12, new g10(new ur1(arrayList25, arrayList26), 6), f6rOkeW35, f6rOkeW21, cvVar.tbvUv);
                h50 h50Var2 = new h50(bwRocq, 1);
                or1 f6rOkeW45 = or1.f6rOkeW(new i60(h50Var2, cvVar.UgSSdblux));
                or1 f6rOkeW46 = or1.f6rOkeW(new ju(f6rOkeW7, f6rOkeW3, 6));
                List list4 = Collections.EMPTY_LIST;
                ArrayList arrayList27 = new ArrayList(2);
                arrayList27.add(bvVar2.Je7HgT);
                arrayList27.add(f6rOkeW46);
                ur1 ur1Var = new ur1(list4, arrayList27);
                or1 or1Var5 = bvVar2.pCMOplmOO;
                or1 f6rOkeW47 = or1.f6rOkeW(new fp(or1Var5, ur1Var, fzVar, 6));
                or1 f6rOkeW48 = or1.f6rOkeW(new h50(bwRocq, 2));
                or1 f6rOkeW49 = or1.f6rOkeW(new h50(bwRocq, 3));
                a50 a50Var = bvVar2.AAWjF6fH;
                or1 or1Var6 = cvVar.BeCsUfuE;
                wu wuVar2 = cvVar.pCMOplmOO;
                b10 b10Var = bvVar2.ul9uLJUM;
                or1 or1Var7 = cvVar.UgSSdblux;
                v40 v40Var4 = new v40(or1.f6rOkeW(new e50(or1Var5, a50Var, h50Var, h50Var2, v5Var, or1Var6, f6rOkeW34, f6rOkeW28, f6rOkeW37, fzVar, wuVar2, b10Var, f6rOkeW7, f6rOkeW45, or1Var7, f6rOkeW47, cvVar.nxY6Wnl, bvVar2.l844Z, cvVar.vnhhF08tq, f6rOkeW15, cvVar.Iae6nVod2, f6rOkeW20, f6rOkeW48, f6rOkeW49, f6rOkeW21)), 2);
                or1 f6rOkeW50 = or1.f6rOkeW(new aw(wuVar2, 18));
                or1 or1Var8 = cvVar.ezDzCv6;
                or1 f6rOkeW51 = or1.f6rOkeW(new i50(f6rOkeW50, or1Var8, or1Var5, or1Var7, 0));
                or1 or1Var9 = bvVar2.wZgCypW;
                h3 h3Var = new h3(or1Var9, h50Var2, f6rOkeW51, v40Var4);
                i60 i60Var = new i60(or1Var9, h50Var2);
                or1 f6rOkeW52 = or1.f6rOkeW(new v5(13, new k50(v5Var, 0)));
                e60 e60Var = new e60(cvVar.lfEweIeJ, b10Var, v40Var, v5Var, h3Var, i60Var, or1Var8, f6rOkeW52);
                kj0 kj0Var = new kj0();
                or1 f6rOkeW53 = or1.f6rOkeW(new r70(fzVar4, kj0Var, v5Var, 1));
                or1 f6rOkeW54 = or1.f6rOkeW(new r70(fzVar4, kj0Var, v5Var, 0));
                or1 f6rOkeW55 = or1.f6rOkeW(new h3((tr1) fzVar4, (tr1) kj0Var, (tr1) v5Var, (tr1) cvVar.yzolvGg, 10));
                or1 f6rOkeW56 = or1.f6rOkeW(new UI_op(kj0Var, v5Var, 17));
                pu puVar2 = cvVar.HFMOOd6dn;
                or1 f6rOkeW57 = or1.f6rOkeW(new h3(puVar2, v5Var, e60Var, kj0Var, 9));
                kj0.f6rOkeW(kj0Var, or1.f6rOkeW(new r50(yzVar, or1Var8, v5Var, v40Var4, e60Var, v40Var, a50Var, f6rOkeW53, f6rOkeW54, f6rOkeW55, f6rOkeW56, f6rOkeW57, new z50(puVar2, b10Var), or1Var6, wuVar2, puVar2, f6rOkeW52, f6rOkeW19, cvVar.jdqpC)));
                or1 or1Var10 = bvVar2.nRQYckxJL;
                or1 or1Var11 = bvVar2.NypfFTf;
                or1 f6rOkeW58 = or1.f6rOkeW(new e60(f6rOkeW28, f6rOkeW23, or1Var10, f6rOkeW41, or1Var11, fzVar, fzVar3, f6rOkeW16));
                or1 f6rOkeW59 = or1.f6rOkeW(new ei6MKI(cvVar.ezDzCv6, f6rOkeW51, or1.f6rOkeW(new vw(bvVar2.pCMOplmOO, fzVar)), f6rOkeW16, f6rOkeW21));
                or1 f6rOkeW60 = or1.f6rOkeW(new UI_zx(f6rOkeW28, f6rOkeW23, or1Var10, f6rOkeW41, or1Var11, f6rOkeW37, cvVar.yzolvGg, cvVar.nxY6Wnl, cvVar.HyZdy, f6rOkeW16));
                if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(qcVar3)).booleanValue()) {
                    h32.YjE2wtb2.QVd7WzeM.getClass();
                    long currentTimeMillis = System.currentTimeMillis();
                    qf0Var = qf0Var3;
                    ba0 ba0Var4 = qf0Var.UgSSdblux;
                    ba0Var4.ezDzCv6(currentTimeMillis, "rendering-ad-component-creation-end");
                    ba0Var4.ezDzCv6(currentTimeMillis, "rendering-configure-webview-start");
                } else {
                    qf0Var = qf0Var3;
                }
                y50 y50Var = (y50) bvVar2.f6rOkeW.AAWjF6fH;
                Graphics_ucfY3hUbt.lfEweIeJ(y50Var);
                Graphics_ucfY3hUbt.lfEweIeJ(u50Var2);
                Graphics_ucfY3hUbt.lfEweIeJ(b80Var);
                MLInfer_ri riVar = new MLInfer_ri(y50Var, u50Var2, b80Var, or1.whjgU(f6rOkeW57));
                if (((yf) riVar.whjgU) != null) {
                    ((b80) riVar.ezDzCv6).whjgU("/nativeAdCustomClick", riVar);
                }
                z70 z70Var = (z70) f6rOkeW58.ul9uLJUM();
                v10 v10Var = z70Var.whjgU;
                v70 v70Var = b80Var.f6rOkeW;
                Objects.requireNonNull(v10Var);
                y70 y70Var = new y70(0, v10Var);
                f10 f10Var = z70Var.f6rOkeW;
                b20 b20Var = z70Var.ezDzCv6;
                g20 g20Var = z70Var.ul9uLJUM;
                a30 a30Var = z70Var.l844Z;
                synchronized (v70Var) {
                    v70Var.ADIKda = f10Var;
                    v70Var.AAWjF6fH = b20Var;
                    v70Var.QVd7WzeM = g20Var;
                    v70Var.ETXmI = a30Var;
                    v70Var.yzolvGg = y70Var;
                }
                UI_qf0 qf0Var4 = qf0Var;
                zm0 zm0Var3 = z70Var.UgSSdblux;
                bn0 bn0Var42 = z70Var.HFMOOd6dn;
                sw swVar = z70Var.pCMOplmOO;
                synchronized (b80Var) {
                    h71 h71Var = b80Var.LyrUgTu;
                    if (h71Var == null) {
                        u50Var = u50Var2;
                        i72 = 0;
                        qf0Var2 = qf0Var4;
                        Ads_i8 = 1;
                    } else {
                        u50Var = u50Var2;
                        i72 = 0;
                        qf0Var2 = qf0Var4;
                        Ads_i8 = 1;
                        h71Var.l844Z(new Ads_z71(h71Var, i72, new UI_ktUO5n5xH(b80Var, zm0Var3, bn0Var42, swVar, false, 16)), b80Var.l844Z);
                    }
                }
                final k70 k70Var = (k70) f6rOkeW59.ul9uLJUM();
                UI_zs pCMOplmOO = u50Var.pCMOplmOO();
                if (pCMOplmOO == null) {
                    k70Var.getClass();
                } else {
                    UI_a40 a40Var = k70Var.ezDzCv6;
                    a40Var.zPZt4ZDH(pCMOplmOO.EdgpIq());
                    i70 i70Var = new i70(pCMOplmOO, Ads_i8);
                    Executor executor5 = k70Var.f6rOkeW;
                    a40Var.ojng3(i70Var, executor5);
                    a40Var.ojng3(new i70(pCMOplmOO, i72), executor5);
                    qx qxVar = k70Var.whjgU;
                    a40Var.ojng3(qxVar, executor5);
                    qxVar.ADIKda = pCMOplmOO;
                    Graphics_xt WfEYtijf = pCMOplmOO.WfEYtijf();
                    if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(PoseTrack_tc.AUtMIa)).booleanValue() && WfEYtijf != null) {
                        sw swVar2 = k70Var.ul9uLJUM;
                        WfEYtijf.ul9uLJUM("/click");
                        c40 c40Var = WfEYtijf.rj2oTU;
                        UI_rg rgVar = xg.f6rOkeW;
                        WfEYtijf.ezDzCv6("/click", new PoseTrack_vg(c40Var, i72, swVar2));
                        WfEYtijf.DeqBrqJkz(swVar2, null, null);
                    }
                    pCMOplmOO.f14kZkD("/trackActiveViewUnit", new yg() { // from class: j70
                        @Override // defpackage.yg
                        public final void f6rOkeW(Object obj, Map map) {
                            int i12 = i72;
                            k70 k70Var2 = k70Var;
                            switch (i12) {
                                case 0:
                                    qx qxVar2 = k70Var2.whjgU;
                                    qxVar2.yzolvGg = true;
                                    qxVar2.whjgU();
                                    break;
                                default:
                                    k70Var2.whjgU.yzolvGg = false;
                                    break;
                            }
                        }
                    });
                    pCMOplmOO.f14kZkD("/untrackActiveViewUnit", new yg() { // from class: j70
                        @Override // defpackage.yg
                        public final void f6rOkeW(Object obj, Map map) {
                            int i12 = Ads_i8;
                            k70 k70Var2 = k70Var;
                            switch (i12) {
                                case 0:
                                    qx qxVar2 = k70Var2.whjgU;
                                    qxVar2.yzolvGg = true;
                                    qxVar2.whjgU();
                                    break;
                                default:
                                    k70Var2.whjgU.yzolvGg = false;
                                    break;
                            }
                        }
                    });
                    pCMOplmOO.WfEYtijf().Nz1TwXGk = k70Var.l844Z;
                }
                d80 d80Var = (d80) f6rOkeW60.ul9uLJUM();
                e80 e80Var = qf0Var2.l844Z;
                UI_zs ADIKda = u50Var.ADIKda();
                d80Var.getClass();
                c80 c80Var = e80Var.f6rOkeW;
                v10 v10Var2 = d80Var.whjgU;
                Objects.requireNonNull(v10Var2);
                y70 y70Var2 = new y70(Ads_i8, v10Var2);
                f10 f10Var2 = d80Var.f6rOkeW;
                b20 b20Var2 = d80Var.ezDzCv6;
                g20 g20Var2 = d80Var.ul9uLJUM;
                a30 a30Var2 = d80Var.l844Z;
                b40 b40Var = d80Var.UgSSdblux;
                synchronized (c80Var) {
                    synchronized (c80Var) {
                        c80Var.ADIKda = f10Var2;
                        c80Var.AAWjF6fH = b20Var2;
                        c80Var.QVd7WzeM = g20Var2;
                        c80Var.ETXmI = a30Var2;
                        c80Var.yzolvGg = y70Var2;
                    }
                    if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(PoseTrack_tc.f83ILs3)).booleanValue() && ADIKda != null && ADIKda.WfEYtijf() != null) {
                        Graphics_xt WfEYtijf222 = ADIKda.WfEYtijf();
                        sw swVar322 = d80Var.AAWjF6fH;
                        be0 be0Var22 = d80Var.ADIKda;
                        WfEYtijf222.HyZdy(swVar322, be0Var22, d80Var.pCMOplmOO);
                        WfEYtijf222.DeqBrqJkz(swVar322, be0Var22, d80Var.HFMOOd6dn);
                    }
                    if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(qcVar3)).booleanValue()) {
                        cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, qf0Var2.UgSSdblux, "rendering-configure-webview-end");
                    }
                    return (UI_o50) kj0Var.ul9uLJUM();
                }
                c80Var.LyrUgTu = b40Var;
                if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(PoseTrack_tc.f83ILs3)).booleanValue()) {
                    Graphics_xt WfEYtijf2222 = ADIKda.WfEYtijf();
                    sw swVar3222 = d80Var.AAWjF6fH;
                    be0 be0Var222 = d80Var.ADIKda;
                    WfEYtijf2222.HyZdy(swVar3222, be0Var222, d80Var.pCMOplmOO);
                    WfEYtijf2222.DeqBrqJkz(swVar3222, be0Var222, d80Var.HFMOOd6dn);
                }
                if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(qcVar3)).booleanValue()) {
                }
                return (UI_o50) kj0Var.ul9uLJUM();
            }
        };
        s71 s71Var222 = new s71(v1apS22, true, false);
        s71Var222.kYyJL6z = new r71(s71Var222, callable222, this.whjgU);
        s71Var222.LjzdkTaiR();
        return s71Var222;
    }

    @Override // defpackage.oe0
    public final boolean f6rOkeW(in0 in0Var, zm0 zm0Var) {
        dn0 dn0Var = zm0Var.rj2oTU;
        return (dn0Var == null || dn0Var.ezDzCv6 == null) ? false : true;
    }

    @Override // defpackage.oe0
    public final h2YQEP whjgU(in0 in0Var, zm0 zm0Var) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.IeSHm)).booleanValue()) {
            cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, this.UgSSdblux, "rendering-native-ads-native-js-webview-start");
        }
        h2YQEP whjgU = this.ul9uLJUM.whjgU();
        c5 c5Var = new c5(this, 12, zm0Var);
        jq jqVar = this.whjgU;
        return PoseTrack_fr1.nxY6Wnl(PoseTrack_fr1.nxY6Wnl(whjgU, c5Var, jqVar), new UI_xfa2X5Hye(9, this, in0Var, zm0Var), jqVar);
    }
}
