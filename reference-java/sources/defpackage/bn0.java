package defpackage;

import android.os.Bundle;
import android.util.JsonReader;
import android.util.JsonToken;
import java.Ads_io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class bn0 {
    public final z81 AAWjF6fH;
    public final String ADIKda;
    public final String ETXmI;
    public final long HFMOOd6dn;
    public final JSONObject K9OlLG;
    public final String LyrUgTu;
    public final Bundle QVd7WzeM;
    public final int UgSSdblux;
    public final String VqSO4Lt;
    public final int ezDzCv6;
    public final List f6rOkeW;
    public final String l844Z;
    public final boolean pCMOplmOO;
    public final int qLct9R1Ik;
    public final long rGxYDgGQl;
    public final long rj2oTU;
    public final int ul9uLJUM;
    public final JSONObject wZgCypW;
    public final String whjgU;
    public final String yzolvGg;

    public bn0(JsonReader jsonReader) {
        String str;
        Bundle wDcZsq;
        List list = Collections.EMPTY_LIST;
        Bundle bundle = new Bundle();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jsonReader.beginObject();
        String str2 = "";
        int i = 0;
        String str3 = "";
        String str4 = str3;
        String str5 = str4;
        String str6 = str5;
        String str7 = str6;
        String str8 = str7;
        String str9 = str8;
        boolean Ads_z = false;
        z81 z81Var = null;
        long j = -1;
        long j2 = -1;
        long j3 = 0;
        int i2 = -1;
        int i3 = 1;
        int i4 = 0;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            if (Objects.equals(nextName, "nofill_urls")) {
                list = EffectShapeDefinitions.LjzdkTaiR(jsonReader);
            } else if ("refresh_interval".equals(nextName)) {
                i = jsonReader.nextInt();
            } else if (Objects.equals(nextName, "refresh_load_delay_time_interval")) {
                i2 = jsonReader.nextInt();
            } else if ("gws_query_id".equals(nextName)) {
                str3 = jsonReader.nextString();
            } else if ("analytics_query_ad_event_id".equals(nextName)) {
                str4 = jsonReader.nextString();
            } else if ("is_idless".equals(nextName)) {
                Ads_z = jsonReader.nextBoolean();
            } else if ("response_code".equals(nextName)) {
                i4 = jsonReader.nextInt();
            } else if ("latency".equals(nextName)) {
                j3 = jsonReader.nextLong();
            } else {
                qc qcVar = PoseTrack_tc.W4v6GKmLV;
                str = str2;
                g5 g5Var = g5.l844Z;
                long j4 = j;
                Ads_sc scVar = g5Var.ezDzCv6;
                Ads_sc scVar2 = g5Var.ezDzCv6;
                if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue() && "public_error".equals(nextName) && jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                    z81 z81Var2 = new z81(6);
                    jsonReader.beginObject();
                    String str10 = str;
                    while (jsonReader.hasNext()) {
                        String nextName2 = jsonReader.nextName();
                        int hashCode = nextName2.hashCode();
                        if (hashCode != -1724546052) {
                            if (hashCode == 3059181 && nextName2.equals("code")) {
                                jsonReader.nextInt();
                            }
                            jsonReader.skipValue();
                        } else if (nextName2.equals("description")) {
                            str10 = jsonReader.nextString();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    z81Var2.whjgU = str10;
                    z81Var = z81Var2;
                } else if ("bidding_data".equals(nextName)) {
                    str5 = jsonReader.nextString();
                } else {
                    if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.fA64O3)).booleanValue() && Objects.equals(nextName, "topics_should_record_observation")) {
                        jsonReader.nextBoolean();
                    } else if ("adapter_response_replacement_key".equals(nextName)) {
                        str9 = jsonReader.nextString();
                    } else if ("response_info_extras".equals(nextName)) {
                        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.hLp5n)).booleanValue()) {
                            try {
                                Bundle wDcZsq2 = EffectShapeDefinitions.wDcZsq(EffectShapeDefinitions.u7AVZt5(jsonReader));
                                if (wDcZsq2 != null) {
                                    bundle = wDcZsq2;
                                }
                            } catch (IOException | JSONException unused) {
                            } catch (IllegalStateException unused2) {
                                jsonReader.skipValue();
                            }
                        } else {
                            jsonReader.skipValue();
                        }
                    } else if ("adRequestPostBody".equals(nextName)) {
                        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.s9nJrm)).booleanValue()) {
                            str7 = jsonReader.nextString();
                        } else {
                            jsonReader.skipValue();
                        }
                    } else if (!"adRequestUrl".equals(nextName)) {
                        qc qcVar2 = PoseTrack_tc.igWi8J;
                        if (((Boolean) scVar2.f6rOkeW(qcVar2)).booleanValue() && Objects.equals(nextName, "adResponseBody")) {
                            str8 = jsonReader.nextString();
                        } else if (((Boolean) scVar2.f6rOkeW(qcVar2)).booleanValue() && Objects.equals(nextName, "adResponseHeaders")) {
                            jSONObject = EffectShapeDefinitions.u7AVZt5(jsonReader);
                        } else {
                            if (Objects.equals(nextName, "max_parallel_renderers")) {
                                i3 = Math.max(1, jsonReader.nextInt());
                            } else if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.AsuoQS5)).booleanValue() && Objects.equals(nextName, "inspector_ad_transaction_extras")) {
                                jSONObject2 = EffectShapeDefinitions.u7AVZt5(jsonReader);
                            } else if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.Oniv55y)).booleanValue() && Objects.equals(nextName, "latency_extras")) {
                                try {
                                    wDcZsq = EffectShapeDefinitions.wDcZsq(EffectShapeDefinitions.u7AVZt5(jsonReader));
                                } catch (IOException | JSONException unused3) {
                                } catch (IllegalStateException unused4) {
                                    jsonReader.skipValue();
                                }
                                if (wDcZsq != null) {
                                    double d = wDcZsq.getDouble("start_time");
                                    if (d <= 9.223372036854776E18d && d >= -9.223372036854776E18d) {
                                        j2 = (long) d;
                                        double d2 = wDcZsq.getDouble("end_time");
                                        j = (d2 <= 9.223372036854776E18d || d2 < -9.223372036854776E18d) ? -1L : (long) d2;
                                        str2 = str;
                                    }
                                    j2 = -1;
                                    double UI_d22 = wDcZsq.getDouble("end_time");
                                    if (UI_d22 <= 9.223372036854776E18d) {
                                    }
                                    str2 = str;
                                }
                            } else {
                                jsonReader.skipValue();
                            }
                            j = j4;
                            str2 = str;
                        }
                    } else if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.s9nJrm)).booleanValue()) {
                        str6 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    j = j4;
                    str2 = str;
                }
                j = j4;
                str2 = str;
            }
            str = str2;
            str2 = str;
        }
        long j5 = j;
        jsonReader.endObject();
        this.f6rOkeW = list;
        this.ezDzCv6 = i;
        if (((Boolean) ge.l844Z.udFZ2CUi()).booleanValue()) {
            this.ul9uLJUM = -1;
        } else {
            WorkMgr_w0 w0Var = rd.f6rOkeW;
            if (((Long) w0Var.udFZ2CUi()).longValue() > -1) {
                this.ul9uLJUM = ((Long) w0Var.udFZ2CUi()).intValue();
            } else {
                this.ul9uLJUM = i2;
            }
        }
        this.whjgU = str3;
        this.l844Z = str4;
        this.UgSSdblux = i4;
        this.HFMOOd6dn = j3;
        this.AAWjF6fH = z81Var;
        this.pCMOplmOO = Ads_z;
        this.ADIKda = str5;
        this.QVd7WzeM = bundle;
        this.ETXmI = str6;
        this.yzolvGg = str7;
        this.LyrUgTu = str8;
        this.wZgCypW = jSONObject;
        this.K9OlLG = jSONObject2;
        this.VqSO4Lt = str9;
        WorkMgr_w0 w0Var2 = ee.f6rOkeW;
        this.qLct9R1Ik = ((Long) w0Var2.udFZ2CUi()).longValue() > 0 ? ((Long) w0Var2.udFZ2CUi()).intValue() : i3;
        this.rj2oTU = j2;
        this.rGxYDgGQl = j5;
    }
}
