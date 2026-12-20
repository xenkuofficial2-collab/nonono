.class Ldev/palettelab/PaletteLabPanel$7;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteLabPanel;->buildDiscover()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/palettelab/PaletteLabPanel;


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteLabPanel;)V
    .registers 2

    .prologue
    .line 245
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$7;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .registers 6

    .prologue
    .line 247
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    if-eqz v0, :cond_d

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_1a

    :cond_d
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$7;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result v1

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result v2

    # invokes: Ldev/palettelab/PaletteLabPanel;->samplePhoto(FF)V
    invoke-static {v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->access$800(Ldev/palettelab/PaletteLabPanel;FF)V

    .line 248
    :cond_1a
    const/4 v0, 0x1

    return v0
.end method
