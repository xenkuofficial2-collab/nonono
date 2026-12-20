.class public abstract Lrd;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final f6rOkeW:LWorkMgr_w0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const-string v0, "gads:sequential_cache_delay_to_load_seconds"

    const-wide/16 v1, -0x1

    invoke-static {v1, v2, v0}, LWorkMgr_w0;->BeCsUfuE(JLjava/lang/String;)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lrd;->f6rOkeW:LWorkMgr_w0;

    return-void
.end method
