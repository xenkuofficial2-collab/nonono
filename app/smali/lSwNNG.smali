.class public final LlSwNNG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LVFieuXckj;


# instance fields
.field public final synthetic AAWjF6fH:LGLRender_aj514aF;

.field public final synthetic ADIKda:Lo9GOu;


# direct methods
.method public constructor <init>(Lo9GOu;LGLRender_aj514aF;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LlSwNNG;->ADIKda:Lo9GOu;

    iput-object p2, p0, LlSwNNG;->AAWjF6fH:LGLRender_aj514aF;

    return-void
.end method


# virtual methods
.method public final ezDzCv6(JLjava/lang/String;)Lm9fuUr;
    .locals 8

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, LlSwNNG;->ADIKda:Lo9GOu;

    iget-object v1, v0, Lo9GOu;->f6rOkeW:LTimeline_CIEeezFy;

    iget-object p0, p0, LlSwNNG;->AAWjF6fH:LGLRender_aj514aF;

    iget-object v5, p0, LGLRender_aj514aF;->ul9uLJUM:LxIoW1C;

    iget-wide v6, v0, Lo9GOu;->whjgU:J

    move-wide v3, p1

    move-object v2, p3

    invoke-static/range {v1 .. v7}, LGraphics_yhKfRoIU;->KGq6Kc274(LTimeline_CIEeezFy;Ljava/lang/String;JLxIoW1C;J)Lm9fuUr;

    move-result-object p0

    return-object p0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    iget-object p0, p0, LlSwNNG;->ADIKda:Lo9GOu;

    invoke-virtual {p0, v0, v1}, Lo9GOu;->ul9uLJUM(J)Ljava/util/Map;

    move-result-object p0

    return-object p0
.end method
