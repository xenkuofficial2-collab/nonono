.class public final LY24FY4;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final f6rOkeW:LGraphics_x1Zv2n5;

.field public final whjgU:LWorkMgr_ODfsaj;


# direct methods
.method public constructor <init>(LGraphics_x1Zv2n5;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LY24FY4;->f6rOkeW:LGraphics_x1Zv2n5;

    new-instance v0, LWorkMgr_ODfsaj;

    invoke-direct {v0, p1}, LWorkMgr_ODfsaj;-><init>(LGraphics_x1Zv2n5;)V

    iput-object v0, p0, LY24FY4;->whjgU:LWorkMgr_ODfsaj;

    return-void
.end method
