.class public final synthetic Ldt;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic AAWjF6fH:J

.field public final synthetic ADIKda:LGraphics_xt;


# direct methods
.method public synthetic constructor <init>(LGraphics_xt;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldt;->ADIKda:LGraphics_xt;

    iput-wide p2, p0, Ldt;->AAWjF6fH:J

    return-void
.end method


# virtual methods
.method public final synthetic run()V
    .locals 4

    const/4 v0, 0x1

    iget-object v1, p0, Ldt;->ADIKda:LGraphics_xt;

    iget-object v1, v1, LGraphics_xt;->ADIKda:LUI_lt;

    iget-wide v2, p0, Ldt;->AAWjF6fH:J

    invoke-virtual {v1, v2, v3, v0}, LUI_lt;->rhcemTaC(JZ)V

    return-void
.end method
