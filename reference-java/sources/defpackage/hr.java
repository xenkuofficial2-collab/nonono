package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class hr {
    public final boolean AAWjF6fH;
    public final boolean ADIKda;
    public final boolean ETXmI;
    public final int HFMOOd6dn;
    public final long LyrUgTu;
    public final boolean QVd7WzeM;
    public final int UgSSdblux;
    public final int ezDzCv6;
    public final boolean f6rOkeW;
    public final int l844Z;
    public final int pCMOplmOO;
    public final int ul9uLJUM;
    public final int whjgU;
    public final long yzolvGg;

    /* JADX WARN: Removed duplicated region for block: B:15:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hr(String str) {
        long j;
        long j2;
        JSONObject jSONObject = null;
        if (str != null) {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException unused) {
            }
        }
        this.f6rOkeW = f6rOkeW(jSONObject, "aggressive_media_codec_release", PoseTrack_tc.K54fJgGL);
        this.whjgU = whjgU(jSONObject, "byte_buffer_precache_limit", PoseTrack_tc.LyrUgTu);
        this.ezDzCv6 = whjgU(jSONObject, "exo_cache_buffer_size", PoseTrack_tc.efpUr);
        this.ul9uLJUM = whjgU(jSONObject, "exo_connect_timeout_millis", PoseTrack_tc.AAWjF6fH);
        qc qcVar = PoseTrack_tc.ADIKda;
        if (jSONObject != null) {
            try {
                jSONObject.getString("exo_player_version");
            } catch (JSONException unused2) {
            }
            this.l844Z = whjgU(jSONObject, "exo_read_timeout_millis", PoseTrack_tc.QVd7WzeM);
            this.UgSSdblux = whjgU(jSONObject, "load_check_interval_bytes", PoseTrack_tc.ETXmI);
            this.HFMOOd6dn = whjgU(jSONObject, "player_precache_limit", PoseTrack_tc.yzolvGg);
            this.pCMOplmOO = whjgU(jSONObject, "socket_receive_buffer_size", PoseTrack_tc.wZgCypW);
            this.ADIKda = f6rOkeW(jSONObject, "use_cache_data_source", PoseTrack_tc.X1e9Mo2D);
            whjgU(jSONObject, "min_retry_count", PoseTrack_tc.K9OlLG);
            this.AAWjF6fH = f6rOkeW(jSONObject, "treat_load_exception_as_non_fatal", PoseTrack_tc.qLct9R1Ik);
            this.QVd7WzeM = f6rOkeW(jSONObject, "enable_multiple_video_playback", PoseTrack_tc.hI1BdXh);
            this.ETXmI = f6rOkeW(jSONObject, "use_range_http_data_source", PoseTrack_tc.IBQujCqNK);
            qc qcVar2 = PoseTrack_tc.LukGpD;
            if (jSONObject != null) {
                try {
                    j = jSONObject.getLong("range_http_data_source_high_water_mark");
                } catch (JSONException unused3) {
                }
                this.yzolvGg = j;
                qc qcVar3 = PoseTrack_tc.Cv9s9ayQ;
                if (jSONObject != null) {
                    try {
                        j2 = jSONObject.getLong("range_http_data_source_low_water_mark");
                    } catch (JSONException unused4) {
                    }
                    this.LyrUgTu = j2;
                }
                j2 = ((Long) g5.l844Z.ezDzCv6.f6rOkeW(qcVar3)).longValue();
                this.LyrUgTu = j2;
            }
            j = ((Long) g5.l844Z.ezDzCv6.f6rOkeW(qcVar2)).longValue();
            this.yzolvGg = j;
            qc qcVar32 = PoseTrack_tc.Cv9s9ayQ;
            if (jSONObject != null) {
            }
            j2 = ((Long) g5.l844Z.ezDzCv6.f6rOkeW(qcVar32)).longValue();
            this.LyrUgTu = j2;
        }
        this.l844Z = whjgU(jSONObject, "exo_read_timeout_millis", PoseTrack_tc.QVd7WzeM);
        this.UgSSdblux = whjgU(jSONObject, "load_check_interval_bytes", PoseTrack_tc.ETXmI);
        this.HFMOOd6dn = whjgU(jSONObject, "player_precache_limit", PoseTrack_tc.yzolvGg);
        this.pCMOplmOO = whjgU(jSONObject, "socket_receive_buffer_size", PoseTrack_tc.wZgCypW);
        this.ADIKda = f6rOkeW(jSONObject, "use_cache_data_source", PoseTrack_tc.X1e9Mo2D);
        whjgU(jSONObject, "min_retry_count", PoseTrack_tc.K9OlLG);
        this.AAWjF6fH = f6rOkeW(jSONObject, "treat_load_exception_as_non_fatal", PoseTrack_tc.qLct9R1Ik);
        this.QVd7WzeM = f6rOkeW(jSONObject, "enable_multiple_video_playback", PoseTrack_tc.hI1BdXh);
        this.ETXmI = f6rOkeW(jSONObject, "use_range_http_data_source", PoseTrack_tc.IBQujCqNK);
        qc qcVar22 = PoseTrack_tc.LukGpD;
        if (jSONObject != null) {
        }
        j = ((Long) g5.l844Z.ezDzCv6.f6rOkeW(qcVar22)).longValue();
        this.yzolvGg = j;
        qc qcVar322 = PoseTrack_tc.Cv9s9ayQ;
        if (jSONObject != null) {
        }
        j2 = ((Long) g5.l844Z.ezDzCv6.f6rOkeW(qcVar322)).longValue();
        this.LyrUgTu = j2;
    }

    public static final boolean f6rOkeW(JSONObject jSONObject, String str, qc qcVar) {
        boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(qcVar)).booleanValue();
        if (jSONObject != null) {
            try {
                return jSONObject.getBoolean(str);
            } catch (JSONException unused) {
            }
        }
        return booleanValue;
    }

    public static final int whjgU(JSONObject jSONObject, String str, qc qcVar) {
        if (jSONObject != null) {
            try {
                return jSONObject.getInt(str);
            } catch (JSONException unused) {
            }
        }
        return ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(qcVar)).intValue();
    }
}
