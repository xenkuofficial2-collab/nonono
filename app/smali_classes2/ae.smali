.class public abstract Lae;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final AAWjF6fH:LWorkMgr_w0;

.field public static final ADIKda:LWorkMgr_w0;

.field public static final ETXmI:LWorkMgr_w0;

.field public static final HFMOOd6dn:LWorkMgr_w0;

.field public static final K9OlLG:LWorkMgr_w0;

.field public static final LyrUgTu:LWorkMgr_w0;

.field public static final QVd7WzeM:LWorkMgr_w0;

.field public static final UgSSdblux:LWorkMgr_w0;

.field public static final ezDzCv6:LWorkMgr_w0;

.field public static final f6rOkeW:LWorkMgr_w0;

.field public static final l844Z:LWorkMgr_w0;

.field public static final pCMOplmOO:LWorkMgr_w0;

.field public static final ul9uLJUM:LWorkMgr_w0;

.field public static final wZgCypW:LWorkMgr_w0;

.field public static final whjgU:LWorkMgr_w0;

.field public static final yzolvGg:LWorkMgr_w0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const-string v0, "gads:flags_check_if_updating_v3:enabled"

    const/4 v1, 0x0

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lae;->f6rOkeW:LWorkMgr_w0;

    const-string v0, "gads:disable_adapter_flag_shared_pref_listener_v3:enabled"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lae;->whjgU:LWorkMgr_w0;

    const-string v0, "gads:disable_flag_shared_pref_listener_v3:enabled"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lae;->ezDzCv6:LWorkMgr_w0;

    const-string v0, "gads:disable_sdkcore_refresh_client:enabled"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lae;->ul9uLJUM:LWorkMgr_w0;

    const-string v0, "gads:enable_adapter_flags:enabled"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lae;->l844Z:LWorkMgr_w0;

    const-string v0, "gads:include_package_name_v3:enabled"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lae;->UgSSdblux:LWorkMgr_w0;

    const-string v0, "gads:js_flags:mf"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lae;->HFMOOd6dn:LWorkMgr_w0;

    const-string v0, "gads:js_flags:update_interval"

    const-wide/32 v2, 0xdbba00

    invoke-static {v2, v3, v0}, LWorkMgr_w0;->BeCsUfuE(JLjava/lang/String;)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lae;->pCMOplmOO:LWorkMgr_w0;

    const-string v0, "gads:persist_js_flag:ars"

    const/4 v2, 0x1

    invoke-static {v0, v2}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lae;->ADIKda:LWorkMgr_w0;

    const-string v0, "gads:persist_js_flag:scar"

    invoke-static {v0, v2}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lae;->AAWjF6fH:LWorkMgr_w0;

    const-string v0, "gads:read_local_flags_v3:enabled"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lae;->QVd7WzeM:LWorkMgr_w0;

    const-string v0, "gads:read_local_flags_cld_v3:enabled"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lae;->ETXmI:LWorkMgr_w0;

    const-string v0, "gads:save_flags_on_background_thread:enabled"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lae;->yzolvGg:LWorkMgr_w0;

    const-string v0, "gads:write_local_flags_cld_v3:enabled"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lae;->LyrUgTu:LWorkMgr_w0;

    const-string v0, "gads:write_local_flags_client_v3:enabled"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lae;->wZgCypW:LWorkMgr_w0;

    const-string v0, "gads:write_local_flags_service_v3:enabled"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lae;->K9OlLG:LWorkMgr_w0;

    return-void
.end method
