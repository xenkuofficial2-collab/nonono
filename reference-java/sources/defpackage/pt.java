package defpackage;

import android.util.JsonReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class pt {
    public Object HFMOOd6dn;
    public Object UgSSdblux;
    public Object ezDzCv6;
    public int f6rOkeW;
    public Object l844Z;
    public Object pCMOplmOO;
    public Object ul9uLJUM;
    public int whjgU;

    public pt(i42 i42Var, i42 i42Var2, int i, int i2, r12 r12Var, zr zrVar, g8 g8Var, Object obj) {
        this.ezDzCv6 = i42Var;
        this.ul9uLJUM = i42Var2;
        this.f6rOkeW = i;
        this.whjgU = i2;
        this.l844Z = r12Var;
        this.UgSSdblux = zrVar;
        this.HFMOOd6dn = g8Var;
        this.pCMOplmOO = obj;
    }

    public static pt f6rOkeW(JsonReader jsonReader) {
        int i;
        pt ptVar = new pt();
        ptVar.f6rOkeW = 1;
        List list = Collections.EMPTY_LIST;
        ptVar.HFMOOd6dn = list;
        ptVar.pCMOplmOO = list;
        ptVar.whjgU = 1;
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            int i2 = 3;
            switch (nextName.hashCode()) {
                case -2001388947:
                    if (nextName.equals("consent_signal")) {
                        String nextString = jsonReader.nextString();
                        switch (nextString.hashCode()) {
                            case -2058725357:
                                if (!nextString.equals("CONSENT_SIGNAL_COLLECT_CONSENT")) {
                                    Analytics_hLre3N.ETXmI("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.ConsentSignalfrom: ".concat(nextString));
                                    break;
                                } else {
                                    i2 = 5;
                                    ptVar.f6rOkeW = i2;
                                }
                            case -1969035850:
                                if (!nextString.equals("CONSENT_SIGNAL_ERROR")) {
                                    Analytics_hLre3N.ETXmI("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.ConsentSignalfrom: ".concat(nextString));
                                    break;
                                } else {
                                    i2 = 7;
                                    ptVar.f6rOkeW = i2;
                                }
                            case -1263695752:
                                if (!nextString.equals("CONSENT_SIGNAL_UNKNOWN")) {
                                    Analytics_hLre3N.ETXmI("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.ConsentSignalfrom: ".concat(nextString));
                                    break;
                                } else {
                                    i2 = 1;
                                    ptVar.f6rOkeW = i2;
                                }
                            case -954325659:
                                if (!nextString.equals("CONSENT_SIGNAL_NON_PERSONALIZED_ADS")) {
                                    Analytics_hLre3N.ETXmI("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.ConsentSignalfrom: ".concat(nextString));
                                    break;
                                }
                                ptVar.f6rOkeW = i2;
                            case -918677260:
                                if (!nextString.equals("CONSENT_SIGNAL_PUBLISHER_MISCONFIGURATION")) {
                                    Analytics_hLre3N.ETXmI("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.ConsentSignalfrom: ".concat(nextString));
                                    break;
                                } else {
                                    i2 = 8;
                                    ptVar.f6rOkeW = i2;
                                }
                            case 429411856:
                                if (!nextString.equals("CONSENT_SIGNAL_SUFFICIENT")) {
                                    Analytics_hLre3N.ETXmI("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.ConsentSignalfrom: ".concat(nextString));
                                    break;
                                } else {
                                    i2 = 4;
                                    ptVar.f6rOkeW = i2;
                                }
                            case 467888915:
                                if (!nextString.equals("CONSENT_SIGNAL_PERSONALIZED_ADS")) {
                                    Analytics_hLre3N.ETXmI("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.ConsentSignalfrom: ".concat(nextString));
                                    break;
                                } else {
                                    i2 = 2;
                                    ptVar.f6rOkeW = i2;
                                }
                            case 1725474845:
                                if (!nextString.equals("CONSENT_SIGNAL_NOT_REQUIRED")) {
                                    Analytics_hLre3N.ETXmI("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.ConsentSignalfrom: ".concat(nextString));
                                    break;
                                } else {
                                    i2 = 6;
                                    ptVar.f6rOkeW = i2;
                                }
                            default:
                                Analytics_hLre3N.ETXmI("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.ConsentSignalfrom: ".concat(nextString));
                                break;
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                case -1938755376:
                    if (nextName.equals("error_message")) {
                        ptVar.l844Z = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                case -1851537225:
                    if (nextName.equals("consent_form_base_url")) {
                        ptVar.ul9uLJUM = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                case -1734348803:
                    if (nextName.equals("client_side_pingback_url")) {
                        ptVar.UgSSdblux = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                case -1324537865:
                    if (nextName.equals("privacy_options_required")) {
                        String nextString2 = jsonReader.nextString();
                        int hashCode = nextString2.hashCode();
                        if (hashCode == -1888946261) {
                            if (!nextString2.equals("NOT_REQUIRED")) {
                                Analytics_hLre3N.ETXmI("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.PrivacyOptionsRequirementStatusfrom: ".concat(nextString2));
                            }
                            ptVar.whjgU = i2;
                        } else if (hashCode != 389487519) {
                            if (hashCode == 433141802 && nextString2.equals("UNKNOWN")) {
                                i2 = 1;
                                ptVar.whjgU = i2;
                            }
                            Analytics_hLre3N.ETXmI("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.PrivacyOptionsRequirementStatusfrom: ".concat(nextString2));
                            break;
                        } else if (nextString2.equals("REQUIRED")) {
                            i2 = 2;
                            ptVar.whjgU = i2;
                        } else {
                            Analytics_hLre3N.ETXmI("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.PrivacyOptionsRequirementStatusfrom: ".concat(nextString2));
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                    break;
                case -1161803523:
                    if (nextName.equals("actions")) {
                        ptVar.pCMOplmOO = new ArrayList();
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            at atVar = new at();
                            atVar.whjgU = 1;
                            jsonReader.beginObject();
                            while (jsonReader.hasNext()) {
                                String nextName2 = jsonReader.nextName();
                                int hashCode2 = nextName2.hashCode();
                                if (hashCode2 != -2105551094) {
                                    if (hashCode2 == 1583758243 && nextName2.equals("action_type")) {
                                        String nextString3 = jsonReader.nextString();
                                        int hashCode3 = nextString3.hashCode();
                                        if (hashCode3 != 64208429) {
                                            if (hashCode3 != 82862015) {
                                                if (hashCode3 == 1856333582 && nextString3.equals("UNKNOWN_ACTION_TYPE")) {
                                                    i = 1;
                                                    atVar.whjgU = i;
                                                }
                                                Analytics_hLre3N.ETXmI("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.Action.ActionTypefrom: ".concat(nextString3));
                                                break;
                                            } else if (nextString3.equals("WRITE")) {
                                                i = 2;
                                                atVar.whjgU = i;
                                            } else {
                                                Analytics_hLre3N.ETXmI("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.Action.ActionTypefrom: ".concat(nextString3));
                                            }
                                        } else if (nextString3.equals("CLEAR")) {
                                            i = 3;
                                            atVar.whjgU = i;
                                        } else {
                                            Analytics_hLre3N.ETXmI("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.Action.ActionTypefrom: ".concat(nextString3));
                                        }
                                    }
                                    jsonReader.skipValue();
                                } else if (nextName2.equals("args_json")) {
                                    atVar.f6rOkeW = jsonReader.nextString();
                                } else {
                                    jsonReader.skipValue();
                                }
                            }
                            jsonReader.endObject();
                            ((List) ptVar.pCMOplmOO).add(atVar);
                        }
                        jsonReader.endArray();
                    } else {
                        jsonReader.skipValue();
                    }
                    break;
                case -986806987:
                    if (nextName.equals("request_info_keys")) {
                        ptVar.HFMOOd6dn = new ArrayList();
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            ((List) ptVar.HFMOOd6dn).add(jsonReader.nextString());
                        }
                        jsonReader.endArray();
                    } else {
                        jsonReader.skipValue();
                    }
                case -790907624:
                    if (nextName.equals("consent_form_payload")) {
                        ptVar.ezDzCv6 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                default:
                    jsonReader.skipValue();
            }
            return null;
        }
        jsonReader.endObject();
        return ptVar;
    }

    public /* synthetic */ boolean ezDzCv6() {
        return Objects.equals(((i42) this.ezDzCv6).wZgCypW, "audio/raw");
    }

    public /* synthetic */ pt whjgU(r12 r12Var) {
        return new pt((i42) this.ezDzCv6, (i42) this.ul9uLJUM, this.f6rOkeW, this.whjgU, r12Var, (zr) this.UgSSdblux, (g8) this.HFMOOd6dn, this.pCMOplmOO);
    }
}
