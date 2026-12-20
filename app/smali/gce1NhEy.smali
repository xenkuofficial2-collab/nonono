.class public final synthetic Lgce1NhEy;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/text/Layout$TextInclusionStrategy;


# instance fields
.field public final synthetic f6rOkeW:LGraphics_CemLrv;


# direct methods
.method public synthetic constructor <init>(LGraphics_CemLrv;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lgce1NhEy;->f6rOkeW:LGraphics_CemLrv;

    return-void
.end method


# virtual methods
.method public final isSegmentInside(Landroid/graphics/RectF;Landroid/graphics/RectF;)Z
    .locals 0

    iget-object p0, p0, Lgce1NhEy;->f6rOkeW:LGraphics_CemLrv;

    invoke-virtual {p0, p1, p2}, LGraphics_CemLrv;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0
.end method
